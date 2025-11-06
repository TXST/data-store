package com.sensor.datastore.consumer;

import com.sensor.datastore.entity.SensorDataZTB;
import com.sensor.datastore.service.SensorDataService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.locks.ReentrantLock;

@Component
@Slf4j
public class SensorDataConsumer {

    // 消息缓存队列
    private final LinkedBlockingQueue<SensorDataZTB> dataQueue = new LinkedBlockingQueue<>();

    // 线程锁，保证批量插入线程安全
    private final ReentrantLock lock = new ReentrantLock();

    @Autowired
    private SensorDataService sensorDataService;

    @Autowired
    private ObjectMapper objectMapper;

    // 批量插入阈值
    @Value("${batch.insert.size:100}")
    private int batchSize;

    // 最大缓存数量，防止内存溢出
    @Value("${batch.insert.max-cache-size:10000}")
    private int maxCacheSize;

    /**
     * 监听Kafka主题，接收单条消息
     */
    @KafkaListener(topics = "${spring.kafka.topics.sensor-data}",concurrency = "8")
    public void consume(String message, Acknowledgment acknowledgment) {
        log.info("接收: {}", message);
        try {
            // 解析JSON消息为SensorData对象
            SensorDataZTB sensorDataZTB = objectMapper.readValue(message, SensorDataZTB.class);
            log.debug("接收到传感器数据: {}", sensorDataZTB);

            // 控制队列大小，防止内存溢出
            if (dataQueue.size() >= maxCacheSize) {
                log.warn("缓存队列已满，将触发批量插入");
                // 强制批量插入
                batchInsert();
            }

            // 将数据加入缓存队列
            dataQueue.offer(sensorDataZTB);

            // 达到批量阈值时触发插入
            if (dataQueue.size() >= batchSize) {
                batchInsert();
            }

            // 手动确认消息已消费
            acknowledgment.acknowledge();

        } catch (Exception e) {
            log.error("处理Kafka消息失败", e);
            // 消息处理失败，不确认，让Kafka重试
        }
    }

    /**
     * 定时批量插入，防止数据长时间滞留
     */
    @Scheduled(fixedRateString = "${batch.insert.interval:5000}")
    public void scheduledBatchInsert() {
        try {
            if (!dataQueue.isEmpty()) {
                batchInsert(); // 可能抛出异常的方法
            }
        } catch (Exception e) {
            log.error("定时任务执行失败：{}", e.getMessage());
        }
    }

    /**
     * 执行批量插入操作
     */
    public void batchInsert() {
        lock.lock();
        List<SensorDataZTB> dataList = new ArrayList<>();
        // 从队列中取出所有数据
        dataQueue.drainTo(dataList);
        try {
            if (!dataList.isEmpty()) {
                log.info("执行批量插入，数据量: {}", dataList.size());
                // 调用Service层批量插入方法（事务由Service层保证）
                sensorDataService.batchInsertData(dataList);
                log.info("批量插入成功");
            }
        } catch (Exception e) {
            log.error("批量插入失败，将数据重新放回队列", e);
            // 插入失败，将数据放回队列重试
            dataQueue.addAll(dataList);
        } finally {
            lock.unlock();
        }
    }
}
    
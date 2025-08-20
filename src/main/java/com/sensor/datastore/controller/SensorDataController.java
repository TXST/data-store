package com.sensor.datastore.controller;

import com.sensor.datastore.entity.SensorDataZTB;
import com.sensor.datastore.service.SensorDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * 传感器数据控制器
 */
@RestController
@RequestMapping("/api/sensor-data")
public class SensorDataController {

    private final SensorDataService sensorDataService;

    @Autowired
    public SensorDataController(SensorDataService sensorDataService) {
        this.sensorDataService = sensorDataService;
    }

    /**
     * 批量插入传感器数据（自定义批量插入）
     */
    @PostMapping("/batch-insert")
    public ResponseEntity<String> batchInsert(@RequestBody List<SensorDataZTB> sensorDataZTBList) {
        try {
            boolean success = sensorDataService.batchInsertData(sensorDataZTBList);
            if (success) {
                return ResponseEntity.ok("批量插入成功，共插入 " + sensorDataZTBList.size() + " 条数据");
            } else {
                return ResponseEntity.badRequest().body("批量插入失败");
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("批量插入发生错误: " + e.getMessage());
        }
    }

    /**
     * 批量插入传感器数据（使用MyBatis-Plus自带方法）
     */
    @PostMapping("/save-batch")
    public ResponseEntity<String> saveBatch(@RequestBody List<SensorDataZTB> sensorDataZTBList) {
        try {
            boolean success = sensorDataService.saveBatchData(sensorDataZTBList);
            if (success) {
                return ResponseEntity.ok("批量插入成功，共插入 " + sensorDataZTBList.size() + " 条数据");
            } else {
                return ResponseEntity.badRequest().body("批量插入失败");
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("批量插入发生错误: " + e.getMessage());
        }
    }
}

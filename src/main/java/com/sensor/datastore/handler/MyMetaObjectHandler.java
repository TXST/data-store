package com.sensor.datastore.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * MyBatis-Plus自动填充处理器，用于自动填充createTime等字段
 */
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    /**
     * 插入时的填充策略
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        // 自动填充createTime字段，格式为yyyy-MM-dd HH:mm:ss
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.strictInsertFill(metaObject, "createTime", String.class, sdf.format(new Date()));
    }

    /**
     * 更新时的填充策略（这里不需要）
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        // 如需更新时自动填充其他字段，可以在这里实现
    }
}

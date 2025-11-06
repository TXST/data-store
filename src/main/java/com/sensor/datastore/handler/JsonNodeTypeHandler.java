package com.sensor.datastore.handler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedJdbcTypes;
import org.apache.ibatis.type.MappedTypes;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 适配 Kingbase JSONB 类型的 JsonNode 处理器
 */
@MappedTypes(JsonNode.class)  // 处理的 Java 类型：JsonNode
@MappedJdbcTypes(JdbcType.OTHER)  // 对应 Kingbase JSONB 的 JDBC 映射类型（OTHER）
public class JsonNodeTypeHandler extends BaseTypeHandler<JsonNode> {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    /**
     * 插入/更新时：将 JsonNode 转为 JSON 字符串，赋值给 JSONB 字段
     * Kingbase 驱动会自动将字符串解析为 JSONB 类型
     */
    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, JsonNode parameter, JdbcType jdbcType) throws SQLException {
        try {
            // 新增：打印日志，确认方法被调用
            System.out.println("=== JsonNodeTypeHandler 被调用：开始处理 JsonNode ===");
            String jsonStr = OBJECT_MAPPER.writeValueAsString(parameter);
            System.out.println("=== 转换后的 JSON 字符串：" + jsonStr);
            ps.setObject(i, jsonStr, java.sql.Types.OTHER);
        } catch (JsonProcessingException e) {
            throw new SQLException("JsonNode 转 JSON 字符串失败", e);
        }
    }

    /**
     * 查询时：将数据库 JSONB 字段转为 JsonNode
     */
    @Override
    public JsonNode getNullableResult(ResultSet rs, String columnName) throws SQLException {
        // 从结果集获取 JSONB 字段（Kingbase 会返回字符串格式）
        String jsonStr = rs.getString(columnName);
        return parseJsonStrToJsonNode(jsonStr);
    }

    @Override
    public JsonNode getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        String jsonStr = rs.getString(columnIndex);
        return parseJsonStrToJsonNode(jsonStr);
    }

    @Override
    public JsonNode getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        String jsonStr = cs.getString(columnIndex);
        return parseJsonStrToJsonNode(jsonStr);
    }

    /**
     * 辅助方法：JSON 字符串转 JsonNode
     */
    private JsonNode parseJsonStrToJsonNode(String jsonStr) throws SQLException {
        // 新增：打印日志，确认查询时是否调用
        System.out.println("=== JsonNodeTypeHandler 被调用：开始解析 JSON 字符串 ===");
        if (jsonStr == null || jsonStr.isEmpty()) {
            return null;
        }
        try {
            return OBJECT_MAPPER.readTree(jsonStr);
        } catch (JsonProcessingException e) {
            throw new SQLException("JSON 字符串转 JsonNode 失败", e);
        }
    }
}
package cn.magfin.stratgy.utils;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * @created: 2/9/21
 * @package: cn.magfin.stratgy
 * @version: v1.0
 * @author: xiaoboli
 * @date: 2/9/21
 * @IDETools: IDEA
 * @description:
 */
@Slf4j
public class JSONUtil {

    private static final ObjectMapper mapper = new ObjectMapper();
    private static final JavaTimeModule javaTimeModule = new JavaTimeModule();

    static {
        mapper.enable(SerializationFeature.WRITE_NULL_MAP_VALUES);
        mapper.enable(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS);
        mapper.registerModule(javaTimeModule);
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    private JSONUtil() {
    }

    public static String toJson(Object obj) {
        try {
            return mapper.writeValueAsString(obj);
        } catch (IOException var2) {
            log.error("LK-PC0019a: to json exception.", var2);
            throw new RuntimeException("把对象转换为JSON时出错了", var2);
        }
    }

    public static <T> T fromJson(String json, Class<T> clazz) {
        try {
            return mapper.readValue(json, clazz);
        } catch (IOException var3) {
            log.error("LK-PC00186: from json exception", var3);
            throw new RuntimeException(var3.getLocalizedMessage());
        }
    }

    public static <T> T fromJson(String jsonStr, Class<?> collectionClass, Class<?>... elementClasses) {
        JavaType javaType = mapper.getTypeFactory().constructParametricType(collectionClass, elementClasses);

        try {
            return mapper.readValue(jsonStr, javaType);
        } catch (IOException var5) {
            throw new RuntimeException("convert json error:" + var5.getLocalizedMessage());
        }
    }

    public static <T> T convert(Object o, Class<T> tClass) {
        return mapper.convertValue(o, tClass);
    }

    public static Map<String, Object> toMap(String json) {
        return (Map)fromJson(json, Map.class);
    }

    public static String getValue(String jsonString, String key) {
        try {
            JsonNode value = mapper.readTree(jsonString).findValue(key);
            return value == null ? null : value.asText();
        } catch (IOException var3) {
            throw new RuntimeException("获取json中key值异常", var3);
        }
    }

    public static List<String> getValues(String jsonString, String key) {
        return getValues(jsonString, key, String.class);
    }

    public static <T> T getValue(String jsonString, String key, Class<T> clazz) {
        try {
            JsonNode value = mapper.readTree(jsonString).findValue(key);
            return value == null ? null : fromJson(value.toString(), clazz);
        } catch (IOException var4) {
            throw new RuntimeException("获取json中key值异常", var4);
        }
    }

    public static <T> List<T> getValues(String jsonString, String key, Class<T> clazz) {
        try {
            if (!StringUtils.isEmpty(key)) {
                List<JsonNode> values = mapper.readTree(jsonString).findValues(key);
                return values == null ? null : (List)fromJson(values.toString(), List.class, clazz);
            } else {
                return (List)fromJson(jsonString, List.class, clazz);
            }
        } catch (IOException var4) {
            throw new RuntimeException("获取json中key值异常", var4);
        }
    }
}

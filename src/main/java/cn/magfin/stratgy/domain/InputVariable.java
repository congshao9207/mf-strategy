package cn.magfin.stratgy.domain;

import com.google.common.collect.Maps;
import lombok.Getter;
import lombok.ToString;

import java.io.Serializable;
import java.util.Map;
import java.util.Objects;

/**
 * @created: 12/30/20
 * @package: cn.magfin.stratgy.domain
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/30/20
 * @IDETools: IDEA
 * @description:
 */
@ToString
@Getter
public class InputVariable implements Serializable {
    private Map<String, Object> variables = Maps.newHashMap();

    public InputVariable init(Map<String, Object> map) {
        if (Objects.isNull(map) || map.isEmpty()) {
            return this;
        }

        map.forEach((k, v) -> variables.put(k, v));
        return this;
    }


    public Object get(String key) {
        return variables.get(key);
    }

    public void set(String key, Object value) {
        this.variables.put(key, value);
    }

}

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
public class VariablesRepo implements Serializable {
    private Map<String, Object> variables = Maps.newHashMap();

    public void set(String name, Object value) {
        variables.put(name, value);
    }

    public Object get(String key) {
        return variables.get(key);
    }

    public boolean isEmpty() {
        return Objects.isNull(variables) || variables.isEmpty();
    }

    public void clear() {
        this.variables.clear();
    }
}

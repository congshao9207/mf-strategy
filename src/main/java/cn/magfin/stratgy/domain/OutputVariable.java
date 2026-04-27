package cn.magfin.stratgy.domain;

import com.google.common.collect.Maps;
import lombok.Getter;
import lombok.ToString;
import org.flowable.engine.delegate.DelegateExecution;

import java.io.Serializable;
import java.util.Map;

/**
 * @created: 12/25/20
 * @package: cn.magfin.stratgy.delegate
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/25/20
 * @IDETools: IDEA
 * @description:
 */

@ToString
@Getter
public class OutputVariable implements Serializable {
    private Map<String, Object> variables = Maps.newHashMap();
    public void set(DelegateExecution execution, String name, String value) {
        execution.setVariable(name, value);
        variables.put(name, value);
    }

    public void set(String name, Object value) {
        variables.put(name, value);
    }

    public Object get(String key) {
        return variables.get(key);
    }

}

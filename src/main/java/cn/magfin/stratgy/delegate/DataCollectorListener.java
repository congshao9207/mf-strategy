package cn.magfin.stratgy.delegate;

import cn.magfin.stratgy.domain.InputVariable;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.ExecutionListener;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;

/**
 * @created: 12/30/20
 * @package: cn.magfin.stratgy.delegate
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/30/20
 * @IDETools: IDEA
 * @description:
 */
public class DataCollectorListener implements ExecutionListener {

    private static final Class[] WEAK_VAR_CLASSES = {
            Integer.class,
            Short.class,
            Double.class,
            Long.class,
            String.class,
            BigDecimal.class,
    };

    @Override
    public void notify(DelegateExecution execution) {
        Map<String, Object> variables = execution.getVariables();
        if (Objects.nonNull(variables)) {
            InputVariable inputVariable = (InputVariable) variables.get("inputVar");
            if (Objects.nonNull(inputVariable)) {
                variables.forEach((k, v) -> {
                    if (isWeakVar(v)) {
                        inputVariable.set(k, v);
                    }
                });
            }
        }
    }

    private boolean isWeakVar(Object v) {
        for (Class interestClass : WEAK_VAR_CLASSES) {
            if (v.getClass().isAssignableFrom(interestClass)) {
                return true;
            }
        }
        return false;
    }
}

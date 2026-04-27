package cn.magfin.stratgy.delegate;

import cn.magfin.stratgy.utils.JSONUtil;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.ExecutionListener;

import java.util.Map;
import java.util.Objects;

/**
 * @created: 2/14/22
 * @package: cn.magfin.stratgy.delegate
 * @version: v1.0
 * @author: xiaoboli
 * @date: 2/14/22
 * @IDETools: IDEA
 * @description:
 */
public class GoTaskStartListener implements ExecutionListener {
    @Override
    public void notify(DelegateExecution execution) {

        Map<String, Object> variables = execution.getVariables();
        String varJson = "";
        if (Objects.nonNull(variables)) {
            varJson = JSONUtil.toJson(variables);
        }

        execution.setVariable("gotaskJsonVariables", varJson);
    }
}

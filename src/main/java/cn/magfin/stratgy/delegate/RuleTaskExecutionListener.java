package cn.magfin.stratgy.delegate;

import cn.magfin.stratgy.domain.InputVariable;
import cn.magfin.stratgy.domain.VariablesRepo;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.ExecutionListener;

import java.util.Map;

/**
 * @created: 12/30/20
 * @package: cn.magfin.stratgy.delegate
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/30/20
 * @IDETools: IDEA
 * @description:
 */
public class RuleTaskExecutionListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution execution) {
        Map<String, Object> variables = execution.getVariables();
        VariablesRepo varRepo = (VariablesRepo) variables.get("varRepo");
        InputVariable inputVar = (InputVariable)variables.get("inputVar");

        if (varRepo.isEmpty()) {
            return;
        }

        Map<String, Object> vars = varRepo.getVariables();
        vars.forEach(execution::setVariable);
        vars.forEach(inputVar::set);
        varRepo.clear();
    }
}

package cn.magfin.stratgy.delegate;

import cn.magfin.stratgy.utils.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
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
@Slf4j
public class GoTaskEndListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution execution) {
        String gotaskResult = execution.getVariable("gotaskResult", String.class);
        log.info("GoTaskEndListener, result:{}", gotaskResult);

        if (StringUtils.isNotBlank(gotaskResult)) {
            Map<String, Object> variableKeyValue = JSONUtil.toMap(gotaskResult);
            if (Objects.nonNull(variableKeyValue)) {
                variableKeyValue.forEach(execution::setVariable);
            }
        }
    }
}

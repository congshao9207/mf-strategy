package cn.magfin.stratgy.delegate;

import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;

import java.io.Serializable;

/**
 * @created: 12/24/20
 * @package: cn.magfin.stratgy
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/24/20
 * @IDETools: IDEA
 * @description:
 */
@Slf4j
public class ScoreService implements JavaDelegate, Serializable {

    @Override
    public void execute(DelegateExecution execution) {
        execution.setVariable("score_service", 1);
        log.info("execution:{}", execution);
    }
}

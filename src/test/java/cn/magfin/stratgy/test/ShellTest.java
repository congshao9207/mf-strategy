package cn.magfin.stratgy.test;

import cn.magfin.stratgy.service.ResponseService;
import com.google.common.collect.Maps;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.runtime.ProcessInstance;
import org.junit.Before;
import org.junit.Test;

import java.util.Map;

import static cn.magfin.stratgy.test.MfStrategyTestConfiguration.obtainProcessEngine;

/**
 * @created: 12/25/20
 * @package: PACKAGE_NAME
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/25/20
 * @IDETools: IDEA
 * @description:
 */
public class ShellTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "shell/test_01.bpmn20.xml"
    };

    @Before
    public void init() {

        inputParam.put("user_name", "name_1");
        inputParam.put("user_age", "22");
    }

    @Test
    public void testShellTask() {
        ProcessEngine processEngine = obtainProcessEngine(resources);
        RuntimeService runtimeService = processEngine.getRuntimeService();
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("test_01", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

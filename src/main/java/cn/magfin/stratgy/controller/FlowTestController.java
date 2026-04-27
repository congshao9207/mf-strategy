package cn.magfin.stratgy.controller;

import cn.magfin.stratgy.param.builder.TransFlowParamBuilder;
import cn.magfin.stratgy.service.ResponseService;
import com.google.common.collect.Maps;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @created: 12/23/20
 * @package: cn.magfin.stratgy
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/23/20
 * @IDETools: IDEA
 * @description:
 * 需要打包如下资源到flowable-ui上：
 *
 * flow/rule1.drl
 * flow/rule2.drl
 * flow/TRANS_FLOW_BACKUP_01.bpmn20.xml
 * flow/code_translator.dmn
 * flow/score_decision.dmn
 *
 * 以上文件已经打包：test/resources/flow/TRANS_FLOW_BACKUP_01.zip
 */
@RestController
@RequestMapping("/api/test")
public class FlowTestController {

    @Autowired
    private ProcessEngine processEngine;


    @GetMapping("/1")
    public Object flowTest() {
        Map<String, Object> map = Maps.newHashMap();
        map.put("apply_amt", 666600);
        map.put("base_age", 51);
        map.put("base_type", "U_PERSONAL");

        TransFlowParamBuilder transFlowParamBuilder = new TransFlowParamBuilder();
        Map<String, Object> inputParam = transFlowParamBuilder.buildVariables(map);

        RuntimeService runtimeService = processEngine.getRuntimeService();
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("TRANS_FLOW_BACKUP_01", (inputParam));

        return new ResponseService().getOutputVariables(runtimeService, processInstance);
    }
}

package cn.magfin.stratgy.test;

import cn.magfin.stratgy.param.builder.TransFlowParamBuilder;
import cn.magfin.stratgy.service.ResponseService;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.runtime.ProcessInstance;
import org.junit.Before;
import org.junit.Test;

import java.util.Iterator;
import java.util.Map;

import static cn.magfin.stratgy.test.MfStrategyTestConfiguration.obtainProcessEngine;

/**
 * @Author liujinhao
 * @Description //TODO
 * @Date 10:20 2021/2/2
 * @Param
 * @return
 **/
public class QrcbUnionTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "qrcb_union/qrcb_union.bpmn20.xml",
            "qrcb_union/union.drl",
            "qrcb_union/basic.drl",
            "qrcb_union/bus.drl",
            "qrcb_union/court.drl",
            "qrcb_union/qrcb_union_com.dmn",
            "qrcb_union/qrcb_union_per.dmn",
            "qrcb_union/qrcb_union_score.dmn",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q805874700239667200', 'ProcessCode': 'qrcb_union'}, 'Body': {'Application': {'Variables': {'score_p2': 900, 'score_p1': 497, 'segment_name': 'UNION'}}}}}";
        JSONObject json = JSONObject.parseObject(txtStr);
        JSONObject variables = json.getJSONObject("StrategyOneRequest").getJSONObject("Body").getJSONObject("Application").getJSONObject("Variables");
        Iterator iter = variables.entrySet().iterator();
        while (iter.hasNext()) {
            Map.Entry entry = (Map.Entry) iter.next();
            map.put(entry.getKey().toString(),entry.getValue());
        }

        TransFlowParamBuilder transFlowParamBuilder = new TransFlowParamBuilder();
        this.inputParam = transFlowParamBuilder.buildVariables(map);
    }

    @Test
    public void testCreditStrategy() {
        ProcessEngine processEngine = obtainProcessEngine(resources);
        RuntimeService runtimeService = processEngine.getRuntimeService();
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("qrcb_union", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

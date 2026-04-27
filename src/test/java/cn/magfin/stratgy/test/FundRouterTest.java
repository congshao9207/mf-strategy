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
public class FundRouterTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "fund_router/QD046.drl",
            "fund_router/QD047.drl",
            "fund_router/QD048.drl",
            "fund_router/QD041.drl",
            "fund_router/FUND_ROUTER_QD041.dmn",
            "fund_router/FUND_ROUTER_QD046.dmn",
            "fund_router/FUND_ROUTER_QD047.dmn",
            "fund_router/FUND_ROUTER_QD048.dmn",
            "fund_router/FUND_ROUTER.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q863487530543251456\", \"ProcessCode\": \"FUND_ROUTER\"}, \"Body\": {\"Application\": {\"Variables\": {\"user_type\": \"COMPANY\", \"strategy\": \"01\", \"product_code\": \"0A001\", \"segment_name\": \"shake_hand\"}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("FUND_ROUTER", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

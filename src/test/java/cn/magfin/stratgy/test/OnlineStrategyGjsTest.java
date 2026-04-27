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
public class OnlineStrategyGjsTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "online_strategy_gjs/credit.drl",
            "online_strategy_gjs/policy.drl",
            "online_strategy_gjs/bus.drl",
            "online_strategy_gjs/bull_credit.drl",
            "online_strategy_gjs/court.drl",
            "online_strategy_gjs/s_quick_loan_policy.dmn",
            "online_strategy_gjs/s_quick_loan_credit.dmn",
            "online_strategy_gjs/s_quick_loan_bus.dmn",
            "online_strategy_gjs/S_QUICK_LOAN_BULL_CREDIT.dmn",
            "online_strategy_gjs/s_quick_loan_court.dmn",
            "online_strategy_gjs/ONLINE_STRATEGY_GJS.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\n" +
                "    \"StrategyOneRequest\": {\n" +
                "        \"Header\": {\n" +
                "            \"InquiryCode\": \"Q879724786283085824\",\n" +
                "            \"ProcessCode\": \"ONLINE_STRATEGY_GJS\"\n" +
                "        },\n" +
                "        \"Body\": {\n" +
                "            \"Application\": {\n" +
                "                \"Variables\": {\n" +
                "                    \"segment_name\": \"credit\",\n" +
                "                    \"product_code\": \"09007\",\n" +
                "                    \"single_day_max_query_cnt_6m\": 5\n" +
                "                }\n" +
                "            }\n" +
                "        }\n" +
                "    }\n" +
                "}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("ONLINE_STRATEGY_GJS", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

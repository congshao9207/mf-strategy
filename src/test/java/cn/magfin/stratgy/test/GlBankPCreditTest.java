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
public class GlBankPCreditTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "gl_pcredit/pcredit.drl",
            "gl_pcredit/gl_pcredit_decision.dmn",
            "gl_pcredit/GL_PCREDIT.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\n" +
                "    \"StrategyOneRequest\": {\n" +
                "        \"Header\": {\n" +
                "            \"InquiryCode\": \"Q863837335698178048\",\n" +
                "            \"ProcessCode\": \"GL_PCREDIT\"\n" +
                "        },\n" +
                "        \"Body\": {\n" +
                "            \"Application\": {\n" +
                "                \"Variables\": {\n" +
                "                    \"unsettled_consume_agency_cnt\": 2,\n" +
                "                    \"unsettled_consume_total_cnt\": 6,\n" +
                "                    \"consume_loan_now_overdue_money\": 1,\n" +
                "                    \"single_credit_or_loan_3year_overdue_max_month\": 3,\n" +
                "                    \"oth_org_query_cnt_12m\": 0,\n" +
                "                    \"loan_amount_max_amt\": 200000.0,\n" +
                "                    \"guarantee_amont\": 0.0,\n" +
                "                    \"credit_overdrawn_rate\": 0.0,\n" +
                "                    \"subject_age\": 20,\n" +
                "                    \"loan_principal_100_200w_prop\": 0.2,\n" +
                "                    \"business_loan_total_balance\": 0.0,\n" +
                "                    \"credit_min_payed_number\": 0\n" +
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("GL_PCREDIT", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

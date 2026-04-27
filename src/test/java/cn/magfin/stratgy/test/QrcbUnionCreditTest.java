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
public class QrcbUnionCreditTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "qrcb_union_credit/qrcb_union_credit.bpmn20.xml",
            "qrcb_union_credit/pcredit.drl",
            "qrcb_union_credit/ecredit.drl",
            "qrcb_union_credit/qrcb_union_credit_decision.dmn",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\n" +
                "    \"StrategyOneRequest\": {\n" +
                "        \"Header\": {\n" +
                "            \"InquiryCode\": \"Q833437474444443648\",\n" +
                "            \"ProcessCode\": \"grcb union credit\"\n" +
                "        },\n" +
                "        \"Body\": {\n" +
                "            \"Application\": {\n" +
                "                \"Variables\": {\n" +
                "                    \"ahp_marriage_status\": 0,\n" +
                "                    \"ahp_live_address_type\": 0,\n" +
                "                    \"ahp_all_loan_account_cnt\": 0,\n" +
                "                    \"ahp_unsettled_business_loan_org_cnt\": 10,\n" +
                "                    \"ahp_unsettled_consume_loan_org_cnt\": 10,\n" +
                "                    \"ahp_bus_loan_credit_guar_balance_prop\": 1.0,\n" +
                "                    \"ahp_total_loan_change_rate\": 1.0,\n" +
                "                    \"ahp_org_change_cnt\": 10,\n" +
                "                    \"ahp_new_add_1y_loan_amount\": 1000.0,\n" +
                "                    \"ahp_loan_approved_rate_1y\": 0.0,\n" +
                "                    \"ahp_loan_overdue_2year_total_cnt\": 10,\n" +
                "                    \"ahp_credit_overdue_2year_total_cnt\": 20,\n" +
                "                    \"ahp_overdue_5year_total_cnt\": 20,\n" +
                "                    \"ahp_single_loan_3year_overdue_max_month\": 10,\n" +
                "                    \"ahp_abnormal_loans_and_external_guarantees_cnt\": 10,\n" +
                "                    \"ahp_abnormal_credit_cards_cnt\": 10,\n" +
                "                    \"ahp_loan_credit_query_3month_cnt\": 10,\n" +
                "                    \"ahp_total_credit_usage_rate\": 1.0,\n" +
                "                    \"ahp_credit_min_payed_number\": 10,\n" +
                "                    \"ahp_credit_quota_used_div_avg_used_rate\": 10.0,\n" +
                "                    \"segment_name\": \"model\",\n" +
                "                    \"user_type\": \"model\"\n" +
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("qrcb_union_credit", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

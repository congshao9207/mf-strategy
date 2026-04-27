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
 * @Date 10:22 2021/2/2
 * @Param
 * @return
 **/
public class WLMQStreakerStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "xj_sunstreaker_wlmq/sunstreaker_wlmq0001.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q1092874921665818624\", \"ProcessCode\": \"sunstreaker_wlmq0001\"}, \"Body\": {\"Application\": {\"Variables\": {\"avg_daily_balance\": 0, \"avg_interest_daily_balance\": 0, \"business_income\": 0, \"top_10_deposits_ratio\": 0, \"avg_balance_other_bank\": 3165.639375, \"avg_interest_other_bank\": 0, \"business_income_other_bank\": 325693.92, \"top10_deposit_ratio_other_bank\": 1.0, \"net_inflow_last_year\": 325693.92, \"opera_year\": 6.33, \"net_income_last_year_all_banks\": 325693.92, \"total_credit_debt\": 0.0, \"annual_debt\": 0, \"intercept\": false, \"is_credit_increased\": 0, \"inflow_red_alert_triggered\": 0, \"outflow_red_alert_triggered\": 1, \"net_operational_income\": 29608.54, \"apply_amo\": 300000.0, \"main_age\": 48, \"unsettled_business_loan_org_avg_amt\": 0, \"unsettled_business_loan_org_cnt\": 0, \"unsettled_consume_agency_cnt\": 0, \"credit_overdue_2year\": 0, \"loan_consume_overdue_2year\": 0, \"loan_credit_query_3month_cnt\": 1, \"total_credit_used_rate\": 0, \"credit_min_payed_number\": 0, \"marriage_status\": \"UNKNOWN\", \"credit_loan_balance_bank\": 0, \"main_score\": 71, \"main_score_level\": \"B\", \"segment_name\": \"quota_model\", \"app_id\": \"a930515808579387392\"}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("sunstreaker_wlmq0001", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

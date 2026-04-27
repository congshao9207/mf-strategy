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
public class SQuickLoanTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "s_quick_loan/credit.drl",
            "s_quick_loan/credit_sp.drl",
            "s_quick_loan/policy.drl",
            "s_quick_loan/bus.drl",
            "s_quick_loan/s_quick_loan_policy.dmn",
            "s_quick_loan/s_quick_loan_credit.dmn",
            "s_quick_loan/s_quick_loan_bus.dmn",
            "s_quick_loan/S_QUICK_LOAN.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q866679348231569408\", \"ProcessCode\": \"S_QUICK_LOAN\"}, \"Body\": {\"Application\": {\"Variables\": {\"couple_signment\": 0, \"unsettled_house_loan_monthly_repay_amt\": 0.0, \"unsettled_mortgage_loan_limit\": 0.0, \"unsettled_small_loan_org_cnt\": 1, \"unsettled_loan_org_cnt_10w\": 1, \"unsettled_bank_business_loan_max_limit\": 0, \"unsettled_bank_business_loan_org_avg_amt\": 0, \"unsettled_bank_consume_loan_org_cnt\": 1, \"unsettled_bank_consume_loan_org_avg_amt\": 7600.0, \"unsettled_consume_loan_org_cnt\": 1, \"unsettled_business_loan_org_cnt\": 0, \"unsettled_business_loan_org_avg_amt\": 0, \"unsettled_loan_org_cnt\": 1, \"unsettled_loan_org_avg_amt\": 7600.0, \"unsettled_car_loan_total_limit\": 0.0, \"unsettled_loan_max_limit\": 7600.0, \"activated_credit_card_org_cnt\": 10, \"used_credit_card_org_cnt\": 9, \"activated_credit_card_org_avg_amt\": 16660.0, \"used_credit_card_org_avg_amt\": 18066.67, \"total_loan_overdue_cnt_3y\": 0, \"total_overdue_cnt_3y\": 1, \"total_overdue_cnt_2y\": 0, \"credit_min_payed_number\": 1, \"main_age\": 45, \"total_credit_used_rate\": 0.4, \"total_credit_limit\": 188800.0, \"query_cnt_3m\": 0, \"unbank_query_cnt_3m\": 0, \"unbank_query_cnt_6m\": 0, \"marriage_status\": 3, \"opera_year\": 3, \"segment_name\": \"loan_amt\", \"tracking_loan_amt\": 1}}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("S_QUICK_LOAN", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

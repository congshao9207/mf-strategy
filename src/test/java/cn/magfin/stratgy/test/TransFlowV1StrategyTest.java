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
public class TransFlowV1StrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "trans_flow_v1/trans_flow.drl",
            "trans_flow_v1/trans_v1_risk_tips.dmn",
            "trans_flow_v1/TRANS_FLOW_v1.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1117538478725431296', 'ProcessCode': 'TRANS_FLOW_v1'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '51004', 'mtr_bank_duration_under_150_days': 0, 'mtr_bank_date_gap_over_32_days': 0, 'bank_is_non_borrower_or_spouse_account': 0, 'bank_duration_under_150_days': 0, 'bank_date_gap_over_32_days': 0, 'combined_repayment_ratio': 0.0, 'net_operational_income': 40974.1, 'transactions_gap_over_32_days': 0, 'recent_loan_institution_count': 3, 'recent_non_bank_repayments_count': 2, 'low_daily_balance': 0, 'weak_fund_mobilization_ability': 10732.22, 'recent_funding_pressure_trans_count': 0, 'low_weighted_balance': 27636.0247, 'final_rate': 0.0596, 'apply_amt': 0, 'daily_bal_mean': 0, 'trans_flow_src_type': 0, 'a11': 897.08, 'a12': 440.0, 'a2': 61802.6, 'net_income_amt': 247210.4, 'net_income_month_cnt_prop': 1.0, 'normal_income_amt': 1712611.21, 'mtr_monthly_avg': 0.0, 'monthly_avg': 282298.55, 'net_income_amt_prop': 0.5714, 'top_10_income_amt_prop': 0.8875, 'adjust_coeff': 1.0, 'a': 55886.34, 'final_limit': 50000, 'base_date': '2025-05-13', 'base_idno': '412728197611144009', 'base_gender': 2, 'base_age': 48, 'base_black': 0, 'base_type': 'U_PERSONAL', 'user_type': 'PERSONAL', 'base_phone': '', 'product_code': '08004', 'base_marry_state': 'UNKNOWN', 'strategy': '01', 'education': '', 'auth_status': 'AUTHORIZED', 'base_idno_4': '4127', 'base_idno_6': '412728', 'base_industry': '', 'segment_name': 'trans', 'tracking_trans': 1}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("TRANS_FLOW_v1", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

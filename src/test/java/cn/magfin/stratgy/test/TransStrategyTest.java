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
public class TransStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "trans_flow/trans_low.drl",
            "trans_flow/trans_careful.drl",
            "trans_flow/trans_refuse.drl",
            "trans_flow/trans_risk_conclusion.dmn",
            "trans_flow/trans_risk_tips.dmn",
            "trans_flow/trans_score_level.dmn",
            "trans_flow/TRANS_FLOW.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q1023340909921730560\", \"ProcessCode\": \"TRANS_FLOW\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"51001\", \"report_req_no\": 0, \"interest_half\": 85405.31, \"interest_year\": \"\", \"balance_half\": 437826.19, \"balance_year\": \"\", \"mean_half\": 85405.31, \"mean_year\": \"\", \"normal_income_amt\": 0.0, \"normal_expense_amt\": 637524.49, \"net_income_amt\": 637524.49, \"top_three_opponent\": 0.5, \"unusual_trans_cnt\": 0, \"trans_cnt\": 0, \"unusual_trans_rate\": 0.2, \"quarter_1_amt\": 0, \"quarter_2_amt\": 0, \"quarter_3_amt\": 0, \"quarter_4_amt\": 0, \"mean_quarter_amt\": 0, \"std_quarter_amt\": 0, \"rate_quarter\": 0.5, \"income_loanable\": 0, \"cost_loanable\": 0, \"a1\": 85405.31, \"a2\": 0, \"b2\": 0, \"b3\": 0, \"b4\": 0, \"funds_max\": 0, \"funds_min\": 0, \"c\": 0, \"credit\": 0, \"trans_flow_src_type\": 1, \"apply_amt\": 0, \"pawn_cnt\": 0, \"medical_cnt\": 0, \"court_cnt\": 0, \"insure_cnt\": 0, \"fam_unstab_cnt\": 0, \"balance_mean\": 448026.58, \"balance_max\": 1126148.8, \"balance_max_0_to_5\": 9956.23, \"all_relations_expense_cnt_prop\": 1.0, \"normal_expense_amt_m_std\": 0, \"balance_0_5_prop\": 0.15, \"income_0_5_prop\": 0.74, \"balance_min_weight\": 323129.33, \"balance_max_weight\": 441009.02, \"income_max_weight\": 89630.95, \"normal_income_mean\": 50057.52, \"normal_income_amt_d_mean\": 5989.79, \"normal_income_amt_m_mean\": 175201.33, \"relationship_risk\": 0, \"half_year_interest_amt\": \"\", \"half_year_balance_amt\": \"\", \"year_interest_amt\": \"\", \"q_2_balance_amt\": 0, \"q_3_balance_amt\": 0, \"year_interest_balance_prop\": \"\", \"q_4_interest_balance_prop\": \"\", \"income_net_rate_compare_2\": 0.04, \"income_rank1_amt\": \"\", \"income_rank2_amt\": \"\", \"income_rank3_amt\": \"\", \"income_rank4_amt\": \"\", \"income_rank_2_cnt_prop\": \"\", \"expense_rank_6_avg_gap\": \"\", \"income_rank_9_avg_gap\": \"\", \"expense_rank_10_avg_gap\": \"\", \"enterprise_3_income_amt\": 0, \"fam_unstable_cnt\": 0, \"income_mean\": 50057.52, \"income_mean_sigma_2right\": 244857.3, \"income_std\": 97399.89, \"expend_std\": 90778.06, \"daily_max_income_mean\": 58562.18, \"pty_company_income_amt\": 0.0, \"pty_company_expense_cnt_prop\": 0.0, \"daily_bal_mean\": 212831.98580821915, \"daily_max_income_max\": 89630.95, \"consume_repay_cnt_r3m\": -999, \"consume_repay_cnt_r6m\": -999, \"third_loan_cnt_mean\": 0, \"third_repay_cnt_mean\": 0, \"unbank_repay_type_cnt_r3m\": 1, \"private_loan_mean_his\": 0.0, \"consume_loan_cnt_r6m\": 0, \"bank_repay_cnt_r6m\": 0, \"business_income_amt_1y\": 210.24, \"half_year_bal_d_mean\": 437826.19, \"interest_daily_amt\": 8.54, \"last_quarter_interest_amt\": 64.07, \"latest_quarter_interest_amt\": 0, \"inter_bal_prop_half_year\": 0.2, \"year_inter_d_mean\": 80144.4, \"base_date\": \"2024-08-20\", \"base_idno\": \"3123\", \"base_gender\": 0, \"base_age\": 0, \"base_black\": 0, \"base_type\": \"U_PERSONAL\", \"user_type\": \"PERSONAL\", \"base_phone\": \"\", \"product_code\": \"08001\", \"base_marry_state\": \"UNKNOWN\", \"strategy\": \"01\", \"education\": \"\", \"auth_status\": \"AUTHORIZED\", \"base_idno_4\": \"\", \"base_idno_6\": \"\", \"base_industry\": \"\", \"segment_name\": \"trans\", \"tracking_trans\": 1}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("TRANS_FLOW", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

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
public class XJTransFlowStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "xj_trans_flow_wlmq/trans_careful.drl",
            "xj_trans_flow_wlmq/trans_refuse.drl",
            "xj_trans_flow_wlmq/wlmq_trans_risk_tips.dmn",
            "xj_trans_flow_wlmq/wlmq_trans_flow.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q1084507245607288832\", \"ProcessCode\": \"WLMQ_TRANS_FLOW\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"51001\", \"report_req_no\": 0, \"interest_half\": 26.66, \"interest_year\": \"\", \"balance_half\": 220.24, \"balance_year\": \"\", \"mean_half\": 26.66, \"mean_year\": \"\", \"normal_income_amt\": 196392.64, \"normal_expense_amt\": 0.0, \"net_income_amt\": 196392.64, \"top_three_opponent\": 1.0, \"unusual_trans_cnt\": 0, \"trans_cnt\": 4119, \"unusual_trans_rate\": 0.0, \"quarter_1_amt\": 6514.74, \"quarter_2_amt\": 11754.87, \"quarter_3_amt\": 14139.8, \"quarter_4_amt\": 2726.02, \"mean_quarter_amt\": 8783.86, \"std_quarter_amt\": 5143.26, \"rate_quarter\": 0.59, \"income_loanable\": 0, \"cost_loanable\": 0, \"a2\": 0, \"b2\": 0, \"b3\": 0, \"b4\": 0, \"funds_max\": 17.0, \"funds_min\": 0.0, \"c\": 0, \"credit\": 0, \"trans_flow_src_type\": 0, \"business_income_amt_1y\": 18.78, \"last_quarter_interest_amt\": 0.1, \"latest_quarter_interest_amt\": 0.02, \"interest_daily_amt\": 0.0, \"apply_amt\": 0.0, \"pawn_cnt\": 0, \"medical_cnt\": 0, \"court_cnt\": 0, \"insure_cnt\": 0, \"night_trans_cnt\": 92, \"night_atm_trans_cnt\": 0, \"fam_unstab_cnt\": 0, \"balance_mean\": 1251.49, \"balance_max\": 3872.01, \"balance_max_0_to_5\": 3872.01, \"all_relations_expense_cnt_prop\": 0.0032, \"normal_expense_amt_m_std\": 4202.88, \"balance_0_5_prop\": 0.02, \"income_0_5_prop\": 1.0, \"balance_min_weight\": 0.34, \"balance_max_weight\": 3801.21, \"income_max_weight\": 3000.0, \"normal_income_mean\": 13.22, \"normal_income_amt_d_mean\": 513.23, \"normal_income_amt_m_mean\": 14449.51, \"relationship_risk\": 0, \"half_year_interest_amt\": \"\", \"half_year_balance_amt\": \"\", \"year_interest_amt\": \"\", \"q_2_balance_amt\": 0, \"q_3_balance_amt\": 0, \"year_interest_balance_prop\": \"\", \"q_4_interest_balance_prop\": \"\", \"income_net_rate_compare_2\": 0.89, \"income_rank1_amt\": 35185.43, \"income_rank2_amt\": \"\", \"income_rank3_amt\": \"\", \"income_rank4_amt\": \"\", \"income_rank_2_cnt_prop\": 0.0, \"expense_rank_6_avg_gap\": \"\", \"income_rank_9_avg_gap\": \"\", \"expense_rank_10_avg_gap\": \"\", \"enterprise_3_income_amt\": 0.0, \"fam_unstable_cnt\": 0, \"income_mean\": 13.35, \"income_mean_sigma_2right\": 148.68, \"income_std\": 67.66, \"expend_std\": 324.89, \"daily_max_income_mean\": 194.0, \"pty_company_income_amt\": 0.0, \"pty_company_expense_cnt_prop\": 0.0, \"daily_bal_mean\": 922.9087193460474, \"daily_max_income_max\": 3000.0, \"consume_repay_cnt_r3m\": -999, \"consume_repay_cnt_r6m\": -999, \"third_loan_cnt_mean\": 0, \"third_repay_cnt_mean\": 0, \"unbank_repay_type_cnt_r3m\": 0, \"private_loan_mean_his\": 0, \"consume_loan_cnt_r6m\": 0, \"bank_repay_cnt_r6m\": 0, \"half_year_bal_d_mean\": 220.24, \"inter_bal_prop_half_year\": 0.12, \"year_inter_d_mean\": 79.98, \"other_bank_is_non_borrower_or_spouse_account\": 0, \"other_bank_duration_under_150_days\": 0, \"other_bank_date_gap_over_32_days\": 0, \"combined_repayment_ratio_over_60_percent\": 0.0, \"low_net_operational_income_under_10k\": 0, \"transactions_gap_over_32_days\": false, \"recent_loan_institution_count_over_6\": 0, \"recent_non_bank_repayments_over_5\": 0, \"low_daily_balance_under_4k\": 902.04, \"weak_fund_mobilization_ability_under_10k\": 349.7, \"recent_funding_pressure_over_12_transactions\": 0, \"low_weighted_balance_under_2_21\": 0.34, \"own_bank_is_non_borrower_or_spouse_account\": 0, \"own_bank_duration_under_150_days\": 0, \"own_bank_date_gap_over_32_days\": 0, \"own_bank_repayment_ratio_over_60_percent\": 1, \"avg_interest_daily_balance\": 79.98, \"avg_daily_balance\": 902.037775, \"business_income\": 0.0, \"top_10_deposits_ratio\": 0, \"business_income_other_bank\": 72810.0, \"top10_deposit_ratio_other_bank\": 0.49, \"net_inflow_last_year\": 72810.0, \"net_income_last_year_all_banks\": 72810.0, \"a1\": 26.66, \"large_income_cnt\": 59, \"large_income_period\": 6, \"base_date\": \"2025-02-05\", \"base_idno\": \"652123197310150042\", \"base_gender\": 2, \"base_age\": 51, \"base_black\": 0, \"base_type\": \"U_PERSONAL\", \"user_type\": \"PERSONAL\", \"base_phone\": \"15299877450\", \"product_code\": \"08001\", \"base_marry_state\": \"UNKNOWN\", \"strategy\": \"01\", \"education\": \"\", \"auth_status\": \"AUTHORIZED\", \"base_idno_4\": \"6521\", \"base_idno_6\": \"652123\", \"base_industry\": \"\", \"tracking_trans\": 1}}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("WLMQ_TRANS_FLOW", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

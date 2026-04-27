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
public class ZDTransFlowStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "zd_trans_flow/trans_low.drl",
            "zd_trans_flow/trans_careful.drl",
            "zd_trans_flow/trans_refuse.drl",
            "zd_trans_flow/trans_model.drl",
            "zd_trans_flow/trans_score_package.drl",
            "zd_trans_flow/trans_risk_conclusion.dmn",
            "zd_trans_flow/xj_trans_risk_tips.dmn",
            "zd_trans_flow/trans_score_level.dmn",
            "zd_trans_flow/ZD_TRANS_FLOW.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q908795085569818624\", \"ProcessCode\": \"ZD_TRANS_FLOW\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"51001\", \"report_req_no\": 0, \"interest_half\": 0, \"interest_year\": 0, \"balance_half\": 0, \"balance_year\": 0, \"mean_half\": 0, \"mean_year\": 0, \"normal_income_amt\": 7576856.9, \"normal_expense_amt\": -226957.0, \"net_income_amt\": 7349899.9, \"top_three_opponent\": 1.0, \"unusual_trans_cnt\": 0, \"trans_cnt\": 1, \"unusual_trans_rate\": 0.0, \"quarter_1_amt\": 0.0, \"quarter_2_amt\": 0.0, \"quarter_3_amt\": 2.0, \"quarter_4_amt\": 0.0, \"mean_quarter_amt\": 0.5, \"std_quarter_amt\": 1.0, \"rate_quarter\": 2.0, \"income_loanable\": 0, \"cost_loanable\": 0, \"a2\": 0, \"b2\": 0, \"b3\": 0, \"b4\": 0, \"funds_max\": 52000.0, \"funds_min\": 32000.0, \"c\": 0, \"credit\": 0, \"trans_flow_src_type\": 0, \"business_income_amt_1y\": 0.0, \"last_quarter_interest_amt\": 0, \"latest_quarter_interest_amt\": 0, \"interest_daily_amt\": 0, \"apply_amt\": 400000.0, \"pawn_cnt\": 0, \"medical_cnt\": 0, \"court_cnt\": 0, \"insure_cnt\": 0, \"night_trans_cnt\": 2, \"night_atm_trans_cnt\": 0, \"fam_unstab_cnt\": 0, \"balance_mean\": 47348.71, \"balance_max\": 436541.36, \"balance_max_0_to_5\": 49892.36, \"all_relations_expense_cnt_prop\": 0.4109, \"normal_expense_amt_m_std\": 313928.15, \"balance_0_5_prop\": 0.27, \"income_0_5_prop\": 0.85, \"balance_min_weight\": 0.0, \"balance_max_weight\": 0.0, \"income_max_weight\": 1.71, \"normal_income_mean\": 2.0, \"normal_income_amt_d_mean\": 2.0, \"normal_income_amt_m_mean\": 2.0, \"relationship_risk\": 0, \"half_year_interest_amt\": \"\", \"half_year_balance_amt\": \"\", \"year_interest_amt\": \"\", \"q_2_balance_amt\": 0, \"q_3_balance_amt\": 0, \"year_interest_balance_prop\": \"\", \"q_4_interest_balance_prop\": \"\", \"income_net_rate_compare_2\": \"\", \"income_rank1_amt\": 2.0, \"income_rank2_amt\": \"\", \"income_rank3_amt\": \"\", \"income_rank4_amt\": \"\", \"income_rank_2_cnt_prop\": 0.0, \"expense_rank_6_avg_gap\": \"\", \"income_rank_9_avg_gap\": \"\", \"expense_rank_10_avg_gap\": \"\", \"enterprise_3_income_amt\": 0, \"fam_unstable_cnt\": 0, \"income_mean\": 32556.57, \"income_mean_sigma_2right\": 102161.48, \"income_std\": 34802.45, \"expend_std\": 46520.03, \"daily_max_income_mean\": 41895.16, \"pty_company_income_amt\": 1239966.0, \"pty_company_expense_cnt_prop\": 0.1087, \"daily_bal_mean\": 0.0, \"daily_max_income_max\": 1.71, \"consume_repay_cnt_r3m\": -999, \"consume_repay_cnt_r6m\": -999, \"third_loan_cnt_mean\": 0, \"third_repay_cnt_mean\": 0, \"unbank_repay_type_cnt_r3m\": 0, \"private_loan_mean_his\": 0, \"consume_loan_cnt_r6m\": 0, \"bank_repay_cnt_r6m\": 0, \"large_income_cnt\": 1, \"large_income_period\": 1, \"base_date\": \"2023-10-09\", \"base_idno\": \"352123197112076549\", \"base_gender\": 2, \"base_age\": 51, \"base_black\": 0, \"base_type\": \"U_PERSONAL\", \"user_type\": \"PERSONAL\", \"base_phone\": \"13918669948\", \"product_code\": \"08001\", \"base_marry_state\": \"UNKNOWN\", \"strategy\": \"01\", \"education\": \"\", \"auth_status\": \"AUTHORIZED\", \"base_idno_4\": \"3521\", \"base_idno_6\": \"352123\", \"base_industry\": \"\", \"base_apply_amo\": 400000.0, \"tracking_trans\": 1}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("ZD_TRANS_FLOW", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

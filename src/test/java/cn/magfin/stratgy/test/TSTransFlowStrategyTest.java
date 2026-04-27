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
public class TSTransFlowStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "bbg_trans_flow/trans_low.drl",
            "bbg_trans_flow/trans_careful.drl",
            "bbg_trans_flow/trans_refuse.drl",
            "bbg_trans_flow/bbg_trans_risk_tips.dmn",
            "bbg_trans_flow/BBG_TRANS_FLOW.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': '01037698600588705792', 'ProcessCode': 'BBG_TRANS_FLOW'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '51001', 'report_req_no':0,'interest_half': 489557.58,'interest_year': '', 'balance_half': 448544.63, 'balance_year': '', 'mean_half': 448544.63, 'mean_year': '','normal_income_amt': 14210215.65,'normal_expense_amt': -1955970.44,'net_income_amt': 12254245.21, 'top_three_opponent': 0.5,'unusual_trans_cnt': 0, 'trans_cnt': 997, 'unusual_trans_rate': 0.0, 'quarter_1_amt': 8783965.92, 'quarter_2_amt': 6424622.37, 'quarter_3_amt': 0.0,'quarter_4_amt': 4243669.36, 'mean_quarter_amt': 4863064.41, 'std_quarter_amt': 3734745.76, 'rate_quarter': 0.77, 'income_loanable': 0, 'cost_loanable': 0, 'a1': 448544.63, 'a2': 0, 'b2': 0, 'b3': 0, 'b4': 0,'funds_max': 266000.0, 'funds_min': 216000.0, 'c': 0, 'credit': 0, 'trans_flow_src_type': 0, 'apply_amt': 0, 'pawn_cnt': 0, 'medical_cnt': 0, 'court_cnt': 0, 'insure cnt': 0, 'night_trans_cnt': 0,'night_atm_trans_cnt': 0, 'fam_unstab_cnt': 0, 'balance_mean': 632451.2, 'balance_max': 3304728.61, 'balance_max_0_to_5': 47419.24,'al1_relations_expense_cnt_prop': 0.0, 'normal_expense_amt_m_std': 1031816.11,'balance_0_5_prop': 0.01, 'income_0_5_prop': 0.38, 'balance_min_weight': 361913.58,'balance_max_weight': 614022.92, 'income_max_weight': 223214.29,'normal_income mean': 137963.26,'normal_income_amt_d_mean': 78509.48,'normal_income_amt_m_mean': 2030030.81, 'relationship_risk': 1, 'half_year_interest_amt': '', 'half_year_balance_amt': '', 'year_interest_amt': '', 'q_2_balance_amt': 0, 'q_3_balance_amt': 0,'year_interest_balance_prop': '', 'q_4_interest_balance_prop': '', 'income_net_rate_compare_2': 1.85, 'income_rank1_amt': 3518296.38, 'income_rank2_amt': 1940000.0,'income_rank3_amt': 1650000.0, 'income_rank4_amt':1600000.0, 'income_rank_2_cnt_prop': 0.12, 'expense_rank_6_avg_gap': 38.5, 'income_rank_9_avg_gap': 123.0, 'expense_rank_10_avg_gap': 77.5, 'enterprise_3_income_amt': 0, 'fam_unstable_cnt': 0,'income_mean': 173680.87, 'income_mean_sigma_2right': 838779.28, 'income_std': 332549.2, 'expend_std': 54155.42, 'daily_max_income_mean': 247174.68,'pty_company_income_amt': 0.0,'pty_company_expense_cnt_prop': 0.0, 'daily_bal_mean':462147.8488524589,'daily_max_income_max': 223214.29, 'consume_repay_cnt_r3m': -999, 'consume_repay_cnt_r6m': -999, 'third_loan_cnt_mean': 0, 'third_repay_cnt_mean': 0, 'unbank_repay_type_cnt_r3m': 3,'private_loan_mean_his': 2236042.0, 'consume_loan_cnt_r6m': 0, 'bank_repay_cnt_r6m': 11, 'flow_start_date': '2023-12-06','flow_end_date': '2024-06-05','flow_diff_days': 182, 'business_income_amt_1y': 1421.02,'half_year_bal_d_mean': 448544.63, 'interest_daily_amt': 48.96, 'last_quarter_interest_amt': 0.0, 'latest_quarter_interest_amt': 367.26, 'inter_bal_prop_half_year': '', 'interest_mean': 244778.79,'year_inter_d_mean': 0, 'large_income_cnt': 6, 'large_income_period': 3, 'base_date': '2024-09-29', 'base_idno': '456465132', 'base_gender': 0, 'base_age': 0,'base_black': 0, 'base_type': 'U_PERSONAL', 'user_type':'PERSONAL', 'base_phone': '','product_code': '08001', 'base_marry_state': 'UNKNOWN','strategy': '01', 'education': '', 'auth_status': 'AUTHORIZED','base_idno_4': '', 'base_idno_6': '','base_industry': '','segment_name': 'trans', 'tracking_trans': 1}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("BBG_TRANS_FLOW", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

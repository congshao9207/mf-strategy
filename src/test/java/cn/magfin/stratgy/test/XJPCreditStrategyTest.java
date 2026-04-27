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
public class XJPCreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "xj_pcredit_wlmq/pcredit_careful.drl",
            "xj_pcredit_wlmq/pcredit_model.drl",
            "xj_pcredit_wlmq/pcredit_refuse.drl",
            "xj_pcredit_wlmq/pcredit_special.drl",
            "xj_pcredit_wlmq/pcredit_score_package.drl",
            "xj_pcredit_wlmq/credit_rep_risk_conclusion.dmn",
            "xj_pcredit_wlmq/xj_wlmq_credit_rep_risk_tips.dmn",
            "xj_pcredit_wlmq/credit_rep_score_level.dmn",
            "xj_pcredit_wlmq/XJ_CREDIT_REP_WLMQ.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1031315488585711616', 'ProcessCode': 'XJ_CREDIT_REP_WLMQ'}, 'Body': {'Application': {'Variables': {'ad_penalty_record': 0, 'all_house_car_loan_reg_cnt': 2, 'all_house_car_loan_reg_cnt_temp': 0.26, 'annual_debt': 454224.0, 'bus_loan_now_overdue_money': 0.0, 'business_loan_average_3year_overdue_cnt': 0, 'business_loan_average_5year_ago_overdue_cnt': 0, 'business_loan_average_overdue_cnt': 0, 'business_loan_overdue_money': 0.0, 'consume_loan_now_overdue_money': 0.0, 'credit_activated_number': 5, 'credit_bad_cnt': 0, 'credit_card_total_used_limit': 58647.0, 'credit_financial_tension': 4.08, 'credit_financial_tension_temp': 0.704, 'credit_fiveLevel_a_level_cnt': 0, 'credit_fiveLevel_b_level_cnt': 0, 'credit_fiveLevel_c_level_cnt': 0, 'credit_marriage_status': '1', 'credit_max_overdue_2year': 0, 'credit_min_payed_number': 3, 'credit_min_repay_cnt': 3, 'credit_now_overdue_cnt': 0, 'credit_now_overdue_money': 0, 'credit_overdrawn_2card': 3, 'credit_overdue_2year': 0, 'credit_overdue_5year': 0, 'credit_overdue_5year_temp': -0.448, 'credit_overdue_max_month': 0, 'credit_status_b_level_cnt': 0, 'credit_status_bad_cnt_2y': 0, 'credit_status_legal_cnt': 0, 'credit_total_overdue_cnt': 0, 'divorce_50_female': 0, 'divorce_55_male': 0, 'enforce_record': 0, 'existing_line_credit_our_bank': 0, 'extension_number': 0, 'guar_2times_apply': 0, 'guarantee_amont': 0.0, 'house_loan_pre_settle': 0, 'if_cert_no': 0, 'if_employee': 0, 'if_live_addr': 0, 'if_marriage': 0, 'if_name': 1, 'if_official': 0, 'if_postal_addr': 0, 'if_residence_addr': 0, 'if_spouse_cert_no': 0, 'if_spouse_name': 0, 'judgement_record': 0, 'l_m_critical_score': 510, 'large_loan_2year_overdue_cnt': 0, 'loan_approval_year1': 28, 'loan_approval_year1_temp': -0.945, 'loan_consume_20w_unsettled_org_cnt': 3, 'loan_consume_overdue_2year': 0, 'loan_consume_overdue_5year': 0, 'loan_credit_query_1month_cnt': 2, 'loan_credit_query_3month_cnt': 6, 'loan_credit_small_loan_query_3month_cnt': 1, 'loan_doubtful': 0, 'loan_doubtful_org': '', 'loan_fiveLevel_a_level_cnt': 0, 'loan_fiveLevel_b_level_cnt': 0, 'loan_max_overdue_month': 0, 'loan_now_overdue_cnt': 0, 'loan_now_overdue_money': 0.0, 'loan_overdue_2times_cnt': 0, 'loan_overdue_2year_cnt': 0, 'loan_scured_five_a_level_abnormality_cnt': 0, 'loan_scured_five_b_level_abnormality_cnt': 0, 'loan_status_b_level_cnt': 0, 'loan_status_bad_cnt': 0, 'loan_status_legal_cnt': 0, 'loan_total_overdue_cnt': 0, 'm_h_critical_score': 720, 'marriage_status': 0, 'new_org_5w_6m': 2, 'no_loan': 0, 'out_result': 'D', 'out_strategyBranch': '41001', 'phone_alt': 1, 'public_sum_count': 0, 'query_cnt_6m': 9, 'rel_repay_cnt': 0, 'report_id': '1064561723459112960', 'rhzx_business_loan_3year_ago_overdue_cnt': 0, 'rhzx_business_loan_3year_overdue_cnt': 0, 'rhzx_business_loan_5year_overdue_cnt': 0, 'rhzx_business_loan_overdue_cnt': 0,  'risk_level': 5, 'score': 480, 'score_level': 'D', 'segment_name': 'rule_intercept', 'single_bus_loan_overdue_2year_cnt': 0, 'single_car_loan_overdue_cnt_2y': 0, 'single_car_overdue_2year_cnt': 0, 'single_consume_loan_overdue_2year_cnt': 0, 'single_consume_loan_overdue_cnt_2y': 0, 'single_consume_overdue_2year_cnt': 0, 'single_credit_or_loan_3year_overdue_max_month': 0, 'single_credit_or_loan_5year_overdue_max_month': 0, 'single_credit_overdue_2year_cnt': 0, 'single_credit_overdue_cnt_2y': 0, 'single_day_max_query_cnt_6m': 2, 'single_house_loan_overdue_cnt_2y': 0, 'single_house_overdue_2year_cnt': 0, 'single_loan_overdue_2year_cnt': 0, 'single_semi_credit_card_3year_overdue_max_month': 0, 'single_semi_credit_overdue_2year_cnt': 0, 'strategy_belong_to': 'fkns', 'tax_record': 0, 'total_bank_credit_limit': 1268213.0, 'total_bank_loan_balance': 1073885.0, 'total_consume_loan_overdue_cnt_5y': 0, 'total_consume_loan_overdue_money_5y': 0, 'total_credit_avg_used_6m': 57869.0, 'total_credit_card_limit': 57500.0, 'total_credit_debt': 363786.0, 'total_credit_min_repay_cnt': 3, 'total_credit_quota_used': 58647.0, 'total_credit_used_rate': '101%', 'total_semi_credit_avg_used_6m': 0, 'total_semi_credit_card_limit': 0, 'total_semi_credit_quota_used': 0, 'unbank_query_cnt_3m': 2, 'unbank_query_cnt_6m': 3, 'uncancelled_credit_organization_number': 3, 'unsettled_busLoan_agency_number': 2, 'unsettled_busLoan_total_cnt': 2, 'unsettled_business_loan_org_avg_amt': 132500.0, 'unsettled_business_loan_org_cnt': 2, 'unsettled_consume_agency_cnt': 4, 'unsettled_consume_total_amount': 102100.0, 'unsettled_consume_total_cnt': 8, 'unsettled_house_loan_number': 1, 'unsettled_house_loan_number_temp': -0.865, 'unsettled_loan_agency_number': 6, 'unsettled_loan_number': 11, 'unsettled_loan_number_temp': 0.668, 'unsettled_small_loan_org_cnt': 3}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("XJ_CREDIT_REP_WLMQ", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

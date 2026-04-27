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
public class XJ_XFD_PCreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "xj_pcredit_xfd/pcredit_careful.drl",
            "xj_pcredit_xfd/pcredit_model.drl",
            "xj_pcredit_xfd/pcredit_refuse.drl",
            "xj_pcredit_xfd/pcredit_score_package.drl",
            "xj_pcredit_xfd/credit_rep_risk_conclusion.dmn",
            "xj_pcredit_xfd/xj_xfd_credit_rep_risk_tips.dmn",
            "xj_pcredit_xfd/credit_rep_score_level.dmn",
            "xj_pcredit_xfd/XJ_CREDIT_REP_XFD.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1070076185922404352', 'ProcessCode': 'XJ_CREDIT_REP_XFD'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '41005', 'report_id': '1066417515065905152', 'rhzx_business_loan_overdue_cnt': 0, 'public_sum_count': 0, 'credit_fiveLevel_a_level_cnt': 0, 'loan_fiveLevel_a_level_cnt': 0, 'business_loan_average_overdue_cnt': 0, 'large_loan_2year_overdue_cnt': 0, 'credit_now_overdue_money': 0, 'loan_now_overdue_money': 1000.0, 'credit_overdue_max_month': 0, 'single_house_overdue_2year_cnt': 0, 'single_car_overdue_2year_cnt': 0, 'single_consume_overdue_2year_cnt': 0, 'loan_credit_query_3month_cnt': 5, 'credit_overdrawn_2card': 0, 'credit_card_total_used_limit': 4483.0, 'total_credit_used_rate': '89%', 'total_credit_min_repay_cnt': 0, 'credit_overdue_5year': 0, 'loan_consume_overdue_5year': 0, 'credit_max_overdue_2year': 0, 'unsettled_busLoan_agency_number': 0, 'loan_credit_small_loan_query_3month_cnt': 1, 'unsettled_consume_agency_cnt': 5, 'divorce_50_female': 0, 'divorce_55_male': 0, 'credit_fiveLevel_b_level_cnt': 0, 'loan_fiveLevel_b_level_cnt': 0, 'loan_scured_five_a_level_abnormality_cnt': 0, 'extension_number': 0, 'enforce_record': 0, 'unsettled_consume_total_cnt': 8, 'credit_financial_tension': 0.9, 'credit_activated_number': 1, 'credit_min_payed_number': 0, 'uncancelled_credit_organization_number': 1, 'credit_fiveLevel_c_level_cnt': 0, 'loan_scured_five_b_level_abnormality_cnt': 0, 'unsettled_busLoan_total_cnt': 0, 'marriage_status': 0, 'credit_marriage_status': '2', 'judgement_record': 0, 'loan_doubtful': 0, 'loan_doubtful_org': '', 'guarantee_amont': 0.0, 'unsettled_loan_agency_number': 6, 'unsettled_consume_total_amount': 80367.0, 'tax_record': 0, 'ad_penalty_record': 0, 'business_loan_overdue_money': 0, 'loan_overdue_2times_cnt': 0, 'loan_now_overdue_cnt': 0, 'loan_total_overdue_cnt': 0, 'loan_max_overdue_month': 0, 'credit_now_overdue_cnt': 0, 'credit_total_overdue_cnt': 0, 'single_credit_overdue_cnt_2y': 0, 'single_house_loan_overdue_cnt_2y': 0, 'single_car_loan_overdue_cnt_2y': 0, 'single_consume_loan_overdue_cnt_2y': 0, 'total_consume_loan_overdue_cnt_5y': 0, 'total_consume_loan_overdue_money_5y': 0, 'total_bank_credit_limit': 258187.0, 'total_bank_loan_balance': 120771.0, 'if_name': 1, 'phone_alt': 1, 'if_cert_no': 0, 'if_marriage': 0, 'if_postal_addr': 0, 'if_residence_addr': 0, 'if_live_addr': 0, 'if_employee': 0, 'if_official': 0, 'if_spouse_name': 0, 'if_spouse_cert_no': 0, 'no_loan': 0, 'house_loan_pre_settle': 0, 'guar_2times_apply': 0, 'all_house_car_loan_reg_cnt': 1, 'unsettled_loan_number': 9, 'unsettled_house_loan_number': 0, 'loan_approval_year1': 18, 'credit_status_bad_cnt_2y': 0, 'credit_bad_cnt': 0, 'credit_status_legal_cnt': 0, 'credit_status_b_level_cnt': 0, 'loan_status_bad_cnt': 1, 'loan_status_legal_cnt': 1, 'loan_status_b_level_cnt': 1, 'consume_loan_now_overdue_money': 1000.0, 'bus_loan_now_overdue_money': 0, 'single_bus_loan_overdue_2year_cnt': 0, 'single_consume_loan_overdue_2year_cnt': 0, 'per_credit_debt_amt': '[{\"loan_balance\":632.0,\"loan_date\":\"2023-06-06\",\"joint_loan_mark\":0},{\"loan_balance\":4246.0,\"loan_date\":\"2024-08-27\",\"joint_loan_mark\":0},{\"loan_balance\":800.0,\"loan_date\":\"2024-11-19\",\"joint_loan_mark\":0},{\"loan_balance\":10841.0,\"loan_date\":\"2024-10-27\",\"joint_loan_mark\":0},{\"loan_balance\":756.0,\"loan_date\":\"2024-09-26\",\"joint_loan_mark\":0},{\"loan_balance\":9508.0,\"loan_date\":\"2024-04-01\",\"joint_loan_mark\":0},{\"loan_balance\":7375.0,\"loan_date\":\"2024-05-31\",\"joint_loan_mark\":0},{\"loan_balance\":886.0,\"loan_date\":\"2022-01-28\",\"joint_loan_mark\":0},{\"loan_balance\":4483.0,\"loan_date\":\"2024-12-03\",\"joint_loan_mark\":0}]', 'single_credit_or_loan_3year_overdue_max_month': 0, 'credit_overdue_2year': 0, 'single_credit_overdue_2year_cnt': 0, 'rhzx_business_loan_3year_ago_overdue_cnt': 0, 'business_loan_average_5year_ago_overdue_cnt': 0, 'loan_overdue_2year_cnt': 0, 'loan_consume_overdue_2year': 0, 'rhzx_business_loan_5year_overdue_cnt': 0, 'single_semi_credit_card_3year_overdue_max_month': 0, 'single_semi_credit_overdue_2year_cnt': 0, 'unsettled_small_loan_org_cnt': 5, 'total_credit_card_limit': 5000.0, 'total_credit_quota_used': 2200.0, 'total_credit_avg_used_6m': 4483.0, 'credit_min_repay_cnt': 0, 'total_semi_credit_card_limit': 0, 'total_semi_credit_quota_used': 0, 'total_semi_credit_avg_used_6m': 0, 'loan_detail_loan_amount': [667.0, 9600.0, 3300.0, 11800.0, 2400.0, 30100.0, 12500.0, 163120.0, 10000.0], 'loan_detail_loan_balance': [632.0, 4246.0, 800.0, 10841.0, 756.0, 9508.0, 7375.0, 83527.0, 886.0], 'loan_detail_account_org': ['小额贷款公司', '消费金融公司', '消费金融公司', '消费金融公司', '小额贷款公司', '商业银行', '商业银行AE', '汽车金融公司ON', '商业银行OZ'], 'loan_detail_loan_type': ['消费贷', '消费贷', '消费贷', '消费贷', '消费贷', '消费贷', '消费贷', '车贷', '消费贷'], 'loan_detail_loan_guarantee_type': ['信用', '信用', '信用', '信用', '信用', '信用', '信用', '抵押', '信用'], 'loan_detail_category': ['正常', '正常', '正常', '正常', '正常', '正常', '正常', '正常', '正常'], 'rel_repay_cnt': 0, 'rel_repay_loan_end_date': [], 'rel_repay_loan_amount': [], 'rel_repay_loan_balance': [], 'loan_consume_20w_unsettled_org_cnt': 5, 'single_credit_or_loan_5year_overdue_max_month': 0, 'single_loan_overdue_2year_cnt': 0, 'loan_credit_query_1month_cnt': 1, 'existing_line_credit_our_bank': 0, 'credit_card_overdue_accounts_count': 1, 'bad_debt': 3, 'credit_card_delinquency_status': 0, 'guarantor_repayment_count': 0, 'asset_disposal_count': 0, 'court_enforcement_records': 0, 'credit_inquiries_24months': 2, 'total_rejections': 1, 'loan_inquiries_24m': 28, 'total_loan_denials': 17, 'frequent_loan_overdue_periods_24m': 0, 'loan_monthly_overdue_amount': 0, 'loan_max_overdue_months': 0, 'loan_overdue_account_count': 0, 'credit_card_monthly_overdue_total': 0, 'credit_card_max_overdue_months': 0, 'credit_card_rejection_count': 0, 'loan_overdue_months': 0, 'loan_rejection_count': 0, 'credit_card_overdue_months': 0, 'credit_card_account_count': 0, 'overdue_accounts_1plus': 1, 'unsettled_loan_accounts': 9, 'credit_car_current_overdue_amount': 1000.0, 'credit_card_avg_usage_6months': 50000.0, 'credit_card_utilization_rate': 0, 'loan_overdue_3m_count': 0, 'credit_card_current_utilization': 0.44, 'loan_avg_credit_limit': 61873.33, 'loan_max_current_overdue': 1000.0, 'loan_open_accounts_6m': 4, 'overdue_accounts_2y': 0, 'loan_application_count_1m': 1, 'loan_application_count_6m': 10, 'credit_card_usage_rate': 1.0, 'loan_open_accounts_12m': 6, 'excessive_nonbank_lenders': 2, 'credit_card_overdraft_rate': 0.8966, 'total_credit_limit': 5000.0, 'large_overdue_2years': 0, 'active_credit_cards_balance': 1, 'consumer_loan_issuance_avg': 7008.8, 'num_analysis_score': 9999, 'business_loan_average_3year_overdue_cnt': 0, 'loan_detail_loan_date': ['2023-06-06', '2024-08-27', '2024-11-19', '2024-10-27', '2024-09-26', '2024-04-01', '2024-05-31', '2022-01-28', '2022-01-28'], 'loan_detail_end_date': ['2026-04-29', '2029-07-31', '2027-11-19', '2025-10-27', '2099-12-31', '2025-04-05', '2025-05-31', '2027-01-28', '2025-01-28'], 'loan_detail_joint_marker': ['0', '0', '0', '0', '0', '0', '0', '0', '0'], 'segment_name': 'rule_intercept'}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("XJ_CREDIT_REP_XFD", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

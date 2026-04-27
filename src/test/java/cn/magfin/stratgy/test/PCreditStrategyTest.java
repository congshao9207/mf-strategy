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
public class PCreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "pcredit/pcredit_rules.drl",
            "pcredit/pcredit_model.drl",
            "pcredit/pcredit_score_package.drl",
            "pcredit/credit_rep_risk_conclusion.dmn",
            "pcredit/credit_rep_risk_tips_main.dmn",
            "pcredit/credit_rep_risk_tips_guar.dmn",
            "pcredit/credit_rep_strong_rel.dmn",
            "pcredit/CREDIT_REP.bpmn20.xml",
    };

    @Before
    public void init() {
        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1138195091782008832', 'ProcessCode': 'CREDIT_REP'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '41001', 'report_id': '1138177122033078272', 'rhzx_business_loan_overdue_cnt': 0, 'public_sum_count': 0, 'credit_fiveLevel_a_level_cnt': 0, 'loan_fiveLevel_a_level_cnt': 0, 'business_loan_average_overdue_cnt': 0, 'large_loan_2year_overdue_cnt': 0, 'credit_now_overdue_money': 0, 'loan_now_overdue_money': 0.0, 'credit_overdue_max_month': 0, 'single_house_overdue_2year_cnt': 0, 'single_car_overdue_2year_cnt': 0, 'single_consume_overdue_2year_cnt': 0, 'loan_credit_query_3month_cnt': 0, 'credit_overdrawn_2card': 0, 'total_credit_used_rate': 0.0439, 'total_credit_min_repay_cnt': 0, 'credit_overdue_5year': 0, 'loan_consume_overdue_5year': 0, 'credit_max_overdue_2year': 0, 'unsettled_busLoan_agency_number': 1, 'loan_credit_small_loan_query_3month_cnt': 0, 'unsettled_consume_agency_cnt': 1, 'divorce_50_female': 0, 'divorce_55_male': 0, 'credit_fiveLevel_b_level_cnt': 0, 'loan_fiveLevel_b_level_cnt': 0, 'loan_scured_five_a_level_abnormality_cnt': 0, 'extension_number': 0, 'enforce_record': 0, 'unsettled_consume_total_cnt': 1, 'credit_financial_tension': 0.04, 'credit_activated_number': 9, 'credit_min_payed_number': 0, 'uncancelled_credit_organization_number': 7, 'credit_fiveLevel_c_level_cnt': 0, 'loan_scured_five_b_level_abnormality_cnt': 0, 'unsettled_busLoan_total_cnt': 1, 'marriage_status': 0, 'credit_marriage_status': '2', 'judgement_record': 0, 'loan_doubtful': 0, 'loan_doubtful_org': '', 'guarantee_amont': 0.0, 'unsettled_loan_agency_number': 2, 'unsettled_consume_total_amount': 60000.0, 'tax_record': 0, 'ad_penalty_record': 0, 'business_loan_overdue_money': 0.0, 'loan_overdue_2times_cnt': 0, 'loan_now_overdue_cnt': 0, 'loan_total_overdue_cnt': 0, 'loan_max_overdue_month': 0, 'credit_now_overdue_cnt': 0, 'credit_total_overdue_cnt': 0, 'single_credit_overdue_cnt_2y': 0, 'single_house_loan_overdue_cnt_2y': 0, 'single_car_loan_overdue_cnt_2y': 0, 'single_consume_loan_overdue_cnt_2y': 0, 'total_consume_loan_overdue_cnt_5y': 0, 'total_consume_loan_overdue_money_5y': 0, 'total_bank_credit_limit': 1665500.0, 'total_bank_loan_balance': 511734.0, 'if_name': 1, 'phone_alt': 1, 'if_cert_no': 0, 'if_marriage': 1, 'if_postal_addr': 1, 'if_residence_addr': 1, 'if_live_addr': 1, 'if_employee': 0, 'if_official': 0, 'if_spouse_name': 0, 'if_spouse_cert_no': 0, 'no_loan': 0, 'house_loan_pre_settle': 0, 'guar_2times_apply': 0, 'all_house_car_loan_reg_cnt': 1, 'unsettled_loan_number': 2, 'unsettled_house_loan_number': 0, 'loan_approval_year1': 0, 'credit_status_bad_cnt': 0, 'credit_status_legal_cnt': 0, 'credit_status_b_level_cnt': 0, 'loan_status_bad_cnt': 0, 'loan_status_legal_cnt': 0, 'loan_status_b_level_cnt': 0, 'consume_loan_now_overdue_money': 0.0, 'bus_loan_now_overdue_money': 0.0, 'single_bus_loan_overdue_2year_cnt': 0, 'single_consume_loan_overdue_2year_cnt': 0, 'per_credit_debt_amt': '[{\"loan_balance\":100.0,\"loan_date\":\"2021-08-06\",\"joint_loan_mark\":0},{\"loan_balance\":13200.0,\"loan_date\":\"2025-07-03\",\"joint_loan_mark\":0}]', 'single_credit_or_loan_3year_overdue_max_month': 0, 'credit_overdue_2year': 0, 'single_credit_overdue_2year_cnt': 0, 'rhzx_business_loan_3year_ago_overdue_cnt': 0, 'business_loan_average_3year_ago_overdue_cnt': 0, 'loan_consume_overdue_2year': 0, 'rhzx_business_loan_3year_overdue_cnt': 0, 'single_semi_credit_card_3year_overdue_max_month': 0, 'single_semi_credit_overdue_2year_cnt': 0, 'unsettled_small_loan_org_cnt': 0, 'total_credit_card_limit': 300500.0, 'total_credit_quota_used': 11672.0, 'total_credit_avg_used_6m': 13188.0, 'credit_min_repay_cnt': 0, 'total_semi_credit_card_limit': 0, 'total_semi_credit_quota_used': 0, 'total_semi_credit_avg_used_6m': 0, 'loan_detail_loan_amount': [], 'loan_detail_loan_balance': [], 'loan_detail_account_org': [], 'loan_detail_loan_type': [], 'loan_detail_loan_guarantee_type': [], 'loan_detail_category': [], 'rel_repay_cnt': 0, 'rel_repay_loan_end_date': [], 'rel_repay_loan_amount': [], 'rel_repay_loan_balance': [], 'loan_consume_20w_unsettled_org_cnt': 1, 'credit_institutions_count': 0, 'business_loan_average_3year_overdue_cnt': 0, 'zj_total_credit_used_rate_score': 4, 'zj_repay_score': 0, 'zj_query_score': 0, 'zj_business_loan_score': 100, 'zj_consume_loan_score': 100, 'zj_credit_card_score': 0, 'zj_debt_card_score': 0, 'zj_single_credit_card_score': 0, 'zj_singel_debt_card_score': 0, 'zj_evil_score': 100, 'zj_business_evil_score': 100, 'zj_org_score': 1200, 'related_3_company': '北京天晟华兴商贸有限公司', 'single_loan_overdue_2year_cnt': 0, 'loan_detail': [{'loan_type_redefine': '银行负债-消费性贷款（除房贷、车贷）', 'borrower': '张本宝', 'loan_amount': 6.0, 'loan_balance': 0.01, 'account_org': '商业银行\"YZ\"', 'loan_guarantee_type_redefine': '信用', 'category_redefine': '正常', 'loan_date': '2021-08-06', 'end_date': '2099-12-31'}, {'loan_type_redefine': '银行负债-经营性贷款', 'borrower': '张本宝', 'loan_amount': 50.0, 'loan_balance': 50.0, 'account_org': '商业银行\"HW\"', 'loan_guarantee_type_redefine': '信用', 'category_redefine': '正常', 'loan_date': '2023-05-05', 'end_date': '2023-11-05'}], 'credit_detail': [{'credit_borrower': '张本宝', 'total_limit': 30.05, 'total_credit_quota_used': 1.17, 'total_credit_avg_used_6m': 1.32, 'total_semi_credit_quota_used': 0, 'total_semi_credit_avg_used_6m': 0, 'total_overdue_amt': 0.0}], 'unsettled_busLoan_agency_number_re_guar': 1, 'unsettled_busLoan_org_avg_re_guar': 500000.0, 'house_loan': 0, 'unsettled_org_re_house_car_cnt': 2, 'total_credit_usage_rate': 0.04, 'industry': 'F5117', 'rel_type': 'MAIN', 'prd_typ': 3}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("CREDIT_REP", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

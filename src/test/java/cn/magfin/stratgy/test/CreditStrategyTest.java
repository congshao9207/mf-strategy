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
 * @created: 12/25/20
 * @package: PACKAGE_NAME
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/25/20
 * @IDETools: IDEA
 * @description:
 */
public class CreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "xj_mn_e_loan_pcredit/pcredit.drl",
            "xj_mn_e_loan_pcredit/pcredit_model.drl",
            "xj_mn_e_loan_pcredit/pcredit_score_package.drl",
            "xj_mn_e_loan_pcredit/xj_mn_pcredit.dmn",
            "xj_mn_e_loan_pcredit/XJ_MN_PCREDIT.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\":{\"Header\":{\"InquiryCode\":\"Q1186375644792115200\",\"ProcessVersion\":0,\"ProcessCode\":\"XJ_MN_PCREDIT\",\"OrganizationCode\":null,\"LayoutVersion\":0},\"Body\":{\"Application\":{\"Variables\":{\"ad_penalty_record\":0,\"all_house_car_loan_reg_cnt\":1,\"annual_debt\":0,\"bus_loan_now_overdue_money\":0,\"business_loan_average_2_5year_overdue_cnt\":0,\"business_loan_average_2year_overdue_cnt\":0,\"business_loan_average_3year_overdue_cnt\":0,\"business_loan_average_5year_ago_overdue_cnt\":0,\"business_loan_average_overdue_cnt\":0,\"business_loan_consecutive_default_2_5periods\":0,\"business_loan_consecutive_default_2_periods\":0,\"business_loan_overdue_money\":0,\"consume_loan_now_overdue_money\":20000.0,\"credit_activated_number\":1,\"credit_bad_cnt\":0,\"credit_financial_tension\":0,\"credit_fiveLevel_a_level_cnt\":0,\"credit_fiveLevel_b_level_cnt\":0,\"credit_fiveLevel_c_level_cnt\":0,\"credit_marriage_status\":99,\"credit_max_overdue_2year\":10,\"credit_min_payed_number\":1,\"credit_min_repay_cnt\":0,\"credit_now_overdue_cnt\":2,\"credit_now_overdue_money\":20000.0,\"credit_overdrawn_2card\":0,\"credit_overdue_2year\":11,\"credit_overdue_5year\":11,\"credit_overdue_max_month\":7,\"credit_score_msyh\":\"\",\"credit_special_abnormal_occur\":0,\"credit_status_b_level_cnt\":0,\"credit_status_bad_cnt_2y\":0,\"credit_status_legal_cnt\":1,\"credit_total_overdue_cnt\":11,\"credit_white_user_status\":0,\"current_job_in_nonbank_entities\":0,\"digital_score_too_low\":0,\"divorce_50_female\":0,\"divorce_55_male\":0,\"enforce_record\":0,\"excessive_nonbank_financing_history\":0,\"excessive_nonbank_lenders\":0,\"existing_line_credit_our_bank\":0,\"extension_number\":0,\"guar_2times_apply\":0,\"guarantee_amont\":0.0,\"high_balance_credit_cards\":1,\"high_credit_card_delinq\":0,\"high_nonbank_balance_ratio\":0,\"high_personal_loan_delinq\":0,\"high_quasi_credit_delinq\":0,\"house_loan\":0,\"house_loan_pre_settle\":0,\"if_cert_no\":0,\"if_employee\":0,\"if_has_loan_record\":0,\"if_name\":1,\"if_official\":0,\"inconsistent_employment_info\":0,\"judgement_record\":0,\"large_loan_2year_overdue_cnt\":0,\"loan_approval_year1\":0,\"loan_consume_20w_unsettled_org_cnt\":0,\"loan_consume_overdue_2year\":3,\"loan_consume_overdue_5year\":9,\"loan_credit_query_1month_cnt\":0,\"loan_credit_query_3month_cnt\":0,\"loan_credit_query_6month_cnt\":0,\"loan_credit_small_loan_query_3month_cnt\":0,\"loan_creditcard_consume_overdue_2year\":20,\"loan_creditcard_consume_overdue_6month\":11,\"loan_credit_small_loan_query_3month_cnt\":0,\"loan_creditcard_consume_overdue_2year\":20,\"loan_creditcard_consume_overdue_6month\":11,\"loan_detail_account_org\":[],\"loan_detail_category\":[],\"loan_detail_loan_amount\":[],\"loan_detail_loan_balance\":[],\"loan_detail_loan_guarantee_type\":[],\"loan_detail_loan_type\":[],\"loan_doubtful\":0,\"loan_doubtful_org\":\"\",\"loan_fiveLevel_a_level_cnt\":0,\"loan_fiveLevel_b_level_cnt\":0,\"loan_max_overdue_month\":\"5\",\"loan_now_overdue_cnt\":2,\"loan_now_overdue_money\":20000.0,\"loan_overdue_2times_cnt\":0,\"loan_overdue_2year_cnt\":0,\"loan_overdue_30_days_continuous_within_6_months\":0,\"loan_risk_levels\":0,\"loan_scured_five_a_level_abnormality_cnt\":0,\"loan_scured_five_a_level_risk_cnt\":0,\"loan_scured_five_b_level_abnormality_cnt\":0,\"loan_status_b_level_cnt\":0,\"loan_status_bad_cnt\":0,\"loan_status_legal_cnt\":0,\"loan_total_overdue_cnt\":11,\"m1_count_last_2_years\":6,\"m2_count_last_2_years\":2,\"m3_count_last_2_years\":3,\"marriage_status\":0,\"microloan_company_loan_record\":0,\"new_to_bank_loan\":-1,\"no_loan\":0,\"non_mortgage_loan_count\":0,\"on_loan_has_extension\":0,\"out_strategyBranch\":\"41001\",\"per_credit_debt_amt\":\"[]\",\"public_sum_count\":0,\"relType\":\"MAIN\",\"rel_repay_cnt\":0,\"rel_repay_loan_amount\":[],\"rel_repay_loan_balance\":[],\"rel_repay_loan_end_date\":[],\"report_id\":\"1186309608625541120\",\"rhzx_business_loan_2_5year_overdue_cnt\":0,\"rhzx_business_loan_2year_overdue_cnt\":0,\"rhzx_business_loan_3year_ago_overdue_cnt\":0,\"rhzx_business_loan_5year_overdue_cnt\":0,\"rhzx_business_loan_overdue_cnt\":0,\"segment_name\":\"rule_intercept\",\"self_query_cnt_1m\":0,\"single_bus_loan_overdue_2year_cnt\":0,\"single_car_loan_overdue_cnt_2y\":0,\"single_car_overdue_2year_cnt\":0,\"single_consume_loan_overdue_2year_cnt\":11,\"single_consume_loan_overdue_cnt_2y\":0,\"single_consume_overdue_2year_cnt\":0,\"single_credit_or_loan_3year_overdue_max_month\":0,\"single_credit_or_loan_5year_overdue_max_month\":7,\"single_credit_or_loan_6m_overdue_max_month\":0,\"single_credit_overdue_2year_cnt\":11,\"single_credit_overdue_cnt_2y\":1,\"single_house_loan_overdue_cnt_2y\":1,\"single_house_overdue_2year_cnt\":5,\"single_loan_or_creditcard_overdue_2year_cnt\":7,\"single_loan_or_creditcard_overdue_6month_cnt\":7,\"single_loan_overdue_2year_cnt\":11,\"single_semi_credit_card_3year_overdue_max_month\":0,\"single_semi_credit_overdue_2year_cnt\":0,\"spouse_info_change_3yrs\":0,\"tax_record\":0,\"total_bank_credit_limit\":0,\"total_bank_loan_balance\":0,\"total_consume_loan_overdue_cnt_5y\":9,\"total_consume_loan_overdue_money_5y\":50101.0,\"total_credit_min_repay_cnt\":1,\"total_credit_used_rate\":0,\"total_loan_card_max_overdue_2plus_in_6m\":7,\"total_loan_card_max_overdue_3plus_in_2y\":7,\"total_loan_card_overdue_2plus_in_6m\":13,\"total_loan_card_overdue_6plus_in_2y\":22,\"total_semi_credit_avg_used_6m\":0,\"total_semi_credit_card_limit\":0,\"total_semi_credit_quota_used\":0,\"uncancelled_credit_organization_number\":1,\"unsettled_busLoan_agency_number\":0,\"unsettled_busLoan_agency_number_re_guar\":0,\"unsettled_busLoan_org_avg_re_guar\":0,\"unsettled_busLoan_total_cnt\":0,\"unsettled_business_loan_org_avg_amt\":0,\"unsettled_business_loan_org_cnt\":0,\"unsettled_consume_agency_cnt\":0,\"unsettled_consume_loan_org_cnt\":0,\"unsettled_consume_total_amount\":0.0,\"unsettled_consume_total_cnt\":0,\"unsettled_house_loan_number\":1,\"unsettled_loan_agency_number\":1,\"unsettled_loan_number\":1,\"unsettled_org_re_house_car_cnt\":0,\"unsettled_small_loan_org_cnt\":0},\"Categories\":null}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("XJ_MN_PCREDIT", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

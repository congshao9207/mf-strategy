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
public class NEDPCreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "poc_pcredit/pcredit.drl",
            "poc_pcredit/pcredit_model.drl",
            "poc_pcredit/pcredit_score_package.drl",
            "poc_pcredit/credit_rep_risk_conclusion.dmn",
            "poc_pcredit/credit_rep_score_level.dmn",
            "poc_pcredit/poc_credit_rep_risk_tips.dmn",
            "poc_pcredit/poc_CREDIT_REP.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q873684434103205888\", \"ProcessCode\": \"POC_CREDIT_REP\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"41001\", \"report_id\": \"784472235929899008\", \"rhzx_business_loan_overdue_cnt\": 0, \"public_sum_count\": 1, \"credit_fiveLevel_a_level_cnt\": 0, \"loan_fiveLevel_a_level_cnt\": 11, \"business_loan_average_overdue_cnt\": 0, \"large_loan_2year_overdue_cnt\": 4, \"credit_now_overdue_money\": 20478.0, \"loan_now_overdue_money\": 62774.0, \"credit_overdue_max_month\": 4, \"single_house_overdue_2year_cnt\": 0, \"single_car_overdue_2year_cnt\": 0, \"single_consume_overdue_2year_cnt\": 2, \"loan_credit_query_3month_cnt\": 1, \"credit_overdrawn_2card\": 3, \"total_credit_used_rate\": \"101%\", \"total_credit_min_repay_cnt\": 3, \"credit_overdue_5year\": 7, \"loan_consume_overdue_5year\": 2, \"credit_max_overdue_2year\": 4, \"unsettled_busLoan_agency_number\": 5, \"loan_credit_small_loan_query_3month_cnt\": 0, \"unsettled_consume_agency_cnt\": 1, \"divorce_50_female\": 0, \"divorce_55_male\": 0, \"credit_fiveLevel_b_level_cnt\": 0, \"loan_fiveLevel_b_level_cnt\": 11, \"loan_scured_five_a_level_abnormality_cnt\": 0, \"extension_number\": 0, \"enforce_record\": 0, \"unsettled_consume_total_cnt\": 1, \"credit_financial_tension\": 4.07, \"credit_activated_number\": 6, \"credit_min_payed_number\": 3, \"uncancelled_credit_organization_number\": 4, \"credit_fiveLevel_c_level_cnt\": 0, \"loan_scured_five_b_level_abnormality_cnt\": 0, \"unsettled_busLoan_total_cnt\": 11, \"marriage_status\": 0, \"credit_marriage_status\": \"2\", \"judgement_record\": 0, \"loan_doubtful\": 0, \"loan_doubtful_org\": \"\", \"guarantee_amont\": 2333500.0, \"unsettled_loan_agency_number\": 3, \"unsettled_consume_total_amount\": 37743.0, \"tax_record\": 0, \"ad_penalty_record\": 0, \"business_loan_overdue_money\": 0.0, \"loan_overdue_2times_cnt\": 1, \"loan_now_overdue_cnt\": 11, \"loan_total_overdue_cnt\": 36, \"loan_max_overdue_month\": \"4\", \"credit_now_overdue_cnt\": 3, \"credit_total_overdue_cnt\": 7, \"single_credit_overdue_cnt_2y\": 1, \"single_house_loan_overdue_cnt_2y\": 0, \"single_car_loan_overdue_cnt_2y\": 0, \"single_consume_loan_overdue_cnt_2y\": 0, \"total_consume_loan_overdue_cnt_5y\": 2, \"total_consume_loan_overdue_money_5y\": 9190.0, \"total_bank_credit_limit\": 1697343.0, \"total_bank_loan_balance\": 1290880.0, \"if_name\": 1, \"phone_alt\": 1, \"if_cert_no\": 1, \"if_marriage\": 0, \"if_postal_addr\": 1, \"if_residence_addr\": 1, \"if_live_addr\": 1, \"if_employee\": 0, \"if_official\": 0, \"if_spouse_name\": 1, \"if_spouse_cert_no\": 1, \"no_loan\": 0, \"house_loan_pre_settle\": 0, \"guar_2times_apply\": 0, \"all_house_car_loan_reg_cnt\": 1, \"unsettled_loan_number\": 12, \"unsettled_house_loan_number\": 0, \"loan_approval_year1\": 11, \"credit_status_bad_cnt_2y\": 0, \"credit_bad_cnt\": 0, \"credit_status_legal_cnt\": 0, \"credit_status_b_level_cnt\": 5, \"loan_status_bad_cnt\": 0, \"loan_status_legal_cnt\": 0, \"loan_status_b_level_cnt\": 0, \"consume_loan_now_overdue_money\": 9190.0, \"bus_loan_now_overdue_money\": 53584.0, \"single_bus_loan_overdue_2year_cnt\": 4, \"single_consume_loan_overdue_2year_cnt\": 2, \"per_credit_debt_amt\": 1, \"single_credit_or_loan_3year_overdue_max_month\": 0, \"credit_overdue_2year\": 7, \"single_credit_overdue_2year_cnt\": 4, \"rhzx_business_loan_3year_ago_overdue_cnt\": 0, \"business_loan_average_5year_ago_overdue_cnt\": 0, \"loan_overdue_2year_cnt\": 0, \"loan_consume_overdue_2year\": 2, \"rhzx_business_loan_5year_overdue_cnt\": 0, \"single_semi_credit_card_3year_overdue_max_month\": 0, \"single_semi_credit_overdue_2year_cnt\": 0, \"unsettled_small_loan_org_cnt\": 1, \"total_credit_card_limit\": 144000.0, \"total_credit_quota_used\": 144685.0, \"total_credit_avg_used_6m\": 146575.0, \"credit_min_repay_cnt\": 3, \"total_semi_credit_card_limit\": 0, \"total_semi_credit_quota_used\": 0, \"total_semi_credit_avg_used_6m\": 0, \"loan_detail_loan_amount\": [500000.0, 35000.0, 40000.0, 47000.0, 47000.0, 49000.0, 47000.0, 10000.0, 10000.0, 31000.0, 660000.0, 37743.0], \"loan_detail_loan_balance\": [256595.0, 3052.0, 20498.0, 27984.0, 31850.0, 37204.0, 31593.0, 8368.0, 8368.0, 25940.0, 657000.0, 37743.0], \"loan_detail_account_org\": [], \"loan_detail_loan_type\": [\"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"消费贷\"], \"loan_detail_loan_guarantee_type\": [\"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"保证\", \"信用\"], \"loan_detail_category\": [\"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"正常\", \"关注\"], \"rel_repay_cnt\": 4, \"rel_repay_loan_end_date\": [\"2023-06-06\", \"2022-06-02\", \"2023-07-20\", \"2024-01-25\"], \"rel_repay_loan_amount\": [600000.0, 1500000.0, 1430500.0, 1443650.0], \"rel_repay_loan_balance\": [550000.0, 119336.0, 661651.0, 1002513.0], \"loan_consume_20w_unsettled_org_cnt\": 1, \"single_credit_or_loan_5year_overdue_max_month\": 4, \"single_loan_overdue_2year_cnt\": 4, \"loan_credit_query_1month_cnt\": 0, \"existing_line_credit_our_bank\": 0, \"inconsistent_employment_info\": 0, \"microloan_company_loan_record\": 0, \"excessive_nonbank_financing_history\": 0, \"current_job_in_nonbank_entities\": 0, \"high_balance_credit_cards\": 0, \"high_credit_card_min_payment\": 0, \"high_credit_card_delinq\": 0, \"high_quasi_credit_delinq\": 0, \"high_personal_loan_delinq\": 0, \"loan_risk_levels\": 0, \"loan_scured_five_a_level_risk_cnt\": 0, \"business_loan_average_2year_ago_overdue_cnt\": 0, \"business_loan_average_2_5year_ago_overdue_cnt\": 0, \"loan_credit_query_6month_cnt\": 0, \"rhzx_business_loan_2year_ago_overdue_cnt\": 0, \"rhzx_business_loan_2_5year_ago_overdue_cnt\": 0, \"rhzx_business_loan_3year_overdue_cnt\": 0, \"business_loan_average_3year_overdue_cnt\": 1, \"segment_name\": \"rule_intercept\",\"public_sum_count\":1,\"loan_fiveLevel_b_level_cnt\":1,\"loan_risk_levels\":1,\"business_loan_average_2year_overdue_cnt\":3,\"business_loan_average_2_5year_overdue_cnt\":3,\"credit_now_overdue_money\":1,\"loan_now_overdue_money\":1,\"single_credit_or_loan_5year_overdue_max_month\":4,\"single_credit_overdue_2year_cnt\":6.0,\"single_loan_overdue_2year_cnt\":6.0,\"loan_scured_five_b_level_abnormality_cnt\":1,\"loan_scured_five_a_level_risk_cnt\":1,\"credit_bad_cnt\":1,\"credit_status_legal_cnt\":1,\"credit_status_b_level_cnt\":1,\"loan_status_bad_cnt\":1,\"loan_status_legal_cnt\":1,\"loan_status_b_level_cnt\":1,\"loan_credit_query_3month_cnt\":12.0,\"loan_credit_query_6month_cnt\":13.0,\"self_query_cnt_1m\":3.0,\"credit_overdrawn_2card\":3,\"credit_overdue_2year\":11.0,\"loan_overdue_2year_cnt\":11.0,\"unsettled_busLoan_agency_number\":7.0,\"loan_consume_20w_unsettled_org_cnt\":6.0,\"large_loan_2year_overdue_cnt\":3,\"unsettled_consume_agency_cnt\":6.0,\"enforce_record\":1,\"unsettled_consume_total_cnt\":4.0,\"credit_financial_tension\":3.0,\"credit_activated_number\":9.0,\"credit_min_payed_number\":3.0,\"uncancelled_credit_organization_number\":10.0,\"unsettled_busLoan_total_cnt\":7.0,\"credit_overdue_5year\":18.0,\"marriage_status\":1,\"judgement_record\":1,\"loan_doubtful\":1,\"guarantee_amont\":1000001.0,\"tax_record\":1,\"ad_penalty_record\":1,\"unsettled_consume_total_amount\":248001.0,\"rhzx_business_loan_2year_overdue_cnt\":1,\"rhzx_business_loan_2_5year_overdue_cnt\":1,\"business_loan_consecutive_default_2_periods\":3,\"business_loan_consecutive_default_2_5periods\":3,\"spouse_info_change_3yrs\":3,\"if_spouse_cert_no\":1,\"inconsistent_employment_info\":1,\"phone_alt\":1,\"microloan_company_loan_record\":1,\"excessive_nonbank_financing_history\":6.0,\"excessive_nonbank_financing\":4.0,\"current_job_in_nonbank_entities\":1,\"high_balance_credit_cards\":6,\"credit_min_payed_number\":7,\"high_credit_card_delinq\":3,\"high_quasi_credit_delinq\":3,\"high_personal_loan_delinq\":3,\"loan_overdue_30_days_continuous_within_6_months\":3,\"guarantee_types\":\"22222\"}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("POC_CREDIT_REP", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

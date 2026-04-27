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
public class ZJSQuickLoanDHTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "zj_s_quick_loan_dh_zj/credit.drl",
            "zj_s_quick_loan_dh_zj/policy.drl",
            "zj_s_quick_loan_dh_zj/s_quick_loan_dh_per.dmn",
            "zj_s_quick_loan_dh_zj/ZJ_S_QUICK_LOAN_DH.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q820652294348636160\", \"ProcessCode\": \"ZJ_S_QUICK_LOAN_DH\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"41001\", \"tracking_credit\": 1, \"report_id\": \"777216571243368448\", \"rhzx_business_loan_overdue_cnt\": 0, \"public_sum_count\": 0, \"credit_fiveLevel_a_level_cnt\": 0, \"loan_fiveLevel_a_level_cnt\": 0, \"business_loan_average_overdue_cnt\": 0, \"large_loan_2year_overdue_cnt\": 0, \"credit_now_overdue_money\": 6344.0, \"loan_now_overdue_money\": 0.0, \"credit_overdue_max_month\": 2, \"single_house_overdue_2year_cnt\": 0, \"single_car_overdue_2year_cnt\": 0, \"single_consume_overdue_2year_cnt\": 0, \"loan_credit_query_3month_cnt\": 0, \"credit_overdrawn_2card\": 0, \"total_credit_used_rate\": \"79%\", \"total_credit_min_repay_cnt\": 4, \"credit_overdue_5year\": 8, \"loan_consume_overdue_5year\": 1, \"credit_max_overdue_2year\": 0, \"unsettled_busLoan_agency_number\": 1, \"loan_credit_small_loan_query_3month_cnt\": 0, \"unsettled_consume_agency_cnt\": 5, \"divorce_50_female\": 0, \"divorce_55_male\": 0, \"credit_fiveLevel_b_level_cnt\": 0, \"loan_fiveLevel_b_level_cnt\": 0, \"loan_scured_five_a_level_abnormality_cnt\": 0, \"extension_number\": 0, \"enforce_record\": 0, \"unsettled_consume_total_cnt\": 5, \"credit_financial_tension\": 3.97, \"credit_activated_number\": 4, \"credit_min_payed_number\": 4, \"uncancelled_credit_organization_number\": 4, \"credit_fiveLevel_c_level_cnt\": 0, \"loan_scured_five_b_level_abnormality_cnt\": 0, \"unsettled_busLoan_total_cnt\": 1, \"marriage_status\": 0, \"credit_marriage_status\": \"1\", \"judgement_record\": 0, \"loan_doubtful\": 0, \"loan_doubtful_org\": \"\", \"guarantee_amont\": 0.0, \"unsettled_loan_agency_number\": 6, \"unsettled_consume_total_amount\": 24424.0, \"tax_record\": 0, \"ad_penalty_record\": 0, \"business_loan_overdue_money\": 0, \"loan_overdue_2times_cnt\": 0, \"loan_now_overdue_cnt\": 0, \"loan_total_overdue_cnt\": 1, \"loan_max_overdue_month\": \"1\", \"credit_now_overdue_cnt\": 0, \"credit_total_overdue_cnt\": 10, \"single_credit_overdue_cnt_2y\": 0, \"single_house_loan_overdue_cnt_2y\": 0, \"single_car_loan_overdue_cnt_2y\": 0, \"single_consume_loan_overdue_cnt_2y\": 0, \"total_consume_loan_overdue_cnt_5y\": 1, \"total_consume_loan_overdue_money_5y\": 3264.0, \"total_bank_credit_limit\": 124424.0, \"total_bank_loan_balance\": 97603.0, \"if_name\": 1, \"phone_alt\": 1, \"if_cert_no\": 1, \"if_marriage\": 0, \"if_postal_addr\": 0, \"if_residence_addr\": 0, \"if_live_addr\": 0, \"if_employee\": 0, \"if_official\": 0, \"if_spouse_name\": 0, \"if_spouse_cert_no\": 0, \"no_loan\": 0, \"house_loan_pre_settle\": 0, \"guar_2times_apply\": 0, \"all_house_car_loan_reg_cnt\": 0, \"unsettled_loan_number\": 6, \"unsettled_house_loan_number\": 0, \"loan_approval_year1\": 0, \"credit_status_bad_cnt\": 0, \"credit_status_legal_cnt\": 0, \"credit_status_b_level_cnt\": 0, \"loan_status_bad_cnt\": 0, \"loan_status_legal_cnt\": 0, \"loan_status_b_level_cnt\": 0, \"consume_loan_now_overdue_money\": 0.0, \"bus_loan_now_overdue_money\": 0.0, \"single_bus_loan_overdue_2year_cnt\": 0, \"single_consume_loan_overdue_2year_cnt\": 0, \"per_credit_debt_amt\": 97603.0, \"single_credit_or_loan_3year_overdue_max_month\": 2, \"credit_overdue_2year\": 0, \"single_credit_overdue_2year_cnt\": 0, \"rhzx_business_loan_3year_ago_overdue_cnt\": 0, \"business_loan_average_3year_ago_overdue_cnt\": 0, \"loan_consume_overdue_2year\": 0, \"rhzx_business_loan_3year_overdue_cnt\": 0, \"business_loan_average_3year_overdue_cnt\": 0, \"loan_overdue_2year_cnt\": 0, \"single_loan_overdue_2year_cnt\": 0, \"base_date\": \"2023-02-08\", \"base_idno\": \"350524199211167118\", \"base_gender\": 1, \"base_age\": 30, \"base_black\": 0, \"base_type\": \"U_PERSONAL\", \"user_type\": \"PERSONAL\", \"base_phone\": \"13063036750\", \"product_code\": \"09006\", \"base_marry_state\": \"UNKNOWN\", \"strategy\": \"01\", \"education\": \"\", \"auth_status\": \"AUTHORIZED\", \"base_idno_4\": \"3505\", \"base_idno_6\": \"350524\", \"base_industry\": \"\", \"segment_name\": \"credit\"}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("ZJ_S_QUICK_LOAN_DH", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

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
public class HFnsUnionCreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "hfns_union_credit/credit.drl",
            "hfns_union_credit/ecredit.drl",
            "hfns_union_credit/hfns_union_credit_decision.dmn",
            "hfns_union_credit/hfns_credit_union.bpmn20.xml",
    };

    @Before
    public void init() {
        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q861598968021417984\", \"ProcessCode\": \"hfns_credit_union\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"41009\", \"care_industry\": 0, \"keep_year\": \"2\", \"abnorm_status\": 0, \"on_loan_cnt\": 0, \"on_loan_prop\": 0, \"app_cnt_recent\": 0, \"asset_dispose_amt\": 0, \"advance_amt\": 0, \"overdue_prin\": 0, \"overdue_interest\": 0, \"history_prin_overdue\": 0, \"bad_loan_cnt\": 0, \"care_loan_cnt\": 0, \"loan_detail\": \"正常\", \"postpone_cnt\": 0, \"bad_rr_cnt\": 0, \"care_rr_cnt\": 0, \"bad_done_cnt\": 0, \"care_done_cnt\": 0, \"risk_case_cnt\": 0, \"rhzx_business_loan_3year_overdue_cnt\": 0, \"public_sum_count\": 0, \"loan_fiveLevel_a_level_cnt\": 0, \"credit_now_overdue_money\": 0, \"consume_loan_now_overdue_money\": 0, \"bus_loan_now_overdue_money\": 0.0, \"single_credit_or_loan_3year_overdue_max_month\": 0, \"single_credit_overdue_2year_cnt\": 0, \"single_bus_loan_overdue_2year_cnt\": 0, \"single_consume_loan_overdue_2year_cnt\": 0, \"loan_fiveLevel_b_level_cnt\": 0, \"loan_scured_five_a_level_abnormality_cnt\": 0, \"extension_number\": 0, \"loan_scured_five_b_level_abnormality_cnt\": 0, \"credit_status_bad_cnt\": 0, \"credit_status_legal_cnt\": 0, \"credit_status_b_level_cnt\": 0, \"loan_status_bad_cnt\": 0, \"loan_status_legal_cnt\": 0, \"loan_status_b_level_cnt\": 0, \"if_marriage\": 0, \"loan_credit_query_3month_cnt\": 2, \"credit_overdrawn_2card\": 0, \"credit_overdue_2year\": 0, \"loan_consume_overdue_2year\": 0, \"unsettled_busLoan_agency_number\": 3, \"large_loan_2year_overdue_cnt\": 0, \"enforce_record\": 0, \"unsettled_consume_agency_cnt\": 0, \"unsettled_consume_total_cnt\": 0, \"credit_financial_tension\": 0.0, \"credit_activated_number\": 1, \"credit_min_payed_number\": 0, \"uncancelled_credit_organization_number\": 1, \"unsettled_busLoan_total_cnt\": 4, \"credit_overdue_5year\": 0, \"marriage_status\": 0, \"judgement_record\": 0, \"loan_doubtful\": 1, \"guarantee_amont\": 3000000.0, \"unsettled_loan_agency_number\": 3, \"unsettled_consume_total_amount\": 0.0, \"tax_record\": 0, \"ad_penalty_record\": 0, \"rhzx_business_loan_3year_ago_overdue_cnt\": 0, \"business_loan_average_3year_ago_overdue_cnt\": 0, \"business_loan_average_3year_overdue_cnt\": 0, \"loan_consume_20w_unsettled_org_cnt\": 0, \"report_id\": \"892387559827705856\", \"credit_marriage_status\": \"2\", \"business_loan_overdue_money\": 0.0, \"no_loan\": 0, \"house_loan_pre_settle\": 0, \"all_house_car_loan_reg_cnt\": 3, \"credit_fiveLevel_a_level_cnt\": 0, \"total_credit_used_rate\": \"0%\", \"total_credit_min_repay_cnt\": 0, \"credit_max_overdue_2year\": 0, \"credit_fiveLevel_b_level_cnt\": 0, \"credit_fiveLevel_c_level_cnt\": 0, \"credit_now_overdue_cnt\": 0, \"credit_total_overdue_cnt\": 0, \"loan_now_overdue_money\": 0.0, \"loan_consume_overdue_5year\": 0, \"loan_credit_small_loan_query_3month_cnt\": 0, \"loan_doubtful_org\": \"小额贷款公司RK\", \"loan_overdue_2times_cnt\": 0, \"loan_now_overdue_cnt\": 0, \"loan_total_overdue_cnt\": 0, \"loan_approval_year1\": 4, \"loan_overdue_2year_cnt\": 0, \"single_house_overdue_2year_cnt\": 0, \"single_car_overdue_2year_cnt\": 0, \"single_loan_overdue_2year_cnt\": 0, \"unsettled_loan_number\": 4, \"unsettled_house_loan_number\": 0, \"unsettled_small_loan_org_cnt\": 0, \"total_consume_loan_overdue_cnt_5y\": 0, \"total_consume_loan_overdue_money_5y\": 0, \"total_bank_credit_limit\": 2704000.0, \"total_bank_loan_balance\": 2746926.0, \"per_credit_debt_amt\": \"[{\\\"loan_balance\\\":300000.0,\\\"loan_date\\\":\\\"2022-10-12\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":86926.0,\\\"loan_date\\\":\\\"2022-07-13\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":1100000.0,\\\"loan_date\\\":\\\"2022-09-09\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":1260000.0,\\\"loan_date\\\":\\\"2023-06-29\\\",\\\"joint_loan_mark\\\":0}]\", \"if_name\": 1, \"phone_alt\": 1, \"if_cert_no\": 1, \"if_employee\": 0, \"if_official\": 0, \"if_spouse_name\": 1, \"user_type\": \"PERSONAL\"}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("hfns_credit_union", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

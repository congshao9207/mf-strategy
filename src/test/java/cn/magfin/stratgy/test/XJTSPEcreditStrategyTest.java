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
public class XJTSPEcreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "xj_credit_tsns/credit_prudent.drl",
            "xj_credit_tsns/credit_refuse.drl",
            "xj_credit_tsns/ts_credit_com_risk_conclusion.dmn",
            "xj_credit_tsns/xj_ts_credit_code_translator.dmn",
            "xj_credit_tsns/XJ_CREDIT_COM_TSNS.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q873684434103205888\", \"ProcessCode\": \"XJ_CREDIT_COM_TSNS\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"41001\", \"report_id\": \"784472235929899008\", \"rhzx_business_loan_overdue_cnt\": 0, \"public_sum_count\": 1, \"credit_fiveLevel_a_level_cnt\": 0, \"loan_fiveLevel_a_level_cnt\": 11, \"business_loan_average_overdue_cnt\": 0, \"large_loan_2year_overdue_cnt\": 0, \"credit_now_overdue_money\": 62774.0, \"loan_now_overdue_money\": 62774.0, \"credit_overdue_max_month\": 0, \"single_house_overdue_2year_cnt\": 0, \"single_car_overdue_2year_cnt\": 0, \"single_consume_overdue_2year_cnt\": 0, \"loan_credit_query_3month_cnt\": 1, \"credit_overdrawn_2card\": 3, \"total_credit_used_rate\": \"101%\", \"total_credit_min_repay_cnt\": 3, \"credit_overdue_5year\": 0, \"loan_consume_overdue_5year\": 0, \"credit_max_overdue_2year\": 0, \"unsettled_busLoan_agency_number\": 5, \"loan_credit_small_loan_query_3month_cnt\": 0, \"divorce_50_female\": 0, \"divorce_55_male\": 0, \"credit_fiveLevel_b_level_cnt\": 0, \"loan_fiveLevel_b_level_cnt\": 0, \"loan_scured_five_a_level_abnormality_cnt\": 0, \"extension_number\": 0, \"enforce_record\": 0, \"unsettled_consume_total_cnt\": 0, \"credit_financial_tension\": 0, \"credit_activated_number\": 0, \"credit_min_payed_number\": 0, \"uncancelled_credit_organization_number\": 0, \"credit_fiveLevel_c_level_cnt\": 0, \"loan_scured_five_b_level_abnormality_cnt\": 0, \"unsettled_busLoan_total_cnt\": 0, \"marriage_status\": 0, \"credit_marriage_status\": 99, \"judgement_record\": 0, \"loan_doubtful\": 0, \"loan_doubtful_org\": \"\", \"guarantee_amont\": 0, \"unsettled_loan_agency_number\": 0, \"unsettled_consume_total_amount\": 0, \"tax_record\": 0, \"ad_penalty_record\": 0, \"business_loan_overdue_money\": 0, \"loan_overdue_2times_cnt\": 0, \"loan_now_overdue_cnt\": 0, \"loan_total_overdue_cnt\": 0, \"loan_max_overdue_month\": 0, \"credit_now_overdue_cnt\": 0, \"credit_total_overdue_cnt\": 0, \"single_credit_overdue_cnt_2y\": 0, \"single_house_loan_overdue_cnt_2y\": 0, \"single_car_loan_overdue_cnt_2y\": 0, \"single_consume_loan_overdue_cnt_2y\": 0, \"total_consume_loan_overdue_cnt_5y\": 2, \"total_consume_loan_overdue_money_5y\": 9190.0, \"total_bank_credit_limit\": 1697343.0, \"total_bank_loan_balance\": 1290880.0, \"if_name\": 1, \"phone_alt\": 1, \"if_cert_no\": 1, \"if_marriage\": 0, \"if_postal_addr\": 1, \"if_residence_addr\": 1, \"if_live_addr\": 1, \"if_employee\": 0, \"if_official\": 0, \"if_spouse_name\": 1, \"if_spouse_cert_no\": 1, \"no_loan\": 0, \"house_loan_pre_settle\": 0, \"guar_2times_apply\": 0, \"all_house_car_loan_reg_cnt\": 0, \"unsettled_loan_number\": 0, \"unsettled_house_loan_number\": 0, \"loan_approval_year1\": 0, \"credit_status_bad_cnt_2y\": 0, \"credit_bad_cnt\": 0, \"credit_status_legal_cnt\": 0, \"credit_status_b_level_cnt\": 5, \"loan_status_bad_cnt\": 0, \"loan_status_legal_cnt\": 0, \"loan_status_b_level_cnt\": 0, \"consume_loan_now_overdue_money\": 0, \"bus_loan_now_overdue_money\": 0, \"single_bus_loan_overdue_2year_cnt\": 0, \"single_consume_loan_overdue_2year_cnt\": 0, \"per_credit_debt_amt\": \"[{\\\"loan_balance\\\":256595.0,\\\"loan_date\\\":\\\"2020-11-18\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":20498.0,\\\"loan_date\\\":\\\"2021-12-20\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":27984.0,\\\"loan_date\\\":\\\"2022-01-18\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":31850.0,\\\"loan_date\\\":\\\"2022-02-20\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":37204.0,\\\"loan_date\\\":\\\"2022-03-21\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":31593.0,\\\"loan_date\\\":\\\"2022-04-18\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":8368.0,\\\"loan_date\\\":\\\"2022-05-20\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":8368.0,\\\"loan_date\\\":\\\"2022-05-21\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":25940.0,\\\"loan_date\\\":\\\"2022-05-21\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":657000.0,\\\"loan_date\\\":\\\"2022-09-08\\\",\\\"joint_loan_mark\\\":2},{\\\"loan_balance\\\":37743.0,\\\"loan_date\\\":\\\"2022-04-25\\\",\\\"joint_loan_mark\\\":0},{\\\"loan_balance\\\":146575.0,\\\"loan_date\\\":\\\"2022-10-31\\\",\\\"joint_loan_mark\\\":0}]\", \"single_credit_or_loan_3year_overdue_max_month\": 0, \"credit_overdue_2year\": 7, \"single_credit_overdue_2year_cnt\": 27, \"rhzx_business_loan_3year_ago_overdue_cnt\": 0, \"business_loan_average_5year_ago_overdue_cnt\": 0, \"loan_overdue_2year_cnt\": 2, \"loan_consume_overdue_2year\": 0, \"rhzx_business_loan_5year_overdue_cnt\": 0, \"single_semi_credit_card_3year_overdue_max_month\": 0, \"single_semi_credit_overdue_2year_cnt\": 0, \"unsettled_small_loan_org_cnt\": 0, \"total_credit_card_limit\": 144000.0, \"total_credit_quota_used\": 144685.0, \"total_credit_avg_used_6m\": 146575.0, \"credit_min_repay_cnt\": 3, \"total_semi_credit_card_limit\": 0, \"total_semi_credit_quota_used\": 0, \"total_semi_credit_avg_used_6m\": 0, \"loan_detail_loan_amount\": [500000.0, 35000.0, 40000.0, 47000.0, 47000.0, 49000.0, 47000.0, 10000.0, 10000.0, 31000.0, 660000.0, 37743.0], \"loan_detail_loan_balance\": [256595.0, 3052.0, 20498.0, 27984.0, 31850.0, 37204.0, 31593.0, 8368.0, 8368.0, 25940.0, 657000.0, 37743.0], \"loan_detail_account_org\": [\"商业银行\\\"CS\\\"\", \"商业银行\\\"CS\\\"\", \"商业银行\\\"CS\\\"\", \"商业银行\\\"CS\\\"\", \"商业银行\\\"CS\\\"\", \"商业银行\\\"CS\\\"\", \"商业银行\\\"CS\\\"\", \"商业银行\\\"CS\\\"\", \"商业银行\\\"CS\\\"\", \"商业银行\\\"CS\\\"\", \"商业银行\\\"JY\\\"\", \"小额贷款公司\\\"FJ\\\"\"], \"loan_detail_loan_type\": [\"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"经营贷\", \"消费贷\"], \"loan_detail_loan_guarantee_type\": [\"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"信用\", \"保证\", \"信用\"], \"loan_detail_category\": [\"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"关注\", \"正常\", \"关注\"], \"rel_repay_cnt\": 4, \"rel_repay_loan_end_date\": [\"2023-06-06\", \"2022-06-02\", \"2023-07-20\", \"2024-01-25\"], \"rel_repay_loan_amount\": [600000.0, 1500000.0, 1430500.0, 1443650.0], \"rel_repay_loan_balance\": [550000.0, 119336.0, 661651.0, 1002513.0], \"loan_consume_20w_unsettled_org_cnt\": 1, \"single_credit_or_loan_5year_overdue_max_month\": 4, \"single_loan_overdue_2year_cnt\": 4, \"loan_credit_query_1month_cnt\": 0, \"existing_line_credit_our_bank\": 0, \"rhzx_business_loan_3year_overdue_cnt\": 0, \"credit_status_bad_cnt\": 0, \"segment_name\": \"rule_intercept\",\"abnorm_status\":1,\"on_loan_cnt\":7,\"asset_dispose_amt\":2,\"advance_amt\":2,\"overdue_prin\":2,\"overdue_interest\":2,\"history_prin_overdue\":2,\"bad_loan_cnt\":2,\"loan_detail\":2,\"rr_detail\":2,\"settled_detail\":2,\"app_cnt_recent\":14,\"keep_year\":0\n}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("XJ_CREDIT_COM_TSNS", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

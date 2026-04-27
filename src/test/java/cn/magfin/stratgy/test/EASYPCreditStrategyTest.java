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
public class EASYPCreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "easy_pcredit/pcredit.drl",
            "easy_pcredit/pcredit_model.drl",
            "easy_pcredit/pcredit_score_package.drl",
            "easy_pcredit/easy_credit_rep_risk_conclusion.dmn",
            "easy_pcredit/easy_credit_rep_score_level.dmn",
            "easy_pcredit/easy_credit_rep_risk_tips.dmn",
            "easy_pcredit/EASY_CREDIT_REP.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q998926685657268224', 'ProcessCode': None}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '41001', 'report_id': '998313091559198720', 'rhzx_business_loan_overdue_cnt': 0, 'public_sum_count': 0, 'credit_fiveLevel_a_level_cnt': 0, 'loan_fiveLevel_a_level_cnt': 0, 'business_loan_average_overdue_cnt': 0, 'large_loan_2year_overdue_cnt': 0, 'credit_now_overdue_money': 0, 'loan_now_overdue_money': 0.0, 'credit_overdue_max_month': 0, 'single_house_overdue_2year_cnt': 0, 'single_car_overdue_2year_cnt': 0, 'single_consume_overdue_2year_cnt': 0, 'loan_credit_query_3month_cnt': 3, 'credit_overdrawn_2card': 0, 'total_credit_used_rate': '4%', 'total_credit_min_repay_cnt': 0, 'credit_overdue_5year': 0, 'loan_consume_overdue_5year': 0, 'credit_max_overdue_2year': 0, 'unsettled_busLoan_agency_number': 5, 'loan_credit_small_loan_query_3month_cnt': 0, 'unsettled_consume_agency_cnt': 0, 'divorce_50_female': 0, 'divorce_55_male': 0, 'credit_fiveLevel_b_level_cnt': 0, 'loan_fiveLevel_b_level_cnt': 0, 'loan_scured_five_a_level_abnormality_cnt': 0, 'extension_number': 0, 'enforce_record': 0, 'unsettled_consume_total_cnt': 0, 'credit_financial_tension': 0.05, 'credit_activated_number': 8, 'credit_min_payed_number': 0, 'uncancelled_credit_organization_number': 6, 'credit_fiveLevel_c_level_cnt': 0, 'loan_scured_five_b_level_abnormality_cnt': 0, 'unsettled_busLoan_total_cnt': 5, 'marriage_status': 0, 'credit_marriage_status': '2', 'judgement_record': 0, 'loan_doubtful': 0, 'loan_doubtful_org': '', 'guarantee_amont': 12772913.0, 'unsettled_loan_agency_number': 5, 'unsettled_consume_total_amount': 0.0, 'tax_record': 0, 'ad_penalty_record': 0, 'business_loan_overdue_money': 0.0, 'loan_overdue_2times_cnt': 0, 'loan_now_overdue_cnt': 0, 'loan_total_overdue_cnt': 0, 'loan_max_overdue_month': 0, 'credit_now_overdue_cnt': 0, 'credit_total_overdue_cnt': 0, 'single_credit_overdue_cnt_2y': 0, 'single_house_loan_overdue_cnt_2y': 0, 'single_car_loan_overdue_cnt_2y': 0, 'single_consume_loan_overdue_cnt_2y': 0, 'total_consume_loan_overdue_cnt_5y': 0, 'total_consume_loan_overdue_money_5y': 0, 'total_bank_credit_limit': 4424500.0, 'total_bank_loan_balance': 2809065.0, 'if_name': 1, 'phone_alt': 2, 'if_cert_no': 0, 'if_marriage': 0, 'if_postal_addr': 0, 'if_residence_addr': 0, 'if_live_addr': 0, 'if_employee': 0, 'if_official': 0, 'if_spouse_name': 1, 'if_spouse_cert_no': 1, 'no_loan': 0, 'house_loan_pre_settle': 0, 'guar_2times_apply': 0, 'all_house_car_loan_reg_cnt': 1, 'unsettled_loan_number': 5, 'unsettled_house_loan_number': 0, 'loan_approval_year1': 24, 'credit_status_bad_cnt': 0, 'credit_status_legal_cnt': 0, 'credit_status_b_level_cnt': 0, 'loan_status_bad_cnt': 0, 'loan_status_legal_cnt': 0, 'loan_status_b_level_cnt': 0, 'consume_loan_now_overdue_money': 0, 'bus_loan_now_overdue_money': 0.0, 'single_bus_loan_overdue_2year_cnt': 0, 'single_consume_loan_overdue_2year_cnt': 0, 'per_credit_debt_amt': '[{\"loan_balance\":1000000.0,\"loan_date\":\"2023-07-03\",\"joint_loan_mark\":0},{\"loan_balance\":300000.0,\"loan_date\":\"2024-05-20\",\"joint_loan_mark\":0},{\"loan_balance\":500000.0,\"loan_date\":\"2023-08-15\",\"joint_loan_mark\":0},{\"loan_balance\":500000.0,\"loan_date\":\"2024-05-07\",\"joint_loan_mark\":0},{\"loan_balance\":500000.0,\"loan_date\":\"2024-05-10\",\"joint_loan_mark\":0},{\"loan_balance\":8238.0,\"loan_date\":\"2013-05-03\",\"joint_loan_mark\":0},{\"loan_balance\":816.0,\"loan_date\":\"2013-10-30\",\"joint_loan_mark\":0},{\"loan_balance\":11.0,\"loan_date\":\"2017-03-25\",\"joint_loan_mark\":0}]', 'single_credit_or_loan_3year_overdue_max_month': 0, 'credit_overdue_2year': 0, 'single_credit_overdue_2year_cnt': 0, 'rhzx_business_loan_3year_ago_overdue_cnt': 0, 'business_loan_average_3year_ago_overdue_cnt': 0, 'loan_consume_overdue_2year': 0, 'rhzx_business_loan_3year_overdue_cnt': 0, 'single_semi_credit_card_3year_overdue_max_month': 0, 'single_semi_credit_overdue_2year_cnt': 0, 'business_loan_average_3year_overdue_cnt': 0, 'loan_overdue_2year_cnt': 0, 'single_loan_overdue_2year_cnt': 0, 'segment_name': 'rule_intercept'}}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("EASY_CREDIT_REP", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

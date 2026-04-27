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
public class SRPCreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "sr_pcredit/pcredit.drl",
            "sr_pcredit/pcredit_model.drl",
            "sr_pcredit/pcredit_score_package.drl",
            "sr_pcredit/cz_credit_rep_risk_conclusion.dmn",
            "sr_pcredit/cz_credit_rep_score_level.dmn",
            "sr_pcredit/sr_credit_rep_risk_tips.dmn",
            "sr_pcredit/SR_CREDIT_REP.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1133097545715843072', 'ProcessCode': 'SR_CREDIT_REP'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '41001', 'public_sum_count': 0, 'loan_fiveLevel_b_level_cnt': 0, 'loan_risk_levels': 0, 'single_credit_or_loan_5year_overdue_max_month': 0, 'single_credit_overdue_2year_cnt': 0, 'single_loan_overdue_2year_cnt': 0, 'loan_scured_five_b_level_abnormality_cnt': 0, 'loan_scured_five_a_level_risk_cnt': 0, 'loan_credit_query_3month_cnt': 1, 'self_query_cnt_1m': 0, 'credit_overdue_2year': 1, 'loan_overdue_2year_cnt': 0, 'unsettled_busLoan_agency_number': 0, 'loan_consume_20w_unsettled_org_cnt': 1, 'enforce_record': 0, 'credit_overdue_5year': 1, 'marriage_status': 0, 'judgement_record': 0, 'guarantee_amont': 0.0, 'tax_record': 0, 'ad_penalty_record': 0, 'microloan_company_loan_record': 0, 'excessive_nonbank_financing_history': 0, 'high_balance_credit_cards': 13.0, 'm2_or_above_loans_or_credit_cards_last_12_months': 0, 'now_overdue_money': 0, 'loan_detail': [{'loan_type_redefine': '银行负债-消费性贷款（仅房贷、车贷）', 'borrower': '张彩云', 'loan_amount': 33.0, 'loan_balance': 15.23, 'account_org': '', 'loan_guarantee_type_redefine': '', 'category_redefine': '', 'loan_date': '', 'end_date': '', 'max_continuous_overdue_months': 0, 'max_cumulative_overdue_times': 0}], 'credit_detail': [{'credit_borrower': '张彩云', 'total_limit': 36.2, 'total_credit_quota_used': 18.01, 'total_credit_avg_used_6m': 17.1, 'total_semi_credit_quota_used': 0, 'total_semi_credit_avg_used_6m': 0, 'total_overdue_amt': 0}], 'guar_detail': [], 'unsettled_busLoan_org_avg_re_guar': 0, 'unsettled_busLoan_agency_number_re_guar': 0, 'house_loan': 33.0, 'unsettled_org_re_house_car_cnt': 1, 'total_credit_used_rate': '0.50', 'credit_min_payed_number': 0, 'segment_name': 'rule_intercept', 'guarantee_types': '00'}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("SR_CREDIT_REP", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

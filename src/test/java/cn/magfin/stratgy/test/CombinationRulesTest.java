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
public class CombinationRulesTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "combination_rules/rules.drl",
            "combination_rules/combination_rules_decision.dmn",
            "combination_rules/combination_cjr.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q934861680641474560\", \"ProcessCode\": \"combination_cjr\"}, \"Body\": {\"Application\": {\"Variables\": {\"base_age\": 21, \"yf_repayment_index\": 0.985, \"i_length_first_v3_all_all_365day\": None, \"i_length_first_last_all_Imbank_365day\": None, \"m_ratio_cnt_grp_id_Loan_all_all\": None, \"i_cnt_partner_all_Imbank_180day\": None, \"i_cnt_partner_all_Imbank_90day\": None, \"i_cnt_partner_all_P2pweb_90day\": None, \"i_std_cnt_10daypartner_all_Imbank_90day\": None, \"i_std_dcp_30daypartner_v3_Loan_Imbank_180day\": None, \"i_mean_dcp_10daypartner_v3_Loan_Imbank_90day\": None, \"i_std_dcp_30daypartner_v3_Loan_LoanAssistPlat_360day\": None, \"i_std_dcp_10daypartner_v3_Loan_Imbank_90day\": None, \"ae_m6_cell_nbank_else_cons_orgnum\": None, \"ae_m6_cell_nbank_avg_monnum\": None, \"ae_m12_id_nbank_max_monnum\": None, \"ae_m6_cell_avg_monnum\": None, \"ae_m6_id_orgnum_d\": None, \"ae_m1_cell_nbank_orgnum\": None, \"used_ratio\": 0, \"unsettled_busLoan_agency_number\": 0, \"loan_credit_query_3month_cnt\": 0, \"unsettled_consume_total_cnt\": 0, \"credit_activated_number\": 0, \"credit_financial_tension\": 0, \"single_bus_loan_overdue_2year_cnt\": 0, \"loan_fiveLevel_b_level_cnt\": 0, \"credit_overdue_2year\": 0, \"unsettled_consume_agency_cnt\": 0, \"large_loan_2year_overdue_cnt\": 0, \"unsettled_consume_total_amount\": 0, \"loan_balance_credit_card_cnt\": 0, \"segment_name\": \"rule_intercept\"}}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("combination_cjr", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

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
 * @Date 10:20 2021/2/2
 * @Param
 * @return
 **/
public class SQuickLoanCJRTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "s_quick_loan_cjr/credit.drl",
            "s_quick_loan_cjr/policy.drl",
            "s_quick_loan_cjr/bus.drl",
            "s_quick_loan_cjr/combination_rules.drl",
            "s_quick_loan_cjr/bull_credit.drl",
            "s_quick_loan_cjr/court.drl",
            "s_quick_loan_cjr/s_quick_loan_policy.dmn",
            "s_quick_loan_cjr/s_quick_loan_credit.dmn",
            "s_quick_loan_cjr/s_quick_loan_bus.dmn",
            "s_quick_loan_cjr/S_QUICK_LOAN_BULL_CREDIT.dmn",
            "s_quick_loan_cjr/s_quick_loan_court.dmn",
            "s_quick_loan_cjr/kyb_combination_rules_decision.dmn",
            "s_quick_loan_cjr/S_QUICK_LOAN_CJR.bpmn20.xml",
    };

    @Before
    public void init() {
        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q1093946373545558016\", \"ProcessCode\": \"S_QUICK_LOAN_CJR\"}, \"Body\": {\"Application\": {\"Variables\": {\"i_length_first_v3_all_all_365day\": 59.6373, \"i_length_first_last_all_Imbank_365day\": 52.2799, \"m_ratio_cnt_grp_id_Loan_all_all\": 0.5, \"i_cnt_partner_all_Imbank_180day\": 2.0, \"i_cnt_partner_all_Imbank_90day\": 2.0, \"i_std_cnt_10daypartner_all_Imbank_90day\": 0.4157, \"i_std_dcp_30daypartner_v3_Loan_Imbank_180day\": 1.0388, \"i_mean_dcp_10daypartner_v3_Loan_Imbank_90day\": 0.3097, \"i_std_dcp_10daypartner_v3_Loan_Imbank_90day\": 0.876, \"ae_m6_id_orgnum_d\": 1.0, \"base_age\": 52, \"segment_name\": \"combination\", \"quota_flag\": \"\", \"cust_mgr_black\": 0}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("S_QUICK_LOAN_CJR", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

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
public class QrcbSystemTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "qrcb_system/trans.drl",
            "qrcb_system/qrcb_decision.dmn",
            "qrcb_system/qrcb_system.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\n" +
                "    \"StrategyOneRequest\":{\n" +
                "        \"Header\":{\n" +
                "            \"InquiryCode\":\"Q778236894642339840\",\n" +
                "            \"ProcessVersion\":0,\n" +
                "            \"ProcessCode\":\"TRANS_FLOW\",\n" +
                "            \"OrganizationCode\":null,\n" +
                "            \"LayoutVersion\":0\n" +
                "        },\n" +
                "        \"Body\":{\n" +
                "            \"Application\":{\n" +
                "                \"Variables\":{\n" +
                "                    \"ahp_bank_trans_amt\":0,\n" +
                "                    \"ahp_dividends\":0,\n" +
                "                    \"ahp_expense_amt_rate_top5\":0.63,\n" +
                "                    \"ahp_unusual_trans_cnt_proportion\":0,\n" +
                "                    \"ahp_expense_loanable_90\":36958,\n" +
                "                    \"ahp_expense_loanable_95\":66916,\n" +
                "                    \"ahp_extreme_expense_amt_proportion\":0.63,\n" +
                "                    \"ahp_extreme_income_amt_proportion\":0.27,\n" +
                "                    \"ahp_income_amt_diff_proportion\":0.05,\n" +
                "                    \"ahp_income_amt_rate_top5\":0.87,\n" +
                "                    \"ahp_income_loanable\":66547.4,\n" +
                "                    \"ahp_income_loanable_90\":66547.4,\n" +
                "                    \"ahp_income_loanable_95\":99402,\n" +
                "                    \"ahp_income_mean_m\":139164.42,\n" +
                "                    \"ahp_investment_amt\":0,\n" +
                "                    \"ahp_large_income_period_rate\":0.333,\n" +
                "                    \"ahp_loan_income_amt_proportion\":0.12,\n" +
                "                    \"ahp_loanable\":200000.0,\n" +
                "                    \"ahp_mean_interest_12m\":12699.91,\n" +
                "                    \"ahp_not_bank_trans_amt\":1400000,\n" +
                "                    \"ahp_not_bank_trans_cnt\":7,\n" +
                "                    \"ahp_not_bank_trans_org_cnt\":3,\n" +
                "                    \"ahp_others_investment_amt_proportion\":-999,\n" +
                "                    \"ahp_others_investment_net_amt_proportion\":-999,\n" +
                "                    \"ahp_relationship_expense_amt_proportion\":0.8,\n" +
                "                    \"ahp_relationship_income_amt_proportion\":0.5,\n" +
                "                    \"abp_top_10_change_rate\":-999,\n" +
                "                    \"ahp_unusua1_trans_ent_proportion\":0.0023452157598499006,\n" +
                "                    \"apply_amt\":0,\n" +
                "                    \"auth_status\":\"AUTHORIZED\",\n" +
                "                    \"bank_max_income_amt_3m\":9,\n" +
                "                    \"base_age\":50,\n" +
                "                    \"base_black\":0,\n" +
                "                    \"base_date\":\"2022-10-14\",\n" +
                "                    \"base_gender\":1,\n" +
                "                    \"base_idno\":\"420902197210042877\",\n" +
                "                    \"base_idno_4\":\"4209\",\n" +
                "                    \"base_idno_6\":\"420902\",\n" +
                "                    \"base_industry\":\"A0111\",\n" +
                "                    \"base_marry_state\":\"UNKNOWN\",\n" +
                "                    \"base_phone\":\"13518429278\",\n" +
                "                    \"base_type\":\"U_PERSONAL\",\n" +
                "                    \"consumption_income_amt_6m\":0,\n" +
                "                    \"court_cnt_6m\":0,\n" +
                "                    \"credible_score\":0,\n" +
                "                    \"education\":\"\",\n" +
                "                    \"factory_expense_ent_12m\":0,\n" +
                "                    \"financial_leasing_min_expense_amt_12m\":0,\n" +
                "                    \"hospital_expense_cnt_12m\":2,\n" +
                "                    \"house_sale_expense_cnt_12m\":0,\n" +
                "                    \"income_rate_0_to_1\":0.18566775244299675,\n" +
                "                    \"mean_balance_12m\":64734.7504,\n" +
                "                    \"model_score\":0,\n" +
                "                    \"out_strategyBranch\":\"51001\",\n" +
                "                    \"petty_loan_expense_ent_6m\":0,\n" +
                "                    \"petty_loan_income_cnt_6m\":0,\n" +
                "                    \"private_lending_expense_cnt_6m\":5,\n" +
                "                    \"product_code\":\"08001\",\n" +
                "                    \"relationship_income_rate\":0,\n" +
                "                    \"segment_name\":\"trans\",\n" +
                "                    \"strategy\":\"01\",\n" +
                "                    \"tops_income_rate\":0.29,\n" +
                "                    \"total_income_ent_3m\":0,\n" +
                "                    \"tracking_trans\":1,\n" +
                "                    \"unbank_repay_type_cnt_r3m\":2,\n" +
                "                    \"factoring_expense_cnt_12m\":3,\n" +
                "                    \"user_type\":\"PEPSONAL\"\n" +
                "                },\n" +
                "                \"Categories\":null\n" +
                "            }\n" +
                "        }\n" +
                "    }\n" +
                "}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("qrcb_system", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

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
public class EASYStreakerStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "easy_sunstreaker/cross_validation.drl",
            "easy_sunstreaker/question_naire.drl",
            "easy_sunstreaker/easy_sunstreaker_decision.dmn",
            "easy_sunstreaker/easy_sunstreaker_decision_yellow.dmn",
            "easy_sunstreaker/sunstreaker_easy.bpmn20.xml"
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1005152562113081344', 'ProcessCode': 'sunstreaker_easy'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '00001', 'net_profit_value': 2410000.0, 'net_asset': 0.0, 'high_debt_asset_ratio': 1, 'guarantee_liability_amount': 0.0, 'financial_institution_loan_total': 0.0, 'sale_amt_clean': 1111500.0, 'house_value': 0, 'if_bank_statement_report': 0, 'if_ent_credit_report': 0, 'related_industries': 1, 'external_invest_amt': 0.0, 'if_credit': 0, 'credit_main_age': 30, 'credit_debt_asset_ratio': 1, 'credit_house_net_value': 0, 'deposit_amt_6m': 0, 'asset_debt_ratio_report': 1, 'rel_repay_debt_amt_report': 0, 'sale_loan_ratio_report': 1, 'profitloss_sale_amt': 2470000.0, 'profitloss_flexible_cost': 10000.0, 'profitloss_gross_profit_amt': 2460000.0, 'profitloss_gross_profit_ratio': 1.0, 'profitloss_fixed_cost': 40000.0, 'profitloss_other_cost': 10000.0, 'profitloss_other_income': 0, 'profitloss_net_profit_amt': 2410000.0, 'profitloss_net_profit_ratio': 0.98, 'debtasset_cash_asset': 0.0, 'debtasset_receivable_asset': 0.0, 'debtasset_stock_asset': 0.0, 'debtasset_prepayment_asset': 0.0, 'debtasset_fixed_asset': 0, 'debtasset_investment_asset': 0.0, 'debtasset_other_cash_asset': 0.0, 'debtasset_total_asset': 0.0, 'debtasset_debt_asset_ratio': 1, 'debtasset_credit_debt': 0, 'debtasset_external_guar_debt': 0.0, 'debtasset_payable_debt': 0.0, 'debtasset_prereceive_debt': 0.0, 'debtasset_other_debt': 0.0, 'debtasset_total_debt': 0.0, 'debtasset_net_asset': 0.0, 'debtasset_deposit_loan_ratio': 0.0, 'asset_amt': 0.0, 'debt_amt': 0.0, 'sale_amt': 2470000.0, 'apply_amo': 230000.0, 'user_type': 'PERSONAL', 'segment_name': 'rules_intercept'}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("sunstreaker_easy", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

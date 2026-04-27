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
public class LXPCreditTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "lx_credit_rep/lx_credit_rep_rules.drl",
            "lx_credit_rep/lx_credit_rep_risk_tips.dmn",
            "lx_credit_rep/lx_credit_rep.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1135257894443450368', 'ProcessCode': 'lx_credit_rep'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '41006', 'query_cnt_3m': 0, 'query_cnt_6m': 0, 'on_loan_cnt': 0, 'on_loan_balance': 0, 'business_on_loan_cnt': 0, 'business_on_loan_balance': 0, 'external_guar_cnt': 0, 'external_guar_balance': 0, 'loan_overdue_cnt': 0, 'loan_overdue_balance': 0, 'loan_overdue_now': 0, 'credit_overdue_cnt': 0, 'credit_overdue_balance': 0, 'credit_overdue_now': 0, 'overdue_90_day_last_5_year_cnt': 0, 'overdue_90_day_last_5_year_cnt_loan': 0, 'overdue_90_day_last_5_year_cnt_credit': 0, 'total_credit_used': 0.0, 'unclosed_credit_cnt': 2, 'debt_total': 0, 'debt_total_diff': -999, 'house_total_balance': 0, 'consum_total_cnt': 0, 'consum_total_balance': 0, 'business_total_cnt': 0, 'business_total_balance': 0}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("lx_credit_rep", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

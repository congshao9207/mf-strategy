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
public class NEDStreakerStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "poc_sunstreaker/sunstreaker_poc.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1098701047248121856', 'ProcessCode': 'sunstreaker_poc'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '00001,00002', 'segment_name': 'rules_intercept', 'is_bussness': 1, 'age': 26, 'sex': '男', 'education': '本科', 'marital_status': '11', 'population_ratio': 1.0, 'house_type': '1', 'medical_insurance': 1, 'loan_interest': 222.0, 'credit_overdue_num': 2, 'loan_overdue_num': 2, 'credit_overdraft_balance': 22222.0, 'loan_balance': 2222.0, 'daily_deposit': 22222.0, 'household_income': 22.0, 'plowland_area': 22.0, 'forest_area': 0, 'score': 0, 'hava_car': 1, 'hava_tractor': 1, 'is_pos': 1, 'hava_truck': 1, 'is_cadre': 1, 'is_worker_leader': 1, 'is_veteran': 1, 'is_party_member': 1, 'final_amt': 0, 'credit_card_score': 0, 'daily_loan': 0}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("sunstreaker_poc", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

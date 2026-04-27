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
public class QuotaModelTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "quota_model/quota_model.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q945366556047736832', 'ProcessCode': 'quota_model'}, 'Body': {'Application': {'Variables': {'l1a': 1.1, 'applyAmount': 500000.0, 'applyMonth': 12.0, 'assetDebtRate': 0.0, 'borrowerAge': 21.0, 'borrowerCreditWhite': '1', 'companyNetWorth': 0.0, 'companyPresentWorth': 0.0, 'industryInternationalCode': 'F5179', 'lastYearSaleNetProfit': 600000.0, 'lastYearTotalSale': 7000000.0, 'monetaryCapital': 80000.0, 'natureOperationSite': '02', 'netWorth': 6670000.0, 'personNetWorth': 1600000.0, 'personPresentWorth': 1600000.0, 'previousYearSale': 0.0, 'saleNetProfit': 0.0, 'serviceYears': 3.0, 'specialNumber': 0.0, 'spouseCreditWhite': '2', 'totalAmountSale': 0.0, 'totalAssets': 6670000.0}}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("quota_model", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

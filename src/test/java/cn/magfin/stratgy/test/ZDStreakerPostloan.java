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
public class ZDStreakerPostloan {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "zd_sunstreaker_postloan/bull_credit.drl",
            "zd_sunstreaker_postloan/bus.drl",
            "zd_sunstreaker_postloan/court.drl",
            "zd_sunstreaker_postloan/ecredit.drl",
            "zd_sunstreaker_postloan/pcredit.drl",
            "zd_sunstreaker_postloan/union_credit.drl",
            "zd_sunstreaker_postloan/sunstreaker_postloan_company.dmn",
            "zd_sunstreaker_postloan/sunstreaker_postloan_person.dmn",
            "zd_sunstreaker_postloan/sunstreaker_postloan_union.dmn",
            "zd_sunstreaker_postloan/zd_sunstreaker_postloan.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q915289932849905664\", \"ProcessCode\": \"zd_sunstreaker_postloan\"}, \"Body\": {\"Application\": {\"Variables\": {\"product_code\": \"06003\", \"out_strategyBranch\": \"00000\", \"strategy\": \"01\", \"segment_name\": \"HAND_SHAKE\", \"user_type\": \"COMPANY\",\"base_type\":\"U_PER_SH_L_COMPANY\"}}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("zd_sunstreaker_postloan", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

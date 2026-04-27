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
public class GlPostLoanTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "gl_post_loan/black.drl",
            "gl_post_loan/business.drl",
            "gl_post_loan/company.drl",
            "gl_post_loan/ecredit.drl",
            "gl_post_loan/fruad.drl",
            "gl_post_loan/pcredit.drl",
            "gl_post_loan/person.drl",
            "gl_post_loan/gl_post_loan_com.dmn",
            "gl_post_loan/gl_post_loan_per.dmn",
            "gl_post_loan/GL_POST_LOAN.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\n" +
                "    \"StrategyOneRequest\": {\n" +
                "        \"Header\": {\n" +
                "            \"InquiryCode\": \"Q863837335698178048\",\n" +
                "            \"ProcessCode\": \"GL_POST_LOAN\"\n" +
                "        },\n" +
                "        \"Body\": {\n" +
                "            \"Application\": {\n" +
                "                \"Variables\": {\n" +
                "                    \"segment_name\":\"rule_intercept\",\n" +
                "                    \"strategy\":\"01\",\n" +
                "                    \"user_type\": \"PERSONAL\",\n" +
                "                    \"auth_status\": \"AUTHORIZED\"\n" +
                "                }\n" +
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("GL_POST_LOAN", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

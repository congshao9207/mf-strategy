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
public class GlBankECreditTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "gl_ecredit/ecredit.drl",
            "gl_ecredit/gl_ecredit_decision.dmn",
            "gl_ecredit/GL_ECREDIT.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q873933502947688448\", \"ProcessCode\": \"GL_ECREDIT\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"41003\", \"care_industry\": 0, \"keep_year\": 15, \"abnorm_status\": 0, \"on_loan_cnt\": 3, \"on_loan_prop\": 0, \"app_cnt_recent\": 1, \"asset_dispose_amt\": 0, \"advance_amt\": 0, \"overdue_prin\": 0, \"overdue_interest\": 0, \"history_prin_overdue\": 0.0, \"bad_loan_cnt\": 0, \"care_loan_cnt\": 0, \"loan_detail\": \"正常\", \"postpone_cnt\": 0, \"bad_rr_cnt\": 0, \"care_rr_cnt\": 0, \"rr_detail\": \"正常\", \"bad_done_cnt\": 0, \"care_done_cnt\": 0, \"settled_detail\": \"正常\", \"risk_case_cnt\": 0, \"case_detail\": \"\"}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("GL_ECREDIT", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

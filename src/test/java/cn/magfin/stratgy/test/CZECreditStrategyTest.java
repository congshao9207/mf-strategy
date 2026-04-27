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
public class CZECreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "cz_ecredit/ecredit.drl",
            "cz_ecredit/cz_credit_rep_risk_conclusion.dmn",
            "cz_ecredit/cz_ecredit_code_translator.dmn",
            "cz_ecredit/CZ_CREDIT_COM.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q873750180946673664\", \"ProcessCode\": \"CZ_CREDIT_COM\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"41003\", \"on_loan_cnt\":7,\"asset_dispose_amt\":1,\"advance_amt\":1,\"overdue_prin\":1,\"overdue_interest\":16.88,\"history_prin_overdue\":1,\"loan_watch_status\":1,\"loan_risk_category\":1,\"loan_detail\":1,\"guarantee_concern_level\":1,\"guarantee_risk_levels\":1,\"settled_detail\":1,\"app_cnt_recent\":13,\"keep_year\":0,\"unresolved_adverse_info_cbirc\":1,\"care_industry\": 0, \"segment_name\": \"rule_intercept\",\"on_loan_cnt\":6.0,\"asset_dispose_amt\":0,\"advance_amt\":1,\"overdue_prin\":0,\"overdue_interest\":0,\"history_prin_overdue\":0,\"care_loan_cnt\":-1,\"bad_loan_cnt\":0,\"care_rr_cnt\":0,\"bad_rr_cnt\":0,\"done_five_level_abnorm\":0,\"app_cnt_recent\":13,\"keep_year\":1,\"unresolved_adverse_info_cbirc\":0}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("CZ_CREDIT_COM", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

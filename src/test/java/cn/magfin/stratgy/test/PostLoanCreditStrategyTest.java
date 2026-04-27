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
public class PostLoanCreditStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "post_loan_credit/com.drl",
            "post_loan_credit/per.drl",
            "post_loan_credit/union.drl",
            "post_loan_credit/post_loan_credit_decision.dmn",
            "post_loan_credit/post_loan_credit.bpmn20.xml",
    };

    @Before
    public void init() {
        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q873736783089795072', 'ProcessCode': 'post_loan_credit'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': ['41001'], 'flow_type': 'PERSONAL', 'post_per_busi_end_date_due': 0, 'post_busi_due_conti_period': 0, 'post_per_current_overdue_amt': 689630.0, 'post_per_current_due_org_cnt': 9, 'post_per_current_due_period': 8.0, 'post_per_unsettled_category_abnorm': 1, 'post_per_unsettled_category_attention': 0, 'post_per_unsettled_status_abnorm': 4, 'post_per_overdue_org_cnt': 5, 'post_per_due_year': '2021', 'post_per_due_month': 6, 'post_query_3m_cnt': 0, 'post_credit_overdrawn_org_cnt': 6, 'main_br_id': '', 'cust_mgr_level': 4}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("post_loan_credit", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

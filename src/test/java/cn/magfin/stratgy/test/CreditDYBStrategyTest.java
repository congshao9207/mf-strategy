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
 * @created: 12/25/20
 * @package: PACKAGE_NAME
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/25/20
 * @IDETools: IDEA
 * @description:
 */
public class CreditDYBStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "credit_daoyibao/credit_per.drl",
            "credit_daoyibao/credit_com.drl",
            "credit_daoyibao/credit_union.drl",
            "credit_daoyibao/credit_daoyibao_per.dmn",
            "credit_daoyibao/credit_daoyibao_com.dmn",
            "credit_daoyibao/credit_daoyibao_union.dmn",
            "credit_daoyibao/credit_daoyibao.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q975126957475921920\", \"ProcessCode\": \"credit_daoyibao\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"41005\", \"rhzx_business_loan_3year_overdue_cnt\": 0, \"public_sum_count\": 0, \"loan_fiveLevel_level_cnt\": 0, \"business_loan_average_3year_overdue_cnt\": 0, \"credit_now_overdue_money\": 0, \"loan_now_overdue_money\": 0.0, \"single_credit_or_loan_3year_overdue_max_month\": 0, \"single_credit_overdue_2year_cnt\": \"\", \"single_loan_overdue_2year_cnt\": 0, \"loan_scured_five_level_abnormality_cnt\": 0, \"credit_status_bad_cnt\": 0, \"credit_status_legal_cnt\": 0, \"credit_status_b_level_cnt\": 0, \"loan_status_bad_cnt\": 0, \"loan_status_legal_cnt\": 0, \"loan_status_b_level_cnt\": 0, \"loan_credit_query_3month_cnt\": 0, \"credit_overdue_2year\": 0, \"total_credit_used_rate\": 0, \"total_credit_min_repay_cnt\": 0, \"unsettled_busLoan_agency_number\": 2, \"unsettled_consume_agency_cnt\": 1, \"stage\": \"PERSONAL\", \"relation\": \"MAIN\"}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("credit_daoyibao", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

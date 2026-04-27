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
public class CZUnionStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "cz_union/base_info.drl",
            "cz_union/bull.drl",
            "cz_union/bus.drl",
            "cz_union/court.drl",
            "cz_union/public_security.drl",
            "cz_union/cz_union_com.dmn",
            "cz_union/cz_union_com_guarantee.dmn",
            "cz_union/cz_union_per.dmn",
            "cz_union/cz_union_per_guarantor.dmn",
            "cz_union/cz_union_per_main_guarantor.dmn",
            "cz_union/CZ_UNION.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q896017982843682816\", \"ProcessCode\": \"CZ_UNION\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"16002,24001\", \"segment_name\": \"rule_intercept\",\"base_type\":\"U_COMPANY\",\"user_type\":\"COMPANY\", \"strategy\": \"01\", \"court_ent_dishonesty\":-1,\"court_ent_high_cons\":-1,\"court_ent_cri_sus\":-1,\"court_ent_fin_loan_con\":-1,\"court_ent_loan_con\":-1,\"court_ent_pop_loan\":-1,\"court_ent_pub_info\":-1,\"court_ent_pub_info_amt_3y\":99999.0,\"defendant_ent_litigation_3m\":-1,\"unresolved_ent_defendant_litigation\":-1,\"criminal_ent_cases_5yrs\":-1,\"criminal_ent_cases_5to10yrs\":-1,\"com_bus_shares_frost\":-1,\"com_bus_status\":-1,\"open_year\":2,\"com_bus_shares_impawn\":0,\"com_bus_mor_detail\":0,\"com_bus_liquidation\":0,\"com_bus_case_info\":0,\"com_bus_shares_frost_his\":0,\"com_bus_illegal_list_his\":0,\"com_bus_leg_not_shh\":0,\"com_bus_relent_revoke\":0,\"com_bus_exception\":0,\"com_bus_saicChanLegal_5y\":0.0,\"com_bus_saicChanInvestor_5y\":0.0,\"com_bus_saicChanRegister_5y\":1.0,\"business_year\":3,\"com_bus_exception_his\":0,\"com_bus_shares_impawn_his\":0,\"com_bus_mor_detail_his\":0}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("CZ_UNION", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

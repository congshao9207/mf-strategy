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
public class TsSunStreakerPostLoanTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "xj_sunstreaker_postloan_tsns/bull_credit.drl",
            "xj_sunstreaker_postloan_tsns/bus.drl",
            "xj_sunstreaker_postloan_tsns/court.drl",
            "xj_sunstreaker_postloan_tsns/ecredit.drl",
            "xj_sunstreaker_postloan_tsns/pcredit.drl",
            "xj_sunstreaker_postloan_tsns/union_credit.drl",
            "xj_sunstreaker_postloan_tsns/ts_sunstreaker_postloan_company.dmn",
            "xj_sunstreaker_postloan_tsns/ts_sunstreaker_postloan_person.dmn",
            "xj_sunstreaker_postloan_tsns/ts_sunstreaker_postloan_union.dmn",
            "xj_sunstreaker_postloan_tsns/xj_sunstreaker_postloan_tsns.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();

        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q873736783089795072\", \"ProcessCode\": \"xj_sunstreaker_postloan_tsns\"}, \"Body\": {\"Application\": {\"Variables\": {\"out_strategyBranch\": \"01001,06002,16001,17003,72001,41001\", \"segment_name\": \"union_credit\", \"strategy\": \"01\", \"base_black\": 0, \"phone_on_line_state\": \"UNKNOWN\", \"user_type\":\"PERSONAL\",\"ps_cri_record\": 0, \"ps_involve_drug\": 0, \"ps_drug\": 0, \"ps_run\": 0, \"ps_amend\": 0, \"ps_level\": \"A\", \"ps_level_detail\": \"未命中公安不良记录\", \"court_high_cons\": 1, \"i_cnt_partner_all_Imbank_90day\": 0, \"i_std_cnt_10daypartner_all_Imbank_90day\": 0, \"m_cnt_partner_all_finance_180day\": 0, \"m_cnt_partner_all_Imbank_90day\": 0, \"i_cnt_partner_all_P2pweb_90day\": 0, \"i_cnt_partner_all_Imbank_180day\": \"\", \"m_max_cnt_partner_daily_all_Unconsumerfinance_365day\": \"\", \"m_ratio_cnt_grp_id_Loan_all_all\": \"\", \"m_length_first_last_all_Imbank_60day\": \"\", \"i_length_first_last_all_Imbank_365day\": \"\", \"i_mean_dcp_10daypartner_v3_Loan_Imbank_90day\": 0, \"i_std_dcp_10daypartner_v3_Loan_Imbank_90day\": 0, \"i_std_dcp_30daypartner_v3_Loan_Imbank_180day\": 0, \"i_std_dcp_30daypartner_v3_Loan_LoanAssistPlat_360day\": 0, \"i_length_first_v3_all_all_365day\": 0, \"i_std_freq_30dayrecord_v3_all_Consumfin_360day\": 0, \"i_std_freq_30dayrecord_v3_all_all_360day\": 0, \"ae_m12_id_orgnum_d\": 30, \"ae_m12_id_nbank_orgnum\": 0, \"ae_m6_id_orgnum_d\": 0, \"ae_m12_id_nbank_max_monnum\": 0, \"ae_m6_cell_avg_monnum\": 0, \"ae_m3_cell_nbank_cons_allnum\": 0, \"ae_m6_cell_nbank_avg_monnum\": 0, \"ae_m6_cell_nbank_else_cons_orgnum\": 0, \"ae_m3_id_allnum_d\": 0, \"ae_m1_id_nbank_cons_allnum\": 0, \"ae_m1_cell_nbank_orgnum\": 0, \"public_sum_count\": 5,\"post_total_debt_increse\":1,\"post_total_debt_decrese\":1}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("xj_sunstreaker_postloan_tsns", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

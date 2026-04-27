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
public class XJTSUnionStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "xj_union_tsns/bull_credit.drl",
            "xj_union_tsns/bus.drl",
            "xj_union_tsns/court.drl",
            "xj_union_tsns/xj_union_com_ts.dmn",
            "xj_union_tsns/xj_union_per_ts.dmn",
            "xj_union_tsns/XJ_UNION_TSNS.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1066506510898724864', 'ProcessCode': 'XJ_UNION_TSNS'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '91001,91002,91003,91008,91009,91010', 'segment_name': 'rule_intercept', 'strategy': '01', 'base_date': '2024-12-17', 'base_idno': '332602197511050073', 'base_gender': 1, 'base_age': 49, 'base_black': 0, 'base_type': 'U_PERSONAL', 'user_type': 'COMPANY', 'base_phone': '17727468452', 'product_code': '03002', 'base_marry_state': 'MARRIED', 'education': '', 'auth_status': 'AUTHORIZED', 'base_idno_4': '3326', 'base_idno_6': '332602', 'base_industry': '', 'ps_cri_record': 0, 'ps_involve_drug': 0, 'ps_drug': 0, 'ps_other': 0, 'ps_level': 'A', 'ps_level_detail': '未命中公安不良记录', 'ps_name_id': 0, 'court_admi_vio': 0, 'court_judge': 0, 'court_trial_proc': 0, 'court_tax_pay': 0, 'court_owed_owe': 0, 'court_tax_arrears': 0, 'court_dishonesty': 0, 'court_limit_entry': 0, 'court_high_cons': 0, 'court_pub_info': 0, 'court_cri_sus': 0, 'court_tax_arrears_amt_3y': 0, 'court_pub_info_amt_3y': 0, 'court_admi_vio_amt_3y': 0, 'court_judge_amt_3y': 0, 'court_docu_status': 0, 'court_proc_status': 0, 'court_fin_loan_con': 0, 'court_loan_con': 0, 'court_pop_loan': 0, 'court_tax_arrears_max': 0, 'court_pub_info_max': 0, 'court_admi_violation_max': 0, 'court_judge_max': 0, 'phone_on_line_days': 0, 'phone_on_line_state': '', 'i_cnt_partner_Loan_finance_180day': 0, 'i_cnt_partner_all_Imbank_90day': 0, 'i_std_cnt_10daypartner_all_Imbank_90day': 0, 'm_cnt_partner_all_finance_180day': 0, 'm_cnt_partner_all_Imbank_90day': 0, 'i_cnt_partner_all_P2pweb_90day': 0, 'i_cnt_partner_all_Imbank_180day': '', 'm_max_cnt_partner_daily_all_Unconsumerfinance_365day': '', 'm_ratio_cnt_grp_id_Loan_all_all': '', 'm_length_first_last_all_Imbank_60day': '', 'i_length_first_last_all_Imbank_365day': '', 'i_mean_dcp_10daypartner_v3_Loan_Imbank_90day': 0, 'i_std_dcp_10daypartner_v3_Loan_Imbank_90day': 0, 'i_std_dcp_30daypartner_v3_Loan_Imbank_180day': 0, 'i_std_dcp_30daypartner_v3_Loan_LoanAssistPlat_360day': 0, 'i_length_first_v3_all_all_365day': 0, 'i_std_freq_30dayrecord_v3_all_Consumfin_360day': 0, 'i_std_freq_30dayrecord_v3_all_all_360day': 0, 'product_rule': 0,'com_bus_saicRepChange_3m':1,'app_id':'a928998973514088448','com_bus_saicRepChange_6m':1}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("XJ_UNION_TSNS", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

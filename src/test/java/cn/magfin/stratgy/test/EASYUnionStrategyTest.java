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
public class EASYUnionStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "easy_union/base_info.drl",
            "easy_union/bull.drl",
            "easy_union/bus.drl",
            "easy_union/court.drl",
            "easy_union/public_security.drl",
            "easy_union/easy_union_com.dmn",
            "easy_union/easy_union_per.dmn",
            "easy_union/EASY_UNION.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q965590199272898560', 'ProcessCode': 'EASY_UNION'}, 'Body': {'Application': {'Variables': {'out_strategyBranch': '00001,01001,02001,05001,05002,06002,16001,74001,17003,33001,34001,35001,36001,72001', 'segment_name': 'rule_intercept', 'strategy': '01', 'base_date': '2024-06-17', 'base_idno': '420281197901280097', 'base_gender': 1, 'base_age': 45, 'base_black': 0, 'base_type': 'U_PERSONAL', 'user_type': 'PERSONAL', 'base_phone': '15821655009', 'product_code': '04002', 'base_marry_state': 'MARRIED', 'education': '高中', 'auth_status': 'AUTHORIZED', 'base_idno_4': '4202', 'base_idno_6': '420281', 'base_industry': '', 'mag_court_break_faith': 0, 'mag_court_high_cons': 0, 'mag_court_loan_con': 0, 'mag_court_pop_loan': 0, 'mag_fraudinfo_isMachdBlMakt': 0, 'mag_social_idc_name_in_black': 0, 'mag_social_name_tel_in_black': 0, 'phone_on_line_state': 'UNKNOWN', 'phone_on_line_days': 0, 'phone_check': 1, 'ps_name_id': 0, 'ps_cri_record': 0, 'ps_involve_drug': 0, 'ps_drug': 0, 'ps_run': 0, 'ps_amend': 0, 'ps_level': 'A', 'ps_level_detail': '未命中公安不良记录', 'court_admi_vio': 0, 'court_judge': 0, 'court_trial_proc': 0, 'court_tax_pay': 0, 'court_owed_owe': 0, 'court_tax_arrears': 0, 'court_dishonesty': 0, 'court_high_cons': 0, 'court_pub_info': 0, 'court_cri_sus': 0, 'court_tax_arrears_amt_3y': 0, 'court_pub_info_amt_3y': 0, 'court_admi_vio_amt_3y': 0, 'court_judge_amt_3y': 0, 'court_docu_status': 0, 'court_proc_status': 0, 'court_fin_loan_con': 0, 'court_loan_con': 0, 'court_pop_loan': 0, 'court_tax_arrears_max': 0, 'court_pub_info_max': 0, 'court_admi_violation_max': 0, 'court_judge_max': 0, 'i_cnt_partner_Loan_finance_180day': 0, 'i_cnt_partner_all_Imbank_90day': 0, 'i_std_cnt_10daypartner_all_Imbank_90day': 0, 'm_cnt_partner_all_finance_180day': 0, 'm_cnt_partner_all_Imbank_90day': 0, 'i_cnt_partner_all_P2pweb_90day': 0, 'i_cnt_partner_all_Imbank_180day': '', 'm_max_cnt_partner_daily_all_Unconsumerfinance_365day': '', 'm_ratio_cnt_grp_id_Loan_all_all': '', 'm_length_first_last_all_Imbank_60day': '', 'i_length_first_last_all_Imbank_365day': '', 'i_mean_dcp_10daypartner_v3_Loan_Imbank_90day': 0, 'i_std_dcp_10daypartner_v3_Loan_Imbank_90day': 0, 'i_std_dcp_30daypartner_v3_Loan_Imbank_180day': 0, 'i_std_dcp_30daypartner_v3_Loan_LoanAssistPlat_360day': 0, 'i_length_first_v3_all_all_365day': 0, 'i_std_freq_30dayrecord_v3_all_Consumfin_360day': 0, 'i_std_freq_30dayrecord_v3_all_all_360day': 0, 'yf_repayment_index': 0, 'yf_large_loan_installment_score': 0, 'yf_small_loan_installment_score': 0, 'yf_small_loan_guar_score': 0, 'yf_credit_risk_index': 0, 'yf_trans_fail_3m_cnt': 0, 'yf_small_loan_guar_org_cnt': 0, 'yf_consume_fin_org_cnt': 0, 'cts_act_047': 0, 'cts_act_044': 0, 'cts_act_156': 0, 'cts_reg_008': 0, 'cts_app_114': 0, 'cts_app_254': 0, 'cts_app_135': 0, 'cts_app_145': 0, 'cts_msg_017': 0, 'FIN_Loan_uninstall_0M_1M': '', 'FIN_Loan_all_0M_1M': 0, 'FIN_Debit_PCT_all_1M_2M': 0, 'FIN_Loan_Small_uninstall_0M_1M': 0, 'FIN_Loan_Small_all_0M_1M': 0, 'FIN_Loan_P2P_uninstall_0M_1M': 0, 'FIN_Loan_P2P_all_0M_1M': 0, 'jgv5_hbm20': '', 'ae_m12_id_orgnum_d': 0, 'ae_m12_id_nbank_orgnum': 0, 'ae_m6_id_orgnum_d': 0, 'ae_m12_id_nbank_max_monnum': 0, 'ae_m6_cell_avg_monnum': 0, 'ae_m3_cell_nbank_cons_allnum': 0, 'ae_m6_cell_nbank_avg_monnum': 0, 'ae_m6_cell_nbank_else_cons_orgnum': 0, 'ae_m3_id_allnum_d': 0, 'ae_m1_id_nbank_cons_allnum': 0, 'ae_m1_cell_nbank_orgnum': 0, 'product_rule': 0}}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("EASY_UNION", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

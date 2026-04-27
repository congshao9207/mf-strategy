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
public class GlReceiptTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "gl_receipt/receipt.drl",
            "gl_receipt/gl_receipt_risk.dmn",
            "gl_receipt/GL_RECEIPT.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q863837335698178048', 'ProcessCode': 'GL_RECEIPT'}, 'Body': {'Application': {'Variables': {'segment_name': 'rule_intercept', 'base_date': '2023-06-07', 'base_idno': '522122198912052211', 'base_gender': 1, 'base_age': 33, 'base_black': 0, 'base_type': 'U_PERSONAL', 'user_type': 'PERSONAL', 'base_phone': '13827276005', 'product_code': '03002', 'base_marry_state': 'MARRIED', 'strategy': '01', 'education': '', 'auth_status': 'AUTHORIZED', 'base_idno_4': '5221', 'base_idno_6': '522122', 'base_industry': '', 'apply_terms': 0, 'ae_m12_id_orgnum_d': 26, 'ae_m12_id_nbank_orgnum': 0, 'ae_m6_id_orgnum_d': 0, 'ae_m12_id_nbank_max_monnum': 0, 'ae_m6_cell_avg_monnum': 0, 'ae_m3_cell_nbank_cons_allnum': 0, 'court_admi_vio': 0, 'court_judge': 0, 'court_trial_proc': 0, 'court_tax_pay': 0, 'court_owed_owe': 0, 'court_tax_arrears': 0, 'court_dishonesty': 0, 'court_limit_entry': 0, 'court_high_cons': 0, 'court_pub_info': 0, 'court_cri_sus': 0, 'court_tax_arrears_amt_3y': 0, 'court_pub_info_amt_3y': 0, 'court_admi_vio_amt_3y': 0, 'court_judge_amt_3y': 0, 'court_docu_status': 0, 'court_proc_status': 0, 'court_fin_loan_con': 0, 'court_loan_con': 0, 'court_pop_loan': 0, 'court_tax_arrears_max': 0, 'court_pub_info_max': 0, 'court_admi_violation_max': 0, 'court_judge_max': 0, 'pd_credit_index_b': 0, 'pd_credit_index_a': 0, 'pd_credit_level_365': 0, 'pd_credit_level_30': 0, 'pd_repay_level_30': 0, 'pd_credit_level_60': 0, 'pd_repay_level_60': 0, 'ps_cri_record': 0, 'ps_involve_drug': 0, 'ps_drug': 0, 'ps_run': 0, 'ps_amend': 0, 'ps_name_id': 0, 'phone_on_line_state': 'UNKNOWN', 'phone_on_line_days': 0, 'mag_court_break_faith': 0, 'mag_court_high_cons': 0, 'mag_court_loan_con': 0, 'mag_court_pop_loan': 0, 'mag_fraudinfo_isMachdBlMakt': 0, 'mag_social_idc_name_in_black': 0, 'mag_social_name_tel_in_black': 0, 'phone_check': 1, 'ds_corp_nums_l1_l3': 1, 'ds_valid_amt_e_l1_l3': 1, 'ds_valid_amt_mbm_tb_increase_continue_p1_monthcount_l1_l12': 1, 'ds_valid_amt_l1_comparedby_valid_amt_l2_l13_avg_dbr': 1, 'ds_valid_amt_l1_l3_tb': 1, 'ds_ci_amt_l1_l6_ratio': 1, 'ds_valid_amt_top1_l1_l3_hb1': 1, 'ds_ci_count_30pct_monthcount_l1_l12': 1, 'ds_valid_count_l1_l12_avg_dbr_comparedby_l1_l36': 1, 'ds_valid_amt_top10_goods1_gini_l1_l6': 1, 'ds_valid_amt_top1_l22_l24_tb1': 1, 'ds_corp_nums_cgoe_l1_l24': 1, 'not_invoiced_days': 45.0, 'avg_invoice_amt_3m_to_year': 0.5, 'not_invoiced_months_6m': 2.0, 'avg_invoice_amt_6m_to_year': 0.5, 'avg_ent_cnt_6m_to_year': 0.5, 'total_invoice_cnt_6m_to_year': 0.8, 'red_invoice_months_12m': 4.0, 'void_invoice_months_12m': 2.0, 'avg_invoice_amt_1y_to_2y': 1.0, 'valid_invoice_cnt_6m_to_year': 0.5}}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("GL_RECEIPT", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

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
public class ZDStreakerTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "zd_sunstreaker/basic_refuse.drl",
            "zd_sunstreaker/credit.drl",
            "zd_sunstreaker/cross_check.drl",
            "zd_sunstreaker/diya.drl",
            "zd_sunstreaker/question_naire.drl",
            "zd_sunstreaker/sunstreaker_diya.dmn",
            "zd_sunstreaker/zd_sunstreaker_decision.dmn",
            "zd_sunstreaker/zd_sunstreaker_decision_yellow.dmn",
            "zd_sunstreaker/sunstreaker_zd.bpmn20.xml",
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{\"StrategyOneRequest\": {\"Header\": {\"InquiryCode\": \"Q930104159239335936\", \"ProcessCode\": \"sunstreaker_zd\"}, \"Body\": {\"Application\": {\"Variables\": {\"income_rate_gc\": -9999.0, \"business_amt_max_gc\": -9999.0, \"business_amt_min_gc\": -9999.0, \"business_diff_rate_gc\": -9999.0, \"account_statement_sum_gc\": -9999.0, \"last_year_value_gc\": -9999.0, \"account_statement_diff_gc\": -9999.0, \"indu_type_total_gc\": -9999.0, \"indu_total_last_year_diff_gc\": -9999.0, \"last_year_profit_rate_gc\": -9999.0, \"overall_profit_rate_gc\": -9999.0, \"gap_last_year_overall_profit_gc\": -9999.0, \"prior_year_profit_rate_gc\": -9999.0, \"gap_prior_year_overall_profit_gc\": -9999.0, \"last_year_pred_net_profit_gc\": -9999.0, \"last_year_net_profit_gc\": -9999.0, \"diff_last_year_net_profit_gc\": -9999.0, \"prior_year_pred_net_profit_gc\": -9999.0, \"prior_year_net_profit_gc\": -9999.0, \"diff_prior_year_net_profit_gc\": -9999.0, \"total_receive_gc\": -9999.0, \"sum_receive_gc\": -9999.0, \"max_receive_1_gc\": -9999.0, \"max_receive_2_gc\": -9999.0, \"max_diff_receive_gc\": -9999.0, \"profit_margin_gc\": -9999.0, \"gross_profit_margin_gc\": -9999.0, \"accounts_payable_sum_gc\": -9999.0, \"accounts_payable_total_gc\": -9999.0, \"income_rate_my\": -9999.0, \"income_rate_g_my\": -9999.0, \"income_max_sum_my\": -9999.0, \"income_last_year_my\": -9999.0, \"income_rate_max_my\": -9999.0, \"income_rate_min_my\": -9999.0, \"income_diff_rate_my\": -9999.0, \"business_amt_max_my\": -9999.0, \"business_amt_min_my\": -9999.0, \"business_diff_rate_my\": -9999.0, \"business_amt_max_g_my\": -9999.0, \"business_amt_min_g_my\": -9999.0, \"business_diff_rate_g_my\": -9999.0, \"last_year_profit_rate_my\": -9999.0, \"overall_profit_rate_my\": -9999.0, \"gap_last_year_overall_profit_my\": -9999.0, \"prior_year_profit_rate_my\": -9999.0, \"gap_prior_year_overall_profit_my\": -9999.0, \"last_year_pred_net_profit_my\": -9999.0, \"last_year_net_profit_my\": -9999.0, \"diff_last_year_net_profit_my\": -9999.0, \"prior_year_pred_net_profit_my\": -9999.0, \"prior_year_net_profit_my\": -9999.0, \"diff_prior_year_net_profit_my\": -9999.0, \"profit_sub_cost_my\": -9999.0, \"diff_profit_cost_my\": -9999.0, \"account_statement_sum_my\": -9999.0, \"last_year_value_my\": -9999.0, \"account_statement_diff_my\": -9999.0, \"profit_margin_my\": -9999.0, \"gross_profit_margin_my\": -9999.0, \"accounts_receivable_sum_my\": -9999.0, \"accounts_receivable_total_my\": -9999.0, \"accounts_payable_sum_my\": -9999.0, \"accounts_payable_total_my\": -9999.0, \"income_rate_last_year_in_total_fw\": -9999.0, \"income_rate_last_year_fw\": -9999.0, \"income_rate_per_per\": -9999.0, \"income_rate_coll_per_fw\": -9999.0, \"income_rate_coll_per_fw_diff\": -9999.0, \"income_rate_max1_coll_div_fw\": -9999.0, \"income_rate_min1_coll_div_fw\": -9999.0, \"income_rate_coll_div_diff_fw\": -9999.0, \"income_rate_sum_fw\": -9999.0, \"income_rate_max_fw\": -9999.0, \"income_rate_min_fw\": -9999.0, \"income_diff_rate_fw\": -9999.0, \"all_cost_monthly_fw\": -9999.0, \"cost_monthly_in_total_fw\": -9999.0, \"all_cost_monthly_diff_fw\": -9999.0, \"net_profit_last_year_fw\": -9999.0, \"net_profit_without_all_cost_fw\": -9999.0, \"net_profit_last_year_diff_fw\": -9999.0, \"account_statement_sum_fw\": -9999.0, \"account_statement_diff_fw\": -9999.0, \"net_profit_per_last_year_fw\": -9999.0, \"net_profit_per_calculate_last_year_fw\": -9999.0, \"net_profit_per_diff_fw\": -9999.0, \"net_profit_per_calculate_yb_last_year_fw\": -9999.0, \"net_profit_per_diff_yb_fw\": -9999.0, \"net_profit_last_year_calculate_fw\": -9999.0, \"net_profit_last_year_diff_1_fw\": -9999.0, \"net_profit_yb_last_year_calculate_fw\": -9999.0, \"net_profit_yb_last_year_diff_fw\": -9999.0, \"debt_receivable_total_fw\": -9999.0, \"debt_receivable_detail_fw\": -9999.0, \"debt_payable_total_fw\": -9999.0, \"debt_payable_detail_fw\": -9999.0, \"income_rate_mode_per_sc\": -9999.0, \"income_rate_product_per_sc\": -9999.0, \"income_rate_customer_per_sc\": -9999.0, \"income_rate_sum_sc\": -0.9999, \"income_rate_last_year_sc\": 1111.0, \"income_rate_max_sc\": 1111.0, \"income_rate_min_sc\": 1111.0, \"income_diff_rate_sc\": 0.0, \"income_rate_max_mode_div_sc\": -9999.0, \"income_rate_min_mode_div_sc\": -9999.0, \"income_rate_mode_div_diff_sc\": -9999.0, \"income_rate_max_product_div_sc\": -9999.0, \"income_rate_min_product_div_sc\": -9999.0, \"income_rate_product_div_diff_sc\": -9999.0, \"income_rate_max_customer_div_sc\": -9999.0, \"income_rate_min_customer_div_sc\": -9999.0, \"income_rate_customer_div_diff_sc\": -9999.0, \"account_statement_sum_sc\": 11.0, \"account_statement_diff_sc\": 0.99, \"net_profit_per_last_year_sc\": 0.11, \"net_profit_per_calculate_last_year_sc\": 1.0, \"net_profit_per_diff_sc\": 0.89, \"net_profit_per_calculate_yb_last_year_sc\": 1.0, \"net_profit_per_diff_yb_sc\": 0.89, \"net_profit_without_all_cost_sc\": 1039.0, \"net_profit_last_year_sc\": 1111.0, \"net_profit_last_year_diff_sc\": 0.06, \"net_profit_yb_last_year_sc\": 1111.0, \"net_profit_last_year_calculate_sc\": 122.21, \"net_profit_last_year_diff_1_sc\": 0.89, \"net_profit_yb_last_year_calculate_sc\": 122.21, \"net_profit_yb_last_year_diff_sc\": 0.89, \"gross_profit_without_raw_material_sc\": 1099.0, \"gross_profit_last_year_sc\": 122.21, \"gross_profit_diff_sc\": 7.99, \"gross_profit_yb_without_raw_material_sc\": 1099.0, \"gross_profit_yb_last_year_sc\": 122.21, \"gross_profit_diff_1_sc\": 7.99, \"gross_profit_per_last_year_sc\": 0.11, \"all_cost_monthly_sc\": 5.0, \"cost_monthly_in_total_sc\": 5.0, \"all_cost_monthly_diff_sc\": 0.0, \"debt_receivable_total_sc\": 11.0, \"debt_receivable_detail_sc\": 0.0, \"requipment_detail_price_sc\": 0.0, \"requipment_total_price_sc\": 1.0, \"debt_payable_total_sc\": 1.0, \"debt_payable_detail_sc\": 0.0, \"account_statement_income\": -9999.0, \"sale_amt\": 0, \"rule4_result\": -9999.0, \"sum_rec_income\": -9999.0, \"rule5_result\": -9999.0, \"T1_sale_amt\": -9999.0, \"rule6_result1\": -9999.0, \"rule6_result2\": -9999.0, \"stock_sale_amt\": -9999.0, \"rule6_result3\": -9999.0, \"sale_amt_cal_net_profit\": -9999.0, \"rule7_result\": -9999.0, \"expenditure_cal_cost_ratio\": -9999.0, \"net_profit_cal_cost_ratio\": -9999.0, \"rule8_result\": -9999.0, \"credit_file_not_fund_main\": 0, \"credit_file_not_fund_guar\": 0, \"credit_file_not_fund_guar_name\": \"\", \"trans_file_not_fund\": 1, \"template_no\": \"T_MANUFACTURE\", \"income_rate_max1_mode_div_sc\": -9999.0, \"income_rate_min1_mode_div_sc\": -9999.0, \"income_rate_max1_product_div_sc\": -9999.0, \"income_rate_min1_product_div_sc\": -9999.0, \"income_rate_max1_customer_div_sc\": -9999.0, \"income_rate_min1_customer_div_sc\": -9999.0, \"profit_end_month\": 11.0, \"this_year_net_profit\": 1212.0, \"last_year_net_profit\": 1111.0, \"before_last_year_net_profit\": 1111.0, \"sale_end_month\": 11.0, \"real_estate_net_worth\": 12000.0, \"real_estate_prop\": 1.0, \"interest_daily_amt\": 1.26, \"unsettled_business_loan_org_avg\": 0, \"unsettled_business_loan_org_cnt\": 0, \"unsettled_consume_loan_org_cnt\": 0, \"loan_credit_query_3month_cnt\": 1.0, \"total_credit_used_rate\": 0.0, \"invest_amt\": 10000.0, \"invested_capital\": 1.0, \"invest_bonus\": 1.0, \"main_age\": 20, \"regular_customer\": 0, \"loan_non_mortage_car_balance\": 0, \"fixed_term_deposit_balance\": 0, \"can_credit\": 0, \"guar_type\": 0, \"guar_this_year_net_profit\": 0, \"guar_last_year_net_profit\": 0, \"guar_last_year_sale_amt\": 0, \"guar_real_estate_net_worth\": 0, \"guar_interest_daily_amt\": 0, \"guar_age\": 0, \"guar_unsettled_business_loan_org_avg\": 0, \"guar_unsettled_business_loan_org_cnt\": 0, \"guar_unsettled_consume_loan_org_cnt\": 0, \"guar_loan_credit_query_3month_cnt\": 0, \"guar_total_credit_used_rate\": 0, \"guar_credit_overdrawn_min_payed_cnt\": 0, \"guar_work_type\": 0, \"guar_annual_income\": 0, \"ff\": 0, \"guar_is_join_model_T1\": 0, \"guar_is_join_model_T2\": 0, \"guar_is_join_model_T3\": 0, \"overall_interest_left\": 0.09, \"overall_interest_right\": 0.11, \"suggested_interest\": 0.08, \"provincial_guar_label\": 1, \"loan_period_fixed\": 24, \"profit_amt\": 0, \"end_month\": 0, \"credit_loan_overdue_2y_cnt\": 0, \"final_limit_high\": 100.0, \"final_limit_low\": 0, \"final_interest_high\": 0.15, \"final_interest_low\": 0.08, \"guar_type_diya\": 0, \"industry_interest_min\": 0.055, \"industry_interest_max\": 0.09, \"marriage_status\": \"UNKNOWN\", \"credit_overdrawn_min_payed_cnt\": 1.0, \"this_year_sale_amt\": 1212.0, \"last_year_sale_amt\": 1111.0, \"before_last_year_sale_amt\": 1111.0, \"weight_year_sale_amt\": 707.0, \"asset_debt_ratio\": 0.0, \"net_asset_amt\": 122325298.0, \"main_business\": \"A0111\", \"business_years\": 11.0, \"owner_type\": \"租赁\", \"business_operation_years\": 11.0, \"asset_amt\": 122355300.0, \"debt_amt\": 10002.0, \"debt_amt_total\": 30002.0, \"rel_repay_debt_amt\": 0.0, \"if_house\": 0, \"sale_loan_ratio\": 0.0, \"sale_amt_last_year\": 11110000.0, \"asset_debt_ratio_report\": 1, \"rel_repay_debt_amt_report\": 0, \"sale_loan_ratio_report\": 1, \"segment_name\": \"quota_model\"}}}}}";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("sunstreaker_zd", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

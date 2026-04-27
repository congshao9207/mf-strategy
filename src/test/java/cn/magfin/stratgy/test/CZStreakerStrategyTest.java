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
public class CZStreakerStrategyTest {

    private Map<String, Object> inputParam = Maps.newHashMap();

    private String[] resources = {
            "sunstreaker_sr/cross_validation.drl",
            "sunstreaker_sr/question_naire.drl",
            "sunstreaker_sr/question_naire_guarantor.drl",
            "sunstreaker_sr/xwed_sunstreaker_decision.dmn",
            "sunstreaker_sr/cz_sunstreaker_decision_yellow.dmn",
            "sunstreaker_sr/cz_sunstreaker_guarantor_decision.dmn",
            "sunstreaker_sr/sunstreaker_sr.bpmn20.xml"
    };

    @Before
    public void init() {

        Map<String, Object> map = Maps.newHashMap();
        String txtStr = "{'StrategyOneRequest': {'Header': {'InquiryCode': 'Q1113899300109348864', 'ProcessCode': 'sunstreaker_sr'}, 'Body': {'Application': {'Variables': {\"score_20\": 20,\n" +
                "\t\t\t\t\t\t\"result_003_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"cresult_015_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"sum_rec_income\": -9999.0,\n" +
                "\t\t\t\t\t\t\"a1check_fundratio_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"net_profit_value_T1_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"b1\": 102750.0,\n" +
                "\t\t\t\t\t\t\"result_007_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"b2\": 0.75,\n" +
                "\t\t\t\t\t\t\"score\": 30,\n" +
                "\t\t\t\t\t\t\"prior_year_profit_rate_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_net_profit_ratio_xty\": 0.15,\n" +
                "\t\t\t\t\t\t\"account_statement_diff_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"all_cost_monthly_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_seller_list_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"max_sale_amt_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_019_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"overall_interest_left\": 0.09,\n" +
                "\t\t\t\t\t\t\"a1income_statement_12m_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"result_005_2_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"score_30\": 0,\n" +
                "\t\t\t\t\t\t\"elec_fee_unit_T1_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"check_fundratio_xty\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_fundratio_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"business_amt_min_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_sum_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"c1\": 333000.0,\n" +
                "\t\t\t\t\t\t\"c2\": 1.2,\n" +
                "\t\t\t\t\t\t\"c3\": 1.5,\n" +
                "\t\t\t\t\t\t\"profitloss_sale_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_profit_without_all_cost_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"a1cal_profit2cost_ratio_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"survey_fundratio_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"result_015_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"income_rate_product_per_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cresult_003_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"A\": 216262.375,\n" +
                "\t\t\t\t\t\t\"B\": 189229.578125,\n" +
                "\t\t\t\t\t\t\"profit_end_month\": 4,\n" +
                "\t\t\t\t\t\t\"E\": 189229.578125,\n" +
                "\t\t\t\t\t\t\"receivable_amt_12m_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"net_profit_yb_last_year_diff_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"gross_profit_yb_last_year_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"trans_file_not_fund\": 0,\n" +
                "\t\t\t\t\t\t\"this_year_sale_amt\": 0,\n" +
                "\t\t\t\t\t\t\"BP\": 0,\n" +
                "\t\t\t\t\t\t\"income_statement_12m_xty\": 0,\n" +
                "\t\t\t\t\t\t\"top10_seller_list_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"a3_sale_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"a4_sale_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"overall_profit_rate_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_value_xty\": 1995000.0,\n" +
                "\t\t\t\t\t\t\"result_014_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"a4_sale_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"1st_receivable_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"term\": \"11\",\n" +
                "\t\t\t\t\t\t\"a3_sale_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"first_receivable_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"a5_sale_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"a6_sale_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"a\": 367100.0,\n" +
                "\t\t\t\t\t\t\"b\": 77062.5,\n" +
                "\t\t\t\t\t\t\"c\": 449550.00000000008,\n" +
                "\t\t\t\t\t\t\"result_001_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"d\": 0.7,\n" +
                "\t\t\t\t\t\t\"a1ncal_receivable_each_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"score_50\": 10,\n" +
                "\t\t\t\t\t\t\"a5_sale_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"cresult_016_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"e1\": 0,\n" +
                "\t\t\t\t\t\t\"result_014_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"m\": 1,\n" +
                "\t\t\t\t\t\t\"e2\": 0.0,\n" +
                "\t\t\t\t\t\t\"gross_profit_without_raw_material_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"prior_year_net_profit_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"p\": 0.0,\n" +
                "\t\t\t\t\t\t\"s2_spouse\": 0,\n" +
                "\t\t\t\t\t\t\"result_003_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"s\": 55,\n" +
                "\t\t\t\t\t\t\"income_rate_mode_div_diff_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"t\": 0.7,\n" +
                "\t\t\t\t\t\t\"cost_monthly_in_total_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"loan_to_deposit_ratio\": 0.0,\n" +
                "\t\t\t\t\t\t\"accounts_receivable_sum_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"owner_type\": \"自有\",\n" +
                "\t\t\t\t\t\t\"receivable_amt_12m_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"credit_file_not_fund_guar_name\": \"\",\n" +
                "\t\t\t\t\t\t\"result_013_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"suggested_interest\": 0.08,\n" +
                "\t\t\t\t\t\t\"gross_profit_diff_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_013_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"result_015_1_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"invest_amt\": 0,\n" +
                "\t\t\t\t\t\t\"result_014_2_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"indu_total_last_year_diff_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_profit2cost_ratio_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"provincial_guar_label\": 1,\n" +
                "\t\t\t\t\t\t\"income_receivable_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"rule5_result\": -9999.0,\n" +
                "\t\t\t\t\t\t\"T1_sale_amt\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_011_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_profit_cal_cost_ratio\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_profit_per_diff_yb_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_export_amt_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"a1_sale_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"business_diff_rate_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"credit_check_blocked\": \"A\",\n" +
                "\t\t\t\t\t\t\"cal_profit2cost_ratio_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"a1_sale_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"result_003_xty\": 1.0,\n" +
                "\t\t\t\t\t\t\"cresult_014_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"gross_profit_margin_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"gap_prior_year_overall_profit_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_customer_per_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"a2profitloss_sale_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"result_001_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"net_profit\": 917750.0,\n" +
                "\t\t\t\t\t\t\"result_001_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"is_mortgage_loan\": 0,\n" +
                "\t\t\t\t\t\t\"check_fundratio_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_005_1_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"cal_T1_cost_ratio_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"survey_fundratio_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"business_amt_max_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_buyer_list_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"total_real_estate_value_collateral\": 1110000.0,\n" +
                "\t\t\t\t\t\t\"second_receivable_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_T1_sale_amt_type_max_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"a2cal_T1_cost_ratio_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"before_last_net_profit\": 550000.0,\n" +
                "\t\t\t\t\t\t\"business_amt_min_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_max_mode_div_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_T1_cost_ratio_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"income_rate_g_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_017_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"receivable_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"i1\": 0.06,\n" +
                "\t\t\t\t\t\t\"i2\": 0.07,\n" +
                "\t\t\t\t\t\t\"i3\": 0.07,\n" +
                "\t\t\t\t\t\t\"i4\": 0.07,\n" +
                "\t\t\t\t\t\t\"i5\": 0.07,\n" +
                "\t\t\t\t\t\t\"income_rate_customer_div_diff_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_006_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_min_product_div_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"deposit_amt_6m\": 0,\n" +
                "\t\t\t\t\t\t\"income_last_year_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"receivable_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"s21_spouse\": 0,\n" +
                "\t\t\t\t\t\t\"cresult_001_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"cal_T1_sale_amt_type_min_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_profit2cost_ratio_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_022_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"gap_last_year_overall_profit_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_product_div_diff_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_profit_last_year_diff_1_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_statement_12m_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"credit_file_not_fund_main\": 0,\n" +
                "\t\t\t\t\t\t\"requipment_total_price_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"fixed_term_deposit_balance\": 0,\n" +
                "\t\t\t\t\t\t\"result_003_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"credit_loan_overdue_2y_cnt\": 0,\n" +
                "\t\t\t\t\t\t\"gross_profit_yb_without_raw_material_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_fundratio_xty\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_015_2_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"marriage_status\": \"UNMARRIED\",\n" +
                "\t\t\t\t\t\t\"result_005_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"survey_export_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"max_receive_1_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"diff_last_year_net_profit_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_min_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_profit_value_T1_xty\": 450000.0,\n" +
                "\t\t\t\t\t\t\"apply_amo\": 350000.0,\n" +
                "\t\t\t\t\t\t\"real_estate_prop\": 1.0,\n" +
                "\t\t\t\t\t\t\"result_004_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_receivable_each_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"prior_year_profit_rate_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"last_year_pred_net_profit_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"rule6_result1\": -9999.0,\n" +
                "\t\t\t\t\t\t\"loan_period_fixed\": 24,\n" +
                "\t\t\t\t\t\t\"total_credit_used_rate_spouse\": 0.0014000000000000003,\n" +
                "\t\t\t\t\t\t\"guar_real_estate_value_collateral\": 0,\n" +
                "\t\t\t\t\t\t\"debt_receivable_detail_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_profit2cost_ratio_xty\": 0.78,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_value_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"max_receive_2_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"rule6_result2\": -9999.0,\n" +
                "\t\t\t\t\t\t\"rule6_result3\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_006_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"account_statement_sum_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"credit_product\": \"微易贷（信用）\",\n" +
                "\t\t\t\t\t\t\"credit_overdrawn_min_payed_cnt\": 0.0,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_ratio_xty\": 0.97,\n" +
                "\t\t\t\t\t\t\"result_006_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"unsettled_business_loan_org_avg_spouse\": 0.0,\n" +
                "\t\t\t\t\t\t\"result_009_xty\": 0.97,\n" +
                "\t\t\t\t\t\t\"indu_type_total_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"risk_level\": 3,\n" +
                "\t\t\t\t\t\t\"survey_net_profit_ratio_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"business_diff_rate_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_asset_amt\": 1110000.0,\n" +
                "\t\t\t\t\t\t\"survey_bal_point_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"cal_T1_sale_amt_type_max_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_T1_cost_ratio_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_profit_yb_last_year_calculate_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_001_xty\": -9999.0,\n" +
                "\t\t\t\t\t\t\"max_sale_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_004_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"real_estate_worth\": 1110000.0,\n" +
                "\t\t\t\t\t\t\"survey_net_profit_ratio_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"result_016_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"survey_net_profit_ratio_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"result_021_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_004_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"cal_T0_net_profit_ratio_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"total_credit_used_rate\": 0.0,\n" +
                "\t\t\t\t\t\t\"net_profit_per_diff_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_008_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"raw_cost_T1_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"bprofitloss_sale_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_ratio_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"unsettled_consume_loan_org_cnt\": 0.0,\n" +
                "\t\t\t\t\t\t\"result_014_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_020_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_005_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"accounts_payable_sum_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_receivable_each_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"top10_buyer_list_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"result_015_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"s11\": 0,\n" +
                "\t\t\t\t\t\t\"result_009_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"receivable_amt_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"s13\": 10,\n" +
                "\t\t\t\t\t\t\"s12\": 5,\n" +
                "\t\t\t\t\t\t\"cal_t1_sale_amt_cus_max_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"receivable_amt_12m_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_013_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"credit_overdrawn_min_payed_cnt_spouse\": 0.0,\n" +
                "\t\t\t\t\t\t\"cal_export_amt_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"prior_year_pred_net_profit_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"diff_last_year_net_profit_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_max_product_div_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"t0_year_net_profit\": 0,\n" +
                "\t\t\t\t\t\t\"last_year_sale_amt\": 1110000.0,\n" +
                "\t\t\t\t\t\t\"s22\": 10,\n" +
                "\t\t\t\t\t\t\"s21\": 20,\n" +
                "\t\t\t\t\t\t\"s23\": 10,\n" +
                "\t\t\t\t\t\t\"main_business\": \"C1321\",\n" +
                "\t\t\t\t\t\t\"check_fundratio_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"s22_spouse\": 0,\n" +
                "\t\t\t\t\t\t\"income_receivable_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"last_year_profit_rate_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"check_fundratio_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"before_last_year_sale_amt\": 2220000.0,\n" +
                "\t\t\t\t\t\t\"result_006_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"diff_profit_cost_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"sale_amt_cal_net_profit\": -9999.0,\n" +
                "\t\t\t\t\t\t\"accounts_payable_sum_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"end_month\": 0,\n" +
                "\t\t\t\t\t\t\"s1\": 15,\n" +
                "\t\t\t\t\t\t\"s2\": 40,\n" +
                "\t\t\t\t\t\t\"result_008_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"coef\": 0.875,\n" +
                "\t\t\t\t\t\t\"has_spouse\": 1,\n" +
                "\t\t\t\t\t\t\"final_score\": 55,\n" +
                "\t\t\t\t\t\t\"loan_non_mortage_car_balance\": 0,\n" +
                "\t\t\t\t\t\t\"debt_receivable_total_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"asset_debt_ratio\": 0.0,\n" +
                "\t\t\t\t\t\t\"result_009_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"sum_receive_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_t1_sale_amt_cus_min_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"last_year_net_profit_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_max_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"a2nsurvey_receivable_each_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"income_rate_min_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_fundratio_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"unsettled_business_loan_org_cnt\": 0.0,\n" +
                "\t\t\t\t\t\t\"net_profit_value_T1_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"cal_T0_net_profit_ratio_xty\": 0,\n" +
                "\t\t\t\t\t\t\"debt_to_asset_ratio\": 0,\n" +
                "\t\t\t\t\t\t\"accounts_payable_total_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_013_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_profit_per_calculate_last_year_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"debt_payable_total_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"account_statement_sum_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_002_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"profitloss_sale_amt_xty\": 2055000.0,\n" +
                "\t\t\t\t\t\t\"net_profit_value_T1_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"second_receivable_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"invest_bonus\": 0,\n" +
                "\t\t\t\t\t\t\"ratio\": 3.1714285714285714,\n" +
                "\t\t\t\t\t\t\"this_year_net_profit\": 450000.0,\n" +
                "\t\t\t\t\t\t\"result_007_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"cal_T0_net_profit_ratio_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"income_statement_12m_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_ratio_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"account_statement_diff_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_ratio_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"rule4_result\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_profit_value_T1_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_012_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"rule7_result\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_T0_net_profit_ratio_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"last_year_value_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_T1_cost_ratio_xty\": 0.03,\n" +
                "\t\t\t\t\t\t\"profitloss_sale_amt_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"second_receivable_amt_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"max_sale_amt_xty\": 3000000.0,\n" +
                "\t\t\t\t\t\t\"final_interest\": 0.07,\n" +
                "\t\t\t\t\t\t\"result_019_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"last_year_pred_net_profit_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"prior_year_pred_net_profit_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"sale_amt\": -9999.0,\n" +
                "\t\t\t\t\t\t\"s11_spouse\": 0,\n" +
                "\t\t\t\t\t\t\"max_diff_receive_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_001_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"first_receivable_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"survey_T1_cost_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"check_fundratio_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_018_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"t_spouse\": 0.7,\n" +
                "\t\t\t\t\t\t\"gap_last_year_overall_profit_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"business_amt_max_g_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"template_no\": \"X_UNIVERSAL\",\n" +
                "\t\t\t\t\t\t\"result_005_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_value_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_receivable_amt_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"expenditure_cal_cost_ratio\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_023_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"all_cost_monthly_diff_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"diff_prior_year_net_profit_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_bal_point_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"business_years\": 5.0,\n" +
                "\t\t\t\t\t\t\"net_profit_per_calculate_yb_last_year_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_016_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"amt_1\": 308946.25,\n" +
                "\t\t\t\t\t\t\"income_rate_min_customer_div_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"amt_2\": 189229.578125,\n" +
                "\t\t\t\t\t\t\"interest_daily_amt\": 0,\n" +
                "\t\t\t\t\t\t\"result_007_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"profit_margin_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"main_age\": 43,\n" +
                "\t\t\t\t\t\t\"credit_file_not_fund_guar\": 0,\n" +
                "\t\t\t\t\t\t\"income_rate_max_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_008_xty\": 3.43,\n" +
                "\t\t\t\t\t\t\"net_profit_yb_last_year_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"s23_spouse\": 0,\n" +
                "\t\t\t\t\t\t\"result_016_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_010_xty\": 0.82,\n" +
                "\t\t\t\t\t\t\"net_profit_per_last_year_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_net_profit_ratio_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"business_amt_min_g_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_export_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_015_1_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_raw_cost_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_min_mode_div_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"overall_profit_rate_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_ratio_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"stock_sale_amt\": -9999.0,\n" +
                "\t\t\t\t\t\t\"overall_interest_right\": 0.11,\n" +
                "\t\t\t\t\t\t\"last_year_net_profit_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_012_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"receivable_amt_12m_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_014_1_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_value_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"unsettled_consume_loan_org_cnt_spouse\": 2.0,\n" +
                "\t\t\t\t\t\t\"cal_T0_net_profit_ratio_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"guar_numbers\": 0,\n" +
                "\t\t\t\t\t\t\"s1_spouse\": 0,\n" +
                "\t\t\t\t\t\t\"last_year_profit_rate_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"gross_profit_last_year_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"diff_prior_year_net_profit_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"profitloss_net_profit_value_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"total_receive_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_010_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"loan_credit_query_3month_cnt_spouse\": 0.0,\n" +
                "\t\t\t\t\t\t\"income_rate_last_year_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_011_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"result_005_xty\": 0.46,\n" +
                "\t\t\t\t\t\t\"last_year_net_profit\": 450000.0,\n" +
                "\t\t\t\t\t\t\"income_rate_mode_per_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_005_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"survey_T1_cost_amt_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_diff_rate_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"guar_tw_net_asset\": 0,\n" +
                "\t\t\t\t\t\t\"debt_payable_detail_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"gross_profit_per_last_year_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"max_sale_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"result_009_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"gross_profit_diff_1_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_013_xty\": 0.75,\n" +
                "\t\t\t\t\t\t\"cal_T1_sale_amt_cus_min_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"max_sale_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"s12_spouse\": 0,\n" +
                "\t\t\t\t\t\t\"real_estate_net_worth\": 1110000.0,\n" +
                "\t\t\t\t\t\t\"gap_prior_year_overall_profit_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"account_statement_income\": -9999.0,\n" +
                "\t\t\t\t\t\t\"business_diff_rate_g_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"profit_margin_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"unsettled_business_loan_org_cnt_spouse\": 0.0,\n" +
                "\t\t\t\t\t\t\"cal_T1_sale_amt_rec_max_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"result_003_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"profit_sub_cost_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_rate_max_customer_div_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_T1_sale_amt_type_min_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"requipment_detail_price_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"business_amt_max_gc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_max_sum_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"rule8_result\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_019_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_T1_sale_amt_rec_min_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"prior_year_net_profit_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"first_receivable_amt_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"can_credit\": 0,\n" +
                "\t\t\t\t\t\t\"a2_sale_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"income_statement_12m_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"a2_sale_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"result_007_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_020_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_015_2_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_statement_12m_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"cal_T1_sale_amt_cus_max_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"accounts_payable_total_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"account_statement_diff_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"l1b\": 1.1,\n" +
                "\t\t\t\t\t\t\"loan_credit_query_3month_cnt\": 0.0,\n" +
                "\t\t\t\t\t\t\"result_009_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"s13_spouse\": 0,\n" +
                "\t\t\t\t\t\t\"weight_year_sale_amt\": 2055000.0,\n" +
                "\t\t\t\t\t\t\"elec_fee_unit_T0_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_014_zz\": -9999.0,\n" +
                "\t\t\t\t\t\t\"a2survey_fundratio_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"account_statement_sum_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"net_profit_last_year_diff_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"segment_name\": \"quota_model\",\n" +
                "\t\t\t\t\t\t\"profitloss_sale_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"layer_screening_blocked\": \"A\",\n" +
                "\t\t\t\t\t\t\"profitloss_sale_amt_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"net_profit_last_year_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"invested_capital\": 0,\n" +
                "\t\t\t\t\t\t\"accounts_receivable_total_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"result_012_xty\": 0,\n" +
                "\t\t\t\t\t\t\"result_010_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"final_limit\": 189000,\n" +
                "\t\t\t\t\t\t\"result_010_gc\": -9999,\n" +
                "\t\t\t\t\t\t\"net_profit_last_year_calculate_sc\": -9999.0,\n" +
                "\t\t\t\t\t\t\"cal_T1_cost_ratio_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"a1\": 367100.0,\n" +
                "\t\t\t\t\t\t\"a2\": 1,\n" +
                "\t\t\t\t\t\t\"last_year_value_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"income_diff_rate_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"unsettled_business_loan_org_avg\": 0.0,\n" +
                "\t\t\t\t\t\t\"profit_amt\": 0,\n" +
                "\t\t\t\t\t\t\"2nd_receivable_amt_fw\": -9999,\n" +
                "\t\t\t\t\t\t\"cal_profit2cost_ratio_my\": -9999.0,\n" +
                "\t\t\t\t\t\t\"gross_profit_margin_gc\": -9999.0}}}}}\n";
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
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("sunstreaker_sr", inputParam);

        System.out.println("processInstanceId:" + processInstance.getId());
        Map<String, Object> outputVariables = new ResponseService().getOutputVariables(runtimeService, processInstance);
        System.out.println("outputVariables:" + outputVariables);
    }
}

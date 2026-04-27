package cn.magfin.stratgy.delegate;

import cn.magfin.stratgy.MfConfiguration;
import cn.magfin.stratgy.domain.OutDecisionBranchCode;
import com.google.common.collect.Maps;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.flowable.dmn.api.DmnDecisionService;
import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;
import org.flowable.engine.impl.el.FixedValue;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @created: 1/5/21
 * @package: cn.magfin.stratgy.service
 * @version: v1.0
 * @author: xiaoboli
 * @date: 1/5/21
 * @IDETools: IDEA
 * @description:
 */
@Service(value = "codeTranslator")
@Slf4j
@Setter
public class CodeTranslateService implements JavaDelegate {

    private FixedValue decisionName;


    @Override
    public void execute(DelegateExecution execution) {
        OutDecisionBranchCode codeRepo = (OutDecisionBranchCode) execution.getVariable("codeRepo");
        List<String> branchCodes = codeRepo.getBranchCodes();
        if (CollectionUtils.isEmpty(branchCodes)) {
            return;
        }

        MfConfiguration mfConfiguration = new MfConfiguration();
        DmnDecisionService dmnRuleService = mfConfiguration.dmnEngine().getDmnDecisionService();
        for (String branchCode : branchCodes) {
            Map<String, Object> param = Maps.newHashMap();
            param.put("code", branchCode);

            List<Map<String, Object>> decisionVariables = dmnRuleService.createExecuteDecisionBuilder().decisionKey(decisionName.getExpressionText()).variables(param).executeDecision();

            Map<String, Object> item;
            if (CollectionUtils.isNotEmpty(decisionVariables)) {
                item = decisionVariables.get(0);
                item.put("out_decisionBranchCode", branchCode);
                codeRepo.appendDetail(item);
            }
        }
    }
}

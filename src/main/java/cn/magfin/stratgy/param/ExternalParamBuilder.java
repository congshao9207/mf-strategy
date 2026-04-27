package cn.magfin.stratgy.param;

import cn.magfin.stratgy.domain.InputVariable;
import cn.magfin.stratgy.domain.OutDecisionBranchCode;
import cn.magfin.stratgy.domain.OutputVariable;
import cn.magfin.stratgy.domain.VariablesRepo;
import cn.magfin.stratgy.enums.ProcessCodeEnum;
import com.google.common.collect.Maps;

import java.util.Map;

/**
 * @created: 12/25/20
 * @package: cn.magfin.stratgy.param
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/25/20
 * @IDETools: IDEA
 * @description:
 */
public abstract class ExternalParamBuilder {
    public abstract ProcessCodeEnum onProcessCode();

    protected void buildCustomVariables(Map<String, Object> param) {
    }

    public final Map<String, Object> buildVariables(Map<String, Object> param) {
        Map<String, Object> buildParam = Maps.newHashMap();
        buildParam.put("codeRepo", new OutDecisionBranchCode());
        buildParam.put("varRepo", new VariablesRepo());
        buildParam.put("outputVar", new OutputVariable());
        buildParam.put("inputVar", new InputVariable().init(param));

        param.forEach(buildParam::put);

        buildCustomVariables(buildParam);
        return buildParam;
    }
}

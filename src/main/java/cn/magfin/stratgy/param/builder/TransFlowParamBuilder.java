package cn.magfin.stratgy.param.builder;

import cn.magfin.stratgy.delegate.ScoreService;
import cn.magfin.stratgy.enums.ProcessCodeEnum;
import cn.magfin.stratgy.param.ExternalParamBuilder;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @created: 12/25/20
 * @package: cn.magfin.stratgy.param.builder
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/25/20
 * @IDETools: IDEA
 * @description:
 */
@Service
public class TransFlowParamBuilder extends ExternalParamBuilder {

    @Override
    public ProcessCodeEnum onProcessCode() {
        return ProcessCodeEnum.TRANS_FLOW;
    }

    /**
     * 约定以"__"开头的Service为自定义Service.
     * @param param
     */
    @Override
    public void buildCustomVariables(Map<String, Object> param) {
        param.put("__scoreService", new ScoreService());
    }

}

package cn.magfin.stratgy.param.builder;

import cn.magfin.stratgy.enums.ProcessCodeEnum;
import cn.magfin.stratgy.param.ExternalParamBuilder;
import org.springframework.stereotype.Service;

/**
 * @created: 1/6/21
 * @package: cn.magfin.stratgy.param.builder
 * @version: v1.0
 * @author: xiaoboli
 * @date: 1/6/21
 * @IDETools: IDEA
 * @description:
 */
@Service
public class CommonParamBuilder extends ExternalParamBuilder {
    @Override
    public ProcessCodeEnum onProcessCode() {
        return ProcessCodeEnum.DEFAULT;
    }
}

package cn.magfin.stratgy.test;

import cn.magfin.stratgy.domain.io.Application;
import cn.magfin.stratgy.domain.io.Body;
import cn.magfin.stratgy.domain.io.req.StrategyOneRequest;
import cn.magfin.stratgy.domain.io.req.StrategyRequest;
import cn.magfin.stratgy.utils.JSONUtil;
import org.assertj.core.util.Maps;
import org.junit.Test;

/**
 * @created: 2/9/21
 * @package: cn.magfin.stratgy.test
 * @version: v1.0
 * @author: xiaoboli
 * @date: 2/9/21
 * @IDETools: IDEA
 * @description:
 */
public class UtilTest {

    @Test
    public void testJsonFormat() {
        StrategyRequest strategyRequest = new StrategyRequest();
        StrategyOneRequest strategyOneRequest = new StrategyOneRequest();
        Body body = new Body();
        Application application = new Application();
        application.setVariables(Maps.newHashMap("AA", "BB"));
        body.setApplication(application);
        strategyOneRequest.setBody(body);
        strategyRequest.setStrategyOneRequest(strategyOneRequest);

        String jsonMsg = JSONUtil.toJson(strategyOneRequest);
        System.out.println(jsonMsg);

    }
}

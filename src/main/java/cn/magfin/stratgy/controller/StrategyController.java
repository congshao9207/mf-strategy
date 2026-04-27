package cn.magfin.stratgy.controller;

import cn.magfin.stratgy.domain.io.req.StrategyRequest;
import cn.magfin.stratgy.domain.io.resp.StrategyResponse;
import cn.magfin.stratgy.enums.ProcessCodeEnum;
import cn.magfin.stratgy.exception.StrategyException;
import cn.magfin.stratgy.param.ExternalParamBuilder;
import cn.magfin.stratgy.service.ResponseService;
import cn.magfin.stratgy.utils.JSONUtil;
import com.google.common.base.Preconditions;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * @created: 12/23/20
 * @package: cn.magfin.stratgy
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/23/20
 * @IDETools: IDEA
 * @description:
 */
@RestController
@Slf4j
public class StrategyController {

    @Autowired
    private ProcessEngine processEngine;

    @Autowired
    private ResponseService responseService;

    @Autowired
    private List<ExternalParamBuilder> externalParamBuilderList;

    @GetMapping("/api/health/check")
    public Object healthCheck() {
        Map<String, Object> data = new HashMap<>();
        log.info("mf-strategy is running:{}", System.currentTimeMillis());
        data.put("status", "is running! ");

        return data;
    }

    @GetMapping("/rest/S1Public")
    public String strategy() {
        return "Welcome to MfStrategy JAX-RS Web Service";
    }

    @PostMapping("/rest/S1Public")
    public StrategyResponse strategy(@RequestBody StrategyRequest strategyRequest) {
        String requestMsg = JSONUtil.toJson(strategyRequest);
        log.info("strategyRequest:{}", requestMsg);
        try {
            String processCode = strategyRequest.getStrategyOneRequest().getHeader().getProcessCode();
            Map<String, Object> inputVariables = strategyRequest.getStrategyOneRequest().getBody().getApplication().getVariables();
            Preconditions.checkNotNull(processCode);
            Preconditions.checkState(Objects.nonNull(inputVariables) && !inputVariables.isEmpty());

            Optional<ExternalParamBuilder> externalParamBuilderOptional = externalParamBuilderList.stream().filter(e -> e.onProcessCode().name().equalsIgnoreCase(processCode)).findAny();
            if (!externalParamBuilderOptional.isPresent()) {
                externalParamBuilderOptional = externalParamBuilderList.stream().filter(e -> e.onProcessCode().equals(ProcessCodeEnum.DEFAULT)).findFirst();
            }
            ExternalParamBuilder externalParamBuilder = externalParamBuilderOptional.orElseThrow(() -> new StrategyException("未匹配到参数构建器:" + processCode));
            Map<String, Object> buildVariables = externalParamBuilder.buildVariables(inputVariables);

            RuntimeService runtimeService = processEngine.getRuntimeService();
            ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(processCode, buildVariables);

            StrategyResponse strategyResponse = responseService.buildResponseMsg(runtimeService, processInstance, strategyRequest);
            log.info("response:{}", strategyResponse);

            return strategyResponse;
        } catch (Exception e) {
            log.error("strategy exception", e);
            throw new StrategyException("strategy exception", e);
        }
    }


}

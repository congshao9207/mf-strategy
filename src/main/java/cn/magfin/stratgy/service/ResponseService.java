package cn.magfin.stratgy.service;

import cn.magfin.stratgy.domain.InputVariable;
import cn.magfin.stratgy.domain.OutDecisionBranchCode;
import cn.magfin.stratgy.domain.OutputVariable;
import cn.magfin.stratgy.domain.io.Application;
import cn.magfin.stratgy.domain.io.Body;
import cn.magfin.stratgy.domain.io.Header;
import cn.magfin.stratgy.domain.io.req.StrategyRequest;
import cn.magfin.stratgy.domain.io.resp.CategoriesItem;
import cn.magfin.stratgy.domain.io.resp.Reason;
import cn.magfin.stratgy.domain.io.resp.StrategyOneResponse;
import cn.magfin.stratgy.domain.io.resp.StrategyResponse;
import com.google.common.collect.Maps;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.compress.utils.Lists;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @created: 12/25/20
 * @package: cn.magfin.stratgy.service
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/25/20
 * @IDETools: IDEA
 * @description:
 */
@Service
@Slf4j
public class ResponseService {

    public StrategyResponse buildResponseMsg(RuntimeService runtimeService, ProcessInstance processInstance, StrategyRequest strategyRequest) {
        Map<String, Object> outputVariables = this.getOutputVariables(runtimeService, processInstance);
        StrategyResponse strategyResponse = new StrategyResponse();
        StrategyOneResponse strategyOneResponse = new StrategyOneResponse();

        Header header = strategyRequest.getStrategyOneRequest().getHeader();

        Body body = new Body();
        Application application = new Application();
        prepareOutVariables(outputVariables);
        application.setVariables(outputVariables);
        application.setCategories(buildCategories(outputVariables));
        body.setApplication(application);

        strategyOneResponse.setHeader(header);
        strategyOneResponse.setBody(body);
        strategyResponse.setStrategyOneResponse(strategyOneResponse);

        return strategyResponse;
    }

    private void prepareOutVariables(Map<String, Object> outputVariables) {
        Object outVar = outputVariables.get("outputVar");
        if (Objects.nonNull(outVar)) {
            ((OutputVariable) outVar).getVariables().forEach(outputVariables::put);
        }

        Object inputVar = outputVariables.get("inputVar");
        if (Objects.nonNull(inputVar)) {
            ((InputVariable) inputVar).getVariables().forEach(outputVariables::put);
        }

        outputVariables.remove("varRepo");
        outputVariables.remove("outputVar");
        outputVariables.remove("inputVar");
        outputVariables.remove("org.flowable.engine.rules.OUTPUT");


        List<String> ignoreKeys = Lists.newArrayList();
        outputVariables.forEach((k, v) -> {
            if (k.startsWith("__")) {
                ignoreKeys.add(k);
            }
        });

        for (String key : ignoreKeys) {
            outputVariables.remove(key);
        }
    }

    private List<CategoriesItem> buildCategories(Map<String, Object> inputVariables) {
        List<CategoriesItem> categoriesItems = Lists.newArrayList();
        if (MapUtils.isNotEmpty(inputVariables)) {
            Object outDecisionBranchCode = inputVariables.get("codeRepo");
            if (Objects.nonNull(outDecisionBranchCode)) {
                OutDecisionBranchCode branchCodeNode = (OutDecisionBranchCode)outDecisionBranchCode;
                List<Map<String, Object>> codesDetails = branchCodeNode.getCodesDetail();

                if (CollectionUtils.isNotEmpty(codesDetails)) {
                    for (Map<String, Object> codeDetail : codesDetails) {
                        CategoriesItem categoriesItem = new CategoriesItem();
                        Reason reason = new Reason();

                        reason.setVariables(codeDetail);
                        categoriesItem.setReason(reason);
                        categoriesItems.add(categoriesItem);
                    }
                    inputVariables.remove("codeRepo");
                }
            }
        }
        return categoriesItems;
    }


    public Map<String, Object> getOutputVariables(RuntimeService runtimeService, ProcessInstance processInstance) {
        Map<String, Object> outVariables = Maps.newHashMap();
        Map<String, Object> processVariables = null;
        Map<String, Object> variables = null;
        try {
            processVariables = processInstance.getProcessVariables();
        } catch (Exception e) {
            log.error("getOutputVariables-1 exception:", e);
        }

        try {
            variables = runtimeService.getVariables(processInstance.getId());
        } catch (Exception e) {
            log.error("getOutputVariables-2 exception");
        }


        if (MapUtils.isNotEmpty(processVariables)) {
            outVariables.putAll(processVariables);
        }

        if (MapUtils.isNotEmpty(variables)) {
            outVariables.putAll(variables);
        }

        return outVariables;
    }
}

package cn.magfin.stratgy.test;

import org.flowable.dmn.api.DmnDeploymentBuilder;
import org.flowable.dmn.api.DmnRepositoryService;
import org.flowable.dmn.engine.DmnEngineConfiguration;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.ProcessEngineConfiguration;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.DeploymentBuilder;

import java.io.InputStream;

/**
 * @created: 12/31/20
 * @package: cn.magfin.stratgy.test
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/31/20
 * @IDETools: IDEA
 * @description:
 */
public class MfStrategyTestConfiguration {


    public static ProcessEngine obtainProcessEngine(String[] resources) {
        InputStream resourceAsStream = MfStrategyTestConfiguration.class.getClassLoader().getResourceAsStream("flowable_cfg_test.xml");
        if (null == resourceAsStream) {
            throw new RuntimeException("build process engine failed.");
        }
        ProcessEngineConfiguration pec = ProcessEngineConfiguration.createProcessEngineConfigurationFromInputStream(resourceAsStream);
        ProcessEngine processEngine = pec.buildProcessEngine();

        RepositoryService repositoryService = pec.getRepositoryService();
        DeploymentBuilder deployment = repositoryService.createDeployment();
        boolean exists = false;
        for (String resource : resources) {
            if (resource.endsWith("drl") || resource.endsWith("xml")) {
                deployment.addClasspathResource(resource);
                exists = true;
            }
        }

        if (exists) {
            deployment.deploy();
        }


        DmnEngineConfiguration dec = DmnEngineConfiguration
                .createDmnEngineConfigurationFromInputStream(
                        MfStrategyTestConfiguration.class.getClassLoader().getResourceAsStream("flowable_cfg_test.xml")
                );
        dec.buildDmnEngine();
        DmnRepositoryService dmnRepositoryService = dec.getDmnRepositoryService();
        DmnDeploymentBuilder dmnDeploymentBuilder = dmnRepositoryService.createDeployment();
        exists = false;
        for (String resource : resources) {
            if (resource.endsWith("dmn")) {
                dmnDeploymentBuilder.addClasspathResource(resource);
                exists = true;
            }
        }
        if (exists) {
            dmnDeploymentBuilder.deploy();
        }
        return processEngine;
    }
}

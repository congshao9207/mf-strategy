package cn.magfin.stratgy;

import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.flowable.dmn.engine.DmnEngine;
import org.flowable.dmn.engine.DmnEngineConfiguration;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.ProcessEngineConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import javax.annotation.PostConstruct;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/**
 * @created: 12/23/20
 * @package: cn.magfin.stratgy
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/23/20
 * @IDETools: IDEA
 * @description:
 */
@Configuration
@Slf4j
public class MfConfiguration {

    protected static String dataSourceCfgPath;

    @Autowired
    private Environment env;

    @PostConstruct
    public void init() {
        dataSourceCfgPath = env.getProperty("cfg.path");
    }

    @Bean
    public ProcessEngine processEngine() {

        InputStream resourceAsStream = getResourceInputStream("processEngine build exception");

        assert resourceAsStream != null;
        ProcessEngineConfiguration pec = ProcessEngineConfiguration.createProcessEngineConfigurationFromInputStream(resourceAsStream);
        return pec.buildProcessEngine();
    }

    @Bean
    public DmnEngine dmnEngine() {
        InputStream resourceAsStream = getResourceInputStream("dmnEngine build exception");
        assert resourceAsStream != null;
        DmnEngineConfiguration dmnEc = DmnEngineConfiguration.createDmnEngineConfigurationFromInputStream(resourceAsStream);
        return dmnEc.buildDmnEngine();

    }

    private InputStream getResourceInputStream(String errorPlaceHolder) {
        InputStream resourceAsStream = null;
        try {
            String cfgPath = dataSourceCfgPath;

            if (Strings.isNotBlank(cfgPath)) {
                log.info("===================cfg path===================: {}", cfgPath);
                resourceAsStream = new FileInputStream(cfgPath);
            } else {
                resourceAsStream = MfConfiguration.class.getClassLoader().getResourceAsStream("flowable_cfg.xml");
                log.info("===================use inner cfg file===================");
            }
        } catch (FileNotFoundException e) {
            log.error(errorPlaceHolder, e);
        }
        return resourceAsStream;
    }
}

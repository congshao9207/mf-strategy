package cn.magfin.stratgy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * @created: 12/23/20
 * @package: PACKAGE_NAME
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/23/20
 * @IDETools: IDEA
 * @description:
 */
@Configuration
@EnableConfigurationProperties({LiquibaseProperties.class, ApplicationProperties.class})
@SpringBootApplication(scanBasePackages = {"cn.magfin"})
@ServletComponentScan(basePackages = "cn.magfin.stratgy")
public class MfStrategyApp {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(MfStrategyApp.class);
        app.run(args);
    }
}

package cn.magfin.stratgy;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @created: 12/23/20
 * @package: cn.magfin.stratgy
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/23/20
 * @IDETools: IDEA
 * @description:
 */
@Component
@ConfigurationProperties(prefix = "application", ignoreUnknownFields = false)
public class ApplicationProperties {

    /**
     * 文件保存路径
     */
    private String filePath = "/";
}

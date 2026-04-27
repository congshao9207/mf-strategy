package cn.magfin.stratgy.exception;

/**
 * @created: 12/25/20
 * @package: cn.magfin.stratgy.exception
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/25/20
 * @IDETools: IDEA
 * @description:
 */
public class StrategyException extends RuntimeException {

    public StrategyException(String msg, Throwable throwable) {
        super(msg, throwable);
    }

    public StrategyException(String msg) {
        super(msg);
    }
}

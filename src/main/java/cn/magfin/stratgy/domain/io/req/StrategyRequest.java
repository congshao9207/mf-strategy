package cn.magfin.stratgy.domain.io.req;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class StrategyRequest{

	@JsonProperty("StrategyOneRequest")
	private StrategyOneRequest strategyOneRequest;
}
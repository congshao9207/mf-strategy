package cn.magfin.stratgy.domain.io.resp;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class StrategyResponse{

	@JsonProperty("StrategyOneResponse")
	private StrategyOneResponse strategyOneResponse;
}
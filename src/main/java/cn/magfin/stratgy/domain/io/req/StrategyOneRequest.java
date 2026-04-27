package cn.magfin.stratgy.domain.io.req;

import cn.magfin.stratgy.domain.io.Body;
import cn.magfin.stratgy.domain.io.Header;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class StrategyOneRequest{

	@JsonProperty("Header")
	private Header header;

	@JsonProperty("Body")
	private Body body;

}
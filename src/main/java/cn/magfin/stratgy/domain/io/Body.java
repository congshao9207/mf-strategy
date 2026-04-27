package cn.magfin.stratgy.domain.io;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Body{

	@JsonProperty("Application")
	private Application application;
}
package cn.magfin.stratgy.domain.io;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Header{

	@JsonProperty("InquiryCode")
	private String inquiryCode;

	@JsonProperty("ProcessVersion")
	private int processVersion;

	@JsonProperty("ProcessCode")
	private String processCode;

	@JsonProperty("OrganizationCode")
	private String organizationCode;

	@JsonProperty("LayoutVersion")
	private int layoutVersion;
}
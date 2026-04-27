package cn.magfin.stratgy.domain.io;

import cn.magfin.stratgy.domain.io.resp.CategoriesItem;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@ToString
public class Application{

	@JsonProperty("Variables")
	private Map<String, Object> variables;

	@JsonProperty("Categories")
	private List<CategoriesItem> categories;
}
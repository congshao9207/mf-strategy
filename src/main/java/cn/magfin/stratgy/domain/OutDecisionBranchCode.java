package cn.magfin.stratgy.domain;

import com.google.common.collect.Lists;
import lombok.Getter;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @created: 12/25/20
 * @package: cn.magfin.stratgy.domain.io
 * @version: v1.0
 * @author: xiaoboli
 * @date: 12/25/20
 * @IDETools: IDEA
 * @description:
 */
@Getter
@ToString
public class OutDecisionBranchCode implements Serializable {
    private List<String> branchCodes = Lists.newArrayList();

    private List<Map<String, Object>> codesDetail = Lists.newArrayList();

    public void append(String code) {
        branchCodes.add(code);
    }

    public void appendDetail(Map<String, Object> detail) {
        if (Objects.nonNull(detail) && !detail.isEmpty()) {
            this.codesDetail.add(detail);
        }
    }
}

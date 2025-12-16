package pl.bialek.elk.search;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public record SearchMetaData(List<String> fields, String index, QueryType type) {
}

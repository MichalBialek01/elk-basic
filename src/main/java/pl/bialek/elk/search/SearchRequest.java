package pl.bialek.elk.search;

import co.elastic.clients.elasticsearch._types.SortOrder;
import lombok.Getter;

@Getter
public class SearchRequest {
    private String term;
    private PageRequest pageRequest;
    private String sortBy;
    private SortOrder sortOrder;

}

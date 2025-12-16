package pl.bialek.elk.search;

import co.elastic.clients.elasticsearch._types.query_dsl.MatchQuery;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class QueryBuilder {

    public static co.elastic.clients.elasticsearch.core.SearchRequest buildSearchRequest(@NonNull final SearchRequest searchRequest, @NonNull final SearchMetaData searchMetaData) {
        MatchQuery.Builder queryBuilder = new MatchQuery.Builder();

        if (QueryType.MATCH.equals(searchMetaData.type())) {
            queryBuilder.query(searchRequest.getTerm());

            for (String metaDataField : searchMetaData.fields()) {
                queryBuilder.field(metaDataField);
            }
        }


        int page = searchRequest.getPageRequest().getPage();
        int size = searchRequest.getPageRequest().getSize();
        int from = page <= 0 ? 0 : page * size;


        return new co.elastic.clients.elasticsearch.core.SearchRequest.Builder()
                .index(searchMetaData.index())
                .from(from)
                .size(size)
                .query(queryBuilder.build())
                .build();
    }


}

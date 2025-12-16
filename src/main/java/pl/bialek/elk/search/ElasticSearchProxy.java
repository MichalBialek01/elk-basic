package pl.bialek.elk.search;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import pl.bialek.elk.document.AbstractDocument;
import pl.bialek.elk.search.converter.DocumentDtoConverter;
import pl.bialek.elk.service.dto.BaseDto;

import java.io.IOException;
import java.util.*;

@Component
@RequiredArgsConstructor
public class ElasticSearchProxy<E extends AbstractDocument, T extends BaseDto> {
    public static final Logger LOGGER = LoggerFactory.getLogger(ElasticSearchProxy.class);

    private final Map<Class<E>, DocumentDtoConverter<E,T>> CONVERTER_MAP =  new HashMap<>(10);
    private final ElasticsearchClient elasticsearchClient;


    public List<T> search(final SearchRequest filters, final Class<E> documentClass, final SearchMetaData searchMetaData){
        try {
            SearchResponse<E> searchResponse = elasticsearchClient
                    .search(QueryBuilder.buildSearchRequest(filters,searchMetaData), documentClass);
            List<E> documents = searchResponse.hits().hits()
                    .stream()
                    .map(Hit::source)
                    .toList();

            DocumentDtoConverter<E, T> documentDtoConverter = CONVERTER_MAP.get(documentClass);
            return documents.stream()
                    .map(documentDtoConverter::map)
                    .toList();

        } catch (IOException e) {
            LOGGER.error("{}", e.getMessage(),e);
            return Collections.emptyList();
        }

    }

}

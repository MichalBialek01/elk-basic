package pl.bialek.elk.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.transport.endpoints.BooleanResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.io.ResourceLoader;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Mapping;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class IndexService {

    private static final Logger LOG = LoggerFactory.getLogger(IndexService.class);

    private final ElasticsearchClient elasticsearchClient;
    private final ResourceLoader resourceLoader;

    public void createIndices() {
        List<IndexInformation> indexInformation = getIndexInformation();
        if (indexInformation.isEmpty()) {
            return;
        }

        for (IndexInformation index : indexInformation) {
            deleteIndex(index);
            createIndex(index);
        }
    }

    private void createIndex(IndexInformation index) {
        try {
            final BooleanResponse exists = elasticsearchClient.indices()
                    .exists(e -> e.index(index.name())
                            .withJson(getAsInputStream(index.mappingPath())));
            if (!exists.value()) {
                return;
            }

            elasticsearchClient.indices().create(d -> d.index(index.name())
                    .settings(settings -> settings.withJson(getAsInputStream("static/settings.json")))
                    .mappings(t-> t.withJson(getAsInputStream(index.mappingPath())))

            );
        } catch (final Exception e) {
            LOG.error("{}", e.getMessage(), e);
        }
    }

    private InputStream getAsInputStream(String jsonPath) {
        try {
            return resourceLoader.getResource("classpath" + jsonPath).getInputStream();
        } catch (IOException e) {
            LOG.error("{}", e.getMessage(), e);
            return null;
        }
    }

    private void deleteIndex(IndexInformation index) {
        try {
            final BooleanResponse exists = elasticsearchClient.indices().exists(e -> e.index(index.name()));
            if (!exists.value()) {
                return;
            }

            elasticsearchClient.indices().delete(d -> d.index(index.name()));
        } catch (final Exception e) {
            LOG.error("{}", e.getMessage(), e);
        }
    }


    private List<IndexInformation> getIndexInformation() {
        ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false);
        scanner.addIncludeFilter(new AnnotationTypeFilter(Document.class));
        Set<BeanDefinition> beanDefinitions = scanner.findCandidateComponents("pl.bialek.elk");

        return beanDefinitions.stream()
                .map(IndexService::getIndexInformation)
                .filter(Objects::nonNull)
                .toList();
    }


    private static IndexInformation getIndexInformation(BeanDefinition beanDefinition) {
        try {
            final Class<?> documentClass = Class.forName(beanDefinition.getBeanClassName());
            return buildIndexInformation(documentClass);


        } catch (final ClassNotFoundException e) {
            LOG.error("{}", e.getMessage(), e);
            return null;
        }
    }

    private static IndexInformation buildIndexInformation(Class<?> documentClass) {
        return IndexInformation.builder().name(getIndexInformation(documentClass))
                .mappingPath(getIndexMappingPath(documentClass))
                .build();
    }

    private static String getIndexInformation(final Class<?> documentedClass) {
        final Document annotation = documentedClass.getAnnotation(Document.class);
        return annotation.indexName();
    }

    private static String getIndexMappingPath(final Class<?> documentedClass) {
        final Mapping annotation = documentedClass.getAnnotation(Mapping.class);
        return annotation.mappingPath();
    }


}

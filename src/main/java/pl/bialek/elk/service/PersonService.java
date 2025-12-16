package pl.bialek.elk.service;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.bialek.elk.document.person.PersonDocument;
import pl.bialek.elk.document.person.PersonRepository;
import pl.bialek.elk.search.ElasticSearchProxy;
import pl.bialek.elk.search.SearchRequest;
import pl.bialek.elk.search.SearchMetaData;
import pl.bialek.elk.service.dto.PersonDto;

import java.util.List;

import static pl.bialek.elk.search.QueryType.*;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonRepository personRepository;
    private final PersonDocumentDtoConverter personDocumentConverter;
    private final ElasticSearchProxy<PersonDocument,PersonDto> elasticSearchProxy;

    public void save(@NonNull final PersonDto personDto){
        personRepository.save(personDocumentConverter.map(personDto));
    }

    public List<PersonDto> search(@NonNull final SearchRequest searchRequest) {
        return elasticSearchProxy.search(searchRequest, PersonDocument.class, buildPersonDocumentMetaData());
    }

    private static SearchMetaData buildPersonDocumentMetaData() {
        return SearchMetaData.builder()
                .fields(List.of("name"))
                .index("person")
                .type(MATCH)
                .build();
    }
}

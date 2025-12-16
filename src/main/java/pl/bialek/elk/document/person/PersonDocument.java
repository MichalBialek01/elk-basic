package pl.bialek.elk.document.person;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Mapping;
import pl.bialek.elk.document.AbstractDocument;

@Getter
@SuperBuilder
@Setter
@Document(indexName = "person")
@Mapping(mappingPath  = "static/person.json")
public class PersonDocument extends AbstractDocument {
    private String name;
}

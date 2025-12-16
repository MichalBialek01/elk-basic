package pl.bialek.elk.service;

import lombok.NonNull;
import org.springframework.stereotype.Component;
import pl.bialek.elk.document.person.PersonDocument;
import pl.bialek.elk.search.converter.DocumentDtoConverter;
import pl.bialek.elk.service.dto.PersonDto;

@Component
public class PersonDocumentDtoConverter implements DocumentDtoConverter<PersonDocument, PersonDto> {

    @Override
    public Class<PersonDocument> getDocumentedClass() {
        return PersonDocument.class;
    }

    @Override
    public PersonDocument map(@NonNull final PersonDto personDto) {
        return PersonDocument.builder()
                .id(personDto.getId())
                .name(personDto.getName())
                .build();
    }

    @Override
    public PersonDto map(@NonNull final PersonDocument personDocument) {
        return PersonDto.builder()
                .id(personDocument.getId())
                .name(personDocument.getName())
                .build();
    }
}

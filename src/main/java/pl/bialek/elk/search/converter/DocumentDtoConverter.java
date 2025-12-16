package pl.bialek.elk.search.converter;

import lombok.NonNull;
import pl.bialek.elk.document.AbstractDocument;
import pl.bialek.elk.document.person.PersonDocument;
import pl.bialek.elk.service.dto.BaseDto;

public interface DocumentDtoConverter<E extends AbstractDocument, T extends BaseDto> {

    Class<PersonDocument> getDocumentedClass();

    T map(@NonNull final E personDto);

    E map(@NonNull final T personDocument);
}

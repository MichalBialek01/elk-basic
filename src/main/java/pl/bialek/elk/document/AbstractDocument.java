package pl.bialek.elk.document;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;
import lombok.experimental.SuperBuilder;

@JsonIgnoreProperties(ignoreUnknown = true)
@SuperBuilder
public class AbstractDocument {
    public String getId() {
        return id;
    }

    String id;

}

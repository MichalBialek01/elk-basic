package pl.bialek.elk.service;

import lombok.Builder;

@Builder
public record IndexInformation(
        String name,
        String mappingPath

) {
}

package pl.bialek.elk.service.dto;

import aQute.bnd.annotation.plugin.BndPlugin;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
public abstract class BaseDto {
    String id;
}

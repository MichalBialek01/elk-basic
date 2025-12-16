package pl.bialek.elk.service.dto;


import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class PersonDto extends BaseDto {
    private String name;

}


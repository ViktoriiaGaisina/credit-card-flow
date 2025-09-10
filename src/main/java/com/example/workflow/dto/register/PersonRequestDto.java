package com.example.workflow.dto.register;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PersonRequestDto {
    private String firstName;
    private String lastName;
    private String passData;//document number+series через пробем
    // и тип у которого паспорт
}

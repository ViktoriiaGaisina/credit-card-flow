package com.example.workflow.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PersonDto {
    private String firstName;
    private String lastName;
    private String birthPlace;
    private LocalDate dateBirth;
    private List<DocumentDto> documents;
    private List<AddressDto> addresses;
}

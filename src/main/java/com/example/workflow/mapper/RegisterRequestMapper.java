package com.example.workflow.mapper;

import com.example.workflow.dto.CreditApplicationDto;
import com.example.workflow.dto.DocumentDto;
import com.example.workflow.dto.PersonDto;
import com.example.workflow.dto.register.RegisterRequestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValueCheckStrategy = org.mapstruct.NullValueCheckStrategy.ALWAYS)
public abstract class RegisterRequestMapper {

    @Mapping(target = "channelCode", source = "channel.code")
    @Mapping(target = "personRequestDto.firstName", source = "person.firstName")
    @Mapping(target = "personRequestDto.lastName", source = "person.lastName")
    @Mapping(target = "personRequestDto.passData", source = "person", qualifiedByName = "toPassData")
    public abstract RegisterRequestDto toRegisterRequestDto(CreditApplicationDto creditApplicationDto);

    @Named("toPassData")
    protected String toPassData(PersonDto person) {
        if (person == null) {
            return null;
        }
        List<DocumentDto> documents = person.getDocuments();
        if (documents == null || documents.isEmpty()) {
            return null;
        }
        return documents.stream()
                .filter(documentDto -> "passport".equals(documentDto.getType()))
                .findFirst()
                .map(documentDto -> documentDto.getNumber() + documentDto.getSeries())
                .orElse(null);
    }
}
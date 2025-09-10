package com.example.workflow.mapper;

import com.example.workflow.dto.ChannelDto;
import com.example.workflow.dto.CreditApplicationDto;
import com.example.workflow.dto.DocumentDto;
import com.example.workflow.dto.PersonDto;
import com.example.workflow.dto.register.PersonRequestDto;
import com.example.workflow.dto.register.RegisterRequestDto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class RegisterRequestMapper {

    @Mapping(target = "channelCode", source = "channel", qualifiedByName = "toChannelCode")
    @Mapping(target = "personRequestDto", source = "person", qualifiedByName = "toPersonRqDto")
    public abstract RegisterRequestDto toRegisterRequestDto(CreditApplicationDto creditApplicationDto);

    @Named("toChannelCode")
    protected String toChannelCode(ChannelDto channel) {
        if(channel == null) return null;
        return (channel.getCode());
    }

    @Named("toPersonRqDto")
    protected PersonRequestDto toPersonRqDto(PersonDto person) {
        if (person == null) {
            return null;
        }
        PersonRequestDto dto = new PersonRequestDto();
        dto.setFirstName(person.getFirstName());
        dto.setLastName(person.getLastName());

        DocumentDto passData = new DocumentDto();
        if(person.getDocuments() != null)
        }
    }

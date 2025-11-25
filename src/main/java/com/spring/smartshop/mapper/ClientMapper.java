package com.spring.smartshop.mapper;

import com.spring.smartshop.dto.request.ClientRequestDTO;
import com.spring.smartshop.dto.response.ClientResponseDTO;
import com.spring.smartshop.entity.Client;
import com.spring.smartshop.entity.User;
import org.mapstruct.*;


@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "id", ignore = true)
    User toUser(ClientRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tier", constant = "BASIC")
    @Mapping(target = "user", source = "user")
    Client toClient(ClientRequestDTO dto, User user);



    @Mapping(target = "username", source = "user.username")
    @Mapping(target = "role", source = "user.role")
    ClientResponseDTO toResponse(Client client);
}

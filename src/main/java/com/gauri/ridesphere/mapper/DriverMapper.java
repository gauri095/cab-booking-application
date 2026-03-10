package com.gauri.ridesphere.mapper;

import com.gauri.ridesphere.dto.DriverResponse;
import com.gauri.ridesphere.entity.Driver;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface DriverMapper {

    @Mapping(target = "driverId", source = "id")
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userName", source = "user.name")
    @Mapping(target = "userEmail", source = "user.email")
    @Mapping(target = "rating", source = "rating")
    @Mapping(target = "vehicleNumber", source = "vehicleNumber")
    @Mapping(target = "vehicleType", source = "vehicleType")
    @Mapping(target = "isAvailable", source = "isAvailable")
    DriverResponse toResponse(Driver driver);

    // Optional: from creation/update DTO → entity
    // Driver toEntity(DriverCreateRequest dto);
}
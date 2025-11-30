package org.example.lab9.map;
import org.example.lab9.dto.CountryDto;
import org.example.lab9.entity.Country;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    @Mapping(target = "code",ignore = true)
    Country toEntity(CountryDto countryDto);

    CountryDto toDto(Country country);

    List<CountryDto>toDtoList(List<Country>countries);

}

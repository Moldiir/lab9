package org.example.lab9.service;

import org.example.lab9.dto.CountryDto;

import java.util.List;

public interface CountryService {

    List<CountryDto>getCountries();
    CountryDto getCountry(Long id);
    CountryDto addCountry(CountryDto countryDto);
    CountryDto updateCountry(CountryDto countryDto,Long id);
    boolean deleteCountry(Long id);

}

package org.example.lab9.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.lab9.dto.CountryDto;
import org.example.lab9.entity.Country;
import org.example.lab9.map.CountryMapper;
import org.example.lab9.repository.CountryRepository;
import org.example.lab9.service.CountryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class CountryServiceImpl implements CountryService {
    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    @Override
    public List<CountryDto>getCountries(){
        List<Country> countries =countryRepository.findAll();
        return countryMapper.toDtoList(countries);
    }

    @Override
    public CountryDto getCountry(Long id){
        Country country = countryRepository.findById(id).orElse(null);
        if (country == null){
            return null;
        }return countryMapper.toDto(country);
    }

    @Override
    public CountryDto addCountry(CountryDto countryDto){
        Country country =countryMapper.toEntity(countryDto);
        country.setId(null);
        Country saved = countryRepository.save(country);
        return countryMapper.toDto(saved);
    }



    @Override
    public CountryDto updateCountry(CountryDto countryDto,Long id){
        Country country = countryRepository.findById(id).orElse(null);
        if (country == null) return null;

        if (countryDto.getName() != null) {
            country.setName(countryDto.getName());
        }


        Country saved = countryRepository.save(country);
        return countryMapper.toDto(saved);
    }

    @Override
    public boolean deleteCountry(Long id){
        if (!countryRepository.existsById(id)){
            return false;
        }countryRepository.deleteById(id);
        return true;
    }
}

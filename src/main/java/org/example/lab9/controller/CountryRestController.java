package org.example.lab9.controller;

import lombok.RequiredArgsConstructor;
import org.example.lab9.dto.CountryDto;
import org.example.lab9.service.CountryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("api/country")
public class CountryRestController {

    private final CountryService countryService;

    @GetMapping
    public ResponseEntity<?> getCountries() {
        List<CountryDto> countries = countryService.getCountries();
        if (countries.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(countries, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCountry(@PathVariable("id") Long id) {
        CountryDto country = countryService.getCountry(id);
        if (country == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(country);
    }

    @PostMapping
    public ResponseEntity<?> addCountry(@RequestBody CountryDto countryDto) {
        CountryDto Dto = countryService.addCountry(countryDto);
        return new ResponseEntity<>(Dto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCountry(@RequestBody CountryDto countryDto,
                                           @PathVariable("id") Long id) {
        CountryDto Dto = countryService.updateCountry(countryDto, id);
        if (Dto == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(Dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCountry(@PathVariable("id") Long id) {
        boolean result = countryService.deleteCountry(id);
        if (result) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}

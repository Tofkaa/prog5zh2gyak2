package hu.mik.pte.prog5.turaklub.config;

import hu.mik.pte.prog5.turaklub.dto.SaveHikerDTO;
import hu.mik.pte.prog5.turaklub.dto.SaveTourDTO;
import hu.mik.pte.prog5.turaklub.entity.Hiker;
import hu.mik.pte.prog5.turaklub.entity.Tour;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();

        mapper.typeMap(SaveHikerDTO.class, Hiker.class)
                .addMappings(mapping -> mapping.skip(Hiker::setId));

        mapper.typeMap(SaveTourDTO.class, Tour.class)
                .addMappings(mapping -> mapping.skip(Tour::setId));

        return mapper;
    }

}

package hu.mik.pte.prog5.turaklub.service;

import hu.mik.pte.prog5.turaklub.dto.HikerDTO;
import hu.mik.pte.prog5.turaklub.dto.SaveHikerDTO;
import hu.mik.pte.prog5.turaklub.entity.Hiker;
import hu.mik.pte.prog5.turaklub.entity.Tour;
import hu.mik.pte.prog5.turaklub.repository.HikerRepository;
import hu.mik.pte.prog5.turaklub.repository.TourRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class HikerServiceImpl implements HikerService {

    private final HikerRepository hikerRepository;
    private final ModelMapper modelMapper;
    private final TourRepository tourRepository;

    public HikerServiceImpl(HikerRepository hikerRepository, ModelMapper modelMapper, TourRepository tourRepository) {
        this.hikerRepository = hikerRepository;
        this.modelMapper = modelMapper;
        this.tourRepository = tourRepository;
    }


    public List<HikerDTO> listHikers() {
        return this.hikerRepository.findAll()
                .stream()
                .map(hiker -> this.modelMapper.map(hiker, HikerDTO.class))
                .collect(Collectors.toList());
    }

    public HikerDTO loadHiker(Long id) {
       Hiker loadedHiker = this.getHikerOrThrow(id);
       return this.modelMapper.map(loadedHiker, HikerDTO.class);
    }

    @Transactional
    public HikerDTO createHiker(SaveHikerDTO dto) {
        Hiker hiker = this.modelMapper.map(dto, Hiker.class);
        this.hikerRepository.save(hiker);
        return this.modelMapper.map(hiker, HikerDTO.class);
    }

    @Transactional
    public HikerDTO updateHiker(Long id, SaveHikerDTO dto) {
        Hiker hiker =  this.getHikerOrThrow(id);
        this.modelMapper.map(dto, hiker);
        Hiker savedHiker = this.hikerRepository.save(hiker);
        return this.modelMapper.map(savedHiker, HikerDTO.class);
    }

    @Transactional
    public void deleteHiker(Long id) {
        Hiker hiker = this.getHikerOrThrow(id);

        for (Tour tour : tourRepository.findDistinctByHikers_Id(id)) {
            tour.getHikers().remove(hiker);
        }

        tourRepository.flush();

        this.hikerRepository.delete(hiker);
    }

    private Hiker getHikerOrThrow(Long id) {
        return this.hikerRepository.findById(id).orElseThrow(
                () -> new NotFoundException("nem talalhato a megadott id-val: "+ id)
        );
    }
}

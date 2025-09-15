package com.NIRDA.Knowledge.Services;

import com.NIRDA.Knowledge.Models.Sector;
import com.NIRDA.Knowledge.Respository.SectorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SectorService {

    private final SectorRepository sectorRepository;
    public SectorService(SectorRepository sectorRepository) {
        this.sectorRepository = sectorRepository;
    }


    public List<Sector> getAllSectors() {
        return sectorRepository.findAll();
    }

    public Sector getSectorById(UUID id) {
        return sectorRepository.findById(id).orElse(null);
    }

    public Sector createSector(Sector sector) {
        return sectorRepository.save(sector);
    }


    public Sector updateSector(UUID id, Sector sectorDetails) {
        Sector sector = sectorRepository.findById(id).orElse(null);
        if (sector != null) {
            sector.setSectorName(sectorDetails.getSectorName());
            sector.setDescription(sectorDetails.getDescription());
            return sectorRepository.save(sector);
        }
        return null;
    }


    public void deleteSector(UUID id) {
        sectorRepository.deleteById(id);
    }
}

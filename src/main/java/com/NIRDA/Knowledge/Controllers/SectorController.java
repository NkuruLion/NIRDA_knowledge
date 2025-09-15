package com.NIRDA.Knowledge.Controllers;

import com.NIRDA.Knowledge.Models.Sector;
import com.NIRDA.Knowledge.Services.SectorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/sectors")
public class SectorController {

    private final SectorService sectorService;
    public SectorController(SectorService sectorService) {
        this.sectorService = sectorService;
    }


    @GetMapping
    public List<Sector> getAllSectors() {
        return sectorService.getAllSectors();
    }

    @GetMapping("/{id}")
    public Sector getSectorById(@PathVariable UUID id) {
        return sectorService.getSectorById(id);
    }

    @PostMapping
    public Sector createSector(@RequestBody Sector sector) {
        return sectorService.createSector(sector);
    }

    @PutMapping("/{id}")
    public Sector updateSector(@PathVariable UUID id, @RequestBody Sector sectorDetails) {
        return sectorService.updateSector(id, sectorDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteSector(@PathVariable UUID id) {
        sectorService.deleteSector(id);
    }

}

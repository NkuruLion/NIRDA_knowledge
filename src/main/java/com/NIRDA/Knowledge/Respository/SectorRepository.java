package com.NIRDA.Knowledge.Respository;

import com.NIRDA.Knowledge.Models.Sector;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SectorRepository extends JpaRepository<Sector, UUID> {

}

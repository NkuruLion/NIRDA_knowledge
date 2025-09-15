package com.NIRDA.Knowledge.Respository;

import com.NIRDA.Knowledge.Models.Milestone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MilestoneRepository extends JpaRepository<Milestone, UUID> {

}

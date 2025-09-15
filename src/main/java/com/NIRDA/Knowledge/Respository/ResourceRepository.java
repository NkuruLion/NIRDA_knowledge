package com.NIRDA.Knowledge.Respository;

import com.NIRDA.Knowledge.Models.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ResourceRepository extends JpaRepository<Resource, UUID> {

}

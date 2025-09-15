package com.NIRDA.Knowledge.Respository;

import com.NIRDA.Knowledge.Models.Communication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;


@Repository
public interface CommunicationRepository extends JpaRepository<Communication, UUID> {

}

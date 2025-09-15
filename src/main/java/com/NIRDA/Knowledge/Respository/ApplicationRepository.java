package com.NIRDA.Knowledge.Respository;

import com.NIRDA.Knowledge.Models.Application;
import com.NIRDA.Knowledge.Models.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ApplicationRepository extends JpaRepository<Application, UUID> {

    long countByUser_Email(String email);


    long countByStatus(ApplicationStatus status);


    long countByUser_EmailAndStatus(String email, ApplicationStatus status);
}

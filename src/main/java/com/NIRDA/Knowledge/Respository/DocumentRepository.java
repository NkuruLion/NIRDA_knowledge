package com.NIRDA.Knowledge.Respository;

import com.NIRDA.Knowledge.Models.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DocumentRepository extends JpaRepository<Document, UUID> {
}

package com.NIRDA.Knowledge.Services;

import com.NIRDA.Knowledge.Models.Communication;
import com.NIRDA.Knowledge.Respository.CommunicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CommunicationService {
    private final CommunicationRepository repo;
    public CommunicationService(CommunicationRepository repo) { this.repo = repo; }

    public List<Communication> getAll() { return repo.findAll(); }
    public Communication getById(UUID id) { return repo.findById(id).orElseThrow(); }
    public Communication create(Communication c) { return repo.save(c); }
    public Communication update(UUID id, Communication c) {
        Communication comm = getById(id);
        comm.setContent(c.getContent());
        comm.setReadStatus(c.getReadStatus());
        comm.setMessageType(c.getMessageType());
        comm.setSentDate(c.getSentDate());
        return repo.save(comm);
    }
    public void delete(UUID id) { repo.deleteById(id); }

    public Communication markAsRead(UUID id) {
        Communication comm = getById(id);
        comm.setReadStatus(true);
        return repo.save(comm);
    }
}

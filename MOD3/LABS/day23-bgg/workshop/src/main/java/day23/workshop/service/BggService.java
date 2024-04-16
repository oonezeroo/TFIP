package day23.workshop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import day23.workshop.model.Bgg;
import day23.workshop.repo.BggRepo;

@Service
public class BggService {
    
    @Autowired
    BggRepo repo;

    public List<Bgg> findByName(String search){
        return repo.findByName(search);
    }

}

package ibf2023.day22.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ibf2023.day22.Exception.RSVPNotFoundException;
import ibf2023.day22.model.RSVP;
import ibf2023.day22.repo.RSVPRepository;

@Service
public class RSVPService {

    @Autowired
    RSVPRepository repo;

    public int count() {
        return repo.count();

    }

    public List<RSVP> findAll() {
        return repo.findAll();
    }

    public List<RSVP> findRSVPByName(String name) {
        return repo.findRSVPByName(name);
    }

    public Boolean saveRSVP(RSVP rsvp) {
        return repo.saveRSVP(rsvp);
    }

    public Boolean updateRSVP(RSVP rsvp) throws RSVPNotFoundException {
        boolean exist = repo.isRSVPExist(rsvp.getEmail());
        if (!exist) {
            throw new RSVPNotFoundException("RSVP " + rsvp.getEmail() + "not found");
        }
        return repo.updateRSVP(rsvp);
    }

  
}

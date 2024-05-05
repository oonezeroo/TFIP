package sg.edu.nus.iss.pafrevision.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sg.edu.nus.iss.pafrevision.model.AggregatedRSVP;
import sg.edu.nus.iss.pafrevision.model.RSVP;
import sg.edu.nus.iss.pafrevision.repo.RSVPRepo;

@Service
public class RSVPService {
    @Autowired
    private RSVPRepo rsvpRepository;

    public List<RSVP> getAllRSVP(String s){
        return rsvpRepository.getAllRSVP(s);
    }

    public RSVP searchRSVPbyEmail (String email){
        return rsvpRepository.searchRSVPbyEmail(email);
    }

    public RSVP insertRSVP(RSVP rsvp){
        return rsvpRepository.insertRSVP(rsvp);
    }

    public boolean updateRSVP(RSVP rsvp){
        return rsvpRepository.updateRSVP(rsvp);
    }

    public int getTotalRSVP(){
        return rsvpRepository.getTotalRSVP();
    }

    public List<AggregatedRSVP> aggregateRSVPByFoodType(){
        return rsvpRepository.aggregateRSVPByFoodType();
    }
}

package ibf2023.day22.repo;

import java.sql.Date;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import ibf2023.day22.model.RSVP;

@Repository
public class RSVPRepository implements RSVPQueries {

    @Autowired
    private JdbcTemplate template;

    public int count() {
        int rs = template.queryForObject(COUNT_RSVP, Integer.class);
        return rs;
    }

    public List<RSVP> findAll() {
        List<RSVP> result = new LinkedList<RSVP>();
        result = template.query(ALL_RSVP, BeanPropertyRowMapper.newInstance(RSVP.class)); // helper class: help map java
                                                                                          // class attr to columns name
        return result;
    }

    public List<RSVP> findRSVPByName(String name) {
        List<RSVP> result = new LinkedList<RSVP>();

        name = "%" + name + "%";
        final SqlRowSet rs = template.queryForRowSet(GET_RSVP_BY_NAME, name);

        while (rs.next()) {
            RSVP r = new RSVP();
            r.setId(rs.getInt("id"));
            r.setFullName(rs.getString("full_name"));
            r.setPhone(rs.getString("phone"));
            r.setEmail(rs.getString("email"));
            r.setComment(rs.getString("comment"));
            Date date = (Date) rs.getObject("confirmation_date");
            r.setConfirmationDate(date);
            result.add(r);
        }

        return result;
    }

    public Boolean saveRSVP(RSVP rsvp) {
        int insertResult = 0;
        insertResult = template.update(INSERT_RSVP, rsvp.getFullName(), rsvp.getEmail(), rsvp.getPhone(),
                rsvp.getConfirmationDate(), rsvp.getComment());
        // is record is not there, it will insert if nt it will do nth
        return insertResult > 0 ? true : false;
    }

    public Boolean updateRSVP(RSVP rsvp) {
        int insertResult = 0;
        insertResult = template.update(UPDATE_RSVP, rsvp.getPhone(), rsvp.getConfirmationDate(), rsvp.getComment(),
                rsvp.getEmail());
        return insertResult > 0 ? true : false;
    }

    public boolean isRSVPExist(String email) {
        boolean isRSVPExist = false;

        final SqlRowSet rs = template.queryForRowSet(COUNT_RSVP_BY_EMAIL, email);

        if (rs.next()) {
            int x = rs.getInt("count");
            if (x > 0) {
                isRSVPExist = true;
            }

        }
        return isRSVPExist;
    }

}

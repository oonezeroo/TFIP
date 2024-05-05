package sg.edu.nus.iss.pafrevision.repo;

public class Queries {
    public static final String SQL_SELECT_ALL_RSVP = """
                SELECT id, full_name, email, phone, DATE_FORMAT(confirmation_date, \"%d/%m/%Y\") as confirmation_date, comment, food_type FROM RSVP
            """;

    public static final String SQL_SELECT_RSVP_BY_NAME = """
            SELECT id, full_name, email, phone, DATE_FORMAT(confirmation_date, \"%d/%m/%Y\") as confirmation_date, comment, food_type FROM RSVP where full_name = ?
            """;

    public static final String SQL_INSERT_RSVP = """
            INSERT INTO RSVP(full_name, email, phone, confirmation_date, comment, food_type) values(?,?,?,?,?,?)
            """;

    public static final String SQL_UPDATE_RSVP = """

            UPDATE rsvp SET full_name = ?, email = ? , phone = ?, confirmation_date = ?, comment = ?, food_type = ?
            """;

    public static final String SQL_TOTAL_CNT_RSVP = """
                SELECT COUNT(*) as total FROM rsvp
                    """;


    public static final String SQL_SEARCH_RSVP_BY_EMAIL = """
        SELECT id, full_name, email, phone,
        DATE_FORMAT(confirmation_date, \"%d/%m/%Y\") as confirmation_date,
        comment, food_type FROM rsvp WHERE email = ?
            """;
}

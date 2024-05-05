package ibf2023.paf.day24.repo;

public interface Queries {
    public static final String SAVE_ORDER = """
            insert into orders(customer_id, delivery_date, rush, comments, order_id)
            values(? , ? , ?, ?, ?);
                """;
    public static final String SAVE_ORDER_DETAILS = """
    insert into order_details(item, quantity, order_id) values(?, ?, ?);

                """;

    public static final String SAVE_CUSTOMERS = """
                insert into customers(customer_id, name, email) values (?,?,?);

            """;
}

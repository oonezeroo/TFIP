-- database acme
drop database if exists acme;

create database acme;

use acme;

-- parent table
create table purchase_orders (
    order_id char(8) not null, 
    name varchar(128) not null,
    order_date DATETIME default CURRENT_TIMESTAMP, 

    constraint pk_order_id primary key(order_id) -- constraint is to give a naming if not mysql will give one
);

create table line_items (
    id int auto_increment, 
    sku varchar(16) not null,
    quantity int default 1, 
    order_id char(8) not null,

    constraint pk_id primary key(id),

    constraint fk_order_id foreign key(order_id)
        references purchase_orders(order_id)
);
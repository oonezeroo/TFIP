drop database if exists mamashop;

create database mamashop;

use mamashop;

create table customers(
    customer_id varchar(8) not null,
    name varchar(10) not null,
    email varchar(100) not null,

    constraint pk_customer_id primary key (customer_id)
    );

create table orders(
    customer_id varchar(8) not null,
    order_id varchar(8) not null,
    delivery_date datetime not null,
    rush tinyint,
    comments text,

    constraint pk_order_id primary key (order_id),
    constraint fk_customer_id foreign key (customer_id) references customers(customer_id)
);


create table order_details(
    order_id varchar(8) not null,
    item varchar(32) not null,
    quantity int default 1,

    constraint fk_order_id foreign key (order_id) references orders(order_id)

);

grant all privileges on mamashop.* to 'day24'@'%';

flush privileges;
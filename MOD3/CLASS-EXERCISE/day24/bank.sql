drop database if exists bank;

create database bank;

use bank;

create table accounts (
    acc_id char(4) not null,
    name varchar(32) not null,
    balance decimal(10, 2) 0.0,
    last_update datetime default current_timestamp
       on update current_timestamp,
    constraint accounts_pk primary key (acc_id);
    constraint chk_balance check (balance >= 0.0)
);

insert into accounts(acc_id, name, balance) values
    ('abcd', 'fred', 500.00),
    ('1234', 'barney', 1000.00);


    start transanction

    update accounts
    set balance = balance - 100.00
    where acc_id = '1234';



    select * from accounts;


    rollback;

    commit;

    update accounts set balance = balance -50.00 where acc_id='1234';


    
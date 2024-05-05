drop table if exists countries;



create table if not exists countries(
	country_id int not null auto_increment primary key,
    country_name varchar(20) not null,
    region_id int not null
);


create table if not exists dup_countries
like countries;


create table jobs(
	job_id int not null auto_increment primary key,
    job_title varchar(30),
    min_salary decimal(6,2),
    max_salary decimal(6,2),
    check (max_salary <= 25000)
);


create table countries(
	country_id int not null auto_increment,
    country_name varchar(50),
    region_id int not null,
    
    primary key(country_id),
    check(country_name in ('China', 'India', 'Italy'))
    
);

drop table if exists job_history ;

create table job_history(
	employee_id int not null,
    start_date date not null,
    end_date date not null
    constraint check_end_date_format check(end_date like '--/--/----'),
    job_id int,
    department_id int
    
	
);

drop table countries;
CREATE TABLE IF NOT EXISTS countries(
    -- Column to store the two-letter country code, marked as NOT NULL (required)
    COUNTRY_ID varchar(2) NOT NULL,

    -- Column to store the name of the country (up to 40 characters), marked as NOT NULL (required)
    COUNTRY_NAME varchar(40) NOT NULL,

    -- Column to store the region ID with decimal precision of 10, 0, marked as NOT NULL (required)
    REGION_ID decimal(10,0) NOT NULL,

    -- Adding a UNIQUE constraint on the COUNTRY_ID column to enforce uniqueness
    constraint UNIQUE(COUNTRY_ID)
);

drop table jobs;
create table if not exists jobs(
	job_id int not null,
    job_title varchar(100) default '',
    min_sal decimal(10, 2) default 8000,
    max_sal decimal(10, 2) default null    
);

insert jobs
(job_id)
values 
(87432);

select * from jobs;


drop table countries;
create table if not exists countries(
	country_id int not null unique primary key,
    region_id int not null
);


create table jobs(
	job_id int not null unique auto_increment,
    constraint pk_id primary key(job_id)
);

drop table job_history;
create table if not exists job_history(
	employee_id int not null unique auto_increment,
    job_id int,
    constraint em_pk_id primary key(employee_id),
    constraint fk_job_id foreign key(job_id) references jobs(job_id) ON DELETE SET NULL on update no action
)engine=innodb;

drop table jobs;
drop table job_history;
drop table employees;

CREATE TABLE IF NOT EXISTS employee ( 
employee_id int not null,
FIRST_NAME varchar(20) DEFAULT NULL, 
LAST_NAME varchar(25) NOT NULL, 
JOB_ID int, 
SALARY decimal(8,2) DEFAULT NULL, 
FOREIGN KEY(JOB_ID) 
REFERENCES  jobs(job_id)
ON DELETE SET NULL 
ON UPDATE SET NULL
);

desc countries;
select * from countries;

insert into countries(country_id, country_name, region_id)
values(1, 'uk', 1);

insert into countries(country_id, region_id)
values(2, 2);

create table if not exists country_new
as select * from countries;
select * from country_new;

insert into country_new(country_id, country_name, region_id)
values(2, 'indian', 2),
(3, 'us', 3),
(4, 'china', 4);

select * from countries;
drop table countries;
delete from country_new where country_id=2;

create table countries(
country_id int,
country_name varchar(100),
region_id int
);
insert into countries
select * from country_new;
drop table  country_new;


drop table employee;
create table employee as 
select * from employees;


update employee set email_address='not available'
where city = 'Seattle';

UPDATE employee
SET email_address = 'red@email.com'
WHERE city ='Redmond';

select * from employee;

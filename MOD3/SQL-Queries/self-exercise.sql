DROP TABLE IF EXISTS regions;
CREATE TABLE regions (
 REGION_ID decimal(5,0) NOT NULL PRIMARY KEY,
  REGION_NAME varchar(25) DEFAULT NULL
);


DROP TABLE IF EXISTS countries;
CREATE TABLE countries     (
  COUNTRY_ID varchar(2) NOT NULL,
  COUNTRY_NAME varchar(40) DEFAULT NULL,
  REGION_ID decimal(10,0) DEFAULT NULL,
  PRIMARY KEY (COUNTRY_ID),
  KEY COUNTR_REG_FK (REGION_ID)
) ;


DROP TABLE IF EXISTS locations;
CREATE TABLE locations (
  LOCATION_ID decimal(4,0) NOT NULL DEFAULT 0,
  STREET_ADDRESS varchar(40) DEFAULT NULL,
  POSTAL_CODE varchar(12) DEFAULT NULL,
  CITY varchar(30) NOT NULL,
  STATE_PROVINCE varchar(25) DEFAULT NULL,
  COUNTRY_ID varchar(2) DEFAULT NULL,
  PRIMARY KEY (LOCATION_ID),
  KEY LOC_CITY_IX (CITY),
  KEY LOC_COUNTRY_IX (COUNTRY_ID),
  KEY LOC_STATE_PROVINCE_IX (STATE_PROVINCE)
);


DROP TABLE IF EXISTS jobs;
CREATE TABLE jobs (
  JOB_ID varchar(10) NOT NULL DEFAULT '',
  JOB_TITLE varchar(35) NOT NULL,
  MIN_SALARY decimal(6,0) DEFAULT NULL,
  MAX_SALARY decimal(6,0) DEFAULT NULL,
  PRIMARY KEY (JOB_ID)
) ;


DROP TABLE IF EXISTS job_history;
CREATE TABLE job_history (
  EMPLOYEE_ID decimal(6,0) NOT NULL,
  START_DATE date NOT NULL,
  END_DATE date NOT NULL,
  JOB_ID varchar(10) NOT NULL,
  DEPARTMENT_ID decimal(4,0) DEFAULT NULL,
  PRIMARY KEY (EMPLOYEE_ID,START_DATE),
  KEY JHIST_DEPARTMENT_IX (DEPARTMENT_ID),
  KEY JHIST_EMPLOYEE_IX (EMPLOYEE_ID),
  KEY JHIST_JOB_IX (JOB_ID)
);


DROP TABLE IF EXISTS departments;
CREATE TABLE departments (
  DEPARTMENT_ID decimal(4,0) NOT NULL DEFAULT '0',
  DEPARTMENT_NAME varchar(30) NOT NULL,
  MANAGER_ID decimal(6,0) DEFAULT NULL,
  LOCATION_ID decimal(4,0) DEFAULT NULL,
  PRIMARY KEY (DEPARTMENT_ID),
  KEY DEPT_MGR_FK (MANAGER_ID),
  KEY DEPT_LOCATION_IX (LOCATION_ID)
);

DROP TABLE IF EXISTS employees;
CREATE TABLE employees (
 EMPLOYEE_ID decimal(6,0) NOT NULL DEFAULT '0',
 FIRST_NAME varchar(20) DEFAULT NULL,
 LAST_NAME varchar(25) NOT NULL,
 EMAIL varchar(25) NOT NULL,
 PHONE_NUMBER varchar(20) DEFAULT NULL,
 HIRE_DATE date NOT NULL,
 JOB_ID varchar(10) NOT NULL,
 SALARY decimal(8,2) DEFAULT NULL,
 COMMISSION_PCT decimal(2,2) DEFAULT NULL,
 MANAGER_ID decimal(6,0) DEFAULT NULL,
 DEPARTMENT_ID decimal(4,0) DEFAULT NULL,
 PRIMARY KEY (EMPLOYEE_ID),
 KEY EMP_DEPARTMENT_IX (DEPARTMENT_ID),
 KEY EMP_JOB_IX (JOB_ID),
 KEY EMP_MANAGER_IX (MANAGER_ID),
 KEY EMP_NAME_IX (LAST_NAME,FIRST_NAME)
);



UPDATE employees 
SET email='not available',
commission_pct=0.10 
WHERE department_id=110;

update employees
set email ='not available'
where department_id=80 and commission_pct<20;

update employees
set email='not available'
where department_id = (
select department_id
from departments
where department_name='Accounting'
);

update employees
set salary = '8000'
where employee_id = 105 and salary < 5000;

update employees
set job_id = 'SH_CLERK'
where employee_id = 118 and department_id = 30 and not job_id like 'SH%';

update employees
set salary = 
case department_id
when 40 then salary * 1.25
when 90 then salary * 1.15
when 110 then salary * 1.1
else salary
end
where department_id in ( 40, 90, 110);

update jobs j, employees e
set j.min_salary = j.min_salary + 2000,
	j.max_salary = j.max_salary + 2000,
	e.salary = e.salary * 1.2,
	e.commission_pct = e.commission_pct * 1.1
where j.job_id = 'PU_CLERK' 
	and e.job_id = 'PU_CLERK';


UPDATE employees e
INNER JOIN jobs j ON e.job_id = j.job_id
SET j.min_salary = j.min_salary + 2000,
    j.max_salary = j.max_salary + 2000,
    e.salary = e.salary + (e.salary * 0.20),
    e.commission_pct = e.commission_pct + 0.10
WHERE e.job_id = 'PU_CLERK';



select * from employees;



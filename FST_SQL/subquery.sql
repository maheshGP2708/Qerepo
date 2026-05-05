-- Create the customers table
create table customers (
    customer_id int primary key, customer_name varchar(32),
    city varchar(20), grade int, salesman_id int);

-- Insert values into it
INSERT ALL
    INTO customers VALUES (3002, 'Nick Rimando', 'New York', 100, 5001)
    INTO customers VALUES (3007, 'Brad Davis', 'New York', 200, 5001)
    INTO customers VALUES (3005, 'Graham Zusi', 'California', 200, 5002)
    INTO customers VALUES (3008, 'Julian Green', 'London', 300, 5002)
    INTO customers VALUES (3004, 'Fabian Johnson', 'Paris', 300, 5006)
    INTO customers VALUES (3009, 'Geoff Cameron', 'Berlin', 100, 5003)
    INTO customers VALUES (3003, 'Jozy Altidor', 'Moscow', 200, 5007)
    INTO customers VALUES (3001, 'Brad Guzan', 'London', 300, 5005)
SELECT 1 FROM DUAL;

-- Write an SQL statement to know which salesman are working for which customer.
SELECT S.SALESMAN_NAME , C.customer_NAME
FROM SALESMAN S  INNER JOIN customers C ON S.SALESMAN_ID=C.SALESMAN_ID;

-- Write an SQL statement to make a list of customers in ascending order with a salesman that have a grade less than 300.
SELECT S.SALESMAN_NAME ,C.customer_NAME
FROM SALESMAN S INNER JOIN CUSTOMERS C ON S.SALESMAN_ID=S.SALESMAN_ID
WHERE S.GRADE <= 300 ;


-- Write an SQL statement to find the list of customers who appointed a salesman who gets a commission of more than 12%.
SELECT C.customer_NAME
FROM CUSTOMERS C INNER JOIN SALESMAN S ON C.SALESMAN_ID=S.SALESMAN_ID
WHERE S.COMMISION>12;

-- Write an SQL statement to find the following details of an order - order number, order date,
--  purchase amount of order, which customer gives the order and which salesman works for that 
-- customer and commission rate they get for the order.
SELECT o.order_no,o.order_date,o.purchase_amount,c.customer_name,s.salesman_name,s.COMMISION
from orders o INNER JOIN CUSTOMERS c on o.CUSTOMER_ID = c.CUSTOMER_ID INNER JOIN salesman s on s.salesman_id=c.SALESMAN_ID ;

-- Write a query to find all the orders issued against the salesman who may works for customer whose id is 3007.
select order_no
from ORDERS
where salesman_id=(select salesman_id 
from CUSTOMERS
where CUSTOMER_ID=3007);

-- Write a query to find all orders attributed to a salesman in New York.
select *
from ORDERS
where salesman_ID=(select salesman_id 
from salesman 
where salesman_city='NEW YORK');

-- Write a query to count the customers with grades above New York's average.

select count(CUSTOMER_ID)
from customers 
where grade > (select avg(grade) 
from CUSTOMERS
where city ='New York');

-- Write a query to extract the data from the orders table for those salesman who earned the maximum commission

select *
from ORDERS
where salesman_id =(select SALESMAN_ID
from salesman 
where commision= ( select max(commision )
from salesman));

-- DELETE the records from the table
DELETE FROM salesman WHERE salesman_city = 'PARIS';

-- Undo the transaction
ROLLBACK;
select * from salesman;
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
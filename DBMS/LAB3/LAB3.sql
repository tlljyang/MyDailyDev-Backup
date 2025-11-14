-- 1.
SELECT title
FROM film 
INNER JOIN film_actor ON film.film_id = film_actor.film_id
INNER JOIN actor ON film_actor.actor_id = actor.actor_id
WHERE first_name = "ZERO"
AND last_name = "CAGE"

-- 2.
SELECT DISTINCT title
FROM customer 
JOIN rental ON customer.customer_id=rental.customer_id 
JOIN inventory ON rental.inventory_id=inventory.inventory_id 
JOIN film ON inventory.film_id=film.film_id
WHERE first_name='George' 
AND last_name='Linton'

-- 3.
SELECT DISTINCT customer.first_name, customer.last_name
FROM customer
JOIN rental USING (customer_id)
JOIN inventory USING (inventory_id)
JOIN film USING (film_id)
JOIN film_category USING (film_id)
JOIN category USING (category_id)
WHERE category.name = 'Action';

-- 4.
SELECT *
FROM film
JOIN film_category ON film.film_id = film_category.film_id
JOIN category USING (category_id);

-- 5.
SELECT DISTINCT c1.first_name, c1.last_name, c2.first_name, c2.last_name, film.title
FROM rental r1
JOIN rental r2 ON r1.inventory_id = r2.inventory_id 
AND r1.customer_id < r2.customer_id
JOIN inventory ON r1.inventory_id = inventory.inventory_id
JOIN film ON inventory.film_id = film.film_id
JOIN customer c1 ON r1.customer_id = c1.customer_id
JOIN customer c2 ON r2.customer_id = c2.customer_id;

-- 6.
SELECT customer.first_name, customer.last_name, film.title
FROM customer
LEFT JOIN rental ON customer.customer_id = rental.customer_id
LEFT JOIN inventory ON rental.inventory_id = inventory.inventory_id
LEFT JOIN film ON inventory.film_id = film.film_id;

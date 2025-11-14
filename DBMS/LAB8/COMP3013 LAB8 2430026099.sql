-- 1.
SELECT DISTINCT title 
FROM film 
WHERE film_id IN (
    SELECT film_id 
    FROM film_actor 
    WHERE actor_id = (
        SELECT actor_id 
        FROM actor 
        WHERE first_name = 'ZERO' AND last_name = 'CAGE'
    )
);

-- 2.
SELECT DISTINCT title 
FROM film 
WHERE film_id IN (
    SELECT film_id 
    FROM inventory 
    WHERE inventory_id IN (
        SELECT inventory_id 
        FROM rental 
        WHERE customer_id = (
            SELECT customer_id 
            FROM customer 
            WHERE first_name = 'GEORGE' AND last_name = 'LINTON'
        )
    )
);

-- 3.
SELECT DISTINCT first_name, last_name 
FROM customer 
WHERE customer_id IN (
    SELECT customer_id 
    FROM rental 
    WHERE inventory_id IN (
        SELECT inventory_id 
        FROM inventory 
        WHERE film_id IN (
            SELECT film_id 
            FROM film_category 
            WHERE category_id = (
                SELECT category_id 
                FROM category 
                WHERE name = 'Action'
            )
        )
    )
);

-- 4.
SELECT DISTINCT film_id 
FROM film 
WHERE rental_rate = (
    SELECT MIN(rental_rate) 
    FROM film
);

-- 5.
SELECT DISTINCT actor_id, first_name, last_name 
FROM actor 
WHERE actor_id IN (
    SELECT DISTINCT actor_id 
    FROM film_actor 
    WHERE film_id IN (
        SELECT film_id 
        FROM film_actor 
        WHERE actor_id IN (
            SELECT actor_id 
            FROM actor 
            WHERE last_name = 'BOLGER'
        )
    )
) AND actor_id NOT IN (
    SELECT actor_id 
    FROM actor 
    WHERE last_name = 'BOLGER'
);

-- 6.
SELECT COUNT(*) 
FROM (
    SELECT c.customer_id 
    FROM customer c 
    LEFT JOIN rental r ON c.customer_id = r.customer_id 
    GROUP BY c.customer_id 
    HAVING COUNT(r.rental_id) = 0
) AS customers;
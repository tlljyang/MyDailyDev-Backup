-- 1.
SELECT DISTINCT c1.customer_id,
    c1.first_name,
    c1.last_name
FROM customer c1
WHERE NOT EXISTS (
        SELECT s.store_id
        FROM store s
        WHERE s.store_id NOT IN (
                SELECT DISTINCT i.store_id
                FROM rental r
                    JOIN inventory i ON r.inventory_id = i.inventory_id
                WHERE r.customer_id = c1.customer_id
            )
    );
-- 2.
SELECT DISTINCT c1.customer_id,
    c1.first_name,
    c1.last_name
FROM customer c1
WHERE NOT EXISTS (
        SELECT cat.category_id
        FROM category cat
        WHERE cat.category_id NOT IN (
                SELECT DISTINCT fc.category_id
                FROM rental r
                    JOIN inventory i ON r.inventory_id = i.inventory_id
                    JOIN film_category fc ON i.film_id = fc.film_id
                WHERE r.customer_id = c1.customer_id
            )
    );
-- 3.
SELECT DISTINCT c1.customer_id,
    c1.first_name,
    c1.last_name
FROM customer c1
WHERE NOT EXISTS (
        SELECT DISTINCT f.rating
        FROM film f
        WHERE f.rating NOT IN (
                SELECT DISTINCT f2.rating
                FROM rental r
                    JOIN inventory i ON r.inventory_id = i.inventory_id
                    JOIN film f2 ON i.film_id = f2.film_id
                WHERE r.customer_id = c1.customer_id
            )
    );
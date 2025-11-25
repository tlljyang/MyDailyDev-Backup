-- 1.
SELECT DISTINCT title,first_name
FROM actor
JOIN film_actor USING(actor_id)
JOIN film USING(film_id)
WHERE first_name = 'BOB'
OR first_name = 'ZERO';
-- 2.
SELECT f.film_id,
    l.name AS `language`
FROM film f
    JOIN `language` l USING(language_id)
WHERE l.name = 'English'
    AND f.film_id IN (
        SELECT film_id
        FROM film_actor
            JOIN actor USING(actor_id)
        WHERE first_name = 'TIM'
            AND last_name = 'HACKMAN'
    );
-- 3.
SELECT fa.film_id,
    f.title,
    l.name as language
FROM film_actor fa
    JOIN actor a USING(actor_id)
    JOIN film f USING(film_id)
    JOIN language l ON f.language_id = l.language_id
WHERE a.first_name = 'TIM'
    AND a.last_name = 'HACKMAN';
-- 4.
SELECT c.customer_id
FROM customer c
    JOIN address a USING(address_id)
    JOIN city ct USING(city_id)
    JOIN country co ON ct.country_id = co.country_id
WHERE co.country = 'Australia'
    AND c.customer_id NOT IN (
        SELECT DISTINCT customer_id
        FROM rental
    );

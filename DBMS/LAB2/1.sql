--1.
SELECT DISTINCT film.title
FROM film,
    actor,
    film_actor
WHERE actor.first_name = "ZERO"
    AND actor.last_name = "CAGE"
    AND actor.actor_id = film_actor.actor_id
    AND film_actor.film_id = film.film_id -- 2.
SELECT DISTINCT film.title
FROM film,
    rental,
    customer,
    inventory
WHERE customer.first_name = "GEORGE"
    AND customer.last_name = "LINTON"
    AND rental.customer_id = customer.customer_id
    AND inventory.inventory_id = rental.inventory_id
    AND inventory.film_id = film.film_id -- 3.
SELECT DISTINCT customer.first_name,
    customer.last_name
FROM customer,
    rental,
    inventory,
    film,
    film_category,
    category
WHERE customer.customer_id = rental.customer_id
    AND rental.inventory_id = inventory.inventory_id
    AND inventory.film_id = film.film_id
    AND film.film_id = film_category.film_id
    AND film_category.category_id = category.category_id
    AND category.name = 'Action';
-- 4.
SELECT DISTINCT customer.first_name,
    customer.last_name
FROM customer,
    address,
    city,
    country,
    rental,
    inventory,
    film,
    language
WHERE customer.address_id = address.address_id
    AND address.city_id = city.city_id
    AND city.country_id = country.country_id
    AND country.country = 'China'
    AND customer.customer_id = rental.customer_id
    AND rental.inventory_id = inventory.inventory_id
    AND inventory.film_id = film.film_id
    AND film.language_id = language.language_id
    AND language.name = 'English';
-- 5.
SELECT DISTINCT c1.first_name,
    c1.last_name
FROM customer c1,
    rental r1,
    inventory i1,
    inventory i2,
    rental r2,
    customer c2
WHERE c1.customer_id = r1.customer_id
    AND r1.inventory_id = i1.inventory_id
    AND i1.film_id = i2.film_id
    AND i2.inventory_id = r2.inventory_id
    AND r2.customer_id = c2.customer_id
    AND c1.customer_id <> c2.customer_id;
-- 6.
SELECT DISTINCT co_actor.first_name,
    co_actor.last_name
FROM actor AS main_actor
    LEFT JOIN film_actor AS main_fa ON main_actor.actor_id = main_fa.actor_id
    LEFT JOIN film AS f ON main_fa.film_id = f.film_id
    LEFT JOIN film_actor AS co_fa ON f.film_id = co_fa.film_id
    LEFT JOIN actor AS co_actor ON co_fa.actor_id = co_actor.actor_id
WHERE main_actor.last_name = 'BOLGER'
    AND CASE
        WHEN co_actor.actor_id = main_actor.actor_id THEN 0
        ELSE 1
    END = 1
ORDER BY co_actor.last_name,
    co_actor.first_name;
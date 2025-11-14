--1.
SELECT AVG(rental_duration) FROM film;
--2.
SELECT COUNT(DISTINCT film.film_id) 
FROM customer
JOIN rental USING(customer_id) 
JOIN inventory USING(inventory_id) 
JOIN film USING(film_id) 
WHERE customer.first_name = 'NORMAN' AND customer.last_name = 'CURRIER';
--3.
SELECT customer.customer_id, customer.first_name, customer.last_name, COUNT(DISTINCT film.film_id) as films_rented
FROM customer
JOIN rental USING(customer_id) 
JOIN inventory USING(inventory_id) 
JOIN film USING(film_id) 
GROUP BY customer.customer_id, customer.first_name, customer.last_name;
--4.
SELECT country.country, COUNT(DISTINCT film.film_id)
FROM country
JOIN city USING(country_id)
JOIN address USING(city_id)
JOIN customer USING(address_id)
JOIN rental USING(customer_id)
JOIN inventory USING(inventory_id)
JOIN film USING(film_id)
GROUP BY country.country_id, country.country;
--5.
SELECT country.country, COUNT(DISTINCT film.film_id)
FROM country
JOIN city USING(country_id)
JOIN address USING(city_id)
JOIN customer USING(address_id)
JOIN rental USING(customer_id)
JOIN inventory USING(inventory_id)
JOIN film USING(film_id)
JOIN film_category USING(film_id)
JOIN category USING(category_id)
WHERE category.name = 'Horror'
GROUP BY country.country_id, country.country;
--6.
SELECT DISTINCT country.country
FROM country
JOIN city USING(country_id)
JOIN address USING(city_id)
JOIN customer USING(address_id)
JOIN rental USING(customer_id)
JOIN inventory USING(inventory_id)
JOIN film USING(film_id)
JOIN film_category USING(film_id)
JOIN category USING(category_id)
WHERE category.name = 'Horror'
GROUP BY country.country_id, country.country, customer.customer_id
HAVING COUNT(DISTINCT film.film_id) > 4;
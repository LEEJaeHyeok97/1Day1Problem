-- 코드를 입력하세요
# SELECT o.product_id, p.product_name, (sum(o.amount) * p.price) as TOTAL_SALES FROM FOOD_PRODUCT p, FOOD_ORDER o
# WHERE p.product_id = o.product_id
# AND year(o.produce_date) = '2022' AND month(o.produce_date) = '5'
# GROUP BY o.product_id
# ORDER BY TOTAL_SALES DESC, o.product_id ASC


-- 2022/5인 식품별 총 매출
SELECT f.product_id, f.product_name, s.total_sales
FROM food_product f
JOIN (SELECT o.product_id, SUM(o.amount) * p.price AS TOTAL_SALES
FROM food_order o
JOIN food_product p
ON o.product_id = p.product_id
WHERE YEAR(o.produce_date) = 2022 AND MONTH(o.produce_date) = 5
GROUP BY o.product_id) AS s
ON f.product_id = s.product_id
ORDER BY s.total_sales DESC, f.product_id ASC









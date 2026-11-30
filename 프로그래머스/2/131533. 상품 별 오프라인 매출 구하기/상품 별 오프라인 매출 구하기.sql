-- 코드를 입력하세요
# SELECT PRODUCT_CODE, SUM(A.PRICE * B.SALES_AMOUNT) AS SALES
# FROM PRODUCT AS A
# JOIN OFFLINE_SALE AS B ON A.PRODUCT_ID = B.PRODUCT_ID
# GROUP BY PRODUCT_CODE
# ORDER BY SALES DESC, PRODUCT_CODE ASC

-- 상품코드 별 매출액(판매가 * 판매량) 합계
SELECT p.product_code , SUM(o.sales_amount) * p.price AS SALES
FROM offline_sale o
LEFT JOIN product p ON o.product_id = p.product_id
GROUP BY o.product_id
ORDER BY SALES DESC, p.product_code ASC











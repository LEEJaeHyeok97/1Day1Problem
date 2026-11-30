-- 코드를 입력하세요
# SELECT DISTINCT c.CAR_ID
# FROM CAR_RENTAL_COMPANY_CAR c, CAR_RENTAL_COMPANY_RENTAL_HISTORY h
# WHERE c.CAR_ID = h.CAR_ID
# AND c.CAR_TYPE = '세단'
# AND (MONTH(h.START_DATE) = 10)
# ORDER BY c.CAR_ID DESC


-- 세단 중 10월에 대여를 시작한 기록 car_id 리스트 출력
SELECT DISTINCT c.car_id
FROM car_rental_company_car c
LEFT JOIN car_rental_company_rental_history h
ON c.car_id = h.car_id
WHERE MONTH(h.start_date) = 10
AND c.car_type = '세단'
ORDER BY c.car_id DESC








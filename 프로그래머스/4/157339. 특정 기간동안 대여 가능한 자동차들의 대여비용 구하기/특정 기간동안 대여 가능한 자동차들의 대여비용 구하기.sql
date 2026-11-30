-- 코드를 입력하세요
# SELECT c.CAR_ID, c.CAR_TYPE,
# FLOOR((c.DAILY_FEE * ((100-dp.DISCOUNT_RATE) * 0.01)) * 30) AS FEE
# FROM CAR_RENTAL_COMPANY_CAR c,
# (
# SELECT CAR_TYPE, DISCOUNT_RATE
# FROM CAR_RENTAL_COMPANY_DISCOUNT_PLAN
# WHERE DURATION_TYPE = '30일 이상'
# ) dp
# WHERE (c.CAR_TYPE = '세단' OR c.CAR_TYPE = 'SUV') 
# AND c.CAR_TYPE = dp.CAR_TYPE
# AND c.CAR_ID
# NOT IN 
# (
# SELECT CAR_ID
# FROM CAR_RENTAL_COMPANY_RENTAL_HISTORY 
# WHERE END_DATE >= '2022-11-1' 
# AND START_DATE <= '2022-11-30'
# )
# HAVING FEE >= 500000 AND FEE < 2000000
# ORDER BY FEE DESC, c.CAR_TYPE ASC, c.CAR_ID DESC

-- car_rental_company_car 대여 중인 자동차들의 정보
-- car_rental_company_rental_history 자동차 대여 기록 정보
-- car_rental_company_discount_plan 자동차 종류 별 대여 기간 종류 별 할인 정책 정보

-- 자동차 종류가 '세단' 또는 'SUV'인 차 중 2022년 11월 1일부터 2022년 11월 30일까지 대여 가능
-- 하고 30일간의 대여 금액이 50만원 이상 200만원 미만인 차에 대해 자동차id, 종류, 대여금액 출력

SELECT c.car_id, c.car_type, (c.daily_fee * (1 - 0.01*p.discount_rate)) * 30 AS FEE
FROM car_rental_company_car c
LEFT JOIN car_rental_company_discount_plan p
ON c.car_type = p.car_type
AND p.duration_type = '30일 이상'
WHERE c.car_id
NOT IN (
SELECT h.car_id
FROM car_rental_company_rental_history h
WHERE h.start_date <= '2022-11-30' AND h.end_date >= '2022-11-01'
)
AND (c.car_type = 'SUV' OR c.car_type = '세단')
AND ((c.daily_fee * (1 - 0.01*p.discount_rate))*30 >= 500000 AND (c.daily_fee * (1 - 0.01*p.discount_rate))*30 <= 2000000)
ORDER BY (c.daily_fee * (1 - 0.01*p.discount_rate))*30 DESC, c.car_type ASC, c.car_id DESC










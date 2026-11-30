-- 코드를 입력하세요
# SELECT A.NAME, A.DATETIME
# FROM ANIMAL_INS AS A
# LEFT OUTER JOIN ANIMAL_OUTS AS B ON A.ANIMAL_ID = B.ANIMAL_ID
# WHERE B.DATETIME IS NULL
# ORDER BY A.DATETIME ASC
# LIMIT 3


-- 아직 입양을 못 간 동물 중, 가장 오래 보호소에 있었던 동물 3마리의 이름과 보호 시작일
SELECT i.name, i.DATETIME
FROM animal_ins i
LEFT JOIN animal_outs o
ON i.animal_id = o.animal_id
WHERE o.animal_id IS NULL
ORDER BY i.DATETIME ASC
LIMIT 3










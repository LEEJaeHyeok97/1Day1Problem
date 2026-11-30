# -- 코드를 입력하세요
# SELECT p.MEMBER_NAME, r.REVIEW_TEXT, DATE_FORMAT(r.REVIEW_DATE, '%Y-%m-%d') AS REVIEW_DATE
# FROM MEMBER_PROFILE p, REST_REVIEW r
# WHERE p.MEMBER_ID = r.MEMBER_ID
# AND p.MEMBER_ID = (
# SELECT MEMBER_ID
# FROM REST_REVIEW
# GROUP BY MEMBER_ID
# ORDER BY COUNT(*) DESC 
# )
# ORDER BY REVIEW_DATE ASC, REVIEW_TEXT ASC

-- 리뷰를 가장 많이 작성한 회원의 리뷰들을 조회

-- 가장 많이 리뷰를 작성한 사람 id 뽑기
SELECT m.member_name, r.review_text, r.review_date
FROM rest_review r
LEFT JOIN member_profile m
ON m.member_id = r.member_id
WHERE (SELECT member_id
FROM rest_review
GROUP BY member_id
ORDER BY COUNT(member_id) DESC
LIMIT 1) = r.member_id
ORDER BY r.review_date ASC, r.review_text ASC


# SELECT COUNT(member_id), member_id
# FROM rest_review
# GROUP BY member_id
# ORDER BY COUNT(member_id) DESC
# LIMIT 1








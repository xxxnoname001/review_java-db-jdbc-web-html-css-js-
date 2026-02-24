아래의 내용을 확인하고 올바른 답을 작성하고, 화면 캡처와 스크립트파일을 본인이름.zip 압축파일로 첨부하세요

화면 캡처파일과 스크립트 파일(본인이름.sql)을 본인이름.zip 파일로 첨부하세요.

 

- 계정명 : TESTDB / 비밀번호 : 1234
- 디비버 프로젝트 명 : 본인이름_test
- CMD 캡처 파일명 : 본인이름_CMD계정.jpg
- 디비버 캡처 파일명 : 본인이름_디비버계정.jpg

 

 

1번. 다음 물음에 간단히 서술하시오.
(1) PRIMARY KEY의 특징을 2가지 이상 작성하시오.
 	중복없고, null값없고
(2) SELECT문의 실행 순서를 순서대로 작성하시오.
	FROM, WHERE, GROUP BY, HAVING, SELECT, ORDER BY 
(3) 다음 중 이행적 함수 종속의 예를 1개 작성하시오. (형식: A → B → C)
	나는 사람이다
	사람은 죽는다
	나도 죽는다
	OR

(4) 컬럼에 저장될 수 있는 값의 범위, 형식, 타입을 제한해서 허용된 값만 입력되도록 하는 무결성은 (          )무결성이다.

(5) 테이블이 정규화되지 않았을 때 발생하는 데이터 오류 현상을 (        )이라고 하고 종류로는 (         1차,2차,3차,3.5차,4차,5차,6차        )가 있다. (※모든 종류를 다 써야 함)

(6) 아래 sql문의 실행순서대로 해석을 쓰시오.
	학생테이블에서 전공별로 평균이 80점이상인 학생들의 전공과 점수평균을 보여라 단, 내림차순으로

SELECT MAJOR, AVG(SCORE)
FROM TBL_STUDENT
GROUP BY MAJOR
HAVING AVG(SCORE) >= 80
ORDER BY AVG(SCORE) DESC;
 

-----------------------------------------------------------------------------------------------------------------------------------------------------------------


2번. 다음 요구사항을 분석하여 모델링 후 테이블 생성까지 수행하시오.
[요구사항] 

한 병원에서 환자와 진료 정보를 관리하려고 한다.

환자 정보	
환자번호

이름

주민번호
전화번호
주소
의사 정보	
의사번호
이름
진료과
진료 정보	
진료번호
진료일
진단내용
 

조건

한 명의 환자는 여러 번 진료를 받을 수 있다.
한 명의 의사는 여러 환자를 진료할 수 있다.
환자와 의사는 진료를 통해 연결된다.
 
[문제]
(1) 요구사항 분석
필요한 엔티티, 속성, 관계를 서술하시오.

필요한 엔티티
-의사, 환자, 진료정보
속성
-의사는 의사번호, 의사정보(이름, 진료과, 진료환자, 진단내용)
-환자는 환자번호, 환자정보(이름 , 주민번호, 전화번호, 주소, 진료과받을 과)
-진료정보는  진료번호, 진료정보 (진료과,	진료일, 진단내용, 진료환자(환자번호), 진료한 의사(의사번호))


의사1 : 진료정보N
환자1 : 진료정보N

(2) 개념적 설계
 

 

(3) 논리적설계
정규화가 되야함... 음... 원소별로 나누고, 



 

(4) 물리적 설계

 

 

(5) 구현

CREATE TABLE docter(
docter_number NUMBER,
CONSTRAINT PK_docter_number PRIMARY KEY(docter_number));
 
CREATE TABLE person(
person_number NUMBER,
CONSTRAINT PK_person_number PRIMARY KEY(person_number));

CREATE TABLE list(
 list_number NUMBER,
 docter_number NUMBER,
 person_number NUMBER,
CONSTRAINT PK_list_number PRIMARY KEY(list_number),
CONSTRAINT FK_docter_list FOREIGN KEY(docter_number) REFERENCES docter(docter_number),
CONSTRAINT FK_person_list FOREIGN KEY(person_number) REFERENCES person(person_number));



(6) 구현한 모든 테이블에 각 행을 2개씩 추가 후 각 테이블 전체 조회

 

 
-----------------------------------------------------------------------------------------------------------------------------------------------------------------
 

3번. 다음 테이블이 있을 때 아래 조건에 맞는 sql문을 작성하시오.
[TBL_STU]

컬럼명	타입	설명
STU_ID	숫자	학번(PK)
STU_NAME	문자(50)	이름
STU_AGE	숫자	나이
STU_MAJOR	문자(50)	학과
STU_SCORE	숫자	점수
[학생 데이터]

(1, '김철수', 20, '컴퓨터', 85)
(2, '이영희', 22, '인공지능', 90)
(3, '박민수', 21, '컴퓨터', 70)
(4, '최지은', 23, '정보보안', 95)
(5, '홍길동', 20, '컴퓨터', 88)
(6, '김유리', 22, '인공지능', 60)
(7, '장민호', 24, '정보보안', 75)
(8, '신짱구', 21, '컴퓨터', 92)



CREATE TABLE TBL_STU(
STU_ID NUMBER ,
STU_NAME VARCHAR2(50) NOT NULL,
STU_AGE	number,
STU_MAJOR varchar2(50),
STU_SCORE NUMBER ,
CONSTRAINT PK_STU_ID PRIMARY KEY(STU_ID));

INSERT INTO TBL_STU
--VALUES (1, '김철수', 20, '컴퓨터', 85);
--VALUES(2, '이영희', 22, '인공지능', 90);
--VALUES(3, '박민수', 21, '컴퓨터', 70);
--VALUES(4, '최지은', 23, '정보보안', 95);
--VALUES(5, '홍길동', 20, '컴퓨터', 88);
--VALUES(6, '김유리', 22, '인공지능', 60);
--VALUES(7, '장민호', 24, '정보보안', 75);
VALUES(8, '신짱구', 21, '컴퓨터', 92);

SELECT*FROM TBL_STU;

[문제]
(1) 모든 학생 정보 조회
(2) 나이가 22세 이상인 학생 조회
(3) 컴퓨터학과 학생을 점수 내림차순으로 조회
(4) 학과별 학생 수 조회 (GROUP BY)
(5) 학과별 평균 점수 조회
(6) 평균 점수가 80점 이상인 학과 조회 (HAVING 사용)
(7) 학과별 최고 점수 조회
--테이블 삭제
DROP TABLE TBL_MEMBER;
DROP TABLE tbl_movie;
DROP TABLE TBL_RESERVATION;
--시퀀스 삭제
DROP SEQUENCE seq_member;
DROP SEQUENCE SEQ_RESERVATION;
DROP SEQUENCE seq_movie;


--멤버테이블
CREATE TABLE TBL_MEMBER(
   MEM_NUM NUMBER,
   MEM_ID VARCHAR2(100) NOT NULL,
   MEM_PW VARCHAR2(100) NOT NULL,
   MEM_NAME VARCHAR2(100) NOT NULL,
   MEM_PHONENO VARCHAR2(100),
   MEM_EMAIL VARCHAR2(100) NOT NULL,
   CONSTRAINT PK_MEM_NUM PRIMARY KEY(MEM_NUM),
   CONSTRAINT UK_MEM_EMAIL UNIQUE (MEM_EMAIL)
);
--영화테이블
CREATE TABLE tbl_movie(
   mv_num NUMBER,
   mv_title varchar2(100) NOT NULL,
   mv_genre varchar2(100) NOT NULL,
   mv_price NUMBER NOT NULL,
   mv_location varchar2(100) NOT NULL,
   CONSTRAINT pk_movie_num PRIMARY key(mv_num),
   CONSTRAINT uk_movie_title unique(mv_title)
);

--예약테이블
--CREATE TABLE TBL_RESERVATION(
--   REV_NUM NUMBER PRIMARY KEY,
--   MV_NUM NUMBER NOT NULL,
--   MEM_NUM NUMBER NOT NULL,
--   REV_REG_DATE DATE NOT NULL,
--   REV_SHOW_DATE DATE NOT NULL,
--   CONSTRAINT FK_MV_NUM FOREIGN KEY(MV_NUM) REFERENCES TBL_MOVIE (MV_NUM),
--   CONSTRAINT FK_MEM_NUM FOREIGN KEY(MEM_NUM) REFERENCES TBL_MEMBER(MEM_NUM)
--);

--↑위에꺼 빠진게 있었음 삭제하고
--↓밑에꺼 수정한 테이블 이거로 다시 생성
CREATE TABLE TBL_RESERVATION(
   REV_NUM NUMBER PRIMARY KEY,
   MV_NUM NUMBER NOT NULL,
   MEM_NUM NUMBER NOT NULL,
   REV_REG_DATE DATE NOT NULL,
   REV_SHOW_DATE DATE NOT NULL,
   CONSTRAINT FK_MV_NUM FOREIGN KEY(MV_NUM) REFERENCES TBL_MOVIE (MV_NUM) ON DELETE cascade,
   CONSTRAINT FK_MEM_NUM FOREIGN KEY(MEM_NUM) REFERENCES TBL_MEMBER(MEM_NUM) ON DELETE cascade
);


CREATE SEQUENCE SEQ_RESERVATION NOCACHE NOCYCLE;
CREATE SEQUENCE seq_member NOCACHE NOCYCLE;
CREATE SEQUENCE seq_movie nocache nocycle;

INSERT INTO tbl_member VALUES (seq_member.nextval,'a1','1111','창표','010-1234-4567','ckdvy@naver.com');
INSERT INTO tbl_member VALUES (seq_member.nextval,'b2','2222','성민','010-2222-3333','tjdals@naver.com');
INSERT INTO tbl_member VALUES (seq_member.nextval,'c3','3333','해준','010-5555-4444','gowns@gmail.com');
INSERT INTO tbl_member VALUES (seq_member.nextval,'d4','4444','태우','010-1234-1111','xodn@naver.com');
INSERT INTO tbl_member VALUES (seq_member.nextval,'e5','5555','준승','010-1324-4234','wnstmd@gmail.com');
INSERT INTO tbl_member VALUES (seq_member.nextval,'f6','6666','창훈','010-3034-0567','ckdgns@naver.com');
INSERT INTO tbl_member VALUES (seq_member.nextval,'g7','7777','짱구','010-1564-0587','wkdrn@naver.com');

INSERT INTO tbl_movie VALUES (SEQ_movie.NEXTVAL, '진격의거인', '애니메이션', 30000, 'a관');
INSERT INTO tbl_movie VALUES (SEQ_movie.NEXTVAL, '매트리스', 'sf', 15000, 'c관');
INSERT INTO tbl_movie VALUES (SEQ_movie.NEXTVAL, '체인소맨', '애니메이션', 15000, 'b관');
INSERT INTO tbl_movie VALUES (SEQ_movie.NEXTVAL, '굿 윌 헌팅', '드라마', 20000, 'c관');
INSERT INTO tbl_movie VALUES (SEQ_movie.NEXTVAL, '비포선라이즈', '로맨스', 20000, 'e관');
INSERT INTO tbl_movie VALUES (SEQ_movie.NEXTVAL, '극한직업', '코미디',10000, 'a관');
INSERT INTO tbl_movie VALUES (SEQ_movie.NEXTVAL, '트루먼쇼', 'sf', 25000, 'e관');

INSERT INTO tbl_reservation (rev_num, mv_num, mem_num, rev_reg_date, rev_show_date)
values(SEQ_RESERVATION.nextval, 1,1,to_date('2026-01-10', 'YYYY-MM-DD'), to_date('2026-02-10', 'YYYY-MM-DD'));
INSERT INTO tbl_reservation (rev_num, mv_num, mem_num, rev_reg_date, rev_show_date)
values(SEQ_RESERVATION.nextval, 6,2,to_date('2026-01-12', 'YYYY-MM-DD'), to_date('2026-02-01', 'YYYY-MM-DD'));
INSERT INTO tbl_reservation (rev_num, mv_num, mem_num, rev_reg_date, rev_show_date)
values(SEQ_RESERVATION.nextval, 7,3,to_date('2026-01-15', 'YYYY-MM-DD'), to_date('2026-02-15', 'YYYY-MM-DD'));
INSERT INTO tbl_reservation (rev_num, mv_num, mem_num, rev_reg_date, rev_show_date)
values(SEQ_RESERVATION.nextval, 3,7,to_date('2026-01-28', 'YYYY-MM-DD'), to_date('2026-02-04', 'YYYY-MM-DD'));
INSERT INTO tbl_reservation (rev_num, mv_num, mem_num, rev_reg_date, rev_show_date)
values(SEQ_RESERVATION.nextval, 2,4,to_date('2026-01-30', 'YYYY-MM-DD'), to_date('2026-02-08', 'YYYY-MM-DD'));
INSERT INTO tbl_reservation (rev_num, mv_num, mem_num, rev_reg_date, rev_show_date)
values(SEQ_RESERVATION.nextval, 4,3,to_date('2026-02-03', 'YYYY-MM-DD'), to_date('2026-02-10', 'YYYY-MM-DD'));
INSERT INTO tbl_reservation (rev_num, mv_num, mem_num, rev_reg_date, rev_show_date)
values(SEQ_RESERVATION.nextval, 5,6,to_date('2026-02-03', 'YYYY-MM-DD'), to_date('2026-02-11', 'YYYY-MM-DD'));

SELECT * FROM tbl_member;
SELECT * FROM tbl_movie;
SELECT * FROM TBL_RESERVATION;



SELECT mv_genre, mv_title FROM tbl_movie;

INSERT INTO tbl_movie
values(SEQ_movie.NEXTVAL, '', '', , '');

SELECT mv_title, mv_genre
FROM tbl_movie;
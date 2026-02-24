package objectTask;
//힌트 super.toString() + <<<<<<<<요것 사용하기!

import java.util.Objects;

public class Student extends Users {
   // private필드 : 학교명, 학년, java점수, dbms점수
   private String schoolName;
   private int grade;
   private int javaScore;
   private int dbmsScore;

   // 기본생성자
   public Student() {
   }

   // setter, getter
   public String getSchoolName() {
      return schoolName;
   }

   public void setSchoolName(String schoolName) {
      this.schoolName = schoolName;
   }

   public int getGrade() {
      return grade;
   }

   public void setGrade(int grade) {
      this.grade = grade;
   }

   public int getJavaScore() {
      return javaScore;
   }

   public void setJavaScore(int javaScore) {
      this.javaScore = javaScore;
   }

   public int getDbmsScore() {
      return dbmsScore;
   }

   public void setDbmsScore(int dbmsScore) {
      this.dbmsScore = dbmsScore;
   }
   // toString 오버라이딩

   @Override
   public String toString() {
      return "Student [ " + super.toString() + "schoolName=" + schoolName + ", grade=" + grade + ", javaScore="
            + javaScore + ", dbmsScore=" + dbmsScore + "]";
   }

   // equals 오버라이딩 : 이름 + 학년 + 번호이 같으면 같은 객체
   @Override
   public boolean equals(Object obj) {
      // TODO Auto-generated method stub
//      return super.equals(obj);
      if (this == obj) {
         return true;
      }

      if (obj == null || getClass() != obj.getClass()) {
         return false;
      }

      Student stu = (Student) obj;
      return getNumber() == stu.getNumber() && Objects.equals(getName(), stu.getName()) && grade == stu.grade;
   }

}

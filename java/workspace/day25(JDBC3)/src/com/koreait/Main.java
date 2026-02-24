package com.koreait;

import com.koreait.controller.AttendanceController;

/*
 * Main 역할
 * - 프로그램 실행 시작점
 * - Controller 실행만 담당
 * 
 * */
public class Main {
   public static void main(String[] args) {
      
      new AttendanceController().run();
   }
}

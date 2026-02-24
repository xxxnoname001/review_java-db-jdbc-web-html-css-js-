package threadBasic;

//3번 : Runnable 인터페이스 구현
public class MyThread2 implements Runnable {
   // Runnable 인터페이스는 추상 메소드 1개 (함수형 인터페이스)
   // run 재정의할 때 쓰레드가 할 일을 정의
   // 실제 실행은 Thread 객체가 담당

   @Override
   public void run() {
      // 현재 실행중인 쓰레드 객체를 가져옴
      // start()를 호출한 Thread 객체가 여기서 실행된다
      String name = Thread.currentThread().getName();

      for (int i = 0; i < 10; i++) {
         // 현재 쓰레드 이름
         System.out.println(name);
         try {
            // 0.5초동안 쓰레드 일시정지(TIMED_WAITING 상태)
            Thread.sleep(500);
         } catch (InterruptedException e) {
            // sleep 중 인터럽트 발생시 예외처리
            // InterruptedException은 체크 예외이므로 반드시 처리해야한다
            e.printStackTrace();
         }
      }
      // 반복이 끝나면 종료 메시지 출력
      System.out.println(name + "쓰레드 종료");
   }

}

package threadBasic;

//2번 : Thread 상속받은 MyThread 객체 생성할 클래스
public class MyThreadTest {
   public static void main(String[] args) {
      // 객체 2개 생성 t1 #, t2 *
      MyThread t1 = new MyThread("#");
      MyThread t2 = new MyThread("*");

      // run() 그냥 메소드 호출, 메인쓰레드가 실행
//      t1.run();
//      t2.run();

      // start() 새로운 쓰레드 생성, 독립쓰레드 실행
      // 반드시 start() 호출해야 멀티 쓰레드
      t1.start();
      t2.start();

      for (int i = 0; i < 10; i++) {
         System.out.println(Thread.currentThread().getName());
         try {
            Thread.sleep(500);
         } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
         }
      }

   }
}

public class Operators{
     public static void task1(){
       int a = 8;
       int b = 6;
       System.out.println(a+b);
       System.out.println(a * b);
       System.out.println( a / b);
       System.out.println( a - b);
       System.out.println( a % b);
     }
      public static void task2(){
        double c = 6.4;
        double d = 0.03;
        System.out.println(c + d);
        System.out.println( c * d);
        System.out.println( c / d);
        System.out.println( c - d);
        System.out.println( c % d);
      }
     public static void task3(){
        int x = 2 * (( 5 + 3) * 4 - 8);
        int y = 2 * 5 + 3 * 4 - 8;

        System.out.println(x);
        System.out.println(y);
     }
    public static void task4(){
      int e = 10;
      int f = -88;
      boolean n1 = true;
      System.out.println(-e);
      System.out.println(-f);
      System.out.println(+e);
      System.out.println(-e + 92);
      System.out.println(!n1);
      System.out.println(!(n1));
      System.out.println(e++);
      System.out.println(--f);

      int x = 3;
      int y = ++x * 5 / x-- + --x;
      System.out.println("x is" + x);
      System.out.println( "y is" +y);
    }
   public static void task5(){
     int x = (int) 1.0;
     System.out.println(x);
     short y = (short) 1921222;
     System.out.println(y);
     
     System.out.println(2147483647 + 1);
     long z = (x = 3);
     boolean a = false;
     boolean b = ( a = true);
     
     System.out.println(z);
     System.out.println(a);
     System.out.println(b);
   }
  public static void task6(){
    int x = 10;
    int y = 20;
    System.out.println( x < y);
    System.out.println(x <= y );
    System.out.println(x > y);
    System.out.println(x >= y);
  }
  public static void task7(){
    float a = 2.1f;
    byte x = 5; 
    byte y = 10;
    byte z = (byte) (x + y);
    System.out.println(a);
    System.out.println(z);
    shor b = 10;
    short c = 3;
    short d = (short) (b * c);
    long e = 10;
    int f = 5;
    f = (int) (f * e);
    System.out.println(d);
    System.out.println(f);
  }
  public static void task8(){
    int a = 10;
    int b = 5;

    int c = a;
    a = b;
    b = c;
    System.out.println(a);
    System.out.println(b);
  }
  public static void task9(){
    int a = 10;
    int b = 5;
    a = a + b;
    b = a -b;
    a = a - b;

    System.out.println(a);
    system.out.println(b);
  }
  public static void task10(){
    int n = 100;
    int sum = n * (n + 1) / 2;

    System.out.println(sum);
  }
  public static void task11(){
    int a = 8;
    int b = 3;
    System.out.println(a & b);
    System.out.println(a ^ b);
    System.out.println(a | b);
    System.out.println(true || (a < 4));
    System.out.println((b >= 6) || (++a <= 7));
    System.out.println((a < b) ? a : b);
    System.out.println(b ^ b);
  }
  public static void task12(){
    System.out.println(10 << 2);
    System.out.println(-10 << 3);
    System.out.println(20 >> 2);
    System.out.println(15 >> 3);
  }
    public static void task13(){
      int a = 5;
      System.out.println(a << 3);
      System.out.println(a << 4);
    }
  public static void main(String[] args){
    task1();
    task2();
    task3();
    task4();
    task5();
    task6();
    task7();
    task8();
    task9();
    task10();
    task11();
    task12();
    task13();
  }
  
    
  
}   

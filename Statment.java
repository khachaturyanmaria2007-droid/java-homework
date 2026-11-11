public class Statment{
     public static void task1(int x){
       if(x % 2 != 0){
         System.out.println(true);
       }
       else{
         System.out.println(false);
       }
     }
   public static void task2(int x){
       if( x < 0){
         System.out.println(true);
       }else{
         System.out.println(false);
       }
   }
  public static void task3(int x){
    if((x > 5 && x < 8) || (x > 15 && x < 20)){
      System.out.println(true);
    }else{
      System.out.println(false);
    }
  }
  public static void task4(int x){
    if(x % 5 == 0 && x % 7 == 0){
      System.out.println(true);
    }else{
       System.out.println(false);
    }
  }
  public static void task5(int x){
    if(x >= 100 && x <= 999 && (x / 10) % 10 == 7){
        System.out.println(true);
    }else{
      System.out.println(false);
    }
  }
  public static void task6(int x, int y){
    if(x * x + y * y <= 25){
        System.out.println(true);
    }else{
      System.out.println(false);
    }
  }
  public static void task7(int a, int b, int c){
    if(a >= b && a >= c) {
        System.out.println(a);
    }else if(b >= a && b>= c){
      System.out.println(b);
    }else{
      System.out.printf(c);
    }
  }
  public staic void task8(int year){
    if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0){
      System.out.println(true);
    }else{
      System.out.println(false);
    }
  }
  public static void task11(){
    for(int i = 1; i <= 200; i++){
      System.out.println(i);
    }
  }
   public static void task12(int x){
     x = Math.abs(x);

     while (x >= 10){
       x = x / 10;
     }
     System.out.println(x);
   }
  public static void task13(){
    int x = 1;
    int y = 0;
    while(x < 5 && y < 10){
      System.out.println(x + y);
      x++;
      y++;
    }
  }
  public ststic void task14(){
       for(int i = 1; i <= 5; i++){
         for(int j = 1; j <= 5; j++){
           System.out.println("* ");
         }
       }
    public static void task15(int n){
      int sum = 0;
    for(int i =1; i <= n; i++){
      if(i % 5 == 0){
        sum = sum + i;
      }
    }
    System.out.println(sum);
  }
  
  
  
    
  
  
  
  
    
  
       


}

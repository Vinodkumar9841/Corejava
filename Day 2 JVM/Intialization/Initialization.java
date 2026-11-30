package JVM.Intialization;

import java.util.Scanner;

public class Initialization {
  public static void intialization(){
      System.out.println("""
              Initialization is the third major stage of the ClassLoader Subsystem. During this stage, 
              the JVM executes static variable assignments and static initialization blocks to initialize 
              the class with the values specified by the programmer means in the preparation process we have got the 
              default values for the variable . Here we'll get the actuall values.
              """);
      System.out.println("""
              1. After the Linking Process is completed successfully, the JVM moves to the next stage called Initialization.
              2. During Initialization, the JVM executes static initialization blocks and assigns the actual values to static variables declared in our class.
              3. For example, consider the following code:
              public class patterns {
              static int n = 3;
               static {
                      System.out.println("Pattern class initialized");
                  }
              static void main() {
                      for(int i = 1; i <= n; i++) {
                          for(int j = 1; j <= i; j++) {
                              System.out.print("*");
                          }
                          System.out.println();
                      }
                  }
              }
              4. During Initialization, the static variable n receives its actual value 3, and the static block gets executed.
              5. In our original pattern program, we have:
              int n = sc.nextInt();
              Here, n is a local variable, so its value is assigned when the main() method executes and the user enters input.
               It is not initialized during class initialization.
              6. After Initialization, the class is ready for use, and the JVM proceeds with executing the main() method.
              7. The Execution Engine then executes the bytecode instructions and produces the required pattern output.
              """);
  }
}

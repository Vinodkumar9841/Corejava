package JVM.ClassLoader;



public class ClassLoader {


   public static void classLoader1() {
       System.out.println("""
               The Class Loader Subsystem is an important component of the JVM. Its main responsibility is to load the .class files
                into JVM memory and prepare them for execution. Whenever we compile a Java program, the Java compiler converts 
                the .java file into a .class file containing bytecode. The Class Loader Subsystem loads this bytecode and performs 
                three operations: Loading, Linking, and Initialization.After loading, the class-related information, including method bytecode, is stored in the Method Area. 
                When objects and arrays are created during execution, they are stored in the Heap Area. The JVM then uses these memory areas to execute the Java program
               """);

       System.out.println("""
               1. When I create a Java class named patterns and write the pattern program, I save it with the .java extension.
               
               2. When I compile the program, the Java compiler (javac) converts the patterns.
               java file into a patterns.class file containing bytecode.
               
               3. When I run the program, the JVM starts the Class Loader Subsystem to load the required .class files.
               """);
   }

    public static void bootstrapClassLoader(){

        System.out.println("""
                It is the parent class of all loader systems in JVM.When it got the .class file  it loads the core java modules
                Whatever the .class file has in its byte code like String,objects , Integer, arrays,system etc.before java 9 it has rt.jar
                After java 9 it has built in core modeules its called java.base.
                """);

        System.out.println("""
                1. First, the Bootstrap ClassLoader loads the fundamental Java classes required by the JVM,
                 such as Object, String, System and other core Java classes.
                2. In our program, when we use:
                System.out.println("*");
                The System class is a core Java class loaded by the Bootstrap ClassLoader.
                6. The Bootstrap ClassLoader is the parent of the Platform ClassLoader and 
                Application ClassLoader in the built-in class-loader hierarchy.
                7. After the required core classes are loaded, the JVM uses 
                the other class loaders to load the remaining required classes.
                
                
                """);
    }public static void ExtensionClassLoader(){

        System.out.println("""
                The Extension ClassLoader is the second-level class loader in the Java ClassLoader hierarchy.
                It is the child of Bootstrap class loader.its main responsibilty is to load java classes and
                libraries that installed as extensions to the jvm platform.From java 9 version it was replaced by 
                platform classLoader .              
                """);
        System.out.println("""
                1. After the Bootstrap ClassLoader loads the fundamental Java classes, 
                the Platform ClassLoader loads the platform classes and libraries required by the Java application.
                2. In our pattern program, we use the following import statement:
                import java.util.Scanner;
                3. The Scanner class belongs to the Java platform library.
                 It is loaded through the Platform ClassLoader when required.
                4. The Platform ClassLoader is the parent of the Application ClassLoader.
                5. After the required platform classes are loaded, the JVM proceeds to
                 the Application ClassLoader to load our user-defined class.
                
                """);
    }public static void ApplicationClassLoader(){
        System.out.println("it is user defined classes ");
        System.out.println("loads classes from the class path ");
        System.out.println("loads the external jar files");
        System.out.println("""
                Application class loader is responisble for loading class required by our java application from the 
                application path . It loads the user defined classes .Loads classes from the class path.
                Loads the external jar files from the class path .
                
                """);
        System.out.println("""
                1. After the Platform ClassLoader loads the required platform classes, 
                the Application ClassLoader loads our user-defined Java class from the application classpath.
                2. In our pattern program, we have created the following class:
                public class patterns {
                    static void main() {
                        // Pattern program
                    }
                }
                3. The Application ClassLoader loads the patterns.class file containing our program's bytecode into the JVM.
                4. It also loads other application classes and external JAR files available in the application classpath when required.
                5. The Application ClassLoader is the child of the Platform ClassLoader.
                6. After the required classes are loaded, the JVM proceeds to the next stage, called the Linking Process.
                
                
                
                
                """);
    }
}

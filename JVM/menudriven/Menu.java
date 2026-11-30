package JVM.menudriven;

import JVM.ClassLoader.ClassLoader;
import JVM.Intialization.Initialization;
import JVM.Linking.LinkingProcess;

import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    public void menuDriven(){

        int choice ;
        do{
            System.out.println("=====JVM SYSTEM=========");
            System.out.println("1.ClassLoader");
            System.out.println("2.linking.");
            System.out.println("3.Intialization ");
            System.out.println("enter the choice");
            choice = sc.nextInt();

            switch (choice){
              case 1->{
                    ClassLoader.classLoader1();
                    menudriven2();
                    break;
              }
              case 2 ->{
                  LinkingProcess.linking();
                  menuDriven3();
                  break;


              }
              case 3 ->{
                  Initialization.intialization();
                  break;
              }
                default -> {
                    System.out.println("im out of the jvm ");

                }



              }




        }while (choice != 3);


    }
    public void menudriven2(){
        int choice ;
        do{
            System.out.println("=====Class loader sub systems =========");
            System.out.println("1.Bootstrap class loader");
            System.out.println("2.Extension Class Loader");
            System.out.println("3.Application class Loader ");
            System.out.println("enter the choice");
            choice = sc.nextInt();

            switch (choice){
                case 1:
                    ClassLoader.bootstrapClassLoader();
                    break;
                case 2:
                    ClassLoader.ExtensionClassLoader();
                    break;
                case 3:
                    ClassLoader.ApplicationClassLoader();
                    break;
                case 4:
                    System.out.println("going back to the jvm");
                default:
                    System.out.println("enter the valid choice");



            }
        }while (choice != 4);
    }
    public  void menuDriven3(){
        int choice;
        do{
            System.out.println("=========Linking============");
            System.out.println("1.verifcation");
            System.out.println("2.preparation");
            System.out.println("3.resolution");
            System.out.println("4.enter the choice");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    LinkingProcess.Verfication();
                    break;
                case 2:
                    LinkingProcess.Preparation();
                    break;
                case 3:
                    LinkingProcess.Resolution();
                case 4:
                    System.out.println("i am going back to jvm");
                    break;
                default:
                    System.out.println("enter the valid choice");
            }
        }while(choice != 4);
    }


}



/*




  System.out.println("4.verification");
            System.out.println("5.prepartion");
            System.out.println("6.resolution");
            System.out.println("7.Intialization");
            System.out.println("8.bye bye ");


             case 4:
                    LinkingProcess.Verfication();
                    break;
                case 5:
                    LinkingProcess.Preparation();
                    break;
                case 6:
                    LinkingProcess.Resolution();
                    break;
                case 7:
                    Initialization.intialization();
                    break;
                case 8:
                    System.out.println("exiting the jvm ");
                     break ;
            */

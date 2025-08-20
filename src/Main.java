    import java.util.Scanner;

    public class Main{
        public static void main(String[] args){
           Scanner scanner = new Scanner(System.in);
           String name = "";
           System.out.println("Digite um nome que eu irei mostrar ele de trás pra frente");
           name = scanner.nextLine();
           for(int i = name.length() -1 ; i >=0 ; i--){
               if(i>=0){
                   System.out.print( name.charAt(i) );
               }
           }

        }

    }
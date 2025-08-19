    import java.util.Scanner;

    public class Main{
        public static void main(String[] args){
           Scanner scanner = new Scanner(System.in);
           String name = "";
           System.out.println("Digite um nome que eu irei mostrar ele de trás pra frente");
           name = scanner.nextLine();
           int contador = 0;
           int letras = 0;
           letras = name.length();
           for(int i = letras; i < name.length() ; i++ ){
               contador++;
               System.out.println(name.charAt(contador));
           }

        }

    }
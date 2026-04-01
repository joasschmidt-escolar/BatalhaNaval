import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Batalha naval com apenas barcos pequenos!!!!!!");
        int barcos1 [][] = new int[10][10];
        int barcos2 [][] = new int[10][10];
        int life1 = 5, life2 = 5, acerto1 = 0, acerto2 = 0;
        int x, y;
        //jogador 1
        for(int cont = 0; cont < 3; cont++){
            System.out.println("Player 1: ");
            System.out.println("Selecione a posição x do barco: ");
            x = sc.nextInt();
            System.out.println("Selecione a posição y do barco: ");
            y = sc.nextInt();

            barcos1[x][y] = 1;
        }


        //jogador 2
        for(int cont = 0; cont < 3; cont++){
            System.out.println("Player 2: ");
            System.out.println("Selecione a posição x do barco: ");
            x = sc.nextInt();
            System.out.println("Selecione a posição y do barco: ");
            y = sc.nextInt();

            barcos2[x][y] = 1;
        }

        //In game
        boolean continua = true;
        while (continua) {

            veriVit(life1, life2, acerto1, acerto2, continua);

            System.out.println("Player 1: Vida = " + life1);
            System.out.println("Player 1: Barcos destruidos = " + acerto1);
            System.out.println("Player 2: Vida = " + life2);
            System.out.println("Player 2: Barcos destruidos = " + acerto2);

            for(int cont = 0; cont < 1; cont++){
                System.out.println("Vez do player 1");
                System.out.println("Em que posição x você quer atacar? ");
                x = sc.nextInt();
                System.out.println("Em que posição y você quer atacar? ");
                y = sc.nextInt();

                if(barcos2[x][y] == 1){
                    acerto1++;
                    barcos2[x][y] = 0;
                } else{
                    life1--;
                }
            }

            veriVit(life1, life2, acerto1, acerto2, continua);
            
            for(int cont = 0; cont < 1; cont++){
                System.out.println("Vez do player 2");
                System.out.println("Em que posição x você quer atacar? ");
                x = sc.nextInt();
                System.out.println("Em que posição y você quer atacar? ");
                y = sc.nextInt();

                if(barcos1[x][y] == 1){
                    acerto2++;
                    barcos1[x][y] = 0;
                } else{
                    life2--;
                }
            }
        }
    }
    public static void veriVit(int lif1, int lif2, int acert1, int acert2, boolean conti){
        if((lif1 > 0 || lif2 > 0) || (acert1 == 3 || acert2 == 3)){
            conti = false;
        }
        return conti
    }
}

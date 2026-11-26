import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ponto2d ponto = new Ponto2d();
        Circulo circulo = new Circulo(1);
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Criar ponto (x, y)");
            System.out.println("2 - Mostrar ponto");
            System.out.println("3 - Mover ponto");
            System.out.println("4 - Distância do ponto até outro ponto");
            System.out.println("5 - Clonar ponto");
            System.out.println("6 - Criar círculo (raio e centro)");
            System.out.println("7 - Mostrar círculo");
            System.out.println("8 - Inflar círculo");
            System.out.println("9 - Desinflar círculo");
            System.out.println("10 - Mover círculo");
            System.out.println("11 - Área do círculo");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("x: ");
                    double x = sc.nextDouble();
                    System.out.print("y: ");
                    double y = sc.nextDouble();
                    ponto = new Ponto2d(x, y);
                    System.out.println("Ponto criado: " + ponto);
                    break;
                case 2:
                    System.out.println("Ponto: " + ponto);
                    break;
                case 3:
                    System.out.print("Novo x: ");
                    double nx = sc.nextDouble();
                    System.out.print("Novo y: ");
                    double ny = sc.nextDouble();
                    ponto.mover(nx, ny);
                    System.out.println("Ponto movido para " + ponto);
                    break;
                case 4:
                    System.out.print("x do outro ponto: ");
                    double ox = sc.nextDouble();
                    System.out.print("y do outro ponto: ");
                    double oy = sc.nextDouble();
                    Ponto2d outro = new Ponto2d(ox, oy);
                    System.out.println("Distância: " + ponto.distancia(outro));
                    break;
                case 5:
                    Ponto2d copia = ponto.clone();
                    System.out.println("Clone criado: " + copia);
                    break;
                case 6:
                    System.out.print("Raio: ");
                    double r = sc.nextDouble();
                    System.out.print("x do centro: ");
                    double cx = sc.nextDouble();
                    System.out.print("y do centro: ");
                    double cy = sc.nextDouble();
                    circulo = new Circulo(r, new Ponto2d(cx, cy));
                    System.out.println("Círculo criado: " + circulo);
                    break;
                case 7:
                    System.out.println(circulo);
                    break;
                case 8:
                    circulo.inflar();
                    System.out.println("Raio agora: " + circulo.getRaio());
                    break;
                case 9:
                    circulo.desinflar();
                    System.out.println("Raio agora: " + circulo.getRaio());
                    break;
                case 10:
                    System.out.println("1 - Origem | 2 - Coordenadas | 3 - Outro ponto");
                    int tipo = sc.nextInt();
                    if (tipo == 1) {
                        circulo.mover();
                    } else if (tipo == 2) {
                        System.out.print("x: ");
                        double mx = sc.nextDouble();
                        System.out.print("y: ");
                        double my = sc.nextDouble();
                        circulo.mover(mx, my);
                    } else if (tipo == 3) {
                        circulo.mover(ponto);
                    }
                    System.out.println(circulo);
                    break;
                case 11:
                    System.out.printf("Área: %.2f%n", circulo.area());
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
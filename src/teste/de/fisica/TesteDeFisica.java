/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package teste.de.fisica;

import java.util.Scanner;

/**
 *
 * @author simba
 */
public class TesteDeFisica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Apresentacao introducao = new Apresentacao();
        Resolucao_do_exercicio resolucao = new Resolucao_do_exercicio();
        Scanner imput = new Scanner(System.in);

        introducao.apresentacao();
        
        System.out.println("Escolha: ");
        System.out.println("1 - Calcular a Altura maxima");
        System.out.println("2 - Calcular o Alcanse horizontal maximo");
        System.out.println("3 - Calcular a Posicao no tempo t");
        System.out.println("4 - Calcular a Velocidade vertical");
        System.out.println("5 - Calcular a Velocidade total");
        System.out.print("Digite: ");

        int escolha = imput.nextInt();
        
        if (escolha == 1) {
            
            System.out.print("Insira o valor da velocidade inicial em km/h: ");
            double vo = imput.nextDouble();
            
            resolucao.setVelocidade_inicial(vo);
        
            System.out.print("Insira o valor do sen do angulo: ");
            double sen_bruto = imput.nextInt();
            
            resolucao.setSen_bruto(sen_bruto);
            
            System.out.println("Escolha: ");
            System.out.println("1 - Gravidade = 10m/s2");
            System.out.println("2 - Gravidade = 9.8m/s2");
            System.out.print("Digite: ");
            int escolha_da_gravidade = imput.nextInt();
        
            resolucao.setGravidade(escolha_da_gravidade);
            
            double resultado_pro_max = resolucao.getAlturaMaxima();
        
            System.out.println("==========================================================");
            System.out.println(" Dados ");
            System.out.println("==========================================================");
            System.out.println("O valor da velocidade inicial e " + resolucao.getConversao_da_velocidade(vo) + "m/s");
            System.out.println("O valor do sen do angulo e " + resolucao.getConversao_do_sen(sen_bruto) + " graus");
            System.out.println("O valor da gravidade e " + resolucao.getGravidade() + "m/s2");
            System.out.println("==========================================================");
            System.out.println(" Resultado ");
            System.out.println("==========================================================");
            System.out.println("O valor da Altura maxima e de " + resultado_pro_max + "m");

        }
        else if (escolha == 2){
            
            System.out.print("Insira o valor da velocidade inicial em km/h: ");
            double vo = imput.nextDouble();

            resolucao.setVelocidade_inicial(vo);

            System.out.print("Insira o valor do sen do angulo: ");
            double sen_bruto = imput.nextInt();

            resolucao.setSen_bruto(sen_bruto);

            System.out.print("Insira o valor do cosseno do angulo: ");
            double cos_bruto = imput.nextInt();

            resolucao.setCosseno_bruto(cos_bruto);

            System.out.println("Digite: ");
            System.out.println("1 - Gravidade = 10m/s2");
            System.out.println("2 - Gravidade = 9.8m/s2");
            System.out.print("Escolha: ");
            int escolha_da_gravidade = imput.nextInt();

            resolucao.setGravidade(escolha_da_gravidade);

            double resultado_pro_max = resolucao.getAlcanseMaximo();
            
            System.out.println("==========================================================");
            System.out.println(" Dados ");
            System.out.println("==========================================================");
            System.out.println("O valor da velocidade inicial e " + resolucao.getConversao_da_velocidade(vo) + "m/s");
            System.out.println("O valor do sen do angulo e " + resolucao.getConversao_do_sen(sen_bruto) + " graus");
            System.out.println("O valor do cosseno do angulo e " + resolucao.getConversao_do_cosseno(cos_bruto) + " graus");
            System.out.println("O valor da gravidade e " + resolucao.getGravidade() + "m/s2");
            System.out.println("==========================================================");
            System.out.println(" Resultado ");
            System.out.println("==========================================================");
            System.out.println("O valor do Alcanse maximo e de " + resultado_pro_max + "m");

        }
        else if (escolha == 3){

            System.out.print("Insira o valor da velocidade inicial em km/h: ");
            double vo = imput.nextDouble();

            resolucao.setVelocidade_inicial(vo);

            System.out.print("Insira o valor do sen do angulo: ");
            double sen_bruto = imput.nextInt();

            resolucao.setSen_bruto(sen_bruto);

            System.out.print("Insira o valor do cosseno do angulo: ");
            double cos_bruto = imput.nextInt();

            resolucao.setCosseno_bruto(cos_bruto);

            System.out.println("Escolha: ");
            System.out.println("1 - Gravidade = 10m/s2");
            System.out.println("2 - Gravidade = 9.8m/s2");
            System.out.print("Digite: ");
            int escolha_da_gravidade = imput.nextInt();

            resolucao.setGravidade(escolha_da_gravidade);

            System.out.println("==========================================================");
            System.out.println(" Dados ");
            System.out.println("==========================================================");
            System.out.println("O valor da velocidade inicial e " + resolucao.getConversao_da_velocidade(vo) + "m/s");
            System.out.println("O valor do sen do angulo e " + resolucao.getConversao_do_sen(sen_bruto) + " graus");
            System.out.println("O valor do cosseno do angulo e " + resolucao.getConversao_do_cosseno(cos_bruto) + " graus");
            System.out.println("O valor da gravidade e " + resolucao.getGravidade() + "m/s2");
            System.out.println("==========================================================");
            System.out.println(" Resultado ");
            System.out.println("==========================================================");
            double[] posicao = resolucao.getPosicao_no_tempo_t();

            for (double mostrar : posicao){
                System.out.println(mostrar);
            }
        }
        else if (escolha == 4){

            System.out.print("Insira o valor da velocidade inicial em km/h: ");
            double vo = imput.nextDouble();

            resolucao.setVelocidade_inicial(vo);

            System.out.print("Insira o valor do sen do angulo: ");
            double sen_bruto = imput.nextInt();

            resolucao.setSen_bruto(sen_bruto);

            System.out.println("Digite: ");
            System.out.println("1 - Gravidade = 10m/s2");
            System.out.println("2 - Gravidade = 9.8m/s2");
            System.out.print("Escolha: ");
            int escolha_da_gravidade = imput.nextInt();

            resolucao.setGravidade(escolha_da_gravidade);

            double resultado_pro_max = resolucao.getVelocidade_vertical();

            System.out.println("==========================================================");
            System.out.println(" Dados ");
            System.out.println("==========================================================");
            System.out.println("O valor da velocidade inicial e " + resolucao.getConversao_da_velocidade(vo) + "m/s");
            System.out.println("O valor do sen do angulo e " + resolucao.getConversao_do_sen(sen_bruto) + " graus");
            System.out.println("O valor da gravidade e " + resolucao.getGravidade() + "m/s2");
            System.out.println("==========================================================");
            System.out.println(" Resultado ");
            System.out.println("==========================================================");
            System.out.println("O valor da Velocidade vertical e de " + resultado_pro_max);

        }
        else if (escolha == 5){

            System.out.print("Insira o valor da velocidade inicial em km/h: ");
            double vo = imput.nextDouble();

            resolucao.setVelocidade_inicial(vo);

            System.out.print("Insira o valor do sen do angulo: ");
            double angulo_bruto = imput.nextInt();

            resolucao.setSen_bruto(angulo_bruto);

            System.out.print("Insira o valor do cosseno do angulo: ");
            double cos_bruto = imput.nextInt();

            resolucao.setCosseno_bruto(cos_bruto);

            System.out.println("Escolha: ");
            System.out.println("1 - Gravidade = 10m/s2");
            System.out.println("2 - Gravidade = 9.8m/s2");
            System.out.print("Digite: ");
            int escolha_da_gravidade = imput.nextInt();

            resolucao.setGravidade(escolha_da_gravidade);

            double resultado_pro_max = resolucao.getVelocidade_total();

            System.out.println("==========================================================");
            System.out.println(" Dados ");
            System.out.println("==========================================================");
            System.out.println("O valor da velocidade inicial e " + resolucao.getConversao_da_velocidade(vo) + "m/s");
            System.out.println("O valor do sen do angulo e " + resolucao.getConversao_do_sen(angulo_bruto) + " graus");
            System.out.println("O valor do cosseno do angulo e " + resolucao.getConversao_do_cosseno(cos_bruto) + " graus");
            System.out.println("O valor da gravidade e " + resolucao.getGravidade() + "m/s2");
            System.out.println("==========================================================");
            System.out.println(" Resultado ");
            System.out.println("==========================================================");
            System.out.println("O valor da Velocidade total e de " + resultado_pro_max);

        }
        else {

            System.out.println("ESCOLHA INVALIDA!");

            System.out.println("ENCERANDO...");
            System.out.println("3");
            System.out.println("2");
            System.out.println("1");
            System.out.println("--------------------------------------------------------------------------------------------------------");
        
            System.exit(0);
    }
    
  }

}

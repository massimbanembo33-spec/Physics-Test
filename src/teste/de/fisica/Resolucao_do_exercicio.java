/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teste.de.fisica;

/**
 *
 * @author simba
 */
public class Resolucao_do_exercicio {
    
    private double velocidade_inicial;
    private double sen_bruto;
    private double cosseno_bruto;
    private double gravidade;
    private int t = 1;

    public double getVelocidade_inicial() {
        return this.velocidade_inicial;
    }

    public void setVelocidade_inicial(double velocidade_inicial) {
        this.velocidade_inicial = velocidade_inicial;

    }

    public double getSen_bruto() {
        return this.sen_bruto;

    }

    public void setSen_bruto(double sen_bruto) {
        this.sen_bruto = sen_bruto;

    }

    public double getGravidade() {
        return this.gravidade;

    }

    public void setGravidade(double gravidade) {
        this.gravidade = gravidade;

        if (this.gravidade == 1) {
            this.gravidade = 10;
        }
        else if (this.gravidade == 2) {
            this.gravidade = 9.8;
        }
        else {
            System.out.println("Escolha invalida! A gravidade recebera o valor padrao de 9.8 ");
            this.gravidade = 9.8;
        }
    }

    public double getCoseno_bruto() {
        return this.cosseno_bruto;
    }

    public void setCosseno_bruto(double cosseno_bruto) {
        this.cosseno_bruto = cosseno_bruto;
    }

    double getConversao_da_velocidade (double velocidade_inicial){
        double velocidade_convertida = this.velocidade_inicial / 3.6;
        return velocidade_convertida;
    }

    double getConversao_do_sen (double sen_bruto){
        double anguloRad = Math.toRadians(sen_bruto);
        double seno = Math.sin(anguloRad);
        return seno;
    }

    double getConversao_do_cosseno (double cosseno_bruto){
        double anguloRad = Math.toRadians(cosseno_bruto);
        double coseno = Math.cos(anguloRad);
        return coseno;
    }

    public int getT() {
        return t;
    }

    public void setT(int t) {
        this.t = t;
    }

    double getAlturaMaxima (){
        double calculo = (getConversao_da_velocidade(velocidade_inicial) * getConversao_da_velocidade(velocidade_inicial)) * (getConversao_do_sen(sen_bruto) * getConversao_do_sen(sen_bruto)) / (2 * getGravidade());
        return calculo;
    }

    double getAlcanseMaximo (){
        double calculo = 2 * (getConversao_da_velocidade(velocidade_inicial) * getConversao_da_velocidade(velocidade_inicial)) * (getConversao_do_sen(sen_bruto) * getConversao_do_cosseno(cosseno_bruto)) / getGravidade();
        return calculo;
    }

    double[] getPosicao_no_tempo_t (){
        double Vx = getConversao_da_velocidade(getVelocidade_inicial()) * getConversao_do_cosseno(getCoseno_bruto());
        double Vy = getConversao_da_velocidade(getVelocidade_inicial()) * getConversao_do_sen(getSen_bruto());
        double x = Vx * getT();
        double y = Vy * getT() - 0.5 * getGravidade() * getT() * getT();
        return new double[] { x, y };
    }

    double getVelocidade_vertical (){
        double Vy = getConversao_da_velocidade(getVelocidade_inicial()) * getConversao_do_sen(getSen_bruto());
        double Vy_t = Vy - getGravidade() * getT();
        return Vy_t;
    }

    double getVelocidade_total (){
        double Vx = getConversao_da_velocidade(getVelocidade_inicial()) * getConversao_do_cosseno(getCoseno_bruto());
        double Vy_t = getVelocidade_vertical();
        double V_total = Math.sqrt(Vx * Vx + Vy_t * Vy_t);
        return V_total;
    }
}


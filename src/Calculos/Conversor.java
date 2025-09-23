package Calculos;

public class Conversor {
    public double taxaDolar = 5.30;
    public double taxaEuro = 6.30;

    public double valorInserido;

    public double opcao1(){
        return valorInserido * taxaDolar;
    }

    public double opcao2(){
        return valorInserido / taxaDolar;
    }

    public double opcao3(){
        return valorInserido / taxaEuro;
    }

    public double opcao4(){
        return valorInserido * taxaEuro;
    }



}


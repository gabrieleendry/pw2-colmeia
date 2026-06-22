//Endry Frugis

package br.com.etechoracio.colmeia.model;

import br.com.etechoracio.colmeia.interfaces.Coletor;
import br.com.etechoracio.colmeia.interfaces.Defensor;

public class Operaria extends Abelha implements Defensor, Coletor {

    private int horasVoo;

    public Operaria(String nome, int idade, int horasVoo) {
        super(nome, idade);
        this.horasVoo = horasVoo;
    }

    @Override
    public double calcularConsumoDiario() {
        return 10 + (horasVoo * 2);
    }

    @Override
    public void executarAtividade() {

    }

    public void coletarRecurso(){
        System.out.println("Atividade: Coletando Recursos");
    }
    public void defenderColmeia(){
        System.out.println("Atividade: Defendendo colmeia");
    }
}


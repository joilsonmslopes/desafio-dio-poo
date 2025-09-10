package model;

import interfaces.AparelhoTelefonico;
import interfaces.NavegadorInternet;
import interfaces.ReprodutorMusical;

public class Iphone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {
    /**
     * Reprodutor Musical
     */
    @Override
    public void tocar() {
        System.out.println("Tocando...");
    }

    @Override
    public void pausar() {
        System.out.println("Pausando...");
    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.printf("Selecionando música %s\n", musica);
    }

    /**
     * Aparelho Telefonico
     */
    @Override
    public void ligar(String numero) {
        System.out.printf("Ligando para o número %s ...\n", numero);
    }

    @Override
    public void atender() {
        System.out.println("Atendendo...");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("Iniciando correio de voz...");
    }

    /**
     * Navegador de internet
     */
    @Override
    public void exibirPagina(String url) {
        System.out.printf("Exibindo a pagina %s ...\n", url);
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Adicionando nova aba...");
    }

    @Override
    public void atualizarPagina() {
        System.out.println("Atualizando a pagina....");
    }

}

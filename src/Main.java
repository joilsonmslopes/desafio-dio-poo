import model.Iphone;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Iphone iphone = new Iphone();

        System.out.println("====== Reprodutor Musical ======");
        iphone.selecionarMusica("Quem é esse?");
        System.out.println("================================");
        iphone.tocar();
        System.out.println("================================");
        iphone.pausar();

        System.out.println("====== Aparelho Telefonico ======");
        iphone.ligar("11999999999");
        System.out.println("================================");
        iphone.atender();
        System.out.println("================================");
        iphone.iniciarCorreioVoz();

        System.out.println("====== Navegador de Internet ======");
        iphone.exibirPagina("dio.me");
        System.out.println("================================");
        iphone.adicionarNovaAba();
        System.out.println("================================");
        iphone.atualizarPagina();
    }
}
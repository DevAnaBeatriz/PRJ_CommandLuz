public class Main {
    public static void main(String[] args) {
        Luz luz = new Luz();
        ControleRemoto controle = new ControleRemoto(luz);

        controle.apertarBotaoLigar();   // "Luz ligada"
        controle.apertarBotaoDesligar(); // "Luz desligada"
    }
}

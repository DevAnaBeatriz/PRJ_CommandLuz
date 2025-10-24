package src;
public class ControleRemoto {
    private Command comando;

    void setCommand(Command comando) {
        this.comando = comando;
    }

    void apertarBotao() {
        comando.execute();
    }
}

package src;
public class DesligarLuzCommand implements Command {
    private Luz luz;

    DesligarLuzCommand(Luz luz) {
        this.luz = luz;
    }

    public void execute() {
        luz.desligar();
    }
}

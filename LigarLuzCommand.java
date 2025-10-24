package src;
public class LigarLuzCommand implements Command {
    private Luz luz;

    LigarLuzCommand(Luz luz) {
        this.luz = luz;
    }

    public void execute() {
        luz.ligar();
    }
}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Lutador l[] = new Lutador[2];
        l[0] = new Lutador("Charles do Bronxs", "Brasileiro",29,1.70,65.7,11,2,5);
        l[1] = new Lutador("Popó", "Brasileiro",40,1.68,65.7,30,1,5);
        Luta luta1 = new Luta();
        luta1.marcarLuta(l[0],l[1]);
        luta1.lutar();
    }
}
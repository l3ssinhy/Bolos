public class Bolos {

    private String bolof;
    private String boloc;

    public Bolos(){}

    public Bolos(String bolof, String boloc) {
        this.bolof = bolof;
        this.boloc = boloc;
    }

    public String getBolof() {
        return bolof;
    }
    public void setBolof(String bolof) {
        this.bolof = bolof;
    }

    public String getBoloc() {
        return boloc;
    }
    public void setBoloc(String boloc) {
        this.boloc = boloc;
    }

    public void escolherBolo(int opcao) {
        if (opcao == 1) {
            IO.println("Você escolheu o " + bolof + ", espero que goste do bolo!");
        } else if (opcao == 2) {
            IO.println("Você escolheu o " + boloc + ", espero que goste do bolo!");
        } else {
            IO.println("Digite corretamente qual bolo vocẽ quer!");
        }
    }
}

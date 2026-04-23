//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Bolos bolo = new Bolos("Bolo de Fubá","Bolo de Chocolate");

    Scanner sc = new Scanner(System.in);
    IO.println("Digite 1 para comer o Bolo de Fubá ou 2 para comer o Bolo de Chocolate: ");
    int opcao = sc.nextInt();

    bolo.escolherBolo(opcao);
}

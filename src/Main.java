import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome! ");

        Pessoa pessoa1 = new Pessoa();
        pessoa1.setNome("Ricardo");
        pessoa1.setIdade(38);

        Pessoa pessoa2 = new Pessoa();
        pessoa2.setNome("Ricardo");
        pessoa2.setIdade(38);

        Set<Pessoa> pessoas = new HashSet<Pessoa>();
        pessoas.add(pessoa1);
        pessoas.add(pessoa2);

        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa + " ");
        }

        System.out.println("Isso acontece porque através do hashmap é verificado o hashcode dos 2 objetos.");
    }
}
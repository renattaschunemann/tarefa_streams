
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class ListaNomeForEach {
    public static void main(String[] args) {

        List<ListaNomes> lista = new ListaNomes().popularNomes();
        lista.stream()
        .filter(listaNomeFeminino-> listaNomeFeminino.getGenero().equals("Feminino"))
        .forEach(listaNomeFeminino-> System.out.println(listaNomeFeminino.getNome() + " - " + listaNomeFeminino.getGenero()));


        System.out.println("*******");



        Map<Integer, ListaNomes> map = lista.stream()
                .filter(item -> "Feminino".equals(item.getGenero()))
                .collect(java.util.stream.Collectors.toMap(ListaNomes::getId, item -> item));

        map.forEach((id, pessoa) -> System.out.println(
                "ID: " + id + " - Nome: " + pessoa.getNome() + " - Gênero: " + pessoa.getGenero()));


    }
}

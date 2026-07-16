import java.util.List;

public class ListaNomes {

   private String nome;
   private String genero;
   private Integer id;

    public Integer getId() {
        return id;
    }

    public ListaNomes(Integer id, String genero) {
        this.id = id;
        this.genero = genero;
    }

    public ListaNomes(String nome, String genero, Integer id) {
        this.nome = nome;
        this.genero = genero;
        this.id = id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public ListaNomes() {
    }


    public ListaNomes(String nome, String genero) {
        this.nome = nome;
        this.genero = genero;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "ListaNomes{" +
                "nome='" + nome + '\'' +
                ", genero='" + genero + '\'' +
                ", id=" + id +
                '}';
    }

    List<ListaNomes> popularNomes() {
        return List.of(
                new ListaNomes("João", "Masculino", 1),
                new ListaNomes("Maria", "Feminino", 2),
                new ListaNomes("Pedro", "Masculino", 3),
                new ListaNomes("Ana", "Feminino", 4),
                new ListaNomes("Lucas", "Masculino", 5),
                new ListaNomes("Beatriz", "Feminino", 6),
                new ListaNomes("Gabriel", "Masculino", 7),
                new ListaNomes("Juliana", "Feminino", 8),
                new ListaNomes("Rafael", "Masculino", 9),
                new ListaNomes("Fernanda", "Feminino", 10)
        );


    }

}

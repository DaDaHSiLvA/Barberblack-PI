package barberblack;

public class Profissional {

    private int id;
    private String nome;
    private String email;

    // Construtor vazio
    public Profissional() {
    }

    // Construtor completo
    public Profissional(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // --- GETTERS E SETTERS ---
    // (São esses códigos abaixo que fazem o erro do email sumir)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
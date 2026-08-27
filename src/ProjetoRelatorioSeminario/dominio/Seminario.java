package ProjetoRelatorioSeminario.dominio;

public class Seminario {
    private String titulo;
    private Local local;
    private Estudante[] estudantes;
    private Professor professor;

    public Seminario(String titulo, Local local){
        this.titulo = titulo;
        this.local = local;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local){
        this.local = local;
    }

    public Estudante[] getEstudantes() {
        return estudantes;
    }

    public void setEstudantes(Estudante[] estudantes){
        this.estudantes = estudantes;
    }

    public Professor getProfessor(){
        return professor;
    }

    public void setProfessor(Professor professor){
        this.professor = professor;
    }
}

package ProjetoRelatorioSeminario.Test;

import ProjetoRelatorioSeminario.dominio.Estudante;
import ProjetoRelatorioSeminario.dominio.Local;
import ProjetoRelatorioSeminario.dominio.Professor;
import ProjetoRelatorioSeminario.dominio.Seminario;

public class ProjetoSeminarioTest {
    public static void main(String[] args) {
        Local local = new Local("Santo Antônio de Jesus - BA");
        Professor professor = new Professor("Lázaro Araújo", "Biólogo");
        Estudante estudante1 = new Estudante("Matheus Novaes", 18);
        Estudante estudante2 = new Estudante("Beatriz Santiago", 18);
        Seminario seminario = new Seminario("Anatomia da cabeça", local);

        Estudante[] estudantes = {estudante1, estudante2};

        seminario.setProfessor(professor);
        seminario.setEstudantes(estudantes);

        System.out.println("------RELATÓRIO DO SEMINÁRIO------");
        System.out.println("Titulo: " + seminario.getTitulo());

        if (seminario.getLocal() != null) {
            System.out.println("Local: " + seminario.getLocal().getEndereco());
        }

        if (seminario.getProfessor() != null) {
            System.out.println("Professor: " + seminario.getProfessor().getNome());
        }

        if (seminario.getProfessor() != null) {
            System.out.println("Especialidade do professor: " + seminario.getProfessor().getEspecialidade());
        }

        if (seminario.getEstudantes() != null && seminario.getEstudantes().length > 0) {

            for (Estudante estudante : seminario.getEstudantes()) {
                System.out.println("Nome do estudante: " + estudante.getNome() + " | Idade do estudante: " + estudante.getIdade());
            }
        }
    }
}

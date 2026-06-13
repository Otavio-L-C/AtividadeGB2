
public class Principal {
    public static void main(String[] args) {
        Professor professor = new Professor("Jose", 90902, "Departamento X");
        Aluno aluno = new Aluno("Kleber", 123432, "Curso Z");
        Livro livro = new Livro("Crazy book", "Jonh Book", 123321, true);
        Emprestimo emp = new Emprestimo(livro, aluno, 20032026, 24062026);
        emp.ExibirResumoEmprestimo();
        Emprestimo emp2 = new Emprestimo(livro, professor, 12092027, 22022028);
        emp2.ExibirResumoEmprestimo();
        // Acrescentei um metodo para a devolucao
        emp.ExibirResumoDevolucao();
        emp2.ExibirResumoEmprestimo();
    }
}

package relacaoClasse.associacao;

public class PrincipalUni {
public static void main(String[] args) {
	Universidade universidade = new Universidade ("USP");
	Estudante estudante = new Estudante ("Maria Luiza", universidade);
	System.out.println("Estudante: " + estudante.getNome() + "\nUniversidade: " + universidade.getNome());
}
}

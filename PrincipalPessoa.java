package relacaoClasse.composicao;

public class PrincipalPessoa {
public static void main(String[] args) {
	
	Pessoa pessoa = new Pessoa("Malu", 70);
	
	System.out.println(pessoa.getNome() + " tem a média de: " + pessoa.getCoracao() + " batimentos");
}
}

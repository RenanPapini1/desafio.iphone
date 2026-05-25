package aparelho;

import sistema.AparelhoTelefonico;
import sistema.NavegadorInternet;
import sistema.ReprodutorMusical;

public class Iphone implements AparelhoTelefonico, NavegadorInternet, ReprodutorMusical  {

	
	public void tocar() {
		System.out.println("Tocando Musica!");
		
	}

	
	public void pausar() {
		System.out.println("Pause!");
		
	}

	
	public void selecionarMusica(String musica) {
		System.out.println(musica + " Selecionada!");
		
	}

	
	public void exibirPagina(String url) {
		System.out.println("Acessando a url: "+ url);
		
	}

	
	public void adicionarNovaAba() {
		System.out.println("Adicionando uma nova aba");
		
	}

	
	public void atualizarPagina() {
		System.out.println("Atualizando Pagina!");
		
	}

	
	public void ligar(String numero) {
		System.out.println("Ligando para " + numero);
		
	}

	
	public void atender() {
		System.out.println("Alo!");
		
	}

	
	public void iniciarCorreioVoz() {
		System.out.println("Iniciando o Correio de Voz!");
		
	}
	
		

}

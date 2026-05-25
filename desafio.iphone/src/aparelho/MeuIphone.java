package aparelho;

import sistema.AparelhoTelefonico;
import sistema.NavegadorInternet;
import sistema.ReprodutorMusical;

public class MeuIphone {
	
	public static void main(String[] args) {
		Iphone meuIphone = new Iphone();
		AparelhoTelefonico ap = meuIphone;
		ReprodutorMusical rp = meuIphone;
		NavegadorInternet ni = meuIphone;
		
		
		rp.tocar();
		rp.pausar();
		rp.selecionarMusica("Faixa 1");
		
		
		ap.ligar("948153073");
		ap.atender();
		ap.iniciarCorreioVoz();
		
		ni.exibirPagina("www.github.com");
		ni.atualizarPagina();
		ni.adicionarNovaAba();
		
		
		
		
		
	}

}

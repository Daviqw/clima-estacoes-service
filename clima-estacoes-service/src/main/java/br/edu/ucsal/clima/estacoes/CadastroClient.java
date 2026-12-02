package br.edu.ucsal.clima.estacoes;
import java.util.*; import org.springframework.beans.factory.annotation.Value; import org.springframework.http.*; import org.springframework.stereotype.Component; import org.springframework.web.client.RestClient;
@Component public class CadastroClient { private final RestClient client; public CadastroClient(@Value("${app.cadastro.base-url}") String url){client=RestClient.builder().baseUrl(url).build();}
 public boolean redeAtiva(UUID id,String token){try{var r=client.get().uri("/api/v1/catalogos/redes").header(HttpHeaders.AUTHORIZATION,token).retrieve().body(List.class); return r!=null&&r.stream().anyMatch(x->id.toString().equalsIgnoreCase(String.valueOf(((Map)x).get("id")))&&"ATIVO".equals(((Map)x).get("status")));}catch(Exception e){throw new IllegalStateException("Não foi possível validar a rede no Cadastro Institucional",e);}}
}

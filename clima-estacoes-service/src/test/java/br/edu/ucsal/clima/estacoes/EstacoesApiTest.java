package br.edu.ucsal.clima.estacoes;
import java.math.BigDecimal; import java.util.*;
import org.junit.jupiter.api.Test; import org.junit.jupiter.api.extension.ExtendWith; import org.mockito.InjectMocks; import org.mockito.Mock; import org.mockito.junit.jupiter.MockitoExtension; import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate; import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.ArgumentMatchers.*; import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class) class EstacoesApiTest {
 @Mock NamedParameterJdbcTemplate db; @Mock CadastroClient cadastro;
 @InjectMocks EstacaoController controller;
 @Test void criaEstacaoComStatusInicialDisponivelEValidaRedeViaApi(){UUID rede=UUID.randomUUID();var req=new EstacaoController.EstacaoRequest("EST-01","Estação teste","AUTOMATICA",8,new BigDecimal("-12.97"),new BigDecimal("-38.50"),rede,"Teste");when(cadastro.redeAtiva(rede,"Bearer token")).thenReturn(true);when(db.queryForList(anyString(),anyMap())).thenReturn(List.of(Map.of("status","DISPONIVEL")));var resposta=controller.criar(req,"Bearer token");assertEquals("DISPONIVEL",resposta.get("status"));verify(cadastro).redeAtiva(rede,"Bearer token");verify(db).update(contains("INSERT INTO estacao"),anyMap());}
 @Test void rejeitaTipoDeEstacaoInvalido(){UUID rede=UUID.randomUUID();var req=new EstacaoController.EstacaoRequest("EST-01","Estação teste","TIPO_INVALIDO",8,BigDecimal.ZERO,BigDecimal.ZERO,rede,null);assertThrows(ResponseStatusException.class,()->controller.criar(req,"Bearer token"));verifyNoInteractions(cadastro);}
}

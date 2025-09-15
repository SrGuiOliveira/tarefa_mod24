package tdd.teste;

import org.junit.Assert;
import org.junit.Test;

import mock.ContratoDAOMock;

public class ContratoServiceTest {
	
	@Test
	public void salvarTest() {
		IContratoDAO dao = new ContratoDAOMock();
		IContratoService service = new ContratoService(dao);
		String retorno = service.salvar();
		Assert.assertEquals("Sucesso", retorno);
	}
	
	@Test(expected = UnsupportedOperationException.class)
	public void expectedErrorsalvarTest() {
		IContratoDAO dao = new ContratoDAO();
		IContratoService service = new ContratoService(dao);
		String retorno = service.salvar();
		Assert.assertEquals("Sucesso", retorno);
	}
	
	@Test
	public void buscarTest() {
		IContratoDAO dao = new ContratoDAOMock();
		IContratoService service = new ContratoService(dao);
		String retorno = service.buscar();
		Assert.assertEquals("Cliente encontrado!", retorno);
	}
	
	@Test
	public void atualizarTest() {
		IContratoDAO dao = new ContratoDAOMock();
		IContratoService service = new ContratoService(dao);
		String retorno = service.atualizar();
		Assert.assertEquals("dados atualizados com sucesso", retorno);
	}
	
	@Test
	public void excluirTest() {
		IContratoDAO dao = new ContratoDAOMock();
		IContratoService service = new ContratoService(dao);
		String retorno = service.excluir();
		Assert.assertEquals("Cliente deletado!", retorno);
	}
}

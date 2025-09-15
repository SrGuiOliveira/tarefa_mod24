package tdd.teste;

public class ContratoService implements IContratoService {

	private IContratoDAO contratoDAO;
	
	public ContratoService(IContratoDAO dao) {
		this.contratoDAO = dao;
	}

	@Override
	public String salvar() {
		contratoDAO.salvar();
		return "Sucesso";
	}

	@Override
	public String buscar() {
		contratoDAO.buscar();
		return "Cliente encontrado!";
	}

	@Override
	public String atualizar() {
		contratoDAO.atualizar();
		return "dados atualizados com sucesso";
	}

	@Override
	public String excluir() {
		contratoDAO.excluir();
		return "Cliente deletado!";
	}



}

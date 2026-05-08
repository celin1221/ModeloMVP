package br.ufes.testeview.repository;

import br.ufes.testeview.model.Contato;
import java.util.ArrayList;
import java.util.List;


public class ContatoRepository implements IContratoRepository {
    private List<Contato> listaContato;

    public ContatoRepository() {
        this.listaContato = new ArrayList<Contato>();
    }
    
    @Override
    public void salvarContato(Contato contato){
        if(contato==null){
            throw new RuntimeException("Informe um contato valido");
        }
        
        if(listaContato.contains(contato)){
            throw new RuntimeException("Contato ja existente");
        }
        listaContato.add(contato);
    }
}

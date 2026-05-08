/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.ufes.testeview;

import br.ufes.testeview.presenter.IncluirContatoPresenter;
import br.ufes.testeview.repository.ContatoRepository;
import br.ufes.testeview.repository.IContratoRepository;
import br.ufes.testeview.view.IIncluirContatoView;
import br.ufes.testeview.view.IncluirContatoView;
import javax.swing.JFrame;

/**
 *
 * @author marcelo.v.gomes
 */
public class Principal {

    public static void main(String[] args) {
        IContratoRepository repository = new ContatoRepository();
        IIncluirContatoView view = new IncluirContatoView();
        
        
        IncluirContatoPresenter presenter = new IncluirContatoPresenter(view, repository);
        
        presenter.exibirTela();
        
        
        
    }
}

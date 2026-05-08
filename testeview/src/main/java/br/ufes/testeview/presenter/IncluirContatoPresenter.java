package br.ufes.testeview.presenter;

import br.ufes.testeview.model.Contato;
import br.ufes.testeview.view.IIncluirContatoView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import br.ufes.testeview.repository.IContratoRepository;
import java.awt.Component;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class IncluirContatoPresenter {
    private IIncluirContatoView view;
    private Contato contato;
    private IContratoRepository repository;
    
    public IncluirContatoPresenter(IIncluirContatoView view, IContratoRepository repository){
        this.view = view;
        this.repository = repository;
        configurarTela();
    }
    
    private void configurarTela(){
        view.setVisible(false);
        view.getBtnIncluir().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    salvar();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Falha: " + ex.getMessage());
                }
                
            }
        });
        
        view.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelar();
            }
        });
        
    }
    
    public void exibirTela(){
        view.setVisible(true);
    }
    
    private void salvar(){
        String nome = view.getTxtName().getText();
        String email = view.getTxtEmail().getText();
        
        if(nome.isBlank() || nome.isEmpty()){
            throw new RuntimeException("Forneça um nome válido");
        }
        
        if(email.isBlank() || email.isEmpty()){
            throw new RuntimeException("Forneça um email válido");
        }
        
        
        this.contato = new Contato(nome, email);
        repository.salvarContato(contato);
        
        JOptionPane.showMessageDialog(null, "Contato " + this.contato.getNome() + " salvo com sucesso!");
    }
    
    private void cancelar(){
        view.dispose();
    }
}

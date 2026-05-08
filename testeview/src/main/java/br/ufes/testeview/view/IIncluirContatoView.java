package br.ufes.testeview.view;

import javax.swing.JButton;
import javax.swing.JTextField;
public interface IIncluirContatoView {

    JButton getBtnCancelar();

    JButton getBtnIncluir();

    JTextField getTxtEmail();

    JTextField getTxtName();
    
    void dispose();

    void setVisible(boolean b);
    
}

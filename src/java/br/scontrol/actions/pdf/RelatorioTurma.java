
package br.scontrol.actions.pdf;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.TabelaDAO;
import java.io.FileOutputStream;
import java.io.IOException;
import com.lowagie.text.pdf.PdfWriter;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Danilo/Lore
 */

public class RelatorioTurma extends Action {

    public String execute(HttpServletResponse response, HttpServletRequest request) {

        setNextPage ("Controller.fwk?_action=/HTML/menuAdministrador/relatorios.jsp");
        geraPDF(request);
        request.getSession().setAttribute("action", this);
        return getNextPage();
    }

        private void geraPDF(HttpServletRequest request) {
        TabelaDAO tabela = new TabelaDAO();

        String caminho = request.getRealPath("RelatorioTurma.pdf");

        Document documento = new Document(PageSize.A4.rotate(), 30, 30, 30, 30);
        try {
            PdfWriter.getInstance(documento, new FileOutputStream(caminho));
            documento.open();

            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            Date date = new Date();
            String data = dateFormat.format(date);
            documento.add(new Paragraph("Relatório de Turmas"));
            documento.add(new Paragraph("Data: " + data));
            Paragraph p = new Paragraph("Some sample Text");
            documento.add(new Paragraph("__________________________________________________________"));

             String sql = "Select cod_turma, turma, sigla_turma "
                + " from Turmas ";

              ResultSet lista = null;
            try {
                lista = tabela.getDatabase().getInstance().createStatement().executeQuery(sql);
            } catch (SQLException ex) {
                Logger.getLogger(RelatorioTurma.class.getName()).log(Level.SEVERE, null, ex);
            }

            int contador = 0;
            try {
                while (lista.next()) {

                documento.add(new Paragraph("Código da Turma: " + lista.getInt("cod_turma")));
                documento.add(new Paragraph("Nome da Turma: " + lista.getString("turma")));
                documento.add(new Paragraph("Sigla da Turma: " + lista.getString("sigla_turma")));

                contador++;
                documento.add(new Paragraph("_______________________________________________________"));
            }
             } catch (SQLException ex) {
                Logger.getLogger(RelatorioTurma.class.getName()).log(Level.SEVERE, null, ex);
            }

            documento.add(new Paragraph("Total de Turmas Cadastradas : 0" + contador));

        } catch (DocumentException de) {
            System.err.println(de.getMessage());
        } catch (IOException ioe) {
            System.err.println(ioe.getMessage());
        }
        documento.close();
    }
} 
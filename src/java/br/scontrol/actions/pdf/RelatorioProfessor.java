
package br.scontrol.actions.pdf;

import br.scontrol.controller.Action;
import br.scontrol.model.dao.TabelaDAO;
import java.io.ByteArrayOutputStream;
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
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Danilo/Lore
 */

public class RelatorioProfessor extends Action {

    public String execute(HttpServletResponse response, HttpServletRequest request) {

        ByteArrayOutputStream pdf = new ByteArrayOutputStream();
        TabelaDAO tabela = new TabelaDAO();
        Document documento = new Document(PageSize.A4.rotate(), 30, 30, 30, 30);
        try {
            PdfWriter.getInstance(documento, pdf);
            documento.open();

            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            Date date = new Date();
            String data = dateFormat.format(date);
            documento.add(new Paragraph("Relatório de Professores"));
            documento.add(new Paragraph("Data: " + data));
            documento.add(new Paragraph("__________________________________________________________"));

             String sql = "Select cod_usuario, usuario, nome, matricula "
                + " from Usuarios where tipo = '2' ";

            ResultSet lista = tabela.getDatabase().getInstance().createStatement().executeQuery(sql);
            int contador = 0;
            while (lista.next()) {
                documento.add(new Paragraph("Código do Professor: " + lista.getInt("cod_usuario")));
                documento.add(new Paragraph("Nome de Usuário: " + lista.getString("usuario")));
                documento.add(new Paragraph("Nome do Professor: " + lista.getString("nome")));
                documento.add(new Paragraph("Matrícula: " + lista.getString("matricula")));

                contador++;
                documento.add(new Paragraph("_______________________________________________________"));
            }

            documento.add(new Paragraph("Total de Professores Cadastrados: " + contador));

            documento.close();
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=RelatorioProfessor.pdf");
            response.setContentLength(pdf.size());
            pdf.writeTo(response.getOutputStream());
            return null;
        } catch (DocumentException | SQLException | IOException ex) {
            throw new IllegalStateException("Não foi possível gerar o relatório.", ex);
        }
    }
}

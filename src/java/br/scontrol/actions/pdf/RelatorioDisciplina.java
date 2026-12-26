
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

public class RelatorioDisciplina extends Action {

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
            documento.add(new Paragraph("Relatório de Disciplinas"));
            documento.add(new Paragraph("Data: " + data));
            documento.add(new Paragraph("__________________________________________________________"));

             String sql = "Select cod_disciplina, disciplina, sigla "
                + " from Disciplinas ";

            ResultSet lista = tabela.getDatabase().getInstance().createStatement().executeQuery(sql);
            int contador = 0;
            while (lista.next()) {
                documento.add(new Paragraph("Código da Disciplina: " + lista.getInt("cod_disciplina")));
                documento.add(new Paragraph("Nome da Disciplina: " + lista.getString("disciplina")));
                documento.add(new Paragraph("Sigla da Disciplina: " + lista.getString("sigla")));

                contador++;
                documento.add(new Paragraph("_______________________________________________________"));
            }

            documento.add(new Paragraph("Total de Disciplinas Cadastradas: " + contador));

            documento.close();
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=RelatorioDisciplina.pdf");
            response.setContentLength(pdf.size());
            pdf.writeTo(response.getOutputStream());
            return null;
        } catch (DocumentException | SQLException | IOException ex) {
            throw new IllegalStateException("Não foi possível gerar o relatório.", ex);
        }
    }
}

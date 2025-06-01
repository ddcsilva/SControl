
package br.scontrol.actions.pdf;

import br.scontrol.controller.Action;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Danilo/Lore
 */
public class DownloadDisciplina extends Action {

    public String execute(HttpServletResponse response, HttpServletRequest request) {

        String caminho = request.getRealPath("RelatorioDisciplina.pdf");
        String nomeArquivo = "RelatorioDisciplina.pdf";

        setNextPage("Controller.fwk?_action=/HTML/menuAdministrador/relatorios.jsp");

        downloadArquivo(response, request, caminho, nomeArquivo);

        request.getSession().setAttribute("action", this);

        return getNextPage();
    }

    public void downloadArquivo(HttpServletResponse response, HttpServletRequest request, String caminho, String nomeArquivo) {
        try {

            File file = new File(caminho);
            int length = 0;
            ServletOutputStream op = response.getOutputStream();

            response.setContentType("application/octet-stream");
            response.setContentLength((int) file.length());
            response.setHeader("Content-Disposition", "attachment; filename=\" " + nomeArquivo + "\"");

            byte[] bbuf = new byte[30000];
            DataInputStream in = new DataInputStream(new FileInputStream(file));

            while ((in != null) && ((length = in.read(bbuf)) != -1)) {
                op.write(bbuf, 0, length);
            }

            in.close();
            op.flush();
            op.close();

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}

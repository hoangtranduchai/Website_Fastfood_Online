package controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/image")
public class ImageServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            sendPlaceholderSvg(resp);
            return;
        }

        // Chong Path Traversal (chi lay dung ten file, khong cho ../ )
        String safeName = Paths.get(name.trim()).getFileName().toString();

        // Uu tien 1: Tim trong thu muc upload ben ngoai Eclipse (user.home/fastfood_uploads)
        File uploadDir = new File(System.getProperty("user.home"), "fastfood_uploads");
        File imageFile = new File(uploadDir, safeName);

        // Uu tien 2: Fallback ve anh mau trong WebContent/images/
        if (!imageFile.exists() || !imageFile.isFile()) {
            String fallbackPath = getServletContext().getRealPath("/images");
            if (fallbackPath != null) {
                imageFile = new File(fallbackPath, safeName);
            }
        }

        // Uu tien 3: Neu chua co anh mau, tra anh SVG du phong de giao dien khong vo
        if (!imageFile.exists() || !imageFile.isFile()) {
            sendPlaceholderSvg(resp);
            return;
        }

        String mimeType = getServletContext().getMimeType(imageFile.getName());
        if (mimeType == null) {
            mimeType = "image/jpeg";
        }
        resp.setContentType(mimeType);
        resp.setContentLengthLong(imageFile.length());

        FileInputStream fis = null;
        OutputStream os = null;
        try {
            fis = new FileInputStream(imageFile);
            os = resp.getOutputStream();
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
        } finally {
            if (fis != null) {
                fis.close();
            }
        }
    }

    private void sendPlaceholderSvg(HttpServletResponse resp) throws IOException {
        resp.setContentType("image/svg+xml; charset=UTF-8");
        String svg = "<svg xmlns='http://www.w3.org/2000/svg' width='400' height='260' viewBox='0 0 400 260'>"
                + "<rect width='400' height='260' fill='#fbe9e7'/>"
                + "<text x='50%' y='50%' dominant-baseline='middle' text-anchor='middle' "
                + "fill='#d32f2f' font-family='Segoe UI, Arial' font-size='22' font-weight='bold'>FastFood DUT</text>"
                + "</svg>";
        resp.getOutputStream().write(svg.getBytes(StandardCharsets.UTF_8));
    }
}
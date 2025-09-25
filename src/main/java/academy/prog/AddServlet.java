package academy.prog;

import jakarta.servlet.http.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class AddServlet extends HttpServlet {

    private MessageList msgList = MessageList.getInstance();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        byte[] buf = requestBodyToArray(req); // json
        String bufStr = new String(buf, StandardCharsets.UTF_8);

        Message msg = Message.fromJSON(bufStr);
        if (msg != null && msg.getText() != null && !msg.getText().isEmpty() && msg.getFrom() != null && !msg.getFrom().trim().isEmpty()) {
            msgList.add(msg);
            resp.setStatus(HttpServletResponse.SC_OK); //200
        } else {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST); // 400
        }
    }


    private byte[] requestBodyToArray(HttpServletRequest req) throws IOException {
        try (InputStream is = req.getInputStream();
             ByteArrayOutputStream bos = new ByteArrayOutputStream()) {

            byte[] buf = new byte[10240];
            int r;

            while ((r = is.read(buf)) != -1) {
                bos.write(buf, 0, r);
            }

            return bos.toByteArray();
        }
    }
}
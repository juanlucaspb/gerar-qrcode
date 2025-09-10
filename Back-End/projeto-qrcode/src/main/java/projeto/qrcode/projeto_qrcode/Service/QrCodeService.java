package projeto.qrcode.projeto_qrcode.Service;


import com.google.zxing.WriterException;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public interface QrCodeService {

    String gerarQrCode(String clientInput) throws WriterException, IOException;

}

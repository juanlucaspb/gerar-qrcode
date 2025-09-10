package projeto.qrcode.projeto_qrcode.Service.impl;

import org.springframework.stereotype.Service;
import projeto.qrcode.projeto_qrcode.Service.QrCodeService;


import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

@Service
public class QrCodeServiceImpl implements QrCodeService {
    @Override
    public String gerarQrCode(String clientInput) throws WriterException, IOException {
        String getClientInput = clientInput;
        int largura = 300;
        int altura = 300;

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(getClientInput, BarcodeFormat.QR_CODE, largura,altura);

        ByteArrayOutputStream pngOutPotStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix,"PNG",pngOutPotStream);
        byte[] pngData = pngOutPotStream.toByteArray();

        String base64 = Base64.getEncoder().encodeToString(pngData);

        return base64;
    }
}

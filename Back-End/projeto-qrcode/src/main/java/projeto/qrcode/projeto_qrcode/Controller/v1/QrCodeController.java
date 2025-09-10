package projeto.qrcode.projeto_qrcode.Controller.v1;

import com.google.zxing.WriterException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import projeto.qrcode.projeto_qrcode.Model.QrCode;
import projeto.qrcode.projeto_qrcode.Service.QrCodeService;

import java.io.IOException;

@RestController
@RequestMapping("/api/qrcode")
@Tag(name = "QR Code", description = "Gerador de QR Code")
public class QrCodeController {

    private final QrCodeService qrCodeService;
    public QrCodeController(QrCodeService qrCodeService){
        this.qrCodeService = qrCodeService;
    }

    @PostMapping("/gerar")
    @Operation(summary = "Gerar QR Code em Base64", description = "Recebe um texto ou link e retorna a imagem em Base64")
    public ResponseEntity<String> gerarQrCode(@RequestBody QrCode qrCodeRequest){
        try{
            String base64 = qrCodeService.gerarQrCode(qrCodeRequest.getClientInput());
            return ResponseEntity.ok(base64);
        } catch (WriterException | IOException e) {
            return ResponseEntity.status(500).body("Erro ao gerar QR Code: " + e.getMessage());
        }
    }
}

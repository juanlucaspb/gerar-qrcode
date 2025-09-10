import api from "../api/api";

export class QRCodeService {
  static generateQRCode(clientInput: string) {
    return api.post('/gerar',{ clientInput});
  }
}

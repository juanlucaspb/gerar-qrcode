import { useState } from "react";
import { Container, Paper, Typography, TextField, Button, Box, Alert, Snackbar } from '@mui/material';
import { QRCodeService } from "../services/QrCode";

function QrCode() {
  const [text, setText] = useState('');
  const [qrCode, setQrCode] = useState<string>();
  const [openAlert, setOpenAlert] = useState(false);

  const handleGenerate = () => {
    if (!text) return; 

    QRCodeService.generateQRCode(text)
      .then(response => {
        setQrCode(response.data); 
        setOpenAlert(true); 
      })
      .catch(error => {
        console.error('Erro ao gerar QR Code:', error);
      });
  };

  const handleCloseAlert = (_event?: React.SyntheticEvent | Event, reason?: string) => {
    if (reason === 'clickaway') return;
    setOpenAlert(false);
  };

  return (
    <Container maxWidth="xs"> 
      <Paper sx={{ p: 4, mt: 8, textAlign: 'center', borderRadius: 3, boxShadow: 4 }}>
        <Typography variant="h5" gutterBottom>Gerador de QR Code</Typography>

        <TextField 
          label="Texto para gerar o QR Code" 
          variant="outlined"
          fullWidth
          margin="normal"
          value={text}
          onChange={e => setText(e.target.value)}
        />

        <Button
          fullWidth
          variant="contained"
          color="primary"
          sx={{ mt: 2 }}
          onClick={handleGenerate}
        >
          Gerar QR Code
        </Button>

        <Box sx={{ mt: 4, display: 'flex', justifyContent: 'center', flexDirection: 'column', alignItems: 'center' }}>
          {qrCode ? (
            <div>
            <a href={`data:image/png;base64,${qrCode}`} download="qrcode.png">
              <img
                src={`data:image/png;base64,${qrCode}`}
                alt="QR Code"
                style={{
                  width: "300px",
                  height: "300px",
                  borderRadius: 8,
                  boxShadow: "0 4px 10px rgba(0,0,0,0.2)",
                  cursor: "pointer",
                }}
              />
            </a>
            <Typography variant="body2" color="textSecondary" sx={{ mt: 2 }}>
              Clique no QR code para baixar.
            </Typography>
            </div>
        
          ) : (
            <Typography variant="body2" color="textSecondary" sx={{ mt: 2 }}>
              Nenhum QR Code gerado ainda. Digite algo e clique em "Gerar QR Code".
            </Typography>
          )}
        </Box>

        <Snackbar
          open={openAlert}
          autoHideDuration={3000}
          onClose={handleCloseAlert}
          anchorOrigin={{ vertical: 'top', horizontal: 'center' }}
        >
          <Alert onClose={handleCloseAlert} severity="success" sx={{ width: '100%' }}>
            QR Code gerado com sucesso!
          </Alert>
        </Snackbar>
      </Paper>
    </Container>
  );
}

export default QrCode;

package uece.heranca_colecoes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Mensagem {
    private final Pessoa destinatario;
    private final String texto;
    private final LocalDateTime dataEnvio;

    public Mensagem(Pessoa destinatario, String texto) {
        this.destinatario = destinatario;
        this.texto = texto;
        this.dataEnvio = LocalDateTime.now();
    }

    public Pessoa getDestinatario() { return destinatario; }
    public String getTexto() { return texto; }
    public LocalDateTime getDataEnvio() { return dataEnvio; }

    public String formatar() {
        String hora = dataEnvio.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        return String.format("[%s] Para %s: %s", hora, destinatario.getNome(), texto);
    }
}

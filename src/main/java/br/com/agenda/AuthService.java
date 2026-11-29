package br.com.agenda;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;

public final class AuthService {

    private AuthService() { }

    public static String gerarHash(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("O valor para hash não pode ser nulo.");
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritmo SHA-256 não disponível.", e);
        }
    }

    public static boolean cadastrarUsuario(String nome, String email, String senha, String palavraSeguranca) throws SQLException {
        DatabaseConnection.inicializarBanco();

        String nomeLimpo = nome != null ? nome.trim() : "";
        String emailLimpo = email != null ? email.trim().toLowerCase() : "";
        String palavraLimpa = palavraSeguranca != null ? palavraSeguranca.trim().toLowerCase() : "";

        if (nomeLimpo.isEmpty() || emailLimpo.isEmpty() || senha == null || senha.isEmpty() || palavraLimpa.isEmpty()) {
            return false;
        }

        if (DatabaseConnection.buscarUsuarioPorEmail(emailLimpo) != null) {
            return false;
        }

        String senhaHash = gerarHash(senha);
        String palavraHash = gerarHash(palavraLimpa);

        DatabaseConnection.inserirUsuario(nomeLimpo, emailLimpo, senhaHash, palavraHash);
        return true;
    }

    public static Usuario autenticar(String email, String senha) throws SQLException {
        DatabaseConnection.inicializarBanco();

        String emailLimpo = email != null ? email.trim().toLowerCase() : "";
        if (emailLimpo.isEmpty() || senha == null || senha.isEmpty()) {
            return null;
        }

        Usuario usuario = DatabaseConnection.buscarUsuarioPorEmail(emailLimpo);
        if (usuario == null) {
            return null;
        }

        String senhaHashDigitada = gerarHash(senha);
        if (senhaHashDigitada.equals(usuario.getSenha())) {
            return usuario;
        }

        return null;
    }

    public static boolean resetarSenha(String email, String palavraSeguranca, String novaSenha) throws SQLException {
        DatabaseConnection.inicializarBanco();

        String emailLimpo = email != null ? email.trim().toLowerCase() : "";
        String palavraLimpa = palavraSeguranca != null ? palavraSeguranca.trim().toLowerCase() : "";

        if (emailLimpo.isEmpty() || palavraLimpa.isEmpty() || novaSenha == null || novaSenha.isEmpty()) {
            return false;
        }

        Usuario usuario = DatabaseConnection.buscarUsuarioPorEmail(emailLimpo);
        if (usuario == null || usuario.getPalavraSeguranca() == null || usuario.getPalavraSeguranca().isEmpty()) {
            return false;
        }

        String palavraHashDigitada = gerarHash(palavraLimpa);
        if (!palavraHashDigitada.equals(usuario.getPalavraSeguranca())) {
            return false;
        }

        String novaSenhaHash = gerarHash(novaSenha);
        DatabaseConnection.atualizarSenhaUsuario(emailLimpo, novaSenhaHash);
        return true;
    }
}

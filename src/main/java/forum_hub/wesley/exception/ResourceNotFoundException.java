package forum_hub.wesley.exception;

/**
 * Exceção customizada para ser lançada quando um recurso não é encontrado no
 * banco.
 * Ex: buscar um Usuário ou Tópico por um ID que não existe.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
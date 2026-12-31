package com.platinum.backend.shared;

import java.io.InputStream;
import java.util.Arrays;

import javax.imageio.ImageIO;

import org.springframework.web.multipart.MultipartFile;

public class ImageValidator {

    private static final long MAX_BYTES = 500L * 1024;

    private static final String[] ALLOWED_TYPES = {"image/png", "image/jpeg", "image/webp"};

    public static Result<Void> isValidImage(MultipartFile file) {
        if(file == null || file.isEmpty())
            return Result.failure("Imagem não recebida");
        if (Arrays.stream(ALLOWED_TYPES).noneMatch(type -> type.equalsIgnoreCase(file.getContentType())))
            return Result.failure("Arquivo inválido. Cheque o tipo do arquivo e tipos de imagem permitidos");
        if(file.getSize() > MAX_BYTES)
            return Result.failure("Tamanho maximo de imagem excedido");
        return Result.success(null);
    }

    public static Result<Void> isValidImageLength(MultipartFile file,int witdh, int height) throws Exception {
        var firstCheck = isValidImage(file);
        if(firstCheck.isFailure())
            return Result.failure(firstCheck.getErrorMsg());
        try (InputStream in = file.getInputStream()) {
            var image = ImageIO.read(in);
            if (image == null)
                return Result.failure("formato de imagem corrompido ou não suportado");
            if(image.getWidth() != witdh)
                return Result.failure("Largura da imagem incorreta");
            if(image.getHeight() != height)
                return Result.failure("Altura da imagem incorreta");
            return Result.success(null);
        }
    }
}

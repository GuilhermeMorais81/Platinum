package com.platinum.backend.shared;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

public class HttpHeaderHandler {
    public static HttpHeaders defGameImgHeader(int id) {
        var headers = new HttpHeaders();
        headers.setContentType(MediaType.valueOf("image/webp"));
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"image_" + id + ".webp\"");
        return headers;
    }
}

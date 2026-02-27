package com.hostman.core.entity;

import java.util.Map;
import java.util.HashMap;

public class HttpRequest {
    private Long id;
    private String url;
    private String method;
    private String body;
    private Map<String, String> headers;

    public HttpRequest() {
        this.headers = new HashMap<>();
    }


    public HttpRequest(Long id, String url, String method, String body) {
        this.id = id;
        this.url = url;
        this.method = method;
        this.body = body;
        this.headers = new HashMap<>();
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public Map<String, String> getHeaders() { return headers; }
    public void setHeaders(Map<String, String> headers) { this.headers = headers; }
}
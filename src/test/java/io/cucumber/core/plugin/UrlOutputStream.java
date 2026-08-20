package io.cucumber.core.plugin;

import io.cucumber.core.options.CurlOption;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

class UrlOutputStream extends OutputStream {
    private final HttpURLConnection connection;

    UrlOutputStream(CurlOption option, String method) throws IOException {
        // Usar getUri() en lugar de getUrl()
        URL url = option.getUri().toURL();

        this.connection = (HttpURLConnection) url.openConnection();
        this.connection.setDoOutput(true);
        this.connection.setRequestMethod(method == null ? "POST" : method);
    }

    @Override
    public void write(int b) throws IOException {
        connection.getOutputStream().write(b);
    }

    @Override
    public void close() throws IOException {
        connection.getOutputStream().close();
        connection.disconnect();
    }
}

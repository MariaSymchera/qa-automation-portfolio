package portfolio.web;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public final class LinkHealthChecker {
    public static final class Result {
        public final URI finalUri;
        public final String method;
        public final Integer status;
        public final String transportError;
        private Result(URI uri, String method, Integer status, String error) {
            this.finalUri = uri; this.method = method;
            this.status = status; this.transportError = error;
        }
    }
    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .followRedirects(HttpClient.Redirect.NORMAL).build();

    public Result inspect(URI uri) throws InterruptedException {
        if (uri == null || !("https".equalsIgnoreCase(uri.getScheme())
                || "http".equalsIgnoreCase(uri.getScheme()))
                || uri.getHost() == null || uri.getUserInfo() != null) {
            throw new IllegalArgumentException("An HTTP(S) URI without embedded credentials is required");
        }
        String method = "HEAD";
        try {
            HttpResponse<Void> response = send(uri, method);
            if (response.statusCode() == 405 || response.statusCode() == 501) {
                method = "GET";
                response = send(uri, method);
            }
            return new Result(response.uri(), method, response.statusCode(), null);
        } catch (IOException e) {
            // Keep the exception type; raw messages may contain sensitive URLs.
            return new Result(uri, method, null, e.getClass().getSimpleName());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw e;
        }
    }
    private HttpResponse<Void> send(URI uri, String method)
            throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(10))
                .method(method, HttpRequest.BodyPublishers.noBody()).build();
        return client.send(request, HttpResponse.BodyHandlers.discarding());
    }
}

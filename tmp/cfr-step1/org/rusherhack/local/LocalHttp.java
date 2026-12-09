/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.local;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.Authenticator;
import java.net.CookieHandler;
import java.net.ProxySelector;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.WebSocket;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Flow;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import org.rusherhack.local.LocalResources;

public final class LocalHttp
extends HttpClient {
    public static final LocalHttp INSTANCE = new LocalHttp();

    public static HttpClient client() {
        return INSTANCE;
    }

    public static HttpClient.Builder builder() {
        return new Builder();
    }

    public static <T> HttpResponse<T> get(URI uRI, HttpResponse.BodyHandler<T> bodyHandler) throws IOException, InterruptedException {
        return LocalHttp.read(HttpRequest.newBuilder(uRI).GET().build(), bodyHandler);
    }

    public static <T> HttpResponse<T> post(URI uRI, HttpRequest.BodyPublisher bodyPublisher, HttpResponse.BodyHandler<T> bodyHandler) throws IOException {
        throw new IOException("Remote services are disabled");
    }

    public static <T> HttpResponse<T> read(final HttpRequest httpRequest, HttpResponse.BodyHandler<T> bodyHandler) throws IOException, InterruptedException {
        T t;
        byte[] byArray;
        if (!httpRequest.method().equals("GET")) {
            throw new IOException("Remote services are disabled");
        }
        String string3 = httpRequest.uri().getPath();
        String string4 = LocalResources.find(string3);
        if (string4 == null) {
            throw new IOException("Resource is not included in the bundle");
        }
        Object object = LocalHttp.class.getResourceAsStream("/local-resources/" + string4);
        try {
            if (object == null) {
                throw new FileNotFoundException("Missing bundled resource: " + string4);
            }
            byArray = ((InputStream)object).readAllBytes();
        }
        catch (Throwable throwable) {
            if (object != null) {
                try {
                    ((InputStream)object).close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
            }
            throw throwable;
        }
        ((InputStream)object).close();
        object = HttpHeaders.of(Map.of("content-length", List.of(Integer.toString(byArray.length))), (string, string2) -> true);
        HttpResponse.ResponseInfo responseInfo = new HttpResponse.ResponseInfo((HttpHeaders)object){
            public final /* synthetic */ HttpHeaders val$headers;
            {
                this.val$headers = httpHeaders;
            }

            @Override
            public int statusCode() {
                return 200;
            }

            @Override
            public HttpHeaders headers() {
                return this.val$headers;
            }

            @Override
            public HttpClient.Version version() {
                return HttpClient.Version.HTTP_1_1;
            }
        };
        HttpResponse.BodySubscriber<List<ByteBuffer>> bodySubscriber = bodyHandler.apply(responseInfo);
        bodySubscriber.onSubscribe(new Flow.Subscription(){

            @Override
            public void request(long l) {
            }

            @Override
            public void cancel() {
            }
        });
        bodySubscriber.onNext(List.of(ByteBuffer.wrap(byArray)));
        bodySubscriber.onComplete();
        try {
            t = bodySubscriber.getBody().toCompletableFuture().get();
        }
        catch (ExecutionException executionException) {
            throw new IOException("Could not read bundled resource", executionException.getCause());
        }
        T t2 = t;
        return new HttpResponse((HttpHeaders)object, t2){
            public final /* synthetic */ HttpHeaders val$headers;
            public final /* synthetic */ Object val$result;
            {
                this.val$headers = httpHeaders;
                this.val$result = object;
            }

            @Override
            public int statusCode() {
                return 200;
            }

            @Override
            public HttpRequest request() {
                return httpRequest;
            }

            public Optional previousResponse() {
                return Optional.empty();
            }

            @Override
            public HttpHeaders headers() {
                return this.val$headers;
            }

            public Object body() {
                return this.val$result;
            }

            @Override
            public Optional<SSLSession> sslSession() {
                return Optional.empty();
            }

            @Override
            public URI uri() {
                return httpRequest.uri();
            }

            @Override
            public HttpClient.Version version() {
                return HttpClient.Version.HTTP_1_1;
            }
        };
    }

    @Override
    public <T> HttpResponse<T> send(HttpRequest httpRequest, HttpResponse.BodyHandler<T> bodyHandler) throws IOException, InterruptedException {
        return LocalHttp.read(httpRequest, bodyHandler);
    }

    @Override
    public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest httpRequest, HttpResponse.BodyHandler<T> bodyHandler) {
        try {
            return CompletableFuture.completedFuture(LocalHttp.read(httpRequest, bodyHandler));
        }
        catch (Exception exception) {
            return CompletableFuture.failedFuture(exception);
        }
    }

    @Override
    public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest httpRequest, HttpResponse.BodyHandler<T> bodyHandler, HttpResponse.PushPromiseHandler<T> pushPromiseHandler) {
        return this.sendAsync(httpRequest, bodyHandler);
    }

    @Override
    public WebSocket.Builder newWebSocketBuilder() {
        throw new UnsupportedOperationException("Remote services are disabled");
    }

    @Override
    public Optional<CookieHandler> cookieHandler() {
        return Optional.empty();
    }

    @Override
    public Optional<Duration> connectTimeout() {
        return Optional.empty();
    }

    @Override
    public HttpClient.Redirect followRedirects() {
        return HttpClient.Redirect.NEVER;
    }

    @Override
    public Optional<ProxySelector> proxy() {
        return Optional.empty();
    }

    @Override
    public SSLContext sslContext() {
        try {
            return SSLContext.getDefault();
        }
        catch (Exception exception) {
            throw new IllegalStateException(exception);
        }
    }

    @Override
    public SSLParameters sslParameters() {
        return new SSLParameters();
    }

    @Override
    public Optional<Authenticator> authenticator() {
        return Optional.empty();
    }

    @Override
    public HttpClient.Version version() {
        return HttpClient.Version.HTTP_1_1;
    }

    @Override
    public Optional<Executor> executor() {
        return Optional.empty();
    }

    private static final class Builder
    implements HttpClient.Builder {
        @Override
        public Builder cookieHandler(CookieHandler cookieHandler) {
            return this;
        }

        @Override
        public Builder connectTimeout(Duration duration) {
            return this;
        }

        @Override
        public Builder sslContext(SSLContext sSLContext) {
            return this;
        }

        @Override
        public Builder sslParameters(SSLParameters sSLParameters) {
            return this;
        }

        @Override
        public Builder executor(Executor executor) {
            return this;
        }

        @Override
        public Builder followRedirects(HttpClient.Redirect redirect) {
            return this;
        }

        @Override
        public Builder version(HttpClient.Version version) {
            return this;
        }

        @Override
        public Builder priority(int n) {
            return this;
        }

        @Override
        public Builder proxy(ProxySelector proxySelector) {
            return this;
        }

        @Override
        public Builder authenticator(Authenticator authenticator) {
            return this;
        }

        @Override
        public HttpClient build() {
            return INSTANCE;
        }
    }
}


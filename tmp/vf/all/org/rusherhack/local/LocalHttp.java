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
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpClient.Version;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodySubscriber;
import java.net.http.HttpResponse.PushPromiseHandler;
import java.net.http.HttpResponse.ResponseInfo;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Flow.Subscription;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;

public final class LocalHttp extends HttpClient {
   private static final LocalHttp INSTANCE = new LocalHttp();

   public static HttpClient client() {
      return INSTANCE;
   }

   public static java.net.http.HttpClient.Builder builder() {
      return new LocalHttp.Builder();
   }

   public static <T> HttpResponse<T> get(URI var0, BodyHandler<T> var1) throws IOException, InterruptedException {
      return read(HttpRequest.newBuilder(var0).GET().build(), var1);
   }

   public static <T> HttpResponse<T> post(URI var0, BodyPublisher var1, BodyHandler<T> var2) throws IOException {
      throw new IOException("Remote services are disabled");
   }

   public static <T> HttpResponse<T> read(final HttpRequest var0, BodyHandler<T> var1) throws IOException, InterruptedException {
      if (!var0.method().equals("GET")) {
         throw new IOException("Remote services are disabled");
      } else {
         String var2 = var0.uri().getPath();
         String var3 = LocalResources.find(var2);
         if (var3 == null) {
            throw new IOException("Resource is not included in the bundle");
         } else {
            byte[] var4;
            try (InputStream var5 = LocalHttp.class.getResourceAsStream("/local-resources/" + var3)) {
               if (var5 == null) {
                  throw new FileNotFoundException("Missing bundled resource: " + var3);
               }

               var4 = var5.readAllBytes();
            }

            final HttpHeaders var13 = HttpHeaders.of(Map.of("content-length", List.of(Integer.toString(var4.length))), (var0x, var1x) -> true);
            ResponseInfo var6 = new ResponseInfo() {
               @Override
               public int statusCode() {
                  return 200;
               }

               @Override
               public HttpHeaders headers() {
                  return var13;
               }

               @Override
               public Version version() {
                  return Version.HTTP_1_1;
               }
            };
            BodySubscriber var7 = var1.apply(var6);
            var7.onSubscribe(new Subscription() {
               @Override
               public void request(long var1) {
               }

               @Override
               public void cancel() {
               }
            });
            var7.onNext(List.of(ByteBuffer.wrap(var4)));
            var7.onComplete();

            final Object var8;
            try {
               var8 = var7.getBody().toCompletableFuture().get();
            } catch (ExecutionException var11) {
               throw new IOException("Could not read bundled resource", var11.getCause());
            }

            return new HttpResponse<T>() {
               @Override
               public int statusCode() {
                  return 200;
               }

               @Override
               public HttpRequest request() {
                  return var0;
               }

               @Override
               public Optional<HttpResponse<T>> previousResponse() {
                  return Optional.empty();
               }

               @Override
               public HttpHeaders headers() {
                  return var13;
               }

               @Override
               public T body() {
                  return (T)var8;
               }

               @Override
               public Optional<SSLSession> sslSession() {
                  return Optional.empty();
               }

               @Override
               public URI uri() {
                  return var0.uri();
               }

               @Override
               public Version version() {
                  return Version.HTTP_1_1;
               }
            };
         }
      }
   }

   @Override
   public <T> HttpResponse<T> send(HttpRequest var1, BodyHandler<T> var2) throws IOException, InterruptedException {
      return read(var1, var2);
   }

   @Override
   public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest var1, BodyHandler<T> var2) {
      try {
         return CompletableFuture.completedFuture(read(var1, var2));
      } catch (Exception var4) {
         return CompletableFuture.failedFuture(var4);
      }
   }

   @Override
   public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest var1, BodyHandler<T> var2, PushPromiseHandler<T> var3) {
      return this.sendAsync(var1, var2);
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
   public Redirect followRedirects() {
      return Redirect.NEVER;
   }

   @Override
   public Optional<ProxySelector> proxy() {
      return Optional.empty();
   }

   @Override
   public SSLContext sslContext() {
      try {
         return SSLContext.getDefault();
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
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
   public Version version() {
      return Version.HTTP_1_1;
   }

   @Override
   public Optional<Executor> executor() {
      return Optional.empty();
   }

   private static final class Builder implements java.net.http.HttpClient.Builder {
      public LocalHttp.Builder cookieHandler(CookieHandler var1) {
         return this;
      }

      public LocalHttp.Builder connectTimeout(Duration var1) {
         return this;
      }

      public LocalHttp.Builder sslContext(SSLContext var1) {
         return this;
      }

      public LocalHttp.Builder sslParameters(SSLParameters var1) {
         return this;
      }

      public LocalHttp.Builder executor(Executor var1) {
         return this;
      }

      public LocalHttp.Builder followRedirects(Redirect var1) {
         return this;
      }

      public LocalHttp.Builder version(Version var1) {
         return this;
      }

      public LocalHttp.Builder priority(int var1) {
         return this;
      }

      public LocalHttp.Builder proxy(ProxySelector var1) {
         return this;
      }

      public LocalHttp.Builder authenticator(Authenticator var1) {
         return this;
      }

      @Override
      public HttpClient build() {
         return LocalHttp.INSTANCE;
      }
   }
}

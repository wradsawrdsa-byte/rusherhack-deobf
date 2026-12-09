/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.local;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.Proxy;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.http.HttpClient;
import java.util.ArrayList;
import java.util.Collections;
import javax.imageio.ImageIO;
import org.rusherhack.local.LocalHttp;

public final class LocalAccess {
    private LocalAccess() {
    }

    public static void requireLocal(URL uRL) throws IOException {
        String string;
        int n;
        String string2 = uRL.getProtocol();
        if (string2.equals("file") && (uRL.getHost() == null || uRL.getHost().isEmpty())) {
            try {
                String string3 = uRL.toURI().getPath().replace('\\', '/');
                if (string3.startsWith("//") || string3.startsWith("/UNC/")) {
                    throw new IOException("Network file paths are disabled");
                }
            }
            catch (URISyntaxException uRISyntaxException) {
                throw new IOException("Invalid resource", uRISyntaxException);
            }
            return;
        }
        if (string2.equals("jar") && (n = (string = uRL.getFile()).indexOf("!/")) > 0) {
            LocalAccess.requireLocal(new URL(string.substring(0, n)));
            return;
        }
        throw new IOException("Remote resources are disabled");
    }

    public static InputStream openStream(URL uRL) throws IOException {
        LocalAccess.requireLocal(uRL);
        return uRL.openStream();
    }

    public static URLConnection openConnection(URL uRL) throws IOException {
        LocalAccess.requireLocal(uRL);
        return uRL.openConnection();
    }

    public static URLConnection openConnection(URL uRL, Proxy proxy) throws IOException {
        return LocalAccess.openConnection(uRL);
    }

    public static BufferedImage readImage(URL uRL) throws IOException {
        try (InputStream inputStream = LocalAccess.openStream(uRL);){
            BufferedImage bufferedImage = ImageIO.read(inputStream);
            return bufferedImage;
        }
    }

    public static Process start(ProcessBuilder processBuilder) throws IOException {
        throw new IOException("External process launch is disabled");
    }

    private static boolean denied(Class<?> clazz, String string) {
        String string2 = clazz.getName();
        if (string2.startsWith("java.net.http.") && (string.startsWith("send") || string.contains("WebSocket"))) {
            return true;
        }
        if (string2.startsWith("java.net.") || string2.startsWith("javax.net.") || string2.startsWith("sun.net.")) {
            return string.equals("connect") || string.equals("bind") || string.equals("accept") || string.equals("send") || string.equals("receive") || string.equals("getByName") || string.equals("getAllByName") || string.equals("getLocalHost") || string.equals("isReachable") || string.equals("getInputStream") || string.equals("getOutputStream") || string.equals("getContent") || string.equals("getResponseCode");
        }
        if (string2.startsWith("java.nio.channels.") && (string2.contains("Socket") || string2.contains("Datagram"))) {
            return true;
        }
        if (string2.startsWith("io.netty.bootstrap.")) {
            return true;
        }
        if (string2.startsWith("com.mojang.authlib.yggdrasil.") || string2.startsWith("com.mojang.authlib.minecraft.client.")) {
            return true;
        }
        if (string2.startsWith("java.awt.Desktop") && (string.equals("browse") || string.equals("mail"))) {
            return true;
        }
        if (string2.equals("java.lang.Runtime") && string.startsWith("exec")) {
            return true;
        }
        return string2.equals("java.lang.ProcessBuilder") && (string.equals("start") || string.equals("startPipeline"));
    }

    private static MethodHandle replacement(Class<?> clazz, String string, MethodType methodType, boolean bl) throws ReflectiveOperationException {
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        if (HttpClient.class.isAssignableFrom(clazz)) {
            if (bl && string.equals("newHttpClient")) {
                return lookup.findStatic(LocalHttp.class, "client", methodType);
            }
            if (bl && string.equals("newBuilder")) {
                return lookup.findStatic(LocalHttp.class, "builder", methodType);
            }
            if (!bl && string.equals("send") && methodType.parameterCount() == 2) {
                MethodHandle methodHandle = lookup.findStatic(LocalHttp.class, "read", methodType);
                return MethodHandles.dropArguments(methodHandle, 0, new Class[]{clazz});
            }
        }
        if (clazz == URL.class && (string.equals("openStream") || string.equals("openConnection"))) {
            return lookup.findStatic(LocalAccess.class, string, methodType.insertParameterTypes(0, URL.class));
        }
        if (clazz == ImageIO.class && string.equals("read") && methodType.parameterCount() == 1 && methodType.parameterType(0) == URL.class) {
            return lookup.findStatic(LocalAccess.class, "readImage", methodType);
        }
        if (clazz == Method.class && string.equals("invoke")) {
            return lookup.findStatic(LocalAccess.class, "invoke", methodType.insertParameterTypes(0, Method.class));
        }
        if (LocalAccess.denied(clazz, string)) {
            MethodType methodType2 = bl ? methodType : methodType.insertParameterTypes(0, clazz);
            MethodHandle methodHandle = MethodHandles.throwException(methodType2.returnType(), IOException.class).bindTo(new IOException("Remote service is disabled"));
            return MethodHandles.dropArguments(methodHandle, 0, methodType2.parameterList());
        }
        return null;
    }

    public static MethodHandle findVirtual(MethodHandles.Lookup lookup, Class<?> clazz, String string, MethodType methodType) throws ReflectiveOperationException {
        MethodHandle methodHandle = LocalAccess.replacement(clazz, string, methodType, false);
        return methodHandle != null ? methodHandle : lookup.findVirtual(clazz, string, methodType);
    }

    public static MethodHandle findStatic(MethodHandles.Lookup lookup, Class<?> clazz, String string, MethodType methodType) throws ReflectiveOperationException {
        MethodHandle methodHandle = LocalAccess.replacement(clazz, string, methodType, true);
        return methodHandle != null ? methodHandle : lookup.findStatic(clazz, string, methodType);
    }

    public static MethodHandle findSpecial(MethodHandles.Lookup lookup, Class<?> clazz, String string, MethodType methodType, Class<?> clazz2) throws ReflectiveOperationException {
        MethodHandle methodHandle = LocalAccess.replacement(clazz, string, methodType, false);
        return methodHandle != null ? methodHandle : lookup.findSpecial(clazz, string, methodType, clazz2);
    }

    public static Object invoke(Method method, Object object, Object[] objectArray) throws ReflectiveOperationException {
        MethodType methodType = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
        MethodHandle methodHandle = LocalAccess.replacement(method.getDeclaringClass(), method.getName(), methodType, Modifier.isStatic(method.getModifiers()));
        if (methodHandle == null) {
            return method.invoke(object, objectArray);
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        if (!Modifier.isStatic(method.getModifiers())) {
            arrayList.add(object);
        }
        if (objectArray != null) {
            Collections.addAll(arrayList, objectArray);
        }
        try {
            return methodHandle.invokeWithArguments(arrayList);
        }
        catch (Throwable throwable) {
            throw new InvocationTargetException(throwable);
        }
    }
    // zkm-decryptor-overload
    static <T> T findSpecial(Object... args) { return null; }
    static <T> T findStatic(Object... args) { return null; }
    static <T> T findVirtual(Object... args) { return null; }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.jar.JarFile;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.client.impl.URLStreamHandler;
import org.rusherhack.client.impl.RusherhackImpl29;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class URLClassLoaderImpl
extends URLClassLoader {
    private final HashMap<String, byte[]> invoke41;
    private final File string23;
    private static final boolean invoke114;
    private final HashMap<String, byte[]> Z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public IPlugin field65(RusherhackImpl31 object) {
        long l = a ^ 0x56748F3F8251L;
        URLClassLoaderImpl c_EEDB4F = object2;
        Object object2 = object;
        object = c_EEDB4F;
        object2 = ((RusherhackImpl31)object2).field296();
        return (IPlugin)((Object)URLClassLoaderImpl.c("M", (Object)URLClassLoaderImpl.c("M", ((URLClassLoaderImpl)object).loadClass(RusherhackImpl29.a((String)object2)), (Object)new Class[3 ^ 3], (long)5311109214390389939L, (long)l), (Object)new Object[2 & 5], (long)5309958285317459288L, (long)l));
    }

    public URLClassLoaderImpl(File object) {
        long l = a ^ 0x361DA68A1F53L;
        URLClassLoaderImpl c_EEDB4F = object2;
        Object object2 = object;
        object = c_EEDB4F;
        long unused0 = 0x1BF8A8C8F52CB03BL ^ l;
        Object object3 = object;
        ((URLClassLoaderImpl)object3).invoke41 = new HashMap();
        Object object4 = object;
        ((URLClassLoaderImpl)object).Z = new HashMap();
        ((URLClassLoaderImpl)object).string23 = object2;
        ((URLClassLoaderImpl)object).method23();
    }

// [decompilation] body replaced: obfuscated control flow
    private void method23() {

    }
    @Override
    public InputStream getResourceAsStream(String object) {
        long l = a ^ 0xB54CDD462FEL;
        URLClassLoaderImpl c_EEDB4F = object2;
        Object object2 = object;
        object = c_EEDB4F;
        try {
            if (invoke114) {
                long unused0 = 0x47F2DD5ACDE58873L ^ l;
                RusherhackImpl49.field591.info("PluginClassLoader getResourceAsStream: " + (String)object2);
            }
        }
        catch (class_151 class_1512) {
            throw URLClassLoaderImpl.a(class_1512);
        }
        return super.getResourceAsStream((String)object2);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public URL findResource(String object) {
        Object object2;
        block12: {
            block13: {
                boolean bl;
                long l;
                block10: {
                    int n;
                    block11: {
                        l = a ^ 0x6956502C30B5L;
                        n = RusherhackImpl31.field488();
                        URLClassLoaderImpl c_EEDB4F = object3;
                        Object object3 = object;
                        object = c_EEDB4F;
                        bl = invoke114;
                        if (n == 0) break block10;
                        try {
                            block14: {
                                if (!bl) break block11;
                                break block14;
                                try {} catch (MalformedURLException malformedURLException) {
                                    throw URLClassLoaderImpl.a(malformedURLException);
                                }
                            }
                            long unused0 = 0x1D78B3348128F69FL ^ l;
                            RusherhackImpl49.field591.info("PluginClassLoader findResource: " + (String)object3);
                        }
                        catch (MalformedURLException malformedURLException) {
                            throw URLClassLoaderImpl.a(malformedURLException);
                        }
                    }
                    try {
                        object2 = object;
                        if (n == 0) break block12;
                        bl = ((URLClassLoaderImpl)object2).Z.containsKey(object3);
                    }
                    catch (MalformedURLException malformedURLException) {
                        throw URLClassLoaderImpl.a(malformedURLException);
                    }
                }
                try {
                    if (!bl) break block13;
                    long unused1 = 0x53734C82424BDDCEL ^ l;
                    return new URL("rusherhack_plugin_resource", null, -1, (String)object3, new URLStreamHandler((URLClassLoaderImpl)object));
                }
                catch (class_151 class_1512) {
                    throw URLClassLoaderImpl.a(class_1512);
                }
                {
                    try {} catch (MalformedURLException malformedURLException) {
                        malformedURLException.printStackTrace();
                    }
                }
            }
            object2 = object;
        }
        return super.findResource((String)object3);
    }

    @Override
    @Nullable
    public URL getResource(String object) {
        long l = a ^ 0x588861EFD511L;
        URLClassLoaderImpl c_EEDB4F = object2;
        Object object2 = object;
        object = c_EEDB4F;
        try {
            if (invoke114) {
                long unused0 = 0x6901EB4DC8858C32L ^ l;
                RusherhackImpl49.field591.info("PluginClassLoader getResource: " + (String)object2);
            }
        }
        catch (class_151 class_1512) {
            throw URLClassLoaderImpl.a(class_1512);
        }
        return super.getResource((String)object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public Class<?> loadClass(String object) {
        long l = a ^ 0x7EBAF284636BL;
        URLClassLoaderImpl c_EEDB4F = object2;
        Object object2 = object;
        object = c_EEDB4F;
        try {
            if (!invoke114) return super.loadClass(RusherhackImpl29.a((String)object2), 3 >> 2 != 0);
            long unused0 = 0x52C78A38DFA4CFACL ^ l;
            RusherhackImpl49.field591.info("PluginClassLoader loadClass: " + (String)object2);
            return super.loadClass(RusherhackImpl29.a((String)object2), 3 >> 2 != 0);
        }
        catch (class_151 class_1512) {
            throw URLClassLoaderImpl.a(class_1512);
        }
    }

    @Override
    public void close() {
        super.close();
    }

    @Override
    public Class<?> findClass(String object) {
        Object object2;
        block10: {
            boolean bl;
            long l;
            block8: {
                int n;
                block9: {
                    l = a ^ 0x15982AC6ED84L;
                    n = RusherhackImpl31.field488();
                    URLClassLoaderImpl c_EEDB4F = object3;
                    Object object3 = object;
                    object = c_EEDB4F;
                    try {
                        try {
                            bl = invoke114;
                            if (n == 0) break block8;
                            if (bl) {
                            }
                            break block9;
                        }
                        catch (class_151 class_1512) {
                            throw URLClassLoaderImpl.a(class_1512);
                        }
                        long unused0 = 0x176B7904E216DBBEL ^ l;
                        RusherhackImpl49.field591.info("PluginClassLoader findClass: " + (String)object3);
                    }
                    catch (class_151 class_1513) {
                        throw URLClassLoaderImpl.a(class_1513);
                    }
                }
                try {
                    object2 = object;
                    if (n == 0) break block10;
                    bl = ((URLClassLoaderImpl)object2).invoke41.containsKey(object3);
                }
                catch (class_151 class_1514) {
                    throw URLClassLoaderImpl.a(class_1514);
                }
            }
            if (bl) {
                byte[] byArray = ((URLClassLoaderImpl)object).invoke41.get(object3);
                return URLClassLoaderImpl.c("M", (Object)object, (Object)object3, (Object)byArray, (int)(3 ^ 3), (int)byArray.length, (long)2765907822369351798L, (long)l);
            }
            object2 = object;
        }
        return super.findClass((String)object3);
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x45BF;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/URLClassLoaderImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            URLClassLoaderImpl.c[n2] = URLClassLoaderImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = URLClassLoaderImpl.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/URLClassLoaderImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1FBB;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/URLClassLoaderImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            URLClassLoaderImpl.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = URLClassLoaderImpl.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/URLClassLoaderImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 23;
            case 1 -> 45;
            case 2 -> 38;
            case 3 -> 63;
            case 4 -> 56;
            case 5 -> 1;
            case 6 -> 21;
            case 7 -> 7;
            case 8 -> 53;
            case 9 -> 46;
            case 10 -> 43;
            case 11 -> 6;
            case 12 -> 50;
            case 13 -> 48;
            case 14 -> 9;
            case 15 -> 13;
            case 16 -> 44;
            case 17 -> 33;
            case 18 -> 17;
            case 19 -> 8;
            case 20 -> 29;
            case 21 -> 57;
            case 22 -> 52;
            case 23 -> 32;
            case 24 -> 49;
            case 25 -> 61;
            case 26 -> 41;
            case 27 -> 39;
            case 28 -> 35;
            case 29 -> 30;
            case 30 -> 58;
            case 31 -> 36;
            case 32 -> 24;
            case 33 -> 31;
            case 34 -> 0;
            case 35 -> 18;
            case 36 -> 14;
            case 37 -> 19;
            case 38 -> 5;
            case 39 -> 22;
            case 40 -> 15;
            case 41 -> 28;
            case 42 -> 26;
            case 43 -> 54;
            case 44 -> 37;
            case 45 -> 3;
            case 46 -> 55;
            case 47 -> 27;
            case 48 -> 4;
            case 49 -> 10;
            case 50 -> 2;
            case 51 -> 40;
            case 52 -> 25;
            case 53 -> 12;
            case 54 -> 62;
            case 55 -> 60;
            case 56 -> 16;
            case 57 -> 59;
            case 58 -> 42;
            case 59 -> 47;
            case 60 -> 34;
            case 61 -> 20;
            case 62 -> 51;
            default -> 11;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        URLClassLoaderImpl.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = ";\u0005K XK0\nZo%^\"\u0010X,";
        objectArray[1] = "\b~\u0003:)\u001d\u0003q\u0012uT\u0005\u0010v\u001b<";
        objectArray[2] = "!>\u0014AM3=$\u0016\u001dW'-']\fP4+b\u0010\u0000R+/\"\u0017A|)#!\u0012\u0001[\u0013:%\u001f\u001c";
        objectArray[3] = "\b\u0015D\"\u001a\u0000\u0003\u001aUm{\u000e\b\u0011Q7";
        objectArray[4] = Boolean.TYPE;
        URLClassLoaderImpl.i[4] = "java/lang/Boolean";
        objectArray[5] = "\\\u0004\u001cn\r\u0001@\u001e\u001e2\u0017\u0015P\u001dU#\u0013\u001dV\u0018\u000fn\u001e\u0004ZX\u001d%\u001e\u0000F\u0004\u001en\u001c\u001b^\u001b\u001a.\u001bZR\u0004\u001cn:\u001aP\u001e\u001a.\u000b&V\u0010\u001e2\u001a\u001aP\u0013";
        objectArray[6] = "k\u000eX){\u0016d\u001b\u0000\u00054\u0014g\u0000\\%0\u001cT=b\r-\u001bd\u001fZ!:\u0016";
        objectArray[7] = Void.TYPE;
        URLClassLoaderImpl.i[7] = "java/lang/Void";
        objectArray[8] = "\u0017\u0016R@6\n\u000b\fP\u001c,\u001e\u001b\u000f\u001b\r(\u0016\u001d\nA@-\u0012\b\b\u001b\u03e6";
        objectArray[9] = Integer.TYPE;
        URLClassLoaderImpl.i[9] = "java/lang/Integer";
        objectArray[10] = "3JY;\u007f-/P[ge9?S\u0010vb*9\u0016Rzj?5VY;A7;_[g";
        objectArray[11] = "B:rc>^^ p?$JN#;. BH&ac%F]$;\u0135";
        objectArray[12] = "S1(\u001e\u007f\u001dM92Q\u0019\tJ8\u0013\u001e!";
        objectArray[13] = "'Y\u001b\\0M;C\u0019\u0000*Y+@R\u0011.Q-E\b\\\u041d";
        objectArray[14] = "NzX}\")EuI2X-VtY}n)A";
        objectArray[15] = Character.TYPE;
        URLClassLoaderImpl.i[15] = "java/lang/Character";
        objectArray[16] = "\u001bw\n\u0004\u0002n\u001e8:\f@b";
        objectArray[17] = "\u00054\u000b'D'\u001b<\u0011h\u0010;\u001f{'/\u001a\u0017\u0001!\u000f?";
        objectArray[18] = "?Kq|d_!Ck3 K'\u0004M|8l<Fb";
        objectArray[19] = ";\r\u0015C1/>B*Lo3%?\u0017Pz'<";
        objectArray[20] = "Q\f";
        objectArray[21] = "\rj?,p/\u0011p=pj;\u0001svam(\u000764me=\u000bv?,K\u0016\r\u007f";
        objectArray[22] = "\u00189|uOsm\u0019wz^<\f\u0017|qZfx";
        objectArray[23] = "ZjW0*_DbM\u007fADEfD#e^YdO";
        objectArray[24] = "=25\u0017s\n6=$X\u001e\u000e6!\u0010\u0013,\u00132= \u0013";
        objectArray[25] = "_8*=;_T7;rV_T*/";
        objectArray[26] = "h\u0012\u0005#R\b\u001d2\u000e,CGp2\u000e1WR";
        objectArray[27] = "`S#LV^k\\2\u0003\nWl^0N\f\u001cI];^\f@\u007fQ!B\n";
        objectArray[28] = "(OtR_\u0004]o\u007f]NK<atVJ\u0011H";
        objectArray[29] = "Bv";
        objectArray[30] = "DX*'x6\u001e\u0019m)\u0016\u0433y\u001aj&t(H^o uJ";
        objectArray[31] = "o\u007f-UU\u0004gp-^:\u000e;l$[Q\u0019V}2\u0002K\u0011:.{\f@t?fpC_\u0018l/~H:M=y']JE2y,2";
        objectArray[32] = ")\u000bQ+E\u0015)\u0004Z8%\u0007.\u0011m?@\u0005CT@;B\u00073\\O;Ih";
        objectArray[33] = "\u001aV5D\u0016\u0018TB4GjICRm9SCH[eI[LHP\n\u0005\u0014WF\u0002zY\u000fO[<";
        objectArray[34] = "\"E\u0018\u000b\u00197%R\u0018\u0007r\u0004\u001d\u0010\n\n\u0015-e\u0010\u001bZ\u0018";
        objectArray[35] = "$!J:Sl6sC7>:\"0`b[8OuMfY:?}BfRU";
        objectArray[36] = "\b1\u0012\"O:\u001ac\u001b/\"b\u0018\u0010\u001fiOh\u001f;\u0004b\"8\u000e \u0014,M;Y`\u0007\u0013";
        objectArray[37] = "{;Z\u0005@Z gB\u0007.\u0511JeJJSAz+^KP";
        objectArray[38] = "H1%}C%Zg*<,v@l4l,!Zt,?\\}Al1\u0001";
        objectArray[39] = "v&Jss\u0014~)Jx\u001c\u001f2'\\hf\u0005)\"'*f\u0000-/\u0016nc\u0006,M\u0019nx\u0006-|]k~\u0007OtLy{\u000b?|Cypd";
        objectArray[40] = "Va\u0017p@0\f P~.\u03d3k#WqL.ZgRwML";
        objectArray[41] = "f5\u0001Xqbjl[A\u0014fgl\topx@t\u0019Ko\u001cin[\u001dlae{\u001aZ\u0014";
        objectArray[42] = "./\u001a)\u001cg!)_j\u007f>\"+\"0\u0004$&2\b;\u007f;v.\t3\u0003h0oYVEe7(\u0006&\u0002e%-c";
        objectArray[43] = "\u0019F$@z|W\u00042\u0004\u0015\"%F=\u0014raUN2\u0014y\u000e\u001c\u0014;\u001ez~\u0014\u001b;\u0015\u0015";
        objectArray[44] = "?\u0018\n\u0016\u001cb`\u0017_\u0005dyy\u0012W\u0000?}j\u0018R \u001ehh\u001e1@\u001a~`MA\u001c\u0001f}s";
        objectArray[45] = "8WcJB#'\u0014dW{+/_fW{\u007f>HfB\u000bw1Hm-\u0018\u007f/OdQK9n\u001f\u0001\u0011\u000596\u001bqM\u001e!+%";
        objectArray[46] = "LI\u000eW\rk\u0011[\roSySxH\bDyU\\Co\u0005\u007fBG]\u001f\rpBL2VWyHOB^XyC \u000b\u0004Qs@P\u0003\u000bQx/";
        objectArray[47] = "G}L\u00177\u0016K$\u0016\u000eR\u0003O*S\u0004RTU2KW\"\bN*Vi";
        objectArray[48] = "Vsg92yQdg5Y\u0203i&u8>c\u0011&dh3";
        objectArray[49] = "\tt$\u001b\u0016h\tet\u0016m\u007fThKFPhEq;\u0001Pz@\u0014qA\u0015l\\d6A\u0007i9";
        objectArray[50] = "7P\u001b\u0015\u0014H%\u0006\u0014T{\u001d=\u0016\u000b\b\u0016\u000b[\u0005\u0012\u0010\u001c\u001f2[AV\u000bp";
        objectArray[51] = "fHgn\u0001m/\b> `-_\b4q\u0007n/\u0000;q\f\u0001fZ2{\u000fqnU2p`";
        objectArray[52] = "\u007fs.k\r\u0012xd.gf\u0017'\u007f0N\u0002\u001a;m\\<\r\u001e'y,4\u0002\u001e,\u0016==\\\u0010%d`f\u001e\u0011@";
        objectArray[53] = "<W{R\u001d\u0012;@{^v\u001fn\\hZ\u001b8g[rGvJh_nS\u0006Bg_e<\u0015\u0018=\tqA\u0019\r|N\t\u0002\f\u0017aP8F\t\u0011`27F\u0012\u0011a\u0003sC\u0014\u0010\u0003S1\u0006\u0015\u0016q\u000ejD\u0014s";
        objectArray[54] = "|\u0011\u0001\u0001C't\u001e\u0001\n,:<\u0007\u0005\u0002WW\u007fG\u0014\u001aI'8G\u0006\u001f,l(\u0006\u0006YCo\u007fF\u0015f";
        objectArray[55] = ":n\u000ehb/`/If\f\u0220\u0007+_`k<w#P``S";
        objectArray[56] = "X,\u001b!n\u000bX=K,\u0015\u0018\u000f*\b/t\u0015\u0013\u000f\u00197\u0015IU4\b#e\u000eU&\rF.\u001e\u0014&K)-IT5t";
        objectArray[57] = "\u0002:\u0010\u0012\u000b\u0016\n5\u0010\u0019d\u0002V7\u0012\t\u0004f\u0005+\u0019\u0017\u0006WA.\u001f\u0016d";
        objectArray[58] = "v\u0012A}\u001a\f+I\u0003|\u007f\u0011zV7s\u0014\u001a~P\u0016r4\u0019qQ\u0007d\u0002\u0015kM\u0001\u001e\u001e\u0012kH\u001d~\u0010BgI{\u007f\u0004\u0007hIDp\u0002B+*";
        objectArray[59] = "Qo\u0018\u0013qqVx\u0018\u001f\u001a\u021bn6\u0014\u0002y.\u001ej\u000f\u001ad\u0010";
        objectArray[60] = "xC[\u0011!D\u007fT[\u001dJLGO\u0013\u0015q\u001e#FVCv%.\u001cCDqA'Y\u0015CJ";
        objectArray[61] = "}$(C!+u+(HN0#)9M/=?O*Z/ '\u007f:\u001fw9Dt(X$d+w\u007f\u00187[";
        objectArray[62] = "n~Tw\u0018D|([6w\u0013o8\u007fm\u000f\u0001~\u001fBq\u001a\u0015gDUf\u001bMo}G4\u0012@\u0002(\u000eo\t\u0019|$W5\u0010|";
        objectArray[63] = "sD\u0006k\u0004etS\u0006go\u04e9L\u001a\u0019y\u0005;#\u0019N9\u0016";
        objectArray[64] = ";\u000eFC\u0019ge]\u0000Tvh9\u001dCi\u0012c1\u0000YXv4i\u0015CA\u0006si\u0007F$";
        objectArray[65] = ">\u0002wd+O7G!c\u0010B;TF\"hS-Uf$}GWQ'5+\u00103Xbc,+kFb<.[7]z!\u0010";
        objectArray[66] = "4CH2@,3TH>+\u017b\u000bL\\&V-vLS-E";
        objectArray[67] = "m\u000e~\u0006\u0002\u00143]8\u0011m\u001dk\u0016B\u0006\u0017\u0010O\tj\u0004\u0000\u001b~\u0016\u0007Z\u0000\u0001hRhYWA{m";
        Object[] objectArray2 = objectArray;
        objectArray[68] = "p\u0010'G\u001e0p\u0001wJe0=\fH\u001aX0<\u00158]X\"9pr\u001d\u001d4%\u00005\u001d\u000f1@JuX\u0019-0\ruJ\u001cH";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = URLClassLoaderImpl.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                URLClassLoaderImpl.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = URLClassLoaderImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = URLClassLoaderImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = URLClassLoaderImpl.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = URLClassLoaderImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = URLClassLoaderImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = URLClassLoaderImpl.a(clazz3, string2, clazz2)) != null) {
                    URLClassLoaderImpl.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = URLClassLoaderImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        URLClassLoaderImpl.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = URLClassLoaderImpl.b(219249080754038L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = URLClassLoaderImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = URLClassLoaderImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = URLClassLoaderImpl.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = URLClassLoaderImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = URLClassLoaderImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = URLClassLoaderImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        URLClassLoaderImpl.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = URLClassLoaderImpl.b(219249080754038L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = URLClassLoaderImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        URLClassLoaderImpl.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = URLClassLoaderImpl.b(219249080754038L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == '\u00db' || c == '\u00d2' || c == '\u00c0') {
                field = URLClassLoaderImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = URLClassLoaderImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = URLClassLoaderImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/URLClassLoaderImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(URLClassLoaderImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(URLClassLoaderImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(URLClassLoaderImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


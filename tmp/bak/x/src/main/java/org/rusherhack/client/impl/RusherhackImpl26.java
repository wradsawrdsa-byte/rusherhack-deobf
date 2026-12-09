/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpResponse;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import net.minecraft.class_151;
import net.minecraft.class_2960;
import net.minecraft.class_640;
import net.minecraft.class_8685;
import org.rusherhack.client.AutoCloseableImpl;
import org.rusherhack.client.RusherhackImpl43;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.impl.Rusherhack$55;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Capes;
import org.rusherhack.client.impl.events.game.EventImpl4;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl26 {
    private Capes invoke97;
    private final HashMap<Integer, AutoCloseableImpl> method48;
    private final HashMap<class_640, class_8685> string13;
    private final HashMap<UUID, Integer> invoke121;
    private final Timer string123;
    private static int[] method20;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final Object[] f;
    private static final String[] g;

    @Subscribe
    private void method10(EventImpl4 c_517463) {
        block16: {
            Object object;
            RusherhackImpl26 c_7B66BF;
            Object object2;
            class_640 class_6402;
            RusherhackImpl26 c_7B66BF2;
            int[] nArray;
            block14: {
                block15: {
                    long l = a ^ 0x2452E5D39CL;
                    nArray = RusherhackImpl26.invoke55();
                    c_7B66BF2 = object2;
                    try {
                        if (!c_7B66BF2.invoke97.isToggled()) {
                            return;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl26.a(class_1512);
                    }
                    EventImpl4 c_5174632 = c_517463;
                    class_6402 = c_5174632.invoke69();
                    object2 = c_5174632.invoke99();
                    try {
                        try {
                            c_7B66BF = c_7B66BF2;
                            if (nArray == null) break block14;
                            if (!c_7B66BF.string13.containsKey(class_6402)) break block15;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl26.a(class_1513);
                        }
                        c_7B66BF = c_7B66BF2;
                        if (nArray != null) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl26.a(class_1514);
                    }
                    object = c_7B66BF.string13.get(class_6402);
                    try {
                        if (((class_8685)object).comp_1626().equals(((class_8685)object2).comp_1626())) {
                            c_517463.field183((class_8685)object);
                            return;
                        }
                    }
                    catch (class_151 class_1515) {
                        throw RusherhackImpl26.a(class_1515);
                    }
                }
                c_7B66BF = c_7B66BF2;
            }
            Object object3 = object = c_7B66BF.field147(class_6402.method_2966().id());
            try {
                if (nArray != null && object3 != null) {
                }
                break block16;
            }
            catch (class_151 class_1516) {
                throw RusherhackImpl26.a(class_1516);
            }
            object2 = new class_8685(((class_8685)object2).comp_1626(), new Rusherhack$55(c_7B66BF2, (class_2960)object), ((class_8685)object2).comp_1628(), ((class_8685)object2).comp_1629(), ((class_8685)object2).comp_1630());
            object3 = c_7B66BF2.string13.put(class_6402, (class_8685)object2);
            c_517463.field183((class_8685)object2);
        }
    }

    @Subscribe
    private void field340(EventRusherHack$PostInit object) {
        long l = a ^ 0x34212232D177L;
        RusherhackImpl26 c_7B66BF = object2;
        Object object2 = object;
        object = c_7B66BF;
        ((RusherhackImpl26)object).invoke97 = RusherhackImpl49.field381.invoke26().field265(Capes.class);
    }

// [decompilation] body replaced: obfuscated control flow
    private static /* synthetic */ void lambda$getCapeTexture$1(int var0, AutoCloseableImpl var1_2) {
        block11: {
            var2_4 = RusherhackImpl26.a ^ 28790801209617L;
            var4_5 = RusherhackImpl26.invoke55();
            var6_6 = var0;
            try {
                block10: {
                    var7_7 = URI.create("https://newauth.rusherhack.net/api/capes/" + var6_6);
                    var0_1 = (InputStream)WebUtils.sendCheckedGetRequest(var7_7, (URI)HttpResponse.BodyHandlers.ofInputStream()).body();
                    try {
                        var5_9 = class_1011.method_4309(var0_1);
                        RusherHackAPI.schedule((Runnable)((java.lang.invoke.CallSite)LambdaMetafactory.metafactory(null, null, null, null, null, null)).dynamicInvoker().invokeExact((AutoCloseableImpl)var1_2, (class_1011)var5_9));
                        v0 = var0_1;
                        if (var4_5 == null) break block10;
                    }
                    catch (Throwable var5_10) {
                        block13: {
                            block12: {
                                try {
                                    v1 = var0_1;
                                    if (var4_5 != null) {
                                        if (v1 == null) break block12;
                                    }
;
                                }
                                catch (Throwable v2) {
                                    throw RusherhackImpl26.a(v2);
                                }
                                try {
                                    v1 = var0_1;
lbl44:
                                    // 2 sources

                                    v1.close();
                                    v3 = var5_10;
                                    break block13;
                                }
                                catch (Throwable var1_3) {
                                    var5_10.addSuppressed(var1_3);
                                }
                            }
                            v3 = var5_10;
                        }
                        throw v3;
                    }
                    if (v0 == null) break block11;
                    v0 = var0_1;
                }
                v0.close();
                return;
            }
            catch (Throwable var7_8) {
                v4 = new Object[2];
                v4[5 >> 3] = var7_8.getMessage();
                v4[4 ^ 5] = var7_8;
                RusherhackImpl26.b("\u00d9", (Object)RusherhackImpl49.field591, (Object)RusherhackImpl38.U("<enc:7427c8d4>"), (Object)v4, (long)3787171815935659901L, (long)var2_4);
            }
        }
    }

    public void field548() {

    }
    @Subscribe
    private void string38(EventLoadWorld object) {
        block12: {
            Timer timer;
            block13: {
                boolean bl;
                block11: {
                    long l = a ^ 0x29312B9C1D36L;
                    int[] nArray = RusherhackImpl26.invoke55();
                    RusherhackImpl26 c_7B66BF = object2;
                    Object object2 = object;
                    object = c_7B66BF;
                    try {
                        try {
                            try {
                                bl = ((RusherhackImpl26)object).invoke97.isToggled();
                                if (nArray == null) break block11;
                                if (bl) {
                                }
                                break block12;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl26.a(class_1512);
                            }
                            timer = ((RusherhackImpl26)object).string123;
                            if (nArray != null) {
                            }
                            break block13;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl26.a(class_1513);
                        }
                        bl = timer.passed(TimeUnit.MINUTES.toMillis(e));
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl26.a(class_1514);
                    }
                }
                try {
                    if (bl) {
                        Object object3 = object;
                        ((RusherhackImpl26)object3).field548();
                        timer = ((RusherhackImpl26)object3).string123;
                    }
                    break block12;
                }
                catch (class_151 class_1515) {
                    throw RusherhackImpl26.a(class_1515);
                }
            }
            timer.reset();
        }
    }

    public RusherhackImpl26() {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x2EABE72D826AL;
                    int[] nArray = RusherhackImpl26.invoke55();
                    RusherhackImpl26 c_7B66BF = this;
                    this.invoke121 = new HashMap();
                    RusherhackImpl26 c_7B66BF2 = this;
                    c_7B66BF.string13 = new HashMap();
                    RusherhackImpl26 c_7B66BF3 = this;
                    this.method48 = new HashMap();
                    RusherhackImpl26 c_7B66BF4 = this;
                    this.string123 = new Timer();
                    this.invoke97 = null;
                    RusherhackImpl49.invoke132.subscribe(this);
                    this.field548();
                    int[] nArray2 = nArray;
                    try {
                        try {
                            if (nArray2 != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw RusherhackImpl26.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw RusherhackImpl26.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    private static /* synthetic */ void lambda$reloadCapeUsers$2(HashMap object, String object2) {
        long l = a ^ 0x23590E3FED1CL;
        HashMap hashMap = object;
        object = object2;
        object2 = hashMap;
        try {
            Object object3 = object;
            object = UUID.fromString(((String)object3).split("\t")[3 ^ 3]);
            int n = Integer.parseInt(((String)object3).split(RusherhackImpl38.U("\u0006"))[3 >> 1]);
            ((HashMap)object2).put(object, n);
            return;
        }
        catch (Throwable throwable) {
            long unused0 = 0x4AF7E73F94228AE4L ^ l;
            Object[] objectArray = new Object[2];
            objectArray[3 >> 2] = throwable.getMessage();
            objectArray[3 >> 1] = throwable;
            RusherhackImpl26.b("\u00d9", (Object)RusherhackImpl49.field591, (Object)"Failed to parse cape user: {0}", (Object)objectArray, (long)4648706325414558576L, (long)l);
            return;
        }
    }

    public class_2960 field147(UUID object) {
        class_2960 class_29602;
        AutoCloseableImpl c_A49CA6;
        long l;
        block17: {
            AutoCloseableImpl c_A49CA62;
            block18: {
                Integer n;
                HashMap<Integer, AutoCloseableImpl> hashMap;
                int[] nArray;
                block15: {
                    int n2;
                    block16: {
                        int n3;
                        block13: {
                            Object object2;
                            block14: {
                                l = a ^ 0x1249E81A5242L;
                                nArray = RusherhackImpl26.invoke55();
                                RusherhackImpl26 c_7B66BF = object2;
                                object2 = object;
                                object = c_7B66BF;
                                try {
                                    try {
                                        n3 = ((RusherhackImpl26)object).invoke121.containsKey(object2);
                                        if (nArray == null) break block13;
                                        if (n3 != 0) break block14;
                                    }
                                    catch (class_151 class_1512) {
                                        throw RusherhackImpl26.a(class_1512);
                                    }
                                    return null;
                                }
                                catch (class_151 class_1513) {
                                    throw RusherhackImpl26.a(class_1513);
                                }
                            }
                            n3 = ((RusherhackImpl26)object).invoke121.get(object2);
                        }
                        n2 = n3;
                        try {
                            hashMap = ((RusherhackImpl26)object).method48;
                            n = n2;
                            if (nArray == null) break block15;
                            if (hashMap.containsKey(n)) break block16;
                        }
                        catch (class_151 class_1514) {
                            throw RusherhackImpl26.a(class_1514);
                        }
                        c_A49CA62 = new AutoCloseableImpl();
                        ((RusherhackImpl26)object).method48.put(n2, c_A49CA62);
                        RusherhackImpl43.field33.execute(() -> RusherhackImpl26.lambda$getCapeTexture$1(n2, c_A49CA62));
                    }
                    hashMap = ((RusherhackImpl26)object).method48;
                    n = n2;
                }
                c_A49CA6 = c_A49CA62 = hashMap.get(n);
                try {
                    try {
                        if (nArray == null) break block17;
                        if (c_A49CA6 != null) break block18;
                    }
                    catch (class_151 class_1515) {
                        throw RusherhackImpl26.a(class_1515);
                    }
                    return null;
                }
                catch (class_151 class_1516) {
                    throw RusherhackImpl26.a(class_1516);
                }
            }
            c_A49CA6 = c_A49CA62;
        }
        try {
            class_29602 = c_A49CA6.invoke91();
            if (Setting.string140()) {
                RusherhackImpl26.b("i", (Object)new int[4], (long)-12011001408026828L, (long)l);
            }
        }
        catch (class_151 class_1517) {
            throw RusherhackImpl26.a(class_1517);
        }
        return class_29602;
    }

    public static String field571(String string) {
        long l = a ^ 0x3AB3EE01A00AL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (2 ^ 3);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (2 ^ 5);
        int unused0 = 2 << 3 ^ 3 >> 1;
        int n4 = n2;
        int n5 = 5 << 4 ^ (2 ^ 5);
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw RusherhackImpl26.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw RusherhackImpl26.a(class_1513);
        }
        return new String(cArray);
    }

    private static /* synthetic */ void lambda$getCapeTexture$0(AutoCloseableImpl autoCloseable, class_1011 autoCloseable2) {
        long l = a ^ 0x652171A351F5L;
        AutoCloseableImpl c_A49CA6 = autoCloseable;
        autoCloseable = autoCloseable2;
        autoCloseable2 = c_A49CA6;
        ((AutoCloseableImpl)autoCloseable2).string39((class_1011)autoCloseable);
    }

    public static void z(int[] nArray) {
        method20 = nArray;
    }

    public static int[] invoke55() {
        return method20;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1B00;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl26", exception);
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
            RusherhackImpl26.c[n2] = RusherhackImpl26.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl26.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl26" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 34;
            case 2 -> 32;
            case 3 -> 12;
            case 4 -> 3;
            case 5 -> 20;
            case 6 -> 17;
            case 7 -> 47;
            case 8 -> 51;
            case 9 -> 15;
            case 10 -> 63;
            case 11 -> 18;
            case 12 -> 16;
            case 13 -> 62;
            case 14 -> 25;
            case 15 -> 19;
            case 16 -> 29;
            case 17 -> 58;
            case 18 -> 26;
            case 19 -> 38;
            case 20 -> 6;
            case 21 -> 35;
            case 22 -> 28;
            case 23 -> 43;
            case 24 -> 56;
            case 25 -> 22;
            case 26 -> 11;
            case 27 -> 46;
            case 28 -> 27;
            case 29 -> 10;
            case 30 -> 40;
            case 31 -> 49;
            case 32 -> 44;
            case 33 -> 45;
            case 34 -> 9;
            case 35 -> 0;
            case 36 -> 7;
            case 37 -> 41;
            case 38 -> 2;
            case 39 -> 23;
            case 40 -> 53;
            case 41 -> 52;
            case 42 -> 14;
            case 43 -> 5;
            case 44 -> 42;
            case 45 -> 13;
            case 46 -> 48;
            case 47 -> 33;
            case 48 -> 50;
            case 49 -> 59;
            case 50 -> 61;
            case 51 -> 8;
            case 52 -> 30;
            case 53 -> 57;
            case 54 -> 60;
            case 55 -> 31;
            case 56 -> 36;
            case 57 -> 21;
            case 58 -> 1;
            case 59 -> 37;
            case 60 -> 54;
            case 61 -> 55;
            case 62 -> 39;
            default -> 4;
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
        RusherhackImpl26.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "\f\u001cOl\u0007h\u0007\u0013^#zp\u0014\u0014Wj";
        objectArray[1] = "L0B\u0005O-9\u0010I\n^bD\bZ\rW+,";
        objectArray[2] = "\\\"r{\u001cHW-c4{JB&c\u007f@";
        objectArray[3] = Integer.TYPE;
        RusherhackImpl26.g[3] = "java/lang/Integer";
        objectArray[4] = "\u0001\u0002WF_\u0006\u001d\u0018U\u001aE\u0012\r\u001b\u001e\u000bA\u001a\u000b\u001eDFL\u0003\u0007^E\u001cD\u001f\u001d^y\u0006]\u0006\u001a2E\u0001A\u0017\u000b\u0002";
        objectArray[5] = "^\u0012Z\fPh@\u001a@C+H}7";
        objectArray[6] = "nc5u:nry7) zbz|8$rd\u007f&u!vq}|\u03f2";
        objectArray[7] = ";R}-\u0002~'H\u007fq\u0018j7K4`\u001cb1Nn-\u042f";
        objectArray[8] = "\u0011<5T\u000eP\r&7\b\u0014D\u001d%|\u0019\u0013W\u001b`>\u0015\u001bB\u0017 5T0J\u0019)7\b";
        objectArray[9] = "nmOs0!rwM/*5bt\u0006>-&d1D2%3hqOs\u000b\u0018nx";
        objectArray[10] = "_y\u0014A\u0002\"*Y\u001fN\u0013mKW\u0014E\u00177?";
        objectArray[11] = Void.TYPE;
        RusherhackImpl26.g[11] = "java/lang/Void";
        objectArray[12] = "pqy?)\u0006{~hpS\u0002h\u007fx?e\u0006\u007f";
        objectArray[13] = "P-^8W]N%Dw1II$e8\t";
        objectArray[14] = "4\u0007\u0000*|K?\b\u0011e\u001dE4\u0003\u0015?";
        objectArray[15] = "CHPw_\u000f]@J8\u0012\u0015GJSd\u0003\u001fG]\bS\t\u001fJ\\Ry\u0003)L[P\u007f\u0012\u001f";
        objectArray[16] = "6\u0011\u0018J2\u001c=\u001e\t\u0005N\u00052\u001e\u000fIp\u0015";
        objectArray[17] = "\u0005{\u0000\u000e\u0000,\u001bs\u001aAM6\u0001y\u0003\u001d\\<\u0001nX)[-\u001ah\u0013";
        objectArray[18] = "(|`Rc\f4fb\u000ey\u0018$e)\u001f}\u0010\"`sR\u0145";
        objectArray[19] = ".\u0015d\u0018SU2\u000ffDIA\"\f-UMI$\tw\u0018HM1\u000b-\u02b7";
        objectArray[20] = "N~9;>\u0005Eq(tS\u0005El<";
        objectArray[21] = "A\fQ)s\"]\u0016Sui6M\u0015\u0018dn%KPPb`#[\fS)H\u0011K\u001fBrs2";
        objectArray[22] = "1>\u001b+\"*-$\u0019w8>='Rf<6;\"\b+92. R\u00c4";
        objectArray[23] = "-Xcn\u000eS1Ba2\u0014G!A*#\u0010O'Dpn\u0015K2F*\u0381";
        objectArray[24] = "\u0004[o\"d,\u0018Am~~8\bB&oy+\u000e\u0007{ib-\u0002Go\"E<\u001f]abq";
        objectArray[25] = Boolean.TYPE;
        RusherhackImpl26.g[25] = "java/lang/Boolean";
        objectArray[26] = "\u00036\u007fDbc\u001f,}\u0018xw\u000f/6\t\u007fd\tj}\u001cux\u0018j]\u001cux\u0018\u0006m\u0019";
        objectArray[27] = "w\u0013";
        objectArray[28] = "\u0019\u001dh]7L\u0016\b0iKk";
        objectArray[29] = ";Z1#\u0001\f;Z&\u007f\r\u0003!\u0011&a\r\u0016&`t=]T";
        objectArray[30] = "PY$M5~U\u0016\u001bBkbNk&^~vW";
        objectArray[31] = "\u0018\u0005X2*\u0003\u0004\u001fZn0\u0017\u0014\u001c\u0011\u007f4\u001f\u0012\u0019K29\u0006\u001eYmi+\u001e\u0012\u0005w};\u001d6'v";
        objectArray[32] = "\u0018\u0004l n'\u0004\u001en|t3\u0014\u001d%mp;\u0012\u0018\u007f }\"\u001eX~zu>\u0004X\\k~\u0007\u0003\u001fg}";
        objectArray[33] = "Np66zZAen? @T?\b# Dvt3';ZWtd\u0015;P]Y!90XAc";
        objectArray[34] = "\u0007D;\u001d!\u0015\bQc\u0014{\u000f\u001d\u000b\u0005\b{\u000b?@>\f`\u0015\u001e@";
        objectArray[35] = "\rg]\b_P\u0002r\u0005\u0001\u0005J\u0017(c\u001d\u0005N5cX\u0019\u001eP\u0014c\u000f+\u001eZ\u001eNJ\u0007\u0015R\u0002tX";
        objectArray[36] = "RVd|f\u007f[Xg5%qDMa>br\u001f~h?n@CVo;gu";
        objectArray[37] = "\u0013\u0013,\u001e;\"\u000f\t.B!6\u001f\neS%>\u0019\u000f?\u001e :\f\reU?2\u0012\u00158\u001e.6\u0011\u0004e\u02ba";
        objectArray[38] = "Q[xDbbQ[o\u0018nmK\u0010o\u0006nxLa4\\7>";
        objectArray[39] = "@.{-Ey@.lqIvZeloIc]\u001497\u0018";
        objectArray[40] = "mo{-0\tmolq<\u0006w$lo<\u0013pU>1mW:.lo<\u0013pU>1mX2";
        objectArray[41] = "f0\u0000p+Qf0\u0017,'^|{\u00172'K{\nCgt\b";
        objectArray[42] = "\\ubk\u001eb@o`7\u0004vPl+&\u0000~Viqk\rgZ)c \rcFu`k\u0001xWri BC\\`b)\tvQk`\b\u0003sFk`";
        objectArray[43] = "{q|\"GR{qk~K]a:k`KHfK:5\u001c\u000b";
        objectArray[44] = "W\u0013";
        objectArray[45] = "\u001cc\u0004U!\u001a\u0000y\u0006\t;\u000e\u0010zM\u0018<\u001d\u0016?\u0016\u000f:\u0003\u0000?7\u0012>\n\u0001";
        objectArray[46] = Double.TYPE;
        RusherhackImpl26.g[46] = "java/lang/Double";
        objectArray[47] = "zK\u0017HE_dC\r\u0007\bE~I\u0014[\u0019O~^O}\u0002Gu\u007f\u000f@\u001f";
        objectArray[48] = Long.TYPE;
        RusherhackImpl26.g[48] = "java/lang/Long";
        objectArray[49] = "\u0007_Gu\u00111\u001bEE)\u000b%\u000bF\u000e8\u000f-\rCTu\u0278";
        objectArray[50] = "*\b9d(F_(2k9\t>&9`=SJ";
        objectArray[51] = "gi\u000e\u000b)!ya\u0014Dt \u007fm\u0019\u0007)\u0007yz\u001d\u000bj";
        objectArray[52] = "~\u000f3\u0005\u0016j`\u0007)J^jz\r1\rWq:-*\nKjy\u000b7";
        objectArray[53] = "~RU%1\"`ZOjR6d";
        objectArray[54] = Character.TYPE;
        RusherhackImpl26.g[54] = "java/lang/Character";
        objectArray[55] = "_PJSn\u0001M\u000f\u0000jr\u0002Q\u000f\u0006jcD\u0005W\u001d\u0011q\u001bOnCQh\u0004Z\u0000\u0016\u00074\u00175";
        objectArray[56] = "5M.]E)6Js\u0010*\u0196MLn\\C,s\f\"\u0010ATrGv[Rn'H,\\*";
        objectArray[57] = ")|Y\u0002\u0015L\"nMDgW AR\u001d\nKNc]\n\u0018V-?ZC\u001a0";
        objectArray[58] = "L[bpPj^\u0004(I\\qO\u001f\u001b57+\u001d\u000e?/E*\u001c\f4I\u000e(HZoxLa\u001b\u001f<I";
        objectArray[59] = "M{<\u0016\u0010OCg&P,CUp)\u0013A(E#pVKSW|:oNNSd|\b@RI\"@";
        objectArray[60] = "i+^PiAj,\u0003\u001d\u0006\u044c\u0011*\u001eQoD/jR\u001dm<";
        objectArray[61] = "\f6^\u000eZ\nRmVR'\u0011\\0\u0013\\`\u00015nUZJ\tGoTXAo\f6^\u000eZ\nRmVR'";
        objectArray[62] = ";\u0015\u001eo2C0\u0007\u0004 TQ/\u0010\u000bp(*8\u0016\u0015+2L,\bR(TAn\b\u0010~/[c\b\n\u0011";
        objectArray[63] = "\u0019\u007f7Pik\u001f\"f\u0007Pb\u0005rw\u0006*x\u0012u\f\\/~\u0001h5\u0000>dF\u00183\u001f4c\u0000\"f\u0010ndx";
        objectArray[64] = "um\u000f\u0002G+\u007f:QTy?`x\u007f\u0004\u00121\u0007;\nV\u0010:fp\\\u0004\u0015=\u0007=@\t\u0003)=hOS\u0004Q";
        objectArray[65] = "\u001dL`X_\r^^sZ.\u0011\nWbJBi\u001cLyJ\\\u0007RHc].\t\u0018NcJ\u0012\r\b\u001ce'";
        objectArray[66] = "\u0007;\u00196\u001b.\t0Mvd\u0423w6\u0001`\u001f+\u0015s\u0014d\b\u0013";
        objectArray[67] = "17w4\u0005g\u007fk{3x5dfpwxarocuB4}5d\r";
        objectArray[68] = "LFw\u001bt>\u0004\u001b5\u0005Hy[=k\u0005,dGxz\u00027z\u0005\u0007:\u001e(l<\bi\u001e7<CHu\u0001!\u0005";
        objectArray[69] = "H\\u\n@dJE!S-\u01ef'A>VWf\u001bE.\u0004Q\u000b\u0018S!NU1M\\{I-";
        objectArray[70] = "\u001cF=\rF\u001fB\u001d5Q;\u0002L^v_z\u001cY$g\f\u000bCB_uSAz\u001f\u001ff_]\b\u001e\u001edT;";
        objectArray[71] = "o%\t2\u000318h\u001d4g-8o\u0011\t\rla,\u0010r\u001f3+\u0015\u00054\u001d-n/\u00104\u0019jQ*\u0005m\u001d*k\u007f\n7\u001aR";
        objectArray[72] = "y3S)5'.0RpV\u0249\u0017#Iio!h8Yi;\u001c";
        objectArray[73] = "v;\b*m(\u007fyR2\u000e\u0089\u001d.^=p5t%L'?";
        objectArray[74] = "\u0002\u0006\u0016\u001e\bR\u0006[FCk\u0570?]AEV\u000fM[\u001c\u0014\u0001";
        objectArray[75] = "=3\u0010\u0018\u000fuj0\u0011Al\u042cS1\u0014Y\u0016~bf\u0016\u001e\\";
        objectArray[76] = "sCU\u001d}1qZ\u0001D\u0010\u055f\u001c^\u001eAj3 Z\u000e\u0013l^";
        objectArray[77] = "OU\nI;\u0019L\u0015NA]\u0001AP\u0013\u001713\u0010\u0017KA]\u0007POLL$\u0006@\u001c\u0011p>\u001dU\u0015\u0015\r=]\u0011\u001ds";
        objectArray[78] = "\u00193vTYb\u0018#%\tep\u001e(n\u0006e$\b+o\u0013_q\u0007qhk";
        objectArray[79] = "|m\u0007R8j<!KP@?bt\u0002lyj?!zA9n~u\u0004G~)z\u0011";
        objectArray[80] = "cQ]\u0011\u0002J3\u000bMQ`K%\u000fBp\u001c_>\u000eH+\n\u001boQ@P\u0018D%h\u001b\u0012\u001a\u001f=\u0007KH\n__";
        objectArray[81] = ".AC\"\u0012GyBB{q\u0015@\u001cEz\u0012C}CJsK|pN@~NA/AI'q";
        objectArray[82] = "\u0002\u0015@-/bLIL*R4^U.%-<JY\u0017y<&\r)\u001fk5\"C\u0010Cz/e3";
        objectArray[83] = "?-IJ\u0018n4{B\u0018i~7'Un\th1\"TI&h&\u001bT\\\u0014h!=9G\u000fy#}^I\u0013ceA_K\u0018z<\"\u0003LQxZ'B\u0018\u000b`#(X\u001e\u000e\u0005";
        objectArray[84] = "T1;9 P\u0014}w;X\u0005J(>\u0007aP\u0016uF0#\fW z43^QM";
        objectArray[85] = "hJ6V\b\u0015&\u0016:QuG>\u0010$\u0006\u0014J\"55\u001eu\u001d&\u0011!\u001fLA7\u000bfo\u0015W;\f5S\u0011Gi\nX";
        objectArray[86] = "EW\u0010\u0005s)W\bZ<p?I\u0006\\\\\u0014h\u0014\u0002MZfi\u0015\u0000F<";
        objectArray[87] = "/[0H\u0002x$I*\u0007d|6Y+K\u0018|F^,M^w J2\n]\u0011yF$L\u001c+,I~Kd";
        objectArray[88] = "GIB,\u0006\u0011C\u0014\u0012qe\u0117z\u001f\u000bwZ\u0019CLHr\u0018u";
        objectArray[89] = "\f9U\u001a.\\\u00022\u0001ZQ\u01c3|+F[h\u0007\u0001(\u0006\u001f`aC:[X)[\u00165\u0001_Q";
        objectArray[90] = "-&h\u0018\u0018pr)aA'$q(T\u0006_5g)t\u0000J!\u001dtm\u001cDr +b\u0015\u001dM\"6k\u0001_ww91\u0006'";
        objectArray[91] = "G9\tL>E\u0010:\b\u0015]\u0576)eQ\u001dd\u0003\u0010+\r\u0011c";
        objectArray[92] = "^j&.07\r)#l\\\u02482~p.\"6\b~bc0\u000e_v{{gv\f+ym\\";
        objectArray[93] = "~cs\u0010\u0002\nz>#Ma\u03a6Cdy@\u0001\r'`$\u0010\\";
        objectArray[94] = "}.x.|e*-yw\u001f\u01d3\u0013\u007f%k%<|/\u007f{e^o1rj'<*$v}\u001f";
        objectArray[95] = "2ax657mnqo\neo\u007fZ8qqklrU`42:x.rkx\u0003";
        objectArray[96] = "\u0005U8\u0011\u0002\u0011K\t4\u0016\u007fPI\u0015V\u0019\u0000OM\u0019oE\u0011U\nigW\u0018QDP;F\u0002\u00164X)O\u0006X\r\u00048UA(";
        objectArray[97] = "2\t\u0004{fQ1\u000eY6\t\u0288J\u000b\u0001ud\u0015%\u000f\u0001gd,";
        objectArray[98] = "\u0006\u0005bh_LFI.j'\u0019\u0018\u001cgV\u001eLEG\u001f{^H\u0004\u001da}\u0019\u000f\u0000y";
        objectArray[99] = "j\u0019i9%C9\u0003b<\u001aPP\u0003&7#\u001b+\u0011y}\u001a\u0016nY!`a\u00041\u0013\u0018";
        objectArray[100] = "\u000eb2x4UYa3!W\u001c`r(8nS\u001fi88:n_}2=/T\nrh:W";
        objectArray[101] = "t\u0015|8\u007f\u00004Y0:\u0007Uj\fy\u0006>\u00007X\u0001*f\u000ef\u0004hi6\u0003`i";
        objectArray[102] = "U)\u007fLoOQt/\u0011\f\u0507h-p\u0011aHQ| G<";
        objectArray[103] = "^6c3a\u0016U$wu\u0013\rW\u000eo2n\u0016b3s'z\u000f9)g;l\fZu`rnj";
        objectArray[104] = "P\fu8t8\u000eW}d\t<\u000f\u0012\u001bnm \u0004n\u007f<b0\u000f\u001c~=`;i";
        objectArray[105] = "uFP\\1xz\\VYTktQ\u001c>e~tD\u001d\u00079on\u0003m";
        objectArray[106] = "\fr\u0002\"zw[q\u0003{\u0019\u049cb \u0014yc4Xu\u001b#dL";
        objectArray[107] = "L)\u000e}\u0007&\u001b*\u000f$d\u0484\":\n;\u001blFy\u0018(\u0019";
        objectArray[108] = "S|g;\u0005H\u0010nt9tV@gs8t\u0013_xd<NFP\"cD";
        objectArray[109] = "\u0011H\u0011)lQT\b\u0014}ST\u0005vH+)\u000f\u000b\u0019\u0018q9Oi";
        objectArray[110] = "N\\;A\u0001\u0002\u0019\u0011/Ge\f\n\u0016\"\u0000e\u000bN\\|\u001d\u001e\u0019\u0011\u0016E\bX\u001b\u000fS\u007f\u001dX\u001fHlz\b\u0001\u001b\bV/\u0007[\u001cp";
        objectArray[111] = "W1l\u001c.|Pa\u007fFWDkk-Nn~\u0010yr\u0004WsU1*\u0019,a\n{\u0013";
        objectArray[112] = "xF\u001b7\u0002\u000fs\u001a\u0005ikJw@\u0016?\u0016Uq \u0011?\u0010\u000bzF\u0005!W\b\u001c\u001f\t7\u0011I&J\u0006m\u00161";
        objectArray[113] = "X#o\u0019<k\u0016\u007fc\u001eA*\u0014cHD%RP&=Cq0PcqJ!RVmeZ9h\u0003b?]A";
        objectArray[114] = "N\u0007o%Md\u0006Z-;q\u001a\u007f\u007fO\u0003<\u0004>I,\"\u000bc\u0005\u0001q`\u0015";
        objectArray[115] = "c VD\u0000#!>\u0017\\:~d\u001f\tOU{r/n@A}e.RDQ/cC";
        objectArray[116] = "dn\u0013\u0001\u0010\u00013m\u0012Xs\u0127\n2KPJG3|\u0017\\M";
        objectArray[117] = "W1udn)\u00002t=\r\u04619m-54o\u0000#q93";
        Object[] objectArray2 = objectArray;
        objectArray[118] = ">VE-\u001d4:VW-$>)\u0013W'H\f~^\t~$#z\n\f\u007f@f:\u000fX@";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl26.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl26.f[n] = clazz = Class.forName(g[n]);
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
        Field field = RusherhackImpl26.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl26.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl26.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl26.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl26.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl26.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl26.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl26.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl26.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl26.b(1006254461070510L, 0L);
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
        Method method = RusherhackImpl26.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl26.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl26.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl26.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl26.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl26.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl26.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl26.b(1006254461070510L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl26.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl26.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl26.b(1006254461070510L, 0L);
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
            if (c == '\u00da' || c == '\u00f0' || c == 'D' || c == 'o') {
                field = RusherhackImpl26.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl26.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'i' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl26.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl26" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl26.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl26.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


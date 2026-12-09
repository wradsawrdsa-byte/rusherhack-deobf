/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1713;
import net.minecraft.class_1714;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3545;
import net.minecraft.class_3914;
import net.minecraft.class_465;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$143
extends class_465<class_1714> {
    private static final class_2960 decode2;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public Rusherhack$143(class_3545<class_2371<class_1799>, class_1799> class_35452) {
        super(new class_1714((int)100, Globals.mc.field_1724.method_31548(), class_3914.field_17304), Globals.mc.field_1724.method_31548(), (class_2561)class_2561.method_43470("Recipe"));
        block6: {
            int n;
            long l = a ^ 0x3A8E5DE0FAAAL;
            int n2 = RusherhackImpl33.field192();
            Rusherhack$143 c_D12DF5 = this;
            long unused0 = 0x389CDA6D4A90ACE7L ^ l;
            int n3 = n = 3 ^ 3;
            try {
                while (true) {
                    try {
                        if (n3 >= class_35452.method_15442().size()) break;
                        class_1735 class_17352 = ((class_1714)c_D12DF5.field_2797).method_7611(n + (3 & 5));
                        int n4 = n++;
                        class_17352.method_7673(class_35452.method_15442().get(n4));
                        if (n2 != 0) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$143.a(class_1512);
                    }
                    n3 = n;
                }
            }
            catch (class_151 class_1513) {
                throw Rusherhack$143.a(class_1513);
            }
            ((class_1714)c_D12DF5.field_2797).method_7611(3 & 4).method_7673(class_35452.method_15441());
        }
    }

    @Override
    public void method_2389(class_332 object, float f, int n, int n2) {
        Object object2;
        long l = a ^ 0x3B261CE9E569L;
        Rusherhack$143 c_D12DF5 = object2;
        object2 = object;
        Object object3 = object = c_D12DF5;
        CallSite callSite = Rusherhack$143.c("r", (Object)object3, (long)-8854266787617494242L, (long)l);
        reference var2_4 = (Rusherhack$143.c("r", (Object)object3, (long)-8857557399252001060L, (long)l) - Rusherhack$143.c("r", (Object)object, (long)-8858436140832326533L, (long)l)) / 2;
        Object object4 = object;
        Rusherhack$143.c("\u00e5", (Object)object2, (Object)Rusherhack$143.c("j", (long)-8854404637963417994L, (long)l), (Object)Rusherhack$143.c("j", (long)-8854311825999161724L, (long)l), (int)callSite, (int)var2_4, (float)0.0f, (float)0.0f, (int)Rusherhack$143.c("r", (Object)object4, (long)-8857706503196437744L, (long)l), (int)Rusherhack$143.c("r", (Object)object4, (long)-8858436140832326533L, (long)l), (int)256, (int)256, (long)-8858476820023141949L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(598134274628434315L, -8748175177969597239L, MethodHandles.lookup().lookupClass()).a(250625018569473L);
        long l = a ^ 0xDBFC5118E7EL;
        h = new Object[44];
        i = new String[44];
        Rusherhack$143.a();
        d = new HashMap(13);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "~6\u00f5\u0014\u0081\u00ca['\u0081\u00bb\u00eds\u0083ju2P\u00ea\u0085H0\u00a7\u00ad\u00b2.5u\u00baZ\u00d6vb\u0017\u00e4\u001f\u00bc\u00e5\u0092\u0001Lx\u0080\u00dcx\u00bb89\u00d8\u00d5\u00a6\u009d\u00a4_\u00b4H\u00a3\u0019\u00bc!\t=v\u00e6\u00b3\u00bfn\u00ed\u00b4\u009c\u00dd\u0087\u00aa\u0093]\u00ed\r\u00ef\u0090\u00abd\u00a1h\u0003\u00ab^\u008d\u0084\u00db\u0017\u00d9\u00cc&\u00e8\u00fe\u00a9\u00b8\b";
        int n2 = "~6\u00f5\u0014\u0081\u00ca['\u0081\u00bb\u00eds\u0083ju2P\u00ea\u0085H0\u00a7\u00ad\u00b2.5u\u00baZ\u00d6vb\u0017\u00e4\u001f\u00bc\u00e5\u0092\u0001Lx\u0080\u00dcx\u00bb89\u00d8\u00d5\u00a6\u009d\u00a4_\u00b4H\u00a3\u0019\u00bc!\t=v\u00e6\u00b3\u00bfn\u00ed\u00b4\u009c\u00dd\u0087\u00aa\u0093]\u00ed\r\u00ef\u0090\u00abd\u00a1h\u0003\u00ab^\u008d\u0084\u00db\u0017\u00d9\u00cc&\u00e8\u00fe\u00a9\u00b8\b".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$143.a(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        b = stringArray;
        c = new String[2];
        g = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n6 = 0;
        String string2 = "\u00db\u00a2A&\u00d5\u00b6\u0019\u00f4\u00a6\u001e\u00baOE\u00fcvaV{\u00b9O\u00d4\u0017O\u0092";
        int n7 = "\u00db\u00a2A&\u00d5\u00b6\u0019\u00f4\u00a6\u001e\u00baOE\u00fcvaV{\u00b9O\u00d4\u0017O\u0092".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        e = lArray;
        f = new Integer[3];
        long unused0 = 0xE83298E6936A67L ^ l;
        decode2 = class_2960.method_60656("textures/gui/container/crafting_table.png");
    }

    @Override
    public void method_2383(class_1735 class_17352, int n, int n2, class_1713 object) {
        Rusherhack$143 c_D12DF5 = object2;
        Object object2 = object;
        object = c_D12DF5;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x45AF;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$143", exception);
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
            Rusherhack$143.c[n2] = Rusherhack$143.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$143.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$143" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3104;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$143", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$143.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$143.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$143" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 4;
            case 1 -> 20;
            case 2 -> 63;
            case 3 -> 16;
            case 4 -> 42;
            case 5 -> 33;
            case 6 -> 17;
            case 7 -> 18;
            case 8 -> 0;
            case 9 -> 45;
            case 10 -> 59;
            case 11 -> 11;
            case 12 -> 61;
            case 13 -> 24;
            case 14 -> 25;
            case 15 -> 46;
            case 16 -> 58;
            case 17 -> 22;
            case 18 -> 37;
            case 19 -> 8;
            case 20 -> 29;
            case 21 -> 62;
            case 22 -> 31;
            case 23 -> 51;
            case 24 -> 27;
            case 25 -> 10;
            case 26 -> 14;
            case 27 -> 36;
            case 28 -> 49;
            case 29 -> 47;
            case 30 -> 39;
            case 31 -> 38;
            case 32 -> 1;
            case 33 -> 54;
            case 34 -> 34;
            case 35 -> 32;
            case 36 -> 13;
            case 37 -> 5;
            case 38 -> 56;
            case 39 -> 9;
            case 40 -> 52;
            case 41 -> 3;
            case 42 -> 21;
            case 43 -> 53;
            case 44 -> 23;
            case 45 -> 26;
            case 46 -> 50;
            case 47 -> 30;
            case 48 -> 41;
            case 49 -> 44;
            case 50 -> 43;
            case 51 -> 35;
            case 52 -> 40;
            case 53 -> 12;
            case 54 -> 28;
            case 55 -> 48;
            case 56 -> 55;
            case 57 -> 6;
            case 58 -> 7;
            case 59 -> 19;
            case 60 -> 57;
            case 61 -> 15;
            case 62 -> 60;
            default -> 2;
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
        Rusherhack$143.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "\u001a\u0005U\u001b\u0015\u001c\u0006\u001fWG\u000f\b\u0016\u001c\u001cV\u000b\u0000\u0010\u0019F\u001b\u000e\u0004\u0005\u001b\u001c\u0394";
        objectArray[1] = "w<!UA|w<6\tMsmw6\u0017Mfj\u0006gB\u001a%";
        objectArray[2] = Integer.TYPE;
        Rusherhack$143.i[2] = "java/lang/Integer";
        objectArray[3] = "\f!1O\u0015a\f!&\u0013\u0019n\u0016j&\r\u0019{\u0011\u001btQO1[";
        objectArray[4] = "\u0017|/B\"\u0019\u001er,\u000ba\u0014\u0018r8\t|\u0012Zc+\u001c*\u001a\u001d}'B\u001d\u0013\u001aw'\u001e\u001f\u001f\u0004v.\u0005!\u0013";
        objectArray[5] = "\u0001?\u0001pN\f\u0001?\u0016,B\u0003\u001bt\u00162B\u0016\u001c\u0005Fm\u0011";
        objectArray[6] = Float.TYPE;
        Rusherhack$143.i[6] = "java/lang/Float";
        objectArray[7] = Void.TYPE;
        Rusherhack$143.i[7] = "java/lang/Void";
        objectArray[8] = "\u0004\u0016nML4\u0004\u0016y\u0011@;\u001e]y\u000f@.\u0019,)Z\u0010i";
        objectArray[9] = "\u00115M] ]\u00115Z\u0001,R\u000b~Z\u001f,G\f\u000f\bD}\u0007";
        objectArray[10] = "-uE\u001f\bG-uRC\u0004H7>R]\u0004]0O\u0002\u0004Q\u001b";
        objectArray[11] = "&\u0007:l\"B-\b+#CL&\u0003/y";
        objectArray[12] = "\u007fP(?\u001fR\u007fP?c\u0013]e\u001b?}\u0013Hbjo B";
        objectArray[13] = "S7\bS\n\u000bS7\u001f\u000f\u0006\u0004I|\u001f\u0011\u0006\u0011N\rKIQ";
        objectArray[14] = "\u000eR=\u0018KI\u000eR*DGF\u0014\u0019*ZGS\u0013h{\u0005\u0011\u0011";
        objectArray[15] = "`JwgD$|Pu;^0lS>*Z8jVdg_<\u007fT>\u0335";
        objectArray[16] = "A]|Ns\u001cA]k\u0012\u007f\u0013[\u0016k\f\u007f\u0006\\g9W-@";
        objectArray[17] = "{qZ\u001et_{qMBxPa:M\\xEfK\u001f\u0007 \u000f";
        objectArray[18] = "\u000b9\\;aq\u000b9Kgm~\u0011rKymk\u0016\u0003\u0019\"=,";
        objectArray[19] = "*:6/sk*:!s\u007fd0q!m\u007fq7\u0000s4/";
        objectArray[20] = "%\u0019[hY?9\u0003Y4C+)\u0000\u0012%G#/\u0005HhJ:#E{*D(+\u0007O";
        objectArray[21] = "p6iF\tA{9x\ttYh>q@";
        objectArray[22] = "#]L)\u0014G?GNu\u000eS/D\u0005d\t@)\u0001Nq\u0003\\8\u0001Xr\u0004A/]Be\u0003\u001c\u001fZIt\u0005@%MNu$S?J";
        objectArray[23] = "^\u001f\t)O\u0001\u001cE\u001b1 \u000e\u0001H\u0014$wY_\u001eHt ^Z\\\u0011'A\u001c\u0000N\t";
        objectArray[24] = "\u0007VUw\u000f\t\u001b\u0007_\u0006\u0137g\u001f\u0007\r<M\u001a\b^H";
        objectArray[25] = "NQ;Y0\u0017R\u00001( \u0018A_4\u007ftF\u0013\u0005X\u00111IJYh\u00197\u0017@";
        objectArray[26] = "\\Z\b\u0007\u000f=@\u000b\u0002v\u001f2ST\u0007!Kl\u000f\u000fkH\u0016cLK\u0017\u0014\u000bbS";
        objectArray[27] = "Ye/\u0003\u0016\u0018\u000707\u0007p\u001b\u000b!/X\u001c)_`s\u0003J~Vg=X\u0010\u0000\u0019#$[p";
        objectArray[28] = "'\r,\"ubl^:)\u00113v\u00021.Fd(UiB >}\u0004>:v'iP";
        objectArray[29] = "X=p//[\u0006hh+IX\nypt%j^8,/p=W?bt)C\u0018{{wI";
        objectArray[30] = "(\u0018'`\u007fqx\u001e,=\rt,Z\u00175r+'D'=tu-&'6\u007f|!Xhrf\u007fA";
        objectArray[31] = "wEt\u0017d71Pk\u0017U ,DiK\u0002ss\u0019=\u001cUut\u0017}Y>-'Ow";
        objectArray[32] = "\u0004T930=\r]-fY\u01d7m\u0000;l?e]\b=25\u0007";
        objectArray[33] = "z-&HPrqpvMlq}=vK\u0000C/\u007f)\u0017l~a>-F\u0003-p%x,Q+(1hG\u0011pw3\u0016";
        objectArray[34] = "7\u000e|6\u001d1g\bwko ?B!ZV$nV.j^\"0\\L";
        objectArray[35] = "h@O~0\u0005d\u0001\rv\u000b\u001fnEW!g-<\u0007\u000e\u007f\u000bC|\tQ$;KzW[Fa\u00163]\u000b jKcX7";
        objectArray[36] = " )\u0011Q\u001b\u00107pTkB\u0000&rM\u0007pSb,\u0017U'\u0000$u\u0013\u0017A\u001c;pIk]Va(\u0016\u0016J\u000f$\u0012";
        objectArray[37] = "FX\u007fK$M\u0013E \u0004\u001cX\u0010U$^pjG\u0014~\b$=F\u0010zIbV\u001eC\"C\u001cGF\u0012~\u0005aP\u001fWD\u0000c\r\u001bKt\beS\u0011)}F,[\u001f\u0019u@rQ}\u0015t\u0006 @\u0007Q\"V'=A\u0019{\u0005aG\u0005O+\u0002\u001c\u0004\u0002\u0019\"[,\f\u0004G(9%BMO&\t-D\u0013ED\u0000c\r\u001bKt\beS\u0011)}F,[\u001f\u0019u@rQ}\u0014{\u0001lC\u0016T ^n=";
        objectArray[38] = "_U\r\u0015\u001b;C\u0004\u0007d\u000b4P[\u00023_j\u0002\u000en]\u001ae[]^U\u001c;Q";
        objectArray[39] = "3k\u0014{(g/:\u001e\n?\t=h\u001ag91;p\r3Ve8l\u001aenc {N\n";
        objectArray[40] = "\u0013.3wj\u001f\u000f\u007f9\u0006z\u0010\u001c <Q.N@~P?kA\u0017&`7m\u001f\u001d";
        objectArray[41] = "\u0014=\u0014\u0014\b\f\u001ce\b\u0015f\u0010\u0012][\u0015\u001f\u0015\u001db\u0010F\t\u001e";
        objectArray[42] = "iaP+kMu0ZZ{Bfo_\r/\u00194:\u000bZ,\\;mQj$Zeg";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "peC-<q\u007f\"_5X<\u001esZ*alxoE/;\u0010s`Ct$vo\u007fF.X";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$143.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$143.h[n] = clazz = Class.forName(i[n]);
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
        Field field = Rusherhack$143.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$143.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$143.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$143.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$143.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$143.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$143.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$143.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$143.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$143.b(820917943208373L, 0L);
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
        Method method = Rusherhack$143.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$143.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$143.a(l, l2);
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
                clazz3 = Rusherhack$143.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$143.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$143.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$143.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$143.b(820917943208373L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$143.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$143.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$143.b(820917943208373L, 0L);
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
            if (c == 'r' || c == 'X' || c == 'j' || c == '\u00f3') {
                field = Rusherhack$143.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$143.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$143.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$143" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$143.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$143.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$143.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


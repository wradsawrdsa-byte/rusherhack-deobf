/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_640;
import org.rusherhack.client.GlobalsImpl;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.ListHudElement$ListItem$5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$110
extends ListHudElement$ListItem$5 {
    private final class_1297 string152;
    public final /* synthetic */ ListHudElementImpl field317;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] j;
    private static final String[] k;

    public Rusherhack$110(ListHudElementImpl c_3677EA, class_1297 object) {
        Rusherhack$110 c_A28A6E = object2;
        Object object2 = object;
        object = c_A28A6E;
        ((Rusherhack$110)object).field317 = c_3677EA;
        ((Rusherhack$110)object).string152 = object2;
    }

    @Override
    public int getColor(int n) {
        int n2;
        block12: {
            Rusherhack$110 c_A28A6E;
            int n3;
            block10: {
                Rusherhack$110 c_A28A6E2;
                block11: {
                    long l = b ^ 0x486E9C56B34CL;
                    String[] stringArray = ListHudElementImpl.field419();
                    n3 = n;
                    c_A28A6E2 = this;
                    try {
                        try {
                            try {
                                try {
                                    c_A28A6E = c_A28A6E2;
                                    if (stringArray != null) break block10;
                                    if (ListHudElementImpl.field423(c_A28A6E.field317).getValue() == ListHudElement$ColorMode.DYNAMIC) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw Rusherhack$110.a(class_1512);
                                }
                                n2 = ListHudElementImpl.field390(c_A28A6E2.field317).isRainbow() ? 1 : 0;
                                if (stringArray != null) break block12;
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$110.a(class_1513);
                            }
                            if (n2 == 0) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$110.a(class_1514);
                        }
                        return ((Color)((Object)Rusherhack$110.c("U", (Object)RusherHackAPI.colors(), (Object)Rusherhack$110.c("k", (Object)c_A28A6E2, (long)-7447487409052126348L, (long)l), (Object)((Object)Colors$ColorMode.STATIC), (long)-7447698083372746250L, (long)l))).getRGB();
                    }
                    catch (class_151 class_1515) {
                        throw Rusherhack$110.a(class_1515);
                    }
                }
                c_A28A6E = c_A28A6E2;
            }
            n2 = super.getColor(n3);
        }
        return n2;
    }

    @Override
    public boolean shouldRemove() {
        boolean bl;
        block5: {
            block6: {
                long l = b ^ 0x46869EE4395EL;
                String[] stringArray = ListHudElementImpl.field419();
                try {
                    try {
                        bl = this.field317.string101.contains(this.string152);
                        if (stringArray != null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$110.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$110.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public double method52() {
        long l = b ^ 0x949BA1F3E4L;
        return Globals.mc.field_1724.method_5739(this.string152);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public class_2561 getText() {
        class_5250 class_52502;
        block37: {
            int n;
            Object object;
            StringJoiner stringJoiner;
            Rusherhack$110 c_A28A6E;
            block31: {
                block32: {
                    int n2;
                    String[] stringArray;
                    long l;
                    block33: {
                        block34: {
                            int n3;
                            block38: {
                                block36: {
                                    Object object2;
                                    block35: {
                                        Rusherhack$110 c_A28A6E2;
                                        Object object3;
                                        block30: {
                                            boolean bl;
                                            block28: {
                                                block29: {
                                                    block26: {
                                                        block27: {
                                                            l = b ^ 0x2B6047E59EB8L;
                                                            stringArray = ListHudElementImpl.field419();
                                                            Rusherhack$110 c_A28A6E3 = c_A28A6E = object3;
                                                            class_52502 = class_2561.method_43470(c_A28A6E3.string152.method_5477().getString());
                                                            if (!((Boolean)c_A28A6E3.field317.field62.getValue()).booleanValue()) break block37;
                                                            long unused0 = 0x39332CA7F7189A8BL ^ l;
                                                            stringJoiner = new StringJoiner(RusherhackImpl15.string74("<enc:4bac54cc>"));
                                                            try {
                                                                bl = (Boolean)c_A28A6E.field317.field418.getValue();
                                                                if (stringArray != null) break block26;
                                                                if (!bl) break block27;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw Rusherhack$110.a(class_1512);
                                                            }
                                                            object3 = c_A28A6E.string152;
                                                            try {
                                                                bl = object3 instanceof class_1542;
                                                                if (stringArray != null) break block26;
                                                                if (!bl) break block27;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw Rusherhack$110.a(class_1513);
                                                            }
                                                            object = (class_1542)object3;
                                                            stringJoiner.add("x" + ((class_1542)object).method_6983().method_7947());
                                                        }
                                                        bl = (Boolean)c_A28A6E.field317.field160.getValue();
                                                    }
                                                    try {
                                                        if (stringArray != null) break block28;
                                                        if (!bl) break block29;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw Rusherhack$110.a(class_1514);
                                                    }
                                                    object3 = c_A28A6E.string152;
                                                    try {
                                                        bl = object3 instanceof class_1309;
                                                        if (stringArray != null) break block28;
                                                        if (!bl) break block29;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw Rusherhack$110.a(class_1515);
                                                    }
                                                    object = (class_1309)object3;
                                                    long unused1 = 0x63CC184CA727500DL ^ l;
                                                    stringJoiner.add(MathUtils.round((double)((class_1309)object).method_6032(), 3 & 4) + "HP");
                                                }
                                                try {
                                                    c_A28A6E2 = c_A28A6E;
                                                    if (stringArray != null) break block30;
                                                    bl = (Boolean)c_A28A6E2.field317.R.getValue();
                                                }
                                                catch (class_151 class_1516) {
                                                    throw Rusherhack$110.a(class_1516);
                                                }
                                            }
                                            try {
                                                if (bl) {
                                                    stringJoiner.add(MathUtils.round((double)c_A28A6E.string152.method_5739(Globals.mc.field_1724), 5 >> 2) + "m");
                                                }
                                            }
                                            catch (class_151 class_1517) {
                                                throw Rusherhack$110.a(class_1517);
                                            }
                                            c_A28A6E2 = c_A28A6E;
                                        }
                                        object3 = c_A28A6E2.string152;
                                        try {
                                            n = object3 instanceof class_1657;
                                            if (stringArray != null) break block31;
                                            if (n == 0) break block32;
                                        }
                                        catch (class_151 class_1518) {
                                            throw Rusherhack$110.a(class_1518);
                                        }
                                        object = (class_1657)object3;
                                        try {
                                            n = ((Boolean)c_A28A6E.field317.string85.getValue()).booleanValue() ? 1 : 0;
                                            if (stringArray != null) break block33;
                                            if (n == 0) break block34;
                                        }
                                        catch (class_151 class_1519) {
                                            throw Rusherhack$110.a(class_1519);
                                        }
                                        object2 = object3 = Globals.mc.field_1724.field_3944.method_2871(c_A28A6E.string152.method_5667());
                                        try {
                                            if (stringArray != null) break block35;
                                            if (object2 == null) break block36;
                                        }
                                        catch (class_151 class_15110) {
                                            throw Rusherhack$110.a(class_15110);
                                        }
                                        object2 = object3;
                                    }
                                    n3 = ((class_640)object2).method_2959();
                                    break block38;
                                }
                                n3 = -1;
                            }
                            int n4 = n3;
                            long unused2 = 0x209E05FF09F720E5L ^ l;
                            stringJoiner.add(n4 + "ms");
                        }
                        n = ((Boolean)c_A28A6E.field317.field56.getValue()).booleanValue() ? 1 : 0;
                    }
                    try {
                        if (stringArray != null) break block31;
                        if (n == 0) break block32;
                    }
                    catch (class_151 class_15111) {
                        throw Rusherhack$110.a(class_15111);
                    }
                    n = n2 = GlobalsImpl.field628.string15((class_1297)object);
                    try {
                        try {
                            if (stringArray != null) break block31;
                            if (n <= 0) break block32;
                        }
                        catch (class_151 class_15112) {
                            throw Rusherhack$110.a(class_15112);
                        }
                        long unused3 = 0x214CD4B655596D10L ^ l;
                        stringJoiner.add(n2 + "pops");
                    }
                    catch (class_151 class_15113) {
                        throw Rusherhack$110.a(class_15113);
                    }
                }
                n = stringJoiner.length();
            }
            if (n > 0) {
                object = class_2583.field_24360.method_10977(class_124.field_1080);
                class_2583 class_25832 = class_2583.field_24360.method_36139(c_A28A6E.field317.field158.getValueRGB());
                class_5250 class_52503 = class_2561.method_43470("I");
                class_52503.method_10852(class_2561.method_43470(RusherhackImpl15.string74("F")).method_27696((class_2583)object));
                class_52503.method_10852(class_2561.method_43470(String.valueOf(stringJoiner)).method_27696(class_25832));
                class_52503.method_10852(class_2561.method_43470(WindowViewHandlerBase.$("4")).method_27696((class_2583)object));
                class_52502.method_10852(class_52503);
            }
        }
        return class_52502;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1719;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$110", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            Rusherhack$110.d[n2] = Rusherhack$110.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$110.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$110" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 29;
            case 2 -> 26;
            case 3 -> 59;
            case 4 -> 2;
            case 5 -> 57;
            case 6 -> 39;
            case 7 -> 13;
            case 8 -> 56;
            case 9 -> 42;
            case 10 -> 53;
            case 11 -> 47;
            case 12 -> 16;
            case 13 -> 24;
            case 14 -> 33;
            case 15 -> 22;
            case 16 -> 50;
            case 17 -> 58;
            case 18 -> 46;
            case 19 -> 45;
            case 20 -> 20;
            case 21 -> 55;
            case 22 -> 49;
            case 23 -> 3;
            case 24 -> 18;
            case 25 -> 14;
            case 26 -> 35;
            case 27 -> 43;
            case 28 -> 27;
            case 29 -> 9;
            case 30 -> 17;
            case 31 -> 38;
            case 32 -> 63;
            case 33 -> 8;
            case 34 -> 1;
            case 35 -> 10;
            case 36 -> 41;
            case 37 -> 21;
            case 38 -> 11;
            case 39 -> 48;
            case 40 -> 51;
            case 41 -> 44;
            case 42 -> 61;
            case 43 -> 34;
            case 44 -> 28;
            case 45 -> 32;
            case 46 -> 31;
            case 47 -> 15;
            case 48 -> 12;
            case 49 -> 60;
            case 50 -> 52;
            case 51 -> 40;
            case 52 -> 5;
            case 53 -> 7;
            case 54 -> 23;
            case 55 -> 30;
            case 56 -> 4;
            case 57 -> 36;
            case 58 -> 54;
            case 59 -> 6;
            case 60 -> 62;
            case 61 -> 25;
            case 62 -> 19;
            default -> 37;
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
        Rusherhack$110.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "~Io\u0016\u0007r~IxJ\u000b}d\u0002xT\u000bhcs)\rR(";
        objectArray[1] = "a\u0002\n\u0014V)a\u0002\u001dHZ&{I\u001dVZ3|8O\b\u000f";
        objectArray[2] = "c\u0007\u0006Yy3h\b\u0017\u0016\u0004+{\u000f\u001e_";
        objectArray[3] = "6\u0003$\u0015\u001bu=\f5Zz{6\u00071\u0000";
        objectArray[4] = "z\u000bhq\u001bKz\u000b\u007f-\u0017D`@\u007f3\u0017Qg1-mO\u0015";
        objectArray[5] = "\n!2]G?\n!%\u0001K0\u0010j%\u001fK%\u0017\u001btF\u001cg";
        objectArray[6] = "?\u00127uj\u0010?\u0012 )f\u001f%Y 7f\n\"(rh7@";
        objectArray[7] = Float.TYPE;
        Rusherhack$110.k[7] = "java/lang/Float";
        objectArray[8] = "Of\u0014ib3Of\u00035n<U-\u0003+n)R\\Sv?";
        objectArray[9] = ")4D\u001c\fp)4S@\u0000\u007f3\u007fS^\u0000j4\u000e\u0007\u0006W";
        objectArray[10] = "!\b-}6C=\u0012/!,W-\u0011d0+D+T960B'\u0014-}\u0017S:\u000e#=#";
        objectArray[11] = "\u0006G>\u0004u\u0001\u001a]<Xo\u0015\n^wIk\u001d\f[-\u0004n\u0019\u0019Yw\u04f4";
        objectArray[12] = "-\u001dJ\u0017\u0006J1\u0007HK\u001c^!\u0004\u0003Z\u0018V'\u0001Y\u0017\u0015O+A^\\\u0000K+\u0001J\u00177P.\u0000_j\u0011K6\u0006C^";
        objectArray[13] = "E\u001dc7|FY\u0007akfRI\u0004*zbZO\u0001p7oCCAqp DC\u0001`vy\u001d}\u0006j}aD|\u0006anFRD\u000bh||qK\u001ca";
        objectArray[14] = Integer.TYPE;
        Rusherhack$110.k[14] = "java/lang/Integer";
        objectArray[15] = "_\u000bu]\b{_\u000bb\u0001\u0004tE@b\u001f\u0004aB14AP\"";
        objectArray[16] = "\n#$@Fe\u00169&\u001c\\q\u0006:m\r[b\u0000\u007f0\u000b@d\f?$@v\u007f\n=&\u000fZC\u0000%7\u0007Zw";
        objectArray[17] = ":\u0005Ajx\b&\u001fC6b\u001c6\u001c\b'f\u00140\u0019Rj\u0218";
        objectArray[18] = "e\\c6'znSryKy`Qp6g";
        objectArray[19] = Boolean.TYPE;
        Rusherhack$110.k[19] = "java/lang/Boolean";
        objectArray[20] = "N!\u001d6dSR;\u001fj~GB8T{zOD=\u000e6\u007fKQ?T\u0292";
        objectArray[21] = "\u0013W\u0005_\u001a\u007f\u0013W\u0012\u0003\u0016p\t\u001c\u0012\u001d\u0016e\u000em@DF";
        objectArray[22] = "\u0004\u001eQBS4\u0018\u0004S\u001eI \b\u0007\u0018\u000fN3\u000eBC\u0018H-\u0018B{\rU)>\u0018_\u0000R";
        objectArray[23] = Double.TYPE;
        Rusherhack$110.k[23] = "java/lang/Double";
        objectArray[24] = ")kG\u0012\t~7c]]r^\nN";
        objectArray[25] = ",'PP>2,'G\f2=6lG\u00122(1\u001d\u0015Ijb";
        objectArray[26] = "5mU\u007fK\u001c5mB#G\u0013/&B=G\u0006(W\u0010d\u0012G";
        objectArray[27] = "*\u001aA\u007f _*\u001aV#,P0QV=,E7 \u0003by";
        objectArray[28] = "o{@t2Co{W(>Lu0W6>YrA\u0002no";
        objectArray[29] = "5i\u0017(N,+a\rg3--a\u000f.*66f\u0004;";
        objectArray[30] = "`Vn.D:\u0015ve!Uuhnv&\\<\u0000";
        objectArray[31] = "-@\u0012\u000e\u0013R1Z\u0010R\tF!Y[C\rN'\\\u0001\u000e\u0000W+\u001c2L\u000eE#^\u0006";
        objectArray[32] = "J\u001b\u0010~\u00141V\u0001\u0012\"\u000e%F\u0002Y3\n-@\u0007\u0003~\u03a2";
        objectArray[33] = "\"Lz=\u001eX)Ckrs\\)__9AA-Co9";
        objectArray[34] = "\u0010\u0004\ttl\\\f\u001e\u000b(vH\u001c\u001d@9q[\u001aX\u001d?j]\u0016\u0018\tt[G\n\u001b=?j]\u0016\u0018\t";
        objectArray[35] = "[2?\u0004UgF'g&\u0014j^!";
        objectArray[36] = ",E0i;<0_25!( \\y$% &Y#i(9*\u0019\u00052:!&E\u001f&*\"\u0002g\u001e";
        objectArray[37] = "\u0003_BSvR\u001fE@\u000flF\u000fF\u000b\u001ehN\tCQSeW\u0005\u0003V\u0004wS\t@\u000b>kK\u0003_V";
        objectArray[38] = "F2\u0017\u000eU\nZ(\u0015RO\u001eJ+^CK\u0016L.\u0004\u000eF\u000f@n\u0016EF\u000b\\2\u0015\u000eO\nMn<IT\u000ba5\u0014eK\u001aD%\u001eT\u0003<F,\u001fRj\u0010M%";
        objectArray[39] = "`^K:\u007fn|DIfezlG\u0002warjBX:lkf\u0002_m~ojA\u0002Wbw`^_0NtcC^Yb\u007fj";
        objectArray[40] = "\u0012\\#H\r\u001d\fT9\u0007k\t\u000bU\u0006LW";
        objectArray[41] = "~\n&?\u0000/ Wz|=u/\u0012y&QG|V\"{=-r\u0002`1Tr.\r{A";
        objectArray[42] = "3y}\u0006tdn)x\u0006\u0013pa:]\u000fwbaF9\u0002n`b7m\u001d)q\f";
        objectArray[43] = " A\u0005$7Nj\u0019\u001e/V\u01ad\u0010L\u0005'=\u000e!\u0006\u0018xn";
        objectArray[44] = "yAfA}G9\u001f\"\u001d\u0001[H\u001e#\u001dy\u000bxChGxwr\u001dy\u0006}G/V#\u0007\u0001";
        objectArray[45] = "S?r\u0010\r\u0002\u0019gi\u001bl\u03a5c2,\u0015\n\u001d\u001dxt\u000e\u0001|Sat\u001dRM\u0019|+Nl";
        objectArray[46] = "w\u0014\u0016sgu=\tI Y+*\u000b-q=9*-<RY-v\u001d\u001a%b' HN\u0018";
        objectArray[47] = "\u0011(*\u001726\u0019tjl56\u000ev;;boS*W\u001ea*\u0018{6\u0016=j";
        objectArray[48] = "sT\u000f\u000e\\M9\f\u0014\u0005=\u03f9C\u0003\\UOZ#S\u0014\u0011_";
        objectArray[49] = "%b6/M\u0005o:-$,!\u00155et^\u0012ue-0N";
        objectArray[50] = "\u001dU?` \u001aLT#i\u001e\u0016\u0011C\"kw\u001a(M\"{s|\u001a\u001a)cr\r\u000b\u0018<6\u001e";
        objectArray[51] = "-_mV0].U,F^\f@\tl\u0005`]/\u0003x\u000ece-\u001f&\nf\n'\u000b-\t^";
        objectArray[52] = "0\n\u0011Ta;aRZ\u000fY&9\u0011M^Y3:S\u001aU?g`\u0000N20m4\u0005\u0016\t:;aQ+]=co\u000bM\tg0;l";
        objectArray[53] = "\u0004FcIbEN\u001exB\u0003\u00c64\u00110\u0012qRTAxVa";
        objectArray[54] = "O5aoAO_26d,\u050e$04&^\u0018\u001e 3qU";
        objectArray[55] = "I8;\u001a\u0019[\u0003` \u0011x\u01b5yohA\nL\u0019? \u0005\u001a";
        objectArray[56] = "^W>\u0000:eMQ0G\u000bgQF0\u001egU\u0006\u000bmH\u000bk\rP9D0a[\u0005my";
        objectArray[57] = "/xX\u001a(f,r\u0019\nF\u0513BxOH93.&IC ";
        objectArray[58] = "P,yn$\u0002Xj+:Z_T) 26m\u0000mph`:\u0005o*4;G_00/ZS@l{+b[\u0006>/U";
        objectArray[59] = "&ouwq0l7n|\u0010\u03b1\u00166/+b#o \u007fn\u007fN";
        objectArray[60] = "\u007f\u001a{b] :Y|l\"\"j\u001f]z^,{\u0012[{F*}c+q\u00122j\u000fuw\u0019+\u0007\u0019+u\u0012\"=[o!PM`\u001amfO+gZ~c\"";
        objectArray[61] = "1\u001aF9\u0012?s^\u0012{}^\u0017hsH6\u00051\u001aF9\u0012?s^\u0012{";
        objectArray[62] = "#6$[\u0003!&k?:\u0004>u77mPc#mc:Q:g22DTg|";
        objectArray[63] = "\u0018a^.fxG @\"\u0004\u02a5}k\u0004p|5M6O*}IGh^kxy\u001a#\u0004j\u0004";
        objectArray[64] = "sV\u0001\u0010E\u0011)\t\u001b\u000b$\u0003\"\u00100\r^\r)\u0003kK\u001d\u000f7\u0010[\u0016VU6l";
        objectArray[65] = "g\n\u0004F#7bW\u001f'/$ \u000f\u001cK\u001dpd^D\u0018J;f\u0012\u0000N+3:R{\u001c/6=\u0006\u0005\u0019r-\\";
        objectArray[66] = "A\u0011\u0011D=.\u001cZKEA`\u0012L\u000fQ\u0006p{\u0012\u0016A>p\nF\t\u0006/\u001eA\u0011\u0011D=.\u001cZKEA";
        objectArray[67] = "}gx\u0017q\u0004#as\u000e\u001c\r+v(\u000fp?{6wW\u001cT|`)\ta\u000e#z2h";
        objectArray[68] = "q`|@o9!&9Z\r*-t'IZ}s#\u007f%3-vrr^`\" w";
        objectArray[69] = "_e+h\u001at\u0015=0c{\u03fcohum\u001dk\u0011\"-v\u0016\n\t$+3FrU(4a{";
        objectArray[70] = "P\tq]v(\u001a\u0014.\u000eHx\u001b0}W.s\u0007\u0015\u0014Zvv\u0005\u0006eKtcPj";
        objectArray[71] = "nw\u0002i`bqt_h^rq|\u0004u%\u0019na\bq!t+\"\u000f\u007f^";
        objectArray[72] = ",\tkxE&$O9,;{(\f2$WI\u007fOlr\u0005\u001e~\u0015-\"R`{H6CRg|K,{Z!.\u001fR";
        objectArray[73] = "\u0012\u0011\u0001[\u001cN\u0002\u0016VPq\u015fyDW\u0019\u000e\u0019\u0015\u001aQ\u0012\u0017t\u0010NP@LO\u001a\u0018\u0005\u0014q";
        objectArray[74] = "\u0015As\r7DO\u001ei\u0016V\\D\u0007y\u000b:n\u0015@%Sn9\u0013Bz\u0014*\tN\t \u0015VPPB\"\u0012nX\u0016\u0010vl";
        objectArray[75] = "4)\u001abv8j/\u0011{\u001b1b8Jzw\u00032z\u0014\"\u001b4><\u0012`{2r<\u001a\u001d";
        objectArray[76] = "\u001ehZ~!b\u0001g^yS;\u0013qQe?\tA<\r=S7OgX?h=\u00192\f\u0002";
        objectArray[77] = "\u001be\u000fHVq\u0014b\b\u00170*\u0017uQL\\\u0018D8\u0001\u00100/\u001fbMY\f0\u0010fJ+";
        objectArray[78] = "a\u0017|K.d}Y\u007fXBj|\u0000=I#g`f{D?~u\u0017/[xo\u001b\n\u007fO'mj\u001b}Zr\u0001";
        objectArray[79] = "\u000ec_`\u00079\ri\u001epi\u0296ch\u0018a\u000f`\u001d\"@z\u0004";
        objectArray[80] = "wht\r\u0018?=0o\u0006y\u0149G?'V\u000b('oo\u0012\u001b";
        objectArray[81] = "\u001f\u0002\u0018\u0007`?\u001a_\u0003fl,X\u0007\u0000\n^z\u001a^\\W\t(\u0015\r\u000e[2\"CXZf2$[\u0006\u000e\u00187y@g";
        objectArray[82] = "\u0016(He\u001aIEyK`sV\u0019kJ;\u001fdN'\u0015esSEo\u0012!\u0013U\to\u001a\\\u0011^\u001an\u001b;\u0002X\u0014)*";
        objectArray[83] = "+p\u001b9\u001btvb\u0012#k(%|\u001a \u000bL!+\u001f5Vw+}Jak";
        objectArray[84] = "gV\u0003w\"\t`\u0016\u0010rO\u0000mS$B\u0005oi\u001e\u0014drTcHA0O";
        objectArray[85] = "P\u0005q1\u001aI\u000e\u0003z(w@\u0006\u0014!)\u001brVWz\u007fw\u001e\u0006X>#\u001b@\u0000S'NJ\u0015\u0007\u00111'\u0015I\b\nA";
        objectArray[86] = "/P3F=z|_eC\fopTmA[: \u00055-n>s\u0000`W=op\u0005";
        objectArray[87] = "vc\u00002KR%lV7zL%vZ>\u0016~u5\u0001hz\u0012%:E4\u0016L#1\\YG\u0019$sJ0\u0018E+h:";
        objectArray[88] = "&R|\u0007G\u0003c[=\r#1\u000efE!b6_Y~\u0014@\u0019!\u001cwUJ";
        objectArray[89] = "^Mv\u0012?\u001d\u0004]r\u000bN\bQ<!\u0002q\bXAqD4\u0012";
        objectArray[90] = "`0\u000f\t_y=\"\u0006\u0013/(o6a\nM?n?\u000f\u0001U=fZ\u0002\u0006A$sb_\u0014H>\u0003";
        objectArray[91] = "/>lB49efwIU\u03ba\u001fi?\u0019'.\u007f9w]7";
        Object[] objectArray2 = objectArray;
        objectArray[92] = "/\u0010.bCReH5i\"\u0400\u001fW<9I@zKr:Z";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$110.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$110.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$110.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$110.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$110.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$110.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$110.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$110.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$110.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$110.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$110.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$110.f(264784768186839L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$110.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$110.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$110.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$110.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$110.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$110.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$110.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$110.f(264784768186839L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$110.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$110.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$110.f(264784768186839L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == 'e' || c == '\u00cc' || c == '\u00b5') {
                field = Rusherhack$110.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$110.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$110.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$110" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$110.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$110.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


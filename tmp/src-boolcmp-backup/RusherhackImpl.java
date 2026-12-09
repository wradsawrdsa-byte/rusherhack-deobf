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
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.ThemeBaseImpl;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.local.LocalAccess;

public abstract class RusherhackImpl
extends class_437 {
    private final class_437 field29;
    private static final long a = RusherhackImpl47.a(2588868608310775262L, 1750818473933689154L, MethodHandles.lookup().lookupClass()).a(127217067026423L);
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    @Override
    public void method_25393() {
        RusherhackImpl c_00B5FB;
        block5: {
            block6: {
                long l = a ^ 0x3A556271DD65L;
                int n = GlobalsImpl8.field501();
                try {
                    try {
                        c_00B5FB = this;
                        if (n != 0) break block5;
                        if (c_00B5FB.field29 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl.a(class_1512);
                    }
                    this.field29.method_25393();
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl.a(class_1513);
                }
            }
            c_00B5FB = this;
        }
        super.method_25393();
    }

    @Override
    public void method_25419() {
        long l = a ^ 0x79A35356B143L;
        Globals.mc.method_1507(this.field29);
    }

    @Override
    public void method_25394(class_332 object, int n, int n2, float f) {
        block5: {
            long l;
            block6: {
                l = a ^ 0x7E70763180F8L;
                CallSite callSite = RusherhackImpl.b("\u00fb", (long)-8534299220313903655L, (long)l);
                RusherhackImpl c_00B5FB = object2;
                Object object2 = object;
                object = c_00B5FB;
                try {
                    try {
                        if (callSite == false) break block5;
                        if (RusherhackImpl.b("\u00d6", (Object)object, (long)-8532509765152617882L, (long)l) != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RusherhackImpl.b("\u00fb", (Object)class_1512, (long)-8532859125386144016L, (long)l);
                    }
                    RusherhackImpl.b("G", (Object)RusherhackImpl.b("\u00d6", (Object)object, (long)-8532509765152617882L, (long)l), (Object)object2, (int)-1, (int)-1, (float)f, (long)-8532735201435440119L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RusherhackImpl.b("\u00fb", (Object)class_1513, (long)-8532859125386144016L, (long)l);
                }
            }
            RusherhackImpl.b("G", (Object)RusherhackImpl.b("G", (Object)object2, (long)-8532220358245700401L, (long)l), (float)0.0f, (float)0.0f, (long)-8532108704759010784L, (long)l);
            RusherhackImpl.b("G", (Object)object, (Object)object2, (int)n, (int)n2, (float)f, (long)-8534155140433302348L, (long)l);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean method_25421() {
        long l = a ^ 0x48AFC44F5436L;
        int n = GlobalsImpl8.field501();
        try {
            class_437 class_4372;
            try {
                class_4372 = this.field29;
                if (n != 0) return class_4372.method_25421();
                if (class_4372 == null) return false;
            }
            catch (class_151 class_1512) {
                throw RusherhackImpl.a(class_1512);
            }
            class_4372 = this.field29;
            return class_4372.method_25421();
        }
        catch (class_151 class_1513) {
            throw RusherhackImpl.a(class_1513);
        }
    }

    @Override
    public void method_25420(class_332 object, int n, int n2, float f) {
        block8: {
            long l;
            block9: {
                l = a ^ 0x118D1BF4D27FL;
                int n3 = GlobalsImpl8.field501();
                RusherhackImpl c_00B5FB = object2;
                Object object2 = object;
                object = c_00B5FB;
                try {
                    try {
                        try {
                            if (n3 != 0) break block8;
                            if (((Boolean)ThemeBaseImpl.field561.getValue()).booleanValue()) {
                            }
                            break block9;
                        }
                        catch (class_151 class_1512) {
                            throw RusherhackImpl.a(class_1512);
                        }
                        if (((Boolean)ThemeBaseImpl.string145.getValue()).booleanValue()) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1513) {
                        throw RusherhackImpl.a(class_1513);
                    }
                    RenderImpl7.field479.field543();
                    RenderImpl7.field479.field325(0.0f, 0.0f, Globals.mc.method_22683().method_4486(), Globals.mc.method_22683().method_4502());
                    RenderImpl7.field479.decrypt2();
                    RenderImpl7.field479.string147((Integer)ThemeBaseImpl.method47.getValue());
                    return;
                }
                catch (class_151 class_1514) {
                    throw RusherhackImpl.a(class_1514);
                }
            }
            Object object3 = object;
            ((class_332)object2).method_25296(3 >> 2, 3 >> 2, ((class_437)object3).field_22789, ((class_437)object3).field_22790, (int)-1072689136, (int)-804253680);
        }
    }

    public RusherhackImpl(class_2561 class_25612, class_437 class_4372) {
        RusherhackImpl c_00B5FB = class_4373;
        class_437 class_4373 = class_4372;
        class_4372 = c_00B5FB;
        class_4372(class_25612);
        ((RusherhackImpl)class_4372).field29 = class_4373;
    }

    @Override
    public void method_25410(int n, int n2) {
        RusherhackImpl c_00B5FB;
        int n3;
        block4: {
            RusherhackImpl c_00B5FB2;
            block5: {
                long l = a ^ 0x7A7FA0F24234L;
                int n4 = GlobalsImpl8.field501();
                n3 = n2;
                c_00B5FB2 = this;
                try {
                    try {
                        c_00B5FB = c_00B5FB2;
                        if (n4 != 0) break block4;
                        if (c_00B5FB.field29 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl.a(class_1512);
                    }
                    RusherhackImpl c_00B5FB3 = c_00B5FB2;
                    c_00B5FB3.field29.method_25410(c_00B5FB3.field_22789, c_00B5FB2.field_22790);
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl.a(class_1513);
                }
            }
            c_00B5FB = c_00B5FB2;
        }
        super.method_25410(n, n3);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        f = new Object[52];
        g = new String[52];
        RusherhackImpl.a();
        e = new HashMap(13);
        long l = a ^ 0x17915FEBF665L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00b0j\rG\u0099\u0014u\u00e7\u00a4>\u00c1\u00d5\u00a3_\u00ad2";
        int n2 = "\u00b0j\rG\u0099\u0014u\u00e7\u00a4>\u00c1\u00d5\u00a3_\u00ad2".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        c = lArray;
        d = new Integer[2];
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7C7B;
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherhackImpl.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherhackImpl.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 18;
            case 1 -> 4;
            case 2 -> 47;
            case 3 -> 59;
            case 4 -> 3;
            case 5 -> 54;
            case 6 -> 14;
            case 7 -> 42;
            case 8 -> 44;
            case 9 -> 23;
            case 10 -> 22;
            case 11 -> 33;
            case 12 -> 8;
            case 13 -> 5;
            case 14 -> 16;
            case 15 -> 1;
            case 16 -> 61;
            case 17 -> 50;
            case 18 -> 12;
            case 19 -> 29;
            case 20 -> 53;
            case 21 -> 9;
            case 22 -> 20;
            case 23 -> 19;
            case 24 -> 35;
            case 25 -> 38;
            case 26 -> 25;
            case 27 -> 15;
            case 28 -> 58;
            case 29 -> 60;
            case 30 -> 27;
            case 31 -> 34;
            case 32 -> 48;
            case 33 -> 43;
            case 34 -> 13;
            case 35 -> 31;
            case 36 -> 46;
            case 37 -> 56;
            case 38 -> 30;
            case 39 -> 62;
            case 40 -> 7;
            case 41 -> 28;
            case 42 -> 17;
            case 43 -> 36;
            case 44 -> 32;
            case 45 -> 21;
            case 46 -> 10;
            case 47 -> 24;
            case 48 -> 63;
            case 49 -> 40;
            case 50 -> 41;
            case 51 -> 0;
            case 52 -> 55;
            case 53 -> 11;
            case 54 -> 39;
            case 55 -> 57;
            case 56 -> 45;
            case 57 -> 49;
            case 58 -> 6;
            case 59 -> 26;
            case 60 -> 52;
            case 61 -> 37;
            case 62 -> 51;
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
        RusherhackImpl.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "\fPP\u001e*\u001a\u0010JRB0\u000e\u0000I\u0019S4\u0006\u0006LC\u001e1\u0002\u0013N\u0019\u046e";
        objectArray[1] = "1;n\u0018X\u00001;yDT\u000f+pyZT\u001a,\u0001.\u0005\u0002";
        objectArray[2] = "ZxB!}#ZxU}q,@3Ucq9GB\u0005> ";
        objectArray[3] = Void.TYPE;
        RusherhackImpl.g[3] = "java/lang/Void";
        objectArray[4] = "#kp\th*?qrUr>/r9Dv6)wc\t{/%7PKu=-ud";
        objectArray[5] = "FFGR\u0011YFFP\u000e\u001dV\\\rP\u0010\u001dC[|\u0002IM";
        objectArray[6] = "pGz;\u0000\u0013l]xg\u001a\u0007|^3v\u001e\u000fz[i;\u001b\u000boY3\u0106";
        objectArray[7] = Integer.TYPE;
        RusherhackImpl.g[7] = "java/lang/Integer";
        objectArray[8] = Boolean.TYPE;
        RusherhackImpl.g[8] = "java/lang/Boolean";
        objectArray[9] = "\u001c$Z~sq\u0000>X\"ie\u0010=\u00133mm\u00168I~hi\u0003:\u0013\u0514";
        objectArray[10] = "A'],5G]=_p/SM>\u0014a(@K{Ig3FG;],\u0005]A9_c)aK!Nk)U";
        objectArray[11] = "\f\u0012,5^\u000f\u0010\b.iD\u001b\u0000\u000bex@\u0013\u0006\u000e?5E\u0017\u0013\feiI\u0014\u0007\u000595\u0241";
        objectArray[12] = "B\u0004af=\f^\u001ec:'\u0018N\u001d(+ \u000bHXu-;\rD\u0018af\u001c\u001cY\u0002o&(";
        objectArray[13] = "P\u0010z@R\u0004[\u001fk\u000f3\nP\u0014oU";
        objectArray[14] = "\u0000*\u0007\u0011n\u0001\u0000*\u0010Mb\u000e\u001aa\u0010Sb\u001b\u001d\u0010B\u000f7Y";
        objectArray[15] = "AF\u0014guk]\\\u0016;o\u007fM_]*hlK\u001a\u0000,sjGZ\u0014gIkCV\u0016;T{Z@\u001a'`";
        objectArray[16] = Float.TYPE;
        RusherhackImpl.g[16] = "java/lang/Float";
        objectArray[17] = "\\\u0015N\u0000JHW\u001a_O-JB\u0011_\u0004\u0016";
        objectArray[18] = "\u001c11\u0012\u0015\u0004\u0017> ]y\u0007\u0019<\"\u0012U";
        objectArray[19] = "h*y\u001da\u000fh*nAm\u0000ran_m\u0015u\u0010>\u0000>";
        objectArray[20] = "[a4KIMY\u007f}(BVFz+V[\u0010R@'\u0004@I";
        objectArray[21] = "^A>Vz<\\_w5q'CZ!KhaW";
        objectArray[22] = "\u0003.\u001922=A5@|R\u057e=nHv-%\u0002(Xvi";
        objectArray[23] = "\u0012zH' |Pa\u0011i@\u04f5,:\u0019c?d\u0013|\tc{";
        objectArray[24] = "1Fi~V*|Y#;n\u041d\u000e\u001cw}\u0016rnQh7S";
        objectArray[25] = "oV<F&A>\u001b*\u0015\\\u00122X\u000b\u00158\u00002$dBdC&[n\u0017.\u0005_";
        objectArray[26] = "2S0@BL?R/T?Mn^(VS\u007f?\u001ex\u000f?\u0015m\\$P[C=F'1";
        objectArray[27] = "x\n\u001d>p\u00195\u0015W{H\u0545GR\b8$\u0018#\u0004X\"'y}Q\u0005)t\u0017)\u0001\b~H";
        objectArray[28] = "Wy\u0006IQ\u0004\u001afL\fi\u02c1hv\u0005X\t\u0004R,FLRd\u0002d\u0014Q\t^X'\u0000\ni\u000e\u0010u\u001dQSTSaF1\u0003\u001c\u0001|\u001d\u000bY_\u0015'}\u000bW\u0007\u0007 \u0013_\u0007\nP\u001c";
        objectArray[29] = "=hPr\u007f03'R%O.0$ju+2;X\tr1#7<_\"+ V";
        objectArray[30] = " .<'wrm1vbO\u04cb\u001fqy< .q%)1w\u0012";
        objectArray[31] = "A\u0018P\u001byJ\u0010MJ\u001c\u001d_JCV\ntSsMV\u001ap5\u0010U\u000eYl\t\u0017]RY\u001d";
        objectArray[32] = "\u0010Q\u000e%H2\u0001X\u001b4!,\u0011U\u0005.M\u001eF\u0014_x\u001fIAG\u001b%@-\u0017\u0017\u0001&!t\u0012W\t(E\"BM\nI\u001c'\u0002E\u0004-Jw\u0018FetO7\u0010H\u0001\"\u001f-\u0013)X'_%\u001dM\u000ewE&|\u0014\u000b7M(\u0018B[-NIF\u0017\u0006&\u001d'\u0012G\u000bq!";
        objectArray[33] = "cBu\u007fLh0\u001e\u007f\u0012\u0019h1FrEM3c\u0013&\u0012Jg\"N\u007fv\u001c78M";
        objectArray[34] = "T)*\u007f@A\u0007u \u0012\u0015A\u0006--EA\u001aTyp\u0012FN\u0015% v\u0010\u001e\u000f&";
        objectArray[35] = "\u0018Z;_-4\u001b_`\rF>L\u001dbQ*\f\u001b\\9\u0007}[\u001b_aYz5O\u000fl\u000eF";
        objectArray[36] = "\u0018i4T`kUv~\u0011X\u0178'6qO77Ib!B`\u000b";
        objectArray[37] = "*\u0015'r\u0016:yI-\u001fD[)OszU>qD&p-g/J)gH?$\u001f#\u001f";
        objectArray[38] = "v7\u0011\u001dq\u001du2JO\u001a\u0017\"pH\u0013v%u1\u0014N#rr}\u0014JkNuuHJ\u001a";
        objectArray[39] = "\u001b\u001cc^{\u0005\u0018\u00198\f\u0010\u000fO[:P|=\u0018\u001aa\u0006,jN_1[y\u0011_V$J\u0010WLY6Vt\u0001\u001cC57-\u0004\\K;S{TFHZ]h\u0003BG`\u0007+\u0017\u0019'`\ts\u0005\u001eI4Y~R\"";
        objectArray[40] = "N\u001d\u0012a1\u001c\u001dA\u0018\f\u00cf}HF@ea\u0012KC\u001b7";
        objectArray[41] = "X\u0013l\u0005,S\u0003Pm\u0003E\u04b7d\u001fh\u001f)L\u0000I8\u0005*-";
        objectArray[42] = "`qIp\u0011V\"j\u0010>q\u046f^dNs\u0017\r,hEuA";
        objectArray[43] = "BT\u0004hx,OU\u001b|\u0005-\u001eY\u001c~i\u001fO\u0018D#\u0005u\u001d[\u0010xa#MA\u0013\u0019";
        objectArray[44] = "P>SkHAA7Fz!_Q:X`Mm\u0001\u007f\u0004;\u0011:Q{\u00018GY\u00074H|!";
        objectArray[45] = "d*I\u0007sF=+\u0017M\u0012B3nF\u0012~pd(\u0018E)'oc^\u0004oCbbA\u0010\u0012";
        objectArray[46] = ">Lh\u0018rzh\u0003!\\\u0014e)\u00187\\pp/\u001cQMlp3\u0011k\u0017/dhq;_}y3Ka\u001ci\"S\u001c!Mu$-\t6\u0017q\u0019";
        objectArray[47] = "\u0000D\u001b[S6YEE\u001122W\u0000\u0014N^\u0000\u0003AL\u00162n\u0001E\u001dB]m\u0004\u001eO)\biY\u0013HG\\9TDt";
        objectArray[48] = "nO?}@&mJd/+,:\bfsG\u001emI:-\u0013Ij\u001axxJ-<Jb{+t9\njuO\"i\u0010i\u0014\u0011w4\u001b:zE'9L\u0006";
        objectArray[49] = "Ed)LJ^\u001e'(J#\u03ddyh-VOA\u001d>}LL ";
        objectArray[50] = "k0\bRIho$\u0005Np|:OP\u000f\u001fk0.\t\u000eA!";
        Object[] objectArray2 = objectArray;
        objectArray[51] = "X}ZoyA\u000b!P\u0002'M\u001b}Vn\u0015\u001aZ!\u000b:BL\u001fv]k9]\u0016cL\u0002\u007fN\u0019qPf)\u001e\u0003r1?,^\u000b|Ui|D\b\u001d[z+@\u0007'\u00019?\u001bg'\u000fa-\u001c\ts_lz ";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl.f[n] = clazz = Class.forName(g[n]);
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
        Field field = RusherhackImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl.b(930980956179589L, 0L);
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
        Method method = RusherhackImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl.a(l, l2);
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
                clazz3 = RusherhackImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl.b(930980956179589L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl.b(930980956179589L, 0L);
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
            if (c == '\u00d6' || c == 't' || c == '\u00dd' || c == '\u00c6') {
                field = RusherhackImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


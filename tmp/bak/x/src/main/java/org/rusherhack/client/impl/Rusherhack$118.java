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
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.Rusherhack$13;
import org.rusherhack.client.impl.ClickableImpl;
import org.rusherhack.client.impl.RusherhackImpl18;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$118
extends ClickableImpl {
    private final IGraphic field176;
    private final Rusherhack$13 string107;
    private final double method34;
    private final String invoke12;
    private final Function<Rusherhack$13, Boolean> field197;
    private long string122;
    private static final long a = RusherhackImpl47.a(769033063471625060L, 5491944007690017288L, MethodHandles.lookup().lookupClass()).a(130101243732863L);
    private static final long[] c;
    private static final Long[] e;
    private static final Map f;
    private static final Object[] i;
    private static final String[] j;

    @Override
    public void render(RenderContext object, double d, double d2) {
        CallSite callSite;
        long l;
        block5: {
            block6: {
                Object object2;
                l = a ^ 0x236AB1BBDE39L;
                Rusherhack$118 c_A915B1 = object2;
                object2 = object;
                object = c_A915B1;
                CallSite callSite2 = Rusherhack$118.c("\u00a3", (long)-6245189492695308751L, (long)l);
                Object object3 = object2 = Rusherhack$118.c("\u00df", (Object)object, (long)-6243945780298809434L, (long)l);
                Rusherhack$118.c("\u00df", (Object)object3, (double)Rusherhack$118.c("\u00c7", (Object)object, (long)-6245316700524865151L, (long)l), (double)Rusherhack$118.c("\u00c7", (Object)object, (long)-6243986529228292459L, (long)l), (double)Rusherhack$118.c("\u00df", (Object)object, (long)-6243169808032195784L, (long)l), (double)Rusherhack$118.c("\u00df", (Object)object, (long)-6245026803810099057L, (long)l), (float)2.0f, (int)Rusherhack$118.c("\u00df", (Object)Rusherhack$118.c("G", (long)-6244141648223602902L, (long)l), (long)-6243678601767178386L, (long)l), (int)Rusherhack$118.c("\u00df", (Object)Rusherhack$118.c("\u00df", (Object)Rusherhack$118.c("G", (long)-6245109952126013838L, (long)l), (long)-6243194745679463685L, (long)l), (long)-6243678601767178386L, (long)l), (long)-6244221055423640447L, (long)l);
                Rusherhack$118.c("\u00df", (Object)object3, (Object)Rusherhack$118.c("\u00c7", (Object)object, (long)-6242201295836280228L, (long)l), (double)Rusherhack$118.c("\u00c7", (Object)object, (long)-6245316700524865151L, (long)l), (double)Rusherhack$118.c("\u00c7", (Object)object, (long)-6243986529228292459L, (long)l), (double)Rusherhack$118.c("\u00df", (Object)object, (long)-6243169808032195784L, (long)l), (double)Rusherhack$118.c("\u00df", (Object)object, (long)-6245026803810099057L, (long)l), (long)-6242141928522245044L, (long)l);
                CallSite callSite3 = callSite2;
                reference var9_6 = Rusherhack$118.c("\u00a3", (long)-6243422281127110602L, (long)l) - Rusherhack$118.c("\u00c7", (Object)object, (long)-6244066514847984778L, (long)l);
                try {
                    reference tmp0 = var9_6 - Rusherhack$118.a("m", (int)27760, (long)(0x6BD5B5EB6E151EA3L ^ l));
                    callSite = tmp0 == 0 ? 0 : (tmp0 < 0 ? -1 : 1);
                    if (callSite3 == false) break block5;
                    if (callSite > 0) break block6;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$118.c("\u00a3", (Object)class_1512, (long)-6243564830641804390L, (long)l);
                }
                float f = 1.0f - (float)(var9_6 - Rusherhack$118.a("m", (int)6534, (long)(0xCD1DDA22905EB54L ^ l))) / 1000.0f;
                Rusherhack$118.c("\u00df", (Object)object2, (Object)Rusherhack$118.c("G", (long)-6244911407224810406L, (long)l), (double)Rusherhack$118.c("\u00c7", (Object)object, (long)-6245316700524865151L, (long)l), (double)Rusherhack$118.c("\u00c7", (Object)object, (long)-6243986529228292459L, (long)l), (double)Rusherhack$118.c("\u00df", (Object)object, (long)-6243169808032195784L, (long)l), (double)Rusherhack$118.c("\u00df", (Object)object, (long)-6245026803810099057L, (long)l), (float)f, (double)0.0, (long)-6245013118689884936L, (long)l);
            }
            callSite = Rusherhack$118.c("\u00df", (Object)object, (double)d, (double)d2, (long)-6243641093533764333L, (long)l);
        }
        try {
            if (callSite != false) {
                Rusherhack$118.c("\u00df", (Object)Rusherhack$118.c("G", (long)-6245109952126013838L, (long)l), (Object)Rusherhack$118.c("\u00c7", (Object)object, (long)-6242048023611672506L, (long)l), (long)-6244871772548546739L, (long)l);
            }
        }
        catch (class_151 class_1513) {
            throw Rusherhack$118.c("\u00a3", (Object)class_1513, (long)-6243564830641804390L, (long)l);
        }
    }

    @Override
    public boolean isHovered(double d, double d2) {
        double d3;
        block20: {
            block21: {
                long l = a ^ 0x31E6512828CEL;
                boolean bl = ClickableImpl.string13();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                double d4 = d - (this.invoke32.method16() + this.method34);
                                                d3 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                                if (bl) break block20;
                                                if (d3 >= 0) {
                                                }
                                                break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Rusherhack$118.a(class_1512);
                                            }
                                            double d5 = d - (this.invoke32.method16() + this.method34 + this.invoke116());
                                            d3 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                            if (bl) break block20;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Rusherhack$118.a(class_1513);
                                        }
                                        if (d3 <= 0) {
                                        }
                                        break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Rusherhack$118.a(class_1514);
                                    }
                                    double d6 = d2 - (this.invoke32.invoke11() + this.invoke29);
                                    d3 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                    if (bl) break block20;
                                }
                                catch (class_151 class_1515) {
                                    throw Rusherhack$118.a(class_1515);
                                }
                                if (d3 >= 0) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1516) {
                                throw Rusherhack$118.a(class_1516);
                            }
                            double d7 = d2 - (this.invoke32.invoke11() + this.invoke29 + this.invoke33());
                            d3 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                            if (bl) break block20;
                        }
                        catch (class_151 class_1517) {
                            throw Rusherhack$118.a(class_1517);
                        }
                        if (d3 <= 0) {
                        }
                        break block21;
                    }
                    catch (class_151 class_1518) {
                        throw Rusherhack$118.a(class_1518);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1519) {
                    throw Rusherhack$118.a(class_1519);
                }
            }
            d3 = 0.0;
        }
        return (boolean)d3;
    }

    @Override
    public double invoke33() {
        return 12.0;
    }

    @Override
    public double invoke116() {
        return 12.0;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x1A0E0729AE0BL;
                boolean bl2 = ClickableImpl.invoke88();
                int n2 = n;
                Rusherhack$118 c_A915B1 = this;
                try {
                    try {
                        Rusherhack$118 c_A915B12 = c_A915B1;
                        bl = c_A915B12.field197.apply(c_A915B12.string107);
                        if (!bl2) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$118.a(class_1512);
                    }
                    c_A915B1.string122 = System.currentTimeMillis();
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$118.a(class_1513);
                }
            }
            bl = true;
        }
        return bl;
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Rusherhack$118(RusherhackImpl18 c_5A063F, String string, double d, double d2, RusherhackImpl18 c_5A063F2, Rusherhack$13 c_12A66E, Function function, IGraphic object) {
        long l = a ^ 0x55E331914157L;
        Rusherhack$118 c_A915B1 = object2;
        Object object2 = object;
        Object object3 = object = c_A915B1;
        Object object4 = object;
        Object object5 = object;
        ((Rusherhack$118)object5).string122 = 0L;
        ((Rusherhack$118)object5).invoke12 = string;
        ((Rusherhack$118)object4).method34 = d;
        ((Rusherhack$118)object4).string107 = c_12A66E;
        ((Rusherhack$118)object3).field197 = function;
        ((Rusherhack$118)object3).field176 = object2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        i = new Object[51];
        j = new String[51];
        Rusherhack$118.b();
        f = new HashMap(13);
        long l = a ^ 0x127ECC1C3ED5L;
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
        String string = "\u009e\u00a07,\u000f2)\u00b1\u001d\u00e0\u00b1COyY\u0090";
        int n2 = "\u009e\u00a07,\u000f2)\u00b1\u001d\u00e0\u00b1COyY\u0090".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        c = lArray;
        e = new Long[2];
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static long a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5B81;
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$118", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            Rusherhack$118.e[n2] = l4;
        }
        return e[n2];
    }

    private static long a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = Rusherhack$118.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$118" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 43;
            case 2 -> 6;
            case 3 -> 62;
            case 4 -> 40;
            case 5 -> 26;
            case 6 -> 27;
            case 7 -> 11;
            case 8 -> 39;
            case 9 -> 10;
            case 10 -> 14;
            case 11 -> 35;
            case 12 -> 31;
            case 13 -> 52;
            case 14 -> 38;
            case 15 -> 54;
            case 16 -> 7;
            case 17 -> 4;
            case 18 -> 48;
            case 19 -> 61;
            case 20 -> 16;
            case 21 -> 15;
            case 22 -> 0;
            case 23 -> 58;
            case 24 -> 13;
            case 25 -> 53;
            case 26 -> 47;
            case 27 -> 34;
            case 28 -> 46;
            case 29 -> 9;
            case 30 -> 49;
            case 31 -> 17;
            case 32 -> 45;
            case 33 -> 63;
            case 34 -> 56;
            case 35 -> 22;
            case 36 -> 23;
            case 37 -> 5;
            case 38 -> 33;
            case 39 -> 19;
            case 40 -> 28;
            case 41 -> 55;
            case 42 -> 1;
            case 43 -> 25;
            case 44 -> 30;
            case 45 -> 60;
            case 46 -> 32;
            case 47 -> 18;
            case 48 -> 24;
            case 49 -> 44;
            case 50 -> 41;
            case 51 -> 29;
            case 52 -> 37;
            case 53 -> 3;
            case 54 -> 57;
            case 55 -> 36;
            case 56 -> 59;
            case 57 -> 42;
            case 58 -> 2;
            case 59 -> 20;
            case 60 -> 51;
            case 61 -> 21;
            case 62 -> 50;
            default -> 8;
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
        Rusherhack$118.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] = "PYLe3bLCN9)v\\@\u0005(-~ZE_e(zOG\u0005\u0116";
        objectArray[1] = Double.TYPE;
        Rusherhack$118.j[1] = "java/lang/Double";
        objectArray[2] = "OZ},\u0013\u001dS@\u007fp\t\tCC4a\r\u0001EFn,\b\u0005PD4\u012a";
        objectArray[3] = Boolean.TYPE;
        Rusherhack$118.j[3] = "java/lang/Boolean";
        objectArray[4] = "*Nn\n\u0007f6TlV\u001dr&W'G\u0019z R}\n\u001c~5P'\u041a";
        objectArray[5] = "\u001aY\u001e?\fj\u0006C\u001cc\u0016~\u0016@Wr\u0012v\u0010E\r?\u0017r\u0005GW\u0558";
        objectArray[6] = "\u0012Rk\nA2\u0012R|VM=\b\u0019|HM(\u000fh.\u0011\u001d";
        objectArray[7] = Long.TYPE;
        Rusherhack$118.j[7] = "java/lang/Long";
        objectArray[8] = "\u0002l|2s~\u001ev~nij\u000eu5\u007fmb\bpo2`{\u00040iyoo\bl5USn\u0003z~ndy_Z";
        objectArray[9] = "\u0016d\u0011HG\u0016\n~\u0013\u0014]\u0002\u001a}X\u0005Y\n\u001cx\u0002HT\u0013\u00108\u0004\u0003[\u0007\u001cdX\u0001G\u0002\t~\u001f\u0005\u001b*>d\u0017\u0016]\n\u001a";
        objectArray[10] = Float.TYPE;
        Rusherhack$118.j[10] = "java/lang/Float";
        objectArray[11] = Void.TYPE;
        Rusherhack$118.j[11] = "java/lang/Void";
        objectArray[12] = "G\u0000/-Q0L\u000f>b,%^\u0015<!";
        objectArray[13] = "<5Y5\\\r /[iF\u00190,\u0010xB\u00116)J5G\u0015#+\u0010\u055f";
        objectArray[14] = "\u0013Ty,h]\u0018[hc\tS\u0013Pl9";
        objectArray[15] = "\u0007s;' W\u001afc\u0005aZ\u0002`";
        objectArray[16] = Integer.TYPE;
        Rusherhack$118.j[16] = "java/lang/Integer";
        objectArray[17] = "\u001dBtrP\u0017\u0001Xv.J\u0003\u0011[=?N\u000b\u0017^grC\u0012\u001b\u001ef5\f\u0016\u001aU~9\f6\u001aU~9`\u0003\u0001U";
        objectArray[18] = "\u0005\u0016\f[z\u001f\u000e\u0019\u001d\u0014\u0007\u0007\u001d\u001e\u0014]";
        objectArray[19] = "2\tHG$\u0001,\u0001R\bl\u00016\u000bJOe\u001av.KHi\u00001\u0007P";
        objectArray[20] = "4\fI DW(\u0016K|^C8\u0015\u0000mZK>\u0010Z _O+\u0012\u0000\u01e8";
        objectArray[21] = "tyk:nF\u007fvzu\u0002Eqtx:.";
        objectArray[22] = "(\u0013xC{')S\u001f\u00d1E<6\u0018\"A8t;O\u001f";
        objectArray[23] = ">H=vjLxJ\"!\u0003\u013d\u0007\nc~}Ov\\1u} ";
        objectArray[24] = "i\u0001\n\u001aFu*UT\u0011=a.\fM$Gd,\u0005S\u0000g`?\u0019[\rRi9e\f\tWi%\u0014\fVPwT\u001d\\Z\u0000i)UQ\r=u:T\u000f\u000f@=7\u00032\u0013S<i\u0001O[^kT\u001d\\Z\u0000i)UQ\r=2j\u0005S\nRn9\u0000]kEceXV\u0016\rn2e\r\u0011A<>XT\u0004\u0006kT";
        objectArray[25] = "`LB\u001e7t;\u0017YC^\u01bc[\tOLcs&AB\u001b^";
        objectArray[26] = "i\u007fgBuO$e{[\u0004\u049bX/kThL9t$Rgvgdi\u0003nK>q.T\u0004";
        objectArray[27] = "z>3\u0004h)~>0\u0003X\u020cAg2\u0000<&0gm\u0007\"";
        objectArray[28] = "$\u00047s\u0019\u001bb\u0006($p\u01dd\u001dG>|\u001eGcC>\u007f\u0019";
        objectArray[29] = "K$u^3(\u0010\u007fn\u0003Z\u02e6pax\fg/\r)u[";
        objectArray[30] = "T\u001egI\u000e;\u0019\u0004{P\u007f\u0558eNtK\u000fs\\\u0003nW\u0016";
        objectArray[31] = "i=>p\u0004M/?!'m\u043eP\u007f`x\u0013N!)2s\u0013!";
        objectArray[32] = "L'\u0011\u0011\u000bp\u0017|\nLb\u0429ww\u001cH\u0002t\u000b}M\u000f\u001a";
        objectArray[33] = "-\u0010v?<b#\u0014l6\u0002p'\u000bp>k|\u001e\u0005p.o\u001az\\p-mk,\u000e{-\u0002";
        objectArray[34] = "\u0005\u0017gYID^L|\u0004 \u04c7>Rj\u000b\u001dCC\u001ag\\ ";
        objectArray[35] = "X`{\b~:Mr/\t\u0002l^qJ\rcfZwc<egTw\u0012\u001eaf\u000e7i\u001e;lY\r";
        objectArray[36] = "Q\u0010YD\u001bU\nKB\u0019r_j\u0011\u0004\u0019O_\u0018\u0016\u0000WN6V\u0013\u0004\u001a\u001bDQ\u0017J\u001br";
        objectArray[37] = "5N\n8Y+n\u0015\u0011e0)u3\u000e%]2c\u001fi#^y3\u0017\u0014kS.\u000e\u000b\u0007j\r,sC\n=0r>\u0017\u00174A$l\u001c\u0017[";
        objectArray[38] = "7\\]V;4aV\u001f\tC-zM\u001e\u0003%:[V\u0001\u0003\u0006'cS\u0005\u0015C{>W\u001d\u0015;#hX\bn";
        objectArray[39] = "f>:\u0014~e=e!I\u0017\u01ee]ohM)t:x \u0013&";
        objectArray[40] = "\u0006.a!9I\u0011f?.KG\u0012g?nK\u001f\u0014y7%*D[\u007f8\u001fzP\fsa~!\u001f\n|[";
        objectArray[41] = "\u0000CJFE\bFAU\u0011,\u000bTG~GJ\bTAIP,Y]\u0003UQT\u001a\t]^*";
        objectArray[42] = "z\u0000W|\u007f\rzZ]+E\u0019~\u001fh\u000e\u000fvy_H./\u0017)\n_>E";
        objectArray[43] = "F!&mZLGaA\u01addWX*|o\u0019\u001fU}A";
        objectArray[44] = "6W\u0013c'!6\r\u00194\u001d\u0010\u001b}=\u001d\u001d3<QKdf3f[\u001c";
        objectArray[45] = "}YV oS>\r\b+\u0014G:T\u0011\u000by@<T\b>pF@E\u0000`)O=\r\r7\u0014S.\fS5i\u001b#[n)z\u001a}Y\u0013awM@E\u0000`)O=\r\r7\u0014\u0014~]\u000f0{H-X\u0001Q~\u0017:R\u00040.B-Bn;(Q/W\u000fk}F?=Q+h\u001a*\u0000\b>/M@";
        objectArray[46] = "xW\u001dR}W>U\u0002\u0005\u0014\u01a7AW\u001d\u000f)_<\u001f\u0010X";
        objectArray[47] = "\tjC\u0003+\u0010R1X^B\u04f02j\u0019\u0000;\bJ2O\u000f.";
        objectArray[48] = "^\u0012\u0002\t_\u0011\u001dF\\\u0002$\u0005\u0019\u001fE7^\u0000\u001b\u0016[\u0013~\u0004\b\nS\u001eK\r\u000ev\u0004\u001aN\r\u0012\u0007\u0004EI\u0013c\u000eTI\u0019\r\u001eFY\u001e$\u0011\rG\u0007\u001cYY\u0000\u0010:\u0000JX^\u0012GHG\u000fc\u000eTI\u0019\r\u001eFY\u001e$V\u0019\n\u000b\u0012\u0019\u000f\fM\\x";
        objectArray[49] = "V2Py#`\riK$J\u01b3m1Qp.r\u001c1\u000ew0";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "o06\u0012e\u001c4k-O\f\u0171Tf,\u0013f\u0014n2(\u0003<";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$118.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$118.i[n] = clazz = Class.forName(j[n]);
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
        Field field = Rusherhack$118.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$118.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$118.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$118.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$118.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$118.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$118.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$118.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$118.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$118.f(1003324842782408L, 0L);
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
        Method method = Rusherhack$118.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$118.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$118.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$118.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$118.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$118.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$118.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$118.f(1003324842782408L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$118.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$118.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$118.f(1003324842782408L, 0L);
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
            if (c == '\u00c7' || c == '\u00c1' || c == 'G' || c == 'p') {
                field = Rusherhack$118.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$118.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$118.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$118" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$118.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$118.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


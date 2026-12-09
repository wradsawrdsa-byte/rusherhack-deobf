/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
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
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.TextureGraphic;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$215;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ResizeableHudElementImpl4
extends ResizeableHudElement {
    public static final File string2;
    public int field308;
    private TextureGraphic field95;
    public static ResizeableHudElementImpl4 field330;
    public int field423;
    private final EnumSetting<Rusherhack$215> field485;
    private static final long e;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] r;
    private static final Map s;
    private static final Object[] v;
    private static final String[] w;

    @Override
    public double getWidth() {
        long l = e ^ 0x2977220F8D0EL;
        return (float)ResizeableHudElementImpl4.p("\u00f6", (Object)this, (long)8409471504652599169L, (long)l) / 2.0f;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public void renderContent(RenderContext object, double d, double d2) {
        Object object2;
        long l;
        block4: {
            block5: {
                l = e ^ 0x5909BE535E21L;
                CallSite callSite = ResizeableHudElementImpl4.p("\u00ba", (long)-6376199286152319871L, (long)l);
                ResizeableHudElementImpl4 c_9D5899 = object3;
                Object object3 = object;
                object = c_9D5899;
                try {
                    try {
                        object2 = object;
                        if (callSite == false) break block4;
                        if (ResizeableHudElementImpl4.p("\u00f6", (Object)object2, (long)-6376372518186649103L, (long)l) != null) break block5;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw ResizeableHudElementImpl4.p("\u00ba", (Object)nullPointerException, (long)-6376574686611609417L, (long)l);
                    }
                    ResizeableHudElementImpl4.p("\u00e1", (Object)ResizeableHudElementImpl4.p("\u00ba", (long)-6369209110907316819L, (long)l), (Object)((String)((Object)"Unable to load logo. Please try typing ") + (String)((Object)ResizeableHudElementImpl4.p("\u00f6", (Object)ResizeableHudElementImpl4.p("\u00e1", (Object)ResizeableHudElementImpl4.p("\u00cf", (long)-6376765476441394849L, (long)l), (long)-6369319777245544501L, (long)l), (long)-6375887244710787851L, (long)l)) + (String)((Object)"background reload")), (long)-6375682968618509868L, (long)l);
                    ResizeableHudElementImpl4.p("\u00e1", (Object)object, (long)-6376013030912053089L, (long)l);
                    return;
                }
                catch (NullPointerException nullPointerException) {
                    throw ResizeableHudElementImpl4.p("\u00ba", (Object)nullPointerException, (long)-6376574686611609417L, (long)l);
                }
            }
            object2 = object;
        }
        ResizeableHudElementImpl4.p("\u00e1", (Object)ResizeableHudElementImpl4.p("\u00e1", (Object)object2, (long)-6369577356390044218L, (long)l), (Object)ResizeableHudElementImpl4.p("\u00f6", (Object)object, (long)-6376372518186649103L, (long)l), (double)0.0, (double)0.0, (double)ResizeableHudElementImpl4.p("\u00e1", (Object)object, (long)-6377041775782887085L, (long)l), (double)ResizeableHudElementImpl4.p("\u00e1", (Object)object, (long)-6368932065456412178L, (long)l), (long)-6376678550968234097L, (long)l);
    }

    public ResizeableHudElementImpl4() {
        super(Notification.$((String)((Object)ResizeableHudElementImpl4.c("f", (int)27616, (long)(0x60E1AE7F0B2D0E5EL ^ l)))));
        block8: {
            ResizeableHudElementImpl4 c_9D5899;
            long l;
            block9: {
                l = e ^ 0x46A14474F508L;
                c_9D5899 = fileOutputStream;
                CallSite callSite = ResizeableHudElementImpl4.p("\u00ba", (long)915758599138497130L, (long)l);
                CallSite callSite2 = callSite;
                try {
                    ResizeableHudElementImpl4 c_9D58992 = c_9D5899;
                    c_9D5899.field485 = ResizeableHudElementImpl4.p("\u00e1", new EnumSetting<CallSite>((String)((Object)ResizeableHudElementImpl4.p("\u00ba", (Object)ResizeableHudElementImpl4.c("f", (int)4126, (long)(0x62375C0770AFF5AFL ^ l)), (long)912174194761028245L, (long)l)), ResizeableHudElementImpl4.p("\u00cf", (long)915850799503256595L, (long)l)), c_9D5899::field519, (long)915572281659559343L, (long)l);
                    ResizeableHudElementImpl4.p("\u00c7", (ResizeableHudElementImpl4)c_9D5899, (long)916076611382920496L, (long)l);
                    if (callSite2 != false) break block8;
                    if (ResizeableHudElementImpl4.p("\u00e1", (Object)ResizeableHudElementImpl4.p("\u00cf", (long)913176931799340365L, (long)l), (long)916014241901120884L, (long)l) != false) break block9;
                }
                catch (Throwable throwable) {
                    throw ResizeableHudElementImpl4.p("\u00ba", (Object)throwable, (long)912195200085115806L, (long)l);
                }
                ResizeableHudElementImpl4.p("\u00e1", (Object)ResizeableHudElementImpl4.p("\u00e1", (Object)ResizeableHudElementImpl4.p("\u00cf", (long)913176931799340365L, (long)l), (long)916355956950622412L, (long)l), (long)915327010187927473L, (long)l);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream((File)((Object)ResizeableHudElementImpl4.p("\u00cf", (long)913176931799340365L, (long)l)));
                    try {
                        CallSite callSite3 = ResizeableHudElementImpl4.p("\u00e1", ResizeableHudElementImpl4.class, (Object)ResizeableHudElementImpl4.p("\u00ba", (Object)ResizeableHudElementImpl4.c("f", (int)36, (long)(0x542F6928D0E1659BL ^ l)), (long)914031364506433422L, (long)l), (long)916464553882670955L, (long)l);
                        ResizeableHudElementImpl4.p("\u00e1", (Object)fileOutputStream, (Object)ResizeableHudElementImpl4.p("\u00e1", (Object)callSite3, (long)915427869943628065L, (long)l), (long)914010025670900932L, (long)l);
                    }
                    catch (Throwable throwable) {
                        Throwable throwable2;
                        try {
                            ResizeableHudElementImpl4.p("\u00e1", (Object)fileOutputStream, (long)916225177824056856L, (long)l);
                            throwable2 = throwable;
                        }
                        catch (Throwable throwable3) {
                            Throwable throwable4 = throwable;
                            throwable2 = throwable4;
                            ResizeableHudElementImpl4.p("\u00e1", (Object)throwable4, (Object)throwable3, (long)912475145030045123L, (long)l);
                        }
                        throw throwable2;
                    }
                    ResizeableHudElementImpl4.p("\u00e1", (Object)fileOutputStream, (long)916225177824056856L, (long)l);
                }
                catch (IOException iOException) {
                    Object[] objectArray = new Object[3 & 5];
                    objectArray[3 & 4] = iOException;
                    ResizeableHudElementImpl4.p("\u00e1", (Object)ResizeableHudElementImpl4.p("\u00e1", (Object)c_9D5899, (long)912641548509297775L, (long)l), (Object)ResizeableHudElementImpl4.p("\u00ba", (Object)ResizeableHudElementImpl4.c("f", (int)5904, (long)(0x6FA3992E836BF2ACL ^ l)), (long)912174194761028245L, (long)l), (Object)objectArray, (long)916311483975849844L, (long)l);
                }
            }
            Setting[] settingArray = new Setting[4 ^ 5];
            settingArray[3 >> 2] = ResizeableHudElementImpl4.p("\u00f6", (Object)c_9D5899, (long)912851371374916400L, (long)l);
            ResizeableHudElementImpl4.p("\u00e1", (Object)c_9D5899, (Object)settingArray, (long)915546662286678367L, (long)l);
            ResizeableHudElementImpl4.p("\u00e1", (Object)c_9D5899, (long)913291516803175676L, (long)l);
        }
    }

    @Override
    public double getHeight() {
        long l = e ^ 0x37395E5338E4L;
        return (float)ResizeableHudElementImpl4.p("\u00f6", (Object)this, (long)-4519952239212178660L, (long)l) / 2.0f;
    }

    public TextureGraphic string81() {
        CallSite callSite;
        block4: {
            long l;
            block5: {
                l = e ^ 0x62143C6DB72DL;
                CallSite callSite2 = ResizeableHudElementImpl4.p("\u00ba", (long)5660755993923175821L, (long)l);
                try {
                    try {
                        callSite = ResizeableHudElementImpl4.p("\u00f6", (Object)this, (long)5660648595210440957L, (long)l);
                        if (callSite2 == false) break block4;
                        if (callSite != null) break block5;
                    }
                    catch (NullPointerException nullPointerException) {
                        throw ResizeableHudElementImpl4.p("\u00ba", (Object)nullPointerException, (long)5660426626991292859L, (long)l);
                    }
                    ResizeableHudElementImpl4.p("\u00e1", (Object)this, (long)5659209982486714073L, (long)l);
                }
                catch (NullPointerException nullPointerException) {
                    throw ResizeableHudElementImpl4.p("\u00ba", (Object)nullPointerException, (long)5660426626991292859L, (long)l);
                }
            }
            callSite = ResizeableHudElementImpl4.p("\u00f6", (Object)this, (long)5660648595210440957L, (long)l);
        }
        return callSite;
    }

    /*
     * Exception decompiling
     */
    public void field519() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static Throwable b(Throwable throwable) {
        return throwable;
    }

    private static String e(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6900;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl4", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = ResizeableHudElementImpl4.n[n2].getBytes("ISO-8859-1");
            ResizeableHudElementImpl4.o[n2] = ResizeableHudElementImpl4.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableHudElementImpl4.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2A91;
        if (r[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = q[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])s.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl4", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ResizeableHudElementImpl4.r[n2] = n3;
        }
        return r[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableHudElementImpl4.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (w[n3] != null) {
            return n3;
        }
        Object object = v[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 46;
            case 2 -> 18;
            case 3 -> 59;
            case 4 -> 17;
            case 5 -> 61;
            case 6 -> 9;
            case 7 -> 38;
            case 8 -> 10;
            case 9 -> 13;
            case 10 -> 15;
            case 11 -> 11;
            case 12 -> 16;
            case 13 -> 26;
            case 14 -> 54;
            case 15 -> 34;
            case 16 -> 32;
            case 17 -> 35;
            case 18 -> 48;
            case 19 -> 37;
            case 20 -> 39;
            case 21 -> 3;
            case 22 -> 2;
            case 23 -> 28;
            case 24 -> 0;
            case 25 -> 12;
            case 26 -> 44;
            case 27 -> 62;
            case 28 -> 60;
            case 29 -> 1;
            case 30 -> 29;
            case 31 -> 7;
            case 32 -> 63;
            case 33 -> 27;
            case 34 -> 24;
            case 35 -> 23;
            case 36 -> 55;
            case 37 -> 43;
            case 38 -> 51;
            case 39 -> 4;
            case 40 -> 52;
            case 41 -> 47;
            case 42 -> 53;
            case 43 -> 45;
            case 44 -> 8;
            case 45 -> 40;
            case 46 -> 6;
            case 47 -> 57;
            case 48 -> 31;
            case 49 -> 20;
            case 50 -> 5;
            case 51 -> 56;
            case 52 -> 50;
            case 53 -> 19;
            case 54 -> 30;
            case 55 -> 33;
            case 56 -> 22;
            case 57 -> 49;
            case 58 -> 41;
            case 59 -> 42;
            case 60 -> 36;
            case 61 -> 25;
            case 62 -> 58;
            default -> 21;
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
        ResizeableHudElementImpl4.w[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = v;
        v[0] = "\u0000\bk\u000ffW\u001c\u0012iS|C\f\u0011\"BxK\n\u0014x\u000f}O\u001f\u0016\"\u01d4";
        objectArray[1] = "H\u0001TtQ`T\u001bV(KtD\u0018\u001d9LgB]@?WaN\u001dTtf{R\u001e`?WaN\u001dT";
        objectArray[2] = "GSA%TbB\u001cq-\u0016n";
        objectArray[3] = Boolean.TYPE;
        ResizeableHudElementImpl4.w[3] = "java/lang/Boolean";
        objectArray[4] = Void.TYPE;
        ResizeableHudElementImpl4.w[4] = "java/lang/Void";
        objectArray[5] = "\u0002\u0005Il\fr\u001e\u001fK0\u0016f\u000e\u001c\u0000!\u0012n\b\u0019Zl\u0017j\u001d\u001b\u0000\u014c";
        objectArray[6] = "\u0019N\u001aEds\u0005T\u0018\u0019~g\u0015WS\bzo\u0013R\tE\u007fk\u0006PS\u025f";
        objectArray[7] = "n ]~Imkomv\u000baK4_o\u0012pW5Yz\u0006i";
        objectArray[8] = "\")";
        objectArray[9] = "7-\u001c\u0016u 2b#\u0019+<)\u001f\u001e\u0005>(0";
        objectArray[10] = ":a";
        objectArray[11] = "A#<LY^]9>\u0010CJM:u\u0001DYK\u007f5\r_BH88\u0003_BA?u\u0016R[K\u007f\u0015\r_BH88\u0003_BA?";
        objectArray[12] = "7V:u\u0000W<Y+:}O/^\"s";
        objectArray[13] = "~+{,8\u000eb1yp\"\u001ar22a%\ttwzg+\u000fd+y,\u0003=t8hw8\u001eR6rd#\u001cd+}`&\u001e";
        objectArray[14] = "\u00183]&2*1\nA<0v+\u001eQ?{g,\rWz&a7\u000b[:2*\u0010\u001aF <j$D";
        objectArray[15] = "L\u001dL>}4P\u0007Nbg @\u0004\u0005sc(F\u0001_>n1JAMun5V\u001dN>g4GAcek\u0004O\nFua5";
        objectArray[16] = "IK=1@pUQ?mZdERt|]wC\u00176pUbOW=1{II^=z@";
        objectArray[17] = "}/\u0015}>hv \u00042Bqy \u0002~|a";
        objectArray[18] = "c\u0010\u001e\b{E\u007f\n\u001cTaQo\tWEfBiL\u0015InWe\f\u001e\b@|c\u0005";
        objectArray[19] = "@[bp/L5{i\u007f>\u0003Tubt:Y ";
        objectArray[20] = "$\u0018$U\u000b{/\u00175\u001aq\u007f<\u0016%UG{+";
        objectArray[21] = "J%ph\u001erA*a'srA7u";
        objectArray[22] = "+\\H$7\u00127FJx-\u0006'E\u0001i*\u0015!\u0000J| \t0\u0000\\\u007f'\u0014'\\Fh I\u0017[My&\u0015-LJx\u0007\u00067K";
        objectArray[23] = "\u0010V\u0016J2\u0005\fL\u0014\u0016(\u0011\u001cO_\u0007,\u0019\u001aJ\u0005J!\u0000\u0016\n#\u00113\u0018\u001aV9\u0005#\u001b>t8";
        objectArray[24] = " U:b'e#[be`g/\u001a\u001cb}c";
        objectArray[25] = Integer.TYPE;
        ResizeableHudElementImpl4.w[25] = "java/lang/Integer";
        objectArray[26] = "|{}2N_\u007fwj4S\u0018y4B>W\u0016sSD";
        objectArray[27] = "C\u001265\u00041^\u0007n=G1N\u0016n\u0016_6O\u001621N\u0019D\u0012'1";
        objectArray[28] = "\u0000\u000e n41u.+a%~\u0014  j!$`";
        objectArray[29] = "0CS\u0016i!,YQJs5<Z\u001a[t&:\u001fG]o 6_S\u0016H1+E]V|";
        objectArray[30] = "\u0000As+Rp\u000bNbd3~\u0000Ef>";
        objectArray[31] = "p%>y<yl?<%&m|<w4\"ez9-y/|vy+2 hz%w0<mo?04`M}$-%/ok\u0010+6>dv4";
        objectArray[32] = "~\u001fhi*ob\u0005j50{r\u0006!$4st\u0003{i9jxC}\"6~t\u001f! *{a\u0005f$vNt\u0015{2*\u007fV\u001fn70sr";
        objectArray[33] = "$\u0015rJ\u0007G!ZBBEK\u0007\u001at^]}:\u0006aJD";
        objectArray[34] = "Tz";
        objectArray[35] = "\"Mopy\u0012>Wm,c\u0006.T&=g\u000e(Q|pj\u0017$\u0011z;e\u0003(M&\u0017Y\u0002#[m,j\u0005!Z:\u001a";
        objectArray[36] = "1Z\u0005\u0012@\u0013-@\u0007NZ\u0007=CL_^\u000f;F\u0016\u0012S\u00167\u0006\u0010Y\\\u0002;ZLu`\u00030L\u0007NW\u0014ll";
        objectArray[37] = "Oax\u0006dVS{zZ~BCx1KzJE}k\u0006wSI=lQeWE~1aXLTzyAuBTzpF[BNrxMd";
        objectArray[38] = "\u00043}cmQ\u0018)\u007f?wE\b*4.sM\u000e/nc\u0440";
        objectArray[39] = "i.\bpDCu4\n,^We7A=Z_c2\u001bp_[v0A\u04a6";
        objectArray[40] = Double.TYPE;
        ResizeableHudElementImpl4.w[40] = "java/lang/Double";
        objectArray[41] = "<Yq>u\t Csbo\u001d0@8sk\u00156Eb>f\f:\u0005dui\u00186Y8wu\u001d#C\u007fs)5\u0014Yw`o\u00150";
        objectArray[42] = "51!\\emhm'\n]p?!F_;s?'qH]g61&\n!z0;g2";
        objectArray[43] = "Ct#~\u001ea\u001a~9pf=\u0019}8k\u001dX@{(p\r;\u001cm4+f";
        objectArray[44] = "^\\\u0005q\tB@\u0006\u0013\u001a\u02ed,XH\u0012p\u0010PCSSs";
        objectArray[45] = "\u0019 \u0000i\u0001b\u001fcKelt\u0017`.<\bf\u0017\u001c\u0013%T'\u0018~\u001c%\u0003iz";
        objectArray[46] = "TIL\u000bo\u0002N\u001fIA\r\u00cc-]\u0013\u0010}FWK\u001fLk8";
        objectArray[47] = "6\"fws\tlx%7\n\u00051\\:+gyow! r@6};.\n";
        objectArray[48] = "K'\u0004\u0007eA\\h\u0019@\\JIf;Y DJ{\u0016W DC|8W:LKw\u0007>$]M\u007fG\u0007=IMw}";
        objectArray[49] = "+\\#ulGbJ-b\u0012\u0228\u0010\t7asSsU!}(8";
        objectArray[50] = "pIJkeRyJ\u001c)[\\yMr27Ot1M#!YpMV8`Z\u0014";
        objectArray[51] = "I-\r2}5\u0016>T6\u0010M2\u0003p_,hO!Zcs{\u0016%";
        objectArray[52] = "M~$\u000fw\u0002S$2de\u0001WZ$\u0005e\fW\u001a2TqVD%7_`\u0001+";
        objectArray[53] = "S\u0010@r\u001eT\u000f\u0000\b=g\u001e\u0000\u0010\u0016\u000b\u0003\u0000'\b\u0006/\u001cd\u000b\u0007J/\u001a\u001cP\u0007\u0016;g";
        objectArray[54] = "N*\u0001\u0007e|\r\u007f\u0001\u0018\u00189\u0012}\u001e\u001dd.\u0005I\u0012\u001ad\"\u0019}\u0004fq*\u0004\"\u0001\u000b'\u007f\u000f\"\u007f]q \u001e~\u000f\u0003e.\u0006\u0012";
        objectArray[55] = "S\u000e}\u001a;\r\r^!SP\u0003\fx\u007f\u000b6\u000b\u00073t\u000b`ZUCu\u000b3\u0005j\n\"\u0000(\u000f\u0003Tr\\ad";
        objectArray[56] = "!-+*q\u0012&f,3\u001b\u001cxp7<\u001bLut-=k\u0012az5Q";
        objectArray[57] = "\u0002Kly$\u001aT\bq!\u001a_\u0000C{B*N\u0012E|!+NQE\u001d xL\fAm=aY\u001b9&+yA\u0005Ix?wYi";
        objectArray[58] = "TQ^#Yw\r[D-!!\u0000H|%[#\u000bHj-E#m\rA6N6TTK,@N";
        objectArray[59] = "\rxV\u0012Y\u000b\u001eg\u0002\u001b+Y\rxhNPQ\u001d~YNbM;xHNBS`4\\XWW\u00035\\\u001bW6^m\b\u0013R\u0006\u0002}@\\+";
        objectArray[60] = "_&\u00009OyHi\u001d~vr]g2g\u0010sQt!i\n}0{I=Nd@!\u0013~\u000e\u001d";
        objectArray[61] = "u-CZ\fw,'YTt#<)BI\u000fNv\"HT\u001f-*4T\u000ft";
        objectArray[62] = "MS'\u0003\u0011<S\t1h\u02d7RMS'\u0003\u0011<S\t1";
        objectArray[63] = "8\u00124\u0001--bHwAT'5Yn]*0X\u0012gB(<;\u0013g\u0001(]8\u00124\u0001--bHwAT";
        objectArray[64] = "h!v=jsv{`Vxpr\u001az:k}\u000e>+--r1; <z\u001d";
        objectArray[65] = "P5\u0003/\u00001QdXqk>_x\u007f \n>Rx?-\u001b+X`C6\u0000j[\u0004";
        objectArray[66] = "pVn\u0000\u001evn\fxk\u0395\u0018vBy\u0001\u0007dmY8\u0002";
        objectArray[67] = "]c]\n1%M4D\u0018Q0\\eb\u0018)!JdB\u001e<50dS\u0001>9Lt\u0004\u0018,Y\u000b`Z\u0004=)UtT\u001cQ";
        objectArray[68] = "7d(\u001cNt-2-V,\u0386Ns~^V,ti([\u001c";
        objectArray[69] = "I\u0005%:\u0010\u001bT\u0003/{(\u000bK\b6OR\u000eI\u0001(kr\nZ\u001d fG\u0003\\a59V\u0018\b\u000e4xS\u001f1\u001ay{\u0012\b\u000e\u001frjEgJQ2:GXOZ#m(\u001c\u0001\u001aso\u0017\u0019\n\u000b$\u0000SWJ[&?V\\[\fI;A\u0004P\r9eU\nHa";
        objectArray[70] = "nmG=b\u001c|)\u0013,\u0001]\u0000&D-}\u0010c'Dn}q0xQ*`\u00121x\u0012*\u0001";
        objectArray[71] = "\u001aP]\u000e\u0001\u001b\u0004\nKe\u0016u\u0011^T\n\u001c\t\u0001\tM\u0018|\u0018\u0016P_\u0005\u0000\bAIMe";
        objectArray[72] = "yf|\u0015\u001a\u001fg<j~\u0402q&?s\u0006\f\u0018xo/O";
        objectArray[73] = "[7UK^@R4\u0003\t`NR3r\u001e\u0001N_32\u0013\u0010[U+N\b\u000b\u001aVO";
        objectArray[74] = "\u001d+Y\u0019xT\u0003qOr\u0134:\u001e\"EK;X\u001d!H\u0010";
        objectArray[75] = "%k\u001e:#\u001c$:EdH\u0013*&}9$\u0000'ZB(2\u0016#&Y3s\u0015G";
        objectArray[76] = "\rCz\u0013\u001e\u0014DUt\u0004`\u057d6\u0016n\u0007\u0001\u0000UJx\u001bZk";
        objectArray[77] = "A\u0001\u001f\u001fWwD\u0016\u001c\u001b-}E\u0005$\u0011B}E\u0003`\u001cF)Y\u0001\u000b\b_cAy";
        objectArray[78] = "\f\u0013t5l0S\u0000-1\u0001kJ\u001e/>hh0\u0012>\"khL\t%ch\f";
        objectArray[79] = "wwtWv\br`wS\f\u0011y`dZam%fh_`\u001d{rfG\f";
        objectArray[80] = "tG6X\t+\u007fE<P01vI|P0a{MfQ@?oC~=";
        objectArray[81] = "(mv\\_:>a*J!\u013bR:yW]!1;y\u0014]";
        objectArray[82] = "\u0007eet\u001f2\u000bngzd)\u000bnm\u0006]6\u001chy?\u0004<\u0006f\u0001dUo\u0004lae\u00044Z\u0007";
        objectArray[83] = " b~sc)v!c+]~1jh2]#%ks)>\"%(sH?q'uw8\"h2b\u000fs4p*|\u007f- ~2\u0010";
        objectArray[84] = "^Z\"\n^\u0005GN\"\u0002dQ\\X,\u0015d\fHY7\u000e\u0007\rH\u001a7o_UEC'\u001f\u0001AK[K";
        objectArray[85] = "`\u000b\u0003+r.~Q\u0015@\u00ad@?\n\u0014/wyf\u0000\u000e!";
        objectArray[86] = "\u001cIJ\u0001\u0004`\u0002\u0013\\j\u04df\u000eADD\u000b\u0015~\u001fPJ\u0013y";
        objectArray[87] = "\u001d\u0015jr \u0002\u0018\u0002ivZ\u001c\u0019\u0011I|5\b\u0010\u0000y\u001b`\r\u0005\f~x<\u001b\u0019W\u0015 3\u0004\u0015\u0001e~'\n\rm";
        objectArray[88] = "\u000f\"V\u0018X:\biQ\u00012 HyM\u000e29L(\\\u001eJbLtHc\t6Qy]\u0013W\"_a1";
        objectArray[89] = "j@\u0016\u0016E\u00026SJ\t~\u0013U\tD\t\u0002^6\bDJ\u0002?eWQ\u000e\u001f\\dW\u0012\u000e~";
        Object[] objectArray2 = objectArray;
        objectArray[90] = "E\u0010)\"xGN\u0012#*ALN\u0010t\u000e%Ri\bd*:6E\u0007(*<N\u001e\u0007t>A";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableHudElementImpl4.S(l, l2);
            object = v[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableHudElementImpl4.v[n] = clazz = Class.forName(w[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = ResizeableHudElementImpl4.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableHudElementImpl4.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ResizeableHudElementImpl4.S(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            String string = w[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableHudElementImpl4.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableHudElementImpl4.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableHudElementImpl4.w(clazz3, string2, clazz2)) != null) {
                    ResizeableHudElementImpl4.v[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableHudElementImpl4.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableHudElementImpl4.v[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableHudElementImpl4.T(2124305648863667L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableHudElementImpl4.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableHudElementImpl4.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ResizeableHudElementImpl4.S(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = w[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableHudElementImpl4.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableHudElementImpl4.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableHudElementImpl4.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableHudElementImpl4.v[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableHudElementImpl4.T(2124305648863667L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableHudElementImpl4.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableHudElementImpl4.v[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableHudElementImpl4.T(2124305648863667L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f6' || c == '\u00a5' || c == '\u00cf' || c == '\u00c7') {
                field = ResizeableHudElementImpl4.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableHudElementImpl4.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableHudElementImpl4.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite p(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl4.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl4.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.Rusherhack$124;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl37 {
    private static boolean field203;
    public static final Map<String, String> field82;
    public static final Map<String, String> field133;
    public static final File field403;
    public static final Map<String, String> field76;
    private static final List<Runnable> method19;
    private static final File field103;
    private static File field435;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void string109(File object) {
        long l = a ^ 0x45EB9E5161CEL;
        CallSite callSite = RusherhackImpl37.b("\u00e0", (long)6804117578756356641L, (long)l);
        Object object2 = object;
        try {
            FileInputStream fileInputStream = new FileInputStream((File)object2);
            try {
                block15: {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    try {
                        RusherhackImpl37.b("\u00e0", (Object)bufferedReader, (Object)new Rusherhack$124(), (long)6806272387086172362L, (long)l);
                        RusherhackImpl37.b("\u00aa", (boolean)(5 >> 2), (long)6802804220632434716L, (long)l);
                        object = RusherhackImpl37.b("a", (Object)RusherhackImpl37.b("\u00cf", (long)6802755496332788239L, (long)l), (long)6803490689523590745L, (long)l);
                        while (RusherhackImpl37.b("a", (Object)object, (long)6803222740925614822L, (long)l) != false) {
                            Runnable runnable = (Runnable)((Object)RusherhackImpl37.b("a", (Object)object, (long)6804086656931859819L, (long)l));
                            try {
                                RusherhackImpl37.b("a", (Object)runnable, (long)6806491216399419840L, (long)l);
                                if (callSite == false) {
                                    continue;
                                }
                                break block15;
                            }
                            catch (Throwable throwable) {
                                throw RusherhackImpl37.b("\u00e0", (Object)throwable, (long)6803291659439674020L, (long)l);
                            }
                        }
                    }
                    catch (Throwable throwable) {
                        Throwable throwable22;
                        block16: {
                            try {
                                RusherhackImpl37.b("a", (Object)bufferedReader, (long)6806098620163269961L, (long)l);
                                throwable22 = throwable;
                                if (callSite == false) break block16;
                            }
                            catch (Throwable throwable22) {
                                // empty catch block
                            }
                            Throwable throwable3 = throwable22;
                            Throwable throwable4 = throwable;
                            throwable22 = throwable4;
                            RusherhackImpl37.b("a", (Object)throwable4, (Object)throwable3, (long)6806180827919485777L, (long)l);
                        }
                        throw throwable22;
                    }
                    RusherhackImpl37.b("a", (Object)bufferedReader, (long)6806098620163269961L, (long)l);
                }
                RusherhackImpl37.b("a", (Object)fileInputStream, (long)6807094562330528973L, (long)l);
            }
            catch (Throwable throwable) {
                Throwable throwable52;
                block17: {
                    try {
                        RusherhackImpl37.b("a", (Object)fileInputStream, (long)6807094562330528973L, (long)l);
                        throwable52 = throwable;
                        if (callSite == false) break block17;
                    }
                    catch (Throwable throwable52) {
                        // empty catch block
                    }
                    Throwable throwable6 = throwable52;
                    Throwable throwable7 = throwable;
                    throwable52 = throwable7;
                    RusherhackImpl37.b("a", (Object)throwable7, (Object)throwable6, (long)6806180827919485777L, (long)l);
                }
                throw throwable52;
            }
            return;
        }
        catch (Throwable throwable) {
            long unused0 = 0x7DBCFB2A78F759E1L ^ l;
            Object[] objectArray = new Object[5 >> 2];
            objectArray[3 ^ 3] = throwable;
            RusherhackImpl37.b("a", (Object)RusherhackImpl37.b("\u00cf", (long)6803608125569134753L, (long)l), (Object)RusherhackImpl37.b("\u00e0", "<enc:16e483d9>", (long)6806798670664017861L, (long)l), (Object)objectArray, (long)6807016269520797087L, (long)l);
            return;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static void string151(Runnable runnable) {
        block4: {
            CallSite callSite;
            long l;
            block5: {
                l = a ^ 0xD85D782C707L;
                CallSite callSite2 = RusherhackImpl37.b("\u00e0", (long)-530131382918849590L, (long)l);
                try {
                    try {
                        callSite = RusherhackImpl37.b("\u00cf", (long)-531105849901273387L, (long)l);
                        if (callSite2 == false) break block4;
                        if (callSite == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl37.b("\u00e0", (Object)class_1512, (long)-530459564108925843L, (long)l);
                    }
                    RusherhackImpl37.b("a", (Object)runnable, (long)-523319307814408439L, (long)l);
                    return;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl37.b("\u00e0", (Object)class_1513, (long)-530459564108925843L, (long)l);
                }
            }
            callSite = RusherhackImpl37.b("a", (Object)RusherhackImpl37.b("\u00cf", (long)-531013012059642682L, (long)l), (Object)runnable, (long)-522838918177388545L, (long)l);
        }
    }

    private static /* synthetic */ void lambda$init$0(String string) {
    }

    public static void invoke67() {
        block10: {
            boolean bl;
            long l;
            block12: {
                block11: {
                    CallSite callSite;
                    CallSite callSite2;
                    block8: {
                        block9: {
                            l = a ^ 0x1E58587E9261L;
                            RusherhackImpl37.b("a", (Object)RusherhackImpl37.b("\u00cf", (long)-5925079547795968177L, (long)l), (long)-5925624027170485557L, (long)l);
                            CallSite callSite3 = RusherhackImpl37.b("\u00e0", (long)-5926086952000648818L, (long)l);
                            RusherhackImpl37.b("a", (Object)RusherhackImpl37.b("\u00cf", (long)-5919238020378204596L, (long)l), (long)-5925624027170485557L, (long)l);
                            callSite2 = callSite3;
                            RusherhackImpl37.b("a", (Object)RusherhackImpl37.b("\u00cf", (long)-5925431731227420397L, (long)l), (long)-5925624027170485557L, (long)l);
                            RusherhackImpl37.b("\u00aa", (2 & 5) != 0, (long)-5924711987148948557L, (long)l);
                            RusherhackImpl37.b("a", (Object)RusherhackImpl37.b("\u00cf", (long)-5919896243275887334L, (long)l), (long)-5926283548228988320L, (long)l);
                            CallSite callSite4 = RusherhackImpl37.b("a", (Object)RusherhackImpl37.b("\u00e0", (long)-5919625887637256858L, (long)l), (long)-5924568824414738850L, (long)l);
                            File file = new File((File)((Object)RusherhackImpl37.b("\u00cf", (long)-5919896243275887334L, (long)l)), (String)((Object)callSite4));
                            try {
                                try {
                                    RusherhackImpl37.b("a", (Object)file, (long)-5926283548228988320L, (long)l);
                                    long unused0 = 0x2E1EDC396EAD464FL ^ l;
                                    RusherhackImpl37.b("\u00e0", "<enc:3596c09d>", (long)-5919488165006519190L, (long)l);
                                    long unused1 = 0x1111E1413710BDCEL ^ l;
                                    RusherhackImpl37.b("\u00aa", (File)new File(file, (String)((Object)RusherhackImpl37.b("\u00e0", "<enc:da1382f>", (long)-5925931413055564584L, (long)l))), (long)-5925864342054570141L, (long)l);
                                    callSite = RusherhackImpl37.b("\u00cf", (long)-5925864342054570141L, (long)l);
                                    if (callSite2 != false) break block8;
                                    if (RusherhackImpl37.b("a", (Object)callSite, (long)-5919517001300625946L, (long)l) != false) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw RusherhackImpl37.b("\u00e0", (Object)class_1512, (long)-5925191145563332341L, (long)l);
                                }
                                RusherhackImpl37.b("\u00e0", () -> RusherhackImpl37.lambda$init$0((String)((Object)callSite4)), (long)-5919312369209133026L, (long)l);
                                return;
                            }
                            catch (class_151 class_1513) {
                                throw RusherhackImpl37.b("\u00e0", (Object)class_1513, (long)-5925191145563332341L, (long)l);
                            }
                        }
                        callSite = RusherhackImpl37.b("\u00cf", (long)-5925864342054570141L, (long)l);
                    }
                    try {
                        try {
                            RusherhackImpl37.b("\u00e0", (Object)callSite, (long)-5925295038172655663L, (long)l);
                            if (callSite2 == false) break block10;
                            if (RusherhackImpl37.b("\u00e0", (long)-5924495728808861238L, (long)l) == false) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw RusherhackImpl37.b("\u00e0", (Object)class_1514, (long)-5925191145563332341L, (long)l);
                        }
                        bl = false;
                        break block12;
                    }
                    catch (class_151 class_1515) {
                        throw RusherhackImpl37.b("\u00e0", (Object)class_1515, (long)-5925191145563332341L, (long)l);
                    }
                }
                bl = true;
            }
            RusherhackImpl37.b("\u00e0", (boolean)bl, (long)-5925037678037782350L, (long)l);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x29D;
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
                throw new RuntimeException("org/rusherhack/client/RusherhackImpl37", exception);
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
            RusherhackImpl37.c[n2] = RusherhackImpl37.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl37.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl37" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 23;
            case 1 -> 26;
            case 2 -> 60;
            case 3 -> 6;
            case 4 -> 18;
            case 5 -> 27;
            case 6 -> 16;
            case 7 -> 59;
            case 8 -> 0;
            case 9 -> 37;
            case 10 -> 53;
            case 11 -> 9;
            case 12 -> 11;
            case 13 -> 15;
            case 14 -> 24;
            case 15 -> 47;
            case 16 -> 44;
            case 17 -> 13;
            case 18 -> 48;
            case 19 -> 5;
            case 20 -> 62;
            case 21 -> 33;
            case 22 -> 35;
            case 23 -> 3;
            case 24 -> 21;
            case 25 -> 20;
            case 26 -> 56;
            case 27 -> 45;
            case 28 -> 38;
            case 29 -> 41;
            case 30 -> 51;
            case 31 -> 63;
            case 32 -> 14;
            case 33 -> 29;
            case 34 -> 54;
            case 35 -> 12;
            case 36 -> 22;
            case 37 -> 2;
            case 38 -> 61;
            case 39 -> 8;
            case 40 -> 57;
            case 41 -> 39;
            case 42 -> 34;
            case 43 -> 17;
            case 44 -> 49;
            case 45 -> 25;
            case 46 -> 19;
            case 47 -> 43;
            case 48 -> 30;
            case 49 -> 4;
            case 50 -> 7;
            case 51 -> 10;
            case 52 -> 55;
            case 53 -> 40;
            case 54 -> 52;
            case 55 -> 32;
            case 56 -> 58;
            case 57 -> 28;
            case 58 -> 36;
            case 59 -> 1;
            case 60 -> 50;
            case 61 -> 46;
            case 62 -> 42;
            default -> 31;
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
        RusherhackImpl37.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\"\u001f:H5B>\u00058\u0014/V.\u0006s\u0005+^(\u0003)H.Z=\u0001s\u0014\"Y)\b/H\u0566";
        objectArray[1] = "\b\u0002\bC\u0003%\u0003\r\u0019\f~=\u0010\n\u0010E";
        objectArray[2] = "\u0001Cx^BB\u001dYz\u0002XV\rZ1\u0013\\^\u000b_k^YZ\u001e]1\u03d9";
        objectArray[3] = "@1Fj}\u001c\\+D6g\bL(\u000f'c\u0000J-Uj\u0127";
        objectArray[4] = " \u0010\u007fWlD%_O_.H";
        objectArray[5] = ";6'\t77',%U-#7/nD)+1*4\t\u041a";
        objectArray[6] = Boolean.TYPE;
        RusherhackImpl37.f[6] = "java/lang/Boolean";
        objectArray[7] = "f=0Xg8z'2\u0004},j$y\u0015z?la$\u0013a9`!0XF(};>\u0018r";
        objectArray[8] = "h\u0002/\u000ed\u0012t\u0018-R~\u0006d\u001bfCz\u000eb\u001e<\u000e\u01c9";
        objectArray[9] = "\u001e\u001eS=*I\u001e\u001eDa&F\u0004UD\u007f&S\u0003$\u0016&r";
        objectArray[10] = "K6I[yDK6^\u0007uKQ}^\u0019u^V\f\u000bA,\u0014";
        objectArray[11] = "#*\"\u001fnM=\"8P\rY9";
        objectArray[12] = Void.TYPE;
        RusherhackImpl37.f[12] = "java/lang/Void";
        objectArray[13] = "( \u001b2\u0000g4:\u0019n\u001as$9R\u007f\u001e{\"<\b2\u0126";
        objectArray[14] = "\u007f\u0010\u0007O_Dt\u001f\u0016\u0000#]{\u001f\u0010L\u001dM";
        objectArray[15] = "\u0001\u0001K6*\b\u001f\tQyg\u0012\u0005\u0003H%v\u0018\u0005\u0014\u0013\u0011q\t\u001e\u0012X";
        objectArray[16] = "\u0018\\f(N\u001d\u0013Swg4\u0019\u0000Rg(\u0002\u001d\u0017";
        objectArray[17] = "E\u001f*U=aJ\nr\\g{_P\u0014@g\u007f}\u001b/D|a\\\u001bxv|kV6=ZwcJ\f/";
        objectArray[18] = "\u001dpn\u000fuc\u001e~6\b2a\u0012?H\u000f/e";
        objectArray[19] = ";m\u000bK`<NO\bE8;\tM\u0004\u0004Y-\u0005O.Zb4\u000fOZ";
        objectArray[20] = "\u001dJ\bK\n\"\u0012_PBP8\u0007\u00056^P<%N\rZK\"\u0004NZhK(\u000ec\u001fD@ \u0012Y";
        objectArray[21] = "\u0005%YI#,\u0006+\u0001Nd.\nj|\\l,\u000b%]LB2\n*`Xy+\u0000*";
        objectArray[22] = "O\u0015/\u0017@3@\u0000w#<\u0014";
        objectArray[23] = "L 2KX\"P:0\u0017B6@9{\u0006E%F|9\nM0J<2Kf8D50\u0017";
        objectArray[24] = "$\u001b{\u00040\u00018\u0001yX*\u0015(\u00022I.\u001d.\u0007h\u0004#\u0004\"Gi^+\u00188GKO !?\u0000pY";
        objectArray[25] = "gGI3\r^hR\u0011:WD}\bw&W@_CL\"L^~C";
        objectArray[26] = "PE\\\u0003k\u0006[JML\n\bPAI\u0016";
        objectArray[27] = "@I?\u0016>\u0003\\S=J$\u0017LPv[#\u0004J\u00154W+\u0011FU?\u0016\u0005:@\\";
        objectArray[28] = "FCr|l%3cys}jRmrxy0&";
        objectArray[29] = "RS\u001d]F\u0019L[\u0007\u0012$\u0005KF";
        objectArray[30] = " d\u0013~ifUD\u0018qx)4J\u0013z|s@";
        objectArray[31] = "vbc;wMs-\\4)QhPa(<Eq";
        objectArray[32] = "7lKzb_)dQ5\u0005^8\u007f\\o#X";
        objectArray[33] = "T\u0004J9\u0003:QK~-K5[\u0017Y<\u007f6_\u0001Y*";
        objectArray[34] = "/$R\u0015Jw3>PIPc#=\u001bU]vn0TYJk#;V\u0015Uc0&\\U_,23T_]pn \u0007\u0015lk./c\t~c#\"ZIA";
        objectArray[35] = "%\u000brd\u0010&9\u0011p8\n2)\u0012;$\u0007'd\u001ft(\u0010:)\u0014vd\u000f2:\t|$\u0005}8\u001ct.\u0007!d\u000f'd6:$\u0000C#\u0011:>\u0016g";
        objectArray[36] = "8$au7k<2m(Kh<\u0016=s&\u000f9$3,9u-76&Kc8'3/6t>26\u0017'qk#lq5})c\\";
        objectArray[37] = "ioY\u001f&\u001e?g\rMZ;]\u0017o?Z\n><^\u000e \\6h\f";
        objectArray[38] = "|W>z\u0012)8G75{q$T:\u007f\u0000\u0014{\b1~\u001a(?Z5u{";
        objectArray[39] = "?Dz5\u000e!>O.3s0+D*v\u001e[h\u0017r{\u0012!aI#0s5<\u0010|w\t47Dz\n";
        objectArray[40] = ",:R0(`z2\u0006bTQ\u0018Nq\u0001\u0019\u001a,:R0(`z2\u0006b";
        objectArray[41] = "+{0\f$/t#iXM\u0239\u0016#a\u000b6**g3\u000f=K";
        objectArray[42] = "HdD^hK\u0017<\u001d\n\u0001\u0152u<\u0015YzNIxG]q/";
        objectArray[43] = "xC\u0018(\u0002a\u007f\u0010\u001f\u0012\u018c\u000exBWc\u0001tq\u001c\u0006(`7\u007fM\u0017s\u001a>!\u001c\\\u0012";
        objectArray[44] = "\u0005JKK\tXR\u0015IKq\u047c?\u0014]D\u000e\u000e\u0002PMMA";
        objectArray[45] = "$'\\\u001b2D04Y\u0011@B(\u0015RD->t4V_)\u00030$_\u0010@";
        objectArray[46] = "\u0019\u0010;|\u001dk\u0015\u000e~ }5\u0011\u001a<@\u001chA\u0013$?\u0005\"\fQ@";
        objectArray[47] = "\u001dxvdA\u0010K\u007fse:\u0004I)qg:_Ozd}D\u0006H=e\u001d";
        objectArray[48] = "5~)Z85lx:P_\u0564\u000e\u007f\"\u0013\"/tv)\b1";
        objectArray[49] = "{#}\u0002fl\"%n\b\u0001\u02f9@wkW~x}3{^1";
        objectArray[50] = "IL)\u0019H\u001d\u001e\u0013+\u00190\u0145s\u0019l\u001dIY\fOk\u0018H";
        objectArray[51] = "jk\u001a*\u0002)z \u001f <.h}\u0013\u0015Q)_v\u0006'Q.y\u001b\u00117\u0005jxa\u0010<Ql\u0005w\u0001cGece\r!\u0007Ue|\u001f6P/w`\u000f*<";
        objectArray[52] = "\u0006\u0002:`N$Q]8`6\u0425<\\,oIr\u0001\u0018<f\u0006\u001b\f\u0005}vVeU\u0002:w6";
        objectArray[53] = "oob0\u001c!80`0dwU`*j\u001e&.{~\"\u0006\u001e?;+ \\e$oc8d";
        objectArray[54] = "?;m\u001b5P1\"t\u0013RA 1k\u0016.G&\\t\u0005)\u001c<dx\u001bl@\\";
        objectArray[55] = ":\u0002m\u000f#bm]o\u000f[\u0142\u0000W(\u000b\"&\u007f\u0001/\u000e#";
        objectArray[56] = "]lM-@\u000b\u00017J}\"\u0186`l\u0005.Y\u0003\\(W*RbP2\u000b8B\u001c\t5L9\"";
        objectArray[57] = "se\f:=vay\u001c&Qftn\u001dV07.{\b))}c9l";
        objectArray[58] = "&Q\u0005Hp@*O@\u0014\u0010\u0018*P8\u0019`\u0004C\u0017N\u001ek\u0019\u007fS\u001c\u001a`x";
        objectArray[59] = "\f\u001cu\u001fS_\u001c\u0017w\u00118]\u0007\u000fmn\u0001\u001c_\u0004j\u0014\bB\u000eO\u000b\n\u0002I\u0014\r4TGR\u0011u;\f\u0006^\u000e\u000bb\u000bA_n";
        objectArray[60] = "C\u0017IO\\L\u0014HKO$\u019dyN\u0000O_\u0012E\nRKT";
        objectArray[61] = "dT\nX\u007f\b3\u000b\bX\u0007\u01eb^R\u0014NcP.\\\rWk";
        objectArray[62] = "\u0014NKrE[E\u0014@cx\fL\u0014AED_\u0011L9+FVZ\u0010C\"\u0018\u0007\u0011q";
        objectArray[63] = "Ja\u007fF\u0016\u0007\u0016:x\u0016t\u056fwa7E\u000f\u000fK%eA\u0004n";
        objectArray[64] = "\u000f\u0005\u0003~q6\u001f\u000e\u0001p\u001a&\u0017\u0016\u001au\u001arS]\fn`{\r\fG\u000f~q\u0006\u0016\u00050 4\u001d\u0013}?xu\u0011\f\u0003f\u007f2\u0010l";
        objectArray[65] = "KN_}Nx\u001c\u0011]}6\u010cq\u0010IrI.LTY{\u0006";
        objectArray[66] = "qt\u001c\u0017\u001f;\u007fm\u0005\u001fx\"~\u007f`\u0012Cvkw\u001f\u000b\t;)\u0013\\C\u00120s/\u0018\u0011\u0016;\u0012";
        objectArray[67] = "\u0015\u0000_\u0019\u0003\u001d\u0018\u001bE\u0019c\u0013\u0015\u001fZ\u0013cH\u0013F]\u001e\u001d\u0011\u0014\u0001\\~";
        objectArray[68] = "(9^6\u0006\u0003l)WyoBt\u000eR5\u000f>x*Tr\u001dDl9Qxo";
        objectArray[69] = "LU?_&H\u0013E.G\u001b\u001d\u001fC<@w/K\u0001b\u0018 xM\u0000.G&D\u001cZ%V\u001b";
        objectArray[70] = "5<\u001b\u001ev q,\u0012Q\u001fp~2\u0005\u001dd\u001d2c\u0014\u001a~!v1\u0010\u0011\u001f";
        objectArray[71] = "\u0011,\n-\t\\UkO/4>(lIqE\u0002Re\u0017 \u000ec\u0011kF1U\u0019\u00185\u0017z4";
        objectArray[72] = "\u0011=\u000e\u00130CG5ZALe%Y\"5\u0005e2S).\rb#E\"1LWFn\t\u00026\u0001N:[";
        objectArray[73] = "\u0014\u0012\u0011kv\\I\u000bTo\r\u010e%\u001d\u0004:i\\\u001f\u001f\u000f,28L\u0004W*hQ[\u0014Y,\r";
        objectArray[74] = "\u001c\u001b\u0019n\u000e\\KD\u001bnv\u014b&N\\j\u000f\u0018Y\u0018[o\u000e";
        objectArray[75] = "%\u001d\u001d#D\u0012'\u0016\u000bx R1\u0017qwB\u00160\u0011\u000f.EQ1q";
        objectArray[76] = "sySO\u001aEh-\u001bW\"Wu$8HZFc%\u0018NOR\u0019\"R\u0005X\u0006b9\u0006M@>)*]IB@p-\u001aH\"";
        objectArray[77] = "%\u001e\u0004\b-8\u007f\u001e\u000bZ]n$\t\u001a\u000b]5\"P\u001d\u0006#l%\u0017\u001cf";
        objectArray[78] = "ft}g{n1+\u007fg\u0003\u03ba\\*kh|8an{a3";
        Object[] objectArray2 = objectArray;
        objectArray[79] = "\u0014C\u0000\ba\u0018CW\u0002L\u0007\t\u0013F\u001f\u000e\u0007\u0012\u0002X\u0010\u0002:H\u0002WBr`\rI[BN=\u001c\r^~BeI\u000e]\u0000\u001bb\u000e\u000f=";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl37.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl37.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherhackImpl37.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl37.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl37.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl37.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl37.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl37.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl37.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl37.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl37.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl37.b(1836992291664135L, 0L);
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
        Method method = RusherhackImpl37.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl37.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl37.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl37.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl37.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl37.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl37.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl37.b(1836992291664135L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl37.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl37.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl37.b(1836992291664135L, 0L);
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
            if (c == 's' || c == 'g' || c == '\u00cf' || c == '\u00aa') {
                field = RusherhackImpl37.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl37.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl37.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl37" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl37.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl37.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


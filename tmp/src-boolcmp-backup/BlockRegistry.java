/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.registry;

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
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2185;
import net.minecraft.class_2190;
import net.minecraft.class_2199;
import net.minecraft.class_2244;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2478;
import net.minecraft.class_2480;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class BlockRegistry {
    public static final HashMap<String[], class_2248[]> WILD_CARDS;
    public static final Map<String, class_2248> BLOCKS;
    private static String field125;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    public static class_2248[] findBlocks(String var0) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public static String getID(class_2248 class_22482) {
        long l = a ^ 0x4313636A4D86L;
        return BlockRegistry.b("\u00ed", (Object)BlockRegistry.b("\u00ed", (Object)BlockRegistry.b("\u00ff", (long)5494365447839190409L, (long)l), (Object)class_22482, (long)5491582809754398009L, (long)l), (long)5492740109759348615L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static class_2248[] getBlocks(String string) {
        Object object;
        CallSite callSite;
        long l;
        block17: {
            Object object2;
            block16: {
                block14: {
                    block15: {
                        l = a ^ 0x300B13BC272CL;
                        callSite = BlockRegistry.b("\u00d8", (long)2778782135695186890L, (long)l);
                        object = string;
                        object = BlockRegistry.b("\u00ed", (Object)object, (long)2780340594346189476L, (long)l);
                        try {
                            object2 = BlockRegistry.b("\u00ed", (Object)object, (Object)BlockRegistry.b("\u00d8", (Object)BlockRegistry.a("l", (int)23692, (long)(0x222AD23D534C87E8L ^ l)), (long)2780670011043520722L, (long)l), (long)2777361708510444472L, (long)l);
                            if (callSite == null) break block14;
                            if (object2 == false) break block15;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)BlockRegistry.b("\u00d8", (Object)class_1512, (long)2780098222324012392L, (long)l);
                        }
                        object = BlockRegistry.b("\u00ed", (Object)object, (int)BlockRegistry.b("\u00ed", (Object)BlockRegistry.b("\u00d8", (Object)BlockRegistry.a("l", (int)13031, (long)(0x3D1C488AD34BE991L ^ l)), (long)2779765994561314542L, (long)l), (long)2779958893483645338L, (long)l), (long)2778915611240799718L, (long)l);
                    }
                    object2 = BlockRegistry.b("\u00ed", (Object)BlockRegistry.b("\u00ff", (long)2780136192259055025L, (long)l), (Object)object, (long)2779608790303318702L, (long)l);
                }
                try {
                    try {
                        if (callSite == null) break block16;
                        if (object2 == false) break block17;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)BlockRegistry.b("\u00d8", (Object)class_1513, (long)2780098222324012392L, (long)l);
                    }
                    object2 = 5 >> 2;
                }
                catch (class_151 class_1514) {
                    throw (Throwable)BlockRegistry.b("\u00d8", (Object)class_1514, (long)2780098222324012392L, (long)l);
                }
            }
            class_2248[] class_2248Array = new class_2248[object2];
            class_2248Array[2 & 5] = (class_2248)((Object)BlockRegistry.b("\u00ed", (Object)BlockRegistry.b("\u00ff", (long)2780136192259055025L, (long)l), (Object)object, (long)2779701891983925504L, (long)l));
            return class_2248Array;
        }
        CallSite callSite2 = BlockRegistry.b("\u00ed", (Object)BlockRegistry.b("\u00ed", (Object)BlockRegistry.b("\u00ff", (long)2779109639814862132L, (long)l), (long)2780720676855934148L, (long)l), (long)2779271636026871712L, (long)l);
        block10: while (true) {
            CallSite callSite3 = BlockRegistry.b("\u00ed", (Object)callSite2, (long)2779154275407270479L, (long)l);
            block11: while (callSite3 != false) {
                Map.Entry entry = (Map.Entry)((Object)BlockRegistry.b("\u00ed", (Object)callSite2, (long)2779373917355415278L, (long)l));
                String[] stringArray = (String[])BlockRegistry.b("\u00ed", (Object)entry, (long)2779534075468790910L, (long)l);
                int n = stringArray.length;
                Object object3 = 3 ^ 3;
                block12: while (true) {
                    int n2;
                    int n3 = n2 = object3;
                    while (true) {
                        block18: {
                            if (n3 >= n) continue block10;
                            String string2 = stringArray[n2];
                            object3 = BlockRegistry.b("\u00ed", (Object)object, (Object)string2, (long)2779332788151776702L, (long)l);
                            if (callSite == null) continue block12;
                            if (callSite == null) continue block11;
                            try {
                                try {
                                    if (callSite == null) continue;
                                    if (object3 == 0) break block18;
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)BlockRegistry.b("\u00d8", (Object)class_1515, (long)2780098222324012392L, (long)l);
                                }
                                return (class_2248[])BlockRegistry.b("\u00ed", (Object)entry, (long)2782350522479776134L, (long)l);
                            }
                            catch (class_151 class_1516) {
                                throw (Throwable)BlockRegistry.b("\u00d8", (Object)class_1516, (long)2780098222324012392L, (long)l);
                            }
                        }
                        n3 = ++n2;
                    }
                    break;
                }
            }
            break;
        }
        return new class_2248[0];
    }

    public static void field368(String string) {
        field125 = string;
    }

    public static String V() {
        return field125;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DEC;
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
                throw new RuntimeException("org/rusherhack/client/api/utils/registry/BlockRegistry", exception);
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
            BlockRegistry.c[n2] = BlockRegistry.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockRegistry.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/utils/registry/BlockRegistry" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 24;
            case 1 -> 54;
            case 2 -> 2;
            case 3 -> 14;
            case 4 -> 56;
            case 5 -> 44;
            case 6 -> 61;
            case 7 -> 26;
            case 8 -> 35;
            case 9 -> 55;
            case 10 -> 33;
            case 11 -> 36;
            case 12 -> 58;
            case 13 -> 59;
            case 14 -> 25;
            case 15 -> 32;
            case 16 -> 63;
            case 17 -> 13;
            case 18 -> 1;
            case 19 -> 29;
            case 20 -> 40;
            case 21 -> 3;
            case 22 -> 4;
            case 23 -> 51;
            case 24 -> 60;
            case 25 -> 20;
            case 26 -> 42;
            case 27 -> 38;
            case 28 -> 21;
            case 29 -> 47;
            case 30 -> 5;
            case 31 -> 37;
            case 32 -> 30;
            case 33 -> 62;
            case 34 -> 16;
            case 35 -> 41;
            case 36 -> 49;
            case 37 -> 31;
            case 38 -> 34;
            case 39 -> 46;
            case 40 -> 6;
            case 41 -> 12;
            case 42 -> 53;
            case 43 -> 50;
            case 44 -> 43;
            case 45 -> 10;
            case 46 -> 57;
            case 47 -> 0;
            case 48 -> 8;
            case 49 -> 39;
            case 50 -> 11;
            case 51 -> 23;
            case 52 -> 15;
            case 53 -> 7;
            case 54 -> 19;
            case 55 -> 27;
            case 56 -> 48;
            case 57 -> 17;
            case 58 -> 18;
            case 59 -> 22;
            case 60 -> 45;
            case 61 -> 52;
            case 62 -> 28;
            default -> 9;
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
        BlockRegistry.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u0006\b\u001fQ^b\u0006\b\b\rRm\u001cC\b\u0013Rx\u001b2\\F\u00019";
        objectArray[1] = "M\u0002r\u0018\fSF\rcWm]M\u0006g\r";
        objectArray[2] = "\u0010YJh\u001dV\u0010Y]4\u0011Y\n\u0012]*\u0011L\rc\f\u007fF\u000f";
        objectArray[3] = "@[;\u001a</@[,F0 Z\u0010,X05]ax\rcu";
        objectArray[4] = "d_U~|_oPD1\u0001G|WMx";
        objectArray[5] = "\u0012 !_C\u001a\f(;\u0010%\u000e\u000b)\u0004[\u0019";
        objectArray[6] = "W )\u0014 q\"\u0000\"\u001b1>C\u000e)\u00105d7";
        objectArray[7] = "_[\u001a5pz*{\u0011:a5Ku\u001a1eo?";
        objectArray[8] = ")9\u000e\b\u007f?71\u0014G\u0019+005\b!";
        objectArray[9] = "p>$F(\u0005n6>\tU\u0015n";
        objectArray[10] = Boolean.TYPE;
        BlockRegistry.f[10] = "java/lang/Boolean";
        objectArray[11] = "f4}\u001en\u000bx<gQ\r\u001f|qN\u00114\fu";
        objectArray[12] = "b\u0005l-f<~\u001fnq|(n\u001c%`x h\u0019\u007f-u9dY~w}%~YBwq$X\u0003bog";
        objectArray[13] = "pDs\u0005wTl^qYm@|]:HjSz\u0018gNqUvXs\u0005VDkB}Eb";
        objectArray[14] = "%ajma~9{h1{j)x# \u007fb/}ymr{#=x*=|#}i,d%)|c7vs>=N,}\u007f/ky\u0002p\u007f#|c";
        objectArray[15] = "\u0016\u0007oC\u001av\b\u000fu\fyb\f";
        objectArray[16] = "\rj\b1\u0015M\u0011p\nm\u000fY\u0001sA|\u000bQ\u0007v\u001b1\u0006H\u000b6\u001ak\u000eT\u00116\u001dz\u0000Q\u0011l\u001dfIz\u000ew\ft5]\u0005q\u001ck\u0015A";
        objectArray[17] = "tLd\u0012vzjD~]\u001b`rAw\u0010,fqC";
        objectArray[18] = "D+OfS'Z#U)4&K8Xs\u0012 ";
        objectArray[19] = "\u0012~N\u0015\rg\fvTZb`\n~A\u0007";
        objectArray[20] = "8W0\u001b\u0000HMw;\u0014\u0011\u0007,y0\u001f\u0015]X";
        objectArray[21] = "\fuWe_B\u0012}M*=^\u0015`";
        objectArray[22] = Integer.TYPE;
        BlockRegistry.f[22] = "java/lang/Integer";
        objectArray[23] = "\u000f~\u0000\u00049|\u0004q\u0011KTx\u0004m%\u0000fe\u0000q\u0015\u0000";
        objectArray[24] = "\u001d2C\u0018-\\\u001d2TD!S\u0007yTZ!F\u0000\b\u0006\u0003q";
        objectArray[25] = Void.TYPE;
        BlockRegistry.f[25] = "java/lang/Void";
        objectArray[26] = "\u0017BWk\u0000\u0003bb\\d\u0011L\u0003lWo\u0015\u0016w";
        objectArray[27] = "(Po_*s]pdP;<<~o[?fH";
        objectArray[28] = "\u0002^c<\tk\u0002^t`\u0005d\u0018\u0015t~\u0005q\u001fd% P:";
        objectArray[29] = "t5UNTBcwYsX\u001ef-\u0002\u001fjJ\"w_J=\u0003+&\u0002H]\u0001g4eJ[\u0015#'Z\u0016\u0000\u000bvM";
        objectArray[30] = "a\u0013x\u000f\u0019\u0014,Uv\u001ad\u0004:cm\u0005\r\t]Kj\u0016YH#Wf\u001b\u0000x<W~BT\u0006 [s\u001bd";
        objectArray[31] = "S\"-\u0011\u001e$\u0013t<Aoq\u000en\u000b\u0012\u000bc\u000e\u0012%J\u0004yXr'\u0006\u0016\u001e";
        objectArray[32] = "pf)6*|th+aTj~ohe5gbJy}Tq(bs74sdp\u00143jyew\u007ft;`x\t";
        objectArray[33] = "[\u0019=p\u0004\u000b_\u0017?'z\u0019_\n\u0000:K\u001dUM`8\u0007\u000f2\u00061!\u001dMR\u0004}3z";
        objectArray[34] = "g~\"0ER,e q:\u0013W?y2^\u0002/t(jJ?l?|h\u0007G'n$|:";
        objectArray[35] = "`%k\u001cV@d+iK(Po6,WsPuJh_F\u0003c-*BHL\t";
        objectArray[36] = "p\u0007\u0013%9{;VK1\u0004n2AD%\u007fB$ZJ;iH\"G@A?8uX\u00109ti-L-~:{7BF9kb*<";
        objectArray[37] = "OGvMP\u000fZV7\u0012,WIOsr\\\u0000OX4\u0012^L]?";
        objectArray[38] = "/;n5-zdj6!\u0010orl+\u000eq~t\u0000kj.f)x ;vr\u0014?n)l|\u007fx?0q\u0002";
        objectArray[39] = ",e\bS_dl3\u0019\u0003.1q)3T_^ld\u001b^\u0015>n(\t9";
        objectArray[40] = "`X5k?|4_>m\u0006\u01fdQ\u0002ixzg:E8ag\u00191^hq~piFo9\u0006";
        objectArray[41] = "6>0gGocye27P\u001dF\u0018\u000e|F\u0006N\u000fY\nj?p/0Ht%e";
        objectArray[42] = ";ty:D-.e8e8s9wFhHoP3>}Dm;todY\u0013";
        objectArray[43] = "\u00149,4I{V$\"{#}V-8c_{P@)rZ#V~<c\u001b|*";
        objectArray[44] = "\u00138\u0004X<sF\u007fQ\rLMy?[X(.\u0001t\n\u0000<\u0013";
        objectArray[45] = "\u0005\u0006\u0005;IMY]\u001bn#\u0017Q\u001c\u0003eO%\u0005ZS9\u0019r\u0007[]f\u001e\nL\n\u0005r#";
        objectArray[46] = "f*:@m/-{bTP, {\u007fX*6;~\u0004J7)a*5_\"%%\u0011?\u001fn3`itN6']";
        objectArray[47] = "6T#Yo;mFz\\\nn9Z}Wf\\j\u001d!\u0001;\u000bo\u001d#T7s$L{@\n";
        objectArray[48] = "VMDl\u0000_\u0014S^y{[\rT]o [\u0017(\u0019g\u0015\b\u0001O[z\u001bGk";
        objectArray[49] = "X#\u001e]`\u0018Oa\u0012`hU[!G\u001cnS60V\u00196U\b%GXi)";
        objectArray[50] = "zO-( @7\t#=]E*\u001aB(lG!M\"* UFI| !R-\u000e-9<,";
        objectArray[51] = "N\u0007V%HAJ\tTr6DZ\u0014ko\u0007W@S\u000bmKE'\u0018ZtQ\u0007G\u001a\u0016f6L\u0016\u0003\f$VNZ\u0011k";
        objectArray[52] = "\u001fnpJ6LJ)%\u001fF\u0389ui/J\"\u0011\r\"~\u00126,\u00151+\u0005>EM),MF";
        objectArray[53] = "\u00112i\u001b8y\rk1\u001eSb\u00109W\u0015b`\u001bn7\u0017.r|ji\u001d/u\u0017-8\u00042\u000b";
        objectArray[54] = "\u000eu1=\u0006=Zr:;?\u0383?/m.C&Th<7^X";
        objectArray[55] = "\u0015\u000f!}F\u0018NIr,y\n$Ht-\u001d\u001b\\\u0003%u\t&\u001fHqwD^T\u0019)cy";
        objectArray[56] = "\u001e\u0011S\u0012C\u0007KV\u0006G3-0j|ohg\u001dB\n\u0016M\u001a\u0019L\bA";
        objectArray[57] = ";+\u0001\u0016T vm\u000f\u0003)%k~'\u0002MLml\f\u0007\u0015s7m\u0004Z)s9j\u0012\u0018B4hs\u000ff";
        objectArray[58] = "1Z{2yp4PrrFej]vf\u001172\t-7Fes\u0000/cwr1\f";
        objectArray[59] = "vum\fnb=$5\u0018Sf*\n4\u0017>`\u0006'(\u0005S!vp7U+j'(#h";
        objectArray[60] = "\u0019Q\u000f|b\u001a\u0011J\u0004uY\t\u000evT`%`\u0014O\\&i\u001e\bCQ\u007fY\r\u0012\fKp+\u0011KTN\u001b";
        objectArray[61] = "_E}\u0014N\u000e\u0014\u0014%\u0000s\u0012\t\u0018,\f\u0013v\n\u0019=LHG\u001f\f1\bs";
        objectArray[62] = "\u0003!PP7\u0015Hp\bD\n\u0006_|\u0012]k\u000bC\u001a\u0001\u0004k\u0010GuRZ3\u00038%PLv\u0013Sb\u0001Ukm";
        objectArray[63] = "[F\u001b,\u0018\u0004\u000e\u0001Nyh\r1\u0015\r\u007f\u0003\u001f[\u0000BcPd^\b\u0012y\u0013\u000eKG\u000e*h";
        objectArray[64] = "]\u000b=hH\u0016\u0016Ze|u\u0015\u001aYyp\u000e1\u0007Lc\fNUXT>t\u0005\u0004\u0000@\u00033K\u0016\u001aNht\u001a\u000f\u00070";
        objectArray[65] = "P(t \u001eYLq,%uWZ\u00060$\u001cZ=.77H\u001bC2;:\u0011+\\2#cEU@>.:u";
        Object[] objectArray2 = objectArray;
        objectArray[66] = "\u001d\tD?\u0007E_\u0017^*|T]\u0010'=MGGWG?\u0001U \u001c\u0016&\u001b\u0017@\u001eZ4|\\\u0011\u0007@v\u001c^]\u0015'";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BlockRegistry.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                BlockRegistry.e[n] = clazz = Class.forName(f[n]);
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
        Field field = BlockRegistry.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BlockRegistry.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = BlockRegistry.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockRegistry.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockRegistry.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockRegistry.a(clazz3, string2, clazz2)) != null) {
                    BlockRegistry.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockRegistry.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockRegistry.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockRegistry.b(93829482877634L, 0L);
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
        Method method = BlockRegistry.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BlockRegistry.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = BlockRegistry.a(l, l2);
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
                clazz3 = BlockRegistry.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockRegistry.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockRegistry.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockRegistry.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockRegistry.b(93829482877634L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockRegistry.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockRegistry.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockRegistry.b(93829482877634L, 0L);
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
            if (c == 'j' || c == 'i' || c == '\u00ff' || c == 'I') {
                field = BlockRegistry.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BlockRegistry.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BlockRegistry.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/registry/BlockRegistry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BlockRegistry.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockRegistry.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T b(Object... args) {
        return null;
    }
}


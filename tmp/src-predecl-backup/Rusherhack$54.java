/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_642;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$54 {
    public final /* synthetic */ ExtraTooltips field456;
    private final class_2371<class_1799> method29;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final Object[] f;
    private static final String[] g;

    private File field591() {
        String string;
        class_642 class_6422;
        long l;
        block4: {
            block5: {
                l = a ^ 0x6329FD067903L;
                int n = RusherhackImpl33.field535();
                Rusherhack$54 c_531B31 = string2;
                try {
                    try {
                        class_6422 = Globals.mc.method_1558();
                        if (n == 0) break block4;
                        if (class_6422 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$54.a(class_1512);
                    }
                    long unused0 = 0x613D7B8B7CBED54EL ^ l;
                    string = RusherhackImpl31.p("9+$%&':.+;/0");
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$54.a(class_1513);
                }
            }
            class_6422 = Globals.mc.method_1558();
        }
        string = class_6422.field_3761;
        String string2 = string.replace("'", RusherhackImpl31.p("\u001d"));
        long unused1 = 0x2BB55F0A875452F3L ^ l;
        long unused2 = 0x30F7AC2050F5CA0FL ^ l;
        return new File(ExtraTooltips.invoke49, (String)string2 + "__" + String.valueOf(Globals.mc.field_1724.method_5667()) + ".json");
    }

    /*
     * Exception decompiling
     */
    public class_2371<class_1799> field459() {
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

    private Rusherhack$54(ExtraTooltips object) {
        long l = a ^ 0x1D0A4E118300L;
        Rusherhack$54 c_531B31 = object2;
        Object object2 = object;
        object = c_531B31;
        ((Rusherhack$54)object).field456 = object2;
        object();
        ((Rusherhack$54)object).method29 = class_2371.method_10213((int)e, class_1799.field_8037);
    }

    public class_2371<class_1799> field218() {
        long l = a ^ 0x278EEC95D5C0L;
        return this.method29;
    }

    /*
     * Exception decompiling
     */
    public void field165() {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x128C;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$54", exception);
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
            Rusherhack$54.c[n2] = Rusherhack$54.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$54.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$54" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 47;
            case 1 -> 29;
            case 2 -> 40;
            case 3 -> 45;
            case 4 -> 16;
            case 5 -> 17;
            case 6 -> 54;
            case 7 -> 48;
            case 8 -> 7;
            case 9 -> 52;
            case 10 -> 20;
            case 11 -> 12;
            case 12 -> 38;
            case 13 -> 57;
            case 14 -> 6;
            case 15 -> 33;
            case 16 -> 13;
            case 17 -> 26;
            case 18 -> 28;
            case 19 -> 11;
            case 20 -> 34;
            case 21 -> 5;
            case 22 -> 18;
            case 23 -> 37;
            case 24 -> 19;
            case 25 -> 46;
            case 26 -> 56;
            case 27 -> 36;
            case 28 -> 14;
            case 29 -> 25;
            case 30 -> 63;
            case 31 -> 62;
            case 32 -> 43;
            case 33 -> 61;
            case 34 -> 50;
            case 35 -> 49;
            case 36 -> 0;
            case 37 -> 32;
            case 38 -> 8;
            case 39 -> 31;
            case 40 -> 39;
            case 41 -> 4;
            case 42 -> 60;
            case 43 -> 23;
            case 44 -> 35;
            case 45 -> 58;
            case 46 -> 42;
            case 47 -> 27;
            case 48 -> 59;
            case 49 -> 10;
            case 50 -> 9;
            case 51 -> 3;
            case 52 -> 55;
            case 53 -> 15;
            case 54 -> 44;
            case 55 -> 30;
            case 56 -> 51;
            case 57 -> 21;
            case 58 -> 41;
            case 59 -> 53;
            case 60 -> 1;
            case 61 -> 2;
            case 62 -> 24;
            default -> 22;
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
        Rusherhack$54.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "T \u0014}4(X(\u00156} D \u0017} 3E*\u0018>}\rD \u0017\u00016&S*\u000b";
        objectArray[1] = Void.TYPE;
        Rusherhack$54.g[1] = "java/lang/Void";
        objectArray[2] = "m\u0016!\u00045wa\u001e O|\u007f}\u0016\"\u0004\u0015ka\u0017";
        objectArray[3] = "^sOd\tb[<k`FoQ`";
        objectArray[4] = "Lno4O\u0010Ga~{\u0013\u0019@c|6\u0015Rrvi0";
        objectArray[5] = "\tZt\u0016\u0014\f\u0002UeYu\u0002\t^a\u0003";
        objectArray[6] = "{\t\u001aYj\u001aw\u0001\u001b\u0012#\u0012k\t\u0019YG\u0006w\b2\u001bh\u0018}\b\u0003";
        objectArray[7] = "Q_y4W\u007fZPh{*gIWa2";
        objectArray[8] = Integer.TYPE;
        Rusherhack$54.g[8] = "java/lang/Integer";
        objectArray[9] = "Ms//Y\u001dQi-sC\tAjfbG\u0001Go</B\u0005Rmf\u0389";
        objectArray[10] = "\t_F5\u0000x\t_Qi\fw\u0013\u0014Qw\fb\u0014e\u0001*]";
        objectArray[11] = "+|dh~\u0018+|s4r\u001717s*r\u00026F'r%";
        objectArray[12] = "$\u0005\u001fVV;$\u0005\b\nZ4>N\b\u0014Z!9?YK\fc";
        objectArray[13] = "I5)JgNI5>\u0016kAS~>\bkTT\u000flS3\u001e";
        objectArray[14] = "$\u0001w\"I -\u000ftk\n<\"\u001csmH&=\u000fneK!i-uhA,";
        objectArray[15] = "K\u00053P{}K\u0005$\fwrQN$\u0012wgV?uK'&";
        objectArray[16] = "2Q7pGJ2Q ,KE(\u001a 2KP/kqj\u0012\u0014";
        objectArray[17] = "n\u001c)e$\"r\u0006+9>6b\u0005`(:>d\u0000:e7'h@(.7#t\u001c+e;8e\u001b\".x\u001an\n;'3";
        objectArray[18] = "\u000e\nx\u0006\u0001\u0013\u0012\u0010zZ\u001b\u0007\u0002\u00131K\u001c\u0014\u0004VsG\u0014\u0001\b\u0016x\u0006:*\u000e\u001fxM\u0001";
        objectArray[19] = "%pQM{{9jS\u0011ao)i\u0018\u0000eg/lBM`c:n\u0018\u031f";
        objectArray[20] = "/RY\u001a5?#ZXQ|7?RZ\u001a\u0018##S{V85/I";
        objectArray[21] = "L\"\u001a\u0010CbP8\u0018LYv@;S]]~F>\t\u0010PgJ~\u001eQ_qJ7StBxM\u0013\u0012PW~D%\u000f_E~L>";
        objectArray[22] = "bn[VARbnL\nM]x%L\u0014MH\u007fT\u0019K\u0014";
        objectArray[23] = "xK\u0007}\u0011=xK\u0010!\u001d2b\u0000\u0010?\u001d'eqFgIa";
        objectArray[24] = "*uj>eI#{iw&U,hnqdO3{sygHg^fdit,ir||\u0002\u001aodsmU:";
        objectArray[25] = "\u000fuv\u0010X\r\u000fuaLT\u0002\u0015>aRT\u0017\u0012O0\u000b\u0005]";
        objectArray[26] = "mF#aO/q\\!=U;a_j,Q3gZ0aT7rXj\u03b3";
        objectArray[27] = "\u0005!\u007f:Y \u000e.nu#$\u001d/~:\u0015 \n";
        objectArray[28] = "Sto8]OOnmdG[_m&u@HY(dyH]Uho8fvSa";
        objectArray[29] = "4Q>)99Aq5&(v \u007f>-,,T";
        objectArray[30] = "3\u0005X\u0004\u001b[/\u001fZX\u0001O?\u001c\u0011I\u0005G9\u0019K\u0004\u0000C,\u001b\u0011\u04c7";
        objectArray[31] = "q\bTx\u0007im\u0012V$\u001d}}\u0011\u001d5\u001an{TR8\u001cq\u007f\u000eZ9\u001b2_\u0014Z;\u0014hw\u0015]";
        objectArray[32] = "afUc0Bd)ekrN";
        objectArray[33] = Boolean.TYPE;
        Rusherhack$54.g[33] = "java/lang/Boolean";
        objectArray[34] = ",\u0010}!\u001d(%\u001e~h^4*\ryn\u001c.5\u001edf\u001f)a;ia\u0011*&\u001c_\u007f\u0003";
        objectArray[35] = " Iq\u0000bQ)GrI!M&TuOcW9GhG`Pmb}Znl&UiB{";
        objectArray[36] = "j{\"0W}va lMifbk}Ia`g10Dxl'\u0002rJjde6";
        objectArray[37] = "\t\u0006+\u000er \t\u0006<R~/\u0013M<L~:\u0014<i\u0019/z";
        objectArray[38] = "s[F\u001dE=s[QAI2i\u0010Q_I'na\u0003\u0004\u0011f";
        objectArray[39] = "p>!gV:|6 ,\u001f2`>\"gB!a4-$\u001f\u001f`>\"\u001eC<g4>";
        objectArray[40] = "H\u0007N\"\u0005\u0011MHo1B\fG\u0014";
        objectArray[41] = " \u00145\u0011Cl \u0014\"MOc:_\"SOv=.w\u000b\u001c";
        objectArray[42] = "\u001a\u007f\u001fb\u0010;\u0004w\u0005-k\u001b9Z";
        objectArray[43] = "x>6)KUs1'f&Qs-\u0013-\u0014Lw1#-";
        objectArray[44] = ":G\u0010=W@d\u0007\u001e<=\u001bgE\u001dkQ)3\u0001G5\u0006~7BMh\u0003\u001bo\u0002\u0011u=EwH\u00064E\u0005p_\f\f\r\u0000g\b\u00172S@i\t}";
        objectArray[45] = "RP87S\u0013ZLo}6\u0010\u0006L\u0013>Q\u00101^8)[\fk\t<<IGRO1*Nv\u000fV(&Z\u0018\u0001K:E";
        objectArray[46] = "\u001c\u000fTe\u001a\"K\u000b\u001e-*8HV\u00192m(!\u000f\u001foNxDW_3SF\u001c\u000fTe\u001a\"K\u000b\u001e-*";
        objectArray[47] = "\u0003W\u0013P>DETRV\u0002L=\t\u001f\u001e8\u0004Y^\u001bTp4\u0000\t\u0012\u00142PW\rX\\\u0002";
        objectArray[48] = "\"!/>xD5zsq\u001bI-u)lv\u007f7w4|\u001bB,d,yiM+wv\u0000 Y:evx`^-oNgvGug#o \u001c+\u001e";
        objectArray[49] = "AO7\u00042+\u0002D(SM?\u0011@6\u000e\u001akL\u0013m[M8OLl\u0001-/\u0014\u0010#";
        objectArray[50] = "qJ\u001f:;)i]\u001eo[~vMkg4~vK/k;-fCI?`!\"1";
        objectArray[51] = "c\u0017(\fn'8\u0005\"\u001e\u001602\u0012\u0011\u0017T$8\b\u001f\u0006t24\u0012X\u0001x`:\u0004#Wv/;n";
        objectArray[52] = "\u0018\u000e\u0000P\u001a'FN\u000eQpbI\u0002\u0000aMb\u0018\u0014S\u0004\u0015\"D\tm";
        objectArray[53] = "\u001b;;\u0013X{M`a\u0003%\u000b.D\u001cq\u001c'\u001cq?\u0014\u0014;K;";
        objectArray[54] = "b2*2DXcd 3x\u000b<44//\\cioC\u0016\u0000/;</\u0004]0f";
        objectArray[55] = "p\u001cFs-\rbAY.A\u0004s\u0005Tv-6%A\u000f-paqEJa$X{\u001a_kA";
        objectArray[56] = "\r)oI{][' H\u0011O\f+P\u0011,\u0016Zw4F(\\\u0012GlUaF\u0018?7GkT`?0M|HZw2E\u0011";
        objectArray[57] = "\u0004\u0014(jRz\u001b\u0002{g8j\u0005\t'go=]Y}38d\u0014\u000f\"aF{\u0002\\/";
        objectArray[58] = ".c%9wx3r51\rc%z/C0!|:y'g%6rI `~tg(;gc \u00001#lq\":y!d\u001c";
        objectArray[59] = "o\b>\u001c\r\u0013p\u001ei[c\u041c\u000e\u00013A\u000fS1\b!\u001b\u000f";
        objectArray[60] = "U?\u000fX>.Qc\bQN8HjTP\u0019m\u00169\t<sk\u0019=\u0000X$oSu";
        objectArray[61] = "1\u001c4\u001avoiNb\u0000\u0007:T\u001c8Q=&0K<\u001bu\u0016i\u001c5[7r>\u0018\u007f\u0013\u0007";
        objectArray[62] = "!U!@E1 \u000b \u001c?'4[1]DJ\"\u0000-_\u0003s!]6\\?";
        objectArray[63] = "qEO>`\u0019/\u0005A?\nH,G\"2q\u0017%\u0005Gj1K8;\u0019r{\\yCYulVA";
        objectArray[64] = "\u0015 \\~{?C.\u0013\u007f\u0011-\u0014\";av<\u00154\u001fj\u0011yE~Y+u.A4\u0011\u001b,yHtS\u007f{}\u0002<ccq%\u0015 Y+s-x";
        objectArray[65] = "9K-Cr\u0015.\u0010q\f\u0011\r9\u000e7\u0010\u0011\u00137\u000e.\u0004c\u001c0\u001dt}*\b!\u000ft\u0005j\u000f6\u0005L\u001a|\u0016n\r!\u0012*M0t";
        objectArray[66] = "8]\u00166ORa\u0000\t&$Q6\n.'\\@ \u000b\u000e!ITZ\u0004N9HS0]\u0013&X8\"\u0006\u00147J\u0002j\u0004\u001cZ";
        objectArray[67] = "+B8\n\u001dW \u0011r\u0014g@,\u0004i\n\u000brzB3R^%+\u00157UYH#@5Vg\u0018|H3]\u0003Ox\u0002{m";
        objectArray[68] = "\u0005)J\u0004#t\u000b4Xg$~\u00067^g7z\u0000!]]\u007fx\bL";
        objectArray[69] = "H0%F=`\u001f4o\u000e\rz\u001cih\u0011Jju6h\rv<\rvo\u001a|\u0004H0%F=`\u001f4o\u000e\r";
        objectArray[70] = ";3|\u0007\u0010Y3/+MuRx7p7\u000e[dPq\u0010\f_n>\u007f\r\u001e<9=)\u0007LF|km\u0018u\u0007\u007f!nM\rGx6du";
        objectArray[71] = "T~d+;K\u000fln9C\\\u0005{]0\u0018O\u0012fr$C\u000eU7.{'YQ}fK";
        objectArray[72] = "^yr\u000b\u001a9\u001drm\\e-\u000evs\u00012sW (mT!\n}h\u0017\u0017*\u0015*";
        objectArray[73] = "D\u0000};7q[\u0018t ^4Z\"h9?.Ry)~nr\r\u001d~z$:=";
        objectArray[74] = "?`\u000fN&47|X\u0004C-aA\u001d[%Q:z\u0016\\;)ah\u001cNC+;yX\f'8\u007ff\u0019<;1gn\b\u0006s3o\u0003";
        objectArray[75] = "g`G8/Zf6M9\u0013\t9fY%D^g1\u0001I,\u0000'h\f-*Yim";
        objectArray[76] = "0yNKtSn9@J\u001e\u0006djJ\u0000\u001e\u0015`fN\u0014$]bn#";
        objectArray[77] = "x\u0004?]\u0017z&D1\\}?%\u0006RQ\u0006t,D7\tF(1zi\u0011\f?p\u0002)\u0016\u001b5HA/\u001d\u0006|0\u0001(\n\fD";
        objectArray[78] = "\u00182\u001a\u0014f#\u001ekT\u0011W\"J)\u0005\u0010;\u0010\u001ak[HW;J,\u000b\u0019% ]e\u0019w";
        objectArray[79] = "-\u0005M[\u001b\u0004&V\u0007Ea\u0013*C\u001c[\r!|\u0005F\u0002Yvz\u0002L\u0006Q\u0012-\u0006\u0006Na\u001c*\u0001D\u0002\f\u0014\u007f\u0003G<";
        objectArray[80] = "u0\u0019(A!tf\u0013)}y''\u0003>\u0011Ksf^i}`rd\u0007)\u0005d.c\u000eY";
        objectArray[81] = "\u007fKdRmipC|R\u000f\u0188\u0013\u001c}\u0006kfvD=ZvX";
        objectArray[82] = "C\"{\r\u001c\u0015R<a\t'\nE6eX'OQ#c\r_\u000fV4i5";
        objectArray[83] = "\u0019\u000bU[0\u0012N\u000f\u001f\u0013\u0000\fIN\u0001\bk\u001b$K\f\u0005jJ@_\u0002Z:vY_\u0001\u000b<\u0012MQ^[\u0000K\u0019\u0006_Qd\u001c\u001dL\u0017a";
        objectArray[84] = "$aT+\u0011t;w\u0003l\u007f\u021eE<LxN\"{b\fvO";
        objectArray[85] = "\u00107vN\u0005n\u000f!!\tk;q8+\u0013\u00079\u001bav\f\u0017R\u0013as\u001c\u00008J<l\fk";
        objectArray[86] = "JGqmPt\tLn:/k\u0016YtlCYD\u0014,:/w\u0002Llb\u0016h\u001aEw\u000b";
        objectArray[87] = "\u000e)A`~\u0010\u0007;\u001b`\u0002\u0215j'MgcU\u0011&\u0013f?";
        objectArray[88] = "XBN)\u000b`WJV)i\u049c4\u0015W}\roQM\u0017!\u0010Q";
        objectArray[89] = "`I>[o/s\r!\u001a_ ~\u0013?\b_3z\u0015)\u000be{x\u001dD";
        objectArray[90] = "(' Z~\u0002~)o[\u0014\u0016(5\u001f\u0002)I\u007fy{U-\u00037I#Fd\u0019=1xTn\u000bE";
        objectArray[91] = "sC\u0004\u0013V\u0005{_SY3\u0006'_/\u001aT\u0006\u0015Z\f\u001d^\u001aJ[W\u0018\r\u000b!\u0018\n\u001a]`0\u001d\u0017_\u0003\u0004#Y\b\u001e3";
        objectArray[92] = "\\<\u0005\u0002\u001f\u0004\u001f7\u001aU`\u001b\u0000\"\u0000\u0003\f)Ro^\\`\u0018W9\u001eXY\u001b\n\"\u001dd";
        objectArray[93] = "|*\u0015\u007f\u0005K}t\u0014#\u007f[c(\u0017b\u0012vt:0\u007f\u001b]\u0019#Dy\u0001\f  \u0019b\u00020";
        objectArray[94] = "YoH\r\u001f@\u000ek\u0002E/I\u001d/\u0011ST$_/\tL\u0017\\\u001f(\u001eF/B^5\u0006\u000b\u0016A\u0003.\u00057";
        objectArray[95] = "\u0002f7Dn\\\u0010(!\u0005\u0014\u0004\u0011ZgVn\u0010Fgf\u0000d\u0011";
        objectArray[96] = "aJz~l ~\\-9\u0002\u0530\u0000Bs+cf{C-*?\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[97] = "\u0004\u001d\u0015F\u000b\u0004\u000eB\u0000LnX\u0006]\u000bQ\u0002jV\u001eS\u0007U=\rF\u0011T\u0017O\u0002A\u0002\u000enDS_\u0017\b\u001fYVC\u00146";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$54.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$54.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Rusherhack$54.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$54.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$54.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$54.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$54.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$54.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$54.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$54.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$54.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$54.b(392038542046222L, 0L);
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
        Method method = Rusherhack$54.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$54.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$54.a(l, l2);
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
                clazz3 = Rusherhack$54.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$54.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$54.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$54.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$54.b(392038542046222L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$54.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$54.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$54.b(392038542046222L, 0L);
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
            if (c == 'B' || c == '\u00d8' || c == 'E' || c == '\u00f2') {
                field = Rusherhack$54.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'B' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'E' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$54.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$54.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$54" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$54.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$54.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


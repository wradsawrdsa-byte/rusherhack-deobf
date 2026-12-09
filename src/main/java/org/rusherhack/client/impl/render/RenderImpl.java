/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.github.weisj.jsvg.rh.parser.SVGLoader;
import com.github.weisj.jsvg.rh.view.ViewBox;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.security.Key;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.Render;
import org.rusherhack.local.LocalAccess;

public final class RenderImpl {
    private static final Map<IGraphic, Render> field170;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    private static class_1011 field612(VectorGraphic var0) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private RenderImpl() {
    }

// [decompilation] body replaced: obfuscated control flow
    private static class_1011 string96(IGraphic var0) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public static Render field598(IGraphic var0) {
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

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-6117338008468010129L, -1022511330259149502L, MethodHandles.lookup().lookupClass()).a(480779920527L);
        long l = a ^ 0x725EC94DF769L;
        e = new Object[86];
        f = new String[86];
        RenderImpl.a();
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u0016>\u00e9p\u0091$\u009f\u00c6\u0000#\u00caP,1\u00e2\u000f\u00a3p\u00a13\u00c6y\u00d2\u0015\u00f7\u00e1\u001f\u00c2\u008a\\F\u00c6\u00d5c\u00f6\u00dc\u00ca+\u00f3T\f\u00ba\u001b\u00bb\u00ec\u00aaO$(\u00ec\u00c9\u00d4\u00bb\u00c5B\u00b8[|\u00a6\u00a4\u0088X\u001d\u00a8\u00f4I\u00ae\u00d6\u00e2\u00903V\u00d9>r#\u00de(\u001b\u0092\u00c2\u00c39T`\u007f\u00f9,$0R\u001f\u00c8|\u00af\u00c2\u00ef\u008e\u00c4\u00c5\u001b\u0082\u00ed\u0090Q\u001c/\u0087\u00ecA=\u00f3\u0097\u0085}\u00149tr}S\u0098^\u00ce\u0099lx*\u0010\u00aa\u0019M\u00b3\u00d0\u0015\u00d4\u00101";
        int n2 = "\u0016>\u00e9p\u0091$\u009f\u00c6\u0000#\u00caP,1\u00e2\u000f\u00a3p\u00a13\u00c6y\u00d2\u0015\u00f7\u00e1\u001f\u00c2\u008a\\F\u00c6\u00d5c\u00f6\u00dc\u00ca+\u00f3T\f\u00ba\u001b\u00bb\u00ec\u00aaO$(\u00ec\u00c9\u00d4\u00bb\u00c5B\u00b8[|\u00a6\u00a4\u0088X\u001d\u00a8\u00f4I\u00ae\u00d6\u00e2\u00903V\u00d9>r#\u00de(\u001b\u0092\u00c2\u00c39T`\u007f\u00f9,$0R\u001f\u00c8|\u00af\u00c2\u00ef\u008e\u00c4\u00c5\u001b\u0082\u00ed\u0090Q\u001c/\u0087\u00ecA=\u00f3\u0097\u0085}\u00149tr}S\u0098^\u00ce\u0099lx*\u0010\u00aa\u0019M\u00b3\u00d0\u0015\u00d4\u00101".length();
        int n3 = 48;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = RenderImpl.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[3];
                field170 = Collections.synchronizedMap(new IdentityHashMap());
                break;
            }
            n3 = string.charAt(n4);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4F18;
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
                throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl", exception);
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
            RenderImpl.c[n2] = RenderImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RenderImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 12;
            case 1 -> 4;
            case 2 -> 29;
            case 3 -> 11;
            case 4 -> 25;
            case 5 -> 43;
            case 6 -> 52;
            case 7 -> 0;
            case 8 -> 40;
            case 9 -> 24;
            case 10 -> 55;
            case 11 -> 7;
            case 12 -> 23;
            case 13 -> 54;
            case 14 -> 5;
            case 15 -> 48;
            case 16 -> 22;
            case 17 -> 37;
            case 18 -> 6;
            case 19 -> 18;
            case 20 -> 59;
            case 21 -> 34;
            case 22 -> 30;
            case 23 -> 32;
            case 24 -> 51;
            case 25 -> 58;
            case 26 -> 57;
            case 27 -> 42;
            case 28 -> 53;
            case 29 -> 38;
            case 30 -> 17;
            case 31 -> 9;
            case 32 -> 60;
            case 33 -> 39;
            case 34 -> 14;
            case 35 -> 41;
            case 36 -> 46;
            case 37 -> 8;
            case 38 -> 45;
            case 39 -> 28;
            case 40 -> 19;
            case 41 -> 33;
            case 42 -> 62;
            case 43 -> 63;
            case 44 -> 56;
            case 45 -> 35;
            case 46 -> 26;
            case 47 -> 15;
            case 48 -> 2;
            case 49 -> 20;
            case 50 -> 36;
            case 51 -> 31;
            case 52 -> 1;
            case 53 -> 13;
            case 54 -> 21;
            case 55 -> 44;
            case 56 -> 27;
            case 57 -> 61;
            case 58 -> 50;
            case 59 -> 16;
            case 60 -> 3;
            case 61 -> 47;
            case 62 -> 49;
            default -> 10;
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
        RenderImpl.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "Y>\u0018fEYE$\u001a:_MU'Q+[ES\"\u000bf^AF Q:RBR)\rf\u0514";
        objectArray[1] = "\u0013*!:\u0014\u0014\u0018%0un\u0010\u000b$ :X\u0014\u001c";
        objectArray[2] = "lJ\u0014\fY\u000blJ\u0003PU\u0004v\u0001\u0003NU\u0011qpQ\u0012\u0005S";
        objectArray[3] = "_#8b\fQZl\u0007mRMA\u0011:qGYX";
        objectArray[4] = Void.TYPE;
        RenderImpl.f[4] = "java/lang/Void";
        objectArray[5] = ";GB6^U']@jDA7^\u000b{@I1[Q6MP=\u001bW}BD1G\u000b\u007f^A$]L{\u0002i\u0013GDhDI7";
        objectArray[6] = "yQa[\u000f0eKc\u0007\u0015$uH(\u0016\u0011,sMr[\u001c5\u007f\rt\u0010\u0013!sQ(\u0012\u000f$fKo\u0016S\u0013s@r\u001a\u000f\u0002dBv\u001d\u0014&";
        objectArray[7] = "[~(u\u0001[Gd*)\u001bOWga8\u001fGQb;u\u001aCD`a)\u0016@Pi=u\u020d";
        objectArray[8] = "\u0007T";
        objectArray[9] = "t;\u0000JWUi.XB\u0014Uy?Xi\fRx?\u0004N\u001d}s;\u0011N";
        objectArray[10] = Integer.TYPE;
        RenderImpl.f[10] = "java/lang/Integer";
        objectArray[11] = "8vBs\u000eP7c\u001aGrw";
        objectArray[12] = "\u0004Y\u0013=Q(\u000fV\u0002r,0\u001cQ\u000b;";
        objectArray[13] = "2i\u0013{\b\"%n\u000b7A<4o\r?A!\"p\u0019{\u001d#\u007fp\u00170\u0018e\u0017j\u00114\u001b\u00188|\u001b";
        objectArray[14] = Float.TYPE;
        RenderImpl.f[14] = "java/lang/Float";
        objectArray[15] = "w?^\u0018\n<k%\\D\u0010({&\u0017U\u0014 }#M\u0018\u0011$h!\u0017\u03be";
        objectArray[16] = "E\f\u0011\u001c{YX\u0019I/0VK\b\u0015\u0014;_g\u0004\t\t&";
        objectArray[17] = "W\u00162)/\u0013J\u0003j\u001ad\u001cY\u00126!o\u0015u\u001e*<rVv\u0012=";
        objectArray[18] = ".);n9\u001b2392#\u000f\"0r#'\u0007$5(n*\u001e(u.%%\n$)r'9\u000f135#e/#((2*\r5\u001c.!;\u0006(8";
        objectArray[19] = "\u001boE\u0002%Y\u0010`TMFT\u0005f";
        objectArray[20] = "\tOuHtT\u0014Z-n(T\u0013FjJ)\u0007'";
        objectArray[21] = "aA0\u0012_9bOh\u0010\u00196yS#\u0007_\u0014cA4\u0000\u0014#";
        objectArray[22] = "hQ";
        objectArray[23] = "i\u0016\u0004'Dd~\u0011\u001ck\rzo\u0010\u001ac\rgy\u000f\u000e'Qe$*?Ngbi\f\u0004lMy";
        objectArray[24] = "b\bK\u0000j\u0014\u007f\u001d\u0013\"+\u0018x\u0006S\u0004*\u0001";
        objectArray[25] = "45vM \u0016#2n\u0001i\b23h\ti\u0015$,|M5\u0017y,r\u00060Q\u00013~\u0014\u0005\u0010/";
        objectArray[26] = "$H";
        objectArray[27] = "dfE\b%\u0012sa]Dl\fb`[Ll\u0011t\u007fO\b0\u0013)yIT1\u001eu'{p\u00057hhLC0";
        objectArray[28] = "<0_ |q+7Gl5o:6Ad5r,)U ipq/S|h}-q~az|:-qaul:'F";
        objectArray[29] = "+\u000e\u0007G\u0007) \u0001\u0016\bf'+\n\u0012R";
        objectArray[30] = "(\u001cc\u0014av(\u001ctHmy2WtVml5&&\n=.b\u001a{[\u007fl\u0019H'\u000b>";
        objectArray[31] = "@\u000f)H;\u0011C\u0001qJ}\u001eX\u001d:];,^\u000f1Mt\rN-7Hg\fO\u001a,";
        objectArray[32] = "5@x,\u0016T)Zzp\f@9Y1a\u000bS?\u001c|m\tL;\\{,'N7_~l\u0000t.[sq";
        objectArray[33] = "B\\&\bQC^F$TKWNEoELDH\u0000-IDQD@&\bjzBI";
        objectArray[34] = "\u001c)!RT.i\t*]Ea\b\u0007!VA;|";
        objectArray[35] = "\u0019}i<y\u001e\u0007uss\u001a\n\u0003";
        objectArray[36] = "`\u001c\u001bZ''|\u0006\u0019\u0006=3l\u0005R\u00179;j\u0000\bZ\u040a";
        objectArray[37] = "\u00034e}!n\u001f.g!;z\u000f-,0<i\thn<4|\u0005(e}\u001ft\u000b!g!";
        objectArray[38] = "S%\u001e1z\u001aO?\u001cm`\u000e_<W|d\u0006Y9\r1\u0213";
        objectArray[39] = "s:PRC\u001em2J\u001d.\u0004u7CP\u0019\u0002v5U";
        objectArray[40] = "+\t\u0018u7\u0018x\r\u0007cZIx\f#]\u0010&*\u0013@t#\u001d\u007f\u0010\u0017vZ\u0019vI\u001fkaLu\u001e\u001d\u0012eE,\u0016\u0000)0F{\u0014y";
        objectArray[41] = "=V;\u00019\u001e~\u0013:\u0017\u0006\\l\u0015\u0011\u000eigl\b%\u0010z'>\ns\u0016\u007f\u001ck\t$\u0014\u0006\u001c<\n$\u000ex]8R(p";
        objectArray[42] = "jo\u000b{\u0012\u001d4lU'uF <^f\u0018-j7Tj\tF7mLyu\u001ddmV}ECg3\n\u001a";
        objectArray[43] = ":\ry!y#!J|?A30\bF>pe-D:/8<?t%lx,m\b4$!>]";
        objectArray[44] = "s\u0005\"^\u0018\u0004sS;Rv\u0016#\u0007,Qv\u0000y\u000f!\\\u0012T>U`";
        objectArray[45] = "rzb$N)\"qg)p6\u001b(e)\u00002pu?1\u0013N+~`:\f%v$x)p";
        objectArray[46] = "3e@0u\bcn\u001a*\u0010%\u0014[r\u0000V:\u0018Ca\bY=\u0018LjI{['s[5o\u001bh3";
        objectArray[47] = "Kl@\u000f,T[mX\u0018]]J*`\t<]G* [>\u000bA/\u001b\u000e=\\CV";
        objectArray[48] = ">\u0014\u0001!H7\"KJF\u0430Ma\n\u0000&Y|f\t\u000e+6t8L\u001f:\\*'\u001d\u000eF";
        objectArray[49] = "\u0007$\u0004bE\b\u0017%\u001cu4\u0001\u0006b;hX\u0012\u000b\u001e[j\r\b\u0012%\u000eiZ\nk";
        objectArray[50] = "\u0014[\u001e;\u000f\u0019\u0014\r\u00077a\u0014HT\u00034\u001dtL\u000e\b%\f\u0010\u0018IRd";
        objectArray[51] = "k>p\u000e\u0011u\u007f<(^/sn.O\u0001L/a'tTOxc^p]\u0016p~e%^Ar\u0007a,\u0007Io<4/PK\u0016";
        objectArray[52] = "X~e-40R\"12J\u0576 6e&64\u0011=&3r";
        objectArray[53] = "j'\u000f\u0004~i9#\u0010\u0012\u0013<.3\u0007\u001f~\u0018.7\u0016\u0003r</^\u0003Yn7e \u0012\u0019\u007f,T";
        objectArray[54] = "9F'\u0003T7d\u001c?\u0010(3d\\\u000e\u0002T1r )\nW\"yZ+MX1\tA&\u0003\u00121oC<L\u0016\\";
        objectArray[55] = "&\u000eX\u000e|#6\u0012\r\u0015\u001a;$\f^\u0012`A)UU@'+)\u0005Q\u0005\u001a,s\u0017RNd=3\u0006I\u007fz<&P\\\u0011b,q\t2D'\"'\u0014L\u0005#z+j";
        objectArray[56] = "=#^2Lq!|\u0015U\u056a\u000be\u007f^$\r2&:_222;{@)Xl$*QU";
        objectArray[57] = "G\rd6e`[R/Q\u01bf\u001aD\u0017*-#e_P/3";
        objectArray[58] = "LW)\u000fr\t\\V1\u0018\u0003\bX\u0000/%e\u0017]\u0011\u0012\u0018y\u0002I\bI^3\rOPy\u001a\u007fVRm";
        objectArray[59] = "\u007f\u000f\u000e{\u0013@;CUf.\n(V\u0000]J\u0014\u000fN\u0010yUp$]\u001c.C\u0016&GS*.";
        objectArray[60] = "}$5!s|-/o;\u0016QZ\u001a\u0007\u0003JHP\b\u001d\u000f]UQ\u0017\n\u001fR\u0012|v.!hnh6aa";
        objectArray[61] = "?\u0016\f8\u0001Hc\u0017\r78\u001c9\u0005\fQ\u0002H<\u0003]aF\u0004g\u001e`a\u0006D?\u000bP?\u0005\u001acl\u0003hXC9W\n<Q\u001c^\u0003\u0004;I\u001e<\u0013\u0018nRx";
        objectArray[62] = "H/a\\\u0011\t\u0018$;Ft9k\u0004Yh#<~\u001aCf90z\u001d^ht\u0004\u0013yt\u0015\b\u0015[ f";
        objectArray[63] = "Pqy1$BA1h*\u0015GP7^<sPP1e7z|\\-xQ~\u0001C2z-jA\fr\u00042$\u0005M{x#l\\_K?lvRC5~h.^=";
        objectArray[64] = "\u001d7^;s3M1\fr\u000b\u01ef `Ww:1\u001cmL*sW";
        objectArray[65] = "H5\u001dj\"\u001a\\7E:\u001c\u0003C(D6\u001c\u0010\u001f1S7xDXk\u0012Z#\u001a\u001d3[av\u0019J1\"";
        objectArray[66] = "~Qop\u00073nM:ka*pGh\u0001P?cZklPizV\u0005";
        objectArray[67] = "vN65\u0000ej\u0011}R\u0017\u001f+\u001465\u001f\"t]$8~&+\\ 3CybN-R";
        objectArray[68] = "9@A\ri\u0000g_\u0010\u001c\u0015\u000fm^\u001a\u0005y=>\u001bK^,j?AC\u0004lQjB\u0014\u0006\u0015Uc\u001b\u001c\u001b.\u0000`L\u001eb*\t9D\u0003Y\u007f\nnFzY(\tn\\\u0004\u0018,Qb\"";
        objectArray[69] = "\u0003\u0004!\u0010\u0005Y\u0015\u0000,\u001fkZ\u001fC+\u001ak\u0007\u0003Z<\u001c\u0000ZYB/`\f\b^A\"Z[P\u0014IL[VT\u000bG2\u001aR\f\u00079";
        objectArray[70] = "lG&`Zxw\u0000#~b\u007fvB\u0019\u007fS>{\u000een\u001bgi>z-[w;Bke\u0002e\u000b](%\u00127wL`|\u0000\u0007";
        objectArray[71] = "p,\u0019\u0006mT.3H\u0017\u0011[$2B\u000e}iuu\u001aX\u0011\u0004y,MT!@5wPi(\\r!^\u0003vC#0\"";
        objectArray[72] = "q97*\u0013ip~w5-7tmj7ze$11[I`,q0kH'ln";
        objectArray[73] = "\n\u0001\u0007ExHNM\\XE\u0013TV\u001eGEC\rR\u000bT;\u0002\t\n\u0007*";
        objectArray[74] = "\u001b8N8%1\u0012lGgBa\u0002lG\u007f/F\u0015oG~&vxb\u0017cymCkCj&\n";
        objectArray[75] = "u!*UL/r\"$X#y61<tEf3 \u0001IYs'9Z\u000f\u0013|!ajK_'<\\";
        objectArray[76] = "DYwnNqD_ver@|mL>rpY\\e~\br\u001eSv";
        objectArray[77] = "-/}]z\u0015<olFK\u0007!nxZ0\u0006@.=^%\u0015>o9\u0006)k";
        objectArray[78] = "\u0017\u0000\n\u0006V!\u0015UJ\u001cm<\u001cW[\u0007\u0017 \u000bPB\n\u0001\u0002\u0004I0\u0000\u0014x\u0011\tO\u001bS}\u000f1W\u001eR;UNLYW%m";
        objectArray[79] = ")ZD|\u0001\u001fj\u001fEj>]x\u0019nsQyt\tIm>\u0019v\\St\u0005Lu\u000bQ\r\u0005\u001bv\u000bKsD\u001f.\u00075";
        objectArray[80] = "N+,A\u0012RV1e[(\u000e+g2DX^@:h\\K\"\u001b17WTIFk/D(";
        objectArray[81] = "vQ\nI\u00109bSR\u0019.?sA5\u0010\u0015>k\\QDRd*1\\BJ+wU\b\u0005\u0010j\u001aX\u000e\u001d_7~\fIG\u001eZ";
        objectArray[82] = "<\u0001F\u00100\u001eb\u001e\u0017\u0001L\u001fa\u0004\u0006\u0012LO8\u0000\u0013\u00012\u000e<X\u001f\u007f";
        objectArray[83] = "\tms\u0005\n Yf)\u001fo\u0010*FK18\u0007%^W5+\u000f*YA;)N\u00003/\f_2\u0011{v\u001e";
        objectArray[84] = "5\u0019\u001dc%1<\u0002S9W\u01e2L[\u000f?8<&\u0005\u0010n)@w_\u000ej)>6[VfW";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "hk^\"J\u001c7\"L/+H=>t8SY+?T>FMQk\u00164L@l4_&A!joL+U_+k\u0014'+";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderImpl.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderImpl.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RenderImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RenderImpl.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderImpl.a(clazz3, string2, clazz2)) != null) {
                    RenderImpl.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderImpl.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderImpl.b(2056739854622167L, 0L);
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
        Method method = RenderImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RenderImpl.a(l, l2);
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
                clazz3 = RenderImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderImpl.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderImpl.b(2056739854622167L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderImpl.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderImpl.b(2056739854622167L, 0L);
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
            if (c == '\u00aa' || c == 's' || c == '\u00cc' || c == 'J') {
                field = RenderImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 's' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RenderImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


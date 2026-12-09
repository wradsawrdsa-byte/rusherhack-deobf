/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.config;

import java.io.File;
import java.io.FileInputStream;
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
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class TextConfiguration
extends Configuration {
    private boolean field208;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map h;
    private static final Object[] i;
    private static final String[] j;

    public TextConfiguration allowNewLines() {
        long l = b ^ 0x43581200FF52L;
        TextConfiguration textConfiguration = this;
        TextConfiguration.c("s", (Object)textConfiguration, (4 ^ 5) != 0, (long)1687625197087499516L, (long)l);
        return textConfiguration;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void write(ISerializable<?> var1_4) {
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

    public TextConfiguration(String string, File object) {
        long l = b ^ 0x42D0A15E764DL;
        TextConfiguration textConfiguration = object2;
        Object object2 = object;
        Object object3 = object = textConfiguration;
        TextConfiguration.c("s", (Object)object3, (boolean)(5 >> 3), (long)-7028808794239357469L, (long)l);
    }

    public static TextConfiguration createConfiguration(String string) {
        long l = b ^ 0x361EDE8838EBL;
        return new TextConfiguration(string, new File((File)((Object)TextConfiguration.c("\u00da", (Object)TextConfiguration.c("\u00c9", (long)-3398636633927981315L, (long)l), (long)-3398467125088065534L, (long)l)), string + (String)((Object)".txt")));
    }

    public TextConfiguration(File object) {
        long l = b ^ 0x60C0AD643E5EL;
        TextConfiguration textConfiguration = object2;
        Object object2 = object;
        Object object3 = object = textConfiguration;
        TextConfiguration.c("s", (Object)object3, (boolean)(5 >> 3), (long)-2997280017290697232L, (long)l);
    }

    /*
     * Loose catch block
     */
    @Override
    public void read(ISerializable<?> object) {
        block14: {
            Object object2;
            Object object3;
            long l;
            block13: {
                l = b ^ 0x6B960FEB99E4L;
                CallSite callSite = TextConfiguration.c("\u00dd", (long)8203867341911026351L, (long)l);
                TextConfiguration textConfiguration = object3;
                object3 = object;
                object = textConfiguration;
                object2 = object3;
                if (callSite != null) break block13;
                try {
                    block15: {
                        if (!(object2 instanceof TextSerializable)) break block14;
                        break block15;
                        try {} catch (Throwable throwable) {
                            throw TextConfiguration.c("\u00dd", (Object)throwable, (long)8203789163521621816L, (long)l);
                        }
                    }
                    object2 = object3;
                }
                catch (Throwable throwable) {
                    throw TextConfiguration.c("\u00dd", (Object)throwable, (long)8203789163521621816L, (long)l);
                }
            }
            TextSerializable textSerializable = (TextSerializable)object2;
            CallSite callSite = TextConfiguration.c("\u00da", (Object)object, (long)8203452369433647100L, (long)l);
            try {
                if (TextConfiguration.c("\u00da", (Object)callSite, (long)8203901358297580988L, (long)l) == false) {
                    TextConfiguration.c("\u00da", (Object)object, (Object)object3, (long)8204853918830684232L, (long)l);
                }
            }
            catch (Throwable throwable) {
                throw TextConfiguration.c("\u00dd", (Object)throwable, (long)8203789163521621816L, (long)l);
            }
            try {
                object3 = new FileInputStream((File)((Object)callSite));
                try {
                    TextConfiguration.c("\u00da", (Object)textSerializable, (Object)TextConfiguration.c("\u00dd", (Object)object3, (boolean)TextConfiguration.c("\u00f9", (Object)object, (long)8204871201740112458L, (long)l), (long)8202791762336424223L, (long)l), (long)8204048614929199575L, (long)l);
                }
                catch (Throwable throwable) {
                    Throwable throwable2;
                    try {
                        TextConfiguration.c("\u00da", (Object)object3, (long)8203518762951638958L, (long)l);
                        throwable2 = throwable;
                    }
                    catch (Throwable throwable3) {
                        Throwable throwable4 = throwable;
                        throwable2 = throwable4;
                        TextConfiguration.c("\u00da", (Object)throwable4, (Object)throwable3, (long)8204539120157258163L, (long)l);
                    }
                    throw throwable2;
                }
                TextConfiguration.c("\u00da", (Object)object3, (long)8203518762951638958L, (long)l);
                return;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[2];
                objectArray[3 ^ 3] = TextConfiguration.c("\u00da", (Object)callSite, (long)8203205799660918706L, (long)l);
                objectArray[5 >> 2] = exception;
                TextConfiguration.c("\u00da", (Object)TextConfiguration.c("\u00f9", (Object)object, (long)8203952671117829354L, (long)l), (Object)TextConfiguration.c("\u00dd", (Object)TextConfiguration.b("s", (int)16772, (long)(0x16330CFD5DE5D606L ^ l)), (long)8204679659695117339L, (long)l), (Object)objectArray, (long)8204226387055615277L, (long)l);
            }
        }
    }

    public static TextConfiguration createConfiguration(String string, String string2) {
        long l = b ^ 0x243CFFB44590L;
        String string3 = string;
        string = string2;
        string2 = string3;
        return new TextConfiguration(string2 + "/" + string, new File((File)((Object)TextConfiguration.c("\u00da", (Object)TextConfiguration.c("\u00da", (Object)TextConfiguration.c("\u00c9", (long)-5931645471877784698L, (long)l), (Object)string2, (long)-5933066157311355605L, (long)l), (long)-5932038929095846535L, (long)l)), string + (String)((Object)".txt")));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String b(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6653;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/config/TextConfiguration", exception);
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
            TextConfiguration.d[n2] = TextConfiguration.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextConfiguration.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/config/TextConfiguration" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 15;
            case 1 -> 3;
            case 2 -> 5;
            case 3 -> 21;
            case 4 -> 58;
            case 5 -> 30;
            case 6 -> 1;
            case 7 -> 23;
            case 8 -> 7;
            case 9 -> 37;
            case 10 -> 27;
            case 11 -> 4;
            case 12 -> 46;
            case 13 -> 31;
            case 14 -> 24;
            case 15 -> 48;
            case 16 -> 10;
            case 17 -> 12;
            case 18 -> 39;
            case 19 -> 28;
            case 20 -> 47;
            case 21 -> 11;
            case 22 -> 34;
            case 23 -> 13;
            case 24 -> 63;
            case 25 -> 16;
            case 26 -> 33;
            case 27 -> 32;
            case 28 -> 40;
            case 29 -> 6;
            case 30 -> 43;
            case 31 -> 36;
            case 32 -> 62;
            case 33 -> 53;
            case 34 -> 60;
            case 35 -> 35;
            case 36 -> 51;
            case 37 -> 44;
            case 38 -> 56;
            case 39 -> 17;
            case 40 -> 45;
            case 41 -> 25;
            case 42 -> 14;
            case 43 -> 55;
            case 44 -> 29;
            case 45 -> 18;
            case 46 -> 38;
            case 47 -> 42;
            case 48 -> 19;
            case 49 -> 59;
            case 50 -> 22;
            case 51 -> 57;
            case 52 -> 0;
            case 53 -> 8;
            case 54 -> 61;
            case 55 -> 52;
            case 56 -> 2;
            case 57 -> 54;
            case 58 -> 41;
            case 59 -> 20;
            case 60 -> 49;
            case 61 -> 26;
            case 62 -> 9;
            default -> 50;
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
        TextConfiguration.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] = "g:NA\u000eDbu~ILHZ)QTE_";
        objectArray[1] = "F(#\u0011G\u000fM'2^:\u0017^ ;\u0017";
        objectArray[2] = Void.TYPE;
        TextConfiguration.j[2] = "java/lang/Void";
        objectArray[3] = "eaA\u0000@.y{C\\Z:ix\bM^2o}R\u0000S+c=EA\\=ct\bm]5lzA[@:~zI@";
        objectArray[4] = "D2(%\u0007~A}\u0018-Er";
        objectArray[5] = Boolean.TYPE;
        TextConfiguration.j[5] = "java/lang/Boolean";
        objectArray[6] = "qp60\u001anmj4l\u0000z}i\u007f}\u0007i{,=q\u000f|wl60!Wqe";
        objectArray[7] = "\u001e\u0007Pg\u0019Ek'[h\b\n\n)Pc\fP~";
        objectArray[8] = "5\u0001M~\u0002\b6\u000f\u0015yE\n:N}v@\u0003,";
        objectArray[9] = ";M4e6c8Clbqa4\u0002\u0012ele";
        objectArray[10] = "9\u0005J\u0006\u001e\u001aL'I\bF\u001d\u000b%EI+\u0014\u00120o\u0017\u001c\u0012\r'\u001b";
        objectArray[11] = "M0\u0004I8^Q*\u0006\u0015\"JA)M\u0004%YGl\u000f\b-LK,\u0004I\u0003gM%\u0004\u00028";
        objectArray[12] = "=!ye\u001cp>/!b[r2n\\pSp3!}`qq'9@tFw8.";
        objectArray[13] = "Vv\b\r\r#Jl\nQ\u00177ZoA@\u0010$\\*\u001cF\r?Xh\u0006Y\u001axpW\nQ\u00167Um\u0015B\u001d:\\";
        objectArray[14] = "PSi\b\u0010\u000b[\\xGq\u0005PW|\u001d";
        objectArray[15] = "GCG<V\b[YE`L\u001cKZ\u000eqH\u0014M_T<E\rA\u001fU{\n8DTMwJ\t`PNvH\u0018ZsAaA";
        objectArray[16] = "AOz6.\"4oq9?mIwb>6$!";
        objectArray[17] = "F]Fa'7ZGD==#JD\u000f,9+LAUa42@\u0001B ;$@H\u000f\u001b0:]lN!3+NZS.!+FA";
        objectArray[18] = "\u0012:^\u0019gx\u00195OV\u001d|\n4_\u0019+x\u001d";
        objectArray[19] = "y\t)`J\u0011e\u0013+<P\u0005u\u0010`-W\u0016sU-!U\tw\u0015*`]\u001cu\u001e>:Q\u000bx\b`\rW\t{\u001a *}\u001cu\u001e>:Q\u000bx";
        objectArray[20] = "\u0018M3E\u0006Y\u0004W1\u0019\u001cM\u0014Tz\b\u0018E\u0012Q E\u0015\\\u001e\u00112\u000e\u0015X\u0002M1E\u0017C\u001aR5\u0005\u0010\u0002\u0016M3E$@\u0016F1\u0019&I\u0011Z&\u000e\u001aO\u0012";
        objectArray[21] = "Q\u001d#2YqM\u0007!nCe]\u0004j\u007fDv[A1hBhMA\rS~pW\u00037";
        objectArray[22] = "S'&\u0016HtVh\u0019\u0019\u0016hM\u0015$\u0005\u0003|T";
        objectArray[23] = "*D=\u0002n@/\u000b\r\n,L\tK;\u00164z4W.\u0002-";
        objectArray[24] = "o\"QvUth8\u0005FDqc8\u0005F\u00020z<P _3`{h\u007f_bhxW=_zhD";
        objectArray[25] = "\u0011='\t\u007f;Oq+I\u00042H#/K\u007fW\u0010+qM:=\u001b\u007f5M\u0004";
        objectArray[26] = "Y\u0004Gl \u0002\u0002@HbA\u0003\u0003\u0001T\t\u007f\u0000\u001c\u001b\u0002e0\u000f\u001f\u001397'\u001e\u0000DUx(\u001d\b\u007f\u00063\u007f\u0000Y\u0018H5\u007fXdA_q%]\b\u000ePr-f";
        objectArray[27] = "{U&9A-%\u0019*y:.,[\th_,A\u001etyBy'Cwc\u0005A";
        objectArray[28] = "Hl\u0001>'>OvU\u000e\"%BqU\u000ep%L`\u000412%T`8";
        objectArray[29] = "\u0000qa9\u001d\u0011Ws}c~W\t\u0016m|\u001fM\u0001M\u007foAI\u00103wvEUnvu9\u0002\u0015\u0004}!}\u0002+Wvi~FM\nus9~";
        objectArray[30] = "<u\f`'<gi\u0010|L\u001ePC2P\u0007\u0000IC)\\Lg}\u007f\u0006z'<ac\u001a";
        objectArray[31] = "SP+p\b-TJ\u007f@\b6CMr@_6W\\.\u007f\u001d6O\\\u0012";
        objectArray[32] = "\u0007Sz[aYH\\ySZI^{c[75\u0003Gk\u0007!Y]\u000bgGZ";
        objectArray[33] = "2]|XS#2T(\u0016.2nCtOJ(qT\u0015\u0017R3rY+T\u0017/e9";
        objectArray[34] = "C\u0007XF\u0015~OMDNw\u008f*\u001dGYO0K\u0007WJ\u0016O";
        objectArray[35] = "dF~U\u0002VdJ|]oR\u000f@g@\u0011[>\u0017>H\u0001;dMxG\u000f\n3\u0014pWo";
        objectArray[36] = "#2L3^*}~@s%*t$HwHF\"$\u001aw\u001b,)p^w%";
        objectArray[37] = "a=gly\u0010?qk,\u0002\u001363V=x\u0011=3@5f\u0011[u|=:\u00077+01z|";
        objectArray[38] = ",NJQ\u001a:3\u0010\r\u0016a/'\u0012O\u0006a}'\u001c^W^?'\u0004^k";
        objectArray[39] = "Q4>q!FS20 LB\u0006%\u0011/(@kc-'tV\u0007=a+4-";
        objectArray[40] = "~F]vAn)V\u0005d3;8^\u0003q3oy\\\u001c3U2zF[\u000b\u000eo%_\u001a;^k!\u0018d2W?(\u0018[pW'($";
        objectArray[41] = "gkjNudemd\u001f\u0018d'kb\ruS0cs?yk0\u00061\u0003q7&joO}w]";
        objectArray[42] = "N\u001b\u000eZ`#\u0019\u000bVH\u0012v\b\u0003P]\u0012\"I\u0001O\u001ft\u007fJ\u001b\b'+\u007f\u001b\u0013\u000b\u0018i\u007f\u0003\u00137";
        objectArray[43] = ")!f\u001f\u0006Pwmj_}@t\u000bf[\u001d<-5wCFPb:tK}";
        objectArray[44] = ";\u00046 LY9\u00028q!Vf\u00068r[2>\u0011l'JJpV;n";
        objectArray[45] = "QaP\u001d?5\u000f-\\]D4\u001brBY?YPw\u0006Yz3[#BYD";
        objectArray[46] = "\n^AB\\\u0013\bXO\u001313wun<~/|rz0z$wiq}\u000f\u001eHW\u001b\u0011@\u0011K_";
        objectArray[47] = "8H\u00173:78AC}G1dW\u00137&4mM\f GluV\u000f-y/0J\u0018M|96P@'wmrP~";
        objectArray[48] = "\u001f}}fJp\u001fq\u007fn'b\u000eq~g',\u0010y|wM,\u0019-2\n\u001ey\u001dz>5\\y\u0005z\u0002";
        objectArray[49] = "i<+5Kj2 7) [\u0014\u0015\u0014\rkL\u000e\u0000\u0000\u0005{]\u0018\u000b\u001fD\u0010p\"<;/Kl> ";
        objectArray[50] = "a@\u0005_S\u0019.O\u0006Wh\u000f2]\u001a_\u0016\u0018_\u001fFC\u0010M9BEYWua@\u0005_S\u0019.O\u0006Wh";
        objectArray[51] = "f*?|V\u0002f&=t;\u0188\r|$/GQgwpkG";
        objectArray[52] = "3/YJ:\rdvQZZU4%{I\"D\"$[O7PX\"FM$\\iu\u001fE4<a-I^f\u0003#-Q^Z";
        objectArray[53] = "<cI\t;GhmVIB[Pk\u0016H:O66\u0015R}wiiUHz\u00114jO\u000fB";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "6Xr-Y\\!Gil&\t[\u00000,^\u001d=]36\u0019%b\u0002s,\u001eC?\u0001ik&";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextConfiguration.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                TextConfiguration.i[n] = clazz = Class.forName(j[n]);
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
        Field field = TextConfiguration.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextConfiguration.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = TextConfiguration.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = TextConfiguration.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextConfiguration.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextConfiguration.c(clazz3, string2, clazz2)) != null) {
                    TextConfiguration.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextConfiguration.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextConfiguration.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextConfiguration.f(998042679999779L, 0L);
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
        Method method = TextConfiguration.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextConfiguration.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = TextConfiguration.e(l, l2);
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
                clazz3 = TextConfiguration.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextConfiguration.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextConfiguration.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextConfiguration.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextConfiguration.f(998042679999779L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextConfiguration.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextConfiguration.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextConfiguration.f(998042679999779L, 0L);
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
            if (c == '\u00f9' || c == 's' || c == '\u00c9' || c == 'w') {
                field = TextConfiguration.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == 's' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextConfiguration.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextConfiguration.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/config/TextConfiguration" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextConfiguration.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextConfiguration.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1887;
import net.minecraft.class_5321;
import net.minecraft.class_7225;
import org.rusherhack.client.GlobalsImpl14;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl2
implements IArg<EnchantReference> {
    private static final long a = RusherhackImpl47.a(3289438907781133752L, 4384279433700665586L, MethodHandles.lookup().lookupClass()).a(116471795025170L);
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    /*
     * Exception decompiling
     */
    public EnchantReference field352(CommandProcessingSink var1_1, String var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [16[CATCHBLOCK]], but top level block is 9[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData commandData$ArgumentData, String string) {
        block4: {
            class_7225.class_7226<class_1887> class_72262;
            block3: {
                long l = a ^ 0x71B7D64504C7L;
                ArgImpl2 c_2BED50 = arrayList;
                ArrayList<String> arrayList = object;
                object = c_2BED50;
                arrayList = new ArrayList<String>();
                boolean bl = ArgImpl4.string18();
                try {
                    class_72262 = GlobalsImpl14.invoke139();
                    if (bl) break block3;
                    if (class_72262 != null) {
                    }
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ArgImpl2.a(numberFormatException);
                }
                class_72262 = GlobalsImpl14.invoke139();
            }
            Stream<String> stream = class_72262.method_46754().filter(object2 -> {
                long l = a ^ 0x202539C52A83L;
                String string = string;
                string = object2;
                object2 = string;
                return ((class_5321)((Object)string)).method_29177().toString().toLowerCase().contains(((String)object2).toLowerCase());
            }).map(class_53212 -> {
                long l = a ^ 0x2433C7C08736L;
                return class_53212.method_29177().toString();
            });
            ArrayList<String> arrayList = arrayList;
            Objects.requireNonNull(arrayList);
            stream.forEach(arrayList::add);
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[52];
        i = new String[52];
        ArgImpl2.b();
        e = new HashMap(13);
        long l = a ^ 0x55B2B0747A92L;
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
        String string = "\u00efR\u008ap\u00f3b\u0083}\u00db-R\u00b4\u00ca\u00ebH\u00a2\u00ae\u0010FS*\u00f7\u009f\u00ac\u008a\u00e6\u00d0\u00afINJQ\u00cc\u00c2\u00c5\u00db\u00e1\u00ed`e\u0098>^h]\u00d5n\u00cf\u00c7 &8\u008d'`\u00bc\u0018\u0084=H\u00b2\u0099'\u00d2NC\u0090\u0013\u00d0P\u00adI\u009c\u00d1\u0084/4\u0002Ct\u001a(\u00c1(j\u00ff;\u0012I\u009a\u00f7.B\u0096j\u0084\u00e5\u00cf\u00e4\u00de\u00e3on\u00e0B\u0011>\u00a6\u00e3\u0086\u0010c\u00d2QIw\u00eb|%\u00929E";
        int n2 = "\u00efR\u008ap\u00f3b\u0083}\u00db-R\u00b4\u00ca\u00ebH\u00a2\u00ae\u0010FS*\u00f7\u009f\u00ac\u008a\u00e6\u00d0\u00afINJQ\u00cc\u00c2\u00c5\u00db\u00e1\u00ed`e\u0098>^h]\u00d5n\u00cf\u00c7 &8\u008d'`\u00bc\u0018\u0084=H\u00b2\u0099'\u00d2NC\u0090\u0013\u00d0P\u00adI\u009c\u00d1\u0084/4\u0002Ct\u001a(\u00c1(j\u00ff;\u0012I\u009a\u00f7.B\u0096j\u0084\u00e5\u00cf\u00e4\u00de\u00e3on\u00e0B\u0011>\u00a6\u00e3\u0086\u0010c\u00d2QIw\u00eb|%\u00929E".length();
        int n3 = 56;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ArgImpl2.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                c = stringArray;
                d = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x39A8;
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
                throw new RuntimeException("org/rusherhack/client/impl/ArgImpl2", exception);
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
            ArgImpl2.d[n2] = ArgImpl2.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ArgImpl2.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 57;
            case 2 -> 12;
            case 3 -> 8;
            case 4 -> 58;
            case 5 -> 10;
            case 6 -> 51;
            case 7 -> 47;
            case 8 -> 59;
            case 9 -> 5;
            case 10 -> 52;
            case 11 -> 27;
            case 12 -> 33;
            case 13 -> 4;
            case 14 -> 62;
            case 15 -> 30;
            case 16 -> 26;
            case 17 -> 60;
            case 18 -> 22;
            case 19 -> 32;
            case 20 -> 17;
            case 21 -> 15;
            case 22 -> 41;
            case 23 -> 56;
            case 24 -> 14;
            case 25 -> 46;
            case 26 -> 63;
            case 27 -> 45;
            case 28 -> 31;
            case 29 -> 36;
            case 30 -> 20;
            case 31 -> 13;
            case 32 -> 42;
            case 33 -> 44;
            case 34 -> 3;
            case 35 -> 19;
            case 36 -> 16;
            case 37 -> 25;
            case 38 -> 43;
            case 39 -> 2;
            case 40 -> 34;
            case 41 -> 6;
            case 42 -> 39;
            case 43 -> 24;
            case 44 -> 61;
            case 45 -> 38;
            case 46 -> 49;
            case 47 -> 23;
            case 48 -> 0;
            case 49 -> 53;
            case 50 -> 37;
            case 51 -> 1;
            case 52 -> 48;
            case 53 -> 50;
            case 54 -> 18;
            case 55 -> 55;
            case 56 -> 28;
            case 57 -> 21;
            case 58 -> 11;
            case 59 -> 35;
            case 60 -> 54;
            case 61 -> 29;
            case 62 -> 9;
            default -> 7;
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
        ArgImpl2.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "\u000e9V3X]\u00101L|9J\u000e=C&\u0005";
        objectArray[1] = "^-\u0016B;BU\"\u0007\rZL^)\u0003W";
        objectArray[2] = "\u0012gZ\u0017?\u0015\u000e}XK%\u0001\u001e~\u0013Z!\t\u0018{I\u0017$\r\ry\u0013\u0246";
        objectArray[3] = "<I7Gke7F&\b\u0017|8\\(K L.K$V1`9F";
        objectArray[4] = "Ru}1\u001f+No\u007fm\u0005?^l4|\u00017Xin1\u011b";
        objectArray[5] = "<Juu\u0007{<Jb)\u000bt&\u0001b7\u000ba!p6iX'vLm:\u0019a\r\u00183i\\";
        objectArray[6] = "\u0019K`/Xt\u0007Cz`\u0005u\u0001Ow#XR\u0007Xs/\u001b";
        objectArray[7] = "60r\u0012&\b(8h]n\b22p\u001ag\u0013r\u0012k\u001d{\b14v";
        objectArray[8] = Void.TYPE;
        ArgImpl2.i[8] = "java/lang/Void";
        objectArray[9] = "pSfs\u0016rn[|<^rtQd{Wi4bbw\\nySdw";
        objectArray[10] = "64Xl5\n*.Z0/\u001e:-\u0011!+\u0016<(Kl.\u0012)*\u0011\u04e6";
        objectArray[11] = Boolean.TYPE;
        ArgImpl2.i[11] = "java/lang/Boolean";
        objectArray[12] = "VrQ\u0006ebHzKI-bRpS\u000e$y\u0012UR\t(cU|I";
        objectArray[13] = ";dnq5f'~l-/r7}'<(a18j0*~5xmq7a;ul,4z:q'\u001c(~9wg;\u0017a;ul,4z:qZ6)x";
        objectArray[14] = "m\b1$Z\u0001f\u0007 k'\u0019u\u0000)\"";
        objectArray[15] = "\u0003[q~\u000e#\u001fAs\"\u00147\u000fB83\u0010?\tGb~\u001d&\u0005\u0007p5\u001d\"\u0019[s~\u001f9\u0001Dw>\u0018x\r[q~98\u000fAw>\b\u0004\tOs\"\u00198\u000fL";
        objectArray[16] = "7&~\ft}7&iPxr-miNxg*\u001c8\u001b/$";
        objectArray[17] = "^w)-\r2Ux8b`6Ud\f)R+Qx<)";
        objectArray[18] = "\"%@\u0001\u0019\u0018\"%W]\u0015\u00178nWC\u0015\u0002?\u001f\u0001\u001cF@";
        objectArray[19] = "\u00162\n\u0000L#\n(\b\\V7\u001a+CMQ$\u001cn\u0018ZW:\nn=OW$";
        objectArray[20] = "\u001c\u0015\u0004\u0016\t\u0017\u0000\u000f\u0006J\u0013\u0003\u0010\fM[\u0014\u0010\u0016I\u0010]\u000f\u0016\u001a\t\u0004\u0016(\u0007\u0007\u0013\nV\u001c";
        objectArray[21] = "/HV\u0015\u00174Zh]\u001a\u0006{'pN\u001d\u000f2O";
        objectArray[22] = "|\"%bfX`8'>|Lp;l/xDv>6bu]z~7%:Zz>&#c\u0003p?,8qUg~\u0001#zYv(6\rwYz?,";
        objectArray[23] = "\u0000\u0000Zk]\f\u0000\u0000M7Q\u0003\u001aKM)Q\u0016\u001d:\u0019|\u0002Q";
        objectArray[24] = "Z~\u0018~YkDv\u000218nDv\u0001q\u0016r";
        objectArray[25] = "\u0003Ke4*E\bDt{MG\u001dOt0v";
        objectArray[26] = Integer.TYPE;
        ArgImpl2.i[26] = "java/lang/Integer";
        objectArray[27] = "\u0011W.OIZL\u00071\u001e,K}P*^]\u001f\u0007S!_Ig\u0014S8WT\u001d\u0017X9C,";
        objectArray[28] = "A4\u0004 cWB?\u00054\u001bVP:\u001d-\u001bDB&\r)aGI'\u0019QvOZ;\u0000>tQMa|";
        objectArray[29] = "\u0004i?F\u001d?[mf#\u001a8\u0019v?Y\r\u0013\u0007m\u0018^\u00041`24E\u00045\u00000d@\u0001UYa8G\u00005[1=B`";
        objectArray[30] = "&\u0003'\nwFzA4\u0018\u0012H\u001c\u0000>\u000e}Eg^9\u0019c!&B:\u001dvZxE-\u0003\u0012";
        objectArray[31] = "$D\u0010Y\u0010@|N\u0005XuL\u007fR9@\u001eB\u0018\u0015ICN^iP\tJ\u000b\"&\u0017\u001e\u0010I\u001e~O\u0012Gu";
        objectArray[32] = ">J\r\"8Kk@\tiGK3z\u0015(&Q;!\u00008?F,[\u00033>RT";
        objectArray[33] = "PW\u0011!PbSUH\")\u01f7=[M8K-Q\u0012\u0013eU\u0013\u0003T\u001cg\u0015/[\f\u00100)";
        objectArray[34] = "!\u0006w\u000b\u0006{3\u0003t\u0005`2(\u001ef\t!,=dt\u000e\u0018;9\u001ew\u0005\u0019/A\u0005wX\u000f(xY#]\u0000J";
        objectArray[35] = "H36M~\u000b\u00109#L\u001b\u0007\u0015;.PaiJ;=]w\r\rf2M\u001bU\u0018;\"Xy\r\u0012.#=";
        objectArray[36] = "Y$\u0003\b.V\u0000}\u000f]\u001f\u0110fv\t\u0002}\n\n?W_c4";
        objectArray[37] = "B\u0012\u0015I\fVOUOY`MCR\u001eC\f\u007f\u0014\u001fG\u001b_(DE\u001aT\u001fT\u0011O\u001e\u001f`";
        objectArray[38] = "+?\n%g{(=S&\u001e\u050bF3V<|4*z\bab\n";
        objectArray[39] = "C*4T:\u001aNmnDV\u0001Bj?^:3\u0015'f\u0006gdC*4T:\u001aNmnDV\u000eDr/F*[Nvd9:XD{3G7\u001f\u001ek_";
        objectArray[40] = "Md\u00058*\u0004\u001cx\u0005yDT#t\u000105\u0000Yw\n1!xJw\u00139<\u0002I|\u0012-D";
        objectArray[41] = "\u001b\u001aE~.KN\u0010A5QR\u001c\rAi=`HK\u00114`7\u0018\u001bY\u007f)M\u001b\u0010XkQ]\u001a\u0015Qq-\b\u0010\u0011\u001a\u000e";
        objectArray[42] = "7&\u0011N%Qey\u0018FZ\u051a\f,\u0006E:\u0006rf\u001eU+o";
        objectArray[43] = "\u007f\nFpj\u0014|\u0001Gd\u0012\u0012q$Y~\u007f\u0014]\tEl\u0012\u0007|\u0018Oyh\u0004w\u0019[\u0001";
        objectArray[44] = "\u007f\n\u0015\u0006l##H\u0006\u0014\t\u03dbE\u0002\u0019\u0014t.4H\u0013\u00038D,Y\f\u000fq>/R\r\u001b\t.\u007fBLFw//\nE~";
        objectArray[45] = "o\u0013*Ma\"}\u00166\n\nwa\u00145\u001f]%9CoN\nu<\u0012<\u001ftx{H,";
        objectArray[46] = "^\u0011>]\u0010N\fN7Uo\u01c5eLpF\u0002\u001c\u001bA7\u001c\u0012p\nY-\u0015\u0006O\u001d_2@o";
        objectArray[47] = "*eL\b\u000e}s<@]?\u00f2\u00157F\u0002]!y~\u0018_C\u001f";
        objectArray[48] = "\u0002(Iq\u0005\u0002\u0015.V$l\\\u0016\u001cM1\u0010Lma\u0013/\u000e\u0003\u0001(Mr\u0010=";
        objectArray[49] = "M\u000f}g>xN\u0004|sFiC\u0003y\u007f'd_eoi|i\\\u000egz82$U>p$<H\u001c`-:\u0002";
        objectArray[50] = "T@>\u0018\u0013K\u001eX.\tzP\u0002Y%\u001f\u0016bS\u001bzEF5SI!\b\u001fW\u000bC4\tz";
        Object[] objectArray2 = objectArray;
        objectArray[51] = "\u0000\u00065\u0006\u001d\rX\f \u0007x\nU\u0012QF\n\u0013\u0000\u0012=\u0014\u0013V\\jm\u001a\u001c\u001fY\b5\u0010\t\u001e<";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl2.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl2.h[n] = clazz = Class.forName(i[n]);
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
        Field field = ArgImpl2.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl2.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl2.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl2.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl2.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl2.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl2.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl2.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl2.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl2.f(134441310475458L, 0L);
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
        Method method = ArgImpl2.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl2.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl2.e(l, l2);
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
                clazz3 = ArgImpl2.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl2.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl2.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl2.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl2.f(134441310475458L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl2.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl2.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl2.f(134441310475458L, 0L);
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
            if (c == '\u00ea' || c == '\u00d5' || c == '\u00c0' || c == '\u00c4') {
                field = ArgImpl2.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl2.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ed' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ArgImpl2.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ArgImpl2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}


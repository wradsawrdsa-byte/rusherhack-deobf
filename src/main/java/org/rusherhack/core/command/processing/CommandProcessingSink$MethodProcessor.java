/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.processing;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.exceptions.BadSyntaxException;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.UnknownArgumentTypeException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.command.processing.CommandProcessingSink$ProcessedCommand;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessingSink$MethodProcessor {
    private final CommandData$MethodData string133;
    public final /* synthetic */ CommandProcessingSink this$0;
    private final int method36;
    private final CommandData string40;
    private final LinkedHashMap<CommandData$ArgumentData, Object> string91;
    private CommandException invoke4;
    private static final long a = RusherhackImpl47.a(8195360836136637313L, -6152189005124828910L, MethodHandles.lookup().lookupClass()).a(217433460651194L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    public void process(String ... var1_2) {

    }
    public CommandProcessingSink$MethodProcessor(CommandProcessingSink commandProcessingSink, CommandData object, CommandData$MethodData commandData$MethodData) {
        block4: {
            long l = a ^ 0x137B52DFFFB2L;
            Setting[] settingArray = CommandProcessingSink.field628();
            CommandProcessingSink$MethodProcessor commandProcessingSink$MethodProcessor = object2;
            Object object2 = object;
            object = commandProcessingSink$MethodProcessor;
            Object object3 = object;
            ((CommandProcessingSink$MethodProcessor)object).this$0 = commandProcessingSink;
            object();
            Object object4 = object;
            ((CommandProcessingSink$MethodProcessor)object).string91 = new LinkedHashMap();
            ((CommandProcessingSink$MethodProcessor)object).invoke4 = null;
            ((CommandProcessingSink$MethodProcessor)object3).string40 = object2;
            ((CommandProcessingSink$MethodProcessor)object3).string133 = commandData$MethodData;
            int n = 5 >> 3;
            Object object5 = object2 = object2;
            while (true) {
                try {
                    if (((CommandData)object5).getParent() == null) break;
                    if (settingArray == null) {
                    }
                    break block4;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw CommandProcessingSink$MethodProcessor.a(indexOutOfBoundsException);
                }
                object5 = ((CommandData)object2).getParent();
                ++n;
            }
            ((CommandProcessingSink$MethodProcessor)object).method36 = n;
        }
    }

    public LinkedHashMap<CommandData$ArgumentData, Object> getParsedArguments() {
        long l = a ^ 0x2C794178BFE3L;
        return this.string91;
    }

    public CommandProcessingSink$ProcessedCommand processed() {
        long l = a ^ 0x274DD631254EL;
        CommandProcessingSink$MethodProcessor commandProcessingSink$MethodProcessor = this;
        return new CommandProcessingSink$ProcessedCommand(commandProcessingSink$MethodProcessor.string40, commandProcessingSink$MethodProcessor.string133, this.string91);
    }

    public int getBaseDepth() {
        long l = a ^ 0x2333A4F50E7L;
        return this.method36;
    }

    public CommandException getError() {
        long l = a ^ 0x40DB8006FAE3L;
        return this.invoke4;
    }

    public CommandData$MethodData getMethodData() {
        long l = a ^ 0x135783D0F31EL;
        return this.string133;
    }

    public CommandData getCommandData() {
        long l = a ^ 0x2A76F8AC5EEEL;
        return this.string40;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[59];
        f = new String[59];
        CommandProcessingSink$MethodProcessor.a();
        d = new HashMap(13);
        long l = a ^ 0x4B9F827C1F68L;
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
        String string = "\u00fbR\u00e5[1.C\u00f5:\u009eZ\u00a8=\u00ac\u001e{\u00a5\u00fe0\u00a8n\u009a\u00ceu\u00a19\u0090\u007f\u00eb\u0012\u00eb\u009c\u00c4\u00a5\u0014\u0005p\n\u00d0\u00abj\u00ac\u00de\u0089\u00f2\u008d\u00a2{\u00992N\u0014r\u00a1u\u008bHA\u0007k|\u00fe\u0084\u00d1\u009b\u008a\u00b0\u00f4\u00a5\u0085\u000e\u007f\u0095xc\u009d\u00e6QJ\u0017y\u00de\u00f6r\fT}\u00b3\u0010xa5\u00b4\u00d1W\u00ea{\u00cbBa\t\u00f2\"\u0094\u00edK\u00a2\u00ce\u001b\u0012\u00d3\u00cej \u00dcI\u00a8\u00e8uA\u00ef-E\u0018R\b\u00eaX\u00178i\u00d3\u00ed\u00c7#\u00af\u0014\u0010XD.\u0010l8\u0000\u00bb}\u00d18P\u0018\u008bE(\u00f8\u00e2\u00dd\u00a3\u001d\u0087\u00c9\u00d8\u00f8\u00cf\u00c6\u00bb\u00cf\u0084\u0006W\u00c5\u0094%\u00fb\u008f>\u00fd%\u00f1\u00b3\u007f\u00da\u00fe_t\u0006";
        int n2 = "\u00fbR\u00e5[1.C\u00f5:\u009eZ\u00a8=\u00ac\u001e{\u00a5\u00fe0\u00a8n\u009a\u00ceu\u00a19\u0090\u007f\u00eb\u0012\u00eb\u009c\u00c4\u00a5\u0014\u0005p\n\u00d0\u00abj\u00ac\u00de\u0089\u00f2\u008d\u00a2{\u00992N\u0014r\u00a1u\u008bHA\u0007k|\u00fe\u0084\u00d1\u009b\u008a\u00b0\u00f4\u00a5\u0085\u000e\u007f\u0095xc\u009d\u00e6QJ\u0017y\u00de\u00f6r\fT}\u00b3\u0010xa5\u00b4\u00d1W\u00ea{\u00cbBa\t\u00f2\"\u0094\u00edK\u00a2\u00ce\u001b\u0012\u00d3\u00cej \u00dcI\u00a8\u00e8uA\u00ef-E\u0018R\b\u00eaX\u00178i\u00d3\u00ed\u00c7#\u00af\u0014\u0010XD.\u0010l8\u0000\u00bb}\u00d18P\u0018\u008bE(\u00f8\u00e2\u00dd\u00a3\u001d\u0087\u00c9\u00d8\u00f8\u00cf\u00c6\u00bb\u00cf\u0084\u0006W\u00c5\u0094%\u00fb\u008f>\u00fd%\u00f1\u00b3\u007f\u00da\u00fe_t\u0006".length();
        int n3 = 56;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CommandProcessingSink$MethodProcessor.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2588;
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
                throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor", exception);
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
            CommandProcessingSink$MethodProcessor.c[n2] = CommandProcessingSink$MethodProcessor.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandProcessingSink$MethodProcessor.a(n, l);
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
            throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 4;
            case 1 -> 27;
            case 2 -> 39;
            case 3 -> 34;
            case 4 -> 61;
            case 5 -> 37;
            case 6 -> 30;
            case 7 -> 42;
            case 8 -> 44;
            case 9 -> 26;
            case 10 -> 62;
            case 11 -> 5;
            case 12 -> 28;
            case 13 -> 31;
            case 14 -> 56;
            case 15 -> 6;
            case 16 -> 46;
            case 17 -> 23;
            case 18 -> 48;
            case 19 -> 38;
            case 20 -> 10;
            case 21 -> 22;
            case 22 -> 43;
            case 23 -> 32;
            case 24 -> 59;
            case 25 -> 15;
            case 26 -> 47;
            case 27 -> 36;
            case 28 -> 9;
            case 29 -> 57;
            case 30 -> 51;
            case 31 -> 14;
            case 32 -> 60;
            case 33 -> 8;
            case 34 -> 45;
            case 35 -> 0;
            case 36 -> 3;
            case 37 -> 35;
            case 38 -> 54;
            case 39 -> 24;
            case 40 -> 19;
            case 41 -> 52;
            case 42 -> 63;
            case 43 -> 1;
            case 44 -> 50;
            case 45 -> 21;
            case 46 -> 33;
            case 47 -> 55;
            case 48 -> 13;
            case 49 -> 18;
            case 50 -> 7;
            case 51 -> 49;
            case 52 -> 16;
            case 53 -> 58;
            case 54 -> 25;
            case 55 -> 40;
            case 56 -> 53;
            case 57 -> 20;
            case 58 -> 41;
            case 59 -> 29;
            case 60 -> 2;
            case 61 -> 11;
            case 62 -> 17;
            default -> 12;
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
        CommandProcessingSink$MethodProcessor.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = ":C\u0011\u007fS`&Y\u0013#It6ZX2Ng0\u001f\u0015>Lx4_\u0012\u007fQg:R\u0013\"R|;VX\u0012Nx8P\u00185qg:R\u0013\"R|;V%8O~q|\u0013%Iz1a\u0004>Bp&B\u0019#";
        objectArray[1] = "\u0000C\fp\u001f`\u001cY\u000e,\u0005t\fZE=\u0002g\n\u001f\b1\u0000x\u000e_\u000fp.z\u0002\\\n0\tQ\u000eE\n";
        objectArray[2] = "r/\u0019El^n5\u001b\u0019vJ~6P\bqYxs\u001d\u0004sF|3\u001aE]Dp0\u001f\u0005zo|)\u001fOSNi5\u0011\u000fZJi<";
        objectArray[3] = "O^\u0006G\u001d>SD\u0004\u001b\u0007*CGO\n\u00009E\u0002\u0002\u0006\u0002&AB\u0005G\n3CI\u0011\u001d\u0006$N_O*\u0000&MM\u000f\r*3CI\u0011\u001d\u0006$N";
        objectArray[4] = Integer.TYPE;
        CommandProcessingSink$MethodProcessor.f[4] = "java/lang/Integer";
        objectArray[5] = ",~0(V\u00100d2tL\u0004 gyeK\u0017&\"4iI\b\"b3(T\u0017,o2uW\f-kyEK\b.m9bt\u0017,o2uW\f-k\u0004oJ\u000e";
        objectArray[6] = "K8\u001e}\u001b\"b\u0001\u0002g\u0019~x\u0015\u0012dRo\u007f\u0006\u0014!\u000fid\u0000\u0018a\u001b\"C\u0011\u0005{\u0015bwO";
        objectArray[7] = "7kZ/p1<dK`\u001b%>o\\:723";
        objectArray[8] = "\u001drh\u0010oD\u0003zr_\rX\u0019x{\u0015\tP\u0004{S\u00101";
        objectArray[9] = "\u0019\u001eH\u001d\\n\u0005\u0004JAFz\u0015\u0007\u0001PAi\u0013BZGGw\u0005B\u007fRGi";
        objectArray[10] = "h(a\u001cr\"c'pS\u000f:p y\u001a";
        objectArray[11] = "[\u0015=x mP\u001a,7GoE\u0011,||";
        objectArray[12] = "&\n%h,5:\u0010'46!*\u0013l%2),\u00166h7-9\u0014l\u03ce";
        objectArray[13] = "i|1;-Zuf3g7Neexv0]c 5z2Bg`2;\u001c@kc7{;kgz71\u001e]a{;p1[Bo\"t";
        objectArray[14] = Boolean.TYPE;
        CommandProcessingSink$MethodProcessor.f[14] = "java/lang/Boolean";
        objectArray[15] = "\u0015J\u0017eB\u0016\u000bB\r*-\u0011\rJ\u0018w";
        objectArray[16] = "?Fo'BfJfd(S)+ho#Ws_";
        objectArray[17] = ")^R\"x\u001d\\~Y-iR=pR&m\bI";
        objectArray[18] = "dZxr$+oUi=I/oI]v{2kUmv";
        objectArray[19] = "\u001eP\u001c\r9xkp\u0017\u0002(7\u0006t\u0017\u001e\u001c|4i\u0013\u0002,|~";
        objectArray[20] = "1R6\r\u0002\u001e/Z,Be\u001f>A!\u0018C\u0019";
        objectArray[21] = "4/3^'*? \"\u0011F$4+&K";
        objectArray[22] = "h>]}.2t$_!4&d'\u0014035bbY<1*f\"^}=5`9W623)<[!/\"ubs\u0012. ";
        objectArray[23] = Void.TYPE;
        CommandProcessingSink$MethodProcessor.f[23] = "java/lang/Void";
        objectArray[24] = "\u000f\u001c6b\u0003R\u0011\u0014,-aN\u0016\t";
        objectArray[25] = "}\u0002XMd]v\rI\u0002\t]v\u0010]";
        objectArray[26] = "\u001f{e\u001f,\u0018\u0003agC6\f\u0013b,R1\u001f\u0015'a^3\u0000\u0011gf\u001f.\u001f\u001fjgB-\u0004\u001en,r1\u0000\u001dhlU\u000e\u001f\u001fjgB-\u0002\u0002";
        objectArray[27] = "d\"cp\u001fi\u0011\u0002h\u007f\u000e&p\fct\n|\u0004";
        objectArray[28] = "\u0007$A9\u00011\u0019,[v`4\u0019,X6N(";
        objectArray[29] = "\u001bq3pN\u0007\u001av(r%W%0,qH\u0000To$:Z{\u001a`8g^\nEhsu%";
        objectArray[30] = "abS{.@|k\u0002E\u01e4 9o\u0014\";L;4Tu";
        objectArray[31] = "\u0012x\u0010^\u0017,\u000fqA`\u04a1LJ8R\u001d\u0004%\u001d6S\u000f";
        objectArray[32] = "/|A\n6Buw\u0005\u0007\u000bYv#\u0006\u0007LI\u001f}\n\bq\u001f\u007fxK\u00147'/|A\n6Buw\u0005\u0007\u000b";
        objectArray[33] = "\u007f\u0002\u00153@K4\u0012Z< ZOCK(MY>\u001cCc_\"p\u0013_>[S/\u001b\u0014, ";
        objectArray[34] = "Y\u0016C,:0V\u001c\flZ&\u0010\u0003\u0012r<(\f\u007fBkg\"\t\u0003\fed$h";
        objectArray[35] = "t`\"\u0003`[q#uQXNzc=t6\u007ft}#^XDlatLe\u0019a%53bT\u007fatSg\u0015c'L\t)Gg#,\fh[!\u001b-B\"\u001db&pOf\\\u001d";
        objectArray[36] = "\u0006\fF_VMY\u0004\rM-^^\u0002[2A\u0005^\u001b\u0002\f\u0016\u0001R\u0018=^V@\u0000RR@O\f@c\u0002]VQB\u0012]U\u001dC9";
        objectArray[37] = "`DXtQxgE\u0000t(raE\u001c\tEh5\n\u0006wD+5\u0005`";
        objectArray[38] = ")T2i\u001fOk\u0015={q\riW]n\rL+M#oNL$+0\u007fHJrU1<HE\u0014F!:N\u0013jGb:Au";
        objectArray[39] = "\u001b<\tO>0\u00065Xq\u03abPGr^\u001b=j\u00053Q\t";
        objectArray[40] = "\u001d\u0019\u0007343JY\r7\fz\u001a\u001dGf\f>H\u0015^;1~\b\u001f_\u000b3m\b\nGzleC\u0018<fp;L\u0001Bg3;Cg";
        objectArray[41] = "HE)N08J\u001a!PZ~\u001f\u0002\u000eT<y\u001f\u000e93f>\u0000\u001cu\u000e&~\n\u001dE\\>>\u0017\u0004,^;g\u001b~";
        objectArray[42] = "G'\u001aRH-Z.KlY-Gm\u000eT%q\u001dd@\\\u00181]nA";
        objectArray[43] = "D3\t\u0011Z&[=\u0001\u0016j6X`\u0002\u0002\u00160^\r\u0014\u001aR*]a\u0013\u001b\n*$";
        objectArray[44] = "}}\u001aZG?bw\u001d^9+po?K\\)\u001d,\u0016YT?ls\u001e\u0012FD";
        objectArray[45] = "Ds`5b@\u00133j1Z\u001aCu'p \u001cp`>d;\u0017Kk4\rk\u000f\u0017n:q%\u0001\u0014h[";
        objectArray[46] = "EXlI=\u0002BY4ID\u000e@R\u0012Y4\u0012)\u0018*\t'\u000fUV$\n!n";
        objectArray[47] = "y\u0018O\u007f!:.\u0016Nm_::\u0006Hg25<\u00125ba\":YD}o*=i";
        objectArray[48] = "tP\b0[\u007fiYY\u000e_\u001f)\u0011QiO!v\u001b@t6#e\u0000Ww\b|o\u0011J\u000e";
        objectArray[49] = "@}t7;UFt{jD\u0004LfP +\u0016Dw\u007f&\u001c\u0002[at D\u000bOya$?\u0014E~eZ*\u0015\u001a\"!k}U\u0010&\u0019";
        objectArray[50] = "o\u0013V$QTr\u001a\u0007\u001a\u029e44S\f`\u0004T1\u0012\u0010&";
        objectArray[51] = "ai P6-c2`\u0007N.5)\u0007^4,>)_\u000er>?-3\f)~hU";
        objectArray[52] = "Ma#5Ex\r!)4u.\u0016?4>\u0013)) 6<\u0018>\n=+W\u0014\"\u001c7.i\u0012+\u0013j";
        objectArray[53] = "^7\u001f7piQ=Pw\u0010d\u001e&B\u000epv\f&Quo|\u000b\"/";
        objectArray[54] = "D$-\u0011kN\u0006e\"\u0003\u0005\u001f\u001d6+\u0001\u0005\u001b\u001d`'\u0001l\u0019\u00189+{";
        objectArray[55] = "\u001e\u0011\u007f\u0006p\u0019\u0003\u0018.8\u00c0yE\u001b+EwDGD#[";
        objectArray[56] = "NN\u001d3\u0005>\u000e\u000e\u001725\u0578rIP0Jn\u0013\u0018Wm\t\u0003";
        objectArray[57] = "V6V0/B\t>\u001d\"T]\u000e#H4(3V6V0/B\t>\u001d\"TR\u0018#\u0015\"i\u000f\u0015gT]k\\\u00124V,4TY&-";
        Object[] objectArray2 = objectArray;
        objectArray[58] = "2\u0000t,\u0005P.\u0002rfjV>(r:\u000eX:\nb^\u0007MiQi \u0006\u000ei^\u000f<\u0004J\"\u0001n \u0006Lhn";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandProcessingSink$MethodProcessor.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandProcessingSink$MethodProcessor.e[n] = clazz = Class.forName(f[n]);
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
        Field field = CommandProcessingSink$MethodProcessor.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandProcessingSink$MethodProcessor.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandProcessingSink$MethodProcessor.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandProcessingSink$MethodProcessor.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandProcessingSink$MethodProcessor.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandProcessingSink$MethodProcessor.a(clazz3, string2, clazz2)) != null) {
                    CommandProcessingSink$MethodProcessor.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandProcessingSink$MethodProcessor.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandProcessingSink$MethodProcessor.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandProcessingSink$MethodProcessor.b(1503746625720284L, 0L);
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
        Method method = CommandProcessingSink$MethodProcessor.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandProcessingSink$MethodProcessor.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandProcessingSink$MethodProcessor.a(l, l2);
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
                clazz3 = CommandProcessingSink$MethodProcessor.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandProcessingSink$MethodProcessor.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandProcessingSink$MethodProcessor.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandProcessingSink$MethodProcessor.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandProcessingSink$MethodProcessor.b(1503746625720284L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandProcessingSink$MethodProcessor.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandProcessingSink$MethodProcessor.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandProcessingSink$MethodProcessor.b(1503746625720284L, 0L);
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
            if (c == '\u00ef' || c == 'f' || c == 'b' || c == 'v') {
                field = CommandProcessingSink$MethodProcessor.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ef' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandProcessingSink$MethodProcessor.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'O' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandProcessingSink$MethodProcessor.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandProcessingSink$MethodProcessor.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandProcessingSink$MethodProcessor.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


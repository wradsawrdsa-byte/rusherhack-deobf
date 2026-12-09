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
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$228;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ToggleableModuleImpl
extends ToggleableModule {
    private final EnumSetting<Rusherhack$228> invoke8;
    private final NumberSetting<Integer> field233;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public ToggleableModuleImpl() {
        super(RusherhackImpl25.field83("\\u0019f2`0u"), "Spam servers with packets", ModuleCategory.MISC);
        long l = a ^ 0x6288DEA4FC1L;
        long unused0 = 0x6F0ABA23519095C7L ^ l;
        long unused1 = 0x7A1977C23457CE2DL ^ l;
        ToggleableModuleImpl module_820DD8 = this;
        long unused2 = 0x4294F6DCB6FEA4CBL ^ l;
        this.invoke8 = new EnumSetting<Rusherhack$228>(RusherhackImpl25.field83("<enc:52294ab7>"), Rusherhack$228.SWAP);
        ToggleableModuleImpl module_820DD82 = this;
        long unused3 = 0xC3E7DDB21174634L ^ l;
        this.field233 = new NumberSetting<Integer>("Spam servers with packets", (int)500, 2 ^ 3, (int)5000);
        Setting[] settingArray = new Setting[2];
        settingArray[5 >> 3] = this.invoke8;
        settingArray[3 >> 1] = this.field233;
        this.registerSettings(settingArray);
    }

    @Subscribe
    private void field614(EventQuit object) {
        long l = a ^ 0x4AE90AED206EL;
        ToggleableModuleImpl module_820DD8 = object2;
        Object object2 = object;
        object = module_820DD8;
        ((ToggleableModule)object).toggle();
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x582B99AA45AFL;
        return this.invoke8.getDisplayValue();
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void method23(EventUpdate var1_10) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 22[SWITCH]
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

// [decompilation] body replaced: obfuscated control flow
    static {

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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3C46;
        if (c[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/ToggleableModuleImpl", exception);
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
            ToggleableModuleImpl.c[n2] = ToggleableModuleImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableModuleImpl.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ToggleableModuleImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C01;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ToggleableModuleImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ToggleableModuleImpl.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ToggleableModuleImpl.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ToggleableModuleImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 8;
            case 2 -> 4;
            case 3 -> 25;
            case 4 -> 29;
            case 5 -> 41;
            case 6 -> 9;
            case 7 -> 54;
            case 8 -> 23;
            case 9 -> 35;
            case 10 -> 56;
            case 11 -> 61;
            case 12 -> 59;
            case 13 -> 50;
            case 14 -> 32;
            case 15 -> 60;
            case 16 -> 48;
            case 17 -> 2;
            case 18 -> 51;
            case 19 -> 5;
            case 20 -> 55;
            case 21 -> 11;
            case 22 -> 1;
            case 23 -> 49;
            case 24 -> 37;
            case 25 -> 7;
            case 26 -> 27;
            case 27 -> 58;
            case 28 -> 3;
            case 29 -> 46;
            case 30 -> 36;
            case 31 -> 0;
            case 32 -> 18;
            case 33 -> 34;
            case 34 -> 17;
            case 35 -> 57;
            case 36 -> 24;
            case 37 -> 26;
            case 38 -> 39;
            case 39 -> 42;
            case 40 -> 13;
            case 41 -> 16;
            case 42 -> 21;
            case 43 -> 19;
            case 44 -> 63;
            case 45 -> 45;
            case 46 -> 15;
            case 47 -> 20;
            case 48 -> 38;
            case 49 -> 43;
            case 50 -> 22;
            case 51 -> 10;
            case 52 -> 52;
            case 53 -> 28;
            case 54 -> 44;
            case 55 -> 6;
            case 56 -> 31;
            case 57 -> 53;
            case 58 -> 40;
            case 59 -> 12;
            case 60 -> 14;
            case 61 -> 33;
            case 62 -> 47;
            default -> 30;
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
        ToggleableModuleImpl.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u0017$*]B\u0019\u000b>(\u0001X\r\u001b=c\u0010\\\u0005\u001d89]Q\u001c\u0011x+\u0016Q\u0018\r$(]]\u0003\u001c#!\u0016\u001e8\u00171*\u001fU\r\u001a:(>_\b\r:(";
        objectArray[1] = Void.TYPE;
        ToggleableModuleImpl.k[1] = "java/lang/Void";
        objectArray[2] = "\u0015\u0010:\u0017t(\t\n8Kn<\u0019\tsZi/\u001fL.\\r)\u0013\f:\u0017C3\u000f\u000f\u000e\\r)\u0013\f:";
        objectArray[3] = "0\u0006\u0006AO<;\t\u0017\u000e2$(\u000e\u001eG";
        objectArray[4] = "\u0018UL\u0017\u0007W\u0004ONK\u001dC\u0014L\u0005Z\u0019K\u0012I_\u0017\u001cO\u0007K\u0005\u01b8";
        objectArray[5] = ".\u0001\u0006L\u0011u.\u0001\u0011\u0010\u001dz4J\u0011\u000e\u001do3;EVJ";
        objectArray[6] = "w$0\u0015~Ww$'IrXmo'WrMj\u001ev\b \u0006";
        objectArray[7] = "\u0000>ck\u0011q\u0000>t7\u001d~\u001aut)\u001dk\u001d\u0004%}H.J8{$\u000fk1i/qK";
        objectArray[8] = ",\"B*;c,\"Uv7l6iUh7y1\u0018\u00073o3";
        objectArray[9] = "6\u0003\u0006\u007fbn*\u0019\u0004#xz:\u001aO2|r<\u001f\u0015\u007fqk0_\u0014%yw*_(%uv\f\u0005\b=c";
        objectArray[10] = Boolean.TYPE;
        ToggleableModuleImpl.k[10] = "java/lang/Boolean";
        objectArray[11] = "\u0007@Kgw\u001c\u0007@\\;{\u0013\u001d\u000b\\%{\u0006\u001az\r\u007f(@";
        objectArray[12] = "\t7'\u001dF\u0007\t70AJ\b\u0013|0_J\u001d\u0014\r`\u0002\u001b";
        objectArray[13] = "@#01;M\\92m!YL:y|&JJ\u007f$z=LF?01\u001a][%>q.";
        objectArray[14] = "!P\u00155),*_\u0004zH\"!T\u0000 ";
        objectArray[15] = "O0\u0007+\u0003\nS*\u0005w\u0019\u001eC)Nf\u001e\rEl\u0013`\u0005\u000bI,\u0007+?\nM \u0005w\"\u001aT6\tk\u0016";
        objectArray[16] = "Q\u0013\u0018\u0018U^Q\u0013\u000fDYQKX\u000fZYDL)^\u000e\f\u000f\u001b\u0015\u0000WKD`DT\u0002\u0001";
        objectArray[17] = "8d\u0006$YE$~\u0004xCQ4}OiGY2x\u0015$J@>8\u0014~B\\$86eY\\3C\u0015cGC";
        objectArray[18] = "wx\b`\u0018;ip\u0012/z'nm";
        objectArray[19] = "\r^k\u001fN,\r^|CB#\u0017\u0015|]B6\u0010d.\u0006\u0011v";
        objectArray[20] = Integer.TYPE;
        ToggleableModuleImpl.k[20] = "java/lang/Integer";
        objectArray[21] = "bW $,1bW7x >x\u001c7f +\u007fme=rm";
        objectArray[22] = "\u001egtd|U\u0002}v8fA\u0012~=)bI\u0014{gdoP\u0018;f>gL\u0002;|(dE\u0012a`d^L\u0010lv8CE\u0002fr-k";
        objectArray[23] = "|W\u0013Dy$b_\t\u000b\u001e%sD\u0004Q8#";
        objectArray[24] = "Y``pFuRoq?!wGdqt\u001a";
        objectArray[25] = "\u0016/nZ)p\n5l\u00063d\u001a6'\u00177l\u001c3}Z:u\u0010s|\u00002i\ns@\u001a-`\u0017)f\u0006\"P\r4e\u0007";
        objectArray[26] = "%Q\u0017)xH9K\u0015ub\\)H^dfT/M\u0004)kM#\r\u0003~yI/N^NYX8U\u0015uYI+W\u0015";
        objectArray[27] = Float.TYPE;
        ToggleableModuleImpl.k[27] = "java/lang/Float";
        objectArray[28] = "\u0016yhd\\\u0004\ncj8F\u0010\u001a`!)B\u0018\u001ce{dG\u001c\tg!\u02d9";
        objectArray[29] = "\u0019\u000f`\u0015\u0005\u0016\u0019\u000fwI\t\u0019\u0003DwW\t\f\u00045\"\b\\";
        objectArray[30] = "jmrz%\bjme&)\u0007p&e8)\u0012wW4aqW";
        objectArray[31] = Double.TYPE;
        ToggleableModuleImpl.k[31] = "java/lang/Double";
        objectArray[32] = "sRkee%oHi9\u007f1\u007fK\"({9yNxe~=lL\"\u0337";
        objectArray[33] = "\\q\u0015{s\u0010\\q\u0002'\u007f\u001fF:\u00029\u007f\nAKSf+I";
        objectArray[34] = "\u0007\u00062i\u001be\u0007\u0006%5\u0017j\u001dM%+\u0017\u007f\u001a<wrG";
        objectArray[35] = "WZYR1%WZN\u000e=*M\u0011N\u0010=?J`\u001cNjt";
        objectArray[36] = "id\u0018i\u0012Yu~\u001a5\bMe}Q$\fEcx\u000bi\tAvzQ\u013b";
        objectArray[37] = "?\u0012.Zss#\b,\u0006ig3\u000bg\u0017mo5\u000e=Z`v9N\u000e\u0018nd1\f:";
        objectArray[38] = "!W\u001fES$=M\u001d\u0019I0-NV\bM8+K\fE@!'\u000b*\u001eR9+W0\nB:\u000fu1";
        objectArray[39] = "[!#0JFG;!lPRW8j}TZQ=00YC]}\"{YGA!!0U\\P&({\u0016~[71r]pU'!yWAM";
        objectArray[40] = "\u001fCWpZ\u0013\u0003YU,@\u0007\u0013Z\u001e=D\u000f\u0015_DpI\u0016\u0019\u001fV;I\u0012\u0005CUpE\t\u0014D\\;\u0006+\u001fUE2M";
        objectArray[41] = "\u0016H2o\u0015m?q.u\u00171%e>v\\ \"v83\u0001&9p4s\u0015m\u001ea)i\u001b-*?";
        objectArray[42] = "%OE<\u0005\roTZ0`\u0012sNKf\f $\u000e\u00168]w\"YJ:\u0012F{QF|`";
        objectArray[43] = ">H)V,`\u007fJn\u0007Itb\u001d7\u0006\u001e#9AmZI';\no\u000f3f9M>";
        objectArray[44] = "\t\u0012=\u000f|SV]&M\u0011_VA:\u001fF\u0001\u000f\u0017as/\u000fTP3\u0011p@O\u0012";
        objectArray[45] = "\u001f q5Wv\u0013;n?,6\u0019#|2k&p*ag\\w\u0000\u007f8!AH\u001f q5Wv\u0013;n?,";
        objectArray[46] = "py\b\u0017\u0004>4)\u0006V|?5ZLO\u001b$N-\bI\u00003,rGRB^qwTIG5)qMK|";
        objectArray[47] = "aQ\u0002)t&+J\u001d%\u00112;A\bxFak\u0013R\u0014.88OW\u007fv>!M";
        objectArray[48] = "\b\u0019'auUMC(f\u0010YZ\u0000$g|k\u000eE|9.<\u000b\u0017%;b\rR\u001f)}\u0010";
        objectArray[49] = "T?^B\u0001z\u00149\rDox\u0000=-N\u0014o\t(\u0010q\u0006s\u0010,a\u0015\u000b'\u00013\u000bBSk]A";
        objectArray[50] = "\u0005CL(q3N\u0019\u000fh\u0011lTDR4F;\n\u0013\nX*\u007f[\u0014S\"`dD\u0018";
        objectArray[51] = "\u0010\r\u001bU2:\\\u0012\u001cVC9L\u0010=\u0005'+LlR\u0013%/^\n\u001e\r--!";
        objectArray[52] = "fp\u0016M\u007fi/9\\M\u0006\u0215]\"CQzm4u^\rx";
        objectArray[53] = "\u0010\u000bblg?\u0018\u000ek2\u0005#\u001b\u000finRt@S=?\u0005'\u0013\rc`w/\u0016\u0004=";
        objectArray[54] = "\u001bCP\u000b\u001f\u0017ZA\u0017Zz\u0003G\u0016N[-T\u001cJ\u0014\u0006zP\u001e\u0001\u0016R\u0000\u0011\u001cFG";
        objectArray[55] = ">?fY}4>)3\u0007A\u0015\u0005\u001c\u0012c;({}e\u0007;>.#";
        objectArray[56] = "S?h(\u000b'F7t{y(U-N'\u001e,[\u001cb?\u0018;Y<\u007fCF#Z2?(\u001e%C0\u0004(\u0002=@ab\u007fH$_Q";
        objectArray[57] = "EAEj!kWDA<SwDTG5?E\u0016\u0016\u001ekS\u007fI\u0010Wm#*\u0010VJR>uQEDb=y\u0017\u0015'";
        objectArray[58] = "FL\u000bh\u00199X\u0014Sn'v(\u001f\f`K(BHT,\u0017Z\u0012AX<U0E\u0019\u0014`'";
        objectArray[59] = "6\u007f5'\u001f\u0005&yq!o_4`4[^F?i7=\u0012X7kH";
        objectArray[60] = "\u0012U\u0013\u0000p\u001d\u001eN\f\n\u000bB\u001bN=\u0003o^\u00102\u000e\n3SBB[SuN}";
        objectArray[61] = "xBFSCX/\b_Ls_oTFB\u000fYi9SD\u000eBc\u0005CBJD\u0013";
        objectArray[62] = "81f\u0018K#&7 \u0015-%<65\u001fv*?+^\u0011Mv(h.D\u001405Wa\u0018O-c<9\u001eV/Xno\fJ($>>\f\u0014N";
        objectArray[63] = "yXXz\u0017d2\nUejxo\u000e\u0005y\u0016ox:\t~\u0016cd\u000e\u001f\u0002\u0011m=\u001a\u0002c\u0003}a\u0013d;[re\u0007\u0018k\nr;a";
        objectArray[64] = "\u007f\u0013`T^%|\u001f&\u0004=p\u007f\bx^QB-J'\u0006=+,\u0017dT_tc\f&9";
        objectArray[65] = "zr=0Cmjty631|f\u0006!C-\u0015\"$.Pj~z\"7RQ";
        objectArray[66] = "Dq*A|\r\u001b>1\u0003\u0011\n\u00173)Z}8E~u\u0002\u0011\u0002\u001aw9\u0002aWC1$=";
        objectArray[67] = ")l\u0011\u0005!h&7\t\u0000S{%!+\u001e:e%'+\u001b/\u007f(]\u0012\u0001!+*a\u001dF=rH";
        objectArray[68] = "{\\-\u000fuvkP'N\u001fqc^>\u0015vr\u0019_?Ko)i\nf\rr\u0016";
        objectArray[69] = ",{P[V'0c[\r;r\"`\u000b\u0006W@r&TQ\u0004\u0017,b\f\u0006\u0000w&-\u0011\u0004;.~l\f\u0007G~/lRa";
        objectArray[70] = "lM\u0007\u0016q3c\u0016\u001f\u0013\u0003 `\u0000=\rj>`\u00064\u0000|Ol\u0007\u0017Vasc@\u000b\u000f\u0003";
        objectArray[71] = "\u001f\u001a6^A~U\u0001)R$aI\u001b8\u0004HS\u001e\\cY\u001d\u0004@\u0019`Y@jA\u000e<\\$";
        objectArray[72] = "`'\u0018$\u0004$fb\u0003~b\u0488\u00051\u0002v\u0012zud[0\u000fE";
        objectArray[73] = "h\u0000D-\u001c\u00107RI-!\u0013oU@$vD7\u0000\u001fs!\u001b6XAuLDdUA";
        objectArray[74] = "\u001a\u001dY&]\u0006\u0012\u0018Px?\u001a\u0011\u0019R$hMJE\u0006r?\u001e\u0019\u001bX*M\u0016\u001c\u0012\u0006";
        objectArray[75] = "A\nd\u001ec>\u000b\u0011{\u0012\u0006*\u001b\u001anOQ{FF:#j-\u0018OxZx(\u001c\u0019";
        objectArray[76] = "CE\u0003G1\u000b\n\fIGH\u000fx\u0018WF:V\u0006\u0012T\\!f\u001e\u001aINx\u0018\u0014\u0019SUH";
        objectArray[77] = "\u0006\u001cAe\u0002#_\u0014M#p|[\u001aD2'+\u0002F\u0010fp.Q\u0016\u001b,AwY\u001a]";
        objectArray[78] = "wy%/\u0001b6{b~dv+,;\u007f3!pp`(d%r;cv\u001edp|2";
        objectArray[79] = "*R\tA)\u000b`I\u0016ML\u001fpB\u0003\u0010\u001bJ \u0013[|/\u0016*\u0015\nL3\u000e!C";
        objectArray[80] = "=}\u001a\u000b\u0012awf\u0005\u0007w~k|\u0014Q\u001bL<;O\u000fG\u001bb~L\f\u0013uci\u0010\tw";
        objectArray[81] = "\u0014z_\u000e#P]3\u0015\u000eZ\u00d3/x\u0011J7SB8\u0017\u00191";
        objectArray[82] = "j&\u001aZ#_0r\\^C\u000bl!\u0002\\\u0014X=tV0$\u000fq&\u0006\n~[7\"";
        objectArray[83] = "hCR\u001d\u0005Mi\u0005\rs\u0016Q;S\t\u001ej\u000feL\n\u0015\u0016_4LTs";
        objectArray[84] = "{\f[\u0013Z~fY\u0002\u001a%\u016d\u0003\nZRI6i]\u0002\u001e\u0015D9T\u000e\u000eW.n\fBR%";
        objectArray[85] = "1-.\u0003mc\"js\u0004\u00006\"Q.\nz#)`eP9c";
        objectArray[86] = "_Ws\u0000^rWRz^<nTSx\u0002k9\u000f\u000f,W<j\\Qr\fNbYX,";
        objectArray[87] = "<c!x0fvx>tUyjb/\"9K=%t|j\u001cc`w\u007f1rbw+zU";
        objectArray[88] = "'\u0002%*\t#9\r{3m&3\u000e\u001b?\u001773\b\u001b.\u000453r!c\u000f6,\u000e.8\u00173^";
        Object[] objectArray2 = objectArray;
        objectArray[89] = "b'.\u001cQ\\r+$];g_\u0000\u0004`YRr56\u0000I^xt";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ToggleableModuleImpl.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ToggleableModuleImpl.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = ToggleableModuleImpl.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ToggleableModuleImpl.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ToggleableModuleImpl.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableModuleImpl.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableModuleImpl.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableModuleImpl.o(clazz3, string2, clazz2)) != null) {
                    ToggleableModuleImpl.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableModuleImpl.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableModuleImpl.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableModuleImpl.D(1006176074141656L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ToggleableModuleImpl.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ToggleableModuleImpl.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ToggleableModuleImpl.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = ToggleableModuleImpl.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableModuleImpl.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableModuleImpl.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableModuleImpl.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableModuleImpl.D(1006176074141656L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableModuleImpl.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableModuleImpl.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableModuleImpl.D(1006176074141656L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fe' || c == '\u00e3' || c == 'f' || c == '\u00e7') {
                field = ToggleableModuleImpl.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ToggleableModuleImpl.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableModuleImpl.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ToggleableModuleImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableModuleImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModuleImpl.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModuleImpl.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}


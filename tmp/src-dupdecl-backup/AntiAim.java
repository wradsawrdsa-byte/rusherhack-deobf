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
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$196;
import org.rusherhack.client.impl.Rusherhack$308;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AntiAim
extends ToggleableModule {
    private float invoke18;
    private final NumberSetting<Float> field554;
    private final BooleanSetting field492;
    private final NumberSetting<Float> field422;
    private final EnumSetting<Rusherhack$196> field628;
    private float decrypt5;
    private final NumberSetting<Float> field594;
    private final EnumSetting<Rusherhack$308> field483;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    /*
     * Exception decompiling
     */
    @Subscribe(priority=50)
    public void field513(EventUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[TRYBLOCK]], but top level block is 14[SWITCH]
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

    public AntiAim() {
        super(RusherhackImpl38.U("gqRvgvK"), RenderImpl7.field245("Ratel foj sopk?cmaey"), ModuleCategory.MISC);
        long l = a ^ 0x3AC81D79829CL;
        long unused0 = 0x59D3C31F62F18895L ^ l;
        long unused1 = 0x2B3F28582A88BDCL ^ l;
        AntiAim module_B413A4 = this;
        long unused2 = 0x76CF07646031441AL ^ l;
        this.field628 = new EnumSetting<Rusherhack$196>("AntiAim", Rusherhack$196.JITTER);
        AntiAim module_B413A42 = this;
        long unused3 = 0x69FDBA166E59D3ECL ^ l;
        module_B413A4.field483 = new EnumSetting<Rusherhack$308>(RenderImpl7.field245("Oyksw"), Rusherhack$308.DOWN);
        AntiAim module_B413A43 = this;
        long unused4 = 0x205F6F62CBE3E888L ^ l;
        this.field594 = new NumberSetting<Float>(RusherhackImpl38.U("uoOquoCzB"), Float.valueOf(5.0f), Float.valueOf(-30.0f), Float.valueOf(30.0f)).setVisibility(() -> {
            long l = a ^ 0x7D37B1C40B0CL;
            try {
                if (this.field628.getValue() == Rusherhack$196.SPIN) {
                    return (2 ^ 3) != 0;
                }
            }
            catch (MatchException matchException) {
                throw AntiAim.a(matchException);
            }
            return false;
        });
        AntiAim module_B413A44 = this;
        long unused5 = 0x5B52370F765DEBBL ^ l;
        this.field554 = new NumberSetting<Float>(RenderImpl7.field245("\\eldp}Fqh"), Float.valueOf(180.0f), Float.valueOf(0.0f), Float.valueOf(360.0f)).setVisibility(() -> {
            long l = a ^ 0xFFD540291D8L;
            try {
                if (this.field628.getValue() == Rusherhack$196.CUSTOM) {
                    return (3 & 5) != 0;
                }
            }
            catch (MatchException matchException) {
                throw AntiAim.a(matchException);
            }
            return false;
        });
        AntiAim module_B413A45 = this;
        long unused6 = 0x54CD022B52712246L ^ l;
        this.field422 = new NumberSetting<Float>(RusherhackImpl38.U("ejUkIrvvR|N"), Float.valueOf(-90.0f), Float.valueOf(0.0f), Float.valueOf(90.0f)).setVisibility(() -> {
            long l = a ^ 0x64813491D405L;
            try {
                if (this.field483.getValue() == Rusherhack$308.CUSTOM) {
                    return (4 ^ 5) != 0;
                }
            }
            catch (MatchException matchException) {
                throw AntiAim.a(matchException);
            }
            return false;
        });
        AntiAim module_B413A46 = this;
        long unused7 = 0x45AA3AB3CDB6589CL ^ l;
        this.field492 = new BooleanSetting(RenderImpl7.field245("\"}\"k"), 3 >> 1).setVisibility(() -> {
            long l = a ^ 0x3E1193A0D4C5L;
            try {
                if (this.field483.getValue() != Rusherhack$308.OFF) {
                    return (4 ^ 5) != 0;
                }
            }
            catch (MatchException matchException) {
                throw AntiAim.a(matchException);
            }
            return false;
        });
        Setting[] settingArray = new Setting[(int)f];
        settingArray[5 >> 3] = this.field628;
        settingArray[3 & 5] = this.field483;
        settingArray[2] = this.field594;
        settingArray[3] = this.field554;
        settingArray[4] = this.field422;
        settingArray[5] = this.field492;
        this.registerSettings(settingArray);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static MatchException a(MatchException matchException) {
        return matchException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4D9B;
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
                throw new RuntimeException("org/rusherhack/client/impl/AntiAim", exception);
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
            AntiAim.c[n2] = AntiAim.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AntiAim.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AntiAim" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 44;
            case 1 -> 19;
            case 2 -> 39;
            case 3 -> 8;
            case 4 -> 14;
            case 5 -> 9;
            case 6 -> 21;
            case 7 -> 17;
            case 8 -> 37;
            case 9 -> 48;
            case 10 -> 49;
            case 11 -> 51;
            case 12 -> 52;
            case 13 -> 32;
            case 14 -> 63;
            case 15 -> 45;
            case 16 -> 12;
            case 17 -> 4;
            case 18 -> 34;
            case 19 -> 25;
            case 20 -> 60;
            case 21 -> 42;
            case 22 -> 1;
            case 23 -> 62;
            case 24 -> 29;
            case 25 -> 2;
            case 26 -> 50;
            case 27 -> 10;
            case 28 -> 13;
            case 29 -> 56;
            case 30 -> 33;
            case 31 -> 61;
            case 32 -> 15;
            case 33 -> 54;
            case 34 -> 31;
            case 35 -> 36;
            case 36 -> 23;
            case 37 -> 7;
            case 38 -> 57;
            case 39 -> 22;
            case 40 -> 26;
            case 41 -> 5;
            case 42 -> 47;
            case 43 -> 35;
            case 44 -> 46;
            case 45 -> 11;
            case 46 -> 20;
            case 47 -> 18;
            case 48 -> 3;
            case 49 -> 40;
            case 50 -> 28;
            case 51 -> 16;
            case 52 -> 41;
            case 53 -> 58;
            case 54 -> 53;
            case 55 -> 0;
            case 56 -> 27;
            case 57 -> 30;
            case 58 -> 6;
            case 59 -> 59;
            case 60 -> 55;
            case 61 -> 24;
            case 62 -> 43;
            default -> 38;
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
        AntiAim.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "~C\u001f\u0011GlbY\u001dM]xrZV\\Zkt\u001f\u000bZAmx_\u001f\u0011f|eE\u0011QR";
        objectArray[1] = "T5\u001a,j\b_:\u000bc\u000b\u0006T1\u000f9";
        objectArray[2] = "&^\u001b\u000e@x:D\u0019RZl*GRC^d,B\b\u000e[`9@R\u0273";
        objectArray[3] = ":ngv*V1av9I[$lyR|Y5\u007fe~kT";
        objectArray[4] = "C\u001b(rE\u001b_\u0001*._\u000fO\u0002a?X\u001cIG<9C\u001aE\u0007(rr\u0000Y\u0004\u001c9C\u001aE\u0007(";
        objectArray[5] = "d+\u001f%\t#x1\u001dy\u00137h2Vh\u0017?n7\f%\u0012;{5V\u02bb";
        objectArray[6] = "P\b>_:\u0004L\u0012<\u0003 \u0010\\\u0011w\u0012'\u0003ZT*\u0014<\u0005V\u0014>_\u0006\u0004R\u0018<\u0003\u001b\u0014K\u000e0\u001f/";
        objectArray[7] = "W\u0013/3\u001b\u0007K\t-o\u0001\u0013[\nf~\u0005\u001b]\u000f<3\u0000\u001fH\rfo\f\u001c\\\u0004:3\u0204";
        objectArray[8] = "vR:\u0003{7}]+L\u0006/nZ\"\u0005";
        objectArray[9] = "\u0003\u001aS%nU\b\u0015Bj\u0006U\u0006\u001aQ";
        objectArray[10] = Float.TYPE;
        AntiAim.i[10] = "java/lang/Float";
        objectArray[11] = "v\u0012\u0015)[Jj\b\u0017uA^z\u000b\\dEV|\u000e\u0006)@Ri\f\\\u0231";
        objectArray[12] = "\u0001'g`\u0011z\n(v/}y\u0004*t`Q";
        objectArray[13] = Boolean.TYPE;
        AntiAim.i[13] = "java/lang/Boolean";
        objectArray[14] = "\u0007[[3p\u0010\u001bAYoj\u0004\u000bB\u0012~n\f\rGH3c\u0015\u0001\u0007Zxc\u0011\u001d[Y3o\n\f\\Px,(\u0007MIqg&\t]Yzm\u0017\u0011";
        objectArray[15] = "b\u001b\u00026\u0004R~\u0001\u0000j\u001eFn\u0002K{\u001aNh\u0007\u00116\u001fJ}\u0005K\u03b1";
        objectArray[16] = "m\u0004+r<2q\u001e).&&a\u001db?!5gX?9:3k\u0018+r\f(m\u001a)= \u0014g\u000285  ";
        objectArray[17] = "t}\u0014$\tEju\u000ekAEp\u007f\u0016,H^0^\r*KU\u007fr10W@ru\u00077";
        objectArray[18] = "lfcy\u001bgp|a%\u0001s`\u007f*4\u0005{fzpy\bbj:b2\bfvfay\u0004}gah2G_lpq;\f";
        objectArray[19] = "Y(Xo\u001f\u0014p\u0011Du\u001dHj\u0005TvVYm\u0016R3\u000b_v\u0010^s\u001f\u0014Q\u0001Ci\u0011Te_";
        objectArray[20] = Void.TYPE;
        AntiAim.i[20] = "java/lang/Void";
        objectArray[21] = "h*t/h2t0vsr&d3=bv.b6g/{7nv`xi3b5=HH(s9ghu)J9}`}\"u";
        objectArray[22] = Integer.TYPE;
        AntiAim.i[22] = "java/lang/Integer";
        objectArray[23] = "^\u0011\u0006&\u0014(^\u0011\u0011z\u0018'DZ\u0011d\u00182C+A9I";
        objectArray[24] = "O!\u0003[g8O!\u0014\u0007k7Uj\u0014\u0019k\"R\u001b@A<";
        objectArray[25] = "h\u0002W5h)t\u0018Uir=d\u001b\u001exv5b\u001eD5s1w\u001c\u001e\u0367";
        objectArray[26] = "\u0004U7\u0000n\u001e\u0018O5\\t\n\bL~Mp\u0002\u000eI$\u0000}\u001b\u0002\t\u0002[o\u0003\u000eU\u0018O\u007f\u0000*w\u0019";
        objectArray[27] = "=JNl\u0019B=JY0\u0015M'\u0001Y.\u0015X p\tr@";
        objectArray[28] = "\fh\u001d\r}6\fh\nQq9\u0016#\nOq,\u0011RZ\u0016#m";
        objectArray[29] = "a\u0016\"\u0006NYa\u00165ZBV{]5DBC|,e\u0019\u0016";
        objectArray[30] = "S\u000b\n[4\\O\u0011\b\u0007.H_\u0012C\u0016*@Y\u0017\u0019['YUW*\u0019)K]\u0015\u001e";
        objectArray[31] = "\u001c7{&.oL4b\u007fN|\t?s<#[\u0016/s</f\u0017S%!)zOnep4eql{'5?L,*:*\u0001\u001c9#>3n\u000b5d2N";
        objectArray[32] = ";K3\u007f\u0002\u0005\u007f\u000b2z:!]i_\u0006\u007fj;K3\u007f\u0002\u0005\u007f\u000b2z";
        objectArray[33] = "+\u0018@\u0010=yoXA\u0015\u0005qj\r\u0011Hlr\u0010\u000f\u0000@fgz\n\u001e\\t\u0016";
        objectArray[34] = "{p%C\u001d\u0001?0$F%,\u0001UI0\u007fn{p%C\u001d\u0001?0$F";
        objectArray[35] = "VS\u000f2\u0006\u001b\u000b\u0018\u0007'f\u0397lU\u0006)\b\fS\u0016\u001e=\u001d";
        objectArray[36] = "'[\u007fEr)c\u001b~@J\u0001RlO@3v\"\u001a \u0004sw'";
        objectArray[37] = "k\ryRl`h\u000ez,j1}9bHx1\u0001^a\\\u007fd}\u0016d\u00148\\";
        objectArray[38] = "\u0001\u0006@\u001cLKSE\u001aC<yy&a{\u0003JY\u001eW\u0005Q\t\u0003A";
        objectArray[39] = "G\nv\u0019kkH\n0\u0017\u000fkI\u0006o\u0017X<\u0017Q7{o>\u0018\u00141\u001a`{I\u0002";
        objectArray[40] = "\u000fi\u0003/>I\u0000xYaUn'Y*P<@\u0004}\n23Q^3";
        objectArray[41] = "\"wrJ\u0006;\u007f<z_f*\u0018wg\b\u001c$&=&M\u0016C\"4#O\u0001}hufEf";
        objectArray[42] = "P\u0003\r\u0007w*\rH\u0005\u0012\u0017\u0568j\u0005\u0004\u001cy=UF\u001c\bl";
        objectArray[43] = "-,\u001eiz_\"{\\+F\u01ebM(\u0013>%J'-\r\"7;";
        objectArray[44] = "\u0011\"\u0001zdS\u0010:_=\u000e^F&\u0002ogR\u007f(\u0002\u007fc4\u0010y\rdm]Y0Zi\u000e";
        objectArray[45] = "RNz)\u001e-^G`?r,UY]%\t6RDg%\u000e&8N=+\bnB\u001ea&\u0017WRNz)\u001e-^G`?r";
        objectArray[46] = "Nf\u00012t\u0005K.\u0002h\u0010\u0004Hx\u0004.l\u0013_L\b)l\u001fCx\u001eU|\u0017X,\u0015%y\u0005Are8zG[j\n/v\u0000W\u0017";
        objectArray[47] = "-\"\"\u0010g5%9~\u0012V7!<\u001a\u0005*10!'\u0004\u00131*)/\u000f,X!$!\u000466q'8]V";
        objectArray[48] = ">BmNW:c\te[7\u0167\u0004G`VL|9\u00071KS";
        objectArray[49] = "\u00029\u007f\"\\HPz%},qs\b\u0018zSQZ6f(\u0010\u000b\u0005";
        objectArray[50] = "!_}+nm|\u0014u>\u000e\u0475\u001b^)d2l#\bi45";
        objectArray[51] = "\u0006_\\\u0019;/[\u0014T\f[\u0480<YU\u000258\u0003\u001aM\u0016 ";
        objectArray[52] = " B7\\fUr\u0001m\u0003\u0016LeQ1]\u007fO\u001fS UuZuV>Ig+";
        objectArray[53] = "<iVE_\u0001}jD\u0019:\u0256\u0001oJB\u0006\u0011yh\u0010^Hs<5J\u0019X\u000b;oVW:";
        objectArray[54] = "emWEK!>r\n\u001e{:2g\u0014N<*[<\bD\u0000zf|YY\u001fDemWEK!>r\n\u001e{";
        objectArray[55] = "\"8\u0002hQr\u007fs\n}1\u0243\u0018=\u000fpJ4%}^mU";
        objectArray[56] = "Ww9j?=G,1}D#X24h(\u0011\fro3Dw\r%2l->Dr?\u000f";
        objectArray[57] = "xf*Lury~t\u000b\u001fk!a0YX{H4u_yv!}<\bt\u0015xf*Lury~t\u000b\u001f";
        objectArray[58] = "\taByvE\u0006$\u0013oLA\u0004&\u0012a sRdN;q$V;\u0015}r\u0019\u0016j\bbL";
        objectArray[59] = ">\"-\nLJ;g'\b0iT',\u0012\fV, v\u000eB4i},IRLn'0\u00070";
        objectArray[60] = "\u001c3-?k\u0004Ax%*\u000b\u040d&c*9f\u0010\\o##p";
        objectArray[61] = "\u001aKeo\u000f?\b@?he7\u0015Lbe\t\u0005A\r9<^RGQey[o\u0007\u0000xfem\u0019Wy<X-HJf\u0002Z3\u001fK<?\u001ab\u0002T\u0002=\u00045\u0003\u000e?}U(\u001c0";
        objectArray[62] = ">%\u0006P\u000f<1%@^k<0)\u001f^<kouC2\b;0<@\u0002\u00199/+";
        objectArray[63] = "=\\e*\u000be2\u00194<1a0\u001b52]SfYih\r\u0004b\u00062.\u000f9\"W/11";
        objectArray[64] = "\u0005po\u000b\u007f^\u0014rp\u001cD\u0000\u0007tj\u001f\u0013WW!2s&W\u000b|u\b6\f\u0003k";
        objectArray[65] = "\u000b@\u001d!SHY\u0003G~#}id&\u0001f6\u000b@\u001d!SHY\u0003G~";
        objectArray[66] = "c?7A/|lzfW\u0015sbicRB#;==>{mmgvT~squ";
        objectArray[67] = "lZ\u0013\u0016A$1\u0011\u001b\u0003!\u0527V[GY\u001d%n\r\u0007\t\u001a";
        objectArray[68] = "\t\",-\u0015O\u0018 3:.\u0011\u000b&)9yFZ{sULF\u0007.6.\\\u001d\u000f9";
        objectArray[69] = "_v\u0012Oxa\u0004iO\u0014Hj\u0005\u007fEU\u0016m\u0005eA)we\u0006c\u0012\u001474\u001b|,";
        objectArray[70] = "!EMN\u0000Ue\u0005LK8aB};p\u0003C*\u0002E\u001fG\u0003+\u0007";
        objectArray[71] = "d\u007f:\u001e\u0005?'g.\u000bj{5f\u0000\u0011\u0011a2{:\u0011\u0016qXq`\u001f\u00109\"!<\u0012\u000f\u0000d\u007f:\u001e\u0005?'g.\u000bj";
        Object[] objectArray2 = objectArray;
        objectArray[72] = "_\u0004\u0014<B\u0010V\u000f\u001b6=\u0012P5D0@\u0015_[K0\u0006\u001b";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AntiAim.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                AntiAim.g[n] = clazz = Class.forName(i[n]);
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
        Field field = AntiAim.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AntiAim.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AntiAim.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiAim.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiAim.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiAim.o(clazz3, string2, clazz2)) != null) {
                    AntiAim.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiAim.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiAim.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiAim.D(135237006504581L, 0L);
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
        Method method = AntiAim.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AntiAim.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AntiAim.C(l, l2);
        Object object = g[n];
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
                clazz3 = AntiAim.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiAim.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiAim.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiAim.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiAim.D(135237006504581L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiAim.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiAim.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiAim.D(135237006504581L, 0L);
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
            if (c == '\u00c4' || c == 'O' || c == 'm' || c == '\u00fb') {
                field = AntiAim.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'm' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AntiAim.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AntiAim.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AntiAim" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AntiAim.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiAim.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}


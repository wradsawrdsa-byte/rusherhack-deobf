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
import net.minecraft.class_1934;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractClientPlayer;
import org.rusherhack.client.api.accessors.entity.IMixinPlayerInfo;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$236;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Gamemode
extends ToggleableModule {
    private class_1934 A;
    private final EnumSetting<Rusherhack$236> field369;
    private static final long a = RusherhackImpl47.a(-5063033715903024477L, 1059561580490490933L, MethodHandles.lookup().lookupClass()).a(3166185593239L);
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    private void field66(class_1934 class_19342) {
        block3: {
            Object object;
            block2: {
                long l = a ^ 0x289B7D5FECEEL;
                Gamemode module_BFD738 = this;
                int n = RusherhackImpl33.field192();
                Globals.mc.field_1761.method_2907(class_19342);
                int n2 = n;
                object = this = ((IMixinAbstractClientPlayer)((Object)Globals.mc.field_1724)).invokeGetPlayerInfo();
                try {
                    if (n2 != 0) break block2;
                    if (object == null) break block3;
                }
                catch (class_151 class_1512) {
                    throw Gamemode.a(class_1512);
                }
                object = this;
            }
            ((IMixinPlayerInfo)object).invokeSetGameMode(class_19342);
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x3470170C5CE7L;
        return this.field369.getDisplayValue();
    }

    @Subscribe
    private void method27(EventUpdate object) {
        long l = a ^ 0x599940B0D57AL;
        Gamemode module_BFD738 = object2;
        Object object2 = object;
        Object object3 = object = module_BFD738;
        ((Gamemode)object3).field66(((Rusherhack$236)((Object)((Gamemode)object3).field369.getValue())).gameType);
    }

    @Override
    public void onEnable() {
        block5: {
            block6: {
                long l = a ^ 0x3C60FCE5BFF4L;
                int n = RusherhackImpl33.field192();
                try {
                    try {
                        if (n != 0) break block5;
                        if (Globals.mc.field_1687 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Gamemode.a(class_1512);
                    }
                    this.A = Globals.mc.field_1761.method_2920();
                    return;
                }
                catch (class_151 class_1513) {
                    throw Gamemode.a(class_1513);
                }
            }
            this.toggle();
        }
    }

    public Gamemode() {
        super("Gamemode", "Change your gamemode client-side", ModuleCategory.MISC);
        long l = a ^ 0x2A173E96C2B7L;
        Gamemode module_BFD738 = this;
        long unused0 = 0x765F89D3056931C1L ^ l;
        long unused1 = 0x7D4CDFD0C1440F83L ^ l;
        Gamemode module_BFD7382 = this;
        long unused2 = 0x165EA2266773FC1EL ^ l;
        this.field369 = new EnumSetting<Rusherhack$236>("Gamemode", Rusherhack$236.CREATIVE);
        module_BFD7382.A = class_1934.field_9215;
        module_BFD738.setDrawn((2 & 5) != 0);
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[3 ^ 3] = this.field369;
        module_BFD738.registerSettings(settingArray);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field212(EventPacket$Receive var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[DOLOOP]], but top level block is 7[DOLOOP]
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
    public void onDisable() {
        long l = a ^ 0x13CC02C6BAD5L;
        try {
            if (Globals.mc.field_1687 != null) {
                Gamemode module_BFD738 = this;
                module_BFD738.field66(module_BFD738.A);
            }
        }
        catch (class_151 class_1512) {
            throw Gamemode.a(class_1512);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        f = new Object[65];
        g = new String[65];
        Gamemode.b();
        e = new HashMap(13);
        long l = a ^ 0xA44B0A5BEEEL;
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
        String string = "\u00a3\u0090t\u00ee\u00cc\u00c8\u00a4Y$\u00bf\u0091\u0088\u009cY\u00cc\u009c\u00b1\u00fe0@QN\u00b7qV\u0012s\u0012\u00a6Oo \u00de\u00c0\u0000\u00f6;\u000f\r\u0087\u0006\u008bN.nN8\u0019N\u00bd\u0099\u00b9\u00ff\u00b4c\u00f7E\u00f3\u00f6\u0011\u00af\u0099Fn\u00fc\u00eb\u009e3\u00c8\u0000\u00f6v \u00bf\\0\u0017\u00d1^g\u00e2\u00817V\u00a4(#\u00de\b\bI\u00ac\u0006\u00db\u00af\u0002\u00fbG=L\u001e\u00aa\u00af\u00dd1 \u00dc\u00afEm\u001b5\u0091\u0097(\u0086\u008c\u00ba\u000bH#=\u0097(l\u00ea\u00c3\u0014o\u0082\u00a5\u00ff\u00c8\u0003\u00e6f\u00bf\u00d3";
        int n2 = "\u00a3\u0090t\u00ee\u00cc\u00c8\u00a4Y$\u00bf\u0091\u0088\u009cY\u00cc\u009c\u00b1\u00fe0@QN\u00b7qV\u0012s\u0012\u00a6Oo \u00de\u00c0\u0000\u00f6;\u000f\r\u0087\u0006\u008bN.nN8\u0019N\u00bd\u0099\u00b9\u00ff\u00b4c\u00f7E\u00f3\u00f6\u0011\u00af\u0099Fn\u00fc\u00eb\u009e3\u00c8\u0000\u00f6v \u00bf\\0\u0017\u00d1^g\u00e2\u00817V\u00a4(#\u00de\b\bI\u00ac\u0006\u00db\u00af\u0002\u00fbG=L\u001e\u00aa\u00af\u00dd1 \u00dc\u00afEm\u001b5\u0091\u0097(\u0086\u008c\u00ba\u000bH#=\u0097(l\u00ea\u00c3\u0014o\u0082\u00a5\u00ff\u00c8\u0003\u00e6f\u00bf\u00d3".length();
        int n3 = 72;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Gamemode.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x74CE;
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
                throw new RuntimeException("org/rusherhack/client/impl/Gamemode", exception);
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
            Gamemode.c[n2] = Gamemode.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Gamemode.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Gamemode" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 20;
            case 2 -> 0;
            case 3 -> 12;
            case 4 -> 1;
            case 5 -> 22;
            case 6 -> 34;
            case 7 -> 13;
            case 8 -> 23;
            case 9 -> 36;
            case 10 -> 49;
            case 11 -> 52;
            case 12 -> 43;
            case 13 -> 6;
            case 14 -> 11;
            case 15 -> 16;
            case 16 -> 39;
            case 17 -> 53;
            case 18 -> 32;
            case 19 -> 61;
            case 20 -> 55;
            case 21 -> 7;
            case 22 -> 35;
            case 23 -> 19;
            case 24 -> 9;
            case 25 -> 62;
            case 26 -> 63;
            case 27 -> 8;
            case 28 -> 14;
            case 29 -> 40;
            case 30 -> 46;
            case 31 -> 27;
            case 32 -> 2;
            case 33 -> 42;
            case 34 -> 56;
            case 35 -> 25;
            case 36 -> 44;
            case 37 -> 38;
            case 38 -> 3;
            case 39 -> 17;
            case 40 -> 24;
            case 41 -> 21;
            case 42 -> 5;
            case 43 -> 51;
            case 44 -> 59;
            case 45 -> 48;
            case 46 -> 18;
            case 47 -> 57;
            case 48 -> 60;
            case 49 -> 31;
            case 50 -> 41;
            case 51 -> 54;
            case 52 -> 26;
            case 53 -> 50;
            case 54 -> 4;
            case 55 -> 15;
            case 56 -> 37;
            case 57 -> 28;
            case 58 -> 45;
            case 59 -> 33;
            case 60 -> 58;
            case 61 -> 30;
            case 62 -> 29;
            default -> 47;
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
        Gamemode.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "nE\u0000-RDr_\u0002qHPb\\I`LXdY\u0013-I\\q[I\u0293";
        objectArray[1] = "m\u0011\u0017p~Fm\u0011\u0000,rIwZ\u00002r\\p+Rg \u001b";
        objectArray[2] = "}.[y\u0001?a4Y%\u001b+q7\u00124\u001f#w2Hy\u001a'b0\u0012\u056f";
        objectArray[3] = "C'hP\u0002\u0011_=j\f\u0018\u0005O>!\u001d\u001f\u0016I{|\u001b\u0004\u0010E;hP5\nY8\\\u001b\u0004\u0010E;h";
        objectArray[4] = "_X*I5nCB(\u0015/zSAc\u0004+rUD9I&kY\u0004+\u0002&oEX(I*tT_!\u0002iV_N8\u000b\"XQ^(\u0000(iI";
        objectArray[5] = ")a\u0018Ab<5{\u001a\u001dx(%xQ\f| #}\u000bAq9/=\u0019\nq=3a\u001aA}&\"f\u0013\n>\u0004)w\n\u0003u";
        objectArray[6] = "Zx\u0018bS sA\u0004xQ|iU\u0014{\u001amnF\u0012>Gku@\u001e~S RQ\u0003d]`f\u000f";
        objectArray[7] = Void.TYPE;
        Gamemode.g[7] = "java/lang/Void";
        objectArray[8] = Boolean.TYPE;
        Gamemode.g[8] = "java/lang/Boolean";
        objectArray[9] = "75t(im+/vtsy;,=etj=i}ioq>.pgoq7)=rbh=i]ioq>.pgoq7)";
        objectArray[10] = "s\u0016\u0000wfBx\u0019\u00118\u001bZk\u001e\u0018q";
        objectArray[11] = ",%?\nu)0?=Vo= <vGk5&9,\nn13;v\u0358";
        objectArray[12] = Integer.TYPE;
        Gamemode.g[12] = "java/lang/Integer";
        objectArray[13] = "\u0015k\u0018@MJ\u0015k\u000f\u001cAE\u000f \u000f\u0002AP\bQ__\u0010";
        objectArray[14] = "\u0016v37\u000b(\u0016v$k\u0007'\f=$u\u00072\u000bLq*P";
        objectArray[15] = "6zax|.6zv$p!,1v:p4+@$c ";
        objectArray[16] = "4hm </4hz|0 .#zb05)R/=i";
        objectArray[17] = "\u0013MzLX\f\u000fWx\u0010B\u0018\u001fT3\u0001F\u0010\u0019QiLK\t\u0015\u0011{\u0007K\r\tMxLG\u0016\u0018Jq\u0007\u0004-\u0013Xz\u000eO\u0018\u001eSx/E\u001d\tSx";
        objectArray[18] = "w\b\u00033\u001cjk\u0012\u0001o\u0006~{\u0011J~\u0002v}\u0014\u00103\u000foqT#q\u0001}y\u0016\u0017";
        objectArray[19] = "NOI\u0019[cNO^EWlT\u0004^[WySu\n\u0003\u0000";
        objectArray[20] = "uBo<dWiXm`~Cy[&qzK\u007f^|<wRs\u001eiquGiCg`e\f\u007f^|{b[4yE{nKt`dsoGhyfty";
        objectArray[21] = "!g\u001e\u000b;~=}\u001cW!j-~WF%b+{\r\u000b({';\u0018F*n=f\u0016W:%+{\rL=r`\\4L1b T\u001bV=y/v\rf%b+{\ru%j7p\u000b";
        objectArray[22] = "K\u001b.[NJK\u001b9\u0007BEQP9\u0019BPV!lA\u0013";
        objectArray[23] = "D%d\u001bR$X?fGH0H<-VO#NypPT%B9d\u001bs4_#j[G";
        objectArray[24] = "Y.[dyBR!J+\u0018LY*Nq";
        objectArray[25] = "'Y\u0011\u000f$\u001d'Y\u0006S(\u0012=\u0012\u0006M(\u0007:cW\u0016yG";
        objectArray[26] = "1r\b8P\u0017/z\u0012w;\f.~-<\n";
        objectArray[27] = "70tD\tJ)8n\u000bnK8#cQHM";
        objectArray[28] = ")[|0o\u00175A~lu\u0003%B5}q\u000b#Go0|\u0012/\u0007~hx\f2Z5px\u00161Fiu3'0LujM\u0003%B~j";
        objectArray[29] = "w\f_gwFw\fH;{ImGH%{\\j6\u0019|#\u0019";
        objectArray[30] = "tE^W+jtEI\u000b'en\u000eI\u0015'pi\u007f\u0018Nv0>CF\u00185pE\u0015\u0012@u";
        objectArray[31] = "3v3xnx-~)7\fd*c";
        objectArray[32] = "T\u000b\u0018\u000e\u00064T\u000b\u000fR\n;N@\u000fL\n.I1^\u0017[n\u001e\r\u0000A\u0018.e\\[\u0010^";
        objectArray[33] = "\u000bfjt\u00122\u0002,iM+TwT[\f>C:,| Y|\u0006%6#";
        objectArray[34] = "'P\u001a\u0007:\u0000-\u0003\b\u0007\u0006\tpG-^}\u001eyR\u0010ao\u0002`Va\u0000?\u0004xG\u000b]f\u0019x;";
        objectArray[35] = "\u007f8 [g\fv6%\b\\\t/0 U\u000b^qgx90\u001c/`4]d_r;";
        objectArray[36] = "\f55'lW\u0013zc*WG\u000ex\u0001<3U\u000e\u0004?dgI\u0018y1)6Xc";
        objectArray[37] = "\n-%KID\u00164%\u00145O\u000718\u0011Y}VscL\n*\u000b-1\u0010ZNS.i\u00045";
        objectArray[38] = "O\u0001n\u000b[\rD\u0004 \u001b 354Uy\u001b\u0018\u0004\u001de\u0002\u0010\u001dJ\r";
        objectArray[39] = "\u000b-$e\u0005m\u0002g'\\\u00188_;\u0015-\u000f<:+$?\u0015*Z:7d";
        objectArray[40] = "(]0\u001di\u001b'Y8\u0015Y\u01fb\u0018V&Hb\u0010v[5Ah+";
        objectArray[41] = "/[\bX\u0003\\'\u0000U\bb] \u001bJg\u0002\n}\nM\u001a\fG,\u001b6";
        objectArray[42] = "\u001d97\u0016o\u0018\u0019'h\n^K\u0012=V\u00045G\u0012=\u000e\u000e$H\u0003\"j\u000b!_\u0006A";
        objectArray[43] = "Y\u0011(7L%\u0003\u001ck.\"Q`\f:,@c\u0000\u001d)w";
        objectArray[44] = "\u0004n{\u001b\u0016D\u000b%fJ,\u001f\u000f!{@A%\u0004#SJI\u0013,8pN,\u0003\u0004<~XL\u0012\u0017g\u001c\u001f]C\u0018f!\u001cH\u001e\u0012_";
        objectArray[45] = "MM-)>UDC(z\u0005P\u001dE-'R\u0007C\u0016pKlRC\u00161+8\u000e\u0019Y";
        objectArray[46] = "0HaMa1jE\"T\u000fe\tAn\u000e?tn\u0019|\nk\f`X%\u0005wk8J!Q\u000f";
        objectArray[47] = "t'?+.\\.*|2@\u016dM:-0\"\u001a-+>k@]<z1j}^)';S";
        objectArray[48] = "+S\u0006\f\u0016\u0001\"]\u0003_-\u0004{[\u0006\u0002zS$\u0006]nG\u0010`G\u0006TL\u0007}S";
        objectArray[49] = "LT%E\t\u001fNJ\u007fDh\u0007TAaW\u0014\u0001R,y\u000eVYIKqU\u000b\t(";
        objectArray[50] = "V*K\u001d\u0006!V\"V\u0014e'\u0000=E\f\u00190\u0017\tI\u000b\u0019<\u000b=_wYb\u0017nE\u0005\bm\u0010j$K\u0014`\u001ck\u0019H\u0001=\u0016R";
        objectArray[51] = "\u0010Ff\u0005;\u000b\u0010N{\fX\fFBE\u00151\bM>4\u0016\"\u0012\u0013Uk\u0016'G+\u0002xR)N\u0016\u0001m\u000f#w";
        objectArray[52] = "\u0004[tJ\bl\f\u0000)\u001aik\u000f\u0010\f\u0018\u0019wfV3\u000f\f3\r\t3\nY\u000b";
        objectArray[53] = "\u0002@\u001fL{B\u0013SD.nC\u0012I\u0010y1\u0018F\u0010|SmA\u001dV\u001cB~\u001a";
        objectArray[54] = "A!\u001eZwV\u001b,]C\u0019\u03cdx{\nY!W\u001eqYK!";
        objectArray[55] = "|K6Y\u000b\u0002$HnMd\u0007aF%V\u0018\u0001g+=\u000fZY|L5T\u0007\t\u001d";
        objectArray[56] = "xe\u0012\u001cRc#y\u001c]h1zx\u0013J?e*,L\u0019h<kpM\u001cTgw~\f";
        objectArray[57] = "\f=;\u000b\roXaaDuj\b-dR\u0019X_`>\rur\b2fN\u0015c\u001bi\u0004";
        objectArray[58] = "g\u000eaW\u00165{\u0017a\bj>j\u0012|\r\u0006\f;P'P[[c\u0016\"\u0011\u000b\"a\bx\u0010j";
        objectArray[59] = "{I(\u0003Y?y\u000bc\u0010%7y\u0013i=\u001ce'N\u0011\u0017H?|\rq\u0006[d\u001e";
        objectArray[60] = "{$g\u0007\u0003kk?l\u0013fev;f\n\u000b\u0019-%4\u001f_$.0i\u0015f";
        objectArray[61] = "\tQ[<}\u000fX\u0012\u0007-\u0003G7\u0013\u000f>f\u0017]NV#fk\b\u0015T9\u007f\u0001ULI9\u0003";
        objectArray[62] = "\bD(F-\u001f\u0018\u00026S\u0010\u0015\u0003D0U};\bF\u000fRy\u0005\b@\u0016P~\u0013eT9Dq\u0014\u0005C2\bvt";
        objectArray[63] = "P\u0001\u001dL[{\u0004]G\u0003#~T\u0011B\u0015OL\u0003\\\u001aM#fT\u000e@\tCwGU\"NR&HT\u001fMG{Bm";
        Object[] objectArray2 = objectArray;
        objectArray[64] = "l\u001fUDfUi]\u0006X\u0017Hlg\u0006MsO<\f\u000fCv\u001c";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Gamemode.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Gamemode.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Gamemode.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Gamemode.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Gamemode.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Gamemode.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Gamemode.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Gamemode.o(clazz3, string2, clazz2)) != null) {
                    Gamemode.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Gamemode.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Gamemode.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Gamemode.D(1752577092104505L, 0L);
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
        Method method = Gamemode.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Gamemode.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Gamemode.C(l, l2);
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
                clazz3 = Gamemode.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Gamemode.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Gamemode.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Gamemode.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Gamemode.D(1752577092104505L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Gamemode.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Gamemode.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Gamemode.D(1752577092104505L, 0L);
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
            if (c == 'e' || c == '\u00de' || c == 't' || c == 'x') {
                field = Gamemode.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'e' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Gamemode.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Gamemode.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Gamemode" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Gamemode.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Gamemode.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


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
import java.util.LinkedList;
import java.util.Map;
import java.util.OptionalDouble;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$289;
import org.rusherhack.client.impl.Timer;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl2
extends TextHudElement {
    private double method39;
    private final EnumSetting<Rusherhack$289> field564;
    private final LinkedList<Double> field20;
    private final NumberSetting<Double> field216;
    private final BooleanSetting string14;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    /*
     * Exception decompiling
     */
    @Override
    public String getText() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke51(EventPlayerUpdate object) {
        double d;
        block13: {
            Object object2;
            block14: {
                Object object3;
                Setting[] settingArray;
                Object object4;
                block12: {
                    long l = e ^ 0x37ED5D87E92AL;
                    TextHudElementImpl2 c_09F2E8 = object4;
                    object4 = object;
                    object = c_09F2E8;
                    d = PlayerUtils.getCurrentSpeed() * (double)Timer.invoke99 * 20.0;
                    settingArray = ResizeableHudElementImpl3.invoke62();
                    Object object5 = object;
                    object3 = object5;
                    ((TextHudElementImpl2)object5).field20.add(d);
                    try {
                        try {
                            while (true) {
                                if (!((double)((TextHudElementImpl2)object3).field20.size() > (Double)((TextHudElementImpl2)object).field216.getValue() * 20.0)) break;
                                Object object6 = object;
                                object3 = object6;
                                ((TextHudElementImpl2)object6).field20.removeFirst();
                                if (settingArray == null) {
                                    continue;
                                }
                                break block12;
                                break;
                            }
                        }
                        catch (MatchException matchException) {
                            throw TextHudElementImpl2.a(matchException);
                        }
                    }
                    catch (MatchException matchException) {
                        throw TextHudElementImpl2.a(matchException);
                    }
                    try {
                        object2 = object;
                        if (settingArray != null) break block13;
                        object3 = ((TextHudElementImpl2)object2).string14.getValue();
                    }
                    catch (MatchException matchException) {
                        throw TextHudElementImpl2.a(matchException);
                    }
                }
                try {
                    if (!((Boolean)object3).booleanValue()) break block14;
                    object2 = object;
                    if (settingArray != null) break block13;
                }
                catch (MatchException matchException) {
                    throw TextHudElementImpl2.a(matchException);
                }
                object4 = ((TextHudElementImpl2)object2).field20.stream().mapToDouble(Number::doubleValue).average();
                if (((OptionalDouble)object4).isPresent()) {
                    d = ((OptionalDouble)object4).getAsDouble();
                }
            }
            object2 = object;
        }
        ((TextHudElementImpl2)object2).method39 = d;
    }

    public TextHudElementImpl2() {
        ;
        long l = e ^ 0x4921A9A32FB5L;
        long unused0 = 0x3BF1B6F19409D1BBL ^ l;
        TextHudElementImpl2 c_09F2E8 = this;
        long unused1 = 0x5CBFF1C6CA314F9EL ^ l;
        TextHudElementImpl2 c_09F2E82 = this;
        long unused2 = 0x4903ED4C7A08702EL ^ l;
        this.field564 = new EnumSetting<Rusherhack$289>("q+]=I<Y#Y H", Rusherhack$289.BPS);
        TextHudElementImpl2 c_09F2E83 = this;
        long unused3 = 0x6830FA2E79C89847L ^ l;
        c_09F2E82.string14 = new BooleanSetting(Pair.$("h>L:H/L"), (2 & 5) != 0);
        TextHudElementImpl2 c_09F2E84 = this;
        long unused4 = 0x75098C729F5202B7L ^ l;
        this.field216 = new NumberSetting<Double>(Scrollbar.$("Time"), 2.0, 0.5, 10.0);
        TextHudElementImpl2 c_09F2E85 = this;
        this.field20 = new LinkedList();
        c_09F2E8.method39 = 0.0;
        c_09F2E8.setDescription(Pair.$("The player's current speed"));
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[5 >> 3] = this.field216;
        c_09F2E8.string14.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[2 & 5] = this.field564;
        settingArray2[5 >> 2] = this.string14;
        TextHudElementImpl2.e("\u00c8", (Object)this, (Object)settingArray2, (long)2523170448481983452L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static String e(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x8FB;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl2", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            TextHudElementImpl2.o[n2] = TextHudElementImpl2.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl2.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 28;
            case 1 -> 52;
            case 2 -> 17;
            case 3 -> 36;
            case 4 -> 53;
            case 5 -> 29;
            case 6 -> 49;
            case 7 -> 25;
            case 8 -> 31;
            case 9 -> 62;
            case 10 -> 60;
            case 11 -> 33;
            case 12 -> 59;
            case 13 -> 11;
            case 14 -> 6;
            case 15 -> 2;
            case 16 -> 12;
            case 17 -> 15;
            case 18 -> 38;
            case 19 -> 20;
            case 20 -> 56;
            case 21 -> 0;
            case 22 -> 19;
            case 23 -> 30;
            case 24 -> 50;
            case 25 -> 63;
            case 26 -> 37;
            case 27 -> 26;
            case 28 -> 22;
            case 29 -> 7;
            case 30 -> 34;
            case 31 -> 5;
            case 32 -> 55;
            case 33 -> 48;
            case 34 -> 32;
            case 35 -> 10;
            case 36 -> 3;
            case 37 -> 44;
            case 38 -> 8;
            case 39 -> 21;
            case 40 -> 46;
            case 41 -> 4;
            case 42 -> 43;
            case 43 -> 27;
            case 44 -> 58;
            case 45 -> 13;
            case 46 -> 40;
            case 47 -> 39;
            case 48 -> 45;
            case 49 -> 61;
            case 50 -> 47;
            case 51 -> 41;
            case 52 -> 57;
            case 53 -> 24;
            case 54 -> 1;
            case 55 -> 42;
            case 56 -> 14;
            case 57 -> 54;
            case 58 -> 9;
            case 59 -> 18;
            case 60 -> 35;
            case 61 -> 16;
            case 62 -> 51;
            default -> 23;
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
        TextHudElementImpl2.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = ".)J\u0019\u0013{%&[Vyx1*P\u001d";
        objectArray[1] = Double.TYPE;
        TextHudElementImpl2.u[1] = "java/lang/Double";
        objectArray[2] = "V\u0001_0\u0010+J\u001b]l\n?Z\u0018\u0016}\u000e7\\\u001dL0\u000b3I\u001f\u0016\u04cb";
        objectArray[3] = "we9_\u001d3im#\u0010\u007f/so*Z\u007f/np";
        objectArray[4] = "\u000f6&zh`\u0004975\tn\u000f23o";
        objectArray[5] = "b#GN\u0013'|+]\u0001r\"|+^A\\>L-DMQ7";
        objectArray[6] = "\u0017|\u0005*\u0001t\u000bf\u0007v\u001b`\u001beLg\u001cs\u001d \u0011a\u0007u\u0011`\u0005* d\fz\u000bj\u0014";
        objectArray[7] = Boolean.TYPE;
        TextHudElementImpl2.u[7] = "java/lang/Boolean";
        objectArray[8] = Integer.TYPE;
        TextHudElementImpl2.u[8] = "java/lang/Integer";
        objectArray[9] = "Q[\u007f>PNMA}bJZ]B6sNR[Gl>KVNE6\u0561";
        objectArray[10] = Float.TYPE;
        TextHudElementImpl2.u[10] = "java/lang/Float";
        objectArray[11] = "\u0013m(u\u00049\u0018b9:g4\ro6QR6\u001c|*}E;";
        objectArray[12] = "\u0016>uW8e\b6o\u0018ed\u000e:b[8C\b-fW{";
        objectArray[13] = "\f\u0007\u00048kn\u0010\u001d\u0006dqz\u0000\u001eMuvi\u0006[\u0010smo\n\u001b\u00048[t\f\u0019\u0006wwH\u0006\u0001\u0017\u007fw|";
        objectArray[14] = "]zu\"9\u0016Cromq\u0016Yxw*x\r\u0019Ol\u0007x\u0016Uwf\u0005b\rToj,y";
        objectArray[15] = "5u\u001b^\u001a~+}\u0001\u0011G\u007f-q\fR\u001aO0a\u000fSQX+f\b^Y";
        objectArray[16] = "W\u00069Cz\u007f\\\t(\f\u0016|R\u000b*C:";
        objectArray[17] = "GyG\u001cl\f[cE@v\u0018K`\u000eQq\u000bM%SWj\rAeG\u001cP\fEiE@M\u001c\\\u007fI\\y";
        objectArray[18] = "\u001fUfP\u0004\u000e\u0003Od\f\u001e\u001a\u0013L/\u001d\u001a\u0012\u0015IuP\u0017\u000b\u0019\tt\n\u001f\u0017\u0003\tQ\u0012\u0017\u0002\u0015UT\n\u001f\u0017\u0003";
        objectArray[19] = "t0!K,\u0004h*#\u00176\u0010x)h\u00062\u0018~,2K7\u001ck.h\u0440";
        objectArray[20] = "B\u000f_\u001b-Zk6C\u0001/\u0006q\"S\u0002d\u0017v1UG9\u0011m7Y\u0007-ZJ&D\u001d#\u001a~x";
        objectArray[21] = "z\u0017ph<jf\rr4&~v\u000e9%!mpKd#:k|\u000bph\u000bq`\bD#:k|\u000bp";
        objectArray[22] = ";gO2)L'}Mn3X7~\u0006\u007f4K1;]h2U';e}/Q\u0001aAp(";
        objectArray[23] = "yy;\u001dTeec9ANqu`rPJyse(\u001dO}fgr\u0409";
        objectArray[24] = "Bd8r6J^~:.,^N}q?+MH8*(-S^8\u000f=-M";
        objectArray[25] = "\u0015\u000e6\nlp\u001e\u0001'E\u0011h\r\u0006.\f";
        objectArray[26] = "u\u001d\u0001\u000142\\$\u001d\u001b6nF0\r\u0018}\u007fA#\u000b] yZ%\u0007\u001d42}4\u001a\u0007:rIj";
        objectArray[27] = Void.TYPE;
        TextHudElementImpl2.u[27] = "java/lang/Void";
        objectArray[28] = "O2\u0000+U\u0019S(\u0002wO\rC+IfK\u0005E.\u0013+F\u001cIn\u0001`F\u0018U2\u0002+O\u0019Dn/pC)L%\n`I\u0018";
        objectArray[29] = "p_\u001f\u0011}<lE\u001dMg(|FV\\`;z\u0003\u001eZn=j_\u001d\u0011F\u000fzL\fJ},\\B\u0016Yf.j_\u0019]c,";
        objectArray[30] = "K2!j\\Ub\u000b=p^\tx\u001f-s\u0015\u0018\u007f\f+6H\u001ed\n'v\\UC\u001b:lR\u0015wE";
        objectArray[31] = "7\"n\tw`+8lUmt;;'Di|=>}\tde1~|Sly+~fEop;$z\tVv*?eKgt*";
        objectArray[32] = "&v*<'T;%0#^\bF( :,Fvt+ =$&'/(<\u0014z,59^";
        objectArray[33] = "35\u007f;_\u001f6j79b\u0016c7\u001c \b$b';<\u0004\u0010t[$ \u0004\u001f4jwcXD\u000f9wcZ\u0003}c.0\u0018\u007f";
        objectArray[34] = "[\u00079|7.@\rb\u0017/~\\KjP?\u0017EJhfn(^\u000e{\u00172&\u0006]a.),]6";
        objectArray[35] = "e2C\u001f\u000b\u0017`m\u000b\u001d6\u00184 %\u0010R\n4\\@E\\Nb0\u0006\u001dL\u0019Y";
        objectArray[36] = "87X`b+g(@&\u001b\u0435\u0006qN|a5d/A~d";
        objectArray[37] = "\u0003\bGA43\n\u0015V\u001dU\u04ad:\u0018C\u001ao)F\u0015\u0002\u00018";
        objectArray[38] = "0!I\u0014)\b9<XHH\u0005\tc@X4\u00176g\nO*l6-AT3S2gVJH";
        objectArray[39] = "C\u007f/\u0002\f>\u0016{&Pa0\u001acC[-2\u000eq{Qa<M#&U\u000b8\u001fkf<\u000bo\u0001rf^\u0018j\u0003v\u001f";
        objectArray[40] = "\u000771aJt\u0001f,:wg\n`$l\u001ek3n$|\u001a\rQy':Mc\u0006{=|w";
        objectArray[41] = "vX`\u0001J%`[>N{/\u007fJeR{(dXr\u0001D3 K\u0003\u0003\u00054%\u000bm[\u0007+h7~B\u0014$'\be\u0006\u0007U";
        objectArray[42] = "\f_+x0G\u0005B:$Q\u038a5_/+ \u001c\nDk8";
        objectArray[43] = "56_n_\u000b.<\u0004\u0005UU+m\u0005hg[2z\f\u0005DN9v^:_\n*\u0007";
        objectArray[44] = "\u001dC9\\\"\\B\u001f+\u0019X@\u0013I!\u001c$W\u0004}-\u001b$[\u0018I;g;G\u0018F{Vh\u0004D\u001d@\u0005h\u0004FZ2_1W\u0004&";
        objectArray[45] = "0\u0013I}~G9\u000eX!\u001f\u01d3\t\u0005\u00003oM3\u0014X# ";
        objectArray[46] = "{h}1Trsmx+:t}kX(@a}qo\u000eBv}{\u0013(Fta(,3\u0002g\u0010";
        objectArray[47] = "Z\u00055\u001cMW\\BaC$\t>\u001eeMVG\u000eBnWG%^\u0011j_F\u0015\u0002\u001apN$";
        objectArray[48] = "w:FtlF~'W(\r\u0090N}X.gN46O&t";
        objectArray[49] = "7:Z=5q|-R.Yq`9[)4El&G+Y016\u0005l5vi&RW";
        objectArray[50] = "\u0017\u0014}\u001b\u007f\"I\u0006`\u001b\u0010rA\u001aO\u001b\\zQ\fb\r\u0010`P\tw_/{\u0014\u001a\u0006";
        objectArray[51] = "/BN\u001e!ndUF\rM}yH(Oq~,\u001fD\t)n{$\u0014\n*//JC\b0i\u0015";
        objectArray[52] = "t\u0002M7\u001a\u0006?\u0015E$v\u0007/\u0016F]K\u0002/Y\u00173\u0013\u00000\u0014+";
        objectArray[53] = "-&\u0013tH\u0013+w\u000e/u\u0014.r\u001fy2\u0004G*\u001csNP)}\u001ei\bj-&\u0013tH\u0013+w\u000e/u";
        objectArray[54] = "\b ,q;\u0016\u000b\"-pIS\u0007 \u0004l2C\u0010=0}(O\f\\(n)Z\blte3Kj>x?qT\u0018d!l3(";
        objectArray[55] = "f4b\u0017q\u001c-#j\u0004\u001d\u001d (i\u0014xfl64Cp\r92=\u0011\u001d";
        objectArray[56] = "\u0005.O\u0013\u0000g\f3^Oa\u0110<b\tRZ|A<^S\u001f";
        objectArray[57] = "\u0000<\u0002\u0004\u001e,\u00139\u0000\u0000g'\u0014k\n\u0004\b#j=\u0002\u0016\u001c!Uc\u0010\u000b\u001cN";
        objectArray[58] = "F\u00118I\u0014nOL&O(Xqs_\u001f\u0011u\u0010\u0014#\u0016Lk\u0016";
        objectArray[59] = "'cIdEF.>Wby]26O;\u0010^HgP<D\u0006&?R#\t:";
        objectArray[60] = ")n=\u001b\u0018Mw| \u001bw\u0013iD<\r\f\u001ft`F\\\t\u0015)&(\u000b\u000b\u000fo\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[61] = "\"\u000fxBvo+\fw\u001fM\u0295N\u0006j\u001c-,\u007fU)@v\u0017";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl2.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl2.q[n] = clazz = Class.forName(u[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = TextHudElementImpl2.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl2.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl2.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl2.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl2.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl2.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl2.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl2.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl2.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl2.T(316828696883883L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = TextHudElementImpl2.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl2.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl2.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElementImpl2.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl2.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl2.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl2.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl2.T(316828696883883L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl2.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl2.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl2.T(316828696883883L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e7' || c == '\u00c9' || c == 'x' || c == 'q') {
                field = TextHudElementImpl2.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e7' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl2.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextHudElementImpl2.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl2.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
}


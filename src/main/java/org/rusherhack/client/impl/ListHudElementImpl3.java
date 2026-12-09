/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ListHudElement$ListItem$4;
import org.rusherhack.client.impl.ListHudElementImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$252;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ListHudElementImpl3
extends ListHudElement {
    private final ColorSetting string157;
    private final ColorSetting field638;
    private final EnumSetting<Rusherhack$252> invoke37;
    private final BooleanSetting field611;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void tick() {

    }
    public ListHudElementImpl3() {
        super("BindList");
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = e ^ 0x8504FDEA2ACL;
                    boolean bl2 = ListHudElementImpl4.invoke129();
                    ListHudElementImpl3 c_94A121 = this;
                    long unused0 = 0xA93EA8F26CB47BBL ^ l;
                    long unused1 = 0x4FC4CF9C2FB65E71L ^ l;
                    ListHudElementImpl3 c_94A1212 = this;
                    long unused2 = 0x3A33EB136923135EL ^ l;
                    this.string157 = new ColorSetting("Enabled", Color.GREEN);
                    ListHudElementImpl3 c_94A1213 = this;
                    long unused3 = 0x7FF63A69A8EFD2EAL ^ l;
                    c_94A1212.field638 = new ColorSetting("Disabled", Color.RED);
                    ListHudElementImpl3 c_94A1214 = this;
                    long unused4 = 0x144A0DD9EC114BF9L ^ l;
                    this.field611 = new BooleanSetting("ShowHidden", (4 ^ 5) != 0);
                    ListHudElementImpl3 c_94A1215 = this;
                    long unused5 = 0x56FA76977FA521CCL ^ l;
                    this.invoke37 = new EnumSetting<Rusherhack$252>("Filter", Rusherhack$252.NONE);
                    c_94A121.setDescription(BindManagerBase.$("Lists all of the registered keybinds"));
                    c_94A121.color.setHidden((2 ^ 3) != 0);
                    this.colorMode.setHidden((5 >> 2) != 0);
                    Setting[] settingArray = new Setting[4];
                    settingArray[3 ^ 3] = this.string157;
                    settingArray[4 ^ 5] = this.field638;
                    settingArray[2] = this.field611;
                    settingArray[3] = this.invoke37;
                    ListHudElementImpl3.e("r", (Object)c_94A121, (Object)settingArray, (long)-5415823080286884648L, (long)l);
                    boolean bl3 = bl2;
                    try {
                        try {
                            if (bl3) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (MatchException matchException) {
                            throw ListHudElementImpl3.a(matchException);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw ListHudElementImpl3.a(matchException);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    /*
     * Exception decompiling
     */
    private boolean string88(ToggleableModule var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[TRYBLOCK]], but top level block is 13[SWITCH]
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x63CA;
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
                throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl3", exception);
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
            ListHudElementImpl3.o[n2] = ListHudElementImpl3.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListHudElementImpl3.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl3" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 4;
            case 1 -> 24;
            case 2 -> 7;
            case 3 -> 2;
            case 4 -> 15;
            case 5 -> 5;
            case 6 -> 43;
            case 7 -> 8;
            case 8 -> 30;
            case 9 -> 45;
            case 10 -> 12;
            case 11 -> 39;
            case 12 -> 31;
            case 13 -> 60;
            case 14 -> 49;
            case 15 -> 35;
            case 16 -> 62;
            case 17 -> 38;
            case 18 -> 42;
            case 19 -> 27;
            case 20 -> 22;
            case 21 -> 21;
            case 22 -> 18;
            case 23 -> 37;
            case 24 -> 56;
            case 25 -> 59;
            case 26 -> 41;
            case 27 -> 63;
            case 28 -> 10;
            case 29 -> 58;
            case 30 -> 34;
            case 31 -> 32;
            case 32 -> 11;
            case 33 -> 20;
            case 34 -> 3;
            case 35 -> 14;
            case 36 -> 0;
            case 37 -> 29;
            case 38 -> 23;
            case 39 -> 13;
            case 40 -> 33;
            case 41 -> 55;
            case 42 -> 54;
            case 43 -> 6;
            case 44 -> 1;
            case 45 -> 40;
            case 46 -> 51;
            case 47 -> 53;
            case 48 -> 50;
            case 49 -> 17;
            case 50 -> 19;
            case 51 -> 28;
            case 52 -> 48;
            case 53 -> 26;
            case 54 -> 61;
            case 55 -> 46;
            case 56 -> 57;
            case 57 -> 44;
            case 58 -> 25;
            case 59 -> 47;
            case 60 -> 52;
            case 61 -> 36;
            case 62 -> 9;
            default -> 16;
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
        ListHudElementImpl3.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "M\u000f_n)PQ\u0015]23DA\u0016\u0016#7LG\u0013Ln:UKS^%:QW\u000f]n3PFSt)(Qj\b\\\u00057@O\u0018V4";
        objectArray[1] = "Nbt@*5Rxv\u001c0!B{=\r4)D~g@90H>u\u000b94Tbv@05E>_\u0007+4iew+4%Lu}\u001a|\fHcg',%L";
        objectArray[2] = Void.TYPE;
        ListHudElementImpl3.u[2] = "java/lang/Void";
        objectArray[3] = "\u007f\u001b\u001d\u0002\u007fcc\u0001\u001f^ews\u0002TOa\u007fu\u0007\u000e\u0002d{`\u0005T\u04dc";
        objectArray[4] = "_-G\u000f\u0010DT\"V@sIA/Y+FKP<E\u0007QF";
        objectArray[5] = "n\u0017FIq\u0017r\rD\u0015k\u0003b\u000e\u000f\u0004o\u000bd\u000bUIj\u000fq\t\u000f\u045a";
        objectArray[6] = "J\nbb]1V\u0010`>G%F\u0013+/C-@\u0016qbN4LVc)N0P\n`bB+A\ri)\u0001\u0010J\u001fb J%G\u0014`\u0001@ P\u0014`";
        objectArray[7] = "\u000f&\u001cA/L\u0011.\u0006\u000eMP\u00163";
        objectArray[8] = "x\u0010\u0007zW[s\u001f\u001656Ux\u0014\u0012o";
        objectArray[9] = Boolean.TYPE;
        ListHudElementImpl3.u[9] = "java/lang/Boolean";
        objectArray[10] = "\u0013Sr~\u007fL\u000fIp\"eX\u001fJ;3bK\u0019\u000fw9c]Rc|>it\u001dOt7hK>@f5";
        objectArray[11] = "\u007fTj9Q>{Ij(L>8F%?K\"bI(bP5|E'8LyYB.)\\#$o&&Z4bm%<";
        objectArray[12] = "2\u0013o/\"g6\u000eo>?gu\u0001 )8{/\u000e-t#l1\u0002\".? \u0014\u0005+?/z\b\u00025";
        objectArray[13] = "\u0001=Fvvt\u0005 FgktF/\tplh\u001c \u0004-w\u007f\u0002,\u000bwk3'+\u0002f{i!=\rqyi\u0007;";
        objectArray[14] = "%i\u000e\u0015Zg;a\u0014Z=f*z\u0019\u0000\u001b`";
        objectArray[15] = "MD\u0001w\u001exQ^\u0003+\u0004lA]H:\u0000dGX\u0012w\u0005`RZH\u0157";
        objectArray[16] = "RqN\u0007`|LyTH\u0003hH4}\b:{A";
        objectArray[17] = "M_`\u0006A:QEbZ[.AF)K_&GCs\u0006\u046c";
        objectArray[18] = "\\>1*\u0015e@$3v\u000fqP'xg\u000byV\"\"*\u000e}C x\u0104";
        objectArray[19] = ")H\u0018\bHm5R\u001aTRy%QQEVq#T\u000b\b[h/\u0014\u0019C[l3H\u001a\bWw\"O\u0013C\u0014U)^\nJ_['N\u001aAUj?";
        objectArray[20] = "\u0007AEeuA\u001b[G9oU\u000bX\f(hF\r\u001dQ.s@\u0001]EeE[\u0007_G*ig\rGV\"iS";
        objectArray[21] = "\u0016\u0015\u0001\u00059G\n\u000f\u0003Y#S\u001a\fHH$@\u001cI\u0015N?F\u0010\t\u0001\u0005\u0018W\r\u0013\u000fE,";
        objectArray[22] = "\u000e\u000bmsvr\u0012\u0011o/lf\u0002\u0012$>hn\u0004\u0017~sew\bWl8es\u0014\u000bosih\u0005\ff8*J\u000e\u001d\u007f1a";
        objectArray[23] = "1B\u0002\rWF:M\u0013B;E4O\u0011\r\u0017";
        objectArray[24] = "\u00171RnO*\u000b+P2U>\u001b(\u001b#R-\u001dmF%I+\u0011-Rnx1\r.f%I+\u0011-R";
        objectArray[25] = "{\u0019`Pq\tg\u0003b\fk\u001dw\u0000)\u001do\u0015q\u0005sPj\u0011d\u0007)\u0399";
        objectArray[26] = Integer.TYPE;
        ListHudElementImpl3.u[26] = "java/lang/Integer";
        objectArray[27] = "\u00184.\nLb\u0004.,VVv\u0014-gGR~\u0012(=\n_g\u001eh:AJc\u001e(.\n}x\u001b);w[c\u0003/'C";
        objectArray[28] = "lQqOJ\u0010pKs\u0013P\u0004`H8\u0002T\ffMbOY\u0015j\rp\u0004Y\u0011vQsOP\u0010g\r^\u0014\\ oF{\u0004V\u0011";
        objectArray[29] = ">,{\u000b*\u00135#jDW\u000b&$c\r";
        objectArray[30] = "\u0006C\f\u0010\u0004Z\u001aY\u000eL\u001eN\nZE]\u0019]\f\u001f\r[\u0017[\u001cC\u000e\u0010?i\fP\u001fK\u0004J*^\u0005X\u001fH\u001cC\n\\\u001aJ";
        objectArray[31] = "UcNvC\u0013|ZRlAOfNBo\n^a]D*WXz[HjC\u0013]JUpMSi\u0014";
        objectArray[32] = "W|\u001e<O_JiF\u001e\u000eRRo";
        objectArray[33] = "ghDP\u000e;{rF\f\u0014/kq\r\u001d\u0013<m4F\b\u0019 |4P\u000b\u001e=khJ\u001c\u0019`[oA\r\u001f<axF\f>/{\u007f";
        objectArray[34] = "E;)\u000fO9V*q]%{I=TSIlI'\u0014\fXcV*oJOz\u0019AuH\u0018=NxfY@o$";
        objectArray[35] = "%*;\u000f\u0016\\`!mBzO\u001f{=\u0014FG{=fN\u0018&$zmB\u001bBb!7\u001cz";
        objectArray[36] = "e\u0012@\\B\u000e$A\u0000Rr\u03c8Y\u0014HS\u001b\u00072TAU\u0015";
        objectArray[37] = "{\n`iL\u0013.J6v.E)L\u001amHF\u001e]?mUV>AP3H\u001b&\u0000j<GF 0";
        objectArray[38] = "4\f\u0018)l\u000b0YC`V]7O'p2O73G#+I3SFp$[Z";
        objectArray[39] = "\u000bnLk,\u0010^t\u0003lHJG{\u0007z4LA\u0016L#qLFn\u0004,qU;";
        objectArray[40] = "R8F2/TW`S2EIVtD\u0002{\u0015F\u007fQbzFIm8";
        objectArray[41] = "lp\u001a&\tW=8I%u\u0224\u0006tZ&\u0007_}2M?H4";
        objectArray[42] = "je\u001dStE{m@V\u0005}MRj+eJ0lVUtBmi";
        objectArray[43] = "}B\u0001S\u0001j,\nRP}\u051f\u0017FAS\u000fbl\u0000VJ@\t";
        objectArray[44] = "JIQD!b\u0015LYDA1B\u0010EF(={\u001eEV,[\u001b\nBY* ]\u001d[\u0016A";
        objectArray[45] = "\u0000P*\u0015*#U\u0010|\nH6?\t!\u0014s*G\u0001tAy\u001a\\Q~KxbT\u0004+AH";
        objectArray[46] = "q|\u000eM\u0001\f0}M@x\u000f0{\r@\u0004\t6\u0016\u001e\u0015\u0006^&m\u001bM\u0013^L";
        objectArray[47] = "rs\u000fe/M'\"SdJ\u0012ufs9;}& M/#\u001d'sB=J";
        objectArray[48] = "\u001eIK2R\u0016\u001a\u001c\u0010{h\u01cbpHWa\u001aD\u000b\u000e@xU/I\u0017\u001b`\u0014CK\u001cW>h";
        objectArray[49] = "IL)\u0015\u001c=\u0012Nn\u001d}:@\u001d1\u000b\u0001-W)=\f\u0001!K\u001d+p\u0019\"\u0012K9\tL\"\u0017\u0017PI\u001cqO\u000e<K\u0017=\u0011r";
        objectArray[50] = "}s\u0019\u00031D\"y\u001fye\u001e{uY<i\u0015r\u0012L\u000bcHg)@\u001e5\u0019";
        objectArray[51] = "ETWB9\u0015@\fBBS\u000eE\u0013o\u001f#\u0012,VT\u0011!\u0005W\u0010C\bnn";
        objectArray[52] = "/8\"Q_2uhvJ\"\u04b7Dn<_Z?!4x\u0003\u001b^";
        objectArray[53] = "er-mue}~irJUZ\u000f\u001bMJ\u007f09045g<}/";
        objectArray[54] = ">e4\u0011\u001cU2pb@d\u0015<k\u0019A\b\u0002<qY\u001e\u0019\r#|\"X\u000e\u0014l\u00176R\t_),:G_\u000eQ";
        objectArray[55] = "hN%\u0015\u001eTpBa\n!q@2^\u0016\u0011PkA!\u000e\u001d\u0014t";
        objectArray[56] = "\b\u0007v\u000eUbM\f C9\u05932\f0B\u0004r\u000b\u001f!\u001aV";
        objectArray[57] = "q[L)Cou\u000e\u0017`y\u0557\u001fZPz\u000b=d\u001cGcDV";
        objectArray[58] = "w!>)\u000fy(+8SY(y@=9Tti<y=Bz\u0015yebR8y{n.\fD";
        objectArray[59] = "`!FP\u0015F3b\\\tucH\u001br/)(`!FP\u0015F3b\\\t";
        objectArray[60] = "{[-M?'>P{\u0000S\u0524APk\u0001n7xCzY<";
        objectArray[61] = "\u0012@frL0WK0? \u050e(G1<F6ENa`Z";
        objectArray[62] = "xy=D>\u00029x~IG\t)\u007fD\u001e}\u001d>z$\u001f.\u0012,\u0013z]$\u0012.h<J=]E";
        objectArray[63] = "/ \u0015\u0003b\\p*\u0013y6\u0006)&Uy<\u001bp|E@/\n(.";
        objectArray[64] = "KZ\u001ez\u0013\u0010\u0014_\u0016zsWM\u0000\u0013x4G$Z\u0013v\u0001B_\u001c\u0004oN)KZ\u001ez\u0013\u0010\u0014_\u0016zs";
        objectArray[65] = "P\u0011-\u0003JAY\u001f$\u001e/\u0003_\u001f\u000e\u0017T\u0013H\u0002:\u0006N\u001fTc!AKC\u0002\u001b)\u0014\u001eI2Z#KM\u0004^X(\u0007\u0013x";
        objectArray[66] = "]o[?)EAbZ#\u0018IHJ\u001b/gN38\u001c%jCH~\u000b<%(";
        objectArray[67] = "1+,+:pt zfV\u03db\u000b}i$?q`=`\"1\n5<s(=qs+jgV";
        objectArray[68] = "c~(\u000fM\u0017&u~B!\u019bY{f\u0013\u0010\u0015bwsEA";
        objectArray[69] = "c4\fgUSl;Qae\u00061.=;_\u0014';]:\f\u001b5R\u0003?\u0018\u001252\u0002l\u0017\u0000\\";
        objectArray[70] = "d.\u000470O$'\u00029KE#\u000b\u001d1$@5;z`6G*<\u0001&!^eW";
        objectArray[71] = "p\u0013#)M|\u007f\u001c~/}+)\th:&+3u\"3L>+Nw)\u00039O";
        objectArray[72] = "\u0011Z<8<-P[\u007f5E5AU\"\"(O\u0012\n8',/\u0013Y75EqQS77>7FJx\\";
        objectArray[73] = "\u0011)\u00120z_KyF+\u0007\u03fbz\u007fJ<nN\u0016%\u001ahu";
        objectArray[74] = "iu\u00180\u001a.ux\u0019,+,j`i W.h{X8+/|e\u001b)E|?\u007fBI";
        objectArray[75] = "Gj.gj\u007fVbsb\u001bf]wuyre'z*.tj\u001c`t~|\u0001";
        objectArray[76] = "w'+h`1~/8d\u0005o\u0011.z~>si&/+4Crv%!5;z#p+\u0005";
        Object[] objectArray2 = objectArray;
        objectArray[77] = "n\u0016\u001cI\u007f(1\u001c\u001a3/xp2KV*xv\f&\u000e*lh\u000eDO+/ew";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElementImpl3.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElementImpl3.q[n] = clazz = Class.forName(u[n]);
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
        Field field = ListHudElementImpl3.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElementImpl3.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ListHudElementImpl3.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElementImpl3.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElementImpl3.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElementImpl3.w(clazz3, string2, clazz2)) != null) {
                    ListHudElementImpl3.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElementImpl3.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElementImpl3.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElementImpl3.T(617414468209750L, 0L);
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
        Method method = ListHudElementImpl3.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElementImpl3.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ListHudElementImpl3.S(l, l2);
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
                clazz3 = ListHudElementImpl3.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElementImpl3.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElementImpl3.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElementImpl3.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElementImpl3.T(617414468209750L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElementImpl3.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElementImpl3.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElementImpl3.T(617414468209750L, 0L);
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
            if (c == '\u00d8' || c == '\u00cd' || c == '\u00a5' || c == 'b') {
                field = ListHudElementImpl3.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElementImpl3.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListHudElementImpl3.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElementImpl3.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListHudElementImpl3.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


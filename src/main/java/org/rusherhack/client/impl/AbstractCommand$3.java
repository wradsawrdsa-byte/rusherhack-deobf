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
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.JsonConfigurationImpl2;
import org.rusherhack.client.impl.Config;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AbstractCommand$3
extends AbstractCommand {
    private final JsonConfigurationImpl2 field340;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] g;
    private static final String[] h;

    @CommandExecutor(subCommand={"clear"})
    private String field289() {
        long l = a ^ 0x30208F77BC6CL;
        long unused0 = 0x256E4D03AD3B4870L ^ l;
        this.field340.string70().clear();
        RusherhackImpl49.field381.invoke69().saveConfig(this.field340);
        return RusherhackImpl38.U("Cleared list of global configs");
    }

    @CommandExecutor(subCommand={"remove", "rm", "del", "delete"})
    @CommandExecutor$Argument(value={"feature", "setting"})
    private String string107(IFeature iFeature, Optional<Setting<?>> object) {
        long l;
        block20: {
            block19: {
                boolean bl;
                Setting[] settingArray;
                block15: {
                    block16: {
                        block18: {
                            block17: {
                                l = a ^ 0x499EFFF876A2L;
                                settingArray = Rusherhack$6.invoke63();
                                AbstractCommand$3 c_2C10F0 = object2;
                                Object object2 = object;
                                object = c_2C10F0;
                                try {
                                    boolean bl2;
                                    try {
                                        try {
                                            try {
                                                bl = ((Optional)object2).isPresent();
                                                if (settingArray == null) break block15;
                                                if (bl) {
                                                }
                                                break block16;
                                            }
                                            catch (class_151 class_1512) {
                                                throw AbstractCommand$3.a(class_1512);
                                            }
                                            bl2 = ((AbstractCommand$3)object).field340.field88((IReferenceable)((Optional)object2).get());
                                            if (settingArray == null) break block17;
                                        }
                                        catch (class_151 class_1513) {
                                            throw AbstractCommand$3.a(class_1513);
                                        }
                                        if (bl2) {
                                        }
                                        break block18;
                                    }
                                    catch (class_151 class_1514) {
                                        throw AbstractCommand$3.a(class_1514);
                                    }
                                    bl2 = RusherhackImpl49.field381.invoke69().saveConfig(((AbstractCommand$3)object).field340);
                                }
                                catch (class_151 class_1515) {
                                    throw AbstractCommand$3.a(class_1515);
                                }
                            }
                            long unused0 = 0x24DC0A3593F6A99BL ^ l;
                            Object[] objectArray = new Object[4 ^ 5];
                            objectArray[3 >> 2] = ((Setting)((Optional)object2).get()).getReferenceKey();
                            return AbstractCommand$3.b("\u00e0", "\u0015\u0014G\u0012\u0013DKHMF\u001fG\u001fO", (Object)objectArray, (long)6256632757175679941L, (long)l);
                        }
                        long unused1 = 0x3A526BF9F4D8044BL ^ l;
                        Object[] objectArray = new Object[2 ^ 3];
                        objectArray[2 & 5] = ((Setting)((Optional)object2).get()).getReferenceKey();
                        throw new CommandException((String)((Object)AbstractCommand$3.b("\u00e0", RusherhackImpl38.U("<enc:36bcae97>"), (Object)objectArray, (long)6256632757175679941L, (long)l)));
                    }
                    bl = ((AbstractCommand$3)object).field340.field88(iFeature);
                }
                try {
                    try {
                        if (settingArray == null) break block19;
                        if (bl) {
                        }
                        break block20;
                    }
                    catch (class_151 class_1516) {
                        throw AbstractCommand$3.a(class_1516);
                    }
                    bl = RusherhackImpl49.field381.invoke69().saveConfig(((AbstractCommand$3)object).field340);
                }
                catch (class_151 class_1517) {
                    throw AbstractCommand$3.a(class_1517);
                }
            }
            long unused2 = 0x5956C2659CF0A5F3L ^ l;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[3 ^ 3] = iFeature.getReferenceKey();
            return AbstractCommand$3.b("\u00e0", "\u0015\u0014G\u0012\u0013GMG\u0018I\u0019A\u001aO", (Object)objectArray, (long)6256632757175679941L, (long)l);
        }
        long unused3 = 0x6E45E87743E5F4EEL ^ l;
        throw new CommandException(RusherhackImpl38.U("<enc:3030a20>"));
    }

    public AbstractCommand$3(Config module_A8B988, String string, String object) {
        long l = a ^ 0x2CEF9BB60C59L;
        AbstractCommand$3 c_2C10F0 = object2;
        Object object2 = object;
        object = c_2C10F0;
        ((AbstractCommand$3)object).field340 = RusherhackImpl49.field381.invoke69().string57();
    }

    @CommandExecutor(subCommand={"list"})
    private String field608() {
        StringJoiner stringJoiner;
        block4: {
            long l = a ^ 0x44AA123FCEF0L;
            AbstractCommand$3 c_2C10F0 = iterator;
            StringJoiner stringJoiner2 = new StringJoiner("{");
            Iterator iterator = c_2C10F0.field340.string70();
            Setting[] settingArray = Rusherhack$6.invoke63();
            int n = 4 ^ 5;
            Iterator iterator2 = iterator = ((HashMap)((Object)iterator)).keySet().iterator();
            while (true) {
                if (!iterator2.hasNext()) break;
                String string = (String)iterator.next();
                try {
                    int n2 = n++;
                    long unused0 = 0x62532ADFDB9896E8L ^ l;
                    stringJoiner = stringJoiner2.add(n2 + ". " + string);
                    if (settingArray != null) {
                        iterator2 = iterator;
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw AbstractCommand$3.a(class_1512);
                }
            }
            stringJoiner = stringJoiner2;
        }
        return stringJoiner.toString();
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor$Argument(value={"feature", "setting"})
    private String invoke27(IFeature iFeature, Optional<Setting<?>> object) {
        long l;
        block18: {
            block17: {
                boolean bl;
                Setting[] settingArray;
                block15: {
                    block16: {
                        l = a ^ 0x2F7787D580C0L;
                        settingArray = Rusherhack$6.invoke63();
                        AbstractCommand$3 c_2C10F0 = object2;
                        Object object2 = object;
                        object = c_2C10F0;
                        try {
                            try {
                                try {
                                    try {
                                        bl = ((Optional)object2).isPresent();
                                        if (settingArray == null) break block15;
                                        if (bl) {
                                        }
                                        break block16;
                                    }
                                    catch (class_151 class_1512) {
                                        throw AbstractCommand$3.a(class_1512);
                                    }
                                    bl = ((AbstractCommand$3)object).field340.method41((IReferenceable)((Optional)object2).get());
                                    if (settingArray == null) break block15;
                                }
                                catch (class_151 class_1513) {
                                    throw AbstractCommand$3.a(class_1513);
                                }
                                if (bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1514) {
                                throw AbstractCommand$3.a(class_1514);
                            }
                            RusherhackImpl49.field381.invoke69().saveConfig(((AbstractCommand$3)object).field340);
                            long unused0 = 0x78B92AB6ED559248L ^ l;
                            Object[] objectArray = new Object[5 >> 2];
                            objectArray[5 >> 3] = ((Setting)((Optional)object2).get()).getReferenceKey();
                            return AbstractCommand$3.b("\u00e0", RusherhackImpl38.U("<enc:331d7260>"), (Object)objectArray, (long)-6866194210342924889L, (long)l);
                        }
                        catch (class_151 class_1515) {
                            throw AbstractCommand$3.a(class_1515);
                        }
                    }
                    bl = ((AbstractCommand$3)object).field340.method41(iFeature);
                }
                try {
                    try {
                        if (settingArray == null) break block17;
                        if (bl) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1516) {
                        throw AbstractCommand$3.a(class_1516);
                    }
                    bl = RusherhackImpl49.field381.invoke69().saveConfig(((AbstractCommand$3)object).field340);
                }
                catch (class_151 class_1517) {
                    throw AbstractCommand$3.a(class_1517);
                }
            }
            long unused1 = 0x7DD4942B420BC65DL ^ l;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[5 >> 3] = iFeature.getReferenceKey();
            return AbstractCommand$3.b("\u00e0", "\u0015\u0014G\u0012\u0013G\u0019I\u001f\u0013HI\u001bO", (Object)objectArray, (long)-6866194210342924889L, (long)l);
        }
        long unused2 = 0x3F55958949C44D51L ^ l;
        throw new CommandException(RusherhackImpl38.U("<enc:1065f09>"));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5DD0;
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
                throw new RuntimeException("org/rusherhack/client/impl/AbstractCommand$3", exception);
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
            AbstractCommand$3.c[n2] = AbstractCommand$3.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AbstractCommand$3.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AbstractCommand$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 60;
            case 2 -> 53;
            case 3 -> 15;
            case 4 -> 47;
            case 5 -> 5;
            case 6 -> 25;
            case 7 -> 0;
            case 8 -> 2;
            case 9 -> 13;
            case 10 -> 17;
            case 11 -> 58;
            case 12 -> 34;
            case 13 -> 40;
            case 14 -> 42;
            case 15 -> 7;
            case 16 -> 41;
            case 17 -> 55;
            case 18 -> 38;
            case 19 -> 20;
            case 20 -> 23;
            case 21 -> 32;
            case 22 -> 43;
            case 23 -> 54;
            case 24 -> 57;
            case 25 -> 62;
            case 26 -> 52;
            case 27 -> 21;
            case 28 -> 63;
            case 29 -> 56;
            case 30 -> 6;
            case 31 -> 8;
            case 32 -> 28;
            case 33 -> 36;
            case 34 -> 12;
            case 35 -> 27;
            case 36 -> 48;
            case 37 -> 29;
            case 38 -> 4;
            case 39 -> 49;
            case 40 -> 59;
            case 41 -> 16;
            case 42 -> 61;
            case 43 -> 31;
            case 44 -> 10;
            case 45 -> 44;
            case 46 -> 51;
            case 47 -> 11;
            case 48 -> 26;
            case 49 -> 50;
            case 50 -> 37;
            case 51 -> 9;
            case 52 -> 45;
            case 53 -> 14;
            case 54 -> 24;
            case 55 -> 33;
            case 56 -> 39;
            case 57 -> 22;
            case 58 -> 19;
            case 59 -> 35;
            case 60 -> 30;
            case 61 -> 1;
            case 62 -> 46;
            default -> 18;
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
        AbstractCommand$3.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "UQ1\u0003c@IK3_yTYHxN}\\_M\"\u0003xXJOx\u0271";
        objectArray[1] = ";5I\u0014\u0012H%=S[t\\\"<r\u0014L";
        objectArray[2] = "\u0010`7}zX\fz5!`L\u001cy~0dD\u001a|$}a@\u000f~~\u00a8";
        objectArray[3] = "\u000fx z\u0012\\\u0013b\"&\bH\u0003ai7\f@\u0005d3z\u0001Y\t$$;\u000eO\tmi\u0017\u000fG\u0006c !\u0012H\u0014c(:";
        objectArray[4] = Boolean.TYPE;
        AbstractCommand$3.h[4] = "java/lang/Boolean";
        objectArray[5] = "'\u007f?1\ng;e=m\u0010s+fv|\u0014{-c,1\u0011\u007f8av\u03b6";
        objectArray[6] = "|~p1gOwqa~\u001aWdvh7";
        objectArray[7] = "SV2\\\u0003.OL0\u0000\u0019:_O{\u0011\u001d2YJ!\\\u042e";
        objectArray[8] = Void.TYPE;
        AbstractCommand$3.h[8] = "java/lang/Void";
        objectArray[9] = "_I@|+nCSB 1zSP\t15rUUS|0v@W\t\u044c";
        objectArray[10] = "D\u0012tjStX\bv6I`H\u000b='NsNNz*UdY\u0006r'Dr\u0005)A!GdY\u0005}'D`I\fv";
        objectArray[11] = "@:FI?=\\ D\u0015%)L#\u000f\u0004!!J&UI,8FfT\u000ec?F&E\b:fL'O\u0013(0[fb\b#<J0U&.<F'O";
        objectArray[12] = "my\u001b`'\u0006my\f<+\tw2\f\"+\u001cpC^{{";
        objectArray[13] = "\u001fm#<cN\u0003w!`yZ\u0013tjq}R\u0015q0<xV\u0000sj\u024b";
        objectArray[14] = "oxi!Y,FAu;[p\\Ue8\u0010a[Fc}Mg@@o=Y,gQr'WlS\u000f";
        objectArray[15] = "N`D!)^Ph^nH[Ph].fG";
        objectArray[16] = "\rk\u000e0>k\u0011q\fl$\u007f\u0001rG}#l\u00077\u000f{-j\u0017k\f0\u0005X\u0007x\u001dk>{";
        objectArray[17] = "[J6P}\u0010PE'\u001f\u001c\u001e[N#E";
        objectArray[18] = ")Q^j/o5K\\65{%H\u0017'2h#\rJ!)n/M^j\u000e\u007f2WP*:";
        objectArray[19] = "\rE\u0014\fUAxe\u001f\u0003D\u000e\u0019k\u0014\b@Tm";
        objectArray[20] = "\u0001\u000e\u001fJAE\u001f\u0006\u0005\u0005<D\u0019\u0006\u0007L%_\u0002\u0001\fY";
        objectArray[21] = "\u0013g\u0012MlH\ro\b\u0002\u000bI\u001ct\u0005X-O";
        objectArray[22] = "\u0001]7^I[\u001fU-\u00114K\u001f";
        objectArray[23] = "l\u0018\u000f\u0000\n\u0005g\u0017\u001eOg\u0001g\u000b*\u0004U\u001cc\u0017\u001a\u0004";
        objectArray[24] = "N\to=\u0015Q\u000fQ=@\u047c>L\u0004m1NGJ\u00134;u\u0005L\u0014v9\u0019@\u000e\u000bv@";
        objectArray[25] = "\u0014Bg.g\u0018U\u001a5S\u02b7wT\\w>y\u001aDBuS";
        objectArray[26] = "4\u001dJN~\u0002uE\u00183\u013cm6\u0010HB%\u00140\u0007\u0011H\u001eV6\u0000SJr\u0013t\u001fS3";
        objectArray[27] = "*P7\u0018\u0006\fb\u0004 \u0003\u007f\u0013y\u00160/\u0018\u000e~\t2dE\u000fySd\u001a\u0004\u0019qR]_@\u0016k\u00111\u001a\u0002\tkh";
        objectArray[28] = "q*\u0006e=49~\u0011~D\u0270K/\u000f{90$nW)D";
        objectArray[29] = "\u001c(ImYzOw\u0015u :\u0016\u0011SqA \u001eJ\u00135\u00117@3A2L<q";
        objectArray[30] = "%h\u0019]&*h,\u001c_\\w\u001a.^\u0012-jc|YO&[&,QRm\"t+\fY\\";
        objectArray[31] = "\u0010(K5k0G2O#\r\u001d+i\ty|qR;\u000e$w@\u0017k\u00069<9El[2\r";
        objectArray[32] = "l\u001eJ\u001a.Rn\u0018O\u0018@GRWF\u00198\u0011,_@D..b\u000bL\u0007\u007fPj\r\u0011\u0011@";
        objectArray[33] = "RU%;CuY\u0013(5s\u02c7cX%zI8\u0013\u000b(-\u001aD";
        objectArray[34] = "\u0004\u0000\u0000\u0015 JU\u0018\u0013\u0013^W\u0004\u0002\rw5\u000e\u0007\u0014\u001bJ:WQ\u001bq";
        objectArray[35] = "z\u0016e-6+7_`s\u000f\u02efF\\<(s2\"\u0014h?hK";
        objectArray[36] = "BFoj\rH\u0013E-gaFPsjz\u001aJMW\u0010,^YPR|i\u001cFP+";
        objectArray[37] = "/\u0010$\u0017JA?\u000e&z_H?\u0004,z\n\u001c2P1\u0004TE(\u0013V";
        objectArray[38] = "\u000b\u0018\u0005i[d^BZ}2r\f\u0007;k\\p\u001b\u0016\u0007m_^\f\na:\f,\u0010J\u0018h\u000bq\u001b{";
        objectArray[39] = "(qDPC0yr\u0006]/0,`;F\u00101'v\u0006IIg(\u001c";
        objectArray[40] = "E\u0016\u0017' ,G\u0010\u0012%N\u0322{R\u0014 30\u0014\u0013Lr";
        objectArray[41] = "f\u0012D\u0007\u000f.c\u0007^\t5(`\u0012u\u0016[*w\u0003I\u0010X\u0004`\u001f/G\u000bv|_V\u0015\f+wn";
        objectArray[42] = "D_\u0005'70\u0015G\u0016!I+@V2(97)\u0016K;22ES\t$2K";
        objectArray[43] = ">&$;\u0000\raeg&qQ,2g?\rW*_p$\u0000R.$!<\u0013TP";
        objectArray[44] = "XC\u0011*/\u0000H]\u0013G2\u0000Te\u000e;Q\u0003\\\u0007\u000e6l\\\u001fD\u0013G";
        objectArray[45] = "}u%\r\u007fw/rx\u0006N`&1q\u00152\u000e}u%\r\u007fw/rx\u0006Nb%\",\u0019>i%,*|r0p:%\u0005 7-1\u0014";
        objectArray[46] = "D\u001f\u0003Y'\t\tV\u0006\u0007\u001e\u03a1xS\u0012WqP\u0018\u001e[R/";
        Object[] objectArray2 = objectArray;
        objectArray[47] = "\f\u0000[gW)__\u0007\u007f.|\r\u000e=n\u0013l\u0018\u001a\u0006|Hu\u0013bPcHs\u0018^\u0003<\u0014ka";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AbstractCommand$3.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                AbstractCommand$3.g[n] = clazz = Class.forName(h[n]);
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
        Field field = AbstractCommand$3.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AbstractCommand$3.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = AbstractCommand$3.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = AbstractCommand$3.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AbstractCommand$3.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AbstractCommand$3.a(clazz3, string2, clazz2)) != null) {
                    AbstractCommand$3.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AbstractCommand$3.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AbstractCommand$3.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AbstractCommand$3.b(1239693452363962L, 0L);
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
        Method method = AbstractCommand$3.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AbstractCommand$3.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = AbstractCommand$3.a(l, l2);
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
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = AbstractCommand$3.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AbstractCommand$3.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AbstractCommand$3.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        AbstractCommand$3.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AbstractCommand$3.b(1239693452363962L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AbstractCommand$3.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AbstractCommand$3.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AbstractCommand$3.b(1239693452363962L, 0L);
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
            if (c == 't' || c == '\u00d2' || c == '\u00fe' || c == 'p') {
                field = AbstractCommand$3.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AbstractCommand$3.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AbstractCommand$3.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AbstractCommand$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AbstractCommand$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AbstractCommand$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


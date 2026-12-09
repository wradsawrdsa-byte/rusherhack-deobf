/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ColorSetting$4;
import org.rusherhack.client.impl.ListHudElement$ListItem$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$167;
import org.rusherhack.client.impl.Rusherhack$212;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ListHudElementImpl4
extends ListHudElement {
    private final EnumSetting<Rusherhack$167> field128;
    public final EnumSetting<Rusherhack$212> invoke96;
    public final ColorSetting field179;
    public static ListHudElementImpl4 string21;
    private static boolean invoke62;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] u;
    private static final Map v;
    private static final Object[] w;
    private static final String[] J;

    public ListHudElementImpl4() {
        super("FeatureList");
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = e ^ 0x2BAAC6349030L;
                    boolean bl2 = ListHudElementImpl4.invoke129();
                    long unused0 = 0x43580A2B4E654626L ^ l;
                    ListHudElementImpl4 c_C38417 = this;
                    long unused1 = 0x3CAAEEF8CEC90FB2L ^ l;
                    this.field128 = new EnumSetting<Rusherhack$167>("Case", Rusherhack$167.NORMAL);
                    ListHudElementImpl4 c_C384172 = this;
                    long unused2 = 0x51C612BD12C8CC59L ^ l;
                    c_C38417.invoke96 = new EnumSetting<Rusherhack$212>("Metadata", Rusherhack$212.BRACKETS);
                    ListHudElementImpl4 c_C384173 = this;
                    long unused3 = 0x2979B87FC5932C76L ^ l;
                    CallSite callSite = 255;
                    this.field179 = ((ColorSetting)new ColorSetting$4(this, "MetadataColor", new Color((int)callSite, (int)255, (int)callSite)).setVisibility(() -> {
                        boolean bl;
                        block8: {
                            block9: {
                                long l = e ^ 0x236995A97B31L;
                                boolean bl2 = ListHudElementImpl4.invoke129();
                                try {
                                    try {
                                        try {
                                            bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                                            if (!bl2) break block8;
                                            if (!bl) {
                                            }
                                            break block9;
                                        }
                                        catch (class_151 class_1512) {
                                            throw ListHudElementImpl4.a(class_1512);
                                        }
                                        if (this.invoke96.getValue() != Rusherhack$212.OFF) {
                                        }
                                        break block9;
                                    }
                                    catch (class_151 class_1513) {
                                        throw ListHudElementImpl4.a(class_1513);
                                    }
                                    return (2 ^ 3) != 0;
                                }
                                catch (class_151 class_1514) {
                                    throw ListHudElementImpl4.a(class_1514);
                                }
                            }
                            bl = false;
                        }
                        return bl;
                    })).setAlphaAllowed(5 >> 3);
                    ListHudElementImpl4 c_C384174 = this;
                    ListHudElementImpl4 c_C384175 = this;
                    long unused4 = 0x258779C5EBAFFFABL ^ l;
                    c_C384175.setDescription("Lists all of the enabled modules");
                    string21 = c_C384175;
                    c_C384174.setToggled((3 & 5) != 0);
                    c_C384174.setSnapPoint(HudElement$SnapPoint.TOP_RIGHT);
                    Setting[] settingArray = new Setting[3];
                    settingArray[3 >> 2] = this.field128;
                    settingArray[5 >> 2] = this.invoke96;
                    settingArray[2] = this.field179;
                    ListHudElementImpl4.q("k", (Object)c_C384174, (Object)settingArray, (long)-6529920144167400660L, (long)l);
                    boolean bl3 = bl2;
                    try {
                        try {
                            if (!Setting.string140()) break block4;
                            if (!bl3) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ListHudElementImpl4.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw ListHudElementImpl4.a(class_1513);
                    }
                }
                bl = true;
            }
            ListHudElementImpl4.R(bl);
        }
    }

    private /* synthetic */ boolean lambda$tick$1(IModule jsonSerializable) {
        boolean bl;
        block5: {
            block6: {
                long l = e ^ 0x1DDF5EE65307L;
                boolean bl2 = ListHudElementImpl4.invoke43();
                ListHudElementImpl4 c_C38417 = jsonSerializable2;
                JsonSerializable jsonSerializable2 = jsonSerializable;
                jsonSerializable = c_C38417;
                try {
                    try {
                        bl = ((ListHudElementImpl4)jsonSerializable).invoke8((IModule)jsonSerializable2);
                        if (bl2) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElementImpl4.a(class_1512);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1513) {
                    throw ListHudElementImpl4.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    private boolean invoke8(IModule jsonSerializable) {
        boolean bl;
        block16: {
            block17: {
                JsonSerializable jsonSerializable2;
                boolean bl2;
                block18: {
                    long l = e ^ 0x25A0C1EE0C92L;
                    bl2 = ListHudElementImpl4.invoke43();
                    ListHudElementImpl4 c_C38417 = jsonSerializable3;
                    JsonSerializable jsonSerializable3 = jsonSerializable;
                    jsonSerializable = c_C38417;
                    try {
                        bl = jsonSerializable3 instanceof ToggleableModule;
                        if (bl2) break block16;
                        if (!bl) break block17;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElementImpl4.a(class_1512);
                    }
                    jsonSerializable3 = (ToggleableModule)jsonSerializable3;
                    jsonSerializable2 = jsonSerializable3;
                    try {
                        try {
                            if (bl2) break block18;
                            if (jsonSerializable2.getCategory() == ModuleCategory.CLIENT) break block17;
                        }
                        catch (class_151 class_1513) {
                            throw ListHudElementImpl4.a(class_1513);
                        }
                        jsonSerializable2 = jsonSerializable3;
                    }
                    catch (class_151 class_1514) {
                        throw ListHudElementImpl4.a(class_1514);
                    }
                }
                try {
                    try {
                        try {
                            try {
                                bl = jsonSerializable2.isToggled();
                                if (bl2) break block16;
                                if (bl) {
                                }
                                break block17;
                            }
                            catch (class_151 class_1515) {
                                throw ListHudElementImpl4.a(class_1515);
                            }
                            bl = ((Module)jsonSerializable3).isDrawn();
                            if (bl2) break block16;
                        }
                        catch (class_151 class_1516) {
                            throw ListHudElementImpl4.a(class_1516);
                        }
                        if (bl) {
                        }
                        break block17;
                    }
                    catch (class_151 class_1517) {
                        throw ListHudElementImpl4.a(class_1517);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1518) {
                    throw ListHudElementImpl4.a(class_1518);
                }
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void tick() {

    }
    public static void R(boolean bl) {
        invoke62 = bl;
    }

    public static boolean invoke43() {
        return invoke62;
    }

    public static boolean invoke129() {
        boolean bl = ListHudElementImpl4.invoke43();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw ListHudElementImpl4.a(class_1512);
        }
        return false;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xA15;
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
                throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl4", exception);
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
            ListHudElementImpl4.o[n2] = ListHudElementImpl4.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListHudElementImpl4.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x61D0;
        if (u[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = q[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])v.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    v.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl4", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ListHudElementImpl4.u[n2] = n3;
        }
        return u[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ListHudElementImpl4.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (J[n3] != null) {
            return n3;
        }
        Object object = w[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 53;
            case 2 -> 24;
            case 3 -> 20;
            case 4 -> 5;
            case 5 -> 40;
            case 6 -> 61;
            case 7 -> 59;
            case 8 -> 46;
            case 9 -> 56;
            case 10 -> 21;
            case 11 -> 45;
            case 12 -> 29;
            case 13 -> 9;
            case 14 -> 10;
            case 15 -> 4;
            case 16 -> 14;
            case 17 -> 41;
            case 18 -> 18;
            case 19 -> 22;
            case 20 -> 33;
            case 21 -> 27;
            case 22 -> 13;
            case 23 -> 51;
            case 24 -> 49;
            case 25 -> 44;
            case 26 -> 6;
            case 27 -> 31;
            case 28 -> 54;
            case 29 -> 0;
            case 30 -> 3;
            case 31 -> 60;
            case 32 -> 62;
            case 33 -> 7;
            case 34 -> 47;
            case 35 -> 55;
            case 36 -> 43;
            case 37 -> 34;
            case 38 -> 38;
            case 39 -> 30;
            case 40 -> 36;
            case 41 -> 15;
            case 42 -> 50;
            case 43 -> 8;
            case 44 -> 52;
            case 45 -> 2;
            case 46 -> 48;
            case 47 -> 63;
            case 48 -> 12;
            case 49 -> 57;
            case 50 -> 39;
            case 51 -> 25;
            case 52 -> 28;
            case 53 -> 32;
            case 54 -> 58;
            case 55 -> 26;
            case 56 -> 17;
            case 57 -> 35;
            case 58 -> 16;
            case 59 -> 37;
            case 60 -> 1;
            case 61 -> 42;
            case 62 -> 11;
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
        ListHudElementImpl4.J[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = w;
        w[0] = "F(WC/\u001dZ2U\u001f5\tJ1\u001e\u000e1\u0001L4DC4\u0005Y6\u001e\u0163";
        objectArray[1] = "#C\u0013^1m#C\u0004\u0002=b9\b\u0004\u001c=w>yVEm";
        objectArray[2] = Boolean.TYPE;
        ListHudElementImpl4.J[2] = "java/lang/Boolean";
        objectArray[3] = "D#z;\u0015EX9xg\u000fQH:3v\u000bYN?i;\u0006@B\u007f{p\u0006D^#x;\n_O$qpIyf>y`\u000bU";
        objectArray[4] = Void.TYPE;
        ListHudElementImpl4.J[4] = "java/lang/Void";
        objectArray[5] = "_\u001fqqtCC\u0005s-nWS\u00068<j_U\u0003bqgFYCp:gBE\u001fsqkYT\u0018z:({_\tc3cuQ\u0019s8iDI";
        objectArray[6] = "D520Q\u007fX/0lKkH,{}OcN)!0BzBi3{B~^500NeO29{\rGD# rF";
        objectArray[7] = "Zbqz6\u0016Fxs&,\u0002V{87(\nP~bz%\u0013\\>p1%\u0017@bsz)\fQez1j7Zwq8!\u0002W|s\u0019+\u0007@|s";
        objectArray[8] = "\u000fK:4\u0018^\u0013Q8h\u0002J\u0003Rsy\u0005Y\u0005\u0017.\u007f\u001e_\tW:4/E\u0015T\u000e\u007f\u001e_\tW:";
        objectArray[9] = "u\u0003{\u0005*;i\u0019yY0/y\u001a2H4'\u007f\u001fh\u00059>s_N^+&\u007f\u0003TJ;%[!U";
        objectArray[10] = "{w0]a\u0014gm2\u0001{\u0000wny\u0010\u007f\bqk#]r\u0011}+$\n`\u0015qhy:[\u0014pH6\u001dr\u0006qw";
        objectArray[11] = "Ym#He\u007fEw!\u0014\u007fkUtj\u0005xxS17\u0003c~_q#HDoBk-\bp";
        objectArray[12] = "|!_+q@w.Nd\u0010N|%J>";
        objectArray[13] = "|K~UKg`Q|\tQspR7\u0018U{vWmUP\u007fcU7\u0149";
        objectArray[14] = "\u0015-%\u0003<Y\t7'_&M\u00194lN\"E\u001f16\u0003/\\\u0013q0H H\u001f-l\u007f+B\u001e:0n!B\u000e::Y";
        objectArray[15] = "c<Fp>Ih3W?CQ{4^v";
        objectArray[16] = "\u0014bhkk\u0014\bxj7q\u0000\u0018{!&u\b\u001e~{kx\u0011\u0012>i x\u0015\u000ebjkq\u0014\u001f>G0}$\u0017ub w\u0015";
        objectArray[17] = "\u000eFl/'Q\u0012\\ns=E\u0002_%b9M\u0004Z\u007f/4T\b\u001axd!P\bZl/\u0016K\r[yR0P\u0015]ef";
        objectArray[18] = "2\b\"\u0017eP,\u00008X-P6\n \u001f$Kv+;\u0019'@9\u0007\u0007\u0003;U4\u00001\u0004";
        objectArray[19] = "\u0010mp\u0016A;\fwrJ[/\u001ct9[\\<\u001a1tW^#\u001eqs\u0016V6\u001czgLZ!\u0011l9|Z=\u000f~c[[\u000b\u0007|rHG'\u0010q";
        objectArray[20] = "XJr3\u000b{DPpo\u0011oTS;~\u0015gRVa3\u0018~^\u0016sx\u0018zBJp3\u0011{S\u0016]h\u001dK[]xx\u0017z\u0013k{|\t^XQ{i";
        objectArray[21] = "\u0004L*[`2\u0018V(\u0007z&\bUc\u0016~.\u000eP9[{*\u001bRc\u018d";
        objectArray[22] = "O.ev\u0019FS4g*\u0003RC7,;\u0004AErd=\nGU.gv\"uE=v-\u0019Vc3l>\u0002TU.c:\u0007V";
        objectArray[23] = "Rq^K\u0010&{HBQ\u0012za\\RRYkfOT\u0017\u0004m}IXW\u0010&ZXEM\u001efn\u0006";
        objectArray[24] = "\u001cwv\"Dn\u0000mt~^z\u0010n?oZr\u0016ke\"Wk\u001a+wiWo\u0006wt\"^n\u0017+]eEo;puIZ~\u001e`\u007fx";
        objectArray[25] = "\u001f\u0010P?\u0012<\u0003\nRc\b(\u0013\t\u0019r\f \u0015\fC?\u00019\u0019LQt\u0001=\u0005\u0010R?\b<\u0014L{x\u0013=8\u0017ST\f,\u001d\u0007YeD\u0005\u0019\u0011CX\u0014,\u001d";
        objectArray[26] = ",A[:\u0005a2IAug}5T";
        objectArray[27] = "|(c~dRb y1,Rx*av%I8\u0019gz.Nu(az";
        objectArray[28] = "P\u000f\u0015yG8L\u0015\u0017%],\\\u0016\\4Y$Z\u0013\u0006y\\ O\u0011\\\u02d6";
        objectArray[29] = "\u0010^-t\u0014\u001c\u000eV7;s\u001d\u001fM:aU\u001b";
        objectArray[30] = "$Ml\bo\u00048WnTu\u0010(T%Eq\u0018.Q\u007f\bt\u001c;S%\u0395";
        objectArray[31] = "9}rXZ[%gp\u0004@O5d;\u0015DG3aaX\u0477";
        objectArray[32] = "8_\u0011KzS*Ru\u0410@R%T\u0015M;\u001d\"B\u0016";
        objectArray[33] = "\u001b4\u0001}C#Zs\u0012ysv*&\u0002q\tbW7\u0019\u007fIZC0\u000fyK'R+\u00019s";
        objectArray[34] = "<Md\u000fr\frAd]\u001e\u0004oPOJr.kJfXs\u0011\u0002\u0013eH.\u000b`MlGuk";
        objectArray[35] = "t\t\u0013reSp\u000bK3^\u0002&\u0005vf:\u0010&y\u0018m \u0011u\u001d\u0011>:\u0002K";
        objectArray[36] = "<\u0014F\u0017^^,S\u0019\u0005'\u0015:S0\u0013_\u000e>f\u001d\u0013@\u0011:CyN[\u0017nC\u0012\tY\u0007%/\u0012L\u0018\u000e.\u001f\u0002\u000bG\u001cW";
        objectArray[37] = "x\u000b:k\u0015\u0014hLeyl_~L[j\u0017EyQaj\u0010U\u0013[gs\n\u001e\"\nd0\u0013$x\u000b:k\u0015\u0014hLeyl";
        objectArray[38] = "G_C?\"zUR'\u0215\u0018\u007fBA\u001eis8@QU\u0005";
        objectArray[39] = "\u0007 \u0005\u001fDu\u0015-a\u00cb~s\u001d6\u001b\u001c@0\u001d8\u0005%G5\u0007~\rN\u00007\u00175a";
        objectArray[40] = "F6z\u0015d\u007fR1~Q\u000b7*2>\u0019q#W#%\u00171\u001bC$3\u00113fR?=Q\u000b";
        objectArray[41] = "\u001e&1R:\f\u00118.U_\u0018\u00107<7o\u001c\u0003;~SfO\u0019(@";
        objectArray[42] = "]u/\u0013\u0002HOxK\u053f8MXkrES\nZ{9)";
        objectArray[43] = "\u0016yk!LyK.e*)\u001c<KQKh\u000f;O\u0006|C-Kv?!\u0014#@";
        objectArray[44] = "\u0014\u000ej\u0006\u0011\"\u001c\u0000a\u000fs}\t\u0003t\u0003\u000f{\u000fnm\u000b\u0002y\u0010\u001cb\u0015\u001d~u";
        objectArray[45] = "\u000fM\u0018\u0018-3[W\u0003\u000fQ1\fC\b\u0018-&\u001bw\u0004\u001f-*\u0007C\u0012c>*\u0005J\u0007Z!(XAiXl%\u000b\\\nSls^,";
        objectArray[46] = "KBg^/;\u0015Kh\u0005O8\u000ftx\u0003*4?O|\t5\u0002\u0005Ns\u0003#YMTaW#2\nVq\u001cO";
        objectArray[47] = "+zGfh\u0001$dXa\r\u0013!`pn}\u000fH\"Jz4\u001f#eHj\u007fs";
        objectArray[48] = "\u001e\u0012\u0013%,\u001e\u0015QMw\u0017*udeVZ<t-\u001f**P\u0014S\u0014it\u0002";
        objectArray[49] = "S\"R\u0005q&W \nDJ\u0519lk\u0015\u0001st\u0007,\u0017\u00118\u0018";
        objectArray[50] = "B@u]_\u000e\u0007\u001b{\u0006'#::\u0006q{hB@u]_\u000e\u0007\u001b{\u0006";
        objectArray[51] = "TLs@yTTGs@\u001cBWR\u0012Pl\u001bQ\\\u007fNnMG>)\rrAK]\"\r$\u0014;";
        objectArray[52] = "\u0013xz\tq<\u001bvq\u0000\u0013x\u001f}y\u001b~C\u001c\u0018|Xqo\u0003sq\u0019s9r!b\u001c*n\u0019f`\fa\u0002";
        objectArray[53] = "\\\ryv!\bI[4{PM[L\u0015a?YR]%\u0006iJO\t%m.H_BI=mX\\@*6m\u000e\t0";
        objectArray[54] = "#t=[%\u001f-7&\r\\\u04ceAg>S0\u0019\u007fo0X9{";
        objectArray[55] = "jE::@\u0017xH^iz\u0012xMef\u001f\u0012o\u00121\u0000C@|\u00198eCW#M^";
        objectArray[56] = "u\u001d \u001a\u0006a`Km\u0017w$r\\\\\u0007\f4eAh\u0016\u00168y y\u0015\u0005%']h\u000e\u000be\u001f\u001b-\u0004\u001d/|\u0010-RH_";
        objectArray[57] = "\r$9\u0017j?Ux4L\u00179J\u000b.\u0018h>1~(\b.4Z9*\u0018eX";
        objectArray[58] = ",C##\u000e\r>NG\u01764\f1H'%OC6^$";
        objectArray[59] = ".1D\u0017YB<< \u0112c\u000702\u001a\u0017_\u0015=";
        objectArray[60] = "(Jm[v\u001e.Ug\u0001\u001cc\u0002oN+X%(Jm[v\u001e.Ug\u0001";
        objectArray[61] = ".Z@O\u0015\u0002<W$//\u0007+D\u001d\u0019D@)TVu\u0014\u00039WT\u0016\u001f\u0003o\u0002$";
        objectArray[62] = "Xv^X\u0006jS5\u0000\n=S'\u0007cY\u0002)Yr\u001dRAw\u000b";
        objectArray[63] = "I$\u000ft\u007f2OaWu\u001c\u0210-\"\rnfy\u0013a\r`x";
        objectArray[64] = "c70%@af,v5'l%\u0000*1Hi30Mg[tg0& Yd,\\";
        objectArray[65] = "gy[d\u000e\u001f9;\u001fe4\u011a\u0002\"\u0011|X\u0001f,Rg\u000ex";
        objectArray[66] = ".\tx~,>&\u0007swNz\"\f{l#\u0000\u007f\u000bbnpdvXx}N93\u0010%~%~1\u0000n\u0012";
        objectArray[67] = "4;\\j{!jy\u0018kA\u038eQg]):|69\u001fm;";
        objectArray[68] = "i{\u0006$=Q|-K)L\u0014n:m2%\u0017[!W20on,[d)V3{UoLT>(\\$/_>~\tT";
        objectArray[69] = "xyx\u0019Zljt\u001c\u0195`;:!|ZP+}~n";
        objectArray[70] = "}I8;7I%\u00155`JA,V\u001e46C.M/,J\u0012z\u0014?%,W!\u001ad]";
        Object[] objectArray2 = objectArray;
        objectArray[71] = "hsk,\u001d6hxk,x&j}O1\u001d#j{q\\\u0019)cmhb\u0011'hd\n";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElementImpl4.S(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElementImpl4.w[n] = clazz = Class.forName(J[n]);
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
        Field field = ListHudElementImpl4.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElementImpl4.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ListHudElementImpl4.S(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = J[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElementImpl4.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElementImpl4.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElementImpl4.w(clazz3, string2, clazz2)) != null) {
                    ListHudElementImpl4.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElementImpl4.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElementImpl4.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElementImpl4.T(868573555491796L, 0L);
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
        Method method = ListHudElementImpl4.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElementImpl4.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ListHudElementImpl4.S(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = J[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListHudElementImpl4.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElementImpl4.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElementImpl4.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElementImpl4.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElementImpl4.T(868573555491796L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElementImpl4.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElementImpl4.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElementImpl4.T(868573555491796L, 0L);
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
            if (c == '\u00de' || c == 'u' || c == 'l' || c == 'v') {
                field = ListHudElementImpl4.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElementImpl4.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListHudElementImpl4.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite q(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElementImpl4.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListHudElementImpl4.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ListHudElementImpl4.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
    static <T> T q(Object... args) { return null; }
}


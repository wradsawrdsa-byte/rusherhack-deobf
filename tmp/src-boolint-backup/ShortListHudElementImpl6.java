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
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.ColorSetting$5;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ShortListHudElementImpl6
extends ShortListHudElement {
    private final ColorSetting field451;
    private final DecimalFormat g;
    private final BooleanSetting field425;
    private final BooleanSetting field105;
    private final BooleanSetting method23;
    private final BooleanSetting field342;
    private final BooleanSetting string73;
    private static final long e;
    private static final String[] o;
    private static final String[] p;
    private static final Map q;
    private static final long[] u;
    private static final Integer[] v;
    private static final Map w;
    private static final Object[] J;
    private static final String[] K;

    private String string108(class_1799 object) {
        int n;
        block11: {
            Object object2;
            block12: {
                Setting[] settingArray;
                block9: {
                    block10: {
                        long l = e ^ 0x7D20DE05518EL;
                        settingArray = ResizeableHudElementImpl3.invoke62();
                        ShortListHudElementImpl6 c_FB1C4B = object2;
                        object2 = object;
                        object = c_FB1C4B;
                        try {
                            try {
                                n = (((class_1799)object2).method_7963()) ? 1 : 0;
                                if (settingArray != null) break block9;
                                if (n != 0) break block10;
                            }
                            catch (class_151 class_1512) {
                                throw ShortListHudElementImpl6.a(class_1512);
                            }
                            long unused0 = 0x2BB4EA95EF720FAEL ^ l;
                            return StringCapture.$("N/A");
                        }
                        catch (class_151 class_1513) {
                            throw ShortListHudElementImpl6.a(class_1513);
                        }
                    }
                    n = ((Boolean)((ShortListHudElementImpl6)object).field105.getValue()).booleanValue() ? 1 : 0;
                }
                try {
                    try {
                        if (settingArray != null) break block11;
                        if (n != 0) {
                        }
                        break block12;
                    }
                    catch (class_151 class_1514) {
                        throw ShortListHudElementImpl6.a(class_1514);
                    }
                    return ((ShortListHudElementImpl6)object).g.format(ItemUtils.getDurability((class_1799)object2) * 100.0f) + "%";
                }
                catch (class_151 class_1515) {
                    throw ShortListHudElementImpl6.a(class_1515);
                }
            }
            n = ((class_1799)object2).method_7936() - ((class_1799)object2).method_7919();
        }
        return String.valueOf(n);
    }

    public ShortListHudElementImpl6() {
        super("Durability");
        long l = e ^ 0x1CDD9BB5BD03L;
        long unused0 = 0x49237F489C235AA7L ^ l;
        ShortListHudElementImpl6 c_FB1C4B = this;
        long unused1 = 0x4D4BB55480E61908L ^ l;
        this.string73 = new BooleanSetting("Label", (4 ^ 5) != 0);
        ShortListHudElementImpl6 c_FB1C4B2 = this;
        long unused2 = 0x3885CD329FE69C83L ^ l;
        c_FB1C4B.field451 = ((ColorSetting)new ColorSetting$5(this, "Color", new Color(3 & 4, (int)100, (int)255)).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    l = e ^ 0x2175C4C400E7L;                    Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                    try {
                        try {
                            bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                            if (settingArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ShortListHudElementImpl6.a(class_1512);
                        }
                        return (5 >> 2) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw ShortListHudElementImpl6.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed((2 & 5) != 0);
        long unused3 = 0x7BFBE9D685435A30L ^ l;
        ShortListHudElementImpl6 c_FB1C4B3 = this;
        ShortListHudElementImpl6 c_FB1C4B4 = this;
        ShortListHudElementImpl6 c_FB1C4B5 = this;
        long unused4 = 0x38700A69E2843A62L ^ l;
        c_FB1C4B5.method23 = new BooleanSetting("Colon", (3 & 5) != 0);
        ShortListHudElementImpl6 c_FB1C4B6 = this;
        long unused5 = 0x4302271308DC8D03L ^ l;
        c_FB1C4B4.field425 = new BooleanSetting("Shorten", (3 & 4) != 0);
        ShortListHudElementImpl6 c_FB1C4B7 = this;
        long unused6 = 0x327449D7DEB4B831L ^ l;
        c_FB1C4B6.field105 = new BooleanSetting("Percentage", 5 >> 3);
        ShortListHudElementImpl6 c_FB1C4B8 = this;
        long unused7 = 0x1F4905FE0E9D73BEL ^ l;
        c_FB1C4B4.field342 = new BooleanSetting("Offhand", 3 >> 2);
        ShortListHudElementImpl6 c_FB1C4B9 = this;
        long unused8 = 0x6BB8697C43A797F1L ^ l;
        c_FB1C4B3.g = new DecimalFormat("lal");
        c_FB1C4B3.setDescription(WindowViewHandlerBase.$("The durability of the item being held"));
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = this.field451;
        settingArray[2 ^ 3] = this.method23;
        settingArray[2] = this.field425;
        c_FB1C4B3.string73.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 & 4] = this.string73;
        settingArray2[2 ^ 3] = this.field105;
        settingArray2[2] = this.field342;
        ShortListHudElementImpl6.q("\u00f1", (Object)this, (Object)settingArray2, (long)-7364881141183272108L, (long)l);
        ShortListHudElementImpl6 c_FB1C4B10 = this;
        BooleanSetting booleanSetting = c_FB1C4B10.field342;
        Objects.requireNonNull(booleanSetting);
        c_FB1C4B10.axis.setVisibility(booleanSetting::getValue);
        ShortListHudElementImpl6 c_FB1C4B11 = this;
        BooleanSetting booleanSetting2 = c_FB1C4B11.field342;
        Objects.requireNonNull(booleanSetting2);
        c_FB1C4B11.field425.setVisibility(booleanSetting2::getValue);
    }

    @Override
    public class_2561[] getComponents() {
        ArrayList<class_5250> arrayList;
        long l;
        block32: {
            ArrayList<class_5250> arrayList2;
            block33: {
                Object object;
                boolean bl;
                class_1799 class_17992;
                Object object2;
                String string;
                Setting[] settingArray;
                class_2583 class_25832;
                ShortListHudElementImpl6 c_FB1C4B;
                block26: {
                    class_5250 class_52502;
                    block27: {
                        String string2;
                        block31: {
                            ShortListHudElementImpl6 c_FB1C4B2;
                            block28: {
                                block29: {
                                    block30: {
                                        String string3;
                                        l = e ^ 0x632B1E8F855DL;
                                        c_FB1C4B = object;
                                        arrayList2 = new ArrayList<class_5250>();
                                        class_25832 = class_2583.field_24360.method_36139(c_FB1C4B.field451.getValueRGB());
                                        settingArray = ResizeableHudElementImpl3.invoke62();
                                        try {
                                            if (((Boolean)c_FB1C4B.method23.getValue()).booleanValue()) {
                                                long unused0 = 0x5E66E1E78857D1C6L ^ l;
                                                string3 = "uo";
                                            }
                                        }
                                        catch (class_151 class_1512) {
                                            throw ShortListHudElementImpl6.a(class_1512);
                                        }
                                        string3 = "I";
                                        string = string3;
                                        object2 = Globals.mc.field_1724.method_6047();
                                        class_17992 = Globals.mc.field_1724.method_6079();
                                        class_52502 = class_2561.method_43473();
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            bl = (Boolean)c_FB1C4B.string73.getValue();
                                                            if (settingArray != null) break block26;
                                                            if (!bl) break block27;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw ShortListHudElementImpl6.a(class_1513);
                                                        }
                                                        c_FB1C4B2 = c_FB1C4B;
                                                        if (settingArray == null) {
                                                        }
                                                        break block28;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw ShortListHudElementImpl6.a(class_1514);
                                                    }
                                                    if (((Boolean)c_FB1C4B2.field342.getValue()).booleanValue()) {
                                                    }
                                                    break block29;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw ShortListHudElementImpl6.a(class_1515);
                                                }
                                                if (!((Boolean)c_FB1C4B.field425.getValue()).booleanValue()) break block30;
                                            }
                                            catch (class_151 class_1516) {
                                                throw ShortListHudElementImpl6.a(class_1516);
                                            }
                                            long unused1 = 0x1112FAD41EE969CDL ^ l;
                                            string2 = "Main";
                                            break block31;
                                        }
                                        catch (class_151 class_1517) {
                                            throw ShortListHudElementImpl6.a(class_1517);
                                        }
                                    }
                                    long unused2 = 0x376E27811402094AL ^ l;
                                    string2 = "Mainhand";
                                    break block31;
                                }
                                c_FB1C4B2 = c_FB1C4B;
                            }
                            string2 = c_FB1C4B2.getDisplayName();
                        }
                        object = string2;
                        class_52502.method_10852(class_2561.method_43470((String)object + string).method_27696(class_25832));
                    }
                    try {
                        arrayList = arrayList2;
                        if (settingArray != null) break block32;
                        arrayList.add(class_52502.method_27693(c_FB1C4B.string108((class_1799)object2)));
                        bl = (Boolean)c_FB1C4B.field342.getValue();
                    }
                    catch (class_151 class_1518) {
                        throw ShortListHudElementImpl6.a(class_1518);
                    }
                }
                if (bl) {
                    boolean bl2;
                    block34: {
                        String string4;
                        block36: {
                            block35: {
                                object = class_2561.method_43473();
                                try {
                                    try {
                                        try {
                                            bl2 = (Boolean)c_FB1C4B.string73.getValue();
                                            if (settingArray != null) break block33;
                                            if (bl2) {
                                            }
                                            break block34;
                                        }
                                        catch (class_151 class_1519) {
                                            throw ShortListHudElementImpl6.a(class_1519);
                                        }
                                        if (!((Boolean)c_FB1C4B.field425.getValue()).booleanValue()) break block35;
                                    }
                                    catch (class_151 class_15110) {
                                        throw ShortListHudElementImpl6.a(class_15110);
                                    }
                                    long unused3 = 0x5ED6D09ED0952668L ^ l;
                                    string4 = "Off";
                                    break block36;
                                }
                                catch (class_151 class_15111) {
                                    throw ShortListHudElementImpl6.a(class_15111);
                                }
                            }
                            long unused4 = 0x3A3A425B4460ED2DL ^ l;
                            string4 = WindowViewHandlerBase.$("Offhand");
                        }
                        object2 = string4;
                        ((class_5250)object).method_10852(class_2561.method_43470((String)object2 + string).method_27696(class_25832));
                    }
                    bl2 = arrayList2.add(((class_5250)object).method_27693(c_FB1C4B.string108(class_17992)));
                }
            }
            arrayList = arrayList2;
        }
        return (class_2561[])ShortListHudElementImpl6.q("\u00f1", arrayList, (Object)new class_2561[3 & 4], (long)-6805423699471399636L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5B53;
        if (p[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl6", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = o[n2].getBytes("ISO-8859-1");
            ShortListHudElementImpl6.p[n2] = ShortListHudElementImpl6.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ShortListHudElementImpl6.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1725;
        if (v[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = u[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])w.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    w.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl6", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShortListHudElementImpl6.v[n2] = n3;
        }
        return v[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ShortListHudElementImpl6.e(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (K[n3] != null) {
            return n3;
        }
        Object object = J[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 9;
            case 1 -> 31;
            case 2 -> 63;
            case 3 -> 34;
            case 4 -> 52;
            case 5 -> 18;
            case 6 -> 10;
            case 7 -> 14;
            case 8 -> 61;
            case 9 -> 59;
            case 10 -> 47;
            case 11 -> 28;
            case 12 -> 33;
            case 13 -> 55;
            case 14 -> 30;
            case 15 -> 53;
            case 16 -> 58;
            case 17 -> 36;
            case 18 -> 38;
            case 19 -> 57;
            case 20 -> 43;
            case 21 -> 13;
            case 22 -> 56;
            case 23 -> 54;
            case 24 -> 25;
            case 25 -> 4;
            case 26 -> 39;
            case 27 -> 19;
            case 28 -> 46;
            case 29 -> 16;
            case 30 -> 51;
            case 31 -> 45;
            case 32 -> 21;
            case 33 -> 37;
            case 34 -> 32;
            case 35 -> 49;
            case 36 -> 26;
            case 37 -> 3;
            case 38 -> 1;
            case 39 -> 60;
            case 40 -> 12;
            case 41 -> 62;
            case 42 -> 2;
            case 43 -> 15;
            case 44 -> 17;
            case 45 -> 8;
            case 46 -> 41;
            case 47 -> 6;
            case 48 -> 42;
            case 49 -> 44;
            case 50 -> 40;
            case 51 -> 0;
            case 52 -> 24;
            case 53 -> 5;
            case 54 -> 22;
            case 55 -> 50;
            case 56 -> 20;
            case 57 -> 35;
            case 58 -> 27;
            case 59 -> 23;
            case 60 -> 11;
            case 61 -> 7;
            case 62 -> 48;
            default -> 29;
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
        ShortListHudElementImpl6.K[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = J;
        J[0] = " FI<f\u0005+IXs\u001b\u001d8NQ:";
        objectArray[1] = Integer.TYPE;
        ShortListHudElementImpl6.K[1] = "java/lang/Integer";
        objectArray[2] = "\\u\u001b~)/@o\u0019\"3;PlR34(V)\u000f5/.Zi\u001b~\b?Gs\u0015><";
        objectArray[3] = "Z%!G2\u007fQ*0\bSqZ!4R";
        objectArray[4] = "I'Fyc=U=D%y)E>\u000f4}!C;Uyx%V9\u000f\u020c";
        objectArray[5] = "\u00159vEL%\u00159a\u0019@*\u000fra\u0007@?\b\u00033^\u0010";
        objectArray[6] = "hJZY[\u001ahJM\u0005W\u0015r\u0001M\u001bW\u0000up\u001f@\u000fJ";
        objectArray[7] = "\fp\nF_\"\u0003i\b\t53\u0005x\u0011F\u001d\u0010\tc\u0011F\u0005";
        objectArray[8] = Boolean.TYPE;
        ShortListHudElementImpl6.K[8] = "java/lang/Boolean";
        objectArray[9] = "\u0015)?3N#\t3=oT7\u00190v~S$\u001fu+xH\"\u00135?3~9\u00157=|R\u0005\u001f/,tR1";
        objectArray[10] = "`\u0006\u0018h\"Zk\t\t'NYe\u000b\u000bhb";
        objectArray[11] = "\u0012\\P\u0011\u0010[\u000eFRM\nO\u001eE\u0019\\\u000eG\u0018@C\u0011\u0003^\u0014\u0000BK\u000bB\u000e\u0000~K\u0007C(Z^S\u0011";
        objectArray[12] = Float.TYPE;
        ShortListHudElementImpl6.K[12] = "java/lang/Float";
        objectArray[13] = ">1\u001c\u001f;\u0019\"+\u001eC!\r2(UR&\u001e4m\u0018^$\u00010-\u001f\u001f(\u001e66\u0016T'\u0018\u007f\u0010\u000fC \u00026\u0000\u001aA=\u0019#&";
        objectArray[14] = Double.TYPE;
        ShortListHudElementImpl6.K[14] = "java/lang/Double";
        objectArray[15] = "\u0011=s$\u0019R\r'qx\u0003F\u001d$:i\u0007N\u001b!`$\u0002J\u000e#:\u042f";
        objectArray[16] = "VN\u0001\u0001re\u007fw\u001d\u001bp9ec\r\u0018;(bp\u000b]f.yv\u0007\u001dre^g\u001a\u0007|%j9";
        objectArray[17] = "il$)0>@U832bZA(0ys]R.u$uFT\"50>aE?/>~U\u001b";
        objectArray[18] = Void.TYPE;
        ShortListHudElementImpl6.K[18] = "java/lang/Void";
        objectArray[19] = ";l\t\"\tS%d\u0013mhD;h\u001c7T";
        objectArray[20] = "T\nTwR\u0010H\u0010V+H\u0004X\u0013\u001d:L\f^\u0016GwA\u0015RV@<T\u0011R\u0016Twc\nW\u0017A\nE\u0011O\u0011]>";
        objectArray[21] = "\u0004\u0019[i\u0007`\u001a\u0011A&O`\u0000\u001bYaF{@:BgEp\u000f\u0016~}Ye\u0002\u0011Hz";
        objectArray[22] = "#I\\l\u0006y?S^0\u001cm/P\u0015!\u0018e)UOl\u0015|%\u0015]'\u0015x9I^l\u001cy(\u0015s7\u0010I ^V'\u001ax";
        objectArray[23] = "5`\u0005\u0019E1)z\u0007E_%9yLT[-?|\u0016\u0019V43<\u0017^\u001933|\u0006X@j\r{\fSX3\f{\u0007@\u007f%4v\u000eRE\u0006;a\u0007";
        objectArray[24] = "YN6(svET4tibUW\u007femjSR%(`s_\u00127c`wCN4(ivR\u0012\u0002nnqBp8uuKCX\u0014jdnSR%";
        objectArray[25] = "rJS\ffcnPQP|w~S\u001aA{dx\u0016GG`btVS\fQxhUgG`btVS";
        objectArray[26] = "5lO\u0006-\u0007)vMZ7\u00139u\u0006K0\u0000?0NM>\u0006/lM\u0006\u00164?\u007f\\]-\u0017\u0019qFN6\u0015/lIJ3\u0017";
        objectArray[27] = "\u001e\u001fX\u0003-}7&D\u0019/!-2T\u001ad0*!R_961'^\u001f-}\u00166C\u0005#=\"h";
        objectArray[28] = ")COF}o)CX\u001aq`3\bX\u0004qu4y\u000eZ%6";
        objectArray[29] = "TGI4]vTG^hQyN\f^vQlI}\u000e+\u0000";
        objectArray[30] = "r\u0014j\u0000BGr\u0014}\\NHh_}BN]o.)\u001a\u0019";
        objectArray[31] = "wM\"\"\u001eowM5~\u0012`m\u00065`\u0012ujwd9K5";
        objectArray[32] = "J[?\n\u0012OJ[(V\u001e@P\u0010(H\u001eUWay\u0011I\u0017";
        objectArray[33] = "\b\u0003iOg\u0011\u0016\u000bs\u0000\u0005\r\u0011\u0016";
        objectArray[34] = "}Q\u0000\u0005}eaK\u0002YgqqHIHcywM\u0013\u0005n`{\r G`rsO\u0014";
        objectArray[35] = ":m93\u0004\u0012OM2<\u0015].C97\u0011\u0007Z";
        objectArray[36] = "m\f<\b \"\u0018,7\u00071my\"<\f57\r";
        objectArray[37] = "\u0015dH4c,\t~Jhy8\u0019}\u0001y}0\u001fx[4p)\u00138}ob1\u001fdg{r2;Ff";
        objectArray[38] = "V{\u001a\u000e}2Ja\u0018Rg&ZbSCc.\\g\t\u000en7P'\u000eY|3\\dSiG2]D\u001cNn \\{";
        objectArray[39] = "\n(venHM!6g\u0010N_)W|z|^9p`vHHEn=kMC!e:)V3.pn~C]tmd*'";
        objectArray[40] = "Gs\u0016M\u0005\u0010PbNDd\u001bFc\n\\\u001e\fm}\u0011{\u0019\u0005O\u001aM\u0002]]\u001b MR\u0006\u000f+ H\u0004XQ\u0011 \u0018_\na";
        objectArray[41] = "\u0007Ug\u0011\\bW\u0003?)\u001ag\u0003\u0012nn\n\u000e^Rh\u0017Ze\u0004\u0004fGdn]\u000b;\u0011\b>\u000bS\u0003";
        objectArray[42] = "_'\u001f{\u001d\u0006\\)\u0011}p\\P8\u0013a\u001cn\u0007{M7K9]~\u0017>HU\r(O\u0006\u0012ZQ9\u001e9\u0011T_?s";
        objectArray[43] = "\u0011\u0012-Cg2\r_y\u0016\u001b=\u0005_\u0004[w\u0017\u0001E-Iv(hZ+\u001cqh\t\u001f\"\u001dqR";
        objectArray[44] = "\\\f\u0019\u0002UV\u001b\u0005Y\u0000+V\b\u001d=\u000fOD\baYY\u0012\u0005U[Y\tIWe";
        objectArray[45] = "M)L\u000f \u0003@f\u001a\u0002C\u0004OuGR\u0014S\u0011\"\u001f>'P\u0016j\u0018Ps\u0017Hz";
        objectArray[46] = "*?,^\u0016g~xrN-l#ytKA^p=+\u001d-5%lpJGj<fx,";
        objectArray[47] = "\u0019?/\u0010\u0019f\u000f7!\b\u007ff\u0019{\u0001\u0012\u0007}\u001dN,\u0012\u0018b\u0019kHHOwOhy\r\u0006qH\u0007%N\u0018{\u0012|3F\u0016ct";
        objectArray[48] = "\u00175iE=\u007f\u0001=g][\u007f\u0017qPB e\u0010ljB'uzc6Qk=Kn5Q0\u0004\u00175iE=\u007f\u0001=g][";
        objectArray[49] = "\u0013/\u00133Is\u0003#Jdp%|-O0H1\u0010}\u0019hpiF)Ml\u001c9\u0010qu";
        objectArray[50] = "A]s\u0003:?WU}\u001b\\+A\u0019J\f89A?[/\\}\u0011\u000e*[7'G\u0000ze";
        objectArray[51] = "\u0016\u001f1f\u0012=\u0015\u0011?`\u007fg\u0019\u0000=|\u0013UNCc*A\u0002\u0010\u001bfr\u0004=\u0017G=r\u007f`\u0017\u0010 v@c\u0019\u001e&\u001b";
        objectArray[52] = "|-]\u0018>b=-E\u0010RtG!KDcg!qG\u0004.";
        objectArray[53] = "uW[\u0007c[*NQ\u000f\u0005T$@R\u0004ifv\r\fX\u0005\u000fyV\t\f4J0P\u000ec";
        objectArray[54] = "roP4W^3oH<;\u016aI`N7T\u0018 'Y7\n";
        objectArray[55] = "\u00070cl,\u0019\u000bp\u007fl^J\u0017ov\\>\\\nsw\"$\u0012Z\u007f";
        objectArray[56] = "JLB^Y8P\u0002\u0012R#=GOqBX'@RKB_7*]\u0017Q\u0013\u007f\u001bP\u0014QHFJLB^Y8P\u0002\u0012R#";
        objectArray[57] = "_LC\u001cQJ\u000eO@K4\u0010\u0007FX\u001f]\u001c>HX\u000fYz^\u0011VI[K\u001bXPN4";
        objectArray[58] = ",2Y\u001bc\\r#VZ\u0001\u0001$'[Am3u`\u0007\u00199d)a_\u001e9\by7\u0007&c\u0007%&V\u0019`\t+ ;";
        objectArray[59] = ")cJ\u0017Y:ntJIf(zxt\u0019\u001d2}eN\u0019\u001a\"\u0017j\u0012\nVj&g\u0011\n\rS)cJ\u0017Y:ntJIf";
        objectArray[60] = "rL$\u0015?L3L<\u001dS\u040eIA6\u001f7S#\u001e/\u0015?5)G9NkYy\u0011av";
        objectArray[61] = "\u0010A>,T\u001cQA&$8\u028c+N /WZB\t7/\t";
        objectArray[62] = "+J~4P\u0003dW~/`C\u001aOy1XWv\u001f/i`\u000f K{m\f_v\u0013C";
        objectArray[63] = "tJ?}y\u000eh\u000e9|E\u000bx\u0018c99\u001co,o>9\u0010s\u0018yB'Mn\u001dr&,J,\u0006\u0002)9\u001e{\u0013ls$\u0014/w";
        objectArray[64] = "\u0010\u001d\u0012m4\u000b\u0011\u001e\u000ebO\u001a\u0013\u0004.=4\r\u001a\u0011\u0013\u001a&\u0010\u0013x\u0002f+MF\u0014R0su";
        objectArray[65] = "\u001e\u001bpX\u000fR[\u0012qX5R\u001c(*_P^,\u0013.UOh\u0016\u0012!_Y3YD \tZ\u0002\u001c\r&\u000e5";
        objectArray[66] = ".\u0002\u000b\t;b)^P\t@8'\u0019P\u0007,\nq[\t[q]sX[^~6)\u000eU\u000e@9-^Y\u001b\u007f>q\u0005Y`";
        objectArray[67] = " (V\u0005_\u001d7uW\u0007&\u0012*$f\u0006\u0019Bzx\\\u0006I\u0019(HX\fL@)y\u001dEJGF";
        objectArray[68] = "@y_\\yb\u0011z\\\u000b\u001c,\u0016p]_[<\u007f*\u0010X'=NoY^ R@y_\\yb\u0011z\\\u000b\u001c";
        objectArray[69] = "I-/\t\u000f\u0011\b-7\u0001c\u0263r\"1\n\fW\u001be&\nR";
        objectArray[70] = "9\u000emQ@\u00008\rq^;\u0005:\u0017Q\r@\u0015-\ne\u001cZ\u00191k}Z_Fo\u0007-\f\u0007~<\u0017r\u000e_\u0010f\nxZ;";
        objectArray[71] = "~J\nF\u001fa?J\u0012NsqE@\b\u0015Bz)\u001f\bL\n\u0018~\u0000C\u0014\u0011t!\u0000\u001a\\s";
        objectArray[72] = "l\u0011`E\u007f`-\u0011xM\u0013\u043fWM!Au\u007f,[)Om";
        objectArray[73] = "$$g\u0010(^'*i\u0016E\u0004+;k\n)6\u007f\u007f;P\u007fa#.iP'Y}?f\u0011E\u0003%+v\u0000z\u0000+%pm";
        objectArray[74] = "&F9RCpy_3Z%\u007fwQ0QIM%\u001ck\b%#'Fn\bNyqH>6";
        objectArray[75] = "P\u001ai\t-3\u0011\u001aq\u0001A\u03c4k\u0015w\n.u\u0002R`\np";
        objectArray[76] = "F)(^!m\u0012nvN\u001afOopKvT\u001c+,\u0013\u001a?IztJp`Pp|,";
        objectArray[77] = "Efr\f\u001d\u0003\u001a\u007fx\u0004{\f\u0014q{\u000f\u0017>F<\"Y{PDf%V\u0010\n\u0012huh";
        objectArray[78] = ",PrM;RmPjEW\u0427\u0017_lN8\u0014~\u0018{Nf";
        objectArray[79] = "CFqYo\u007f\u0004B}E\u0001}\u0011ACA{{\u0016\\k]}c|\u0001dUet\u0016^}_m\u0012LR0Zfq\u0012Mp_\u0001";
        objectArray[80] = "xw\u001fF=.\u007f+DFF\u007f}}@C\u0011+ +\u001a\u0017Fu{+MTyr'pM";
        objectArray[81] = "Q\u001eRha)U\r\u001ai\r<\\aA3bhT\bL|4e";
        objectArray[82] = "iMLy!.9A\f4]&3X\u0016!!HeX\u00164:#7GNu](nFKp1x8\u001es";
        objectArray[83] = "\u0001)bt)h_8m5K5\t<`.'\u0007X{<vpP\u0006#l4&o\u0005-b2K";
        objectArray[84] = "\u0000-y6\u001csR?aae\u02c1i07$\u000f3\r;0f\u0014C";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "Tg^\u0001T}C:_\u0003-gUN\u0014BDj2\u007fV[JqLw\u001c\u0003\u0013\u001bJ?\r_GeBuU\u0006-";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ShortListHudElementImpl6.S(l, l2);
            object = J[n];
            try {
                if (!(object instanceof String)) break block2;
                ShortListHudElementImpl6.J[n] = clazz = Class.forName(K[n]);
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
        Field field = ShortListHudElementImpl6.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ShortListHudElementImpl6.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ShortListHudElementImpl6.S(l, l2);
        Object object = J[n];
        if (object instanceof String) {
            String string = K[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElementImpl6.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElementImpl6.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElementImpl6.w(clazz3, string2, clazz2)) != null) {
                    ShortListHudElementImpl6.J[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElementImpl6.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElementImpl6.J[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElementImpl6.T(222955241185851L, 0L);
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
        Method method = ShortListHudElementImpl6.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ShortListHudElementImpl6.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ShortListHudElementImpl6.S(l, l2);
        Object object = J[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = K[n];
                int n3 = string2.indexOf(8);
                clazz3 = ShortListHudElementImpl6.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElementImpl6.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElementImpl6.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElementImpl6.J[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElementImpl6.T(222955241185851L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElementImpl6.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElementImpl6.J[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElementImpl6.T(222955241185851L, 0L);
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
            if (c == 'L' || c == '\u00e5' || c == 'R' || c == '\u00ca') {
                field = ShortListHudElementImpl6.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ShortListHudElementImpl6.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ShortListHudElementImpl6.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite q(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl6.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl6.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl6.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


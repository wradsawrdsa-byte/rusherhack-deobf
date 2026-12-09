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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$258;
import org.rusherhack.client.impl.Rusherhack$295;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.field337;
import org.rusherhack.client.impl.method45;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RangeCircle
extends ToggleableModule {
    private final BooleanSetting field288;
    private final NumberSetting<Float> field203;
    private final NumberSetting<Float> invoke138;
    private final NumberSetting<Float> string71;
    private final ColorSetting field463;
    private final EnumSetting<Rusherhack$258> string54;
    private final BooleanSetting field386;
    private final EnumSetting<Rusherhack$295> field182;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    public RangeCircle() {
        super("RangeCircle", RusherhackImpl25.field83("C'f\"tufud<u6k0'4su~:r''3b0sun;c<d4s<i2',h uuo<suu4i2b"), ModuleCategory.RENDER);
        long l = a ^ 0x337428B51C0BL;
        long unused0 = 0x3D80A8ACF1622BC0L ^ l;
        long unused1 = 0x325F14DE560D17F7L ^ l;
        RangeCircle module_AA3687 = this;
        long unused2 = 0x4F653CDB038E98EDL ^ l;
        this.field182 = new EnumSetting<Rusherhack$295>("Mode", Rusherhack$295.OUTLINE);
        RangeCircle module_AA36872 = this;
        long unused3 = 0x4460F444C1F765F6L ^ l;
        module_AA3687.string71 = new NumberSetting<Float>("RangeCircle", Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        RangeCircle module_AA36873 = this;
        long unused4 = 0x663A8F25E242E1F9L ^ l;
        this.field203 = new NumberSetting<Float>("Thickness", Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(5.0f));
        RangeCircle module_AA36874 = this;
        long unused5 = 0x5D951B978CDCB291L ^ l;
        this.field386 = new BooleanSetting(RusherhackImpl25.field83("J:u%o"), (3 & 5) != 0);
        RangeCircle module_AA36875 = this;
        long unused6 = 0x466D46F18B092A70L ^ l;
        this.field288 = new BooleanSetting("Others", (3 ^ 3) != 0);
        RangeCircle module_AA36876 = this;
        long unused7 = 0x3D589AFE0F95E5F2L ^ l;
        this.invoke138 = new NumberSetting<Float>("Draws a circle at your feet indicating your hit range", Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        RangeCircle module_AA36877 = this;
        long unused8 = 0x2B6CC78608BD2001L ^ l;
        this.field463 = new ColorSetting("Color", Color.CYAN).setRainbow((3 & 5) != 0);
        RangeCircle module_AA36878 = this;
        long unused9 = 0x2517097194E200FEL ^ l;
        EnumSetting<Rusherhack$258> enumSetting = new EnumSetting<Rusherhack$258>(RusherhackImpl25.field83("<enc:3bf8b423>"), Rusherhack$258.DYNAMIC);
        ColorSetting colorSetting = this.field463;
        Objects.requireNonNull(colorSetting);
        this.string54 = enumSetting.setVisibility(colorSetting::isRainbow);
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.invoke138;
        this.field288.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[(int)f];
        settingArray2[3 & 4] = this.string71;
        settingArray2[3 >> 1] = this.field203;
        settingArray2[2] = this.field386;
        settingArray2[3] = this.field288;
        settingArray2[4] = this.field463;
        settingArray2[5] = this.string54;
        this.registerSettings(settingArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void string147(class_1657 class_16572, float f, float f2, IRenderer3D iRenderer3D) {
        float f3;
        long l = a ^ 0x50CD8895F9B2L;
        float f4 = f2;
        RangeCircle module_AA3687 = this;
        CallSite callSite = RangeCircle.d("\u00e0", (Object)class_16572, (float)f4, (long)-5547993883612151939L, (long)l);
        String string = field337.field608();
        int n = ((ColorSetting)((Object)RangeCircle.d("m", (Object)module_AA3687, (long)-5541551395852519650L, (long)l))).getValueRGB();
        double d = System.currentTimeMillis();
        d /= (double)(6.0f / ((Float)((Setting)((Object)RangeCircle.d("m", (Object)RangeCircle.d("J", (long)-5547720150768621301L, (long)l), (long)-5544231585594309560L, (long)l))).getValue()).floatValue());
        class_243 class_2432 = null;
        float f5 = f3 = 0.0f;
        while (true) {
            class_243 class_2433;
            block23: {
                class_243 class_2434;
                block24: {
                    block22: {
                        block19: {
                            int n2;
                            block20: {
                                block18: {
                                    try {
                                        try {
                                            try {
                                                if (!(f5 <= 720.0f)) break;
                                                n2 = ((ColorSetting)((Object)RangeCircle.d("m", (Object)module_AA3687, (long)-5541551395852519650L, (long)l))).isRainbow();
                                                if (string == null) break block18;
                                            }
                                            catch (class_151 class_1512) {
                                                throw (Throwable)RangeCircle.d("\u00e0", (Object)class_1512, (long)-5547784308022618604L, (long)l);
                                            }
                                            if (n2 == 0) break block19;
                                        }
                                        catch (class_151 class_1513) {
                                            throw (Throwable)RangeCircle.d("\u00e0", (Object)class_1513, (long)-5547784308022618604L, (long)l);
                                        }
                                        n2 = ((Object)((Object)((Rusherhack$258)((Object)((Setting)((Object)RangeCircle.d("m", (Object)module_AA3687, (long)-5544366282550797485L, (long)l))).getValue())))).equals(method45.DYNAMIC);
                                    }
                                    catch (class_151 class_1514) {
                                        throw (Throwable)RangeCircle.d("\u00e0", (Object)class_1514, (long)-5547784308022618604L, (long)l);
                                    }
                                }
                                try {
                                    if (string == null) break block20;
                                    if (n2 == 0) break block19;
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)RangeCircle.d("\u00e0", (Object)class_1515, (long)-5547784308022618604L, (long)l);
                                }
                                d += 1.0;
                                d %= 360.0;
                                n2 = Color.HSBtoRGB((float)d / 360.0f, (float)((Integer)((Setting)((Object)RangeCircle.d("m", (Object)RangeCircle.d("J", (long)-5547720150768621301L, (long)l), (long)-5544768500461968120L, (long)l))).getValue()).intValue() / 100.0f, (float)((Integer)((Setting)((Object)RangeCircle.d("m", (Object)RangeCircle.d("J", (long)-5547720150768621301L, (long)l), (long)-5544291827016256545L, (long)l))).getValue()).intValue() / 100.0f);
                            }
                            n = n2;
                        }
                        class_2434 = new class_243(((class_243)((Object)callSite)).field_1352 + Math.sin((double)f3 * Math.PI / 180.0) * (double)f, ((class_243)((Object)callSite)).field_1351 + 0.01, ((class_243)((Object)callSite)).field_1350 + Math.cos((double)f3 * Math.PI / 180.0) * (double)f);
                        if (((Boolean)((Setting)((Object)RangeCircle.d("m", (Object)module_AA3687, (long)-5544561334618161815L, (long)l))).getValue()).booleanValue()) {
                            CallSite callSite2;
                            block21: {
                                callSite2 = RangeCircle.d("\u00fa", (Object)RangeCircle.d("m", (Object)Globals.mc, (long)-5546624400486917754L, (long)l), (Object)new class_3959(new class_243(((class_243)((Object)callSite)).field_1352, ((class_243)((Object)callSite)).field_1351 + 0.01, ((class_243)((Object)callSite)).field_1350), class_2434, class_3959.class_3960.field_17558, class_3959.class_242.field_1348, class_16572), (long)-5545237913125197059L, (long)l);
                                try {
                                    CallSite callSite3;
                                    try {
                                        if (string == null) break block21;
                                        if (((class_3965)((Object)callSite2)).method_17783() != class_239.class_240.field_1332) break block22;
                                    }
                                    catch (class_151 class_1516) {
                                        throw (Throwable)RangeCircle.d("\u00e0", (Object)class_1516, (long)-5547784308022618604L, (long)l);
                                    }
                                    callSite2 = callSite3;
                                }
                                catch (class_151 class_1517) {
                                    throw (Throwable)RangeCircle.d("\u00e0", (Object)class_1517, (long)-5547784308022618604L, (long)l);
                                }
                            }
                            class_2434 = ((class_239)((Object)callSite2)).method_17784();
                        }
                    }
                    try {
                        try {
                            class_2433 = class_2432;
                            if (string == null) break block23;
                            if (class_2433 == null) break block24;
                        }
                        catch (class_151 class_1518) {
                            throw (Throwable)RangeCircle.d("\u00e0", (Object)class_1518, (long)-5547784308022618604L, (long)l);
                        }
                        iRenderer3D.drawLine(class_2432, class_2434, (int)((class_243)n));
                    }
                    catch (class_151 class_1519) {
                        throw (Throwable)RangeCircle.d("\u00e0", (Object)class_1519, (long)-5547784308022618604L, (long)l);
                    }
                }
                class_2433 = class_2434;
            }
            class_2432 = class_2433;
            f5 = f3 + 0.5f;
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x15BB90B96ACCL;
        return this.field182.getDisplayValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void decrypt(EventRender3D eventRender3D) {
        long l = a ^ 0x3E7A3C64CFD7L;
        RangeCircle module_AA3687 = this;
        IRenderer3D iRenderer3D = eventRender3D.getRenderer();
        String string = Search.field608();
        IRenderer3D iRenderer3D2 = iRenderer3D;
        iRenderer3D2.begin(eventRender3D.getMatrixStack());
        iRenderer3D2.setLineWidth(((Float)module_AA3687.field203.getValue()).floatValue());
        Object object = this = Globals.mc.field_1687.method_18456().iterator();
        while (true) {
            Float f;
            class_1657 class_16572;
            RangeCircle module_AA36872;
            block20: {
                class_1657 class_16573;
                block18: {
                    block19: {
                        class_1657 class_16574;
                        block17: {
                            block16: {
                                boolean bl;
                                block15: {
                                    if (!object.hasNext()) {
                                        iRenderer3D.end();
                                        return;
                                    }
                                    class_16574 = (class_1657)this.next();
                                    try {
                                        try {
                                            try {
                                                bl = class_16574.equals(Globals.mc.field_1724);
                                                if (string == null) break block15;
                                                if (bl) break block16;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RangeCircle.a(class_1512);
                                            }
                                            module_AA36872 = module_AA3687;
                                            if (string == null) break block17;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RangeCircle.a(class_1513);
                                        }
                                        bl = (Boolean)module_AA36872.field288.getValue();
                                    }
                                    catch (class_151 class_1514) {
                                        throw RangeCircle.a(class_1514);
                                    }
                                }
                                try {
                                    if (!bl) {
                                        object = this;
                                        continue;
                                    }
                                }
                                catch (class_151 class_1515) {
                                    throw RangeCircle.a(class_1515);
                                }
                            }
                            module_AA36872 = module_AA3687;
                        }
                        try {
                            try {
                                class_1657 class_16575 = class_16574;
                                class_16573 = class_16575;
                                class_16572 = class_16575;
                                if (string == null) break block18;
                                if (!class_16573.equals(Globals.mc.field_1724)) break block19;
                            }
                            catch (class_151 class_1516) {
                                throw RangeCircle.a(class_1516);
                            }
                            f = (Float)module_AA3687.string71.getValue();
                            break block20;
                        }
                        catch (class_151 class_1517) {
                            throw RangeCircle.a(class_1517);
                        }
                    }
                    class_16573 = module_AA3687.invoke138.getValue();
                }
                f = (Float)((Object)class_16573);
            }
            module_AA36872.string147(class_16572, f.floatValue(), eventRender3D.getPartialTicks(), (IRenderer3D)((Object)((class_1657)((Object)iRenderer3D))));
            object = this;
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x32D;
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
                throw new RuntimeException("org/rusherhack/client/impl/RangeCircle", exception);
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
            RangeCircle.c[n2] = RangeCircle.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RangeCircle.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RangeCircle" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 51;
            case 1 -> 34;
            case 2 -> 13;
            case 3 -> 11;
            case 4 -> 35;
            case 5 -> 63;
            case 6 -> 59;
            case 7 -> 8;
            case 8 -> 31;
            case 9 -> 4;
            case 10 -> 17;
            case 11 -> 52;
            case 12 -> 55;
            case 13 -> 26;
            case 14 -> 16;
            case 15 -> 18;
            case 16 -> 9;
            case 17 -> 27;
            case 18 -> 39;
            case 19 -> 2;
            case 20 -> 30;
            case 21 -> 41;
            case 22 -> 50;
            case 23 -> 12;
            case 24 -> 6;
            case 25 -> 47;
            case 26 -> 40;
            case 27 -> 49;
            case 28 -> 3;
            case 29 -> 28;
            case 30 -> 62;
            case 31 -> 7;
            case 32 -> 38;
            case 33 -> 61;
            case 34 -> 1;
            case 35 -> 46;
            case 36 -> 32;
            case 37 -> 42;
            case 38 -> 21;
            case 39 -> 37;
            case 40 -> 5;
            case 41 -> 20;
            case 42 -> 10;
            case 43 -> 48;
            case 44 -> 19;
            case 45 -> 15;
            case 46 -> 45;
            case 47 -> 23;
            case 48 -> 53;
            case 49 -> 33;
            case 50 -> 54;
            case 51 -> 60;
            case 52 -> 29;
            case 53 -> 43;
            case 54 -> 44;
            case 55 -> 36;
            case 56 -> 14;
            case 57 -> 58;
            case 58 -> 56;
            case 59 -> 0;
            case 60 -> 24;
            case 61 -> 22;
            case 62 -> 25;
            default -> 57;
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
        RangeCircle.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "r\u0000\u001d\";#n\u001a\u001f~!7~\u0019To%?x\u001c\u000e\"(&t\\\u001fz,8i\u0001T~,8y\u0017\b\"\f x\u001c\u000e^,8y\u0017\b";
        objectArray[1] = Float.TYPE;
        RangeCircle.i[1] = "java/lang/Float";
        objectArray[2] = ":(nF\u0010T&2l\u001a\n@61'\u000b\u000eH04}F\u0003Q<t{\r\fE0('!0D;>l\u001a\u0007Sf\u001e";
        objectArray[3] = Void.TYPE;
        RangeCircle.i[3] = "java/lang/Void";
        objectArray[4] = "\\;oEyo@!m\u0019c{P\"&\bgsV'|EbwC%&\u0154";
        objectArray[5] = "\u0016\rD^sP\u0016\rS\u0002\u007f_\fFS\u001c\u007fJ\u000b7\u0001F+\u000e";
        objectArray[6] = "\\u\u0004o\u0004_\\u\u00133\bPF>\u0013-\bEAODtQ\u0001";
        objectArray[7] = "!XfSC%!Xq\u000fO*;\u0013q\u0011O?<b$N\u0016";
        objectArray[8] = "=<\u0000\u0001\u001dH#4\u001aN\u007fT$)";
        objectArray[9] = "R$u#bPR$b\u007fn_HobanJO\u001e2<?";
        objectArray[10] = "ea1t\u007f(ea&(s'\u007f*&6s2x[rn$";
        objectArray[11] = "\u0003L2$7\u0000\u001fV0x-\u0014\u000fU{i)\u001c\tP!$$\u0005\u0005\u00100| \u001b\u0018M{x \u001b\b['$\u0000\u0003\tP!X \u001b\b['9\u0001";
        objectArray[12] = "I^5)SWUD7uICEG|dNPC\u0002!bUVOB5)rGRX;iF";
        objectArray[13] = "c,\fo:hh#\u001d [fc(\u0019z";
        objectArray[14] = "AJc3Cb]PaoYvMS*~^eK\u0016wxEcGVc3\u007fbCZaobrZLmsV";
        objectArray[15] = Boolean.TYPE;
        RangeCircle.i[15] = "java/lang/Boolean";
        objectArray[16] = "%F2bw=;N(-\u0010<*U%w6:";
        objectArray[17] = "\u0000\rJ^o\t\u001c\u0017H\u0002u\u001d\f\u0014\u0003\u0013r\u000e\nQ^\u0015i\b\u0006\u0011J^_\u0013\u0000\u0013H\u0011s/\n\u000bY\u0019s\u001b";
        objectArray[18] = "\u0010\u001b$\u0001K/\f\u0001&]Q;\u001c\u0002mLU3\u001a\u00077\u0001P7\u000f\u0005m\u035f";
        objectArray[19] = "N/\u0003'\u0002%E \u0012h\u007f=V'\u001b!";
        objectArray[20] = "\u001bZ\u0002>*7\u0010U\u0013qF4\u001eW\u0011>j";
        objectArray[21] = ">>\u0017x1U51\u00067YU;>\u0015";
        objectArray[22] = "BM\u0011du;^W\u00138o/NTX)k'HQ\u0002df>D\u00111&h,LS\u0005";
        objectArray[23] = "ER8X\n*ER/\u0004\u0006%_\u0019/\u001a\u00060Xh}CV";
        objectArray[24] = "7|\nH\u0004-*iRjE 2o";
        objectArray[25] = "\u0011z\u0010P?N\r`\u0012\f%Z\u001dcY\u001d!R\u001bf\u0003P,K\u0017&\u0011\u001b,O\u000bz\u0012P T\u001a}\u001b\u001bcv\u0011l\u0002\u0012(x\u001f|\u0012\u0019\"I\u0007";
        objectArray[26] = "ov<\u0007c5FO \u001dai\\[0\u001e*x[H6[w~@N:\u001bc5g_'\u0001muS\u0001";
        objectArray[27] = ".qa\u00076#0y{HW4.ut\u0012k";
        objectArray[28] = "|\u000b\"\u001c\u001e1`\u0011 @\u0004%p\u0012kQ\u0000-v\u00171\u001c\r4zW6W\u00180z\u0017\"\u001c/+\u007f\u00167a\t0g\u0010+U";
        objectArray[29] = "(\u001ck\u0011\b\r4\u0006iM\u0012\u0019$\u0005\"\\\u0016\u0011\"\u0000x\u0011\u001b\b.@jZ\u001b\f2\u001ci\u0011\u0019\u0017*\u0003mQ\u001eV&\u001ck\u00118\u0014(\rgm\u001f\u001e\"\u001ciQ\u0019\u001d";
        objectArray[30] = "4\u001cJIpf(\u0006H\u0015jr8\u0005\u0003\u0004ma>@^\u0002vg2\u0000JIG}.\u0003~\u0002vg2\u0000J";
        objectArray[31] = "?h\u0011*3\b!`\u000be{\b;j\u0013\"r\u0013{K\b$q\u00184g4>m\r9`\u00029";
        objectArray[32] = "\u0002>~Q#_\u001e$|\r9K\u000e'7\u001c=C\b\"mQ0Z\u0004b\u007f\u001a0^\u0018>|Q<E\t9u\u001a\u007fg\u0002(l\u00134";
        objectArray[33] = "t\u007f>&|\u001e]F\"<~BGR2?5S@A4zhU[G8:|\u001e|V% r^H\b";
        objectArray[34] = "A\u0001[6j^]\u001bYjpJM\u0018\u0012{tBK\u001dH6qF^\u001f\u0012\u045a";
        objectArray[35] = "JqKL\u0017:VkI\u0010\r.Fh\u0002\u0001\t&@mXL\f\"Uo\u0002\u011e";
        objectArray[36] = "^$}p|-B>\u007f,f9R=4=b1T8npg5A:4\u01ed";
        objectArray[37] = Integer.TYPE;
        RangeCircle.i[37] = "java/lang/Integer";
        objectArray[38] = ":P5]V5:P\"\u0001Z: \u001b\"\u001fZ/'jrJ\u000eepV-\u0012H/\u000b\u0007uA";
        objectArray[39] = "\u0002DpM5B\u001e^r\u0011/V\u000e]9\u0000+^\bXcM.Z\u001dZ9\u0105";
        objectArray[40] = "*/il\u001f8*/~0\u001370d~.\u0013\"7\u0015.{Dd";
        objectArray[41] = "L7,\u001f}qL7;Cq~V|;]qkQ\rj\u0002)<A>9BcG\u0010fh";
        objectArray[42] = "=B\u0000)i\u001e=B\u0017ue\u0011'\t\u0017ke\u0004 xF37";
        objectArray[43] = "qY\u001c>\\\u0014zV\rq?\u0019oP";
        objectArray[44] = Double.TYPE;
        RangeCircle.i[44] = "java/lang/Double";
        objectArray[45] = "\u001e\u00169_`M\u0015\u0019(\u0010\u0007O\u0000\u0012([<";
        objectArray[46] = ";6\u0007L\u0019i',\u0005\u0010\u0003}7/N\u0001\u0007u1*\u0014L\nl=j\u0015\u0016\u0002p'j%\f\u001fu =5\u0016\u0002p'";
        objectArray[47] = "9@\u0011 c(9@\u0006|o'#\u000b\u0006bo2$zT<7v";
        objectArray[48] = "\u0010%\f\u0015\u000bW\u0010%\u001bI\u0007X\nn\u001bW\u0007M\r\u001fK\u0002S\u0007Z#\u0014Z\u0015M!sA\rV";
        objectArray[49] = "I\u0013\\nY\bB\u001cM!$\u001dP\u0006Ob";
        objectArray[50] = Long.TYPE;
        RangeCircle.i[50] = "java/lang/Long";
        objectArray[51] = "XZ\u0014l`\u000bXZ\u00030l\u0004B\u0011\u0003.l\u0011E`S{8[";
        objectArray[52] = "\u0011nU&C\u000b@?\u0017(y# \u001b+K\u0019TI?W(H\u0005\u000b1";
        objectArray[53] = "pRl=R^!\u0003.3h}K$(72rZnmoYAl\u000e8)YE\u0010Wka\u0014Ap\u0002-a\u0010=)Qe,\u0014]|\u0017e(hEm\f6,\fDl\u00006P";
        objectArray[54] = "\n`@xz\u000eUcGi\u0005\u0003Ur{#e\u0011_p\u0003t>\u0011Z\u001e";
        objectArray[55] = "\u0018\u007f(\u001b\u001enDr\"\ttxDr\u001c\b\u001eJEb;\u0014\u0012~S\u001e!H\u0013wOx=J\rx($'\n\u0018\u007fPs|\n\u001d\u0011";
        objectArray[56] = "&%et\fUtv66m\u0423\u001dz%s\u0004Tm|ip\u001f";
        objectArray[57] = "7\u0000*\u0003\u0016\u000bp\u0001k\u0019u\u001c!\u0011t\u001c\u0019.uR+KNy7\u001di\u0000\u0004\u0000}\u0006u\u0019u";
        objectArray[58] = "PXu:bg\u0002\u000b&x\u0003\u019ek\u0001\u007f<q<\u0006\u0004 g3";
        objectArray[59] = "1U\u0015\u0010a\fc\u0006FR\u0000\u0508\nS]J;Q{\u0019^\u001ez43W\u0015R|Tf\u0011\u0015V\u0000\r5YXR`XsY\\.9J1\t[NfI6\u0018$\u0014`Kf\u0006\\C;Kch";
        objectArray[60] = "tIj\u0019Xt(D`\u000b2d)T[\u001eVv)(4L@a-\u00159\u000eIqD";
        objectArray[61] = "FEWZ6^@\tTA\u000fUIH4ZnHNS\u00113fV\u0019\fTB`\\\u001dPnQ~\u0017M\r\u001eW2\u0014V4";
        objectArray[62] = "~\u001bm\u001b>\u0000!\u0018j\nA\f=\f)> \u0006*e*J+\u001e?\boD!\u0010G\u0019f\u0010?\u0018*\\h\u001a1`?\u00184\u0018=\u0004>\u00198\u0018AZ'\u001a:\u00149\r|\u001a?z";
        objectArray[63] = "\u0016\u0001o\u0018~=\u0010Ml\u0003G\"\u0019\f\b\u0018#0\u0019*\u0019;G5\t\u00124\r#4\b\u001e4q";
        objectArray[64] = "Y\u001e5E%y\u0004\u00042\u001a@e\u0006\u00108G\u00172YMc+}6\b\u0001 \u0014&gY\u0012";
        objectArray[65] = "$\u0012c \u001c\u0000vA0b}\u054c\u001fF;.C^{M?w\u0000";
        objectArray[66] = "d\u0005\u0003\u0012\b!aZXPk7mBe\u0001\u0010-j__\u0001\u0017=\u0000Z^]V70]\u0004\u001d\u000bLd\u0005\u0003\u0012\b!aZXPk";
        objectArray[67] = "R!]3A[C1B69UY4[cPY`:[sT?W+\u00026\u0003NQ!\u0006j9";
        objectArray[68] = "/\u001c\u001e\u0000\u0019{i\u0006\bQ bn\u0017\u001bY\\dhz\u000bZ\u001ae*\u001e\u0010\u0001Ri\u0012";
        objectArray[69] = "\u0001U>gxyS\u0006m%\u0019\u01af:\u0001fi''^\nb0d";
        objectArray[70] = "d\u0010CMQS!\u001eIC)PyMM_~\u0007#\u001d\u00103TDbADZIBf\u001f";
        objectArray[71] = ".'~(\u0015}{$>ry,|#Tu\u001f/|%cbyzodog\u0019%lc~\u0018";
        objectArray[72] = "\\@\u0015+A;\u001d[\u0011m|'@Lj(\u0006&@G\u00035\u0000\"\u001e*\u0017/\u0006=LC\n)\u0002c!";
        objectArray[73] = "fHtbLH#F~l4K{\u0015zpc\u001c!E$\u001cI_`\u0019suTYdG";
        objectArray[74] = "Wr\u007f0\u0006E\f#.#z\u001f\u00073p+\u0016-S\u007f,qDzW)o|C\u0002\u00113y-z";
        objectArray[75] = "\u0013#\u007f$.\u0012F ?~BCA'J}>VM+Th+GO[3~#M\u0015kc\u007f.C,";
        objectArray[76] = "Xf\u00141jlZoPw\u0016nGkC/m\u0003\u000f-X!\u007f>\u0002oQ1\u0016jF+\u0012qglL/NK";
        objectArray[77] = "i7f]\u0003\tx'yX{\u0013l!y\r<\u0003\u0005,|]CWt*vY\u001fmi7f]\u0003\tx'yX{";
        objectArray[78] = "\u001d{bC^\u0003W`~Z/\u0014\u0007f{TxC]0%8T\n\u001bpnA\u001e\u0011\u0007i";
        objectArray[79] = "\f\t\u0007CR=\u0004[\u0019G*5\u0006U\nTt2\u0006O\u000e(\u0013dSN\u001fHF\"SJc";
        objectArray[80] = "\u0003d2 PAQ7ab1\u0010868x\u0000HDe`|SyWbe/\u0000\u0005\u0004:a|1";
        objectArray[81] = "g^K[)5%\u0019'Q{9M\b]Bw,q=FUu>\u0015X\u0018\u000fj9u\r^\u000fnE";
        objectArray[82] = "Q(~LrHK.'P\u0012GI zPE\u0010\u0013q.<kLH=~]qJ\u0011!";
        objectArray[83] = "|{)%Aqe\u007f8#<\u00e1\u0006<f3Xhb%b\"^";
        objectArray[84] = "^\u0013 qB#NDq3-;Q\u00070,W,z\u0019+\u000bP%X~|v_+UCq4V;<Ov?G(\u0001B46WA";
        objectArray[85] = "\u000e{Ca\u0013xSaD>vdQuNc!3\u000f\"\u0016\u000fIhA%S3\u0006i\u000b\"";
        objectArray[86] = "d;'|3\u0016ad|>P\u0014m|So+\u0003dinP9\u001f}m\u001fb0\u00021zrsn\u0004l\u0000";
        objectArray[87] = "xdzB\u0003\\~(yY:MaO*J\\F}jCBB\u0011\"/2DH\u0015~\u0015";
        objectArray[88] = "_\"Kn#7B,D=\u0013f<#\u0014-\"0Q2J+\u007fJP/\rei'Aq\u000b8\u0013";
        objectArray[89] = "nK\u001d\t}5$HIH\u0018),O\u0010VcDd\t\u000bXqyiK\u0002H\u0018--\u000fA\bi+'\u000b\u001d2";
        objectArray[90] = "\b\r\u0003X\rj\u0013VKT5h\u000f\u0017E>\u00045\u0010\rP\u0003\tw\u0019\u001d9";
        objectArray[91] = "Z9*4y7\u001b\".rD;@(U7>*F><*8.\u0018S(0>1J:56:o'";
        objectArray[92] = "yZ\u0007\"W;>[F84,oKY=X\u001e;\b\u0006j\bI~\u0007S$L$;\tY*4";
        objectArray[93] = "Tm\u0014\fr0I7F\u0000\u0012(L!u\nv4G]S\u001ep+V9R\u001f|+*";
        objectArray[94] = "{\u000b%Jis#\u0000%\u001e\u000exs\t&\trod=*\u000ercx\t<rh?y\u0000 \u0014t=g\u000fGHn}r\b?\u001f5}wf";
        objectArray[95] = "`D\u0016;q;%\u0017\u0015!\n<yV\u0017%r:{C\u00062G;cK\u0006.T0t*\ncg/cUAej9\u001f\u0013Env!\u007fF\u0003nr]c\u001a\u0010!r0&\u0014\u001a/\n";
        objectArray[96] = "\"'S\u0011D\u0012pt\u0000S%\u0235\u0019~Y\u0017WIt{\u0006L\u0015";
        objectArray[97] = "JK@'\u0010gQ\u0010\b+(cIZ<,X\u007f H\u0002|\u00109QN\bxL\u0003";
        objectArray[98] = "\u0011.(\u0003\u00181\b*9\u0005e\u0579kz3W[3\u000fq7\u000e\u0018";
        objectArray[99] = "B\u0015K\u0001\u0011@[\u0011Z\u0007l\u04068APURB\\JT\f\u0011";
        objectArray[100] = "\t\u000f#G]sL\u0001)I%p\u0014R-Ur'N\u0002q9Xd\u000f^$PEb\u000b\u0000";
        objectArray[101] = "1xV-\fL+q\u0017?hy\u001cP'\u001f2#1xV-\fL+q\u0017?";
        objectArray[102] = "]~Kx(0U,U|P(Z!R~\u001783|\u0010\",*S)V\"(V]~Kx(0U,U|P";
        objectArray[103] = "\u0007\u0014\bx\rnFV[ |8\u0016\u0001Vs+oHQ\u000f/|&\u000fVUnDgM\u0005\r";
        objectArray[104] = "m\u0013Wcrm2\u0010Pr\rg9\u0002\rd\r1>\f\r;=a?\u0001\u0003\u00027m+\u0001\u0002z`6+\u0004l";
        objectArray[105] = "\u001d\"\u00162q~\f'ZcI,\u0011<]g/;0'Bg\f&\b\"FqI5T8\u001ceq8\u0013vX\n";
        objectArray[106] = ";_v:]\u001bi\f%x<\u02eb\u0000\u000b.4\u0002Ed\u0000*mA";
        objectArray[107] = "#\fOj4 q_\u001c(U\u027f\u0018ZC$)&w\fDl$";
        objectArray[108] = "S#$7\u0017oY}5.r\u0510?t/-C%Req+\u001e_";
        objectArray[109] = "\n\u0000WISt\u0013\u0004FO.\u059cpTL\u001d\u0010v\u0014_HDS";
        objectArray[110] = "fJ\n\u0017a[4\u0019YU\u0000\u03a3]\u001c\u0006Y|]2J\u0001\u0011q";
        objectArray[111] = "\rW@.dr\u000f^\u0004h\u0018Q:a7\u0011YVkA\u000ejba\u0004C\u0007.$";
        objectArray[112] = "\u0001*\"+C\u000e\u0001*%&y\u014cf#~?H\u001f\u000b2 9\u0015e\n/gw\u0003\b\u001bqa*y";
        objectArray[113] = "\"ZN $m\"\u0000\u0012/N[\u0007c4\u0003\bQZG\u0015|,v+GO #";
        objectArray[114] = "njR)y\n1iU8\u0006\u0011:h-)`\u0007\bu\u00054fjn+X4z\n;mX0\u0006P7k\u0005&~\u0007lk\u0000H";
        objectArray[115] = "G\u000f@\rv\u0002[\u0015\\\u0016I\u0018Bk\u0003\u000f \u0013L\u0019^\u0015'L";
        Object[] objectArray2 = objectArray;
        objectArray[116] = "\u007f9\u000e\u0013Un$h_\u0000)4/x\u0001\bE\u0006{;^S\u0013Q0a\u0006\u000bD5(i\u001b\u001e)*/:\u0019\f[m.{\u0003o";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RangeCircle.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                RangeCircle.g[n] = clazz = Class.forName(i[n]);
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
        Field field = RangeCircle.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RangeCircle.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = RangeCircle.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = RangeCircle.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RangeCircle.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RangeCircle.o(clazz3, string2, clazz2)) != null) {
                    RangeCircle.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RangeCircle.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RangeCircle.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RangeCircle.D(925270243368363L, 0L);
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
        Method method = RangeCircle.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RangeCircle.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = RangeCircle.C(l, l2);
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
                clazz3 = RangeCircle.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RangeCircle.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RangeCircle.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        RangeCircle.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RangeCircle.D(925270243368363L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RangeCircle.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RangeCircle.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RangeCircle.D(925270243368363L, 0L);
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
            if (c == 'm' || c == 'c' || c == 'J' || c == '\u00c1') {
                field = RangeCircle.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RangeCircle.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RangeCircle.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RangeCircle" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RangeCircle.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RangeCircle.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


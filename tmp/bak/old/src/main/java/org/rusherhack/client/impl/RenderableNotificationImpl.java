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
import net.minecraft.class_1041;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.ui.notification.RenderableNotification;
import org.rusherhack.client.impl.NotificationManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RenderableNotificationImpl
extends RenderableNotification {
    private double field518;
    private double field320;
    private final NotificationManagerImpl field492;
    private long field152;
    private static final int field337;
    private double invoke15;
    private double field239;
    private static final int field243;
    private static Setting[] string84;
    private static final long b;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final long[] i;
    private static final Long[] j;
    private static final Map k;
    private static final Object[] r;
    private static final String[] s;

    private double method54() {
        long l = b ^ 0x125B239C1826L;
        RenderableNotificationImpl c_E26028 = this;
        double d = this.getFontRenderer().getStringWidth(c_E26028.getText());
        if (c_E26028.field480()) {
            d += 30.0;
        }
        return d += 10.0;
    }

    private boolean field480() {
        return (4 ^ 5) != 0;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        block5: {
            block6: {
                long l = b ^ 0x3757B5DF38F3L;
                Setting[] settingArray = RenderableNotificationImpl.field151();
                int n2 = n;
                RenderableNotificationImpl c_E26028 = this;
                try {
                    try {
                        bl = c_E26028.isHovered(d, d2);
                        if (settingArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RenderableNotificationImpl.a(class_1512);
                    }
                    c_E26028.getTimer().setTime(System.currentTimeMillis() - c_E26028.getLifeSpan() + RenderableNotificationImpl.b("o", (int)2168, (long)(0x310EA6B67217EA30L ^ l)));
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw RenderableNotificationImpl.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public RenderableNotificationImpl(class_2561 object, NotificationType notificationType, int n, NotificationManagerImpl c_0954A2) {
        long l = b ^ 0xB058D10C103L;
        RenderableNotificationImpl c_E26028 = object2;
        Object object2 = object;
        object = c_E26028;
        Object object3 = object;
        Object object4 = object;
        ((RenderableNotificationImpl)object4).field152 = System.currentTimeMillis();
        ((RenderableNotificationImpl)object3).field492 = c_0954A2;
        object2 = Globals.mc.method_22683();
        ((RenderableNotificationImpl)object4).field518 = (double)((class_1041)object2).method_4486() + ((RenderableNotificationImpl)object).method54();
        ((RenderableNotificationImpl)object3).field320 = ((class_1041)object2).method_4502();
        Setting[] settingArray = RenderableNotificationImpl.field151();
        try {
            if (Setting.string140()) {
                RenderableNotificationImpl.f("\u00ec", (Object)new Setting[1], (long)2350260337528320225L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw RenderableNotificationImpl.a(class_1512);
        }
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = b ^ 0x1C7127DD4C00L;
        return this.field492.getFontRenderer();
    }

    @Override
    public boolean isHovered(double d, double d2) {
        double d3;
        block20: {
            block21: {
                long l = b ^ 0x1CBFE3DEBE36L;
                Setting[] settingArray = RenderableNotificationImpl.field151();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                double d4 = d - (this.field518 - this.method54() * (double)((Float)HUD.field514.getValue()).floatValue());
                                                d3 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                                if (settingArray != null) break block20;
                                                if (d3 >= 0) {
                                                }
                                                break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RenderableNotificationImpl.a(class_1512);
                                            }
                                            double d5 = d - this.field518;
                                            d3 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                            if (settingArray != null) break block20;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RenderableNotificationImpl.a(class_1513);
                                        }
                                        if (d3 <= 0) {
                                        }
                                        break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RenderableNotificationImpl.a(class_1514);
                                    }
                                    double d6 = d2 - (this.field320 - (double)(24.0f * ((Float)HUD.field514.getValue()).floatValue()));
                                    d3 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                    if (settingArray != null) break block20;
                                }
                                catch (class_151 class_1515) {
                                    throw RenderableNotificationImpl.a(class_1515);
                                }
                                if (d3 >= 0) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1516) {
                                throw RenderableNotificationImpl.a(class_1516);
                            }
                            double d7 = d2 - this.field320;
                            d3 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                            if (settingArray != null) break block20;
                        }
                        catch (class_151 class_1517) {
                            throw RenderableNotificationImpl.a(class_1517);
                        }
                        if (d3 <= 0) {
                        }
                        break block21;
                    }
                    catch (class_151 class_1518) {
                        throw RenderableNotificationImpl.a(class_1518);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1519) {
                    throw RenderableNotificationImpl.a(class_1519);
                }
            }
            d3 = 0.0;
        }
        return (boolean)d3;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    Object object2;
                    l = b ^ 0xE33034D48C1L;
                    RenderableNotificationImpl c_E26028 = object2;
                    object2 = object;
                    object = c_E26028;
                    CallSite callSite = RenderableNotificationImpl.f("\u00ec", (long)-6244098676883368040L, (long)l);
                    Object object3 = object;
                    CallSite callSite2 = RenderableNotificationImpl.f("\u00c7", (Object)object3, (long)-6243492326615976036L, (long)l);
                    CallSite callSite3 = RenderableNotificationImpl.f("\u00c7", (Object)object3, (long)-6250232867728983788L, (long)l);
                    object2 = RenderableNotificationImpl.f("\u00c7", (Object)RenderableNotificationImpl.f("\u00c7", (Object)object2, (long)-6244153456613554592L, (long)l), (long)-6249236110677282305L, (long)l);
                    RenderableNotificationImpl.f("\u00c7", (Object)object3, (long)-6250436598980874049L, (long)l);
                    reference var9_8 = RenderableNotificationImpl.f("H", (Object)object3, (long)-6250388368265012420L, (long)l) - RenderableNotificationImpl.f("\u00c7", (Object)object, (long)-6242555026420958848L, (long)l) * (double)RenderableNotificationImpl.f("\u00c7", (Object)((Float)((Object)RenderableNotificationImpl.f("\u00c7", (Object)RenderableNotificationImpl.f("\u00fb", (long)-6242176812301603885L, (long)l), (long)-6243742799361794094L, (long)l))), (long)-6242921842597931270L, (long)l);
                    CallSite callSite4 = callSite;
                    reference var11_10 = RenderableNotificationImpl.f("H", (Object)object, (long)-6250617474409949239L, (long)l) - (double)(24.0f * RenderableNotificationImpl.f("\u00c7", (Object)((Float)((Object)RenderableNotificationImpl.f("\u00c7", (Object)RenderableNotificationImpl.f("\u00fb", (long)-6242176812301603885L, (long)l), (long)-6243742799361794094L, (long)l))), (long)-6242921842597931270L, (long)l));
                    Object object4 = object2;
                    RenderableNotificationImpl.f("\u00c7", (Object)object2, (long)-6242878475257044541L, (long)l);
                    RenderableNotificationImpl.f("\u00c7", (Object)object4, (float)((float)var9_8), (float)((float)var11_10), (long)-6243080381227279031L, (long)l);
                    RenderableNotificationImpl.f("\u00c7", (Object)object4, (float)RenderableNotificationImpl.f("\u00c7", (Object)((Float)((Object)RenderableNotificationImpl.f("\u00c7", (Object)RenderableNotificationImpl.f("\u00fb", (long)-6242176812301603885L, (long)l), (long)-6243742799361794094L, (long)l))), (long)-6242921842597931270L, (long)l), (float)RenderableNotificationImpl.f("\u00c7", (Object)((Float)((Object)RenderableNotificationImpl.f("\u00c7", (Object)RenderableNotificationImpl.f("\u00fb", (long)-6242176812301603885L, (long)l), (long)-6243742799361794094L, (long)l))), (long)-6242921842597931270L, (long)l), (long)-6242787195180351781L, (long)l);
                    RenderableNotificationImpl.f("\u00c7", (Object)callSite2, (double)0.0, (double)0.0, (double)RenderableNotificationImpl.f("\u00c7", (Object)object, (long)-6242555026420958848L, (long)l), (double)24.0, (double)3.0, (int)-2147483648, (long)-6248846577422101991L, (long)l);
                    IGraphic iGraphic = (IGraphic)((Object)RenderableNotificationImpl.f("\u00c7", (Object)RenderableNotificationImpl.f("\u00fb", (long)-6242411452263198758L, (long)l), (Object)RenderableNotificationImpl.f("\u00c7", (Object)object, (long)-6249885996266139377L, (long)l), (long)-6242638107849149070L, (long)l));
                    try {
                        try {
                            RenderableNotificationImpl.f("\u00c7", (Object)callSite2, (Object)iGraphic, (double)5.0, (double)2.0, (double)20.0, (double)20.0, (long)-6250083017882118939L, (long)l);
                            RenderableNotificationImpl.f("\u00c7", (Object)callSite3, (Object)RenderableNotificationImpl.f("\u00c7", (Object)object, (long)-6248900743531924260L, (long)l), (double)30.0, (double)(12.0 - RenderableNotificationImpl.f("\u00c7", (Object)callSite3, (long)-6249029318824509927L, (long)l) / 2.0 + 1.0), (int)-1, (2 & 5) != 0, (long)-6249472284110578699L, (long)l);
                            RenderableNotificationImpl.f("\u00c7", (Object)object2, (long)-6249964214122710030L, (long)l);
                            if (callSite4 == null) break block4;
                            if (RenderableNotificationImpl.f("\u00ec", (long)-6242509453489657040L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw RenderableNotificationImpl.f("\u00ec", (Object)class_1512, (long)-6243779818091575619L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw RenderableNotificationImpl.f("\u00ec", (Object)class_1513, (long)-6243779818091575619L, (long)l);
                    }
                }
                bl = true;
            }
            RenderableNotificationImpl.f("\u00ec", (boolean)bl, (long)-6242078677899466251L, (long)l);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void field236() {
        block42: {
            RenderableNotificationImpl c_E26028;
            double d;
            double d2;
            double d3;
            RenderableNotificationImpl c_E260282;
            block41: {
                double d4;
                block40: {
                    Setting[] settingArray;
                    block38: {
                        double d5;
                        double d6;
                        double d7;
                        block39: {
                            block36: {
                                block37: {
                                    block34: {
                                        double d8;
                                        float f;
                                        block35: {
                                            int n;
                                            long l = b ^ 0x48B7EB9A2E7L;
                                            settingArray = RenderableNotificationImpl.field151();
                                            c_E260282 = this;
                                            try {
                                                if (System.currentTimeMillis() - c_E260282.field152 < RenderableNotificationImpl.b("o", (int)7785, (long)(0x6F859C51AB8AE634L ^ l))) {
                                                    return;
                                                }
                                            }
                                            catch (class_151 class_1512) {
                                                throw RenderableNotificationImpl.a(class_1512);
                                            }
                                            RenderableNotificationImpl c_E260283 = c_E260282;
                                            d3 = c_E260283.field518;
                                            d2 = c_E260283.field320;
                                            d7 = c_E260283.method54();
                                            int n2 = c_E260283.field492.field454().indexOf(c_E260282);
                                            CallSite callSite = RenderableNotificationImpl.a("v", (int)13356, (long)(0x434349287B627583L ^ l));
                                            int n3 = n = 3 & 4;
                                            while (true) {
                                                block33: {
                                                    try {
                                                        try {
                                                            if (n3 >= c_E260282.field492.field454().size()) break;
                                                            n3 = n;
                                                            if (settingArray != null) continue;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw RenderableNotificationImpl.a(class_1513);
                                                        }
                                                        if (n3 <= n2) {
                                                        }
                                                        break block33;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw RenderableNotificationImpl.a(class_1514);
                                                    }
                                                    var5_12 += (int)(26.0f * ((Float)HUD.field514.getValue()).floatValue());
                                                }
                                                n3 = ++n;
                                            }
                                            class_1041 class_10412 = Globals.mc.method_22683();
                                            d6 = (double)class_10412.method_4502() - 24.0 * (double)((Float)HUD.field514.getValue()).floatValue() - (double)var5_12;
                                            d5 = class_10412.method_4486() - 20;
                                            RenderableNotificationImpl c_E260284 = c_E260282;
                                            d = (float)(System.currentTimeMillis() - c_E260284.field152) / 1000.0f;
                                            f = (float)(c_E260284.getLifeSpan() - c_E260282.getTimer().getTime()) / 1000.0f;
                                            try {
                                                double d9 = (double)f - 0.7;
                                                d4 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                                if (settingArray != null) break block34;
                                                if (d4 >= 0) break block35;
                                            }
                                            catch (class_151 class_1515) {
                                                throw RenderableNotificationImpl.a(class_1515);
                                            }
                                            d5 -= 50.0;
                                        }
                                        d4 = (d8 = (double)f - 0.2) == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                    }
                                    try {
                                        if (settingArray != null) break block36;
                                        if (d4 >= 0) break block37;
                                    }
                                    catch (class_151 class_1516) {
                                        throw RenderableNotificationImpl.a(class_1516);
                                    }
                                    d5 += d7 * 3.0;
                                }
                                d7 = d * 17.5;
                                d3 += c_E260282.field239 * d7;
                                c_E260282.invoke15 += (d6 -= (d2 += c_E260282.invoke15 * d7)) * d7;
                                double d10 = Math.abs(d6) - 2.0;
                                d4 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            if (settingArray != null) break block38;
                                            if (d4 < 0) {
                                            }
                                            break block39;
                                        }
                                        catch (class_151 class_1517) {
                                            throw RenderableNotificationImpl.a(class_1517);
                                        }
                                        double d11 = Math.abs(c_E260282.invoke15) - 0.1;
                                        d4 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                                        if (settingArray != null) break block38;
                                    }
                                    catch (class_151 class_1518) {
                                        throw RenderableNotificationImpl.a(class_1518);
                                    }
                                    if (d4 < 0) {
                                    }
                                    break block39;
                                }
                                catch (class_151 class_1519) {
                                    throw RenderableNotificationImpl.a(class_1519);
                                }
                                c_E260282.invoke15 = 0.0;
                            }
                            catch (class_151 class_15110) {
                                throw RenderableNotificationImpl.a(class_15110);
                            }
                        }
                        d6 = d5 - d3;
                        c_E260282.field239 += d6 * d7;
                        double d12 = Math.abs(d6) - 2.0;
                        d4 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                    }
                    try {
                        try {
                            try {
                                if (settingArray != null) break block40;
                                if (d4 >= 0) break block41;
                            }
                            catch (class_151 class_15111) {
                                throw RenderableNotificationImpl.a(class_15111);
                            }
                            c_E26028 = c_E260282;
                            if (settingArray == null) {
                            }
                            break block42;
                        }
                        catch (class_151 class_15112) {
                            throw RenderableNotificationImpl.a(class_15112);
                        }
                        double d13 = Math.abs(c_E26028.field239) - 0.1;
                        d4 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                    }
                    catch (class_151 class_15113) {
                        throw RenderableNotificationImpl.a(class_15113);
                    }
                }
                try {
                    if (d4 < 0) {
                        c_E260282.field239 = 0.0;
                    }
                }
                catch (class_151 class_15114) {
                    throw RenderableNotificationImpl.a(class_15114);
                }
            }
            c_E26028 = c_E260282;
            RenderableNotificationImpl c_E260285 = c_E260282;
            RenderableNotificationImpl c_E260286 = c_E260282;
            c_E260286.field239 *= 0.9 - d * 8.0;
            c_E260286.invoke15 *= 0.9 - d * 8.0;
            c_E260285.field518 = d3;
            c_E260285.field320 = d2;
        }
        c_E26028.field152 = System.currentTimeMillis();
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        int n2 = n;
        RenderableNotificationImpl c_E26028 = this;
    }

    public RenderableNotificationImpl(class_2561 class_25612, NotificationType notificationType, NotificationManagerImpl iRenderable2D) {
        super(class_25612, notificationType, notificationType.getTypeID(), (NotificationManagerImpl)iRenderable2D2);
        RenderableNotificationImpl c_E26028 = iRenderable2D2;
        IRenderable2D iRenderable2D2 = iRenderable2D;
        iRenderable2D = c_E26028;
        NotificationType notificationType2 = notificationType;
    }

    public static void string6(Setting[] settingArray) {
        string84 = settingArray;
    }

    public static Setting[] field151() {
        return string84;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2DE;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RenderableNotificationImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RenderableNotificationImpl.g[n2] = n3;
        }
        return g[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RenderableNotificationImpl.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RenderableNotificationImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3B28;
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RenderableNotificationImpl", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            RenderableNotificationImpl.j[n2] = l4;
        }
        return j[n2];
    }

    private static long b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = RenderableNotificationImpl.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RenderableNotificationImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int q(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (s[n3] != null) {
            return n3;
        }
        Object object = r[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 28;
            case 2 -> 20;
            case 3 -> 43;
            case 4 -> 55;
            case 5 -> 30;
            case 6 -> 0;
            case 7 -> 41;
            case 8 -> 51;
            case 9 -> 53;
            case 10 -> 33;
            case 11 -> 60;
            case 12 -> 48;
            case 13 -> 13;
            case 14 -> 17;
            case 15 -> 9;
            case 16 -> 31;
            case 17 -> 52;
            case 18 -> 42;
            case 19 -> 16;
            case 20 -> 7;
            case 21 -> 6;
            case 22 -> 37;
            case 23 -> 63;
            case 24 -> 26;
            case 25 -> 57;
            case 26 -> 50;
            case 27 -> 44;
            case 28 -> 12;
            case 29 -> 36;
            case 30 -> 25;
            case 31 -> 47;
            case 32 -> 8;
            case 33 -> 61;
            case 34 -> 40;
            case 35 -> 45;
            case 36 -> 11;
            case 37 -> 27;
            case 38 -> 10;
            case 39 -> 34;
            case 40 -> 2;
            case 41 -> 22;
            case 42 -> 62;
            case 43 -> 19;
            case 44 -> 18;
            case 45 -> 49;
            case 46 -> 5;
            case 47 -> 46;
            case 48 -> 21;
            case 49 -> 14;
            case 50 -> 39;
            case 51 -> 3;
            case 52 -> 38;
            case 53 -> 15;
            case 54 -> 54;
            case 55 -> 24;
            case 56 -> 23;
            case 57 -> 4;
            case 58 -> 1;
            case 59 -> 32;
            case 60 -> 35;
            case 61 -> 29;
            case 62 -> 59;
            default -> 58;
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
        RenderableNotificationImpl.s[n3] = new String(cArray);
        return n3;
    }

    private static void e() {
        Object[] objectArray = r;
        r[0] = ")n;5j\u00045t9ip\u0010%wrxw\u0003#2/~l\u0005/r;5K\u00142h5u\u007f";
        objectArray[1] = Boolean.TYPE;
        RenderableNotificationImpl.s[1] = "java/lang/Boolean";
        objectArray[2] = "D\u000b=eGwO\u0004,*:b]\u001e.i";
        objectArray[3] = Long.TYPE;
        RenderableNotificationImpl.s[3] = "java/lang/Long";
        objectArray[4] = "htXq?itnZ-%}dm\u0011<!ubhKq$qwj\u0011\u00a0";
        objectArray[5] = Double.TYPE;
        RenderableNotificationImpl.s[5] = "java/lang/Double";
        objectArray[6] = "~\n9bq;~\n.>}4dA. }!c0||(c";
        objectArray[7] = Integer.TYPE;
        RenderableNotificationImpl.s[7] = "java/lang/Integer";
        objectArray[8] = "Z\u000fNPRMZ\u000fY\f^B@DY\u0012^WG5\u000bK\u000e";
        objectArray[9] = "1F,^Z\u001a\u0018\u007f0DXF\u0002k G\u0013W\u0005x&\u0002NQ\u001e~*BZ\u001a9o7XTZ\r1";
        objectArray[10] = "*T\u007f\u001bj\f\u0003mc\u0001hP\u0019ys\u0002#A\u001ejuG~G\u0005ly\u0007j\f\"}d\u001ddL\u0016#";
        objectArray[11] = Void.TYPE;
        RenderableNotificationImpl.s[11] = "java/lang/Void";
        objectArray[12] = "\u00196\"RbT\u001965\u000en[\u0003}5\u0010nN\u0004\feM?";
        objectArray[13] = "[(3`9!G21<#5W1z-'=Q4 `*$]t\u0013\"$6U6'";
        objectArray[14] = ":]s {C&Gq|aW6D:me_0A` hF<\u0001fkgR0]:G[S;Kq|hT9J&J";
        objectArray[15] = "\"Rj\u0011PY>HhMJM.K#\\NE(Ny\u0011C\\$\u000e\u007fZLH(R#vpI#DhMG^\u007fd";
        objectArray[16] = "fXQJ}\u000bzBS\u0016g\u001fjA\u0018\u0007`\fl\u0004X\u000b{\u0017oCU\u0005{\u0017fD\u0018\u0010v\u000el\u0004x\u000b{\u0017oCU\u0005{\u0017fD";
        objectArray[17] = "Vt\u0013e9GJn\u00119#SZmZ($@\\(\u001a$?[_o\u0017*?[VhZ\u0005$FP`\u001d(*FPi\u001a\u001f2B\\";
        objectArray[18] = "v(1\u000b>St6xh5Hk3.\u0016,\u000e\u007f\t\"D7W";
        objectArray[19] = "\f\u0013O\u001bmI\u0007\u001c^T\fG\f\u0017Z\u000e";
        objectArray[20] = ".9&=o#2#$au7\" opq?$%5=|&(e3vs2$9our85e\bUr85\u0019$}y33.3";
        objectArray[21] = "5/X9o\u001a)5Zeu\u000e96\u0011tq\u0006?3K9|\u001f3sMrs\u000b?/\u0011Ex\u0001>8MTr\u0001.8Gc";
        objectArray[22] = "\u0018.6&\u0013U\u0018.!z\u001fZ\u0002e!d\u001fO\u0005\u0014q;L";
        objectArray[23] = "fa,z\u001aHz{.&\u0000\\jxe7\u0004Tl}?z\u0001Py\u007fe\u04ab";
        objectArray[24] = "DIM*g\u007fXSOv}kHP\u0004gzxN\u0015Yaa~BUM*[\u007fFYOvFo_OCjr";
        objectArray[25] = "C\u001c)\u001f\u000e!_\u0006+C\u00145O\u0005`R\u0010=I\u0000:\u001f\u00159\\\u0002`\u029a";
        objectArray[26] = "I\u0000r;\u0010=E\bspY1E\u0002rz\u0019|I\u0000sy\u00121^AVx\u001a'^\u000e}y\u0012\u001fK\u001f";
        objectArray[27] = "\nzn(wc\u0016`ltmw\u0006c'ei\u007f\u0000f}(df\f&|o+x\n|``lu\u0004|`ik87mgb`d\u0004jecKy\u0011aoofw\u0011afh";
        objectArray[28] = "iRPy\"|iRG%.ss\u0019G;.fth\u0016by$";
        objectArray[29] = Float.TYPE;
        RenderableNotificationImpl.s[29] = "java/lang/Float";
        objectArray[30] = "cEa\u001d\u0019ea[(~\u0012~~^~\u0000\u000b8j";
        objectArray[31] = "\u0003;D5Q|\b4Uz9|\u0006;F";
        objectArray[32] = "Wl/i\u000b\u0002Kv-5\u0011\u0016[uf$\u0015\u001e]p<i\u0018\u0007Q0:\"\u0017\u0013]lf \u000b\u0016Hv!$W>\u007fl)7\u0011\u001e[";
        objectArray[33] = "\nWL\u0016B\u0005\nW[JN\n\u0010\u001c[TN\u001f\u0017m\r\u000b\u001bT";
        objectArray[34] = "\\+\u0007B(dW$\u0016\rU|D#\u001fD";
        objectArray[35] = "#\u0016PXG5(\u0019A\u0017$8=\u001f";
        objectArray[36] = "DH\u0000#eiZ@\u001al\u0007u]]";
        objectArray[37] = "v.&)\u0000/j4$u\u001a;z7od\u001d(|r/h\u00063\u007f5\"f\u00063v2os\u000b*|r\rn\u00043w;\u000fh\u00063\u007f5\"f\u00063v2";
        objectArray[38] = ":\u0017\nf#q&\r\b:9e6\u000eC+>v0K\u0018<8h&K9!<a'";
        objectArray[39] = "0*,!z\u001d?i6t\u001fNl)\u0013 yMl/$7\u001fH|-r<s\u001bj2%M";
        objectArray[40] = "iro!)#5<(dG\u043dR#q#5'#)d;:";
        objectArray[41] = "x\u001f\u000b@\u0005C A\u001fW|\\)\r\u0000K\u0010nxMP\u0012|\u0004\u007fO\u0002B\u0012H{M^,";
        objectArray[42] = "\\fWMU6\u00126M,X6\u001c\u0007@HJ6`5BF^0\u0000>HME[";
        objectArray[43] = "\u0015n:eO_I } !Y.b9#HQA%.aC0\u0013%xq@_T2:z!";
        objectArray[44] = "_\u007fLBa\u001f\f8\b\u000bYAK)\rS8EJ@\u001bT+@\u0000!\u001aUaG1";
        objectArray[45] = "\u000fsX`i\bZx\u0000b\u0002\u001c\u000f5`~x\u0012\u0004&dcn\u000f\u0002I]y|\u0013\u00043\u00048{\tbrJ2\u007f\t\u0013v\\`ms";
        objectArray[46] = "P\tR}\tRG_T&j\u0016IB@\u0016WV\u0016RCx\u001bR\u0014\u000e-";
        objectArray[47] = "RhoU$w\u000e&(\u0010J\u019aify\u0016,r\u0019a-Pr\u0018";
        objectArray[48] = "\u00050*7yq\bvn$A\u04ecj`/$.t\rs*9,";
        objectArray[49] = "\u0002\u001dJV\u0017:\r^P\u0003ri^\u001ea]\u0014zi\u000fIV\u001f|^\u0018/WHeQ\tT\u0002C=Sb";
        objectArray[50] = "\u001b\u001dc-h9GS$h\u0006\u008e \u0013un`<P\u0014!(>V\u001fK!)f8IQg5\u0006";
        objectArray[51] = "cp\u000f*\u0018r- \u0015K\u019e\u001ff%\u0013-\b#\"$Lsz 8t\b+\u0014v\"2\u0014K";
        objectArray[52] = "YV\u001dVR\u0014SC\u0005Y9\u01eb9PYO^\u0001RI\fHS";
        objectArray[53] = "\u0016\u0004*\u001a/AXT0{\u054c,\u0013Q6\u001d?\u0010WPiCM";
        objectArray[54] = "?/8OQ<ca\u007f\n?\u0142\u0004%0\u0002B)u!&PP";
        objectArray[55] = "b1D;\u0007\u0003>\u007f\u0003~i\u0404Y9W$\u000f\u001ee}V{Ql";
        objectArray[56] = "9j+F{\u0017e$l\u0003\u0015\u0019y\u001b5Ex\u0002o7R\u0000dH\u007f!#\u0004r\u001am[iJ%\u0005x*m\\w\u0017\u0002b8Ys\n>&9\u0006-x";
        objectArray[57] = "\rcI\u0003I3XbH\u0007 r\rvV\u000b j\bmS\u0002\u001d9\fgRfCg\u0014~V[\u0010c\u001e\u007f2\u0002Jd^qX_Yb\r\u001f";
        objectArray[58] = "RX~\u000b\u0002q\u000e\u00169Nl\u0530iRvF\u0011d\u0018V`\u0014\u0003\u001e";
        objectArray[59] = "0B.\u000e}\u0019)\u0017)\u0003\u0019\u001d<\u0005E\u0005r\u00188\u0012%\u000ex\u0013#y)\u0002s\u001b:\u0019\"\bx\u0000Q";
        objectArray[60] = "ff+h\u001b\u001a/7wly\u0016;{wd\u0015$l=)3Bsji|o\u0000\t27hxy";
        objectArray[61] = "CFi\u0019NS\u0016Gh\u001d'\u0015RSt\u0007C\u0000TW\u0012\u001fI\u001bI^/LM\u0011H:q\u0012U\bL\u0007\"\u0016_\t(^x\u0011\u001f\u0007B\u0003k\u0017Li";
        objectArray[62] = "!Bbb\u001fOtCcfv\r7EyB\u001f\t0_i\u0007\u001d\t1[p=H\b0_\u0019";
        objectArray[63] = "X\u0017+T\u0015*C^.\bx|X\u0001\u007f\u0014&{X\u001b{h\u001b|N\u0007rUHxD\u0006\u0016";
        objectArray[64] = "\u001bcV\u0001\u0018tG-\u0011Dv\u0231 i^L\u000baQmH\u001e\u0019";
        objectArray[65] = "P\r!\u001c>f\u0003\u001b>KOfC\u0019&h5cA\u00108L\u0015gR\f0A nTp<N\u007fvSOf^3l9K(\u00172pHO>E \n\u0002\u0001iZ5{\u0006\u0017;HO1H@$]>5^\u00126't{\t\r#Vpm[\u001fY\u0018(1@\u00107N2w\\p";
        objectArray[66] = "\u0005\u0013#\u0017>L\u0013Le\u0016@S\u0002\u000bD\u00068Qo\u001ddK\u007fBV\u0018z\u000b,<";
        objectArray[67] = "^-mV\u001eI\u000b,lRw\u000bR)SZ\u000b\tT!\u0016X\u000b\bP8,\r\n\tTQ";
        objectArray[68] = "^\u0016\u0016B7JB\n\u0007Q\t\bJ\u001b1Ll\u001e']\u000ePy\u0015G\u001f\u0000Fcs\u0018\u0000VTi\u001dN\u001a\u0010H\t";
        objectArray[69] = "\u0010\u000e\u0004p;\u000fL@C5U\u04c4+\u0004\f=(\u001aZ\u0000\u001ao:";
        objectArray[70] = "\u00072\u007f\u000e )\u000b 0VN\"\n)\u0000\n?{\u001d(q\u000e))\u000fR;@~6\u001a#?V,$`";
        objectArray[71] = "J~V\u0007{#\u00160\u0011B\u0015#\u001c3a\u001ds0+\"I\u0016x6\u001c5/\u0017//\u0013$TB$w\u0011O";
        objectArray[72] = "@e_\u0016,\u0000\u001c+\u0018SB\u02c4{oW[?\u0015\nkA\t-";
        objectArray[73] = "u39\u0007Tdbe?\\7:kf+\u001cp5\rf-\u0006^0mm'\rE[01x\u000eY5|5zR7";
        objectArray[74] = "jn\u0017e\u0010H6 P ~\u0231Q`\t#\u0007G?6\u0013e\u001b'";
        objectArray[75] = "^M\r0O\u0012\u001aV\u000eg=MKOr>SO}K_9=\u0018ENF9]ZKX\\_";
        objectArray[76] = ".\u0006\u0018\u0004;B2\u001a\t\u0017\u0005\u0014:\u000b?\n`\u0016WM\u0000\u0016u\u001d7\u000f\u000e\u0000o{";
        objectArray[77] = "&S)?\u007fI,F10\u0014\u0409FLo2\u007f[y[94$8";
        objectArray[78] = "+F7BWs-\u0004-T'eoA6IArNZ)Ibov_-_'4qF<BGv\u007fP&$";
        objectArray[79] = " c\u0007Q(S|-@\u0014F\u01b9\u001bh\u001dQ6Z{*\u0013G,";
        objectArray[80] = "\u001f-\u0013U\u0013K\u0018.\u0012O/\u001c\u0013()NJ\u000b\u00192\u000fOSs\u001c,\u0012GD\u000bE,\u000eP/";
        objectArray[81] = "DZ`\u0010\u0013\u0012\u0000AcGaMQX\u0007\u001e\u0004OF$\"\u000e\u001aM\u0002\u001d>\u0012\u000b^<";
        objectArray[82] = "T\u0011\u001aKvb\fO\u000e\\\u000f}\u0005\u0003\u0011@cOTBI\u001d\u000f%SA\u0013IaiWCO'";
        objectArray[83] = "}w\n\u007f9p.a\u0015(Hpnc\r\u001e/arf\u001f(\u0012q\u007fv\u001b\"'xy\nI5xan{M#*s\u00141\u0003t5fe5\u0015&'\u001c/{B92m+m\u0010+H'e:\u000f>9#sh\u001dDsm$w\b5w{verys\"vd\u001c5w *\nM#setd\u001b95y\u0014";
        objectArray[84] = "z\u0014\u0013\f\u0019r{\u0015Y\u000b(vy\u000f\u0001\u0005DD)J]^\u0018\u0013\u007f\u000f\u001a\u0007A)*\u000e\u001b\u0003(";
        objectArray[85] = "xg9\u0019\u0006q*:!C`v\"[kC\\x+2\"\u0012\u0000|";
        objectArray[86] = "\u000e\f3-\u0012~[\u0007k/yj\u000eJ\u001e(\u001fy#[1 \u0019yc\r!\u007f\u0004\u007f\u0012\t7-\u0016\u0005";
        objectArray[87] = "kV\"L:/}\tdMD0lNEA4#\u0001TbR$9{\r#U>_";
        Object[] objectArray2 = objectArray;
        objectArray[88] = "X\fy\u000fM\u001c\r\u0007!\r&\u000bO_e6Z\u001dTPum@[P\u000eh\u0012\u0019\u0005[\u000b\u001aVWWHLkRA\u0005Z6!\u001c\u0016\u001aOG%\nD\b5\u000b!SD\t[G%Q\u0018g\f\\x\u000bT[H]'U&\\D\u0006g\u0017WXRTum";
    }

    private static Class r(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderableNotificationImpl.q(l, l2);
            object = r[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderableNotificationImpl.r[n] = clazz = Class.forName(s[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field i(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field j(Class clazz, String string, Class clazz2) {
        Field field = RenderableNotificationImpl.i(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderableNotificationImpl.j(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field s(long l, long l2) {
        int n = RenderableNotificationImpl.q(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            String string = s[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderableNotificationImpl.r(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderableNotificationImpl.r(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderableNotificationImpl.i(clazz3, string2, clazz2)) != null) {
                    RenderableNotificationImpl.r[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderableNotificationImpl.j(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderableNotificationImpl.r[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderableNotificationImpl.r(1355017284498635L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method i(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method j(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RenderableNotificationImpl.i(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderableNotificationImpl.j(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method t(long l, long l2) {
        int n = RenderableNotificationImpl.q(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = s[n];
                int n3 = string2.indexOf(8);
                clazz3 = RenderableNotificationImpl.r(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderableNotificationImpl.r(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderableNotificationImpl.i(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderableNotificationImpl.r[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderableNotificationImpl.r(1355017284498635L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderableNotificationImpl.j(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderableNotificationImpl.r[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderableNotificationImpl.r(1355017284498635L, 0L);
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

    private static MethodHandle e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'x' || c == '\u00fb' || c == '\u00dd') {
                field = RenderableNotificationImpl.s(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderableNotificationImpl.t(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RenderableNotificationImpl.e(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RenderableNotificationImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderableNotificationImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RenderableNotificationImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(RenderableNotificationImpl.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


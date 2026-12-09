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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2281;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2586;
import net.minecraft.class_2595;
import net.minecraft.class_2627;
import net.minecraft.class_2745;
import net.minecraft.class_3719;
import net.minecraft.class_5250;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.ColorSetting$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ShortListHudElementImpl
extends ShortListHudElement {
    private final ColorSetting method31;
    private double field180;
    private BooleanSetting field535;
    private final BooleanSetting field109;
    private int field577;
    private final BooleanSetting field561;
    private BooleanSetting X;
    private static final long e;
    private static final String[] g;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] u;
    private static final Map v;
    private static final Object[] w;
    private static final String[] J;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void tick() {
        long l = e ^ 0x56FBD8DFF7A2L;
        ShortListHudElementImpl c_161EFF = class_25862;
        c_161EFF.field180 = 0.0;
        c_161EFF.field577 = 2 & 5;
        Iterator<class_2586> iterator = WorldUtils.getBlockEntities(c_161EFF.field577 != 0).iterator();
        String[] stringArray = ListHudElementImpl.field419();
        block14: while (true) {
            boolean bl = iterator.hasNext();
            while (bl) {
                block21: {
                    block22: {
                        block16: {
                            block17: {
                                block20: {
                                    ShortListHudElementImpl c_161EFF2;
                                    Object t;
                                    block18: {
                                        block19: {
                                            class_2586 class_25862 = iterator.next();
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            bl = class_25862 instanceof class_2595;
                                                            if (stringArray != null) break block16;
                                                            if (!bl) break block17;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw ShortListHudElementImpl.a(class_1512);
                                                        }
                                                        t = ((class_2595)class_25862).method_11010().method_11654(class_2281.field_10770);
                                                        if (stringArray != null) break block18;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw ShortListHudElementImpl.a(class_1513);
                                                    }
                                                    if (t == class_2745.field_12569) break block19;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw ShortListHudElementImpl.a(class_1514);
                                                }
                                                c_161EFF.field180 += 0.5;
                                                if (stringArray == null) continue block14;
                                            }
                                            catch (class_151 class_1515) {
                                                throw ShortListHudElementImpl.a(class_1515);
                                            }
                                        }
                                        try {
                                            c_161EFF2 = c_161EFF;
                                            if (stringArray != null) break block20;
                                            t = c_161EFF2.field535.getValue();
                                        }
                                        catch (class_151 class_1516) {
                                            throw ShortListHudElementImpl.a(class_1516);
                                        }
                                    }
                                    if (!((Boolean)t).booleanValue()) continue block14;
                                    c_161EFF2 = c_161EFF;
                                }
                                c_161EFF2.field180 += 0.5;
                                if (stringArray == null) continue block14;
                            }
                            bl = class_25862 instanceof class_3719;
                        }
                        try {
                            try {
                                if (stringArray != null) break block21;
                                if (!bl) break block22;
                            }
                            catch (class_151 class_1517) {
                                throw ShortListHudElementImpl.a(class_1517);
                            }
                            c_161EFF.field180 += 0.5;
                            if (stringArray == null) continue block14;
                        }
                        catch (class_151 class_1518) {
                            throw ShortListHudElementImpl.a(class_1518);
                        }
                    }
                    bl = class_25862 instanceof class_2627;
                }
                if (stringArray != null) continue;
                if (!bl) continue block14;
                c_161EFF.field577 += 4 ^ 5;
                if (stringArray != null) break block14;
                continue block14;
            }
            break;
        }
        super.tick();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public class_2561[] getComponents() {
        ArrayList<class_5250> arrayList;
        long l;
        block17: {
            ArrayList<class_5250> arrayList2;
            block18: {
                boolean bl;
                Object object;
                String string;
                class_2583 class_25832;
                String[] stringArray;
                ShortListHudElementImpl c_161EFF;
                block15: {
                    block16: {
                        String string2;
                        block14: {
                            block13: {
                                l = e ^ 0x4EAE07C856DEL;
                                c_161EFF = object;
                                arrayList2 = new ArrayList<class_5250>();
                                stringArray = ListHudElementImpl.field419();
                                class_25832 = class_2583.field_24360.method_36139(c_161EFF.method31.getValueRGB());
                                try {
                                    if (!((Boolean)c_161EFF.field109.getValue()).booleanValue()) break block13;
                                    long unused0 = 0x559681A4DBE35931L ^ l;
                                    string2 = Animation.$("X=");
                                    break block14;
                                }
                                catch (class_151 class_1512) {
                                    throw ShortListHudElementImpl.a(class_1512);
                                }
                            }
                            string2 = ItemReference.$("V");
                        }
                        string = string2;
                        object = class_2561.method_43473();
                        try {
                            try {
                                bl = (Boolean)c_161EFF.field561.getValue();
                                if (stringArray != null) break block15;
                                if (!bl) break block16;
                            }
                            catch (class_151 class_1513) {
                                throw ShortListHudElementImpl.a(class_1513);
                            }
                            long unused1 = 0x5BE2A861EEE80851L ^ l;
                            ((class_5250)object).method_10852(class_2561.method_43470("Chests" + string).method_27696(class_25832));
                        }
                        catch (class_151 class_1514) {
                            throw ShortListHudElementImpl.a(class_1514);
                        }
                    }
                    try {
                        arrayList = arrayList2;
                        if (stringArray != null) break block17;
                        arrayList.add(((class_5250)object).method_27693(String.valueOf(c_161EFF.field180)));
                        bl = (Boolean)c_161EFF.X.getValue();
                    }
                    catch (class_151 class_1515) {
                        throw ShortListHudElementImpl.a(class_1515);
                    }
                }
                if (bl) {
                    boolean bl2;
                    block19: {
                        object = class_2561.method_43473();
                        try {
                            try {
                                bl2 = (Boolean)c_161EFF.field561.getValue();
                                if (stringArray != null) break block18;
                                if (!bl2) break block19;
                            }
                            catch (class_151 class_1516) {
                                throw ShortListHudElementImpl.a(class_1516);
                            }
                            long unused2 = 0x2B1CE75F208C506FL ^ l;
                            ((class_5250)object).method_10852(class_2561.method_43470("Shulkers" + string).method_27696(class_25832));
                        }
                        catch (class_151 class_1517) {
                            throw ShortListHudElementImpl.a(class_1517);
                        }
                    }
                    bl2 = arrayList2.add(((class_5250)object).method_27693(String.valueOf(c_161EFF.field577)));
                }
            }
            arrayList = arrayList2;
        }
        return (class_2561[])ShortListHudElementImpl.q("\u00ed", arrayList, (Object)new class_2561[3 >> 2], (long)-6805145847025604960L, (long)l);
    }

    public ShortListHudElementImpl() {
        super("DubCounter");
        long l = e ^ 0x83C9EDE9B5FL;
        String[] stringArray = ListHudElementImpl.field419();
        long unused0 = 0x753F6E98E1C5BF88L ^ l;
        ShortListHudElementImpl c_161EFF = this;
        long unused1 = 0x7474EDB2ECAD023FL ^ l;
        this.field535 = new BooleanSetting("Singles", 3 >> 1);
        ShortListHudElementImpl c_161EFF2 = this;
        long unused2 = 0x7FBFE88019F36DDDL ^ l;
        c_161EFF.X = new BooleanSetting("Shulkers", (3 ^ 3) != 0);
        ShortListHudElementImpl c_161EFF3 = this;
        long unused3 = 0x4C1B1B17A07582E0L ^ l;
        this.field561 = new BooleanSetting("Label", 3 >> 1);
        ShortListHudElementImpl c_161EFF4 = this;
        long unused4 = 0x16CEB8D199091732L ^ l;
        this.method31 = ((ColorSetting)new ColorSetting$6(this, "Color", new Color(3 >> 2, (int)100, (int)255)).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = e ^ 0x16BC744DAB13L;
                    String[] stringArray = ListHudElementImpl.field419();
                    try {
                        try {
                            bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                            if (stringArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ShortListHudElementImpl.a(class_1512);
                        }
                        return (5 >> 2) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw ShortListHudElementImpl.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed((3 & 4) != 0);
        long unused5 = 0x30350B6AC5E7A593L ^ l;
        ShortListHudElementImpl c_161EFF5 = this;
        ShortListHudElementImpl c_161EFF6 = this;
        long unused6 = 0x63EA1FE76D73EC30L ^ l;
        c_161EFF5.field109 = new BooleanSetting("Colon", 3 >> 1);
        c_161EFF5.setDescription(ItemReference.$("Counts the number of chests in the render distance"));
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.method31;
        settingArray[3 & 5] = this.field109;
        c_161EFF5.field561.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.field561;
        settingArray2[4 ^ 5] = this.field535;
        settingArray2[2] = this.X;
        ShortListHudElementImpl.q("\u00ed", (Object)this, (Object)settingArray2, (long)7788050875492860614L, (long)l);
        String[] stringArray2 = stringArray;
        try {
            if (!Setting.string87()) {
                ShortListHudElementImpl.q("\u00c0", (Object)new String[2], (long)7788693141525148226L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw ShortListHudElementImpl.a(class_1512);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2E29;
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
                throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = g[n2].getBytes("ISO-8859-1");
            ShortListHudElementImpl.o[n2] = ShortListHudElementImpl.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ShortListHudElementImpl.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3812;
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
                throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShortListHudElementImpl.u[n2] = n3;
        }
        return u[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ShortListHudElementImpl.e(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 52;
            case 1 -> 9;
            case 2 -> 55;
            case 3 -> 15;
            case 4 -> 22;
            case 5 -> 35;
            case 6 -> 50;
            case 7 -> 5;
            case 8 -> 41;
            case 9 -> 7;
            case 10 -> 31;
            case 11 -> 54;
            case 12 -> 36;
            case 13 -> 3;
            case 14 -> 10;
            case 15 -> 13;
            case 16 -> 20;
            case 17 -> 34;
            case 18 -> 47;
            case 19 -> 44;
            case 20 -> 11;
            case 21 -> 16;
            case 22 -> 8;
            case 23 -> 39;
            case 24 -> 40;
            case 25 -> 45;
            case 26 -> 6;
            case 27 -> 62;
            case 28 -> 21;
            case 29 -> 51;
            case 30 -> 25;
            case 31 -> 61;
            case 32 -> 23;
            case 33 -> 60;
            case 34 -> 43;
            case 35 -> 17;
            case 36 -> 4;
            case 37 -> 2;
            case 38 -> 63;
            case 39 -> 18;
            case 40 -> 26;
            case 41 -> 56;
            case 42 -> 49;
            case 43 -> 33;
            case 44 -> 29;
            case 45 -> 19;
            case 46 -> 37;
            case 47 -> 0;
            case 48 -> 57;
            case 49 -> 42;
            case 50 -> 28;
            case 51 -> 12;
            case 52 -> 38;
            case 53 -> 30;
            case 54 -> 58;
            case 55 -> 48;
            case 56 -> 24;
            case 57 -> 46;
            case 58 -> 14;
            case 59 -> 59;
            case 60 -> 53;
            case 61 -> 27;
            case 62 -> 1;
            default -> 32;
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
        ShortListHudElementImpl.J[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = w;
        w[0] = "g{MCz\f{aO\u001f`\u0018kb\u0004\u000ed\u0010mg^Ca\u0014xe\u0004\u01b6";
        objectArray[1] = Double.TYPE;
        ShortListHudElementImpl.J[1] = "java/lang/Double";
        objectArray[2] = Integer.TYPE;
        ShortListHudElementImpl.J[2] = "java/lang/Integer";
        objectArray[3] = "\"j\u007f:\n]>p}f\u0010I.s6w\u0017Z(6kq\f\\$v\u007f:+M9lqz\u001f";
        objectArray[4] = "Y~Jo\u0002\u001aRq[ c\u0014Yz_z";
        objectArray[5] = "_\u0011mfi\u0010_\u0011z:e\u001fEZz$e\nB++~<I";
        objectArray[6] = "\u001e\\\u0011 @.\u001e\\\u0006|L!\u0004\u0017\u0006bL4\u0003fW9\u001b~";
        objectArray[7] = "b\u0006\u0001\u00042ji\t\u0010K_ie\u0017\u0016\u0017}dd\u0002";
        objectArray[8] = "\u0007z~Q~q\u001b`|\rde\u000bc7\u001c`m\rfmQmt\u0001&l\u000beh\u001b&N\u0010~h\f]m\u0016`w";
        objectArray[9] = Boolean.TYPE;
        ShortListHudElementImpl.J[9] = "java/lang/Boolean";
        objectArray[10] = " j7v\u0003\r>b-9a\u00119\u007f";
        objectArray[11] = "uB~\u0018`MkJdW\u0007LzQi\r!J";
        objectArray[12] = "\u0010]jy\u0012\u001e\fGh%\b\n\u001cD#4\u000f\u0019\u001a\u0001~2\u0014\u001f\u0016Ajy\"\u0004\u0010Ch6\u000e8\u001a[y>\u000e\f";
        objectArray[13] = "9\u0001Al/\u00139\u0001V0#\u001c#JV.#\t$;\u0007pzK";
        objectArray[14] = "G4fUB7G4q\tN8]\u007fq\u0017N-Z\u000e L\u001aj";
        objectArray[15] = "|SJy\u001f8|S]%\u00137f\u0018];\u0013\"ai\u000fbC";
        objectArray[16] = "P\u0018\u0010(\u0001g[\u0017\u0001gmdU\u0015\u0003(A";
        objectArray[17] = "\u0006{\n KC\u0006{\u001d|GL\u001c0\u001dbGY\u001bAL;\u001f\u001f";
        objectArray[18] = "k\u0014o,nlw\u000emptxg\r&appa\b|,utt\n&\u04dc";
        objectArray[19] = "9\\\u0005I7DL|\u000eF&\u000b1d\u001dA/BY";
        objectArray[20] = "L\u0017P1l\u007fL\u0017Gm`pV\\Gs`eQ-\u0016(5#";
        objectArray[21] = "fi!ixbOP=sz>UD-p1/RW+5l)IQ'uxbn@:ov\"Z\u001e";
        objectArray[22] = Void.TYPE;
        ShortListHudElementImpl.J[22] = "java/lang/Void";
        objectArray[23] = "yes+\b\u000ee\u007fqw\u0012\u001au|:f\u0015\ts9uk\u0013\u0016wc}j\u0014UWy}h\u001b\u000f\u007fxz";
        objectArray[24] = "MI\u0018\u0004H=FF\tK5%UA\u0000\u0002";
        objectArray[25] = "9z\u001f]N\"%`\u001d\u0001T65cV\u0010P>3f\f]]'?&\u000b\u0016H#?f\u001f]\u007f8:g\n Y#\"a\u0016\u0014";
        objectArray[26] = "3K*3j5-C0|\"57I(;+.wh3=(%8D\u000f'405C9 ";
        objectArray[27] = "D6nb>\u001bX,l>$\u000fH/'/ \u0007N*}b-\u001eBjo)-\u001a^6lb$\u001bOjA9(+G!d)\"\u001a";
        objectArray[28] = "\u0014/'H\u0019\u0005a\u000f,G\bJ\u001c\u0017?@\u0001\u0003t";
        objectArray[29] = "@\u000bBW\u001c\u0006\\\u0011@\u000b\u0006\u0012L\u0012\u000b\u001a\u0002\u001aJ\u0017QW\u000f\u0003FWC\u001c\u000f\u0007Z\u000b@W\r\u001cB\u0014D\u0017\n]N\u000bBW'\u0007J\u0014w\u001c\b\u0016]\u001cK\u001a\u000b";
        objectArray[30] = "\u001b\u001f44/z\u0007\u00056h5n\u0017\u0006}y2}\u0011C5\u007f<{\u0001\u001f64\u0014I\u0011\f'o/j7\u0002=|4h\u0001\u001f2x1j";
        objectArray[31] = "\u0010tV+\u0006a9MJ1\u0004=#YZ2O,$J\\w\u0012*?LP7\u0006a\u0018]M-\b!,\u0003";
        objectArray[32] = "AaU85,]{Wd/8Mx\u001cu+0K}F8&)G=`c41Kazw$2oC{";
        objectArray[33] = "VA^\u00144\u001bJ[\\H.\u000fZX\u0017Y*\u0007\\]M\u0014'\u001eP\u001dJC5\u001a\\^\u0017s\u000e\u001b]~XT'\t\\A";
        objectArray[34] = "_\u0002\u001ak+x_\u0002\r7'wEI\r)'bB8\\p~\"";
        objectArray[35] = "FsI-\u0018\bFs^q\u0014\u0007\\8^o\u0014\u0012[I\b1@Q";
        objectArray[36] = "\u000b5\n$q\t\u000b5\u001dx}\u0006\u0011~\u001df}\u0013\u0016\u000fL?*Q";
        objectArray[37] = "2!\u0006\u001c\u007fbG\u0001\r\u0013n-&\u000f\u0006\u0018jwR";
        objectArray[38] = "f=\\+\u000b\u001d\u0013\u001dW$\u001aRr\u0013\\/\u001e\b\u0006";
        objectArray[39] = "et\u0004\u0006Os=q\u0007\u0006=y3y3EWK2i\u0014Y[\u007f$\u0015\r\u0004\u0005{2tU\u0004G,_{\u000e_^)$$\u000bEW\u0010";
        objectArray[40] = "}\n?\u0007Jf.\u000fd\u0001$!{\u0010)\u000fc1\u0012M/\u0012\u001c0+\u0011o\u0019E_}\n?\u0007Jf.\u000fd\u0001$";
        objectArray[41] = "\u0013l\u0011drlG'I\u0000Z\tF/\u001fj26\u00182G>";
        objectArray[42] = "r;\u0003Hm~s4^K\u0012tx%\u0000^~F/f^\b)\u0011z'\u000b\\|()\"PZ\u0012vw:\u0011F}wxg\u00129";
        objectArray[43] = "\u0014\u0007\u0000DKj\b^\t\u0017(5\u001c\u001e9\tD\u001f\u0018\u0004\u0010\u001bE q\u0004\u0014\u000fY$\bSH\u001f\u0013Z";
        objectArray[44] = "R*GNk5\n/DN\u00199\u00057u\u0019}+\u0005K\u0010@u?X-W\u001dy6h";
        objectArray[45] = "}M]\u007fp;sVRuIypJf}1bt\u007fK}.}pZ/'3s{W\u001ep&`z6Ob;d$\u000fAy4n\u001d";
        objectArray[46] = "\u001at`O\u001bv_fe\u0012*\"LsxEF\u0010\u00186&\u001f\u0016G\u001dbeGSy\u00184eR*z\u001eo(S\u0010'Gf&\"";
        objectArray[47] = "~b&f\u0002Z;\u007f?`cD.o\u001cf\u0004@ ^0~\u0002W\"~-\u0002]Q2u73\nD!tV=\rT\u007fol3\u0013@;\u0013";
        objectArray[48] = "Rl4ek\n\\w;oRH_k\u0018b)RXv\"b.B2vwm-C\u000bm%:/3Rl4ek\n\\w;oR";
        objectArray[49] = "LM,l\u0010\u0006\r\u001d:f{\n\u0011\u0002;\u001c@\\\u0010\u001bwz\u0007\u0001\u001c\u0012G";
        objectArray[50] = "\r|\u0015\tbQ\u001b(\u0004[\u001f\u03f2a%\u0019MqFQv\u0015\nz;\u000f!\u0018U&@P$\u0002\\\u001f";
        objectArray[51] = "\u0013e(\u0004\u00198\u001d~'\u000e n\u001eb\u0004\u000bD|\u001eD\u0015( 8\bnb\r\u0019dHe;b";
        objectArray[52] = "`?\u000fH@sa0RK?yj!\f^SK=bR\b\u0001\u001ca$\u001e\u0005\u0004p?3U\u0000?{e>\u001dFPzjc\u001e9";
        objectArray[53] = "K[ybrq\u001f\u0010!\u0006c\u0014DX#cpnB\u001cc7\n~\u0014_{|pxP\u001f/\u0006";
        objectArray[54] = "u^=E{:r\\v\f\u0005-xR`\u0010l!A\\`\u0000hG!Ou\u001bdvvZf\u001a\u0005";
        objectArray[55] = "[rMIJ>\\,[\f 9N1IUL\u000b\u001fv\u0015\r\u0018\\L3BWNe\u001f6\u0019Q ;A.XMO:Ns[2";
        objectArray[56] = "G$&06LI:2tJ\u0017\u0004'#e6\u0011\u0002Ji3!\u0006\u0013 (c7\fx";
        objectArray[57] = "]CoRX\u001b\r\nl\u0017h\u0013[\u000eiH\u0004!\u000fK1\u0016Pv\r\tqBYGH\u001bt\u001fh";
        objectArray[58] = "\u001eb\u000fX)TJ)W<\u01101K!\u0001Vi\u000e\u0015<Y\u0002";
        objectArray[59] = "9&%+XC7,&f U0)xo\\B'\u001dth\\N;)b\u0014E\u0013e-tu\u001d\u0013'z\u0019zFH>\u007fb%CR7F";
        objectArray[60] = "V\u0001\u0010dWA\u0017Q\u0006n<K\u000fE=yLWf\u0000\u0001eZJWW\u0014v[+";
        objectArray[61] = "\u0015|~\\3FB n\u0016M^\bMe@(R8vaJ7d\u0002wn@!?MktK,\u000e\u001a~gJM";
        objectArray[62] = "(Q\u0004YW*|\u001a\\=\u01e3OtU\fDD-3P\u001eV";
        objectArray[63] = "@zT@n8\u00141\f$\u0514]\u001c8C\u001cyd@xHE";
        objectArray[64] = "E7M=&@\u001b \u00068\u001dIN2_fq{\u0018p\u0006:,,\u001a5O9r\u0015FuD`\u001dJZ<\u0003:q\u0014Mw\u0006\u0001";
        objectArray[65] = "[_\u00007\u001b\u001c\u000bAUztM4P\u0014-\u0011\u000f\r\u0003\u0011v\u0017a[A\u0001#\u001aX\bDZ%t";
        objectArray[66] = ".]h\u000bZY C|O&\n}_\u0017\f\u0016\u000fx\u0003qKK\u0003q3)MW\u0005p\u0002~XD\u0004\u0011";
        objectArray[67] = "G6vnqs\u001f3un\u0003\u03cb}i`!eqL>u2d\u0010";
        objectArray[68] = "eDv9L5bF=p26fK2lu&\u000f\u00115pT)>F cUHeDv9L5bF=p2";
        objectArray[69] = "_~\u0012hEE\u000f>\u0014<{NS}&a\u0000^D`\u0012p\u001aRX\u0001\u0005r\u0010PP8VwKV>o\fk\u0018\fE0\tq\u00115";
        objectArray[70] = "\u0007pe[\u001f\tS;=?\u04aalR3kU_S\f.3\u0001";
        objectArray[71] = "\u0010\u001b[W{?O^PFG @JMW\u0010w\u0019\u0018\u0016\u0003G\u007fS[[^ #\u001f\u0017U";
        objectArray[72] = ")O1O99(@lLF3#Q2Y*\u0001w\u0015b\u0003|V6\u00126E,41L \u0000F1,N#A)0#\u0013 >";
        objectArray[73] = "5Fl\rJ/a\r4i\u04d1J`\u0005b\u0003\nu>\u0018:W";
        objectArray[74] = ";?5\u001c\u0011'4l-\u001c!aX>!\nD#am$QBM7/4\u0004Otd*o\u0002!";
        objectArray[75] = "\u0019\u001c-\u000f?\u001a\u000fH<]B\u038fuE!K,\rE\u0016-\f'p";
        objectArray[76] = "z60\u0017lv}+5\u0014\u001d\"v7o\u001bJu-g5F\u001d!{ak\u0006'&fdh";
        objectArray[77] = ":YZYV\u0011dN\u0011\\m\u0013=ML\t:G`\u001b\u0016]m\u001b%R\u0014^\u0001E2\u0019\u0011";
        objectArray[78] = "\u000bR\\\u001dzq_\u0019\u0004y\u027b\u0014\u000e\u0010I\u001f;-\u0000\u000bF\u0015";
        objectArray[79] = " )i\u000eCvs,2\b-1&3\u007f\u0006j!On?\u0004T$-):\u0016FO )i\u000eCvs,2\b-";
        objectArray[80] = "\f\u0010N\"Z\\\u000bNXg0[\u0019SJ>\\iH\u0014\u0016f\u000b>\u0013MI(OQ\u0012B\u0014+0";
        Object[] objectArray2 = objectArray;
        objectArray[81] = "\u0006\u001e\u0004S\u000e\u0015\b\u0000\u0010\u0017rS^9\u0001\u0015\u001b^9\t\u0006R\u0010\u0013Y\u0017B\u000b\n/@\rF\rNO^I\u001f\u0017r";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ShortListHudElementImpl.S(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                ShortListHudElementImpl.w[n] = clazz = Class.forName(J[n]);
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
        Field field = ShortListHudElementImpl.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ShortListHudElementImpl.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ShortListHudElementImpl.S(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = J[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElementImpl.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElementImpl.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElementImpl.w(clazz3, string2, clazz2)) != null) {
                    ShortListHudElementImpl.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElementImpl.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElementImpl.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElementImpl.T(328289774953877L, 0L);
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
        Method method = ShortListHudElementImpl.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ShortListHudElementImpl.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ShortListHudElementImpl.S(l, l2);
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
                clazz3 = ShortListHudElementImpl.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElementImpl.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElementImpl.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElementImpl.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElementImpl.T(328289774953877L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElementImpl.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElementImpl.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElementImpl.T(328289774953877L, 0L);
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
            if (c == '\u00cb' || c == 'p' || c == '\u00eb' || c == '\u00ba') {
                field = ShortListHudElementImpl.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ShortListHudElementImpl.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ShortListHudElementImpl.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite q(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


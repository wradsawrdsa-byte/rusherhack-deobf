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
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2611;
import net.minecraft.class_265;
import net.minecraft.class_3908;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.events.game.EventImpl3;
import org.rusherhack.client.impl.invoke43;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class GhostHand
extends ToggleableModule {
    private final ColorSetting invoke64;
    private final BooleanSetting field476;
    private final ColorSetting method12;
    private List<class_2586> field399;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    @Subscribe
    private void invoke116(EventImpl3 object) {
        long l = a ^ 0x600D60A522ECL;
        GhostHand module_83DB6A = object2;
        Object object2 = object;
        object = module_83DB6A;
        float f = ((EventImpl3)object2).field448();
        class_243 class_2432 = Globals.mc.field_1724.method_5836(f);
        Object object3 = Globals.mc.field_1724.method_5828(f);
        double d = PlayerUtils.getBlockReach();
        object3 = class_2432.method_1031(((class_243)object3).field_1352 * d, ((class_243)object3).field_1351 * d, ((class_243)object3).field_1350 * d);
        object3 = GlobalsImpl11.method18(new class_3959(class_2432, (class_243)object3, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, Globals.mc.field_1724), (Predicate<class_2338>)((Object)((class_3959)((Object)((Predicate<class_2338>)class_23382 -> {
            block2: {
                boolean bl;
                Iterator<class_2586> iterator;
                long l = a ^ 0x50FE7337EEC7L;
                GhostHand module_83DB6A = iterator;
                iterator = module_83DB6A.field399.iterator();
                int n = AutoEat.invoke21();
                block0: while (true) {
                    if (!iterator.hasNext()) break block2;
                    bl = ((class_2586)iterator.next()).method_11016().equals(class_23382);
                    do {
                        if (!bl) continue block0;
                        bl = 2 ^ 3;
                    } while (n != 0);
                    break;
                }
                return bl;
            }
            return false;
        })))));
        try {
            if (((class_3965)object3).method_17783() == class_239.class_240.field_1332) {
                Globals.mc.field_1765 = object3;
            }
        }
        catch (class_151 class_1512) {
            throw GhostHand.a(class_1512);
        }
    }

    public GhostHand() {
        super("GhostHand", "Allows you to interact with blocks through walls", ModuleCategory.PLAYER);
        long l = a ^ 0x37C965948FD4L;
        GhostHand module_83DB6A = this;
        long unused0 = 0xAAA5369555AA42AL ^ l;
        long unused1 = 0x2A3224CF12ED6487L ^ l;
        GhostHand module_83DB6A2 = this;
        long unused2 = 0x18F6EE771C80AEB1L ^ l;
        module_83DB6A.field476 = new BooleanSetting(ItemUtils.$("Render"), (2 ^ 3) != 0);
        GhostHand module_83DB6A3 = this;
        long unused3 = 0x1BB6EC678EC77A5EL ^ l;
        module_83DB6A2.invoke64 = new ColorSetting(Pair.$("j'E'["), ColorUtils.transparency(Color.RED, (float)((Color)0.2f)));
        GhostHand module_83DB6A4 = this;
        long unused4 = 0xAC65F9694B63E60L ^ l;
        module_83DB6A.method12 = new ColorSetting(ItemUtils.$("SelectedColor"), ColorUtils.transparency(Color.GREEN, (float)((Color)0.2f)));
        GhostHand module_83DB6A5 = this;
        GhostHand.d("\u00c6", (Object)module_83DB6A, new ArrayList(), (long)-1459412113341712833L, (long)l);
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = GhostHand.d("T", (Object)this, (long)-1460029919515318028L, (long)l);
        settingArray[4 ^ 5] = GhostHand.d("T", (Object)this, (long)-1463601169422653540L, (long)l);
        GhostHand.d("P", (Object)GhostHand.d("T", (Object)module_83DB6A, (long)-1459214360637980416L, (long)l), (Object)settingArray, (long)-1466097984582807450L, (long)l);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[3 & 4] = GhostHand.d("T", (Object)this, (long)-1459214360637980416L, (long)l);
        GhostHand.d("P", (Object)this, (Object)settingArray2, (long)-1459962817597193618L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field205(EventRender3D iterator) {
        block16: {
            long l = a ^ 0x48C1E21BA6D7L;
            int n = invoke43.invoke21();
            GhostHand module_83DB6A = callSite2;
            try {
                if (!((Boolean)((Setting)((Object)GhostHand.d("T", (Object)module_83DB6A, (long)-4414465184701519869L, (long)l))).getValue()).booleanValue()) {
                    return;
                }
            }
            catch (class_151 class_1512) {
                throw GhostHand.d("H", (Object)class_1512, (long)-4414340968353880643L, (long)l);
            }
            IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
            iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
            iterator = GhostHand.d("T", (Object)module_83DB6A, (long)-4414548656782155972L, (long)l).iterator();
            Iterator iterator2 = iterator;
            while (iterator2.hasNext()) {
                int n2;
                boolean bl;
                boolean bl2;
                double d;
                double d2;
                double d3;
                CallSite callSite;
                IRenderer3D iRenderer3D2;
                block19: {
                    GhostHand module_83DB6A2;
                    block20: {
                        int n3;
                        class_2586 class_25862;
                        block17: {
                            block18: {
                                class_25862 = (class_2586)iterator.next();
                                CallSite callSite2 = GhostHand.d("P", (Object)class_25862, (long)-4417909075768377877L, (long)l);
                                if (n != 0) break block16;
                                class_239 class_2393 = Globals.mc.field_1765;
                                try {
                                    try {
                                        try {
                                            try {
                                                n3 = class_2393 instanceof class_3965;
                                                if (n != 0) break block17;
                                                if (n3 == 0) break block18;
                                            }
                                            catch (class_151 class_1513) {
                                                throw GhostHand.d("H", (Object)class_1513, (long)-4414340968353880643L, (long)l);
                                            }
                                            n3 = ((class_3965)class_2393).method_17777().equals(callSite2);
                                            if (n != 0) break block17;
                                        }
                                        catch (class_151 class_1514) {
                                            throw GhostHand.d("H", (Object)class_1514, (long)-4414340968353880643L, (long)l);
                                        }
                                        if (n3 == 0) break block18;
                                    }
                                    catch (class_151 class_1515) {
                                        throw GhostHand.d("H", (Object)class_1515, (long)-4414340968353880643L, (long)l);
                                    }
                                    n3 = 3 >> 1;
                                    break block17;
                                }
                                catch (class_151 class_1516) {
                                    throw GhostHand.d("H", (Object)class_1516, (long)-4414340968353880643L, (long)l);
                                }
                            }
                            n3 = 0;
                        }
                        int n4 = n3;
                        try {
                            try {
                                iRenderer3D2 = iRenderer3D;
                                callSite = GhostHand.d("P", (Object)GhostHand.d("P", (Object)class_25862, (long)-4413775839881637341L, (long)l), (Object)GhostHand.d("T", (Object)Globals.mc, (long)-4420785944654785057L, (long)l), (Object)callSite2, (long)-4417750740601532962L, (long)l);
                                double d = ((class_2382)((Object)callSite2)).method_10263();
                                d = ((class_2382)((Object)callSite2)).method_10264();
                                d = ((class_2382)((Object)callSite2)).method_10260();
                                boolean bl = 5 >> 2;
                                bl = bl;
                                bl = bl3;
                                n2 = n4;
                                if (n != 0) break block19;
                                module_83DB6A2 = module_83DB6A;
                                if (n2 == 0) break block20;
                            }
                            catch (class_151 class_1517) {
                                throw GhostHand.d("H", (Object)class_1517, (long)-4414340968353880643L, (long)l);
                            }
                            n2 = ((ColorSetting)((Object)GhostHand.d("T", (Object)module_83DB6A2, (long)-4417114838011457889L, (long)l))).getValueRGB();
                            break block19;
                        }
                        catch (class_151 class_1518) {
                            throw GhostHand.d("H", (Object)class_1518, (long)-4414340968353880643L, (long)l);
                        }
                    }
                    n2 = ((ColorSetting)((Object)GhostHand.d("T", (Object)module_83DB6A2, (long)-4413649068273188361L, (long)l))).getValueRGB();
                }
                iRenderer3D2.drawShape((class_265)((Object)callSite), d3, d2, d, bl, bl2, (int)((class_265)n2));
                iterator2 = iterator;
            }
            iRenderer3D.end();
        }
    }

    @Subscribe
    private void field232(EventUpdate object) {
        long l = a ^ 0x789BAECB29EBL;
        GhostHand module_83DB6A = object2;
        Object object2 = object;
        object = module_83DB6A;
        ((GhostHand)object).field399 = ((GhostHand)object).field557();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List<class_2586> field557() {
        Iterator<class_2586> iterator;
        long l = a ^ 0x651F04D45D1EL;
        GhostHand module_83DB6A = this;
        ArrayList<class_2586> arrayList = new ArrayList<class_2586>();
        int n = AutoEat.invoke21();
        Iterator<class_2586> iterator2 = iterator = WorldUtils.getBlockEntities(3 >> 1).iterator();
        while (true) {
            CallSite callSite;
            block26: {
                int n2;
                block24: {
                    block25: {
                        Object object;
                        block22: {
                            block23: {
                                if (!iterator2.hasNext()) {
                                    return arrayList;
                                }
                                object = iterator.next();
                                try {
                                    try {
                                        if (n != 0) break block22;
                                        if (object != null) break block23;
                                    }
                                    catch (class_151 class_1512) {
                                        throw GhostHand.a(class_1512);
                                    }
                                    iterator2 = iterator;
                                    continue;
                                }
                                catch (class_151 class_1513) {
                                    throw GhostHand.a(class_1513);
                                }
                            }
                            object = this;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        n2 = object instanceof class_3908;
                                        if (n != 0) break block24;
                                        if (n2 != 0) break block25;
                                    }
                                    catch (class_151 class_1514) {
                                        throw GhostHand.a(class_1514);
                                    }
                                    n2 = this instanceof class_2611;
                                    if (n != 0) break block24;
                                }
                                catch (class_151 class_1515) {
                                    throw GhostHand.a(class_1515);
                                }
                                if (n2 != 0) break block25;
                            }
                            catch (class_151 class_1516) {
                                throw GhostHand.a(class_1516);
                            }
                            iterator2 = iterator;
                            continue;
                        }
                        catch (class_151 class_1517) {
                            throw GhostHand.a(class_1517);
                        }
                    }
                    try {
                        callSite = GhostHand.d("P", (Object)this, (long)4141414744845583906L, (long)l);
                        if (n != 0) break block26;
                        double d = (double)GlobalsImpl12.field435((class_2382)((Object)callSite)) - 1.74 - PlayerUtils.getBlockReach();
                        n2 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                    }
                    catch (class_151 class_1518) {
                        throw GhostHand.a(class_1518);
                    }
                }
                try {
                    if (n2 > 0) {
                        return arrayList;
                    }
                }
                catch (class_151 class_1519) {
                    throw GhostHand.a(class_1519);
                }
                callSite = GhostHand.d("P", (Object)this, (long)4141414744845583906L, (long)l);
            }
            try {
                if (GhostHand.d("H", (Object)callSite, (4 ^ 5) != 0, (2 & 5) != 0, (double)PlayerUtils.getBlockReach(), (long)4141246545582798266L, (long)l) == null) {
                    iterator2 = iterator;
                    continue;
                }
            }
            catch (class_151 class_15110) {
                throw GhostHand.a(class_15110);
            }
            arrayList.add((class_2586)this);
            iterator2 = iterator;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6414;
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
                throw new RuntimeException("org/rusherhack/client/impl/GhostHand", exception);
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
            GhostHand.c[n2] = GhostHand.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = GhostHand.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/GhostHand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 19;
            case 1 -> 17;
            case 2 -> 62;
            case 3 -> 37;
            case 4 -> 2;
            case 5 -> 47;
            case 6 -> 21;
            case 7 -> 46;
            case 8 -> 11;
            case 9 -> 3;
            case 10 -> 30;
            case 11 -> 38;
            case 12 -> 41;
            case 13 -> 18;
            case 14 -> 61;
            case 15 -> 45;
            case 16 -> 23;
            case 17 -> 56;
            case 18 -> 4;
            case 19 -> 32;
            case 20 -> 40;
            case 21 -> 33;
            case 22 -> 27;
            case 23 -> 36;
            case 24 -> 60;
            case 25 -> 22;
            case 26 -> 53;
            case 27 -> 16;
            case 28 -> 10;
            case 29 -> 31;
            case 30 -> 58;
            case 31 -> 59;
            case 32 -> 26;
            case 33 -> 9;
            case 34 -> 8;
            case 35 -> 54;
            case 36 -> 51;
            case 37 -> 20;
            case 38 -> 0;
            case 39 -> 35;
            case 40 -> 12;
            case 41 -> 49;
            case 42 -> 14;
            case 43 -> 28;
            case 44 -> 42;
            case 45 -> 6;
            case 46 -> 15;
            case 47 -> 57;
            case 48 -> 24;
            case 49 -> 43;
            case 50 -> 48;
            case 51 -> 34;
            case 52 -> 63;
            case 53 -> 52;
            case 54 -> 50;
            case 55 -> 29;
            case 56 -> 44;
            case 57 -> 55;
            case 58 -> 7;
            case 59 -> 39;
            case 60 -> 13;
            case 61 -> 1;
            case 62 -> 25;
            default -> 5;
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
        GhostHand.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u007fX[xA}cBY$[isA\u00125_auDHxZe`F\u0012\u0198";
        objectArray[1] = "OSr\u001d`\u001eQ[hR\u0002\u0002VF";
        objectArray[2] = "DoG\u0016\u001c4XuEJ\u0006 Hv\u000e[\u0002(NsT\u0016\u000f1B3R]\u0000%No\u000eq<$EyEJ\u000b3\u0018Y";
        objectArray[3] = Void.TYPE;
        GhostHand.g[3] = "java/lang/Void";
        objectArray[4] = "^\u0010^jN5^\u0010I6B:D[I(B/C*\u0018w\u0010d";
        objectArray[5] = "P\u0016\u0013s\\\r[\u0019\u0002<=\u0003P\u0012\u0006f";
        objectArray[6] = Boolean.TYPE;
        GhostHand.g[6] = "java/lang/Boolean";
        objectArray[7] = Integer.TYPE;
        GhostHand.g[7] = "java/lang/Integer";
        objectArray[8] = "A8!1fx]\"#m|lM!h|{\u007fKd5z`yG$!1GhZ>/qs";
        objectArray[9] = "hR@\u000f1PtHBS+DdK\tB,Wb\u000eTD7QnN@\u000f\u0001JhLB@-vbTSH-B";
        objectArray[10] = "D\r\u0016PYmD\r\u0001\fUb^F\u0001\u0012UwY7PK\f2";
        objectArray[11] = "R+Bh)PR+U4%_H`U*%JO\u0011\u0004p|\t";
        objectArray[12] = "Vv_pcdH~E?\u0004eYeHe\"c";
        objectArray[13] = "IO0;QhUU2gK|EVyvOtCS#;BmO\u0013$pWiOS0;`rJR%FFiRT9r";
        objectArray[14] = "\u0001\u000emJ<]\u001d\u0014o\u0016&I\r\u0017$\u0007\"A\u000b\u0012~J'E\u001e\u0010$\u027c";
        objectArray[15] = "vYk\u00103\u001avY|L?\u0015l\u0012|R?\u0000kc,\u000fn";
        objectArray[16] = "ONRsd\"ONE/h-U\u0005E1h8Rt\u0010n1";
        objectArray[17] = "\n}S\u0000vW\u0001rBO\u001aT\u000fp@\u00006";
        objectArray[18] = "?8(|\u00145?8? \u0018:%s?>\u0018/\"\u0002ndL";
        objectArray[19] = Double.TYPE;
        GhostHand.g[19] = "java/lang/Double";
        objectArray[20] = "cl\n_g\b\u007fv\b\u0003}\u001couC\u0012y\u0014ip\u0019_t\re0\b\u0007p\u0013xmC\u0003p\u0013h{\u001f_P\u000bip\u0019#p\u0013h{\u001fBQ";
        objectArray[21] = "^[M]Q)^[Z\u0001]&D\u0010Z\u001f]3Ca\u000b@\u0005";
        objectArray[22] = "R'}]SRR'j\u0001_]Hlj\u001f_HO\u001d=F\u0006\f";
        objectArray[23] = "rFD\u0000\u001fUrFS\\\u0013Zh\rSB\u0013Oo|\u0001\u0017@\u000e";
        objectArray[24] = "i\u001a\u0006^},i\u001a\u0011\u0002q#sQ\u0011\u001cq6t AI&p";
        objectArray[25] = "k2<~%\u0019w(>\"?\rg+u3;\u0005a./~6\u001cmn\u001c<8\u000ee,(";
        objectArray[26] = "\u0011D82w>\u0011D/n{1\u000b\u000f/p{$\f~})+";
        objectArray[27] = "f\u0018hk<\u0019f\u0018\u007f70\u0016|S\u007f)0\u0003{\"/|dI,\u001ep$\"\u0003WO(w";
        objectArray[28] = "\\?\u0011S\u0018\u0000\\?\u0006\u000f\u0014\u000fFt\u0006\u0011\u0014\u001aA\u0005WNLMQ6\u0004\u000e\u00066\u0000nU";
        objectArray[29] = "f3\u0011H6]z)\u0013\u0014,Ij*X\u0005(Al/\u0002H\u0402";
        objectArray[30] = "GM>vHnGM)*Da]\u0006)4DtZwya\u0010>";
        objectArray[31] = "B0?sNe\\8%<\u0006eF2={\u000f~\u0006\u0001;w\u0004yK0=w";
        objectArray[32] = "\bns;\u0005?\bndg\t0\u0012%dy\t%\u0015T5![";
        objectArray[33] = "/nT(\u0005A/nCt\tN5%Cj\t[2T\u00172^";
        objectArray[34] = Float.TYPE;
        GhostHand.g[34] = "java/lang/Float";
        objectArray[35] = "M\u001eT\u0000;PM\u001eC\\7_WUCB7JP$\u0013\u0017c\u0000\u0007\u0018LO%J|H\u0019\u0018f";
        objectArray[36] = "cVQ2Mz\u007fLSnWnoO\u0018\u007fSfiJB2Vb|H\u0018yIjbPE2XnaA\u0018\u0180";
        objectArray[37] = "\u0012*FX^\u0010\u000e0D\u0004D\u0004\u001e3\u000f\u0015@\f\u00186UXM\u0015\u0014vT\u0002E\t\u000evq\u001aM\u001c\u0018*t\u0002E\t\u000e";
        objectArray[38] = "Ic[\u0004jRUyYXpFEz\u0012IwUC?I^qKU?lKqU";
        objectArray[39] = "kY\u0018\rl``V\tB\u0011xsQ\u0000\u000b";
        objectArray[40] = "9wh\u001c\u001b<\u0010Nt\u0006\u0019`\nZd\u0005Rq\rIb@\u000fw\u0016On\u0000\u001b<1^s\u001a\u0015|\u0005\u0000";
        objectArray[41] = "\u001e\u001a\u0016\u0018\u000f\u0000\u0002\u0000\u0014D\u0015\u0014\u0012\u0003_U\u0011\u001c\u0014\u0006\u0005\u0018\u001c\u0005\u0018F\u0004B\u0014\u0019\u0002F8B\u0018\u0018$\u001c\u0018Z\u000e";
        objectArray[42] = "Op\f$#(Sj\u000ex9<CiEi=4El\u001f$0-I,\ro0)Up\u000e$<2Dw\u0007o\u007f\u0010Of\u001ef4";
        objectArray[43] = "7_u-&\u007f\u001efi7$#\u0004ry4o2\u0003a\u007fq24\u0018gs1&\u007f?vn+(?\u000b(";
        objectArray[44] = "Mh/1\u0007;Qr-m\u001d/Aqf|\u001a<G4=k\u001c\"Q4\u000bp\u0019!PO<v\u0019=";
        objectArray[45] = "&<\u001csgb;)DQ&o#/";
        objectArray[46] = "E\bPh'{Y\u0012R4=oI\u0011\u0019%9gO\u0014Ch4~CTQ#4z_\bRh8aN\u000f[#{CE\u001eB*0MK\u000eR!:|S";
        objectArray[47] = "'6\fC!/;,\u000e\u001f;;+/E\u000e?3-*\u001fC\u0099";
        objectArray[48] = "=y\u0012s8\u0010!c\u0010/\"\u00041`[>&\f7e\u0001s\b";
        objectArray[49] = "\u0007&\u000b+yl\u0007&\u001cwuc\u001dm\u001ciuv\u001a\u001cM6,7";
        objectArray[50] = "Od|/2\u0015S~~s(\u0001C}5b,\tExo/!\u0010I8nu)\fS8Ln2\fDCoh,\u0013";
        objectArray[51] = "\u001cXl)\u00173WJ.4w=CJ\u0013v\u00133IHr%I9C&";
        objectArray[52] = ",a\u0000[Cz&`\u0003^xqol\tZ\u0003\u001c-q\u0018PFwlw\u0019Ax sj\u0001A\u0003a+-\u001f>";
        objectArray[53] = "\u00117r/>HB?.\"^J@\"E14xA2b-8LWNc}=CR,pp8X,tz/2MM' %8#";
        objectArray[54] = "Gede9/\u0012m\u007f/\u0006'Ecz9j\u0015\u0011 %n=BJ|$bt{Yey3\u0006";
        objectArray[55] = "b\u001a\u0012:\u0000&\u007f^\u000fn;\u0181\u0001C[f]0;D[hGOeW\u00055At~M\u001a{; {YP:VusB\u001a\u0005";
        objectArray[56] = "1'\u0017Ox|.gXDA-J,\u0003\u0011\u007fkzj\nJ%\u00010=S\u0014+1v4\bNA";
        objectArray[57] = "]\u000bX8\rt\u000e\u0003\u00045mp\r\u000ej2\tb\rr\u000f;\u0015q^\u0019N=\u0014``";
        objectArray[58] = "r+\u0013su?e(\u0005s\u0013&yh\u001a\u007f\u007f\u0014)$A&\u0013%m%\u0011s}*kyB\u0018v8{yC\u007fy}svz";
        objectArray[59] = "\u0015\u0004B\u0002VY\u001a\u0006\u0017\u001d7UI\u001e-\u0016SGI8<57\u0007\u0014\u001c\u0011\r]\u0001^[\n\u007f";
        objectArray[60] = "1pe#K\u00106\"/&p\u016bX!o$\u0012]2'%c\t/";
        objectArray[61] = "\rxT\u0003$1\u001f{\u000b\u0014\u001f9\u0005zR\u0001HnZ'\tmu:\u0016|ZW\">\u0018*";
        objectArray[62] = "\rhd\rf0\u001akr\r\u0000)\u0006+m\u0001l\u001bVg7V\u0000*\u0012ff\rn%\u0014:5fe7\u0004:4\u0001jr\f5\r";
        objectArray[63] = "o~3\u001eWh`;;\u0011njgy<\u0014\u0002X3=gJncv~:\u0017^17{7s\u0002sqc8CP2tn\\\u001f\u0012tlalMSqa\u00059\b\u0001b3b6M\tm\n";
        objectArray[64] = "w7l\u0004W0o=f5\u04c2K,0fMX(*;'\f)";
        objectArray[65] = "PYc}\u00124K\bv#h7\\P}p\u0001;e^}`\u0005]\u0007Rb|\u0017&F\n%bh";
        objectArray[66] = "LPzl>[J[;-OY\tWp}3_\u000f::owZMH3. Vu";
        objectArray[67] = "\u001b\u001ai\u000ey\u0017\u0014_a\u0001@\u001e\u001f\fb\u000f\u0017IE\\?c,\f\u0005\u0007bS~M\u0000\n";
        objectArray[68] = "wk\u0005\u0017LYm;\u0014\u0002 Us?\u001d\u0003X@s;\u001d\u0013Q)w8\u001f\u001a\u001fP4h\u0012\u0003 Opg\u0010\u0013N@v;Cx^Gm4D\u0001\u001d\u0017`-{";
        objectArray[69] = "j}\u001dX\u0002+)-\u0010A=\u001dN^4|=,zw\u001b\u0005Do*z\u0002";
        objectArray[70] = "]PAu\u0001\r\u0000\bK&\u007f\r]\u0015r%\u0019\u000e]\u0013E2\u007f[N\u0016M(\u001c\u0010\\TPH";
        objectArray[71] = "G0nGREU31PiMO2hE>\u001a\u0011a1)\u0004^\u00155o@\u0003M\u001e5";
        objectArray[72] = "IrZ%c_N{U$\ndrT:\u0002P<IrZ%c_N{U$";
        objectArray[73] = "/\u0010\r\u0017\u000b* U\u0005\u00182#+\u0006\u0006\u0016etqVXz^11\r\u0006J\fp4\u0000";
        objectArray[74] = "F}ahKpL|bmps\u0011qaj\u001cAE5;3K\u0016A=\u007fo\u0002|Gw8tp";
        objectArray[75] = "\u0007:;\u001d{-Zb1N\u0005-\u0007\u007f\u0017Iy8\u000bs\t\\l)\t\u0003<G9$\ra=\u001bn)j";
        objectArray[76] = "z\u001fouk9i\u00062$\u0019ny\u00115%N9#GkI{c&@#phz{\u0011";
        objectArray[77] = "S!\u0016cQ1Hp\u0003=+&Q+\u0011nl68s\txJ'C2Q?TXS!\u0016cQ1Hp\u0003=+";
        objectArray[78] = "#W\u001ak&2mTM.T\u0415SFL)8o+QDi-\u000e5N\u0010}?`:HL.T";
        objectArray[79] = "b-NJpS`+\u001aV\u000f\u044c\u001a&\r\u0007d\u0007t)\u000b[7l";
        objectArray[80] = "\u0001\u00064R\u0000(\u0016XgTz(\u0014\u001c@\f\u001d,\u001a:g\u0001\u0011'y\fv\u0013\u001c#I^7\u0016\u0011G";
        objectArray[81] = "I$*wo,Q. FxWJt.{~m\u0014to\u007f\u00116\u00167m)+h\u0016viF";
        objectArray[82] = "b\u000eQ\u0003;cb\u0006Q\u001bIw\u001b\u0005PIw1+CY\u0012-[a\u0014\u0000L#k'\u001d[\u0016I";
        objectArray[83] = "&\u001cK\u0003L.}\nF\u0004|-&\u000bI\u0012+z|Z\u001d~\u001d9!\u001b\u001d\u0013F/,\u001c";
        objectArray[84] = "tiEUk\u0004lcOd\u03c1\u007f/nO\u001cd\u001c)e\u000e]";
        objectArray[85] = "r\u0003\b\u0017gPx\u0002\u000b\u0012\\S%\u000f\b\u00150aqKRLd6uC\u0016\u0010.\\s\tQ\u000b\\";
        objectArray[86] = "-4x`vS?7'wM[%6~b\u001a\f{a&\u000e+\n-0|r<\t;0";
        objectArray[87] = "vZ(pN~nP\"A\u0461\u0005*U\"&M=kE3!";
        objectArray[88] = "\u000fg4o\u000fb\u0003~0;0r\u0013}\u00016Wv\u001dL-.Qa\u001fl0R\fx\u0005`4)M B~KkZm\u0006p(mQ,G\u0001";
        objectArray[89] = "T\u0004hX\u0005,\u0015]0\u001fd8\u0006\u0019aF\b\nR\\9\u0018\\][Yx\\\u00041\u000f^aJd";
        objectArray[90] = "\u000e\u001fBpbs\u0007^\u0015|ZgS\u0014\u0006\u0012aaF\nDy gG\u001bz";
        objectArray[91] = "@]\u0018\\9TXW\u0012m\u02d7/\u0013VS\u0010&L\u001cT\u0006\u000f";
        objectArray[92] = "A?\u0017!)\u000b\u0006~W#@KP)Od<\\G\u001dCc<P[)U\u001f=\u0000^&P}.\r[=.%$RQ(Ov~X[F";
        objectArray[93] = "\u001aV\\$d~\u0013\u0017\u000b(\\lCV\"+,p*\u0011\u0001==sQPYz#\f";
        objectArray[94] = "y\u0003\nR0*vF\u0002]\t#}\u0015\u0001S^t'E]?e1g\u001e\u0001\u000f7pb\u0013";
        objectArray[95] = "<\u0015\u0015P\u001cNw\u0007WM|A\u007f\u0002\u0015n\u001cD}\u0006j^\u0018\u0012>\u0005\u0014K\u001eV9k\u0006I\u0007Ka[T\b\u0002F\u0005\u0007\u0016N\u001aI5UWK\u0017-i\u0017\u0011S\u0018\u001d;V\u0014^|\u0011`\u0010\u000bJ\u0007P8W\u00155@H~\n\u0015N\u0001\u00109\u0014j\bLSg\u0019\u0000\u000e\u0006\u0014|kPQ\u001fAk\n\u0003\u000b\u0015K\u0005";
        objectArray[96] = ">X\\:kZ}\bQ#Ty\rz8&:G\"\tAejJ;";
        objectArray[97] = "\u0013Rf\u0010\u0000zX@$\r`sGCx\u0013`wM\u0010\u007f\u0012\u0002v\u0011GruZ}I@w\u0014\t'CJ\u0019";
        objectArray[98] = "\t529\u0006\u0012\u000f>sxw\u0018\\3Bz\u0017\t^a);\u0011\bO_~$\f\u0010O$?|K\u000e0";
        objectArray[99] = "=\u0003?1j~r@?#\u0004\u0428M\u0004.1a~+\u000e/2dEq[%0{>0\u0003b.\u0004y(E?.\u007f8p\u0002!Qh96X:a:x3U^>~;v\u00013kv <>";
        objectArray[100] = ")d\u0001~\u0000Th=Y9a@{y\b`\rr/<P>_%,u\bbZC&t\u000bga";
        objectArray[101] = "-@\u0018Ck\t'\u0004\u0015^\u0000\u0016+R\u0003CWAu\u0002Z\u001e\u0000\u001f5@\u000bDq\u0015qM\u0016";
        objectArray[102] = "\u0013\u0003[V~\u000bG\u0004B@\u001e\u0002NCBLr0\u0019\u0001\u0018\u0012.gL\\\u001cJ%\u0000\u0019M^K\u001e]S_G\u0010xWR\\B+u\u0003\u001c\u0004LU`\u0005X\u0003\"";
        objectArray[103] = "I@\u0006*\r+\u001cH\u001d`2#KF\u0018v^\u0011\u001f\u0005G.\rF\u001cJ\u0018t\t \u0016K\u001bq2";
        objectArray[104] = "\u0006'2)pW\u001e-8\u0018\u0158,U,yeoOZ.,z";
        objectArray[105] = "3iCrgri\u007fL<\u000bi8\u0013TbibhuFa6u";
        Object[] objectArray2 = objectArray;
        objectArray[106] = "]\u0004zc\u0010CW\u0005yf+@\n\bzaGr^L 8\u0017%ZDddYO\\\u000e#\u007f+";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GhostHand.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                GhostHand.f[n] = clazz = Class.forName(g[n]);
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
        Field field = GhostHand.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GhostHand.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = GhostHand.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = GhostHand.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GhostHand.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GhostHand.o(clazz3, string2, clazz2)) != null) {
                    GhostHand.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GhostHand.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GhostHand.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GhostHand.D(354630878512376L, 0L);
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
        Method method = GhostHand.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GhostHand.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = GhostHand.C(l, l2);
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
                clazz3 = GhostHand.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GhostHand.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GhostHand.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        GhostHand.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GhostHand.D(354630878512376L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GhostHand.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GhostHand.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GhostHand.D(354630878512376L, 0L);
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
            if (c == 'T' || c == '\u00c6' || c == 'O' || c == 'b') {
                field = GhostHand.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GhostHand.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GhostHand.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/GhostHand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GhostHand.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GhostHand.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


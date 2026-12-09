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
import net.minecraft.class_5498;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinCamera;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$198;
import org.rusherhack.client.impl.Rusherhack$222;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.events.game.EventCancellableImpl18;
import org.rusherhack.client.impl.events.game.render.EventImpl2;
import org.rusherhack.client.impl.events.game.render.Render$17;
import org.rusherhack.client.impl.events.game.render.Render$25;
import org.rusherhack.client.field479;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class FreeLook
extends ToggleableModule {
    private final EnumSetting<Rusherhack$222> string127;
    private class_5498 I;
    private final EnumSetting<Rusherhack$198> Z;
    private final Animation field349;
    private float string110;
    private float field375;
    private final BooleanSetting field306;
    private final BooleanSetting field92;
    private boolean string156;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string123(EventUpdate object) {
        boolean bl;
        FreeLook module_BC2B4C;
        block12: {
            class_5498 class_54982;
            String string;
            long l;
            block10: {
                block11: {
                    class_5498 class_54983;
                    l = a ^ 0x389C5F96CB17L;
                    string = Search.field608();
                    Object var0_1 = module_BC2B4C;

                    module_BC2B4C = this;
                    class_54982 = class_54983 = ((Rusherhack$222)((Object)module_BC2B4C.string127.getValue())).cameraType;
                    try {
                        try {
                            if (string == null) break block10;
                            if (class_54982 == null) break block11;
                        }
                        catch (class_151 class_1512) {
                            throw FreeLook.a(class_1512);
                        }
                        Globals.mc.field_1690.method_31043(class_54983);
                    }
                    catch (class_151 class_1513) {
                        throw FreeLook.a(class_1513);
                    }
                }
                class_54982 = module_BC2B4C.Z.getValue();
            }
            try {
                try {
                    bl = ((Rusherhack$198)((Object)class_54982)).equals((Object)Rusherhack$198.HOLD);
                    if (string == null) break block12;
                    if (!bl) return;
                }
                catch (class_151 class_1514) {
                    throw FreeLook.a(class_1514);
                }
                bl = ((IKey)((BindManagerBase)((Object)FreeLook.d("d", (Object)field479.field381, (long)2835781414406035961L, (long)l))).getBindRegistry().get((Object)module_BC2B4C)).isKeyDown();
            }
            catch (class_151 class_1515) {
                throw FreeLook.a(class_1515);
            }
        }
        try {
            if (bl) return;
            module_BC2B4C.toggle();
            return;
        }
        catch (class_151 class_1516) {
            throw FreeLook.a(class_1516);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onEnable() {
        block13: {
            class_5498 class_54982;
            block16: {
                FreeLook module_BC2B4C;
                block15: {
                    class_5498 class_54983;
                    FreeLook module_BC2B4C2;
                    block14: {
                        class_746 class_7462;
                        String string;
                        block12: {
                            long l = a ^ 0x2D10C2042F3BL;
                            string = Search.field608();
                            module_BC2B4C2 = this;
                            try {
                                try {
                                    class_7462 = Globals.mc.field_1724;
                                    if (string == null) break block12;
                                    if (class_7462 == null) break block13;
                                }
                                catch (class_151 class_1512) {
                                    throw FreeLook.a(class_1512);
                                }
                                module_BC2B4C2.field375 = Globals.mc.field_1724.method_36454();
                                module_BC2B4C2.string110 = Globals.mc.field_1724.method_36455();
                                class_7462 = module_BC2B4C2.string127.getValue();
                            }
                            catch (class_151 class_1513) {
                                throw FreeLook.a(class_1513);
                            }
                        }
                        class_54983 = class_54982 = ((Rusherhack$222)((Object)class_7462)).cameraType;
                        try {
                            try {
                                try {
                                    if (string == null) break block14;
                                    if (class_54983 == null) break block13;
                                }
                                catch (class_151 class_1514) {
                                    throw FreeLook.a(class_1514);
                                }
                                module_BC2B4C = module_BC2B4C2;
                                module_BC2B4C2.I = Globals.mc.field_1690.method_31044();
                                if (string == null) break block15;
                            }
                            catch (class_151 class_1515) {
                                throw FreeLook.a(class_1515);
                            }
                            class_54983 = module_BC2B4C.I;
                        }
                        catch (class_151 class_1516) {
                            throw FreeLook.a(class_1516);
                        }
                    }
                    try {
                        if (!class_54983.method_31034()) break block16;
                        module_BC2B4C = module_BC2B4C2;
                    }
                    catch (class_151 class_1517) {
                        throw FreeLook.a(class_1517);
                    }
                }
                module_BC2B4C.field349.restart().play();
            }
            Globals.mc.field_1690.method_31043(class_54982);
        }
    }

    @Subscribe
    private void string58(EventCancellableImpl18 object) {
        boolean bl;
        String string;
        block8: {
            block9: {
                long l = a ^ 0x71256A081CA3L;
                string = Search.field608();
                FreeLook module_BC2B4C = object2;
                Object object2 = object;
                object = module_BC2B4C;
                try {
                    bl = ((FreeLook)object).string156;
                    if (string == null) break block8;
                    if (!bl) break block9;
                }
                catch (class_151 class_1512) {
                    throw FreeLook.a(class_1512);
                }
                return;
            }
            bl = ((EventCancellableImpl18)object2).string127().equals(Globals.mc.field_1724);
        }
        if (bl) {
            Object object3;
            int n;
            double d;
            block10: {
                double d2;
                block11: {
                    Object object4 = object2;
                    ((EventCancellable)object4).setCancelled((2 ^ 3) != 0);
                    d = ((EventCancellableImpl18)object4).string144();
                    d2 = ((EventCancellableImpl18)object4).invoke47();
                    try {
                        try {
                            n = ((Boolean)((FreeLook)object).field92.getValue()).booleanValue();
                            if (string == null) break block10;
                            if (n != 0) break block11;
                        }
                        catch (class_151 class_1513) {
                            throw FreeLook.a(class_1513);
                        }
                        Object object5 = object;
                        object3 = object5;
                        ((FreeLook)object5).field375 = (float)((double)((FreeLook)object5).field375 + d2 * 0.15);
                    }
                    catch (class_151 class_1514) {
                        throw FreeLook.a(class_1514);
                    }
                }
                ((FreeLook)object).string156 = 5 >> 2;
                Globals.mc.field_1724.method_5872(((EventCancellableImpl18)object2).invoke47(), 0.0);
                ((FreeLook)object).string156 = 3 >> 2;
                double d3 = Math.abs(d2) / Math.abs(d) - 0.5;
                n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
            }
            if (n > 0) {
                return;
            }
            object3 = object;
            ((FreeLook)object3).string110 = (float)((double)((FreeLook)object).string110 + d * 0.15);
            ((FreeLook)object).string110 = MathUtils.clamp(((FreeLook)object).string110, -90.0f, 90.0f);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field134(Render$25 object) {
        block5: {
            Object object2;
            block4: {
                long l = a ^ 0x400478F4B740L;
                String string = Search.field608();
                FreeLook module_BC2B4C = object3;
                Object object3 = object;
                object = module_BC2B4C;
                try {
                    try {
                        object2 = object;
                        if (string == null) break block4;
                        if (!((Boolean)((FreeLook)object2).field306.getValue()).booleanValue()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw FreeLook.a(class_1512);
                    }
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw FreeLook.a(class_1513);
                }
            }
            Object object4 = object3;
            ((Render$25)object4).field358((float)(((FreeLook)object2).field349.get() * (double)((Render$25)object4).invoke71()));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onDisable() {
        block6: {
            block7: {
                long l = a ^ 0x2BC3C272A1AL;
                String string = Search.field608();
                try {
                    FreeLook module_BC2B4C;
                    try {
                        try {
                            if (Globals.mc.field_1724 == null) break block6;
                            module_BC2B4C = this;
                            if (string == null) break block7;
                        }
                        catch (class_151 class_1512) {
                            throw FreeLook.a(class_1512);
                        }
                        if (module_BC2B4C.I == null) break block6;
                    }
                    catch (class_151 class_1513) {
                        throw FreeLook.a(class_1513);
                    }
                    Globals.mc.field_1690.method_31043(this.I);
                    module_BC2B4C = this;
                }
                catch (class_151 class_1514) {
                    throw FreeLook.a(class_1514);
                }
            }
            module_BC2B4C.I = null;
        }
    }

    @Subscribe
    private void invoke52(Render$17 object) {
        long l = a ^ 0x4EF71C984032L;
        FreeLook module_BC2B4C = object2;
        Object object2 = object;
        object = module_BC2B4C;
        Object object3 = object;
        ((IMixinCamera)((Object)((EventImpl2)object2).string8())).invokeSetRotation(((FreeLook)object3).field375, ((FreeLook)object3).string110);
    }

    public FreeLook() {
        super("FreeLook", RusherhackImpl38.U("Allows you to look around freely without changing your moving direction"), ModuleCategory.RENDER);
        long l = a ^ 0x305975A4FF5FL;
        long unused0 = 0x976141CB7FC3BA0L ^ l;
        long unused1 = 0x4DF7312683C13AF8L ^ l;
        FreeLook module_BC2B4C = this;
        long unused2 = 0x85775830DAC9AEEL ^ l;
        this.Z = new EnumSetting<Rusherhack$198>("Usage", Rusherhack$198.HOLD);
        FreeLook module_BC2B4C2 = this;
        long unused3 = 0x245EF03B573023BAL ^ l;
        module_BC2B4C.string127 = new EnumSetting<Rusherhack$222>(RusherhackImpl38.U("\\GrCmG"), Rusherhack$222.THIRD_PERSON);
        FreeLook module_BC2B4C3 = this;
        long unused4 = 0x7F8166A836524739L ^ l;
        this.field306 = new BooleanSetting("Smooth", (2 ^ 3) != 0).setVisibility(() -> {
            long l = a ^ 0x21A731CB561FL;
            try {
                if (this.string127.getValue() == Rusherhack$222.THIRD_PERSON) {
                    return (5 >> 2) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw FreeLook.a(class_1512);
            }
            return false;
        });
        FreeLook module_BC2B4C4 = this;
        FreeLook module_BC2B4C5 = this;
        FreeLook module_BC2B4C6 = this;
        long unused5 = 0x10CF1432DE6B8A20L ^ l;
        module_BC2B4C5.field92 = new BooleanSetting(RusherhackImpl38.U("iqJfvvR|N"), (3 & 4) != 0);
        module_BC2B4C5.I = null;
        this.string156 = (2 & 5) != 0;
        FreeLook module_BC2B4C7 = this;
        this.field349 = new Animation(Easing.EASE_OUT, f).play();
        this.setNotify((5 >> 3) != 0);
        module_BC2B4C4.setDrawn((3 & 5) != 0);
        Setting[] settingArray = new Setting[4];
        settingArray[3 & 4] = this.Z;
        settingArray[2 ^ 3] = this.string127;
        settingArray[2] = this.field306;
        settingArray[3] = this.field92;
        module_BC2B4C4.registerSettings(settingArray);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6019;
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
                throw new RuntimeException("org/rusherhack/client/impl/FreeLook", exception);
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
            FreeLook.c[n2] = FreeLook.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FreeLook.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/FreeLook" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 31;
            case 1 -> 24;
            case 2 -> 18;
            case 3 -> 60;
            case 4 -> 17;
            case 5 -> 8;
            case 6 -> 21;
            case 7 -> 41;
            case 8 -> 23;
            case 9 -> 33;
            case 10 -> 7;
            case 11 -> 40;
            case 12 -> 27;
            case 13 -> 19;
            case 14 -> 53;
            case 15 -> 2;
            case 16 -> 4;
            case 17 -> 26;
            case 18 -> 1;
            case 19 -> 46;
            case 20 -> 15;
            case 21 -> 25;
            case 22 -> 43;
            case 23 -> 28;
            case 24 -> 51;
            case 25 -> 12;
            case 26 -> 11;
            case 27 -> 0;
            case 28 -> 5;
            case 29 -> 32;
            case 30 -> 59;
            case 31 -> 22;
            case 32 -> 38;
            case 33 -> 48;
            case 34 -> 39;
            case 35 -> 36;
            case 36 -> 29;
            case 37 -> 47;
            case 38 -> 44;
            case 39 -> 56;
            case 40 -> 14;
            case 41 -> 13;
            case 42 -> 16;
            case 43 -> 61;
            case 44 -> 30;
            case 45 -> 37;
            case 46 -> 57;
            case 47 -> 34;
            case 48 -> 50;
            case 49 -> 52;
            case 50 -> 54;
            case 51 -> 20;
            case 52 -> 45;
            case 53 -> 58;
            case 54 -> 35;
            case 55 -> 49;
            case 56 -> 3;
            case 57 -> 62;
            case 58 -> 9;
            case 59 -> 42;
            case 60 -> 55;
            case 61 -> 10;
            case 62 -> 6;
            default -> 63;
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
        FreeLook.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "O{ ~\u0019fSa\"\"\u0003rCbi3\u0007zEg3~\u0002~Pei\u01db";
        objectArray[1] = " ?*s`\" ?=/l-:t=1l8=\u0005ki4s";
        objectArray[2] = "|\u0005[]\u001d\u000b|\u0005L\u0001\u0011\u0004fNL\u001f\u0011\u0011a?\u001cBE";
        objectArray[3] = Void.TYPE;
        FreeLook.i[3] = "java/lang/Void";
        objectArray[4] = "N_aP\u0002\rREc\f\u0018\u0019BF(\u001d\u001f\nD\u0003g\u0010\u0019\u0015@Yo\u0011\u001eV`Co\u0013\u0011\fHBh";
        objectArray[5] = "\u0003]yz\u00119\u0003]n&\u001d6\u0019\u0016n8\u001d#\u001eg>eL";
        objectArray[6] = "\u0001l;o^\u0018\u0001l,3R\u0017\u001b',-R\u0002\u001cVxu\u0005";
        objectArray[7] = "RZH8=MN@Jd'Y^C\u0001u JX\u0006\\s;LTFH8\u001c]I\\Fx(";
        objectArray[8] = "2[\u0019\u001cLQ9T\bS-_2_\f\t";
        objectArray[9] = "\u0004\u001a`{P\t\u0018\u0000b'J\u001d\b\u0003)6N\u0015\u000e\u0006s{K\u0011\u001b\u0004)\u02c8";
        objectArray[10] = "|57\u0000G?`/5\\]+p,~MZ8vi#KA>z)7\u0000p$f*\u0003KA>z)7";
        objectArray[11] = Float.TYPE;
        FreeLook.i[11] = "java/lang/Float";
        objectArray[12] = "\u0013\u0001\u0012_T\u007f\u000f\u001b\u0010\u0003Nk\u001f\u0018[\u0012Jc\u0019\u001d\u0001_Og\f\u001f[\u0301";
        objectArray[13] = "X-MZD\u007fS\"\\\u00159g@%U\\";
        objectArray[14] = "u*\u0017xX[u*\u0000$TToa\u0000:TAh\u0010Rc\u0004";
        objectArray[15] = Boolean.TYPE;
        FreeLook.i[15] = "java/lang/Boolean";
        objectArray[16] = "(/_ACc45]\u001dYw$6\u0016\f]\u007f\"3LAPf.s\u007f\u0003^t&1K";
        objectArray[17] = "\u0006J\f\"tl\u001aP\u000e~nx\nSEojp\fV\u001f\"ot\u0019TEip|\u0007L\u0018\"ax\u0004]E~cw\r]\u0019\"\u00cf";
        objectArray[18] = Double.TYPE;
        FreeLook.i[18] = "java/lang/Double";
        objectArray[19] = "'eZW^\u001d,jK\u00182\u001e\"hIW\u001e";
        objectArray[20] = "\u0017CcM-I\u000bYa\u00117]\u001bZ*\u00000N\u001d\u001fw\u0006+H\u0011_cM\u001dS\u0017]a\u00021o\u001dEp\n1[";
        objectArray[21] = "w.$&\u000bgk4&z\u0011s{7mk\u0015{}27&\u0018bqr%m\u0018fm.&&\u0014}|)/mW_w86d\u001cQy(&o\u0016`a";
        objectArray[22] = "#aq6&#?{sj<7/x8{8?)}b6=;<\u007f8\u04b0";
        objectArray[23] = "\u0013\u0017XFAj\u000f\rZ\u001a[~\u001f\u000e\u0011\u000b_v\u0019\u000bKFRo\u0015KY\rRk\t\u0017ZF^p\u0018\u0010S\r\u001dR\u0013\u0001J\u0004V";
        objectArray[24] = "Gm;\u0005[U[w9YAAKtrHEIMq(\u0005@MXsr\u0382";
        objectArray[25] = "t/xr^Jh5z.D^x61?@V~3krMOrsy9MKn/zrOPv0~2H\u0011z/xrnSt>t\u000eIY~/z2OZ";
        objectArray[26] = "\u0002 DL?\u0011\u001c(^\u0003w\u0011\u0006\"FD~\nF\u0003]B}\u0001\t/aXa\u0014\u0004(W_";
        objectArray[27] = "m@:W\u0018%Dy&M\u001ay^m6NQhY~0\u000b\fnBx<K\u0018%ei!Q\u0016eQ7";
        objectArray[28] = "\u001b)w)_\n\u00073uuE\u001e\u00170>dB\r\u0011uqiD\u0012\u0015/yhCQ1:cnC\u0018";
        objectArray[29] = "h\u0019\n[-\u0014t\u0003\b\u00077\u0000d\u0000C\u00163\bb\u0005\u0019[>\u0011nE\f\u0016<\u0004t\u0018\u0002\u0007,Ou\u000e\u0003\u0011:\u0013)\" \u001c'\bi(\f\u0018:\u0013f";
        objectArray[30] = "CIc\u007fgQ_Sa#}EOP*2yMIUp\u007f|I\\W*4cABOw\u007frEA^*#pJH^v\u007f\u01dc";
        objectArray[31] = ">\u0012\rcWs>\u0012\u001a?[|$Y\u001a![i#(M|\u0002.";
        objectArray[32] = "Yx\tIa'Eb\u000b\u0015{3Ua@\u0004| S$\f\u000e}6\u0018a\u000b\u001e=\u001b}o\u0017";
        objectArray[33] = "\tq&p\u001fG\u0015k$,\u0005S\u0005ho=\u0002@\u0003-#7\u0003VHA(0\t\u007f\u0007m 9\b@$b2;";
        objectArray[34] = "e\u00040\u0007\b~a\u00190\u0016\u0015~\"\u0016\u007f\u0001\u0012bx\u0019r\\\tuf\u0015}\u0006\u00159C\u0012t\u0017\u0005c>?|\u0018\u0003tx=\u007f\u0002";
        objectArray[35] = "0R\u0017VfS,H\u0015\n|G<K^\u001bxO:N\u0004VuV6\u000e\u0016\u001duR*R\u0015VyI;U\u001c\u001d:r0G\u0017\u0014qG=L\u00155{B*L\u0015";
        objectArray[36] = "\t\u001d-6c\"\u0015\u0007/jy6\u0005\u0004d{}>\u0003\u0001>6\u044e";
        objectArray[37] = "T8yH{\fH\"{\u0014a\u0018X!0\u0005e\u0010^$jH`\u0014K&0\u0166";
        objectArray[38] = "F\u0003a\u0011T~Z\u0019cMNjJ\u001a(\\JbL\u001fr\u0011OfY\u001d(ZPnG\u0005u\u0011AjD\u0014(\u03e8";
        objectArray[39] = "$F\t?c7/I\u0018p\u0000::O";
        objectArray[40] = "+[\\Zs\u001e+[K\u0006\u007f\u00111\u0010K\u0018\u007f\u00046a\u0019F'@";
        objectArray[41] = "e\u000by\u0011\u0016ey\u0011{M\fqi\u00120\\\u000bboWkK\r|yWS^\u0010x_\rwS\u0017";
        objectArray[42] = "~D\u0012A\u0017>b^\u0010\u001d\r*r][\f\n9t\u0018\u0010\u0019\u0000%e\u0018\u0001\u0016\u0015.?s\u0003\n\u000b?RW\u001b\f\u0000'}W\u0017\u0003\u0000";
        objectArray[43] = "=S\u0004\\5@3^\u000bI\\\u0018#w\tQ\u0010\u001e'RdI\"\u000b)\u000b^[;\u0007d4";
        objectArray[44] = "\u0005_FV\bvCEEWw\u0564|CE\u0010F2M\u0011CAKL";
        objectArray[45] = "\u0002CNYL@WC\u0019H}\u03b7h\u000fK\u0007BP\u0002Z]F\u0019!RZA\t\fC\u0002^^]}";
        objectArray[46] = "0h}b<\u00064m}kRQ`/^{6C`S>*;@k7ql=]\r";
        objectArray[47] = "i?/&wd6.aeG\u04a8Wi)g$g<lpy\"";
        objectArray[48] = "]:w\"\u0011YD+v$k\u0006V*_\u007f\r\u0005a;z\u007f\u0010\u0015A'\u0015y[P\u0000=j|\u0000T\u0006V";
        objectArray[49] = "6r<.Biph?/=\u0277On?h\f-~<99\u0001S";
        objectArray[50] = "\u001f\u001c\u000b\u0003\u0006\u0017\u0015\u0001\u001eXc\u0001\u0014\u0000\u0015\n\n\r-\u000e\u0015\u001a\u000ek\u001a\u0019\u0003\u0016\\Q\b\u0000\u000f[c";
        objectArray[51] = ")hJ/q;vy\u0004lA\u0013\u0017\u007fJl#-koKq";
        objectArray[52] = "X\u001e\u0010`@IFI\u0011;*xr~l\fmhg%B`\u001b\u000eQY\\7\u001aU";
        objectArray[53] = "9\u0016UUDub[H\n)\u00a6]N[\u001b\u0015.;CZ\u001cLO";
        objectArray[54] = "\u000b#Q|8\u000f\u0017:\u000e!E\u049fs0\u0014;=\u0011C4\u0018#<v";
        objectArray[55] = "P\u0015\u000e]L\tM\b\u0004L-\u001dA\u0013#]K\rA\u000b\fYAfE\u0011\u001aE\u0012\\W\b\u0016\b-\\I\fYEO\fM\u0013\r4";
        objectArray[56] = "ml:\bMq2}tK}qSl6W\u0013bjt{\tA\u0018:5c\\\u0007!\"x=\u000e}";
        objectArray[57] = "LXr\u0004+V\u001bSpSJ_\u0013\\ebqJ\u0011Su\u0013&A\u0013\u0004\u0014";
        objectArray[58] = "&f\u0010H7t-6C\u0018H(1zC\u00103Ev?C\n.!9yE\u0017H,6u[Kr>/y\u0016t";
        objectArray[59] = "<86\u000b\u0018\u00166%#P}\u00149'1\u0002:\u0004P*2\u001d\fUj8+\u0011Aj<86\u000b\u0018\u00166%#P}";
        objectArray[60] = "EW\u0005mvv\u0012\u0017P\r\u0015P:psZ\u0011]!qxKI.\u0006\u0010_2/yFE";
        objectArray[61] = "\u000f\u0019uXg)P\b;\u001bW\u040b1@ ]h1[\u00156\u001c3";
        objectArray[62] = "66X\\$\fsfRXC\f.eR]CW#3\bT)\u00025rS%s\u000eu3FO&\u00184h7\u0015*Xu}]@<\u0019.\f\u0007L|X;fRZ=\u0003J";
        objectArray[63] = "\u0007JYrX<\rU\u0007(c/\u0007KX.\u000eSZAT{\u00121\nEK/c";
        objectArray[64] = "F\u0001nzg\f\u0019\u0010 9W\u03fexS?&1\u0004\t\u00044$f";
        objectArray[65] = "\u000f\nS\t\"\u0018\u001f\u000bNk8\t\rVM\u0007\n_H\u000e\u0011W]\r\u000fD[Tg\u001f\u0016H\u0016k";
        objectArray[66] = "H\u0001\\Q$lT\u0018\u0003\fY\u03dd0\u0012\fTghI\u000e\u0015\u000b:";
        objectArray[67] = "OG@\"Cs\u0010V\u000eas\u057dqG\u0002j\u0002%KU\u001bfO";
        objectArray[68] = "\rcB/\u001b5Rr\fl+\u000e35DnH6X0\u001dpN";
        objectArray[69] = "\u0017&\t$[IV?\u0016\u007fgEC#\u0013(\u000bw\u0015fKs\\ Pc\n-\u0018\\@b\u0017O]EMn\u0002-\rAR:s";
        objectArray[70] = "WF;8\n-\u001e\u000b<x2{\rY`ke,S\u000e8\u0007\u000eqSX}cBg\u0017I";
        objectArray[71] = "B\u007fS'CQ@pEv1\u0014@il+M\u000eCd*%O\u001d\\*\u00107V\u0011\u0011\u0015\u0010)R^\\w@-M\n-";
        objectArray[72] = "{PDT{57F\u0000E\u00024*H\u001b_n\u0006z\u0004D\u0002\u0002=~\bJF3oxYG8nh{\u0005\u0005\t<n*\b{\u0002g2vE\u0019Rc-\"4";
        objectArray[73] = "\tsDc,/\u0019\u007f\u0013pH)\u0019o/uq|Bj\u001e'w-O\u0014C tq\r%\u0011&%|s";
        objectArray[74] = "\u001fl*2\u001d&Hg(e|-Iz0=\u0006+$:!2\u001a6Um*0MW";
        objectArray[75] = "Q\"{\u007f{Q\b 1{\u001f\u001a1k(#&U\\ >aq6\u00001~'|[K'<p\u001f";
        objectArray[76] = "=w|tG\u0001!2v~*\u0000?1~\u007fQmxt~eL\t72xx*\u00048>f$\u0010\u0016!2+\u001b";
        objectArray[77] = "\u0013cCy\u0016#Uy@xi\u04bcjhBh\u0006t\u0006t\u0007b\f\u0019";
        objectArray[78] = "+g\u0004uCX)$\u0006;sR+$8$\bH,9\u0002$\u000fXF9^=\nM&:\b?\u001e)+g\u0004uCX)$\u0006;s";
        objectArray[79] = "\u001fexAh\n\u001djn\u0010\u001aN\u001d``QfY\nTlVfU\u0016`z*x\u000e\u0016?~Xd\u0004\n5\u0001\u0010\u007fWA~c@{H\u0015\u000f";
        objectArray[80] = "7\u001a`x1$5\u0015v)Ca5\fUi*e>ppm1kgJbt=&XJ|prk:\u001axo&\u001a";
        objectArray[81] = "_lu@P\u000f\u0000};\u0003`\u015dahv\u0018PV\u0010j5\u001a\u001e";
        objectArray[82] = "X/4I\u0010M\u00196+\u0012,A\f*.E@sZov\u001e\u0010$\u001fj7@SX\u000fk*\"";
        objectArray[83] = "r\r\u0013ug\u0004%MF\u00153\u000b)\u001dS|\u0004\u00134\u001d)kd\u001b.\u000fU{e\u0006";
        objectArray[84] = "\u0018elw\u007f1\u001c {u\u0004Z8]LU^\u0000\u0018elw\u007f1\u001c {u";
        objectArray[85] = "Q\u0002\u0010sN6\u0004\u0002Gb\u007f\u032c;N\u0015-@&Q\u001b\u0003l\u001bW";
        objectArray[86] = "lN<K)=g\u001eo\u001bVLEkJw8m8\u0013yF3=kC";
        objectArray[87] = "r*|\u001f\u0000C%!~Ha]$;\u001a\u0015X\u000ex9+G^_uG";
        objectArray[88] = "`\u0017gqQ$,\u0001#`(%1\u000f8zD\u0017gMd \u0015@l\u001ag\"Y*9\f&y(";
        objectArray[89] = "L\u0014?:\u0007\u0016\u0012Z|za,#[m<X\u0012N\u0010{~\u000fq\u0012\u0001;8\u0002\u001cY\u0017yoa";
        objectArray[90] = "M\u001d\u007fe\u001c+FC7l'\u055a}K-`\u001ev\u0010\u0000;\"I\u0015";
        objectArray[91] = "\u000b\u0003-\ra!BN*MYwQ\u001cv^\u000e \u000e@*2``J\u001a.[!yUA";
        objectArray[92] = "\u001b@\u000b!afWVO0\u0018gJXT*tU\u001c\u001a\bp$\u0002\u0017M\u000brihB[J)\u0018";
        objectArray[93] = "E\\\u0018#\u0014KW\u0012\u0006t%F@\u001c\u001b)H|K\u001e&-YNZ\u0003\u001b,%\u0017O]C;OBY\u001c\u0018J\u0015N\u0019]\r @XX\u0006|p@D\u0017\u0013\u001e D[Cb";
        objectArray[94] = "\\\u001f8f/\u0002YD<`D\u0012VS\u0001c|\u0014EIe,:\u0012X/?e-\u0003]Kp#+\u001e;";
        objectArray[95] = "TM\\\u0002B4\u0005[\u0003Vs5U+_\u001dLo\u0006\u0013\u0016PK/";
        objectArray[96] = ".\r\u0017o39q\u001cY,\u0003\u03ef\u0010TBj<!z\u0001T+g";
        Object[] objectArray2 = objectArray;
        objectArray[97] = "G}\u0019\u0011I9\u0018lWRy\u02d7yy\u001aII`\b{YK\u0007";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FreeLook.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                FreeLook.g[n] = clazz = Class.forName(i[n]);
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
        Field field = FreeLook.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FreeLook.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = FreeLook.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = FreeLook.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FreeLook.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FreeLook.o(clazz3, string2, clazz2)) != null) {
                    FreeLook.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FreeLook.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FreeLook.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FreeLook.D(610212289524932L, 0L);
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
        Method method = FreeLook.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FreeLook.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = FreeLook.C(l, l2);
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
                clazz3 = FreeLook.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FreeLook.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FreeLook.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        FreeLook.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FreeLook.D(610212289524932L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FreeLook.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FreeLook.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FreeLook.D(610212289524932L, 0L);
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
            if (c == '\u00d4' || c == '\u00a3' || c == 'g' || c == 'Q') {
                field = FreeLook.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FreeLook.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = FreeLook.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FreeLook" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FreeLook.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FreeLook.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10209;
import net.minecraft.class_151;
import net.minecraft.class_437;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl3;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.HudManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl54;
import org.rusherhack.client.impl.Rusherhack$187;
import org.rusherhack.client.impl.Rusherhack$256;
import org.rusherhack.client.impl.field275;
import org.rusherhack.client.impl.field572;
import org.rusherhack.client.field479;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class HUD
extends ToggleableModule {
    public static final BooleanSetting invoke97;
    public static final BooleanSetting field531;
    public static final BooleanSetting field70;
    private final NullSetting field381;
    public static final NumberSetting<Integer> field254;
    public static final NumberSetting<Double> field146;
    public static final BooleanSetting invoke7;
    public static final ColorSetting field161;
    public static final BooleanSetting field497;
    public static final ColorSetting field460;
    public static final ColorSetting field173;
    public static final BooleanSetting field294;
    public static final NumberSetting<Float> field514;
    public static final BooleanSetting x;
    public static final BooleanSetting field576;
    public static final EnumSetting<Rusherhack$256> field240;
    public static final BooleanSetting field454;
    public static final BooleanSetting field214;
    public static final EnumSetting<Rusherhack$187> field345;
    public static final ColorSetting field72;
    public static final ColorSetting invoke9;
    public static final NumberSetting<Integer> field579;
    private final BooleanSetting field221;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Override
    public AbstractCommand createCommand() {
        AbstractCommand abstractCommand;
        block5: {
            long l = a ^ 0x4C591703A249L;
            HUD module_2F0796 = iterator;
            AbstractCommand abstractCommand2 = super.createCommand();
            Setting[] settingArray = Rusherhack$6.invoke63();
            Iterator<HudElement> iterator = ((HudManagerImpl)((Object)HUD.e("x", (Object)field479.field381, (long)4784217497295357080L, (long)l))).K().iterator();
            while (true) {
                AbstractCommand abstractCommand3;
                AbstractCommand abstractCommand4;
                block6: {
                    if (!iterator.hasNext()) break;
                    abstractCommand = ((HudElement)iterator.next()).createCommand();
                    try {
                        try {
                            if (settingArray == null) break block5;
                            if (settingArray == null) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw HUD.a(class_1512);
                        }
                        if (abstractCommand == null) continue;
                    }
                    catch (class_151 class_1513) {
                        throw HUD.a(class_1513);
                    }
                    abstractCommand4 = abstractCommand2;
                }
                abstractCommand4.registerSubCommand(abstractCommand3);
                if (settingArray == null) break;
            }
            abstractCommand = abstractCommand2;
        }
        return abstractCommand;
    }

    @Subscribe
    private void string106(EventUpdate object) {
        long l = a ^ 0x2814849734AAL;
        HUD module_2F0796 = object2;
        Object object2 = object;
        object = module_2F0796;
        ((RusherhackImpl49)((Object)field479.field381)).invoke130().getHudHandler().tick();
    }

    @Override
    public boolean isListening() {
        return (3 >> 1) != 0;
    }

    @Override
    public void onKeybindEvent() {
        long l = a ^ 0x5E23B0F8BAF5L;
        HUD module_2F0796 = iReferenceable;
        IReferenceable iReferenceable = ((RusherhackImpl49)((Object)field479.field381)).invoke130().field155();
        ((GlobalsImpl8)iReferenceable).field328(Globals.mc.field_1755);
        Globals.mc.method_1507((class_437)((Object)iReferenceable));
    }

    @Override
    public boolean reset() {
        long l = a ^ 0x3C6D5F2633BAL;
        ((RusherhackImpl49)((Object)field479.field381)).invoke130().getHudHandler().setDefaultPositions();
        ((RusherhackImpl49)((Object)field479.field381)).invoke5().K().forEach(IFeatureConfigurable::reset);
        return super.reset();
    }

    public HUD() {
        super("HUD", "In-Game Heads up Display", ModuleCategory.CLIENT);
        long l = a ^ 0x5BD715D7EEEEL;
        HUD module_2F0796 = this;
        long unused0 = 0x542423422CE8563DL ^ l;
        long unused1 = 0x6B5BF27F3959011DL ^ l;
        HUD module_2F07962 = this;
        long unused2 = 0x6A99B0B33E4C4EB2L ^ l;
        module_2F07962.field381 = new NullSetting("<enc:6a9781fd>");
        HUD module_2F07963 = this;
        long unused3 = 0x292320405D553CECL ^ l;
        module_2F0796.field221 = new BooleanSetting(ElementBase.$("Z*`,r,w$`,{+g"), (2 ^ 3) != 0);
        module_2F0796.setToggled((3 >> 1) != 0);
        ((BindManagerBase)((Object)HUD.e("x", (Object)field479.field381, (long)1063434219897506641L, (long)l))).setBind(this, (IKey)((Object)((IBindable)((Object)new KeyboardKey((int)44)))));
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = field294;
        settingArray[3 >> 1] = field70;
        module_2F0796.field381.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[7];
        settingArray2[3 >> 2] = field240;
        settingArray2[2 ^ 3] = field514;
        settingArray2[2] = field345;
        settingArray2[3] = x;
        settingArray2[4] = invoke97;
        settingArray2[5] = field454;
        settingArray2[6] = field497;
        this.field221.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[6];
        settingArray3[3 & 4] = field146;
        settingArray3[4 ^ 5] = this.field381;
        settingArray3[2] = field576;
        settingArray3[3] = field214;
        settingArray3[4] = field531;
        settingArray3[5] = this.field221;
        this.registerSettings(settingArray3);
    }

    private boolean field93() {
        boolean bl;
        block12: {
            block13: {
                boolean bl2;
                block14: {
                    long l = a ^ 0x698B9E5E6BF6L;
                    Setting[] settingArray = Rusherhack$6.invoke63();
                    try {
                        block15: {
                            try {
                                try {
                                    try {
                                        try {
                                            bl = Globals.mc.field_61504.method_72776();
                                            if (settingArray == null) break block12;
                                            if (bl) {
                                            }
                                            break block13;
                                        }
                                        catch (class_151 class_1512) {
                                            throw HUD.a(class_1512);
                                        }
                                        bl2 = Globals.mc.field_1690.field_1842;
                                        if (settingArray == null) break block14;
                                    }
                                    catch (class_151 class_1513) {
                                        throw HUD.a(class_1513);
                                    }
                                    if (bl2) {
                                    }
                                    break block15;
                                }
                                catch (class_151 class_1514) {
                                    throw HUD.a(class_1514);
                                }
                                if (Globals.mc.field_1755 == null) break block13;
                            }
                            catch (class_151 class_1515) {
                                throw HUD.a(class_1515);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1516) {
                        throw HUD.a(class_1516);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=-9999)
    private void field554(EventRender2D object) {
        field479 field4792;
        long l;
        block25: {
            block24: {
                Object object2;
                block23: {
                    Setting[] settingArray;
                    block21: {
                        block22: {
                            block20: {
                                l = a ^ 0x2BFE00B7BB85L;
                                settingArray = field275.invoke63();
                                HUD module_2F0796 = object3;
                                Object object3 = object;
                                object = module_2F0796;
                                try {
                                    object2 = ((ToggleableModule)object).isToggled();
                                    if (settingArray == null) break block20;
                                    if (!object2) {
                                        return;
                                    }
                                }
                                catch (class_151 class_1512) {
                                    throw field572.a(class_1512);
                                }
                                long unused0 = 0x13C6514752BA2709L ^ l;
                                class_10209.method_64146().method_15396("rusherhack_hud");
                                object2 = HUD.e("x", (Object)object, (long)6601654403515491402L, (long)l);
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            if (settingArray == null) break block21;
                                            if (object2) break block22;
                                        }
                                        catch (class_151 class_1513) {
                                            throw field572.a(class_1513);
                                        }
                                        object2 = Globals.mc.field_1755 instanceof RusherhackImpl54;
                                        if (settingArray == null) break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw field572.a(class_1514);
                                    }
                                    if (object2) break block22;
                                }
                                catch (class_151 class_1515) {
                                    throw field572.a(class_1515);
                                }
                                ((HudHandlerBase)((Object)HUD.e("x", (Object)field479.field381, (long)6605925099724886073L, (long)l).getHudHandler())).renderElements(((EventRender2D)object3).getRenderContext(), -1.0, (double)((RenderContext)-1.0));
                            }
                            catch (class_151 class_1516) {
                                throw field572.a(class_1516);
                            }
                        }
                        object2 = Globals.mc.field_1755 instanceof RusherhackImpl3;
                    }
                    try {
                        try {
                            try {
                                if (settingArray == null) break block23;
                                if (object2) break block24;
                            }
                            catch (class_151 class_1517) {
                                throw field572.a(class_1517);
                            }
                            field4792 = field479.field381;
                            if (settingArray == null) break block25;
                        }
                        catch (class_151 class_1518) {
                            throw field572.a(class_1518);
                        }
                        object2 = HUD.e("x", (Object)HUD.e("x", (Object)field4792, (long)6606433760696411181L, (long)l), (long)6601242455248077088L, (long)l).isEmpty();
                    }
                    catch (class_151 class_1519) {
                        throw field572.a(class_1519);
                    }
                }
                try {
                    if (!object2) {
                        HUD.e("x", (Object)field479.field381, (long)6605925099724886073L, (long)l).getWindowsTheme().getWindowHandler().render(((EventRender2D)object3).getRenderContext(), -1.0, (double)((RenderContext)-1.0));
                    }
                }
                catch (class_151 class_15110) {
                    throw field572.a(class_15110);
                }
            }
            field4792 = field479.field381;
        }
        HUD.e("x", (Object)field4792, (long)6602448140011800199L, (long)l).render(((EventRender2D)object3).getRenderContext());
        class_10209.method_64146().method_15407();
    }

    private static /* synthetic */ boolean lambda$static$0() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x217DCACB78DAL;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        bl = (Boolean)field294.getValue();
                        if (settingArray == null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw HUD.a(class_1512);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1513) {
                    throw HUD.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x66B8;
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
                throw new RuntimeException("org/rusherhack/client/impl/HUD", exception);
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
            HUD.c[n2] = HUD.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HUD.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HUD" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4BF;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/HUD", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HUD.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = HUD.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/HUD" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 10;
            case 2 -> 15;
            case 3 -> 6;
            case 4 -> 55;
            case 5 -> 37;
            case 6 -> 24;
            case 7 -> 2;
            case 8 -> 41;
            case 9 -> 27;
            case 10 -> 62;
            case 11 -> 50;
            case 12 -> 12;
            case 13 -> 28;
            case 14 -> 3;
            case 15 -> 13;
            case 16 -> 63;
            case 17 -> 47;
            case 18 -> 51;
            case 19 -> 7;
            case 20 -> 59;
            case 21 -> 30;
            case 22 -> 48;
            case 23 -> 16;
            case 24 -> 42;
            case 25 -> 43;
            case 26 -> 29;
            case 27 -> 26;
            case 28 -> 17;
            case 29 -> 33;
            case 30 -> 34;
            case 31 -> 60;
            case 32 -> 18;
            case 33 -> 36;
            case 34 -> 4;
            case 35 -> 35;
            case 36 -> 39;
            case 37 -> 58;
            case 38 -> 19;
            case 39 -> 23;
            case 40 -> 0;
            case 41 -> 20;
            case 42 -> 31;
            case 43 -> 46;
            case 44 -> 44;
            case 45 -> 53;
            case 46 -> 54;
            case 47 -> 8;
            case 48 -> 25;
            case 49 -> 32;
            case 50 -> 57;
            case 51 -> 56;
            case 52 -> 49;
            case 53 -> 61;
            case 54 -> 5;
            case 55 -> 11;
            case 56 -> 9;
            case 57 -> 38;
            case 58 -> 40;
            case 59 -> 21;
            case 60 -> 14;
            case 61 -> 1;
            case 62 -> 52;
            default -> 22;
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
        HUD.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "T?\u0001 =\u0005H%\u0003|'\u0011X&Hm#\u0019^#\u0012 .\u0000Rc\u0000k.\u0004N?\u0003 \"\u001f_8\nka$T*\u0001b*\u0011Y!\u0003C \u0014N!\u0003";
        objectArray[1] = Boolean.TYPE;
        HUD.k[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        HUD.k[2] = "java/lang/Void";
        objectArray[3] = "e\"\u0015\b\u001fgy8\u0017T\u0005si;\\E\u0002`o~\u0001C\u0019fc>\u0015\b>w~$\u001bH\n";
        objectArray[4] = "j ~eCDC\u0019b\u007fA\u0018Y\rr|\n\t^\u001et9W\u000fE\u0018xyCDb\tecM\u0004VW";
        objectArray[5] = "Gx'y;L[b%%!XKan4%PMd4y TXfn\u04a8";
        objectArray[6] = "B\r\u001a#2,^\u0017\u0018\u007f(8N\u0014Sn/+HQ\u000eh4-D\u0011\u001a#\u00026B\u0013\u0018l.\nH\u000b\td.>";
        objectArray[7] = "\u0003oQg{\u001b\u001fuS;a\u000f\u000fv\u0018*f\u001c\t3T g\nB__'m#\rsW.l\u001c.|E,";
        objectArray[8] = "*j\u001e6\u000bv6p\u001cj\u0011b&sW{\u0016q 6\u001bq\u0017gkQ;q\u0017g$z\u0015}";
        objectArray[9] = "&4qz\t9:.s&\u0013-*-87\u0014>,ht=\u0015(g-s-U\u0005\u0002#o";
        objectArray[10] = "e\u0013dzX\u0016y\tf&B\u0002i\n-7E\u0011oOp1^\u0017c\u000fdzd\u0016g\u0003f&y\u0006~\u0015j:M";
        objectArray[11] = "e7\f$q+y-\u000exk?i.Eio7o+\u001f$b.ck\rob*\u007f7\u000e$n1n0\u0007o-\u0013e!\u001eff";
        objectArray[12] = "\n\u0016H\u0019ZI#/T\u0003X\u00159;D\u0000\u0013\u0004>(BEN\u0002%.N\u0005ZI\u0002?S\u001fT\t6a";
        objectArray[13] = "%42\u0000X~9.0\\Bj)-{MEy/h6AGf+(1\u0000Ky-38KD\u007fd\u0015!\\Ce-\u00054^^~8#";
        objectArray[14] = "\u001ch&q}]\u0017g7>\u0000E\u0004`>w";
        objectArray[15] = "a-c$\u0012\"}7ax\b6m4*i\f>k1p$\u043f";
        objectArray[16] = "\u00079X\u007f<]\u001b#Z#&I\u000b \u00112\"A\r%K\u007f'E\u0018'\u0011\u0151";
        objectArray[17] = "\r#ks\u0014g\u00119i/\u000es\u0001:\">\t`\u0007\u007f\u007f8\u0012f\u000b?ks#|\u0017<_8\u0012f\u000b?k";
        objectArray[18] = "\t8)qWU\u0015\"+-MA\u0005!`<JR\u0003d=:QT\u000f$)qkU\n&\u001d:QT\u000f$)";
        objectArray[19] = "u\u001aAZiqi\u0000C\u0006sey\u0003\b\u0017wm\u007f\u0006RZztsF@\u0011zpo\u001aCZvk~\u001dJ\u00115Iu\fS\u0018~G{\u001cC\u0013tvc";
        objectArray[20] = "\u0000\u001e\bt\u0013\u000e\u000b\u0011\u0019;\u007f\r\u0005\u0013\u001btS";
        objectArray[21] = ".\u000bS>\u0019\u00112\u0011Qb\u0003\u0005\"\u0012\u001as\u0007\r$\u0017@>\n\u0014(WAyE!-\u001cYu\u0005\u0010\u0003\u0018Gu";
        objectArray[22] = "q\b!/Sem\u0012#sIq}\u0011hbMy{\u00142/H}n\u0016h\u0526";
        objectArray[23] = "\u00197/ue\u001e\u0007?5:(\u0004\u001d5,f9\u000e\u001d\"wW$\u001b\n\u00197C9\u0002\u00073\u0018f9\n\n\u001a0g?";
        objectArray[24] = "P\u001f0;jcL\u00052gpw\\\u0006yvt\u007fZ\u0003#;q{O\u0001y\u04b5";
        objectArray[25] = "A$i%\n3]>ky\u0010'M= h\u0014/K8z%\u00196Gx{bV.[2 C\r\"f7`o\u0014#\\\u0014ox\u001d";
        objectArray[26] = "e\u001eVsT\u0015{\u0016L<\u001c\u0015a\u001cT{\u0015\u000e!<O|\t\u0015b\u001aR";
        objectArray[27] = "]^N4b\rADLhx\u0019QG\u0007y|\u0011WB]4y\u0015B@\u0007\u01eb";
        objectArray[28] = "\u001csV8`@\u0002{Lw\u0002\\\u0005f";
        objectArray[29] = "\u000bwK\u001e\u0000\\\u0017mIB\u001aH\u0007n\u0002S\u001e@\u0001kX\u001e\u0013Y\r+IF\u0017G\u0010v\u0002B\u0017G\u0000`^\u001e7_\u0001kXb\u0017G\u0000`^\u00026";
        objectArray[30] = "\fm\r]{\u0003\u0010w\u000f\u0001a\u0017\u0000tD\u0010e\u001f\u0006q\u001e]h\u0006\n1\u0018\u0016g\u0012\u0006mD!l\u0018\u0007z\u00180f\u0018\u0017z\u0012\u0007";
        objectArray[31] = Double.TYPE;
        HUD.k[31] = "java/lang/Double";
        objectArray[32] = "\\\u001fE&\u00184@\u0005Gz\u0002 P\u0006\fk\u0006(V\u0003V&\u0003,C\u0001\f\u02a3";
        objectArray[33] = "t8)Lw{h\"+\u0010mox!`\u0001ig~$:Ld~rd<\u0007kj~8`+Wku.+\u0010dlw/|&";
        objectArray[34] = "j\u0003\u0014=\u0003\u0012j\u0003\u0003a\u000f\u001dpH\u0003\u007f\u000f\bw9Q&_";
        objectArray[35] = "\u001e\faJEz\u001e\fv\u0016Iu\u0004Gv\bI`\u00036&R\u0011&";
        objectArray[36] = "((;\u0006%y429Z?m$1rK;e\"4(\u0006>a76r\u0271";
        objectArray[37] = "r?\u000bAp\u001c[\u0006\u0017[r@A\u0012\u0007X9QF\u0001\u0001\u001ddW]\u0007\r]p\u001cz\u0016\u0010G~\\NH";
        objectArray[38] = "#sC%&]?iAy<I/j\nh8A)oP%5X%/Qbz\\$dInza\u0018iAf1";
        objectArray[39] = ".W^\u001c~22M\\@d&\"N\u0017Q`.$KM\u001cm7(\u000bL[\"0(K]]{i\u0016LWVc0\tDWV`\"3gXAi";
        objectArray[40] = "R`hn\toNzj2\u0013{^y!#\u0017sX|{n\u001ajT<z)U_Qwb%\u0015nusa$\u0017\u007fOPn3\u001e";
        objectArray[41] = "\u0004\u001f\\`h%\u0004\u001fK<d*\u001eTK\"d?\u0019%\u001b\u007f5";
        objectArray[42] = "\u001fW\u000b2|0\u001fW\u001cnp?\u0005\u001c\u001cpp*\u0002mK/&";
        objectArray[43] = "G/.yFw[5,%\\cK6g4XkM3=yUrAs\u000e;[`I1:";
        objectArray[44] = "\u00189R8\u001c\u0004\u00189Ed\u0010\u000b\u0002rEz\u0010\u001e\u0005\u0003\u0017&C]O";
        objectArray[45] = "TK\u0010\u0006<\u001e_D\u0001IT\u001eQK\u0012";
        objectArray[46] = Float.TYPE;
        HUD.k[46] = "java/lang/Float";
        objectArray[47] = "Y^7G3 ED5\u001b)4UG~\n-<SB$G %_\u0002#\f5!_B7G\u0002:ZC\":$!BE>\u000e";
        objectArray[48] = "U19.P\t^>(a:\nJ2#*";
        objectArray[49] = "A1z=\u0010JJ>krwH_5k9L";
        objectArray[50] = Integer.TYPE;
        HUD.k[50] = "java/lang/Integer";
        objectArray[51] = "\u0011;==S\u0016\f.e\u001f\u0012\u001b\u0014(";
        objectArray[52] = "\u0003G-2}r\u001f]/ngf\u000f^d\u007fcn\t[>2fj\u001cYdW";
        objectArray[53] = "\u001b\u0002T\rDy\u0007\u0018VQ^m\u0017\u001b\u001d@Ze\u0011\u001eG\r_a\u0004\u001c\u001d\u022e";
        objectArray[54] = "\u001d\u000eq\u0019s?\u0003\u0006kV;?\u0019\fs\u00112$Y-h\u00171/\u0016\u0001T\r-:\u001b\u0006b\n";
        objectArray[55] = "p\u0004\u0018USHp\u0004\u000f\t_GjO\u000f\u0017_Rm>]J\b\u0012-";
        objectArray[56] = "\u001cU.iEO\u001cU95I@\u0006\u001e9+IU\u0001oiv\u001d";
        objectArray[57] = "V<w`ykH4m/\u001ejY/`u8l";
        objectArray[58] = "QFqY!kM\\s\u0005;\u007f]_8\u0014?w[ZbY2nW\u001ap\u00122jKFsY;kZ\u001a^\u00027[RQ{\u0012=j";
        objectArray[59] = "%\u0011\u0002\u0001'69\u000b\u0000]=\")\bKL:1/M\u0006@8.+\r\u0001\u0001\u0014!9\u0017\u0017N67\t\f\bB4-.";
        objectArray[60] = "\u001e\nT/\tQ\u0015\u0005E`h_\u001e\u000eA:";
        objectArray[61] = "pv\u007fH`~ll}\u0014zj|o6\u0005~bzjlH{foh6\u0175";
        objectArray[62] = "\t6\u0014OVd\u0015,\u0016\u0013Lp\u0005/]\u0002Hx\u0003*\u0007OM|\u0016(]\u0125";
        objectArray[63] = "\u0015W\u001ch`=]H\u000f1\u000e6CX+*d\u0004BH\f6h0T4\b,0%AD\f6bb/\r\u000e4h<\u0016Z@3e_";
        objectArray[64] = "\u0019\"$3\u0012\u0003Vu,mt\u0005\u0000!7<3\u0015i!73\u0006\u001b\u0007)0.M{\u0019\"$3\u0012\u0003Vu,mt";
        objectArray[65] = "\u0007N\b\u0017dw\u0013\u001aV\u0013\t2\u001fNM\u0015N\"vX\u0001Bmv\u0013\u001a\u000b\ntL\u0007N\b\u0017dw\u0013\u001aV\u0013\t";
        objectArray[66] = "\r]^'/(RN\u000e}\u0016RcX\\~,,\u001f\\\u0001&q\u0011";
        objectArray[67] = "u\u007f`)\t9w>e8n\u0563\u001cf!2T.b\u007fs8T\\";
        objectArray[68] = ":f\u001d\u0017F!ry\u000eN(,my/AL>m\u0005H\u0016\u0018{qk\tVG\":\u0005";
        objectArray[69] = "A<\u0005!\u001e\u0005WoI|}@JbY(\u0007:DxL!\u0019JV?D*}\u0003YgS&DT\u0017`^E";
        objectArray[70] = "4,\u00026/\u0014r$\u000f\"H\u001a\u000fjU0%S7)\u0000;t";
        objectArray[71] = "*$,\u000b3\u0010l,!\u001fT\u04ea\u0011b{\r9W)!.\u0006h";
        objectArray[72] = "}cn\u0012BR;kc\u0006%\u049aF%9\u0014H\u0015~fl\u001f\u0019";
        objectArray[73] = "&)Q|Q\u001d!hL7\u0006aX_xMRYx \f1U\u0018ek[";
        objectArray[74] = "\u0016\u0015\re\nkP\u001d\u0000qm\u026a-SZc\u0000,\u0015\u0010\u000fhQ";
        objectArray[75] = "\u0001E\u001cr\u0019e\u0003\u0004\u0019c~\u0111h]\u001am\u0015?X\r\u00130\u000e\u0000";
        objectArray[76] = "\u0007\u0019j\u0001C\u0013A\u0011g\u0015$\u0424<\u0013m\u0003\u001f\bU\u0003<\r\u001a";
        objectArray[77] = "JIR\u000f\u0007\fN\u0001O\u000e\u001a6\u0016\u001eHR\u0003Z$L\u000e\r[\bsJ]J\u0004\fOK\u000eQ\u00026";
        objectArray[78] = ".\"4Y%(h*9MB\u04f6\u0015g9O-<.diV;";
        objectArray[79] = "K\u0003n\u0019\u0014JH\u0005y\u001b\u0017+2fPe\u0016\u0013\u0000G'\u0004\u0015\u0015\u0017E$";
        objectArray[80] = "\t~\u0002\u000f!\u0006Ov\u000f\u001bF\u044928U\t+A\n{\u0000\u0002z";
        objectArray[81] = "\u0004{\u0014 1YVuE8M\u000e\u000erO4$\u00027|O$ dP|S9wXQ/H?M";
        objectArray[82] = "/\u000eCL7^-OF]P\u00efF\u0019V\u00022\u0002\u007fFERh;";
        objectArray[83] = "\u0005l+4BX\u000b}we&\u000e4dv5MG^d 8J\"]6qbCH]`|e&";
        objectArray[84] = "\u0001\u0017wC#@\u001f\u0018:\u0014\u001aB\u0016\u000f+I`8\u0018\u0015>@~H\nR6K\u001a\\\u0006\u000b5DtT\u0001\u0016~$~E\u0019\u001b'JvB\u0004PG\u001dd[\u001d\n~J*\\\u0010i";
        objectArray[85] = "7~;|3:5?>mT\u04b6^m/a1a3g+cd_";
        objectArray[86] = "x\u0001p#U\u007f|XncW\u0010/Zc7\u0003Gx\u000b2io)(CniS({Xh";
        objectArray[87] = "\u0002\n(0G\u0015D\u0002%$ \u02479\u001b)7G\u0013^\b.%I";
        objectArray[88] = "=\u001b@b\t\u0011{\u0013Mvn\u01e4\u0006^Mt\u0001\u0005=]\u001dm\u0017";
        objectArray[89] = "5i>\u0012+014fO\u0016-&:\u007fAj+ W<\u0013fv<iaI\u007f|kW";
        objectArray[90] = "qWu\u000f6-7_x\u001bQ\u03d7JFt\b6+-Us\u001a8";
        objectArray[91] = "p\u0014^iFgm\b\u001dk)#}\u0010.yG1m\b\u001eLN#q\u0010\u0003sO#\u0010U\u001cwO;)\u0002RpBX";
        objectArray[92] = "tTGK\u000bx&Z\u0016Sw;p^\u0005_0+\u0019\u0003\u0011J\u0017\u007f%\u0002BQ\u0011EtTGK\u000bx&Z\u0016Sw";
        objectArray[93] = "\u000eW?\u0001\u001eHH_2\u0015y\u00d05]8\u0003BS\\Mi\rG";
        objectArray[94] = "Cd#YD\u001a\u0005l.M#\u0161x\"t_N]@a!T\u001f";
        objectArray[95] = "\u0016y7\u0014wz\u000f+=\u0014\u0005k\u001b;\u0001Och\u00118%rei\u0013*^Wxd\t!/^gu\u000bG";
        objectArray[96] = "<\"MQzhz*@E\u001d\u0513\u0007g@Gr|<d\u0010^d";
        objectArray[97] = "X%vQYp\u001e-{E>\u023bc`{GQdXc+^G";
        objectArray[98] = "\u0012*OSej\u0011zVE\u000f0KqOQj<Kf\\X\u000f5PxG\\a=We\f<0aWu_\u000731Nc5";
        objectArray[99] = "\u0014,Z\\k\u001b\u0000&\u0006@\u0004L\u000e/\u0000BS\u001cV\u007f\\\u0012\u0004\u001bU$YM>\u001f\u001d9XP";
        objectArray[100] = "cy\u0016@\u0012ijf\u0007Btwwx)^\u0012t}{6V\u0012t~i\f?\u000e(tbJCH!`\u007fv";
        objectArray[101] = "\\uEV+\u000eH\u007f\u0019JDRJg\u001bC(`\u001e&C\u001bDKG{\u001bFyJ\u001du\u0007$}ID}\u0018\u001d*\u0007Cp{";
        objectArray[102] = "\u0018\u0015/\u001e+M\u001aT*\u000fL\u03e0q\u0005)\u0013>O\u0014\u0007h\u0016/";
        objectArray[103] = "\u001eR\u001e\u0017H\u0002\u001a\u000b\u001c\u001aq\u001c\u000eM\u0006\u0012\u001d.]\r_IOy\u0004_\u0001L\u001b\u001f\u0000L\u0017\u000eq";
        objectArray[104] = "rq]\u0018]Ur-\\\u0017,@\u001c \u0004[G\tv RV@lur\u0003\fI\u0006u$\u000e\u000b,";
        objectArray[105] = "o05@rT{+i86Wv\blW\"^g8\u000b\u0001$Bjn7\u0000wYlT2F.\\ime\b)Q\n";
        objectArray[106] = "\u001e3>z\u0003K\u00111tkf\u0019\u0010$\u0015j\u0000\u001a\u0010\"\u0004`\u0000\n\u0010(3\u0007\u0005\n\u0004<+w\u0017M\f7O";
        objectArray[107] = "A6]h\u0013C\u0007>P|t\u01acz<ZjOX\u0013,\u000bdJ";
        objectArray[108] = "B\u0003\u0005/MH\u0004\u000b\b;*\u00deyER)G\u000fA\u0006\u0007\"\u0016";
        objectArray[109] = "t0h`u\u000b28et\u0012\u0417Ov?f\u007fLw5jm.";
        objectArray[110] = "\u0016Y\u0012wMHFY\u001761VGW!&WA*\u0016\u001b+\u000eM\u0016J\b Z-\u0014\u001b\u000fvRMFF\u001191\u0014TH\r$\bC\u001aO\u0000G";
        objectArray[111] = "\nBpm\b{LJ}yo\u01fb1\u0004'k\u0002<\tGr`S";
        objectArray[112] = "@<\u000epVQ\u0007aXpDa\u0003l\u000b+O\u001d\u0014{?7^*\u001ed\u0001#R\ry8Y \u000e\u0003I\u007f\u0004v\u000e\u0011y8\u001a)R\u0002@oT._a";
        objectArray[113] = ".63[u`3*pY\u001a#/%l&#!-(l\u001fto*%\u000f";
        objectArray[114] = "cz\u0012i]^a;\u0017x:\u0565\nf]zQXj2\u0016}T;";
        objectArray[115] = "(\u0012[\u001eI]n\u001aV\n.J\u0013\u000e\u001eBOCy\u0019\u0004\u0000\u0014#u\u0010V\u0013NIb\n\u0014H.";
        objectArray[116] = "\u000e\u001a\n)L.\n\t\u001ck&-\u0004\b\rwJ\u001fPIQ(\u0019HP\n\u000evEq\u0007D\t{&";
        objectArray[117] = "1*\b\u007f\u001cPr/\u0002xm\u02e3ImH*\u0017\u000e9iRxP`";
        objectArray[118] = ".\u001ca7WRsFx=\u0000lqJaq1U)\u0017)|_\u0014iHp71";
        objectArray[119] = "5\tt?\u001e+n\no5cu,9w'\u001feWM{'\u0003.kL(<\u0005\u0014";
        objectArray[120] = "m\u001a\u0004\u0018\u0019(.O\u000fI k<\f0\u0014[q;\u0011\n\u0014\\aQIW\u0017D(m\u000bP\r\u001dyQL\u0004\u001fM)i\u000fQ\u0014\u001c\u0010";
        objectArray[121] = "P\u0014J4Q\u000eQNJ78\u001a\rB\u0013pD\r\u001av\u001fwD\u0001\u0006B\t\u000b@\u001b^W\u001c{D\u0001\f\u0010r2F\u0003\u0006NKe\b\u0004\u000b-";
        objectArray[122] = "]hn<t\u0001\u001b`c(\u0013\u0165fbi>(\u001a\u000fr80-";
        objectArray[123] = "\u0005]\u001e\u000bq\u007fX\b\r\u000fqE\u0284c\u001dUu%^^\u001c\u000f{9<Z\u001fVs&\u0005\rQQ~E";
        objectArray[124] = "q:`o|)ug82A;y~\u0016<*5\u001eec%;+$5 5,U'z83\"lp4?>A";
        objectArray[125] = "mLIX\u0019s0\u0016PRNM4\u001eB$\u0012=(w\u0000\u000b\u0007-nK\u0001X\u001c+T";
        objectArray[126] = "F=\u0002C+YR7^_D\u000e\\>X]\u0013Y\u0002n\u000118\u0000]3^\f9ZS/";
        objectArray[127] = "m4NV\u000eH+<CBi\u03feV%\u0012U\u0004Mk<\u0014Z\u0004";
        objectArray[128] = "\u001e8\u001dK\u000fA\u0007j\u0017K}P\u0013z4\f\u0011\u007f\u0017`\u0018\u0015\u0010E~f\fM\u0000PA{\u0010\u000e\u0002?";
        objectArray[129] = "\u001e}I/#CNt\u00144\u001c\u001c\u0012xz%g\u0012\u0015`I\u001b}\u0015\u0013c[?\u001c\u0011\u0002bD9#J\u0001yND";
        objectArray[130] = "4koj4o5xe0\u0004F\u001cGYGX\r4koj4o5xe0";
        objectArray[131] = "G{\u0018\u0003q>\u0002>Z\u0000\u0012~PfXVUn9}NXizKx[X|\u0000G{\u0018\u0003q>\u0002>Z\u0000\u0012";
        objectArray[132] = ".W-sD\u0012h_ g#\u01d7\u0015]*q\u0018\t|M{\u007f\u001d";
        objectArray[133] = "y\u001bh5\u0002'?\u0013e!e\u0253B]?3\b`z\u001ej8Y";
        objectArray[134] = "\u001c}Y<r\u000f_0D1}\u007fN;V$h\u0012n&^(}\u0019IA\u0002p~EGqE-(EUA";
        objectArray[135] = "\t\u000bR\u0000\u0005\u0017O\u0003_\u0014b\u01572H\u0006\u0014\u0002S\u000eIU\u000f\u0004i";
        objectArray[136] = "+h\to+\u00026tJmDG&vY\u007f>p/}P\u007f\"A0\u0010Vn=Y/`D)5RKtHp6]%|Om}=/mW`$S'jJ+D\u00045sSq}S{t^\u0012";
        objectArray[137] = "N2\u0006\u0010NcS,\u001f\u0011(\\|\u0010>'(q_5\u0018\fHlA,\u0019";
        objectArray[138] = "i~Qj#P}t\rvL\u0007s}\u000bt\u001bP,!W\u0018uSl`Uwq\nr W";
        objectArray[139] = "V\n&;xkR\u00190y\u0012h\\\u0018!e~Z\bYz3,\rX_}iwgX\tpn\u00124O\u0007'a+c\u0001\u0000*\u0002";
        objectArray[140] = "_\u0001\u001cF+cK\u001a@>uvf\u0002MQp`Ve\u001bWlm\u0000Y\u001a\u0004wk:";
        objectArray[141] = "\u000eT~>qyHTt'Ma\u0018ne3sv\u001cWq9/j";
        objectArray[142] = "M+D^yUTyN^\u000b\u01b2-,\u0012ZsB\u0017*\u0014\u0014o\u0014-";
        Object[] objectArray2 = objectArray;
        objectArray[143] = "\\Je22P\u001aBh&U\u052eg\f248\u0017_Og?i";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = HUD.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                HUD.j[n] = clazz = Class.forName(k[n]);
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
        Field field = HUD.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = HUD.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = HUD.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = HUD.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HUD.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HUD.o(clazz3, string2, clazz2)) != null) {
                    HUD.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HUD.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HUD.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HUD.D(4288162020383306L, 0L);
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
        Method method = HUD.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = HUD.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = HUD.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = HUD.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HUD.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HUD.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        HUD.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HUD.D(4288162020383306L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HUD.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HUD.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HUD.D(4288162020383306L, 0L);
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
            if (c == '\u00d6' || c == 'J' || c == 'M' || c == '\u00fc') {
                field = HUD.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = HUD.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ed' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = HUD.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/HUD" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(HUD.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HUD.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(HUD.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}


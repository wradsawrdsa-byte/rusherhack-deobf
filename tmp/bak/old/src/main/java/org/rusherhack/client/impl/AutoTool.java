/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.AtomicDouble
 */
package org.rusherhack.client.impl;

import com.google.common.util.concurrent.AtomicDouble;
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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1322;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1893;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2815;
import net.minecraft.class_310;
import net.minecraft.class_465;
import net.minecraft.class_4970;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import org.rusherhack.client.GlobalsImpl14;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl44;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$259;
import org.rusherhack.client.impl.Aura;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.events.game.Game$7;
import org.rusherhack.client.impl.events.game.EventCancellableImpl19;
import org.rusherhack.client.impl.invoke43;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoTool
extends ToggleableModule {
    private int W;
    private float field163;
    private boolean field349;
    private final NumberSetting<Integer> invoke17;
    public final BooleanSetting field332;
    private final Timer field220;
    private final BooleanSetting field122;
    private final BooleanSetting field393;
    private final BooleanSetting field506;
    private final BooleanSetting invoke57;
    private final BooleanSetting field180;
    private final EnumSetting<Rusherhack$259> invoke42;
    private final NumberSetting<Integer> string55;
    public static AutoTool field37;
    private int field198;
    private final BooleanSetting method41;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void field367(int n, int n2) {
        block5: {
            class_310 class_3102;
            block4: {
                long l = a ^ 0x53801360D091L;
                int n3 = n;
                n = n2;
                n2 = n3;
                int n4 = AutoEat.invoke21();
                Globals.mc.field_1761.method_2906(Globals.mc.field_1724.field_7512.field_7763, n2, n, class_1713.field_7791, (class_1657)((Object)((class_1713)((Object)Globals.mc.field_1724))));
                Globals.mc.field_1761.method_2927();
                int n5 = n4;
                try {
                    try {
                        class_3102 = Globals.mc;
                        if (n5 != 0) break block4;
                        if (class_3102.field_1755 instanceof class_465) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw AutoTool.a(class_1512);
                    }
                    class_3102 = Globals.mc;
                }
                catch (class_151 class_1513) {
                    throw AutoTool.a(class_1513);
                }
            }
            class_3102.field_1724.field_3944.method_52787(new class_2815(Globals.mc.field_1724.field_7512.field_7763));
        }
    }

    @Override
    public void setToggled(boolean bl) {
        long l = a ^ 0x94B90D029CFL;
        boolean bl2 = bl;
        AutoTool module_9C7AF0 = this;
        super.setToggled(bl2);
        RusherhackImpl44.string72.string118(bl2);
    }

    private int field347(class_2338 object) {
        int n;
        block5: {
            Object object2;
            block6: {
                long l = a ^ 0x5818BE8BCFA9L;
                int n2 = AutoEat.string85();
                AutoTool module_9C7AF0 = object2;
                object2 = object;
                object = module_9C7AF0;
                object2 = Globals.mc.field_1687.method_8320((class_2338)object2);
                try {
                    try {
                        n = ((class_4970.class_4971)object2).method_26215();
                        if (n2 == 0) break block5;
                        if (n != 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw AutoTool.a(class_1512);
                    }
                    return -1;
                }
                catch (class_151 class_1513) {
                    throw AutoTool.a(class_1513);
                }
            }
            n = ((AutoTool)object).string14((class_2680)object2);
        }
        return n;
    }

    private boolean string47(class_1799 object) {
        int n;
        block18: {
            int n2;
            block19: {
                int n3;
                block16: {
                    block17: {
                        boolean bl;
                        block14: {
                            long l = a ^ 0x4E6EF891053FL;
                            n3 = AutoEat.invoke21();
                            AutoTool module_9C7AF0 = object2;
                            Object object2 = object;
                            object = module_9C7AF0;
                            try {
                                block15: {
                                    try {
                                        try {
                                            try {
                                                bl = ((class_1799)object2).method_7960();
                                                if (n3 != 0) break block14;
                                                if (!bl) {
                                                }
                                                break block15;
                                            }
                                            catch (class_151 class_1512) {
                                                throw AutoTool.a(class_1512);
                                            }
                                            n = ((class_1799)object2).method_7936();
                                            if (n3 != 0) break block16;
                                        }
                                        catch (class_151 class_1513) {
                                            throw AutoTool.a(class_1513);
                                        }
                                        if (n != 0) break block17;
                                    }
                                    catch (class_151 class_1514) {
                                        throw AutoTool.a(class_1514);
                                    }
                                }
                                bl = true;
                            }
                            catch (class_151 class_1515) {
                                throw AutoTool.a(class_1515);
                            }
                        }
                        return bl;
                    }
                    n = (int)(ItemUtils.getDurability((class_1799)object2) * 100.0f);
                }
                try {
                    try {
                        n2 = (Integer)((AutoTool)object).invoke17.getValue();
                        if (n3 != 0) break block18;
                        if (n > n2) {
                        }
                        break block19;
                    }
                    catch (class_151 class_1516) {
                        throw AutoTool.a(class_1516);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1517) {
                    throw AutoTool.a(class_1517);
                }
            }
            n = 0;
            n2 = 1;
        }
        return n != 0;
    }

    public double field309(class_1799 class_17992, class_1309 class_13092) {
        Object object;
        block2: {
            long l = a ^ 0x6E8A73D46577L;
            AutoTool module_9C7AF0 = this;
            Object object2 = AutoTool.e("N", (Object)AutoTool.e("n", (Object)Globals.mc, (long)1389375357449437346L, (long)l), (Object)AutoTool.e("\u00c6", (long)1390044458255493915L, (long)l), (long)1387631849404977181L, (long)l);
            int n = AutoEat.invoke21();
            Object object3 = this = AutoTool.e("f", (Object)class_17992, (Object)AutoTool.e("\u00c6", (long)1390044458255493915L, (long)l), (Object)class_1304.field_6173, (long)1390717484850246002L, (long)l).iterator();
            while (true) {
                if (!object3.hasNext()) break;
                class_1322 class_13222 = (class_1322)this.next();
                object = object2 + class_13222.comp_2449();
                if (n == 0) {
                    object2 = object;
                    object3 = this;
                    continue;
                }
                break block2;
                break;
            }
            object = (double)AutoTool.e("f", (Object)class_17992, (Object)class_13092, (float)((float)object2), (long)1403358761490335266L, (long)l);
        }
        return object;
    }

// [decompilation] body replaced: obfuscated control flow
    private /* synthetic */ Boolean lambda$getBestDigToolSlot$2(class_2680 var1_2, AtomicDouble var2_4, AtomicInteger var3_5, AtomicInteger var4_6, Integer var5_7, class_1799 var6_8) {
        block72: {
            block73: {
                block71: {
                    block74: {
                        block75: {
                            block70: {
                                block68: {
                                    block69: {
                                        block66: {
                                            block67: {
                                                block64: {
                                                    block65: {
                                                        block62: {
                                                            block63: {
                                                                block60: {
                                                                    block61: {
                                                                        var7_9 = AutoTool.a ^ 32883011033583L;
                                                                        var9_10 = AutoEat.invoke21();
                                                                        var10_11 = this;
                                                                        try {
                                                                            try {
                                                                                v0 = var10_11;
                                                                                v1 = var6_8;
                                                                                if (var9_10 != 0) break block60;
                                                                                if (AutoTool.e("N", (Object)v0, (Object)v1, (long)8064710683547032009L, (long)var7_9) == false) {
                                                                                }
                                                                                break block61;
                                                                            }
                                                                            catch (class_151 v2) {
                                                                                throw AutoTool.a(v2);
                                                                            }
                                                                            return 5 >> 3;
                                                                        }
                                                                        catch (class_151 v3) {
                                                                            throw AutoTool.a(v3);
                                                                        }
                                                                    }
                                                                    v0 = var10_11;
                                                                    v1 = var6_8;
                                                                }
                                                                var0_1 = AutoTool.e("N", (Object)v0, (Object)v1, (Object)var1_2, (long)8061656146735763714L, (long)var7_9);
                                                                try {
                                                                    try {
                                                                        v4 /* !! */  = AutoTool.e("f", class_1893.field_9099, (Object)var6_8, (long)8061164906244197394L, (long)var7_9);
                                                                        if (var9_10 != 0) break block62;
                                                                        if (v4 /* !! */  <= 0) break block63;
                                                                    }
                                                                    catch (class_151 v5) {
                                                                        throw AutoTool.a(v5);
                                                                    }
                                                                    v4 /* !! */  = (CallSite)(5 >> 2);
                                                                    break block62;
                                                                }
                                                                catch (class_151 v6) {
                                                                    throw AutoTool.a(v6);
                                                                }
                                                            }
                                                            v4 /* !! */  = (CallSite)false;
                                                        }
                                                        var11_12 /* !! */  = v4 /* !! */ ;
                                                        try {
                                                            try {
                                                                v7 /* !! */  = AutoTool.e("f", class_1893.field_9130, (Object)var6_8, (long)8061164906244197394L, (long)var7_9);
                                                                if (var9_10 != 0) break block64;
                                                                if (v7 /* !! */  <= 0) break block65;
                                                            }
                                                            catch (class_151 v8) {
                                                                throw AutoTool.a(v8);
                                                            }
                                                            v7 /* !! */  = (CallSite)(3 >> 1);
                                                            break block64;
                                                        }
                                                        catch (class_151 v9) {
                                                            throw AutoTool.a(v9);
                                                        }
                                                    }
                                                    v7 /* !! */  = (CallSite)false;
                                                }
                                                var12_13 /* !! */  = v7 /* !! */ ;
                                                v10 = var1_2;
                                                var1_3 = AutoTool.e("f", (Object)v10, (Object)var6_8, (long)8058078425801471604L, (long)var7_9);
                                                var13_14 = AutoTool.e("f", (Object)v10, (Object)var6_8, (long)8065022089311972215L, (long)var7_9);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                v11 /* !! */  = var12_13 /* !! */ ;
                                                                if (var9_10 != 0) break block66;
                                                                if (v11 /* !! */  == false) break block67;
                                                            }
                                                            catch (class_151 v12) {
                                                                throw AutoTool.a(v12);
                                                            }
                                                            v11 /* !! */  = var13_14;
                                                            if (var9_10 != 0) break block66;
                                                        }
                                                        catch (class_151 v13) {
                                                            throw AutoTool.a(v13);
                                                        }
                                                        if (v11 /* !! */  != false) {
                                                        }
                                                        break block67;
                                                    }
                                                    catch (class_151 v14) {
                                                        throw AutoTool.a(v14);
                                                    }
                                                    if (var10_11.invoke42.getValue() != Rusherhack$259.FORTUNE) break block67;
                                                }
                                                catch (class_151 v15) {
                                                    throw AutoTool.a(v15);
                                                }
                                                var0_1 *= 3.0f;
                                                v16 = var6_8;
                                                break block75;
                                            }
                                            v11 /* !! */  = var11_12 /* !! */ ;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (var9_10 != 0) break block68;
                                                        if (v11 /* !! */  == false) break block69;
                                                    }
                                                    catch (class_151 v17) {
                                                        throw AutoTool.a(v17);
                                                    }
                                                    v11 /* !! */  = var1_3;
                                                    if (var9_10 != 0) break block68;
                                                }
                                                catch (class_151 v18) {
                                                    throw AutoTool.a(v18);
                                                }
                                                if (v11 /* !! */  != false) {
                                                }
                                                break block69;
                                            }
                                            catch (class_151 v19) {
                                                throw AutoTool.a(v19);
                                            }
                                            if (var10_11.invoke42.getValue() != Rusherhack$259.SILKTOUCH) break block69;
                                        }
                                        catch (class_151 v20) {
                                            throw AutoTool.a(v20);
                                        }
                                        var0_1 *= 3.0f;
                                        v16 = var6_8;
                                        break block75;
                                    }
                                    v11 /* !! */  = var11_12 /* !! */ ;
                                }
                                try {
                                    if (v11 /* !! */  != false) break block70;
                                    if (var10_11.invoke42.getValue() == Rusherhack$259.SILKTOUCH) break block70;
                                }
                                catch (class_151 v21) {
                                    throw AutoTool.a(v21);
                                }
                                var0_1 *= 1.01f;
                            }
                            v16 = var6_8;
                        }
                        var1_3 = AutoTool.e("N", (Object)v16, (long)8060746082850819120L, (long)var7_9) - AutoTool.e("N", (Object)var6_8, (long)8058526380693217522L, (long)var7_9);
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (var9_10 != 0) break block71;
                                                            if (!((double)var0_1 > var2_4.get())) {
                                                            }
;
                                                        }
                                                        catch (class_151 v22) {
                                                            throw AutoTool.a(v22);
                                                        }
                                                        v23 /* !! */  = ((Boolean)var10_11.field506.getValue()).booleanValue();
                                                        if (var9_10 != 0) break block72;
                                                    }
                                                    catch (class_151 v24) {
                                                        throw AutoTool.a(v24);
                                                    }
                                                    if (v23 /* !! */  != 0) {
                                                    }
                                                    break block73;
                                                }
                                                catch (class_151 v25) {
                                                    throw AutoTool.a(v25);
                                                }
                                                tmp0 = (double)var0_1 - var2_4.doubleValue();
                                                v23 /* !! */  = tmp0 == 0.0 ? 0 : (tmp0 > 0.0 ? 1 : -1);
                                                if (var9_10 != 0) break block72;
                                            }
                                            catch (class_151 v26) {
                                                throw AutoTool.a(v26);
                                            }
                                            if (v23 /* !! */  == 0) {
                                            }
                                            break block73;
                                        }
                                        catch (class_151 v27) {
                                            throw AutoTool.a(v27);
                                        }
                                        v23 /* !! */  = var3_5.get();
                                        if (var9_10 != 0) break block72;
                                    }
                                    catch (class_151 v28) {
                                        throw AutoTool.a(v28);
                                    }
                                    if (v23 /* !! */  <= 0) break block73;
                                }
                                catch (class_151 v29) {
                                    throw AutoTool.a(v29);
                                }
                                v23 /* !! */  = (int)var1_3;
                                if (var9_10 != 0) break block74;
                            }
                            catch (class_151 v30) {
                                throw AutoTool.a(v30);
                            }
                            if (v23 /* !! */  != 0) {
                            }
;
                        }
                        catch (class_151 v31) {
                            throw AutoTool.a(v31);
                        }
                        v23 /* !! */  = (int)var1_3;
                    }
                    try {
                        try {
                            v32 = var3_5.get();
                            if (var9_10 != 0) break block72;
                            if (v23 /* !! */  > v32) {
                            }
                            break block73;
                        }
                        catch (class_151 v33) {
                            throw AutoTool.a(v33);
                        }
lbl267:
                        // 3 sources

                        var2_4.set((double)var0_1);
                    }
                    catch (class_151 v34) {
                        throw AutoTool.a(v34);
                    }
                }
                var3_5.set((int)var1_3);
                var4_6.set(var5_7);
            }
            v23 /* !! */  = 0;
            v32 = 1;
        }
        return (boolean)v23 /* !! */ ;
    }

// [decompilation] body replaced: obfuscated control flow
    public float field173(class_1799 var1_2, class_2680 var2_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public AutoTool() {
        super("AutoTool", RusherhackImpl25.field83("F s:j4s<d4k9~ut\"n!d2='!hus=bue0t!'!h:k"), ModuleCategory.PLAYER);
        long l = a ^ 0xD797987AE78L;
        long unused0 = 0x61E83FB59AD6F6B4L ^ l;
        long unused1 = 0x37D79BFAF5A9110BL ^ l;
        AutoTool module_9C7AF0 = this;
        long unused2 = 0x6B98598EF73D5014L ^ l;
        this.field180 = new BooleanSetting("Attacking", (2 ^ 3) != 0);
        AutoTool module_9C7AF02 = this;
        long unused3 = 0x2C5DA148486CE5C4L ^ l;
        long unused4 = 0x5E2CD4B39A7D31F3L ^ l;
        module_9C7AF0.invoke57 = new BooleanSetting(RusherhackImpl25.field83("<enc:5677b9e3>"), "Use an axe to disable the targets shield", 5 >> 2);
        AutoTool module_9C7AF03 = this;
        long unused5 = 0x42038E34114D420L ^ l;
        this.method41 = new BooleanSetting(RusherhackImpl25.field83("<enc:296eda6c>"), 3 >> 2);
        AutoTool module_9C7AF04 = this;
        long unused6 = 0x5C54B09598DCD180L ^ l;
        this.field332 = new BooleanSetting("w{T{Tu", (2 ^ 3) != 0);
        AutoTool module_9C7AF05 = this;
        long unused7 = 0x5400488DCCCE7557L ^ l;
        long unused8 = 0x6DA3474251ADFC8DL ^ l;
        this.invoke42 = new EnumSetting<Rusherhack$259>(RusherhackImpl25.field83("<enc:42c82f73>"), "Which enchant to prioritize for blocks benefit from both", Rusherhack$259.FORTUNE);
        AutoTool module_9C7AF06 = this;
        long unused9 = 0x35E245CAC3439A0AL ^ l;
        long unused10 = 0x7503037220326406L ^ l;
        this.field506 = new BooleanSetting(RusherhackImpl25.field83("<enc:307fe491>"), "Always use the lowest durability tool", (2 & 5) != 0);
        AutoTool module_9C7AF07 = this;
        long unused11 = 0x3A3309FC538944FBL ^ l;
        long unused12 = 0x3F39863B46BF62E2L ^ l;
        this.field122 = new BooleanSetting(RusherhackImpl25.field83("<enc:6c2dec7f>"), "Swap back to the previous item", (2 ^ 3) != 0);
        AutoTool module_9C7AF08 = this;
        long unused13 = 0x212B0FEBB2F42EA1L ^ l;
        long unused14 = 0x6C8314B9367F0D40L ^ l;
        this.field393 = new BooleanSetting(RusherhackImpl25.field83("N;q0i!h'~"), "Pull tools out of the inventory", 5 >> 2);
        AutoTool module_9C7AF09 = this;
        long unused15 = 0x42C96E2BECBEB9B4L ^ l;
        this.invoke17 = new NumberSetting<Integer>(RusherhackImpl25.field83("<enc:53964b0e>"), 5 >> 2, 3 ^ 3, (int)100);
        AutoTool module_9C7AF010 = this;
        long unused16 = 0x2A96BC7925DD7806L ^ l;
        this.string55 = new NumberSetting<Integer>("V_~[k", 3 & 4, 2 & 5, (int)20);
        AutoTool module_9C7AF011 = this;
        this.field220 = new Timer();
        this.field198 = -1;
        this.W = -1;
        field37 = this;
        long unused17 = 0x5BB23EBBF86EA586L ^ l;
        AutoTool module_9C7AF012 = this;
        ((RusherhackImpl49)((Object)field479.field381)).invoke29().registerField(module_9C7AF012, RusherhackImpl25.field83("1b9f,S<j0u"), (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)() -> {
            long l = a ^ 0x31D3BBB391FDL;
            return this.field220;
        })))));
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.invoke57;
        settingArray[2 ^ 3] = this.method41;
        AutoTool.e("N", (Object)this.field180, (Object)settingArray, (long)-2847036621206063258L, (long)l);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = this.invoke42;
        settingArray2[3 & 5] = this.field506;
        AutoTool.e("N", (Object)this.field332, (Object)settingArray2, (long)-2847036621206063258L, (long)l);
        Setting[] settingArray3 = new Setting[6];
        settingArray3[5 >> 3] = this.field180;
        settingArray3[3 >> 1] = this.field332;
        settingArray3[2] = this.field122;
        settingArray3[3] = this.field393;
        settingArray3[4] = this.invoke17;
        settingArray3[5] = this.string55;
        AutoTool.e("N", (Object)this, (Object)settingArray3, (long)-2849119728393294831L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    public void string119(EventInteract eventInteract) {
        AutoTool module_9C7AF0;
        block82: {
            AutoTool module_9C7AF02;
            int n;
            block81: {
                Object object;
                int n2;
                block80: {
                    int n3;
                    long l;
                    block71: {
                        block72: {
                            block77: {
                                block74: {
                                    int n4;
                                    Object object2;
                                    block73: {
                                        int n5;
                                        block68: {
                                            class_1309 class_13092;
                                            block69: {
                                                AutoTool module_9C7AF03;
                                                block70: {
                                                    block66: {
                                                        block67: {
                                                            block65: {
                                                                block64: {
                                                                    Object object3;
                                                                    block63: {
                                                                        EventInteract eventInteract2;
                                                                        block62: {
                                                                            l = a ^ 0x4AEC3981C2B2L;
                                                                            n3 = AutoEat.invoke21();
                                                                            module_9C7AF0 = this;
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if ((Boolean)module_9C7AF0.field180.getValue() == false) return;
                                                                                        eventInteract2 = eventInteract;
                                                                                        if (n3 != 0) break block62;
                                                                                    }
                                                                                    catch (class_151 class_1512) {
                                                                                        throw AutoTool.a(class_1512);
                                                                                    }
                                                                                    if (eventInteract2.getAction() != EventInteract$Action.ATTACK) return;
                                                                                }
                                                                                catch (class_151 class_1513) {
                                                                                    throw AutoTool.a(class_1513);
                                                                                }
                                                                                eventInteract2 = eventInteract;
                                                                            }
                                                                            catch (class_151 class_1514) {
                                                                                throw AutoTool.a(class_1514);
                                                                            }
                                                                        }
                                                                        object3 = this = eventInteract2.getTargetEntity();
                                                                        try {
                                                                            try {
                                                                                if (n3 != 0) break block63;
                                                                                if (!(object3 instanceof class_1309)) return;
                                                                            }
                                                                            catch (class_151 class_1515) {
                                                                                throw AutoTool.a(class_1515);
                                                                            }
                                                                            object3 = this;
                                                                        }
                                                                        catch (class_151 class_1516) {
                                                                            throw AutoTool.a(class_1516);
                                                                        }
                                                                    }
                                                                    class_13092 = (class_1309)object3;
                                                                    try {
                                                                        if (n3 != 0) {
                                                                            return;
                                                                        }
                                                                    }
                                                                    catch (class_151 class_1517) {
                                                                        throw AutoTool.a(class_1517);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            n5 = AutoEat.field70.invoke133();
                                                                            if (n3 != 0) break block64;
                                                                            if (n5 != 0) return;
                                                                        }
                                                                        catch (class_151 class_1518) {
                                                                            throw AutoTool.a(class_1518);
                                                                        }
                                                                        n5 = AutoTotem.field318.field305();
                                                                    }
                                                                    catch (class_151 class_1519) {
                                                                        throw AutoTool.a(class_1519);
                                                                    }
                                                                }
                                                                try {
                                                                    if (n3 != 0) break block65;
                                                                    if (n5 != 0) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (class_151 class_15110) {
                                                                    throw AutoTool.a(class_15110);
                                                                }
                                                                n5 = ((Boolean)module_9C7AF0.method41.getValue()).booleanValue();
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (n3 != 0) break block66;
                                                                        if (n5 == 0) break block67;
                                                                    }
                                                                    catch (class_151 class_15111) {
                                                                        throw AutoTool.a(class_15111);
                                                                    }
                                                                    if (Aura.field410.string87() == null) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (class_151 class_15112) {
                                                                    throw AutoTool.a(class_15112);
                                                                }
                                                            }
                                                            catch (class_151 class_15113) {
                                                                throw AutoTool.a(class_15113);
                                                            }
                                                        }
                                                        AutoTool module_9C7AF04 = module_9C7AF0;
                                                        n5 = module_9C7AF04.field220.ticksPassed((Integer)module_9C7AF04.string55.getValue()) ? 1 : 0;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (n3 != 0) break block68;
                                                                    if (n5 != 0) break block69;
                                                                }
                                                                catch (class_151 class_15114) {
                                                                    throw AutoTool.a(class_15114);
                                                                }
                                                                module_9C7AF03 = module_9C7AF0;
                                                                if (n3 != 0) break block70;
                                                            }
                                                            catch (class_151 class_15115) {
                                                                throw AutoTool.a(class_15115);
                                                            }
                                                            if (!module_9C7AF03.field349) return;
                                                        }
                                                        catch (class_151 class_15116) {
                                                            throw AutoTool.a(class_15116);
                                                        }
                                                        module_9C7AF03 = module_9C7AF0;
                                                    }
                                                    catch (class_151 class_15117) {
                                                        throw AutoTool.a(class_15117);
                                                    }
                                                }
                                                module_9C7AF03.field220.reset();
                                                return;
                                            }
                                            n5 = module_9C7AF0.string143(class_13092);
                                        }
                                        n2 = n = n5;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        object = -1;
                                                        if (n3 != 0) break block71;
                                                        if (n2 != object) break block72;
                                                    }
                                                    catch (class_151 class_15118) {
                                                        throw AutoTool.a(class_15118);
                                                    }
                                                    object2 = module_9C7AF0.string47(Globals.mc.field_1724.method_6047());
                                                    if (n3 != 0) break block73;
                                                }
                                                catch (class_151 class_15119) {
                                                    throw AutoTool.a(class_15119);
                                                }
                                                if (object2 != 0) break block74;
                                            }
                                            catch (class_151 class_15120) {
                                                throw AutoTool.a(class_15120);
                                            }
                                            object2 = 44;
                                        }
                                        catch (class_151 class_15121) {
                                            throw AutoTool.a(class_15121);
                                        }
                                    }
                                    int n6 = n4 = object2;
                                    while (true) {
                                        block79: {
                                            block78: {
                                                CallSite callSite;
                                                block76: {
                                                    block75: {
                                                        try {
                                                            try {
                                                                if (!((Boolean)module_9C7AF0.field393.getValue()).booleanValue()) break block75;
                                                                callSite = 9;
                                                                if (n3 == 0) {
                                                                    // empty if block
                                                                }
                                                                break block76;
                                                            }
                                                            catch (class_151 class_15122) {
                                                                throw AutoTool.a(class_15122);
                                                            }
                                                        }
                                                        catch (class_151 class_15123) {
                                                            throw AutoTool.a(class_15123);
                                                        }
                                                    }
                                                    callSite = 36;
                                                }
                                                if (n6 < callSite) break;
                                                class_1799 class_17992 = Globals.mc.field_1724.field_7498.method_7611(n4).method_7677();
                                                try {
                                                    try {
                                                        try {
                                                            n2 = class_17992.method_7960() ? 1 : 0;
                                                            if (n3 != 0) break block77;
                                                            if (n2 != 0) break block78;
                                                        }
                                                        catch (class_151 class_15124) {
                                                            throw AutoTool.a(class_15124);
                                                        }
                                                        n6 = module_9C7AF0.string47(class_17992) ? 1 : 0;
                                                        if (n3 != 0) continue;
                                                    }
                                                    catch (class_151 class_15125) {
                                                        throw AutoTool.a(class_15125);
                                                    }
                                                    if (n6 == 0) break block79;
                                                }
                                                catch (class_151 class_15126) {
                                                    throw AutoTool.a(class_15126);
                                                }
                                            }
                                            n2 = n = n4;
                                            break block77;
                                        }
                                        n6 = --n4;
                                    }
                                }
                                n2 = n;
                            }
                            try {
                                object = -1;
                                if (n3 != 0) break block71;
                                if (n2 == object) {
                                    return;
                                }
                            }
                            catch (class_151 class_15127) {
                                throw AutoTool.a(class_15127);
                            }
                        }
                        n2 = n;
                        object = 36;
                    }
                    try {
                        try {
                            if (n3 != 0) break block80;
                            if (n2 < object) break block81;
                        }
                        catch (class_151 class_15128) {
                            throw AutoTool.a(class_15128);
                        }
                        n2 = n;
                        object = 9;
                    }
                    catch (class_151 class_15129) {
                        throw AutoTool.a(class_15129);
                    }
                }
                InventoryUtils.setHotbarSlot(n2 % object);
                module_9C7AF02 = module_9C7AF0;
                break block82;
            }
            module_9C7AF02 = module_9C7AF0;
            module_9C7AF0.W = n;
            AutoTool.field367(module_9C7AF0.W, InventoryUtils.getSelectedHotbarSlot());
        }
        module_9C7AF02.field349 = true;
        module_9C7AF0.field220.reset();
    }

    private double invoke44(class_1799 object, class_1309 class_13092) {
        double d;
        block12: {
            boolean bl;
            block13: {
                int n;
                block11: {
                    long l = a ^ 0x7C083E8C4909L;
                    n = AutoEat.invoke21();
                    AutoTool module_9C7AF0 = object2;
                    Object object2 = object;
                    Object object3 = object = module_9C7AF0;
                    d = ((AutoTool)object3).field309((class_1799)object2, (class_1309)((Object)((class_1799)((Object)class_13092))));
                    double d2 = ((AutoTool)object3).field302((class_1799)object2);
                    d *= d2;
                    try {
                        try {
                            bl = (Boolean)((AutoTool)object3).invoke57.getValue();
                            if (n != 0) break block11;
                            if (bl) {
                            }
                            break block12;
                        }
                        catch (class_151 class_1512) {
                            throw AutoTool.a(class_1512);
                        }
                        bl = class_13092.method_6039();
                    }
                    catch (class_151 class_1513) {
                        throw AutoTool.a(class_1513);
                    }
                }
                try {
                    try {
                        if (n != 0) break block13;
                        if (bl) {
                        }
                        break block12;
                    }
                    catch (class_151 class_1514) {
                        throw AutoTool.a(class_1514);
                    }
                    bl = ItemUtils.isAxe((class_1799)object2);
                }
                catch (class_151 class_1515) {
                    throw AutoTool.a(class_1515);
                }
            }
            if (bl) {
                d *= 10.0;
            }
        }
        return d;
    }

    private int string143(class_1309 class_13092) {
        AtomicInteger atomicInteger;
        long l = a ^ 0x1882DE0C49C9L;
        AutoTool module_9C7AF0 = atomicInteger;
        AtomicDouble atomicDouble = new AtomicDouble((double)AutoTool.e("N", (Object)module_9C7AF0, (Object)AutoTool.e("N", (Object)AutoTool.e("n", (Object)Globals.mc, (long)4609007120315886620L, (long)l), (long)4608107005896211850L, (long)l), (Object)class_13092, (long)4596771959473683701L, (long)l));
        atomicInteger = new AtomicInteger(-1);
        boolean bl = 4 ^ 5;
        InventoryUtils.loopInventory((n, object) -> {
            Object object2;
            block12: {
                block13: {
                    Object object3;
                    Object object4;
                    int n2;
                    long l;
                    block10: {
                        Object object5;
                        block11: {
                            l = a ^ 0x53538F1B41D2L;
                            n2 = AutoEat.string85();
                            AutoTool module_9C7AF0 = object5;
                            object5 = object;
                            object = module_9C7AF0;
                            try {
                                try {
                                    Object object3 = object;
                                    object3 = object5;
                                    if (n2 == 0) break block10;
                                    if (AutoTool.e("N", (Object)object4, (Object)object3, (long)4023637620288651764L, (long)l) == false) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw AutoTool.a(class_1512);
                                }
                                return 3 >> 2;
                            }
                            catch (class_151 class_1513) {
                                throw AutoTool.a(class_1513);
                            }
                        }
                        Object object3 = object;
                        object3 = object5;
                    }
                    reference var9_8 = AutoTool.e("N", (Object)object4, (Object)object3, (Object)class_13092, (long)4021794110379701486L, (long)l);
                    try {
                        try {
                            reference tmp0 = var9_8 - atomicDouble.get();
                            object2 = tmp0 == 0 ? 0 : (tmp0 > 0 ? 1 : -1);
                            if (n2 == 0) break block12;
                            if (object2 > 0) {
                            }
                            break block13;
                        }
                        catch (class_151 class_1514) {
                            throw AutoTool.a(class_1514);
                        }
                        atomicDouble.set((double)var9_8);
                        atomicInteger.set((int)n);
                    }
                    catch (class_151 class_1515) {
                        throw AutoTool.a(class_1515);
                    }
                }
                object2 = false;
            }
            return (boolean)object2;
        }, (Boolean)((Setting)((Object)AutoTool.e("n", (Object)module_9C7AF0, (long)4607965784531045984L, (long)l))).getValue(), (2 & 5) != 0, bl, (boolean)((BiFunction)bl));
        return atomicInteger.get();
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(priority=-1)
    private void field416(EventUpdate var1_3) {

    }
    public double field302(class_1799 object) {
        double d;
        block2: {
            long l = a ^ 0x76A126B878D3L;
            AutoTool module_9C7AF0 = iterator;
            Iterator<class_1322> iterator = object;
            object = module_9C7AF0;
            double d2 = Globals.mc.field_1724.method_45326(class_5134.field_23723);
            int n = AutoEat.invoke21();
            Iterator<class_1322> iterator2 = iterator = ItemUtils.getAttributeModifiers((class_1799)((Object)iterator), class_5134.field_23723, (class_1304)((Object)((class_1799)((Object)((class_6880)((Object)class_1304.field_6173)))))).iterator();
            while (true) {
                if (!iterator2.hasNext()) break;
                class_1322 class_13222 = iterator.next();
                d = d2 + class_13222.comp_2449();
                if (n == 0) {
                    d2 = d;
                    iterator2 = iterator;
                    continue;
                }
                break block2;
                break;
            }
            d = d2;
        }
        return d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field301(Game$7 object) {
        block56: {
            Object object2;
            int n;
            block55: {
                CallSite callSite;
                int n2;
                block54: {
                    int n3;
                    long l;
                    block53: {
                        block44: {
                            block45: {
                                int n4;
                                block50: {
                                    block47: {
                                        int n5;
                                        Object object3;
                                        block46: {
                                            boolean bl;
                                            Object object4;
                                            block43: {
                                                l = a ^ 0x55537DE50149L;
                                                n3 = AutoEat.string85();
                                                AutoTool module_9C7AF0 = object4;
                                                object4 = object;
                                                object = module_9C7AF0;
                                                try {
                                                    try {
                                                        try {
                                                            if ((Boolean)((AutoTool)object).field332.getValue() == false) return;
                                                            if (Globals.mc.field_1687 == null) return;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw AutoTool.a(class_1512);
                                                        }
                                                        if (((EventCancellableImpl19)object4).invoke71() == null) {
                                                            return;
                                                        }
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw AutoTool.a(class_1513);
                                                    }
                                                }
                                                catch (class_151 class_1514) {
                                                    throw AutoTool.a(class_1514);
                                                }
                                                try {
                                                    try {
                                                        bl = AutoEat.field70.invoke133();
                                                        if (n3 == 0) break block43;
                                                        if (bl) return;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw AutoTool.a(class_1515);
                                                    }
                                                    bl = AutoTotem.field318.field305();
                                                }
                                                catch (class_151 class_1516) {
                                                    throw AutoTool.a(class_1516);
                                                }
                                            }
                                            if (bl) {
                                                return;
                                            }
                                            object4 = ((EventCancellableImpl19)object4).invoke71();
                                            n2 = n = ((AutoTool)object).field347((class_2338)object4);
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (n3 == 0) break block44;
                                                            if (n2 != -1) break block45;
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw AutoTool.a(class_1517);
                                                        }
                                                        object3 = ((AutoTool)object).string47(Globals.mc.field_1724.method_6047());
                                                        if (n3 == 0) break block46;
                                                    }
                                                    catch (class_151 class_1518) {
                                                        throw AutoTool.a(class_1518);
                                                    }
                                                    if (object3 != 0) break block47;
                                                }
                                                catch (class_151 class_1519) {
                                                    throw AutoTool.a(class_1519);
                                                }
                                                object3 = 44;
                                            }
                                            catch (class_151 class_15110) {
                                                throw AutoTool.a(class_15110);
                                            }
                                        }
                                        int n6 = n5 = object3;
                                        while (true) {
                                            block52: {
                                                block51: {
                                                    CallSite callSite2;
                                                    block49: {
                                                        block48: {
                                                            try {
                                                                try {
                                                                    if (!((Boolean)((AutoTool)object).field393.getValue()).booleanValue()) break block48;
                                                                    callSite2 = 9;
                                                                    if (n3 != 0) {
                                                                        // empty if block
                                                                    }
                                                                    break block49;
                                                                }
                                                                catch (class_151 class_15111) {
                                                                    throw AutoTool.a(class_15111);
                                                                }
                                                            }
                                                            catch (class_151 class_15112) {
                                                                throw AutoTool.a(class_15112);
                                                            }
                                                        }
                                                        callSite2 = 36;
                                                    }
                                                    if (n6 < callSite2) break;
                                                    class_1799 class_17992 = Globals.mc.field_1724.field_7498.method_7611(n5).method_7677();
                                                    try {
                                                        try {
                                                            try {
                                                                n4 = class_17992.method_7960() ? 1 : 0;
                                                                if (n3 == 0) break block50;
                                                                if (n4 != 0) break block51;
                                                            }
                                                            catch (class_151 class_15113) {
                                                                throw AutoTool.a(class_15113);
                                                            }
                                                            n6 = ((AutoTool)object).string47(class_17992) ? 1 : 0;
                                                            if (n3 == 0) continue;
                                                        }
                                                        catch (class_151 class_15114) {
                                                            throw AutoTool.a(class_15114);
                                                        }
                                                        if (n6 == 0) break block52;
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw AutoTool.a(class_15115);
                                                    }
                                                }
                                                n4 = n = n5;
                                                break block50;
                                            }
                                            n6 = --n5;
                                        }
                                    }
                                    n4 = n;
                                }
                                try {
                                    if (n4 == -1) {
                                        ((AutoTool)object).field220.reset();
                                        return;
                                    }
                                }
                                catch (class_151 class_15116) {
                                    throw AutoTool.a(class_15116);
                                }
                            }
                            Object object5 = object;
                            n2 = ((AutoTool)object5).field220.ticksPassed((Integer)((AutoTool)object5).string55.getValue()) ? 1 : 0;
                        }
                        try {
                            if (n3 == 0) break block53;
                            if (n2 == 0) {
                                return;
                            }
                        }
                        catch (class_151 class_15117) {
                            throw AutoTool.a(class_15117);
                        }
                        n2 = n;
                    }
                    try {
                        try {
                            callSite = 36;
                            if (n3 == 0) break block54;
                            if (n2 < callSite) break block55;
                        }
                        catch (class_151 class_15118) {
                            throw AutoTool.a(class_15118);
                        }
                        n2 = n;
                        callSite = 9;
                    }
                    catch (class_151 class_15119) {
                        throw AutoTool.a(class_15119);
                    }
                }
                InventoryUtils.setHotbarSlot(n2 % callSite);
                object2 = object;
                break block56;
            }
            object2 = object;
            ((AutoTool)object).W = n;
            AutoTool.field367(((AutoTool)object).W, InventoryUtils.getSelectedHotbarSlot());
        }
        ((AutoTool)object2).field349 = true;
        ((AutoTool)object).field220.reset();
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x6A4B622B56CL;
        this.field349 = 2 & 5;
    }

    public int string14(class_2680 class_26802) {
        Object object;
        AutoTool module_9C7AF0;
        long l;
        block6: {
            block5: {
                CallSite callSite;
                AutoTool module_9C7AF02;
                block4: {
                    l = a ^ 0x13924A5F95L;
                    int n = invoke43.invoke21();
                    module_9C7AF0 = this;
                    try {
                        try {
                            module_9C7AF02 = module_9C7AF0;
                            callSite = AutoTool.e("N", (Object)AutoTool.e("n", (Object)Globals.mc, (long)3002321086960024128L, (long)l), (long)3003707959133383638L, (long)l);
                            if (n != 0) break block4;
                            if (AutoTool.e("N", (Object)module_9C7AF02, (Object)callSite, (long)2995322943642607539L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw AutoTool.e("f", (Object)class_1512, (long)2996855939847066636L, (long)l);
                        }
                        module_9C7AF02 = module_9C7AF0;
                        callSite = AutoTool.e("N", (Object)AutoTool.e("n", (Object)Globals.mc, (long)3002321086960024128L, (long)l), (long)3003707959133383638L, (long)l);
                    }
                    catch (class_151 class_1513) {
                        throw AutoTool.e("f", (Object)class_1513, (long)2996855939847066636L, (long)l);
                    }
                }
                object = AutoTool.e("N", (Object)module_9C7AF02, (Object)callSite, (Object)class_26802, (long)2997950902171391864L, (long)l) * 1.01f;
                break block6;
            }
            object = 0.0f;
        }
        float f = object;
        AtomicDouble atomicDouble = new AtomicDouble((double)f);
        AtomicInteger atomicInteger = new AtomicInteger(5 >> 3);
        AtomicInteger atomicInteger2 = new AtomicInteger(-1);
        boolean bl = 3 & 5;
        InventoryUtils.loopInventory((arg_0, arg_1) -> module_9C7AF0.lambda$getBestDigToolSlot$2(class_26802, atomicDouble, atomicInteger, atomicInteger2, arg_0, arg_1), (Boolean)((Setting)((Object)AutoTool.e("n", (Object)module_9C7AF0, (long)3003567690991704124L, (long)l))).getValue(), 5 >> 3, bl, (boolean)((BiFunction)bl));
        return atomicInteger2.get();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6046;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoTool", exception);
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
            AutoTool.c[n2] = AutoTool.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoTool.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoTool" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7793;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoTool", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoTool.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoTool.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoTool" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 24;
            case 1 -> 61;
            case 2 -> 17;
            case 3 -> 27;
            case 4 -> 47;
            case 5 -> 56;
            case 6 -> 63;
            case 7 -> 49;
            case 8 -> 26;
            case 9 -> 12;
            case 10 -> 9;
            case 11 -> 19;
            case 12 -> 29;
            case 13 -> 4;
            case 14 -> 15;
            case 15 -> 57;
            case 16 -> 62;
            case 17 -> 10;
            case 18 -> 18;
            case 19 -> 5;
            case 20 -> 42;
            case 21 -> 58;
            case 22 -> 6;
            case 23 -> 54;
            case 24 -> 60;
            case 25 -> 21;
            case 26 -> 25;
            case 27 -> 28;
            case 28 -> 44;
            case 29 -> 3;
            case 30 -> 2;
            case 31 -> 23;
            case 32 -> 43;
            case 33 -> 40;
            case 34 -> 0;
            case 35 -> 37;
            case 36 -> 48;
            case 37 -> 8;
            case 38 -> 30;
            case 39 -> 35;
            case 40 -> 51;
            case 41 -> 36;
            case 42 -> 55;
            case 43 -> 14;
            case 44 -> 1;
            case 45 -> 16;
            case 46 -> 33;
            case 47 -> 20;
            case 48 -> 11;
            case 49 -> 53;
            case 50 -> 41;
            case 51 -> 45;
            case 52 -> 39;
            case 53 -> 22;
            case 54 -> 13;
            case 55 -> 46;
            case 56 -> 34;
            case 57 -> 7;
            case 58 -> 31;
            case 59 -> 59;
            case 60 -> 52;
            case 61 -> 38;
            case 62 -> 32;
            default -> 50;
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
        AutoTool.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "!pEepJ-xD.9F-rE$y\u000b7kA'9F-qK>eW'q\\eVQ-rA(SJ7}D.";
        objectArray[1] = Double.TYPE;
        AutoTool.k[1] = "java/lang/Double";
        objectArray[2] = Void.TYPE;
        AutoTool.k[2] = "java/lang/Void";
        objectArray[3] = "dK\u0016\u0016\u0013\u0014oD\u0007Y\u007f\u0017aF\u0005\u0016S";
        objectArray[4] = Boolean.TYPE;
        AutoTool.k[4] = "java/lang/Boolean";
        objectArray[5] = "k\u0017}CFTw\r\u007f\u001f\\@g\u000e4\u000eXHa\u000bnC]Lt\t4\u01f1";
        objectArray[6] = "\u0018\u0007\u0001\u0010\u0015L\u0018\u0007\u0016L\u0019C\u0002L\u0016R\u0019V\u0005=D\tA\u001c";
        objectArray[7] = "7=\u000b\u0012}\u0014<2\u001a]\u001a\u0016)9\u001a\u0016!";
        objectArray[8] = Integer.TYPE;
        AutoTool.k[8] = "java/lang/Integer";
        objectArray[9] = "\u007f]{*f?\u007f]lvj0e\u0016lhj%bg>1:";
        objectArray[10] = "<m\u001c |Q<m\u000b|p^&&\u000bbpK!WY=!\u0001";
        objectArray[11] = "\u00199T\u0005K\u0014\u00071NJ\u0006\u000e\u001d;W\u0016\u0017\u0004\u001d,\f\u0005\u0011\u000e\u001e1AJ$\u0015\u001c5K\u0007,\u000f\u0007=E\u0001\u0017";
        objectArray[12] = "\u000f\u0005i|x\u0004\u0013\u001fk b\u0010\u0003\u001c 1f\u0018\u0005\u0019z|c\u001c\u0010\u001b \u024a";
        objectArray[13] = "\u000b%T\u0000[m\u0017?V\\Ay\u0007<\u001dMEq\u00019G\u0000Hh\ryVXLv\u0010$\u001d^Ey\u001d2A\u0000ln\u00019GgGl\u0001%RM]";
        objectArray[14] = "\"Vw{\u0001%\"V`'\r*8\u001d`9\r??l2gU{";
        objectArray[15] = "Z\u0015yT\u0005VZ\u0015n\b\tY@^n\u0016\tLG/>KX";
        objectArray[16] = "t<<\u0004\u007f_t<+XsPnw+FsEi\u0006\u007f\u001e$";
        objectArray[17] = "(`9\u007fFS4z;#\\G$yp2[T\"<-4@R.|9\u007fgC3f7?S";
        objectArray[18] = "\u0018kq\u001f)5\u0013d`PH;\u0018od\n";
        objectArray[19] = "\u0002?Li\u0007*\u0002?[5\u000b%\u0018t[+\u000b0\u001f\u0005\tpXp";
        objectArray[20] = "/p\u0017t\t\u007f/p\u0000(\u0005p5;\u00006\u0005e2JRmW#";
        objectArray[21] = "Df\u001ef\u001bkX|\u001c:\u0001\u007fH\u007fW+\u0005wNz\rf\bnB:\f<\u0000rX:0&\u001f{E`\u0016:\u0010K_}\u0015;";
        objectArray[22] = "s\r^m\u0017\u001fo\u0017\\1\r\u000b\u007f\u0014\u0017 \t\u0003y\u0011Mm\f\u0007l\u0013\u0017\u01b3";
        objectArray[23] = "H|Bd\u0003\u0006Tf@8\u0019\u0012De\u000b)\u001e\u0001B P>\u0018\u001fT q#\u001c\u0016U";
        objectArray[24] = "b\u00189\u000e,0~\u0002;R6$n\u0001pC2,h\u0004*\u000e?5dD;V;+y\u0019pP2$t\u000f,\u000e\u001b3h\u0004*i01h\u0018?C*aL\t*I1+";
        objectArray[25] = "\u0014Gu\\/4\b]w\u00005 \u0018^<\u001123\u001e\u001ba\u0017)5\u0012[u\\\u00134\u0016Ww\u0000\u000e$\u000fA{\u001c:";
        objectArray[26] = "U\u001f\u0006Mv\u0010I\u0005\u0004\u0011l\u0004Y\u0006O\u0000k\u0017_C\u0012\u0006p\u0011S\u0003\u0006MF\nU\u0001\u0004\u0002j6_\u0019\u0015\nj\u0002";
        objectArray[27] = "NfJ=;SR|Ha!GB\u007f\u0003p%ODzY= KQx\u0003\u01be";
        objectArray[28] = "0R>(s\u0001,H<ti\u0015<Kwem\u001d:N-(`\u00046\u000e\u001ejn\u0016>L*";
        objectArray[29] = "9;\\\rW\u0012'3FB\u001f\u0012=9^\u0005\u0016\t}\u0018C*\f\t0.C\u0003\u0017";
        objectArray[30] = "\u0017\u0015&7y\u0007\u000b\u000f$kc\u0013\u001b\fozg\u001b\u001d\t57j\u0002\u0011I4mb\u001e\u000bI\bmn\u001f-\u0013(ux";
        objectArray[31] = "59e'7@59r{;O/rre;Z(\u0003 :j\u001d";
        objectArray[32] = "pW\u0016O\n\u0006pW\u0001\u0013\u0006\tj\u001c\u0001\r\u0006\u001cmmTY__";
        objectArray[33] = "PX\u0003U\u0003eNP\u0019\u001an\u007fVU\u0010WYyUW";
        objectArray[34] = "\\h>yH+B`$6/*S{)l\t,";
        objectArray[35] = "(u}\bX{(ujTTt2>jJTa5O<\u0017\u0006&";
        objectArray[36] = "f\u000f\u0007Ce,f\u000f\u0010\u001fi#|D\u0010\u0001i6{5B^:w";
        objectArray[37] = "syG\u0007\u0004\u0019syP[\b\u0016i2PE\b\u0003nC\u0001\u001fQ@";
        objectArray[38] = Float.TYPE;
        AutoTool.k[38] = "java/lang/Float";
        objectArray[39] = "0eu\u001aY\u0002,\u007fwFC\u0016<|<WG\u001e:yf\u001a\u015d";
        objectArray[40] = "U&o\u0012AZI<mN[NY?&__F_:|\u0012ZBJ8&\u0194";
        objectArray[41] = "2%Md\u0007 9*\\+z8*-Ub";
        objectArray[42] = ";Z0\u0002U}'@2^Oi7CyOKa1F#\u0002Fx=\u0006$UT|1Eyeaa1D3~Bo=[#^^,\u0015K4IT{;Z";
        objectArray[43] = "\u0001\u001dqne!\u001d\u0007s2\u007f5\r\u00048#x&\u000bAe%c \u0007\u0001qnR:\u001b\u0002E%c \u0007\u0001q";
        objectArray[44] = "` rVV\u0000I\u0019nLT\\S\r~O\u001fMT\u001ex\nBKO\u0018tJV\u0000h\tiPX@\\W";
        objectArray[45] = "\u0016[r,\u001d!\nApp\u00075\u001aB;a\u0003=\u001cGa,\u00069\tE;\u01d0";
        objectArray[46] = "sq\rk1,ok\u000f7+8\u007fhD&/0ym\u001ek\")u-\f \"-iq\u000fk.6xv\u0006 m\u0014sg\u001f)&";
        objectArray[47] = "8 xX;H\u0011\u0019dB9\u0014\u000b\rtAr\u0005\f\u001er\u0004/\u0003\u0017\u0018~D;H0\tc^5\b\u0004W";
        objectArray[48] = "\u000e\u0001~j<\u001d\u0012\u001b|6&\t\u0002\u00187'\"\u0001\u0004\u001dmj'\u0005\u0011\u001f7\u0138";
        objectArray[49] = "\u0016hql$h\nrs0>|\u001aq8!9o\u001c4u-;p\u0018trl3e\u001a\u007ff6?r\u0017i8\u00019p\u0014{x&\u0013e\u001a\u007ff6?r\u0017";
        objectArray[50] = "lPm)R,pJouH8`I$dL0fL~)\u047f";
        objectArray[51] = "xX.lnYdB,0tMtAg!pErD=l}\\~\u0004/'}XbX,lqCs_%'2axN<.yov^,%s^n";
        objectArray[52] = "{l\nHD1gv\b\u0014^%wuC\u0005Z-qp\u0019H\u00fc";
        objectArray[53] = "MD\r\u0006f\u0016MD\u001aZj\u0019W\u000f\u001aDj\fP~H\u00102L";
        objectArray[54] = "ppd:{\u001cppsfw\u0013j;sxw\u0006mJ%'$D";
        objectArray[55] = "V_cQ\u0017JJEa\r\r^ZF*\u001c\tV\\CpQ\u0004OP\u0003q\u000b\fSJ\u0003G\u0010\u000bKXDj\u001a\u0017jMDh\f";
        objectArray[56] = "-\u0015L)+Q-\u0015[u'^7^[k'K0/\t0v\u000b";
        objectArray[57] = "HK\r*\u0018'HK\u001av\u0014(R\u0000\u001ah\u0014=UqK7Fv";
        objectArray[58] = "37\u0011-9^/-\u0013q#J?.X`'B9+\u0002-*[5k\u0017`(N/6\u0019q8\u0005?)\u001ff%_r\f;j3B2\b\u0003o?B\f)\u0017z.Y\u001b$\u001bf\u0006D8 ";
        objectArray[59] = "Qk\b!)wQk\u001f}%xK \u001fc%mLQJ<r";
        objectArray[60] = ":%r\u0013!_:%eO-P neQ-E'\u001f5\rx";
        objectArray[61] = "\u000f\u0011\u001f\u001e\u007f\u0006\u000f\u0011\bBs\t\u0015Z\b\\s\u001c\u0012+X\u0001'";
        objectArray[62] = "HO\rY:EHO\u001a\u00056JR\u0004\u001a\u001b6_UuODo";
        objectArray[63] = "\u0011hKNaV\u0011h\\\u0012mY\u000b#\\\fmL\fR\tS8";
        objectArray[64] = "\u0012V.x\u0007{\u0012V9$\u000bt\b\u001d9:\u000ba\u000flhcS$";
        objectArray[65] = "pi\u0014\u001e&\u001cpi\u0003B*\u0013j\"\u0003\\*\u0006mSQ\u0007zF";
        objectArray[66] = "\fP\u0006f\u0004u\fP\u0011:\bz\u0016\u001b\u0011$\bo\u0011jC~\\+";
        objectArray[67] = "f\u007f|G\u0011,f\u007fk\u001b\u001d#|4k\u0005\u001d6{E<ZK";
        objectArray[68] = "N1c\u0014\u0011cR+aH\u000bwB(*Y\u000f\u007fD-p\u0014\n{Q/*_\u0015sO7w\u0014\u0004wL&*\u00d6";
        objectArray[69] = "A2|qz0](~-`$M+5<d,K.oqa(^,5\u01ac";
        objectArray[70] = "xGp\u0019h4d]rEr t^9Tv(r[c\u0019s,gY9\u03f2";
        objectArray[71] = "XHmx7y\u001cA|k\u0007\u021dcP~ e8\u0006@ike";
        objectArray[72] = "'7=1\u0016Iq.&&tF,:=;#\u0017pncWM\u00121&0'\u0013\u0012r0a";
        objectArray[73] = "\u0011d\u0007\nv\u001d\u0005w\u0018XM\u0011\u0017x:\u001e'#\u0016h\u001d\u0002+\u0017\u0000\u0014\u001e\u001c3\u0006A/_]tD{-\u0006\t7D\u0001hX\u00024x";
        objectArray[74] = "?;\u0010yP\u0014|>\u0001cUrck\r\u007fK\u001eQ<@%\u0017r=jNdO\u0000caAb,";
        objectArray[75] = "2\u0012\u001aD=1v\u001b\u000bW\r\u01a0\tK\u0001Fsr0\b\u0005W3";
        objectArray[76] = "\u0006I)lA=\nA\"?;\"\u0007Y3aW\u0010U\u001bj?;z\u0010E-=\u00029\u0014Tm\u0006Vv\u0017H7~V.U\u001bS";
        objectArray[77] = "03v\ne5>6#NUv07\f\u0012)g41\u0017\u00112q]v6\u0015+6d52\u0004k\rd,&\u000fiw!r-\fU";
        objectArray[78] = "x/t{\r\n<&eh=\u01a7CwmeA\u0014z5rgTrx'*b^\u0000&,%d=";
        objectArray[79] = "]{K8\u001c[^iP8\u0006>\u031f\u0011\u00112\u000e\u0006\u0007 Co\u001c\\\u000b\u0011";
        objectArray[80] = ":%\u001fNt@j6B\u000bJ\u0011g:K\u0019#\u001d^4K\t'{;1\u0010\u000f)\te:\u001f\tJ";
        objectArray[81] = "Vg_u\u0003\u0019\u001f0\u00054s\u0007C|\u0006.\u001f5\u00141\\xJb\u0015lY2\u0010\u0010KgV4s";
        objectArray[82] = "4UWD\u000f\u000bo\u0014ZV\ro\u02a0mLOPS}\u0016\u0005\u0018\n\u0012\rQLT\u0015\t4\u0013SV\u0000o6\u0001\u000bS\n\u001dh\n\u0004Ui";
        objectArray[83] = "w DJ]\b3)UYm\u0019Lz\\\u0017QKt:\u0019D\u0010pr=\u001a\u0014VH2xIUm";
        objectArray[84] = "\u001b\u0010\u0017<:W_\u0019\u0006/\n\u0238 H\u000e\"vI\u0019\n\u0011 c/\u001e\u0005\u00079zW^\u0011O \n]D\u0011H'7@\u0010Ev";
        objectArray[85] = "\b\\Hh2]V\\I;8f_\u0005[2?1\u0000]\roS_\b\u0015\u000f5/\u001aA\u0003S+";
        objectArray[86] = "%\u0010MG )j\u0016\u001c@L\u001f\u0013!up\u0016G%\u0010MG )j\u0016\u001c@";
        objectArray[87] = "9.\t/aFc#H,g+n~^$u|? \u0002y\u0019\u00121%\\8tH<d_>";
        objectArray[88] = "E\u0007.wr\bYQ*\"H.yf\u0019\f\u000bgE\u0007.wr\bYQ*\"";
        objectArray[89] = "]3B|N(Sb@gp9SiG`(,IyIwpxHbZ I;Ls\u001a\u001bK)\ryGi\u0015\"\u0002\u007f$";
        objectArray[90] = "\u001d\u0010\u0018\u0010amCF\u0013P2V\u045c{H\f4-G\t\u0016\u0007;+$B\u0014\nqj^\u0007J\u0001rV";
        objectArray[91] = "@f:v-*\u0004o+e\u001d\u0171{b8e{1K\u007fah\u007f";
        objectArray[92] = "\u0003+\u0011\u000b_\u000fS8LNaJP7\\\\&Z9hM\u000e\u001aWK6F\u0001\u001c4\u0003+\u0011\u000b_\u000fS8LNa";
        objectArray[93] = "w(PFG+/'\u0015\u0005~z+0bU\u0002t!*+^CkvvDB\u0015o#L";
        objectArray[94] = "j2uC[Hkc3\u00128PuC9\u00128\rvv5\u0019\u0001Oit \u007f\u0003]1q*\r]V>wI";
        objectArray[95] = "S0^\u000fX\u001b\fb\b\u0001a\u02f712YA\u001a\u0012ClRN\u001cq";
        objectArray[96] = "Xzzp~)\u001aexe\u0018u\t~fktG[3;5\u0018h\u0003;:|c!Ta{\f#|[ye~}wT\u007f\u0006";
        objectArray[97] = "4H$\u000bdy5\u0019bZ\u0007o=\fTJ}i:\u0011|V{qPL`K{fi\u000e\u007fIn\u0000)\u001ah\rykk\r\"\\\u0007";
        objectArray[98] = "\u0015\fvx\u0012r\u0016Yl+\u0007IBS`,\u0011\u001e\u0015\u0002=v}p\u0011U\u007fr\u0013pN\b3&";
        objectArray[99] = " \u000f%\u0011q6d\u00064\u0002A\u01f5\u001bW<\u000f=(\"\u0015#\r(Nc\f}O15*['\u000eA7q\u001b~\r*ufQ/s";
        objectArray[100] = "\r \f\\\u0011&B7[Y!\u0384|*\u001cOY|\u0016e\u000b\u0018\\";
        objectArray[101] = "\u007fQ|2\u0011\u0014;Xm!!\u03f5D\f&2\u0019\u000fu^{ C\u0003D\bg0_W}Kc!\u001fl";
        objectArray[102] = "\u000bWX{[\u001fW[F@\f\u0015F;K$\u0006FC\u0006VpRx";
        objectArray[103] = "#\u0003vu~\u0012:\u0007.*\u0002\u0172Y\u0005k1~L`Gt3k*gHb*rR'\\*3\u0002S3I)3i\u0011$\u0003xM{@)\u0003m&9WcR\u0013";
        objectArray[104] = "#V\u0000R\u0007?g_\u0011A7\u0550\u0018\f\u0010AP7`L\u0004\tIG%H\u0001N\f~fL\u0010\u000e7";
        objectArray[105] = "?\u0019\b \u001bQ(\fU}e\u00064\u0016O\u0019\u000e\u001e0\u000b\ta^[=\u001e3";
        objectArray[106] = "\t]}a:{\u0000Y/~X\u03c0gRr}\"i\u001fP jh\u001b";
        objectArray[107] = "J\u0002>\u0012GzX\u00007I;;XV9RG,Ob5UG SV#)D>KGb\u0012\u0005\u007f\f\u0005X\u0010\\+O\u0005\"U\u0002 L9";
        objectArray[108] = "Wbq\u00043O\u0013k`\u0017\u0003\u00e4l=t\u0007a\u0007\u0014y}\u0016r";
        objectArray[109] = "%\u0013x\\a2{\u0013y\u000fk\trJk\u0006l^-\u0012=Z\u00000%Z?\u0001|ulLc\u001f";
        objectArray[110] = "3m0Bz=$xm\u001f\u0004l<iM\u0016tpU)gD\u007fo'wlKy\f";
        objectArray[111] = "\u001b\b\u0011\n<\u0001\u0015Y\u0013\u0011\u0002\u0016\u0019B\u001a\u0011\u0002U\u0013S\rQx\u0010MX\u000em";
        objectArray[112] = "l><t\u0013:(7oj\u0014_\u029cR?d\u0007/?ia2\fol";
        objectArray[113] = "4#\u0000w\u001ch=!S>\u001c\u001ahqE/\u0000vZ,\u0002u_\u001a4'[w\u0004+fzI-\b\u001au{\u0000s\u0017a<,Z2g";
        objectArray[114] = "+$noc3\u007f:az\\\u014f\u001bo+!,ub;5.9";
        objectArray[115] = "z\u0001\r0\u0018Mt\u0004Xt(\u001az\u0005l\"L\u0018|\u0005Z#h\u0012k\u0013^5s\u0011p\u00057rR\u0015iB\u000e1V\u0004)y";
        objectArray[116] = "2,\t1vk5'\u0017l\u0018N\r\u00055U_H\u0007\u0001vwujt/\bp~t)";
        objectArray[117] = "\u0000\u0000\u0002:5\nIWX{E\u0014\u0015\u001b[a)&BY\u0001?xqC\u000b\u0004}&\u0003\u001d\u0000\u000b{E";
        objectArray[118] = "y\u0010$rk\u0004a\u00144=T\u0018q\u0006?o\u0003O.Zc\u0003mHk[48n\u001dq\b!";
        objectArray[119] = "aE\u0012\u001f\be#Z\u0010\nn90A\u000e\u0004\u0002\u000bb\fP[ng1\u0002\u0015\u0000\u001c9:\r\u0013c";
        objectArray[120] = ">:/=\u00024b61\u0006V4r<*kd:k+#\u0006H7jh7;Uc>V";
        objectArray[121] = "\nZz\ry\u000eP\u0005c\u000f&m\\\u000b~\u007fz\u0016O\u001ceB]\tT\rakp\u00163_9Q/\u000e\u0002\rdCu\u00023";
        objectArray[122] = "a9k\u0004t\u0013t3l\u0004\u0015\u0153\u0011!g_i\u0004 az\u0018|zj8>\u0018kK*%y\r\u0015";
        objectArray[123] = "'\u00074\u0014RVc\u000e%\u0007b\u04bd\u001c\u0002i\u001a\u000bWy]kM\u001a";
        objectArray[124] = "\u000e+5O),J\"$\\\u0019\u02d45s,Qe2\f13SpTG+1\u0013`iZ\u007fe-";
        objectArray[125] = "bOB(.E&FS;\u001e\u012eYSDs\"M\"\u001a\u0013)c=dQC4%\u0004'URt\u001e";
        objectArray[126] = "\u007f\u001c]&J1#MI#\t@)KJ\u0005Y&;}W2Y@\u007f\u001cJ1]0!\u001c\t'\f@{\\V>\u000fy8XG~4";
        objectArray[127] = "AUZ3jr\u001d\u0004N6)\u0003\u0017\u0002M\u001ese\u0004\u0006P3yy=\u0002W(\u0014:B\u0013@<ddBPVm\u0014";
        objectArray[128] = "MJD/nJ@\u001d]n\u0002R\u0019\u001e\\=EBpG[0|\u0017I\u0004_!<,MJD/nJ@\u001d]n\u0002";
        objectArray[129] = "R\u0006\u00144\r{\u0016\u000f\u0005'=\\i_\u000f6C8P\u001c\u000b'\u0003";
        objectArray[130] = "%\u0015=\f6Ca\u001c,\u001f\u0006\u03a0\u001eJ0Q}Xl\u0014;^{";
        objectArray[131] = "J*jL\u0013f\u0014*)ZB\u0016\u001dq{Y\u0016AL/(\u0006z+\tph\u0006Ch\ra(";
        objectArray[132] = "K\\\u00007Lv\u0017P\u001e\f\u000f|\u00060\u0013h\u0011/\u0003\r\u000e<E\u0011CW\u000bvHk\u0006\t\u0000ut";
        objectArray[133] = "^2V:~]J!IhEWY>n:!EYB[-,U\u000e:\u000bh!@4";
        objectArray[134] = " *{\u001d\u00026v3`\n`2'6\u007f\u001c\f\u0000vw$A^W/{`F\u0007>;0nK`%./!\u0002]8z{\u001f";
        objectArray[135] = "oO\u000b\u001eq:;Q\u0004\u000bN\u0107_\tO\u000e0xfJK\u001fpC";
        objectArray[136] = "ehE1R+}lU~m7m~^,:`3-\u0003@TdmuF&\u0017a|oC";
        objectArray[137] = "P\u001dR8?;H\u0019Bw\u0000'X\u000bI%Wp\u0007V\u0012I9v\u0000^V;0tS\u0017V";
        objectArray[138] = "1$&l?86/81Q\b\b\u0013\u0005\t\u0017\u000bO74+i(10?54";
        objectArray[139] = "'\u0017\u001b{`h'OY(\u0004u'Z\u0006qhGu\u0018Y)\u0004,2Z\u001ap=n-X\u000f\u0016";
        objectArray[140] = "Ce]\u0002c\u0010\t9S\u0003\u000f\b\u001e',Xu\u0013\r`\u0015\u001bq\u0002M[\u0015\u0002e\tO!P\\n\ns";
        objectArray[141] = "d\u0006q(*Aj\u0003$l\u001a\u001dn\u00193\u0016|\u0007d\u001870`\b\t\u001dt. Go\u001356#y2\u0012t,y\u000bl\u0019{*\u001aBeA04h\u001cnN6W!\u00156\u0005(%\u007f\u001e9\u0003KlvFr\u001d92}It~r0p\u00035\u00047n{\u0000\t";
        objectArray[142] = "\u0012ct\u0014^\u000b]t#\u0011n\u01fdccv\u0016\u001e\n\u0019~t\u0010\u0010a";
        objectArray[143] = "t]7\u0006\u0001U0T&\u00151\u0224OVg\u0002V\u0013\"X6\u0000M";
        objectArray[144] = "H\u0006\u0004=DY\f\\X8_4\u0014[@7XX&\u000b\u0006h\u000f\u000bq\u000f\f,\u0006N\u000f[\f&VVq\u000f[=E\b\u000bJ\u00056F4";
        objectArray[145] = "_\u0019\u001eba}\u001d\u0006\u001cw\u0007!\u000e\u001d\u0002yk\u0013\\PX\"\u0007<\u0004X^n|uS\u0002\u001f\u001e~.\u0013[\u001cu<9Y\nb";
        objectArray[146] = "b}\u0014\u0001Cyhi_P(sguIU\u007f#?'\u00169Lx? F]Fltq";
        objectArray[147] = "fgCVD*\"nREt\u0230]b\u001eX\u001d+8=\u001c\u000f\f";
        objectArray[148] = "O#E<lKO|\u0018p8%\u0013s^.1I!'\u001euj%Mr\u001d55W\u0013y\u00123V";
        objectArray[149] = "\u001bn\u00015T\u0004Xk\u0010/QbG>\u001c3O\u000euiQi\u0017b\u001b4\n)\u0014\u0018^j\u0001*(";
        objectArray[150] = "\t#\u007f\u0012Y\tK<}\u0007?UX'c\tSg\nj8P?\rO;}U\u0006NK*=n";
        objectArray[151] = "_tAC\u0014L\u0015(OBx@\u000260\u0019\u0002O\u0011q\tZ\u0006^QJ";
        objectArray[152] = "\u0003\t:\u000eN\u007fG\u0000+\u001d~\u01508\fg\u0000\u0017~]SeW\u0006";
        objectArray[153] = "6\u000b.7!+iYx9\u0018\u02e9TP|-ix>\u000f.{g";
        objectArray[154] = "\\?u\u001c;8\u00186d\u000f\u000b\u01d5g\"~\u000e1>\f`iD`";
        objectArray[155] = ",Lt \u0016mlX<9fp\u007fAe \nB,\u0005>vf.~\u0002~$\u0014pu\rxG";
        objectArray[156] = "cEv!^}zA.~\"\u015d\u0019F*h\u001b&e\u0003c~G8\u0019Cke^# \u0001tgKE$\u0005sg\u0019|g\u0001b'\"";
        objectArray[157] = "\u000bUH<aw\u0000\fW>\u0019w\r]V)N#W\u000f\b~\u0019|]O\u000f\"ph\u0016A\u0002";
        objectArray[158] = "\u0010voF\u0013nHy*\u0005*?LnHWP?LnYXV1]c\u0014WF*[`lU\u0014=\u0011\u0012";
        objectArray[159] = ".6WUAkj?FFq\u02ae\u00153\n[\u0018jpl\b\f\t";
        objectArray[160] = "<8\u0013\b\u0003Rfg\n\n\\1ji\u0017z\u0000Jy~\fG5Kbk\u0011[\u0016J\u0005}\u0001FWOn?\u0016\f\u00061";
        objectArray[161] = "Dr\f\b\u0015G\\v\u001cG*[Ld\u0017\u0015}\f\u00123Oy@UIo\u0011\u0018\u0016LRx";
        objectArray[162] = "\u00154 -*xK4!~ CBm3w'\u0014\u001d4o\"Kz\u0015}gp7?\\k;n";
        objectArray[163] = "SITVf\u0016\u0017@EEV\u03cah\u0010OT(UQSKEhnUWUJmW\u0016SD\nVW\u000fGO\b,\u0012QLL4";
        objectArray[164] = "t\u0000\t\u001e\u001dfyW\u0010_qa/L2\b\u0015}$0Q\u001b\u0011~r\t\u0012\u001f\u0000>I";
        objectArray[165] = "/\u001d\u001f#(88A\u0002*Yf5J\u00012%`3'\u001d$b>7\u0016\n1?cI";
        objectArray[166] = "vbV\u0007\u0014\f {M\u0010v\bq~R\u0006\u001a: ?\nXKm'n\r\u001a\u0015\u001fye\u0002\u001cv";
        objectArray[167] = "\u0011\fuc\u001a:U\u0005dp*\u02d8*Tl}V$\u0013\u0016s\u007fCB\u0014\u0019efZ:T\r-\u007f*0N\r*x\u0017-\u001aY\u0014";
        objectArray[168] = "*\f<>-\u000e!U#<U\u000e,\u0004\"+\u0002ZvV|~U\u0005|\u0016{ <\u00117\u0018v";
        objectArray[169] = "\u000e}6}66\u0016y&2\t*\u0006k-`^}X;t\f0-\u0019o*~i;\u0004~6";
        objectArray[170] = ".\u0017\u0003%3=z\t\f0\f\u051f\u001eWQjw'l\tZeqD";
        objectArray[171] = "2]\u0017\u000bn\nfC\u0018\u001eQ\u03b9\u0002\u001bS\u001b/H;XW\nos";
        objectArray[172] = "i\u0003C\u0004L\u0012 Y\u001f\u0019>\tvXY*\u0004^-\f!\u000fZ\u0007/D\u001c\u0012\u000eS\u0011";
        objectArray[173] = "\u001b!]]\t^\u0006#[Sb^\r'FV\u001eI\u001a\u0006F@\u0006H`#YD\u000f\u001e\u0018s\u001cI\u001a$\u001b*\u001cQ\u001c\u0015[7[DbX\u0002$\u001aQ^\u001f_wE-[C\n2\u001bW\u001e\u001d\u00011'";
        objectArray[174] = "C\u0013vW \u000fJ\u0017$HB\u038c-\u001bsR$\rM\u0012w\u0000;";
        objectArray[175] = "p\u001e\u0000\r\u001d:4\u0017\u0011\u001e-\u0256K\u001a\u0002\u001eK!{\u0007[\u0013O";
        objectArray[176] = "Bi\u0015HJ\u0011\u0019(\u0018ZHu\u01a7Q\u000eC\u0015I\u000b*G\u0014O\b{m\u000eXP\u0013B/\u0011ZEu@=I_O\u0007\u001e6FY,";
        objectArray[177] = "p\u0014z\u0003y\u0002&\ra\u0014\u001b\r{\u0019z\tL\\&E.ew\u000f`\u001ed\u001f{\u0007kM";
        objectArray[178] = "CX\\Q\u007f\u0013B\t\u001a\u0000\u001c\u0005J\u001c)\u0011`\u0010F\n\u001d\u0011q/@\f\u0001\u0003}\u0007]\u001b`Qd\u0016[\u0006Y\u0013{\u0014N`\u0005\\cW@\t\u0011\u0017mZ'\u0004\u0005T$\u0001C\u000e\u0011\u001fujAZ\u0004\u0015mUV\u0006\u0019\u001c\u001c";
        objectArray[179] = "\u0010\n3~\t|T\u0003\"m9\u03d9+\u000fnpP}NPl'A";
        objectArray[180] = "p\u001ci\u0010W\u000f&\u0005r\u00075\u0000{\u0011i\u001abU+@1v\f^\"\u0016v\u001bH\u0004~\u0013m";
        objectArray[181] = "M$C\t\u0007T\u001b=X\u001eePJ8G\b\tb\u0019|\u001bPe\t_8[\t\\K@:No";
        objectArray[182] = "S.*@\u0000k\u00111(Uf7\u0002*6[\n\u0005Pgo\rfo\u00156(\u0007_,\u0011'h<";
        objectArray[183] = "EiXB\u001dD\u0006lIX\u0018\"\u00199ED\u0006N+n\b\u001c_\"A.YZZ\u001b\u0002*H\u001aa\u001f\u00064G\u001fX\\\u0002%\u0007$\\X\u001c*\u0002\u001d\u001f\\\rj9\u001dP\u0018\u0013,TG]Y\u0010*9\u001d\bKCi^@\bPGm9\u001d\u0006H\u0006hCXXC\u0005T";
        objectArray[184] = ",\u000f\u001dM\u0017B/\\\u0010\u000fz\u0012]J\u0019\u000b\u0006@l\n\u0004L\u0013>&S@L\u0004\u000ffN\u0007Yz";
        objectArray[185] = "\u0005s`-\u001eYAzq>.\u01ed>v=#GX[)?tV";
        objectArray[186] = "%kW,6\u000e5l\u001bo]\u0014,\u0014O/\"\u0000xfW+2O";
        Object[] objectArray2 = objectArray;
        objectArray[187] = "RIS+\u0010b\u0016@B8 \u0413iL\u000e%Ic\f\u0013\frX";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoTool.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoTool.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AutoTool.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoTool.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoTool.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoTool.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoTool.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoTool.o(clazz3, string2, clazz2)) != null) {
                    AutoTool.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoTool.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoTool.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoTool.D(1306988166813181L, 0L);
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
        Method method = AutoTool.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoTool.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoTool.C(l, l2);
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
                clazz3 = AutoTool.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoTool.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoTool.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoTool.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoTool.D(1306988166813181L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoTool.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoTool.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoTool.D(1306988166813181L, 0L);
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
            if (c == 'n' || c == 'p' || c == '\u00c6' || c == '\u00e0') {
                field = AutoTool.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoTool.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'N' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoTool.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoTool" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTool.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTool.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoTool.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


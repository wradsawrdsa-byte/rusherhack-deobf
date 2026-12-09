/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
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
import java.util.function.BiConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10366;
import net.minecraft.class_11286;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import org.joml.Matrix4f;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$218;
import org.rusherhack.client.impl.Rusherhack$241;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.Entities;
import org.rusherhack.client.impl.field337;
import org.rusherhack.client.impl.field503;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Tracers
extends ToggleableModule {
    private final BooleanSetting R;
    private final EnumSetting<Rusherhack$218> string161;
    private final EnumSetting<Rusherhack$241> invoke24;
    private final NullSetting field380;
    private final EnumSetting<Colors$ColorMode> string2;
    private final BooleanSetting string86;
    private final BooleanSetting invoke74;
    public final NumberSetting<Float> invoke105;
    private final BooleanSetting field75;
    public static Tracers field307;
    public final NumberSetting<Integer> string53;
    private final BooleanSetting field263;
    private final BooleanSetting field540;
    private final BooleanSetting invoke;
    private final BooleanSetting field254;
    private final BooleanSetting field572;
    private final BooleanSetting string117;
    private final BooleanSetting string141;
    private final BooleanSetting string116;
    private static class_11286 field343;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    private boolean string57(class_1297 object) {
        boolean bl;
        block74: {
            block75: {
                String string;
                block72: {
                    block73: {
                        block70: {
                            block71: {
                                block68: {
                                    block69: {
                                        block66: {
                                            block67: {
                                                block64: {
                                                    block65: {
                                                        block56: {
                                                            block57: {
                                                                boolean bl2;
                                                                block62: {
                                                                    block63: {
                                                                        block60: {
                                                                            block61: {
                                                                                block58: {
                                                                                    block59: {
                                                                                        block54: {
                                                                                            block55: {
                                                                                                long l = a ^ 0x12DDC19FC2F3L;
                                                                                                string = Search.field608();
                                                                                                Tracers module_6E2431 = object2;
                                                                                                Object object2 = object;
                                                                                                object = module_6E2431;
                                                                                                try {
                                                                                                    try {
                                                                                                        bl = ((class_1297)object2).equals(Globals.mc.method_1560());
                                                                                                        if (string == null) break block54;
                                                                                                        if (bl) {
                                                                                                        }
                                                                                                        break block55;
                                                                                                    }
                                                                                                    catch (class_151 class_1512) {
                                                                                                        throw Tracers.a(class_1512);
                                                                                                    }
                                                                                                    return (3 ^ 3) != 0;
                                                                                                }
                                                                                                catch (class_151 class_1513) {
                                                                                                    throw Tracers.a(class_1513);
                                                                                                }
                                                                                            }
                                                                                            bl = object2 instanceof class_1657;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        if (string == null) break block56;
                                                                                                        if (!bl) break block57;
                                                                                                    }
                                                                                                    catch (class_151 class_1514) {
                                                                                                        throw Tracers.a(class_1514);
                                                                                                    }
                                                                                                    bl2 = object2 instanceof class_746;
                                                                                                    if (string == null) break block58;
                                                                                                }
                                                                                                catch (class_151 class_1515) {
                                                                                                    throw Tracers.a(class_1515);
                                                                                                }
                                                                                                if (bl2) {
                                                                                                }
                                                                                                break block59;
                                                                                            }
                                                                                            catch (class_151 class_1516) {
                                                                                                throw Tracers.a(class_1516);
                                                                                            }
                                                                                            return (Boolean)((Tracers)object).field572.getValue();
                                                                                        }
                                                                                        catch (class_151 class_1517) {
                                                                                            throw Tracers.a(class_1517);
                                                                                        }
                                                                                    }
                                                                                    bl2 = ((RusherhackImpl49)((Object)field479.field381)).invoke111().isFriend(((class_1297)object2).method_5477().getString());
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (string == null) break block60;
                                                                                        if (bl2) {
                                                                                        }
                                                                                        break block61;
                                                                                    }
                                                                                    catch (class_151 class_1518) {
                                                                                        throw Tracers.a(class_1518);
                                                                                    }
                                                                                    return (Boolean)((Tracers)object).invoke.getValue();
                                                                                }
                                                                                catch (class_151 class_1519) {
                                                                                    throw Tracers.a(class_1519);
                                                                                }
                                                                            }
                                                                            bl2 = ((RusherhackImpl49)((Object)field479.field381)).invoke111().isEnemy(((class_1297)object2).method_5477().getString());
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (string == null) break block62;
                                                                                if (bl2) {
                                                                                }
                                                                                break block63;
                                                                            }
                                                                            catch (class_151 class_15110) {
                                                                                throw Tracers.a(class_15110);
                                                                            }
                                                                            return (Boolean)((Tracers)object).field263.getValue();
                                                                        }
                                                                        catch (class_151 class_15111) {
                                                                            throw Tracers.a(class_15111);
                                                                        }
                                                                    }
                                                                    bl2 = (Boolean)((Tracers)object).field540.getValue();
                                                                }
                                                                return bl2;
                                                            }
                                                            bl = Entities.string129.isHostileMob((class_1297)object2);
                                                        }
                                                        try {
                                                            try {
                                                                if (string == null) break block64;
                                                                if (bl) {
                                                                }
                                                                break block65;
                                                            }
                                                            catch (class_151 class_15112) {
                                                                throw Tracers.a(class_15112);
                                                            }
                                                            return (Boolean)((Tracers)object).string117.getValue();
                                                        }
                                                        catch (class_151 class_15113) {
                                                            throw Tracers.a(class_15113);
                                                        }
                                                    }
                                                    bl = Entities.string129.isNeutralMob((class_1297)object2);
                                                }
                                                try {
                                                    try {
                                                        if (string == null) break block66;
                                                        if (bl) {
                                                        }
                                                        break block67;
                                                    }
                                                    catch (class_151 class_15114) {
                                                        throw Tracers.a(class_15114);
                                                    }
                                                    return (Boolean)((Tracers)object).string141.getValue();
                                                }
                                                catch (class_151 class_15115) {
                                                    throw Tracers.a(class_15115);
                                                }
                                            }
                                            bl = Entities.string129.isPassiveMob((class_1297)object2);
                                        }
                                        try {
                                            try {
                                                if (string == null) break block68;
                                                if (bl) {
                                                }
                                                break block69;
                                            }
                                            catch (class_151 class_15116) {
                                                throw Tracers.a(class_15116);
                                            }
                                            return (Boolean)((Tracers)object).field254.getValue();
                                        }
                                        catch (class_151 class_15117) {
                                            throw Tracers.a(class_15117);
                                        }
                                    }
                                    bl = Entities.string129.isVehicleEntity((class_1297)object2);
                                }
                                try {
                                    try {
                                        if (string == null) break block70;
                                        if (bl) {
                                        }
                                        break block71;
                                    }
                                    catch (class_151 class_15118) {
                                        throw Tracers.a(class_15118);
                                    }
                                    return (Boolean)((Tracers)object).invoke74.getValue();
                                }
                                catch (class_151 class_15119) {
                                    throw Tracers.a(class_15119);
                                }
                            }
                            bl = object2 instanceof class_1511;
                        }
                        try {
                            try {
                                if (string == null) break block72;
                                if (bl) {
                                }
                                break block73;
                            }
                            catch (class_151 class_15120) {
                                throw Tracers.a(class_15120);
                            }
                            return (Boolean)((Tracers)object).string116.getValue();
                        }
                        catch (class_151 class_15121) {
                            throw Tracers.a(class_15121);
                        }
                    }
                    bl = object2 instanceof class_1542;
                }
                try {
                    try {
                        if (string == null) break block74;
                        if (bl) {
                        }
                        break block75;
                    }
                    catch (class_151 class_15122) {
                        throw Tracers.a(class_15122);
                    }
                    return (Boolean)((Tracers)object).field75.getValue();
                }
                catch (class_151 class_15123) {
                    throw Tracers.a(class_15123);
                }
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
    private static class_11286 field162() {
        class_11286 class_112862;
        block4: {
            block5: {
                long l = a ^ 0x3A86ADA47122L;
                String string = Search.field608();
                try {
                    try {
                        class_112862 = field343;
                        if (string == null) break block4;
                        if (class_112862 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Tracers.a(class_1512);
                    }
                    long unused0 = 0x1811F7C53D77CF3FL ^ l;
                    field343 = new class_11286("rusherhack_tracers_unbobbed");
                }
                catch (class_151 class_1513) {
                    throw Tracers.a(class_1513);
                }
            }
            class_112862 = field343;
        }
        return class_112862;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public Tracers() {
        super("Tracers", "Draws lines to entities", ModuleCategory.RENDER);
        long l = a ^ 0x3DEED4CF029CL;
        long unused0 = 0x742D75A017B0088L ^ l;
        long unused1 = 0x7CC11218CCD9A169L ^ l;
        Tracers module_6E2431 = this;
        long unused2 = 0x54CB61704EFB9EBEL ^ l;
        this.string161 = new EnumSetting<Rusherhack$218>("w}^w", Rusherhack$218.THREE_DIMENSIONAL);
        Tracers module_6E24312 = this;
        long unused3 = 0x24C1D63BD3DBAD1BL ^ l;
        module_6E2431.string2 = new EnumSetting<Colors$ColorMode>("ColorMode", Colors$ColorMode.DISTANCE);
        Tracers module_6E24313 = this;
        long unused4 = 0x2A0578AD40049776L ^ l;
        this.string53 = new NumberSetting<Integer>("n`[|Ib[`_|Yk", (int)255, 3 ^ 3, (int)255);
        Tracers module_6E24314 = this;
        long unused5 = 0x7940DB4763B1E277L ^ l;
        this.string86 = new BooleanSetting("HideF1", 5 >> 2);
        Tracers module_6E24315 = this;
        long unused6 = 0x4855205CA913F1C3L ^ l;
        this.field380 = new NullSetting("F[`]wNa");
        Tracers module_6E24316 = this;
        long unused7 = 0x2208B26CE8C3237BL ^ l;
        this.field540 = new BooleanSetting("Players", (2 ^ 3) != 0);
        Tracers module_6E24317 = this;
        long unused8 = 0x184A15F88EADE317L ^ l;
        this.field572 = new BooleanSetting("iwVt", 5 >> 3);
        Tracers module_6E24318 = this;
        long unused9 = 0x13F78920E4440DEBL ^ l;
        this.invoke = new BooleanSetting("Friends", 5 >> 2);
        Tracers module_6E24319 = this;
        long unused10 = 0x99DE46AF825CAAL ^ l;
        this.field263 = new BooleanSetting("Enemies", (2 ^ 3) != 0);
        Tracers module_6E243110 = this;
        long unused11 = 0x3945DCB66E889A6DL ^ l;
        this.string117 = new BooleanSetting("Hostiles", (4 ^ 5) != 0);
        Tracers module_6E243111 = this;
        long unused12 = 0x5A340E23386EC10AL ^ l;
        this.field254 = new BooleanSetting("jsIaSd_a", (4 ^ 5) != 0);
        Tracers module_6E243112 = this;
        long unused13 = 0x4A00FAC0AF2DAD17L ^ l;
        this.string141 = new BooleanSetting("Neutrals", 3 >> 1);
        Tracers module_6E243113 = this;
        long unused14 = 0x2B4AF72C93B2A488L ^ l;
        this.invoke74 = new BooleanSetting("lwR{Y~_a", 5 >> 3);
        Tracers module_6E243114 = this;
        long unused15 = 0x6A81E5FC5CEB77ACL ^ l;
        this.string116 = new BooleanSetting("Crystals", 3 >> 2);
        Tracers module_6E243115 = this;
        long unused16 = 0x10717223A8719F00L ^ l;
        this.field75 = new BooleanSetting("[NwWa", (3 ^ 3) != 0);
        Tracers module_6E243116 = this;
        long unused17 = 0x3EFF8AABC7AF4322L ^ l;
        this.R = new BooleanSetting("Spine", (3 ^ 3) != 0).setVisibility(() -> {
            long l = a ^ 0x22E7AF696BEDL;
            return ((Rusherhack$218)((Object)((Object)this.string161.getValue()))).equals((Object)Rusherhack$218.THREE_DIMENSIONAL);
        });
        Tracers module_6E243117 = this;
        long unused18 = 0x4D606A42216EC2B3L ^ l;
        this.invoke105 = new NumberSetting<Float>("Thickness", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f)).incremental(0.1f).setVisibility(() -> {
            long l = a ^ 0x4F4125AC4CE8L;
            return ((Rusherhack$218)((Object)((Object)this.string161.getValue()))).equals((Object)Rusherhack$218.THREE_DIMENSIONAL);
        });
        Tracers module_6E243118 = this;
        long unused19 = 0x1C18CCDA7614A808L ^ l;
        this.invoke24 = new EnumSetting<Rusherhack$241>("Target", Rusherhack$241.FEET).setVisibility(() -> {
            long l = a ^ 0x75243A074873L;
            return ((Rusherhack$218)((Object)((Object)this.string161.getValue()))).equals((Object)Rusherhack$218.THREE_DIMENSIONAL);
        });
        field307 = this;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 & 4] = this.field572;
        Tracers.field307.field540.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[9];
        settingArray2[5 >> 3] = this.field540;
        settingArray2[3 & 5] = this.invoke;
        settingArray2[2] = this.field263;
        settingArray2[3] = this.string117;
        settingArray2[4] = this.field254;
        settingArray2[5] = this.string141;
        settingArray2[6] = this.invoke74;
        settingArray2[7] = this.string116;
        settingArray2[8] = this.field75;
        this.field380.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[7];
        settingArray3[2 & 5] = this.string2;
        settingArray3[4 ^ 5] = this.string53;
        settingArray3[2] = this.string86;
        settingArray3[3] = this.field380;
        settingArray3[4] = this.R;
        settingArray3[5] = this.invoke105;
        settingArray3[6] = this.invoke24;
        this.registerSettings(settingArray3);
    }

    public static class_243 string157() {
        long l = a ^ 0x5B56F7ED007FL;
        class_4184 class_41842 = Globals.mc.field_1773.method_19418();
        return new class_243(0.0, 0.0, 1.0).method_1037(-((float)Math.toRadians(class_41842.method_19329()))).method_1024(-((float)Math.toRadians(class_41842.method_19330()))).method_1019(class_41842.method_71156());
    }

    /*
     * Exception decompiling
     */
    private float field55(class_1297 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Subscribe
    private void field361(EventRender3D object) {
        Object object2;
        block9: {
            boolean bl;
            block8: {
                long l = a ^ 0x48ADD1FFA294L;
                String string = Search.field608();
                Tracers module_6E2431 = object2;
                object2 = object;
                object = module_6E2431;
                bl = Globals.mc.field_1690.field_1842;
                if (string == null) break block8;
                try {
                    block10: {
                        if (!bl) break block9;
                        break block10;
                        try {} catch (class_151 class_1512) {
                            throw Tracers.a(class_1512);
                        }
                    }
                    bl = (Boolean)((Tracers)object).string86.getValue();
                }
                catch (class_151 class_1513) {
                    throw Tracers.a(class_1513);
                }
            }
            if (bl) {
                return;
            }
        }
        Object object3 = object2;
        object2 = ((EventRender3D)object3).getRenderer();
        class_4587 class_45872 = ((EventRender3D)object3).getMatrixStack();
        float f = ((EventRender)object3).getPartialTicks();
        class_243 class_2432 = Tracers.string157();
        RenderSystem.backupProjectionMatrix();
        Tracers.field606();
        try {
            object2.begin(class_45872);
            Object object4 = object;
            ((Tracers)object4).field625((arg_0, arg_1) -> ((Tracers)object4).lambda$onRender3D$3(f, (IRenderer3D)object2, class_2432, arg_0, arg_1));
            object2.end();
            return;
        }
        finally {
            RenderSystem.restoreProjectionMatrix();
        }
    }

    public static void field606() {
        long l = a ^ 0x16C023E02BB7L;
        class_4184 class_41842 = Globals.mc.field_1773.method_19418();
        float f = class_41842.method_55437();
        f = ((IMixinGameRenderer)((Object)Globals.mc.field_1773)).invokeGetFov(class_41842, f, (boolean)((class_4184)(3 & 5)));
        Matrix4f matrix4f = Globals.mc.field_1773.method_22973(f);
        RenderSystem.setProjectionMatrix(field503.field162().method_71123(matrix4f), (class_10366)((Object)((GpuBufferSlice)((Object)class_10366.field_54953))));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender3D$3(float f, IRenderer3D iRenderer3D, class_243 class_2432, class_1297 class_12972, Integer n) {
        block5: {
            int n2;
            float f2;
            class_243 class_2433;
            Object object;
            IRenderer3D iRenderer3D2;
            block4: {
                long l = a ^ 0x6357417DEEE4L;
                float f3 = f;
                Tracers module_6E2431 = this;
                CallSite callSite = Tracers.e("v", (Object)class_12972, (float)f3, (long)-1025052789837922962L, (long)l);
                String string = field337.field608();
                try {
                    try {
                        iRenderer3D2 = iRenderer3D;
                        object = class_2432;
                        class_2433 = ((class_243)((Object)callSite)).method_1031(0.0, (double)Tracers.e("\u00d4", (Object)module_6E2431, (Object)class_12972, (long)-1011043868293667182L, (long)l), 0.0);
                        f2 = ((Float)((field503)((Object)module_6E2431)).invoke105.getValue()).floatValue();
                        n2 = n;
                        if (string == null) break block4;
                        iRenderer3D2.drawLine((class_243)object, class_2433, f2, (int)((class_243)n2));
                        if (!((Boolean)((field503)((Object)module_6E2431)).R.getValue()).booleanValue()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw field503.a(class_1512);
                    }
                    iRenderer3D2 = iRenderer3D;
                    CallSite callSite2 = callSite;
                    object = callSite2;
                    class_2433 = ((class_243)((Object)callSite2)).method_1031(0.0, (double)Tracers.e("\u00d4", (Object)class_12972, (long)-1025487641587064602L, (long)l), 0.0);
                    f2 = ((Float)((field503)((Object)module_6E2431)).invoke105.getValue()).floatValue();
                    n2 = n;
                }
                catch (class_151 class_1513) {
                    throw field503.a(class_1513);
                }
            }
            iRenderer3D2.drawLine((class_243)object, class_2433, f2, (int)((class_243)n2));
        }
    }

    private void field625(BiConsumer<class_1297, Integer> biConsumer) {
        Iterator<class_1297> iterator;
        class_1297 class_12972;
        long l = a ^ 0x5CC912DF1E9BL;
        String string = Search.field608();
        Tracers module_6E2431 = class_12972;
        Iterator<class_1297> iterator2 = iterator = WorldUtils.getEntities().iterator();
        while (true) {
            int n;
            block5: {
                block6: {
                    if (!iterator2.hasNext()) break;
                    class_12972 = iterator.next();
                    try {
                        try {
                            n = module_6E2431.string57(class_12972);
                            if (string == null) break block5;
                            if (n != 0) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Tracers.a(class_1512);
                        }
                        iterator2 = iterator;
                    }
                    catch (class_151 class_1513) {
                        throw Tracers.a(class_1513);
                    }
                }
                n = ColorUtils.transparency(RusherHackAPI.colors().getEntityColor(class_12972, (Colors$ColorMode)((Object)((class_1297)((Object)((Colors$ColorMode)((Object)module_6E2431.string2.getValue())))))).getRGB(), (int)((Integer)module_6E2431.string53.getValue()));
            }
            int n2 = n;
            iterator2 = iterator;
            biConsumer.accept(class_12972, n2);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6638;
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
                throw new RuntimeException("org/rusherhack/client/impl/Tracers", exception);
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
            Tracers.c[n2] = Tracers.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Tracers.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Tracers" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DD2;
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
                throw new RuntimeException("org/rusherhack/client/impl/Tracers", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Tracers.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Tracers.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Tracers" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 5;
            case 1 -> 58;
            case 2 -> 50;
            case 3 -> 16;
            case 4 -> 10;
            case 5 -> 1;
            case 6 -> 4;
            case 7 -> 31;
            case 8 -> 48;
            case 9 -> 25;
            case 10 -> 54;
            case 11 -> 21;
            case 12 -> 17;
            case 13 -> 3;
            case 14 -> 63;
            case 15 -> 12;
            case 16 -> 51;
            case 17 -> 52;
            case 18 -> 39;
            case 19 -> 41;
            case 20 -> 38;
            case 21 -> 2;
            case 22 -> 19;
            case 23 -> 37;
            case 24 -> 60;
            case 25 -> 27;
            case 26 -> 47;
            case 27 -> 49;
            case 28 -> 36;
            case 29 -> 30;
            case 30 -> 34;
            case 31 -> 43;
            case 32 -> 35;
            case 33 -> 11;
            case 34 -> 8;
            case 35 -> 56;
            case 36 -> 46;
            case 37 -> 44;
            case 38 -> 32;
            case 39 -> 55;
            case 40 -> 57;
            case 41 -> 6;
            case 42 -> 26;
            case 43 -> 23;
            case 44 -> 28;
            case 45 -> 13;
            case 46 -> 33;
            case 47 -> 18;
            case 48 -> 45;
            case 49 -> 42;
            case 50 -> 40;
            case 51 -> 61;
            case 52 -> 62;
            case 53 -> 0;
            case 54 -> 59;
            case 55 -> 20;
            case 56 -> 7;
            case 57 -> 9;
            case 58 -> 29;
            case 59 -> 53;
            case 60 -> 22;
            case 61 -> 14;
            case 62 -> 15;
            default -> 24;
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
        Tracers.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "C\u0015?2\u0018b_\u000f=n\u0002vO\fv\u007f\u0006~I\t,2\u0003z\\\u000bv\u026d";
        objectArray[1] = "[m9\u001b^CPb(T?M[i,\u000e";
        objectArray[2] = Boolean.TYPE;
        Tracers.k[2] = "java/lang/Boolean";
        objectArray[3] = "z\u0005\u001c\u0017#4f\u001f\u001eK9 v\u001cUZ>3pY\b\\%5|\u0019\u001c\u0017\u0002$a\u0003\u0012W6";
        objectArray[4] = "\u0019#\u0003?%\u0006\u00059\u0001c?\u0012\u0015:Jr;\u001a\u0013?\u0010?>\u001e\u0006=J\u0486";
        objectArray[5] = "\u001e}l\u0007\u001cI\u0002gn[\u0006]\u0012d%J\u0001N\u0014!xL\u001aH\u0018al\u0007+R\u0004bXL\u001aH\u0018al";
        objectArray[6] = "zpY*\u0018ZSIE0\u001a\u0006I]U3Q\u0017NNSv\f\u0011UH_6\u0018ZrYB,\u0016\u001aF\u0007";
        objectArray[7] = Void.TYPE;
        Tracers.k[7] = "java/lang/Void";
        objectArray[8] = "Al-\u000fdq]v/S~eMudByvK09DbpGp-\u000fTkAr/@xWKj>Hxc";
        objectArray[9] = "\\|8<}iWs)s\u001akBx)8!";
        objectArray[10] = Integer.TYPE;
        Tracers.k[10] = "java/lang/Integer";
        objectArray[11] = ",\u001ckdWb0\u0006i8Mv \u0005\")I~&\u0000xdLz3\u0002\"\u041f";
        objectArray[12] = "^6-\")-B,/~39R/do71T*>\":(Xj9u(,T)dO44^69(\u00187]+8A4<T";
        objectArray[13] = "1\u001dr<#[/\u0015hsk[5\u001fp4b@u>k2aK:\u0012W(}^7\u0015a/";
        objectArray[14] = "9!~\t\bn%;|U\u0012z587D\u0016r3=m\t\u001bk?}\u007fB\u001bo#!|\t\u0017t2&uBTV97lK\u001f";
        objectArray[15] = "GM=\u001a!Ont!\u0000#\u0013t`1\u0003h\u0002ss7F5\u0004hu;\u0006!OOd&\u001c/\u000f{:";
        objectArray[16] = "]<\u001d\bz[A&\u001fT`OQ%TEg\\W`\tC|Z[ \u001d\bF[_,\u001fT[KF:\u0013Ho";
        objectArray[17] = "\u0007\u0019\u0001:5}\u001b\u0003\u0003f/i\u000b\u0000Hw+a\r\u0005\u0012:&x\u0001E\u0000q&|\u001d\u0019\u0003:*g\f\u001e\nqiE\u0007\u000f\u0013x\"K\t\u001f\u0003s(z\u0011";
        objectArray[18] = "a(QH\n\u0016j'@\u0007b\u0016d(S";
        objectArray[19] = Float.TYPE;
        Tracers.k[19] = "java/lang/Float";
        objectArray[20] = "\u001c\u0000q\u001f=/\u0000\u001asC';\u0010\u00198R (\u0016\\eT;.\u001a\u001cq\u001f\u0001/\u001f\u001eET;.\u001a\u001cq";
        objectArray[21] = "lJA,-\ngEPcA\tiGR,m";
        objectArray[22] = Double.TYPE;
        Tracers.k[22] = "java/lang/Double";
        objectArray[23] = "L\u0016\u001b#\u001c<P\f\u0019\u007f\u0006(@\u000fRn\u0001;FJ\u001fb\u0003$B\n\u0018#\u000b1@\u0001\fy\u0007&M\u0017RN\u0001$N\u0005\u0012i+1@\u0001\fy\u0007&M";
        objectArray[24] = "$>V\u0016\u0012Q/1GYoI<6N\u0010";
        objectArray[25] = "Kc\u0006\u0019\"\u0015Wy\u0004E8\u0001GzOT?\u0012A?\u0004A5\u000eP?\u0012B2\u0013Gc\bU5Nwd\u0003D3\u0012Ms\u0004E\u0012\u0001Wt";
        objectArray[26] = "J\\{K\u001f\u001dJ\\l\u0017\u0013\u0012P\u0017l\t\u0013\u0007Wf;TJ@";
        objectArray[27] = "iU\u007fj-yiUh6!vs\u001eh(!cto9ps";
        objectArray[28] = "11\u0013Z@U:>\u0002\u0015#X/8";
        objectArray[29] = "s#%g\u00029s#2;\u000e6ih2%\u000e#n\u0019bx_";
        objectArray[30] = "\u0015\u0007c\u0005\u001dd\u0015\u0007tY\u0011k\u000fLtG\u0011~\b= \u001eG";
        objectArray[31] = "\\\u000en%_{@\u0014lyEoP\u0017'hAgV\u0012}%L~ZRNgBlR\u0010z";
        objectArray[32] = "\u0002[\u007f\t\u001d;\u0000E6j\u0016 \u001f@`\u0013\u0011";
        objectArray[33] = "H1=;j(H1*gf'Rz*yf2U\u000bx%4w\u0010";
        objectArray[34] = "\u0016#=BJ>\u0016#*\u001eF1\fh*\u0000F$\u000b\u0019x]\u0015oN";
        objectArray[35] = "\b;IX(\u0016\u00015J\u0011k\u001b\u00075^\u0013v\u001dE6Q\u0010#\u001c\u0019'\n15\f)!B\u0010 \u000b88M\u0015 ";
        objectArray[36] = "5\"\u0019(_v<,\u001aa\u001c{:,\u000ec\u0001}x>\ruF|;>ZTWw2(\u0006UKj\"(\u0019";
        objectArray[37] = "j.\u000fgj2v4\r;p&f7F*t.`2\u001cgy7lr\t*{\"v/\u0007;kiw9\u0006-}5+\u0015% `.k\u001b\t$}\u0015`2\f,j\"w";
        objectArray[38] = "A\u0001_\u0016\u0017,A\u0001HJ\u001b#[JHT\u001b6\\;\u001a\rK";
        objectArray[39] = "m?M\u0005_Wm?ZYSXwtZGSMp\u0005\b\u0019\u000b\t";
        objectArray[40] = "\u0016:n?:n\n lc z\u001a#'r$r\u001c&}?)k\u0010flg-u\r;'c-u\u001d-{?\rm\u001c&}C-u\u001d-{";
        objectArray[41] = "\u0015V,E|&\tL.\u0019f2\u0019Oe\bb:\u001fJ?Eo#\u0013\n9\u000e`7\u001fVe\"\\6\u0014@.\u0019k!I`";
        objectArray[42] = "oY?O\u001a5oY(\u0013\u0016:u\u0012(\r\u0016/rc\u007fTOk";
        objectArray[43] = "H\u001eptt_T\u0004r(nKD\u000799jCB\u0002ctgZNBr,cDS\u001f9(cDC\tetC\\B\u0002c\bcDC\teiB";
        objectArray[44] = "Q]\u0000Y1NMG\u0002\u0005+Z]DI\u0014/R[A\u0013Y*VNCI\u0307";
        objectArray[45] = "gJ.\u0007\n\u000bgJ9[\u0006\u0004}\u00019E\u0006\u0011zpi\u0018R";
        objectArray[46] = "s$\"I\u00054m,8\u0006M4w& AD/7\u0007=kD/j09MY";
        objectArray[47] = "bpi&\u0014\u001e~jkz\u000e\nni k\n\u0002hlz&\u000f\u0006}n \u01b4";
        objectArray[48] = "\u001e$fWtC\u001e$q\u000bxL\u0004oq\u0015xY\u0003\u001e L/\u001b";
        objectArray[49] = "&Ave\u001a\u001b:[t9\u0000\u000f*X?(\u0004\u0007,]ee\u0001\u00039_?\u046c";
        objectArray[50] = "=esM\u000bs!\u007fq\u0011\u0011g1|:\u0000\u0015o7y`M\u0426";
        objectArray[51] = "%SVSbB9IT\u000fxV)J\u001f\u001e|^/OESqG#\u000fD\ty[9\u000ff\u0012b[.tE\u0014|D";
        objectArray[52] = "`Ct`\u0004@~Kn/f\\yV";
        objectArray[53] = "\t\u001c}h\u000bL\u0014\t%JJA\f\u000f";
        objectArray[54] = "Uydtf*Icf(|>Y`-9x6_ewtu/S%Q/g7_yK;w4{[J";
        objectArray[55] = "u:D#T5i F\u007fN!y#\rnJ)\u007f&W#G0sfPtU4\u007f%\rNI,u:P";
        objectArray[56] = "}\u001b~w\u0010]c\u0013d8w\\r\bibQZ";
        objectArray[57] = "q/YKRIm5[\u0017H]}6\u0010\u0006ON{sK\u0011IPms}\nLSl\bJ\fLO";
        objectArray[58] = ".P\\dNT2J^8T@\"I\u0015)PH$LOd]Q(\fN>UM2\f~$HH5[n>UM2";
        objectArray[59] = "(\u0019C\u0015J3i\bD\u001a+9,,P\u0005F>;bE\u001aF&&XZ[O!W[P[T3h\u0003F\u0004OX";
        objectArray[60] = "M/30\u001b\u0000I*.+'\u000e\u001bx\r?M<\u001ah*#A\b\f\u0014?#\u001c\u001d\u000fe?.\u001aZw)m~\u001f\u0015\u000ev6;\u001eg";
        objectArray[61] = "TjpJL\fIweU/\u001bXr}NC)\f?&\u0013\u001e~Yel\u0017\u0013\u001c\tr$F/";
        objectArray[62] = " \u0017\u001e\u007f\u0010s=\n\u000b`sd,\u000f\u0013{\u001fV|NO'L\u0001-\u0018\u0002\"Oc}\u000fJss";
        objectArray[63] = "\u0015\rqpRDW\u001d 2,\u020e.\u001bqiPQ_Y(`R.\u0017\u001b/sG\u0011O\rph,";
        objectArray[64] = "\u001f\byE\u0016\u000b\u000fRj$!u)!Ys1t6!R\u007f<r5%P$\u0011Q\u001e\r\u007f\u001a\u0001\u000b\r";
        objectArray[65] = "*/\u0018\u0001n\b2)\u0004@\u0012]&)\u001eZ~ormE\u0004\u0012V+8\u0003V+J1$\u0004=|X&(\u0015\u0004`B:/~SrU6>GOhI1U\u001fGt\u00047e\u0007AhEK";
        objectArray[66] = "3TZ;|C1QZc\u0013Gb\u0014kdh]e\tQdoM\u000fYP=\u007f\fs\u0014\r}#<3TZ;|C1QZc\u0013";
        objectArray[67] = "M\u001e\tX\u0016\u001eG\u001a\u0004]/KDE\u000f\fFG}K\u000f\u001cB!\u001aXT\u001eD\u001eBN\u000b\u0005/";
        objectArray[68] = "!kCm\u0004_qj\u001dz\u0016?d-\u0016f\u001cGq-\u0012f\fN\u0018h\u001d}\u0004Vso\u001c?]?'5\u0002c\u000eT 4@:g\u0000z*\u001ci\f\u0007{hE\u0000";
        objectArray[69] = "\u001c\u0004'tx3\u0019\u0006;f\u00072\u0003\u0004.qPeRUp\u001d>&]\u0016!\"f0\u0002\r";
        objectArray[70] = ";`\u0001C1*ypP\u0001O\u01d4\u0000j\u001cF*#qi\u0003Z1@";
        objectArray[71] = ".zB9\u000e:lj\u0013{p\u0536\u0015i\u001f|\u0000n)y\u001e$\u0014P(-\u001f}\u0002)wvZ|p";
        objectArray[72] = "y&+$2Wmv8-\n\u0010l='3p\u0007Y<<6g\u0001}'<2O\u0003}<:$\nW:zc&s\ba?bT";
        objectArray[73] = "\u0001:c +-C*2bU\u03f1:;` 9:\u0007kg3k";
        objectArray[74] = "\u000bV\u001f=Fl\u000e\nK8;=\u001b\u0017?=G(\u0017\u001b!(R9\u0015k\u00060\u0001#O\u000e\u0016%\u00030v";
        objectArray[75] = "k1ap!K\u007f>'dFVa\u001exq:V~3Zm,7`?zv9F\"fstF\u000e`a`ayVv>{\n";
        objectArray[76] = "\fBeHXk\u0006FhMa*\u000b\u001az\u001c&:bG}N\u001e?]\u001fk\u0011\u0005T\fBeHXk\u0006FhMa";
        objectArray[77] = "U\u001f?\u0012L\u000e\u000f@f\u00047\u0000Y\u0011 \u0007R\fY\u00063\u000e7\u000f_\u0017'\u0001\u000e\u0013E\u000b j]\u0004Z\u0002!\u0005\u0007[\u0003\u0014Z";
        objectArray[78] = "\u001d[h#isG\u000415\u0012g\u001aBS:i}\u001d_i:nmw\u000fhc~,\u000bB5#\"\u001c\u001d[h#isG\u000415\u0012";
        objectArray[79] = "jl|*\u0005o}b!4h\u03c5\u0018.(>\u0018`z9&c\u0006";
        objectArray[80] = "\u0005nFM\u000bi^4CUb?ecEE\u001cb_|\u0004L\u001b\u0013\nrVV\u0013)\u00153_Qb";
        objectArray[81] = "C\u0012z6\u0015,^\u000fo)v;O\nw2\u001a\t\u001bG,nN^N\u001dfkJ<\u001e\n.:v";
        objectArray[82] = "cM\u001dc\u0013\u001b!\u0014\u0014al\u000ftP\u0018x\u0000=$\u0010G l\u001azA\u0014}T\u001b}E\u0018\u001f";
        objectArray[83] = "\u0010;a\r@\u0010\u00044'\u0019'\r\u001a\u0012r\n[\u0016\b0Z\u0010Ml\u001b5z\u000bX\u001dYls\t'U\u001bk`\u001c\u0018\r\r4{w";
        objectArray[84] = "{g\fE>5zg\u0010\u001b\u000f=ug\u001d\u0013c\u000f\"!LK4Xtp\fJ3:$gD\u001b\u000f=)cMM`\"h&Gt";
        objectArray[85] = "0#t/!\u007f<$i/Bo/$Ku>a>9khB9z?\u007f.~0?$t.B";
        objectArray[86] = "\u0000RqFQ.BB \u0004/\u0382;\u0000/\\\u00114[Al\nP";
        objectArray[87] = "\u0018`CJnVZ9JH\u0011J\u001b|ORj'\u0018xBT!J\u001ezT6(]]~M\tpK\u0002e&";
        objectArray[88] = "zB33pg \t #j\\%\u0015<2\u000b&:\u001c.~f 8\nL";
        objectArray[89] = "mIr\u0015]&i\u0005{D' i\u0017y\u0000[7~#u\u0007[;b\u0017c{N;?\u0002`\nN69E\u0018F\u001cf<\na\u0019G#=x";
        objectArray[90] = "`\u0003J\u001f\u001a::HY\u000f\u0000\u00019PN$\fq%9\f\u0018^~2\u0006T\u000e\u0001eY";
        objectArray[91] = "?/\u007fe`:}?.'\u001e\u051b\u0004~%%&\"}!~`'P";
        objectArray[92] = "E~\u0005+\u0011\u001aE'\u00008a\u001e@!\u0013;&\u000e))\u0005'_\\Ky\u0012o\u000e`E~\u0005+\u0011\u001aE'\u00008a";
        objectArray[93] = "]\u000f7`E\u001d\u001f\u001ff\";\u00d5f_js\u0005\u0018\u0019]os]";
        objectArray[94] = "jy\u001ab?\u0002(iK A\u0176Q+Dx\u007f\u00181j\u0007.>";
        objectArray[95] = "m=\\\u000eI}\u007f>\u0000\u0007xo{-Q\u0002xyrxA]\u001digzRdE>*zB\u001d\u001aeo{0";
        objectArray[96] = "dg&fE\n&ww$;\u0497_5x|\u0005\u0010?t;*D";
        objectArray[97] = "%LF\u0002h=9\u0010JD\u0006?\"\u001fPQQl\u007fC\t\u0006\u00067}\u0000\u000bSj+!\fM";
        objectArray[98] = "-3\u0003vP)<.\f0k&/<\u0018&<qp`DJ\u0015%#8\u0003%\u0010'?*";
        objectArray[99] = "F!\tXNu\u00041X\u001a0\u0566},\u0012B\fcM4\u0014^M\u001f";
        objectArray[100] = "LF KFk\u000eVq\t8\u049fw@$R@z\u0018\u001a{\u000bV";
        objectArray[101] = "u<Z\u001d$wm:F\\X\"y:\\F4\u0010-~\u0006\u001dX+\u007f7\u0002\u001d:{h\u007fS!9=rz@\u0011!;n;<";
        objectArray[102] = ",v\u0005^\u0005\u00148yCJb\t&A\u0012_\u0019\t#t>C\bh'x\u001eX\u001d\u0019e!\u0017ZbQ'&\u0004O]\t1y\u001f$";
        objectArray[103] = "y\bJ\u001a*Fn\u0006\u0017\u0004G\u04fa\u000bGU\u00036E`\u0006D\u00049$";
        objectArray[104] = "7\u0003u\u000ecT%\u0000)\u0007R@6\u0015f 3J!|x\u001e4\u00100L`\u0018(QL\u001dc\u0002nP|\u0005e\u001e/, \u0017hZnNp\u0000 \u000bR\u0013.\u0001z\r9\u0014/C#do\u0017pDk\u001d0L5E\u0019";
        objectArray[105] = "%\u001ay\u0004\\W7\u0019%\rmB8\t\u0015SV\u0013f\u0017l\f\rVge";
        objectArray[106] = "l|N3E%.l\u001fq;\u0015W.\u0010)\u0005?7oS\u007fD";
        objectArray[107] = "YM-p\u001cP\n\\+$#Q\u000eYjqdAg\u0002ua@F\f\u0005t#\u0019/YM-p\u001cP\n\\+$#";
        objectArray[108] = "]YC*\u0015r\u001fI\u0012hk\u0174f\t\u001e9Uw\u0019\u000b\u001b9\r";
        objectArray[109] = "\u001e|\u001eE#+\u001ay\u0003^\u001f#I;%^{1IG\u0001N{.\u0014*\u0007LmL";
        objectArray[110] = "KH&Bh3\tXw\u0000\u0016\u02c1p\u001f+_j'\u001a];\u000e(";
        objectArray[111] = "`\u00069<ja\"\u0016h~\u0014\u03b3[Tg&*{;\u0015$pk";
        objectArray[112] = "\u0004%e\u000eQO\u001c#yO-\u001a\b#cUA(\\g8\r-\u0013\u000e.=\u000eOC\u0019fl2L\u0005\u0003c\u007f\u0002T\u0003\u001f\"\u0003";
        objectArray[113] = "+(8nt\u0010\"m#et,sl2m Puj_.sSokdt8@\u007fq_";
        objectArray[114] = "K2]z>F\r6X1\u0005J\u000e'GllIttDwfD\u001fsE5?-";
        objectArray[115] = "izUqde+j\u00043\u001a\u04cbR(\u000bk$\u007f2iH=e";
        objectArray[116] = "8Y]#<w=\u0005\t&A&(\u0018b''%(\u001eU0A2:\bR{9 9T[J";
        objectArray[117] = "#R4ZZ\u0017aBe\u0018$\u0081\u0018D4CX\u0002i\u0006mJZ}tU$\u0018\u0018\u001f$BlI$";
        objectArray[118] = "[ psI|Kzc\u0012O;J-yi\"8N \u007f\"O>L6\u001d+X}H/\"sN\"SD";
        objectArray[119] = "0&WE\u001a]8#\u0011A\u001a$fq\u0017r\fXh`\u001at\r@nfkE\u000bAuc\u001a\u0007RHw\u001c[N\u000bDrcP\u0005SF\t%R\u0000\u0007]u \u0019F\u0018E\t";
        objectArray[120] = "\u0018z\u000e=^U\tg\u0001{eZ\u001au\u0015m2\rD'J\u0001\u0006H\n)@l\u0007H\u0016w";
        objectArray[121] = "\u0012U4RdF\nS(\u0013\u0018\u0013\u001eS2\tt!J\u0017k_\u0018\u0017\tIn\u0012(\u000f\u000fU/ny\f\u0015\u0013.^a\n\tRR";
        objectArray[122] = "Vt\u0007I(MV-\u0002ZXY^(\u0005H\u0006^^2\u000144\\KqPVdK\u0003 l";
        objectArray[123] = "AJ\u001bw5VUE]cRKK{\bm3ATH(k.KLTew3OLZ\u00145jFN%\\wmU[\u001a\u0004a2N0";
        objectArray[124] = "M)So\u00061L)O179C)B9[\u000b\u0017d\u001eg\u0007\\O1O=T.R,Z\"7";
        objectArray[125] = "FY\u0010P]jG^\u0014\\?=[F&@E3PU}SA?HKGL\u00006O:";
        objectArray[126] = "\u0018\u001c`\u0000N^\u0007H.@vP\u000e\f\u0007W\fC\u0002\u0019;b\u0017T\u0000\u000b_R\u001dN]L=\u0002\n\u0006\fp";
        objectArray[127] = "1g\u0014\u0018\u001f=swEZa\u0262\n5J\u0002_'jt\tT\u001e";
        objectArray[128] = "b3\u001d=\u0019? #L\u007fg\u03d5Y9\u00008\u00026(:\u001f$\u0019";
        objectArray[129] = "Jz^ 3\u0002^u\u00184T\u04cf;dO$.\u0019Gp@b:";
        objectArray[130] = "\u000f$C\u0012WLM4\u0012P)\u05384v\u001d\b\u0017VT7^^V";
        objectArray[131] = "s\u0003\u0018W,u2\\S\u001bu\r!]\u0007MlvJ\u0003Y\u0016l}3\u000b\\Ph}J";
        objectArray[132] = "Da\u0012\u001e&n\u0002e\u0017U\u001dK6U5n\"|\u0000hR\u0005dx\u0005#";
        objectArray[133] = "Q\u0014\u001e\u001fu_Z_F\u001d\u000el >#6Hk,eO\u000eo@\u001a\u001aDE7B";
        objectArray[134] = "=xPu\u001f\u001d\u007fh\u00017a\u0234\u0006*\u000eo_\u0007fkM9\u001e";
        objectArray[135] = "\nK\u0014En\u0003H\u0012\u001dG\u0011\u0017\u001dV\u0011^}%M\u0015L\u0000\u0011\u001e\u001b[O\u0005sN\f\u0013\u001e9";
        objectArray[136] = "wn<)\u001d`$\u007f:}\"~/bX,Fb$\u001e9'_| u>&\u001d%I";
        objectArray[137] = "^\u0018wx.k\u001f[!9^p\r[O'%j\nFu'\"z`\u0016t~2;\u001c[)>n\u000b^\u0018wx.k\u001f[!9^";
        objectArray[138] = "w~'zH5ta;a+!|~>xG\u0013.;g%\u0010Dt3&/\u0012+krc%+#ub mN!jd>\u001f";
        objectArray[139] = "AUUg?}QT\rs\u0001(U\u0002\u0001o}AD\u0010\bu1,B\u0012\u001e\u0017{8Z\u000b\\z}:LiQ,=yL\u0010\u000ewxx>";
        objectArray[140] = "c\t\f\u0004\u001d\u000e4\n\u000e\r\u0011d;S\u0017\u0018\b\u001c=Q\u0002\t\u001f)<I\n\t\u0003:7^k\u000f\u0013\u0001&J\u001aMJ\b$5\u0007\u001e\u0003ZfWW\tK\u000bZT\u0011\u0013N\u0018jL\u0017\u000f\u000fd";
        objectArray[141] = "8]G@h#,\rTIPe-AoJ7|-VKQ7x\u0005TKJ1n@ZSP.l%XLV0\u001e&\u0003E\u000f>r:_IIP#{\u0001\u000fB)| D\u000e0";
        objectArray[142] = "K\u0003Usd\u001c\t\u0013\u00041\u001a\u026cp\u0005Qjb\r\u001f_\u000e3t";
        objectArray[143] = "Okh|^\t[;{uf^^`{q\u001elMlza\rHVl~I\u000fHMjh\f[\u000f\u000b3ju\u0004TN2\u0018";
        objectArray[144] = "`Hcj\nC!YdekId~lv\u000eY\u001f\\tv\u0015Y%C5\u007f\u0012(&I5d\u0000\u0017~_j\u007fk";
        objectArray[145] = "qE\u0013w8\\`X\u001c1\u0003X\u007f[\f,oj+\u001aRs\u0003GsB\u00104r\u0005*K\u0012K";
        objectArray[146] = "be>D\u000fot:mBv3}%eK\u001b\u001dv'LO\bRz?oK\u0015 g\"zTv>p*<\u0014\u0014ngbm(O($$i\u0017\u0017>{?\u0002D\u001d#%g`\u0014\nkt[";
        objectArray[147] = "c)kS\rG!9:\u0011s\u05a2Xy6@MB'{3@\u0015";
        objectArray[148] = "n\u0019Dl]=,\t\u0015.#\u0434UK\u001av\u001d'5\nY \\";
        objectArray[149] = "OV\r^-VZU]K\u00106hk-|JlOV\r^-VZU]K";
        objectArray[150] = "\u007f{3\u000038bf&\u001fP/sc>\u0004<\u001d!&g^nJ\u007fe8_,zgc$\u001eP";
        objectArray[151] = "~~\u0012\f\u000f{\"c\u001e\u0017~x{[\u000b\u0012\u001fmzzb\u0010\u001eiaj[\f\u0004uf\u0001\f\u001e\u0013yw8\u0010\u0004\u000f~\u001c";
        objectArray[152] = "6~;\u001c[$35}\u0003CX`*x+m\u0012\u000fxf\fA1d\u007fgN\u0018X";
        objectArray[153] = "\u0013\"D\u000f#^Q2\u0015M]](7]\u00179\rA?UHg4Q6A\u0017d]Y>\u001eI]";
        objectArray[154] = "\u0013\u0003\tbQm\u0011\u000f\u0015j*\u051bmP\tjT%WOHcST";
        objectArray[155] = "r!fRos017\u0010\u0011\u0477Is8H/i)2{\u001en";
        objectArray[156] = "t<\u0007wR{6,V5,\u00d8OnYm\u0012a//\u001a;S";
        objectArray[157] = "\u0012c\u0017xbx\u0002u\u0007z\u0012i}b\u0019~l4G}XwkE\u0012s\nmc\u007f\r2\u0003j\u0012";
        Object[] objectArray2 = objectArray;
        objectArray[158] = "?^^1>\u0014:Z\u0000)\u0005N0&Z2z\u0017`GK/uQ";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Tracers.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Tracers.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Tracers.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Tracers.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Tracers.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Tracers.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Tracers.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Tracers.o(clazz3, string2, clazz2)) != null) {
                    Tracers.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Tracers.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Tracers.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Tracers.D(78254311182947L, 0L);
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
        Method method = Tracers.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Tracers.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Tracers.C(l, l2);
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
                clazz3 = Tracers.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Tracers.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Tracers.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Tracers.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Tracers.D(78254311182947L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Tracers.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Tracers.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Tracers.D(78254311182947L, 0L);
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
            if (c == '\u00e4' || c == '\u00c2' || c == '\u00e7' || c == 'e') {
                field = Tracers.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Tracers.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Tracers.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Tracers" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Tracers.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Tracers.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Tracers.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T end(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}


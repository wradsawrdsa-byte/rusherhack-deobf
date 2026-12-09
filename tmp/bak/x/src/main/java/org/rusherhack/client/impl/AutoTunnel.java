/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_2404;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.RusherhackImpl9;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$178;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoTunnel
extends ToggleableModule {
    private final Timer field244;
    private class_2338 field89;
    private final NumberSetting<Integer> field24;
    private final NumberSetting<Integer> field422;
    private final BooleanSetting field603;
    private final NumberSetting<Float> field352;
    private List<class_2338> field390;
    private final BooleanSetting string155;
    private final NumberSetting<Integer> field514;
    private final BooleanSetting invoke112;
    private final NumberSetting<Integer> invoke50;
    private EnumSetting<Rusherhack$178> c;
    private class_2338 field325;
    private final BooleanSetting field21;
    private final Timer field94;
    private class_2338 field347;
    private static final long a;
    private static final String[] b;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    /*
     * Exception decompiling
     */
    private List<class_2338> field446() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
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

    private boolean string62(class_2338 class_23382) {
        boolean bl;
        block22: {
            block23: {
                String[] stringArray;
                block20: {
                    class_2680 class_26802;
                    block21: {
                        boolean bl2;
                        block18: {
                            long l = a ^ 0x6731E58BA617L;
                            stringArray = FastBreak.field328();
                            AutoTunnel module_5F6448 = class_26802;
                            class_26802 = Globals.mc.field_1687.method_8320(class_23382);
                            class_2248 class_22482 = class_26802.method_26204();
                            try {
                                block19: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl2 = class_26802.method_26215();
                                                        if (stringArray == null) break block18;
                                                        if (bl2) break block19;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw AutoTunnel.a(class_1512);
                                                    }
                                                    bl2 = class_22482 instanceof class_2404;
                                                    if (stringArray == null) break block18;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw AutoTunnel.a(class_1513);
                                                }
                                                if (!bl2) {
                                                }
                                                break block19;
                                            }
                                            catch (class_151 class_1514) {
                                                throw AutoTunnel.a(class_1514);
                                            }
                                            bl = class_26802.method_26218(Globals.mc.field_1687, (class_2338)((Object)((class_1922)((Object)class_23382)))).method_1110();
                                            if (stringArray == null) break block20;
                                        }
                                        catch (class_151 class_1515) {
                                            throw AutoTunnel.a(class_1515);
                                        }
                                        if (!bl) break block21;
                                    }
                                    catch (class_151 class_1516) {
                                        throw AutoTunnel.a(class_1516);
                                    }
                                }
                                bl2 = false;
                            }
                            catch (class_151 class_1517) {
                                throw AutoTunnel.a(class_1517);
                            }
                        }
                        return bl2;
                    }
                    float f = class_26802.method_26214(Globals.mc.field_1687, (class_2338)((Object)((class_1922)((Object)class_23382)))) - -1.0f;
                    bl = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                }
                try {
                    try {
                        if (stringArray == null) break block22;
                        if (bl > false) {
                        }
                        break block23;
                    }
                    catch (class_151 class_1518) {
                        throw AutoTunnel.a(class_1518);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_1519) {
                    throw AutoTunnel.a(class_1519);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static int[] string54(int n) {
        int n2;
        int n3;
        int[] nArray;
        block10: {
            block11: {
                int n4;
                String[] stringArray;
                block8: {
                    block9: {
                        long l = a ^ 0x5324EF503A6DL;
                        int n5 = n;
                        n = n5 / 2;
                        stringArray = FastBreak.field328();
                        try {
                            try {
                                n4 = n5 % 2;
                                if (stringArray == null) break block8;
                                if (n4 != 0) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw AutoTunnel.a(class_1512);
                            }
                            n4 = 3 & 5;
                            break block8;
                        }
                        catch (class_151 class_1513) {
                            throw AutoTunnel.a(class_1513);
                        }
                    }
                    n4 = 0;
                }
                int n6 = n4;
                try {
                    try {
                        int[] nArray2 = new int[2];
                        int[] nArray3 = nArray2;
                        nArray = nArray2;
                        int n7 = 3 >> 2;
                        n3 = n;
                        n2 = n6;
                        if (stringArray == null) break block10;
                        if (n2 == 0) break block11;
                    }
                    catch (class_151 class_1514) {
                        throw AutoTunnel.a(class_1514);
                    }
                    n2 = 4 ^ 5;
                    break block10;
                }
                catch (class_151 class_1515) {
                    throw AutoTunnel.a(class_1515);
                }
            }
            n2 = 0;
        }
        nArray3[n7] = n3 - n2;
        nArray[3 & 5] = n;
        return nArray;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AutoTunnel() {
        super("AutoTunnel", RusherhackImpl38.U("Automatically tunnels through blocks"), ModuleCategory.WORLD);
        block4: {
            long l;
            block5: {
                l = a ^ 0x4083C1B163B7L;
                String[] stringArray = FastBreak.field328();
                long unused0 = 0x74BF95E94EE42469L ^ l;
                long unused1 = 0x5749DCF8E8352D1L ^ l;
                AutoTunnel module_5F6448 = this;
                long unused2 = 0x45452761F405B4D3L ^ l;
                this.c = new EnumSetting<Rusherhack$178>("Mode", Rusherhack$178.NORMAL);
                AutoTunnel module_5F64482 = this;
                long unused3 = 0x5FF3C14C7437C387L ^ l;
                module_5F6448.invoke50 = new NumberSetting<Integer>(RusherhackImpl38.U("WCvAwR"), 2, 2 ^ 3, 5);
                AutoTunnel module_5F64483 = this;
                long unused4 = 0x72ED19AA75FA905AL ^ l;
                this.field514 = new NumberSetting<Integer>("Width", 3 >> 1, 4 ^ 5, 5);
                AutoTunnel module_5F64484 = this;
                long unused5 = 0xABDF25B634C65B6L ^ l;
                this.field24 = new NumberSetting<Integer>(RusherhackImpl38.U("^HxJzU"), 4, 4, (int)24);
                AutoTunnel module_5F64485 = this;
                long unused6 = 0x108B58B0EA33CFAAL ^ l;
                this.field352 = new NumberSetting<Float>("Range", Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(4.5f));
                AutoTunnel module_5F64486 = this;
                long unused7 = 0x7922EB9F9720EE0CL ^ l;
                this.field422 = new NumberSetting<Integer>(RusherhackImpl38.U("bzJ~_"), 3 >> 1, 2 & 5, (int)20);
                AutoTunnel module_5F64487 = this;
                long unused8 = 0x6CA5D1A7443F2628L ^ l;
                this.string155 = new BooleanSetting("WhileMoving", (2 ^ 3) != 0);
                AutoTunnel module_5F64488 = this;
                long unused9 = 0x1AB0E138CAB1FCEBL ^ l;
                this.field603 = new BooleanSetting(RusherhackImpl38.U("MIkGkC"), (3 & 5) != 0);
                AutoTunnel module_5F64489 = this;
                long unused10 = 0xC67F18574DAE17FL ^ l;
                this.invoke112 = new BooleanSetting("Render", 5 >> 2);
                AutoTunnel module_5F644810 = this;
                long unused11 = 0x1004738BAF32F8BL ^ l;
                this.field21 = new BooleanSetting(RusherhackImpl38.U("^SkIHGsM"), 3 >> 2);
                AutoTunnel module_5F644811 = this;
                this.field244 = new Timer();
                AutoTunnel module_5F644812 = this;
                this.field94 = new Timer();
                String[] stringArray2 = stringArray;
                try {
                    try {
                        if (stringArray2 == null) break block4;
                        if (!RusherhackImpl49.field173) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw AutoTunnel.a(class_1512);
                    }
                    Setting[] settingArray = new Setting[5 >> 2];
                    settingArray[3 & 4] = this.c;
                    AutoTunnel.e("W", (Object)this, (Object)settingArray, (long)6365315127924350343L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw AutoTunnel.a(class_1513);
                }
            }
            Setting[] settingArray = new Setting[8];
            settingArray[3 & 4] = this.invoke50;
            settingArray[5 >> 2] = this.field514;
            settingArray[2] = this.field352;
            settingArray[3] = this.field422;
            settingArray[4] = this.string155;
            settingArray[5] = this.field603;
            settingArray[6] = this.invoke112;
            settingArray[7] = this.field21;
            AutoTunnel.e("W", (Object)this, (Object)settingArray, (long)6365315127924350343L, (long)l);
        }
    }

    @Override
    public void onDisable() {
        long l = a ^ 0xBBF8239FDA2L;
        try {
            if (((Rusherhack$178)((Object)this.c.getValue())).equals((Object)Rusherhack$178.BARITONE)) {
                RusherhackImpl9.field393();
            }
        }
        catch (class_151 class_1512) {
            throw AutoTunnel.a(class_1512);
        }
    }

    @Subscribe
    private void invoke118(EventRender3D eventRender3D) {
        block30: {
            CallSite callSite;
            AutoTunnel module_5F6448;
            AutoTunnel module_5F64482;
            class_2338 class_23382;
            CallSite callSite2;
            long l;
            block29: {
                block33: {
                    block26: {
                        CallSite callSite3;
                        block28: {
                            CallSite callSite4;
                            block27: {
                                AutoTunnel module_5F64483;
                                block25: {
                                    l = a ^ 0x5BCA9B71CD8FL;
                                    callSite2 = AutoTunnel.e("\u00fd", (long)-690624742608179270L, (long)l);
                                    module_5F64482 = class_23382;
                                    try {
                                        try {
                                            module_5F64483 = module_5F64482;
                                            if (callSite2 == null) break block25;
                                            if (AutoTunnel.e("W", (Object)((Boolean)((Object)AutoTunnel.e("W", (Object)AutoTunnel.e("H", (Object)module_5F64483, (long)-693429047740021798L, (long)l), (long)-696757400160915627L, (long)l))), (long)-691950786962559752L, (long)l) == false) break block26;
                                        }
                                        catch (class_151 class_1512) {
                                            throw AutoTunnel.e("\u00fd", (Object)class_1512, (long)-691227917901304319L, (long)l);
                                        }
                                        module_5F64483 = module_5F64482;
                                    }
                                    catch (class_151 class_1513) {
                                        throw AutoTunnel.e("\u00fd", (Object)class_1513, (long)-691227917901304319L, (long)l);
                                    }
                                }
                                try {
                                    try {
                                        callSite4 = AutoTunnel.e("H", (Object)module_5F64483, (long)-694198507350627531L, (long)l);
                                        if (callSite2 == null) break block27;
                                        if (callSite4 == null) break block26;
                                    }
                                    catch (class_151 class_1514) {
                                        throw AutoTunnel.e("\u00fd", (Object)class_1514, (long)-691227917901304319L, (long)l);
                                    }
                                    callSite4 = AutoTunnel.e("H", (Object)module_5F64482, (long)-694198507350627531L, (long)l);
                                }
                                catch (class_151 class_1515) {
                                    throw AutoTunnel.e("\u00fd", (Object)class_1515, (long)-691227917901304319L, (long)l);
                                }
                            }
                            try {
                                try {
                                    try {
                                        callSite3 = AutoTunnel.e("W", (Object)callSite4, (long)-694111694627350450L, (long)l);
                                        if (callSite2 == null) break block28;
                                        if (callSite3 != false) break block26;
                                    }
                                    catch (class_151 class_1516) {
                                        throw AutoTunnel.e("\u00fd", (Object)class_1516, (long)-691227917901304319L, (long)l);
                                    }
                                    module_5F6448 = module_5F64482;
                                    if (callSite2 == null) break block29;
                                }
                                catch (class_151 class_1517) {
                                    throw AutoTunnel.e("\u00fd", (Object)class_1517, (long)-691227917901304319L, (long)l);
                                }
                                callSite3 = AutoTunnel.e("W", (Object)((Object)((Rusherhack$178)((Object)AutoTunnel.e("W", (Object)AutoTunnel.e("H", (Object)module_5F6448, (long)-697520535566468323L, (long)l), (long)-696757400160915627L, (long)l)))), (Object)AutoTunnel.e("\u00c4", (long)-695185090127993474L, (long)l), (long)-693940250348100357L, (long)l);
                            }
                            catch (class_151 class_1518) {
                                throw AutoTunnel.e("\u00fd", (Object)class_1518, (long)-691227917901304319L, (long)l);
                            }
                        }
                        if (callSite3 == false) break block33;
                    }
                    return;
                }
                EventRender3D eventRender3D2 = eventRender3D;
                AutoTunnel.e("W", (Object)AutoTunnel.e("W", (Object)eventRender3D2, (long)-692508384599324360L, (long)l), (long)-689925657117808084L, (long)l);
                AutoTunnel.e("W", (Object)AutoTunnel.e("W", (Object)eventRender3D2, (long)-697255412734388827L, (long)l), (Object)AutoTunnel.e("W", (Object)eventRender3D, (long)-692508384599324360L, (long)l), (long)-690999495123540281L, (long)l);
                AutoTunnel.e("W", (Object)AutoTunnel.e("W", (Object)eventRender3D2, (long)-697255412734388827L, (long)l), (float)2.0f, (long)-695779743944062880L, (long)l);
                module_5F6448 = module_5F64482;
            }
            CallSite callSite5 = callSite = AutoTunnel.e("W", (Object)AutoTunnel.e("H", (Object)module_5F6448, (long)-694198507350627531L, (long)l), (long)-697016367808069753L, (long)l);
            while (AutoTunnel.e("W", (Object)callSite5, (long)-689463982829392557L, (long)l) != false) {
                CallSite callSite6;
                CallSite callSite7;
                block31: {
                    block32: {
                        class_23382 = (class_2338)((Object)AutoTunnel.e("W", (Object)callSite, (long)-689093165753135185L, (long)l));
                        try {
                            try {
                                try {
                                    if (callSite2 == null) break block30;
                                    callSite7 = AutoTunnel.e("W", (Object)AutoTunnel.e("H", (Object)AutoTunnel.e("\u00c4", (long)-695557396070368805L, (long)l), (long)-696981939024542849L, (long)l), (Object)class_23382, (long)-695988303636927283L, (long)l);
                                    if (callSite2 == null) break block31;
                                }
                                catch (class_151 class_1519) {
                                    throw AutoTunnel.e("\u00fd", (Object)class_1519, (long)-691227917901304319L, (long)l);
                                }
                                if (callSite7 == false) break block32;
                            }
                            catch (class_151 class_15110) {
                                throw AutoTunnel.e("\u00fd", (Object)class_15110, (long)-691227917901304319L, (long)l);
                            }
                            callSite5 = callSite;
                            continue;
                        }
                        catch (class_151 class_15111) {
                            throw AutoTunnel.e("\u00fd", (Object)class_15111, (long)-691227917901304319L, (long)l);
                        }
                    }
                    callSite7 = AutoTunnel.e("W", (Object)class_23382, (Object)AutoTunnel.e("H", (Object)module_5F64482, (long)-696692957730172680L, (long)l), (long)-696834041584857815L, (long)l);
                }
                try {
                    callSite6 = callSite7 != false ? AutoTunnel.e("\u00c4", (long)-689731885957654423L, (long)l) : AutoTunnel.e("\u00c4", (long)-696629792498704026L, (long)l);
                }
                catch (class_151 class_15112) {
                    throw AutoTunnel.e("\u00fd", (Object)class_15112, (long)-691227917901304319L, (long)l);
                }
                CallSite callSite8 = AutoTunnel.e("W", (Object)AutoTunnel.e("\u00fd", (Object)callSite6, (int)50, (long)-696188902502099101L, (long)l), (long)-694421149548073084L, (long)l);
                callSite5 = callSite;
                boolean bl = 3 >> 1;
                AutoTunnel.e("W", (Object)AutoTunnel.e("W", (Object)eventRender3D, (long)-697255412734388827L, (long)l), (Object)class_23382, (boolean)bl, (boolean)bl, (int)callSite8, (long)-689614349445079176L, (long)l);
            }
            EventRender3D eventRender3D3 = eventRender3D;
            AutoTunnel.e("W", (Object)AutoTunnel.e("W", (Object)eventRender3D3, (long)-697255412734388827L, (long)l), (long)-696482066988458790L, (long)l);
            AutoTunnel.e("W", (Object)AutoTunnel.e("W", (Object)eventRender3D3, (long)-692508384599324360L, (long)l), (long)-696034750943161469L, (long)l);
        }
    }

    @Subscribe
    private void u(EventInputTick object) {
        block11: {
            block10: {
                boolean bl;
                block9: {
                    long l = a ^ 0x2D6A222C6DB7L;
                    String[] stringArray = FastBreak.field328();
                    AutoTunnel module_5F6448 = object2;
                    Object object2 = object;
                    object = module_5F6448;
                    try {
                        try {
                            bl = (Boolean)((AutoTunnel)object).field21.getValue();
                            if (stringArray == null) break block9;
                            if (bl) {
                            }
                            break block10;
                        }
                        catch (class_151 class_1512) {
                            throw AutoTunnel.a(class_1512);
                        }
                        bl = ((Rusherhack$178)((Object)((AutoTunnel)object).c.getValue())).equals((Object)Rusherhack$178.BARITONE);
                    }
                    catch (class_151 class_1513) {
                        throw AutoTunnel.a(class_1513);
                    }
                }
                if (!bl) break block11;
            }
            return;
        }
        ((EventInputTick)object2).getInput().forward((2 ^ 3) != 0);
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x24137C1AF883L;
        try {
            if (((Rusherhack$178)((Object)this.c.getValue())).equals((Object)Rusherhack$178.BARITONE)) {
                RusherhackImpl9.field259();
            }
        }
        catch (class_151 class_1512) {
            throw AutoTunnel.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field138(EventUpdate var1_1) {

    }
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoTunnel.a = RusherhackImpl47.a(6064543074863191502L, 7030458023520789990L, MethodHandles.lookup().lookupClass()).a(219777593047640L);
                        AutoTunnel.k = new Object[192];
                        AutoTunnel.l = new String[192];
                        AutoTunnel.b();
                        AutoTunnel.f = new HashMap<K, V>(13);
                        var11 = AutoTunnel.a ^ 131395898673682L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[12];
                        var18_4 = 0;
                        var17_5 = "?y\u00e8`\u0004\u00bc\u00d3xI;\u00a5+j\u000fHx\u0010w\u00c2\u00c3L\u008aT\u0090\u00c0\u007f\u00901`\t\u0086\u00feT\u0010k\u00be\u00c6\u0081\u007f\u00fegzr\u00e8\u00035d\u00be\u0087l\u0010\u0018\u00ac\u0099\u00b5\u00f9[\u00a0YV!!\u009a\bT\u00d0\u00e3@xa\u00de\u00c4>!*\u00f5\u00f1)\u00f0f\u00d7\u000bEGR\u0002\u00b1r\u00da\u00e4Q\u00b7fmp\u00ee\u0006\u00fe\u0004\u001aT\u00f5\u00c5\u00dd\u00a8\u008e;\b\u0093\u00ea\u000b\u00ef\u00b2\u008d\\\u0081\u00a8\u00a4\u001bq\u0017\u009c\u00a5\u00ce\u001b2\u0002\u00da&.\u0013=\u0010\u0093R\u0084I\u00fe\u00dd\u00a8\u009b\t\u00a9\u0086\u00ceI\u00a1\u00de\u001e\u0010$\u0082[\u00b1\u0097C<+\u00e5\u00c8\u00da\u00bd\u0084\u00a9\n\u00ef\u00103\u008b\u00b6\u00f2\u0000f\u00bd\u00e0\u0007\u00c5\u00f1\u0010H\u00dfo@\u0010\u009esj/1\u00b4\u00cc3\u00b8z\u0002!\u0011\u00b1\u00c4\u00d8 W\u00b1\u008aEp\u00bcE'e)\u0097B\u0099\u00c2&\u0083[\u007f\u000e\b\u00dc\u00c5\u0088\u00ae\u00c2\u009a\u00a2\u00f7\u00f3\u008d\u008a\u00f0";
                        var19_6 = "?y\u00e8`\u0004\u00bc\u00d3xI;\u00a5+j\u000fHx\u0010w\u00c2\u00c3L\u008aT\u0090\u00c0\u007f\u00901`\t\u0086\u00feT\u0010k\u00be\u00c6\u0081\u007f\u00fegzr\u00e8\u00035d\u00be\u0087l\u0010\u0018\u00ac\u0099\u00b5\u00f9[\u00a0YV!!\u009a\bT\u00d0\u00e3@xa\u00de\u00c4>!*\u00f5\u00f1)\u00f0f\u00d7\u000bEGR\u0002\u00b1r\u00da\u00e4Q\u00b7fmp\u00ee\u0006\u00fe\u0004\u001aT\u00f5\u00c5\u00dd\u00a8\u008e;\b\u0093\u00ea\u000b\u00ef\u00b2\u008d\\\u0081\u00a8\u00a4\u001bq\u0017\u009c\u00a5\u00ce\u001b2\u0002\u00da&.\u0013=\u0010\u0093R\u0084I\u00fe\u00dd\u00a8\u009b\t\u00a9\u0086\u00ceI\u00a1\u00de\u001e\u0010$\u0082[\u00b1\u0097C<+\u00e5\u00c8\u00da\u00bd\u0084\u00a9\n\u00ef\u00103\u008b\u00b6\u00f2\u0000f\u00bd\u00e0\u0007\u00c5\u00f1\u0010H\u00dfo@\u0010\u009esj/1\u00b4\u00cc3\u00b8z\u0002!\u0011\u00b1\u00c4\u00d8 W\u00b1\u008aEp\u00bcE'e)\u0097B\u0099\u00c2&\u0083[\u007f\u000e\b\u00dc\u00c5\u0088\u00ae\u00c2\u009a\u00a2\u00f7\u00f3\u008d\u008a\u00f0".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = AutoTunnel.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            var17_5 = "\u00fd\u00c8\u0081)0a7\u0010\"\u009e\u00df\u00dfb=\u00e8\u00dd-\u00f6\u000f\u00f7\u0000\u00e95\u0017\u00e3\u0081\u0086(\u0013-\u001c\u0004 \u00b5K\u00f8\u00c6\u00bdG\u00b8>\u00f7\u00cam\u0090\u00f26d\"F\u00b7\u00af\u00a4\u00c9\u00b9\u00ef\u0012\u00c0\u00c6\u0080KE\u00fbz/";
                            var19_6 = "\u00fd\u00c8\u0081)0a7\u0010\"\u009e\u00df\u00dfb=\u00e8\u00dd-\u00f6\u000f\u00f7\u0000\u00e95\u0017\u00e3\u0081\u0086(\u0013-\u001c\u0004 \u00b5K\u00f8\u00c6\u00bdG\u00b8>\u00f7\u00cam\u0090\u00f26d\"F\u00b7\u00af\u00a4\u00c9\u00b9\u00ef\u0012\u00c0\u00c6\u0080KE\u00fbz/".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = AutoTunnel.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            break;                        }
                        case 0:
lbl54:
                        // 1 sources

                        break;                    }
                }
                AutoTunnel.b = var20_3;
                AutoTunnel.e = new String[12];
                AutoTunnel.j = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "\u00f6\u009em\u00ef\u00a8\u0085\f\u00ae\u00cf%\u00ee\u00c2p\ng\u00da\u00f5\u00884\u00f3\u0097\u0086\u0084\u00aa\u0096\u00ba\u00f6\u00d1\u0019\u009b\u00eb\u009c\u00b3\u0018\u0007\u00d9,RJ\u001a";
                var5_15 = "\u00f6\u009em\u00ef\u00a8\u0085\f\u00ae\u00cf%\u00ee\u00c2p\ng\u00da\u00f5\u00884\u00f3\u0097\u0086\u0084\u00aa\u0096\u00ba\u00f6\u00d1\u0019\u009b\u00eb\u009c\u00b3\u0018\u0007\u00d9,RJ\u001a".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) continue;
                    var4_14 = "\u00d3(Gd-\u00b2?\u00a0\u00a7f\u00bb(\u008c,\u00dc@";
                    var5_15 = "\u00d3(Gd-\u00b2?\u00a0\u00a7f\u00bb(\u008c,\u00dc@".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    break;                }
                case 0:
lbl107:
                // 1 sources

                break;            }
        }
        AutoTunnel.g = var6_12;
        AutoTunnel.i = new Integer[7];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x47D9;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoTunnel", exception);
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
            AutoTunnel.e[n2] = AutoTunnel.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoTunnel.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoTunnel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5EAB;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoTunnel", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoTunnel.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoTunnel.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoTunnel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (AutoTunnel.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 12;
            case 2 -> 1;
            case 3 -> 13;
            case 4 -> 22;
            case 5 -> 50;
            case 6 -> 4;
            case 7 -> 7;
            case 8 -> 8;
            case 9 -> 47;
            case 10 -> 46;
            case 11 -> 56;
            case 12 -> 18;
            case 13 -> 19;
            case 14 -> 0;
            case 15 -> 5;
            case 16 -> 43;
            case 17 -> 58;
            case 18 -> 10;
            case 19 -> 52;
            case 20 -> 27;
            case 21 -> 55;
            case 22 -> 2;
            case 23 -> 25;
            case 24 -> 49;
            case 25 -> 61;
            case 26 -> 62;
            case 27 -> 3;
            case 28 -> 21;
            case 29 -> 26;
            case 30 -> 48;
            case 31 -> 34;
            case 32 -> 31;
            case 33 -> 16;
            case 34 -> 39;
            case 35 -> 51;
            case 36 -> 33;
            case 37 -> 59;
            case 38 -> 6;
            case 39 -> 57;
            case 40 -> 63;
            case 41 -> 20;
            case 42 -> 14;
            case 43 -> 30;
            case 44 -> 35;
            case 45 -> 54;
            case 46 -> 44;
            case 47 -> 9;
            case 48 -> 28;
            case 49 -> 23;
            case 50 -> 42;
            case 51 -> 29;
            case 52 -> 32;
            case 53 -> 15;
            case 54 -> 11;
            case 55 -> 53;
            case 56 -> 60;
            case 57 -> 38;
            case 58 -> 36;
            case 59 -> 37;
            case 60 -> 17;
            case 61 -> 41;
            case 62 -> 45;
            default -> 40;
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
        AutoTunnel.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "zAn&\u000f\u0003f[lz\u0015\u0017vX'k\u0012\u0004p\u001dzm\t\u0002|]n&.\u0013aG`f\u001a";
        objectArray[1] = "2sN\r\u001bc9|_Bzm2w[\u0018";
        objectArray[2] = "SG0m|4O]21f _^y b(Y[#mg,LYy\u042e";
        objectArray[3] = "<\u000f\u0004\u001aX\b<\u000f\u0013FT\u0007&D\u0013XT\u0012!5A\u0001\u0004";
        objectArray[4] = "\nC\u0004_x0\u0016Y\u0006\u0003b$\u0006ZM\u0012e7\u0000\u001f\u0010\u0014~1\f_\u0004_O+\u0010\\0\u0014~1\f_\u0004";
        objectArray[5] = "a\u001e)gB\u0004}\u0004+;X\u0010m\u0007`*\\\u0018k\u0002:gY\u001c~\u0000`\u00a4";
        objectArray[6] = "(O\u0016\u001a\u001e\u00014U\u0014F\u0004\u0015$V_W\u0000\u001d\"S\u0005\u001a\u0005\u00197Q_\u012f";
        objectArray[7] = Void.TYPE;
        AutoTunnel.l[7] = "java/lang/Void";
        objectArray[8] = Boolean.TYPE;
        AutoTunnel.l[8] = "java/lang/Boolean";
        objectArray[9] = "gk#d\u001fkld2+wkbk!";
        objectArray[10] = Float.TYPE;
        AutoTunnel.l[10] = "java/lang/Float";
        objectArray[11] = "(ZaaKO4@c=Q[$C(,US\"FraPW7D(\u01df";
        objectArray[12] = "\u0014\\7\u0010\"ka|<\u001f3$\u001cd/\u0018:mt";
        objectArray[13] = "4\u001c]K\u0017r?\u0013L\u0004pp*\u0018LOK";
        objectArray[14] = Integer.TYPE;
        AutoTunnel.l[14] = "java/lang/Integer";
        objectArray[15] = "/\u001a}r&\n3\u0000\u007f.<\u001e#\u00034?;\r%Fi9 \u000b)\u0006}r\u001a\n-\n\u007f.\u0007\u001a4\u001cs23";
        objectArray[16] = "+BKD?c MZ\u000bS`.OXD\u007f";
        objectArray[17] = "tK)v!\u0017hQ+*;\u0003xR`;?\u000b~W:v:\u000fkU`\u03f1";
        objectArray[18] = "P\u0010^\rCq[\u001fOB>iH\u0018F\u000b";
        objectArray[19] = "\u001fG=q\nb\u0003]?-\u0010v\u0013^t<\u0014~\u0015[.q\u0019g\u0019\u001b<:\u0019c\u0005G?q\u0015x\u0014@6:VZ\u001fQ/3\u001dT\u0011A?8\u0017e\t";
        objectArray[20] = ". E#l?2:G\u007fv+\"9\fnq8$|Qhj>(<E#\\%.>Glp\u0019$&Vdp-";
        objectArray[21] = "(,\u001d\u0019St46\u001fEI`$5TTMh\"0\u000e\u0019\u047e";
        objectArray[22] = "E[\u0001\u000e}9YA\u0003Rg-IBHC`>O\u0007\u0013Tf Y\u00075T}%DN3Tf Y";
        objectArray[23] = "a\u0014\u0005\u001000}\u000e\u0007L*$m\rL].,k\b\u0016\u0010#5gH\u0004[#1{\u0014\u0007\u0010/*j\u0013\u000e[l\ba\u0002\u0017R'";
        objectArray[24] = ")= \u0001#l\u0000\u0004<\u001b!0\u001a\u0010,\u0018j!\u001d\u0003*]7'\u0006\u0005&\u001d#l!\u0014;\u0007-,\u0015J";
        objectArray[25] = "Q\u00163>\u000eEQ\u0016$b\u0002JK]$|\u0002_L,q#[";
        objectArray[26] = ")X]<\u001ej)XJ`\u0012e3\u0013J~\u0012p4b\u001b!@;";
        objectArray[27] = "E2O\u0015{>E2XIw1_yXWw$X\b\t\r.g";
        objectArray[28] = "KCfwp#KCq+|,Q\bq5|9Vy k)r";
        objectArray[29] = "\u00103\u0003\u0018).\u00103\u0014D%!\nx\u0014Z%4\r\tD\u0007t";
        objectArray[30] = "{\f.l!y{\f90-vaG9.-cf6k{~\"";
        objectArray[31] = ";\u0011uN6a;\u0011b\u0012:n!Zb\f:{&+3Vn";
        objectArray[32] = "w%}=WJk?\u007faM^{<4pIV}9n=DOqy]\u007fJ]y;i";
        objectArray[33] = "/\u001c\u0013^K\u000b/\u001c\u0004\u0002G\u00045W\u0004\u001cG\u00112&PD\u0010";
        objectArray[34] = ".KBV\u0003w.KU\n\u000fx4\u0000U\u0014\u000fm3q\u0005A['dMZ\u0019\u001dm\u001f\u001c\u0002J";
        objectArray[35] = "uD\u001358{uD\u0004i4to\u000f\u0004w4ah~T\"c'";
        objectArray[36] = "3-3>;Q3-$b7^)f$|7K.\u0017u#o\u001c>$&c%go|w";
        objectArray[37] = "aDxM\u0015zjKi\u0002vw\u007fM";
        objectArray[38] = Double.TYPE;
        AutoTunnel.l[38] = "java/lang/Double";
        objectArray[39] = ".#\u0003E\u0001Y0+\u0019\n\\X6'\u0014I\u0001\u007f00\u0010EB";
        objectArray[40] = "+SA]K<+SV\u0001G31\u0018V\u001fG&6i\u0007G\u0015";
        objectArray[41] = "DXYn73ZPC!j2\\\\Nb7\u0005AUCjz2AK\\";
        objectArray[42] = "+\u0004KvQq5\fQ9\fp3\u0000\\zQG.\tQr\u001cp.\u0017";
        objectArray[43] = "bX6,e\u0014|P,c\u0007\b{M";
        objectArray[44] = "\u0013\u001d";
        objectArray[45] = "\nK\u0005do\u001d\u0016Q\u00078u\t\u0006RL)q\u0001\u0000W\u0016d_";
        objectArray[46] = "|q\u0003K\u0004>|q\u0014\u0017\b1f:\u0014\t\b$aKD\\\\n6w\u001b\u0004\u001a$M'NSY";
        objectArray[47] = "2\u0012O3\u0019\u000b.\bMo\u0003\u001f>\u000b\u0006~\u0007\u00178\u000e\\3\n\u000e4NI~\b\u001b.\u0013Go\u0018P8\u000e\\t\u001f\u0007s)et\u0013\u00173%Fi\u0002\n$";
        objectArray[48] = ">%\u000f\u00006]\"?\r\\,I2<FM(A49\u001c\u0000\u0402";
        objectArray[49] = "{63<'-{6$`+\"a}$~+7f\ft+\u007f}";
        objectArray[50] = ")=1?\u0019%5'3c\u00031%$xr\u00079#!\"?\n /a#e\u0002<5a9s\u00015%;%?;<'63c\">6:\"5)%/#2t\u0019";
        objectArray[51] = "/D,:Wc3^.fMw#]ewI\u007f%X?:Df)\u0018.b@x4EewI\u007f%X?:Lx0C?:``%X?]Kf5B\u001f}F}";
        objectArray[52] = "zo\u001f}\f|zo\b!\u0000s`$\b?\u0000fgUY`T%";
        objectArray[53] = ".\u0019}^QQ.\u0019j\u0002]^4Rj\u001c]K3#?C\n";
        objectArray[54] = "\u0017\u0017pRNY\t\u001fj\u001d)X\u0018\u0004gG\u000f^";
        objectArray[55] = "e\u0006'tz\u0010e\u00060(v\u001f\u007fM06v\nx<bh!A";
        objectArray[56] = "UO\u0019E!\u001bIU\u001b\u0019;\u000fYVP\b<\u001c_\u0013\u000b\u001f:\u0002I\u0013*\u0002>\u000bH";
        objectArray[57] = "\b5\u0004%/o\u0014/\u0006y5{\u0004,Mh1s\u0002)\u0017%<j\u000ei\u0010r.n\u0002*MB\u000fu\u0013&\u0017b2t*&\rj:\u007f\u0015";
        objectArray[58] = "\u001b\u0000\u0016hvW\u0007\u001a\u00144lC\u0017\u0019_%hK\u0011\u001c\u0005hmO\u0004\u001e_\u01eb";
        objectArray[59] = "5c\u0012\u0014\\\u001e)y\u0010HF\n9z[YB\u0002?\u007f\u0001\u0014O\u001b3?\u0000NG\u0007)?\u001aXD\u000e9e\u0006\u0014~\u0007;h\u0010Hg\u0005*d\u0001";
        objectArray[60] = ",\u0014]r\u0004V0\u000e_.\u001eB \r\u0014?\u001aJ&\bNr\u0017S*Hh)\u0005K&\u0014r=\u0015H\u00026s";
        objectArray[61] = "\\H\\<d\u0012@R^`~\u0006PQ\u0015qz\u000eVTO<\u007f\nCV\u0015\u020a";
        objectArray[62] = "\u001bXwb\u000e(\u0007Bu>\u0014<\u0017A>/\u00104\u0011Ddb\u001d-\u001d\u0004e8\u00151\u0007\u0004@ \u001d$\u0011XE8\u00151\u0007";
        objectArray[63] = "c@H\u0013\u0014\b}HR\\y\u0012dQ_\u0000[\tfS";
        objectArray[64] = "S?KQt\u0016M7Q\u001e<\u0016W=IY5\r\u0017\u0018H^9\u0017P1S";
        objectArray[65] = "&.\u0006o}\u0005;;^M<\b#=";
        objectArray[66] = "n\u0010ha\u001fnr\nj=\u0005zb\t!,\u0001rd\f{a\fkhL}*\u0003\u007fd\u0010!\u0006?~o\u0006j=\bi2&";
        objectArray[67] = "~~\u001fp\u00115bd\u001d,\u000b!rgV=\u000f)tb\fp\u00020x\"\u001d(\u0006.e\u007fV,\u0006.ui\np&6tb\f\f\u0006.ui\nm'";
        objectArray[68] = "v\"|V\u0012\u0006v\"k\n\u001e\tlik\u0014\u001e\u001ck\u0018<MGX";
        objectArray[69] = "\u00184Ie!*\u0004.K9;>\u0014-\u0000(<-\u0012h[?:3\u0004hm$?0\u0005\u0013Z\"?,";
        objectArray[70] = "Uy \u001f:[Wd.\u001bBB_}-B.p\u000b>r\u0015y'Jjp\\\"BXn(KB";
        objectArray[71] = "8/&>8\u001a4,/f@\u00100,)8,\"`orb@Le<7#.\u0018!?7f@";
        objectArray[72] = "\u001aX\u0007cf}C\u0002Qs\u0016\u022a#PEmqq\u001cKBw-";
        objectArray[73] = "\u0013{\u0011\u00145M\u0013z\r\u001cSU\u0004v\u0003\u0001?gP2X_SI\u0015m\u0000XlR\u00044Sf*L\u000ei]Y1]W:c\u001f/W\n4\\\u0004>\u000eY\n\u0019\u0017!B\u000fw\u0019\u0016=Ji";
        objectArray[74] = "\u001990\u007f-!@cfo]\u016c 9eo<+@*tp:";
        objectArray[75] = "a\bha}\u001f5\\l3\u0007\u000bl_u=n\u0007UQu-ja6Hs?`^4F+k\u0007";
        objectArray[76] = "\u0016DV\u001e\u0007\u000b\u0016EJ\u0016a\u0018\rX@\u00006OW\b\u001dl\u0018\n\u000bV\u001aS\u0003\u001bR\u0005";
        objectArray[77] = "I\u0013\u001c]|/E\u0010\u0015\u0005\u0004%A\u0010\u0013[h\u0017\u0012UK\u0000\u0004y\u0016\u0015\u001eEe/EV\u001aA\u0004}C\u0015\u0014\u0001y?]R\u0013<";
        objectArray[78] = "O\u007f(93BP\u007f+;S\u000fS]0y/sH'o~7\u001d\u000bdoyS";
        objectArray[79] = "\u0005dbQ\u001f4\\>4Ao\u0092<l _\b8\u0003w'ET";
        objectArray[80] = "9\u0005X\t`nj\u0005\t\u0001a\r|_SR!UiEC\\6\r1DAA&cnZW\tZ0p\\WVe2~\u0004\u00031";
        objectArray[81] = "Z\b&\u0005J:\u001eC{\u000b\u0018\u0003\f^?(Cd\u0000i*\u001dOj\u0018OC\rNl\u0002R#\u001e_s\u00043$\u0014I9\u001bO&\tG=c";
        objectArray[82] = "\u0016\u00079}\u0011\u0011K[ct,\u04c9&W6qMHFD'nK)\u001bF>qK\u0016\u0019Hf%,";
        objectArray[83] = "`\u000f|I{cgT(\u00192\u001b6\b83#g#\u00044-6r2\u0006DO u6\u001c4\u001a+#5\u0014D";
        objectArray[84] = "==\u0011e>Kii\u00157DK>i\u00159\u0003[W0\u00186+Rh2\u0016n\u007f5==\u0011e>Kii\u00157D";
        objectArray[85] = "lb;Gu`ka&VJ\u0247\u0012!$\u000bt1{u0Pt\f-qw\tweye,\tJvcl9Q7vbp17";
        objectArray[86] = "[yr\b(~X9n\u0007\u0013(@ov\u0007r%\\\t3Ro\u007fEkz\u0013cr'4z\f|$\u00186tT(C";
        objectArray[87] = "\b<xMw,^o;IsM_glDb\u001a\f69\u0010\u000et\u000b\u007flYo\"X<h]";
        objectArray[88] = "~\u0000\u000f>Hy=C\u000bwNH\u02c1<UuO' \u0003W{\u0017sG";
        objectArray[89] = "\nuK\u0017\u0001o_~\u001eGa:\u0003oA\u0011\r\bW*\u0018Nab\u001eqN\u0011^`\u0010)\u001av";
        objectArray[90] = "\u001ezZ\u0014- Jc\u000eH@\u000fbB\":\u0004I\u001ezZ\u0014- Jc\u000eH";
        objectArray[91] = "w\r]AE6m\r\u0013[.\u03b3\u0007\u0013\u0013\u001a\u0014kiR\u0018XP\r`\u001b\f\u0019Vqb\u0006\u0002\u001d.";
        objectArray[92] = "\u001aYsfD\u001dC\u0003%v4\u04a3#U%(RM\u0013EsbL";
        objectArray[93] = "m;\u001c+_K5}\u001f7=\u001eb|C\"Q,5>\u0019|\u0001{kmS+W\u0000lp\u001au=\u001aeoB$]\ttpDE\u0002\u00143>\u001e,V\u0000h>#";
        objectArray[94] = "Q\u000f\u0002z|\u0015\u0019Y\nyx,\b[HB\u007fV\t@TddE\fsUzePh\u000fC`wKW\rM8#,";
        objectArray[95] = "F\u0001s\"*v\u0011K(t\u0017(A\u001d+t@\u007f\u001bL\u007f\u0018q7\u001cJr(&}G\u001c";
        objectArray[96] = "r&fhkQ&beh.?.svvpS\u001c'2/*\u0004K'2ziC%svyi\u0006K";
        objectArray[97] = "(\u00079y`\u001bpA:e\u0002N'@fpn|p\u0002</>+)\u0006ls`\u001a%Qo(\u0002";
        objectArray[98] = "'NBLtQ`\u000e]Jq-x\u001aKRH\u0014\"\u000b\u0007L*]c\u0007\n.";
        objectArray[99] = "o|]b]_|mBd<ZcjRdPh7.\n3\u0000?o|]b]_|mBd<";
        objectArray[100] = "ne@\u0002%\\7?\u0016\u0012U\u0497Wm\u0002\f2Phv\u0005\u0016n";
        objectArray[101] = "$Y*\u0013%}z\u000f>\u0001Ex&\f4\u000b9o188\f9c-\f.p*y9\t*K%z\"\u001cUM*{,^(\u000f4<+c";
        objectArray[102] = "ny\b\u001cY9n!WP]T8*OwX(>;RJY\u0011>!ZBR.W~\bHV:n:C\u0015XhW";
        objectArray[103] = "\u001decp5\u001bZ%|v0gD5aTd\u0017X\\'bk\bCc%l3\\$";
        objectArray[104] = ".(Uf$\u0015wr\u0003vT\u0514\u0017$\u0003(2E'4Ub,";
        objectArray[105] = "C\u0005hr\u0005MC\u0004tzc^X\u0019~l4\t\u0002I\"\u0000\u001aL^\u0017$?\u0001]\u0007D";
        objectArray[106] = "K=Kw+m\u0015o\u001dcp\t\u001e.Ns\u0006n\u0002TFf#h\u00134Uw<nriWn#nMkY6w\tO$Ec+6M*\u001d7L8\b-Wp\"g\u0016;\u001f\fqf\u000b3\u001aq3xL4'";
        objectArray[107] = "iUTHwil\u0015AD$\n\n)v(q;>\u0004\u0005Kt{+\bV";
        objectArray[108] = "&\nA2\u0001mu\n\u0010:\u0000\u000ee\\ZgG\u000e\"^Xm\u0006s`@\u001fj;";
        objectArray[109] = "\u007fQe\b,W&\u000b3\u0018\\\u021fF\ta\u0017d\u0006%ZaFl\u0007";
        objectArray[110] = "xE\"\td@-Nt\nl0$B0\u0006z\\\u0016\u0015vW%\u000bA\u0012#\u001fz\r<P=X}0";
        objectArray[111] = "/M]P`n\u007f_J\u0004\u000b7\"QZ\bg\u0005\u007f\u0016\u0000W\u000b3%B[\u000ek 4]]oiipCX_1/s_:";
        objectArray[112] = ";\b!BiD=\u0010`\u000b\u0018_%\u001c:W\u0018\u001a-]b\u0006qN9\u0006b;)_;\u0011 UvA-Y\\";
        objectArray[113] = "u{xs\u007f+fjgu\u001e.ymwur\u001c-)/,/K%knbb%zux*\u001eznhgnp%p~/\u0012/1mak|p/{)\u0017st$upw`e;s\u0011";
        objectArray[114] = "\u0017W;zk>N\rmj\u001b\u0238.Wnjz4ND\u007fu|U\u0013Ffj|j\u0011H>>\u001b";
        objectArray[115] = "{_D\u001dN\u0011x\rIUr\u001d,RI@5\rE\t[\u0011L^,]OJLc{_D\u001dN\u0011x\rIUr";
        objectArray[116] = "]tHN\u001bx\u0000(\u0012G&\u02f8muO\u0011V#\r<\\UA@";
        objectArray[117] = "[rXOD\u0019\u000e1SJ\u001b|\u0167L\n\u001eM\u0013\u0000)_]F\u0016_";
        objectArray[118] = "/\u0007.'EM5\u0007`=.\u0196_\bx*O\u0017?\u001bi5Ivb\u0019p*II`\u0017(~.";
        objectArray[119] = "\u0001L\u0005cmhX\u0016Ss\u001d\u03f78DGmzd\u0007_@w&";
        objectArray[120] = "Y;f\":W\u001b<o~B^D8:.)I# `}>QMc#}95\u001a`\"\u007f WS!.rB";
        objectArray[121] = "l[@A\b\u001a2\t\u0016US~?_C[\t~lXBU\u0016\u000e9S\u0014V\u001e~h]U]R\u0003*C\u0012Zo";
        objectArray[122] = "0\u0002M)9v3BQ&\u0002\" \u001e5v>7p\u0010W?\u007f;}r\b?`$+M\n18pL";
        objectArray[123] = "AP{\f$,\u0018\n-\u001cT\u046axM4\u000b2|ENt\u0017=G";
        objectArray[124] = "\\,GI\u0006'\u0005v\u0011Yv%ew\u001dLI<\u0005}\t\f\u001fL_(\u0002\t\u0006,U<B_v";
        objectArray[125] = "\u0002b'\u001aA<\u0000\u007f)\u001e9%\bf*GU\u0017\\%u\u0010\u0001@\\\"&^E.\bf%^\u0000@";
        objectArray[126] = "+%coj\u0003r\u007f5\u007f\u001a\u03f7\u0012-!a}\u000f-6&{!";
        objectArray[127] = "\u001am\u001e\u0004\u001e.B+\u001d\u0018|{\u0015*A\r\u0010IBh\u001bSA\u001eE&C\u0005\u001b!G(\u001bQ|";
        objectArray[128] = "Iw$\u0004K\u0019\u0019e3P @Dk#\\Lr\u0013-x\u0007\u001f%H},ZAE[l3\\ \u0018Yu,\\\u001f\u001aW-x;";
        objectArray[129] = "\u0018{C#\u007fOMp\u0015 w?D|Q,aSv+\u0017}>\u000e!,B5a\u0002\\n\\rf?";
        objectArray[130] = "\u0012t\u000308TJ2\u0000,Z\u0001\u001d3\\963Jq\u0006gjd\u0014\"L00\u001f\u0013?\u0005nZ\u0005\u001a ]?:\u0016\u000b?[^>\u0002\u001a.\\nk\tO~<";
        objectArray[131] = ")*5r8\u0015z(3{DUG9un.\u001cw5pw*y+o*a!I'j3eD";
        objectArray[132] = "*as/kmgyt-\u0011\u025b\u0016!$$v)kc:cq\u0014";
        objectArray[133] = "?xa)_9z}m\"\u001eEi*,\u001a\u0005={;Pb^t~#i*\b|}'P";
        objectArray[134] = "z8=~(B&f:?#\"&m=$~N\u0014:p~$\"~o8#$_<q\u007f$\u0019";
        objectArray[135] = "^9W\",\u0013[3]?ic\u001b(Q8j\u001b\u000e(U8z\u0012gk\t0q\\\u0004nI%}\u000fgcB'a\u001f\t<\\1)c^cV>.\u0000[#C2}c";
        objectArray[136] = "r`\u001f\"\u001f++:I2o\u02e5K`J2\u000e!+s[-\b";
        objectArray[137] = "O7\nUC<Jw\u001fY\u0010_=W-s|fGh\u0004\n\u001fc\u0007}\bY";
        objectArray[138] = "\u000f3+P*_\u00030\"\bRU\u00070$V>gPpy\bo0\u000b&+P3P\u001874VR";
        objectArray[139] = "\u001e\u001a1iW|@Hg}\f\u0018J\u00151\u0012\rw^\u0014`oOi\u0019\u0013]";
        objectArray[140] = "Z\u0016\u001c\b\u00009I\u0007\u0003\u000ea4B\u0001\u001a\r\u001aY\u0002@\u000fU\u0003;K\u0001\u0003XadK\u001e\u001c\u000e^fEFHi";
        objectArray[141] = "i\u001fc\u001d\u001b :FuH'51DlA`%X\u0011kUW76NuC\u001fKi\u001fc\u001d\u001b :FuH'";
        objectArray[142] = "&a*\u007fb?\u007f;|o\u0012\u03cd\u001fa\u007fos5\u007frnpu";
        objectArray[143] = "w:0.~\u0013d}uOo\u001d`\u0018&+}\u001d\u001c\u007fs3<\u0012~62?1p";
        objectArray[144] = "\u000eu@[~[LrI\u0007\u0006U\u0015i\u0004[`R\b\u0012\u0002]>X\fp@Z7\u0004t";
        objectArray[145] = "nM\u000027e<\u0013\u0003=\f1l\u001d\u0000![f2N]M5gqJU-i9v\u000b^";
        objectArray[146] = "LUG\u0005iJ\u001e\u000bD\nR\u001eN\u0005G\u0016\u0005I\u0011X\u001cz2\u0010HWHFb\u0002_\u0003";
        objectArray[147] = "\u0013!\u0010=^\u007f\u0010a\f2e#\u0013<\u00122\u0019%\u0015QQb\u001c S-\u0016\"\u0003&VQ";
        objectArray[148] = "1oSG%\u0015=lZ\u001f]\u001f9l\\A1-k+\u0005\u0016lz.aNT;\u0007.`R\\]";
        objectArray[149] = "V5\u000b.AyP-Jg0vK;\u0011-0aS;\u0015i\u000fzBbFWIdH?HhRu\u0011lv";
        objectArray[150] = "\u0014~CM-o\u0013%\u0017\u001dd\u0017By\u0007(qqAy\u0001\u001ff\u0017\u0014}\u0017\t{sJ/A\u001d \u0017";
        objectArray[151] = "%\u001e\u0011\"E?%\u001f\r*#,>\u0002\u0007<t{dRYPZ>8\f]oA/a_";
        objectArray[152] = "Q\u0004\t0H\u0015Q\u0005\u00158.\rF\t\u001b%B?\u0012MA{.\u0011W\u0012\u0018|\u0011\nFKKBT\u0019Y\u0007\u001d?T\u0018E\u000f{";
        objectArray[153] = "\u00135h-\u0013\u0014\u000110:s\u001f\n318$HPeoT\u000b\u001aV'51\u0019\u001e\u000e0";
        objectArray[154] = "B#iIi\u0002\u001by?Y\u0019\u0002{yiRc\u0015C!kX&";
        objectArray[155] = "# l/;\u001a `p \u0000\\#*y e'%7,(xEg0%t\u0000";
        objectArray[156] = "7f4\u001e>%t%0W8\u0014\u02a6Zj\u0019</kk)Z8fm";
        objectArray[157] = "H\f\u0004<\u001b`\fGY2IY\fO\r<\t4+P\u001d<\t8\u0016Qa4\u001f6\u0010V\u0001'\u000e)\u00167\\:\f>LJ\u001e$K9q";
        objectArray[158] = ">\u0005\fwzHs\u001d\u000bu\u0000\u023e\u0002IN|pMl\u0016Pj813\u0002Mu|_l\u001c[=\u0000\fm\u0001S8}NsFT\u0005";
        objectArray[159] = " <0,?\u0013 =,$Y\u000b71\"959cu{oY\u0014+?08$\u0014*#8^#\u001f(?$##\u001e47B";
        objectArray[160] = "8or\"B\u0007;=\u007fj~\u001bbakn \u001cb{o\u0012A\u001a:8?{\u0015\u000ea8\u0002";
        objectArray[161] = "^lI\u0012\u0004|WbJ\u0016ciA\u007fj\u0017\u001b{P\u0003Y\u0018\u000eaC:\u0015N\u000ee,";
        objectArray[162] = ">8]\tG\u0017lf^\u0006|C<h]\u001a+\u0014b?\u0005v\u0019R2dA\u0019\u0015Q;<";
        objectArray[163] = ")\u0004dO)\u0012/\u001c%\u0006X\u001a:\u0016\u0019O$\u00143S&T5M`m`J?\u0010nR{[fCP";
        objectArray[164] = "\u0019P\u0006\u0004(lJ\t\u0010Q\u0014fN\u0013*\\pzEoEOmwT\u0001\u001aQ{?(";
        objectArray[165] = "_*\"3r+\\j><IwX\u0017?-5g#g*7&q\u001ce$or\u0016";
        objectArray[166] = "5YRoi5xAUm\u0013\u0391\t\u0019\u0005dtqt[\u001b#sL";
        objectArray[167] = "(F,L\u0019\u0002|_x\u0010t\u0006jYxO\u000fk*\u0018m\u0017\u0016\tcYa\u001atVcF~LKTm\u001e*+";
        objectArray[168] = "[%+~@;I!si 0B#rkwg\u0018u-\u0007X5\u001e7vbJ1F ";
        objectArray[169] = "\u000b\u000f\u0017=(\u001dGY\u00179GJ\u001e\u001c\u00053=Hy[\n8(CFY\u0004`|$\u000b\u000f\u0017=(\u001dGY\u00179G";
        objectArray[170] = "e0d\u0018Hh0so\u001d\u0017\r\u0507\u000e2\u0007Hb;10\t\u00106\\";
        objectArray[171] = "U\u001eJi\u0006e\fD\u001cyv\u03d7l\u0003\u0005n\u00105Q\u0000Er\u001f";
        objectArray[172] = "FgT\u0001a\u0019\\g\u001a\u001b\n\u04956h\u0002\fkCV{\u0013\u0013m\"\u000f1\u0004\u001dvL[u\u0007\u001d3\"Lx\u001a\u0011l_Ly\u0006\u0019\n";
        objectArray[173] = "pe,8F\u0000-9v1{\u01c5@dx>\u0018\u0005x9$d\u0011";
        objectArray[174] = "6r/\u001e\u001d\u000132:\u0012Nb`.=$m(\u000fr;\u0007R\u001ea-%\u0011\u001ab";
        objectArray[175] = "`-=0\u001d%pw*`\u007f\u0011\u000b|hk\u0015);pmr\u0011Lg*7d\u001a|k/.`\u007f";
        objectArray[176] = "\u00042J})R]h\u001cmY\u0226=b\u000f{)ES=\u0011ma9@#M:>C\r2I~Y";
        objectArray[177] = "\r\u0005Wh&TQ[P)-4QPW2pXc\u0007\u001aj-4UWD3vTFF[5\u0017\r\fQU.yYHRUk\u0017\tD_D5(\u000bJ\u0007\u0010R";
        objectArray[178] = "gU+1xRkV\"i\u0000XoV$7lj8\u0011\u007fi0={V#3>\u0002`Gz`\u0000";
        objectArray[179] = "\u0001R<e\u0006%\u001bVzva%\u001e@`c6r@\u00109>a5\u0000\u0015nh\u000f/\u0004S}";
        objectArray[180] = "`\"=o\u0005C`p+}4%K\u0017\u0002H4\u0016c6-5\r\u00161 ?";
        objectArray[181] = "}\r]|\u00109)\u0014\t }\u001a\u000f5!G:\u0016\u000bo[y@7+\u0006\u000f`\u0014k";
        objectArray[182] = "\u0019\u0005Q\u001d9,@_\u0007\rI\u0571 \t\u0007S/|\u0010\u0019Q\u00191";
        objectArray[183] = "J\"!e\u00011F!(=y;B!.c\u0015\t\u0014cr9E^\u00102r:D7D&):y";
        objectArray[184] = "a\u001dv\u0017\u0006*h\u00127\ny\u01a0\f]<\u001a\u0016|3_2BB";
        objectArray[185] = "q92d)ih.*wJnh5$m'Dg/(s.fr&\u001do'pP&(r-u\u000et,2t2g 8it\u000f1$\u007f0wfe0$0Ju\u007f91h7u~%9\u000e";
        objectArray[186] = "vj0C>\u0003tw>GF\u001a|n=\u001e*((-bFy\u007fpx2\u0018'\u001fci-\u001eF";
        objectArray[187] = " ^tX}Wy\u0004\"H\r\u00f4\u0019R\"\u0016k\u0007)Bt\\u";
        objectArray[188] = "u\u0017V;aB1\u001c\u001e&))'@\u000b9qS-A\u0001A!\u0019!\\\u0010=\u007fS-_\u0004A!\u0019t]\u0017*e\u0012<@_A";
        objectArray[189] = "\u0001k\u0005A'\u000f_9SU|kCo\u0015~!\rU]\bV<\u000b8=\u0006\u0006~VQi\u0012]~k\u0005m\u0010]}\u0016GsWZ@";
        objectArray[190] = "\u0000VX.\u0001\u0017\u0017\b\u001b{a\u001b\u000ef\u0004y\u0005\u0001^\\V'\u0006\u000e";
        Object[] objectArray2 = objectArray;
        objectArray[191] = "\u0018\u0002L:Q&\u001bBP5j`\u0003\bH\\S+\\\bM7\u0017 \u0014\u0015\u0005\\Wt\u001d\u0015\t!\u0015jZ\u00124";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoTunnel.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoTunnel.k[n] = clazz = Class.forName(AutoTunnel.l[n]);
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
        Field field = AutoTunnel.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoTunnel.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoTunnel.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = AutoTunnel.l[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoTunnel.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoTunnel.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoTunnel.o(clazz3, string2, clazz2)) != null) {
                    AutoTunnel.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoTunnel.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoTunnel.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoTunnel.D(115126846536141L, 0L);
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
        Method method = AutoTunnel.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoTunnel.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoTunnel.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = AutoTunnel.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoTunnel.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoTunnel.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoTunnel.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoTunnel.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoTunnel.D(115126846536141L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoTunnel.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoTunnel.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoTunnel.D(115126846536141L, 0L);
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
            if (c == 'H' || c == 'd' || c == '\u00c4' || c == '\u00dc') {
                field = AutoTunnel.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoTunnel.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoTunnel.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoTunnel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTunnel.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTunnel.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoTunnel.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


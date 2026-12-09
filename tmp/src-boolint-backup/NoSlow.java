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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2386;
import net.minecraft.class_243;
import net.minecraft.class_2560;
import net.minecraft.class_2846;
import net.minecraft.class_3532;
import net.minecraft.class_3830;
import net.minecraft.class_5635;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$309;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.events.game.EventImpl;
import org.rusherhack.client.impl.events.game.EventImpl11;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class NoSlow
extends ToggleableModule {
    private final BooleanSetting field469;
    private final BooleanSetting method20;
    public boolean field197;
    private final BooleanSetting string87;
    public static NoSlow invoke135;
    private final BooleanSetting string110;
    private final EnumSetting<Rusherhack$309> field189;
    private final BooleanSetting field537;
    private final BooleanSetting field203;
    private final BooleanSetting field98;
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
    public void onDisable() {
        long l = a ^ 0x65364E000F26L;
        this.field197 = (3 ^ 3) != 0;
    }

    @Subscribe
    private void string78(EventMove object) {
        Object object2;
        long l;
        block20: {
            block21: {
                Setting[] settingArray;
                block22: {
                    block18: {
                        boolean bl;
                        block19: {
                            block17: {
                                l = a ^ 0x55F6B42A11D0L;
                                settingArray = ElytraFly.field22();
                                NoSlow module_CC6D98 = iterator;
                                Iterator<class_2338> iterator = object;
                                object = module_CC6D98;
                                try {
                                    try {
                                        bl = (Boolean)((NoSlow)object).string110.getValue();
                                        if (settingArray == null) break block17;
                                        if (bl) {
                                        }
                                        break block18;
                                    }
                                    catch (class_151 class_1512) {
                                        throw NoSlow.a(class_1512);
                                    }
                                    bl = (Boolean)((NoSlow)object).field203.getValue();
                                }
                                catch (class_151 class_1513) {
                                    throw NoSlow.a(class_1513);
                                }
                            }
                            try {
                                if (settingArray == null) break block19;
                                if (bl) {
                                }
                                break block18;
                            }
                            catch (class_151 class_1514) {
                                throw NoSlow.a(class_1514);
                            }
                            bl = PlayerUtils.isStuck();
                        }
                        if (bl) break block22;
                    }
                    return;
                }
                try {
                    try {
                        NoSlow.e("T", (Object)NoSlow.e("\u00c1", (Object)Globals.mc, (long)-2831548407833475758L, (long)l), null, (Object)class_243.field_1353, (long)-2829236504775121322L, (long)l);
                        object2 = object;
                        if (settingArray == null) break block20;
                        if (((NoSlow)object2).field189.getValue() == Rusherhack$309.GRIM) break block21;
                    }
                    catch (class_151 class_1515) {
                        throw NoSlow.a(class_1515);
                    }
                    return;
                }
                catch (class_151 class_1516) {
                    throw NoSlow.a(class_1516);
                }
            }
            object2 = object;
        }
        Iterator<class_2338> iterator = iterator = ((NoSlow)object2).string146().iterator();
        while (true) {
            if (!iterator.hasNext()) break;
            class_2338 class_23382 = iterator.next();
            NoSlow.e("\u00c1", (Object)NoSlow.e("\u00c1", (Object)Globals.mc, (long)-2831548407833475758L, (long)l), (long)-2831926663894485250L, (long)l).addSubSettings(new class_2846(class_2846.class_2847.field_12973, class_23382, class_2350.field_11033));
            iterator = iterator;
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-100)
    private void field131(EventInputTick var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [35[DOLOOP]], but top level block is 7[TRYBLOCK]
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

    @Subscribe
    private void field34(EventImpl object) {
        block16: {
            Object object2;
            block17: {
                boolean bl;
                block15: {
                    Setting[] settingArray;
                    block13: {
                        block14: {
                            long l = a ^ 0x356CB7632C92L;
                            settingArray = ElytraFly.field22();
                            NoSlow module_CC6D98 = object3;
                            Object object3 = object;
                            object = module_CC6D98;
                            try {
                                bl = (Boolean)((NoSlow)object).string110.getValue();
                                if (settingArray == null) break block13;
                                if (bl) break block14;
                            }
                            catch (class_151 class_1512) {
                                throw NoSlow.a(class_1512);
                            }
                            return;
                        }
                        bl = (Boolean)((NoSlow)object).method20.getValue();
                    }
                    try {
                        try {
                            try {
                                if (settingArray == null) break block15;
                                if (!bl) break block16;
                            }
                            catch (class_151 class_1513) {
                                throw NoSlow.a(class_1513);
                            }
                            object2 = object3;
                            if (settingArray != null) {
                            }
                            break block17;
                        }
                        catch (class_151 class_1514) {
                            throw NoSlow.a(class_1514);
                        }
                        bl = ((EventImpl)object2).string127().equals(class_2246.field_10114);
                    }
                    catch (class_151 class_1515) {
                        throw NoSlow.a(class_1515);
                    }
                }
                if (!bl) break block16;
                object2 = object3;
            }
            ((EventImpl)object2).field185(1.0f);
        }
    }

    public boolean field172() {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0x48BC30B4A724L;
                Setting[] settingArray = ElytraFly.field22();
                try {
                    try {
                        try {
                            try {
                                bl = this.isToggled();
                                if (settingArray == null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw NoSlow.a(class_1512);
                            }
                            bl = this.field197;
                            if (settingArray == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw NoSlow.a(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw NoSlow.a(class_1514);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1515) {
                    throw NoSlow.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void field282(EventImpl11 object) {
        int n;
        int n2;
        Object object2;
        block50: {
            block51: {
                Setting[] settingArray;
                block48: {
                    block49: {
                        int n3;
                        block45: {
                            block46: {
                                block43: {
                                    block44: {
                                        long l = a ^ 0x15CFB411C5A4L;
                                        settingArray = ElytraFly.field22();
                                        NoSlow module_CC6D98 = object2;
                                        object2 = object;
                                        object = module_CC6D98;
                                        try {
                                            n3 = (((Boolean)((NoSlow)object).string110.getValue()).booleanValue()) ? 1 : 0;
                                            if (settingArray == null) break block43;
                                            if (n3 != 0) break block44;
                                        }
                                        catch (class_151 class_1512) {
                                            throw NoSlow.a(class_1512);
                                        }
                                        return;
                                    }
                                    n3 = (((Boolean)((NoSlow)object).field469.getValue()).booleanValue()) ? 1 : 0;
                                }
                                try {
                                    block47: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (settingArray == null) break block45;
                                                                            if (n3 != 0) {
                                                                            }
                                                                            break block46;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw NoSlow.a(class_1513);
                                                                        }
                                                                        n3 = (((EventImpl11)object2).field270() instanceof class_2386) ? 1 : 0;
                                                                        if (settingArray == null) break block45;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw NoSlow.a(class_1514);
                                                                    }
                                                                    if (n3 == 0) {
                                                                    }
                                                                    break block47;
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw NoSlow.a(class_1515);
                                                                }
                                                                n3 = (((EventImpl11)object2).field270().equals(class_2246.field_10225)) ? 1 : 0;
                                                                if (settingArray == null) break block45;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw NoSlow.a(class_1516);
                                                            }
                                                            if (n3 == 0) {
                                                            }
                                                            break block47;
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw NoSlow.a(class_1517);
                                                        }
                                                        n3 = ((EventImpl11)object2).field270().equals(class_2246.field_10110) ? 1 : 0;
                                                        if (settingArray == null) break block45;
                                                    }
                                                    catch (class_151 class_1518) {
                                                        throw NoSlow.a(class_1518);
                                                    }
                                                    if (n3 == 0) {
                                                    }
                                                    break block47;
                                                }
                                                catch (class_151 class_1519) {
                                                    throw NoSlow.a(class_1519);
                                                }
                                                n3 = ((EventImpl11)object2).field270().equals(class_2246.field_10384) ? 1 : 0;
                                                if (settingArray == null) break block45;
                                            }
                                            catch (class_151 class_15110) {
                                                throw NoSlow.a(class_15110);
                                            }
                                            if (n3 == 0) break block46;
                                        }
                                        catch (class_151 class_15111) {
                                            throw NoSlow.a(class_15111);
                                        }
                                    }
                                    n3 = 1;
                                    break block45;
                                }
                                catch (class_151 class_15112) {
                                    throw NoSlow.a(class_15112);
                                }
                            }
                            n3 = 0;
                        }
                        n2 = n3;
                        try {
                            try {
                                n = n2;
                                if (settingArray == null) break block48;
                                if (n != 0) {
                                }
                                break block49;
                            }
                            catch (class_151 class_15113) {
                                throw NoSlow.a(class_15113);
                            }
                            ((EventImpl11)object2).field83(0.6f);
                            return;
                        }
                        catch (class_151 class_15114) {
                            throw NoSlow.a(class_15114);
                        }
                    }
                    n = (((Boolean)((NoSlow)object).string87.getValue()).booleanValue()) ? 1 : 0;
                }
                try {
                    try {
                        try {
                            try {
                                if (settingArray == null) break block50;
                                if (n != 0) {
                                }
                                break block51;
                            }
                            catch (class_151 class_15115) {
                                throw NoSlow.a(class_15115);
                            }
                            n = (((EventImpl11)object2).field270().equals(class_2246.field_10030)) ? 1 : 0;
                            if (settingArray == null) break block50;
                        }
                        catch (class_151 class_15116) {
                            throw NoSlow.a(class_15116);
                        }
                        if (n == 0) break block51;
                    }
                    catch (class_151 class_15117) {
                        throw NoSlow.a(class_15117);
                    }
                    n = 3 & 5;
                    break block50;
                }
                catch (class_151 class_15118) {
                    throw NoSlow.a(class_15118);
                }
            }
            n = 0;
        }
        n2 = n;
        try {
            if (n2 != 0) {
                ((EventImpl11)object2).field83(0.6f);
            }
        }
        catch (class_151 class_15119) {
            throw NoSlow.a(class_15119);
        }
    }

    public NoSlow() {
        super("NoSlow", "Removes item slow down", ModuleCategory.MOVEMENT);
        long l = a ^ 0x7410CF119853L;
        NoSlow module_CC6D98 = this;
        long unused0 = 0x44B06AAB6DA5C0B8L ^ l;
        long unused1 = 0x28AD0C26222A51E9L ^ l;
        NoSlow module_CC6D982 = this;
        long unused2 = 0x1A7CD87587467382L ^ l;
        module_CC6D98.field189 = new EnumSetting<Rusherhack$309>("Mode", Rusherhack$309.NEW_GRIM);
        NoSlow module_CC6D983 = this;
        long unused3 = 0x2965571F22BCF481L ^ l;
        module_CC6D982.field537 = new BooleanSetting("Items", (4 ^ 5) != 0);
        NoSlow module_CC6D984 = this;
        long unused4 = 0xD101F2C1B17744BL ^ l;
        module_CC6D98.string110 = new BooleanSetting("Blocks", 3 >> 1);
        NoSlow module_CC6D985 = this;
        long unused5 = 0x560DA3F90DFBA131L ^ l;
        module_CC6D98.field469 = new BooleanSetting("Ice", (3 & 4) != 0);
        NoSlow module_CC6D986 = this;
        long unused6 = 0x5113A42C7BCF3CA1L ^ l;
        module_CC6D98.field203 = new BooleanSetting("Webs", 3 >> 1);
        NoSlow module_CC6D987 = this;
        long unused7 = 0x22D4F13FC88F6EB9L ^ l;
        module_CC6D98.method20 = new BooleanSetting("SoulSand", (2 & 5) != 0);
        NoSlow module_CC6D988 = this;
        long unused8 = 0x370500C88882F17AL ^ l;
        module_CC6D98.string87 = new BooleanSetting("SlimeBlocks", 3 >> 2);
        NoSlow module_CC6D989 = this;
        long unused9 = 0x3175A4DA56DEBAE7L ^ l;
        module_CC6D98.field98 = new BooleanSetting("Sneak", (3 & 4) != 0);
        invoke135 = module_CC6D98;
        Setting[] settingArray = new Setting[4];
        settingArray[3 & 4] = this.field469;
        settingArray[5 >> 2] = this.field203;
        settingArray[2] = this.method20;
        settingArray[3] = this.string87;
        module_CC6D98.string110.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[3 & 4] = this.field189;
        settingArray2[3 >> 1] = this.field537;
        settingArray2[2] = this.string110;
        settingArray2[3] = this.field98;
        this.registerSettings(settingArray2);
    }

    private List<class_2338> string146() {
        long l = a ^ 0x5B81D23F4994L;
        NoSlow module_CC6D98 = iterator;
        ArrayList<class_2338> arrayList = new ArrayList<class_2338>();
        Setting[] settingArray = ElytraFly.field22();
        Iterator<class_2338> iterator = Globals.mc.field_1724.method_5829();
        iterator = class_2338.method_10094(class_3532.method_15357(((class_238)((Object)iterator)).field_1323 - 1.0), class_3532.method_15357(((class_238)((Object)iterator)).field_1322 - 1.0), class_3532.method_15357(((class_238)((Object)iterator)).field_1321 - 1.0), class_3532.method_15357(((class_238)((Object)iterator)).field_1320 + 1.0), class_3532.method_15357(((class_238)((Object)iterator)).field_1325 + 1.0), class_3532.method_15357(((class_238)((Object)iterator)).field_1324 + 1.0)).iterator();
        block18: while (true) {
            Iterator<class_2338> iterator2 = iterator;
            while (true) {
                block25: {
                    boolean bl;
                    class_2338 class_23382;
                    block26: {
                        int n;
                        block22: {
                            block23: {
                                if (!iterator2.hasNext()) break block18;
                                class_23382 = iterator.next();
                                try {
                                    try {
                                        n = (Globals.mc.field_1724.method_5829().method_994(new class_238(class_23382))) ? 1 : 0;
                                        if (settingArray == null) break block22;
                                        if (n != 0) break block23;
                                    }
                                    catch (class_151 class_1512) {
                                        throw NoSlow.a(class_1512);
                                    }
                                    iterator2 = iterator;
                                }
                                catch (class_151 class_1513) {
                                    throw NoSlow.a(class_1513);
                                }
                            }
                            n = class_23382.method_10264();
                        }
                        int n2 = WorldUtils.getMaxY();
                        do {
                            if (n > n2) continue block18;
                            n = class_23382.method_10264();
                            n2 = WorldUtils.getMinY();
                        } while (settingArray == null);
                        try {
                            if (n < n2) {
                                iterator2 = iterator;
                            }
                        }
                        catch (class_151 class_1514) {
                            throw NoSlow.a(class_1514);
                        }
                        class_2248 class_22482 = Globals.mc.field_1687.method_8320(class_23382).method_26204();
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = class_22482 instanceof class_5635;
                                                if (settingArray == null) break block25;
                                                if (bl) break block26;
                                            }
                                            catch (class_151 class_1515) {
                                                throw NoSlow.a(class_1515);
                                            }
                                            bl = class_22482 instanceof class_3830;
                                            if (settingArray == null) break block25;
                                        }
                                        catch (class_151 class_1516) {
                                            throw NoSlow.a(class_1516);
                                        }
                                        if (bl) break block26;
                                    }
                                    catch (class_151 class_1517) {
                                        throw NoSlow.a(class_1517);
                                    }
                                    bl = class_22482 instanceof class_2560;
                                    if (settingArray == null) break block25;
                                }
                                catch (class_151 class_1518) {
                                    throw NoSlow.a(class_1518);
                                }
                                if (bl) break block26;
                            }
                            catch (class_151 class_1519) {
                                throw NoSlow.a(class_1519);
                            }
                            iterator2 = iterator;
                        }
                        catch (class_151 class_15110) {
                            throw NoSlow.a(class_15110);
                        }
                    }
                    bl = arrayList.add(class_23382.method_10062());
                }
                iterator2 = iterator;
            }
            break;
        }
        return arrayList;
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x428A5BCAE914L;
        return this.field189.getDisplayValue();
    }

    public boolean field277() {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0x54CD3541EE0L;
                Setting[] settingArray = ElytraFly.field22();
                try {
                    try {
                        try {
                            try {
                                bl = this.isToggled();
                                if (settingArray == null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw NoSlow.a(class_1512);
                            }
                            bl = (Boolean)this.field98.getValue();
                            if (settingArray == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw NoSlow.a(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw NoSlow.a(class_1514);
                    }
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_1515) {
                    throw NoSlow.a(class_1515);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x57C8;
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
                throw new RuntimeException("org/rusherhack/client/impl/NoSlow", exception);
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
            NoSlow.c[n2] = NoSlow.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NoSlow.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NoSlow" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A2D;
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
                throw new RuntimeException("org/rusherhack/client/impl/NoSlow", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NoSlow.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = NoSlow.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NoSlow" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 35;
            case 1 -> 8;
            case 2 -> 56;
            case 3 -> 37;
            case 4 -> 59;
            case 5 -> 13;
            case 6 -> 22;
            case 7 -> 52;
            case 8 -> 0;
            case 9 -> 1;
            case 10 -> 57;
            case 11 -> 55;
            case 12 -> 11;
            case 13 -> 21;
            case 14 -> 51;
            case 15 -> 54;
            case 16 -> 42;
            case 17 -> 60;
            case 18 -> 38;
            case 19 -> 63;
            case 20 -> 36;
            case 21 -> 26;
            case 22 -> 2;
            case 23 -> 29;
            case 24 -> 24;
            case 25 -> 45;
            case 26 -> 47;
            case 27 -> 12;
            case 28 -> 41;
            case 29 -> 62;
            case 30 -> 50;
            case 31 -> 34;
            case 32 -> 7;
            case 33 -> 18;
            case 34 -> 30;
            case 35 -> 3;
            case 36 -> 49;
            case 37 -> 17;
            case 38 -> 15;
            case 39 -> 4;
            case 40 -> 44;
            case 41 -> 39;
            case 42 -> 6;
            case 43 -> 48;
            case 44 -> 31;
            case 45 -> 61;
            case 46 -> 23;
            case 47 -> 20;
            case 48 -> 53;
            case 49 -> 58;
            case 50 -> 9;
            case 51 -> 16;
            case 52 -> 28;
            case 53 -> 46;
            case 54 -> 14;
            case 55 -> 19;
            case 56 -> 40;
            case 57 -> 10;
            case 58 -> 32;
            case 59 -> 27;
            case 60 -> 25;
            case 61 -> 33;
            case 62 -> 43;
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
        NoSlow.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "<:}*O*<:jvC%&qjhC0!\u0000?7\u0016";
        objectArray[1] = "\u001e\u0000n]{\b\u001e\u0000y\u0001w\u0007\u0004Ky\u001fw\u0012\u0003:(F/W";
        objectArray[2] = Void.TYPE;
        NoSlow.k[2] = "java/lang/Void";
        objectArray[3] = "TG\u0019\u0002C?H]\u001b^Y+X^PO]#^[\n\u0002X'KYP\u03ba";
        objectArray[4] = "'\u0005A'wS'\u0005V{{\\=NVe{I:?\u0004<+";
        objectArray[5] = "\u0003@WrWh\u001fZU.M|\u000fY\u001e?Jo\t\u001cC9Qi\u0005\\Wr`s\u0019_c9Qi\u0005\\W";
        objectArray[6] = "\u0004\u001ak:#S\u0004\u001a|f/\\\u001eQ|x/I\u0019 -'{\n";
        objectArray[7] = "\u0019|\u001ee\r>\u0005f\u001c9\u0017*\u0015eW(\u0013\"\u0013`\re\u0016&\u0006bW\u02d9";
        objectArray[8] = "}mv\tt\u000f}maUx\u0000g&aKx\u0015`W1\u0016)";
        objectArray[9] = "\u0011pM\u0012)'\u0011pZN%(\u000b;ZP%=\fJ\u000e\br";
        objectArray[10] = "\tvfM\u0003\u0005\u0015ld\u0011\u0019\u0011\u0005o/\u0000\u001e\u0002\u0003*r\u0006\u0005\u0004\u000fjfM\"\u0015\u0012ph\r\u0016";
        objectArray[11] = "esV!\u0011\u001en|Gnp\u0010ewC4";
        objectArray[12] = "Tp\u007f*+NTphv'AN;hh'TIJ9<r\u0011\u001evge5Te'30q";
        objectArray[13] = "S*\u0013m_\u000eM\"\t\"8\u000f\\9\u0004x\u001e\t";
        objectArray[14] = "\u0016\u0005P';w\n\u001fR{!c\u001a\u001c\u0019j&p\u001cYDl=v\u0010\u0019P'\u000bm\u0016\u001bRh'Q\u001c\u0003C`'e";
        objectArray[15] = "9w\u0014g\u001fZ%m\u0016;\u0005N5n]*\u0001F3k\u0007g\f_?+\u0006=\u0004C%+#%\fV3w&=\u0004C%";
        objectArray[16] = Boolean.TYPE;
        NoSlow.k[16] = "java/lang/Boolean";
        objectArray[17] = "8&P%O\u001e8&GyC\u0011\"mGgC\u0004%\u001c\u0016=\u001aG";
        objectArray[18] = "\u0018C}\u001c\u0015l\u0018Cj@\u0019c\u0002\bj^\u0019v\u0005y;\u0006K";
        objectArray[19] = "8wQ\\`r3x@\u0013\fq=zB\\ ";
        objectArray[20] = "^$?Jue@,%\u0005\u0017yG1";
        objectArray[21] = "0Bd\u0007&@,Xf[<T<[-J8\\:^w\u0007=X/\\-\u0159";
        objectArray[22] = "-KnI\fZ\u0004rrS\u000e\u0006\u001efbPE\u0017\u0019ud\u0015\u0018\u0011\u0002shU\fZ%buO\u0002\u001a\u0011<";
        objectArray[23] = "6\u0002\u0010\u0006tN*\u0018\u0012ZnZ:\u001bYKjR<\u001e\u0003\u0006gK0^0DiY8\u001c\u0004";
        objectArray[24] = "&&_`P%&&H<\\*<mH\"\\?;\u001c\u001a|\u000bt";
        objectArray[25] = "\u0005$KS\u0012G\u0005$\\\u000f\u001eH\u001fo\\\u0011\u001e]\u0018\u001e\u000eJF\u0017";
        objectArray[26] = Integer.TYPE;
        NoSlow.k[26] = "java/lang/Integer";
        objectArray[27] = "Jy\u000b=\b\nVc\ta\u0012\u001eF`Bp\u0016\u0016@e\u0018=\u001b\u000fL%\u001fj\t\u000b@fBZ)\u001aW}\ta)\u000bD\u007f\t";
        objectArray[28] = Float.TYPE;
        NoSlow.k[28] = "java/lang/Float";
        objectArray[29] = " \u0004d6\u0010M<\u001efj\nY,\u001d-{\u000eQ*\u0018w6\u000bU?\u001a-\u0268";
        objectArray[30] = "66";
        objectArray[31] = "\u0010<T\u0004H7\f&VXR#\u001c%\u001dIV+\u001a G\u0004\u00f0";
        objectArray[32] = "j(V\u007fDlj(A#HcpcA=Hvw\u0012\u0010b\u0010";
        objectArray[33] = "y\r\u0014\u0011 fe\u0017\u0016M:ru\u0014]\\>zs\u0011\u0007\u00113c\u007fQ\u0006K;\u007feQ:Q$vx\u000b\u001cM+Fb\u0016\u001fL";
        objectArray[34] = "`\u001ch}\u0013\f|\u0006j!\t\u0018l\u0005!0\r\u0010j\u0000{}\u0000\tf@]&\u0012\u0011j\u001cG2\u0002\u0012N>F";
        objectArray[35] = "#d}{>,(kl4C4;le}";
        objectArray[36] = "qU4\u0017!omO6K;{}L}Z?s{I'\u00172jw\t5\\2nkU6\u0017>uzR?\\}Nq@4U6{|K6t<~kK6";
        objectArray[37] = "-\u001b&\t1>1\u0001$U+*!\u0002oD/\"'\u00075\t*&2\u0005oB5.,\u001d2\t$*/\fo\u021c";
        objectArray[38] = "\u0013;\n=\u0017C\u0013;\u001da\u001bL\tp\u001d\u007f\u001bY\u000e\u0001L!N\u0012";
        objectArray[39] = "/!1=A\u001c/!&aM\u00135j&\u007fM\u00062\u001bw!\u0018C";
        objectArray[40] = "\u0000-w\u0000C>\u0000-`\\O1\u001af`BO$\u001d\u00170\u001b\u001de";
        objectArray[41] = Double.TYPE;
        NoSlow.k[41] = "java/lang/Double";
        objectArray[42] = "\u000b5\u0004\u001c;)\u000b5\u0013@7&\u0011~\u0013^73\u0016\u000fB\u0001n";
        objectArray[43] = "9gI<\u0015m2hXsru6t^?Wd";
        objectArray[44] = "\u001fhKf\bM\u001fh\\:\u0004B\u0005#\\$\u0004W\u0002R\t{]";
        objectArray[45] = "B\by_\tc^\u0012{\u0003\u0013wN\u00110\u0012\u0017\u007fH\u0014j_\u001afDTk\u0005\u0012z^TI\u001e\tzI/j\u0018\u0017e";
        objectArray[46] = "+EP=Hp+EGaD\u007f1\u000eG\u007fDj6\u007f\u0016 \u0016!";
        objectArray[47] = "%_c\u0017\n09EaK\u0010$)F*Z\u0014,/Cp\u0017\u0011(:A*\\\u000e $Yw\u0017\u001f$'H*\u0197";
        objectArray[48] = "6/I\u0016),\u001f\u0016U\f+p\u0005\u0002E\u000f`a\u0002\u0011CJ=g\u0019\u0017O\n),>\u0006R\u0010'l\nX";
        objectArray[49] = "\u0004j C9r\u0018p\"\u001f#f\bsi\u000e'n\u000ev3C*w\u00026!\b*s\u001ej\"C&h\u000fm+\beJ\u0004|2\u0001.D\nl\"\n$u\u0012";
        objectArray[50] = "w\n<[[_k\u0010>\u0007AK{\u0013u\u0016EC}\u0016/[HZqV.\u0001@FkV4\u0017CO{\f([yFy\u0001>\u0007dOk\u000b:\u0012L";
        objectArray[51] = "\u000b1&\u000ew;\u0017+$Rm/\u0007(oCj<\u0001m4Tl\"\u0017m\u0017Ew=\r,/";
        objectArray[52] = "yNQLo$eTS\u0010u0uW\u0018\u0001q8sRBL|!\u007f\u0012P\u0007|%cNSLp>rIZ\u00073\u001cyXC\u000ex";
        objectArray[53] = "\u0006t\u0007LVD/M\u001bVT\u00185Y\u000bU\u001f\t2J\r\u0010B\u000f)L\u0001PVD\u000e]\u001cJX\u0004:\u0003";
        objectArray[54] = " \"-#/995b1Dk;*x4\u0013<b}&eD|6#n2-~! g";
        objectArray[55] = "\bP}z7YO\u0005oz\u000eM[Q[xd\u007fZA|dhKL=9=p\u001dVYi\u007f0@S=9}2ZG_g?s\u001c7";
        objectArray[56] = "b\u0007F4\u000fx=\u0012\u0006+q\u0175XNAcI0!\u0019F.\u0011";
        objectArray[57] = "0JLnC!~\u0010\u0011}8\u0002\u0006(gVu\u0001\u001dv[/^::\u0010\u0015u\u0003)";
        objectArray[58] = "{\u007f\u0001U#_&l\u0002L\u001dp\u001c\\$3 ]&{_S}N%b";
        objectArray[59] = "-I\u001a\r\u001b\u0018j\u001c\b\r\"\n\u007fX9\u001bF\u0018\u007f$X\u0015__uO\u0005\u0002A\u000e\u0012";
        objectArray[60] = "\n9,\u001c\u001agW*/\u0005$`M7-\u001cMc7:'E\u001c?Z\"=\u001cX\u0007";
        objectArray[61] = "uD\u0010\u0001$\r9\u0003\u0013\u0015C\u001ah\u0015\u0005\u0003\u0014M2B]o8\u0005v\b\u001c\n'\u000ed\u0012";
        objectArray[62] = "S95$D!\u0015|c!?\u04f9+=4~M6B?#}D\\";
        objectArray[63] = "\u001cS\ttje\f\u0012Ww\n-mO[1e?S\u0014\u000br2\u0001\nEM%4?Q\u0015\u000er\n";
        objectArray[64] = "<jFbG m5\u001cav}.R\u0000f\u001d\u007fUcLz\u0014zksFeO\u001c";
        objectArray[65] = "IGtFDx\n\u001bd\u0000uk\u0016\u0016z\u0012\"<IK!~\bwJ\u0006y\u0010\u0019{G\u0011";
        objectArray[66] = "\\\u0006z(\u0018\u0013Z\u001b:(a\u000b\u000f\u001e*>\r9_Rvea\u0005\r\u001d 7\u0003\u0011\u0002\u00106Y\n\u000f\u0003\f6(\u0003\u0015\u0010\u001dJ`\u0019R\u001c\u0012(>[\u0013Zb";
        objectArray[67] = "Gl\u001baT5M\"\u001b %-L5GvL!u;GfHGAbByCyQh]\"%";
        objectArray[68] = "b1:QZ#i$>\u001e;)s6;FG/u[p\u0010]ys9qW_2\u000f";
        objectArray[69] = "\u001b\u001e[\"\u001cJD\u000b\u001b=b\u03a8!W\\uZ\u0002X\u0000[8\u0002";
        objectArray[70] = "\u0015n\u001bL2fY)\u0018XUz\u0004.\nE9HXcV\")#\u0018<\r[ed\u001b(jHe~\u000b4TXoaPR";
        objectArray[71] = "f\\Uj<t\u007fK\u001axW&}T\u0000}\u0000q$\u0001_)W1p]\u0016{>3g^\u001f";
        objectArray[72] = "\u001egF5:l\u0010~\u0003jD\u00f1}\u007f\u0004=6{\u001b'\u00160\u007f";
        objectArray[73] = "'\u0018{:\u0017]r\u0005!\u0002KB5\u0001!ny\u0012s^v=.Q'P%:R\u00131XF;V\u00137\u0011$e\u0014Rqa";
        objectArray[74] = "\u0005:Q}W8\u0018:\u0007-9:\u001fl\u0001vP9ea\u000b/\u0001e\by\u0011vE]";
        objectArray[75] = "\u0015fZ\u00003NJs\u001a\u001fM\u01a4//]Wu\u0006VxZ\u001a-";
        objectArray[76] = "vExn\u0013\u000boR7|xYmM-y/\u000e4\u0019p-xN`D;\u007f\u0011LwG2";
        objectArray[77] = "+c\u0000\u000bG\u0015g$\u0003\u001f \u000262\u0015\twUleLe[\u001d(/\f\u0000D\u0016:5";
        objectArray[78] = "-+Iz\f&r>\ter\u01c4\u0017hI{CtfkOmB";
        objectArray[79] = "\u0006U7?F\b\u001bUao(\u0003\u0007\u0002b>\u007fPVV>RHWW\u0002h7UW\u0001R";
        objectArray[80] = "\fDo9(C\tQ`/U\u0012QCm'\u0002E\t\u00162pU@ZH{6jEOGm";
        objectArray[81] = "\"\u0011xWJ\u0006(_x\u0016;\n'K=@|\u001aNEpLY\u0012pUzS\u0002t\"\u0011xWJ\u0006(_x\u0016;";
        objectArray[82] = "L\u0010\u0006qKTU\u0007Ic \u0006W\u0018SfwQ\u000eN\u00076 \u0011Z\u0011E`I\u0013M\u0012L";
        objectArray[83] = "\u0018o 3fyT(#'\u0001n\u0005>51V9_ii]zq\u001b#,8ez\t9";
        objectArray[84] = "1x\u000fm\u0006\u001cnmOrx\u01cb\u000b1\b:@Trf\u000fw\u0018";
        objectArray[85] = "k\u001e\u0018ZufxJYZJ#\u0019\u0014O\u0011%1'O\u001fRr\u000f~\u001eY\u0005t1%N\u001aRJ";
        objectArray[86] = "!'>OCo':~O:wr?nYVE\"|0\u0003:x/\"lX\u0004h%=7>";
        objectArray[87] = "f>O_J\u001d9+\u000f@4\u050b\\+ZCJE7 OG\u0005$";
        objectArray[88] = "a/\u0018#he.>C6Ptr?:6 J\u001f\"\u0014`h#r:\u000e9,\u001b";
        objectArray[89] = "SDW/kZB\u0016\u000ff\r\u027c#\u0002_:\u007fMJ\u0000H9v'";
        objectArray[90] = "d\u00000<\bs;\u0015p#v\u01a2^\u0012\u007f:\u0014,`\u0002u%O";
        objectArray[91] = "\fPdYyl@\u0017gM\u001e{\u0011\u0001q[I,KV.7ed\u000f\u001chRzo\u001d\u0006";
        objectArray[92] = "\u0007)}01J\u000e3n!MU\r%x2\u001a\u0002Wu'^&Z\r&`//@\u001e7";
        objectArray[93] = ")\u0003\tH>Gv\u0016IW@\u04be\u0013J\u000e\u001fx\u000fj\u001d\tR ";
        objectArray[94] = "f$[|Zt91\u001bc$$\\fYqZ*.?\u001c+UMf!NeC??d\u0014j$";
        objectArray[95] = "Jg\u001d\u0010_UA3\u0003\u00125S\\&\u0001IYa\bgZ\u0013\n6J+\u001e^HSU \fD5WZeY\u0016XO@<\u001d.";
        objectArray[96] = "_\u0015q`4oY\b1`Mw\f\r!v!E\\@p!Mr[@,\u007f(o[\u0016|\u0011-x\u001c\f'/,,\u001aAA";
        objectArray[97] = ".\u001bO\u00197$mG__\u00067qJAMQ`/\u001d\u0019!8= V\\\\> `V";
        objectArray[98] = "I\u0017fb3vJ\u0011pcXh\u001f\u0014L2#\u007f\u0016\u0001q\r1c\u000f\u0005\u000045|\u001dV>oe?Jh";
        objectArray[99] = "\u001e\u0010LSam\n\u001fAE\u000fj\u0018\u0003S^cXOA\t\u00013\u000f\f\u0013WKef\u000e\u0004TB\u000f";
        objectArray[100] = "qeC\u0004(\rp\"AOT\t-*Y5k\b=`B^6\u001f#1%";
        objectArray[101] = "q\u0004\n4k%w\u0019J4\u0012=\"\u001cZ\"~\u000fqX\u0006u\u00129$_\u0002}\u007f!>\u0006FE";
        objectArray[102] = "o5\tx2\u000b0 IgL\u0479U|\u000e/tC,+\tb,";
        objectArray[103] = "\tivXN\\\u000bezZ#L\b5oS_J\u000eX$\u0005E\u001c\b:%BGWt";
        objectArray[104] = "j7z!(=s 53Coq?/6\u00148(krfCx|690*zk50";
        objectArray[105] = "f\"\u001a]a2)3AHY#u28@?\u001d\u0018/\u0016\u001eatu7\fG%L";
        objectArray[106] = "\u000f$4 QHNrt)P#Lqj(R_[f^$U_Wzj2)\u001a\u000eb<(MJL\"a-)\u001aN {9KD\fa=I";
        objectArray[107] = "C#0]\u001bpBd2\u0016gr\u001bg\u0010\u0001\u0017nrvf\r\u0005tLfl\u0012^\u0012";
        objectArray[108] = "M\\R:*dKA\u0012:S|\u001eD\u0002,?NM\u0001[vSsCY\u0000-mcIF[K";
        objectArray[109] = "1I**Q\u001b2\t9$m\u000f=D\u001b \u0004\u0011=B\u001b%\u0011\u000b08!<\u0010\u0002,Q>+\\\rP";
        objectArray[110] = "<\u000f\u00043Nzc\u001aD,0\u051d\u0006M\u0003+W=?\u0012\u0016kH";
        objectArray[111] = "\u001b\t_S\u001f\u001f\n\u0005RDx\u0014\u000b\u0007\u0002I\u0014&V@X\u0016x\u000e^\n\u001b\u0014\u001d\u0014\u0017@\r.\u0013\u001e\u0019\u0011\fL\u0007\u0011\u0014\u0007b";
        objectArray[112] = "4_^\u0003m>%\r\u0006J\u000b\u016aD\u0002B\u000fi?-\u001dUCfC}\u0018\u0006\f{!#ZGJ\u000b";
        objectArray[113] = "L~1\u001a\t@O>\"\u00145T@s\u0000\u0010\\J@u\t\u001dJ;Ow%\u0016IRP`i\u00195";
        objectArray[114] = "5\u000bK*\u0013\u0005yLH>t\u0012(Z^(#Er\r\u0000D\u000f\r6GG!\u0010\u0006$]";
        objectArray[115] = "N4@\u0001\u000f+\u0011!\u0000\u001eq\u044at}GVIc\r*@\u001b\u0011";
        objectArray[116] = "qa]$]zm:]97\u0589\u0015d\u000b5Ja+e_3\u0007\u0007ph^wLz%|\u0018x7m%e\u0003.\t}/zXH";
        objectArray[117] = "8{6\bp&>fv\b\t>kcf\u001ee\f8';I\t;<.k\u0017l&<x;y";
        objectArray[118] = "P\u0017\u0012&S\u001c[\u0002\u0016i2\u001eQ\u0011igU\n\u0007\u001a\u0002:B\u0014V}\u0003hS\u0015[C\u0013bLN=";
        objectArray[119] = "\u0016\u0010Y\u0000\r\u001e\fY\u0013\u00167\u001e\u0004TH\u001e[,P\u0010\u0010G\r{\u0016\u0010Y\u0000\r\u001e\fY\u0013\u00167";
        objectArray[120] = "T\u001e\\+!:NMJ%\u001ed_Zz9zfYZL8^lNLH.EoUZ!5u4\n\u001eL-omN&";
        objectArray[121] = "[Xxx\u001cR\u0017\u001f{l{EF\tmz,\u0012\u001c^0\u0016\u0000ZX\u0014ts\u001fQJ\u000e";
        objectArray[122] = "^\u0016\u000eEe\f\u0014@\u0012\u001e\u000e^\u000f\u0015\u0017\u0014Y\tTILC\u000e\u0000\u0000\u0005N\u00132JV\u0019\u0015";
        objectArray[123] = "\u0002\u001b@`=7\u0004\u0006\u0000`D$]\u0012\u0014}\u0013q\rCL\u0011*3\u0001GIc\u007f.[";
        objectArray[124] = "\u001fqn\u000fxb\u0019l.\u000f\u0001zLi>\u0019mH\u001c%dO\u0001c\u001dd0\u0019x/Zg$~";
        objectArray[125] = "HyM>YsYaY$)\u00c5%=\u001e<\u0010oAm\\|Mj%";
        objectArray[126] = "m2\"0%\u0004j/c#JUn\u0001x %Px1\u001f%zUw;!5pJ,]";
        objectArray[127] = "7TnU\b\rq\u00118Ps\u01b7OK{\u0016\u0011\f&TlZ\u001epvQ?\u0015\u0003\u0012(\u0013~Ss";
        objectArray[128] = "YD4>}'U\u0005czE{]yf</&\u0007\u0004%`?`";
        objectArray[129] = "!n\u00120=@|}\u0011)\u0003fQS%\u0019YaY\fO4cF\"l\u0012'`_";
        objectArray[130] = "\u0006\u0004\u0005h{W\u001cMO~AW\u0014@\u0014v-e@\u0004L }2\u0018WK)y_\u0000M\u0012mAS\u0012\u0003L),K\bZ\b\u0011 YF\u0004L|8C\u001f@tp*\rA\u0004\u0019h0T\u0005<\u0015z~\nAQ\r`'Ny]\u001f.y\n\u0014E\u0005w=2\u0004\r\u0017s,C\u0006\u0001\u001bqA";
        objectArray[131] = "EIea0\u001b\u001cVi0\u000e\u001eNVR6t\u000fNPR'g\rN*h*g\u001f\u001fQkjt\u0011#";
        Object[] objectArray2 = objectArray;
        objectArray[132] = ":A6,jP \b|:PP(\u0005'2<b|A}kl5$\u0012xmhX<\b!)P";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NoSlow.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                NoSlow.j[n] = clazz = Class.forName(k[n]);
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
        Field field = NoSlow.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NoSlow.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = NoSlow.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = NoSlow.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NoSlow.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NoSlow.o(clazz3, string2, clazz2)) != null) {
                    NoSlow.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NoSlow.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NoSlow.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NoSlow.D(780983085218988L, 0L);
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
        Method method = NoSlow.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NoSlow.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = NoSlow.C(l, l2);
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
                clazz3 = NoSlow.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NoSlow.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NoSlow.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        NoSlow.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NoSlow.D(780983085218988L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NoSlow.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NoSlow.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NoSlow.D(780983085218988L, 0L);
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
            if (c == '\u00c1' || c == '\u00c8' || c == 'o' || c == '\u00d5') {
                field = NoSlow.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NoSlow.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NoSlow.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NoSlow" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NoSlow.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoSlow.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(NoSlow.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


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
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_640;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinKeyMapping;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$172;
import org.rusherhack.client.impl.Rusherhack$190;
import org.rusherhack.client.impl.Colors;
import org.rusherhack.client.impl.events.game.Game;
import org.rusherhack.client.impl.events.game.EventImpl8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ExtraTab
extends ToggleableModule {
    public final NumberSetting<Integer> string8;
    public final EnumSetting<Rusherhack$172> string64;
    private static final Comparator<class_640> field639;
    public static ExtraTab v;
    public final BooleanSetting field237;
    private boolean field20;
    public final ColorSetting invoke26;
    public final BooleanSetting field262;
    public final BooleanSetting invoke18;
    public final BooleanSetting invoke28;
    public final EnumSetting<Rusherhack$190> field261;
    public final ColorSetting field295;
    public final BooleanSetting field390;
    public final ColorSetting method49;
    public final NumberSetting<Integer> field413;
    public final BooleanSetting field70;
    private final BooleanSetting field226;
    private static final Comparator<class_640> field508;
    public final BooleanSetting string57;
    public final ColorSetting field298;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public ExtraTab() {
        super("ExtraTab", "Modifications to the tablist", ModuleCategory.MISC);
        long l = a ^ 0x55105EDF924EL;
        long unused0 = 0x71A4F5E94CC130D3L ^ l;
        long unused1 = 0x256D1F9B3EFB61E6L ^ l;
        ExtraTab module_43DA93 = this;
        long unused2 = 0x1D6013952261FCA0L ^ l;
        this.string64 = new EnumSetting<Rusherhack$172>("Sorting", Rusherhack$172.NORMAL);
        ExtraTab module_43DA932 = this;
        long unused3 = 0x5651F82E5F9AC076L ^ l;
        module_43DA93.field261 = new EnumSetting<Rusherhack$190>("Ping", Rusherhack$190.NORMAL);
        ExtraTab module_43DA933 = this;
        long unused4 = 0x7BC9F1A4D47EEEF5L ^ l;
        this.invoke28 = new BooleanSetting("OnlyShow", (3 ^ 3) != 0);
        ExtraTab module_43DA934 = this;
        long unused5 = 0x53D84BE2CB879DBL ^ l;
        this.string57 = new BooleanSetting("L7c d!y", 3 >> 1);
        ExtraTab module_43DA935 = this;
        long unused6 = 0x14377D4496E9A92L ^ l;
        this.invoke18 = new BooleanSetting("Enemies", 3 >> 1);
        ExtraTab module_43DA936 = this;
        long unused7 = 0x7167873A5B429E3DL ^ l;
        this.field413 = new NumberSetting<Integer>("Z)k<o7y", (int)180, 3 & 4, (int)500);
        ExtraTab module_43DA937 = this;
        long unused8 = 0x3BE8D3DE8BE39ACCL ^ l;
        long unused9 = 0x64D484D157870398L ^ l;
        this.string8 = new NumberSetting<Integer>("MaxHeight", "Change the maximum number of rows before creating a new column", (int)20, 5, (int)100);
        ExtraTab module_43DA938 = this;
        long unused10 = 0x24881D3D462B4AC3L ^ l;
        this.field226 = new BooleanSetting("Toggle", (3 & 4) != 0);
        ExtraTab module_43DA939 = this;
        long unused11 = 0x7CE18FCF4BE063B5L ^ l;
        this.field390 = new BooleanSetting("Colors", 5 >> 2);
        ExtraTab module_43DA9310 = this;
        long unused12 = 0x41ED09CD29CC302L ^ l;
        this.method49 = new ColorSetting("Background", new Color((int)-2147483648, (3 >> 1) != 0));
        ExtraTab module_43DA9311 = this;
        long unused13 = 0xDE2D1B9333135A1L ^ l;
        this.field295 = new ColorSetting("Item", new Color((int)553648127, (5 >> 2) != 0));
        ExtraTab module_43DA9312 = this;
        long unused14 = 0x66848064A3B902F2L ^ l;
        this.invoke26 = new ColorSetting("Names", new Color(-1));
        ExtraTab module_43DA9313 = this;
        long unused15 = 0x3702FBA266A3D249L ^ l;
        this.field262 = new BooleanSetting("Self", 5 >> 2);
        ExtraTab module_43DA9314 = this;
        long unused16 = 0x49C80855CEBA821EL ^ l;
        this.field298 = new ColorSetting("Color", Color.CYAN).setRainbow((3 >> 1) != 0);
        ExtraTab module_43DA9315 = this;
        long unused17 = 0x95E289CF5DD03E1L ^ l;
        this.field70 = new BooleanSetting("L7c d!y", 5 >> 2);
        ExtraTab module_43DA9316 = this;
        long unused18 = 0x7D9AB7472073E248L ^ l;
        this.field237 = new BooleanSetting("Enemies", (3 & 5) != 0);
        this.field20 = (3 & 4) != 0;
        v = this;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[3 & 4] = this.field298;
        this.field262.addSubSettings(settingArray);
        int n = RusherhackImpl33.field535();
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = this.string57;
        settingArray2[3 & 5] = this.invoke18;
        this.invoke28.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[6];
        settingArray3[3 >> 2] = this.method49;
        settingArray3[2 ^ 3] = this.field295;
        settingArray3[2] = this.invoke26;
        settingArray3[3] = this.field262;
        settingArray3[4] = this.field70;
        settingArray3[5] = this.field237;
        this.field390.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[7];
        settingArray4[3 & 4] = this.string64;
        settingArray4[5 >> 2] = this.field261;
        settingArray4[2] = this.invoke28;
        settingArray4[3] = this.field413;
        settingArray4[4] = this.string8;
        settingArray4[5] = this.field226;
        settingArray4[6] = this.field390;
        this.registerSettings(settingArray4);
        int n2 = n;
        try {
            if (Setting.string140()) {
                RusherhackImpl33.invoke79(++n2);
            }
        }
        catch (class_151 class_1512) {
            throw ExtraTab.a(class_1512);
        }
    }

    public class_5250 field492(class_640 object, class_5250 object2) {
        boolean bl;
        block40: {
            block41: {
                int n;
                block38: {
                    block39: {
                        block36: {
                            block37: {
                                long l = a ^ 0x5D8F2E8468C6L;
                                n = RusherhackImpl33.field535();
                                ExtraTab module_43DA93 = object3;
                                Object object3 = object2;
                                object2 = module_43DA93;
                                try {
                                    if (!((Boolean)((ExtraTab)object2).field390.getValue()).booleanValue()) {
                                        return object3;
                                    }
                                }
                                catch (class_151 class_1512) {
                                    throw ExtraTab.a(class_1512);
                                }
                                object = ((class_640)object).method_2966().name();
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = (Boolean)((ExtraTab)object2).field262.getValue();
                                                if (n == 0) break block36;
                                                if (bl) {
                                                }
                                                break block37;
                                            }
                                            catch (class_151 class_1513) {
                                                throw ExtraTab.a(class_1513);
                                            }
                                            bl = ((String)object).equals(Globals.mc.field_1724.method_7334().name());
                                            if (n == 0) break block36;
                                        }
                                        catch (class_151 class_1514) {
                                            throw ExtraTab.a(class_1514);
                                        }
                                        if (bl) {
                                        }
                                        break block37;
                                    }
                                    catch (class_151 class_1515) {
                                        throw ExtraTab.a(class_1515);
                                    }
                                    return class_2561.method_43470(object3.getString()).method_27696(class_2583.field_24360.method_36139(((ExtraTab)object2).field298.getValueRGB()));
                                }
                                catch (class_151 class_1516) {
                                    throw ExtraTab.a(class_1516);
                                }
                            }
                            bl = (Boolean)((ExtraTab)object2).field70.getValue();
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (n == 0) break block38;
                                        if (bl) {
                                        }
                                        break block39;
                                    }
                                    catch (class_151 class_1517) {
                                        throw ExtraTab.a(class_1517);
                                    }
                                    bl = RusherhackImpl49.field381.invoke111().isFriend((String)object);
                                    if (n == 0) break block38;
                                }
                                catch (class_151 class_1518) {
                                    throw ExtraTab.a(class_1518);
                                }
                                if (bl) {
                                }
                                break block39;
                            }
                            catch (class_151 class_1519) {
                                throw ExtraTab.a(class_1519);
                            }
                            return class_2561.method_43470(object3.getString()).method_27696(class_2583.field_24360.method_36139(Colors.invoke11.field249.getValueRGB()));
                        }
                        catch (class_151 class_15110) {
                            throw ExtraTab.a(class_15110);
                        }
                    }
                    bl = (Boolean)((ExtraTab)object2).field237.getValue();
                }
                try {
                    try {
                        try {
                            try {
                                if (n == 0) break block40;
                                if (bl) {
                                }
                                break block41;
                            }
                            catch (class_151 class_15111) {
                                throw ExtraTab.a(class_15111);
                            }
                            bl = RusherhackImpl49.field381.invoke111().isEnemy((String)object);
                            if (n == 0) break block40;
                        }
                        catch (class_151 class_15112) {
                            throw ExtraTab.a(class_15112);
                        }
                        if (bl) {
                        }
                        break block41;
                    }
                    catch (class_151 class_15113) {
                        throw ExtraTab.a(class_15113);
                    }
                    return class_2561.method_43470(object3.getString()).method_27696(class_2583.field_24360.method_36139(Colors.invoke11.field221.getValueRGB()));
                }
                catch (class_151 class_15114) {
                    throw ExtraTab.a(class_15114);
                }
            }
            bl = ((Color)((ExtraTab)object2).invoke26.getValue()).equals(Color.WHITE);
        }
        try {
            if (bl) {
                return object3;
            }
        }
        catch (class_151 class_15115) {
            throw ExtraTab.a(class_15115);
        }
        return ((class_5250)object3).method_27696(class_2583.field_24360.method_36139(((ExtraTab)object2).invoke26.getValueRGB()));
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x4DA70E0E32C2L;
        this.field20 = (5 >> 3) != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field313(EventKeyboard object) {
        int n;
        block16: {
            block17: {
                int n2;
                int n3;
                int n4;
                block15: {
                    block13: {
                        block14: {
                            long l = a ^ 0x18DBDF123C34L;
                            n4 = RusherhackImpl33.field535();
                            ExtraTab module_43DA93 = object2;
                            Object object2 = object;
                            object = module_43DA93;
                            try {
                                try {
                                    n3 = (((Boolean)((ExtraTab)object).field226.getValue()).booleanValue()) ? 1 : 0;
                                    if (n4 == 0) break block13;
                                    if (n3 != 0) break block14;
                                }
                                catch (class_151 class_1512) {
                                    throw ExtraTab.a(class_1512);
                                }
                                ((ExtraTab)object).field20 = 3 & 4;
                            }
                            catch (class_151 class_1513) {
                                throw ExtraTab.a(class_1513);
                            }
                        }
                        n3 = ((EventKeyboard)object2).getAction();
                    }
                    try {
                        n2 = 3 >> 1;
                        if (n4 == 0) break block15;
                        if (n3 != n2) {
                            return;
                        }
                    }
                    catch (class_151 class_1514) {
                        throw ExtraTab.a(class_1514);
                    }
                    n3 = ((EventKeyboard)object2).getKey();
                    n2 = ((IMixinKeyMapping)((Object)Globals.mc.field_1690.field_1907)).getKey().method_1444();
                }
                try {
                    try {
                        try {
                            if (n3 != n2) return;
                            Object object3 = object;
                            Object object4 = object3;
                            n = (((ExtraTab)object3).field20) ? 1 : 0;
                            if (n4 == 0) break block16;
                        }
                        catch (class_151 class_1515) {
                            throw ExtraTab.a(class_1515);
                        }
                        if (n != 0) break block17;
                    }
                    catch (class_151 class_1516) {
                        throw ExtraTab.a(class_1516);
                    }
                    n = 5 >> 2;
                    break block16;
                }
                catch (class_151 class_1517) {
                    throw ExtraTab.a(class_1517);
                }
            }
            n = 0;
        }
        ((ExtraTab)object4).field20 = (n) != 0;
    }

    /*
     * Exception decompiling
     */
    public List<class_640> string60(List<class_640> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[TRYBLOCK]], but top level block is 7[SWITCH]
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

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Subscribe
    private void field444(Game object) {
        block14: {
            boolean bl;
            block15: {
                int n;
                block13: {
                    long l = a ^ 0x55F0509896F3L;
                    n = RusherhackImpl33.field192();
                    ExtraTab module_43DA93 = object2;
                    Object object2 = object;
                    object = module_43DA93;
                    try {
                        try {
                            bl = ((EventImpl8)object2).field138().equals(Globals.mc.field_1690.field_1907);
                            if (n != 0) break block13;
                            if (bl) {
                            }
                            break block14;
                        }
                        catch (class_151 class_1512) {
                            throw ExtraTab.a(class_1512);
                        }
                        bl = (Boolean)((ExtraTab)object).field226.getValue();
                    }
                    catch (class_151 class_1513) {
                        throw ExtraTab.a(class_1513);
                    }
                }
                try {
                    try {
                        if (n != 0) break block15;
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1514) {
                        throw ExtraTab.a(class_1514);
                    }
                    bl = ((ExtraTab)object).field20;
                }
                catch (class_151 class_1515) {
                    throw ExtraTab.a(class_1515);
                }
            }
            try {
                if (bl) {
                    ((Game)object2).field97((3 >> 1) != 0);
                }
            }
            catch (class_151 class_1516) {
                throw ExtraTab.a(class_1516);
            }
        }
    }

    private static /* synthetic */ Integer lambda$static$0(class_640 class_6402) {
        long l = a ^ 0x64582DB0BC69L;
        return Globals.mc.field_1772.method_1727(Globals.mc.field_1705.method_1750().method_1918(class_6402).getString());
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x57E1;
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
                throw new RuntimeException("org/rusherhack/client/impl/ExtraTab", exception);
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
            ExtraTab.c[n2] = ExtraTab.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ExtraTab.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ExtraTab" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x77D;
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
                throw new RuntimeException("org/rusherhack/client/impl/ExtraTab", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ExtraTab.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ExtraTab.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ExtraTab" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 47;
            case 1 -> 20;
            case 2 -> 19;
            case 3 -> 51;
            case 4 -> 30;
            case 5 -> 60;
            case 6 -> 14;
            case 7 -> 6;
            case 8 -> 27;
            case 9 -> 13;
            case 10 -> 15;
            case 11 -> 32;
            case 12 -> 0;
            case 13 -> 5;
            case 14 -> 37;
            case 15 -> 50;
            case 16 -> 2;
            case 17 -> 12;
            case 18 -> 40;
            case 19 -> 49;
            case 20 -> 25;
            case 21 -> 4;
            case 22 -> 24;
            case 23 -> 8;
            case 24 -> 45;
            case 25 -> 48;
            case 26 -> 62;
            case 27 -> 22;
            case 28 -> 43;
            case 29 -> 17;
            case 30 -> 56;
            case 31 -> 44;
            case 32 -> 35;
            case 33 -> 53;
            case 34 -> 28;
            case 35 -> 11;
            case 36 -> 10;
            case 37 -> 29;
            case 38 -> 55;
            case 39 -> 34;
            case 40 -> 31;
            case 41 -> 61;
            case 42 -> 54;
            case 43 -> 23;
            case 44 -> 63;
            case 45 -> 1;
            case 46 -> 52;
            case 47 -> 33;
            case 48 -> 57;
            case 49 -> 38;
            case 50 -> 7;
            case 51 -> 9;
            case 52 -> 36;
            case 53 -> 46;
            case 54 -> 26;
            case 55 -> 58;
            case 56 -> 21;
            case 57 -> 16;
            case 58 -> 18;
            case 59 -> 3;
            case 60 -> 59;
            case 61 -> 41;
            case 62 -> 39;
            default -> 42;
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
        ExtraTab.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\n\u001fEW6z\u0016\u0005G\u000b,n\u0006\u0006\f\u001a(f\u0000\u0003VW-b\u0015\u0001\f\u0305";
        objectArray[1] = Integer.TYPE;
        ExtraTab.k[1] = "java/lang/Integer";
        objectArray[2] = "\"sG,w\u001e>iEpm\n.j\u000eai\u0002(oT,d\u001b$/Aaf\u000e>rOpvE.mIgk\u001fcHmk}\u0002#JE{H\n=qIlb";
        objectArray[3] = ";\\7?\u0006,;\\ c\n#!\u0017 }\n6&fp'\\pqZ/p\u00186\n\ns'";
        objectArray[4] = "\u0003~3GDL\u001fd1\u001b^X\u000fgz\nZP\tb GWI\u0005\"1\u001fSW\u0018\u007fz\nZP\tb G_W\u001cy GsO\tb \"S@\u000ec5\u001bR";
        objectArray[5] = ">'dKh/>'s\u0017d $ls\td5#\u001d#T0";
        objectArray[6] = "\u000bnxO\u0003\u0002\u000bno\u0013\u000f\r\u0011%o\r\u000f\u0018\u0016T?QZ";
        objectArray[7] = "B?U\u0004\u001d\u000e^%WX\u0007\u001aN&\u001cI\u0000\tHcAO\u001b\u000fD#U\u0004<\u001eY9[D\b";
        objectArray[8] = "aZ\bT\nejU\u0019\u001bkka^\u001dA";
        objectArray[9] = "~kF<|S~kQ`p\\d Q~pIcQ\u0001#!";
        objectArray[10] = "3$u;k1/>wgq%?=<vu-98f;p),:<\u0464";
        objectArray[11] = "0\u000fa\u001eL\\0\u000fvB@S*Dv\\@F-5$\u0005\u0010";
        objectArray[12] = "\u0007%L\b(%\f*]GD&\u0002(_\bh";
        objectArray[13] = Boolean.TYPE;
        ExtraTab.k[13] = "java/lang/Boolean";
        objectArray[14] = "\u0018@yg\u0003Y\u0004Z{;\u0019M\u0014Y0*\u001e^\u0012\u001cm,\u0005X\u001e\\yg3C\u0018^{(\u001f\u007f\u0012Fj \u001fK";
        objectArray[15] = "!G8\u001aT\n=]:FN\u001e-^qWJ\u0016+[+\u001aG\u000f'\u001b\u0018XI\u001d/Y,";
        objectArray[16] = "\u001c'=\u0001\t]\u0000=?]\u0013I\u0010>tL\u0017A\u0016;.\u0001\u0012E\u00039t\u0193";
        objectArray[17] = "6/xH\r1= i\u0007p).'`N";
        objectArray[18] = "@c!\u001eN?@c6BB0Z(6\\B%]Yb\u0004\u0015";
        objectArray[19] = "X5\u0001\u0017O8Q;\u0002^\f6N.\u0004UK5\u0015\u001d\rTG\u0007I5\nPN2";
        objectArray[20] = "\u00124hO!C\u000e.j\u0013;W\u001e-!\u0002?_\u0018({O\u040c";
        objectArray[21] = "\u0006\u000f \u000e\u0006)\u0006\u000f7R\n&\u001cD7L\n3\u001b5b\u0014[";
        objectArray[22] = "!(p!C\u001b? jn!\u00078=";
        objectArray[23] = "\u000e\u001c3_}+\u0010\u0014)\u0010\u00101\b\u0011 ]'7\u000b\u0013";
        objectArray[24] = "IrN\u0003GHWzTL*RNcY\u0010\bILa";
        objectArray[25] = "iR\u0014@\u000ffwZ\u000e\u000fhgfA\u0003UNa";
        objectArray[26] = "B$\u0017[y\u0016^>\u0015\u0007c\u0002N=^\u0016g\nH8\u0004[b\u000e]:^\u02ec";
        objectArray[27] = "cp^$\u001c\u001ah\u007fOk{\u0018}tO @";
        objectArray[28] = "jH@U_pvRB\tEdfQ\t\u0018Bw`\u0014R\u000fDiv\u0014j\u001aYmPNN\u0017^";
        objectArray[29] = "Zy\u000fm&\u007fFc\r1<kV`F ;xP%\u001b& ~\\e\u000fm\u0011d@f;& ~\\e\u000f";
        objectArray[30] = "\u0010Es@\u0004\u0016\u000eMi\u000fL\u0016\u0014GqHE\rTtwDN\n\u0019EqD";
        objectArray[31] = "D5\r\b\u001cCX/\u000fT\u0006WH,DE\u0001DNi\u0019C\u001aBB)\r\b CF%\u000fT=S_3\u0003H\t";
        objectArray[32] = Void.TYPE;
        ExtraTab.k[32] = "java/lang/Void";
        objectArray[33] = "O*$5&PO*3i*_Ua3w*JR\u0010c.~";
        objectArray[34] = "sDvBZfsDa\u001eVii\u000fa\u0000V|n~0Y\u0001>";
        objectArray[35] = "o\u0011*\u0004BYo\u0011=XNVuZ=FNCr+m\u0018\u0016";
        objectArray[36] = "cm]sSLcmJ/_Cy&J1_V~W\u001ao\t";
        objectArray[37] = "\u0018$j0V5\u0004>hlL!\u0014=#}H)\u00128y0M-\u0007:#{R%\u0019\"~0C!\u001a3#Z";
        objectArray[38] = "A:3y7%] 1%-1M#z4)9K& y,=^$z235@<'y\"1C-z\u05d1";
        objectArray[39] = "K\u0002\n\u001ad\u0006W\u0018\bF~\u0012G\u001bCWz\u001aA\u001e\u0019\u001aw\u0003M^\u001eQb\u0007M\u001e\n\u001aU\u001cH\u001f\u001fgs\u0007P\u0019\u0003S";
        objectArray[40] = "et^\u007f\u001aixa\u0006][d`g";
        objectArray[41] = "(i\u001bP&\u00154s\u0019\f<\u0001$pR\u001d8\t\"u\bP=\r7wR\u0118";
        objectArray[42] = "o|vJh+o|a\u0016d$u7a\bd1rF7V0r";
        objectArray[43] = "?\u000fm\u0002>\f?\u000fz^2\u0003%Dz@2\u0016\"5+\u0019kV";
        objectArray[44] = "$8A\u0011A\u0012:0[^\t\u0012 :C\u0019\u0000\t`\u001fB\u001e\f\u0013'6Y";
        objectArray[45] = "s;\u001d\u0001\u00145Z\u0002\u0001\u001b\u0016i@\u0016\u0011\u0018]xG\u0005\u0017]\u0000~\\\u0003\u001b\u001d\u00145{\u0012\u0006\u0007\u001auOL";
        objectArray[46] = "D\u0019Wm\u000e\u000bX\u0003U1\u0014\u001fH\u0000\u001e \u0010\u0017N\u0005Dm\u001d\u000eBEB&\u0012\u001aN\u0019\u001e\u0011\u0019\u0010O\u000eB\u0000\u0013\u0010_\u000eH7";
        objectArray[47] = "(EH_e\u00144_J\u0003\u007f\u0000$\\\u0001\u0012{\b\"Y[_v\u0011.\u0019I\u0014v\u00152EJ_z\u000e#BC\u00149,(SZ\u001dr\"&CJ\u0016x\u0013>";
        objectArray[48] = "X\u001doTN5D\u0007m\bT!T\u0004&\u0019P)R\u0001|T]0^An\u001f]4B\u001dmTQ/S\u001ad\u001f\u0012\rX\u000b}\u0016Y";
        objectArray[49] = "LA\u0001yRJex\u001dcP\u0016\u007fl\r`\u001b\u0007x\u007f\u000b%F\u0001cy\u0007eRJDh\u001a\u007f\\\np6";
        objectArray[50] = "Q,}\u000e\f\fM6\u007fR\u0016\u0018]54C\u0012\u0010[0n\u000e\u0017\u0014N24\u0512";
        objectArray[51] = "\u007f\u00159y\u007f8c\u000f;%e,s\fp4b?uI+#d!cI\b2\u007f>y\b0";
        objectArray[52] = ":HeJ8;0Lh@Y5+e\u007fN42<+oP&l?JkL+%P\u001a4P:0.S`\u0011(T";
        objectArray[53] = "*\u001b\u0001@1r/\u0018A\u0010Oc=YfE+q=%B] i9^\u0001RpkP";
        objectArray[54] = "_}\u0014\fm\u0019\u0010-N3\u03dff\u00120A^h\u0006\u0003+X3o\u001a\u001f8^Mj\u001cS,$";
        objectArray[55] = "\u000bI/\u0015JtHF\u007f\u0017#D q\u0006pY~\u001e])\u000b\u001aqN_";
        objectArray[56] = "z\"bl\tl;ke=`\u025cEpz<\u0002`\u007f~rd\u001a";
        objectArray[57] = "X((R\u0003T\b?a\\3F\t-\u0002]Yt\b=%AU@\u001eA(NCTZx>I\tNe$%PIU\u001b!#\u001c]/";
        objectArray[58] = ")0\t\u00030\u000f4t^\u0011W\u0014\"i\u0019\u0003\u0010\u0004Kp\u0016\u000b:\b+a\r\u0012W\bv`\t\t2\u001527\u001bn";
        objectArray[59] = "+Q\r.b\u0005|W\u000f3\u000f\b\u007fVw%~g(K\u000f+4\u0018)DQ$\u000f";
        objectArray[60] = "7Y\u0010t\u0014(gNYz$<gL?o@.g0\\`\u001d=mS\u001e7I0\n";
        objectArray[61] = "h\u0019Oe7W~\u0015SdTM}\tP`8\u007f)J\n8TBo\n\bh5Fs\u0007A\u0007)Zu\u0018Rg8Alu";
        objectArray[62] = "\u001e$8#aW\u001fk&g\u001f\" \r\u001c\u001f`\u0015\u000ej)/aZ\u0010.";
        objectArray[63] = "-\u000bjriJlBm#\u0000\u04ad\u0012Z(9>Ij\u0003s0p";
        objectArray[64] = "o\u0014\u001a\u00076Xb\u001dH\u0015\u000fJ`\u000f\u001dwrCd\u0010\u0012\u0017cX}}";
        objectArray[65] = "?\u001e\u007f\u0005~\u0016:\u001d?U\u0000\u0013(\\\u001c\u0000a\u000e/G9i1Y:C\"\u0017x\r{QF\u0013>Q)^8\u0016=\u0011y ";
        objectArray[66] = "lu\u0011\u001e\u0015MivQNk\\{7v\u001b\u000fN{\u0011g8kNd.E\u0010\u000b_\u007f7(";
        objectArray[67] = "\u0014\u0010\u0018@<UE\f\u0004[N@C\u0017\u0004D'Lz\u0019\u0004T#*\u0015A\u001fJ*T\\\u0015^XN";
        objectArray[68] = ":-\u0012\u0012Nj7$@\u0000wb()\u0002\u000b\u000bd.D\u0018\u001bF8l;\u0004\u000bIiT";
        objectArray[69] = "\u0011=\u0015go3S6\u001ed\u000e`\u0000+5btn\u000b8ntqpU8\u000fpm}\u001cW";
        objectArray[70] = "@zSnj_\u00013T?\u0003\u022c\u007fzR1zD\u0002sI#~";
        objectArray[71] = "O{B,F\t\u0005#C('\u02494aMzK\tJdN:\u001b";
        objectArray[72] = "jk^B'R+\"Y\u0013N\u0261Uk_\u001d7I(bD\u000f3";
        objectArray[73] = "a`\u000bZm-1wBT]\u0557\\8KW>2\"q\u001f\u0016,V";
        objectArray[74] = "@E^]S9\u0001\fY\f:\u00a1\u007f\u0010F\u0002^*@\u001f\u001c\u0000[";
        objectArray[75] = "&\u0001|R\u001fRgH{\u0003v\u04b6\u0019J=[\u001a]gO>\u001bJ";
        objectArray[76] = "M\u0003W\u001cH?@\n\u0005\u000eq,N\u000fZ\u0012\u001c\u0017MjYQJ<\u001a[\u0002\b\u0018?#[\f\u0013\u00122]\u0012XR\u0000V";
        objectArray[77] = "6\u0017\u000fw|t6T\u0014(D\"kB\u001b}\u0013u;\u0017@\u0011xqpO\u0006+x*5^";
        objectArray[78] = "}X\u0004;\u000eV,D\u0018 |W$\\\u0001?;GM\tM-\u001fM3@\u0019l\r)}X\u0004;\u000eV,D\u0018 |";
        objectArray[79] = "4Rx o\u001eoJz'\u0002\u00182Ks8n*`\f(c\u0002\u0011`\\\u007f=l\u0017;Pl_";
        objectArray[80] = "\u0007\u0019\u00104\u001bM\u001bO[#*\u0015\u001cDA*C\u0016fUR)G\u0010\u0006DI0*";
        objectArray[81] = "hV7{X\t)\u001f0*1\u017dWV6$H\u0012*_-6L";
        objectArray[82] = "]N&(dCPGt:]C_K\u0005<9*NU)5?J_N0X2HT\u001fs)>H_\u001eLilUPC2 8\u0014B'";
        objectArray[83] = "\u001cC`q\rYUO3\u007f6\nnDtb\u000eI\u000f@hoG&\u0004Qt%YG\u0000Myl6";
        objectArray[84] = "l\u0013\u007f\nAR-Zx[(\u03faS\u0013~UQI.\u001aeGU";
        objectArray[85] = "];GUEW\u001cr@\u0004,\u0103b;F\nUL\u001f2]\u0018Q";
        objectArray[86] = "8B3Y\u001eL$\u0014xN/\u001e \u000ejETsd\u0015:OH\u0010&BnB/Bh\f`EQ\u000b<Mr!";
        objectArray[87] = "uz\u001c?'yxsN-\u001ekfy2.el\u001bn\u0004*sr{\u007f\u001f3\u001emiv\u001b-~|rov!wzk*\u001f,~(y\u0013";
        objectArray[88] = "Z\u001a\u0011!`T\u0010B\u0010%\u0001\u0220!\u0000\u001ewmT_\u0005\u001d7=";
        objectArray[89] = "H60,b9\u001f;pc[\u039e%5ef*oJbh&e";
        objectArray[90] = "Z'\u001e,](M-Apl~Fq\u001f#;*\u001b'Ewlm\u001cy\u0018~Tz\u0016&D";
        objectArray[91] = "`\u0007\u00017\u0000\u0001a\b_8;\u001b7\u001aZ3W)cZ\u0006h;\u0003(\u0003W6[\u00123\u001a:";
        objectArray[92] = "&\u007fyYVD-l$\u001e0\u001a-q\u001dZJ\u0014&bFLO\nxb'HS\u00071\r";
        objectArray[93] = "8\f\r!\u0019DyE\npp\u02bc\u0007GL(\u001cKyBOhL";
        objectArray[94] = "\u0016\u001d\u0014L_\u001a\nK_[nc0va}*%\u0016\u001d\u0014L_\u001a\nK_[";
        objectArray[95] = "+\u0013C7DIaKB3%\u00c3P\b\u0012iJV.BJhN";
        objectArray[96] = ")#}\"Q^$*/0hM*/p,\u0005~#.\u0017=\nP\u007fuf1\n[~J&c\u0017T#4o7VFG";
        objectArray[97] = "\u0010+aT)\u0003\fy<\u001fFJo.![~\t\u000e*=V7f\u0005;!\u001c)\u0007\u0001',UF";
        objectArray[98] = "\u001e\u000bhPC\u001e\u001a\u00037I/\rA\b<WxZ\u001f_d;D\u0006K\u001a5X\u001f\u001eI\u001d";
        objectArray[99] = "\\+%93\u001bX7(p\\\u0017O)3e';Y2={11_/7\u00016\u0005Il5`2\u0019D%Z0m\u0005U0$y9DGT";
        objectArray[100] = "Te1Y6#R>=JT+Q?75>2Gb5T:.J+Z";
        objectArray[101] = "C\fT:Qo\f\\\u000e\u0005\u01e6\u0010\u000eA\u0001hTp\u001fZ\u0018\u0005";
        objectArray[102] = "kR\u001cr~8wB\u0013#F!f[QI{!2EJ*9vfH-";
        objectArray[103] = "5e`\t\u0001]t,gXh\u0204\neaV\u0011FwlzD\u0015";
        objectArray[104] = "7+\"O&;u )LGb&=9Q+Pq~g\u0007y\u00076z<Uv?!pc\tG{!: W{9*1#6";
        objectArray[105] = "w#@@P\\ku\u000bWa-LS=~-8\u0016sA\b\u0019R)o\u0017C\u000e";
        objectArray[106] = ".\u0016R\u0017\\R3R\u0005\u0005;V*Wa\u0013_J!+B\b^Z.KS\u0013G7";
        objectArray[107] = "\u000e~,,y\"\u0005mqk\u001fv\u0005ps4sDT7/l'\u0013\u0002slkpr\u0006oa\"\u001fo\u0002wj2#-\t|iS";
        objectArray[108] = "8GxaA:y\u000e\u007f0(\u026b\u0007Gy>Q!zNb,U";
        objectArray[109] = "\u0003\u0016*Q*\u000fB\u001c+]U\u0017\u001e\u0016(G)\u0000\t\"$@)\f\u0015\u00162<$\u0003\u0003\u0002v\u00052\u0004I\u0018IY)\u001d\t\u00037\\/Q\u001dy";
        objectArray[110] = "')\bmJ\n\u007f-\u000be7\u001b!$V\u007f7\r7(^eW\u001c,13zE\u0015(/Sk^\fE0AbZ\u0012%!Z{7\r7(^eW\u001c,13";
        objectArray[111] = "Nv5t>V\u000f?2%W\u0095qv{;4C\u000f?/z&";
        objectArray[112] = "+\fo\"\u0017p7\u001c`s/o\"\u000e\u0018t_sKDofLk5\r;'^\u000f";
        objectArray[113] = "\u0015J&\u0016(\u000fT\u0003!GA\u020f*\u0001g\u001f-\u0000T\u0004d_}";
        objectArray[114] = "\u0002\u0004>f8P\b\u00003lY^\u0013*8n<Nh\r!|aP\t\t=q(?YV!`=A\u0010\u0002`rY";
        objectArray[115] = "vE\u0017HH{rMHQ$h)FCOs?w\u0014\u001d#\\j7ID\\Jf+H";
        objectArray[116] = "o\u001d\u000f\u0003n%.\u001b\u0004\n_69Yv\u0007.Y)WP\u0007=98LIj";
        objectArray[117] = "\u001a/T2~hY \u00040\u0017~\u0019#R3l\u0013]8\u00029pp\u001foV4\u0017\"Q!X3ik\u0005`JW";
        objectArray[118] = "\u0018n\ba~\u0010\u0001>[!\u0018H\u0013/W:tzGb\u000em\u0018@\u000fn\u000be&M\u000f9\u000b]~_A,QluL\u001ck7";
        objectArray[119] = "u\nDUD*q\u000fU[.\u0121\rD\u001aOMvs\rN\u000e_\u0012h\t[JTlm\u000f\u0017^.";
        objectArray[120] = "6l\u0015\u0000\u0002D!fJ\\3\u0019&+\u0010\u0004_+piIX\u0002|6%\u0015\u000eQ\u001c'>\fcNG.4A[YMqhp";
        objectArray[121] = "xl3\n\nM9%4[c\u024eG>+Z\u0001A}0#\u0002\u0019";
        objectArray[122] = "i~@k\u0013\u001f.(\u0014vo\u0103\u0010/\u0018l\u000f\u0004*/C)\u001e}";
        objectArray[123] = "@\u001f@*\bJ\u0001VG{a\u0159\u007fT\u0001#\rE\u0001Q\u0002c]";
        objectArray[124] = "[+\u007ff;w_# \u007fWd\u0004(+a\u00003Z}r\r0v\u0019~+sk{\u0018|";
        objectArray[125] = "\\Ry%\u007f6\u0013\u0002#\u001a\u04d5I\u0011\u001f,wz)\u0000\u00045\u001a";
        objectArray[126] = "-\u0014e\u001f\u0006[4Qm\u0019ef\u0018tX1! -\u0014e\u001f\u0006[4Qm\u0019";
        objectArray[127] = "\u007f\u00108\u0005zr>\u00163\fKa)TK\u00077o#N\u0002\u00119k)Jb\u0000\"rD";
        objectArray[128] = "-\u0011\u0004\u0006#R \u0018V\u0014\u001aR/\u0014nK|\u0002-\u001f\r\t+V x_GeX'\u0006\u0016\u0013$JC";
        objectArray[129] = "_\u0004K0{`\u001c\u000b\u001b2\u0012De4x\u0018\u0012aT\u001aA<i\"[JC";
        objectArray[130] = "/U\u0006\bHgn\u001c\u0001Y!\u059b\u0010\u0004DC\u001fdh]\u001fJQ";
        objectArray[131] = "!m\u0004>\"z`$\u0003oK\u017c\u001em\u0005a2acd\u001es6";
        objectArray[132] = "!)VRDD%!\tK(W~*\u0002U\u007f\u0000!v^9\u0014\u0001o!^\u0001\u0014Bt~";
        objectArray[133] = "\u000fY\u0014x\u000by\u000bE\u00191du\u001c[\u0002$\u001f\u0018X@R.\u0003{\u001a\u0017\u0006#d)TY\b$\u001a`\u0000\u0018\u001a@";
        objectArray[134] = "6*9K\b0wc>\u001aa(\t+\u007f\u0001\u000f=0y7E\rA9\"<\u0015\u001dxkjx\u0017a";
        objectArray[135] = "\u0013\n=mW\fRC:<>\u039a,_%2Z\u001f\u0013P\u007f0_";
        objectArray[136] = "\u001a6)s\u0001\u000bA;(qe\u0010\u001065/\t\"Duhpe\u0013@ui.X\n\u0010&)H";
        objectArray[137] = "8\u001aJB\u0001daAC\fsw?BI\u0015\t}>H1\u0001\f{bV@GH|''QA\b\"*_\b\u001a\u0001lX";
        objectArray[138] = "d,,\u000bz$wb \n\u00148fS`\t$6a.d\u0001{/";
        objectArray[139] = "\u0012`U\u00153\u001eEm\u0015Z\n\u04af\u007fd\r\u0004o\u0010\u0010n\t\teq";
        objectArray[140] = "K&\u001eOALF&IOy\u0017K+C\u0014\u0015%\u001cf\u001dMy\u001e\u0019<O\u0011\u0017\u0018B0\\s";
        objectArray[141] = "\u0014)gdi_U``5\u0000P+')+0GZf`,a";
        Object[] objectArray2 = objectArray;
        objectArray[142] = "C:\u0018T\u0018jN3JF!xJ)\u000e$A>Vm\u0000\\\u0018e_#rA]sW)\fD[?CS";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ExtraTab.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ExtraTab.j[n] = clazz = Class.forName(k[n]);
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
        Field field = ExtraTab.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ExtraTab.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ExtraTab.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtraTab.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtraTab.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtraTab.o(clazz3, string2, clazz2)) != null) {
                    ExtraTab.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtraTab.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtraTab.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtraTab.D(572797813398428L, 0L);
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
        Method method = ExtraTab.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ExtraTab.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ExtraTab.C(l, l2);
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
                clazz3 = ExtraTab.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtraTab.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtraTab.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtraTab.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtraTab.D(572797813398428L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtraTab.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtraTab.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtraTab.D(572797813398428L, 0L);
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
            if (c == '\u00c5' || c == 'd' || c == '\u00f3' || c == 'q') {
                field = ExtraTab.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ExtraTab.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ExtraTab.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ExtraTab" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ExtraTab.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ExtraTab.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ExtraTab.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


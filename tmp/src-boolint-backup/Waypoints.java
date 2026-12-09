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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.ModuleCommand$4;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$170;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.string33;
import org.rusherhack.client.impl.field503;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Waypoints
extends ToggleableModule {
    private final BooleanSetting field156;
    private final BooleanSetting field551;
    private final BooleanSetting field629;
    private final BooleanSetting invoke105;
    private final ColorSetting field450;
    private final NumberSetting<Float> field369;
    private final NumberSetting<Float> field380;
    private final BooleanSetting field409;
    private final EnumSetting<Rusherhack$170> field565;
    private final BooleanSetting invoke139;
    private final BooleanSetting m;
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
    private HashMap<Waypoint, class_243> field431() {
        long l = a ^ 0x171CD9896167L;
        Waypoints module_B2AB97 = object;
        HashMap<Waypoint, class_243> hashMap = new HashMap<Waypoint, class_243>();
        Object object = ServerStateImpl.field482.getServerIP();
        object = ((RusherhackImpl49)((Object)field479.field381)).invoke37().getWaypointsForServer((String)object);
        Dimension dimension = Dimension.getLoaded();
        String[] stringArray = FastBreak.field328();
        object = object.iterator();
        block26: while (true) {
            Object object2 = object;
            block27: while (true) {
                HashMap<Waypoint, class_243> hashMap2;
                class_243 class_2432;
                Waypoint waypoint;
                block42: {
                    block41: {
                        boolean bl;
                        block40: {
                            block38: {
                                block39: {
                                    Waypoint waypoint2;
                                    block37: {
                                        block36: {
                                            boolean bl2;
                                            block35: {
                                                boolean bl3 = object2.hasNext();
                                                do {
                                                    block34: {
                                                        block32: {
                                                            block33: {
                                                                if (!bl3) {
                                                                    return hashMap;
                                                                }
                                                                waypoint = (Waypoint)object.next();
                                                                try {
                                                                    try {
                                                                        bl3 = waypoint.isEnabled();
                                                                        if (stringArray == null) break block32;
                                                                        if (bl3) break block33;
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw Waypoints.a(class_1512);
                                                                    }
                                                                    object2 = object;
                                                                    continue block27;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw Waypoints.a(class_1513);
                                                                }
                                                            }
                                                            bl3 = dimension.isEnd();
                                                        }
                                                        try {
                                                            try {
                                                                if (stringArray == null) break;
                                                                if (!bl3) break block34;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw Waypoints.a(class_1514);
                                                            }
                                                            if (!waypoint.getDimension().isEnd()) continue block26;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw Waypoints.a(class_1515);
                                                        }
                                                    }
                                                    bl3 = dimension.isEnd();
                                                } while (stringArray == null);
                                                try {
                                                    try {
                                                        try {
                                                            if (stringArray == null) break block35;
                                                            if (bl3) break block36;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw Waypoints.a(class_1516);
                                                        }
                                                        waypoint2 = waypoint;
                                                        if (stringArray == null) break block37;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw Waypoints.a(class_1517);
                                                    }
                                                    bl2 = waypoint2.getDimension().isEnd();
                                                }
                                                catch (class_151 class_1518) {
                                                    throw Waypoints.a(class_1518);
                                                }
                                            }
                                            try {
                                                if (bl2) {
                                                    object2 = object;
                                                    continue;
                                                }
                                            }
                                            catch (class_151 class_1519) {
                                                throw Waypoints.a(class_1519);
                                            }
                                        }
                                        waypoint2 = waypoint;
                                    }
                                    class_2432 = waypoint2.getPos();
                                    try {
                                        try {
                                            try {
                                                bl = waypoint2.getDimension().isOverworld();
                                                if (stringArray == null) break block38;
                                                if (!bl) break block39;
                                            }
                                            catch (class_151 class_15110) {
                                                throw Waypoints.a(class_15110);
                                            }
                                            bl = dimension.isNether();
                                            if (stringArray == null) break block38;
                                        }
                                        catch (class_151 class_15111) {
                                            throw Waypoints.a(class_15111);
                                        }
                                        if (!bl) break block39;
                                    }
                                    catch (class_151 class_15112) {
                                        throw Waypoints.a(class_15112);
                                    }
                                    class_2432 = new class_243(class_2432.field_1352 / 8.0, class_2432.field_1351, class_2432.field_1350 / 8.0);
                                    hashMap2 = hashMap;
                                    break block42;
                                }
                                bl = waypoint.getDimension().isNether();
                            }
                            try {
                                try {
                                    if (stringArray == null) break block40;
                                    if (!bl) break block41;
                                }
                                catch (class_151 class_15113) {
                                    throw Waypoints.a(class_15113);
                                }
                                bl = dimension.isOverworld();
                            }
                            catch (class_151 class_15114) {
                                throw Waypoints.a(class_15114);
                            }
                        }
                        if (bl) {
                            class_2432 = new class_243(class_2432.field_1352 * 8.0, class_2432.field_1351, class_2432.field_1350 * 8.0);
                        }
                    }
                    hashMap2 = hashMap;
                }
                hashMap2.put(waypoint, class_2432);
                object2 = object;
            }
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void b(EventRender3D iterator) {
        block16: {
            long l = a ^ 0x77245F20F4E0L;
            String[] stringArray = string33.field328();
            Waypoints module_B2AB97 = object;
            Object object = Waypoints.e("\u00ec", (Object)module_B2AB97, (long)1282548381772473987L, (long)l);
            try {
                if (((HashMap)object).isEmpty()) {
                    return;
                }
            }
            catch (class_151 class_1512) {
                throw (Throwable)Waypoints.e("c", (Object)class_1512, (long)1295150688960477448L, (long)l);
            }
            IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
            int n = Globals.mc.field_1690.method_42503().method_41753();
            iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
            iterator = ((HashMap)object).entrySet().iterator();
            while (iterator.hasNext()) {
                Waypoints module_B2AB972;
                double d;
                block22: {
                    double d2;
                    block20: {
                        block21: {
                            block18: {
                                block19: {
                                    block17: {
                                        object = iterator.next();
                                        Waypoint unused0 = (Waypoint)object.getKey();
                                        object = (class_243)object.getValue();
                                        try {
                                            try {
                                                if (stringArray == null) break block16;
                                                if (!((Boolean)((Setting)((Object)Waypoints.e("y", (Object)module_B2AB97, (long)1296879769421473122L, (long)l))).getValue()).booleanValue()) break block17;
                                            }
                                            catch (class_151 class_1513) {
                                                throw (Throwable)Waypoints.e("c", (Object)class_1513, (long)1295150688960477448L, (long)l);
                                            }
                                            iRenderer3D.drawBox(((class_243)object).field_1352 - 0.3, ((class_243)object).field_1351, ((class_243)object).field_1350 - 0.3, 0.6, 2.0, 0.6, (5 >> 3) != 0, (2 ^ 3) != 0, ((Color)((ColorSetting)((Object)Waypoints.e("y", (Object)module_B2AB97, (long)1282820214453036549L, (long)l))).getValue()).getRGB());
                                        }
                                        catch (class_151 class_1514) {
                                            throw (Throwable)Waypoints.e("c", (Object)class_1514, (long)1295150688960477448L, (long)l);
                                        }
                                    }
                                    class_243 class_2432 = Globals.mc.field_1773.method_19418().method_71156();
                                    double d3 = class_2432.method_1022((class_243)object);
                                    d = ((float)n - (float)n / 8.0f) * 16.0f;
                                    try {
                                        d2 = d3 == d ? (int)0 : (d3 > d ? (int)1 : -1);
                                        if (stringArray == null) break block18;
                                        if (d2 <= 0) break block19;
                                    }
                                    catch (class_151 class_1515) {
                                        throw (Throwable)Waypoints.e("c", (Object)class_1515, (long)1295150688960477448L, (long)l);
                                    }
                                    class_243 class_2433 = ((class_243)object).method_1020(class_2432).method_1029();
                                    object = class_2432.method_1031(class_2433.field_1352 * d, class_2433.field_1351 * d, class_2433.field_1350 * d);
                                }
                                d2 = (double)((Boolean)((Setting)((Object)Waypoints.e("y", (Object)module_B2AB97, (long)1296972188687902559L, (long)l))).getValue()).booleanValue();
                            }
                            try {
                                try {
                                    if (stringArray == null) break block20;
                                    if (d2 == false) break block21;
                                }
                                catch (class_151 class_1516) {
                                    throw (Throwable)Waypoints.e("c", (Object)class_1516, (long)1295150688960477448L, (long)l);
                                }
                                iRenderer3D.drawLine(field503.string157(), (class_243)object, (int)((class_243)((Color)((ColorSetting)((Object)Waypoints.e("y", (Object)module_B2AB97, (long)1282820214453036549L, (long)l))).getValue()).getRGB()));
                            }
                            catch (class_151 class_1517) {
                                throw (Throwable)Waypoints.e("c", (Object)class_1517, (long)1295150688960477448L, (long)l);
                            }
                        }
                        try {
                            module_B2AB972 = module_B2AB97;
                            if (stringArray == null) break block22;
                            d2 = (double)((Boolean)((Setting)((Object)Waypoints.e("y", (Object)module_B2AB972, (long)1292924791698348125L, (long)l))).getValue()).booleanValue();
                        }
                        catch (class_151 class_1518) {
                            throw (Throwable)Waypoints.e("c", (Object)class_1518, (long)1295150688960477448L, (long)l);
                        }
                    }
                    if (d2 == false) continue;
                    module_B2AB972 = module_B2AB97;
                }
                Object object2 = object;
                double d4 = ((class_243)object2).field_1352;
                d = WorldUtils.getMinY();
                double d5 = ((class_243)object2).field_1350;
                double d6 = (double)Waypoints.e("\u00ec", (Object)Waypoints.e("y", (Object)Globals.mc, (long)1280181748555734677L, (long)l), (long)1283168732289695555L, (long)l);
                object = ColorUtils.transparency((Color)((ColorSetting)((Object)Waypoints.e("y", (Object)module_B2AB972, (long)1282820214453036549L, (long)l))).getValue(), (int)((Color)((Object)75)));
                iRenderer3D.drawBox(d4 - 0.1, d, d5 - 0.1, 0.2, d6, 0.2, (3 >> 1) != 0, (3 ^ 3) != 0, ((Color)object).getRGB());
                if (stringArray != null) continue;
                break;
            }
            iRenderer3D.end();
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field375(EventRender2D var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[TRYBLOCK]], but top level block is 12[SWITCH]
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
     * Exception decompiling
     */
    @Subscribe
    private void field467(EventUpdate var1_1) {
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

    public Waypoints() {
        super("Waypoints", "Save points in the world and view them", ModuleCategory.WORLD);
        long l = a ^ 0x1243358E3F65L;
        Waypoints module_B2AB97 = this;
        long unused0 = 0x530E53F51E8AC9A8L ^ l;
        long unused1 = 0x5D53A7D656082BC3L ^ l;
        Waypoints module_B2AB972 = this;
        long unused2 = 0x115540CB9127431DL ^ l;
        module_B2AB97.field565 = new EnumSetting<Rusherhack$170>("Mode", Rusherhack$170.COORDS);
        Waypoints module_B2AB973 = this;
        long unused3 = 0x5D3652E9A07CCA16L ^ l;
        module_B2AB972.field156 = new BooleanSetting("Nametag", (2 ^ 3) != 0);
        Waypoints module_B2AB974 = this;
        long unused4 = 0x3763EE6A30F3C310L ^ l;
        module_B2AB97.invoke105 = new BooleanSetting("CustomFont", 5 >> 2);
        Waypoints module_B2AB975 = this;
        long unused5 = 0x68BB218165728BFL ^ l;
        module_B2AB97.m = new BooleanSetting("Vertical", (3 & 5) != 0);
        Waypoints module_B2AB976 = this;
        long unused6 = 0x784CCCF57A720228L ^ l;
        module_B2AB97.field380 = new NumberSetting<Float>("Scale", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f));
        Waypoints module_B2AB977 = this;
        long unused7 = 0x3C141DD132B73905L ^ l;
        module_B2AB97.invoke139 = new BooleanSetting("Beam", (3 & 5) != 0);
        Waypoints module_B2AB978 = this;
        long unused8 = 0x576354F751563265L ^ l;
        module_B2AB97.field629 = new BooleanSetting("Box", (2 & 5) != 0);
        Waypoints module_B2AB979 = this;
        long unused9 = 0x32AABCE1F016A52CL ^ l;
        module_B2AB97.field409 = new BooleanSetting("Tracer", 5 >> 3);
        Waypoints module_B2AB9710 = this;
        long unused10 = 0x7DD9E458C36A1020L ^ l;
        module_B2AB97.field551 = new BooleanSetting("AutoDisconnect", 5 >> 3);
        Waypoints module_B2AB9711 = this;
        long unused11 = 0x55AC0FDE53FCD0ABL ^ l;
        module_B2AB97.field369 = new NumberSetting<Float>("Range", Float.valueOf(20.0f), Float.valueOf(0.0f), Float.valueOf(100.0f));
        Waypoints module_B2AB9712 = this;
        long unused12 = 0x5CFEA5419CABA945L ^ l;
        module_B2AB97.field450 = new ColorSetting("Color", Color.CYAN).setThemeSync((4 ^ 5) != 0);
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.invoke105;
        settingArray[4 ^ 5] = this.m;
        settingArray[2] = this.field380;
        module_B2AB97.field156.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 ^ 3] = this.field369;
        this.field551.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[7];
        settingArray3[3 & 4] = this.field565;
        settingArray3[2 ^ 3] = this.field156;
        settingArray3[2] = this.invoke139;
        settingArray3[3] = this.field629;
        settingArray3[4] = this.field409;
        settingArray3[5] = this.field551;
        settingArray3[6] = this.field450;
        this.registerSettings(settingArray3);
    }

    public ModuleCommand field226() {
        Waypoints module_B2AB97 = this;
        return new ModuleCommand$4(module_B2AB97, module_B2AB97);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x28F9;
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
                throw new RuntimeException("org/rusherhack/client/impl/Waypoints", exception);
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
            Waypoints.c[n2] = Waypoints.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Waypoints.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Waypoints" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x72B7;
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
                throw new RuntimeException("org/rusherhack/client/impl/Waypoints", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Waypoints.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Waypoints.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Waypoints" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 29;
            case 1 -> 44;
            case 2 -> 0;
            case 3 -> 22;
            case 4 -> 35;
            case 5 -> 18;
            case 6 -> 42;
            case 7 -> 9;
            case 8 -> 56;
            case 9 -> 49;
            case 10 -> 57;
            case 11 -> 38;
            case 12 -> 63;
            case 13 -> 4;
            case 14 -> 25;
            case 15 -> 62;
            case 16 -> 6;
            case 17 -> 43;
            case 18 -> 60;
            case 19 -> 41;
            case 20 -> 52;
            case 21 -> 19;
            case 22 -> 40;
            case 23 -> 11;
            case 24 -> 55;
            case 25 -> 1;
            case 26 -> 27;
            case 27 -> 14;
            case 28 -> 15;
            case 29 -> 24;
            case 30 -> 30;
            case 31 -> 17;
            case 32 -> 37;
            case 33 -> 21;
            case 34 -> 7;
            case 35 -> 28;
            case 36 -> 8;
            case 37 -> 13;
            case 38 -> 33;
            case 39 -> 20;
            case 40 -> 23;
            case 41 -> 26;
            case 42 -> 34;
            case 43 -> 39;
            case 44 -> 51;
            case 45 -> 12;
            case 46 -> 53;
            case 47 -> 47;
            case 48 -> 10;
            case 49 -> 59;
            case 50 -> 31;
            case 51 -> 48;
            case 52 -> 54;
            case 53 -> 2;
            case 54 -> 36;
            case 55 -> 45;
            case 56 -> 58;
            case 57 -> 32;
            case 58 -> 16;
            case 59 -> 5;
            case 60 -> 61;
            case 61 -> 50;
            case 62 -> 46;
            default -> 3;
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
        Waypoints.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "4z\u0017R4\u0014(`\u0015\u000e.\u00008c^\u001f*\b>f\u0004R/\f+d^\u0149";
        objectArray[1] = "\u0011aD\u000b Z\r{FW:N\u001dx\rF>F\u001b}W\u000b3_\u0017=E@3[\u000baF\u000b?@\u001afO@|{\u0011tDI7N\u001c\u007fFh=K\u000b\u007fF";
        objectArray[2] = Boolean.TYPE;
        Waypoints.k[2] = "java/lang/Boolean";
        objectArray[3] = Void.TYPE;
        Waypoints.k[3] = "java/lang/Void";
        objectArray[4] = "^?T]\u0007t^?C\u0001\u000b{DtC\u001f\u000bnC\u0005\u0013BZ";
        objectArray[5] = "6vz\u0019Z\u00166vmEV\u0019,=m[V\f+L9\u0003\u0001";
        objectArray[6] = "eCc!??yYa}%+iZ*l\"8o\u001fwj9>c_c!\u001e/~Ema*";
        objectArray[7] = "|\u0013SZ\u001fpw\u001cB\u0015~~|\u0017FO";
        objectArray[8] = "\u001e2s-\u00172\u0000:ibp3\u0011!d8V5";
        objectArray[9] = "{\u0015\\'m\"g\u000f^{w6w\f\u0015js>q\tO'~'}IHpl#q\n\u0015~~.d\bRgkyC\u0006Byp>z\u0013";
        objectArray[10] = "Ox\u007f6lJSb}jv^Ca6{rVEdl6\u007fOI$mlwSS$wztZC~k6ZVMovkwPN";
        objectArray[11] = "QYj\u0000<\u0019MCh\\&\r]@#M\"\u0005[Ey\u0000\f";
        objectArray[12] = "k]7\r<'k] Q0(q\u0016 O0=vgq\u0017b";
        objectArray[13] = Float.TYPE;
        Waypoints.k[13] = "java/lang/Float";
        objectArray[14] = "o.v\t\u0003So.aU\u000f\\ueaK\u000fIr\u00140\u0012X\u000b";
        objectArray[15] = "\r\\^&]B\u0006SOi Z\u0015TF ";
        objectArray[16] = "= sg#8= d;/7'kd%/\" \u001a2{{a";
        objectArray[17] = "s}#\u000eE)xr2A)*vp0\u000e\u0005";
        objectArray[18] = "^$\u0004\\\u0013\u0004B>\u0006\u0000\t\u0010R=M\u0011\r\u0018T8\u0017\\\b\u001cA:M\u024d";
        objectArray[19] = "(=e\u0006d\"65\u007fI\u0006>1(";
        objectArray[20] = Double.TYPE;
        Waypoints.k[20] = "java/lang/Double";
        objectArray[21] = "L^LD\u001f\u0004PDN\u0018\u0005\u0010@G\u0005\t\u0001\u0018FB_D\u0004\u001cS@\u0005\u03ac";
        objectArray[22] = "s\u0013p5#\u0019o\tri9\r\u007f\n9x>\u001eyOd~%\u0018u\u000fp5\u001f\u0019q\u0003ri\u0002\th\u0015~u6";
        objectArray[23] = "wMMj\f\u001fkWO6\u0016\u000b{T\u0004'\u0012\u0003}Q^j\u0017\u0007hS\u0004\u023d";
        objectArray[24] = "\u0011Ji}\u000f0\rPk!\u0015$\u001dS 0\u00127\u001b\u0016}6\t1\u0017Vi}?*\u0011Tk2\u0013\u0016\u001bLz:\u0013\"";
        objectArray[25] = "k\u000b(>|3w\u0011*bf'g\u0012asb/a\u0017;>g+t\u0015a\u0180";
        objectArray[26] = "\u0002Q[Ys\u0006wqPVbI\niCQk\u0000b";
        objectArray[27] = "t\b\u0002~+;h\u0012\u0000\"1/x\u0011K36<~T\u0004>0#z\u000e\f?7`Z\u0014\f=8:r\u0015\u000b";
        objectArray[28] = "5]<0l}5]+l`r/\u0016+r`g(gy+0";
        objectArray[29] = "\u0015z`^`f\t`b\u0002zr\u0019c)\u0013~z\u001ffs^{~\nd)\u0547";
        objectArray[30] = "<\u0013QCYF<\u0013F\u001fUI&XF\u0001U\\!)\u0013^\u0000";
        objectArray[31] = "_0XM\"\"_0O\u0011.-E{O\u000f.8B\n\u001eV|~";
        objectArray[32] = "'\u001dC\\rH,\u0012R\u0013\u001aH\"\u001dA";
        objectArray[33] = "=\u001fS\u0011W%!\u0005QMM11\u0006\u001a\\I97\u0003@\u0011D ;CsSJ23\u0001G";
        objectArray[34] = "UjqLxhIps\u0010b|Ys8\u0001ft_vbL\u0455";
        objectArray[35] = "\u0001\rlWyU\u001d\u0017n\u000bcA\r\u0014%\u001agI\u000b\u0011\u007fWjP\u0007Qx\u001c\u007fT\u0007\u0011lWHO\u0002\u0010y*nT\u001a\u0016e\u001e";
        objectArray[36] = ":b\u0003\tUu'w[+\u0014x?q";
        objectArray[37] = "E\u007fh_o\u0001[wr\u0010\t\u0015\\vS_1";
        objectArray[38] = "&q$m+98y>\"H-<4\u0017bq>5";
        objectArray[39] = "LH}k\u0001jPR\u007f7\u001b~@Q4&\u001fvFTnk\u0012oJ\u0014h \u001d{FH4\f!zM^\u007f7\u0016m\u0010~";
        objectArray[40] = "LMoX\u0000zLMx\u0004\fuV\u0006x\u001a\f`Qw-EU";
        objectArray[41] = Integer.TYPE;
        Waypoints.k[41] = "java/lang/Integer";
        objectArray[42] = "-}%Q\u0006C&r4\u001eaA3y4UZ";
        objectArray[43] = "$n\u000bcAq8t\t?[e(wB._m.r\u0018cRt\"2\u00199Zh82;\"Ah/I\u0018$_w";
        objectArray[44] = "\u0015Qz\u0000\bJ\u000bY`OuZ\u000b";
        objectArray[45] = "{h:\u0018mLgr8DwXwqsUsPqt)\u0018~I}48@zW`isDzWp\u007f/\u0018ZOqt)dzWp\u007f/\u0005[";
        objectArray[46] = "m\u0019im6wm\u0019~1:xwR~/:mp#)rc*";
        objectArray[47] = "|; ~Dj|;7\"Hefp7<Hpa\u0001`e\u00114";
        objectArray[48] = "d>qTr;d>f\b~4~uf\u0016~!y\u00042K(`";
        objectArray[49] = "\fDx8\u00039\fDod\u000f6\u0016\u000foz\u000f#\u0011~?'[";
        objectArray[50] = "9&\u0000]#\u000b%<\u0002\u00019\u001f5?I\u0010=\u00173:\u0013]8\u0013&8I\u04e4";
        objectArray[51] = "f\u0016]B5\u001cz\f_\u001e/\bj\u000f\u0014\u000f(\u001blJO\u0018.\u0005zJy\u0003+\u0006{1N\u0005+\u001a";
        objectArray[52] = "<\u007f7by\f<\u007f >u\u0003&4  u\u0016!Ety#";
        objectArray[53] = "v2w)o\u0001_\u000bk3m]E\u001f{0&LB\f}u{JY\nq5o\u0001~\u001bl/aAJE";
        objectArray[54] = "\u000eFuDH-\u0012\\w\u0018R9\u0002_<\tU*\u0004\u001aa\u000fN,\bZuD\u007f6\u0014YA\u000fN,\bZu";
        objectArray[55] = "r%OQ\u0002{n?M\r\u0018o~<\u0006\u001c\u001cgx9\\Q\u0019cm;\u0006\u0518";
        objectArray[56] = "\u001d\u00181D-\b\u0001\u00023\u00187\u001c\u0011\u0001x\t3\u0014\u0017\u0004\"D>\r\u001bD0\u000f>\t\u0007\u00183D2\u0012\u0016\u001f:\u000fq0\u001d\u000e#\u0006:>\u0013\u001e3\r0\u000f\u000b";
        objectArray[57] = "}\u0015\n\u0014?Aa\u000f\bH%Uq\fCY\"FwI\u0018N$XaI>N?]|\u00008N$Xa";
        objectArray[58] = ";)\t]kF'3\u000b\u0001qR70@\u0010uZ15\u001a]xC=u\b\u0016xG!)\u000b]t\\0.\u0002\u00167~;?\u001b\u001f|";
        objectArray[59] = "\u001c_\u0001\rG?5f\u001d\u0017Ec/r\r\u0014\u000er(a\u000bQSt3g\u0007\u0011G?\u0014v\u001a\u000bI\u007f (";
        objectArray[60] = "ql:J\u0006@zc+\u0005lCno N";
        objectArray[61] = "I^\u0007cD2UD\u0005?^&EGN.Z.CB\u0014cW7O\u0002\u0012(X#C^N\u0004d\"HH\u0005?S5\u0014h";
        objectArray[62] = "@~#;kh@~4gggZ54ygr]Dd&4";
        objectArray[63] = "%\u000b\r1u$9\u0011\u000fmo0)\u0012D|k8/\u0017\u001e1f!#W\u0018zi5/\u000bDyh?>W#Yh?>+\u000fqc48\u001c\u0018";
        objectArray[64] = "Lfa4T\nLfvhX\u0005V-vvX\u0010Q\\$(\r";
        objectArray[65] = "E]=|\t9E]* \u00056_\u0016*>\u0005#Xg{fU";
        objectArray[66] = "4vaOF^6h(,ME)m~RT\u0003=Wr\u0000OZ";
        objectArray[67] = "i\u000b!k\u001c\fk\u0015h\b\u0017\u0017t\u0010>v\u000eQ`";
        objectArray[68] = "gH|Rlo\u0012hw]} sf|Vyz\u0007";
        objectArray[69] = "=}14\u0007\u001d!g3h\u001d\t1dxy\u0019\u00017a\"4\u0014\u0018;!%c\u0006\u001c7bx\\\u001a\u0006&|";
        objectArray[70] = "\u0011\u00004peP\u001a\u000f%?\u0006]\u000f\t";
        objectArray[71] = "y!;A\u0001\u000be;9\u001d\u001b\u001fu8r\f\u001f\u0017s=(A\u0012\u000e\u007f}\u000e\u001a\u0000\u0016s!\u0014\u000e\u0010\u0015W\u0003\u0015";
        objectArray[72] = " SA2\t&<ICn\u00132,J\b\u007f\u0017:*OR2\u001a#&\u000fCj\u001e=;R\bn\u001e=+DT2>%*ORN\u001e=+DT.?";
        objectArray[73] = "8$\tFw\u0017$>\u000b\u001am\u00034=@\u000bi\u000b28\u001aFd\u0012>x\b\rd\u0016\"$\u000bFf\r:;\u000f\u0006aL\u001a9\n\u001di\u0007\u00149\u0003\u0005d\f3";
        objectArray[74] = "IN^F8f\tIK6\u0165[IN^F8f\tIK";
        objectArray[75] = "\u0013c\u0017Bg?P{W\r\u0019nCs5Ms\\Bc\u0012Q\u007fhT\u001fW\r%l]\u007f\u0003\u000bw=U\u001fTQg`\u001eu\u000e\rg9/";
        objectArray[76] = "\r_,BR6P\f`LEFJ\u000b5CQ\u0001Zb=LE\u007f\n\u000b0\u000f@64[lC@(D\u0006?\u000fN?4";
        objectArray[77] = "P\\$w^l\u0010\u0004%3'9\rG&jK\u000bY\u0003|7'l\u0007Y<t\u0017,_Xx\rK.\u0019\u0002xdFm\u001cKF";
        objectArray[78] = "\u0019D?l)Q\u001c\u001d;`$?J\u00172s ?\u0019E?r*\u000eO\u0016b(\"?\u0019J4k \u000f\u001f\u0000-n<?\u001a\u001b#uwU@G#,F";
        objectArray[79] = "`\b\"\tM\u0012fB;\fQ\"6U7+WX8^$/JN%XK\u0019D\u001faR7O\u0010E!8'\u0002R\u001bgQ*AWRY";
        objectArray[80] = "n\u0007F2g\f3H\u0012)o59VE&abn\u000f\u0018z\r\fgYX(4Q(\rC ";
        objectArray[81] = "\u001aH\u0012\u0013hbZ\u0010\u0013W\u00117GS\u0010\u000e}\u0005\u0013\u0017KP\u0011>XVIWx3\u001bS\u0000i} S\u0016N\u0000pcV_p\u0005c+\u0013\u0011\u0019\b .Z/@\u000es(S\u001f\u0000Vrl*";
        objectArray[82] = "\tfR{V-\u001d&\u0003*8v\u0005:[\u007fQz<4[oU\u001c[<V|[{\u0002m\\}8";
        objectArray[83] = "`03a\u0011T h2%h\n1:5w?]kjh\u001b\u0004\u0016)nor\tU,'";
        objectArray[84] = "2\u0012x\fRC7K|\u0000_-fJvr\u0007LuK+\u0018]\u0010u\u0012\u001a";
        objectArray[85] = "\u0019\u007f\u0013\u0014Dc\u001ak\u000e\u0005!9\\O\u0005\u0010K<Jnc@@1Ia\u0004\u0019\u0011;H\u0002";
        objectArray[86] = " ^$M\u0004(4\u000b+W4%3K\u0002NH0?G\u001c[]!=78][0:\u000e>DPw^";
        objectArray[87] = "(\u0011q2kX<Q c\u0005\u0017*Na6B\u0007C\u0013}2k\n$J,8ji(\u0011q2kX<Q c\u0005";
        objectArray[88] = "y9fV\u000fq\u007f9f\u0011a\u056d\u0014\"iY\u0013zj%,D\u0001";
        objectArray[89] = "=\u001br/\u0001>.Ck.q)=Il\u0001\u00165GLa2H{.A\"7\u0001E+RjrO,&\u0011o;q)5Y*u\u0018$v\\cK\u001d7>\u0019-\"\u0010t;P\u0013'\u0003<~\u001ez*@97 \u007f9\b|yIrz\r5G\u0019r\"\u001f& @#(\u001eE~Az%\u0012\"'\u0010p$q>=\u001a/q\nt(PvKK$9G\"!\u0011x9\u001e\u0013";
        objectArray[90] = "(sJ)L\u0006,+\u0017\u007f\u000bjv3Kr\u0010\u0003uI\\iLV+2\u0016|\u0006\u000f\u0011";
        objectArray[91] = "\u0004<FBnG\u0003>\u0019B\u0013C\r#\u001a@\u007fqYgE\u001b,&\tn\u001c\u0019bBPnG\u001d\u0013\u001c\u0001!\u001d\u0016yF]!D'";
        objectArray[92] = "q)L\u0000I*wcU\u0005U\u001a$cL\u0006tf2xC\u0016/s'$\u001d\u0013S%s~]yCh1 \u001b\u0010N+4i%\u0015]cq'L\u0018\u001ef8\u0019^\u0003\u0015&rb\u0014\u0016_\u007fH D\u0010Ay/y\u0015\u001a@\u001a$k\\@\u0011s)(Y\t/";
        objectArray[93] = "ID`U4u\u001f\u0010:\u0015^gGQ8\u0004\"\tID`U4u\u001f\u0010:\u0015^0JE-S'p[S0\u0003^`O\u0016e\u0007\"6\u001bL%m";
        objectArray[94] = "k|{\rVh|!j\u0014i\u03ca\f#8\r\u0012=f4e\u001c\u000b";
        objectArray[95] = "\u0001\\\u0002\u0000D\r\u0016\u0001\u0013\u0019{\u0191f\u0007D\u0017\u001c\u0007\u001cT\u0003\t\ng";
        objectArray[96] = "6-\u001fb5\u000e0-\u001f%[\u051a[6\u0010m)\u0005%1Up;";
        objectArray[97] = "]}l\u0007\u001fE\u000114\u0002o\u0014\u0019\f7\u0010oL\u0003(?\u001f\b\u0015R\">|";
        objectArray[98] = "Sl\n\u0012^bUl\nU0\u03ea>w\u0005\u001dBi@p@\u0000P";
        objectArray[99] = "\n4$O|sO=gA\u0003m\u000e\"\u001e\u0000b\u007fK7tLl\u007f\u0011^#\\i-\u001a4oRiwsc\u007fW;|\u0019/qWa\u0015";
        objectArray[100] = "-C*mC\t?H8>;\u00149_\b<_\u00069#k4QC=I':Q\u0019T";
        objectArray[101] = "+}Al\rtuu\u0015?R\fjs\u0006F\u000bphu\u000e\u0003[e-{\u0011{\u0005my(N\u0003";
        objectArray[102] = "J'\u0016=6L\b=\u0005?n*\u001c!\u0000\u0018)Q\u000f+\u0019\u001d3L\u000f\u0016\u001158G\t!\u0006Sm\u001a\u001a5\u001ackP\u00030\u0006S";
        objectArray[103] = "/\u0000B`/5+X\u001f6hY]}h\u0000Y\u0002\u0016\u0003\u00157/cz\u0007Mjy$";
        objectArray[104] = "ATbg\u0019>\u0010\u00014.bh\u0012\u001d&\u0017_o\u0015U3}\u0013a\u0015\u000fZ";
        objectArray[105] = "z:Ix\f^#:\u0012|}_~wO!\u0011m/0\u0013yE:zd\u0012~\u0017F,0H>}P\"1\u001ey\u0002\u0002\u007ftIF";
        objectArray[106] = "Af3UHdHa6\u0013,`K{QMA~K\\|KG\u001b\u001ffdCO|F7nB,|G9uISu@<3-";
        objectArray[107] = "Is=*\u0019`\u0014u=+\u001b\u0005\n\"?p\u0002y\u001d5\u000b|\u0005y\u0011)?jy<Ms;c\u0019hK!jky?\u001117 \u0013eM1n\u0011";
        objectArray[108] = "\f\u000btmzFPG,h\n\u0017Hp7{p\tTM-z\nOR^'um\u0016\u0003T&\u0016";
        objectArray[109] = "X$S\"\u0007\u0015\tq\u0005k|E\u000ff-?\fYf$\n;\u0012F\u0001}[1\u0013%";
        objectArray[110] = "/7}oosnr\"&V.-ga~*(+\n%.n?*:t{8vQ";
        objectArray[111] = "<\u00157.\u0018E|M6ja\u001bm\u001f186L7OmT\r\u0007uKk=\u0000Dp\u0002";
        objectArray[112] = "#\u001d,\u001b5%h\u0012qN5Fu\u001c0{9 v\u001c6L.}Vq6\u001a5\"j\n%B,#\u001a";
        objectArray[113] = "yhn9hL;r};0*/nx\tcL!g`>DM&\u007f^:lF-yi-\n\u0013pj}1:\u0015:sx-\n";
        objectArray[114] = "g\u001f<6H1'G=r1d:\u0004>+]Vn@dt110\u001a$5\u0001qh\u001b`L\u0001f5\u0002'|A>4F^";
        objectArray[115] = "g VAPJ7sS\u001e+\u0293\u0007.JDNI9qM@\u0012+";
        objectArray[116] = "5mR&\u001c81eV:&/9g\u0012&a?P2\u0002*O;<\u007fR1\u001aQ5mR&\u001c81eV:&";
        objectArray[117] = "\u0012\u0001\u000eo\u0002)NMVjrv@Aws\u001bu@Q3+N$VM\u0003w\u0002|S=";
        objectArray[118] = "%\u000eQ\u0005\u0005\u00156VH\u0004u\u00042ZQ\u0007u\u0011%ZJ\u0005L\u0017<Q\raO\u000f!R\u0001\u000b\u0015S!\u000b0";
        objectArray[119] = "X96v\u0010<\u001b!v9n\u007f\t9\u0011m\ny\tEre\u0004<\r/>k\u0004fd\u007f.z\t5\u000e%rzP\u0004";
        objectArray[120] = "}?2EtQ{?2\u0002\u001aQ\u0010&f\u0005*^o/sFx8r!<\n|G{4\u007fX\u001a";
        objectArray[121] = "G\u001f?^'AB\u00194QL\u0015G\u001a\u000f\u0005-\u0016\u0013\u001feI#\u0016Iv6Y%\u0012H\u0011o\b/\u0013+";
        objectArray[122] = "h.H6\u000f]4b\u00103\u007f\f,T\u00181\u001f\u0000-\u0012L,\u0016\u00034u\u0015}\u001c\u0002W";
        objectArray[123] = "\u0014t51%C]i-g\u0014Y\tp-?xkX5re/<Ym'`}V\u0015c':\u0014";
        objectArray[124] = "LEJ#L\u0001K\u0006Kxs\u0003\u0016\u0015O-$TII\u0013A\u0002R\u000f\tB \b\u0015\r\u0003";
        objectArray[125] = "\u0011IF'\u00142\u001b\t\u0007*o\u0574cD_y\u0015tS\u0004\u0007xQ\r";
        objectArray[126] = "5W]9hE~X\u0000lh&cVAYd@`VGns\u001c@;\u0004=kXcU\u0001doTn;";
        objectArray[127] = "9\u000b\u001a\u0003b\u0018?ZGW\u000fD0L@\bcva\u0000\u001a^1!9S\u001c\nr@>QC\n\u000f";
        objectArray[128] = "\u0015\u0017Cy8VB]\u0014 DS\u0013\u0011sw>B\u0013\u0017iBDU\u0011P\u0010p8\u0003E\nP\u001a";
        objectArray[129] = ":Ita[Ss\u000fl5W,/rc3\b\u0014i\u000e5gRT\u0003\u001bea\rF\u007fM1;M,";
        objectArray[130] = "?\u0014g3'z?\\8cHh7\r=r0}7\t=b9\u00145U*w5q1Z`iHo7^g33%\"\u0014>\t0%<\u001a&l4*v\u0004[";
        objectArray[131] = "ZbA\"SSP%C(:WF!Y4Ve\u0017g\u0004k\u00012[%A:\u000bM\u00128Yl:";
        objectArray[132] = "\u0002B0\u0004k<\u0004H-\u0015\u0013\u0176mL/\u0000izSJ%\u001dx";
        objectArray[133] = "\u000fG\bL'iDHU\u0019'\nXL\u000e\n=\n\u000f@\u0002\u0018$lMZ\u0011\u001a|\n";
        objectArray[134] = "D\u0010lD\u0018\u0015M\u0017i\u0002|\u0005N\r\fU\u0018\u0017Nq*\r\r\u0014^\u0014.\u0002G\n#";
        objectArray[135] = "?J\u0010\".\t;EZ<S'\u00162'\\+]6\u0005\u001c9/R|\u001b";
        objectArray[136] = "l\u0006t\u007fB\u0001)\u000f7q=\u0006n!+uA\u0016\u0015U/dS\u0004r\f~nRg";
        objectArray[137] = "\t\tJ2{'\u001aQS3\u000b1\u0015^+lj\"\u0014\u0003A66\"M2";
        objectArray[138] = "[J\bO<Y\u0018RH\u0000B\u000e\nJ/T&\u001c\n6L\\(Y\u000e\\\u0000R(\u0003g";
        objectArray[139] = "T.S\u0014A4GvJ\u00151#T|M4P)C\u0015\u0002\u0017S5W%BORq.%U\u0012K6\u001ee\r\u0013\u000fOUo\bL\u000b4\u001fzB\u00151uOkUA[/\u0013k\fp";
        objectArray[140] = "\u001eb5\u0011c\u0013\u001dv(\u0000\u0006GMc\u0003\u0015cE v*A>B\\ ~\u001b~(";
        objectArray[141] = "i!>dP_nb??o]3q;j8\nl,`\u0006\u0014\r=u-h\u0011_\"{";
        objectArray[142] = "\u0007\u0010\u0019/[!EK\u000b} \u03d77\u001c\u0015.Z9\u0007\\M/\u001e@\u0006A\u0013%J,K\u0011\bp ";
        objectArray[143] = "*\u0010\r\u000f^q,\u0010\rH0\u0486G\u000b\u0002\u0000Bz9\fG\u001dP";
        objectArray[144] = "E\u001d4y Z@\u001b?vK\u0006U\u0019~v7\u0000St:&s\u0017RDks%^)";
        objectArray[145] = "\nc\u001d(\u001cs\u000fx\u00142#n\\c\u0011(O\\\u000e$H\u007f\u0012\u000b\u0001x\u00135Z;A \u0012q#";
        objectArray[146] = "|Aj.\u0019>h\u0014e4)3oTS)O0oRd>)&9Im4R5aPlD";
        objectArray[147] = "=\u0015\u000f2\u000bl;\u0015\u000fue`P\u000e\u0000=\u0017g.\tE \u0005";
        objectArray[148] = "T8K%\u0000a\u00111\b+\u007fjK.\u000b&$jQR\u000fj\u0019\u007f\u0014nN/F6-";
        objectArray[149] = "t\n\u001d\u0018^\u0013j\u0001E\u00027Y\u0016\n\u0015\\\u000f\u001fj\\A\u0006Ou\u007f\fGY]\t)X\u001d\u00197";
        objectArray[150] = "\u0007y;x;\u0016G!:<BCZb9e.q\u000e&c3B\u0016P|#{rV\b}g\u0002";
        objectArray[151] = "\u000e\u001e$\u0012\u000f0NF%Vvn_\u0014\"\u0004!9\u0005D|h\u001arG@x\u0001\u00171B\t";
        objectArray[152] = "y]4^^\u0014j\u0005-_.\u0017y\u00017WE\u0013_\u0001\u000eQT\u0002n\u0000U\nI\ry\u001feJ\u0011\f=fl\u000b\u001e\u0016f\u001dn\\H\u001ehf";
        objectArray[153] = "'\u0003O/+\u0007!\u0003OhE\u01f4J\u0018@ 7\f4\u001f\u0005=%";
        objectArray[154] = "\fi\u0012qGP\ni\u00126)\u04eaar\u001d~[[\u001fuXcI";
        objectArray[155] = "\u001c}J%$IBu\u001ev{1^\u007f\u001c.&1\u0014y\u0014#!]Y)\u000fvK\u0000Hu\u001c 'M\u0018nIJrXC(\u0011,1\u000fTm\tJ";
        objectArray[156] = "\u0004~\u001f/1k\u0007j\u0002>T?W\u007f7%/P\nd\r8-`J<\f|T";
        objectArray[157] = "iiPt\u0010\b7a\u0004'Op,z\u0006}\u0004\u00149|\u0002\u001bN\u001d1i\u0005w\u0003M*<o*\u0012\u00119j\u0003gB\nl\u0000Vr\u0019L4f\u0015%\u000e\t,\u0000";
        objectArray[158] = "ts9Pt)v$oXzR##dM}\u0005ty5\u0012\u0011c #`C}.p85";
        objectArray[159] = "\u001e9\u0017v E\u0019z\u0016-\u001fGDi\u0012xH\u0010\u001a;M\u0014&\u0011Ot\u000b-zD\u001fc\u0018";
        objectArray[160] = "a\\+.\u0002/eT/28(`U\u007f?f/`O{C\t+e[|/D{~\u000e\u0016";
        objectArray[161] = "\u0014\u0013\nQ.\nJ\u001b^\u0002qrU\u0007N^\u0004\u001bQ\u0000TNAKDEZQ9\u0015L\u0011\t\u000eA";
        objectArray[162] = "x\u007f3Xpo$*cOcV$*%Hj:\u0016~h\u00144fA9)\u0019a<0,hBkV";
        objectArray[163] = "z3.FFRxdxNH)-cs[O~z9\"\u0005#\u0018.cwUOU~x\"";
        objectArray[164] = "Cn\u007f\rBe\b-~t\u0006gNH{\u001b\u0012n_x\u001cM\u001cc\\w{\u0014Mi]\u0014&\u0015\u0003m\u0003~|I\u000342";
        objectArray[165] = "\u0006\n\u0007yC~\u0000\n\u0007>-\u03a1k\u001fO\u007f\u0011z\b\u000fWcW";
        objectArray[166] = "\u0005eznY\u001c\u0002&{5f\u001e_5\u007f`1I\u0001b'\f]\fR?$tX\u0017[%";
        objectArray[167] = "\u001aU`\tX\u000f\u001f\u0007\u007f\u0007*\u0004\f\u0017o\u0007F6ZR1X\u0017a\u001a\u00115\\\u0010\u001aP\u0004\u007f\u0005*";
        objectArray[168] = "\u000f\u0010\u000f\u00194$\t\u0010\u000f^Z\u046eb\f_X\")\u001d\u0005X]d";
        objectArray[169] = "saygL>)na!UQ/ck\u001bA#33%rL`6z\u001bw_(s4rz\u001c-:\nwiThtcz*Q!J";
        objectArray[170] = "\u0011ki:\n6\u0012\u007ft+obBjU6\n`Imx0\t\r\u0010*$,\u001f=Lf|)o";
        objectArray[171] = "<gd\u0007\u0002\u00100m:\fiI&pU\u0002\rU-\fp\u0011S\u0014zw:\u0004\u0019M@";
        objectArray[172] = "\u000f\u0016=]C&X\\j\u0004?\u0427d\u0007,U\\0\u000ePf\u0002\u0005";
        objectArray[173] = "p\u0006e$U|<\u001blx9ma\u0005R\"_S\f\u0002my\u00058wHx3\\\u0002";
        objectArray[174] = ">Y\"H\u000fJ,R0\u001bwW*E\u001d\u001d\u00068zX4H\u001eR6V4\u0012w";
        objectArray[175] = "\u0014Q\u0007\u0006&W\u0012Q\u0007AH\u043ayS\\C:A\u001f\u0016U\u00004>";
        objectArray[176] = "\u0001@x7b9\u0007@xp\f\u03f6lU010=\u000fE(-v";
        objectArray[177] = "Uh\r4k'Sb\u0010%\u0013R:iM>a{Dn\b#s";
        objectArray[178] = "\u007f\u0004xZ\u0010\u0011jE#Pz\u0005l\b)Q\u00167>Mp\u000bD`1\u0013+L\u0003PqK*\bz";
        objectArray[179] = "\u0001\u001cQ=.g\u0007\u001cQz@\u04f2l^Y8)s\u0006\u0004\u0011'8>";
        objectArray[180] = "\bF\u0006goS\fILy\u0012i06+T\u0012NA\u0006\tdwJNL\u0017";
        objectArray[181] = "<e\u0013m-5o\"\r{M 2$ c<789\u0019v6\u00018\"$g712\"\u007fc\"rg2\u00035v('X\u0013c})4e\u0016ev&_";
        objectArray[182] = "|\u0017%co\u0014x\u0018o}\u0012\u001eiZ\u000eRXq\u007f\\n!(\n5I$x\u0012";
        objectArray[183] = "-z?\u007f&R+z?8H\u0239@8`96[.|bl/W@";
        objectArray[184] = "\u0005\u001eL\b6\u001b\u0000\u0005E\u0012\t\r_\u000fD\u0003^X\u000f^\u001comX\u0004\u000eMVk\tYZ";
        objectArray[185] = "J&\u000e\"\u000fFO=\u000780[\u001c&\u0002\"\\iKaY|\u0000>\u001d(\u001b|\u000eW\u0010k\u001e50";
        objectArray[186] = "\u000bQ^\u001aa:K\u0011\u0000\u001aj^m-k\"@^\u000bQ^\u001aa:K\u0011\u0000\u001aj";
        objectArray[187] = "QK%G6S\t\u00168\f0o\u0007K92f\u0013\u0012G5,s\u0006\u0003EENfP\u0007I=\u0010n\u0004T\u0016E";
        objectArray[188] = "3!/Z]d53j\u0004ez>NlZ\u0004}j\"k\u0019\u0005&";
        objectArray[189] = "hfF\u001ecKn,_\u001b\u007f{>;S)b\u001d-\u0016B\u0006j\u001b-VC\u0015|Bo?NVy\u000bQ";
        Object[] objectArray2 = objectArray;
        objectArray[190] = "ML/CXJ\u0015\u00112\b^v\u001bL3<\u001b\u001f\fA.\u0018\u001avM\u001e-\u0013\rG\u001bMpI\u0005v";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Waypoints.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Waypoints.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Waypoints.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Waypoints.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Waypoints.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Waypoints.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Waypoints.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Waypoints.o(clazz3, string2, clazz2)) != null) {
                    Waypoints.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Waypoints.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Waypoints.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Waypoints.D(559442392226335L, 0L);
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
        Method method = Waypoints.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Waypoints.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Waypoints.C(l, l2);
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
                clazz3 = Waypoints.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Waypoints.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Waypoints.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Waypoints.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Waypoints.D(559442392226335L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Waypoints.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Waypoints.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Waypoints.D(559442392226335L, 0L);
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
            if (c == 'y' || c == 'K' || c == '\u00cf' || c == 'x') {
                field = Waypoints.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Waypoints.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Waypoints.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Waypoints" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Waypoints.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Waypoints.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Waypoints.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


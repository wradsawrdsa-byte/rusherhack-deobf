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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1807;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.Rusherhack$115;
import org.rusherhack.client.impl.RusherhackImpl42;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$306;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoNametag
extends ToggleableModule {
    private final NumberSetting<Float> decrypt9;
    private final EnumSetting<Rusherhack$306> field129;
    private final BooleanSetting field322;
    private final ListSetting<class_1299<?>> invoke2;
    private final BooleanSetting field444;
    private final NumberSetting<Float> field29;
    private final NumberSetting<Integer> field158;
    private final Timer field499;
    private int field625;
    private final BooleanSetting field590;
    private final BooleanSetting string40;
    private final ListSetting<class_1299<?>> field347;
    private final BooleanSetting invoke3;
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
     * Exception decompiling
     */
    @Subscribe
    public void invoke103(EventUpdate var1_1) {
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

    @Override
    public void onEnable() {
        long l = a ^ 0x746D026CD35L;
        this.field625 = -1;
    }

    private static /* synthetic */ boolean lambda$onUpdate$3(class_1799 class_17992) {
        boolean bl;
        block8: {
            block9: {
                long l = a ^ 0x75A912D12AECL;
                int n = RusherhackImpl33.field535();
                try {
                    try {
                        try {
                            bl = class_17992.method_7909() instanceof class_1807;
                            if (n == 0) break block8;
                            if (bl) {
                            }
                            break block9;
                        }
                        catch (class_151 class_1512) {
                            throw AutoNametag.a(class_1512);
                        }
                        if (class_17992.method_58694(class_9334.field_49631) != null) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1513) {
                        throw AutoNametag.a(class_1513);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1514) {
                    throw AutoNametag.a(class_1514);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0xF563BCF2E26L;
        return this.field129.getDisplayValue();
    }

    public AutoNametag() {
        super(RenderImpl3.field201("t-A7{9X=A9R"), "Automatically rename entities nearby", ModuleCategory.MISC);
        block16: {
            Rusherhack$115 c_A6BD67;
            Iterator iterator;
            Iterator iterator2;
            AutoNametag module_2A3B58;
            block14: {
                RusherhackImpl42 c_BAE75E;
                block15: {
                    boolean bl;
                    RusherhackImpl42 c_BAE75E2;
                    block12: {
                        int n;
                        block13: {
                            long l = a ^ 0x217F6B5A9713L;
                            module_2A3B58 = iterator2;
                            long unused0 = 0x27E966684A16573AL ^ l;
                            long unused1 = 0x2213A9BD330D156CL ^ l;
                            AutoNametag module_2A3B582 = module_2A3B58;
                            long unused2 = 0x15B0EDF612F40C2CL ^ l;
                            module_2A3B58.field129 = new EnumSetting<Rusherhack$306>(RenderImpl3.field201("<enc:6766260e>"), Rusherhack$306.WHITELIST);
                            AutoNametag module_2A3B583 = module_2A3B58;
                            long unused3 = 0x145CF22E94E5E712L ^ l;
                            class_1299[] class_1299Array = new class_1299[3 >> 1];
                            class_1299Array[3 >> 2] = class_1299.field_6119;
                            module_2A3B582.invoke2 = new EntityTypeListSetting("Whitelist", class_1299Array).setVisibility(() -> {
                                long l = a ^ 0x59B39107928EL;
                                return ((Rusherhack$306)((Object)((Object)this.field129.getValue()))).equals((Object)Rusherhack$306.WHITELIST);
                            });
                            AutoNametag module_2A3B584 = module_2A3B58;
                            long unused4 = 0x402D59E2C84D195AL ^ l;
                            class_1299[] class_1299Array2 = new class_1299[3];
                            class_1299Array2[3 >> 2] = class_1299.field_42460;
                            class_1299Array2[2 ^ 3] = class_1299.field_42456;
                            class_1299Array2[2] = class_1299.field_42457;
                            module_2A3B584.field347 = new EntityTypeListSetting(RenderImpl3.field201("w4T;^4\\+A"), class_1299Array2).setVisibility(() -> {
                                long l = a ^ 0x6271A7909B10L;
                                return ((Rusherhack$306)((Object)((Object)this.field129.getValue()))).equals((Object)Rusherhack$306.BLACKLIST);
                            });
                            AutoNametag module_2A3B585 = module_2A3B58;
                            AutoNametag module_2A3B586 = module_2A3B58;
                            long unused5 = 0x365EE91374ED2A26L ^ l;
                            long unused6 = 0x1687464B8746CFFFL ^ l;
                            module_2A3B586.field590 = new BooleanSetting("IgnoreNamed", RenderImpl3.field201("<enc:9a168bc>"), (4 ^ 5) != 0);
                            AutoNametag module_2A3B587 = module_2A3B58;
                            long unused7 = 0x7C341811D1343F9BL ^ l;
                            module_2A3B585.field158 = new NumberSetting<Integer>("Delay", 3 >> 2, 3 >> 2, (int)20);
                            AutoNametag module_2A3B588 = module_2A3B58;
                            long unused8 = 0x70A721B06615C1F9L ^ l;
                            module_2A3B587.field29 = new NumberSetting<Float>(RenderImpl3.field201("g9[?P"), Float.valueOf(3.0f), Float.valueOf(0.1f), Float.valueOf(6.0f));
                            AutoNametag module_2A3B589 = module_2A3B58;
                            long unused9 = 0x5B740C345388218BL ^ l;
                            long unused10 = 0x91222F0D7DD88E4L ^ l;
                            module_2A3B585.string40 = new BooleanSetting("Swap", RenderImpl3.field201("<enc:3f2b55f8>"), 3 >> 1);
                            AutoNametag module_2A3B5810 = module_2A3B58;
                            long unused11 = 0x2C361DF893D82094L ^ l;
                            long unused12 = 0x20020D57D202EA17L ^ l;
                            module_2A3B585.field444 = new BooleanSetting("Silent", RenderImpl3.field201("<enc:400b61cc>"), (2 ^ 3) != 0);
                            AutoNametag module_2A3B5811 = module_2A3B58;
                            long unused13 = 0x73A546DC9E5EA2B9L ^ l;
                            long unused14 = 0x30E3D5426A95D7EFL ^ l;
                            module_2A3B585.invoke3 = new BooleanSetting("Return", RenderImpl3.field201("<enc:6ddf4303>"), 3 >> 1).setVisibility(() -> {
                                boolean bl;
                                block5: {
                                    block6: {
                                        long l = a ^ 0x520A7CC0E105L;
                                        int n = RusherhackImpl33.field192();
                                        try {
                                            try {
                                                bl = (Boolean)this.field444.getValue();
                                                if (n != 0) break block5;
                                                if (!bl) {
                                                }
                                                break block6;
                                            }
                                            catch (class_151 class_1512) {
                                                throw AutoNametag.a(class_1512);
                                            }
                                            return (2 ^ 3) != 0;
                                        }
                                        catch (class_151 class_1513) {
                                            throw AutoNametag.a(class_1513);
                                        }
                                    }
                                    bl = false;
                                }
                                return bl;
                            });
                            int n2 = RusherhackImpl33.field192();
                            AutoNametag module_2A3B5812 = module_2A3B58;
                            long unused15 = 0xDB382A6CAB3428FL ^ l;
                            module_2A3B5812.field322 = new BooleanSetting("Rotate", (2 ^ 3) != 0);
                            AutoNametag module_2A3B5813 = module_2A3B58;
                            long unused16 = 0x5E7FEDD53901B3C6L ^ l;
                            module_2A3B5812.decrypt9 = new NumberSetting<Float>(RenderImpl3.field201("f(P=Q"), Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
                            AutoNametag module_2A3B5814 = module_2A3B58;
                            module_2A3B58.field499 = new Timer();
                            module_2A3B58.field625 = -1;
                            Setting[] settingArray = new Setting[2];
                            settingArray[5 >> 3] = module_2A3B58.field444;
                            settingArray[4 ^ 5] = module_2A3B58.invoke3;
                            module_2A3B58.string40.addSubSettings(settingArray);
                            Setting[] settingArray2 = new Setting[4 ^ 5];
                            settingArray2[5 >> 3] = module_2A3B58.decrypt9;
                            module_2A3B58.field322.addSubSettings(settingArray2);
                            Setting[] settingArray3 = new Setting[8];
                            settingArray3[3 & 4] = module_2A3B58.field129;
                            settingArray3[5 >> 2] = module_2A3B58.invoke2;
                            settingArray3[2] = module_2A3B58.field347;
                            settingArray3[3] = module_2A3B58.field590;
                            settingArray3[4] = module_2A3B58.string40;
                            settingArray3[5] = module_2A3B58.field322;
                            settingArray3[6] = module_2A3B58.field29;
                            settingArray3[7] = module_2A3B58.field158;
                            module_2A3B58.registerSettings(settingArray3);
                            long unused17 = 0x3C56484CEB51E9C8L ^ l;
                            long unused18 = 0x55AB9A2EF70B10BFL ^ l;
                            RusherhackImpl42 c_BAE75E3 = new RusherhackImpl42("autonametag", RenderImpl3.field201("B0\\,P4\\+A"));
                            n = n2;
                            long unused19 = 0xDD931EC8BD0A9B2L ^ l;
                            long unused20 = 0x2B8363339B12ED99L ^ l;
                            c_BAE75E2 = new RusherhackImpl42("autonametag", RenderImpl3.field201("W4T;^4\\+A"));
                            try {
                                bl = c_BAE75E3.getFile().exists();
                                if (n != 0) break block12;
                                if (!bl) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw AutoNametag.a(class_1512);
                            }
                            RusherhackImpl42 c_BAE75E4 = c_BAE75E3;
                            c_BAE75E4.read(c_BAE75E4);
                            iterator2 = c_BAE75E4.field273().iterator();
                            iterator = iterator2;
                            while (true) {
                                if (!iterator.hasNext()) break;
                                c_A6BD67 = (Rusherhack$115)iterator2.next();
                                try {
                                    iterator = iterator2;
                                    module_2A3B58.invoke2.add(c_A6BD67.field512());
                                    if (n == 0) {
                                        continue;
                                    }
                                    break block14;
                                }
                                catch (class_151 class_1513) {
                                    throw AutoNametag.a(class_1513);
                                }
                            }
                        }
                        try {
                            c_BAE75E = c_BAE75E2;
                            if (n != 0) break block15;
                            bl = c_BAE75E.getFile().exists();
                        }
                        catch (class_151 class_1514) {
                            throw AutoNametag.a(class_1514);
                        }
                    }
                    try {
                        if (bl) {
                            RusherhackImpl42 c_BAE75E5 = c_BAE75E2;
                            c_BAE75E = c_BAE75E5;
                            c_BAE75E5.read(c_BAE75E5);
                        }
                        break block16;
                    }
                    catch (class_151 class_1515) {
                        throw AutoNametag.a(class_1515);
                    }
                }
                iterator = c_BAE75E.field273().iterator();
            }
            iterator2 = iterator;
            Iterator iterator3 = iterator2;
            while (true) {
                if (!iterator3.hasNext()) break;
                c_A6BD67 = (Rusherhack$115)iterator2.next();
                iterator3 = iterator2;
                module_2A3B58.field347.add(c_A6BD67.field512());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onDisable() {
        block13: {
            int n;
            block15: {
                int n2;
                block14: {
                    class_746 class_7462;
                    block12: {
                        long l = a ^ 0x28EA2E05C814L;
                        n2 = RusherhackImpl33.field192();
                        try {
                            try {
                                class_7462 = Globals.mc.field_1724;
                                if (n2 != 0) break block12;
                                if (class_7462 == null) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw AutoNametag.a(class_1512);
                            }
                            class_7462 = this.invoke3.getValue();
                        }
                        catch (class_151 class_1513) {
                            throw AutoNametag.a(class_1513);
                        }
                    }
                    try {
                        try {
                            n = ((Boolean)((Object)class_7462)).booleanValue();
                            if (n2 != 0) break block14;
                            if (n == 0) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw AutoNametag.a(class_1514);
                        }
                        n = this.field625;
                    }
                    catch (class_151 class_1515) {
                        throw AutoNametag.a(class_1515);
                    }
                }
                try {
                    try {
                        if (n2 != 0) break block15;
                        if (n == -1) break block13;
                    }
                    catch (class_151 class_1516) {
                        throw AutoNametag.a(class_1516);
                    }
                    n = this.field625;
                }
                catch (class_151 class_1517) {
                    throw AutoNametag.a(class_1517);
                }
            }
            InventoryUtils.setHotbarSlot(n);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x58FD;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoNametag", exception);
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
            AutoNametag.c[n2] = AutoNametag.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoNametag.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoNametag" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6DCD;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoNametag", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoNametag.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoNametag.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoNametag" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 22;
            case 1 -> 5;
            case 2 -> 28;
            case 3 -> 40;
            case 4 -> 63;
            case 5 -> 23;
            case 6 -> 11;
            case 7 -> 17;
            case 8 -> 6;
            case 9 -> 10;
            case 10 -> 29;
            case 11 -> 20;
            case 12 -> 61;
            case 13 -> 21;
            case 14 -> 26;
            case 15 -> 39;
            case 16 -> 36;
            case 17 -> 27;
            case 18 -> 55;
            case 19 -> 15;
            case 20 -> 56;
            case 21 -> 42;
            case 22 -> 33;
            case 23 -> 0;
            case 24 -> 43;
            case 25 -> 58;
            case 26 -> 35;
            case 27 -> 51;
            case 28 -> 59;
            case 29 -> 2;
            case 30 -> 45;
            case 31 -> 4;
            case 32 -> 16;
            case 33 -> 24;
            case 34 -> 38;
            case 35 -> 60;
            case 36 -> 54;
            case 37 -> 46;
            case 38 -> 52;
            case 39 -> 37;
            case 40 -> 44;
            case 41 -> 41;
            case 42 -> 9;
            case 43 -> 34;
            case 44 -> 3;
            case 45 -> 19;
            case 46 -> 48;
            case 47 -> 8;
            case 48 -> 30;
            case 49 -> 49;
            case 50 -> 57;
            case 51 -> 14;
            case 52 -> 50;
            case 53 -> 12;
            case 54 -> 13;
            case 55 -> 1;
            case 56 -> 62;
            case 57 -> 31;
            case 58 -> 47;
            case 59 -> 7;
            case 60 -> 53;
            case 61 -> 18;
            case 62 -> 32;
            default -> 25;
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
        AutoNametag.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "OnX[LlStZ\u0007VxCw\u0011\u0016RpErK[WtPp\u0011\u0164";
        objectArray[1] = "Sq\u0004:\u000b\u0004Sq\u0013f\u0007\u000bI:\u0013x\u0007\u001eNKA!W";
        objectArray[2] = "&Y\n\nq\u0007:C\bVk\u0013*@CGo\u001b,E\u0019\nj\u001f9GC\u0358";
        objectArray[3] = Integer.TYPE;
        AutoNametag.k[3] = "java/lang/Integer";
        objectArray[4] = "e/\u007f+UAe/hwYN\u007fdhiY[x\u0015:2\u0001\u0011";
        objectArray[5] = "H\u000f\u001c$\u0014[H\u000f\u000bx\u0018TRD\u000bf\u0018AU5Q9J\u0003";
        objectArray[6] = "JsKF\u0004YA|Z\teWJw^S";
        objectArray[7] = "mo/9\u0001Dmo8e\rKw$8{\r^pUb$_\u0019";
        objectArray[8] = "Mj+\u001f\u0005!Mj<C\t.W!<]\t;PPn\u0006Qz";
        objectArray[9] = "$so06R$sxl:]>8xr:H9I*,b\f";
        objectArray[10] = "U\n\u000es@~U\n\u0019/LqOA\u00191LdH0Ko\u0014.";
        objectArray[11] = "b7\"\u0011Jqb75MF~x|5SFk\u007f\re\u000e\u0017";
        objectArray[12] = " 8z6@2 8mjL=:smtL(=\u00029,\u001b";
        objectArray[13] = "2|\u0007@*^.f\u0005\u001c0J>eN\r7Y8 \u0013\u000b,_4`\u0007@\u000bN)z\t\u0000?";
        objectArray[14] = "\u0015\\\u0000%=\u000e\u0015\\\u0017y1\u0001\u000f\u0017\u0017g1\u0014\bfF>fV";
        objectArray[15] = "2j.a%s.p,=?g>sg,8t86:*#r4v.a\u0015i2t,.9U8l=&9a";
        objectArray[16] = "d$\u0017;\u0016#d$\u0000g\u001a,~o\u0000y\u001a9y\u001eR\"Iy";
        objectArray[17] = "{.HN?\r{._\u00123\u0002ae_\f3\u0017f\u0014\rWaQ";
        objectArray[18] = "Q\u000f}#\n<O\u0007glm=^\u001cj6K;";
        objectArray[19] = "\u0006fK\u0004!\u001c\u001a|IX;\b\n\u007f\u0002I?\u0000\fzX\u00042\u0019\u0000:Y^:\u0005\u001a:eD%\f\u0007`CX*<\u001d}@Y";
        objectArray[20] = Void.TYPE;
        AutoNametag.k[20] = "java/lang/Void";
        objectArray[21] = "&ZP\rE>:@RQ_**C\u0019@X9,\u0006DFC? FP\ry>$JRQd.=\\^MP";
        objectArray[22] = "$GH\u000e\u0001.8]JR\u001b:(^\u0001C\u001f2.[[\u000e\u001a6;Y\u0001\u01b9";
        objectArray[23] = Boolean.TYPE;
        AutoNametag.k[23] = "java/lang/Boolean";
        objectArray[24] = "6$\u0019\u0007y\u001f=+\bH\u001e\u001d( \b\u0003%";
        objectArray[25] = "?ueh0\u0005#og4*\u00113l,%-\u00025)q#6\u00049ieh\u000e\u0019#sQ#6\u00049ie";
        objectArray[26] = "IJ~l -BEo#L.LGml`";
        objectArray[27] = "!8P&5\u001e?0JiW\u00028-";
        objectArray[28] = "E\r^`\u001a^Y\u0017\\<\u0000JI\u0014\u0017-\u0004BO\u0011M`\t[CQk;\u001bCO\rq/\u000b@k/p";
        objectArray[29] = "\u001e\u0017m\u0007U\u000b\u0002\ro[O\u001f\u0012\u000e$JK\u0017\u0014\u000b~\u0007F\u000e\u0018KyPT\n\u0014\b$`u\u0011\u0005\u0004~@H\u0010<\u0004dH@\u001b\u0003";
        objectArray[30] = "2\u0000{\f\u001b\u0011.\u001ayP\u0001\u0005>\u00192A\u0005\r8\u001ch\f\b\u00144\\iV\u0000\b.\\KM\u001b\b9'hK\u0005\u0017";
        objectArray[31] = Float.TYPE;
        AutoNametag.k[31] = "java/lang/Float";
        objectArray[32] = "4R\u001b\\9'(H\u0019\u0000#38KR\u0011$ >\u000e\t\u0006\">(\u000e(\u001b&7)";
        objectArray[33] = "2\u0016\u0014,I\b2\u0016\u0003pE\u0007(]\u0003nE\u0012/,Q0\u0012Y";
        objectArray[34] = "|Lhn\u0010C`Vj2\nWpU!#\u000e_vP{n\u00a8";
        objectArray[35] = "'l`o45,cq I-?dxi";
        objectArray[36] = ":E*#oo&_(\u007fu{6\\cnrh0\u0019>hin<Y*#Xt Z\u001ehin<Y*";
        objectArray[37] = "aO-(~gj@<g\u0016gdO/";
        objectArray[38] = "c`|yn:\u007fz~%t.oy54p&i|oy}?e<\\;s-m~h";
        objectArray[39] = "}\u0007c>\u000f\u0016c\u000fyqG\u0016y\u0005a6N\r96g:E\nt\u0007a:";
        objectArray[40] = "`OhZ&jIvt@$6SbdCo'Tqb\u00062!OwnF&jhfs\\(*\\8";
        objectArray[41] = "\b\u0007=)jy\u0014\u001d?upm\u0004\u001etdte\u0002\u001b.)qa\u0017\u0019tu}b\u0003\u0010()\u0539";
        objectArray[42] = "N_x\u0001\u001e4REz]\u0004 BF1L\u0000(DCk\u0001\r1H\u0003yJ\r5T_z\u0001\u0001.EXsJB\fNIjC\t\u0002@YzH\u00033X";
        objectArray[43] = "\u000fE\u000e\u000f\u001dV\u0013_\fS\u0007B\u0003\\GB\u0003J\u0005Y\u001d\u000f\u000eS\t\u0019\u001cHAT\tY\rN\u0018\r7^\u0007E\u0000T6^\fV'B\u000eS\u0005D\u001da\u0001D\f";
        objectArray[44] = "e\u0004s9\u00175y\u001eqe\r!i\u001d:t\t)o\u0018`9\u00040cXwx\u000b&c\u0011:]\u0016/d5{y\u0003)m\u0003fv\u0011)e\u0018";
        objectArray[45] = "\u001bT\u0013I^w\u0007N\u0011\u0015Dc\u0017MZ\u0004Cp\u0011\b\u0007\u0002^k\u0015J\u001d\u001dI,=u\u0011\u0015Ec\u0018O\u000e\u0006Nn\u0011";
        objectArray[46] = ")D 52+7L:zz+-F\"=s0mg9;p;\"K\u0005!l./L3&";
        objectArray[47] = "_\u001dr\u000f%3C\u0007pS?'S\u0004;B;/U\u0001a\u000f66YAsD62E\u001dp\u000f:)T\u001ayDy\u000b_\u000b`M2";
        objectArray[48] = "*\n-\u000f\u0014\u0018\u000331\u0015\u0016D\u0019'!\u0016]U\u001e4'S\u0000S\u00052+\u0013\u0014\u0018\"#6\t\u001aX\u0016}";
        objectArray[49] = "=\u0005E\f5\u0015!\u001fGP/\u00011\u001c\fA+\t7\u0019V\f&\u0010;YAM)\u0006;\u0010\fa(\u000e4\u001eEW5\u0001&\u001eML";
        objectArray[50] = "\u001dK\u0004@@0\u0018\u00044H\u0002<";
        objectArray[51] = "\u0013T\u0011}t|\u000fN\u0013!nh\u001fMX0j`\u0019H\u0002}od\fJX\u02d3";
        objectArray[52] = Double.TYPE;
        AutoNametag.k[52] = "java/lang/Double";
        objectArray[53] = "\u0019\u0012}SX8\u0005\b\u007f\u000fB,\u0015\u000b4\u001eF$\u0013\u000enSC \u0006\f4\u0103";
        objectArray[54] = "Y+\u0004*H&P9\u00179w \u0004,\"=\u001d\u0012\u0005<\u0005!\u0011&\u0013@\t&GpT-E2\b\"h-G\"\u000b7V#I{FI";
        objectArray[55] = "\u0007.\u000fx.)\u0011#O\u007fB4\u00016Ms\u0005$hh^n9#P+S#<J\u0007.\u000fx.)\u0011#O\u007fB";
        objectArray[56] = "IE>\u001ezX\u0003_>Z\u0010Z\u001fR0\u0004|hO\u001enR,?IV0\u0006/UBN2\u001c\u0010\u0003CK!\u0002o^\u001cT.c";
        objectArray[57] = "&\u0014mF4O/\u0006~U\u000bOz\u0003NEo]z\u007f,\u001dnQv\u0000qBq^\u0017";
        objectArray[58] = "U7ISr\u007f[;C\\\u001ew\u0006!@^rEVb\u0011\u0006\u001e{W \\\u0005',\bmO9";
        objectArray[59] = "{\u0016\u0010\u000fgbw\\\u0005P[\u01ee\u0007I\u000e\u0007b\u007fzGU\u001d9\u0002`J\fX&\u007fn\u0011\u0016\u0003[";
        objectArray[60] = "iR\u001bW.Eg\\L\u0003M;Tb=<1\u0015xR\u0015\u0007?\u001b/\u0006";
        objectArray[61] = "u\u001d\u001fr!\u001bnZ\u001ffPOr\u0019\u0013~<} [J P\u0010q\u0015\bphS|X\r\u0019:Qf\u001b\n{:K&Ys";
        objectArray[62] = "\u0004KyX(o\u001cWmWD<yLsN}m\u0004B(T&\u0010\u001eOq\u00119m\u0010\u0014kJD";
        objectArray[63] = "o\fWl\"\u0006i\bD2EAn\u0014ke9Pj\u0012pf\"F\u0003REr>S;\u0011H?;:nVI~;\u0004`X\u00103E";
        objectArray[64] = "{1-3rdg3n3\u001e&hc:Z`';4g`z;xaV7 >yth9.g4\n";
        objectArray[65] = "eB\u0017\u0017!\u0014gUr\u00e6_\u0012{F\u0000^n\u0014{\\\u001b";
        objectArray[66] = "1=%\\\u0017@/-~H+J75'@BF\u000e;'PF ??-T@\u001fk/:D+";
        objectArray[67] = "@_l\u001b4\u0005BH\t\u03b3J\u0003^[{R{\u0005^A`";
        objectArray[68] = "}(o\u0010\u0019O\u007f)7\u0010b\u001eczp\u0004\u001e\u0018e\u0017a\u000b^A#.3\u000e\u001aF\u001f";
        objectArray[69] = "on1uU\u0013otq7,\u0014hi(l@&:+w4,Jn{5aK\u0000t{q\u000b";
        objectArray[70] = "BV\u0015xv\u0003^\u000fZ+\u001d\u0016K\u0013&qa\u0018Z\u000e\u0006lF\u001e\\\u0013\u0006{\u001dGL\u0006\u0001{pI@\f\u000e\u0017\u007fFC\u0012\u0010'}G\u001b\u0012k";
        objectArray[71] = "5\u0004:QK\u00165\u000fgM!\b.S6@L/1C6@@\u00120?aVH\u001f:RoZB\u0010V[>\r\u001f\t$Y?YLu;\u0001=@_K5\u000fd\r!";
        objectArray[72] = "\u0000\u0016/0ij\u0006\u00165+\u00110\u0007\b*+p=\u001bnjst*\u0001\u00117,k%`\u0001;,h0_U+;x[";
        objectArray[73] = "\tcoM\" \u0003q/JCc\rgwQ\u001bv\u0017wyFC%\u0002|oC{f\u000f1j*,r\u0002u\u007f\u0015xb\u0015e\u0014";
        objectArray[74] = "2jK@\u000b$0}.\u04f7u';lI\u0010J-),N";
        objectArray[75] = "q/\u000e\fR4u(\u000bF=*v/V\u001ajy'{\nv[)+8]\u0006_..r";
        objectArray[76] = "m+g\u0018,'o<\u0002\u054fR{e&y@j8hk|";
        objectArray[77] = "<N\b\u001b*8?QN[\u0015\u0408Z\u0001\u001f\t\u007f77\u000f\u0013\u0003p[<RI\u001az+8ULP\u001547Q\f\u000b*`'F\u001c`";
        objectArray[78] = "V }jnWH0&~RI^+fv\u0015Y7 vu+\\\btfb;7V }jnWH0&~R";
        objectArray[79] = "+?$\u001f3J=>8\u0002O[* 1\u0004465,$\u0001$\ta<3\u0011O";
        objectArray[80] = "\u001epBtM[^gS5tK@qX&#\u001b\u0018%\rJKI_\"\u00054\u000b^Nc";
        objectArray[81] = "d#:EX3a|'[2c8s=Fe1h b\u001326!~<\u0015X=9|&";
        objectArray[82] = "|#\u0011T\f\r69\u0011\u0010f\u000f*4\u001fN\n=xyA\u0015f\u0003{5\u0003\u0015_T$x\u0010)";
        objectArray[83] = "\u0013_ZHRP\u0017X_\u0002=N\u0014_\u0002^j\u001dE\nV2[MIH\tB_JL\u0002";
        objectArray[84] = "\u0014~(g\u001aaEx\u007f\"|p\u001fijr\u0019|\u001f~y{|(A<\u007f%\u0002{\u0003xpe||\u0005:hy\f-\u0003m-\u001f";
        objectArray[85] = "\u000b\u00183xd0\t\u000fV\u0424\u001a;\u0011]./jj\u0017\nk";
        objectArray[86] = "0a%6\\\u001e0jx*6\u001c(\u001e'<U\u001c55\t'6C93*7[M59%[Y\u0010=#+d\r\u0000*3@";
        objectArray[87] = "VQ8\u0004Tz\u0016F)Emj\bP\"V:8S\u0001{\u0004m;\u0005Cx\u0003\u0013{\u0012R9";
        objectArray[88] = "TcpACn\u00169-\u0014-{I:yRs|I }.It\u001ccl\\KuH0\u0010";
        objectArray[89] = "H1dX\u0019\u001b\u001fn)K%MLqBX_CGb\u0019CAD\u0018pdM\u001a^C\r";
        objectArray[90] = "}\u0006\u0002;\u007f\r{\u0006\u0018 \u0007Gp\u0002%(|]w\u001f\u001f({M\u001d\u0001\u00168u\u0006mG\u0019r:<}\u0006\u0002;\u007f\r{\u0006\u0018 \u0007";
        objectArray[91] = "\u0018%u\u001eOh\u001e!f@(:\u0015'e1T9\u0011As\u0014K)\u000b~pK\u0019mt.d\u001eQ?Kzt\tAT\u001b,g\tCkO<p\u0019(n\u001a1r\u0019\u0010-\u0017|wp";
        objectArray[92] = "\u0000U\u0019\\ \u0004\u0002B|\u01ca^\u000b\u0014R\u000e\u0006e\u0004\u001dT@";
        objectArray[93] = ")\u0015I\u007f\u001c?'\u0019Cpp7z\u0003@r\u001c\u0005*O\u001e)pm{\u0001\u001e,\u000e-l\u0010_\u0015";
        objectArray[94] = "Fkl}\tNCqj#l*hM\u000fV(4sPSu\u000bJNihp\u0011L\u0010";
        objectArray[95] = "\u0011YnnG{D];/{t@\u000b2y,#\u001e\\j\u0015Ka\u0011Y+t\tbO\r";
        objectArray[96] = "Q\t~T>p\u0017\u000f`HA\"D\u0010LU:5M\u0005qj()T\u0001\u0000S%+\u0010\u0011}]~1Kl";
        objectArray[97] = "\u0011\u001dy\u0002Xg\u0013\n\u001c\u041a&h\u0005\u001anX\u001dg\f\u001c ";
        objectArray[98] = "\u0010,f%w{B)\"\"K$\u0016:&\u001bws\u001e;;d*,\u00014Z";
        objectArray[99] = "q9kV\u0003\u0011!3;\u0010a\u01afHsdY\u001a\u0016p0i\u0014\u001f\u007f";
        objectArray[100] = "F_Y\u000fcICE_Q\u00068lq-*B3sdf\u0007aMN]]\u0002{K\u0010";
        objectArray[101] = "\u0007]E%\u0003Q\u0005J \u0189}Z\u001d\u0018Xr\r\u000b\u001bO\u001d";
        objectArray[102] = "\u000e\u0005I\u0018!C\u000b\u001fOFD\u001f\u001a\u000e\u0017\u0018-\u001c`X\u0018\u000e?\u0011X\u001b\u0015C:x";
        objectArray[103] = "i;_:>2l!Yd[d~!\t8 \t;m\u0005-:vf2\u001a\"[fj2\u00197d2z%\t\\";
        objectArray[104] = "7*[~\u0016&9&Qqz.d<Rs\u0016\u001c0~\u0003-FKf-\\m\u0011t2=K}z";
        objectArray[105] = "c\u001cI8,0u\u0011\t?@2j\u001c(7$.a`L00(eX\u000f=}-\f";
        objectArray[106] = "!a\u0014\u000eV\u0005.h\u0012@=E%o0\u001dF_\"r\n\u001dAOHl\u0003\rO\u00048*\fG\u0000>!a\u0014\u000eV\u0005.h\u0012@=";
        objectArray[107] = "4]t?m\u000e;\u001d5\"\u0000N)\b+%|Y><'\"|U\"\b1^pRt^v3<F;\fJ3>V8\u0019t=0\u000fug";
        objectArray[108] = "R\u0013,Du_^H\u007fAE\u000f]\b\u0018\u001c9\tL\u0015%\u001d\u0000\tV\u001d-\u0016?`SO'\u0016/\u0003SDz\nE";
        objectArray[109] = "mTFoMyoC#\u02f13vySQ5\bypU\u001f";
        objectArray[110] = "\\L8o/\u0012\u000eI|h\u0013K^QB<cW7Ei?j@\b\u0011y(z+";
        objectArray[111] = "+F\\iO7kQM(v'uGF;!u.\u0016\u001covvxT\u001cn\b6oE]";
        objectArray[112] = "\u0018\t=^\r\u0005\u0012\u001b}Yl@\u0010\u001d+ElWC\u0004:GRYM]w9";
        objectArray[113] = "`\rer+0*\u0017e6A26\u001akh-\u0000dW3>Aj#[4l>3)\u001dd\u000f";
        objectArray[114] = "\u0001\u001ao;ca\u0007\u001au \u001b9\r\u000e\u0016u*5\u0010\u0003i(u*\u001fby$u)\n]-4b9a";
        objectArray[115] = "|jB1\u0015q~}'ikeu,Ym\u0001kw)'r\u0004,dzM|\u0006)\u001a";
        objectArray[116] = "l_M)\u000f\u007f.\u0005\u0010|az|\u0005P+&j\u0015\u0005Lw_xg\u0007M#\f\u0004l_M)\u000f\u007f.\u0005\u0010|a";
        objectArray[117] = "\u001cGYR\u0007\u0018\\PH\u0013>\bBFC\u0000iZ\u0019\u0017\u001aS>YOU\u0019U@\u0019XDX";
        objectArray[118] = "T\tH]>9\u001b\u0003\u0010WQ6H\u0015=L54%\u0018\rC6%Y\u000e\f_+Y";
        objectArray[119] = "\u001d\u001e\u007fj7&M\u0014/,U\u0485$Tpe.!\u001c\u0017}(+H";
        objectArray[120] = "A:\u0011\u0006\u001b\u001aC-t\u00f2e\u0011[\u007f\fQ\u0015@](I";
        objectArray[121] = "\u00035HW\n\u001eA6\u0016\u0003w\u0011R#\u001c\u0004 @\u000f\u007fHh\u001d\u0007_%\tY\u0006@_1";
        objectArray[122] = "ww\u001cyq\u0003qs\u000f'\u0016Pvo;zrRpo\r{VXgy\tmM[|o`-xO`zXnu\u0002e\u0013";
        objectArray[123] = "L>\u0002\fR>T(FX-\u021b>2B\u0003P>\u000e0C[PE";
        objectArray[124] = "[O`^1\u007fU\u0014z\u0005LoEVo\u00037\u0002\u0000\u001ac\u0016-}]E|\u0019LmQE\u007f\fs9ARog";
        objectArray[125] = "/\u0014r<\fIm\u0017,hqMr\u0013\"d\u001d\u007f\"Py2q\u0016u\u0006(o\u001c\u0018y\f'\u0003\u0015I.Q>q\u0017Hz\u0002B";
        objectArray[126] = "v\u0001^|.zt\u0016;\u0096Pub\u0006I&kzk\u0000\u0007";
        objectArray[127] = "R@~\r\u0001\u000ePW\u001b\u0517\u007f\u0001FGiWD\u000eOA'";
        objectArray[128] = "O{IPKJMl,\u01005TLxL\u001e\b\u0012JfP";
        objectArray[129] = "bWK\u0015)!>\u000e[\u000fl\u001e\u04f5n\u0019\u0006j b\u0010Y\u0011{a[";
        Object[] objectArray2 = objectArray;
        objectArray[130] = "\u0018\u001a\t:&\u007f\u001d\f\u001d2Mb\nt]4u|]\u0015\b0 =";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoNametag.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoNametag.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AutoNametag.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoNametag.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoNametag.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoNametag.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoNametag.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoNametag.o(clazz3, string2, clazz2)) != null) {
                    AutoNametag.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoNametag.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoNametag.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoNametag.D(433428981049435L, 0L);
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
        Method method = AutoNametag.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoNametag.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoNametag.C(l, l2);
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
                clazz3 = AutoNametag.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoNametag.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoNametag.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoNametag.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoNametag.D(433428981049435L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoNametag.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoNametag.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoNametag.D(433428981049435L, 0L);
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
            if (c == 'O' || c == '\u00cb' || c == 'o' || c == '\u00d5') {
                field = AutoNametag.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoNametag.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoNametag.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoNametag" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoNametag.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoNametag.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoNametag.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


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
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_6373;
import net.minecraft.class_6374;
import org.rusherhack.client.GlobalsImpl14;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.Rusherhack$46;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$274;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.events.game.EventCancellableImpl10;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Velocity
extends ToggleableModule {
    private int method43;
    private class_2828 field447;
    private boolean invoke60;
    private final Timer field214;
    private final Set<class_6374> string3;
    private boolean field213;
    private final NumberSetting<Integer> field159;
    private final NumberSetting<Integer> field582;
    private final BooleanSetting field304;
    private final BooleanSetting field281;
    private final BooleanSetting o;
    private final NumberSetting<Integer> field62;
    private int field173;
    private final BooleanSetting string105;
    private final BooleanSetting invoke16;
    private final BooleanSetting invoke88;
    private final NumberSetting<Integer> field588;
    private final Queue<class_6373> field133;
    private final EnumSetting<Rusherhack$274> p;
    private boolean invoke52;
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String getMetadata() {
        long l;
        block5: {
            l = a ^ 0x521661658D08L;
            Setting[] settingArray = ElytraFly.field22();
            try {
                EnumSetting<Rusherhack$274> enumSetting;
                try {
                    enumSetting = this.p;
                    if (settingArray == null) return enumSetting.getDisplayValue();
                    if (enumSetting.getValue() != Rusherhack$274.VANILLA) {
                    }
                    break block5;
                }
                catch (class_151 class_1512) {
                    throw Velocity.a(class_1512);
                }
                enumSetting = this.p;
                return enumSetting.getDisplayValue();
            }
            catch (class_151 class_1513) {
                throw Velocity.a(class_1513);
            }
        }
        long unused0 = 0x4DC709E755179429L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 ^ 3] = this.field588.getValue();
        objectArray[2 ^ 3] = this.field62.getValue();
        return Velocity.e("\u00ba", "H: %s, V: %s", (Object)objectArray, (long)2341772571794599892L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void F(EventCancellableImpl10 var1_1) {

    }
    @Subscribe(stage=Stage.PRE, priority=-1000)
    private void field427(EventPacket$Send var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 13[SWITCH]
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
    private void q(EventPacket$Receive object) {
        block5: {
            long l = a ^ 0x6CD7EA0254FBL;
            Velocity module_8EAD79 = object2;
            Object object2 = object;
            object = module_8EAD79;
            try {
                block4: {
                    try {
                        if (((Velocity)object).p.getValue() == Rusherhack$274.JUMP) break block4;
                        if (!Globals.mc.field_1724.method_6128()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Velocity.a(class_1512);
                    }
                }
                return;
            }
            catch (class_151 class_1513) {
                throw Velocity.a(class_1513);
            }
        }
        ((Velocity)object).field234(((EventPacket)object2).getPacket(), (EventPacket$Receive)((Object)((class_2596)((Object)((EventPacket$Receive)object2)))));
    }

    public Velocity() {
        super("Velocity", "Reduces knockback velocity", ModuleCategory.MOVEMENT);
        long l = a ^ 0x39F5784999F0L;
        long unused0 = 0xC02F271F4EF0B2EL ^ l;
        long unused1 = 0x617B473BB38F1B4DL ^ l;
        Velocity module_8EAD79 = this;
        long unused2 = 0x7F1127C70B30B48CL ^ l;
        this.string105 = new BooleanSetting("Pushing", (2 ^ 3) != 0);
        Velocity module_8EAD792 = this;
        long unused3 = 0x36C81B476B48AFE9L ^ l;
        module_8EAD79.invoke16 = new BooleanSetting("Entities", (3 & 5) != 0);
        Velocity module_8EAD793 = this;
        long unused4 = 0x6976AA100FF5E160L ^ l;
        this.field281 = new BooleanSetting("Water", 3 >> 1).setVisibility(() -> {
            long l = a ^ 0x3E1D18E1FE3CL;
            try {
                if (this.p.getValue() != Rusherhack$274.GRIM) {
                    return (3 & 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Velocity.a(class_1512);
            }
            return false;
        });
        Velocity module_8EAD794 = this;
        long unused5 = 0x6A13F33FA5F4A4FDL ^ l;
        module_8EAD794.o = new BooleanSetting("Blocks", 3 >> 1);
        Velocity module_8EAD795 = this;
        long unused6 = 0x22B945DCA386266DL ^ l;
        module_8EAD794.p = new EnumSetting<Rusherhack$274>("Mode", Rusherhack$274.NEW_GRIM);
        Velocity module_8EAD796 = this;
        long unused7 = 0x2903CFE758221090L ^ l;
        module_8EAD795.field588 = new NumberSetting<Integer>("Horizontal", 5 >> 3, 3 >> 2, (int)100).setVisibility(() -> {
            long l = a ^ 0x5A954325C543L;
            try {
                if (this.p.getValue() != Rusherhack$274.JUMP) {
                    return (4 ^ 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Velocity.a(class_1512);
            }
            return false;
        });
        Velocity module_8EAD797 = this;
        long unused8 = 0x2A219BE57FCADB06L ^ l;
        this.field62 = new NumberSetting<Integer>("Vertical", 3 & 4, 5 >> 3, (int)100).setVisibility(() -> {
            long l = a ^ 0x6DA58758B8CCL;
            try {
                if (this.p.getValue() != Rusherhack$274.JUMP) {
                    return (2 ^ 3) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Velocity.a(class_1512);
            }
            return false;
        });
        Velocity module_8EAD798 = this;
        long unused9 = 0x2F3D49299C12249AL ^ l;
        this.field582 = ((NumberSetting)new NumberSetting<Integer>("TransactionDelay", (int)50, (int)10, (int)200).setVisibility(() -> {
            long l = a ^ 0x28D6B42979L;
            try {
                if (this.p.getValue() == Rusherhack$274.NEW_GRIM) {
                    return (3 >> 1) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Velocity.a(class_1512);
            }
            return false;
        })).setHidden((3 >> 1) != 0);
        Velocity module_8EAD799 = this;
        long unused10 = 0x7383A240E3839982L ^ l;
        this.field159 = ((NumberSetting)new NumberSetting<Integer>("PauseTicks", (int)10, 5 >> 2, (int)200).setVisibility(() -> {
            long l = a ^ 0x33083E1E282DL;
            try {
                if (this.p.getValue() == Rusherhack$274.NEW_GRIM) {
                    return (3 >> 1) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Velocity.a(class_1512);
            }
            return false;
        })).setHidden((4 ^ 5) != 0);
        Velocity module_8EAD7910 = this;
        long unused11 = 0x2D2CC8B29D9B5FADL ^ l;
        module_8EAD7910.field304 = new BooleanSetting("Debug", (2 & 5) != 0).setHidden((5 >> 2) != 0);
        Velocity module_8EAD7911 = this;
        long unused12 = 0x15AD46E1BF5300C6L ^ l;
        module_8EAD7910.invoke88 = new BooleanSetting("GrimMotionTest", (4 ^ 5) != 0).setHidden((3 & 5) != 0);
        Velocity module_8EAD7912 = this;
        module_8EAD7911.field133 = new ArrayDeque<class_6373>();
        Velocity module_8EAD7913 = this;
        this.string3 = new HashSet<class_6374>();
        Velocity module_8EAD7914 = this;
        this.field214 = new Timer();
        String[] stringArray = new String[3];
        long unused13 = 0x72C85C187D7CEDE3L ^ l;
        stringArray[3 & 4] = "AntiKnockback";
        long unused14 = 0x7174DB114BC687F8L ^ l;
        stringArray[3 & 5] = "AntiKB";
        long unused15 = 0x1D3739AF3B6C7022L ^ l;
        stringArray[2] = "NoPush";
        this.addAliases(stringArray);
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.invoke16;
        settingArray[5 >> 2] = this.field281;
        settingArray[2] = this.o;
        this.string105.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[8];
        settingArray2[3 >> 2] = this.string105;
        settingArray2[2 ^ 3] = this.p;
        settingArray2[2] = this.field588;
        settingArray2[3] = this.field62;
        settingArray2[4] = this.field582;
        settingArray2[5] = this.field159;
        settingArray2[6] = this.field304;
        settingArray2[7] = this.invoke88;
        this.registerSettings(settingArray2);
    }

    @Subscribe(priority=-1000, stage=Stage.ALL)
    private void string14(EventPlayerUpdate object) {
        block16: {
            block18: {
                Object object2;
                int n;
                long l;
                block17: {
                    Setting[] settingArray;
                    block15: {
                        l = a ^ 0x5123097BB2D3L;
                        settingArray = ElytraFly.field22();
                        Velocity module_8EAD79 = object3;
                        Object object3 = object;
                        object = module_8EAD79;
                        try {
                            try {
                                n = ((EventPlayerUpdate)object3).getStage().equals((Object)Stage.PRE);
                                if (settingArray == null) break block15;
                                if (n != 0) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1512) {
                                throw Velocity.a(class_1512);
                            }
                            n = ((Velocity)object).field173;
                        }
                        catch (class_151 class_1513) {
                            throw Velocity.a(class_1513);
                        }
                    }
                    try {
                        try {
                            try {
                                if (settingArray == null) break block17;
                                if (n <= 0) break block16;
                            }
                            catch (class_151 class_1514) {
                                throw Velocity.a(class_1514);
                            }
                            object2 = object;
                            if (settingArray != null) {
                            }
                            break block18;
                        }
                        catch (class_151 class_1515) {
                            throw Velocity.a(class_1515);
                        }
                        n = ((Boolean)((Velocity)object2).field304.getValue()).booleanValue() ? 1 : 0;
                    }
                    catch (class_151 class_1516) {
                        throw Velocity.a(class_1516);
                    }
                }
                try {
                    if (n != 0) {
                        long unused0 = 0x34F091835A550EBL ^ l;
                        ChatUtils.print(System.currentTimeMillis() + " sent 2");
                    }
                }
                catch (class_151 class_1517) {
                    throw Velocity.a(class_1517);
                }
                object2 = object;
            }
            ((Velocity)object2).field173 -= 4 ^ 5;
        }
    }

    /*
     * Exception decompiling
     */
    private void field234(class_2596<?> var1_1, EventPacket$Receive var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [32[TRYBLOCK]], but top level block is 51[SWITCH]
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

    private /* synthetic */ void lambda$processPacket$5(EventPacket$Receive eventPacket$Receive, class_2596 object) {
        long l = a ^ 0x31A29D1AF0BEL;
        Velocity module_8EAD79 = object2;
        Object object2 = object;
        object = module_8EAD79;
        ((Velocity)object).field234((class_2596<?>)object2, (EventPacket$Receive)((Object)((class_2596)((Object)eventPacket$Receive))));
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=1000)
    private void field248(EventUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 17[SWITCH]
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

    @Override
    public void onEnable() {
        long l = a ^ 0x5A068A8C6E1BL;
        this.method43 = 2 & 5;
        this.field173 = this.method43;
        Velocity module_8EAD79 = this;
        module_8EAD79.invoke52 = (5 >> 3) != 0;
        module_8EAD79.field213 = module_8EAD79.invoke52;
        module_8EAD79.invoke60 = module_8EAD79.invoke52;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3378;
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
                throw new RuntimeException("org/rusherhack/client/impl/Velocity", exception);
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
            Velocity.c[n2] = Velocity.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Velocity.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Velocity" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x640;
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
                throw new RuntimeException("org/rusherhack/client/impl/Velocity", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Velocity.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Velocity.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Velocity" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 13;
            case 1 -> 39;
            case 2 -> 52;
            case 3 -> 43;
            case 4 -> 0;
            case 5 -> 40;
            case 6 -> 2;
            case 7 -> 29;
            case 8 -> 30;
            case 9 -> 50;
            case 10 -> 60;
            case 11 -> 59;
            case 12 -> 56;
            case 13 -> 19;
            case 14 -> 55;
            case 15 -> 4;
            case 16 -> 14;
            case 17 -> 36;
            case 18 -> 31;
            case 19 -> 26;
            case 20 -> 7;
            case 21 -> 63;
            case 22 -> 41;
            case 23 -> 49;
            case 24 -> 15;
            case 25 -> 38;
            case 26 -> 21;
            case 27 -> 24;
            case 28 -> 5;
            case 29 -> 12;
            case 30 -> 22;
            case 31 -> 1;
            case 32 -> 33;
            case 33 -> 48;
            case 34 -> 17;
            case 35 -> 62;
            case 36 -> 11;
            case 37 -> 9;
            case 38 -> 37;
            case 39 -> 25;
            case 40 -> 20;
            case 41 -> 53;
            case 42 -> 34;
            case 43 -> 35;
            case 44 -> 8;
            case 45 -> 28;
            case 46 -> 61;
            case 47 -> 51;
            case 48 -> 54;
            case 49 -> 46;
            case 50 -> 45;
            case 51 -> 42;
            case 52 -> 18;
            case 53 -> 6;
            case 54 -> 44;
            case 55 -> 10;
            case 56 -> 3;
            case 57 -> 32;
            case 58 -> 23;
            case 59 -> 27;
            case 60 -> 58;
            case 61 -> 16;
            case 62 -> 47;
            default -> 57;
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
        Velocity.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u0019\u001bD\\Xz\u0005\u0001F\u0000Bn\u0015\u0002\r\u0011Ff\u0013\u0007W\\\u015c";
        objectArray[1] = "O\u001acpb,O\u001at,n#UQt2n6R &i6|";
        objectArray[2] = Boolean.TYPE;
        Velocity.k[2] = "java/lang/Boolean";
        objectArray[3] = "Bud\u0001u~^of]ojNl-LkbHiw\u0001nf]k-E";
        objectArray[4] = "h/v+H6t5twR\"d6?fU1bsb`N7n3v+x,h1tdT\u0010b)elT$";
        objectArray[5] = "\u0018\u001aUk6'\u0018\u001aB7:(\u0002QB):=\u0005 \u0012tk";
        objectArray[6] = "!\u001b[\fT<!\u001bLPX3;PLNX&<!\u0018\u0016\u000f";
        objectArray[7] = "\u000216t\u001bC\u001e+4(\u0001W\u000e(\u007f9\u0006D\bm\"?\u001dB\u0004-6t:S\u0019784\u000e";
        objectArray[8] = "8\u0010H0\u000613\u001fY\u007fg?8\u0014]%";
        objectArray[9] = "66I\u001eD3*,KB^':/\u0000SZ/<*Z\u001e_+)(\u0000\u0489";
        objectArray[10] = "\t9";
        objectArray[11] = "?\rLD.s#\u0017N\u00184g3\u0014\u0005\t0o5\u0011_D5k \u0013\u0005\u03e6";
        objectArray[12] = "\u0004\u0014/\n\u0012w\u000f\u001b>E~t\u0001\u0019<\nR";
        objectArray[13] = "\nm\u0018xG~\u0016w\u001a$]j\u0006tQ5Yb\u0000q\u000bx\\f\u0015sQ\u0126";
        objectArray[14] = "vT]L\u0005\u001d_mAV\u0007AEyQULPBjW\u0010\u0011VYl[P\u0005\u001d~}FJ\u000b]J#";
        objectArray[15] = "\u001e`#:u\u001d\u0002z!fo\t\u0012yjwh\u001a\u0014<7qs\u001c\u0018|#:B\u0006\u0004\u007f\u0017qs\u001c\u0018|#";
        objectArray[16] = ";=Uytf''W%nr7$\u001c4jz1!Fyo~$#\u001c2pv:;Ayar9*\u001c\u027b";
        objectArray[17] = "\u007f\u000bo\u0007}\tc\u0011m[g\u001ds\u0012&Jc\u0015u\u0017|\u0007f\u0011`\u0015&Ly\u0019~\r{\u0007h\u001d}\u001c&\u029a";
        objectArray[18] = "\u000f\fwc\r\f\u0013\u0016u?\u0017\u0018\u0003\u0015>.\u0010\u000b\u0005Pu;\u001a\u0017\u0014Pd4\u000f\u001cN;f(\u0011\r#\u001f~.\u001a\u0015\f\u001fr!\u001a";
        objectArray[19] = Void.TYPE;
        Velocity.k[19] = "java/lang/Void";
        objectArray[20] = Integer.TYPE;
        Velocity.k[20] = "java/lang/Integer";
        objectArray[21] = "5ET32\u001b5ECo>\u0014/\u000eCq>\u0001(\u007f\u0011(n";
        objectArray[22] = "jnfG7\u0016vtd\u001b-\u0002fw/\n)\n`ruG$\u0013l2F\u0005*\u0001dpr";
        objectArray[23] = "Wx\u001ah)kWx\r4%dM3\r*%qJBXup";
        objectArray[24] = "B)aE[MB)v\u0019WBXbv\u0007WW_\u0013'^\u000f\u0012";
        objectArray[25] = "{\u0003Q?Dng\u0019Sc^zw\u001a\u0018rYiq_SgSu`_BhF~:4@tXo";
        objectArray[26] = ".I\u000bT_]2S\t\bEI\"PB\u0019BZ$\u0015\t\fHF5\u0015\u001f\u000eLO$\u0015?\u000eLO$";
        objectArray[27] = "!\u001f?u$E!\u001f()(J;T(7(_<%}h~\u001f";
        objectArray[28] = "odOP4/qlU\u001fI?q";
        objectArray[29] = "q+x`Qrq+o<]}k`o\"]hl\u0011>v\u000e#";
        objectArray[30] = "$(3e \u00178219:\u0003(1z(>\u000b.4 e3\u0012\"t1=7\f?)z%7\u0016<5& |'=?:?\u0002\u0003(11?";
        objectArray[31] = "\u0006\u001bU\u007f\\\u0018\u0018\u0013O0#\u0018\t\u000fF";
        objectArray[32] = "D[^b!&XA\\>;2HB\u0017/?:NGMb2#B\u0007\\:6=_Z\u0017\"6'\\FK'}\u0016]LW8\u00032HB\\8w\u0001NJ\\%%6";
        objectArray[33] = "ZFY]#QZFN\u0001/^@\rN\u001f/KG|\u001f@}\u0000";
        objectArray[34] = "AJ[[\u0005<]PY\u0007\u001f(MS\u0012\u0016\u001b KVH[\u001e$^T\u0012\u0121";
        objectArray[35] = Float.TYPE;
        Velocity.k[35] = "java/lang/Float";
        objectArray[36] = "\u001b\bK\u0018]&\u0007\u0012IDG2\u0017\u0011\u0002UC:\u0011\u0014X\u0018\u0470";
        objectArray[37] = Double.TYPE;
        Velocity.k[37] = "java/lang/Double";
        objectArray[38] = "]t\u001e#bkV{\u000fl\u001f~Da\r/";
        objectArray[39] = Long.TYPE;
        Velocity.k[39] = "java/lang/Long";
        objectArray[40] = "D\u00173O,CD\u0017$\u0013 L^\\$\r YY-uRt\u001a";
        objectArray[41] = "0EL/\u0004z0E[s\bu*\u000e[m\b`-\u007f\n9]%zCT`\u001a`\u0001\u0012\u00005^";
        objectArray[42] = "R`x\u0000O>Nzz\\U*^y1MQ\"X|k\u0000\\;T<jZT'N<\\F\\?hfvBN";
        objectArray[43] = ":^l\u0018\u0017d1Q}Wj|\"Vt\u001e";
        objectArray[44] = "~>IH\u0016-b$K\u0014\f9r'\u0000\u0005\u000b*tb]\u0003\u0010,x\"IH*-|.K\u00147=e8G\b\u0003";
        objectArray[45] = "2\u0001V\u001b}dG!]\u0014l+&/V\u001fhqR";
        objectArray[46] = "|J\u0006\u0019 6`P\u0004E:\"pSOT=1v\u0016\u0014C;/`\u00165^?&a";
        objectArray[47] = "353^\u0018;//1\u0002\u0002/?,z\u0013\u0006'9) ^\u000b>5i1\u0006\u000f (4z\u0000\u0006/%\"&^/89)  \u0006/%\"&%\u001a*=31";
        objectArray[48] = "ZL)IldZL>\u0015`k@\u0007>\u000b`~GvoS2";
        objectArray[49] = " !TO(~ !C\u0013$q:jC\r$d=\u001b\u0012Vq$";
        objectArray[50] = "@\f\"\u001b\u0013IK\u00033TtK^\b3\u001fO";
        objectArray[51] = "LL&>\u001fQGC7q|\\RE";
        objectArray[52] = "Ef\u0014[^\u0007[n\u000e\u0014?\u0002[n\rT\u0011\u001e";
        objectArray[53] = "_*BU\ndT%S\u001am|P9UVHm";
        objectArray[54] = ">-Yo\u000fe %C Ge:/[gN~z\u000f@`Re9)]";
        objectArray[55] = "v!}\fvgj;\u007fPlsz84Ah{|=n\febp}{Agwj uPw<i2yIaf7\u001aWK|{w\u0010vKa|m1uWjvJ6ngjfp'cokfp<treqr6n";
        objectArray[56] = "\u001c\u000e.?L[\u001c\u000e9c@T\u0006E9}@A\u00014h'\u0017\u0006";
        objectArray[57] = "\u001c+\u00056i)\u001c+\u0012je&\u0006`\u0012te3\u0001\u0011I(0r";
        objectArray[58] = "q\u000e:-\r%m\u00148q\u00171}\u0017s`\u00139{\u0012)-\u001e wR<`\u001c5m\u000f2q\f~n\u001d>h\u001a$05\u0010j\u00079p?1j\u001a>j\u001e2v\u00114[\u0004-o\u00104{,<`\u00145j";
        objectArray[59] = "u~=Y\u00117\\G!C\u0013kFS1@XzA@7\u0005\u0005|ZF;E\u00117}W&_\u001fwI\t";
        objectArray[60] = "2\" \u007f\t\u001e.8\"#\u0013\n>;i2\u0017\u00028>3\u007f\u001a\u001b4~!4\u001a\u001f(\"\"\u007f\u0016\u00049%+4U&242=\u001e(<$\"6\u0014\u0019$";
        objectArray[61] = "Q&F&>3M<Dz$']?\u000fk /[:U&-6WzT|%*Mzhf<3J\u0016Ta \"[&";
        objectArray[62] = "RF\u0014e4lN\\\u00169.x^_](*pXZ\u0007e'iT\u001a\u0015.'mHF\u0016e+vYA\u001f.hTRP\u0006'#";
        objectArray[63] = "n%<%ki\u001b\u00057*z&f\u001d$-so\u000e";
        objectArray[64] = " \u000fu1(8>\u0007o~`8$\rw9i#d,l?j(+\u0000P%v=&\u0007f\"";
        objectArray[65] = "p-P\u0019\\*Y\u0014L\u0003^vC\u0000\\\u0000\u0015gD\u0013ZEHa_\u0015V\u0005\\*x\u0004K\u001fRjLZ";
        objectArray[66] = "\u0011v?\u0012P,Lu%V9\fsO\u001b-\u00062R5*O[1Hq";
        objectArray[67] = "eiB\u000bW^f&\u0006\u001d)G5t \nCu4d\u0007\u0016OA\"\u0018BFFE#x\u001cLW\\4\u0018\u0017\u0019GG\"'\u0007\u0012PAY";
        objectArray[68] = "\u0007]A,e%E\u0016E-Xz=VL*gpP\u000b_z)";
        objectArray[69] = "[\u001d^\u00190R\\^^\u000e@{`o&\u0011\u007f[SRW\u0016<[D";
        objectArray[70] = "K&mFe\u001e\u0015|iT\u0006\u0004Ejt_j6\u0011,.\u0007=a\u0011jrB9[Wf%C\u0006";
        objectArray[71] = "~M\u0003e}l;_Sv\fd/MYz`Vx\r\t'<\u0001{M_g3;=A\bf\f";
        objectArray[72] = "Uo6l.O\n0%fA\\\u0002m>l(P;c>|,6\\v<{~\f\u001azkzA";
        objectArray[73] = "L\"9:=g\u000fp!k#\u001d\u001aw'[bm\u0010`ga=\u007f\tp[";
        objectArray[74] = "o6Z82$-}^9\u000f\u01e1U>[bu#oxW5t";
        objectArray[75] = "\u0015&\rf\b?\u00016\t&10\u0004%Uzfg^u\b\u0016HoY)If[&\u00024";
        objectArray[76] = "}\u0005H\u0012\u0013Ff@C\u0019h\u0431\u0005]\u000e\f\u0007SoXN\\\u0019)";
        objectArray[77] = "?\u001dM\u0005xQ}VI\u0004E\u0000\u0005AJ\t7\u000b8B\bI!ihV\u0000K'Tk\u0014@]E";
        objectArray[78] = "t2<OAs6y8N|\u0259Ncp\u0014\u0013w!f%\u0017\u001aK+3;\u001d\u0015'u\u007f\"\n|' m(\bC7+z.s";
        objectArray[79] = "*NB]\u0012oh\u0005F\\/\u0448\u0010EO[\u0010:}\u0018\\\u000b^";
        objectArray[80] = "+<\u0017~\u001f@n.GmnHz<Ma\u0002z*\u007f\u00176n\u0014k&W9TRgqV\u0006\u0002Cy)V9\u0012Hn/-";
        objectArray[81] = "B^b\u0004x\"\u0007L2\u0017\t*\u0013^8\u001be\u0018C\u001cb@\tv\u0002D\"C30\u000e\u0013#|";
        objectArray[82] = "\u000f@r\u001a~;\u0012\u001d6G\u0018:\u0002]\u0017^q:\u0002!-\u001d`<\u001fP*^`+o";
        objectArray[83] = "\u00044=b\u0007zA&mqvrU4g}\u001a@\u0002s< O\u0017Ay;{\u000egR0`fv";
        objectArray[84] = "\u0012\u007fjA<:\\\u007fc\u000bL4\f)f\u000b\u0014!\u00169h\u001cL%R0l\u001dt4\u001c8zpu4\u000b8:J38\\9\u0005";
        objectArray[85] = "{i9oE\u0010%3=}&\nu% vJ8!cz/\u0016oah|p^\u001fr!'m&\u0016)e!iV\u0005`><\u0011";
        objectArray[86] = "y\"\u0018\u0006o$'x\u001c\u0014\f>wn\u0001\u001f`\f#([G0[c#]\u0019t+pj\u0006\u0004\f\"+.\u0000\u0000|1bu\u001dx";
        objectArray[87] = "zcDjhs%<W`\u0007t#bUj@dJ?Ta}5pyX6|\nzcDjhs%<W`\u0007";
        objectArray[88] = "0LRcQvmOH'8[Uqk\\\u0007hs\u000fG>ZkiK";
        objectArray[89] = " [\u00059BQ(X\r;Q#|\r\u001c<OON\\Pg\u0012\u001f\u0019YYbILiQ\u0006-QG\u0019";
        objectArray[90] = "}V\u00040\u001d,xU\fw'ln\u0016thK{n\f40[qyU\u000evW&xjJ5\u0017.9QO6\u001fi\u0003";
        objectArray[91] = "\u0017^Rhs3T\fJ9mIO\u001d}li5_f\tuw3\u0011\\Oy 2.";
        objectArray[92] = "Sw\u0015D\u007fiZ)\u0001B&\u0017\u0011&\u0007$\"~\u001b&\u0001? p\u0001(\u0011\u0015-tjrC\u001e'u\u00101\u0011\u0006vkj'\u0015\u0012/lU7\u001e\u0005)\u0017";
        objectArray[93] = "\f,c\u0015bj\u0002e'J\u001e\u007f\u0005{Z\u0013ns\u0013+`L|j\u0003\u0017cRxlV-%^/mi";
        objectArray[94] = "\u000fy0WW=N\">\u001cgj\u00158:\u000e\u001b\u0004\u000fy0WW=N\">\u001cgz\u001f; [\bj\u000e20g\u001a?\u001dro^[d\u00139_";
        objectArray[95] = "4t\u0002V6!/1\t]M\u0386L2\u0007\u001c<5#)B\u00177";
        objectArray[96] = ":\"&.Kz?!.iq:)bHv\n .\u007frv\r0D'&k\u0015=4rdk\u001cyD`*'H{\u007fe)/\u000fA";
        objectArray[97] = "\u00197\u0012#\u0000c\\%B0qkH7H<\u001dY\u001fp\u0013bN\u000e\\z\u0014:\t~O3O'q";
        objectArray[98] = "(03\u0004R=gs3\u0006734rm\u001c[\u0001`7=B\u0007V41\u007f\u0012Zn%\u007fw\u00047";
        objectArray[99] = "c\u007f\fEI4\"$\u0002\u000eysw \u001e\u0018>c\u001ey\u0013\u0010\u00031$&\u0001\t\u0013\rc\u007f\fEI4\"$\u0002\u000ey";
        objectArray[100] = "\u001fV7?D>BU-{-;ZF*fD8 GtrD1\u0018V:zR\\";
        objectArray[101] = "\u0019(\\\ta?\u0019bL\t\u0007m\u001el|\n|z\u0017yA5nf\u000e}0\u0016<mC \tWgc\b\u0010";
        objectArray[102] = "T#hCLT\u0016hlBq\u00a6npd\r\u001c\\\u001cmo\u0019H";
        objectArray[103] = "sL+.C'2\tg*3:aHLjZ:a4v)K<|EqjK+\f";
        objectArray[104] = "\u0006-\u007fXW;Df{Yj\u0435<q=\u0016\u0003n\u0004`s\u001e\u0015";
        objectArray[105] = "hv^\f\u0014\u001ew&U\u0011o@c:P\b\u0003r7~\b_S%hv^\f\u0014\u001ew&U\u0011o";
        objectArray[106] = "nu!_[C47!@\u000b)-'s[@U:0GWGU6,sA;\u0010f%w@[Nl4nW;E9$uA\u0004U23s:";
        objectArray[107] = "\u001d7k)sI@4qm\u001amo\u0014@Y@jgK(jf\u0014K)ui|P";
        objectArray[108] = "XL:\u0019~\u0013EG.MN\n][4\u001d/\u0007A=u\u0004+\u001b\u0006\u0007*\u00162\u000b:\u00044\u00124^\u0000B8E5a";
        objectArray[109] = "7\u0006zr\u001e%uM~s#\u0508\rI;~\u001a'6L8v]";
        objectArray[110] = "m3u{P\u001a00o?9&\u001b\tH\u0000}1Rpu8\u0006\u00110-v\"B";
        objectArray[111] = "\b\u0014YV1|M\u0006\tE@tY\u0014\u0003I,F\tWY\u0017@(H\u000e\u0019\u0011znDY\u0018.";
        objectArray[112] = ",GZ\u001d\u0007!8W^]>.=D\u0002\u0001iyg\u0014^mGq`H\u001e\u001dT8;U";
        objectArray[113] = "B;7\u001f**\f;>UZ\"P}5RZ4Sh1Ue$X\u007f7.";
        objectArray[114] = "%s;%|\u001dn,a ~qg$&\u0005d\r}.<@s\u001f 9c!g\u000f$yZ,m\u001fu2e<f\bsI";
        objectArray[115] = "vH\u0019%\u001b_4\u0003\u001d$&\u020cLC\u0014#\u0019\n!\u001e\u0007sW";
        objectArray[116] = "pu a\u000406=.:k;m u4<l6|.ck)4|(7\u000eo|rs";
        objectArray[117] = ".!*\u0013\u001c\u0015#\u007f$\u0001$\t%ar\u000e_dal~\u0010\u0018^>~g\u0000$] zaU\u001e\u001b,-`j";
        objectArray[118] = "WK^\u001f\u0017+\u0015\u0000Z\u001e*\u0436m@S\u0019\u0015~\u0000\u001d@I[";
        objectArray[119] = "\u007f:@.>$=qD/\u0003\u017bEn\u0006+8`9`Oog";
        objectArray[120] = "\u000ea\u001c&-2\u000em[<]\u00c8?iV06y_7\\!/n?";
        objectArray[121] = "$ZX7'yf\u0011\\6\u001a\u01bf\u001e\u0014\u0018d+1lZ\u0018ma";
        objectArray[122] = "g 2b\u0004wb$6v<\u007fv!9uU|\f gaUu41)iC\u0018";
        objectArray[123] = "\u0016\f_Z[;\u0017\u001d@a\u0389@DE^\n^xAD\u001eP4y\u0001\u0012^^\u000e?\rE_a";
        objectArray[124] = "euL6R<qeHvk8xg\u0010!\u0007\n,+@~V]l*L'\u0013-\u007fc\u0017:k$$'\u0011>\u001b7m|\fF\u0012l)z\b6\u0001%rgp6\u0005ae\"\u0011\"\u0015e%\u001b";
        objectArray[125] = "\u0007\raF\u0015\u001fB\u001f1Ud\u0017V\r;Y\b%\u0006Oa\u000ed\u001f\u0004\u00032S\\\u000eJ\u000b$>";
        objectArray[126] = "\f\tVB\n\u0011I\u001b\u0006Q{\u0019]\t\f]\u0017+\nIQ\u0003F|VE\u0002Y\u0000GI\u0015\tD{";
        objectArray[127] = "A\u00117{\u001b\u001d\u0017N(yQy=k\u0019\u000e,4>pGzT\t@^#,\u000b\u0016B\u0014";
        objectArray[128] = "hDguDMe\u001aig|Bs\u001d+a;R\u001a\u0014i~\u0015Q\"\u0005'v\u0003<hDguDMe\u001aig|";
        objectArray[129] = "b3=1+\u0018 x90\u0016\u010cX807)M5e#gg";
        objectArray[130] = ">u;\u0003=({gk\u0010L oua\u001c \u0012<0;KL|~o{Dv:r8z{";
        objectArray[131] = "\u0015ZjxL\u001b\u0016\u0015.n2\u0004DW\rmV\u0016D+ntW\u0011\u0015\u00111fN\u0001)";
        objectArray[132] = "8\b\u0006)b+zC\u0002(_\u043d\u0002ZKl!p}\u0004\u0011h3";
        objectArray[133] = "Hw|:\u0000r\nm).j\u0138v/$|\u000es\u0017r'>\u0014";
        objectArray[134] = "Vn#=0S\u0003n99JA_~\u0006=!M_~^4{I]>11.JT\u0002";
        objectArray[135] = "\u0007V5x\"RE\u001d1y\u001f\u0226=^4\"eU\u0007\u00188ud";
        objectArray[136] = "\u0002\r\n2\rc@F\u000e30\u02df8\u0006\u00074\u000f6U[\u0014dA";
        objectArray[137] = "x'D/_epx\u000b7T\u0015/y\u0000\u0003Y~!\u001eCwU~?{\u0015#\\dz\u001e\u0016 ^|:!\u0006+IzA";
        objectArray[138] = "b\u001d\u0007\\\u0005z6\u0018YK=fd\u0006-E[vd\u001e\u0002AQ\u001d0\u0006\u0000V\u0002'v\nWW=qg\u0014\u000fW\u0002al\u0003\t,";
        objectArray[139] = "`\u0002kPOG#Ps\u0001Q=>T\t\f]X#\u00063SOA3:0\tO\\;@s[W\r%:";
        objectArray[140] = "_&)N\u0001\u001aO&8\bj\u0013]f4W\u0006!\r k\u0000UvP+3_V\u0019U~0Vj\u001a^t=KU\nUc;0";
        objectArray[141] = "(X_d\u0012Gj\u0013[e/\u0567\u0012\u0017\u001eh\u0016E)\u0012\u001d`Q";
        objectArray[142] = "3.>T\u00144-&%\u000fy )* \u0007.wq\u007f\u007fPy5!={\u0006\u0003+)& ";
        objectArray[143] = "\u001dO\u0005>3\u001b\t_\u0001~\n\u0014\fL]\"]CV\u001c\u0003NsKQ@A>`\u0002\n]";
        objectArray[144] = "\u0003\u0002>[-2F\u0010nH\\:R\u0002dD0\b\u0001F?\u001b\\f\u000e\u0004oIdc\u000fD5#";
        objectArray[145] = "}q6\r\u0011  'x_\u007fzr2&V\u0013H$pw\fG\u001frq4X\u0012'c?<N\u007f";
        objectArray[146] = "ohx;\u001fv$7\">\u001d\u001a9?e\u001b\u0007f75\u007f^\u0010tj\" ?\u0004dnb\u0019";
        objectArray[147] = "\u0001\u0001kfFg_[ot%}\u000fMr\u007fIO[\u000b('\u001d\u0018\u0005N`%YsSV(%%\u007f\u001dC/dN)\u0005\u000b/\u0018";
        objectArray[148] = "5S^3P\u001dw\u0018Z2m]\u000f\b\u001bc\u000fC2\bQs\u000f";
        objectArray[149] = "2(+\u0013E\n<aoL9\u000e0wv(\u0004\u00062i.\u0012[\u0014+y\u0012";
        objectArray[150] = "\u0001PX\u0007\"\u001c\u0006\u0013X\u0010R\u0000\u0019\u0012I\n)m]\u001fE\u0014nW\u0002\r\\\u0004RT\u001c\tZQh\u0012\u0010^[n";
        objectArray[151] = "l<'c:\\=e.tA\u048d\u0006k#e0\u0000in'a$8";
        objectArray[152] = "S50*\u0012l\u0016'`9cd\u00025j5\u000fVQq6icm\u0001'c)\\}\n0eR";
        objectArray[153] = "2NLS\u0000jl\u0014HAcp<\u0002UJ\u000fBhD\u000f\u0013R\u0015(O\tL\u001be;\u0006RQcl`BTU\u0013\u007f)\u0019I-";
        objectArray[154] = "\u0010^\u000b'{:D[U0C<\u0000r\u00031(0\u001f]\u0007;Cd\u0007_\u0010hy\"\u000b\b\u0011W";
        objectArray[155] = "M,[!CJ\u0010?\u000bo.\\\u001a !\u007fBK\u001a:a'RA\rc[a^\u0016\f\\[n\u0014\u0018\u001a1\u0006}DVw";
        objectArray[156] = "\u000fTQX\u0016sATX\u0012f-p\u0014\u0005\u0006V1IU^\b\u001d\u0001\rRQYV8L\t_\u0012f";
        objectArray[157] = "\u0014\"\f\"m{Vi\b#P\u01dd.mM.iy\u0015hN&.";
        objectArray[158] = "wYH)n\u0003 G\u0003}\u0007\u0001-J\u0017)PVs\u001dOE;\u0013v_\u0002(~\u0001&L";
        objectArray[159] = "V;Rn\u0002c\u0014 \u0013*h{N0h/Y.E3\u0018<\u0010uXK\u0011gTs\\;\u0002.\u000fn$";
        objectArray[160] = "bM\u0016#*`8\u000e\u00151k\u0010ws\nf= kJK=3k[\u000eL2b bO\u0017<)\u0010";
        objectArray[161] = "Rhl=FB\f2h/%X\\$u$Ij\u000fa/y\u0018=\b$s9\u001a\u0007N($8%";
        objectArray[162] = "D\tUT=?AI\u0005JG\u012c\"\u0013EIz)IE]\u0001z";
        objectArray[163] = "`c\"N\u0019;\"(&O$\u010bZ,cB\u001d9a)`JZ";
        objectArray[164] = "c{c0\u000f\u0002n%m\"7\u0012w:\f S\u000e|F?vE\u001a|~.8M\f\u0011";
        objectArray[165] = "1(_}Val;\u000f3;wf$;#@ma9\u0001#G}\u000baU>_p{4\u0017>V4\u000bb\u0015x\u0004af?\u0006(J\f";
        objectArray[166] = "y\u0010t\t/B<\u0002$\u001a^A$\u0001*\u001d\t\u0011\u007fWsq3\u00107\u0005#I\"^?\u0013";
        objectArray[167] = "\u001az+_\u0019\u001e_h{Lh\u0016Kzq@\u0004$\u0018?(\u001ahJZ`k\u0018R\fV7j'";
        objectArray[168] = "3T \u00026\u0013m\u000e$\u0010U\t=\u00189\u001b9;i^cCll7\u001b+A)\u0007a\u0003cAU\u000b/\u0016d\u0000>]7^d|";
        objectArray[169] = "\fts,\u0007\u0017\u0016ba1u\u000e\bey'\u0013\u0019)~f'0\u0004\u0011{b1u\u001f\u0013`f{D\u0001Ie;J";
        objectArray[170] = "*\u00036_PY.\u0003pQR x_nFj\u001a#\b7>\u0004\u0018qYiDGJi\bw>";
        objectArray[171] = "5.V~Q\u0019(%B*a\u0002;3$.\u0011\u000e-c\u001eq\u0003\u0017=_\u001do\u0007\u0011he[cP\u0010W";
        objectArray[172] = "tl6\u0007&Z..6\u0018v0$?g+\"Q$(f\u0019F\t}lj\f=Wr91\u000bF\\#=b\u0019yL(*db";
        objectArray[173] = "\u00196uTX{\\$%G)xD'+@~-\u0014vs,F*X4$@V*Ir";
        objectArray[174] = "\u001a)JB]\u0002_;\u001aQ,\nK)\u0010]@8\u001cnK\u0003\u001co_dL[T\u001fL-\u0017F,";
        objectArray[175] = "\u001aFN tWX\rJ!I\u02e7 NOz3P\u001a\bC-2";
        objectArray[176] = "\u0019Y*k8D[\u0012.j\u0005\u01c7#\u0005h%l\u0011\u001b\u0014&-z";
        objectArray[177] = "\u0006=\u001bT4s\u0003}KJN\u0242`'\u000bIse\u000bq\u0013\u0001s";
        objectArray[178] = "1\u0005:{\u0004W,\u000e./4_>\u0011/hY%n\u0004-l\b\u001f1\u00164|4\u001c/\u00122)\u000eZ#E3\u0016";
        objectArray[179] = "ca*LHhyjo\u001a6{e`w]6~$n!\u0011\u000f?\u007f`j!Zmqhj\u001eJffn\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[180] = "n)Sbv\"`%\u0017=K,kJQ\u007fp%i&\u0006a;q";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Velocity.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Velocity.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Velocity.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Velocity.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Velocity.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Velocity.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Velocity.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Velocity.o(clazz3, string2, clazz2)) != null) {
                    Velocity.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Velocity.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Velocity.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Velocity.D(602679441157391L, 0L);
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
        Method method = Velocity.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Velocity.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Velocity.C(l, l2);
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
                clazz3 = Velocity.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Velocity.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Velocity.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Velocity.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Velocity.D(602679441157391L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Velocity.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Velocity.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Velocity.D(602679441157391L, 0L);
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
            if (c == 'Y' || c == '\u00c4' || c == '\u00dc' || c == '\u00fc') {
                field = Velocity.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Y' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Velocity.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Velocity.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Velocity" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Velocity.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Velocity.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Velocity.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


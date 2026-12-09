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
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$188;
import org.rusherhack.client.impl.field397;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Borders
extends ToggleableModule {
    private final BooleanSetting field464;
    private final BooleanSetting field540;
    private final BooleanSetting method39;
    private final BooleanSetting string64;
    private final EnumSetting<Rusherhack$188> invoke39;
    private final BooleanSetting field173;
    private final BooleanSetting method17;
    private final BooleanSetting method45;
    private final BooleanSetting string68;
    private final BooleanSetting field326;
    private final BooleanSetting field330;
    private final ColorSetting field150;
    private final BooleanSetting method53;
    private final ColorSetting field538;
    private final ColorSetting string160;
    private final BooleanSetting decode7;
    private final BooleanSetting string35;
    private final ColorSetting field175;
    private final ColorSetting string75;
    private final BooleanSetting field382;
    private final BooleanSetting field598;
    private final ColorSetting field37;
    private final BooleanSetting field518;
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
    public String getMetadata() {
        long l = a ^ 0x2DC90BDEE646L;
        return this.invoke39.getDisplayValue();
    }

    public Borders() {
        super("Borders", "Shows chunk and region borders", ModuleCategory.RENDER);
        long l = a ^ 0x676224A29744L;
        Borders module_A27211 = this;
        long unused0 = 0x7E838BDAD77F2416L ^ l;
        long unused1 = 0x32E9DF413A8B941DL ^ l;
        Borders module_A272112 = this;
        long unused2 = 0x1106BBD02F983CC4L ^ l;
        long unused3 = 0x3209C162D603AE4EL ^ l;
        module_A27211.invoke39 = new EnumSetting<field397>(ItemUtils.$("YLevel"), InputBuilder.$("Render position"), field397.VOID);
        Borders module_A272113 = this;
        long unused4 = 0x6543789ED1A221FFL ^ l;
        long unused5 = 0x3B36BF71F146CC40L ^ l;
        module_A272112.method53 = new BooleanSetting(ItemUtils.$("Chunk"), InputBuilder.$("Current chunk border"), (4 ^ 5) != 0);
        Borders module_A272114 = this;
        long unused6 = 0x68D5304B487AADD0L ^ l;
        long unused7 = 0x290D316568C19042L ^ l;
        module_A27211.string160 = new ColorSetting(ItemUtils.$("Color"), InputBuilder.$("Color of the border"), ColorUtils.transparency(Color.RED, (int)((Color)((Object)64))));
        Borders module_A272115 = this;
        long unused8 = 0x2FFFFB3ED0FF8C3DL ^ l;
        long unused9 = 0x44030B347CD379BCL ^ l;
        module_A27211.string35 = new BooleanSetting(ItemUtils.$("Fill"), InputBuilder.$("Fill the border"), (2 & 5) != 0);
        Borders module_A272116 = this;
        long unused10 = 0x5568DA6525BAF554L ^ l;
        long unused11 = 0x1B87E54DBE0DE691L ^ l;
        module_A27211.field330 = new BooleanSetting(ItemUtils.$("Outline"), InputBuilder.$("Outline the border"), (2 ^ 3) != 0);
        Borders module_A272117 = this;
        long unused12 = 0x5BB9F2439A08A029L ^ l;
        long unused13 = 0x458E1893FD546065L ^ l;
        module_A27211.field540 = new BooleanSetting(ItemUtils.$("MapArt"), InputBuilder.$("Current map art border"), (4 ^ 5) != 0);
        Borders module_A272118 = this;
        long unused14 = 0x126DABC2E80277C5L ^ l;
        long unused15 = 0x32200F1F04D53219L ^ l;
        module_A27211.field37 = new ColorSetting(ItemUtils.$("Color"), InputBuilder.$("Color of the border"), ColorUtils.transparency(Color.YELLOW, (int)((Color)((Object)64))));
        Borders module_A272119 = this;
        long unused16 = 0x7FDAE63AE09796C4L ^ l;
        long unused17 = 0x508249DCE83B247CL ^ l;
        module_A27211.method17 = new BooleanSetting(ItemUtils.$("Fill"), InputBuilder.$("Fill the border"), 3 >> 2);
        Borders module_A2721110 = this;
        long unused18 = 0x503352A476C8F9F0L ^ l;
        long unused19 = 0x4C18AFD0342E896DL ^ l;
        module_A27211.string68 = new BooleanSetting(ItemUtils.$("Outline"), InputBuilder.$("Outline the border"), (3 & 5) != 0);
        Borders module_A2721111 = this;
        long unused20 = 0x795922DBB2AD6101L ^ l;
        long unused21 = 0x7FC48AE78827BC61L ^ l;
        module_A27211.field464 = new BooleanSetting(ItemUtils.$("Region"), InputBuilder.$("Current region border"), (4 ^ 5) != 0);
        Borders module_A2721112 = this;
        long unused22 = 0x126DABC2E80277C5L ^ l;
        long unused23 = 0x32200F1F04D53219L ^ l;
        module_A27211.string75 = new ColorSetting(ItemUtils.$("Color"), InputBuilder.$("Color of the border"), ColorUtils.transparency(Color.BLUE, (int)((Color)((Object)64))));
        Borders module_A2721113 = this;
        long unused24 = 0x7FDAE63AE09796C4L ^ l;
        long unused25 = 0x508249DCE83B247CL ^ l;
        module_A27211.method39 = new BooleanSetting(ItemUtils.$("Fill"), InputBuilder.$("Fill the border"), 3 >> 2);
        Borders module_A2721114 = this;
        long unused26 = 0x503352A476C8F9F0L ^ l;
        long unused27 = 0x4C18AFD0342E896DL ^ l;
        module_A27211.field326 = new BooleanSetting(ItemUtils.$("Outline"), InputBuilder.$("Outline the border"), (4 ^ 5) != 0);
        Borders module_A2721115 = this;
        long unused28 = 0x2671456CCACA0D8L ^ l;
        long unused29 = 0x24FF3F664C424F6AL ^ l;
        module_A27211.method45 = new BooleanSetting(ItemUtils.$("Axis"), InputBuilder.$("Axis lines"), (3 & 5) != 0);
        Borders module_A2721116 = this;
        long unused30 = 0x126DABC2E80277C5L ^ l;
        long unused31 = 0xBCC46F62BB4F887L ^ l;
        module_A27211.field175 = new ColorSetting(ItemUtils.$("Color"), InputBuilder.$("Color of the line"), Color.GREEN).setAlphaAllowed((2 & 5) != 0);
        Borders module_A2721117 = this;
        long unused32 = 0x698DE09F0B4C0A41L ^ l;
        long unused33 = 0xDDD6574CF17BFE2L ^ l;
        module_A27211.decode7 = new BooleanSetting(ItemUtils.$("Beacon"), InputBuilder.$("Beacon effect border"), (3 & 5) != 0);
        Borders module_A2721118 = this;
        long unused34 = 0x126DABC2E80277C5L ^ l;
        long unused35 = 0x32200F1F04D53219L ^ l;
        module_A27211.field538 = new ColorSetting(ItemUtils.$("Color"), InputBuilder.$("Color of the border"), ColorUtils.transparency(Color.ORANGE, (int)((Color)((Object)64))));
        Borders module_A2721119 = this;
        long unused36 = 0x7FDAE63AE09796C4L ^ l;
        long unused37 = 0x508249DCE83B247CL ^ l;
        module_A27211.field518 = new BooleanSetting(ItemUtils.$("Fill"), InputBuilder.$("Fill the border"), (3 ^ 3) != 0);
        Borders module_A2721120 = this;
        long unused38 = 0x503352A476C8F9F0L ^ l;
        long unused39 = 0x4C18AFD0342E896DL ^ l;
        module_A27211.field598 = new BooleanSetting(ItemUtils.$("Outline"), InputBuilder.$("Outline the border"), (2 ^ 3) != 0);
        Borders module_A2721121 = this;
        long unused40 = 0x56F078BD0153B73CL ^ l;
        long unused41 = 0x7C057197BA430A14L ^ l;
        module_A27211.field382 = new BooleanSetting(ItemUtils.$("SpawnerActivation"), InputBuilder.$("Spawner activation border"), (3 & 5) != 0);
        Borders module_A2721122 = this;
        long unused42 = 0x126DABC2E80277C5L ^ l;
        long unused43 = 0x32200F1F04D53219L ^ l;
        module_A27211.field150 = new ColorSetting(ItemUtils.$("Color"), InputBuilder.$("Color of the border"), ColorUtils.transparency(Color.PINK, (int)((Color)((Object)64))));
        Borders module_A2721123 = this;
        long unused44 = 0x7FDAE63AE09796C4L ^ l;
        long unused45 = 0x508249DCE83B247CL ^ l;
        module_A27211.field173 = new BooleanSetting(ItemUtils.$("Fill"), InputBuilder.$("Fill the border"), 5 >> 3);
        Borders module_A2721124 = this;
        long unused46 = 0x503352A476C8F9F0L ^ l;
        long unused47 = 0x4C18AFD0342E896DL ^ l;
        module_A27211.string64 = new BooleanSetting(ItemUtils.$("Outline"), InputBuilder.$("Outline the border"), (4 ^ 5) != 0);
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = Borders.e("\u00b5", (Object)this, (long)5872555243009504619L, (long)l);
        settingArray[4 ^ 5] = Borders.e("\u00b5", (Object)this, (long)5871118060879461851L, (long)l);
        settingArray[2] = Borders.e("\u00b5", (Object)this, (long)5869106547660321581L, (long)l);
        Borders.e("z", (Object)Borders.e("\u00b5", (Object)module_A27211, (long)5869645035670246559L, (long)l), (Object)settingArray, (long)5865417330865934459L, (long)l);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[2 & 5] = Borders.e("\u00b5", (Object)this, (long)5870114146317509381L, (long)l);
        settingArray2[3 >> 1] = Borders.e("\u00b5", (Object)this, (long)5864819034120078154L, (long)l);
        settingArray2[2] = Borders.e("\u00b5", (Object)this, (long)5870937833626363484L, (long)l);
        Borders.e("z", (Object)Borders.e("\u00b5", (Object)this, (long)5869321585920417879L, (long)l), (Object)settingArray2, (long)5865417330865934459L, (long)l);
        Setting[] settingArray3 = new Setting[3];
        settingArray3[2 & 5] = Borders.e("\u00b5", (Object)this, (long)5869834781078472790L, (long)l);
        settingArray3[2 ^ 3] = Borders.e("\u00b5", (Object)this, (long)5869401299606132581L, (long)l);
        settingArray3[2] = Borders.e("\u00b5", (Object)this, (long)5871884612154527049L, (long)l);
        Borders.e("z", (Object)Borders.e("\u00b5", (Object)this, (long)5870539939443223018L, (long)l), (Object)settingArray3, (long)5865417330865934459L, (long)l);
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[5 >> 3] = Borders.e("\u00b5", (Object)this, (long)5870338291114285860L, (long)l);
        Borders.e("z", (Object)Borders.e("\u00b5", (Object)this, (long)5872136805508035964L, (long)l), (Object)settingArray4, (long)5865417330865934459L, (long)l);
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 ^ 3] = Borders.e("\u00b5", (Object)this, (long)5870813963741518302L, (long)l);
        settingArray5[3 >> 1] = Borders.e("\u00b5", (Object)this, (long)5868663611594150261L, (long)l);
        settingArray5[2] = Borders.e("\u00b5", (Object)this, (long)5869994261061638760L, (long)l);
        Borders.e("z", (Object)Borders.e("\u00b5", (Object)this, (long)5868851120897237937L, (long)l), (Object)settingArray5, (long)5865417330865934459L, (long)l);
        Setting[] settingArray6 = new Setting[3];
        settingArray6[5 >> 3] = Borders.e("\u00b5", (Object)this, (long)5871233402078547629L, (long)l);
        settingArray6[5 >> 2] = Borders.e("\u00b5", (Object)this, (long)5870646502388609478L, (long)l);
        settingArray6[2] = Borders.e("\u00b5", (Object)this, (long)5870232761436086016L, (long)l);
        Borders.e("z", (Object)Borders.e("\u00b5", (Object)this, (long)5870784484073804103L, (long)l), (Object)settingArray6, (long)5865417330865934459L, (long)l);
        Setting[] settingArray7 = new Setting[7];
        settingArray7[5 >> 3] = Borders.e("\u00b5", (Object)this, (long)5872689727503076310L, (long)l);
        settingArray7[3 & 5] = Borders.e("\u00b5", (Object)this, (long)5869645035670246559L, (long)l);
        settingArray7[2] = Borders.e("\u00b5", (Object)this, (long)5869321585920417879L, (long)l);
        settingArray7[3] = Borders.e("\u00b5", (Object)this, (long)5870539939443223018L, (long)l);
        settingArray7[4] = Borders.e("\u00b5", (Object)this, (long)5872136805508035964L, (long)l);
        settingArray7[5] = Borders.e("\u00b5", (Object)this, (long)5868851120897237937L, (long)l);
        settingArray7[6] = Borders.e("\u00b5", (Object)this, (long)5870784484073804103L, (long)l);
        Borders.e("z", (Object)this, (Object)settingArray7, (long)5868980600259049587L, (long)l);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void string11(EventRender3D var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 16[SWITCH]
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
    private static MatchException a(MatchException matchException) {
        return matchException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x722;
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
                throw new RuntimeException("org/rusherhack/client/impl/Borders", exception);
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
            Borders.c[n2] = Borders.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Borders.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Borders" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x359F;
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
                throw new RuntimeException("org/rusherhack/client/impl/Borders", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Borders.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Borders.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Borders" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 55;
            case 1 -> 4;
            case 2 -> 18;
            case 3 -> 5;
            case 4 -> 15;
            case 5 -> 35;
            case 6 -> 8;
            case 7 -> 21;
            case 8 -> 22;
            case 9 -> 40;
            case 10 -> 62;
            case 11 -> 2;
            case 12 -> 14;
            case 13 -> 52;
            case 14 -> 24;
            case 15 -> 37;
            case 16 -> 51;
            case 17 -> 44;
            case 18 -> 13;
            case 19 -> 46;
            case 20 -> 60;
            case 21 -> 53;
            case 22 -> 25;
            case 23 -> 27;
            case 24 -> 20;
            case 25 -> 54;
            case 26 -> 63;
            case 27 -> 59;
            case 28 -> 56;
            case 29 -> 49;
            case 30 -> 31;
            case 31 -> 26;
            case 32 -> 36;
            case 33 -> 61;
            case 34 -> 3;
            case 35 -> 58;
            case 36 -> 16;
            case 37 -> 10;
            case 38 -> 50;
            case 39 -> 29;
            case 40 -> 17;
            case 41 -> 32;
            case 42 -> 34;
            case 43 -> 38;
            case 44 -> 12;
            case 45 -> 1;
            case 46 -> 0;
            case 47 -> 42;
            case 48 -> 9;
            case 49 -> 23;
            case 50 -> 33;
            case 51 -> 19;
            case 52 -> 11;
            case 53 -> 7;
            case 54 -> 28;
            case 55 -> 30;
            case 56 -> 39;
            case 57 -> 45;
            case 58 -> 57;
            case 59 -> 41;
            case 60 -> 47;
            case 61 -> 48;
            case 62 -> 6;
            default -> 43;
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
        Borders.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "Y!j\u0015)3E;hI3'U8#X7/S=y\u0015:6_}\u007f^5\"S!#r\t#X7hI>4\u0005\u0017";
        objectArray[1] = Void.TYPE;
        Borders.k[1] = "java/lang/Void";
        objectArray[2] = "zZaxgxf@c$}lvC(5z\u007fp\u0006s\"|af\u0006K7ae@\\o:f";
        objectArray[3] = Double.TYPE;
        Borders.k[3] = "java/lang/Double";
        objectArray[4] = "u\u001duo+\u000ei\u0007w31\u001ay\u0004<\"6\t\u007fAa$-\u000fs\u0001uo\n\u001en\u001b{/>";
        objectArray[5] = "Fhw\u001e\t\nMgfQh\u0004Flb\u000b";
        objectArray[6] = "eC_=MUyY]aWAiZ\u0016pSIo_L=VMz]\u0016\u03c9";
        objectArray[7] = Integer.TYPE;
        Borders.k[7] = "java/lang/Integer";
        objectArray[8] = "\u001bC\u0003q2\u0000\u001bC\u0014->\u000f\u0001\b\u00143>\u001a\u0006yFfmZ";
        objectArray[9] = "#M\u0018vL??W\u001a*V+/TQ;R#)Q\u000bv_:%\u0011\f=J>%Q\u0018v}% P\r\u000b[>8V\u0011?";
        objectArray[10] = "\u001fs&\\+h\u0003i$\u00001|\u0013jo\u00115t\u0015o5\\0p\u0000mo\u0122";
        objectArray[11] = "_\u0000}QUAC\u001a\u007f\rOUS\u00194\u001cHFU\\i\u001aS@Y\u001c}Qe[_\u001e\u007f\u001eIgU\u0006n\u0016IS";
        objectArray[12] = "pS8B\u0010]pS/\u001e\u001cRj\u0018/\u0000\u001cGmi\u007f]M";
        objectArray[13] = ".*e\\\u0005\u0001.*r\u0000\t\u000e4ar\u001e\t\u001b3\u0010'AP";
        objectArray[14] = "\u007fbR\u001d?\u001f\u007fbEA3\u0010e)E_3\u0005bX\u0014\u0005a@";
        objectArray[15] = "\u0001_\u0015%TZ\u0001_\u0002yXU\u001b\u0014\u0002gX@\u001ceS8\n\u000b";
        objectArray[16] = "kzeUk+`ut\u001a\u0007(nwvU+";
        objectArray[17] = Boolean.TYPE;
        Borders.k[17] = "java/lang/Boolean";
        objectArray[18] = "i6\u0015\u0012\u0001-w>\u000f]c1p#";
        objectArray[19] = "\u000f]+dtC\u0011U1+\u0013B\u0000N<q5D";
        objectArray[20] = "h\u0010-\u0006\u00183t\n/Z\u0002'd\tdK\u0006/b\f>\u0006\u000b6nL/^\u000f(s\u0011dZ\u000f(c\u00078\u0006/0b\f>z\u000f(c\u00078\u001b.";
        objectArray[21] = "u\b@BG>i\u0012B\u001e]*y\u0011\t\u000fY\"\u007f\u0014SBT;sTF\u000fV.i\tH\u001eFem\u0015U\u0000QeS7N\u0014\\%X\u001fF\u000fZ%X\u0016H\u000f^\u000et\u000eN\u0018L";
        objectArray[22] = "\u007f\u000f\u0018h7p\u007f\u000f\u000f4;\u007feD\u000f*;jb5[rl";
        objectArray[23] = "\u000bB[X4Q\u000bBL\u00048^\u0011\tL\u001a8K\u0016x\u001bCa\u000f";
        objectArray[24] = "^ge7$y^grk(vD,ru(cC]#,p";
        objectArray[25] = "\f(\r1in\f(\u001amea\u0016c\u001aset\u0011\u0012K,<";
        objectArray[26] = "tP2hXQtP%4T^n\u001b%*TKijtp\u0000";
        objectArray[27] = "\u000f=\u0007}*%\u00042\u00162I(\u0011?\u0019Y|*\u0000,\u0005uk'";
        objectArray[28] = "\u0013A|u\u001e\u0013\u000f[~)\u0004\u0007\u001fX58\u0000\u000f\u0019]ou\r\u0016\u0015\u001d~-\t\b\b@5)\t\b\u0018Viu)\u0010\u0019]o\t\t\b\u0018Vi";
        objectArray[29] = Float.TYPE;
        Borders.k[29] = "java/lang/Float";
        objectArray[30] = "+E]\u0010v&+EJLz)1\u000eJRz<6\u007f\u001a\u000b(}";
        objectArray[31] = "zYN<=$fCL`'0v@\u0007q #p\u0005Zw;%|EN<\n?`Fzw;%|EN";
        objectArray[32] = "\u0017.N5l\u001a\u000b4Liv\u000e\u001b7\u0007xr\u0006\u001d2]5\u007f\u001f\u0011r\\ow\u0003\u000br~tl\u0003\u001c\t]rr\u001c";
        objectArray[33] = "W:D\u0018\u0005YW:SD\tVMqSZ\tCJ\u0000\u0002\u0003P\u0000";
        objectArray[34] = "Sh%@%\nSh2\u001c)\u0005I#2\u0002)\u0010NRc]}S";
        objectArray[35] = "\u0013%LH\u0014^\u000f?N\u0014\u000eJ\u001f<\u0005\u0005\nB\u00199_H\u000fF\f;\u0005\u0316";
        objectArray[36] = "cg D\n=hh1\u000bw%{o8B";
        objectArray[37] = "R\u001e?pM#N\u0004=,W7^\u0007v=S?X\u0002,p^&TB\u001f2P4\\\u0000+";
        objectArray[38] = "`(\\\u0013^-`(KOR\"zcKQR7}\u0012\u001a\t\u0000";
        objectArray[39] = "$\u001c-Bb\u00029\tu`#\u000f!\u000f";
        objectArray[40] = "<^uaj\n\u0015gi{hV\u000fsyx#G\b`\u007f=~A\u0013fs}j\n4wngdJ\u0000)";
        objectArray[41] = "%5\u0000\u0011we9/\u0002Mmq),I\\iy/)\u0013\u0011d`#i\u0012Kl|9i.K`}\u001f3\u000eSv";
        objectArray[42] = "`IJ9H\u001e|SHeR\nlP\u0003tV\u0002jUY9[\u001bf\u0015XcS\u0007|\u0015dyJ\u001e{yX~V\u000fjI";
        objectArray[43] = "<1I-S\u0013 +KqI\u00070(\u0000`M\u000f6-Z-@\u0016:mHf@\u0012&1K-L\t76Bf\u000f+<'[oD";
        objectArray[44] = "\u0011f6FRX8_*\\P\u0004\"K:_\u001b\u0015%X<\u001aF\u0013>^0ZRX\u0019O-@\\\u0018-\u0011";
        objectArray[45] = "#T0\\\u001fV?N2\u0000\u0005B/My\u0011\u0001J)H#\\\fS%\b1\u0017\fW9T2\\\u0000L(S;\u0017Cn#B\"\u001e\b`-R2\u0015\u0002Q5";
        objectArray[46] = "wmvO\u0003\tkwt\u0013\u0019\u001d{t?\u0002\u001e\u000e}1d\u0015\u0018\u0010k1R\u000e\u001d\u0013jJe\b\u001d\u000f";
        objectArray[47] = "y6\u000b0z\rr\"K\u000fiUuK\rceXb0\bemC\u0019";
        objectArray[48] = "+\u00001Yodr\f*G\u001f:t\u001c5^g<v\t$I\u001favX B gt\tg$%?*\u0018>\u001b#={_X\u001e{cj\u0006g\u0018y2-`b@'#t_dBvd\u0012";
        objectArray[49] = "zy:W1\u0010!|:\u0015\\\u0002-+\u0004\u001260,;#\u000e:\u0004:G\"\u0011bS=-6\u0016\"\u0004A~3\u000e7\u0010:{5\u0006,k";
        objectArray[50] = "im\u0014hMPo$Y<|\u0001\u0012mHo\u001eP(-\\f\u0012-jxKc\u0001\u0017*lBo|";
        objectArray[51] = ";P\u0000\u0015\u0019H`U\u0000Wt\\m\u0012;D\u0010Nmn^V\u0014Br\u0014X@\u000eW\u0000";
        objectArray[52] = ")u,\u000fyBhyh\u001c\u001bXo)v\u0006r[\u0015x'\u001ct\u000ez4+Y ?";
        objectArray[53] = "V#\r\u000bMl\u000er\u0013H#)\u00055%\u0012[2\u0001\u0000\b\u0012D-\u0005%l\u001c^2\u0007s\u0006JSj\u000eIR\u001cB/\u0006w\nM\\lh";
        objectArray[54] = "M\u001fy\u0001\b\u000b\u0011]!\u001c5\u001c\u0011\r \u0016bCIP}z\bB\f\u000fu\u0015DNI[";
        objectArray[55] = "V\u0006\u0013l,7\u000eW\r/Bf\u0005\u0010,x&t\u00056=[B4X\u0010\u001d -xTUI\u0011";
        objectArray[56] = "/k\u0004\u0003G!s)\\\u001ez6sy]\u0014-i+$\u0001xGhn{\b\u0017\u000bd+/";
        objectArray[57] = "\u0000w<\u0018_\u0001Nbj\u0015a\u01da?-c\u000b\u0006\u0004\u0007mb\u0015\r";
        objectArray[58] = "FoO7E\u0012\u0007c\u000b$'1=\u001e8X\u001b_A0\u0016%ZS\u0005#";
        objectArray[59] = "qt\u0019+TPqqM'>\u0007 bD\"iP\u007f?\u001fN\u000f\r>u[/R\u0014(o";
        objectArray[60] = "p\u0011\bK\u0012\u0017.Q\u0000U-\u001b,\u0016\u000bJA)xSS\u0014\u0013~(\u000e\u0015V@\u0010|Z\fP-";
        objectArray[61] = "\n&|o=X\u001e7f#P\u0002\u0007+s?9\u000e>%s/=h\n1w=j\u0002\\</4P";
        objectArray[62] = "\u0018cniz\u001b\u000en!}\u000b\u001e\u000fm*fw\u0018\t\u0000<d1\u0007\u001ci.ud\u0007s";
        objectArray[63] = "\u0012@\\d\u001e_QRUld'2fz@)`\u0012@\\d\u001e_QRUl";
        objectArray[64] = "<\u0004u3bHr\u0011#>\\\u018d\u0003^* ;M;\u001e+>0";
        objectArray[65] = "DKj\u0003x1\u0007Yc\u000b\u0002AdiG.\u0002tQDa\u0012=7CMi";
        objectArray[66] = "*8$\u0003)Cd-r\u000e\u0017\u01ae\u0015l(\u0013jA+4y\r)";
        objectArray[67] = "\u0005\u00009F2kT\u001arH\u000e<\u0005\u001d\u0018Oh?\u0005\u001b/X\u000e3\u0015^}\\08\u0001\u001eB";
        objectArray[68] = "\u0010u\u0002>'UDo\u0011(J^\u0010v;74\\\u0019q\u007fgzM\u0012;\u0010+v\bF\n";
        objectArray[69] = "VAv\f`_E\u001a<\u0010\u001e\u0000UZg\u0019r2\u0002\u001d<D'e\u0002B?\u0006xZ\u0004@nA\u001e";
        objectArray[70] = "BL\u0017e[\u000b\u0013V\\kg\\BQ)h\u001bIN]7}\u000eXL-\u00039\u001c\nBO\u001ez\u0016\f/";
        objectArray[71] = "\u001bM4D$'\u000f\\.\bIi\u0018C\"\u0014\u000eyqM\"\u0019&-\u001b\u001b/A/\u0017\u001bM4D$'\u000f\\.\bI";
        objectArray[72] = "~AbXU\u00160T4Uk\u0435A\u001b=K\f\u0013y[<U\u0007";
        objectArray[73] = "nE/\u0001&ieN`ZLglK=\\ U8\u000fb\u000bLb`\t,Qq2`Yb;-k}Q#G63~N]";
        objectArray[74] = "\u001aR\ni,\u007fTG\\d\u0012z%ZTvn#E\\\u0007\"l\u0013G\u0000\u0002d\"sASVf\u0012";
        objectArray[75] = "^\u001emc\u0000E\u0010\u000b;n>\u0192aD2pY@Y\u00043nR";
        objectArray[76] = "Ao\u0017%Ox\u000fzA(q\u04d5~;\u001b5\fz@cJ+O";
        objectArray[77] = ">\u001f3WSvp\neZm\u03d3\u0001ElD\ns9\u0005mZ\u0001";
        objectArray[78] = "F\f};zp\b\u0019+6D\u02a7yV\"(#uA\u0016#6(";
        objectArray[79] = "I@/;4\\Z\u001be'J\u0003J[>.&1\u001d\u001cepuf\u001dCf1,Y\u001bA7vJ";
        objectArray[80] = "@g4r\\,B,}h-zOkWjWiC~k_L~Al\u000f`@.\u001ate=V,^\u0017";
        objectArray[81] = "\u0010\u001d]\u001d;?^\b\u000b\u0010\u0005\u0419/G\u0002\u000eb:\u0017\u0007\u0003\u0010i";
        objectArray[82] = "*c\u0016O\u0004kiq\u001fG~\f\u0011J5$\u0004;0g\f\u001bG)9o";
        objectArray[83] = "\u0018pw\u0002K\u0012\u000b+=\u001e5F\u0017zb\u001cb\u0016N,6p\u000fLNo`O\tN\u001f(";
        objectArray[84] = "6DOGf}hK^\u0005\u001c\u007f?\u0007LYpMkF\u0017\u0003#\u001ah\u001f\u0014Fz%n\u001dE\u0001\u001c'b\u0007C\u000fsknB\u0017>";
        objectArray[85] = "Z\fW=\tC\n\f\u0007sc\u001bW\u0011\t+\u000f)\u0003UPpcD^U\u0011*\\B\\\u0004VL\u0003\u001f\u0004\u001c\u0003qS\u001fTRi";
        objectArray[86] = "s}#\u0006\u001dV=hu\u000b#\u023bLs \u0019\u001cH5-\u007f\u0007\\";
        objectArray[87] = "\f\u0010TV9,B\u0005\u0002[\u0007\u05303DXFz.\r\u001c\tX9";
        objectArray[88] = "a\u0019WoOja\u001c\u0003c%=0\u000f\nfrjnXR\nK4 \u0010\u00100Xoj\f";
        objectArray[89] = "<}x\u0011\u0006.b\"fQt85dZO\u000f/<qgp\u001d3%u\u0016V\u00199:e,\u0016\r06\u0018";
        objectArray[90] = "5-s7\u00149y5w?{\u007fI?g=\u0019.s\u007fs4\u0015S1*d1\u0006iq>m={";
        objectArray[91] = "\u0007J,\u0002TAZS:\u0018/E[R3\u001fCw\r\u0017m@\u0012 \u000b\u001e/\u0017\u001eOG\u0012jC/";
        objectArray[92] = "1\u0002D\u0012}++SI\u0012\u0006$9\u001egNa 7/KVg75\u000fV*l64\r\u0017@:;l\u0004-Aeu2\u0013IWh:&b";
        objectArray[93] = "2\u0012\u001d\u00171\u0016|\u0007K\u001a\u000f\u02dc\rHB\u0004h\u00135\bC\u001ac";
        objectArray[94] = "I<\u0011|2yL/@pN}B+Oi\"O\u0016n\u00177p\u0018F3Qu#v\u0012gHsN";
        objectArray[95] = "AXeP[\u0004SI0P4\u000b@C#(\u000f\u0016MB-R\t\u0000WW_";
        objectArray[96] = "~U1@a)0@gM_\u03dbA\u000fnS8,yOoM3";
        objectArray[97] = ">E6)hm$\u0014;)\u0013b6Y\u001apu\\[\u0018om|<4Tc((\r";
        objectArray[98] = "\u0005N\nC\u0005\u0013\u0007\f\u0012\u001f:\u000b\u0015\u0011\u0001_F\u001c\u0002%\rXF\u0010\u001e\u0011\u001b$G\u000fFF\u001cNS\b\u0006\u0011`\u001dV\u0010\u0013\u0005\u001b\u0018P\u0018\b~";
        objectArray[99] = "?txJU]-e-J:T:d\u0004_JHSu?RU\u000e9#2\n\\4";
        objectArray[100] = "\u0014huK0mZ}#F\u000e\u0284+2*Xih\u0013r+Fb";
        objectArray[101] = "#,;\u0016bP`>2\u001e\u0018%\u001d\u001e\u0016}b\u00009(!B!\u00120 ";
        objectArray[102] = "w$;UcW462]\u00199@\u000f\u001fyFhw$;UcW462]";
        objectArray[103] = "G\"M\u001bpOL6\r$b\u000bN )Dg\tJ_\u0013Mr\u0017Y#\b\u0015q\b'e\u0016\u001cv\u0017\u0018c\u0014M1q\u001d;J\\hN\u001b9\u001b\u001b\u000eKCg\nB1MA6M$d\fG0HN2\u0001\u001f9rNs\u0011He\u0018\u0018~IA_O\u0014r\u001e\u00160\u0003\u00187J'f\u001eEe\n\\c\u0018M~q";
        objectArray[104] = "\u0006l\u000fx0\u000f\u00157EdN[\tf\u001af\u0019\bY;O\ntQPs\u00185rS\u00014";
        objectArray[105] = "mVf$\u001b5.Do,aPZu\u00065\u000ej|C9v\u001cct";
        objectArray[106] = "I\u0002 \\=\u001dZYj@CBJ\u00191I/p\u001c\\m\u0011}'\u001a\u001alU~^FX4HC";
        objectArray[107] = "79{;\u001d\u001d3f#qs{\u0004\u001a\bM)!79{;\u001d\u001d3f#q";
        objectArray[108] = ")X.]0aw\u001d \u000eY`.O{]\u000e7v\u001a$\u000fYh5\u0013sX66p\u001d ";
        objectArray[109] = "\u0000.6c|h\u0013u|\u007f\u0002<\u000f$#}Uo_v~\u001186V1!.>4\u0007v";
        objectArray[110] = "g&Bn9}l2\u0002Q-.h:\u001bQ({|b\u0010358vd}h+\"l \u0006m-*w[";
        objectArray[111] = "X&\u0015\u001d_l\u00163C\u0010a\u04a4g|J\u000e\u0006i_<K\u0010\r";
        objectArray[112] = "\u0011A\\/i/_T\n\"W\u0573.\u001b\u0003<0*\u0016[\u0002\";";
        objectArray[113] = "k\u001d\u001c4,Po\u0001\u00067H\u0520\f\u0018\u000f%*\u00126X\u001b,&o";
        objectArray[114] = "cB\u001e\u0006\f!-WH\u000b2\u009e\\\u0016\u0012\u0016O#bNC\b\f";
        objectArray[115] = "g&if;\u0015t}#zEJd=xs)x3z#-u/3% l#\u00105'q+E";
        objectArray[116] = "\n\u0019R\u001ahHD\f\u0004\u0017V\u02565C\r\t1M\r\u0003\f\u0017:";
        objectArray[117] = "7 \u0016#Q91+\u001c0l*2'\u00023\u0014?2#\u0002#\u001dV2!\u0004#\u0016iq3\r+lkx2\u000by\u0003'tw_H\u00169(%\u001ewU+!-d";
        objectArray[118] = "z\u0006o\f{\u0000*\u0006?B\u0011Xw\u001b1\u001a}j#_hG\u0011\u0007~_)\u001b.\u0001|\u000en}+Y\"\u001f7B-[sXQGu\u0005b\u0001nAwT%g1\u001c/LpZa\u001c\u007f\u0002\u001a";
        objectArray[119] = "n\u0017NGEI \u0002\u0018J{\u019aQCBW\u0006Ko\u001b\u0013IE";
        objectArray[120] = "\u000b\u0017\u0007MR\u0003E\u0002Q@l\u03c64MX^\u000b\u0006\f\rY@\u0000";
        objectArray[121] = ".7iM\u0011f`\"?@/\u04ce\u0011m6^Hc)-7@C";
        objectArray[122] = "\\U>X\f3WA~g\t`@l`\u0001\u001fR]D}\u0007rnQ\u00139\u0004\u00183G\u0011}gKa]Cz\u001cNgUX\u0001";
        objectArray[123] = "e~PWG$nj\u0010hU`l|7\fP|h\u0003U\f\u0001bc<S\u000eP%\u00059\u000bPA|:?\t\u0001\u0006\u001a?gW\u0010_%9e\u0006W9 a;\u0017\u000e\u0006&cjPh\u0003~={\tW\u0005|l<o\u000eC+ij\u0000P\u0006%:\u0003\u0005\u0015Yu?iS\u0018\u0001|\u0005i\u0012\bV o?\u001fP_\u001a83\u0013\u0007\but?VS9#ib\u0004\u0013B&oj\u001fh";
        objectArray[124] = "\u0000\u000b\u0007?\u0006\u000e\u0003NO8o\u000e\u00127\u000f#V\u000e\u0013\u000e\u000f&\u0002\u0002";
        objectArray[125] = "AoU\tn&\u000fz\u0003\u0004P\u055b~5\n\u001a7#Fu\u000b\u0004<";
        objectArray[126] = "%\rO/>vk\u0018\u0019\"\u0000\u0363\u001aYC?}t$\u0001\u0012!>";
        Object[] objectArray2 = objectArray;
        objectArray[127] = "xdx\u0019\u00195sp8&\u000bqqf\u0003G\u0001f\u0018` ^\u001crrw%\u0017\u0017\u000ba~?]\u001eav{vVghu\"\u007fE\r5c ;&Z;dvvI\u00167!\"G\u001f\u000bjsb<\u001a\rbh\u0019";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Borders.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Borders.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Borders.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Borders.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Borders.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Borders.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Borders.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Borders.o(clazz3, string2, clazz2)) != null) {
                    Borders.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Borders.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Borders.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Borders.D(385079310721281L, 0L);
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
        Method method = Borders.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Borders.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Borders.C(l, l2);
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
                clazz3 = Borders.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Borders.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Borders.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Borders.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Borders.D(385079310721281L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Borders.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Borders.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Borders.D(385079310721281L, 0L);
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
            if (c == '\u00b5' || c == '\u00f8' || c == 'j' || c == '\u00c6') {
                field = Borders.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Borders.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Borders.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Borders" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Borders.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Borders.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Borders.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


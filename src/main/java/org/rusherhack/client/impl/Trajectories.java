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
import net.minecraft.class_1667;
import net.minecraft.class_1676;
import net.minecraft.class_1684;
import net.minecraft.class_3855;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractArrow;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Trajectories
extends ToggleableModule {
    private final BooleanSetting invoke137;
    private final BooleanSetting field483;
    private final BooleanSetting string42;
    private final BooleanSetting field226;
    private final BooleanSetting invoke65;
    private final BooleanSetting invoke122;
    private final BooleanSetting field75;
    private final BooleanSetting field544;
    private final NumberSetting<Integer> field106;
    private final ColorSetting field607;
    private final NullSettingImpl invoke59;
    private final BooleanSetting string128;
    private final BooleanSetting invoke5;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public Trajectories() {
        super("Trajectories", "Draws a line to where projectiles will land.", ModuleCategory.RENDER);
        long l = a ^ 0x3D607D1C305DL;
        Trajectories module_EA4702 = this;
        long unused0 = 0x52D94B342ABAE21L ^ l;
        long unused1 = 0x34A042C94B70A894L ^ l;
        Trajectories module_EA47022 = this;
        long unused2 = 0x19CD0712110BA87DL ^ l;
        module_EA4702.invoke137 = new BooleanSetting(Scrollbar.$("Prediction"), (2 ^ 3) != 0);
        Trajectories module_EA47023 = this;
        long unused3 = 0x4542F05C49D5B934L ^ l;
        module_EA47022.field75 = new BooleanSetting(BlockReference.$("Others"), (2 ^ 3) != 0);
        Trajectories module_EA47024 = this;
        module_EA4702.invoke59 = Trajectories.e("S", (Object)Trajectories.e("S", (Object)new NullSettingImpl(), (boolean)((5 >> 2)) != 0, (boolean)((5 >> 3)) != 0, (boolean)((3 >> 2)) != 0, (boolean)((5 >> 3)) != 0, (3 ^ 3) != 0, (long)-8245822063845186824L, (long)l), (3 ^ 3) != 0, (long)-8244534855775494279L, (long)l);
        Trajectories module_EA47025 = this;
        long unused4 = 0x6AE44A205C01AF56L ^ l;
        module_EA4702.field226 = new BooleanSetting(Scrollbar.$("AirBorne"), (4 ^ 5) != 0);
        Trajectories module_EA47026 = this;
        long unused5 = 0x45ABF160395362DFL ^ l;
        module_EA4702.string42 = new BooleanSetting(BlockReference.$("Arrows"), (2 ^ 3) != 0);
        Trajectories module_EA47027 = this;
        long unused6 = 0x2F084E61EFF37357L ^ l;
        module_EA4702.invoke65 = new BooleanSetting("Fireballs", 3 >> 1);
        Trajectories module_EA47028 = this;
        long unused7 = 0xBE38A745CBB00C7L ^ l;
        module_EA4702.field544 = new BooleanSetting(BlockReference.$("Pearls"), (3 & 5) != 0);
        Trajectories module_EA47029 = this;
        long unused8 = 0x4361A3BF62E60446L ^ l;
        module_EA4702.field483 = new BooleanSetting(Scrollbar.$("BowDraw"), (2 & 5) != 0);
        Trajectories module_EA470210 = this;
        long unused9 = 0x5BD5ABC136A54F90L ^ l;
        module_EA4702.string128 = new BooleanSetting(BlockReference.$("Target"), 5 >> 2);
        Trajectories module_EA470211 = this;
        long unused10 = 0x1B1897430D74B362L ^ l;
        module_EA4702.invoke122 = new BooleanSetting(Scrollbar.$("Fill"), (4 ^ 5) != 0);
        Trajectories module_EA470212 = this;
        long unused11 = 0x1153E1F6DBAE2129L ^ l;
        module_EA4702.invoke5 = new BooleanSetting(BlockReference.$("Outline"), 3 >> 1);
        Trajectories module_EA470213 = this;
        long unused12 = 0xEF650347904F4C3L ^ l;
        module_EA4702.field106 = new NumberSetting<Integer>("Width", 2, 2 ^ 3, 5);
        Trajectories module_EA470214 = this;
        long unused13 = 0x104D627C47B0EF4CL ^ l;
        module_EA4702.field607 = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)64))));
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = Trajectories.e("K", (Object)this, (long)-8245930837602045243L, (long)l);
        settingArray[4 ^ 5] = Trajectories.e("K", (Object)this, (long)-8247924254309111640L, (long)l);
        settingArray[2] = Trajectories.e("K", (Object)this, (long)-8247884539107290434L, (long)l);
        Trajectories.e("K", (Object)module_EA4702, (long)-8244219936811925498L, (long)l).addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = Trajectories.e("K", (Object)this, (long)-8247704519394827965L, (long)l);
        settingArray2[4 ^ 5] = Trajectories.e("K", (Object)this, (long)-8244129315814620516L, (long)l);
        Trajectories.e("K", (Object)this, (long)-8245788622455498942L, (long)l).addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[5 >> 3] = Trajectories.e("K", (Object)this, (long)-8248189806007185054L, (long)l);
        Trajectories.e("K", (Object)this, (long)-8244740741880460702L, (long)l).addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[7];
        settingArray4[2 & 5] = Trajectories.e("K", (Object)this, (long)-8245232892896574198L, (long)l);
        settingArray4[4 ^ 5] = Trajectories.e("K", (Object)this, (long)-8244740741880460702L, (long)l);
        settingArray4[2] = Trajectories.e("K", (Object)this, (long)-8244219936811925498L, (long)l);
        settingArray4[3] = Trajectories.e("K", (Object)this, (long)-8246666167944925885L, (long)l);
        settingArray4[4] = Trajectories.e("K", (Object)this, (long)-8245788622455498942L, (long)l);
        settingArray4[5] = Trajectories.e("K", (Object)this, (long)-8244297398454486153L, (long)l);
        settingArray4[6] = Trajectories.e("K", (Object)this, (long)-8247818992913011785L, (long)l);
        this.registerSettings(settingArray4);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void j(EventRender3D var1_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.IfStatement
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

    private boolean a(class_1676 object) {
        boolean bl;
        block26: {
            block27: {
                String string;
                block24: {
                    block25: {
                        block20: {
                            block21: {
                                boolean bl2;
                                block22: {
                                    block23: {
                                        long l = a ^ 0x3EFADF65554L;
                                        string = Search.field608();
                                        Trajectories module_EA4702 = object2;
                                        Object object2 = object;
                                        object = module_EA4702;
                                        try {
                                            bl = object2 instanceof class_1667;
                                            if (string == null) break block20;
                                            if (!bl) break block21;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Trajectories.a(class_1512);
                                        }
                                        class_1667 class_16672 = (class_1667)object2;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl2 = (Boolean)((Trajectories)object).string42.getValue();
                                                        if (string == null) break block22;
                                                        if (bl2) {
                                                        }
                                                        break block23;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw Trajectories.a(class_1513);
                                                    }
                                                    bl2 = ((IMixinAbstractArrow)((Object)class_16672)).rh_invokeIsInGround();
                                                    if (string == null) break block22;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw Trajectories.a(class_1514);
                                                }
                                                if (!bl2) {
                                                }
                                                break block23;
                                            }
                                            catch (class_151 class_1515) {
                                                throw Trajectories.a(class_1515);
                                            }
                                            return (3 & 5) != 0;
                                        }
                                        catch (class_151 class_1516) {
                                            throw Trajectories.a(class_1516);
                                        }
                                    }
                                    bl2 = false;
                                }
                                return bl2;
                            }
                            bl = object2 instanceof class_3855;
                        }
                        try {
                            try {
                                if (string == null) break block24;
                                if (!bl) break block25;
                            }
                            catch (class_151 class_1517) {
                                throw Trajectories.a(class_1517);
                            }
                            class_3855 unused0 = (class_3855)object2;
                            return (Boolean)((Trajectories)object).invoke65.getValue();
                        }
                        catch (class_151 class_1518) {
                            throw Trajectories.a(class_1518);
                        }
                    }
                    bl = object2 instanceof class_1684;
                }
                try {
                    try {
                        if (string == null) break block26;
                        if (!bl) break block27;
                    }
                    catch (class_151 class_1519) {
                        throw Trajectories.a(class_1519);
                    }
                    class_1684 unused1 = (class_1684)object2;
                    return (Boolean)((Trajectories)object).field544.getValue();
                }
                catch (class_151 class_15110) {
                    throw Trajectories.a(class_15110);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7F2A;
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
                throw new RuntimeException("org/rusherhack/client/impl/Trajectories", exception);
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
            Trajectories.c[n2] = Trajectories.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Trajectories.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Trajectories" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xF79;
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
                throw new RuntimeException("org/rusherhack/client/impl/Trajectories", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Trajectories.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Trajectories.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Trajectories" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 46;
            case 1 -> 39;
            case 2 -> 57;
            case 3 -> 53;
            case 4 -> 40;
            case 5 -> 34;
            case 6 -> 50;
            case 7 -> 63;
            case 8 -> 43;
            case 9 -> 42;
            case 10 -> 1;
            case 11 -> 44;
            case 12 -> 5;
            case 13 -> 13;
            case 14 -> 3;
            case 15 -> 45;
            case 16 -> 33;
            case 17 -> 38;
            case 18 -> 9;
            case 19 -> 37;
            case 20 -> 8;
            case 21 -> 29;
            case 22 -> 18;
            case 23 -> 11;
            case 24 -> 17;
            case 25 -> 26;
            case 26 -> 52;
            case 27 -> 12;
            case 28 -> 58;
            case 29 -> 30;
            case 30 -> 41;
            case 31 -> 27;
            case 32 -> 62;
            case 33 -> 59;
            case 34 -> 19;
            case 35 -> 51;
            case 36 -> 54;
            case 37 -> 32;
            case 38 -> 7;
            case 39 -> 56;
            case 40 -> 20;
            case 41 -> 60;
            case 42 -> 2;
            case 43 -> 31;
            case 44 -> 55;
            case 45 -> 23;
            case 46 -> 4;
            case 47 -> 48;
            case 48 -> 6;
            case 49 -> 14;
            case 50 -> 47;
            case 51 -> 0;
            case 52 -> 35;
            case 53 -> 21;
            case 54 -> 49;
            case 55 -> 15;
            case 56 -> 22;
            case 57 -> 10;
            case 58 -> 25;
            case 59 -> 36;
            case 60 -> 16;
            case 61 -> 61;
            case 62 -> 24;
            default -> 28;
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
        Trajectories.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u007f3~2+\u0010c)|n1\u0004s*7\u007f5\fu/m28\u0015yojy-\u0011y/~2\u001a\n|.kO<\u0011d(w{";
        objectArray[1] = "i\u0003[;@Lt\u0016\u0003\u0019\u0001Al\u0010";
        objectArray[2] = "{JW<9lgPU`#xwS\u001eq'pqVD<\"tdT\u001e\u0111";
        objectArray[3] = "1pTTS!-jV\bI5=i\u001d\u0019M=;lGT@$7,A\u001fO0;p\u001d3s10fV\bD&mF";
        objectArray[4] = Void.TYPE;
        Trajectories.k[4] = "java/lang/Void";
        objectArray[5] = "\"y\u0004IDL>c\u0006\u0015^X.`M\u0004YK(%\u0010\u0002BM$e\u0004IxL i\u0006\u0015e\\9\u007f\n\tQ";
        objectArray[6] = "EcZ=_hYyXaE|Iz\u0013pAtO\u007fI=LmC?HgDqY?j|_qNDIzAn";
        objectArray[7] = "&R_\u0006Is8ZEI+o?G";
        objectArray[8] = "n`PJ\u0007\u001erzR\u0016\u001d\nby\u0019\u0007\u001a\u0019d<D\u0001\u0001\u001fh|PJ7\u0004n~R\u0005\u001b8dfC\r\u001b\f";
        objectArray[9] = "+\u001axW(T7\u0000z\u000b2@'\u00031\u001a5S!Fl\u001c.U-\u0006xW\tD0\u001cv\u0017=";
        objectArray[10] = "s@\u0000k\u007f xO\u0011$\u001e.sD\u0015~";
        objectArray[11] = Integer.TYPE;
        Trajectories.k[11] = "java/lang/Integer";
        objectArray[12] = "X\n\u0018/z\\X\n\u000fsvSBA\u000fmvFE0^5$";
        objectArray[13] = "zF\u001a\u0006\u0016tdN\u0000IquuU\r\u0013Ws";
        objectArray[14] = "*\u0012P\u0015h/6\bRIr;&\u000b\u0019Xv3 \u000eC\u0015s75\f\u0019\u023c";
        objectArray[15] = "\u007f;h>(%\u007f;\u007fb$*ep\u007f|$?b\u0001-\"|{";
        objectArray[16] = Boolean.TYPE;
        Trajectories.k[16] = "java/lang/Boolean";
        objectArray[17] = Double.TYPE;
        Trajectories.k[17] = "java/lang/Double";
        objectArray[18] = "h\u0016\u001cm\u0010dc\u0019\r\"wfv\u0012\riL";
        objectArray[19] = "<F$BH%7I5\r$&9K7B\b";
        objectArray[20] = "\u0019bk\n3/\u0019b|V? \u0003)|H?5\u0004X-\u0017m~";
        objectArray[21] = "X;w{\u0003[D!u'\u0019OT\">6\u001dGR'd{\u0010^^gu#\u0014@C:>'\u0014@S,b{4XR'd\u0007\u0014@S,bf5";
        objectArray[22] = "b{\u0017rzrb{\u0000.v}x0\u00000vh\u007fARi&";
        objectArray[23] = "\f \u000ew?n\f \u0019+3a\u0016k\u001953t\u0011\u001aKoe1";
        objectArray[24] = "EPK\u0016\u0011\u0001YJIJ\u000b\u0015II\u0002[\u000f\u001dOLX\u0016\u02c4";
        objectArray[25] = "\u0011='3CL\r'%oYX\u001d$n~]P\u001b!43\u0446";
        objectArray[26] = "\u0016Hv$N\u0000\u0016HaxB\u000f\f\u0003afB\u001a\u000br6?\u001b^";
        objectArray[27] = "eay4&Jy{{h<^ix0y8Vo}j4=Rz\u007f0\u036a";
        objectArray[28] = "-_!\u000fA@&P0@<X5W9\t";
        objectArray[29] = "Us\u0012^S1Us\u0005\u0002_>O8\u0005\u001c_+HITC\u0007";
        objectArray[30] = "\u0019r%cQ3\u0019r2?]<\u000392!])\u0004Hbt\no";
        objectArray[31] = Float.TYPE;
        Trajectories.k[31] = "java/lang/Float";
        objectArray[32] = "E\u001ev\u001c<rE\u001ea@0}_Ua^0hX$3\u0001a\"";
        objectArray[33] = "LX\u0014{\u001cAPB\u0016'\u0006U@A]6\u0001FF\u0004\u0006!\u0007XP\u00040:\u0002[Q\u007f\u0007<\u0002G";
        objectArray[34] = "9\b\u0019O\u0006K%\u0012\u001b\u0013\u001c_5\u0011P\u0002\u0018W3\u0014\nO\u0015N?T\u0018\u0004\u0015J#\b\u001bO\u0019Q2\u000f\u0012\u0004Zs9\u001e\u000b\r\u0011}7\u000e\u001b\u0006\u001bL/";
        objectArray[35] = "GB\u0006D\u001d!n{\u001a^\u001f}to\n]Tls|\f\u0018\tjhz\u0000X\u001d!Ok\u001dB\u0013a{5";
        objectArray[36] = "!\u0018l\u0010\nS=\u0002nL\u0010G-\u0001%]\u0014O+\u0004\u007f\u0010\u0019V'Dm[\u0019R;\u0018n\u0010\u001bI#\u0007jP\u001c\b/\u0018l\u0010:J!\t`l\u001d@+\u0018nP\u001bC";
        objectArray[37] = "i\\\u001cXT6uF\u001e\u0004N\"eEU\u0015J*c@\u000fXG3o\u0000\u001d\u0013G7s\\\u001eXK,b[\u0017\u0013\b\u000eiJ\u000e\u001aC";
        objectArray[38] = "+\t\fO@\u0001\u00020\u0010UB]\u0018$\u0000V\tL\u001f7\u0006\u0013TJ\u00041\nS@\u0001# \u0017INA\u0017~";
        objectArray[39] = "\"aAe-\u0001>{C97\u0015.x\b(3\u001d(}Re>\u0004$=S?6\u0018>=I)5\u0011.gUe\f\u0017?|J'=\u0015?";
        objectArray[40] = "\tjqZq\u0016\u0015ps\u0006k\u0002\u0005s8\u0017o\n\u0003vbZb\u0013\u000f6w\u0017`\u0006\u0015ky\u0006pM\u0003vb\u001dw\u001aHQ[\u001d{\n\bYt\u0007w\u0011\u0007{b5q\u0011\to";
        objectArray[41] = "\u0005\u001a@\u001f\u00151\b@\u0018y\u0016a\u0010z\u0013\u001d\u0004al\u001d\u0011\u0001\u0014l\u001e\u001c\u0011F\u0012\f";
        objectArray[42] = "74]z h64\u001a|@Q_\u0016c\u0017yqv2Eexq14";
        objectArray[43] = "mo_2\u0016O)gA'sF1h3d\u001eL8~R#\u001eBo\u0004";
        objectArray[44] = "/)\u0003Ox?+6\u0002A\u001a(}%7Mp\u001a|5\u0010Q|.jI\u0015O%?nqVHf0\u0011r\u0001Wu;p5\u0001Y\"A";
        objectArray[45] = ")\u0015l!\u0018?s\u000ek4jq+\u0011k4-aBE)gU5>\u0010d9\u0001\u000f)\u0015l!\u0018?s\u000ek4j";
        objectArray[46] = "7_\u0012IwotA\u0019M\r\u0461\u000e\u0012\u0015BumaQH@j";
        objectArray[47] = "\u0018\u001f\bp~D\u001c\u0000\t~\u001cUK\u00039fxGK\u007fY~}\u0004E\u0003^m`\u0004&";
        objectArray[48] = "\u00059#\u0012EEF'(\u0016?\u0522<t$\u0019GGS7y\u001bX";
        objectArray[49] = "KX>HHEKX?Q3^\u0017\u00173/\u0003\u001aHZdSVW\u0016\u000e^";
        objectArray[50] = "\"06.)Ff8(;LNb2%\u0007-Du[j.tG|43~4\u0012\u0018k7{)Fw2g;|\"(dd|v^}):(L\u0019u<59-^u2bC";
        objectArray[51] = "\u0016'\u0011\bD\u001aOwQ] \u0010K6I\nL\"\u001fr\u0012T \u001fX1K\u001fX\tO+OmJ\u000b]([\u0015\\\u001cG,)\u0007^\u000eD8Q\u0011I\u0014@J\u0019\u0000\u0018\u0010B%@PXE&";
        objectArray[52] = "yE8Vo<p\u0018}P\r9r\u0013`\u0005d5K\u001d`\u0015`S\u007f\u0018>SolgLeT\r";
        objectArray[53] = "\"$U\u0018&r\"$T\u0001]sctO\u0016!ue\u0019\u0004\u0010:`s)K\u001f=+\u001f";
        objectArray[54] = "VK+s;xR\u000bsy\u0006uVGO/`vVAx8\u0006 PWx'bdXImB";
        objectArray[55] = "\u0000B*3\u001fDC\\!7eC9\\,5\u0018F@_23\u0019*WU*)\tSTK,(e";
        objectArray[56] = "LY!Z9oH\u0019yP\u0004bLUZ\u0002xw@YD\u0017mfB)~\fi|\u0011Y\"\u0016mm!";
        objectArray[57] = "l\u001ap=\u00174eG5;u%iO1n25\u0000A 9N9?YtbI[l\u001ap=\u00174eG5;u";
        objectArray[58] = ".\u00178y~A.\u00179`\u0005N~VX.:\u001f,\u0010${wAx*fod\u001fpVa|y\u001f\u0013";
        objectArray[59] = "8l\u001b zU{r\u0010$\u0000\u024e\u0001uAv0^d|D9y";
        objectArray[60] = "/\u001ee3ldl\u0000n7\u0016\u029b\u0016Sb8nfy\u0010?:q";
        objectArray[61] = "{Y\bwDmzD\u001c3xjdN\u001c0\u0000\u007fdJ\u001c \t\u0016.\u0018DtBj{U\u001a xrcMJs\u0011pzY\bKH) \u0018@7\u001dd~Lz";
        objectArray[62] = ".eO8k\u0018m{D<\u0011\u0538\u0017|\u0010ew\u001a*qJ=";
        objectArray[63] = "\u000fUm\u0012\\NLKf\u0016&\u04fa6\u0018j\u0019^LY[7\u001bA";
        objectArray[64] = "8tk!JZ{j`%0\u017a\u000187*^Lmh3/K";
        objectArray[65] = "MOFTV\b\u001f\u0014S\u001d?\f\u001cP{BC\u0002\rM[_?^LLQ__^LMH$";
        objectArray[66] = "i\blZn~*\u0016g^\u0014\u00c4PEkQl|?\u00066Ss";
        objectArray[67] = "\u001e\u0004ak,%]\u001ajoV\u0249'If`.'H\n;b1";
        objectArray[68] = ";3\u0014*\u0004e9z\u0004\u007fc,\\#\u0012&]1d?\u001b*\u0006\u0000>'\u0015yR8\".\u0019\"c";
        objectArray[69] = "\u0001[\fA5\u0000NT\u000b\nYV]D\u00173gAQ\n\bO`RL\nk";
        objectArray[70] = "\u0012\f|2;0\u001b\t3{^;{^(ln7\u0014EthcU\u0011[w9<j\t\u000f,>^";
        objectArray[71] = "s\u0006.F\u0004X)\u001d)Sv\t~\u001a\nW\u0012\u0015ufd\u0001HW\"\u001a1L\u0016\u0003\u0018";
        objectArray[72] = "\n$Yl} Jo^3D(\u001ezRt8?\tN^s83\u0015zH\u000f=-LkL7~*\u000fd34)5\u001coRs);K\u0015";
        objectArray[73] = "i\t)\u007fI\u0019&\u0006.4%I1\u001d\b`UUX\f\"7\u001eKg\u0014vl\u0019)";
        objectArray[74] = "\u0011G\\7z;RYW3\u0000\u014b(\n[<x9GI\u0006>g";
        objectArray[75] = "c<)r\f\u0013'47gi\u001b#>:U\u000e\u0007Y:.p\u0000\u000fh+~d\bw3;\u007f$\u000bH+o$#i\u001d5m~}V\u0005a6y\u001fYHgh\u007fc\f\u00059<E$\u0004\u00106-$c\u0004\u001eaW";
        objectArray[76] = "P.M9\fbN9\u0003j|(**U`B5\u00126\\l\u0019\u0004H.R?M<T'^d|";
        objectArray[77] = "^E*\u0014\u0019\\\u001d[!\u0010c[gZ+\u000fX\u000eVW \f\u00052\rYqH\u0001\r\u0015\r*Oc";
        objectArray[78] = "\u001e\u0016\u0005D\u000eTA\u0016\bR3w4j/si-\u001e\u0016\u0005D\u000eTA\u0016\bR";
        objectArray[79] = "K\u0004QX}\u0007B\u0001\u001e\u0011\u0018\u041c\"U\fR#\u0000\u001dMX\t$bK\u0004QX}\u0007B\u0001\u001e\u0011\u0018";
        objectArray[80] = " \t#\u0015v:)\u000f/D\r\u0435O\u001f1X66~\u0012:[k\n\u007fOo\u001b7v*\u00021O\rj+M=\u001ek5s\u0012/$";
        objectArray[81] = "-\u000e([s+i\u00066N\u0016%z\n%P\u0016.p\b5\u0006frj\f$6-\"p\n>Wj\"~]D";
        objectArray[82] = ")SZ\u0011&gv\u000b\u0005\u0003\u001c\u0575I\nZ\u001d{z)\nZ\u001cb\u0001";
        objectArray[83] = "\u0014\u0007\u0013\u0016`1\u0015\u0007T\u0010\u0000,@\u001014JC\u001dSUD:?H\u001e\u000b\u0010\u0000";
        objectArray[84] = ">\u0003 7G\u0003$\u0013{;v\u0526_\u0011 5HXg\r)9\u0013i";
        objectArray[85] = "y\u0002\u001c6tg:\u001c\u00172\u000e\u0575@O\u001b=ve/\fF?i";
        objectArray[86] = "\u0005\u001a\u0006\u000155OUR\u001aI5\u001f?\n\f7(\u001c\u0005*\u0011\b)0\u0012\f\u0017/#\u007f\u0002\u0007Pr-@\u001aS\u000buO";
        objectArray[87] = "v\u0011\u0000y0\")I_k\n\u02e0\u0016\u0016\\{r{lH]-{D";
        objectArray[88] = ".7=mr\u001c/*))N\u001b1 )*6\u000e1$):?gr\"7<.\u0015s\"p:NWtwpk2\u00029)$Qw\f3$/#v\ft\"O";
        objectArray[89] = "9Oc[-\u00000\u0014z^\u0010\u00040\u000fs\u0007|6dL,_/a0\u0018|\thP!Hh\u0001\u0010";
        objectArray[90] = "mKZ\rO/dN\u0015D*\u038e\u0004\u001a\u0007\u0007\u0011(;\u0002S\\\u0016Jn\u001cQ\u0006HuvH\n\u0001* hJP_\u00158<\u0011W=@&>K\t\u0002XreLkWFp?\u0012TO\u0012+8p\u0002\u0006\u001bza\u0015\u000b\u0003T3\u0004";
        objectArray[91] = "UlY\u0006\n[\u0016rR\u0002p\u018bl!^\r\bY\u0003b\u0003\u000f\u0017";
        objectArray[92] = "6k\u0017&\u001fMrc\t3zRa|?*\u001cDSa\u00177\u001a)h}\u0011{B@jd\u00059z\u0012ag\u00141\u001bUaiCK";
        objectArray[93] = "U\u0002\u000e\u001efE\u0016\u001c\u0005\u001a\u001c\u0492lO\t\u0015dG\u0003\fT\u0017{";
        Object[] objectArray2 = objectArray;
        objectArray[94] = "$$g\u001e+\u0004-\"kOP\u0460K8q\u001e3N/awW04!1/\u00142\u000b9et\u0013P\u0004tc*\u0015,Q9=~/0Pv1/Io\b)#\u0015";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Trajectories.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Trajectories.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Trajectories.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Trajectories.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Trajectories.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Trajectories.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Trajectories.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Trajectories.o(clazz3, string2, clazz2)) != null) {
                    Trajectories.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Trajectories.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Trajectories.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Trajectories.D(706702350616458L, 0L);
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
        Method method = Trajectories.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Trajectories.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Trajectories.C(l, l2);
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
                clazz3 = Trajectories.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Trajectories.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Trajectories.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Trajectories.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Trajectories.D(706702350616458L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Trajectories.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Trajectories.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Trajectories.D(706702350616458L, 0L);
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
            if (c == 'K' || c == '\u00e8' || c == '\u00dd' || c == '\u00cc') {
                field = Trajectories.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Trajectories.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Trajectories.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Trajectories" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Trajectories.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Trajectories.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Trajectories.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


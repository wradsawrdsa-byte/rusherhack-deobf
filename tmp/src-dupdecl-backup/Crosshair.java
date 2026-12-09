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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$199;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.Freecam;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl14;
import org.rusherhack.client.impl.events.game.render.Render$30;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Crosshair
extends ToggleableModule {
    private int field423;
    private final NumberSetting<Float> invoke108;
    private final NumberSetting<Float> M;
    private boolean field74;
    private final NumberSetting<Float> string114;
    private final NumberSetting<Float> j;
    private final EnumSetting<Rusherhack$199> field516;
    private final NumberSetting<Float> field224;
    private final BooleanSetting field190;
    private final ColorSetting invoke92;
    private final BooleanSetting field539;
    private final NumberSetting<Float> field187;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] k;
    private static final String[] l;

    public Crosshair() {
        super("Crosshair", "Custom crosshair", ModuleCategory.RENDER);
        long l = a ^ 0x6AA5CFA75B14L;
        long unused0 = 0xD7CC90A02D7C816L ^ l;
        long unused1 = 0x3C36B225ACC98D5FL ^ l;
        Crosshair module_F4C8D7 = this;
        long unused2 = 0x37C49FACBA20D2F4L ^ l;
        this.field516 = new EnumSetting<Rusherhack$199>("Mode", Rusherhack$199.CSGO);
        Crosshair module_F4C8D72 = this;
        long unused3 = 0x7D4246392B40AB1AL ^ l;
        long unused4 = 0x4E394A4270EA7F81L ^ l;
        module_F4C8D7.field539 = new BooleanSetting("Dynamic", "Expands the crosshair while moving", (3 & 4) != 0).setVisibility(() -> {
            long l = a ^ 0x138205B851FFL;
            return ((Rusherhack$199)((Object)((Object)this.field516.getValue()))).equals((Object)Rusherhack$199.CSGO);
        });
        Crosshair module_F4C8D73 = this;
        long unused5 = 0x1C45BFD1320ADA2AL ^ l;
        this.field224 = new NumberSetting<Float>("Length", Float.valueOf(4.0f), Float.valueOf(0.0f), Float.valueOf(100.0f)).setVisibility(() -> {
            long l = a ^ 0x239DBC7C2A1FL;
            return ((Rusherhack$199)((Object)((Object)this.field516.getValue()))).equals((Object)Rusherhack$199.CSGO);
        });
        Crosshair module_F4C8D74 = this;
        long unused6 = 0x788D25AFF741CC7BL ^ l;
        this.invoke108 = new NumberSetting<Float>("Width", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).setVisibility(() -> {
            long l = a ^ 0x18767294DDE2L;
            return ((Rusherhack$199)((Object)((Object)this.field516.getValue()))).equals((Object)Rusherhack$199.CSGO);
        });
        Crosshair module_F4C8D75 = this;
        long unused7 = 0x638991D4BB9FD3C0L ^ l;
        this.j = new NumberSetting<Float>("Gap", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).setVisibility(() -> {
            long l = a ^ 0x1A761E4A0CF9L;
            return ((Rusherhack$199)((Object)((Object)this.field516.getValue()))).equals((Object)Rusherhack$199.CSGO);
        });
        Crosshair module_F4C8D76 = this;
        long unused8 = 0x22A14848100A9EE7L ^ l;
        this.string114 = new NumberSetting<Float>("DynamicGap", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).setVisibility(() -> {
            boolean bl;
            block10: {
                block11: {
                    long l = a ^ 0x36A3AD98F3CBL;
                    String string = Search.field608();
                    try {
                        try {
                            try {
                                try {
                                    bl = ((Rusherhack$199)((Object)((Object)this.field516.getValue()))).equals((Object)Rusherhack$199.CSGO);
                                    if (string == null) break block10;
                                    if (bl) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw Crosshair.a(class_1512);
                                }
                                bl = (Boolean)this.field539.getValue();
                                if (string == null) break block10;
                            }
                            catch (class_151 class_1513) {
                                throw Crosshair.a(class_1513);
                            }
                            if (bl) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1514) {
                            throw Crosshair.a(class_1514);
                        }
                        return (4 ^ 5) != 0;
                    }
                    catch (class_151 class_1515) {
                        throw Crosshair.a(class_1515);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Crosshair module_F4C8D77 = this;
        long unused9 = 0x5DE2A18B7EE6F81DL ^ l;
        this.invoke92 = new ColorSetting("Color", Color.CYAN).setVisibility(() -> {
            long l = a ^ 0x74309CAE99BEL;
            return ((Rusherhack$199)((Object)((Object)this.field516.getValue()))).equals((Object)Rusherhack$199.CSGO);
        });
        Crosshair module_F4C8D78 = this;
        long unused10 = 0x5C9940DAAE5D0D6DL ^ l;
        this.field190 = new BooleanSetting("Outline", (3 & 5) != 0).setVisibility(() -> {
            long l = a ^ 0x6F39B3972736L;
            return ((Rusherhack$199)((Object)((Object)this.field516.getValue()))).equals((Object)Rusherhack$199.CSGO);
        });
        Crosshair module_F4C8D79 = this;
        long unused11 = 0x368E76F4C4AAB34L ^ l;
        this.M = new NumberSetting<Float>("HOffset", Float.valueOf(0.0f), Float.valueOf(-10.0f), Float.valueOf(10.0f)).incremental(1.0);
        Crosshair module_F4C8D710 = this;
        long unused12 = 0x7CBB1868D6481659L ^ l;
        this.field187 = new NumberSetting<Float>("VOffset", Float.valueOf(0.0f), Float.valueOf(-10.0f), Float.valueOf(10.0f)).incremental(1.0);
        Setting[] settingArray = new Setting[10];
        settingArray[2 & 5] = this.field516;
        settingArray[5 >> 2] = this.field539;
        settingArray[2] = this.field224;
        settingArray[3] = this.invoke108;
        settingArray[4] = this.j;
        settingArray[5] = this.string114;
        settingArray[6] = this.invoke92;
        settingArray[7] = this.field190;
        settingArray[8] = this.M;
        settingArray[9] = this.field187;
        this.registerSettings(settingArray);
    }

    @Subscribe
    private void field497(EventCancellableImpl14 object) {
        block14: {
            boolean bl;
            block15: {
                String string;
                block13: {
                    long l = a ^ 0x51681765A1C0L;
                    string = Search.field608();
                    Crosshair module_F4C8D7 = object2;
                    Object object2 = object;
                    object = module_F4C8D7;
                    try {
                        try {
                            bl = ((EventCancellableImpl14)object2).field532().equals((Object)Render$30.CROSSHAIR);
                            if (string == null) break block13;
                            if (bl) {
                            }
                            break block14;
                        }
                        catch (class_151 class_1512) {
                            throw Crosshair.a(class_1512);
                        }
                        bl = Globals.mc.field_1690.method_31044().method_31034();
                    }
                    catch (class_151 class_1513) {
                        throw Crosshair.a(class_1513);
                    }
                }
                try {
                    try {
                        if (string == null) break block15;
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1514) {
                        throw Crosshair.a(class_1514);
                    }
                    bl = Globals.mc.method_53526().method_53536();
                }
                catch (class_151 class_1515) {
                    throw Crosshair.a(class_1515);
                }
            }
            try {
                if (!bl) {
                    ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
                }
            }
            catch (class_151 class_1516) {
                throw Crosshair.a(class_1516);
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(priority=-1)
    public void field142(EventUpdate var1_1) {

    }
    @Subscribe(priority=-99)
    private void field333(EventRender2D var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[TRYBLOCK]], but top level block is 15[SWITCH]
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
    public String getMetadata() {
        long l = a ^ 0x7E0F9CA0C85L;
        return this.field516.getDisplayValue();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xEE9;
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
                throw new RuntimeException("org/rusherhack/client/impl/Crosshair", exception);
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
            Crosshair.c[n2] = Crosshair.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Crosshair.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Crosshair" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7B6;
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
                throw new RuntimeException("org/rusherhack/client/impl/Crosshair", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Crosshair.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Crosshair.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Crosshair" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Crosshair.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 57;
            case 1 -> 2;
            case 2 -> 29;
            case 3 -> 30;
            case 4 -> 12;
            case 5 -> 3;
            case 6 -> 21;
            case 7 -> 44;
            case 8 -> 9;
            case 9 -> 26;
            case 10 -> 38;
            case 11 -> 61;
            case 12 -> 16;
            case 13 -> 11;
            case 14 -> 1;
            case 15 -> 0;
            case 16 -> 28;
            case 17 -> 6;
            case 18 -> 23;
            case 19 -> 14;
            case 20 -> 10;
            case 21 -> 36;
            case 22 -> 59;
            case 23 -> 55;
            case 24 -> 58;
            case 25 -> 52;
            case 26 -> 47;
            case 27 -> 56;
            case 28 -> 25;
            case 29 -> 35;
            case 30 -> 32;
            case 31 -> 4;
            case 32 -> 20;
            case 33 -> 54;
            case 34 -> 50;
            case 35 -> 45;
            case 36 -> 15;
            case 37 -> 22;
            case 38 -> 33;
            case 39 -> 63;
            case 40 -> 27;
            case 41 -> 19;
            case 42 -> 62;
            case 43 -> 49;
            case 44 -> 5;
            case 45 -> 48;
            case 46 -> 31;
            case 47 -> 41;
            case 48 -> 18;
            case 49 -> 8;
            case 50 -> 7;
            case 51 -> 24;
            case 52 -> 46;
            case 53 -> 39;
            case 54 -> 13;
            case 55 -> 43;
            case 56 -> 17;
            case 57 -> 53;
            case 58 -> 51;
            case 59 -> 37;
            case 60 -> 40;
            case 61 -> 60;
            case 62 -> 34;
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
        Crosshair.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "\u0017V\u001eD\\/\u000bL\u001c\u0018F;\u001bOW\tB3\u001dJ\rDG7\bHW\u02f6";
        objectArray[1] = "H\"\u0002x\t'H\"\u0015$\u0005(Ri\u0015:\u0005=U\u0018EgT";
        objectArray[2] = "-@l0MP-@{lA_7\u000b{rAJ0z/*\u0016";
        objectArray[3] = Boolean.TYPE;
        Crosshair.l[3] = "java/lang/Boolean";
        objectArray[4] = "Od??9VS~=c#BC}vr'JEx,?\"NPzv\u0361";
        objectArray[5] = "\u001aL6NYt\u0011C'\u0001$l\u0002D.H";
        objectArray[6] = "\u0004\u001fQ*#;\u0018\u0005Sv9/\b\u0006\u0018g='\u000e\u0003B*8#\u001b\u0001\u0018\u057e";
        objectArray[7] = "c*\u001e1'\tc*\tm+\u0006ya\ts+\u0013~\u0010[*{";
        objectArray[8] = Integer.TYPE;
        Crosshair.l[8] = "java/lang/Integer";
        objectArray[9] = "=\u001d.fY\u007f!\u0007,:Ck1\u0004g+Gc7\u0001=fJz;A/-J~'\u001d,fFe6\u001a%-\u0005^=\b.$Nk0\u0003,\u0005Dn'\u0003,";
        objectArray[10] = "\u0007\\\u001bk=}\u001bF\u00197'i\u000bER&#a\r@\bk.x\u0001\u0000;) j\tB\u000f";
        objectArray[11] = "\u0001|C`{,\u001dfA<a8\re\n-e0\u000b`P`h)\u0007 W+}-\u0007`C`J6\u0002aV\u001dl-\u001agJ)";
        objectArray[12] = "\u0010<MI>8\r)\u0015k\u007f5\u0015/";
        objectArray[13] = "Q.\t_tAM4\u000b\u0003nU]7@\u0012iF[r\u001d\u0014r@W2\t_D[Q0\u000b\u0010hg[(\u001a\u0018hS";
        objectArray[14] = "\f\u0012C+\u0018\u0011\u0010\bAw\u0002\u0005\u0000\u000b\nf\u0005\u0016\u0006NW`\u001e\u0010\n\u000eC+9\u0001\u0017\u0014Mk\r";
        objectArray[15] = "T\u0007\u000bv(7_\b\u001a9I9T\u0003\u001ec";
        objectArray[16] = ".\u001f\u0012B?3.\u001f\u0005\u001e3<4T\u0005\u00003)3%W\\fk";
        objectArray[17] = "\u0006[Y/TL\u0006[NsXC\u001c\u0010NmXV\u001ba\u001e5\t";
        objectArray[18] = "=<\u0018/#!63\t`O\"81\u000b/c";
        objectArray[19] = "\u007f`N\u0013f%czLO|1sy\u0007^x9u|]\u0013}=`~\u0007\u03db";
        objectArray[20] = "RN\ro\rzRN\u001a3\u0001uH\u0005\u001a-\u0001`OtJrR";
        objectArray[21] = "!DX\u0016CB(J[_\u0000O.JO]\u001dIl[\\HKA+EP\u0016|H,OPJ~D2NYQ@H";
        objectArray[22] = "H\u0003\u0011%h\u000bH\u0003\u0006yd\u0004RH\u0006gd\u0011U9W23R";
        objectArray[23] = Void.TYPE;
        Crosshair.l[23] = "java/lang/Void";
        objectArray[24] = "\u0010U\u001b\u00118_\fO\u0019M\"K\u001cLR\\&C\u001aI\b\u0011+Z\u0016\t\u000eZ$N\u001aURv\u0018O\u0011C\u0019M/XMc";
        objectArray[25] = "a\u0017o9M\u0006a\u0017xeA\t{\\x{A\u001c|-/'\u0016^";
        objectArray[26] = "\u0007CR\u000f\u0014y\u001bYPS\u000em\u000bZ\u001bB\t~\r\u001fFD\u0012x\u0001_R\u000f(y\u0005SPS5i\u001cE\\O\u0001";
        objectArray[27] = Double.TYPE;
        Crosshair.l[27] = "java/lang/Double";
        objectArray[28] = Float.TYPE;
        Crosshair.l[28] = "java/lang/Float";
        objectArray[29] = "c\u0014nZ:ac\u0014y\u00066ny_y\u00186{~.)Fn";
        objectArray[30] = "\\f*@\u001d\\\\f=\u001c\u0011SF-=\u0002\u0011FA\\i[G";
        objectArray[31] = "ZUhVF'ZU\u007f\nJ(@\u001e\u007f\u0014J=Go)L\u0012v";
        objectArray[32] = "|k\u001c\u0018:^wd\rWR^yk\u001e";
        objectArray[33] = "`yGow2`yP3{=z2P-{(}C\u0007p\"o";
        objectArray[34] = " 0_Q6(<*]\r,<,)\u0016\u001c(4*,LQ%-&lM\u000b-1<lW\u001d.8,6KQ\u00141.;]\r\r3?7L";
        objectArray[35] = "vJW\u0004\u00148vJ@X\u00187l\u0001@F\u0018\"kp\u0010\u001bL";
        objectArray[36] = "q\b\u0001}ezq\b\u0016!iukC\u0016?i`l2Bb?!";
        objectArray[37] = "?\u0002(\u0013\f)#\u0018*O\u0016=3\u001ba^\u0011.5^<X\n(9\u001e(\u0013;2%\u001d\u001cX\n(9\u001e(";
        objectArray[38] = "vih)G(vi\u007fuK'l\"\u007fkK2kS-7\u001dx!";
        objectArray[39] = "lx\u0003}qYpb\u0001!kM`aJ0oEfd\u0010}b\\j$6&pDfx,2`GBZ-";
        objectArray[40] = "U0/H/BI*-\u00145VY)f\u00051^_,<H<GSl=\u00124[Il\u0018\n<N_0\u001d\u00124[I";
        objectArray[41] = "s\u0005?^}Ho\u001f=\u0002g\\\u007f\u001cv\u0013cTy\u0019,^nMuY=\u0006jSh\u0004v\u0002jSx\u0012*^JKy\u0019,\"jSx\u0012*BK";
        objectArray[42] = "-4(H\u001d\u001c1.*\u0014\u0007\b!-a\u0005\u0003\u0000'(;H\u000e\u0019+h)\u0003\u000e\u001d74*H\u0002\u0006&3#\u0003A$-\":\n\n*#2*\u0001\u0000\u001b;";
        objectArray[43] = "UDR\\\u0010GKLH\u0013XGQFPTQ\\\u0011gKRRW^KwHNBSLAO";
        objectArray[44] = "y%N\u0002Yye?L^Cmu<\u0007OD~sy\\XB`ey\u007fIY\u007f\u007f8G";
        objectArray[45] = ";j\u000b\u0015k|'p\tIqh7sBXu`1v\u0018\u0015xy=6\n^x}!j\t\u0015tf0m\u0000^7D;|\u0019W|";
        objectArray[46] = "j\u0016\u001b\\!\tC/\u0007F#UY;\u0017EhD^(\u0011\u00005BE.\u001d@!\tb?\u0000Z/IVa";
        objectArray[47] = "\tW\u001f\u0005?\u0014\u0015M\u001dY%\u0000\u0005NVH!\b\u0003K\f\u0005$\f\u0016IVN;\u0004\bQ\u000b\u0005*\u0000\u000b@VY(\u000f\u0002@\n\u0005\u050e";
        objectArray[48] = "6\u0002jHyq*\u0018h\u0014ce:\u001b#\u0005gm<\u001eyHbi)\u001c#\u0003}a7\u0004~Hle4\u0015#\u0014nj=\u0015\u007fH\u0405";
        objectArray[49] = "\u0000aKQ\u0006>\u001c{I\r\u001c*\fx\u0002\u001c\u001b9\n=I\t\u0011%\u001b=X\u0006\u0004.AVZ\u001a\u001a?,rB\u001c\u0011'\u0003rN\u0013\u0011";
        objectArray[50] = "\u0004o\u0000$\u0016F\u0003q\u0000#'OVc:5C]V\u001fT9_\u001fZn\t&]\u0011;";
        objectArray[51] = "S'3DT\u0016\u000e81J5,2\u000b\r{\u0005\u0002\u001b}*\nX\u001d\u0019s";
        objectArray[52] = "i[|\u0002\u0007K/\rqJe\u04f7U\u0006{\t\u0005HkF/\n\u000b";
        objectArray[53] = "4\\hG.?bKj\rH\u001a\u0003n\u00177$,`Q6Yr;b\u001b";
        objectArray[54] = "E2!2aRMn( Y\rAv\u001d;=\u001fA\n*0&XJu;k7],";
        objectArray[55] = "\u0015+p6\u0006\u001a\u001d<0gcF\u00122km\u000ftCr;4c\u001e\u0018q7h\tL\u0002*l\n";
        objectArray[56] = "O\u0001\u0006/R\u0001\u0019\u0016\u0004e4\u0002Z\u0001W;OoJ\u001eAeR\u0010[EP`4U\u001e\u0016_>O\u000f\u0019\u0004C_";
        objectArray[57] = "U\u0007rs\u001aH\u001d\u001d+su\u04e7%\u000b#~IVID*$\u0016/";
        objectArray[58] = "!\u001fXKl_v\u0012F\u0015\u000eE'\bW\u001dbwwO\nA0 pI]\u001bo[*NO\u0007\u000e";
        objectArray[59] = ";\rrj|n-\u001e)zD>7\u001b&j-2\u000e\u0015&z)TjA(f%/0F:zD";
        objectArray[60] = "h\u0014\u0010waG>\u0003\u0012=\u0007N~\u0005IanM\u0004TO8;Kn\u0006Uc`)";
        objectArray[61] = "&YPDJP \\DF#\u000e'ZZ\u0019O<w\u001c\u0005F\u001dk'Y\u0005\u0018\u0013W'\u0019AB#\u0005:\u001dE\u0012A\u0013&K\u0001~\u001e\fu\u001aX\u0014L\u0016.A:CDTvDP\u0011^\u000f-&\u0007\u0019\u001cW(LU\u0003G\fJ\u001b]A\u001f\t IG\u001aDk$T\u0003\u001cJ\u0004s\u0018\u0007\u000e#";
        objectArray[62] = "Fsl\nJ{\u000b;e]wcZ6\u0017X\u0011sZ.8\\\u001b\u0018\rw6P\u0016cWp$LwvEs>X\u0018!\tw,1";
        objectArray[63] = "_\\\"\u0007l)\u0001\n<[\f.Y\bP\r~z]\r?Z2~Od";
        objectArray[64] = "{Z|4.\f%]?0\u0010\u000bzSe=G\\+\u0007<k\u0010\u0005\u007fCdoy[x\u0000`";
        objectArray[65] = "S\u000b'&\u0004\u0014\u0015]*nf\u042doX:r\u001e[\t_$r\u0019";
        objectArray[66] = "\u000f\u001f\nP;I\u000e\u0002V/\u0532#\u000f\u001f\nP;I\u000e\u0002V";
        objectArray[67] = ">W\u001ft\u0013bx\u0001\u0012<q\u04d7\u0002Z\u001e}\r'yI\u0015:\u001b";
        objectArray[68] = "N'{G\tMX4 W1\tL26Gv\u0019%lv@P\u0016^6qRLwN'{G\tMX4 W1";
        objectArray[69] = "Oy3\u0010\u001bw\u0011/-L{qU(>.\u0016vS('\u001b\u001fp/#zN\u001b\"S/<\u0004E\u001dMz{\u0014DaA<1J{\u007f\u0014{!K\u0007sR1\u007ft\u0019&\u0015!~\b\u0015`_\u007fAI\u001c\"\u0013#+\u001b\u0006yHA/\u0006B\u007fF.xJFm/";
        objectArray[70] = "Z\n_\u0014k\u0012\\\u000fK\u0016\u0002L[\tUIn~\u000bL\t\u00129)\u000b\u0012\n\u0012`CY\bQI\u0002";
        objectArray[71] = "w\nxj\u0000\u0006m\u0003#hpU\nN'w\u000eA0\u0000,gHy6HdpHCxCt6p";
        objectArray[72] = "f\u001d\b\n\u0000Iu\u0016O\u001c;Sa\u001aK\u001b^_a\rX\u0012;P<KQIG\\z\u0001\u000fvZ^>\r\n\rIUy\u001b1";
        objectArray[73] = "w\u007f8C\u0018*))&\u001fx,m.5`\u0005<s&,J\u0014\u001az,6N\u001e/s*JECzwx6I\u00050)G(\u001cB (;$Z\b~\u0017%q\u001d\u0018\u007fk)7WF@u|pGG<y::\u0019x\"j$z_\b'v>1'E'({(M\u0017=s J\u001a\u001f\u007f+% H\u0005$pG$UA\"~(s\u0019E0\u0017";
        objectArray[74] = "\u000b-WS\u000e\bM{Z\u001bl\u03807|]\\P\u0014].G\u0007\u000b";
        objectArray[75] = ";YS\u001f\u000e$7\u0014O\u0005p/9\u0004[\b'}eR\u0007Zp/(R@\b\u001294\u0004\u0004";
        objectArray[76] = "LE^Z\u0016\u001a\n\u0013S\u0012t\u0178p\u0013\u000e\u0000\u0015\u0005\u000bI\t\u0012\t";
        objectArray[77] = "5({kjOsv*k\r[ah!}ai6.\u007f*6>fq:&h\u0007nfzw\r";
        objectArray[78] = "_;\\{\u0005$\u0019mQ3g\u0254c6]r\u001ba\u0018%V5\r";
        objectArray[79] = "\no%V+OL1tVLPR>{K\u001b\u0007\fl$'(\u0002W)~@\"\u0003\r8";
        objectArray[80] = ",*3\u001c\bEu+`\u00041_%41\u0002]msqi^\r:ru;\u0004PA(r)\u00181";
        objectArray[81] = "kJ^\u001bM*-\u001cSS/\u018dWG_\u0012So,TTUE";
        objectArray[82] = "fPdSbsn\toB\u001dbgRlUCegHh)\u007fq`\u0005}YzmzN\u0005";
        objectArray[83] = "@o+\u001b@\u001dSdl\r{\u001dL\u007fL\u0006\u0000\u0007Kbv\u0006\u0007\u0017!~(\u001a\t\u0007Ljj\u0005@f@o+\u001b@\u001dSdl\r{";
        objectArray[84] = "D>8\u000b\u000eNN?b\u001aoLM~<\u0016\u0003~\u00193`H_)Fh<\u0018U\u0018\u0018m=Ko";
        objectArray[85] = ">1\f,y\u001484\u0018.\u0010J?2\u0006q|xowZ,)/o)Y*rE=3\u0002q\u0010";
        objectArray[86] = "\u000e_R2k+\u0011\u000f^5\n9\u0000\u001d\"/p8\u001b\u0001\u00044c=(\u0000\u001a5vYS[\b)k\"\t\\\u001a5\n";
        objectArray[87] = "\u00101\\{\r\u001b[#]*iFD\"Lr\u0005t\u0016d\u0012,iAT=\u001cm\u0019DH'W\u0015\u000b^JnTe\u000eBP%,";
        objectArray[88] = "YW4Z]bDT)[=`SR$QQR\u0002\u0014y\b\u0000\u0005FC)W\rl\u0006@u\u000b=";
        objectArray[89] = "J?E$\tA\fiHlk\u046fv2D-\u0017\u0004\r!Oj\u0001";
        objectArray[90] = "$FQ|pJb\u0010\\4\u0012\u0496\u0018S\u00023r\t$\u0017U!n";
        objectArray[91] = "bbm9\u000bk$<<9lt:33$;#ddkHUu+03p\u001eg*a";
        objectArray[92] = "L@2\u0018os\b\u0017 \u0004R X\u0002\u0001\u0019)7Q\u0017<&;+H\u0013MDh6KFw\nc&\r~";
        objectArray[93] = "`j711>gt76\u0000#2f\r({95{7(|)_gi4r92s++;X`j711>gt76\u0000";
        objectArray[94] = "\u0001\u00026I_K_T(\u0015?K\fU%K?M\u001eP~D\u0004K\u001bD|-QSXX-B\u0006\u001f\\JD";
        objectArray[95] = "+\u0006.\u001c\u0019\u0004-\u0003:\u001epZ*\u0005$A\u001chxAt\u001aN?*\u0006{@@\u0003*F?\u001apQ7B;J\u0012G+\u0014\u007f&MXxE&L\u001fB#\u001eD\u001b\u0017\u0000{\u001b.I\r[ yyAO\u0003%\u0013+[\u0014XGD#\u0019L]-\u00169B\u0017?z\u001e{\u001a\u0012U(\u0004 Ap\u0002 FxD\u001aP:\u001d#&MXxE&L\u001fB#\u001eD\u001b\u0017\u0000{\u001b.I\r[ y*TI].\u0016}\u0018MOG";
        objectArray[96] = "A*OXw?\u0001~LV\nz\u001d<*Yq`\u001a!\u0010Yvpp=NEx`\u001d)\fZ1\u0001A*OXw?\u0001~LV\n";
        objectArray[97] = "3\u0017 \u000bS<4\u0016d\r/: I}\u001cS-7}q\u001bS!+IggQ1}\u001e\"\u001dR{qZ\u001c\t]y/Os^\u0011}=&";
        objectArray[98] = "C+SFgO^(NG\u0007MI.CMk\u007f\u001fk\u001b\u0016;(@0AS>W\u00191\u0012K\u0007";
        objectArray[99] = "HB\u0015S>6\f\u0017\u0005\u0012O\u001cym'$\u0015FHB\u0015S>6\f\u0017\u0005\u0012";
        objectArray[100] = "h9x$3k'0\"{JLBF\u0012C\nNY[Ihr6$x%'{l{";
        objectArray[101] = "-\u000eR\nc\r%WY\u001b\u001c\f!\u000fN\u001d[\u001cH\tN\u0013,\n8\fR\tgr-\u000eR\nc\r%WY\u001b\u001c";
        objectArray[102] = "$:\rI9Jbd\\I^U|kST\t\u0002\">\n8=\u000bq}I]1Fmg";
        objectArray[103] = " %4@_\u0000)7pA/\u00168&.WxEg{{\u0003/\u0015&t,\u000b\u0013\u0015f0v";
        objectArray[104] = "\u0014~R\u000f;\u0001[w\bPB\u0000\u001d;\nW9m\r$\u001c\t$\u0012\u001c\u007f\r\fBWY,\u0002R9\r^>\u001e3";
        objectArray[105] = "|XQ%e-:\u000e\\m\u00071@UP,{h;F[km";
        objectArray[106] = "7@~8a}q\u001e/8\u0006ic\u0000$.j[3Gys8\fe\u0017+xds2\u001a5&\u0006";
        objectArray[107] = "a\n\u0006\u001b[Q*\u0018\u0007J?\u00079\b\u0012\u0019hWbXLu\u0005T2\u0004\u0017\u000e_S \u0018";
        objectArray[108] = "\u007fd@|E2s)\\f;2q(L`W\u0000!o\u0011<\u0002Ww?C6Y( 2]h;";
        objectArray[109] = "-a`\u0018\u0004\np~b\u0016e\u0014pxBh/{ c'\u001b\u0007\u0011ry|@e";
        objectArray[110] = "s\r/S23v\u0011#ZW\u051eICgZ)is\rlJoQ";
        objectArray[111] = "#S7x.'e\u0005:0L0\u001f\u0003%&\"7y\u0000j&'Y#@4&\"? \u000f4#L";
        objectArray[112] = "bup<9R\"v,`\t^wd}:el&!\"`2;szbgoDb!sb\t";
        objectArray[113] = "%qfCR\u0016c/7C5\t} 8^b^\"|d2R\u001el!<UO\u001dq ";
        objectArray[114] = "i\u0001\u001c\"k/yU\u0007!R.~@:p4-~F\rgh\r\u0013\\Xo6!y\u0002\u000eqjA";
        objectArray[115] = "j\u0003vu\u0003h=\u000eh+arl\u0014y#\r@?W$x\\\u0017g\u0002y-[&9\u0007x~aysQ{-\u000e.?UiD";
        objectArray[116] = "9\u0005\u000e\u007f\u0016mr\u0017\u000f.r0m\u0016\u001ev\u001e\u0002;SB-ro=\u0000\u001fp\t5:\u0012\u0003\u0011";
        objectArray[117] = "O\u001f\u001f\u0002L G\b_S)|H\u0006\u0004YEN\u0019G\\\u0004)$BEX\\CvX\u001e\u0003>";
        objectArray[118] = "k\u001e\u00069}[0F@8\u001fU.%Z7pP8\u0015=b\"^4\u0018F8%L(y";
        objectArray[119] = ">&%@K\u000eto$\fs\u000e(j\u000fZ\u000b\u001c9\u0016)\u0005C\u001b$d6UO\u001cE";
        objectArray[120] = "\u0011N\u0001T\u001a\u0000W\u0018\f\u001cx;-C\u0000]\u0004EVP\u000b\u001a\u0012";
        objectArray[121] = "a\f\u0005&!6f\u0005\u000egG85nW`},9\u001f\u0011>,,";
        objectArray[122] = "h\u001e\u0006\tmL.H\u000bA\u000f\u01ecTC\u0001\u0002oOj\u0003U\u0001a";
        objectArray[123] = "\\}F6CGP0Z,=L^ N!j\u001e\u0002v\u0012r=LOvU!_ZS \u0011";
        Object[] objectArray2 = objectArray;
        objectArray[124] = "\u0002Z`(O\u000b@\u000e~#?Y\u0014BC#VN\u0019_g\"?Z\u0006T60\u0004\\\u0003@4Y";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Crosshair.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                Crosshair.k[n] = clazz = Class.forName(Crosshair.l[n]);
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
        Field field = Crosshair.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Crosshair.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Crosshair.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = Crosshair.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Crosshair.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Crosshair.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Crosshair.o(clazz3, string2, clazz2)) != null) {
                    Crosshair.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Crosshair.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Crosshair.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Crosshair.D(1071714107379571L, 0L);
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
        Method method = Crosshair.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Crosshair.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Crosshair.C(l, l2);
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
                String string2 = Crosshair.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Crosshair.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Crosshair.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Crosshair.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Crosshair.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Crosshair.D(1071714107379571L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Crosshair.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Crosshair.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Crosshair.D(1071714107379571L, 0L);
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
            if (c == '\u00e4' || c == 'Y' || c == '\u00ec' || c == 'H') {
                field = Crosshair.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Crosshair.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Crosshair.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Crosshair" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Crosshair.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Crosshair.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Crosshair.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


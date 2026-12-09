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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_3965;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class BlockOutline
extends ToggleableModule {
    private class_265 field60;
    private class_2338 field582;
    private class_265 field381;
    private final BooleanSetting string129;
    private class_2248 field440;
    private final NumberSetting<Float> method44;
    private final BooleanSetting field493;
    private final ColorSetting field530;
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
    public void onEnable() {
        long l = a ^ 0x748F3D7DA901L;
        ((IMixinGameRenderer)((Object)Globals.mc.field_1773)).setRenderBlockOutline((3 >> 2) != 0);
    }

    private static /* synthetic */ void lambda$onUpdate$0(class_265[] class_265Array, double d, double d2, double d3, double d4, double d5, double d6) {
        long l = a ^ 0x8CC5365C4A9L;
        d -= 0.001;
        d2 -= 0.001;
        d3 -= 0.001;
        d4 += 0.001;
        d5 += 0.001;
        d6 += 0.001;
        class_265Array[5 >> 3] = class_259.method_1082(class_265Array[2 & 5], class_259.method_1081(d, d2, d3, d4, d5, d6), (class_247)((Object)((class_265)((Object)class_247.field_1366))));
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void L(EventUpdate var1_1) {

    }
    @Subscribe(priority=400)
    private void field274(EventRender3D eventRender3D) {
        class_2338 class_23382;
        boolean bl;
        IRenderer3D iRenderer3D;
        BlockOutline module_AF9E7C;
        block30: {
            Object object;
            Object object2;
            String string;
            block29: {
                boolean bl2;
                block28: {
                    BlockOutline module_AF9E7C2;
                    long l;
                    block27: {
                        block26: {
                            l = a ^ 0x6559FFDBC3BFL;
                            string = Search.field608();
                            module_AF9E7C = object2;
                            try {
                                if (Globals.mc.field_1690.field_1842) {
                                    return;
                                }
                            }
                            catch (class_151 class_1512) {
                                throw BlockOutline.a(class_1512);
                            }
                            try {
                                try {
                                    module_AF9E7C2 = module_AF9E7C;
                                    if (string == null) break block26;
                                    if (module_AF9E7C2.field60 == null) return;
                                }
                                catch (class_151 class_1513) {
                                    throw BlockOutline.a(class_1513);
                                }
                                module_AF9E7C2 = module_AF9E7C;
                            }
                            catch (class_151 class_1514) {
                                throw BlockOutline.a(class_1514);
                            }
                        }
                        try {
                            try {
                                if (string == null) break block27;
                                if (module_AF9E7C2.field582 == null) return;
                            }
                            catch (class_151 class_1515) {
                                throw BlockOutline.a(class_1515);
                            }
                            module_AF9E7C2 = module_AF9E7C;
                        }
                        catch (class_151 class_1516) {
                            throw BlockOutline.a(class_1516);
                        }
                    }
                    try {
                        if (module_AF9E7C2.field440 == null) {
                            return;
                        }
                    }
                    catch (class_151 class_1517) {
                        throw BlockOutline.a(class_1517);
                    }
                    iRenderer3D = eventRender3D.getRenderer();
                    bl = (Boolean)module_AF9E7C.string129.getValue();
                    class_23382 = module_AF9E7C.field582;
                    object2 = Globals.mc.field_1773.method_19418().method_19328();
                    CallSite callSite = BlockOutline.e("\u00ea", (Object)BlockOutline.e("\u00ea", (Object)Globals.mc, (long)-6209633480129274109L, (long)l), (long)-6209033149392758596L, (long)l);
                    try {
                        try {
                            try {
                                bl2 = ((class_2382)object2).equals(class_23382);
                                if (string != null) {
                                    if (bl2) return;
                                }
                                break block28;
                            }
                            catch (class_151 class_1518) {
                                throw BlockOutline.a(class_1518);
                            }
                            object = ((class_2338)object2).method_10093(class_2350.method_10142(((class_243)((Object)callSite)).field_1352, ((class_243)((Object)callSite)).field_1351, ((class_243)((Object)callSite)).field_1350).method_10153());
                            if (string != null) {
                            }
                            break block29;
                        }
                        catch (class_151 class_1519) {
                            throw BlockOutline.a(class_1519);
                        }
                        bl2 = ((class_2382)object).equals(class_23382);
                    }
                    catch (class_151 class_15110) {
                        throw BlockOutline.a(class_15110);
                    }
                }
                if (bl2) {
                    return;
                }
                object = module_AF9E7C.method44.getValue();
            }
            object2 = DrawMode.outline(((Float)object).floatValue(), ColorUtils.transparency(module_AF9E7C.field530.getValueRGB(), 1.0f));
            try {
                if (string == null) return;
                if (((Boolean)module_AF9E7C.field493.getValue()).booleanValue()) {
                }
                break block30;
            }
            catch (class_151 class_15111) {
                throw BlockOutline.a(class_15111);
            }
            object2 = ((DrawMode)object2).withFill(module_AF9E7C.field530.getValueRGB());
        }
        IRenderer3D iRenderer3D2 = iRenderer3D;
        iRenderer3D.begin(eventRender3D.getMatrixStack());
        iRenderer3D2.setDepthTest(bl);
        iRenderer3D2.drawShape(module_AF9E7C.field60, class_23382.method_10263(), class_23382.method_10264(), class_23382.method_10260(), (DrawMode)((Object)((class_265)((Object)((DrawMode)object2)))));
        iRenderer3D.end();
    }

    @Override
    public void onDisable() {
        long l = a ^ 0x5B23C35EAC20L;
        ((IMixinGameRenderer)((Object)Globals.mc.field_1773)).setRenderBlockOutline((2 ^ 3) != 0);
    }

    public BlockOutline() {
        super("BlockOutline", "Highlights the block you are looking at", ModuleCategory.RENDER);
        long l = a ^ 0x42FA54208AE1L;
        BlockOutline module_AF9E7C = this;
        BlockOutline module_AF9E7C2 = this;
        long unused0 = 0x2B1CEC161BF2D679L ^ l;
        long unused1 = 0x4AA330A7CE3A494L ^ l;
        BlockOutline module_AF9E7C3 = this;
        long unused2 = 0x4E71D24D50DBC65CL ^ l;
        long unused3 = 0x4A643B56BD567010L ^ l;
        this.method44 = new NumberSetting<Float>("Thickness", "Thickness of the outline", Float.valueOf(1.5f), Float.valueOf(0.1f), Float.valueOf(5.0f)).incremental(0.5);
        BlockOutline module_AF9E7C4 = this;
        long unused4 = 0x8F066F9A4F62A9EL ^ l;
        module_AF9E7C3.string129 = new BooleanSetting("DepthTesting", (3 & 5) != 0);
        BlockOutline module_AF9E7C5 = this;
        long unused5 = 0x3FC502DDE5CE1A91L ^ l;
        long unused6 = 0x2CE252B260BB3212L ^ l;
        module_AF9E7C2.field493 = new BooleanSetting("Fill", "Fill the highlighted block with a color", (2 ^ 3) != 0);
        BlockOutline module_AF9E7C6 = this;
        long unused7 = 0x3C36AD5FDA56DCD4L ^ l;
        module_AF9E7C2.field530 = new ColorSetting("j'E'[", new Color(3 & 4, (int)255, (int)255, (int)50)).setThemeSync((2 ^ 3) != 0);
        module_AF9E7C2.field60 = null;
        module_AF9E7C.field381 = null;
        module_AF9E7C.field582 = null;
        this.field440 = null;
        String[] stringArray = new String[4 ^ 5];
        long unused8 = 0x709B5BDC0F3C21E6L ^ l;
        stringArray[3 & 4] = "BlockHighlight";
        this.addAliases(stringArray);
        Setting[] settingArray = new Setting[4];
        settingArray[3 ^ 3] = this.method44;
        settingArray[3 >> 1] = this.string129;
        settingArray[2] = this.field493;
        settingArray[3] = this.field530;
        this.registerSettings(settingArray);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3FB0;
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
                throw new RuntimeException("org/rusherhack/client/impl/BlockOutline", exception);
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
            BlockOutline.c[n2] = BlockOutline.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockOutline.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BlockOutline" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2ACC;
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
                throw new RuntimeException("org/rusherhack/client/impl/BlockOutline", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BlockOutline.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockOutline.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BlockOutline" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 27;
            case 1 -> 60;
            case 2 -> 18;
            case 3 -> 24;
            case 4 -> 53;
            case 5 -> 48;
            case 6 -> 36;
            case 7 -> 3;
            case 8 -> 20;
            case 9 -> 40;
            case 10 -> 7;
            case 11 -> 11;
            case 12 -> 14;
            case 13 -> 32;
            case 14 -> 55;
            case 15 -> 31;
            case 16 -> 10;
            case 17 -> 41;
            case 18 -> 52;
            case 19 -> 21;
            case 20 -> 57;
            case 21 -> 43;
            case 22 -> 33;
            case 23 -> 30;
            case 24 -> 6;
            case 25 -> 58;
            case 26 -> 56;
            case 27 -> 34;
            case 28 -> 25;
            case 29 -> 62;
            case 30 -> 26;
            case 31 -> 54;
            case 32 -> 17;
            case 33 -> 4;
            case 34 -> 28;
            case 35 -> 37;
            case 36 -> 15;
            case 37 -> 13;
            case 38 -> 42;
            case 39 -> 45;
            case 40 -> 9;
            case 41 -> 35;
            case 42 -> 12;
            case 43 -> 59;
            case 44 -> 39;
            case 45 -> 5;
            case 46 -> 38;
            case 47 -> 1;
            case 48 -> 0;
            case 49 -> 50;
            case 50 -> 44;
            case 51 -> 19;
            case 52 -> 63;
            case 53 -> 51;
            case 54 -> 46;
            case 55 -> 16;
            case 56 -> 2;
            case 57 -> 49;
            case 58 -> 8;
            case 59 -> 47;
            case 60 -> 29;
            case 61 -> 22;
            case 62 -> 23;
            default -> 61;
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
        BlockOutline.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "Y$;*s\u0014Y$,v\u007f\u001bCo,h\u007f\u000eD\u001e{5&I";
        objectArray[1] = "jfn\u000f%\njfyS)\u0005p-yM)\u0010w\\(\u0012{[";
        objectArray[2] = "\u0016#4vlq\n96*ve\u001a:};rm\u001c?'v\u007ft\u0010\u007f!=p`\u001c#}\u0011La\u001756*{vJ\u0015";
        objectArray[3] = Boolean.TYPE;
        BlockOutline.k[3] = "java/lang/Boolean";
        objectArray[4] = Void.TYPE;
        BlockOutline.k[4] = "java/lang/Void";
        objectArray[5] = "\u000bftivQ\u0000ie&\u0017_\u000bba|";
        objectArray[6] = "[c-\u007f\u0018F[c:#\u0014IA(:=\u0014\\FYkb@\u001f";
        objectArray[7] = "<\u0007[,H# \u001dYpR70\u001e\u0012aV?6\u001bH,S;#\u0019\u0012\u00fb";
        objectArray[8] = "-\u0007\u0004j\u0005Q-\u0007\u00136\t^7L\u0013(\tK0=AqY";
        objectArray[9] = "y\u001cd+1\u0016e\u0006fw+\u0002u\u0005-f,\u0011s@p`7\u0017\u007f\u0000d+\u0001\fy\u0002fd-0s\u001awl-\u0004";
        objectArray[10] = Integer.TYPE;
        BlockOutline.k[10] = "java/lang/Integer";
        objectArray[11] = "\u001c\u0005\u0013\fw\"\u0000\u001f\u0011Pm6\u0010\u001cZAi>\u0016\u0019\u0000\fd'\u001aY\u0006Gk3\u0016\u0005Zfw6\u0004:\u001bF`";
        objectArray[12] = Float.TYPE;
        BlockOutline.k[12] = "java/lang/Float";
        objectArray[13] = "JUOt\u0018\\VOM(\u0002HFL\u00069\u0005[@\t[?\u001e]LIOt9LQSA4\r";
        objectArray[14] = "(\u0000\u0013gpK4\u001a\u0011;j_$\u0019Z*nW\"\u001c\u0000gcN.\\\u0007,vJ.\u001c\u0013gAQ+\u001d\u0006\u001agJ3\u001b\u001a.";
        objectArray[15] = "r;6\n\u000fuy4'Ecvw6%\nO";
        objectArray[16] = "\u000e`|Y\u001b.\u000e`k\u0005\u0017!\u0014+k\u001b\u00174\u0013Z:CE";
        objectArray[17] = Double.TYPE;
        BlockOutline.k[17] = "java/lang/Double";
        objectArray[18] = "DNeU\u0019\"DNr\t\u0015-^\u0005r\u0017\u00158Yt\"JA";
        objectArray[19] = "QE2&\u001fWQE%z\u0013XK\u000e%d\u0013ML\u007fu9B";
        objectArray[20] = "#\u0010\u000e\u000bj\u0015#\u0010\u0019Wf\u001a9[\u0019If\u000f>*K\u0017>K";
        objectArray[21] = "anx4{\u0003}tzha\u0017mw1ye\u001fkrk4h\u0006g2zll\u0018zo1hl\u0018jym4L\u0000krkHl\u0018jym)M";
        objectArray[22] = "gkqW\fJ{qs\u000b\u0016^kr8\u001a\u0011Mm7e\u001c\nKawqW0Je{s\u000b-Z|m\u007f\u0017\u0019";
        objectArray[23] = "b\u0004>G*Kb\u0004)\u001b&DxO)\u0005&Q\u007f>x_r";
        objectArray[24] = "O<wa\u001c6O<`=\u00109Uw`#\u0010,R\u00067zIh";
        objectArray[25] = "i\u0017\u000f&\u0003-u\r\rz\u00199e\u000eFk\u001d1c\u000b\u001c&\u00185v\tF\u0378";
        objectArray[26] = "\u0010uM8R@\u001bz\\w/X\b}U>";
        objectArray[27] = "%5>e$'%5)9((?~)'(=8\u000f}~~";
        objectArray[28] = "e\u0018b\u0011Qje\u0018uM]e\u007fSuS]px\"$\r\b;";
        objectArray[29] = "\u0017T\u0004^hZ\u001c[\u0015\u0011\u0000Z\u0012T\u0006";
        objectArray[30] = "i\\f\u000fi8uFdSs,eE/Bw$c@u\u000fz=o\u0000FMt/gBr";
        objectArray[31] = "+\u0007IUC\"7\u001dK\tY6'\u001e\u0000\u0018^%![[\u000fX;7[m\u0014]86 Z\u0012]$";
        objectArray[32] = "M=\nOO\u0001Q'\b\u0013U\u0015A$C\u0002Q\u001dG!\u0019O\\\u0004Ka\f\u0002^\u0011Q<\u0002\u0013NZP*\u0003\u0005X\u0006\f\u0006 \bE\u001dL\b\f\fX&G!\t\u0004O\u0011P";
        objectArray[33] = "\u0017\n\b?\tj\u0017\n\u001fc\u0005e\rA\u001f}\u0005p\n0N%S";
        objectArray[34] = "dG\tV;@dG\u001e\n7O~\f\u001e\u00147Zy}OMo";
        objectArray[35] = "@)u\u0005\u0012/@)bY\u001e ZbbG\u001e5]\u00133\u0018F";
        objectArray[36] = "\u000bIu\t\u0013N\u000bIbU\u001fA\u0011\u0002bK\u001fT\u0016s3\u0014G\u0003\u0006@`T\rxW\u00181";
        objectArray[37] = "bB\u0013$o\u007fbB\u0004xcpx\t\u0004fce\u007fxU?;2oK\u0006yqI>\u0011W";
        objectArray[38] = "BW}\u001aw'BWjF{(X\u001cjX{=_m;\u0002\"~";
        objectArray[39] = "E\u000e[BC\u0016E\u000eL\u001eO\u0019_EL\u0000O\fX4\u001eU\u001dH";
        objectArray[40] = "\u000f4w\u0014\b:\u000f4`H\u00045\u0015\u007f`V\u0004 \u0012\u000e1\r]g";
        objectArray[41] = "\u001blh|K8\u001bl\u007f G7\u0001'\u007f>G\"\u0006V*a\u001e";
        objectArray[42] = ")W^G^>)WI\u001bR13\u001cI\u0005R$4m\u001bP\u0001e";
        objectArray[43] = "EE>\u000e<-EE)R0\"_\u000e)L07X\u007fy\u0019gq";
        objectArray[44] = "YL\u0003\u0006\fyEV\u0001Z\u0016mUUJK\u0011~S\u0010\u0011\\\u0017`E\u00104I\u0017~";
        objectArray[45] = "N'\u001782LR=\u0015d(XB>^u,PD;\u00048!IH{\u0016s!MT'\u00158-VE \u001csntN1\u0005z%z@!\u0015q/KX";
        objectArray[46] = "\u000fx;:Uj\u0013b9fO~\u0003arwKv\u0005d(:Fo\t$:qFk\u0015x9:Dp\rg=zC1\u0001x;:es\u000fi7FBy\u0005x9zDz";
        objectArray[47] = "\u000e'.Ij0\u0012=,\u0015p$\u0002>g\u0004t,\u0004;=Iy5\b{/\u0002y1\u0014',Iu*\u0005 %\u00026\b\u000e1<\u000b}";
        objectArray[48] = "\u0015O\u001f0t\u001c`o\u0014?eS\u001dw\u00078l\u001au";
        objectArray[49] = "\u001aZ\b-cB3c\u00147a\u001e)w\u00044*\u000f.d\u0002qw\t5b\u000e1cB\u0012s\u0013+m\u0002&-";
        objectArray[50] = "\u001eF>C)_E\u000b7KPTAV\\\u001f`V\u001e\u0007 \\\"@N:";
        objectArray[51] = "NM\u0001\u007f\u000b/\u001eOSz5s\u000e\u000e\u000b'N\u001eKK\u001d3Rb\u001c\u0018\u001ey5$\u001a\u0014\t$\blJ\t\\C";
        objectArray[52] = "\u000f\"\\\u0019y$\u0002g\u0005XBt2$\u0005P>!\u000b`Z\u00170\u001d\f\"\u0004\u0015~$H}C\u001bB";
        objectArray[53] = "\u0004?C\u000b\"\u000e_,\u0006\u000b\u001b\nF;Y\f}\u0000;wC\\qTU?O\\|m\u0004(\u0000\tjU\u0000~S\u001d\u001bRC9[Tx\tP|[m";
        objectArray[54] = ";6R\u0012\u007f9t1\n\u0002\u0000fg#l\u0012dtg_\u000eC\u007fym#Y\u0010|3\n";
        objectArray[55] = "G@0:-W\u000eS(bVX\u001bE\u0007m2J\u001bc\u0016NV\b\u0019\u0004=un\fOW)\u0004";
        objectArray[56] = "\u000bu\u0014.\u001e\u0001\rnZ(.\u0000\u0006b@#yWY?\u001bOU\u0012\u000euMrP\fXq";
        objectArray[57] = "?C'\u00191v2\u0006~X\n\u0557\u0002Bx\n6q3\u0012zX3";
        objectArray[58] = "bH\u0013NO9cOGG+2eN\u0012K|e?\u001dH'M7aJ\u0012BL05C";
        objectArray[59] = "|JHi%r{FOb\u0015-wGO5y\u001f#\u0003\u0010i\u0015' AH x8sTKR";
        objectArray[60] = "0$\u000bth[he\u001c;\f@>:\u001e(eL\u00074\u001e8a*c0\u001d.k\u0017+`\u0000{\f";
        objectArray[61] = "x8M\u0012*\u0002+d\u000fC\u0010\\s5\u0019\u0014G\u000b)eDx{\u000eca\u0010\u001d*\\} ";
        objectArray[62] = "\u0012[\u0011l_\u0019\u0014PUe \n\u0018V\rbw]I\u0007S\u000e\u001a\t\u001eP\u000e3RY\u0003\u0005";
        objectArray[63] = "-}pTv\u000b884\u0003\u0019\u0004.:\u0012\u0004\u007f\u0007.<%\u0013\u0019R?$/\u0010\u007f\tr-'i";
        objectArray[64] = "\u0012q3bd\r\u0015m>c_\u0003\u0012`4y31F,k/of\u0015|dteVF &%_";
        objectArray[65] = "''\u0010<n|!<^:^}*0D1\t*tc\u001d]9~*cO<:,w%";
        objectArray[66] = "x>,\u007f;Yu{u>\u0000\u0428Eh$`}\u000f%|$~z";
        objectArray[67] = "<\u0001XA\fco]\u001a\u00106=7\f\fGajm\\R+]o'X\u0005N\f=9\u0019";
        objectArray[68] = "\u000fZuxJf_X'}t2[\u0018v#\u0018\u0000\u000f\\,zOW\t\u000b+ \u0005o\r]x4t";
        objectArray[69] = "\u0010\u0003K\u0019\"J\u000fP^\u001aPB\u0012EQ\u0019<pF\u0001\u0001OP_\u0002\u0001\tD*\u0018\u0001W\n~k\u0017\u0010\u0000\f\u0002(U\u0006P1";
        objectArray[70] = "\"A?O0(7\u0004{\u0018_'!\u0006B\u001b#2-\n\\\u000e6#/zh\u000e/*3\u00056\u000f;pL";
        objectArray[71] = "Ac.:h!I0h/\u0012&Xc4.Eq\u00025jBj%Gv*+bv\u0001c";
        objectArray[72] = "\u000e<%vZ\u0016V}29>\u0019\u000e!)*y\tg\u007f9 U\u0000Z7i=\u0000g\u000e<%vZ\u0016V}29>";
        objectArray[73] = "/(\u0013Mcvk*\t\t\u001dw8$\nUqEla[\u000f'\u0012lf\t\u000e##<d[\u000b\u001d(8?\u0001U `h\"T2";
        objectArray[74] = "\u007f\\\u007fKA\u001er\u0019&\nz\u0492BUgRD\\\"\u001ctJ\u001c";
        objectArray[75] = "\u001f\u001c\t1}ZD\u000fL1DFA\u0018\u0017\u0019%]DdH8y]Q\\Ln*I [\u000f)\"\u0000C\u0000\u001cl\"9";
        objectArray[76] = "\b}OK\u000b\u0016\u000fqH@;I\u0003pH\u0017W{W4\u0018I;GR}\u0011\u001d^\u0016\u0000cPpP\u0010\u001f5E\u0015\u0001B\u0001t(\u001b\u0007]WaMJUC\u0016\fCLJ\u0015\u0003i\u0012\u001eTTng\u0014\u0001\u0002A\u000b6F\u001fC,\u00050YIVITbG\b;CTvO\u0002V\\\u0007cLp";
        objectArray[77] = "s\u0000~Q\u001e\u0010g\u0000`Vq\u0011{\u0002kA\u0014\u001d{\u0015xHq\u001b!\u0018(A\u0014Js\u0006i,\u001f\u0019r\u0014~L\u000b\u0019l\u0013\u0011";
        objectArray[78] = "\tPa^\u007f~\u000fK/XO\u007f\u0004G5S\u0018(Z\u0015j?-!YKkR~,\u0017\u0013";
        objectArray[79] = "<>\u0004\u0006Oz.6\u0007W-v;:\u0012\u0017sq; \u0016k\u001dfn7B\u0005Ujn:{";
        objectArray[80] = "\u0016C46\u001e\u0004SL05z\nG\u000155\u00168\u0013Eln@oAA$k\u0017\n\u0010\u0013:*z\u0004\u0016\fl?\u001fUD\u0012-R\u0011S[D87@\u0001E\u0005UnD\u000eN\u0019>+K\nM}";
        objectArray[81] = "1='\u0017Nzb0iOtr>q{\u0011\u0018@j<'OD\u001753wID&\"bxv";
        objectArray[82] = "'vK\u001c\u001b]$;HM\"D9oV\\ZQ9kVLS8|i\rCS\u0000x?^W\"\b=7Z\u001eL@17W'\u001dW~bA\u001f\u0019\u0001-v0";
        objectArray[83] = "\u0016mWVAZZfUD<Nk|KM\u0000[\u0012~T]\u0003b\n|A\u001a\u0005\u001b\bcQ\u0019<";
        objectArray[84] = "sv\u001aGK\u0010d'\u0015x\u001eLi(\u0011\u0014,\u0018$sLH{\u0018++JFJH)yOx";
        objectArray[85] = "d{kL+G?6bDRZ0{EF*]=[dP.!gjn@5\u001c/:s\u0015R\u001amh0\u0016.Y/~`+";
        objectArray[86] = "\u001c$N\u0002\fMY+J\u0001hCMfO\u0001\u0004q\u0019\"\u0016[S&\u001c$N\u0002\fMY+J\u0001h";
        objectArray[87] = "\b\u007f#\u0003e\u0000\u0005:zB^\u04885y=\u000fg\tR$+\u00012";
        objectArray[88] = "m\u0003tp\u0019\u0017=\u0001&u'C9Aw+Kqm\u0005-r\u001f&kR*(V\u001eo\u0004y<'";
        objectArray[89] = "s\u0018t\u001bJ+v\u0002w\u001b$*g\u000fp\u0002H\u00180M*]\u0018Oh\t!\u0019C\u007fj\u001ca\u000b$";
        objectArray[90] = "%PV~?#e[DaEnZ^Hqy{#\\WazB;^B&|;9AR%E";
        objectArray[91] = "\"-\u0016.c&=~\u0003-\u0011&4j\u0005-jKq/\u00139v7&|\u0010s\u0011q p\u0007.,9pmRI";
        objectArray[92] = "\u001d\u0010\u0010\u0015P@T\u0003\bM+[A\u0015%KFEA2\bM@ \u0016\u0004\u001e@L\u001d^T\u0003\u0015+\u0011U\u0000GPKXF\u0018\u001f+";
        objectArray[93] = "\u0003JG4\tu\u0004F@?9*\bG@hU\u0018\\\u0003\u001059 _AG}T?\fTD\u000fVu\u001f\\RbI&\n_ iR*\f_EhU~\u0005;O5C(\u0017VPfV+e";
        objectArray[94] = "'?\r\u001f\u0004g4zCU}~5,\u0012\u0015\u0001i\"\u0018\u001e\u0012\u0001e>,\bn\f>#/\u0017\u001fD|i(sUMka~\u000f\u0016\u000f}1C";
        objectArray[95] = "r\u001ba-y}t\u0000/+Iws\u001d1+%E'\\otI\u007fs\u0006-w\"xo\u000b,L";
        objectArray[96] = "`n,\u0013\u001e}32nB$#kcx\u0015st13$yOq{7q\u001c\u001e#ev";
        objectArray[97] = "\u000f<\u00170\fy_>E52-[~\u0014k^\u001f\u000f:L=\tH\n<\u0015hV#O3\u0011k2q\baH2\u0003!\n3M\f";
        objectArray[98] = "\u00044YS\u000fK\u000bg\u001c\u0011wm7\u0018i%-7\u00044YS\u000fK\u000bg\u001c\u0011";
        objectArray[99] = "d\u001c25t\\v\u00141d\u0016@n\u001b05QP\u0007O3i|\u0007i\u0007?iq>d\u001c25t\\v\u00141d\u0016";
        objectArray[100] = "Qf\u001d\u0002.@\n+\u0014\nWJ\u0012s\u0000>7O\u0010w\u007f\nm\\\u000fh\u0012\u0015>I\f\u001a\u0014Y&\u001f\u0005\u007fE\u000b8^hqC\u0014nK\r \u0011\n/&\u0003&\u000e\\:CRt\u0010\u001dW\u0019\u0010d\u0019\\4B\u0003!\u0019el\u0016\u0007#B\u0019/T\u0011s\u007f";
        objectArray[101] = "h<'UF\u00053q.]?\t</$T?\f-0'M@R,$}2\u0004S>yxNG\u0011()E";
        objectArray[102] = "XgY;^/[5\u0004}1+RvXb]\u0019\u00065\u00075\nNGgF}K'O4\u0000h1";
        objectArray[103] = "t/\u001aRb\u007fyjC\u0013Y\u00b3IxAX>4$g\u0012M=";
        objectArray[104] = "SJ?-qeF\u0018\"w\npD]0rfB\u0019\u001aj-\n,\u0017Bl+;|\u0015\u0010i\u0015s~M_>qvdN_P";
        objectArray[105] = "\";\u001b\u001a7`1~UPNj1+,\u000f/j&*\u001ek>\u007fa'\u000eS,{?)eP~ldz\u0019\u0013<z4G";
        objectArray[106] = "#g_J):2k\u0007ZS\u0509CgZAo\u007f:eEQlF";
        objectArray[107] = "b&65\u001a.g<55t/v12,\u0018\u001d!shrIJ! 5 \u0013wip(ut";
        objectArray[108] = "_\u0015r\u001c\u0006SY\u000e<\u001a6RR\u0002&\u0011a\u0005\r^z}]\\K\r=\u0000[W\u000f\u0004";
        objectArray[109] = "h2LR\u0016Ym(ORxX|%HK\u0014j+g\u0012\u0015H=m?OW\u001f_n6AIx\u0004/:\u0014\u0012IT-h\u0011,\u0017\u0007k>ZA\bT~=(";
        objectArray[110] = "\u0004yt\u000e\u001c;\u0011+iTg.\u0013n{Q\u000b\u001cN,!\u000fg1\u000ekdH\u0003u\fq 6";
        objectArray[111] = "\n9 a@7\flrg'-\u001a}|?K\u001fN>#g\u0018HN?\u007fd\u0019y\u001e=-a'";
        objectArray[112] = "Nrc=T%C7:|o\u0409s(x|\u0013{C*m<\u0001";
        objectArray[113] = "t\u0001f)|G)\u0016< FN|\u0011\\= Y|\u0017L4!^r*{,\"Tw\u0000\u0006j+Rz\n;\"{O/m=`)\f,\u0011~\"?\\\u0011";
        objectArray[114] = "\u0011\b\u000e5J\u0015\u001cH\u00179q\u001f\u0019t\u00103A\u001bB\u001b\u0016(\u000f\u001d";
        objectArray[115] = "~w&R\tps2\u007f\u00132\u043bCq8^\u000by$,.P^";
        objectArray[116] = ":\"UNX\u00027g\f\u000fc\u03f3\u0007u\u000eD\u0004Ijj]Q\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[117] = "fUxsSL6W*vm\u00182\u0017{(\u0001*fS!qQ}`\u0004&+\u001cEdRu?m";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BlockOutline.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                BlockOutline.j[n] = clazz = Class.forName(k[n]);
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
        Field field = BlockOutline.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BlockOutline.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = BlockOutline.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockOutline.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockOutline.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockOutline.o(clazz3, string2, clazz2)) != null) {
                    BlockOutline.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockOutline.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockOutline.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockOutline.D(408820814215382L, 0L);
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
        Method method = BlockOutline.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BlockOutline.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = BlockOutline.C(l, l2);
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
                clazz3 = BlockOutline.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockOutline.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockOutline.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockOutline.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockOutline.D(408820814215382L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockOutline.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockOutline.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockOutline.D(408820814215382L, 0L);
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
            if (c == 'F' || c == 'H' || c == '\u00cd' || c == '\u00f2') {
                field = BlockOutline.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BlockOutline.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BlockOutline.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BlockOutline" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BlockOutline.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockOutline.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockOutline.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


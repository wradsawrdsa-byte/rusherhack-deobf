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
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.impl.Rusherhack$89;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$255;
import org.rusherhack.client.impl.Rusherhack$268;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.client.impl.render.RenderImpl6;
import org.rusherhack.client.impl.field319;
import org.rusherhack.client.impl.field337;
import org.rusherhack.client.impl.field522;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Chams
extends ToggleableModule {
    private final NullSettingImpl field580;
    private final BooleanSetting field178;
    private final EnumSetting<Rusherhack$268> invoke18;
    private final ColorSetting invoke9;
    private final NullSetting field370;
    public static Chams method39;
    private final NumberSetting<Integer> method15;
    private final EnumSetting<Rusherhack$255> field65;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    private boolean invoke84(class_1297 object) {
        boolean bl;
        block8: {
            block7: {
                long l = a ^ 0x420FA3880CF8L;
                String string = Search.field608();
                Chams module_45F40C = object2;
                Object object2 = object;
                object = module_45F40C;
                try {
                    try {
                        try {
                            if (object2 == null) break block7;
                            bl = ((Chams)object).field580.f((class_1297)object2);
                            if (string == null) break block8;
                        }
                        catch (class_151 class_1512) {
                            throw Chams.a(class_1512);
                        }
                        if (bl) {
                        }
                        break block7;
                    }
                    catch (class_151 class_1513) {
                        throw Chams.a(class_1513);
                    }
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_1514) {
                    throw Chams.a(class_1514);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe(stage=Stage.ON)
    private void field317(EventRenderEntity eventRenderEntity) {
        block5: {
            class_1297 class_12972;
            Chams module_45F40C;
            block4: {
                long l = a ^ 0x2487722FB6CDL;
                Chams module_45F40C2 = class_12973;
                class_1297 class_12973 = eventRenderEntity.getEntity();
                String string = Search.field608();
                try {
                    try {
                        module_45F40C = module_45F40C2;
                        class_12972 = class_12973;
                        if (string == null) break block4;
                        if (!module_45F40C.invoke84(class_12972)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Chams.a(class_1512);
                    }
                    module_45F40C = module_45F40C2;
                    class_12972 = class_12973;
                }
                catch (class_151 class_1513) {
                    throw Chams.a(class_1513);
                }
            }
            EventRenderEntity eventRenderEntity2 = eventRenderEntity;
            eventRenderEntity2.setNodeCollector(module_45F40C.method29(class_12972, (class_11659)((Object)((class_1297)((Object)eventRenderEntity2.getNodeCollector())))));
        }
    }

    public Chams() {
        super("Chams", "Change the way models are rendered", ModuleCategory.RENDER);
        long l = a ^ 0x1B0DF6B7F029L;
        long unused0 = 0xBAC2082B99BE7CCL ^ l;
        long unused1 = 0x51043D9F3411C4FL ^ l;
        Chams module_45F40C = this;
        long unused2 = 0x15B259EB7AB47B5CL ^ l;
        this.invoke18 = new EnumSetting<Rusherhack$268>("Mode", Rusherhack$268.FILL);
        Chams module_45F40C2 = this;
        long unused3 = 0x7BEB00B7D944941L ^ l;
        module_45F40C.field178 = new BooleanSetting("Glint", (3 & 5) != 0).setVisibility(() -> {
            l = a ^ 0x72A30ACD2D87L;            return ((Rusherhack$268)((Object)((Object)this.invoke18.getValue()))).equals((Object)Rusherhack$268.NORMAL);
        });
        Chams module_45F40C3 = this;
        long unused4 = 0x54D8F0EA9B279B5CL ^ l;
        this.field370 = new NullSetting("Fill Settings").setVisibility(() -> {
            l = a ^ 0x5DEDF92E2501L;            return ((Rusherhack$268)((Object)((Object)this.invoke18.getValue()))).equals((Object)Rusherhack$268.FILL);
        });
        Chams module_45F40C4 = this;
        long unused5 = 0x573D762528B20C0CL ^ l;
        module_45F40C4.field65 = new EnumSetting<Rusherhack$255>("ColorMode", Rusherhack$255.STATIC);
        Chams module_45F40C5 = this;
        long unused6 = 0x77FA04AEB59296EAL ^ l;
        module_45F40C4.invoke9 = ((ColorSetting)new ColorSetting("Color", Color.CYAN).setVisibility(() -> {
            l = a ^ 0xF39BC3043A2L;            return ((Rusherhack$255)((Object)((Object)this.field65.getValue()))).equals((Object)Rusherhack$255.CUSTOM);
        })).setAlphaAllowed((3 & 4) != 0).setThemeSync((3 >> 1) != 0);
        Chams module_45F40C6 = this;
        long unused7 = 0x69BCCCE303E9CE4CL ^ l;
        module_45F40C6.method15 = new NumberSetting<Integer>("Alpha", (int)50, 3 & 4, (int)255);
        long unused8 = 0x14964A1EA002AFF1L ^ l;
        long unused9 = 0x1C6353BA077D048DL ^ l;
        this.field580 = new Rusherhack$89(this, "Entities", "Configure the entity types").field425((3 >> 2) != 0, (4 ^ 5) != 0).field112().field572(3 >> 1);
        method39 = this;
        Setting[] settingArray = new Setting[3];
        settingArray[3 & 4] = this.field65;
        settingArray[5 >> 2] = this.invoke9;
        settingArray[2] = this.method15;
        this.field370.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[5 >> 3] = this.invoke18;
        settingArray2[3 & 5] = this.field178;
        settingArray2[2] = this.field370;
        settingArray2[3] = this.field580;
        this.registerSettings(settingArray2);
    }

    private class_11659 method29(class_1297 class_12972, class_11659 class_116592) {
        Object object;
        Chams module_45F40C;
        long l;
        block13: {
            Chams module_45F40C2;
            block11: {
                block12: {
                    boolean bl;
                    block9: {
                        String string;
                        block10: {
                            l = a ^ 0x7D4B3DB0C34CL;
                            string = field337.field608();
                            module_45F40C = object2;
                            try {
                                try {
                                    bl = ((Object)((Object)((Rusherhack$268)((Object)((Setting)((Object)Chams.e("\u00de", (Object)module_45F40C, (long)6933581914026617318L, (long)l))).getValue())))).equals(field522.NORMAL);
                                    if (string == null) break block9;
                                    if (bl) {
                                    }
                                    break block10;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)Chams.e("\u00a2", (Object)class_1512, (long)6928541487828095595L, (long)l);
                                }
                                return new RenderImpl6(class_116592, (3 ^ 3) != 0, -1, (Boolean)((Setting)((Object)Chams.e("\u00de", (Object)module_45F40C, (long)6933501642215233761L, (long)l))).getValue());
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)Chams.e("\u00a2", (Object)class_1513, (long)6928541487828095595L, (long)l);
                            }
                        }
                        try {
                            module_45F40C2 = module_45F40C;
                            if (string == null) break block11;
                            bl = ((Object)((Object)((Rusherhack$255)((Object)((Setting)((Object)Chams.e("\u00de", (Object)module_45F40C2, (long)6927481398310522213L, (long)l))).getValue())))).equals(field319.STATIC);
                        }
                        catch (class_151 class_1514) {
                            throw (Throwable)Chams.e("\u00a2", (Object)class_1514, (long)6928541487828095595L, (long)l);
                        }
                    }
                    try {
                        if (!bl) break block12;
                        object = Chams.e("\u00cb", (Object)RusherHackAPI.colors(), (Object)class_12972, (Object)((Object)Colors$ColorMode.STATIC), (long)6934402617232846700L, (long)l);
                        break block13;
                    }
                    catch (class_151 class_1515) {
                        throw (Throwable)Chams.e("\u00a2", (Object)class_1515, (long)6928541487828095595L, (long)l);
                    }
                }
                module_45F40C2 = module_45F40C;
            }
            object = ((ColorSetting)((Object)Chams.e("\u00de", (Object)module_45F40C2, (long)6928348611781164821L, (long)l))).getValue();
        }
        Object object2 = object;
        return new RenderImpl6(class_116592, (2 ^ 3) != 0, ColorUtils.transparency((Color)object2, (int)((Color)((Object)((Integer)((Setting)((Object)Chams.e("\u00de", (Object)module_45F40C, (long)6928283055851893857L, (long)l))).getValue())))).getRGB(), 3 >> 2);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5509;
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
                throw new RuntimeException("org/rusherhack/client/impl/Chams", exception);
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
            Chams.c[n2] = Chams.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Chams.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Chams" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x63F4;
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
                throw new RuntimeException("org/rusherhack/client/impl/Chams", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Chams.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Chams.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Chams" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 62;
            case 1 -> 33;
            case 2 -> 37;
            case 3 -> 2;
            case 4 -> 4;
            case 5 -> 27;
            case 6 -> 28;
            case 7 -> 38;
            case 8 -> 63;
            case 9 -> 53;
            case 10 -> 15;
            case 11 -> 14;
            case 12 -> 30;
            case 13 -> 5;
            case 14 -> 56;
            case 15 -> 17;
            case 16 -> 25;
            case 17 -> 21;
            case 18 -> 57;
            case 19 -> 58;
            case 20 -> 61;
            case 21 -> 40;
            case 22 -> 36;
            case 23 -> 50;
            case 24 -> 22;
            case 25 -> 24;
            case 26 -> 39;
            case 27 -> 20;
            case 28 -> 18;
            case 29 -> 3;
            case 30 -> 42;
            case 31 -> 13;
            case 32 -> 9;
            case 33 -> 7;
            case 34 -> 44;
            case 35 -> 34;
            case 36 -> 52;
            case 37 -> 23;
            case 38 -> 32;
            case 39 -> 55;
            case 40 -> 35;
            case 41 -> 51;
            case 42 -> 1;
            case 43 -> 54;
            case 44 -> 19;
            case 45 -> 46;
            case 46 -> 43;
            case 47 -> 0;
            case 48 -> 26;
            case 49 -> 45;
            case 50 -> 59;
            case 51 -> 10;
            case 52 -> 29;
            case 53 -> 12;
            case 54 -> 11;
            case 55 -> 49;
            case 56 -> 8;
            case 57 -> 6;
            case 58 -> 16;
            case 59 -> 48;
            case 60 -> 31;
            case 61 -> 41;
            case 62 -> 47;
            default -> 60;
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
        Chams.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "0_r\u0018\r\u0005,EpD\u0017\u0011<F;U\u0013\u0019:Ca\u0018\u0016\u001d/A;\u00eb";
        objectArray[1] = "e\\A$x9e\\Vxt6\u007f\u0017Vft#xf\u00048,g";
        objectArray[2] = "\u001e2n\u0004*\u000e\u001e2yX&\u0001\u0004yyF&\u0014\u0003\b+\u001bqRI";
        objectArray[3] = "R\u000f6p1=N\u00154,+)^\u0016\u007f=/!X\u0013%p\"8TS4(&&I\u000e\u007f,&&Y\u0018#p\u0006>X\u0013%\f&&Y\u0018#\u001b-<T\t(";
        objectArray[4] = Void.TYPE;
        Chams.k[4] = "java/lang/Void";
        objectArray[5] = "Ct:\u0005\fM_n8Y\u0016YOmsH\u0012QIh)\u0005\u0017U\\js\u035b";
        objectArray[6] = "\u0007\u0019\u0003C4)\f\u0016\u0012\fI1\u001f\u0011\u001bE";
        objectArray[7] = Boolean.TYPE;
        Chams.k[7] = "java/lang/Boolean";
        objectArray[8] = "!bO\u0004Vy!bXXZv;)XFZc<X\n\u001f\n";
        objectArray[9] = "GHJ8\u000fd[RHd\u0015pKQ\u0003u\u0012cM\u0014^s\teATJ88\u007f]W~s\teATJ";
        objectArray[10] = "bBp=\u0004 ~Xra\u001e4n[9p\u0019'h\u001edv\u0002!d^p=%0yD~}\u0011";
        objectArray[11] = "c#PtG:h,A;&4c'Ea";
        objectArray[12] = "{.X\rqfg4ZQkrw7\u0011@ozq2K\rj~d0\u0011\u0490";
        objectArray[13] = "\b\u000fY\u001b\u000b&\u0015\u001a\u00019J+\r\u001c";
        objectArray[14] = ":\u0019j#K0\u0013 v9Il\t4f:\u0002}\u000e'`\u007f_{\u0015!l?K020q%Ep\u0006n";
        objectArray[15] = "&d\"\u0002BY-k3M%[8`3\u0006\u001e";
        objectArray[16] = Integer.TYPE;
        Chams.k[16] = "java/lang/Integer";
        objectArray[17] = "\u0010j\u0017\u0006\u0010=\fp\u0015Z\n)\u001cs^K\u000e!\u001av\u0004\u0006\u00038\u00166\u0005\\\u000b$\f6\u001fJ\b-\u001cl\u0003\u00062$\u001ea\u0015Z+&\u000fm\u0004";
        objectArray[18] = "g\u0017)\fFR{\r+P\\Fk\u000e`AXNm\u000b:\fUWaK=G@Sa\u000b)\fwHd\n<qQS|\f E";
        objectArray[19] = "\u0007Ty\u001eex\u001bN{B\u007fl\u000bM0S{d\rHj\u001e~`\u0018J0\u0237";
        objectArray[20] = "Hh\u0014HV-V`\u000e\u0007\u001e-Lj\u0016@\u00176\fK\rF\u0014=Cg1\\\b(N`\u0007[";
        objectArray[21] = "\u00027,i=V\u001e-.5'B\u000e.e$ Q\bk8\";W\u0004+,i\u0001V\u0001)\u0018\";W\u0004+,";
        objectArray[22] = ";\u001f_R_O'\u0005]\u000eE[7\u0006\u0016\u001fBH1CK\u0019YN=\u0003_RoU;\u0001]\u001dCi1\u0019L\u0015C]";
        objectArray[23] = "X,Su\u0003\u0015D6Q)\u0019\u0001T5\u001a8\u001d\tR0@u\u0010\u0010^pR>\u0010\u0014B,Qu\u001c\u000fS+X>_-X:A7\u0014";
        objectArray[24] = "W\r\u0014E\u000e\t~4\b_\fUd \u0018\\GDc3\u001e\u0019\u001aBx5\u0012Y\u000e\t_$\u000fC\u0000Ikz";
        objectArray[25] = "\u0015GBc0[\t]@?*O\u0019^\u000b.-\\\u001f\u001bV(6Z\u0013[Bc\f[\u0017W@?\u0011K\u000eAL#%";
        objectArray[26] = "O\u0011 \rB\tS\u000b\"QX\u001dC\bi@\\\u0015E\r3\rQ\fIM!FQ\bU\u0011\"\r]\u0013D\u0016+F\u001e1O\u00072OU?A\u0017\"D_\u000eY";
        objectArray[27] = "_!<C}bC;>\u001fgvS8u\u000ec~U=/Cfz@?u\u02cc";
        objectArray[28] = "c}X\f\u0006\u0012hrICj\u0011fpK\fF";
        objectArray[29] = "8\u0012t!Kx$\bv}Ql4\u000b=lV\u007f2Np`T`6\u000ew!\\u4\u0005c{Pb9\u0013=LV`:\u0001}k|u4\u0005c{Pb9";
        objectArray[30] = "=<[(Bf!&YtXr1%\u0012e\\z7 H(Qc;`nsC{7<tgSx\u0013\u001eu";
        objectArray[31] = "\u00000\u000f\u001b><\u001c*\rG$(\f)FV  \n,\u001c\u001b-9\u0006l\u001bL?=\n/Fv#%\u00000\u001b";
        objectArray[32] = "TAs\u000e\u001a\u0006H[qR\u0000\u0012XX:C\u0004\u001a^]`\u000e\t\u0003R\u001dgY\u001b\u0007^^:c\u0007\u001fTAg\u0004+\u001cW\\fm\u0007\u0017^";
        objectArray[33] = "\u0010BvIut\fXt\u0015o`\u001c[?\u0004hs\u001a\u001ed\u0013nm\f\u001eR\bkn\ree\u000ekr";
        objectArray[34] = "\u0014 }\n6WZ*8\t\rwt\bFs<]X8;\u0018rW\u001d;";
        objectArray[35] = "}V\u0000\u001cV\u000b-\u001d\u001e\u0004:\u0002|\u00110\u0010^\u0010|m_\u0018G\u0014*\u0006\u0011\u0012\u0002\u0017\u0011";
        objectArray[36] = "ex\u0017%K!ep\u0006vt+6w>6\u001e\u00197g\u0019*\u0012-!\u001b\n,\u000e\" `]%E!Z YzN/ci\u001dsJB";
        objectArray[37] = "\tgJ`H4[|K[\u0262VMkU<Oj\u000exB[\u000elV;\u001d1\f=Lf'a\u000e0\u000f>Mc_*R\u0004";
        objectArray[38] = "\u007f_%zg1fT!u\\?\u007fB<y\u001b/\u0016L*+e*kF.z,A\u007f_%zg1fT!u\\";
        objectArray[39] = "F0fxsg\u00133r<\n$\u0011(J f273h#g4\u00003vG0e\u001ak6-24\u00006\f|6nF955rgBT";
        objectArray[40] = "bg-#HD0|,\u0018\u013f&eg!vRVbbxz";
        objectArray[41] = "p5M0p\u0016p=\\cO\u001a\"*a7+\b\"V\u000fb\u007f\u001br8\u0002n$\u0010O";
        objectArray[42] = "0g\bIcf0kAA\u00002Z)\u000f\u0016c}jx\bBm\u001ef*\u000bNc.7-_@\u0000";
        objectArray[43] = "\u0002^\u0000@uy\u0007\t\u0007\u0012\u0016\u000e=l!6SE\u0002^\u0000@uy\u0007\t\u0007\u0012";
        objectArray[44] = "y\nS`w\u0000)AMx\u001b\u001dxMtac\u0006|xYa|\u0019x]=8v[-V@4vV-1Q>u\u0003yW\u0001uk\u001b\u0015";
        objectArray[45] = "\u0016M=\u000bE=\u0000I}\u000b+\u015dzF#B\u001bjCP'\u0002\u001b\u0004";
        objectArray[46] = "i6\u0010}qd9}\u000ee\u001dyhq yfcol\u001ayas\u0005`Eubet=Bs&\u0002i6\u0010}qd9}\u000ee\u001d";
        objectArray[47] = "z~?\fxMq$7@\u0013Z3f&\u0019h7z'\u007f\u0013.Yw+$\u0018\u0013\n'&w\u001an\u0006'+w}";
        objectArray[48] = "~i\tvh\"+l\u00077\u0019x}3Qwb\u0013~)\bl~pj7[<\u0019";
        objectArray[49] = "3 BW\u000bT%$\u0002We\u0003_:T\u0015\u0002\u0016cyG\u0002eP2z\u0003\u0000\u0018\\2w\u0003g";
        objectArray[50] = "Y~#C8*\u000be\"x\u03e3H\r{#\u0001-p\u001fo+\u001b";
        objectArray[51] = "\\h\u0007\u0012UWEc\u0003\u001dnFSm=\u0015\nZX\u0011\t\u0017Q\u001e^l\u0003\u0013\u0000W5";
        objectArray[52] = "i\u0011E1\u0019*9Z[)u7hVw4\u0018)hqZ2\u001eL8G\u0016l\u001214G\u001blu >DN8\u0013puZVT";
        objectArray[53] = "fE\u0006=S8i_\u0010t) cR\u0006!@,Z\\\u00061DJ9X_tN75XRt)";
        objectArray[54] = "wgO07Wvp_>J\u0015tvo01\u000fskU06\u001f\u0019g\n<5\th:\r:qnwgO07Wvp_>J";
        objectArray[55] = "w1\u0005$`\u0014\"2\u0011`\u0019C ))|uA\u00062\u000b\u007ftG12\u0015\u001b#\u0016+jUq!G17o";
        objectArray[56] = "1W)\u0000=n0\f!\u0018@+3\u0006\"\u001c<<$2.\u001b<08\u00068g/6$\t9\u001cx?o\nC\\|`d\u0004z\u00158i`i";
        objectArray[57] = "K*s\u0018\u0015U\u00191r#\u00007O2{QX[\u001d* Ai\n\t,l\u0012\u0005X\u0011w|#";
        objectArray[58] = "z-bV\nAl)\"Vd\u048f\u0016wv[\\\u001fk{vV\\xz-bV\nAl)\"Vd";
        objectArray[59] = "\\s~F.>W)v\nE\u0002+LK~\u0001D\\s~F.>W)v\n";
        objectArray[60] = "C\u001b\u0006/VJ\u0011\u0000\u0007\u0014\u00cc(\u0016C\u0005qFNF\b\u001bi";
        objectArray[61] = "Q\nY?\u0002|\u0003\u0011X\u0004\u01ec\u001e\b\u0003Hz\u0011q\u0016TVn";
        objectArray[62] = "O#_0\u001f\u0013\u001a KtfD\u0018;xi\u001aJ\t65r\tY\u0012<\t1\u001aNu";
        objectArray[63] = ">t:kA`bu3~.A\u0012]\u0014Ot\u001b>t:kA`bu3~";
        objectArray[64] = ")JM\u000b}c?N\r\u000b\u0013\u0456E\u0010Y\u0006+=8\u001cY\u000b+Zx@\t\u0003t't@\u0004\u0003\u00136\"T\u0004U* &\u0014\u0004;";
        objectArray[65] = "^o/0\tS\ft.\u000b\u01501Yo#e\u0013A^jzi";
        objectArray[66] = "}}k/\u000fvoic5f5}gX7\u001d/zzb7\u001a?\u0010v=;\u0019)a+:=]N}}k/\u000fvoic5f";
        objectArray[67] = "YOVxvN\\\u0018Q*\u0015)gow\b^rYOVxvN\\\u0018Q*";
        objectArray[68] = ";Z#b\f;4@5+v70N:~1'Y\u0017*.N.$\u001b*#NI;Z#b\f;4@5+v";
        objectArray[69] = "_XkwBL\u0011R.tyH\u0003ELA3'\u0004R)7\u0012Z\u000eVx~y";
        objectArray[70] = "p\u0019\u000f[\u001a\u0006,\u001a\u000e\nz\u0532K^K\\\u0019\u001e{\u000fL\b\u0017}";
        objectArray[71] = "h\u0012jt\u0011V:\tkO\u01d94?\u001cy.\u0010\r>\u000bi ";
        objectArray[72] = "J\u0017DSCl\u0018\fEh\u0435\u000e\u000e\u001b[\u000fD2M\bLh\u0002cNLN\u0015\u000ecCL)";
        objectArray[73] = "e\u0018TS.<7\u0003Uh\u0554^0\u001c@X<g&\u0018\u0000X";
        objectArray[74] = "Gz\u000e[\u0011NSd]\u000bvBNx}\\\nL_u{]\u0012JY\u0004MU\u0004JX8\u000eF\u0013-F4NF\u0012\u0016\u001cfZ]v\u001cByI\u0001\u001dRH<J:";
        objectArray[75] = "Igj!KEI`\u007f4'CVpb&_VVtb6V?\u001dxy$\u001cTSr<''UG&=6Z_Cwt]\u0016^Q`?6XT\u0014c\u0004";
        objectArray[76] = "wI\u0018y\u001b\t%R\u0019B\u03cekwI\u0018y\u001b\t%R\u0019";
        objectArray[77] = "\u0019\t P\u0016%C[4KrE p\u0002m9\u001e\u0019\t P\u0016%C[4K";
        objectArray[78] = "Pj7z}$[0?6\u0016\u0010!K\u0003\u000b&;\u0010~,q-a\u00182";
        objectArray[79] = "PgWVJ\u001bVbY_7Q3#W\u0006T\u001e\u0003rPRZ}\u000f S^TM^'\u0007P7";
        Object[] objectArray2 = objectArray;
        objectArray[80] = "7sd\rYY2$c_:\b,gpXAee&)R\u0007\u000bh*rY:X8'![GT8*!<";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Chams.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Chams.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Chams.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Chams.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Chams.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Chams.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Chams.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Chams.o(clazz3, string2, clazz2)) != null) {
                    Chams.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Chams.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Chams.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Chams.D(824423985794182L, 0L);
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
        Method method = Chams.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Chams.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Chams.C(l, l2);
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
                clazz3 = Chams.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Chams.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Chams.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Chams.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Chams.D(824423985794182L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Chams.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Chams.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Chams.D(824423985794182L, 0L);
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
            if (c == '\u00de' || c == 'w' || c == 'f' || c == 'Y') {
                field = Chams.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Chams.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Chams.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Chams" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Chams.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Chams.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Chams.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


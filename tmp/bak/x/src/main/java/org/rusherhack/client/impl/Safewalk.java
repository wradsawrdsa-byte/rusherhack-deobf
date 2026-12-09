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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_238;
import net.minecraft.class_243;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.events.game.Game;
import org.rusherhack.client.impl.events.game.EventImpl8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Safewalk
extends ToggleableModule {
    private final BooleanSetting field514;
    private final BooleanSetting field64;
    public static Safewalk field116;
    public boolean string137;
    private final BooleanSetting field355;
    private final BooleanSetting field298;
    public boolean field524;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=-69)
    private void field339(EventMove$Mount object) {
        block5: {
            Object object2;
            long l;
            block4: {
                l = a ^ 0x6DFFFAA67E2BL;
                Setting[] settingArray = ElytraFly.field22();
                Safewalk module_E15C8D = object3;
                Object object3 = object;
                object = module_E15C8D;
                try {
                    try {
                        object2 = object;
                        if (settingArray == null) break block4;
                        if (!((Boolean)((Safewalk)object2).field64.getValue()).booleanValue()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Safewalk.a(class_1512);
                    }
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw Safewalk.a(class_1513);
                }
            }
            Safewalk.d("\u00c3", (Object)object2, (Object)Safewalk.d("\u00c3", (Object)object3, (long)1176632391590862933L, (long)l), (Object)object3, (boolean)(3 >> 2), (long)1174175958440109165L, (long)l);
        }
    }

    public static boolean string133() {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0xF98FD127810L;
                Setting[] settingArray = ElytraFly.field22();
                try {
                    try {
                        try {
                            try {
                                bl = Safewalk.field116.string137;
                                if (settingArray == null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Safewalk.a(class_1512);
                            }
                            bl = Safewalk.field116.field524;
                            if (settingArray == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw Safewalk.a(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw Safewalk.a(class_1514);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw Safewalk.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    public boolean field293(class_1297 object, double d, double d2, double d3) {
        long l = a ^ 0x170F3541682BL;
        Safewalk module_E15C8D = object2;
        Object object2 = object;
        object = module_E15C8D;
        Object object3 = object2;
        return (boolean)Safewalk.d("\u00c3", (Object)Safewalk.d("\u00f3", (Object)Globals.mc, (long)454638666022813144L, (long)l), (Object)object3, (Object)((class_238)((Object)Safewalk.d("\u00c3", (Object)object3, (long)456242047680098362L, (long)l))).method_989(d, d2, d3), (long)456953175105814585L, (long)l);
    }

    public Safewalk() {
        super("Safewalk", "Prevents you from walking off the edge of blocks", ModuleCategory.MOVEMENT);
        long l = a ^ 0x64260FBC6734L;
        Safewalk module_E15C8D = this;
        long unused0 = 0x551598F0E5B751C0L ^ l;
        long unused1 = 0x66B65A08C9B394D1L ^ l;
        Safewalk module_E15C8D2 = this;
        long unused2 = 0x5252F168DF42C23BL ^ l;
        module_E15C8D.field355 = new BooleanSetting("Slabs", (2 ^ 3) != 0);
        Safewalk module_E15C8D3 = this;
        long unused3 = 0x1F9E6BBBC5F9D052L ^ l;
        long unused4 = 0x2C292A5A0CEA1565L ^ l;
        module_E15C8D2.field64 = new BooleanSetting("Riding", "Prevents the entity you are riding from walking off blocks", (3 & 5) != 0);
        Safewalk module_E15C8D4 = this;
        long unused5 = 0x25BA1014785EC27L ^ l;
        module_E15C8D.field514 = new BooleanSetting("Tjbel", (4 ^ 5) != 0);
        Safewalk module_E15C8D5 = this;
        long unused6 = 0x2516475476F65481L ^ l;
        module_E15C8D.field298 = new BooleanSetting("Strict", 3 >> 1);
        field116 = module_E15C8D;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[2 & 5] = this.field298;
        Safewalk.d("\u00c3", (Object)module_E15C8D.field514, (Object)settingArray, (long)671736032923435178L, (long)l);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 ^ 3] = this.field355;
        settingArray2[3 >> 1] = this.field64;
        settingArray2[2] = this.field514;
        Safewalk.d("\u00c3", (Object)this, (Object)settingArray2, (long)672752513031876709L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    public void field450(class_1297 var1_3, EventMove var2_4, boolean var3_5) {

    }
    @Subscribe
    private void field484(EventInputTick object) {
        block9: {
            boolean bl;
            block8: {
                long l = a ^ 0x2D4EBF3AF552L;
                Setting[] settingArray = ElytraFly.field22();
                Safewalk module_E15C8D = object2;
                Object object2 = object;
                object = module_E15C8D;
                try {
                    try {
                        bl = (Boolean)((Safewalk)object).field514.getValue();
                        if (settingArray == null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw Safewalk.a(class_1512);
                    }
                    bl = ((Safewalk)object).field524;
                }
                catch (class_151 class_1513) {
                    throw Safewalk.a(class_1513);
                }
            }
            try {
                if (bl) {
                    ((EventInputTick)object2).getInput().sneak((2 ^ 3) != 0);
                }
            }
            catch (class_151 class_1514) {
                throw Safewalk.a(class_1514);
            }
        }
    }

    @Override
    public void onDisable() {
        long l = a ^ 0x4FCB8EC1A835L;
        this.string137 = 5 >> 3;
        this.field524 = this.string137;
    }

    @Subscribe(priority=-69)
    public void field441(EventMove object) {
        long l = a ^ 0x70A33B9C2B24L;
        Safewalk module_E15C8D = object2;
        Object object2 = object;
        object = module_E15C8D;
        ((Safewalk)object).field524 = 3 & 4;
        Object object3 = object;
        Safewalk.d("\u00c3", (Object)object3, (Object)Safewalk.d("\u00f3", (Object)Globals.mc, (long)4990348040290597064L, (long)l), (Object)object2, (boolean)((Boolean)((Safewalk)object3).field298.getValue()), (long)4991289714630340962L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field283(Game object) {
        block27: {
            Object object2;
            block29: {
                boolean bl;
                block28: {
                    Setting[] settingArray;
                    block26: {
                        block24: {
                            block25: {
                                long l = a ^ 0x5840D6EB7718L;
                                settingArray = ElytraFly.field22();
                                Safewalk module_E15C8D = object3;
                                Object object3 = object;
                                object = module_E15C8D;
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl = ((Safewalk)object).string137;
                                                        if (settingArray == null) break block24;
                                                        if (!bl) break block25;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw Safewalk.a(class_1512);
                                                    }
                                                    bl = ((Safewalk)object).field524;
                                                    if (settingArray == null) break block24;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw Safewalk.a(class_1513);
                                                }
                                                if (!bl) break block25;
                                            }
                                            catch (class_151 class_1514) {
                                                throw Safewalk.a(class_1514);
                                            }
                                            bl = ((EventImpl8)object3).field138().equals(Globals.mc.field_1690.field_1867);
                                            if (settingArray == null) break block24;
                                        }
                                        catch (class_151 class_1515) {
                                            throw Safewalk.a(class_1515);
                                        }
                                        if (!bl) break block25;
                                    }
                                    catch (class_151 class_1516) {
                                        throw Safewalk.a(class_1516);
                                    }
                                    ((Game)object3).field97(3 >> 2);
                                }
                                catch (class_151 class_1517) {
                                    throw Safewalk.a(class_1517);
                                }
                            }
                            bl = (Boolean)((Safewalk)object).field514.getValue();
                        }
                        try {
                            try {
                                if (settingArray == null) break block26;
                                if (!bl) break block27;
                            }
                            catch (class_151 class_1518) {
                                throw Safewalk.a(class_1518);
                            }
                            bl = ((Safewalk)object).field524;
                        }
                        catch (class_151 class_1519) {
                            throw Safewalk.a(class_1519);
                        }
                    }
                    try {
                        try {
                            try {
                                if (settingArray == null) break block28;
                                if (!bl) break block27;
                            }
                            catch (class_151 class_15110) {
                                throw Safewalk.a(class_15110);
                            }
                            object2 = object3;
                            if (settingArray == null) break block29;
                        }
                        catch (class_151 class_15111) {
                            throw Safewalk.a(class_15111);
                        }
                        bl = ((EventImpl8)object2).field138().equals(Globals.mc.field_1690.field_1832);
                    }
                    catch (class_151 class_15112) {
                        throw Safewalk.a(class_15112);
                    }
                }
                if (!bl) break block27;
                object2 = object3;
            }
            ((Game)object2).field97(3 >> 1);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x384E;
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
                throw new RuntimeException("org/rusherhack/client/impl/Safewalk", exception);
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
            Safewalk.c[n2] = Safewalk.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Safewalk.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Safewalk" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 55;
            case 2 -> 28;
            case 3 -> 18;
            case 4 -> 30;
            case 5 -> 43;
            case 6 -> 36;
            case 7 -> 61;
            case 8 -> 20;
            case 9 -> 32;
            case 10 -> 10;
            case 11 -> 21;
            case 12 -> 40;
            case 13 -> 42;
            case 14 -> 50;
            case 15 -> 53;
            case 16 -> 17;
            case 17 -> 37;
            case 18 -> 27;
            case 19 -> 8;
            case 20 -> 0;
            case 21 -> 15;
            case 22 -> 51;
            case 23 -> 63;
            case 24 -> 22;
            case 25 -> 2;
            case 26 -> 11;
            case 27 -> 41;
            case 28 -> 26;
            case 29 -> 34;
            case 30 -> 24;
            case 31 -> 16;
            case 32 -> 44;
            case 33 -> 47;
            case 34 -> 25;
            case 35 -> 14;
            case 36 -> 46;
            case 37 -> 9;
            case 38 -> 7;
            case 39 -> 56;
            case 40 -> 58;
            case 41 -> 33;
            case 42 -> 6;
            case 43 -> 54;
            case 44 -> 45;
            case 45 -> 38;
            case 46 -> 57;
            case 47 -> 13;
            case 48 -> 35;
            case 49 -> 1;
            case 50 -> 62;
            case 51 -> 49;
            case 52 -> 60;
            case 53 -> 31;
            case 54 -> 29;
            case 55 -> 59;
            case 56 -> 4;
            case 57 -> 52;
            case 58 -> 3;
            case 59 -> 39;
            case 60 -> 19;
            case 61 -> 12;
            case 62 -> 5;
            default -> 23;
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
        Safewalk.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "TU$?VMHO&cLYXLmrHQ^I7?MUKKm\u00d9";
        objectArray[1] = Boolean.TYPE;
        Safewalk.g[1] = "java/lang/Boolean";
        objectArray[2] = "X\u007f\u001e'\u0016aDe\u001c{\fuTfWj\b}Rc\r'\ryGaWl\u0012qYy\n'\u0003uZhWM";
        objectArray[3] = Void.TYPE;
        Safewalk.g[3] = "java/lang/Void";
        objectArray[4] = "kn(>'>wt*b=*gwas9\"ar;><&tpau#.jh<>2*iya\u0596";
        objectArray[5] = "\u0004\u001fFU\f1\u0004\u001fQ\t\u0000>\u001eTQ\u0017\u0000+\u0019%\u0001KU";
        objectArray[6] = "/\b^o3=3\u0012\\3))#\u0011\u0017\".:%TJ$5<)\u0014^o\u0012-4\u000eP/&";
        objectArray[7] = "x-@H[\u0001s\"Q\u0007:\u000fx)U]";
        objectArray[8] = "\bQ\u001e\u000e!\u0006\bQ\tR-\t\u0012\u001a\tL-\u001c\u0015kY\u0011|";
        objectArray[9] = "\u0005\u0001fy?\r\u0005\u0001q%3\u0002\u001fJq;3\u0017\u0018;!fg";
        objectArray[10] = "IZ[C\nWBUJ\ffTLWHCJ";
        objectArray[11] = "@_\u0017\n\r\b\\E\u0015V\u0017\u001cLF^G\u0013\u0014JC\u0004\n\u0016\u0010_A^\u0154";
        objectArray[12] = "DZL2IxmcP(K$ww@+\u00005pdFn]3kbJ.IxLsW4G8x-";
        objectArray[13] = "\u000b\u0000d;Mq\u0017\u001afgWe\u0007\u0019-vSm\u0001\u001cw;^t\r\\DyPf\u0005\u001ep";
        objectArray[14] = "\u00031[\bu&\u001f+YTo2\u000f(\u0012Eh!\tmOCs'\u0005-[\bE<\u0003/YGi\u0000\t7HOi4";
        objectArray[15] = "OKcoW'OKt3[(U\u0000t-[=Rq&t\u000b";
        objectArray[16] = "W48\u0016%\u0018W4/J)\u0017M\u007f/T)\u0002J\u000e~\u000bp";
        objectArray[17] = Double.TYPE;
        Safewalk.g[17] = "java/lang/Double";
        objectArray[18] = "\u0012<1b{0\u0012<&>w?\bw& w*\u000f\u0006t~/n";
        objectArray[19] = "Q'N\u0014f\u000fQ'YHj\u0000KlYVj\u0015L\u001d\f\t3";
        objectArray[20] = "5Sj)*'5S}u&(/\u0018}k&=(i)3q";
        objectArray[21] = "y9{qs4e#y-i u 2<m(s%hq`1\u007fey)d/b82/m o.nqD7s%h\u0012n7s";
        objectArray[22] = "\u001ce\u0000|1M\u0000\u007f\u0002 +Y\u0010|I1/Q\u0016y\u0013|\"H\u001a9\u0012&*T\u00009\b0)]\u0010c\u0014|\u0013T\u0012n\u0002 \nV\u0003b\u0013v\u0001M\u001a{\u000371";
        objectArray[23] = ">`'\u0006A\t\"z%Z[\u001d2ynK_\u00154|4\u0006R\f8<%^V\u0012%anK_\u00154|4\u0006Z\u0012!g4\u0006v\n4|4a]\f$f\u0014AP\u0017";
        objectArray[24] = "i3\u001bA&m@\n\u0007[$1Z\u001e\u0017Xo ]\r\u0011\u001d2&F\u000b\u001d]&ma\u001a\u0000G(-UD";
        objectArray[25] = "\u0003+\u0006S\u0010e\u001f1\u0004\u000f\nq\u000f2O\u001e\u000ey\t7\u0015S\u0003`\u0005w\u0007\u0018\u0003d\u0019+\u0004S\u000f\u007f\b,\r\u0018L]\u0003=\u0014\u0011\u0007S\r-\u0004\u001a\rb\u0015";
        objectArray[26] = "\u0012A-:KD\u000e[/fQP\u001eXdwVC\u0018\u001d(}WUSq#z]|\u001c]+s\\C?R9q";
        objectArray[27] = "}\u001b@O}*v\u0014Q\u0000\u00002e\u0013XI";
        objectArray[28] = "US\u0002\u000b\u0005dII\u0000W\u001fpYJKF\u001bx_O\u0011\u000b\u0016aS\u000f\u0003@\u0016eOS\u0000\u000b\u001a~^T\t@Y\\UE\u0010I\u0012";
        objectArray[29] = "hl\u0005]\u0007]AU\u0019G\u0005\u0001[A\tDN\u0010\\R\u000f\u0001\u0013\u0016GT\u0003A\u0007]`E\u001e[\t\u001dT\u001b";
        objectArray[30] = "\"We(dO>Mgt~[.N,ezS(Kv(wJ$\u000bpcx^(W,Bd[:hmbs";
        objectArray[31] = Float.TYPE;
        Safewalk.g[31] = "java/lang/Float";
        objectArray[32] = "ePG\\qEePP\u0000}J\u007f\u001bP\u001e}_xj\u0001F/";
        objectArray[33] = "Rdj!\u0015\u0003N~h}\u000f\u0017^}#l\u000b\u001fXxy!\u0471";
        objectArray[34] = "9w1C-<9w&\u001f!3#<&\u0001!&$Mt^pl";
        objectArray[35] = Integer.TYPE;
        Safewalk.g[35] = "java/lang/Integer";
        objectArray[36] = "\"CJ-Wy>YHqMm.Z\u0003`Ie(_Y-D|$\u001fHu@b9B\u0003sIm4T_-`z(_YNJz(\u0015`lPb9";
        objectArray[37] = "(;'\u0006gF{kg\u0000\u001b\u0010x;L\u001cq\"y+k\u0000}\u0016oWt\u001bx\u001bh9k_*\u0007\u0014m']wD\u007f8~\u001e*y";
        objectArray[38] = "A\u0004!\u001aG-@\u0018b\u0002!\rf7\u0017-l\u000e}i:\u0005Z:G\f;\u0019\u0019\"";
        objectArray[39] = "\u0011d\b!6gG,\u0017O\u0156\u001eIgP(bc@&\fr";
        objectArray[40] = ";\u0002\u0011x\\\"hRQ~ rj\u0012\u007fvD`jn\u001c!Or;QA&L!\u0007";
        objectArray[41] = "a$Ty\u001d\u000ba&\n!c\u0015=3S(4Bcd\u000bD\u000e\u0011$cR*\n\u0012ab";
        objectArray[42] = ":fW47.>e\u00125R%:pOn>\u0017n3\u00119h@26Qwi\"+7C4R";
        objectArray[43] = "o\u001a\u000bTQJ?\u0011\u001fDn\u0019z\\\rQ\u0015t>\u001f\u000bZRKc\u0018\b\tn\u000f;S\tN\t\u001fq]d";
        objectArray[44] = "d=+\u0012t'`>n\u0013\u0011,d+3H}\u001e0hm\u001f(Ilm-Q*+ul?\u0012\u0011";
        objectArray[45] = "FZ*%8\u000bFXt}F\u0015\u001aM-t\u0011BE\u0010v\u0018*\u0000\u001f\u0010$t*\u0004B\u001f";
        objectArray[46] = "*f=J5\rzm)Z\nV+!2Lfd|ab\u0011:3=e FqT-/.+";
        objectArray[47] = "\u0010IN\u0017y\u0015KY]E\u0016\u0017\u0018HB\u001bz%L\f\u0019E\u0016\u0019N\r\u0013\u001a(\t\t_Z|}IL\u0005DBm\u000e\u001eL\"\u0017-KDR\u001c\u0007j\u0019\r4G\u0001z\u0019\u001aS\u001c\u0011iKu";
        objectArray[48] = "JJ.>fx\u001c\u00021P\u04b1\u0001\u0000K9=wf\u0010\u00017";
        objectArray[49] = "<TKLRv~OGC+&cAQ_|q2\u0012\n3\u0010)=PM]S+s\\";
        objectArray[50] = "F\u001f~c|gG\u0010vy\u001dt\u001e\u0019~htx'\u0017~xp\u001e\u0002Fhhfy\u0012\ff\u0005";
        objectArray[51] = "\u0018\u0004\u001a\u0003:\u000eG\r\u0010\u0019E@y\t\u0004E<\u001dHV\u0002\u0018=l\u0018\u0011C\u00024]G\u0017\u001e\u0003E";
        objectArray[52] = "\b\u0019P_8{\u0011\u001e^\u0019@f\u0007\u0016]\u0019<q\u0010\"Q\u001e<}\f\u0016Gb#f\t\u001b@\f<\"[\u0007<Xp \u0006DW\r)c[y";
        objectArray[53] = "Z>\nkt)\fv\u0015\u0005\u014ePZ>\nkt)\fv\u0015";
        objectArray[54] = "\u001e2+=vVHz4S\u04e2/T3<>gHDy2";
        objectArray[55] = "MK\u0002lx:IHGm\u001d1M]\u001a6q\u0003\u001f\u001aCa,TE\\\u0016:r3\u001eL\u0005h\u001d";
        objectArray[56] = "CY\n\u001e\u0019V\u0015\u0011\u0015p\u04d3/\u001bZR\u0017MR\u0012\u001b\u000eM";
        objectArray[57] = "~)h`%\f4h>eF\u0107Dkk*+O#{!$F\u000et,?e-[-obX";
        objectArray[58] = "3\u001d\rn:\n)^\u001biE\b4]\u0001j):h\u0011P\r.V`\u0010\u00073>\u00112Yaf~ThG_v9\u0006!!\n6|\\?\u001f\u001aq.\u0015YK]a&\u0012>Q\u001ew!m";
        objectArray[59] = "\u0005\u00191\u0004HuWUlX#\u0177>\u0013`W_qPPb\u0019S\t";
        objectArray[60] = "=%c[P)*g\u007f\u001b7\u01af[xxM\\y<#h^\u000e\u0016>`iJXqepz\u00187p&y<SX{9$5!Pwgl}\u001aX-'`\u0005DJz0rb\u001fZib\u001d";
        objectArray[61] = ":1_F\u0015\u001d;>W\\t\u001al4FM3\n\u0005+\u0003R\u0019\u001fb;I\\t[d4]A\rZk<G ";
        objectArray[62] = "lZg*%y:\u0012xD\u046c\u00001Xm%p>aSy5Om>\n~}/cb\u0019gD48/\u000ey#$r!c8tsl`\bm-01]";
        objectArray[63] = "\u001cA\ni\u000bHJ\t\u0015\u0007\u021f1AC\u0000f^\u000f\u0011H\u0014vaZ\u0016A^a_JQ\u0013\u0017\u0007\n\n\u0014I\t9\u001aMF\u0000olZ\b\u001c\u001eQ|\u001dZUx\u0014?\u0013\\V\u001f\u0004u\u001d1";
        objectArray[64] = "}R\tF[[tNH\u00044\nhOx\u0019H\u0004yB5\u0013\u000f\nd\f\u000bC\u0004\u001et3";
        objectArray[65] = "^a-ci~P=>zPq^~\u0016\u001f;%\n3\"!+bXzD";
        objectArray[66] = "hQ#\u0014\u0004s8Z7\u0004;(i\u0016,\u0012W\u001a9ZvD;'8\u0006/\n\\={\u0010(u";
        objectArray[67] = "C\u001fbQR>C\u001d<\t, \u001f\be\u0000{w@T9l\u00126\u0000\u001axRP-\f\u0015";
        objectArray[68] = "8\u001a\u000fZ\u0001anR\u00104\u02e2\u0018`\u0019WSUeiX\u000b\t";
        objectArray[69] = "\r\u001c\u007fd#V\u0003@l}\u001aY\r\u0003F\u0018q\rYNp&aJ\u000b\u0007\u0016";
        objectArray[70] = "}%Is<G+mV\u001d\u03c4>%&\u0011zhC,gM ";
        objectArray[71] = "6\u0002bOA\u001a8^qVx\u00016\u001d[3\u0013AbPm\r\u0003\u00060\u0019\u000b\tHF7\\`\\\u0011\u0005ja";
        objectArray[72] = "9=chj0rlbx\u0001\u00ca\t7|dc}g(86\u007f\u0001";
        objectArray[73] = "Dh\u0005=\u001d\u0010J4\u0016$$\u000bDw>AOK\u0010:\n\u007f_\fBsl{\u0014LE6\u0007.M\u000f\u0018\u000b";
        objectArray[74] = "r\rjk6\u00010\u0016fdOQ-\u0018px\u0018\u0006|N.\u0014t^s\tlz7\\=\u0005";
        objectArray[75] = "\u0006&\f\u0012_E\r\u007fM\u00116\u001f\\F\u000e\u0019UGI6\u000e\u001b\u000b\u001f";
        objectArray[76] = "1G\f\r\u000111CQ\u0002l80@\bZ\u0000\nm\u0001X\u0002l1fS\t\u0002RamG\u0019=\u0006a1_\u0017Z\u001c\"'XhFT/0G\u000fV\u001e!]";
        objectArray[77] = ",G)b\u0003\u0003\"\u001b:{:\f,X\u0011\u001eQXx\u0015& A\u001f*\\@";
        objectArray[78] = "\u0012\u0010VLr\bDXI\"qqJLJC)\u001c\u0019R\u000f^\u0018\u0018FPR\u0013uKX\u0015O\"";
        objectArray[79] = "4ip}V(dxrc7=<z%x7=be!`P-(kLuIz<v\"%Xx\"\u0017";
        objectArray[80] = "\u0011 \u001f\u0015bY\u000e!\u000bD\u0007\u001cr=\u001dD~ACb\u001b\u0019\u007f0\u0013%Z\u0003v\u0001L#\u0007\u0002\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[81] = "6Ce[\u000e2)\u001diC3f4\u0007\u0015]Kt%{:E\u000fo8\u0015jT\rqY";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Safewalk.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Safewalk.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Safewalk.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Safewalk.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Safewalk.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Safewalk.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Safewalk.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Safewalk.o(clazz3, string2, clazz2)) != null) {
                    Safewalk.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Safewalk.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Safewalk.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Safewalk.D(526015352346664L, 0L);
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
        Method method = Safewalk.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Safewalk.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Safewalk.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = Safewalk.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Safewalk.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Safewalk.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Safewalk.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Safewalk.D(526015352346664L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Safewalk.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Safewalk.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Safewalk.D(526015352346664L, 0L);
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
            if (c == '\u00f3' || c == '\u00ca' || c == '\u00ea' || c == '\u00a3') {
                field = Safewalk.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Safewalk.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Safewalk.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Safewalk" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Safewalk.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Safewalk.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


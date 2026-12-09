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
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BowAimbot
extends ToggleableModule {
    public static BowAimbot invoke25;
    private final NullSettingImpl field403;
    private final NumberSetting<Integer> field510;
    private class_1309 field149;
    private float[] field249;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    public BowAimbot() {
        super("BowAimbot", "Automatically aims your bow", ModuleCategory.COMBAT);
        long l = a ^ 0x5F97A140DCCDL;
        BowAimbot module_05252A = this;
        long unused0 = 0x351AD3ACEB3EB720L ^ l;
        long unused1 = 0x2C918E26D6C31A91L ^ l;
        BowAimbot module_05252A2 = this;
        module_05252A.field403 = new NullSettingImpl().field425((4 ^ 5) != 0, (3 & 4) != 0);
        BowAimbot module_05252A3 = this;
        long unused2 = 0x74F3D34E808908B1L ^ l;
        long unused3 = 0x20DDE221030BF9BCL ^ l;
        module_05252A2.field510 = new NumberSetting<Integer>("Extrapolation", "How many ticks in the future to extrapolate", 3 & 4, 2 & 5, (int)f);
        invoke25 = module_05252A;
        long unused4 = 0x306E28AFB1DFB909L ^ l;
        BowAimbot module_05252A4 = this;
        ((FieldRegistryImpl)((Object)BowAimbot.d("\u00f3", (Object)field479.field381, (long)-2190567199544489038L, (long)l))).registerField(module_05252A4, "target", (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)module_05252A4::field90)))));
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.field403;
        settingArray[5 >> 2] = this.field510;
        this.registerSettings(settingArray);
    }

    public float[] decode6() {
        long l = a ^ 0x3A3F36E80E28L;
        return this.field249;
    }

    public boolean field192() {
        long l = a ^ 0x40D7320802BEL;
        try {
            if (this.field249 != null) {
                return (2 ^ 3) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw BowAimbot.a(class_1512);
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public class_1309 field90() {
        long l = a ^ 0x1A5D0A15B529L;
        int[] nArray = AutoTotem.field156();
        try {
            BowAimbot module_05252A;
            try {
                module_05252A = this;
                if (nArray != null) return module_05252A.field149;
                if (!module_05252A.isToggled()) return null;
            }
            catch (class_151 class_1512) {
                throw BowAimbot.a(class_1512);
            }
            module_05252A = this;
            return module_05252A.field149;
        }
        catch (class_151 class_1513) {
            throw BowAimbot.a(class_1513);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private class_1309 field528() {
        long l = a ^ 0x6DC57B3DAD07L;
        BowAimbot module_05252A = iterator;
        class_1309 class_13092 = null;
        double d = 100.0;
        int n = 5 >> 3;
        int n2 = 2 & 5;
        Iterator<class_1297> iterator = WorldUtils.getEntities().iterator();
        int[] nArray = AutoTotem.field156();
        block32: while (true) {
            Iterator<class_1297> iterator2 = iterator;
            while (iterator2.hasNext()) {
                block45: {
                    int n3;
                    block46: {
                        double d2;
                        class_1309 class_13093;
                        block43: {
                            double d3;
                            block44: {
                                class_746 class_7462;
                                class_1297 class_12972;
                                block42: {
                                    int n4;
                                    block40: {
                                        block41: {
                                            block38: {
                                                block39: {
                                                    block36: {
                                                        block37: {
                                                            class_1297 class_12973;
                                                            block35: {
                                                                class_12973 = (class_1297)iterator.next();
                                                                try {
                                                                    if (nArray != null) break block35;
                                                                    if (!(class_12973 instanceof class_1309)) continue block32;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw BowAimbot.a(class_1512);
                                                                }
                                                                class_12973 = class_12972;
                                                            }
                                                            class_13093 = (class_1309)class_12973;
                                                            try {
                                                                try {
                                                                    n4 = module_05252A.field403.f(class_13093);
                                                                    if (nArray != null) break block36;
                                                                    if (n4 != 0) break block37;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw BowAimbot.a(class_1513);
                                                                }
                                                                iterator2 = iterator;
                                                                continue;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw BowAimbot.a(class_1514);
                                                            }
                                                        }
                                                        n4 = class_12972 instanceof class_1657;
                                                    }
                                                    try {
                                                        if (nArray != null) break block38;
                                                        if (n4 == 0) break block39;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw BowAimbot.a(class_1515);
                                                    }
                                                    class_1657 class_16572 = (class_1657)class_12972;
                                                    try {
                                                        n4 = module_05252A.field403.field276() ? 1 : 0;
                                                        if (nArray != null) break block38;
                                                        if (n4 == 0) break block39;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw BowAimbot.a(class_1516);
                                                    }
                                                    n = RusherHackAPI.getRelationManager().isEnemy(class_16572.method_5477().getString()) ? 1 : 0;
                                                }
                                                n4 = n;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (nArray != null) break block40;
                                                            if (n4 != 0) break block41;
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw BowAimbot.a(class_1517);
                                                        }
                                                        n4 = n2;
                                                        if (nArray != null) break block40;
                                                    }
                                                    catch (class_151 class_1518) {
                                                        throw BowAimbot.a(class_1518);
                                                    }
                                                    if (n4 == 0) break block41;
                                                }
                                                catch (class_151 class_1519) {
                                                    throw BowAimbot.a(class_1519);
                                                }
                                                iterator2 = iterator;
                                                continue;
                                            }
                                            catch (class_151 class_15110) {
                                                throw BowAimbot.a(class_15110);
                                            }
                                        }
                                        try {
                                            class_7462 = Globals.mc.field_1724;
                                            if (nArray != null) break block42;
                                            n4 = class_7462.method_6057(class_12972) ? 1 : 0;
                                        }
                                        catch (class_151 class_15111) {
                                            throw BowAimbot.a(class_15111);
                                        }
                                    }
                                    try {
                                        if (n4 == 0) {
                                            iterator2 = iterator;
                                            continue;
                                        }
                                    }
                                    catch (class_151 class_15112) {
                                        throw BowAimbot.a(class_15112);
                                    }
                                    class_7462 = Globals.mc.field_1724;
                                }
                                d2 = class_7462.method_33571().method_1022(class_12972.method_73189());
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (nArray != null) break block43;
                                                    if (d2 < d) break block44;
                                                }
                                                catch (class_151 class_15113) {
                                                    throw BowAimbot.a(class_15113);
                                                }
                                                n3 = n;
                                                if (nArray != null) break block45;
                                            }
                                            catch (class_151 class_15114) {
                                                throw BowAimbot.a(class_15114);
                                            }
                                            if (n3 == 0) break block46;
                                        }
                                        catch (class_151 class_15115) {
                                            throw BowAimbot.a(class_15115);
                                        }
                                        n3 = n2;
                                        if (nArray != null) break block45;
                                    }
                                    catch (class_151 class_15116) {
                                        throw BowAimbot.a(class_15116);
                                    }
                                    if (n3 != 0) break block46;
                                }
                                catch (class_151 class_15117) {
                                    throw BowAimbot.a(class_15117);
                                }
                            }
                            d2 = d3;
                        }
                        d = d2;
                        class_13092 = class_13093;
                    }
                    n3 = n2 = n;
                }
                if (nArray != null) break block32;
                continue block32;
            }
            break;
        }
        return class_13092;
    }

    @Subscribe
    private void field342(EventUpdate object) {
        CallSite callSite;
        BowAimbot module_05252A;
        long l;
        block10: {
            block11: {
                int[] nArray;
                block9: {
                    CallSite callSite2;
                    block7: {
                        block8: {
                            l = a ^ 0x479CAC088BB8L;
                            module_05252A = object2;
                            int[] nArray2 = AutoTotem.field156();
                            BowAimbot.d("z", (Object)module_05252A, null, (long)-5265200423009109233L, (long)l);
                            module_05252A.field249 = null;
                            nArray = nArray2;
                            try {
                                callSite2 = BowAimbot.d("\u00f3", (Object)BowAimbot.d("\u00cf", (Object)Globals.mc, (long)-5264334130683956159L, (long)l), (long)-5265828502868943949L, (long)l);
                                if (nArray != null) break block7;
                                if (callSite2 != false) break block8;
                            }
                            catch (class_151 class_1512) {
                                throw BowAimbot.a(class_1512);
                            }
                            return;
                        }
                        try {
                            callSite = BowAimbot.d("\u00cf", (Object)Globals.mc, (long)-5264334130683956159L, (long)l);
                            if (nArray != null) break block9;
                            callSite2 = BowAimbot.d("\u00e4", (Object)BowAimbot.d("\u00f3", (Object)callSite, (Object)BowAimbot.d("\u00f3", (Object)BowAimbot.d("\u00cf", (Object)Globals.mc, (long)-5264334130683956159L, (long)l), (long)-5265955854762352352L, (long)l), (long)-5263841896355359605L, (long)l), (long)-5265207411436969146L, (long)l);
                        }
                        catch (class_151 class_1513) {
                            throw BowAimbot.a(class_1513);
                        }
                    }
                    if (callSite2 == false) {
                        return;
                    }
                    BowAimbot module_05252A2 = module_05252A;
                    BowAimbot.d("z", (Object)module_05252A2, (class_1309)((Object)BowAimbot.d("\u00f3", (Object)module_05252A2, (long)-5266191274440847123L, (long)l)), (long)-5265200423009109233L, (long)l);
                    callSite = BowAimbot.d("\u00cf", (Object)module_05252A2, (long)-5265200423009109233L, (long)l);
                }
                try {
                    if (nArray != null) break block10;
                    if (callSite != null) break block11;
                }
                catch (class_151 class_1514) {
                    throw BowAimbot.a(class_1514);
                }
                return;
            }
            callSite = BowAimbot.d("\u00cf", (Object)module_05252A, (long)-5265200423009109233L, (long)l);
        }
        BowAimbot module_05252A3 = module_05252A;
        object = BowAimbot.d("\u00e4", (Object)((class_238)((Object)BowAimbot.d("\u00f3", (Object)callSite, (long)-5264750909872267882L, (long)l))).method_1005(), (Object)BowAimbot.d("\u00cf", (Object)module_05252A3, (long)-5265200423009109233L, (long)l), (int)((Integer)module_05252A3.field510.getValue()), (long)-5264589386030201226L, (long)l);
        Object object2 = RotationUtils.getRotations((class_243)object);
        Object object3 = object2;
        object3[3 >> 1] = (float)((double)object3[3 >> 1] + ((class_243)((Object)BowAimbot.d("\u00cf", (Object)Globals.mc, (long)-5264334130683956159L, (long)l).members)).method_1022((class_243)object) * (double)-0.15f);
        RusherHackAPI.getRotationManager().updateRotation((float)object2[3 ^ 3], (float)object2[5 >> 2]);
        module_05252A.field249 = (float[])object3;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1CDB;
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
                throw new RuntimeException("org/rusherhack/client/impl/BowAimbot", exception);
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
            BowAimbot.c[n2] = BowAimbot.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BowAimbot.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BowAimbot" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 47;
            case 1 -> 25;
            case 2 -> 21;
            case 3 -> 39;
            case 4 -> 28;
            case 5 -> 40;
            case 6 -> 38;
            case 7 -> 11;
            case 8 -> 54;
            case 9 -> 5;
            case 10 -> 45;
            case 11 -> 60;
            case 12 -> 26;
            case 13 -> 31;
            case 14 -> 13;
            case 15 -> 56;
            case 16 -> 16;
            case 17 -> 37;
            case 18 -> 63;
            case 19 -> 3;
            case 20 -> 48;
            case 21 -> 24;
            case 22 -> 22;
            case 23 -> 36;
            case 24 -> 52;
            case 25 -> 49;
            case 26 -> 12;
            case 27 -> 30;
            case 28 -> 43;
            case 29 -> 58;
            case 30 -> 9;
            case 31 -> 6;
            case 32 -> 50;
            case 33 -> 57;
            case 34 -> 7;
            case 35 -> 46;
            case 36 -> 1;
            case 37 -> 15;
            case 38 -> 59;
            case 39 -> 20;
            case 40 -> 8;
            case 41 -> 34;
            case 42 -> 14;
            case 43 -> 33;
            case 44 -> 17;
            case 45 -> 51;
            case 46 -> 42;
            case 47 -> 27;
            case 48 -> 44;
            case 49 -> 19;
            case 50 -> 61;
            case 51 -> 0;
            case 52 -> 4;
            case 53 -> 23;
            case 54 -> 35;
            case 55 -> 18;
            case 56 -> 29;
            case 57 -> 2;
            case 58 -> 32;
            case 59 -> 62;
            case 60 -> 53;
            case 61 -> 10;
            case 62 -> 41;
            default -> 55;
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
        BowAimbot.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "@o6R=p\\u4\u000e'dLv\u007f\u001f#lJs%R.uF3\"\u0005<qJp\u007f5\u001dj[|%\u0015 kb|?\u001d(`]";
        objectArray[1] = Float.TYPE;
        BowAimbot.i[1] = "java/lang/Float";
        objectArray[2] = Void.TYPE;
        BowAimbot.i[2] = "java/lang/Void";
        objectArray[3] = "\u001c\u0014\t\u0004e\u0013\u001c\u0014\u001eXi\u001c\u0006_\u001eFi\t\u0001.J\u001e>";
        objectArray[4] = "\u0002$ m\u0013\u0006\u0002$71\u001f\t\u0018o7/\u001f\u001c\u001f\u001eeqHW";
        objectArray[5] = ">NR@>\u000b>NE\u001c2\u0004$\u0005E\u00022\u0011#t\u0017Yj[";
        objectArray[6] = "\u0000\u0005\u0016o\u0006}\u001c\u001f\u00143\u001ci\f\u001c_\"\u0018a\n\u0019\u0005o\u001de\u001f\u001b_ ";
        objectArray[7] = "PY2\u0017\t\u001aLC0K\u0013\u000e\\@{Z\u0014\u001dZ\u0005&\\\u000f\u001bVE2\u00175\u001aRI0K(\nK_<W\u001c";
        objectArray[8] = "8q";
        objectArray[9] = "\r\\4\u00030}\r\\#_<r\u0017\u0017#A<g\u0010fr\u0019n";
        objectArray[10] = Double.TYPE;
        BowAimbot.i[10] = "java/lang/Double";
        objectArray[11] = "o6.2K*o69nG%u}9pG0r\fi-\u0016";
        objectArray[12] = "_K$i\u000b\u0011CQ&5\u0011\u0005SRm$\u0016\u0016U\u00170\"\r\u0010YW$i*\u0001DM*)\u001e";
        objectArray[13] = "f\bf\n!_m\u0007wE@Qf\fs\u001f";
        objectArray[14] = "[t$x\u00078[t3$\u000b7A?3:\u000b\"FNbeR";
        objectArray[15] = "EteN\u0002<Yng\u0012\u0018(Im,\u0003\u001c OhvN\u0466";
        objectArray[16] = "\u000b!\u0014\u007f([\u000b!\u0003#$T\u0011j\u0003=$A\u0016\u001bQbu\u000b";
        objectArray[17] = Integer.TYPE;
        BowAimbot.i[17] = "java/lang/Integer";
        objectArray[18] = "Y\u0015;Fn\rY\u0015,\u001ab\u0002C^,\u0004b\u0017D/~]2";
        objectArray[19] = "Xh)^D;Sg8\u0011#9Fl8Z\u0018";
        objectArray[20] = "^$e{'GB>g'=SR=,69[T8v{4BXxw!<^BxP:!SE?m;\u0000FX:q";
        objectArray[21] = "Rz";
        objectArray[22] = ":<X\r4\u0005&&ZQ.\u00116%\u0011@*\u00190 K\r'\u0000<`JW/\u001c&`vW#\u001d\u0000:VO5";
        objectArray[23] = Boolean.TYPE;
        BowAimbot.i[23] = "java/lang/Boolean";
        objectArray[24] = "a}Mz\u0018s}gO&\u0002gmd\u00047\u0006oka^z\u000bvg!x!\u0019nk}b5\tmO_c";
        objectArray[25] = "\u0010g7aB>\f}5=X*\u001c~~,\\\"\u001a{$aY&\u000fy~\u01e2";
        objectArray[26] = "\b2";
        objectArray[27] = "\r\u001e\u001a% =\u0011\u0004\u0018y:)\u0001\u0007Sh>!\u0007\u0002\t%38\u000bB:g=*\u0003\u0000\u000e";
        objectArray[28] = ">d\u001d\u000b\u0003\u0011>d\nW\u000f\u001e$/\nI\u000f\u000b#^X\u0017WO";
        objectArray[29] = "\u001aI\u0010A\u0010!\u0006S\u0012\u001d\n5\u0016PY\f\u000e=\u0010U\u0003A\u000b9\u0005WY\u0268";
        objectArray[30] = "8\\\u0004pX?$F\u0006,B+4EM=F#2@\u0017pK:>\u0000\u0016*C&$\u000041X&3{\u00177F9";
        objectArray[31] = "\u0014XR}9j\nPH2[v\rM";
        objectArray[32] = "h\u000e:%]#t\u00148yG7d\u0017shC?b\u0012)%N&nR.r\\\"b\u0011sB}3k\u001d)b@8J\u001d3jH3u";
        objectArray[33] = "\u0017uVh\u000fE\u001czG'r]\u000f}Nn";
        objectArray[34] = "/t`W\u0019o1|z\u0018~n gwBXh";
        objectArray[35] = "dE>\u001d,\u000bdE)A \u0004~\u000e)_ \u0011y\u007f{\u0005tU";
        objectArray[36] = "}5wN`\u001a}5`\u0012l\u0015g~`\fl\u0000`\u000f1U;B";
        objectArray[37] = "\u001f`\u0018Vg`\u0003z\u001a\n}t\u0013yQ\u001by|\u0015|\u000bVte\u0019<\u0019\u001dta\u0005`\u001aVxz\u0014g\u0013\u001d;A\u001fu\u0018\u0014pt\u0012~\u001a5zq\u0005~\u001a";
        objectArray[38] = "\u001fL ]n0\u0003V\"\u0001t$\u0013Ui\u0010p,\u0015P3]u(\u0000Ri\u01db";
        objectArray[39] = "3\u0004\"37b/\u001e o-v?\u001dk~)~9\u001813$g5X6d6c9\u001bkT\u0003~9\u001a!O p5\u00051o<3\u001d\u0015&x6d3\u0004";
        objectArray[40] = "cIy\u0019\u0005c\u007fS{E\u001fwoP0T\u001b\u007fiUj\u0019\u0016fe\u0015xR\u0016byI{\u0019\u001ayhNrRY[c_k[\u0012UmO{P\u0018du";
        objectArray[41] = "\u0012yA,U\u0005\u000ecCpO\u0011\u001e`\baK\u0019\u0018eR,F\u0000\u0014%@gF\u0004\byC,J\u001f\u0019~Jg\t=\u0012oSnB";
        objectArray[42] = "9or3\u0014/\u0010Vn)\u0016s\nB~*]b\rQxo\u0000d\u0016Wt/\u0014/1Fi5\u001ao\u0005\u0018";
        objectArray[43] = "Pn\u007fR\u007fTLt}\u000ee@\\w6\u001fbSZ2{\u0013`L^r|RlSXiu\u0019cU\u0011Ol\u000edOX_y\fyTMy";
        objectArray[44] = "\u001c\u0012\u0014\u000b\u0015\f\u0000\b\u0016W\u000f\u0018\u0010\u000b]F\u000b\u0010\u0016\u000e\u0007\u000b\u0438";
        objectArray[45] = "0\bHcXt,\u0012J?B`<\u0011\u0001.Fh:\u0014[cKq6T](De:\b\u0001\tX`(7@)O";
        objectArray[46] = "P\u00023;URW\u00142R\u0019D\u0001\u0012%?>[\u0011\u0012%3\u0003Zm\n`3]BU\u001c>*dMT\u001a`,\\[\n\u0003Yk\nZ\t\u001ch#\u000f\u0005\u001d{";
        objectArray[47] = "\u0004s]r\u007f\u0000\u0004:\u0002-G\u001cS4\u0002++.\u0000p_sG\u001bX/\u0001p5C\u0004!\u0005L(\u0019Ss\t'zI\u000e#b";
        objectArray[48] = "G\f}+-<GE\"t\u0015 \u0010K\"ry\u0012@\u0006s%\u0015~A\n|m(5\u0016\t3\u0015)x@T?ek:D\u000bB";
        objectArray[49] = "\u001cf\n[3\u0016]?\u0011\u0004R\u04d1 d\u001cG6MG\"\b[>";
        objectArray[50] = "m5R\u001aI8,lIE(\u026dQgV\u001f\u0010l-kT\u0012P";
        objectArray[51] = "\u001d\u0018q<us\\Ajc\u0014\u03f3!Dc0nr\u0010M1#(";
        objectArray[52] = "5,[3;lmpU7\u0007{:6\\7kIhq\u0005`6\u001ei{C=xx00\u0002+\u0007";
        objectArray[53] = "\u0014bs,fm\u00197k!\u000f)\u00116d1H9x9p;~m\u0012;|91W\u0014bs,fm\u00197k!\u000f";
        objectArray[54] = "?=8Dh\"urx\u001fX\u0000\u0003G\t3\u0004K?=8Dh\"urx\u001f";
        objectArray[55] = "0?\u001c\u00199\u000bit]\u000fF\bcr\u0003\u0013*:76YNFS?q\u000e\u000b \nt0\u0018ty\rog\u0006\u0013x]71c";
        objectArray[56] = "#^q2bK:\u0011-aRH-R\u0006l.F<O&qRC;B{j-\u001e}\u001er\n";
        objectArray[57] = "$\u0019692Pg\u001d=`\n]z\rck]\n$Z;\u00070\b$^?~0A{\u0001";
        objectArray[58] = "5\u00169\u001b@M4\u0004\u007fH'\u001ch\u0013_MC\u000eho0DW\u001d?V1^BB\u0005";
        objectArray[59] = "\u0001\u0017\u000e\u0016M%\u0001^QIu9VPQO\u0019\u000b\u0000\u0017\f\u0017L\\\u0005\u001dNE\n:\\V\u000fSu";
        objectArray[60] = "\"x\u0018{\rzc!\u0003$l\u0171\u001e{_e\npu:\u0006~U";
        objectArray[61] = "9\u0017KUV5?\u0006RE/\u0382PR\u0002XB86\u000bI\u0019TG:\n]\u0017B-?\u001cN\u0016/,9\u000bB\u001dE.5\t\r'\u0011v/\u0001LAH=n\u00173";
        objectArray[62] = "\u001eK;\u0005G\u001b\u001e\u001d>\n~\u0001\u0000k>\u0006\u001b\u0011{C&\u0002\u0000_C\u001a$U\u001e`\u0014F5P\u0015\u000bF\u0016h\u0000~";
        objectArray[63] = "~kS=!\u0010)*G5_\rt RWn\u000bi>\u0014no\u0011|a.";
        objectArray[64] = ">->K$-7\u007f-\rNr]%2V- /}nX)\u001c2'9\n%w`wdZN";
        objectArray[65] = "=\"\u0003)6\t|{\u0018vW\u000b\u0001v\u00016<\u00018w\u001b)5bjg\u0002$4[k}\u001d-W";
        objectArray[66] = "=)8UV\u00190| X?B7e\fL[^<\u00199LXRks;@Z\u001dQ";
        objectArray[67] = "\u0006fZg&4\u0003pIfK;\u0001|T0'\tQ0\u000efK7\u0007?\n;;#\u000b;ZW";
        objectArray[68] = "*\u0015\u0006\n\u0010F~H\u0013U.]?/\u0014QAQ(*\u0010^V[\"uA\n\u0013_9\u0005\u0003H\u0017\u0000D\u001a\u001dZ\u0015W/HM\u0007E<";
        objectArray[69] = "r\u000fP@\u001e/3VK\u001f\u007f\u01cbNZNHO)$_X[N";
        objectArray[70] = "\u0006.F\u0012\u007f+[h\u001a\u001b\u001f5\u001e8PKc3\u0018UM\u0019b>\u001c.\u001aXv6b";
        objectArray[71] = "gZ?b\u0018F`\u001a2a%Ev\u000fb YRa;n'Y^}\u000fx[YG~Y=cX\u0005$\u000e\u0003bKY\u007f\u00072*N\u0006k`";
        objectArray[72] = "Cf.vJY\\+,|8\u0007Af\u0019zD\u0001P{${}\u0001Js,pBh\u0011c)t\t\u0006\u0016u(\u001d";
        objectArray[73] = "CH*\u0019G\u0002\\M\"\u001f5\u01e6#H?LX\u0011SCz\u001f\r|";
        objectArray[74] = "\u0014|cik\u001c\u000b&6c\f\u001e\u001ecjg`,N#5?\f\u0003\u001c%xgn\u001cIu1\u0000";
        objectArray[75] = "T}Od\u0000tKqHoli)$Qd\u0012z\u0011}S3\fEL?FsS}\u0015=\u0011ml";
        objectArray[76] = "}Yq\\\u0004W}\u0010.\u0003<K*\u001e.\u0005Pyy[w_<A'\u000fu\tW\u0013wR%b";
        objectArray[77] = "Xt?hUh\u000f5+`+sV4\u0004o[o? \"o\u0010xTrr2@\u0013";
        objectArray[78] = "dE\"[HmxU`Q.\u019e\u0019LhLPc%\u0005kKA\u0002";
        objectArray[79] = "\u0013W|9{\u001bZT{(\u001a]\u0007Jq<fJ\u0010kq*~Kj\u0014p7t\u001dS\u0015j\"+'\u000f[y9%\u001fVY.'\u001a]Z\u001an)\"E\u0011Y/G#I\fAwvkLSU\u0010";
        objectArray[80] = "\u0014oqS,I\u001d=b\u0015F\u0474wj{D}\u0013\u001c8+\u0019-x\u0018ev\u0012-\u0013J5+BF\u001b\u001doaCw\u0012O|')";
        objectArray[81] = "_9\u001efV5Vk\r <\u0256<<\u0014q\u0007oWnD,W\u0004";
        objectArray[82] = "(\u001fW\u000b1@(V\bT\t\\\u007fX\bRen,\u001cU\u0005\t\u0002.\u0019VM4Iy\u001a\u00195";
        objectArray[83] = "`\u001f\u00059rst\u0013\u0001i\u001efd\bZ`rT0L\u0002:\u001e=8\u000bWxxdsJA\u0007";
        objectArray[84] = "u\u007f5^8\u0002j27TJ\\w\u007f\u0002X.Zfb?S\u000fZ|j7X03\u007fn;[sH\u007f8>TJ";
        objectArray[85] = "~\u001c}B_)oJbG-4~\rF\u0018Q2o\u0010{\u0019V[-@c\u0012R=t\u000b\"\u0004-6o\u0012$@Q:m\u001fd\u007f";
        objectArray[86] = "&~qbC\u0013g'j=\"\u04ca\u001a+oj\u0012\u0015p.yy\u0013x";
        objectArray[87] = "\u001a:.\u000bD/\u0007jmF/<\u0018Y1[@9\u000eiV[O0Xn=\t\u001fm\b\u0005";
        objectArray[88] = "3\u0015%BJo4Dg\\3c:\u007f X\u00028i\u001cc\\\ta";
        objectArray[89] = "nPgF\t}r@%Lo\u03da\u0013]/\u0005\u0014t|A?G\u001e";
        objectArray[90] = "Uo!N\u00035J:q\u0007d8@|@@\u001e6Ko\u001bY\u001a>S?#\u0000\u0018iM\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[91] = "[H <O$B\\34(f%U72Vu\u001d\f5eHJ@N %\u0017r\u0019Lw;(";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BowAimbot.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                BowAimbot.g[n] = clazz = Class.forName(i[n]);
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
        Field field = BowAimbot.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BowAimbot.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = BowAimbot.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = BowAimbot.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BowAimbot.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BowAimbot.o(clazz3, string2, clazz2)) != null) {
                    BowAimbot.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BowAimbot.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BowAimbot.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BowAimbot.D(964617270613713L, 0L);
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
        Method method = BowAimbot.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BowAimbot.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = BowAimbot.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = BowAimbot.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BowAimbot.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BowAimbot.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        BowAimbot.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BowAimbot.D(964617270613713L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BowAimbot.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BowAimbot.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BowAimbot.D(964617270613713L, 0L);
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
            if (c == '\u00cf' || c == 'z' || c == '\u00ef' || c == 'S') {
                field = BowAimbot.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BowAimbot.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BowAimbot.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BowAimbot" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BowAimbot.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BowAimbot.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}


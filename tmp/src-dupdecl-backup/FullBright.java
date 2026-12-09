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
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class FullBright
extends ToggleableModule {
    public final BooleanSetting invoke138;
    public static FullBright method48;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public FullBright() {
        super("FullBright", RusherhackImpl25.field83("\\u0018f>b&'!o0'\"h'k1'7u<`=s"), ModuleCategory.RENDER);
        long l = a ^ 0x6AF0D965053DL;
        long unused0 = 0x672BCF4D525395DL ^ l;
        long unused1 = 0x713A6103DC7CC994L ^ l;
        FullBright module_CDEB30 = this;
        long unused2 = 0x7969527EB402B01DL ^ l;
        long unused3 = 0x2137913BE30C615DL ^ l;
        this.invoke138 = new BooleanSetting("FullBright", RusherhackImpl25.field83("FullBright"), 3 >> 2).onChange(object -> {
            block6: {
                class_310 class_3102;
                long l;
                block7: {
                    l = a ^ 0x565472DA7EFL;
                    String string = Search.field608();
                    FullBright module_CDEB30 = object2;
                    Object object2 = object;
                    object = module_CDEB30;
                    try {
                        try {
                            try {
                                if (((Boolean)object2).booleanValue()) break block6;
                                class_3102 = Globals.mc;
                                if (string == null) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw FullBright.a(class_1512);
                            }
                            if (class_3102.field_1724 == null) break block6;
                        }
                        catch (class_151 class_1513) {
                            throw FullBright.a(class_1513);
                        }
                        class_3102 = Globals.mc;
                    }
                    catch (class_151 class_1514) {
                        throw FullBright.a(class_1514);
                    }
                }
                class_3102.field_1769.method_3279();
                class_1297[] class_1297Array = new class_1297[2];
                class_1297Array[5 >> 3] = Globals.mc.method_1560();
                class_1297Array[3 >> 1] = Globals.mc.field_1724;
                FullBright.e("G", (Object)object, (Object)class_1297Array, (long)1636996088675362192L, (long)l);
            }
        });
        method48 = this;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 & 4] = this.invoke138;
        method48.registerSettings(settingArray);
    }

    @Override
    public void onEnable() {
        class_310 class_3102;
        block4: {
            block5: {
                long l = a ^ 0xF498753722BL;
                String string = Search.field608();
                try {
                    try {
                        class_3102 = Globals.mc;
                        if (string == null) break block4;
                        if (class_3102.field_1724 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw FullBright.a(class_1512);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw FullBright.a(class_1513);
                }
            }
            class_3102 = Globals.mc;
        }
        class_3102.field_1769.method_3279();
    }

    private void field57(class_1309 object) {
        block5: {
            long l = a ^ 0x3E3E0F4F465EL;
            String string = Search.field608();
            FullBright module_CDEB30 = object2;
            Object object2 = object;
            object = module_CDEB30;
            try {
                boolean bl;
                try {
                    bl = ((class_1309)object2).method_6059(class_1294.field_5925);
                    if (string != null && !bl) {
                    }
                    break block5;
                }
                catch (class_151 class_1512) {
                    throw FullBright.a(class_1512);
                }
                bl = ((class_1309)object2).method_6092(new class_1293(class_1294.field_5925, -1, (int)255));
            }
            catch (class_151 class_1513) {
                throw FullBright.a(class_1513);
            }
        }
    }

    private void field464(class_1297 ... class_1297Array) {
        int n;
        long l = a ^ 0x6B12420535C8L;
        FullBright module_CDEB30 = object;
        int n2 = class_1297Array.length;
        String string = Search.field608();
        int n3 = n = 2 & 5;
        while (n3 < n2) {
            block13: {
                Object object = class_1297Array[n];
                try {
                    n3 = object instanceof class_1309;
                    if (string == null) continue;
                    if (n3 == 0) break block13;
                }
                catch (class_151 class_1512) {
                    throw FullBright.a(class_1512);
                }
                object = (class_1309)object;
                try {
                    try {
                        try {
                            try {
                                n3 = ((class_1309)object).method_6059(class_1294.field_5925) ? 1 : 0;
                                if (string == null) continue;
                                if (n3 != 0) {
                                }
                                break block13;
                            }
                            catch (class_151 class_1513) {
                                throw FullBright.a(class_1513);
                            }
                            n3 = ((class_1309)object).method_6112(class_1294.field_5925).method_5578();
                            if (string == null) continue;
                        }
                        catch (class_151 class_1514) {
                            throw FullBright.a(class_1514);
                        }
                        if (n3 == 255) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1515) {
                        throw FullBright.a(class_1515);
                    }
                    ((class_1309)object).method_6016(class_1294.field_5925);
                }
                catch (class_151 class_1516) {
                    throw FullBright.a(class_1516);
                }
            }
            n3 = ++n;
        }
    }

    @Override
    public void onDisable() {
        class_310 class_3102;
        long l;
        block4: {
            block5: {
                l = a ^ 0x20E57970770AL;
                String string = Search.field608();
                try {
                    try {
                        class_3102 = Globals.mc;
                        if (string == null) break block4;
                        if (class_3102.field_1724 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw FullBright.a(class_1512);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw FullBright.a(class_1513);
                }
            }
            class_3102 = Globals.mc;
        }
        class_3102.field_1769.method_3279();
        class_1297[] class_1297Array = new class_1297[2];
        class_1297Array[3 ^ 3] = Globals.mc.method_1560();
        class_1297Array[2 ^ 3] = Globals.mc.field_1724;
        FullBright.e("G", (Object)this, (Object)class_1297Array, (long)-4156010171406011019L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Subscribe
    private void invoke58(EventUpdate object) {
        block12: {
            FullBright module_CDEB30;
            block13: {
                Object object2;
                FullBright module_CDEB302;
                String string;
                block11: {
                    long l = a ^ 0x3C1BF6ACFC9DL;
                    string = Search.field608();
                    module_CDEB302 = this;
                    try {
                        if (!((Boolean)module_CDEB302.invoke138.getValue()).booleanValue()) {
                            return;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw FullBright.a(class_1512);
                    }
                    object2 = this = Globals.mc.method_1560();
                    try {
                        try {
                            if (string == null) break block11;
                            if (!(object2 instanceof class_1309)) break block12;
                        }
                        catch (class_151 class_1513) {
                            throw FullBright.a(class_1513);
                        }
                        object2 = this;
                    }
                    catch (class_151 class_1514) {
                        throw FullBright.a(class_1514);
                    }
                }
                object = (class_1309)object2;
                try {
                    try {
                        module_CDEB30 = module_CDEB302;
                        if (string == null) break block13;
                        Object object3 = object;
                        module_CDEB30.field57((class_1309)object3);
                        if (((class_1297)object3).equals(Globals.mc.field_1724)) break block12;
                    }
                    catch (class_151 class_1515) {
                        throw FullBright.a(class_1515);
                    }
                    module_CDEB30 = module_CDEB302;
                }
                catch (class_151 class_1516) {
                    throw FullBright.a(class_1516);
                }
            }
            module_CDEB30.field57(Globals.mc.field_1724);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6C03;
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
                throw new RuntimeException("org/rusherhack/client/impl/FullBright", exception);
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
            FullBright.c[n2] = FullBright.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FullBright.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/FullBright" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x61DD;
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
                throw new RuntimeException("org/rusherhack/client/impl/FullBright", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            FullBright.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = FullBright.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/FullBright" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 30;
            case 1 -> 48;
            case 2 -> 37;
            case 3 -> 61;
            case 4 -> 21;
            case 5 -> 43;
            case 6 -> 9;
            case 7 -> 42;
            case 8 -> 25;
            case 9 -> 6;
            case 10 -> 40;
            case 11 -> 57;
            case 12 -> 13;
            case 13 -> 8;
            case 14 -> 62;
            case 15 -> 0;
            case 16 -> 29;
            case 17 -> 63;
            case 18 -> 28;
            case 19 -> 17;
            case 20 -> 60;
            case 21 -> 24;
            case 22 -> 39;
            case 23 -> 59;
            case 24 -> 34;
            case 25 -> 7;
            case 26 -> 19;
            case 27 -> 26;
            case 28 -> 35;
            case 29 -> 2;
            case 30 -> 50;
            case 31 -> 41;
            case 32 -> 47;
            case 33 -> 27;
            case 34 -> 58;
            case 35 -> 23;
            case 36 -> 51;
            case 37 -> 53;
            case 38 -> 15;
            case 39 -> 38;
            case 40 -> 11;
            case 41 -> 49;
            case 42 -> 46;
            case 43 -> 52;
            case 44 -> 56;
            case 45 -> 1;
            case 46 -> 5;
            case 47 -> 4;
            case 48 -> 10;
            case 49 -> 31;
            case 50 -> 55;
            case 51 -> 45;
            case 52 -> 32;
            case 53 -> 20;
            case 54 -> 14;
            case 55 -> 16;
            case 56 -> 22;
            case 57 -> 44;
            case 58 -> 36;
            case 59 -> 3;
            case 60 -> 18;
            case 61 -> 33;
            case 62 -> 12;
            default -> 54;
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
        FullBright.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "L#Q>:hP9Sb |@:\u0018s$tF?B>!pS=\u0018\u010d";
        objectArray[1] = "LuZr4+PoX..?@l\u0013?),F)N92*JiZr\u00041LkX=(\rFsI5(9";
        objectArray[2] = "Q8d\u0019\u001dUQ8sE\u0011ZKss[\u0011OL\u0002#\u0006@";
        objectArray[3] = "x\u000fr\ne\u0003x\u000feVi\fbDeHi\u0019e51\u0010>";
        objectArray[4] = "=\nD9\u001d\u0006!\u0010Fe\u0007\u00121\u0013\rt\u0000\u00017VPr\u001b\u0007;\u0016D9<\u0016&\fJy\b";
        objectArray[5] = "\u0013@UwJ\u0001\u0018OD8+\u000f\u0013D@b";
        objectArray[6] = "Rd\r5}:N~\u000fig.^}Dxc&Xx\u001e5f\"MzD\u036b";
        objectArray[7] = "qdGD\u0013MzkV\u000bnUil_B";
        objectArray[8] = "pPht5\u001apP\u007f(9\u0015j\u001b\u007f69\u0000mj-ihJ";
        objectArray[9] = Boolean.TYPE;
        FullBright.k[9] = "java/lang/Boolean";
        objectArray[10] = "@,Y>\u00197K#Hqu4E!J>Y";
        objectArray[11] = Void.TYPE;
        FullBright.k[11] = "java/lang/Void";
        objectArray[12] = "1L\u0011v\u000fx1L\u0006*\u0003w+\u0007\u00064\u0003b,vTmS";
        objectArray[13] = "E=\n46IE=\u001dh:F_v\u001dv:SX\u0007O(b\u0017";
        objectArray[14] = "']?Fvh;G=\u001al|+Dv\u000bht-A,Fem!\u0001\u001f\u0004k\u007f)C+";
        objectArray[15] = ".0NS\u0014 .0Y\u000f\u0018/4{Y\u0011\u0018:3\n\fEAy";
        objectArray[16] = "\u001fs~\nYq\u001fsiVU~\u00058iHUk\u0002I;\u0016\r+";
        objectArray[17] = ",m\u0007\u00066,,m\u0010Z:#6&\u0010D:61WB\u001abq";
        objectArray[18] = Integer.TYPE;
        FullBright.k[18] = "java/lang/Integer";
        objectArray[19] = "|WFBuO|WQ\u001ey@f\u001cQ\u0000yUam\u0005Z)";
        objectArray[20] = "\u0012|;\u00070|$Y;\u0007' (V!L'>(C&=u`p\u0007n";
        objectArray[21] = "U\r\u0015{}gI\u0017\u0017'gsY\u0014\\6c{_\u0011\u0006{nbSQ\u00140nfO\r\u0017{b}^\n\u001e0!_U\u001b\u00079jQ[\u000b\u00172``C";
        objectArray[22] = "\b`*\t\n-\u0014z(U\u00109\u0004ycD\u0017*\u0002<8S\u00114\u0014<\u001bB\n+\u000e}#";
        objectArray[23] = "$\u001dD\u001cA\u001b8\u0007F@[\u000f(\u0004\rQ_\u0007.\u0001W\u001cR\u001e\"AEWR\u001a>\u001dF\u001c^\u0001/\u001aOW\u001d#$\u000bV^V";
        objectArray[24] = "|\\\u0005Y}\u0018Ue\u0019C\u007fDOq\t@4UHb\u000f\u0005iSSd\u0003E}\u0018tu\u001e_sX@+";
        objectArray[25] = "4;I[m\u0012(!K\u0007w\u00068\"\u0000\u0016s\u000e>'Z[v\n+%\u0000\u0109";
        objectArray[26] = "z\u0002Pdc\u001cd\nJ++\u001c~\u0000Rl\"\u0007> Ik>\u001c}\u0006T";
        objectArray[27] = "zI\u0011s\u0014M8\u0010\u000e'*G)\u000b\u0010$FuzNIy*H~\u0005N<\u001a\u001au\u0017\u001aC@\u001f~\u001b\u0019 AC}Kp";
        objectArray[28] = "h5AlUK25L<1UbhB;f\u00062?\u001bW[\u0001q;Yg\t\nco";
        objectArray[29] = "@9FNi\u0001\u0002`Y\u001aW\u000b\u0013{G\u0019;9@?\u001e@W\u0004Du\u0019\u0001gVOgM~i\u0013@~K\u001a-\u000b\u0003\u007f'";
        objectArray[30] = "\u007fBHu\r|w\u001dO-|p~_W-\u0010B(\u0019\b{|*u\u0013F5G*-^^J";
        objectArray[31] = "W\t>\u0017\u0006vTT8\u0019<x\u000f\u0003eJk/QT=&\u0006|S\u0002b\u001f\u0006(\u000f\u000b";
        objectArray[32] = "j\u0013\u0014oV\u0014/\u001eC1+@=\u0013&>OR=oDmKN9\u0003\u0016,HQP";
        objectArray[33] = "9\u000e@0J+9\u0004G+#3a\u0007]4J?X\t]$NY8\u001d\u0007 O=|\u0005D!#";
        objectArray[34] = "/oG.;z+;\u0002!\u0007?-1_7{(:\u0005S0{$&1ELh=q%\\qe\u007f8d>sau1!\u0005s98)^";
        objectArray[35] = ">+\u001aQ_bv3A+\u047d\u000bc3\u0017EMbj#PN24ha[T\t40,C+";
        objectArray[36] = "3UW*Tc#R\u0002O\ba\u0007^U)\u0000jL_P$\u0000<(UD#\u0000\u00073UW*Tc#R\u0002O";
        objectArray[37] = "/U\u00197g',\b\u001f9]\"{NFa1\u0010/\u000f\u0018>]vyWKc4\u007fdID\u0006";
        objectArray[38] = "r#x.vy0zgzHs!ayy$Ar%$/H|vo'ax.}}s\u001evkrduz2s1e\u0019";
        objectArray[39] = "\t1\u0014\u001c\u001a\u0017\u0006s\u0004N#\"*O3>yx\t1\u0014\u001c\u001a\u0017\u0006s\u0004N";
        objectArray[40] = ";V\u0013+)!sNHQ\u0530HtGH4\u007f,d@\u001d";
        objectArray[41] = ":Le\u001e<Q:Fb\u0005U]lFa\u001a\u0012M\u0005\u001caI,OaXy\n-#:Le\u001e<Q:Fb\u0005U";
        objectArray[42] = "\"5sphV!hu~RXz?(-\u0005\u000f$l}A>Wdm=(6\bc5";
        objectArray[43] = "$k\u0011x{Eq%\u0011,C\u0537\u0018h\\q/@)i\u001fg=x";
        objectArray[44] = "?\u00041g\r7+\u0019{%g`QT|<\u000bt`U?*\u0019LlV$7_}m\u00152%g";
        objectArray[45] = "\fB\u0016Hk:N\u001b\t\u001cU8K\u0001\u001e\u001c.U\u000eF\u0017\u0019<9\\\u0007\u0014\u0006UkOB\u000e\u00141/W\u0001\u000fx";
        objectArray[46] = "s[,o\u001cTr\u0007/?uRt\u001avd\u0019`$[)3u\\~\u0005'8\u0018Ev\u001a*\u0003";
        objectArray[47] = "zv\u001e5\u0019<2nEO\u008aUt2O\u007fJ:6kP+tj,<_0OjtqGO";
        objectArray[48] = " m\u001cDD*huG>@C v^\u0001[r+,\\_)sqe\u0013L\u0018x+gM>";
        objectArray[49] = "rNw\u0010 \u00020\u0017hD\u001e\b!\fvGr:rH'\u001a\u001e\u0007qJzI}\u0006-I*  \u0010r\tzDd\b1\b\u0016";
        objectArray[50] = "\u0017AYhG{\u0015C^k7\u0135w\u0007\u00046[$F\u0006G I\u001cJ\u0005\\=\u000f-KFJ/7";
        objectArray[51] = "HDzl`\u001b\u0000\\!\u0016\u047erHDzl`\u001b\u0000\\!";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "\u001c/sJ6\u0010\u001bj J\\\u0012\u001e\u0016%_cFOv&\u0002eH";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FullBright.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                FullBright.j[n] = clazz = Class.forName(k[n]);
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
        Field field = FullBright.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FullBright.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = FullBright.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = FullBright.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FullBright.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FullBright.o(clazz3, string2, clazz2)) != null) {
                    FullBright.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FullBright.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FullBright.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FullBright.D(413254046593903L, 0L);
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
        Method method = FullBright.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FullBright.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = FullBright.C(l, l2);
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
                clazz3 = FullBright.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FullBright.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FullBright.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        FullBright.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FullBright.D(413254046593903L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FullBright.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FullBright.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FullBright.D(413254046593903L, 0L);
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
            if (c == '\u00aa' || c == 'z' || c == '\u00f6' || c == 'c') {
                field = FullBright.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FullBright.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = FullBright.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FullBright" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FullBright.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FullBright.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(FullBright.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


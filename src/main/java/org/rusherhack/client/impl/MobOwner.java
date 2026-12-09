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
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10583;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1684;
import net.minecraft.class_2561;
import net.minecraft.class_6025;
import org.rusherhack.client.RusherhackImpl56;
import org.rusherhack.client.api.accessors.entity.IMixinProjectile;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag$Check;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MobOwner
extends ToggleableModule {
    public static MobOwner field172;
    private final BooleanSetting field332;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public MobOwner() {
        super("MobOwner", RusherhackImpl38.U("Tells you the identity of who tamed a mob"), ModuleCategory.WORLD);
        long l = a ^ 0x507F81FD804L;
        MobOwner module_F870FC = this;
        long unused0 = 0x31DB1C4D32FA0F27L ^ l;
        long unused1 = 0x37979ED301E852A4L ^ l;
        MobOwner module_F870FC2 = this;
        long unused2 = 0x4ABD8CFE8E0931E3L ^ l;
        module_F870FC.field332 = new BooleanSetting("MobOwner", 3 >> 1);
        field172 = module_F870FC;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[2 & 5] = this.field332;
        module_F870FC.registerSettings(settingArray);
    }

    @Subscribe
    private void invoke108(EventRenderEntity$Nametag$Check eventRenderEntity$Nametag$Check) {
        block21: {
            Object object;
            Object object2;
            MobOwner module_F870FC;
            block20: {
                boolean bl;
                block17: {
                    String[] stringArray;
                    block19: {
                        block18: {
                            long l = a ^ 0x165F2B8C9421L;
                            stringArray = FastBreak.field328();
                            module_F870FC = object2;
                            object2 = eventRenderEntity$Nametag$Check.getEntity();
                            try {
                                try {
                                    try {
                                        try {
                                            bl = object2 instanceof class_6025;
                                            if (stringArray == null) break block17;
                                            if (!bl) break block18;
                                        }
                                        catch (class_151 class_1512) {
                                            throw MobOwner.a(class_1512);
                                        }
                                        object = object2;
                                        if (stringArray != null) {
                                        }
                                        break block19;
                                    }
                                    catch (class_151 class_1513) {
                                        throw MobOwner.a(class_1513);
                                    }
                                    if (((class_6025)object).method_66287() != null) {
                                    }
                                    break block18;
                                }
                                catch (class_151 class_1514) {
                                    throw MobOwner.a(class_1514);
                                }
                                eventRenderEntity$Nametag$Check.setShouldShowName((4 ^ 5) != 0);
                                return;
                            }
                            catch (class_151 class_1515) {
                                throw MobOwner.a(class_1515);
                            }
                        }
                        object = object2 = eventRenderEntity$Nametag$Check.getEntity();
                    }
                    try {
                        if (stringArray == null) break block20;
                        bl = object instanceof class_1684;
                    }
                    catch (class_151 class_1516) {
                        throw MobOwner.a(class_1516);
                    }
                }
                if (!bl) break block21;
                object = object2;
            }
            class_1684 class_16842 = (class_1684)object;
            if (((Boolean)module_F870FC.field332.getValue()).booleanValue()) {
                object2 = (IMixinProjectile)((Object)class_16842);
                eventRenderEntity$Nametag$Check.setShouldShowName((3 >> 1) != 0);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field261(EventRenderEntity$Nametag eventRenderEntity$Nametag) {
        block21: {
            Object object;
            Object object2;
            Object object3;
            MobOwner module_F870FC;
            String[] stringArray;
            long l;
            block19: {
                boolean bl;
                block16: {
                    block18: {
                        block17: {
                            l = a ^ 0x5FEAF7925BFEL;
                            stringArray = FastBreak.field328();
                            module_F870FC = object3;
                            object3 = eventRenderEntity$Nametag.getEntity();
                            try {
                                try {
                                    bl = object3 instanceof class_6025;
                                    if (stringArray == null) break block16;
                                    if (!bl) break block17;
                                }
                                catch (class_151 class_1512) {
                                    throw MobOwner.a(class_1512);
                                }
                                object2 = object3;
                                if (stringArray == null) break block18;
                            }
                            catch (class_151 class_1513) {
                                throw MobOwner.a(class_1513);
                            }
                            object = (class_6025)object2;
                            try {
                                if (object.method_66287() != null) {
                                    long unused0 = 0x43FC1DA0B7F9E447L ^ l;
                                    eventRenderEntity$Nametag.setDisplayName(class_2561.method_43470("Owned by " + RusherhackImpl56.string157(object.method_66287().method_66263().toString())));
                                    return;
                                }
                            }
                            catch (class_151 class_1514) {
                                throw MobOwner.a(class_1514);
                            }
                        }
                        object2 = object3 = eventRenderEntity$Nametag.getEntity();
                    }
                    try {
                        if (stringArray == null) break block19;
                        bl = object2 instanceof class_1684;
                    }
                    catch (class_151 class_1515) {
                        throw MobOwner.a(class_1515);
                    }
                }
                if (!bl) break block21;
                object2 = object3;
            }
            object = (class_1684)object2;
            if (((Boolean)module_F870FC.field332.getValue()).booleanValue()) {
                class_10583<class_1297> class_105832;
                block20: {
                    object3 = (IMixinProjectile)object;
                    try {
                        try {
                            class_105832 = object3.getOwner();
                            if (stringArray == null) break block20;
                            if (class_105832 == null) break block21;
                        }
                        catch (class_151 class_1516) {
                            throw MobOwner.a(class_1516);
                        }
                        class_105832 = object3.getOwner();
                    }
                    catch (class_151 class_1517) {
                        throw MobOwner.a(class_1517);
                    }
                }
                object = class_105832.method_66263();
                long unused1 = 0x5390E2DCBFEDDE4BL ^ l;
                eventRenderEntity$Nametag.setDisplayName(class_2561.method_43470("Thrown by " + RusherhackImpl56.string157(((UUID)object).toString())));
            }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1E5;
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
                throw new RuntimeException("org/rusherhack/client/impl/MobOwner", exception);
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
            MobOwner.c[n2] = MobOwner.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = MobOwner.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/MobOwner" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 50;
            case 1 -> 39;
            case 2 -> 8;
            case 3 -> 61;
            case 4 -> 18;
            case 5 -> 53;
            case 6 -> 55;
            case 7 -> 29;
            case 8 -> 24;
            case 9 -> 13;
            case 10 -> 11;
            case 11 -> 34;
            case 12 -> 40;
            case 13 -> 2;
            case 14 -> 45;
            case 15 -> 33;
            case 16 -> 16;
            case 17 -> 42;
            case 18 -> 36;
            case 19 -> 60;
            case 20 -> 3;
            case 21 -> 25;
            case 22 -> 10;
            case 23 -> 57;
            case 24 -> 47;
            case 25 -> 20;
            case 26 -> 27;
            case 27 -> 37;
            case 28 -> 14;
            case 29 -> 4;
            case 30 -> 21;
            case 31 -> 0;
            case 32 -> 52;
            case 33 -> 63;
            case 34 -> 58;
            case 35 -> 7;
            case 36 -> 43;
            case 37 -> 19;
            case 38 -> 23;
            case 39 -> 48;
            case 40 -> 54;
            case 41 -> 22;
            case 42 -> 44;
            case 43 -> 26;
            case 44 -> 9;
            case 45 -> 28;
            case 46 -> 1;
            case 47 -> 49;
            case 48 -> 6;
            case 49 -> 5;
            case 50 -> 41;
            case 51 -> 32;
            case 52 -> 15;
            case 53 -> 59;
            case 54 -> 38;
            case 55 -> 62;
            case 56 -> 46;
            case 57 -> 31;
            case 58 -> 12;
            case 59 -> 17;
            case 60 -> 56;
            case 61 -> 51;
            case 62 -> 30;
            default -> 35;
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
        MobOwner.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "TP\f.\u001d\n__\u001daq\tQ]\u001f.]";
        objectArray[1] = Boolean.TYPE;
        MobOwner.g[1] = "java/lang/Boolean";
        objectArray[2] = "s8\u001an^\u007fo\"\u00182Dk\u007f!S#Cxyd\u001e/Ag}$\u0019noeq'\u001c.H_h#\u00113";
        objectArray[3] = "f\r\u0002\u0006\u0002Ym\u0002\u0013I\u007fA~\u0005\u001a\u0000";
        objectArray[4] = "P+*-uDL1(qoP\\2c`kXZ79-fAVw+ffEJ+(-j^[,!f)|P=8obr^-(dhCF";
        objectArray[5] = "u.dobqi4f3xey7-\"|m\u007f2woqtsre$qpo.fo}k~)o$>Iu8v-u";
        objectArray[6] = "&M\u000b\u0003(\b\u000ft\u0017\u0019*T\u0015`\u0007\u001aaE\u0012s\u0001_<C\tu\r\u001f(\b.d\u0010\u0005&H\u001a:";
        objectArray[7] = Void.TYPE;
        MobOwner.g[7] = "java/lang/Void";
        objectArray[8] = "t}4#\u0000Dhg6\u007f\u001aPxd}n\u001eX~a'#\u001b\\kc}\u0473";
        objectArray[9] = "P\u0007\u00173!xL\u001d\u0015o;l\\\u001e^~<\u007fZ[\u0003x'yV\u001b\u00173\u0011bP\u0019\u0015|=^Z\u0001\u0004t=j";
        objectArray[10] = "Wu&o\u00172Wu13\u001b=M>1-\u001b(JOcqOc\n";
        objectArray[11] = "-t.\u0018k\"3|4W\u0010\u0002\u000eQ";
        objectArray[12] = "Ys\u0004\u0005\"gEi\u0006Y8sUjMH<{So\u0017\u0005\u032b";
        objectArray[13] = "\u001a2P\u001fA=\u0006(RC[)\u0016+\u0019R_!\u0010.C\u001fZ%\u0005,\u0019\u01a1";
        objectArray[14] = "by\u0007/\\\t\u0017Y\f MFjA\u001f'D\u000f\u0002";
        objectArray[15] = "0\t!\u0012\u0003d0\t6N\u000fk*B6P\u000f~-3c\f\\8";
        objectArray[16] = "ax\u001e<a}}b\u001c`{imaWq\u007fakd\r<rxg$\u001cdvfzyW`vfjo\u000b<V~kd\r@vfjo\u000bW}|g~\u00006]ico\rst";
        objectArray[17] = "OB)6!TOB>j-[U\t>t-NRxl*u\n";
        objectArray[18] = "*:8,U46 :pO &#qaH3 f,gS5,&8,t$1<6l@";
        objectArray[19] = "JOl^\u001a\u001fA@}\u0011{\u0011JKyK";
        objectArray[20] = "]*Z\u0007e.A0X[\u007f:Q3\u0013J{2W6I\u0007v+[v\\Jt>A+R[duW6I@c\"\u001c\u0011p@o2\\\bOF}>Q,TEr";
        objectArray[21] = "ZZ!\u0002\\:ZZ6^P5@\u00116@P G`g\u0019\u0007b";
        objectArray[22] = "\\\u007f\u001e\u007fp\t\\\u007f\t#|\u0006F4\t=|\u0013AE[d,";
        objectArray[23] = "\u0014EZ\u0011w-\u0014EMM{\"\u000e\u000eMS{7\t\u007f\u001b\r/t";
        objectArray[24] = "N`<z_\u000fRz>&E\u001bByu7A\u0013D|/zL\nH<>\"H\u0014Uau&H\u0014Ew)zh\fD|/\u0006H\u0014Ew)\u0011C\u000eHf\"pc\u001bLw/5J^bz>7F";
        objectArray[25] = "\u0015\u0004_KZ#HSR\u001b\"4G\u0017N\u0013N\u0006\u0014U\u0014J\u0019Q\u001aUHO\\6L\u0001KK\"";
        objectArray[26] = "Uf/E}-_l*M\u0013\u0528e.>Dv [s6\u0007iQ_\u007f.Zbo\u0002wmE\u0013";
        objectArray[27] = "k nbc}*\u007f+.\u0006\u02f9Z&k0cy'296cA";
        objectArray[28] = "$9A\u0006!\t?;G\u0016\u0010W 5\u001d\u001d|eswGJ/2r&\fEh@/q\u0001\u0015\u0010";
        objectArray[29] = "Y\u0006\"V\u0015\u001cNLdTe\u0015^A\u0011K\u0019\u001bOL\\F\fCOWm\u001c\b\nN=";
        objectArray[30] = "\rk.\ft%\u000bk'\u0005\u001a1\u000bv\u001f\u0014~#\u000b\n-\u001fq/Vkp\u001bz2f";
        objectArray[31] = "\tyJBM=\u001fjO}\f3\nf\\:\u001cZ\u0017c\u000bBI&VpC}\u00158\u0015$\u000e\u001a\u0003+\u0010\u001b";
        objectArray[32] = "\rSm>R.\u000b\u000e96ni7Q<#\u000b4\t\f4`\u0014E\r\u0000,=\u001f{P\bo\"n";
        objectArray[33] = "_it\u001d\u007f\u0000\u000b0oF\u0014P_,BYrRHP:Ie\u0000J\"g\u001ehP2";
        objectArray[34] = "\u0004_xy\u001e4\u0013\u0015>{n)\u0003\u0018Jc\u0015*\n\rwD\u00077\u0003dka\b2^\u001ail\u0002,nXvc\u00000\n\u0014g`\u0010R";
        objectArray[35] = "\u0011WYa%\u000eW\u001cG\"K\u001c/\u0000_` \u0012V\u000f\u000b(4uA\u0007\u000e3,\fNSF'K";
        objectArray[36] = "\\kET\u0016{\u0005&HE+\u0018!Ap`+}\u0016jL\u0011\u0017$[g]";
        objectArray[37] = "}\u0011\u000e,XUwVC7;WpSs8GYa^>5R\u0001aE\u000foVH`/";
        objectArray[38] = "\u000bm}M7X\t`wS\u0007C\u000br{JkqZ5'\u0012?&\\e`Hv\u0018\u0001m#W\u0007I\u0002a'N~]\nr -";
        objectArray[39] = "*R#\u000e\u001c&<A&1I&*T5XE\u001f$T%\\#85\ng\n_y&BX";
        objectArray[40] = "\b9\u0013Z)S\b8\\EDU^)\u0003X8BI\u001d\u000f_8NU)\u0019#xA\u0002(Y]:VP*b\u001f4N]$\u0006S%MMF";
        objectArray[41] = "k\u0015WN>\f=ATJ@\u0017<pM\u000f!\r4+\u000b\u001e;\u000e*\u0015V\u0016x\u0011[";
        objectArray[42] = "\u001bUk7\u0002M]\u001eutl\u028b%Rbl]OY\u0002\u007fk]";
        objectArray[43] = "{rv%ru=9hf\u001c\u01b4Eu s%`>3kmf";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "\\RfQG]V\u0015+J$KQ\u0010\rCCMX\u0000\rCCOz\u00053N$IDVi\u0018X\bW\u001eV\u001fTQR\u000e2SERBl";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = MobOwner.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                MobOwner.f[n] = clazz = Class.forName(g[n]);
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
        Field field = MobOwner.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = MobOwner.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = MobOwner.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = MobOwner.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MobOwner.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MobOwner.o(clazz3, string2, clazz2)) != null) {
                    MobOwner.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MobOwner.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MobOwner.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MobOwner.D(1374895419912481L, 0L);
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
        Method method = MobOwner.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = MobOwner.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = MobOwner.C(l, l2);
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
                clazz3 = MobOwner.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MobOwner.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MobOwner.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        MobOwner.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MobOwner.D(1374895419912481L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MobOwner.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MobOwner.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MobOwner.D(1374895419912481L, 0L);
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
            if (c == '\u00ba' || c == '\u00aa' || c == '\u00a5' || c == 'w') {
                field = MobOwner.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = MobOwner.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = MobOwner.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/MobOwner" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(MobOwner.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MobOwner.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


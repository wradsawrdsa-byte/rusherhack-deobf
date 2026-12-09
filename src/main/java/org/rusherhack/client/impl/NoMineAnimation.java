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
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2846;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class NoMineAnimation
extends ToggleableModule {
    private static final long a = RusherhackImpl47.a(-1463453197631141110L, -906221860958595651L, MethodHandles.lookup().lookupClass()).a(154108669909238L);
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    @Subscribe
    private void string103(EventPacket$Send object) {
        block8: {
            class_2596<?> class_25962;
            Object object2;
            block7: {
                class_2596<?> class_25963;
                long l = a ^ 0x7CC368C049D6L;
                String[] stringArray = FastBreak.field328();
                NoMineAnimation module_BB9D63 = object2;
                object2 = object;
                object = module_BB9D63;
                class_25962 = class_25963 = ((EventPacket)object2).getPacket();
                try {
                    try {
                        if (stringArray == null) break block7;
                        if (!(class_25962 instanceof class_2846)) break block8;
                    }
                    catch (class_151 class_1512) {
                        throw NoMineAnimation.a(class_1512);
                    }
                    class_25962 = class_25963;
                }
                catch (class_151 class_1513) {
                    throw NoMineAnimation.a(class_1513);
                }
            }
            object2 = (class_2846)class_25962;
            try {
                if (((class_2846)object2).method_12363() == class_2846.class_2847.field_12968) {
                    Globals.mc.field_1724.field_3944.method_52787(new class_2846(class_2846.class_2847.field_12971, ((class_2846)object2).method_12362(), ((class_2846)object2).method_12360()));
                }
            }
            catch (class_151 class_1514) {
                throw NoMineAnimation.a(class_1514);
            }
        }
    }

    public NoMineAnimation() {
        super("NoMineAnimation", "Hides your block mining progress for other players", ModuleCategory.WORLD);
        long l = a ^ 0x168164B8DACDL;
        long unused0 = 0x5F09CACB0605665L ^ l;
        long unused1 = 0x6F683D47EABE28BBL ^ l;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        f = new Object[30];
        g = new String[30];
        NoMineAnimation.b();
        e = new HashMap(13);
        long l = a ^ 0x514BDB18FE75L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u008a\u00c2\u00d9\u00c0\u00eb\u0081\u00c8\u00f9\u00f8o\u00aa\u0015PHr\u00a9\u00f4}5  P\u00e0%\u00ed\u00c4_oA\u00aco\u00ceX\u001b\u00c4\u00f6\u008e)^\u00b4\u00c0\u00de+Rn,\u00ef\u009eb\u009fS6G9\u0007b\u0014\u00c8\u00e3\u00d4\u00a6E#\u00c3\u009be \u0087\u00ff5\u0088&P\u0001,\u00a8\u00f9\u0099\u009b\u0016\u00d5\u001c\u00b1\u001e\u00ea[\u00a8\u0091\u00b0\u00b2\u009e\u00f4\u00dd!\u00e4M\u008c \u001b\u00b9\u001c.\u009b\u0012eg\u0005\u00b7M\u0081\u00cc\u00c4Ba@\u00b6\u000e\u00ec\u00a8\u00ee\u0088";
        int n2 = "\u008a\u00c2\u00d9\u00c0\u00eb\u0081\u00c8\u00f9\u00f8o\u00aa\u0015PHr\u00a9\u00f4}5  P\u00e0%\u00ed\u00c4_oA\u00aco\u00ceX\u001b\u00c4\u00f6\u008e)^\u00b4\u00c0\u00de+Rn,\u00ef\u009eb\u009fS6G9\u0007b\u0014\u00c8\u00e3\u00d4\u00a6E#\u00c3\u009be \u0087\u00ff5\u0088&P\u0001,\u00a8\u00f9\u0099\u009b\u0016\u00d5\u001c\u00b1\u001e\u00ea[\u00a8\u0091\u00b0\u00b2\u009e\u00f4\u00dd!\u00e4M\u008c \u001b\u00b9\u001c.\u009b\u0012eg\u0005\u00b7M\u0081\u00cc\u00c4Ba@\u00b6\u000e\u00ec\u00a8\u00ee\u0088".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = NoMineAnimation.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x410;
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
                throw new RuntimeException("org/rusherhack/client/impl/NoMineAnimation", exception);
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
            NoMineAnimation.c[n2] = NoMineAnimation.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NoMineAnimation.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NoMineAnimation" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 35;
            case 1 -> 29;
            case 2 -> 19;
            case 3 -> 5;
            case 4 -> 44;
            case 5 -> 53;
            case 6 -> 34;
            case 7 -> 18;
            case 8 -> 63;
            case 9 -> 47;
            case 10 -> 25;
            case 11 -> 55;
            case 12 -> 10;
            case 13 -> 39;
            case 14 -> 52;
            case 15 -> 3;
            case 16 -> 4;
            case 17 -> 9;
            case 18 -> 30;
            case 19 -> 6;
            case 20 -> 42;
            case 21 -> 38;
            case 22 -> 51;
            case 23 -> 24;
            case 24 -> 23;
            case 25 -> 48;
            case 26 -> 57;
            case 27 -> 28;
            case 28 -> 33;
            case 29 -> 20;
            case 30 -> 13;
            case 31 -> 26;
            case 32 -> 60;
            case 33 -> 0;
            case 34 -> 37;
            case 35 -> 43;
            case 36 -> 56;
            case 37 -> 54;
            case 38 -> 27;
            case 39 -> 61;
            case 40 -> 46;
            case 41 -> 41;
            case 42 -> 45;
            case 43 -> 21;
            case 44 -> 31;
            case 45 -> 16;
            case 46 -> 8;
            case 47 -> 32;
            case 48 -> 12;
            case 49 -> 2;
            case 50 -> 62;
            case 51 -> 11;
            case 52 -> 7;
            case 53 -> 15;
            case 54 -> 1;
            case 55 -> 59;
            case 56 -> 50;
            case 57 -> 40;
            case 58 -> 17;
            case 59 -> 22;
            case 60 -> 58;
            case 61 -> 49;
            case 62 -> 36;
            default -> 14;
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
        NoMineAnimation.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "^\u0003\fPZbB\u0019\u000e\f@vR\u001aE\u001dD~T\u001f\u001fPIgX_\r\u001bIcD\u0003\u000ePExU\u0004\u0007\u001b\u0006Z^\u0015\u001e\u0012MTP\u0005\u000e\u0019GeH";
        objectArray[1] = "{\u0019\\'\u0010\u001e{\u0019K{\u001c\u0011aRKe\u001c\u0004f#\u001e:I";
        objectArray[2] = "3M\u0003\u001c763M\u0014@;9)\u0006\u0014^;,.wE\u0007ci";
        objectArray[3] = Void.TYPE;
        NoMineAnimation.g[3] = "java/lang/Void";
        objectArray[4] = "4MRP\u001f'(WP\f\u000538T\u001b\u001d\u0001;>QAP\u0004?+S\u001b\u01ee";
        objectArray[5] = "\"X.#\u001a'Wx%,\u000bh*`6+\u0002!B";
        objectArray[6] = "%?\u0004E\u000b'%?\u0013\u0019\u0007(?t\u0013\u0007\u0007=8\u0005BSRxo9\u001c\n\u0015=\u0014hH_Q";
        objectArray[7] = "@v\u00120[\"\\l\u0010lA6Lo[}E>Jj\u00010@:_h[\u0551";
        objectArray[8] = "8h)Za#8h>\u0006m,\"#>\u0018m9%RlA=";
        objectArray[9] = "\u0005>e%\u001d\u0007\u0005>ry\u0011\b\u001furg\u0011\u001d\u0018\u0004\":@";
        objectArray[10] = "{,J\u0013\u0015a{,]O\u0019nag]Q\u0019{f\u0016\t\tN";
        objectArray[11] = ")~I1K[)~^mGT35^sGA4D\u000f'\u0012\u0004";
        objectArray[12] = "tM6\u0005P9tM!Y\\6n\u0006!G\\#iwp\u0018\u000eh";
        objectArray[13] = "\"e\u0002T\u00072>\u007f\u0000\b\u001d&.|K\u0019\u0019.(y\u0011T\u00147$9\u0000\f\u0010)9dK\u0014\u00103:x\u0017\u0011[\u0002;r\u000b\u000e%&.|\u0000\u000e";
        objectArray[14] = "e\u001bM%\u001b9y\u0001Oy\u0001-i\u0002\u0004h\u0005%o\u0007^%\b<cGmg\u0006.k\u0005Y";
        objectArray[15] = "O|\u007fB+0O|h\u001e'?U7h\u0000'*RF9_si";
        objectArray[16] = "LB\u0001\u007f\u001d1GM\u00100|?LF\u0014j";
        objectArray[17] = "\u0011\u0004=K^\u0001\u0006\u0015{2T\u001e\u0011\u0015d^fNWJ3\r1J\u0000J3MVI\u0001\u000482\u000bH\u000f\b}I_C\u000bE\u0003";
        objectArray[18] = "\u0017G?,>\u0000UAn;C\u02c2-\u00002<r\u001b\\_(> z";
        objectArray[19] = "7'J\u00147|usJ\t\u0006rj T\tQ%1|\u000eU\u0006 a7ATfb57\\";
        objectArray[20] = "MS\u001eB\u0006WK\fL\u001d{Yp\rAC\u0003\nKJ\u000b\u0011\u001b0N\u0003I\u0003A\u000b\tI\u001b\u001b{";
        objectArray[21] = "W\u0005<J/*X\u001f-\u0017Nt\b\u0016)\u0018\u0019#VAqtq&\r\n=\u0004q&\u000fG";
        objectArray[22] = "2\u000eeN#ZpZeS\u0012To\t{SE\u00034U \u0006\u0012\u0006d\u001en\u000erD0\u001es";
        objectArray[23] = "C$\u000e\u0002py\u001eaD\u0002\u001dd\u0011&^XqVE`\u0005\u0001'\u0001L9\u0005\u000f\"0\u0019jSS\u001d";
        objectArray[24] = "P3F:\n$\u001cn\u0002if.\fu`0\r\"\fu8`\u000b~Qv_c\n0Z\t";
        objectArray[25] = "Q2+9OEQ2)t?[\u000fc+$h\u000e_2sHCDPw :TU\u0016";
        objectArray[26] = "\t;\u001c>KNT~V>&S[9LdJa\u000f\u007f\u0017=\u001d6\n/Vr\u0017VH{Vo&";
        objectArray[27] = "9\u000ey%Z,pF&X5\u0013X;\u000fXQ%8\u0002s \u0018mg";
        objectArray[28] = "\u001eU\u0004;\u0000+AWD?pwD.E%\u0001,N\u001eJ?\u0010q";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "kagB516$-BX,9c7\u00184\u001em%lA`I=o%Oh0){n\u0001X";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NoMineAnimation.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                NoMineAnimation.f[n] = clazz = Class.forName(g[n]);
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
        Field field = NoMineAnimation.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NoMineAnimation.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = NoMineAnimation.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = NoMineAnimation.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NoMineAnimation.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NoMineAnimation.o(clazz3, string2, clazz2)) != null) {
                    NoMineAnimation.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NoMineAnimation.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NoMineAnimation.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NoMineAnimation.D(1140582513171554L, 0L);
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
        Method method = NoMineAnimation.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NoMineAnimation.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = NoMineAnimation.C(l, l2);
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
                clazz3 = NoMineAnimation.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NoMineAnimation.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NoMineAnimation.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        NoMineAnimation.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NoMineAnimation.D(1140582513171554L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NoMineAnimation.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NoMineAnimation.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NoMineAnimation.D(1140582513171554L, 0L);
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
            if (c == '\u00d6' || c == 'a' || c == '\u00d4' || c == 'q') {
                field = NoMineAnimation.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NoMineAnimation.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NoMineAnimation.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NoMineAnimation" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NoMineAnimation.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoMineAnimation.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


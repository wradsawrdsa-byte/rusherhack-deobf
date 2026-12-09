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
import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.impl.Rusherhack$102;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$261;
import org.rusherhack.client.impl.ExtraChest;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$114
extends Rusherhack$102 {
    public final /* synthetic */ ExtraChest field198;
    private static final long a = RusherhackImpl47.a(-4481245993349508852L, 5945613656500949973L, MethodHandles.lookup().lookupClass()).a(175973983622741L);
    private static final long c;
    private static final Object[] f;
    private static final String[] g;

    private /* synthetic */ Boolean lambda$tick$0(class_1703 object, Integer n, class_1799 class_17992) {
        int n2;
        block12: {
            long l;
            block13: {
                int n3;
                block10: {
                    block11: {
                        l = a ^ 0x39035BEBA67AL;
                        n3 = RusherhackImpl33.field192();
                        Rusherhack$114 c_A6B25B = object2;
                        Object object2 = object;
                        object = c_A6B25B;
                        try {
                            try {
                                Object object3 = object;
                                n2 = ((Rusherhack$102)object3).field427.ticksPassed((Integer)((Rusherhack$114)object3).field198.decode11.getValue());
                                if (n3 != 0) break block10;
                                if (n2 == 0) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$114.a(class_1512);
                            }
                            return (4 ^ 5) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$114.a(class_1513);
                        }
                    }
                    n2 = object.deserialize(class_17992);
                }
                try {
                    try {
                        if (n3 != 0) break block12;
                        if (n2 == 0) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$114.a(class_1514);
                    }
                    return 5 >> 3;
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$114.a(class_1515);
                }
            }
            Rusherhack$114.b("\u00ed", (Object)Globals.mc.field_1761, (int)((class_1703)object2).field_7763, (int)n, (int)(3 & 4), (Object)((Object)class_1713.field_7790), (Object)Rusherhack$114.b("g", (Object)Globals.mc, (long)9175786047259580754L, (long)l), (long)9176808478478301333L, (long)l);
            Rusherhack$114.b("\u00ed", (Object)Globals.mc.field_1761, (int)((class_1703)object2).field_7763, (int)((int)c), (int)(3 & 4), (Object)((Object)class_1713.field_7790), (Object)Rusherhack$114.b("g", (Object)Globals.mc, (long)9175786047259580754L, (long)l), (long)9176808478478301333L, (long)l);
            n2 = 2 & 5;
            ((Rusherhack$102)object).field427.reset();
        }
        return n2 != 0;
    }

    public Rusherhack$114(ExtraChest eventListener) {
        super((ExtraChest)eventListener2, Rusherhack$261.DROP, ((ExtraChest)c_A6B25B).method47, ((ExtraChest)c_A6B25B).invoke23, ((ExtraChest)c_A6B25B).field296, ((ExtraChest)c_A6B25B).decode11);
        long l = a ^ 0x5D588A069C70L;
        Rusherhack$114 c_A6B25B = eventListener2;
        EventListener eventListener2 = eventListener;
        eventListener = c_A6B25B;
        ((Rusherhack$114)eventListener).field198 = eventListener2;
        EventListener eventListener3 = eventListener2;
        EventListener eventListener4 = eventListener2;
    }

    @Override
    public void field539(class_1703 object) {
        Object object2;
        block5: {
            block6: {
                long l = a ^ 0x756DC7532F79L;
                int n = RusherhackImpl33.field192();
                Rusherhack$114 c_A6B25B = object3;
                Object object3 = object;
                object = c_A6B25B;
                try {
                    try {
                        object2 = object3;
                        if (n != 0) break block5;
                        if (ContainerUtils.isContainerEmpty((class_1703)object2)) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$114.a(class_1512);
                    }
                    ((Rusherhack$114)object).field198.field339 = Rusherhack$261.OFF;
                    return;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$114.a(class_1513);
                }
            }
            object2 = object3;
        }
        ContainerUtils.loopContainer((class_1703)object2, (BiFunction<Integer, class_1799, Boolean>)((Object)((class_1703)((Object)((BiFunction<Integer, class_1799, Boolean>)(arg_0, arg_1) -> ((Rusherhack$114)object).lambda$tick$0((class_1703)object3, arg_0, arg_1))))));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        f = new Object[52];
        g = new String[52];
        Rusherhack$114.b();
        long l = a ^ 0x1F130E3C9F1EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5019329767946946532L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 45;
            case 1 -> 15;
            case 2 -> 28;
            case 3 -> 21;
            case 4 -> 1;
            case 5 -> 31;
            case 6 -> 30;
            case 7 -> 42;
            case 8 -> 4;
            case 9 -> 61;
            case 10 -> 38;
            case 11 -> 44;
            case 12 -> 27;
            case 13 -> 51;
            case 14 -> 20;
            case 15 -> 55;
            case 16 -> 9;
            case 17 -> 0;
            case 18 -> 12;
            case 19 -> 11;
            case 20 -> 25;
            case 21 -> 3;
            case 22 -> 17;
            case 23 -> 13;
            case 24 -> 56;
            case 25 -> 16;
            case 26 -> 10;
            case 27 -> 18;
            case 28 -> 37;
            case 29 -> 22;
            case 30 -> 41;
            case 31 -> 19;
            case 32 -> 43;
            case 33 -> 63;
            case 34 -> 5;
            case 35 -> 48;
            case 36 -> 49;
            case 37 -> 26;
            case 38 -> 53;
            case 39 -> 8;
            case 40 -> 52;
            case 41 -> 7;
            case 42 -> 62;
            case 43 -> 35;
            case 44 -> 60;
            case 45 -> 33;
            case 46 -> 2;
            case 47 -> 36;
            case 48 -> 32;
            case 49 -> 24;
            case 50 -> 29;
            case 51 -> 34;
            case 52 -> 54;
            case 53 -> 47;
            case 54 -> 50;
            case 55 -> 46;
            case 56 -> 39;
            case 57 -> 14;
            case 58 -> 23;
            case 59 -> 58;
            case 60 -> 6;
            case 61 -> 57;
            case 62 -> 59;
            default -> 40;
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
        Rusherhack$114.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u000f2L;e*\u0013(Ng\u007f>\u0003+\u0005v{6\u0005._;~2\u0010,\u0005\u00c4";
        objectArray[1] = "'\t\u0002\u0013j&;\u0013\u0000Op2+\u0010K^w!-U\u0010Iq?;U1Tu6:";
        objectArray[2] = "\u0014'vi=\u0012\u0014'a51\u001d\u000ela+1\b\t\u001d3piB";
        objectArray[3] = Boolean.TYPE;
        Rusherhack$114.g[3] = "java/lang/Boolean";
        objectArray[4] = Integer.TYPE;
        Rusherhack$114.g[4] = "java/lang/Integer";
        objectArray[5] = "a\u0000\u00034U!a\u0000\u0014hY.{K\u0014vY;|:F-\b{";
        objectArray[6] = "g]o5Dlg]xiHc}\u0016xwHvzg(*\u0019";
        objectArray[7] = "5`\u0014\n(g5`\u0003V$h/+\u0003H$}(ZW\u0010s";
        objectArray[8] = "\u0007\u0017~0-2\u001b\r|l7&\u000b\u000e7}05\rKj{+3\u0001\u000b~0\f\"\u001c\u0011pp8";
        objectArray[9] = "\u001f\u0003,2i&\u0014\f=}\b(\u001f\u00079'";
        objectArray[10] = "_c\u0018IFJTl\t\u0006*IZn\u000bI\u0006";
        objectArray[11] = "b. $E\"~4\"x_6n7ii[>h23$^:}0i\u00e5";
        objectArray[12] = "\u000fL2\t\u0012\u0013\u000fL%U\u001e\u001c\u0015\u0007%K\u001e\t\u0012vw\u0012N";
        objectArray[13] = "\u00166\u001e$O+\n,\u001cxU?\u001a/WiQ7\u001c*\r$T3\t(W\u0376";
        objectArray[14] = "\f4\u001aJ\u000bs\u0010.\u0018\u0016\u0011g\u0000-S\u0007\u0015o\u0006(\tJ\u0010k\u0013*S\u04e5";
        objectArray[15] = "\u0007\u0018\u0010cbc\u001b\u0002\u0012?xw\u000b\u0001Y.\u007fd\rD\u0004(db\u0001\u0004\u0010c^c\u0005\b\u0012?Cs\u001c\u001e\u001e#w";
        objectArray[16] = "]~\u001dA\u0012']~\n\u001d\u001e(G5\n\u0003\u001e=@D_\\I";
        objectArray[17] = "o\u000ezo\u0005Sd\u0001k bQq\nkkY";
        objectArray[18] = "\u0014\u0001z\u0002|\u0007\u0014\u0001m^p\b\u000eJm@p\u001d\t;?\u001b ]";
        objectArray[19] = "\\\u000eLcl~\\\u000e[?`qFE[!`dA4\t{4 ";
        objectArray[20] = Void.TYPE;
        Rusherhack$114.g[20] = "java/lang/Void";
        objectArray[21] = "Ep^tG\u001aYj\\(]\u000eIi\u00179Y\u0006OlMtT\u001fC,~6Z\rKnJ";
        objectArray[22] = "$<\u0002+}\u001e8&\u0000wg\n(%Kfc\u0002. \u0011+f\u0006;\"K\u0229";
        objectArray[23] = "[OpJE\"GUr\u0016_6WV9\u0007[>QScJV']\u0013b\u0010^;G\u0013T\u000bY#UTy\u0001E\u0002@T{\u0017";
        objectArray[24] = "\u001c(\u0019U\u0019\u001a\u0002 \u0003\u001aQ\u001a\u0018*\u001b]X\u0001X\u000b\u0006rB\u0001\u0015=\u0006[Y";
        objectArray[25] = "e\u0013QVD_y\tS\n^Ki\n\u0018\u001bYXoOE\u001dB^c\u000fQVzCy\u0015e\u001dB^c\u000fQ";
        objectArray[26] = ":Td-h]&NfqrI6M-`uZ0\bpfn\\<Hd-_F KPfn\\<Hd";
        objectArray[27] = "\u0019\ni1?\u0012\u0018\b\u0010\u0401\\\u0002AOu22\u0010DU";
        objectArray[28] = "ZuY\u001e\u0014 [w \u043ewy\u0014~B\u001b\u001aq\r~B M8\\~\u0011F\n?\u001ew ";
        objectArray[29] = "sG_0UqpE\b:1')W\u0001ffvw\u0004^\n\nt&\u0006\u0004dJ#tJ";
        objectArray[30] = "+\u0019?mx\u0006aQ\"i\u0018\u0315\u001a\u0006<:$Rp\u000f?8\u007f";
        objectArray[31] = "J?\u0010I]_\u001fw_D=\n\u0017*KTj]I}\u00138\u0000^\u00175\u0013@F_\u0012?";
        objectArray[32] = "\u0014\t/\rutNG'\n\u0019jD\u0007\u001bZ}xD{{K`f\u0018\n\"Vpf)";
        objectArray[33] = "al>#JF0d18w\u01a6P5h(K\u0017>u?z\u0007v";
        objectArray[34] = "\u007f\u001c:\u001bcE5T'\u001f\u0003\u04d9N\u0004>\fxU)Vc\u0016x";
        objectArray[35] = "9\u001a\\]Y\u0007lR\u0013P9Rd\u000f\u0007@n\u0005:\\Z,S]d[\u0012L\\X5\u0018";
        objectArray[36] = "^y42U#\u000fr('4&V%\"\u0000S$M+;-Y81y'q\u000e&\tz%&\u0004B^857[xW0>44.O%0;U)^(#K";
        objectArray[37] = "H\u001aI]\"m\u001fB\u001f@\u001djEWxEyvN+\u001d\u0011s7BE]F!{#";
        objectArray[38] = "9D/6\u001d<hO3#|<-4&)\u000047\u0019,518.\u00030OG lE%wD\";OAu\u0004egN'2\u0003'n\u007f";
        objectArray[39] = "\u001e!#}?[\f$9\u0018xX\u0015* \u0018nK\t-,yiZ\u0004>\\";
        objectArray[40] = "-!X>\u007fy?$B[>v6$\\\u0003+l&*K[y*3{F59}a7'a:/lvA&=meG";
        objectArray[41] = "\n\u0013\\\u0001$1\u0004\u0001^\u0001\u0018q\\\u0017@\u001d_a5IEH)>S\u000eB\n \u000f\n\u0013\\\u0001$1\u0004\u0001^\u0001\u0018";
        objectArray[42] = "a3>t-T+{#pM\u024bP\"!a!C1$6av";
        objectArray[43] = "X[\u0011Ms\u0006\u0018\tN\u0013\u0014UhT\u000e\t\u007f\r\b\u001e\u0000\n-<X\u001a\r\u001f%\\\u0012\u0014\u000eM\u0014";
        objectArray[44] = "c$!35Euw(!RMnp&/\u0005\u001c0,zC>\u001alm%%(Ie\u007f";
        objectArray[45] = "+\nh%rG\"\tj~Ja\u001f,\f\u0019$LyWls-O{\f";
        objectArray[46] = "7?L,sW8:\u001do\u0002R0\"Mrn`go\u0015+\u0002\f`0\u0011tlL7b]\u00159\n3bL{y]a.-.?Ya?Cnh\u000b-^A,aG:8W\u007fhU]2Bt>H`3Jlr71 J\u007frV61Gl\u0002";
        objectArray[47] = "sb]zL\u001fza_!t2SMa(\u0015I!;\u000b!\u0016Kz";
        objectArray[48] = "N\u0018\u00040!w\u0004P\u00194A\u0448\u007f\b\u00005p'FPZ:0";
        objectArray[49] = "|D'\u0006\u0007\u0004cQ)\u000e}\u000ez5y\fB\u001aq\u000e,D\r\u0017";
        objectArray[50] = "\u001ec\u0007w\u001ebT+\u001as~\u0151/r\u0018b\u0012uNt\u000fbE";
        Object[] objectArray2 = objectArray;
        objectArray[51] = "y\u0002 ~\u0010\n9P\u007f w\u01d9I\f0%\u001cP%Fx8\u0018";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$114.e(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$114.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$114.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$114.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$114.e(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$114.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$114.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$114.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$114.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$114.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$114.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$114.f(681969094061276L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$114.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$114.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$114.e(l, l2);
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
                clazz3 = Rusherhack$114.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$114.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$114.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$114.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$114.f(681969094061276L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$114.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$114.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$114.f(681969094061276L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'g' || c == 'y' || c == 'k' || c == 'T') {
                field = Rusherhack$114.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$114.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$114.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$114" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$114.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
}


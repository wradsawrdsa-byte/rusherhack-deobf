/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2IntMap
 *  it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap
 */
package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_2663;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class GlobalsImpl
implements Globals {
    public static final GlobalsImpl field628;
    private final Int2IntMap field568;
    private static final long a;
    private static final long b;
    private static final Object[] c;
    private static final String[] d;

    @Subscribe(priority=1000)
    private void string75(EventEntity$Remove object) {
        long l = a ^ 0x35CF3B814101L;
        GlobalsImpl c_05A203 = object2;
        Object object2 = object;
        object = c_05A203;
        ((GlobalsImpl)object).field568.remove(((EventEntity)object2).getEntity().method_5628());
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(6724085470375077587L, 2153551942325897322L, MethodHandles.lookup().lookupClass()).a(6129585678242L);
        c = new Object[40];
        d = new String[40];
        GlobalsImpl.b();
        long l = a ^ 0x563ABA167C5FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -9221476919518039749L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                field628 = new GlobalsImpl();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public GlobalsImpl() {
        GlobalsImpl c_05A203 = this;
        c_05A203.field568 = new Int2IntOpenHashMap();
    }

    public int string15(class_1297 object) {
        long l = a ^ 0x511955893276L;
        GlobalsImpl c_05A203 = object2;
        Object object2 = object;
        object = c_05A203;
        return ((GlobalsImpl)object).field568.getOrDefault(((class_1297)object2).method_5628(), 3 >> 2);
    }

    @Subscribe(priority=1000)
    private void string136(EventImpl10 object) {
        long l = a ^ 0x540BE973EC89L;
        GlobalsImpl c_05A203 = object2;
        Object object2 = object;
        object = c_05A203;
        ((GlobalsImpl)object).field568.put(((EventImpl10)object2).field263(), ((GlobalsImpl)object).string15(((EventImpl10)object2).field23()) + (5 >> 2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=1000)
    private void string113(EventPacket$Receive object) {
        block13: {
            Object object2;
            Object object3;
            block15: {
                Object object4;
                Object object5;
                int n;
                block14: {
                    Object object6;
                    block12: {
                        long l = a ^ 0x598C7A9173C2L;
                        n = GlobalsImpl11.invoke132();
                        GlobalsImpl c_05A203 = object3;
                        object3 = object;
                        object = c_05A203;
                        object6 = object5 = ((EventPacket)object3).getPacket();
                        try {
                            try {
                                if (n != 0) break block12;
                                if (!(object6 instanceof class_2663)) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw GlobalsImpl.a(class_1512);
                            }
                            object6 = object5;
                        }
                        catch (class_151 class_1513) {
                            throw GlobalsImpl.a(class_1513);
                        }
                    }
                    object4 = object3 = (class_2663)object6;
                    try {
                        try {
                            if (n != 0) break block14;
                            if (((class_2663)object4).method_11470() != (int)b) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw GlobalsImpl.a(class_1514);
                        }
                        object4 = object3;
                    }
                    catch (class_151 class_1515) {
                        throw GlobalsImpl.a(class_1515);
                    }
                }
                object2 = object5 = ((class_2663)object4).method_11469(Globals.mc.field_1687);
                try {
                    try {
                        if (n != 0) break block15;
                        if (!(object2 instanceof class_1657)) break block13;
                    }
                    catch (class_151 class_1516) {
                        throw GlobalsImpl.a(class_1516);
                    }
                    object2 = object5;
                }
                catch (class_151 class_1517) {
                    throw GlobalsImpl.a(class_1517);
                }
            }
            object3 = (class_1657)object2;
            RusherhackImpl49.invoke132.post(new EventImpl10((class_1657)object3));
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 40;
            case 1 -> 21;
            case 2 -> 58;
            case 3 -> 15;
            case 4 -> 20;
            case 5 -> 4;
            case 6 -> 45;
            case 7 -> 0;
            case 8 -> 27;
            case 9 -> 29;
            case 10 -> 31;
            case 11 -> 12;
            case 12 -> 1;
            case 13 -> 38;
            case 14 -> 33;
            case 15 -> 63;
            case 16 -> 9;
            case 17 -> 48;
            case 18 -> 18;
            case 19 -> 47;
            case 20 -> 11;
            case 21 -> 43;
            case 22 -> 49;
            case 23 -> 42;
            case 24 -> 3;
            case 25 -> 53;
            case 26 -> 55;
            case 27 -> 2;
            case 28 -> 13;
            case 29 -> 46;
            case 30 -> 22;
            case 31 -> 30;
            case 32 -> 25;
            case 33 -> 62;
            case 34 -> 50;
            case 35 -> 6;
            case 36 -> 52;
            case 37 -> 26;
            case 38 -> 28;
            case 39 -> 56;
            case 40 -> 60;
            case 41 -> 5;
            case 42 -> 35;
            case 43 -> 34;
            case 44 -> 8;
            case 45 -> 37;
            case 46 -> 23;
            case 47 -> 19;
            case 48 -> 44;
            case 49 -> 36;
            case 50 -> 17;
            case 51 -> 41;
            case 52 -> 61;
            case 53 -> 54;
            case 54 -> 32;
            case 55 -> 59;
            case 56 -> 51;
            case 57 -> 57;
            case 58 -> 10;
            case 59 -> 16;
            case 60 -> 7;
            case 61 -> 24;
            case 62 -> 39;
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
        GlobalsImpl.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "x ?TX\u000ed:=\bB\u001at9v\u0019F\u0012r<,T\u046c";
        objectArray[1] = Integer.TYPE;
        GlobalsImpl.d[1] = "java/lang/Integer";
        objectArray[2] = "\u0016RLJ2\u0014\nHN\u0016(\u0000\u001aK\u0005\u0007/\u0013\u001c\u000eN\u0012%\u000f\r\u000en\u0012%\u000f\rb^\u0017";
        objectArray[3] = "p\u0000!q;1l\u001a#-!%|\u0019h<&6z\\#),*k\\2&9!170:'0";
        objectArray[4] = Void.TYPE;
        GlobalsImpl.d[4] = "java/lang/Void";
        objectArray[5] = ",nS4]D0tQhGP w\u001ayCX&r@4NA*2QlJ_7o\u001atJE4sFq\u0001t5yZn\u007fP wQn";
        objectArray[6] = "R\u0013Z\u0002x8R\u0013M^t7HXM@t\"O)\u001c\u0019,g";
        objectArray[7] = "sZ\u0011?a\u000esZ\u0006cm\u0001i\u0011\u0006}m\u0014n`V <";
        objectArray[8] = "SS\u001bm(3SS\f1$<I\u0018\f/$)NiYp}";
        objectArray[9] = "!\u0019wx}/!\u0019`$q ;R`:q5<#1`&u";
        objectArray[10] = Byte.TYPE;
        GlobalsImpl.d[10] = "java/lang/Byte";
        objectArray[11] = "s\u000b3\u007f\u00182o\u00111#\u0002&\u007f\u0012z2\u0006.y\u0017 \u007f\u0278";
        objectArray[12] = "5=j3L\u00145=}o@\u001b/v}q@\u000e(\u0007/(\u0010";
        objectArray[13] = "\u0005\u000f\u0000u\u0004t\u0019\u0015\u0002)\u001e`\t\u0016I8\u001ah\u000f\u0013\u0013u\u0017q\u0003S 7\u0019c\u000b\u0011\u0014";
        objectArray[14] = "s680\u0018Uo,:l\u0002A\u007f/q}\u0006Iy*+0\u0435";
        objectArray[15] = "\u0019fENsT\u0019fR\u0012\u007f[\u0003-R\f\u007fN\u0004\\\u0000Y-\n";
        objectArray[16] = "?\u001e)Q%(?\u001e>\r)'%U>\u0013)2\"$lMqv";
        objectArray[17] = "\u00179\u0004d\u007f:\u0013$\u0004ub:P+Kbe&\n$F?x=\n>\u0004X\u007f'L\u0004De\\2\u000e";
        objectArray[18] = "\\\u00168>V8@\f:bL,P\u000fqsH$V\n+>M C\bquR(]\u0010,>C,^\u0001q\u012e";
        objectArray[19] = "F\u0002*\u001dc\u0013F\u0002=Ao\u001c\\I=_o\t[8o\u0005;M";
        objectArray[20] = "$${\u001fjJ8>yCp^(=2RtV.8h\u001fyO\"xyG}Q?%2FwM'22tnZ%\"Y_lV?/";
        objectArray[21] = "b_UNj<iPD\u0001\u000b2b[@[";
        objectArray[22] = "\u0010s\u0006\u0006DYEm\f\t9\u04c9/\u007fNFKB\u0015~\u0011M\u0003";
        objectArray[23] = "\u001d`\u0017o(\u000fJsHS\u055ftC2\u000f=\"\u001b\u001emM2\u0019";
        objectArray[24] = "uY:\u001dTw/S2\u0019kk+F6&Q-.\u00027@\u0007)(\u0004J\u001d\u0004w6\u0007t\u001e\u001bs-=";
        objectArray[25] = ":\u000f\t\u0015\u0019ZoR\u001f\rpJ:N#\b\fD+Cn\u0004@Tn\u0002\u0015\u0002N\u001c<2";
        objectArray[26] = "nQa0\rxj_5n`\u0259\u0005\u001acq\u000e!jG<3\u0001\u001a";
        objectArray[27] = "c\u0001\u000bftc([\u0013p\u000bp5\u001f4i`|5\u001fl<v'3\u000e\u0014\u007fvg`c";
        objectArray[28] = "iX-d\bBh\u0007&,r\u0000\u007f\u0014\u001c/N\u0005lSsr\u0011Gch%*\u000f\u00169\u0007xuM\u0019\u0002Q k\u001cCm\f\u007f)\u0013x";
        objectArray[29] = "PS\u0003e=\u0014\u001f\u000fCeB\u001a\f\u000f\u001f1\u0015MSRD]\u007f\fP\u001aD3#JV\u001e";
        objectArray[30] = "e\rh[.90\u0013bTS\u0173Z\u0000 [jh!\u0006.\u00138XcVmDh7>\t/KS";
        objectArray[31] = "Ky$$KqMn!)w/\u0018h<\"\u001b\u001dL-`zOJJw\"+\b.\u001ao.(w";
        objectArray[32] = "#r<$\u0005R'|hzh\u00fcHlm%\u0013\u0000xg\u007f(\u00110";
        objectArray[33] = "I8 z\u0002K\u001c&*u\u007fCvo&6\u0005TH 1z\u001a*F!eq\u0001\u0014\t6)n\u007f";
        objectArray[34] = "\u0010k#3\u001dNAe8\"`BJ\u0006yb\u0018\u001f^f6>X\u001f";
        objectArray[35] = "v\f$\u001a\nnwS/Rp.pYr\u0016\u001dT$\u0000h\u0006K;y_*\tpm!A{S\u001f0~\u0003th";
        objectArray[36] = "C+}O\u0011UL !] \u0569*)\u007fQ\u001b\u0010NsuY\u001f";
        objectArray[37] = "L\u001c1*/cJ\u000b4'\u0013=\u001f\r),\u007f\u000fKHuu\"X\u001b\u0000$!t&\u0003\n 0\u00132B\u0000p{h4LH\"K";
        objectArray[38] = "\u00109ZT~S\u0011fQ\u001c\u0004\u0006\u0016u,\\H\u0004\u0015`\u0016BxiB5\u0016H?\u0006\u001fjTG\u0004PGt\u0005\u001dk\r\u00186\n&=U\u0006gPI`\nDhk";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "\"R\u0012_s1$\\Z\rC/%\u001e\u0003\u0001/\u001du\\YVCst\u001f\r],.+]\u0002f";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl.c[n] = clazz = Class.forName(d[n]);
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
        Field field = GlobalsImpl.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl.f(1536802820684158L, 0L);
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
        Method method = GlobalsImpl.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = GlobalsImpl.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl.f(1536802820684158L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl.f(1536802820684158L, 0L);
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
            if (c == '\u00ba' || c == 's' || c == '\u00f0' || c == '\u00da') {
                field = GlobalsImpl.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? lookup.findGetter(clazz, string2, clazz2) : (c == 's' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'U' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GlobalsImpl.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


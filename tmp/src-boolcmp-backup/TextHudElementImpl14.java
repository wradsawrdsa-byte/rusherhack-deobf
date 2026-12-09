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
import net.minecraft.class_1959;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl14
extends TextHudElement {
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    @Override
    public String getText() {
        boolean bl;
        Object object;
        long l;
        block5: {
            block6: {
                l = e ^ 0x440A61A9525EL;
                TextHudElementImpl14 c_BA48D5 = object;
                long unused0 = 0x6CB79B12FADB7136L ^ l;
                object = "Clear";
                String[] stringArray = ListHudElementImpl.field419();
                try {
                    bl = WorldUtils.isThundering();
                    if (stringArray != null) break block5;
                    if (!bl) break block6;
                }
                catch (class_151 class_1512) {
                    throw TextHudElementImpl14.b(class_1512);
                }
                long unused1 = 0x395A78B31386C76BL ^ l;
                object = "Thundering";
                return "Thundering";
            }
            bl = WorldUtils.isRaining();
        }
        if (bl) {
            String string;
            block8: {
                block7: {
                    CallSite callSite = TextHudElementImpl14.e("M", (Object)TextHudElementImpl14.e("G", (Object)Globals.mc, (long)-5299796223498434329L, (long)l), (long)-5299898350667269228L, (long)l);
                    try {
                        if (TextHudElementImpl14.e("M", (Object)((class_1959)TextHudElementImpl14.e("M", (Object)TextHudElementImpl14.e("G", (Object)Globals.mc, (long)-5300598492388098156L, (long)l), (Object)callSite, (long)-5300551716336730889L, (long)l).comp_349()), (Object)callSite, (int)TextHudElementImpl14.e("M", (Object)TextHudElementImpl14.e("G", (Object)Globals.mc, (long)-5300598492388098156L, (long)l), (long)-5300433702226479855L, (long)l), (long)-5299860036393791678L, (long)l) == false) break block7;
                        long unused2 = 0x7FE01336DD2478C6L ^ l;
                        string = "Raining";
                        break block8;
                    }
                    catch (class_151 class_1513) {
                        throw TextHudElementImpl14.b(class_1513);
                    }
                }
                long unused3 = 0x673BB4E80FD49718L ^ l;
                string = "Snowing";
            }
            object = string;
        }
        return object;
    }

    public TextHudElementImpl14() {
        super("Weather");
        long l = e ^ 0x6FD9210A3E51L;
        long unused0 = 0x46F4CEE9091A1F8AL ^ l;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4F2E;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl14", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            TextHudElementImpl14.o[n2] = TextHudElementImpl14.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl14.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 11;
            case 1 -> 21;
            case 2 -> 32;
            case 3 -> 58;
            case 4 -> 10;
            case 5 -> 56;
            case 6 -> 51;
            case 7 -> 1;
            case 8 -> 44;
            case 9 -> 5;
            case 10 -> 27;
            case 11 -> 37;
            case 12 -> 39;
            case 13 -> 45;
            case 14 -> 24;
            case 15 -> 41;
            case 16 -> 3;
            case 17 -> 20;
            case 18 -> 49;
            case 19 -> 8;
            case 20 -> 12;
            case 21 -> 40;
            case 22 -> 31;
            case 23 -> 33;
            case 24 -> 15;
            case 25 -> 50;
            case 26 -> 16;
            case 27 -> 19;
            case 28 -> 17;
            case 29 -> 22;
            case 30 -> 23;
            case 31 -> 52;
            case 32 -> 63;
            case 33 -> 18;
            case 34 -> 29;
            case 35 -> 34;
            case 36 -> 38;
            case 37 -> 9;
            case 38 -> 43;
            case 39 -> 60;
            case 40 -> 47;
            case 41 -> 42;
            case 42 -> 36;
            case 43 -> 46;
            case 44 -> 54;
            case 45 -> 61;
            case 46 -> 26;
            case 47 -> 6;
            case 48 -> 13;
            case 49 -> 25;
            case 50 -> 53;
            case 51 -> 2;
            case 52 -> 7;
            case 53 -> 0;
            case 54 -> 62;
            case 55 -> 4;
            case 56 -> 48;
            case 57 -> 30;
            case 58 -> 55;
            case 59 -> 59;
            case 60 -> 35;
            case 61 -> 14;
            case 62 -> 28;
            default -> 57;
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
        TextHudElementImpl14.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "\u001e2A\u001fKx\u001e2VCGw\u0004yV]Gb\u0003\b\u0003\t\u001e!";
        objectArray[1] = "\u0018[`\u0012jO\u0013Tq]\u000bA\u0018_u\u0007";
        objectArray[2] = "\\\u0012{OR;\\\u0012l\u0013^4FYl\r^!A(8U\t";
        objectArray[3] = "\u0018j\b|#x\u0018j\u001f /w\u0002!\u001f>/b\u0005PNa})";
        objectArray[4] = "\u007f|4'(6\u007f|#{$9e7#e$,bFq0pf";
        objectArray[5] = Integer.TYPE;
        TextHudElementImpl14.u[5] = "java/lang/Integer";
        objectArray[6] = Boolean.TYPE;
        TextHudElementImpl14.u[6] = "java/lang/Boolean";
        objectArray[7] = "]bfS\u001fP]bq\u000f\u0013_G)q\u0011\u0013J@X!LB";
        objectArray[8] = "}ujZS\u0003aoh\u0006I\u0017ql#\u0017M\u001fwiyZ@\u0006{)x\u0000H\u001aa)Z\u001bS\u001avRy\u001dM\u0005";
        objectArray[9] = "\u0000U\u0001 \u001f\u001f\u001cO\u0003|\u0005\u000b\fLHm\u0001\u0003\nI\u0012 \f\u001a\u0006\t\u0013gC\u001d\u0006I\u0002a\u001aD8N\bj\u0002\u001d9N\u0003y%\u000b\u0001C\nk\u001f(\u000eT\u0003";
        objectArray[10] = "\u001b5\n\u0015m\u000e\u0010:\u001bZ\u0010\u0016\u0003=\u0012\u0013";
        objectArray[11] = "8\u0019_\u001epD$\u0003]BjP4\u0000\u0016SmC2EMDk]$EnUpB>\u0004V";
        objectArray[12] = "{V^\u0017\u001c9{VIK\u00106a\u001dIU\u0010#fl\u001c\nI";
        objectArray[13] = "L1QC>!P+S\u001f$5@(\u0018\u000e =F-BC%9S/\u0018\u04b3";
        objectArray[14] = "!\u0002~\b]@T\"u\u0007L\u000f):f\u0000EFA";
        objectArray[15] = " \u001f\trE\u0000<\u0005\u000b._\u0014,\u0006@?[\u001c*\u0003\u001arV\u0005&C)0X\u0017.\u0001\u001d";
        objectArray[16] = "^\u0011\u001ct'\u0012B\u000b\u001e(=\u0006R\bU99\u000eT\r\u000ft<\nA\u000fU\u018a";
        objectArray[17] = "o>+\u000b>4o><W2;uu<I2.r\u0004n\u0010b";
        objectArray[18] = "\u0018W&_EPN\u0002(>L\nMFN\u0005\u001b\\(\u0007'\u0003\\R\u0010\u0006(PNm";
        objectArray[19] = "l\u000e@\t\u0017Jh\u000e\u0001NjD8\u001d\u0011\u0011\u0006vo]LOW!o\u0002\u0015N[Z6\u0002\u0010Jj";
        objectArray[20] = "\u0004\u001d^lMbRQ\u0014z7lR_\u0004r[^\u0004\u0012U/\b\t\u0005@\u0000-\u0006r\\@\u0005)72YJ\u000evI9X^X\u0015\u000bu\u0000L\u001c,\ro@\u001dd";
        objectArray[21] = "*\u00079(\u0006wg\u0001<fycv\b7{.4(_o\u0017@b&\u001a.|Dbg]";
        objectArray[22] = "D1N(?\u001a\u0014-\u001do[\u0010\u0002\rNs=\u0010\u001f8'.'N\u0016/\u001e(=\u000eGW";
        objectArray[23] = "O\u0005Q[}X\u001f\u0015Y\u0017\u0001\u0012q[\fO8\\\u0010\u0014UXj>N\u0001\u0000\u001fc_\u0001X\u0017M\u0001";
        objectArray[24] = "-\u000fr\u000e\u001c-e\u0004|\u0000 c\u001d\u0001f\u0000\u0019-|N?\u0017KO\"[jPB.m\u0002}\u0002 ";
        objectArray[25] = "R\\lW\u000b9\u001fZi\u0019t-\u000eSb\u0004#zQ\u000e9hD&\u000eU9\u0014N,\f\u0007";
        objectArray[26] = "\u0019\u0000N\u0016P'\u0013\nLDo>D\u0019O\u001a\u0003\f\u0013^\u0010@T[\u0013\u0006KE^ J\u0006NAok@ZN\u001fR=\u0015T/";
        objectArray[27] = "t\u0005:=\u000f\u0003}D:\u007ft\u0383EVe}\u000b\u0003}B x\u001e|";
        objectArray[28] = "B{o\ry[Hqm_FB\u001fbn\u0001*pB 7[F\u001c\u0014wd\u00058\u0017\u0015c2f";
        objectArray[29] = "n4u\u007f\u0011.\u007fm{8(plQ8\"B*x+u$Gd";
        objectArray[30] = "z%\u0012G\u000eU*9A\u0000j_<\u001f\u001b\u0000\fR*9\u001a\u001b\u0005>{?D\u0012\u0012\u0007}%\u0004Cj";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "?\u0005cjpn8Rc<KyU\u0002m'{a%Yxi&\u0013>\u0000ve9ce\u001588K";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl14.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl14.q[n] = clazz = Class.forName(u[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = TextHudElementImpl14.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl14.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl14.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl14.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl14.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl14.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl14.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl14.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl14.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl14.T(118939810114486L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = TextHudElementImpl14.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl14.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl14.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElementImpl14.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl14.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl14.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl14.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl14.T(118939810114486L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl14.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl14.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl14.T(118939810114486L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'G' || c == '\u00ed' || c == '\u00c6' || c == '\u00e1') {
                field = TextHudElementImpl14.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl14.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextHudElementImpl14.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl14.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl14.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
}


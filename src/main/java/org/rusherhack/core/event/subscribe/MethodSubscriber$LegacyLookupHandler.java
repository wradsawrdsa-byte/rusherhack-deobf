/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.subscribe;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.MethodSubscriber$LookupHandler;
import org.rusherhack.local.LocalAccess;

public final class MethodSubscriber$LegacyLookupHandler
extends MethodSubscriber$LookupHandler {
    private static final long a = RusherhackImpl47.a(5713081377249609756L, -2215880270715974802L, MethodHandles.lookup().lookupClass()).a(84354214173383L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    @Override
    public MethodHandles.Lookup lookup(Class<?> object) {
        MethodHandles.Lookup lookup;
        Object object2;
        long l = a ^ 0x6EFA8D4A74F4L;
        MethodSubscriber$LegacyLookupHandler methodSubscriber$LegacyLookupHandler = object3;
        Object object3 = object;
        object = methodSubscriber$LegacyLookupHandler;
        try {
            object2 = LocalAccess.invoke(MethodSubscriber$LegacyLookupHandler.d(-5175836627371964188L, l), null, MethodSubscriber$LegacyLookupHandler.b());
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        try {
            lookup = (MethodHandles.Lookup)LocalAccess.invoke(MethodSubscriber$LegacyLookupHandler.d(-5175806241611100300L, l), object2, MethodSubscriber$LegacyLookupHandler.a(object3));
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        object3 = lookup;
        Field field = MethodHandles.Lookup.class.getDeclaredField(ContextAction.$(b));
        Object object4 = object3;
        field.setAccessible((3 & 5) != 0);
        field.setInt(object4, -1);
        return object4;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[16];
        d = new String[16];
        MethodSubscriber$LegacyLookupHandler.a();
        long l = a ^ 0x7BC56400FC2BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal(" \u001d\u00e2?}\u00a6;\u00c6t<9\u007fQ\u00eb(\u00d8".getBytes("ISO-8859-1"));
                b = MethodSubscriber$LegacyLookupHandler.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static int a(long l, long l2) {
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
            case 0 -> 12;
            case 1 -> 2;
            case 2 -> 48;
            case 3 -> 25;
            case 4 -> 22;
            case 5 -> 44;
            case 6 -> 50;
            case 7 -> 18;
            case 8 -> 34;
            case 9 -> 53;
            case 10 -> 0;
            case 11 -> 56;
            case 12 -> 32;
            case 13 -> 15;
            case 14 -> 1;
            case 15 -> 37;
            case 16 -> 49;
            case 17 -> 31;
            case 18 -> 28;
            case 19 -> 10;
            case 20 -> 4;
            case 21 -> 33;
            case 22 -> 9;
            case 23 -> 42;
            case 24 -> 39;
            case 25 -> 14;
            case 26 -> 11;
            case 27 -> 8;
            case 28 -> 24;
            case 29 -> 35;
            case 30 -> 63;
            case 31 -> 21;
            case 32 -> 17;
            case 33 -> 23;
            case 34 -> 29;
            case 35 -> 43;
            case 36 -> 60;
            case 37 -> 62;
            case 38 -> 26;
            case 39 -> 46;
            case 40 -> 38;
            case 41 -> 55;
            case 42 -> 19;
            case 43 -> 47;
            case 44 -> 52;
            case 45 -> 7;
            case 46 -> 59;
            case 47 -> 3;
            case 48 -> 36;
            case 49 -> 16;
            case 50 -> 45;
            case 51 -> 30;
            case 52 -> 13;
            case 53 -> 57;
            case 54 -> 51;
            case 55 -> 61;
            case 56 -> 54;
            case 57 -> 40;
            case 58 -> 6;
            case 59 -> 20;
            case 60 -> 58;
            case 61 -> 41;
            case 62 -> 27;
            default -> 5;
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
        MethodSubscriber$LegacyLookupHandler.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "Dq\u0003'ktO~\u0012h7}H|\u0010%16hy\u0010*!";
        objectArray[1] = Boolean.TYPE;
        MethodSubscriber$LegacyLookupHandler.d[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        MethodSubscriber$LegacyLookupHandler.d[2] = "java/lang/Void";
        objectArray[3] = "$O\u0005[\u001fI8U\u0007\u0007\u0005](VL\u0016\u0001U.S\u0016[\fL\"\u0013\u0017\u001cCK\"S\u0006\u001a\u001a\u0012(R\f\u0001\bD?\u0013!\u001a\u0003H.E\u00164\u000eH\"R\f";
        objectArray[4] = ".>x\u0013\u007f$%1i\\\u0002<66`\u0015";
        objectArray[5] = "Z,D%'sQ#UjJsQ>A";
        objectArray[6] = "7ZnL\tg<U\u007f\u0003hi7^{Y";
        objectArray[7] = Integer.TYPE;
        MethodSubscriber$LegacyLookupHandler.d[7] = "java/lang/Integer";
        objectArray[8] = ".\u0019oR(6%\u0016~\u001do42\u0017rV(\u0017!\fq\\b\u0012%\u0016}_c)`4v\\m/4";
        objectArray[9] = "H\\.\u0000fzCS?O!xTR3\u0004f[GI0\u000e,^CS<\r-e";
        objectArray[10] = "S\u0012f\u000bA\u0000\tO~\b \b\u0005\u000eU\u001aK\u0003\u0001\bt\u001bn\u0006\u0005\u0016uw\u001bX\u0001N&\u001b\u001e[UC\u0019\u001eB]TJy\u0005\u001a\u0006h";
        objectArray[11] = "\u000fdp~\u001dq\u0014<+B^|\u001aG,>%-\u000f74r\u0015-\u0003m-B\u0018)]az?GcWmJ{D ]{1\"O+\u000f\u0006";
        objectArray[12] = "RX\u001e,-dI\u0000E\u0010niGsO{x\u007f@[Ntx\u0004@YFy{u\u000b\u0003\u001d\u0010,e\n\u0001Ykun\u0001S$";
        objectArray[13] = "?o\u000eg^/cc\u0019<%;\u0005dJk\u0019(iaI?\u0014\u0017>`\u001c>\u001a{;cH3%";
        objectArray[14] = "\u0003BO$/&XZ[bU\"X;\n>*?_\\Pc2<>\u0006H /9[]P4iC";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u001bZ\u001c}j(TVGxS*B]C:+N\u0018C^=)+C[J{S";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = MethodSubscriber$LegacyLookupHandler.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                MethodSubscriber$LegacyLookupHandler.c[n] = clazz = Class.forName(d[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = MethodSubscriber$LegacyLookupHandler.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = MethodSubscriber$LegacyLookupHandler.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = MethodSubscriber$LegacyLookupHandler.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = MethodSubscriber$LegacyLookupHandler.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MethodSubscriber$LegacyLookupHandler.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MethodSubscriber$LegacyLookupHandler.a(clazz3, string2, clazz2)) != null) {
                    MethodSubscriber$LegacyLookupHandler.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MethodSubscriber$LegacyLookupHandler.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MethodSubscriber$LegacyLookupHandler.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MethodSubscriber$LegacyLookupHandler.b(435224180859432L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = MethodSubscriber$LegacyLookupHandler.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = MethodSubscriber$LegacyLookupHandler.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = MethodSubscriber$LegacyLookupHandler.a(l, l2);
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
                clazz3 = MethodSubscriber$LegacyLookupHandler.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MethodSubscriber$LegacyLookupHandler.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MethodSubscriber$LegacyLookupHandler.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        MethodSubscriber$LegacyLookupHandler.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MethodSubscriber$LegacyLookupHandler.b(435224180859432L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MethodSubscriber$LegacyLookupHandler.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MethodSubscriber$LegacyLookupHandler.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MethodSubscriber$LegacyLookupHandler.b(435224180859432L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'o' || c == '\u00d6' || c == '\u00ca' || c == 's') {
                field = MethodSubscriber$LegacyLookupHandler.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = MethodSubscriber$LegacyLookupHandler.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'c' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MethodSubscriber$LegacyLookupHandler.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/event/subscribe/MethodSubscriber$LegacyLookupHandler" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static Object[] b() {
        return new Object[0];
    }

    private static Object[] a(Object object) {
        return new Object[]{object};
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(MethodSubscriber$LegacyLookupHandler.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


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
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ResizeableWindowImpl8;
import org.rusherhack.local.LocalAccess;

public final class ListItemContent$2
extends ListItemContent {
    private final int field418;
    private String field592;
    public final /* synthetic */ ResizeableWindowImpl8 E;
    private static boolean invoke98;
    private static final long c;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;

    public String field305() {
        long l = c ^ 0x110A7FE3F2ABL;
        return this.field592;
    }

    @Override
    public String getAsString(ListView$Column object) {
        ListView$Column listView$Column;
        Object object2;
        block8: {
            block9: {
                long l = c ^ 0x38EDBF8214FFL;
                boolean bl = ListItemContent$2.m();
                ListItemContent$2 c_360478 = object3;
                Object object3 = object;
                object = c_360478;
                try {
                    try {
                        object2 = object3;
                        listView$Column = ((ListItemContent$2)object).E.string55;
                        if (!bl) break block8;
                        if (object2 == listView$Column) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw ListItemContent$2.b(class_1512);
                    }
                    return ((ListItemContent$2)object).field305();
                }
                catch (class_151 class_1513) {
                    throw ListItemContent$2.b(class_1513);
                }
            }
            object2 = object3;
            listView$Column = ((ListItemContent$2)object).E.string10;
        }
        try {
            if (object2 == listView$Column) {
                return String.valueOf(((ListItemContent$2)object).field418);
            }
        }
        catch (class_151 class_1514) {
            throw ListItemContent$2.b(class_1514);
        }
        return null;
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListItemContent$2(ResizeableWindowImpl8 c_F0113D, Window window, ListView windowContent) {
        super(window, (ListView<?>)windowContent2);
        long l = c ^ 0x41A0EBAF864CL;
        ListItemContent$2 c_360478 = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = c_360478;
        ((ListItemContent$2)windowContent).E = c_F0113D;
        ((ListItemContent$2)windowContent).field418 = (int)(1990 + new Random().nextInt((int)50));
    }

    public static void string83(boolean bl) {
        invoke98 = bl;
    }

    public static boolean m() {
        return invoke98;
    }

    public static boolean invoke116() {
        boolean bl = ListItemContent$2.m();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw ListItemContent$2.b(class_1512);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = RusherhackImpl47.a(6313844522735844503L, -7918079064927895413L, MethodHandles.lookup().lookupClass()).a(148415857708837L);
        long l = c ^ 0x42FBCA4B364FL;
        j = new Object[21];
        k = new String[21];
        ListItemContent$2.c();
        f = new HashMap(13);
        ListItemContent$2.string83(true);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "q(>\u00bc%\u00c7\u00e5\u009cy\u00f8m\u00c7<J05";
        int n2 = "q(>\u00bc%\u00c7\u00e5\u009cy\u00f8m\u00c7<J05".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        d = lArray;
        e = new Integer[2];
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5CB6;
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$2", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ListItemContent$2.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ListItemContent$2.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 30;
            case 2 -> 8;
            case 3 -> 34;
            case 4 -> 54;
            case 5 -> 61;
            case 6 -> 42;
            case 7 -> 55;
            case 8 -> 26;
            case 9 -> 32;
            case 10 -> 58;
            case 11 -> 59;
            case 12 -> 51;
            case 13 -> 25;
            case 14 -> 14;
            case 15 -> 17;
            case 16 -> 31;
            case 17 -> 5;
            case 18 -> 3;
            case 19 -> 4;
            case 20 -> 20;
            case 21 -> 1;
            case 22 -> 37;
            case 23 -> 44;
            case 24 -> 13;
            case 25 -> 0;
            case 26 -> 21;
            case 27 -> 60;
            case 28 -> 23;
            case 29 -> 50;
            case 30 -> 56;
            case 31 -> 19;
            case 32 -> 49;
            case 33 -> 45;
            case 34 -> 36;
            case 35 -> 53;
            case 36 -> 39;
            case 37 -> 9;
            case 38 -> 57;
            case 39 -> 22;
            case 40 -> 2;
            case 41 -> 15;
            case 42 -> 6;
            case 43 -> 40;
            case 44 -> 35;
            case 45 -> 38;
            case 46 -> 52;
            case 47 -> 18;
            case 48 -> 10;
            case 49 -> 62;
            case 50 -> 28;
            case 51 -> 48;
            case 52 -> 27;
            case 53 -> 46;
            case 54 -> 16;
            case 55 -> 33;
            case 56 -> 29;
            case 57 -> 41;
            case 58 -> 63;
            case 59 -> 43;
            case 60 -> 24;
            case 61 -> 7;
            case 62 -> 12;
            default -> 11;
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
        ListItemContent$2.k[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = j;
        j[0] = ">\u0012\u001f\fi\u001b\"\b\u001dPs\u000f2\u000bVAw\u00074\u000e\f\fr\u0003!\fV\u012a";
        objectArray[1] = Boolean.TYPE;
        ListItemContent$2.k[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        ListItemContent$2.k[2] = "java/lang/Void";
        objectArray[3] = "',]\u001ewk9$GQ\u000b\u007f#)D\u0012";
        objectArray[4] = Integer.TYPE;
        ListItemContent$2.k[4] = "java/lang/Integer";
        objectArray[5] = "\u0001A:\u0018P}\u001d[8DJi\rXsUNa\u000b])\u0018Ke\u001e_s\u0211";
        objectArray[6] = "\u0011Xb4;C\rB`h!W\u001dA+y%_\u001bDq4(F\u0017\u0004psgA\u0017Dau>\u0018\bC`mgz\u0017YqL S\t\u000eFu%C\u0013D";
        objectArray[7] = "\"\u001a=\u0013mk)\u0015,\\\u0010s:\u0012%\u0015";
        objectArray[8] = ";!\u001e\u007f(:;!\t#$5!j\t=$ &\u001b[dt";
        objectArray[9] = "m\u0007<]Q`f\b-\u00120nm\u0003)H";
        objectArray[10] = "\u0018w*\fuV\\3mp\u03b6;\u001d$.\u001c6BIt;\u001e";
        objectArray[11] = "\u0016aF$\u0019GJa\u0010'u\u0231-\"Cx\f[Tz\u0014!\u000b";
        objectArray[12] = "'y,U[qc=k)\u0000\u001c ~2\u0019\u0018`~?-Le";
        objectArray[13] = "B\b\n XZ\u0006LM\\\u02e07@MA%\u0018\u000bFN\u00180f";
        objectArray[14] = "f6H\u0013D&:6\u001e\u0010(\u00b5]uMOQ:$-\u001a\u0016V";
        objectArray[15] = "]a`eF%[b9p8g\bz-q\u007fwa%9cTd\u0018qivV\u0019]a`eF%[b9p8";
        objectArray[16] = "\b\u001e*\u00188\u001dLZmd\u03b5p\u000f\u00194T{\fQX+\u0001\u0006IS^6\u000f}\u000bT\u001ajd";
        objectArray[17] = "#T=O%<g\u0010z3\u0536Q!\u0011vJem'\u0012/_";
        objectArray[18] = "F!(\u0015\u001bb\u0002eoih\u000fCdh\u0005Im\u001fd>\u0006";
        objectArray[19] = "%\nwFFPaN0:\u0012=&Bg\u0002\u0012Fx\r<Fx\u0000i[4P\u0003^&\u0000p:";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "{+sG x/*qWZ$,j6g<>A!#Y6?8usL4Bzs5J';.# HZ";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListItemContent$2.i(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ListItemContent$2.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = ListItemContent$2.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListItemContent$2.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ListItemContent$2.i(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContent$2.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContent$2.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContent$2.e(clazz3, string2, clazz2)) != null) {
                    ListItemContent$2.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContent$2.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContent$2.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContent$2.j(642486736240911L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListItemContent$2.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListItemContent$2.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ListItemContent$2.i(l, l2);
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
                clazz3 = ListItemContent$2.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContent$2.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContent$2.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContent$2.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContent$2.j(642486736240911L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContent$2.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContent$2.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContent$2.j(642486736240911L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'K' || c == '\u00a2' || c == 'O' || c == '\u00f9') {
                field = ListItemContent$2.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListItemContent$2.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListItemContent$2.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContent$2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ListItemContent$2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


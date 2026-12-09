/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ListHudElement$SortingMode
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ ListHudElement$SortingMode ALPHABETICAL;
    public static final /* enum */ ListHudElement$SortingMode LEXICOGRAPHICAL;
    public final Comparator<ListHudElement$ListItem> comparator;
    private static final /* synthetic */ ListHudElement$SortingMode[] field520;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static ListHudElement$SortingMode[] values() {
        long l = a ^ 0x159FF7A2DC21L;
        return (ListHudElement$SortingMode[])field520.clone();
    }

    public static ListHudElement$SortingMode valueOf(String string) {
        long l = a ^ 0x2DC4C7BE1615L;
        return (ListHudElement$SortingMode)((Object)ListHudElement$SortingMode.a("W", ListHudElement$SortingMode.class, (Object)string, (long)-2401806074364199076L, (long)l));
    }

    private ListHudElement$SortingMode(Comparator<ListHudElement$ListItem> object) {
        ListHudElement$SortingMode listHudElement$SortingMode = object2;
        Object object2 = object;
        object = listHudElement$SortingMode;
        ((ListHudElement$SortingMode)((Object)object)).comparator = object2;
    }

    private static /* synthetic */ ListHudElement$SortingMode[] invoke116() {
        long l = a ^ 0x13792240B8B7L;
        ListHudElement$SortingMode[] listHudElement$SortingModeArray = new ListHudElement$SortingMode[2];
        listHudElement$SortingModeArray[3 >> 2] = LEXICOGRAPHICAL;
        listHudElement$SortingModeArray[3 >> 1] = ALPHABETICAL;
        return listHudElement$SortingModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-8866600207592903174L, 8559552830106018626L, MethodHandles.lookup().lookupClass()).a(274060007621706L);
        long l = a ^ 0x3AF1633DA497L;
        b = new Object[24];
        c = new String[24];
        ListHudElement$SortingMode.a();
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
        String string = "\u0094\u00f7\n\u00ab\u0013\u0087-\u009a\u00d1\u00f4{2?\u0085\u0093\u000f\u0010\u00b4<\u00d5-$\u0081Cu\u00e6\u00fe\u00dd\u00d6\u00ceVhj";
        int n2 = "\u0094\u00f7\n\u00ab\u0013\u0087-\u009a\u00d1\u00f4{2?\u0085\u0093\u000f\u0010\u00b4<\u00d5-$\u0081Cu\u00e6\u00fe\u00dd\u00d6\u00ceVhj".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ListHudElement$SortingMode.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                LEXICOGRAPHICAL = new ListHudElement$SortingMode(Comparator.comparingDouble(listHudElement$ListItem -> {
                    long l = a ^ 0x166AD6CAA584L;
                    return -listHudElement$ListItem.getWidth();
                }));
                ALPHABETICAL = new ListHudElement$SortingMode(Comparator.comparing(ListHudElement$ListItem::toString));
                field520 = ListHudElement$SortingMode.invoke116();
                break;
            }
            n3 = string.charAt(n4);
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
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 32;
            case 1 -> 17;
            case 2 -> 29;
            case 3 -> 20;
            case 4 -> 43;
            case 5 -> 63;
            case 6 -> 11;
            case 7 -> 59;
            case 8 -> 52;
            case 9 -> 38;
            case 10 -> 6;
            case 11 -> 34;
            case 12 -> 37;
            case 13 -> 2;
            case 14 -> 21;
            case 15 -> 0;
            case 16 -> 46;
            case 17 -> 44;
            case 18 -> 61;
            case 19 -> 60;
            case 20 -> 12;
            case 21 -> 26;
            case 22 -> 24;
            case 23 -> 30;
            case 24 -> 56;
            case 25 -> 58;
            case 26 -> 22;
            case 27 -> 1;
            case 28 -> 28;
            case 29 -> 57;
            case 30 -> 16;
            case 31 -> 23;
            case 32 -> 35;
            case 33 -> 49;
            case 34 -> 19;
            case 35 -> 53;
            case 36 -> 13;
            case 37 -> 41;
            case 38 -> 5;
            case 39 -> 10;
            case 40 -> 3;
            case 41 -> 31;
            case 42 -> 40;
            case 43 -> 33;
            case 44 -> 9;
            case 45 -> 42;
            case 46 -> 15;
            case 47 -> 54;
            case 48 -> 27;
            case 49 -> 4;
            case 50 -> 50;
            case 51 -> 36;
            case 52 -> 62;
            case 53 -> 18;
            case 54 -> 47;
            case 55 -> 51;
            case 56 -> 45;
            case 57 -> 48;
            case 58 -> 14;
            case 59 -> 25;
            case 60 -> 7;
            case 61 -> 55;
            case 62 -> 39;
            default -> 8;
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
        ListHudElement$SortingMode.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "niF[i\rrsD\u0007s\u0019bp\u000f\u0016w\u0011duU[z\bh5G\u0010z\ftiD[s\re5m\u001ch\fInE0w\u001dl~O\u0001?4hhU<o\u001dl";
        objectArray[1] = Double.TYPE;
        ListHudElement$SortingMode.c[1] = "java/lang/Double";
        objectArray[2] = "\u001fv}\u001a\"\u0003\u0003l\u007fF8\u0017\u0013o4W<\u001f\u0015jn\u001a1\u0006\u0019*|Q1\u0002\u0005v\u007f\u001a8\u0003\u0014*V]#\u00028q~q<\u0013\u001dat@t%\u001fvn]>\u0011=k~Q";
        objectArray[3] = "\u0005D&1iD,}:+k\u00186i*( \t2a,-zD?x mh\u000f?|<1kD6}-mB\u0003-|\u00016j/2m$&`\u001ez[&1z\u00030o\u0004,j\u000fe";
        objectArray[4] = "N>|(N4E1mg%6Q2";
        objectArray[5] = "}}G\u0007G6vrVH*6voB";
        objectArray[6] = "K%+76\u000f@*:xK\u0017S-31";
        objectArray[7] = "\u001dXnhIe\u0001Bl4Sq\u0011A'%Wy\u0017D}hR}\u0002F'4^~\u0016O{h\u0256";
        objectArray[8] = "\u0016nd\f\u001a[\bf~CwA\u0011\u007fs\u001fUZ\u0013}";
        objectArray[9] = "\u0019\u001d~IP>\u0007\u0015d\u0006\u0018>\u001d\u001f|A\u0011%](gl\u0011>\u0011\u0010mn\u000b%\u0010\baG\u0010";
        objectArray[10] = "@udo2%iLxu0ysXhv{hwPns!%zIb33nzM~o0%sLo3\u0019bhMCh1Nw\\fx;\u007f?jdo!bu^Fr1n ";
        objectArray[11] = "]b\rDb+Ax\u000f\u0018x?Q{D\t\u007f,W>\u001f\u001ey2A><\u000fb-[\u007f\u0004";
        objectArray[12] = "\u0012\rTI\u0018U\f\u0005N\u0006PU\u0016\u000fVAYNV*WFUT\u0011\u0003L";
        objectArray[13] = "\u0001>O+|t\n1^d\u001dz\u0001:Z>";
        objectArray[14] = "@+_\u001a\u0005~\u001e(\u0017\u0012k\u0266}xH\u0000\u000brE9G\u001d\u0004CA*F\u0000Z{\u0000%[\u000fk";
        objectArray[15] = "|xQWSs=7\u0011[5W\u0001^!`\u007fS\u0019G*`q\u001e|xQWSs=7\u0011[";
        objectArray[16] = "Hx^\bA8OnHP&(\u001b`Q\u0000a8r8\u0017UZ'MoEW\u001cVNjL\r\u0017n\u000feQ\u0002&l\u000evI\nHk\u0018`\u0011m";
        objectArray[17] = "OfX\u0018\u0015\u0000\u000eu\u001fY+R\u0015q\u001d\u0000QX\u0014{)\u000eVS\u0016yeWBW\u0016\u007f_\u000bQB\u0014\u0014X\u001b\u0016HL-\u0019\bQ\tr";
        objectArray[18] = "\u000fm0E:\u0016N\"pI\\?{CAp\u001b4lZX{\u001d0\u007fW\u0000\u0002\"KHumCm\u000bD";
        objectArray[19] = "\u001c\u001c\u000fDU?]\u000fH\u0005kmF\u000bJ\\\u0011gG\u00012\u0005\u0016j^\n^WR8]n\u000fGVw\u001fWNT\u00116!";
        objectArray[20] = "D*b\u0002'\u0015Bt\u007f~$IR\u0013l\u00127D.ug\u0010z\u001d\u001f)k\u001b($";
        objectArray[21] = "A7UOlp\u0000x\u0015C\n\u04fdxv\u000e\u000fhcA,\u0007Vs\u001d";
        objectArray[22] = "\u007fo\r\u0001\u0013[> M\ru\u048eF.VA\u0017H\u007ft_\u0018\f";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "~\u001fd>\u0018p2[5>\"0N\u001b2<B-vZ=!M\u001crI<<\u0013$3F!3\"";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElement$SortingMode.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElement$SortingMode.b[n] = clazz = Class.forName(c[n]);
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
        Field field = ListHudElement$SortingMode.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElement$SortingMode.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ListHudElement$SortingMode.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement$SortingMode.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement$SortingMode.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement$SortingMode.a(clazz3, string2, clazz2)) != null) {
                    ListHudElement$SortingMode.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement$SortingMode.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement$SortingMode.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement$SortingMode.b(967843948115764L, 0L);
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
        Method method = ListHudElement$SortingMode.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElement$SortingMode.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ListHudElement$SortingMode.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListHudElement$SortingMode.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement$SortingMode.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement$SortingMode.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement$SortingMode.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement$SortingMode.b(967843948115764L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement$SortingMode.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement$SortingMode.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement$SortingMode.b(967843948115764L, 0L);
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
            if (c == 'V' || c == '\u00f1' || c == '\u00e2' || c == 'b') {
                field = ListHudElement$SortingMode.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElement$SortingMode.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListHudElement$SortingMode.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement$SortingMode" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$SortingMode.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


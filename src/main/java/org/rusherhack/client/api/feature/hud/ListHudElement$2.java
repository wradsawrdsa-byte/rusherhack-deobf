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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ListHudElement$2 {
    public static final /* synthetic */ int[] $SwitchMap$org$rusherhack$client$api$feature$hud$HudElement$Alignment;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(8936186739093804607L, 7740627395774095101L, MethodHandles.lookup().lookupClass()).a(65970477249998L) ^ 0x439FEE0F1663L;
        a = new Object[14];
        b = new String[14];
        ListHudElement$2.a();
        $SwitchMap$org$rusherhack$client$api$feature$hud$HudElement$Alignment = new int[((CallSite)ListHudElement$2.a("\u00f8", (long)-902753347338241637L, (long)l)).length];
        try {
            ListHudElement$2.a("C", (long)-902847309312292437L, (long)l)[ListHudElement$2.a("M", (Object)ListHudElement$2.a("C", (long)-902591644994275168L, (long)l), (long)-902650909684418480L, (long)l)] = (CallSite)(5 >> 2);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ListHudElement$2.a("C", (long)-902847309312292437L, (long)l)[ListHudElement$2.a("M", (Object)ListHudElement$2.a("C", (long)-901902848095995301L, (long)l), (long)-902650909684418480L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ListHudElement$2.a("C", (long)-902847309312292437L, (long)l)[ListHudElement$2.a("M", (Object)ListHudElement$2.a("C", (long)-902817537944386188L, (long)l), (long)-902650909684418480L, (long)l)] = (CallSite)3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ListHudElement$2.a("C", (long)-902847309312292437L, (long)l)[ListHudElement$2.a("M", (Object)ListHudElement$2.a("C", (long)-902934523695940525L, (long)l), (long)-902650909684418480L, (long)l)] = (CallSite)4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ListHudElement$2.a("C", (long)-902847309312292437L, (long)l)[ListHudElement$2.a("M", (Object)ListHudElement$2.a("C", (long)-901976825584777447L, (long)l), (long)-902650909684418480L, (long)l)] = (CallSite)5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (b[n3] != null) {
            return n3;
        }
        Object object = a[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 22;
            case 1 -> 44;
            case 2 -> 57;
            case 3 -> 14;
            case 4 -> 29;
            case 5 -> 1;
            case 6 -> 50;
            case 7 -> 16;
            case 8 -> 2;
            case 9 -> 12;
            case 10 -> 51;
            case 11 -> 3;
            case 12 -> 33;
            case 13 -> 55;
            case 14 -> 28;
            case 15 -> 32;
            case 16 -> 9;
            case 17 -> 13;
            case 18 -> 30;
            case 19 -> 37;
            case 20 -> 59;
            case 21 -> 53;
            case 22 -> 36;
            case 23 -> 48;
            case 24 -> 62;
            case 25 -> 25;
            case 26 -> 52;
            case 27 -> 17;
            case 28 -> 49;
            case 29 -> 21;
            case 30 -> 8;
            case 31 -> 19;
            case 32 -> 23;
            case 33 -> 43;
            case 34 -> 15;
            case 35 -> 18;
            case 36 -> 40;
            case 37 -> 4;
            case 38 -> 42;
            case 39 -> 20;
            case 40 -> 27;
            case 41 -> 56;
            case 42 -> 60;
            case 43 -> 34;
            case 44 -> 63;
            case 45 -> 26;
            case 46 -> 58;
            case 47 -> 47;
            case 48 -> 39;
            case 49 -> 38;
            case 50 -> 46;
            case 51 -> 6;
            case 52 -> 31;
            case 53 -> 7;
            case 54 -> 61;
            case 55 -> 41;
            case 56 -> 0;
            case 57 -> 45;
            case 58 -> 24;
            case 59 -> 11;
            case 60 -> 54;
            case 61 -> 5;
            case 62 -> 35;
            default -> 10;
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
        ListHudElement$2.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "~\f?zW\u0005b\u0016=&M\u0011r\u0015v7I\u0019t\u0010,zD\u0000xP>1D\u0004d\f=zM\u0005uP\u0010!A5}\u001b51K\u00045?4=B\u001e|\u001b6 ";
        objectArray[1] = "PY)Nf\u0003LC+\u0012|\u0017\\@`\u0003x\u001fZE:Nu\u0006V\u0005(\u0005u\u0002JY+N|\u0003[\u0005\u0002\tg\u0002w^*%x\u0013RN \u00140D";
        objectArray[2] = "7X";
        objectArray[3] = "?i:5\"Y\u0016P&/ \u0005\fD6,k\u0014\bL0)1Y\u0005U<i#\u0012\u0005Q 5 Y\fP1i\r\u0002\u0000`9\"(\u0012\nQq\u0006)\u001e\u0003K8\"+\u0003_";
        objectArray[4] = Integer.TYPE;
        ListHudElement$2.b[4] = "java/lang/Integer";
        objectArray[5] = "\u0015+I):9\u001e$Xf[7\u0015/\\<";
        objectArray[6] = "Lx3aNUGx#Zm{}\u0011\u0011\u0017w`h\u001cZ3\u000fU\u001e938\u000fE";
        objectArray[7] = "Aa,\u0017\u0018\u001fJa<,-1t\u0003\u0002i02e\u0011\u0019,\u000eHAd:E\u0005HQ";
        objectArray[8] = "\u001d\"'\u0013jI\u0016\"7(_g(@\tmBz5S\u000et\u0015IJuuW|BJe";
        objectArray[9] = "gD\u0005k\u0001q&J^t``\u0005RTr\u000b,\u001bDM\"\u000761\u0001Os\u001b,3WUg\u000b/rFQo\r*\"\u0001\\v\u0001`0@\\r\u001d63\u0001Us\f`\u001ePYC\u0004!;@SrL\u0005:LZh\u0005!8Q57\u001b e\u0013\u000br[w!";
        objectArray[10] = "g\u000b{\u0016E5l\u000bk-f\u001bVbHlu\u001cR5{\u0013Sgq\\p\u0013C";
        objectArray[11] = "?^e\u001d(J4^u&)J2\u001da]W\u00196Zv\u0016>L<\u0007o&";
        objectArray[12] = "_\u0005XwbHT\u0005HLz[ZZW%y!\fD\\vg_\u000f\u0006Q)\u001d";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "\u0000/}Nq(\u000b/muR\u00061FP8@\u001dix*\u001c5>\u0000s*\f";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElement$2.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElement$2.a[n] = clazz = Class.forName(b[n]);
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
        Field field = ListHudElement$2.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElement$2.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ListHudElement$2.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement$2.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement$2.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement$2.a(clazz3, string2, clazz2)) != null) {
                    ListHudElement$2.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement$2.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement$2.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement$2.b(356677598925026L, 0L);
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
        Method method = ListHudElement$2.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElement$2.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ListHudElement$2.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = b[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListHudElement$2.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement$2.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement$2.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement$2.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement$2.b(356677598925026L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement$2.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement$2.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement$2.b(356677598925026L, 0L);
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
            if (c == '\u00f2' || c == 'H' || c == 'C' || c == '\u00aa') {
                field = ListHudElement$2.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElement$2.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListHudElement$2.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


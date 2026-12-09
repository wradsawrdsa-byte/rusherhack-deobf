/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.network;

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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class EventPlayerConnection$Action
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ EventPlayerConnection$Action JOIN;
    private static final /* synthetic */ EventPlayerConnection$Action[] field299;
    public static final /* enum */ EventPlayerConnection$Action LEAVE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ EventPlayerConnection$Action[] invoke101() {
        long l = a ^ 0x197AEE51451AL;
        EventPlayerConnection$Action[] eventPlayerConnection$ActionArray = new EventPlayerConnection$Action[2];
        eventPlayerConnection$ActionArray[5 >> 3] = JOIN;
        eventPlayerConnection$ActionArray[3 & 5] = LEAVE;
        return eventPlayerConnection$ActionArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-3296737480301056225L, 9056613446799189850L, MethodHandles.lookup().lookupClass()).a(121798824528456L);
        long l = a ^ 0x1430453D297BL;
        b = new Object[16];
        c = new String[16];
        EventPlayerConnection$Action.a();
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
        String string = "`\b\u0000\u00a7@\u00f2r\u00d0\bXz!V\u00f0UP\u008d";
        int n2 = "`\b\u0000\u00a7@\u00f2r\u00d0\bXz!V\u00f0UP\u008d".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EventPlayerConnection$Action.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                JOIN = new EventPlayerConnection$Action();
                LEAVE = new EventPlayerConnection$Action();
                field299 = EventPlayerConnection$Action.invoke101();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private EventPlayerConnection$Action() {
        int n2 = n;
        EventPlayerConnection$Action eventPlayerConnection$Action = this;
    }

    public static EventPlayerConnection$Action[] values() {
        long l = a ^ 0xB91BDF17DCCL;
        return (EventPlayerConnection$Action[])field299.clone();
    }

    public static EventPlayerConnection$Action valueOf(String string) {
        long l = a ^ 0x47C841C75093L;
        return (EventPlayerConnection$Action)((Object)EventPlayerConnection$Action.a("K", EventPlayerConnection$Action.class, (Object)string, (long)1836331086337911308L, (long)l));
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
            case 0 -> 41;
            case 1 -> 19;
            case 2 -> 52;
            case 3 -> 58;
            case 4 -> 26;
            case 5 -> 5;
            case 6 -> 63;
            case 7 -> 23;
            case 8 -> 57;
            case 9 -> 11;
            case 10 -> 20;
            case 11 -> 7;
            case 12 -> 56;
            case 13 -> 32;
            case 14 -> 4;
            case 15 -> 60;
            case 16 -> 28;
            case 17 -> 48;
            case 18 -> 30;
            case 19 -> 34;
            case 20 -> 25;
            case 21 -> 27;
            case 22 -> 36;
            case 23 -> 45;
            case 24 -> 37;
            case 25 -> 53;
            case 26 -> 3;
            case 27 -> 62;
            case 28 -> 38;
            case 29 -> 17;
            case 30 -> 47;
            case 31 -> 42;
            case 32 -> 24;
            case 33 -> 39;
            case 34 -> 14;
            case 35 -> 46;
            case 36 -> 6;
            case 37 -> 35;
            case 38 -> 0;
            case 39 -> 15;
            case 40 -> 50;
            case 41 -> 13;
            case 42 -> 43;
            case 43 -> 40;
            case 44 -> 44;
            case 45 -> 51;
            case 46 -> 16;
            case 47 -> 12;
            case 48 -> 18;
            case 49 -> 61;
            case 50 -> 49;
            case 51 -> 2;
            case 52 -> 59;
            case 53 -> 22;
            case 54 -> 55;
            case 55 -> 21;
            case 56 -> 29;
            case 57 -> 8;
            case 58 -> 9;
            case 59 -> 33;
            case 60 -> 31;
            case 61 -> 10;
            case 62 -> 54;
            default -> 1;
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
        EventPlayerConnection$Action.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u001cM^\u001a:\f\u0000W\\F \u0018\u0010T\u0017W$\u0010\u0016QM\u001a)\t\u001a\u0011\\B-\u0017\u0007L\u0017Z-\r\u0004PK_f<\u0005ZW@\u0018\u0015\u0012F\\F\u000b\u0016\u001dQ\\W<\u0010\u001cQ\u001du+\r\u001aPW";
        objectArray[1] = "\u001ce\u000eR\u0001R5\\\u0012H\u0003\u000e/H\u0002KH\u001f+@\u0004N\u0012R&Y\b\u000e\u0003\n\"G\u0015SH\u0012\"]\u0016O\u0014\u0017il\u0017E\b\b\u0017E\u0000Y\u0003\u000e\u0004F\u000fN\u0003\u001f3@\u000eNB=$]\bO\bG";
        objectArray[2] = "\u0010*6W\"\u0019\f04\u000b8\r\u001c3\u007f\u001a<\u0005\u001a6%W9\u0001\u000f4\u007f\u03f1";
        objectArray[3] = "d\u00112JW\\o\u001e#\u0005*D|\u0019*L";
        objectArray[4] = "&5n\u0012\u001a2:/lN\u0000&*,'_\u00075,i|H\u0001+:iZH\u001a.' \\H\u0001+:";
        objectArray[5] = "(D\u001f\u0002L|\u0001}\u0003\u0018N \u001bi\u0013\u001b\u00051\u001fa\u0015\u001e_|\u0012x\u0019^N$\u0016f\u0004\u0003\u0005<\u0016|\u0007\u001fY9]M\u0006\u0015E&#d\u0011\tN 0g\u001e\u001eN1\u0007a\u001f\u001e\u000f\u0013\u0010|\u0019\u001fEi";
        objectArray[6] = "g\u0007;\u0018`\"l\b*W\u000b x\u000b";
        objectArray[7] = "7\fpY;\u0013<\u0003a\u0016V\u0013<\u001eu";
        objectArray[8] = "xk\u0012vBFsd\u00039#Hxo\u0007c";
        objectArray[9] = "u\u001d\f\u0019Xe6\u0005Dcs\u001c\u000f?uXU\"4\u0010K\u001bMj";
        objectArray[10] = "T\ndC6b\u0017\u0012,9\u02d3\\T\u001frI8<P\u0012oZ";
        objectArray[11] = "E* b7)\u00062h\u0018\u001aZ7\u0010\u0014\u0018es\u000740&&kO";
        objectArray[12] = "\u0013\u0001Eg,\u0006\u0011\u0011\u001a9JX)DKx1\u000f\u0010@Lj*t\u0013\u0010Y\u007f1M\u0017\u0017KdJ";
        objectArray[13] = "9p|zs\">w4a\n1\u0000-`oq29)g}jI:yrhqp>~`s\n";
        objectArray[14] = "]@tDN\u0007\u001eX<>\u04af9]UbN@YYX\u007f]'";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "?\u0011a+_Vb\u0013%i8HjJa=\u007fX\u0003\u0012l/Q_cNg>[69@`+C\u000f=Gr08\n<Sg7XW>\u0017%P";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventPlayerConnection$Action.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventPlayerConnection$Action.b[n] = clazz = Class.forName(c[n]);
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
        Field field = EventPlayerConnection$Action.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventPlayerConnection$Action.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = EventPlayerConnection$Action.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPlayerConnection$Action.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPlayerConnection$Action.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPlayerConnection$Action.a(clazz3, string2, clazz2)) != null) {
                    EventPlayerConnection$Action.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPlayerConnection$Action.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPlayerConnection$Action.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPlayerConnection$Action.b(603534674934709L, 0L);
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
        Method method = EventPlayerConnection$Action.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventPlayerConnection$Action.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = EventPlayerConnection$Action.a(l, l2);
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
                clazz3 = EventPlayerConnection$Action.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPlayerConnection$Action.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPlayerConnection$Action.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPlayerConnection$Action.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPlayerConnection$Action.b(603534674934709L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPlayerConnection$Action.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPlayerConnection$Action.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPlayerConnection$Action.b(603534674934709L, 0L);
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
            if (c == '\u00fb' || c == 'n' || c == 'x' || c == 'U') {
                field = EventPlayerConnection$Action.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventPlayerConnection$Action.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventPlayerConnection$Action.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/network/EventPlayerConnection$Action" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventPlayerConnection$Action.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


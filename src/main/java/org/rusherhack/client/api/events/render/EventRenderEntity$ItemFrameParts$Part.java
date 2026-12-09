/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.render;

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

public final class EventRenderEntity$ItemFrameParts$Part
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ EventRenderEntity$ItemFrameParts$Part ITEM;
    private static final /* synthetic */ EventRenderEntity$ItemFrameParts$Part[] field416;
    public static final /* enum */ EventRenderEntity$ItemFrameParts$Part ENTITY;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static EventRenderEntity$ItemFrameParts$Part[] values() {
        long l = a ^ 0x257BE00142C8L;
        return (EventRenderEntity$ItemFrameParts$Part[])field416.clone();
    }

    private EventRenderEntity$ItemFrameParts$Part() {
        int n2 = n;
        EventRenderEntity$ItemFrameParts$Part eventRenderEntity$ItemFrameParts$Part = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2688814663533172907L, 3446789124363733855L, MethodHandles.lookup().lookupClass()).a(43968978268039L);
        long l = a ^ 0x4784FEB6D808L;
        b = new Object[16];
        c = new String[16];
        EventRenderEntity$ItemFrameParts$Part.a();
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
        String string = "\u0087\u00e0\\#!Wc\u00d4\b\u00af\u000b\u0095\u001c\u0015s\u00a6\t";
        int n2 = "\u0087\u00e0\\#!Wc\u00d4\b\u00af\u000b\u0095\u001c\u0015s\u00a6\t".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EventRenderEntity$ItemFrameParts$Part.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ENTITY = new EventRenderEntity$ItemFrameParts$Part();
                ITEM = new EventRenderEntity$ItemFrameParts$Part();
                field416 = EventRenderEntity$ItemFrameParts$Part.invoke117();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ EventRenderEntity$ItemFrameParts$Part[] invoke117() {
        long l = a ^ 0x3C6FF680D1B4L;
        EventRenderEntity$ItemFrameParts$Part[] eventRenderEntity$ItemFrameParts$PartArray = new EventRenderEntity$ItemFrameParts$Part[2];
        eventRenderEntity$ItemFrameParts$PartArray[2 & 5] = ENTITY;
        eventRenderEntity$ItemFrameParts$PartArray[2 ^ 3] = ITEM;
        return eventRenderEntity$ItemFrameParts$PartArray;
    }

    public static EventRenderEntity$ItemFrameParts$Part valueOf(String string) {
        long l = a ^ 0x3C354B19FA0CL;
        return (EventRenderEntity$ItemFrameParts$Part)((Object)EventRenderEntity$ItemFrameParts$Part.a("n", EventRenderEntity$ItemFrameParts$Part.class, (Object)string, (long)2722392375077687037L, (long)l));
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
            case 0 -> 55;
            case 1 -> 36;
            case 2 -> 14;
            case 3 -> 7;
            case 4 -> 25;
            case 5 -> 49;
            case 6 -> 29;
            case 7 -> 10;
            case 8 -> 61;
            case 9 -> 53;
            case 10 -> 35;
            case 11 -> 2;
            case 12 -> 42;
            case 13 -> 18;
            case 14 -> 22;
            case 15 -> 26;
            case 16 -> 11;
            case 17 -> 58;
            case 18 -> 12;
            case 19 -> 54;
            case 20 -> 16;
            case 21 -> 39;
            case 22 -> 46;
            case 23 -> 31;
            case 24 -> 48;
            case 25 -> 44;
            case 26 -> 33;
            case 27 -> 8;
            case 28 -> 19;
            case 29 -> 52;
            case 30 -> 9;
            case 31 -> 4;
            case 32 -> 17;
            case 33 -> 59;
            case 34 -> 0;
            case 35 -> 1;
            case 36 -> 41;
            case 37 -> 24;
            case 38 -> 5;
            case 39 -> 51;
            case 40 -> 30;
            case 41 -> 37;
            case 42 -> 50;
            case 43 -> 20;
            case 44 -> 23;
            case 45 -> 3;
            case 46 -> 40;
            case 47 -> 56;
            case 48 -> 47;
            case 49 -> 13;
            case 50 -> 57;
            case 51 -> 60;
            case 52 -> 27;
            case 53 -> 43;
            case 54 -> 32;
            case 55 -> 15;
            case 56 -> 45;
            case 57 -> 62;
            case 58 -> 21;
            case 59 -> 38;
            case 60 -> 6;
            case 61 -> 28;
            case 62 -> 63;
            default -> 34;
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
        EventRenderEntity$ItemFrameParts$Part.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "5\u000bg-N\u0016>\u0004vb%\u0014*\u0007";
        objectArray[1] = "620hQ<==!'<<= 5";
        objectArray[2] = "rpZ1C]y\u007fK~>EjxB7";
        objectArray[3] = "_5Y*\u0003CC/[v\u0019WS,\u0010g\u001d_U)J*\u0010FYi[r\u0014XD4\u0010v\u0014XT\"L*4@U)JV\u0014XT\"LA\u001fBY3G 8BU*xv\u0010[U\u0017_v\u0005E\u0014\u0017_v\u0005";
        objectArray[4] = "p\u00138W}\u0015Y*$M\u007fIC>4N4XG62Kn\u0015J/>\u000b\u007fMN1#V4IN13@h\u0015n)2KniN13@h~E+>Qc\u001fb+2H\\IJ22u{I_,su{I_d";
        objectArray[5] = ")/%3f^55'o|J%6l~xB#363u[/s7i}G5s-\u007f~N%)13DG'$'oYN5.#zq";
        objectArray[6] = "Elpz\u0003\u001bYvr&\u0019\u000fIu97\u001e\u001cO0t;\u001c\u0003Kpsz\u0010\u001cMkz1\u001f\u001a\u0004Mc&\u0018\u0000M]v$\u0005\u001bX{";
        objectArray[7] = "\f|[&O,%EG<Mp?QW?\u0006a;YQ:\\,6@]zMt2^@'\u0006p2^P1Z,\u0012FQ:\\P2^P1ZG9D] Q&\u001eDQ9np6]Q\u0004Ip#C\u0010\u0004Ip#\u000b";
        objectArray[8] = ",P\u0001O\bd'_\u0010\u0000ij,T\u0014Z";
        objectArray[9] = "\u0001\r/\u0000a\u0001\u0000Qj\u0014Y/g%Ukc\u000b\u0004\u0003(\u0004bWA\u0017";
        objectArray[10] = ">5vdW\u0013?i3po1B\f\bS>|>5vdW\u0013?i3p";
        objectArray[11] = "\u001cOfDZz@M\u000bTHgPXLD!:\u0014Y6LQaJ[i*\u0018rMZ:CNoS\u0005\u000b\u001b[nCNrGY\u0003";
        objectArray[12] = ")[na\t\u0000,F3*k\u0014\u0015\u001a\"s\u0004\t|L?m[8,R3|ZQzO-#k";
        objectArray[13] = "Bg\u001f~\u0003vC;Zj;\u03e2x?L|\n)\u001chDp\u0003";
        objectArray[14] = "\ts5Hw\u0011C/#\u0016JM2+-\u0012%P[}0\fza\u000bc<\u001d{\b]~\"BJ";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u001bu@?\u0012\u0019\u001a)\u0005+*\u0493!-\u0013=\u001bFEz\u001b1\u0012v";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventRenderEntity$ItemFrameParts$Part.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventRenderEntity$ItemFrameParts$Part.b[n] = clazz = Class.forName(c[n]);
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
        Field field = EventRenderEntity$ItemFrameParts$Part.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventRenderEntity$ItemFrameParts$Part.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = EventRenderEntity$ItemFrameParts$Part.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderEntity$ItemFrameParts$Part.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderEntity$ItemFrameParts$Part.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderEntity$ItemFrameParts$Part.a(clazz3, string2, clazz2)) != null) {
                    EventRenderEntity$ItemFrameParts$Part.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderEntity$ItemFrameParts$Part.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderEntity$ItemFrameParts$Part.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderEntity$ItemFrameParts$Part.b(632239355469858L, 0L);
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
        Method method = EventRenderEntity$ItemFrameParts$Part.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventRenderEntity$ItemFrameParts$Part.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = EventRenderEntity$ItemFrameParts$Part.a(l, l2);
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
                clazz3 = EventRenderEntity$ItemFrameParts$Part.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderEntity$ItemFrameParts$Part.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderEntity$ItemFrameParts$Part.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderEntity$ItemFrameParts$Part.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderEntity$ItemFrameParts$Part.b(632239355469858L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderEntity$ItemFrameParts$Part.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderEntity$ItemFrameParts$Part.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderEntity$ItemFrameParts$Part.b(632239355469858L, 0L);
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
            if (c == 'd' || c == '\u00ee' || c == 'u' || c == '\u00d5') {
                field = EventRenderEntity$ItemFrameParts$Part.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventRenderEntity$ItemFrameParts$Part.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventRenderEntity$ItemFrameParts$Part.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderEntity$ItemFrameParts$Part" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderEntity$ItemFrameParts$Part.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


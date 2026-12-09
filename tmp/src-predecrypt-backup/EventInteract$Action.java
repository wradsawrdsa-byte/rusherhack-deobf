/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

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

public final class EventInteract$Action
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ EventInteract$Action INTERACT;
    public static final /* enum */ EventInteract$Action ATTACK;
    private static final /* synthetic */ EventInteract$Action[] field443;
    public static final /* enum */ EventInteract$Action INTERACT_AT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static EventInteract$Action[] values() {
        long l = a ^ 0x255C5BCBE3B9L;
        return (EventInteract$Action[])field443.clone();
    }

    private static /* synthetic */ EventInteract$Action[] invoke16() {
        long l = a ^ 0x2051D6EA6EACL;
        EventInteract$Action[] eventInteract$ActionArray = new EventInteract$Action[3];
        eventInteract$ActionArray[5 >> 3] = INTERACT;
        eventInteract$ActionArray[3 >> 1] = ATTACK;
        eventInteract$ActionArray[2] = INTERACT_AT;
        return eventInteract$ActionArray;
    }

    private EventInteract$Action() {
        int n2 = n;
        EventInteract$Action eventInteract$Action = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-5560569051319149851L, 1371511179554918958L, MethodHandles.lookup().lookupClass()).a(160103017116180L);
        long l = a ^ 0x5713C1F1C387L;
        b = new Object[17];
        c = new String[17];
        EventInteract$Action.a();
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "~\u00b2\u001c\u0000\u00a5[\u00c1\u0012\u0010\u00b4\u00ff#\u00f8\u009a1M\u00d8\u00e5\u00a1*\u00cad\u0003\u00a8/\u0010\u00bd\u00c0\u00ac\u00a9\u00ba^\u000f\u00e1\u008e|`\u00cfu0_\u007f";
        int n2 = "~\u00b2\u001c\u0000\u00a5[\u00c1\u0012\u0010\u00b4\u00ff#\u00f8\u009a1M\u00d8\u00e5\u00a1*\u00cad\u0003\u00a8/\u0010\u00bd\u00c0\u00ac\u00a9\u00ba^\u000f\u00e1\u008e|`\u00cfu0_\u007f".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EventInteract$Action.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                INTERACT = new EventInteract$Action();
                ATTACK = new EventInteract$Action();
                INTERACT_AT = new EventInteract$Action();
                field443 = EventInteract$Action.invoke16();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static EventInteract$Action valueOf(String string) {
        long l = a ^ 0x53785C6271E7L;
        return (EventInteract$Action)((Object)EventInteract$Action.a("Q", EventInteract$Action.class, (Object)string, (long)-3313729314436011864L, (long)l));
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
            case 0 -> 16;
            case 1 -> 59;
            case 2 -> 22;
            case 3 -> 53;
            case 4 -> 47;
            case 5 -> 17;
            case 6 -> 45;
            case 7 -> 24;
            case 8 -> 23;
            case 9 -> 21;
            case 10 -> 62;
            case 11 -> 29;
            case 12 -> 27;
            case 13 -> 37;
            case 14 -> 54;
            case 15 -> 33;
            case 16 -> 28;
            case 17 -> 61;
            case 18 -> 8;
            case 19 -> 5;
            case 20 -> 2;
            case 21 -> 44;
            case 22 -> 11;
            case 23 -> 34;
            case 24 -> 51;
            case 25 -> 49;
            case 26 -> 56;
            case 27 -> 15;
            case 28 -> 9;
            case 29 -> 43;
            case 30 -> 42;
            case 31 -> 1;
            case 32 -> 7;
            case 33 -> 36;
            case 34 -> 55;
            case 35 -> 50;
            case 36 -> 20;
            case 37 -> 32;
            case 38 -> 12;
            case 39 -> 38;
            case 40 -> 41;
            case 41 -> 4;
            case 42 -> 13;
            case 43 -> 46;
            case 44 -> 19;
            case 45 -> 14;
            case 46 -> 31;
            case 47 -> 57;
            case 48 -> 52;
            case 49 -> 58;
            case 50 -> 48;
            case 51 -> 63;
            case 52 -> 3;
            case 53 -> 18;
            case 54 -> 39;
            case 55 -> 0;
            case 56 -> 26;
            case 57 -> 60;
            case 58 -> 35;
            case 59 -> 25;
            case 60 -> 40;
            case 61 -> 30;
            case 62 -> 6;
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
        EventInteract$Action.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "E\\9g!gNS((JeZP";
        objectArray[1] = "\u0003Od8#r\b@uwNr\b]a";
        objectArray[2] = "'JM6\u000e\u0019,E\\ys\u0001?BU0";
        objectArray[3] = "]D\u001c\u0007@LA^\u001e[ZXQ]UJ^PWX\u000f\u0007SI[\u0018\u001e_WWFEUY^XKS\t\u0007wOWX\u000f`\\MWD\u001aJF\u001dsU\u000f@]W";
        objectArray[4] = "l4b:9IE\r~ ;\u0015_\u0019n#p\u0004[\u0011h&*IV\bdf;\u0011R\u0016y;p\u0017[\u0019t-,Ir\u000eh&*.Y\fh:?\u0004C\\L+*\u000eX\u00166";
        objectArray[5] = "GN~0`w[T|lzcKW7}~kMRm0{oXP7lwlLYk0\u027f";
        objectArray[6] = "\u0019(_tYv0\u0011Cn[**\u0005Sm\u0010;.\rUhJv#\u0014Y([.'\nDu\u0010(.\u0005IcLv\u0007\u0012UhJ\u0011,\u0010Ut_;6@qeJ1-\n\u000b";
        objectArray[7] = ")B$\t=\u000b5X&U'\u001f%[mD#\u0017#^7\t.\u000e/\u001e6Na;*U.B!\n\u0004Q0B";
        objectArray[8] = "r~]uQ\u0004yqL:0\nrzH`";
        objectArray[9] = "Eb6K~P\u0015k;T\u0017\u0113\u007f&mIo\u000e\u001d~;Dh?";
        objectArray[10] = "x\u001b\u0017b!\u0010(\u0012\u001a}H6\u001e?5D\u000b\u007fx\u001b\u0017b!\u0010(\u0012\u001a}";
        objectArray[11] = "$a\u0007V\u001b`cg\u0000\\\"\u027b\u001f&\u001eP\u001c:e`\u0002D^^&{\u0010\u0004F$`g\u0004F\"";
        objectArray[12] = "\u0001\u0016]M\n\u001c\u0006\u0003Z-I\u0013\b\u0015\u000fjYzU\u0002ZGJ\u0005\u0007\u0005\u000eN7C\b\u0002\\IM\u0005\u0014\u0016\u001e-Z\u0004S\b_K]\u0011Th";
        objectArray[13] = "O\u0000\u00031q&\u001f\t\u000e.\u0018\u0461uDX3`x\u0017\u001c\u000e>g";
        objectArray[14] = "\u007f\u001d@&`0/\u0014M9\t\u001e\u00039f\u0011@\u0014\u0019e\u00113b2,\nA:o-";
        objectArray[15] = "$x[l8\u0000){Wc\u0007E\u0019 Nv9\rcfRb{i }@\"c\u0013faT`\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\rETgx\u0006]LYx\u0011(qarPX\"kjvV\u0011SOVRc~\u0003F[M";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventInteract$Action.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventInteract$Action.b[n] = clazz = Class.forName(c[n]);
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
        Field field = EventInteract$Action.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventInteract$Action.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = EventInteract$Action.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = EventInteract$Action.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventInteract$Action.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventInteract$Action.a(clazz3, string2, clazz2)) != null) {
                    EventInteract$Action.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventInteract$Action.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventInteract$Action.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventInteract$Action.b(578812543916573L, 0L);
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
        Method method = EventInteract$Action.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventInteract$Action.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = EventInteract$Action.a(l, l2);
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
                clazz3 = EventInteract$Action.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventInteract$Action.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventInteract$Action.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventInteract$Action.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventInteract$Action.b(578812543916573L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventInteract$Action.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventInteract$Action.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventInteract$Action.b(578812543916573L, 0L);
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
            if (c == 'Y' || c == 'W' || c == '\u00e3' || c == '\u00d5') {
                field = EventInteract$Action.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Y' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventInteract$Action.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventInteract$Action.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/player/EventInteract$Action" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventInteract$Action.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


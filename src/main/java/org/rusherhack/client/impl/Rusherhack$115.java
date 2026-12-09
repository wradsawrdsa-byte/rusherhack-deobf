/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import net.minecraft.class_7923;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$115
/* [decompilation] original superclass was java.lang.Record */ 
implements JsonSerializable {
    private final class_1299<?> field542;
    private static final long a = RusherhackImpl47.a(-5087888308074102403L, 3167933924836530388L, MethodHandles.lookup().lookupClass()).a(84476305243222L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    public Rusherhack$115(class_1299<?> object) {
        Rusherhack$115 c_A6BD67 = object2;
        Object object2 = object;
        object = c_A6BD67;
        ((Rusherhack$115)object).field542 = object2;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Rusherhack$115.class, "\u04ce", "\u04ce"}, this);
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Rusherhack$115.class, "\u04ce", "\u04ce"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        Rusherhack$115 c_A6BD67 = object2;
        Object object2 = object;
        object = c_A6BD67;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Rusherhack$115.class, "\u04ce", "\u04ce"}, object, object2);
    }

    public boolean field627(JsonElement object) {
        Rusherhack$115 c_A6BD67 = c_A6BD672;
        Rusherhack$115 c_A6BD672 = object;
        object = c_A6BD67;
        return (3 ^ 3) != 0;
    }

    public JsonElement string103() {
        long l = a ^ 0x40696E097232L;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(RusherhackImpl15.string74(b), class_7923.field_41177.method_10221(this.field542).toString());
        return jsonObject;
    }

    public class_1299<?> field512() {
        long l = a ^ 0x7E84FACEDD96L;
        return this.field542;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[20];
        d = new String[20];
        Rusherhack$115.a();
        long l = a ^ 0x3507927E5AF4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("x\u0098\u0017O\u00b5\u009b\u00c0\u00d3j7C\u0016\u00e0\u00af\u00b6(".getBytes("ISO-8859-1"));
                b = Rusherhack$115.a(byArray3).intern();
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
            case 0 -> 32;
            case 1 -> 48;
            case 2 -> 9;
            case 3 -> 30;
            case 4 -> 13;
            case 5 -> 41;
            case 6 -> 39;
            case 7 -> 47;
            case 8 -> 42;
            case 9 -> 24;
            case 10 -> 37;
            case 11 -> 52;
            case 12 -> 27;
            case 13 -> 17;
            case 14 -> 4;
            case 15 -> 59;
            case 16 -> 57;
            case 17 -> 5;
            case 18 -> 10;
            case 19 -> 0;
            case 20 -> 61;
            case 21 -> 26;
            case 22 -> 62;
            case 23 -> 29;
            case 24 -> 40;
            case 25 -> 55;
            case 26 -> 2;
            case 27 -> 23;
            case 28 -> 11;
            case 29 -> 50;
            case 30 -> 33;
            case 31 -> 54;
            case 32 -> 6;
            case 33 -> 15;
            case 34 -> 25;
            case 35 -> 45;
            case 36 -> 60;
            case 37 -> 43;
            case 38 -> 49;
            case 39 -> 12;
            case 40 -> 56;
            case 41 -> 44;
            case 42 -> 21;
            case 43 -> 58;
            case 44 -> 38;
            case 45 -> 63;
            case 46 -> 53;
            case 47 -> 35;
            case 48 -> 34;
            case 49 -> 3;
            case 50 -> 7;
            case 51 -> 36;
            case 52 -> 1;
            case 53 -> 28;
            case 54 -> 8;
            case 55 -> 16;
            case 56 -> 22;
            case 57 -> 46;
            case 58 -> 31;
            case 59 -> 18;
            case 60 -> 20;
            case 61 -> 14;
            case 62 -> 19;
            default -> 51;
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
        Rusherhack$115.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "!D@m\u007f(=^B1e<-]\t a4+XSmd0>Z\t\u013d";
        objectArray[1] = "\u0018{2N\u0014\u0006\u0014s3\u0005]\u000e\b{1N9\u001a\u0014z\u001a\f\u0016\u0004\u001ez+";
        objectArray[2] = Boolean.TYPE;
        Rusherhack$115.d[2] = "java/lang/Boolean";
        objectArray[3] = "6j|\u001d4J6jkA8E,!k_8P+P9\u0001`\u001a";
        objectArray[4] = "o%\n\u0007\u0018%o%\u001d[\u0014*un\u001dE\u0014?r\u001fI\u0010G~";
        objectArray[5] = "w\u0015\u0019^c_|\u001a\b\u0011\u0002Qw\u0011\fK";
        objectArray[6] = "\u001a4P\u0016Og\u001a4GJCh\u0000\u007fGTC}\u0007\u000e\u0016\u0001\u0014>";
        objectArray[7] = "FN\n1_OFN\u001dmS@\\\u0005\u001dsSU[tI&\u0000\u0015";
        objectArray[8] = "+\f\u001b\u0016<\u0005'\u0004\u001a]u\r;\f\u0018\u0016\u0011\u0019'\r9Z1\u000f+\u0017";
        objectArray[9] = "\u0013!6B\u0003\u007f\u0018.'\r~g\u000b).D";
        objectArray[10] = Void.TYPE;
        Rusherhack$115.d[10] = "java/lang/Void";
        objectArray[11] = "N\u000e_L}TR\u0014]\u0010g@B\u0017\u0016\u0001cHD\u0012LL\u03cb";
        objectArray[12] = "s?k\u001dl\u00111}pWQ\u001d%\u007fpA=/q;*\u001chxt:a\u0016m\u0000tbr^QDw>u\u0016j\u0003pnk&";
        objectArray[13] = "aR\\6s\n/\u0013_Y\u04c7;e\u0003Y9o\u00019\u0014\u00046";
        objectArray[14] = "zBbf\u0013\t/\u0000i+qZ'Paz&\b\u007f\u0004:)q\u000fzF>+\u0018M8]t";
        objectArray[15] = "\u007fXKX\u001ab1\u0019H7\u0512Sx\u000b\u0003TR<8\n\u0013]hj\"\u000f\u000bMW#0\u0004J7";
        objectArray[16] = "zcN|a\u0018*#Rw_\u0288E%F-oU\"i\u0000#.d{a\r,n\u00037'\u0003m_";
        objectArray[17] = "f\u0013;BhP(R8-\u0438aa@sN \u000e!AcG\u001a";
        objectArray[18] = "%\\g\u007f\u0007SrVd48\u0005t@R~_\u0014uVvu8Rb\u001d:5_\u001e$\u0013{\u0004\u0006\u0016)\u001c;cJP']\n;\u0005\u0000hJ2n\u0005\tu,";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "9t2\u000fp\u0013~sb\u0011@Tb\u0010s\u0010!NjK1\u0010q\u00184,}V\u007fY\u0005";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$115.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$115.c[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$115.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$115.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$115.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$115.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$115.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$115.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$115.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$115.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$115.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$115.b(411743016484837L, 0L);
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
        Method method = Rusherhack$115.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$115.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$115.a(l, l2);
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
                clazz3 = Rusherhack$115.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$115.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$115.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$115.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$115.b(411743016484837L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$115.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$115.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$115.b(411743016484837L, 0L);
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
            if (c == 'T' || c == 'x' || c == 'f' || c == 'n') {
                field = Rusherhack$115.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$115.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$115.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$115" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$115.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


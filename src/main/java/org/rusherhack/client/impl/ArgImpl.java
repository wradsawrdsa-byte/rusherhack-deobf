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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.registry.EntityTypeRegistry;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl
implements IArg<class_1299<?>> {
    private static final long a = RusherhackImpl47.a(-3568774634427188084L, -7935470342618118108L, MethodHandles.lookup().lookupClass()).a(174419893377678L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    public class_1299<?> method57(CommandProcessingSink class_1299Array, String object) {
        class_1299<?>[] class_1299Array2;
        block4: {
            block5: {
                long l = a ^ 0x548A8C178DE4L;
                boolean bl = ArgImpl4.field42();
                ArgImpl c_18A6F8 = object2;
                Object object2 = object;
                object = c_18A6F8;
                class_1299Array2 = class_1299Array = EntityTypeRegistry.getEntityTypes((String)object2);
                try {
                    try {
                        if (!bl) break block4;
                        if (class_1299Array2.length != 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ArgImpl.a(class_1512);
                    }
                    throw new ArgumentException(c + (String)object2);
                }
                catch (class_151 class_1513) {
                    throw ArgImpl.a(class_1513);
                }
            }
            class_1299Array2 = class_1299Array;
        }
        return class_1299Array2[3 & 4];
    }

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        long l = a ^ 0x51041F725DC7L;
        ArgImpl c_18A6F8 = iterator;
        Iterator<String> iterator = object2;
        object2 = c_18A6F8;
        object = new ArrayList();
        boolean bl = ArgImpl4.field42();
        iterator = EntityTypeRegistry.ENTITY_TYPES.keySet().iterator();
        while (true) {
            block4: {
                boolean bl2;
                if (!iterator.hasNext()) break;
                String string2 = iterator.next();
                try {
                    bl2 = string2.contains(string.toLowerCase());
                    if (bl) {
                        if (!bl2) continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ArgImpl.a(class_1512);
                }
                bl2 = object.add(string2);
            }
            if (!bl) break;
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[27];
        e = new String[27];
        ArgImpl.b();
        long l = a ^ 0x2DE383774928L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00de\u00b7`\u00fbPW\u00d6\t\u0012\u00d2v\u00c5\u001e\u00a4\u0018\u00cd".getBytes("ISO-8859-1"));
                c = ArgImpl.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 55;
            case 1 -> 32;
            case 2 -> 19;
            case 3 -> 28;
            case 4 -> 9;
            case 5 -> 30;
            case 6 -> 59;
            case 7 -> 29;
            case 8 -> 62;
            case 9 -> 3;
            case 10 -> 14;
            case 11 -> 6;
            case 12 -> 51;
            case 13 -> 4;
            case 14 -> 26;
            case 15 -> 46;
            case 16 -> 54;
            case 17 -> 7;
            case 18 -> 48;
            case 19 -> 15;
            case 20 -> 56;
            case 21 -> 31;
            case 22 -> 2;
            case 23 -> 25;
            case 24 -> 43;
            case 25 -> 12;
            case 26 -> 21;
            case 27 -> 34;
            case 28 -> 23;
            case 29 -> 5;
            case 30 -> 24;
            case 31 -> 27;
            case 32 -> 37;
            case 33 -> 58;
            case 34 -> 18;
            case 35 -> 41;
            case 36 -> 40;
            case 37 -> 20;
            case 38 -> 1;
            case 39 -> 44;
            case 40 -> 17;
            case 41 -> 45;
            case 42 -> 42;
            case 43 -> 8;
            case 44 -> 22;
            case 45 -> 47;
            case 46 -> 10;
            case 47 -> 57;
            case 48 -> 39;
            case 49 -> 0;
            case 50 -> 49;
            case 51 -> 50;
            case 52 -> 61;
            case 53 -> 63;
            case 54 -> 33;
            case 55 -> 16;
            case 56 -> 36;
            case 57 -> 11;
            case 58 -> 52;
            case 59 -> 35;
            case 60 -> 60;
            case 61 -> 53;
            case 62 -> 38;
            default -> 13;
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
        ArgImpl.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "z[\u0011\u0004 2dS\u000bKB.cN";
        objectArray[1] = "6I\u001dvv\b=F\f9\u0017\u00066M\bc";
        objectArray[2] = Boolean.TYPE;
        ArgImpl.e[2] = "java/lang/Boolean";
        objectArray[3] = "w1F\tgwk+DU}c{(\u000fDyk}-U\ttrqmTS|nkmSBrkk7S^;Gv7HSlVa3Dupeq0UUl";
        objectArray[4] = "\fOo=\u0011)\u0012Gurr=\u0016";
        objectArray[5] = "\u001bQr\u0000/\u0004\u0005YhOH\u0005\u0014Be\u0015n\u0003";
        objectArray[6] = "8LJ$\u001fj3C[kbr DR\"";
        objectArray[7] = "\u000b{\u00179|\u000f\u0015s\rv\u0001\u001f\u0015";
        objectArray[8] = "\u0011||UD\r\rf~\t^\u0019\u001de5\u0018Z\u0011\u001b`oU_\u0015\u000eb5\u03db";
        objectArray[9] = "0~F\u00189?0~QD50*5QZ5%-D\u0003\u0003e";
        objectArray[10] = " ]XVj*<GZ\np>,D\u0011\u001bt6*AKVq2?C\u0011\u04dc";
        objectArray[11] = "$k&%7v/d7jZr/x\u0003!ho+d3!";
        objectArray[12] = "cDRRLLUaRR[\u0010YnH\u0019[\u000eY{Oh\tP\u00011\u0007";
        objectArray[13] = "dl8GaZxv:\u001b{Nhuq\n|]n0<\u0006~Bjp;Gc]d}:\u001a`Feyq*|Bf\u007f1\rC]d}:\u001a`Fey\f\u0000}D";
        objectArray[14] = ";-R\b$0;-ET(?!fEJ(*&\u0017\u0017\u0014p`";
        objectArray[15] = "JOi;l\u0007\tCzl\u0011X\u001cRYjm;LAi?\u007fZ\u001cY3e\u0011";
        objectArray[16] = "EEgyFO\u0002\u001enz \u001b\u0012SMx\\\u0015\u0003^\\oX\u0019\u0004/<z\u0010\u0004\u001fHqz^K\u007f\u001fx.EE\u0002Qcp\u001ct";
        objectArray[17] = "\u000b\tD\u0015z\u0011KIH\u001c\u0003\u001e6O\\\u0004l\u0015N\u001a\u0002Bzw\b\u0017F\u0017a\u000f]I\u0000\u0001\u0003";
        objectArray[18] = "Rm>k-u\u000ftpa\u0012\u00f5m?7s( T9>t,\u0018";
        objectArray[19] = ">\u0000M\u007f/\u001ds\u0000\u00030O\u0011e\u0002\u0001f.\u001cydM6/\u0004r\u000f\u0013c.\u0016\u0002]\u0006vuB;[\u000fqqz";
        objectArray[20] = "\u001aA o'\u0000B]`V/Q\u0016/ki=\u0001KAq8!=CTil~\u0004E]nhF";
        objectArray[21] = "KO)D/t\f\u0014 GI\u00027y\u000f\u007f\u0018\u0018-t\u0016n\u0012OJI%\u001f4s\tE6H";
        objectArray[22] = "\u0016Ny_\n_BI(_2TDU\u0000XBH-\u0017=L\b\f\u0014\u00114K\f4";
        objectArray[23] = "\ba\u0004n\u0019{Xy^4w{In\u0015?\u000b}O\u0003T6Hp\rh\u00001\u0019p5";
        objectArray[24] = "4\u0012\u0010s\u0001\u000b`\u0015As9\u0006b\u0002S\u0019B_tN\u001ewX\u000ehr";
        objectArray[25] = "\u000f\u001f-T`'B\u001fc\u001b\u0000<T?z[m:x\u0012fI\u0000|WKmDg1W\u0005\"$";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "\u001at\u0011^\"5Z4\u001dW[\u0530'=S\u000fclE1\rT5S\u001bh_C;4Vh\u0011\f[:Lv\u000b\bf-\\0U3";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl.d[n] = clazz = Class.forName(e[n]);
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
        Field field = ArgImpl.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl.f(79600834167828L, 0L);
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
        Method method = ArgImpl.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = ArgImpl.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl.f(79600834167828L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl.f(79600834167828L, 0L);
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
            if (c == '\u00c5' || c == '\u00d5' || c == '\u00d0' || c == '\u00fd') {
                field = ArgImpl.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ArgImpl.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T add(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


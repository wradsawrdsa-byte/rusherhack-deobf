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
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.impl.JsonSerializableImpl2;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl7
implements IArg<JsonSerializableImpl2> {
    private static final long a = RusherhackImpl47.a(-8638109915794246591L, -3117650965717413614L, MethodHandles.lookup().lookupClass()).a(101230044329294L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        long l = a ^ 0x478CE09E6B12L;
        ArgImpl7 c_98F851 = iterator;
        Iterator<JsonSerializableImpl2> iterator = object2;
        object2 = c_98F851;
        object = new ArrayList();
        boolean bl = ArgImpl4.string18();
        iterator = RusherhackImpl49.field381.field469().field131().iterator();
        while (true) {
            block4: {
                boolean bl2;
                if (!iterator.hasNext()) break;
                JsonSerializableImpl2 c_17A0D4 = iterator.next();
                try {
                    bl2 = c_17A0D4.getName().toLowerCase().contains(string.toLowerCase());
                    if (!bl) {
                        if (!bl2) continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ArgImpl7.a(class_1512);
                }
                bl2 = object.add(c_17A0D4.getName());
            }
            if (bl) break;
        }
        return object;
    }

    public JsonSerializableImpl2 field19(CommandProcessingSink object, String object2) {
        Object object3;
        block4: {
            block5: {
                long l = a ^ 0x7856A6E698BAL;
                boolean bl = ArgImpl4.string18();
                ArgImpl7 c_98F851 = object4;
                Object object4 = object2;
                object2 = c_98F851;
                object3 = object = RusherhackImpl49.field381.field469().method49((String)object4);
                try {
                    try {
                        if (bl) break block4;
                        if (object3 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ArgImpl7.a(class_1512);
                    }
                    throw new ArgumentException(c + (String)object4);
                }
                catch (class_151 class_1513) {
                    throw ArgImpl7.a(class_1513);
                }
            }
            object3 = object;
        }
        return object3;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[27];
        e = new String[27];
        ArgImpl7.b();
        long l = a ^ 0x582FB108486AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00a7\u00a2\u00ff\u00c8\u00b4+]I\u0095P<cTA\u00e8e".getBytes("ISO-8859-1"));
                c = ArgImpl7.a(byArray3).intern();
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
            case 0 -> 10;
            case 1 -> 13;
            case 2 -> 33;
            case 3 -> 20;
            case 4 -> 1;
            case 5 -> 57;
            case 6 -> 23;
            case 7 -> 19;
            case 8 -> 2;
            case 9 -> 54;
            case 10 -> 30;
            case 11 -> 29;
            case 12 -> 39;
            case 13 -> 40;
            case 14 -> 38;
            case 15 -> 50;
            case 16 -> 55;
            case 17 -> 51;
            case 18 -> 12;
            case 19 -> 28;
            case 20 -> 47;
            case 21 -> 7;
            case 22 -> 9;
            case 23 -> 36;
            case 24 -> 5;
            case 25 -> 61;
            case 26 -> 6;
            case 27 -> 44;
            case 28 -> 3;
            case 29 -> 49;
            case 30 -> 58;
            case 31 -> 56;
            case 32 -> 34;
            case 33 -> 11;
            case 34 -> 59;
            case 35 -> 62;
            case 36 -> 46;
            case 37 -> 16;
            case 38 -> 25;
            case 39 -> 18;
            case 40 -> 15;
            case 41 -> 63;
            case 42 -> 41;
            case 43 -> 45;
            case 44 -> 8;
            case 45 -> 60;
            case 46 -> 0;
            case 47 -> 37;
            case 48 -> 48;
            case 49 -> 52;
            case 50 -> 24;
            case 51 -> 21;
            case 52 -> 17;
            case 53 -> 43;
            case 54 -> 53;
            case 55 -> 27;
            case 56 -> 14;
            case 57 -> 42;
            case 58 -> 26;
            case 59 -> 22;
            case 60 -> 4;
            case 61 -> 31;
            case 62 -> 32;
            default -> 35;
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
        ArgImpl7.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "jNHY\u0012HvTJ\u0005\b\\fW\u0001\u0014\fT`R[Y\tPuP\u0001\u01dd";
        objectArray[1] = "==\u001b\r0I==\fQ<F'v\fO<S \u0007^\u0016l";
        objectArray[2] = "bXFf\u001fB~BD:\u0005VnA\u000f+\u0001^hDUf\u0004Z}F\u000f\u03e1";
        objectArray[3] = "\u0003\"\u0013tzV\u001d*\t;\u0018J\u001a7";
        objectArray[4] = "hF\u0019\u001fy\u0016t\\\u001bCc\u0002d_PRg\nbZ\n\u001f\u0454";
        objectArray[5] = "sxUR\u001eIxwD\u001d\u007fGs|@G";
        objectArray[6] = Boolean.TYPE;
        ArgImpl7.e[6] = "java/lang/Boolean";
        objectArray[7] = "E8>AV+[0$\u000e1*J+)T\u0017,";
        objectArray[8] = "\u001c\u001b\b\"Cs\u0017\u0014\u0019m>k\u0004\u0013\u0010$";
        objectArray[9] = "0+\u0001%ot,1\u0003yu`<2Hhqh:7\u0012%tl/5H\u01f0";
        objectArray[10] = "^/j8G\u0001U {w*\u0005U<O<\u0018\u0018Q \u007f<";
        objectArray[11] = ":\u0018X\u0012mg&\u0002ZNws6\u0001\u0011_s{0\u0004K\u0012v\u007f%\u0006\u0011\u0498";
        objectArray[12] = "JXc)u\u0016VBauo\u0002FA*dh\u0011@\u0004ghj\u000eDD`)w\u0011JIatt\nKM*Dh\u000eHKjcW\u0011JIatt\nKMWni\b";
        objectArray[13] = "6c\u0013\bdh>nSU\u001a\u0491\u000f>T\t |v{\u0010Vw\u000410\u0014\u0002gyma\u0001\u000b\u001a";
        objectArray[14] = "`;6\u0004jv&|Y\u0002Ph,*>W.v5,Y\u0016\"x9{'\b;~^";
        objectArray[15] = "^\u0017y\u000b5WV\u001a9VK\u015fgNbP E\u001e\u0013`\b*;";
        objectArray[16] = "\u001cr`8\u001e9\u0017/nx&\u0407'wo}B!K\u007fb=\u001f_";
        objectArray[17] = "w\u0016K\u0004\u001eU*\u0014\u0013\u000e`E!\u001ctT\u0006Qp\u0001\u000e\bYG.pH\n[G#\n\r\u0003\rRM";
        objectArray[18] = "~L\u0003^Ln1\u0010NO>x.\u0004C5\u0005x>INOY'(\u0017?";
        objectArray[19] = "\u00010p\"\u0014*Dt/ul/XNrg\u0001)tcnulm\u0005o/`\u0015(A0x\u0018";
        objectArray[20] = "G_:\u0016x-\u001a]b\u001c\u00065\u0001T\u007f\u0014z3\u000798E:?\u000fIw\u0019w.}";
        objectArray[21] = "++\u001d(Q]wz\b!,Oxg!/IM\u0015%]#\u0016Xl`\u0019|A ";
        objectArray[22] = "\b9\u001e{\u00071M}A,\u007f#Qe\u0007(\u001e.M\u0003D}\u0001,Tg\u0004:\u000e*6?\u001ez\u0014&Lz\u0017,\u0001H";
        objectArray[23] = "{\u000fRfIz4S\u001fw;j/L(`KvF\u000b\u000b6Pd<N\u0002`E\n";
        objectArray[24] = "%\u0013\u00068I\tcTi\u00easZd\r\u00000\u0012\u0006bS\u0013WMP~U\u0011.\b\u0014!\u0002iiC\u0010u\u0012\u00145\u0012\u0005|o";
        objectArray[25] = "VUb%^2]\blef\u039cmR2q^l\u000bYo\u007f\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "\u0007&0\u001cRWN\"=B,\u01167pe\u0019G\\M5lOR2";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl7.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl7.d[n] = clazz = Class.forName(e[n]);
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
        Field field = ArgImpl7.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl7.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl7.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl7.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl7.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl7.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl7.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl7.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl7.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl7.f(371929309032404L, 0L);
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
        Method method = ArgImpl7.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl7.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl7.e(l, l2);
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
                clazz3 = ArgImpl7.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl7.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl7.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl7.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl7.f(371929309032404L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl7.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl7.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl7.f(371929309032404L, 0L);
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
            if (c == '\u00f3' || c == 'c' || c == '\u00c6' || c == '\u00dd') {
                field = ArgImpl7.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl7.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ArgImpl7.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl7.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


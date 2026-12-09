/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class StringUtils {
    private static String[] field219;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static String toTitleCase(String stringArray) {
        StringBuilder stringBuilder;
        block4: {
            int n;
            long l = a ^ 0x295020B72125L;
            String[] stringArray2 = stringArray;
            stringArray2 = stringArray2.toLowerCase();
            stringArray2 = stringArray2.replace("$", "'");
            stringArray = stringArray2.split("[");
            StringBuilder stringBuilder2 = new StringBuilder();
            int n2 = Timer.string97();
            int n3 = stringArray.length;
            int n4 = n = 2 & 5;
            while (n4 < n3) {
                String string = stringArray[n];
                try {
                    ++n;
                    stringBuilder = stringBuilder2.append(string.substring(3 & 4, 5 >> 2).toUpperCase()).append(string.substring(3 >> 1)).append("'");
                    if (n2 != 0) {
                        n4 = n;
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw StringUtils.a(class_1512);
                }
            }
            stringBuilder = stringBuilder2;
        }
        return stringBuilder.toString().trim();
    }

    public static String $(String string) {
        long l = a ^ 0x435BFD64BD51L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (2 ^ 3);
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 2 << (4 ^ 5);
        int unused0 = 3 << 3 ^ 3;
        int n4 = n2;
        int n5 = 5 << 4 ^ (2 ^ 3);
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw StringUtils.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw StringUtils.a(class_1513);
        }
        return new String(cArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int levenshteinDistance(String string, String object) {
        int n;
        int n2;
        int n3;
        int[] nArray;
        char[] cArray;
        block13: {
            long l = a ^ 0x7F187D65D330L;
            String string2 = string;
            cArray = string2.toCharArray();
            char[] cArray2 = ((String)object).toCharArray();
            object = cArray2;
            nArray = new int[cArray2.length + (3 & 5)];
            n3 = Timer.field169();
            n = n2 = 2 & 5;
            try {
                try {
                    while (true) {
                        if (n >= ((Object)object).length + (3 & 5)) break;
                        int n4 = n2++;
                        nArray[n4] = n4;
                        n = n2;
                        if (n3 == 0) {
                            continue;
                        }
                        break block13;
                        break;
                    }
                }
                catch (class_151 class_1512) {
                    throw StringUtils.a(class_1512);
                }
            }
            catch (class_151 class_1513) {
                throw StringUtils.a(class_1513);
            }
            n = 1;
        }
        int n5 = n2 = n;
        while (true) {
            int[] nArray2;
            Object object2 = cArray.length + (2 ^ 3);
            block8: while (true) {
                int n6;
                int n7;
                block16: {
                    int n8;
                    block15: {
                        block14: {
                            if (n5 >= object2) break block14;
                            int[] nArray3 = new int[((Object)object).length + (3 >> 1)];
                            nArray2 = nArray3;
                            n8 = 3 & 5;
                            nArray3[3 >> 2] = n2;
                            if (n3 != 0) break block15;
                            n6 = n7 = n8;
                            break block16;
                        }
                        n8 = nArray[((Object)object).length];
                    }
                    return n8;
                }
                while (n6 < ((Object)object).length + (5 >> 2)) {
                    int n9 = nArray[n7] + (5 >> 2);
                    int n10 = nArray2[n7 - (3 & 5)] + (4 ^ 5);
                    int n11 = nArray[n7 - (3 >> 1)];
                    try {
                        n6 = cArray[n2 - (2 ^ 3)];
                        if (n3 != 0) continue;
                        object2 = object[n7 - (3 >> 1)];
                        if (n3 != 0) continue block8;
                    }
                    catch (class_151 class_1514) {
                        throw StringUtils.a(class_1514);
                    }
                    if (n6 != object2) {
                        ++n11;
                    }
                    nArray2[n7++] = Math.min(Math.min(n9, n10), n11);
                    n6 = n7;
                }
                break;
            }
            nArray = nArray2;
            n5 = ++n2;
        }
    }

    public static void field358(String[] stringArray) {
        field219 = stringArray;
    }

    public static String[] string155() {
        return field219;
    }

    static {
        a = RusherhackImpl47.a(169270005069117038L, 3370938764093426831L, MethodHandles.lookup().lookupClass()).a(239409565148520L);
        long l = a ^ 0x7A935ECAD55FL;
        b = new Object[37];
        c = new String[37];
        StringUtils.a();
        if (StringUtils.string155() == null) {
            StringUtils.a("z", (Object)new String[4], (long)3236664159177840302L, (long)l);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
            case 0 -> 26;
            case 1 -> 7;
            case 2 -> 4;
            case 3 -> 61;
            case 4 -> 46;
            case 5 -> 10;
            case 6 -> 44;
            case 7 -> 55;
            case 8 -> 32;
            case 9 -> 39;
            case 10 -> 62;
            case 11 -> 36;
            case 12 -> 33;
            case 13 -> 12;
            case 14 -> 59;
            case 15 -> 14;
            case 16 -> 48;
            case 17 -> 40;
            case 18 -> 28;
            case 19 -> 15;
            case 20 -> 13;
            case 21 -> 52;
            case 22 -> 38;
            case 23 -> 5;
            case 24 -> 9;
            case 25 -> 34;
            case 26 -> 56;
            case 27 -> 45;
            case 28 -> 43;
            case 29 -> 37;
            case 30 -> 25;
            case 31 -> 54;
            case 32 -> 20;
            case 33 -> 2;
            case 34 -> 27;
            case 35 -> 49;
            case 36 -> 0;
            case 37 -> 50;
            case 38 -> 23;
            case 39 -> 30;
            case 40 -> 1;
            case 41 -> 42;
            case 42 -> 22;
            case 43 -> 35;
            case 44 -> 8;
            case 45 -> 53;
            case 46 -> 11;
            case 47 -> 17;
            case 48 -> 58;
            case 49 -> 18;
            case 50 -> 21;
            case 51 -> 16;
            case 52 -> 41;
            case 53 -> 24;
            case 54 -> 47;
            case 55 -> 51;
            case 56 -> 60;
            case 57 -> 31;
            case 58 -> 3;
            case 59 -> 57;
            case 60 -> 63;
            case 61 -> 19;
            case 62 -> 29;
            default -> 6;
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
        StringUtils.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "$n05X[8t2iBO(wyxE\\.2\"oCB82\u0004oXG%{\u0002oCB8";
        objectArray[1] = "7=XgYIB\u001dShH\u0006?\u0005@oAOW";
        objectArray[2] = "Z\u007ffXOu/_mW^:RG~PWs:";
        objectArray[3] = Void.TYPE;
        StringUtils.c[3] = "java/lang/Void";
        objectArray[4] = "V\u0012gHw\u0010V\u0012p\u0014{\u001fLYp\n{\nK(\"S+";
        objectArray[5] = "b?x0R\u001d~%zlH\tn&1}O\u001ahcjjI\u0004~cKwM\r\u007f";
        objectArray[6] = Integer.TYPE;
        StringUtils.c[6] = "java/lang/Integer";
        objectArray[7] = "y\u0004!\u0003Uvr\u000b0L(na\f9\u0005";
        objectArray[8] = "\r\u000e";
        objectArray[9] = "\u001f\u0000AW\b\u0001\u0014\u000fP\u0018k\f\u0001\t";
        objectArray[10] = "/\u0006Co\u001b|Z&H`\n3'>[g\u0003zO";
        objectArray[11] = " ]U\fa\"+RDC\u001c:8UM\n\r;#PG\b=";
        objectArray[12] = "<cn%L! ylyV50z'hQ&6?kbP0}S`eZ\u00192\u007fhl[&\u0011pzn";
        objectArray[13] = "\u0000\u0010P\u001e$0\u000b\u001fAQI4\u000b\u0003u\u001a{)\u000f\u001fE\u001a";
        objectArray[14] = "\u0002wNk\u00193\u001emL7\u0003'\u000en\u0007&\u0007/\bk]k\n6\u0004+[ \u0005\"\bw\u0007\u0001\u0019'\u001aHF!\u000e";
        objectArray[15] = Character.TYPE;
        StringUtils.c[15] = "java/lang/Character";
        objectArray[16] = "Mb\u0015QmYFm\u0004\u001e\fWMf\u0000D";
        objectArray[17] = "\u0000XU\u0001Z\u0012\u0001[CxNtTD\u000eH\u0018\b\u000b\u000eU\u0002'N\u001c\u0007\u000fG[\u0011V\\Ex";
        objectArray[18] = "=0\u007fFuGyag\u0007JPx=~\u0003J\u0016i9&@&R8!g\u007fuJ? #\u0013/\u0011<(\u001f";
        objectArray[19] = "V\u0017K9\u0005e\u0012FSx:b\u000b\u0017QIF\tW\u0007YzDp\u0000@Tp:`\u001b\u000f\u0017ySq\t\u0001S\u0000";
        objectArray[20] = "\u000fnqjo2^)biU(X\u000fro42PT3|5m\u00008w--,?";
        objectArray[21] = "!QF$\u001e`w_\\}w\u01a2\u001a\fO3\r\u007fc[\b>\u0007\u0001";
        objectArray[22] = "_\u001d#\u007f\u001b\\\u001bL;>$L\u0018\u0015&F\u0019Y\u0002M|*]\b\u001a\fC";
        objectArray[23] = "R\u007f\u001b\u0003$B\u0016.\u0003B\u001bR\bR\u001cEvT$\u007f\u0000W\u001b\u0013\u0006vB\u0005wWWn\u0003:";
        objectArray[24] = "cn)^,T2):]\u0016[+,;Gz2n=6\u0018)^*l.Y\u0016\u0002i+)\u001bpS.8*!";
        objectArray[25] = "S\u00155\u0007.!\u0017D-F\u00116\u0013\u0016.Bk,\b\u0013U\u0002h?\u0014\u0002,U/2\u001e|iGc7\u0010\u0005>\u0000n=nA<^(r\u0002\u0005mFiM";
        objectArray[26] = "I` `\u0012N\r18!-^\u0013B 0Wk\u000es)(-\u001cOq;%KIOr}Y";
        objectArray[27] = "\t\u001f8~ObD\b'??*9P.\"\u00069U\u0014\u007f:G\u0006\u0004\u0004'{\u0000j@U?:?";
        objectArray[28] = "\"N\u0013~p&f\u001f\u000b?O0r_\u0017.$'\u001f\u0016\u0010?1/.L\u000e?3J.D\u000b9*{tZ\u000b;OwvGJx#3'_\u000bG";
        objectArray[29] = "3QeY@o2Rs \u0557\tb^0Y\u0001e8\u00053Q=";
        objectArray[30] = "q\u0010~\u001f\u001eb5Af^!j!\u001fqZA\u000ep\u0000l\\_w'GaV!";
        objectArray[31] = "\u000e~\u0006\u001a0z\u000f}\u0010c\u03db\u001c_qS\u001aqp\u0005*P\u0012M&\ra\u0005Y2&\u0003hRc";
        objectArray[32] = "2\u000e\\\u0010>*}\u0012K\u001b\u0006&m\r']\u007f1v\u0015^\n8<|k\u001b\u0018t9r\u0012L_y3\fW^\u0013|=u\u0000\u0019\u001evC";
        objectArray[33] = "KmA\u0010h$\u001dc[I\u0001\u0442p0H\u0007{;\tg\u000f\nqE";
        objectArray[34] = "C7+\fKy\u0007f3Mti\u0019\u00033M\u0019o570Xt(\u0017>r\n\u0018lF&35";
        objectArray[35] = "_A\u0010N\u0011P\u001b\u0010\b\u000f.G\u001fB\u000b\u000bT]\u0004GpKWN\u0018V\t\u001c\u0010C\u0012(M\u001eN\u0005]D\tOVDb";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "\\\u0004T\u0016fOMTU\u0018\u0016\u001b5\u0002\u0005\n/\bYFT\u0012n7\bV\fS)[L\u0007\u0014\u0012\u0016";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = StringUtils.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                StringUtils.b[n] = clazz = Class.forName(c[n]);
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
        Field field = StringUtils.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = StringUtils.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = StringUtils.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = StringUtils.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringUtils.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringUtils.a(clazz3, string2, clazz2)) != null) {
                    StringUtils.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringUtils.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringUtils.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringUtils.b(1142547268976754L, 0L);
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
        Method method = StringUtils.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = StringUtils.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = StringUtils.a(l, l2);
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
                clazz3 = StringUtils.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringUtils.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringUtils.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringUtils.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringUtils.b(1142547268976754L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringUtils.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringUtils.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringUtils.b(1142547268976754L, 0L);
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
            if (c == 'g' || c == '\u00d1' || c == '\u00b5' || c == 'r') {
                field = StringUtils.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = StringUtils.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = StringUtils.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/utils/StringUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(StringUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T replace(Object... args) {
        return null;
    }
    private static <T> T split(Object... args) {
        return null;
    }
}


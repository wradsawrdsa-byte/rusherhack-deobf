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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$275
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$275[] g;
    public static final /* enum */ Rusherhack$275 OFF;
    public static final /* enum */ Rusherhack$275 PULL;
    public static final /* enum */ Rusherhack$275 PUT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$275[] field524() {
        long l = a ^ 0x2D00D9C22536L;
        Rusherhack$275[] enum_C86783Array = new Rusherhack$275[3];
        enum_C86783Array[3 ^ 3] = PULL;
        enum_C86783Array[2 ^ 3] = PUT;
        enum_C86783Array[2] = OFF;
        return enum_C86783Array;
    }

    private Rusherhack$275() {
        int n2 = n;
        Rusherhack$275 enum_C86783 = this;
    }

    public static Rusherhack$275 valueOf(String string) {
        long l = a ^ 0x549CB4F94AAFL;
        return (Rusherhack$275)((Object)Rusherhack$275.a("\u00c6", Rusherhack$275.class, (Object)string, (long)4638134970143050087L, (long)l));
    }

    public static Rusherhack$275[] values() {
        long l = a ^ 0x1DD46E258577L;
        return (Rusherhack$275[])g.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(8773290510799368174L, 8584681764340302523L, MethodHandles.lookup().lookupClass()).a(130902839242480L);
        long l = a ^ 0x3A397337520AL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$275.a();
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
        String string = "zLB\u001b\u00d7J\u00a9\u00ae\b\u00f3\u00a3L\u00cd\u0086'\u00d3K\b%\u0016\u00de\u0088\u0086=\u00e4\u00e5";
        int n2 = "zLB\u001b\u00d7J\u00a9\u00ae\b\u00f3\u00a3L\u00cd\u0086'\u00d3K\b%\u0016\u00de\u0088\u0086=\u00e4\u00e5".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$275.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                PULL = new Rusherhack$275();
                PUT = new Rusherhack$275();
                OFF = new Rusherhack$275();
                g = Rusherhack$275.field524();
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
            case 0 -> 38;
            case 1 -> 28;
            case 2 -> 8;
            case 3 -> 42;
            case 4 -> 49;
            case 5 -> 47;
            case 6 -> 0;
            case 7 -> 40;
            case 8 -> 24;
            case 9 -> 58;
            case 10 -> 12;
            case 11 -> 18;
            case 12 -> 9;
            case 13 -> 23;
            case 14 -> 53;
            case 15 -> 61;
            case 16 -> 22;
            case 17 -> 5;
            case 18 -> 48;
            case 19 -> 62;
            case 20 -> 54;
            case 21 -> 60;
            case 22 -> 39;
            case 23 -> 19;
            case 24 -> 41;
            case 25 -> 11;
            case 26 -> 32;
            case 27 -> 59;
            case 28 -> 13;
            case 29 -> 45;
            case 30 -> 34;
            case 31 -> 16;
            case 32 -> 56;
            case 33 -> 3;
            case 34 -> 4;
            case 35 -> 20;
            case 36 -> 31;
            case 37 -> 37;
            case 38 -> 7;
            case 39 -> 10;
            case 40 -> 25;
            case 41 -> 1;
            case 42 -> 29;
            case 43 -> 15;
            case 44 -> 21;
            case 45 -> 35;
            case 46 -> 63;
            case 47 -> 33;
            case 48 -> 6;
            case 49 -> 14;
            case 50 -> 46;
            case 51 -> 52;
            case 52 -> 57;
            case 53 -> 26;
            case 54 -> 51;
            case 55 -> 50;
            case 56 -> 27;
            case 57 -> 44;
            case 58 -> 2;
            case 59 -> 17;
            case 60 -> 36;
            case 61 -> 30;
            case 62 -> 43;
            default -> 55;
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
        Rusherhack$275.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "~\u001e\bU)Sb\u0004\n\t3Gr\u0007A\u00187Ot\u0002\u001bU2Ka\u0000A\u0224";
        objectArray[1] = "\u0005\u0004\u001f\u007f\f\u0016,=\u0003e\u000eJ6)\u0013fE[2!\u0015c\u001f\u00167%\u0000aE\u0267e";
        objectArray[2] = "^M\t3y$wt\u0015){xm`\u0005*0iih\u0003/j$ll\u0016-0\u0255>";
        objectArray[3] = "Xh${F'Dr&'\\3Tqm6[ R4-:@;Qs 4@;Xtm!M\"R4\r:@;Qs 4@;Xt";
        objectArray[4] = " 5\u0000D~D+:\u0011\u000b\u0003\\8=\u0018B";
        objectArray[5] = "#\"-*\b#?8/v\u00127/;dg\u0015$)~)k\u0017;->.*\u001b$+%'a\u0014\"b\u0003>v\u00138+\u0013+t\u000e#>5";
        objectArray[6] = "\u0006/`gx\u000b\r q(\u0013\t\u0019#";
        objectArray[7] = ".n[*R?%aJe??%|^";
        objectArray[8] = "No\bY]]E`\u0019\u0016<SNk\u001dL";
        objectArray[9] = "\u0018\u0007\u000fp^w\u0019P\u0017LK\u0005\u001eS\b2Xt\u001aX\u0007r";
        objectArray[10] = "`\\4$\u001f?a\u000b,\u0018=\u0010\u0003ei!\u0007q%\u0017hv\u001f";
        objectArray[11] = "\u0017\u001b8)4\t\u0016L \u0015\u04f3{\u0011O?k2\n\u0015D0+N";
        objectArray[12] = "\f9D~VyV3\u001c\u007f/)68UeE|\fbI8W\u0005\fpFnV?Vl\u001b|/";
        objectArray[13] = "|\u0007L~xy|\u0003S;\u0013dG]N!y1}\u0007R|kH}\u0015]*jr'\t\u00008\u0013";
        objectArray[14] = "[VyuTg\u0005\u001f{0eb\u000e\u0002gg\"rg[s2ZaY\u0007fo\u0003\u001c]\u0014{`\u001c&\u0007\b&re W\u0005e;\u001e~\u001e\u0007 \n";
        objectArray[15] = "jG\u0012>S.k\u0010\n\u0002q\u0001\u0011:p=\u0010>i\u0004\u0002<G&";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "%Q8$|v$\u0006 \u0018AJThe!d8`\u001adv|";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$275.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$275.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$275.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$275.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$275.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$275.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$275.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$275.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$275.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$275.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$275.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$275.b(627598715212902L, 0L);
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
        Method method = Rusherhack$275.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$275.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$275.a(l, l2);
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
                clazz3 = Rusherhack$275.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$275.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$275.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$275.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$275.b(627598715212902L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$275.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$275.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$275.b(627598715212902L, 0L);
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
            if (c == 'n' || c == 'O' || c == '\u00ce' || c == 'h') {
                field = Rusherhack$275.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$275.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$275.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$275" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$275.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


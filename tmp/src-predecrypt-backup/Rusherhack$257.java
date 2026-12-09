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

public final class Rusherhack$257
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$257[] field279;
    public static final /* enum */ Rusherhack$257 WHITELIST;
    public static final /* enum */ Rusherhack$257 ALL;
    public static final /* enum */ Rusherhack$257 BLACKLIST;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$257[] string65() {
        long l = a ^ 0x2CAFA557E5D0L;
        Rusherhack$257[] enum_ABE000Array = new Rusherhack$257[3];
        enum_ABE000Array[3 & 4] = ALL;
        enum_ABE000Array[4 ^ 5] = WHITELIST;
        enum_ABE000Array[2] = BLACKLIST;
        return enum_ABE000Array;
    }

    public static Rusherhack$257[] values() {
        long l = a ^ 0x41A30435D131L;
        return (Rusherhack$257[])field279.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-5782023843198688698L, -1934549339226104353L, MethodHandles.lookup().lookupClass()).a(72049447979338L);
        long l = a ^ 0x5DD34ABBAF83L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$257.a();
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
        String string = "\u00b5\u008d\u001a09\u00a2!\u00f8\u00102~\u00015\u0002\u00ee\u00ff\u00fa\u00e7\\vS\u00c9%\u0097D\u0010\u00ea-\u00b6sKn\u009a+k\u0087\u00acV>O\u00fa\u0012";
        int n2 = "\u00b5\u008d\u001a09\u00a2!\u00f8\u00102~\u00015\u0002\u00ee\u00ff\u00fa\u00e7\\vS\u00c9%\u0097D\u0010\u00ea-\u00b6sKn\u009a+k\u0087\u00acV>O\u00fa\u0012".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$257.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ALL = new Rusherhack$257();
                WHITELIST = new Rusherhack$257();
                BLACKLIST = new Rusherhack$257();
                field279 = Rusherhack$257.string65();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$257() {
        int n2 = n;
        Rusherhack$257 enum_ABE000 = this;
    }

    public static Rusherhack$257 valueOf(String string) {
        long l = a ^ 0x1D45B96990A4L;
        return (Rusherhack$257)((Object)Rusherhack$257.a("B", Rusherhack$257.class, (Object)string, (long)-7206903651327341819L, (long)l));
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
            case 0 -> 53;
            case 1 -> 24;
            case 2 -> 57;
            case 3 -> 11;
            case 4 -> 8;
            case 5 -> 35;
            case 6 -> 52;
            case 7 -> 9;
            case 8 -> 25;
            case 9 -> 19;
            case 10 -> 18;
            case 11 -> 27;
            case 12 -> 38;
            case 13 -> 47;
            case 14 -> 30;
            case 15 -> 7;
            case 16 -> 14;
            case 17 -> 26;
            case 18 -> 42;
            case 19 -> 33;
            case 20 -> 61;
            case 21 -> 37;
            case 22 -> 43;
            case 23 -> 21;
            case 24 -> 51;
            case 25 -> 16;
            case 26 -> 48;
            case 27 -> 44;
            case 28 -> 28;
            case 29 -> 56;
            case 30 -> 62;
            case 31 -> 6;
            case 32 -> 3;
            case 33 -> 5;
            case 34 -> 32;
            case 35 -> 20;
            case 36 -> 22;
            case 37 -> 58;
            case 38 -> 39;
            case 39 -> 40;
            case 40 -> 12;
            case 41 -> 4;
            case 42 -> 55;
            case 43 -> 13;
            case 44 -> 2;
            case 45 -> 45;
            case 46 -> 46;
            case 47 -> 0;
            case 48 -> 63;
            case 49 -> 17;
            case 50 -> 15;
            case 51 -> 29;
            case 52 -> 36;
            case 53 -> 50;
            case 54 -> 54;
            case 55 -> 34;
            case 56 -> 10;
            case 57 -> 59;
            case 58 -> 49;
            case 59 -> 1;
            case 60 -> 60;
            case 61 -> 23;
            case 62 -> 41;
            default -> 31;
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
        Rusherhack$257.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "?\u001888ev4\u0017)w\u000et \u0014";
        objectArray[1] = "\u0013s9\u000eN]\u0018|(A#]\u0018a<";
        objectArray[2] = "\":\"3lh)53|\u0011p:2:5";
        objectArray[3] = "\\\u0007Se\u0000s@\u001dQ9\u001agP\u001e\u001a(\u001eoV\u001b@e\u001bkC\u0019\u001a\u01c1";
        objectArray[4] = "\u0012z4E2.\u000e`6\u0019(:\u001ec}\b,2\u0018f'E)6\rd}\u0019%5\u0019m!E\u0561";
        objectArray[5] = ":cA`\u0006D&yC<\u001cP6z\b-\u001bC0?S:\u001d]&?k/\u0000Y\u0000eO\"\u0007";
        objectArray[6] = "t\u0001,\u007fEy]80eG%G, f\f4C$&cVyF 3a\f\u01dd\u0014";
        objectArray[7] = "ib_W\u0003N@[CM\u0001\u0012ZOSNJ\u0003^GUK\u0010N[C@IJ\u01ea\t";
        objectArray[8] = "]\u0004k1ZwV\u000bz~;y]\u0000~$";
        objectArray[9] = "XAzwg6S\u0011q6\u0017\u0232b\u0012??v;\u0018_\u007fu.";
        objectArray[10] = "Xwy:|AHgw\nk\u0019]kvM{pHoce*\u001f]-d\n,\u0012A/%wv\u0013Z&\u001bkt\u0012\t\u007f*{d\u001c9";
        objectArray[11] = "i\u001ecx\u001a\u0001bNh9j2\u00130\u0005\u000f.,\b-Yx\u0005Wi\u00015sU\\(";
        objectArray[12] = "5G\u0010\f$|cIDVF\u01f2\u000f\u000fH\u0011\u007f rUI\nv\u001e6TRPxclUIYF";
        objectArray[13] = "#N\u001eEJ'(\u001e\u0015\u0004:\u0002]e$EUq#QHN\u0005zb";
        objectArray[14] = "Kj x!X@:+9Q~5LQ\u0001\u0015u*Y\u001ax>\u000eKuvsn\u0005\n";
        objectArray[15] = "('GD\u0017h}t\u0004\u001d&#\u0014&Y\u0005\u001f1i|X\u001e\u0016\u000f-}CD\u0018rw|XM&";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "ES,``8N\u0003'!\u0010\u0223\u007f\u0000i(q5\u0005M)b)T";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$257.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$257.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$257.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$257.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$257.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$257.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$257.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$257.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$257.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$257.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$257.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$257.b(623634781557194L, 0L);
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
        Method method = Rusherhack$257.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$257.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$257.a(l, l2);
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
                clazz3 = Rusherhack$257.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$257.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$257.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$257.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$257.b(623634781557194L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$257.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$257.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$257.b(623634781557194L, 0L);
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
            if (c == '\u00c8' || c == '\u00ea' || c == '\u00c9' || c == '\u00ed') {
                field = Rusherhack$257.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$257.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$257.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$257" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$257.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


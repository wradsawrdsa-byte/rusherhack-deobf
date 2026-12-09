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

public final class Rusherhack$259
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$259[] field275;
    public static final /* enum */ Rusherhack$259 FORTUNE;
    public static final /* enum */ Rusherhack$259 SILKTOUCH;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$259[] field51() {
        long l = a ^ 0x5A877070CEDFL;
        Rusherhack$259[] enum_B06BDEArray = new Rusherhack$259[2];
        enum_B06BDEArray[5 >> 3] = SILKTOUCH;
        enum_B06BDEArray[3 & 5] = FORTUNE;
        return enum_B06BDEArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-5095091104575904301L, -4506967636764782566L, MethodHandles.lookup().lookupClass()).a(68469412925067L);
        long l = a ^ 0x6FE275B7C34EL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$259.a();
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
        String string = "\u009a\u0010\u00b9\u00a7\u00d4\"\u00bf\u00aa\u0010\u0085\u00a3\u00c4\u0000\u000b\u00b7\u00c00\u00e1\u00ad\u001e[\u0006\u00fe\u00bc&";
        int n2 = "\u009a\u0010\u00b9\u00a7\u00d4\"\u00bf\u00aa\u0010\u0085\u00a3\u00c4\u0000\u000b\u00b7\u00c00\u00e1\u00ad\u001e[\u0006\u00fe\u00bc&".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$259.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                SILKTOUCH = new Rusherhack$259();
                FORTUNE = new Rusherhack$259();
                field275 = Rusherhack$259.field51();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$259[] values() {
        long l = a ^ 0x56283667CAA3L;
        return (Rusherhack$259[])field275.clone();
    }

    public static Rusherhack$259 valueOf(String string) {
        long l = a ^ 0x7DFCFD67EBDL;
        return (Rusherhack$259)((Object)Rusherhack$259.a("S", Rusherhack$259.class, (Object)string, (long)2509016291944714388L, (long)l));
    }

    private Rusherhack$259() {
        int n2 = n;
        Rusherhack$259 enum_B06BDE = this;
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
            case 0 -> 0;
            case 1 -> 53;
            case 2 -> 8;
            case 3 -> 27;
            case 4 -> 32;
            case 5 -> 41;
            case 6 -> 55;
            case 7 -> 4;
            case 8 -> 10;
            case 9 -> 43;
            case 10 -> 18;
            case 11 -> 40;
            case 12 -> 19;
            case 13 -> 29;
            case 14 -> 5;
            case 15 -> 30;
            case 16 -> 50;
            case 17 -> 48;
            case 18 -> 35;
            case 19 -> 44;
            case 20 -> 61;
            case 21 -> 26;
            case 22 -> 7;
            case 23 -> 11;
            case 24 -> 46;
            case 25 -> 15;
            case 26 -> 42;
            case 27 -> 56;
            case 28 -> 17;
            case 29 -> 13;
            case 30 -> 57;
            case 31 -> 62;
            case 32 -> 54;
            case 33 -> 52;
            case 34 -> 1;
            case 35 -> 47;
            case 36 -> 21;
            case 37 -> 59;
            case 38 -> 2;
            case 39 -> 60;
            case 40 -> 22;
            case 41 -> 16;
            case 42 -> 36;
            case 43 -> 34;
            case 44 -> 38;
            case 45 -> 49;
            case 46 -> 51;
            case 47 -> 63;
            case 48 -> 24;
            case 49 -> 12;
            case 50 -> 28;
            case 51 -> 3;
            case 52 -> 23;
            case 53 -> 58;
            case 54 -> 37;
            case 55 -> 20;
            case 56 -> 25;
            case 57 -> 6;
            case 58 -> 39;
            case 59 -> 33;
            case 60 -> 9;
            case 61 -> 31;
            case 62 -> 14;
            default -> 45;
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
        Rusherhack$259.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "~<=c\u0017\u007fb&??\rkr%t.\tct .c\u0004zx`/$K}x >\"\u0012$F'4)\n}G'?:-k\u007f*6(\u0017Hp=?";
        objectArray[1] = "`I\u007fXA\u001bkFn\u0017<\u0003xAg^";
        objectArray[2] = "aQT\u000ekg}KVRqsmH\u001dCu{kMG\u000exbg\rUExf{QV\u000ez}cNRN}<oQT\u000e[~a@Xr|tkQVNzw";
        objectArray[3] = "f0w<.hz*u`4|j)>q0tl,d<5py.>\u01c0";
        objectArray[4] = "tckD;+]Zw^9wGNg]rfCFaX(+FBtZr\u01d7\u0014";
        objectArray[5] = "v[\u000e~\"-}T\u001f1I/iW";
        objectArray[6] = "qU\u0015s=\"zZ\u0004<P\"zG\u0010";
        objectArray[7] = "p?:=]LY\u0006&'_\u0010C\u00126$\u0014\u0001G\u001a0!NLB\u001e%#\u0014\u01b0\u0010";
        objectArray[8] = "N\u0003W\u0005n/E\fFJ\u000f!N\u0007B\u0010";
        objectArray[9] = "ZuLdJr\u0000z\\\u007f*\u00b4`,\\9\u00104\\q\u0007;\u0017L";
        objectArray[10] = "\u000fFKe:_UI[~Z/rxmZ\u001c,5\u0018U}8\u0001\u000bBZm#";
        objectArray[11] = "\u0005^E+*AA\u001bTjDYWDQ|\u0003I>\u001cGq!\u0017O\u001d\u0012a:'D\u001fPm}MLPN\u0011\u007fYW\u001aBw;\u001cF[,";
        objectArray[12] = "oy,\u001fI.5v<\u0004)\u0241U <B\u0013hi}g@\u0014";
        objectArray[13] = "\b\u0014\u0000\t0gR\u001b\u0010\u0012P\u0002s497\u0017\u0004y0zQ4#P\u0010D\u000b;3K";
        objectArray[14] = "\tAz\nKQ\u0006\u0015bm\ri\u0016E`\u0011\u0018\u0003\u001e\n~m[V\u0010\u0006%\u0007S\u0019\u000ez";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "m@E\ro\u00034NN\u0000\u0000\u0012TK\n\u001e|\u0007>CE\u0000\u0000DkMI[jL$S5";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$259.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$259.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$259.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$259.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$259.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$259.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$259.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$259.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$259.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$259.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$259.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$259.b(573286416852043L, 0L);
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
        Method method = Rusherhack$259.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$259.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$259.a(l, l2);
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
                clazz3 = Rusherhack$259.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$259.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$259.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$259.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$259.b(573286416852043L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$259.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$259.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$259.b(573286416852043L, 0L);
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
            if (c == '\u00ec' || c == 'M' || c == '\u00ce' || c == 'X') {
                field = Rusherhack$259.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$259.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$259.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$259" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$259.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


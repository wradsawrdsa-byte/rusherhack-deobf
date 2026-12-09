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

public final class Rusherhack$311
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$311 NORMAL;
    public static final /* enum */ Rusherhack$311 CREATIVE;
    private static final /* synthetic */ Rusherhack$311[] invoke18;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-682239181851912056L, -5353777705038244861L, MethodHandles.lookup().lookupClass()).a(224287913230415L);
        long l = a ^ 0x6E41B0B44B13L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$311.a();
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
        String string = "\u00ad\u00eaS+\u00a6\"\u0003\u0092^\u00dc.M/Lf\u0090\b\u00fa,\u001e\u00d8\u00cc\b|\u0094";
        int n2 = "\u00ad\u00eaS+\u00a6\"\u0003\u0092^\u00dc.M/Lf\u0090\b\u00fa,\u001e\u00d8\u00cc\b|\u0094".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$311.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$311();
                CREATIVE = new Rusherhack$311();
                invoke18 = Rusherhack$311.string102();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$311[] values() {
        long l = a ^ 0x6296EDFA53B2L;
        return (Rusherhack$311[])invoke18.clone();
    }

    private Rusherhack$311() {
        int n2 = n;
        Rusherhack$311 enum_F51D30 = this;
    }

    public static Rusherhack$311 valueOf(String string) {
        long l = a ^ 0x103629FE335EL;
        return (Rusherhack$311)((Object)Rusherhack$311.a("\u00f4", Rusherhack$311.class, (Object)string, (long)5629175140246394552L, (long)l));
    }

    private static /* synthetic */ Rusherhack$311[] string102() {
        long l = a ^ 0x2739122DDC3CL;
        Rusherhack$311[] enum_F51D30Array = new Rusherhack$311[2];
        enum_F51D30Array[3 & 4] = NORMAL;
        enum_F51D30Array[4 ^ 5] = CREATIVE;
        return enum_F51D30Array;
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
            case 0 -> 36;
            case 1 -> 14;
            case 2 -> 15;
            case 3 -> 27;
            case 4 -> 3;
            case 5 -> 19;
            case 6 -> 13;
            case 7 -> 9;
            case 8 -> 28;
            case 9 -> 54;
            case 10 -> 29;
            case 11 -> 58;
            case 12 -> 11;
            case 13 -> 22;
            case 14 -> 23;
            case 15 -> 8;
            case 16 -> 40;
            case 17 -> 47;
            case 18 -> 43;
            case 19 -> 56;
            case 20 -> 7;
            case 21 -> 34;
            case 22 -> 62;
            case 23 -> 1;
            case 24 -> 52;
            case 25 -> 6;
            case 26 -> 55;
            case 27 -> 26;
            case 28 -> 21;
            case 29 -> 12;
            case 30 -> 33;
            case 31 -> 49;
            case 32 -> 44;
            case 33 -> 63;
            case 34 -> 0;
            case 35 -> 24;
            case 36 -> 30;
            case 37 -> 51;
            case 38 -> 41;
            case 39 -> 38;
            case 40 -> 46;
            case 41 -> 45;
            case 42 -> 50;
            case 43 -> 10;
            case 44 -> 4;
            case 45 -> 35;
            case 46 -> 32;
            case 47 -> 31;
            case 48 -> 60;
            case 49 -> 16;
            case 50 -> 2;
            case 51 -> 53;
            case 52 -> 42;
            case 53 -> 37;
            case 54 -> 61;
            case 55 -> 20;
            case 56 -> 39;
            case 57 -> 25;
            case 58 -> 57;
            case 59 -> 59;
            case 60 -> 17;
            case 61 -> 18;
            case 62 -> 48;
            default -> 5;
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
        Rusherhack$311.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "OT\\h!8SN^4;,CM\u0015%<?E\bX)> AH_h65CCK2:\"NU\u0015\u0002:>PGO%;\bXE^6'$OH";
        objectArray[1] = "GsV(AaL|Gg<y_{N.";
        objectArray[2] = "\u0019n!\nh7\u0005t#Vr#\u0015whGv+\u0013r2\n\u03de";
        objectArray[3] = "NwtOgXRmv\u0013}LBn=\u0002yDDkgO|@Qi=\u01c1";
        objectArray[4] = "\b\u00182:\fu!!. \u000e);5>#E8?=8&\u001fu:9-$E\u01fbh";
        objectArray[5] = "brw\u001bb$KKk\u0001`xQ_{\u0002+iUW}\u0007q$PSh\u0005+\u01aa\u0002";
        objectArray[6] = "r.\u001fJ\u0018xy!\u000e\u0005szm\"";
        objectArray[7] = "D$Fx\u001f#O+W7r#O6C";
        objectArray[8] = ">2<'[\\5=-h:R>6)2";
        objectArray[9] = "s\b!A5U$WpG_q\u0013*Vx\u001ed\u0004g%Ka_#\br\u00140Y";
        objectArray[10] = "O\u001bX-Kq\u0018D\t+!\u013buH[%B.IM\u001e(\u001e";
        objectArray[11] = "_\u0012!I\u0017\u000f[\u001c'Q~\u001f\n\u0013aE9\u000fcJ!\u0019\u0011\u0005\u0006\u0007mJFa\u001b\u0005rV\u0013\u0003\u0007Kx(B\u0004^\u0016uFF\nX\u000e\u001c";
        objectArray[12] = "Sk *A\u000b\u00044q,+\".^[\u0006odSk *A\u000b\u00044q,";
        objectArray[13] = "\u000bnV[|TVv\u001f\u0004\u0006\u02862dVTx\u0007Px\u0018^\u0006\u0012@rZWd\u000e\u000ex$";
        objectArray[14] = "\r\u001eR0h\u001a\u001e@\t[!y\u0014]\u0001%`\u001b\b\u0013\u000b[u\u000b\u0002Q\u00029iE\b/";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "~`\u0007_f=)?VY\f\u047dD3\u0004Wobx6AZ3R";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$311.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$311.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$311.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$311.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$311.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$311.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$311.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$311.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$311.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$311.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$311.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$311.b(611812999436266L, 0L);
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
        Method method = Rusherhack$311.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$311.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$311.a(l, l2);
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
                clazz3 = Rusherhack$311.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$311.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$311.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$311.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$311.b(611812999436266L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$311.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$311.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$311.b(611812999436266L, 0L);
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
            if (c == 'i' || c == 'd' || c == '\u00a5' || c == '\u00d0') {
                field = Rusherhack$311.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$311.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$311.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$311" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$311.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


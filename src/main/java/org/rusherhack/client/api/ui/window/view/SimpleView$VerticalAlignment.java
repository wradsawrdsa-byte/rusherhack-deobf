/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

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

public final class SimpleView$VerticalAlignment
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ SimpleView$VerticalAlignment BOTTOM;
    public static final /* enum */ SimpleView$VerticalAlignment TOP;
    private static final /* synthetic */ SimpleView$VerticalAlignment[] field300;
    public static final /* enum */ SimpleView$VerticalAlignment CENTER;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ SimpleView$VerticalAlignment[] field365() {
        long l = a ^ 0x1B8082E63066L;
        SimpleView$VerticalAlignment[] simpleView$VerticalAlignmentArray = new SimpleView$VerticalAlignment[3];
        simpleView$VerticalAlignmentArray[3 & 4] = TOP;
        simpleView$VerticalAlignmentArray[3 >> 1] = CENTER;
        simpleView$VerticalAlignmentArray[2] = BOTTOM;
        return simpleView$VerticalAlignmentArray;
    }

    public static SimpleView$VerticalAlignment valueOf(String string) {
        long l = a ^ 0x437B69143CA0L;
        return (SimpleView$VerticalAlignment)((Object)SimpleView$VerticalAlignment.a("\u00c2", SimpleView$VerticalAlignment.class, (Object)string, (long)-6985925373140908644L, (long)l));
    }

    private SimpleView$VerticalAlignment() {
        int n2 = n;
        SimpleView$VerticalAlignment simpleView$VerticalAlignment = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-1432807349809255802L, -5111091979736739880L, MethodHandles.lookup().lookupClass()).a(216178972476234L);
        long l = a ^ 0x3F2C171F7314L;
        b = new Object[17];
        c = new String[17];
        SimpleView$VerticalAlignment.a();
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
        String string = "!\u00fe\u008e\u009ec\u00b8\u00e5\u00eb\b\u00bb?X\u00eaZ\u0098\u008eN\b\u0005\\d\u0086\u00d3\u00b5\u0092\u0080";
        int n2 = "!\u00fe\u008e\u009ec\u00b8\u00e5\u00eb\b\u00bb?X\u00eaZ\u0098\u008eN\b\u0005\\d\u0086\u00d3\u00b5\u0092\u0080".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = SimpleView$VerticalAlignment.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                TOP = new SimpleView$VerticalAlignment();
                CENTER = new SimpleView$VerticalAlignment();
                BOTTOM = new SimpleView$VerticalAlignment();
                field300 = SimpleView$VerticalAlignment.field365();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static SimpleView$VerticalAlignment[] values() {
        long l = a ^ 0x43371B4A607CL;
        return (SimpleView$VerticalAlignment[])field300.clone();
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
            case 0 -> 23;
            case 1 -> 46;
            case 2 -> 45;
            case 3 -> 52;
            case 4 -> 28;
            case 5 -> 58;
            case 6 -> 22;
            case 7 -> 16;
            case 8 -> 14;
            case 9 -> 41;
            case 10 -> 17;
            case 11 -> 57;
            case 12 -> 49;
            case 13 -> 55;
            case 14 -> 30;
            case 15 -> 59;
            case 16 -> 37;
            case 17 -> 50;
            case 18 -> 35;
            case 19 -> 21;
            case 20 -> 18;
            case 21 -> 53;
            case 22 -> 36;
            case 23 -> 8;
            case 24 -> 20;
            case 25 -> 34;
            case 26 -> 63;
            case 27 -> 25;
            case 28 -> 24;
            case 29 -> 0;
            case 30 -> 27;
            case 31 -> 33;
            case 32 -> 13;
            case 33 -> 51;
            case 34 -> 7;
            case 35 -> 12;
            case 36 -> 10;
            case 37 -> 19;
            case 38 -> 3;
            case 39 -> 48;
            case 40 -> 38;
            case 41 -> 5;
            case 42 -> 4;
            case 43 -> 60;
            case 44 -> 6;
            case 45 -> 42;
            case 46 -> 40;
            case 47 -> 44;
            case 48 -> 31;
            case 49 -> 2;
            case 50 -> 15;
            case 51 -> 39;
            case 52 -> 43;
            case 53 -> 32;
            case 54 -> 54;
            case 55 -> 9;
            case 56 -> 47;
            case 57 -> 29;
            case 58 -> 11;
            case 59 -> 62;
            case 60 -> 61;
            case 61 -> 26;
            case 62 -> 1;
            default -> 56;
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
        SimpleView$VerticalAlignment.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "'S{l\u001b+,\\j#p)8_";
        objectArray[1] = "%t/\u007f#\u001c.{>0N\u001c.f*";
        objectArray[2] = "\bK \n2y\u0003D1EOa\u0010C8\f";
        objectArray[3] = "5R[4N))HYhT=9K\u0012yS.?\u000eInU0)\u000el{U.";
        objectArray[4] = "ea\u0015\nX\ty{\u0017VB\u001dix\\GF\u0015o}\u0006\nK\fc=\u0014AK\b\u007fa\u0017\nI\u0013g~\u0013JNRka\u0015\nh\u0010ep\u0019vO\u001aoa\u0017JI\u0019";
        objectArray[5] = "$\u0014F^Kw8\u000eD\u0002Qc(\r\u000f\u0013Uk.\bU^Xr\"HT\u0019\u0017u\"\bE\u001fN,=\u000fD\u0007\u0017Q\"\u000bQ\u001c\\T\"\u0003VTog9\u0012H\u0013Xn\n\nH\u0017Wo.\bU";
        objectArray[6] = "-uj\u007f\u00002\u0004Lve\u0002n\u001eXffI\u007f\u001aP`c\u00132\u0017Il#\u0012uXNlc\u0003s\u0001\u0017sd\u0002kXjl`\u0017p\u0013olh\u00108 \\wy\u000e\u007f\u0017UDa\u000e{\u0018T`c\u0013'";
        objectArray[7] = "\u0015`<!^W<Y ;\\\u000b&M08\u0017\u001a\"E6=MW/\\:}L\u0010`[:=]\u00169\u0002%:\\\u000e`\u007f:>I\u0015+z:6N]\u0018I!'P\u001a/@\u0012?P\u001e A6=MB";
        objectArray[8] = "<c\u001c%8\u00187l\rjY\u0016<g\t0";
        objectArray[9] = "~1-A}$z5*\\\u0007aDi;\u0012k,: -U=M},y@f34:>\u0016\u0007";
        objectArray[10] = "ksCHgN)u[\u000bV\u02afWvO\u001ffX56U\b1";
        objectArray[11] = "M\\5\u001d<6\u000fZ-^\r\u00056<S\u001f5?OU<]3'\f";
        objectArray[12] = "&EF|B0u\u001bL\u0010\f6~]\u0011W\u001c_#KF{B$wBFrrff\u001e\u0010q\f/pYF\u0010N: LL\u007f\u001dd* ";
        objectArray[13] = "@\b$4xtC\u001fe0\u001b2zAgmw\u007f\u0004\bq*!\u001eC\u0004%?z`\n\u0012bi\u001b";
        objectArray[14] = "\bRTXm[JTL\u001b\\\u03964WX\u000flMV\u0017B\u0018;4";
        objectArray[15] = "\u0000E\u000b?m\"BC\u0013|\\\u0006q;1L\u0006M\u0000E\u000b?m\"BC\u0013|";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "Dc\rFM`\u0006e\u0015\u0005|E?\u00077?9\u000fDc\rFM`\u0006e\u0015\u0005";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = SimpleView$VerticalAlignment.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                SimpleView$VerticalAlignment.b[n] = clazz = Class.forName(c[n]);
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
        Field field = SimpleView$VerticalAlignment.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = SimpleView$VerticalAlignment.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = SimpleView$VerticalAlignment.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = SimpleView$VerticalAlignment.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SimpleView$VerticalAlignment.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SimpleView$VerticalAlignment.a(clazz3, string2, clazz2)) != null) {
                    SimpleView$VerticalAlignment.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SimpleView$VerticalAlignment.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SimpleView$VerticalAlignment.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SimpleView$VerticalAlignment.b(628516942551570L, 0L);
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
        Method method = SimpleView$VerticalAlignment.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = SimpleView$VerticalAlignment.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = SimpleView$VerticalAlignment.a(l, l2);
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
                clazz3 = SimpleView$VerticalAlignment.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SimpleView$VerticalAlignment.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SimpleView$VerticalAlignment.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        SimpleView$VerticalAlignment.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SimpleView$VerticalAlignment.b(628516942551570L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SimpleView$VerticalAlignment.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SimpleView$VerticalAlignment.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SimpleView$VerticalAlignment.b(628516942551570L, 0L);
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
            if (c == '\u00cc' || c == '\u00ff' || c == '\u00d5' || c == '\u00d2') {
                field = SimpleView$VerticalAlignment.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = SimpleView$VerticalAlignment.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = SimpleView$VerticalAlignment.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/SimpleView$VerticalAlignment" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(SimpleView$VerticalAlignment.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


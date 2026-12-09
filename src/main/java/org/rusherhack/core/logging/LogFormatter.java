/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.logging;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class LogFormatter
extends Formatter {
    public static LogFormatter INSTANCE;
    private static final long a;
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    @Override
    public String format(LogRecord logRecord) {
        long l = a ^ 0x3457826BE93AL;
        LogFormatter logFormatter = stringWriter;
        String string = logFormatter.formatMessage(logRecord);
        String string2 = "";
        if (logRecord.getThrown() != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.println();
            PrintWriter printWriter2 = printWriter;
            logRecord.getThrown().printStackTrace(printWriter2);
            printWriter2.close();
            string2 = stringWriter.toString();
        }
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = string;
        objectArray[3 >> 1] = string2;
        return LogFormatter.a("H", ElementBase.$(b), (Object)objectArray, (long)568019195386435528L, (long)l);
    }

    @Override
    public String formatMessage(LogRecord object) {
        LogFormatter logFormatter = object2;
        Object object2 = object;
        object = logFormatter;
        return super.formatMessage((LogRecord)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2302919356988488075L, 2866167984916488161L, MethodHandles.lookup().lookupClass()).a(280806090812722L);
        long l = a ^ 0x4F2884E1F628L;
        c = new Object[19];
        d = new String[19];
        LogFormatter.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00d1\u00bdV\u00ea\u00a4\u00f7\u009c\u0013".getBytes("ISO-8859-1"));
                b = LogFormatter.a(byArray3).intern();
                INSTANCE = new LogFormatter();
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
            case 0 -> 42;
            case 1 -> 7;
            case 2 -> 35;
            case 3 -> 25;
            case 4 -> 22;
            case 5 -> 2;
            case 6 -> 18;
            case 7 -> 33;
            case 8 -> 14;
            case 9 -> 29;
            case 10 -> 45;
            case 11 -> 12;
            case 12 -> 3;
            case 13 -> 32;
            case 14 -> 23;
            case 15 -> 0;
            case 16 -> 31;
            case 17 -> 28;
            case 18 -> 26;
            case 19 -> 46;
            case 20 -> 40;
            case 21 -> 21;
            case 22 -> 54;
            case 23 -> 11;
            case 24 -> 38;
            case 25 -> 19;
            case 26 -> 53;
            case 27 -> 59;
            case 28 -> 61;
            case 29 -> 55;
            case 30 -> 20;
            case 31 -> 24;
            case 32 -> 52;
            case 33 -> 15;
            case 34 -> 44;
            case 35 -> 5;
            case 36 -> 39;
            case 37 -> 56;
            case 38 -> 10;
            case 39 -> 30;
            case 40 -> 41;
            case 41 -> 27;
            case 42 -> 34;
            case 43 -> 8;
            case 44 -> 49;
            case 45 -> 36;
            case 46 -> 58;
            case 47 -> 16;
            case 48 -> 47;
            case 49 -> 57;
            case 50 -> 37;
            case 51 -> 51;
            case 52 -> 62;
            case 53 -> 60;
            case 54 -> 4;
            case 55 -> 13;
            case 56 -> 50;
            case 57 -> 43;
            case 58 -> 1;
            case 59 -> 9;
            case 60 -> 17;
            case 61 -> 6;
            case 62 -> 48;
            default -> 63;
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
        LogFormatter.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "w-:\u0006'Zk78Z=N{4sK:]}q1G2Hq1:\u0006\u0019@\u007f\u00192Z8Nl+8Z";
        objectArray[1] = "?#>\nt5!+$E6/2%!\u0005=n\u0019-/9?#:0,";
        objectArray[2] = "`KV#=\u0018kDGl@\u0000xCN%";
        objectArray[3] = "wCKJd\u0005r\fmY#\u0002iuOB>\to";
        objectArray[4] = Void.TYPE;
        LogFormatter.d[4] = "java/lang/Void";
        objectArray[5] = "WG6\t\u000bFR\b\u0013\u001cWFSA\u0017\u001aL[XT";
        objectArray[6] = "\b)\u001d9m\u0001}\t\u00166|N\u001c\u0007\u001d=x\u0014h";
        objectArray[7] = "N+r\u001c`kE$cS\u001aoV%s\u001c,kA";
        objectArray[8] = "L:`\u00024\u0004P b^.\u0010@#)O*\u0018F&s\u0002'\u0001JfrEh4O-jI(\u0005a)tI";
        objectArray[9] = "\u0000\u0013\u000bUU?\u000b\u001c\u001a\u001a41\u0000\u0017\u001e@";
        objectArray[10] = "\u00150X\u001a\u0017\u0005I-Vv\u0017\u001b\f$U\n<\u0011\r:U\u0019\u0014|\u0007xPJ\u0010E\n1Lv@\u001a\u0016$Z\t\u001e\u001b\u0011<<";
        objectArray[11] = "JG\u001b%6\u0018\u0002\u0017\u001f&H_\nF\u0004$,Ap\u001d\u001e*9\u0019\n^\u001bf7'";
        objectArray[12] = ".t\u0007]>uri\t1\u0011J\u0016Y*w\u001bAMf\u0012U<b4:\u000f[";
        objectArray[13] = "c\u0007=a\u0004\u0004=\u0006:yb\u0015=\u001b8m\u001e{c\u0007=a\u0004\u0004=\u0006:ybG5\\%v\u0013\u001ae_,\u0004[\u001d:\u0004;{\u0005\u001c=\u001c]";
        objectArray[14] = "BO+.\f`\u0000\u0011zmtg\u0005\u0016&+/c\u0016\u001c#\u000b\u000ev\u0014\u001a@m\u0014f\u0002\t\u007f%Db\u0001wz+\u0006nA\r9.J`\u007f";
        objectArray[15] = "z~\n\u0018G.;a\u001a\u0003}*&_\u0016\t\u001c0.\u0004S\u0015\u001d3'{\r\u0014\u001a+A";
        objectArray[16] = "wo|D;2??xGEf)h~TE71}t\u0007?t41z9";
        objectArray[17] = "\u0010V MB2DQpM0!.Q}\u001dUkQ\u000f|\u001aM\r\u0017\u000e{\u0018VrI\u000f|\u00000";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "0qe\u00075^=8y;3\n=\u0014iA;\u0018'H4\u00037\u001e97v]f]A";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = LogFormatter.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                LogFormatter.c[n] = clazz = Class.forName(d[n]);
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
        Field field = LogFormatter.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = LogFormatter.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = LogFormatter.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = LogFormatter.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LogFormatter.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LogFormatter.a(clazz3, string2, clazz2)) != null) {
                    LogFormatter.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LogFormatter.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LogFormatter.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LogFormatter.b(668158684808030L, 0L);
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
        Method method = LogFormatter.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = LogFormatter.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = LogFormatter.a(l, l2);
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
                clazz3 = LogFormatter.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LogFormatter.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LogFormatter.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        LogFormatter.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LogFormatter.b(668158684808030L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LogFormatter.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LogFormatter.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LogFormatter.b(668158684808030L, 0L);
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
            if (c == '\u00d3' || c == 'Z' || c == '\u00c2' || c == '\u00f2') {
                field = LogFormatter.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = LogFormatter.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = LogFormatter.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/logging/LogFormatter" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(LogFormatter.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


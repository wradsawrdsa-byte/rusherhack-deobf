/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.text.SimpleDateFormat;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class IOUtils {
    public static final SimpleDateFormat LOG_DATE_FORMAT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static void writeToFile(File object, InputStream inputStream) {
        long l = a ^ 0x141ADAEE5F73L;
        File file = object;
        object = new FileOutputStream(file);
        try {
            IOUtils.a("\u00f0", (Object)object, (Object)inputStream.readAllBytes(), (long)-4981588034534273527L, (long)l);
        }
        catch (Throwable throwable) {
            Throwable throwable2;
            try {
                ((FileOutputStream)object).close();
                throwable2 = throwable;
            }
            catch (Throwable throwable3) {
                Throwable throwable4 = throwable;
                throwable2 = throwable4;
                throwable4.addSuppressed(throwable3);
            }
            throw throwable2;
        }
        ((FileOutputStream)object).close();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void writeStringToFile(File file, String object, boolean bl, boolean bl2) {
        boolean bl3;
        File file2;
        FileWriter fileWriter;
        FileWriter fileWriter2;
        int n;
        block8: {
            block7: {
                long l = a ^ 0x3DA35F9EBA47L;
                n = Timer.field169();
                boolean bl4 = bl;
                File file3 = file;
                if (bl4) {
                    object = (String)object + System.lineSeparator();
                }
                try {
                    FileWriter fileWriter3;
                    fileWriter2 = fileWriter3;
                    fileWriter = fileWriter3;
                    file2 = file3;
                    if (bl2) break block7;
                    bl3 = (3 >> 1) != 0;
                    break block8;
                }
                catch (Throwable throwable) {
                    throw IOUtils.a(throwable);
                }
            }
            bl3 = false;
        }
        fileWriter2(file2, bl3);
        FileWriter fileWriter4 = fileWriter;
        try {
            FileWriter fileWriter5 = fileWriter4;
            fileWriter5.write((String)object);
            fileWriter5.flush();
        }
        catch (Throwable throwable) {
            Throwable throwable22;
            block9: {
                try {
                    fileWriter4.close();
                    throwable22 = throwable;
                    if (n == 0) break block9;
                }
                catch (Throwable throwable22) {
                    // empty catch block
                }
                Throwable throwable3 = throwable22;
                Throwable throwable4 = throwable;
                throwable22 = throwable4;
                throwable4.addSuppressed(throwable3);
            }
            throw throwable22;
        }
        fileWriter4.close();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String toString(InputStream object, boolean bl) {
        long l = a ^ 0x61583C3793F5L;
        InputStream inputStream = object;
        StringBuilder stringBuilder = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        int n = Timer.field169();
        try {
            while (true) {
                object = bufferedReader.readLine();
                try {
                    if (object == null) break;
                    stringBuilder.append((String)object);
                    if (!bl) continue;
                }
                catch (Throwable throwable) {
                    throw IOUtils.a(throwable);
                }
                stringBuilder.append(RenderImpl7.field245("\u0015"));
            }
        }
        catch (Throwable throwable) {
            Throwable throwable22;
            try {
                bufferedReader.close();
                throwable22 = throwable;
                if (n == 0) throw throwable22;
            }
            catch (Throwable throwable22) {
                // empty catch block
            }
            Throwable throwable3 = throwable22;
            Throwable throwable4 = throwable;
            throwable22 = throwable4;
            throwable4.addSuppressed(throwable3);
            throw throwable22;
        }
        bufferedReader.close();
        return stringBuilder.toString();
    }

    public static boolean createFile(File file) {
        long l = a ^ 0x492EF4BBDCC9L;
        File file2 = file;
        try {
            File file3 = file2;
            file3.getParentFile().mkdirs();
            return file3.createNewFile();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return (5 >> 3) != 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String readStringFromFile(File object, boolean bl) {
        CallSite callSite;
        long l = a ^ 0x3BE6D7AB84L;
        File file = object;
        object = new FileInputStream(file);
        CallSite callSite2 = IOUtils.a("\u00d8", (long)5631186593944715890L, (long)l);
        try {
            callSite = IOUtils.a("\u00d8", (Object)object, (boolean)bl, (long)5630926966927591693L, (long)l);
        }
        catch (Throwable throwable) {
            Throwable throwable22;
            block4: {
                try {
                    IOUtils.a("\u00f0", (Object)object, (long)5632014471050611632L, (long)l);
                    throwable22 = throwable;
                    if (callSite2 == false) break block4;
                }
                catch (Throwable throwable22) {
                    // empty catch block
                }
                Throwable throwable3 = throwable22;
                Throwable throwable4 = throwable;
                throwable22 = throwable4;
                IOUtils.a("\u00f0", (Object)throwable4, (Object)throwable3, (long)5632647079680367264L, (long)l);
            }
            throw throwable22;
        }
        IOUtils.a("\u00f0", (Object)object, (long)5632014471050611632L, (long)l);
        return callSite;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-8590785060790853601L, -6698943567511532L, MethodHandles.lookup().lookupClass()).a(254314617107673L);
        long l = a ^ 0x20DBC28614BFL;
        b = new Object[43];
        c = new String[43];
        IOUtils.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("b\u0005U$A\u00fc\u00e1\u00cc\u00eb\u00c9>\u0095\u00b9\u00b8\u0091\u0085\u008e$~\u0082q\u00de\u00e3\u009b".getBytes("ISO-8859-1"));
                String string = IOUtils.a(byArray3).intern();
                LOG_DATE_FORMAT = new SimpleDateFormat(Pair.$(string));
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
            case 0 -> 35;
            case 1 -> 47;
            case 2 -> 8;
            case 3 -> 56;
            case 4 -> 13;
            case 5 -> 30;
            case 6 -> 7;
            case 7 -> 57;
            case 8 -> 2;
            case 9 -> 12;
            case 10 -> 0;
            case 11 -> 39;
            case 12 -> 41;
            case 13 -> 9;
            case 14 -> 45;
            case 15 -> 20;
            case 16 -> 32;
            case 17 -> 54;
            case 18 -> 15;
            case 19 -> 61;
            case 20 -> 36;
            case 21 -> 58;
            case 22 -> 17;
            case 23 -> 23;
            case 24 -> 62;
            case 25 -> 43;
            case 26 -> 31;
            case 27 -> 44;
            case 28 -> 5;
            case 29 -> 38;
            case 30 -> 53;
            case 31 -> 11;
            case 32 -> 4;
            case 33 -> 26;
            case 34 -> 21;
            case 35 -> 63;
            case 36 -> 6;
            case 37 -> 40;
            case 38 -> 60;
            case 39 -> 1;
            case 40 -> 16;
            case 41 -> 27;
            case 42 -> 19;
            case 43 -> 14;
            case 44 -> 49;
            case 45 -> 10;
            case 46 -> 33;
            case 47 -> 28;
            case 48 -> 34;
            case 49 -> 37;
            case 50 -> 42;
            case 51 -> 22;
            case 52 -> 46;
            case 53 -> 55;
            case 54 -> 3;
            case 55 -> 24;
            case 56 -> 50;
            case 57 -> 51;
            case 58 -> 25;
            case 59 -> 52;
            case 60 -> 18;
            case 61 -> 48;
            case 62 -> 29;
            default -> 59;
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
        IOUtils.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "98cM\"w%\"a\u00118c5!*\u0000?p3dq\u00179n%dM,\u0005v?&w";
        objectArray[1] = "\u0016)xV\u001ez\u0013fGY@f\b\u001bzEUr\u0011";
        objectArray[2] = Boolean.TYPE;
        IOUtils.c[2] = "java/lang/Boolean";
        objectArray[3] = "Z\u001a\u0005U@\u000fQ\u0015\u0014\u001a=\u0017B\u0012\u001dS";
        objectArray[4] = "W\u000eZ\u0010,CK\u0014XL6W[\u0017\u0013]1D]RHJ7ZKRiW3SJ";
        objectArray[5] = Integer.TYPE;
        IOUtils.c[5] = "java/lang/Integer";
        objectArray[6] = "p3\\`*s{<M/Pwh=]`fs\u007f";
        objectArray[7] = Void.TYPE;
        IOUtils.c[7] = "java/lang/Void";
        objectArray[8] = "7\u00026D\b\u000e2M\u0006LJ\u0002\u0014\r0PR4)\u0011%DK";
        objectArray[9] = "RFQ)OmW\tn\u0007$|[BW<\bkV";
        objectArray[10] = "3py{^M6?Is\u001cA";
        objectArray[11] = "r~\u001b{y=w1+s;1Om\u0004n2&";
        objectArray[12] = "\u0003>\u000b._I\b1\u001aa\"\\\u001a+\u0018\"";
        objectArray[13] = "~\u001dH$>\u000bb\u0007Jx$\u001fr\u0004\u0001i#\ftAZ~%\u0012bA\u007fk%\f";
        objectArray[14] = "6X\"\u0004Lx3\u0017\u0012\f\u000et\u0013L \u0015\u0017e\u000fM&\u0000\u0003|";
        objectArray[15] = "\u0014g";
        objectArray[16] = "0\u0003";
        objectArray[17] = "S\u0000n`j+O\u001al<p?_\u0019'-t7Y\u001c}`q3L\u001e'<}0X\u0017{`\u0275";
        objectArray[18] = "\u0012/G\bQS\u0019 VG,K\n'_\u000e=J\u0011\"U\f\r";
        objectArray[19] = "zx7\u0005=^\u007f7\u0003\u0011uQuk$\u0000ARq}$\u0016";
        objectArray[20] = "^_\u0005e>CUP\u0014*_M^[\u0010p";
        objectArray[21] = "0RJb.8>]Td_v\u0001\r_`n+9]\u0004a1Z;S\u0004n.bk\b\u00051_";
        objectArray[22] = "'=\u0018b\u001ea~4\u0006\u007fz&ml\u0019rzcs2TnB3(3\u000b\u001fG8ep\u001fe\u001f4(de";
        objectArray[23] = "V?3.~;A1 0\u001a\u0221=:=o+u\u0005jfnt\u0004\u0007dfak<W?g>\u001a";
        objectArray[24] = "5sN\u0010d.;bE\u000f\n(qsQ\u000bQ,byT+p9`\u007f7Jk\"vhM\u0012gob\u0012";
        objectArray[25] = ";'Y\u007fe\u0017d\u007f\u0018=U\u001eg*Gy.{= I?k\u0004j-Z<U";
        objectArray[26] = "h.6\u001c\u0012$:=6[b>d\f8_\u0003$lW~A]sro.\u001a\\,\u0003";
        objectArray[27] = "=!X~\u001d?d(Fcyliv^ny:lcXy\u0003b`.L\u0003";
        objectArray[28] = "YzR\"9Y\fz\u001aH,'\\~M+,Y\u0011.\u0014:E\u001b\u0001yH!;VQ YH";
        objectArray[29] = "S\u007f\u0018K\u0016u\u0006\u007fP!\u0016l1f\u001b@\fdja^JUmU+\u0007Dj2\fu]\u001f\u0015e\u0001f^!PoU+\u0010\u0019\u00004Tta";
        objectArray[30] = "MMSuvu\u001bZ\u0012>\u001c\u01e7v\u001c\u0015|'4\u0007]_ `D";
        objectArray[31] = "9\t\u0010nMU`\u0000\u000es)\u0003mD\u0016s)PhK\u0010iS\bd\u0006\u0004\u0013";
        objectArray[32] = "i?Xhg\u0015;,X/\u0017\u001az>G7{s8\"\u0015`fKhy\u0014?\u0017\u0018{4\u0013!qJh4TQ";
        objectArray[33] = "VM\thb_\t\u0015H*RX\u0013A\u001fh?u\u0004S8u6^i\u0015\u0010{n\r\u0016B\u001dhm3";
        objectArray[34] = "\u007ftW`\u000e\u001do7@80\\l*Mj0ImrZuP[ruT\u0007\rBd6K}UN)\"1";
        objectArray[35] = ",C|;_`f\u001ar\u0004C2>\u0010^`]\u0015&\u0000z\u007f95,E|vY'3Br\u0004";
        objectArray[36] = "\u0000\u001f\u0014\u0010.\u0002\u0010\\\u0003H\u0010W\rG\t\u001a\u0010\u0001\bR\u000f\rjY\u0004\u001f\u001bw";
        objectArray[37] = "L\u0002scd(\u0001R*r\r?\u001c\u000fN}u.\n\u000en{`:p_tfn?\u000e\u0012$?\u007fVM\u0002g}w,\u0015\u000e*i\r";
        objectArray[38] = "^\u001cn!k>\u0001D/c[=\f\u0001I4!?\u0007\u0001_<??aBp\"'b\r\u001d(ceR";
        objectArray[39] = "7N2nY^>[>j3@fX1\u000f^\\nD5(T^\u0007\u00048k\u0002U?Tcj]$";
        objectArray[40] = "\nZE\u0006Zq\r\u0006Q\u0002${\u000bUV<Eg\u000b<\u0000\u001c\u001b0\u0017\u0004PG\u001aof";
        objectArray[41] = "\u0018\u0014FKQZ\u001fHRO/A\u0010\u0015BX/\u0017\u0015\u0000DOUO\u0019MP5";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "+A\u000e|kh.\u0012\u0002c\roq\u001b\u0015a\r9t\u000e\u0013vwaxC\u0007\f";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = IOUtils.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                IOUtils.b[n] = clazz = Class.forName(c[n]);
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
        Field field = IOUtils.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IOUtils.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = IOUtils.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = IOUtils.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IOUtils.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IOUtils.a(clazz3, string2, clazz2)) != null) {
                    IOUtils.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IOUtils.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IOUtils.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IOUtils.b(1441938457715944L, 0L);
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
        Method method = IOUtils.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IOUtils.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = IOUtils.a(l, l2);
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
                clazz3 = IOUtils.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IOUtils.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IOUtils.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        IOUtils.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IOUtils.b(1441938457715944L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IOUtils.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IOUtils.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IOUtils.b(1441938457715944L, 0L);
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
            if (c == '\u00d5' || c == '\u00da' || c == '\u00dd' || c == 'T') {
                field = IOUtils.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IOUtils.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IOUtils.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/utils/IOUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IOUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


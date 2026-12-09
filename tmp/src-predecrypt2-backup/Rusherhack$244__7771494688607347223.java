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
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$244
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$244[] field551;
    public static final /* enum */ Rusherhack$244 BEDROCK;
    public static final /* enum */ Rusherhack$244 OBSIDIAN;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$244 B(class_2338 object) {
        block24: {
            boolean bl;
            block27: {
                String string;
                block26: {
                    class_2248 class_22482;
                    block25: {
                        class_2248 class_22483;
                        block23: {
                            long l = a ^ 0x61B881611D39L;
                            class_2338 class_23382 = object;
                            class_2248 class_22484 = Globals.mc.field_1687.method_8320(class_23382.method_10074()).method_26204();
                            class_2248 class_22485 = Globals.mc.field_1687.method_8320(class_23382.method_10069(5 >> 3, 3 & 4, -1)).method_26204();
                            class_22483 = Globals.mc.field_1687.method_8320(class_23382.method_10069(3 >> 1, 3 ^ 3, 3 ^ 3)).method_26204();
                            class_22482 = Globals.mc.field_1687.method_8320(class_23382.method_10069(3 ^ 3, 2 & 5, 5 >> 2)).method_26204();
                            string = Search.field608();
                            object = Globals.mc.field_1687.method_8320(class_23382.method_10069(-1, 3 & 4, 3 & 4)).method_26204();
                            try {
                                try {
                                    bl = class_22484.equals(class_2246.field_9987);
                                    if (string == null) break block23;
                                    if (bl) {
                                    }
                                    break block24;
                                }
                                catch (class_151 class_1512) {
                                    throw Rusherhack$244.a(class_1512);
                                }
                                bl = class_22485.equals(class_2246.field_9987);
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$244.a(class_1513);
                            }
                        }
                        try {
                            try {
                                if (string == null) break block25;
                                if (bl) {
                                }
                                break block24;
                            }
                            catch (class_151 class_1514) {
                                throw Rusherhack$244.a(class_1514);
                            }
                            bl = class_22483.equals(class_2246.field_9987);
                        }
                        catch (class_151 class_1515) {
                            throw Rusherhack$244.a(class_1515);
                        }
                    }
                    try {
                        try {
                            if (string == null) break block26;
                            if (bl) {
                            }
                            break block24;
                        }
                        catch (class_151 class_1516) {
                            throw Rusherhack$244.a(class_1516);
                        }
                        bl = class_22482.equals(class_2246.field_9987);
                    }
                    catch (class_151 class_1517) {
                        throw Rusherhack$244.a(class_1517);
                    }
                }
                try {
                    try {
                        if (string == null) break block27;
                        if (bl) {
                        }
                        break block24;
                    }
                    catch (class_151 class_1518) {
                        throw Rusherhack$244.a(class_1518);
                    }
                    bl = object.equals(class_2246.field_9987);
                }
                catch (class_151 class_1519) {
                    throw Rusherhack$244.a(class_1519);
                }
            }
            try {
                if (bl) {
                    return BEDROCK;
                }
            }
            catch (class_151 class_15110) {
                throw Rusherhack$244.a(class_15110);
            }
        }
        return OBSIDIAN;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-2037662816712024222L, -3626070762995434694L, MethodHandles.lookup().lookupClass()).a(184153305981653L);
        long l = a ^ 0x2F73D1F0055EL;
        b = new Object[35];
        c = new String[35];
        Rusherhack$244.a();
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
        String string = "\u00e8AL\u0017|\u00c1\u0098d\u0010\u008b\u00a3Yr\u008d\u00b8\u00c3\u0080\u00b4\u00a30\u00d3\u00ace\u00d1)";
        int n2 = "\u00e8AL\u0017|\u00c1\u0098d\u0010\u008b\u00a3Yr\u008d\u00b8\u00c3\u0080\u00b4\u00a30\u00d3\u00ace\u00d1)".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$244.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BEDROCK = new Rusherhack$244();
                OBSIDIAN = new Rusherhack$244();
                field551 = Rusherhack$244.field488();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$244[] values() {
        long l = a ^ 0xB96D97EE6E8L;
        return (Rusherhack$244[])field551.clone();
    }

    private Rusherhack$244() {
        int n2 = n;
        Rusherhack$244 enum_9E759B = this;
    }

    private static /* synthetic */ Rusherhack$244[] field488() {
        long l = a ^ 0x70A2A088A670L;
        Rusherhack$244[] enum_9E759BArray = new Rusherhack$244[2];
        enum_9E759BArray[3 & 4] = BEDROCK;
        enum_9E759BArray[4 ^ 5] = OBSIDIAN;
        return enum_9E759BArray;
    }

    public static Rusherhack$244 valueOf(String string) {
        long l = a ^ 0x195DB48783EL;
        return (Rusherhack$244)((Object)Rusherhack$244.a("X", Rusherhack$244.class, (Object)string, (long)42339252363650043L, (long)l));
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
            case 0 -> 21;
            case 1 -> 41;
            case 2 -> 2;
            case 3 -> 54;
            case 4 -> 36;
            case 5 -> 46;
            case 6 -> 0;
            case 7 -> 39;
            case 8 -> 50;
            case 9 -> 43;
            case 10 -> 9;
            case 11 -> 51;
            case 12 -> 44;
            case 13 -> 11;
            case 14 -> 58;
            case 15 -> 37;
            case 16 -> 57;
            case 17 -> 49;
            case 18 -> 47;
            case 19 -> 4;
            case 20 -> 40;
            case 21 -> 8;
            case 22 -> 59;
            case 23 -> 19;
            case 24 -> 27;
            case 25 -> 62;
            case 26 -> 55;
            case 27 -> 7;
            case 28 -> 52;
            case 29 -> 48;
            case 30 -> 45;
            case 31 -> 1;
            case 32 -> 38;
            case 33 -> 10;
            case 34 -> 42;
            case 35 -> 5;
            case 36 -> 22;
            case 37 -> 24;
            case 38 -> 25;
            case 39 -> 29;
            case 40 -> 35;
            case 41 -> 31;
            case 42 -> 32;
            case 43 -> 26;
            case 44 -> 18;
            case 45 -> 53;
            case 46 -> 60;
            case 47 -> 12;
            case 48 -> 63;
            case 49 -> 15;
            case 50 -> 20;
            case 51 -> 17;
            case 52 -> 13;
            case 53 -> 34;
            case 54 -> 23;
            case 55 -> 33;
            case 56 -> 6;
            case 57 -> 3;
            case 58 -> 16;
            case 59 -> 61;
            case 60 -> 30;
            case 61 -> 14;
            case 62 -> 56;
            default -> 28;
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
        Rusherhack$244.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "=ns\u0004>N!tqX$Z1w:I#I72vC\"_|^}D(v3ruM)I\u0010}gO";
        objectArray[1] = "\u007fVH@\\=tYY\u000f!%g^PF";
        objectArray[2] = "\u0016yYhgY\nc[4}M\u001a`\u0010%yE\u001ceJh|A\tg\u0010\u000b";
        objectArray[3] = "h\u0000\u0001CwHA9\u001dYu\u0014[-\rZ>\u0005_%\u000b_dHZ!\u001e]>+\b";
        objectArray[4] = ":f~pI@&||,ST6\u007f7=W\\0zmpRX%x7\u0122";
        objectArray[5] = "$F\u0002dQg\r\u007f\u001e~S;\u0017k\u000e}\u0018*\u0013c\bxBg\u0016g\u001dz\u0018\u0004D";
        objectArray[6] = "c\u0010\u0014@\u00146c\u0010\u0003\u001c\u00189y[\u0003\u0002\u0018,~*V]A";
        objectArray[7] = "M/Wga#M/@;m,Wd@%m9P\u0015\u0011z?r";
        objectArray[8] = "X>o[\u001e\u0005X>x\u0007\u0012\nBux\u0019\u0012\u001fE\u0004)CK\\";
        objectArray[9] = Integer.TYPE;
        Rusherhack$244.c[9] = "java/lang/Integer";
        objectArray[10] = "yE\u0014\u001fo yE\u0003Cc/c\u000e\u0003]c:d\u007fR\u00036q";
        objectArray[11] = "/6\u001ey-w3,\u001c%7c#/W43k%*\ry6o0(W\u0327";
        objectArray[12] = "\u0007$BJ\b$\u0007$U\u0016\u0004+\u001doU\b\u0004>\u001a\u001e\u0005UU";
        objectArray[13] = "\u007fS\u0004\ral\u007fS\u0013Qmce\u0018\u0013OmvbiB\u001183";
        objectArray[14] = "Z.\u0013>\u0006\u001dZ.\u0004b\n\u0012@e\u0004|\n\u0007G\u0014V%Z";
        objectArray[15] = "G\u0004\u0012T6*[\u001e\u0010\b,>K\u001d[\u0019(6M\u0018\u0001T%/AX2\u0016+=I\u001a\u0006";
        objectArray[16] = "U\u001e7U'J^\u0011&\u001aLHJ\u0012";
        objectArray[17] = "\u000f\u0019\u0003r~1\u0004\u0016\u0012=\u00131\u0004\u000b\u0006";
        objectArray[18] = "Q_(l\u0002\"ZP9#c,Q[=y";
        objectArray[19] = "UpUuKoX)Llqz\u00042\\{\u001dHYu\u0006$q#\u0018#\\w\be\u000e2U\u001cLy\u00020M%Kv\u000b?<";
        objectArray[20] = ">>\u0005<\u0013`x(\u00145x|o3\b;\u0014N;wPbI\u0019<3P`B}x.\u00188x'~wTf\u001ccc?\f\\Fe:sR8\u0002xr+h`\ttb$\u0011&\u001fekO";
        objectArray[21] = "2htl\u001art~eeqnceyk\u001d\\7!!3M\u000b2htl\u001art~eeq";
        objectArray[22] = "~@OmO&,Z[\u007f~\u0005\rguH?\u000b\u0001<\rx\u0005+vX_b\u00119";
        objectArray[23] = "v\u0006K\b\\|q\tB\u0007- &\u001c@\u0011A\u0012q^\u001aN\u0011Et\u000fF\u001d\u0012!vYR\b-";
        objectArray[24] = "Ie7}:\u0016\u001b\u007f#o\u000b8=U\u0016S@1p 0obC\u0014r*{p";
        objectArray[25] = ")S'<i\b{I3.X\u04bf\u0010\u0013gnbRoHd.f";
        objectArray[26] = "9[SGtR`\u001fFU\u0011\u0527\u0006\u001d\u0015Vn\r<HNH~h";
        objectArray[27] = "h6\u0010p\f\u0010%3\u001cq4G90\n#c\u0010fmQO\b\u001714T?\u0005N(-";
        objectArray[28] = "\u0014\u0003vn.U\u001a\fw\u000fa7M\u0001ep(\r\u0018Z{`M\u000eISujw[\u0012Me\u000f";
        objectArray[29] = "\r9'\b2\u0003_#3\u001a\u0003\u041e4ygZ9YK\"d\u001a=g";
        objectArray[30] = "f\u001b>{OxnF:!=y6Jd&j&f\u0017?J\u0002x1L?.\u0000.%Y";
        objectArray[31] = ":%_\u001fr<h?K\rC1\u00030\u0014\rxco=\\\u000f.Xji_Mx4g!]\u001bC";
        objectArray[32] = "n\u001a&|mZkEke\u0004]m\u0019jtCM\u0004\u0016(k:Ot\u0003|!g#=@xfa\u0019h\u001bfv\u0004IcLrp}L<\u0001k\u0019";
        objectArray[33] = "@1\u0002\u000b#\u007f\n6Y\u0007E\u0134{d\u0000\u0003:xA1[\u001d*\u001dB`R\u0013 '\u0017;L\u0003E";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "\u0004^\u0006F]\u0010\u001f\t\u001a\u0007$H\u00060[RZ\u0012U\t\u0016WV\u0013";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$244.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$244.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$244.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$244.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$244.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$244.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$244.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$244.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$244.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$244.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$244.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$244.b(1287035512480100L, 0L);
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
        Method method = Rusherhack$244.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$244.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$244.a(l, l2);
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
                clazz3 = Rusherhack$244.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$244.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$244.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$244.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$244.b(1287035512480100L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$244.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$244.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$244.b(1287035512480100L, 0L);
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
            if (c == '\u00e0' || c == '\u00a3' || c == 'l' || c == '\u00f4') {
                field = Rusherhack$244.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$244.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$244.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$244" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$244.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


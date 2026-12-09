/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashSet;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.local.LocalAccess;

public final class ChatUtils
implements Globals {
    public static final HashSet<String> REPLY_COMMANDS;
    public static final String SECTION_SIGN = "\u00a7";
    public static final HashSet<String> MESSAGE_COMMANDS;
    private static boolean field389;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static void print(class_2561 class_25612) {
        CallSite callSite;
        long l = a ^ 0x56F27725FEC6L;
        class_2561 class_25613 = class_25612;
        CallSite callSite2 = callSite = ChatUtils.a("\u00de", (Object)ChatUtils.a("\u00de", (Object)ChatUtils.a("\u00de", (Object)ChatUtils.a("\u00fd", (long)5990464157254134690L, (long)l), (long)5990374031056210795L, (long)l), (long)5990864933802537294L, (long)l), (long)5990289853567326072L, (long)l);
        ChatUtils.a("\u00fd", (Object)class_25613, (int)callSite2, (Object)ChatUtils.a("\u00de", (Object)ChatUtils.a("\u00df", (long)5993328948227163074L, (long)l), (int)callSite2, (long)5990161488794273697L, (long)l), (int)(3 >> 2), (long)5993425972677164311L, (long)l);
    }

    public static void print(String object, class_2583 object2) {
        long l = a ^ 0x4C51C504055EL;
        String string = object;
        object = object2;
        object2 = string;
        ChatUtils.print(class_2561.method_43470((String)object2).method_27696((class_2583)object));
    }

    public static String stripFormatting(String string) {
        long l = a ^ 0x20859F356BE3L;
        return class_124.method_539(string);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static void print(class_2561 class_25612, int n, class_2583 class_25832, int n2) {
        long l = a ^ 0x27FEB8A3DE75L;
        int n3 = n2;
        class_2561 class_25613 = class_25612;
        RusherHackAPI.getNotificationManager().chat(class_25613, n, class_25832, n3);
    }

    public static void print(String string) {
        long l = a ^ 0x7677903CBA9EL;
        ChatUtils.a("\u00fd", string, (Object)ChatUtils.a("\u00df", (long)1690174124346574746L, (long)l), (long)1691585349702607528L, (long)l);
    }

    public static void string116(boolean bl) {
        field389 = bl;
    }

    public static boolean field192() {
        return field389;
    }

    public static boolean invoke88() {
        boolean bl = ChatUtils.field192();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw ChatUtils.a(class_1512);
        }
        return false;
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
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 41;
            case 1 -> 22;
            case 2 -> 23;
            case 3 -> 10;
            case 4 -> 17;
            case 5 -> 54;
            case 6 -> 57;
            case 7 -> 11;
            case 8 -> 20;
            case 9 -> 9;
            case 10 -> 1;
            case 11 -> 38;
            case 12 -> 36;
            case 13 -> 50;
            case 14 -> 28;
            case 15 -> 48;
            case 16 -> 44;
            case 17 -> 59;
            case 18 -> 53;
            case 19 -> 12;
            case 20 -> 62;
            case 21 -> 18;
            case 22 -> 61;
            case 23 -> 8;
            case 24 -> 15;
            case 25 -> 24;
            case 26 -> 37;
            case 27 -> 0;
            case 28 -> 25;
            case 29 -> 19;
            case 30 -> 34;
            case 31 -> 29;
            case 32 -> 5;
            case 33 -> 47;
            case 34 -> 35;
            case 35 -> 45;
            case 36 -> 32;
            case 37 -> 6;
            case 38 -> 16;
            case 39 -> 52;
            case 40 -> 21;
            case 41 -> 2;
            case 42 -> 13;
            case 43 -> 60;
            case 44 -> 14;
            case 45 -> 30;
            case 46 -> 51;
            case 47 -> 58;
            case 48 -> 40;
            case 49 -> 56;
            case 50 -> 26;
            case 51 -> 49;
            case 52 -> 63;
            case 53 -> 55;
            case 54 -> 3;
            case 55 -> 27;
            case 56 -> 42;
            case 57 -> 4;
            case 58 -> 33;
            case 59 -> 31;
            case 60 -> 43;
            case 61 -> 7;
            case 62 -> 46;
            default -> 39;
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
        ChatUtils.c[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "G\b?K&1G\b(\u0017*>]C(\t*+Z2yPsk";
        objectArray[1] = Integer.TYPE;
        ChatUtils.c[1] = "java/lang/Integer";
        objectArray[2] = "d\u001aTuE/y\u000f\fW\u0004\"a\t";
        objectArray[3] = "\u007fRb\u00029pcH`^#dsK+O'luNq\u0002*uy\u000evU8quM+o$i\u007fRv";
        objectArray[4] = "!n5mY`=t71Ct-w| G|+r&mJe'2!&_a'r5mhz\"s \u0010Na:u<$";
        objectArray[5] = "{H\u0003\u000eLhgR\u0001RV|wQJCRtqT\u0010\u000e_m}\u00146UMuqH,A]vUj-";
        objectArray[6] = "#$\u0013u(r?>\u0011)2f/=Z86n)8\u0000u;w%x\u0001/3k?x73;s\u0019\"\u001d7)";
        objectArray[7] = "y@0\u001c9xy@'@5wc\u000b'^5bdzv\u0007b ";
        objectArray[8] = Void.TYPE;
        ChatUtils.c[8] = "java/lang/Void";
        objectArray[9] = "\u0016\u00001\u0010\u0005\u000b\n\u001a3L\u001f\u001f\u001a\u0019x]\u001b\u0017\u001c\u001c\"\u0010\u0016\u000e\u0010\\%G\u0004\n\u001c\u001fxw9\u0011\r\u001b0W\u0014\u001f\r\u001b9P:\u001f\u0017\u00131[\u0005";
        objectArray[10] = "2?,^+?2?;\u0002'0(t;\u001c'%/\u0005mBsf";
        objectArray[11] = " $\u000fe0\u000f++\u001e*M\u00178,\u0017c";
        objectArray[12] = "(A|E'p(Ak\u0019+\u007f2\nk\u0007+j5{9Y~";
        objectArray[13] = "r\u0001\u0019oh@l\t\u0003 \n\\k\u0014";
        objectArray[14] = "c\u0010QPJxh\u001f@\u001f+vc\u0014DE";
        objectArray[15] = "\u0013\u00160H$Z\u000f\f2\u0014>N\u001f\u000fy\u00059]\u0019J4\t;B\u001d\n3H3W\u001f\u0001'\u0012?@\u0012\u0017y\"?\\\f\u0005#\u0005>j\u0004\u00072\u0016\"F\u0013\n";
        objectArray[16] = Boolean.TYPE;
        ChatUtils.c[16] = "java/lang/Boolean";
        objectArray[17] = "c\nZy\\;\u007f\u0010X%F/o\u0013\u00134A<iV^8C#m\u0016YyK6o\u001dM#G!b\u000b\u0013\u0014A#a\u0019S3k6o\u001dM#G!b";
        objectArray[18] = "\u0017\u001dc\u001cn)\u0016C\u007f\u001c\u00049IDn&9;WQj\u0016=\"\u0018P\u0012\u001fo(COtA= F-/L9hUUh\u0018}R\u0010FhLf4N\u0014`I\u0004oWKjFk/ROt&";
        objectArray[19] = "\n\u0016\u0002{\u000b*RNW~a*U*Yr\u001f$AL\tz\u0005\";\u001b\u0019}\b7]K\u0011g\u000eM\n[\u0016j\u001b+ZS\fla|JT\u0001y\u0007,BN\u0007\u0003PqQR\u0002d\b)\u0004Wh";
        objectArray[20] = "W|P+p\u001c\u000f$\u0005.\u001a\u001c\b@\u000b\"d\u0012\u001c&[*~\u0014fqK-s\u0001\u0000!C7u{W1D:`\u001d\u00079^<\u001aJ\u0017>S)|\u001a\u001f$US+\n\u0018)@5{\u0002\u0002/:bk\u0005\u000f:\\2c\u001f\t@\u000b\"d\u0012\u001c&[*~\u0014fqK-s\u0001\u0000!C7u{W1D:`\u001d\u00079^<\u001aJ\u0017>S)|\u001a\u001f$US+G\f8P4s\u001fY=:";
        objectArray[21] = "W )\u0000\t)\u0010tm:\u0010<\u0016*sV\"jTs/\u000buh\u00010~X\u00136S8{:H;WphB\u000fo\u0013J";
        objectArray[22] = "V//o\u0004?\tsi}n?\u0010~1lnwSsgi\u000b8P.l\u0010S-W%+h\u0014y\u0013\u001fjn\b?\np*k\f!j";
        objectArray[23] = "J+Sv\u0005sOg^-e&\u001e+u\u0000/IJ<U%\u0007/\u0014n] e";
        objectArray[24] = "In8:d\u0010\u000fix>\u000fV\tv\"ou_8p#au.IkwosLIk=w\u000f";
        objectArray[25] = "z\u001cXV5\u001a:ONMP\u000e!APP+e|\\H\u0016;[:[\b\u0012P";
        objectArray[26] = "\u001ena*\r@^=w1hPO+H1\u0014^L6e?\u0014^E1K?\u000eVM:tVV\u000fSmd-WQOm\u000e";
        objectArray[27] = "v\u000fe\u0018Aw5M&B8{%\u00019\u0018TIrBgN\u0006\u001eu\u0017dEDf2C \u007f\u0006lt\u001a \u0016E.7@Y";
        objectArray[28] = "\u001ds\u0019\u001c\bh\u00162@\u0016d-t;\u001a\u001bTx\u0011t\u0019F_\u0001D2OG\u001dd\u000b1\u0012Ld";
        objectArray[29] = "\u0005R\u00038$YZ\u000eE*NYC\u0003\u001d;N\u001cP\u001c\u0007?~\u0018IS\u0006Gs__\u001a\u001b(3Z[\u0004{";
        objectArray[30] = "WbSdd)S{\u001ce\u001c|\u0007wM\u007fpNV0\u0011'$\u0019Z2A(e|\u00151\u001c#\u001c'\u00187JaudZt\u0010\u0018";
        objectArray[31] = "\rK\u001b_xX\rKQG\u0004UZKq[m^i^OKi:\u000eKW\u000fd\u0000\u000b\u0007ZT\u0004";
        objectArray[32] = "[%&\"\u007f\r\u0004y`0\u0015\u041bg\u007f;6*\u000f\fz<!uuZk8%u\u001a\u001an<;\u0015";
        objectArray[33] = "V#g\u0015.$A-v\u001aJk=}.\u0014z>X2-IqG\rt{H3\"Bw&CJ";
        objectArray[34] = "'mgYh\u0011`9#cz\bwc64.U!9bc)\u0003'=&\u001bnWc";
        objectArray[35] = "5zx2Luj&> &us+f1&0`4|5\u00164y{}M\u001ffs b+A4{%\u0000pL036x7\u0018t\tsk7Loo-9?I\r44f5Fbt1b+&";
        objectArray[36] = "sr\u00193dC-'R|T\u001c.a\u000be8.~&Z\u0002d@/-\u0012g+Cr&k2m\u0015sd\u000e}nHx\u001d";
        Object[] objectArray2 = objectArray;
        objectArray[37] = "\u0001ET;R\f^\u0019\u0012)8\u01a4=\u001fI/\u0007\u000eV\u001aN8Xt";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ChatUtils.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                ChatUtils.b[n] = clazz = Class.forName(c[n]);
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
        Field field = ChatUtils.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ChatUtils.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ChatUtils.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = ChatUtils.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ChatUtils.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ChatUtils.c(clazz3, string2, clazz2)) != null) {
                    ChatUtils.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ChatUtils.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ChatUtils.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ChatUtils.f(1012410075871780L, 0L);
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
        Method method = ChatUtils.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ChatUtils.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ChatUtils.e(l, l2);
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
                clazz3 = ChatUtils.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ChatUtils.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ChatUtils.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ChatUtils.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ChatUtils.f(1012410075871780L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ChatUtils.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ChatUtils.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ChatUtils.f(1012410075871780L, 0L);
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
            if (c == '\u00d2' || c == 'E' || c == '\u00df' || c == '\u00fc') {
                field = ChatUtils.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'E' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ChatUtils.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ChatUtils.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/ChatUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ChatUtils.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}


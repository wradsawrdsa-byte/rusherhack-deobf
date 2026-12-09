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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl12
implements IArg<class_1792> {
    private static final long a = RusherhackImpl47.a(8809066542008843252L, 6455377818960592759L, MethodHandles.lookup().lookupClass()).a(256988842192266L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    public class_1792 method23(CommandProcessingSink class_1792Array, String object) {
        class_1792[] class_1792Array2;
        block4: {
            block5: {
                long l = a ^ 0x1EF38C9119B1L;
                boolean bl = ArgImpl4.field42();
                ArgImpl12 c_B2BB85 = object2;
                Object object2 = object;
                object = c_B2BB85;
                class_1792Array2 = class_1792Array = ItemRegistry.getItems((String)object2);
                try {
                    try {
                        if (!bl) break block4;
                        if (class_1792Array2.length != 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ArgImpl12.a(class_1512);
                    }
                    throw new ArgumentException(c + (String)object2);
                }
                catch (class_151 class_1513) {
                    throw ArgImpl12.a(class_1513);
                }
            }
            class_1792Array2 = class_1792Array;
        }
        return class_1792Array2[2 & 5];
    }

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        long l = a ^ 0x8A4E9CE70F7L;
        ArgImpl12 c_B2BB85 = iterator;
        Iterator<String> iterator = object2;
        object2 = c_B2BB85;
        object = new ArrayList();
        boolean bl = ArgImpl4.field42();
        iterator = ItemRegistry.ITEMS.keySet().iterator();
        while (true) {
            block4: {
                boolean bl2;
                if (!iterator.hasNext()) break;
                String string2 = iterator.next();
                try {
                    bl2 = string2.contains(string.toLowerCase());
                    if (bl) {
                        if (!bl2) continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ArgImpl12.a(class_1512);
                }
                bl2 = object.add(string2);
            }
            if (!bl) break;
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[27];
        e = new String[27];
        ArgImpl12.b();
        long l = a ^ 0x3C08C33814A6L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00a9\u00b7\u0082\u00e2\u001b\u0007\u00fa\u00aa\u00ac\u00c7\u009d\u001bA\u00b6IZ".getBytes("ISO-8859-1"));
                c = ArgImpl12.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 37;
            case 1 -> 40;
            case 2 -> 24;
            case 3 -> 20;
            case 4 -> 26;
            case 5 -> 28;
            case 6 -> 14;
            case 7 -> 4;
            case 8 -> 48;
            case 9 -> 43;
            case 10 -> 12;
            case 11 -> 23;
            case 12 -> 8;
            case 13 -> 50;
            case 14 -> 45;
            case 15 -> 21;
            case 16 -> 33;
            case 17 -> 3;
            case 18 -> 9;
            case 19 -> 18;
            case 20 -> 19;
            case 21 -> 34;
            case 22 -> 39;
            case 23 -> 44;
            case 24 -> 53;
            case 25 -> 27;
            case 26 -> 54;
            case 27 -> 25;
            case 28 -> 56;
            case 29 -> 38;
            case 30 -> 52;
            case 31 -> 17;
            case 32 -> 41;
            case 33 -> 10;
            case 34 -> 22;
            case 35 -> 7;
            case 36 -> 11;
            case 37 -> 61;
            case 38 -> 47;
            case 39 -> 46;
            case 40 -> 6;
            case 41 -> 0;
            case 42 -> 51;
            case 43 -> 59;
            case 44 -> 1;
            case 45 -> 5;
            case 46 -> 13;
            case 47 -> 31;
            case 48 -> 62;
            case 49 -> 49;
            case 50 -> 36;
            case 51 -> 35;
            case 52 -> 2;
            case 53 -> 42;
            case 54 -> 30;
            case 55 -> 57;
            case 56 -> 16;
            case 57 -> 58;
            case 58 -> 63;
            case 59 -> 60;
            case 60 -> 32;
            case 61 -> 29;
            case 62 -> 15;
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
        ArgImpl12.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "~?\f\u0019X`b%\u000eEBtr&ETF|t#\u001f\u0019Kexc\u001eCCybc\u0019RM|b9\u0019N\u0004\\e(\u0006eOrx>\u001fES";
        objectArray[1] = "\u0016r\b\r\u0012/\u001d}\u0019Bo7\u000ez\u0010\u000b";
        objectArray[2] = "J\u0015%\bE<|0%\bR`p??CR~p*82\u0000%(kp";
        objectArray[3] = "kA)~V\u0003w[+\"L\u0017gX`3H\u001fa]:~M\u001bt_`\u04f4";
        objectArray[4] = Boolean.TYPE;
        ArgImpl12.e[4] = "java/lang/Boolean";
        objectArray[5] = "\u0017L\u001e\u001a\tM\u000bV\u001cF\u0013Y\u001bUWW\u0017Q\u001dP\r\u001a\u0012U\bRW\u0531";
        objectArray[6] = "jpJH\u000e!jp]\u0014\u0002.p;]\n\u0002;wJ\u000fSR";
        objectArray[7] = "yho6\u000f\rg`uym\u0011`}";
        objectArray[8] = "g?A&XYl0Pi9Wg;T3";
        objectArray[9] = "`']L\ne~/G\u0003mdo4JYKb";
        objectArray[10] = "0Ws\u0016\n\u0019._iYi\r*";
        objectArray[11] = "\u007f*$\r\u0011\fa\">Bl\u001ca";
        objectArray[12] = "K{\u000f\"~1@t\u001em\u00135@h*&!(Dt\u001a&";
        objectArray[13] = "\u001b>&Nz\\\u0007$$\u0012`H\u0017'o\u0003g[\u0011b\"\u000feD\u0015\"%Nx[\u001b/$\u0013{@\u001a+o#gD\u0019-/\u0004X[\u001b/$\u0013{@\u001a+\u0012\tfB";
        objectArray[14] = "\u001aA\t\u0011\ft\u001aA\u001eM\u0000{\u0000\n\u001eS\u0000n\u0007{L\bX/";
        objectArray[15] = "L*~DW\u0016\b:t\u0006i\u0223w`\"B\u001bE\u0015){W\b(Ni/^WYJl(PiAJ8t\u0001XPGm|:";
        objectArray[16] = "JmZ\u001aD\u0000\f;\fJt\u0012\u0018,n\u0019\bqEdY\u001bMJD'E\nt";
        objectArray[17] = "=<\u0016v\u001c\u00078.]c\u007f\u00d5\u0007d\u0007l\u0003\u00046%\u0014o\u00118";
        objectArray[18] = "\bQ\\R_2\fT[\\a(V\u000fK_\u0000%Ji\u0007L\u000e:J\u001b\f\\_31R\\T\u001d\u007f\u0000\u0013OW\u000fC";
        objectArray[19] = "\f\u001a\u0018CO&H\n\u0012\u0001qq7]^]N'P\u001eK_\u000b\u0018\u000b\u001dB\u0002N\u007fH\b@Gq";
        objectArray[20] = "W\u001e\u0013{\u001fx\u0014G\u0010'{v\u0006Np{\u0004e\b^Hv\u0005$[\"K-\u0019cV\u0013\n>\u001aqj";
        objectArray[21] = "Sg5\u007fT~P#gpdw\u0004gKv\u0014km'fy\u0018+\\fuz\n\u0017";
        objectArray[22] = "#s+0<)\"07!\u0005so'=6yuiJy$=v##z`oy\u0013";
        objectArray[23] = "\u0015N\u0005\\\u001a`PH\u00152H0T3\t_B&(KMYCcYOH^M]\u0011\u000f\u001f\u000b\u0018:Y\u000f\u0019R'";
        objectArray[24] = "E\u0001`={k\u0000\u0007pS\u0007\n5xKSyf\u0017S \"?0A\u0003";
        objectArray[25] = "R$;#5\u001dQ`i,\u0005\u0012\u0001/\u007fG8\u000b\u0016=\u007f\u007f5\nWn\u0003";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "\u0005m\u0007Oa0\u0001h\u0000A_=[\u0011\u000bT2;w<\u0017F_x\u0004>\b\u0015.|\u00019\u0006+";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl12.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl12.d[n] = clazz = Class.forName(e[n]);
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
        Field field = ArgImpl12.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl12.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl12.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl12.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl12.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl12.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl12.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl12.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl12.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl12.f(600234245608293L, 0L);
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
        Method method = ArgImpl12.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl12.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl12.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = ArgImpl12.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl12.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl12.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl12.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl12.f(600234245608293L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl12.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl12.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl12.f(600234245608293L, 0L);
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
            if (c == 'j' || c == 'U' || c == 'h' || c == '\u00da') {
                field = ArgImpl12.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl12.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ArgImpl12.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl12.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T add(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


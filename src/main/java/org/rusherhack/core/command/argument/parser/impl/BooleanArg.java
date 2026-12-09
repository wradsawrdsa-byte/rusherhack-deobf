/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.argument.parser.impl.StringCapturerArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BooleanArg
implements IArg<Boolean> {
    public static final String[] TRUE_ALIASES;
    public static final String[] FALSE_ALIASES;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    @Override
    public Boolean parse(CommandProcessingSink stringArray, String string) {
        int n;
        int n2;
        int n3;
        int n4;
        long l;
        block18: {
            l = a ^ 0x4EFED047E69EL;
            BooleanArg booleanArg = this;
            stringArray = TRUE_ALIASES;
            n4 = TRUE_ALIASES.length;
            n3 = StringCapturerArg.string59();
            n = n2 = 3 >> 2;
            while (true) {
                block19: {
                    try {
                        try {
                            try {
                                try {
                                    if (n >= n4) break;
                                    n = stringArray[n2].equalsIgnoreCase(string) ? 1 : 0;
                                    if (n3 != 0) break block18;
                                }
                                catch (class_151 class_1512) {
                                    throw BooleanArg.a(class_1512);
                                }
                                if (n3 != 0) continue;
                            }
                            catch (class_151 class_1513) {
                                throw BooleanArg.a(class_1513);
                            }
                            if (n != 0) {
                            }
                            break block19;
                        }
                        catch (class_151 class_1514) {
                            throw BooleanArg.a(class_1514);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (class_151 class_1515) {
                        throw BooleanArg.a(class_1515);
                    }
                }
                n = ++n2;
            }
            stringArray = FALSE_ALIASES;
            n4 = FALSE_ALIASES.length;
            n = 2 & 5;
        }
        int n5 = n2 = n;
        while (true) {
            block20: {
                try {
                    try {
                        try {
                            if (n5 >= n4) break;
                            n5 = stringArray[n2].equalsIgnoreCase(string) ? 1 : 0;
                            if (n3 != 0) continue;
                        }
                        catch (class_151 class_1516) {
                            throw BooleanArg.a(class_1516);
                        }
                        if (n5 != 0) {
                        }
                        break block20;
                    }
                    catch (class_151 class_1517) {
                        throw BooleanArg.a(class_1517);
                    }
                    return 5 >> 3;
                }
                catch (class_151 class_1518) {
                    throw BooleanArg.a(class_1518);
                }
            }
            n5 = ++n2;
        }
        long unused0 = 0x484B399A524CEA61L ^ l;
        throw new ArgumentException("Invalid boolean: " + string);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData stringArray, String string) {
        Object object2;
        int n;
        String string2;
        int n2;
        int n3;
        int n4;
        block18: {
            long l = a ^ 0x28D84B0F6F5AL;
            BooleanArg booleanArg = this;
            object = new ArrayList();
            stringArray = TRUE_ALIASES;
            n4 = TRUE_ALIASES.length;
            n3 = StringCapturerArg.string59();
            int n5 = n2 = 2 & 5;
            while (n5 < n4) {
                string2 = stringArray[n2];
                try {
                    block19: {
                        try {
                            try {
                                try {
                                    n = string2.toLowerCase().startsWith(string.toLowerCase()) ? 1 : 0;
                                    if (n3 != 0) break block18;
                                    if (n3 != 0) continue;
                                }
                                catch (class_151 class_1512) {
                                    throw BooleanArg.a(class_1512);
                                }
                                if (n != 0) {
                                }
                                break block19;
                            }
                            catch (class_151 class_1513) {
                                throw BooleanArg.a(class_1513);
                            }
                            object.add(string2);
                            if (n3 == 0) break;
                        }
                        catch (class_151 class_1514) {
                            throw BooleanArg.a(class_1514);
                        }
                    }
                    n5 = ++n2;
                }
                catch (class_151 class_1515) {
                    throw BooleanArg.a(class_1515);
                }
            }
            stringArray = FALSE_ALIASES;
            n4 = FALSE_ALIASES.length;
            n = 3 ^ 3;
        }
        int n6 = n2 = n;
        while (n6 < n4) {
            block20: {
                string2 = stringArray[n2];
                try {
                    try {
                        n6 = string2.toLowerCase().startsWith(string.toLowerCase()) ? 1 : 0;
                        if (n3 != 0) continue;
                        if (n6 == 0) break block20;
                    }
                    catch (class_151 class_1516) {
                        throw BooleanArg.a(class_1516);
                    }
                    Object object3 = object;
                    object3.add(string2);
                    return object3;
                }
                catch (class_151 class_1517) {
                    throw BooleanArg.a(class_1517);
                }
            }
            n6 = ++n2;
        }
        try {
            object2 = object;
            if (!Setting.string87()) {
                StringCapturerArg.string153(++n3);
            }
        }
        catch (class_151 class_1518) {
            throw BooleanArg.a(class_1518);
        }
        return object2;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x48F6;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/BooleanArg", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            BooleanArg.d[n2] = BooleanArg.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BooleanArg.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/BooleanArg" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 9;
            case 1 -> 63;
            case 2 -> 19;
            case 3 -> 35;
            case 4 -> 32;
            case 5 -> 51;
            case 6 -> 25;
            case 7 -> 52;
            case 8 -> 31;
            case 9 -> 4;
            case 10 -> 49;
            case 11 -> 47;
            case 12 -> 41;
            case 13 -> 3;
            case 14 -> 50;
            case 15 -> 55;
            case 16 -> 26;
            case 17 -> 58;
            case 18 -> 21;
            case 19 -> 5;
            case 20 -> 62;
            case 21 -> 16;
            case 22 -> 1;
            case 23 -> 53;
            case 24 -> 57;
            case 25 -> 28;
            case 26 -> 34;
            case 27 -> 12;
            case 28 -> 61;
            case 29 -> 48;
            case 30 -> 14;
            case 31 -> 8;
            case 32 -> 60;
            case 33 -> 46;
            case 34 -> 7;
            case 35 -> 11;
            case 36 -> 56;
            case 37 -> 22;
            case 38 -> 18;
            case 39 -> 42;
            case 40 -> 54;
            case 41 -> 29;
            case 42 -> 23;
            case 43 -> 20;
            case 44 -> 10;
            case 45 -> 24;
            case 46 -> 45;
            case 47 -> 30;
            case 48 -> 39;
            case 49 -> 40;
            case 50 -> 43;
            case 51 -> 17;
            case 52 -> 6;
            case 53 -> 15;
            case 54 -> 38;
            case 55 -> 36;
            case 56 -> 37;
            case 57 -> 59;
            case 58 -> 33;
            case 59 -> 13;
            case 60 -> 2;
            case 61 -> 27;
            case 62 -> 44;
            default -> 0;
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
        BooleanArg.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "\"\u000f?\u000bZ!>\u0015=W@5.\u0016vFD=(\u0013,\u000bI$$S-QA8>S\u0011QM9\u0018\t1I[";
        objectArray[1] = "'s[6t<,|Jy\t$?{C0";
        objectArray[2] = "\u007f\u001a;D0Wc\u00009\u0018*Cs\u0003r\t.Ku\u0006(D+O`\u0004r\u0116";
        objectArray[3] = "(8C/<z4\"As&n$!\nb!}\"dGn#b&$@//} ?Id {i:Es=j5dMl>ci\bKn\"j&$es)";
        objectArray[4] = "e\u0005\u000fA \ry\u001f\r\u001d:\u0019i\u001cF\f=\noY\u000b\u0000?\u0015k\u0019\fA\"\ne\u0014\r\u001c!\u0011d\u0010F,=\u0015g\u0016\u0006\u000b\u0002\ne\u0014\r\u001c!\u0011d\u0010;\u0006<\u0013";
        objectArray[5] = "Ue\u00194g\t^j\b{\u000b\nPh\n4'";
        objectArray[6] = "U\ra\u0003^\u0018K\u0005{L<\u0004L\u0018";
        objectArray[7] = "\f\u001fqF\u0013E\u0007\u0010`\trK\f\u001bdS";
        objectArray[8] = Boolean.TYPE;
        BooleanArg.i[8] = "java/lang/Boolean";
        objectArray[9] = "k4y\u0017\u0018hw.{K\u0002|g-0Z\u0005oahm\\\u001eim(y\u00179xp2wW\r";
        objectArray[10] = "\u001fQe\u0017O'jqn\u0018^h\u0017i}\u001fW!\u007f";
        objectArray[11] = "\u000f\u0002:|k2\u0013\u00188 q&\u0003\u001bs1v5\u0005^>=t*\u0001\u001e9|x5\u0007\u000507w3N\u0000< j\"\u0012^4?i+N#) p)\u00073<\"m2\u0012\u0015/\u0013k ";
        objectArray[12] = Integer.TYPE;
        BooleanArg.i[12] = "java/lang/Integer";
        objectArray[13] = Void.TYPE;
        BooleanArg.i[13] = "java/lang/Void";
        objectArray[14] = "b~\u0001x!Nb~\u0016$-Ax5\u0016:-T\u007fDDc}";
        objectArray[15] = "\u007fP2J^\u0007\np9EOHwh*BF\u0001\u001f";
        objectArray[16] = "[\u0018\u0015\u0007\\\\QE\u001cxN$\u0002\u0019\u000fA\u001cT\nG\u000bBb\u001d\u0006[I\u0006\u0012\u0015X_Jx";
        objectArray[17] = "ryZ\u00008T<zV\fJY\"v&Tv\u000b>$XV$Uq\u001a\u0018S.\n\"*LR%QN";
        objectArray[18] = "RH\u001c}\u007fQ\nZ]xA\u03ecl\t\u001f%{[\\]\u001e. 7";
        objectArray[19] = "piJ_\u0010\u0003pfBOn7\u0003Apn90\u000eDbx#\"JlE\u0019\t\u001ar>Y[\u0016";
        objectArray[20] = "7,@\u0012^j3-\u001d\u0001;%bs]\u0012|5\u000b)\u001a\u001b\u00017;}\u001b\u0010Z[7,@\u0012^j3-\u001d\u0001;";
        objectArray[21] = "\u0011XSw\u001c\"H\u0004\u001all\u0276!PP6\u000e+@\fQ2VI";
        objectArray[22] = "qX\u00017(A(\u0004H,X\u056aAP\u0002v:H \f\u0003rb*pY\u0014<gS'\u0011\u0004/X";
        objectArray[23] = "\u001ds,oHd\u0015-(l6y]3:2MUK(4,[_M5>V\u000f)[w-&\u0007w_tSh\fp\u001e\"c<\r{EN";
        objectArray[24] = "\u0001K\u0017O*\t\u0001D\u001f_T\u000bR]\r^THQ\u001c\u000b\u000b6\u001fX[\u001a3mND\u001e\bCe\u0010@\u001dv\u000fo\u0013VBG\u000bnNE'";
        objectArray[25] = "m9\u0005GCyeg\u0001D=u3@\u001d\u0001Ps\u001fm\u0001\u0013=0i{C\u0000M87\u007f@~";
        objectArray[26] = "i\u0012\u001a \nLi\u001d\u00120t_S\u0017C'\u0018\\2B\u00127M6:F\u00000\u001eWo\u0017\u0010et";
        objectArray[27] = "O\u0011\u0005B\u0007.O\u001e\rRy\b/ )i0\u001044?s\"T\u001c\u0013^Y\u001alN\u000f\u001cF";
        objectArray[28] = "uQ-\u0011m4p\u0014>\u000b\u0002\u0172OP\u007f\u000e;%?X!\n8[vT=H|+~\n9K\u0002";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "{I\u001a3b\\s\u0017\u001e0\u001cW>\u001d\u001fvgs#\b\u0005\n%\u0011=M\u001bz-O9Ne4&Hx\u0018U`'C#t";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BooleanArg.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                BooleanArg.h[n] = clazz = Class.forName(i[n]);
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
        Field field = BooleanArg.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BooleanArg.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = BooleanArg.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanArg.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanArg.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanArg.c(clazz3, string2, clazz2)) != null) {
                    BooleanArg.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanArg.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanArg.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanArg.f(519391564493263L, 0L);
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
        Method method = BooleanArg.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BooleanArg.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = BooleanArg.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = BooleanArg.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanArg.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanArg.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanArg.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanArg.f(519391564493263L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanArg.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanArg.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanArg.f(519391564493263L, 0L);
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
            if (c == '\u00ef' || c == '\u00fe' || c == 'L' || c == 'e') {
                field = BooleanArg.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ef' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BooleanArg.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BooleanArg.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/BooleanArg" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanArg.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(BooleanArg.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
    static <T> T c(Object... args) { return null; }
}


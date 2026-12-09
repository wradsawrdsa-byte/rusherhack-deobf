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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.argument.parser.impl.StringCapturerArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public final class EnumArg<T extends java.lang.Enum<T>>
implements IArg<T> {
    private static final long a = RusherhackImpl47.a(-7280006404908680009L, 1352339276565283218L, MethodHandles.lookup().lookupClass()).a(267874782100771L);
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

// [decompilation] body replaced: obfuscated control flow
    @Override
    public T parse(CommandProcessingSink var1_1, String var2_2) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Override
    public List<String> getSuggestions(CommandProcessingSink arrayList, CommandData$ArgumentData object, String string) {
        ArrayList<String> arrayList2;
        block9: {
            int n;
            Enum[] enumArray;
            int n2;
            Enum[] enumArray2;
            block8: {
                long l = a ^ 0x629D39A4209FL;
                EnumArg enumArg = enumArray2;
                enumArray2 = object;
                object = enumArg;
                arrayList = new ArrayList();
                n2 = StringCapturerArg.field611();
                enumArray = enumArray2 = enumArray2.type();
                try {
                    try {
                        if (n2 == 0) break block8;
                        if (!enumArray.isEnum()) break block9;
                    }
                    catch (class_151 class_1512) {
                        throw EnumArg.a(class_1512);
                    }
                    enumArray = enumArray2;
                }
                catch (class_151 class_1513) {
                    throw EnumArg.a(class_1513);
                }
            }
            enumArray2 = (Enum[])enumArray.getEnumConstants();
            int n3 = enumArray2.length;
            int n4 = n = 2 & 5;
            while (n4 < n3) {
                Enum enum_ = enumArray2[n];
                try {
                    arrayList2 = arrayList;
                    if (n2 == 0) return arrayList2;
                    arrayList2.add(StringUtils.toTitleCase(enum_.name()));
                    n4 = ++n;
                }
                catch (class_151 class_1514) {
                    throw EnumArg.a(class_1514);
                }
            }
        }
        arrayList2 = arrayList;
        return arrayList2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[40];
        i = new String[40];
        EnumArg.b();
        e = new HashMap(13);
        long l = a ^ 0x372DE893521CL;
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
        String string = "\u00da\u00e7Yr\u008dj\u0002\u00b7~\u00de\u001cDGA\u009a\u0086\u008e\u0017\u00da\u00a6\u00d0\u008eR\u00e9CFU\u0090\u0010\"\u00b98L\u0095\u001d\u0089a\u0015\u0097\u00d3\u0089a\u00a6\u00f7:<@i0\u0095\u00c4\u0010\u00d6\u00dd\u00d8u\u00bd @hx:\u00fa*9\u00aex\u00f6\u00eb$eO\"n\u007f\u00be\u00c7\u009c\u00ee\u000f\n\u0012\u001a\u00a2\u00bck\u008b\u0091/'\u001c\u00d8\u00ba2^Fj";
        int n2 = "\u00da\u00e7Yr\u008dj\u0002\u00b7~\u00de\u001cDGA\u009a\u0086\u008e\u0017\u00da\u00a6\u00d0\u008eR\u00e9CFU\u0090\u0010\"\u00b98L\u0095\u001d\u0089a\u0015\u0097\u00d3\u0089a\u00a6\u00f7:<@i0\u0095\u00c4\u0010\u00d6\u00dd\u00d8u\u00bd @hx:\u00fa*9\u00aex\u00f6\u00eb$eO\"n\u007f\u00be\u00c7\u009c\u00ee\u000f\n\u0012\u001a\u00a2\u00bck\u008b\u0091/'\u001c\u00d8\u00ba2^Fj".length();
        int n3 = 48;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EnumArg.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                c = stringArray;
                d = new String[2];
                break;
            }
            n3 = string.charAt(n4);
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7FAA;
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
                throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/EnumArg", exception);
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
            EnumArg.d[n2] = EnumArg.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EnumArg.a(n, l);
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
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/EnumArg" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 55;
            case 1 -> 18;
            case 2 -> 49;
            case 3 -> 37;
            case 4 -> 26;
            case 5 -> 57;
            case 6 -> 5;
            case 7 -> 14;
            case 8 -> 27;
            case 9 -> 17;
            case 10 -> 36;
            case 11 -> 51;
            case 12 -> 0;
            case 13 -> 16;
            case 14 -> 34;
            case 15 -> 31;
            case 16 -> 61;
            case 17 -> 10;
            case 18 -> 19;
            case 19 -> 59;
            case 20 -> 8;
            case 21 -> 7;
            case 22 -> 28;
            case 23 -> 6;
            case 24 -> 38;
            case 25 -> 50;
            case 26 -> 23;
            case 27 -> 45;
            case 28 -> 42;
            case 29 -> 58;
            case 30 -> 1;
            case 31 -> 25;
            case 32 -> 4;
            case 33 -> 39;
            case 34 -> 33;
            case 35 -> 41;
            case 36 -> 29;
            case 37 -> 3;
            case 38 -> 24;
            case 39 -> 63;
            case 40 -> 46;
            case 41 -> 40;
            case 42 -> 20;
            case 43 -> 54;
            case 44 -> 15;
            case 45 -> 52;
            case 46 -> 11;
            case 47 -> 48;
            case 48 -> 2;
            case 49 -> 60;
            case 50 -> 13;
            case 51 -> 53;
            case 52 -> 44;
            case 53 -> 47;
            case 54 -> 22;
            case 55 -> 43;
            case 56 -> 9;
            case 57 -> 30;
            case 58 -> 35;
            case 59 -> 32;
            case 60 -> 56;
            case 61 -> 12;
            case 62 -> 62;
            default -> 21;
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
        EnumArg.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "/\u001diLJ73\u0007k\u0010P##\u0004 \u0001W0%A}\u0007L6)\u0001iLk'4\u001bg\f_";
        objectArray[1] = Boolean.TYPE;
        EnumArg.i[1] = "java/lang/Boolean";
        objectArray[2] = "dp\u0015\u0007'\u001do\u007f\u0004HJ\u001dob\u0010";
        objectArray[3] = "C\u0015XqE\u0001H\u001aI>8\u0019[\u001d@w";
        objectArray[4] = "Kq\u000fk\"~Wk\r78jGhF&?yA-\u000b*=fEm\fk yK`\r6#bJdF\u0006?fIb\u0006!\u0000yK`\r6#bJd;,>`";
        objectArray[5] = "*^\u0018B\u001fm6D\u001a\u001e\u0005y&GQ\u000f\u0002j \u0002\u001c\u0003\u0000u$B\u001bB\u001dj*O\u001a\u001f\u001eq+KQ/\u0002u(M\u0011\b=j*O\u001a\u001f\u001eq+K,\u0005\u0003saa\u001a\u0018\u0005w!|\r\u0003\u000e}6_\u0010\u001e";
        objectArray[6] = "\u0000U},N\u0018\u001cO\u007fpT\f\fL4aS\u001f\n\tymQ\u0000\u000eI~,\u007f\u0002\u0002J{lX)\u000eS{&q\b\u001bOufx\f\u001bF";
        objectArray[7] = "?5D(55!=^gW);?W-S!&<\u007f(k";
        objectArray[8] = Integer.TYPE;
        EnumArg.i[8] = "java/lang/Integer";
        objectArray[9] = "\u0010J\u0011H^\u0007\fP\u0013\u0014D\u0013\u001cSX\u0005C\u0000\u001a\u0016\u0015\tA\u001f\u001eV\u0012HM\u0000\u0018M\u001b\u0003B\u0006QH\u0017\u0014_\u0017\r\u0016\u001f\u000b\\\u001eQ}\u0018\u0013A3\r_";
        objectArray[10] = "W\fxKR\u0016W\fo\u0017^\u0019MGo\t^\fJ6=P\u000e";
        objectArray[11] = " LqOQ7<Vs\u0013K#,U8\u0002L0*\u0010u\u000eN/.PrOB0(K{\u0004M6aNw\u0013P'=\u0010\u007f\fS.amb\u0013J,(}w\u0011W7=[d Q%";
        objectArray[12] = "Lh<b\u001c}9H7m\r2XF<f\th,";
        objectArray[13] = "\u0015-^\u007f\u007fn\u000b%D0\u001dr\f8";
        objectArray[14] = "\b\u0015Y?9\u001a\u0003\u001aHpX\u0014\b\u0011L*";
        objectArray[15] = "w(o\u0019?^k2mE%J{1&T\"Y}tkX Fy4l\u0019\u000eDu7iY)oy.i\u0013\fY\u007f/eR#_\\;|V";
        objectArray[16] = "\u000e8P\rA1\u0012\"RQ[%\u0002!\u0019@\\6\u0004dBWZ(\u0012ddWA-\u000f-bWZ(\u0012";
        objectArray[17] = Void.TYPE;
        EnumArg.i[17] = "java/lang/Void";
        objectArray[18] = "\u0003\u007f.\\D\u0002\bp?\u0013/\u0000\u001cs";
        objectArray[19] = "K\u0005J\u00190\tU\rPV_\u000eS\u0005E4w\u000fU";
        objectArray[20] = "nox\r\\\u0002tvzq\u052di04~\u000eC\u000bknh@,";
        objectArray[21] = "v[i\u0000Z\u0017$Em\u001f!\u0004vR\u0002\b\u001f]~U{\u001f\u0011\\$>;XE\u0012u\\`\u0002S\\\u001a";
        objectArray[22] = "X\f2?!\u000e\u000f\u0018v8\\\u000e\f\u001fR>9\u0019\u0005\u000eO69\faYq .X\f\u000f{f:a";
        objectArray[23] = "x0)hB\u0017{s6n%\u0005.u\u0007p_\u0010.o0@C\u00169xL6X\u000bzb0v\u0018\u0014\"\t";
        objectArray[24] = "/\u000f]uHLx\u001b\u0019r5Bm-\u0000hP#/Y\u0002jZAt\u0003\u0014$5";
        objectArray[25] = "jy\u000b\u000f,'*9\u0014WG4<x/[;;6h&_;2Q8\u0007K$8m`\nW [";
        objectArray[26] = "|YiW\\1/\u001ai\u000683!Ucg\u0005:*\u001fnXGr*N\u000e";
        objectArray[27] = "X,fT6DX+7N\fKfol\u0016kF\u0006?xL3\"Y52JhB\t!h\u0012\f";
        objectArray[28] = "$p\t(\u0004yy5\u001ako\u027b\u0014t\u0002=W$+6J=\u0006D";
        objectArray[29] = "HO,P\u0001B\u001f[hW|B\u001c\\ZV\u0001H:GqK\u0000D\u0017\\l0LA\u001dPkT\u0018H\u0010\u001e\u0017";
        objectArray[30] = "/Qaoj(r\u0014r,\u0001\u0551\u001fUjz9u \u0017\"zh\u0015";
        objectArray[31] = "H``\u001dx`\u001ej&\tA`\u000bev\u000b:L\u001d~x\u0015,F\u001bcro{u\rj&\u0002-\u007fK~\u001fVxi\rw}\r\"\u007fC\u0018";
        objectArray[32] = "Ce\u0007T|W\r<\u0013BB^\u001f$a\u00060[J8^Dx[\u001bX\b\u0005rU\u0019!\u001f\u000bs\u000fr";
        objectArray[33] = "AU\u00040\u007fbL\u0017\r;\u0000nZ\u0014P\n9}\u0010\f@eniT\u000b=";
        objectArray[34] = "\u0007E_#M|\u0007B\u000e9wbPCK7w!\u0000\\U=\n\"CCSZMbFK\t7\u001bh\u0000_06N'@\u0006Q*Lp\u00009";
        objectArray[35] = "9_cD8S(\\!QBD4d{J&U\u0018Qa[B\u0002+Gh\u000f/T!\u0001|6x@,J#[.Jj^\u001a";
        objectArray[36] = "\u000b\u0000OV`@\u0011\u0019M*\u01f4+U[IU\u007fI\u000e\u0001_\u001b\u0010@S\u0005FSo\u0017\u0013\u000eC*";
        objectArray[37] = "wVif/MkT>&\u0010Jr\n9\u001f*Td\u001dmr|^\"\tT";
        objectArray[38] = "rE\u0013,@U*H\u000f(#\u00004G\u0013*N\u000f2Sn~\u001e\u000f!\u0016\b0G\u001b7(";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "\u0019Ds Q?Y\u0004lx:,OEJp@8OU[cU>GTteAC\u001eGu)^:M\u0004ux:";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EnumArg.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                EnumArg.h[n] = clazz = Class.forName(i[n]);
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
        Field field = EnumArg.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EnumArg.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EnumArg.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = EnumArg.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EnumArg.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EnumArg.c(clazz3, string2, clazz2)) != null) {
                    EnumArg.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EnumArg.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EnumArg.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EnumArg.f(1033199622591882L, 0L);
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
        Method method = EnumArg.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EnumArg.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EnumArg.e(l, l2);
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
                clazz3 = EnumArg.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EnumArg.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EnumArg.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EnumArg.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EnumArg.f(1033199622591882L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EnumArg.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EnumArg.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EnumArg.f(1033199622591882L, 0L);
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
            if (c == 'd' || c == 'N' || c == '\u00cf' || c == '\u00de') {
                field = EnumArg.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EnumArg.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EnumArg.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/EnumArg" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EnumArg.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EnumArg.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}


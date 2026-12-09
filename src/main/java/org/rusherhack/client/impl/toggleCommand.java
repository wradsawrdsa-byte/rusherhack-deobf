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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.local.LocalAccess;

public final class toggleCommand
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public toggleCommand() {
        super("toggle", "Toggle features on/off");
        long l = b ^ 0x3668D739B6A0L;
        toggleCommand c_27BC2F = this;
        long unused0 = 0x770C64A922F86BAEL ^ l;
        long unused1 = 0x6EB2FD6AA02FF782L ^ l;
        String[] stringArray = new String[4 ^ 5];
        stringArray[2 & 5] = "3";
        c_27BC2F.addAliases(stringArray);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"feature", "state"})
    private String field437(IFeature iFeature, Optional<Boolean> optional) {
        long l;
        block7: {
            String string;
            String string2;
            block9: {
                block8: {
                    IFeature iFeature2;
                    block6: {
                        l = b ^ 0x24F260A54C2CL;
                        String string3 = Rusherhack$130.field273();
                        toggleCommand c_27BC2F = iToggleable;
                        try {
                            try {
                                iFeature2 = iFeature;
                                if (string3 == null) break block6;
                                if (!(iFeature2 instanceof IToggleable)) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw toggleCommand.a(class_1512);
                            }
                            iFeature2 = iFeature;
                        }
                        catch (class_151 class_1513) {
                            throw toggleCommand.a(class_1513);
                        }
                    }
                    IToggleable iToggleable = (IToggleable)((Object)iFeature2);
                    try {
                        IToggleable iToggleable2 = iToggleable;
                        Objects.requireNonNull(iToggleable2);
                        Consumer<Boolean> consumer = iToggleable2::setToggled;
                        Object object = iToggleable;
                        Objects.requireNonNull(object);
                        optional.ifPresentOrElse(consumer, (Runnable)((Object)((Consumer)((Object)((Runnable)((IToggleable)object)::toggle)))));
                        string2 = iFeature.getName();
                        if (!iToggleable.isToggled()) break block8;
                        long unused0 = 0x7B460E402B326D2DL ^ l;
                        string = " !";
                        break block9;
                    }
                    catch (class_151 class_1514) {
                        throw toggleCommand.a(class_1514);
                    }
                }
                long unused1 = 0x24F10639449D7770L ^ l;
                string = "(.!";
            }
            long unused2 = 0x6056B0BC35C8218CL ^ l;
            long unused3 = 0x62B9F9FB35ACD27FL ^ l;
            return "Toggled " + string2 + " to " + string;
        }
        long unused4 = 0x23C41F33B83FCBF6L ^ l;
        return "Feature is not toggleable";
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x9EE;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/toggleCommand", exception);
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
            toggleCommand.d[n2] = toggleCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = toggleCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/toggleCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 31;
            case 2 -> 58;
            case 3 -> 52;
            case 4 -> 23;
            case 5 -> 44;
            case 6 -> 0;
            case 7 -> 8;
            case 8 -> 47;
            case 9 -> 41;
            case 10 -> 50;
            case 11 -> 32;
            case 12 -> 53;
            case 13 -> 18;
            case 14 -> 1;
            case 15 -> 55;
            case 16 -> 40;
            case 17 -> 21;
            case 18 -> 59;
            case 19 -> 46;
            case 20 -> 19;
            case 21 -> 11;
            case 22 -> 35;
            case 23 -> 13;
            case 24 -> 57;
            case 25 -> 26;
            case 26 -> 12;
            case 27 -> 29;
            case 28 -> 33;
            case 29 -> 61;
            case 30 -> 15;
            case 31 -> 2;
            case 32 -> 43;
            case 33 -> 6;
            case 34 -> 30;
            case 35 -> 36;
            case 36 -> 49;
            case 37 -> 7;
            case 38 -> 45;
            case 39 -> 25;
            case 40 -> 27;
            case 41 -> 14;
            case 42 -> 20;
            case 43 -> 28;
            case 44 -> 54;
            case 45 -> 39;
            case 46 -> 34;
            case 47 -> 42;
            case 48 -> 22;
            case 49 -> 24;
            case 50 -> 17;
            case 51 -> 38;
            case 52 -> 4;
            case 53 -> 16;
            case 54 -> 51;
            case 55 -> 56;
            case 56 -> 37;
            case 57 -> 10;
            case 58 -> 60;
            case 59 -> 5;
            case 60 -> 63;
            case 61 -> 62;
            case 62 -> 9;
            default -> 48;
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
        toggleCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "e{u=ajyawa{~ib<p|mo'q|~rkgv=R}y}`rpkIf\u007f~rqn";
        objectArray[1] = "D9H-CU1\u0019C\"R\u001aL\u0001P%[S$";
        objectArray[2] = Void.TYPE;
        toggleCommand.i[2] = "java/lang/Void";
        objectArray[3] = "@8MIzx\\\"O\u0015`lL!\u0004\u0004g\u007fJdO\u0011mc[dY\u0012j~L8C\u0005m#|?H\u0014k\u007fF(O\u0015Jl\\/";
        objectArray[4] = "o\u0018^E [d\u0017O\n]Cw\u0010FC";
        objectArray[5] = "uIRf^IkAH)?^uMGs\u0003";
        objectArray[6] = "5\u001b\u001e\u0006\u0018S>\u0014\u000fIy]5\u001f\u000b\u0013";
        objectArray[7] = "*-l2Cd67nnYp&4%\u007f]x 1\u007f2X|53%\u00a6";
        objectArray[8] = "?\u0010\u001d\u00161\n#\n\u001fJ+\u001e3\tT[,\r5L\u0013V7\u001a\"\u0004\u001b[&\f~+4Y.\u001a4";
        objectArray[9] = "\u0002D\u0012\u0004\t\u0001\u001e^\u0010X\u0013\u0015\u000e][I\u0014\u0006\b\u0018\u0016E\u0016\u0019\fX\u0011\u0004\u001a\u0006\nC\u0018O\u0015\u0000Ce\u0001X\u0012\u001a\nu\u0014Z\u000f\u0001\u001fS";
        objectArray[10] = "pKJ\u0010A~nCP_ {nCS\u001f\u000eg";
        objectArray[11] = "\\z^l\r9BrD#E9Xx\\dL\"\u0018XGcP9[~Z";
        objectArray[12] = "\u0012nxN\u0001J\u0019ai\u0001}S\u0016aoMCC";
        objectArray[13] = "xiD`J:dsF<P.tp\r-T&ruW`Q\"gw\r\u04da";
        objectArray[14] = "\u0016!\r,\"\u0015\u0016!\u001ap.\u001a\fj\u001an.\u000f\u000b\u001bH7~";
        objectArray[15] = "=\u0006kx;O!\u001ci$![1\u001f\"5&H7Ze8=_ \u0012m5,I|=X9.]>\u0011m4%_";
        objectArray[16] = Boolean.TYPE;
        toggleCommand.i[16] = "java/lang/Boolean";
        objectArray[17] = "+0O2^Oh5V}:\b}(M!@\u001fV6V\u0006G\u0016tQ\f+\u0001\u0012{3A:C\u0015\u0010m[{Z\u0019r J9]r";
        objectArray[18] = "g=\u00196\u000fH0oOp>\u0272Z=LqQ\u001c1v\u00141D,";
        objectArray[19] = "XTZ\u000bc4\u0014P\\\u0019\u0006{f\f\u001f\u001cig\rGG\\|W]\rX\u000e6<\u0016U\u0018\u001b\u0006";
        objectArray[20] = "Lk\u000f\u00152Y\u001c{\u0006vdT\u001bS\u0002\u0017dC\u001aaf\bvU\u0006b\u0006\u0015tFw#\u001a\f`W\u0017q\rMj8";
        objectArray[21] = "+L\u0010\u000e\u001aVh\u0017A\u000b$^zwR[_RrSoLi[oB(\u0006\u001a^nWY\bK@~/\u0018S\u0019\u0005/\u0013E\r\u001aB\u0014\u0016TLIPtDC\rC?";
        objectArray[22] = "\t\u001d+\u0011B\u0017\\\u00011\u00192G8\u0010t\u000b^\\C\u001d+EQ.QE9\u0016@U\\\u001aw\u00192";
        objectArray[23] = "\u000f]j\u0017iJ\u0000D`E\u000f\u0017\u001d}}C`\u0012\u000bM\u001aFn\u0017\nBqG~\u0018\u0004!";
        objectArray[24] = "qn*`) ,0kj\u0011<K7i&~  |1fk\u0010p6.4!{;nn!\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "+k\u0010\u0014,&\u007f(\u0013\u0000H7x):\u0016-5\u0015nF\u0002'h~%\u001eB2X";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = toggleCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                toggleCommand.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = toggleCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = toggleCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = toggleCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = toggleCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = toggleCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = toggleCommand.g(clazz3, string2, clazz2)) != null) {
                    toggleCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = toggleCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        toggleCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = toggleCommand.n(440366002484208L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = toggleCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = toggleCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = toggleCommand.m(l, l2);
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
                clazz3 = toggleCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = toggleCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = toggleCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        toggleCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = toggleCommand.n(440366002484208L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = toggleCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        toggleCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = toggleCommand.n(440366002484208L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d6' || c == '\u00f8' || c == 'k' || c == '\u00f0') {
                field = toggleCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = toggleCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = toggleCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/toggleCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(toggleCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(toggleCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


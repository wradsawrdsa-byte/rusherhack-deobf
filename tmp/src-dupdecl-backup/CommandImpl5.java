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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl5
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public CommandImpl5() {
        super(RusherhackImpl26.field571(")83>!."), "Toggles module toggle notifications");
        long l = b ^ 0x2727C19B4DD3L;
        long unused0 = 0x575E7880C645F77BL ^ l;
        long unused1 = 0x15E30B04288DABAEL ^ l;
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"module"})
    public String string107(Module globals) {
        CallSite callSite;
        String string;
        Object[] objectArray;
        String string2;
        Globals globals3;
        long l;
        block12: {
            block11: {
                boolean bl;
                Globals globals2;
                block9: {
                    block10: {
                        l = b ^ 0x4596851DE321L;
                        String string3 = Rusherhack$130.field273();
                        CommandImpl5 c_5A4EA1 = globals3;
                        globals3 = globals;
                        globals = c_5A4EA1;
                        try {
                            try {
                                Globals globals2 = globals3;
                                globals2 = globals2;
                                bl = ((Module)globals4).shouldNotify();
                                if (string3 == null) break block9;
                                if (bl) break block10;
                            }
                            catch (class_151 class_1512) {
                                throw CommandImpl5.a(class_1512);
                            }
                            bl = (4 ^ 5) != 0;
                            break block9;
                        }
                        catch (class_151 class_1513) {
                            throw CommandImpl5.a(class_1513);
                        }
                    }
                    bl = false;
                }
                try {
                    ((Module)globals2).setNotify(bl);
                    long unused0 = 0x19E1EAA99551E1DEL ^ l;
                    string2 = RusherhackImpl26.field571("<enc:47fc346e>");
                    Object[] objectArray = new Object[2];
                    objectArray = objectArray;
                    objectArray = objectArray2;
                    int n = 5 >> 3;
                    if (!((Module)globals3).shouldNotify()) break block11;
                    long unused1 = 0x7B09814C2C9C7D27L ^ l;
                    string = Pair.$("l&H*E-M");
                    break block12;
                }
                catch (class_151 class_1514) {
                    throw CommandImpl5.a(class_1514);
                }
            }
            long unused2 = 0x6278BBCAE73147CAL ^ l;
            string = RusherhackImpl26.field571("<enc:abc771e>");
        }
        try {
            objectArray3[n] = string;
            objectArray[5 >> 2] = ((Module)globals3).getName();
            callSite = CommandImpl5.b("W", string2, (Object)objectArray, (long)-7529640682327348190L, (long)l);
            if (!Setting.string87()) {
                Rusherhack$130.invoke113("yOyxXb");
            }
        }
        catch (class_151 class_1515) {
            throw CommandImpl5.a(class_1515);
        }
        return callSite;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6F44;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl5", exception);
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
            CommandImpl5.d[n2] = CommandImpl5.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl5.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl5" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 18;
            case 1 -> 26;
            case 2 -> 42;
            case 3 -> 5;
            case 4 -> 16;
            case 5 -> 43;
            case 6 -> 10;
            case 7 -> 47;
            case 8 -> 49;
            case 9 -> 7;
            case 10 -> 13;
            case 11 -> 27;
            case 12 -> 19;
            case 13 -> 41;
            case 14 -> 20;
            case 15 -> 40;
            case 16 -> 37;
            case 17 -> 56;
            case 18 -> 12;
            case 19 -> 35;
            case 20 -> 6;
            case 21 -> 1;
            case 22 -> 9;
            case 23 -> 0;
            case 24 -> 62;
            case 25 -> 21;
            case 26 -> 34;
            case 27 -> 54;
            case 28 -> 25;
            case 29 -> 30;
            case 30 -> 51;
            case 31 -> 2;
            case 32 -> 8;
            case 33 -> 11;
            case 34 -> 61;
            case 35 -> 22;
            case 36 -> 15;
            case 37 -> 55;
            case 38 -> 53;
            case 39 -> 46;
            case 40 -> 60;
            case 41 -> 44;
            case 42 -> 17;
            case 43 -> 36;
            case 44 -> 63;
            case 45 -> 58;
            case 46 -> 33;
            case 47 -> 32;
            case 48 -> 14;
            case 49 -> 57;
            case 50 -> 24;
            case 51 -> 52;
            case 52 -> 59;
            case 53 -> 45;
            case 54 -> 23;
            case 55 -> 28;
            case 56 -> 4;
            case 57 -> 31;
            case 58 -> 48;
            case 59 -> 38;
            case 60 -> 50;
            case 61 -> 29;
            case 62 -> 39;
            default -> 3;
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
        CommandImpl5.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "z6&o\u0000-f,$3\u001a9v/o\"\u001d*pj45\u001b4fj\u0011 \u001b*";
        objectArray[1] = "\u001dU`0\u0018e\u0016Zq\u007fe}\u0005]x6";
        objectArray[2] = "\u0007\u001d8@T\u001d\u001b\u0007:\u001cN\t\u000b\u0004q\rJ\u0001\r\u0001+@O\u0005\u0018\u0003q\u00d4";
        objectArray[3] = "\u0011\u0012\bGlr\r\b\n\u001bvf\u001d\u000bA\nrn\u001b\u000e\u001bG\u007fw\u0017N\t\f\u007fs\u000b\u0012\nGsh\u001a\u0015\u0003\f0J\u0011\u0004\u001a\u0005{";
        objectArray[4] = Boolean.TYPE;
        CommandImpl5.i[4] = "java/lang/Boolean";
        objectArray[5] = Void.TYPE;
        CommandImpl5.i[5] = "java/lang/Void";
        objectArray[6] = "0;S\f-$,!QP70<\"\u001aA0#:gGG+%6'S\f\f4+=]L8";
        objectArray[7] = "$-\u001d5;\u001987\u001fi!\r(4Tx%\u0005.1\u000e5 \u0001;3T\u00da";
        objectArray[8] = "W\u0006,u/jK\u001c.)5~[\u001fe81v]\u001a?u4rH\u0018e\u02c1";
        objectArray[9] = "I-e\rf1I-rQj>SfrOj+T\u0017 \u0016:";
        objectArray[10] = " $=\u0012L\fU\u00046\u001d]C4\n=\u0016Y\u0019@";
        objectArray[11] = "ysFY@ar|W\u0016!oywSL";
        objectArray[12] = "=+H`\u0017/>8O\u0010D\u0013h\u007f\u000fiYw(z\u001fyh*n=\u000b!\fjk-\u001b\u0010";
        objectArray[13] = "t4\u0007tU>!.\n3i&.5\u0014k\u0005\u001b).\ba\u0018]t.Ra\u0007!%*\nei";
        objectArray[14] = "*\nB\u0004zdpZO@\u0000\u04ac\u0017\u000e@\u0006yksNE\u0016iZ.\b\u0002\u00021>n\r\u0012\u0012\u0000";
        objectArray[15] = "K_'\u0016W\u0003O\u0006<\u0014h\u0010v\u0007&A\u0014\u0017\u001bY+DRyHF5Q\u0006\u0014\u0016K0\u0017h";
        objectArray[16] = "QRN\u0014$\u0015\u0001UY\u0007\u0015\u022ah\u000b\u001e\nlE\fK\u001b\u001a|t";
        objectArray[17] = "Eh\nP<?\u0010r\u0007\u0017\u0000'\u0012r\"L|=\u0011\u007fd\u0011|g\u0011`\u0018@x?\u0015\u000eX\u0013=aCn\u0005\u0015n5\u007f";
        objectArray[18] = "1Kw\u0014\u0001\u00042_u\u0005=\u03b3\r\u0014nOS\u0006qEj\u0017Wh";
        objectArray[19] = "5*Ov\u0019q`0B1%}b0gd@\u007f\u000fu\u001ep\\#k5\u001b`L\u0012";
        objectArray[20] = "QJ$\u0011k$\u0001M3\u0002Z\u04ach\u0013t\u000f#t\fSq\u001f3ET\u0012vOf%\t\u0014%\u001bZ";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "\u0017Tv\u0004\u0000\u0004WQf\u00141\u000eI\u0011n\u0014M`\u0017Tv\u0004\u0000\u0004WQf\u00141^\\Qv\fM\u001a\u0017R7}\b_S\u0012:\u0019HZC\u0002\u000b";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl5.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl5.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl5.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl5.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl5.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl5.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl5.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl5.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl5.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl5.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl5.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl5.n(784341174321957L, 0L);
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
        Method method = CommandImpl5.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl5.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl5.m(l, l2);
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
                clazz3 = CommandImpl5.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl5.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl5.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl5.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl5.n(784341174321957L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl5.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl5.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl5.n(784341174321957L, 0L);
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
            if (c == '\u00a3' || c == 'n' || c == 'r' || c == '\u00fd') {
                field = CommandImpl5.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl5.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl5.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl5.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl5.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


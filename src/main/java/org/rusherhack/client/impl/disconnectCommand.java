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
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.namemcCommand;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public final class disconnectCommand
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor
    public String field193() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public disconnectCommand() {
        super("disconnect", "Disconnect from your current game session");
        long l = b ^ 0x21DA2ACEE9FFL;
        int n = namemcCommand.field439();
        disconnectCommand c_872F98 = this;
        long unused0 = 0x181E95F727B5777L ^ l;
        long unused1 = 0x5D7B85F09AB55195L ^ l;
        String[] stringArray = new String[3];
        long unused2 = 0x12C7CB52EB3333EDL ^ l;
        stringArray[3 ^ 3] = "PJ";
        long unused3 = 0x3CD2E946F425F44EL ^ l;
        stringArray[4 ^ 5] = Version.$("quit");
        long unused4 = 0x6F0E5F2159B395F7L ^ l;
        stringArray[2] = InputBuilder.$("EQHBL");
        c_872F98.addAliases(stringArray);
        int n2 = n;
        try {
            if (Setting.string140()) {
                namemcCommand.invoke127(++n2);
            }
        }
        catch (class_151 class_1512) {
            throw disconnectCommand.a(class_1512);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A0;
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
                throw new RuntimeException("org/rusherhack/client/impl/disconnectCommand", exception);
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
            disconnectCommand.d[n2] = disconnectCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = disconnectCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/disconnectCommand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 27;
            case 1 -> 26;
            case 2 -> 46;
            case 3 -> 51;
            case 4 -> 36;
            case 5 -> 17;
            case 6 -> 39;
            case 7 -> 58;
            case 8 -> 34;
            case 9 -> 32;
            case 10 -> 48;
            case 11 -> 2;
            case 12 -> 1;
            case 13 -> 10;
            case 14 -> 15;
            case 15 -> 9;
            case 16 -> 43;
            case 17 -> 60;
            case 18 -> 63;
            case 19 -> 42;
            case 20 -> 25;
            case 21 -> 19;
            case 22 -> 6;
            case 23 -> 47;
            case 24 -> 40;
            case 25 -> 14;
            case 26 -> 56;
            case 27 -> 50;
            case 28 -> 31;
            case 29 -> 16;
            case 30 -> 21;
            case 31 -> 29;
            case 32 -> 35;
            case 33 -> 0;
            case 34 -> 49;
            case 35 -> 8;
            case 36 -> 13;
            case 37 -> 23;
            case 38 -> 7;
            case 39 -> 41;
            case 40 -> 30;
            case 41 -> 52;
            case 42 -> 11;
            case 43 -> 59;
            case 44 -> 24;
            case 45 -> 53;
            case 46 -> 44;
            case 47 -> 28;
            case 48 -> 55;
            case 49 -> 45;
            case 50 -> 4;
            case 51 -> 57;
            case 52 -> 20;
            case 53 -> 18;
            case 54 -> 54;
            case 55 -> 37;
            case 56 -> 12;
            case 57 -> 3;
            case 58 -> 38;
            case 59 -> 62;
            case 60 -> 22;
            case 61 -> 61;
            case 62 -> 5;
            default -> 33;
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
        disconnectCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "\u0019;C\u0017>\u001c\u0019;TK2\u0013\u0003pTU2\u0006\u0004\u0001\u0004\bc";
        objectArray[1] = "Xn\u00189xwXn\u000fetxB%\u000f{tmET[##";
        objectArray[2] = "g\u007f\u0002\nc6{e\u0000Vy\"kfKG}*mc\u0011\nx.xaK\u044f";
        objectArray[3] = Integer.TYPE;
        disconnectCommand.i[3] = "java/lang/Integer";
        objectArray[4] = "tO\u0016IW.hU\u0014\u0015M:xV_\u0004I2~S\u0005ID+r\u0013\u0004\u0013L7h\u00138\tU.o\u007f\u0004\u000eI?~O";
        objectArray[5] = "g\u0004->\u001a\u0014l\u000b<qg\f\u007f\f58";
        objectArray[6] = "\u0019\u0012f\u000fF\u0019\u0005\bdS\\\r\u0015\u000b/BX\u0005\u0013\u000eu\u000f]\u0001\u0006\f/\u0461";
        objectArray[7] = "\u0002nv\u0019.K\u0002naE\"D\u0018%a[\"Q\u001fT3\u0002r";
        objectArray[8] = "\u0014~J?\u000b\u0004\bdHc\u0011\u0010\u0018g\u0003r\u0016\u0003\u001e\"Xe\u0010\u001d\b\"{t\u000b\u0002\u0012cC";
        objectArray[9] = ";u1Q2*;u&\r>%!>&\u0013>0&OsLk";
        objectArray[10] = "#1> \u0005\u0002#1)|\t\r9z)b\t\u0018>\u000b|=P";
        objectArray[11] = " 7\"\u001b\fR 75G\u0000]:|5Y\u0000H=\rd\u0000R\u000e";
        objectArray[12] = "\u000f{)!*m\u000f{>}&b\u00150>c&w\u0012Ao:q5";
        objectArray[13] = "\u0000aN*F \u0000aYvJ/\u001a*YhJ:\u001d[\u000f6\u001ey";
        objectArray[14] = Void.TYPE;
        disconnectCommand.i[14] = "java/lang/Void";
        objectArray[15] = "\u000b`\u000eD\u0004\t\u0017z\f\u0018\u001e\u001d\u0007yG\t\u001a\u0015\u0001|\u001dD\u0017\f\r<.\u0006\u0019\u001e\u0005~\u001a";
        objectArray[16] = "i:\rk\tmu \u000f7\u0013ye#D&\u0014jcf\u0019 \u000flo&\rk(}r<\u0003+\u001c";
        objectArray[17] = Boolean.TYPE;
        disconnectCommand.i[17] = "java/lang/Boolean";
        objectArray[18] = "n\u0018\u001e\u0011EXr\u0002\u001cM_Lb\u0001W\\X_dD\u001aPZ@`\u0004\u001d\u0011vOr\u001e\u000b^TYB\u0005\u0014RVCe";
        objectArray[19] = "21^myEG\u0011Ubh\n:\tFeaCR";
        objectArray[20] = "6\u0007;H8*=\b*\u0007Y$6\u0003.]";
        objectArray[21] = "2\u000eR{q\\>\u000fZ!\f\u056cX\u0004Ky7R2^\t#em";
        objectArray[22] = "R mj\u0018=Zbq\u0010\b9P~mG_g\u0007&\u0001)]#Ot1o\u0014&B";
        objectArray[23] = "\u0011i,R\u0016v\u0018hxTx\u0171(0\u007fPG6\u0019d+U\n\u0006";
        objectArray[24] = "Xnzqi\tZr\u007f|\r\r_cPxl\rHbb\u001ca[Ic%$0\u0015P\u007f\u0019-r^U}ky|Z\u0002\u000f";
        objectArray[25] = "HQwXY1\u0017\u001e3@+%r\u001b|\u000fEt\u000eL7\u000f@\tIP1\\Vu\u001e\u001b1Y+";
        objectArray[26] = "L\u0006i\u0004Tl\u0000\\n\u0014-npQ,\u000fWm\u001f\bsO\u0011\u0007MWg\u0005Gh\u0014\b'C-";
        objectArray[27] = "V\u001c\u001bmq \u0006F\u0002{\u0000lh\u001a\u000b!n=\u0014M@!k@SQFr}<\u0004\u001aFw\u0000";
        objectArray[28] = ":(Z?\tv|a_2g(b~E!0}2/\u001dMY8f)@u\u0018+dt";
        objectArray[29] = "-ePID0%'L3T4/;Pd\u0003kr`<\rK)r`]\r_7x";
        objectArray[30] = "\ba\fUY*Ir\u000e\b8w[c\t\bTE\n/S^\u0006\u0012\u0006$\u0004QCxTg\u0011\u00038";
        objectArray[31] = "\u007fjN\u0015]R77\u0013\u0011l\\\"vK\u0011\u0000ns1\u0017IT9tz\u0016\u0018\u0011E#1\u0016\u001dl\br:L\u001c\u0002\u0003#`Mv";
        objectArray[32] = "\nb`cU#\u0003c4e;\u04473;3a\u0004c\u0002ogdIS";
        objectArray[33] = "i\u001c\u0015\r2\u0014;_\u0000_I\u001b4[\u0018T%)`\u001fG\u000fv~iG\u001dPx\u0015!\u001a@TIO&\u001d\u001eA;\u001b(\u0019I3";
        objectArray[34] = "}\u0012\u001f xN$CV/\u0006T\u007f|\u0000qjKj\u0019\b3v";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "\bw^>l-\u0001v\n8\u0002\u05471.\r<=m\u0000zY9p]\u0000k\b!p/Te\fv\u0002";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = disconnectCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                disconnectCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = disconnectCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = disconnectCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = disconnectCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = disconnectCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = disconnectCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = disconnectCommand.g(clazz3, string2, clazz2)) != null) {
                    disconnectCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = disconnectCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        disconnectCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = disconnectCommand.n(1451773834716022L, 0L);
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
        Method method = disconnectCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = disconnectCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = disconnectCommand.m(l, l2);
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
                clazz3 = disconnectCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = disconnectCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = disconnectCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        disconnectCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = disconnectCommand.n(1451773834716022L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = disconnectCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        disconnectCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = disconnectCommand.n(1451773834716022L, 0L);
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
            if (c == 'M' || c == 'j' || c == '\u00c1' || c == 'R') {
                field = disconnectCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = disconnectCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = disconnectCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/disconnectCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(disconnectCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(disconnectCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


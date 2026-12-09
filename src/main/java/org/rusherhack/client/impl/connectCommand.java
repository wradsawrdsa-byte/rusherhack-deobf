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
import net.minecraft.class_638;
import net.minecraft.class_642;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.namemcCommand;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class connectCommand
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @CommandExecutor
    @CommandExecutor$Argument(value={"server"})
    public String method57(String object) {
        long l;
        block4: {
            block5: {
                l = b ^ 0x4443614924F1L;
                int n = namemcCommand.field439();
                connectCommand c_6E2003 = object2;
                Object object2 = object;
                object = c_6E2003;
                try {
                    try {
                        if (n != 0) break block4;
                        if (Globals.mc.field_1687 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw connectCommand.a(class_1512);
                    }
                    Globals.mc.field_1687.method_8525(class_638.field_61021);
                }
                catch (class_151 class_1513) {
                    throw connectCommand.a(class_1513);
                }
            }
            RusherHackAPI.schedule(() -> connectCommand.lambda$execute$0((String)object2));
        }
        long unused0 = 0x3AE39D2DF65204E3L ^ l;
        Object[] objectArray = new Object[4 ^ 5];
        objectArray[3 >> 2] = object2;
        return connectCommand.b("M", "U1` y5`,z\"41{ew*z+q&`e`*4`g", (Object)objectArray, (long)5304774811739516591L, (long)l);
    }

    private static /* synthetic */ void lambda$execute$0(String string) {
        long l = b ^ 0x2FC11BBCADECL;
        long unused0 = 0x70E7E7ABB0253853L ^ l;
        connectCommand.b("M", (Object)connectCommand.b("\u00f1", (Object)connectCommand.b("z", (long)-4574713187188405919L, (long)l), (long)-4574913696510166076L, (long)l), (Object)connectCommand.b("z", (long)-4574713187188405919L, (long)l), (Object)connectCommand.b("M", string, (long)-4574832171369439078L, (long)l), (Object)new class_642((String)((Object)connectCommand.b("M", "server", (long)-4572203481144356573L, (long)l)), string, (class_642.class_8678)((Object)connectCommand.b("z", (long)-4572062412174026650L, (long)l))), (boolean)((5 >> 3)) != 0, null, (long)-4572124621510622760L, (long)l);
    }

    public connectCommand() {
        super("connect", "Connect to servers");
        long l = b ^ 0x591E750CBB3DL;
        connectCommand c_6E2003 = this;
        long unused0 = 0x58B534C1693B7268L ^ l;
        long unused1 = 0x30AFC382ECBE2824L ^ l;
        String[] stringArray = new String[2];
        long unused2 = 0x6C26E3C5F9C47241L ^ l;
        stringArray[5 >> 3] = "/{,z";
        long unused3 = 0x4CA5C0B42A4AAD9AL ^ l;
        stringArray[3 & 5] = "server";
        c_6E2003.addAliases(stringArray);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x49E0;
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
                throw new RuntimeException("org/rusherhack/client/impl/connectCommand", exception);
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
            connectCommand.d[n2] = connectCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = connectCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/connectCommand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 30;
            case 1 -> 1;
            case 2 -> 63;
            case 3 -> 38;
            case 4 -> 16;
            case 5 -> 31;
            case 6 -> 13;
            case 7 -> 12;
            case 8 -> 8;
            case 9 -> 14;
            case 10 -> 44;
            case 11 -> 62;
            case 12 -> 2;
            case 13 -> 36;
            case 14 -> 33;
            case 15 -> 45;
            case 16 -> 27;
            case 17 -> 17;
            case 18 -> 26;
            case 19 -> 59;
            case 20 -> 56;
            case 21 -> 28;
            case 22 -> 6;
            case 23 -> 46;
            case 24 -> 47;
            case 25 -> 29;
            case 26 -> 35;
            case 27 -> 25;
            case 28 -> 61;
            case 29 -> 20;
            case 30 -> 54;
            case 31 -> 34;
            case 32 -> 9;
            case 33 -> 23;
            case 34 -> 37;
            case 35 -> 48;
            case 36 -> 40;
            case 37 -> 55;
            case 38 -> 57;
            case 39 -> 39;
            case 40 -> 11;
            case 41 -> 15;
            case 42 -> 10;
            case 43 -> 19;
            case 44 -> 41;
            case 45 -> 49;
            case 46 -> 0;
            case 47 -> 3;
            case 48 -> 21;
            case 49 -> 50;
            case 50 -> 18;
            case 51 -> 22;
            case 52 -> 42;
            case 53 -> 60;
            case 54 -> 52;
            case 55 -> 53;
            case 56 -> 4;
            case 57 -> 51;
            case 58 -> 7;
            case 59 -> 58;
            case 60 -> 5;
            case 61 -> 43;
            case 62 -> 32;
            default -> 24;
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
        connectCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "'1Hb\u0007\u0012;+J>\u001d\u0006+(\u0001/\u001a\u0015-mN\"\u001c\n)7F#\u001bI\t-F!\u0014\u0013!,A";
        objectArray[1] = ">\r7P E5\u0002&\u001f]]&\u0005/V";
        objectArray[2] = "|KVWw\u0013`QT\u000bm\u0007pR\u001f\u001aj\u0014v\u0017R\u0016h\u000brWUWD\u0004`MC\u0018f\u0012PV\\\u0014d\bw";
        objectArray[3] = ".<\fn;\r[\u001c\u0007a*B&\u0004\u0014f#\u000bN";
        objectArray[4] = Void.TYPE;
        connectCommand.i[4] = "java/lang/Void";
        objectArray[5] = "Y\u0018wB\u00011E\u0002u\u001e\u001b%U\u0001>\u000f\u001f-S\u0004dB\u00124_De\u0005]\u0001Z\u000f}\t\u001d0t\u000bc\t";
        objectArray[6] = "\u0012\u0011Op\u001a0\u0012\u0011X,\u0016?\bZX2\u0016*\u000f+\u000foE";
        objectArray[7] = "b9w-h\"b9`qd-xr`od8\u007f\u0003702";
        objectArray[8] = "G~\u00028\u0016\u000fG~\u0015d\u001a\u0000]5\u0015z\u001a\u0015ZDE'K";
        objectArray[9] = "{pY$t\u001d{pNxx\u0012a;Nfx\u0007fJ\u001b9 ";
        objectArray[10] = "T>xL\u001amT>o\u0010\u0016bNuo\u000e\u0016wI\u0004:VE";
        objectArray[11] = Boolean.TYPE;
        connectCommand.i[11] = "java/lang/Boolean";
        objectArray[12] = " CEv\u0003\u0018 CR*\u000f\u0017:\bR4\u000f\u0002=y\bi_C";
        objectArray[13] = "y0<ef\fy0+9j\u0003c{+'j\u0016d\n~\u007f9At9)8x:/c\u007fs";
        objectArray[14] = "hn\u001aFL\u0013tt\u0018\u001aV\u0007dwS\u000bR\u000fbr\tF_\u0016n2:\u0004Q\u0004fp\u000e";
        objectArray[15] = " 3.Pse 39\f\u007fj:x9\u0012\u007f\u007f=\tlM&";
        objectArray[16] = "6\u0018w\b\u0005M6\u0018`T\tB,S`J\tW+\"1\u0013^\u0015";
        objectArray[17] = "\u0019\u0002\u000fhk\u0007\u0005\u0018\r4q\u0013\u0015\u001bF%u\u001b\u0013\u001e\u001chx\u0002\u001f^:3j\u001a\u0013\u0002 'z\u00197 !";
        objectArray[18] = "\b\u0004F\u000eI`\u0003\u000bWA5y\f\u000bQ\r\u000bi";
        objectArray[19] = "V\u001aau|yJ\u0000c)fmZ\u0003(8be\\\u0006rugaI\u0004(\u0430";
        objectArray[20] = Integer.TYPE;
        connectCommand.i[20] = "java/lang/Integer";
        objectArray[21] = "\f6r/^iy\u0016y O&\u0018\u0018r+K|l";
        objectArray[22] = "\u0011^&\u0017#%\rD$K91\u001dGoZ=9\u001bB5\u00178=\u000e@o\u04fa";
        objectArray[23] = "e;2Tw\u0019e;%\b{\u0016\u007fp%\u0016{\u0003x\u0001wO+";
        objectArray[24] = "H{UY\u001dkCtD\u0016|eH\u007f@L";
        objectArray[25] = "7$\u0014[:l.w\u0016k+\u001d' \u001aS<f2w\u0006k~t9qF\u0010k#%I";
        objectArray[26] = "dtcfK<33&xw\"55zn\u001b\u0010cw*6HGd6j4\u0015#1'!ywyd3qhN=)#g\tI9h-de\r;=s\u001a6N?=q%n\u00065$I%{M&2)$9\u001d8Xx\"6\u000f;3\"uc\u0016Gb7z2\b(%0tow";
        objectArray[27] = "\u000fn1[q#S.=W\u000e'_9?RYu\u0003jb\u0007\u000ex\u0004>>Ad$D22";
        objectArray[28] = "\n|\u0000@ ;T~FAMl_p1\u001e,lHq\u0003zwfP$\u0001\u0015 y\u0002}x@3e\bc\u0017\u00074kU\u001c";
        objectArray[29] = "$\u000f+#x; R~,\u0014/#J!4x\u001d~\u000b{n\u0014 rT-c)8\"]{S.4.\r><i3 PA";
        objectArray[30] = "%\u001d$\u001c\r{+XoOvc%G9H\u000b|#'?Y\r~t\u001anAOzN\u001d*DMg!Z-J\u0010\u0018";
        objectArray[31] = "h0\u0002\u0014\u0004r,}\u0012\u0002e%7a\u001c\u00132rh<G\u007f\u000fr<|\u0014\u000e\u000b/is";
        objectArray[32] = "02w.}04o\"!\u0011/;fy2F\u007fc3'g\u0011+fiqn,36`'";
        objectArray[33] = "\u001f\n\u0003;\"v\u000b\n\u0004a\u001c\u040ds\u0002\u001b9\"\u007f\u001a\u0003T9g\u0019";
        objectArray[34] = "'\u0007%WV&cJ5A7qxV;P`&&\u0006b<\u000b`i\u0006=X^q\"K";
        objectArray[35] = "xkys}?<i,-\u00036+i)po\u0004|$t/\u0003*/rq,x?xnI)}c\"k%m\u007f6|\u0015";
        objectArray[36] = "~i\u0002\u001a\u0003ik>\u001e\"Vu}e\f^8kng]\u0019C~9{eL\u0005~vn\bRWcd\u0000\u001cK_*<{\t\u001cC\u0012";
        objectArray[37] = "\u0018YT(\u001bz\u001dY\u00128x%\u001a2\u0012d\u0002+\u0010\u000bV)\u0012=";
        objectArray[38] = "\t\u007f\u00032\nU\u0001n@31\fgp\u0003-K\u000eY`Z!^e\b @+Z[\u0018yL>1";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "\r(%Q#\u0002]~;U\u0019\u00111h3]!\u0006J}dA\u0019DXvb\u0001bQ\u000fjZ";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = connectCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                connectCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = connectCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = connectCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = connectCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = connectCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = connectCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = connectCommand.g(clazz3, string2, clazz2)) != null) {
                    connectCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = connectCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        connectCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = connectCommand.n(1752740595657256L, 0L);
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
        Method method = connectCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = connectCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = connectCommand.m(l, l2);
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
                clazz3 = connectCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = connectCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = connectCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        connectCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = connectCommand.n(1752740595657256L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = connectCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        connectCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = connectCommand.n(1752740595657256L, 0L);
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
            if (c == '\u00f1' || c == '\u00c8' || c == 'z' || c == '\u00b5') {
                field = connectCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = connectCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = connectCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/connectCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(connectCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(connectCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


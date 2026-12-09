/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client;

import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.AutoCloseableImpl;
import org.rusherhack.client.RusherhackImpl43;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl56 {
    private static final HashMap<String, String> string67;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static String string157(String string) {
        String string2;
        HashMap<String, String> hashMap;
        long l;
        block5: {
            block6: {
                l = a ^ 0x127D82A6257FL;
                int[] nArray = AutoCloseableImpl.invoke39();
                try {
                    try {
                        hashMap = string67;
                        string2 = string;
                        if (nArray == null) break block5;
                        if (hashMap.containsKey(string2)) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl56.a(class_1512);
                    }
                    return string67.get(string);
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl56.a(class_1513);
                }
            }
            hashMap = string67;
            string2 = string;
        }
        long unused0 = 0x5192EB99FAFD18C9L ^ l;
        hashMap.put(string2, "Trying to resolve username");
        RusherhackImpl43.string23(() -> {
            long l = a ^ 0x507052462BACL;
            String string = string;
            try {
                long unused0 = 0x1CD7C55216DCE58BL ^ l;
                string = WebUtils.sendGetRequest(URI.create("https://sessionserver.mojang.com/session/minecraft/profile/" + string), (URI)((Object)WebUtils.ofJson(JsonObject.class)));
                long unused1 = 0x366A1226B2B693F7L ^ l;
                String string2 = ((JsonObject)string.body()).get("jfib").getAsString();
                string67.put(string, string2);
                return;
            }
            catch (Exception exception) {
                String string3 = string;
                string67.put(string3, string3);
                long unused2 = 0x36F52EB711EEA907L ^ l;
                Object[] objectArray = new Object[4 ^ 5];
                objectArray[5 >> 3] = exception;
                RusherhackImpl49.field591.warn(("Failed to resolve username for " + string), objectArray);
                return;
            }
        });
        return string;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6B17;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/RusherhackImpl56", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            RusherhackImpl56.c[n2] = RusherhackImpl56.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl56.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl56" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 60;
            case 1 -> 57;
            case 2 -> 21;
            case 3 -> 59;
            case 4 -> 16;
            case 5 -> 49;
            case 6 -> 28;
            case 7 -> 20;
            case 8 -> 18;
            case 9 -> 17;
            case 10 -> 22;
            case 11 -> 32;
            case 12 -> 15;
            case 13 -> 3;
            case 14 -> 24;
            case 15 -> 47;
            case 16 -> 27;
            case 17 -> 2;
            case 18 -> 12;
            case 19 -> 9;
            case 20 -> 56;
            case 21 -> 25;
            case 22 -> 33;
            case 23 -> 19;
            case 24 -> 42;
            case 25 -> 8;
            case 26 -> 37;
            case 27 -> 10;
            case 28 -> 6;
            case 29 -> 31;
            case 30 -> 13;
            case 31 -> 4;
            case 32 -> 46;
            case 33 -> 62;
            case 34 -> 35;
            case 35 -> 23;
            case 36 -> 45;
            case 37 -> 43;
            case 38 -> 7;
            case 39 -> 0;
            case 40 -> 50;
            case 41 -> 5;
            case 42 -> 14;
            case 43 -> 11;
            case 44 -> 54;
            case 45 -> 30;
            case 46 -> 44;
            case 47 -> 51;
            case 48 -> 53;
            case 49 -> 38;
            case 50 -> 52;
            case 51 -> 34;
            case 52 -> 26;
            case 53 -> 41;
            case 54 -> 39;
            case 55 -> 29;
            case 56 -> 58;
            case 57 -> 63;
            case 58 -> 48;
            case 59 -> 36;
            case 60 -> 61;
            case 61 -> 1;
            case 62 -> 40;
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
        RusherhackImpl56.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "m\u001d\u0007hdNb\b_\\\u0018i";
        objectArray[1] = "^^W4\n\u0014UQF{w\fFVO2";
        objectArray[2] = "gU\u0019'z\nk]\u0018l3\u0002wU\u001a'W\u0016kT1ex\baT\u0000";
        objectArray[3] = ".\u0010\nD\u0016D2\n\b\u0018\fP\"\tC\t\bX$\f\u0019D\u031f";
        objectArray[4] = "\f,2Me\"\u0012$(\u0002\u00036\u0015%\tM;";
        objectArray[5] = "\u0017A\u0005\u001d\b\u0000\u001bI\u0004VA\b\u0007A\u0006\u001d%\u001c\u001b@'Q\u0005\n\u0017Z";
        objectArray[6] = "\fq\u0004=\u0017Y\u0010k\u0006a\rM\u0000hMp\tE\u0006m\u0017=\u043a";
        objectArray[7] = ".Ry\u0017(H2H{K2\\\"K0Z5O$\u000erV=Z(Ny\u0017\u0016R&G{K";
        objectArray[8] = "\u0011\u0019\u0007py\u000f\r\u0003\u0005,c\u001b\u001d\u0000N=g\u0013\u001b\u0005\u0014pj\n\u0017E\u0015*b\u0016\rE7;i/\n\u0002\f-";
        objectArray[9] = ".\u001f\fYiP!\nTP3J4P2L3N\u0016\u001b\tH(P7\u001b^z(Z=6\u001bV#R!\f";
        objectArray[10] = "\f\u0003A9v\n\u0003\u0016\u00190,\u0010\u0016L\u007f,,\u00144\u0007D(7\n\u0015\u0007";
        objectArray[11] = "s\u0003n\u0006Nfx\f\u007fI#fx\u0011k";
        objectArray[12] = "\u0015\u000b(i\u001eh\u001e\u00049&\u007ff\u0015\u000f=|";
        objectArray[13] = "\u0014oe(PN\bugtJZ\u0018v,eMI\u001e3niE\\\u0012se(kw\u0014z";
        objectArray[14] = "!Y9L\u007fRTy2Cn\u001d5w9HjGA";
        objectArray[15] = Void.TYPE;
        RusherhackImpl56.f[15] = "java/lang/Void";
        objectArray[16] = "\u00121\u001e\u0002\t'\u000e+\u001c^\u00133\u001e(WO\u0017;\u0018-\r\u0002\u001a\"\u0014m\u000bI\u00156\u00181Wh\t3\n\u000e\u0016H\u001e";
        objectArray[17] = "\u001a?'\u0012\u0001=\u0006%%N\u001b)\u0016&n_\u001f!\u0010#4\u0012\u0127";
        objectArray[18] = "\u0007N\tAiD\fA\u0018\u000e\u0015]\u0003A\u001eB+M";
        objectArray[19] = "Z\u001b\u000ex<]D\u0013\u00147qG^\u0019\rk`M^\u000eV_g\\E\b\u001d";
        objectArray[20] = Boolean.TYPE;
        RusherhackImpl56.f[20] = "java/lang/Boolean";
        objectArray[21] = "2~Fi\nD.dD5\u0010P>g\u000f$\u0014X8bUi\u0263";
        objectArray[22] = "c:";
        objectArray[23] = "x\u007f\u0004\u00196Dx\u007f\u0013E:Kb4\u0013[:^eEA\u0002j";
        objectArray[24] = ",\u0002Fz$ 0\u0018D&>4 \u001b\u000f79'&^B;;8\"\u001eEz&',\u0013D'%<-\u0017\u000f\u001798.\u0011O0\u0006',\u0013D'%<-\u0017r=8>";
        objectArray[25] = "l\u0005)5^H/\u001crJG\u000f<\f5',\r.\u0015r)@\u001b>\u0017IwL\u0015.\u0017t4UNQ";
        objectArray[26] = "hP\u000eL}no\u0016\u000b\\Ll<P?]\u0017\u007f+M\u0010IL{.\\ME m>^v";
        objectArray[27] = "C:%\u0012\u0019v\u001e40Qg\u0289ynj\u0016Wy\u0019,6V\u0005";
        objectArray[28] = "\u0006ll~S^D0,,.QP!T~K^Tgm\"\u0012F^]d+NW\u0007d8rV]=";
        objectArray[29] = "m.3\u0015g\u0014h3e\u001f\t\u0002; ^\u000bv\u001dm?2\u001df\u001fVe\"\u000bc\\;bd\u000esm";
        objectArray[30] = "cqR.^\u0018 jB54\u054b_.QpQ\u001c:x\u0019,\u0005";
        objectArray[31] = "ll===8u53&G\u017e\u00078#?v(7m:~|Hk+(:?5nl\"xG";
        objectArray[32] = "Z\u00028?_(\u0005\u001an2:+\n\u0018k\u0000W,=\u0013~2W+\u001b~:/Z/\u0015Cy6\u0001PY\u001174Qk\u0002\u0012m6:o\u000eAn!SkZ\u001afO";
        objectArray[33] = "\u0018T\n\u00047\u007fZ\bJVJtD\u0003N]+yX&_EJ/F\u0005[\u000ess\u001f\u001dQ4'tYZ\\\b)\u007fB\u00172";
        objectArray[34] = "b@Gj4\u0004=X\u0011gQ\u001b1~\u0003}7|o\u0002Dhj\u0005gAFtQB0\f\u0003qj\u00193V\u0001\u001a";
        objectArray[35] = "A[\u007fr\u0006~E\u000f$zh}\u0019^1\u001bXr\u001e[z\"\u0004+\u0006Q@";
        objectArray[36] = "!i\u000b8q(w(\u000b2\u001d\u0213O:\u00024ptve\u0004er\u0012";
        objectArray[37] = "N\\s\u0019\u0002\u001eEZ}\b`\u001f\u0016\u001agg\u0018\u001f\u000f[b\u000b\u000e\u000f\r`hY\u000eQD\u0010>\\\u000f\r\u007f\tb\u0000\t\n\u001a\u00129\u001b\u001c`";
        objectArray[38] = "j-Sg\u0019\u0004x9Sk~G\u00003@{E\bl%Py~\u0013\u007f;\u0004h\u0012\u0005o9?";
        objectArray[39] = "Kh\u001bH\u000bq\u0016f\u000e\u000bujqh\u0000MJs\u001b9\u001cEM\u0003\u001eb\\K\u0005iO~TLu";
        objectArray[40] = "Wo\u001f\u000eIUYrZJ(B8n\u001dC\u0013\rTx\rA(\u0016GfYPD\u0000Wdb";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "to\u0017knM63W9\u0013U2\"/kvM&d\u00167/U,^\u001f>sDugCgkNOnJ;z\u0017v2\u0013#p-";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl56.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl56.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherhackImpl56.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl56.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl56.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl56.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl56.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl56.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl56.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl56.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl56.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl56.b(875898153148952L, 0L);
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
        Method method = RusherhackImpl56.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl56.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl56.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl56.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl56.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl56.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl56.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl56.b(875898153148952L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl56.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl56.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl56.b(875898153148952L, 0L);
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
            if (c == '\u00fd' || c == '\u00df' || c == '\u00c5' || c == 'd') {
                field = RusherhackImpl56.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl56.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl56.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl56" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl56.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl56.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


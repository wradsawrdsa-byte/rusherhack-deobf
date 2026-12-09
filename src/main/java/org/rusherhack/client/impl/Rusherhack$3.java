/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import net.minecraft.class_1792;
import net.minecraft.class_6880;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.Rusherhack$79;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0280<org.rusherhack.client.impl.Rusherhack$79>, not org.rusherhack.client.impl.JsonConfigurationImpl - discarding signature.
 */
@Deprecated
public final class Rusherhack$3
extends JsonConfigurationImpl {
    private static final long c;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] r;

    public Rusherhack$79 field455(JsonElement object) {
        long l = c ^ 0x4AB173A8E3C4L;
        Rusherhack$3 c_03E77E = object2;
        Object object2 = object;
        object = c_03E77E;
        object2 = Rusherhack$3.e("\u00ba", (Object)object2, (long)1521478465261335826L, (long)l);
        class_1792 class_17922 = (class_1792)((Object)Rusherhack$3.e("\u00ba", (Object)((class_6880.class_6883)((Object)Rusherhack$3.e("\u00ba", (Object)Rusherhack$3.e("\u00ba", (Object)Rusherhack$3.e("i", (long)1522121988171615687L, (long)l), (Object)Rusherhack$3.e("w", (Object)Rusherhack$3.e("\u00ba", (Object)Rusherhack$3.e("\u00ba", (Object)object2, (Object)Rusherhack$3.e("w", (Object)Rusherhack$3.d("p", (int)15653, (long)(0x3F07C322C562D5ABL ^ l)), (long)1522058307285319810L, (long)l), (long)1521379279788700365L, (long)l), (long)1520226454917939427L, (long)l), (long)1521765574543771739L, (long)l), (long)1522155811817026063L, (long)l), (long)1521968129138795310L, (long)l))), (long)1520154766351637921L, (long)l));
        CallSite callSite = Rusherhack$3.e("\u00ba", (Object)Rusherhack$3.e("\u00ba", (Object)object2, (Object)Rusherhack$3.e("w", (Object)Rusherhack$3.d("p", (int)9388, (long)(0x1F4AFE44993ECC23L ^ l)), (long)1521886525611344671L, (long)l), (long)1521379279788700365L, (long)l), (long)1521710590150615660L, (long)l);
        return new Rusherhack$79(class_17922, (int)callSite);
    }

    public Rusherhack$3() {
        super(StringCapture.$((String)((Object)Rusherhack$3.d("p", (int)21684, (long)(0x5D19CB10F2B4B55BL ^ l)))), WindowContentHandlerBase.$((String)((Object)Rusherhack$3.d("p", (int)18665, (long)(0x4A3EC73691AFA907L ^ l)))));
        long l = c ^ 0x5DAABD8A6AA7L;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static String d(byte[] byArray) {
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

    private static String d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D94;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$3", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = Rusherhack$3.n[n2].getBytes("ISO-8859-1");
            Rusherhack$3.o[n2] = Rusherhack$3.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$3.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 38;
            case 2 -> 58;
            case 3 -> 56;
            case 4 -> 39;
            case 5 -> 9;
            case 6 -> 25;
            case 7 -> 12;
            case 8 -> 16;
            case 9 -> 33;
            case 10 -> 50;
            case 11 -> 55;
            case 12 -> 1;
            case 13 -> 7;
            case 14 -> 28;
            case 15 -> 31;
            case 16 -> 4;
            case 17 -> 51;
            case 18 -> 61;
            case 19 -> 14;
            case 20 -> 62;
            case 21 -> 10;
            case 22 -> 20;
            case 23 -> 53;
            case 24 -> 43;
            case 25 -> 18;
            case 26 -> 29;
            case 27 -> 60;
            case 28 -> 19;
            case 29 -> 35;
            case 30 -> 6;
            case 31 -> 24;
            case 32 -> 22;
            case 33 -> 52;
            case 34 -> 5;
            case 35 -> 37;
            case 36 -> 54;
            case 37 -> 42;
            case 38 -> 17;
            case 39 -> 15;
            case 40 -> 21;
            case 41 -> 3;
            case 42 -> 30;
            case 43 -> 40;
            case 44 -> 11;
            case 45 -> 59;
            case 46 -> 36;
            case 47 -> 23;
            case 48 -> 8;
            case 49 -> 47;
            case 50 -> 45;
            case 51 -> 49;
            case 52 -> 46;
            case 53 -> 26;
            case 54 -> 57;
            case 55 -> 0;
            case 56 -> 2;
            case 57 -> 32;
            case 58 -> 41;
            case 59 -> 27;
            case 60 -> 48;
            case 61 -> 34;
            case 62 -> 44;
            default -> 13;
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
        Rusherhack$3.r[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = q;
        q[0] = "!\u000bR\u0001R:-\u0003SJ\u001b21\u000bQ\u0001\u007f&-\nzCP8'\nK";
        objectArray[1] = "\u0018}\u0002]\u0003\\\u0013r\u0013\u0012~D\u0000u\u001a[";
        objectArray[2] = "#1\u0019~\u0012W#1\u000e\"\u001eX9z\u000e<\u001eM>\u000bZiM\f";
        objectArray[3] = "\u0003{QZc\r\u0003{F\u0006o\u0002\u00190F\u0018o\u0017\u001eA\u0017M8T";
        objectArray[4] = "k\u0014#\u0000|Nu\u001c9O\u001dKu\u001c:\u000f3W";
        objectArray[5] = Integer.TYPE;
        Rusherhack$3.r[5] = "java/lang/Integer";
        objectArray[6] = "Q,\u007f\u0007AZ]$~L\bRA,|\u0007lF]-]KLPQ7";
        objectArray[7] = "t|F\u00023\u001dt|Q^?\u0012n7Q@?\u0007iF\u0004\u0014fD>z^M-\u0007E/\n\u0014m";
        objectArray[8] = "s5jx-\u001bx:{7L\u0015s1\u007fm";
        objectArray[9] = "g\u0003%\u000b3c{\u0019'W)wk\u001alF.dm_!J,{i\u001f&\u000b do\u0004/@/b&\"6W(xo2#U5cz\u0014";
        objectArray[10] = "6c('\u0003^6c?{\u000fQ,(?e\u000fD+Yk0\\\u0004";
        objectArray[11] = "!\u0017>\u0018va=\r<Dlu-\u000ewUh}+\u000b-\u0018ed'K,_*c'\u000b=Ys:\u0019\f7Rkc\r\n7Baz:-8X`x+\u0017\u001bWwq";
        objectArray[12] = "A\u0006hB\u0014\u0002]\u001cj\u001e\u000e\u0016M\u001f!\u000f\n\u001eK\u001a{B\u000f\u001a^\u0018!\u01d8";
        objectArray[13] = "7@!\u001foP+Z#CuD;YhRqL=\\2\u001ftH(^h]";
        objectArray[14] = "P}*J;IW,9G\nH\n%/ 1\u001f\\@j\u000eiZ\u0011;9\u000buNm";
        objectArray[15] = ":\u000bQ\u001b\u001d\u0000h\u0016V$L\u001d*\"A\u007f_\n7\rU$\u001aL.\u0019\u0006\u0014\u001f\tj\u0017:";
        objectArray[16] = "\u0016@k\u001fO\u0007RB|F=\u0019@\u0003\u0019FD\u0015T\u0003b\u0015A\t@\u007f";
        objectArray[17] = "Q[\u0018=\u0005\u0003PY\u0001\u007f~@o\u0005Fu\fP_\u0000\u00031\u0002lV\u0000\u0002\u007fB\\SEFq~";
        objectArray[18] = "zE\u001d\u007f\u00133%Y_t(-$K\u0003b\u007f\u007f|\u001fX>(z>Y\t`H3|\u0018\u001f";
        objectArray[19] = "{m\u0014\u0003D\u00002/U\u0015*\u0005/j\u000b\nF7{.QW\u0011`xvS\u001dM\u001c|)T\n*[}d\u000f\u001f[\u001f\u007fsVm";
        objectArray[20] = "27)|\u0019@`*.CH]\"\u001e9\u0002AL^l$%@B32'\"K0";
        objectArray[21] = "y]D\u001c_B}\u0002C\u000b8[.A\u001c\u000bTiz\u0007LV\t>z\u0001\u0004\u001e\u0004\u000e\u007fD@\u00108\u0004#\u0005\f\u000bD\u0000|\u0002\u001bl";
        objectArray[22] = "b\u0005\r.aI5\f\u000b2[\u0446R\u0005\u0012=dJ\"W\u000f:[E2\u000eN90\n<\f\nV";
        objectArray[23] = "$Q7{\u001btuH**\"&\u001b\u0016dhP6+\u0013!,^\n\"\u0013 b\u001e:'Vdl\"";
        objectArray[24] = "\u0013(P+zwLz\n&@(B8ny|?]x^|9{SD\u0002 +x\u00114P=,G";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "W\u0013\u0015B43\u0005\u000e\u0012}e.G:\u0005?q$]4\u0014\u001fg(GsB\u00114(\u0001C\u001dCn%;";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$3.m(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$3.q[n] = clazz = Class.forName(r[n]);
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
        Field field = Rusherhack$3.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$3.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$3.m(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$3.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$3.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$3.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$3.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$3.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$3.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$3.n(582774321845534L, 0L);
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
        Method method = Rusherhack$3.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$3.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$3.m(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$3.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$3.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$3.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$3.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$3.n(582774321845534L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$3.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$3.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$3.n(582774321845534L, 0L);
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
            if (c == '\u00fa' || c == 'c' || c == 'i' || c == 'e') {
                field = Rusherhack$3.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$3.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'w' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$3.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$3.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$3.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
}


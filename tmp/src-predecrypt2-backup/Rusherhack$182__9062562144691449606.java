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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1792;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$182
/* [decompilation] original superclass was java.lang.Enum */ {
    public final class_1792 item;
    public static final /* enum */ Rusherhack$182 CRYSTAL;
    private static final /* synthetic */ Rusherhack$182[] field19;
    public static final /* enum */ Rusherhack$182 CRAPPLE;
    public static final /* enum */ Rusherhack$182 SHIELD;
    public static final /* enum */ Rusherhack$182 GAPPLE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$182 valueOf(String string) {
        long l = a ^ 0x196F213F44E6L;
        return (Rusherhack$182)((Object)Rusherhack$182.a("A", Rusherhack$182.class, (Object)string, (long)-8470425591349909433L, (long)l));
    }

    private static /* synthetic */ Rusherhack$182[] field593() {
        long l = a ^ 0xE5050F9918L;
        Rusherhack$182[] enum_2A80B8Array = new Rusherhack$182[4];
        enum_2A80B8Array[3 & 4] = Rusherhack$182.a("o", (long)6307906095043960919L, (long)l);
        enum_2A80B8Array[3 & 5] = Rusherhack$182.a("o", (long)6308598426114861788L, (long)l);
        enum_2A80B8Array[2] = Rusherhack$182.a("o", (long)6308419351185275663L, (long)l);
        enum_2A80B8Array[3] = Rusherhack$182.a("o", (long)6308089925333682303L, (long)l);
        return enum_2A80B8Array;
    }

    public static Rusherhack$182[] values() {
        long l = a ^ 0x2072ED5FC13DL;
        return (Rusherhack$182[])((Enum)((Object)Rusherhack$182.a("o", (long)1128401575415343846L, (long)l))).clone();
    }

    private Rusherhack$182(class_1792 object) {
        Rusherhack$182 enum_2A80B8 = object2;
        Object object2 = object;
        object = enum_2A80B8;
        ((Rusherhack$182)((Object)object)).item = object2;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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

    private static int a(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 39;
            case 2 -> 34;
            case 3 -> 58;
            case 4 -> 16;
            case 5 -> 35;
            case 6 -> 11;
            case 7 -> 46;
            case 8 -> 59;
            case 9 -> 17;
            case 10 -> 45;
            case 11 -> 1;
            case 12 -> 60;
            case 13 -> 8;
            case 14 -> 26;
            case 15 -> 28;
            case 16 -> 53;
            case 17 -> 24;
            case 18 -> 12;
            case 19 -> 55;
            case 20 -> 47;
            case 21 -> 31;
            case 22 -> 30;
            case 23 -> 62;
            case 24 -> 54;
            case 25 -> 33;
            case 26 -> 38;
            case 27 -> 29;
            case 28 -> 21;
            case 29 -> 6;
            case 30 -> 15;
            case 31 -> 50;
            case 32 -> 63;
            case 33 -> 4;
            case 34 -> 18;
            case 35 -> 19;
            case 36 -> 48;
            case 37 -> 2;
            case 38 -> 43;
            case 39 -> 7;
            case 40 -> 27;
            case 41 -> 42;
            case 42 -> 32;
            case 43 -> 9;
            case 44 -> 23;
            case 45 -> 22;
            case 46 -> 57;
            case 47 -> 61;
            case 48 -> 10;
            case 49 -> 25;
            case 50 -> 37;
            case 51 -> 41;
            case 52 -> 0;
            case 53 -> 13;
            case 54 -> 14;
            case 55 -> 36;
            case 56 -> 44;
            case 57 -> 52;
            case 58 -> 49;
            case 59 -> 40;
            case 60 -> 3;
            case 61 -> 5;
            case 62 -> 56;
            default -> 51;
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
        Rusherhack$182.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "8\u0012v2\u001f^$\btn\u0005J4\u000b?\u007f\u0001B2\u000ee2\u0004F'\f?\u0392";
        objectArray[1] = "b5yUP*K\feORvQ\u0018uL\u0019gU\u0010sIC*P\u0014fK\u0019\u038a\u0002";
        objectArray[2] = "v;\u0012\u0001-r}4\u0003NFpi7";
        objectArray[3] = "\n\u00155Y9T\u0001\u001a$\u0016TT\u0001\u00070";
        objectArray[4] = "\u0007-zK_7\f\"k\u0004\"/\u001f%bM";
        objectArray[5] = "I\u0007Gk-~I\u0007P7!qSLP)!dT=\u0002}p%";
        objectArray[6] = "\u0005i\u0014:\u0004\u001b\u0005i\u0003f\b\u0014\u001f\"\u0003x\b\u0001\u0018SQ#P@";
        objectArray[7] = "{I&)\u001e*gS$u\u0004>wPod\u0003-q\u00154s\u00053g\u0015\u0011f\u0005-";
        objectArray[8] = "\u0019\u0013\u0006\u0018$-0*\u001a\u0002&q*>\n\u0001m`.6\f\u00047-+2\u0019\u0006m\u038dy";
        objectArray[9] = "f}Q\\\u0018\u0012zgS\u0000\u0002\u0006jd\u0018\u0011\u0006\u000elaB\\\u000b\u0017`!C\u001bD\"ej[\u0017\u0004\u0013KnE\u0017";
        objectArray[10] = "sV\u000b\u0015#exY\u001aZBksR\u001e\u0000";
        objectArray[11] = "\f\u0016CBS\n\u000e\u0014A\u00116XQBELa\u0006\u000b\u0017\u0018 \nQ]FP\u0019\u000fN^S";
        objectArray[12] = "M\n_\u001f\rkLQ\u0001\u0007mvp\u000fZ\u0019\u000f1KX\n\u001d\fZK\u000e\u0004\u001f\u0006a\u001c^\u0000\u001cm";
        objectArray[13] = "VKr\u001b&\tL\u000b2}\rof`Q4\u00025VKr\u001b&\tL\u000b2";
        objectArray[14] = ".0?dP[4p\u007f\u0002k'\u000e\r\u0004N0\u0006??&b\f\u001c\u007f\u007f";
        objectArray[15] = "{\u0017\u0018VN'aWX0\u0517\u001b'\u0004\u0003N@&v\u0001\u0016N.";
        objectArray[16] = "+B\u0016Zs\u001b)@\u0014\t\u0016Iv\u0016\u0010TA\u0017,EK8*@z\u0012\u0005\u0001/_y\u0007";
        objectArray[17] = "OMA4,5\n\\Wr\u001dw\u001fRF#Zgv\f\\?wc\f]Xrb\tM\f_,v2\u001a\\[/\u001d0\rLA\u007f!u\u001cZ\u0007N";
        objectArray[18] = "\u0004\u001e\r%P\f\u001e^MC\u008d0X\r\u0016=^\r\t\b\u0003=";
        objectArray[19] = "8#\"UxZ:! \u0006\u001d\bew$[JV>'}7!\u0001is1\u000e$\u001ejf";
        objectArray[20] = "\\0\u000f2A&^2\ra$t\u0001d\t<s*\\7VP\u0018}\r`\u001ci\u001db\u000eu";
        objectArray[21] = "G\u0004=\u0017%N]D}q\u000e(o,\u001a5\brG\u0004=\u0017%N]D}";
        objectArray[22] = "8\u000f\u00123-H}\u0007J2B\u0003\u0006R\u00119 D=\u0005A=#/=SO?)\u0014j\u0003K<B";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "\u001f\u0016lO:\u0019\u0005V,)\u0015l&>WdZD\u000e\u0019uIf^NY";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$182.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$182.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$182.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$182.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$182.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$182.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$182.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$182.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$182.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$182.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$182.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$182.b(735589932386832L, 0L);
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
        Method method = Rusherhack$182.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$182.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$182.a(l, l2);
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
                clazz3 = Rusherhack$182.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$182.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$182.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$182.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$182.b(735589932386832L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$182.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$182.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$182.b(735589932386832L, 0L);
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
            if (c == '\u00f9' || c == 'c' || c == 'o' || c == '\u00ec') {
                field = Rusherhack$182.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$182.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$182.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$182" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$182.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


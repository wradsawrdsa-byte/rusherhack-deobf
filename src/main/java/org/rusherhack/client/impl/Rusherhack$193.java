/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.ListHudElement$ListItem$5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$193
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$193[] field383;
    public static final /* enum */ Rusherhack$193 ALPHABETICAL;
    public final Comparator<ListHudElement$ListItem$5> comparator;
    public static final /* enum */ Rusherhack$193 DISTANCE_CLOSEST;
    public static final /* enum */ Rusherhack$193 LEXICOGRAPHICAL;
    public static final /* enum */ Rusherhack$193 DISTANCE_FURTHEST;
    public static final /* enum */ Rusherhack$193 NONE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ double lambda$static$1(ListHudElement$ListItem$5 c_CC85F7) {
        long l = a ^ 0x77C2F204FEL;
        return -c_CC85F7.method52();
    }

    public static Rusherhack$193 valueOf(String string) {
        long l = a ^ 0x2839B3C2492DL;
        return (Rusherhack$193)((Object)Rusherhack$193.a("R", Rusherhack$193.class, (Object)string, (long)-8251495208230026013L, (long)l));
    }

    private static /* synthetic */ Rusherhack$193[] field565() {
        long l = a ^ 0x49BB0E4A3F1EL;
        Rusherhack$193[] enum_408F92Array = new Rusherhack$193[5];
        enum_408F92Array[3 ^ 3] = LEXICOGRAPHICAL;
        enum_408F92Array[3 & 5] = ALPHABETICAL;
        enum_408F92Array[2] = DISTANCE_CLOSEST;
        enum_408F92Array[3] = DISTANCE_FURTHEST;
        enum_408F92Array[4] = NONE;
        return enum_408F92Array;
    }

    private static /* synthetic */ double lambda$static$0(ListHudElement$ListItem$5 c_CC85F7) {
        long l = a ^ 0x1F291C3F300AL;
        return -c_CC85F7.getWidth();
    }

    private Rusherhack$193(Comparator<ListHudElement$ListItem$5> object) {
        Rusherhack$193 enum_408F92 = object2;
        Object object2 = object;
        object = enum_408F92;
        ((Rusherhack$193)((Object)object)).comparator = object2;
    }

    public static Rusherhack$193[] values() {
        long l = a ^ 0x25A110581E92L;
        return (Rusherhack$193[])field383.clone();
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
            case 0 -> 26;
            case 1 -> 30;
            case 2 -> 17;
            case 3 -> 27;
            case 4 -> 3;
            case 5 -> 49;
            case 6 -> 51;
            case 7 -> 38;
            case 8 -> 44;
            case 9 -> 8;
            case 10 -> 46;
            case 11 -> 35;
            case 12 -> 22;
            case 13 -> 12;
            case 14 -> 57;
            case 15 -> 40;
            case 16 -> 52;
            case 17 -> 24;
            case 18 -> 0;
            case 19 -> 58;
            case 20 -> 5;
            case 21 -> 55;
            case 22 -> 37;
            case 23 -> 9;
            case 24 -> 1;
            case 25 -> 6;
            case 26 -> 13;
            case 27 -> 14;
            case 28 -> 11;
            case 29 -> 18;
            case 30 -> 61;
            case 31 -> 32;
            case 32 -> 45;
            case 33 -> 20;
            case 34 -> 41;
            case 35 -> 10;
            case 36 -> 29;
            case 37 -> 21;
            case 38 -> 31;
            case 39 -> 4;
            case 40 -> 48;
            case 41 -> 36;
            case 42 -> 59;
            case 43 -> 7;
            case 44 -> 34;
            case 45 -> 47;
            case 46 -> 2;
            case 47 -> 16;
            case 48 -> 25;
            case 49 -> 63;
            case 50 -> 23;
            case 51 -> 39;
            case 52 -> 56;
            case 53 -> 43;
            case 54 -> 28;
            case 55 -> 54;
            case 56 -> 62;
            case 57 -> 15;
            case 58 -> 53;
            case 59 -> 60;
            case 60 -> 50;
            case 61 -> 33;
            case 62 -> 19;
            default -> 42;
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
        Rusherhack$193.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "m\u000fa\b\u000bpq\u0015cT\u0011da\u0016(E\u0015lg\u0013r\b\u0018ukS`C\u0018qw\u000fc\b\u0011pfSJO\nqJ\bbc\u0015`o\u0018hR]Ik\u000ero\r`o";
        objectArray[1] = Double.TYPE;
        Rusherhack$193.c[1] = "java/lang/Double";
        objectArray[2] = "B52\u0002\u0011]I:#Mz_]9";
        objectArray[3] = "oSq\u0012htd\\`]\u0005tdAt";
        objectArray[4] = "a\u00063Z*%j\t\"\u0015W=y\u000e+\\";
        objectArray[5] = " .\u00045L^<4\u0006iVJ,7MxRB*2\u00175WF?0M\u0424";
        objectArray[6] = "\\\u0007R|Ffu>NfD:o*^e\u000f+k\"X`Ufn&Mb\u000f\u0477<";
        objectArray[7] = ",p\u0019Mm=0j\u001b\u0011w) iP\u0000s!&l\nMv%3nP\u013b";
        objectArray[8] = "\u0014F[Lq^\b\\Y\u0010kJ\u0018_\u0012\u0001lY\u001e\u001a]\fjF\u001a@U\rm\u0005:ZU\u000fb_\u0012[R";
        objectArray[9] = "q_5\u0001Y'oW/N4=vN\"\u0012\u0016&tL";
        objectArray[10] = "mzV\u0014+tsrL[ctixT\u001cjo)OO1jtewE3podoI\u001ak";
        objectArray[11] = "\u000b+T}F6\"\u0012HgDj8\u0006Xd\u000f{<\u000e^aU69\nKc\u000f\u0427k";
        objectArray[12] = "ce\u00026e\u0004\u007f\u007f\u0000j\u007f\u0010o|K{{\u0018iy\u00116v\u0001e9\u0003}v\u0005ye\u00006t\u001eaz\u0004vs_me\u00026U\u001dct\u000eJr\u0017ie\u0000vt\u0014";
        objectArray[13] = "\t|r.TA\u0017tha\u001cA\r~p&\u0015ZM[q!\u0019@\nrj";
        objectArray[14] = "\bZG$T>\u0003UVk50\b^R1";
        objectArray[15] = ".\u001c<;n\u0016s\b+x\u0002lR*\u001f@9Z{\u0017>|dNlT";
        objectArray[16] = "b\u0004%\u00022\\\"\u0016s\u000e\u000f\u0573_R!\bdSf\u0017r\u000e0c";
        objectArray[17] = "y\u001cn359(B+;LnG\u001dn*<+}\u0016u3+B}Xn%%xvCw2L";
        objectArray[18] = "/4H?\u0011ar _|}\u0396\u0014{V(L-o;\u001d;\u0000";
        objectArray[19] = "_28#\u0003\u0007\u0007)(}{\n\u00065=/\u0001\u0000\u0007?\t!\u0006\u000b\u0005=EyK\u0001\u0000j;4\u0012XXP{$\u0006\u0004\u00196#?\u0016Za";
        objectArray[20] = "4r8\u0002\u0016,if/Az\u04ec\u000f=&\u0015K`t}m\u0006\u0007\u0010";
        objectArray[21] = "dtWJL)-8[X/yT>ZJ_<n5ASHUn{ZEFoe`CR/";
        objectArray[22] = "a\u0016!\u0018L.x\u00147bC(~':\u000eP%\u0002Ad\u0004Gu;\u00047\u0002\u0013E";
        objectArray[23] = ".\u0000O\u001c\u0019Dp\u0000^Sd\u0005~\u0014S@#\u0015\u0017J\u001e\u0014\u001a\u0003q\u0012W\u001c\u001e{-\u000fQ]\rA&\u0014HJdBg\u0011\u001fP[\u001cg\u0000P-";
        objectArray[24] = "[6jle1\u0006\"}/\tI-\u0016E\\NB:\u000f\\WHF)\u0002\u0004,yc\u001b*8qmtX";
        objectArray[25] = "d9\u0011qp\\9-\u00062\u001c)\u001b\u0011?CV-\u0003\b4CX`d9\u0011qp\\9-\u00062";
        objectArray[26] = "\u0004\u0002\u00102E\u0011\\\u0019\u0000l=\u001c]\u0005\u0015>G\u0016\\\u000fmf\\\f]^\u00024C\u0018[`S5@\u0012B\u0006\u000b.PL:";
        objectArray[27] = "tE\u0011EB,)Q\u0006\u0006.\\\u000en#wh[\u0002b1ctL\u000fx$b.+?[\u0004R\u0012v+LG";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "\u000eD492gSP#z^\u0017to\u0006\u000b\u0018\u0010xc\u0011\u0006\u0019\u0000xo\u0006Be+[O6~8?L\f";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$193.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$193.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$193.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$193.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$193.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$193.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$193.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$193.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$193.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$193.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$193.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$193.b(1011263083022311L, 0L);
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
        Method method = Rusherhack$193.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$193.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$193.a(l, l2);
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
                clazz3 = Rusherhack$193.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$193.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$193.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$193.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$193.b(1011263083022311L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$193.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$193.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$193.b(1011263083022311L, 0L);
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
            if (c == 'Q' || c == '\u00b5' || c == 'J' || c == '\u00d8') {
                field = Rusherhack$193.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$193.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'R' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$193.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$193" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$193.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


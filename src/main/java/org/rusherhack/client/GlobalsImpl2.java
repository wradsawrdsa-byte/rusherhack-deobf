/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import org.rusherhack.client.GlobalsImpl3;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class GlobalsImpl2
implements Globals {
    private static final long a = RusherhackImpl47.a(-8071049016256669147L, 6772501470932695199L, MethodHandles.lookup().lookupClass()).a(188579451214939L);
    private static final Object[] b = new Object[51];
    private static final String[] c = new String[51];

// [decompilation] body replaced: obfuscated control flow
    public static class_243 decrypt3(class_243 var0, class_243 var1_2, class_1309 var2_3, int var3_4) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public static class_243 decode8(class_243 object, class_1309 object2, int n) {
        long l = a ^ 0x55876830BD13L;
        class_243 class_2432 = object;
        object = object2;
        object2 = class_2432;
        return GlobalsImpl2.a("F", (Object)object2, (Object)GlobalsImpl2.a("\u00d6", (Object)object, (long)-5339110202537436879L, (long)l), (Object)object, (int)n, (long)-5340076310173287356L, (long)l);
    }

    public static class_243 method30(class_1309 class_13092, int n) {
        long l = a ^ 0x7621AF4DAE6FL;
        int n2 = n;
        class_1309 class_13093 = class_13092;
        return GlobalsImpl2.a("F", (Object)GlobalsImpl2.a("\u00d6", (Object)class_13093, (long)-6441853218185849077L, (long)l), (Object)class_13093, (int)n2, (long)-6443370735065538877L, (long)l);
    }

    static {
        GlobalsImpl2.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 5;
            case 2 -> 49;
            case 3 -> 19;
            case 4 -> 35;
            case 5 -> 14;
            case 6 -> 23;
            case 7 -> 30;
            case 8 -> 48;
            case 9 -> 29;
            case 10 -> 42;
            case 11 -> 9;
            case 12 -> 22;
            case 13 -> 60;
            case 14 -> 56;
            case 15 -> 20;
            case 16 -> 47;
            case 17 -> 55;
            case 18 -> 34;
            case 19 -> 58;
            case 20 -> 10;
            case 21 -> 24;
            case 22 -> 13;
            case 23 -> 45;
            case 24 -> 43;
            case 25 -> 28;
            case 26 -> 16;
            case 27 -> 51;
            case 28 -> 26;
            case 29 -> 59;
            case 30 -> 8;
            case 31 -> 1;
            case 32 -> 38;
            case 33 -> 37;
            case 34 -> 15;
            case 35 -> 3;
            case 36 -> 4;
            case 37 -> 36;
            case 38 -> 33;
            case 39 -> 27;
            case 40 -> 11;
            case 41 -> 63;
            case 42 -> 6;
            case 43 -> 53;
            case 44 -> 18;
            case 45 -> 2;
            case 46 -> 12;
            case 47 -> 31;
            case 48 -> 44;
            case 49 -> 21;
            case 50 -> 41;
            case 51 -> 50;
            case 52 -> 46;
            case 53 -> 52;
            case 54 -> 25;
            case 55 -> 57;
            case 56 -> 62;
            case 57 -> 54;
            case 58 -> 17;
            case 59 -> 61;
            case 60 -> 32;
            case 61 -> 40;
            case 62 -> 0;
            default -> 39;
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
        GlobalsImpl2.c[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "\u0010fR/\u001e<\u0010fEs\u00123\n-Em\u0012&\r\\\u00172Cl";
        objectArray[1] = "r\u0006u%-Vr\u0006by!YhMbg!Lo<3?s";
        objectArray[2] = "\u001f#S4\u001dn\u00039Qh\u0007z\u0013:\u001ay\u0003r\u0015?@4\u0479";
        objectArray[3] = Integer.TYPE;
        GlobalsImpl2.c[3] = "java/lang/Integer";
        objectArray[4] = Double.TYPE;
        GlobalsImpl2.c[4] = "java/lang/Double";
        objectArray[5] = "p0Q\u001bCFp0FGOIj{FYO\\m\n\u0013\u0006\u0016";
        objectArray[6] = "O\u001f\u0016Y{AO\u001f\u0001\u0005wNUT\u0001\u001bw[R%PD%\u0010";
        objectArray[7] = "\u001c\u0007]NI+\u001c\u0007J\u0012E$\u0006LJ\fE1\u0001=\u001aV\u0015r";
        objectArray[8] = "\u0019Kr\u007f\u0016\b\u0019Ke#\u001a\u0007\u0003\u0000e=\u001a\u0012\u0004q4gCQ";
        objectArray[9] = "\u0003$7\u001eWc\u0003$ B[l\u0019o \\[y\u001e\u001eq\u0002\u000e2";
        objectArray[10] = "7c\u0007\u0014\u001c6+y\u0005H\u0006\";zNY\u0002*=\u007f\u0014\u0014\u000f31?\u0001Y\r&+b\u000fH\u001dm=\u007f\u0014S\u001a:vX-S\u0016*6T\u000eN\u00077!";
        objectArray[11] = "v1$%FKv13yJDlz3gJQk\u000bb9\u001f\u0014";
        objectArray[12] = "`(\u001ahyb`(\r4umzc\r*ux}\u0012]w$";
        objectArray[13] = "%\u0013>\u0016Ds%\u0013)JH|?X)THi8)x\u000b\u0011";
        objectArray[14] = Void.TYPE;
        GlobalsImpl2.c[14] = "java/lang/Void";
        objectArray[15] = Boolean.TYPE;
        GlobalsImpl2.c[15] = "java/lang/Boolean";
        objectArray[16] = "J;i=vmV!kalyF\" phq@'z=F";
        objectArray[17] = Float.TYPE;
        GlobalsImpl2.c[17] = "java/lang/Float";
        objectArray[18] = ";9Q6\u0002?06@ya2%0";
        objectArray[19] = "Pt\u000e@69Pt\u0019\u001c:6J?\u0019\u0002:#MNK[j";
        objectArray[20] = "\u001cj5<\u0012:\u0000p7`\b.\u0010s|q\f&\u0016v&<\u055e";
        objectArray[21] = "seEg\u001c]o\u007fG;\u0006I\u007f|\f*\u0002AyyVg\u000fXu9e%\u0001J}{Q";
        objectArray[22] = "k0ThL\\`?E'-Rk4A}";
        objectArray[23] = "HZMx\u000b\u0016\u000eU\u0010 k\u0012\u001c\u0019\u0017&\u0007 H]M~kM\f\u0015\u00171\t\u000b\u0011^KA";
        objectArray[24] = "onNC@)e-\u0010[qs9kJ_\u001dAd,\u0013\u0006q*0n\u0017CI-0([8Lw=q\u0012\b\fm$**";
        objectArray[25] = "Ydfbw\u0012\u0002yf$\u001c\u0005\tgg;p7^%=d `Z+z1|\u0000]vf<\u001c";
        objectArray[26] = "Z.\u001c\u000b\u0000\b^qVU=\u0018\fv\u0003%Z\u0017\u0001s\u000b\u0003=JZ(^\u000e\\\fUu\u0006n\u0004L_+\u0007\u000fBC\u0002sg";
        objectArray[27] = "JEe]3]\u0019N6WA\u03e7s\u001a5\u0006xB\u0012\\:[ \"O]uQ:[C]a<{Z\u0016\u001beC/CO\\\n\u0005~\u0018JCkCqE\u0012#";
        objectArray[28] = "^\u0019\u0014'\u007fS\u0011\f\u00120\u0016F\u0000\nK-A\u0011Y\\\u0013z\u0016\u0016Q\u001aB!v\u0011\f\u0006O";
        objectArray[29] = "6mOjdYed\u0016#\u000eKgn\u0014wY\u001c83O\u001b5\\bxA$?\u001f<`";
        objectArray[30] = ">\u000f\u0017\"72m\u0018JpQ,b\u001eI*=\u001e>S\u0016Mhv5[I,.yh\u0003)|<w`\u0004R/+*2b";
        objectArray[31] = "F\u000f%\u001c\u0003CJ\u000f1q\u001dW\u0006\u0011=\u001d/\u0007JKkqIWD\u001e<\n\u001a@\u0019LZ";
        objectArray[32] = "\u001f:::\td\u0013:.W\u0017p_$\";% \u0013yzWCp\u001d+#,\u0010g@yEf\b$E'uhK\"JD";
        objectArray[33] = "nuqo\u0014&(z,7t)6'/:#~lwrVN:'*;4\b'lv";
        objectArray[34] = "6\u001et\u001d!ym\u0003t[Jnf\u001duD&\\1^%\u001ep\u000b5QhN*k2\ftCJbi\u0000mDtz4\u0006g#";
        objectArray[35] = "lSM#+M*\\\u0010{KB4\u0001\u0013v\u001c\u0015nQO\u001aqQ%\f\u0007x7LnP";
        objectArray[36] = "#O\u0017AESt[M\t}\u014eI\u000fQ\\EA6[H\u0005\u0002.";
        objectArray[37] = "\u0005pr _gC\u007f/x?cQ3(~SQ\u0005wr!??\u0003uqy^y\f()\u0019\u00069\u0006v(x@6[.H";
        objectArray[38] = "4PSJ:>gG\u000e\u0018\\+dP\tI\u000b|>\u0007W%f8u]\u001dG %>\u0001";
        objectArray[39] = "\u001d\u007fO\u0001*.\u0011\u007f[l4:]aW\u0000\u0006n\u0011>\u0001\\Qn\u001e;\t\f0(\u0011fQl";
        objectArray[40] = "l\u0018\u001c\u001eF~k\u0018ZR=#=\u0000\u0005DQ\u0011lM[\u0018\u0002Fj\u0001\u0015CM$,\u001c^\u001f=|-\f\u0005S_:0GY#\u0007; \u001c\u0015AA&k@e\u001fY?m\u0007]\u0018Yy!|";
        objectArray[41] = " `U\u0011\u001a\u0000sk\u0006\u001bh\u01c6\u0019?\u0005JQ\u001fxy\n\u0017\t\u007f 9\u0000I\b\u001ef6]\u0011hCgyW\u000b\u0011Ogm:J\u0010\u001a!iE\u001e\tCf\u0006\u0003ORFygE@\u000f\u001e\u0019";
        objectArray[42] = ",O=x3>j@` S1t\u001dc-\u0004f.M=Ai\"e\u0010w#/?.L";
        objectArray[43] = "H^,OZ\u0017\bD5\u0014bB\u0018C%N\u000epL\u0002z\u0017S'\u001c]$Q\u0005\u0019\u0004\u0000\"[b";
        objectArray[44] = "x\u0006JK@c\u007f[VF f+JWALTw\n\u0006\u0017 i;\r\u000b\u001e]z<TW&";
        objectArray[45] = "\u0010(a\u0000W_\u0000`b@hF\u0005jbyR@\fpn\u001b\u0014]G,\u001eC\u0015M\u001c`|\u0005\b\u0006@\u0010";
        objectArray[46] = "&\u0003\u00008N\u0002*\u0003\u0014UP\u0016f\u001d\u00189bD!DOd5B%GF5T\u0004*\u001a\u001eU";
        objectArray[47] = "LW]\u0011\u0015e\u001f\\\u000e\u001bgsu]X\u0002Z\u007f\r\t\r\u001d\u001e\u001a\u0019[@M\u0002bM\u000e_\tg";
        objectArray[48] = "N\\\u0007q;BMW[oZ\u01b3\"\u0012\u0006kgP\u001a\u0015\u0006-++\u001fQ\u0003,1YDL\u0003jZ";
        objectArray[49] = "\u0001x XP,Gw}\u00000(U;z\u0006\\\u001a\u0001\u007f#P0t\u0007}#\u0001Q2\b {a\tr\u0002~z\u0000O}_&\u001a";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "\u0006YMtN\u0001\t\u0010Kp1\u0018\u0000!\u001fc\u000e\f\u0001]LjWE";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl2.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl2.b[n] = clazz = Class.forName(c[n]);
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
        Field field = GlobalsImpl2.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl2.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl2.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl2.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl2.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl2.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl2.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl2.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl2.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl2.f(1605412411601458L, 0L);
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
        Method method = GlobalsImpl2.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl2.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl2.e(l, l2);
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
                clazz3 = GlobalsImpl2.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl2.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl2.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl2.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl2.f(1605412411601458L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl2.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl2.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl2.f(1605412411601458L, 0L);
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
            if (c == 'Z' || c == '\u00ce' || c == 'C' || c == '\u00d5') {
                field = GlobalsImpl2.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl2.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GlobalsImpl2.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}


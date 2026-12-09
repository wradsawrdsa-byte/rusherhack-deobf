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
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventImpl9;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class deathcoordsCommand
extends Command {
    private class_243 method17;
    private final DecimalFormat field395;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public deathcoordsCommand() {
        super("deathcoords", RusherhackImpl15.string74("Tells you where you last died"));
        long l = b ^ 0x3B4894C38ECL;
        deathcoordsCommand c_6E9AC7 = this;
        long unused0 = 0x219222C06AC119F1L ^ l;
        long unused1 = 0x597141939FF58AF4L ^ l;
        deathcoordsCommand c_6E9AC72 = this;
        long unused2 = 0x2033D1DC3F4B8248L ^ l;
        c_6E9AC7.field395 = new DecimalFormat("vDvZ");
        String[] stringArray = new String[2];
        long unused3 = 0x26D17E7D60C3F98CL ^ l;
        stringArray[5 >> 3] = RusherhackImpl15.string74("yP|Au");
        long unused4 = 0x4A27D3572B662430L ^ l;
        stringArray[2 ^ 3] = "deathpos";
        c_6E9AC7.addAliases(stringArray);
        RusherhackImpl49.invoke132.subscribe(this);
    }

    @Subscribe
    private void field467(EventImpl9 object) {
        long l = b ^ 0x29648587AE6CL;
        deathcoordsCommand c_6E9AC7 = object2;
        Object object2 = object;
        object = c_6E9AC7;
        ((deathcoordsCommand)object).method17 = Globals.mc.field_1724.method_73189();
    }

    @CommandExecutor
    private String field442() {
        long l = b ^ 0x2D7F450E8321L;
        try {
            if (this.method17 == null) {
                long unused0 = 0x4EEDB6BC9AFD9C30L ^ l;
                return RusherhackImpl15.string74("<enc:6fe2f6a0>");
            }
        }
        catch (class_151 class_1512) {
            throw deathcoordsCommand.a(class_1512);
        }
        long unused1 = 0x3C8FFB2E97141F9AL ^ l;
        Object[] objectArray = new Object[3];
        deathcoordsCommand c_6E9AC7 = this;
        objectArray[3 >> 2] = c_6E9AC7.field395.format(c_6E9AC7.method17.field_1352);
        deathcoordsCommand c_6E9AC72 = this;
        objectArray[4 ^ 5] = c_6E9AC72.field395.format(c_6E9AC72.method17.field_1351);
        deathcoordsCommand c_6E9AC73 = this;
        objectArray[2] = c_6E9AC73.field395.format(c_6E9AC73.method17.field_1350);
        return deathcoordsCommand.b("\u00c8", "You last died at X: %s, Y: %s, Z: %s", (Object)objectArray, (long)-228485410206679497L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1ACC;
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
                throw new RuntimeException("org/rusherhack/client/impl/deathcoordsCommand", exception);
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
            deathcoordsCommand.d[n2] = deathcoordsCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = deathcoordsCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/deathcoordsCommand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 44;
            case 1 -> 62;
            case 2 -> 8;
            case 3 -> 32;
            case 4 -> 61;
            case 5 -> 55;
            case 6 -> 7;
            case 7 -> 10;
            case 8 -> 47;
            case 9 -> 41;
            case 10 -> 4;
            case 11 -> 52;
            case 12 -> 24;
            case 13 -> 58;
            case 14 -> 0;
            case 15 -> 17;
            case 16 -> 16;
            case 17 -> 36;
            case 18 -> 2;
            case 19 -> 38;
            case 20 -> 57;
            case 21 -> 14;
            case 22 -> 19;
            case 23 -> 15;
            case 24 -> 20;
            case 25 -> 45;
            case 26 -> 25;
            case 27 -> 50;
            case 28 -> 46;
            case 29 -> 3;
            case 30 -> 11;
            case 31 -> 1;
            case 32 -> 54;
            case 33 -> 42;
            case 34 -> 21;
            case 35 -> 49;
            case 36 -> 37;
            case 37 -> 22;
            case 38 -> 56;
            case 39 -> 51;
            case 40 -> 13;
            case 41 -> 26;
            case 42 -> 43;
            case 43 -> 28;
            case 44 -> 18;
            case 45 -> 23;
            case 46 -> 48;
            case 47 -> 53;
            case 48 -> 30;
            case 49 -> 5;
            case 50 -> 35;
            case 51 -> 40;
            case 52 -> 59;
            case 53 -> 29;
            case 54 -> 9;
            case 55 -> 60;
            case 56 -> 39;
            case 57 -> 63;
            case 58 -> 33;
            case 59 -> 31;
            case 60 -> 27;
            case 61 -> 34;
            case 62 -> 6;
            default -> 12;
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
        deathcoordsCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "s`7\u001f#\u001eoz5C9\n\u007fy~R=\u0002y|$\u001f8\u0006l~~x";
        objectArray[1] = "`@I\u007f(\u001c`@^#$\u0013z\u000b^=$\u0006}z\u000fev";
        objectArray[2] = "\u0012C7R\u0019f\u0012C \u000e\u0015i\b\b \u0010\u0015|\u000fypMD";
        objectArray[3] = "xr\u001bn[~xr\f2Wqb9\f,WdeHXt\u0000";
        objectArray[4] = "\u0001\n~%>*\u001d\u0010|y$>\r\u00137h 6\u000b\u0016m%-/\u0007V^g#=\u000f\u0014j";
        objectArray[5] = "\tX:N\u001e%\u0015B8\u0012\u00041\u0005As\u0003\u0003\"\u0003\u00048\u0016\t>\u0012\u0004\u0018\u0016\t>\u0012h(\u0013";
        objectArray[6] = ",\u001eeB\u0014A'\u0011t\ruO,\u001apW";
        objectArray[7] = Void.TYPE;
        deathcoordsCommand.i[7] = "java/lang/Void";
        objectArray[8] = "tf=[Eyh|?\u0007_mx\u007ft\u0016X~~:9\u001aZazz>[vnh`(\u0014TxX{7\u0018Vb\u007f";
        objectArray[9] = "<hb\u0010h\bIHi\u001fyG4Pz\u0018p\u000e\\";
        objectArray[10] = "CP0\u0004K,_J2XQ8OIyIV+I\f4ET4ML3\u0004\\!OG'^P6BQynP*\\C#IQ\u001cTA2ZM0CL";
        objectArray[11] = "\u000fA\u000ewQ\u0015\u0004N\u001f8,\r\u0017I\u0016q";
        objectArray[12] = "u$V$\u000e\u0010i>Tx\u0014\u0004y=\u001fi\u0010\f\u007f8E$\u03b8";
        objectArray[13] = "(x\u0005'\u0013Y4b\u0007{\tM$aLj\rE\"d\u0016'\u043e";
        objectArray[14] = "T.3g(n[71(B\u007f]&(gj\\Q=(gr";
        objectArray[15] = Double.TYPE;
        deathcoordsCommand.i[15] = "java/lang/Double";
        objectArray[16] = "Y2Oex~Y2X9tqCyX'tdD\b\n~$";
        objectArray[17] = "cT\u0006\u000f>\u001a\u0016t\r\u0000/Uwz\u0006\u000b+\u000f\u0003";
        objectArray[18] = "TI[(\u0001s\u0007\u0017\u0017X\u01d5\u0010WDG9\u0010w\u0002DO5";
        objectArray[19] = "t&T\u001a0N:r\u001c\n\rN5w_\u001bwT\"p$LpW3-]\u000bcV9\u001d\u0018\u0001pX&x[\fuOH";
        objectArray[20] = ";r@ROCh,\f\"\u03f3 h.YY\u0010\u0010:.MP";
        objectArray[21] = "vFjsHd#Fb\u007f:m.@o~m:t\u00101\u0012Sm~Fz(Hyv\u0010";
        objectArray[22] = "u\u000eA\u0002{,\"I_D\u0007)-\u001aEWP~sM\u001d;=y*\u001cD]6!s\u001a";
        objectArray[23] = "(G\u0000E\u001b^zQP^pUyW#@\u0011UnV\u0011$NYoDZG\u0017\u0001z\u0005j\u0018\u0001AxU\u000f[\fDo;";
        objectArray[24] = "9h\u001a3X\u000bm*@s%\u001c\u0006o_pDUj,L$Z09,\u001b)@\\z?O7%";
        objectArray[25] = "\u001d\"7\u001b\"RN|{k(1M&'\u001a~\u0001\u00185wTA[E);Tq\u000eVyuk";
        objectArray[26] = "=8S\u007f\bPh8[szYe>Vr-\u000e?n\u000b\u001e\u0013Y58C$\bM=n";
        objectArray[27] = "eq\u00112~$n)H4\u001b'23\u0017>w\u0015`tNi*Bf$\u00168i%3$\u001e4\u001b";
        objectArray[28] = "\b=Q\u001f4\\K.\u0005\u0001Q^P;\f\u0017-0\b=Q\u001f4\\K.\u0005\u0001Q[\r+\u0000BkQS|\u0000~nL\u000f \f\u0012-_[>i";
        objectArray[29] = "q\u000em|rm0Wzw\u0002n!>.db26Uy#|t";
        objectArray[30] = "\u001c4<Z\u0005\u0011I44Vw\u0018D29W O\u001ebe;\u001e\u0018\u00144,\u0001\u0005\f\u001cb";
        objectArray[31] = "\u001dXi\u0002e\u001e]I6\t\u0001\u029d-\u0017u\u0000`\u0014ATfT~q\u0012T1Yd\u001dQGeG\u0001";
        objectArray[32] = "$\u001dIF\u0018,k\fR\u000fz\u051b\u0015@\r\u0006\u0010`n\u000eYN\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "\u000bt7:x\u001cYt#3DB\u000546(8,\u000b b*5\u0016\u00104j|D\u0013\u001ev2$(P\r\",A";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = deathcoordsCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                deathcoordsCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = deathcoordsCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = deathcoordsCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = deathcoordsCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = deathcoordsCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = deathcoordsCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = deathcoordsCommand.g(clazz3, string2, clazz2)) != null) {
                    deathcoordsCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = deathcoordsCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        deathcoordsCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = deathcoordsCommand.n(492423521646562L, 0L);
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
        Method method = deathcoordsCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = deathcoordsCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = deathcoordsCommand.m(l, l2);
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
                clazz3 = deathcoordsCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = deathcoordsCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = deathcoordsCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        deathcoordsCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = deathcoordsCommand.n(492423521646562L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = deathcoordsCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        deathcoordsCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = deathcoordsCommand.n(492423521646562L, 0L);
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
            if (c == 's' || c == 'U' || c == '\u00c6' || c == 'm') {
                field = deathcoordsCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = deathcoordsCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = deathcoordsCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/deathcoordsCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(deathcoordsCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(deathcoordsCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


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
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl11
implements IArg<IModule> {
    private static final long a = RusherhackImpl47.a(5115687677344403139L, -7958132318211415201L, MethodHandles.lookup().lookupClass()).a(211711701594693L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

// [decompilation] body replaced: obfuscated control flow
    @Override
    public List<String> getSuggestions(CommandProcessingSink var1_2, CommandData$ArgumentData var2_3, String var3_4) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public IModule invoke13(CommandProcessingSink object, String object2) {
        long l;
        block6: {
            Object object3;
            block5: {
                l = a ^ 0x6163C0BCD689L;
                boolean bl = ArgImpl4.field42();
                ArgImpl11 c_B1B18D = object4;
                Object object4 = object2;
                object2 = c_B1B18D;
                object3 = object = RusherHackAPI.getModuleManager().getFeature((String)object4);
                try {
                    try {
                        if (!bl) break block5;
                        if (((Optional)object3).isPresent()) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ArgImpl11.a(class_1512);
                    }
                    object3 = ((Optional)object).get();
                }
                catch (class_151 class_1513) {
                    throw ArgImpl11.a(class_1513);
                }
            }
            return (IModule)object3;
        }
        Object[] objectArray = new Object[5 >> 2];
        objectArray[2 & 5] = object4;
        throw new ArgumentException((String)((Object)ArgImpl11.a("\u00cd", Animation.$(c), (Object)objectArray, (long)5358637173302375013L, (long)l)));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[37];
        e = new String[37];
        ArgImpl11.b();
        long l = a ^ 0x8D7763C3D93L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("n9l\u009e\u00b0\u000e\u0098,!\u00d7\u0007\u0006\u00e8\u00aa@|\u000b\u00ce\u0094\u0004\u00fd\u0098\u0080d".getBytes("ISO-8859-1"));
                c = ArgImpl11.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 27;
            case 1 -> 4;
            case 2 -> 40;
            case 3 -> 39;
            case 4 -> 18;
            case 5 -> 55;
            case 6 -> 41;
            case 7 -> 21;
            case 8 -> 30;
            case 9 -> 1;
            case 10 -> 62;
            case 11 -> 14;
            case 12 -> 6;
            case 13 -> 25;
            case 14 -> 53;
            case 15 -> 12;
            case 16 -> 20;
            case 17 -> 19;
            case 18 -> 37;
            case 19 -> 63;
            case 20 -> 42;
            case 21 -> 38;
            case 22 -> 60;
            case 23 -> 33;
            case 24 -> 43;
            case 25 -> 57;
            case 26 -> 29;
            case 27 -> 8;
            case 28 -> 13;
            case 29 -> 45;
            case 30 -> 5;
            case 31 -> 54;
            case 32 -> 24;
            case 33 -> 3;
            case 34 -> 47;
            case 35 -> 52;
            case 36 -> 16;
            case 37 -> 9;
            case 38 -> 36;
            case 39 -> 44;
            case 40 -> 7;
            case 41 -> 10;
            case 42 -> 48;
            case 43 -> 15;
            case 44 -> 31;
            case 45 -> 58;
            case 46 -> 51;
            case 47 -> 61;
            case 48 -> 34;
            case 49 -> 56;
            case 50 -> 0;
            case 51 -> 22;
            case 52 -> 17;
            case 53 -> 50;
            case 54 -> 28;
            case 55 -> 32;
            case 56 -> 26;
            case 57 -> 11;
            case 58 -> 59;
            case 59 -> 23;
            case 60 -> 35;
            case 61 -> 2;
            case 62 -> 46;
            default -> 49;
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
        ArgImpl11.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "H\u0018Jwq\u001aT\u0002H+k\u000eD\u0001\u0003:o\u0006B\u0004Ywj\u0002W\u0006\u0003\u043c";
        objectArray[1] = ")-lV\t557n\n\u0013!%4%\u001b\u00142#qh\u0017\u0016-'1oV\u000b2)<n\u000b\b)(8%;\u0014-+>e\u001c+2)<n\u000b\b)(8X\u0011\u0015+";
        objectArray[2] = "\f(<,kU\u0007'-c\u0016M\u0014 $*";
        objectArray[3] = "\u0018Oo4\u0018\u0012\u0004Umh\u0002\u0006\u0014V&y\u0006\u000e\u0012S|4\u000b\u0017\u001e\u0013n\u007f\u000b\u0013\u0002Om4\u0007\b\u0013Hd\u007fD.:Rlo\u0006\u0002";
        objectArray[4] = "EoCs\u0018\b[gY<z\u0014\\z";
        objectArray[5] = "&MhuEw-By:$y&I}`";
        objectArray[6] = Boolean.TYPE;
        ArgImpl11.e[6] = "java/lang/Boolean";
        objectArray[7] = "?\u007f\u0010\u0013:=!w\n\\]<0l\u0007\u0006{:";
        objectArray[8] = "xpAL3as\u007fP\u0003TywcVOqh";
        objectArray[9] = "\u0017\u001e\u0004\u001b\\\u0004\u000b\u0004\u0006GF\u0010\u001b\u0007MVB\u0018\u001d\u0002\u0017\u001bO\u0001\u0011B1@]\u0019\u001d\u001e+TM\u001a9<*";
        objectArray[10] = "\\ie{ \u001f@sg':\u000bPp,6=\u0018V5d03\u001eFig{\u001b,Vzv  \u000f~zl45\u000fA";
        objectArray[11] = "\u0007v+\u0000+\r\u001bl)\\1\u0019\u000bobM6\n\r*%@-\u001d\u001ab-M<\u000bFM\u0002O4\u001d\f";
        objectArray[12] = "ps*O`;\u0005S!@qtxK2Gx=\u0010";
        objectArray[13] = "<N?^&\u000b7A.\u0011K\u000f7]\u001aZy\u00123A*Z";
        objectArray[14] = "?m\u001cu8d?m\u000b)4k%&\u000b74~\"WYnd";
        objectArray[15] = "aQs%jw}KqypcmH:htkkM`%qo~O:\u04af";
        objectArray[16] = "7hzRZF)``\u001d;C)`c]\u0015_";
        objectArray[17] = "\u0005FE[uA\u0019\\G\u0007oU\t_\f\u0016hF\u000f\u001aC\u001bnY\u000b@K\u001ai\u001a+ZK\u0018f@\u0003[L";
        objectArray[18] = "\u0013HbtH#fhi{Yl\u0007fbp]6s";
        objectArray[19] = "*\u0018edi]g\u001ezz\u0002\u000ex\u0007Jgk\u001dh\u0001i\n;\u0000jF9d8\\iJ\u0004`f\u0003k\u0005gs|\ne{";
        objectArray[20] = "Tz\u0010y~$Qs\u001e2\u001ea?-A=#pQ.\u001d>/M\u0006u_\u007f##\u0005)\\s\u001e";
        objectArray[21] = "QX(\u000fLnK\u000e/r\u012e\u001c\u0002\u0002-\u000fN}JSs\u000e,%ZAqOB&\u0006B}r\u0016v\u0007@=\u0018\u0014x\u0006ZL";
        objectArray[22] = "\u00124xGy_\u0011j}G\u0012REbG\u0011v\u0004Yb~\u0014y\u0004\u0015\u000e{IbGS>7F|^)";
        objectArray[23] = "~\u0003\u001a\b<H(\u001d\u0015GMD/\f\fwvF}\f\u001cNsI}@p";
        objectArray[24] = "\bl\u0015st\u0002\u000b0\u0016\u007fI\u0010VI\r1$\u0016zd\u0011#IUPrWs'V\fq[N";
        objectArray[25] = "StzX{Y\u000fs#C\u0018H\u0011#bLdN\u0017N$ZrV\u001c$rD}\u0019m";
        objectArray[26] = "+h< \u0002e8r5.|g:T$3\u0007k'p^b\u001fv=vn.\u0010h$\f";
        objectArray[27] = "{f~\u000fmB:k?\u0018\u0001M(f\u0004\u000em_!w\u0004\u0000gK*w;i>A$t*UsG;jA";
        objectArray[28] = "-f$k;9,(5q\u0006mp%\u001dtgkf4/\u00106i#?7q8:t5T";
        objectArray[29] = "\u00046x3HM\u0017,q=6A\u0003.\u001avR\u0011\u001e>#s]\u0011RR";
        objectArray[30] = "(iGrH*$fR54\u00b5A6^~H\"qzQ`QX";
        objectArray[31] = "9!\u001bJ\u001c6:}\u0018F!3g&\u0018\u001e@>{@UFB'o2^\u0007\u001a8\u0000|\u0007\u0007]\"00\b\u0019DX";
        objectArray[32] = "\u007fM+\u0010!ke\u001b,m(\u0019$Q4\t\u007f&x\u0014!QA(oP+S~t*Esm";
        objectArray[33] = "U&R)CX\u00038]f2R\u0000\"~;BNie[&NHY)T8W2";
        objectArray[34] = "0HBJS@3\u0014AFn@nSX\u001e\u0012.0HBJS@3\u0014AFnEuCQH\u0013GmHXwWOv\u0014\u0000\u0019T\u0013u\u0018=";
        objectArray[35] = "-QXv'A!^M1[\u0117D\u000eAz'ItBNd>3";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "c\u0010d\t\u000eE.\u0016{\u0017e\u00161\u000fK\n\f\u0005!\th\u001ceGf\u0011x\u0004\u0015\u001baHcg";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl11.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl11.d[n] = clazz = Class.forName(e[n]);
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
        Field field = ArgImpl11.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl11.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl11.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl11.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl11.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl11.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl11.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl11.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl11.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl11.f(364544349063232L, 0L);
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
        Method method = ArgImpl11.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl11.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl11.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = ArgImpl11.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl11.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl11.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl11.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl11.f(364544349063232L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl11.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl11.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl11.f(364544349063232L, 0L);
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
            if (c == '\u00ec' || c == '\u00ba' || c == 'X' || c == '\u00f6') {
                field = ArgImpl11.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl11.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ArgImpl11.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl11.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_5913;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.MainMenu;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$145
extends class_5913 {
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public Rusherhack$145(MainMenu object) {
        Rusherhack$145 c_D4A579 = object2;
        Object object2 = object;
        object = c_D4A579;
    }

    @Override
    public List<String> method_34229(String object) {
        block9: {
            int n;
            int n2;
            Setting[] settingArray;
            long l;
            block7: {
                block8: {
                    l = a ^ 0x5BADCB7650EL;
                    settingArray = Rusherhack$6.invoke63();
                    Rusherhack$145 c_D4A579 = list;
                    List<String> list = object;
                    object = c_D4A579;
                    list = super.method_34229((String)((Object)list));
                    try {
                        n2 = list.size();
                        n = 3 & 5;
                        if (settingArray == null) break block7;
                        if (n2 == n) {
                        }
                        break block8;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$145.a(class_1512);
                    }
                    list = new ArrayList<String>(list.getFirst().lines().toList());
                }
                n = 0;
                n2 = 0;
            }
            int n3 = n;
            while (true) {
                if (n2 >= list.size()) break;
                long unused0 = 0x6E3D0BBFD1B0C9BBL ^ l;
                String string = list.get(n3).replaceAll("\\\\s+", "\t");
                try {
                    long unused1 = 0x1ED7788E3706F17CL ^ l;
                    long unused2 = 0x28EB19E5F3EF6B59L ^ l;
                    long unused3 = 0x22D2E2242CF869BEL ^ l;
                    list.set(n3++, string.replace("uniform float time;", "").replace("uniform vec2 resolution;", "").replace("uniform vec2 mouse;", ""));
                    if (settingArray != null) {
                        n2 = n3;
                        continue;
                    }
                    break block9;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$145.a(class_1513);
                }
            }
            List<String> list = list;
            List<String> list2 = list;
            long unused4 = 0x660DF06EC2896E53L ^ l;
            list2.add(4 ^ 5, "layout(std140) uniform MainMenuUniforms {");
            long unused5 = 0x36C75909D28CC2E4L ^ l;
            list2.add(2, "    float time;");
            long unused6 = 0x4585C00BD3AB0038L ^ l;
            list.add(3, "    vec2 resolution;");
            long unused7 = 0x3AFA4B0B489C17B2L ^ l;
            list.add(4, "    vec2 mouse;");
            long unused8 = 0x195DD37F5D110135L ^ l;
            list.add(5, "};");
        }
        return Collections.singletonList(String.join((CharSequence)"#", (Iterable<? extends CharSequence>)((Object)((CharSequence)((Object)list)))));
    }

    @Override
    public String method_34233(boolean bl, String object) {
        Rusherhack$145 c_D4A579 = object2;
        Object object2 = object;
        object = c_D4A579;
        return "";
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xEBF;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$145", exception);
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
            Rusherhack$145.c[n2] = Rusherhack$145.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$145.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$145" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 37;
            case 1 -> 44;
            case 2 -> 53;
            case 3 -> 10;
            case 4 -> 2;
            case 5 -> 21;
            case 6 -> 51;
            case 7 -> 16;
            case 8 -> 18;
            case 9 -> 31;
            case 10 -> 50;
            case 11 -> 46;
            case 12 -> 7;
            case 13 -> 48;
            case 14 -> 54;
            case 15 -> 22;
            case 16 -> 14;
            case 17 -> 19;
            case 18 -> 17;
            case 19 -> 35;
            case 20 -> 38;
            case 21 -> 8;
            case 22 -> 26;
            case 23 -> 12;
            case 24 -> 36;
            case 25 -> 58;
            case 26 -> 25;
            case 27 -> 11;
            case 28 -> 34;
            case 29 -> 55;
            case 30 -> 28;
            case 31 -> 29;
            case 32 -> 60;
            case 33 -> 39;
            case 34 -> 40;
            case 35 -> 20;
            case 36 -> 27;
            case 37 -> 3;
            case 38 -> 56;
            case 39 -> 32;
            case 40 -> 45;
            case 41 -> 9;
            case 42 -> 0;
            case 43 -> 30;
            case 44 -> 62;
            case 45 -> 61;
            case 46 -> 52;
            case 47 -> 41;
            case 48 -> 13;
            case 49 -> 42;
            case 50 -> 4;
            case 51 -> 1;
            case 52 -> 23;
            case 53 -> 63;
            case 54 -> 43;
            case 55 -> 57;
            case 56 -> 6;
            case 57 -> 5;
            case 58 -> 47;
            case 59 -> 15;
            case 60 -> 49;
            case 61 -> 33;
            case 62 -> 24;
            default -> 59;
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
        Rusherhack$145.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u0006`*TlL\u001az(\bvX\nyc\u0019qK\f<8\u000ewU\u001a<\u001d\u001bwK";
        objectArray[1] = ".Gp6Y\u0011%Hay$\t6Oh0";
        objectArray[2] = "\\LplWSBDj#5OEY";
        objectArray[3] = Integer.TYPE;
        Rusherhack$145.f[3] = "java/lang/Integer";
        objectArray[4] = "\\J}AN)WEl\u000e/'\\NhT";
        objectArray[5] = Void.TYPE;
        Rusherhack$145.f[5] = "java/lang/Void";
        objectArray[6] = "a\u0001v;XK}\u001btgB_m\u0018?vFWk\u001de;CS~\u001f?\u02bb";
        objectArray[7] = "KF\u0010sbLKF\u0007/nCQ\r\u00071nVV|Uh>";
        objectArray[8] = "`1,\u001fs}~96P.|x5;\u0013s[~\"?\u001f0";
        objectArray[9] = "Ks`2$zWibn>nGj)\u007f:fAos2?bTm)\u0245";
        objectArray[10] = "<\u0013l8\u0005>\u0015*p\"\u0007b\u000f>`!Ls\b-fd\u0011u\u0013+j$\u0005>4:w>\u000b~\u0000d";
        objectArray[11] = "3'(\u0006\u0006\r-/2Ik\u00175*;\u0004\\\u00116(-";
        objectArray[12] = "1Y6@\u0003d:V'\u000fn`:J\u0013D\\}>V#D";
        objectArray[13] = "&q\n=D\u0014-~\u001br#\f)b\u001d>\u0006\u001d";
        objectArray[14] = "@RaEd+I\u001c9zu\u0011\u001eHwB;|ME7\u001eY(MS>\u00184{@\u0013bz";
        objectArray[15] = "3/X\r\u0007#m.K\u001ev2f;%M\u000efd&_F\u001b*eW\u001f\f\ta6+Y\u0006\t2\nk\u001c\u0014N*r1E\u000f\u0015[";
        objectArray[16] = "d.Cr|\u001c8#I3\u0018\u0004X{Gqf\u001c`)Z+amd9\u00060iU6$\\7\u0018";
        objectArray[17] = "\u0015yR\u001b&mFt\u0012GDdMuNXD=J}E@ ;I}\u001a#";
        objectArray[18] = "TPQ&-u\nQB5\\v\fZA\\fuPF]&m`\u001cG,";
        objectArray[19] = "ls\u0016T9@?~V\b[W8a\u0003\u00050@\u001c}\u0003lbG$!\u0005\u00011Jd}gU1\\m{\n\u0006<\u001c1\u0019^\u0006*\u00157t\r\u000bjIU";
        objectArray[20] = "\u001a_\u001bPX{ER\u000eJg\u029c$\u0001\u0014W\u000e!I\u0003\u0001MV\u001f";
        objectArray[21] = "%j$K\u0006b{k7Xwuqn\u0017P\ra`\u0012cJ\b  n%@\bs\u001c";
        objectArray[22] = "6t<]?)hu/NN>bpA\u001d6la};\u0016# `\f{\\1k3p=V18\u000f";
        objectArray[23] = "hVgB\r\u00006WtQ|\u0003<R\u001a\u0002\u0004E?_`\t\u0011\t>. C\u0003BmRfI\u0003\u0011Q\u0014aGFD-RkG\u0015x";
        objectArray[24] = "`-l~IW2hzp1G>7q~\\@87Z{J@_kee\u000b\u0000#-oeX<f)c`@D8(ps1";
        objectArray[25] = "\u0010mo\b;\u0013C`/TY\u0004D\u007fzY2\u0013)7tZ+FW?tP!~\u0019mtBa\u0000\u0011m~HYGCv&R4\u0014N6z0";
        objectArray[26] = "\u0011ITk?jBD\u00147]eOBCSmmBQ\u001d-emH[%b0<W\u001cB6dxC#\u001c9,?JNO4lc(";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "gk \u0019\u001a\u0017ah Fy\u000f=I/\u0004\u0005scu3\u0005\b\u000b=t \u0016y";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$145.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$145.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$145.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$145.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$145.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$145.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$145.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$145.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$145.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$145.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$145.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$145.b(284623289533162L, 0L);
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
        Method method = Rusherhack$145.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$145.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$145.a(l, l2);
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
                clazz3 = Rusherhack$145.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$145.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$145.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$145.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$145.b(284623289533162L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$145.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$145.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$145.b(284623289533162L, 0L);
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
            if (c == 'A' || c == 'U' || c == '\u00c4' || c == 'C') {
                field = Rusherhack$145.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$145.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$145.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$145" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$145.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$145.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


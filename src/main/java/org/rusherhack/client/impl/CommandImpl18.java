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
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.RusherhackImpl3;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.sendCommand;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl18
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    @CommandExecutor
    private String string119() {
        class_310 class_3102;
        long l;
        block5: {
            block6: {
                l = b ^ 0xB89B1D2A4F5L;
                Setting[] settingArray = sendCommand.string158();
                try {
                    try {
                        class_3102 = Globals.mc;
                        if (settingArray == null) break block5;
                        if (class_3102.field_1755 instanceof RusherhackImpl3) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw CommandImpl18.a(class_1512);
                    }
                    ResizeableWindowImpl3.decode5.string47().clear();
                    long unused0 = 0x148801C900617ACFL ^ l;
                    return Animation.$("<enc:20c7028e>");
                }
                catch (class_151 class_1513) {
                    throw CommandImpl18.a(class_1513);
                }
            }
            class_3102 = Globals.mc;
        }
        class_3102.field_1705.method_1743().method_1808((5 >> 3) != 0);
        long unused1 = 0x20BA28C226DB6908L ^ l;
        return RenderImpl7.field245("<enc:4b082a6e>");
    }

    public CommandImpl18() {
        super(RenderImpl7.field245("||zqm"), "Clear chat and console output");
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = b ^ 0x2346662ECF4CL;
                    Setting[] settingArray = sendCommand.string158();
                    CommandImpl18 c_F1875B = this;
                    long unused0 = 0x6CB73B9694911AA6L ^ l;
                    long unused1 = 0x577174EBAB47F800L ^ l;
                    String[] stringArray = new String[3];
                    long unused2 = 0x6E654C86DFB39183L ^ l;
                    stringArray[2 & 5] = RenderImpl7.field245("||m");
                    long unused3 = 0x5A474C105BCF643DL ^ l;
                    stringArray[4 ^ 5] = "cl";
                    long unused4 = 0x76DBF0ABD576D8CCL ^ l;
                    stringArray[2] = RenderImpl7.field245("||zqq");
                    c_F1875B.addAliases(stringArray);
                    Setting[] settingArray2 = settingArray;
                    try {
                        try {
                            if (settingArray2 != null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw CommandImpl18.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw CommandImpl18.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x678;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl18", exception);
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
            CommandImpl18.d[n2] = CommandImpl18.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl18.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl18" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 9;
            case 1 -> 22;
            case 2 -> 33;
            case 3 -> 21;
            case 4 -> 32;
            case 5 -> 14;
            case 6 -> 6;
            case 7 -> 2;
            case 8 -> 58;
            case 9 -> 50;
            case 10 -> 48;
            case 11 -> 40;
            case 12 -> 31;
            case 13 -> 59;
            case 14 -> 41;
            case 15 -> 27;
            case 16 -> 28;
            case 17 -> 24;
            case 18 -> 35;
            case 19 -> 17;
            case 20 -> 43;
            case 21 -> 4;
            case 22 -> 57;
            case 23 -> 49;
            case 24 -> 3;
            case 25 -> 61;
            case 26 -> 63;
            case 27 -> 39;
            case 28 -> 12;
            case 29 -> 54;
            case 30 -> 13;
            case 31 -> 45;
            case 32 -> 16;
            case 33 -> 7;
            case 34 -> 8;
            case 35 -> 30;
            case 36 -> 11;
            case 37 -> 19;
            case 38 -> 26;
            case 39 -> 37;
            case 40 -> 60;
            case 41 -> 38;
            case 42 -> 52;
            case 43 -> 51;
            case 44 -> 15;
            case 45 -> 62;
            case 46 -> 34;
            case 47 -> 5;
            case 48 -> 53;
            case 49 -> 1;
            case 50 -> 42;
            case 51 -> 0;
            case 52 -> 56;
            case 53 -> 44;
            case 54 -> 10;
            case 55 -> 46;
            case 56 -> 25;
            case 57 -> 20;
            case 58 -> 47;
            case 59 -> 23;
            case 60 -> 55;
            case 61 -> 36;
            case 62 -> 29;
            default -> 18;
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
        CommandImpl18.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "t\u0001wq3\u0000h\u001bu-)\u0014x\u0018><-\u001c~\u001ddq(\u0018k\u001f>-$\u001b\u007f\u0016bq\u022c";
        objectArray[1] = "\u001dk{|oZ\u0016dj3\u0012B\u0005ccz";
        objectArray[2] = "}W!*\u000emaM#v\u0014yqNhg\u0013jw\u000b'j\u0015usQ/k\u00126SK/i\u001dl{J(";
        objectArray[3] = "d0>:a}x*<f{ih)ww|znl*qg|b,>:@m\u007f60zt";
        objectArray[4] = Boolean.TYPE;
        CommandImpl18.i[4] = "java/lang/Boolean";
        objectArray[5] = "U\u001eMhoII\u0004O4u]Y\u0007\u0004%rN_BI)pQ[\u0002Nh\\^I\u0018X'~Hy\u0003G+|R^";
        objectArray[6] = "+>_\u0018\u0017\r^\u001eT\u0017\u0006B#\u0006G\u0010\u000f\u000bK";
        objectArray[7] = Void.TYPE;
        CommandImpl18.i[7] = "java/lang/Void";
        objectArray[8] = "n\u0007\u0011*O<r\u001d\u0013vU(b\u001eXgQ d\u001b\u0002*T$q\u0019X\u020c";
        objectArray[9] = "\u000fT7wr\r&m+mpQ<y;n;@;j=+fF l1kr\r\u0007},q|M3#";
        objectArray[10] = "=\\*P9|!F(\f#h1Ec\u001d'`7@9P\"d\"Bc\u03ae";
        objectArray[11] = "\u0010\u0010B#/n\u0010\u0010U\u007f#a\n[Ua#t\r*\u00078s";
        objectArray[12] = "1`xCz}1`o\u001fvr++o\u0001vg,Z?^/";
        objectArray[13] = "+'\u0016STK7=\u0014\u000fN_'>_\u001eJW!;\u0005SOS49_\u03ae";
        objectArray[14] = "G\u0007K`N7[\u001dI<T#K\u001e\u0002-P+M\u001bX`]2A[Y'\u00125A\u001bH!Kl^\u001cI9\u0012\u0010A\u0016D\u001aY:\\#E+K";
        objectArray[15] = "/\u0018Yrz2/\u0018N.v=5SN0v(2\"\u001em'";
        objectArray[16] = "\u001fm\u0002<d7\u001fm\u0015`h8\u0005&\u0015~h-\u0002WE 0";
        objectArray[17] = "v1LT\rlv1[\b\u0001clz[\u0016\u0001vk\u000b\fIW";
        objectArray[18] = ".y7jbf2c56xr\"`~'|z$e$jqc(%\u0017(\u007fq g#";
        objectArray[19] = "M\u0011\u0018\u001fwmF\u001e\tP\u0016cM\u0015\r\n";
        objectArray[20] = "`jbPoxm45\r\u000el=um\u000bb^i95\\\u000e2=ljQwl?gql3i:yi\u0011ngl7\r";
        objectArray[21] = "D(\b&`\u0013\u001byD8\u0000\u01a9u{\u00139}\u0012\u001bvB%\u007f|";
        objectArray[22] = "X{\u0016\u000e9\u0018\u00036\u0006>\u0266dJt\nZ|\nT \u0001>;Z\\.[P%\u000eWJ";
        objectArray[23] = "{.-P#\u0017y<qPA^B$/O%M,:{DA\n|2u\u001e/\u0014(9\u0011";
        objectArray[24] = "Y&L7-+A'\u001eq\u0010;Q-AgGl\u000fx\u0018\u000bz0\b}[hk*W<";
        objectArray[25] = "B\fx\u0004\b\u0012\u0015Z*Uf\u03f0x\\z]\u0001\u0016\u0001\u0002xV\u001a+";
        objectArray[26] = "9\u0010\u000bMNHnH]G*HiF)NKH~G\u001b*\u0016XeP\u0001\u0016V\u0010;\u0010`\u0017JKuN\u001dJD\u001d;*";
        objectArray[27] = "\u0016@d\t[\u0011\u0016\u0002d\u00194\u0550(Dx_\u0004TZ\ny\u0004Y.";
        objectArray[28] = "FeC6\u0006>\u00113\u0011gh\u01e3|5Ao\u000f:\u0005kCd\u0014\u0007AnFz\fz\u001c`\u00104h";
        objectArray[29] = "A;n\u001271\u001ej\"\fW\u01efp0%\f8>\u001fot@&";
        objectArray[30] = "H\u0015U\u0012ZJP\u0014\u0007TgZ@\u001eXB0\r\u001eN\u0001.\rOF\u0014LD\u001bN\u0011\u0013";
        objectArray[31] = "\u00146\u0015\u0010\u000b\f\u0010=\u0019\u0006n\u0016\u0014D\u001e\t\u0007OB:\u0006\bU\t";
        objectArray[32] = "\u0002;(`\u00173\fa5a(:=0w5Ak\u0004q/sNS\r?rf\u0010jLg4i(";
        objectArray[33] = "4cv,yQ92j.\u0017T9do+\u0017\u0002=cv5j_358Q";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "uPMmj>dJ\u0012,\u00148rI\u00157x\n&\nIk\u0014m|ZI1e`\"\r\u0014P";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl18.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl18.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl18.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl18.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl18.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl18.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl18.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl18.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl18.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl18.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl18.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl18.n(1348592401514923L, 0L);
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
        Method method = CommandImpl18.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl18.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl18.m(l, l2);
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
                clazz3 = CommandImpl18.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl18.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl18.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl18.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl18.n(1348592401514923L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl18.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl18.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl18.n(1348592401514923L, 0L);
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
            if (c == '\u00de' || c == 'q' || c == 'b' || c == '\u00c3') {
                field = CommandImpl18.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl18.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl18.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl18.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl18.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command;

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
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class FeatureCommand
extends Command {
    private final IFeatureConfigurable field408;
    private static final long b = RusherhackImpl47.a(-4890798185020676513L, 906523003699344273L, MethodHandles.lookup().lookupClass()).a(224546882109256L);
    private static final String[] g;
    private static final String[] h;
    private static final Map i;
    private static final Object[] w;
    private static final String[] x;

    @Override
    public boolean isHidden() {
        return (4 ^ 5) != 0;
    }

    public FeatureCommand(IFeatureConfigurable iFeature) {
        super(object.getName().toLowerCase(), "Configure the " + object.getName() + " feature");
        block7: {
            boolean bl;
            long l = b ^ 0x550FF3DF3CA0L;
            FeatureCommand featureCommand = object;
            Object object = iFeature;
            iFeature = featureCommand;
            String string = Command.string131();
            long unused0 = 0x722F995BB9B85ED8L ^ l;
            long unused1 = 0x2541A3B1A70E2458L ^ l;
            ((FeatureCommand)iFeature).field408 = object;
            object = ((FeatureCommand)iFeature).field408.getSettings().iterator();
            String string2 = string;
            block2: while (true) {
                if (!object.hasNext()) break block7;
                Object object2 = object.next();
                block3: while (true) {
                    Object object3 = (Setting)object2;
                    AbstractCommand abstractCommand = ((Setting)object3).createCommand((AbstractCommand)iFeature);
                    if (abstractCommand != null) {
                        ((AbstractCommand)iFeature).registerSubCommand(abstractCommand);
                    }
                    object3 = ((Setting)object3).getAllSubSettings().iterator();
                    while (true) {
                        Object object4 = object3;
                        do {
                            if (!object4.hasNext()) continue block2;
                            object4 = object3;
                        } while (string2 == null);
                        object2 = ((Setting)object4.next()).createCommand((AbstractCommand)iFeature);
                        if (string2 == null || string2 == null) continue block3;
                        if (object2 == null) continue;
                        ((AbstractCommand)iFeature).registerSubCommand(abstractCommand);
                        if (string2 == null) break block2;
                    }
                    break;
                }
                break;
            }
            try {
                bl = !Setting.string140();
            }
            catch (class_151 class_1512) {
                throw FeatureCommand.a(class_1512);
            }
            Setting.field206(bl);
        }
    }

    public IFeatureConfigurable getFeature() {
        long l = b ^ 0x43B1F91D3F7FL;
        return this.field408;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        w = new Object[24];
        x = new String[24];
        FeatureCommand.d();
        i = new HashMap(13);
        long l = b ^ 0x63AEC990373AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u0015/`e\u00e0\u0093\t\u00147\u0006\u00e9\\b\u00c4&\u00e6$t\u00a6\u00c7V\u00935\u00df\u0086?\r\u001a\u009b\u00b8\u0019\u00aa r\b2\u00a96Pm\u0096\u008b4dw\u009c\u0082L\u0017\u0004H\u00d9j\u0003\u000f:\u00fb\u0083\u00e6\u00a2~\u00fa\u00af\u009a@";
        int n2 = "\u0015/`e\u00e0\u0093\t\u00147\u0006\u00e9\\b\u00c4&\u00e6$t\u00a6\u00c7V\u00935\u00df\u0086?\r\u001a\u009b\u00b8\u0019\u00aa r\b2\u00a96Pm\u0096\u008b4dw\u009c\u0082L\u0017\u0004H\u00d9j\u0003\u000f:\u00fb\u0083\u00e6\u00a2~\u00fa\u00af\u009a@".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = FeatureCommand.b(byArray3).intern();
            if ((n4 += n3) >= n2) {
                g = stringArray;
                h = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2EF4;
        if (h[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/command/FeatureCommand", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = g[n2].getBytes("ISO-8859-1");
            FeatureCommand.h[n2] = FeatureCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FeatureCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/command/FeatureCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (x[n3] != null) {
            return n3;
        }
        Object object = w[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 15;
            case 1 -> 45;
            case 2 -> 19;
            case 3 -> 18;
            case 4 -> 12;
            case 5 -> 39;
            case 6 -> 6;
            case 7 -> 50;
            case 8 -> 34;
            case 9 -> 16;
            case 10 -> 11;
            case 11 -> 31;
            case 12 -> 2;
            case 13 -> 4;
            case 14 -> 51;
            case 15 -> 53;
            case 16 -> 29;
            case 17 -> 59;
            case 18 -> 33;
            case 19 -> 23;
            case 20 -> 52;
            case 21 -> 3;
            case 22 -> 7;
            case 23 -> 54;
            case 24 -> 1;
            case 25 -> 26;
            case 26 -> 36;
            case 27 -> 20;
            case 28 -> 42;
            case 29 -> 41;
            case 30 -> 32;
            case 31 -> 60;
            case 32 -> 55;
            case 33 -> 49;
            case 34 -> 43;
            case 35 -> 21;
            case 36 -> 14;
            case 37 -> 10;
            case 38 -> 37;
            case 39 -> 61;
            case 40 -> 57;
            case 41 -> 48;
            case 42 -> 17;
            case 43 -> 44;
            case 44 -> 22;
            case 45 -> 24;
            case 46 -> 46;
            case 47 -> 5;
            case 48 -> 35;
            case 49 -> 13;
            case 50 -> 27;
            case 51 -> 40;
            case 52 -> 56;
            case 53 -> 0;
            case 54 -> 58;
            case 55 -> 38;
            case 56 -> 62;
            case 57 -> 47;
            case 58 -> 25;
            case 59 -> 30;
            case 60 -> 9;
            case 61 -> 63;
            case 62 -> 28;
            default -> 8;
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
        FeatureCommand.x[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = w;
        w[0] = ";\u0019X\u0014T;'\u0003ZHN/7\u0000\u0011YI<1EL_R:=\u0005X\u0014u+ \u001fVTA";
        objectArray[1] = Boolean.TYPE;
        FeatureCommand.x[1] = "java/lang/Boolean";
        objectArray[2] = "g6d8}){,fdg=k/-u`.mj`yb1i*g8N>{0qwl(K+n{n2l";
        objectArray[3] = "e\u0006a\"A\u0012y\u001cc~[\u0006i\u001f(o_\u000eo\u001ar\"R\u0017cZ`iR\u0013\u007f\u0006c\"P\bg\u0019gbWIL\u0011gxF\u0015o7ia^\u0006d\u0010";
        objectArray[4] = "\u001bXG:(7\u0007BEf2#\u0017A\u000ew50\u0011\u0004Fq;6\u0001XE:\u0013\u0004\u0011KTa('7ENr3%\u0001XAv6'";
        objectArray[5] = Void.TYPE;
        FeatureCommand.x[5] = "java/lang/Void";
        objectArray[6] = "[V\u001a\u0011@M[V\rMLBA\u001d\rSLWFl_\n\u001c";
        objectArray[7] = "O\u007f\u0000|I@Se\u0002 STCfI1W\\Ec\u0013|ZEI#\u00017ZAU\u007f\u0002|XZM`\u0006<_\u001bcb\n?Z[D";
        objectArray[8] = "5yA}X2>vP2%*-qY{";
        objectArray[9] = "fXg\u0004+3xP}KL2iKp\u0011j4";
        objectArray[10] = "Qg\"r\u0005cZh3=dmQc7g";
        objectArray[11] = "\u0004\u000e/@|0\u001a\u00065\u000f\u001e,\u001d\u001b";
        objectArray[12] = "\u0004Uqz*\\\u001cVr\u0014\u0553;T\u0017vsb@\\\u0017.\u007fR";
        objectArray[13] = ")L!\u0019\nI1O\"w\u0019T-W9\u001a9I%[,\u0011\u001e.yE ON\u0010:E!\u0010r\u0017;[}KLT;Z\"w";
        objectArray[14] = "CA/7%dE\u0017-u\u0018\u03eay\u001c7?)0\b\\1({";
        objectArray[15] = "+x.B\u0016n*g*\u000ek0hm;\u0016\u00176n\u0000\u007f\u0013\u000f(%by\u0019\b-\u0014";
        objectArray[16] = "\rWH\u001d:RMQ_O\u0000L[AcA|_W[WW\u0000\u001cNR\u0005Q?\u001dQVI,";
        objectArray[17] = "V\"_O\u0017,\u0015\"^\u0010+h\u00026[\fW\u007f\u0015\u0002G\u001d`u\n<S\u0011G\u0012V\"_O\u0017,\u0015\"^\u0010+)\u000e!\u0006\u001cG|_)Aw";
        objectArray[18] = "\u0000\u0010z?\u0004.\u0018\u0013yQ\u0198IPR}6L2XR%:|r\b\u001a\":\u0010'Y\u0012eQ";
        objectArray[19] = "E9&1= C3!4\f\"\u0012.\u0004%|>{lr+kr\u0000drsgB";
        objectArray[20] = "Ms1@M%K%3\u0002p\"w):F\u001fr\b.)E\u0013KKl=WI4L\u007f>[p";
        objectArray[21] = "#-\u0011PJv;.\u0012>]|6\u0016\u0011Zil \u0004\u0018BNp,0\u000e>\ri%b\b\u0001\fv!.u";
        objectArray[22] = "?nP\u0013\u0005X~g\u0010\u0002l\u04ab\u0002?R\u0017\u0012X?b\u0013\u0012Th";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "\u000ftg1_l\t~`4nh\\h\u007fHQ2Rq?+\u0002n\u0000)\u0003";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FeatureCommand.m(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                FeatureCommand.w[n] = clazz = Class.forName(x[n]);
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
        Field field = FeatureCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FeatureCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = FeatureCommand.m(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = x[n];
            int n2 = string.indexOf(8);
            Class clazz = FeatureCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FeatureCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FeatureCommand.g(clazz3, string2, clazz2)) != null) {
                    FeatureCommand.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FeatureCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FeatureCommand.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FeatureCommand.n(723793463499933L, 0L);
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
        Method method = FeatureCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FeatureCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = FeatureCommand.m(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = x[n];
                int n3 = string2.indexOf(8);
                clazz3 = FeatureCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FeatureCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FeatureCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        FeatureCommand.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FeatureCommand.n(723793463499933L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FeatureCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FeatureCommand.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FeatureCommand.n(723793463499933L, 0L);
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
            if (c == 'Q' || c == '\u00fe' || c == '\u00ce' || c == 'g') {
                field = FeatureCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FeatureCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = FeatureCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite h(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/command/FeatureCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FeatureCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FeatureCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}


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
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.local.LocalAccess;

public class ToggleableFeatureCommand
extends FeatureCommand {
    private static final long c;
    private static final String[] j;
    private static final String[] k;
    private static final Map l;
    private static final Object[] y;
    private static final String[] z;

    @CommandExecutor
    private String invoke65() {
        IFeature iFeature;
        long l;
        block2: {
            block3: {
                l = c ^ 0x1C8F0279E6ECL;
                String string = Command.string131();
                ToggleableFeatureCommand toggleableFeatureCommand = this;
                iFeature = this = toggleableFeatureCommand.getFeature();
                try {
                    if (string == null) break block2;
                    if (!(iFeature instanceof IToggleable)) break block3;
                }
                catch (class_151 class_1512) {
                    throw ToggleableFeatureCommand.d(class_1512);
                }
                IToggleable iToggleable = (IToggleable)((Object)this);
                iToggleable.toggle();
                long unused0 = 0x2A54C39E7CE35966L ^ l;
                long unused1 = 0x666AAA160EFA27E3L ^ l;
                return "Toggled " + this.getName() + " to " + iToggleable.isToggled();
            }
            iFeature = this;
        }
        long unused2 = 0x10FC2D33501E163L ^ l;
        long unused3 = 0x6718C135A3C9579L ^ l;
        return "Feature " + iFeature.getName() + " is not toggleable";
    }

    public ToggleableFeatureCommand(IFeatureConfigurable iFeature) {
        super((IFeatureConfigurable)iFeature2);
        ToggleableFeatureCommand toggleableFeatureCommand = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = toggleableFeatureCommand;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 d(class_151 class_1512) {
        return class_1512;
    }

    private static String c(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x521C;
        if (k[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])ToggleableFeatureCommand.l.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ToggleableFeatureCommand.l.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/command/ToggleableFeatureCommand", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = j[n2].getBytes("ISO-8859-1");
            ToggleableFeatureCommand.k[n2] = ToggleableFeatureCommand.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return k[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableFeatureCommand.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/command/ToggleableFeatureCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int u(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (z[n3] != null) {
            return n3;
        }
        Object object = y[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 42;
            case 1 -> 5;
            case 2 -> 16;
            case 3 -> 34;
            case 4 -> 19;
            case 5 -> 3;
            case 6 -> 30;
            case 7 -> 45;
            case 8 -> 54;
            case 9 -> 6;
            case 10 -> 40;
            case 11 -> 48;
            case 12 -> 10;
            case 13 -> 63;
            case 14 -> 2;
            case 15 -> 18;
            case 16 -> 12;
            case 17 -> 9;
            case 18 -> 29;
            case 19 -> 58;
            case 20 -> 55;
            case 21 -> 46;
            case 22 -> 38;
            case 23 -> 0;
            case 24 -> 21;
            case 25 -> 43;
            case 26 -> 62;
            case 27 -> 37;
            case 28 -> 20;
            case 29 -> 47;
            case 30 -> 56;
            case 31 -> 31;
            case 32 -> 61;
            case 33 -> 36;
            case 34 -> 1;
            case 35 -> 13;
            case 36 -> 25;
            case 37 -> 50;
            case 38 -> 14;
            case 39 -> 51;
            case 40 -> 28;
            case 41 -> 57;
            case 42 -> 17;
            case 43 -> 49;
            case 44 -> 7;
            case 45 -> 44;
            case 46 -> 52;
            case 47 -> 4;
            case 48 -> 24;
            case 49 -> 59;
            case 50 -> 53;
            case 51 -> 27;
            case 52 -> 32;
            case 53 -> 15;
            case 54 -> 26;
            case 55 -> 8;
            case 56 -> 35;
            case 57 -> 41;
            case 58 -> 22;
            case 59 -> 60;
            case 60 -> 39;
            case 61 -> 11;
            case 62 -> 33;
            default -> 23;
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
        ToggleableFeatureCommand.z[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = y;
        y[0] = "{\u000b/o_\u0019g\u0011-3E\rw\u0012f\"B\u001eqW!/Y\tf\u001f)\"H\u001f:0\u001c.J\u000bx\u001c)#A\t";
        objectArray[1] = Void.TYPE;
        ToggleableFeatureCommand.z[1] = "java/lang/Void";
        objectArray[2] = "|k$\u0002\u0012:`q&^\b.prmO\f&vw7\u0002\u0001?z7%I\u0001;fk&\u0002\u0003 ~t\"B\u0004aPv.A\u0001!w";
        objectArray[3] = "QQ8++0Z^)dV(IY -";
        objectArray[4] = "vw\u0015tL9jm\u0017(V-zn\\9Q>|+\u001b4J)kc\u00139[?7L<;S)}";
        objectArray[5] = "0i\u000be,m,s\t96y<pB(2q:u\u0018e?h65\n.?l*i\te=w2v\r%:6\u000bt\u000b,2}>y\u0000.\u0018}>o\u00199;[0v\u0001*0|";
        objectArray[6] = "98\u00137\u001d+98\u0004k\u0011$#s\u0004u\u00111$\u0002V,A";
        objectArray[7] = "\u0018\u001a[\u001dm7\u0004\u0000YAw#\u0014\u0003\u0012Ps+\u0012\u0006H\u001d~2\u001eFZV~6\u0002\u001aY\u001d|-\u001a\u0005]]{l1\r]Gj0\u0012+S^r#\u0019\f";
        objectArray[8] = "\u0012%pLO}\u000e?r\u0010Ui\u001e<9\u0001Rz\u0018yq\u0007\\|\b%rLtN\u00186c\u0017Om>8y\u0004To\b%v\u0000Qm";
        objectArray[9] = Boolean.TYPE;
        ToggleableFeatureCommand.z[9] = "java/lang/Boolean";
        objectArray[10] = "4\u0011A v\u0012?\u001ePo\u0017\u001c4\u0015T5";
        objectArray[11] = ")c+},4~|os\u0012\"\u0012\"-hh0+r4kcN.f$clw~\u007f'h\u0012";
        objectArray[12] = "s\u000ekMbJwD0\u0013\u0001I\"\u0000D\u001ahZ2\u0006gw<A*A:\u000eg_ \u0015\n";
        objectArray[13] = "Q>w+\\v\u000e7-OY}Q;u\"%#\u0006o) H$G2sO";
        objectArray[14] = "E2\u001e\u0001o\u001f\u001a;Dew\bv?\u0017\nr\u001eFXF\u001f*\t@?B\u0019l\u0016*";
        objectArray[15] = "\u0014|\u0004I=`AeFTZ\u04da-=\u001cV<eB<\u0007@8\u0019";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "7g'e\u001c'tfdg!s`g\u00193Dq\r!:#G`b !5C\u001c";
    }

    private static Class v(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ToggleableFeatureCommand.u(l, l2);
            object = y[n];
            try {
                if (!(object instanceof String)) break block2;
                ToggleableFeatureCommand.y[n] = clazz = Class.forName(z[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field k(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field l(Class clazz, String string, Class clazz2) {
        Field field = ToggleableFeatureCommand.k(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ToggleableFeatureCommand.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = ToggleableFeatureCommand.u(l, l2);
        Object object = y[n];
        if (object instanceof String) {
            String string = z[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableFeatureCommand.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableFeatureCommand.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableFeatureCommand.k(clazz3, string2, clazz2)) != null) {
                    ToggleableFeatureCommand.y[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableFeatureCommand.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableFeatureCommand.y[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableFeatureCommand.v(761213369401898L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method k(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method l(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ToggleableFeatureCommand.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ToggleableFeatureCommand.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = ToggleableFeatureCommand.u(l, l2);
        Object object = y[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = z[n];
                int n3 = string2.indexOf(8);
                clazz3 = ToggleableFeatureCommand.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableFeatureCommand.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableFeatureCommand.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableFeatureCommand.y[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableFeatureCommand.v(761213369401898L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableFeatureCommand.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableFeatureCommand.y[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableFeatureCommand.v(761213369401898L, 0L);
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

    private static MethodHandle f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f6' || c == 'y' || c == '\u00d8' || c == '\u00f8') {
                field = ToggleableFeatureCommand.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ToggleableFeatureCommand.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableFeatureCommand.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite i(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/command/ToggleableFeatureCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableFeatureCommand.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableFeatureCommand.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T f(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}


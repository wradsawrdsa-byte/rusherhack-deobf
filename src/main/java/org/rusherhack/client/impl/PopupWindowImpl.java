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
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.local.LocalAccess;

public final class PopupWindowImpl
extends PopupWindow {
    private static final long b = RusherhackImpl47.a(2214852469348455890L, 5575954687494052392L, MethodHandles.lookup().lookupClass()).a(104383227534647L);
    private static final String[] c;
    private static final String[] e;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    public PopupWindowImpl() {
        super(CommandException.$("POPUP!"), null, 150.0, 50.0);
        long l = b ^ 0x6C3DAE13411CL;
        PopupWindowImpl c_C9AB64 = this;
        long unused0 = 0xF1F3CDB9214EEE9L ^ l;
        ((SimpleView)c_C9AB64.getRootView()).setTopPadding(20.0);
        PopupWindowImpl c_C9AB642 = this;
        PopupWindowImpl c_C9AB643 = this;
        long unused1 = 0x74A7D374C46E310BL ^ l;
        c_C9AB643.addContent(new TextComponent(c_C9AB643, RenderImpl4.invoke117("<enc:5e4b9f22>")));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        k = new Object[13];
        l = new String[13];
        PopupWindowImpl.i();
        j = new HashMap(13);
        long l = b ^ 0x2E4A849FBE2CL;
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
        String string = "}c\u00b5%\u0003\u00a9@\rf\u0019\u00eb\u00cfhi~\u00ce(\u00d7\u0006\u00faZ\b\u00e6.Q\u00a0\u001b\u00e8\u00f9\u00e6\u0099,\u0016)\u009b?[\u0004\u001eD\u0093}\u00cc6\u0014\u00c7\u00e1w~\u0013\u0080\u00cd\u00ebl\u0095\u00d4^";
        int n2 = "}c\u00b5%\u0003\u00a9@\rf\u0019\u00eb\u00cfhi~\u00ce(\u00d7\u0006\u00faZ\b\u00e6.Q\u00a0\u001b\u00e8\u00f9\u00e6\u0099,\u0016)\u009b?[\u0004\u001eD\u0093}\u00cc6\u0014\u00c7\u00e1w~\u0013\u0080\u00cd\u00ebl\u0095\u00d4^".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PopupWindowImpl.d(byArray3).intern();
            if ((n4 += n3) >= n2) {
                c = stringArray;
                e = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4BDC;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/PopupWindowImpl", exception);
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
            PopupWindowImpl.e[n2] = PopupWindowImpl.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PopupWindowImpl.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindowImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (PopupWindowImpl.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 22;
            case 2 -> 36;
            case 3 -> 58;
            case 4 -> 10;
            case 5 -> 34;
            case 6 -> 41;
            case 7 -> 26;
            case 8 -> 63;
            case 9 -> 2;
            case 10 -> 32;
            case 11 -> 23;
            case 12 -> 52;
            case 13 -> 37;
            case 14 -> 6;
            case 15 -> 61;
            case 16 -> 8;
            case 17 -> 44;
            case 18 -> 3;
            case 19 -> 4;
            case 20 -> 1;
            case 21 -> 62;
            case 22 -> 49;
            case 23 -> 38;
            case 24 -> 11;
            case 25 -> 16;
            case 26 -> 33;
            case 27 -> 28;
            case 28 -> 27;
            case 29 -> 45;
            case 30 -> 60;
            case 31 -> 56;
            case 32 -> 51;
            case 33 -> 14;
            case 34 -> 53;
            case 35 -> 31;
            case 36 -> 48;
            case 37 -> 46;
            case 38 -> 0;
            case 39 -> 12;
            case 40 -> 5;
            case 41 -> 42;
            case 42 -> 54;
            case 43 -> 9;
            case 44 -> 55;
            case 45 -> 24;
            case 46 -> 7;
            case 47 -> 13;
            case 48 -> 15;
            case 49 -> 19;
            case 50 -> 43;
            case 51 -> 59;
            case 52 -> 21;
            case 53 -> 57;
            case 54 -> 29;
            case 55 -> 30;
            case 56 -> 20;
            case 57 -> 35;
            case 58 -> 47;
            case 59 -> 40;
            case 60 -> 50;
            case 61 -> 25;
            case 62 -> 39;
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
        PopupWindowImpl.l[n3] = new String(cArray);
        return n3;
    }

    private static void i() {
        Object[] objectArray = k;
        k[0] = "0-Tly\n,7V0c\u001e<4\u001d!g\u0016:1Glb\u0012/3\u001d0n\u0011;:Al\u0112";
        objectArray[1] = "\u0011\u000f\u007f^r]\u001a\u0000n\u0011\u000fE\t\u0007gX";
        objectArray[2] = "X<.\u007f~\u0003D&,#d\u0017T%g2`\u001fR =\u007fm\u0006^`/4m\u0002B<,\u007f{\u001fY*&&\"&X><![\u001fY*&&";
        objectArray[3] = "KUeg>fWOg;$rGL,* zAIvg-cM\tw bdMIf&;=RNg>bDMIf&;EMBu";
        objectArray[4] = "\u0006gC\u0003\u0014/\u001a}A_\u000e;\n~\nN\n3\f{P\u0003\u0007*\u0000;QDH-\u0000{@B\u0011t\nzJY\u00034\u001d;sD\b>\u0006bgB\b.\f{P";
        objectArray[5] = Void.TYPE;
        PopupWindowImpl.l[5] = "java/lang/Void";
        objectArray[6] = "\u0012:oB;\"\u000e m\u001e!6\u001e#&\u000f%>\u0018&|B('\u0014f}\u0005g \u0014&l\u0003>y\u000b!m\u001bg\u0004\u0014%x\u0000,\u0001\u0014-\u007f";
        objectArray[7] = Double.TYPE;
        PopupWindowImpl.l[7] = "java/lang/Double";
        objectArray[8] = "V<hB'1]3y\rF?V8}W";
        objectArray[9] = "\u0015\u0014\u0013C^\u0011\t\u001e\n1\u04c1)\u0013\u0002\u0014OGSM\u000e\u001f1C[\u0013\u000e\u0010K\u001dW\u0018p";
        objectArray[10] = "\\2|\u001e\u0013a\u0000:~N#n\b,C\u0014D};1t\f#;\b2hCMe\u0019his";
        objectArray[11] = ";\u0001}C\u0010`g\t\u007f\u0013 in\u000fSIF|o\u0005d.\u001aro\u001c~T\u0019:=S\u0018\u0012\u0018pz]jD\u0011?sc";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "axV}\u001ab'\u007f\u000fsq{0g4t\tX4w\u0004r\u0017o]&\u0007/Kg;%Yl\u0014\u0000a#\u0018kOr7*Wbq";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PopupWindowImpl.G(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                PopupWindowImpl.k[n] = clazz = Class.forName(PopupWindowImpl.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = PopupWindowImpl.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PopupWindowImpl.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = PopupWindowImpl.G(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = PopupWindowImpl.l[n];
            int n2 = string.indexOf(8);
            Class clazz = PopupWindowImpl.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PopupWindowImpl.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PopupWindowImpl.q(clazz3, string2, clazz2)) != null) {
                    PopupWindowImpl.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PopupWindowImpl.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PopupWindowImpl.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PopupWindowImpl.H(565625280597358L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = PopupWindowImpl.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PopupWindowImpl.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = PopupWindowImpl.G(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = PopupWindowImpl.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = PopupWindowImpl.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PopupWindowImpl.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PopupWindowImpl.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        PopupWindowImpl.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PopupWindowImpl.H(565625280597358L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PopupWindowImpl.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PopupWindowImpl.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PopupWindowImpl.H(565625280597358L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == '\u00d2' || c == 'f' || c == 'Q') {
                field = PopupWindowImpl.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PopupWindowImpl.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'U' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PopupWindowImpl.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindowImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PopupWindowImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PopupWindowImpl.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}


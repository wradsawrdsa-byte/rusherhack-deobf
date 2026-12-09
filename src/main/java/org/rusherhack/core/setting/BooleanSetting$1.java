/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting$SettingCommand;
import org.rusherhack.local.LocalAccess;

public final class BooleanSetting$1
extends Setting$SettingCommand<BooleanSetting> {
    private static final long a = RusherhackImpl47.a(4846164211224376856L, -9127152464868709843L, MethodHandles.lookup().lookupClass()).a(21999494468915L);
    private static final String c;
    private static final Object[] h;
    private static final String[] i;

    @CommandExecutor
    @CommandExecutor$Argument(value={"true/false"})
    private String string30(Optional<Boolean> object) {
        boolean bl;
        Object object2;
        BooleanSetting booleanSetting;
        long l;
        block4: {
            block5: {
                Object object3;
                l = a ^ 0x63C1969531B6L;
                boolean bl2 = BooleanSetting.i();
                BooleanSetting$1 booleanSetting$1 = object3;
                object3 = object;
                object = booleanSetting$1;
                try {
                    try {
                        booleanSetting = (BooleanSetting)((Setting$SettingCommand)object).setting;
                        object2 = object3;
                        bl = (Boolean)((BooleanSetting)((Setting$SettingCommand)object).setting).getValue();
                        if (!bl2) break block4;
                        if (bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw BooleanSetting$1.a(class_1512);
                    }
                    bl = (3 >> 1) != 0;
                    break block4;
                }
                catch (class_151 class_1513) {
                    throw BooleanSetting$1.a(class_1513);
                }
            }
            bl = false;
        }
        booleanSetting.setValue(((Optional)object2).orElse(bl));
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = ((BooleanSetting)((Setting$SettingCommand)object).setting).getName();
        objectArray[5 >> 2] = ((BooleanSetting)((Setting$SettingCommand)object).setting).getDisplayValue();
        return BooleanSetting$1.b("t", PlayerMessage.$(c), (Object)objectArray, (long)-4441232103392513109L, (long)l);
    }

    public BooleanSetting$1(BooleanSetting booleanSetting, AbstractCommand abstractCommand, BooleanSetting iFeature) {
        super(abstractCommand, iFeature2);
        BooleanSetting$1 booleanSetting$1 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = booleanSetting$1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[25];
        i = new String[25];
        BooleanSetting$1.c();
        long l = a ^ 0x74E999CF3306L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("S\u00f1\u00ca\u00c1\u00dc\u00fb\u00de\u00bf\u00a6(`\u00aa\u0006v\u008d\u0019".getBytes("ISO-8859-1"));
                c = BooleanSetting$1.b(byArray3).intern();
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

    private static int i(long l, long l2) {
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
            case 0 -> 12;
            case 1 -> 24;
            case 2 -> 8;
            case 3 -> 4;
            case 4 -> 5;
            case 5 -> 10;
            case 6 -> 20;
            case 7 -> 15;
            case 8 -> 34;
            case 9 -> 33;
            case 10 -> 61;
            case 11 -> 29;
            case 12 -> 44;
            case 13 -> 58;
            case 14 -> 50;
            case 15 -> 31;
            case 16 -> 21;
            case 17 -> 43;
            case 18 -> 45;
            case 19 -> 32;
            case 20 -> 2;
            case 21 -> 51;
            case 22 -> 27;
            case 23 -> 7;
            case 24 -> 48;
            case 25 -> 25;
            case 26 -> 22;
            case 27 -> 6;
            case 28 -> 11;
            case 29 -> 60;
            case 30 -> 54;
            case 31 -> 14;
            case 32 -> 37;
            case 33 -> 59;
            case 34 -> 46;
            case 35 -> 35;
            case 36 -> 49;
            case 37 -> 62;
            case 38 -> 52;
            case 39 -> 63;
            case 40 -> 23;
            case 41 -> 40;
            case 42 -> 17;
            case 43 -> 1;
            case 44 -> 47;
            case 45 -> 39;
            case 46 -> 0;
            case 47 -> 57;
            case 48 -> 42;
            case 49 -> 18;
            case 50 -> 41;
            case 51 -> 26;
            case 52 -> 53;
            case 53 -> 56;
            case 54 -> 36;
            case 55 -> 55;
            case 56 -> 28;
            case 57 -> 19;
            case 58 -> 3;
            case 59 -> 38;
            case 60 -> 16;
            case 61 -> 13;
            case 62 -> 9;
            default -> 30;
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
        BooleanSetting$1.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = h;
        h[0] = "Vg5Q\u0013mJ}7\r\tyZ~|\u001c\u000ej\\;!\u001a\u0015lP{5Q#wVy7\u001e\u000fK\\a&\u0016\u000f\u007f\u001d$";
        objectArray[1] = "ojMLAEojZ\u0010MJu!Z\u000eM_rP\bW\u001d";
        objectArray[2] = "F\u0005\u007fYlbZ\u001f}\u0005vvJ\u001c6\u0014qeLYk\u0012jc@\u0019\u007fYMr]\u0003q\u0019y";
        objectArray[3] = ")E \u0016_J\"J1Y>D)A5\u0003";
        objectArray[4] = Void.TYPE;
        BooleanSetting$1.i[4] = "java/lang/Void";
        objectArray[5] = "p\u0014<I/yl\u000e>\u00155m|\ru\u00042~zH(\u0002)xv\b<I\u000eik\u00122\t:(L\u0003/\u00134bx%4\n0mq\u0002";
        objectArray[6] = "\f\u0017z+Oh\u0010\rxwU|\u0000\u000e3fRo\u0006Kn`Ii\n\u000bz+\u007fr\f\txdSN\u0006\u0011ilSz";
        objectArray[7] = " -\u001d99~+\"\fvDf8%\u0005?";
        objectArray[8] = "+C4\t3@5K.FRE5K-\u0006|Y";
        objectArray[9] = "`Sl\u0011\u007fFk\\}^\u0013Ee^\u007f\u0011?";
        objectArray[10] = Boolean.TYPE;
        BooleanSetting$1.i[10] = "java/lang/Boolean";
        objectArray[11] = "F/c\u0016:\u0013Z5aJ \u0007J6*[$\u000fL3p\u0016)\u0016@sqL!\nZskZ\"\u0003J)w\u0016\u0018\nH$aJ\u0005\u0003Z.e_-";
        objectArray[12] = "T\"#\u0010\u000e_!\u0002(\u001f\u001f\u0010@\f#\u0014\u001bJ4";
        objectArray[13] = "X:\n(t^\u0006)\u0013+\u0006\u0000djC0=\\U:\u0002lma";
        objectArray[14] = "Ex\u0019]+vAx\u0017PU\u007f\u001c`CZ<s%nCJ8\u0015D<G\fh$\u0014}\u001b\\U";
        objectArray[15] = "J}Qw=;J:\u0001\u0015d\u0001\u0012}\u001anpqH!Z\u007f\r8\u00149\u001ah}bHy\u000b\u0015";
        objectArray[16] = "B>\u0016+\t\u001cEt\u001e$c\u0002\u0015x'2\u0007\u0004\u0015\u0004C4\f\u0003\u0006z\u001b2\f\bx?G!\u0013\u0018Ej\u000bk\u0000y";
        objectArray[17] = "8\u0019\u0011\u0019^\\~W\u0003\u001f,Un\u0014\u0007\u0003JA\u0003RA\r\\DfU\u000b\u0005S";
        objectArray[18] = "[\u0000wL/\u0004\u0005\u0013nO]T\n\u0013IU&C\u0003\u0006tj4_\u001a\u0002\u0005\t?\n\u0003\u0011tE \u0001Wo";
        objectArray[19] = "\u0005VW:4_VU\fd\nYBbUzg>\u0002@^{t@ZF^p\n\u0004W@K\u007ft\\Q@@\u0001";
        objectArray[20] = "|\u0017]V\u000fE{]UYeO+QlO\u0001]+-\bI\nZ8SPO\nQF";
        objectArray[21] = "<z\"@)F8z,MW[kaaG\u0010K\u0002:'Jl\u00183jf\u0016<%<z\"@)F8z,MW";
        objectArray[22] = "\u0000\bm|5\u007f\u0007Bes_uWNDe:w:\u000f`=;dKC\u007f6o\u001a";
        objectArray[23] = "t>>sZE8!5'$Z.&j~X4t>>sZE8!5'$\u0004+2i+FYu=7\u0017\u0019Vx8qfUIsl\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "*?N>!\u0013\"b\u0004.^[\u001a?Wn:\tksHenw'`\u0004; \u0006k\u007f\u000fo^";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BooleanSetting$1.i(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                BooleanSetting$1.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = BooleanSetting$1.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BooleanSetting$1.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = BooleanSetting$1.i(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanSetting$1.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanSetting$1.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanSetting$1.e(clazz3, string2, clazz2)) != null) {
                    BooleanSetting$1.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanSetting$1.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanSetting$1.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanSetting$1.j(249572199024322L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = BooleanSetting$1.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BooleanSetting$1.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = BooleanSetting$1.i(l, l2);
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
                clazz3 = BooleanSetting$1.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanSetting$1.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanSetting$1.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanSetting$1.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanSetting$1.j(249572199024322L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanSetting$1.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanSetting$1.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanSetting$1.j(249572199024322L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == 'J' || c == '\u00f0' || c == '\u00eb') {
                field = BooleanSetting$1.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BooleanSetting$1.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 't' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BooleanSetting$1.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/BooleanSetting$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanSetting$1.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}


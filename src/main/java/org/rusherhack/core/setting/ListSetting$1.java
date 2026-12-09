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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting$SettingCommand;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$1
extends Setting$SettingCommand<ListSetting<T>> {
    public final /* synthetic */ ListSetting this$0;
    private static final long a = RusherhackImpl47.a(3358708133052732645L, -8585184441218395480L, MethodHandles.lookup().lookupClass()).a(36212922130350L);
    private static final String c;
    private static final Object[] h;
    private static final String[] i;

    @CommandExecutor
    @CommandExecutor$Argument(value={"true/false"})
    private String invoke71(Optional<Boolean> object) {
        boolean bl;
        ListSetting listSetting;
        long l;
        block4: {
            block5: {
                Object object2;
                l = a ^ 0x602F6AA5621EL;
                boolean bl2 = BooleanSetting.field331();
                ListSetting$1 listSetting$1 = object2;
                object2 = object;
                object = listSetting$1;
                try {
                    try {
                        Object object3 = object;
                        listSetting = ((ListSetting$1)object3).this$0;
                        bl = ((ListSetting$1)object3).this$0.isToggled();
                        if (bl2) break block4;
                        if (bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ListSetting$1.a(class_1512);
                    }
                    bl = (2 ^ 3) != 0;
                    break block4;
                }
                catch (class_151 class_1513) {
                    throw ListSetting$1.a(class_1513);
                }
            }
            bl = false;
        }
        listSetting.setToggled(bl);
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = ((ListSetting)((Setting$SettingCommand)object).setting).getName();
        objectArray[3 >> 1] = ((ListSetting)((Setting$SettingCommand)object).setting).getDisplayValue();
        return ListSetting$1.b("M", Timer.$(c), (Object)objectArray, (long)-607485311318203936L, (long)l);
    }

    public ListSetting$1(ListSetting listSetting, AbstractCommand abstractCommand, ListSetting iFeature) {
        super(abstractCommand, iFeature2);
        ListSetting$1 listSetting$1 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = listSetting$1;
        ((ListSetting$1)iFeature).this$0 = listSetting;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[22];
        i = new String[22];
        ListSetting$1.c();
        long l = a ^ 0x277E929F1DE0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u008c=xg]\u0002\u00be\u0084\u001f\u0099\u00f6\u00b6%\u0086\u00e3\u00f0".getBytes("ISO-8859-1"));
                c = ListSetting$1.b(byArray3).intern();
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
            case 0 -> 32;
            case 1 -> 3;
            case 2 -> 13;
            case 3 -> 57;
            case 4 -> 60;
            case 5 -> 5;
            case 6 -> 0;
            case 7 -> 31;
            case 8 -> 33;
            case 9 -> 58;
            case 10 -> 26;
            case 11 -> 50;
            case 12 -> 44;
            case 13 -> 30;
            case 14 -> 23;
            case 15 -> 1;
            case 16 -> 2;
            case 17 -> 41;
            case 18 -> 46;
            case 19 -> 53;
            case 20 -> 36;
            case 21 -> 16;
            case 22 -> 22;
            case 23 -> 54;
            case 24 -> 63;
            case 25 -> 21;
            case 26 -> 8;
            case 27 -> 7;
            case 28 -> 6;
            case 29 -> 20;
            case 30 -> 27;
            case 31 -> 43;
            case 32 -> 10;
            case 33 -> 55;
            case 34 -> 25;
            case 35 -> 15;
            case 36 -> 24;
            case 37 -> 61;
            case 38 -> 42;
            case 39 -> 17;
            case 40 -> 49;
            case 41 -> 11;
            case 42 -> 38;
            case 43 -> 19;
            case 44 -> 29;
            case 45 -> 34;
            case 46 -> 35;
            case 47 -> 14;
            case 48 -> 39;
            case 49 -> 9;
            case 50 -> 40;
            case 51 -> 48;
            case 52 -> 18;
            case 53 -> 62;
            case 54 -> 12;
            case 55 -> 47;
            case 56 -> 45;
            case 57 -> 51;
            case 58 -> 4;
            case 59 -> 52;
            case 60 -> 37;
            case 61 -> 28;
            case 62 -> 59;
            default -> 56;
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
        ListSetting$1.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = h;
        h[0] = "7T\u001e/5\u0018+N\u001cs/\f;MWb(\u001f=\b\nd3\u00191H\u001e/\u000b\u0004+R*d3\u00191H\u001e";
        objectArray[1] = Boolean.TYPE;
        ListSetting$1.i[1] = "java/lang/Boolean";
        objectArray[2] = "k\u0004\u0011Wegw\u001e\u0013\u000b\u007fsg\u001dX\u001ax`aX\u0005\u001ccfm\u0018\u0011W[{w\u0002%\u001ccfm\u0018\u0011]&";
        objectArray[3] = "59\u0003>@\u0016)#\u0001bZ\u00029 Js]\u0011?e\u0017uF\u00173%\u0003>a\u0006.?\r~UG\t.\u0010d[\r=\b\u000b}_\u00024/";
        objectArray[4] = "FSE('SZIGt=GJJ\fe:TL\u000fQc!R@OE(\u0006C]UKh2";
        objectArray[5] = "\u001cC;~-S\u0017L*1PK\u0004K#x";
        objectArray[6] = Void.TYPE;
        ListSetting$1.i[6] = "java/lang/Void";
        objectArray[7] = "Aq[{S1AqL'_>[:L9_+\\K\u001e`\u000f";
        objectArray[8] = "\u0013m&lI{\u000fw$0So\u001fto!T|\u001912'Oz\u0015q&lya\u0013s$#U]\u0019k5+Ui";
        objectArray[9] = "wI\u0019e\u0013(\u0002i\u0012j\u0002gcg\u0019a\u0006=\u0017";
        objectArray[10] = "\t_b*M0\u0015E`vW$\u0005F+gP7\u0003\u0003ppV)\u0015\u0003QmR \u0014";
        objectArray[11] = "\tX\u0001+ A\u0002W\u0010dAO\t\\\u0014>";
        objectArray[12] = "jyS*dAzrCRpNyWZ=dGhg=k0H;tZclJ{\u000b\u0001;kAanT;{\u001e\u0005";
        objectArray[13] = "7KF`/Ns\u001d_~K\u0019\u000e\u0010Tm+J7M\u0007j p3DAqqIn\u0017FzK";
        objectArray[14] = "\u0004y\u0015 c7\u0014r\u0005Xm.7l\u00147h8\u0007\u000bBcgk\u0014lJ?e+k";
        objectArray[15] = "\u0019?Rv\u0004\u001f]iKh`]@8R+X!O+G\u007f\u000fC_ W";
        objectArray[16] = "\u0013\u0011K?+\\@\u000f\u000e+IZD\u000b\f1/N)LHl2]\u0014\r\u001a)+";
        objectArray[17] = "RZyY\u0000R\t@xNd\u0295o\u001e9UZV\b\u0016eW\u001a)";
        objectArray[18] = "\u0001giARC@5,X.\u0011W#\u0013SK\u0013:d)GC\u0002\u0005.nX_~";
        objectArray[19] = "S\u0007'L\u000b\u007f\u0019@8Pw.\u000f\u0001?H\u000b@S\u0007'L\u000b\u007f\u0019@8Pw~\u0012\u0007d@\u0015zYF0!L<\u0015\u0016&\u001e\u0006{\n\nZ";
        objectArray[20] = "\u0018\u001agIY\u001c\b\u0011w1Y\u0013\u000b$hJN\u001a\u001e\u0019WXR\u0003\u001ah2MK\u0013\u000bWx\nT\u000fw";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "E\u001c^GUZA\u0011\u0019X2\nz\u001a\u001d]_ZEPZBC&A]\u001cMN\u0019\u000b\u001a\u0003Q2";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListSetting$1.i(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                ListSetting$1.h[n] = clazz = Class.forName(i[n]);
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
        Field field = ListSetting$1.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListSetting$1.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ListSetting$1.i(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSetting$1.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSetting$1.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSetting$1.e(clazz3, string2, clazz2)) != null) {
                    ListSetting$1.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSetting$1.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSetting$1.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSetting$1.j(823254323274081L, 0L);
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
        Method method = ListSetting$1.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListSetting$1.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ListSetting$1.i(l, l2);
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
                clazz3 = ListSetting$1.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSetting$1.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSetting$1.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSetting$1.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSetting$1.j(823254323274081L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSetting$1.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSetting$1.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSetting$1.j(823254323274081L, 0L);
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
            if (c == '\u00c9' || c == '\u00ed' || c == 'p' || c == 'j') {
                field = ListSetting$1.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListSetting$1.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'N' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListSetting$1.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListSetting$1.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


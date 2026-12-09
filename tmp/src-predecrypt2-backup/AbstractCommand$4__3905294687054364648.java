/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Objects;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1792;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ItemListSetting$4;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AbstractCommand$4
extends AbstractCommand {
    public final /* synthetic */ ItemListSetting$4 method31;
    private static final long a = RusherhackImpl47.a(-5279569278660439651L, 405174093313440349L, MethodHandles.lookup().lookupClass()).a(151414375071761L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    @CommandExecutor
    @CommandExecutor$Argument(value={"item", "color"})
    public String decrypt9(ItemReference object, Optional<Color> optional) {
        int n;
        long l = a ^ 0x73C69A9C8A9EL;
        AbstractCommand$4 c_505E56 = this;
        ItemReference itemReference = object;
        object = itemReference.description();
        class_1792[] class_1792Array = itemReference.items();
        int n2 = class_1792Array.length;
        int n3 = n = 5 >> 3;
        while (n3 < n2) {
            class_1792 class_17922 = class_1792Array[n];
            Optional<Integer> optional2 = optional.map(Color::getRGB);
            ColorSetting colorSetting = c_505E56.method31.k.field569;
            Objects.requireNonNull(colorSetting);
            int n4 = optional2.orElseGet(colorSetting::getValueRGB);
            AbstractCommand$4.a("\u00e8", (Object)c_505E56.method31, (Object)class_17922, (int)n4, (long)8726371580963688271L, (long)l);
            n3 = ++n;
        }
        Object[] objectArray = new Object[2];
        objectArray[5 >> 3] = object;
        objectArray[4 ^ 5] = c_505E56.method31.getDisplayString();
        return AbstractCommand$4.a("P", Timer.$(b), (Object)objectArray, (long)8726226131200927575L, (long)l);
    }

    public AbstractCommand$4(ItemListSetting$4 c_FBA8B8, AbstractCommand abstractCommand, String string, String object) {
        AbstractCommand$4 c_505E56 = object2;
        Object object2 = object;
        object = c_505E56;
        ((AbstractCommand$4)object).method31 = c_FBA8B8;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[32];
        d = new String[32];
        AbstractCommand$4.a();
        long l = a ^ 0x361C3C002E0AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00ae\u00a1\u008aq\u001d\u00b4\u00c3\u0017\u00a1\u00ff\u0093\u00b9!\u0091XW\u007f;`W;\u00b7\u0085~\u00b1a\u00e60\u00deJ\u00afc".getBytes("ISO-8859-1"));
                b = AbstractCommand$4.b(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 32;
            case 1 -> 34;
            case 2 -> 62;
            case 3 -> 10;
            case 4 -> 7;
            case 5 -> 9;
            case 6 -> 20;
            case 7 -> 51;
            case 8 -> 13;
            case 9 -> 29;
            case 10 -> 30;
            case 11 -> 24;
            case 12 -> 54;
            case 13 -> 53;
            case 14 -> 63;
            case 15 -> 2;
            case 16 -> 33;
            case 17 -> 39;
            case 18 -> 23;
            case 19 -> 49;
            case 20 -> 50;
            case 21 -> 25;
            case 22 -> 46;
            case 23 -> 11;
            case 24 -> 1;
            case 25 -> 31;
            case 26 -> 38;
            case 27 -> 21;
            case 28 -> 59;
            case 29 -> 8;
            case 30 -> 47;
            case 31 -> 6;
            case 32 -> 58;
            case 33 -> 55;
            case 34 -> 27;
            case 35 -> 5;
            case 36 -> 45;
            case 37 -> 15;
            case 38 -> 56;
            case 39 -> 43;
            case 40 -> 28;
            case 41 -> 61;
            case 42 -> 41;
            case 43 -> 35;
            case 44 -> 14;
            case 45 -> 4;
            case 46 -> 42;
            case 47 -> 26;
            case 48 -> 22;
            case 49 -> 37;
            case 50 -> 17;
            case 51 -> 16;
            case 52 -> 60;
            case 53 -> 40;
            case 54 -> 18;
            case 55 -> 0;
            case 56 -> 44;
            case 57 -> 48;
            case 58 -> 3;
            case 59 -> 36;
            case 60 -> 12;
            case 61 -> 19;
            case 62 -> 57;
            default -> 52;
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
        AbstractCommand$4.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "Q\bJ\u001e{[O\u0000PQ\u001a^O\u0000S\u00114B";
        objectArray[1] = "Y\f,SZcG\u00046\u001c\u0012c]\u000e.[\u001bx\u001d>/B\u0004zZ\b(";
        objectArray[2] = "&MrA\\?-Bc\u000e=1&IgT";
        objectArray[3] = "\u0007\u0015F\t:'\u0019\u001d\\F[0\u0007\u0011S\u001cg";
        objectArray[4] = "V2YK\u0011:J([\u0017\u000b.Z+\u0010\u0006\u000f&\\.JK\n\"I,\u0010\u02c2";
        objectArray[5] = "'\r\u001b7_\t'\r\fkS\u0006=F\fuS\u0013:7^.\u000bR";
        objectArray[6] = Integer.TYPE;
        AbstractCommand$4.d[6] = "java/lang/Integer";
        objectArray[7] = Void.TYPE;
        AbstractCommand$4.d[7] = "java/lang/Void";
        objectArray[8] = "vS!\u0017Q\u001ajI#KK\u000ezJhZO\u0006|O2\u0017B\u001fp\u000f \\B\u001blS#\u0017@\u0000tL'WGAxS!\u0017j\u001b|L\u0014\\E\nkD(ZF";
        objectArray[9] = "b}3HxHTX3Ho\u0014XW)\u0003o\nXB.r=Q\u0000\u0003f";
        objectArray[10] = "\\Km2r\u001bWD|}\u0015\u0019BO|6.";
        objectArray[11] = "I\"\u0001#YNW*\u001bl\u0011NM \u0003+\u0018U\r\u0005\u0002,\u0014OJ,\u0019";
        objectArray[12] = "bt&A\u0010!~n$\u001d\n5nmo\f\u000e=hh5A\u000b9}jo\u031f";
        objectArray[13] = "S$\u0002\u0000[zO>\u0000\\An_=KMEfY8\u0011\u0000H\u007fUx\u0016K]{U8\u0002\u0000j`P9\u0017}L{H?\u000bI";
        objectArray[14] = "e.\u0007BE4n!\u0016\r8,}&\u001fD";
        objectArray[15] = "gk\r\u00116\u001a\u0012K\u0006\u001e'UsE\r\u0015#\u000f\u0007";
        objectArray[16] = "\u0004:V\tf\u0002\u0018 TU|\u0016\b#\u001fDx\u001e\u000e&E\t}\u001a\u001b$\u001f\u02a2";
        objectArray[17] = "JS\u0002#`\u001fVI\u0000\u007fz\u000bFJKn}\u0018@\u000f\u0016hf\u001eLO\u0002#^\u0003VU6hf\u001eLO\u0002";
        objectArray[18] = "J\f\u0014Q^tV\u0016\u0016\rD`F\u0015]\u001cCs@P\u0006\u000bEmVP'\u0016AdW";
        objectArray[19] = "\"me2\u0015o:unLIp\tcu!ag8\u00077w\\0?u4v\u0016nD>q!\u001ei)`2.G\n";
        objectArray[20] = "N\u001eIR\u0010eEBI\u0014km\u0019V\r\b\u0011z2H\u0016/\u0016s\u0010/I\u0016\u0006'\u0017B\u0017U\t~t\u0016\u000f\u0004[t\u0019HL\u000b\u0002\u0017";
        objectArray[21] = "\"eDT>AitJ\u001e]\u0257\u0018%]\u000b1\u0000w\u007f]\u001f,1$sZ^3VjbYY]\f&#_\ng\u0001d`Sd";
        objectArray[22] = "}{iC\u000f\u0007)|nKh\u0001<il[h^<g0L\u0006Zz9p ";
        objectArray[23] = "~\u001d%b6?$\u00170~Z '\u0002\u0015w><,~ws:{/\u00199b9|A";
        objectArray[24] = "\u0013\u001drN^N\u000b\u0005y0\u0000B\rw&L\u001e\u001a\u0015\f{\b\u0000Uu\u0011s[\u001b\u0010\u0010\tkPe";
        objectArray[25] = "e\u0017hK9>e\u0002k\u0010B\u04b6UJ<\u0013!5>Dz\u0016|";
        objectArray[26] = "\u001eCwOR'JDpG5,NG|VT8_]pJ5q\\\u0002kM\n{SYk,";
        objectArray[27] = "\u0015Y\u001b@E\u000f\u001fV@@$^C\\@UX0\u0015Y\u001b@E\u000f\u001fV@@$YVK\u001d\f\u0015I\u0019V\\<\u0015O\u001aZD\u0003\u001f@AZ%";
        objectArray[28] = "p\u0016\u00196\u001cE~\u0005\u0012= \u0253\u001aA\u000e:\u0010Ij\n\u001f4Z";
        objectArray[29] = "kiM)OU~lN*%@m-e)^Wd8X\u0013YUa7FH\u0014P>-Hw\u001e_e-)";
        objectArray[30] = "L \u001a\u0001#f\u00071\u0014K@uvk\b^!m\fk\u001d]z";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "5\b0\u0019\u00019d\u0006~\u001cm\u007f^Z1Y\u00112aP>\u0002\u0011So\u0014p\u001b\fle\u001b+\u001bm";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AbstractCommand$4.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                AbstractCommand$4.c[n] = clazz = Class.forName(d[n]);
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
        Field field = AbstractCommand$4.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AbstractCommand$4.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = AbstractCommand$4.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = AbstractCommand$4.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AbstractCommand$4.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AbstractCommand$4.a(clazz3, string2, clazz2)) != null) {
                    AbstractCommand$4.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AbstractCommand$4.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AbstractCommand$4.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AbstractCommand$4.b(192951220226806L, 0L);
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
        Method method = AbstractCommand$4.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AbstractCommand$4.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = AbstractCommand$4.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = AbstractCommand$4.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AbstractCommand$4.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AbstractCommand$4.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        AbstractCommand$4.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AbstractCommand$4.b(192951220226806L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AbstractCommand$4.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AbstractCommand$4.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AbstractCommand$4.b(192951220226806L, 0L);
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
            if (c == '\u00f1' || c == 'L' || c == 'E' || c == '\u00f5') {
                field = AbstractCommand$4.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'E' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AbstractCommand$4.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AbstractCommand$4.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AbstractCommand$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AbstractCommand$4.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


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
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class OptionSetting<T>
extends Setting<T> {
    public final ArrayList<T> options;
    private static final long b = RusherhackImpl47.a(-5568458851768574448L, 5176953897248703099L, MethodHandles.lookup().lookupClass()).a(152617278202762L);
    private static final Object[] j = new Object[30];
    private static final String[] k = new String[30];

    public OptionSetting(String string, T t, T ... TArray) {
        super(string, "", t, TArray3);
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
    }

    public OptionSetting(String string, String string2, T object, T ... TArray) {
        super(string, string2, (OptionSetting)optionSetting2);
        long l = b ^ 0xA09D903D76L;
        OptionSetting optionSetting = optionSetting2;
        OptionSetting<T> optionSetting2 = object;
        object = optionSetting;
        Object object2 = object;
        ((OptionSetting)object2).options = new ArrayList();
        if (optionSetting2 != null) {
            ((OptionSetting)object).options.add(optionSetting2);
        }
        ((OptionSetting)object).options.addAll((Collection)((Object)OptionSetting.c("\u00cd", TArray, (long)2477541608552407818L, (long)l)));
    }

    @Override
    public OptionSetting<T> onChange(Runnable object) {
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        return (OptionSetting)super.onChange((Runnable)object2);
    }

    public void sort(Comparator<T> object) {
        long l = b ^ 0x1D89C1E4530AL;
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        ((OptionSetting)object).options.sort((Comparator)object2);
    }

    @Override
    public OptionSetting<T> setVisibility(BooleanSupplier object) {
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        return (OptionSetting)super.setVisibility((BooleanSupplier)object2);
    }

    @Override
    public OptionSetting<T> onChange(Consumer<T> object) {
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        return (OptionSetting)super.onChange(object2);
    }

    @Override
    public OptionSetting<T> setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        OptionSetting optionSetting = this;
        return (OptionSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public OptionSetting<T> setDescription(String object) {
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        return (OptionSetting)super.setDescription((String)object2);
    }

    public OptionSetting<T> addOption(T object) {
        Object object2;
        block4: {
            block5: {
                long l = b ^ 0x1BFF345E6C65L;
                boolean bl = BooleanSetting.i();
                OptionSetting optionSetting = optionSetting2;
                OptionSetting<T> optionSetting2 = object;
                object = optionSetting;
                try {
                    try {
                        object2 = object;
                        if (!bl) break block4;
                        if (!((OptionSetting)object2).options.contains(optionSetting2)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw OptionSetting.a(class_1512);
                    }
                    return object;
                }
                catch (class_151 class_1513) {
                    throw OptionSetting.a(class_1513);
                }
            }
            Object object3 = object;
            object2 = object3;
            ((OptionSetting)object3).options.add(optionSetting2);
        }
        return object2;
    }

    @Override
    public OptionSetting<T> setHidden(boolean bl) {
        boolean bl2 = bl;
        OptionSetting optionSetting = this;
        return (OptionSetting)super.setHidden(bl2);
    }

    public ArrayList<T> getOptions() {
        long l = b ^ 0x39A2FD0EBDE6L;
        return this.options;
    }

    static {
        OptionSetting.a();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 3;
            case 2 -> 57;
            case 3 -> 37;
            case 4 -> 8;
            case 5 -> 41;
            case 6 -> 32;
            case 7 -> 47;
            case 8 -> 38;
            case 9 -> 45;
            case 10 -> 9;
            case 11 -> 29;
            case 12 -> 61;
            case 13 -> 62;
            case 14 -> 2;
            case 15 -> 26;
            case 16 -> 20;
            case 17 -> 40;
            case 18 -> 0;
            case 19 -> 52;
            case 20 -> 24;
            case 21 -> 35;
            case 22 -> 5;
            case 23 -> 14;
            case 24 -> 15;
            case 25 -> 46;
            case 26 -> 23;
            case 27 -> 51;
            case 28 -> 49;
            case 29 -> 22;
            case 30 -> 63;
            case 31 -> 33;
            case 32 -> 31;
            case 33 -> 60;
            case 34 -> 34;
            case 35 -> 18;
            case 36 -> 48;
            case 37 -> 1;
            case 38 -> 10;
            case 39 -> 50;
            case 40 -> 59;
            case 41 -> 44;
            case 42 -> 54;
            case 43 -> 55;
            case 44 -> 53;
            case 45 -> 19;
            case 46 -> 16;
            case 47 -> 17;
            case 48 -> 21;
            case 49 -> 30;
            case 50 -> 56;
            case 51 -> 36;
            case 52 -> 11;
            case 53 -> 27;
            case 54 -> 39;
            case 55 -> 7;
            case 56 -> 43;
            case 57 -> 6;
            case 58 -> 13;
            case 59 -> 4;
            case 60 -> 25;
            case 61 -> 28;
            case 62 -> 58;
            default -> 42;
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
        OptionSetting.k[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = j;
        j[0] = "^\u0010LZ:vB\nN\u0006 bR\t\u0005\u0017'qTLX\u0011<wX\fLZ\u0007sE\u000bD\u001a\u001bfE\u0016B\u001a/";
        objectArray[1] = Boolean.TYPE;
        OptionSetting.k[1] = "java/lang/Boolean";
        objectArray[2] = "]Du\u000e%\u0011CLoAm\u0011YFw\u0006d\n\u0019gl\u0000g\u0001VKP\u001a{\u0014[Lf\u001d";
        objectArray[3] = ",y)v{\u001f2q39\u0014\u00184y&[<\u00192";
        objectArray[4] = "\u0015<V8X\u0004\u000b4Lw5\u001e\u0012-A+\u0017\u0005\u0010/";
        objectArray[5] = Void.TYPE;
        OptionSetting.k[5] = "java/lang/Void";
        objectArray[6] = "g\r'H\u0013@y\u0005=\u0007[@c\u000f%@R[#/>GN@`\t#";
        objectArray[7] = "iTT*fnb[Ee\u001bvq\\L,";
        objectArray[8] = "{@\u0019\u00114\npO\b^U\u0004{D\f\u0004";
        objectArray[9] = "J Sk\u001b\u0000V:Q7\u0001\u0014F9\u001a&\u0006\u0007@|G \u001d\u0001L<Sk+\u001aJ>Q$\u0007&@&@,\u0007\u0012";
        objectArray[10] = "3gXLbx3gO\u0010nw),O\u000enb.]\u001dW>";
        objectArray[11] = "\n\u001cO\fal\u0014\u0014UC\fv\f\u0011\\\u000e;p\u000f\u0013";
        objectArray[12] = "Io:;U=Wg t::Qo5)";
        objectArray[13] = "3\u001c;;\frF<04\u001d='2;?\u0019gS";
        objectArray[14] = "\u000bw\u001aYU\u001f\u0015\u007f\u0000\u00167\u0003\u0012b";
        objectArray[15] = ": i*0`1/xeLy>/~)ri";
        objectArray[16] = "\fs!\u0013AB\u0011)ckC\u0012\u0011\u0004>\u0010S\u0005\f0/\n_\u0019mu3U^\u0012\u0014)b[S\u007f\fs!\u0013AB\u0011)ck";
        objectArray[17] = "\u0005j\u001faq>Eg\u0002mN9Sfd3?;Uw\tc<!E\n]>7oEh[m+i?";
        objectArray[18] = "b'h9N?\"*u5q:?!o?\u00107#G.'\u001a;%*~$\u0000+X~#/N+:xp3HQ";
        objectArray[19] = "Sn\\C]1N4\u001e;_aN\u0015OWHaTU\u0017\u000b]3H7\u0011XA524\u0015I\\u\u000f)O\u000b$";
        objectArray[20] = "X-I-n\bEw\u000bUlXEM[2jQUMV/v\\]wI8\u0017\f\to\u0004/u\nZs\u0002Uv\u000eKnBhkT\t\u0016";
        objectArray[21] = "Xl3\u001a\n[\u0018a.\u00165\\\u000e`\u0001\u0011Q5R<u\fP\t\fbpH5\fRuw\u000fW\n\u0001iqu";
        objectArray[22] = "O\u0013]$>PG\u0019\u001b2X]\u00048B%$4NBB>bH@\u001aX4X\u0005\r\u0002H,!TA\u0001X^";
        objectArray[23] = "\u0007S\u0007jS<\u001a\tE\u0012Ql\u001a6\u0014iKk\u0007\f\u0014n[\u0001_\u0018\u0005)\u0012xV\u0017\u0018b*`]\u001a\rk\u0017}\u0007Xu";
        objectArray[24] = "\u0016\u0006e6Mc\u0019\u0005q<$}(@,(\u001bfJF\u007f4\u001d\u001c";
        objectArray[25] = "\rjT;\u0004L\u00100\u0016C\u001a\u0017'1O%\u0012\u001cl8]\u007f\u0000\t\\,G.\u0003q\rjT;\u0004L\u00100\u0016C";
        objectArray[26] = "6XA\u000b!;+\u0002\u0003s1\u0006h\n\f\u001d86;\u001aM\u001cX9>\\]\u0013hj.\u001d\\s";
        objectArray[27] = "\u0007H\u0010a\r\"\u001a\u0012R\u0019\u0013g\u001a\u0012\u0005\u007f\u000f\u001f\\\u0013\u0019vKq\u001c\u001e\u0004z";
        objectArray[28] = "d\u0017K<t\u001fyM\tDjDNLP\"bO\u0005\u0010P=2PcSWy\u007f\"d\u0017K<t\u001fyM\tD";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "R\u000e-ZMo\u0012\u00030Vrz\u000f\u0014*5I0Y\u001e1\\\u0002:\u0006TV\u000e\njU\u001e-E\n~\u0018n";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = OptionSetting.a(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                OptionSetting.j[n] = clazz = Class.forName(k[n]);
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
        Field field = OptionSetting.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = OptionSetting.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = OptionSetting.a(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = OptionSetting.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = OptionSetting.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = OptionSetting.a(clazz3, string2, clazz2)) != null) {
                    OptionSetting.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = OptionSetting.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        OptionSetting.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = OptionSetting.b(604683672970131L, 0L);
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
        Method method = OptionSetting.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = OptionSetting.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = OptionSetting.a(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = OptionSetting.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = OptionSetting.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = OptionSetting.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        OptionSetting.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = OptionSetting.b(604683672970131L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = OptionSetting.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        OptionSetting.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = OptionSetting.b(604683672970131L, 0L);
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
            if (c == '\u00f8' || c == '\u00e9' || c == '\u00f2' || c == '\u00f6') {
                field = OptionSetting.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = OptionSetting.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = OptionSetting.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/OptionSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(OptionSetting.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


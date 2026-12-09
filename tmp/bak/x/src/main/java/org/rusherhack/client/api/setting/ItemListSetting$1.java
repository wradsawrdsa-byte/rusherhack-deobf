/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class ItemListSetting$1
extends AbstractCommand {
    public final /* synthetic */ ItemListSetting this$0;
    private static final long a = RusherhackImpl47.a(1734717449170023462L, -3238280924202793781L, MethodHandles.lookup().lookupClass()).a(48572453252572L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    public ItemListSetting$1(ItemListSetting itemListSetting, AbstractCommand abstractCommand, String string, String object) {
        ItemListSetting$1 itemListSetting$1 = object2;
        Object object2 = object;
        object = itemListSetting$1;
        ((ItemListSetting$1)object).this$0 = itemListSetting;
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"item"})
    public String add(ItemReference itemReference) {
        long l = a ^ 0x6D25D48D174FL;
        ItemListSetting$1 itemListSetting$1 = string;
        String string = itemReference.description();
        ItemListSetting$1.a("\u00f8", (Object)itemListSetting$1.this$0, (Object)itemReference.items(), (long)-7784122850557210128L, (long)l);
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = string;
        objectArray[4 ^ 5] = itemListSetting$1.this$0.getDisplayString();
        return ItemListSetting$1.a("\u00e4", WindowViewHandlerBase.$(b), (Object)objectArray, (long)-7784018260956444581L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[18];
        d = new String[18];
        ItemListSetting$1.a();
        long l = a ^ 0x52F220246D1AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00ba#\u00a8\u00b6`\u008b\u00ddgt\u0094N\u00b8\u00b9hb\u00ce\u00db\u00a9};\b\u00aaZF&\u00c7uQl3\u00117".getBytes("ISO-8859-1"));
                b = ItemListSetting$1.b(byArray3).intern();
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
            case 0 -> 60;
            case 1 -> 59;
            case 2 -> 53;
            case 3 -> 35;
            case 4 -> 4;
            case 5 -> 45;
            case 6 -> 15;
            case 7 -> 52;
            case 8 -> 46;
            case 9 -> 31;
            case 10 -> 10;
            case 11 -> 44;
            case 12 -> 55;
            case 13 -> 41;
            case 14 -> 17;
            case 15 -> 14;
            case 16 -> 27;
            case 17 -> 48;
            case 18 -> 12;
            case 19 -> 1;
            case 20 -> 40;
            case 21 -> 19;
            case 22 -> 3;
            case 23 -> 43;
            case 24 -> 0;
            case 25 -> 50;
            case 26 -> 63;
            case 27 -> 9;
            case 28 -> 28;
            case 29 -> 33;
            case 30 -> 42;
            case 31 -> 8;
            case 32 -> 16;
            case 33 -> 7;
            case 34 -> 18;
            case 35 -> 29;
            case 36 -> 13;
            case 37 -> 25;
            case 38 -> 49;
            case 39 -> 62;
            case 40 -> 61;
            case 41 -> 32;
            case 42 -> 2;
            case 43 -> 20;
            case 44 -> 56;
            case 45 -> 21;
            case 46 -> 57;
            case 47 -> 39;
            case 48 -> 54;
            case 49 -> 11;
            case 50 -> 58;
            case 51 -> 26;
            case 52 -> 24;
            case 53 -> 51;
            case 54 -> 34;
            case 55 -> 22;
            case 56 -> 36;
            case 57 -> 37;
            case 58 -> 30;
            case 59 -> 5;
            case 60 -> 47;
            case 61 -> 38;
            case 62 -> 6;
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
        ItemListSetting$1.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "3z*^pw/`(\u0002jc?cc\u0013mp9&>\u0015vv5f*^Nk/|\u001e\u0015vv5f*";
        objectArray[1] = "'t\u0015\t0ZRT\u001e\u0006!\u00153Z\u0015\r%OG";
        objectArray[2] = Boolean.TYPE;
        ItemListSetting$1.d[2] = "java/lang/Boolean";
        objectArray[3] = ",V\u0005)\u001310L\u0007u\t% OLd\r-&J\u0016)\u00004*\n\u0017nO3*J\u0006h\u0016j\u0014M\fc\u000e3\u0015M\u0007p)%-@\u000eb\u0013\u0006\"W\u0007";
        objectArray[4] = "(&I\u0013(x#)X\\U`0.Q\u0015";
        objectArray[5] = "(fm&(\\4|oz2H$\u007f$k6@\"z~&;Y.:lm;]2fo&9F*ykf>\u0007&fm&\u0013]\"yXm<L5qdk?";
        objectArray[6] = "s[4\u00111~E~4\u0011&\"Iq.Z&<Id)+tg\u0011%a";
        objectArray[7] = "2R\u0019[u$.H\u001b\u0007o0>KP\u0016k88N\n[f!4\u000e\r\u0010s%4N\u0019[N%8M2\u001ct%\u000eE\n\u0001n?:\u0004O";
        objectArray[8] = "74HT};+.J\bg/;-\u0001\u0019c'=([Tn>1h\\\u001f{:1(HTF:=+c\u0013|:\u000b#[\u000ef ?";
        objectArray[9] = "{H.p1!\u000eh%\u007f nof.t$4\u001b";
        objectArray[10] = "K&D-=B@)Ub\\LK\"Q8";
        objectArray[11] = "i}5RC39u<\u0002{/.r)D{r?.wO\u001e23m0?";
        objectArray[12] = "l\u0004Bx@\"?\u0014\u001a):e0\u0014\u0001:\u0002\u0019m\f\u0005kC\u007fl\u0007Fw";
        objectArray[13] = "Q\u0000\u000eoIuR\u000fR\u000b\u001df]xSot4_UF`\te\u000eQT\u000bMjT\u000e\u000bd\u00176QR7";
        objectArray[14] = "\\}|>N#\fuunv2\ndn)\u0017&\u001b~b5vd\u0017xz1\u001bb\u001fzkS";
        objectArray[15] = "}Hn\u0005Kn{@l\u0014)m Bl\u0013U\u0003}Hn\u0005Kn{@l\u0014)=)\\x\u0011TlxXjz\u0013s Gk\u0017\u0015{\"V\t";
        objectArray[16] = "_D\u0004p}\u001c\\KX\u0014/\u000eC9\\o8\u0007V\u0004fh:\u0002Y\u001a=.0\u0004@\u0017P(8\u0006Qu";
        Object[] objectArray2 = objectArray;
        objectArray[17] = " ,K\u00079w};U\u0012\u0000>\u001ayX\n\u007fpw\u007fP\bn\u0012 3O\u0012b\u007f&;M\u0003\u0000";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ItemListSetting$1.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                ItemListSetting$1.c[n] = clazz = Class.forName(d[n]);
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
        Field field = ItemListSetting$1.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ItemListSetting$1.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ItemListSetting$1.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemListSetting$1.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemListSetting$1.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemListSetting$1.a(clazz3, string2, clazz2)) != null) {
                    ItemListSetting$1.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemListSetting$1.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemListSetting$1.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemListSetting$1.b(762742318847043L, 0L);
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
        Method method = ItemListSetting$1.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ItemListSetting$1.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ItemListSetting$1.a(l, l2);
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
                clazz3 = ItemListSetting$1.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemListSetting$1.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemListSetting$1.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemListSetting$1.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemListSetting$1.b(762742318847043L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemListSetting$1.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemListSetting$1.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemListSetting$1.b(762742318847043L, 0L);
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
            if (c == 'f' || c == 'p' || c == '\u00d3' || c == '\u00ec') {
                field = ItemListSetting$1.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ItemListSetting$1.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ItemListSetting$1.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ItemListSetting$1.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


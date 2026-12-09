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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class ItemListSetting$2
extends AbstractCommand {
    public final /* synthetic */ ItemListSetting this$0;
    private static final long a = RusherhackImpl47.a(334895513966449586L, 9199659920904432791L, MethodHandles.lookup().lookupClass()).a(101608370063089L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] g;
    private static final String[] h;

    @CommandExecutor
    @CommandExecutor$Argument(value={"item"})
    public String remove(ItemReference itemReference) {
        long l = a ^ 0x4807B6D6AD85L;
        ItemListSetting$2 itemListSetting$2 = string;
        String string = itemReference.description();
        try {
            if (itemListSetting$2.this$0.removeAll(itemReference.items()) != false) {
                long unused0 = 0x332E5FB0CBB8AE08L ^ l;
                Object[] objectArray = new Object[2];
                objectArray[3 >> 2] = string;
                objectArray[4 ^ 5] = itemListSetting$2.this$0.getDisplayString();
                return ItemListSetting$2.b("\u00a5", RusherhackImpl38.U("<enc:2c8174ce>"), (Object)objectArray, (long)5040985243333977081L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw ItemListSetting$2.a(class_1512);
        }
        long unused1 = 0x1B04EC3AD9E1FBBFL ^ l;
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = string;
        objectArray[3 >> 1] = itemListSetting$2.this$0.getDisplayString();
        return ItemListSetting$2.b("\u00a5", "b;g?&;g&(<g.(=),g!)h3 \"hb;g$.;3", (Object)objectArray, (long)5040985243333977081L, (long)l);
    }

    public ItemListSetting$2(ItemListSetting itemListSetting, AbstractCommand abstractCommand, String string, String object) {
        ItemListSetting$2 itemListSetting$2 = object2;
        Object object2 = object;
        object = itemListSetting$2;
        ((ItemListSetting$2)object).this$0 = itemListSetting;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = new Object[22];
        h = new String[22];
        ItemListSetting$2.a();
        d = new HashMap(13);
        long l = a ^ 0x1F4848E2695AL;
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
        String string = "\u0005VY\u00dd\u00d4UH8q\u00ff\u00bds~\u00e7q\u00be\u0007J\u00d8\u001c\u0005\u001f0#l\u00ab\u0019_\u00fc6m\u00e0\u00ba\u00f77\u00f2\u00e0%9\u00b4\u0084F/\u008a>4R$H\u00b0?\u00b3S\u00a5\u00c9\u009b!\u009fas\u00caf\u00e2/e\tZ\u001dT\u00b2Q=\u009b\u00d1\t\u00e0\u00f7\u00de}\u00ed\u00c1(\u00c5N>:E\u00af'\u00cb\u00d7%\u0013\"6m\f\u00ae\u0001\u00b2u\u0096\u00ed\u00fe\u0080\u0085\u00d1\u00caz\u00a7\u00b6`\u00adj\u00ab\u00c3S\u0000\u00e8\u008a\u0001";
        int n2 = "\u0005VY\u00dd\u00d4UH8q\u00ff\u00bds~\u00e7q\u00be\u0007J\u00d8\u001c\u0005\u001f0#l\u00ab\u0019_\u00fc6m\u00e0\u00ba\u00f77\u00f2\u00e0%9\u00b4\u0084F/\u008a>4R$H\u00b0?\u00b3S\u00a5\u00c9\u009b!\u009fas\u00caf\u00e2/e\tZ\u001dT\u00b2Q=\u009b\u00d1\t\u00e0\u00f7\u00de}\u00ed\u00c1(\u00c5N>:E\u00af'\u00cb\u00d7%\u0013\"6m\f\u00ae\u0001\u00b2u\u0096\u00ed\u00fe\u0080\u0085\u00d1\u00caz\u00a7\u00b6`\u00adj\u00ab\u00c3S\u0000\u00e8\u008a\u0001".length();
        int n3 = 48;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ItemListSetting$2.b(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x52EA;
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
                throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$2", exception);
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
            ItemListSetting$2.c[n2] = ItemListSetting$2.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemListSetting$2.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 23;
            case 1 -> 21;
            case 2 -> 57;
            case 3 -> 1;
            case 4 -> 54;
            case 5 -> 16;
            case 6 -> 29;
            case 7 -> 14;
            case 8 -> 45;
            case 9 -> 62;
            case 10 -> 22;
            case 11 -> 38;
            case 12 -> 41;
            case 13 -> 58;
            case 14 -> 17;
            case 15 -> 0;
            case 16 -> 12;
            case 17 -> 49;
            case 18 -> 24;
            case 19 -> 11;
            case 20 -> 48;
            case 21 -> 30;
            case 22 -> 50;
            case 23 -> 55;
            case 24 -> 19;
            case 25 -> 36;
            case 26 -> 53;
            case 27 -> 47;
            case 28 -> 18;
            case 29 -> 59;
            case 30 -> 25;
            case 31 -> 52;
            case 32 -> 7;
            case 33 -> 26;
            case 34 -> 15;
            case 35 -> 56;
            case 36 -> 5;
            case 37 -> 63;
            case 38 -> 27;
            case 39 -> 42;
            case 40 -> 37;
            case 41 -> 32;
            case 42 -> 43;
            case 43 -> 51;
            case 44 -> 20;
            case 45 -> 28;
            case 46 -> 33;
            case 47 -> 6;
            case 48 -> 9;
            case 49 -> 40;
            case 50 -> 8;
            case 51 -> 34;
            case 52 -> 2;
            case 53 -> 60;
            case 54 -> 39;
            case 55 -> 35;
            case 56 -> 46;
            case 57 -> 13;
            case 58 -> 31;
            case 59 -> 61;
            case 60 -> 3;
            case 61 -> 4;
            case 62 -> 10;
            default -> 44;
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
        ItemListSetting$2.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "\u001f\b$@\u0002\u001e\u0003\u0012&\u001c\u0018\n\u0013\u0011m\r\u001f\u0019\u0015T0\u000b\u0004\u001f\u0019\u0014$@<\u0002\u0003\u000e\u0010\u000b\u0004\u001f\u0019\u0014$";
        objectArray[1] = "\u001bd\u001f\u001a!enD\u0014\u00150*\u000fJ\u001f\u001e4p{";
        objectArray[2] = Boolean.TYPE;
        ItemListSetting$2.h[2] = "java/lang/Boolean";
        objectArray[3] = "?0\u001cs\u0010\u000f#*\u001e/\n\u001b3)U>\u000e\u00135,\u000fs\u0003\n9l\b8\u0016\u000e9,\u001cs+\u000e5/74\u0011\u000e\u0003'\u000f)\u000b\u00147fI";
        objectArray[4] = "e,HQIry6J\rSfi5\u0001\u001cWno0[QZwcp\\\u001aOsc0HQrso3c\u0016HsY;[\u000bRim";
        objectArray[5] = "sT)efxoN+9|l\u007fM`(xdyH:e}`lJ`\u03e2";
        objectArray[6] = "Z*{u*\u001eQ%j:W\u0006B\"cs";
        objectArray[7] = ">UL?%p\"ONc?d2L\u0005r;l4I_?6u8\tMt6q$UN?4j<JJ\u007f3+0UL?\u001eq4Jyt1`#BEr2";
        objectArray[8] = "tY\u007f;\u0007\u0012B|\u007f;\u0010NNsep\u0010PNfb\u0001B\u000b\u0016'*";
        objectArray[9] = "~vcq[Q\u000bVh~J\u001ejXcuND\u001e";
        objectArray[10] = "l\u000fsjdFl\u000fd6hIvDd(h\\q56q8";
        objectArray[11] = "X\u001f\t\"69D\u0005\u000b~,-T\u0006@o+>RC\u000bz!\"CC\u001dy&?T\u001f\u0007n!bd\u0018\f\u007f'>^\u000f\u000b~\u0006-D\b";
        objectArray[12] = "?\u000fd5D\u00014\u0000uz%\u000f?\u000bq ";
        objectArray[13] = "8\u00187*+%<\u00187hB>yM5,Bby]hls0kGaW";
        objectArray[14] = "<]\u0005\u0016\u0005\u000fc]\u000bo\u001d\u0001h[\u001a\u0002.\bi<Z\u0010\u0016\u001en_\\R\u001f\u0003\r\u0005\u0019\u0005\u0006\u0005r\u0007\u001a\u0010\u0006l";
        objectArray[15] = "S]Q~%&\fGMrTc\tDP9l\u001fR\u001fYsn}\u0006YIm";
        objectArray[16] = ">\u0000pWc\r:\u0000p\u0015\n\u001bnC|Pk\u000f\u007fYpL\nKd\u0001/Qe\u001ed@g*";
        objectArray[17] = "\u001c\u0003|,[\u0003I\u0003=d \u0002G\u001e }\\l\u001c\u0003|,[\u0003I\u0003=d R_\u00157wCT\u001d\u001c*\u0014\u001c\u000b\u0019\\>{I\u000bX\u0014E";
        objectArray[18] = "\u0019\b\t@Q\u000bF\b\u00079\\\u0005T%\tBK\fA\u00183EI\tN\u0006h\u0005TQ\u0010\u0012\u0007PT\u0010Xi";
        objectArray[19] = "\u0005\u00032-Q-\u000f\u001f:'k\u0002>M'lS$Q\u0018'-\u001b_\u0002\u0016ym\u00100W\u00168%k";
        objectArray[20] = "+\\\u0018WJstF\u0004[;#\u0011\u001bRBK/wX\u001e^GJ.\u0014\u001cL^,mX\u0000@;";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "TH'%{HUM0\u007f\u001b\u001ddK,~#J\u000b\u001e,?k1X\u0010r\u007f`^\r\u001037\u001b";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ItemListSetting$2.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                ItemListSetting$2.g[n] = clazz = Class.forName(h[n]);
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
        Field field = ItemListSetting$2.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ItemListSetting$2.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ItemListSetting$2.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemListSetting$2.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemListSetting$2.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemListSetting$2.a(clazz3, string2, clazz2)) != null) {
                    ItemListSetting$2.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemListSetting$2.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemListSetting$2.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemListSetting$2.b(879685401594778L, 0L);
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
        Method method = ItemListSetting$2.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ItemListSetting$2.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ItemListSetting$2.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = ItemListSetting$2.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemListSetting$2.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemListSetting$2.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemListSetting$2.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemListSetting$2.b(879685401594778L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemListSetting$2.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemListSetting$2.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemListSetting$2.b(879685401594778L, 0L);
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
            if (c == '\u00ff' || c == '\u00f8' || c == 'p' || c == 'r') {
                field = ItemListSetting$2.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ItemListSetting$2.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ItemListSetting$2.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ItemListSetting$2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemListSetting$2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


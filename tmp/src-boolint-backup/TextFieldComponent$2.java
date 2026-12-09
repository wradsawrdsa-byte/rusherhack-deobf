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
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class TextFieldComponent$2
extends TextFieldComponent {
    public final /* synthetic */ ResizeableWindowImpl3 field360;
    private static final long c = RusherhackImpl47.a(669066194102016482L, -3274772331239520225L, MethodHandles.lookup().lookupClass()).a(166136452407382L);
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] j;
    private static final String[] k;

    public TextFieldComponent$2(ResizeableWindowImpl3 c_4DBC7D, Window window, String object, double d) {
        TextFieldComponent$2 c_43D6B5 = object2;
        Object object2 = object;
        object = c_43D6B5;
        ((TextFieldComponent$2)object).field360 = c_4DBC7D;
    }

    private void string147() {
        ResizeableWindowImpl3 c_4DBC7D;
        block5: {
            block6: {
                long l = c ^ 0x1B560F2D8991L;
                boolean bl = ResizeableWindowImpl3.invoke15();
                try {
                    try {
                        c_4DBC7D = this.field360;
                        if (bl) break block5;
                        if (c_4DBC7D.string138 < this.field360.field277.size()) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw TextFieldComponent$2.b(class_1512);
                    }
                    this.field360.field27.setValue(this.field360.field277.get(this.field360.string138));
                    return;
                }
                catch (class_151 class_1513) {
                    throw TextFieldComponent$2.b(class_1513);
                }
            }
            c_4DBC7D = this.field360;
        }
        c_4DBC7D.field27.setValue("");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4;
        block27: {
            boolean bl;
            block28: {
                CallSite callSite;
                TextFieldComponent$2 c_43D6B5;
                boolean bl2;
                block24: {
                    long l;
                    block26: {
                        block25: {
                            block22: {
                                block23: {
                                    l = c ^ 0x58BD139CEE10L;
                                    bl2 = ResizeableWindowImpl3.invoke15();
                                    Object bl3 = c_43D6B52;

                                    TextFieldComponent$2 c_43D6B53 = c_43D6B5 = this;
                                    bl = super.keyTyped((int)var1_3, (int)bl3, (int)var3_6);
                                    try {
                                        try {
                                            n4 = c_43D6B53.field360.field277.isEmpty();
                                            if (bl2) break block22;
                                            if (n4 == 0) break block23;
                                        }
                                        catch (class_151 class_1512) {
                                            throw TextFieldComponent$2.b(class_1512);
                                        }
                                        return bl;
                                    }
                                    catch (class_151 class_1513) {
                                        throw TextFieldComponent$2.b(class_1513);
                                    }
                                }
                                n4 = var1_3;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            callSite = 265;
                                            if (bl2) break block24;
                                            if (n4 == callSite) {
                                            }
                                            break block25;
                                        }
                                        catch (class_151 class_1514) {
                                            throw TextFieldComponent$2.b(class_1514);
                                        }
                                        n4 = c_43D6B5.field360.string138;
                                        if (bl2) break block26;
                                    }
                                    catch (class_151 class_1515) {
                                        throw TextFieldComponent$2.b(class_1515);
                                    }
                                    if (n4 <= 0) break block25;
                                }
                                catch (class_151 class_1516) {
                                    throw TextFieldComponent$2.b(class_1516);
                                }
                                TextFieldComponent$2 c_43D6B54 = c_43D6B5;
                                c_43D6B54.field360.string138 -= 2 ^ 3;
                                c_43D6B54.string147();
                                return bl;
                            }
                            catch (class_151 class_1517) {
                                throw TextFieldComponent$2.b(class_1517);
                            }
                        }
                        n4 = var1_3;
                    }
                    try {
                        if (bl2) break block27;
                        callSite = 264;
                    }
                    catch (class_151 class_1518) {
                        throw TextFieldComponent$2.b(class_1518);
                    }
                }
                try {
                    try {
                        try {
                            if (n4 != callSite) break block28;
                            n4 = c_43D6B5.field360.string138;
                            if (!bl2) {
                            }
                            break block27;
                        }
                        catch (class_151 class_1519) {
                            throw TextFieldComponent$2.b(class_1519);
                        }
                        if (n4 >= c_43D6B5.field360.field277.size()) break block28;
                    }
                    catch (class_151 class_15110) {
                        throw TextFieldComponent$2.b(class_15110);
                    }
                    TextFieldComponent$2 c_43D6B55 = c_43D6B5;
                    c_43D6B55.field360.string138 += 2 ^ 3;
                    c_43D6B55.string147();
                }
                catch (class_151 class_15111) {
                    throw TextFieldComponent$2.b(class_15111);
                }
            }
            n4 = bl;
        }
        return n4 != 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        j = new Object[21];
        k = new String[21];
        TextFieldComponent$2.c();
        g = new HashMap(13);
        long l = c ^ 0x7A05D5615C1BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00f6~\u00de\u0013D\b]*\u008fF\u0018\u00cf\u00eb\u00ea\b\n";
        int n2 = "\u00f6~\u00de\u0013D\b]*\u008fF\u0018\u00cf\u00eb\u00ea\b\n".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        e = lArray;
        f = new Integer[2];
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2599;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/TextFieldComponent$2", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TextFieldComponent$2.f[n2] = n3;
        }
        return f[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = TextFieldComponent$2.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextFieldComponent$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 32;
            case 2 -> 3;
            case 3 -> 14;
            case 4 -> 24;
            case 5 -> 46;
            case 6 -> 11;
            case 7 -> 9;
            case 8 -> 26;
            case 9 -> 38;
            case 10 -> 13;
            case 11 -> 33;
            case 12 -> 16;
            case 13 -> 57;
            case 14 -> 54;
            case 15 -> 4;
            case 16 -> 53;
            case 17 -> 2;
            case 18 -> 52;
            case 19 -> 28;
            case 20 -> 49;
            case 21 -> 15;
            case 22 -> 51;
            case 23 -> 17;
            case 24 -> 55;
            case 25 -> 10;
            case 26 -> 29;
            case 27 -> 36;
            case 28 -> 42;
            case 29 -> 35;
            case 30 -> 20;
            case 31 -> 56;
            case 32 -> 44;
            case 33 -> 61;
            case 34 -> 30;
            case 35 -> 50;
            case 36 -> 1;
            case 37 -> 34;
            case 38 -> 23;
            case 39 -> 43;
            case 40 -> 39;
            case 41 -> 5;
            case 42 -> 62;
            case 43 -> 31;
            case 44 -> 19;
            case 45 -> 40;
            case 46 -> 37;
            case 47 -> 58;
            case 48 -> 63;
            case 49 -> 47;
            case 50 -> 27;
            case 51 -> 45;
            case 52 -> 18;
            case 53 -> 0;
            case 54 -> 25;
            case 55 -> 21;
            case 56 -> 8;
            case 57 -> 12;
            case 58 -> 41;
            case 59 -> 48;
            case 60 -> 59;
            case 61 -> 22;
            case 62 -> 7;
            default -> 60;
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
        TextFieldComponent$2.k[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = j;
        j[0] = "Rw5=NlNm7aTx^n|pPpXk&=UtMi|\u03c0";
        objectArray[1] = Integer.TYPE;
        TextFieldComponent$2.k[1] = "java/lang/Integer";
        objectArray[2] = ",F\u001dh_=2N\u0007'=!5S";
        objectArray[3] = "e?f$3cn0wkRme;s1";
        objectArray[4] = "\u0012 Q\u0001cN\u000e:S]yZ\u001e9\u0018L}R\u0018<B\u0001xV\r>\u0018\u04b1";
        objectArray[5] = "yv\u001bn_\fel\u00192E\u0018uoR#A\u0010sj\bnL\t\u007f*\t)\u0003\u000e\u007fj\u0018/ZWuk\u00124H\u0017b*\u001f/@\tyj\u0019.YWBa\u00044k\u0010sh\u0018\u0003B\u0014fk\u0012%C\r";
        objectArray[6] = "\u0014\u001ePN]'\u001f\u0011A\u0001 ?\f\u0016HH";
        objectArray[7] = Void.TYPE;
        TextFieldComponent$2.k[7] = "java/lang/Void";
        objectArray[8] = "z@3H`uz@$\u0014lz`\u000b$\nlogzvS<";
        objectArray[9] = Boolean.TYPE;
        TextFieldComponent$2.k[9] = "java/lang/Boolean";
        objectArray[10] = "\u00117(2\\TI%l8c^S\u00010q\u001fN(r>3]^\u0016+hyZ?";
        objectArray[11] = "Y\u001cU\r,\u0002_YH\u000eW\u03ccbLU\b/\u0012\u0018\u001bD\f";
        objectArray[12] = "\u000ek\u0007w{aQx\fqKqXh)}/wX\u0014Ku/7Ge\u0010)s{5)\u0017ove\fdOr1\n";
        objectArray[13] = "}iH.P\u0002{,U-+\nFh\u0014(D\t<9IbO`xjR=B\u001a)7\u00186+";
        objectArray[14] = "KRQ|\u0004e\u001cCU\u0004\u0483\u001f\u001d\bRtI$GO\u00158";
        objectArray[15] = "qxV\u0002,<w=K\u0001W\u0562JzV\u0005j1s7\u000e\u0018-^";
        objectArray[16] = "\u00074R_\n\\P%V'\u022c&Q/V\u001cGM\t=\u0012\u0016";
        objectArray[17] = ",jHEmAtx\fORQtcX~k\u0010oa\nE1W(-5";
        objectArray[18] = "\u0004\u001a2z`\u000eS\u000b6\u0002\u0103tU\u0011q<sJ\fG;;\u0012";
        objectArray[19] = "4epAHuctt9\u00f8\u000f`:iEAmf\u007ftF";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "HW\u0018?\rl\u0010E\\52h\u001cPe=\b}\u0001\u0013^gO:M,_gKw\u000f\u001cT~Yyq";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextFieldComponent$2.i(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                TextFieldComponent$2.j[n] = clazz = Class.forName(k[n]);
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
        Field field = TextFieldComponent$2.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextFieldComponent$2.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = TextFieldComponent$2.i(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = TextFieldComponent$2.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextFieldComponent$2.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextFieldComponent$2.e(clazz3, string2, clazz2)) != null) {
                    TextFieldComponent$2.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextFieldComponent$2.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextFieldComponent$2.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextFieldComponent$2.j(261653301913279L, 0L);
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
        Method method = TextFieldComponent$2.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextFieldComponent$2.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = TextFieldComponent$2.i(l, l2);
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
                clazz3 = TextFieldComponent$2.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextFieldComponent$2.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextFieldComponent$2.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextFieldComponent$2.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextFieldComponent$2.j(261653301913279L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextFieldComponent$2.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextFieldComponent$2.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextFieldComponent$2.j(261653301913279L, 0L);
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
            if (c == '\u00eb' || c == 'v' || c == '\u00f8' || c == 'F') {
                field = TextFieldComponent$2.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextFieldComponent$2.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextFieldComponent$2.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextFieldComponent$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextFieldComponent$2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(TextFieldComponent$2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


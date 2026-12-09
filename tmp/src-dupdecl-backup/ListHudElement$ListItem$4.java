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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ListHudElementImpl3;
import org.rusherhack.client.impl.ListHudElementImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.local.LocalAccess;

public final class ListHudElement$ListItem$4
extends ListHudElement$ListItem {
    private final ToggleableModule field378;
    public final /* synthetic */ ListHudElementImpl3 field340;
    private static final long b = RusherhackImpl47.a(4272560233344968864L, -2918918622147997873L, MethodHandles.lookup().lookupClass()).a(228546990897834L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public int getColor(int n) {
        int n2;
        block5: {
            ListHudElement$ListItem$4 c_85DAD7;
            block6: {
                long l = b ^ 0x575FCDC88C2FL;
                boolean bl = ListHudElementImpl4.invoke129();
                int n3 = n;
                c_85DAD7 = this;
                try {
                    try {
                        n2 = c_85DAD7.field378.isToggled();
                        if (!bl) break block5;
                        if (n2 != 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElement$ListItem$4.a(class_1512);
                    }
                    return ((Color)c_85DAD7.field340.string157.getValue()).getRGB();
                }
                catch (class_151 class_1513) {
                    throw ListHudElement$ListItem$4.a(class_1513);
                }
            }
            n2 = ((Color)c_85DAD7.field340.field638.getValue()).getRGB();
        }
        return n2;
    }

    @Override
    public boolean shouldRemove() {
        boolean bl;
        block5: {
            block6: {
                long l = b ^ 0x59B7CF7A063DL;
                boolean bl2 = ListHudElementImpl4.invoke129();
                try {
                    try {
                        ListHudElement$ListItem$4 c_85DAD7 = this;
                        bl = c_85DAD7.field340.string88(c_85DAD7.field378);
                        if (!bl2) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElement$ListItem$4.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw ListHudElement$ListItem$4.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public class_2561 getText() {
        Object object2;
        block6: {
            boolean bl;
            IKey iKey;
            Object object;
            block7: {
                block8: {
                    long l = b ^ 0x3451167BA1DBL;
                    ListHudElement$ListItem$4 c_85DAD7 = object2;
                    object2 = c_85DAD7.field378.getName();
                    boolean bl2 = ListHudElementImpl4.invoke129();
                    IKey iKey2 = (IKey)RusherhackImpl49.field381.invoke113().getBindRegistry().get((Object)c_85DAD7.field378);
                    try {
                        try {
                            try {
                                if (iKey2 == null) break block6;
                                object = object2;
                                IKey iKey = iKey2;
                                iKey = iKey;
                                bl = iKey3 instanceof KeyboardKey;
                                if (!bl2) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw ListHudElement$ListItem$4.a(class_1512);
                            }
                            if (bl) break block8;
                        }
                        catch (class_151 class_1513) {
                            throw ListHudElement$ListItem$4.a(class_1513);
                        }
                        bl = (3 & 5) != 0;
                        break block7;
                    }
                    catch (class_151 class_1514) {
                        throw ListHudElement$ListItem$4.a(class_1514);
                    }
                }
                bl = false;
            }
            object2 = ((String)object).concat(c + iKey.getLabel(bl) + "]");
        }
        return class_2561.method_43470((String)object2);
    }

    public ListHudElement$ListItem$4(ListHudElementImpl3 c_94A121, ListHudElement listHudElement, ToggleableModule object) {
        ListHudElement$ListItem$4 c_85DAD7 = object2;
        Object object2 = object;
        object = c_85DAD7;
        ((ListHudElement$ListItem$4)object).field340 = c_94A121;
        ((ListHudElement$ListItem$4)object).field378 = object2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[37];
        e = new String[37];
        ListHudElement$ListItem$4.b();
        long l = b ^ 0x4F3D87B65C44L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00b8T\u00ee\u001a+L\u000e\u0088".getBytes("ISO-8859-1"));
                c = ListHudElement$ListItem$4.a(byArray3).intern();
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

    private static String a(byte[] byArray) {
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 25;
            case 2 -> 57;
            case 3 -> 17;
            case 4 -> 19;
            case 5 -> 59;
            case 6 -> 61;
            case 7 -> 12;
            case 8 -> 45;
            case 9 -> 10;
            case 10 -> 13;
            case 11 -> 35;
            case 12 -> 21;
            case 13 -> 33;
            case 14 -> 30;
            case 15 -> 41;
            case 16 -> 7;
            case 17 -> 11;
            case 18 -> 31;
            case 19 -> 29;
            case 20 -> 43;
            case 21 -> 0;
            case 22 -> 47;
            case 23 -> 50;
            case 24 -> 20;
            case 25 -> 28;
            case 26 -> 49;
            case 27 -> 53;
            case 28 -> 18;
            case 29 -> 38;
            case 30 -> 1;
            case 31 -> 15;
            case 32 -> 58;
            case 33 -> 56;
            case 34 -> 62;
            case 35 -> 54;
            case 36 -> 55;
            case 37 -> 4;
            case 38 -> 3;
            case 39 -> 36;
            case 40 -> 27;
            case 41 -> 6;
            case 42 -> 63;
            case 43 -> 52;
            case 44 -> 60;
            case 45 -> 39;
            case 46 -> 24;
            case 47 -> 51;
            case 48 -> 8;
            case 49 -> 37;
            case 50 -> 5;
            case 51 -> 44;
            case 52 -> 9;
            case 53 -> 46;
            case 54 -> 16;
            case 55 -> 2;
            case 56 -> 22;
            case 57 -> 42;
            case 58 -> 23;
            case 59 -> 40;
            case 60 -> 26;
            case 61 -> 34;
            case 62 -> 32;
            default -> 48;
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
        ListHudElement$ListItem$4.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "ft&\u0000\u000b5zn$\\\u0011!jmoM\u0015)lh5\u0000\u0010-yjo\u0413";
        objectArray[1] = "VU`\u001aA|VUwFMsL\u001ewXMfKo%\u0001\u001d";
        objectArray[2] = "\tR(ft>\u0015H*:n*\u0005Ka+j\"\u0003N;fg;\u000f\u000e)-g?\u0013R*fk$\u0002U#-(\u001f\tG($c*\u0004L*\u0005i/\u0013L*";
        objectArray[3] = "\\2BXA\r@(@\u0004[\u0019P+\u000b\u0015\\\nVnG\u001f]\u001c\u001d\u0002L\u0018W5R.D\u0011V\nq!V\u0013";
        objectArray[4] = "mnW}<\u001disWl!\u001d*|\u0018{&\u0001ps\u0015&=\u0016n\u007f\u001a|!ZKx\u0013m1\u00006U\u001bb7\u0017pW\u0018x";
        objectArray[5] = "%M<\r`|9W>Qzh)Tu@~`/Q/\rsy#\u0011=Fs}?M>\r\u007ff.J7F<D%[.Ow";
        objectArray[6] = "Cb\u0012\u0018\"wHm\u0003W_o[j\n\u001e";
        objectArray[7] = "F]\u0014HL\\ZG\u0016\u0014VHJD]\u0005R@LA\u0007HWDYC]\u0168";
        objectArray[8] = Boolean.TYPE;
        ListHudElement$ListItem$4.e[8] = "java/lang/Boolean";
        objectArray[9] = "1jWi\u0012R1j@5\u001e]+!@+\u001eH,P\u0011rI\n";
        objectArray[10] = "R\u001c19\u00023R\u001c&e\u000e<HW&{\u000e)O&p%Zj";
        objectArray[11] = "l!\u001d\u0013Deg.\f\\%kl%\b\u0006";
        objectArray[12] = "\"KA2QK>QCnK_.R\b\u007fOW(WR2\u047c";
        objectArray[13] = "$N\f\u001c5x8T\u000e@/l(WEQ+d.R\u001f\u001c.`;PE\u0132";
        objectArray[14] = "h?E@\u0005Lt%G\u001c\u001fXd&\f\r\u0018Kbc@\u0007\u0019])&G\u0017YpL([";
        objectArray[15] = "H\"H\u0002CZT8J^YND;\u0001O]FB>[\u0002XBW<\u0001\u04dc";
        objectArray[16] = "Ty\r>5\u0007Hc\u000fb/\u0013X`Ds+\u001b^e\u001e>&\u0002R%\u0019u3\u0006Re\r>\u0004\u001dWd\u0018C\"\u0006Ob\u0004w";
        objectArray[17] = "\u0018UJb;x\u0005@\u0012@zu\u001dF";
        objectArray[18] = Integer.TYPE;
        ListHudElement$ListItem$4.e[18] = "java/lang/Integer";
        objectArray[19] = "h:C`\u0011>k2\u0006tx8o)`c\u001c*oUTv\u0019-c4\u0001s\b,\u0002";
        objectArray[20] = "\u0007\u000eWq13^\u001eQ$A\u0574n\u0018\u0006h+d\u0007\u001b\u000e-?";
        objectArray[21] = "`H0&u\noC%I}o9\u00127*l\u00119]64\u0014V=S(1jVrR6I";
        objectArray[22] = "b\tWMFlm\u0002B\"\u0355\tk\u0012\u0012FW72\u0002\u0014\u0013";
        objectArray[23] = "\u001a\u0012ah\u0019\u0002\u0015\u0019t\u0007\u03ccgC\u0005\"aE\u001e\u0002\u0015'<";
        objectArray[24] = "\u0011e[=g[M?\u0007#\u0016\bF}*=p\u000bql\u000f=m\u001bQp`g}\u0007Tz\u001f9n\u000eW\u0001";
        objectArray[25] = "Hmjg>{\u0015 phUq\u001elGe0ss,dm+c\u0015`x~8\u001e";
        objectArray[26] = "k\u0013h\u007f2k>\u0016y~Sel\u0013SJ\u0019\nj\u00177e?kz\u0013qeS";
        objectArray[27] = "\u000e\u001e[=-IB\u0002H.PDU\u001dQ*,/\u000e\u001e[=-IB\u0002H.P\u0013W\u001aD>6_K\tWC";
        objectArray[28] = "\u001e\\49f\u0015G\n=$X\u057c#\fre!\u0016Z\t467j";
        objectArray[29] = "\u0002H\u0013T\rK\u0001\u001f\u0001Wb\u001fQ^\u0018]\u000e-\u0000\u0019D\u0005Zz\u0000G\u0019D\u001f\u001cL[\nWbE\u0007CH\u0005\u0019\u0000\u0004I\u0007:";
        objectArray[30] = "\u0016x\u0001\t\u0002\u000bOh\u0007\\r\u03e4\u007f=OU\u0014\b\u0006|_PI5A9\u0000\u0014\u000eLD\u007fS\u0002r";
        objectArray[31] = "1qX-\"EobQ.YUgf8bcPzq\u0001 0U2\u001a\bh3Ja#J;6\u0002\n";
        objectArray[32] = "KWn$ u\nGky\u001dm\t{1-rh\u001fKV| 3\u000b[/yf`\u001d'";
        objectArray[33] = "zl\u0011vm.rjNo\u0014\u04f8Ke\u0015$h-)o^,,\u0011";
        objectArray[34] = ",y\u0001_\u0010<o}G\u0011l*py{\n\u0006(y\u0005\u0001^S<a|\u0004\u0018\u0000*\u001d9Z\u0002\u00128{uF\u0011\u0001E";
        objectArray[35] = "(tr\u001f%O r-\u0006\\\u03b8\u0019}wA?\t&uq\u001e&";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "u(qV0o,8w\u0003@\u05da\u001c> O*8u=(\n>";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElement$ListItem$4.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElement$ListItem$4.d[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = ListHudElement$ListItem$4.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElement$ListItem$4.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ListHudElement$ListItem$4.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement$ListItem$4.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement$ListItem$4.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement$ListItem$4.c(clazz3, string2, clazz2)) != null) {
                    ListHudElement$ListItem$4.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement$ListItem$4.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement$ListItem$4.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement$ListItem$4.f(819056441704608L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListHudElement$ListItem$4.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElement$ListItem$4.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ListHudElement$ListItem$4.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListHudElement$ListItem$4.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement$ListItem$4.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement$ListItem$4.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement$ListItem$4.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement$ListItem$4.f(819056441704608L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement$ListItem$4.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement$ListItem$4.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement$ListItem$4.f(819056441704608L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fb' || c == '\u00e4' || c == 'L' || c == 'W') {
                field = ListHudElement$ListItem$4.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElement$ListItem$4.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElement$ListItem$4.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElement$ListItem$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$ListItem$4.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


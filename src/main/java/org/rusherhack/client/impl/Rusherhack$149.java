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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl14;
import org.rusherhack.client.impl.RusherhackImpl46;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$149
extends RusherhackImpl46 {
    public final /* synthetic */ RusherhackImpl14 method18;
    private static final long h = RusherhackImpl47.a(2165168512118963321L, 992590431001726789L, MethodHandles.lookup().lookupClass()).a(61718963836364L);
    private static final String i;
    private static final Object[] j;
    private static final String[] l;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Rusherhack$149(RusherhackImpl14 c_4E4229, PanelBase panelBase, PanelItemBaseImpl c_007646) {
        super(panelBase, c_0076462);
        Rusherhack$149 c_DA556C = c_0076462;
        PanelItemBaseImpl c_0076462 = c_007646;
        c_007646 = c_DA556C;
        ((Rusherhack$149)c_007646).method18 = c_4E4229;
    }

    @Override
    public boolean field461() {
        return (2 ^ 3) != 0;
    }

    @Override
    public String string124() {
        long l = h ^ 0x3FFB466FEC98L;
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[3 >> 2] = ((ListSetting)RusherhackImpl14.field116(this.method18)).getList().size();
        return Rusherhack$149.a("d", PlayerReference.$(i), (Object)objectArray, (long)-6974909846619341386L, (long)l);
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        block5: {
            Rusherhack$149 c_DA556C;
            int n2;
            block6: {
                long l = h ^ 0x11CAF92AAACAL;
                boolean bl2 = ResizeableWindow$2.invoke19();
                n2 = n;
                c_DA556C = this;
                try {
                    try {
                        bl = c_DA556C.field339(d, d2);
                        if (bl2) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$149.a(class_1512);
                    }
                    RusherhackImpl49.field381.invoke15().popupWindow(new ResizeableWindow$2(c_DA556C.method18));
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$149.a(class_1513);
                }
            }
            bl = super.mouseClicked(d, d2, n2);
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        j = new Object[33];
        l = new String[33];
        Rusherhack$149.h();
        long l = h ^ 0x7D83AB0B2C22L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("-s\u001f&\u009c\u00e1\u0095\u009e_\u008f8\u0080\u00ad\u0006'\u0099".getBytes("ISO-8859-1"));
                i = Rusherhack$149.b(byArray3).intern();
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

    private static int y(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Rusherhack$149.l[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 38;
            case 1 -> 32;
            case 2 -> 41;
            case 3 -> 11;
            case 4 -> 63;
            case 5 -> 52;
            case 6 -> 35;
            case 7 -> 60;
            case 8 -> 56;
            case 9 -> 42;
            case 10 -> 33;
            case 11 -> 46;
            case 12 -> 61;
            case 13 -> 54;
            case 14 -> 34;
            case 15 -> 1;
            case 16 -> 13;
            case 17 -> 43;
            case 18 -> 7;
            case 19 -> 40;
            case 20 -> 55;
            case 21 -> 5;
            case 22 -> 17;
            case 23 -> 49;
            case 24 -> 47;
            case 25 -> 45;
            case 26 -> 28;
            case 27 -> 30;
            case 28 -> 62;
            case 29 -> 23;
            case 30 -> 3;
            case 31 -> 53;
            case 32 -> 9;
            case 33 -> 15;
            case 34 -> 27;
            case 35 -> 51;
            case 36 -> 6;
            case 37 -> 21;
            case 38 -> 24;
            case 39 -> 37;
            case 40 -> 22;
            case 41 -> 10;
            case 42 -> 20;
            case 43 -> 19;
            case 44 -> 16;
            case 45 -> 4;
            case 46 -> 36;
            case 47 -> 31;
            case 48 -> 26;
            case 49 -> 25;
            case 50 -> 48;
            case 51 -> 59;
            case 52 -> 57;
            case 53 -> 14;
            case 54 -> 2;
            case 55 -> 44;
            case 56 -> 29;
            case 57 -> 39;
            case 58 -> 12;
            case 59 -> 50;
            case 60 -> 18;
            case 61 -> 58;
            case 62 -> 8;
            default -> 0;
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
        Rusherhack$149.l[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = j;
        j[0] = "q=k\u0002}\u001cm'i^g\b}$\"Oc\u0000{!x\u0002f\u0004n#\"K";
        objectArray[1] = "L9FnfkL9Q2jdVrQ,jqQ\u0003\u0003u:";
        objectArray[2] = "m[\u001a\tt\u0001qA\u0018Un\u0015aBSDj\u001dgG\t\to\u0019rES\u01d6";
        objectArray[3] = "\u001c(dTx5\u00002f\bb!\u00101-\u0019f)\u00164wTk0\u001ate\u001fk4\u0006(fT})\u001d>l\r$\u0017\u001a4g\u0015}";
        objectArray[4] = Void.TYPE;
        Rusherhack$149.l[4] = "java/lang/Void";
        objectArray[5] = "d+ohWFx1m4MRh2&%IZn7|hL^{5&\u011b";
        objectArray[6] = Double.TYPE;
        Rusherhack$149.l[6] = "java/lang/Double";
        objectArray[7] = Boolean.TYPE;
        Rusherhack$149.l[7] = "java/lang/Boolean";
        objectArray[8] = "I\u0002)\u0014\u001afU\u0018+H\u0000rE\u001b`Y\u0004zC\u001e:\u0014\u0437";
        objectArray[9] = "\u0003C%3\n\u0000\u001fY'o\u0010\u0014\u000fZl~\u0014\u001c\t_63\u0011\u0018\u001c]l\u0472";
        objectArray[10] = "\fF\u001fTn\u0011\u0010\\\u001d\bt\u0005\u0000_V\u0019p\r\u0006Z\fTu\t\u0013XV\u0259";
        objectArray[11] = ":$F0|\u0006&>Dlf\u00126=\u000f}a\u00010xR{z\u0007<8F0]\u0016!\"Hpi";
        objectArray[12] = "Hy$3Z\\Cv5|=^V}57\u0006";
        objectArray[13] = Integer.TYPE;
        Rusherhack$149.l[13] = "java/lang/Integer";
        objectArray[14] = "8!x5iy$;zism481xt~2}l~ox>=x5We$'L~ox>=x";
        objectArray[15] = "\u0007`\u0018-Wo\u0019h\u0002b:u\u0001m\u000b/\rs\u0002o";
        objectArray[16] = "\u001a>\u0011u\u0011&\u00111\u0000:l>\u00026\ts";
        objectArray[17] = "\u001dVke11hv`j ~\txka$$}";
        objectArray[18] = "\u0014\u001a1\u001c=`\b\u00003@'t\u0018\u0003xQ#|\u001e\u0006\"\u001c.e\u0012F0W.a\u000e\u001a3\u001c,z\u0016\u00057\\+;\u001a\u001a1\u001c\u001fy\u001a\u00113@\u001dp\u001d\r$W!v\u001e";
        objectArray[19] = "#\u001c|\u007f]W(\u0013m0<Y#\u0018ij";
        objectArray[20] = "..]\n=@v$IO\u0007\u0128\u0010h_\n}B(0U\u001e8x hL\u0017j\u0004l$X\u0014\u0007";
        objectArray[21] = "\u0013?IG\u0019\b\re\u0019.N7Oj\u000bK[\u0007\u001ae\fQ'\u000eF&\u0012R\u0017[I!\b.";
        objectArray[22] = "\":\u0011=\n]'0\u001f8qF|&\u001d8._}2\u0007?q\u0004a;\u00008\u0000X*2\u001b@KB%`\u0005q\u001b[*/`";
        objectArray[23] = "[\rq\u0018J+\f\u0014m\u001d1j\u0002\u0016kNvzkC}A\tn\u000f\u0017m\u001b\u000f\u0014[\rq\u0018J+\f\u0014m\u001d1";
        objectArray[24] = "QrI%>&W.\u0004;\u0002\u0337j/U3e0\u001aj\\|=HV\u007fH%z8\u0013v\u0007}\u0002uRwEz~v[c\bB";
        objectArray[25] = "L`\fq\u0013Q\t\u007fGwa\u017fq%\u0013c\u001c\u0015\u0012 \u0019m\u0019n";
        objectArray[26] = "+#{d3S||<0]\u0003/a\u0003>&\u0010Bt9`\"\u00063|\u007f#<l";
        objectArray[27] = "uQT\u0013NA}\u0017\u0017\r$K}]\u0006l\u0015[~\u0017\u0011\bAK$\u0011k";
        objectArray[28] = "\u0014;R(\u000eX\na\u0002A\u01fegO&\u0016;\n_\u0017,\u0002~";
        objectArray[29] = ")5\u0017\u000eS\u000e|\u007f\u0017F6\u0018$~\r\u001eJv)5\u0017\u000eS\u000e|\u007f\u0017F6\u001c1xSLZ\u0007(t\u001aw\\G<}\r\u000f\t\r<5h";
        objectArray[30] = "\u0006\u0017m\u001enwC\b&\u0018\u001c\u0380;Vj\u0006\u007f:\u0004\u0013uMy";
        objectArray[31] = "Y])f!&\u0019Vq:\u001c\u0179f\rqn`y\u001a\u000exz-A";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "JOM\u00196S\u001d\u0010\u0017\u001b\u0006\u0019!D\u001b\u000b\u007fPY\u0011Q\u000b75K\u001fU\rcM\u001eUUE\u0006";
    }

    private static Class z(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$149.y(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$149.j[n] = clazz = Class.forName(Rusherhack$149.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field m(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field n(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$149.m(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$149.n(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field A(long l, long l2) {
        int n = Rusherhack$149.y(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = Rusherhack$149.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$149.z(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$149.z(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$149.m(clazz3, string2, clazz2)) != null) {
                    Rusherhack$149.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$149.n(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$149.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$149.z(1349971963253227L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method m(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method n(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$149.m(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$149.n(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method B(long l, long l2) {
        int n = Rusherhack$149.y(l, l2);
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
                String string2 = Rusherhack$149.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$149.z(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$149.z(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$149.m(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$149.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$149.z(1349971963253227L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$149.n(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$149.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$149.z(1349971963253227L, 0L);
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

    private static MethodHandle g(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d2' || c == 'H' || c == 'C' || c == 'L') {
                field = Rusherhack$149.A(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$149.B(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object g(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$149.g(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$149" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$149.class, "g", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T g(Object... args) { return null; }
}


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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl4
implements IArg<Waypoint> {
    private static boolean invoke58;
    private static final long a;
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        long l = a ^ 0x74D81F8AA24AL;
        ArgImpl4 c_4E6970 = iterator;
        Iterator<Waypoint> iterator = object2;
        object2 = c_4E6970;
        object = new ArrayList();
        boolean bl = ArgImpl4.field42();
        iterator = RusherhackImpl49.field381.invoke37().getWaypointsForServer(ServerStateImpl.field482.getServerIP()).iterator();
        while (true) {
            block4: {
                boolean bl2;
                if (!iterator.hasNext()) break;
                Waypoint waypoint = iterator.next();
                try {
                    bl2 = waypoint.getName().toLowerCase().contains(string.toLowerCase());
                    if (bl) {
                        if (!bl2) continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ArgImpl4.a(class_1512);
                }
                bl2 = object.add(waypoint.getName());
            }
            if (!bl) break;
        }
        return object;
    }

    public Waypoint m(CommandProcessingSink object, String object2) {
        long l;
        block6: {
            Object object3;
            block5: {
                l = a ^ 0x1D6C3BF44C90L;
                boolean bl = ArgImpl4.field42();
                ArgImpl4 c_4E6970 = object4;
                Object object4 = object2;
                object2 = c_4E6970;
                object3 = object = RusherhackImpl49.field381.invoke37().getWaypointsForServer(ServerStateImpl.field482.getServerIP()).stream().filter(arg_0 -> ArgImpl4.lambda$parse$0((String)object4, arg_0)).findFirst();
                try {
                    try {
                        if (!bl) break block5;
                        if (((Optional)object3).isPresent()) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ArgImpl4.a(class_1512);
                    }
                    object3 = ((Optional)object).get();
                }
                catch (class_151 class_1513) {
                    throw ArgImpl4.a(class_1513);
                }
            }
            return (Waypoint)object3;
        }
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[3 >> 2] = object4;
        throw new ArgumentException((String)((Object)ArgImpl4.a("p", ItemUtils.$(c), (Object)objectArray, (long)1240809193117542550L, (long)l)));
    }

    private static /* synthetic */ boolean lambda$parse$0(String object, Waypoint object2) {
        long l = a ^ 0x707928CB356CL;
        String string = object;
        object = object2;
        object2 = string;
        return ((Waypoint)object).getName().equalsIgnoreCase((String)object2);
    }

    public static void string143(boolean bl) {
        invoke58 = bl;
    }

    public static boolean string18() {
        return invoke58;
    }

    public static boolean field42() {
        boolean bl = ArgImpl4.string18();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw ArgImpl4.a(class_1512);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-2020577002240724326L, 2443529123169987108L, MethodHandles.lookup().lookupClass()).a(244744050529258L);
        long l = a ^ 0x55C9EC61BA9BL;
        d = new Object[44];
        e = new String[44];
        ArgImpl4.b();
        if (ArgImpl4.string18()) {
            ArgImpl4.string143(true);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00cfq\r\u00ff\u0095\u00f5w\t}g\u0003\u0017\u00cf\u00d2\u0001\u0010\\k\u008a\u00c7<\u00b5\u00c6G".getBytes("ISO-8859-1"));
                c = ArgImpl4.a(byArray3).intern();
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
            case 0 -> 9;
            case 1 -> 18;
            case 2 -> 63;
            case 3 -> 46;
            case 4 -> 31;
            case 5 -> 1;
            case 6 -> 36;
            case 7 -> 61;
            case 8 -> 56;
            case 9 -> 48;
            case 10 -> 2;
            case 11 -> 33;
            case 12 -> 39;
            case 13 -> 29;
            case 14 -> 26;
            case 15 -> 13;
            case 16 -> 23;
            case 17 -> 32;
            case 18 -> 16;
            case 19 -> 58;
            case 20 -> 40;
            case 21 -> 28;
            case 22 -> 21;
            case 23 -> 8;
            case 24 -> 47;
            case 25 -> 41;
            case 26 -> 55;
            case 27 -> 42;
            case 28 -> 45;
            case 29 -> 35;
            case 30 -> 3;
            case 31 -> 44;
            case 32 -> 52;
            case 33 -> 11;
            case 34 -> 22;
            case 35 -> 6;
            case 36 -> 38;
            case 37 -> 30;
            case 38 -> 34;
            case 39 -> 57;
            case 40 -> 7;
            case 41 -> 50;
            case 42 -> 24;
            case 43 -> 54;
            case 44 -> 53;
            case 45 -> 62;
            case 46 -> 17;
            case 47 -> 14;
            case 48 -> 15;
            case 49 -> 60;
            case 50 -> 51;
            case 51 -> 12;
            case 52 -> 25;
            case 53 -> 5;
            case 54 -> 19;
            case 55 -> 37;
            case 56 -> 0;
            case 57 -> 10;
            case 58 -> 49;
            case 59 -> 59;
            case 60 -> 27;
            case 61 -> 43;
            case 62 -> 20;
            default -> 4;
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
        ArgImpl4.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "fhR{\u000e\u0011x`H4l\r\u007f}";
        objectArray[1] = "gS/[\u001f2l\\>\u0014~<gW:N";
        objectArray[2] = Boolean.TYPE;
        ArgImpl4.e[2] = "java/lang/Boolean";
        objectArray[3] = " ~t\u0006>N<dvZ$Z,g=K R*bg\u0006%V?`=\u051f";
        objectArray[4] = "'(\u0011\u001c\u0010P,'\u0000SmH? \t\u001a";
        objectArray[5] = "\u001d\u0004no\u0000\u001a\u0003\ft g\u001b\u0012\u0017yzA\u001d";
        objectArray[6] = "9_u+\u000e0%Eww\u0014$5F<f\u0010,3Cf+\u001d5?\u0003a|\u000f13@<r\u001d<&B{k\bk\u0001Lku\u0013,8Y";
        objectArray[7] = "\u00013Q0i5\u001d)Sls!\r*\u0018}w)\u000b/B0r-\u001e-\u0018\u04ba";
        objectArray[8] = "A.V\u0016|LA.AJpC[eATpV\\\u0014\u0013\r ";
        objectArray[9] = "Zp)}\u000e&Fj+!\u00142Vi`0\u0010:Pl:}\u0015>En`\u026c";
        objectArray[10] = "\u0019~\u0014\u000e2u\u0012q\u0005A_q\u0012m1\nml\u0016q\u0001\n";
        objectArray[11] = "6Co\u0005ng*YmYts:Z&Hp{<_|\u0005\u0443";
        objectArray[12] = "%E\u0015\\\u0001\t;M\u000f\u0013\\\b=A\u0002P\u0001/;V\u0006\\B";
        objectArray[13] = "kvyK[\u001au~c\u0004:\u001fu~`D\u0014\u0003";
        objectArray[14] = "aOtTAq}Uv\b[emV=\u0019_mkSgTRtg\u0013f\u000eZh}\u0013Z\u000eVi[Iz\u0016@";
        objectArray[15] = "\u001cxE(eWiXN't\u0018\bVE,pB|";
        objectArray[16] = "t}~`\u0017[jud/_[p\u007f|hV@0Lzd]G}}|d";
        objectArray[17] = ")A|Oid5[~\u0013sp%X5\u0002tc#\u001dx\u000ev|']\u007fOkc)P~\u0012hx(T5\"t|+Ru\u0005Kc)P~\u0012hx(TH\buz";
        objectArray[18] = Void.TYPE;
        ArgImpl4.e[18] = "java/lang/Void";
        objectArray[19] = "diG\u00048Ndr\u0006X\u0005\u001f5uT(d\u000b/o8WbN:p\u0007\ti\b&\u0013";
        objectArray[20] = "kx<d\u0013'(||pufZ?}u\u0007v&hrt\u0010J`x`gI67wapu";
        objectArray[21] = "P=!\u000ehd\u00072 \u0019Tu\u0013=(\u0018/Y\u0005&&\u00069S\u0003;,|ne\n2}\u00009j\u000b%AE/}\u0004$%\u0011.f\u0006@";
        objectArray[22] = "(%\u0001Y\"<|9\u0015AC`~3\u0017+z8i9[M?~q(k";
        objectArray[23] = "\u0003xc\u0007\u0001B\u0001i)\u001c9TRy\u0014\u0017\\V??/\u001eK\u0007Ch \u001f\\;";
        objectArray[24] = "V\fL+\u000ff\b\u0007\n7l8\u001c3\t(\u00174\u0001\u0017s|\u0017<\t\u000f\u0017(\u0016'\u000bk";
        objectArray[25] = "\u0000%\u0004@<)\\\"\u0003\u0017@\u042e>xZ\u0011,9R$]\u0016{";
        objectArray[26] = "\t\u0013\u001bdU:SEET\u000f \u0006\u0002J(\t&kCE>\u001c=Q\u0017Y*\u0004\\";
        objectArray[27] = "!gP~\u0011\u0019\u007fl\u0016brI}|o)L\\j0\tl\nD{\u0000";
        objectArray[28] = "S\u0007n\u0006-O\u0013\u00113\u0010\u0017Cn\u0004'\u0018uE\u0000\u00107@s&T\u00135\u000f+Z\u0003\u001c4\u0018\u0017\u001a\u0013_,En\u0018\u0002\u00157}";
        objectArray[29] = "\u007f3rL,=+/fTMg-.^S={Dlc[#c 8b@!\u0007";
        objectArray[30] = "us\u0005|HWuhD u\u0006$m\u0006s\u000fh/q\u001el\u0007\u001385\u0017quX?v\u0018#JX$7D\u001e";
        objectArray[31] = "S\u0012,\u001aA+\u0013\u0004q\f{\u0166nBl\u0004\u0015&\n\u0016m\u001f\u0017B";
        objectArray[32] = "Wmk\u00170.\r;5'b$Y\u0006j\u0019q2\u0005`/_i#5?(Be,Qk)YgH";
        objectArray[33] = "\u007f\u001be\u0017\u0003\u0003~\u001b4\u0012\u007f\u0017(\b\u000b\u001d\u000e\u0000\"\u00152\b\u00046\"\u000e\u000f\u0019\u0005\u0006(\u000eTN\u0002\u00187H(\u0019\r\u0019 t6\u001fGH~\u0012lI\u0019x";
        objectArray[34] = "/p!\b\u0003Jx\u007f \u001f?JrI&\u0005RL^d:\u0017?\fhm3FC[gl$z";
        objectArray[35] = "6\u001atX]Pv\f)NgP\u000bN3S\u000e\u0005n\u001dp[\u000396\u000f?J[\\eL7Gg";
        objectArray[36] = "Pm\u0019#\u00103\u0010{D5*\u00b7m=Y=D>\tiX&FZ";
        objectArray[37] = "/AUYPGsFR\u000e,D|^3XVU|X)m,\u0011lB\u001a\tPFcC\r5";
        objectArray[38] = "7L0S1\r`C1D\r\u001ajW,Hl\u0017v1nQ}J`Tm\u001cf\u001d\r\b+Dc\u0015i\\*_aq";
        objectArray[39] = "\u0004P\u001bRAP^\u0006Eb\u0001J\u001cVJ\u0007z\u0006\u001cDA_E\u0006\u0007\u0005\u001db";
        objectArray[40] = "QZ>!m~\u0006U?6Ql\f];:-\u0002QZ>!m~\u0006U?6Qk\tZ<+ap\u001bK#Sk\u007f\u000bUb/<p\nB^";
        objectArray[41] = "mY\fBV+i_\u0005Y2\u0381R\u001d\u001eIP-0\u0019\u0018@K";
        objectArray[42] = "Q\u0004Ye\f<U\u0002P~h\u01a8nE_6\u000b\"\u0015D_g\u000e^";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "\rTJ\u00197dMB\u0017\u000f\r\u051a0\u0004\n\u0007ciTP\u000b\u001ca\r\\\u0006J\u0019<`I\u0007\u0015\u0000\r";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl4.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl4.d[n] = clazz = Class.forName(e[n]);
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
        Field field = ArgImpl4.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl4.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl4.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl4.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl4.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl4.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl4.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl4.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl4.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl4.f(120661745413512L, 0L);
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
        Method method = ArgImpl4.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl4.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl4.e(l, l2);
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
                clazz3 = ArgImpl4.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl4.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl4.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl4.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl4.f(120661745413512L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl4.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl4.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl4.f(120661745413512L, 0L);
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
            if (c == '\u00a3' || c == '\u00f2' || c == '\u00a5' || c == '\u00f5') {
                field = ArgImpl4.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl4.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'p' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ArgImpl4.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl4.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T add(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}


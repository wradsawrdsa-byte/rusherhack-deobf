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
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_1542;
import net.minecraft.class_1792;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.Rusherhack$137;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$83
extends Rusherhack$137 {
    private int field326;
    public final /* synthetic */ ListHudElementImpl field382;
    private final class_1792 field38;
    private static final long c = RusherhackImpl47.a(4124259458092089901L, 1062515332424412720L, MethodHandles.lookup().lookupClass()).a(75372269077213L);
    private static final String e;
    private static final Object[] l;
    private static final String[] m;

    public Rusherhack$83(ListHudElementImpl c_3677EA, class_1792 object) {
        long l = c ^ 0x374068AA9D41L;
        Rusherhack$83 c_77FF12 = object2;
        Object object2 = object;
        object = c_77FF12;
        ((Rusherhack$83)object).field382 = c_3677EA;
        ((Rusherhack$83)object).field38 = object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public class_2561 getText() {
        Rusherhack$83 c_77FF12;
        long l = c ^ 0xE00611B5530L;
        String[] stringArray = ListHudElementImpl.field419();
        Rusherhack$83 c_77FF122 = c_77FF12 = stringJoiner;
        class_5250 class_52502 = c_77FF122.field38.method_63680().method_27661();
        if (((Boolean)c_77FF122.field382.field62.getValue()).booleanValue()) {
            int n;
            block12: {
                block13: {
                    block10: {
                        block11: {
                            StringJoiner stringJoiner = new StringJoiner(e);
                            try {
                                try {
                                    n = ((Boolean)c_77FF12.field382.field418.getValue()).booleanValue();
                                    if (stringArray != null) break block10;
                                    if (n == 0) break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw Rusherhack$83.c(class_1512);
                                }
                                stringJoiner.add("x" + c_77FF12.field326);
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$83.c(class_1513);
                            }
                        }
                        n = ((Boolean)c_77FF12.field382.R.getValue()).booleanValue() ? 1 : 0;
                    }
                    try {
                        try {
                            if (stringArray != null) break block12;
                            if (n == 0) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$83.c(class_1514);
                        }
                        stringJoiner.add(MathUtils.round(c_77FF12.method52(), 5 >> 2) + "m");
                    }
                    catch (class_151 class_1515) {
                        throw Rusherhack$83.c(class_1515);
                    }
                }
                n = stringJoiner.length();
            }
            if (n > 0) {
                class_2583 class_25832 = class_2583.field_24360.method_10977(class_124.field_1080);
                class_2583 class_25833 = class_2583.field_24360.method_36139(c_77FF12.field382.field158.getValueRGB());
                class_5250 class_52503 = class_2561.method_43470("\t");
                class_52503.method_10852(class_2561.method_43470("5").method_27696(class_25832));
                class_52503.method_10852(class_2561.method_43470(String.valueOf(stringJoiner)).method_27696(class_25833));
                class_52503.method_10852(class_2561.method_43470(Pair.$("t")).method_27696(class_25832));
                class_52502.method_10852(class_52503);
            }
        }
        return class_52502;
    }

    @Override
    public void tick() {
        Rusherhack$83 c_77FF12;
        long l = c ^ 0x1FBC1ED265EL;
        Rusherhack$83 c_77FF122 = c_77FF12 = this;
        super.tick();
        c_77FF122.field326 = 5 >> 3;
        Object object = this = c_77FF122.field588.iterator();
        while (true) {
            if (!object.hasNext()) break;
            class_1542 class_15422 = (class_1542)((class_1297)this.next());
            object = this;
            c_77FF12.field326 += class_15422.method_6983().method_7947();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        l = new Object[64];
        m = new String[64];
        Rusherhack$83.c();
        long l = c ^ 0x5F5F80285073L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0089\u0004\u00ac\u00bd\u0017|p\u00ed".getBytes("ISO-8859-1"));
                e = Rusherhack$83.b(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 c(class_151 class_1512) {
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
        if (m[n3] != null) {
            return n3;
        }
        Object object = Rusherhack$83.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 27;
            case 2 -> 42;
            case 3 -> 45;
            case 4 -> 50;
            case 5 -> 47;
            case 6 -> 5;
            case 7 -> 39;
            case 8 -> 51;
            case 9 -> 4;
            case 10 -> 55;
            case 11 -> 11;
            case 12 -> 53;
            case 13 -> 59;
            case 14 -> 38;
            case 15 -> 33;
            case 16 -> 22;
            case 17 -> 25;
            case 18 -> 18;
            case 19 -> 13;
            case 20 -> 30;
            case 21 -> 62;
            case 22 -> 28;
            case 23 -> 48;
            case 24 -> 58;
            case 25 -> 12;
            case 26 -> 19;
            case 27 -> 40;
            case 28 -> 17;
            case 29 -> 21;
            case 30 -> 29;
            case 31 -> 41;
            case 32 -> 15;
            case 33 -> 0;
            case 34 -> 20;
            case 35 -> 46;
            case 36 -> 37;
            case 37 -> 1;
            case 38 -> 63;
            case 39 -> 56;
            case 40 -> 34;
            case 41 -> 54;
            case 42 -> 24;
            case 43 -> 7;
            case 44 -> 26;
            case 45 -> 14;
            case 46 -> 8;
            case 47 -> 16;
            case 48 -> 57;
            case 49 -> 6;
            case 50 -> 31;
            case 51 -> 52;
            case 52 -> 44;
            case 53 -> 49;
            case 54 -> 32;
            case 55 -> 43;
            case 56 -> 10;
            case 57 -> 2;
            case 58 -> 35;
            case 59 -> 23;
            case 60 -> 36;
            case 61 -> 61;
            case 62 -> 60;
            default -> 9;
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
        Rusherhack$83.m[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = l;
        l[0] = "\u0014MN$kh\bWLxq|\u0018T\u0007ivo\u001e\u0011\\~pq\b\u0011ykpo";
        objectArray[1] = "\u000110\b,D\n>!GQ\\\u00199(\u000e";
        objectArray[2] = "/VwU)^/V`\t%Q5\u001d`\u0017%D2l1N|\u0004";
        objectArray[3] = "E[D*[-E[SvW\"_\u0010ShW7Xa\u00016\u0002";
        objectArray[4] = "\"kx\u0001xT)diN\u0019Z\"om\u0014";
        objectArray[5] = "U\t(/S\u0005I\u0013*sI\u0011Y\u0010abN\u0002_U<dU\u0004S\u0015(/r\u0015N\u000f&oF";
        objectArray[6] = "FLDr\u0007\u007fZVF.\u001dkJU\r?\u0019cLPWr\u001cgYR\r\u0482";
        objectArray[7] = "/mz/q\u001a3wxsk\u000e#t3bo\u0006%qi/b\u001f)1ndw\u001b)qz/@\u0000,poRf\u001b4vsf";
        objectArray[8] = "m<\u0012o\"~q&\u001038ja%[\"<bg \u0001o1{k`\u0013$1\u007fw<\u0010o3do#\u0014/4%c<\u0012o\u0012gm-\u001e\u00135mg<\u0010/3n";
        objectArray[9] = Integer.TYPE;
        Rusherhack$83.m[9] = "java/lang/Integer";
        objectArray[10] = "\u0007k@pw#\u0007kW,{,\u001d W2{9\u001aQ\u0001l/z";
        objectArray[11] = "0\u000b;}*U,\u00119!0A<\u0012r07R:W/6,T6\u0017;}\u001aO0\u0015926s:\r(:6G";
        objectArray[12] = "-\u0006\u0015i8I-\u0006\u000254F7M\u0002+4S0<Src\u0011";
        objectArray[13] = "\u0014\\bgM4\u001fSs(!7\u0011Qqg\r";
        objectArray[14] = Boolean.TYPE;
        Rusherhack$83.m[14] = "java/lang/Boolean";
        objectArray[15] = "\b+5Hm[\u001417\u0014wO\u00042|\u0005p\\\u0002w'\u0012vB\u0014w\u001f\u0007kF2-;\nl";
        objectArray[16] = Double.TYPE;
        Rusherhack$83.m[16] = "java/lang/Double";
        objectArray[17] = "C!r\u0004Oc_;pXUwO8;IQ\u007fI=a\u0004T{\\?;\u056f";
        objectArray[18] = "\u0019t$D\f\u007f\u0005n&\u0018\u0016k\u0015mm\t\u0012c\u0013h7D\u0017g\u0006jm\u0226";
        objectArray[19] = "w.[\u0011\u0007Ew.LM\u000bJmeLS\u000b_j\u0014\u001e\n[";
        objectArray[20] = "$\u0000\u0007/kC:\b\u001d`\u0016B<\b\u001f)\u000fY'\u000f\u0014<";
        objectArray[21] = "\u0010#xDHQ\u0010#o\u0018D^\nho\u0006DK\r\u0019=]\u001c\n";
        objectArray[22] = "^gn;tt+Ge4e;V_v3lr>";
        objectArray[23] = "\u001dLGV$\u0010\u0016CV\u0019I\u0014\u0016_bR{\t\u0012CRR";
        objectArray[24] = "Z\u00044iF#D\f.&!\"U\u0017#|\u0007$";
        objectArray[25] = "RY(\u001b5zLQ2TWfKL";
        objectArray[26] = "\u0018VA;9\b\u0018VVg5\u0007\u0002\u001dVy5\u0012\u0005l\u0004\"mX";
        objectArray[27] = "|zB>\u00120|zUb\u001e?f1U|\u001e*a@\u0007%Kk";
        objectArray[28] = "~\u0006I\n!,~\u0006^V-#dM^H-6c<\f\u0016u|";
        objectArray[29] = "7Et5v:dS>\u0004%V%\u001ca=0)0Wa\u0004yf0\u0015={l-0,";
        objectArray[30] = "r\u0019r7\u000b\u001e+W=7`\u001a&\u001bbj\f(r_32_\u007fq\nyp\u000eOz_rg`F5\u00178f\u0001\u001f{X8\r";
        objectArray[31] = "SMA\n[\u0012F\u0006A3\u001c\u0004G\u0000It\fm\u0018\u0016\u001c_\u0013S^\u0007]Wb\u001d\u0013\u0018\u001d\n\u001d\bX\u0018$";
        objectArray[32] = "p(~[\u000eE(hp\u0012cQ!lK\u0003\u0007C!\u0010.\u0001[R=.h\u0010\u001aZL";
        objectArray[33] = "wrG\"<G-y[5[\u01abK$Zb\"Prv\u0017d7";
        objectArray[34] = "(,Y9\u001e_l']0~\u0011\u0015,\u000f'G\u0004j9D'~M%9\u0006{\u0001Xn9?";
        objectArray[35] = "KcDYh\u0016\u0019.BL\u000e@\u001ao\"IjR\u001aI3j\u000e\u0011\u0012c\u0005\u001fjQNx\u0016 ";
        objectArray[36] = "-#\u0000YZ)|~\u0001@g&\u007fgQN\u000b\u0014($\u000f\u0018YC+eA\u0013\f\"r+\u000e\u0013g|**A\u0014\r-w+X)";
        objectArray[37] = "rr\u0012ZC>h,\u0013\u001b'h\u007f2Q*\u001ce*.\\\u0014Ztk&-";
        objectArray[38] = "\u000eZT\u001c!;\u0005\u000f_\u000bOeUZK\r\u00182\f\u0007\u0017aufOJAQ~3D]";
        objectArray[39] = "?d\u001a%\u001ebeo\u00062yI\u00031\u00074Gb{n\u000f=\u0012";
        objectArray[40] = "HZMv\u0007\u0019\u0015\u000e\u000e1h\u0001\u0015HWh\u00043B\u000b\t1QdG\f\u0006\u007fU\u000e\u0016Q\u0007fh";
        objectArray[41] = "Brw}\u0013(\u001f&4:|0\u001f`mc\u0010\u0002N'1;DU\u0002,h=E*\u0017gh\u0004CmCl0n\u00120Bu\r";
        objectArray[42] = ",\u0003M\u0011=[qDM\u001a\\\u000fzY\u0012F5\u0003CW\u0012V1e,A\fT8\u001d~E\u0016Y\\";
        objectArray[43] = "\t\u0002\u0011\u0004*E\u0005M\u0003[TE\u0007\u0000\n\nTU\u000fGQ\u0005$\u000fP\u0011\u000bfjZ\u0010\u0004S\u0002*\u0006\u000b\u0017l\f;\u0005]\u001e\u001cVdS\u0007}";
        objectArray[44] = "*m6\u007fT\u00074+'\u007f1\u00076y#xM\u00010\u00149!\u000e\u0016.$#\u007f\u000fWJ";
        objectArray[45] = "E<V\n\u0013\u0005X2\u001b[aUF3O\r6\u0005\u001fc\u0011a\u0003YZ5Y_\u001eW\u0017d";
        objectArray[46] = ".\t\u0003\u0006J\u00074W\u0002G.W'Bz\u001b^KN\bC\fQS6ZG\u0016\\7";
        objectArray[47] = "\u0004U\u0004'>\r\u0004Y\u000fy\u0000P\bK\u000bxlbZ\u0006W \u0000\u000b\u0000G\u0012 dK\\\\\u0001\u001f";
        objectArray[48] = "Nl\u0011nw\u0016N1Ue\r\u053b%`SpcKD~\u0015ac";
        objectArray[49] = "^4;b;w\u0007g9%KhQu#z'Z\u00028s&Kl^f{#slRm%\u001d";
        objectArray[50] = "3\u001a\u0004c}\u00073G@h\u0007\u052fX\u001cP(:\\(F\u000f~`?";
        objectArray[51] = "\"\f]`\u007fX'P\u0002k\u001e\u029eITZag\u0007-\u0014\u0006zt";
        objectArray[52] = "\u000eQCvP[TZ_a7\u01222\u0004^g\t[J[Vn\\";
        objectArray[53] = "E!\u0010\u000f,e\u001co_\u000fGa\u0011#\u0000R+SGaY\u000ev\u0004B:\u0010Lx`\u0002f\u000b_G=\u0002/Z^&dL`Z5";
        objectArray[54] = "\u000e\u001aOOI6\u000bF\u0010D(=e\u0010@[X,\n\u0002\u0016\u0000LV\t\u0011HNR9\u001bG\u0013Z(";
        objectArray[55] = "daJX\u000e?c1L\u001dibd>\u001c^\t\u00067=\u0003[Vbwa\u0018Hi";
        objectArray[56] = "\u0019!ahu\u001d\u001e:g~\f\u0001\u0019/dc`3Jh:44dD=~}c\u0019\u0019i=:\f";
        objectArray[57] = "\u00009d6RUQde/oZR}5!\u0003h\u00069e{U?\u000fo/?\u0000BR;lxo\u0000\u00070%{\u0005QZ1<F";
        objectArray[58] = "=Q[\u0002h\f8\r\u0004\t\t\u00baVZK\u0016e\u0015/]P\u0010s";
        objectArray[59] = "\nsG\u0004:\u0001Px[\u0013]\u038f6wE\u0019'\u001aYv\u0011\u001cgp";
        objectArray[60] = "%8\u0014\rW4 dK\u00066\u039dNb\u001c\u0011N3?8\u0017\rY";
        objectArray[61] = "YE&.\u0007m\u0000\u000bi.lb\u0001V2x;6\\\u0000h,l5\u001eKl\u007f\rlP\u0004l";
        objectArray[62] = "\u001bIzxh \u001c\u0019|=\u000fp\u001a\u001cCm2k\nO-{1r\np.;6c\u0011I)k0&v";
        Object[] objectArray2 = objectArray;
        objectArray[63] = "_?D\u001b\"\u0016\u00054X\fE\u039acjY\n{\u0016\u001b5Q\u0003.";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$83.i(l, l2);
            object = Rusherhack$83.l[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$83.l[n] = clazz = Class.forName(m[n]);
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
        Field field = Rusherhack$83.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$83.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = Rusherhack$83.i(l, l2);
        Object object = Rusherhack$83.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$83.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$83.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$83.e(clazz3, string2, clazz2)) != null) {
                    Rusherhack$83.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$83.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$83.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$83.j(338563554428397L, 0L);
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
        Method method = Rusherhack$83.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$83.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = Rusherhack$83.i(l, l2);
        Object object = Rusherhack$83.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$83.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$83.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$83.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$83.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$83.j(338563554428397L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$83.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$83.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$83.j(338563554428397L, 0L);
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
            if (c == '\u00e5' || c == '\u00a3' || c == 'M' || c == '\u00d6') {
                field = Rusherhack$83.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$83.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'N' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$83.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$83" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$83.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}


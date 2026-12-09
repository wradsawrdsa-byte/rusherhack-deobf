/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.io.File;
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
import net.minecraft.class_2248;
import net.minecraft.class_6880;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.Rusherhack$131;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0280<org.rusherhack.client.impl.Rusherhack$131>, not org.rusherhack.client.impl.JsonConfigurationImpl - discarding signature.
 */
public final class RusherhackImpl2
extends JsonConfigurationImpl {
    private static final long c = RusherhackImpl47.a(-5664473841619608345L, -7626392708619729390L, MethodHandles.lookup().lookupClass()).a(114533523812247L);
    private static final String n;
    private static final Object[] o;
    private static final String[] p;

    public boolean invoke101(class_2248 class_22482) {
        CallSite callSite;
        long l = c ^ 0x6BC767536898L;
        RusherhackImpl2 c_063B22 = callSite;
        callSite = RusherhackImpl2.d("\u00a3", (Object)RusherhackImpl2.d("\u00a3", (Object)c_063B22, (long)8763692979680973652L, (long)l), (long)8763920813366082846L, (long)l);
        CallSite callSite2 = RusherhackImpl2.d("d", (long)8763585175830221037L, (long)l);
        while (RusherhackImpl2.d("\u00a3", (Object)callSite, (long)8762879320293347062L, (long)l) != false) {
            boolean bl = RusherhackImpl2.d("\u00a4", (Object)((Rusherhack$131)((Object)RusherhackImpl2.d("\u00a3", (Object)callSite, (long)8763531743319146219L, (long)l))), (long)8759592427323159762L, (long)l).equals(class_22482);
            while (bl) {
                bl = (4 ^ 5) != 0;
                if (callSite2 == null) continue;
                return bl;
            }
        }
        return false;
    }

    public RusherhackImpl2(String string, File c_3FC5E3) {
        RusherhackImpl2 c_063B22 = c_3FC5E32;
        JsonConfigurationImpl c_3FC5E32 = c_3FC5E3;
        c_3FC5E3 = c_063B22;
        c_3FC5E3(string, (File)((Object)c_3FC5E32));
    }

    public RusherhackImpl2(String string, String c_3FC5E3) {
        RusherhackImpl2 c_063B22 = c_3FC5E32;
        JsonConfigurationImpl c_3FC5E32 = c_3FC5E3;
        c_3FC5E3 = c_063B22;
        c_3FC5E3(string, (String)((Object)c_3FC5E32));
    }

    private static /* synthetic */ boolean lambda$removeBlock$0(class_2248 object, Rusherhack$131 object2) {
        long l = c ^ 0x42BEC1DBC016L;
        class_2248 class_22482 = object;
        object = object2;
        object2 = class_22482;
        return RusherhackImpl2.d("\u00a4", (Object)object, (long)-3378126746153591716L, (long)l).equals(object2);
    }

    public boolean string61(class_2248 object) {
        long l = c ^ 0x2BDB011385D5L;
        RusherhackImpl2 c_063B22 = object2;
        Object object2 = object;
        object = c_063B22;
        return (boolean)RusherhackImpl2.d("\u00a3", (Object)RusherhackImpl2.d("\u00a3", (Object)object, (long)-7722648301090570727L, (long)l), arg_0 -> RusherhackImpl2.lambda$removeBlock$0((class_2248)object2, arg_0), (long)-7719819251021337761L, (long)l);
    }

    public Rusherhack$131 field106(JsonElement object) {
        Rusherhack$131 c_BA9177;
        long l = c ^ 0x7737C3884945L;
        RusherhackImpl2 c_063B22 = object2;
        Object object2 = object;
        object = c_063B22;
        object2 = RusherhackImpl2.d("\u00a3", (Object)object2, (long)6359648652357324030L, (long)l);
        CallSite callSite = RusherhackImpl2.d("d", (long)6360101618614432048L, (long)l);
        object2 = (class_2248)((Object)RusherhackImpl2.d("\u00a3", (Object)((class_6880.class_6883)((Object)RusherhackImpl2.d("\u00a3", (Object)RusherhackImpl2.d("\u00a3", (Object)RusherhackImpl2.d("\u00ef", (long)6362633878737798052L, (long)l), (Object)RusherhackImpl2.d("d", (Object)RusherhackImpl2.d("\u00a3", (Object)RusherhackImpl2.d("\u00a3", (Object)object2, (Object)RusherhackImpl2.d("d", n, (long)6359945417585915787L, (long)l), (long)6359760043776881580L, (long)l), (long)6362767725357149944L, (long)l), (long)6362734028395858390L, (long)l), (long)6362502130686509681L, (long)l), (long)6359444184546928153L, (long)l))), (long)6359903608863526854L, (long)l));
        try {
            c_BA9177 = new Rusherhack$131((class_2248)object2);
            if (RusherhackImpl2.d("d", (long)6363193876483850836L, (long)l) != false) {
                RusherhackImpl2.d("d", (Object)new String[1], (long)6359585978293494769L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)RusherhackImpl2.d("d", (Object)class_1512, (long)6362586674541177508L, (long)l);
        }
        return c_BA9177;
    }

    public void field223(class_2248 object) {
        long l = c ^ 0x3EA461186586L;
        RusherhackImpl2 c_063B22 = object2;
        Object object2 = object;
        object = c_063B22;
        RusherhackImpl2.d("\u00a3", (Object)object, (Object)object2, (long)8395551486036289533L, (long)l);
        RusherhackImpl2.d("\u00a3", (Object)RusherhackImpl2.d("\u00a3", (Object)object, (long)8394904551847829066L, (long)l), (Object)new Rusherhack$131((class_2248)object2), (long)8398908518247059740L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        o = new Object[45];
        p = new String[45];
        RusherhackImpl2.d();
        long l = c ^ 0x34C316A41F87L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00a9]D\u001f\u00c9;\rE".getBytes("ISO-8859-1"));
                RusherhackImpl2.n = RusherhackImpl2.d(byArray3).intern();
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

    private static String d(byte[] byArray) {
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

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = o[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 58;
            case 1 -> 27;
            case 2 -> 6;
            case 3 -> 45;
            case 4 -> 43;
            case 5 -> 21;
            case 6 -> 5;
            case 7 -> 26;
            case 8 -> 44;
            case 9 -> 28;
            case 10 -> 18;
            case 11 -> 0;
            case 12 -> 61;
            case 13 -> 29;
            case 14 -> 50;
            case 15 -> 34;
            case 16 -> 60;
            case 17 -> 57;
            case 18 -> 49;
            case 19 -> 11;
            case 20 -> 8;
            case 21 -> 36;
            case 22 -> 1;
            case 23 -> 24;
            case 24 -> 15;
            case 25 -> 32;
            case 26 -> 9;
            case 27 -> 31;
            case 28 -> 40;
            case 29 -> 41;
            case 30 -> 25;
            case 31 -> 42;
            case 32 -> 23;
            case 33 -> 2;
            case 34 -> 33;
            case 35 -> 7;
            case 36 -> 53;
            case 37 -> 4;
            case 38 -> 35;
            case 39 -> 17;
            case 40 -> 12;
            case 41 -> 46;
            case 42 -> 48;
            case 43 -> 30;
            case 44 -> 55;
            case 45 -> 13;
            case 46 -> 39;
            case 47 -> 3;
            case 48 -> 16;
            case 49 -> 59;
            case 50 -> 54;
            case 51 -> 51;
            case 52 -> 10;
            case 53 -> 19;
            case 54 -> 52;
            case 55 -> 38;
            case 56 -> 63;
            case 57 -> 20;
            case 58 -> 22;
            case 59 -> 47;
            case 60 -> 56;
            case 61 -> 37;
            case 62 -> 62;
            default -> 14;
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
        RusherhackImpl2.p[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = o;
        o[0] = "lf_!g^p|]}}J`\u007f\u0016lyBfzL!|Fsx\u0016\u03c5";
        objectArray[1] = "\u0002\u001e\"|ac\u0002\u001e5 ml\u0018U5>my\u001f$d`82";
        objectArray[2] = "{k3\u0013\u0005wec)\\bvtx$\u0006Dp";
        objectArray[3] = "p\u001e>\u0016F>{\u0011/Y'0p\u001a+\u0003";
        objectArray[4] = "\u0010A%r1g\f['.+s\u001cXl?/{\u001a]6r*\u007f\u000f_l\u02dc";
        objectArray[5] = "+X~z\u000b\u00175Pd5i\u000b2M";
        objectArray[6] = "f`oif{\u0013@dfw4nXwa~}\u0006";
        objectArray[7] = Boolean.TYPE;
        RusherhackImpl2.p[7] = "java/lang/Boolean";
        objectArray[8] = "\u007fJ\u001c\"]-cP\u001e~G9sSUoC1uV\u000f\"F5`TU\u046c";
        objectArray[9] = "\u0000-Nxb'\f%O3+/\u0010-MxO;\f,f:`%\u0006,W";
        objectArray[10] = "1`v\t\f\u001c-ztU\u0016\b=y?D\u0011\u001b;<bB\n\u001d7|v\t-\f*fxI\u0019";
        objectArray[11] = "}Il\u0018C\u000evF}W>\u0016eAt\u001e";
        objectArray[12] = "@:Ri(\u0010@:E5$\u001fZqE+$\n]\u0000\u0017rt";
        objectArray[13] = "7\u001bh6\u0006\u00127\u001b\u007fj\n\u001d-P\u007ft\n\b*!+!YI";
        objectArray[14] = "\u001d*Y-\u0002$\u001d*Nq\u000e+\u0007aNo\u000e>\u0000\u0010\u001f:Y}";
        objectArray[15] = "s\u0015:Ej&m\u001d \n\u000b#m\u001d#J%?";
        objectArray[16] = "%v\n6\u0017X%v\u001dj\u001bW?=\u001dt\u001bB8LI!H\u0002";
        objectArray[17] = "I\f\"/z\u001bU\u0016 s`\u000fE\u0015kbg\u001cCP&ne\u0003G\u0010!/m\u0016E\u001b5ua\u0001H\rkEa\u001dV\u001f1b`+^\u001d q|\u0007I\u0010";
        objectArray[18] = "%i5i\u0019f)a4\"Pn5i6i4z)h\u0017%\u0014l%r";
        objectArray[19] = "E4O1\u00184E4Xm\u0014;_\u007fXs\u0014.X\u000e\r'Mm\u000f2W~\u0006.tg\u0003'F";
        objectArray[20] = "c6P]Pl\u0016\u0016[RA#k\u000eHUHj\u0003";
        objectArray[21] = Void.TYPE;
        RusherhackImpl2.p[21] = "java/lang/Void";
        objectArray[22] = "\u001d\r\u0010\u0012J\u0002\u0003\u0005\n]\u0002\u0002\u0019\u000f\u0012\u001a\u000b\u0019Y<\u0014\u0016\u0000\u001e\u0014\r\u0012\u0016";
        objectArray[23] = "s?}\u0012\u0011j|ni\u001b(\u0502L3d\u0002Ldpv\u007f\u001f\u0019\u0003";
        objectArray[24] = "\tZL-*?TZ\u0016\u0017\u0207\u000f\rU\u001a'2vV\u0017Gg";
        objectArray[25] = "w%|\u0003\u0003L32~\rlM$6\f\u00157^3+#\u0001l\u001d8s&U\\\u001b7%\"n";
        objectArray[26] = "i\u001ctT>\".ChVB=?\u001fnI/\u0006<zgU9z/\u0000u\f'\u007fRGhK& n\u0002sVsG";
        objectArray[27] = "\u0019{PyQ\u0003^$L{-\u000fNq- H\u0004@\"FcB\u0019K\u001d\u0010{Q\u0002E!U`LW\"";
        objectArray[28] = "\u0006x\u0001\u001f_'I9M\u001f0#;9C\u001b\rtT3\\\u001aYJ\u000bwVM\u000e%\u0001hW\u00190";
        objectArray[29] = "::\u0005V\u0007@h<\fY;Tf+]\u0000Wf2o\u0007]\u00001b:\u0004\b^Me1S[;Xd.Z\bK^v5\u0007g";
        objectArray[30] = "D\u0011~-LoC\u001a)~)v@\u0000'%ED\u0014Fwx\u0018\u0013\u0012\r~!\u0012#\u0014\u0002(%)z@E('U}K\u0012{B";
        objectArray[31] = "!;,\u000eN\t(`5\u0013pV*44\u0005'\u0004r`oTp\t&aaU\u0001[ hn";
        objectArray[32] = "gmZX\"5!x_QY.3sA6c-<a\u0002] '!j=";
        objectArray[33] = "l]5K/E=\t<IH\u0005\u0007\u000f!\u0002+\u00127\t.T/)8AiXs\u0019>N?\\H";
        objectArray[34] = "\u001ey5:6\"Clca[\u0216%)>~84@nab:H";
        objectArray[35] = "\u0018$/kd\u0004E$uQ\u05514H);:rZ]$9,\u001b";
        objectArray[36] = "G^;s$8\u0016Ks.J5AYJ/;cO\u001ez)45K%t\u007fs7CK0hq9,";
        objectArray[37] = "\u000fJLm\u0018mK]Ncwl\\Y<{5xVC2j\u0015nZYuk\frRK\u0017:\u0019:\u000f%";
        objectArray[38] = "\u000f\u0014VE\u0012h\u0011\u0017\u0013M#j\u0004\tS~\u0018=Rl\u0011LAc\\\u0007RF\\hc";
        objectArray[39] = "y\t,A\u000b\u0013>V0Cw\u0017>\u0002+K\u000b\u00118ohL\u0010\u00189\u0012.Y\u0015\u0011B";
        objectArray[40] = "d+u.8Mb9nsWR`8\fs2_o{g08BdD";
        objectArray[41] = "\u0011\\br,$WIg{W9AICq'%(\u000fd`3>\u0014J\u007f}fY";
        objectArray[42] = "CxkZ\u001d\u0015\u001ex1`\u03c1%\u0013u\u007f\u000b\u000bK\u0006x}\u001dbH\u0004/0Y\u0018XNxh`";
        objectArray[43] = "1=d4\u0017Z~|(4x\u027d\fufkHPu.$6\b71-$?\u001f\u000bt69jx";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "yX\u0012*]\t6\u0019^*2\u012aD\u0017A|_\u000b*SV~Qdy\u0018H\u007fMT$\u0018\u0012E";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl2.m(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl2.o[n] = clazz = Class.forName(p[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl2.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl2.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = RusherhackImpl2.m(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl2.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl2.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl2.g(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl2.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl2.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl2.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl2.n(266715053936650L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl2.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl2.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = RusherhackImpl2.m(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl2.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl2.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl2.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl2.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl2.n(266715053936650L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl2.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl2.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl2.n(266715053936650L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a4' || c == '\u00de' || c == '\u00ef' || c == '\u00d0') {
                field = RusherhackImpl2.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl2.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl2.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl2.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
}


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
import net.minecraft.class_1299;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.Rusherhack$115;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0280<org.rusherhack.client.impl.Rusherhack$115>, not org.rusherhack.client.impl.JsonConfigurationImpl - discarding signature.
 */
public final class RusherhackImpl42
extends JsonConfigurationImpl {
    private static final long c = RusherhackImpl47.a(-4530231502809557445L, 582382121620754367L, MethodHandles.lookup().lookupClass()).a(208788289234630L);
    private static final String n;
    private static final Object[] o;
    private static final String[] p;

    public RusherhackImpl42(String string, String c_3FC5E3) {
        RusherhackImpl42 c_BAE75E = c_3FC5E32;
        JsonConfigurationImpl c_3FC5E32 = c_3FC5E3;
        c_3FC5E3 = c_BAE75E;
        c_3FC5E3(string, (String)((Object)c_3FC5E32));
    }

    private static /* synthetic */ boolean lambda$removeEntity$0(class_1299 object, Rusherhack$115 object2) {
        long l = c ^ 0x6C7F27102A8FL;
        class_1299 class_12992 = object;
        object = object2;
        object2 = class_12992;
        return RusherhackImpl42.d("\u00cd", (Object)object, (long)-8196559691215523529L, (long)l).equals(object2);
    }

    public void field576(class_1299<?> object) {
        long l = c ^ 0xA7D7DC53780L;
        RusherhackImpl42 c_BAE75E = object2;
        Object object2 = object;
        object = c_BAE75E;
        RusherhackImpl42.d("S", (Object)object, (Object)object2, (long)-7840478188059819791L, (long)l);
        RusherhackImpl42.d("S", (Object)RusherhackImpl42.d("S", (Object)object, (long)-7840154559735331649L, (long)l), (Object)new Rusherhack$115((class_1299<?>)object2), (long)-7840246194152188397L, (long)l);
    }

    public RusherhackImpl42(String string, File c_3FC5E3) {
        RusherhackImpl42 c_BAE75E = c_3FC5E32;
        JsonConfigurationImpl c_3FC5E32 = c_3FC5E3;
        c_3FC5E3 = c_BAE75E;
        c_3FC5E3(string, (File)((Object)c_3FC5E32));
    }

    public Rusherhack$115 field339(JsonElement object) {
        long l = c ^ 0x372BD0A0973DL;
        RusherhackImpl42 c_BAE75E = object2;
        Object object2 = object;
        object = c_BAE75E;
        object2 = (class_1299)((Object)RusherhackImpl42.d("S", (Object)RusherhackImpl42.d("\u00e4", (Object)RusherhackImpl42.d("S", (Object)RusherhackImpl42.d("S", (Object)RusherhackImpl42.d("S", (Object)object2, (long)3715012412697942376L, (long)l), (Object)RusherhackImpl42.d("\u00e4", n, (long)3714534134101735405L, (long)l), (long)3715329018541793725L, (long)l), (long)3714842328169312195L, (long)l), (long)3714706676504551052L, (long)l), (long)3714950032283742477L, (long)l));
        return new Rusherhack$115((class_1299<?>)object2);
    }

    public boolean method17(class_1299<?> class_12992) {
        CallSite callSite;
        long l = c ^ 0x763EF33538BEL;
        RusherhackImpl42 c_BAE75E = callSite;
        callSite = RusherhackImpl42.d("S", (Object)RusherhackImpl42.d("S", (Object)c_BAE75E, (long)-7202292969844438143L, (long)l), (long)-7201956054097476421L, (long)l);
        CallSite callSite2 = RusherhackImpl42.d("\u00e4", (long)-7202179914296640418L, (long)l);
        while (RusherhackImpl42.d("S", (Object)callSite, (long)-7201886062948296607L, (long)l) != false) {
            boolean bl = RusherhackImpl42.d("\u00cd", (Object)((Rusherhack$115)((Object)RusherhackImpl42.d("S", (Object)callSite, (long)-7202349487119444665L, (long)l))), (long)-7201570116097203450L, (long)l).equals(class_12992);
            while (bl) {
                bl = (2 ^ 3) != 0;
                if (callSite2 == null) continue;
                return bl;
            }
        }
        return false;
    }

    public boolean field518(class_1299<?> object) {
        long l = c ^ 0x2F75ABF07ABL;
        RusherhackImpl42 c_BAE75E = object2;
        Object object2 = object;
        object = c_BAE75E;
        return (boolean)RusherhackImpl42.d("S", (Object)RusherhackImpl42.d("S", (Object)object, (long)-6694279249040558956L, (long)l), arg_0 -> RusherhackImpl42.lambda$removeEntity$0((class_1299)object2, arg_0), (long)-6693898520932979508L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        o = new Object[32];
        p = new String[32];
        RusherhackImpl42.d();
        long l = c ^ 0x74C918A41F0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("k\u0082Q\u00b6Y\u00b4\u0001\u00ff\u00be@\u00f7\u00c3\u0004\u00e6g\u00d0".getBytes("ISO-8859-1"));
                RusherhackImpl42.n = RusherhackImpl42.d(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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
            case 0 -> 7;
            case 1 -> 63;
            case 2 -> 18;
            case 3 -> 62;
            case 4 -> 59;
            case 5 -> 41;
            case 6 -> 51;
            case 7 -> 22;
            case 8 -> 26;
            case 9 -> 5;
            case 10 -> 10;
            case 11 -> 45;
            case 12 -> 49;
            case 13 -> 23;
            case 14 -> 60;
            case 15 -> 44;
            case 16 -> 31;
            case 17 -> 30;
            case 18 -> 1;
            case 19 -> 42;
            case 20 -> 29;
            case 21 -> 43;
            case 22 -> 34;
            case 23 -> 52;
            case 24 -> 17;
            case 25 -> 13;
            case 26 -> 39;
            case 27 -> 50;
            case 28 -> 56;
            case 29 -> 12;
            case 30 -> 58;
            case 31 -> 55;
            case 32 -> 3;
            case 33 -> 16;
            case 34 -> 53;
            case 35 -> 28;
            case 36 -> 35;
            case 37 -> 24;
            case 38 -> 47;
            case 39 -> 61;
            case 40 -> 40;
            case 41 -> 4;
            case 42 -> 48;
            case 43 -> 8;
            case 44 -> 33;
            case 45 -> 57;
            case 46 -> 0;
            case 47 -> 19;
            case 48 -> 46;
            case 49 -> 9;
            case 50 -> 21;
            case 51 -> 38;
            case 52 -> 36;
            case 53 -> 27;
            case 54 -> 20;
            case 55 -> 54;
            case 56 -> 37;
            case 57 -> 14;
            case 58 -> 15;
            case 59 -> 6;
            case 60 -> 25;
            case 61 -> 11;
            case 62 -> 32;
            default -> 2;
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
        RusherhackImpl42.p[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = o;
        o[0] = "tn$/,/tn3s  n%3m 5iTa3x\u007f";
        objectArray[1] = "o\u0006\u001a9\u001aJd\t\u000bvgRw\u000e\u0002?";
        objectArray[2] = "t-\"@aWj%8\u000f\u0000Rj%;O.N";
        objectArray[3] = "G&\u0007uf8K.\u0006>/0W&\u0004uK$K'/7d:A'\u001e";
        objectArray[4] = "px\\?.dlb^c4p|a\u0015r0xzdO?=av$Ne5}l$Ts6t|~H?\f}~s^c\u0011tlyZv9";
        objectArray[5] = "{O_[?KwG^\u0010vCkO\\[\u0012WwN}\u00172A{T";
        objectArray[6] = "b\u000f[7x&i\u0000Jx\u0019(b\u000bN\"";
        objectArray[7] = "\u001ee/9p\\\u0002\u007f-ejH\u0012|ftn@\u0014y<9kD\u0001{f\u03e2";
        objectArray[8] = Boolean.TYPE;
        RusherhackImpl42.p[8] = "java/lang/Boolean";
        objectArray[9] = "+\u0007W#q\u001e5\u000fMl\u0013\u00022\u0012";
        objectArray[10] = "h9dE\u0000rt#f\u0019\u001afd -\b\u001enb%wE\u001bjw'-\u02eb";
        objectArray[11] = "i\t\u000fhJvu\u0013\r4Pbe\u0010F%Tjc\u0015\u001chQnv\u0017F\u0138";
        objectArray[12] = "\u0019&\u001c\u00027/\u0007.\u0006MP.\u00165\u000b\u0017v(";
        objectArray[13] = ":N\\%g\u0007&T^y}\u00136W\u0015hy\u001b0RO%|\u001f%P\u0015\u03c1";
        objectArray[14] = ")Ox+,@\\os$=\u000f!w`#4FI";
        objectArray[15] = "X#m*/PF+wegP\\!o\"nK\u001c\u0012i.eLQ#o.";
        objectArray[16] = " \u0014;ZNmv\u0013|$D16\u0015dHvazD3$\\crD=\u001bB!-u9\u001c\u001af8\u00168FQ1J";
        objectArray[17] = "^\u0010a`T\u0017\r\u0007a6/\u0314cCe \u001e\u0014\u0002\u0001.3WkSG#'D\u0007\u0007\u001ba,/";
        objectArray[18] = ">*BmR^|aQ$-Pimv'vC~pY3-B;)\u000eb\u0012\\yv?";
        objectArray[19] = "xi\u0000\f\t\u001c,5B\u0007b\u04b6H=\u001cN\u001c\u001fyk\u001b\t";
        objectArray[20] = "\u0016M\u0003-V\u0011DP\u001a fPEV\u00182\u000bkF3\u0016\"\r\u0013J\b\u0001s\u001eT(\u000e\u0007'\u000fD\u0017S\u0013,\u0007*";
        objectArray[21] = "\u0018/\u0014n{RK8\u00148\u0000\u048a%,Jk~A\u0014zM,\u0000\u0013]-B=?NI&JS";
        objectArray[22] = "YU\rguY\u000bH\u0014jE\u000b\u000bGq:)\u001f\u0007W\u001e8.R]+L~.\u000b\t\u0014\u0011j%\u0003g";
        objectArray[23] = "E&RM\u0014{\u0005sWFem~4W\u000eT\u007fA*\u0015Qe<AqY\bZ\"\u0003.h";
        objectArray[24] = "\fi\u001c1t,[mS>\u0005&Q}]^9,Am]1;+\f7!";
        objectArray[25] = "hF\u0002h9\n(\u001e\u001b(\u0000\u0232WB\u001eoa\\l\u0010\u0003vll";
        objectArray[26] = "}x\u0007@\u0016H}jDE,\u057aL#FB\u0010L}|\\R]0";
        objectArray[27] = " 6V\u001bszyqH\u000e\fsv15\f3$*s\n\u0012q{\u001bw\u000e\f=cz5E\u001ft\u001c";
        objectArray[28] = "L4\u0002`UG\u000e\u007f\u0011)*I\u001bs6*h]\u0011i8;HK\u001ds\u007fjQE\u001cp\u00193\u0016[\t\u000f";
        objectArray[29] = "\u0017w1r+;\u0016-z%Y7@3\nt5%M3ev2h\u0017O";
        objectArray[30] = "B(F\u0000\t\u0002\u00105_\r9X\u0000;@\bE^\u0006V\n\u0005\u0004V\r:]\u0001KY|";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "\u0011PrD\u0011/FT=K`#HO\tF\u0010?!\t7@\t-\u001eT#K\u0001C";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl42.m(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl42.o[n] = clazz = Class.forName(p[n]);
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
        Field field = RusherhackImpl42.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl42.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = RusherhackImpl42.m(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl42.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl42.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl42.g(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl42.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl42.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl42.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl42.n(445303966381922L, 0L);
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
        Method method = RusherhackImpl42.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl42.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = RusherhackImpl42.m(l, l2);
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
                clazz3 = RusherhackImpl42.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl42.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl42.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl42.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl42.n(445303966381922L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl42.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl42.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl42.n(445303966381922L, 0L);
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
            if (c == '\u00cd' || c == 'T' || c == '\u00ca' || c == 'w') {
                field = RusherhackImpl42.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl42.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl42.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl42" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl42.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import java.util.Optional;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_156;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl14
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor
    @CommandExecutor$Argument(value={"subfolder"})
    private String field463(Optional<String> var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public CommandImpl14() {
        super(RusherhackImpl15.string74("ZmPsSrYyPo"), "Opens a folder to the rusherhack directory");
        long l = b ^ 0x642EDD4006F3L;
        CommandImpl14 c_DAF589 = this;
        long unused0 = 0x4D14F2C0A7B7581CL ^ l;
        long unused1 = 0x67D29CF397B46F45L ^ l;
        String[] stringArray = new String[3 >> 1];
        long unused2 = 0xFD33DB3D3D02ABEL ^ l;
        stringArray[2 & 5] = RusherhackImpl15.string74("SrYyPo");
        c_DAF589.addAliases(stringArray);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x45D5;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl14", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            CommandImpl14.d[n2] = CommandImpl14.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl14.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 35;
            case 2 -> 31;
            case 3 -> 9;
            case 4 -> 47;
            case 5 -> 57;
            case 6 -> 7;
            case 7 -> 30;
            case 8 -> 15;
            case 9 -> 17;
            case 10 -> 16;
            case 11 -> 32;
            case 12 -> 28;
            case 13 -> 39;
            case 14 -> 21;
            case 15 -> 63;
            case 16 -> 11;
            case 17 -> 26;
            case 18 -> 38;
            case 19 -> 18;
            case 20 -> 46;
            case 21 -> 60;
            case 22 -> 59;
            case 23 -> 33;
            case 24 -> 49;
            case 25 -> 51;
            case 26 -> 61;
            case 27 -> 20;
            case 28 -> 24;
            case 29 -> 43;
            case 30 -> 27;
            case 31 -> 53;
            case 32 -> 40;
            case 33 -> 52;
            case 34 -> 8;
            case 35 -> 10;
            case 36 -> 50;
            case 37 -> 54;
            case 38 -> 19;
            case 39 -> 4;
            case 40 -> 2;
            case 41 -> 44;
            case 42 -> 5;
            case 43 -> 58;
            case 44 -> 62;
            case 45 -> 6;
            case 46 -> 3;
            case 47 -> 56;
            case 48 -> 37;
            case 49 -> 0;
            case 50 -> 34;
            case 51 -> 14;
            case 52 -> 25;
            case 53 -> 36;
            case 54 -> 48;
            case 55 -> 13;
            case 56 -> 12;
            case 57 -> 1;
            case 58 -> 22;
            case 59 -> 23;
            case 60 -> 42;
            case 61 -> 55;
            case 62 -> 41;
            default -> 29;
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
        CommandImpl14.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "cn\bLvg\u007ft\n\u0010lsowA\u0001k`i2\f\ri\u007fmr\u000bLEp\u007fh\u001d\u0003gfOs\u0002\u000fe|h";
        objectArray[1] = "Znz>:\u0003/Nq1+LRVb6\"\u0005:";
        objectArray[2] = Void.TYPE;
        CommandImpl14.i[2] = "java/lang/Void";
        objectArray[3] = "\u001e\u0002K\r\u001em\u0002\u0018IQ\u0004y\u0012\u001b\u0002@\u0000q\u0014\u001eX\r\u03a8";
        objectArray[4] = "FSN2\u00102M\\_}m*^[V4";
        objectArray[5] = "\u0000y-]0\u0018\u001cc/\u0001*\f\f`d\u0010.\u0004\ne>]+\u0000\u001fgd\u00c9";
        objectArray[6] = "\u0014\u00004`\rv\u0011O\u0004hOz";
        objectArray[7] = Boolean.TYPE;
        CommandImpl14.i[7] = "java/lang/Boolean";
        objectArray[8] = "P\u0006t\u0006\"iN\u000enI_yN";
        objectArray[9] = "=P^^H?6_O\u0011)1=TKK";
        objectArray[10] = "P\f$){;L\u0016&ua/\\\u0015mde'Z\u00107)h>VP hg(V\u0019mDf Y\u0017$r{/K\u0017,i";
        objectArray[11] = "z-R\u001f\u0013?y#\n\u0018T=ubt\u001fI9";
        objectArray[12] = " @n\u0000qI<Zl\\k],Y'MoU*\\}\u0000bL&\u001c|ZjP<\u001cfLiY,Fz\u0000SP.Kl\\NY<AhIf";
        objectArray[13] = "\ts08F\u0015\u0017{*w!\u0014\u0006`'-\u0007\u0012";
        objectArray[14] = "\u0003\u0006h/uG\u0003\u0006\u007fsyH\u0019M\u007fmy]\u001e<-4.";
        objectArray[15] = "qT{\u0000q\u0010qTl\\}\u001fk\u001flB}\nln>\u001b*]|]n]o&.\u00047";
        objectArray[16] = "]vZ2N\u0017AlXnT\u0003Qo\u0013\u007fP\u000bWjI2\u0463";
        objectArray[17] = "aH&\u0004\u0006o}R$X\u001c{mQoI\u0018skT5\u0004\u001dw~Vo\u035d";
        objectArray[18] = "\u0002>\u0019h\u0010c\u0002>\u000e4\u001cl\u0018u\u000e*\u001cy\u001f\u0004\\sL";
        objectArray[19] = "\u001e\n:{\u0019[\u0000\u0002 4x^\u0000\u0002#tVB";
        objectArray[20] = "^e\fSJeB\u007f\u000e\u000fPqR|E\u001eTyTy\u001fSY`X9,\u0011WrP{\u0018";
        objectArray[21] = "$j2;O\u001b$j%gC\u0014>!%yC\u00019Pu$\u0012";
        objectArray[22] = "\u0014L<\u0007e=V\u0007'\u0004\u001a\u020e/\f=\u0010j,\u0010S'\u0019fP";
        objectArray[23] = "\u0012=\u001a\\mf\t.@-4v\u001d\u000b@L4a\u001c9$V?y\u001a>]\u0014#aqx\u001dR6#\u001bs^Jf\u001a";
        objectArray[24] = "F'\u001eIs\u0003\u0004\"\u001eS\u001a\u0003\n>\u0017WanG4\u0007\u0011h\f\u001an\u0010J\u001a";
        objectArray[25] = "}mK\u001aS\u001b=k\t[j\u0006.\u0016\f\u0006WZ+wK\u0005T\u0011@(^WQ\n!o]T\u001aa~z\u000fQ\u0001\u00009y\f\u001aj\\;oBS\u0010\u001c=-\u0003j";
        objectArray[26] = "uA3T`w#\u000e?X\u0000\u0002\r6@dO\u001e\u00061ThK\u0015\r*_%?46\u0010eU=+q\b";
        objectArray[27] = "\r[\u0012R5r\u000fDUJ^~Uh\u000fV3\u0002\u000e^\u001cP7oL[\u001cJ^";
        objectArray[28] = "\u000eT\u0015zer\u000fJ\u0004<\u0014#>\u001f\u0017+ds\u0001@\r\"h\u000f\u0004X\u00032h0[B\n>\u0014";
        objectArray[29] = "e\tmzMpg\u0016*b&z7\u000fv~XmZNlsV|e\u0011vzZ\u0000e\tmzMpg\u0016*b&";
        objectArray[30] = "0h\t}n\u0014j:E$\u000bHlwD@5B<<S!rA?w8";
        objectArray[31] = "^!DqJfK L1 }Z1\u001dlLO\tsM\u000bI|\r3@zKuUs}";
        objectArray[32] = "\u00119^AkI\u0004%GF\u0012\u029f{`\\Yp\u001e\u0016\"YYj";
        objectArray[33] = "\u0000t;a\r\u0016Bq;{d\u001aG@(y\t\u0010@k3rdFWgsq\u0006\u001b\rp(\u0003";
        objectArray[34] = "+[\r&3!$]^,Tp@\n\u0018q.i%\u000eU25\u0019+\u001dU:$|/P\u0016!T";
        objectArray[35] = "lHE\u007f\b~nA\u001d?5jhP\u001ffYX;\u0013E\u0001\twwN\u0016lKrwT\u007f;\fpn\u0015\u00150Oh>,";
        objectArray[36] = "\u001c g\f\u001afAr*\tg9\u001dbW]\u000bkKu6\u001a\bh\u0000\u001e";
        objectArray[37] = "GJ*kz)\u001a\u0018gn\u0007xP9\u007f|{h+Iqo=kI\u0014+xf\u0019";
        objectArray[38] = "\u001e\u001aa2\u0019VDH-k|\fF\u000e\u0016b\f\u0010/H;dF\u001eM\u0015as\u001dl";
        objectArray[39] = "`G+R\u0007^ Ai\u0013>E!Q(KBC'<cM\u000f\u00198\u00069\u001fC@]";
        objectArray[40] = "\u001e\u0011%dpG\bD>#\u001fH\u0018-7bxRMI>|`P";
        objectArray[41] = "\u001b\u0004\u001e\u0010,u\u001b\u001e\u000b\u000bO\u02a1!Z\u001d\u0013?1\u001e\u0005\u0007\u001a3M\u001b\u001d\t\n3rD\u0007\u0000\u0006O";
        Object[] objectArray2 = objectArray;
        objectArray[42] = ")]FN)\u0013 C^L\u0017\u0019%JE]@Nz\u0016\u001e1+\u000f6EH\\i\n6_";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl14.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl14.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl14.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl14.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl14.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl14.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl14.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl14.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl14.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl14.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl14.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl14.n(646433277036153L, 0L);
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
        Method method = CommandImpl14.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl14.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl14.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = CommandImpl14.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl14.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl14.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl14.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl14.n(646433277036153L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl14.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl14.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl14.n(646433277036153L, 0L);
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
            if (c == '\u00ea' || c == 'y' || c == 'a' || c == '\u00d3') {
                field = CommandImpl14.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl14.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl14.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl14.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl14.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


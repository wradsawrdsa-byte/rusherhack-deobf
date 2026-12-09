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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl10
extends Command {
    private static final long b = RusherhackImpl47.a(-946641345478395225L, 7176939566699406371L, MethodHandles.lookup().lookupClass()).a(71919033462085L);
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor
    @CommandExecutor$Argument(value={"command"})
    public void field589(StringCapture var1_1) {

    }
    public CommandImpl10() {
        super(RusherhackImpl31.p("(#8+>-$'"), "Command wrapper for baritone");
        long l = b ^ 0x2182CB6D9E14L;
        CommandImpl10 c_9DC813 = this;
        long unused0 = 0x7449C8E735E2CF7FL ^ l;
        long unused1 = 0x46F2AD42FEA1DDFEL ^ l;
        String[] stringArray = new String[2 ^ 3];
        stringArray[3 ^ 3] = RusherhackImpl31.p(" ");
        c_9DC813.addAliases(stringArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[33];
        i = new String[33];
        CommandImpl10.d();
        g = new HashMap(13);
        long l = b ^ 0x1B04BC8A1C82L;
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00f4Fr\u00822E\u0093d\u0014ZX\u009c\u00f9Hn\u00ea\u00b3\u0010\u0003\u001a7R\u0081$\u0094$X\u00d9\u00cd\u0096\u0095\u00ee\u00cd\u0011\u00f8&\u00991\u008b\u00e6\u00e5_\u0087\u0090\u00ee\u0006\u00a4\u00ebH\u0085>\u009f\u00aa\u009f\u001b\u00f0\u00e6\u00dc\u0010\u0090\u0014\u0082X\u0005r\u008d\u000fhz\u0090\u000b\u00d8h\u00d4\u007f\u0013\u00e4\u00fe{c\u00fb`\u008e\u000e\u0015\u00a7\u00a9R\u00f1\u00d8\u008c\u0006\u00d1\bzQT\u00c2\u00ad\u0094y\u0097\u001bE\u0018t\u00c2\u00bd\u00f1C\u00feh#{4\u00f4\u0005v(\u0002X 0\u00d2\u00b1\u00ebY\u000etE\u008b\u0001\u00a0K\u00bc\u00c5T^\u00e8\u00f5\u00c3$\u00d1U0\u0089\u00c0\u00d1\u0089\\\u00b3\u00d3\u00df<";
        int n2 = "\u00f4Fr\u00822E\u0093d\u0014ZX\u009c\u00f9Hn\u00ea\u00b3\u0010\u0003\u001a7R\u0081$\u0094$X\u00d9\u00cd\u0096\u0095\u00ee\u00cd\u0011\u00f8&\u00991\u008b\u00e6\u00e5_\u0087\u0090\u00ee\u0006\u00a4\u00ebH\u0085>\u009f\u00aa\u009f\u001b\u00f0\u00e6\u00dc\u0010\u0090\u0014\u0082X\u0005r\u008d\u000fhz\u0090\u000b\u00d8h\u00d4\u007f\u0013\u00e4\u00fe{c\u00fb`\u008e\u000e\u0015\u00a7\u00a9R\u00f1\u00d8\u008c\u0006\u00d1\bzQT\u00c2\u00ad\u0094y\u0097\u001bE\u0018t\u00c2\u00bd\u00f1C\u00feh#{4\u00f4\u0005v(\u0002X 0\u00d2\u00b1\u00ebY\u000etE\u008b\u0001\u00a0K\u00bc\u00c5T^\u00e8\u00f5\u00c3$\u00d1U0\u0089\u00c0\u00d1\u0089\\\u00b3\u00d3\u00df<".length();
        int n3 = 48;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CommandImpl10.b(byArray3).intern();
            if ((n4 += n3) >= n2) {
                c = stringArray;
                d = new String[3];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x76C3;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl10", exception);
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
            CommandImpl10.d[n2] = CommandImpl10.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl10.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl10" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 15;
            case 1 -> 60;
            case 2 -> 8;
            case 3 -> 20;
            case 4 -> 62;
            case 5 -> 50;
            case 6 -> 12;
            case 7 -> 28;
            case 8 -> 6;
            case 9 -> 32;
            case 10 -> 30;
            case 11 -> 11;
            case 12 -> 55;
            case 13 -> 2;
            case 14 -> 24;
            case 15 -> 54;
            case 16 -> 61;
            case 17 -> 36;
            case 18 -> 26;
            case 19 -> 47;
            case 20 -> 21;
            case 21 -> 5;
            case 22 -> 9;
            case 23 -> 37;
            case 24 -> 49;
            case 25 -> 33;
            case 26 -> 22;
            case 27 -> 31;
            case 28 -> 34;
            case 29 -> 19;
            case 30 -> 52;
            case 31 -> 7;
            case 32 -> 57;
            case 33 -> 17;
            case 34 -> 38;
            case 35 -> 42;
            case 36 -> 59;
            case 37 -> 40;
            case 38 -> 44;
            case 39 -> 43;
            case 40 -> 25;
            case 41 -> 4;
            case 42 -> 16;
            case 43 -> 46;
            case 44 -> 51;
            case 45 -> 35;
            case 46 -> 27;
            case 47 -> 53;
            case 48 -> 14;
            case 49 -> 45;
            case 50 -> 0;
            case 51 -> 23;
            case 52 -> 48;
            case 53 -> 1;
            case 54 -> 10;
            case 55 -> 58;
            case 56 -> 3;
            case 57 -> 39;
            case 58 -> 18;
            case 59 -> 56;
            case 60 -> 29;
            case 61 -> 13;
            case 62 -> 41;
            default -> 63;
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
        CommandImpl10.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "\ty$[J.\u0005}xSN(EZ7@W5\u0004v3sn\b";
        objectArray[1] = "5[TeZ%9_\bm^#ysdm\\##UHi~88LOhK8";
        objectArray[2] = "l\u0018\f\u000bQ\u0001`\u001cP\u0003U\u0007 0<\u0003W\u0007z\u0016\u0010\u0007";
        objectArray[3] = "F\u0007L\u001c-5Z\u001dN@7!J\u001e\u0005Q3)L\u001b_\u001c>0@[YW1$L\u0007\u0005`:.M\u0010Yq0.]\u0010SF";
        objectArray[4] = "F64;r\nM9%t\u000f\u0012^>,=";
        objectArray[5] = "\u0019x:z\u0000\u001f\u0005b8&\u001a\u000b\u0015as7\u001d\u0018\u0013$>;\u001f\u0007\u0017d9z\u0013\u0018\u0011\u007f01\u001c\u001eXY)&\u001b\u0004\u0011I<$\u0006\u001f\u0004o";
        objectArray[6] = "\u0015\\\u0003\u000bU \tF\u0001WO4\u0019EJFK<\u001f@\u0010\u000bN8\nBJ\u009f";
        objectArray[7] = "It\u0011{?bIt\u0006'3mS?\u000693xTNVdb";
        objectArray[8] = "\u000f& v=P\u000f&7*1_\u0015m741J\u0012\u001cclf";
        objectArray[9] = "|a\u000eFQ\u0000|a\u0019\u001a]\u000ff*\u0019\u0004]\u001aa[L[\u0004";
        objectArray[10] = "}.5wY|q*i\u007f]z1,(s@rq+isL}~(\"l\u0003Z\\ *sL}{\u0002&pLtz=";
        objectArray[11] = Boolean.TYPE;
        CommandImpl10.i[11] = "java/lang/Boolean";
        objectArray[12] = "y\u007fr\u0016(^eepJ2Juf;[6Bsca\u0016;[\u007f#RT5Iwaf";
        objectArray[13] = "A\u0000O#GT]\u001aM\u007f]@M\u0019\u0006nYHK\u001c\\#\\L^\u001e\u0006b";
        objectArray[14] = "2KoG\u0015\u00062Kx\u001b\u0019\t(\u0000x\u0005\u0019\u001c/q*\\I";
        objectArray[15] = "\tHO\u0012\u0004\u0004\u0015RMN\u001e\u0010\u0005Q\u0006_\u001a\u0018\u0003T\\\u0012\u001f\u001c\u0016V\u0006\u03b4";
        objectArray[16] = "@x\\R/L\\b^\u000e5XLa\u0015\u001f2KJ$X\u00130TNd_R\u001c[\\~I\u001d>MleV\u0011<WK";
        objectArray[17] = "*`T)at_@_&p;\"XL!yrJ";
        objectArray[18] = Void.TYPE;
        CommandImpl10.i[18] = "java/lang/Void";
        objectArray[19] = "H\u0016'1?zC\u00196~^tH\u00122$";
        objectArray[20] = "^9n/H\u0003\u00021>BZ\u0010\u0018Xu%K\u001c\bmuBI\u0012]\u007fu{W\u0019\\\u0000";
        objectArray[21] = "\u001fA\u0000^Sh\u0001J\u0001!F<\u001fvC@L8\u0019_sHS0\u001fI_L)h\u0018\u0013UM\u0013h\t\u0011\u0007!";
        objectArray[22] = "i\u001b\bt%\f,\u001a\n~UOS\u0010Xd4\u0005<L\u0004|(ch\u0012\u001dy3\f4N\u0005eU";
        objectArray[23] = "I#\u0010h+7JwDu\u0015r\t`Joz\tN#Whsf\u0012\u007fOt\u0015";
        objectArray[24] = "cI\u001fGy73EZOI3\n\u0015X](-eI\u0004E4K1\u0017\u001d@/$mK\u0005\\I";
        objectArray[25] = "l>\u0010#g\u0010n!\u001b\u007fW\u022aPbY36\u0012?>\u0005+*t";
        objectArray[26] = "%\f\u0010\u00003||\u0003AY\fyx\u001fEQ[.&H\u001d=2)d\u000fSDiuf\u0002";
        objectArray[27] = "7o6E\u001e\u000e24.\u0018a\u00171e\u000eG\u0000\u0017&d<#\u000b\u000ea66Q\u001b\u001bd1GO]\u001a16=\u001b\nN\"\t";
        objectArray[28] = "9{Rh5\u0015`t\u00031\n\u0010dh\u00079]G;5\\U4\u001a~l\\*5\u0015ht";
        objectArray[29] = "\u001cTGPs?\u001cEE\u0002\u001fjHS1[z`LI\u0016yvcL@\u0017F\u001f:KMK\r`g@W\u0006<";
        objectArray[30] = "\u0012vL\u0007.\u007fO}VJ\u001fm]uEKcm-#\u0017J~fB\u007fKRb\u0000\u0012a\u0015Dz=\u001d$\u0016R\u001f";
        objectArray[31] = "3$\u0002y\u001eez:\u0010 \"nh_@d\u00136<4\u0019kBo";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "v\u001b\u0011M\u0018\n#KP\u0012r\u0002G\u0016\\\\\r\u0002?_BTKkv[QR\u001b\u0013?EY\u0014r";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl10.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl10.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl10.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl10.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl10.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl10.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl10.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl10.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl10.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl10.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl10.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl10.n(1401164618685759L, 0L);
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
        Method method = CommandImpl10.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl10.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl10.m(l, l2);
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
                clazz3 = CommandImpl10.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl10.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl10.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl10.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl10.n(1401164618685759L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl10.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl10.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl10.n(1401164618685759L, 0L);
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
            if (c == '\u00f4' || c == '\u00eb' || c == '\u00fe' || c == '\u00ca') {
                field = CommandImpl10.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl10.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl10.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl10.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


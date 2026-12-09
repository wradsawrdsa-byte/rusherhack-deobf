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
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class sendCommand
extends Command {
    private static Setting[] invoke92;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public sendCommand() {
        super("send", "Send a chat message to the server");
        long l = b ^ 0x4F8A28EAE477L;
        Setting[] settingArray = sendCommand.string158();
        sendCommand c_A2CE92 = this;
        long unused0 = 0x614626E14A585ECAL ^ l;
        long unused1 = 0x7686A99451129492L ^ l;
        String[] stringArray = new String[2 ^ 3];
        long unused2 = 0x4864D86B11E5FCD0L ^ l;
        stringArray[2 & 5] = EnchantReference.$("R*P6");
        c_A2CE92.addAliases(stringArray);
        Setting[] settingArray2 = settingArray;
        try {
            if (!Setting.string87()) {
                sendCommand.b("F", (Object)new Setting[4], (long)6467560756810889563L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw sendCommand.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor
    @CommandExecutor$Argument(value={"string"})
    private void string13(StringCapture var1_1) {

    }
    public static void string101(Setting[] settingArray) {
        invoke92 = settingArray;
    }

    public static Setting[] string158() {
        return invoke92;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x378B;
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
                throw new RuntimeException("org/rusherhack/client/impl/sendCommand", exception);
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
            sendCommand.d[n2] = sendCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = sendCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/sendCommand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 13;
            case 1 -> 2;
            case 2 -> 58;
            case 3 -> 33;
            case 4 -> 1;
            case 5 -> 22;
            case 6 -> 18;
            case 7 -> 56;
            case 8 -> 47;
            case 9 -> 8;
            case 10 -> 60;
            case 11 -> 20;
            case 12 -> 34;
            case 13 -> 50;
            case 14 -> 61;
            case 15 -> 7;
            case 16 -> 31;
            case 17 -> 52;
            case 18 -> 12;
            case 19 -> 38;
            case 20 -> 23;
            case 21 -> 45;
            case 22 -> 37;
            case 23 -> 14;
            case 24 -> 62;
            case 25 -> 32;
            case 26 -> 53;
            case 27 -> 51;
            case 28 -> 40;
            case 29 -> 35;
            case 30 -> 21;
            case 31 -> 5;
            case 32 -> 15;
            case 33 -> 43;
            case 34 -> 29;
            case 35 -> 55;
            case 36 -> 10;
            case 37 -> 9;
            case 38 -> 28;
            case 39 -> 44;
            case 40 -> 54;
            case 41 -> 42;
            case 42 -> 4;
            case 43 -> 17;
            case 44 -> 24;
            case 45 -> 63;
            case 46 -> 16;
            case 47 -> 3;
            case 48 -> 49;
            case 49 -> 57;
            case 50 -> 46;
            case 51 -> 36;
            case 52 -> 11;
            case 53 -> 59;
            case 54 -> 30;
            case 55 -> 19;
            case 56 -> 27;
            case 57 -> 25;
            case 58 -> 39;
            case 59 -> 6;
            case 60 -> 26;
            case 61 -> 0;
            case 62 -> 41;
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
        sendCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "js\tQ-0vi\u000b\r7$fj@\u001c07`/\u001d\u001a+1lo\tQ\f qu\u0007\u00118";
        objectArray[1] = Boolean.TYPE;
        sendCommand.i[1] = "java/lang/Boolean";
        objectArray[2] = "[%L\u0003K8G?N_Q,W<\u0005NU$Q9_\u0003P D;\u0005\u0225";
        objectArray[3] = "CD\u0004\b\u0016`j}\u0018\u0012\u0014<pi\b\u0011_-wz\u000eT\u0002+l|\u0002\u0014\u0016`Km\u001f\u000e\u0018 \u007f3";
        objectArray[4] = Void.TYPE;
        sendCommand.i[4] = "java/lang/Void";
        objectArray[5] = "xS\u0011\u0011'\u001ddI\u0013M=\ttJX\\:\u001ar\u000f\u0015P8\u0005vO\u0012\u0011\u0014\ndU\u0004^6\u001cTN\u001bR4\u0006s";
        objectArray[6] = ")\u000eF7Qi\\.M8@&!6^?IoI";
        objectArray[7] = "\u0018\rp,\u0016\u001e\u0018\rgp\u001a\u0011\u0002Fgn\u001a\u0004\u0005757J";
        objectArray[8] = "Q5\u001c,)rx\f\u00006+.b\u0018\u00105`?e\u000b\u0016p=9~\r\u001a0)rY\u001c\u0007*'2mB";
        objectArray[9] = "\u0013P\u007f\bQx\u000fJ}TKl\u001fI6EOd\u0019Ll\bB}\u0015\f~CBy\tP}\b@b\u0011OyHG#\u001dP\u007f\bfc\u001fJyHW_\u0019D}TFc\u001fG";
        objectArray[10] = "\\\u000eI`\u001f=W\u0001X/b%D\u0006Qf";
        objectArray[11] = "1&Ps}o-<R/g{=?\u0019>`h;zT2bw?:Ssnh9!Z8anp\u0007C/ft9\u0017V-{o,1";
        objectArray[12] = "0sl\u007f\u001e_0s{#\u0012P*8{=\u0012E-I+`C";
        objectArray[13] = "[\u0018wQr%[\u0018`\r~*AS`\u0013~?F\"4K)";
        objectArray[14] = ">Np\u0002Xo>Ng^T`$\u0005g@Tu#t2\u001f\u0001";
        objectArray[15] = "pXQ\u001e5MpXFB9Bj\u0013F\\9Wmb\u0013\u0003`";
        objectArray[16] = "\u00179j\u0011\u0018/\u000b#hM\u0002;\u001b #\\\u00063\u001d%y\u0011\u000b*\u0011eJS\u00058\u0019'~";
        objectArray[17] = Integer.TYPE;
        sendCommand.i[17] = "java/lang/Integer";
        objectArray[18] = "iT\u0011\n;Ib[\u0000EZGiP\u0004\u001f";
        objectArray[19] = "e\u0019_z?'<YJ+@:)_D\"/AjN@611,\u0014T6@";
        objectArray[20] = "/|C\n}kox\u000f`\u03daVh'\u0002\u0002zkh#\u001c`";
        objectArray[21] = "\u0014f \u0003kNHb,\u000f\u0016\u0458->6\u0016wI\\h-\fvt\u00169q\u0007tLB{~\u0005\u0016";
        objectArray[22] = "#\ru?*\u0012h\u001b4~U\u0007r\u001coo\u0002P,K7\u0003dX\"\u001asljUs\u0015";
        objectArray[23] = "rr\u00078VB%q\f?.M%c~2OM2bLV\u0012E,uW9\u0014Zxf7m\u0014\u001b(m\u000f9V\u0014*\u000f";
        objectArray[24] = "\u00132n&] O6b* s*jo)@`\u0013(jr\u001b\u001a\u00178j#Z#U=1x ";
        objectArray[25] = "\u0002&LJ8\u0006\u001a'\u001eK_\r\u0006eNJ3?W$\u0011\u0017nhTrK_.\u0018\u0012(___SQ&OOg\u0007\u0013)M-";
        objectArray[26] = "\u001fNJ+zB\u0011C\u001b$\u0002CO\u0012\u001f,U\u0016\u001fCG@k\u0012L\u0018\u001c.s\u0013\u001e\u0019";
        objectArray[27] = "Q\t\u00061R\u0017\u001a\u001fGp-\u0002\u0000\u0018\u001cazU_EG\rGT\u001c\u000f\u0002wQS^\u0005";
        objectArray[28] = ".\u001c)\u001dwC6\u001d{\u001c\u0010H*_+\u001d|z{\u001etA(-xH.\ba]>\u0012:\b\u0010\u0016}\u001c*\u0018(B?\u0013(z";
        objectArray[29] = "_L\u0017lh>\u0003H\u001b`\u0015\u057af\u0014\u0001yt9\u0017B\u001acu\u0004";
        objectArray[30] = "\u0011\\eY@\"W\u0006qY1)R^zWJ\rOK`+\u000e9KEq[Hc_E\u0000QW.LL=QS0.";
        objectArray[31] = "Y\u007fx-v3\bu&&\u0015hXOsak1L48w*p";
        objectArray[32] = "49\u0003\u001a\u000f\u001frc\u0017\u001a~\u0014v8\u001d\u0014\u0004\u000em=f\u0003@\u00053lW\u0005\u001b\u000fkRY\u0003\u001b\u001dz\"\u001fY\u000f\u001d\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "|*\u000eB\u007f+8s\u0019D\u001e=Bq\u0002Gl`27XSl\u0011}%\fPoa;\u007f\u0018P\u001e";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = sendCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                sendCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = sendCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = sendCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = sendCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = sendCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = sendCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = sendCommand.g(clazz3, string2, clazz2)) != null) {
                    sendCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = sendCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        sendCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = sendCommand.n(1272641797595216L, 0L);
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
        Method method = sendCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = sendCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = sendCommand.m(l, l2);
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
                clazz3 = sendCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = sendCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = sendCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        sendCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = sendCommand.n(1272641797595216L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = sendCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        sendCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = sendCommand.n(1272641797595216L, 0L);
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
            if (c == '\u00d9' || c == 't' || c == 'l' || c == 'Y') {
                field = sendCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d9' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = sendCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = sendCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/sendCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(sendCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(sendCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


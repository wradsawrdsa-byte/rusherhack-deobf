/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class BlockListSetting$1
extends AbstractCommand {
    public final /* synthetic */ BlockListSetting this$0;
    private static final long a = RusherhackImpl47.a(4005319723676049143L, -6873827019182865955L, MethodHandles.lookup().lookupClass()).a(218220022095768L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    public BlockListSetting$1(BlockListSetting blockListSetting, AbstractCommand abstractCommand, String string, String object) {
        BlockListSetting$1 blockListSetting$1 = object2;
        Object object2 = object;
        object = blockListSetting$1;
        ((BlockListSetting$1)object).this$0 = blockListSetting;
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"block"})
    public String addBlock(BlockReference blockReference) {
        long l = a ^ 0xD88B945D3DL;
        BlockListSetting$1 blockListSetting$1 = string;
        String string = blockReference.description();
        BlockListSetting$1.a("w", (Object)blockListSetting$1.this$0, (Object)blockReference.blocks(), (long)-2535428744827581796L, (long)l);
        Object[] objectArray = new Object[2];
        objectArray[5 >> 3] = string;
        objectArray[5 >> 2] = blockListSetting$1.this$0.getDisplayString();
        return BlockListSetting$1.a("n", BindManagerBase.$(b), (Object)objectArray, (long)-2535325328242495192L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[18];
        d = new String[18];
        BlockListSetting$1.a();
        long l = a ^ 0x665616B95F58L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("X1\u00f9\u00ec\u00af\u00fd\u0013\u00bcn\u00d3\u0082\u00dc\u0016\r\u0014\u00c9\u0094\u00bf\u00e4\u00f1h\u00e5\u00bem\u00f0^P\u00ca2\u000f\u00c1\u0095".getBytes("ISO-8859-1"));
                b = BlockListSetting$1.b(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 32;
            case 1 -> 40;
            case 2 -> 38;
            case 3 -> 11;
            case 4 -> 20;
            case 5 -> 34;
            case 6 -> 19;
            case 7 -> 55;
            case 8 -> 51;
            case 9 -> 33;
            case 10 -> 5;
            case 11 -> 37;
            case 12 -> 12;
            case 13 -> 49;
            case 14 -> 17;
            case 15 -> 62;
            case 16 -> 47;
            case 17 -> 42;
            case 18 -> 23;
            case 19 -> 45;
            case 20 -> 57;
            case 21 -> 46;
            case 22 -> 44;
            case 23 -> 28;
            case 24 -> 25;
            case 25 -> 15;
            case 26 -> 1;
            case 27 -> 41;
            case 28 -> 29;
            case 29 -> 31;
            case 30 -> 60;
            case 31 -> 35;
            case 32 -> 36;
            case 33 -> 43;
            case 34 -> 18;
            case 35 -> 6;
            case 36 -> 56;
            case 37 -> 8;
            case 38 -> 16;
            case 39 -> 2;
            case 40 -> 26;
            case 41 -> 53;
            case 42 -> 3;
            case 43 -> 9;
            case 44 -> 48;
            case 45 -> 14;
            case 46 -> 39;
            case 47 -> 61;
            case 48 -> 30;
            case 49 -> 58;
            case 50 -> 0;
            case 51 -> 10;
            case 52 -> 22;
            case 53 -> 21;
            case 54 -> 24;
            case 55 -> 27;
            case 56 -> 4;
            case 57 -> 59;
            case 58 -> 54;
            case 59 -> 7;
            case 60 -> 63;
            case 61 -> 50;
            case 62 -> 52;
            default -> 13;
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
        BlockListSetting$1.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "\u0007n\f\u0001Ek\u001bt\u000e]_\u007f\u000bwELXl\r2\u0018JCj\u0001r\f\u0001{w\u001bh8JCj\u0001r\f";
        objectArray[1] = "\u0007/P\u000e+\u0011r\u000f[\u0001:^\u0013\u0001P\n>\u0004g";
        objectArray[2] = Boolean.TYPE;
        BlockListSetting$1.d[2] = "java/lang/Boolean";
        objectArray[3] = "<m\u0019UKF w\u001b\tQR0tP\u0018UZ6q\nUXC:1\r\u001eMG:q\u0019U{_<|\u00157P@'L\u001b\u000fMZ=xZJ";
        objectArray[4] = "|vJ\u0017\rc`lHK\u0017wpo\u0003Z\u0013\u007fvjY\u0017\u001efz*^\\\u000bbzjJ\u0017=z|gFu\u0016egWHM\u000b\u007f}c";
        objectArray[5] = "*6=,\u001di6,?p\u0007}&/ta\u0000n j8k\u0001xk\u00063l\u000bQ$*;e\nn\u0007%)g";
        objectArray[6] = "c\u000byOq\u0014h\u0004h\u0000\f\f{\u0003aI";
        objectArray[7] = ">qo d\u0002\"km|~\u00162h&mz\u001e4m| w\u00078-nkw\u0003$qm u\u0018<ni`rY0qo T\u001b>`c\\s\u00114qm`u\u0012";
        objectArray[8] = "\u0005$zWn!p\u0004qX\u007fn\u0011\nzS{4e";
        objectArray[9] = "5o~mMK\u0003J~mZ\u0017\u000fEd&Z\t\u000fPcW\u000bWZ\u001b+";
        objectArray[10] = "\u001a\u00007\u0013c\u001d\u0011\u000f&\\\u0002\u0013\u001a\u0004\"\u0006";
        objectArray[11] = "v~\u00034\u0001ru~Y2\u007f1M \tk\u0016w)\"\u001fq\u0018\u001dqp\u0002e\u0015ysf\u0018k\u007f";
        objectArray[12] = "(4\u00011\u0011~a>X\t\u0014|\u007f\u0014\u0000m}-ic\u00034\u001ch\u007f2X\tDncm^fBz(\"d";
        objectArray[13] = "\u0007.\u001a\u00167,F!@\u0017U6]&\n_mJ\u0006*H\u001c.4\u0003;L\u0001";
        objectArray[14] = "~m\u0003(\u00180{2P!!3.+X5@'?1T)!c/7Z%Ea9-TO";
        objectArray[15] = "YB\u0014U~P[T\u000e[\u0014Z\u0002T\u0016Uh4YB\u0014U~P[T\u000e[\u0014\t\u001f\u0010\u0014\u0001uL\tAO<(X\u0002G\u0019X*N\u0018Is";
        objectArray[16] = ":|IwO\u000fsv\u0010OL\f}YM4[\u0005hdw3Y\u0000gz,sO\u0006h\u007fHqY\u001cf\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "4eG*\\\u00181:\u0014#e\u001dm?\u001c.\u001ew7<Mu]Mf4\u001d<e";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BlockListSetting$1.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                BlockListSetting$1.c[n] = clazz = Class.forName(d[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = BlockListSetting$1.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BlockListSetting$1.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = BlockListSetting$1.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockListSetting$1.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockListSetting$1.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockListSetting$1.a(clazz3, string2, clazz2)) != null) {
                    BlockListSetting$1.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockListSetting$1.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockListSetting$1.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockListSetting$1.b(771212645745966L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = BlockListSetting$1.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BlockListSetting$1.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = BlockListSetting$1.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = BlockListSetting$1.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockListSetting$1.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockListSetting$1.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockListSetting$1.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockListSetting$1.b(771212645745966L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockListSetting$1.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockListSetting$1.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockListSetting$1.b(771212645745966L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c1' || c == 'g' || c == '\u00e9' || c == '\u00eb') {
                field = BlockListSetting$1.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BlockListSetting$1.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockListSetting$1.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BlockListSetting$1.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


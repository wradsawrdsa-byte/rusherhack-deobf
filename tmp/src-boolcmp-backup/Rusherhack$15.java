/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0280<org.rusherhack.client.api.utils.objects.PlayerRelation>, not org.rusherhack.client.impl.JsonConfigurationImpl - discarding signature.
 */
public final class Rusherhack$15
extends JsonConfigurationImpl {
    private static final long c;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] r;

    public Rusherhack$15() {
        super(PlayerInput.$((String)((Object)Rusherhack$15.d("e", (int)15896, (long)(0x74A071D7614371E6L ^ l)))));
        long l = c ^ 0x2EAB9C4FD596L;
    }

    public PlayerRelation invoke15(JsonElement object) {
        PlayerRelation playerRelation;
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = c ^ 0x269416DE6B0AL;
                    Rusherhack$15 c_14A130 = object2;
                    Object object2 = object;
                    object = c_14A130;
                    CallSite callSite = Rusherhack$15.e("\u00e3", (Object)object2, (long)3200339458135718266L, (long)l);
                    object2 = Rusherhack$15.e("\u00e3", (Object)Rusherhack$15.e("\u00e3", (Object)callSite, (Object)Rusherhack$15.e("\u00cc", (Object)Rusherhack$15.d("e", (int)24120, (long)(0x3851D7B78FCA2F5BL ^ l)), (long)3200402609336230739L, (long)l), (long)3200247381432934080L, (long)l), (long)3202054460982993062L, (long)l);
                    CallSite callSite2 = Rusherhack$15.e("\u00e3", (Object)Rusherhack$15.e("\u00e3", (Object)callSite, (Object)Rusherhack$15.e("\u00cc", (Object)Rusherhack$15.d("e", (int)9251, (long)(0x7833FAD900F6D543L ^ l)), (long)3200047085358099039L, (long)l), (long)3200247381432934080L, (long)l), (long)3202054460982993062L, (long)l);
                    CallSite callSite3 = PlayerRelation$State.valueOf(Rusherhack$15.e("\u00e3", (Object)Rusherhack$15.e("\u00e3", (Object)callSite, (Object)Rusherhack$15.e("\u00cc", (Object)Rusherhack$15.d("e", (int)3183, (long)(0x7659FF17BFCEFD0EL ^ l)), (long)3200402609336230739L, (long)l), (long)3200247381432934080L, (long)l), (long)3202054460982993062L, (long)l));
                    CallSite callSite4 = Rusherhack$15.e("\u00cc", (long)3200184487425362549L, (long)l);
                    try {
                        try {
                            playerRelation = new PlayerRelation((String)object2, (String)((Object)callSite2), (PlayerRelation$State)((Object)callSite3));
                            if (callSite4 == null) break block4;
                            if (Rusherhack$15.e("\u00cc", (long)3200135764319750812L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)Rusherhack$15.e("\u00cc", (Object)class_1512, (long)3201945448737632684L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)Rusherhack$15.e("\u00cc", (Object)class_1513, (long)3201945448737632684L, (long)l);
                    }
                }
                bl = true;
            }
            Rusherhack$15.e("\u00cc", (boolean)bl, (long)3200014996832494336L, (long)l);
        }
        return playerRelation;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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

    private static String d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5D0E;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$15", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = Rusherhack$15.n[n2].getBytes("ISO-8859-1");
            Rusherhack$15.o[n2] = Rusherhack$15.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$15.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$15" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 54;
            case 2 -> 59;
            case 3 -> 35;
            case 4 -> 23;
            case 5 -> 58;
            case 6 -> 41;
            case 7 -> 3;
            case 8 -> 28;
            case 9 -> 57;
            case 10 -> 13;
            case 11 -> 7;
            case 12 -> 1;
            case 13 -> 40;
            case 14 -> 17;
            case 15 -> 9;
            case 16 -> 38;
            case 17 -> 21;
            case 18 -> 22;
            case 19 -> 24;
            case 20 -> 53;
            case 21 -> 46;
            case 22 -> 56;
            case 23 -> 52;
            case 24 -> 60;
            case 25 -> 5;
            case 26 -> 34;
            case 27 -> 20;
            case 28 -> 16;
            case 29 -> 0;
            case 30 -> 25;
            case 31 -> 6;
            case 32 -> 29;
            case 33 -> 30;
            case 34 -> 51;
            case 35 -> 62;
            case 36 -> 36;
            case 37 -> 26;
            case 38 -> 14;
            case 39 -> 44;
            case 40 -> 18;
            case 41 -> 42;
            case 42 -> 11;
            case 43 -> 8;
            case 44 -> 32;
            case 45 -> 48;
            case 46 -> 33;
            case 47 -> 27;
            case 48 -> 4;
            case 49 -> 55;
            case 50 -> 43;
            case 51 -> 39;
            case 52 -> 63;
            case 53 -> 45;
            case 54 -> 19;
            case 55 -> 50;
            case 56 -> 47;
            case 57 -> 12;
            case 58 -> 15;
            case 59 -> 49;
            case 60 -> 2;
            case 61 -> 37;
            case 62 -> 31;
            default -> 10;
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
        Rusherhack$15.r[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = q;
        q[0] = "\u0012\u000eS{n\u0004\u001e\u0006R0'\f\u0002\u000eP{C\u0018\u001e\u000f{9l\u0006\u0014\u000fJ";
        objectArray[1] = "zM/j$hqB>%YpbE7l";
        objectArray[2] = "8xjb\u000f\u0018$bh>\u0015\f4a#/\u0011\u00042dyb\u001c\u001d>$x8\u0014\u0001$$b.\u0017\b4~~b-\u00016sh>/\b;ky%\u0012\u0003sYy-\t\b";
        objectArray[3] = "3v\u0011\u0010yE/l\u0013LcQ?oX]gY9j\u0002\u0010j@5*\u0003Jb\\/*\u0019\\aU?p\u0005\u0010[\\=}\u0013LB^,q\u0002";
        objectArray[4] = "~NB{D[bT@'^OrW\u000b6Y\\t\u0012V0BZxRB{eKeHL;Q";
        objectArray[5] = Boolean.TYPE;
        Rusherhack$15.r[5] = "java/lang/Boolean";
        objectArray[6] = "2\u0003=xwM>\u000b<3>E\"\u0003>xZQ>\u0002\u001f4zG2\u0018";
        objectArray[7] = "\u0007\u0006x=fj\u001b\u001cza|~\u000b\u001f1pxv\r\u001ak=}r\u0018\u00181\u03ac";
        objectArray[8] = "!zq\u0015\u0017H!zfI\u001bG;1fW\u001bR<@4\u000eK";
        objectArray[9] = Void.TYPE;
        Rusherhack$15.r[9] = "java/lang/Void";
        objectArray[10] = "\u000ejc\u001ds\u0001\u0012paAi\u0015\u0002s*Pm\u001d\u0004vp\u001dh\u0019\u0011t*\u018f";
        objectArray[11] = "Gh\u0016C6\u0012[r\u0014\u001f,\u0006Kq_\u000e(\u000eMt\u0005C%\u0017A4\u0017\b%\u0013]h\u0014C'\bEw\u0010\u0003 IIh\u0016C\u0001\tKr\u0010\u000305M|\u0014\u001f!\tK\u007f";
        objectArray[12] = "\u0004eh_`;\u0018\u007fj\u0003z/\b|!\u0012~'\u000ey{_s>\u00029z\u0005{\"\u00189`\u0013x+\bc|_B\"\nnj\u0003@+\u0007v{\u0018} ";
        objectArray[13] = "d..u\u0019\u001do!?:x\u0013d*;`";
        objectArray[14] = "H\u001d>\u007fmS\u001fN#z\u0015Cu\u001ej/{I\t[>#t*K\u001baqvV\u000eOm~\u0015";
        objectArray[15] = "a3>=oV)moVj[,\u001d{\ryL12oV<]41r*?M!n\u0000";
        objectArray[16] = "\u0015D0y/4B\u0017-|W\u015c(H8'<'H\u0000fvW}N\u001a\" > D\u001e/\u0019";
        objectArray[17] = ",P l3\u001ci\fz#S\b\u007f\u000e;~\u0014\u0018\u0016S-w6\u0004jP=biv,P l3\u001ci\fz#S";
        objectArray[18] = "BLt\u0011n;\u0002\u001d`\u000e\u0004\u01b6yIu\u0000?0\u0003\u001cf\u00115RG\u0012<\u0003~2GBo\u0005\u0004";
        objectArray[19] = "D6\u0014Y<\u0010\u001bk\u000b\u0007]X~m\u0006\u00018\u0006\u0002n\u0016\u0014gtG?\t\u0000/\bD/\u001c_]";
        objectArray[20] = "-H\u0014`G)m\u0019\u0000\u007f-\u039b\u0016M\u0015q\u0016\"l\u0018\u0006`\u001c@";
        objectArray[21] = "\u0001b;tYaW<!{>\u0391>5./[yB6>:\u0004\u000b";
        objectArray[22] = "mO9\u0002\u0017\u0016/Ni\u0012/\t<VUGD\u00024X)DT\u0017k*d\u0019\u0011\r;J,G@f";
        objectArray[23] = "]\u0014p<Bd\u0015J!WGi\u0010:5\u0015Sc\n4$5Eo\u0010sr2DxT\u000303\u0014hl";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "KaoZQw\u0005%k]i&{a=G\fx\u0007b-RS\nB32F\u001bvA#'\u0019i";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$15.m(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$15.q[n] = clazz = Class.forName(r[n]);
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
        Field field = Rusherhack$15.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$15.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$15.m(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$15.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$15.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$15.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$15.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$15.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$15.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$15.n(920421384480262L, 0L);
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
        Method method = Rusherhack$15.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$15.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$15.m(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$15.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$15.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$15.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$15.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$15.n(920421384480262L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$15.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$15.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$15.n(920421384480262L, 0L);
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
            if (c == '\u00e4' || c == 'V' || c == '\u00c0' || c == '\u00b5') {
                field = Rusherhack$15.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$15.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$15.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$15" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$15.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$15.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
}


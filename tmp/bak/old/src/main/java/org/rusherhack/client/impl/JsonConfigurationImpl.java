/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public abstract class JsonConfigurationImpl<T extends JsonSerializable>
extends JsonConfiguration
implements JsonSerializable {
    private final List<T> field424;
    private static int[] field473;
    private static final long d;
    private static final String[] k;
    private static final String[] l;
    private static final Map m;
    private static final Object[] x;
    private static final String[] y;

    public JsonElement string95() {
        long l = d ^ 0x3A6BD469458EL;
        JsonConfigurationImpl c_3FC5E3 = jsonSerializable;
        JsonArray jsonArray = new JsonArray();
        CallSite callSite = JsonConfigurationImpl.h("\u00ba", (long)4314039768638426286L, (long)l);
        CallSite callSite2 = JsonConfigurationImpl.h("P", (Object)JsonConfigurationImpl.h("n", (Object)c_3FC5E3, (long)4310124026898397960L, (long)l), (long)4310426486890782748L, (long)l);
        block2: while (true) {
            CallSite callSite3 = callSite2;
            while (JsonConfigurationImpl.h("P", (Object)callSite3, (long)4313943221737408481L, (long)l) != false) {
                callSite3 = callSite2;
                if (callSite != false) continue;
                JsonSerializable jsonSerializable = (JsonSerializable)((Object)JsonConfigurationImpl.h("P", (Object)callSite3, (long)4311021619795550461L, (long)l));
                if (jsonSerializable == null) continue block2;
                try {
                    JsonConfigurationImpl.h("P", (Object)jsonArray, (Object)((JsonElement)JsonConfigurationImpl.h("P", (Object)jsonSerializable, (long)4310017668808214406L, (long)l)), (long)4310888628361751417L, (long)l);
                    continue block2;
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[3 & 5];
                    objectArray[3 >> 2] = exception;
                    JsonConfigurationImpl.h("P", (Object)JsonConfigurationImpl.h("t", (long)4310225498453010920L, (long)l), (Object)((String)((Object)"Failed to serialize list item: ") + (String)((Object)JsonConfigurationImpl.h("\u00ba", (Object)jsonSerializable, (long)4310604867095882464L, (long)l))), (Object)objectArray, (long)4310682203692615307L, (long)l);
                    if (callSite != false) break block2;
                    continue block2;
                }
            }
            break;
        }
        return jsonArray;
    }

    public List<T> field273() {
        long l = d ^ 0x6D574BDF42C1L;
        return JsonConfigurationImpl.h("n", (Object)this, (long)4368480419936582727L, (long)l);
    }

    public JsonConfigurationImpl(String object) {
        long l = d ^ 0x7A38E1F2DD07L;
        JsonConfigurationImpl c_3FC5E3 = object2;
        Object object2 = object;
        object = c_3FC5E3;
        Object object3 = object;
        ((JsonConfigurationImpl)object3).field424 = new ArrayList<T>();
    }

    public JsonConfigurationImpl(File object) {
        JsonConfigurationImpl c_3FC5E3 = object2;
        Object object2 = object;
        object = c_3FC5E3;
        Object object3 = object;
        ((JsonConfigurationImpl)object3).field424 = new ArrayList<T>();
    }

    public void field60(T object) {
        long l = d ^ 0x254C438958C3L;
        JsonConfigurationImpl c_3FC5E3 = c_3FC5E32;
        JsonConfigurationImpl<T> c_3FC5E32 = object;
        object = c_3FC5E3;
        JsonConfigurationImpl.h("P", (Object)JsonConfigurationImpl.h("n", object, (long)2782588850110178885L, (long)l), (Object)c_3FC5E32, (long)2782723495552435027L, (long)l);
    }

    public JsonConfigurationImpl(String string, String object) {
        long l = d ^ 0x7E5EAD2AA670L;
        JsonConfigurationImpl c_3FC5E3 = object2;
        Object object2 = object;
        object = c_3FC5E3;
        Object object3 = object;
        ((JsonConfigurationImpl)object3).field424 = new ArrayList<T>();
    }

    public boolean decrypt6(JsonElement object) {
        Object object2;
        block4: {
            long l = d ^ 0x9B787B61795L;
            JsonConfigurationImpl c_3FC5E3 = object3;
            Object object3 = object;
            object = c_3FC5E3;
            CallSite callSite = JsonConfigurationImpl.h("\u00ba", (long)7621618244110410262L, (long)l);
            JsonConfigurationImpl.h("P", (Object)JsonConfigurationImpl.h("n", (Object)object, (long)7623346409113708819L, (long)l), (long)7621720906561037671L, (long)l);
            object3 = JsonConfigurationImpl.h("P", (Object)JsonConfigurationImpl.h("P", (Object)object3, (long)7623009157076004052L, (long)l), (long)7623220155148431487L, (long)l);
            CallSite callSite2 = callSite;
            while (JsonConfigurationImpl.h("P", (Object)object3, (long)7621506041800529402L, (long)l) != false) {
                JsonElement jsonElement = (JsonElement)JsonConfigurationImpl.h("P", (Object)object3, (long)7622589273458225894L, (long)l);
                try {
                    object2 = JsonConfigurationImpl.h("P", (Object)JsonConfigurationImpl.h("n", (Object)object, (long)7623346409113708819L, (long)l), (Object)JsonConfigurationImpl.h("P", (Object)object, (Object)jsonElement, (long)7623154869196151969L, (long)l), (long)7622365172660046853L, (long)l);
                    if (callSite2 != false) {
                        continue;
                    }
                    break block4;
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[3 & 5];
                    objectArray[3 & 4] = exception;
                    JsonConfigurationImpl.h("P", (Object)JsonConfigurationImpl.h("t", (long)7623411770190740467L, (long)l), (Object)((String)((Object)"Failed to deserialize list item: ") + (String)((Object)JsonConfigurationImpl.h("\u00ba", (Object)jsonElement, (long)7622742135981127931L, (long)l))), (Object)objectArray, (long)7622814593486492816L, (long)l);
                    return 3 >> 2;
                }
            }
            object2 = true;
        }
        return object2;
    }

    public abstract T field144(JsonElement var1);

    public JsonConfigurationImpl(String string, File object) {
        JsonConfigurationImpl c_3FC5E3 = object2;
        Object object2 = object;
        object = c_3FC5E3;
        Object object3 = object;
        ((JsonConfigurationImpl)object3).field424 = new ArrayList<T>();
    }

    public static void field447(int[] nArray) {
        field473 = nArray;
    }

    public static int[] invoke58() {
        return field473;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static String c(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1BA6;
        if (JsonConfigurationImpl.l[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])m.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/JsonConfigurationImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = k[n2].getBytes("ISO-8859-1");
            JsonConfigurationImpl.l[n2] = JsonConfigurationImpl.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return JsonConfigurationImpl.l[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonConfigurationImpl.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/JsonConfigurationImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (y[n3] != null) {
            return n3;
        }
        Object object = x[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 50;
            case 1 -> 21;
            case 2 -> 27;
            case 3 -> 23;
            case 4 -> 58;
            case 5 -> 0;
            case 6 -> 62;
            case 7 -> 44;
            case 8 -> 28;
            case 9 -> 39;
            case 10 -> 51;
            case 11 -> 43;
            case 12 -> 12;
            case 13 -> 47;
            case 14 -> 26;
            case 15 -> 55;
            case 16 -> 16;
            case 17 -> 10;
            case 18 -> 32;
            case 19 -> 33;
            case 20 -> 24;
            case 21 -> 9;
            case 22 -> 34;
            case 23 -> 1;
            case 24 -> 38;
            case 25 -> 49;
            case 26 -> 29;
            case 27 -> 57;
            case 28 -> 8;
            case 29 -> 2;
            case 30 -> 56;
            case 31 -> 46;
            case 32 -> 20;
            case 33 -> 42;
            case 34 -> 13;
            case 35 -> 35;
            case 36 -> 5;
            case 37 -> 52;
            case 38 -> 7;
            case 39 -> 53;
            case 40 -> 37;
            case 41 -> 45;
            case 42 -> 11;
            case 43 -> 6;
            case 44 -> 63;
            case 45 -> 59;
            case 46 -> 18;
            case 47 -> 40;
            case 48 -> 17;
            case 49 -> 31;
            case 50 -> 19;
            case 51 -> 4;
            case 52 -> 41;
            case 53 -> 3;
            case 54 -> 15;
            case 55 -> 54;
            case 56 -> 61;
            case 57 -> 48;
            case 58 -> 25;
            case 59 -> 22;
            case 60 -> 36;
            case 61 -> 60;
            case 62 -> 30;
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
        JsonConfigurationImpl.y[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = x;
        x[0] = "\u001b_CCP=\u0010PR\f-%\u0003W[E";
        objectArray[1] = "ER?\u000fopN].@\u000e~EV*\u001a";
        objectArray[2] = "-oO\u0000:q1uM\\ e!v\u0006M'v'3DA/c+sO\u0000\u0001H-z";
        objectArray[3] = "d!\u001dYl/\u0011\u0001\u0016V}`p\u000f\u001d]y:\u0004";
        objectArray[4] = Void.TYPE;
        JsonConfigurationImpl.y[4] = "java/lang/Void";
        objectArray[5] = "\u001dEV8=.\u0003MLw_2\u0004P";
        objectArray[6] = Boolean.TYPE;
        JsonConfigurationImpl.y[6] = "java/lang/Boolean";
        objectArray[7] = ",7F.&42?\\aA5#$Q;g3";
        objectArray[8] = "\u001f\u0014j\u0004t\n\u0013\u001ckO=\u0002\u000f\u0014i\u0004Y\u0016\u0013\u0015FXa\u0004\u0005";
        objectArray[9] = "a&vz1,}<t&+8m??7/0k:ez*4~8?\u02d4";
        objectArray[10] = "\u0011\u00119\\\\{\r\u000b;\u0000Fo\u001d\bp\u0011Bg\u001b\r*\\\u0471";
        objectArray[11] = "\u000b;j\u0019,3\u0017!hE6'\u0007\"#T14\u0001gaX9!\r'j\u0019\u0012)\u0003.hE";
        objectArray[12] = "\u0007\u007f/|v@\u000bw.7?H\u0017\u007f,|[\\\u000b~\u0007>tB\u0001~6";
        objectArray[13] = "(Yr73C4Cpk)W$@;z.D\"\u0005f|3_&G|c$\u0018\rXzw\u0012S5Btu(L&Iy|";
        objectArray[14] = "\u001fXIb2}\u0003BK>(i\u0013A\u0000/,a\u0015DZb)e\u0000F\u0000\u00b7";
        objectArray[15] = "Q1]\u001e# M+_B94](\u0014S>'[mIU#<_/SJ4{w\u0010_B84R*@Q39[";
        objectArray[16] = "\u0015_";
        objectArray[17] = "\u001f\u001312\u001ee\u001f\u0013sI\u0002i\u001b\u000e.\u000e\u0012\u0000FB?y\u001a}B\u0019\u007f4|`\u001f\u00018+\u0019`\u001fCC";
        objectArray[18] = "WIu6\u0012=\u0010Gh+`.\u0014Sc=`#\u000e[\u007f%\u0005#\u000e\u0019\u0004}\u000e}Q\u0013f5\u001b<R)?(_s\b\u0015u6[sn";
        objectArray[19] = "YE'\u001cyJ\u0017L!H\u0019\u043bgE(KcS\u000b\u0010hG(4";
        objectArray[20] = "=\u001ekoh\u007f;\u0016k=\u0011wj\u0014Vj b6\u001e+n{\"{xjmr};\u0012?kaw\u0006";
        objectArray[21] = "\u000f\u0015qr\u00016UJ1%{`]@O)\nnKK#|Jb\u0000,tvD9W\u0010>h@91";
        objectArray[22] = "|sZ&zM2z\\r\u001a\u0256BsUq`T.&\u0015}+3~}Gu'Y+{T\u007f\u001a";
        objectArray[23] = ">(OP\n\u0001~8\u0014Xr\u0001o&T9KV~fNDO\r>+(";
        objectArray[24] = "4TOzj n\u000b\u000f-\u0010~v\u0000\u000bxlxpmMowvr\u000b\r\u007f,~\n";
        objectArray[25] = "[&C*/+\u000b2IuOl_.Rx+v@93(~k\u00022N,%+OT";
        objectArray[26] = "~\"n4?B0+h`_\u0437@)v9cE!/~91";
        objectArray[27] = "\u0002!A$a\u001dX$W/\u001d\u050b=,Vsa\u0017\u0002&Y)~";
        objectArray[28] = "73K[z<y:M\u000f\u001a\u046c\ti_\u0016t-2?E\u001b}B2l\n[|~xr\u000e[\u001a";
        objectArray[29] = "A'\"\u0005\u0005\u001d\u0014g.Nb\u001e\u001c*\f\u0004 \n\u00160\f\u0005\u0018\u0018\u0000V{F\\\u001a\u000bi!\u0019\u001cMq";
        objectArray[30] = "[\fW$C,]\u0004Wv:,\u001c\u0007\u0010qF*\u001ajVf]$\u0018\f\u0016v\u0006,`";
        objectArray[31] = "{f^NFF5oX\u001a&\u01b0EfQ\u0019\\_)3\u0011\u0015\u00178t=\u001aAKQ*l\u001f\u0004&";
        objectArray[32] = "6\u001e<@N\u0013v\u000egH6\u0015c\u001b\u001dDF\t\n\\eJUH`\tcY_u";
        objectArray[33] = "{Pd67\u0011&\u001et'W\u00e8J\u001c5?4\u0016 I3,>+";
        objectArray[34] = "\"PCW\u000b_\u007f\u001eSFk\u0422\u0013\u001c\u0012^\bXyI\u0014M\u0002e";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "kU\u000f_\u0012\u001dm]\u000f\rk\u00174^[\u0019kG?\f\u0002\u0005W\r!\b\u0002c";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = JsonConfigurationImpl.i(l, l2);
            object = x[n];
            try {
                if (!(object instanceof String)) break block2;
                JsonConfigurationImpl.x[n] = clazz = Class.forName(y[n]);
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
        Field field = JsonConfigurationImpl.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = JsonConfigurationImpl.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = JsonConfigurationImpl.i(l, l2);
        Object object = x[n];
        if (object instanceof String) {
            String string = y[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonConfigurationImpl.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonConfigurationImpl.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonConfigurationImpl.e(clazz3, string2, clazz2)) != null) {
                    JsonConfigurationImpl.x[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonConfigurationImpl.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonConfigurationImpl.x[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonConfigurationImpl.j(129241362211230L, 0L);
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
        Method method = JsonConfigurationImpl.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = JsonConfigurationImpl.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = JsonConfigurationImpl.i(l, l2);
        Object object = x[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = y[n];
                int n3 = string2.indexOf(8);
                clazz3 = JsonConfigurationImpl.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonConfigurationImpl.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonConfigurationImpl.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonConfigurationImpl.x[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonConfigurationImpl.j(129241362211230L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonConfigurationImpl.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonConfigurationImpl.x[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonConfigurationImpl.j(129241362211230L, 0L);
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
            if (c == 'n' || c == '\u00d0' || c == 't' || c == 'G') {
                field = JsonConfigurationImpl.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = JsonConfigurationImpl.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = JsonConfigurationImpl.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite h(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/JsonConfigurationImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(JsonConfigurationImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonConfigurationImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


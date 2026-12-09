/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package org.rusherhack.client.api.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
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
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class WebUtils$UUIDSerializer
extends TypeAdapter<UUID> {
    private static final long a = RusherhackImpl47.a(4017218085377717226L, 5918882045532470117L, MethodHandles.lookup().lookupClass()).a(183121802902830L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public void write(JsonWriter jsonWriter, UUID object) {
        long l = a ^ 0x693EA3E0450EL;
        WebUtils$UUIDSerializer webUtils$UUIDSerializer = object2;
        Object object2 = object;
        object = webUtils$UUIDSerializer;
        jsonWriter.value(WebUtils$UUIDSerializer.fromUUID((UUID)object2));
    }

    public UUID read(JsonReader object) {
        long l = a ^ 0x7B87F2256610L;
        WebUtils$UUIDSerializer webUtils$UUIDSerializer = webUtils$UUIDSerializer2;
        WebUtils$UUIDSerializer webUtils$UUIDSerializer2 = object;
        object = webUtils$UUIDSerializer;
        return WebUtils$UUIDSerializer.fromString(webUtils$UUIDSerializer2.nextString());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static UUID fromString(String string) {
        String string2;
        String string3;
        long l;
        block7: {
            block8: {
                String string4;
                block6: {
                    l = a ^ 0x430E43839B06L;
                    string4 = ItemUtils.invoke107();
                    try {
                        string3 = string;
                        if (string4 != null) break block6;
                        if (string3 == null) return null;
                    }
                    catch (class_151 class_1512) {
                        throw WebUtils$UUIDSerializer.a(class_1512);
                    }
                    string3 = string;
                }
                try {
                    try {
                        string2 = "";
                        if (string4 != null) break block7;
                        if (!string3.equals(string2)) break block8;
                        return null;
                    }
                    catch (class_151 class_1513) {
                        throw WebUtils$UUIDSerializer.a(class_1513);
                    }
                }
                catch (class_151 class_1514) {
                    throw WebUtils$UUIDSerializer.a(class_1514);
                }
            }
            string3 = string;
            long unused0 = 0x2AC485821A88F886L ^ l;
            string2 = "(\\\\w{8})(\\\\w{4})(\\\\w{4})(\\\\w{4})(\\\\w{12})";
        }
        long unused1 = 0x43D0DD30544F72AFL ^ l;
        return UUID.fromString(string3.replaceFirst(string2, "$1-$2-$3-$4-$5"));
    }

    public static String fromUUID(UUID uUID) {
        UUID uUID2;
        block4: {
            block5: {
                long l = a ^ 0x570665CFE9AEL;
                String string = ItemUtils.invoke107();
                try {
                    try {
                        uUID2 = uUID;
                        if (string != null) break block4;
                        if (uUID2 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw WebUtils$UUIDSerializer.a(class_1512);
                    }
                    return "";
                }
                catch (class_151 class_1513) {
                    throw WebUtils$UUIDSerializer.a(class_1513);
                }
            }
            uUID2 = uUID;
        }
        return uUID2.toString().replace("\u0011", "");
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[28];
        f = new String[28];
        WebUtils$UUIDSerializer.a();
        d = new HashMap(13);
        long l = a ^ 0x3DFD39990FBBL;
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00be2\u0089Sq\u000b\u00dbsr\u00e0J\u00e3\u00af\u0080\u00ca5\u0003`-\u00a4\u00a1\u0007\"\u0081@/\f\f\u0088\u0096-\u00ff\u008e\u00d7\u00d8N\u00c1\u000bi\u0005YL\u0090\u00b5\u0081\u0016:\u00b5\u0014r8\u00bcyf\u009a\u00ff\u00ee\u00aelf\u0014\u00f7-\u00c8\u000bv\u007f\u008a\u00bb\u00a6Nv\u00e9\u0010?\u00a4e,\u00c6\u00e4\u0017jT4\u00c4~\u00d4+\u00f1";
        int n2 = "\u00be2\u0089Sq\u000b\u00dbsr\u00e0J\u00e3\u00af\u0080\u00ca5\u0003`-\u00a4\u00a1\u0007\"\u0081@/\f\f\u0088\u0096-\u00ff\u008e\u00d7\u00d8N\u00c1\u000bi\u0005YL\u0090\u00b5\u0081\u0016:\u00b5\u0014r8\u00bcyf\u009a\u00ff\u00ee\u00aelf\u0014\u00f7-\u00c8\u000bv\u007f\u008a\u00bb\u00a6Nv\u00e9\u0010?\u00a4e,\u00c6\u00e4\u0017jT4\u00c4~\u00d4+\u00f1".length();
        int n3 = 24;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = WebUtils$UUIDSerializer.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1D41;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils$UUIDSerializer", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            WebUtils$UUIDSerializer.c[n2] = WebUtils$UUIDSerializer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WebUtils$UUIDSerializer.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils$UUIDSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 15;
            case 1 -> 18;
            case 2 -> 27;
            case 3 -> 22;
            case 4 -> 12;
            case 5 -> 23;
            case 6 -> 32;
            case 7 -> 31;
            case 8 -> 39;
            case 9 -> 48;
            case 10 -> 63;
            case 11 -> 7;
            case 12 -> 41;
            case 13 -> 57;
            case 14 -> 47;
            case 15 -> 54;
            case 16 -> 21;
            case 17 -> 46;
            case 18 -> 43;
            case 19 -> 19;
            case 20 -> 50;
            case 21 -> 25;
            case 22 -> 20;
            case 23 -> 56;
            case 24 -> 62;
            case 25 -> 44;
            case 26 -> 36;
            case 27 -> 59;
            case 28 -> 61;
            case 29 -> 14;
            case 30 -> 49;
            case 31 -> 5;
            case 32 -> 3;
            case 33 -> 24;
            case 34 -> 17;
            case 35 -> 16;
            case 36 -> 35;
            case 37 -> 9;
            case 38 -> 58;
            case 39 -> 4;
            case 40 -> 30;
            case 41 -> 53;
            case 42 -> 10;
            case 43 -> 60;
            case 44 -> 6;
            case 45 -> 28;
            case 46 -> 1;
            case 47 -> 26;
            case 48 -> 37;
            case 49 -> 55;
            case 50 -> 2;
            case 51 -> 11;
            case 52 -> 51;
            case 53 -> 13;
            case 54 -> 29;
            case 55 -> 40;
            case 56 -> 42;
            case 57 -> 38;
            case 58 -> 0;
            case 59 -> 34;
            case 60 -> 45;
            case 61 -> 33;
            case 62 -> 52;
            default -> 8;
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
        WebUtils$UUIDSerializer.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "V\u0015\u0012P5}J\u000f\u0010\f/iZ\f[\u001d+a\\\t\u0001P&xPI\u0000\n.dJI<\n\"el\u0013\u001c\u00124";
        objectArray[1] = "qSyF5\u0012z\\h\tH\ni[a@";
        objectArray[2] = "d;\tkpwo4\u0018$\u001dso(,o/nk4\u001co";
        objectArray[3] = "f\r\u001bykdz\u0017\u0019%qpj\u0014R4uxl\u0011\byxa`Q\t#p}zQ+2{D}\u0016\u0010$=D\\68\u0004|c`\u001e\u0010>ct{";
        objectArray[4] = "\u0015i\u0011:F\u0019\u0015i\u0006fJ\u0016\u000f\"\u0006xJ\u0003\bST!\u001a";
        objectArray[5] = "\f\\\u001br~ \u0012T\u0001=\u0005\u0000/y";
        objectArray[6] = "\t\u0014Y{b^\u0015\u000e['xJ\u0005\r\u00106|B\u0003\bJ{q[\u000fHK!yG\u0015HQ7zN\u0005\u0012M{CH\u0014\tR9rJ\u0014";
        objectArray[7] = "\"\u007fuJ\u0014\u0010.wt\u0001]\u00182\u007fvJ\u0000\u000b3uy\t]52\u007fv6\u0016\u001e%uj";
        objectArray[8] = "zD9\u001fO\u001avL8T\u0006\u0012jD:\u001f[\u0001kN5\\\u0006?jD:fZ\u001cmN&";
        objectArray[9] = Void.TYPE;
        WebUtils$UUIDSerializer.f[9] = "java/lang/Void";
        objectArray[10] = "x,2fDfd60:^rt5{+Zzr0!fWc~p !\u0018d~01'A=@7;,YdA70?~ry:9-DQv-0";
        objectArray[11] = "v?arQ\b}0p=0\u0006v;tg";
        objectArray[12] = Boolean.TYPE;
        WebUtils$UUIDSerializer.f[12] = "java/lang/Boolean";
        objectArray[13] = "Fo\u007fi\u000fyMi+;\u007f;\u0011c,VB{Mf:&\u001c'\fw@m\u0005\"\u00101#l\u0016'\u0010\n";
        objectArray[14] = "NLud,,EJ!6\\z\u000eN/\u0000 n\u0015O%[e\u007f\r\u0010&% -\u0016\u0016J`&w\u0018\u0012)a5r\u0018)";
        objectArray[15] = "F$\u001e<N\u0015\u0018x_-4\u0003\u0016nS\u000bH\u001f\u001ax@P\r\u000e\u0002'C.H\\\u0019!/";
        objectArray[16] = "UtFlR/S}\r\u0006\u048dO\u0005qD?F1@#_9*";
        objectArray[17] = "kQ;oK\u0000l\u0002{~0@<\f}h0\u0007>\u00119iNBl\n?\u0005\u000e\u0007n\u0002{;\tT.\u0013\u0000";
        objectArray[18] = "\tk[lK\u0000\bx^lp\rHv][\f\u0019SwW\u0000I\bK(T~\fZP.8;\n\u0000^*[:\u0019\u0005^\u0011";
        objectArray[19] = "\u000f\u001b7\u001b&3TY0ZAg0\u001d'[x'NXu@~K\tO5\u001b-5L\u001d.\u001dA";
        objectArray[20] = "jfR\u0001\u0018\u000ea`\u0006ShX*d\bc5w\u001c\u0003VD\u000bZk`WW\u000eZP:\u0006GQZ.\u007fT\\W6";
        objectArray[21] = "eut&Ex 'o )k%cd{R\u0006cacb\u0010wb qs)6<sb\u007f\u0018yfz}\u001f";
        objectArray[22] = "|W)$;\u001d9\u00052\"W\u0019(D4t<\u000eE\u0005/`6\u00059N!rnc|C-|1\u001f7M?$WZ.Eiq)\u001f|^o\u001d";
        objectArray[23] = "\t42+ul\u00022fy\u0005=3kqtyeT``s?T\t-mh43\u0002<j.\u0005";
        objectArray[24] = "$\u001f6q t%\f3q\u001bkx>)gzqpelvb.s\u001b)$y(\u001f";
        objectArray[25] = "y[\u001d5l'r]Ig\u001c`9_^g\u001c!z\u0005Hq\"&)EY\n'e R\u0019i&v%R\"4w##OHku{ >";
        objectArray[26] = "8((y(\u001b}z3\u007fD\u001fl;5)/\bO\"+;8e8((y(\u001b}z3\u007fD\\j:h,:\u00198!n@}\u000exz=>8\\c|Q";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "\\m.\u0011\u0006k\u0003`-Xgv`:(\u0010^6\u001e\u007fz\u000bXZYh:P\u000b$\u001c:!Vg";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WebUtils$UUIDSerializer.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                WebUtils$UUIDSerializer.e[n] = clazz = Class.forName(f[n]);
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
        Field field = WebUtils$UUIDSerializer.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WebUtils$UUIDSerializer.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = WebUtils$UUIDSerializer.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = WebUtils$UUIDSerializer.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WebUtils$UUIDSerializer.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WebUtils$UUIDSerializer.a(clazz3, string2, clazz2)) != null) {
                    WebUtils$UUIDSerializer.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WebUtils$UUIDSerializer.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WebUtils$UUIDSerializer.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WebUtils$UUIDSerializer.b(802436097510913L, 0L);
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
        Method method = WebUtils$UUIDSerializer.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WebUtils$UUIDSerializer.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = WebUtils$UUIDSerializer.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = WebUtils$UUIDSerializer.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WebUtils$UUIDSerializer.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WebUtils$UUIDSerializer.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        WebUtils$UUIDSerializer.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WebUtils$UUIDSerializer.b(802436097510913L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WebUtils$UUIDSerializer.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WebUtils$UUIDSerializer.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WebUtils$UUIDSerializer.b(802436097510913L, 0L);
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
            if (c == '\u00ba' || c == 'g' || c == '\u00f8' || c == '\u00f5') {
                field = WebUtils$UUIDSerializer.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WebUtils$UUIDSerializer.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WebUtils$UUIDSerializer.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils$UUIDSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WebUtils$UUIDSerializer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WebUtils$UUIDSerializer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


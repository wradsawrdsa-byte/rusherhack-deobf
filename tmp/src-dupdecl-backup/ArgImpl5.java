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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl5
implements IArg<IKey> {
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    public IKey string113(CommandProcessingSink object, String object2) {
        Object object3;
        block11: {
            block12: {
                Object object4;
                boolean bl;
                long l;
                block9: {
                    block10: {
                        l = a ^ 0x32DF7C52E351L;
                        bl = ArgImpl4.string18();
                        ArgImpl5 c_6C0681 = object5;
                        Object object5 = object2;
                        object2 = c_6C0681;
                        try {
                            try {
                                object4 = object5;
                                if (bl) break block9;
                                long unused0 = 0x45C6773664370A46L ^ l;
                                if (((String)object4).equalsIgnoreCase("NONE")) {
                                }
                                break block10;
                            }
                            catch (class_151 class_1512) {
                                throw ArgImpl5.a(class_1512);
                            }
                            return NullKey.INSTANCE;
                        }
                        catch (class_151 class_1513) {
                            throw ArgImpl5.a(class_1513);
                        }
                    }
                    object4 = object5;
                }
                object3 = object = GLFWConstants.fromLabel((String)object4);
                try {
                    try {
                        if (bl) break block11;
                        if (!(object3 instanceof NullKey)) break block12;
                    }
                    catch (class_151 class_1514) {
                        throw ArgImpl5.a(class_1514);
                    }
                    long unused1 = 0x2AED869151F5A7FBL ^ l;
                    throw new ArgumentException("Unknown key: " + (String)object5);
                }
                catch (class_151 class_1515) {
                    throw ArgImpl5.a(class_1515);
                }
            }
            object3 = object;
        }
        return object3;
    }

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData commandData$ArgumentData, String string) {
        String string3;
        int n;
        int n2;
        String[] stringArray;
        boolean bl;
        long l;
        block13: {
            block12: {
                l = a ^ 0x37933CE053B6L;
                ArgImpl5 c_6C0681 = arrayList;
                ArrayList<String> arrayList = object;
                object = c_6C0681;
                arrayList = new ArrayList<String>();
                bl = ArgImpl4.string18();
                try {
                    boolean bl2;
                    try {
                        bl2 = string.isBlank();
                        if (bl) break block12;
                        if (!bl2) break block13;
                    }
                    catch (class_151 class_1512) {
                        throw ArgImpl5.a(class_1512);
                    }
                    long unused0 = 0x65E3A44C0EE6BBDL ^ l;
                    bl2 = arrayList.add("KEY");
                }
                catch (class_151 class_1513) {
                    throw ArgImpl5.a(class_1513);
                }
            }
            ArrayList<String> arrayList = arrayList;
            long unused1 = 0x746E1ED3D81E58F9L ^ l;
            arrayList.add("MOUSE");
            return arrayList;
        }
        commandData$ArgumentData = GLFWConstants.KEYBOARD_MAP.values().iterator();
        block4: while (true) {
            boolean bl3 = commandData$ArgumentData.hasNext();
            block5: while (bl3) {
                String[] unused2 = (String[])commandData$ArgumentData.next();
                n2 = stringArray.length;
                int n3 = 2 & 5;
                block6: while (true) {
                    int n4 = n = n3;
                    while (true) {
                        if (n4 >= n2) continue block4;
                        string3 = stringArray[n];
                        long unused3 = 0x14BA75C2C658E882L ^ l;
                        arrayList.add("KEY_" + string3);
                        n3 = ++n;
                        if (bl) continue block6;
                        if (bl) continue block5;
                    }
                    break;
                }
            }
            break;
        }
        commandData$ArgumentData = GLFWConstants.MOUSE_MAP.values().iterator();
        block8: while (true) {
            boolean bl4 = commandData$ArgumentData.hasNext();
            block9: while (bl4) {
                String[] unused4 = (String[])commandData$ArgumentData.next();
                n2 = stringArray.length;
                int n5 = 2 & 5;
                block10: while (true) {
                    int n6 = n = n5;
                    while (true) {
                        if (n6 >= n2) continue block8;
                        string3 = stringArray[n];
                        long unused5 = 0x3D311929DF3B1B26L ^ l;
                        arrayList.add("MOUSE_" + string3);
                        n5 = ++n;
                        if (bl) continue block10;
                        if (bl) continue block9;
                    }
                    break;
                }
            }
            break;
        }
        arrayList.removeIf(string2 -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x189C56816AD3L;
                    boolean bl2 = ArgImpl4.field42();
                    String string3 = string;
                    string = string2;
                    string2 = string3;
                    try {
                        try {
                            bl = string.replace("y", "").toLowerCase().contains(string2.replace("_", "").toLowerCase());
                            if (!bl2) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ArgImpl5.a(class_1512);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw ArgImpl5.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        return arrayList;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1889;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ArgImpl5", exception);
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
            ArgImpl5.d[n2] = ArgImpl5.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ArgImpl5.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 24;
            case 2 -> 2;
            case 3 -> 52;
            case 4 -> 13;
            case 5 -> 60;
            case 6 -> 39;
            case 7 -> 57;
            case 8 -> 47;
            case 9 -> 19;
            case 10 -> 53;
            case 11 -> 26;
            case 12 -> 3;
            case 13 -> 14;
            case 14 -> 9;
            case 15 -> 30;
            case 16 -> 0;
            case 17 -> 10;
            case 18 -> 41;
            case 19 -> 43;
            case 20 -> 48;
            case 21 -> 62;
            case 22 -> 1;
            case 23 -> 18;
            case 24 -> 59;
            case 25 -> 44;
            case 26 -> 31;
            case 27 -> 23;
            case 28 -> 15;
            case 29 -> 54;
            case 30 -> 20;
            case 31 -> 49;
            case 32 -> 46;
            case 33 -> 11;
            case 34 -> 34;
            case 35 -> 38;
            case 36 -> 58;
            case 37 -> 21;
            case 38 -> 29;
            case 39 -> 61;
            case 40 -> 42;
            case 41 -> 17;
            case 42 -> 12;
            case 43 -> 36;
            case 44 -> 55;
            case 45 -> 56;
            case 46 -> 8;
            case 47 -> 4;
            case 48 -> 33;
            case 49 -> 7;
            case 50 -> 37;
            case 51 -> 35;
            case 52 -> 45;
            case 53 -> 40;
            case 54 -> 63;
            case 55 -> 51;
            case 56 -> 32;
            case 57 -> 16;
            case 58 -> 22;
            case 59 -> 50;
            case 60 -> 6;
            case 61 -> 25;
            case 62 -> 5;
            default -> 28;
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
        ArgImpl5.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "\u0015K\u0003]\u001d\r\tQ\u0001\u0001\u0007\u0019\u0019RJ\u0010\u0003\u0011\u001fW\u0010]\u000e\b\u0013\u0017\u0006\u001a\u0001\u001cTR\u0001\nA?6\u007f30\u0000\u0016\tM\u0005\u001d\u001b\u000b";
        objectArray[1] = "\u001c}\u00155g-\u0018`\u0015$z-[oZ3}1\u0001`Wn`*\u0001z\u0015\tg0GFY*l'\u0001DZ0";
        objectArray[2] = "%n?Soc;f%\u001c\r\u007f<{";
        objectArray[3] = "\u0010n`(?4\u000efzgw4\u0014lb ~/T_d,u(\u0019nb,";
        objectArray[4] = Boolean.TYPE;
        ArgImpl5.i[4] = "java/lang/Boolean";
        objectArray[5] = "\u0001\u000bOY\u001fM\u0005\u0016OH\u0002MF\u0019\u0000_\u0005Q\u001c\u0016\r\u0002\u001eF\u0002\u001a\u0002X\u0002\n'\u001d\u000bI\u0012P+\u0010\r@\u0014G\u001c\u0016\u000eB";
        objectArray[6] = "\u0006\u0014n7\u0015y\u0002\tn&\byA\u0006!1\u000fe\u001b\t,l\u0014r\u0005\u0005#6\b> \u0002*'\u0018d&\u0014%0\u001ad\u0000\u0012";
        objectArray[7] = "i4\u001dbM'b;\f-,)i0\bw";
        objectArray[8] = "bqF/t\u0011|y\\`\u0013\u0010mbQ:5\u0016";
        objectArray[9] = "\u001bh\t\b~=\u0007r\u000bTd)\u0017q@E`!\u0011t\u001a\be%\u0004v@\u03fb";
        objectArray[10] = "\u000f\u0012.6Z_\u000f\u00129jVP\u0015Y9tVE\u0012(k-\u0006";
        objectArray[11] = "e\fXqy&n\u0003I>\u0004>}\u0004@w";
        objectArray[12] = "\u000bk!+A.\u0017q#w[:\u0007rhf_2\u0001w2+Z6\u0014uh\u04a1";
        objectArray[13] = "XAJ&2HD[Hz(\\TX\u0003k/OR\u001dLf)PVGDg.\u0013v]De!I^\\C";
        objectArray[14] = "JE0\u0000\u007f_V_2\\eKF\\yMbX@\u0019\"ZdFV\u0019\u001aOyBpC>B~";
        objectArray[15] = "a\u0007'qUfj\b6>8bj\u0014\u0002u\n\u007fn\b2u";
        objectArray[16] = "%R\f\u001a\u0019|9H\u000eF\u0003h)KEW\u0004{/\u000e\t]\u0005mdK\u000eME@\u0001E\u0012";
        objectArray[17] = "3V[Bb\b/LY\u001ex\u001c?O\u0012\u000f\u007f\u000f9\n^\u0005~\u0019rOY\u0015>3)HP'u\u0004";
        objectArray[18] = "[30jHqG)26ReW*y'UvQo4+WiU/3jJv[\"27ImZ&y\u0007UiY 9 jv[\"27ImZ&\u0004-To";
        objectArray[19] = "\u001bB^W\b>\u000fSR7,\u0003!zs~5\u0002'u}oowAIR\u0007U \u000eVY";
        objectArray[20] = "^4x[~}\u0005p8\u001a@6\tieZ-\r\n\f8Ny)\u00070<\u001a20d7m\u001e'=^2;^|L";
        objectArray[21] = "&q\u007f\u0015F\u0013*c$\u001a:\u0007\u0017/\"\u0010\\\u0014&du\u0007\u0006+'#t\u001c\u0005\u001altcF:";
        objectArray[22] = "5\u0010T\u001584!\u0001Xu1>9\u0007z\u001c5):b\u000eI5\"aSE\u001e\"x^\bZ\u001a/#?[\u0004L!D";
        objectArray[23] = "\u0000;\u001c=J|YaO?+a@o\r/WgF\u0002K*Jd^\u007f\u0011=\u0017d<";
        objectArray[24] = "Hv%UNY\u00132e\u0014p\u0001\u001e\"_\u0016\u0001W\u0000<.X\u0011TJNdEJ\u000f\u0003ta\u0013\nTr";
        objectArray[25] = "\u000e(@:N[E\u007fW`q\u0007GiC8\n+QrM&\u001c!WoG\\AVTr\u0015m\n\u0001C(*g\u001ePYe\u0010bH\u0010\u0002\u0014";
        objectArray[26] = "hRY\bk};O^Z\u000b}8[\u001ck7jjY\u0012\u001ayzi\u0013`";
        objectArray[27] = "/L\u001b\u000f\u0003~gG\u0019\u00063>\u001e\u000eK\u0006U-/E\u001c\u0011\u000f\u0012.\u0002\u001d\n\f#eU\nP3";
        objectArray[28] = "`[P&8c+\fG|\u0007.7#]?j(\u001b\u000eA-\u0007bl\r\\\u007f6);\u001a\u0006@";
        objectArray[29] = "_2;\u0007Xy\u0014e,]g2\u0002v5\b\f%og)\u001d\u001fs\u000bk;\u0013\u0017H\u0006v-\u0019\\,\nd#\u0011gxSd7^V3\u0004sma";
        objectArray[30] = "6 L}Vol'Dwf\u00b8\u0006yB#\u0001$<|\u0014cZU";
        objectArray[31] = "\n8\u000fUl(\b\"\u0004@\u001684e\u0002Ro.\f*\u0017K(Q\u000b7\u0004@iiD\"\u001d\u0007\u0016";
        objectArray[32] = "l\u000be-#u'\\rw\u001c/;Qs\"}\"'7f3`<gSj!n4\\\f`q{5f\t61 D";
        objectArray[33] = "\u0017S\u0013hZ>@\u001c\fcjzG\u0006\u0017c\u0011\u0004\u0012[\u0001u\u000bxK\u0001Rwj";
        objectArray[34] = "\u0007\u0001\u0012^\u0005*T\u001c\u0015\fe,S\u0003mP\u00150:CD\u0007\u0002=\u0000F\u0012GYL";
        objectArray[35] = "~?2\u0001\u001cEw>!\u001arzR\u0019\u0013)4pYB%\u001d\u000fZz<,\u001c\u001cA";
        objectArray[36] = "\u00121@m\rgYfW727YGNbT5\"6E1U'\u00183\u0013q\u000eV";
        objectArray[37] = "B=rER \u0018:zOb\u013erd|\u001b\u0005kHa*[^\u001a";
        objectArray[38] = "7`l\u0007Co5zg\u00129\u044d\tin\u0001Yws:w\u0000G\u00169>f\r\u0006'riqW9|mm|\fX/3;rk";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "\u001bC_N\u0013E\u000fRS.1r-jxy1|(1\f\u001f\rS@\u000b[P\u0012X";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl5.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl5.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = ArgImpl5.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl5.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl5.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl5.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl5.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl5.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl5.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl5.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl5.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl5.f(502784475137136L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ArgImpl5.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl5.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl5.e(l, l2);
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
                clazz3 = ArgImpl5.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl5.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl5.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl5.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl5.f(502784475137136L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl5.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl5.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl5.f(502784475137136L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == 'B' || c == '\u00d1' || c == 'A') {
                field = ArgImpl5.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl5.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00aa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ArgImpl5.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl5.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ArgImpl5.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}


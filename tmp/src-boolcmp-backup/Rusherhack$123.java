/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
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
import net.minecraft.class_1792;
import net.minecraft.class_1887;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.Rusherhack$73;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoTrader;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0280<org.rusherhack.client.impl.Rusherhack$73>, not org.rusherhack.client.impl.JsonConfigurationImpl - discarding signature.
 */
public final class Rusherhack$123
extends JsonConfigurationImpl {
    public final /* synthetic */ AutoTrader field220;
    private static final long c;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] r;
    private static final Map s;
    private static final Object[] z;
    private static final String[] A;

    public void field555(Rusherhack$73 jsonSerializable) {
        long l = c ^ 0x7A41D8B13426L;
        Rusherhack$123 c_AE0E59 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = c_AE0E59;
        Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)jsonSerializable, (long)8196597804187908116L, (long)l), (Object)jsonSerializable2, (long)8197171763850042668L, (long)l);
        Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("r", (Object)Rusherhack$123.i("D", (long)8199616830847683978L, (long)l), (long)8197550827793445641L, (long)l), (long)8198086189073967575L, (long)l);
    }

    public void field70() {
        long l = c ^ 0x279B782EE9CEL;
        Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)this, (long)-6041447387585436164L, (long)l), (long)-6039806386838694251L, (long)l);
        Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("r", (Object)Rusherhack$123.i("D", (long)-6043063469247147934L, (long)l), (long)-6040504878075629855L, (long)l), (long)-6040120747960699841L, (long)l);
    }

    public Rusherhack$123(AutoTrader module_C1821F, String c_3FC5E3) {
        long l = c ^ 0x497A5D75FCF4L;
        Rusherhack$123 c_AE0E59 = c_3FC5E32;
        JsonConfigurationImpl c_3FC5E32 = c_3FC5E3;
        c_3FC5E3 = c_AE0E59;
        ((Rusherhack$123)c_3FC5E3).field220 = module_C1821F;
        c_3FC5E3(StringUtils.$((String)((Object)Rusherhack$123.d("c", (int)23673, (long)(0xBCB293BC3F4B232L ^ l)))), (String)((Object)c_3FC5E32));
    }

    /*
     * Loose catch block
     */
    public Rusherhack$73 field630(JsonElement object) {
        Object2IntOpenHashMap object2IntOpenHashMap;
        class_1792 class_17922;
        CallSite callSite;
        class_1792 class_17923;
        CallSite callSite2;
        class_1792 class_17924;
        long l;
        block10: {
            Object object2;
            CallSite callSite3;
            Object object3;
            block9: {
                l = c ^ 0x54D86C5A3FE6L;
                Rusherhack$123 c_AE0E59 = object3;
                object3 = object;
                object = c_AE0E59;
                CallSite callSite4 = Rusherhack$123.i("$", (long)8792265219754397428L, (long)l);
                object3 = Rusherhack$123.i("\u00d8", (Object)object3, (long)8792343487426036735L, (long)l);
                class_17924 = (class_1792)((Object)Rusherhack$123.i("\u00d8", (Object)((class_6880.class_6883)((Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("D", (long)8792100469468042811L, (long)l), (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)object3, (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.d("c", (int)20317, (long)(0x70660AA37365620CL ^ l)), (long)8793200971888647532L, (long)l), (long)8791107631618304430L, (long)l), (long)8792463172792935543L, (long)l), (long)8791584189226904165L, (long)l), (long)8791418049434119802L, (long)l), (long)8793100669722048714L, (long)l))), (long)8791890008360357325L, (long)l));
                callSite2 = Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)object3, (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.d("c", (int)24507, (long)(0x440FE10AB5DA72ECL ^ l)), (long)8791985318774445468L, (long)l), (long)8791107631618304430L, (long)l), (long)8791481073597837454L, (long)l);
                class_17923 = (class_1792)((Object)Rusherhack$123.i("\u00d8", (Object)((class_6880.class_6883)((Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("D", (long)8792100469468042811L, (long)l), (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)object3, (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.d("c", (int)32403, (long)(0x42A12E3B6A5ED3C6L ^ l)), (long)8793200971888647532L, (long)l), (long)8791107631618304430L, (long)l), (long)8792463172792935543L, (long)l), (long)8791584189226904165L, (long)l), (long)8791418049434119802L, (long)l), (long)8793100669722048714L, (long)l))), (long)8791890008360357325L, (long)l));
                callSite = Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)object3, (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.d("c", (int)31218, (long)(0x3AAB0AF4FA2AD4A4L ^ l)), (long)8791985318774445468L, (long)l), (long)8791107631618304430L, (long)l), (long)8791481073597837454L, (long)l);
                class_17922 = (class_1792)((Object)Rusherhack$123.i("\u00d8", (Object)((class_6880.class_6883)((Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("D", (long)8792100469468042811L, (long)l), (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)object3, (Object)Rusherhack$123.i("$", (Object)"; \\r:6", (long)8793200971888647532L, (long)l), (long)8791107631618304430L, (long)l), (long)8792463172792935543L, (long)l), (long)8791584189226904165L, (long)l), (long)8791418049434119802L, (long)l), (long)8793100669722048714L, (long)l))), (long)8791890008360357325L, (long)l));
                ;
                callSite3 = callSite4;
                object2IntOpenHashMap = new Object2IntOpenHashMap();
                object2 = object3 = Rusherhack$123.i("\u00d8", (Object)object3, (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.d("c", (int)13304, (long)(0x14FAF46360741EACL ^ l)), (long)8791985318774445468L, (long)l), (long)8791107631618304430L, (long)l);
                if (callSite3 != false) break block9;
                try {
                    block12: {
                        if (!(object2 instanceof JsonArray)) break block10;
                        break block12;
                        try {} catch (Exception exception) {
                            throw (Throwable)Rusherhack$123.i("$", (Object)exception, (long)8791183705999494615L, (long)l);
                        }
                    }
                    object2 = object3;
                }
                catch (Exception exception) {
                    throw (Throwable)Rusherhack$123.i("$", (Object)exception, (long)8791183705999494615L, (long)l);
                }
            }
            object3 = Rusherhack$123.i("\u00d8", (Object)((JsonArray)object2), (long)8792163519490653389L, (long)l);
            while (Rusherhack$123.i("\u00d8", (Object)object3, (long)8793237896731565218L, (long)l) != false) {
                Object object4;
                JsonElement jsonElement;
                block11: {
                    jsonElement = (JsonElement)Rusherhack$123.i("\u00d8", (Object)object3, (long)8792644283218436612L, (long)l);
                    try {
                        if (callSite3 != false) break block11;
                        if (!(jsonElement instanceof JsonObject)) continue;
                    }
                    catch (Exception exception) {
                        throw (Throwable)Rusherhack$123.i("$", (Object)exception, (long)8791183705999494615L, (long)l);
                    }
                    jsonElement = object4;
                }
                object4 = (JsonObject)jsonElement;
                try {
                    JsonElement jsonElement2 = object4;
                    object4 = Rusherhack$123.i("$", (Object)Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)jsonElement2, (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.d("c", (int)12049, (long)(0x664BE748BFD78249L ^ l)), (long)8793200971888647532L, (long)l), (long)8791107631618304430L, (long)l), (long)8792463172792935543L, (long)l), (long)8791584189226904165L, (long)l);
                    CallSite callSite5 = Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("\u00d8", (Object)jsonElement2, (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.d("c", (int)12425, (long)(0x321FF5974FDB9DD9L ^ l)), (long)8791985318774445468L, (long)l), (long)8791107631618304430L, (long)l), (long)8791481073597837454L, (long)l);
                    Rusherhack$123.i("\u00d8", (Object)object2IntOpenHashMap, (Object)Rusherhack$123.i("$", (Object)Rusherhack$123.i("D", (long)8791269484261212323L, (long)l), (Object)object4, (long)8791333346208612058L, (long)l), (int)callSite5, (long)8793022354514005667L, (long)l);
                }
                catch (Exception exception) {
                    Object[] objectArray = new Object[5 >> 2];
                    objectArray[3 & 4] = exception;
                    Rusherhack$123.i("r", (Object)object, (long)8792825201465585633L, (long)l).getLogger().error(StringCapture.$("\\t.&#*+o; o+*, +*o*!,'.!;\"*!;"), objectArray);
                    if (callSite3 == false) continue;
                }
            }
        }
        return new Rusherhack$73(class_17924, (int)callSite2, class_17923, (int)callSite, class_17922, (Object2IntOpenHashMap<class_5321<class_1887>>)object2IntOpenHashMap, (int)32767);
    }

    public void field536(Rusherhack$73 jsonSerializable) {
        long l = c ^ 0x6CC238131A37L;
        Rusherhack$123 c_AE0E59 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = c_AE0E59;
        super.field60(jsonSerializable2);
        Rusherhack$123.i("\u00d8", (Object)Rusherhack$123.i("r", (Object)Rusherhack$123.i("D", (long)6907381169099088795L, (long)l), (long)6904752189251804440L, (long)l), (long)6905255693686147014L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Exception b(Exception exception) {
        return exception;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x575C;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$123", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = Rusherhack$123.n[n2].getBytes("ISO-8859-1");
            Rusherhack$123.o[n2] = Rusherhack$123.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$123.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$123" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x40E1;
        if (r[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = q[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])s.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$123", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$123.r[n2] = n3;
        }
        return r[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$123.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$123" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (A[n3] != null) {
            return n3;
        }
        Object object = z[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 39;
            case 1 -> 20;
            case 2 -> 23;
            case 3 -> 38;
            case 4 -> 56;
            case 5 -> 25;
            case 6 -> 34;
            case 7 -> 6;
            case 8 -> 0;
            case 9 -> 37;
            case 10 -> 7;
            case 11 -> 17;
            case 12 -> 16;
            case 13 -> 52;
            case 14 -> 44;
            case 15 -> 1;
            case 16 -> 22;
            case 17 -> 32;
            case 18 -> 35;
            case 19 -> 41;
            case 20 -> 54;
            case 21 -> 2;
            case 22 -> 31;
            case 23 -> 47;
            case 24 -> 11;
            case 25 -> 27;
            case 26 -> 50;
            case 27 -> 10;
            case 28 -> 46;
            case 29 -> 59;
            case 30 -> 36;
            case 31 -> 48;
            case 32 -> 24;
            case 33 -> 29;
            case 34 -> 9;
            case 35 -> 61;
            case 36 -> 12;
            case 37 -> 33;
            case 38 -> 62;
            case 39 -> 8;
            case 40 -> 5;
            case 41 -> 26;
            case 42 -> 21;
            case 43 -> 51;
            case 44 -> 45;
            case 45 -> 4;
            case 46 -> 28;
            case 47 -> 30;
            case 48 -> 63;
            case 49 -> 40;
            case 50 -> 53;
            case 51 -> 3;
            case 52 -> 49;
            case 53 -> 19;
            case 54 -> 13;
            case 55 -> 60;
            case 56 -> 55;
            case 57 -> 57;
            case 58 -> 18;
            case 59 -> 14;
            case 60 -> 42;
            case 61 -> 58;
            case 62 -> 15;
            default -> 43;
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
        Rusherhack$123.A[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = z;
        z[0] = "zftR<sf|v\u000e&gv\u007f=\u001f\"opzgR'kex=\u01f8";
        objectArray[1] = "60TI&\u0005**V\u0015<\u0011:)\u001d\u00048\u0019<,GI=\u001d).\u001d\u0086";
        objectArray[2] = Void.TYPE;
        Rusherhack$123.A[2] = "java/lang/Void";
        objectArray[3] = "M<2\u001c'6Q&0@=\"A%{Q9*G !\u001c<.R\"{\u0087";
        objectArray[4] = "WE\u00004[OSX\u0000%FO\u0010WO2ASJXBo\\HJB\u0000\b[R\f~L+PEJ|O1";
        objectArray[5] = "u5,}`\u0006i/.!z\u0012y,e0~\u001a\u007f)?}{\u001ej+e\u02d3";
        objectArray[6] = "\u0005qE)\u0000\u007f\u001by_fbc\u001cd";
        objectArray[7] = "1\u0016\u001e?K::\u0019\u000fp*41\u0012\u000b*";
        objectArray[8] = Boolean.TYPE;
        Rusherhack$123.A[8] = "java/lang/Boolean";
        objectArray[9] = ">8%:/a\"\"'f5u2!lw2f4d.{:s8$%:\u0014X>-";
        objectArray[10] = "^b'y?ZUm66BBFj?\u007f";
        objectArray[11] = "\u00060HO=\u0000s\u0010C@,O\u0012\u001eHK(\u0015f";
        objectArray[12] = "\n/\u001a\u000f[A\u0006'\u001bD\u0012I\u001a/\u0019\u000fv]\u0006.2MYC\f.\u0003";
        objectArray[13] = "(>GAr\u0010(>P\u001d~\u001f2uP\u0003~\n5\u0004\u0006\\-H";
        objectArray[14] = "6h@\f\u001bZ6hWP\u0017U,#WN\u0017@+R\u0006\u001b@\u0003";
        objectArray[15] = "\u0018gx\u0007\u0015k\u0018go[\u0019d\u0002,oE\u0019q\u0005];\u0010J0";
        objectArray[16] = "C \u0014Ib\u0014](\u000e\u0006\u0003\u0011](\rF-\r";
        objectArray[17] = Integer.TYPE;
        Rusherhack$123.A[17] = "java/lang/Integer";
        objectArray[18] = "2\r\"uQ),\u00058:6(=\u001e5`\u0010.";
        objectArray[19] = ":I\u0000sF\u0019&S\u0002/\\\r6PI>X\u00050U\u0013sU\u001c<\u0015\u00018U\u0018 I\u0002sY\u00031N\u000b8\u001a!:_\u00121Q";
        objectArray[20] = "S$V\u0005t!O>TYn5_=\u001fHi&Yx]Da3U8V\u0005O\u0018S1VNt";
        objectArray[21] = "}ldqecqde:,kmlgqH\u007fqmH-pmg";
        objectArray[22] = "\u0002\u0012R\u0012~\u000e\u001e\bPNd\u001a\u000e\u000b\u001b_`\u0012\b\u000eA\u0012e\u0016\u001d\f\u001b\u0340";
        objectArray[23] = "+^T\u0001\u001as'VUJS{;^W\u00017o'_vM\u0017y+E";
        objectArray[24] = "\u0002z}\u001f43\tulP_'\u000b~{\ns0\u0006";
        objectArray[25] = "\u0013)[m_A\u0013)L1SN\tbL/S[\u000e\u0013\u0018z\u0000\u001c";
        objectArray[26] = "a0I\u0014\u0000\u0017e-I\u0005\u001d\u0017&\"\u0006\u0012\u001a\u000b|-\u000bO\u0001\u001cb!\u0004\u0015\u001dPG&\r\u0004\r\n:\r\t\u0015!\u000em*/\u0000\u001d\u0016E%\u0017";
        objectArray[27] = "e$,JgZe$;\u0016kU\u007fo;\bk@x\u001en\\2\u0003/\"4\u0005y@Tw`\\9";
        objectArray[28] = "2x\u0011'|e.b\u0013{fq>aXjab8$\u0003}g|.$%}|y3m#}g|.";
        objectArray[29] = "\u001f9':\u001b\u0010\u0003#%f\u0001\u0004\u0013 nw\u0006\u0017\u0015e#{\u0004\b\u0011%$:\b\u0017\u0017>-q\u0007\u0011^\u00184f\u0000\u000b\u0017\b!d\u001d\u0010\u0002.";
        objectArray[30] = "pcc\u000f<\u0000pctS0\u000fj(tM0\u001amY \u0018cZ";
        objectArray[31] = "/dEi[4eo\u0005:6\u01ee\u00157\u0017b\u0006h$}\u001c\"U";
        objectArray[32] = "\u0016\u0012\u0017Ocd\u001a\u0014\u0007V\u001f2K\r\"VD!\\\u0010\rB\u001fb\u0016O\rH`'KK\u0000-";
        objectArray[33] = "\u0012\u0019V$GzY\u0007L2-lL\nO8->N\u0003TsOjUV\u001eB";
        objectArray[34] = "1i|\u0014)\u0019cr2\u0012\u0010\u001f7}p+-D!}7J(\u0015g`\f";
        objectArray[35] = "S\u001f\t[W.Y\u001dN\u0005(0R]sYG0R[7SJgU\u0010\u0007\\\u0010`G!";
        objectArray[36] = "k\u000f;\\1b<\u0000j\u001cQez\u0007}I-c|jlD!;?\n>_o=\u0006";
        objectArray[37] = "U\u001dTG#.^\u0003\u0016FB\u0182;\nP\u0018?7D\fVB{R";
        objectArray[38] = "\bBiI\u0013W\u0004DyPo\u0001U]\\P-\u0015_GRA\r\u0003S]\u0015D\u0005\u0014\b\\*QW\u0016X!";
        objectArray[39] = "\u0012Y&k\u00059H_7\u0006\u04f6SM\u0003\"hRiHF:<9j\u0012[77[>\t\u000e}\u0006";
        objectArray[40] = "3\u0005U\u007f\u000fVbMZ3jW/I(|WT\"\u000eIy\u0006\u0012?5B=ZR7JD;\u0000\u0016R_Tq\u0017J-YR+S/";
        objectArray[41] = "\\*\u001f\u001f\fNDjW\u0005r[[j%SOOF-DV\u001e\t[\u0016";
        objectArray[42] = "x\r\u00109R0\"\u0014\u0003>9`\u001bRKk_)d\u0017\u0016oRL$]E3\\3a\u0000A>9";
        objectArray[43] = "Vr@o%\u001e\u0004i\u000ei\u001c\u001eTmv=l\u0002=+Bkp\u0007S)T<,~";
        objectArray[44] = "qO'R7=1I}JFj)X+IF8+Q0\u0002$l0\u0004z3";
        objectArray[45] = "\"O\u00070H_xI\u0016]\u027d5~@_m\u0019\u00044K\u001f>";
        objectArray[46] = "hmg\u001aOL0a`\u001b2Q,}n\u001a2\u0003f9o\u0005MF;=b`\rGfdu\u001eL\u00047|\tYTX$6k\rO\rn\u0007";
        objectArray[47] = "bd.-H\n8b?@\u0505`4a1\"\bY8g!;tY8e#+N\\}}w@";
        objectArray[48] = "gZ\u001a\u0000j1=Q\rR\n=;G\u0017\nf\u000fl\nNR;XgZ\u001a\u0000j1=Q\rR\n1=T\u001d\tqf/\u0002\u001dm;9;V\u0017\u0004a2,\u0004w";
        objectArray[49] = "\u0002\u0001\"q>9\u0017Fyq\u00015\u0006\u0007|vm\u0007RC&+:P\u0002\u0010s{e+U\u0002%{\u0001:WAmo{\"\u0017\tw\u0011";
        objectArray[50] = "\u001b\u0005!IdO\u0017\u00031P\u0018\u0019F\u001a\u0014PY\u0010Wf7W(\u000bN\u00191QrO+";
        objectArray[51] = "X0\u0001&\u00143\u000f\"W&p-\\'\u000e+\u001c\u001f\ba^vAH\u000ekP*\u00157K6T'p!Z4\u0004(\u000bvHb\u0004L";
        objectArray[52] = "BW\u001bj\u0015G\u0010@H;o\u027by\u0010\u00033\u000eTEP\u0005i\u0016%";
        objectArray[53] = "f\u000eIt\u0019_s\\K$d\u000fd\u00183{T^o\u0001L>\tZbd\u0003'\u0018\u0002u]\u000f!\b\u001b\t";
        objectArray[54] = "W\u0015VRvO\r\u0013G? %QMI]/\u0015\u0000\r\fEJE\u000f\u000fWZz\u0014OJO?";
        objectArray[55] = "\u0007DQOZ\u000f\u001b\u0001D\u00046\u0011\u0006QE\u0012aC^\u0006\u001fC6N\u0006QL\u001e_\u0014\rF\u001e";
        objectArray[56] = "pX@.(\u001acLC)VLvDT\u001fm\u001b !\u0011u-W*@\u0014$kJ\u0011";
        objectArray[57] = "hFV{iz1JO8U+\n\u001a\u0016y3bu_K}>\u00075\u0015\u0018!0xpH\u001c,U";
        objectArray[58] = "^\u0018\n$\u0018\u0005\u0014\u0013Jwu\u011ddKOd\u0013^\u0019\u0000Q~\u0005";
        objectArray[59] = "z}10&I}5skBNxbog\u0015\u001c 64;BIc1k4+\\$jk";
        Object[] objectArray2 = objectArray;
        objectArray[60] = "\u0003s$ M\bCu~8<NRl&?Q4\u00024:1\u0007U\u0007e|,<\tM2-8R\u000b[eqA";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$123.m(l, l2);
            object = z[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$123.z[n] = clazz = Class.forName(A[n]);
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
        Field field = Rusherhack$123.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$123.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$123.m(l, l2);
        Object object = z[n];
        if (object instanceof String) {
            String string = A[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$123.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$123.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$123.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$123.z[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$123.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$123.z[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$123.n(524171574939794L, 0L);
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
        Method method = Rusherhack$123.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$123.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$123.m(l, l2);
        Object object = z[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = A[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$123.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$123.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$123.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$123.z[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$123.n(524171574939794L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$123.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$123.z[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$123.n(524171574939794L, 0L);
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
            if (c == 'r' || c == '\u00d6' || c == 'D' || c == '\u00d5') {
                field = Rusherhack$123.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$123.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$123.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite i(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$123" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$123.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$123.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$123.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}


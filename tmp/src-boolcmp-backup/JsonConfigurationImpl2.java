/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class JsonConfigurationImpl2
extends JsonConfiguration
implements JsonSerializable {
    private final HashMap<String, JsonSerializable> field408;
    private static final long c;
    private static final String[] d;
    private static final String[] k;
    private static final Map l;
    private static final long m;
    private static final Object[] n;
    private static final String[] o;

    public HashMap<String, JsonSerializable> string70() {
        long l = c ^ 0x3B5B8E3186D5L;
        return JsonConfigurationImpl2.d("\u00c1", (Object)this, (long)-5462330798340680464L, (long)l);
    }

    public boolean method41(IReferenceable object) {
        boolean bl;
        long l;
        block3: {
            l = c ^ 0x5EB89C863158L;
            CallSite callSite = JsonConfigurationImpl2.d("h", (long)266062930170316297L, (long)l);
            JsonConfigurationImpl2 c_E4830C = object2;
            Object object2 = object;
            object = c_E4830C;
            try {
                bl = object2 instanceof JsonSerializable;
                if (callSite != false) break block3;
                if (bl) {
                }
            }
            catch (class_151 class_1512) {
                throw (Throwable)JsonConfigurationImpl2.d("h", (Object)class_1512, (long)266640818096943004L, (long)l);
            }
            bl = false;
        }
        return bl;
        JsonSerializable jsonSerializable = (JsonSerializable)object2;
        JsonConfigurationImpl2.d("m", (Object)JsonConfigurationImpl2.d("\u00c1", (Object)object, (long)269234076405064573L, (long)l), (Object)JsonConfigurationImpl2.d("m", (Object)object2, (long)265737746230851259L, (long)l), (Object)jsonSerializable, (long)267229096059219301L, (long)l);
        return (5 >> 2) != 0;
    }

    public boolean field88(IReferenceable object) {
        Object object2;
        block12: {
            long l;
            block13: {
                Object object3;
                CallSite callSite;
                block11: {
                    boolean bl;
                    block9: {
                        block10: {
                            l = c ^ 0x17B50F2F9AB9L;
                            callSite = JsonConfigurationImpl2.d("h", (long)-6318383550986410984L, (long)l);
                            JsonConfigurationImpl2 c_E4830C = object4;
                            Object object4 = object;
                            object = c_E4830C;
                            try {
                                try {
                                    bl = object4 instanceof JsonSerializable;
                                    if (callSite == false) break block9;
                                    if (!bl) break block10;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)JsonConfigurationImpl2.d("h", (Object)class_1512, (long)-6317981396453292931L, (long)l);
                                }
                                JsonSerializable unused0 = (JsonSerializable)object4;
                                object3 = object;
                                break block11;
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)JsonConfigurationImpl2.d("h", (Object)class_1513, (long)-6317981396453292931L, (long)l);
                            }
                        }
                        bl = false;
                    }
                    return bl;
                }
                try {
                    try {
                        object2 = JsonConfigurationImpl2.d("m", (Object)JsonConfigurationImpl2.d("\u00c1", (Object)object3, (long)-6314666824174384996L, (long)l), (Object)JsonConfigurationImpl2.d("m", (Object)object4, (long)-6318165311024980646L, (long)l), (long)-6316628043244327633L, (long)l);
                        if (callSite == false) break block12;
                        if (object2 == false) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw (Throwable)JsonConfigurationImpl2.d("h", (Object)class_1514, (long)-6317981396453292931L, (long)l);
                    }
                    return (3 >> 2) != 0;
                }
                catch (class_151 class_1515) {
                    throw (Throwable)JsonConfigurationImpl2.d("h", (Object)class_1515, (long)-6317981396453292931L, (long)l);
                }
            }
            JsonConfigurationImpl2.d("m", (Object)JsonConfigurationImpl2.d("\u00c1", (Object)object, (long)-6314666824174384996L, (long)l), (Object)JsonConfigurationImpl2.d("m", (Object)object4, (long)-6318165311024980646L, (long)l), (long)-6316329345880822367L, (long)l);
            object2 = 2 ^ 3;
        }
        return (boolean)object2;
    }

    public JsonConfigurationImpl2() {
        super(RenderImpl4.invoke117((String)((Object)JsonConfigurationImpl2.c("o", (int)6119, (long)(0x28373D6CAAF97F22L ^ l)))), RusherHackAPI.getConfigPath().resolve(SubscriberBase.$((String)((Object)" $(*&$i\"4')"))).toFile());
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = c ^ 0x7D2A2E77FAD5L;
                    CallSite callSite = JsonConfigurationImpl2.d("h", (long)-4018304598312596092L, (long)l);
                    JsonConfigurationImpl2 c_E4830C = this;
                    JsonConfigurationImpl2 c_E4830C2 = this;
                    c_E4830C.field408 = new HashMap();
                    ;
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            if (JsonConfigurationImpl2.d("h", (long)-4018403282471110528L, (long)l) != false) break block4;
                            if (callSite2 == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)JsonConfigurationImpl2.d("h", (Object)class_1512, (long)-4017650689450154991L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)JsonConfigurationImpl2.d("h", (Object)class_1513, (long)-4017650689450154991L, (long)l);
                    }
                }
                bl = true;
            }
            JsonConfigurationImpl2.d("h", (boolean)bl, (long)-4018684116300820401L, (long)l);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    public boolean field601(JsonElement var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public JsonElement method24() {
        CallSite callSite;
        long l = c ^ 0x4BEFCB99C37EL;
        JsonConfigurationImpl2 c_E4830C = entry;
        JsonArray jsonArray = new JsonArray();
        CallSite callSite2 = callSite = JsonConfigurationImpl2.d("m", (Object)JsonConfigurationImpl2.d("m", (Object)JsonConfigurationImpl2.d("\u00c1", (Object)c_E4830C, (long)-1037350050259136165L, (long)l), (long)-1040254214512998489L, (long)l), (long)-1038228458562948580L, (long)l);
        while (JsonConfigurationImpl2.d("m", (Object)callSite2, (long)-1038472500696101252L, (long)l) != false) {
            Map.Entry entry = (Map.Entry)((Object)JsonConfigurationImpl2.d("m", (Object)callSite, (long)-1038924993571661375L, (long)l));
            JsonObject jsonObject = new JsonObject();
            JsonConfigurationImpl2.d("m", (Object)jsonObject, (Object)((String)((Object)JsonConfigurationImpl2.d("m", (Object)entry, (long)-1038412299844939156L, (long)l))), (Object)((JsonElement)JsonConfigurationImpl2.d("m", (Object)((JsonSerializable)((Object)JsonConfigurationImpl2.d("m", (Object)entry, (long)-1037108910866523894L, (long)l))), (long)-1038866039309260497L, (long)l)), (long)-1038741837163639591L, (long)l);
            callSite2 = callSite;
            JsonConfigurationImpl2.d("m", (Object)jsonArray, (Object)jsonObject, (long)-1039117701404158235L, (long)l);
        }
        return jsonArray;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable b(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x20F3;
        if (k[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])JsonConfigurationImpl2.l.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    JsonConfigurationImpl2.l.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/JsonConfigurationImpl2", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            JsonConfigurationImpl2.k[n2] = JsonConfigurationImpl2.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return k[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonConfigurationImpl2.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/JsonConfigurationImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = JsonConfigurationImpl2.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 61;
            case 2 -> 17;
            case 3 -> 60;
            case 4 -> 15;
            case 5 -> 22;
            case 6 -> 5;
            case 7 -> 37;
            case 8 -> 3;
            case 9 -> 18;
            case 10 -> 12;
            case 11 -> 45;
            case 12 -> 13;
            case 13 -> 33;
            case 14 -> 20;
            case 15 -> 59;
            case 16 -> 39;
            case 17 -> 24;
            case 18 -> 58;
            case 19 -> 47;
            case 20 -> 38;
            case 21 -> 44;
            case 22 -> 53;
            case 23 -> 51;
            case 24 -> 62;
            case 25 -> 42;
            case 26 -> 48;
            case 27 -> 40;
            case 28 -> 0;
            case 29 -> 19;
            case 30 -> 9;
            case 31 -> 32;
            case 32 -> 56;
            case 33 -> 21;
            case 34 -> 63;
            case 35 -> 29;
            case 36 -> 36;
            case 37 -> 55;
            case 38 -> 25;
            case 39 -> 30;
            case 40 -> 35;
            case 41 -> 57;
            case 42 -> 6;
            case 43 -> 31;
            case 44 -> 52;
            case 45 -> 7;
            case 46 -> 1;
            case 47 -> 4;
            case 48 -> 11;
            case 49 -> 23;
            case 50 -> 34;
            case 51 -> 27;
            case 52 -> 2;
            case 53 -> 14;
            case 54 -> 41;
            case 55 -> 28;
            case 56 -> 49;
            case 57 -> 54;
            case 58 -> 16;
            case 59 -> 43;
            case 60 -> 50;
            case 61 -> 46;
            case 62 -> 8;
            default -> 26;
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
        JsonConfigurationImpl2.o[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = n;
        n[0] = "6\u001c\u001b{vW*\u0006\u0019'lC:\u0005R6hK<\u0000\b{mO)\u0002R\u0209";
        objectArray[1] = "w\u00000s<\r{\b18u\u0005g\u00003s\u0011\u0011{\u0001\u00181>\u000fq\u0001)";
        objectArray[2] = Boolean.TYPE;
        JsonConfigurationImpl2.o[2] = "java/lang/Boolean";
        objectArray[3] = "{7j!*\u0010g-h}0\u0004w.#l7\u0017qk~j,\u0011}+j!\u000b\u0000`1da?";
        objectArray[4] = "6\u001e\u0015~y#=\u0011\u00041\u0003'.\u0010\u0014~5#9";
        objectArray[5] = "cu\u0005\u0019\u001ey\u007fo\u0007E\u0004molLT\u0000eii\u0016\u0019\u0005a|kL\u00cc";
        objectArray[6] = Void.TYPE;
        JsonConfigurationImpl2.o[6] = "java/lang/Void";
        objectArray[7] = "\u0002\u0004t\u001f80\u001e\u001evC\"$\u000e\u001d=R&,\b\u0018g\u001f+5\u0004Xp^$#\u0004\u0011=r%+\u000b\u001ftD8$\u0019\u001f|_";
        objectArray[8] = Integer.TYPE;
        JsonConfigurationImpl2.o[8] = "java/lang/Integer";
        objectArray[9] = "x,\u0018FJtf$\u0002\t,`a%#F\u0014";
        objectArray[10] = "6g7$\u0018~=h&kyp6c\"1";
        objectArray[11] = "Gp7t9R[j5(#FKi~9$UM,94?BZd19.T\u0006K\u0002?-BZg>9.FJn5";
        objectArray[12] = "!:B\u0012g\u000b*5S]\u001a\u001392Z\u0014";
        objectArray[13] = "0T6#?a.\\,l\\u*\u0011\u0005,ef#";
        objectArray[14] = "5\u001cKIc\u0007)\u0006I\u0015y\u00139\u0005\u0002\u0004}\u001b?\u0000XIx\u001f*\u0002\u0002\u027b";
        objectArray[15] = "^y?5eUBc=i\u007fAR`vxxRT%4tpGXe?5^l^l";
        objectArray[16] = "E\u001aN\u0007\u0019\u00130:E\b\b\\Q4N\u0003\f\u0006%";
        objectArray[17] = "GgF&C|[}DzYhK~\u000fk]`M{U&XdXy\u000fzTgLpS&\u0128";
        objectArray[18] = "H}K$\u000fxTgIx\u0015lDd\u0002i\u0011dBaX$\u0422";
        objectArray[19] = "d\u007f\u0006\u0010\u0015Cxe\u0004L\u000fWhfO]\bDn#\rQ\u0000Qbc\u0006\u0010.zdj\u0006[\u0015";
        objectArray[20] = "#\u0010\u0012:\u000bv/\u0018\u0013qB~3\u0010\u0011:&j/\u00110v\u0006|#\u000b";
        objectArray[21] = "9=\u0005Auv'5\u001f\u000e\bf'";
        objectArray[22] = "gW-\u0016G@{M/J]TkNd[ZGm\u000b9]G\\iI#BP\u001bAv/J\\TdL0YWYm";
        objectArray[23] = "S\u0011:u#\"M\u0019 :D#\\\u0002-`b%";
        objectArray[24] = "}&KO\u0018>q.J\u0004Q6m&HO5\"q'g\u0013\r0g";
        objectArray[25] = "|\u0017|>N'\t7w1_hh9|:[2\u001c";
        objectArray[26] = "R\n=\u000fb\u000fN\u0010?Sx\u001b^\u0013tB\u007f\bXV?Wu\u0014IV)Tr\t^\n3CuTn\r8Rs\bT\u001a?SR\u001bN\u001d";
        objectArray[27] = "`u@^NRekQ8\u03c281tV\\F\u0001dpSA";
        objectArray[28] = "\bm\u0006@\"qVc\u001fHFtT{3K\"fT\u0007ROyjR8WEy`9";
        objectArray[29] = "h\"j)I(a:k&#74%VtLcgfk+]d+YftX8:82=\u001e\"Y";
        objectArray[30] = "t\u0004W3\u0002wd\u0007\u0013.h\u04eb\u001f\u000b\u0002sV1\"T\u0013t\u001a\u000e/TVvW3pEQ:h";
        objectArray[31] = "\"R~3`\u001ey\u001a(m\u0000\u015bI\u00139nm\u001d9\u001a!obw";
        objectArray[32] = "\bT[\"\u001c.\u0003\u0019Ll!5\u000bI7.\u0019?\\_GmM;g\u0019UiH\"\n\u0019^0P\\";
        objectArray[33] = "b|\u0002a_%>y\u001e%19ij\u0015(j9s\u0016\u0002<V(u\u007f\u0012?Ho\u000f";
        objectArray[34] = "\tYP\u000e\\N\nZS\b9P\u000b\u0012Am\u0006[Y\u0013VR\u0003QY\u0019=";
        objectArray[35] = "JG,3`\u0003A\n;}]\u0010Y[:*!\u0016_6/x0\u0012@N,{3\u0014%";
        objectArray[36] = "[\u0013@+#w^\rQM%\u001d\u000fWA.rvK^\u0001-O&\f\u001eSp$b\u0005^PM";
        objectArray[37] = " .>U?>\"/2\u0017\u000fz#7b\u0000k`< \u0003Vb>?&<Sh>5M";
        objectArray[38] = "\u0017=\u0002`3pB9\u0007}W\"M-\r~WuK{\rz:u@\"\u0015\u0004";
        objectArray[39] = "@BdX*n\u001cGx\u001cDvAD\tP+$\u0013\u00174\u000f:#_(uX'$WX6\f#\u001f\u0011J2\t:r\u0011Ak\u0011D";
        objectArray[40] = ">Zk\tSW;Dzo\u050c=-\u001exTEMnJ|o\u0006S3\u001fg\u0013^\r#T\u001b";
        objectArray[41] = "D\u001dJ$/2\u0010T\f>L<\u0019Qk)\">\u000e@W/!\u0010\u0019\\1t#hJ\u0012\f+2o\u0006-";
        objectArray[42] = "\u001b\u000ez_cZE\u0000cW\u0007_G\u0018RPv0\u0015\t.Ll\u000f\u0010\u0003.F\u0007";
        objectArray[43] = "w;/;0Nt8,=UVq{\u00045%J\u00189,:lJdar*'6";
        objectArray[44] = "\u0015;Ur\t\u0015\u00058K5s\u001d\u00043Hg\u000f\u001b\u0002^]5\u001e\u001f\u001d&^6\u001d\u0019x";
        objectArray[45] = "\"'>Qj\u001af}-S\n\u0465\u0019~;_3^e&eOx\"";
        objectArray[46] = "Oi<?\u0017\u001a\u000b3/=w\u00e1t091N^\bhg!\u0005\"";
        objectArray[47] = "\u001cY7i z\u001e\u001apxXn\u001cZi\u0003h~N\u001e0>7oIR\u000fc'r\u0012Eqaau\u0011 3acx\u000bM3j:`u";
        objectArray[48] = ";XA?:\u0014n\\D\"^@cY]*\u0005@y%J>9Q\u007fLZ='\u0016\u0005";
        objectArray[49] = "~&\u0012N@.|eU_8(m%M^8uxd\u0014\u001b\u0005*icX$X:t8OZZ|s;*\u0018Z~~!G\u0018Q'f_";
        objectArray[50] = ";}\u000e\u000b\u001b\u001a\u007frJ\u0015 \u03ad\u0001+]\n\u0019\n}s\u0003\u001aRv";
        objectArray[51] = "G8Lz\f~\u0012<Igh=\u0014 M`\u0005GF(\u0015o\u0003xC\"\u0015ehx\u0014z[uW}\u001ezQ\u001e";
        objectArray[52] = "+^\u0001|A\u0014r^\u000fkx\u0000q\f\u000bv\u0002dz\u0003\u000ey\t\u0001dZ\u001fz";
        objectArray[53] = "\u00140)6P8\u00161%t`k\u0017(yp\u0001n\u001e2fg`8\u0017lea_=\u001dlo\nYi\u0018jhv\u00017\b!\u0014";
        objectArray[54] = ">dO~eez>\\|\u0005\u0185\u0005=Jp<!ye\u0014`w]9f\u001f{{09mFc\u0005";
        objectArray[55] = "v\u00048O\rz#\u0000=Ri(/\u001f\"B\b%3:3Zi|%F/@Vy/F%+P-*@\"W\bs:\u000b^";
        objectArray[56] = "\u0005\\%B5V\\\\+U\fB_\b,}vG_\u001b!Y}&\u0006_0T1X]\\\"\u0019";
        objectArray[57] = "\r}jo\u0001L\bc{\t\u0268&\u001e9y2\u0017V]m}\t";
        objectArray[58] = "\u0010uEU2\"K=\u0013\u000bR\u0383{n\t\b3+\u00125A^m";
        objectArray[59] = "tne\u0010%-s4`\u0012Y\u007f\u0015osUgl(0bR+S%0'Pfnz! \u001cY";
        Object[] objectArray2 = objectArray;
        objectArray[60] = "*La\n'|\u007fHd\u0017C=iM\u0007Q.zeZ8T$zo18\u0003|4\u007f\u000e=\t|>\u0014\u000ejQ2.+\u000b`Q8E";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = JsonConfigurationImpl2.i(l, l2);
            object = JsonConfigurationImpl2.n[n];
            try {
                if (!(object instanceof String)) break block2;
                JsonConfigurationImpl2.n[n] = clazz = Class.forName(o[n]);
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
        Field field = JsonConfigurationImpl2.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = JsonConfigurationImpl2.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = JsonConfigurationImpl2.i(l, l2);
        Object object = JsonConfigurationImpl2.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonConfigurationImpl2.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonConfigurationImpl2.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonConfigurationImpl2.e(clazz3, string2, clazz2)) != null) {
                    JsonConfigurationImpl2.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonConfigurationImpl2.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonConfigurationImpl2.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonConfigurationImpl2.j(751038532607512L, 0L);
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
        Method method = JsonConfigurationImpl2.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = JsonConfigurationImpl2.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = JsonConfigurationImpl2.i(l, l2);
        Object object = JsonConfigurationImpl2.n[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = o[n];
                int n3 = string2.indexOf(8);
                clazz3 = JsonConfigurationImpl2.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonConfigurationImpl2.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonConfigurationImpl2.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonConfigurationImpl2.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonConfigurationImpl2.j(751038532607512L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonConfigurationImpl2.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonConfigurationImpl2.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonConfigurationImpl2.j(751038532607512L, 0L);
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
            if (c == '\u00c1' || c == 'q' || c == '\u00de' || c == '\u00c6') {
                field = JsonConfigurationImpl2.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = JsonConfigurationImpl2.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'h' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = JsonConfigurationImpl2.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/JsonConfigurationImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(JsonConfigurationImpl2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonConfigurationImpl2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


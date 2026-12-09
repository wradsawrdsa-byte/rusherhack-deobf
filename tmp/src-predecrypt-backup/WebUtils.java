/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.api.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.WebUtils$FormBuilder;
import org.rusherhack.client.api.utils.WebUtils$UUIDSerializer;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.local.LocalHttp;

public final class WebUtils {
    public static final String USER_AGENT;
    public static final Gson GSON;
    public static final HttpClient HTTP_CLIENT;
    public static final String LEGIT_USER_AGENT;
    public static final Pattern URL_PATTERN;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final Object[] f;
    private static final String[] g;

    public static HttpRequest.Builder newJsonPostRequest(URI object, String object2) {
        long l = a ^ 0x74F546BFF629L;
        URI uRI = object;
        object = object2;
        object2 = uRI;
        return WebUtils.b("\u00ee", (Object)WebUtils.b("\u00ee", (Object)WebUtils.b("E", (Object)object2, (long)-718387231520671881L, (long)l), (Object)WebUtils.b("E", (Object)object, (long)-720168012760062631L, (long)l), (long)-719685876996101729L, (long)l), (Object)WebUtils.b("E", (Object)WebUtils.a("o", (int)3612, (long)(0x601AF1F740EDF3EBL ^ l)), (long)-712960234903596271L, (long)l), (Object)WebUtils.b("E", (Object)WebUtils.a("o", (int)2976, (long)(0x36BEBA2A3A227651L ^ l)), (long)-718988301934700528L, (long)l), (long)-712696726245200052L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static <T> HttpResponse<T> sendCheckedGetRequest(URI uRI, HttpResponse.BodyHandler<T> bodyHandler) {
        return LocalHttp.get(uRI, bodyHandler);
    }

    public static <T> HttpResponse<T> sendRequest(HttpRequest httpRequest, HttpResponse.BodyHandler<T> bodyHandler) {
        return LocalHttp.read(httpRequest, bodyHandler);
    }

    public static HttpRequest.Builder newRequestBuilder(URI uRI) {
        long l = a ^ 0x2E9E11669B9EL;
        return WebUtils.b("\u00ee", (Object)WebUtils.b("E", (Object)uRI, (long)-7226443586366274521L, (long)l), (Object)WebUtils.b("E", (Object)WebUtils.a("o", (int)23354, (long)(0x64B2A5AC6742CB7DL ^ l)), (long)-7227440013391415897L, (long)l), (Object)WebUtils.b("c", (long)-7227728571481191825L, (long)l), (long)-7229222495922208005L, (long)l);
    }

    public static <T> HttpResponse<T> sendPostRequest(URI uRI, HttpRequest.BodyPublisher bodyPublisher, HttpResponse.BodyHandler<T> bodyHandler) {
        return LocalHttp.post(uRI, bodyPublisher, bodyHandler);
    }

    private static /* synthetic */ Object lambda$ofJson$0(Class object, String object2) {
        long l = a ^ 0x7E3B0FCF1BF5L;
        Class clazz = object;
        object = object2;
        object2 = clazz;
        return WebUtils.b("\u00ee", (Object)WebUtils.b("c", (long)2007774974281557139L, (long)l), (Object)object, (Object)object2, (long)2007313422896474532L, (long)l);
    }

    public static <T> HttpResponse<T> sendGetRequest(URI uRI, HttpResponse.BodyHandler<T> bodyHandler) {
        return LocalHttp.get(uRI, bodyHandler);
    }

    public static HttpResponse.BodyHandler<JsonElement> ofJson() {
        long l = a ^ 0x1584FEB78560L;
        return WebUtils.b("E", JsonElement.class, (long)-8840795047191758063L, (long)l);
    }

    public static HttpRequest.Builder newFormPostRequest(URI object, WebUtils$FormBuilder object2) {
        long l = a ^ 0x7CB9AC06CE3FL;
        URI uRI = object;
        object = object2;
        object2 = uRI;
        return WebUtils.b("\u00ee", (Object)WebUtils.b("\u00ee", (Object)WebUtils.b("E", (Object)object2, (long)-3597867223459197087L, (long)l), (Object)WebUtils.b("E", (Object)WebUtils.b("\u00ee", (Object)object, (long)-3599460198255813877L, (long)l), (long)-3596270198628328113L, (long)l), (long)-3596931554754883191L, (long)l), (Object)WebUtils.b("E", (Object)WebUtils.a("o", (int)27543, (long)(0x4116DE170EAB2E73L ^ l)), (long)-3599213666237502713L, (long)l), (Object)WebUtils.b("E", (Object)WebUtils.a("o", (int)13079, (long)(0x51476293CC9976F7L ^ l)), (long)-3597342844618252282L, (long)l), (long)-3598949675468908710L, (long)l);
    }

    public static HttpRequest.Builder newJsonPostRequest(URI uRI, JsonElement object) {
        long l = a ^ 0x4A54DA01AC1FL;
        URI uRI2 = uRI;
        uRI = object;
        object = uRI2;
        return WebUtils.b("E", (Object)object, (Object)WebUtils.b("\u00ee", (Object)WebUtils.b("c", (long)-6037294256728173703L, (long)l), (Object)uRI, (long)-6038657779137813510L, (long)l), (long)-6040326816264094477L, (long)l);
    }

    public static <T> HttpResponse.BodyHandler<T> ofJson(Class<T> clazz) {
        return object2 -> {
            long l = a ^ 0x4D1384C8BE6EL;
            Class clazz = clazz;
            clazz = object2;
            object2 = clazz;
            return WebUtils.b("E", (Object)WebUtils.b("E", (Object)WebUtils.b("c", (long)-4736754780526205578L, (long)l), (long)-4737586103526879849L, (long)l), arg_0 -> WebUtils.lambda$ofJson$0((Class)((Object)object2), arg_0), (long)-4736572828095777196L, (long)l);
        };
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xBFB;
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
                throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils", exception);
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
            WebUtils.c[n2] = WebUtils.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WebUtils.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 46;
            case 1 -> 11;
            case 2 -> 28;
            case 3 -> 12;
            case 4 -> 3;
            case 5 -> 55;
            case 6 -> 32;
            case 7 -> 61;
            case 8 -> 24;
            case 9 -> 29;
            case 10 -> 0;
            case 11 -> 41;
            case 12 -> 35;
            case 13 -> 63;
            case 14 -> 25;
            case 15 -> 49;
            case 16 -> 45;
            case 17 -> 48;
            case 18 -> 33;
            case 19 -> 58;
            case 20 -> 56;
            case 21 -> 31;
            case 22 -> 62;
            case 23 -> 21;
            case 24 -> 13;
            case 25 -> 20;
            case 26 -> 44;
            case 27 -> 10;
            case 28 -> 57;
            case 29 -> 14;
            case 30 -> 27;
            case 31 -> 16;
            case 32 -> 38;
            case 33 -> 18;
            case 34 -> 37;
            case 35 -> 6;
            case 36 -> 5;
            case 37 -> 15;
            case 38 -> 22;
            case 39 -> 26;
            case 40 -> 60;
            case 41 -> 1;
            case 42 -> 47;
            case 43 -> 52;
            case 44 -> 50;
            case 45 -> 19;
            case 46 -> 30;
            case 47 -> 54;
            case 48 -> 39;
            case 49 -> 4;
            case 50 -> 23;
            case 51 -> 51;
            case 52 -> 2;
            case 53 -> 7;
            case 54 -> 17;
            case 55 -> 9;
            case 56 -> 43;
            case 57 -> 34;
            case 58 -> 36;
            case 59 -> 59;
            case 60 -> 42;
            case 61 -> 8;
            case 62 -> 40;
            default -> 53;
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
        WebUtils.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "\u0019G\u0001!o\u0010\u0016RY(5\n\u0003\b?45\u000e0J\u001e%/\nWd\u0002)-\u001a\u0016T";
        objectArray[1] = "aE*QoRnPrX5H{\n\u0014D5LHH5U/H/v9T(NnG(";
        objectArray[2] = "v9\u0003pd\u001bv9\u0014,h\u0014lr\u00142h\u0001k\u0003Fk<";
        objectArray[3] = "|\u0007!\u001e\b\\|\u00076B\u0004SfL6\\\u0004Fa=c\u0004]\f";
        objectArray[4] = "yY\"\u001b(AzU1TB@aY \u0013i[";
        objectArray[5] = Long.TYPE;
        WebUtils.g[5] = "java/lang/Long";
        objectArray[6] = "SX\u0018D\u000b\u0013MP\u0002\u000bW\u0003^\\\u0016\u000bu\u0007MM\u000bWK";
        objectArray[7] = "\u0010\u00032|F?\u001b\f#3;'\b\u000b*z";
        objectArray[8] = Integer.TYPE;
        WebUtils.g[8] = "java/lang/Integer";
        objectArray[9] = "z$\u001a%%if>\u0018y?}v=Sh;up8\t%6l|x/~$tp$5j4wT\u00064";
        objectArray[10] = "p\u0001PJ'\u001b\u007f\u0014\bC}\u0001jNn_}\u0005Y\fONg\u0001";
        objectArray[11] = "m@\u0012V\u0015,aH\u0013\u001d\\$}@\u0011V50aA=\r\u001b/jJ\r";
        objectArray[12] = "K E\n,\fG(DAe\u0004[ F\n\f\u0010G!";
        objectArray[13] = "NlfUV\fEcw\u001a\n\u0005BauW\fNpt`Q";
        objectArray[14] = "~%\u001d<\t-u*\fsh#~!\b)";
        objectArray[15] = "\fIi\u001e8\u000f\u0010SkB\"\u001b\u0000P S%\b\u0006\u0015m_'\u0017\u0002Uj\u001e/\u0002\u0000^~D#\u0015\rH s%\u0017\u000eZ`T\u000f\u0002\u0000^~D#\u0015\r";
        objectArray[16] = ".!<z652;>&,!\"8u7()$=/z%0(}. -,2}\f1&\u00155:7'";
        objectArray[17] = "Isy,)UFf!%sOS<G9sKqw~8bHW6M8nWGw}";
        objectArray[18] = "v4Br`cy!\u001a{:yl{|g:}N0Ef+~h";
        objectArray[19] = "+V/>\n\\$Cw7PF1\u0019\u0011+PB\u0013R(*AA5\u0013\u001b0@K\u0011B;3MA)R+";
        objectArray[20] = "\u000b:B; M\u0004/\u001a\u000f\\j";
        objectArray[21] = "VY\u0015@>\nYLMId\u0010L\u0016+Ud\u0014n]\u0010Q\u007f\nO]Gc\u007f\u0000Ep\u0002Ot\bYJ";
        objectArray[22] = "\u0012QFBz\u0002\u001dD\u001eK \u0018\b\u001exW \u001c*UCS;\u0002\u000bU";
        objectArray[23] = "\u0015N.<\u001e\n\u001a[v5D\u0010\u000f\u0001\u0010)D\u0014-J+-_\n\fJ|\u001f_\u0000\u0006|-?C\u0007\rF:8B\u0017";
        objectArray[24] = "#=\u007f\tZ(,('\u0000\u000029rA\u001c\u00006\u001b9z\u0018\u001b(:9-*\u001b\"0\u000f|\n\u0007%;5k\r\u0006";
        objectArray[25] = "\u0000w1J\u0000\n\u001e\u007f+\u0005H\n\u0004u3BA\u0011DP2EM\u000b\u0003y)";
        objectArray[26] = "P\u0007c]XPS\t;_\u001e_H\u0015pHX}R\u0007gO\u0013J";
        objectArray[27] = "cl^,6t`b\u0006.p{{~M96I}lF)yhmN@,jily[";
        objectArray[28] = "_\"~@TRS*\u007f\u000b\u001dZO\"}@yNS#V\u0002VPY#g";
        objectArray[29] = "N1\u001e<6'E>\u000fs['E#\u001b";
        objectArray[30] = "\u000b]&aE6\u0017G$=_\"\u0007Do,X1\u0001\u00014;^/\u0017\u0001\f.C+1[(#D";
        objectArray[31] = "z- [cku8xR9q`b\u001eN9uB)'O(vdh\u0014U)|@94V$vx)$I";
        objectArray[32] = "z\u000bU49Of\u0011Wh#[v\u0012\u001cy'Sp\u0017F4*J|WGn\"VfWe\u007f)oa\u0010^io|z\u000b_X>Sy\u001dWh";
        objectArray[33] = "\u001bM~\u0005\u0017K\u0007W|Y\r_\u0017T7H\tW\u0011Qm\u0005\u0004N\u001d\u0011l_\fR\u0007\u0011P_\u0000S!KpG\u0016";
        objectArray[34] = "\u001f\u0015|\u0000\f&\u001f\u0015k\\\u0000)\u0005^kB\u0000<\u0002/9\u001bP";
        objectArray[35] = "\u0014i>\nh~\u0011k\"_V\u0001\"S\nb\u001d\u0005?B\u0014iV~N})U'0\u001e0i";
        objectArray[36] = "\u0003\u0012\r\u0017\u000f\u0019W\u0014\u0004\u0012e\u001b\u0005\u0005\u0005M\u0003\u0011l\u0012\rE\u0004N\u0014\u001fG\u0017\u001c~\f\u001cM]\\F\u0012@\u0001Ne\u0011\u001c\u0014\u001c\u001c\u001d\u001cVF\u0004,";
        objectArray[37] = "-B\bEr+8_VU\u000e\f\u0000el>b={\\KTu+,F0Trl<BOAo2,>";
        objectArray[38] = "M{.8\u0016\u000e\r/-C\u001f\u0016\u0012up<+\u001c\u001apm.\u001a\r\r\u0011l'\b\u0003F,ly\u0015qM{.8\u0016\u000e\r/-C";
        objectArray[39] = "8E,d[[v\u0015a$;Qj\u00132\u001fPQd\u00182$QSw\u0007^q\u0003Md\u001e?.IK`u0t\u000bO9\u00071a\u0007J\u0007";
        objectArray[40] = "tWg\u0002\\(wDs]b. }cY\u0005/\"]\u000e\t\u00061/]|\u000b^3'&4C\u000bypG7P\u001f&N";
        objectArray[41] = "Ni\u0010\u007f4_\u000e=\u0013\u00048G\u0013eDo/|\u0014fDc.\\u9Xmc\u001e\u0014:Ky< Ni\u0010\u007f4_\u000e=\u0013\u0004";
        objectArray[42] = "?\u0007z\"=OaP&(CId\td;'O\u0003Q}9(\u001bjVy*\u007f\">\u0011\"7-\u0019>\r{<C\u001eh\nd$.@?VnZ";
        objectArray[43] = "3MNK\r~6OR\u001e3:4MN;^=\u0003F[\t^:%+O\u0015\fx0GH\t]yYE\u001a\u0013P*8\u001aP\u0015TA7@\u0012\u0011\r36U\u001e\u00143";
        objectArray[44] = "4\u0017A\u007fI7n\u001e@'.<><]dO=?g\u001c\u007fM0i\u000e\u001b{^gP\u000bH\"L :\u001c^uV[";
        objectArray[45] = "\u0000\u0013\u001an_\u0007\u0005\u0011\u0006;aw120QQW\fI\u000bk\u001cXP\u0013";
        objectArray[46] = "\u000b$Y]}G\n&JB\u0011\u001a\r pMp\u0018\f2@0|\u001d_fS\\{\u0001\u000eg:ZmD\u001b#EOp\u001a\u000b_";
        objectArray[47] = "sK^3&qvIBf\u0018'\u0019KK3i6t\u0016Sw%N\u007fT\r}`#\"LI1\u0018";
        objectArray[48] = "Ho<xs,Mm -MtLK+ +\u0013A6;~+-\u001a3m M}\u001an3,,\"Ph7G";
        objectArray[49] = "M\u0018\u000f\u0005e\u0016\rL\f~h\u0014\u0017\u0016Z~=Y\u0004\tV\u000fs\tII6";
        objectArray[50] = "9\u0007'?3\u000e>U=`U\u0000d\u0001/TiS9YW>4\bh]>90\u001b?d";
        objectArray[51] = "\u0004&`GO\u001f\u0001$|\u0012q}5\rV/8o#\u0006PxLA\r+5\u0011KE\u001e|";
        objectArray[52] = "[1io>k\u0016>55C?\u00119j\u001186\r^22 :R7563mk=08z7Uf5n$QZ\"6m38\u001bc2\"C";
        objectArray[53] = "\u00102 ^E\u000e\u0005/~N9\u001b\u0007/|I9\u001a\u0001-uI\u0002\u001b\u0003>j%";
        objectArray[54] = "3`Ad^T6b]1`\r4yw6\u0019\u00164}Q\u0011\u001d\n=j@!`\u000689\u00142\f\u0001$h\u0015[\n\u0017a}Q$\u001f\n?m-";
        objectArray[55] = ")\u001d\u0010\b\u0002<}\u001b\u0019\rh<()\u001cI\t=)r\u0001Z\u0016;$\u001eYCPgF\u001d\u0010Z\tk>\u0010Z\b\u0011[";
        objectArray[56] = "HA\u0003Ta\t\u0005N_\u000e\u001cO\u001fl\u001e\u000fz3\u001a_\f\u0010wH\u0000BT\u0003\u001c\u000e\u0019M\u000eQu\t\u001d^Yh";
        objectArray[57] = "l?PH\u000eqa.]Vo\u04b9\nb\fM\u0004'ce\b^S\u001e";
        objectArray[58] = "PB\tf\u001fx\u000b^\u000e%ml\u0004O\u000e{\u0001^P\rP#V\tSP\u001e \u000blT\u0002\u0004\u007fm";
        objectArray[59] = "*q}T.I)tcZ\u0017q\u0014\u0005N[\u0017M!5y\t{\u00158s%";
        objectArray[60] = "o\u001cqPjSn\t}UTZ}\u001e=H/jf\u001b,5i\\?\u001a/\u000ei@f\u0011A";
        objectArray[61] = "_%6\u001fC9\u0000u I!=\f2\u0001H[)\u0000)9%\u001c3\u0002%fL\u001b7\u0011r_";
        objectArray[62] = "\bhF:^YF8\u000bz>NZ'~<_L[5NA\u0005B\u000e#S>E\u0016\rX";
        objectArray[63] = "uOy\u0005F\u001a.[*\u0003<V\u0016\frYWC\u007f\u000bvJ\u0000z+PpQ\u0005\u0013,Tc\u0006<";
        objectArray[64] = "\u001fDme\\/\u001aFq0bv\u0018]C!\u0005v-Ez&8}\f_l!\u001e\u0010\u0018C>c\u000b|\u001f_obb-\u0014Ajc\u000b*\u0010R=Z\blMY}%\u001dq\u0013I\u0001";
        objectArray[65] = "\u000e-\u00027ljZ=\u0006k\u0014k\u0016-Za\u0014<\n/U4};\u000e<\u0002\r";
        objectArray[66] = "N^h}S[N\u0000u\u000f%!o\u007fXKc\u001dQCc?^\u001d\u000f^";
        objectArray[67] = "jV\b0G73\u000fLg>` \u000b\u001f S\u000bj\t\u0010`C1'\u0006L:>";
        objectArray[68] = "=1Bb{Ldh\u00065\u0002\n`n]u~\u001dw]Mvo9ahDro\n\r0\u00025m\u0019qzPhop<}\u00050r\u0019}<\u0001\u007f\u0002@=\u007fPw>\u0019d;\u0007\u000e";
        objectArray[69] = "6[\u0019\u0018^\u0016e^\u0006\u0015#X_\u0002\u001d\u0019HM6\u0005\u0019\n\u001ftb^\u001f\u0011\u001a\u001deZ\fF#";
        Object[] objectArray2 = objectArray;
        objectArray[70] = "\u0018\u0013\u0002uE2\r\u000e\\e9-\u001f\u0006VcCMO\u000eYe\u0000$H\nJ29p\u0013\fQ7Pw\u0017\u001f\u0006\u000eS1J\u0014FqF,\u0014\u0004:";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WebUtils.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                WebUtils.f[n] = clazz = Class.forName(g[n]);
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
        Field field = WebUtils.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WebUtils.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = WebUtils.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = WebUtils.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WebUtils.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WebUtils.a(clazz3, string2, clazz2)) != null) {
                    WebUtils.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WebUtils.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WebUtils.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WebUtils.b(995945235916390L, 0L);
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
        Method method = WebUtils.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WebUtils.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = WebUtils.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = WebUtils.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WebUtils.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WebUtils.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        WebUtils.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WebUtils.b(995945235916390L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WebUtils.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WebUtils.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WebUtils.b(995945235916390L, 0L);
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
            if (c == 'u' || c == 'X' || c == 'c' || c == '\u00d3') {
                field = WebUtils.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'u' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WebUtils.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WebUtils.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WebUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WebUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T b(Object... args) {
        return null;
    }
}


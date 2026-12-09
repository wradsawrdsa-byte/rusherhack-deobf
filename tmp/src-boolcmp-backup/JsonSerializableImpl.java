/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl45;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl52;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class JsonSerializableImpl
implements JsonSerializable {
    public Date string124;
    public String field473;
    public static final SimpleDateFormat field450;
    public String field181;
    public boolean field93;
    public String field442;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public JsonSerializableImpl(String string, String object) {
        long l = a ^ 0x714800D166B3L;
        JsonSerializableImpl c_089153 = object2;
        Object object2 = object;
        object();
        ((JsonSerializableImpl)(object = c_089153)).field93 = 2 & 5;
        ((JsonSerializableImpl)(object = c_089153)).field181 = string;
        ((JsonSerializableImpl)(object = c_089153)).field442 = ((JsonSerializableImpl)(object = c_089153)).field181;
        ((JsonSerializableImpl)object).field473 = object2;
        Object object3 = object;
        ((JsonSerializableImpl)object3).string124 = new Date();
    }

    public JsonSerializableImpl(JsonObject object) {
        long l = a ^ 0x7DA5490BA87FL;
        JsonSerializableImpl c_089153 = c_0891532;
        JsonSerializableImpl c_0891532 = object;
        object = c_089153;
        ((JsonSerializableImpl)object).field93 = 3 ^ 3;
        ((JsonSerializableImpl)object).field620((JsonElement)c_0891532);
    }

    public boolean field620(JsonElement object) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x2F2E6B43999FL;
                boolean bl2 = RusherhackImpl52.string157();
                JsonSerializableImpl c_089153 = c_0891532;
                JsonSerializableImpl c_0891532 = object;
                object = c_089153;
                try {
                    bl = c_0891532.isJsonObject();
                    if (bl2) break block5;
                    if (bl) {
                    }
                    break block6;
                }
                catch (Exception exception) {
                    throw JsonSerializableImpl.a(exception);
                }
                c_0891532 = c_0891532.getAsJsonObject();
                long unused0 = 0x78F2B10D2AC6CBDEL ^ l;
                Object object2 = object;
                long unused1 = 0x107551826A8AD000L ^ l;
                JsonSerializableImpl c_0891533 = c_0891532;
                long unused2 = 0x6BA7AAE88D1ACAC2L ^ l;
                long unused3 = 0xAD950FFA1F1C1A3L ^ l;
                object.field442 = c_0891532.get(".#&.<").getAsString();
                object.field181 = c_0891533.get("mR}Sv@uD").getAsString();
                object2.field473 = RusherhackImpl45.Y(c_0891533.get(StringCapture.$("?.<<8 =+")).getAsString());
                object2.field93 = c_0891532.get(BlockReference.$("tud{`}fq")).getAsBoolean();
                try {
                    long unused4 = 0x7CB5FB2FA07C0A49L ^ l;
                    object.string124 = field450.parse(c_0891532.get(StringCapture.$("#.<;b:<*+")).getAsString());
                }
                catch (Exception exception) {
                    Object object3 = object;
                    object3.string124 = new Date();
                }
                return true;
            }
            bl = false;
        }
        return bl;
    }

    public boolean field247() {
        long l = a ^ 0x14902A87AE00L;
        long unused0 = 0x398F6D647B58F134L ^ l;
        return this.field473.startsWith("refresh_token:");
    }

    public JsonSerializableImpl(String string, String string2, String string3, Date object) {
        long l = a ^ 0x671EA322ED0DL;
        JsonSerializableImpl c_089153 = object2;
        Object object2 = object;
        Object object3 = object = c_089153;
        Object object4 = object;
        object();
        ((JsonSerializableImpl)object).field93 = 3 & 4;
        ((JsonSerializableImpl)object4).field442 = string3;
        ((JsonSerializableImpl)object4).field181 = string;
        ((JsonSerializableImpl)object3).field473 = string2;
        ((JsonSerializableImpl)object3).string124 = object2;
    }

    public JsonElement string154() {
        JsonSerializableImpl c_089153;
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = a ^ 0x1D7645065E3CL;
                    JsonSerializableImpl c_0891532 = c_0891533;
                    JsonSerializableImpl c_0891533 = new JsonObject();
                    CallSite callSite = JsonSerializableImpl.b("\u00c9", (long)-2788235745957133223L, (long)l);
                    try {
                        try {
                            long unused0 = 0x6AFEF7EC9C5DD883L ^ l;
                            JsonSerializableImpl c_0891534 = c_0891533;
                            c_089153 = c_0891534;
                            long unused1 = 0x691300E6F5AE5A0CL ^ l;
                            long unused2 = 0x61B27C5839D1BBD6L ^ l;
                            JsonSerializableImpl c_0891535 = c_0891533;
                            long unused3 = 0xAAAE608D5996517L ^ l;
                            long unused4 = 0x62FBCD51F70A36DDL ^ l;
                            JsonSerializableImpl.b("\u00c7", (Object)c_0891533, (Object)JsonSerializableImpl.b("\u00c9", "alias", (long)-2788602153744780246L, (long)l), (Object)JsonSerializableImpl.b("t", (Object)c_0891532, (long)-2788435366644826897L, (long)l), (long)-2792059614708615357L, (long)l);
                            JsonSerializableImpl.b("\u00c7", (Object)c_0891535, (Object)JsonSerializableImpl.b("\u00c9", ":<*=!.\"*", (long)-2788158832046291103L, (long)l), (Object)JsonSerializableImpl.b("t", (Object)c_0891532, (long)-2787883010446290318L, (long)l), (long)-2792059614708615357L, (long)l);
                            JsonSerializableImpl.b("\u00c7", (Object)c_0891535, (Object)JsonSerializableImpl.b("\u00c9", "buage{`p", (long)-2788602153744780246L, (long)l), (Object)JsonSerializableImpl.b("\u00c9", (Object)JsonSerializableImpl.b("t", (Object)c_0891532, (long)-2791667038860320348L, (long)l), (long)-2788715356315865039L, (long)l), (long)-2792059614708615357L, (long)l);
                            JsonSerializableImpl.b("\u00c7", (Object)c_0891534, (Object)JsonSerializableImpl.b("\u00c9", ").9 =&;*", (long)-2788158832046291103L, (long)l), (Object)JsonSerializableImpl.b("\u00c9", (boolean)JsonSerializableImpl.b("t", (Object)c_0891532, (long)-2791778108830414476L, (long)l), (long)-2792218126946245430L, (long)l), (long)-2791503276548680015L, (long)l);
                            JsonSerializableImpl.b("\u00c7", (Object)c_0891534, (Object)JsonSerializableImpl.b("\u00c9", "xsgf9ggwp", (long)-2788602153744780246L, (long)l), (Object)JsonSerializableImpl.b("\u00c7", (Object)JsonSerializableImpl.b("\u00fe", (long)-2787951060080045573L, (long)l), (Object)JsonSerializableImpl.b("t", (Object)c_0891532, (long)-2791812557830380435L, (long)l), (long)-2787734198507055985L, (long)l), (long)-2792059614708615357L, (long)l);
                            if (JsonSerializableImpl.b("\u00c9", (long)-2791697685117112664L, (long)l) != false) break block4;
                            if (callSite == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)JsonSerializableImpl.b("\u00c9", (Object)class_1512, (long)-2792091558612137313L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)JsonSerializableImpl.b("\u00c9", (Object)class_1513, (long)-2792091558612137313L, (long)l);
                    }
                }
                bl = true;
            }
            JsonSerializableImpl.b("\u00c9", (boolean)bl, (long)-2788020350880783576L, (long)l);
        }
        return c_089153;
    }

    public String w() {
        long l = a ^ 0x4E1FB3C60411L;
        long unused0 = 0x75E24A37C6ABC9D6L ^ l;
        return this.field473.substring("refresh_token:".length());
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x495C;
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
                throw new RuntimeException("org/rusherhack/client/impl/JsonSerializableImpl", exception);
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
            JsonSerializableImpl.c[n2] = JsonSerializableImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonSerializableImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/JsonSerializableImpl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 47;
            case 1 -> 38;
            case 2 -> 17;
            case 3 -> 13;
            case 4 -> 0;
            case 5 -> 40;
            case 6 -> 63;
            case 7 -> 45;
            case 8 -> 34;
            case 9 -> 61;
            case 10 -> 50;
            case 11 -> 37;
            case 12 -> 24;
            case 13 -> 49;
            case 14 -> 43;
            case 15 -> 54;
            case 16 -> 9;
            case 17 -> 28;
            case 18 -> 1;
            case 19 -> 10;
            case 20 -> 32;
            case 21 -> 18;
            case 22 -> 48;
            case 23 -> 2;
            case 24 -> 36;
            case 25 -> 57;
            case 26 -> 55;
            case 27 -> 41;
            case 28 -> 27;
            case 29 -> 44;
            case 30 -> 52;
            case 31 -> 7;
            case 32 -> 31;
            case 33 -> 51;
            case 34 -> 16;
            case 35 -> 8;
            case 36 -> 22;
            case 37 -> 35;
            case 38 -> 59;
            case 39 -> 19;
            case 40 -> 46;
            case 41 -> 26;
            case 42 -> 3;
            case 43 -> 14;
            case 44 -> 20;
            case 45 -> 30;
            case 46 -> 4;
            case 47 -> 12;
            case 48 -> 60;
            case 49 -> 33;
            case 50 -> 29;
            case 51 -> 15;
            case 52 -> 5;
            case 53 -> 21;
            case 54 -> 62;
            case 55 -> 56;
            case 56 -> 39;
            case 57 -> 6;
            case 58 -> 23;
            case 59 -> 42;
            case 60 -> 53;
            case 61 -> 11;
            case 62 -> 25;
            default -> 58;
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
        JsonSerializableImpl.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "]\u0002>BX\u0015A\u0018<\u001eB\u0001Q\u001bw\u000fF\tW\u001e-BC\rB\u001cw\u0410";
        objectArray[1] = "b.\u0011\\$\u0016|&\u000b\u0013N\u0002|*";
        objectArray[2] = "\u0017;Wk\"\u001e\u001c4F$_\u0006\u000f3Om";
        objectArray[3] = Boolean.TYPE;
        JsonSerializableImpl.f[3] = "java/lang/Boolean";
        objectArray[4] = "z|\u0004y\u001e\u001eff\u0006%\u0004\nveM4\u0003\u0019p \u00102\u0018\u001f|`\u0004y?\u000eaz\n9\u000b";
        objectArray[5] = "UK\nb`WIQ\b>zCYRC/~K_W\u0019b\u0258";
        objectArray[6] = "1* \u00120M:%1]\\N4'3\u0012p";
        objectArray[7] = "O\nY!a<D\u0005Hn\n(F\u000e_4&?K";
        objectArray[8] = "(#KO\u001cN49I\u0013\u0006Z$:\u0002\u0002\u0002R\"?XO\u000fK.\u007fJ\u0004\u000fO2#IO\rT*<M\u000f\n\u0015&#KO,W(2G3\u000b]\"#I\u000f\r^";
        objectArray[9] = "sIaJ_\u001b|Pc\u0005\"\u0006tX{N5\u000emMQD\u0003\u0002x\\";
        objectArray[10] = "\u000e\u0001f\u001bo\u0013\u0002\tgP&\u001b\u001e\u0001e\u001bB\u000f\u0002\u0000DWb\u0019\u000e\u001a";
        objectArray[11] = Void.TYPE;
        JsonSerializableImpl.f[11] = "java/lang/Void";
        objectArray[12] = "p\"$Nk.l8&\u0012q:|;m\u0003u2z>7Np6o<m\u000b";
        objectArray[13] = "Wo]O|'Ku_\u0013f3[v\u0014\u0002a ]3Y\u000ec?Ys^Oo _hW\u0004`&\u0016NN\u0013g<_^[\u0011z'Jx";
        objectArray[14] = "i)y~\u0001[e!x5HSy)z~,Ge(Q<\u0003Yo(`";
        objectArray[15] = Integer.TYPE;
        JsonSerializableImpl.f[15] = "java/lang/Integer";
        objectArray[16] = "b'8\nN\u001ei()E/\u0010b#-\u001f";
        objectArray[17] = "_q\u0000=\"\u001f\u0006o\n\f\u040de[qW1}\u001a\u0001%\th";
        objectArray[18] = "\u000eU:o*eWK0^\u0555\u001f\u0002A2<{'Y\u0000*n\u0012";
        objectArray[19] = ":\nkTAHaKs\u0006(\u001ff\rDMs\fq\u0010kY(IdH0QW\u00130\u0016i6";
        objectArray[20] = "H@\u000b}JV\u0017\u0010\bp2\u0013\u001fU\f}2R\u0019\u0016JwM\bMH\u0013\u0010\u000b\u0001\u0017\u0017\u0016sR\u001b\u001dIw";
        objectArray[21] = "u\u0003\u001b\u001as\nu\u001e\f\u0005\u0011\u0444N@\u0018M,P1\u001aL\u0013u7w\u0016NIvH-B\u0010\u0010\u0011";
        objectArray[22] = "\u001b\u0004R0\u0013\u0005\u001b\u0019E/qi GQgL__\u001d\u00059\u00158\u0019\u0011\u0007c\u0016GCEY:q";
        objectArray[23] = "jGU\u0013RM=W@A(\rW\u000eP\u0014\u0015F(T\u0004JL!nX\u0006\u0010O^4\fXI(";
        objectArray[24] = "[\u001c'\u0018\\\u007f\u0002\u0002-)\u0447\u0005X\u001c5D\u001c8\u0007L6I";
        objectArray[25] = "\u001dNg3ovDPm\u0002\u0198\f\u0019N0?0sC\u001anf";
        objectArray[26] = "h;-\u0003u\u001d3z5Q\u001cJ4<\u0002\u001a^^>&\f\u000b~H2<K^|Xg+/\u000bvO$@";
        objectArray[27] = "u^\u0013R\u0004**\u000e\u0010_|y,K\nV\u0000\u0017r[\u000e\u0007\u001dt+A\u0004Y|.$\bRX\u0003tpV\u000b?";
        objectArray[28] = "\u0007T\u001b,ggKK_3\u0000\u045e7\n\u0007*ff\r\t\u00150rV";
        objectArray[29] = "5f'\u0012/}\u007f4;\u0018\u0010 \u000467\u001b-k{lcEt\f=`a\u001fwsg4?F\u0010";
        objectArray[30] = "$i#^.yhvgAI\u0531\u00147?X/x.4-B;H";
        objectArray[31] = "p\u000b{8%\u000e<\u0014?'B\u011e@Ug>$\u000fzVu$0?p\u0006c.~Z*\rj0B";
        objectArray[32] = "\u0017!^\u0017\tCMu\u0000NnGS$\u001cV\u0014]H!gC\u001c^J$\r[PN\u0016N^EW\u0001I1\u0004\u0011\tX.";
        objectArray[33] = "lPy\rq\u00195Ns<\u04dbchUv\u0004(\u00001O|Z";
        objectArray[34] = "Cn\u000ec]x\u001ap\u0004R\u015b\u0002Da\u00004U8Gs\u001a ";
        objectArray[35] = "`,@}QL#(R0=\u03f4[*P [\u001fa)B:O/";
        objectArray[36] = ";\u0013c\u001ecb\u007f\u000b#\u001c[-n\u0013\"\u0017\u001c=\u0007M?\u001a=c=N-\u0000)S;\u0013c\u001ecb\u007f\u000b#\u001c[";
        objectArray[37] = "$YMy^o}GGH\u000f\u0015%GAp\u000bxwZ\u001duf)hT\u001b%\u000b{u\b\u001eH";
        objectArray[38] = "B4,VJ;\u0017>;\u0015!6\u00118\t\u0012F'\u0010.-\u0019!f\u0012ml\u000f^<F35h\u00180Di6\u0017Bd\u001a0QXH;\rh4\u0002C2\u0013T";
        objectArray[39] = "6h\u0013n\u001c4m)\u000b<um|Q\u000ek\u0013Kmq\u0018g\t\f=s\u0015jE6>a\u000f~u";
        objectArray[40] = "?%\u0017ohpj/\u0000,\u0003{m9jhl-=\"\u001528sdE[*evi}\u0000k}$\u0000";
        objectArray[41] = "\u0011\u000e72\u0011IKZikvRE\u0007as\u00166A\u0013lk\u001c\\Y_|7v";
        objectArray[42] = "\u0004$] \t\u0014_eEr`CX#r9*KR;V+\u0006,\u000f?[$P\u0016\f-A0`";
        objectArray[43] = "\u001f\u00189X\u0014iELg\u0001smZ\u001ez\u0019\bIG\u000b`eJy\u001fJg\u001a\u0010-A\u0013\u0000_\u0013v@G:\\\u0001lTw";
        objectArray[44] = "\u007fb+z\u0002\\&|!K\u0467&{b|v]Y!6\"/";
        objectArray[45] = "{#LIB8\"=Fx\u051aBw7D\u001a\u0013z,v\\Hzx&,DH@{46Px";
        Object[] objectArray2 = objectArray;
        objectArray[46] = "T&b\u0015t\u001c\u0001,uV\u001f\u0011\u0007*GQx\u0000\u0006<cZ\u001fA\u0004\u007f\"L`\u001bP!{+#\u001cW\"'\u001ag\u0004\u0017 \u001f\u001bv\u001c\u001bzzA}\u0015\u0005F";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = JsonSerializableImpl.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                JsonSerializableImpl.e[n] = clazz = Class.forName(f[n]);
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
        Field field = JsonSerializableImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = JsonSerializableImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = JsonSerializableImpl.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonSerializableImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonSerializableImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonSerializableImpl.a(clazz3, string2, clazz2)) != null) {
                    JsonSerializableImpl.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonSerializableImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonSerializableImpl.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonSerializableImpl.b(1127821361973153L, 0L);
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
        Method method = JsonSerializableImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = JsonSerializableImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = JsonSerializableImpl.a(l, l2);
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
                clazz3 = JsonSerializableImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonSerializableImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonSerializableImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonSerializableImpl.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonSerializableImpl.b(1127821361973153L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonSerializableImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonSerializableImpl.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonSerializableImpl.b(1127821361973153L, 0L);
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
            if (c == 't' || c == '\u00ec' || c == '\u00fe' || c == '\u00a5') {
                field = JsonSerializableImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = JsonSerializableImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = JsonSerializableImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/JsonSerializableImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(JsonSerializableImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonSerializableImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    private static <T> T get(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


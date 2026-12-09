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
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class JsonSerializableImpl2
implements JsonSerializable,
IBindable,
INamed {
    private final List<String> field62;
    private String string68;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public JsonSerializableImpl2() {
        long l = a ^ 0x6C486B7F873BL;
        long unused0 = 0x502B880D6F81971FL ^ l;
        this.string68 = "unnamed";
        JsonSerializableImpl2 c_17A0D4 = this;
        this.field62 = new ArrayList<String>();
    }

    @Override
    public String getBindReference() {
        long l = a ^ 0x3A94F4123736L;
        long unused0 = 0x691C612F5945ED84L ^ l;
        return "macro_" + this.string68;
    }

    public boolean field96(JsonElement object2) {
        boolean bl;
        block18: {
            block19: {
                Setting[] settingArray;
                long l;
                block16: {
                    block17: {
                        JsonSerializableImpl2 c_17A0D4;
                        JsonSerializableImpl2 c_17A0D42;
                        block14: {
                            block15: {
                                l = a ^ 0x33E0B630EA3EL;
                                settingArray = RusherhackImpl38.invoke138();
                                JsonSerializableImpl2 c_17A0D43 = c_17A0D42;
                                c_17A0D42 = object2;
                                object2 = c_17A0D43;
                                try {
                                    try {
                                        c_17A0D4 = c_17A0D42;
                                        if (settingArray == null) break block14;
                                        if (!c_17A0D4.isJsonObject()) {
                                        }
                                        break block15;
                                    }
                                    catch (class_151 class_1512) {
                                        throw JsonSerializableImpl2.a(class_1512);
                                    }
                                    return (5 >> 3) != 0;
                                }
                                catch (class_151 class_1513) {
                                    throw JsonSerializableImpl2.a(class_1513);
                                }
                            }
                            c_17A0D4 = c_17A0D42;
                        }
                        c_17A0D42 = c_17A0D4.getAsJsonObject();
                        try {
                            try {
                                long unused0 = 0x13EB288702D87BE1L ^ l;
                                bl = c_17A0D42.has(RenderImpl3.field201("6T5P"));
                                if (settingArray == null) break block16;
                                if (!bl) {
                                }
                                break block17;
                            }
                            catch (class_151 class_1514) {
                                throw JsonSerializableImpl2.a(class_1514);
                            }
                            return (3 ^ 3) != 0;
                        }
                        catch (class_151 class_1515) {
                            throw JsonSerializableImpl2.a(class_1515);
                        }
                    }
                    long unused1 = 0x55EDF86EFB98E139L ^ l;
                    object2.string68 = "name".getAsString();
                    long unused2 = 0x416C761CC57A5A00L ^ l;
                    bl = c_17A0D42.has(RenderImpl3.field201(";Z5X9[<F"));
                }
                try {
                    try {
                        if (settingArray == null) break block18;
                        if (!bl) break block19;
                    }
                    catch (class_151 class_1516) {
                        throw JsonSerializableImpl2.a(class_1516);
                    }
                    long unused3 = 0x43E70CB8C397E831L ^ l;
                    c_17A0D42.get("commands").getAsJsonArray().forEach(object -> {
                        l = a ^ 0x4A0C7A1BD435L;                        JsonSerializableImpl2 c_17A0D4 = c_17A0D42;
                        JsonSerializableImpl2 c_17A0D42 = object;
                        object = c_17A0D4;
                        object.field62.add(c_17A0D42.getAsString());
                    });
                }
                catch (class_151 class_1517) {
                    throw JsonSerializableImpl2.a(class_1517);
                }
            }
            bl = true;
        }
        return bl;
    }

    public List<String> method51() {
        long l = a ^ 0x217C78325C49L;
        return this.field62;
    }

    public int hashCode() {
        long l = a ^ 0x5AE1BED386E1L;
        return this.string68.hashCode();
    }

    @Override
    public String getName() {
        long l = a ^ 0x1658617642B7L;
        return this.string68;
    }

    public boolean equals(Object object) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x3A09F5FDA4E7L;
                Setting[] settingArray = RusherhackImpl38.invoke138();
                JsonSerializableImpl2 c_17A0D4 = object2;
                Object object2 = object;
                object = c_17A0D4;
                try {
                    try {
                        bl = object2 instanceof JsonSerializableImpl2;
                        if (settingArray == null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw JsonSerializableImpl2.a(class_1512);
                    }
                    return ((JsonSerializableImpl2)object2).string68.equals(((JsonSerializableImpl2)object).string68);
                }
                catch (class_151 class_1513) {
                    throw JsonSerializableImpl2.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public JsonElement invoke21() {
        JsonObject jsonObject;
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = a ^ 0x4F2EFA046DC1L;
                    JsonSerializableImpl2 c_17A0D4 = c_17A0D42;
                    JsonObject jsonObject2 = new JsonObject();
                    long unused0 = 0x244240463BA6E778L ^ l;
                    JsonSerializableImpl2.b("\u00db", (Object)jsonObject2, (Object)JsonSerializableImpl2.b("\u00dd", "6T5P", (long)-5595857463293890537L, (long)l), (Object)JsonSerializableImpl2.b("\u00d8", (Object)c_17A0D4, (long)-5596794581401051367L, (long)l), (long)-5597293487011629794L, (long)l);
                    CallSite callSite = JsonSerializableImpl2.b("\u00dd", (long)-5596934376282949286L, (long)l);
                    JsonSerializableImpl2 c_17A0D42 = new JsonArray();
                    CallSite callSite2 = JsonSerializableImpl2.b("\u00d8", (Object)c_17A0D4, (long)-5597878976306022425L, (long)l);
                    JsonSerializableImpl2 c_17A0D43 = c_17A0D42;
                    JsonSerializableImpl2.b("\u00dd", (Object)c_17A0D43, (long)-5595708796405241959L, (long)l);
                    JsonSerializableImpl2.b("\u00db", (Object)callSite2, arg_0 -> ((JsonArray)c_17A0D43).add(arg_0), (long)-5596661100896107378L, (long)l);
                    CallSite callSite3 = callSite;
                    try {
                        try {
                            JsonObject jsonObject3 = jsonObject2;
                            jsonObject = jsonObject3;
                            long unused1 = 0x7969FFE31A8F1033L ^ l;
                            JsonSerializableImpl2.b("\u00db", (Object)jsonObject3, (Object)JsonSerializableImpl2.b("\u00dd", "commands", (long)-5595917025800156024L, (long)l), (Object)c_17A0D42, (long)-5596560508356060369L, (long)l);
                            if (callSite3 != null) break block4;
                            if (JsonSerializableImpl2.b("\u00dd", (long)-5597001155642452471L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)JsonSerializableImpl2.b("\u00dd", (Object)class_1512, (long)-5595583516505621170L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)JsonSerializableImpl2.b("\u00dd", (Object)class_1513, (long)-5595583516505621170L, (long)l);
                    }
                }
                bl = true;
            }
            JsonSerializableImpl2.b("\u00dd", (boolean)bl, (long)-5596766110119440460L, (long)l);
        }
        return jsonObject;
    }

    @Override
    public void onKeybindEvent() {
        long l = a ^ 0x6DFD33338552L;
        JsonSerializableImpl2 c_17A0D4 = callSite;
        try {
            CallSite callSite = JsonSerializableImpl2.b("\u00db", (Object)JsonSerializableImpl2.b("\u00d8", (Object)c_17A0D4, (long)6540199078470426484L, (long)l), (long)6541057314819876926L, (long)l);
            while (JsonSerializableImpl2.b("\u00db", (Object)callSite, (long)6541414206205610883L, (long)l) != false) {
                String string = (String)((Object)JsonSerializableImpl2.b("\u00db", (Object)callSite, (long)6540742111220138848L, (long)l));
                JsonSerializableImpl2.b("\u00db", (Object)JsonSerializableImpl2.b("\u00db", (Object)JsonSerializableImpl2.b("u", (long)6540285646061809396L, (long)l), (long)6540591171239574326L, (long)l), (Object)string, (boolean)JsonSerializableImpl2.b("\u00db", (Object)((Boolean)((Object)JsonSerializableImpl2.b("\u00db", (Object)JsonSerializableImpl2.b("u", (long)6542524537288364673L, (long)l), (long)6540399493572177784L, (long)l))), (long)6541175007476337758L, (long)l), (long)6540690586047648331L, (long)l);
            }
        }
        catch (Exception exception) {
            long unused0 = 0x76E32E36004AC1BCL ^ l;
            Object[] objectArray = new Object[2];
            objectArray[2 & 5] = JsonSerializableImpl2.b("\u00d8", (Object)c_17A0D4, (long)6541216951081219978L, (long)l);
            objectArray[5 >> 2] = exception;
            JsonSerializableImpl2.b("u", (long)6541040667179871106L, (long)l).error(JsonSerializableImpl2.b("\u00dd", "<enc:3495b709>", (long)6540536842198046852L, (long)l), objectArray);
        }
    }

    public void field453(String object) {
        long l = a ^ 0x475862B3282DL;
        JsonSerializableImpl2 c_17A0D4 = object2;
        Object object2 = object;
        object = c_17A0D4;
        ((JsonSerializableImpl2)object).string68 = object2;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x52AB;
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
                throw new RuntimeException("org/rusherhack/client/impl/JsonSerializableImpl2", exception);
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
            JsonSerializableImpl2.c[n2] = JsonSerializableImpl2.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonSerializableImpl2.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/JsonSerializableImpl2" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 3;
            case 1 -> 18;
            case 2 -> 4;
            case 3 -> 36;
            case 4 -> 43;
            case 5 -> 35;
            case 6 -> 41;
            case 7 -> 40;
            case 8 -> 14;
            case 9 -> 8;
            case 10 -> 31;
            case 11 -> 62;
            case 12 -> 6;
            case 13 -> 25;
            case 14 -> 61;
            case 15 -> 39;
            case 16 -> 32;
            case 17 -> 37;
            case 18 -> 50;
            case 19 -> 28;
            case 20 -> 16;
            case 21 -> 54;
            case 22 -> 13;
            case 23 -> 47;
            case 24 -> 34;
            case 25 -> 21;
            case 26 -> 15;
            case 27 -> 10;
            case 28 -> 60;
            case 29 -> 56;
            case 30 -> 45;
            case 31 -> 46;
            case 32 -> 27;
            case 33 -> 0;
            case 34 -> 52;
            case 35 -> 63;
            case 36 -> 33;
            case 37 -> 38;
            case 38 -> 17;
            case 39 -> 9;
            case 40 -> 48;
            case 41 -> 55;
            case 42 -> 49;
            case 43 -> 23;
            case 44 -> 44;
            case 45 -> 5;
            case 46 -> 57;
            case 47 -> 22;
            case 48 -> 30;
            case 49 -> 2;
            case 50 -> 42;
            case 51 -> 59;
            case 52 -> 12;
            case 53 -> 20;
            case 54 -> 51;
            case 55 -> 7;
            case 56 -> 53;
            case 57 -> 29;
            case 58 -> 58;
            case 59 -> 11;
            case 60 -> 26;
            case 61 -> 19;
            case 62 -> 1;
            default -> 24;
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
        JsonSerializableImpl2.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u0006\"c\"P\u0016\u001a8a~J\u0002\n;*oM\u0011\f~wiV\u0017\u0000>c\"q\u0006\u001d$mbE";
        objectArray[1] = Boolean.TYPE;
        JsonSerializableImpl2.f[1] = "java/lang/Boolean";
        objectArray[2] = "\u0006ff\fe\u001e\u001a|dP\u007f\n\n\u007f/A{\u0002\fzu\f~\u0006\u0019x/\u01d9";
        objectArray[3] = "j\u0015e&Inj\u0015rzEap^rdEtw/ =\u0015";
        objectArray[4] = "/\u000f]]<G1\u0007G\u0012]P/\u000bHHa";
        objectArray[5] = "w\u000b#\\)\u0018|\u00042\u0013H\u0016w\u000f6I";
        objectArray[6] = "\fYc3I^\u0010CaoSJ\u0000@*~WB\u0006Ep3Z[\n\u0005qiRG\u0010\u0005Mi^F6_mqH";
        objectArray[7] = "co8]<`h`)\u0012Ax{g [";
        objectArray[8] = "#*0\u0011-#?02M77/3y\\3?)6#\u00116;<4y\u0396";
        objectArray[9] = "\u00126\u0010jxb;\u000f\fpz>!\u001b\u001cs1/&\b\u001a6l)=\u000e\u0016vxb\u001a\u001f\u000blv\".A";
        objectArray[10] = "}\u001c\u0013rd4a\u0006\u0011.~ q\u0005Z?z(w\u0000\u0000r\u007f,b\u0002Z.s/v\u000b\u0006r\u0537";
        objectArray[11] = "\u0017zXH'\u0010\u001brY\u0003n\u0018\u0007z[H\n\f\u001b{z\u0004*\u001a\u0017a";
        objectArray[12] = Void.TYPE;
        JsonSerializableImpl2.f[12] = "java/lang/Void";
        objectArray[13] = "2\u001b$\\YP>\u0013%\u0017\u0010X\"\u001b'\\tL>\u001a\f\u001e[R4\u001a=";
        objectArray[14] = "N=,\u0011awP56^\u0003kW(";
        objectArray[15] = "\u0012\u000bD\u0017Ik\f\u0003^X\u0001k\u0016\tF\u001f\bpV)]\u0018\u0014k\u0015\u000f@";
        objectArray[16] = Integer.TYPE;
        JsonSerializableImpl2.f[16] = "java/lang/Integer";
        objectArray[17] = "\\cc\u001fs~@yaCijPz*RnyV?h^flZ\u007fc\u001fHG\\v";
        objectArray[18] = "\u0012U-\u0015~*gu&\u001aoe\u0006{-\u0011k?r";
        objectArray[19] = "^R\u00051}PBH\u0007mgDRKL|cLTN\u00161fHALL\u04e0";
        objectArray[20] = "\"}\u000bLGQ>g\t\u0010]E.dB\u0001ZV(!\u001f\u0007AP$a\u000bLwK\"c\t\u0003[w({\u0018\u000b[C";
        objectArray[21] = "dU\"^|_xO \u0002fKhLk\u0013bCnI1^\u0451";
        objectArray[22] = "w\b:pK|k\u00128,Qh{\u0011s=U`}\u0014)pPdh\u0016s\u04a6";
        objectArray[23] = "o\u0002%kA\u0002q\n?$&\u0003`\u00112~\u0000\u0005";
        objectArray[24] = "w\u0012\u0000EpUk\b\u0002\u0019jA{\u000bI\bnI}\u000e\u0013EcPqN\u0002\u001dgNl\u0013I\u0002lT}\u0012\t\nn\u000e]\u0016\u0002\u0005vcw\r\n\nlD";
        objectArray[25] = "_[6M\u0019%CA4\u0011\u00031SB\u007f\u0000\u0004\"U\u0007=\f\f7YG6M'?WN4\u0011";
        objectArray[26] = "0\u0018]1\u001ab;\u0017L~va5\u0015N1Z";
        objectArray[27] = "{@dd>JwHe/wBk@gd\u0013VwAH8+Da";
        objectArray[28] = "\u0003[\u007f,\r\f@Itur\f:\u0003%!\u0010\u000fTY$)\re\u0000Ytr\u0018\u000bZX|or";
        objectArray[29] = "Z\u0013uWHuQ\u0018q\u0015uj\f\u00066O\u000f}'\u0018-h\bt\u0005\u007fpQ\bk\u0007\u00015I\u0005naD4S\u000ev\u001f\u0001,^\u000b\u0010";
        objectArray[30] = " rG$:\u0000n2\u001c~\\P|7ho\u0007Ck*G{\\\u0002}2[ylMv'@\u0014";
        objectArray[31] = "u\u0015\u0016;\u0016AvJ\u00046{\u045a\u0019\u001e\u0000qFF)\u0013WhD";
        objectArray[32] = "`7V\u0004.C10\u0019X^\u0014\\jEB$Ul%NW?8a;PA3\b.0EZ^";
        objectArray[33] = "S\u0006\u001d:\r3\r\u001dOBYb\u001e<M&KbbY[?Mi\u001c\u001cC2H\u000f";
        objectArray[34] = "K\fyfm/T\rk)\u0007\u00ba&\u001cntk0FO}h|N";
        objectArray[35] = "(K|L\u000bVdRiXy\u01d1\u0016\u0006bZ\u0003P&IiO\u0018=+WwY\u0014\rd\\bBy";
        objectArray[36] = "b|[o\u0015\u00113%\u001br%H`3^\u0017\u001eQp8Di[I}=\"";
        objectArray[37] = "k\bS\r\u0019\r8\u001bO\u001ag\u01d1\u0005L_\u0018\u001d\u00005\u0003T\r\u0006m<\u001a\u0002\u0007\u0018\u001fw\u0003^\u0010g\u0002`\u0003S\f\u001b\u0013a\u001b\fa";
        objectArray[38] = "tB*Un.7P!\f\u0011\u0103M\u0011)\u000f!!r_iT{G";
        objectArray[39] = "bF)\u0011a\u0007,\u0006rK\u0007W>\u0003\u0006ZEC4\u0019\bKeU8\u0003O\u001eb\\*\r2\u0010zJ3\u007f";
        objectArray[40] = "\u000feT\u00126)\u0010dF]\\\u0564b{Y\u0005,3\u0018f][%";
        objectArray[41] = "\\j3K`MRr%R\u0012Y\u000fcW\u000f~I\u0019bg@u\\\u0002\u000ff\u000bt\u0000\u00050(K/Zc?&Wo\r\r0o\u000e(0";
        objectArray[42] = "E{8Ht\u000fN+sP\u001f\u001eC,m_v\u0012z\"mOrt\u001d 8T`\u0006V9dC\u001f";
        objectArray[43] = "09\u0015\u000fhP!c\u0011CQ\u000f%?QX-\t#RD\u000e(\u0016im\u0015Wh\u000bY";
        objectArray[44] = ">tK\u0000\r\u001a`o\u0019x\u01d2&6{C\u001eIT}b\u001f\t6\u0016~u\u000fEX\u00197,Hx";
        objectArray[45] = "V/H;MG\u0015=Cb2\u02abop\u001e~HC_?\u0015kS";
        objectArray[46] = "-srrD\u001e|*2otA+7Mg\u0004]Bu`;\u0012^0>yg\u0005!";
        objectArray[47] = "@\u007fA~\u000b(Q%E22xNn2)Yv)~F/JrDv\u0002'L\u0016\u0019e\u001a=\u000fx\u0016,Cz2";
        objectArray[48] = "\u00102<H\u0005pN)n0\u053fL\u0018=4VA>S$hA>";
        objectArray[49] = "*`O!]C3&Ku9T;#\u001469\u0004- \t!\tK&5\u0012LU\u0000}9\u000f5W]?3s|H\\<d\u001ds\u0001\u0005{Y";
        objectArray[50] = "\\(S'x\u0011MrWkAFY/m\">RN%\u0013g&_KCTrpIJ1\u001fk,^5";
        objectArray[51] = "1g,\u001c\u001dT6+-\\p\u051b\f(2_\u0001_|v'X\u000bo";
        objectArray[52] = "a9gO\u001fmo!qVmy20[L\nh3&\u007fGm-2%y[]b90b6P|'&n\u0006\u001fw2=\u0003\u0006\u001cu#am\tU,d\\";
        objectArray[53] = "\u00190\u000b+\u0010;Z\"\u0000ro\u0160 c\bq_4\u001f-H*\u0005R\u00199\u0000q\u0010 R \\fo";
        objectArray[54] = "N}|v,V\u0000=',J\b\u0004\u0006a!,.\u0015&w-6iF/+ 5\u001b\r6w7J";
        objectArray[55] = "E\u0015\u0002JHpK\r\u0014S:b\u0017\ff\u000eVt\u0000\u001dVA]a\u001bpW\n\\=\u001cO\u0019J\u0007gz";
        objectArray[56] = "=\u0003N\b(=r\b[\u0013E`y\u0012^\u0016>\r;\u0010J\t#s~\bG\fE4k^Q\r7\u007fr\u0002Fr";
        objectArray[57] = "P~i=D*\u001e>2g\"z\f;Fv`n\u0006!FwX|\u0010Gnt\u001f(\u0006\"w}B{a";
        objectArray[58] = "kP\"\u0005nNeH4\u001c\u001cS=NFApJ.Xv\u000e{_55\u007f\u0017-U+G4\u000eqBT";
        objectArray[59] = "\u0003\u0004\bi=\r\u001a\rU:Z\u0006\u0005\u0007x=1\bb\u0017\f;\"\f\u000f\u001fH3$hR\fP)g\u0006]E\tnZ";
        objectArray[60] = "v\u0019k\u0001tQ5\u000b`X\u000b\u0130O\u0012:\u00035\u0001q\u0003`\u0007y";
        objectArray[61] = "\u007f\u0001\u0002$\u0004\"0\n\u0017?ir+\u0016\u001b\u0015\u000e~/m\u00112\u0017/9\u0011\u001a<\u0014hB";
        Object[] objectArray2 = objectArray;
        objectArray[62] = "`\tZ\u0004%~\u007f\bHKO\u03d7\r\u001aJ\u0018=ul\u0005K\nr";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = JsonSerializableImpl2.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                JsonSerializableImpl2.e[n] = clazz = Class.forName(f[n]);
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
        Field field = JsonSerializableImpl2.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = JsonSerializableImpl2.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = JsonSerializableImpl2.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonSerializableImpl2.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonSerializableImpl2.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonSerializableImpl2.a(clazz3, string2, clazz2)) != null) {
                    JsonSerializableImpl2.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonSerializableImpl2.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonSerializableImpl2.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonSerializableImpl2.b(397368706140931L, 0L);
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
        Method method = JsonSerializableImpl2.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = JsonSerializableImpl2.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = JsonSerializableImpl2.a(l, l2);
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
                clazz3 = JsonSerializableImpl2.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonSerializableImpl2.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonSerializableImpl2.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonSerializableImpl2.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonSerializableImpl2.b(397368706140931L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonSerializableImpl2.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonSerializableImpl2.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonSerializableImpl2.b(397368706140931L, 0L);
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
            if (c == '\u00d8' || c == '\u00e7' || c == 'u' || c == 'N') {
                field = JsonSerializableImpl2.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = JsonSerializableImpl2.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = JsonSerializableImpl2.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/JsonSerializableImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(JsonSerializableImpl2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonSerializableImpl2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


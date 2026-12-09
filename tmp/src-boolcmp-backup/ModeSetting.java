/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 */
package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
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
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.local.LocalAccess;

public final class ModeSetting<T extends INamed>
extends OptionSetting<T> {
    private static final long a = RusherhackImpl47.a(-1057701378175634160L, -449111205330023408L, MethodHandles.lookup().lookupClass()).a(54717793867989L);
    private static final String[] c;
    private static final String[] h;
    private static final Map i;
    private static final Object[] l;
    private static final String[] m;

    @Override
    public boolean deserializeValue(JsonElement object) {
        long l;
        block13: {
            Object object2;
            block11: {
                l = a ^ 0x168F6E6AF122L;
                CallSite callSite = ModeSetting.d("\u00f1", (long)2386945269523119772L, (long)l);
                ModeSetting modeSetting = modeSetting2;
                ModeSetting modeSetting2 = object;
                object = modeSetting;
                try {
                    block12: {
                        try {
                            try {
                                try {
                                    object2 = ModeSetting.d("\u00e4", (Object)modeSetting2, (long)2390887352280418835L, (long)l);
                                    if (callSite == null) break block11;
                                    if (object2 == false) break block12;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)ModeSetting.d("\u00f1", (Object)class_1512, (long)2386985752127308964L, (long)l);
                                }
                                object2 = ModeSetting.d("\u00e4", (Object)ModeSetting.d("\u00e4", (Object)modeSetting2, (long)2390941748067040281L, (long)l), (long)2390998541539965208L, (long)l);
                                if (callSite == null) break block11;
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)ModeSetting.d("\u00f1", (Object)class_1513, (long)2386985752127308964L, (long)l);
                            }
                            if (object2 != false) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw (Throwable)ModeSetting.d("\u00f1", (Object)class_1514, (long)2386985752127308964L, (long)l);
                        }
                    }
                    object2 = false;
                }
                catch (class_151 class_1515) {
                    throw (Throwable)ModeSetting.d("\u00f1", (Object)class_1515, (long)2386985752127308964L, (long)l);
                }
            }
            return (boolean)object2;
        }
        try {
            if (ModeSetting.d("\u00e4", (Object)object, (Object)ModeSetting.d("\u00e4", (Object)modeSetting2, (long)2390319890409699444L, (long)l), (boolean)((3 >> 1)) != 0, (long)2391397953205096286L, (long)l) != null) {
                return (4 ^ 5) != 0;
            }
        }
        catch (class_151 class_1516) {
            throw (Throwable)ModeSetting.d("\u00f1", (Object)class_1516, (long)2386985752127308964L, (long)l);
        }
        return false;
    }

    @Override
    public String getDisplayValue() {
        INamed iNamed;
        block4: {
            block5: {
                long l = a ^ 0x153EA9698CE8L;
                String string = ColorSetting.invoke66();
                ModeSetting modeSetting = iNamed2;
                INamed iNamed2 = (INamed)modeSetting.getValue();
                iNamed = iNamed2;
                try {
                    try {
                        if (string == null) break block4;
                        if (iNamed != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ModeSetting.c(class_1512);
                    }
                    long unused0 = 0x43D6C4CF29C13A6EL ^ l;
                    return RenderImpl4.invoke117("<enc:591e27f1>");
                }
                catch (class_151 class_1513) {
                    throw ModeSetting.c(class_1513);
                }
            }
            iNamed = iNamed2;
        }
        return iNamed.getDisplayName();
    }

    @Override
    public ModeSetting<T> setVisibility(BooleanSupplier object) {
        ModeSetting modeSetting = object2;
        Object object2 = object;
        object = modeSetting;
        return (ModeSetting)super.setVisibility((BooleanSupplier)object2);
    }

    @Override
    public ModeSetting<T> setHidden(boolean bl) {
        boolean bl2 = bl;
        ModeSetting modeSetting = this;
        return (ModeSetting)super.setHidden(bl2);
    }

    public ModeSetting(String string, T t, T ... TArray) {
        super(string, t, TArray3);
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
    }

    /*
     * Exception decompiling
     */
    @Override
    public T parseValue(String var1_1, boolean var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[UNCONDITIONALDOLOOP]], but top level block is 13[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public ModeSetting<T> setDescription(String object) {
        ModeSetting modeSetting = object2;
        Object object2 = object;
        object = modeSetting;
        return (ModeSetting)super.setDescription((String)object2);
    }

    public ModeSetting(String string, String string2, T t, T ... TArray) {
        super(string, string2, t, TArray3);
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
    }

    @Override
    public JsonElement serializeValue() {
        String string;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        long l = a ^ 0x35CE9220DF5DL;
        ModeSetting modeSetting = iNamed;
        INamed iNamed = (INamed)modeSetting.getValue();
        try {
            JsonPrimitive jsonPrimitive3;
            jsonPrimitive2 = jsonPrimitive3;
            jsonPrimitive = jsonPrimitive3;
            if (iNamed == null) {
                long unused0 = 0x30C6C7BAFBA11A3BL ^ l;
                string = "null";
            }
        }
        catch (class_151 class_1512) {
            throw ModeSetting.c(class_1512);
        }
        string = iNamed.getName();
        jsonPrimitive2(string);
        return jsonPrimitive;
    }

    @Override
    public ModeSetting<T> setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        ModeSetting modeSetting = this;
        return (ModeSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public ModeSetting<T> onChange(Runnable object) {
        ModeSetting modeSetting = object2;
        Object object2 = object;
        object = modeSetting;
        return (ModeSetting)super.onChange((Runnable)object2);
    }

    @Override
    public ModeSetting<T> onChange(Consumer<T> object) {
        ModeSetting modeSetting = object2;
        Object object2 = object;
        object = modeSetting;
        return (ModeSetting)super.onChange((Consumer)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        l = new Object[45];
        m = new String[45];
        ModeSetting.c();
        i = new HashMap(13);
        long l = a ^ 0x5472DAE0E003L;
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
        String string = "\u00be\u0097K\u000e\u009bY\u0099\u0000O}\r\u0015m\u009e=t\u0010R\u00afsy\u00c8%\u009a\"\u00df\u00b9\u00e2\u0092LE\u0081p";
        int n2 = "\u00be\u0097K\u000e\u009bY\u0099\u0000O}\r\u0015m\u009e=t\u0010R\u00afsy\u00c8%\u009a\"\u00df\u00b9\u00e2\u0092LE\u0081p".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ModeSetting.b(byArray3).intern();
            if ((n4 += n3) >= n2) {
                c = stringArray;
                h = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static class_151 c(class_151 class_1512) {
        return class_1512;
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5A49;
        if (h[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/setting/ModeSetting", exception);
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
            ModeSetting.h[n2] = ModeSetting.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModeSetting.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ModeSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = ModeSetting.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 50;
            case 2 -> 5;
            case 3 -> 30;
            case 4 -> 31;
            case 5 -> 1;
            case 6 -> 3;
            case 7 -> 55;
            case 8 -> 22;
            case 9 -> 19;
            case 10 -> 47;
            case 11 -> 12;
            case 12 -> 7;
            case 13 -> 39;
            case 14 -> 49;
            case 15 -> 16;
            case 16 -> 24;
            case 17 -> 17;
            case 18 -> 36;
            case 19 -> 40;
            case 20 -> 57;
            case 21 -> 45;
            case 22 -> 0;
            case 23 -> 52;
            case 24 -> 9;
            case 25 -> 51;
            case 26 -> 13;
            case 27 -> 20;
            case 28 -> 27;
            case 29 -> 28;
            case 30 -> 54;
            case 31 -> 38;
            case 32 -> 44;
            case 33 -> 2;
            case 34 -> 14;
            case 35 -> 23;
            case 36 -> 63;
            case 37 -> 62;
            case 38 -> 4;
            case 39 -> 35;
            case 40 -> 32;
            case 41 -> 61;
            case 42 -> 15;
            case 43 -> 42;
            case 44 -> 25;
            case 45 -> 8;
            case 46 -> 34;
            case 47 -> 21;
            case 48 -> 56;
            case 49 -> 46;
            case 50 -> 43;
            case 51 -> 33;
            case 52 -> 41;
            case 53 -> 60;
            case 54 -> 18;
            case 55 -> 59;
            case 56 -> 6;
            case 57 -> 26;
            case 58 -> 11;
            case 59 -> 10;
            case 60 -> 53;
            case 61 -> 58;
            case 62 -> 29;
            default -> 37;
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
        ModeSetting.m[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = l;
        l[0] = "Qn\u0002Z\u0012[Mt\u0000\u0006\bO]wK\u0017\fG[r\u0011Z\u0001^W2\u0016\u0011\u0014ZWr\u0002Z-AZy6\u0011\u0014ZWr\u0002";
        objectArray[1] = "2%\u000b$Xq9*\u001ak%i*-\u0013\"";
        objectArray[2] = Boolean.TYPE;
        ModeSetting.m[2] = "java/lang/Boolean";
        objectArray[3] = "\u0016{6\u0019$M\na4E>Y\u001ab\u007fT9J\u001c'8Y\"]\u000bo0T3KW@\u001fV;]\u001d";
        objectArray[4] = "\u0003I\r!\u0014k\u001dA\u0017n\\k\u0007K\u000f)UpGk\u0014.Ik\u0004M\t";
        objectArray[5] = "\u001e6U;b\u0017\u0002,Wgx\u0003\u0012/\u001cv|\u000b\u0014*F;q\u0012\u0018j@p~\u0006\u00146\u001cGu\f\u0015!@V\u007f\f\u0005!Ja";
        objectArray[6] = "\u0010\u0010Wc!\u0001\u0010\u0010@?-\u000e\n[@!-\u001b\r*\u0012x}";
        objectArray[7] = "#_I%\u001c\u0018?EKy\u0006\f/F\u0000h\u0001\u001f)\u0003]n\u001a\u0019%CI%=\b8YGe\t";
        objectArray[8] = "f\u001a\u0014=,Fm\u0015\u0005rMHf\u001e\u0001(";
        objectArray[9] = "\u000fod.~\u0010\u0004`ua\u0002\t\u000b`s-<\u0019";
        objectArray[10] = "\u0017w9yA.\t\u007f#6\t.\u0013u;q\u00005ST w\u0003>\u001cx\u001cm\u001f+\u0011\u007f*j";
        objectArray[11] = "bVd\u0000\u0000&n^eKI.rVg\u0000-:nWLB\u0002$dW}";
        objectArray[12] = "9\no\u001b5Z%\u0010mG/N5\u0013&V+F3\u0016|\u001b&_?V{P3[?\u0016o\u001b\u0004@:\u0017zf\"[\"\u0011fR";
        objectArray[13] = "6\n&L\fP:\u0002'\u0007EX&\n%L!L:\u000b\u001b\u0010\u0002R<\u0011\"\u0014\u000e";
        objectArray[14] = "F\u0000#u\t\bZ\u001a!)\u0013\u001cJ\u0019j8\u0017\u0014L\u001c0u\u0012\u0010Y\u001ej)\u001e\u0013M\u00176u\u0162";
        objectArray[15] = "W\u0015T\u001d\u0003@I\u001dNRlGO\u0015[0DFI";
        objectArray[16] = "M\b:;GdS\u0000 t eB\u001b-.\u0006c";
        objectArray[17] = Void.TYPE;
        ModeSetting.m[17] = "java/lang/Void";
        objectArray[18] = "29I\u00005nG\u0019B\u000f$!:\u0001Q\b-hR";
        objectArray[19] = "a8\u0005+S\u0006}\"\u0007wI\u0012m!LfN\u0001kd\u0011`U\u0007g$\u0005+n\u0003z#\rkr\u0016z>\u000bkF";
        objectArray[20] = ":\u001b\u0015L8\u0014j\u0015\u0014\u0002\tKh\u0016,FRX\u007f\u000b\u0003R\tZh\u0001\u0004\u00057^o\u0013e";
        objectArray[21] = "\u0006\u0015crnjSAo|\u0010\u04b0o\u0001\u007f(qmQ\u0005x:\u0010+\u0002\u0014s{./\u0005\u0006\u0012";
        objectArray[22] = "\r$.C\bLK -\u001a1Y69xOPM\b=\u007f]1\u000b[,t\u001c\u000f\u000f\\>\u0015";
        objectArray[23] = "_! O\u001d\u000e\f!&\u0015e\u0005\b$\b\u0014\u001e\u0012\u0001153\f\u000f\bX:\u0018\u000e\u000b]f>\u001f\u001cj";
        objectArray[24] = "k\u007f\bH#z20\u0010K\u001e%;>3\u001az7;BSM\"'o~\u001cNe0V";
        objectArray[25] = "m{?6M)i|-W\u0018nn\u007f0,4xuq.:>~h{T)\u0018|r.j-\u001fn\u0013/01J|a)(jE\u0017";
        objectArray[26] = "&H\u000f:f\n6\u0015\u0004\u007f\u0014\u0011!\u0005\n@*Ip\u0018O|eJ7\u000fv";
        objectArray[27] = "\u0018\u001e'uZAG@>\u000fPZ\u0000\u00077QAW\u0007\u0011ZqEX\u001bDduBJzE>i\u0017X\bC&2\u00183@\u0005>5PW\u0013\u00058o(";
        objectArray[28] = "?OFg\u001d0oAG),a{|MqJXz_SwPa~S6/Hf?UD)P=0>";
        objectArray[29] = "\u0005DQ%&-UJPk\u0017rWIh/Uf]Sy.vx[I@*z\u001d\u000b\u000bN)vpWT\u0010o\u0017";
        objectArray[30] = "%tO\u001eoby+\u0011X\u000eno\u0011\\\u0019oi{J\u0019\u0007h0\u007f8\u001f\u001f3?\u0014";
        objectArray[31] = "8\u0000L>k\u0013g^UDb\f&\"P(u\f<b\b \u007f^1\u0010\u000e8$QZ\u0000S9c\u0013(_\r \u0019";
        objectArray[32] = "oH\u001b/n\"{I\u001bf\u000b|{L\u00151m`\u0003ZMlw%`@D7b";
        objectArray[33] = "C*DP\f{SwO\u0015~f@l{G\u000ez).YLAm[(A\u0017N\u0006";
        objectArray[34] = "J\u000be\"y\u0017\u0015U|Xp\bT2x?v\u0001D2u\"j\fL\bj5\u000b\\L\u000f'3yZTT(Xi\u0007U\u0013j*6YLi";
        objectArray[35] = "S\u001abe\u0011~I\u00139p/|EN\"pSzC#2$VgK^\"y]\"9";
        objectArray[36] = "Zy\u0017\u001d8jQq\u0019\r\u0005\u0299jm\u0017\u0018d3Ti\u0010\n\u0005";
        objectArray[37] = "kK`\u007f8~4\u0015y\u0005!\f5Scc6v4YvlJ0sW{y01yBt\u0005";
        objectArray[38] = "xa&y\u007f\u0012!.>zBY( \u001d+&_(\\}|~O|`2\u007f9XE6=y&\u001a~><,!\"";
        objectArray[39] = "0lk\tn{o2rs{o\u0019n\u007f\u0015sdR5.\r bc~o\u0011~\t0lk\tn{o2rs";
        objectArray[40] = "(9\"yn'{9$#\u0016,\u007f<\u0000*s.\u0012>+(w{,:,:\u0016";
        objectArray[41] = "q}X*OQ.#APFNoAD+\\Ir{D,L#,q\u001f<M^,tH<=Aqb_\"O\u001e/{%";
        objectArray[42] = "\n\\.\u001eB3U\u00027dK,\u0014r>\u001f[;\tF/\u0005W'h@>\u000fQyVD9\u001d0#\nC)\u0016B|TZS";
        objectArray[43] = "\u0001,'PP\u0005R,!\n(\u000eV)\n\u000eI\b@88jC\u001f[;}ZW\u0011\u000b.C";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "\u0005\u0016Rbx\tZHK\u0018m\u001d,\u0014F~e\u0016gJA#o\u0003YMMef{\u0005\u0016Rbx\tZHK\u0018";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ModeSetting.i(l, l2);
            object = ModeSetting.l[n];
            try {
                if (!(object instanceof String)) break block2;
                ModeSetting.l[n] = clazz = Class.forName(m[n]);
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
        Field field = ModeSetting.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ModeSetting.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ModeSetting.i(l, l2);
        Object object = ModeSetting.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = ModeSetting.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModeSetting.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModeSetting.e(clazz3, string2, clazz2)) != null) {
                    ModeSetting.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModeSetting.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModeSetting.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModeSetting.j(626630399842779L, 0L);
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
        Method method = ModeSetting.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ModeSetting.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ModeSetting.i(l, l2);
        Object object = ModeSetting.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = ModeSetting.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModeSetting.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModeSetting.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModeSetting.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModeSetting.j(626630399842779L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModeSetting.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModeSetting.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModeSetting.j(626630399842779L, 0L);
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
            if (c == '\u00f6' || c == '\u00d8' || c == 'g' || c == '\u00f0') {
                field = ModeSetting.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ModeSetting.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ModeSetting.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ModeSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ModeSetting.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModeSetting.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Config;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.local.LocalAccess;

public final class FeatureCommand$2
extends FeatureCommand {
    private static final long c;
    private static final String[] d;
    private static final String[] j;
    private static final Map k;
    private static final Object[] l;
    private static final String[] m;

    @CommandExecutor(subCommand={"load", "set"})
    @CommandExecutor$Argument(value={"profile name"})
    private String field443(String object) {
        long l = c ^ 0x489EB112A10BL;
        FeatureCommand$2 c_63D051 = object2;
        Object object2 = object;
        object = c_63D051;
        long unused0 = 0x3E09D2CA76521DFCL ^ l;
        object2 = FeatureCommand$2.c("u", (Object)object2, (Object)FeatureCommand$2.c("P", ".json", (long)908684073817654575L, (long)l), (Object)"", (long)905897365396986374L, (long)l);
        CallSite callSite = FeatureCommand$2.c("P", (long)906235512659362335L, (long)l);
        CallSite callSite2 = FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("\u00c0", (long)909218605199809337L, (long)l), (long)909644185132581862L, (long)l), (long)906178473943386693L, (long)l), (long)905961963508787115L, (long)l);
        while (FeatureCommand$2.c("u", (Object)callSite2, (long)908920197668221184L, (long)l) != false) {
            long unused1 = 0x291B95C6C0C04D1CL ^ l;
            CallSite callSite3 = FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("u", (Object)((File)((Object)FeatureCommand$2.c("u", (Object)callSite2, (long)906344743159391803L, (long)l))), (long)905297815436391451L, (long)l), (Object)FeatureCommand$2.c("P", "l[1^,", (long)908668501591328171L, (long)l), (Object)"", (long)905897365396986374L, (long)l);
            while (FeatureCommand$2.c("u", (Object)callSite3, (Object)object2, (long)905470887575983876L, (long)l) != false) {
                CallSite callSite4;
                FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("\u00c0", (long)909218605199809337L, (long)l), (long)909644185132581862L, (long)l), (Object)callSite4, (boolean)((3 >> 1)) != 0, (long)908822120269156315L, (long)l);
                long unused2 = 0x44C40AD30C1C2911L ^ l;
                Object[] objectArray = new Object[3 >> 1];
                objectArray[3 & 4] = callSite4;
                callSite3 = FeatureCommand$2.c("P", (Object)FeatureCommand$2.c("P", "<enc:2213c8fe>", (long)908684073817654575L, (long)l), (Object)objectArray, (long)909669888039746702L, (long)l);
                if (callSite == null) continue;
                return callSite3;
            }
        }
        long unused3 = 0x52DBF98BA609AF22L ^ l;
        Object[] objectArray = new Object[3 >> 1];
        objectArray[5 >> 3] = object2;
        return FeatureCommand$2.c("P", (Object)FeatureCommand$2.c("P", "Module profile %s not found", (long)908668501591328171L, (long)l), (Object)objectArray, (long)909669888039746702L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor(subCommand={"list"})
    private String method56() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @CommandExecutor(subCommand={"delete"})
    @CommandExecutor$Argument(value={"profile name"})
    private String field618(String var1_1) {
        block8: {
            block7: {
                block6: {
                    var2_2 = FeatureCommand$2.c ^ 126605794966645L;
                    var4_3 = Rusherhack$6.invoke63();
                    v0 = this;
                    var1_1 = v0;
                    v1 = this = this.replace(".json", "");
                    try {
                        try {
                            if (var4_3 == null) break block6;
                            if (!v1.equalsIgnoreCase(RusherhackImpl49.field381.invoke26().field452())) break block7;
                        }
                        catch (class_151 v2) {
                            throw FeatureCommand$2.d(v2);
                        }
                        v1 = "This module profile is currently loaded!";
                    }
                    catch (class_151 v3) {
                        throw FeatureCommand$2.d(v3);
                    }
                }
                return v1;
            }
            var5_4 = RusherhackImpl49.field381.invoke26().field37().iterator();
            block4: while (true) {
lbl51:
                // 2 sources

                if (!var5_4.hasNext()) break block8;
                var6_5 = var5_4.next();
                v4 = var6_5.getName().replace(".json", "");
                do {
                    block9: {
                        v5 = v4.equalsIgnoreCase((String)this);
                        if (var4_3 == null) break block9;
                        if (!v5) {}
                        v5 = var6_5.delete();
                    }
                    if (!v5) continue block4;
                    v6 = new Object[2 ^ 3];
                    v6[3 ^ 3] = var7_6;
                    v4 = FeatureCommand$2.c("P", "Deleted module profile %s", (Object)v6, (long)-3323110847004827152L, (long)var2_2);
                } while (var4_3 == null);
                break;
            }
            return v4;
        }
        v7 = new Object[5 >> 2];
        v7[2 & 5] = this;
        return FeatureCommand$2.c("P", "Module profile %s not found", (Object)v7, (long)-3323110847004827152L, (long)var2_2);
    }

    @CommandExecutor(subCommand={"save"})
    public String field234() {
        long l = c ^ 0x527388F9EB20L;
        RusherhackImpl49.field381.invoke69().save();
        long unused0 = 0x2E9F3564724354CDL ^ l;
        return "Saved configs";
    }

    public FeatureCommand$2(Config module_A8B988, IFeatureConfigurable iFeature) {
        super((IFeatureConfigurable)iFeature2);
        FeatureCommand$2 c_63D051 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = c_63D051;
    }

    @CommandExecutor
    public String string112() {
        long l = c ^ 0x5FC40069DCF1L;
        long unused0 = 0x5281179E647ADA48L ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[5 >> 3] = RusherhackImpl49.field381.invoke26().field452();
        return FeatureCommand$2.c("P", "Current module profile: %s", (Object)objectArray, (long)8171179726904295796L, (long)l);
    }

    @CommandExecutor(subCommand={"reload"})
    public String method31() {
        long l = c ^ 0x306FD8D0BF4FL;
        RusherhackImpl49.field381.invoke69().load();
        long unused0 = 0x34F58ACF70D6683DL ^ l;
        return "Reloaded configs";
    }

    @Override
    public boolean isHidden() {
        return (5 >> 3) != 0;
    }

    @CommandExecutor(subCommand={"create"})
    @CommandExecutor$Argument(value={"profile name"})
    private String field415(String object) {
        long l = c ^ 0x78360198B277L;
        FeatureCommand$2 c_63D051 = object2;
        Object object2 = object;
        object = c_63D051;
        long unused0 = 0x3E09E262C6D80E80L ^ l;
        object2 = FeatureCommand$2.c("u", (Object)object2, (Object)FeatureCommand$2.c("P", ".json", (long)2296972086997866067L, (long)l), (Object)"", (long)2300869308705212794L, (long)l);
        CallSite callSite = FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("\u00c0", (long)2297400038245419077L, (long)l), (long)2297825618162208922L, (long)l), (long)2301150490786421049L, (long)l), (long)2300969096004433111L, (long)l);
        CallSite callSite2 = FeatureCommand$2.c("P", (long)2301243533139235171L, (long)l);
        while (FeatureCommand$2.c("u", (Object)callSite, (long)2297137841047282300L, (long)l) != false) {
            long unused1 = 0x778F55E722B4D1AFL ^ l;
            CallSite callSite3 = FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("u", (Object)((File)((Object)FeatureCommand$2.c("u", (Object)callSite, (long)2301281227216581959L, (long)l))), (long)2300340201040373607L, (long)l), (Object)FeatureCommand$2.c("P", "l[1^,", (long)2296850759254939351L, (long)l), (Object)"", (long)2300869308705212794L, (long)l);
            while (FeatureCommand$2.c("u", (Object)callSite3, (Object)object2, (long)2300442556542387320L, (long)l) != false) {
                CallSite callSite4;
                long unused2 = 0x7E5387C23B0A0B30L ^ l;
                Object[] objectArray = new Object[4 ^ 5];
                objectArray[2 & 5] = callSite4;
                callSite3 = FeatureCommand$2.c("P", (Object)FeatureCommand$2.c("P", "Module profile %s already exists", (long)2296972086997866067L, (long)l), (Object)objectArray, (long)2297956595565359090L, (long)l);
                if (callSite2 == null) continue;
                return callSite3;
            }
        }
        FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("u", (Object)FeatureCommand$2.c("\u00c0", (long)2297400038245419077L, (long)l), (long)2297825618162208922L, (long)l), (Object)object2, (3 & 5) != 0, (long)2297108830462614695L, (long)l);
        long unused3 = 0x4A69287920695897L ^ l;
        Object[] objectArray = new Object[4 ^ 5];
        objectArray[3 ^ 3] = object2;
        return FeatureCommand$2.c("P", (Object)FeatureCommand$2.c("P", "<enc:26c67726>", (long)2296850759254939351L, (long)l), (Object)objectArray, (long)2297956595565359090L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 d(class_151 class_1512) {
        return class_1512;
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3A50;
        if (j[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/FeatureCommand$2", exception);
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
            FeatureCommand$2.j[n2] = FeatureCommand$2.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return j[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FeatureCommand$2.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/FeatureCommand$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int u(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = FeatureCommand$2.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 16;
            case 1 -> 39;
            case 2 -> 14;
            case 3 -> 41;
            case 4 -> 8;
            case 5 -> 38;
            case 6 -> 40;
            case 7 -> 45;
            case 8 -> 13;
            case 9 -> 44;
            case 10 -> 15;
            case 11 -> 28;
            case 12 -> 62;
            case 13 -> 9;
            case 14 -> 0;
            case 15 -> 54;
            case 16 -> 42;
            case 17 -> 55;
            case 18 -> 43;
            case 19 -> 24;
            case 20 -> 22;
            case 21 -> 48;
            case 22 -> 52;
            case 23 -> 12;
            case 24 -> 30;
            case 25 -> 61;
            case 26 -> 21;
            case 27 -> 34;
            case 28 -> 11;
            case 29 -> 50;
            case 30 -> 19;
            case 31 -> 29;
            case 32 -> 23;
            case 33 -> 26;
            case 34 -> 6;
            case 35 -> 2;
            case 36 -> 20;
            case 37 -> 27;
            case 38 -> 63;
            case 39 -> 53;
            case 40 -> 1;
            case 41 -> 33;
            case 42 -> 36;
            case 43 -> 60;
            case 44 -> 3;
            case 45 -> 18;
            case 46 -> 4;
            case 47 -> 59;
            case 48 -> 58;
            case 49 -> 10;
            case 50 -> 17;
            case 51 -> 57;
            case 52 -> 49;
            case 53 -> 56;
            case 54 -> 51;
            case 55 -> 5;
            case 56 -> 25;
            case 57 -> 32;
            case 58 -> 7;
            case 59 -> 47;
            case 60 -> 35;
            case 61 -> 37;
            case 62 -> 46;
            default -> 31;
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
        FeatureCommand$2.m[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = l;
        l[0] = "\u001cA?ExY\u0000[=\u0019bM\u0010Xv\be^\u0016\u001d9\u0005cA\u0012G1\u0004d\u00022]1\u0006kX\u001a\\6";
        objectArray[1] = "C{5%zCHt$j\u0007[[s-#";
        objectArray[2] = "a\u00176pW\u001c}\r4,M\bm\u000e\u007f=I\u0000k\u000b%p\u047a";
        objectArray[3] = "9\r\u0011l.=%\u0017\u001304)5\u0014X!0!3\u0011\u0002l5%&\u0013X\u00b9";
        objectArray[4] = Void.TYPE;
        FeatureCommand$2.m[4] = "java/lang/Void";
        objectArray[5] = "\u0000HWl6\u001f\u0005\u0007gdt\u0013";
        objectArray[6] = Boolean.TYPE;
        FeatureCommand$2.m[6] = "java/lang/Boolean";
        objectArray[7] = "&\u0002\n\u0006I9:\u0018\bZS-*\u001bCKW%,\u001e\u0019\u0006R!9\u001cC\u0132";
        objectArray[8] = "6SuKI\u00046Sb\u0017E\u000b,\u0018b\tE\u001e+i0P\u0015";
        objectArray[9] = "$;C(0\u00118!At*\u0005(\"\ne.\r.'P(+\t;%\n\u0287";
        objectArray[10] = "\u000bBTkuH\u0015JN$\u0017T\u0012W";
        objectArray[11] = "Q)\u0018>%VM3\u001ab?B]0Qs;J[5\u000b>>NN7Q\u0249";
        objectArray[12] = "I@\u0012\u001dew`y\u000e\u0007g+zm\u001e\u0004,:}~\u0018Aq<fx\u0014\u0001ewAi\t\u001bk7u7";
        objectArray[13] = "YfrN\u0006;Gnh\u0001a:Vue[G<";
        objectArray[14] = "W.J]\u001cD\\![\u0012}JW*_H";
        objectArray[15] = "Yg.k\u0011bRh?$|fRt\u000boN{Vh;o";
        objectArray[16] = "8wop6<MWd\u007f's,Yot#)X";
        objectArray[17] = "QdHf]$M~J:G0]}\u0001+C8[x[fN!W8I-N%KdJfL>S{N&K\u007f_dHfj?]~N&[\u0003[pJ:J?]s";
        objectArray[18] = "G>#\u001d\u001e/Y69Rc._6;\u001bz5D10\u000e";
        objectArray[19] = "Ux;i8k ]>&\bcbQj";
        objectArray[20] = "\n^x?\u000f\u0004\u0016Dzc\u0015\u0010\u0006G1r\u0011\u0018\u0000Bk?\u0014\u001c\u0015@1\u04f0";
        objectArray[21] = "\\\u00078n]!\u0007M ~20\n\u000b\u0003uW2gNxuP#\u0018\u0007>lM_";
        objectArray[22] = "NJfz\bz\\[:jp7Bcwq\u0011-J826\u0019)YG{p\u00004%";
        objectArray[23] = "\u001a+\u000e$c\u0006Sm\u00179\u001f\u0014Zk\u000e\"d8Lp\u0000<r2Jm\nF&DJt\u001b9o\u0002SigzuFYwZ<y\u001cD\u0016";
        objectArray[24] = ">\u0000{Lb\u0007mXi]\u0006\u0019\u0003\u0007m@wO>@wBxu>AhO<Hy[j@\u0006";
        objectArray[25] = "\u0010?R\u000e\tTGm\bPg\u00e9.c\fN\u0018B\\,T]\u001c:";
        objectArray[26] = "\u0014)sj\t/W\u007f6z`\u02de+\u007fjkXeV%q?\u001c]";
        objectArray[27] = "=o82Sv615z>aa\"9@\u000f}qb~!C=m+E";
        objectArray[28] = " \u001c}~\u007f\u001dc\u001fvg\u0002\u0285\u0019X`~eQ&\\3oz!";
        objectArray[29] = "\u0000ZX\u0018{\u0002I\u001cA\u0005\u0007\u0007T\u001fU\u0013l\u00109\u000eME8@E\bA\u0002~}P\u001b\u000eE:\u0001V\u0017I\u0003\u0007D\u0004\u000eS\u0006x\rB\u0017Nz";
        objectArray[30] = "_a\r'g\u0005\u00109\u001e#\u001f\u0016\u001c2\u000e1c\u0010\u001a_Eeb\u0005\r.N;oM`";
        objectArray[31] = "^_yi\u001dN\u0005\u0015ayrT\u0004TxU\u0013T\bT\u0004w\n\u0000\u001dI4|\t\u000e\u0001/";
        objectArray[32] = "RT|\u0016*\u0010Y\nq^G\u0001\n\u0012G\t7\u001dcUk[=\u0000^\u0013g\u0001 a";
        objectArray[33] = "\u0010;gM\u00172Kq\u007f]x F/wC\u0015L\u0017!%E\u0019qQ-\u007fXx";
        objectArray[34] = "9./ji|=}>u\u0019'd*>\r#?`2jjv#x#R";
        objectArray[35] = "9\u000f'\b\bon]}Vf\u0426\u0007UzX\u0004}x\u001c<A\u0019\u0001";
        objectArray[36] = "\u0011\u0014@t{[\u0013_\u0005x\u001a\u001az\u0017\u0006}xJ\u0005^@de6C\u0013RvfI\nUKk\u001a";
        objectArray[37] = "\u0012\u0013J\u001a\u0018\u0011F\u0010\n\u007f_*\u0016\u0016R\u001d\u000fU_PK\u0000s\u0013\u0012BY\u0003\fZT[D\u007f";
        objectArray[38] = ">7Gj)\"e}_zF1u&Ad=\\9-\u0005b'a\u007f!_\u007fF";
        objectArray[39] = "9pH\u000e+sn\"\u0012PE\u01e3\u0007*\u0015^'axcSG:\u001d;y\u0017M$ }uMPE'{pY\u000f\"rghH7";
        objectArray[40] = "\u0015.\u001f,X[\u0011}\u000e3(\u001fF=\u000fK\u0012\u0018L2Z,G\u0004T#b";
        objectArray[41] = "|`'k\u00122-60*x\u011b\u0011g:+\n,o<p3\u001a";
        objectArray[42] = "rE\u000fenD1F\u0004|\u0013\u011aK\u0005\u001cx*\u0016%RN\"tx";
        objectArray[43] = "@3\u007f\u0016S\u0015\tuf\u000b/\u0004\u001ets\u001dSj@3\u007f\u0016S\u0015\tuf\u000b/\u0000\u001eioN@\u0017\u00164kt\u0016W\u0010lj\u000b_\u0011\tq\u0016";
        objectArray[44] = "j[kQS\u0017)X`H.\u03e3S\u001ce\\SVo_fWJ";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "wU&*t\beDz:\fPpKK2p\u0006#\u001a74|Ae' )aHd\u001628=X\u001c";
    }

    private static Class v(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FeatureCommand$2.u(l, l2);
            object = FeatureCommand$2.l[n];
            try {
                if (!(object instanceof String)) break block2;
                FeatureCommand$2.l[n] = clazz = Class.forName(m[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field k(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field l(Class clazz, String string, Class clazz2) {
        Field field = FeatureCommand$2.k(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FeatureCommand$2.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = FeatureCommand$2.u(l, l2);
        Object object = FeatureCommand$2.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = FeatureCommand$2.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FeatureCommand$2.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FeatureCommand$2.k(clazz3, string2, clazz2)) != null) {
                    FeatureCommand$2.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FeatureCommand$2.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FeatureCommand$2.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FeatureCommand$2.v(992578129733186L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method k(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method l(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = FeatureCommand$2.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FeatureCommand$2.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = FeatureCommand$2.u(l, l2);
        Object object = FeatureCommand$2.l[n];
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
                clazz3 = FeatureCommand$2.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FeatureCommand$2.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FeatureCommand$2.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        FeatureCommand$2.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FeatureCommand$2.v(992578129733186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FeatureCommand$2.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FeatureCommand$2.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FeatureCommand$2.v(992578129733186L, 0L);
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

    private static MethodHandle f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'j' || c == '\u00df' || c == '\u00c0' || c == '\u00e1') {
                field = FeatureCommand$2.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FeatureCommand$2.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'u' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FeatureCommand$2.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FeatureCommand$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FeatureCommand$2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FeatureCommand$2.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    private static <T> T replace(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T f(Object... args) { return null; }
}


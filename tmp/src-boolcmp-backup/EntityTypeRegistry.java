/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.registry;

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
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeRegistry {
    public static final HashMap<String[], class_1299<?>[]> WILD_CARDS;
    public static final Map<String, class_1299<?>> ENTITY_TYPES;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static String getID(class_1299<?> class_12992) {
        long l = a ^ 0x52BFD3573F83L;
        return EntityTypeRegistry.b("\u00cd", (Object)EntityTypeRegistry.b("\u00cd", (Object)EntityTypeRegistry.b("\u00a5", (long)-2638024332459307233L, (long)l), class_12992, (long)-2638461040299337660L, (long)l), (long)-2637309690679509302L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    public static class_1299<?>[] findEntityTypes(String var0) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public static class_1299<?>[] getEntityTypes(String string) {
        Object object;
        CallSite callSite;
        long l;
        block17: {
            Object object2;
            block16: {
                block14: {
                    block15: {
                        l = a ^ 0x6817B591EDAEL;
                        callSite = EntityTypeRegistry.b("r", (long)670104077978251074L, (long)l);
                        object = string;
                        object = EntityTypeRegistry.b("\u00cd", (Object)object, (long)669025539905445365L, (long)l);
                        try {
                            object2 = EntityTypeRegistry.b("\u00cd", (Object)object, (Object)EntityTypeRegistry.b("r", (Object)EntityTypeRegistry.a("q", (int)11822, (long)(0x614E7D5FAB8268B8L ^ l)), (long)668866453646259136L, (long)l), (long)673284258043373128L, (long)l);
                            if (callSite == null) break block14;
                            if (object2 == false) break block15;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)EntityTypeRegistry.b("r", (Object)class_1512, (long)669773476476209306L, (long)l);
                        }
                        object = EntityTypeRegistry.b("\u00cd", (Object)object, (int)EntityTypeRegistry.b("\u00cd", (Object)EntityTypeRegistry.b("r", (Object)EntityTypeRegistry.a("q", (int)31226, (long)(0xE7836424B3BBF6DL ^ l)), (long)670438749920908471L, (long)l), (long)673093541810073281L, (long)l), (long)669848299218848944L, (long)l);
                    }
                    object2 = EntityTypeRegistry.b("\u00cd", (Object)EntityTypeRegistry.b("\u00a5", (long)670623827906378617L, (long)l), (Object)object, (long)670904292782216917L, (long)l);
                }
                try {
                    try {
                        if (callSite == null) break block16;
                        if (object2 == false) break block17;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)EntityTypeRegistry.b("r", (Object)class_1513, (long)669773476476209306L, (long)l);
                    }
                    object2 = 5 >> 2;
                }
                catch (class_151 class_1514) {
                    throw (Throwable)EntityTypeRegistry.b("r", (Object)class_1514, (long)669773476476209306L, (long)l);
                }
            }
            class_1299[] class_1299Array = new class_1299[object2];
            class_1299Array[3 >> 2] = (class_1299)((Object)EntityTypeRegistry.b("\u00cd", (Object)EntityTypeRegistry.b("\u00a5", (long)670623827906378617L, (long)l), (Object)object, (long)670582009747079045L, (long)l));
            return class_1299Array;
        }
        CallSite callSite2 = EntityTypeRegistry.b("\u00cd", (Object)EntityTypeRegistry.b("\u00cd", (Object)EntityTypeRegistry.b("\u00a5", (long)669218869602073299L, (long)l), (long)669445884029992222L, (long)l), (long)670137208258668694L, (long)l);
        block10: while (true) {
            CallSite callSite3 = EntityTypeRegistry.b("\u00cd", (Object)callSite2, (long)669980393753282905L, (long)l);
            block11: while (callSite3 != false) {
                Map.Entry entry = (Map.Entry)((Object)EntityTypeRegistry.b("\u00cd", (Object)callSite2, (long)670359761311531002L, (long)l));
                String[] stringArray = (String[])EntityTypeRegistry.b("\u00cd", (Object)entry, (long)670014422038797727L, (long)l);
                int n = stringArray.length;
                Object object3 = 5 >> 3;
                block12: while (true) {
                    int n2;
                    int n3 = n2 = object3;
                    while (true) {
                        block18: {
                            if (n3 >= n) continue block10;
                            String string2 = stringArray[n2];
                            object3 = EntityTypeRegistry.b("\u00cd", (Object)object, (Object)string2, (long)670205696606731878L, (long)l);
                            if (callSite == null) continue block12;
                            if (callSite == null) continue block11;
                            try {
                                try {
                                    if (callSite == null) continue;
                                    if (object3 == 0) break block18;
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)EntityTypeRegistry.b("r", (Object)class_1515, (long)669773476476209306L, (long)l);
                                }
                                return (class_1299[])EntityTypeRegistry.b("\u00cd", (Object)entry, (long)670967647556114783L, (long)l);
                            }
                            catch (class_151 class_1516) {
                                throw (Throwable)EntityTypeRegistry.b("r", (Object)class_1516, (long)669773476476209306L, (long)l);
                            }
                        }
                        n3 = ++n2;
                    }
                    break;
                }
            }
            break;
        }
        return new class_1299[0];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4FD3;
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
                throw new RuntimeException("org/rusherhack/client/api/utils/registry/EntityTypeRegistry", exception);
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
            EntityTypeRegistry.c[n2] = EntityTypeRegistry.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityTypeRegistry.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/utils/registry/EntityTypeRegistry" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 41;
            case 1 -> 15;
            case 2 -> 13;
            case 3 -> 58;
            case 4 -> 4;
            case 5 -> 23;
            case 6 -> 27;
            case 7 -> 60;
            case 8 -> 46;
            case 9 -> 17;
            case 10 -> 21;
            case 11 -> 36;
            case 12 -> 2;
            case 13 -> 61;
            case 14 -> 16;
            case 15 -> 29;
            case 16 -> 6;
            case 17 -> 55;
            case 18 -> 25;
            case 19 -> 31;
            case 20 -> 39;
            case 21 -> 28;
            case 22 -> 42;
            case 23 -> 56;
            case 24 -> 22;
            case 25 -> 57;
            case 26 -> 51;
            case 27 -> 7;
            case 28 -> 19;
            case 29 -> 24;
            case 30 -> 43;
            case 31 -> 8;
            case 32 -> 10;
            case 33 -> 38;
            case 34 -> 20;
            case 35 -> 45;
            case 36 -> 34;
            case 37 -> 52;
            case 38 -> 5;
            case 39 -> 62;
            case 40 -> 48;
            case 41 -> 37;
            case 42 -> 40;
            case 43 -> 63;
            case 44 -> 1;
            case 45 -> 11;
            case 46 -> 0;
            case 47 -> 30;
            case 48 -> 33;
            case 49 -> 9;
            case 50 -> 26;
            case 51 -> 14;
            case 52 -> 44;
            case 53 -> 49;
            case 54 -> 32;
            case 55 -> 53;
            case 56 -> 3;
            case 57 -> 59;
            case 58 -> 50;
            case 59 -> 18;
            case 60 -> 47;
            case 61 -> 35;
            case 62 -> 12;
            default -> 54;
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
        EntityTypeRegistry.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u007fd*ue2\u007fd=)i=e/=7i(b^ib:i";
        objectArray[1] = "KXh/M\u0004@Wy`,\nK\\}:";
        objectArray[2] = "0N\u0014a\f(0N\u0003=\u0000'*\u0005\u0003#\u00002-tRvWq";
        objectArray[3] = "\u001ah$wb<\u001ah3+n3\u0000#35n&\u0007Rg`=f";
        objectArray[4] = "bC\np\u001cmiL\u001b?auzK\u0012v";
        objectArray[5] = "S4\u0016csKM<\f,\u0015_J=-c-";
        objectArray[6] = "\u001c\r\u0017\u0019\u000b~\u0002\u0005\rVvn\u0002";
        objectArray[7] = "PIMhU7NAW'6#J\f~g\u000f0C";
        objectArray[8] = "\u0010\u00006> \u007f\u000e\b,qCk\n";
        objectArray[9] = Boolean.TYPE;
        EntityTypeRegistry.f[9] = "java/lang/Boolean";
        objectArray[10] = "\u001bN(@A\u0001\u0007T*\u001c[\u0015\u0017Wa\r_\u001d\u0011R;@R\u0004\u001d\u0012:\u001aZ\u0018\u0007\u0012=\u000bT\u001d\u0007H=\u0017\u001d1\u001aH&\u001aJ \rL*<V\u0013\u001dO;\u001cJ";
        objectArray[11] = "@\u0010\r\u0001#r\\\n\u000f]9fL\tDL=nJ\f\u001e\u00010wFL\u001fF\u007fpF\f\u000e@&)L\r\u0004[4\u007f[L)@?sJ\u001a\u001en2sF\r\u0004";
        objectArray[12] = "\u0017zS\tvM\u000b`QUlY\u001bc\u001aDhQ\u001df@\teH\u0011&RBeL\rzQ\tgW\u0015eUI`\u0016\u0019zS\tFT\u0017k_ua^\u001dzQIg]";
        objectArray[13] = "b''4\"f|/={Egm40!ca";
        objectArray[14] = Integer.TYPE;
        EntityTypeRegistry.f[14] = "java/lang/Integer";
        objectArray[15] = "-h\u0004\f\u001271r\u0006P\b#!qMA\f+'t\u0017\f\u00012+4\u0016V\t.14\u0011G\u0007+1n\u0011[N\u0000.u\u0000I2'%s\u0010V\u0012;";
        objectArray[16] = "\b$z\u0004Z\u0013\b$mXV\u001c\u0012omFV\t\u0015\u001e?\u001f\u0006";
        objectArray[17] = "\u0013#p\u0018!\u0001\r+jWG\u0015\n*U\u001c{";
        objectArray[18] = "!C/_kSTc$Pz\u001c5m/[~FA";
        objectArray[19] = "7nr7e\"BNy8tm#@r3p7W";
        objectArray[20] = Void.TYPE;
        EntityTypeRegistry.f[20] = "java/lang/Void";
        objectArray[21] = "!\u001fa\n~B=\u0005cVdV-\u0006(GcE+CuAxC'\u0003a\n_R:\u0019oJk";
        objectArray[22] = "L\u001f`Kw\u0011R\u0017z\u0004\u001a\u000bJ\u0012sI-\rI\u0010";
        objectArray[23] = "M3bS8pS;x\u001cWwU3mA";
        objectArray[24] = "\u0010,~OzKe\fu@k\u0004\u0004\u0002~Ko^p";
        objectArray[25] = "]'\u001dfv\u0012C/\u0007)\u0014\u000eD2";
        objectArray[26] = "o\u0014t\bT\"d\u001beG9&d\u0007Q\f\u000b;`\u001ba\f";
        objectArray[27] = "N,L\u0017WnN,[K[aTg[U[tS\u0016\u000b\r\u00024";
        objectArray[28] = "`jw\t\u000eh`j`U\u0002gz!`K\u0002r}P5\u001fU3";
        objectArray[29] = "z\u007fF\fpDz\u007fQP|K`4QN|^gE\u0003\u0010$\u0014";
        objectArray[30] = "1)CV\u0019[D\tHY\b\u0014%\u0007CR\fNQ";
        objectArray[31] = "m+1ui\u0011\u0018\u000b:zx^y\u00051q|\u0004\r";
        objectArray[32] = "G8]X;\u001e\u001b'\u000f7oO\u0006<U[]\u001bBf\b\u000e\n\u001bK#O[fP\u001f3M70\u001a\u0004e\u000f]7G\u001fm2";
        objectArray[33] = "m:.&\u001e^biz2z\u0019aCj2\u0013\u0014\u0006nq\"K\u0014y5 2Gebkzy\u000b\u001a9:juz";
        objectArray[34] = "4\\\u001e}L\u001eg\u0002\u001fbs\u0014d\u0018}d\u0017\u0006dd\u001a<\f\u0006e\bQh\u001c\u0004\t";
        objectArray[35] = "Ro9nNg\u0011(l)4l\bs/zUa\u0014V>b4>^j.\u007fXu\nz,\u0013\ni\u0005|()R{\u0002yS";
        objectArray[36] = "uI\"U,[6\u000ew\u0012VT%OH\u0011gD5_$Z3T73q\u0019)F$_:M9DH";
        objectArray[37] = "\u0001-9\n6\u0004\u0005-4\n\u000b\u0011\u0002y3\u001d\\B_(oM\u000b\u001d\u0006sj\u0017e\u0000\u0004(g";
        objectArray[38] = "@\u0017:)4(\u0011\u00138<\n)\u001bG!5]{C\u0013zf\nz\u001eE*h6&\u0001\u0017";
        objectArray[39] = "M#ULd\u001d\u0017|I\tZi4\u001fwh\u000bs.\u0012ny\u0001$O9\\I D\f~\t\u000e";
        objectArray[40] = "%x5fFxf?`!<u~~%jgud\u0002c+Cw{82 Fj\u0018";
        objectArray[41] = "`m\t\u0002\u000e\u00167x\u0014E3\u000b\"~\u0005XH'4e\u000bF^-2x\u0001<\b\b>=QL_\u001d#zl\u0002]\f2xVZO\u000b7\u0003";
        objectArray[42] = "K\u001cxBb#B\u0000gN\u001dn{Jw\u001a#\u007f\u000b\u001db\u0007dB@\u001f|A 2\u0017\na\u0006\u001d";
        objectArray[43] = "u@(\u0007\u0007q~L7\t?i)\u00005k\u0006>;\r%\u0007Mj+\u000fI";
        objectArray[44] = "\u0001wW;.%R)V$\u0011/Q3)&`@\u0005~\u00156},N*\u00054\u0011";
        objectArray[45] = "\u0002N@zf\u0002\tB_t^\u001cZ\u0005g{.\u00003@O|7\u0007\t\u0018]{2|";
        objectArray[46] = "\u001dM\u0005yp\u001bLF\u0000d\u0013@]\u0010\u0000\u007foF[}K&rM\u0019\u0003@*mC!";
        objectArray[47] = "\u000599Er`\u0001 iI\u0013\u0002l{6^-a\u001c,#Cj\\";
        objectArray[48] = "x\u0010@*\u000er\u007fM[\"3}/T^t_O{\u0012\u000e(\t\u0018yF[-\u000eh.SFj3";
        objectArray[49] = "8\u007fc\u001d\u000b\u0017\"{{\tpI6`~\u0015\u001c{a$$KH,9yyO\u0016B${\"Bp\u00125vw\tJJ'qrr";
        objectArray[50] = "zY\ren?-L\u0010\"S4<]\u0013').'Xh2kv1\t\n=6!37S56q|G\u0004 +6A";
        objectArray[51] = "w\fv<~\u0013-Sjy@CH\u0006v(%G0\u0000()%*\"\u000fy!-R$Qx!@";
        objectArray[52] = "/\u001e.\u0000|Hw\u000b$\u0014CYr\u00132\u0015\u0018YhotT<[wU%_9F\u0014";
        objectArray[53] = "B<\u001d\\[\u001c\u001e#O3\u000b\\\u0012\"\u001bO\rZ\u007fiBR\u0006\u0018\u0001bNM\b ";
        objectArray[54] = "M\u007f~\rujB,*\u0019\u00118J#@Z .[#,\u0011t>YO~\r{8]u&\u001f|=&";
        objectArray[55] = "\u000ev/}K\"M1z:1:NpE9\u0000=N`)rT-L\f|1N?_`7e^=35t\u007fL._~ oNB";
        objectArray[56] = "\u0004DlH\\\b\u0000]<D=\u0391m\u0006cS\u0003\t\u001dQvND4\u0001BcY\u0005\u0005\u001fBuD=";
        objectArray[57] = "}e\u00102t-m.\u00041\u0016:q{j3',`{\u0006xs<b\u0017Td|:f-\fv{?\u001d";
        objectArray[58] = "!B\u000e|`Q}@\u0001#^\u03efL\u000e\u000e(7OvV\u001c/24";
        objectArray[59] = "S\u001d7`c3\tB+%]U-9\u0018O\u0016C61\u000f\u0018f{\n\u0019kd>n\u0000\r";
        objectArray[60] = "\u0002h\u0005_g\u000e\u0002m\u0005\u0016YG=4\u000eCgVMc\u001b^ k\u0006a\u0005\u0018d\u001bQt\u0018_Y";
        objectArray[61] = "tf\u0014,E6{5@8!ds:c&E\rq6L'\u0018</5E%!3q<C9\u001bkc;FB";
        objectArray[62] = "fp\\%>l1eAb\u0003`:Z^dnf\u0016wBv\u0003'3{\u0007&sp&f@\u001b";
        objectArray[63] = "-N\f/!9;\u0014\u0001'M 95\u001d01I&\u0010\u0016z<6}A\u0006vM)0\u000bD)39{\u001fGK";
        objectArray[64] = "R13H\u000f\t\u0005$.\u000f2\u001d\u000499\nRy\u0000go\u0006\f\u001b\u000f:8\u00042";
        objectArray[65] = "N\u0014ST,\u0011\u0019\u0001N\u0013\u0011\n\u0012\u001cJ\u0003p\u0007\u000ezWQ`\u0001\u001b\n\r\u0003c\u0004uDX\u0000x\u001aO\u001cJ\u0007}a";
        objectArray[66] = " TtOlrwAi\bQygSk\r*]zFqqjl~\u0004,\u0001=ycC\u0011O?hrA+\u0017-ow:";
        objectArray[67] = "[K>f1!K\u0000*eS#\\p>$:.;]%4b.D\u0006t$n__X.o\" \u0004\t>cS";
        Object[] objectArray2 = objectArray;
        objectArray[68] = "TAs\f\u0006\u0012\fTy\u00189\u0016\u0012L\u0015Q\b\u0011\u0012\\y\u001a\\\u0001\u00100,YF\u0013\u0003\\g\rV\u0011o\t$\u0017D\u0002\u0003Bp\u0007Fn";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EntityTypeRegistry.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                EntityTypeRegistry.e[n] = clazz = Class.forName(f[n]);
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
        Field field = EntityTypeRegistry.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EntityTypeRegistry.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = EntityTypeRegistry.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeRegistry.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeRegistry.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeRegistry.a(clazz3, string2, clazz2)) != null) {
                    EntityTypeRegistry.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeRegistry.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeRegistry.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeRegistry.b(129523712114048L, 0L);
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
        Method method = EntityTypeRegistry.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EntityTypeRegistry.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = EntityTypeRegistry.a(l, l2);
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
                clazz3 = EntityTypeRegistry.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeRegistry.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeRegistry.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeRegistry.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeRegistry.b(129523712114048L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeRegistry.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeRegistry.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeRegistry.b(129523712114048L, 0L);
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
            if (c == 's' || c == 'j' || c == '\u00a5' || c == 'a') {
                field = EntityTypeRegistry.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EntityTypeRegistry.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EntityTypeRegistry.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/registry/EntityTypeRegistry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeRegistry.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityTypeRegistry.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import net.minecraft.class_243;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0280<org.rusherhack.client.api.system.waypoint.Waypoint>, not org.rusherhack.client.impl.JsonConfigurationImpl - discarding signature.
 */
public final class Rusherhack$133
extends JsonConfigurationImpl {
    private static final long c;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] r;

    public Waypoint string93(JsonElement object) {
        Waypoint waypoint;
        block12: {
            boolean bl;
            long l;
            block14: {
                block13: {
                    CallSite callSite;
                    CallSite callSite2;
                    CallSite callSite3;
                    CallSite callSite4;
                    CallSite callSite5;
                    CallSite callSite6;
                    block15: {
                        CallSite callSite7;
                        Object object2;
                        block10: {
                            CallSite callSite8;
                            block11: {
                                block8: {
                                    block9: {
                                        l = c ^ 0xFFD376DD299L;
                                        Rusherhack$133 c_C0B028 = object2;
                                        CallSite callSite9 = Rusherhack$133.e("\u00c8", (Object)object, (long)-1206919586671715238L, (long)l);
                                        object = Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00c8", (Object)callSite9, (Object)Rusherhack$133.e("\u00e6", (Object)Rusherhack$133.d("r", (int)24289, (long)(0x3A070B003D8ADE55L ^ l)), (long)-1203292377907043284L, (long)l), (long)-1206442451765886917L, (long)l), (long)-1206302052422449485L, (long)l);
                                        callSite6 = Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00c8", (Object)callSite9, (Object)Rusherhack$133.e("\u00e6", (Object)Rusherhack$133.d("r", (int)8014, (long)(0x4AE16C4ADC879FF9L ^ l)), (long)-1206578346351384362L, (long)l), (long)-1206442451765886917L, (long)l), (long)-1206302052422449485L, (long)l);
                                        callSite5 = Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00c8", (Object)callSite9, (Object)Rusherhack$133.e("\u00e6", "@", (long)-1203292377907043284L, (long)l), (long)-1206442451765886917L, (long)l), (long)-1206364746642158383L, (long)l);
                                        callSite4 = Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00c8", (Object)callSite9, (Object)Rusherhack$133.e("\u00e6", "\u0010", (long)-1206578346351384362L, (long)l), (long)-1206442451765886917L, (long)l), (long)-1206364746642158383L, (long)l);
                                        callSite3 = Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00c8", (Object)callSite9, (Object)Rusherhack$133.e("\u00e6", "B", (long)-1203292377907043284L, (long)l), (long)-1206442451765886917L, (long)l), (long)-1206364746642158383L, (long)l);
                                        callSite8 = Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00c8", (Object)callSite9, (Object)Rusherhack$133.e("\u00e6", (Object)Rusherhack$133.d("r", (int)14233, (long)(0x57953434DAD5372BL ^ l)), (long)-1206578346351384362L, (long)l), (long)-1206442451765886917L, (long)l), (long)-1206302052422449485L, (long)l), (long)-1206531287119062235L, (long)l);
                                        callSite2 = Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00c8", (Object)callSite9, (Object)Rusherhack$133.e("\u00e6", (Object)Rusherhack$133.d("r", (int)25391, (long)(0x4717A071BECCE39AL ^ l)), (long)-1203292377907043284L, (long)l), (long)-1206442451765886917L, (long)l), (long)-1202618556939014406L, (long)l);
                                        object2 = null;
                                        callSite = Rusherhack$133.e("\u00e6", (long)-1206795742710543079L, (long)l);
                                        try {
                                            callSite7 = Rusherhack$133.e("\u00c8", (Object)callSite8, (Object)Rusherhack$133.e("\u00e6", (Object)Rusherhack$133.d("r", (int)21376, (long)(0x2D77E32563C95330L ^ l)), (long)-1206578346351384362L, (long)l), (long)-1206728659917458721L, (long)l);
                                            if (callSite != null) break block8;
                                            if (callSite7 == false) break block9;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Rusherhack$133.e("\u00e6", (Object)class_1512, (long)-1202748437148413328L, (long)l);
                                        }
                                        object2 = Rusherhack$133.e("\u00cc", (long)-1202543167319472028L, (long)l);
                                        break block15;
                                    }
                                    callSite7 = Rusherhack$133.e("\u00c8", (Object)callSite8, (Object)Rusherhack$133.e("\u00e6", (Object)Rusherhack$133.d("r", (int)32694, (long)(0x3FB7D0D7D3D37F05L ^ l)), (long)-1203292377907043284L, (long)l), (long)-1206728659917458721L, (long)l);
                                }
                                try {
                                    if (callSite != null) break block10;
                                    if (callSite7 == false) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$133.e("\u00e6", (Object)class_1513, (long)-1202748437148413328L, (long)l);
                                }
                                object2 = Rusherhack$133.e("\u00cc", (long)-1202499393026561032L, (long)l);
                                break block15;
                            }
                            callSite7 = Rusherhack$133.e("\u00c8", (Object)callSite8, (Object)Rusherhack$133.e("\u00e6", (Object)Rusherhack$133.d("r", (int)5189, (long)(0x64B945CB3C1994F3L ^ l)), (long)-1206578346351384362L, (long)l), (long)-1206728659917458721L, (long)l);
                        }
                        object2 = callSite7 != false ? Rusherhack$133.e("\u00cc", (long)-1205854106268504966L, (long)l) : Rusherhack$133.e("\u00cc", (long)-1202543167319472028L, (long)l);
                    }
                    try {
                        try {
                            Waypoint waypoint2 = new Waypoint((String)object, (String)((Object)callSite6), new class_243((double)callSite5, (double)callSite4, (double)callSite3), (Dimension)((Object)object2));
                            waypoint = waypoint2;
                            Rusherhack$133.e("\u00c8", (Object)waypoint2, (boolean)callSite2, (long)-1202864047264195751L, (long)l);
                            if (callSite == null) break block12;
                            if (Rusherhack$133.e("\u00e6", (long)-1206637949774757341L, (long)l) == false) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$133.e("\u00e6", (Object)class_1514, (long)-1202748437148413328L, (long)l);
                        }
                        bl = false;
                        break block14;
                    }
                    catch (class_151 class_1515) {
                        throw Rusherhack$133.e("\u00e6", (Object)class_1515, (long)-1202748437148413328L, (long)l);
                    }
                }
                bl = true;
            }
            Rusherhack$133.e("\u00e6", (boolean)bl, (long)-1202707816805574571L, (long)l);
        }
        return waypoint;
    }

    public void field339(Waypoint jsonSerializable) {
        long l = c ^ 0x7A842862881DL;
        Rusherhack$133 c_C0B028 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = c_C0B028;
        super.field60(jsonSerializable2);
        Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00c8", (Object)Rusherhack$133.e("\u00cc", (long)-5347336664003546089L, (long)l), (long)-5349099529217932722L, (long)l), (Object)jsonSerializable, (long)-5348403195531289599L, (long)l);
    }

    public Rusherhack$133() {
        super(WindowViewHandlerBase.$((String)((Object)Rusherhack$133.d("r", (int)3645, (long)(0x2B2D979C0A66C73BL ^ l)))));
        long l = c ^ 0x6C409EA69B2EL;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6FF7;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$133", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = Rusherhack$133.n[n2].getBytes("ISO-8859-1");
            Rusherhack$133.o[n2] = Rusherhack$133.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$133.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$133" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 5;
            case 2 -> 44;
            case 3 -> 31;
            case 4 -> 6;
            case 5 -> 28;
            case 6 -> 39;
            case 7 -> 43;
            case 8 -> 37;
            case 9 -> 60;
            case 10 -> 62;
            case 11 -> 19;
            case 12 -> 10;
            case 13 -> 13;
            case 14 -> 0;
            case 15 -> 25;
            case 16 -> 24;
            case 17 -> 53;
            case 18 -> 41;
            case 19 -> 58;
            case 20 -> 18;
            case 21 -> 34;
            case 22 -> 15;
            case 23 -> 47;
            case 24 -> 23;
            case 25 -> 55;
            case 26 -> 42;
            case 27 -> 8;
            case 28 -> 27;
            case 29 -> 29;
            case 30 -> 17;
            case 31 -> 32;
            case 32 -> 57;
            case 33 -> 11;
            case 34 -> 2;
            case 35 -> 4;
            case 36 -> 59;
            case 37 -> 48;
            case 38 -> 49;
            case 39 -> 61;
            case 40 -> 22;
            case 41 -> 46;
            case 42 -> 40;
            case 43 -> 56;
            case 44 -> 36;
            case 45 -> 51;
            case 46 -> 14;
            case 47 -> 52;
            case 48 -> 12;
            case 49 -> 9;
            case 50 -> 3;
            case 51 -> 33;
            case 52 -> 50;
            case 53 -> 26;
            case 54 -> 16;
            case 55 -> 1;
            case 56 -> 7;
            case 57 -> 20;
            case 58 -> 30;
            case 59 -> 38;
            case 60 -> 45;
            case 61 -> 54;
            case 62 -> 35;
            default -> 21;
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
        Rusherhack$133.r[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = q;
        q[0] = "m6sxS2q,q$I&a/:5M.g*`x@7kja\"H+qj{4K\"a0gxe.o!z%H(l";
        objectArray[1] = "\u0012xX\u0013\t\u001e\u001epYX@\u0016\u0002x[\u0013$\u0002\u001eypQ\u000b\u001c\u0014yA";
        objectArray[2] = Double.TYPE;
        Rusherhack$133.r[2] = "java/lang/Double";
        objectArray[3] = "\u0019>DKQS\u00121U\u0004,K\u00016\\M";
        objectArray[4] = "\u0011-B[\tN\r7@\u0007\u0013Z\u001d4\u000b\u0016\u0014I\u001bqV\u0010\u000fO\u00171B[(^\n+L\u001b\u001c";
        objectArray[5] = Boolean.TYPE;
        Rusherhack$133.r[5] = "java/lang/Boolean";
        objectArray[6] = "\u0015\u000fp[F\u0017\t\u0015r\u0007\\\u0003\u0019\u00169\u0016X\u000b\u001f\u0013c[U\u0012\u0013Sb\u001c\u001a\u0015\u0013\u0013s\u001aCL-\u0014y\u0011[\u0015,\u0014r\u0002|\u0003\u0014\u0019{\u0010F \u001b\u000er";
        objectArray[7] = "\ny6\u0010\"6\u0006q7[k>\u001ay5\u0010\u000f*\u0006x\u0014\\/<\nb";
        objectArray[8] = ";\u0002Z\u0003e+'\u0018X_\u007f?7\u001b\u0013N{71\u001eI\u0003~3$\u001c\u0013\u051a";
        objectArray[9] = "I\":CkfB-+\f\u0006bB1\u001fG4\u007fF-/G";
        objectArray[10] = Void.TYPE;
        Rusherhack$133.r[10] = "java/lang/Void";
        objectArray[11] = "<UU'\u0019\b OW{\u0003\u001c0L\u001cj\u0007\u00146IF'\n\r:\tAp\u0018\t6J\u001c~\n\u0004#H[g\u001fS\u0004FKy\u0004\u0014=S";
        objectArray[12] = "i5\u0003\u001bf7u/\u0001G|#e,JVx+c)\u0010\u001b}/v+J\u04ef";
        objectArray[13] = "k\"\"\u000er\fk\"5R~\u0003qi5L~\u0016v\u0018g\u0015.";
        objectArray[14] = "Jin\u001f\\}VslCFiFp'RAz@5|EGdV5]XCmW";
        objectArray[15] = "\u001dqUCTO\u0001kW\u001fN[\u0011h\u001c\u000eJS\u0017mFCOW\u0002o\u001c\u0096";
        objectArray[16] = "zb\u0003MkCfx\u0001\u0011qWv{J\u0000u_p~\u0010MxF|>\u0007\fwP|wJ vXsy\u0003\u0016kWay\u000b\r";
        objectArray[17] = "gp/w|c{j-+fwkif:b\u007fml<w\u0451";
        objectArray[18] = "]~Y\u001a2EVqHUSK]zL\u000f";
        objectArray[19] = " c B\u001cJ/f$&3c\\]+\u0018EAr2$\u001dA";
        objectArray[20] = "B\u001fTUbZXT\u000e+|\u000fFl\u0015gt\u001fPA\u0003+*\u001bAT\u000b\u0011q\u0000\u0004Fn";
        objectArray[21] = "T}\u007fjAiN6%\u0014_<P\u000e>OL+M!*\u0014\n7H$)vT3\u0017?E";
        objectArray[22] = "\u001d2\\\u000e\u0010_D(\u0017\u0003*\u03ca-1\u001d]TN\u0015+V\u0007*\u0000R8\u001f\u0002Z]Sw\u001ag";
        objectArray[23] = "ol01D/<ob=8lorb\u001c_qhm`WRo8mp-\tzga\u000fk\u0000|kbm0Vkc\f";
        objectArray[24] = "#\u000ekM*S$B1\u001b\u0013\u03f6\u0018\u0003n\u001d~CzX8\nv-";
        objectArray[25] = "]\u001fqk\u0017M\u000b\u0001(azPaF)j\u0019\u0010\u0003\u0018-5\u0002|[\u001a+m\u0016\u001e\u0005\u001etvz";
        objectArray[26] = "+(@<6&u,\u001f'Z8v\nC 7>Z'_2Z~w*G38 su\\_";
        objectArray[27] = "=\u000bfgH m\u0010&'9(m\u001e[ _#c\u000e9~[|xb# \u00039qZ9kYG";
        objectArray[28] = "{,ND^nag\u0014:@;\u007f_\u000fxT1eQ\u001eXB=\u007f\u0016IS\u0012+rq\u0019HRk\u0003";
        objectArray[29] = "\u0016vsj,\u0013\u001b=zj\\\u02de|nw::\u0006D=th6z";
        objectArray[30] = "\u000e\u0013M8M\nUVQg(\u044f3PT`K^Q\u000eP?P2";
        objectArray[31] = "\u0018\fU]BiF\b\nF.`E\fMWOmYj\u000fD_r\u001f\u0001A\u0005L:\"V\tUCe@\r_BK\u000b";
        objectArray[32] = "?[Q\fPs8\u0017\u000bZi\u01e9\u0004VT\\\u0004cf\r\u0002K\f\r:\u0018\rU\u00066<\u000bRTi";
        objectArray[33] = "\u00147m\u0019\r\u001e\u000e|7g\u0013K\u0010D,-\u001bA\b`>\u0001|\u001aTf:\t\u001eA\u0002q2g";
        objectArray[34] = "<\u00116T{\u00013\u001420^0AuRwC*@/=\u000e\"\nn@2\u000b&";
        objectArray[35] = "!\u0018=49n.\u001d9P\u001dLMfK\n[1/\u001db24>*\u0019";
        objectArray[36] = "<~\"O\b 15+Ox\u0381Ve7D\u00179?h|M\u0017";
        objectArray[37] = "xl2\be\f!vy\u0005_\u0313H(6\u0010g\t8u7_blve(\u00030Wpvw\u0002_";
        objectArray[38] = "{\u001aB[7h&\u001b\r^Rc)\u0019~\u0005;r \b_cn /\b]\u00015v8\u00003] y&\n\b[3&'e";
        objectArray[39] = "5\u0013\u0005Ozml\tNB@d\u0005YOX.`w\t\u001f\u001b?\r4Y\u0000H-\u007fd\tCY@";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "V?B&\u001b)\u001b&Pyybg|Hy\u001a\"\u0005\"L&\u0001N] J~\u0015,\u0003$\u0015ey";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$133.m(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$133.q[n] = clazz = Class.forName(r[n]);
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
        Field field = Rusherhack$133.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$133.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$133.m(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$133.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$133.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$133.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$133.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$133.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$133.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$133.n(1313901277405777L, 0L);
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
        Method method = Rusherhack$133.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$133.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$133.m(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$133.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$133.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$133.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$133.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$133.n(1313901277405777L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$133.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$133.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$133.n(1313901277405777L, 0L);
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
            if (c == 'M' || c == '\u00f9' || c == '\u00cc' || c == '\u00d6') {
                field = Rusherhack$133.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$133.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$133.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$133" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$133.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$133.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_6880;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.GlobalsImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$130
extends GlobalsImpl4 {
    private int field180;
    private class_243 S;
    private static String s;
    private static final long a;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void method_6033(float f) {
        Rusherhack$130 c_BA455E;
        float f2;
        block20: {
            long l;
            block19: {
                Object object;
                CallSite callSite;
                block17: {
                    float f3;
                    block18: {
                        block15: {
                            float f4;
                            block16: {
                                l = a ^ 0x3B7110FF3862L;
                                callSite = Rusherhack$130.c("\u00a5", (long)-5439916154718313784L, (long)l);
                                f2 = f;
                                c_BA455E = this;
                                try {
                                    try {
                                        try {
                                            object = Rusherhack$130.c("h", (Object)c_BA455E, (long)-5436208474875642806L, (long)l);
                                            if (callSite == null) break block15;
                                            if (object <= 0) break block16;
                                        }
                                        catch (class_151 class_1512) {
                                            throw (Throwable)Rusherhack$130.c("\u00a5", (Object)class_1512, (long)-5440019275882353527L, (long)l);
                                        }
                                        float f5 = f2 - Rusherhack$130.c("K", (Object)c_BA455E, (long)-5436922771177840297L, (long)l);
                                        object = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                                        if (callSite == null) break block15;
                                    }
                                    catch (class_151 class_1513) {
                                        throw (Throwable)Rusherhack$130.c("\u00a5", (Object)class_1513, (long)-5440019275882353527L, (long)l);
                                    }
                                    if (object < 0) {
                                        return;
                                    }
                                }
                                catch (class_151 class_1514) {
                                    throw (Throwable)Rusherhack$130.c("\u00a5", (Object)class_1514, (long)-5440019275882353527L, (long)l);
                                }
                            }
                            object = (f4 = f2 - Rusherhack$130.c("K", (Object)c_BA455E, (long)-5436922771177840297L, (long)l)) == 0.0f ? 0 : (f4 < 0.0f ? -1 : 1);
                        }
                        try {
                            try {
                                if (callSite == null) break block17;
                                if (object >= 0) break block18;
                            }
                            catch (class_151 class_1515) {
                                throw (Throwable)Rusherhack$130.c("\u00a5", (Object)class_1515, (long)-5440019275882353527L, (long)l);
                            }
                            Rusherhack$130.c("\u00f9", (Object)c_BA455E, (int)Rusherhack$130.a("y", (int)11737, (long)(0x8D2F170E7973E4FL ^ l)), (long)-5436208474875642806L, (long)l);
                        }
                        catch (class_151 class_1516) {
                            throw (Throwable)Rusherhack$130.c("\u00a5", (Object)class_1516, (long)-5440019275882353527L, (long)l);
                        }
                    }
                    object = (f3 = f2 - 0.0f) == 0.0f ? 0 : (f3 < 0.0f ? -1 : 1);
                }
                try {
                    try {
                        if (callSite == null) break block19;
                        if (object > 0) break block20;
                    }
                    catch (class_151 class_1517) {
                        throw (Throwable)Rusherhack$130.c("\u00a5", (Object)class_1517, (long)-5440019275882353527L, (long)l);
                    }
                    Rusherhack$130.c("K", (Object)Rusherhack$130.c("u", (long)-5435851214747836844L, (long)l), (Object)new EventImpl10(c_BA455E), (long)-5439995212462767670L, (long)l);
                    Rusherhack$130.c("K", (Object)Rusherhack$130.c("h", (Object)Rusherhack$130.c("u", (long)-5437328631546104799L, (long)l), (long)-5437128112964180781L, (long)l), (Object)c_BA455E, (Object)Rusherhack$130.c("u", (long)-5436619815565234955L, (long)l), (int)Rusherhack$130.a("y", (int)32167, (long)(0x55A8606B2F44EE30L ^ l)), (long)-5436366072337004124L, (long)l);
                    Rusherhack$130.c("K", (Object)Rusherhack$130.c("h", (Object)Rusherhack$130.c("u", (long)-5437328631546104799L, (long)l), (long)-5436168893829098205L, (long)l), (double)Rusherhack$130.c("K", (Object)c_BA455E, (long)-5439798925542486429L, (long)l), (double)Rusherhack$130.c("K", (Object)c_BA455E, (long)-5436005619962576091L, (long)l), (double)Rusherhack$130.c("K", (Object)c_BA455E, (long)-5435957134396993736L, (long)l), (Object)Rusherhack$130.c("u", (long)-5437466558636979267L, (long)l), (Object)Rusherhack$130.c("K", (Object)c_BA455E, (long)-5437322149022035172L, (long)l), (float)1.0f, (float)1.0f, (boolean)((3 >> 2)) != 0, (long)-5436889949136550313L, (long)l);
                    Rusherhack$130 c_BA455E2 = c_BA455E;
                    super.method_6033(1.0f);
                    Rusherhack$130.c("K", (Object)c_BA455E2, (float)8.0f, (long)-5436787811654654185L, (long)l);
                    object = Rusherhack$130.c("K", (Object)c_BA455E2, (long)-5436558110657538599L, (long)l);
                }
                catch (class_151 class_1518) {
                    throw (Throwable)Rusherhack$130.c("\u00a5", (Object)class_1518, (long)-5440019275882353527L, (long)l);
                }
            }
            Rusherhack$130.c("K", (Object)c_BA455E, (Object)new class_1293((class_6880<class_1291>)((Object)Rusherhack$130.c("u", (long)-5436425715705953894L, (long)l)), (int)Rusherhack$130.a("y", (int)9286, (long)(0x586B2AEFDFBAB7D3L ^ l)), 4 ^ 5), (long)-5436529990109328538L, (long)l);
            Rusherhack$130.c("K", (Object)c_BA455E, (Object)new class_1293((class_6880<class_1291>)((Object)Rusherhack$130.c("u", (long)-5437248237161952637L, (long)l)), (int)Rusherhack$130.a("y", (int)7136, (long)(0x401507F3B6090874L ^ l)), 3 >> 1), (long)-5436529990109328538L, (long)l);
            return;
        }
        super.method_6033(f2);
    }

    public Rusherhack$130(@Nullable class_1657 class_16572, String object) {
        long l = a ^ 0x56C951411A88L;
        Rusherhack$130 c_BA455E = object2;
        Object object2 = object;
        Object object3 = object = c_BA455E;
        Object object4 = object;
        Rusherhack$130.c("K", (Object)object3, (boolean)((3 >> 1)) != 0, (long)-7611065796318855396L, (long)l);
        Rusherhack$130.c("\u00f9", (Object)object3, (class_243)((Object)Rusherhack$130.c("K", (Object)object4, (long)-7609186052955146837L, (long)l)), (long)-7609549303747299131L, (long)l);
    }

    public static void invoke113(String string) {
        s = string;
    }

    public static String field273() {
        return s;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2710;
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$130", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$130.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$130.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$130" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 20;
            case 2 -> 5;
            case 3 -> 46;
            case 4 -> 59;
            case 5 -> 18;
            case 6 -> 10;
            case 7 -> 43;
            case 8 -> 60;
            case 9 -> 58;
            case 10 -> 52;
            case 11 -> 34;
            case 12 -> 32;
            case 13 -> 57;
            case 14 -> 16;
            case 15 -> 51;
            case 16 -> 41;
            case 17 -> 38;
            case 18 -> 49;
            case 19 -> 23;
            case 20 -> 9;
            case 21 -> 48;
            case 22 -> 36;
            case 23 -> 33;
            case 24 -> 3;
            case 25 -> 44;
            case 26 -> 42;
            case 27 -> 54;
            case 28 -> 14;
            case 29 -> 37;
            case 30 -> 61;
            case 31 -> 12;
            case 32 -> 22;
            case 33 -> 53;
            case 34 -> 4;
            case 35 -> 40;
            case 36 -> 13;
            case 37 -> 17;
            case 38 -> 62;
            case 39 -> 39;
            case 40 -> 7;
            case 41 -> 63;
            case 42 -> 26;
            case 43 -> 11;
            case 44 -> 1;
            case 45 -> 28;
            case 46 -> 0;
            case 47 -> 29;
            case 48 -> 8;
            case 49 -> 45;
            case 50 -> 56;
            case 51 -> 47;
            case 52 -> 30;
            case 53 -> 21;
            case 54 -> 35;
            case 55 -> 2;
            case 56 -> 31;
            case 57 -> 24;
            case 58 -> 19;
            case 59 -> 55;
            case 60 -> 27;
            case 61 -> 50;
            case 62 -> 15;
            default -> 6;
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
        Rusherhack$130.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = h;
        h[0] = "x04Z2\\d*6\u0006(Ht)}\u0017,@r,'Z)Dg.}\u00ce";
        objectArray[1] = "uH\u0003?J\u0006uH\u0014cF\to\u0003\u0014}F\u001chrE%\u0014";
        objectArray[2] = "Y*7y\r#E05%\u00177U3~4\u0013?S6$y\u02d9";
        objectArray[3] = Boolean.TYPE;
        Rusherhack$130.i[3] = "java/lang/Boolean";
        objectArray[4] = Void.TYPE;
        Rusherhack$130.i[4] = "java/lang/Void";
        objectArray[5] = "\big\u0007Yo\bip[U`\u0012\"pEUu\u0015S%\u001a\f";
        objectArray[6] = Double.TYPE;
        Rusherhack$130.i[6] = "java/lang/Double";
        objectArray[7] = "\f0#p5\u0014\f04,9\u001b\u0016{429\u000e\u0011\ndjiI";
        objectArray[8] = "Pc\u001e\u001b=\rPc\tG1\u0002J(\tY1\u0017MYY\u0001a]";
        objectArray[9] = Float.TYPE;
        Rusherhack$130.i[9] = "java/lang/Float";
        objectArray[10] = "\na*v^\u0017\na=*R\u0018\u0010*=4R\r\u0017[om\u0002";
        objectArray[11] = "~<{\u001eI2b&yBS&r%2ST5t`yF^)e`YF^)e\fiC";
        objectArray[12] = ":1/)Pj&+-uJ~6(fdMm0m-qGq!m<~Rz{\u0006>bLk";
        objectArray[13] = ":\u0015m/L\u00001\u001a|`1\u0018\"\u001du)";
        objectArray[14] = "p_\u000bY\u001azp_\u001c\u0005\u0016uj\u0014\u001c\u001b\u0016`meHGE";
        objectArray[15] = "1d\u0017\u0000441d\u0000\\8;+/\u0000B8.,^R\u001c`j";
        objectArray[16] = "\truxd_\trb$hP\u00139b:hE\u0014H3e0\u0002";
        objectArray[17] = Integer.TYPE;
        Rusherhack$130.i[17] = "java/lang/Integer";
        objectArray[18] = "y`{\b-\u000ey`lT!\u0001c+lJ!\u0014dZ=\u0015y_";
        objectArray[19] = "8\bgAVM8\bp\u001dZB\"Cp\u0003ZW%2![\u000b\u0014";
        objectArray[20] = "\u0003|r\u0019%5\u0003|eE):\u00197e[)/\u001eF7\u0005qo";
        objectArray[21] = "OiSm4\u0007OiD18\bU\"D/8\u001dRS\u0016q`Z";
        objectArray[22] = "]fQ\r\u00120]fFQ\u001e?G-FO\u001e*@\\\u0013\u001bGi";
        objectArray[23] = "|p\u007f{\u001ao|ph'\u0016`f;h9\u0016uaJ8dG";
        objectArray[24] = "Q\u0016*{\u0002MQ\u0016='\u000eBK]=9\u000eWL,ma^\u0013";
        objectArray[25] = "V\u007fa(*BJect0VZf(e4^\\cr(9GP#Aj7UXau";
        objectArray[26] = "rdXjx-n~Z6b9~}\u0011'f1xxKj\u0455";
        objectArray[27] = "\u0000\u0005Ie\u001cz\u000b\nX*}t\u0000\u0001\\p";
        objectArray[28] = "\bWqhK-\b\u0007*\u0017\u001fTR\u0003,oElQ\u0001;(ukS[2'MhQLu\u0017";
        objectArray[29] = "\u0013\u0011T?SzEZIg2lK\u0010U]\u0002jC\u0011R4OiV\t)f\u0003v\\\u0016\u0010?Ky\u0012k";
        objectArray[30] = "A?\u0017d3VAoL\u001b\u0253/\u0015k\u0013%}RC9N$\r";
        objectArray[31] = "\u00027k}k<\u0002g0\u00020(\u001b=7n\u0002\u007f\\fi=Uy\u0004:lbj#\u0001:n\u0002";
        objectArray[32] = "\u0013\u001b\u001d<5nOW\u001e:RoO\u0017\u0019a>]\u0019SD?R`\u001b\u0001\u001a},7D\u0000\u0012\u00068lX\u0005\bfk2L\tymng\u001b\u0019Cco3\u001dkB70z_R\u001b\u007f?4\"";
        objectArray[33] = "G\u0000\u001f\u0010\u0013\"GPDo\u04c4[\u0013T\u001bQ]&E\u0006FP-`\u0013\bT\u0012\u00149[\u0007\u001ao";
        objectArray[34] = "=7W~<4=g\f\u0001\u01ceM3a\u00018pw=`U>";
        objectArray[35] = "OA98gBG\u001d+r\u001c\u0010AM&&KG\u001e\u0010}J F]Ir5d\fX_";
        objectArray[36] = "q8D\u0016nUqh\u001fi\u000b,ib\u001f\u0016j\u0017$9\u001a";
        objectArray[37] = "gnE\b\u0004\u0017g>\u001ew_\u0003~d\u0019\u001bmT9?GG:RacB\u0017\u0005\bdc@w";
        objectArray[38] = "MR\u0010hygM\u0002K\u0017\"sTXL{\u0010$\u0013\u0003\u0011.G\"K_\u0017wxxN_\u0015\u0017";
        objectArray[39] = "\u0012\u001b,\"xoJ\u00074;\u0016\u0555sA.%tr\u001d\u0017e8,";
        objectArray[40] = " *x+No z#T\u0015{9 $8'(}{yTN|\u007f!\u007f+\u0013+#/C";
        objectArray[41] = "\bIy\u0018|GL\u0003|\u000eL]Y\rd\u0016 o\u0004M4OL\u0004W\u00168\u0011s^R\u0016:qp[SMdN*^SO\u0004M/_\b\u0011;\u0017*_\nq9O5D\fN~\u001as\u00034L\u007f\u001b.^J\u0018tO!8\n\u001b>\u0010pGWLb\u001eL\u0006^KeM3[\t\u0017kqv^\r\u0012|IsATK\u0004J}ZD\f=\u00135U\nq";
        objectArray[42] = "Z\u0007r<\u0010aZW)CKuC\r./y&\u0007RrC\u0010r\u0005\fu<M%Y\u0002Ix\u001fzO\u0010p!Wu\u0001m";
        objectArray[43] = "%RHu,k%\u0002\u0013\nw\u007f<X\u0014fE-{\u0001C;\u0012opX\f0)\"+]s";
        objectArray[44] = "<6\u001c\u001f\u0014\u000f1=\u0001\u001ftY69\u0018O#\u000ennF\u001bt[7$MS\u000bI=d\u0019";
        objectArray[45] = "y\u0018~h\t-yH%\u0017R9`\u0012\"{`j$K\u007f\u0017\r2%\u0011=/\b-|HE";
        objectArray[46] = "Y\u001f;`|ZYO`\u001f'N@\u0015gs\u0015\u001d\u0004D:\u001f/H\u0003\u0017qz;AMK\u0000%$\u001a_\r8 ;C\u0006u";
        objectArray[47] = "\u00151\u000b3!b\u0005f\u0012.Sk\u001ab\u0014<\u00048J5LP=}\u0012`\u001d6\"5Eu";
        objectArray[48] = "]W#H(`\u000b\u0015cYBaSE8D\u00156\u000e\u0019g\u0011B2\fQ \u0010}uY\u0017g";
        objectArray[49] = "%!{T\u001c8c<+]%\u008a\u001ca!UF;$d>\f\u001fC'j%\u001cXz~\"*R%";
        objectArray[50] = "Y\u0001)k@yX\u0016zj~qRl,:\u0005fBP$f\u0017,";
        objectArray[51] = "\u000bM&<\ft\u000b\u001d}CW`\u0012Gz/e0P\u001c!C\u000fv\u0004E{=[}PJ\u001d";
        objectArray[52] = "\bwt\u001c\u0010\u001c\u0018 m\u0001b\u0015\u0007$k\u00135FVx?\u007f\f\u0003\u000f&b\u0019\u0013KX3";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "[X_k\u0007\u001dS\u0004M!|OUT@u+\u0018\u000b\u0000\u001f\u0019MQP\u0003C}\u0011\u001dS\u0005";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$130.i(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$130.h[n] = clazz = Class.forName(i[n]);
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
        Field field = Rusherhack$130.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$130.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = Rusherhack$130.i(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$130.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$130.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$130.e(clazz3, string2, clazz2)) != null) {
                    Rusherhack$130.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$130.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$130.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$130.j(1903902243101982L, 0L);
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
        Method method = Rusherhack$130.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$130.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = Rusherhack$130.i(l, l2);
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
                clazz3 = Rusherhack$130.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$130.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$130.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$130.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$130.j(1903902243101982L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$130.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$130.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$130.j(1903902243101982L, 0L);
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
            if (c == 'h' || c == '\u00f9' || c == 'u' || c == '\u00ca') {
                field = Rusherhack$130.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$130.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$130.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$130" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$130.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$130.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


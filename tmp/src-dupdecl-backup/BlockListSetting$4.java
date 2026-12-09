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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.AbstractCommand$5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class BlockListSetting$4
extends BlockListSetting {
    private final HashMap<class_2248, Integer> field432;
    public final /* synthetic */ Search invoke67;
    private static final long b;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final Object[] w;
    private static final String[] x;

    public int field94(class_2248 object) {
        long l = b ^ 0x7AC8EE18EC4DL;
        BlockListSetting$4 c_2568C5 = object2;
        Object object2 = object;
        Object object3 = object = c_2568C5;
        Object object4 = object2;
        return ((BlockListSetting$4)object3).field432.getOrDefault(object4, ((BlockListSetting$4)object3).invoke67.string66((class_2248)object4));
    }

    public BlockListSetting$4(Search module_1796C2, String string, String object2) {
        long l = b ^ 0x1CC8B5179D2L;
        BlockListSetting$4 c_2568C5 = object3;
        Object object3 = object2;
        object2 = c_2568C5;
        ((BlockListSetting$4)object2).invoke67 = module_1796C2;
        class_2248[] class_2248Array = new class_2248[2];
        class_2248Array[3 & 4] = class_2246.field_10316;
        class_2248Array[3 >> 1] = class_2246.field_10027;
        ((BlockListSetting$4)object2).field432 = new HashMap();
        ((ListSetting)object2).onChange(object -> {
            long l = b ^ 0x46518C87692DL;
            BlockListSetting$4 c_2568C5 = object2;
            Object object2 = object;
            object = c_2568C5;
            try {
                if (((BlockListSetting$4)object).invoke67.field411.isActive()) {
                    RusherhackImpl49.field381.invoke50().reloadChunks();
                }
            }
            catch (class_151 class_1512) {
                throw BlockListSetting$4.d(class_1512);
            }
        });
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public class_2248 deserializeElement(JsonElement object) {
        Object object2;
        Object object3;
        String string;
        long l;
        block14: {
            l = b ^ 0x523028ECC9F9L;
            string = Search.field608();
            BlockListSetting$4 c_2568C5 = object3;
            object3 = object;
            object = c_2568C5;
            try {
                try {
                    object2 = object3;
                    if (string == null) break block14;
                    if (!(object2 instanceof JsonObject)) return null;
                }
                catch (class_151 class_1512) {
                    throw BlockListSetting$4.d(class_1512);
                }
                object2 = object3;
            }
            catch (class_151 class_1513) {
                throw BlockListSetting$4.d(class_1513);
            }
        }
        JsonObject jsonObject = (JsonObject)object2;
        try {
            long unused0 = 0x6C882DF2CC144876L ^ l;
            if (!jsonObject.has("block")) {
                return null;
            }
        }
        catch (class_151 class_1514) {
            throw BlockListSetting$4.d(class_1514);
        }
        long unused1 = 0x3364EAC792391D2FL ^ l;
        object3 = super.deserializeElement(jsonObject.get("block"));
        try {
            if (object3 == null) {
                return null;
            }
        }
        catch (class_151 class_1515) {
            throw BlockListSetting$4.d(class_1515);
        }
        try {
            Object object4;
            try {
                object4 = jsonObject;
                if (string == null) return object3;
                long unused2 = 0x6D259433C046ED1CL ^ l;
                if (!object4.has("color")) return object3;
            }
            catch (class_151 class_1516) {
                throw BlockListSetting$4.d(class_1516);
            }
            long unused3 = 0x45B539480F7FAC65L ^ l;
            object4 = ((BlockListSetting$4)object).field432.put((class_2248)object3, jsonObject.get("color").getAsInt());
            return object3;
        }
        catch (class_151 class_1517) {
            throw BlockListSetting$4.d(class_1517);
        }
    }

    @Override
    public String[] getElementAttributes(class_2248 object) {
        long l = b ^ 0x4799640B1471L;
        BlockListSetting$4 c_2568C5 = object2;
        Object object2 = object;
        object = c_2568C5;
        try {
            if (object2 == null) {
                String[] stringArray = new String[2];
                long unused0 = 0x4A0AD8824D157396L ^ l;
                stringArray[3 & 4] = "Block";
                long unused1 = 0x66857B965E485810L ^ l;
                stringArray[3 >> 1] = "Color";
                return stringArray;
            }
        }
        catch (class_151 class_1512) {
            throw BlockListSetting$4.d(class_1512);
        }
        int n = ((BlockListSetting$4)object).field94((class_2248)object2);
        String[] stringArray = new String[2];
        stringArray[3 >> 2] = ((BlockListSetting)object).getElementDisplayName((class_2248)object2);
        stringArray[3 & 5] = Integer.toHexString(n);
        return stringArray;
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = b ^ 0x5B45F8E711F5L;
        BlockListSetting$4 c_2568C5 = iFeature;
        IFeature iFeature = iHideable;
        iHideable = c_2568C5;
        long unused0 = 0x194DAC2E74A3B067L ^ l;
        long unused1 = 0x22E5132C2FB4D25AL ^ l;
        return new AbstractCommand$5((BlockListSetting$4)iHideable, (AbstractCommand)iFeature, "add", "Adds a block to the list");
    }

    public boolean field556(class_2248 object) {
        BlockListSetting$4 c_2568C5 = object2;
        Object object2 = object;
        object = c_2568C5;
        return super.add(object2);
    }

    @Override
    public void clear() {
        long l = b ^ 0x6A6F2497941FL;
        BlockListSetting$4 c_2568C5 = this;
        c_2568C5.field432.clear();
        super.clear();
    }

    @Override
    public void reset(boolean bl) {
        BlockListSetting$4 c_2568C5;
        long l = b ^ 0xFCB6DF78DD1L;
        boolean bl2 = bl;
        BlockListSetting$4 c_2568C52 = c_2568C5 = this;
        super.reset(bl2);
        c_2568C52.field432.clear();
    }

    @Override
    public JsonElement serializeElement(class_2248 class_22482) {
        long l = b ^ 0x78B0EFC0FCDL;
        BlockListSetting$4 c_2568C5 = c_2568C52;
        JsonElement jsonElement = super.serializeElement(class_22482);
        BlockListSetting$4 c_2568C52 = new JsonObject();
        long unused0 = 0xFE0D43EAF37B224L ^ l;
        BlockListSetting$4 c_2568C53 = c_2568C52;
        long unused1 = 0x78140D176FA0EC9DL ^ l;
        BlockListSetting$4.h("Y", (Object)c_2568C53, (Object)BlockListSetting$4.h("\u00fa", "block", (long)-6134244273432355809L, (long)l), (Object)jsonElement, (long)-6134644290873867396L, (long)l);
        BlockListSetting$4.h("Y", (Object)c_2568C53, (Object)BlockListSetting$4.h("\u00fa", "HNGNY", (long)-6135635368194543557L, (long)l), (Object)BlockListSetting$4.h("\u00fa", (int)BlockListSetting$4.h("Y", (Object)c_2568C5, (Object)class_22482, (long)-6134381903528982227L, (long)l), (long)-6137387811983156414L, (long)l), (long)-6134160801941883854L, (long)l);
        return c_2568C53;
    }

    public void field608(class_2248 object, int n) {
        block6: {
            long l = b ^ 0x232BB8251F7CL;
            String string = Search.field608();
            BlockListSetting$4 c_2568C5 = object2;
            Object object2 = object;
            object = c_2568C5;
            try {
                Object object3;
                try {
                    object3 = object;
                    if (string != null) {
                        if (((BlockListSetting$4)object3).field556((class_2248)object2)) {
                        }
                    }
                    break block6;
                }
                catch (class_151 class_1512) {
                    throw BlockListSetting$4.d(class_1512);
                }
                object3 = ((BlockListSetting$4)object).field432.put((class_2248)object2, n);
            }
            catch (class_151 class_1513) {
                throw BlockListSetting$4.d(class_1513);
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 d(class_151 class_1512) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6BCD;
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
                throw new RuntimeException("org/rusherhack/client/impl/BlockListSetting$4", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = BlockListSetting$4.n[n2].getBytes("ISO-8859-1");
            BlockListSetting$4.o[n2] = BlockListSetting$4.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockListSetting$4.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BlockListSetting$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (x[n3] != null) {
            return n3;
        }
        Object object = w[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 57;
            case 2 -> 55;
            case 3 -> 28;
            case 4 -> 63;
            case 5 -> 34;
            case 6 -> 13;
            case 7 -> 31;
            case 8 -> 6;
            case 9 -> 40;
            case 10 -> 33;
            case 11 -> 42;
            case 12 -> 37;
            case 13 -> 44;
            case 14 -> 19;
            case 15 -> 58;
            case 16 -> 11;
            case 17 -> 16;
            case 18 -> 56;
            case 19 -> 36;
            case 20 -> 49;
            case 21 -> 8;
            case 22 -> 12;
            case 23 -> 22;
            case 24 -> 15;
            case 25 -> 1;
            case 26 -> 62;
            case 27 -> 48;
            case 28 -> 27;
            case 29 -> 50;
            case 30 -> 20;
            case 31 -> 2;
            case 32 -> 35;
            case 33 -> 41;
            case 34 -> 17;
            case 35 -> 25;
            case 36 -> 24;
            case 37 -> 3;
            case 38 -> 14;
            case 39 -> 26;
            case 40 -> 45;
            case 41 -> 52;
            case 42 -> 54;
            case 43 -> 10;
            case 44 -> 32;
            case 45 -> 4;
            case 46 -> 59;
            case 47 -> 30;
            case 48 -> 9;
            case 49 -> 18;
            case 50 -> 29;
            case 51 -> 60;
            case 52 -> 5;
            case 53 -> 38;
            case 54 -> 46;
            case 55 -> 21;
            case 56 -> 7;
            case 57 -> 39;
            case 58 -> 61;
            case 59 -> 53;
            case 60 -> 47;
            case 61 -> 51;
            case 62 -> 23;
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
        BlockListSetting$4.x[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = w;
        w[0] = "5H IG\r)R\"\u0015]\u00199Qi\u0004Y\u0011?T3I\\\u0015*Vi\u0118";
        objectArray[1] = "U3\u000e`\u0015PU3\u0019<\u0019_Ox\u0019\"\u0019JH\tH|L\u0001";
        objectArray[2] = Boolean.TYPE;
        BlockListSetting$4.x[2] = "java/lang/Boolean";
        objectArray[3] = "\u0004Eh\n&F\u0004E\u007fV*I\u001e\u000e\u007fH*\\\u0019\u007f.\u0016\u007f\u0019";
        objectArray[4] = "\u0017/-\u000e/\u0006\u000b5/R5\u0012\u001b6dC2\u0001\u001ds9E)\u0007\u00113-\u000e\u0011\u001a\u000b)\u0019E)\u0007\u00113-";
        objectArray[5] = "7#\u0002Is\r)+\u0018\u0006;\r3!\u0000A2\u0016s\u0001\u001bF.\r0'\u0006";
        objectArray[6] = "`m;y)9\u0015M0v8vhU#q1?\u0000";
        objectArray[7] = "b#!ew\u001cn+ .>\u0014r#\"eZ\u0000n\"\t'u\u001ed\"8";
        objectArray[8] = "hLB\"aHdDCi(@xLA\"LTdM`nlBhW";
        objectArray[9] = "\"2\u0006Uit)=\u0017\u001a\u0014l::\u001eS";
        objectArray[10] = "\u0013]=^Vy\u0018R,\u00116`\u0014^.M";
        objectArray[11] = Void.TYPE;
        BlockListSetting$4.x[11] = "java/lang/Void";
        objectArray[12] = "f\t\u000eKZ\u0003m\u0006\u001f\u0004=\u0001x\r\u001fO\u0006";
        objectArray[13] = Integer.TYPE;
        BlockListSetting$4.x[13] = "java/lang/Integer";
        objectArray[14] = "s|\\aHhof^=R|\u007fe\u0015,Uoy N;Sqo m*HnuaU";
        objectArray[15] = "Ss\u0004O>sOi\u0006\u0013$g_jM\u0002#tY/\u0016\u0015%jO/0\u0015>oRf6\u0015%jO";
        objectArray[16] = "$DEPh+:L_\u001f\u000e?=M~P6";
        objectArray[17] = "f*d}!\u0001f*s!-\u000e|as?-\u001b{\u0010!f}";
        objectArray[18] = "\b^I\u0014bC\u0014DKHxW\u0004G\u0000Y|_\u0002BZ\u0014y[\u0017@\u0000\u034a";
        objectArray[19] = "\u0006%\u001eAT\u0014\r*\u000f\u000e5\u001a\u0006!\u000bT";
        objectArray[20] = "X\u001a7z/~D\u00005&5jT\u0003~71bR\u0006$z\u0402";
        objectArray[21] = "\"J5x=y>P7$'m.S|5#e(V&x\u0176";
        objectArray[22] = "\u0006Dsc`1\u001a^q?z%\n]:.~-\fX`c{)\u0019Z:\u027e";
        objectArray[23] = "\u0016c\"n\u001d\u0005\ny 2\u0007\u0011\u001azk#\u0003\u0019\u001c\u007f1n\u000e\u0000\u0010?6%\u001b\u0004\u0010\u007f\"n-\u001c\u0016r.\f\u0006\u0003\rB 4\u001b\u0019\u0017v";
        objectArray[24] = "\u0006=\u001a7\u0017\u0015\u0014!Oog\u0000\u0001'b*+\u0002\u00022X4\u001bo\u0000\"Ai\u001b\u0001\u00059W>g\u0003\u0015?\u001c,\t\u0006\u000e)KP\u000b\u0016\bbY>\u000e\r\u001e5%";
        objectArray[25] = "'1\u00169\fd70N}1\u023aK!Dx\u000b}*&K9L\u0006";
        objectArray[26] = "is\u0014\u0003Zo$aN\u0002 *0j\f\bg:Y?\u0015\u001aJ%:4I\u0005@Tis\u0014\u0003Zo$aN\u0002 ";
        objectArray[27] = "$\u007fPkm\b4*PZ`1&\"T4tT&u\u00139\fZu#\u0003\"iZ\"d\u000eZ";
        objectArray[28] = "\r0p=. \u001dep\f\u02db\u0019\u000f'6e$r\no3u";
        objectArray[29] = "+\u0018\u0014dh;9\u0004A<\u0018*%\u0013By\u0018~'DRg|# \u0013M\u0003";
        objectArray[30] = "\u001c|{M!F\u001b;k\u0018\u001fHGh\u007f\u0011H\u001f\u001e>\"C\u001f\u001fOgv@dD\u0018? ";
        objectArray[31] = ")\u0011+^Sn9D+o^:;\u0019l\u000e[3!\u0006{\"V:%\u0019p\u00132j.\u0015s\u001f\u000fmz\u0019{o\u000b>\"\u0019+\u0014PizO\u0016";
        objectArray[32] = "gMd5\u0003\u001d*_>4yG1L_:\u001d[:007\u0006L&S;k\u0019FW";
        objectArray[33] = "W\u0006<\u0007It\r\u0006>\b7t\u0005UG\u0007LsQ\u0003,^Z'\u00039zWVx\u0019\u0004}\u0003Zpi\u0006!\u0003Ny\r[&TQ\u001d";
        objectArray[34] = "\u000f[~\u0003|B^\t)QM\u0018R!uT+\u0010Yj._(FI\fx\u0005uO4Q$VsN\t\u0000v\u0001!\u007f";
        objectArray[35] = "<}\"lA5,(\"][a/yv9A~8U{0Ea3d\u001fdIn8%d?\u001e6n\u0018\"3Ai%%%gMaU";
        objectArray[36] = "i\u000fu\f\u0014\u001exXw\u0014\u007f\u001dkNF\u0011\u0012\u0017kTw9\u001e\t~Vb\u00049\u001bc_\u000bL\u0016\u0010k\u000fp\u0017AH=25\u000e\u0011J<Yl\u0018E\u0018\u0006";
        objectArray[37] = "qR\u0016^Mot\u001a\u0013N&\u03e0\u001aN\u0017S\u001ctf[\u001dXE";
        objectArray[38] = "G\u0007\u0010\u001fOuBO\u0015\u000f$\u0294,L\u0002\u0014I#W\u0017UL\u001f\u001e\u001d\u0011\u0014\u001cU}\u0016M\u000b\u0016$";
        objectArray[39] = "\u007f\u007f\n\u0003\u0019ux8\u001aV'{$k\u000e_p,}>P\f',,d\u0007\u000e\\w{<Q";
        objectArray[40] = "~X\u001eZn#$X\u001cU\u0010#,\u000b=\u001ew2-\u001d\u0019\u0015\u0010t;\t]^{--]\u000fd/p+V\u0007\u0015j8}\u000ee[vp9\u0003\u0001\u0006q'&g";
        objectArray[41] = "S=i\u0000W\u0002T2(G,\u0019Pi0S@(]p1YWc\u0002kmCH\u0007_l:\\,";
        objectArray[42] = "iMv41oy\u0018v\u0005\u04baV9A)hm-b\u0016q>PopW';(.\u007f\u0019%\u0005";
        objectArray[43] = "\u001f\u001fuH\u0001p\u000fJuy\u0465I\u001c\u001cw\u001e\u00103\u000e\u0000\"F";
        objectArray[44] = "?\u000bv\u0007 g8_z\u000fP5o\u0019^\u0019\u0011<~e&\u0006/0s\u0006-Z0:\u0002";
        objectArray[45] = "c7\u001c%`\u000bsb\u001c\u0014\u013123;Cy<Ihl\u001b/\u0001\u0003n-Keb\b22A\u0014";
        objectArray[46] = "+84\u0018>q.p1\bU\u0555@t4\u001fm +-\"K?\u001a";
        objectArray[47] = "[oH)Od\\<\u001d\u007f012=Y\u007f\b'YdO+Z\u001d\fxL)\nvUn\u0018{0";
        objectArray[48] = "V\u007f\u000e\u00061:F*\u000e7?nCWWZ5nYfzK,y^pNK=x?#ZU=>Dx\r\rk\u0003\u0003x^P2xB$OWP";
        objectArray[49] = "_\u0015z@9T\u0005\u0015xOGR\fV\u0001@<SY\u0010j\u0019*\u0007\u000b*<\u0010&X\u0011\u0017;D*Pa";
        objectArray[50] = ":Z7:}vwHm;\u00071mg?,\\1pF43\u0007|nX8-dw2G2\\96d\u001fh7` 0MR";
        objectArray[51] = "w\u0018oSy7\u007fO~P\u0002g\u001eKf@:qu\u0012p\u0014hK \u000es\u00168 y\u0018'D\u0002";
        objectArray[52] = "\u0012i$>|\u001aHi&1\u0002\u0013E-_>y\u001d\u0014l4goIFVfp}\u001f\u0012.'\u007f3\u001d,";
        objectArray[53] = "F*'X\u0012\u0006V+\u007f\u001c/\u03ac*8;EPYH(:\u001d\u0014";
        objectArray[54] = "at^\b?[t~UQOFtGQN.Yb\u000e\u0003B0K1vBM~I\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[55] = "\u000fd\u0000\u007f.w\u001dxU'^u\u0018~?t'i\\~Qq<\u007f\u000b\u0002Sa:4\u0019lVz,cenF|gq\u000bk]j0\r";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BlockListSetting$4.m(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                BlockListSetting$4.w[n] = clazz = Class.forName(x[n]);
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
        Field field = BlockListSetting$4.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BlockListSetting$4.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = BlockListSetting$4.m(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = x[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockListSetting$4.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockListSetting$4.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockListSetting$4.g(clazz3, string2, clazz2)) != null) {
                    BlockListSetting$4.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockListSetting$4.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockListSetting$4.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockListSetting$4.n(1395277897717419L, 0L);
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
        Method method = BlockListSetting$4.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BlockListSetting$4.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = BlockListSetting$4.m(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = x[n];
                int n3 = string2.indexOf(8);
                clazz3 = BlockListSetting$4.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockListSetting$4.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockListSetting$4.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockListSetting$4.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockListSetting$4.n(1395277897717419L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockListSetting$4.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockListSetting$4.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockListSetting$4.n(1395277897717419L, 0L);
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
            if (c == 'Q' || c == '\u00da' || c == 'B' || c == '\u00e0') {
                field = BlockListSetting$4.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BlockListSetting$4.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BlockListSetting$4.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite h(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BlockListSetting$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BlockListSetting$4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockListSetting$4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T h(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
}


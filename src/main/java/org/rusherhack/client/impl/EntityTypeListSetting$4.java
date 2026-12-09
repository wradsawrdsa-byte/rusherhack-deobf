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
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AbstractCommand$6;
import org.rusherhack.client.impl.Search;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeListSetting$4
extends EntityTypeListSetting {
    private final HashMap<class_1299<?>, Integer> field96;
    public final /* synthetic */ Search string58;
    private static final long b;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final Object[] w;
    private static final String[] x;

    public void field607(class_1299<?> object, int n) {
        block6: {
            long l = b ^ 0x44796566F058L;
            String string = Search.field608();
            EntityTypeListSetting$4 c_5A93B8 = object2;
            Object object2 = object;
            object = c_5A93B8;
            try {
                Object object3;
                try {
                    object3 = object;
                    if (string != null) {
                        if (((EntityTypeListSetting$4)object3).field280((class_1299)object2)) {
                        }
                    }
                    break block6;
                }
                catch (class_151 class_1512) {
                    throw EntityTypeListSetting$4.d(class_1512);
                }
                object3 = ((EntityTypeListSetting$4)object).field96.put((class_1299<?>)object2, n);
            }
            catch (class_151 class_1513) {
                throw EntityTypeListSetting$4.d(class_1513);
            }
        }
    }

    @Override
    public String[] getElementAttributes(class_1299<?> object) {
        long l = b ^ 0x1961327AAA5CL;
        EntityTypeListSetting$4 c_5A93B8 = object2;
        Object object2 = object;
        object = c_5A93B8;
        try {
            if (object2 == null) {
                String[] stringArray = new String[2];
                long unused0 = 0x630600F2CE4D5999L ^ l;
                stringArray[5 >> 3] = "Entity Type";
                long unused1 = 0x107313DA1BBF531AL ^ l;
                stringArray[5 >> 2] = "Color";
                return stringArray;
            }
        }
        catch (class_151 class_1512) {
            throw EntityTypeListSetting$4.d(class_1512);
        }
        int n = ((EntityTypeListSetting$4)object).field127((class_1299)object2);
        String[] stringArray = new String[2];
        stringArray[2 & 5] = ((EntityTypeListSetting)object).getElementDisplayName((class_1299)object2);
        stringArray[3 & 5] = Integer.toHexString(n);
        return stringArray;
    }

    public int field127(class_1299<?> object) {
        long l = b ^ 0x6B7D2FBD08DDL;
        EntityTypeListSetting$4 c_5A93B8 = object2;
        Object object2 = object;
        object = c_5A93B8;
        return ((EntityTypeListSetting$4)object).field96.getOrDefault(object2, ((EntityTypeListSetting$4)object).string58.field569.getValueRGB());
    }

    @Override
    public JsonElement serializeElement(class_1299<?> class_12992) {
        long l = b ^ 0x545A77CFAA2DL;
        EntityTypeListSetting$4 c_5A93B8 = c_5A93B82;
        JsonElement jsonElement = super.serializeElement(class_12992);
        EntityTypeListSetting$4 c_5A93B82 = new JsonObject();
        long unused0 = 0x5AE7AFB777C5C785L ^ l;
        EntityTypeListSetting$4 c_5A93B83 = c_5A93B82;
        long unused1 = 0x95EEA85A45D33F2L ^ l;
        EntityTypeListSetting$4.h("e", (Object)c_5A93B83, (Object)EntityTypeListSetting$4.h("\u00cb", "LZ]]]Mv@PDL", (long)-2581221678056838009L, (long)l), (Object)jsonElement, (long)-2580741512174440825L, (long)l);
        EntityTypeListSetting$4.h("e", (Object)c_5A93B83, (Object)EntityTypeListSetting$4.h("\u00cb", ", # =", (long)-2580568337406517509L, (long)l), (Object)EntityTypeListSetting$4.h("\u00cb", (int)EntityTypeListSetting$4.h("e", (Object)c_5A93B8, class_12992, (long)-2581100922599595841L, (long)l), (long)-2581284678002727442L, (long)l), (long)-2584834683209066421L, (long)l);
        return c_5A93B83;
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = b ^ 0x5B114321C2E8L;
        EntityTypeListSetting$4 c_5A93B8 = iFeature;
        IFeature iFeature = iHideable;
        iHideable = c_5A93B8;
        long unused0 = 0x1EF82E4C2D731A06L ^ l;
        long unused1 = 0x242F4286DE1DB74CL ^ l;
        return new AbstractCommand$6((EntityTypeListSetting$4)iHideable, (AbstractCommand)iFeature, "HPM", StringCapture.$("Adds an entity type to the list"));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public class_1299<?> deserializeElement(JsonElement object) {
        Object object2;
        Object object3;
        String string;
        long l;
        block14: {
            l = b ^ 0x7804AE6A9A53L;
            string = Search.field608();
            EntityTypeListSetting$4 c_5A93B8 = object3;
            object3 = object;
            object = c_5A93B8;
            try {
                try {
                    object2 = object3;
                    if (string == null) break block14;
                    if (!(object2 instanceof JsonObject)) return null;
                }
                catch (class_151 class_1512) {
                    throw EntityTypeListSetting$4.d(class_1512);
                }
                object2 = object3;
            }
            catch (class_151 class_1513) {
                throw EntityTypeListSetting$4.d(class_1513);
            }
        }
        JsonObject jsonObject = (JsonObject)object2;
        try {
            long unused0 = 0x3BF685F5B5BBCDD9L ^ l;
            if (!jsonObject.has("LZ]]]Mv@PDL")) {
                return null;
            }
        }
        catch (class_151 class_1514) {
            throw EntityTypeListSetting$4.d(class_1514);
        }
        long unused1 = 0x4AFD8ACC416CD432L ^ l;
        object3 = super.deserializeElement(jsonObject.get("entity_type"));
        try {
            if (object3 == null) {
                return null;
            }
        }
        catch (class_151 class_1515) {
            throw EntityTypeListSetting$4.d(class_1515);
        }
        try {
            Object object4;
            try {
                object4 = jsonObject;
                if (string == null) return object3;
                long unused2 = 0x4ABE3839C7B20661L ^ l;
                if (!object4.has(InputBuilder.$("J[E[["))) return object3;
            }
            catch (class_151 class_1516) {
                throw EntityTypeListSetting$4.d(class_1516);
            }
            long unused3 = 0xCFD97619E2F16E2L ^ l;
            object4 = ((EntityTypeListSetting$4)object).field96.put((class_1299<?>)object3, jsonObject.get(StringCapture.$(", # =")).getAsInt());
            return object3;
        }
        catch (class_151 class_1517) {
            throw EntityTypeListSetting$4.d(class_1517);
        }
    }

    @Override
    public void reset(boolean bl) {
        EntityTypeListSetting$4 c_5A93B8;
        long l = b ^ 0xF9FD6315ECCL;
        boolean bl2 = bl;
        EntityTypeListSetting$4 c_5A93B82 = c_5A93B8 = this;
        super.reset(bl2);
        c_5A93B82.field96.clear();
    }

    public EntityTypeListSetting$4(Search module_1796C2, String string, String object) {
        EntityTypeListSetting$4 c_5A93B8 = object2;
        Object object2 = object;
        object = c_5A93B8;
        ((EntityTypeListSetting$4)object).string58 = module_1796C2;
        Object object3 = object;
        ((EntityTypeListSetting$4)object3).field96 = new HashMap();
    }

    public boolean field280(class_1299<?> object) {
        EntityTypeListSetting$4 c_5A93B8 = object2;
        Object object2 = object;
        object = c_5A93B8;
        return super.add(object2);
    }

    @Override
    public void clear() {
        long l = b ^ 0x6A3B9F514702L;
        EntityTypeListSetting$4 c_5A93B8 = this;
        c_5A93B8.field96.clear();
        super.clear();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6891;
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
                throw new RuntimeException("org/rusherhack/client/impl/EntityTypeListSetting$4", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = EntityTypeListSetting$4.n[n2].getBytes("ISO-8859-1");
            EntityTypeListSetting$4.o[n2] = EntityTypeListSetting$4.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityTypeListSetting$4.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/EntityTypeListSetting$4" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 47;
            case 1 -> 57;
            case 2 -> 63;
            case 3 -> 54;
            case 4 -> 60;
            case 5 -> 3;
            case 6 -> 31;
            case 7 -> 24;
            case 8 -> 56;
            case 9 -> 17;
            case 10 -> 40;
            case 11 -> 25;
            case 12 -> 36;
            case 13 -> 30;
            case 14 -> 41;
            case 15 -> 32;
            case 16 -> 15;
            case 17 -> 46;
            case 18 -> 44;
            case 19 -> 43;
            case 20 -> 38;
            case 21 -> 45;
            case 22 -> 62;
            case 23 -> 8;
            case 24 -> 42;
            case 25 -> 16;
            case 26 -> 49;
            case 27 -> 52;
            case 28 -> 55;
            case 29 -> 28;
            case 30 -> 18;
            case 31 -> 4;
            case 32 -> 11;
            case 33 -> 34;
            case 34 -> 48;
            case 35 -> 35;
            case 36 -> 51;
            case 37 -> 33;
            case 38 -> 19;
            case 39 -> 58;
            case 40 -> 29;
            case 41 -> 2;
            case 42 -> 53;
            case 43 -> 26;
            case 44 -> 14;
            case 45 -> 59;
            case 46 -> 37;
            case 47 -> 9;
            case 48 -> 27;
            case 49 -> 39;
            case 50 -> 22;
            case 51 -> 12;
            case 52 -> 23;
            case 53 -> 1;
            case 54 -> 5;
            case 55 -> 6;
            case 56 -> 50;
            case 57 -> 7;
            case 58 -> 20;
            case 59 -> 13;
            case 60 -> 0;
            case 61 -> 10;
            case 62 -> 21;
            default -> 61;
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
        EntityTypeListSetting$4.x[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = w;
        w[0] = "\u0014\"\u0010#\u0012i\u0018*\u0011h[a\u0004\"\u0013#?u\u0018#2o\u001fc\u00149";
        objectArray[1] = "8{.qx93t?>\u0005! s6w";
        objectArray[2] = "\u00108\u0018=\">\u001b7\trB'\u0017;\u000b.";
        objectArray[3] = Void.TYPE;
        EntityTypeListSetting$4.x[3] = "java/lang/Void";
        objectArray[4] = "X!Az]tS.P5:vF%P~\u0001";
        objectArray[5] = Integer.TYPE;
        EntityTypeListSetting$4.x[5] = "java/lang/Integer";
        objectArray[6] = ":+\u0019?h%&1\u001bcr162Prv907\n?{ <w\u000bes<&w7\u007fj%!\u001b\u000bxv40+";
        objectArray[7] = "\u0018:\u0001w\u001f\u0001\u0004 \u0003+\u0005\u0015\u0014#H:\u0001\u001d\u0012&\u0012w\u0004\u0019\u0007$H\u0238";
        objectArray[8] = "<\u0017C^%F<\u0017T\u0002)I&\\T\u001c)\\!-\u0006Bq\u0016";
        objectArray[9] = "`3\r\u0012%>l;\fYl6p3\u000e\u0012\b\"l2%P'<f2\u0014";
        objectArray[10] = "3{e\u001e)J/agB3^?b,S4M9'a_6R=gf\u001e:M;|oU5KrZvB2Q;Jc@/J.l";
        objectArray[11] = "P\u0007o^mRN\u000fu\u0011\u000bFI\u000eT^3";
        objectArray[12] = Boolean.TYPE;
        EntityTypeListSetting$4.x[12] = "java/lang/Boolean";
        objectArray[13] = "\u001f~IJl\u0014\u0003dK\u0016v\u0000\u0013g\u0000\u0007r\b\u0015bZJw\f\u0000`\u0000\u0314";
        objectArray[14] = "\u000bT>\u0002\fN\u000bT)^\u0000A\u0011\u001f)@\u0000T\u0016n{\u0019P";
        objectArray[15] = "F2?1\u001bzM=.~ztF6*$";
        objectArray[16] = "/<\u0004xQ03&\u0006$K$#%M5O,% \u0017xB5)`\u00103W1) \u0004x`*,!\u0011\u0005F14'\r1";
        objectArray[17] = "\u0001NoE\"\u0006\u001dTm\u00198\u0012\rW&\b<\u001a\u000bR|E1\u0003\u0007\u0012{\u000e$\u0007\u0007RoE\u0015\u001d\u001aU|\u0012\u0004\n\u001eYD\u0002#\u0007=Y|\u001f9\u001d\t";
        objectArray[18] = "\u0001<\u0007C\u0015bt\u001c\fL\u0004-\t\u0004\u001fK\rda";
        objectArray[19] = "W_e*`\u0010W\u0019>$\u001a\u0019\u0005\\C=V\u001b\u0006Iy#fv\u0001O}&#\u001f\u0004\u001e8+\u001a\u001f\u0007Ye~s\u001aV\u001chGs\u0019\u0011A=.vHTL\u0004";
        objectArray[20] = "\rwLs'\u0012V-\nf\\Q_)\rq\u001bA6v\u0002xfAJ&Kp'/\rwLs'\u0012V-\nf\\";
        objectArray[21] = "\u001a'|w-JZos=Q\u0146&jil<\u000e@j/72";
        objectArray[22] = "\u0003@V\u0015\u0006!C\bY_z\u0275?\u000f^\f\u0010{\u000eBM\u0011\u000b\u001f\u000fN\fQ\u001ceMH\rRz";
        objectArray[23] = "*\u0001\n\"*A|I\u0003~S\r\u0016OP,.GfI\u001d+S_+]\u0010&#YfZm";
        objectArray[24] = "h\u0016^[\feoG\u001fFooo\u000b<R\u000b}o--qo;p\u0013XU\u0013k9\u001b\u0019;";
        objectArray[25] = "{F(Y;[;\u000e'\u0013G\u010bG\t @-\u0001vD3]6e|F&\u0019)\u0019,\u000f.XG";
        objectArray[26] = "t\u0004)\r\u00158tBr\u0003o5/\u0016!\u001aod!\u001b4\u0007V87\u0014&`";
        objectArray[27] = "\u000b8kp]tPb-e&(V~\tvB4]\u0002lmBs^~<$J20";
        objectArray[28] = "\u001e0/oQ2\u00140v\u0004\\c\u0011Ro9Yr\u001b\"it^\u000fC+{5TrB(-955\u00172mc\fi\u0001=\u007f\u0004";
        objectArray[29] = "\u000bmfoqXF7oj\u0011\u04c6:d`6qW_c1wl";
        objectArray[30] = "}Hq\u001eT@{\u0019aJj\u0014B\u000e.B\u0017^2\bcEjF\u007f\u001cnH\u001a@2\u001b\u0013";
        objectArray[31] = "\\\u007f)No\r\u001c7&\u0004\u0013\u0208`< SvS\fqzZs";
        objectArray[32] = "\u0011:\u0000} \u000fQr\u000f7\\]@3\u0007}=XI)\u0018j\u0011U@-\u0007a 1\u00131\u00006=L\u00122V:\\\fO+\u0000cmA\\6\u001b\u0007";
        objectArray[33] = "f)v\u0002j\u001b|=4A\u0015\u0014a%\u0002Xx\u001ea?3pt\u0000t=&MS\u0012i4O\u0001w\u0018f=~Ld\u0005}Y1\u0001y\u0006j)7L~{";
        objectArray[34] = "\th]yjT\u0003h\u0004\u0012g\u0005\u0006R\u0019uv\u0004\u0010v\u0012\u0012pT\u0006w\u0005bv\u0019\u0001\nZmv\u0000Z1\u000fqt\nj0\trr\u000eSl\u001f}`i";
        objectArray[35] = "25$\u0014ZSr}+^&\u0016c=/\u0007B\f|*\u0003\nK\bc!2n\u001b\u000fm-*_V\u001cp6NP_\u0007?&3Q\\Q3G";
        objectArray[36] = "%c\tE,\u0016$`_IM\u0004vf*\u000f\f\rg\u001aX\u0006)Quf\bO!\u0010\u001b";
        objectArray[37] = "fI}.Y9+\u0013t+9\u051aWT''D3'Rj 9";
        objectArray[38] = "6/U\u001a7\u0004</\fq<T)M\u0015L?D3=\u0013\u000189k4\u0001@2Dj7WLS";
        objectArray[39] = "i?r^\tb2e4Kr#5E#A)#(d(^rd at_\u000e4ii51\fb>x(A\n/9\u0005";
        objectArray[40] = "~w\u0013\\ 1twJ7$ef\u0015S\n(q{eUG/\f-i\u001d\t\"voo\u001c\nD";
        objectArray[41] = "\u0011\u0002\u000b\u000bk2QJ\u0004A\u0017c@\f,\u0015zi@\u0016\u001d8kpW\u0011\u000b\fkaVp\\\u0013tfIA\u0011\u0000i}-\u001b\u0018\u0018-~FKX\u001et\f";
        objectArray[42] = "xm\u0001%]:8%\u000eo!hDvZ!Ek{c\u000e=D\u0004-.\u0015;N;8z\t:!";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "\u0019We>\b(\u0019\u0011>0r6[T\u0004:\u001d7G\u0011m?LrJ(m<\u000b/\u001fAhmN\"&Ak*\u0013wOD:o\u001eN";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EntityTypeListSetting$4.m(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                EntityTypeListSetting$4.w[n] = clazz = Class.forName(x[n]);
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
        Field field = EntityTypeListSetting$4.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EntityTypeListSetting$4.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = EntityTypeListSetting$4.m(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = x[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeListSetting$4.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeListSetting$4.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeListSetting$4.g(clazz3, string2, clazz2)) != null) {
                    EntityTypeListSetting$4.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeListSetting$4.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeListSetting$4.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeListSetting$4.n(1062814053428797L, 0L);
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
        Method method = EntityTypeListSetting$4.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EntityTypeListSetting$4.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = EntityTypeListSetting$4.m(l, l2);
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
                clazz3 = EntityTypeListSetting$4.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeListSetting$4.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeListSetting$4.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeListSetting$4.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeListSetting$4.n(1062814053428797L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeListSetting$4.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeListSetting$4.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeListSetting$4.n(1062814053428797L, 0L);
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
            if (c == 'l' || c == '\u00ee' || c == 'F' || c == 'o') {
                field = EntityTypeListSetting$4.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EntityTypeListSetting$4.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EntityTypeListSetting$4.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite h(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/EntityTypeListSetting$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeListSetting$4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityTypeListSetting$4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


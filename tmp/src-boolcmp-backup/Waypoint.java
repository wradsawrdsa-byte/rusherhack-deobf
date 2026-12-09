/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.api.system.waypoint;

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
import net.minecraft.class_243;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Waypoint
implements INamed,
JsonSerializable {
    private class_243 field272;
    private String field141;
    private boolean R;
    private String field44;
    private Dimension field78;
    private static Setting[] field597;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public Waypoint(String string, String string2, class_243 class_2432, Dimension object) {
        long l = a ^ 0x63BBC99E4158L;
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        Setting[] settingArray = Waypoint.invoke53();
        Object object3 = object;
        Object object4 = object;
        ((Waypoint)object).R = 5 >> 2;
        ((Waypoint)object4).field141 = string;
        ((Waypoint)object4).field44 = string2;
        ((Waypoint)object3).field272 = class_2432;
        ((Waypoint)object3).field78 = object2;
        Setting[] settingArray2 = settingArray;
        try {
            if (Setting.string140()) {
                Waypoint.b("q", (Object)new Setting[3], (long)5159092348535042793L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw Waypoint.a(class_1512);
        }
    }

    public void setEnabled(boolean bl) {
        long l = a ^ 0x72057A321581L;
        boolean bl2 = bl;
        Waypoint waypoint = this;
        waypoint.R = bl2;
    }

    public class_243 getPos() {
        long l = a ^ 0x7137DB030160L;
        return this.field272;
    }

    @Override
    public String getName() {
        long l = a ^ 0x22110CD29BEEL;
        return this.field141;
    }

    public String getServer() {
        long l = a ^ 0x6E4172CF5F8EL;
        return this.field44;
    }

    public void setName(String object) {
        long l = a ^ 0x7BDC6537F2C1L;
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        ((Waypoint)object).field141 = object2;
    }

    @Override
    public JsonElement serialize() {
        Waypoint waypoint;
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = a ^ 0x499D086AB206L;
                    Waypoint waypoint2 = waypoint3;
                    Waypoint waypoint3 = new JsonObject();
                    CallSite callSite = Waypoint.b("q", (long)-5419678472167387607L, (long)l);
                    try {
                        try {
                            long unused0 = 0x165D9426CE038E13L ^ l;
                            Waypoint waypoint4 = waypoint3;
                            waypoint = waypoint4;
                            long unused1 = 0x2376C649A56C5755L ^ l;
                            Waypoint waypoint5 = waypoint3;
                            Waypoint waypoint6 = waypoint3;
                            long unused2 = 0x4F711965258091A4L ^ l;
                            long unused3 = 0x3C8580F1FD8F66CL ^ l;
                            Waypoint.b("\u00d5", (Object)waypoint3, (Object)Waypoint.b("q", "&&%\"", (long)-5419188604818592839L, (long)l), (Object)Waypoint.b("A", (Object)waypoint2, (long)-5420489880319977874L, (long)l), (long)-5420580353357010106L, (long)l);
                            Waypoint.b("\u00d5", (Object)waypoint6, (Object)Waypoint.b("q", "+P*C=G", (long)-5420188026774700816L, (long)l), (Object)Waypoint.b("A", (Object)waypoint2, (long)-5420555869829187447L, (long)l), (long)-5420580353357010106L, (long)l);
                            Waypoint.b("\u00d5", (Object)waypoint6, (Object)Waypoint.b("q", "?", (long)-5419188604818592839L, (long)l), (Object)Waypoint.b("q", (double)Waypoint.b("A", (Object)Waypoint.b("A", (Object)waypoint2, (long)-5421161767428167664L, (long)l), (long)-5420261155926749785L, (long)l), (long)-5421024154771308136L, (long)l), (long)-5420956768019063709L, (long)l);
                            Waypoint.b("\u00d5", (Object)waypoint5, (Object)Waypoint.b("q", "L", (long)-5420188026774700816L, (long)l), (Object)Waypoint.b("q", (double)Waypoint.b("A", (Object)Waypoint.b("A", (Object)waypoint2, (long)-5421161767428167664L, (long)l), (long)-5420030944721818586L, (long)l), (long)-5421024154771308136L, (long)l), (long)-5420956768019063709L, (long)l);
                            Waypoint.b("\u00d5", (Object)waypoint5, (Object)Waypoint.b("q", "=", (long)-5419188604818592839L, (long)l), (Object)Waypoint.b("q", (double)Waypoint.b("A", (Object)Waypoint.b("A", (Object)waypoint2, (long)-5421161767428167664L, (long)l), (long)-5419805752300893376L, (long)l), (long)-5421024154771308136L, (long)l), (long)-5420956768019063709L, (long)l);
                            Waypoint.b("\u00d5", (Object)waypoint4, (Object)Waypoint.b("q", "Q1X=[+\\7[", (long)-5420188026774700816L, (long)l), (Object)Waypoint.b("\u00d5", (Object)Waypoint.b("A", (Object)waypoint2, (long)-5419640616905604722L, (long)l), (long)-5420350187051200654L, (long)l), (long)-5420580353357010106L, (long)l);
                            Waypoint.b("\u00d5", (Object)waypoint4, (Object)Waypoint.b("q", "\"&&*+-#", (long)-5419188604818592839L, (long)l), (Object)Waypoint.b("q", (boolean)Waypoint.b("A", (Object)waypoint2, (long)-5419891554836960828L, (long)l), (long)-5420087320872749995L, (long)l), (long)-5419107153399096942L, (long)l);
                            if (callSite != null) break block4;
                            if (Waypoint.b("q", (long)-5420746149445333241L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)Waypoint.b("q", (Object)class_1512, (long)-5419766166288925271L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)Waypoint.b("q", (Object)class_1513, (long)-5419766166288925271L, (long)l);
                    }
                }
                bl = true;
            }
            Waypoint.b("q", (boolean)bl, (long)-5419953771849531649L, (long)l);
        }
        return waypoint;
    }

    public boolean isEnabled() {
        long l = a ^ 0x112406D59116L;
        return this.R;
    }

    public void setServer(String object) {
        long l = a ^ 0x6E03668F92FAL;
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        ((Waypoint)object).field44 = object2;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        Waypoint waypoint = waypoint2;
        Waypoint waypoint2 = object;
        object = waypoint;
        return (3 ^ 3) != 0;
    }

    public void setPos(class_243 object) {
        long l = a ^ 0x344415280CD5L;
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        ((Waypoint)object).field272 = object2;
    }

    public Dimension getDimension() {
        long l = a ^ 0x6CF2EEF72A0DL;
        return this.field78;
    }

    public void setDimension(Dimension object) {
        long l = a ^ 0x38DD38555C6L;
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        ((Waypoint)object).field78 = object2;
    }

    public static void field507(Setting[] settingArray) {
        field597 = settingArray;
    }

    public static Setting[] invoke53() {
        return field597;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5D96;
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
                throw new RuntimeException("org/rusherhack/client/api/system/waypoint/Waypoint", exception);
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
            Waypoint.c[n2] = Waypoint.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Waypoint.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/system/waypoint/Waypoint" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 46;
            case 1 -> 62;
            case 2 -> 40;
            case 3 -> 6;
            case 4 -> 37;
            case 5 -> 3;
            case 6 -> 21;
            case 7 -> 38;
            case 8 -> 61;
            case 9 -> 27;
            case 10 -> 23;
            case 11 -> 29;
            case 12 -> 33;
            case 13 -> 55;
            case 14 -> 58;
            case 15 -> 28;
            case 16 -> 59;
            case 17 -> 34;
            case 18 -> 44;
            case 19 -> 16;
            case 20 -> 60;
            case 21 -> 31;
            case 22 -> 63;
            case 23 -> 45;
            case 24 -> 53;
            case 25 -> 35;
            case 26 -> 0;
            case 27 -> 26;
            case 28 -> 18;
            case 29 -> 9;
            case 30 -> 15;
            case 31 -> 14;
            case 32 -> 52;
            case 33 -> 20;
            case 34 -> 48;
            case 35 -> 56;
            case 36 -> 50;
            case 37 -> 36;
            case 38 -> 32;
            case 39 -> 2;
            case 40 -> 39;
            case 41 -> 8;
            case 42 -> 13;
            case 43 -> 10;
            case 44 -> 12;
            case 45 -> 41;
            case 46 -> 49;
            case 47 -> 5;
            case 48 -> 43;
            case 49 -> 51;
            case 50 -> 47;
            case 51 -> 25;
            case 52 -> 1;
            case 53 -> 30;
            case 54 -> 22;
            case 55 -> 42;
            case 56 -> 24;
            case 57 -> 54;
            case 58 -> 17;
            case 59 -> 7;
            case 60 -> 57;
            case 61 -> 11;
            case 62 -> 19;
            default -> 4;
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
        Waypoint.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "/uX5XS3oZiBG#l\u0011xFO%iK5KV))LbYR%j\u0011lK_0hVu^\b\u0017fFkEO.s";
        objectArray[1] = "3\u001eB\u001f\u001763\u001eUC\u001b9)UU]\u001b,.$\u0004\u0005I";
        objectArray[2] = "s\u0016*\u0002:Yo\f(^ M\u007f\u000fcO'^yJ>I<Xu\n*\u0002\u001bIh\u0010$B/";
        objectArray[3] = Boolean.TYPE;
        Waypoint.f[3] = "java/lang/Boolean";
        objectArray[4] = "\"Gc<Kv.Obw\u0002~2G`<fj.FApF|\"\\";
        objectArray[5] = "\u0004Rk5Ot\u000f]zz2l\u001cZs3";
        objectArray[6] = "#v|0\u000bv(ym\u007fko$uo#";
        objectArray[7] = Void.TYPE;
        Waypoint.f[7] = "java/lang/Void";
        objectArray[8] = ":\u0004UQ[#1\u000bD\u001e1 %\u0007OU";
        objectArray[9] = Double.TYPE;
        Waypoint.f[9] = "java/lang/Double";
        objectArray[10] = "'Hf:La;RdfVu+Q/wR}-Tu:_d!\u0014t`Wx;\u0014nvTq+Nr:z}%_ogW{&";
        objectArray[11] = "\u0001N\u0013sXZ\nA\u0002<4Y\u0004C\u0000s\u0018";
        objectArray[12] = "?I#<D@#S!`^T3PjqZ\\5U0<_X Wj`S[4^6<\u0517";
        objectArray[13] = "\u0004\f3\u0016V\u0015-5/\fTI7!?\u000f\u001fX029JB^+45\nV\u0015\f%(\u0010XU8{";
        objectArray[14] = "KR#x\"hKR4$.gQ\u00194:.rVhfc~";
        objectArray[15] = "x':e\u001a d=89\u00004t>s(\u0007'r{8=\r;c{.>\n&t'4)\r{D ?8\u000b'~789*4d0";
        objectArray[16] = "\u0002\u0014]\u0003\u000bM+-A\u0019\t\u001119Q\u001aB\u00006*W_\u001f\u0006-,[\u001f\u000bM\n=F\u0005\u0005\r>c";
        objectArray[17] = "\t(\u000e3T=\u0005 \u000fx\u001d5\u0019(\r3y!\u0005)&qV?\u000f)\u0017";
        objectArray[18] = "H\u001ej?\u0014\u0000C\u0011{pu\u000eH\u001a\u007f*";
        objectArray[19] = "?IE\t&gi@MYI\u0519\u0006\b@\u000e-`cV\u0011Jv\u0018";
        objectArray[20] = "gT\u0013NC>n[\\%_+\u007fJGAE4h+E\u0014\u001475EOFJ)\u0005";
        objectArray[21] = "n\rSbV!g\u0002\u001c\t\u026cY5\u001e\u000bsU'w\u0000^u";
        objectArray[22] = "|(c\t m%4f\u0005A{*4Q\u0011&j+\"u\u001aA);)q\f1`9&wk}{w4b\r=i{=\tV,yzbg\t-r{X";
        objectArray[23] = "LM=ZZM@\u0004&\u001d<U\u0018Q)\b{Eq\u000b/\f\u0000ROJm\u001eR+LM=ZZM@\u0004&\u001d<";
        objectArray[24] = "\nQ\b/ 6HO])D&RP\t9\u0013q\b\u0000WUz3Z\u0001\u0014k;qHS";
        objectArray[25] = "\u00078zzUFZ?n2oMQ3sKTVI.y;\u001dTF(\u001e";
        objectArray[26] = "J|#\u0010`RIrh\u0012X\u0015\u001cd.\u0005\u001f\u0005u::P<\u0013\u0010dk\u0014gkJ|#\u0010`RIrh\u0012X";
        objectArray[27] = "?tH\bVr}|UBn\u01e3\u000f6S\u000b\u0016h\u007f\u007fQ\u0004\u0010\u000f4p_\u0002\t\u007f}rP\u0004n";
        objectArray[28] = "T*/z\u001cS]%`\u0011\u009b+\r(ci\u001c[D*lo";
        objectArray[29] = ">CrSY\u000fg_w_8\u0019h_@K_\biId@8KyB`VH\u0002{Mf1\u0003\ruK\u007fAJ\u000fzM\u0018\fU\u001b8\tvST\u001093";
        objectArray[30] = "6p\u001cC\u000f\u001c?\u007fS(\u04fcd>?QV\u0012\u00039kYLhY9d\u001d\u0012\u0006\u00068o\u001c(";
        objectArray[31] = "#T9|Cf*[v\u0017\u0155\u001ezVuoCn3Tzi";
        objectArray[32] = "lc\u0017\b7;elXc\u0214Cd,Z\u001d*$cxR\u0007P";
        objectArray[33] = "\u0014U?\u001b\nK\u001dZpp\u00043\u001f\u0012f\nQPOKg\u001amZNNxL\u000e\n\u0017Ohp";
        objectArray[34] = "\nj>B\\+\u0003eq)W>\u0013xyHR7\tgn)PbXd3GZ0\u0006z\u0003\u0013Rk\fmfM\u0003/W\u0015";
        objectArray[35] = "\u001e%<.\u0006>\u0017*sE\u0173FC4et[+\u001e3q<";
        objectArray[36] = "\u0019n\u0001\n:pOg\tZU\u01eb /\u0004\r1wEqUIj\u000f\u001dx\u0006\toaBy\r\bU";
        objectArray[37] = "JY4:{;\bGa<\u001f+\u0012X5,H|H\bh@!>\u001a\t(~`|\b[";
        objectArray[38] = "KO]9\"&\tQ\b?F6\u0013N\\/\u0011aI\u001e\u0000Cx#\u001b\u001fA}9a\tM";
        objectArray[39] = "\u000f\u001bxR\\\u000e\u0006\u001479avW\r}]C\u0013\t\\9\u0006";
        objectArray[40] = "ZIG*Jk\u0003UB&+}\fUu2Ll\rCQ9+/\u001dHU/[f\u001fGSH\u0014h\u0010A\u0015q\u0017f[C-uF\u007f\\\u0003C*Gt]9";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "Z%b\u0003E0L`h^,z0&~HT1@o|GRV\u000b`rAK&Bb}G,";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Waypoint.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Waypoint.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Waypoint.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Waypoint.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Waypoint.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Waypoint.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Waypoint.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Waypoint.a(clazz3, string2, clazz2)) != null) {
                    Waypoint.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Waypoint.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Waypoint.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Waypoint.b(1298661004287598L, 0L);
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
        Method method = Waypoint.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Waypoint.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Waypoint.a(l, l2);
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
                clazz3 = Waypoint.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Waypoint.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Waypoint.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Waypoint.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Waypoint.b(1298661004287598L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Waypoint.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Waypoint.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Waypoint.b(1298661004287598L, 0L);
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
            if (c == 'A' || c == 'K' || c == '\u00df' || c == 'S') {
                field = Waypoint.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Waypoint.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Waypoint.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/system/waypoint/Waypoint" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Waypoint.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Waypoint.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


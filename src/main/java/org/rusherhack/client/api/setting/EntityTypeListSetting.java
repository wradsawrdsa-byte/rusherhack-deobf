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
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.EntityTypeListSetting$1;
import org.rusherhack.client.api.setting.EntityTypeListSetting$2;
import org.rusherhack.client.api.setting.EntityTypeListSetting$3;
import org.rusherhack.client.api.utils.registry.EntityTypeRegistry;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public class EntityTypeListSetting
extends ListSetting<class_1299<?>> {
    private static final long a;
    private static final String[] k;
    private static final String[] l;
    private static final Map m;
    private static final Object[] q;
    private static final String[] v;

    public EntityTypeListSetting(String string, String string2, class_1299<?> ... class_1299Array) {
        super(string, string2, new HashSet(List.of(class_1299Array3)));
        class_1299<?>[] class_1299Array2 = class_1299Array3;
        class_1299<?>[] class_1299Array3 = class_1299Array;
        class_1299Array = class_1299Array2;
    }

    @Override
    public Collection<class_1299<?>> getPossibleElements() {
        long l = a ^ 0x7F8A43D2FC42L;
        return EntityTypeRegistry.ENTITY_TYPES.values();
    }

    @Override
    public String[] getElementAttributes(class_1299<?> object) {
        long l = a ^ 0x1914A593AA16L;
        EntityTypeListSetting entityTypeListSetting = object2;
        Object object2 = object;
        object = entityTypeListSetting;
        try {
            if (object2 == null) {
                String[] stringArray = new String[3 & 5];
                long unused0 = 0x745669E86210EFD7L ^ l;
                stringArray[2 & 5] = "Entity Type";
                return stringArray;
            }
        }
        catch (class_151 class_1512) {
            throw EntityTypeListSetting.c(class_1512);
        }
        String[] stringArray = new String[1];
        stringArray[3 >> 2] = ((EntityTypeListSetting)object).getElementDisplayName((class_1299)object2);
        return stringArray;
    }

    @Override
    public String getElementDisplayName(class_1299<?> object) {
        long l = a ^ 0x3ED4F6734440L;
        EntityTypeListSetting entityTypeListSetting = object2;
        Object object2 = object;
        object = entityTypeListSetting;
        return class_2561.method_43471(((class_1299)object2).method_5882()).getString();
    }

    public EntityTypeListSetting(String string, class_1299<?> ... class_1299Array) {
        super(string, "", new HashSet(List.of(class_1299Array3)));
        class_1299<?>[] class_1299Array2 = class_1299Array3;
        class_1299<?>[] class_1299Array3 = class_1299Array;
        class_1299Array = class_1299Array2;
    }

    @Override
    public JsonElement serializeElement(class_1299<?> object) {
        long l = a ^ 0x542FE026AA67L;
        EntityTypeListSetting entityTypeListSetting = object2;
        Object object2 = object;
        object = entityTypeListSetting;
        return new JsonPrimitive(EntityTypeRegistry.getID((class_1299)object2));
    }

    @Override
    public class_1299<?> parseElement(String object) {
        class_1299<?>[] class_1299Array;
        block4: {
            block5: {
                long l = a ^ 0x7EF96CF4C183L;
                String string = ColorSetting.invoke66();
                EntityTypeListSetting entityTypeListSetting = class_1299Array2;
                class_1299<?>[] class_1299Array2 = object;
                object = entityTypeListSetting;
                class_1299Array = class_1299Array2 = EntityTypeRegistry.getEntityTypes((String)class_1299Array2);
                try {
                    try {
                        if (string == null) break block4;
                        if (class_1299Array.length != 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw EntityTypeListSetting.c(class_1512);
                    }
                    return null;
                }
                catch (class_151 class_1513) {
                    throw EntityTypeListSetting.c(class_1513);
                }
            }
            class_1299Array = class_1299Array2;
        }
        return class_1299Array[2 & 5];
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public class_1299<?> deserializeElement(JsonElement jsonElement) {
        JsonElement jsonElement2;
        EntityTypeListSetting entityTypeListSetting;
        block6: {
            long l = a ^ 0x787139839A19L;
            String string = ColorSetting.invoke66();
            entityTypeListSetting = entityTypeListSetting2;
            try {
                try {
                    jsonElement2 = jsonElement;
                    if (string == null) break block6;
                    if (!(jsonElement2 instanceof JsonPrimitive)) return null;
                }
                catch (class_151 class_1512) {
                    throw EntityTypeListSetting.c(class_1512);
                }
                jsonElement2 = jsonElement;
            }
            catch (class_151 class_1513) {
                throw EntityTypeListSetting.c(class_1513);
            }
        }
        EntityTypeListSetting entityTypeListSetting2 = (JsonPrimitive)jsonElement2;
        try {
            if (entityTypeListSetting2.isString()) return entityTypeListSetting.parseElement(entityTypeListSetting2.getAsString());
            return null;
        }
        catch (class_151 class_1514) {
            throw EntityTypeListSetting.c(class_1514);
        }
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        return super.createCommand((AbstractCommand)iFeature);
    }

    @Override
    public AbstractCommand createRemoveCommand(AbstractCommand iHideable) {
        long l = a ^ 0x620CCE49B320L;
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        long unused0 = 0x2E8BFE2C7C827093L ^ l;
        long unused1 = 0x41BDF766D480BA27L ^ l;
        iFeature = new EntityTypeListSetting$2((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, "vbihrb", "Removes an entity type from the list");
        String[] stringArray = new String[3];
        long unused2 = 0x46C2CCF92E82D256L ^ l;
        stringArray[3 ^ 3] = "vj";
        long unused3 = 0x60EDEA6E696D0C7DL ^ l;
        stringArray[4 ^ 5] = "delete";
        long unused4 = 0x3E2B4EB69B5CA30DL ^ l;
        stringArray[2] = "cak";
        iFeature.addAliases(stringArray);
        return iFeature;
    }

    @Override
    public AbstractCommand createListCommand(AbstractCommand iHideable) {
        long l = a ^ 0x52B6DDF2114EL;
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        long unused0 = 0x1453EE03FF38C7F4L ^ l;
        long unused1 = 0x7363F42326836A11L ^ l;
        return new EntityTypeListSetting$3((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, "list", "Kmtp'poa'aipnp~$s}wat$nj'poa'hnws");
    }

    public EntityTypeListSetting(String string, String string2, boolean bl, class_1299<?> ... class_1299Array) {
        super(string, string2, bl, new HashSet(List.of(class_1299Array3)));
        class_1299<?>[] class_1299Array2 = class_1299Array3;
        class_1299<?>[] class_1299Array3 = class_1299Array;
        class_1299Array = class_1299Array2;
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = a ^ 0x5B64D4C8C2A2L;
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        long unused0 = 0x73599762D23E55F1L ^ l;
        long unused1 = 0x42D49B0189CC0D80L ^ l;
        return new EntityTypeListSetting$1((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, "f`c", "Adds an entity type to the list");
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 c(class_151 class_1512) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1D70;
        if (EntityTypeListSetting.l[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])m.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = k[n2].getBytes("ISO-8859-1");
            EntityTypeListSetting.l[n2] = EntityTypeListSetting.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return EntityTypeListSetting.l[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityTypeListSetting.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (v[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 28;
            case 2 -> 13;
            case 3 -> 3;
            case 4 -> 8;
            case 5 -> 29;
            case 6 -> 59;
            case 7 -> 57;
            case 8 -> 44;
            case 9 -> 18;
            case 10 -> 49;
            case 11 -> 35;
            case 12 -> 51;
            case 13 -> 30;
            case 14 -> 48;
            case 15 -> 25;
            case 16 -> 62;
            case 17 -> 37;
            case 18 -> 10;
            case 19 -> 19;
            case 20 -> 11;
            case 21 -> 16;
            case 22 -> 40;
            case 23 -> 42;
            case 24 -> 43;
            case 25 -> 36;
            case 26 -> 54;
            case 27 -> 20;
            case 28 -> 34;
            case 29 -> 26;
            case 30 -> 56;
            case 31 -> 33;
            case 32 -> 27;
            case 33 -> 21;
            case 34 -> 58;
            case 35 -> 24;
            case 36 -> 14;
            case 37 -> 4;
            case 38 -> 38;
            case 39 -> 52;
            case 40 -> 32;
            case 41 -> 5;
            case 42 -> 6;
            case 43 -> 46;
            case 44 -> 53;
            case 45 -> 47;
            case 46 -> 31;
            case 47 -> 45;
            case 48 -> 1;
            case 49 -> 41;
            case 50 -> 61;
            case 51 -> 39;
            case 52 -> 22;
            case 53 -> 55;
            case 54 -> 63;
            case 55 -> 15;
            case 56 -> 2;
            case 57 -> 60;
            case 58 -> 17;
            case 59 -> 12;
            case 60 -> 9;
            case 61 -> 50;
            case 62 -> 7;
            default -> 23;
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
        EntityTypeListSetting.v[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = q;
        q[0] = "\u00187\u001c)\u0019D\u0006?\u0006fzP\u0002";
        objectArray[1] = "C^XNiY]VB\u0001\u0004CESKL3EFQ";
        objectArray[2] = "n~$\u001eGQrd&B]EbgmSYMdb7\u001eTTh\"6D\\Hr\"1URMrx1I\u001baox*DLpx|&bPCh\u007f7BL";
        objectArray[3] = "E\u007fqexqE\u007ff9t~_4f'tkXE4y,!";
        objectArray[4] = "\f`@J\u001e)\u0007oQ\u0005c1\u0014hXL";
        objectArray[5] = "7$\u001eg.A\u0001\u0001\u001eg9\u001d\r\u000e\u0004,9\u0003\r\u001b\u0003]k]UQK";
        objectArray[6] = "g\u000e.\u0018\u0001Q{\u0014,D\u001bEk\u0017gU\u001fMm\u0012=\u0018\u0012TaR:S\u0007Pa\u0012.\u00180Kd\u0013;e\u0016P|\u0015'Q";
        objectArray[7] = "[~HsU4GdJ/O Wg\u0001>K(Qb[sF1]\"\\8S5]bHsb/@e[$s8Dic4T5gi[)N/S";
        objectArray[8] = "(R}E*z(Rj\u0019&u2\u0019j\u0007&`5h8^v";
        objectArray[9] = "12}QPr=:|\u001a\u0019z!2~Q}n=3U\u0013Rp73d";
        objectArray[10] = "[X\u0003fOB[X\u0014:CMA\u0013\u0014$CXFbBz\u0017\u001b";
        objectArray[11] = "E\u0016lb[[E\u0016{>WT_]{ WAX,*y\u0000\u0003";
        objectArray[12] = "Vut\u001b\r(JovG\u0017<Zl=V\u0010/\\)pZ\u00120Xiw\u001b\u000f/VdvF\f4W`=v\u00100Tf}Q//VdvF\f4W`@\\\u00116";
        objectArray[13] = "1>ZGPq-$X\u001bJe='\u0013\nNm;\"IGCt7bO\fL`;>\u0013-Pe)\u0001R\rG";
        objectArray[14] = "X\u0006\u001c\u0013h\u001fT\u000e\u001dX!\u0017H\u0006\u001f\u0013E\u0003T\u0007!Of\u001dR\u001d\u0018Kj";
        objectArray[15] = Boolean.TYPE;
        EntityTypeListSetting.v[15] = "java/lang/Boolean";
        objectArray[16] = "-7\u001fidHX\u0017\u0014fu\u0007%\u000f\u0007a|NM";
        objectArray[17] = "\u0014\u0001]cl\u0011\b\u001b_?v\u0005\u0018\u0018\u0014.q\u0016\u001e]Y\"s\t\u001a\u001d^c_\u0006\b\u0007H,}\u00108\u001cW \u007f\n\u001f";
        objectArray[18] = ";Ou|\u001btNo~s\n;3wmt\u0003r[";
        objectArray[19] = Void.TYPE;
        EntityTypeListSetting.v[19] = "java/lang/Void";
        objectArray[20] = "]$!dKLV+0+*B] 4q";
        objectArray[21] = "-\u007fzw\tnrf9qldys\u0006{\u0010jh~\u0017l\u0014fo\u000fqb\u0005olw-,\u00131\u00143w,\u0002n\u007fs2!\u0013\u000b";
        objectArray[22] = "0\"\u0003\u0018PLjtZ\u0011(\t`3\u0000\u0018L\u0013\u007f$,\u0015E\u0017`/\u001dq\u0012\u00173#^\u0017\u0015\u0013f)aOC\u000bj%\u0002\u0018H\u000e6I";
        objectArray[23] = "M\u001d\u000b\u0017\u007f!IWNe|,D[Y\u001e\u0002|JWQ\u0015k*NJKe";
        objectArray[24] = "\u001e?!*(J\u001b9aqZ\u02e1\"}b|>\u000bZ!,j`s";
        objectArray[25] = "]\u0001tpT\u0016\u0002\u00187v1>\"-\u0004F`$8 \u001dWjs\tJzhL\u0017\r\u0000?";
        objectArray[26] = "\u001d@uI\u0005\u0000G\u0016,@}QMWZD\u0010[MMki\u0001BZJ}]\u0001S[+-ECT\u001fM*A\u0016^ @eQ\u0016@\u0010\u0011/\u001d\u0018>";
        objectArray[27] = "/!\b5zc'5\u001e#F6)686'6>7\nR--41\u000fb|gx?q>/'#(\u000bcw>7Z";
        objectArray[28] = "\u000fXO5\u0007)\b\\\u001a?8*XA\u00118T\u0018\b\rAe8uJT\u0015'@)\u0004BK_";
        objectArray[29] = ";:3%\u0003\u0010k<}rs\u001eq\u001c04\u0012\u0019eG%!\n\u0010h{7/\u0015\u0007\n";
        objectArray[30] = "q<Md):+j\u0014mQoLjIj7=,i\u0011=.\u0004q1Hkhdri\u001frQ";
        objectArray[31] = "j\u0013c&\u001b\t0\u0017c1`\u00008PG=\u001a\u000e3C\u001c{\u001f\u00061Td'Q\u0010o,";
        objectArray[32] = "r\u0012.'7j(Dw.O8\"\u0002!4.=+\u0018>#\u00020\"\u001c!(3Tq\u00125)#7&\u00190uOn*G&q)i.\u0012,N";
        objectArray[33] = "55`e\u001dSe3.2mSi4Vu6@~)yam\u0006{!{v\u0015Z57%\u000e";
        objectArray[34] = ":\u0000\u0001\u0013<~m\u0004Z\bMo\nAA\u0018);r\u001d\u000f\u000ewC0\u0004W\u00155;lJAKM";
        objectArray[35] = "!m\u0005\fe\u001b{;\\\u0005\u001dJqz*\u0001p@q`\u001b)|^db\u000e\u0014[Lykg_x\u001bv9\u0001X|N|\u0006]\u001atAd~\u0001Tb\u001f\u001c";
        objectArray[36] = "g+d)tM=,}w\u001dPVpi y\u0004.,'6'|l5\u007f-e\u00040{is\u001d";
        objectArray[37] = "\u0007F/4\u001ac]\u0010v=b%SW60/9WH ;\u001e]\u0000R$9\u001a%\\\u001c2gbg_\u0013'b\u0004`[F-]";
        objectArray[38] = "2G\\\u000e\u0016Em^\u001f\bsOfK,(s\u001an\t\u0007[\u0015\u001dj\\\rdI_bS\u0015\u001c\u0015\u0011t\rm";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "B\u007fWcQ\b\u001a0F~-\u0017\u0010}[iA%A:\u00071\u0014rG~RjU\n\u001b0D4-MB~\\uK\u0017F~K\u000e";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EntityTypeListSetting.i(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                EntityTypeListSetting.q[n] = clazz = Class.forName(v[n]);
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
        Field field = EntityTypeListSetting.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EntityTypeListSetting.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EntityTypeListSetting.i(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = v[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeListSetting.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeListSetting.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeListSetting.e(clazz3, string2, clazz2)) != null) {
                    EntityTypeListSetting.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeListSetting.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeListSetting.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeListSetting.j(1432277884633405L, 0L);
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
        Method method = EntityTypeListSetting.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EntityTypeListSetting.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EntityTypeListSetting.i(l, l2);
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
                String string2 = v[n];
                int n3 = string2.indexOf(8);
                clazz3 = EntityTypeListSetting.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeListSetting.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeListSetting.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeListSetting.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeListSetting.j(1432277884633405L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeListSetting.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeListSetting.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeListSetting.j(1432277884633405L, 0L);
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
            if (c == '\u00d0' || c == '\u00d8' || c == '\u00e1' || c == '\u00c1') {
                field = EntityTypeListSetting.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EntityTypeListSetting.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EntityTypeListSetting.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeListSetting.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityTypeListSetting.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}


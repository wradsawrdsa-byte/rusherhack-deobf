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
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_2561;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ItemListSetting$1;
import org.rusherhack.client.api.setting.ItemListSetting$2;
import org.rusherhack.client.api.setting.ItemListSetting$3;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class ItemListSetting
extends ListSetting<class_1792> {
    private static final long a;
    private static final String[] l;
    private static final String[] m;
    private static final Map n;
    private static final Object[] v;
    private static final String[] w;

    @Override
    public String[] getElementAttributes(class_1792 object) {
        long l = a ^ 0x32C5C738224BL;
        ItemListSetting itemListSetting = object2;
        Object object2 = object;
        object = itemListSetting;
        try {
            if (object2 == null) {
                String[] stringArray = new String[5 >> 2];
                long unused0 = 0x1FB4DA13B93F02A8L ^ l;
                stringArray[2 & 5] = "Item";
                return stringArray;
            }
        }
        catch (class_151 class_1512) {
            throw ItemListSetting.c(class_1512);
        }
        String[] stringArray = new String[1];
        stringArray[3 ^ 3] = ((ItemListSetting)object).getElementDisplayName((class_1792)object2);
        return stringArray;
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = a ^ 0x7EEF55D457C8L;
        ItemListSetting itemListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = itemListSetting;
        long unused0 = 0x778BE49A91BEEE28L ^ l;
        long unused1 = 0x7E5BE12CA88941CDL ^ l;
        return new ItemListSetting$1((ItemListSetting)iHideable, (AbstractCommand)iFeature, "Y.\\", "add");
    }

    @Override
    public class_1792 parseElement(String object) {
        class_1792[] class_1792Array;
        block4: {
            block5: {
                long l = a ^ 0x11780DFA004L;
                String string = ColorSetting.invoke66();
                ItemListSetting itemListSetting = class_1792Array2;
                class_1792[] class_1792Array2 = object;
                object = itemListSetting;
                class_1792Array = class_1792Array2 = ItemRegistry.getItems((String)class_1792Array2);
                try {
                    try {
                        if (string == null) break block4;
                        if (class_1792Array.length != 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ItemListSetting.c(class_1512);
                    }
                    return null;
                }
                catch (class_151 class_1513) {
                    throw ItemListSetting.c(class_1513);
                }
            }
            class_1792Array = class_1792Array2;
        }
        return class_1792Array[2 & 5];
    }

    @Override
    public JsonElement serializeElement(class_1792 object) {
        long l = a ^ 0x458EA14D5EF3L;
        ItemListSetting itemListSetting = object2;
        Object object2 = object;
        object = itemListSetting;
        return new JsonPrimitive(ItemRegistry.getID((class_1792)object2));
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        ItemListSetting itemListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = itemListSetting;
        return super.createCommand((AbstractCommand)iFeature);
    }

    @Override
    public String getElementDisplayName(class_1792 object) {
        long l = a ^ 0x5E129C237F11L;
        ItemListSetting itemListSetting = object2;
        Object object2 = object;
        object = itemListSetting;
        return class_2561.method_43471(((class_1792)object2).method_7876()).getString();
    }

    @Override
    public AbstractCommand createRemoveCommand(AbstractCommand iHideable) {
        IFeature iFeature;
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x47874F55264AL;
                    ItemListSetting itemListSetting = iFeature2;
                    IFeature iFeature2 = iHideable;
                    iHideable = itemListSetting;
                    String string = ColorSetting.invoke66();
                    long unused0 = 0x5B1DE001F1D4B65AL ^ l;
                    long unused1 = 0x5924F620BE637B18L ^ l;
                    iFeature2 = new ItemListSetting$2((ItemListSetting)iHideable, (AbstractCommand)iFeature2, "8]'W<]", "Removes an item from the list");
                    String[] stringArray = new String[3];
                    long unused2 = 0x760B474708CC4F8EL ^ l;
                    stringArray[3 >> 2] = "remove";
                    long unused3 = 0x739AEFF759CCAE32L ^ l;
                    stringArray[5 >> 2] = "rm";
                    long unused4 = 0x7D053F40684243F2L ^ l;
                    stringArray[2] = "del";
                    iFeature2.addAliases(stringArray);
                    String string2 = string;
                    try {
                        try {
                            iFeature = iFeature2;
                            if (string2 != null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ItemListSetting.c(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw ItemListSetting.c(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
        return iFeature;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public class_1792 deserializeElement(JsonElement jsonElement) {
        JsonElement jsonElement2;
        ItemListSetting itemListSetting;
        block6: {
            long l = a ^ 0x55937EE6E043L;
            String string = ColorSetting.invoke66();
            itemListSetting = itemListSetting2;
            try {
                try {
                    jsonElement2 = jsonElement;
                    if (string == null) break block6;
                    if (!(jsonElement2 instanceof JsonPrimitive)) return null;
                }
                catch (class_151 class_1512) {
                    throw ItemListSetting.c(class_1512);
                }
                jsonElement2 = jsonElement;
            }
            catch (class_151 class_1513) {
                throw ItemListSetting.c(class_1513);
            }
        }
        ItemListSetting itemListSetting2 = (JsonPrimitive)jsonElement2;
        try {
            if (itemListSetting2.isString()) return itemListSetting.parseElement(itemListSetting2.getAsString());
            return null;
        }
        catch (class_151 class_1514) {
            throw ItemListSetting.c(class_1514);
        }
    }

    @Override
    public Collection<class_1792> getPossibleElements() {
        long l = a ^ 0x5A01C2CE6928L;
        return ItemRegistry.ITEMS.values();
    }

    public ItemListSetting(String string, String string2, class_1792 ... class_1792Array) {
        super(string, string2, new HashSet<class_1792>(List.of(class_1792Array3)));
        class_1792[] class_1792Array2 = class_1792Array3;
        class_1792[] class_1792Array3 = class_1792Array;
        class_1792Array = class_1792Array2;
    }

    public ItemListSetting(String string, class_1792 ... class_1792Array) {
        super(string, "", new HashSet<class_1792>(List.of(class_1792Array3)));
        class_1792[] class_1792Array2 = class_1792Array3;
        class_1792[] class_1792Array3 = class_1792Array;
        class_1792Array = class_1792Array2;
    }

    @Override
    public AbstractCommand createListCommand(AbstractCommand iHideable) {
        long l = a ^ 0x773D5CEE8424L;
        ItemListSetting itemListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = itemListSetting;
        long unused0 = 0x35DA3C11DF11BD33L ^ l;
        long unused1 = 0x6AC960E676D1D57AL ^ l;
        return new ItemListSetting$3((ItemListSetting)iHideable, (AbstractCommand)iFeature, "list", "List the items in the list");
    }

    public ItemListSetting(String string, String string2, boolean bl, class_1792 ... class_1792Array) {
        super(string, string2, bl, new HashSet<class_1792>(List.of(class_1792Array3)));
        class_1792[] class_1792Array2 = class_1792Array3;
        class_1792[] class_1792Array3 = class_1792Array;
        class_1792Array = class_1792Array2;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4C49;
        if (m[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])ItemListSetting.n.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ItemListSetting.n.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = ItemListSetting.l[n2].getBytes("ISO-8859-1");
            ItemListSetting.m[n2] = ItemListSetting.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemListSetting.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (w[n3] != null) {
            return n3;
        }
        Object object = v[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 11;
            case 2 -> 45;
            case 3 -> 51;
            case 4 -> 41;
            case 5 -> 17;
            case 6 -> 18;
            case 7 -> 31;
            case 8 -> 48;
            case 9 -> 0;
            case 10 -> 7;
            case 11 -> 2;
            case 12 -> 23;
            case 13 -> 59;
            case 14 -> 50;
            case 15 -> 36;
            case 16 -> 22;
            case 17 -> 8;
            case 18 -> 58;
            case 19 -> 14;
            case 20 -> 57;
            case 21 -> 28;
            case 22 -> 33;
            case 23 -> 15;
            case 24 -> 63;
            case 25 -> 9;
            case 26 -> 60;
            case 27 -> 20;
            case 28 -> 3;
            case 29 -> 13;
            case 30 -> 47;
            case 31 -> 6;
            case 32 -> 52;
            case 33 -> 34;
            case 34 -> 62;
            case 35 -> 40;
            case 36 -> 27;
            case 37 -> 24;
            case 38 -> 1;
            case 39 -> 16;
            case 40 -> 21;
            case 41 -> 25;
            case 42 -> 35;
            case 43 -> 26;
            case 44 -> 46;
            case 45 -> 38;
            case 46 -> 39;
            case 47 -> 43;
            case 48 -> 61;
            case 49 -> 37;
            case 50 -> 53;
            case 51 -> 30;
            case 52 -> 56;
            case 53 -> 19;
            case 54 -> 54;
            case 55 -> 12;
            case 56 -> 29;
            case 57 -> 44;
            case 58 -> 49;
            case 59 -> 55;
            case 60 -> 42;
            case 61 -> 32;
            case 62 -> 5;
            default -> 10;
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
        ItemListSetting.w[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = v;
        v[0] = "J+9%\t:V1;y\u0013.F2ph\u0017&@7*%\u001a?Lw-n\u000f;L79%2;@4\u0012b\b;v<*\u007f\u0012!B";
        objectArray[1] = "R\u000bMyuBR\u000bZ%yMH@Z;yXO1\b`!\u0019";
        objectArray[2] = "\u0018(\u0006$!jm\b\r+0%\u0010\u0010\u001e,9lx";
        objectArray[3] = "&Up4\u0007\u0005:Orh\u001d\u0011*L9y\u001a\u0002,\tbn\u001c\u001c:\tDn\u0007\u0019'@Bn\u001c\u001c:";
        objectArray[4] = ".M@`r\u0017%BQ/\u000f\u000f6EXf";
        objectArray[5] = "G\u001aaRkh[\u0000c\u000eq|K\u0003(\u001fvoMFs\bpq[FR\u0015txZ";
        objectArray[6] = ":uP)x\t&oRub\u001d6l\u0019df\u00150iC)k\f<)Db~\b<iP)I\u00139hETo\b!nY`";
        objectArray[7] = "H,j{\u0002dD$k0KlX,i{/xD-W'\ffB7n#\u0000";
        objectArray[8] = Boolean.TYPE;
        ItemListSetting.w[8] = "java/lang/Boolean";
        objectArray[9] = "3bG({G3bPtwH))Pjw].X\u00023'";
        objectArray[10] = "\u0005s5RGX\t{4\u0019\u000eP\u0015s6RjD\tr\u001d\u0010EZ\u0003r,";
        objectArray[11] = "S8\u001d\u0007\u0005 O\"\u001f[\u001f4_!TJ\u0018'Yd\tL\u0003!U$\u001d\u0007$0H>\u0013G\u0010";
        objectArray[12] = ",f\u001d%tm0|\u001fyny \u007fThij&:\u0019dku\"z\u001e%Gz0`\bjel\u0000{\u0017fgv'";
        objectArray[13] = "x}]\u0005\nl\r]V\n\u001b#pEE\r\u0012j\u0018";
        objectArray[14] = Void.TYPE;
        ItemListSetting.w[14] = "java/lang/Void";
        objectArray[15] = "\u0018o\u007f(z!\u0006geg\u00195\u0002";
        objectArray[16] = "I\n\u0001+\"\\W\u0002\u001bdOFO\u0007\u0012)x@L\u0005";
        objectArray[17] = "Qz*\u0017A8M`(K[,]ccZ_$[f9\u0017R=W&8MZ!M&?\\T$M|?@\u001d\u0004Jm kV*W{9KJ";
        objectArray[18] = "SWW\u0014a7SW@Hm8I\u001c@Vm-Nm\u0016\b9n";
        objectArray[19] = "'W\u0012@Dn'W\u0005\u001cHa=\u001c\u0005\u0002Ht:mT[\u001f6";
        objectArray[20] = "LY\u001fSL\u0003z|\u001fS[_vs\u0005\u0018[Avf\u0002i\t\u001a.'J";
        objectArray[21] = "H\u0004Q@pkC\u000b@\u000f\u0011eH\u0000DU";
        objectArray[22] = "\\8dN\u0018\u0016_>s'\u0012\u0002K4wF\u0017\u000bQ+`j\u001a\u0002U4k[~PR7a\u0018\u0000\u0001@\"p'GP\n4qYG\u001e\u000ef\r";
        objectArray[23] = "\u0016Ay~$gP\u001d`rN\u028e*\u0017nq/lKHn)+\u001c";
        objectArray[24] = "VT;\u0019\u00169^C-\u0007w#V]?\u001a\f]U\t>\u000f\f Q\u00020Ow";
        objectArray[25] = "Z\u0003;`C\u0015\u001f\u001a n:\u03b5eD{'W\u0013\u0004\u001f7y\nn";
        objectArray[26] = "tWl\t\u0017N}\u000bn\u000fxF(_]\u0016\u0019F?^orI\u0015/Hs\u001e\bF8C\u0014C\u0007I#Qi\u0019@Dz3";
        objectArray[27] = "$|5!\u001b\t'z\"H\u0012\u001d4P8%\u0018\u001d.a\u0010)\u0006\b,t-\u000e\u0014\u0015%\u001dewG\u001d4ce9COH&0,\u001c\u0000)y0t\u0018p";
        objectArray[28] = "7W?h\u0001E1F tgC0V\u0011x\nI&*kh\u0003M-K4h[I]G0`\n\u001dePlz\\,";
        objectArray[29] = "(+?;B[+-(R_O>+?6EP)\u00072?AO\"6Vk\u001b\u0018)6(kU\u001c{Ji0JN{48\"__D";
        objectArray[30] = "AB)}\u001d\u0002\u0005];sv\u0004\u0006g+j\u0017\u0003\u0012<i.N\b\u0000]2b\u0010U}";
        objectArray[31] = "Jb\"7L^Id5^RN\\x&\u0013NJCn-\"*\u001cJg*.KCJ?.^\u0013\u0018\u001cn7 \u0013V\u0018<K";
        objectArray[32] = "\u0000\u007f>-\u001c;\u00001:\u007f` T<d'\f\u0012\u0006p;~`~U$e0\u0001!U|a@";
        objectArray[33] = "34;\u000b^\u00075%$\u00178\u000145\u0015+8Wfs9\u001bFW(wkg\u0003\u0002=($\u0006\\\u0002e,T";
        objectArray[34] = "0Y)09\u0004mC'wAM\n\u0005)/ \u0011kZ)w$a1R!*1\u0000nRy.A";
        objectArray[35] = ",4`:8]/2wS5$~%2j1\u00142o8<^\u001a0n0<nVzdfS";
        objectArray[36] = "IPs\frR\\Rn\u001b\rFOIW\u001ewHDZ\fYaMCEm\u0006a\u0015G5";
        objectArray[37] = "iaV\u0002\\a,xM\f%\u01feV&\u0016EHg7}Z\u001b\u0015\u001aggN\u001aGg= CC%";
        objectArray[38] = "\nU%ZOFNJ7T$N[W\u0012L\u007f]LJ=X$\u001aZO:GEEZ\u0017>7";
        objectArray[39] = "*|\u001b?Z|,m\u0004#<T\u001cL1\b<|-x\u001a2Xt:n\u0004";
        objectArray[40] = "8[\u000bO\u0015w;]\u001c&\u001cc(w\u0006K\u0016c2F+Z\u000ft5P\u001fZ\u001euT\u0003]\u001c\u001er*\u0003\u0013\u0018L\u000ee\u0000\t]\u0014b$S\u001eVs";
        objectArray[41] = "\u0016K&r#'J\u000esr\u0019y-\u000e!kx%LQ!3|U\u0016Y)ni4IYqj\u0019";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "GF%I@6GPgS/jF\\}OCX\u0017\u001b!\u0017\u0016\u000f\u0010LyI_nOL!M/dN_sWTqLBd(";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ItemListSetting.i(l, l2);
            object = v[n];
            try {
                if (!(object instanceof String)) break block2;
                ItemListSetting.v[n] = clazz = Class.forName(w[n]);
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
        Field field = ItemListSetting.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ItemListSetting.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ItemListSetting.i(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            String string = w[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemListSetting.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemListSetting.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemListSetting.e(clazz3, string2, clazz2)) != null) {
                    ItemListSetting.v[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemListSetting.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemListSetting.v[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemListSetting.j(1536563851539860L, 0L);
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
        Method method = ItemListSetting.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ItemListSetting.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ItemListSetting.i(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = w[n];
                int n3 = string2.indexOf(8);
                clazz3 = ItemListSetting.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemListSetting.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemListSetting.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemListSetting.v[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemListSetting.j(1536563851539860L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemListSetting.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemListSetting.v[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemListSetting.j(1536563851539860L, 0L);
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
            if (c == 'o' || c == 'v' || c == 'Z' || c == 'S') {
                field = ItemListSetting.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ItemListSetting.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ItemListSetting.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ItemListSetting.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemListSetting.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}


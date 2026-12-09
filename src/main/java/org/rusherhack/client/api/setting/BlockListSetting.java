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
import net.minecraft.class_2248;
import org.rusherhack.client.api.setting.BlockListSetting$1;
import org.rusherhack.client.api.setting.BlockListSetting$2;
import org.rusherhack.client.api.setting.BlockListSetting$3;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class BlockListSetting
extends ListSetting<class_2248> {
    private static final long a;
    private static final String[] k;
    private static final String[] l;
    private static final Map m;
    private static final Object[] q;
    private static final String[] v;

    @Override
    public class_2248 parseElement(String object) {
        class_2248[] class_2248Array;
        block4: {
            block5: {
                long l = a ^ 0x56712BEC75CFL;
                String string = ColorSetting.invoke66();
                BlockListSetting blockListSetting = class_2248Array2;
                class_2248[] class_2248Array2 = object;
                object = blockListSetting;
                class_2248Array = class_2248Array2 = BlockRegistry.getBlocks((String)class_2248Array2);
                try {
                    try {
                        if (string == null) break block4;
                        if (class_2248Array.length != 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw BlockListSetting.c(class_1512);
                    }
                    return null;
                }
                catch (class_151 class_1513) {
                    throw BlockListSetting.c(class_1513);
                }
            }
            class_2248Array = class_2248Array2;
        }
        return class_2248Array[3 & 4];
    }

    @Override
    public String[] getElementAttributes(class_2248 object) {
        long l = a ^ 0x4AEFD9F05C3CL;
        BlockListSetting blockListSetting = object2;
        Object object2 = object;
        object = blockListSetting;
        try {
            if (object2 == null) {
                String[] stringArray = new String[3 & 5];
                long unused0 = 0x1A8215393054C0DL ^ l;
                stringArray[3 & 4] = "Block";
                return stringArray;
            }
        }
        catch (class_151 class_1512) {
            throw BlockListSetting.c(class_1512);
        }
        String[] stringArray = new String[1];
        stringArray[3 >> 2] = ((BlockListSetting)object).getElementDisplayName((class_2248)object2);
        return stringArray;
    }

    @Override
    public AbstractCommand createListCommand(AbstractCommand iHideable) {
        long l = a ^ 0x5FE14C268A54L;
        BlockListSetting blockListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = blockListSetting;
        long unused0 = 0x1F476C1D0849D8D7L ^ l;
        long unused1 = 0x25170567820CC698L ^ l;
        return new BlockListSetting$3((BlockListSetting)iHideable, (AbstractCommand)iFeature, "$@;]", "List the blocks in the list");
    }

    @Override
    public AbstractCommand createRemoveCommand(AbstractCommand iHideable) {
        IFeature iFeature;
        long l = a ^ 0x6F5B5F9D283AL;
        BlockListSetting blockListSetting = iFeature2;
        IFeature iFeature2 = iHideable;
        iHideable = blockListSetting;
        String string = ColorSetting.invoke66();
        long unused0 = 0x1AB2C440A3C9BD62L ^ l;
        long unused1 = 0x2BAF4EE978FE376L ^ l;
        iFeature2 = new BlockListSetting$2((BlockListSetting)iHideable, (AbstractCommand)iFeature2, "remove", "Removes a block from the list");
        String[] stringArray = new String[3];
        long unused2 = 0x2EE0AA0D7B7127FAL ^ l;
        stringArray[3 >> 2] = "rm";
        long unused3 = 0x14E24407DEE6F833L ^ l;
        stringArray[3 >> 1] = ",L$L<L";
        long unused4 = 0xA80D96657C3D2C5L ^ l;
        stringArray[2] = "delete";
        iFeature2.addAliases(stringArray);
        String string2 = string;
        try {
            iFeature = iFeature2;
            if (!Setting.string87()) {
                ColorSetting.string145("cN7QMb");
            }
        }
        catch (class_151 class_1512) {
            throw BlockListSetting.c(class_1512);
        }
        return iFeature;
    }

    @Override
    public Collection<class_2248> getPossibleElements() {
        long l = a ^ 0x72DDD2066758L;
        return BlockRegistry.BLOCKS.values();
    }

    @Override
    public String getElementDisplayName(class_2248 object) {
        long l = a ^ 0x32A2AD0E0823L;
        BlockListSetting blockListSetting = object2;
        Object object2 = object;
        object = blockListSetting;
        return ((class_2248)object2).method_9518().getString();
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        BlockListSetting blockListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = blockListSetting;
        return super.createCommand((AbstractCommand)iFeature);
    }

    public BlockListSetting(String string, String string2, class_2248 ... class_2248Array) {
        super(string, string2, new HashSet<class_2248>(List.of(class_2248Array3)));
        class_2248[] class_2248Array2 = class_2248Array3;
        class_2248[] class_2248Array3 = class_2248Array;
        class_2248Array = class_2248Array2;
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = a ^ 0x5633451C59B8L;
        BlockListSetting blockListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = blockListSetting;
        long unused0 = 0x6327EF0414983659L ^ l;
        long unused1 = 0x43F4BE375A109F0L ^ l;
        return new BlockListSetting$1((BlockListSetting)iHideable, (AbstractCommand)iFeature, "add", "Adds a block to the list");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public class_2248 deserializeElement(JsonElement jsonElement) {
        JsonElement jsonElement2;
        BlockListSetting blockListSetting;
        block6: {
            long l = a ^ 0x5F46951781B4L;
            String string = ColorSetting.invoke66();
            blockListSetting = blockListSetting2;
            try {
                try {
                    jsonElement2 = jsonElement;
                    if (string == null) break block6;
                    if (!(jsonElement2 instanceof JsonPrimitive)) return null;
                }
                catch (class_151 class_1512) {
                    throw BlockListSetting.c(class_1512);
                }
                jsonElement2 = jsonElement;
            }
            catch (class_151 class_1513) {
                throw BlockListSetting.c(class_1513);
            }
        }
        BlockListSetting blockListSetting2 = (JsonPrimitive)jsonElement2;
        try {
            if (blockListSetting2.isString()) return blockListSetting.parseElement(blockListSetting2.getAsString());
            return null;
        }
        catch (class_151 class_1514) {
            throw BlockListSetting.c(class_1514);
        }
    }

    public BlockListSetting(String string, class_2248 ... class_2248Array) {
        super(string, "", new HashSet<class_2248>(List.of(class_2248Array3)));
        class_2248[] class_2248Array2 = class_2248Array3;
        class_2248[] class_2248Array3 = class_2248Array;
        class_2248Array = class_2248Array2;
    }

    @Override
    public JsonElement serializeElement(class_2248 object) {
        long l = a ^ 0xAFDB3074780L;
        BlockListSetting blockListSetting = object2;
        Object object2 = object;
        object = blockListSetting;
        return new JsonPrimitive(BlockRegistry.getID((class_2248)object2));
    }

    public BlockListSetting(String string, String string2, boolean bl, class_2248 ... class_2248Array) {
        super(string, string2, bl, new HashSet<class_2248>(List.of(class_2248Array3)));
        class_2248[] class_2248Array2 = class_2248Array3;
        class_2248[] class_2248Array3 = class_2248Array;
        class_2248Array = class_2248Array2;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5F3F;
        if (BlockListSetting.l[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting", exception);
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
            BlockListSetting.l[n2] = BlockListSetting.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return BlockListSetting.l[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockListSetting.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 8;
            case 1 -> 36;
            case 2 -> 44;
            case 3 -> 30;
            case 4 -> 29;
            case 5 -> 10;
            case 6 -> 41;
            case 7 -> 55;
            case 8 -> 15;
            case 9 -> 39;
            case 10 -> 2;
            case 11 -> 11;
            case 12 -> 47;
            case 13 -> 9;
            case 14 -> 12;
            case 15 -> 18;
            case 16 -> 32;
            case 17 -> 1;
            case 18 -> 22;
            case 19 -> 16;
            case 20 -> 27;
            case 21 -> 48;
            case 22 -> 3;
            case 23 -> 43;
            case 24 -> 37;
            case 25 -> 4;
            case 26 -> 40;
            case 27 -> 57;
            case 28 -> 58;
            case 29 -> 54;
            case 30 -> 61;
            case 31 -> 53;
            case 32 -> 28;
            case 33 -> 62;
            case 34 -> 19;
            case 35 -> 13;
            case 36 -> 51;
            case 37 -> 17;
            case 38 -> 31;
            case 39 -> 6;
            case 40 -> 38;
            case 41 -> 45;
            case 42 -> 60;
            case 43 -> 56;
            case 44 -> 46;
            case 45 -> 35;
            case 46 -> 49;
            case 47 -> 42;
            case 48 -> 23;
            case 49 -> 33;
            case 50 -> 24;
            case 51 -> 7;
            case 52 -> 59;
            case 53 -> 20;
            case 54 -> 25;
            case 55 -> 26;
            case 56 -> 21;
            case 57 -> 63;
            case 58 -> 52;
            case 59 -> 34;
            case 60 -> 50;
            case 61 -> 14;
            case 62 -> 5;
            default -> 0;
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
        BlockListSetting.v[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = q;
        q[0] = "g{x#&\u0002{az\u007f<\u0016kb1n;\u0005m'jy=\u001b{'Ol=\u0005";
        objectArray[1] = "l$\r\u0006A\u0003g+\u001cI<\u001bt,\u0015\u0000";
        objectArray[2] = ";[\u000fm8.'A\r1\":7BF &21G\u001cm++=\u0007\u001d*d,=G\f,=u\u0003@\u0006'%,\u0002@\r4\u0002::M\u0004&8\u00195Z\r";
        objectArray[3] = "TD\u0011\u0011c^H^\u0013MyJX]X\\}B^X\u0002\u0011p[R\u0018\u0003KxGH\u0018\u0004ZvBHB\u0004F?iWY\u0015TCN\\_\u0005KcR";
        objectArray[4] = "\u00132\u000b~>\u0010%\u0017\u000b~)L)\u0018\u00115)R)\r\u0016Dx\f|F^";
        objectArray[5] = "\u0001xC\u000b\u001er\u001dbAW\u0004f\ra\nF\u0000n\u000bdP\u000b\rw\u0007$W@\u0018s\u0007dC\u000b/h\u0002eVv\ts\u001acJB";
        objectArray[6] = "\bW~SA\u0007\u0014M|\u000f[\u0013\u0004N7\u001e_\u001b\u0002KmSR\u0002\u000e\u000bj\u0018G\u0006\u000eK~Sq\u001e\bFr1Z\u0001\u0013v|\tG\u001b\tB";
        objectArray[7] = "}\\vr+C}\\a.'Lg\u0017a0'Y`f3iw";
        objectArray[8] = Void.TYPE;
        BlockListSetting.v[8] = "java/lang/Void";
        objectArray[9] = "}t!Z)\u001aan#\u00063\u000eqmh\u00174\u001dw(5\u0011/\u001b{h!Z\b\nfr/\u001a<";
        objectArray[10] = Boolean.TYPE;
        BlockListSetting.v[10] = "java/lang/Boolean";
        objectArray[11] = "C$Da\n\u0002_>F=\u0010\u0016O=\r,\u0017\u0005Ix@ \u0015\u001aM8Ga9\u0015_\"Q.\u001b\u0003o9N\"\u0019\u0019H";
        objectArray[12] = "I'b\u0011\u001dQ<\u0007i\u001e\f\u001eA\u001fz\u0019\u0005W)";
        objectArray[13] = "\u0006bUIZ\u0011\njT\u0002\u0013\u0019\u0016bVIw\r\nch\u0015T\u0013\fyQ\u0011X";
        objectArray[14] = "kr\ni\u000e!kr\u001d5\u0002.q9\u001d+\u0002;vHLuWp";
        objectArray[15] = "\u0007es:&\u000f\u000bmrqo\u0007\u0017ep:\u000b\u0013\u000bd[x$\r\u0001dj";
        objectArray[16] = "2\u0013~8vp,\u001bdw\u0015d(";
        objectArray[17] = "\"\u0000\u0017Nup<\b\r\u0001\u0018j$\r\u0004L/l'\u000f";
        objectArray[18] = "SC\u001dd\u00067SC\n8\n8I\b\n&\n-Ny\\x^n";
        objectArray[19] = "y\u001fC\tcK\f?H\u0006r\u0004q'[\u0001{M\u0019";
        objectArray[20] = "[\u0017tJ\u001fbP\u0018e\u0005~l[\u0013a_";
        objectArray[21] = ")Kn\f\u0010nqA*3\u0006\u001ep\u001c/KW 9\u0016,A*'r\u001clN\u0014nx\u001ff3";
        objectArray[22] = "f-m\ncR x}Q\fL14Y\fkH?3\u0013Q7\u0018$5-\u0018=\u001b.H(\u0007=\u0012e-a\u0002`H\\";
        objectArray[23] = "\"b\u0013\u0007\u000bYz;\u0013\u001fjBsz\u0002\u001c\u000eXlm.\u0011\u0007\\sf\u001fu\u0003U 1\u001f\u0017\t\\fmc\u001c\u001a\u0005a1\u0012\u000b\u0012_ \u0000";
        objectArray[24] = "(\u000e9(9np\u001c5)B\u02cc\u0013U|b:#-\u001cva0^";
        objectArray[25] = "h\u0014sC\u001eU;\b8O~Ok\ntP\u00051iStT\fZ2\u0007q\u0003~";
        objectArray[26] = "KX\n k9\r\r\u001a{\u0004'\u001cA5\u000e\u0004!\u001d\u0003E>f+\u0014E\u0019B=sJE\t|tyIOt";
        objectArray[27] = "5.,\u00140pmw,\fQ{\tp#\u001ah)v79\u000fj\u001053 _hor)5]Q";
        objectArray[28] = "V\u0019/\u0010m\u0019\u000e\u000b#\u0011\u0016\u0500mBjZnTS\u000b`Yd)P\u00038Y{HR\u00058\u001c\u0016";
        objectArray[29] = "\u0013\u001b/=\u00075\u0019\u0012ia{2\u0017\u000bqk\u0017\u0000KJ(<{<\u0005\u001dznC/\u0015\u0015o\f";
        objectArray[30] = "^\"f.^d\u001cd1'.\u03de`b}\u007fJy\u0001#}&Q\u0005";
        objectArray[31] = ",[\\`jyxDV:\u0001u\u007fN~8`uhOL\\mduXF.g%hY7ayu+OVc\u007fun\"";
        objectArray[32] = ";yW|\u0013\u0004},G'|?E[b]'ukfS`\u001c\u00118z\u0018l";
        objectArray[33] = "(A\u0003WvK.\u001b\u0014M\u0013\u0015\u0011\u001f^\u0007kD/VT\u0004a9(\u001d^Dn\u0007a\u0017]N\u0013";
        objectArray[34] = "{Ti\b\"G{W\u007f\u0007^I1m~\u0002?N%6<\neL6W}\n<WJ";
        objectArray[35] = "-?\te\u001bpuf\t}z\u007f|!4s\u0017u|;\u0005[\u001bki9\u0010f<yt0y~\u0016. !\u001bt\u001fh|]@,Ahlc\t&Bb\u0011";
        objectArray[36] = "\u0007O^K\u001f\u0005\u0014_V^}R\u0001Lo\\\u0007\\\n_4\u0019F\u0006\u0014M\nPL\u0005\u001e0";
        objectArray[37] = ",_\u001d\u007fQ8t\u0006\u001dg0 yG\u0016`}<}X\u0000kLX)\u0006VuMf`\fU\u007f01|\u0003\\qR;uE\u0000\r";
        objectArray[38] = "y1;3{\u0019y2-<\u0007\u0019%/\u00198\\\n226,\u0007Osh(>9\u0006yk\"C";
        objectArray[39] = "ppF\u0002RR()F\u001a3]!n{\u0014^W!tJ9ON6s\\\rO_7\u0012_\u001c\r\u00030pU\u0015K_L~N\u0016IC>t\u000f\u000bH2";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "{'tv4%#~tnU)*>i~4,#$vi\u0018!* ib)E.58{d49=b:U,+{5x7&\"=i\u0004";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BlockListSetting.i(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                BlockListSetting.q[n] = clazz = Class.forName(v[n]);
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
        Field field = BlockListSetting.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BlockListSetting.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = BlockListSetting.i(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = v[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockListSetting.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockListSetting.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockListSetting.e(clazz3, string2, clazz2)) != null) {
                    BlockListSetting.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockListSetting.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockListSetting.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockListSetting.j(1436863952137527L, 0L);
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
        Method method = BlockListSetting.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BlockListSetting.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = BlockListSetting.i(l, l2);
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
                clazz3 = BlockListSetting.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockListSetting.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockListSetting.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockListSetting.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockListSetting.j(1436863952137527L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockListSetting.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockListSetting.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockListSetting.j(1436863952137527L, 0L);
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
            if (c == 'a' || c == '\u00e0' || c == '\u00c9' || c == '\u00d8') {
                field = BlockListSetting.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BlockListSetting.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BlockListSetting.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BlockListSetting.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockListSetting.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}


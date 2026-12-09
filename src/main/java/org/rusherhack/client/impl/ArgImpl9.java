/*
 * Decompiled with CFR 0.152.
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl9
implements IArg<Setting<?>> {
    private static final long a = RusherhackImpl47.a(2659404573312595359L, 1240339250863020352L, MethodHandles.lookup().lookupClass()).a(121367461505177L);
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private IFeatureConfigurable field211(CommandProcessingSink iterator) {
        boolean bl;
        block14: {
            Object object;
            block13: {
                long l = a ^ 0x6C8D17BF4D1CL;
                bl = ArgImpl4.field42();
                ArgImpl9 c_AE9583 = object2;
                object = object2 = ((CommandProcessingSink)((Object)iterator)).getCommandData().getCommand();
                try {
                    try {
                        if (!bl) break block13;
                        if (!(object instanceof FeatureCommand)) break block14;
                    }
                    catch (class_151 class_1512) {
                        throw ArgImpl9.a(class_1512);
                    }
                    object = object2;
                }
                catch (class_151 class_1513) {
                    throw ArgImpl9.a(class_1513);
                }
            }
            FeatureCommand featureCommand = (FeatureCommand)object;
            return featureCommand.getFeature();
        }
        IFeatureConfigurable iFeatureConfigurable = null;
        iterator = ((CommandProcessingSink)((Object)iterator)).getCurrentEntry().getParsedArguments().entrySet().iterator();
        while (iterator.hasNext()) {
            Object object;
            block17: {
                boolean bl2;
                block15: {
                    block16: {
                        Object object2 = iterator.next();
                        CommandData$ArgumentData commandData$ArgumentData = object2.getKey();
                        try {
                            try {
                                try {
                                    bl2 = commandData$ArgumentData.type().equals(IFeature.class);
                                    if (!bl) break block15;
                                    if (bl2) break block16;
                                }
                                catch (class_151 class_1514) {
                                    throw ArgImpl9.a(class_1514);
                                }
                                bl2 = commandData$ArgumentData.type().equals(IFeatureConfigurable.class);
                                if (!bl) break block15;
                            }
                            catch (class_151 class_1515) {
                                throw ArgImpl9.a(class_1515);
                            }
                            if (!bl2) continue;
                        }
                        catch (class_151 class_1516) {
                            throw ArgImpl9.a(class_1516);
                        }
                    }
                    object = object2 = object2.getValue();
                    try {
                        if (!bl) break block17;
                        bl2 = object instanceof IFeatureConfigurable;
                    }
                    catch (class_151 class_1517) {
                        throw ArgImpl9.a(class_1517);
                    }
                }
                if (!bl2) continue;
                object = object2;
            }
            iFeatureConfigurable = (IFeatureConfigurable)object;
            if (bl) continue;
        }
        return iFeatureConfigurable;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public List<String> getSuggestions(CommandProcessingSink iterator, CommandData$ArgumentData arrayList, String string) {
        block19: {
            Iterator<Setting<?>> iterator2;
            boolean bl;
            ArgImpl9 c_AE9583;
            block18: {
                long l = a ^ 0x3D70E994527DL;
                c_AE9583 = iterator3;
                arrayList = new ArrayList();
                bl = ArgImpl4.string18();
                iterator2 = iterator = c_AE9583.field211((CommandProcessingSink)((Object)iterator));
                try {
                    if (bl) break block18;
                    if (iterator2 == null) break block19;
                }
                catch (class_151 class_1512) {
                    throw ArgImpl9.a(class_1512);
                }
                string = string.toLowerCase().replace(".", "U").replace("4", ".");
                iterator2 = iterator;
            }
            iterator = iterator2.getSettings().iterator();
            block14: while (true) {
                boolean bl2 = iterator.hasNext();
                block15: while (bl2) {
                    Iterator<Setting<?>> iterator3;
                    block21: {
                        boolean bl3;
                        block20: {
                            iterator3 = iterator.next();
                            try {
                                try {
                                    bl3 = iterator3 instanceof NullSetting;
                                    if (bl) break block20;
                                    if (bl3) break block21;
                                }
                                catch (class_151 class_1513) {
                                    throw ArgImpl9.a(class_1513);
                                }
                                bl3 = ((Setting)((Object)iterator3)).getName().toLowerCase().contains(string);
                            }
                            catch (class_151 class_1514) {
                                throw ArgImpl9.a(class_1514);
                            }
                        }
                        try {
                            try {
                                if (bl || !bl3) break block21;
                            }
                            catch (class_151 class_1515) {
                                throw ArgImpl9.a(class_1515);
                            }
                            bl3 = arrayList.add(((Setting)((Object)iterator3)).getName());
                        }
                        catch (class_151 class_1516) {
                            throw ArgImpl9.a(class_1516);
                        }
                    }
                    iterator3 = c_AE9583.field44((Setting)((Object)iterator3)).iterator();
                    while (true) {
                        block23: {
                            boolean bl4;
                            Setting<?> setting;
                            block22: {
                                boolean bl5 = iterator3.hasNext();
                                do {
                                    if (!bl5) continue block14;
                                    setting = iterator3.next();
                                    bl5 = setting instanceof NullSetting;
                                } while (bl);
                                if (bl) continue block15;
                                try {
                                    if (bl) break block22;
                                    if (bl5) continue;
                                }
                                catch (class_151 class_1517) {
                                    throw ArgImpl9.a(class_1517);
                                }
                                bl4 = setting.getFullName().toLowerCase().contains(string);
                            }
                            try {
                                if (bl) break block23;
                                if (!bl4) continue;
                            }
                            catch (class_151 class_1518) {
                                throw ArgImpl9.a(class_1518);
                            }
                            bl4 = arrayList.add(setting.getFullName());
                        }
                        if (bl) break block14;
                    }
                }
                break;
            }
        }
        return arrayList;
    }

    private List<Setting<?>> field44(Setting<?> object) {
        long l = a ^ 0x339F63821604L;
        ArgImpl9 c_AE9583 = arrayList;
        ArrayList arrayList = new ArrayList();
        Object object2 = object = ((Setting)object).getSubSettings().iterator();
        while (true) {
            if (!object2.hasNext()) break;
            Setting setting = (Setting)object.next();
            object2 = object;
            arrayList.add(setting);
            arrayList.addAll(c_AE9583.field44(setting));
        }
        return arrayList;
    }

    public Setting<?> field286(CommandProcessingSink object, String string) {
        long l;
        block9: {
            Setting<?> setting;
            block8: {
                Setting<?> setting2;
                Object object2;
                boolean bl;
                block6: {
                    block7: {
                        l = a ^ 0x10A8113131AFL;
                        bl = ArgImpl4.field42();
                        ArgImpl9 c_AE9583 = object3;
                        Object object3 = object;
                        object = c_AE9583;
                        object2 = object3 = ((ArgImpl9)object).field211((CommandProcessingSink)object3);
                        try {
                            try {
                                if (!bl) break block6;
                                if (object2 != null) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw ArgImpl9.a(class_1512);
                            }
                            long unused0 = 0x2CF6DBE75A364DBAL ^ l;
                            throw new ArgumentException("Unknown context");
                        }
                        catch (class_151 class_1513) {
                            throw ArgImpl9.a(class_1513);
                        }
                    }
                    object2 = object3;
                }
                setting = setting2 = object2.getSetting(string);
                try {
                    if (!bl) break block8;
                    if (setting == null) break block9;
                }
                catch (class_151 class_1514) {
                    throw ArgImpl9.a(class_1514);
                }
                setting = setting2;
            }
            return setting;
        }
        long unused1 = 0x4AAB4D59AE926872L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 & 4] = string;
        objectArray[5 >> 2] = object3.getName();
        throw new ArgumentException((String)((Object)ArgImpl9.c("K", "Setting %s not found for feature %s", (Object)objectArray, (long)-7190070942306297651L, (long)l)));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[59];
        i = new String[59];
        ArgImpl9.b();
        e = new HashMap(13);
        long l = a ^ 0x62C525A05774L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "S\u0004\u00c2i\u00e2H\"\u0089k\u00b0\u00a2/\u00ebL\u00bd,\u00c1>*\u00be\u00c8<F{@\u009a\u00e2\u00d0GT\u001a\fP\u00e1\u00fbr\u0013\u00cd\u00c4\u009b\u0012\u00e4\u00c6K\u00ee\u00c6D\u00d2\u00feo\u00c8\u00c5\u00ec\u00dd_L\u00dd\u00cc\ti\u0002o.\u00d3\u00b23\u0091\u00a9c\u00ab\u008c3\u00e0\u00f5\u00cb\u00c1*\u00c3\n\u0097\u00b4\u0017\u00f39\u0007$\f\u00ec\u00fe";
        int n2 = "S\u0004\u00c2i\u00e2H\"\u0089k\u00b0\u00a2/\u00ebL\u00bd,\u00c1>*\u00be\u00c8<F{@\u009a\u00e2\u00d0GT\u001a\fP\u00e1\u00fbr\u0013\u00cd\u00c4\u009b\u0012\u00e4\u00c6K\u00ee\u00c6D\u00d2\u00feo\u00c8\u00c5\u00ec\u00dd_L\u00dd\u00cc\ti\u0002o.\u00d3\u00b23\u0091\u00a9c\u00ab\u008c3\u00e0\u00f5\u00cb\u00c1*\u00c3\n\u0097\u00b4\u0017\u00f39\u0007$\f\u00ec\u00fe".length();
        int n3 = 24;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ArgImpl9.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                c = stringArray;
                d = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x320F;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ArgImpl9", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            ArgImpl9.d[n2] = ArgImpl9.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ArgImpl9.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 34;
            case 2 -> 6;
            case 3 -> 22;
            case 4 -> 58;
            case 5 -> 9;
            case 6 -> 61;
            case 7 -> 15;
            case 8 -> 41;
            case 9 -> 20;
            case 10 -> 44;
            case 11 -> 14;
            case 12 -> 55;
            case 13 -> 28;
            case 14 -> 63;
            case 15 -> 17;
            case 16 -> 37;
            case 17 -> 21;
            case 18 -> 19;
            case 19 -> 51;
            case 20 -> 30;
            case 21 -> 52;
            case 22 -> 46;
            case 23 -> 10;
            case 24 -> 39;
            case 25 -> 59;
            case 26 -> 56;
            case 27 -> 27;
            case 28 -> 11;
            case 29 -> 35;
            case 30 -> 7;
            case 31 -> 48;
            case 32 -> 23;
            case 33 -> 54;
            case 34 -> 29;
            case 35 -> 16;
            case 36 -> 47;
            case 37 -> 45;
            case 38 -> 40;
            case 39 -> 38;
            case 40 -> 43;
            case 41 -> 12;
            case 42 -> 31;
            case 43 -> 13;
            case 44 -> 53;
            case 45 -> 2;
            case 46 -> 3;
            case 47 -> 42;
            case 48 -> 36;
            case 49 -> 32;
            case 50 -> 50;
            case 51 -> 60;
            case 52 -> 33;
            case 53 -> 4;
            case 54 -> 8;
            case 55 -> 26;
            case 56 -> 24;
            case 57 -> 18;
            case 58 -> 62;
            case 59 -> 1;
            case 60 -> 5;
            case 61 -> 25;
            case 62 -> 49;
            default -> 57;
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
        ArgImpl9.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "\u001a6ll\\\u0013\u0006,n0F\u0007\u0016/%!B\u000f\u0010*\u007flG\u000b\u0005(%\u048b";
        objectArray[1] = "\u0005-:7s\u0015\u001978ki\u0001\t4szn\u0012\u000fq>vl\r\u000b197q\u0012\u0005<8jr\t\u00048sZn\r\u0007>3}Q\u0012\u0005<8jr\t\u00048\u000epo\u000b";
        objectArray[2] = "\u0006{\u0010{aX\u001aa\u0012'{L\nbY6|_\f'\u00110rY\u001c{\u0012{Zk\fh\u0003 aH*f\u00193zJ\u001c{\u00167\u007fH";
        objectArray[3] = "\u00174?H#3\t<%\u0007A/\u000e!";
        objectArray[4] = "\u0005p /\u000ff\u000e\u007f1`nh\u0005t5:";
        objectArray[5] = Boolean.TYPE;
        ArgImpl9.i[5] = "java/lang/Boolean";
        objectArray[6] = "\f\fF\u0011\u001dg\u0010\u0016DM\u0007s\u0000\u0015\u000f\\\u0000`\u0006PRZ\u001bf\n\u0010F\u0011<w\u0017\nHQ\b";
        objectArray[7] = "\u0000`j`j\u0015\u000bo{/\u0017\r\u0018hrf";
        objectArray[8] = "\u0012\u001c\u0014\u001fq\r\f\u0014\u000eP\u0016\f\u001d\u000f\u0003\n0\n";
        objectArray[9] = "\u001f\u0000R^c{\u0003\u001aP\u0002yo\u0013\u0019\u001b\u0013~|\u0015\\W\u0019\u007fj^0\\\u001euC\u0011\u001cT\u0017t|2\u0013F\u0015";
        objectArray[10] = "\u000e{R\u001e$u\u0005tCQIq\u0005hw\u001a{l\u0001tG\u001a";
        objectArray[11] = "6x*crT6x=?~[,3=!~N+Box.";
        objectArray[12] = "V)kNx\u001eJ3i\u0012b\nZ0\"\u0003f\u0002\\5xNc\u0006I7\"\u04c4";
        objectArray[13] = "T~(\u0006+.Hd*Z1:XgaK52^b;\u00068+R\":Aw\u001eWi\"M7/ym<M";
        objectArray[14] = "C%6`9\u0010_?4<#\u0004O<\u007f-$\u0017Iy8 ?\u0000^10-.\u0016\u0002\u001e\u001f/&\u0000H";
        objectArray[15] = "Pk'MR\u0017%K,BCXDE'IG\u00020";
        objectArray[16] = "\u0019\tYyT}\u0007\u0001C67i\u0003Ljv\u000ez\n";
        objectArray[17] = ">\u0016\u0018yJ\u0016\"\f\u001a%P\u00022\u000fQ4W\u00114J\u001c8U\u000e0\n\u001byH\u0011>\u0007\u001a$K\n?\u0003Q\u0014W\u000e<\u0005\u00113h\u0011>\u0007\u001a$K\n?\u0003,>V\bu)\u001a#P\f54\r8[\u0006\"\u0017\u0010%";
        objectArray[18] = "YNG\\WPGF]\u00135L]DTY1D@G|\\\t";
        objectArray[19] = "B\u0019\u0012|iF\\\u0011\b3\u0014V\\";
        objectArray[20] = "L~\u0007Re\u0010Pd\u0005\u000e\u007f\u0004@gN\u001fx\u0017F\"\u0003\u0013z\bBb\u0004RT\nNa\u0001\u0012s!Bx\u0001";
        objectArray[21] = "}\tAcLXa\u0013C?VLq\u0010\b.Q_wUE\"S@s\u0015Bc}B\u007f\u0016G#Zis\u000fGi\u007f_u\u000eK(PYV\u001aR,";
        objectArray[22] = "o\u0006h&;\u0019d\tyiV\u0019d\u0014m";
        objectArray[23] = "V)k&\u001a<J3iz\u0000(Z0\"k\u0004 \\5x&\t9Pujm\t=L)i&\u000b&T6mf\fg\u007f>m|\u001d;\\\u0018ce\u0005(W?";
        objectArray[24] = "\r;@\u0010R,\u0011!BLH8\u0001\"\t]O+\u0007gDQM4\u0003'C\u0010a;\u0011=U_C-!&JSA7\u0006";
        objectArray[25] = "U,\u001a\u0005ctK$\u0000J\u000enS!\t\u00079hP#";
        objectArray[26] = "!g78>/;v;?G/&p\u0004.#=&\fa~~\u007f$1k',\"K";
        objectArray[27] = "\u0002.\u0007YU\n_/\u0004\u000f+\u000fV>#\rW\u001cZ$\u0017`\u0017\u0012A{\u0015\u001cN\u001b@\u007fx\\O\t\u0002+G\t\u0012\u001fKB";
        objectArray[28] = "\u000bDmW7|Q\u001doA]$X\n(+f{\fE;\u0016l\"^\u0018T";
        objectArray[29] = "\n.!\u0016#v\u0018:1,/u\n\u0001(I%q\u0010&\u0003E<qv'qA)dL)1Tx\u0018";
        objectArray[30] = "Pe<b}x\f|3*\u0001.n\"<a8o\u0012{5`<\u0002Rl4\"l~\u000be5&\u0001";
        objectArray[31] = "B8\u007fw4Y\u001b1~sY_\u00132a'2H~u5.gH\u0010093f%Azep4K\u0004vxqY\u0019\f0<#%@\u000518N";
        objectArray[32] = "\u001a(-|\u000b!N!)wp'\\t9d\f!Z\u0019}3I:J''jK, ";
        objectArray[33] = "_h\u0015R~\u001aEy\u0019U\u0007\u001aX\u007f;@vu\u000e:A\u0012hH\u0004c\u0013O\u0007";
        objectArray[34] = "KmT\u0002zp\u001fdP\t\u0001~\u001d0s\u0017e\u0017\u0011,\u0000C1o\t3V\u001c\u0001,\f8^\u001elg\u001dm\u0005s";
        objectArray[35] = ":\"|#{r`{~5\u0011,mg\u00032a0\u0004'8;u!il)n.L";
        objectArray[36] = "{C\\\u001fEWy_]\u001byFkU[\u001d\u0005@m8\u001fJ@[}\u0006E\u0013BM\u0017";
        objectArray[37] = "aUOx\u0006S4\bY1o\u00030Mh<\u000b\b\u001bXC,oP/K\u001f,\u0013\t&J\u001bA";
        objectArray[38] = "Yi B9r\u0007r(y\u00a0\u000e\\p*@)1\t-<\t@4Qz2\u0002'`X~9y";
        objectArray[39] = ".W\u00078|m\"F^k\u000e\u0178\u001e\u001d\u001ffj1sV\u000e31\\";
        objectArray[40] = "%fc\u0017I;+ccWx8#'IC\u0002,#7XP\u0017*+6wV\u0003W\"c`U\u0016/)*(Ox";
        objectArray[41] = "N\u0003p\u000f3\"\u0010\u0018x4\u022e^\u000b\u001a}\u000e)0\u0019\u000em4v,\rG~H/%\fC\u0013\b.7N\u0017,]s!\u0007~";
        objectArray[42] = "KV\fg\b\u001eYB\u001c]\u0004\u001dKy\u001f'\u0011\u001dQN/;\u0017\nF2\t`\u0019M\u0006^\u0007e\u0019\r7";
        objectArray[43] = "K~>-]]\u0015e6\u0016\u01df!\u000eg3,GO\u001cs#\u0016\u001dM\r:#|@L\u000el]";
        objectArray[44] = "\u00193.7~BLn8~\u0017\u0012H+\u001cs}&H+;oq\u0012^W}?y\f^0)6}\u0007%";
        objectArray[45] = "\u001b'\\\u0001\n\u0005O.X\nq\u000bMz2KH[\u001ey\u000fA\u0011\tC\u0016\t\r\u0015\u0006L{B\u001c@]!";
        objectArray[46] = "<\twr\u0001<iTa;hlm\u0011X\"\rn\u0000Ql1Qn|\be0U\u0003";
        objectArray[47] = "\u0012dH<Cz\u0019-\u0000&-o\u0018 C2vo\u0002\\U8PiB,W$Qm~";
        objectArray[48] = "^B\u0006S\n\u001a\u0007K\u0007Wg\u001a\u0005t\u001b\u0015\n\u001c)Y\u0007\u0007gZ\u0010JE\u0007\u001b\u0003\u0019KAj";
        objectArray[49] = "8,Q%3~w4IpUnd\"s(0l\tbG;llu;N:h\u0001";
        objectArray[50] = ">FL\u000b\u0007wl\u0006\u0012\u0001~p!\u000e\u0019a\u0010b5\u000f\u001fY\u00065m\tt";
        objectArray[51] = "\u00066nO\b\u0000\n'7\u001cz\u00dc6|v\u0011\u001e\\[7gDE1";
        objectArray[52] = "q?+\u0011wG,>(G\tB%/\u000fEuQ)5;S\t\u0017y=%SnCp9.(";
        objectArray[53] = "\n)=\u001740S <\u0013Y'Q=;G8*M[x\u001e9r[5=\u0012$s6`:J=![++\u001ffL";
        objectArray[54] = "KHe\u0000b.^\u0014e\u0012\u001fxIYR\u0011vkY_q|&{[\u001cb\u0016{zXJ\u001c";
        objectArray[55] = "!\u0019,65Jx\u0010-2XXz\u00113f$6!\u0019,65Jx\u0010-2X_e\n(n6W~\u00049\u000fdDgR;s=MfVV";
        objectArray[56] = "\bLYN,n\u0006\fL\u001fP;\b\u000e\u007f@51\f\u0014X'?(UI\u000f\u0019:2\t\u001c4";
        objectArray[57] = "\u0004\u0004\u0011_G*Z\u001f\u0019dWV\rIK\\Z=X\u000b\u0018\u001d>f\r@J\u0000U3O\u0013\u000bd";
        Object[] objectArray2 = objectArray;
        objectArray[58] = "5[%O?`5H\"T_r\u0004\u0005+Kf3x\\\"Jb^8K#\b2\"aB\"\f_";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl9.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl9.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = ArgImpl9.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl9.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl9.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl9.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl9.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl9.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl9.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl9.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl9.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl9.f(307595557852435L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ArgImpl9.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl9.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl9.e(l, l2);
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
                clazz3 = ArgImpl9.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl9.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl9.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl9.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl9.f(307595557852435L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl9.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl9.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl9.f(307595557852435L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c7' || c == 'y' || c == 'Y' || c == 'V') {
                field = ArgImpl9.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl9.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ArgImpl9.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl9.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ArgImpl9.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T add(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
package org.rusherhack.client.api.feature.module;

import com.google.common.collect.ImmutableList;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ModuleCategory
implements INamed,
IReferenceable {
    public static final ModuleCategory MOVEMENT;
    public static final ModuleCategory EXTERNAL;
    public static final ModuleCategory COMBAT;
    private static final List<ModuleCategory> field509;
    public static final ModuleCategory CHAT;
    public static final ModuleCategory MISC;
    public static final ModuleCategory PLAYER;
    public static final ModuleCategory WORLD;
    private String string114;
    public static final ModuleCategory RENDER;
    public static final ModuleCategory CLIENT;
    private final String string131;
    private static int field292;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    @Deprecated
    public static ModuleCategory[] values() {
        long l = a ^ 0x1D74040632C5L;
        return (ModuleCategory[])ModuleCategory.b("\u00d8", field509, (Object)new ModuleCategory[3 ^ 3], (long)-4768132417468168847L, (long)l);
    }

    public static ModuleCategory getCategoryByName(String string) {
        long l = a ^ 0x59C4946FC712L;
        String string2 = string;
        Iterator<ModuleCategory> iterator = ModuleCategory.getCategories().iterator();
        Setting[] settingArray = Module.field406();
        block6: while (true) {
            boolean bl = iterator.hasNext();
            block7: while (bl) {
                ModuleCategory moduleCategory = iterator.next();
                String[] stringArray = moduleCategory.getAliases();
                int n = stringArray.length;
                int n2 = 3 >> 2;
                block8: while (true) {
                    int n3;
                    int n4 = n3 = n2;
                    while (true) {
                        block10: {
                            try {
                                if (n4 >= n) continue block6;
                                n2 = stringArray[n3].equalsIgnoreCase(string2) ? 1 : 0;
                                if (settingArray == null) continue block8;
                            }
                            catch (class_151 class_1512) {
                                throw ModuleCategory.a(class_1512);
                            }
                            if (settingArray == null) continue block7;
                            try {
                                try {
                                    if (settingArray == null) continue;
                                    if (n2 == 0) break block10;
                                }
                                catch (class_151 class_1513) {
                                    throw ModuleCategory.a(class_1513);
                                }
                                return moduleCategory;
                            }
                            catch (class_151 class_1514) {
                                throw ModuleCategory.a(class_1514);
                            }
                        }
                        n4 = ++n3;
                    }
                    break;
                }
            }
            break;
        }
        return null;
    }

    @Override
    public String getReferenceKey() {
        long l = a ^ 0x6E5DA8D503DBL;
        long unused0 = 0x7CFFC29429E13D3CL ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 ^ 3] = this.getName().replace("\u0018", "\u001d").toLowerCase();
        return ModuleCategory.b("z", "module.category.%s", (Object)objectArray, (long)-8301421250949001056L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean isDefaultCategory() {
        ModuleCategory moduleCategory;
        ModuleCategory moduleCategory2;
        block36: {
            Setting[] settingArray;
            block35: {
                block34: {
                    block33: {
                        block32: {
                            block31: {
                                block30: {
                                    long l = a ^ 0x24BEE1AEBF07L;
                                    settingArray = Module.field406();
                                    try {
                                        try {
                                            moduleCategory2 = this;
                                            moduleCategory = CHAT;
                                            if (settingArray == null) break block30;
                                            if (moduleCategory2 == moduleCategory) return true;
                                        }
                                        catch (class_151 class_1512) {
                                            throw ModuleCategory.a(class_1512);
                                        }
                                        moduleCategory2 = this;
                                        moduleCategory = COMBAT;
                                    }
                                    catch (class_151 class_1513) {
                                        throw ModuleCategory.a(class_1513);
                                    }
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block31;
                                        if (moduleCategory2 == moduleCategory) return true;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ModuleCategory.a(class_1514);
                                    }
                                    moduleCategory2 = this;
                                    moduleCategory = MISC;
                                }
                                catch (class_151 class_1515) {
                                    throw ModuleCategory.a(class_1515);
                                }
                            }
                            try {
                                try {
                                    if (settingArray == null) break block32;
                                    if (moduleCategory2 == moduleCategory) return true;
                                }
                                catch (class_151 class_1516) {
                                    throw ModuleCategory.a(class_1516);
                                }
                                moduleCategory2 = this;
                                moduleCategory = MOVEMENT;
                            }
                            catch (class_151 class_1517) {
                                throw ModuleCategory.a(class_1517);
                            }
                        }
                        try {
                            try {
                                if (settingArray == null) break block33;
                                if (moduleCategory2 == moduleCategory) return true;
                            }
                            catch (class_151 class_1518) {
                                throw ModuleCategory.a(class_1518);
                            }
                            moduleCategory2 = this;
                            moduleCategory = PLAYER;
                        }
                        catch (class_151 class_1519) {
                            throw ModuleCategory.a(class_1519);
                        }
                    }
                    try {
                        try {
                            if (settingArray == null) break block34;
                            if (moduleCategory2 == moduleCategory) return true;
                        }
                        catch (class_151 class_15110) {
                            throw ModuleCategory.a(class_15110);
                        }
                        moduleCategory2 = this;
                        moduleCategory = RENDER;
                    }
                    catch (class_151 class_15111) {
                        throw ModuleCategory.a(class_15111);
                    }
                }
                try {
                    try {
                        if (settingArray == null) break block35;
                        if (moduleCategory2 == moduleCategory) return true;
                    }
                    catch (class_151 class_15112) {
                        throw ModuleCategory.a(class_15112);
                    }
                    moduleCategory2 = this;
                    moduleCategory = WORLD;
                }
                catch (class_151 class_15113) {
                    throw ModuleCategory.a(class_15113);
                }
            }
            try {
                try {
                    if (settingArray == null) break block36;
                    if (moduleCategory2 == moduleCategory) return true;
                }
                catch (class_151 class_15114) {
                    throw ModuleCategory.a(class_15114);
                }
                moduleCategory2 = this;
                moduleCategory = CLIENT;
            }
            catch (class_151 class_15115) {
                throw ModuleCategory.a(class_15115);
            }
        }
        try {
            if (moduleCategory2 != moduleCategory) return false;
            return true;
        }
        catch (class_151 class_15116) {
            throw ModuleCategory.a(class_15116);
        }
    }

    @Override
    public String getName() {
        long l = a ^ 0x1D9027041237L;
        return this.string131;
    }

    public ModuleCategory(String object) {
        long l = a ^ 0x62BB7D6EC240L;
        ModuleCategory moduleCategory = object2;
        Object object2 = object;
        object = moduleCategory;
        object();
        ((ModuleCategory)object).string131 = ((ModuleCategory)object).string114 = object2;
    }

    @Override
    public String getDisplayName() {
        long l = a ^ 0x611E331E7477L;
        return this.string114;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static ModuleCategory register(String string) {
        long l = a ^ 0x6CBBAC8191F0L;
        ModuleCategory moduleCategory = new ModuleCategory(string);
        ModuleCategory.field192(moduleCategory);
        return moduleCategory;
    }

    private static void field192(ModuleCategory moduleCategory) {
        long l = a ^ 0x7818023A3377L;
        RusherHackAPI.getRegistry().register(moduleCategory);
        field509.add(moduleCategory);
    }

    public static List<ModuleCategory> getCategories() {
        long l = a ^ 0x1D86A384C341L;
        return ImmutableList.copyOf((Collection)field509);
    }

    public void setDisplayName(String object) {
        long l = a ^ 0x3D83B724DDAEL;
        ModuleCategory moduleCategory = object2;
        Object object2 = object;
        object = moduleCategory;
        ((ModuleCategory)object).string114 = object2;
    }

    public static void initializeCategories() {
        block5: {
            long l = a ^ 0x26A4BD590E17L;
            field509.clear();
            ModuleCategory.field192(CHAT);
            Setting[] settingArray = Module.field406();
            ModuleCategory.field192(COMBAT);
            ModuleCategory.field192(MISC);
            ModuleCategory.field192(MOVEMENT);
            ModuleCategory.field192(PLAYER);
            ModuleCategory.field192(RENDER);
            ModuleCategory.field192(WORLD);
            Setting[] settingArray2 = settingArray;
            try {
                boolean bl;
                try {
                    ModuleCategory.field192(CLIENT);
                    bl = RusherHackAPI.PLUGINS_ENABLED;
                    if (settingArray2 != null && bl) {
                    }
                    break block5;
                }
                catch (class_151 class_1512) {
                    throw ModuleCategory.a(class_1512);
                }
                bl = field509.add(EXTERNAL);
            }
            catch (class_151 class_1513) {
                throw ModuleCategory.a(class_1513);
            }
        }
    }

    public static ModuleCategory getOrRegister(String object) {
        Object object2;
        block4: {
            String string;
            block5: {
                long l = a ^ 0x191704446796L;
                Setting[] settingArray = Module.field406();
                string = object;
                object2 = object = ModuleCategory.getCategoryByName(string);
                try {
                    try {
                        if (settingArray == null) break block4;
                        if (object2 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ModuleCategory.a(class_1512);
                    }
                    return object;
                }
                catch (class_151 class_1513) {
                    throw ModuleCategory.a(class_1513);
                }
            }
            object2 = ModuleCategory.register(string);
        }
        return object2;
    }

    public static void string135(int n) {
        field292 = n;
    }

    public static int invoke90() {
        return field292;
    }

    public static int W() {
        int n = ModuleCategory.invoke90();
        try {
            if (n == 0) {
                return 17;
            }
        }
        catch (class_151 class_1512) {
            throw ModuleCategory.a(class_1512);
        }
        return 0;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x67C8;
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
                throw new RuntimeException("org/rusherhack/client/api/feature/module/ModuleCategory", exception);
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
            ModuleCategory.c[n2] = ModuleCategory.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModuleCategory.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/module/ModuleCategory" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 15;
            case 1 -> 51;
            case 2 -> 10;
            case 3 -> 9;
            case 4 -> 34;
            case 5 -> 29;
            case 6 -> 28;
            case 7 -> 14;
            case 8 -> 60;
            case 9 -> 47;
            case 10 -> 63;
            case 11 -> 39;
            case 12 -> 12;
            case 13 -> 44;
            case 14 -> 57;
            case 15 -> 30;
            case 16 -> 26;
            case 17 -> 17;
            case 18 -> 38;
            case 19 -> 21;
            case 20 -> 33;
            case 21 -> 1;
            case 22 -> 25;
            case 23 -> 48;
            case 24 -> 46;
            case 25 -> 52;
            case 26 -> 58;
            case 27 -> 62;
            case 28 -> 27;
            case 29 -> 59;
            case 30 -> 36;
            case 31 -> 53;
            case 32 -> 23;
            case 33 -> 13;
            case 34 -> 16;
            case 35 -> 11;
            case 36 -> 55;
            case 37 -> 54;
            case 38 -> 32;
            case 39 -> 40;
            case 40 -> 24;
            case 41 -> 19;
            case 42 -> 8;
            case 43 -> 7;
            case 44 -> 18;
            case 45 -> 42;
            case 46 -> 4;
            case 47 -> 61;
            case 48 -> 6;
            case 49 -> 35;
            case 50 -> 0;
            case 51 -> 41;
            case 52 -> 3;
            case 53 -> 22;
            case 54 -> 50;
            case 55 -> 43;
            case 56 -> 20;
            case 57 -> 56;
            case 58 -> 49;
            case 59 -> 45;
            case 60 -> 5;
            case 61 -> 2;
            case 62 -> 37;
            default -> 31;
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
        ModuleCategory.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "7\u0015\tN\u0010\u001d)\u001d\u0013\u0001r\u0001.\u0000";
        objectArray[1] = "\u0002jA\u0013&6\teP\\G8\u0002nT\u0006";
        objectArray[2] = Boolean.TYPE;
        ModuleCategory.f[2] = "java/lang/Boolean";
        objectArray[3] = "\u001eWbHW\u0013\u0002M`\u0014M\u0007\u0012N+\u0005I\u000f\u0014KqHD\u0016\u0018\u000bv\u001fV\u0012\u0014H+/w\u0013\u0002M`\u0014m\u0007\u0012NW\u0003B\u000f\u0002Qw\u001f";
        objectArray[4] = "U<K\u001fLiI&ICV}Y%\u0002RQn_`E_JyH(MR[o\u0014\u0007~TXyH+BR[}X\"I";
        objectArray[5] = Void.TYPE;
        ModuleCategory.f[5] = "java/lang/Void";
        objectArray[6] = "\u0010~SM\u000f>\fdQ\u0011\u0015*\u001cg\u001a\u0000\u0011\"\u001ab@M\u001c;\u0016\"f\u0016\u000e#\u001a~|\u0002\u001e >\\}";
        objectArray[7] = ">Gf\u0003\u0010\u0002\"]d_\n\u00162^/N\u000e\u001e4[u\u0003\u0003\u00078\u001bgH\u0003\u0003$Gd\u0003\u000f\u00185@mHL:>QtA\u000740AdJ\r\u0005(";
        objectArray[8] = "5mT\f/A>bECRY-eL\n";
        objectArray[9] = "i\r{3Ufw\u0005a|2gf\u001el&\u0014a";
        objectArray[10] = "Y*\u00045\u001a}E0\u0006i\u0000iU3Mx\u0007zSv\nu\u001cmD>\u0002x\r{\u0018\u0011-z\u0005mR";
        objectArray[11] = "\u000eEINo\u0001{eBA~N\u0006}QFw\u0007n";
        objectArray[12] = "8\u0016Ue,\u0013$\fW96\u00074\u000f\u001c(2\u000f2\nFe?\u0016>JT.?\u0012\"\u0016We3\t3\u0011^.p+8\u0000G';";
        objectArray[13] = "D(X\u001fmom\u0011D\u0005o3w\u0005T\u0006$\"p\u0016RCy$k\u0010^\u0003moL\u0001C\u0019c/x_";
        objectArray[14] = "J\u0011(uqrJ\u0011?)}}PZ?7}hW+mn-";
        objectArray[15] = Integer.TYPE;
        ModuleCategory.f[15] = "java/lang/Integer";
        objectArray[16] = "J=Y5sWV'[iiCF$\u0010xmK@!J5`RLaX~`VP=[5bMH\"_ue\fD=Y5DLF'_uup@)[idLF*";
        objectArray[17] = "Bk\u001b7R=^q\u0019kH)NrRzO:H7\tmI$^7(pM-_";
        objectArray[18] = "d\u0003:\u0017\"\u0002o\f+XO\u0006o\u0010\u001f\u0013}\u001bk\f/\u0013";
        objectArray[19] = "=1Y7\u001c9H\u0011R8\rv)\u001fY3\t,]";
        objectArray[20] = "Tbq`^2Xjp+\u0017>X`q!WsTbp\"\\>C#U#T(Cl~\"\\\u0011^~h";
        objectArray[21] = "q;\u0012U\u0004(o3\b\u001ai2w6\u0001W^4t4";
        objectArray[22] = "k\u0012\u0018|PY\u001e2\u0013sA\u0016\u007f<\u0018xEL\u000b";
        objectArray[23] = "<1\u0007EVgI\u0011\fJG((\u001f\u0007ACr\\";
        objectArray[24] = "\u0004%F\u001a\u001bxWtAK'*\u000e1\tcIA\u0004-\b\u001aM.W(IM',\u0005wF\u0018\u001e\u007fTp\u0017$";
        objectArray[25] = "\u001a\u0011}A#aT['C\u001c\u0000b6SpZ\u0003q&ZxV\u001ck'\u001c\bm*M\u0012dAm1O";
        objectArray[26] = "$m?\")\u0017v06vIh^Q\u001e^\u0004kE\u000fny%\u0014y5<$,@";
        objectArray[27] = "G,\u000bhAi\u0015q\u0002<!\u0018=\u000b-\u0018}SG,\u000bhAi\u0015q\u0002<";
        objectArray[28] = "8\u001c\u0015MpevVOOO3i\u001a.P =\u007f\u001a\u000eLOfi]\u001eF\"=g\u001b\f=";
        objectArray[29] = "@\\\u0014\u0001;{\u0012\u0001\u001dU[\u0004<e38f#\u0011\u0007\u0018\u00024~\u0018S";
        objectArray[30] = "N]c\u0011/B\t\u001ctMP\u0017\nPpJ+;\u001cK~T=1\u001aVt.m\n\t\u0012f\u0016*K\u001eN\u0019\u0017!\b\u0018Ta^!\u0013\u001a-";
        objectArray[31] = "\u001aZR--m\u001cP\u00104N0IMRP4$\u0014@W630J=";
        objectArray[32] = "P\u0017\u0013K\u0010\u0018\u0017V\u0004\u0017oZ\u0000\u001f\r\u001d\u0004Mm\f\u0011\u0010\u001dG\u0000]U\u0014W \u0006\u001f\r\u0006\bMW[\tLo\u001d\u001d\u001dV\u000bWZ\\\n\nt";
        objectArray[33] = "N$\u001d\u0006\u0019SFb\u001bd\u0003JJ\"\t\u0018\u0005L'f\u0007\u0018\u001fU\u001c`\rZ\u00066";
        objectArray[34] = "n\b\t\u001b\rLh\u0002K\u0002n\u00179\u00143\u000b\u001e\u000bPV\u0004\u0014\u0005\u000e(\u001f\u0004\u000f\u0007w";
        objectArray[35] = "R\u001b\u001c\u00038yZ]\u001aa(xV\u000e\u001ba\u007f$Y\u0001\u0005\u0013<zP\u0016a";
        objectArray[36] = " pzBkUr-s\u0016\u000b\u04c4\u001d{j\u0006i\u0014xs,\u0000";
        objectArray[37] = "ot\u001a\u00004!=)\u0013TTt?j0P1vR+\u0006CkdjlGT7\u001b";
        objectArray[38] = "*.3\u001cAYxs:H!\n\u0017}-H\u001e\u0013.. \u001eOc&>2\u001aQZu3dK!";
        objectArray[39] = "9z^\u0012d\u00143j@C\u001a]S*HR%\u000ekm\tEyqngB\u0017eI)&UK\u001a";
        objectArray[40] = "\u0015\u0014.\nG\u0012GI'^'pl?\u0013~}(\u0015\u0014.\nG\u0012GI'^";
        objectArray[41] = "J\u0001n\u0012t=\u0018\\gF\u0014]:%NfN\u0007J\u0001n\u0012t=\u0018\\gF";
        objectArray[42] = "Li]`=P\u001e4T4]!1BmY`\b\u001d2Qc2U\u0014f";
        objectArray[43] = "j\"\u0000C_O8\u007f\t\u0017?>\u0013\u0001!<cuj\"\u0000C_O8\u007f\t\u0017";
        objectArray[44] = "9tUA\tmk)\\\u0015i\u04b3\u0004|\u0000\u0017T0:wK\u0002PW8.[\u001e\r%{pR\ti";
        objectArray[45] = "F=_\fpBN{YnbKCAX\u001c;ZV'_\be'\u00160P\u0005r__0K\u0007\u000b";
        objectArray[46] = "\u0002\u0012da.sY\u001c\"sUdU\u0010>p)sB\u007fev3eJ\u000291'%8Cgi3zJ\u00009`$\u001e";
        objectArray[47] = "0bWx2\u0012b?^,R\u0478\r=K;mW5z\n,1";
        objectArray[48] = "x\nu2Tj*W|f4?(\u0014RbH=*\u000fcz~!\u0003\u0001|f4m5\u0012&t\f*t\u0005z\u000b\t2)Qy1[o \u0005\u0019";
        objectArray[49] = "Zv\u0018(c*\u001d7\u000ft\u001cn\u0000B\u0005hqh,o\u0019z\u001c/\u0017|]h$hVk\u0001\u0017";
        objectArray[50] = "\u001cr\u001a\u0014b+N/\u0013@\u0002\u01c1!-\u0014A;q\u001b\u007fIHo\u0011\u001d(\u0014Kfc^v\u001d\\\u0002";
        objectArray[51] = "\u000fc_!mU]>Vu\r\u0015_nRcq\u0002H\u0001\u000ehwPM9I)`\f2<Qt4\u000f\bn\f}`o";
        objectArray[52] = "B32mdj\u0010n;9\u0004\u001d/\r\u0013\u000eB\u0019;Qc6hi\u001fk1ka=";
        objectArray[53] = "fdu\u0018^Q49|L>4\u001c\\]m>V9j A\u0004\u0004dct";
        objectArray[54] = "8G#+J\t:\u0001!/#_j\u0002\u0004wBY|\u00136\u0013\u001c@n\u0007t,^\ri\u0000M";
        objectArray[55] = "|\u0004:x{A.Y3,\u001b\u0014,\u001a\u001d(g\u0016.\u0001, v\u0000A\u000f*<y\u0000$\u0007l:\u001b";
        objectArray[56] = "\re}P{\tJ$j\f\u0004_Wob\u0006x1\re}P{\tJ$j\f\u0004^\u000f-{\f:J\\hdo9AJ*xW~\u0000]v\u0007";
        objectArray[57] = "BC\fCI=\u0010\u001e\u0005\u0017)\u04c4\u007f\u001c\u0010\u0000\u0016xG[Q\u0017J";
        objectArray[58] = "x/\u0004G}Wx5Z\u001f\f\u03daH|\\\u001ar[:'\u0000\u001fb4";
        objectArray[59] = "\u0001V\"\u0018\bY\b\u0000+\fw\u001fj\u00071\u0010HLR@p\u0007\u00143WJ;U\b\u000b\u0010\u000b,\tw";
        Object[] objectArray2 = objectArray;
        objectArray[60] = "uVHL&c}\u0010N.!aUPOG,\u0006s\u0015\rR>8gFHM]i#\u0012IMc}pWV.";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ModuleCategory.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                ModuleCategory.e[n] = clazz = Class.forName(f[n]);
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
        Field field = ModuleCategory.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ModuleCategory.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ModuleCategory.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCategory.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCategory.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCategory.a(clazz3, string2, clazz2)) != null) {
                    ModuleCategory.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCategory.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCategory.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCategory.b(78931986271467L, 0L);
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
        Method method = ModuleCategory.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ModuleCategory.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ModuleCategory.a(l, l2);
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
                clazz3 = ModuleCategory.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCategory.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCategory.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCategory.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCategory.b(78931986271467L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCategory.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCategory.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCategory.b(78931986271467L, 0L);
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
            if (c == 'G' || c == '\u00cd' || c == '\u00d2' || c == '\u00d5') {
                field = ModuleCategory.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ModuleCategory.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ModuleCategory.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/module/ModuleCategory" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCategory.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleCategory.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


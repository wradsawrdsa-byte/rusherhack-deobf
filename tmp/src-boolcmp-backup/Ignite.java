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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3965;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.client.impl.invoke34;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Ignite
extends ToggleableModule {
    private final NumberSetting<Float> string125;
    private final Timer invoke3;
    private final NumberSetting<Float> string99;
    private final BooleanSetting field122;
    private final NumberSetting<Integer> field42;
    private final NullSettingImpl field624;
    private final BooleanSetting field466;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    public Ignite() {
        super("Ignite", "Light players up on fire with a flint and steel or fire charge", ModuleCategory.COMBAT);
        long l = a ^ 0x75CA1D43E015L;
        Ignite module_E96276 = this;
        long unused1 = 0x545A793CA04CA29BL ^ l;
        unused1 = 0x717E6EF25927BDD1L ^ l;
        Ignite module_E962762 = this;
        long unused2 = 0x7FFAEE7369B22EC9L ^ l;
        module_E96276.string125 = new NumberSetting<Float>("Reach", Float.valueOf(4.5f), Float.valueOf(0.0f), Float.valueOf(6.0f));
        Ignite module_E962763 = this;
        long unused3 = 0x771072B92BDA5993L ^ l;
        module_E962762.field42 = new NumberSetting<Integer>("Delay", 5, 2 & 5, (int)f);
        Ignite module_E962764 = this;
        long unused4 = 0x4E6EBACA1182EFD9L ^ l;
        module_E96276.field466 = new BooleanSetting("Swap", (4 ^ 5) != 0);
        Ignite module_E962765 = this;
        long unused5 = 0x2985DF38647D01B8L ^ l;
        module_E96276.field122 = new BooleanSetting("Rotate", (2 ^ 3) != 0);
        Ignite module_E962766 = this;
        long unused6 = 0x2B0F7652CE442FA7L ^ l;
        module_E96276.string99 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
        Ignite module_E962767 = this;
        boolean bl2 = (3 & 5) != 0;
        bl2 = (4 ^ 5) != 0;
        module_E96276.field624 = new NullSettingImpl().field425((5 >> 2) != 0, (2 & 5) != 0).method40(bl, bl, bl, bl2, bl2);
        Ignite module_E962768 = this;
        module_E96276.invoke3 = new Timer();
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[5 >> 3] = this.string99;
        module_E96276.field122.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[3 ^ 3] = this.string125;
        settingArray2[2 ^ 3] = this.field42;
        settingArray2[2] = this.field466;
        settingArray2[3] = this.field122;
        settingArray2[4] = this.field624;
        this.registerSettings(settingArray2);
    }

    /*
     * Exception decompiling
     */
    private class_1297 field546() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[DOLOOP]], but top level block is 6[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private boolean field617(class_1799 object) {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = a ^ 0x48E46520DF9DL;
                    int[] nArray = AutoTotem.field156();
                    Ignite module_E96276 = object2;
                    Object object2 = object;
                    object = module_E96276;
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl2 = ((class_1799)object2).method_31574(class_1802.field_8884);
                                        if (nArray != null) break block9;
                                        if (!bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Ignite.a(class_1512);
                                    }
                                    bl = ((class_1799)object2).method_31574(class_1802.field_8814);
                                    if (nArray != null) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw Ignite.a(class_1513);
                                }
                                if (!bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw Ignite.a(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw Ignite.a(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void method11(EventUpdate eventUpdate) {
        int n;
        Ignite module_E96276;
        Object object3;
        int[] nArray;
        long l;
        block28: {
            block29: {
                l = a ^ 0x1F7E93617EA0L;
                nArray = invoke34.field156();
                module_E96276 = object3;
                try {
                    Ignite module_E962762 = module_E96276;
                    n = ((Timer)((Object)Ignite.d("\u00e6", (Object)module_E962762, (long)-2777074107184096066L, (long)l))).ticksPassed((Integer)((Setting)((Object)Ignite.d("\u00e6", (Object)module_E962762, (long)-2776346841319525496L, (long)l))).getValue());
                    if (nArray != null) break block28;
                    if (n != 0) break block29;
                }
                catch (class_151 class_1512) {
                    throw (Throwable)Ignite.d("C", (Object)class_1512, (long)-2776734328444362788L, (long)l);
                }
                return;
            }
            n = InventoryUtils.findItemHotbar(module_E96276::field617);
        }
        int n2 = n;
        if (n != -1) {
            Ignite module_E962763;
            block35: {
                Object object;
                int n3;
                block33: {
                    class_3965 class_39652;
                    block34: {
                        block32: {
                            Object object2;
                            block30: {
                                block31: {
                                    object3 = Ignite.d("\u00d6", (Object)module_E96276, (long)-2774401117684023387L, (long)l);
                                    if (object3 == null) {
                                        return;
                                    }
                                    try {
                                        if (Ignite.d("\u00d6", (Object)Ignite.d("\u00d6", (Object)Ignite.d("\u00e6", (Object)Globals.mc, (long)-2782484719540823538L, (long)l), (Object)Ignite.d("\u00d6", (Object)object3, (long)-2775315710910516196L, (long)l), (long)-2777492120747009190L, (long)l), (long)-2777114673775478282L, (long)l) == false) {
                                            return;
                                        }
                                    }
                                    catch (class_151 class_1513) {
                                        throw (Throwable)Ignite.d("C", (Object)class_1513, (long)-2776734328444362788L, (long)l);
                                    }
                                    object3 = ((class_2338)((Object)Ignite.d("\u00d6", (Object)object3, (long)-2775315710910516196L, (long)l))).method_10074();
                                    try {
                                        object2 = Ignite.d("\u00d6", (Object)Ignite.d("\u00d6", (Object)Ignite.d("\u00e6", (Object)Globals.mc, (long)-2782484719540823538L, (long)l), (Object)object3, (long)-2777492120747009190L, (long)l), (long)-2777114673775478282L, (long)l);
                                        if (nArray != null) break block30;
                                        if (object2 == false) break block31;
                                    }
                                    catch (class_151 class_1514) {
                                        throw (Throwable)Ignite.d("C", (Object)class_1514, (long)-2776734328444362788L, (long)l);
                                    }
                                    return;
                                }
                                object2 = (Boolean)((Setting)((Object)Ignite.d("\u00e6", (Object)module_E96276, (long)-2775353001481026842L, (long)l))).getValue();
                            }
                            if (object2 != false) {
                                IRotationManager iRotationManager = RusherHackAPI.getRotationManager();
                                iRotationManager.updateRotation((class_2338)object3, (float)((class_2338)((Float)((Setting)((Object)Ignite.d("\u00e6", (Object)module_E96276, (long)-2774786766721659099L, (long)l))).getValue()).floatValue()));
                                class_39652 = iRotationManager.getLookRaycast((class_2338)object3);
                                try {
                                    if (class_39652.method_17783() == class_239.class_240.field_1333) {
                                        return;
                                    }
                                    break block32;
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)Ignite.d("C", (Object)class_1515, (long)-2776734328444362788L, (long)l);
                                }
                            }
                            class_39652 = new class_3965(class_243.method_24953((class_2382)object3), class_2350.field_11036, (class_2338)object3, (3 >> 2) != 0);
                        }
                        n3 = InventoryUtils.getSelectedHotbarSlot();
                        try {
                            try {
                                try {
                                    try {
                                        object = module_E96276.isEnabled(Ignite.d("\u00d6", (Object)Ignite.d("\u00e6", (Object)Globals.mc, (long)-2776242320897408593L, (long)l), (long)-2777004836190802062L, (long)l));
                                        if (nArray != null) break block33;
                                        if (object == false) {
                                        }
                                        break block34;
                                    }
                                    catch (class_151 class_1516) {
                                        throw (Throwable)Ignite.d("C", (Object)class_1516, (long)-2776734328444362788L, (long)l);
                                    }
                                    object = (Boolean)((Setting)((Object)Ignite.d("\u00e6", (Object)module_E96276, (long)-2774445389176628362L, (long)l))).getValue();
                                    if (nArray != null) break block33;
                                }
                                catch (class_151 class_1517) {
                                    throw (Throwable)Ignite.d("C", (Object)class_1517, (long)-2776734328444362788L, (long)l);
                                }
                                if (object != false) {
                                }
                                break block34;
                            }
                            catch (class_151 class_1518) {
                                throw (Throwable)Ignite.d("C", (Object)class_1518, (long)-2776734328444362788L, (long)l);
                            }
                            InventoryUtils.setHotbarSlot(n2);
                        }
                        catch (class_151 class_1519) {
                            throw (Throwable)Ignite.d("C", (Object)class_1519, (long)-2776734328444362788L, (long)l);
                        }
                    }
                    try {
                        Ignite.d("\u00d6", (Object)Globals.mc.field_1761, (Object)Ignite.d("\u00e6", (Object)Globals.mc, (long)-2776242320897408593L, (long)l), (Object)((Object)class_1268.field_5808), (Object)class_39652, (long)-2782109967344839950L, (long)l);
                        Ignite.d("\u00e6", (Object)Globals.mc, (long)-2776242320897408593L, (long)l).setNotify(((Object)class_1268.field_5808));
                        module_E962763 = module_E96276;
                        if (nArray != null) break block35;
                        object = (Boolean)((Setting)((Object)Ignite.d("\u00e6", (Object)module_E962763, (long)-2774445389176628362L, (long)l))).getValue();
                    }
                    catch (class_151 class_15110) {
                        throw (Throwable)Ignite.d("C", (Object)class_15110, (long)-2776734328444362788L, (long)l);
                    }
                }
                try {
                    if (object != false) {
                        InventoryUtils.setHotbarSlot(n3);
                    }
                }
                catch (class_151 class_15111) {
                    throw (Throwable)Ignite.d("C", (Object)class_15111, (long)-2776734328444362788L, (long)l);
                }
                module_E962763 = module_E96276;
            }
            ((Timer)((Object)Ignite.d("\u00e6", (Object)module_E962763, (long)-2777074107184096066L, (long)l))).reset();
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x6E03B8387A4L;
        return String.valueOf(this.field42.getValue());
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x56C3;
        if (c[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/Ignite", exception);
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
            Ignite.c[n2] = Ignite.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Ignite.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Ignite" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 60;
            case 1 -> 43;
            case 2 -> 59;
            case 3 -> 11;
            case 4 -> 48;
            case 5 -> 37;
            case 6 -> 53;
            case 7 -> 45;
            case 8 -> 25;
            case 9 -> 52;
            case 10 -> 20;
            case 11 -> 54;
            case 12 -> 7;
            case 13 -> 42;
            case 14 -> 46;
            case 15 -> 6;
            case 16 -> 33;
            case 17 -> 5;
            case 18 -> 35;
            case 19 -> 0;
            case 20 -> 22;
            case 21 -> 62;
            case 22 -> 24;
            case 23 -> 1;
            case 24 -> 49;
            case 25 -> 31;
            case 26 -> 51;
            case 27 -> 23;
            case 28 -> 2;
            case 29 -> 19;
            case 30 -> 32;
            case 31 -> 16;
            case 32 -> 40;
            case 33 -> 39;
            case 34 -> 47;
            case 35 -> 55;
            case 36 -> 8;
            case 37 -> 29;
            case 38 -> 27;
            case 39 -> 17;
            case 40 -> 14;
            case 41 -> 30;
            case 42 -> 3;
            case 43 -> 61;
            case 44 -> 50;
            case 45 -> 38;
            case 46 -> 21;
            case 47 -> 15;
            case 48 -> 18;
            case 49 -> 10;
            case 50 -> 57;
            case 51 -> 41;
            case 52 -> 36;
            case 53 -> 4;
            case 54 -> 56;
            case 55 -> 12;
            case 56 -> 58;
            case 57 -> 44;
            case 58 -> 28;
            case 59 -> 26;
            case 60 -> 63;
            case 61 -> 34;
            case 62 -> 13;
            default -> 9;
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
        Ignite.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "S\u001f\u001e,p#S\u001f\tp|,IT\tn|9N%[:-x";
        objectArray[1] = "Cqn\u0000eCCqy\\iLY:yBiY^K+\u00191\u0018";
        objectArray[2] = "eX1x:teX&$6{\u007f\u0013&:6nxbtan$";
        objectArray[3] = Boolean.TYPE;
        Ignite.i[3] = "java/lang/Boolean";
        objectArray[4] = "GChSg\u001b[Yj\u000f}\u000fKZ!\u001ey\u0007M_{S|\u0003X]!\u01d0";
        objectArray[5] = "-a";
        objectArray[6] = "N\u0004%A5VR\u001e'\u001d/BB\u001dl\f+JD\u00186A.NQ\u001al\u00ad";
        objectArray[7] = "*Rx/=~*Ros1q0\u0019om1d7h=4a";
        objectArray[8] = "\u0018v[\u0010\u00026\u0018vLL\u000e9\u0002=LR\u000e,\u0005L\u001e\fVh";
        objectArray[9] = ">Jo\tag>JxUmh$\u0001xKm}#p)\u0014?6";
        objectArray[10] = "?\u000f\u0002Fbb?\u000f\u0015\u001anm%D\u0015\u0004nx\"5EQ9>";
        objectArray[11] = "S[@'xfS[W{tiI\u0010Wet|Na\u0006:,+^RUzfP\u000f\n\u0004";
        objectArray[12] = "g\u0006mtX\u000b{\u001co(B\u001fk\u001f$9E\fmZy?^\na\u001amtd\u000be\u0016o(y\u001b|\u0000c4M";
        objectArray[13] = "!W\r~\u0004%!W\u001a\"\b*;\u001c\u001a<\b?<mJaY";
        objectArray[14] = "Bii4o3Bi~hc<X\"~vc)_S*.4";
        objectArray[15] = "\u001fK,lT\u0001\u0003Q.0N\u0015\u0013Re!I\u0006\u0015\u00178'R\u0000\u0019W,lu\u0011\u0004M\",A";
        objectArray[16] = "w3B7\t_|<SxhQw7W\"";
        objectArray[17] = "}~bV\u0006@ad`\n\u001cTqg+\u001b\u0018\\wbqV\u0015E{\"p\f\u001dYa\"L\u0016\u0002P|xj\n\r`fei\u000b";
        objectArray[18] = Integer.TYPE;
        Ignite.i[18] = "java/lang/Integer";
        objectArray[19] = Void.TYPE;
        Ignite.i[19] = "java/lang/Void";
        objectArray[20] = "EM}SA,EMj\u000fM#_\u0006j\u0011M6Xw?N\u001a";
        objectArray[21] = "\u0003,Gl3\"\u0003,P0?-\u0019gP.?8\u001e\u0016\u0005qf";
        objectArray[22] = ",\u0006\r6\u000eU'\t\u001cyiW2\u0002\u001c2R";
        objectArray[23] = "u;\u0017|eK~4\u00063\tHp6\u0004|%";
        objectArray[24] = " +5\u00068J<17Z\"^,2|K&V*7&\u0006+O&w\u0000]9W*+\u001aI)T\u000e\t\u001b";
        objectArray[25] = "\u0000\u0014@g\u0013\u0017\u001c\u000eB;\t\u0003\f\r\t*\r\u000b\n\bSg\u0000\u0012\u0006HT0\u0012\u0016\n\u000b\t\u00003\r\u001b\u0007S \u000e\f\"\u0007I(\u0006\u0007\u001d";
        objectArray[26] = "%4V=\u0007\u001e;<LrO\u001e!6T5F\u0005a\u0005R9M\u0002,4T9";
        objectArray[27] = "CbT\u001fecCbCCilY)C]iy^X\u0011\u0003>2";
        objectArray[28] = ";C)Mq\u0012'Y+\u0011k\u00067Z`\u0000l\u00151\u001f=\u0006w\u0013=_)MA\b;]+\u0002m41E:\nm\u0000";
        objectArray[29] = "Y\u0005\u0016!@5Y\u0005\u0001}L:CN\u0001cL/D?S=\u001be";
        objectArray[30] = ".CZ@\u001e\u000e2YX\u001c\u0004\u001a\"Z\u0013\r\u0003\t$\u001fH\u001a\u0005\u00172\u001fi\u0007\u0001\u001e3";
        objectArray[31] = "\u0012bl\u001b$-\u0012b{G(\"\b){Y(7\u000fX*\u0003qt";
        objectArray[32] = "\"R'\\kj\"R0\u0000ge8\u00190\u001egp?haA33";
        objectArray[33] = "iTI 1\u0007iT^|=\bs\u001f^b=\u001dtn\u000f:o";
        objectArray[34] = "qE\u0018!w6qE\u000f}{9k\u000e\u000fc{,l\u007f^<\"m";
        objectArray[35] = Float.TYPE;
        Ignite.i[35] = "java/lang/Float";
        objectArray[36] = "/D6\"R~$K'm:~*D4";
        objectArray[37] = "N6z{\u0003NR,x'\u0019ZB/36\u001dRD*i{\u0010KHjZ9\u001eY@(n";
        objectArray[38] = "#\u0017\u0010vR'?\r\u0012*H3/\u000eY;L;)\u000b\u0003vA\"%K\u0002,I>?K 7R>(0\u00031L!";
        objectArray[39] = "\u0017u\u000f)\u000e2\t}\u0015fl.\u000e`";
        objectArray[40] = "J\"wR1\u001fT*m\u001dV\u001eE1`Gp\u0018";
        objectArray[41] = "Z\u0012=$xvF\b?xbbV\u000btifjP\u000e.$cnE\ft\u020d";
        objectArray[42] = "bt/YbyKM3C`%QY#@+4VJ%\u0005v2ML)Ebyj]4_l9^\u0003";
        objectArray[43] = "\u00060\u0003\u0014\u0004v\u001a*\u0001H\u001eb\n)JY\u001aj\f,\u0010\u0014\u0017s\u0000l\u0002_\u0017w\u001c0\u0001\u0014\u001bl\r7\b_XN\u0006&\u0011V\u0013@\b6\u0001]\u0019q\u0010";
        objectArray[44] = "<lt:W\u0002 vvfM\u00160u=wI\u001e6pg:D\u0007:0f}\u000b\u0000:pw{RY\u0004w}pJ\u0000\u0005wvcm\u0016=z\u007fqW52mv";
        objectArray[45] = "l@\u0010;U#gO\u0001t(;tH\b=";
        objectArray[46] = Double.TYPE;
        Ignite.i[46] = "java/lang/Double";
        objectArray[47] = "I\rv x*U\u0017t|b>E\u0014?me-CQsgd;\b=x`n\u0012G\u0011pio-d\u001ebk";
        objectArray[48] = "V\u000b\n-\u0014aJ\u0011\bq\u000euZ\u0012C`\n}\\\u0017\u0019-\u0007dPW\u000bf\u0007`L\u000b\b-\u000b{]\f\u0001fHYV\u001d\u0018o\u0003";
        objectArray[49] = "3\u001a)\u0002iD\u001a#5\u0018k\u0018\u00007%\u001b \t\u0007$#^}\u000f\u001c\"/\u001eiD;32\u0004g\u0004\u000fm";
        objectArray[50] = "EZK\u00029\u0010BX\u001dXS\u0007@UvB95AEQ^5\u0001W9\\\u00007\u0016\u0015C\u0015@>\u0007,UA]h_^\u0004SO,n";
        objectArray[51] = "\u0019t),K4Z\u007f(=(nKc5*D\\\u001f j}\u0013\u000b\u0016#1-H7Dbj!(";
        objectArray[52] = "+puU<\u0019?n?T\u0004\u001a,s0SC\nE|(Pf\u0005?*,T:d+puU<\u0019?n?T\u0004";
        objectArray[53] = "i)\t)z%\u007ffV(\u0010\u0000SQ#\u0001LKi)\t)z%\u007ffV(";
        objectArray[54] = "W\u0016\u0005G\u007f>P\u0014S\u001d\u0015/S\t=\u0013q=Su\t\u0010m L\u0005\u0004\u0015z'>";
        objectArray[55] = "L[V)\u0016\u000e\u000e\u001aG|qC2\u001eS{\n^S\u0010N;\u000boL\u000f\u0002>@\u000eB\u0012B?q";
        objectArray[56] = "^\u0004\r'\fk\u0004\u0019M*mkY\u00061}\u0011z]\u0000*~\nl4\u0011\u0014t\u000fqNG\u0010pS\u0010X\u0016\u0013!\\b\t\u0004\u0001em";
        objectArray[57] = "B\u001b)FB@\u0014\u001c-T;G\u0012\u0010\"Cl\u0010LC\u007f/V\u0013CA{\u0010VT\u000fD";
        objectArray[58] = ".- \u001d\u001a&x*$\u000fc!~&+\u00184v!{pt\rta0)\n_2a+";
        objectArray[59] = "!\nAXGQ!\nRO;R)Q_PR^\u0010__@V8tOBPTXw\u000b[\u0005;";
        objectArray[60] = "VaCBxT\u0016j\u000fQ\u0002\u0004Pm\tD~\u0002V\u0000\tRs\u001e\\b\u0013Kn\u0000,";
        objectArray[61] = "d'\u0004Mew4f\u0000\u001f\u001e\u0194^`EFod3%[\u0004~\u000e";
        objectArray[62] = "t,JU\u0013_8\"\u000eDcX( UY\u000fj{e\r\u0002c\\9!XX\u001fS82\n>\u000fQ'g\u0004L^C5#5";
        objectArray[63] = "\u0015`eU[B\u0015')Pf\u0018\u0015&5\u000e\n*BjdWfL\b%>\u0019\u0004\u0000\u0006a/i\u0007\u0001\u000573\u0015\b\u0000\u0016eUV\r\u0001\u00199j\u0015\u0006\u0000\bZ6\u0000\u0004\u0001\u00195-\r\u0001Gx";
        objectArray[64] = "E~\u0017}p;\u0001?H'I:\u0016;G}%\bA{\u001a#t_E)U$9`\u0010zK\"I";
        objectArray[65] = "C08[IXYlq\u001b8\u001bFf\"Q`\u000e\\v,F8\fBc#KBZFg\u007f*\u0002\u001e^`.J\u0001ZG5A";
        objectArray[66] = "K#lhcw@dm6\u001e!F$Thy-q1adw5WX.alp[g{2rv+g{s\u007f-\u0014$prnN";
        objectArray[67] = "~A\u0014\u0011SOtYP\u001b(\u001avL\u000e\u0004D(!\f_^\u0013\u007f|\rQXW\u001c Z\u0004R(\u001ajJ\u001c\u0018\u0018\u0010r\u000e\u0016c";
        objectArray[68] = "}S\u0004g8}}S\u0017pDj{\u000b\u0003o\u0003z\u0012U\u0007{){rVCb|\u0014}S\u0004g8}}S\u0017pD";
        objectArray[69] = "F\u0017\t\u001b/:\u0011\fQd$:\u001b\u0001\u00023zkFYn\u001a8)\u0016\u0002S\u0018z4";
        objectArray[70] = "D.^\u001c}WK/MN\u001bED?G\u001dL\u0016\u0015j\u0013qzWX?E\ruVKm";
        objectArray[71] = "l$eM`P< 5U\u0012\u042ePy>D{\u00066$=Sx";
        objectArray[72] = "^A83DE\u0003B/0}B\bN,7\u0018N\bY?>}\\\fB. \u0003\u001aU@:ZMG\u0000Lo<\u0010D\u0017OV";
        objectArray[73] = "\u00047Q\u000e\u00006T3\u0001\u0016r\u053c8!\u0010\u000b\n6Q9\u0003T\u0003";
        objectArray[74] = "\u0018\b[2\u0013\u0001H\f\u000b*a\u0505$\\\u0002-\u0007\u0007\u001eZ[mQn\u001e\u001c\u001d8\u000e\u000e\u001dX\u0004ma";
        objectArray[75] = "\u001e\fva3I[_!2\f\u0018\u0002R$\u007fR\u001f\u0002H \u0003k\b\u0002\f1xj\u001f^EM";
        objectArray[76] = "6.3W38f*cOA\u0415\n 4\u0000*34\u007ftB%";
        objectArray[77] = "5tM\u0011f\u007fep\u001d\t\u0014\u04cd\t'KFs)mc\n\u0019)\u0010";
        objectArray[78] = "l\u0019\u001f\\\\W9J\u0001Z,\r?\u000b\r\u0005@?kOU]\u0010hl\u0019\u001f\\\\W9J\u0001Z,";
        objectArray[79] = "\ro\u00042Z>]kT*(\u04c612_;AhWo\\,B";
        objectArray[80] = "i{\u001dn hgf]o\u0011w~p^xVg\u0017~Imq{gsLzv\ti{\u001dn hgf]o\u0011";
        objectArray[81] = "<[+\u001emAl_{\u0006\u001f\u00c3\u0000\u0006p\u0017v\u0017f[s\u0000u";
        objectArray[82] = "W\u0006\re|C\u0014\n\f~\u0012VC\u0015#dnXR\b\u0003y\u0012COY\u0001x#\u0003D\u0015\u0012\u0002";
        objectArray[83] = "{=IT~@-:MF\u0007G+6BQP\u0010ua\u001a=6Y50V_zWq!";
        objectArray[84] = "$'R\u001eMns<\naFny1Y6\u0018?-i5\u001fZ}t2\b\u001d\u0018`";
        objectArray[85] = "zy!\nt'``<\u0014\u0004#mv,qn/xf\"\u0001c*oaP";
        objectArray[86] = "i\u000f]W\u00115q\u001c\u0002^~2\u0012O\u0006\u001f\u0019ev\u000bG@C\\(\bFB\u0011<+L_\u0017~";
        objectArray[87] = "iv\n\u0006A#}h@\u0007y?aml\u0004\u001d#j\u0011Y\b\u0017<fk\u000f\f\u0013`\u0007";
        objectArray[88] = "aN>=]\u0016cWr2&\u0001\u001e@#|]\u001c\u007fN><\\-`Qr9\u0017LnL28&";
        objectArray[89] = "k\u001dD-\u001comD\u0004{u0?\u0007\\,\u0019\u0002iB\u0001tIU,\tN+\u0012h.KSKO,+\u0016S+Lh2C<";
        objectArray[90] = "ux\b6@\u0003bb\u00072#\u0018hh\u0005(_\u000f\u007f\\\t/_\u0003ch\u001fSR]a\u007f])\u001b\u001dhnd?O\u0000>6\u0016n]\u0012z\u0007";
        objectArray[91] = "pM\u0011\u0015\u001cz\"\fJ\u0019|(!\u001c\u0011\u0019+\u007f{JNuLz$\u0011\u0015I\u001e;\u007f\u001d";
        objectArray[92] = ";\u0012\u007fd=\u0015 H>`F\u00156V]y:\u0013'K`x\u0003\u0013=Chs<z;Q{y;C0\u0016z'F";
        objectArray[93] = "n+Ry+V46\u0012tJCe3B\u00056@a\u0015I8 D~UOytW83\u0014)!D\u0004>K*(L~hO.t-";
        objectArray[94] = "Ki]\u0007gqQp@\u0019\u0017sXmj\u0011go1,U\u0005z|Q/\u0011\u001c/\u0013";
        objectArray[95] = "\u00158\u0019(t\u0006E<I0\u0006\u013e)6\u001e\u007fm\r\u0017i^=b";
        objectArray[96] = "[\u007f]TS\rA#\u0014\u0014\"HR9IY\"^S \u001f\u0014P\u000fA2[%";
        objectArray[97] = "\u001dl.5\u000baO*..mz\u001e+0)\u0001HCljvm!\u001d%n>RtN;hN\b$M*`>\u001fgLjP";
        objectArray[98] = "z} 1jn?.wbU/k f>\u0012?\u0002#e7l-y\"rk%Qz} 1jn?.wbU";
        objectArray[99] = "`w8\"[\u0012xdg+4\u0477\u001b3##Y\u0014{0g:\f{!p#7[\u001b\"4:b4\u0000ek\"5]\u0018v4+Z";
        objectArray[100] = "W/85ux@$e$\u000b|S#83\\+\u000bvga\u000bwS*6!a`Xw'";
        objectArray[101] = "|dz&: &y:+[4{f]v?6}fkw\u001b<jpoa\u0000?qf\u0006p>5t{|&:1(\u001a";
        objectArray[102] = "\u0011(3&2\u001b\u0006k2f\u0002\u000e\u0019om<n<N-7b?kNjt6m\u000bM.mc\u0002";
        objectArray[103] = "nC{k+\u007f>G+sY\u00cbRJyu(amP%<h";
        objectArray[104] = "\")B1+on'\u0006 [h~%]=7Z-a\u0001e[4u![3a2,a\rZ";
        objectArray[105] = "vgoT\u00137:i+Ec0*kpX\u000f\u0002z(+\u000eck~'w\u0006\u0007/?x-?\u0004+#.lD\u0005<\u007fg\u0010";
        objectArray[106] = "\nL-\"C>\u0001\u000b,|>z\u0012[89S]\rK89_`\f7o+L9\u001a\b:xR?jP/!\u0007{\u0011Q8}N\u0007\u0006[3~\u000fuWI!:>";
        objectArray[107] = "~%W9_\ff6\b00\u03a1\u0005aL8]\neb\b!\be?\"L,_\u0005<fUy0_|\"X.P\\8;\rA\n\u001c|6Z!\tXec5{I\u001ch4Ux\r\u0005=[N?R\u001dj2V,\r\u0014\u0005";
        objectArray[108] = "~\r\u0002\t\u0019a.\tR\u0011kgB]]\u0000Zw-\u0019\u0002SS\u000e\u007f\u0000S_\u0012a;_\u0000Vk";
        Object[] objectArray2 = objectArray;
        objectArray[109] = "\u0006_t3\u000ef\u0003Ip9dn\u0015&;>\u000bb\u0007Om9\u000fp";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Ignite.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Ignite.g[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = Ignite.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Ignite.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Ignite.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Ignite.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Ignite.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Ignite.o(clazz3, string2, clazz2)) != null) {
                    Ignite.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Ignite.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Ignite.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Ignite.D(1150190014621272L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Ignite.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Ignite.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Ignite.C(l, l2);
        Object object = g[n];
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
                clazz3 = Ignite.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Ignite.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Ignite.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Ignite.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Ignite.D(1150190014621272L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Ignite.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Ignite.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Ignite.D(1150190014621272L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e6' || c == '\u00e5' || c == '\u00da' || c == 'n') {
                field = Ignite.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Ignite.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Ignite.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Ignite" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Ignite.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Ignite.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}


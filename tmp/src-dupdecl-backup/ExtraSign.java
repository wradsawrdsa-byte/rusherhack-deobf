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
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2877;
import net.minecraft.class_3545;
import net.minecraft.class_7743;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractSignEditScreen;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class ExtraSign
extends ToggleableModule {
    private long string110;
    private final BooleanSetting invoke80;
    private final BooleanSetting invoke134;
    private final StringSetting field483;
    private final List<class_3545<class_2877, Long>> string89;
    private final BooleanSetting invoke20;
    private final BooleanSetting field201;
    private final StringSetting field410;
    private final StringSetting string79;
    private final BooleanSetting invoke28;
    private final StringSetting decode4;
    private final BooleanSetting field407;
    private final StringSetting field300;
    private final NumberSetting<Integer> field497;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map l;
    private static final Object[] m;
    private static final String[] n;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private long field589(String[] stringArray) {
        int n;
        long l = a ^ 0x16C25D818B36L;
        ExtraSign module_374534 = object2;
        HashSet<Character> hashSet = new HashSet<Character>((int)60);
        reference var6_5 = ExtraSign.e("x", (int)24797, (long)(0x4B2BD8A7AFC156DEL ^ l));
        int n2 = 5 >> 3;
        int n3 = stringArray.length;
        int n4 = RusherhackImpl33.field192();
        int n5 = n = 3 & 4;
        block8: while (n5 < n3) {
            block12: {
                Object object;
                block11: {
                    object = stringArray[n];
                    try {
                        if (n4 != 0) break block11;
                        if (object == null) break block12;
                    }
                    catch (class_151 class_1512) {
                        throw ExtraSign.a(class_1512);
                    }
                    object = object2 = ((String)object2).trim().toLowerCase();
                }
                try {
                    n5 = ((String)object).isEmpty() ? 1 : 0;
                    if (n4 != 0) continue;
                    if (n5 != 0) break block12;
                }
                catch (class_151 class_1513) {
                    throw ExtraSign.a(class_1513);
                }
                ++n2;
                hashSet.clear();
                char[] cArray = ((String)object2).toCharArray();
                Object object2 = cArray;
                int n6 = cArray.length;
                int n7 = 5 >> 3;
                try {
                    try {
                        while (n7 < n6) {
                            int n8;
                            int n9 = n8++;
                            hashSet.add(Character.valueOf((char)object2[n9]));
                            n5 = n8;
                            if (n4 != 0) continue block8;
                        }
                    }
                    catch (class_151 class_1514) {
                        throw ExtraSign.a(class_1514);
                    }
                }
                catch (class_151 class_1515) {
                    throw ExtraSign.a(class_1515);
                }
                var6_5 += ExtraSign.e("x", (int)32532, (long)(0x5165BCC4B3CFC915L ^ l)) * (long)hashSet.size();
            }
            n5 = ++n;
        }
        if (n2 > 5 >> 2) {
            var6_5 += ExtraSign.e("x", (int)28252, (long)(0x2B2C3F0D2A90585EL ^ l)) * (long)n2;
        }
        return (long)var6_5;
    }

    @Subscribe
    private void field94(EventUpdate object) {
        block16: {
            List<class_3545<class_2877, Long>> list;
            Iterator<class_3545<class_2877, Long>> iterator;
            int n;
            long l;
            block17: {
                boolean bl;
                block15: {
                    l = a ^ 0x7E0B73E16056L;
                    n = RusherhackImpl33.field192();
                    ExtraSign module_374534 = iterator;
                    iterator = object;
                    object = module_374534;
                    try {
                        try {
                            try {
                                bl = (Boolean)((ExtraSign)object).invoke20.getValue();
                                if (n != 0) break block15;
                                if (bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1512) {
                                throw ExtraSign.a(class_1512);
                            }
                            list = ((ExtraSign)object).string89;
                            if (n == 0) {
                            }
                            break block17;
                        }
                        catch (class_151 class_1513) {
                            throw ExtraSign.a(class_1513);
                        }
                        bl = list.isEmpty();
                    }
                    catch (class_151 class_1514) {
                        throw ExtraSign.a(class_1514);
                    }
                }
                try {
                    if (!bl) {
                        list = ((ExtraSign)object).string89;
                    }
                    break block16;
                }
                catch (class_151 class_1515) {
                    throw ExtraSign.a(class_1515);
                }
            }
            iterator = list.iterator();
            while (true) {
                block18: {
                    if (!iterator.hasNext()) break;
                    class_3545<class_2877, Long> class_35452 = iterator.next();
                    class_2877 class_28772 = class_35452.method_15442();
                    try {
                        if (n == 0) {
                            if (System.currentTimeMillis() - class_35452.method_15441() <= ExtraSign.m("i", (Object)object, (Object)class_28772.method_12508(), (long)-7602581128431863853L, (long)l)) continue;
                        }
                        break block18;
                    }
                    catch (class_151 class_1516) {
                        throw ExtraSign.a(class_1516);
                    }
                    Globals.mc.field_1724.field_3944.method_52787(class_28772);
                    iterator.remove();
                }
                if (n != 0) break;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string127(EventScreen$Initialize object) {
        boolean bl;
        block9: {
            ExtraSign module_374534;
            block10: {
                Object object2;
                int n;
                block8: {
                    long l = a ^ 0x46EDDBE70388L;
                    n = RusherhackImpl33.field535();
                    module_374534 = object3;
                    object2 = object3 = ((EventScreen)object).getScreen();
                    try {
                        try {
                            if (n == 0) break block8;
                            if (!(object2 instanceof class_7743)) return;
                        }
                        catch (class_151 class_1512) {
                            throw ExtraSign.a(class_1512);
                        }
                        object2 = object3;
                    }
                    catch (class_151 class_1513) {
                        throw ExtraSign.a(class_1513);
                    }
                }
                object = (class_7743)object2;
                try {
                    bl = (Boolean)module_374534.field201.getValue();
                    if (n == 0) break block9;
                    if (!bl) break block10;
                }
                catch (class_151 class_1514) {
                    throw ExtraSign.a(class_1514);
                }
                Object object3 = (IMixinAbstractSignEditScreen)object;
                object3.getMessages()[3 & 4] = (String)module_374534.field483.getValue();
                object3.getMessages()[3 & 5] = (String)module_374534.field300.getValue();
                object3.getMessages()[2] = (String)module_374534.field410.getValue();
                object3.getMessages()[3] = (String)module_374534.string79.getValue();
            }
            module_374534.string110 = System.currentTimeMillis();
            bl = (Boolean)module_374534.invoke28.getValue();
        }
        try {
            if (!bl) return;
            ((class_7743)object).method_25419();
            return;
        }
        catch (class_151 class_1515) {
            throw ExtraSign.a(class_1515);
        }
    }

    public ExtraSign() {
        super("ExtraSign", "Modifications to signs", ModuleCategory.MISC);
        long l = a ^ 0x55F86F94D7BCL;
        long unused0 = 0x16D6FC33FEB4058EL ^ l;
        long unused1 = 0x41639CB7346DD37EL ^ l;
        ExtraSign module_374534 = this;
        long unused2 = 0x4B04C423EFC5CCB3L ^ l;
        this.invoke134 = new BooleanSetting("ColoredSigns", 5 >> 2);
        ExtraSign module_3745342 = this;
        long unused3 = 0x414873845DFE9D3AL ^ l;
        module_374534.field201 = new BooleanSetting("AutoSign", 5 >> 3);
        ExtraSign module_3745343 = this;
        long unused4 = 0x6BDEA129673CD81AL ^ l;
        long unused5 = 0x8F8149A22346779L ^ l;
        this.field483 = new StringSetting("Line1", "buy rusherhack").setNameVisible((3 ^ 3) != 0);
        ExtraSign module_3745344 = this;
        long unused6 = 0x60314EFD182793E9L ^ l;
        long unused7 = 0x492D7DEB03EF088EL ^ l;
        this.field300 = new StringSetting("Line2", "today at").setNameVisible((5 >> 3) != 0);
        ExtraSign module_3745345 = this;
        long unused8 = 0xA9B5CAEEC518693L ^ l;
        long unused9 = 0x1E0166B737092725L ^ l;
        this.field410 = new StringSetting("Line3", "rusherhack.org").setNameVisible((5 >> 3) != 0);
        ExtraSign module_3745346 = this;
        long unused10 = 0x237577A05DBC8BF8L ^ l;
        long unused11 = 0x1E28604B395B664L ^ l;
        this.string79 = new StringSetting("Line4", "buy rusherhack").setNameVisible((3 & 4) != 0);
        ExtraSign module_3745347 = this;
        long unused12 = 0x3BF77844CC1C692AL ^ l;
        this.invoke80 = new BooleanSetting("AutoUpdate", (2 & 5) != 0).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0xDC8BCE20E25L;
                    int n = RusherhackImpl33.field535();
                    try {
                        try {
                            bl = (Boolean)this.invoke28.getValue();
                            if (n == 0) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ExtraSign.a(class_1512);
                        }
                        return (4 ^ 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw ExtraSign.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        ExtraSign module_3745348 = this;
        long unused13 = 0x60A45E30B4298EA9L ^ l;
        module_3745348.invoke28 = new BooleanSetting("AutoClose", 3 >> 2);
        ExtraSign module_3745349 = this;
        long unused14 = 0xD94517C56059B97L ^ l;
        this.field407 = new BooleanSetting("DateAppend", (4 ^ 5) != 0);
        ExtraSign module_37453410 = this;
        long unused15 = 0x6214BA6D5DDC98E1L ^ l;
        module_3745349.field497 = new NumberSetting<Integer>("Line", 4, 3 & 5, 4).clampMin().clampMax();
        ExtraSign module_37453411 = this;
        long unused16 = 0x69EEA0F21F6328DAL ^ l;
        long unused17 = 0x685130486411984CL ^ l;
        this.decode4 = new StringSetting("Format", "MM-dd-yyyy").setNameVisible((3 & 4) != 0);
        ExtraSign module_37453412 = this;
        long unused18 = 0x188B07845FC9D3D5L ^ l;
        this.invoke20 = new BooleanSetting("Strict", (2 ^ 3) != 0);
        this.string110 = System.currentTimeMillis();
        ExtraSign module_37453413 = this;
        this.string89 = new ArrayList<class_3545<class_2877, Long>>();
        Setting[] settingArray = new Setting[6];
        settingArray[3 & 4] = this.field483;
        settingArray[3 >> 1] = this.field300;
        settingArray[2] = this.field410;
        settingArray[3] = this.string79;
        settingArray[4] = this.invoke80;
        settingArray[5] = this.invoke28;
        this.field201.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.field497;
        settingArray2[3 & 5] = this.decode4;
        this.field407.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 ^ 3] = this.invoke134;
        settingArray3[5 >> 2] = this.field201;
        settingArray3[2] = this.field407;
        settingArray3[3] = this.invoke20;
        this.registerSettings(settingArray3);
    }

    private static /* synthetic */ boolean lambda$sendPacket$1(class_2877 object, class_3545 object2) {
        long l = a ^ 0x30A73ED73FF2L;
        class_2877 class_28772 = object;
        object = object2;
        object2 = class_28772;
        return ((class_2877)((class_3545)object).method_15442()).equals(object2);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void invoke4(EventPacket$Send var1_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [23[CASE]], but top level block is 10[TRYBLOCK]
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

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Exception a(Exception exception) {
        return exception;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x48C7;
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
                throw new RuntimeException("org/rusherhack/client/impl/ExtraSign", exception);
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
            ExtraSign.c[n2] = ExtraSign.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ExtraSign.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ExtraSign" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3DE3;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ExtraSign", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ExtraSign.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ExtraSign.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ExtraSign" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4B06;
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])ExtraSign.l.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ExtraSign.l.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ExtraSign", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            ExtraSign.k[n2] = l4;
        }
        return k[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ExtraSign.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ExtraSign" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ExtraSign.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 23;
            case 1 -> 43;
            case 2 -> 33;
            case 3 -> 10;
            case 4 -> 59;
            case 5 -> 47;
            case 6 -> 58;
            case 7 -> 7;
            case 8 -> 2;
            case 9 -> 40;
            case 10 -> 38;
            case 11 -> 14;
            case 12 -> 21;
            case 13 -> 29;
            case 14 -> 50;
            case 15 -> 17;
            case 16 -> 54;
            case 17 -> 3;
            case 18 -> 49;
            case 19 -> 37;
            case 20 -> 52;
            case 21 -> 44;
            case 22 -> 56;
            case 23 -> 18;
            case 24 -> 53;
            case 25 -> 26;
            case 26 -> 13;
            case 27 -> 4;
            case 28 -> 32;
            case 29 -> 0;
            case 30 -> 20;
            case 31 -> 24;
            case 32 -> 34;
            case 33 -> 6;
            case 34 -> 8;
            case 35 -> 46;
            case 36 -> 5;
            case 37 -> 28;
            case 38 -> 41;
            case 39 -> 57;
            case 40 -> 45;
            case 41 -> 12;
            case 42 -> 31;
            case 43 -> 22;
            case 44 -> 36;
            case 45 -> 62;
            case 46 -> 16;
            case 47 -> 15;
            case 48 -> 1;
            case 49 -> 55;
            case 50 -> 25;
            case 51 -> 30;
            case 52 -> 35;
            case 53 -> 42;
            case 54 -> 60;
            case 55 -> 27;
            case 56 -> 19;
            case 57 -> 39;
            case 58 -> 48;
            case 59 -> 9;
            case 60 -> 61;
            case 61 -> 63;
            case 62 -> 11;
            default -> 51;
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
        ExtraSign.n[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] = "?(=1uU#2?moA31t|kI54.1nM 6t\u00e7";
        objectArray[1] = "\u0017;A](W\u000b!C\u00012C\u001b\"\b\u00105P\u001dgU\u0016.V\u0011'A]\tV\n H\u0014\tG\f=O\u001d=";
        objectArray[2] = "ad0\tW\u0015}~2UM\u0001m}yDJ\u0012k8$BQ\u0014gx0\tg\u000faz2FK3kb#NK\u0007";
        objectArray[3] = "nOCd\"hrUA88|bV\n)?od\u0013W/$ihSCd\u0003xuIM$7";
        objectArray[4] = "]2\u0012gf\u0004V=\u0003(\u0007\n]6\u0007r";
        objectArray[5] = "d(r3\\mx2poFyh1;~Bqn4a3Ohbt`iGtxtz\u007fD}h.f3~tj#poc}x)tzK";
        objectArray[6] = "QF&K|SZI7\u0004\u0001KIN>M";
        objectArray[7] = "G4n454[.lh/ K-'y+(M(}4&1Aho\u007f&5]4l4*.L3e\u007fi\fG\"|v\"";
        objectArray[8] = "\u001798#\f\"\u000b#:\u007f\u00166\u001b qn\u0011%\u001de3b\u00190\u0011%8#7\u001b\u0017,8h\f";
        objectArray[9] = "\bS\"VK>\u0014I \nQ*\u0004Jk\u001bU\"\u0002O1VP&\u0017Mk\u0304";
        objectArray[10] = Integer.TYPE;
        ExtraSign.n[10] = "java/lang/Integer";
        objectArray[11] = "j\u0012jBI{v\bh\u001eSof\u000b#\u000fWg`\u000eyBZ~lNh\u001a^`q\u0013#\u0002^zr\u000f\u007f\u0007\u0015Ks\u0005c\u0018kof\u000bh\u0018";
        objectArray[12] = "C\u007f\u001dyY9C\u007f\n%U6Y4\n;U#^E[b\rf";
        objectArray[13] = "TQ6\bPA[H4G-\\S@,\f:TJU\u0006\u0006\fX_D";
        objectArray[14] = "y 4\\P[g(.\u0013:Og$";
        objectArray[15] = "\u0010\n,_%g\u001b\u0005=\u0010Be\u000e\u000e=[y";
        objectArray[16] = Void.TYPE;
        ExtraSign.n[16] = "java/lang/Void";
        objectArray[17] = "8;i~i\u000f34x1\u0005\f=6z~)";
        objectArray[18] = Boolean.TYPE;
        ExtraSign.n[18] = "java/lang/Boolean";
        objectArray[19] = "5x9<\u0005%)b;`\u001f19apq\u0018\"?$;d\u0012>.$*k\u00075tO(w\u0019$\u0019k0q\u0012<6k<~\u0012";
        objectArray[20] = "e\u000bu\u0000%kn\u0004dON\u007fl\u000fs\u0015bha";
        objectArray[21] = "!\u0012\fc\u0002l?\u001a\u0016,`p8\u0007";
        objectArray[22] = "M\u000e/\u0004d*F\u0001>K\u0019?T\u001b<\b";
        objectArray[23] = Long.TYPE;
        ExtraSign.n[23] = "java/lang/Long";
        objectArray[24] = "!\u001cAQLxT<J^]7)$YYT~A";
        objectArray[25] = "!C&\u0006l&=Y$Zv2-ZoKq!+\u001f-Gy4'_&\u0006W\u001f!V";
        objectArray[26] = "ot*\u000eq\u0017q|0A,\u0016wp=\u0002q1qg9\u000e2";
        objectArray[27] = "Pz\fQ\u001a`Nr\u0016\u001eR`Tx\u000eY[{\u0014K\bUP|Yz\u000eU";
        objectArray[28] = "\bh~\bQ\u001e\u0014r|TK\n\u0004q7EL\u0019\u00024jCW\u001f\u000et~\bm\u001e\nx|Tp\u000e\u0013npHD";
        objectArray[29] = "oL\r\n\b.oL\u001aV\u0004!u\u0007\u001aH\u00044rvK\u001cRp";
        objectArray[30] = "\u001e\f\u0012;hZk,\u00194y\u0015\u00164\n3p\\~";
        objectArray[31] = "S GB\u00065X/V\rd6W&";
        objectArray[32] = "\\y\u0005^\u001dh\\y\u0012\u0002\u0011gF2\u0012\u001c\u0011rACGCD";
        objectArray[33] = "\u0017X\u001cR\u0011W\u0017X\u000b\u000e\u001dX\r\u0013\u000b\u0010\u001dM\nb[IH\u000b";
        objectArray[34] = "g\u0016ANh\u0018g\u0016V\u0012d\u0017}]V\fd\u0002z,\u0006Q5";
        objectArray[35] = "MNKF*\u001eMN\\\u001a&\u0011W\u0005\\\u0004&\u0004Pt\b\\q";
        objectArray[36] = "\u0018C{Jt`\u0006Ka\u0005\u0013a\u0017Pl_5g";
        objectArray[37] = "n\u000b\u00046%Sr\u0011\u0006j?Gb\u0012M{;Od\u0017\u001766VhW$t8D`\u0015\u0010";
        objectArray[38] = "P'\u0003\u0019\\py\u001e\u001f\u0003^,c\n\u000f\u0000\u0015=d\u0019\tEH;\u007f\u001f\u0005\u0005\\pX\u000e\u0018\u001fR0lP";
        objectArray[39] = "mn\u001aSM\u0017qt\u0018\u000fW\u0003awS\u001eS\u000bgr\tS^\u0012k2\u001b\u0018^\u0016wn\u0018SR\rfi\u0011\u0018\u0011/mx\b\u0011Z!ch\u0018\u001aP\u0010{";
        objectArray[40] = "\u007f1dT\u0017Za9~\u001b_Z{3f\\VA;\u0012}ZUJt>A@I_y9wG";
        objectArray[41] = "qZ#\u0007+~Xc?\u001d)\"Bw/\u001eb3Ed)[?5^b%\u001b+~ys8\u0001%>M-";
        objectArray[42] = "\u0014\u000eUgfe\b\u0014W;|q\u0018\u0017\u001c*xy\u001e\u0012Fgu`\u0012RG=}|\bR]+~u\u0018\bAgGs\t\u0013^%vq\t";
        objectArray[43] = "_.k0y\u001aA&q\u007f\u0004\nA";
        objectArray[44] = ";do\n\u0006&0k~Ek\"0wx\b\\/#";
        objectArray[45] = Character.TYPE;
        ExtraSign.n[45] = "java/lang/Character";
        objectArray[46] = "'|";
        objectArray[47] = "z1\u0019Wcmf+\u001b\u000byyv(P\u001a}qp-\nWph|m\u001f\u001ar}f0\u0011\u000bb6r6\u0017WXU|;\u0017\u0017Pzf7\f\u0018rlF*\u0019\u0017T||7-\u001ac}p-";
        objectArray[48] = "\u000f\u000f^\u0015'<z/U\u001a6s\u00077F\u001d?:o";
        objectArray[49] = "'W\u0007u\u001a\u0007;M\u0005)\u0000\u0013+NN8\u0004\u001b-K\u0014u\t\u0002!\u000b\u0005-\r\u001c<VN8\u0004\u001b-K\u0014u\u001b\u0011:@\u00055F7>@\u000e/;\u0011:@\u00055";
        objectArray[50] = "@\u0012$mQ\u000b@\u001231]\u0004ZY3/]\u0011](dp\u000b";
        objectArray[51] = "N-5\u000bjdN-\"WfkTf\"If~S\u0017v\u00123>";
        objectArray[52] = "01kCR\ro8&r\u045f0)x?\u0018V\u0000k*g";
        objectArray[53] = "le#ujYh|%-TS:kA0>a;{f,2U-\u0007a4?\u0006?gcv$WVmt7eHo=a(8:";
        objectArray[54] = ")x2\f:&-y<\u000bBa)d%\u0007\u0005q@?f\r,|-m3\br\u001f)x2\f:&-y<\u000bB";
        objectArray[55] = "BwY7\u001cH\u001d~\u0014\u0006\u039eu\u0019~\u00039\u001fI]j\u000f~";
        objectArray[56] = "\u000eY\u001c/\u00159\n@\u001aw+5YG{~O'Y;\u001e}EcPJ^wQ*4";
        objectArray[57] = "<h\u0013QV|\"6\u001f]*E\u0007\u000e&>P=8:\u0011BNc46";
        objectArray[58] = "2c[!\nd8 \u0017`z%\t%Q8Eth)G=\u0018\t5aKe\u0007h9wN8z";
        objectArray[59] = "XM1 }\u001b\u0000\n`0GH\b\n\u0018=(H\b\f\\d}I\fNb+vKUv";
        objectArray[60] = "`;\u0011Y5,>>N\\\f 2;rIg,2;*\u0010}%6'FNc)aG";
        objectArray[61] = "X8^dw4Dx\f'\u001b.AdZf\u001b/Ks\u0002n\"\u007f^l_\u001c";
        objectArray[62] = "K3\u0002\u0000c\u007f\r+\u0012\u0018\u001b{_%\u0003\u0016\\k6?\u0004\u0017}`\b|\u0012\u0003|\u0005K3\u0002\u0000c\u007f\r+\u0012\u0018\u001b";
        objectArray[63] = "7u\u0004p} f!Ed\f0;|\\we<\u0002r\\gaZ0 Bvj '$Iy\f";
        objectArray[64] = ",\u000b\u0018\u0005\u007f{(U\u0018L\u0002y>[Z]~\u007f86GF}\"~\u000fJUnsB";
        objectArray[65] = "~]Q^\u0010]nTC\u0001nX\u007fCh\n\bH\u007f[G\u000e\u0002#~\u0004Y\u000f\bYi\u0000R\u0000nI|E\u0012\u0011W\u0019iZOc";
        objectArray[66] = "Kl\u0012\u0011=_\u0014e_ 9bD'\u0017@1\u0018EsK]P\u000f\u0013%OA*\u000eGyR ";
        objectArray[67] = "(Wt[!Hw^9j\u039bus^.U\"I7J\"\u0012";
        objectArray[68] = "![\u007fm\u0001r1E ):%'C|*\u007f/%*{#\\qx\u0016k=\u00035C";
        objectArray[69] = "\u0004\u007fk\u001cV&\u0003l.B2s\foq\u001d^A\\).J\r\u0016Qb{\u0013Rz\u000f|wD2|\u000fi \b\u000b,\u001av}z";
        objectArray[70] = "\u001b$^\u0015:\u000eD-\u0013$\u03bf3\u0017h[\u0015*P\u00136[\\";
        objectArray[71] = "\u000bV;E3\n\u0006Fl\u001bJ\u0011\bO;}#\u0011\u0012DTLp\nW@3Iz\u0011\u0010)";
        objectArray[72] = "\u001cN\u0017Gj\u0012CGZv\u0289/\u0005\u0007C\u001cn\u001fGU\u001b";
        objectArray[73] = "Tt;x\u001e%Sp6&uwNca9u&L{9>\u0014*Z~dC\u001ftN(tzOaQu\u0006";
        objectArray[74] = "\u001fSpS\u0006m@Z=b\u0156PDZ*]\u0005l\u0000N&\u001a";
        objectArray[75] = "b\b\u0017Q%`=\u0001Z`\u04cc]b\bL_sar\u0016\u0013\u001b";
        objectArray[76] = "koS\u0010\u000el:;\u0012\u0004\u007fhie\u0012\u00178x\u0000mT\u0000\u0013pzzP\u000b\u001c\u0016koS\u0010\u000el:;\u0012\u0004\u007f";
        objectArray[77] = "(;>C_0v7}Uo5 6a^\u0003\u0007tw=\u0005VPv o\u0000\u000b!6*{Io";
        objectArray[78] = "b1_\u0007\u0000\u0005r/\u0000C;Rd)\\@~Pp@[I]\u0006;|KW\u0002B\u0000";
        objectArray[79] = "6=\u0006KV\u0014:+\u0003\u0016+\u000fg=\u0000\u001d@\u0018C!\u0000t\u0017\rhz\u0019\u0015\u001b\u001bm'dHS\u001758\u0005DE\u0012hEX\fIJw$T\u001aL\u0017\n";
        objectArray[80] = "#\b3\u001aA7/\u001e6G<*e\u00114%\u0000.}O,D\f8x\u0012Q";
        objectArray[81] = "R*h\u0012q=^<mO\f \t\u0016mRa&%;q@\f`\u001605Pml\u00005h-";
        objectArray[82] = "\u0011>:^~'\u0015,(\fD,\u001f\"#R(\u001eKd~\rtI\u00029>Z.-\u0016'3\fD";
        objectArray[83] = "\u0015Gk\u001aB*\u0019QnG?7NtiLE\u0002SE`T?5WD4J\u00002P\u0000v%";
        objectArray[84] = "\u000fT@U>U\u0003BE\bCUHaG\u0012?E3@\u0019\u0010/RIW\u001d\u001b 4";
        objectArray[85] = " h)\u000eU\t$6)G(\u00112/|VMj/:rQYT<5(S(";
        objectArray[86] = "[.\u0019\u0000G2\u0004'T1\u0461\u000fVe[\tChSo@N";
        objectArray[87] = "\u0015%W\u000f\u0002F\te\u0005LnL\tfWwQ\t\u000fzY\u001a\u0003\\\n$:";
        objectArray[88] = "\u001c\u0006L\u007f\u0004\u001d\u0003^\u0007'n\u0005\u0003\u001cV|\u00027T]\n\"_`\u0004\u000eL*\u001cYT\u001bSwn";
        objectArray[89] = "\u0005\u0017\u000e\u0011+1[\u001bM\u0007\u001b4\r\u001aQ\fw\u0006Y[\rW!Q[\f_R\u007f \u001b\u0006K\u001b\u001b";
        objectArray[90] = "%6[\u0014\u0007N?4SRc@\" U\u00074\u0017|w\rk\u0004V&=\u000e\u0014^V/v";
        objectArray[91] = "\"&\u0001T\u000f6/5\u0012\u00053u(1\u0019\u0010^\u000f/:\u0004_A6\u007f/\u001b\u00023";
        objectArray[92] = "A\tOm\u0010=GM\u000edl\u01dd\u007fH\ri\u0002n\u0012\u001aXl\\\r";
        objectArray[93] = "5sCe@]8`P4|\u0002?q@_G\u000e<8X.\u0007\u0004(q<";
        objectArray[94] = "p-sg\u000bA/$>V\u0111|+$)i\b@o0%.";
        objectArray[95] = "\u000b\u001cvlD/X\u0015qy+x]\r.~W\u0016SG/uBt[\u00054f+*B\u0015tjJ&T\u0010)\u0017";
        objectArray[96] = "\fT\rTx\u0001\bU\u0003S\u0000Y\u0003P9[dE\b,X\fgV\u0006A\nYb\be";
        objectArray[97] = "6P)\u0015?U2\u000e)\\BW# t\\>GX\u0001*^.P\"\u0016.U!6";
        objectArray[98] = "\u0000\u0011m~0xBC5\u0014\"%\u0007wmp$%{\u0015|vf5\u001a\u0019js;H\u0011G~%+qARaxY";
        objectArray[99] = "_G8X-!\u001bS4\u001fCf\u000bC\u0001\u00068|\f^;\u0006?lfDe\u0006}`\u0007D&X'\u001d_G8X-!\u001bS4\u001fC";
        objectArray[100] = "\u0003;]\u0004jM\\2\u00105\u055apX2\u0007\niL\u001c&\u000bM";
        objectArray[101] = "CC\u001bH0~\u001b\u0004JX\n8\u0013\u0017\u0017Iv/\u0004#\u001bNv#\u0018\u0017\r2q;\u0015D\u001fRsy\u000e\u0015vXd8O\nO\bq'\u0012x";
        objectArray[102] = "\u0018\t\u001bQLa\u0015\u001a\b\u0000p8\u0016\u0000\"\u0006\u0000$\u007f\u0017_\u0011\u001c>\u0005\u0000[\u001a\u0013X";
        objectArray[103] = "?;7\t\u000bA(c&\u0019u\rC94\u0000J\\\"5\"\u0005\u0017!\u007f}.]\b@sk+\u0000u";
        objectArray[104] = "\u0003r\u001f\u0017(|A9HGCa\u0011~0\u00158u\u0015m\u0018\u0003C~\u001b\u007f\u001a\u0012'j\u0005rLx";
        objectArray[105] = "Z%\u000e\\AO\\aOU=\u04b2ddLXS\u001c\t6\u0019]\r\u007f";
        objectArray[106] = "\b'2s%\u0007\u0002y`}N\f\u001b?s/(\u001b:$l/\u000b\u0006\u0002!h9N\b\\:1+)\rV!vB";
        objectArray[107] = "\u001c\u0006wJ\u000b\u0018\u0018Xw\u0003v\u0012\u001eWO@\u001c\u0015K_>\u0000\u0016\u0001\u0002;#@\f\u0017\u0014A4D\u0007\u0018r";
        objectArray[108] = "k\u0018*/I*4\u0011g\u001e\u050e\u0017y\u000ejqNsm\u0010g'$x3\u0016/wC}9\rh\u001e";
        objectArray[109] = "Xjf\u0007neKe<\u0005\u001f2_t@\u0000c0Y\u0005gVpaZ}8V|&9i>\u0013s=C~:\u0018|[";
        objectArray[110] = "h\u00127>JStRe}&KyOZ}LL,G+=FXe#6}\\NsY!yWA\u0015";
        objectArray[111] = "#\u001a^\u0004\u000fiaH\u0006n\u001d4$d^\u000b\u000b\u00079YV\u0004\u00024XN\f\u0014\n?\"Y\b\u001f\u0005Y#\u001a^\u0004\u000fiaH\u0006n";
        objectArray[112] = "l\u0017Q\u0006|L6\u0017XMC]j\u0002P\u001a\u0014\b:S\bv&_q\tPF!L4W";
        objectArray[113] = "9N\u0001mB,fGL\\\u0387\u0011 \u0007U6F!bU\r";
        objectArray[114] = "+\u007f\u0016%e>$wL8\n47h})p67r&3s*%m\u001b?`5'\u0014";
        objectArray[115] = "\td\n\"\"SVmG\u0013\u01c3n\u0010-^y&^R\u007f\u0006";
        objectArray[116] = "P+\u001d,?A\u000f\"P\u001d\u03b1|IbIw;L\u000b0\u0011";
        objectArray[117] = "b\u0005\u000b_\u001exo\u0015\\\u0001gyo\u001e\u0019T i\u0006\u0015^F_na\u0010T]\u0018\u0007b\u0005\u000b_\u001exo\u0015\\\u0001g";
        objectArray[118] = "\u0003p\u0004\u000bu\u0019\u001f{^C\u001c\u0013\u0010\u0017\u0000@v\t\u001fw\u001aB~O";
        Object[] objectArray2 = objectArray;
        objectArray[119] = "tqkN[\u0012+x&\u007f\u01da//x1@X\u0013kl=\u0007";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ExtraSign.C(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ExtraSign.m[n] = clazz = Class.forName(ExtraSign.n[n]);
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
        Field field = ExtraSign.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ExtraSign.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ExtraSign.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ExtraSign.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtraSign.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtraSign.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtraSign.o(clazz3, string2, clazz2)) != null) {
                    ExtraSign.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtraSign.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtraSign.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtraSign.D(336891046457085L, 0L);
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
        Method method = ExtraSign.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ExtraSign.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ExtraSign.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = ExtraSign.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ExtraSign.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtraSign.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtraSign.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtraSign.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtraSign.D(336891046457085L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtraSign.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtraSign.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtraSign.D(336891046457085L, 0L);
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
            if (c == '\u00dc' || c == 'K' || c == '\u00f3' || c == '\u00aa') {
                field = ExtraSign.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ExtraSign.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 't' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ExtraSign.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite m(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ExtraSign" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ExtraSign.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ExtraSign.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(ExtraSign.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle3() {
        try {
            return MethodHandles.lookup().findStatic(ExtraSign.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
    static <T> T m(Object... args) { return null; }
}


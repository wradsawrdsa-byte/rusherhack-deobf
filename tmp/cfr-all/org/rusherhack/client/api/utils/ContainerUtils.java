/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1703
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_437
 *  net.minecraft.class_465
 *  net.minecraft.class_746
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.utils;

import java.security.Key;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.ItemUtils;

/*
 * Exception performing whole class analysis ignored.
 */
public final class ContainerUtils
implements Globals {
    private static final long a = 53526079055688L;
    private static final long b;

    private static /* synthetic */ Boolean lambda$isContainerEmpty$2(AtomicBoolean atomicBoolean, Integer n, class_1799 object) {
        String string = ItemUtils.ү();
        AtomicBoolean atomicBoolean2 = atomicBoolean;
        atomicBoolean = object;
        object = atomicBoolean2;
        AtomicBoolean atomicBoolean3 = atomicBoolean;
        if (!class_1799.method_7960()) {
            int n2 = 5 >> 2;
            AtomicBoolean.set((3 ^ 3) != 0);
            return (boolean)object;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    public static int getMenuSize(class_1703 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : IRETURN - null : trying to set 1 previously set to 2
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    /*
     * Exception decompiling
     */
    public static void loopContainer(class_1703 var0, BiFunction<Integer, class_1799, Boolean> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl13 : ALOAD - null : trying to set 5 previously set to 1
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    @Nullable
    public static class_1703 getContainerMenu() {
        return ContainerUtils.getContainerMenuFromScreen(Globals.mc.field_1755);
    }

    public static int findItem(class_1703 object, Predicate<class_1799> predicate, Comparator<class_1799> comparator) {
        class_1703 class_17032 = object;
        AtomicReference atomicReference = new AtomicReference();
        object = new AtomicInteger(-1);
        AtomicReference atomicReference2 = atomicReference;
        Object object2 = object;
        Comparator<class_1799> comparator2 = comparator;
        Predicate<class_1799> predicate2 = predicate;
        BiFunction<Object, Object, Boolean> biFunction = (arg_0, arg_1) -> ContainerUtils.lambda$wrap$0(predicate2, comparator2, (AtomicInteger)object2, atomicReference2, arg_0, arg_1);
        ContainerUtils.loopContainer(class_17032, biFunction);
        Object object3 = object;
        return AtomicInteger.get();
    }

    public static boolean isContainerEmpty(class_1703 object) {
        class_1703 class_17032 = object;
        object = new AtomicBoolean((3 & 5) != 0);
        BiFunction<Object, Object, Boolean> biFunction = (arg_0, arg_1) -> ContainerUtils.lambda$wrap$1((AtomicBoolean)object, arg_0, arg_1);
        ContainerUtils.loopContainer(class_17032, biFunction);
        Object object2 = object;
        return AtomicBoolean.get();
    }

    /*
     * Exception decompiling
     */
    private static /* synthetic */ Boolean lambda$findItem$1(Predicate var0, Comparator var1, AtomicInteger var2, AtomicReference var3, Integer var4, class_1799 var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl79 : ICONST_0 - null : trying to set 4 previously set to 7
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static int findItem(class_1703 object, Predicate<class_1799> class_17032) {
        class_1703 class_17033 = object;
        object = class_17032;
        class_17032 = class_17033;
        Object var8_2 = null;
        Object object2 = object;
        return ContainerUtils.findItem(class_17032, (Predicate)object2, var8_2);
    }

    @Nullable
    public static class_1703 getContainerMenuFromScreen(class_437 class_4372) {
        String string = ItemUtils.ү();
        class_437 class_4373 = class_4372;
        if (Globals.mc.field_1724 == null || class_4373 == null) {
            return null;
        }
        if (!(class_4373 instanceof class_465)) {
            return null;
        }
        class_4372 = (class_465)class_4373;
        class_746 class_7462 = Globals.mc.field_1724;
        if (!class_746.method_45015()) {
            return null;
        }
        class_437 class_4374 = class_4372;
        return class_465.method_17577();
    }

    private static /* synthetic */ boolean lambda$findItem$0(class_1792 class_17922, class_1799 class_17992) {
        class_1792 class_17923 = class_17922;
        class_17922 = class_17992;
        class_17992 = class_17923;
        class_1792 class_17924 = class_17922;
        return class_1799.method_31574((class_1792)((class_1792)class_17992));
    }

    public static boolean isContainerFull(class_1703 class_17032) {
        String string = ItemUtils.ү();
        Predicate<class_1799> predicate = class_1799::method_7960;
        if (ContainerUtils.findItem(class_17032, predicate) == -1) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    public static int findItem(class_1703 class_17032, class_1792 class_17922) {
        class_1703 class_17033 = class_17032;
        class_17032 = class_17922;
        class_17922 = class_17033;
        Object var8_2 = null;
        Predicate<Object> predicate = arg_0 -> ContainerUtils.lambda$wrap$2((class_1792)class_17032, arg_0);
        return ContainerUtils.findItem((class_1703)class_17922, predicate, var8_2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0xE1E38D928C2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -435535020091957359L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static /* synthetic */ Boolean lambda$wrap$0(Predicate predicate, Comparator comparator, AtomicInteger atomicInteger, AtomicReference atomicReference, Object object, Object object2) {
        return ContainerUtils.lambda$findItem$1(predicate, comparator, atomicInteger, atomicReference, (Integer)object, (class_1799)object2);
    }

    private static /* synthetic */ Boolean lambda$wrap$1(AtomicBoolean atomicBoolean, Object object, Object object2) {
        return ContainerUtils.lambda$isContainerEmpty$2(atomicBoolean, (Integer)object, (class_1799)object2);
    }

    private static /* synthetic */ boolean lambda$wrap$2(class_1792 class_17922, Object object) {
        return ContainerUtils.lambda$findItem$0(class_17922, (class_1799)object);
    }
}


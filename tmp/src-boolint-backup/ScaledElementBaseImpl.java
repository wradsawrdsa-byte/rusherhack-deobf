/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$312;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ScaledElementBaseImpl
extends ScaledElementBase
implements IRenderable2D,
IClickable,
ITypeable,
ITickable {
    public static final Color field450;
    private Rusherhack$312 invoke86;
    public final Animation field181;
    private boolean invoke131;
    private boolean field549;
    private boolean invoke89;
    private static final long a;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;

    public abstract void method52(RenderContext var1, double var2, double var4, double var6, double var8);

    public boolean invoke98() {
        return (2 ^ 3) != 0;
    }

    public boolean field470() {
        long l = a ^ 0x63B1848EC7AL;
        return this.invoke131;
    }

    public void invoke123(boolean bl) {
        long l = a ^ 0x36C0025E8542L;
        boolean bl2 = bl;
        ScaledElementBaseImpl c_304BA0 = this;
        c_304BA0.invoke89 = bl2;
    }

    public double field412() {
        return 3.0;
    }

    public double field190() {
        long l = a ^ 0xE063F8954A6L;
        return this.field181.get();
    }

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        ScaledElementBaseImpl c_304BA0 = this;
        return (3 >> 2) != 0;
    }

    public boolean field409() {
        return (3 & 5) != 0;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1_1, double var2_2, double var4_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 7[SWITCH]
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

    @Override
    public void tick() {
    }

    public abstract Color field61();

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block4: {
            ScaledElementBaseImpl c_304BA0;
            block5: {
                long l = a ^ 0x773455440925L;
                String[] stringArray = RusherhackImpl25.field124();
                int n3 = n;
                c_304BA0 = this;
                try {
                    try {
                        n2 = c_304BA0.field470();
                        if (stringArray == null) break block4;
                        if (n2 == 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ScaledElementBaseImpl.b(class_1512);
                    }
                    boolean bl = (4 ^ 5) != 0;
                    ScaledElementBaseImpl c_304BA02 = c_304BA0;
                    c_304BA02.field557((5 >> 2) != 0);
                    c_304BA02.invoke123(bl);
                    return bl;
                }
                catch (class_151 class_1513) {
                    throw ScaledElementBaseImpl.b(class_1513);
                }
            }
            boolean bl = (5 >> 3) != 0;
            c_304BA0.field557(bl);
            c_304BA0.invoke123(bl);
            n2 = 2 & 5;
        }
        return n2 != 0;
    }

    public boolean string128() {
        long l = a ^ 0x5167870C2B4DL;
        return this.field549;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ScaledElementBaseImpl c_304BA0 = this;
        return (2 & 5) != 0;
    }

    public boolean field49() {
        return (2 & 5) != 0;
    }

    public void field557(boolean bl) {
        boolean bl2;
        Animation animation;
        block10: {
            block11: {
                ScaledElementBaseImpl c_304BA0;
                boolean bl3;
                String[] stringArray;
                block8: {
                    ScaledElementBaseImpl c_304BA02;
                    block9: {
                        long l = a ^ 0x79DA4E9E4B3AL;
                        stringArray = RusherhackImpl25.field124();
                        bl3 = bl;
                        c_304BA02 = this;
                        try {
                            try {
                                c_304BA0 = c_304BA02;
                                if (stringArray == null) break block8;
                                if (c_304BA0.field549 != bl3) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw ScaledElementBaseImpl.b(class_1512);
                            }
                            return;
                        }
                        catch (class_151 class_1513) {
                            throw ScaledElementBaseImpl.b(class_1513);
                        }
                    }
                    c_304BA0 = c_304BA02;
                    c_304BA02.field549 = bl3;
                }
                try {
                    try {
                        animation = c_304BA0.field181;
                        bl2 = bl3;
                        if (stringArray == null) break block10;
                        if (bl2) break block11;
                    }
                    catch (class_151 class_1514) {
                        throw ScaledElementBaseImpl.b(class_1514);
                    }
                    bl2 = (5 >> 2) != 0;
                    break block10;
                }
                catch (class_151 class_1515) {
                    throw ScaledElementBaseImpl.b(class_1515);
                }
            }
            bl2 = false;
        }
        animation.setDirection(bl2).play();
    }

    public ScaledElementBaseImpl() {
        long l = a ^ 0x57528255A404L;
        String[] stringArray = RusherhackImpl25.field124();
        ScaledElementBaseImpl c_304BA0 = this;
        this.invoke86 = Rusherhack$312.TOP;
        this.field549 = (3 & 4) != 0;
        c_304BA0.invoke131 = this.field549;
        c_304BA0.invoke89 = (3 ^ 3) != 0;
        ScaledElementBaseImpl c_304BA02 = this;
        c_304BA0.field181 = new Animation(Easing.LINEAR, j);
        if (Setting.string140()) {
            ScaledElementBaseImpl.b("\u00d8", (Object)new String[2], (long)8382734940370708762L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-1090625567964705805L, 6394576784468524011L, MethodHandles.lookup().lookupClass()).a(230528371187456L);
        k = new Object[88];
        l = new String[88];
        ScaledElementBaseImpl.a();
        long l = a ^ 0x3B99BF83F606L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2015179293443149872L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                field450 = new Color(0.0f, 0.0f, 0.0f, 0.5f);
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public Rusherhack$312 invoke133() {
        long l = a ^ 0x2B684864AE6FL;
        return this.invoke86;
    }

    /*
     * Exception decompiling
     */
    @Override
    public double getX() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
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

    @Override
    public boolean isHovered(double d, double d2) {
        double d3;
        block20: {
            block21: {
                long l = a ^ 0x5CDC03458FE0L;
                String[] stringArray = RusherhackImpl25.field124();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                double d4 = d - this.getX();
                                                d3 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                                if (stringArray == null) break block20;
                                                if (d3 >= 0) {
                                                }
                                                break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ScaledElementBaseImpl.b(class_1512);
                                            }
                                            double d5 = d - (this.getX() + this.getScaledWidth());
                                            d3 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                            if (stringArray == null) break block20;
                                        }
                                        catch (class_151 class_1513) {
                                            throw ScaledElementBaseImpl.b(class_1513);
                                        }
                                        if (d3 <= 0) {
                                        }
                                        break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ScaledElementBaseImpl.b(class_1514);
                                    }
                                    double d6 = d2 - this.getY();
                                    d3 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                    if (stringArray == null) break block20;
                                }
                                catch (class_151 class_1515) {
                                    throw ScaledElementBaseImpl.b(class_1515);
                                }
                                if (d3 >= 0) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1516) {
                                throw ScaledElementBaseImpl.b(class_1516);
                            }
                            double d7 = d2 - (this.getY() + this.getScaledHeight());
                            d3 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                            if (stringArray == null) break block20;
                        }
                        catch (class_151 class_1517) {
                            throw ScaledElementBaseImpl.b(class_1517);
                        }
                        if (d3 <= 0) {
                        }
                        break block21;
                    }
                    catch (class_151 class_1518) {
                        throw ScaledElementBaseImpl.b(class_1518);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1519) {
                    throw ScaledElementBaseImpl.b(class_1519);
                }
            }
            d3 = 0.0;
        }
        return (boolean)d3;
    }

    public int field376() {
        long l = a ^ 0x3B13EF24AA45L;
        return field450.getRGB();
    }

    /*
     * Exception decompiling
     */
    public void method27(double var1_1, double var3_2, double var5_3, double var7_4, int var9_5, int var10_6, IRenderer2D var11_7) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 3[SWITCH]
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

    public void field398(Rusherhack$312 object) {
        long l = a ^ 0xC9F42054240L;
        ScaledElementBaseImpl c_304BA0 = object2;
        Object object2 = object;
        object = c_304BA0;
        ((ScaledElementBaseImpl)object).invoke86 = object2;
    }

    public boolean string87() {
        long l = a ^ 0x6DE6B00CFE91L;
        return this.invoke89;
    }

    /*
     * Exception decompiling
     */
    @Override
    public double getY() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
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

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ScaledElementBaseImpl.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 29;
            case 1 -> 57;
            case 2 -> 52;
            case 3 -> 17;
            case 4 -> 62;
            case 5 -> 34;
            case 6 -> 25;
            case 7 -> 9;
            case 8 -> 30;
            case 9 -> 16;
            case 10 -> 44;
            case 11 -> 53;
            case 12 -> 63;
            case 13 -> 18;
            case 14 -> 8;
            case 15 -> 26;
            case 16 -> 43;
            case 17 -> 59;
            case 18 -> 45;
            case 19 -> 7;
            case 20 -> 11;
            case 21 -> 54;
            case 22 -> 55;
            case 23 -> 32;
            case 24 -> 20;
            case 25 -> 38;
            case 26 -> 22;
            case 27 -> 24;
            case 28 -> 37;
            case 29 -> 56;
            case 30 -> 1;
            case 31 -> 40;
            case 32 -> 60;
            case 33 -> 12;
            case 34 -> 51;
            case 35 -> 21;
            case 36 -> 3;
            case 37 -> 15;
            case 38 -> 2;
            case 39 -> 13;
            case 40 -> 46;
            case 41 -> 36;
            case 42 -> 61;
            case 43 -> 39;
            case 44 -> 0;
            case 45 -> 6;
            case 46 -> 41;
            case 47 -> 35;
            case 48 -> 33;
            case 49 -> 49;
            case 50 -> 23;
            case 51 -> 28;
            case 52 -> 27;
            case 53 -> 48;
            case 54 -> 5;
            case 55 -> 31;
            case 56 -> 19;
            case 57 -> 42;
            case 58 -> 58;
            case 59 -> 50;
            case 60 -> 4;
            case 61 -> 47;
            case 62 -> 10;
            default -> 14;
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
        ScaledElementBaseImpl.l[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = k;
        k[0] = "g\u0010kJ^D{\ni\u0016DPk\t\"\u0007@Xm\fxJE\\x\u000e\"\u0496";
        objectArray[1] = Double.TYPE;
        ScaledElementBaseImpl.l[1] = "java/lang/Double";
        objectArray[2] = "@\u000b^l?-\\\u0011\\0%9L\u0012\u0017!!1J\u0017Ml$5_\u0015\u0017\u0263";
        objectArray[3] = Integer.TYPE;
        ScaledElementBaseImpl.l[3] = "java/lang/Integer";
        objectArray[4] = "~3v\u0017d;~3aKh4dxaUh!c\t3\f8";
        objectArray[5] = "\u0011Bb\u001a{D\rX`FaP\u001d[+WeX\u001b^q\u001ahA\u0017\u001ep]'t\u0012UhQgE<QvQ";
        objectArray[6] = "G\b\u001eN\u0004[[\u0012\u001c\u0012\u001eOK\u0011W\u0003\u0019\\MT\u0018\u000e\u001fCI\u000e\u0010\u000f\u0018\u0000i\u0014\u0010\r\u0017ZA\u0015\u0017";
        objectArray[7] = "@\u001aj7/J\\\u0000hk5^L\u0003#z2MJF~|)KF\u0006j7\u000eZ[\u001cdw:";
        objectArray[8] = Boolean.TYPE;
        ScaledElementBaseImpl.l[8] = "java/lang/Boolean";
        objectArray[9] = "n\u0015=A%fr\u000f?\u001d?rb\ft\f;zd\t.A>~q\u000bt\u0113";
        objectArray[10] = "\u0018W\u001a\u0005Uimw\u0011\nD&\u0010o\u0002\rMox";
        objectArray[11] = "fq\u00003y\u0007zk\u0002oc\u0013jhI~d\u0000l-\u0006sb\u001fhw\u000ere\\Lb\u0014te\u0015";
        objectArray[12] = "7\u001e7\f\u0013\\B><\u0003\u0002\u0013?&/\u0004\u000bZW";
        objectArray[13] = Void.TYPE;
        ScaledElementBaseImpl.l[13] = "java/lang/Void";
        objectArray[14] = "H}^fUHTg\\:O\\Dd\u0017+KTBaMfFMN!K-IYB}\u0017\u0001uXIk\\:BO\u0015K";
        objectArray[15] = Float.TYPE;
        ScaledElementBaseImpl.l[15] = "java/lang/Float";
        objectArray[16] = ",E  \u0012M0_\"|\bY \\im\fQ&Y3 \u0001H*\u00195k\u000e\\&EiG2]-S\"|\u0001Z/RuJ";
        objectArray[17] = "\u000e {u<^\u0012:y)&J\u0002928\"B\u0004<hu/[\b|i2`x\u00023p>*n\r7q> _#3o>";
        objectArray[18] = "!!\u000fS%p#?F0.k<:\u0010N7-(\u0000\u001c\u001c,t";
        objectArray[19] = ",I\r}S[1\\U_\u0012V)Z";
        objectArray[20] = "\"$\u001fJ>V\"$\b\u00162Y8o\b\b2L?\u001eXWa";
        objectArray[21] = "\t\u0011\u001ajHA\u0015\u000b\u00186RU\u0005\bS'V]\u0003\r\tj[D\u000fM\u000f!TP\u0003\u0011S\"UZ\u0012M4\u0002UZ\u00121\u0018*^Q\u0014\u0006\u000f";
        objectArray[22] = "c(v^,Kc(a\u0002 Dyca\u001c Q~\u00123@u\u0013";
        objectArray[23] = "=cz<+N!yx`1Z1z3q5R7\u007fi<8K;?ow7_7c3@<U6toQ6U&tef";
        objectArray[24] = "fz\u0017/KEdd^L@^{a\b2Y\u0018o";
        objectArray[25] = "5QS?\n.5QDc\u0006!/\u001aD}\u00064(k\u0014 W";
        objectArray[26] = "!y\u0017|Zf=c\u0015 @r-`^1Dz+e\u0004|Ic'%7>Gq/g\u0003";
        objectArray[27] = ".\\&zXU2F$&BA\"Eo7ER$\u00004 CL2\u0000\u0002;FO3{5=FS";
        objectArray[28] = "iSi\u0004mqb\\xK\f\u007fiW|\u0011";
        objectArray[29] = "^Te\u0014\u0015\u001d\u0016N>l\u0019\u0014/I~\u0001\u0002\u0002\u0003.x\u0006@\u0010RSc\u0006\u0005o\u0017D8\u0013E\u0012\fD}lE\f\tWmR\u0012\u000f\u0013S\u0000";
        objectArray[30] = "S,/y)p\u00030o0Y T=\u0005d?#T;2sY&\t,o2ip\u0006z/\t";
        objectArray[31] = "KOP|J1\u0003U\u000b\u0004\u047eCGVS}J}\u0010UIy'";
        objectArray[32] = "'ch\u0005Aboy3}\u01e3\u0010*(rAH{(wj\u001d";
        objectArray[33] = "D>|\u001e1\u001c\f$'f\u00b9nH'\u007f\u001f1P\u001f$e\u001b\\";
        objectArray[34] = "m8yUt\n8\u007fi\u0010\u000e-\u0013\u001d\u0002\u0014s\n,?yA4\u001ai";
        objectArray[35] = "^`K>= \u0016z\u0010F\u03e0RU'K6 o_q\u0012?P";
        objectArray[36] = "\b\u0010O\u000es+^\u001f\u0019NHq\fOCXHv_\\^\u0004+f^FY>%a\u000f\\\u001aL4k\u0006N\"\u000fr+^@\u0012Y3w[ ";
        objectArray[37] = "|/1\u0012\u001bS('?OiN\u007f7 \u0010\u0005|.wpIi\u0011/.0\u0007T\u001byw9w";
        objectArray[38] = "0p3H\frxjh0\u0387\u0000y`nO\\}b`+0";
        objectArray[39] = "D\u007fik+'\u0010ze,\u0015xQ||rt|P\u0015i,ik\u0011vy-sl+";
        objectArray[40] = "\u0012\u0017E`\u0000qZ\r\u001e\u0018\u0226\u0003[\u0007\u0018gP~@\u0007]\u0018\u0015i\u001b\u0012\u001de\u000ei^mXrU|\u001e\u0010Cr\u0010\u0003[\u0007\u0018gP~@\u0007]\u0018W>F\u001dP%]h\u001f\u0014 \"PfS\u001d\u001d(\u0006?ZmI(\u00003\u0018]\u001f'Vs#\\\u001a(Rc\u0013\n[tW\u0003";
        objectArray[41] = "V^;O;a\u001eD`7\u0546\u0013\bN3Nh#\\K?\tVk\r\u001c!\n+p\rY^O<+\u0018\u0019#T<ng\\4\u000f).\u001aG4JVk\r\u001c!\n+p\rY^\u0006l#XDnP-\u007f]$";
        objectArray[42] = "\u001a9W\u0010l+J%\u0017Y\u001c{\u001d(i\u0007zh*9A\fqn\u001d.'\rfz\flU\u001cls\u001eT";
        objectArray[43] = "\u0006,6E[\u001c\u0004s.\u0019?\fWa\u0005\u0018E\u001aQa(\u001eYw\u0007~/\u0000RIP}5\u0004?K\u000bbu\u001dTITz)y";
        objectArray[44] = ">\n;C\f;v\u0010`;\u056aI2\u00138B\fwe\u0010\"Fax5@a[Q.t\u001cd;";
        objectArray[45] = "\u000bw;[\n\u001b_%6X7\u01966u'\u0000N\u001f\b\"$\u001aJr\u0007rtYWBQ3(\\7";
        objectArray[46] = "P])2\u0018\u0000\u0018GrJ\u01abr\u0019Mt5H\u000f\u0002M1J";
        objectArray[47] = "Q\u001c)\u0010k^\u0019\u0006rhiA\u001c6L\u0010l\u0014\u001f[1\u000blQ`";
        objectArray[48] = "\"\u0010V\u0000CQ/\b\u0007\u0015?P%\u0012f\u0001V[%nE\u0000\u0007@u\u0013^\u0000B?";
        objectArray[49] = "\u0003e4*>5Ujbj\u0005h\f9Y+?5U5i}~iPU";
        objectArray[50] = ";I\n\\ ;o\u001b\u0007_\u001d\u0553\u0006K\u0016\u0007d?8\u001c\u0015\u001d`R";
        objectArray[51] = "\\obVw ^0z\n\u00133\u00047lj/z\u001fby\u0001-%\u0007>\u001d";
        objectArray[52] = "\u0014\u000b-%\u000bhAL=`qtW\u001a7;\u0018w-Lk8\u0001c\u0010F=a\b\u0013";
        objectArray[53] = "\u000fP\u000eu\\\u0005GJU\r\u04daw\u0003I\rt\\ITJ\u0017p1F\u0004\u001aTm\u0001\u0010EFQ\r";
        objectArray[54] = ":M\u0012 N#nH\u001egpk2\\\u0012Y\u001bomD\u001c+\t/+H\u007f";
        objectArray[55] = "\u000fkdX7]\u001d+\"TTT\u000f~8VTE]ld\u00038M\u0005i9;>\u0016\u001f/dW6N\u001ar\\[dH\u0006y2\u0001%\u0010\u0001\u0017";
        objectArray[56] = "h%\u0010_\u0007bi3O\u00026p>\"ybNak!\u0015\u001fUa.^\u0019X\u000643nO\u0019Z1S";
        objectArray[57] = "%w\f\u001aTbsxZZo>6.\u001ep\u000290.\u0007E\u000b?L?\u000b\u0012\u0010o1$\u000bWo*&\u007f\u001e\u0017\u00121&:aR\u0005j3z\u001cI\u0005/L?\u000b\u0012\u0010o1$\u000bWo8u<Y\u0012\u00030-9\u0004*Uo)7\u0011\u0017_9p>a\u0010R7<7\\\u001a\u0004n5GP\u0010_m,w\u0006Q\u0003hL";
        objectArray[58] = "\u000b?\u0007(B[]0Qhy\n\u0019E\u0017y\u001d\u0007\u0003i\u0005\u0018D\b\u0004v\u0007&\u0013\u000b\u001erj";
        objectArray[59] = "L\u000b}IZ7W\u0013a\u0015#7A\u000f{\u0012O\u0005\u0016I%E\u0018RB\u0017j\u0010Q*\u0016\u001fdM#";
        objectArray[60] = "Wf+g\r\u001aE&mkn\u0014Fsu\u007f\n\u0001@w\u0013nW\u0013\u0004\"\u007ff\u000f\u0016Y\u001ay=\u0015P\u0004vqe\u0010\r<z#c\f\u0006R b;\u000bh";
        objectArray[61] = "\u0014!k17E\\;0I\u05017\u001c&u1 LIaetZ";
        objectArray[62] = "40\u00001\u0002\"&pF=a(\"7X\u0017\b,%-HR\n,g/[ \u0018l!#8";
        objectArray[63] = "(=\b\rlO`'Su\u0543=$$\u000b\fl\u0003s'\u0011\b";
        objectArray[64] = "n|\u0001\u0007\u0002?oj^Z398{f[_*5\u0007AP\u000b)hzZPNV";
        objectArray[65] = "N\rf\u000e\u007f\u0003\u0006\u0017=v\u0431q\u0013\u0015c\u0010k\tD\u000bh\u001a";
        objectArray[66] = "\u0004\r&>W?\u0019O/n.8\u001cTy/V-\u001cPy?_D\\\u0000z$^yVV#-.._F'lB&\u0007CzT\u0014y\u0003Moi\u001e/ZD\u001f";
        objectArray[67] = "w&X\u0016Kyz>\t\u00037xp$h\u0017^sp4s\u0011Vx}$3\u0004]/beN\u001f]j\u001d";
        objectArray[68] = "{ks(\u000fZi+5$lPwo\u000e\"\u0010RqgK \u0010\u0010st92PV\u007f\u0017";
        objectArray[69] = "\u0000 Z\n~\u001bH:\u0001r\u00e5i]8_\u0014j\u0011\n&T\u001e\u0013";
        objectArray[70] = "nK\f\u001e\u00181&QWf\u001fCeJ\u0002^\u001erg[\u000b\u0004uy$ZQ\rD{5S\u000bf";
        objectArray[71] = "g\u0014Hfk\u000e/\u000e\u0013\u001e\u047d|k\rKgkB<\u000eQc\u0006";
        objectArray[72] = "\\\u001f*J~E]\tu\u0017OW\n\u0018Bw7F_\u001b/\n,F\u001ad#M\u007f\u0013\u0007Tu\f#\u0016g";
        objectArray[73] = "HwklAnEo:y=oOu[mTdOe_gQ|B\txl\u0005\u007f\u001ftcl@\u0000";
        objectArray[74] = "sNfA=[;T=9\u0442)\u007fWe@=\u0017(T\u007fD";
        objectArray[75] = "\u001d~\u0014[6U\u001chK\u0006\u0007SKyl\u000bfSFy,\u001em\u0004Y8Q\u0005mA&";
        objectArray[76] = "\u0013l+EVFEc}\u0005m\u001a\u000059/\n\u000b\u001c0+\u00197\u001b\u0011 /\u0013\u0002\u0012\u0017\\>\u001fU\tG!%\u001f\u0010v\u00026~\nP\u000b\u00196;u\u0015\u001cB#{\b\u000e\u001c\u0007\\>\u001fU\tG!%\u001f\u0010v\u00026~\nP\u000b\u00196;u\u0007O\u0001d~\u0019\u000f\u0017\u00049FOP\u0013\n,{E\u0006J\u0003\\|H\b\u0006\nav\u001eQ\u000fzm|ER\u0016J;=\u0019Wv";
        objectArray[77] = "l_\u001bpA!n\u0000\u0003,%%=\u0012d4Or/S\u0019/O7P";
        objectArray[78] = "\u0007\u0013\u0018\u000f0U_\u001eOE[\u01559\u0012LH*\u0001FP\u001b\f;?";
        objectArray[79] = ")H\u0004 \b\u007f~V\u000f*qh(V>\t;\u0007\u007f\u0017\u00016\u0001:uAX?q";
        objectArray[80] = "}@W\u001bD\u00055Z\fc\u04f8wqYT\u001aDI&ZN\u001e";
        objectArray[81] = "GHoRJ>O\u0014b]4\u000563\u0012enAGHoRJ>O\u0014b]";
        objectArray[82] = "892\u0019\b+p#ia\u0479Y0>,\u0019\u001f\"ey<\\";
        objectArray[83] = ";\">+pZs8eSrEv\t[+w\u0010ue&0wU\n";
        objectArray[84] = "\"vQp{Zz{\u0006:\u0010\u03f6\u001cw\u00057a\u000ec5Rsp0-}Xtp\u0000{<\u0004q\u0010";
        objectArray[85] = "\tNW\u0019\u0014?AT\fa\u0398M\u0005WT\u0018\u0014sRTN\u001cy";
        objectArray[86] = "'dncr*sl`>\u00007$|\u007fal\u0005u='<\u0000hteov=b\"<f\u0006";
        Object[] objectArray2 = objectArray;
        objectArray[87] = "\u000e/\u0010Q\ry\u000em\u0011\nwp\u0004\u0011\u001e\u0015\u0011)\u0016t\u0005\r\ru";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ScaledElementBaseImpl.a(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                ScaledElementBaseImpl.k[n] = clazz = Class.forName(ScaledElementBaseImpl.l[n]);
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
        Field field = ScaledElementBaseImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ScaledElementBaseImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ScaledElementBaseImpl.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = ScaledElementBaseImpl.l[n];
            int n2 = string.indexOf(8);
            Class clazz = ScaledElementBaseImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScaledElementBaseImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScaledElementBaseImpl.a(clazz3, string2, clazz2)) != null) {
                    ScaledElementBaseImpl.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScaledElementBaseImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScaledElementBaseImpl.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScaledElementBaseImpl.b(1971445680877626L, 0L);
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
        Method method = ScaledElementBaseImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ScaledElementBaseImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ScaledElementBaseImpl.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = ScaledElementBaseImpl.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = ScaledElementBaseImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScaledElementBaseImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScaledElementBaseImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScaledElementBaseImpl.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScaledElementBaseImpl.b(1971445680877626L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScaledElementBaseImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScaledElementBaseImpl.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScaledElementBaseImpl.b(1971445680877626L, 0L);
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
            if (c == '\u00ef' || c == 'n' || c == '\u00d6' || c == 'f') {
                field = ScaledElementBaseImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ef' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ScaledElementBaseImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ScaledElementBaseImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ScaledElementBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ScaledElementBaseImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


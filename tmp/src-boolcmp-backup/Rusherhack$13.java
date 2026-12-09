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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.ClickableImpl;
import org.rusherhack.client.impl.RusherhackImpl18;
import org.rusherhack.client.impl.Rusherhack$95;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$13
extends ClickableImpl {
    private final Rusherhack$95 string57;
    private boolean field195;
    private String string26;
    private final double field368;
    private static final long a;
    private static final long[] c;
    private static final Integer[] e;
    private static final Map f;
    private static final Object[] i;
    private static final String[] j;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean isHovered(double d, double d2) {
        double d3;
        block23: {
            double d4;
            double d5;
            boolean bl;
            block24: {
                block22: {
                    Rusherhack$95 c_88A257;
                    block21: {
                        long l = a ^ 0x3BD5E47F4932L;
                        bl = ClickableImpl.invoke88();
                        try {
                            try {
                                d5 = this.invoke32.method16();
                                c_88A257 = this.string57;
                                if (!bl) break block21;
                                if (c_88A257 == null) break block22;
                            }
                            catch (MatchException matchException) {
                                throw Rusherhack$13.a(matchException);
                            }
                            c_88A257 = this.string57;
                        }
                        catch (MatchException matchException) {
                            throw Rusherhack$13.a(matchException);
                        }
                    }
                    d4 = c_88A257.string42;
                    break block24;
                }
                d4 = 0.0;
            }
            double d6 = d5 + d4;
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            d3 = d == d6 ? 0 : (d > d6 ? 1 : -1);
                                            if (!bl) return (boolean)d3;
                                            if (d3 < 0) break block23;
                                        }
                                        catch (MatchException matchException) {
                                            throw Rusherhack$13.a(matchException);
                                        }
                                        double d7 = d - (d6 + this.invoke116());
                                        d3 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                                        if (!bl) return (boolean)d3;
                                    }
                                    catch (MatchException matchException) {
                                        throw Rusherhack$13.a(matchException);
                                    }
                                    if (d3 > 0) break block23;
                                }
                                catch (MatchException matchException) {
                                    throw Rusherhack$13.a(matchException);
                                }
                                double d8 = d2 - (this.invoke32.invoke11() + this.invoke29);
                                d3 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                                if (!bl) return (boolean)d3;
                            }
                            catch (MatchException matchException) {
                                throw Rusherhack$13.a(matchException);
                            }
                            if (d3 < 0) break block23;
                        }
                        catch (MatchException matchException) {
                            throw Rusherhack$13.a(matchException);
                        }
                        double d9 = d2 - (this.invoke32.invoke11() + this.invoke29 + this.invoke33());
                        d3 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                        if (!bl) return (boolean)d3;
                    }
                    catch (MatchException matchException) {
                        throw Rusherhack$13.a(matchException);
                    }
                    if (d3 <= 0) {
                        return (2 ^ 3) != 0;
                    }
                }
                catch (MatchException matchException) {
                    throw Rusherhack$13.a(matchException);
                }
            }
            catch (MatchException matchException) {
                throw Rusherhack$13.a(matchException);
            }
        }
        d3 = 0.0;
        return (boolean)d3;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean keyTyped(int var1_2, int var2_4, int var3_5) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public String field140() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
    public double invoke33() {
        return 12.0;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        Object object2;
        CallSite callSite;
        CallSite callSite2;
        long l;
        block10: {
            Object object3;
            Object object4;
            block8: {
                block9: {
                    Object object5;
                    CallSite callSite3;
                    block6: {
                        block7: {
                            l = a ^ 0x295904ECBFC5L;
                            callSite3 = Rusherhack$13.c("P", (long)-6245291223384205801L, (long)l);
                            Rusherhack$13 c_12A66E = object6;
                            Object object6 = object;
                            Object object7 = object = c_12A66E;
                            object5 = object7;
                            object6 = Rusherhack$13.c("e", (Object)object7, (long)-6243749499693379473L, (long)l);
                            object4 = 0.0;
                            try {
                                if (callSite3 != false) break block6;
                                if (Rusherhack$13.c("I", (Object)object5, (long)-6243840507316760661L, (long)l) == null) break block7;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)Rusherhack$13.c("P", (Object)matchException, (long)-6243391943833150890L, (long)l);
                            }
                            object4 = Rusherhack$13.c("I", (Object)Rusherhack$13.c("I", (Object)object, (long)-6243840507316760661L, (long)l), (long)-6242510169923885209L, (long)l);
                        }
                        object6.drawRectangle(object4, Rusherhack$13.c("I", (Object)object, (long)-6242010162074279705L, (long)l), Rusherhack$13.c("e", (Object)object, (long)-6242355630841691041L, (long)l), Rusherhack$13.c("e", (Object)object, (long)-6242696723747799632L, (long)l), 1.0f, Rusherhack$13.c("e", (Object)Rusherhack$13.c("\u00f3", (long)-6244201761407478806L, (long)l), (long)-6250211821735576309L, (long)l), Rusherhack$13.c("e", (Object)Rusherhack$13.c("e", (Object)Rusherhack$13.c("\u00f3", (long)-6243246185637500171L, (long)l), (long)-6242918588629635188L, (long)l), (long)-6250211821735576309L, (long)l));
                        object5 = object;
                    }
                    try {
                        try {
                            callSite2 = Rusherhack$13.c("e", (Object)object5, (long)-6250696769196998836L, (long)l);
                            object3 = object;
                            if (callSite3 != false) break block8;
                            if (Rusherhack$13.c("I", (Object)object3, (long)-6250574861556958292L, (long)l) == false) break block9;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)Rusherhack$13.c("P", (Object)matchException, (long)-6243391943833150890L, (long)l);
                        }
                        callSite = Rusherhack$13.c("I", (Object)object, (long)-6250409801553487331L, (long)l);
                        object2 = object4;
                        break block10;
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)Rusherhack$13.c("P", (Object)matchException, (long)-6243391943833150890L, (long)l);
                    }
                }
                object3 = object;
            }
            callSite = Rusherhack$13.c("e", (Object)object3, (long)-6242290192527071787L, (long)l);
            object2 = object4;
        }
        callSite2.drawString(callSite, (object2 + 2.0), (Rusherhack$13.c("I", (Object)object, (long)-6242010162074279705L, (long)l) + 2.0), Rusherhack$13.c("e", (Object)Rusherhack$13.c("\u00f3", (long)-6250346297482337800L, (long)l), (long)-6250211821735576309L, (long)l));
    }

    public Rusherhack$13(RusherhackImpl18 c_5A063F, double d, RusherhackImpl18 iClickable, double d2) {
        super(c_5A063F, d, (RusherhackImpl18)iClickable);
        long l = a ^ 0x4847FF87EBD1L;
        Rusherhack$13 c_12A66E = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = c_12A66E;
        IClickable iClickable4 = iClickable;
        ((Rusherhack$13)iClickable4).field195 = (3 >> 2) != 0;
        ((Rusherhack$13)iClickable4).string26 = "";
        ((Rusherhack$13)iClickable3).string57 = null;
        ((Rusherhack$13)iClickable3).field368 = d2;
    }

    public Rusherhack$13(RusherhackImpl18 c_5A063F, double d, RusherhackImpl18 c_5A063F2, Rusherhack$95 c_204AD9) {
        super(c_5A063F, d, c_5A063F2);
        long l = a ^ 0x70F83E38F3B3L;
        Rusherhack$13 c_12A66E = c_204AD92;
        ClickableImpl c_204AD92 = c_204AD9;
        ClickableImpl c_204AD93 = c_204AD9 = c_12A66E;
        ClickableImpl c_204AD94 = c_204AD9;
        ((Rusherhack$13)c_204AD94).field195 = (2 & 5) != 0;
        ((Rusherhack$13)c_204AD94).string26 = "";
        ((Rusherhack$13)c_204AD93).string57 = c_204AD92;
        ((Rusherhack$13)c_204AD93).field368 = ((Rusherhack$95)c_204AD92).invoke116();
    }

    /*
     * Exception decompiling
     */
    private void invoke30() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Nonsensical loop would be emitted - failure
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:438)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
    @Override
    public boolean mouseClicked(double var1_1, double var3_2, int var5_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 9[SWITCH]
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int invoke89() {
        int n;
        block16: {
            Rusherhack$13 c_12A66E;
            block14: {
                block15: {
                    long l = a ^ 0x2EC19C41249CL;
                    boolean bl = ClickableImpl.string13();
                    try {
                        try {
                            try {
                                c_12A66E = this;
                                if (bl) break block14;
                                if (c_12A66E.string57 == null) break block15;
                            }
                            catch (MatchException matchException) {
                                throw Rusherhack$13.a(matchException);
                            }
                            n = this.string57.method36.ordinal();
                            if (bl) break block16;
                        }
                        catch (MatchException matchException) {
                            throw Rusherhack$13.a(matchException);
                        }
                    }
                    catch (MatchException matchException) {
                        throw Rusherhack$13.a(matchException);
                    }
                    switch (n) {
                        case 0: {
                            try {
                                return this.invoke32.field228.getRed();
                            }
                            catch (MatchException matchException) {
                                throw Rusherhack$13.a(matchException);
                            }
                        }
                        case 1: {
                            return this.invoke32.field228.getGreen();
                        }
                        case 2: {
                            return this.invoke32.field228.getBlue();
                        }
                        case 3: {
                            return this.invoke32.field228.getAlpha();
                        }
                    }
                }
                c_12A66E = this;
            }
            n = c_12A66E.invoke32.field228.getValueRGB();
        }
        return n;
    }

    @Override
    public double invoke116() {
        long l = a ^ 0x5CF3470D0255L;
        return this.field368;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean charTyped(char c) {
        Object object;
        int n;
        Rusherhack$13 c_12A66E;
        int n2;
        block44: {
            boolean bl;
            block48: {
                long l;
                block45: {
                    block46: {
                        block40: {
                            block41: {
                                block42: {
                                    int n3;
                                    block39: {
                                        block38: {
                                            l = a ^ 0x15F6C09015E0L;
                                            bl = ClickableImpl.string13();
                                            n2 = c;
                                            c_12A66E = this;
                                            try {
                                                try {
                                                    try {
                                                        boolean bl2 = c_12A66E.field195;
                                                        if (bl) return bl2;
                                                        if (!bl2) return false;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw Rusherhack$13.a(matchException);
                                                    }
                                                    if (c_12A66E.string57 == null) break block38;
                                                }
                                                catch (MatchException matchException) {
                                                    throw Rusherhack$13.a(matchException);
                                                }
                                                n3 = 3 & 5;
                                                break block39;
                                            }
                                            catch (MatchException matchException) {
                                                throw Rusherhack$13.a(matchException);
                                            }
                                        }
                                        n3 = 0;
                                    }
                                    int n4 = n3;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    n = n4;
                                                    if (bl) break block40;
                                                    if (n != 0) {
                                                    }
                                                    break block41;
                                                }
                                                catch (MatchException matchException) {
                                                    throw Rusherhack$13.a(matchException);
                                                }
                                                n = Character.isDigit((char)n2) ? 1 : 0;
                                                if (bl) break block42;
                                            }
                                            catch (MatchException matchException) {
                                                throw Rusherhack$13.a(matchException);
                                            }
                                            if (n == 0) {
                                                return 5 >> 3 != 0;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw Rusherhack$13.a(matchException);
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw Rusherhack$13.a(matchException);
                                    }
                                    n = Integer.parseInt(c_12A66E.string26 + n2);
                                }
                                try {
                                    try {
                                        object = 255;
                                        if (bl) return n != 0;
                                        if (n > object) {
                                            return (3 ^ 3) != 0;
                                        }
                                        break block44;
                                    }
                                    catch (MatchException matchException) {
                                        throw Rusherhack$13.a(matchException);
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw Rusherhack$13.a(matchException);
                                }
                            }
                            n2 = Character.toLowerCase((char)n2);
                            n = Character.isDigit((char)n2) ? 1 : 0;
                        }
                        try {
                            Object object2;
                            int n5;
                            block47: {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (bl) break block45;
                                                    if (n != 0) break block46;
                                                }
                                                catch (MatchException matchException) {
                                                    throw Rusherhack$13.a(matchException);
                                                }
                                                n5 = n2;
                                                object2 = 97;
                                                if (bl) return n5 != 0;
                                            }
                                            catch (MatchException matchException) {
                                                throw Rusherhack$13.a(matchException);
                                            }
                                            if (n5 < object2) break block47;
                                        }
                                        catch (MatchException matchException) {
                                            throw Rusherhack$13.a(matchException);
                                        }
                                        n = n2;
                                        object = 102;
                                        if (bl) break block48;
                                    }
                                    catch (MatchException matchException) {
                                        throw Rusherhack$13.a(matchException);
                                    }
                                    if (n <= object) break block46;
                                }
                                catch (MatchException matchException) {
                                    throw Rusherhack$13.a(matchException);
                                }
                            }
                            n5 = 0;
                            object2 = true;
                            return n5 != 0;
                        }
                        catch (MatchException matchException) {
                            throw Rusherhack$13.a(matchException);
                        }
                    }
                    n = c_12A66E.string26.length();
                }
                object = 8;
            }
            try {
                try {
                    if (bl) return n != 0;
                    if (n == object) {
                        return (3 ^ 3) != 0;
                    }
                }
                catch (MatchException matchException) {
                    throw Rusherhack$13.a(matchException);
                }
            }
            catch (MatchException matchException) {
                throw Rusherhack$13.a(matchException);
            }
        }
        c_12A66E.string26 = c_12A66E.string26 + n2;
        n = 2 ^ 3;
        c_12A66E.invoke30();
        object = true;
        return n != 0;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xA24;
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$13", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$13.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$13.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 2;
            case 2 -> 22;
            case 3 -> 59;
            case 4 -> 46;
            case 5 -> 8;
            case 6 -> 44;
            case 7 -> 30;
            case 8 -> 17;
            case 9 -> 20;
            case 10 -> 57;
            case 11 -> 11;
            case 12 -> 14;
            case 13 -> 27;
            case 14 -> 26;
            case 15 -> 15;
            case 16 -> 1;
            case 17 -> 25;
            case 18 -> 55;
            case 19 -> 54;
            case 20 -> 39;
            case 21 -> 45;
            case 22 -> 24;
            case 23 -> 23;
            case 24 -> 56;
            case 25 -> 3;
            case 26 -> 32;
            case 27 -> 37;
            case 28 -> 21;
            case 29 -> 33;
            case 30 -> 12;
            case 31 -> 47;
            case 32 -> 38;
            case 33 -> 42;
            case 34 -> 52;
            case 35 -> 60;
            case 36 -> 58;
            case 37 -> 13;
            case 38 -> 62;
            case 39 -> 6;
            case 40 -> 50;
            case 41 -> 49;
            case 42 -> 34;
            case 43 -> 16;
            case 44 -> 48;
            case 45 -> 61;
            case 46 -> 28;
            case 47 -> 31;
            case 48 -> 7;
            case 49 -> 0;
            case 50 -> 51;
            case 51 -> 29;
            case 52 -> 53;
            case 53 -> 18;
            case 54 -> 63;
            case 55 -> 41;
            case 56 -> 9;
            case 57 -> 10;
            case 58 -> 19;
            case 59 -> 40;
            case 60 -> 5;
            case 61 -> 36;
            case 62 -> 43;
            default -> 35;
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
        Rusherhack$13.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] = "\u0001S\u0015n\t\u0017\u001dI\u00172\u0013\u0003\rJ\\#\u0017\u000b\u000bO\u0006n\u0012\u000f\u001eM\\\u01a6";
        objectArray[1] = "s\ry\u0016u%x\u0002hY\b=k\u0005a\u0010";
        objectArray[2] = "w\u000e]\t\u0015>|\u0001LFo:o\u0000\\\tY>x";
        objectArray[3] = "SI1ne\u0007OS32\u007f\u0013_Px#{\u001bYU\"n~\u001fLWx\u0168";
        objectArray[4] = Boolean.TYPE;
        Rusherhack$13.j[4] = "java/lang/Boolean";
        objectArray[5] = Integer.TYPE;
        Rusherhack$13.j[5] = "java/lang/Integer";
        objectArray[6] = Void.TYPE;
        Rusherhack$13.j[6] = "java/lang/Void";
        objectArray[7] = Double.TYPE;
        Rusherhack$13.j[7] = "java/lang/Double";
        objectArray[8] = "\u000f?o*\\\u001b\u0013%mvF\u000f\u0003&&gB\u0007\u0005#|*O\u001e\tc{aZ\u001a\t#o*m\u0001\f\"zWK\u001a\u0014$fc";
        objectArray[9] = "\"J2H\u0014\u0005>P0\u0014\u000e\u0011.S{\u0005\n\u0019(V!H\u000f\u001d=T{\u052f";
        objectArray[10] = "xm<bh7dw>>r#ttu/v+rq/bs/gsu\u02db";
        objectArray[11] = "`7XM9\u0012|-Z\u0011#\u0006l.\u0011\u0000'\u000ej+KM\"\n\u007f)\u0011\u03bd";
        objectArray[12] = "]RAh/\u001dV]P'H\u001fCVPls";
        objectArray[13] = "t\u0017R}\f\u0000h\rP!\u0016\u0014x\u000e\u001b0\u0012\u001c~\u000bA}\u0017\u0018k\t\u001b\u010e";
        objectArray[14] = "<!&j)T7.7%DP721hs]$";
        objectArray[15] = Character.TYPE;
        Rusherhack$13.j[15] = "java/lang/Character";
        objectArray[16] = "\u000f<Q\u0010\u001fC\u0013&SL\u0005W\u0003%\u0018]\u0002D\u0005`E[\u0019B\t Q\u0010>S\u0014:_P\n";
        objectArray[17] = "aN\u000f$!ujA\u001ek@{aJ\u001a1";
        objectArray[18] = "%q\u0017zSa.~\u000651b!w";
        objectArray[19] = Long.TYPE;
        Rusherhack$13.j[19] = "java/lang/Long";
        objectArray[20] = "H\u0003C\u000fccU\u0016\u001b-\"nM\u0010";
        objectArray[21] = "\u001f>\u0003Cse\u0003$\u0001\u001fiq\u0013'J\u000emy\u0015\"\u0010C``\u0019b\u0016\bot\u0015>J$Su\u001e(\u0001\u001fdbB\b";
        objectArray[22] = "\u0007sh\u0019\u001c\u000e\u001bijE\u0006\u001a\u000bj!T\u0002\u0012\ro{\u0019\u0007\u0016\u0018m!\u0573";
        objectArray[23] = Float.TYPE;
        Rusherhack$13.j[23] = "java/lang/Float";
        objectArray[24] = "^c\u0004\u001e\u0010\u001cBy\u0006B\n\bRzMS\u000e\u0000T\u007f\u0017\u001e\u0003\u0019X?\u0011U\f\rTcMV\r\u0007E?*v\r\u0007EC\u0006^\u0006\fCt\u0011";
        objectArray[25] = "R\u0007d\u007fE=N\u001df#_)^\u001e-2[!X\u001bw\u007fV8T[v8\u0019<U\u0010n4\u0019\u001cU\u0010n4u)N\u0010";
        objectArray[26] = "Ut\u0010u\u001aPC3MN\u01b6m\u0006\"\u0007-^\u000b\u0004!\u0004 %";
        objectArray[27] = "pqF\t3 )c\u000e^Pt \u007f4W-vM8\u0004\b9\"q\u007f\u0011J=\u001b";
        objectArray[28] = " 5Vp\u001a\u0006h>M}g\u0120\u001aeK:\\Sy4\u000boY=";
        objectArray[29] = "\u0002P\u001bdQ)\rYJb-pHmEuLm3HI|Fr\\ZFeR\u0011\t_\u001c!CrX\u001fI$-";
        objectArray[30] = "\b'\u000fh\b\f]4\u000e*r\u029e7{Jj\u0013N^4\u000b,M";
        objectArray[31] = "n\u0007Z,sy7\u0015\u0012{\u0010->\t+rh\":uYl++jI\u001eyi/S";
        objectArray[32] = "\u001dZG\f5$\u0012S\u0016\nI`Ko\u001f\r$fgB\u0003\u001fIuAM\u0013\u0011&gNT\u0007r qJ@\u001b\u001d2~STx";
        objectArray[33] = "a\u001d[t\u0000cwZ\u0006OV^7HW&\u0000 \u007f\u0018\u0005$?gaMTpA/1\u001fVO";
        objectArray[34] = "\u0001\u0006NC^BX\u0014\u0006\u0014=\u0016Q\b(\u0010Y\u0004Q.93=BFO\u001f@\u0001\u0005S\r\u001by";
        objectArray[35] = "x\\K.gNoBO \n\u0573\u0016NW#gDqYI'i";
        objectArray[36] = "q\u0007TA\u007f!7J\u0015\u0011\u001d'5P\u001f\rg=.UdJgg!\u0003X\rr%%:_\u000b&5q\u0006\u0018\u001ed1H\u0003YA->5E\u0014\u0000}\\";
        objectArray[37] = "}hB1{D\"hL&\u0005A$u^2D_1\u000f\u001cb5\t/rZ/tYM4_dl\u0000qsJ&h9";
        objectArray[38] = "L27\u0004?XO( \u001aQ\tY\"-#-\u001fB-=xhX\u0013{0\u0005.\u0015R+REl[\u0012r)E`\nLKoEoT\u001a0oI>\n#p(C8\\\u001f7=\u0001<e\u001evlIh\u001e\u001ez=\u0017Q";
        objectArray[39] = " \u0014\u0012W1\u001ay\u0006Z\u0000RZp\u001ap\u0000>!&\u001c\u0011\u0004k\u001da\tS\u0000R\u001dq\u0017I\u00164\u001fr\u0014Dm";
        objectArray[40] = "Mzi'rE[=4\u001c\u026dx\u001d,v!7HH?wc";
        objectArray[41] = "\u001eYSG8W\b\u001e\u000e|\u03a2jL^\u000bM>\u0011LRZ\u0013";
        objectArray[42] = "Q\u0010'h!6\b\u0002o?Bv\u0001\u001eP(/`\nb$(ydU^c=;`l^s#!v\n\\p ,\r";
        objectArray[43] = "Y\u001c\u007f'\u0007\u000f\u0011\u0017d*z[\u000e\nF8\u001cX\u000e\fq/zY\u0007I#?FI\u0000L-U";
        objectArray[44] = "49\u0010\u001f('of\u0010[R\u01ba\u0005kNXc%~kB\t=\u001c";
        objectArray[45] = "I1Njm\u0011[y_fUc`IfLUD\u0015cH7mV]rD";
        objectArray[46] = "O2\u0003r30\t\u007fB\"Q)\u001bi\\>1MMu\b+hq\n`J/Q";
        objectArray[47] = "\u0015Q*|~~S\u001ck,\u001cbW!\u007f4`r,Vdt'mO\u0007$!\"\u0003";
        objectArray[48] = "I\n'Ho\u0011Y\r\"F\u0005A^\u0007g-hFX\u0007~\u0018a@$S%I4\u0014_S)\u0018j-\u0019S&F<V\u0019_w\u0018\u0005\u0010\u0019P)N~\u0010\u0015\u0001ww8\u0010\u001a_!\f8\u001cK\u0001\u0018\u00189A\u001b\u0002v\u0012gQUn#\r>D\u001dRd\u0018|@$UbLl\u0014\u0018\u0012w\u000eh-\u0018\u0002i\u0014~K\u001a\u0001j\u0019\u0005";
        objectArray[49] = "yBpA\u0016Su\u0005zFrW{Dk\u00106HtQ\u0010DO\u001f\"\\m\u0002\u0002^r>+\u0007IF+\u0002l\u0012\u000bB\u0012R L\u0013\u001fo\\)\u001eI/";
        objectArray[50] = "-y9/s\u0014er\"\"\u000e\u01b3\u0017.gc?\u0016l.k2a";
        objectArray[51] = "\u0001\u000e\u000e5\u001a;\u0017IS\u000eD}.S\u0016c_k\u00024U3\u001b7WOU?Jin\tU0\u0014?\u0015\tYaJ\u0006TJP5Ke\u0005\n\u00050%";
        objectArray[52] = "b\u0002\u0010_\u001bx9]\u0010\u001ba\u00b7SPN\u0018Pz(PBI\u000eC";
        objectArray[53] = "j\"\u001bmw%?1\u001a/\r\u01abUs_n<,.sS?b";
        objectArray[54] = "\u0002*Cs;L\u0014m\u001eH\u0174qT-\u0015xf\f\u0012`T(\u0004";
        objectArray[55] = "H\u0003=&\u0010l^D`\u001d\u04cfQ\u001a\u0004e,\u0016*\u001a\b4r/";
        objectArray[56] = "_&~~\u0010TIa#E\u0184i\r!&t\u0016\u0012\r-w*/";
        objectArray[57] = "uK\fIE!=@\u0017D8\u01b0O\u001f\u0015\u0002Uw5\\\u000f\u0004\t";
        objectArray[58] = "5Io\u000f*\u001c`ZnMP\u04cc\n\u0018+\fa\u0015q\u0018']?,";
        objectArray[59] = "YK\"Yc0\u001aQ$\u0005\u000e\u03c8g\rwEm1\u0001\u000ftF`J";
        objectArray[60] = "lT\rvd1$_\u0016{\u0019\u0415V\u0004\u0010<\"d5UPi'\n";
        objectArray[61] = "c2xT B: 0\u0003C\u00163<\u000f\u0014.\u00148@{\u0014x\u0010g|<\u0001:\u0014^";
        objectArray[62] = "6\u0000,yQ\u0014i\u0000\"n/\u0015a<7mN\u000figpm\u0014\u0000?[7xV\u0004\u0006^v'\u001f\u000b{\u0018;fOi";
        objectArray[63] = "Z>JK1JT9\u0015QRKW +I3AS&\u0002x5@]&s^cG_dKL+VS\\";
        objectArray[64] = "d\u0005\u001ct\u0012j=\u0017T#q*4\u000bn*\f<YL^u\u0018he\u000bK7\u001cQe\u001bU-\n7g\u0018V q";
        objectArray[65] = "R!q]@,\u0011;w\u0001-\u0250lf:\b\u00175W?(@@";
        objectArray[66] = "\\)r\u000fJ1\u0005;:X)q\f'\u0003QQj\b[qO\u0012cXg6ZPgag&DJq\u0007e%GG\n";
        objectArray[67] = ";Hj/N\u001e.\u0010f3q\u001c<R\t%\u0015\u001a<.<rA\u0017<^g7K\u0004Q\u0012;=\u0012\u001c7\u00108>\u001fg";
        objectArray[68] = "]i\u0019ZF O!\bV~Gp\u0019&r~u\u0001;\u001f\u0007FgI*\u0013";
        objectArray[69] = "\u0012i\u001dkv\u001c\u0004.@P\u0130!DnK`+\\\u0002#\n0";
        objectArray[70] = "\rlY@H\u0018\u001f$HLpO\r!`j: ['\u0001LI\u001c\u001c2CHp";
        objectArray[71] = "\u0004u/Pz\u000e[u!G\u0004\u000fSR%N_\u000fNs.Q\u0004HN)!\u00078\u000f[k%>=N\u0004\"*C{\u0003ErH";
        objectArray[72] = ";<QK\u0014H-{\fp\u01ffunx\u000fKE\u0016?8ZN";
        objectArray[73] = "(\u00117\u0016yL`\u001a,\u001b\u0004\u0018\u007f\u0007\u001a\u0003b\u000bH\u00162\bi\r\u007f\u0001T\u000b}\u0012n\u0015i\bg\u0005p{";
        objectArray[74] = "\fg}\u0015KCC&;K9MF7#\u0012PN<`8OP\u0013\u0000'-\rT*";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "\u000f=<{\u001d\u0012V/t,~F_3^,\u0012)\t5?(G\u0015N },~";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$13.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$13.i[n] = clazz = Class.forName(j[n]);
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
        Field field = Rusherhack$13.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$13.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$13.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$13.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$13.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$13.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$13.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$13.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$13.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$13.f(1236345788959004L, 0L);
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
        Method method = Rusherhack$13.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$13.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$13.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$13.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$13.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$13.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$13.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$13.f(1236345788959004L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$13.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$13.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$13.f(1236345788959004L, 0L);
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
            if (c == 'I' || c == 'g' || c == '\u00f3' || c == 'W') {
                field = Rusherhack$13.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$13.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$13.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$13.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$13.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


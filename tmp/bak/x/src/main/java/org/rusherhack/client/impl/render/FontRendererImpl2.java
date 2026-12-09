/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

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
import net.minecraft.class_1060;
import net.minecraft.class_11642;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_377;
import net.minecraft.class_390;
import net.minecraft.class_4587;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_9243;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.NamedImpl;
import org.rusherhack.client.impl.render.Render$26;
import org.rusherhack.local.LocalAccess;

public final class FontRendererImpl2
implements IFontRenderer {
    private boolean field91;
    public static final String field318;
    public static final FontRendererImpl2 invoke99;
    private boolean field362;
    private static final float field220 = 5.0f;
    private int field141;
    private static int method29;
    private NamedImpl invoke28;
    private class_377 field595;
    private final class_327 string143;
    private class_327 field51;
    public static final FontRendererImpl2 string75;
    private class_390 field331;
    private class_332 field580;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] h;

    @Override
    public boolean isBuilding() {
        long l = b ^ 0x9670B9FCCCBL;
        return (boolean)FontRendererImpl2.b("I", (Object)this, (long)-6137783777763745810L, (long)l);
    }

    @Override
    public void popScissorBox() {
    }

    @Override
    public void setDefaultShadowState(boolean bl) {
        long l = b ^ 0x95E5DC2D9E2L;
        boolean bl2 = bl;
        FontRendererImpl2 c_C65B59 = this;
        FontRendererImpl2.b("X", (Object)c_C65B59, (boolean)bl2, (long)-4615997741313640133L, (long)l);
    }

    public FontRendererImpl2(class_327 object) {
        long l = b ^ 0x2B49E493F2DBL;
        FontRendererImpl2 c_C65B59 = object2;
        Object object2 = object;
        object = c_C65B59;
        int n = (int)f;
        Object object3 = object;
        Object object4 = object;
        Object object5 = object;
        object();
        FontRendererImpl2.b("X", (Object)object5, (3 ^ 3) != 0, (long)-7727592009557302786L, (long)l);
        FontRendererImpl2.b("X", (Object)object5, (2 ^ 3) != 0, (long)-7725489112292027902L, (long)l);
        FontRendererImpl2.b("X", (Object)object4, null, (long)-7722367052893057364L, (long)l);
        FontRendererImpl2.b("X", (Object)object4, null, (long)-7724077274790656885L, (long)l);
        FontRendererImpl2.b("X", (Object)object3, null, (long)-7724269149104543862L, (long)l);
        FontRendererImpl2.b("X", (Object)object3, null, (long)-7724535515717356465L, (long)l);
        FontRendererImpl2.b("X", (Object)object, (int)n, (long)-7727216719832835763L, (long)l);
        ((FontRendererImpl2)object).string143 = object2;
    }

    @Override
    public boolean getDefaultShadowState() {
        long l = b ^ 0x27AA2CE6F9FAL;
        return (boolean)FontRendererImpl2.b("I", (Object)this, (long)-6924143179669530333L, (long)l);
    }

    @Override
    public void end() {
        FontRendererImpl2 c_C65B59;
        long l;
        block4: {
            block5: {
                l = b ^ 0x4EB331B9462BL;
                CallSite callSite = FontRendererImpl2.b("A", (long)2323805181721775397L, (long)l);
                try {
                    try {
                        c_C65B59 = this;
                        if (callSite == null) break block4;
                        if (FontRendererImpl2.b("\u00c9", (Object)c_C65B59, (long)2320336799615736712L, (long)l) != false) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)2321924008431871810L, (long)l);
                    }
                    throw new IllegalStateException((String)((Object)FontRendererImpl2.b("A", (Object)FontRendererImpl2.a("r", (int)29968, (long)(0x3A53C2DC8DED2800L ^ l)), (long)2316609703960742509L, (long)l)));
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)2321924008431871810L, (long)l);
                }
            }
            c_C65B59 = this;
        }
        FontRendererImpl2.b("X", (Object)this, (3 ^ 3) != 0, (long)2320042069358941454L, (long)l);
        FontRendererImpl2.b("X", (Object)c_C65B59, null, (long)2323269557555281571L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public void field590(NamedImpl object, int n) {
        FontRendererImpl2 c_C65B59;
        FontRendererImpl2 c_C65B592;
        int n2;
        long l;
        block17: {
            Object object2;
            block15: {
                CallSite callSite;
                block16: {
                    l = b ^ 0x5955EEC5DA16L;
                    callSite = FontRendererImpl2.b("A", (long)-4899134199685869288L, (long)l);
                    n2 = n;
                    c_C65B592 = this;
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        object2 = object;
                                        if (callSite == null) break block15;
                                        if (object2 == null) break block16;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-4898730624011666561L, (long)l);
                                    }
                                    object2 = object;
                                    if (callSite == null) break block15;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-4898730624011666561L, (long)l);
                                }
                                if (FontRendererImpl2.b("\u00c9", (Object)object2, (Object)FontRendererImpl2.b("I", (Object)c_C65B592, (long)-4898822687864279994L, (long)l), (long)-4892806165009515185L, (long)l) == false) break block16;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-4898730624011666561L, (long)l);
                            }
                            if (n2 != FontRendererImpl2.b("I", (Object)c_C65B592, (long)-4895945742449790592L, (long)l)) break block16;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-4898730624011666561L, (long)l);
                        }
                        return;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-4898730624011666561L, (long)l);
                    }
                }
                try {
                    c_C65B59 = c_C65B592;
                    if (callSite == null) break block17;
                    FontRendererImpl2 c_C65B593 = c_C65B592;
                    FontRendererImpl2.b("\u00c9", (Object)c_C65B593, (long)-4898218273811004897L, (long)l);
                    FontRendererImpl2.b("X", (Object)c_C65B593, (NamedImpl)object, (long)-4898822687864279994L, (long)l);
                    FontRendererImpl2.b("X", (Object)c_C65B59, (int)n2, (long)-4895945742449790592L, (long)l);
                    object2 = object;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-4898730624011666561L, (long)l);
                }
            }
            try {
                if (object2 == null) {
                    FontRendererImpl2.b("X", (Object)c_C65B592, null, (long)-4892644188141181343L, (long)l);
                    return;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-4898730624011666561L, (long)l);
            }
            c_C65B59 = c_C65B592;
        }
        object = FontRendererImpl2.b("\u00c9", (Object)c_C65B59, (Object)object, (float)((float)n2 / 2.0f), (float)5.0f, (long)-4896312269799648999L, (long)l);
        CallSite callSite = FontRendererImpl2.a("r", (int)10282, (long)(0x44F15257F0E86905L ^ l));
        CallSite callSite2 = FontRendererImpl2.b("\u00e3", (long)-4898103596104732238L, (long)l);
        FontRendererImpl2.b("n", (int)(callSite2 + (5 >> 2)), (long)-4898103596104732238L, (long)l);
        Object object3 = FontRendererImpl2.b("A", (Object)callSite, (Object)((String)((Object)FontRendererImpl2.a("r", (int)5577, (long)(0x3BE8BDADB07654E3L ^ l))) + (int)callSite2), (long)-4893098265956175394L, (long)l);
        object3 = new class_377(new class_11642((class_1060)((Object)FontRendererImpl2.b("\u00c9", (Object)FontRendererImpl2.b("\u00e3", (long)-4896033283503923944L, (long)l), (long)-4892829604931485718L, (long)l)), (class_2960)object3));
        FontRendererImpl2.b("\u00c9", (Object)object3, (Object)FontRendererImpl2.b("A", (Object)new class_390.class_9241((class_390)object, (class_9243.class_9244)((Object)FontRendererImpl2.b("\u00e3", (long)-4892369349796928140L, (long)l))), (long)-4896122893667764839L, (long)l), (Object)FontRendererImpl2.b("A", (long)-4898337845450810215L, (long)l), (long)-4897688819808056635L, (long)l);
        FontRendererImpl2 c_C65B594 = c_C65B592;
        FontRendererImpl2.b("X", (Object)c_C65B594, (class_390)object, (long)-4899757797403832505L, (long)l);
        FontRendererImpl2.b("X", (Object)c_C65B592, (class_377)object3, (long)-4899461454587945854L, (long)l);
        FontRendererImpl2 c_C65B595 = c_C65B592;
        FontRendererImpl2.b("X", (Object)c_C65B594, (class_327)new class_327(new Render$26((class_377)object3)), (long)-4892644188141181343L, (long)l);
    }

    @Override
    public double getFontHeight() {
        block4: {
            CallSite callSite;
            long l;
            block5: {
                l = b ^ 0x64B4BF4BAAB7L;
                CallSite callSite2 = FontRendererImpl2.b("A", (long)-3700839008334519879L, (long)l);
                try {
                    try {
                        callSite = FontRendererImpl2.b("I", (Object)this, (long)-3694944104791583040L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-3700538793213129762L, (long)l);
                    }
                    return (double)FontRendererImpl2.b("I", (Object)this, (long)-3697694265309150943L, (long)l) / 2.0;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-3700538793213129762L, (long)l);
                }
            }
            callSite = FontRendererImpl2.b("A", (Object)FontRendererImpl2.b("I", (Object)this, (long)-3698237808668484662L, (long)l), (long)-3701104040349412326L, (long)l);
        }
        return 9.0;
    }

    @Override
    public void scissorBox(double d, double d2, double d3, double d4) {
    }

    public class_327 field408() {
        CallSite callSite;
        block4: {
            long l;
            block5: {
                l = b ^ 0x5A5E359AA5C6L;
                CallSite callSite2 = FontRendererImpl2.b("A", (long)-4336187518042050872L, (long)l);
                try {
                    try {
                        callSite = FontRendererImpl2.b("I", (Object)this, (long)-4338702555620550223L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite != null) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-4335781750091578193L, (long)l);
                    }
                    return FontRendererImpl2.b("I", (Object)this, (long)-4333581439628716869L, (long)l);
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-4335781750091578193L, (long)l);
                }
            }
            callSite = FontRendererImpl2.b("I", (Object)this, (long)-4338702555620550223L, (long)l);
        }
        return callSite;
    }

    @Override
    public double drawString(class_4587 object, class_5481 class_54812, double d, double d2, int n, boolean bl) {
        long l = b ^ 0xB0D7070029CL;
        FontRendererImpl2 c_C65B59 = object2;
        Object object2 = object;
        Object object3 = object = c_C65B59;
        object2 = FontRendererImpl2.b("\u00c9", (Object)object3, (long)7243070490293959713L, (long)l);
        FontRendererImpl2.b("\u00c9", (Object)FontRendererImpl2.b("I", (Object)object3, (long)7244793046742006292L, (long)l), (Object)object2, (Object)class_54812, (int)((int)d), (int)((int)d2), (int)n, (boolean)bl, (long)7243165431501957444L, (long)l);
        return d + (double)FontRendererImpl2.b("\u00c9", (Object)object2, (Object)class_54812, (long)7245472600707732059L, (long)l);
    }

    @Override
    public double drawString(class_4587 object, String string, double d, double d2, int n, boolean bl) {
        long l = b ^ 0x1828242B9F9BL;
        FontRendererImpl2 c_C65B59 = object2;
        Object object2 = object;
        Object object3 = object = c_C65B59;
        object2 = FontRendererImpl2.b("\u00c9", (Object)object3, (long)-467357205124980442L, (long)l);
        FontRendererImpl2.b("\u00c9", (Object)FontRendererImpl2.b("I", (Object)object3, (long)-464504349253605613L, (long)l), (Object)object2, (Object)string, (int)((int)d), (int)((int)d2), (int)n, (boolean)bl, (long)-468239003155799191L, (long)l);
        return d + (double)FontRendererImpl2.b("\u00c9", (Object)object2, (Object)string, (long)-462069249712392089L, (long)l);
    }

    @Override
    public double drawWrappedText(class_4587 object, class_5348 object2, double d, double d2, int n, boolean bl, double d3, double d4) {
        long l = b ^ 0x3AA9283000C7L;
        FontRendererImpl2 c_C65B59 = object3;
        Object object3 = object2;
        object2 = c_C65B59;
        object = FontRendererImpl2.b("\u00c9", (Object)object2, (long)7412854171521908346L, (long)l);
        double d5 = 0.0;
        Object object4 = object3 = FontRendererImpl2.b("\u00c9", (Object)FontRendererImpl2.b("\u00c9", (Object)object, (Object)object3, (int)((int)d3), (long)7412091353935599212L, (long)l), (long)7406605414749325425L, (long)l);
        while (FontRendererImpl2.b("\u00c9", (Object)object4, (long)7408549306145754925L, (long)l) != false) {
            class_5481 class_54812 = (class_5481)((Object)FontRendererImpl2.b("\u00c9", (Object)object3, (long)7409203600478240150L, (long)l));
            object4 = object3;
            FontRendererImpl2.b("\u00c9", (Object)FontRendererImpl2.b("I", (Object)object2, (long)7408875762050594895L, (long)l), (Object)object, (Object)class_54812, (int)((int)d), (int)((int)(d2 + d5)), (int)n, (boolean)bl, (long)7412877921767926559L, (long)l);
            d5 += FontRendererImpl2.b("\u00c9", (Object)object2, (long)7409897593705601632L, (long)l) + d4;
        }
        return d5;
    }

    @Override
    public double getStringWidth(String object) {
        long l = b ^ 0x4F94DC9CA05FL;
        FontRendererImpl2 c_C65B59 = object2;
        Object object2 = object;
        object = c_C65B59;
        return (double)FontRendererImpl2.b("\u00c9", (Object)FontRendererImpl2.b("\u00c9", (Object)object, (long)-4159132916976623902L, (long)l), (Object)object2, (long)-4156204754571769949L, (long)l);
    }

    private void field29() {
        FontRendererImpl2 c_C65B59;
        long l;
        block10: {
            block11: {
                CallSite callSite;
                block8: {
                    block9: {
                        l = b ^ 0x5CEE13735240L;
                        callSite = FontRendererImpl2.b("A", (long)3770853042685417806L, (long)l);
                        try {
                            try {
                                c_C65B59 = this;
                                if (callSite == null) break block8;
                                if (FontRendererImpl2.b("I", (Object)c_C65B59, (long)3771650854196057300L, (long)l) == null) break block9;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)3770132773302596393L, (long)l);
                            }
                            FontRendererImpl2 c_C65B592 = this;
                            FontRendererImpl2.b("\u00c9", (Object)FontRendererImpl2.b("I", (Object)c_C65B592, (long)3771650854196057300L, (long)l), (long)3770241289408196457L, (long)l);
                            FontRendererImpl2.b("X", (Object)c_C65B592, null, (long)3771650854196057300L, (long)l);
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)3770132773302596393L, (long)l);
                        }
                    }
                    c_C65B59 = this;
                }
                try {
                    try {
                        if (callSite == null) break block10;
                        if (FontRendererImpl2.b("I", (Object)c_C65B59, (long)3771366139485865745L, (long)l) == null) break block11;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)3770132773302596393L, (long)l);
                    }
                    FontRendererImpl2 c_C65B593 = this;
                    FontRendererImpl2.b("\u00c9", (Object)FontRendererImpl2.b("I", (Object)c_C65B593, (long)3771366139485865745L, (long)l), (long)3768557255808868630L, (long)l);
                    FontRendererImpl2.b("X", (Object)c_C65B593, null, (long)3771366139485865745L, (long)l);
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)3770132773302596393L, (long)l);
                }
            }
            c_C65B59 = this;
        }
        FontRendererImpl2.b("X", (Object)this, null, (long)3769464180978069047L, (long)l);
        FontRendererImpl2.b("X", (Object)c_C65B59, null, (long)3771174265438544912L, (long)l);
    }

    @Override
    public void begin(class_332 object) {
        Object object2;
        Object object3;
        long l;
        block7: {
            block8: {
                l = b ^ 0x4DD7DB54F012L;
                CallSite callSite = FontRendererImpl2.b("A", (long)-7636183138643690724L, (long)l);
                FontRendererImpl2 c_C65B59 = object3;
                object3 = object;
                object = c_C65B59;
                try {
                    try {
                        object2 = object;
                        if (callSite == null) break block7;
                        if (FontRendererImpl2.b("\u00c9", (Object)object2, (long)-7635152356670083663L, (long)l) == false) break block8;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-7638066547174026885L, (long)l);
                    }
                    throw new IllegalStateException((String)((Object)FontRendererImpl2.b("A", (Object)FontRendererImpl2.a("r", (int)3275, (long)(0x6A5FD4B5404D67EAL ^ l)), (long)-7637345465040230641L, (long)l)));
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-7638066547174026885L, (long)l);
                }
            }
            object2 = object;
        }
        try {
            boolean bl = 3 & 5;
            Object object4 = object;
            FontRendererImpl2.b("X", (Object)object4, (class_332)object3, (long)-7636721513464199014L, (long)l);
            FontRendererImpl2.b("X", (Object)object4, (boolean)bl, (long)-7634882725799288009L, (long)l);
            FontRendererImpl2.b("X", (Object)object2, (boolean)bl, (long)-7637847633739345717L, (long)l);
            if (FontRendererImpl2.b("A", (long)-7637089731524558784L, (long)l) == false) {
                FontRendererImpl2.b("A", (Object)new String[5], (long)-7636063695967770306L, (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw FontRendererImpl2.b("A", (Object)illegalStateException, (long)-7638066547174026885L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    private class_390 field244(NamedImpl var1_2, float var2_3, float var3_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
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
    public double drawWrappedText(class_4587 class_45872, String string, double d, double d2, int n, boolean bl, double d3, double d4) {
        long l = b ^ 0x5591B57F4979L;
        boolean bl2 = bl;
        FontRendererImpl2 c_C65B59 = this;
        return (double)FontRendererImpl2.b("\u00c9", (Object)c_C65B59, (Object)class_45872, (Object)FontRendererImpl2.b("A", string, (long)3417952862116956700L, (long)l), (double)d, (double)d2, (int)n, (boolean)bl2, (double)d3, (double)d4, (long)3417171377823332251L, (long)l);
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D3A;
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
                throw new RuntimeException("org/rusherhack/client/impl/render/FontRendererImpl2", exception);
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
            FontRendererImpl2.d[n2] = FontRendererImpl2.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FontRendererImpl2.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/render/FontRendererImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 30;
            case 1 -> 9;
            case 2 -> 53;
            case 3 -> 16;
            case 4 -> 49;
            case 5 -> 58;
            case 6 -> 33;
            case 7 -> 6;
            case 8 -> 10;
            case 9 -> 8;
            case 10 -> 41;
            case 11 -> 54;
            case 12 -> 35;
            case 13 -> 12;
            case 14 -> 63;
            case 15 -> 27;
            case 16 -> 23;
            case 17 -> 5;
            case 18 -> 62;
            case 19 -> 25;
            case 20 -> 7;
            case 21 -> 48;
            case 22 -> 37;
            case 23 -> 60;
            case 24 -> 20;
            case 25 -> 39;
            case 26 -> 18;
            case 27 -> 19;
            case 28 -> 51;
            case 29 -> 21;
            case 30 -> 24;
            case 31 -> 15;
            case 32 -> 44;
            case 33 -> 0;
            case 34 -> 3;
            case 35 -> 29;
            case 36 -> 14;
            case 37 -> 28;
            case 38 -> 52;
            case 39 -> 55;
            case 40 -> 1;
            case 41 -> 38;
            case 42 -> 2;
            case 43 -> 59;
            case 44 -> 45;
            case 45 -> 57;
            case 46 -> 17;
            case 47 -> 46;
            case 48 -> 56;
            case 49 -> 31;
            case 50 -> 40;
            case 51 -> 13;
            case 52 -> 22;
            case 53 -> 11;
            case 54 -> 32;
            case 55 -> 42;
            case 56 -> 4;
            case 57 -> 50;
            case 58 -> 26;
            case 59 -> 61;
            case 60 -> 47;
            case 61 -> 43;
            case 62 -> 34;
            default -> 36;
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
        FontRendererImpl2.h[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "ln\u0013'8\rpt\u0011{\"\u0019`wZj&\u0011fr\u0000'#\u0015spZ{/\u0016gy\u0006'\u013b";
        objectArray[1] = Integer.TYPE;
        FontRendererImpl2.h[1] = "java/lang/Integer";
        objectArray[2] = "GNg9\t1YF}vh&GJr,T";
        objectArray[3] = "\u0007y#1\u0016\u0000\fv2~w\u000e\u0007}6$";
        objectArray[4] = "`hun\u000fT|rw2\u0015@lq<#\u0011Hjtfn\u0014L\u007fv<2\u0018Ok\u007f`n\u0267";
        objectArray[5] = "\u001b\u0002W_83n\"\\P)|\u0013:OW 5{";
        objectArray[6] = "G*\u000bED;L%\u001a\n>?_$\nE\b;H";
        objectArray[7] = "\u0002x\"(k1\u0002x5tg>\u001835jg+\u001fBe41";
        objectArray[8] = Boolean.TYPE;
        FontRendererImpl2.h[8] = "java/lang/Boolean";
        objectArray[9] = " .Y\u0006Ha<4[ZRu,7\u0010KV}*2J\u0006Sy?0\u0010Z_z+9L\u0006\u0129";
        objectArray[10] = "\u0005:?\u0004\u0002w\u00064g\u0003Eu\nu\u0019\u0004Xq";
        objectArray[11] = "G+\\o!\u0003G+K3-\f]`K--\u0019Z\u0011\u0011p}[";
        objectArray[12] = "g]\u001f&KIlR\u000ei6Q\u007fU\u0007 ";
        objectArray[13] = Void.TYPE;
        FontRendererImpl2.h[13] = "java/lang/Void";
        objectArray[14] = "\u0017+#GiB\u0012>(GpA\u00115j\u000fwP\u001d-=\u0019`\u001b>+!\fQL\b<";
        objectArray[15] = Long.TYPE;
        FontRendererImpl2.h[15] = "java/lang/Long";
        objectArray[16] = "4~(cz\u00177pp@-\r;]+d2\u001c,";
        objectArray[17] = "y+0\u001d~F|>;\u001dB^\u007f7#V`sc?1V`";
        objectArray[18] = "|6q}R\b`,s!H\u001cp/80L\u0014v*b}A\rzjc'I\u0011`j_'E\u0010F0\u007f?S";
        objectArray[19] = "\u0015\u001ep$<\u0019\u0010\u000b{$#\u0017\t\u0018rg~#\u001f\u0001xx)=\u000e\rta";
        objectArray[20] = "\"\u0003\u0007g\u0015U!\r_`RW-L7oW^;";
        objectArray[21] = "=Y25$\u001cH{1;|\u001b\u000fy=z\u001d\r\u0003{\u0017$&\u0014\t{c";
        objectArray[22] = "/k;X[\u001b*$\u0004W\u0005\u00071Y9K\u0010\u0013(";
        objectArray[23] = "N+Icy?K>Bcf1R-K ;\u0005D4A?l\u001dU0B";
        objectArray[24] = "\u001d\u0010\u0014E>\u0010\u001e\u001eLfe\u0018\u0011\u0014\u0010";
        objectArray[25] = "v0\u0018^8Fs%\u0013^!Ep.Q\u0016&T|6\u0006\u00001\u001f_\u0016 65R|";
        objectArray[26] = "=\u0000r\nQ'!\u001apVK31\u0019;GO;7\u001ca\nJ?\"\u001e;VF<6\u0017g\n\u024e";
        objectArray[27] = "j\u0019a&#Rc\u0017bo`_e\u0017vm}Y'\u0006`i:[f\u0004a&\u001aXq\u0002yz+h}\u001f`";
        objectArray[28] = "}8\u001f\u00046-}8\bX:\"gs\bF:7`\u0002R\u0018ow7>\u0007K(7LdY\u001eo";
        objectArray[29] = "& \u000fwM\u001e& \u0018+A\u0011<k\u00185A\u0004;\u001aHn\u0017";
        objectArray[30] = "=\u001ap9m?#\u0012jv\u000f#$\u000f";
        objectArray[31] = "LvP' #R~Jh]3R";
        objectArray[32] = Float.TYPE;
        FontRendererImpl2.h[32] = "java/lang/Float";
        objectArray[33] = "c\u000f\u000e\u0019&ac\u000f\u0019E*nyD\u0019[*{~5I\u000e{";
        objectArray[34] = "bPjvp\u0014bP}*|\u001bx\u001b}4|\u000e\u007fj,a+M";
        objectArray[35] = "-L\u00124CC-L\u0005hOL7\u0007\u0005vOY0vU+\u001e";
        objectArray[36] = "bQgk17bQp7=8x\u001ap)=-\u007fk\"ujn";
        objectArray[37] = "ad>ogI}~<3}]m}w\"yUkx-otLg8\u001e-z^oz*";
        objectArray[38] = "d%\u0007Q/)d%\u0010\r#&~n\u0010\u0013#3y\u001fGJzw";
        objectArray[39] = "FH\u001c%s1FH\u000by\u007f>\\\u0003\u000bg\u007f+[r]8*`";
        objectArray[40] = Double.TYPE;
        FontRendererImpl2.h[40] = "java/lang/Double";
        objectArray[41] = "\"0\f7o?\"0\u001bkc08{\u001buc%?\nJ,4g";
        objectArray[42] = "\tX|\u0003f3\tXk_j<\u0013\u0013kAj)\u0014b=\u001f>j";
        objectArray[43] = "0zh{q\u00020z\u007f'}\r*1\u007f9}\u0018-@/f.";
        objectArray[44] = "\u0018\u0013\u0005\u0005i7\u0018\u0013\u0012Ye8\u0002X\u0012Ge-\u0005)D\u001f<o";
        objectArray[45] = "Z\n~'N\u0010D\u0002dh)\u0011U\u0019i2\u000f\u0017";
        objectArray[46] = "\nyPp\u001f\u000b\u0016cR,\u0005\u001f\u0006`\u0019=\u0002\f\u0000%D;\u0019\n\fePp>\u001b\u0011\u007f^0\n";
        objectArray[47] = "\u0014\u001dc\u0018IAa=h\u0017X\u000e\u001c%{\u0010QGt";
        objectArray[48] = "\u0006S%0\\)\u0003O&3%\u01308\u00105bY*U_):D\u0013";
        objectArray[49] = "PJ\u0019\u001a+t[A]\u0012W\u0002ete\u000e(\u001b|NF\u0004-=nmJ\b:LPC[\f-q\\A\u0013\u0012W&W\u0013O\r&!ZAAc>,ALY^2.\tR#\bjuP\u001cARj.\b#X_<2\u0000\u001d\\\u0002&L";
        objectArray[50] = "\u0007|B$1\\\u001cvD#\fR\u0005+J-[\u0000U\u007f\u0017q\f_^*K|lDT,L";
        objectArray[51] = "\"j5$\u000bp\"!qdez =v9e ug0k\u0000-(>pT";
        objectArray[52] = "j p-;O\u007fj&zD\u001a\u0001b!?8_qbw\":6186>-F1n+<D";
        objectArray[53] = "aFq\u0010d(b\u0013tA[!1\u0002k\u001b7\u0013eA1C[t6\u0003w\u0015+t`\u001eu| x7\u00002B$%-~";
        objectArray[54] = "}\u0004q8\u0011ur\nvohu}\u0017Se\u0010nl3ny\u0005zuh-aYo)\u0005b}\u0001r\u0010\u0006-=\tui\u0013il\f\u0013~\bkeRhz\u0016qnh";
        objectArray[55] = "\f5+Id|\u001b06\u000e\u000et\u00040!\u001e\u000e.QjgLk#\f3's";
        objectArray[56] = "Bc1\u0000|JIhu\b\u0000<w]P\u0014d\u001f@v\\2`\u001bQob\u0001\u0000\u0012Rgp\u000bn\u000fRsdy{N@t2G\u007f\u0013Z\npEk\f\u00124t\u0018qr";
        objectArray[57] = "hnE.n|2u\u000e%Ugcj\u0014/9U0.Juh\u0002>|\t4<r>*\u00146U2dk\b!%22v\nH3z?pO6iat{t";
        objectArray[58] = "3\u0015\u0004u\u001e\b;^\f1.\u0016+H\f`R\u0010-%\btK\u0014%DJ7O\u001cW";
        objectArray[59] = "\u0019$\u0001ZwaC$Z\u0002Hl\u001fe8Z({\u001dc\u0005V*3\u0003\u0019";
        objectArray[60] = "&.\u0017\b.\u0004#2\u0014\u000bWSa/\f\u000f,>\"1\u0005\u0019l[#m\u0005\u000fW\u0003z1Z\n(\u000ef6\u000ek";
        objectArray[61] = "by|F3u8mxHC-hl~\u0011/\u001f<-%OC0k`{M{%iiev";
        objectArray[62] = "\u001blm\u0017a6\u0014o,,\u00feYKj-@95H?(\u0011";
        objectArray[63] = "4(63 R?#r;\\$\u0001\u0016@-:\u0007\n\u000fe!1j=8a1.\u0004 8u%\\\u0011a*rsb\u0015<0\f";
        objectArray[64] = "1,\u001aw\u0012a>/[L\u0223\u000e'.K2L0#sQ";
        objectArray[65] = "5~}\u0011\u000b\u0016:}<*\u00a9yiqz\u0017S\u001cd,#Wl";
        objectArray[66] = "]SUT|\bXOVW\u0005]\u000eSa^`_c\u001fMJy[\u0013\u001f\u001bW{2";
        objectArray[67] = "K`,N f\u0010?qK_\u023f*?\u007f\n#sZ?)\u0017!\u001a\u001aeh\u000b6j\u001a3u\t_";
        objectArray[68] = "Q6%[V_Rc \niV\u0001r?P\u0005dW6o\u0007Q3\u0011jbF\u0018P\u00000aMiHPe!\u000eWL\r\u007f_";
        objectArray[69] = "U]ENW\fQC_Em\u001c_ZGEmF\n\u0000\u0001\u0017\bKWYA(";
        objectArray[70] = "L[GP\bpVGUE1rBJML]@\u0015\u000e\u0015\u00171s\u001fDQ\u001bN{TL\u0015+UeJ\u000bLJ[tE\t-\u001a\u0000*\u0012\tH\u0017]sR6";
        objectArray[71] = "\r\\g\u0013q]\u001d\u0003#\u0014\u0000\u03fdrP9\u001d?G\r]%\u001ak&";
        objectArray[72] = "v\u0006kX,\u0016y\u0005*c$\u0014gv6\u000579vY>\u00037y`\u0001#\u001f,\u0015 ]:YK";
        objectArray[73] = "C\u0018rsf\u0003L\u001b3Hhl\u0012Lx:pWO[tt\u0001PD\u0016:9:\rS\u001atH";
        objectArray[74] = "r4\u0006`\u001f[}7G[\u01414\"h_d\u0019K/tX0";
        objectArray[75] = "rt \u001d\u0003Jhh2\b:Fu~1\u000b:\u001c $wY_\u0011}}7f";
        objectArray[76] = "\u000e0i\u0003G\f\u0005;-\u000b;z;\u000e\u001c\u0017Gc)>5\u0006lz\u0000#6\u0013G4\u0007 >\u0001IZ\u001a *\u0015;\u0004\r$/\u0013K\u0004[9-z";
        objectArray[77] = "\u001ePg4X;CGkz)iNV\f;QxXW,=Dl\"\u0006=v[q\u0019[*z\u0015\u0000\u0013\u000bj{\u0016e\u001eV3;)";
        objectArray[78] = "?u'\u0002\u0012Ra|?\u000epMmx-\u000e\u001c\u007f=:tUK(id5\u0006\n\u0015ef}\u0018p";
        objectArray[79] = "\u001a=9<N\u001c\u0014,6>/\u001a\u0010O8sJ@\u001f.6bEB~";
        objectArray[80] = "\u00147>aT\u0010J>&m6\u000fF:4mZ=\u0016wd1\tjPz?t\u000fTT'%\n\u0006\u0000V:=z\u0006VK8T;\u0007W\u0016y16Z\u000eVF";
        objectArray[81] = "@\"\u000b\u001eDF\bhYB$Z\u0014)\u001b\u001a^M?7\u0000=YD\u001dP\\\u0018DRB5]DDDyj\u0005\u001bV\u001b\u001ckY\u001b@ ";
        objectArray[82] = "b]-#\u0013\")Dx=)\u0438XVvbCf>C!bV]";
        objectArray[83] = "e=/\rTNr82J>H`;:PUun>8KSW\t$b\\@\u00147 ?F>F4f7\b\\\u001c4=o7";
        objectArray[84] = "oJ4\bDS$Sa\u0016~\u0208UAoI\u0014\u00173T8I\u0001,d\u0000cIAIi]:\t~";
        objectArray[85] = "uE\u001abC:zF[YH/q\u0004\u007f#M-`\u0016L\u0005I%d{Y'\u0014+$\u0018\u001d%Hd\u0018\u0001@fMi}F\u00197\u001aUcBR%C9#\u001eKc$.!\t\\>Hn}\u0010\u001aY_is\u0005\u0019g[4i{\u001d;Gjy\u0004\u0010'@>\u0018\u0000\u0019+X2t@E2\u001eUcBR%C9#\u001eKc$.!\t\\>Hn}\u0010\u001aY";
        objectArray[86] = "A73Q}%N4rj\u016dJ\u0012u{\tcp\u0017ix\n";
        objectArray[87] = "\u001a\u0010{\fQ/XS\u007f\u0004#(\t\u001dbo\u0019-\u0004\u001f%\n\u0018q\u0004\t\u001e";
        objectArray[88] = "\u001d1\t~[^\u000b4\u0019t1Q\u001f:5v\\Yr?\u0012=\n\t\u000b#J}\b4CnF1\u000eQN3\u001fq1";
        objectArray[89] = "]\t\u0000^Z,]\u0017J\f3;K\u0005X\u0007_\t\u001aB\u0004_\u000b^\u0016\u0013E\u001cZ.\u0016EX\u001e3\"\u0018\u0016\t\u001eMgY\u0018Y`";
        objectArray[90] = "p\u0013\u001e\u000eO\f\u007f\u0010_5\u052ec`\u001cANN_x_\u001eY";
        objectArray[91] = ";^z\u0004\r*4];?\u02d6E0PxO\u0004$0\u001b<\u000f";
        objectArray[92] = "M'M{+XZ\"P<A@],W\"\u0019FZ%<-#J\u001b/_:&W\\E";
        objectArray[93] = "\u001fy]PV*]:YX$+\b\u007f~^T7a9ZP\u001b*\u001e4FWOK";
        objectArray[94] = "\u0006\u000eh-\r\u0014\\\u001al#}G\u0000\nnq*\u0010^X0\u001d@\u0011\u001b\u000b5qCD\u001eZ";
        objectArray[95] = "EL?&k0JO~\u001d\u0537_K\u001fof58Q\u0003}s";
        objectArray[96] = "]ZDE9eRY\u0005~?qz\u0019\u001f\u001a2kV\u000b~C<i\u000f\u0005\u0001N n[d";
        objectArray[97] = "\u001f;c\rfc\u00108\"6\u0170\f\t92H82\rd(";
        objectArray[98] = "K<Jh\u0019eD?\u000bS\u039e\n\u001b:\n?Af\u0018o\u000fn~";
        objectArray[99] = "h\u0003!\u0011\u0012\rp@~\u0006tTxN$\r\u0018f(\u000bxQL1(\n>\u0006K]+_;WtLq\u000f5\u001b\u0017]+\f>j\u000f\r~L}T\u000bPd2?V\u001fO,\f;\u000b\u00051n\u000e/\u0014M\u000fjS5jISv\r%\u0015DOqYD[E\f(\r!V\u0018Uh2";
        objectArray[100] = "\t\u0010\ta_\f\u0006\u0013HZ\u0396cYLPeY\u001cTPW1";
        objectArray[101] = "N_B{\u0007\u0011ET\u0006s{g{a5D0nkw>M,taw3E7d'MDi\u0005\u0010\u0019I\u0019s";
        objectArray[102] = "||NS\n\t\"uV_h\u001d\"`@T?Nz1\u0014\u0003hI mV\u0003\rH|m@";
        objectArray[103] = "}qMO3w/eOSW}rr]k:|xfKZ:\u0007q{HWm|ueR\\Wmq+]_&j|yS1";
        objectArray[104] = "J\u0017z\u000fwnIB\u007f^Hg\u001aS`\u0004$UN\u0010:SHx\u0017\u0010i_-?NA>c3>\u001cQ9]7c\u0006/dS:~GPl\u00182:w";
        objectArray[105] = "^iV\u0016v\u000fQj\u0017-\u0506`\u000eo\u0016A.\f\r:\u0013\u0010";
        objectArray[106] = "O\u0003k%C\u0006@\u0000*\u001e\u0207i\u001cA#}]S\u0019] ~$\f[]kqY\rIL/\u001eA\u0010B\u0007>c@\u0002SCQx\u0014QRS0x_\u0015\u0012=";
        objectArray[107] = "7?:;\b\u00137i'9a\u000e~(.#\u001ac=6'5Z\u0006<j'#a^e6x&\u001eSy1,G";
        objectArray[108] = "\u0007?\u001d.f-\u000ft\u0015jV5\r\u000fU16 XjTm66ck_ *b\u001cc\u0014(nR";
        objectArray[109] = "\u001e\u0017};\u0019\u0000\u0006T\",\u007fY\u000eZx'\u0013k^\u001f${D<^\u001eb,@P]Kg}\u007f\f\t[d)\u000f\f_Ff@\u0004\u0000\bX!~\u0000]\u0012&c|\u0014BZ\u0018g!\u000e<\u0018\u001as>F\u0002\u001cGi@B^\u0000\u0019y?OB\u0007M\u0018qN\u0001^\u0019}|\u0013X\u001e&";
        objectArray[110] = "\u000fXIe\u0004M\u001eZCb9\u0010\u001c#\u0014o[E\u0007\u001eN{_K";
        Object[] objectArray2 = objectArray;
        objectArray[111] = "\u001d\u0018dI4k\u0000\u0018p]Fn\u0007\f`N+\u0005\u0014\u0001q]<8\u0018\u00039CFe\u0004\fr@(x\u0004\u0018f2";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FontRendererImpl2.e(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                FontRendererImpl2.g[n] = clazz = Class.forName(h[n]);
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
        Field field = FontRendererImpl2.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FontRendererImpl2.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = FontRendererImpl2.e(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = FontRendererImpl2.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FontRendererImpl2.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FontRendererImpl2.c(clazz3, string2, clazz2)) != null) {
                    FontRendererImpl2.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FontRendererImpl2.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FontRendererImpl2.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FontRendererImpl2.f(260950708157097L, 0L);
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
        Method method = FontRendererImpl2.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FontRendererImpl2.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = FontRendererImpl2.e(l, l2);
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
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = FontRendererImpl2.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FontRendererImpl2.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FontRendererImpl2.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        FontRendererImpl2.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FontRendererImpl2.f(260950708157097L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FontRendererImpl2.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FontRendererImpl2.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FontRendererImpl2.f(260950708157097L, 0L);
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
            if (c == 'I' || c == 'X' || c == '\u00e3' || c == 'n') {
                field = FontRendererImpl2.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FontRendererImpl2.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = FontRendererImpl2.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/FontRendererImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FontRendererImpl2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FontRendererImpl2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


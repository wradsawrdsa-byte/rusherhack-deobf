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
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0501<org.rusherhack.core.setting.NumberSetting<?>>, not org.rusherhack.client.impl.RusherhackImpl41 - discarding signature.
 */
public final class RusherhackImpl16
extends RusherhackImpl41 {
    private boolean U;
    private double invoke55;
    private boolean decode2;
    private final Animation field437;
    private String field567;
    private static final long j = RusherhackImpl47.a(2455530440180597639L, -6100848837632097136L, MethodHandles.lookup().lookupClass()).a(55372856092056L);
    private static final String l;
    private static final long[] m;
    private static final Integer[] q;
    private static final Map r;
    private static final long z;
    private static final Object[] R;
    private static final String[] S;

    @Override
    public String string124() {
        RusherhackImpl16 c_5228D6;
        block5: {
            block6: {
                long l = j ^ 0x2585117408DCL;
                boolean bl = ResizeableWindow$2.invoke86();
                try {
                    try {
                        c_5228D6 = this;
                        if (!bl) break block5;
                        if (c_5228D6.decode2) {
                        }
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw RusherhackImpl16.a(numberFormatException);
                    }
                    return this.field567 + "_";
                }
                catch (NumberFormatException numberFormatException) {
                    throw RusherhackImpl16.a(numberFormatException);
                }
            }
            c_5228D6 = this;
        }
        return ((NumberSetting)c_5228D6.field144).getDisplayName();
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean charTyped(char var1_2) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Override
    public boolean keyTyped(int var1_2, int var2_4, int var3_5) {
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

    public RusherhackImpl16(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, NumberSetting<?> c_A80DA6) {
        long l = j ^ 0x1F60AF11B0A4L;
        RusherhackImpl16 c_5228D6 = c_A80DA62;
        RusherhackImpl41<Object> c_A80DA62 = c_A80DA6;
        RusherhackImpl41<Object> c_A80DA63 = c_A80DA6 = c_5228D6;
        RusherhackImpl41<Object> c_A80DA64 = c_A80DA6;
        c_A80DA6(panelBase, c_007646, c_A80DA62);
        ((RusherhackImpl16)c_A80DA64).U = 2 & 5;
        ((RusherhackImpl16)c_A80DA64).invoke55 = 0.0;
        ((RusherhackImpl16)c_A80DA63).decode2 = 3 & 4;
        RusherhackImpl41<Object> c_A80DA65 = c_A80DA6;
        ((RusherhackImpl16)c_A80DA63).field437 = new Animation(Easing.SINE_PULSE, z);
        ((RusherhackImpl16)c_A80DA63).field567 = "";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        RusherhackImpl16 c_5228D6;
        int n2;
        block24: {
            boolean bl2;
            block20: {
                block21: {
                    int n3;
                    block22: {
                        long l = j ^ 0xBB4AE314E8EL;
                        bl2 = ResizeableWindow$2.invoke19();
                        n2 = n;
                        c_5228D6 = this;
                        try {
                            try {
                                try {
                                    bl = c_5228D6.field339(d, d2);
                                    if (bl2) break block20;
                                    if (!bl) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw RusherhackImpl16.a(numberFormatException);
                                }
                                n3 = n2;
                                if (bl2) break block22;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw RusherhackImpl16.a(numberFormatException);
                            }
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw RusherhackImpl16.a(numberFormatException);
                        }
                        switch (n3) {
                            case 0: {
                                int n4;
                                block18: while (true) {
                                    n4 = 0;
                                    do {
                                        if (n4 != 0) continue block18;
                                        n4 = 3 >> 1;
                                    } while (bl2);
                                    break;
                                }
                                c_5228D6.U = n4;
                                return (3 & 5) != 0;
                            }
                            case 2: {
                                c_5228D6.decode2 = 5 >> 2;
                                c_5228D6.field567 = ((Number)((NumberSetting)c_5228D6.field144).getValue()).toString();
                                return 3 >> 1;
                            }
                        }
                        n3 = c_5228D6.decode2 ? 1 : 0;
                    }
                    try {
                        try {
                            if (bl2) return n3 != 0;
                            if (n3 == 0) return 1 != 0;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw RusherhackImpl16.a(numberFormatException);
                        }
                        c_5228D6.decode2 = 3 ^ 3;
                        c_5228D6.field74();
                        return 1 != 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw RusherhackImpl16.a(numberFormatException);
                    }
                }
                bl = c_5228D6.decode2;
            }
            try {
                try {
                    if (bl2) return bl;
                    if (!bl) break block24;
                }
                catch (NumberFormatException numberFormatException) {
                    throw RusherhackImpl16.a(numberFormatException);
                }
                c_5228D6.decode2 = 2 & 5;
                c_5228D6.field74();
            }
            catch (NumberFormatException numberFormatException) {
                throw RusherhackImpl16.a(numberFormatException);
            }
        }
        bl = super.mouseClicked(d, d2, n2);
        return bl;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        block10: {
            RusherhackImpl16 c_5228D6;
            int n2;
            block12: {
                RusherhackImpl16 c_5228D62;
                block11: {
                    long l = j ^ 0x3C914B7A6FAL;
                    boolean bl = ResizeableWindow$2.invoke86();
                    n2 = n;
                    c_5228D62 = this;
                    try {
                        try {
                            try {
                                try {
                                    if (!bl) break block10;
                                    if (n2 != 0) break block11;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw RusherhackImpl16.a(numberFormatException);
                                }
                                c_5228D6 = c_5228D62;
                                if (bl) {
                                }
                                break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw RusherhackImpl16.a(numberFormatException);
                            }
                            if (c_5228D6.U) {
                            }
                            break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw RusherhackImpl16.a(numberFormatException);
                        }
                        c_5228D62.U = 2 & 5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw RusherhackImpl16.a(numberFormatException);
                    }
                }
                c_5228D6 = c_5228D62;
            }
            super.mouseReleased(d, d2, n2);
        }
    }

    @Override
    public boolean field481() {
        return (3 ^ 3) != 0;
    }

    @Override
    public String string103() {
        RusherhackImpl16 c_5228D6;
        block4: {
            block5: {
                long l = j ^ 0x572CFEC1CA31L;
                boolean bl = ResizeableWindow$2.invoke19();
                try {
                    try {
                        c_5228D6 = this;
                        if (bl) break block4;
                        if (!c_5228D6.decode2) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw RusherhackImpl16.a(numberFormatException);
                    }
                    return "";
                }
                catch (NumberFormatException numberFormatException) {
                    throw RusherhackImpl16.a(numberFormatException);
                }
            }
            c_5228D6 = this;
        }
        return ((NumberSetting)c_5228D6.field144).getDisplayValue();
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        block12: {
            boolean bl;
            long l;
            block14: {
                block13: {
                    RusherhackImpl16 c_5228D6;
                    CallSite callSite;
                    block10: {
                        RusherhackImpl16 c_5228D62;
                        block11: {
                            CallSite callSite2;
                            Object object;
                            Object object2;
                            CallSite callSite3;
                            CallSite callSite4;
                            CallSite callSite5;
                            CallSite callSite8;
                            block8: {
                                block9: {
                                    l = j ^ 0x32D018A33EBCL;
                                    c_5228D62 = callSite8;
                                    CallSite callSite6 = RusherhackImpl16.l("u", (long)-6242596291972094629L, (long)l);
                                    RusherhackImpl16 c_5228D63 = c_5228D62;
                                    callSite5 = RusherhackImpl16.l("r", (Object)RusherhackImpl16.l("r", (Object)c_5228D63, (long)-6250892289772608501L, (long)l), (long)-6242309840842091663L, (long)l);
                                    RusherhackImpl16.l("r", (Object)RusherhackImpl16.l("r", (Object)c_5228D63, (long)-6250892289772608501L, (long)l), (long)-6242493824882062594L, (long)l);
                                    CallSite callSite7 = RusherhackImpl16.l("r", (Object)c_5228D63, (double)d, (double)d2, (long)-6242654207508650836L, (long)l);
                                    RusherhackImpl16.l("\u00d2", (Object)c_5228D63, (int)callSite7, (long)-6243028048522477658L, (long)l);
                                    callSite4 = callSite7;
                                    callSite8 = RusherhackImpl16.l("r", (Object)((NumberSetting)((Object)RusherhackImpl16.l("U", (Object)c_5228D62, (long)-6250464059157796547L, (long)l))), (long)-6243162969044804277L, (long)l);
                                    callSite = callSite6;
                                    callSite3 = RusherhackImpl16.l("r", (Object)((NumberSetting)((Object)RusherhackImpl16.l("U", (Object)c_5228D62, (long)-6250464059157796547L, (long)l))), (long)-6248931816214858839L, (long)l);
                                    try {
                                        object2 = c_5228D62;
                                        if (callSite == false) break block8;
                                        if (RusherhackImpl16.l("U", (Object)object2, (long)-6242694263402337713L, (long)l) == false) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw RusherhackImpl16.l("u", (Object)numberFormatException, (long)-6244019652815523107L, (long)l);
                                    }
                                    object = (d - RusherhackImpl16.l("r", (Object)c_5228D62, (long)-6242097674722970404L, (long)l)) / RusherhackImpl16.l("r", (Object)c_5228D62, (long)-6248823060338352224L, (long)l);
                                    callSite2 = RusherhackImpl16.l("r", (Object)callSite8, (long)-6242221275825444656L, (long)l) + (RusherhackImpl16.l("r", (Object)callSite3, (long)-6242221275825444656L, (long)l) - RusherhackImpl16.l("r", (Object)callSite8, (long)-6242221275825444656L, (long)l)) * object;
                                    callSite2 = RusherhackImpl16.l("u", (double)callSite2, (int)2, (long)-6243899893252903459L, (long)l);
                                    callSite2 = RusherhackImpl16.l("u", (double)callSite2, (double)RusherhackImpl16.l("r", (Object)callSite8, (long)-6242221275825444656L, (long)l), (double)RusherhackImpl16.l("r", (Object)callSite3, (long)-6242221275825444656L, (long)l), (long)-6242924948818762792L, (long)l);
                                    boolean bl2 = 2 ^ 3;
                                    RusherhackImpl16.l("r", (Object)((NumberSetting)((Object)RusherhackImpl16.l("U", (Object)c_5228D62, (long)-6250464059157796547L, (long)l))), (double)callSite2, (boolean)bl2, (boolean)bl2, (long)-6244197992520927961L, (long)l);
                                }
                                RusherhackImpl16.l("r", (Object)callSite5, (double)0.0, (double)0.0, (double)RusherhackImpl16.l("r", (Object)c_5228D62, (long)-6248823060338352224L, (long)l), (double)RusherhackImpl16.l("r", (Object)c_5228D62, (3 & 4) != 0, (long)-6250207130051200603L, (long)l), (int)RusherhackImpl16.l("r", (Object)RusherhackImpl16.l("j", (long)-6242796594223607361L, (long)l), (long)-6250802431341693098L, (long)l), (long)-6242017983528733649L, (long)l);
                                object2 = RusherhackImpl16.l("r", (Object)((NumberSetting)((Object)RusherhackImpl16.l("U", (Object)c_5228D62, (long)-6250464059157796547L, (long)l))), (long)-6243629699227703829L, (long)l);
                            }
                            object = (RusherhackImpl16.l("r", (Object)((Number)object2), (long)-6242221275825444656L, (long)l) - RusherhackImpl16.l("r", (Object)callSite8, (long)-6242221275825444656L, (long)l)) / (RusherhackImpl16.l("r", (Object)callSite3, (long)-6242221275825444656L, (long)l) - RusherhackImpl16.l("r", (Object)callSite8, (long)-6242221275825444656L, (long)l));
                            RusherhackImpl16 c_5228D6 = c_5228D62;
                            c_5228D6 = c_5228D6;
                            RusherhackImpl16.l("\u00d2", (Object)c_5228D64, (double)((float)RusherhackImpl16.l("u", (double)object, (double)RusherhackImpl16.l("U", (Object)c_5228D62, (long)-6242385125158165616L, (long)l), (double)0.2, (long)-6243582293022255540L, (long)l)), (long)-6242385125158165616L, (long)l);
                            callSite2 = RusherhackImpl16.l("u", (double)(RusherhackImpl16.l("r", (Object)c_5228D64, (long)-6248823060338352224L, (long)l) * RusherhackImpl16.l("U", (Object)c_5228D62, (long)-6242385125158165616L, (long)l)), (double)0.0, (double)RusherhackImpl16.l("r", (Object)c_5228D62, (long)-6248823060338352224L, (long)l), (long)-6242924948818762792L, (long)l);
                            try {
                                RusherhackImpl16.l("r", (Object)callSite5, (double)0.0, (double)0.0, (double)RusherhackImpl16.l("u", (double)callSite2, (double)0.1, (long)-6243690679975643487L, (long)l), (double)RusherhackImpl16.l("r", (Object)c_5228D62, (3 & 4) != 0, (long)-6250207130051200603L, (long)l), (int)callSite4, (long)-6242017983528733649L, (long)l);
                                if (callSite == false) break block10;
                                if (RusherhackImpl16.l("r", (Object)RusherhackImpl16.l("U", (Object)c_5228D6, (long)-6250428433068733468L, (long)l), (long)-6243863621427203063L, (long)l) == false) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw RusherhackImpl16.l("u", (Object)numberFormatException, (long)-6244019652815523107L, (long)l);
                            }
                            object = RusherhackImpl16.l("r", (Object)RusherhackImpl16.l("U", (Object)c_5228D62, (long)-6250428433068733468L, (long)l), (long)-6250783199447698531L, (long)l);
                            RusherhackImpl16.l("r", (Object)callSite5, (double)0.0, (double)0.0, (double)RusherhackImpl16.l("r", (Object)c_5228D62, (long)-6248823060338352224L, (long)l), (double)RusherhackImpl16.l("r", (Object)c_5228D62, (3 ^ 3) != 0, (long)-6250207130051200603L, (long)l), (int)RusherhackImpl16.l("r", (Object)RusherhackImpl16.l("u", (Object)RusherhackImpl16.l("j", (long)-6250676533910724821L, (long)l), (int)((int)RusherhackImpl16.l("u", (double)(255.0 * object), (double)100.0, (long)-6249874042946467871L, (long)l)), (long)-6249192656868190936L, (long)l), (long)-6250802431341693098L, (long)l), (long)-6242017983528733649L, (long)l);
                        }
                        c_5228D6 = c_5228D62;
                    }
                    try {
                        try {
                            super.render(renderContext, d, d2);
                            if (RusherhackImpl16.l("u", (long)-6242153392794158845L, (long)l) != false) break block12;
                            if (callSite == false) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw RusherhackImpl16.l("u", (Object)numberFormatException, (long)-6244019652815523107L, (long)l);
                        }
                        bl = false;
                        break block14;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw RusherhackImpl16.l("u", (Object)numberFormatException, (long)-6244019652815523107L, (long)l);
                    }
                }
                bl = true;
            }
            RusherhackImpl16.l("u", (boolean)bl, (long)-6250344909718303792L, (long)l);
        }
    }

    private void field74() {
        long l = j ^ 0x1534F61B9502L;
        RusherhackImpl16 c_5228D6 = this;
        try {
            ((NumberSetting)c_5228D6.field144).setValue(Double.parseDouble(c_5228D6.field567));
            return;
        }
        catch (NumberFormatException numberFormatException) {
            Object[] objectArray = new Object[2];
            objectArray[5 >> 3] = c_5228D6.field567;
            objectArray[3 >> 1] = numberFormatException;
            RusherhackImpl16.l("r", (Object)RusherhackImpl49.field591, (Object)InputBuilder.$(RusherhackImpl16.l), (Object)objectArray, (long)216053471996614045L, (long)l);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        R = new Object[85];
        S = new String[85];
        RusherhackImpl16.j();
        long l = j ^ 0x192E687C58E8L;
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
        byte[] byArray3 = cipher.doFinal("?k\u0084+8!\u00b5i\u00c0\u00f9\u00af\u00a23\u00e2+xo\u00be~\\q\u00e3\u00ca\u0010\u00d1|\u00d29\u0010\u00f0AO".getBytes("ISO-8859-1"));
        RusherhackImpl16.l = RusherhackImpl16.b(byArray3).intern();
        r = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "X\u00e5\u00d3\u00ff\u00f8\u00d8\u00af\fZ\u0087\u00b7\u00beE\u001b\u00fc/";
        int n2 = "X\u00e5\u00d3\u00ff\u00f8\u00d8\u00af\fZ\u0087\u00b7\u00beE\u001b\u00fc/".length();
        int n3 = 0;
        do {
            byte[] byArray6 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n3 < n2);
        m = lArray;
        q = new Integer[2];
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray8 = new byte[8];
        byte[] byArray9 = byArray8;
        byArray8[0] = (byte)(l >>> 56);
        int n5 = 1;
        while (true) {
            if (n5 >= 8) {
                cipher3.init(2, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray9)), new IvParameterSpec(new byte[8]));
                long l3 = -694578503408961195L;
                byte[] byArray10 = cipher3.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                z = ((long)byArray10[0] & 0xFFL) << 56 | ((long)byArray10[1] & 0xFFL) << 48 | ((long)byArray10[2] & 0xFFL) << 40 | ((long)byArray10[3] & 0xFFL) << 32 | ((long)byArray10[4] & 0xFFL) << 24 | ((long)byArray10[5] & 0xFFL) << 16 | ((long)byArray10[6] & 0xFFL) << 8 | (long)byArray10[7] & 0xFFL;
                break;
            }
            byArray9 = byArray9;
            byArray9[n5] = (byte)(l << n5 * 8 >>> 56);
            ++n5;
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static String b(byte[] byArray) {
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

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x12;
        if (q[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = m[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])r.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    r.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl16", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherhackImpl16.q[n2] = n3;
        }
        return q[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherhackImpl16.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (S[n3] != null) {
            return n3;
        }
        Object object = R[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 25;
            case 1 -> 7;
            case 2 -> 38;
            case 3 -> 34;
            case 4 -> 62;
            case 5 -> 63;
            case 6 -> 30;
            case 7 -> 56;
            case 8 -> 1;
            case 9 -> 40;
            case 10 -> 54;
            case 11 -> 47;
            case 12 -> 0;
            case 13 -> 35;
            case 14 -> 48;
            case 15 -> 4;
            case 16 -> 6;
            case 17 -> 42;
            case 18 -> 49;
            case 19 -> 24;
            case 20 -> 22;
            case 21 -> 46;
            case 22 -> 13;
            case 23 -> 3;
            case 24 -> 29;
            case 25 -> 58;
            case 26 -> 16;
            case 27 -> 61;
            case 28 -> 23;
            case 29 -> 60;
            case 30 -> 5;
            case 31 -> 26;
            case 32 -> 32;
            case 33 -> 36;
            case 34 -> 14;
            case 35 -> 53;
            case 36 -> 50;
            case 37 -> 12;
            case 38 -> 8;
            case 39 -> 9;
            case 40 -> 51;
            case 41 -> 41;
            case 42 -> 43;
            case 43 -> 39;
            case 44 -> 20;
            case 45 -> 18;
            case 46 -> 37;
            case 47 -> 52;
            case 48 -> 45;
            case 49 -> 19;
            case 50 -> 28;
            case 51 -> 17;
            case 52 -> 27;
            case 53 -> 10;
            case 54 -> 11;
            case 55 -> 31;
            case 56 -> 2;
            case 57 -> 44;
            case 58 -> 55;
            case 59 -> 33;
            case 60 -> 15;
            case 61 -> 21;
            case 62 -> 57;
            default -> 59;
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
        RusherhackImpl16.S[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = R;
        R[0] = "_GQg,6C]S;6\"S^\u0018*2*U[Bg7.@Y\u0018\u026a";
        objectArray[1] = Boolean.TYPE;
        RusherhackImpl16.S[1] = "java/lang/Boolean";
        objectArray[2] = "a'2\u000e$\"}=0R>6m>{C9%k{&E\"#g;2\u000e\u0018\"c70R\u00052z!<N1";
        objectArray[3] = "S\u0017Emu(X\u0018T\"\u00151T\u0014V~";
        objectArray[4] = "_8 }3-C\"\"!)9S!i0.*Ud2'(4Cd\n250e>.?2";
        objectArray[5] = Double.TYPE;
        RusherhackImpl16.S[5] = "java/lang/Double";
        objectArray[6] = "\u0004>WS\u0019\u0011\u0018$U\u000f\u0003\u0005\b'\u001e\u001e\u0007\r\u000e\"DS\u0002\t\u001b \u001e'";
        objectArray[7] = Integer.TYPE;
        RusherhackImpl16.S[7] = "java/lang/Integer";
        objectArray[8] = "\u001ew^y\u000f)\u0002m\\%\u0015=\u0012n\u00174\u00115\u0014kMy\u00141\u0001i\u0017\u0275";
        objectArray[9] = "\rqZS\u0000y\u0011kX\u000f\u001am\u0001h\u0013\u001e\u001d~\u0007-N\u0018\u0006x\u000bmZS!i\u0016wT\u0013\u0015";
        objectArray[10] = "|bab1Nwmp-P@|ftw";
        objectArray[11] = "/\n;W\b'$\u0005*\u0018k*1\u0003";
        objectArray[12] = "r\u001aX~\u0012`n\u0000Z\"\bt~\u0003\u00113\u000fgxF^>\tx|\u001cV?\u000e;\\\u0006V=\u0001at\u0007Q";
        objectArray[13] = Void.TYPE;
        RusherhackImpl16.S[13] = "java/lang/Void";
        objectArray[14] = "\u0003~\u0000<d\u0014\u001fd\u0002`~\u0000\u000fgIqz\b\tb\u0013<\u007f\f\u001c`I\u00d5";
        objectArray[15] = "{D`JD+g^b\u0016^?w])\u0007Z7qXsJ_3dZ)\u0139";
        objectArray[16] = "`4R6\u000e[}!\n\u0014OVe'";
        objectArray[17] = "-n[\u001e\u0018m&aJQdt){D\u0012SD?lH\u000fBh(a";
        objectArray[18] = "e<5'|`y&7{fti%|jb|o &'gxz\"|\u0508";
        objectArray[19] = "\tP\nk]\u0001\u0015J\b7G\u0015\u0005IC&C\u001d\u0003L\u0019kN\u0004\u000f\f\u0018,\u0001\u0004\u0007L\b)\u0001$\u0007L\b)f\u0000\u0003O/$\\\u0011";
        objectArray[20] = "/5\u0013\u0016$Q3/\u0011J>E#,Z[:M%)\u0000\u00167T)i\u0001QxT!)\u0011Txt!)\u0011T\u0014E3\"";
        objectArray[21] = "\tJ\u001e\u000eX\u001e\u0015P\u001cRB\n\u0005SWCF\u0002\u0003V\r\u000eK\u001b\u000f\u0016\u000bED\u000f\u0003JWix\u000e\b\\\u001cRO\u0019T|";
        objectArray[22] = "!duMi/=~w\u0011s;-}<\u0000w3+xfMz*'8`\u0006u>+d<\u0005t4:8[%t4:Dw\r\u007f?<s`";
        objectArray[23] = "\u0002N_43!\u001eT]h)5\u000eW\u0016y.&\b\u0012Mn(8\u001e\u0012{u-;\u001fiLs-'";
        objectArray[24] = "\u001ccQV#R\u0017l@\u0019^J\u0004kIP";
        objectArray[25] = "Y\u001a[ L\u001eR\u0015Jo!\u001aR\tL\"\u0016\u0017A";
        objectArray[26] = Character.TYPE;
        RusherhackImpl16.S[26] = "java/lang/Character";
        objectArray[27] = "\ry8NWL\u0011c:\u0012MX\u0001`q\u0003JK\u0007%3\u000fB^\u000be8Nlu\rl";
        objectArray[28] = "\u0003>6R+Vv\u001e=]:\u0019\u0017\u00106V>Cc";
        objectArray[29] = "N,\u0010}nrR6\u0012!tfB5Y0pnD0\u0003}}wHp\u0002'ukRp>=lrU\u001c\u0002:pcD,";
        objectArray[30] = "{\u0001c}\u0016Cg\u001ba!\fWw\u0018*0\b_q\u001dp}\u043b";
        objectArray[31] = "\u000bw\u0005e6D\u0017m\u00079,P\u0007nL(+C\u0001+\u000e$#V\rk\u0005e\b^\u0003b\u00079";
        objectArray[32] = "\u0000\u0011m%}\u001f\u000b\u001e|j\u0017\u001c\u001f\u0012w!";
        objectArray[33] = "\u000fP5`\t \u0013J7<\u00134\u0003I|-\u0014'\u0005\f3 \u00128\u0001V;!\u0015{%C!'\u00152";
        objectArray[34] = "'Za1\"Gp\u0001o9I\u0016s@E6/\u0018{AeWs\u0003{Gb(p\u0003%N\u0000";
        objectArray[35] = "\u0006\u0015M-ki\u0003\u0007R;\u0004s\u001d+S3enf\u0006^3{#\\\u0002Q,|\u0012\u001e^Q<4w_\\L\\";
        objectArray[36] = "\b\u000eYD*\u0015SI\\IG\u0019T\tS\u000e?\u001fV\u001cB\u0019GCJ\u001e\u0004\u0016%\u0015X\u001cSt|\u0000YO\\\u0016*\u0012[\u0018>O?\u0013\b\u0017\\\u0019-\u0011_u\u0005\f,BP\u0017S\u001e.\u00152";
        objectArray[37] = "\u0001\u0016J\u0010t\u0012N\u0012\u0006A\u000bER\u0000i\u0019oWR|\t\u0002sGT\u0003LHiS?";
        objectArray[38] = "]DSN\u001c<A\u0013T\u000e,\\z;w)tZ\u007f&w~J>RM\nEViU\r";
        objectArray[39] = "\u001es(jQX\u001f*~)-N\u0003&ldWT\u0018#\u0017%GL\u0007-z\"KV\u0000L*rTL\u001f!-~NK~,('_I\u0013-qq\u001c5";
        objectArray[40] = "\u001e;Sv|\u0013\\&Ia\u0003BU\u000f]orBH89~:@Ng\\?8].";
        objectArray[41] = "h8\rp\u0014\u00133\u007f\b}y\u00045>\f,yE*(P\"\u001b\u00138*\u0007@D\u0014+:\u000b-C\u00181=j{\u0001\u0015h!\b-\u0013\u0017?C";
        objectArray[42] = "4Iq\u001aoXo\u000et\u0017\u0002OiOpF\u0002\u000evY,H`Xd[{*9Me\btHo_g_\u0016\u0011z^4PtGh\\c2";
        objectArray[43] = "2\u001aL-A]eAB%*\u0018f\u0000s\"N\u001ef|\u00163AYi\u001e@!C\u000e\u000bMA'C^;LU.Jc";
        objectArray[44] = "r\u0007ZUv>%\\T]\u001do&\u001dwRfx/\bJmtd6\f;S\"?9\u001dVR{iza";
        objectArray[45] = "b+fiVG5pha=\u000261YfY\u00046M<wVC9/jeT\u0014[5>l]I>t<q=\u0001b.g?X@`3\u0007>Q\u00152p7?E\u001c;M";
        objectArray[46] = "\u001d\u001c\u00009M\u0019NH\fw+\u001btH\u001fb\u0013\u0000\u0016\u0019MaEr\u001fL\u0015?Y\u0010N\u001e\u0016i+";
        objectArray[47] = "6Id\u0012QQtT~\u0005.\u0019bL\u007fb\u001e\rlUqR\\\u0010vB\u000e";
        objectArray[48] = "\u001f0Ut\u0015\"P4\u0019%j\u03c1!\"\u0011w\n*Dc\u0013jj";
        objectArray[49] = "Ld]8?\"Od\u00031]1\u0011cR'0\u0003\u001fzE.]f\u000eu\u0002!?0\u001cwUC";
        objectArray[50] = "\u0011\"7\u000b@\u001b\u000ft*\u00109\u0017\u0005w)8T\u0010\u0003w0\r]\u0016\u007f%.\t\u0003\u0019\u001ds<\u000bT{Df=X[\u0019\u0012t?\u000f9@\u0007ul\u0000[\u0016\u0015w;b\u0002\u0003\u0014$4\u0000T\u0011\u0016sV_S\u0002\u0006\u007f;X_\u0018\u0001\u001eg\u000eU\u0012B.f\u001a\\\u001b\u007f";
        objectArray[51] = "\u0004\u000fK!?\f]HL{\u0007\u01cdmITp=\t\u000f\u001fFrjk";
        objectArray[52] = "1}EIf\b0$\u0013\n\u001a\u0001<$\u0015Gzel(\u0003B{\bk$\u0019E\u001a";
        objectArray[53] = "t5L\u0003Hf}=D\u0000'ru;2\u001eAaB*\u001a\u0015Jgu=|\u0017Z\"&6C\t]\" G";
        objectArray[54] = "qrbI,\nxzjJC\u001ep|\b^%\u001dpz?IC\u001f!a;J#\u0001w| 3";
        objectArray[55] = "O/\u001f\u0006\u001aA\u001c{\u0013H|\u027f&+\u0017SFHD}\u0005Q\u0011";
        objectArray[56] = ":*3@\u0011vi~?\u000ew@Smz\u001d\u0017-6,x\u0000";
        objectArray[57] = "\u0016F(]T0O\u0001/\u0007l\u015b\u007fQ)\u0017\u0005l\u0006@5\u001b\u0014";
        objectArray[58] = "p\u0010Y\u0004\u0005\u0016/G[k\u0465ij@B\u000bI\f+B_k";
        objectArray[59] = "}VTWe\u0007{S\u000bQ\u0018\u057bA\u0006\u001dS\"\u001e#P\u000fQu|zE\u000e\u0002z\u001e,W\fU\u0018A+D\u001cYuF'^\u001b8";
        objectArray[60] = "\u0004(\u0003Bpg\u0000-\u0002F\u0002\u01d59o\u0019]{;Th\u0015G|";
        objectArray[61] = "x\b1FI\u000e!O6\u001cq\u0316\u0011N.\u0017K\u000bs\u0018<\u0015\u001ci*\r=F\u0013\u000b|\u001f?\u0011q\u0011(\u00166L\u0014P*\u000bV";
        objectArray[62] = "dk6-@I&v,:?\u00039| 4E\u0005T707O\u0006du--Xy";
        objectArray[63] = "\u0010[2\u001fndK\u001c7\u0012\u0003bNI0W\u00032RKoMad@I8/8qA\u001a7MncCMU\u0014{b\u0010B7Bi`G nWh3HB8Ejd*";
        objectArray[64] = " | $\u0002[s(,jd\u04cfI#o%\u0016L$\"6sU";
        objectArray[65] = "*jbAv\u00018 l\u0015\u001cBIp=\u0017n\u0012$qdA-n)/=Z`\u0003(vk\u0019\u001c";
        objectArray[66] = "G\u001c8c\b9\u001c\u001a{21c\u001eUC6ImMG!`[o\u001a%xuZ<\u0015G.gXkw\u001e;f\u000bd\u0015H)d\\\u0006";
        objectArray[67] = "{Ze\u0000\u001d?q\u0001#Yp\u0573\u001f\u0004=\f\tcv[ \u001eN";
        objectArray[68] = "o~,\u0004{:0).k\u012bEu.7\u000b7 4,*k6)a~i[7=hwT";
        objectArray[69] = "\u007f0/qE~,d#?#\u0405\u0016?3%Sj&}.?D";
        objectArray[70] = "\u000eD\u000eb?\u000bW\u0003\t8\u0007\u0003\nE)5f\u0003\u0007Ei >\u000f\u0007\t\fa<\u0012g\u0002\u00113=\u000e\u0005T\u00031jl";
        objectArray[71] = "(Af*\u0012\u0005{\u0015jdt\u0172AOzx\u001dSqNnq\u0014n";
        objectArray[72] = "F|\u001f\u0012\r\u000e\u0019+\u001d}\u0149q\\,\u0004\u001dA\u0014\u001d.\u0019}";
        objectArray[73] = "\u0000b@*l\u001a\u0011~L;W9'H0)1\u0013\u0003?I8-\u001f\u0012";
        objectArray[74] = "M@\u001dj\u0001\u001dFM\u001f'\u007f\u01e5&\u001cK*\u001f\u0012\u001eSOfN";
        objectArray[75] = "})02{&#95/\u0015:f.k5\u00157#k~3x6z==Ovml/7tl)s>\f~y;ui<\u007fm2|T";
        objectArray[76] = "XN\u000f\u0007\u0006V_\u000b^NzWY\fiW\u001cUPp]LJB[\u000bTDBA4";
        objectArray[77] = "z9\u0014d3M5=X5L\u001a)/%e7\r :\u0018B%\u0010)S\t;s\u00078>\bb%DD";
        objectArray[78] = "R`N\u000fg\u0011\u0010}T\u0018\u0018N\u000fp$D`JXnF\u0012rH\u000f\f";
        objectArray[79] = "A\u0006\u001fx\u0013\u0018P\u001a\u0013i(\u000eF\u001c5^ba\u0016\n\u0016hI\f\u0011\u0006\fo(";
        objectArray[80] = "g\u0000K^e}0[EV\u000e,3\u001aoQ~\";\u001bO849;\u001dHG79e\u0014*";
        objectArray[81] = "]@t%&Y\u000e\u0014xk@\u01744\u0007=x \u0002QF?e";
        objectArray[82] = "s\u001263'J,\u0006q0\\\t\u007f\u0011r3\u0010\u0016k\u0001m3\\\u0011)T{\"1\u0010p\u00028^g\t}Qk<1\u001b\u007f\u0006\t";
        objectArray[83] = "\u001bFh\u0014p)B\u0001oNH!\u001fGPO$2\u0012;4V#t\u0010YbD!#r";
        Object[] objectArray2 = objectArray;
        objectArray[84] = "\u001b/_&J\f\u000fkH$2I\u000e}IbJ\\\u000eyIrC5\u001er_p\tL\u000fnSa2\b\u001emVx_\u000f\u0012wQ\u0019XS\u0004}\u0014`IO\bl/";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl16.G(l, l2);
            object = R[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl16.R[n] = clazz = Class.forName(S[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl16.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl16.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = RusherhackImpl16.G(l, l2);
        Object object = R[n];
        if (object instanceof String) {
            String string = S[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl16.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl16.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl16.q(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl16.R[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl16.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl16.R[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl16.H(710088946475462L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl16.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl16.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = RusherhackImpl16.G(l, l2);
        Object object = R[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = S[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl16.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl16.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl16.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl16.R[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl16.H(710088946475462L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl16.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl16.R[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl16.H(710088946475462L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'U' || c == '\u00d2' || c == 'j' || c == 'Z') {
                field = RusherhackImpl16.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl16.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'u' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl16.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite l(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl16.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl16.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


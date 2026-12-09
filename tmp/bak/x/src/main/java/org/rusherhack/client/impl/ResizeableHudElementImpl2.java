/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_151;
import net.minecraft.class_2480;
import net.minecraft.class_2960;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$165;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ResizeableHudElementImpl2
extends ResizeableHudElement {
    private final ColorSetting field321;
    private final EnumSetting<Rusherhack$165> method15;
    public static class_2960 field117;
    private static final long e;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] r;
    private static final Map s;
    private static final Object[] v;
    private static final String[] w;

    @Override
    public void renderContent(RenderContext renderContext, double d, double d2) {
        block48: {
            Object object;
            CallSite callSite;
            CallSite callSite2;
            CallSite callSite3;
            CallSite callSite4;
            ResizeableHudElementImpl2 c_62A89C;
            long l;
            block36: {
                CallSite callSite6;
                l = e ^ 0x385A5F845EB3L;
                c_62A89C = callSite6;
                RenderContext renderContext2 = renderContext;
                callSite4 = ResizeableHudElementImpl2.p("R", (Object)renderContext2, (long)-6376884218236623430L, (long)l);
                callSite3 = ResizeableHudElementImpl2.p("R", (Object)renderContext2, (long)-6368757566367613073L, (long)l);
                callSite2 = ResizeableHudElementImpl2.p("R", (Object)c_62A89C, (long)-6376941768279137245L, (long)l);
                CallSite callSite5 = ResizeableHudElementImpl2.p("\u00c8", (long)-6376228198952411567L, (long)l);
                int n = 5 >> 3;
                ResizeableHudElementImpl2.p("R", (Object)callSite4, (long)-6376494252095410528L, (long)l);
                ResizeableHudElementImpl2.p("R", (Object)callSite4, (float)0.0f, (float)0.0f, (long)-6376652741751717983L, (long)l);
                ResizeableHudElementImpl2.p("R", (Object)c_62A89C, (Object)renderContext, (float)0.0f, (float)0.0f, (int)ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("\u00f9", (Object)c_62A89C, (long)-6376165867118997058L, (long)l), (long)-6369165516673834859L, (long)l), (long)-6375445805786178540L, (long)l), (long)-6376792233088431064L, (long)l);
                int n2 = 3 >> 2;
                callSite = callSite5;
                int n3 = n2;
                while (true) {
                    block39: {
                        reference var11_16;
                        int n4;
                        block46: {
                            block47: {
                                int n5;
                                Object object2;
                                block45: {
                                    block43: {
                                        block44: {
                                            int n6;
                                            block42: {
                                                block40: {
                                                    block41: {
                                                        block37: {
                                                            block38: {
                                                                if (n3 >= 27) break;
                                                                callSite6 = ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("\u00f9", (Object)ResizeableHudElementImpl2.p("L", (long)-6374811215231509111L, (long)l), (long)-6375901723619336441L, (long)l), (long)-6376546516999614735L, (long)l), (int)(n2 + 9), (long)-6368710734075939101L, (long)l);
                                                                try {
                                                                    try {
                                                                        object = ResizeableHudElementImpl2.p("R", (Object)callSite6, (long)-6375106636717367558L, (long)l);
                                                                        if (callSite != null) break block36;
                                                                        if (callSite != null) break block37;
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_1512, (long)-6377059568650488055L, (long)l);
                                                                    }
                                                                    if (object == 0) break block38;
                                                                    break block39;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_1513, (long)-6377059568650488055L, (long)l);
                                                                }
                                                            }
                                                            object = ResizeableHudElementImpl2.p("R", (Object)((Object)((Rusherhack$165)((Object)ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("\u00f9", (Object)c_62A89C, (long)-6368949471401729409L, (long)l), (long)-6368922836257038670L, (long)l)))), (Object)ResizeableHudElementImpl2.p("L", (long)-6369038008510096642L, (long)l), (long)-6376304508558002634L, (long)l);
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite != null) break block40;
                                                                if (object == 0) break block41;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_1514, (long)-6377059568650488055L, (long)l);
                                                            }
                                                            object = 8;
                                                            n6 = n2;
                                                            break block42;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_1515, (long)-6377059568650488055L, (long)l);
                                                        }
                                                    }
                                                    object = 1;
                                                }
                                                n6 = n2;
                                            }
                                            n4 = object + n6 % 9 * 18;
                                            try {
                                                try {
                                                    object2 = ResizeableHudElementImpl2.p("R", (Object)((Object)((Rusherhack$165)((Object)ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("\u00f9", (Object)c_62A89C, (long)-6368949471401729409L, (long)l), (long)-6368922836257038670L, (long)l)))), (Object)ResizeableHudElementImpl2.p("L", (long)-6369038008510096642L, (long)l), (long)-6376304508558002634L, (long)l);
                                                    if (callSite != null) break block43;
                                                    if (object2 == false) break block44;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_1516, (long)-6377059568650488055L, (long)l);
                                                }
                                                object2 = 7;
                                                n5 = n2;
                                                break block45;
                                            }
                                            catch (class_151 class_1517) {
                                                throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_1517, (long)-6377059568650488055L, (long)l);
                                            }
                                        }
                                        object2 = 2;
                                    }
                                    n5 = n2;
                                }
                                var11_16 = object2 + n5 / 9 * 18;
                                try {
                                    try {
                                        n3 = n;
                                        ResizeableHudElementImpl2.p("R", (Object)callSite3, (Object)callSite6, (int)n4, (int)var11_16, (long)-6375303595751754282L, (long)l);
                                        if (callSite != null) break block46;
                                        if (n3 != 0) break block47;
                                    }
                                    catch (class_151 class_1518) {
                                        throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_1518, (long)-6377059568650488055L, (long)l);
                                    }
                                    ResizeableHudElementImpl2.p("R", (Object)callSite3, (Object)ResizeableHudElementImpl2.p("\u00f9", (Object)ResizeableHudElementImpl2.p("L", (long)-6374811215231509111L, (long)l), (long)-6375727300387037300L, (long)l), (Object)callSite6, (int)n4, (int)var11_16, (long)-6368600970917166874L, (long)l);
                                }
                                catch (class_151 class_1519) {
                                    throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_1519, (long)-6377059568650488055L, (long)l);
                                }
                            }
                            n3 = ResizeableHudElementImpl2.p("\u00c8", (Object)ResizeableHudElementImpl2.p("R", (Object)callSite6, (long)-6375632542773482508L, (long)l), (long)-6375149579830675151L, (long)l) instanceof class_2480;
                        }
                        try {
                            try {
                                if (callSite != null) continue;
                                if (n3 == 0) break block39;
                            }
                            catch (class_151 class_15110) {
                                throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_15110, (long)-6377059568650488055L, (long)l);
                            }
                            ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("L", (long)-6368279289208355958L, (long)l), (Object)callSite6, (Object)callSite3, (int)n4, (int)var11_16, (long)-6374956059024345540L, (long)l);
                        }
                        catch (class_151 class_15111) {
                            throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_15111, (long)-6377059568650488055L, (long)l);
                        }
                    }
                    n3 = ++n2;
                }
                object = n;
            }
            if (object != 0) {
                CallSite callSite7 = ResizeableHudElementImpl2.p("R", (Object)c_62A89C, (long)-6369112674493439912L, (long)l);
                ResizeableHudElementImpl2.p("R", (Object)callSite7, (Object)callSite3, (Object)callSite2, (long)-6368863103552110331L, (long)l);
                ResizeableHudElementImpl2.p("R", (Object)callSite4, (float)0.0f, (float)0.0f, (long)-6376652741751717983L, (long)l);
                int n = 3 ^ 3;
                int n7 = n;
                while (true) {
                    block51: {
                        int n8;
                        Object object3;
                        block57: {
                            block55: {
                                block56: {
                                    int n9;
                                    Object object4;
                                    block54: {
                                        block52: {
                                            block53: {
                                                block49: {
                                                    block50: {
                                                        try {
                                                            if (n7 >= 27) break;
                                                            if (callSite == null) {
                                                            }
                                                            break block48;
                                                        }
                                                        catch (class_151 class_15112) {
                                                            throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_15112, (long)-6377059568650488055L, (long)l);
                                                        }
                                                        CallSite callSite8 = ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("\u00f9", (Object)ResizeableHudElementImpl2.p("L", (long)-6374811215231509111L, (long)l), (long)-6375901723619336441L, (long)l), (long)-6376546516999614735L, (long)l), (int)(n + 9), (long)-6368710734075939101L, (long)l);
                                                        try {
                                                            object4 = ResizeableHudElementImpl2.p("R", (Object)callSite8, (long)-6375106636717367558L, (long)l);
                                                            if (callSite != null) break block49;
                                                            if (object4 == false) break block50;
                                                            break block51;
                                                        }
                                                        catch (class_151 class_15113) {
                                                            throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_15113, (long)-6377059568650488055L, (long)l);
                                                        }
                                                    }
                                                    object4 = ResizeableHudElementImpl2.p("R", (Object)((Object)((Rusherhack$165)((Object)ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("\u00f9", (Object)c_62A89C, (long)-6368949471401729409L, (long)l), (long)-6368922836257038670L, (long)l)))), (Object)ResizeableHudElementImpl2.p("L", (long)-6369038008510096642L, (long)l), (long)-6376304508558002634L, (long)l);
                                                }
                                                try {
                                                    try {
                                                        if (callSite != null) break block52;
                                                        if (object4 == false) break block53;
                                                    }
                                                    catch (class_151 class_15114) {
                                                        throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_15114, (long)-6377059568650488055L, (long)l);
                                                    }
                                                    object4 = 8;
                                                    n9 = n;
                                                    break block54;
                                                }
                                                catch (class_151 class_15115) {
                                                    throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_15115, (long)-6377059568650488055L, (long)l);
                                                }
                                            }
                                            object4 = true;
                                        }
                                        n9 = n;
                                    }
                                    reference var11_17 = object4 + n9 % 9 * 18;
                                    try {
                                        try {
                                            object3 = ResizeableHudElementImpl2.p("R", (Object)((Object)((Rusherhack$165)((Object)ResizeableHudElementImpl2.p("R", (Object)ResizeableHudElementImpl2.p("\u00f9", (Object)c_62A89C, (long)-6368949471401729409L, (long)l), (long)-6368922836257038670L, (long)l)))), (Object)ResizeableHudElementImpl2.p("L", (long)-6369038008510096642L, (long)l), (long)-6376304508558002634L, (long)l);
                                            if (callSite != null) break block55;
                                            if (object3 == false) break block56;
                                        }
                                        catch (class_151 class_15116) {
                                            throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_15116, (long)-6377059568650488055L, (long)l);
                                        }
                                        object3 = 7;
                                        n8 = n;
                                        break block57;
                                    }
                                    catch (class_151 class_15117) {
                                        throw ResizeableHudElementImpl2.p("\u00c8", (Object)class_15117, (long)-6377059568650488055L, (long)l);
                                    }
                                }
                                object3 = 2;
                            }
                            n8 = n;
                        }
                        reference unused0 = object3 + n8 / 9 * 18;
                    }
                    n7 = ++n;
                }
                ResizeableHudElementImpl2.p("R", (Object)callSite7, (long)-6368197547162747621L, (long)l);
            }
            ResizeableHudElementImpl2.p("R", (Object)callSite4, (long)-6376084350411448015L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    private void V(RenderContext var1_1, float var2_2, float var3_3, int var4_4) {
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

    public ResizeableHudElementImpl2() {
        super(RusherhackImpl26.field571("Inventory"));
        long l = e ^ 0x41AB6173836EL;
        long unused0 = 0x43F34F8FF8B3DFB3L ^ l;
        ResizeableHudElementImpl2 c_62A89C = this;
        long unused1 = 0x5DEE8BB0A95456D4L ^ l;
        this.method15 = new EnumSetting<Rusherhack$165>("Texture", Rusherhack$165.OFF);
        ResizeableHudElementImpl2 c_62A89C2 = this;
        long unused2 = 0x31184FC7F50501FL ^ l;
        c_62A89C.field321 = new ColorSetting(RusherhackImpl26.field571("<enc:384abf00>"), Color.WHITE).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = e ^ 0x3A84BA98EDC0L;
                    Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                    try {
                        try {
                            bl = ((Rusherhack$165)((Object)((Object)this.method15.getValue()))).equals((Object)Rusherhack$165.OFF);
                            if (settingArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableHudElementImpl2.b(class_1512);
                        }
                        return (4 ^ 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw ResizeableHudElementImpl2.b(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        ResizeableHudElementImpl2 c_62A89C3 = this;
        long unused3 = 0x22BDBC6CEFBF80B9L ^ l;
        c_62A89C3.setDescription("Shows all items in the player's inventory");
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.method15;
        settingArray[2 ^ 3] = this.field321;
        ResizeableHudElementImpl2.p("R", (Object)c_62A89C3, (Object)settingArray, (long)8810053250395327772L, (long)l);
    }

    @Override
    public double getHeight() {
        long l = e ^ 0x566ABF843876L;
        try {
            if (((Rusherhack$165)((Object)this.method15.getValue())).equals((Object)Rusherhack$165.FULL)) {
                return 76.0;
            }
        }
        catch (class_151 class_1512) {
            throw ResizeableHudElementImpl2.b(class_1512);
        }
        return 54.0;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public double getWidth() {
        long l = e ^ 0x4824C3D88D9CL;
        try {
            if (((Rusherhack$165)((Object)this.method15.getValue())).equals((Object)Rusherhack$165.FULL)) {
                return 176.0;
            }
        }
        catch (class_151 class_1512) {
            throw ResizeableHudElementImpl2.b(class_1512);
        }
        return 162.0;
    }

    private static /* synthetic */ String lambda$static$0() {
        long l = e ^ 0x366C78A1065AL;
        long unused0 = 0x1190B83AD5BC31FDL ^ l;
        return RusherhackImpl26.field571("<enc:3ef77de8>");
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3F04;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl2", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = ResizeableHudElementImpl2.n[n2].getBytes("ISO-8859-1");
            ResizeableHudElementImpl2.o[n2] = ResizeableHudElementImpl2.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableHudElementImpl2.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x12EE;
        if (r[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = q[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])s.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl2", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ResizeableHudElementImpl2.r[n2] = n3;
        }
        return r[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableHudElementImpl2.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (w[n3] != null) {
            return n3;
        }
        Object object = v[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 28;
            case 1 -> 38;
            case 2 -> 3;
            case 3 -> 61;
            case 4 -> 13;
            case 5 -> 56;
            case 6 -> 47;
            case 7 -> 11;
            case 8 -> 8;
            case 9 -> 35;
            case 10 -> 6;
            case 11 -> 41;
            case 12 -> 36;
            case 13 -> 59;
            case 14 -> 14;
            case 15 -> 43;
            case 16 -> 1;
            case 17 -> 17;
            case 18 -> 21;
            case 19 -> 39;
            case 20 -> 57;
            case 21 -> 42;
            case 22 -> 22;
            case 23 -> 26;
            case 24 -> 40;
            case 25 -> 53;
            case 26 -> 54;
            case 27 -> 63;
            case 28 -> 52;
            case 29 -> 27;
            case 30 -> 20;
            case 31 -> 51;
            case 32 -> 9;
            case 33 -> 58;
            case 34 -> 37;
            case 35 -> 23;
            case 36 -> 5;
            case 37 -> 15;
            case 38 -> 30;
            case 39 -> 19;
            case 40 -> 2;
            case 41 -> 31;
            case 42 -> 7;
            case 43 -> 62;
            case 44 -> 33;
            case 45 -> 18;
            case 46 -> 55;
            case 47 -> 10;
            case 48 -> 34;
            case 49 -> 25;
            case 50 -> 0;
            case 51 -> 45;
            case 52 -> 49;
            case 53 -> 60;
            case 54 -> 50;
            case 55 -> 12;
            case 56 -> 32;
            case 57 -> 29;
            case 58 -> 24;
            case 59 -> 4;
            case 60 -> 46;
            case 61 -> 44;
            case 62 -> 16;
            default -> 48;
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
        ResizeableHudElementImpl2.w[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = v;
        v[0] = "\u0007O\u0011Ie\u001b\u001bU\u0013\u0015\u007f\u000f\u000bVX\u0004{\u0007\rS\u0002I~\u0003\u0018QX\u04a3";
        objectArray[1] = Integer.TYPE;
        ResizeableHudElementImpl2.w[1] = "java/lang/Integer";
        objectArray[2] = "\u001f)TJi?\u00033V\u0016s+\u00130\u001d\u0007w#\u00155GJr'\u00007\u001d\u0207";
        objectArray[3] = "\u001c\u0010>>(l\u0000\n<b2x\u0010\tws5k\u0016L*u.m\u001a\f>>\u001fw\u0006\u000f\nu.m\u001a\f>";
        objectArray[4] = "b+cBe2b+t\u001ei=x`t\u0000i(\u007f\u0011$_:";
        objectArray[5] = ",vM3y|%xNz:q#xZx'waiImq\u007f&wE3Fv!}EoDz?|Ltzv";
        objectArray[6] = "\\)lIu\u0000\\){\u0015y\u000fFb{\u000by\u001aA\u0013*^.Y";
        objectArray[7] = Float.TYPE;
        ResizeableHudElementImpl2.w[7] = "java/lang/Float";
        objectArray[8] = Void.TYPE;
        ResizeableHudElementImpl2.w[8] = "java/lang/Void";
        objectArray[9] = "Ft+4~wZn)hdcJmbycpL(?\u007fxv@h+4_g]r%tk";
        objectArray[10] = "Y\\U66LRSDyWBYX@#";
        objectArray[11] = "CZ\u0011\u0006,n_@\u0013Z6zOCXK2rIF\u0002\u0006?kE\u0006\u0004M0\u007fIZXz;uHM\u0004k1uXM\u000e\\";
        objectArray[12] = "lR8lV\"lR/0Z-v\u0019/.Z8qh}r\fr;";
        objectArray[13] = "/w_y\te/wH%\u0005j5<H;\u0005\u007f2M\u001abU";
        objectArray[14] = "S5+\u0017trO/)Knf_,bZjnY)8\u0017gwUi?\\rsU)+\u0017EhP(>jcsH.\"^";
        objectArray[15] = "+,,[J.69ty\u000b#.?";
        objectArray[16] = "{s\rR\u00151e{\u0017\u001d]1\u007fq\u000fZT*?P\u0014\\W!p|(FK4}{\u001eA";
        objectArray[17] = ",'F'Q\\0=D{KH >\u000fjO@&;U'BY*{GlB]6'D'K\\'{i|Gl/0LlM]";
        objectArray[18] = "LSZ;\u0018\u0007G\\Kte\u001fT[B=";
        objectArray[19] = "~MD5)$bWFi30rT\rx78tQW52<aS\r\u00da";
        objectArray[20] = "s\u001f\u0014$jao\u0005\u0016xpu\u007f\u0006]iwfyC\u0015oy`i\u001f\u0016$QRy\f\u0007\u007fjq_\u0002\u001dlqsi\u001f\u0012htq";
        objectArray[21] = "gV\u0003\u0012\u001e/No\u001f\b\u001csT{\u000f\u000bWbSh\tN\ndHn\u0005\u000e\u001e/o\u007f\u0018\u0014\u0010o[!";
        objectArray[22] = "=\u0000+iW\u0004!\u001a)5M\u00101\u0019b$I\u00187\u001c8iD\u0001;\\*\"D\u0005'\u0000)iF\u001e?\u001f-)A_3\u0000+iu\u001d3\u000b)5w\u00144\u0017>\"K\u00127";
        objectArray[23] = Boolean.TYPE;
        ResizeableHudElementImpl2.w[23] = "java/lang/Boolean";
        objectArray[24] = "^w7\u007f\u0001|Bm5#\u001bhRn~2\u001f`Tk$\u007f\u001adAi~\u0474";
        objectArray[25] = "\u001cRM2\u0017]5kQ(\u0015\u0001/\u007fA+^\u0010(lGn\u0003\u00163jK.\u0017]\u0014{V4\u0019\u001d %";
        objectArray[26] = "sq\u0001\u001b\u0012Yok\u0003G\bM\u007fhHV\fEym\u0012\u001b\u0001\\u-\u0014P\u000eHyqH|2Irg\u0003G\u0001NpfTq";
        objectArray[27] = "-\u0007\u001e)+R1\u001d\u001cu1F!\u001eWd5N'\u001b\r)8W+[\u000bb7C'\u0007WN\u000bB,\u0011\u001cu<Up1";
        objectArray[28] = "t5q\u000b\u0015{v+8h\u001e`i.n\u0016\u0007&}\u0014bD\u001c\u007f";
        objectArray[29] = "[\t\\Z^_[\tK\u0006RPABK\u0018REF3\u001bE\u0003";
        objectArray[30] = "R\u0013d#g\u0018R\u0013s\u007fk\u0017HXsak\u0002O)'9<";
        objectArray[31] = "d\u0018cyf\u0015x\u0002a%|\u0001h\u0001*4x\tn\u0004pyu\u0010bDv2z\u0004n\u0018*1{\u000e\u007fDM\u0011{\u000e\u007f8a9p\u0005y\u000fv";
        objectArray[32] = "c\f\u0007]63c\f\u0010\u0001:<yG\u0010\u001f:)~6BEmk";
        objectArray[33] = "\u001a\u0005@,\\\u0019\u001a\u0005WpP\u0016\u0000NWnP\u0003\u0007?\u00055\bI";
        objectArray[34] = "OWR&\u0015\u0015OWEz\u0019\u001aU\u001cEd\u0019\u000fRm\u0015:O";
        objectArray[35] = ";\fk>:<'\u0016ib (7\u0015\"s$ 1\u0010x>!$$\u0012\"\u04fd";
        objectArray[36] = "\u0007a\u001fYzc\u0007a\b\u0005vl\u001d*\b\u001bvy\u001a[Z@.8";
        objectArray[37] = "H\u001cB\u000fp,H\u001cUS|#RWUM|6U&\u0004\u0013)}";
        objectArray[38] = "we\u001a\u0018('u{S{#<j~\u0005\u0005:z~";
        objectArray[39] = "`\\CJ\u0015\u0016|FA\u0016\u000f\u0002lE\n\u0007\u000b\nj@PJ\u0006\u0013f\u0000c\b\b\u0001nBW";
        objectArray[40] = "8;x\u0005\n1$!zY\u0010%4\"1H\u0014-2'k\u0005\u00194>gj_\u0011($g]^\u001e\"2;J_\u0011($";
        objectArray[41] = "at\u000bSXSj{\u001a\u001c5Sjf\u000e~\u0019^op\u000f";
        objectArray[42] = "\u001diXr\u0012G\u001eg\u0000QE]\u0012J[uZL\u0005";
        objectArray[43] = "\u0010\u0016CEH\u0014\u0010\u0016T\u0019D\u001b\n]T\u0007D\u000e\r,\u0006[\u0014L";
        objectArray[44] = "+k\u0002{;\u001e d\u00134V\u001e y\u0007";
        objectArray[45] = "vf4{h+vf#'d$l-#9d1k\\qe3r";
        objectArray[46] = "TDn4\u0004\u0015_K\u007f{~\u0011LJo4H\u0015[";
        objectArray[47] = "}uRQFR}uE\rJ]g>E\u0013JH`O\u0017O\u001f\u000f";
        objectArray[48] = "%,\u001c&m/k:\u0010*W1y 2\"3#y\\\u0005,'cibT,0.\u0014";
        objectArray[49] = "f\u000eE>/t6\u0005\u0010\u007fQuj\u0015s(7vj\u0013D?Qxl\u0000V9!tb\bGE";
        objectArray[50] = "P\u0007IqR&\b\u001d\u001e\u0014-\nu=su\u001dmTH\u0002-\u0007:";
        objectArray[51] = "\u0013'\u0010A\u00047F|Q\u001cz\u01cc*{\u001fN\nc\u0012|@\\\n";
        objectArray[52] = "3VAG/\u001ft\t\u001d\u0007O\u0010`\u001b'\u0010+\u0002`gFE$\r`\u0004\u0006\u0003#\u000f\r";
        objectArray[53] = " ZoWF\u0002,TgF:\u0018/^gN:H>@lU^\u001d>T~(^\f8K}J\u0000\u0012%]\u0006\u0015_\u000f:@cCJ\u000e,1";
        objectArray[54] = "lsF\u0001K\u0018\"n\u0000\u000e*\u0017)hEQK\u0013(\u0001\u0007M[\u0012.eRMO\u0000S";
        objectArray[55] = "\n\u001b!9\u001bsQ\u0000|cz.\u0002\u001c-g\u0016\u001cR\\v0z;^\u0000+mD9\u0005\u0003MfC;\u0004\u00196|@ \u0017`";
        objectArray[56] = "[Y.\u0012j+\u000eY:\u0000\u0017*\fY?\u001f{\u0018\\\u001ccC.O\u0007[:\u0007i#\nWe\u001e\u0017)XU4\u0001l3[N'xg~\u0001C2Fe%\u0002%/Iw)\f\u001b-\u0012tO\\@\"\u0000f*\nU#\u0016\u0017";
        objectArray[57] = "r\u001dd\u000fZ9uB$\u000f\"3#\u0006:\u0002N\u0001pBdX\u001fV%\u0006+[CgqAa\u0005\"=2\u000bd\u0004\u0013iuA:e\u001e1p\u0010\"\n\u0019n0\u0010Z";
        objectArray[58] = ")>\t\u0006)\u0006q;V\u000eH\u001f',Y\u0006$-sm\u0002XH\u0004t*^]:\u0018zo\u0006a";
        objectArray[59] = "z&4*V-+#pv:gzv.5FpmB\"2F|qv4NZclh4-\u0002ymsOs_`oh*%Jay\u0019";
        objectArray[60] = "H#\u0017. L\u00109@KVsg]L5+X\u0018,\u0014/|";
        objectArray[61] = ":P\u0006\"}\b&J\u0010k\u001b\u05e7]R\u001c-k\u000b8N\u0006;\"";
        objectArray[62] = "R\b\".Z|^\u0006*?&aV\u000fKlCqH\u0012.:Vp^c";
        objectArray[63] = "\u007f[6\rV9cUsUj.l\u0019,\r\u0006\u001c=[uTjwf[&\u0012\u0005p9\u001b&j\u001arzXs\t\u0014(<\u000fLW\u000f6y\u0014)\u0001\u001a7oe";
        objectArray[64] = "76<q\u001f\u0000bm},a\u0003\u000ea2*\u001a\u0007`?po\u0007i?n3n\u000f\u0007a,vsa";
        objectArray[65] = "?I\u0003Ev\u001fgST  \u00142V_I#n.\u0006YF*P,]Z ";
        objectArray[66] = "@\u0016yr5\u0013J\u0014|%X\u001bF\u0005I)>\bq\u0014a\"5\u000eF\u0003\u0007*&\u000eQ\u0002et8\u0013Gy";
        objectArray[67] = "\u0014i\u001a\n1\u0016Zt\\\u0005P\u000eL`\f:2\u0010\u001b~\u001bC1\u000fAda";
        objectArray[68] = "cH\u0006O9Q6\u0013G\u0012GfZ\u0011DPwY:_Y\u0016x8g\u0015\u000f\u0012y[kC\tUG\u0005a\u0017\u000f\u0015$\t7\u0011H+7\t:H[\u00155R9.\u000bN:@+K][;VZ";
        objectArray[69] = "\u00170wfpm\u001b2c*\u0010t\u000ejaz\u0010\"\u000fpbfut\u001aqt\u0017";
        objectArray[70] = "\u0016d \u0011\\^\u0015{z\u000b&[\u000ekv\u000fBN\bo\u0010I\u001d\u001eM<sEK\u0018\n\u0002-O\u001f\u001eJa!\u0019\u0019Yt{v\u001d\\\u0016\u0018;lI@'";
        objectArray[71] = "#*&-[R%a*q8R-$-(T`{aps\b7%#!vY\u000f~8|,8";
        objectArray[72] = "\u0002=3wwR\u0001\"im\rS\u001d cWdW\u001a:s\u0012oMP>yklR\n$\u0003";
        objectArray[73] = "N:\u000fgL:Sm\u000b{|(]?7a\u00049K>\u0017g\u0011-1,\u0005\u007f\u0007qJ1R{\u001bA\f6\u0011d\r$Z#\u0010r|";
        objectArray[74] = "`53\u0019 >~%c\u0019\u001b/\u000e.~\u001a%b?z9P{\u0003e9sUz21~9\u000b\u001b";
        objectArray[75] = "#\u0013.~?p{\ty\u001bcx?\u0004p`\u000e>~\u0006fvm~8\u0001d\u001ba0?\\}}kx&Q\u0014";
        objectArray[76] = "Uu^\u000f\u000fMB|Z\nc\u02b3:e\u001e\u001e\u0012JY=\u0004\u001f\t1";
        objectArray[77] = "=\u0003\u0003e.{hXB8P\u02be\u0004TCq=(u\u001aU}1";
        objectArray[78] = "KsD\u0014=\u0012Hl\u001e\u000eG\u0013Nm1\u0018;\u0011Het\u0013![Lo\r\u0010>\u0001V\u0015";
        objectArray[79] = "m<%c\u0018\u00028<1qe\u0003:<4n\t1m}n8^fl$n2\u0019\u0017g*&beZ0~>q\n]o>>\t\u0015W7&97\u0017\f4@$8\u0005\u0000:~&c\u0006fj{m0[\u0005f-kwe[lym7\u0006W:\u007f*\t\u0015W7&97\u0017\f4@$8\u0005\u0000:~&c\u0006f'q4o\bX%*7\t\u0015W7&97\u0017\f4@$8\u0005\u0000:~&c\u0006f'q4o\bX%*7\t\u0015W7&97\u0017\f4@il\u0018\u001e&%?y\u0019\bW";
        objectArray[80] = "~,'\u0013\u0007`&)x\u001bfr|/s\u00181%\"x+t\u0005nv t\u0011\u0003%z|";
        objectArray[81] = "<\bd@\u0010\u0004r\u001ehL*\u000e`\u0004JLQ\u0014g\u0019pLV\u0004\r\u0012*BO\u0017q\u0016$\u0015\u0015u<\bd@\u0010\u0004r\u001ehL*";
        objectArray[82] = "e\t\u0012C\u0014\\8Y\u000e\u001ff\u04d3\t\u000f\t\u0002XD8[NH\u0006%b\u0018\u0004M\u0007\u00146_N\u0013f";
        objectArray[83] = "G`\u0019\u007f1p\u001feFwPbEcMt\u00075\u001b1\u0013\u00186rAqWt;~\u001eh";
        objectArray[84] = "2\u000eZ|\u0003M(\rAozS9KJp\u0016ak\u0006\u0012&zNnZIf\u0011\u0007o]J\u0017";
        objectArray[85] = "6?\u0005X\u0006;g?\u0012\u0015{Z\u001f\u0019)({l8(H\u0018E=8?\u0005";
        objectArray[86] = "\u001eEf\\QJT\u00198Z8]\b\u0000a\u001dBL\b'a*I[\b1{\u000eVJ\u001f{}\u001e\u0002\\\u001e\u001f8\u0004R_e\u0010z\u0011\u0006FTD=[X'\u0019\u0011j\u0007CJX@{^8";
        objectArray[87] = "N@\u000ej*Z\u001f@\u0019'W\u000bJ[$\u0018\u001ddW\u0016\u001e1:ZUM\u001dW";
        objectArray[88] = "!\u0005R>n2+\u0007Wi\u0003.'\u0016`ox>0\u000bT~b2,jG~rk+[\u0013985JWI\u007f{$/\u0001\\~mU";
        objectArray[89] = "Pj\\z\u001b|\u0005jHhf}\u0007jMw\nOW/\u0011*Y\u0018\f/]{\u001fc\u0016,Fhfh[vK}Xj\u0000u-`Wx\f{\u0013b\f{j+Hm\u001ei\u000f}]l\b\u0018";
        objectArray[90] = "\u0003t0z)\u0015\u000bknbIJRt5\u007f\u001e\u0019\r)a(I\u001fW#jo8\u0014Yk:";
        objectArray[91] = "~\u001b)bIg6Rh(9xk\u0017q=UJ7V)a9e<\u0006r+R,=\u0001qZAm>Sa \t$\u007f\u0019\u0011";
        objectArray[92] = "\u007fb2]>4ea)NG*t'\"Q+\u0018&j|\u000eG (&s_!*`?~6";
        objectArray[93] = "1^\u0000\u0000\u0016c3\u0002\u0017])m!A Z@y7y\fWEo6=\u0010@\u0013y7YUZCzL";
        objectArray[94] = "3'\b<\u000b\u0003/=\u001eum\u0238T$N<\u0006\u001f/>M'\u0015fn>\u0006&\u0010\u0002;>\u00124m\u0016e\"\u0011!S\u0014>!w<\\\u00062/I>\u0007\u0005T\u007f\u00121\u0015\u00171)\u00070\u0003f";
        objectArray[95] = "P\r\u0005+\u0014q\u0005VDvj\u0149iWRq\u0000`\u0006P\r1\u0000";
        objectArray[96] = "n/v*\rep-n\"f~\u007fKn\"V|u76'\tt";
        Object[] objectArray2 = objectArray;
        objectArray[97] = "Zl34\fIVn'xl^J->\"\u0000l\u001bjdylGM=9>\u0001\u0006\u001c,`E\u0011\u0006J >7\u001d\u0004^l^";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableHudElementImpl2.S(l, l2);
            object = v[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableHudElementImpl2.v[n] = clazz = Class.forName(w[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = ResizeableHudElementImpl2.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableHudElementImpl2.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ResizeableHudElementImpl2.S(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            String string = w[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableHudElementImpl2.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableHudElementImpl2.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableHudElementImpl2.w(clazz3, string2, clazz2)) != null) {
                    ResizeableHudElementImpl2.v[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableHudElementImpl2.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableHudElementImpl2.v[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableHudElementImpl2.T(723221575306917L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableHudElementImpl2.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableHudElementImpl2.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ResizeableHudElementImpl2.S(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = w[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableHudElementImpl2.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableHudElementImpl2.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableHudElementImpl2.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableHudElementImpl2.v[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableHudElementImpl2.T(723221575306917L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableHudElementImpl2.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableHudElementImpl2.v[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableHudElementImpl2.T(723221575306917L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == '\u00ee' || c == 'L' || c == 'a') {
                field = ResizeableHudElementImpl2.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableHudElementImpl2.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableHudElementImpl2.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite p(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl2.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl2.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


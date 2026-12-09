/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public interface IRenderer3D {
    public static final long a = RusherhackImpl47.a(233266626395779981L, -8240785876234497076L, MethodHandles.lookup().lookupClass()).a(86106668186749L);
    public static final Object[] f = new Object[73];
    public static final String[] g = new String[73];

    default public void drawBox(class_2338 class_23382, boolean bl, boolean bl2, int n, int n2) {
        long l = a ^ 0x47566D712D19L;
        int n3 = n2;
        IRenderer3D iRenderer3D = this;
        IRenderer3D.b("\u00e3", (Object)iRenderer3D, (Object)class_23382, (double)0.0, (boolean)bl, (boolean)bl2, (int)n, (int)n3, (long)648287420121040755L, (long)l);
    }

    default public void drawShape(class_265 class_2652, double d, double d2, double d3, boolean bl, boolean bl2, int n) {
        long l = a ^ 0x2A96666F9A5AL;
        int n2 = n;
        IRenderer3D iRenderer3D = this;
        int n3 = n2;
        IRenderer3D.b("\u00e3", (Object)iRenderer3D, (Object)class_2652, (double)d, (double)d2, (double)d3, (boolean)bl, (boolean)bl2, (int)n3, (int)IRenderer3D.b("J", (int)n3, (float)1.0f, (long)-4636603128055777108L, (long)l), (long)-4629835851303939157L, (long)l);
    }

    default public void drawBox(double d, double d2, double d3, double d4, double d5, double d6, boolean bl, boolean bl2, int n, int n2) {
        long l = a ^ 0x47029E968A6L;
        int n3 = n2;
        IRenderer3D iRenderer3D = this;
        iRenderer3D.drawBox(d, d2, d3, d4, d5, d6, bl, bl2, 1.0f, n, n3);
    }

    /*
     * Exception decompiling
     */
    default public void drawPlane(double var1_2, double var3_3, double var5_4, double var7_5, double var9_6, class_2350 var11_7, boolean var12_8, boolean var13_9, int var14_10, int var15_11) {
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

    public class_241 projectToScreen(class_243 var1);

    default public void drawQuad(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, int n) {
        long l = a ^ 0x64D13DD03A52L;
        int n2 = n;
        IRenderer3D iRenderer3D = this;
        iRenderer3D.drawQuad(d, d2, d3, n2, d4, d5, d6, n2, d7, d8, d9, n2, d10, d11, d12, n2);
    }

    default public void drawBox(class_1297 class_12972, float f, boolean bl, boolean bl2, int n) {
        long l = a ^ 0x26BB9D13C99EL;
        int n2 = n;
        IRenderer3D iRenderer3D = this;
        int n3 = n2;
        IRenderer3D.b("\u00e3", (Object)iRenderer3D, (Object)class_12972, (float)f, (boolean)bl, (boolean)bl2, (int)n3, (int)ColorUtils.transparency(n3, 1.0f), (long)-1407827815244602105L, (long)l);
    }

    default public void drawLine(class_243 class_2432, class_243 object, int n) {
        long l = a ^ 0x507FBFC86556L;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        object.drawLine(class_2432.field_1352, class_2432.field_1351, class_2432.field_1350, ((class_243)object2).field_1352, ((class_243)object2).field_1351, ((class_243)object2).field_1350, n);
    }

    public void begin(class_4587 var1, class_4597.class_4598 var2, class_12075 var3);

    default public void drawBox(double d, double d2, double d3, double d4, double d5, double d6, DrawMode object) {
        long l = a ^ 0x40973D5A01F7L;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        object.drawBox(d, d2, d3, d4, d5, d6, ((DrawMode)object2).fill(), ((DrawMode)object2).outline(), ((DrawMode)object2).fillColor(), ((DrawMode)object2).outlineColor());
    }

    default public void drawBox(class_2338 class_23382, boolean bl, boolean bl2, int n) {
        long l = a ^ 0x3C52722A1C72L;
        int n2 = n;
        IRenderer3D iRenderer3D = this;
        int n3 = n2;
        IRenderer3D.b("\u00e3", (Object)iRenderer3D, (Object)class_23382, (boolean)bl, (boolean)bl2, (int)n3, (int)IRenderer3D.b("J", (int)n3, (float)1.0f, (long)4147653359215623812L, (long)l), (long)4147085238352606550L, (long)l);
    }

    public void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, float var10, int var11, int var12);

    default public void drawQuad(class_243 class_2432, class_243 class_2433, class_243 class_2434, class_243 object, int n) {
        long l = a ^ 0x7350823F2BA7L;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        object.drawQuad(class_2432.field_1352, class_2432.field_1351, class_2432.field_1350, class_2433.field_1352, class_2433.field_1351, class_2433.field_1350, class_2434.field_1352, class_2434.field_1351, class_2434.field_1350, ((class_243)object2).field_1352, ((class_243)object2).field_1351, ((class_243)object2).field_1350, n);
    }

    public void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, float var15, int var16, int var17);

    default public void drawLine(class_243 class_2432, class_243 object, float f, int n) {
        long l = a ^ 0x1E654644202CL;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        object.drawLine(class_2432.field_1352, class_2432.field_1351, class_2432.field_1350, ((class_243)object2).field_1352, ((class_243)object2).field_1351, ((class_243)object2).field_1350, f, n);
    }

    default public void drawBox(class_1297 object, float f, boolean bl, boolean bl2, int n, int n2) {
        long l = a ^ 0x30938CEAD5E2L;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        Object object3 = object2;
        object2 = ((class_238)((Object)IRenderer3D.b("\u00e3", (Object)object2, (long)-1152753449838696150L, (long)l))).method_989((double)(-IRenderer3D.b("\u00e3", (Object)object3, (long)-1151167289012643342L, (long)l)), (double)(-IRenderer3D.b("\u00e3", (Object)object2, (long)-1151950487025621657L, (long)l)), (double)(-IRenderer3D.b("\u00e3", (Object)object2, (long)-1144609424471135882L, (long)l)));
        CallSite callSite = IRenderer3D.b("J", (Object)object3, (float)f, (long)-1149851764532886251L, (long)l);
        object.drawBox((double)(callSite[3 >> 2] + ((class_238)object2).field_1323), (double)(callSite[3 >> 1] + ((class_238)object2).field_1322), (double)(callSite[2] + ((class_238)object2).field_1321), ((class_238)object2).method_17939(), ((class_238)object2).method_17940(), ((class_238)object2).method_17941(), bl, bl2, n, n2);
    }

    default public void begin(class_4587 class_45872, class_4597.class_4598 object) {
        long l = a ^ 0x46F5330CAC03L;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        IRenderer3D.b("\u00e3", (Object)object, (Object)class_45872, (Object)object2, (Object)IRenderer3D.b("u", (Object)IRenderer3D.b("\u00e3", (Object)IRenderer3D.b("u", (Object)IRenderer3D.b("r", (long)-8503770530226981785L, (long)l), (long)-8503815734922127845L, (long)l), (long)-8508454633229955682L, (long)l), (long)-8510790195683045896L, (long)l), (long)-8510996358586798635L, (long)l);
    }

    default public void drawBox(class_1297 class_12972, float f, DrawMode object) {
        long l = a ^ 0x7E8E770FFD19L;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        IRenderer3D.b("\u00e3", (Object)object, (Object)class_12972, (float)f, (boolean)((DrawMode)object2).fill(), (boolean)((DrawMode)object2).outline(), (int)((DrawMode)object2).fillColor(), (int)((DrawMode)object2).outlineColor(), (long)-2814402070353653376L, (long)l);
    }

    default public void drawBox(class_2338 class_23382, DrawMode object) {
        long l = a ^ 0x2C2B30B4F69AL;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        IRenderer3D.b("\u00e3", (Object)object, (Object)class_23382, (boolean)IRenderer3D.b("\u00e3", (Object)object2, (long)-3207261375989353927L, (long)l), (boolean)IRenderer3D.b("\u00e3", (Object)object2, (long)-3214221506258926794L, (long)l), (int)IRenderer3D.b("\u00e3", (Object)object2, (long)-3207155727115270662L, (long)l), (int)IRenderer3D.b("\u00e3", (Object)object2, (long)-3208325540642310996L, (long)l), (long)-3214030319047204930L, (long)l);
    }

    default public void drawShape(class_265 class_2652, double d, double d2, double d3, DrawMode object) {
        long l = a ^ 0x3D3D32B2BE0BL;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        IRenderer3D.b("\u00e3", (Object)object, (Object)class_2652, (double)d, (double)d2, (double)d3, (boolean)IRenderer3D.b("\u00e3", (Object)object2, (long)-7211224167904658776L, (long)l), (boolean)IRenderer3D.b("\u00e3", (Object)object2, (long)-7208614252045513817L, (long)l), (int)IRenderer3D.b("\u00e3", (Object)object2, (long)-7211118639223075477L, (long)l), (int)IRenderer3D.b("\u00e3", (Object)object2, (long)-7212323499749802947L, (long)l), (long)-7210663801472665606L, (long)l);
    }

    @Deprecated
    default public void setLineWidth(float f) {
        float f2 = f;
        IRenderer3D iRenderer3D = this;
    }

    default public void drawBox(double d, double d2, double d3, double d4, double d5, double d6, boolean bl, boolean bl2, int n) {
        long l = a ^ 0x70FC3F93DD36L;
        int n2 = n;
        IRenderer3D iRenderer3D = this;
        int n3 = n2;
        iRenderer3D.drawBox(d, d2, d3, d4, d5, d6, bl, bl2, n3, ColorUtils.transparency(n3, 1.0f));
    }

    public boolean isBuilding();

    public void drawQuad(double var1, double var3, double var5, int var7, double var8, double var10, double var12, int var14, double var15, double var17, double var19, int var21, double var22, double var24, double var26, int var28);

    default public void begin(class_4587 object) {
        long l = a ^ 0x574218FA01CEL;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        IRenderer3D.b("\u00e3", (Object)object, (Object)object2, (Object)IRenderer3D.b("\u00e3", (Object)IRenderer3D.b("\u00e3", (Object)IRenderer3D.b("r", (long)2608033295515261354L, (long)l), (long)2605688644509219761L, (long)l), (long)2607463998155995800L, (long)l), (long)2605481588030157187L, (long)l);
    }

    public void setDepthTest(boolean var1);

    public void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14, int var15);

    default public void drawShape(class_265 class_2652, double d, double d2, double d3, boolean bl, boolean bl2, int n, int n2) {
        long l = a ^ 0x2AA52E3993B2L;
        int n3 = n2;
        IRenderer3D iRenderer3D = this;
        IRenderer3D.b("\u00e3", (Object)iRenderer3D, (Object)class_2652, (double)d, (double)d2, (double)d3, (boolean)bl, (boolean)bl2, (float)1.0f, (int)n, (int)n3, (long)-5308233472393234432L, (long)l);
    }

    public void drawBox(class_2338 var1, double var2, boolean var4, boolean var5, float var6, int var7, int var8);

    default public void drawPlane(double d, double d2, double d3, double d4, double d5, class_2350 class_23502, DrawMode object) {
        long l = a ^ 0x61273C1A0669L;
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        object = iRenderer3D;
        IRenderer3D.b("\u00e3", (Object)object, (double)d, (double)d2, (double)d3, (double)d4, (double)d5, (Object)class_23502, (boolean)IRenderer3D.b("\u00e3", (Object)object2, (long)2562207105209336522L, (long)l), (boolean)IRenderer3D.b("\u00e3", (Object)object2, (long)2564667624791929797L, (long)l), (int)IRenderer3D.b("\u00e3", (Object)object2, (long)2562171982347089161L, (long)l), (int)IRenderer3D.b("\u00e3", (Object)object2, (long)2561125314140652639L, (long)l), (long)2561485261435476300L, (long)l);
    }

    default public void drawBox(class_2338 class_23382, double d, boolean bl, boolean bl2, int n, int n2) {
        long l = a ^ 0x17517D16E57DL;
        int n3 = n2;
        IRenderer3D iRenderer3D = this;
        IRenderer3D.b("\u00e3", (Object)iRenderer3D, (Object)class_23382, (double)d, (boolean)bl, (boolean)bl2, (float)1.0f, (int)n, (int)n3, (long)-4566706836064444885L, (long)l);
    }

    public void end();

    default public void drawLine(double d, double d2, double d3, double d4, double d5, double d6, float f, int n) {
        long l = a ^ 0x16A2B7C80597L;
        int n2 = n;
        IRenderer3D iRenderer3D = this;
        int n3 = n2;
        iRenderer3D.drawLine(d, d2, d3, d4, d5, d6, f, n3, n3);
    }

    default public void drawLine(double d, double d2, double d3, double d4, double d5, double d6, int n) {
        long l = a ^ 0x23789FF17503L;
        int n2 = n;
        IRenderer3D iRenderer3D = this;
        iRenderer3D.drawLine(d, d2, d3, d4, d5, d6, 1.0f, n2);
    }

    default public void drawPlane(double d, double d2, double d3, double d4, double d5, class_2350 class_23502, boolean bl, boolean bl2, int n) {
        long l = a ^ 0x34A0FC35C930L;
        int n2 = n;
        IRenderer3D iRenderer3D = this;
        int n3 = n2;
        IRenderer3D.b("\u00e3", (Object)iRenderer3D, (double)d, (double)d2, (double)d3, (double)d4, (double)d5, (Object)class_23502, (boolean)bl, (boolean)bl2, (int)n3, (int)IRenderer3D.b("J", (int)n3, (float)1.0f, (long)-1383339336944096314L, (long)l), (long)-1381078130752661995L, (long)l);
    }

    // [decompilation] static initialiser removed: illegal in interfaces

    private static class_151 a(class_151 class_1512) {
        return class_1512 = null;
    }

    private static int a(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3 = null;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 37;
            case 2 -> 50;
            case 3 -> 41;
            case 4 -> 48;
            case 5 -> 57;
            case 6 -> 13;
            case 7 -> 26;
            case 8 -> 5;
            case 9 -> 2;
            case 10 -> 32;
            case 11 -> 44;
            case 12 -> 36;
            case 13 -> 28;
            case 14 -> 6;
            case 15 -> 29;
            case 16 -> 31;
            case 17 -> 25;
            case 18 -> 4;
            case 19 -> 40;
            case 20 -> 61;
            case 21 -> 12;
            case 22 -> 51;
            case 23 -> 1;
            case 24 -> 30;
            case 25 -> 46;
            case 26 -> 17;
            case 27 -> 45;
            case 28 -> 21;
            case 29 -> 56;
            case 30 -> 35;
            case 31 -> 39;
            case 32 -> 0;
            case 33 -> 11;
            case 34 -> 15;
            case 35 -> 19;
            case 36 -> 9;
            case 37 -> 8;
            case 38 -> 60;
            case 39 -> 42;
            case 40 -> 22;
            case 41 -> 16;
            case 42 -> 24;
            case 43 -> 23;
            case 44 -> 34;
            case 45 -> 18;
            case 46 -> 43;
            case 47 -> 10;
            case 48 -> 20;
            case 49 -> 3;
            case 50 -> 63;
            case 51 -> 27;
            case 52 -> 59;
            case 53 -> 49;
            case 54 -> 38;
            case 55 -> 47;
            case 56 -> 7;
            case 57 -> 58;
            case 58 -> 33;
            case 59 -> 52;
            case 60 -> 55;
            case 61 -> 53;
            case 62 -> 62;
            default -> 54;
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
        IRenderer3D.g[n3] = new String(cArray);
        return n3 = null;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "p3&w'wp31++xjx15+mm\tel}";
        objectArray[1] = "\u001b\"]RSc\u001b\"J\u000e_l\u0001iJ\u0010_y\u0006\u0018\u0018M\b?M";
        objectArray[2] = "ua%E\u000b)i{'\u0019\u0011=yxl\b\u00155\u007f}6E\u0018,s=0\u000e\u00178\u007fal\"+9tw'\u0019\u001c.)W";
        objectArray[3] = "^&:\u0004?8^&-X37Dm-F3\"C\u001cz\u001fjf";
        objectArray[4] = "!&\u0017\u001a\u007f7!&\u0000Fs8;m\u0000Xs-<\u001cW\u0001+ik \u000fUa-\u0010wV\r*";
        objectArray[5] = "7\u0002\u0014s\u0001]7\u0002\u0003/\rR-I\u00031\rG*8Qo\\\u0003l";
        objectArray[6] = Void.TYPE;
        IRenderer3D.g[6] = "java/lang/Void";
        objectArray[7] = "s\b\u0018wq:s\b\u000f+}5iC\u000f5} n2_h,";
        objectArray[8] = "}L&L)?aV$\u00103+qUo\u00017#wP5L::{\u0010\u0006\u000e4(sR2";
        objectArray[9] = Double.TYPE;
        IRenderer3D.g[9] = "java/lang/Double";
        objectArray[10] = Float.TYPE;
        IRenderer3D.g[10] = "java/lang/Float";
        objectArray[11] = Integer.TYPE;
        IRenderer3D.g[11] = "java/lang/Integer";
        objectArray[12] = "lx{E\u0010\\lxl\u0019\u001cSv3l\u0007\u001cFqB=_N";
        objectArray[13] = "2&Wj h.<U6:|>?\u001e'>t8:Dj3m4zB!<y8&\u001e\u0000 |*\u0019_ 7";
        objectArray[14] = Boolean.TYPE;
        IRenderer3D.g[14] = "java/lang/Boolean";
        objectArray[15] = "\u0003\b\u0015\u001e\u0005d\u0003\b\u0002B\tk\u0019C\u0002\\\t~\u001e2S\u0003]=";
        objectArray[16] = "+\f&u:X+\f1)6W1G176B66`mb";
        objectArray[17] = "(\u00079:1%(\u0007.f=*2L.x=?5=\u007f'ot";
        objectArray[18] = "a[T\u000ea\u0005}AVR{\u0011mB\u001dC|\u0002k\u0007FTz\u001c}\u0007pO\u007f\u001f||GI\u007f\u0003";
        objectArray[19] = ")qn^b\u001d)qy\u0002n\u00123:y\u001cn\u00074K.E6M";
        objectArray[20] = "!S\u0010q=\u0019!S\u0007-1\u0016;\u0018\u000731\u0003<iUmiG";
        objectArray[21] = "&3.n~R:),2dF**g#`N,/=nmW o;%bC,3g\t^B'%,2iUz\u0005mq";
        objectArray[22] = "*7";
        objectArray[23] = "b\u0005]5\t\u000eb\u0005Ji\u0005\u0001xNJw\u0005\u0014\u007f?\u0018.U";
        objectArray[24] = "*S@Hr1*SW\u0014~>0\u0018W\n~+7i\u0006U'";
        objectArray[25] = "G\u0007<;\u0003<[\u001d>g\u0019(K\u001euv\u001d M\u001b/;\u00109A[.a\u0018%[[\u001e{\u0005 \\\f\u000ea\u0018%[";
        objectArray[26] = "\"}";
        objectArray[27] = "z\u001c_\u0000\u0015Nq\u0013NOt@z\u0018J\u0015";
        objectArray[28] = "#d3\u000f\u0017sp-m\u0017n.`|+4\t2\u001axn\u0018\u001fxki/\u001b^B%zl\u0005\b8eo*Dn++e+\u0004Q%zz:~\u0007sjj.A\t\"u{TN^)ws5\u001dS }\u0015dN\u0005/|t7C\f%\u001a)3A\u0016{',,\u0011_B";
        objectArray[29] = "o\u0001q|\\ln\u0005{`,0bCt|@\u00026\u0000%'\u0014U1Xxv\u0014lqBj!,";
        objectArray[30] = "4\u0011&\u001fN\t?I(]7\u00042\n;]O\u00020\u001f*Jz\u0003(\u0017*Vo\u0002/\u0017*FP\u0003T\u001blAF_%\n-B\u0007ek\u0019n\\Q\u001f+\f(\u001d7\u00046\u0015(G\u000b\u0001=Fm'";
        objectArray[31] = "\ny4\u0000\u001b3\u00017<0\u00002\u001df5\\2`[7k\ne'^=;VZ`ZjR";
        objectArray[32] = "FnY~~i\u0015'\u0007f\u00074\u0005vATg1\u0007r>e`:\u0018eP5|'\u0013\u001f\u0000hk5G&@ryb\u007f!Ycj`FaCq=XAxRb?a\u0001b@5\u00071NoAu8?\u001fpP\u000fni\u000f`D0`8\u0010q>0h`\u0004yDp}&E\u001f\u000e?l5\u0019~]2e?\u007f/\u000edj>\u001e|\u0003m`XCx\u0001w>eFgQ>\u0007";
        objectArray[33] = "l-tHq\u00032$vG\u0010\u0004<1vL|6kw'\u0017(a=}{\u0010q_j=|Q\u0010";
        objectArray[34] = "_\u001b2X$K\u0004\u001ap\u0012\u0015\u0019\u000f\u001amir\u0013\t\u0004\t\u0012%\u001c\u0003\u0018hA(\u0015\t~";
        objectArray[35] = "K\u0007\u001a;\u0006}\u0010\u0006Xq7/\u001b\u0006EA^p\n\u001d[~P!\u0015\f!";
        objectArray[36] = ")/\u001fa\u000bYzfAyr\u0004j7\u0007Z\u0015\u0018\u00104\u0005j\n\b*;\u0019)\u0002h.9\u0014}JQn#\u0006*r\u0001!.\u0007jM\u000fp1\u0016\u0010\u001bY`!\u0002/\u0015\b\u007f0x B\u0003}8\u0019sO\nw^H \u0019\u0005v?\u001b-\u0010\u000f\u0010b\u001f/\nQ-g\u0000\u007fCh";
        objectArray[37] = "\u000fS=2k`\\\u001ac*\u0012=LK%\u001ao8Z\"d$~<\u000e\u001b$>lk6\u001c=/\u007fi\u000f\\'=(Q\bE6.*hH_$y\u0012a\u0006I7%s2\u000b@=C,6ZObzl,H\u0018Z}u=[\u001ac=o/\f\"d$~<\u000e\u001b$>lk6\u0012j(\u007f7WAg!uQ\bE6.*hH_$y\u0012oQN7{+/K\\`C,6ZObzl,H\u0018Zs\":[D; /3Q\"d$~<\u000e\u001b$>lk6\u001c=/\u007fi\u000f\\'=(Q\bE6.*hH_$y\u0012a\u0006I7%s2\u000b@=C.6\tZc~+)Y\u0013Z";
        objectArray[38] = "]i\u00131P!\u000e M))z\tw\u0015&)*[q\t{\u0016m\u000ew\u000b@\u0013m\u001e(O<L}\n't|N/\u001c!IyQ\u007fU\u0018";
        objectArray[39] = "\u0017UcM+WXMlEBXF]dS\u0015\u000f\u001c\r9?|QK]8\u0006<KY\n";
        objectArray[40] = "y\u0005:c(\u0017*Ld{QJ:\u001d\"J5O&\u0019],6J-Ldl,Xztcu=KxM#o/\u001c@J:~<\u001ey\n lk&~\u00131\u007fi\u001f>\t#(Q\u0018'\u00180*hX=\ng\u00128]y\bm+!VqL]{`V?\u000ebu1I.t4#!Y:K:r>H@Dmy<@!\u0017`p6&pD6\u007f7G#I?uQ\u001a'K%+l\u001f8\u001bl\u0012";
        objectArray[41] = "1as\u001f\u0005>~y|\u0017l1`it\u0001;f:9(mR8mi(T\u0012\"\u007f>";
        objectArray[42] = "31%\fJW`x{\u00143\np)=7T\u0016\n~%\u0011^^3>?\u0003\tf4'.\u0010\u000b_t=<G3Xm,/E\n\u0018w>x}\r\u0001f-zDM\u001btzBCT\ngx{\u0003N\u00180@|\u001a_\u000b2y<\u0000M\\\n)s\rL\u001c5'\"\u0012]fcq2\u0002IYm -\u00133V:+/\u001bR\u00057\"%}\u0003Va-$\u001cP[h'BATYry\u007fDK\t;@";
        objectArray[43] = "=I\u0006C53n\u0000X[Ln~Q\u001ei,k|UaX+`cB\u000f\b7}h8_U o<\u0001\u001fO28\u0004\u0006\u0006^!:=F\u001cLv\u0002:_\r_t;zE\u001f\bLk5H\u001eHsedW\u000f2%3tG\u001b\r+bkVa\u0002|ii^\u0000Qq`c8Q\u0002'obY\u0002\u000f.e\u0004\u0004\u0006\r4;9\u0001\u0019]}\u0002";
        objectArray[44] = "\u007f<BQ$p,u\u001cI]-<$Zd<'+M\u001bG1,~t[]#{FsBL0y\u007f3X^gAx*IMex80[\u001a]\u007f!!H\u0018d?;3\u001f c&* \u001d\u0019#<8w%\u001e:-+u\u001c^ ?|M\u001aOe: 7ZZ#{F}\u0015K0''.\u0018B:Av}NM; %pGG]}!r]\u0019`x>\"\u0014 ";
        objectArray[45] = "\u0003gF\u0010\u0017(\u0012&EQ-<\u0003!@\u0006A\u000eTf\u001bX\u0012YP:L\f\u0015`\u0010 ^[-";
        objectArray[46] = "\u0017M[s<[\u0016IQoL\f\u0016\u001eZx\u001b[LI\u0004\u0014r\u0005\u001b\u001e\u0006-2\u001f\tI";
        objectArray[47] = "08&\u007fO\r1<,c?Q=z#\u007fSca6r\u0018\u0001S<k{!AI.<C&XX=>zfBJj\u0006}\u007fSYh?=eA\u000ePf}}XDigywD4";
        objectArray[48] = ";3{\u0003l\u0003hz%\u001b\u0015^x+c6tToB\"\u0015y_:{b\u000fk\b\u0002|{\u001ex\n;<a\f/2<%p\u001f-\u000b|?bH\u0015\fe.qJ,L\u007f<&r+Un/$KkO|x\u001cLr^oz%\fhL8B#\u001d-Id8c\bk\b\u0002r,\u0019xTc!!\u0010r2>%#\n,\u000f;:sC\u0015";
        objectArray[49] = "z|g;\u0002\u00045dh3k\u000b+t`%<\\q$>IU\u0002&t<p\u0015\u00184#";
        objectArray[50] = "!a,\u001c5~ e&\u0000E\",#)\u001c)\u0010x`xG|G\u007f8%\u0016}~?\"7AE";
        objectArray[51] = "\u00034ja \u0017X5(+\u0011LO-5zwFy65|k+\u0002a:vwJQl3|\u0011";
        objectArray[52] = "U\u0013R\u000f\u001e\u0011\u0006Z\f\u0017gL\u0016\u000bJ:\u0006F\u0001b\u000b\u0019\u000bMT[K\u0003\u0019\u001al\\R\u0012\n\u0018U\u001cH\u0000] R\u0005Y\u0013_\u0019\u0012\u001fKDg\u001e\u000b\u000eXF^^\u0011\u001c\u000f~YG\u0000\u000f\rG\u0019]\u0012X5@\u0000L\u0001Z\f\u0000\u001a^Vb\u0005N\fM\n\u0003VC\u0005Gl^RA\u001f\u0019Q[M\u0011V ";
        objectArray[53] = "\u001faZ`_m\u001eeP|/:\u001e2[kxmDe\u0006\u0007\u00113\u00132\u0007>Q)\u0001e";
        objectArray[54] = "Gvv\u0007Z\u001e\u0014?(\u001f#C\u0004nn<D_~ml\f[ODbpOS/@`}\u001b\u001b\u0016\u0000zoL#FOwn\f\u001cH\u001eh\u007fvJ\u001e\u000exkIDO\u0011i\u0011IL\u0017\u0005ak\tYQD\u0007!FHB\u0018frKAH~7!\u001dNI\u001fd,\u0014D/B`.\u000e\u001a\u0012G\u007f~G#";
        objectArray[55] = ";\u0000y\r\u001d]*AzL'I;F\u007f\u001bK{k\n%M'Lh_x\f\u001eMlUd|";
        objectArray[56] = "\u0017]I-LG\u0006\u001cJlvS\u0017\u001bO;\u001aa@\\\u0014eF6D\u0000C1N\u000f\u0004\u001aQfv";
        objectArray[57] = "0%q\u001b\u001c41!{\u0007lh=gt\u001b\u0000Zi$%G]\rn|x\u0011T4.fjFl";
        objectArray[58] = "Z7tcL\u0017\rws\"-L[{y?A~\f<!`\u0015)\fzch\u0016USjwg-";
        objectArray[59] = "d\u00157cb=7\\i{\u001bf0\u000b1t\u001b6b\r-)$q7\u000b/\u0012!q'Tkn~a3[P)b3,\\,.&0bdlu$tdYijt=]";
        objectArray[60] = "(7Og\u000em1<G#>3; \u0017}W0A|FpS2 /KyYT";
        objectArray[61] = "X_\u000fW\u0006|\u000b\u0016QO\u007f!\u001bG\u0017l\u0018=a\u0010\u000fJ\u0012uXP\u0015XEM_I\u0004KGt\u001fS\u0016\u001c\u007fs\u0006B\u0005\u001eF3\u001cPR&A*\rCP\u001f\u00010\u001f\u0014h\u0018\u0018!\f\u0016QX\u00023[.VA\u0013 Y\u0017\u0016[\u0001waGYV\u00007^I\bI\u0011M\b\u001f\u0018Y\u0005r\u0006N\u0007H\u007fr\u000e\u0016\u0013@\u00052\u001bPR&O}\nC\u000eG\u001cp\u0003Ih\u0016O&\fH\tEB/\u0006.TA@5X\u0013Q^\u0010|a";
        objectArray[62] = "\t\u0018\rX\bEN\u001cZ1\u0000\u001b\u001cCZfPAI\u0017\f1U\u0003NV\u000eMRGM\u0018";
        objectArray[63] = "9er?\u0016?+0t\"zn\f*p;\u0011\"\u0012<ik\u001c/+yt&\u001c/</x)\u0006n<2k*V\u000e6/|,\u0006#03\u0011)\u001e(75!{\u001e$.";
        objectArray[64] = "l\fu\u001cb|?E+\u0004\u001b!/\u0014m'|=U\u0017o\u0017c-o\u0018sTkM<Lb\u0012ar2\u001d}\u0003\u001b$d\rm\u0017$*5\u0012|m+}>\u0010t\fxp7\u001a\u0012]+&8\u001bs\u000e&/2}.\n$5l@+\u0015t|U";
        objectArray[65] = "+x\tRR\u0019uq\u000b]3\u0015wu\u000f]dB)'P1X\u0004p(\u0015]SJx";
        objectArray[66] = "M\\#9\u0002\u0014\bUs4m\u0018\u001b'/>\u000f\u001e\u0011Eq7\r\u0011";
        objectArray[67] = "8Jr}>,)\u000bq<\u000488\ftkh\noK/6=]k\u0017xa<d+\rj6\u0004";
        objectArray[68] = "\u0004I/V\f0W\u0000qNumGQ7~\bhQ8v@\u0019l\u0005\u00016Z\u000b;=\u0006/K\u00189\u0004F5YO\u0001\u0003_$JM8CE6\u001du?ZT%\u001fL\u007f@Fr'KfQUp\u001e\u000b|C\u0002H\u0019\u0012mP\u0000qY\b\u007f\u00078v@\u0019l\u0005\u00016Z\u000b;=\u0006/K\u00189\u0004F5YO\u0001\u0003_$JM8CE6\u001du?ZT%\u001fL\u007f@Fr'KfQUp\u001e\u000b|C\u0002H\u0019\u0012mP\u0000qY\b\u007f\u00078x\u0017\u001el[Y+\u001a\u0017f=\u0004/\u0018\r8\u0000\u00010HD\u0001";
        objectArray[69] = "<W:(|p=S04\f'=\u0004;#[pgSdO2.0\u0004gvr4\"S";
        objectArray[70] = "\tu\fz(\u0000RtN0\u0019[ElSa\u007fQ8y\u0006pfF\u0007wWow<";
        objectArray[71] = "?\u0006P\u0007NslO\u000e\u001f7+\u0006\u0018\\\u0012\u0007yb\u0018\rN\u000eBi\u001cSF\f&iM\u000fO7";
        Object[] objectArray2 = objectArray;
        objectArray[72] = ">u,\u0013H\u0005-*lYy\b/|w\u0012\u0001\u001d/xw\u0002\bte%z\u0004\u001f\u00156(s\u000eyK:-j\u000f\u0003\u000b/k+iID>xw\b\u001aI7r\u0011";
    }

    private static Class b(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IRenderer3D.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                IRenderer3D.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = IRenderer3D.a(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IRenderer3D.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = IRenderer3D.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = IRenderer3D.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IRenderer3D.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IRenderer3D.a(clazz3, string2, clazz2)) != null) {
                    IRenderer3D.f[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IRenderer3D.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IRenderer3D.f[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IRenderer3D.b(1942096104061660L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2 = null;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method = null;
        }
        return null;
    }

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IRenderer3D.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IRenderer3D.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = IRenderer3D.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = IRenderer3D.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IRenderer3D.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IRenderer3D.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        IRenderer3D.f[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IRenderer3D.b(1942096104061660L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IRenderer3D.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IRenderer3D.f[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IRenderer3D.b(1942096104061660L, 0L);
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
            if (c == 'u' || c == 'P' || c == 'r' || c == '\u00e6') {
                field = IRenderer3D.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'u' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IRenderer3D.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IRenderer3D.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/render/IRenderer3D" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IRenderer3D.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


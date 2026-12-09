/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2f
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_151;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.Render$4;
import org.rusherhack.client.impl.render.Render$18;
import org.rusherhack.local.LocalAccess;

public final class Render$9
/* [decompilation] original superclass was java.lang.Record */ 
implements class_11244 {
    private final class_8030 field209;
    private final class_11231 invoke77;
    private final float field46;
    private final float decrypt6;
    private final class_8030 string31;
    private final int field263;
    private final RenderPipeline field160;
    private final float field70;
    private final Render$4 field337;
    private final float field248;
    private final boolean field285;
    private final int field298;
    private final int field99;
    private final Matrix3x2f field419;
    private final int string154;
    private static final long a = RusherhackImpl47.a(8851800417588114870L, 8609458227311753088L, MethodHandles.lookup().lookupClass()).a(214233397028282L);
    private static final Object[] b = new Object[56];
    private static final String[] c = new String[56];

    public Render$4 string22() {
        long l = a ^ 0x1DFE8B64001DL;
        return this.field337;
    }

    @Override
    public class_8030 comp_4069() {
        long l = a ^ 0x30EC82C62629L;
        return this.field209;
    }

    private Render$9(RenderPipeline renderPipeline, class_11231 class_112312, class_8030 class_80302, class_8030 class_80303, Matrix3x2f matrix3x2f, Render$4 c_0946A5, float f, float f2, int n, boolean bl, float f3, float f4, int n2, int n3, int n4) {
        Render$9 c_3861C4;
        int n5 = n4;
        Render$9 c_3861C42 = c_3861C4 = this;
        Render$9 c_3861C43 = c_3861C4;
        Render$9 c_3861C44 = c_3861C4;
        Render$9 c_3861C45 = c_3861C4;
        Render$9 c_3861C46 = c_3861C4;
        Render$9 c_3861C47 = c_3861C4;
        Render$9 c_3861C48 = c_3861C4;
        c_3861C4.field160 = renderPipeline;
        c_3861C48.invoke77 = class_112312;
        c_3861C48.field209 = class_80302;
        c_3861C47.string31 = class_80303;
        c_3861C47.field419 = matrix3x2f;
        c_3861C46.field337 = c_0946A5;
        c_3861C46.field248 = f;
        c_3861C45.decrypt6 = f2;
        c_3861C45.string154 = n;
        c_3861C44.field285 = bl;
        c_3861C44.field46 = f3;
        c_3861C43.field70 = f4;
        c_3861C43.field99 = n2;
        c_3861C42.field263 = n3;
        c_3861C42.field298 = n5;
    }

    public Matrix3x2f field161() {
        long l = a ^ 0x12158AB97973L;
        return this.field419;
    }

    public int field586() {
        long l = a ^ 0x3051BBE4E5F3L;
        return this.field263;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$9.class, "\u0198;\u03c9;\u01f0;\u018b;\u03f7;\u0370;\u0235;\u026d;\u054f;\u0269;\u00ea;\u010d;\u013f;\u024b;\u0281", "\u0198", "\u03c9", "\u01f0", "\u018b", "\u03f7", "\u0370", "\u0235", "\u026d", "\u054f", "\u0269", "\u00ea", "\u010d", "\u013f", "\u024b", "\u0281"}, this);
    }

    public float string69() {
        long l = a ^ 0x26E7308E967EL;
        return this.decrypt6;
    }

    public float string87() {
        long l = a ^ 0x6A9C60FFD44L;
        return this.field46;
    }

    public boolean field638() {
        long l = a ^ 0x52E03C44AAC0L;
        return this.field285;
    }

    @Override
    public class_8030 comp_4274() {
        long l = a ^ 0x3D0FD23E668DL;
        return this.string31;
    }

    public float string135() {
        long l = a ^ 0x7B44C5613E69L;
        return this.field248;
    }

    @Override
    public void method_70917(class_4588 object) {
        Object object2;
        long l;
        block4: {
            block5: {
                l = a ^ 0xB57B49E9983L;
                CallSite callSite = Render$9.a("I", (long)-3787259828529627926L, (long)l);
                Render$9 c_3861C4 = object3;
                Object object3 = object;
                object = c_3861C4;
                try {
                    try {
                        object2 = object;
                        if (callSite == null) break block4;
                        if (Render$9.a("c", (Object)object2, (long)-3786769231349390697L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$9.a("I", (Object)class_1512, (long)-3787410639289182272L, (long)l);
                    }
                    Object object4 = object;
                    Object object5 = object;
                    Render$9.a("\u00f2", (Object)object4, (Object)object3, (float)(Render$9.a("c", (Object)object, (long)-3783810290579748168L, (long)l) + Render$9.a("c", (Object)object4, (long)-3785153818764761526L, (long)l)), (float)(Render$9.a("c", (Object)object5, (long)-3784995394578743360L, (long)l) + Render$9.a("c", (Object)object5, (long)-3783176166649875021L, (long)l)), (int)Render$9.a("c", (Object)object, (long)-3784005955239102191L, (long)l), (long)-3784801433372600696L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$9.a("I", (Object)class_1513, (long)-3787410639289182272L, (long)l);
                }
            }
            object2 = object;
        }
        Object object6 = object;
        Render$9.a("\u00f2", (Object)object2, (Object)object3, (float)Render$9.a("c", (Object)object6, (long)-3783810290579748168L, (long)l), (float)Render$9.a("c", (Object)object6, (long)-3784995394578743360L, (long)l), (int)Render$9.a("c", (Object)object, (long)-3784948681741735232L, (long)l), (long)-3784801433372600696L, (long)l);
    }

    public int string34() {
        long l = a ^ 0x56D835092A19L;
        return this.field298;
    }

    public int field360() {
        long l = a ^ 0x70DA135CDC46L;
        return this.field99;
    }

    public float invoke113() {
        long l = a ^ 0x3253CF7C2299L;
        return this.field70;
    }

    public int field113() {
        long l = a ^ 0x735705972D5DL;
        return this.string154;
    }

    @Override
    public final boolean equals(Object object) {
        Render$9 c_3861C4 = object2;
        Object object2 = object;
        object = c_3861C4;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$9.class, "\u0198;\u03c9;\u01f0;\u018b;\u03f7;\u0370;\u0235;\u026d;\u054f;\u0269;\u00ea;\u010d;\u013f;\u024b;\u0281", "\u0198", "\u03c9", "\u01f0", "\u018b", "\u03f7", "\u0370", "\u0235", "\u026d", "\u054f", "\u0269", "\u00ea", "\u010d", "\u013f", "\u024b", "\u0281"}, object, object2);
    }

    @Override
    public class_11231 comp_4056() {
        long l = a ^ 0x7EA42D644F5FL;
        return this.invoke77;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$9.class, "\u0198;\u03c9;\u01f0;\u018b;\u03f7;\u0370;\u0235;\u026d;\u054f;\u0269;\u00ea;\u010d;\u013f;\u024b;\u0281", "\u0198", "\u03c9", "\u01f0", "\u018b", "\u03f7", "\u0370", "\u0235", "\u026d", "\u054f", "\u0269", "\u00ea", "\u010d", "\u013f", "\u024b", "\u0281"}, this);
    }

    @Override
    public RenderPipeline comp_4055() {
        long l = a ^ 0xB8BD403347FL;
        return this.field160;
    }

    private void field221(class_4588 class_45882, float f, float f2, int n) {
        CallSite callSite;
        long l = a ^ 0x4BC40B00F29BL;
        Render$9 c_3861C4 = callSite3;
        CallSite callSite2 = callSite = Render$9.a("\u00f2", (Object)Render$9.a("\u00f2", (Object)Render$9.a("c", (Object)c_3861C4, (long)-6890239449973249702L, (long)l), (long)-6890209028360513625L, (long)l), (long)-6887671043877078708L, (long)l);
        while (Render$9.a("\u00f2", (Object)callSite2, (long)-6887506551691119314L, (long)l) != false) {
            Render$18 c_8FF65F = (Render$18)((Object)Render$9.a("\u00f2", (Object)callSite, (long)-6887398638854862229L, (long)l));
            CallSite callSite3 = Render$9.a("\u00f2", (Object)c_8FF65F, (long)-6889320014469404241L, (long)l);
            float f3 = (float)((double)f + Render$9.a("\u00f2", (Object)c_8FF65F, (long)-6888907679819785716L, (long)l) + Render$9.a("\u00f2", (Object)callSite3, (long)-6887989363226663789L, (long)l));
            float f4 = (float)((double)f2 + Render$9.a("\u00f2", (Object)callSite3, (long)-6888772711365612157L, (long)l));
            float f5 = (float)((double)f3 + Render$9.a("\u00f2", (Object)callSite3, (long)-6890079060523302281L, (long)l));
            float f6 = (float)((double)f4 + Render$9.a("\u00f2", (Object)callSite3, (long)-6888430075821626404L, (long)l));
            callSite2 = callSite;
            CallSite callSite4 = callSite3;
            float f7 = ((float)Render$9.a("\u00f2", (Object)callSite4, (long)-6890390643007309727L, (long)l) + 0.5f) / (float)Render$9.a("c", (Object)c_3861C4, (long)-6888281941903997401L, (long)l);
            float f8 = ((float)Render$9.a("\u00f2", (Object)callSite4, (long)-6888704271470673753L, (long)l) + 0.5f) / (float)Render$9.a("c", (Object)c_3861C4, (long)-6889275936851571954L, (long)l);
            float f9 = ((float)(Render$9.a("\u00f2", (Object)callSite4, (long)-6890390643007309727L, (long)l) + Render$9.a("\u00f2", (Object)callSite3, (long)-6889185125608095436L, (long)l)) - 0.5f) / (float)Render$9.a("c", (Object)c_3861C4, (long)-6888281941903997401L, (long)l);
            float f10 = ((float)(Render$9.a("\u00f2", (Object)callSite4, (long)-6888704271470673753L, (long)l) + Render$9.a("\u00f2", (Object)callSite3, (long)-6888335031589838256L, (long)l)) - 0.5f) / (float)Render$9.a("c", (Object)c_3861C4, (long)-6889275936851571954L, (long)l);
            Render$9.a("\u00f2", (Object)Render$9.a("\u00f2", (Object)Render$9.a("\u00f2", (Object)class_45882, (Object)Render$9.a("c", (Object)c_3861C4, (long)-6887285040754441691L, (long)l), (float)f3, (float)f4, (long)-6887252428901622581L, (long)l), (float)f7, (float)f8, (long)-6887577792265161500L, (long)l), (int)n, (long)-6888584273204517632L, (long)l);
            Render$9.a("\u00f2", (Object)Render$9.a("\u00f2", (Object)Render$9.a("\u00f2", (Object)class_45882, (Object)Render$9.a("c", (Object)c_3861C4, (long)-6887285040754441691L, (long)l), (float)f3, (float)f6, (long)-6887252428901622581L, (long)l), (float)f7, (float)f10, (long)-6887577792265161500L, (long)l), (int)n, (long)-6888584273204517632L, (long)l);
            Render$9.a("\u00f2", (Object)Render$9.a("\u00f2", (Object)Render$9.a("\u00f2", (Object)class_45882, (Object)Render$9.a("c", (Object)c_3861C4, (long)-6887285040754441691L, (long)l), (float)f5, (float)f6, (long)-6887252428901622581L, (long)l), (float)f9, (float)f10, (long)-6887577792265161500L, (long)l), (int)n, (long)-6888584273204517632L, (long)l);
            Render$9.a("\u00f2", (Object)Render$9.a("\u00f2", (Object)Render$9.a("\u00f2", (Object)class_45882, (Object)Render$9.a("c", (Object)c_3861C4, (long)-6887285040754441691L, (long)l), (float)f5, (float)f4, (long)-6887252428901622581L, (long)l), (float)f9, (float)f8, (long)-6887577792265161500L, (long)l), (int)n, (long)-6888584273204517632L, (long)l);
        }
    }

    static {
        Render$9.a();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 27;
            case 1 -> 32;
            case 2 -> 51;
            case 3 -> 8;
            case 4 -> 39;
            case 5 -> 31;
            case 6 -> 0;
            case 7 -> 38;
            case 8 -> 9;
            case 9 -> 52;
            case 10 -> 53;
            case 11 -> 59;
            case 12 -> 28;
            case 13 -> 47;
            case 14 -> 57;
            case 15 -> 18;
            case 16 -> 34;
            case 17 -> 42;
            case 18 -> 11;
            case 19 -> 54;
            case 20 -> 61;
            case 21 -> 36;
            case 22 -> 48;
            case 23 -> 56;
            case 24 -> 29;
            case 25 -> 63;
            case 26 -> 21;
            case 27 -> 55;
            case 28 -> 60;
            case 29 -> 5;
            case 30 -> 7;
            case 31 -> 15;
            case 32 -> 46;
            case 33 -> 43;
            case 34 -> 16;
            case 35 -> 10;
            case 36 -> 30;
            case 37 -> 25;
            case 38 -> 45;
            case 39 -> 40;
            case 40 -> 50;
            case 41 -> 24;
            case 42 -> 12;
            case 43 -> 19;
            case 44 -> 41;
            case 45 -> 6;
            case 46 -> 3;
            case 47 -> 2;
            case 48 -> 58;
            case 49 -> 33;
            case 50 -> 44;
            case 51 -> 23;
            case 52 -> 14;
            case 53 -> 22;
            case 54 -> 13;
            case 55 -> 1;
            case 56 -> 35;
            case 57 -> 37;
            case 58 -> 62;
            case 59 -> 49;
            case 60 -> 4;
            case 61 -> 26;
            case 62 -> 17;
            default -> 20;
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
        Render$9.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "~`QO{JbzS\u0013a^ry\u0018\u0002eVt|BO`Ra~\u0018\u0013lQuwDO\u039a";
        objectArray[1] = Float.TYPE;
        Render$9.c[1] = "java/lang/Float";
        objectArray[2] = Integer.TYPE;
        Render$9.c[2] = "java/lang/Integer";
        objectArray[3] = "DomHLOXuo\u0014V[Hv$\u0005RSNs~HWW[q$\u0014[TOxxH\u04be";
        objectArray[4] = "Q\u0001\u0015x\bbM\u001b\u0017$\u0012v]\u0018\\5\u0016~[\u001d\u0006x\u0013zN\u001f\\$\u001fyZ\u0016\u0000x\u0245";
        objectArray[5] = Double.TYPE;
        Render$9.c[5] = "java/lang/Double";
        objectArray[6] = "@\u000f#\u000bl:B\u0011jhg!]\u0014<\u0016~gI";
        objectArray[7] = "\u0015;59pw\u000b3/v\u0017v\u001a(\",1p";
        objectArray[8] = "\u0018\u0017\u0012\u007f\u00143\u0013\u0018\u00030u=\u0018\u0013\u0007j";
        objectArray[9] = "*\bok\u001cp*\bx7\u0010\u007f0Cx)\u0010j72/pI!";
        objectArray[10] = "\u001b,kRUW\u00192\"1^L\u00067tOG\n\u0012=";
        objectArray[11] = "\u0015\u001fB\u001cr\u0011\u000b\u0017XS\u0010\r\f\n";
        objectArray[12] = "\u000btQ3[\u0011\u0017nSoA\u0005\u0007m\u0018~E\r\u0001hB3@\t\u0014j\u0018oL\n\u0000cD3\u01d6";
        objectArray[13] = Boolean.TYPE;
        Render$9.c[13] = "java/lang/Boolean";
        objectArray[14] = "\t:p8\u0000K\t:gd\fD\u0013qgz\fQ\u0014\u0000<&^\u0012";
        objectArray[15] = "\u0018@=QPu\u0011N>\u0018\u0013x\u0017N*\u001a\u000e~U_9\u000fXv\u0012A5Qo\u007f\u0015K5\rms\u000bJ<\u0016S\u007f";
        objectArray[16] = "=!U\u0000/Y=!B\\#V'jBB#C \u001b\u0010\u001fp\u0003b";
        objectArray[17] = "\rq~!,;\rqi} 4\u0017:ic !\u0010K;:p";
        objectArray[18] = "j2:8\u000eOv(8d\u0014[f+su\u0010S`.)8\u0015Wu,sd\u0019Ta%/8\u0266";
        objectArray[19] = "adK-sF\u0014D@\"b\ti\\S%k@\u0001";
        objectArray[20] = Void.TYPE;
        Render$9.c[20] = "java/lang/Void";
        objectArray[21] = "f,\u0019\u0000\\O?.$\t\"E5xD\u001cF\u001f4)^`I\u001f?#X\u0004\u0013\u001en9$";
        objectArray[22] = "Ek0J\u0018\u000b\u0006d9\u000by\u0176~:*^C\u000f\u0013>bLIn";
        objectArray[23] = "ow=;0\u0011u0c;B\u0417\u0004cg4z\u0002bknirr";
        objectArray[24] = "\u0002-D[f}[/y\u03c4\u0018 \r)B\u0004&`\u0006?G";
        objectArray[25] = "[rs\tp\"\u0001w(\u001c\u0014 \u000bmjv) ZqsG{>\u0002p\u0016";
        objectArray[26] = "y\u001ce\u0015VW \u001eX\u03b4(\\{Cd\u0016\u0018Yp\u0012#";
        objectArray[27] = "\u0010:\u001d+57\u0017+\u0000?PhC:\u001b5<Z\u0011~Kkm\r\u0011/\u0017?.l\u0015+JlP4E9\u00054hk\u0017z\tRifQ8\u001dj64\u00124{l,kW#Ak=vCF";
        objectArray[28] = "\u0004@glzE\u0003Qzx\u001f\u001aW@ars(\u0000\u00060,$\u007f\u0003W~kyG\\\u0005=g\u001fFQC\u007fs'\u0019\u0003\u0000s\u0015!\u0003\\Ed/&\u0012AQ\u0001";
        objectArray[29] = ",-SC0G$pS@\u0000\u001e`zQT|\u0018f\u0017\u0016Re\u0000xsLW>\u0015\u001c";
        objectArray[30] = "5\u0013\u000bVM#l\u00116\u02573so\u0015\u0007\f\u000b'-\u0003N";
        objectArray[31] = "{e!|zC!`zi\u001eG/q\u0002nn[F;|j/\u001d~o>|f'";
        objectArray[32] = "(^43\f-q\\\t\u026eru!Nw5J*s\r{";
        objectArray[33] = "'w~\u000b\u0011j~uC\u01e8o:;)=\u0002\u0016j#h$";
        objectArray[34] = "zP\u001fMD\u001c#R\"\u01bd:\u0014iR]N\u0001\u0012u]C";
        objectArray[35] = "6\u000e\nX\u0000*lT\u001b\bk\u02d4\f_\u001d\rQ9a[U\u001f[X";
        objectArray[36] = "q1\u0014~Q](3)\u0297/\u0005b EsR\u0002(7@";
        objectArray[37] = "*|'+\u0015_p&6{~\u0406\u0010-#w\u0000Lun,~A-";
        objectArray[38] = "\u001ezP4=\"Gxm\u0163Cz\rk\u00019>}G|\u0004";
        objectArray[39] = "I\u0018%MtY\n\u0017,\f\u0015\u0451rK7MyQ\u000fL}Z|<";
        objectArray[40] = "\u0001Y\u001c\u0000\u0001oBV\u0015A`\u00c7:\b\u0006\u0014ZkW\fN\u0006P\n";
        objectArray[41] = "<\n$\u001a\u0016@e\b\u0019\u017fh\u00185\u001ag\u001cPGgYk";
        objectArray[42] = "-m\u0005 <!to8\u0203By>|T-?~tkQ";
        objectArray[43] = "<\u0019;F\bw\u007f\u00162\u0007i\u00e1\u0007J)F\u0005\u007fzMcQ\u0000\u0012";
        objectArray[44] = "*>\u001fuLCi1\u00164-\u04da\u0011m\ruAKljGbD&";
        objectArray[45] = "]9#te2\u001e6*5\u0004\u0384fh9`>6\u000blqr4W";
        objectArray[46] = "\f*\u001ct1\r\u000b;\u0001`TR_*\u001aj8`\tgF4i7\u000b'\u0004a9J\fm\u0013dT\tN0\u0003hn\u000e_-\u0017\r";
        objectArray[47] = "|p\u0003Wq\u0014%r>\u01cf\u000fD`.@^v\u0014xoY";
        objectArray[48] = "\u0006\u0011THGJ_\u0013i\u056f9\u0012\u0015\u0000\u0005ED\u0015_\u0017\u0000";
        objectArray[49] = "O`/9X|\u0014z727\u00f3\u007f(s!I\"G .!J\u0012";
        objectArray[50] = "P!OUN\u0013\t#r\u023f0LN(\u000bP\nK_5\u001f5\t\u0019M0\u0014\rVK\u000e<r\f[\rL(JS\tN@NKDN\u001e_3L\u000eY\u001b2#KZJ\tU3C[^r";
        objectArray[51] = "Y\u0018Vy_a\u001a\u0017_8>\u01d5bILm\u0004e\u000fM\u0004\u007f\u000e\u0004";
        objectArray[52] = "H4q\u0010w\u0017\u000b;xQ\u0016\u055fsgc\u0010z\u001f\u000e`)\u0007\u007fr";
        objectArray[53] = "oCpP%Q6AM\u00d2[\tfS3VcV4\u0010?";
        objectArray[54] = "N\u00118.\fv\u0017\u0013\u0005\u0336r'T\u0018e!\u001c|N\u0000n";
        Object[] objectArray2 = objectArray;
        objectArray[55] = ":j0F]\u001ech\r\u0243#F3zs@\u001b\u0019a9\u007f";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$9.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$9.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$9.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$9.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$9.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$9.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$9.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$9.a(clazz3, string2, clazz2)) != null) {
                    Render$9.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$9.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$9.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$9.b(573028412192402L, 0L);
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
        Method method = Render$9.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$9.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$9.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = Render$9.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$9.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$9.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$9.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$9.b(573028412192402L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$9.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$9.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$9.b(573028412192402L, 0L);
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
            if (c == 'c' || c == '\u00fd' || c == 'S' || c == '\u00c2') {
                field = Render$9.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$9.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$9.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$9.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


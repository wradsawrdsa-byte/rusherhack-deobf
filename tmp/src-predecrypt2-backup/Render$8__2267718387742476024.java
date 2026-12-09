/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Quaternionf
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_10444;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11659;
import net.minecraft.class_11683;
import net.minecraft.class_11785;
import net.minecraft.class_11791;
import net.minecraft.class_12075;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_327;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5481;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.Render$21;
import org.rusherhack.client.impl.render.RenderImpl6;
import org.rusherhack.local.LocalAccess;

public final class Render$8
implements class_11785 {
    private final class_11785 string69;
    public final /* synthetic */ RenderImpl6 field79;
    private static final long a = RusherhackImpl47.a(5000298765715147067L, -4119292274519427217L, MethodHandles.lookup().lookupClass()).a(189943043652705L);
    private static final Object[] b = new Object[54];
    private static final String[] c = new String[54];

    @Override
    public void method_73484(class_4587 class_45872, class_1921 class_19212, class_1087 class_10872, float f, float f2, float f3, int n, int n2, int n3) {
        long l = a ^ 0x4CE5E629E84L;
        int n4 = n3;
        Render$8 c_36600A = this;
        Render$8.a("B", (Object)Render$8.a("\u00f2", (Object)c_36600A, (long)-2045028220877550005L, (long)l), (Object)class_45872, (Object)class_19212, (Object)class_10872, (float)f, (float)f2, (float)f3, (int)n, (int)n2, (int)n4, (long)-2046513881433838348L, (long)l);
    }

    @Override
    public void method_73486(class_4587 class_45872, class_10017.class_10018 object) {
        long l = a ^ 0x6852C2ED5D79L;
        Render$8 c_36600A = object2;
        Object object2 = object;
        object = c_36600A;
        Render$8.a("B", (Object)Render$8.a("\u00f2", (Object)object, (long)2333978651004898742L, (long)l), (Object)class_45872, (Object)object2, (long)2334503710633720305L, (long)l);
    }

    @Override
    public void method_73481(class_4587 class_45872, class_2680 class_26802, int n, int n2, int n3) {
        long l = a ^ 0x64530F8B2E2EL;
        int n4 = n3;
        Render$8 c_36600A = this;
        Render$8.a("B", (Object)c_36600A.string69, (Object)class_45872, (Object)class_26802, (int)n, (int)n2, (int)n4, (long)5996307346936069786L, (long)l);
    }

    @Override
    public void method_73488(class_4587 class_45872, class_10017 class_100172, Quaternionf object) {
        long l = a ^ 0x1EE10B186F13L;
        Render$8 c_36600A = c_36600A2;
        Render$8 c_36600A2 = object;
        object = c_36600A;
        Render$8.a("B", (Object)Render$8.a("\u00f2", (Object)object, (long)1299714572034981852L, (long)l), (Object)class_45872, (Object)class_100172, (Object)c_36600A2, (long)1301006177608592294L, (long)l);
    }

    @Override
    public void method_74315(class_11659.class_11947 object) {
        long l = a ^ 0xBA591ACFCD3L;
        Render$8 c_36600A = object2;
        Object object2 = object;
        object = c_36600A;
        ((Render$8)object).string69.method_74315((class_11659.class_11947)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void method_73483(class_4587 class_45872, class_1921 class_19212, class_11659.class_11660 object) {
        Object object2;
        class_1921 class_19213;
        class_4587 class_45873;
        class_11785 class_117852;
        block6: {
            block5: {
                RenderImpl6 c_A9D0D1;
                block4: {
                    long l = a ^ 0x1C0D0F6C3A10L;
                    String string = Render$21.field582();
                    Render$8 c_36600A = object3;
                    Object object3 = object;
                    object = c_36600A;
                    try {
                        try {
                            class_117852 = ((Render$8)object).string69;
                            class_45873 = class_45872;
                            c_A9D0D1 = ((Render$8)object).field79;
                            if (string == null) break block4;
                            if (!c_A9D0D1.field429) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw Render$8.a(class_1512);
                        }
                        c_A9D0D1 = ((Render$8)object).field79;
                    }
                    catch (class_151 class_1513) {
                        throw Render$8.a(class_1513);
                    }
                }
                class_19213 = c_A9D0D1.field176(class_19212);
                object2 = object3;
                break block6;
            }
            class_19213 = class_19212;
            object2 = object3;
        }
        class_117852.method_73483(class_45873, class_19213, (class_11659.class_11660)((Object)((class_4587)((Object)((class_1921)((Object)((class_11659.class_11660)object2)))))));
    }

    @Override
    public void method_73482(class_4587 class_45872, @Nullable class_243 class_2432, int n, class_2561 class_25612, boolean bl, int n2, double d, class_12075 object) {
        long l = a ^ 0x1AAFA3B87521L;
        Render$8 c_36600A = object2;
        Object object2 = object;
        object = c_36600A;
        Render$8.a("B", (Object)Render$8.a("\u00f2", (Object)object, (long)593217081729295854L, (long)l), (Object)class_45872, (Object)class_2432, (int)n, (Object)class_25612, (boolean)bl, (int)n2, (double)d, (Object)object2, (long)592389809357655517L, (long)l);
    }

    @Override
    public <S> void method_73490(class_3879<? super S> class_38792, S s, class_4587 class_45872, class_1921 class_19212, int n, int n2, int n3, @Nullable class_1058 class_10582, int n4, @Nullable class_11683.class_11792 object) {
        long l = a ^ 0x77145719E811L;
        Render$8 c_36600A = object2;
        Object object2 = object;
        Object object3 = object = c_36600A;
        Render$8.a("B", (Object)Render$8.a("\u00f2", (Object)object3, (long)-7706301611575912687L, (long)l), (Object)((Render$8)object3).string69, class_38792, s, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (int)n3, (Object)class_10582, (int)n4, (Object)object2, (long)-7707324298085353486L, (long)l);
    }

    @Override
    public void method_73478(class_4587 class_45872, float f, float f2, class_5481 class_54812, boolean bl, class_327.class_6415 class_64152, int n, int n2, int n3, int n4) {
        long l = a ^ 0x132F30C5BB69L;
        int n5 = n4;
        Render$8 c_36600A = this;
        Render$8.a("B", (Object)Render$8.a("\u00f2", (Object)c_36600A, (long)-4146814381715952730L, (long)l), (Object)class_45872, (float)f, (float)f2, (Object)class_54812, (boolean)bl, (Object)((Object)class_64152), (int)n, (int)n2, (int)n3, (int)n5, (long)-4146360751966427305L, (long)l);
    }

    @Override
    public void method_73479(class_4587 class_45872, float f, List<class_10017.class_11680> object) {
        long l = a ^ 0x76B26F27192CL;
        Render$8 c_36600A = object2;
        Object object2 = object;
        object = c_36600A;
        ((Render$8)object).string69.method_73479(class_45872, f, (List<class_10017.class_11680>)((Object)((class_4587)((Object)((List)object2)))));
    }

    @Override
    public void method_73494(class_630 class_6302, class_4587 class_45872, class_1921 class_19212, int n, int n2, @Nullable class_1058 class_10582, boolean bl, boolean bl2, int n3, @Nullable class_11683.class_11792 class_117922, int n4) {
        Render$8 c_36600A;
        long l = a ^ 0x3E77D4DDC2E3L;
        int n5 = n4;
        Render$8 c_36600A2 = c_36600A = this;
        Render$8.a("B", (Object)Render$8.a("\u00f2", (Object)c_36600A2, (long)-4611687255004971549L, (long)l), (Object)c_36600A2.string69, (Object)class_6302, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (Object)class_10582, (boolean)bl, (boolean)bl2, (int)n3, (Object)class_117922, (int)n5, (long)-4613665639468062071L, (long)l);
    }

    @Override
    public void method_73480(class_4587 class_45872, class_811 class_8114, int n, int n2, int n3, int[] nArray, List<class_777> list, class_1921 class_19212, class_10444.class_10445 object) {
        long l = a ^ 0x590BE7D30325L;
        Render$8 c_36600A = object2;
        Object object2 = object;
        Object object3 = object = c_36600A;
        Render$8.a("B", (Object)((Render$8)object3).field79, (Object)((Render$8)object3).string69, (Object)class_45872, (Object)class_8114, (int)n, (int)n2, (int)n3, (Object)nArray, list, (Object)class_19212, (Object)object2, (long)9095358263165301403L, (long)l);
    }

    private Render$8(RenderImpl6 c_A9D0D1, class_11785 class_117852) {
        Render$8 c_36600A = class_117853;
        class_11785 class_117853 = class_117852;
        class_117852 = c_36600A;
        ((Render$8)class_117852).field79 = c_A9D0D1;
        ((Render$8)class_117852).string69 = class_117853;
    }

    @Override
    public void method_73485(class_4587 class_45872, class_11791 object) {
        long l = a ^ 0x7EC277EC1F83L;
        Render$8 c_36600A = object2;
        Object object2 = object;
        object = c_36600A;
        Render$8.a("B", (Object)Render$8.a("\u00f2", (Object)object, (long)7104960194148257612L, (long)l), (Object)class_45872, (Object)object2, (long)7105143800615858672L, (long)l);
    }

    static {
        Render$8.a();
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
            case 0 -> 15;
            case 1 -> 41;
            case 2 -> 30;
            case 3 -> 32;
            case 4 -> 19;
            case 5 -> 17;
            case 6 -> 44;
            case 7 -> 55;
            case 8 -> 33;
            case 9 -> 34;
            case 10 -> 56;
            case 11 -> 60;
            case 12 -> 59;
            case 13 -> 13;
            case 14 -> 25;
            case 15 -> 20;
            case 16 -> 12;
            case 17 -> 36;
            case 18 -> 42;
            case 19 -> 0;
            case 20 -> 54;
            case 21 -> 21;
            case 22 -> 23;
            case 23 -> 27;
            case 24 -> 53;
            case 25 -> 45;
            case 26 -> 2;
            case 27 -> 52;
            case 28 -> 38;
            case 29 -> 22;
            case 30 -> 3;
            case 31 -> 1;
            case 32 -> 10;
            case 33 -> 47;
            case 34 -> 14;
            case 35 -> 57;
            case 36 -> 46;
            case 37 -> 4;
            case 38 -> 61;
            case 39 -> 35;
            case 40 -> 7;
            case 41 -> 37;
            case 42 -> 62;
            case 43 -> 6;
            case 44 -> 50;
            case 45 -> 40;
            case 46 -> 8;
            case 47 -> 48;
            case 48 -> 31;
            case 49 -> 11;
            case 50 -> 18;
            case 51 -> 16;
            case 52 -> 5;
            case 53 -> 51;
            case 54 -> 28;
            case 55 -> 29;
            case 56 -> 9;
            case 57 -> 24;
            case 58 -> 58;
            case 59 -> 26;
            case 60 -> 49;
            case 61 -> 43;
            case 62 -> 39;
            default -> 63;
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
        Render$8.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ":ao\bVV:axTZY *xJZL'[*\u0017\f\u0007a";
        objectArray[1] = "SN\u0016\u001bWtSN\u0001G[{I\u0005\u0001Y[nNtV\u0000\u0002*";
        objectArray[2] = "\u001d~nXF\u001a\u001d~y\u0004J\u0015\u00075y\u001aJ\u0000\u0000D(@\u0013C";
        objectArray[3] = Integer.TYPE;
        Render$8.c[3] = "java/lang/Integer";
        objectArray[4] = Void.TYPE;
        Render$8.c[4] = "java/lang/Void";
        objectArray[5] = "i]i[w\u000fuGk\u0007m\u001beD \u0016i\u0013cAz[l\u0017vC \u0007`\u0014bJ|[\u0495";
        objectArray[6] = "\u0001OBS\u0004\u000b\u001dU@\u000f\u001e\u001f\rV\u000b\u001e\u001a\u0017\u000bSQS\u001f\u0013\u001eQ\u000b\u000f\u0013\u0010\nXWS\u018c";
        objectArray[7] = Boolean.TYPE;
        Render$8.c[7] = "java/lang/Boolean";
        objectArray[8] = "\"\u0010!\u0003\u0019R\"\u00106_\u0015]8[6A\u0015H?*d\u0014F\n";
        objectArray[9] = "%\u001c\u0002H\u0017|%\u001c\u0015\u0014\u001bs?W\u0015\n\u001bf8&GWL r]\u0015\n\u001bf8&GWL#{";
        objectArray[10] = "`O5S4\u0001`O\"\u000f8\u000ez\u0004\"\u00118\u001b}upHh";
        objectArray[11] = "\t6K':#\u0015,I{ 7\u0005/\u0002j$?\u0003*X'!;\u0016(\u0002{-8\u0002!^'\u0161";
        objectArray[12] = "\u000b0I\n\u001e\u0010\u0000?XEc\b\u00138Q\f";
        objectArray[13] = "Zb}z$%Zbj&(*@)j8(?GX?gy";
        objectArray[14] = "rX[3R\u001frXLo^\u0010h\u0013Lq^\u0005ob\u001e-\nN";
        objectArray[15] = "4\u0013b4$V4\u0013uh(Y.Xuv(L))'+\u007f\u0007iRuv(L))'+~\u0006h";
        objectArray[16] = "l<N$\u001b\u0017l<Yx\u0017\u0018vwYf\u0017\rq\u0006\u000b;AG3";
        objectArray[17] = "duz\u0007Gndum[Ka~>mEKtyO6\u0018\u001b";
        objectArray[18] = "0m";
        objectArray[19] = "\u0010=\r\u001aml\u000e5\u0017U\u000fp\t(";
        objectArray[20] = "e2CGt\fe2T\u001bx\u0003\u007fyT\u0005x\u0016x\b\u0006Y-Q?sT\u0005x\u0016x\b\u0006Y-Q>";
        objectArray[21] = Float.TYPE;
        Render$8.c[21] = "java/lang/Float";
        objectArray[22] = "\u0003I\u0006\u001f\u0000j\u0003I\u0011C\fe\u0019\u0002\u0011]\fp\u001esG\u0005U2";
        objectArray[23] = "L<\u0006UAhL<\u0011\tMgVw\u0011\u0017MrQ\u0006AI\u001b%A5\u0013\b_^\u0014mCN";
        objectArray[24] = "OtRw\u0014\bOtE+\u0018\u0007U?E5\u0018\u0012RN\u0017iIP\u00165E5\u0018\u0012RN\u0017iIP\u0019";
        objectArray[25] = "[?xTux[?o\bywAto\u0016ybF\u0005=K.$\f~o\u0016ybF\u0005=K!%\u0002";
        objectArray[26] = "4\u001ev\u0012g24\u001eaNk=.UaPk()$3\f2l";
        objectArray[27] = "_\u0015 \u007fxE_\u00157#tJE^7=t_B/fe&";
        objectArray[28] = "s.;?\u000b[s.,c\u0007Tie,}\u0007An\u0014}$P\u0003";
        objectArray[29] = Double.TYPE;
        Render$8.c[29] = "java/lang/Double";
        objectArray[30] = "\u001fyR<Ur\u001fyE`Y}\u00052E~Yh\u0002C\u0017 \b,D";
        objectArray[31] = "}%Sf\u0003P}%D:\u000f_gnD$\u000fJ`\u001f\u0016x^\b$";
        objectArray[32] = "9p\u007f4'\u0017;n6K8\u0019\"gjt$\u00178d";
        objectArray[33] = "OC@(\u0000\\OCWt\fSU\bWj\fFRy\u0007>Z\f";
        objectArray[34] = "QEKQ;\nZJZ\u001eZ\u0004QA^D";
        objectArray[35] = "h\u0002 \u0000,\u001b;T%\u0007P\u0463TY%\u00069\u001fe\u0015!\u0019!";
        objectArray[36] = "i}0&Ih;~;\u001aTg.&lvf5iz;#13nwveTq<%b\u001a\bd?8o'Hq9*\u000b \r7cz2pKl0F1&\f;n\u007fa`WhR|7'\u00006k,q|S\nix;wL:5|rc1";
        objectArray[37] = "\u0005',\rl/W$'1q B|p]Cr\u0005 '\n\u0014t\u0002-jNq6P\u007f~1)4Nm/\u000e~.\\m\u0017\u000f%/A|*Lu*N\u001c,\u000f$ C,p\u000bm4>";
        objectArray[38] = ",^%{s*~].Gn%k\u0005y+\\w,Y.z\u000bq+Tc8n3y\u0006wGa-u\u0019n vyn\\\u001e|5xz\u0018. 11ne";
        objectArray[39] = "l\u001aDh\u0003>>\u0019OT\u001e1+A\u00188,cl\u001dOn{ek\u0010\u0002+\u001e'9B\u0016T\u00191gK\r/\u001dg0[\u007fnGaf\u001dF>\u0001:5!\u001d+\u001d8g\u0018\u0004/\u0002bW\u001d\u0000*\u0012!fQ\u00045\n\\m\u001dBeGe=[\u00196{?<J\u0014$\u00170,\u001c\u001bT\u001fl7HE>\u001e$m\u0018\u007foEl:\\O3A%.!";
        objectArray[40] = "D]'q}#\u0016^,M`,\u0003\u0006{!R~C]%p\u0005!\u0006\u001ap)jx\u0002ZqM>\u007fO\u000ba}b{\u0006\u001f\u001c";
        objectArray[41] = "^\u0014?(5i]\u00056;^=eZ0+;4Y\b&=;TZ\t-?>h\b\u001f;?^";
        objectArray[42] = "Cqb\fL\u0015\u0011ri0Q\u001a\u0004*>\\cHCvf\u00014ND{$OQ\f\u0016)00Y\u0014A.<\bJ\nBwY\\\u0005H\u0013reOJ\u001c\u0012Jb\u000e\u0004\u001a\u0005z>\nM\u000ex";
        objectArray[43] = "\u0004\u0005*\u0013S\u0001\u0007\u0014#\u00008\u029d?OrZ\u0004D]\u001dqQ";
        objectArray[44] = "V\u0013#fS$\u0005E&a/\u0106jOb%\u0013%\b\u001da./;\u0007\f&a\u0012#Q\u000e'\u001eI/\u0003\u001b\"gVf[\u0012Y'\u0013l\u0017\u000b<eA>\u0003tdg_,RK3}M,jNe#\u001eaS\u001e#xM]PHd/\u0013d\u0000\u000e?|/gVIh\"\u00167\u0010\u0012;\u001eF1\bI`o\u00146\u0004\u001dY$\u0013`[H`tU;\bt0aW WH`aE1jOg.B Z\u0013cgV]";
        objectArray[45] = "!\u0019u,g\u001ajBj6\u0000\u057c\u0011\u0010g&dTk\\\u007f&=d";
        objectArray[46] = "^_}\u0005W\u0002\r\tx\u0002+\u018ab\u0003<F\u0017\u0003\u0000Q?M+J\u0001\u0002\u007f\u0000A\u0011\u0013Cv}\u0012GSEx\u0018P\u0015\u0001Q\u0007@R\u000b\u0013\u00008\u0017H\u0019\u00138=A\u0016J^\u0001m\u0007M\u0019b\u0002;@\u001aG[R}\u001bI{\u000bTe@\u0012\nYSi\u0014+G\u001dFn\u0000\u001a\u000b\u0019Yv}\u0017\u0004\u001cQzL[\u0000\u0003I\u0007G\u0017FS\u0004>\u0017Q\u001d\u00008n\u0002S\u0006_\u0004>\u0002A\u0017b\u0002;@\u001aG[R}\u001bI{Y\u00067\u0010VK\u0005\u0002~\u0004+";
        objectArray[47] = "$$$uB\u0004wr!r>\u01cd\u0018~'}OE')=oO}%:.|\u0006Br <|>";
        objectArray[48] = "v\u0012\u001a\u001a\u0004t%D\u001f\u001dx\u04b1JN[YDu(\u001cXRx4vD\u001d\u001d\u001dv$\u0016\tb\u0013g!J\u001c\u0000\u0013nt\u0011`XD0{IY\b\u0002k(uZ^E<vL\n\u0018\u001eoJO\\_I1s\u001f\u001a\u0004\u001a\r!\u0014\u001e\u000b\u0012g'LP\u0019xa{J\u000bZDr4\u001e\nbEt:\u0004X]\u0012n(\u0004`\u000f\u0016c4\u0007]\u000eC`#u[\\H`7E\u0007X\u0001tJ";
        objectArray[49] = "\t,D\u0018|\u0012[/O$a\u001dNw\u0018HSO\t+@\u0014\u0004I\u000e&\u0002[a\u000b\\t\u0016$i\u0013\u000bs\u001a\u001cz\r\b*\u007fIgIVrGZyJ\u000f\u0017\u0011McJTg\u0010\u001e`\r2+\u0000Zm\r\u0003g\u0004Eup]t\u0011\u001eo\u0013T(\u001fG\u0004J\u000e*N\u0018=\u001aHq\u001d$>L\u000f&C\u001dn\nTu\u007f\u001e8M\u0003+FN~\u0016P\u0017E\u00189A\u000e.\u0015^b\u00122,A\u0014i\r\u0002pE]}p";
        objectArray[50] = "-)J\u007f%g.8ClN\u014e\u0016dNw6&o7\u0018r1";
        objectArray[51] = "$r\u0012X^yvq\u0019dCvc)N\bq$$u\u0019Z&\"#xT\u001bC`q*@dIc#sOX\u0019r~8)_\u0018+r4\u0019\u0003\u001cbfI";
        objectArray[52] = "6k\r\u0010z&dh\u0006,g)q0Q@U{6l\u0006\u0010\u0002}1aKSg?c3_,?=}!\u000e\u0013h'o!6Mozw7\fC~|lP[O; hhHQ8y\r=U\u0015f!5.K\u0016?D`3\u000fHg|s-\f\u0011\u0002~1m\u0007\u0010;.w6T,8x0a\n\u0015h>k26\u0016>y<l\u000fFx\"oP\r\u00122)p`Q\u0016{=\r";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "\u0012v \u000bO\u001b@u+7R\u0014U-|[`F\u0012q+\u00077@\u0015|fHR\u0002G.r7S\u0007U!&HZ\t\u0014!\u001bRS\bOq&UWG\u0019M \t\u0007\u0014T}|\rN\u0000)";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$8.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$8.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$8.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$8.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$8.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$8.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$8.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$8.a(clazz3, string2, clazz2)) != null) {
                    Render$8.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$8.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$8.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$8.b(2435438058233099L, 0L);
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
        Method method = Render$8.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$8.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$8.a(l, l2);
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
                clazz3 = Render$8.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$8.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$8.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$8.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$8.b(2435438058233099L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$8.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$8.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$8.b(2435438058233099L, 0L);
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
            if (c == '\u00f2' || c == '\u00de' || c == 'i' || c == 'v') {
                field = Render$8.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$8.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$8.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$8.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


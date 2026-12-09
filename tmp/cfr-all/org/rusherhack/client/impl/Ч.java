/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1420
 *  net.minecraft.class_1429
 *  net.minecraft.class_1480
 *  net.minecraft.class_1501
 *  net.minecraft.class_151
 *  net.minecraft.class_1628
 *  net.minecraft.class_1676
 *  net.minecraft.class_1688
 *  net.minecraft.class_1690
 *  net.minecraft.class_3988
 *  net.minecraft.class_4836
 *  net.minecraft.class_5354
 *  net.minecraft.class_7298
 *  net.minecraft.class_9866
 */
package org.rusherhack.client.impl;

import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1420;
import net.minecraft.class_1429;
import net.minecraft.class_1480;
import net.minecraft.class_1501;
import net.minecraft.class_151;
import net.minecraft.class_1628;
import net.minecraft.class_1676;
import net.minecraft.class_1688;
import net.minecraft.class_1690;
import net.minecraft.class_3988;
import net.minecraft.class_4836;
import net.minecraft.class_5354;
import net.minecraft.class_7298;
import net.minecraft.class_9866;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.ə_0;
import org.rusherhack.client.impl.Ы;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Ч
extends Module
implements Entities {
    public final BooleanSetting ƽ;
    private final BooleanSetting º;
    private final BooleanSetting Ĩ;
    private final BooleanSetting ϳ;
    private final BooleanSetting Ǻ;
    private final BooleanSetting ϓ;
    private final BooleanSetting Ǒ;
    private final BooleanSetting ƒ;
    private final BooleanSetting մ;
    private final BooleanSetting ҧ;
    private final BooleanSetting Ɵ;
    private final BooleanSetting ǐ;
    public static Ч ҹ;
    private final BooleanSetting ý;
    private final BooleanSetting ʋ;
    private final BooleanSetting ь;
    private final BooleanSetting ց;
    private final BooleanSetting ҥ;
    private final BooleanSetting c;
    private final BooleanSetting Ƕ;
    private final BooleanSetting ž;
    private final BooleanSetting ϴ;
    private final BooleanSetting Ԡ;
    private final BooleanSetting ң;
    public final NumberSetting<Float> ѓ;
    private final BooleanSetting Ŋ;
    private final BooleanSetting Я;
    private final BooleanSetting ʓ;
    private final BooleanSetting Ȉ;
    private final BooleanSetting Ѝ;
    private final BooleanSetting Ӄ;
    private final BooleanSetting ϼ;
    private final BooleanSetting ɺ;
    private final BooleanSetting Η;
    private final BooleanSetting Ώ;
    private final BooleanSetting Ě;
    private final BooleanSetting ш;
    private final BooleanSetting Ʋ;
    private final BooleanSetting Ǹ;
    private final BooleanSetting ɼ;
    private final BooleanSetting с;
    public final NumberSetting<Float> œ;
    private final BooleanSetting ќ;
    private final BooleanSetting J;
    private final BooleanSetting ƃ;
    private final BooleanSetting Ą;
    private final BooleanSetting Α;
    private final BooleanSetting պ;
    private final BooleanSetting ɧ;
    private final BooleanSetting ѭ;
    private final BooleanSetting ϰ;
    private final BooleanSetting ȁ;
    private final BooleanSetting ƅ;
    private final BooleanSetting i;
    public final NullSetting Л;
    private final BooleanSetting ө;
    private final BooleanSetting ÿ;
    private final BooleanSetting Ά;
    public final EnumSetting<Ы> а;
    private final BooleanSetting υ;
    private final BooleanSetting Ͷ;
    private final NullSetting ն;
    private final BooleanSetting ʎ;
    private final BooleanSetting ŗ;
    private final BooleanSetting Ս;
    private final BooleanSetting Ċ;
    private static final long a;
    private static final Map f;
    private static final long g;

    @Override
    public boolean isNeutralMob(class_1297 object) {
        Setting[] settingArray = ə_0.ʋ();
        Ч ч2 = ч3;
        Ч ч3 = object;
        Object object2 = object = ч2;
        if (Ч.isHostileMob((class_1297)ч3)) {
            return (3 ^ 3) != 0;
        }
        if (ч3 instanceof class_1501) {
            return 5 >> 2;
        }
        if (ч3 instanceof class_5354 || ч3 instanceof class_1628 || ч3 instanceof class_4836) {
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ŋ(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl115 : RETURN - null : trying to set 8 previously set to 9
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

    @Override
    public boolean isProjectileEntity(class_1297 object) {
        Ч ч2 = ч3;
        Ч ч3 = object;
        object = ч2;
        return ч3 instanceof class_1676;
    }

    @Override
    public boolean isVehicleEntity(class_1297 object) {
        Setting[] settingArray = ə_0.ʋ();
        Ч ч2 = ч3;
        Ч ч3 = object;
        object = ч2;
        if (ч3 instanceof class_1688 || ч3 instanceof class_1690) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isPassiveMob(class_1297 object) {
        Setting[] settingArray = ə_0.ʋ();
        Ч ч2 = ч3;
        Ч ч3 = object;
        Object object2 = object = ч2;
        if (Ч.isHostileMob((class_1297)ч3)) {
            return (2 & 5) != 0;
        }
        if (ч3 instanceof class_1501) {
            return (3 ^ 3) != 0;
        }
        if (ч3 instanceof class_1429 || ч3 instanceof class_1480 || ч3 instanceof class_9866 || ч3 instanceof class_3988 || ч3 instanceof class_7298 || ч3 instanceof class_1420) {
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean isHostileMob(class_1297 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl220 : ALOAD_0 - null : trying to set 6 previously set to 7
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

    public Ч() {
        super(CommandUtils.$("\bO9H9H(R"), Scrollbar.$("\rS H<S\"+R:U:EnL<Y(Y<Y _+O"), ModuleCategory.CLIENT);
        Ч ч2 = this;
        this.ϴ = new BooleanSetting(CommandUtils.$("@>R$W(R"), (3 & 5) != 0);
        Ч ч3 = this;
        ч2.ɼ = new BooleanSetting(Scrollbar.$("P\"]7O"), 5 >> 2);
        Ч ч4 = this;
        this.ϰ = new BooleanSetting(CommandUtils.$("\fY\"M\"U!R"), 5 >> 2);
        Ч ч5 = this;
        this.ϳ = new BooleanSetting(Scrollbar.$("\f]:O"), (3 & 5) != 0);
        Ч ч6 = this;
        this.υ = new BooleanSetting(CommandUtils.$("@ D!R"), 3 >> 1);
        Ч ч7 = this;
        this.ƃ = new BooleanSetting(Scrollbar.$("\rT'_%Y O"), 5 >> 2);
        Ч ч8 = this;
        this.ƒ = new BooleanSetting(CommandUtils.$("N:R"), (2 ^ 3) != 0);
        Ч ч9 = this;
        this.Ȉ = new BooleanSetting(Scrollbar.$("z!D+O"), (4 ^ 5) != 0);
        Ч ч10 = this;
        this.ց = new BooleanSetting(CommandUtils.$("n.D!N9R"), 3 >> 1);
        Ч ч11 = this;
        this.Ս = new BooleanSetting(Scrollbar.$("] X/O"), 3 >> 1);
        Ч ч12 = this;
        this.Α = new BooleanSetting(CommandUtils.$("H*R"), 5 >> 2);
        Ч ч13 = this;
        this.º = new BooleanSetting(Scrollbar.$("n/^,U:O"), (3 & 5) != 0);
        Ч ч14 = this;
        this.ʓ = new BooleanSetting(CommandUtils.$("r%D(Q"), (2 ^ 3) != 0);
        Ч ч15 = this;
        this.Ѝ = new BooleanSetting(Scrollbar.$("h;N:P+O"), (3 & 5) != 0);
        Ч ч16 = this;
        this.Ώ = new BooleanSetting(CommandUtils.$("w$M!@*D?R"), (2 ^ 3) != 0);
        Ч ч17 = this;
        this.ϼ = new BooleanSetting(Scrollbar.$("S<O+O"), (2 ^ 3) != 0);
        Ч ч18 = this;
        this.Ͷ = new BooleanSetting(CommandUtils.$("e\"O&D4R"), (2 ^ 3) != 0);
        Ч ч19 = this;
        this.Ǻ = new BooleanSetting(Scrollbar.$("q;P+O"), 5 >> 2);
        Ч ч20 = this;
        this.Ǹ = new BooleanSetting(CommandUtils.$("M,L,R"), (3 & 5) != 0);
        Ч ч21 = this;
        this.Ӄ = new BooleanSetting(Scrollbar.$("l/N<S:O"), (4 ^ 5) != 0);
        Ч ч22 = this;
        this.ý = new BooleanSetting(CommandUtils.$("n.D,O$B"), (2 ^ 3) != 0);
        Ч ч23 = this;
        this.J = new BooleanSetting(Scrollbar.$("M;U*O"), (3 & 5) != 0);
        Ч ч24 = this;
        this.Ě = new BooleanSetting(CommandUtils.$("D8U?@!R"), (2 ^ 3) != 0);
        Ч ч25 = this;
        this.ң = new BooleanSetting(Scrollbar.$("\fY+O"), (4 ^ 5) != 0);
        Ч ч26 = this;
        this.Ά = new BooleanSetting(CommandUtils.$("N!W(R"), 3 >> 1);
        Ч ч27 = this;
        this.պ = new BooleanSetting(Scrollbar.$("N!R\tS\"Y#O"), 3 >> 1);
        Ч ч28 = this;
        this.ʎ = new BooleanSetting(CommandUtils.$("\bO)D?L(O"), (4 ^ 5) != 0);
        Ч ч29 = this;
        this.ь = new BooleanSetting(Scrollbar.$("S#^'YU)Q+R"), (4 ^ 5) != 0);
        Ч ч30 = this;
        this.c = new BooleanSetting(CommandUtils.$("N!@?c(@?R"), (2 ^ 3) != 0);
        Ч ч31 = this;
        this.ɧ = new BooleanSetting(Scrollbar.$("S=H'P+O"), (3 & 5) != 0);
        Ч ч32 = this;
        this.Ĩ = new BooleanSetting(CommandUtils.$("{\"L/H(R"), (3 & 5) != 0);
        Ч ч33 = this;
        this.ÿ = new BooleanSetting(Scrollbar.$("\rN+Y>Y<O"), (3 & 5) != 0);
        Ч ч34 = this;
        this.Ɵ = new BooleanSetting(CommandUtils.$("S(D=D?R"), (4 ^ 5) != 0);
        Ч ч35 = this;
        this.ш = new BooleanSetting(Scrollbar.$("o>U*Y<O"), 3 >> 1);
        Ч ч36 = this;
        this.ʋ = new BooleanSetting(CommandUtils.$("v$U%D?r&D!D9N#R"), 3 >> 1);
        Ч ч37 = this;
        this.ϓ = new BooleanSetting(Scrollbar.$("\fP/F+O"), (3 & 5) != 0);
        Ч ч38 = this;
        this.Ċ = new BooleanSetting(CommandUtils.$("M!@*D?R"), 5 >> 2);
        Ч ч39 = this;
        this.ƅ = new BooleanSetting(Scrollbar.$("j+D+O"), (3 & 5) != 0);
        Ч ч40 = this;
        this.ŗ = new BooleanSetting(CommandUtils.$("v$U.I(R"), 5 >> 2);
        Ч ч41 = this;
        this.Η = new BooleanSetting(Scrollbar.$("P'Q+O"), (2 ^ 3) != 0);
        Ч ч42 = this;
        this.Ŋ = new BooleanSetting(CommandUtils.$("H!W(S+H>I"), (4 ^ 5) != 0);
        Ч ч43 = this;
        this.с = new BooleanSetting(Scrollbar.$("{;]<X'] O"), (2 ^ 3) != 0);
        Ч ч44 = this;
        this.ќ = new BooleanSetting(CommandUtils.$("d#E(S H9D"), (2 ^ 3) != 0);
        Ч ч45 = this;
        this.ҧ = new BooleanSetting(Scrollbar.$("\tT/O:O"), 5 >> 2);
        Ч ч46 = this;
        this.Ԡ = new BooleanSetting(CommandUtils.$("I8M&D?R"), (4 ^ 5) != 0);
        Ч ч47 = this;
        this.ɺ = new BooleanSetting(Scrollbar.$("H<]7O"), (2 ^ 3) != 0);
        Ч ч48 = this;
        this.ն = new NullSetting(CommandUtils.$("`#F?XD8U?@!R"));
        Ч ч49 = this;
        this.մ = new BooleanSetting(Scrollbar.$("S\"J+O"), (4 ^ 5) != 0);
        Ч ч50 = this;
        this.Ǒ = new BooleanSetting(CommandUtils.$("N C$DH*L(O"), (2 ^ 3) != 0);
        Ч ч51 = this;
        this.ǐ = new BooleanSetting(Scrollbar.$("R*Y<Q+R"), (2 ^ 3) != 0);
        Ч ч52 = this;
        this.i = new BooleanSetting(CommandUtils.$("S\"O\nN!D R"), (2 ^ 3) != 0);
        Ч ч53 = this;
        this.ž = new BooleanSetting(Scrollbar.$("\fS=O+O"), (2 ^ 3) != 0);
        Setting[] settingArray = ə_0.ʋ();
        Ч ч54 = this;
        ч54.Ƕ = new BooleanSetting(CommandUtils.$("d#E(S\tS,F\"O"), 3 >> 1);
        Ч ч55 = this;
        this.ѭ = new BooleanSetting(Scrollbar.$("k'H&Y<O"), (2 ^ 3) != 0);
        Ч ч56 = this;
        ч55.ҥ = new BooleanSetting(CommandUtils.$("q?N'D.U$M(R"), 3 >> 1);
        Ч ч57 = this;
        this.Ą = new BooleanSetting(Scrollbar.$("o&I\"W+N\fI\"P+H"), (3 & 5) != 0);
        Ч ч58 = this;
        this.ө = new BooleanSetting(CommandUtils.$("g$S(C,M!R"), (2 ^ 3) != 0);
        Ч ч59 = this;
        this.Ʋ = new BooleanSetting(Scrollbar.$("Y&U-P+O"), (2 ^ 3) != 0);
        Ч ч60 = this;
        this.ȁ = new BooleanSetting(CommandUtils.$("c\"@9R"), 3 >> 1);
        Ч ч61 = this;
        this.Я = new BooleanSetting(Scrollbar.$("q'R+_/N:O"), 5 >> 2);
        Ч ч62 = this;
        this.Л = new NullSetting(CommandUtils.$("g,J(q!@4D?R"));
        Ч ч63 = this;
        this.ƽ = new BooleanSetting(Scrollbar.$("\n]#])Y"), 5 >> 2);
        Ч ч64 = this;
        this.а = new EnumSetting<Ы>(CommandUtils.$(" N;D D#U"), Ы.OFF);
        Ч ч65 = this;
        ((Ч)((Object)new NumberSetting<Float>((String)Scrollbar.$((String)"]*U;O"), Float.valueOf((float)5.0f), Float.valueOf((float)0.1f), Float.valueOf((float)10.0f)))).œ = NumberSetting.setVisibility(() -> {
            EnumSetting<Ы> enumSetting = this.а;
            if (Setting.getValue() == Ы.CIRCLE) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Ч ч66 = this;
        Ч ч67 = this;
        Ч ч68 = this;
        Ч ч69 = ч68;
        ((Ч)((Object)new NumberSetting<Float>((String)CommandUtils.$((String)"r=D(E"), Float.valueOf((float)1.0f), Float.valueOf((float)0.1f), Float.valueOf((float)5.0f)))).ѓ = NumberSetting.setVisibility(() -> {
            EnumSetting<Ы> enumSetting = this.а;
            if (Setting.getValue() != Ы.OFF) {
                return (3 & 5) != 0;
            }
            return false;
        });
        ҹ = this;
        NullSetting nullSetting = Ч.ҹ.Л;
        Setting[] settingArray2 = new Setting[4];
        settingArray2[3 & 4] = this.ƽ;
        settingArray2[4 ^ 5] = this.а;
        settingArray2[2] = this.œ;
        settingArray2[3] = this.ѓ;
        Setting.addSubSettings(settingArray2);
        Ч ч70 = this;
        Setting[] settingArray3 = new Setting[2 ^ 3];
        settingArray3[3 >> 2] = this.Л;
        Module.registerSettings(settingArray3);
        if (ч66 == null) {
            Setting.Ǭ(true);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 88745059372795L;
        f = new HashMap(13);
        long l = a ^ 0x8A16825975BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4015318866551232115L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}


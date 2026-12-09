/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 */
package org.rusherhack.client.impl;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_310;
import net.minecraft.class_437;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.Ā;
import org.rusherhack.client.impl.ē_0;
import org.rusherhack.client.impl.е_0;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.impl.Ӵ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class ƀ
extends ToggleableModule {
    public static ƀ ш;
    public static final BooleanSetting ʓ;
    public static final NumberSetting<Float> Ĺ;
    private static final long a;
    private static final long f;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 74753358953721L;
        long l = a ^ 0x7F9BCCB1AFC2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1967522035331690903L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Ĺ = new Ӵ(MathUtils.$("uGpC"), InputBuilder.$("wAUGSLA[^K]N]\\LjX@WBs|}\t]Z"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(1.0f));
                BooleanSetting booleanSetting = new BooleanSetting(MathUtils.$("gpJsQY^hCnH}JQIxSpCoorby@}SpR_GhC{InOyU"), (3 ^ 3) != 0);
                ʓ = BooleanSetting.setHidden(5 >> 2);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    @Override
    public void onEnable() {
        ƀ ƀ2 = iReferenceable;
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        IReferenceable iReferenceable = Ҡ.ċ();
        ƀ ƀ3 = ƀ2;
        IReferenceable iReferenceable2 = iReferenceable;
        ē_0.ʰ(Globals.mc.field_1755);
        class_310 class_3102 = Globals.mc;
        class_310.method_1507((class_437)((class_437)iReferenceable));
        ToggleableModule.toggle();
    }

    @Override
    public AbstractCommand createCommand() {
        ƀ ƀ2 = this;
        return ƀ.ѩ();
    }

    public ƀ() {
        ƀ ƀ2 = this;
        ƀ ƀ3 = ƀ2;
        super(InputBuilder.$("wE]J_na`"), MathUtils.$("uTyCrhI<EsHzO{SnC<KsBiJyU"), ModuleCategory.CLIENT);
        String[] stringArray = new String[3];
        stringArray[3 & 4] = InputBuilder.$("NA@");
        stringArray[5 >> 2] = MathUtils.$("EpOM");
        stringArray[2] = InputBuilder.$("YLZ\\");
        Module.addAliases(stringArray);
        ƀ ƀ4 = this;
        ƀ ƀ5 = ƀ4;
        int n = 2;
        ƀ ƀ6 = ƀ4;
        int n2 = 5 >> 3;
        ш = this;
        Ā ā = џ_0.ӡ();
        KeyboardKey keyboardKey = new KeyboardKey((int)f);
        BindManagerBase.setBind(this, (IKey)keyboardKey);
        Module.setNotify((boolean)ā);
        Setting[] settingArray = new Setting[џ_0.π];
        settingArray[3 >> 2] = Ĺ;
        settingArray[4 ^ 5] = ʓ;
        Module.registerSettings(settingArray);
    }

    @Override
    public boolean reset() {
        ƀ ƀ2 = this;
        boolean bl = super.reset();
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        PanelHandlerBase<?> panelHandlerBase = Ҡ.getClickGuiHandler();
        ElementHandlerBase.setDefaultPositions();
        return bl;
    }

    public ModuleCommand ѩ() {
        ƀ ƀ2 = this;
        return new е_0(ƀ2, ƀ2);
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


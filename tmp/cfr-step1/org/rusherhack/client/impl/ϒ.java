/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.URI;
import java.net.http.HttpResponse;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.impl.Έ;
import org.rusherhack.client.Ŕ;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class ϒ
extends ShortListHudElement {
    private final BooleanSetting Ɋ;
    private final Timer К;
    private int ʞ;
    private final BooleanSetting Ĵ;
    private int Ƃ;
    private static final long e = 22492941861577L;
    private static final Map p = new HashMap(13);
    private static final long q;

    public ϒ() {
        int n;
        int n2;
        ϒ ϒ2 = this;
        int n3 = 2;
        ϒ ϒ3 = ϒ2;
        ϒ ϒ4 = this;
        super(Έ.p("?'?'"));
        ϒ ϒ5 = this;
        this.Ɋ = new BooleanSetting(Notification.$("L*N9O"), (3 & 5) != 0);
        ϒ ϒ6 = this;
        ϒ5.Ĵ = new BooleanSetting(Έ.p("0#-8+>;"), (4 ^ 5) != 0);
        ϒ ϒ7 = this;
        this.К = new Timer(0L);
        ϒ4.Ƃ = n2 = -1;
        ϒ4.ʞ = n = -1;
        HudElement.setDescription(Notification.$("\fQ9@3PxW0FxM-N:F*7ExS4B!F*PxJ6jAjWPxR-F-F"));
        Setting[] settingArray = new Setting[ϒ2];
        settingArray[3 & 4] = this.Ɋ;
        settingArray[2 ^ 3] = this.Ĵ;
        IFeatureConfigurable.registerSettings(settingArray);
    }

    private void В() {
        ExecutorService executorService = Ŕ.Ò;
        ExecutorService.execute(() -> {
            ϒ ϒ2 = object;
            try {
                int n;
                int[] nArray = ϒ.ʦ();
                Object object = nArray;
                ϒ ϒ3 = ϒ2;
                Object object2 = object[3 >> 2];
                ϒ3.Ƃ = (int)object2;
                ϒ3.ʞ = n = nArray[3 >> 1];
                return;
            }
            catch (Throwable throwable) {
                ϒ ϒ4 = ϒ2;
                ILogger iLogger = HudElement.getLogger();
                String string = Notification.$("\rM9A4FxW7-S<B,FxR-F-FxO=M?W0xXh^");
                Object[] objectArray = new Object[2];
                (5 >> 3)[throwable] = Throwable.getMessage();
                objectArray[3 >> 1] = throwable;
                Object[] objectArray2 = objectArray;
                ILog.warn((String)objectArray, objectArray2);
                return;
            }
        });
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ż(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : RETURN - null : trying to set 2 previously set to 4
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

    public static int[] ʦ() {
        HttpResponse.BodyHandler<JsonObject> bodyHandler = WebUtils.ofJson(JsonObject.class);
        HttpResponse<JsonObject> httpResponse = WebUtils.sendGetRequest(URI.create(Έ.p("*>6:1pme#:+dp(p>l<!e3?'?'")), bodyHandler);
        JsonObject jsonObject = (JsonObject)HttpResponse.body();
        int[] nArray = new int[2];
        int[] nArray2 = nArray;
        int[] nArray3 = nArray;
        int n = 3 ^ 3;
        jsonObject[JsonObject.get((String)Notification.$((String)"Q=D-O9Q"))] = (JsonObject)JsonElement.getAsInt();
        int n2 = n;
        int n3 = n;
        jsonObject[JsonObject.get((String)Έ.p((String)":0#-"))] = (JsonObject)JsonElement.getAsInt();
        return 5 >> 2;
    }

    /*
     * Exception decompiling
     */
    @Override
    public class_2561[] getComponents() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl101 : ALOAD_0 - null : trying to set 5 previously set to 6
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

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = e ^ 0x484D70A8F305L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 9000358160267464763L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                q = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

    private static String e(byte[] byArray) {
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


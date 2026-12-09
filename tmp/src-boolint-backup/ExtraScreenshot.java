/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.Transferable;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.OutputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.imageio.ImageIO;
import net.minecraft.class_1011;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl43;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.WebUtils$FormBuilder;
import org.rusherhack.client.impl.Rusherhack$58;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$203;
import org.rusherhack.client.impl.events.game.EventCancellableImpl6;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ExtraScreenshot
extends ToggleableModule {
    private final BooleanSetting field75;
    private final EnumSetting<Rusherhack$203> invoke88;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public ExtraScreenshot() {
        super("ExtraScreenshot", RusherhackImpl26.field571("Upload your screenshots to the web automatically"), ModuleCategory.MISC);
        long l = a ^ 0x5F395559E166L;
        long unused0 = 0x2A1725E41B32A098L ^ l;
        long unused1 = 0x4E22BD73B6FDB37BL ^ l;
        ExtraScreenshot module_339ADB = this;
        long unused2 = 0x7D651FA16BEAE3CEL ^ l;
        this.invoke88 = new EnumSetting<Rusherhack$203>("Mode", Rusherhack$203.UPLOAD);
        ExtraScreenshot module_339ADB2 = this;
        long unused3 = 0x5019B411875C8C6EL ^ l;
        this.field75 = new BooleanSetting("ExtraScreenshot", 5 >> 2);
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.invoke88;
        settingArray[2 ^ 3] = this.field75;
        this.registerSettings(settingArray);
    }

    private static Transferable field562(BufferedImage bufferedImage) {
        return new Rusherhack$58(bufferedImage);
    }

    @Subscribe
    private void string112(EventCancellableImpl6 c_7701DF) {
        long l = a ^ 0x5B5F87B3BF26L;
        ExtraScreenshot module_339ADB = class_10112;
        class_1011 class_10112 = c_7701DF.field483();
        try {
            RusherhackImpl43.string12(() -> module_339ADB.lambda$onScreenshot$0(class_10112));
            if (!((Boolean)module_339ADB.field75.getValue()).booleanValue()) {
                c_7701DF.setCancelled((3 & 5) != 0);
            }
        }
        catch (class_151 class_1512) {
            throw ExtraScreenshot.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private /* synthetic */ void lambda$onScreenshot$0(class_1011 var1_2) {
        var2_3 = ExtraScreenshot.a ^ 87073252355443L;
        var4_4 = RusherhackImpl33.field192();
        var5_5 = this;
        try {
            block20: {
                block21: {
                    block24: {
                        try {
                            v0 = ((Rusherhack$203)var5_5.invoke88.getValue()).equals((Object)Rusherhack$203.UPLOAD);
                            if (var4_4 != 0) break block20;
                            if (!v0) break block21;
                        }
                        catch (Throwable v1) {
                            throw ExtraScreenshot.a(v1);
                        }
                        ChatUtils.print(WindowViewHandlerBase.$("Uploading screenshot to imgur..."));
                        var7_6 = null;
                        var6_9 = new ByteArrayOutputStream();
                        try {
                            block23: {
                                try {
                                    if (var1_2.method_24032((WritableByteChannel)this)) {
                                        var7_6 = var6_9.toByteArray();
                                    }
                                }
                                catch (Throwable var8_11) {
                                    block22: {
                                        try {
                                            v2 = this;
                                            if (var4_4 == 0) {
                                                if (v2 == null) break block22;
                                            }
;
                                        }
                                        catch (Throwable v3) {
                                            throw ExtraScreenshot.a(v3);
                                        }
                                        try {
                                            v2 = this;
lbl61:
                                            // 2 sources

                                            v2.close();
                                            v4 = var8_11;
                                            throw v4;
                                        }
                                        catch (Throwable var9_14) {
                                            var8_11.addSuppressed(var9_14);
                                        }
                                    }
                                    v4 = var8_11;
                                    throw v4;
                                }
                                try {
                                    if (this == null) break block23;
                                    v5 = var6_9;
                                    this.close();
                                    break block24;
                                }
                                catch (Throwable v6) {
                                    throw ExtraScreenshot.a(v6);
                                }
                            }
                            v5 = var6_9;
                        }
                        catch (Throwable var0_1) {
                            try {
                                var6_9.close();
                                v7 = var0_1;
                                if (var4_4 == 0) throw v7;
                            }
                            catch (Throwable v7) {
                                // empty catch block
                            }
                            var8_12 = v7;
                            v8 = var0_1;
                            v7 = v8;
                            v8.addSuppressed(var8_12);
                            throw v7;
                        }
                    }
                    v5.close();
                    if (var7_6 != null) {
                        var6_9 = ExtraScreenshot.d("\u00fe", (Object)var7_6, (long)1625867169649796093L, (long)var2_3);
                        var8_13 = ExtraScreenshot.d("\u00fe", (Object)URI.create(WindowViewHandlerBase.$("<enc:4c27fe7a>")), (Object)this, (long)1625888070004032398L, (long)var2_3).header(RusherhackImpl26.field571("<enc:782fb591>"), WindowViewHandlerBase.$("Client-ID 57e0280fe5e3a5e"));
                        var9_15 = ExtraScreenshot.d("\u00fe", (Object)var8_13.build(), (Object)ExtraScreenshot.d("\u00fe", JsonObject.class, (long)1628117500959729233L, (long)var2_3), (long)1628880708052128242L, (long)var2_3);
                        var9_15 = "https://i.imgur.com/" + ((JsonObject)var9_15.body()).get(RusherhackImpl26.field571("#636")).getAsJsonObject().get(WindowViewHandlerBase.$("id")).getAsString() + ".png";
                        Globals.mc.field_1774.method_1455((String)var9_15);
                        var1_2.close();
                        ChatUtils.print("Screenshot uploaded to imgur: " + (String)var9_15 + " (copied to clipboard)");
                        return;
                    }
                    return;
                }
                v0 = GraphicsEnvironment.isHeadless();
            }
            if (!v0) {
                v9 = var7_7 = File.createTempFile(RusherhackImpl26.field571("2?#564452\"94?(#"), WindowViewHandlerBase.$(".png"));
                var1_2.method_4325(v9);
                var6_10 = ImageIO.read(v9);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents((Transferable)this, (ClipboardOwner)((Transferable)((ClipboardOwner)null)));
                ChatUtils.print(RusherhackImpl26.field571("<enc:65b4a0d2>"));
                v9.delete();
                return;
            }
            ChatUtils.print(WindowViewHandlerBase.$("Copy mode is unsupported on your system."));
            return;
        }
        catch (Throwable var7_8) {
            return;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4403;
        if (c[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/ExtraScreenshot", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            ExtraScreenshot.c[n2] = ExtraScreenshot.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ExtraScreenshot.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ExtraScreenshot" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 5;
            case 1 -> 3;
            case 2 -> 27;
            case 3 -> 10;
            case 4 -> 61;
            case 5 -> 49;
            case 6 -> 62;
            case 7 -> 63;
            case 8 -> 45;
            case 9 -> 1;
            case 10 -> 11;
            case 11 -> 14;
            case 12 -> 41;
            case 13 -> 9;
            case 14 -> 36;
            case 15 -> 13;
            case 16 -> 56;
            case 17 -> 44;
            case 18 -> 7;
            case 19 -> 30;
            case 20 -> 23;
            case 21 -> 38;
            case 22 -> 55;
            case 23 -> 48;
            case 24 -> 54;
            case 25 -> 40;
            case 26 -> 52;
            case 27 -> 25;
            case 28 -> 16;
            case 29 -> 35;
            case 30 -> 15;
            case 31 -> 57;
            case 32 -> 6;
            case 33 -> 46;
            case 34 -> 20;
            case 35 -> 33;
            case 36 -> 34;
            case 37 -> 50;
            case 38 -> 47;
            case 39 -> 22;
            case 40 -> 59;
            case 41 -> 42;
            case 42 -> 39;
            case 43 -> 24;
            case 44 -> 37;
            case 45 -> 12;
            case 46 -> 17;
            case 47 -> 29;
            case 48 -> 31;
            case 49 -> 32;
            case 50 -> 2;
            case 51 -> 8;
            case 52 -> 21;
            case 53 -> 18;
            case 54 -> 51;
            case 55 -> 58;
            case 56 -> 60;
            case 57 -> 53;
            case 58 -> 0;
            case 59 -> 43;
            case 60 -> 26;
            case 61 -> 4;
            case 62 -> 28;
            default -> 19;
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
        ExtraScreenshot.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "E\bf\u0017q-Y\u0012dKk9I\u0011/Zo1O\u0014u\u0017j5Z\u0016/\u0505";
        objectArray[1] = "m\u0017\u001f\nsqq\r\u001dViea\u000eVGnvgK\u000bAupk\u000b\u001f\nDjw\b+Aupk\u000b\u001f";
        objectArray[2] = "<\u0001g\u0019[Z!\u0014??\u0007Z&\bx\u001b\u0006~8\u0016x\n\u001aU;\u0005\u007f\f";
        objectArray[3] = Boolean.TYPE;
        ExtraScreenshot.g[3] = "java/lang/Boolean";
        objectArray[4] = "HTb.3\bGA:\u001aO/";
        objectArray[5] = "F]\b{T\fMR\u00194)\u0014^U\u0010}";
        objectArray[6] = "\f>,u\u00194\u00006->P<\u001c>/u4(\u0000?\u00047\u001b6\n?5";
        objectArray[7] = "\u0006wQ!\t\u0019\u001amS}\u0013\r\nn\u0018l\u0017\u0005\fkB!\u0012\u0001\u0019i\u0018\u028d";
        objectArray[8] = "H6a a\u000bC9po\u0000\u0005H2t5";
        objectArray[9] = "Q<G\u00050}M&EY*i]%\u000eH-z[`SN6|W G\u0005\u0011mJ:IE%";
        objectArray[10] = "\u000f|ag\u001b=\n3U\u007fA1$oegL\u001b\u0010igsA\u0007\u0011orgX";
        objectArray[11] = Void.TYPE;
        ExtraScreenshot.g[11] = "java/lang/Void";
        objectArray[12] = "|\u0010f;p8`\ndgj,p\t/vn$v\fu;c=zLt|,:z\fezucD\u000boqm:E\u000bdbJ,}\u0006mpp\u000fr\u0011d";
        objectArray[13] = "m\u0010";
        objectArray[14] = "vl!\u0002\u000f<jv#^\u0015(zuhO\u0011 |p2\u0002\u0014$irh\u0350";
        objectArray[15] = Integer.TYPE;
        ExtraScreenshot.g[15] = "java/lang/Integer";
        objectArray[16] = "9m=%m_5e<n$W)m>%@C5l\u001fi`U9v";
        objectArray[17] = ")J\"J\\`,\u0005\u0012B\u001el";
        objectArray[18] = ">\u001b|'78\"\u0001~{-,2\u00025j)$4\u0007o', !\u00055\u00c8";
        objectArray[19] = "\u0014\u007f&\u0001iV\be$]sB\u0018foLwJ\u001ec5\u0001zS\u0012#4[rO\b#\u0016Jyv\u000fd-\\";
        objectArray[20] = " \u001bVmLW+\u0014G\"!W+\tS";
        objectArray[21] = "m\bD!;\u0014b\u001d\u001c(a\u000ewGz4a\nU\fA0z\u0014t\f\u0016\u0002z\u001e~!S.q\u0016b\u001b";
        objectArray[22] = "t\u000boqT~{\u001e7x\u000ednDQd\u000e`L\u000fj`\u0015~m\u000f";
        objectArray[23] = ".A2TF\\!Tj`:~\u0001N'Z\fW6";
        objectArray[24] = "I\u0005\u0005K\nLJ\u000b]ILCQ\u0017\u0016^\naK\u0005\u0001YAV";
        objectArray[25] = "f}k2zZes30<Ubrx?'\u001aOt|=:Q`o";
        objectArray[26] = "*Ug\u0018@\u001c/\u001a^\f\u001a\u00055@B\r\u001c\u0010!Y";
        objectArray[27] = "'37gT\u0010$=oe\u0012\u001f#<$j\tP\u001a (r\u001b\u001c!7\u0003\u007f\u000e\u001b\u000e: h\u0014\u001b!";
        objectArray[28] = "U(\u0005\u001b\u0006AV$\u0012\u001d\u001b\u0006Pg:\u0017\u001f\bZ\u0000<";
        objectArray[29] = "\u001d\n\u001d4a1\u0000\u001fE<\"1\u0010\u000eE\u0017:6\u0011\u000e\u00190+\u0019\u001a\n\f0";
        objectArray[30] = "\tv0w-4\tv'+!;\u0013='5!.\u0014Lwiy";
        objectArray[31] = "u\u0019=?>\u000fh\fe\n\u007f\u0001s\u0013\"*";
        objectArray[32] = "~\u001b(*]p~\u001b?vQ\u007fdP?hQjc!o5\u0000";
        objectArray[33] = ",Kw<<\u001b0Qu`&\u000f R>q\"\u0007&Wd</\u001e*\u0017ef'\u00020\u0017Gw,;7P|aj(,K}P;\u0007/]u`";
        objectArray[34] = "\u000bJ\r\f56\u000bJ\u001aP99\u0011\u0001\u001aN9,\u0016pH\u0012in";
        objectArray[35] = "M~>\u000f\u001d/Fq/@g+Up?\u000fQ/B";
        objectArray[36] = "g8WP\u001e h-\u000fYD:}wiED>_<PDU=y}cDY\"i<S";
        objectArray[37] = "r\u000b|k3\u0017}\u001e$bi\rhDB~i\tJ\u000f{\u007fx\nl";
        objectArray[38] = "\u0000\fK[7\u001b\u000e\u001dD\u0010x\b\u0000\u0013A\u001a8\u0018A\u001dC\u00113\bA\u001cE\u001b7\u0019\u0016Pn\u0014%\u000eYJ";
        objectArray[39] = "f!";
        objectArray[40] = "Vn'X\u0018VU`\u007fZ^YN|4M\u0018kHn?]WJXL9XDKY{\"";
        objectArray[41] = "w%\u001agO\u0017j0Bb\u0000\u0002|0\u001eg\u000f\u0005{!\u001e(5\u0004|*\u001f`\u0004\u0004|&\u0000c";
        objectArray[42] = "ptp\u001f\u000eyma(\u001aAl{at\u001fNk|ptPctsed\u0011Aj~";
        objectArray[43] = "WPNrD0KJL.^$[I\u0007?Z,]L]rW5Q\f\\(_)K\fj4W1mV@0E";
        objectArray[44] = "]`\u000fC\\/Az\r\u001fF;QyF\u000eB3W|\u001cCO*[</\u0001A8S~\u001b";
        objectArray[45] = ",(S\u001bj\u001f1=\u000b\u001e%\n'=W\u001b*\r ,WT\u0007\u0012/9G\u0015%\f\"\u0006R\u0014!\f";
        objectArray[46] = ";Z,\u00133!0U=\\_\">W?\u0013s";
        objectArray[47] = "\u000b[\u0010JX\u0013\u0017A\u0012\u0016B\u0007\u0007BY\u0007F\u000f\u0001G\u0003JK\u0016\r\u0007\u0011\u0001K\u0012\u0011[\u0012JG\t\u0000\\\u001b\u0001\u0004+\u000bM\u0002\bO%\u0005]\u0012\u0003E\u0014\u001d";
        objectArray[48] = "\n9\u001c)La\u0016#\u001euVu\u0006 UdQf\u0000e\bbJ`\f%\u001c)|{\n'\u001efPG\u0000?\u000fnPs";
        objectArray[49] = "g-#\"t8{7!~n,k4joj$m10\"g=aq\"ig9}-!\"k\"l*(i(\u0000g;1`c";
        objectArray[50] = ";@\"\u0006\u0010'\u0012y>\u001c\u0012{\bm.\u001fYj\u000f~(Z\u0004l\u0014x$\u001a\u0010'3i9\u0000\u001eg\u00077";
        objectArray[51] = "pP49@\u0015lJ6eZ\u0001|I}t^\tzL'9\u0166";
        objectArray[52] = "\u00077m\nY\r\f8|E%\u0014\u00038z\t\u001b\u0004";
        objectArray[53] = "\u000bY\u0017F[~\u0015Q\r\t\u0016d\u000f[\u0014U\u0007n\u000fLOa\u0000\u007f\u0014J\u0004";
        objectArray[54] = "\u0012\u0014Q\u0015h\u0014\u000e\u000eSIr\u0000\u001e\r\u0018Xu\u0013\u0018HSM\u007f\u000f\tHBBj\u0004S#@^t\u0015>\u0007XX\u007f\r\u0011\u0007TW\u007f";
        objectArray[55] = "/VKT\u0000c3LI\b\u001aw#O\u0002\u0019\u001e\u007f%JXT\u001b{0H\u0002\u001f\u0004s.P_T\u0015w-A\u0002\u041b";
        objectArray[56] = " \t+[Y\n\u007fPI\u0422;\tuV5[U\f/\u0001;";
        objectArray[57] = "\bs'71SX=|3\u0001XHlp%l3\tcr)=\\\bgwa\u0001\t@?wiaY\u000edsY";
        objectArray[58] = "LV\u007fpjp\u001b\u000edy\t.\u001fI[(m<\u001f5;}b#\r^x}5>r";
        objectArray[59] = "pn6/*{c%+d\u0013RND\u0005\u0016lfw&wz\u007f-jm";
        objectArray[60] = "o-\u000bc[?$~\u001e\u007f)m_|\fiY}0}\bl\u0011Ad%\u0005r\u0015.e!\u0000:)";
        objectArray[61] = "]&_I\\|\u0011.T\u001cls\f>t\u000e.g\u0006$z\u001f\u000eq\n>=\u001f\b}\u0003;\u0006\t\bv\u0010B";
        objectArray[62] = ".s\u0011\u0019#\u000e=c\u000e\u001aR\\?t\u0002\u0006?k(|\u001343S(\u0019P\u00189GyvQ\u001c<\u000fE\"\t\u0011\"\u000b*#\r\u0014j7.s\u0011\u0019#\u000e=c\u000e\u001aR";
        objectArray[63] = ">\u001fHIU\u0019~F\n\u0019-\r&\u001b\u0011\u001dD\u0001\u001f\u0015\u0011\r@g{\u0017\b\rUZ8\u0011\u000e\f-";
        objectArray[64] = "r?W5t\t&p\b3NQpC\u001dj(6s9\u0005h3Zl8\u000faN[e<\u001db0\u000bpf\t\r";
        objectArray[65] = "h\u0006H\u0016\f$#\u0004\\E\fC*RP>\u0007%:RH\u0011\u0003/Q\u0005G\b\u0013;lFA\u000e\u0012CnMON^>:GB\u0018n";
        objectArray[66] = "#+hA\u001c$26e\\{ *-3M\u0016Mw$?QG\"v :\u0019{-t}:H\u001a,=(6!@/'6hNA+\"~T";
        objectArray[67] = "7\u001a\b;\u001e\u001e:]\u000f~/\u0003:\u0019|bF\u00031\u000bS\u0002N\u000b)[T9A\u0004n\u001c7`\u0015_h[E3\u0015\tif";
        objectArray[68] = "\\C%$67ZH#sO2RO~}#\u0000\u0006\u000f#'Ol]Xn& mY]&\u001ap%\\\b.g$/Q^\u001e";
        objectArray[69] = "9\u007f$J-\r`#:GF\u0011=#=\u0017\u0011Fcqe{%\u000fgp \u001b#\u0004a'";
        objectArray[70] = "\\)3T\u001e\u0014\u0003pQ[|IUyjR\u001e^E,+2\u001bCQ+1P\fS\u0004jQ";
        objectArray[71] = "`;\u0011\u0017xy bSG\u0000yv<QCGi\u001fbGS}\u007f\"!AU|\u0007`;\u0011\u0017xy bSG\u0000";
        objectArray[72] = "\u0018\u0003:=\nz\u001d\n;<r}\u0013\u00067'\u001eOBAm}rs\u0014\u000041K`\u0004\u001f7@Mj\u001dAg=\u0019`\u0010\u0017W";
        objectArray[73] = "r}k\u001ca\u0003l{n\u001aX5U\u000bXGX\b1~a\u001e9\tx+m";
        objectArray[74] = "e\u0003\tc\u007f\u0018`\n\bb\u0007\u0011g\u001d\u001fs\u0007Eq\u0019_.z\u0011{\u0014\t\u001e";
        objectArray[75] = "9R]8\\mm\u001d\u0002>f)8\n\u0000Z\u000b+(\u0001\u0017|f+?\u0005\u0001{W=.WR\u0000\u000b)h\u0017\u0003~[<2\u0003ln\u001f18\u0003]z_=2l";
        objectArray[76] = "p{\\Ax\u0011gk\t\u0000\u0018\u001a{zn\u0007`\u000bm{N\u0001u\u001f\u0017qX\u0013#\u0013ufHFbs(dVA(\u000e|n[\u0017\u0018";
        objectArray[77] = "@V\u001dg\t\u000f]\u0005\u001b\u007f5\u0004QDj}S\u0003Q^]a5\u0004CY\u001c`I@L\b_\u001aK\u0011X\u0001G!RN]S!%G\u001c\u0007\b\\qM\u0011Q8";
        objectArray[78] = "|^`W\u000e+)HoUsz>aaN\u001f\u007f(Zw'Ip8\\t\u001a\nv>]\f";
        objectArray[79] = "M]\u0012pMz\u0001U\u0019%}u\u001cE97&f\u000bX\u0016#}!\u0013R\u0000p\u0012 \u0017WHL";
        objectArray[80] = "?\u001c\n\u000bg\fc\tE@_\u0010{\u000e\\_$}<O^Y \u0016\u007fO\tD_Gi\u000eHCb\u0004o\bI;";
        objectArray[81] = "js()e\u001b.<f\"Z\u001e0fc*ZJ&b#w'\u001e,ouG";
        objectArray[82] = "i&$Am06\u007fF\u0139\u000fzms/Cko4&&";
        objectArray[83] = "5\u0000\u0015XaZqO[S^Hl8TJ3}q\bLG^NdB\u001cU\"Sw\u000fO6";
        objectArray[84] = "|\u0003Md\f\u0004~\u0001\u0016dn\u01b2\u0015WX1\u0000\u0001m\u0003Nh\u000fb";
        objectArray[85] = "pa\u001bo Rc8\u001f2\\\u049b\u001cg\u0001g,Qsf\u0005bdm'>\b|`\u0002&:\r4\\";
        objectArray[86] = "\f\u001drk\u0015~\f\u001516l5\u0010Cn)\u0010\"\u0007wb.\u0010.\u001bCtR\u001d1B\u001dt \f&\fN\u000fm\u001e,F\u001cr9\u0014!\u0010,";
        objectArray[87] = "<m\u0013H?M(-\u001fBP\u00165x\u0001%n@9v\u000fN-@nkp";
        objectArray[88] = "y=\u0019$:7%(Vo\u0002\u001b\u001c\u0016a]NFy=\u0019$:7%(Vo";
        objectArray[89] = "-tCe%Y>d\\fT\f+zTz9`|uD{,]?sBzT";
        objectArray[90] = "A(\u001bOqg\u0001l\u0001J/\u000e\u0418\u0012\u001fZ s\u0000p\u001aS!rx";
        objectArray[91] = "P#p7H9\b (=+-_+z\u0007@=H!g>S-W\"\u0016dH/P#jdGk\u0003B";
        objectArray[92] = "\u000ew&\u0013\"L\u0006r-XBI\u0007h\u0011N,O\u0017p!\u007f%A\u000ew<_BB\tomC(J\fd&#";
        objectArray[93] = "B\u0014&mwUY\raq\u0018T^\u001avwu?B\u0014&mwUY\raq\u0018";
        objectArray[94] = "\u00148\u001fc[\u0001\u00111\u001eb#\u0006\u001f=\u0012yO4H}J%\u0019c\u0010{H!\u001e\u0011C{\u001e #Y\u0019<\u000ff\u001e\u001a\u001f:\u000e\u001e";
        objectArray[95] = "-h\u0019f\u001a i4\u0005|hp(3\rshc?;\u0004dYu.iW\u001f";
        objectArray[96] = "\u0018@\u000bt,\"\u000bR_9G?\u0007HV%*\u0018\bX\\w{\t\u001dYP/(R\u001bL\u0001p$.\u0006_L#Gi\u0003HAu(h\u0007M\tI";
        objectArray[97] = "\u0018L\u001bG0iL\u0003DA\n0\u0019\rd\u0018p3,\u0015Q\u0003P;\r\u000fG\u0004vVN\u0000\u0014\u0011:6\u001eNO\u0015\n0\u0017KL\u0010`+\u000e\fP\u007frl\u0004\u000bXE60\u0018\u0011*";
        objectArray[98] = "G$g\u0018AG\u0018}\u0005\u0498#\u001e@eg\u001f_\u001eO!4~X\u0002B \u007f\u0002\u001c\r\u0013c\u0005";
        objectArray[99] = "H;^%vk^;U6\u000f?O#?|m;RcP}i>\u001a_\u0003#ml\u0012?O+f9\"";
        objectArray[100] = ",WKvzsa^\u00153\u0006\u010c^\r\u00121oo%\nO`c6^\r\u0012w\u007fo:\r\u00165d`^";
        objectArray[101] = "\u001b-\u001aa\u0002W\u00004]}mT\u0011\"#<\u000fV\rrL=\u000bSEN\u0018e\u0006MA!\u0019a\u0003\u0005}(@>\u000bR\u00173Yy\u0017=";
        objectArray[102] = "DJ\u007f\u00066}LOtMVxMU_G-kMLOR7oJNmL:\u0017\\G8KjgA\u0014>SV";
        objectArray[103] = "Q8\u007fDIe\u00028)Et|We>\u0016t(Aa~K\t|Kl({";
        objectArray[104] = "3\u0015U:8$v\u0014\u0019\"R64KC7Ru,AUw=t(D\u001dKm<-\u0011\u0015696 G%";
        objectArray[105] = "A\u0000a\u00031)S\u0003hY\u000b.Wrk\u0003vzW\u00002_hw";
        Object[] objectArray2 = objectArray;
        objectArray[106] = "C'XU1g\u0007{DOC=VtDA9]\u0000\u007fC\\\u007f2\u0001{F\u0014CfYvX\u0010,g]s\u0010,;gKdZ\u0016\u007f;W~(";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ExtraScreenshot.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                ExtraScreenshot.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = ExtraScreenshot.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ExtraScreenshot.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ExtraScreenshot.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtraScreenshot.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtraScreenshot.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtraScreenshot.o(clazz3, string2, clazz2)) != null) {
                    ExtraScreenshot.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtraScreenshot.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtraScreenshot.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtraScreenshot.D(621627864951920L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ExtraScreenshot.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ExtraScreenshot.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ExtraScreenshot.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = ExtraScreenshot.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtraScreenshot.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtraScreenshot.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtraScreenshot.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtraScreenshot.D(621627864951920L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtraScreenshot.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtraScreenshot.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtraScreenshot.D(621627864951920L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00db' || c == 'U' || c == '\u00dd' || c == 'D') {
                field = ExtraScreenshot.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ExtraScreenshot.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ExtraScreenshot.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ExtraScreenshot" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ExtraScreenshot.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ExtraScreenshot.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}


/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.Rusherhack$49;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$211;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class AntiSpam
extends ToggleableModule {
    private final BooleanSetting field150;
    private final BooleanSetting X;
    private final BooleanSetting field100;
    private final EnumSetting<Rusherhack$211> C;
    private final BooleanSetting field576;
    private final NumberSetting<Long> field562;
    private final TextConfiguration field495;
    private final TextConfiguration field88;
    private final BooleanSetting method8;
    private final HashMap<String, Integer> field122;
    private final TextConfiguration decode10;
    private final StringSetting field638;
    private final BooleanSetting invoke70;
    private final Rusherhack$49 field34;
    private final Rusherhack$49 string115;
    private final NumberSetting<Integer> field411;
    private final NumberSetting<Integer> field129;
    private final BooleanSetting field148;
    private final BooleanSetting field55;
    private final Rusherhack$49 field472;
    private final BooleanSetting field132;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map l;
    private static final Object[] m;
    private static final String[] n;

    private void invoke77(boolean bl) {
        block4: {
            AntiSpam module_8131F5;
            block5: {
                long l = a ^ 0x51F9A4F439A9L;
                String string = Spammer.i();
                boolean bl2 = bl;
                module_8131F5 = this;
                try {
                    try {
                        if (string != null) break block4;
                        if (!bl2) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw AntiSpam.a(numberFormatException);
                    }
                    AntiSpam module_8131F52 = module_8131F5;
                    AntiSpam module_8131F53 = module_8131F5;
                    module_8131F52.decode10.write(module_8131F53.string115);
                    module_8131F52.field88.write(module_8131F5.field34);
                    module_8131F53.field495.write(module_8131F5.field472);
                }
                catch (NumberFormatException numberFormatException) {
                    throw AntiSpam.a(numberFormatException);
                }
            }
            AntiSpam module_8131F54 = module_8131F5;
            AntiSpam module_8131F55 = module_8131F5;
            module_8131F54.decode10.read(module_8131F55.string115);
            module_8131F55.field88.read(module_8131F5.field34);
            module_8131F54.field495.read(module_8131F5.field472);
        }
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x1C5AA662E70EL;
        return this.C.getDisplayValue();
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x144A4D8B041DL;
        this.invoke77((3 ^ 3) != 0);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field159(EventPacket$Receive var1_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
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

    private /* synthetic */ void lambda$onChatReceive$2(String object3) {
        long l = a ^ 0x7FC142BED3F5L;
        AntiSpam module_8131F5 = object4;
        Object object4 = object3;
        Object object5 = object3 = module_8131F5;
        long unused0 = 0x3E32356C9B719D68L ^ l;
        ((AntiSpam)object5).field108("lowered frequency");
        ((AntiSpam)object5).field122.computeIfPresent((String)object4, (object, object2) -> {
            long l = a ^ 0x6629A1D09AE8L;
            String string = object;
            object = object2;
            object2 = string;
            return Math.max((Integer)object - (3 >> 1), 3 >> 2);
        });
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string24(EventAddChat var1_1) {

    }
    private void field108(String object) {
        long l = a ^ 0x650BDE7959FBL;
        AntiSpam module_8131F5 = object2;
        Object object2 = object;
        object = module_8131F5;
        try {
            if (((Boolean)((AntiSpam)object).field100.getValue()).booleanValue()) {
                ChatUtils.print((String)object2);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw AntiSpam.a(numberFormatException);
        }
    }

    public AntiSpam() {
        super("AntiSpam", "Remove spam from chat", ModuleCategory.CHAT);
        boolean bl;
        AntiSpam module_8131F5;
        block14: {
            block16: {
                long l = a ^ 0x4862F6C51819L;
                long unused0 = 0x5C1A33D0E55AC0AL ^ l;
                long unused1 = 0x104B66273FFC633L ^ l;
                AntiSpam module_8131F52 = this;
                long unused2 = 0x563D31C81ABA24DBL ^ l;
                this.C = new EnumSetting<Rusherhack$211>("Mode", Rusherhack$211.HIDE);
                AntiSpam module_8131F53 = this;
                long unused3 = 0x20B5295D980FACFFL ^ l;
                module_8131F52.field100 = new BooleanSetting("Debug", 3 >> 2).setHidden((4 ^ 5) != 0);
                AntiSpam module_8131F54 = this;
                long unused4 = 0x6B5ED3916730FC76L ^ l;
                long unused5 = 0x58340B2549DF3DC2L ^ l;
                this.field638 = new StringSetting("Command", "ignore").setVisibility(() -> {
                    long l = a ^ 0xAE9248C638BL;
                    return ((Rusherhack$211)((Object)((Object)this.C.getValue()))).equals((Object)Rusherhack$211.IGNORE);
                });
                long unused6 = 0x73071210FA64D3DFL ^ l;
                long unused7 = 0x22DC9A6F02A45D50L ^ l;
                AntiSpam module_8131F55 = this;
                AntiSpam module_8131F56 = this;
                AntiSpam module_8131F57 = this;
                long unused8 = 0x154468CE1344EF76L ^ l;
                module_8131F57.field150 = new BooleanSetting("Exclusions", (3 & 5) != 0);
                AntiSpam module_8131F58 = this;
                long unused9 = 0x5CFE9746E48C883DL ^ l;
                module_8131F56.invoke70 = new BooleanSetting("Friends", (3 & 5) != 0);
                AntiSpam module_8131F59 = this;
                long unused10 = 0x41C484A43AA5D19AL ^ l;
                module_8131F58.field148 = new BooleanSetting("Whispers", (4 ^ 5) != 0);
                AntiSpam module_8131F510 = this;
                long unused11 = 0x50EF9BB2C89EEFA3L ^ l;
                module_8131F56.field576 = new BooleanSetting("Combine", (4 ^ 5) != 0);
                AntiSpam module_8131F511 = this;
                long unused12 = 0x28B46E8BFBF1E489L ^ l;
                module_8131F56.field129 = new NumberSetting<Integer>("Depth", (int)50, 5 >> 2, (int)100);
                AntiSpam module_8131F512 = this;
                long unused13 = 0x6106347442A49F71L ^ l;
                module_8131F56.field55 = new BooleanSetting("Frequency", 3 >> 2);
                AntiSpam module_8131F513 = this;
                long unused14 = 0x4DAF5F2982B158D7L ^ l;
                module_8131F56.field411 = new NumberSetting<Integer>("Messages", 5, 3 >> 1, (int)20);
                AntiSpam module_8131F514 = this;
                long unused15 = 0x43CD3574E32EAA0FL ^ l;
                module_8131F56.field562 = new NumberSetting<Long>("Time", (long)AntiSpam.e("u", (int)8994, (long)(0x17854EC8F933BCC6L ^ l)), 1L, (long)AntiSpam.e("u", (int)18557, (long)(0x6BF69887F6AE5798L ^ l)));
                AntiSpam module_8131F515 = this;
                long unused16 = 0x703FB8F26EC497E6L ^ l;
                module_8131F56.method8 = new BooleanSetting("Blacklist", (2 & 5) != 0);
                AntiSpam module_8131F516 = this;
                long unused17 = 0x18E34746E2C5E1C0L ^ l;
                module_8131F56.X = new BooleanSetting("Words", (4 ^ 5) != 0);
                AntiSpam module_8131F517 = this;
                long unused18 = 0x6A4D31C8235050FFL ^ l;
                module_8131F56.field132 = new BooleanSetting("Regex", 5 >> 2);
                AntiSpam module_8131F518 = this;
                module_8131F56.field122 = new HashMap();
                AntiSpam module_8131F519 = this;
                module_8131F56.string115 = new Rusherhack$49();
                AntiSpam module_8131F520 = this;
                module_8131F55.field34 = new Rusherhack$49();
                AntiSpam module_8131F521 = this;
                module_8131F55.field472 = new Rusherhack$49();
                long unused19 = 0x3592EA2CA9CFBB8DL ^ l;
                module_8131F55.decode10 = TextConfiguration.createConfiguration("szf}adsy", "-?++=4!(&4").allowNewLines();
                long unused20 = 0x6E18F402BB43570EL ^ l;
                this.field88 = TextConfiguration.createConfiguration("szf}adsy", "0'5,%$&+,$.;3").allowNewLines();
                long unused21 = 0x223B1127068C2BECL ^ l;
                this.field495 = TextConfiguration.createConfiguration("szf}adsy", ":\"/\"0%$&+,$.;3").allowNewLines();
                Setting[] settingArray = new Setting[5 >> 2];
                settingArray[3 >> 2] = this.invoke70;
                this.field150.addSubSettings(settingArray);
                Setting[] settingArray2 = new Setting[2];
                settingArray2[3 >> 2] = this.field411;
                settingArray2[5 >> 2] = this.field562;
                this.field55.addSubSettings(settingArray2);
                Setting[] settingArray3 = new Setting[2];
                settingArray3[3 >> 2] = this.X;
                settingArray3[3 >> 1] = this.field132;
                this.method8.addSubSettings(settingArray3);
                String string = Spammer.i();
                Setting[] settingArray4 = new Setting[3 >> 1];
                settingArray4[2 & 5] = this.field129;
                this.field576.addSubSettings(settingArray4);
                String string2 = string;
                try {
                    block15: {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            Setting[] settingArray5 = new Setting[8];
                                            settingArray5[3 >> 2] = this.C;
                                            settingArray5[2 ^ 3] = this.field100;
                                            settingArray5[2] = this.field638;
                                            settingArray5[3] = this.field150;
                                            settingArray5[4] = this.field148;
                                            settingArray5[5] = this.field576;
                                            settingArray5[6] = this.field55;
                                            settingArray5[7] = this.method8;
                                            this.registerSettings(settingArray5);
                                            String[] stringArray = new String[4];
                                            long unused22 = 0x5011CE87ABDB9350L ^ l;
                                            stringArray[3 ^ 3] = "John200410";
                                            long unused23 = 0x5BA8325CBF843989L ^ l;
                                            stringArray[3 >> 1] = SubscriberBase.$("RusherB0T");
                                            long unused24 = 0x6BD17C86E2C3953DL ^ l;
                                            stringArray[2] = BlockReference.$("LolRiTTeRBot");
                                            long unused25 = 0x431454BD6A0E7E5L ^ l;
                                            stringArray[3] = SubscriberBase.$("20v");
                                            this.string115.field629.addAll((Collection)((Object)AntiSpam.m("x", (Object)stringArray, (long)-2353741867261974831L, (long)l)));
                                            AntiSpam module_8131F522 = this;
                                            module_8131F5 = module_8131F522;
                                            bl = module_8131F522.decode10.getFile().exists();
                                            if (string2 != null) break block14;
                                            if (bl) {
                                            }
                                            break block15;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw AntiSpam.a(numberFormatException);
                                        }
                                        bl = this.field88.getFile().exists();
                                        if (string2 != null) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw AntiSpam.a(numberFormatException);
                                    }
                                    if (bl) {
                                    }
                                    break block15;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw AntiSpam.a(numberFormatException);
                                }
                                bl = this.field495.getFile().exists();
                                if (string2 != null) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw AntiSpam.a(numberFormatException);
                            }
                            if (bl) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw AntiSpam.a(numberFormatException);
                        }
                    }
                    bl = true;
                    break block14;
                }
                catch (NumberFormatException numberFormatException) {
                    throw AntiSpam.a(numberFormatException);
                }
            }
            bl = false;
        }
        module_8131F5.invoke77(bl);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Exception a(Exception exception) {
        return exception;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5518;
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
                throw new RuntimeException("org/rusherhack/client/impl/AntiSpam", exception);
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
            AntiSpam.c[n2] = AntiSpam.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AntiSpam.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AntiSpam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x656F;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AntiSpam", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AntiSpam.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AntiSpam.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AntiSpam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x409B;
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])AntiSpam.l.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    AntiSpam.l.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AntiSpam", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            AntiSpam.k[n2] = l4;
        }
        return k[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = AntiSpam.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AntiSpam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (AntiSpam.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 28;
            case 1 -> 56;
            case 2 -> 31;
            case 3 -> 19;
            case 4 -> 4;
            case 5 -> 18;
            case 6 -> 40;
            case 7 -> 55;
            case 8 -> 41;
            case 9 -> 62;
            case 10 -> 38;
            case 11 -> 9;
            case 12 -> 37;
            case 13 -> 8;
            case 14 -> 54;
            case 15 -> 35;
            case 16 -> 57;
            case 17 -> 7;
            case 18 -> 14;
            case 19 -> 46;
            case 20 -> 60;
            case 21 -> 0;
            case 22 -> 42;
            case 23 -> 21;
            case 24 -> 2;
            case 25 -> 51;
            case 26 -> 47;
            case 27 -> 34;
            case 28 -> 3;
            case 29 -> 29;
            case 30 -> 58;
            case 31 -> 48;
            case 32 -> 59;
            case 33 -> 26;
            case 34 -> 11;
            case 35 -> 43;
            case 36 -> 27;
            case 37 -> 24;
            case 38 -> 49;
            case 39 -> 12;
            case 40 -> 13;
            case 41 -> 15;
            case 42 -> 53;
            case 43 -> 17;
            case 44 -> 16;
            case 45 -> 36;
            case 46 -> 45;
            case 47 -> 20;
            case 48 -> 23;
            case 49 -> 1;
            case 50 -> 6;
            case 51 -> 52;
            case 52 -> 63;
            case 53 -> 61;
            case 54 -> 25;
            case 55 -> 44;
            case 56 -> 39;
            case 57 -> 50;
            case 58 -> 22;
            case 59 -> 30;
            case 60 -> 33;
            case 61 -> 10;
            case 62 -> 5;
            default -> 32;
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
        AntiSpam.n[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] = "\u00005\u0007\u0013P\r\u000b:\u0016\\7\u000f\u001e1\u0016\u0017\f";
        objectArray[1] = Integer.TYPE;
        AntiSpam.n[1] = "java/lang/Integer";
        objectArray[2] = "\u001e\u0015J\u007fhW\u0015\u001a[0\u000bZ\u0000\u001c";
        objectArray[3] = "\u001alW\u0010zJ\u0006vUL`^\u0016u\u001e]gM\u00100C[|K\u001cpW\u0010MQ\u0000sc[|K\u001cpW";
        objectArray[4] = "\u0002f\u007f\u000bhN\tinD\u0015V\u001ang\r";
        objectArray[5] = "\u0019\bQ;l\u0015\u0005\u0012Sgv\u0001\u0015\u0011\u0018vr\t\u0013\u0014B;w\r\u0006\u0016\u0018\u01a3";
        objectArray[6] = "x\u0002\u0014\u0014DId\u0018\u0016H^]t\u001b]YYNr^\u0000_BH~\u001e\u0014\u0014eYc\u0004\u001aTQ";
        objectArray[7] = "w\u0004c|\u0017@|\u000br3vNw\u0000vi";
        objectArray[8] = "\u0017|O/_o\u000bfMsE{\u001be\u0006bAs\u001d`\\/Dw\bb\u0006\u0579";
        objectArray[9] = Boolean.TYPE;
        AntiSpam.n[9] = "java/lang/Boolean";
        objectArray[10] = "e|Om\t\u0010yfM1\u0013\u0004ie\u0006 \u0017\fo`\\m\u0012\bzb\u0006\u02e1";
        objectArray[11] = "\u0011b\u0017d<7\u000fj\r+^+\bw";
        objectArray[12] = "1fK$U\u0006-|IxO\u0012=\u007f\u0002iH\u0001;:_oS\u00077zK$e\u001c1xIkI ;`XcI\u0014";
        objectArray[13] = "QnFB\u0003\u000fxWZX\u0001SbCJ[JBePL\u001e\u0017D~V@^\u0003\u000fYG]D\rOm\u0019";
        objectArray[14] = Void.TYPE;
        AntiSpam.n[14] = "java/lang/Void";
        objectArray[15] = "\rs*8\u007fd\u0011i(dep\u0001jcubc\u0007/>sye\u000bo*8Cd\u000fc(d^t\u0016u$xj";
        objectArray[16] = "c\u000bl\u001f\u0002\u0013\u007f\u0011nC\u0018\u0007o\u0012%R\u001c\u000fi\u0017\u007f\u001f\u0011\u0016eWmT\u0011\u0012y\u000bn\u001f\u0013\ta\u0014j_\u0014Hm\u000bl\u001f2\nc\u001a`c\u0015\u0000i\u000bn_\u0013\u0003";
        objectArray[17] = "FZ\u0016ZmpZ@\u0014\u0006wdJC_\u0017slLF\u0005Z~u@\u0006\u0012\u001bqc@O_ z}]k\u001e\u001aylN]\u0003\u0015klFF";
        objectArray[18] = "\u001a'( g,\u0006=*|}8\u0016>amz+\u0010{<ka-\u001c;( F-\u0007<!iF<\u0001!&`r";
        objectArray[19] = "W\u000eP-\u000e=I\u0006JbF=S\fR%O&\u0013-I#L-\\\u0001u9P8Q\u0006C>";
        objectArray[20] = "E>\u0004N)WY$\u0006\u00123CI'M\u00037KO\"\u0017N:RCb\u0005\u0005:V_>\u0006N6MN9\u000f\u0005uoE(\u0016\f>";
        objectArray[21] = "\u00062<1-3/\u000b +/o5\u001f0(d~2\f6m9x)\n:--3\u000e\u001b'7#s:E";
        objectArray[22] = "-7\u0000Qx~3?\u001a\u001e\u0015d+:\u0013S\"b(8";
        objectArray[23] = "tIJNa\u001bhSH\u0012{\u000fxP\u0003\u0003\u007f\u0007~UYNr\u001er\u0015K\u0005r\u001anIHN~\u0001\u007fNA\u0005=#t_X\fv-zOH\u0007|\u001cb";
        objectArray[24] = "~u1q%Pbo3-?Drlx<;Lti\"q6Ux)509Cx`x\u001c8Kwn1*%Den91";
        objectArray[25] = "\u0000.Cv\u0001}\u0005as~Cq";
        objectArray[26] = "\u0007Xt\u0011\u0002Y\fWe^nZ\u0002Ug\u0011B";
        objectArray[27] = "\u001c'M<<]\u0000=O`&I\u0010>\u0004q\"A\u0016;^<'E\u00039\u0004\u023b";
        objectArray[28] = "f\u001b*\bpJx\u00130G\u001fM~\u001b%\u001a";
        objectArray[29] = "\u00125\u0000\u000bjug\u0015\u000b\u0004{:\u0006\u001b\u0000\u000f\u007f`r";
        objectArray[30] = "\b.\bnny\u0003!\u0019!\fz\f(";
        objectArray[31] = Long.TYPE;
        AntiSpam.n[31] = "java/lang/Long";
        objectArray[32] = "'A=Slx,N,\u001c\u0007l.E;F+{#";
        objectArray[33] = "z?Vb=Mf%T>'Yv&\u001f/ JpcT:*VacB9-Kv?X.*\u0016F8S?,J|/T>\rYf(";
        objectArray[34] = ") ^~7;5:\\\"-/%9\u00173)'#<M~$>/|X3&+5!V\"6`!'P~\f\u0003/*P>\u0006&'&z?(>)<\\>1";
        objectArray[35] = "1\u0014\u0014O$z/\u001c\u000e\u0000Em1\u0010\u0001Zy";
        objectArray[36] = "#a\"tVr#a5(Z}9*56Zh>[ch\u000e+";
        objectArray[37] = "Zs3kN\"Zs$7B-@8$)B8GIup\u0015z";
        objectArray[38] = "^.\u0000RO`^.\u0017\u000eCoDe\u0017\u0010CzC\u0014CH\u0013>";
        objectArray[39] = "6tN\u001a#)6tYF/&,?YX/3+N\b\u0001vs";
        objectArray[40] = "3\f\u0000u?A-\u0004\u001a:X@<\u001f\u0017`~F";
        objectArray[41] = "?\u0019`\u0007\u0018\u001f?\u0019w[\u0014\u0010%RwE\u0014\u0005\"#%\u001bA";
        objectArray[42] = "c\u0005\u0006B2z\u007f\u001f\u0004\u001e(no\u001cO\u000f,fi\u0019\u0015B!\u007feY\u0004\u001a%ax\u0004O\u000f,fi\u0019\u0015B#gm\u0003O)6jb\u0003 \b$Ld\u0016\u0015";
        objectArray[43] = "#\u001b\t\u0007mg?\u0001\u000b[ws/\u0002@Js{)\u0007\u001a\u0007~b%G\u001b]v~?G-A~f\u0019\u001d\u0007El";
        objectArray[44] = "\u001c\\\u000bl1\u001f\u001c\\\u001c0=\u0010\u0006\u0017\u001c.=\u0005\u0001fLro";
        objectArray[45] = "3\u0012L:\u00044/\bNf\u001e ?\u000b\u0005w\u001939NG{\u0011&5\u000eL:?\r3\u0007";
        objectArray[46] = "m-DsR6\u0018\rO|Cyy\u0003DwG#\r";
        objectArray[47] = "\n+0\u0004\\G\n+'XPH\u0010`'FP]\u0017\u0011w\u001b\u0001";
        objectArray[48] = "/k+\u0012\u000f+/k<N\u0003$5 <P\u000312Ql\u000e[";
        objectArray[49] = "\u0019\u001a\u001bwXF\u0005\u0000\u0019+BR\u0015\u0003R:EA\u0013F\u00106MT\u001f\u0006\u001bwc\u007f\u0019\u000f\u001b<X";
        objectArray[50] = ";/H\u0002w\u0000'5J^m\u001476\u0001Oi\u001c13[\u0002d\u0005=s}Yv\u001d1/gMf\u001e\u0015\rf";
        objectArray[51] = "sR\u0017\u001607x]\u0006YL.w]\u0000\u0015r>";
        objectArray[52] = "\u007fsyP|l\nSr_m#k]yTiy\u001f";
        objectArray[53] = ")\u007f'o\u0003?5e%3\u0019+%fn\"\u001d##c4o\u0010:/#\u0007-\u001e('a3";
        objectArray[54] = "VmUGn\u0015VmB\u001bb\u001aL&B\u0005b\u000fKW\u0012Z;";
        objectArray[55] = "\u0002\u0012X&X\u0001w2S)IN\n*@.@\u0007b";
        objectArray[56] = "9\u0003\u0011i\u0018\u000b'\u000b\u000b&~\u001f \n*iF";
        objectArray[57] = "\u0010\u0000Nti:\f\u001aL(s.\u001c\u0019\u00079w&\u001a\u001c]tz?\u0016\\\\.r#\f\\F8q*\u001c\u0006ZtK#\u001e\u000bL(V*\f\u0001H=~";
        objectArray[58] = "\u0014M.H\u00179\nE4\u0007Z#\u0010O-[K)\u0010XvzZ$\u001bH-E\\(*D*LX(.C7E|4\u001bO-]V>";
        objectArray[59] = "KN4l\u000bvUF.#FlOL7\u007fWfO[lYLnDz,dQ";
        objectArray[60] = "\u0013LBHiU\rDX\u0007$O\u0017NA[5E\u0017Y\u001az$H\u001cIAE\"D?X@\\5E";
        objectArray[61] = "jROKb^vHM\u0017xJfK\u0006\u0006|B`N\\Kq[l\u000eM\u0013uEqS\u0006\u000bu_rOZ\u000e>nsEF\u0011@JfKM\u0011";
        objectArray[62] = "oN\u001b\u000b7]oN\fW;Ru\u0005\fI;Grt]\u0010c\u0002";
        objectArray[63] = "=\u001b\u001d\u007f\u0006\u001f!\u0001\u001f#\u001c\u000b1\u0002T2\u001b\u00187G\u001f'\u0011\u0004&G\u000e(\u0004\u000f|,\f4\u001a\u001e\u0011\b\u00142\u0011\u0006>\b\u0018=\u0011";
        objectArray[64] = "o\u0006e\u0010\u0017/q\u000e\u007f_J.w\u0002r\u001c\u0017\tq\u0015v\u0010T";
        objectArray[65] = "\u0002>-WU\u0019\u0002>:\u000bY\u0016\u0018u:\u0015Y\u0003\u001f\u0004nM\u000bH";
        objectArray[66] = "[J`-\u001ef[Jwq\u0012iA\u0001wo\u0012|Fp\"0G";
        objectArray[67] = "Qug\u0012j0QupNf?K>pPf*LO$\b4`";
        objectArray[68] = "\u000e*'o\u0000\u0003\u00120%3\u001a\u0017\u00023n\"\u001e\u001f\u000464o\u0126";
        objectArray[69] = "t-\u007f3j5t-hof:nfhqf/i\u0017<)1";
        objectArray[70] = "\\F\u001b8n`\\F\fdboF\r\fzbzA|X.1>";
        objectArray[71] = "\u001d\u000e$1 G\u0003\u0006>~|W\u0010\n*~^S\u0003\u001b7\"`";
        objectArray[72] = "q\u0017D'\u0002vo\u001f^h^f|\u0013Jhabo\u0015Z#^";
        objectArray[73] = "\u0012lT\u0016F\u0000\u0019cEY+\u0004\u0019\u007fq\u0012\u0019\u0019\u001dcA\u0012";
        objectArray[74] = "1\u001b@\u001f\\?-\u0001BCF+=\u0002\tRB#;\u0007S\u001fO:7GTH]>;\u0004\tx|/2\bSXA$\u0013\bIPI/,";
        objectArray[75] = "dIZe\u0016rxSX9\ffhP\u0013(\bnnUIe\u0005wb\u0015H?\rkx\u0015R)\u000ebhONe4kjBX9)bxH\\,\u0001#\\ST8\u0014by";
        objectArray[76] = ".\u0001o\n  0\tuEh *\u0003m\u0002a;j&l\u0005m!-\u000fw";
        objectArray[77] = "'`\u001ec9\u001e9h\u0004,q\u001e#b\u001ckx\u0005cC\u0001Db\u0005.u\u0001my";
        objectArray[78] = "-\u001ddX_h1\u0007f\u0004E|!\u0004-\u0015Bo'Ap\u0013_t#\u0003j\fH3\u000b<f\u0004D|.\u0006y\u0017Oq'";
        objectArray[79] = "\u0016~ $\u0015l\u0010\u007fuw{\u056c)}d&\u0016}\u0017rb!\u0000";
        objectArray[80] = "\t6\u001axDfVfM'}\u01792f\u000e$\u001b Ll\u0014!\u0006";
        objectArray[81] = "<{\u0016bx-y&A2\u0012zlrs~xHmbTbt|{\u001eExh,|tSn+k\u0000/Xecwzr\u0018c,\u0013";
        objectArray[82] = "lM28Y\u00113\u001deg`;W\u001d&d\u0006W)\u0017<a\u001b";
        objectArray[83] = "w7\u001b\u0006z~(gLYC\u0504Lg\u000fZ%82m\u0015_8";
        objectArray[84] = "n6W2\u0013w(;Lil~2'^\u0007\ro4K\u001f%\u001ey+/Y(\u0005\"TuBb\u000e)5:N(\u001c\u0013";
        objectArray[85] = ":2m\fdH*06_\\W ?c\u0002\u000b\u0000yb?n'Y+0?\u001f7[pc";
        objectArray[86] = "w,k\u0013q\u0007`}\"\u0012O\u001cq1L\u00114\u0006v,v\u00113\u0016\u001c!p\u0015$\u0019puo\u00145gw,k\u0013q\u0007`}\"\u0012O";
        objectArray[87] = "7\u0001z;*9*\u001a~8\u0017i1\u0005d-~e\b\u000bd=z\u0003h\u0005:\"-b'\tp0\u0017";
        objectArray[88] = "d&V\u0005[\b;v\u0001Zb\u0172_vBY\u0004N!|X\\\u0019";
        objectArray[89] = "o3\u0001\tv$6kcL|5/f\"RiOnv\u0011^j+({\n\u0005\u00152:z\u0006J(u+ac";
        objectArray[90] = "\u00191L&|NFa\u001byE\u017c\"aXz#\b\\kB\u007f>";
        objectArray[91] = ";L\u0005\u00143\u0017d\u001cRK\n\u03ac\u0000\u0012\u000bHhWa]\u0007\u0002zm1\\\n\u0003n\u0017l\u001c\fL\n";
        objectArray[92] = "7\u001bPmz8$\nP-\u0004h-\u0006\u0017\u000742qc\u0017 j8-\u0011\u00151<gJ";
        objectArray[93] = "gi02\u001b:89gm\"\u04dd\\c')\u0018y04%3P";
        objectArray[94] = "=\u0002O\u00164c$\u0013E\u0019O7,\u0017o\u0018&$\n\fA\u0000(>,\rXx7(/PC\n59y\u000f$";
        objectArray[95] = ".*i(S<qz>wj\u0106\u0015p}<\u00009q6p'[F$:f?\u000e<yz`pj";
        objectArray[96] = "\u00140LfZk\t+Heg/\u001c7Kp ?umQ'\u0005k\u0014\"]m\u0017Q\u00140LfZk\t+Heg";
        objectArray[97] = "\u0017g;\u001a\u0004K\u0001lh[8]\u001d88HB9\u000b69E\tT\u001c8,\u001b";
        objectArray[98] = "{b+\u0006z-=qn\nE0n\u007fq\u0002)\u0002:;!X\u007fU{s\u007f^\"'yb)\u0001E-b9rZ=kq|~e";
        objectArray[99] = "q(\u0014\u001a5j7%\u000fAJr,\u0011\u0001\u000f't\u0000<\u001d\u001dJ46'\f\u000f.r;<Wp";
        objectArray[100] = "8\u0013s\u0010\nVgC$O3\u017b\u0003J \u000bQAy\t%\u0019TI";
        objectArray[101] = "\u0000P\fi-J\u000fV\u000b\u007fA\u001fXN\u0011m \u0012D(Qu|\u000e\u000fI\u0013`+\u0011?\u0016\n>#N^Y\u0006t1t";
        objectArray[102] = "\r=6\u0002U>Rma]l\u009a6bcX\u000f*Kdb\r\\";
        objectArray[103] = "yc.R\u0007`?n5\tx`.x3D\u0018\u0004>p-]\u00069ya68";
        objectArray[104] = "\u0013Ef3\u001anUH}hedNBq0\u0019\n\u0013Ef3\u001anUH}he3\u0011Xw8\u0006hH\u0007$+e0TJ~&\u0001vYQ%Y";
        objectArray[105] = "w<\u0001$>]v/Z Q\u0003\u0011kA<;Pu-L'`/+,N$.Km!U\u007fQ";
        objectArray[106] = "\u0010_\u0016v\u0007BO\u000fA)>s+\u0005Bl@BB\u0003@\u007fQ";
        objectArray[107] = "o\u000f\b-$O,\n\u001a(,5.H\tOuDkOE.7Q<Pus8\b,\u0005\u00141-_35I>tOfT\u000b+#PV";
        objectArray[108] = "FP_34d\u001dRSo^`L\u0017k5:JL\u0010Y81bZk\u001d)?bMU\u0012/8t!";
        objectArray[109] = "\u001eG%0r~\u001c_ 6e\u001e\u0159-sv|nMSt'bz\u0018";
        objectArray[110] = "\u0019A,\u000b?\u000bZD>\u000e7qK\u001c4\u0011/\rM:?1(\u001c[\u00167\u0015RMQF+Y3\u000fD\u00114ik\u0011A\u0006aT2\u001aR\u0012hin\u0000\u001d\u0001a\b,\u0015J\u001eQ";
        objectArray[111] = "O\u0007H\u0013\u0010EI\u0005[\u0002jC\u0018Fx\f\u0011T\u0011SE3\u0003H\bW4W\u0017^\u001fEP\u0011\u001aED:";
        objectArray[112] = "P\u0016q_\u0007\u0005\b\f`U\f;\f\u0010`\u0005ZW>@ Z\u0002;\u0011\rr^ZI\u0013\u001c$\u0001=";
        objectArray[113] = "\u000eSi%8\u0019X\b!|hwl\"R\u0004\u001e;lo \u007f(\u0011W\u0001v$`H\u0007";
        objectArray[114] = "\u0018sd)jx\u001ab2v\ro\r\u007fjua]Y;:,3\n\u001a3wchg\u000fb4/\r";
        objectArray[115] = "TmKV]\u0015_{HA<HBw\b:\u0000_\u0012}D[BJEbt";
        objectArray[116] = "\u0007OK]\u0002d\u001e^ARy$\u0016ZkS\u0010#0AEK\u001e9\u0016@\\3\u0001/\u0015\u001dGA\u0003>CB \u0002\t9\nBZ_I?E&";
        objectArray[117] = "\u001e\u0018\"M\u0014rF\u00164K{tN\tS\b\u0015`B\u0007nO\u0004{'\u0004=\u0004\u001eo\u001aC,\u001f{lI\b6\u000bF+X\u0013S";
        objectArray[118] = "G^\u0007(Z\nF_EqY;\u0015U[3n\u0002F\u0003\u0001KAK\u0010\tY9CZFV>";
        objectArray[119] = "cr;UBJ<\"l\n{\u01beX\"/\t\u001d\f&(5\f\u0000";
        objectArray[120] = "' $8tK1+wyHC'\u007f)|4T0K%{4X,\u007f3\u0007%B0/4m3TshH68_;t2kxYt\u0010";
        objectArray[121] = "v[2(M_)\u000bewt\u00d9M\u000b&t\u0012\u00193\u0001<q\u000f";
        objectArray[122] = "\u001eZx\u0005`s\u0015L{\u0012\u0001(\fK\u0001\u0004q4e\u000e Scr\u0004A,\u0019qH";
        objectArray[123] = "cQ\u0005cK1&[Amr\t\u0012,>V?HcQ\u0005cK1&[Am";
        objectArray[124] = "NXz#Hg\u0011\b-|q\u013fuRm8K$\u0019\u0005o\"\u0003";
        objectArray[125] = "`60o\u0019`&%uc&}u+jkJO!o:2\u001c\u0018bgw}Cuw641&`ymi3^&j(e\f";
        objectArray[126] = "Va\u0004d''\u0012o\u000e2s\u001d\u0001m\u00013\u001e#\b6\u0005e\u007fl\u0004|\u0017_";
        objectArray[127] = "=GF\u0018\u0012r=\u001a\u0018Bxc9^\u001aRx4>V\u0017W\u001cr3ML(A6#G\u001cK\u001ao|\u0014\u000f(I~%U\u0019R\u0014>#\u001a}";
        objectArray[128] = "jT.-N!\"[#3BD6Q0;\u0013))8u=\t>=St9\u001c%,8u=\u0010\u007fj\u000213\u001a)>8";
        objectArray[129] = "\\\u0013\u00000P \\PV.lt@\u001dk#\brQ\u0000V()rK\b^#\u0016\u001b\u0014\u000fIqQk_\u000eHw\b\u001b";
        objectArray[130] = "\u001c*iE3xK(s\r\n}\u00120s\u0000Ly\t\u0010u\u0019gov>j\u00020-\u001aih\u0018x\u0014";
        objectArray[131] = "\r)\txioH#MvPVr^8\u0017n-O}Ln+'\u000bs";
        objectArray[132] = "\u0018xCN7y\u001ao\u0010Ob\tNz\u0007t7b@o\u001aC<u!-\u0006\\0vEk\u000bGk\t";
        objectArray[133] = "x<T\u007fu\u0000p}_gD\u001buaMv\u0003\u000b\u001caQ{6\bld\\y*ex<T\u007fu\u0000p}_gD";
        objectArray[134] = "\u001e)`gT,Ay78m\u043f%v5=\u000e8Xp4h]";
        objectArray[135] = "Z\u0004\u0002j!\u0017\u001fY\u000e,d~\u0006]\u0017\u0012$\u001e\t\rT/o\u0017\u001eDP\u0012$N\u000eLS{a\u0013\u0002\n\u0016\u0012";
        objectArray[136] = "F6\u00128)G\u0019fEg\u0010\u01bc}f\u0006dv\u0001\u0003l\u001cak";
        objectArray[137] = "(TlVs\u0005?U1J\u001f\u000f5T<Cs=a\u0017`\u001f\u001fSaK!H`\u000e<\u0016g^\u001f";
        objectArray[138] = "vW\u0006_o\u001f0Z\u001d\u0004\u0010\u00004N\u0015I\u0010A1X\u001eJt\u0007<CE5)A-\u0010\u0019\ttC!V\t5";
        objectArray[139] = "^>Os\u001b`\u001d;]v\u0013\u001a\biNV\fV\nj[l\u0012fg8C,\f*\u0006zV{\u0013\u001a[u\u000fkF{\u0019`Xtv&\u00169H!\u0017d\u0003nW\u0011";
        objectArray[140] = "b%t4,h)uw?$R4ss\u001ey47suE./)tp!h\"2/\u000f";
        objectArray[141] = "J\u0012{A'F\u0013J\u0019\u0002-I\fG^\u0012DP\u001f[|\u0002y\u0017\u000e@\u0019G|OLIr\u001e$-";
        objectArray[142] = "\u001f P3\u0000\rH\"J{9\u001b\u00187A\t\u0000\u0000\u001bgV9E\u0013\t?L\t\b\u0011\u0013/IsUQ\u0015`-";
        objectArray[143] = "\u0002gex}_Dt tBB\u0017z?|.p@9a*y'@{-q=C\u0006v6*B_\u001b<<$:\u0019\by0\u001b";
        objectArray[144] = "Z9F>]1]hX*\bO\u0018nE#[2\u0007h%<L&\u0006<O/\n%\u0007\u0005A/W=\u000euD\"U!c<\u0019>Q/\rjBv\b\u007fc<\u00183[5\bw\u001f-S,c";
        objectArray[145] = "K*V7mn\u000ew\u0001g\u0007?\u001a36?c-\u001aOT':*G.\u00162m5w";
        objectArray[146] = "\u007f0D\u001a9\" `\u0013E\u0000\u0139D9SC`\"-6@\u000ez";
        objectArray[147] = ">K%:\u0001\u001f<Zsef\b+G+f\n:\u007f\u0003{<_m?E x\u0016\u0012vC40f";
        objectArray[148] = "/k\b&H\t m\u000f0$Lqa\u0004KYYav\u0017v\u001eHz\u0013";
        objectArray[149] = "m\u0015M*xV3RV>;<;FQ\u001c,W7FQD|\u0003mQRu.W(Y\u0016D";
        objectArray[150] = "bqM\u0004mmmwJ\u0012\u0001)0lK\u0017lS g]\f\u007fngvFi=\"`s\u001c\b\u007f77l,";
        objectArray[151] = "\u0007ewRj5Pgm\u001aS2\u0017vc\u0014>\u0012\n}d\t<$\u0017rv\t4?m!w\u001a9&\tgz\u0001bYWfx\u0002,=\u0011kcYS3\u0013f0Q?d\u0011|xh";
        objectArray[152] = "\u0014\u0005w8{#R\blc\u0004<S\u0012~.~&H\u0017\u0005/j6K\u00068h{-.\u0005k#a9\u0013Bz8\u0004}S\no-`;^\u00114R";
        objectArray[153] = "\u00016FX:*\u000e0ANVuB#]\\*sDN\\_ix_uWIjo>";
        objectArray[154] = "\u007f\u000b;s+jp\r<eG=,\u001f\u0013z#T.\u000b$&~31\u000f:uGj'I8$&%+\u0003*\u001e";
        objectArray[155] = " =\u0000AOj\"gK\u00161}!{\u0010P\u007fa'd\u0018TMg;nq\u0012Lt7~\u0015TAol\u0001KUCl\"e\rXX7]";
        objectArray[156] = "\f4>j\r\u0013Nk6?\u0005pNi{LU\u0016^iccQ\u001c5:`=^JTulwLp\u0004tavX\nY4g9<";
        objectArray[157] = "&\u001e%&\u000e\u0013mN&-\u0006)pH\"\u0012[RdL1:6\u0013bW4(RUoLoW";
        objectArray[158] = "q\u0019o\u000eIHs\b9Q._d\u0015aRBm0Q1\b\u0013:6\u0011`XB\u00049\u0017gN.";
        objectArray[159] = "MR\u0000(i\u0013\b\u000f\fn,z\b\u0005)1.\u0006t]\u001518\u0016JR\u00136.z";
        objectArray[160] = "\u0019\rSi=}MQ^qg\u0005K[\u000b`U<\u0019\u0004U\u0018zuN\u0007\tjxd\u0018Xn";
        objectArray[161] = "\u000ffGmz/\u0002o\u0005d@\u0006 Kg\u0001/)\u001cn\u0001c\" ^g";
        objectArray[162] = ";9|rVOdi+-o\u028a\u0000ih.\t\t~cr+\u0014";
        objectArray[163] = "t(CMk)|iHUZ(wwHw3(m|'M;,b|WH6.~\u0011";
        objectArray[164] = "?+9\u0016\r&cuf\fgv]!*\u001a\rh9g'\u0001V\u0017";
        objectArray[165] = "yKC\u0000SPiCI\u0010,\u0007iKQ\u0013Wj'M\u0010\r\u0016\u000bhAZ\u001f,";
        objectArray[166] = "?IKn!X|LYk)\"i\u001eJ\fpS;\t\u0006m2Fl\u001660=\u001f|CWr(Hcs";
        objectArray[167] = "4\u007f\"8\u000frc}8p6a$`#o6'?ofy\u0006b,}>c6/.g.fLrnaa\u0002";
        objectArray[168] = "]\u0006(<JqR\u0000/*& \u000f\u0002I,H>\u0007\u0000tkY%bB8l\\\u007f\u0003\u0000-;CO";
        objectArray[169] = "hB#\u0006g\u0017-Hg\b^\u0003/\u00046\r%nj\bb\u0013n\u000f(\u001d5\f^P1C=S?\u001f=\t/i";
        objectArray[170] = "z\u0014g8\b\u0012$\u0004|yn@c,m3\u0012)!Pl+\u000fJz\t3x\u001c)'\u0010m%\u0002\u0017(\u0016j3n";
        objectArray[171] = "rF;==\u0012$\u00136.jt.Bw41\u0018\u001c\u00136kmLK\u0015v&<\u000b/S{=gtz_m%2\u000e'\u001fkjV";
        objectArray[172] = "]:_:\u0003oR<X,o*\u001e8S>\nQ[rS/S8\u001e/_i\u0016Q";
        objectArray[173] = ",D\u0015Lm.jI\u000e\u0017\u00121jP\u001dZi\u0015wE\u0007&(7dS\u0018Bn:\u007f\bg\u0018upt\u0003\u0006Wy:f9";
        objectArray[174] = "2\u0010U1/\u0001m@\u0002n\u0016\u039f\t\u0019Bhv\u0001`\u0016Q%l";
        objectArray[175] = "5TQ|t\u001f?NTaH\u001ahU+{$\rhOk$/[g\u0013\nk#\u0011u)[gr\u00079WQ}w\u001a\u0005";
        objectArray[176] = "PJL\bIfR[\u001aW.{EFyOTuNU\"\tSfBEFO^}\u0019:";
        objectArray[177] = "7VDs0\u0010!\u0016^h\t\n=_Fos\u001d\u0016A]Ht\u00144&\u0007\u007f4\n`GEjc\u0015P\u001aJ3s@1X_dlp";
        objectArray[178] = "\u0006\u001a_\u000frGO\b\u0000\u0001|\u007fT\u0017\u0003\tB@\u0001Kf\te\u0011\u0004\u0017\u0014\u000btG[p";
        objectArray[179] = "cV|H\u007fAxJ'G\u0013@}CrFD\u0017#\u0014***Eq\u0014,\u0014r_`\u001e'";
        objectArray[180] = "0E{H}pfA\u007fWC6ZBf\\)e>\u0004kGr\u001a`\u0005iD<~&\br\u001fC";
        objectArray[181] = "+&\u007f[\u0005\u0002m+d\u0000z\u000bh&dU\u0001'~=jK\u0017-x `1@\u001bc1rU\u0006\u0016xj\r\u000f\u001d\\sal@\u0011\u0016a[";
        objectArray[182] = "_M\n\u001c+K\u0006\u0015h@.\\:\u001c\f\\% \u0019\u001b\u0019D6\u001d^\n\u0002!";
        objectArray[183] = "\u001c\u0011'\rU\u0011CApRl\u041e'\u001b0\u0016VRKL2\f\u001e";
        objectArray[184] = "4\u0004\u0014\u001fYq;\u0002\u0013\t5.p1\u0010\nI>\u000bB\u0012HWuj\r\u001e\u0002EO";
        objectArray[185] = "/v\u0001:\u0010Y)wTi~\u024a\u0010uE8\u0013H.zC?\u0005$";
        objectArray[186] = "\\v\u001fjZ\b\u0014y\u0012tVm\u000e}\u0018o\u0006\t\b\u001aGj\u0015\u0007\u001a~\u0001g\u000e\\e#\u0011u\u001aP\u0000k\u001ex\u0004\\e";
        objectArray[187] = "fg98y! t|4F<szc<*\u000e\"=?dyYgxh\"6&.~|jF!\u007f<`d>glyl[";
        objectArray[188] = "g*2V\u001c(8ze\t%\u05d9\\!:IFl<6k\u0000G";
        objectArray[189] = "D\u001fMkFB\u001bO\u001a4\u007f\u04de\u007f\u0016Z2\u001fB\u0016\u0019I\u007f\u0005";
        objectArray[190] = "HJ.YSX\u0003\u001a-R[b\t\u0018/S\u0006bK\f'B\u0014\u0006\r\u0001<\u0019k\\\u0016K7\u0012\n\u0013\u001a\u0001%(RY\n\u0000m\u0012\u0019\t\t\u000be(";
        objectArray[191] = "\"rz-0l:sx#\u000b8/4K0o:B(d8d(x8l2tW";
        objectArray[192] = "\u0011e2Stm\nyi\\\u0018l\u000fp<]O;Q%e1h~^o4^\u007f\u007f\u0003s";
        objectArray[193] = "M\u0001aR$,MB7L\u0018lW\u0013=@esQs\"Wqr\u0005\u00191\u0011rs<B JisF\u001f`L&\u0017";
        objectArray[194] = "\u000fR`9mEP\u00027fT\u04634\r5c7QI\u000b46d";
        objectArray[195] = "<;}kT d!la_\u001ek1}5\u0002I>a,mn'l`y:\bq9mjm";
        objectArray[196] = "`x\u0010ezqb\"[2\u0004eg%\u0007p\u0004'`6\u000bs`am-P\f5m{5\u0005vh-}za";
        objectArray[197] = "VkN\u0005\\G\u0003?G\u0016\u0000,\n9#\u0007\u0015F\r>L\u001c\t\u001d\u0002";
        objectArray[198] = ">ws\u00110\u0017uvr\u0017igfbETl\nau\u000b\u0014p\u0015mfoR}\u000e6\u00195I7\u0005=xzE}\u0017\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[199] = "H\tp}\u00196\u0017Y'\" %s\fviK=\u001eXpe\u0018L\u0016\u0006kpQ!B\u0000g# ";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AntiSpam.C(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                AntiSpam.m[n] = clazz = Class.forName(AntiSpam.n[n]);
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
        Field field = AntiSpam.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AntiSpam.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AntiSpam.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = AntiSpam.n[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiSpam.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiSpam.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiSpam.o(clazz3, string2, clazz2)) != null) {
                    AntiSpam.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiSpam.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiSpam.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiSpam.D(502608672907186L, 0L);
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
        Method method = AntiSpam.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AntiSpam.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AntiSpam.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = AntiSpam.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = AntiSpam.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiSpam.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiSpam.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiSpam.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiSpam.D(502608672907186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiSpam.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiSpam.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiSpam.D(502608672907186L, 0L);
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
            if (c == '\u00dc' || c == '\u00ce' || c == '\u00fe' || c == '\u00f1') {
                field = AntiSpam.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AntiSpam.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AntiSpam.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite m(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AntiSpam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AntiSpam.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiSpam.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AntiSpam.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle3() {
        try {
            return MethodHandles.lookup().findStatic(AntiSpam.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
    static <T> T m(Object... args) { return null; }
}


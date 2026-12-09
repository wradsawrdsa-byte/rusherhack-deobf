/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import java.util.Random;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_640;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ModuleCommand$6;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.Rusherhack$121;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$294;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Spammer
extends ToggleableModule {
    private int field405;
    private TextConfiguration field621;
    private final EnumSetting<Rusherhack$294> field384;
    private final Rusherhack$121 string27;
    private final NumberSetting<Double> method58;
    private final StringSetting invoke115;
    private final Timer string49;
    private final BooleanSetting field141;
    private final StringSetting field283;
    private final NumberSetting<Double> decrypt5;
    private static String string41;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    @Override
    public String getMetadata() {
        long l = a ^ 0x6F73CF7121C6L;
        Spammer module_A8CD24 = this;
        return module_A8CD24.field405 + "/" + module_A8CD24.string27.invoke52().size();
    }

    @Override
    public void onDisable() {
        long l = a ^ 0x48CFDABBC7F4L;
        this.field405 = 2 & 5;
    }

    private String field392(Predicate<class_640> object) {
        Object object2;
        block11: {
            block12: {
                String string;
                Object object3;
                block10: {
                    Predicate predicate;
                    block9: {
                        long l = a ^ 0x78A999D28FA2L;
                        Spammer module_A8CD24 = object4;
                        Object object4 = object;
                        object = module_A8CD24;
                        object3 = class_6402 -> {
                            boolean bl;
                            block5: {
                                block6: {
                                    long l = a ^ 0x7ED10EB01F4AL;
                                    String string = Spammer.i();
                                    try {
                                        try {
                                            bl = class_6402.method_2966().equals((Object)Globals.mc.field_1724.method_7334());
                                            if (string != null) break block5;
                                            if (!bl) {
                                            }
                                            break block6;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Spammer.a(class_1512);
                                        }
                                        return 3 >> 1;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Spammer.a(class_1513);
                                    }
                                }
                                bl = false;
                            }
                            return bl;
                        };
                        string = Spammer.i();
                        try {
                            try {
                                predicate = object4;
                                if (string != null) break block9;
                                if (predicate != null) {
                                }
                                break block10;
                            }
                            catch (class_151 class_1512) {
                                throw Spammer.a(class_1512);
                            }
                            predicate = object3.and((Predicate)object4);
                        }
                        catch (class_151 class_1513) {
                            throw Spammer.a(class_1513);
                        }
                    }
                    object3 = predicate;
                }
                object2 = object4 = ServerStateImpl.field482.getOnlinePlayers().stream().filter((Predicate)object3).toList();
                try {
                    try {
                        if (string != null) break block11;
                        if (!object2.isEmpty()) break block12;
                    }
                    catch (class_151 class_1514) {
                        throw Spammer.a(class_1514);
                    }
                    return null;
                }
                catch (class_151 class_1515) {
                    throw Spammer.a(class_1515);
                }
            }
            object2 = object4.get(new Random().nextInt(object4.size()));
        }
        return ((class_640)object2).method_2966().name();
    }

    private void field287(boolean n) {
        int n2;
        Spammer module_A8CD24;
        block4: {
            long l;
            block5: {
                l = a ^ 0x2A2ADE192D4CL;
                String string = Spammer.i();
                int n3 = n;
                module_A8CD24 = this;
                try {
                    try {
                        n2 = n3;
                        if (string != null) break block4;
                        if (n2 == 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Spammer.a(class_1512);
                    }
                    Spammer module_A8CD242 = module_A8CD24;
                    module_A8CD242.field621.write(module_A8CD242.string27);
                }
                catch (class_151 class_1513) {
                    throw Spammer.a(class_1513);
                }
            }
            long unused0 = 0x2B96B20BE219B60CL ^ l;
            long unused1 = 0x3EF47165BEE39D03L ^ l;
            module_A8CD24.field621 = TextConfiguration.createConfiguration("spammer", ((String)module_A8CD24.invoke115.getValue()).replace(".txt", "")).allowNewLines();
            n2 = 5 >> 3;
        }
        module_A8CD24.field621.read(module_A8CD24.string27);
        module_A8CD24.field405 = n2;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void method45(EventUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [10[CASE]], but top level block is 22[UNCONDITIONALDOLOOP]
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

    @Override
    public void onEnable() {
        long l = a ^ 0x67632498C2D5L;
        Spammer module_A8CD24 = this;
        module_A8CD24.field287((3 ^ 3) != 0);
        module_A8CD24.field349();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field349() {
        block10: {
            int n;
            File[] fileArray;
            String string;
            Spammer module_A8CD24;
            long l;
            block9: {
                l = a ^ 0x6F38E812344BL;
                module_A8CD24 = fileArray2;
                String string2 = Spammer.i();
                module_A8CD24.invoke115.getOptions().clear();
                string = string2;
                long unused0 = 0x4BD207B63FA8284L ^ l;
                fileArray = fileArray2 = Configuration.CONFIG_DIRECTORY.resolve("spammer").toFile();
                try {
                    try {
                        if (string != null) break block9;
                        if (!fileArray.exists()) break block10;
                    }
                    catch (class_151 class_1512) {
                        throw Spammer.a(class_1512);
                    }
                    fileArray = fileArray2;
                }
                catch (class_151 class_1513) {
                    throw Spammer.a(class_1513);
                }
            }
            File[] fileArray2 = fileArray.listFiles();
            int n2 = fileArray2.length;
            int n3 = n = 2 & 5;
            while (n3 < n2) {
                block11: {
                    File file = fileArray2[n];
                    try {
                        try {
                            long unused1 = 0x7C9DD4148D7D7903L ^ l;
                            n3 = file.getName().endsWith(".txt") ? 1 : 0;
                            if (string != null) continue;
                            if (n3 == 0) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw Spammer.a(class_1514);
                        }
                        String[] stringArray = new String[3 >> 1];
                        stringArray[3 ^ 3] = file.getName();
                        module_A8CD24.invoke115.addOptions(stringArray);
                    }
                    catch (class_151 class_1515) {
                        throw Spammer.a(class_1515);
                    }
                }
                n3 = ++n;
            }
        }
    }

    public Spammer() {
        super("Spammer", "Spams chat", ModuleCategory.CHAT);
        boolean bl;
        Spammer module_A8CD24;
        long l;
        block4: {
            block5: {
                l = a ^ 0x4CE2C736CCA2L;
                long unused1 = 0x3C34DF34C9B2991FL ^ l;
                unused1 = 0x1BD4A2C41A9134B8L ^ l;
                Spammer module_A8CD242 = this;
                long unused4 = 0x5D82BEF943DF67B8L ^ l;
                unused4 = 0x41A04C49703DE782L ^ l;
                unused4 = 0x160FC4BB5AA2FCECL ^ l;
                this.invoke115 = new StringSetting("File", "Choose which file to use for spammer", "default.txt").onChange(object -> {
                    long l = a ^ 0x417A4188DC6BL;
                    Spammer module_A8CD24 = object2;
                    Object object2 = object;
                    Object object3 = object = module_A8CD24;
                    ((Spammer)object3).field287((3 & 4) != 0);
                    ((Spammer)object3).field349();
                });
                String string = Spammer.i();
                long unused5 = 0xAEFF92BEFFC7287L ^ l;
                Spammer module_A8CD245 = this;
                module_A8CD245 = this;
                module_A8CD245 = this;
                long unused7 = 0x7758DF6430F49679L ^ l;
                unused7 = 0x54458708CC8FA3DDL ^ l;
                module_A8CD245.field384 = new EnumSetting<Rusherhack$294>("Mode", "Choose how messages are picked from the spammer file", Rusherhack$294.IN_ORDER);
                Spammer module_A8CD246 = this;
                long unused9 = 0x1D16DCF00C0DB6F4L ^ l;
                unused9 = 0x844F6098619EAF9L ^ l;
                module_A8CD244.field141 = new BooleanSetting("Whisper", "Privately message players on the server rather than post in public chat", (3 & 4) != 0);
                Spammer module_A8CD247 = this;
                long unused11 = 0x2B0C446C79F427FL ^ l;
                unused11 = 0x1F13D42EADCF95B8L ^ l;
                module_A8CD246.field283 = new StringSetting("Command", "msg");
                Spammer module_A8CD248 = this;
                long unused12 = 0x77544921F89B482L ^ l;
                module_A8CD244.method58 = new NumberSetting<Double>("Delay", 5.0, 0.1, 30.0);
                Spammer module_A8CD249 = this;
                long unused13 = 0x2222338A57FCEAFCL ^ l;
                module_A8CD243.decrypt5 = new NumberSetting<Double>("RandomDelay", 0.0, 0.0, 10.0);
                Spammer module_A8CD2410 = this;
                module_A8CD243.string49 = new Timer();
                module_A8CD243.field405 = 3 >> 2;
                Spammer module_A8CD2411 = this;
                this.string27 = new Rusherhack$121();
                long unused14 = 0x6C613249EED45F1CL ^ l;
                this.field621 = TextConfiguration.createConfiguration(EnchantReference.$("1A#\\/T0"), "default").allowNewLines();
                Setting[] settingArray = new Setting[4 ^ 5];
                settingArray[5 >> 3] = this.field283;
                this.field141.addSubSettings(settingArray);
                String string2 = string;
                try {
                    try {
                        Spammer module_A8CD24 = this;
                        module_A8CD24 = module_A8CD24;
                        bl = module_A8CD2412.field621.getFile().exists();
                        if (string2 != null) break block4;
                        if (bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Spammer.a(class_1512);
                    }
                    bl = (5 >> 2) != 0;
                    break block4;
                }
                catch (class_151 class_1513) {
                    throw Spammer.a(class_1513);
                }
            }
            bl = false;
        }
        module_A8CD24.field287(bl);
        Spammer module_A8CD2413 = this;
        module_A8CD2413.field349();
        Setting[] settingArray = new Setting[5];
        settingArray[5 >> 3] = this.invoke115;
        settingArray[5 >> 2] = this.field384;
        settingArray[2] = this.field141;
        settingArray[3] = this.method58;
        settingArray[4] = this.decrypt5;
        module_A8CD2413.registerSettings(settingArray);
    }

    private void field62(String object) {
        Object object2;
        block46: {
            int n;
            block45: {
                String string;
                block43: {
                    block44: {
                        String string2;
                        block40: {
                            String string3;
                            block42: {
                                block41: {
                                    long l;
                                    block37: {
                                        Object object3;
                                        block39: {
                                            block38: {
                                                block34: {
                                                    Object object4;
                                                    block36: {
                                                        block35: {
                                                            block31: {
                                                                Object object5;
                                                                block33: {
                                                                    block32: {
                                                                        l = a ^ 0x259B4457C5AL;
                                                                        string = Spammer.i();
                                                                        Spammer module_A8CD24 = object2;
                                                                        object2 = object;
                                                                        object = module_A8CD24;
                                                                        try {
                                                                            long unused0 = 0x7742DCD535E76708L ^ l;
                                                                            n = ((String)object2).contains("<random_player>");
                                                                            if (string != null) break block31;
                                                                            if (n != 0) {
                                                                            }
                                                                            break block32;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw Spammer.a(class_1512);
                                                                        }
                                                                        string2 = ((Spammer)object).field392(null);
                                                                        object5 = string2;
                                                                        try {
                                                                            if (string != null) break block33;
                                                                            if (object5 == null) break block32;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw Spammer.a(class_1513);
                                                                        }
                                                                        long unused1 = 0x570E5B8216A6E25L ^ l;
                                                                        object2 = ((String)object2).replace("<random_player>", string2);
                                                                    }
                                                                    object5 = object2;
                                                                }
                                                                long unused2 = 0x25E26334AB7DADB6L ^ l;
                                                                n = ((String)object5).contains("<random_player_friend>");
                                                            }
                                                            try {
                                                                if (string != null) break block34;
                                                                if (n != 0) {
                                                                }
                                                                break block35;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw Spammer.a(class_1514);
                                                            }
                                                            string2 = ((Spammer)object).field392(class_6402 -> {
                                                                long l = a ^ 0x70DD282D14B1L;
                                                                return RusherHackAPI.getRelationManager().isFriend(class_6402.method_2966().name());
                                                            });
                                                            object4 = string2;
                                                            try {
                                                                if (string != null) break block36;
                                                                if (object4 == null) break block35;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw Spammer.a(class_1515);
                                                            }
                                                            long unused3 = 0x7127A07828F61899L ^ l;
                                                            object2 = ((String)object2).replace("<random_player_friend>", string2);
                                                        }
                                                        object4 = object2;
                                                    }
                                                    long unused4 = 0xCA70684113A1890L ^ l;
                                                    n = ((String)object4).contains("<random_player_nonfriend>") ? 1 : 0;
                                                }
                                                try {
                                                    if (string != null) break block37;
                                                    if (n != 0) {
                                                    }
                                                    break block38;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw Spammer.a(class_1516);
                                                }
                                                string2 = ((Spammer)object).field392(class_6402 -> {
                                                    boolean bl;
                                                    block5: {
                                                        block6: {
                                                            long l = a ^ 0x608B82F1D9B9L;
                                                            String string = Spammer.i();
                                                            try {
                                                                try {
                                                                    bl = RusherHackAPI.getRelationManager().isFriend(class_6402.method_2966().name());
                                                                    if (string != null) break block5;
                                                                    if (!bl) {
                                                                    }
                                                                    break block6;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw Spammer.a(class_1512);
                                                                }
                                                                return (2 ^ 3) != 0;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw Spammer.a(class_1513);
                                                            }
                                                        }
                                                        bl = false;
                                                    }
                                                    return bl;
                                                });
                                                object3 = string2;
                                                try {
                                                    if (string != null) break block39;
                                                    if (object3 == null) break block38;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw Spammer.a(class_1517);
                                                }
                                                long unused5 = 0x65355BE1AD811F22L ^ l;
                                                object2 = ((String)object2).replace("<random_player_nonfriend>", string2);
                                            }
                                            object3 = object2;
                                        }
                                        long unused6 = 0x7B1A60311212BBA2L ^ l;
                                        n = ((String)object3).contains("<random_player_enemy>") ? 1 : 0;
                                    }
                                    try {
                                        if (string != null) break block40;
                                        if (n != 0) {
                                        }
                                        break block41;
                                    }
                                    catch (class_151 class_1518) {
                                        throw Spammer.a(class_1518);
                                    }
                                    string3 = string2 = ((Spammer)object).field392(class_6402 -> {
                                        long l = a ^ 0x480A785E261BL;
                                        return RusherHackAPI.getRelationManager().isEnemy(class_6402.method_2966().name());
                                    });
                                    try {
                                        if (string != null) break block42;
                                        if (string3 == null) break block41;
                                    }
                                    catch (class_151 class_1519) {
                                        throw Spammer.a(class_1519);
                                    }
                                    long unused7 = 0x32E46434FD70A4C5L ^ l;
                                    object2 = ((String)object2).replace("<random_player_enemy>", string2);
                                }
                                string3 = ((Spammer)object).field141.getValue();
                            }
                            n = ((Boolean)((Object)string3)).booleanValue() ? 1 : 0;
                        }
                        try {
                            if (string != null) break block43;
                            if (n != 0) {
                            }
                            break block44;
                        }
                        catch (class_151 class_15110) {
                            throw Spammer.a(class_15110);
                        }
                        string2 = ((Spammer)object).field392(null);
                        Globals.mc.field_1724.field_3944.method_45730((String)((Spammer)object).field283.getValue() + " " + string2 + " " + (String)object2);
                        return;
                    }
                    n = ((String)object2).startsWith("/") ? 1 : 0;
                }
                try {
                    try {
                        if (string != null) break block45;
                        if (n != 0) {
                        }
                        break block46;
                    }
                    catch (class_151 class_15111) {
                        throw Spammer.a(class_15111);
                    }
                    n = ((String)object2).length();
                }
                catch (class_151 class_15112) {
                    throw Spammer.a(class_15112);
                }
            }
            try {
                if (n > (2 ^ 3)) {
                    Globals.mc.field_1724.field_3944.method_45730(((String)object2).substring(3 & 5));
                    return;
                }
            }
            catch (class_151 class_15113) {
                throw Spammer.a(class_15113);
            }
        }
        Globals.mc.field_1724.field_3944.method_45729((String)object2);
    }

    public ModuleCommand invoke134() {
        Spammer module_A8CD24 = this;
        return new ModuleCommand$6(module_A8CD24, module_A8CD24);
    }

    public static void string97(String string) {
        string41 = string;
    }

    public static String i() {
        return string41;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x597B;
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
                throw new RuntimeException("org/rusherhack/client/impl/Spammer", exception);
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
            Spammer.c[n2] = Spammer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Spammer.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Spammer" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 3;
            case 1 -> 13;
            case 2 -> 43;
            case 3 -> 16;
            case 4 -> 30;
            case 5 -> 4;
            case 6 -> 9;
            case 7 -> 2;
            case 8 -> 62;
            case 9 -> 25;
            case 10 -> 46;
            case 11 -> 44;
            case 12 -> 26;
            case 13 -> 31;
            case 14 -> 27;
            case 15 -> 18;
            case 16 -> 49;
            case 17 -> 32;
            case 18 -> 51;
            case 19 -> 63;
            case 20 -> 15;
            case 21 -> 21;
            case 22 -> 33;
            case 23 -> 24;
            case 24 -> 22;
            case 25 -> 54;
            case 26 -> 53;
            case 27 -> 28;
            case 28 -> 1;
            case 29 -> 12;
            case 30 -> 19;
            case 31 -> 29;
            case 32 -> 41;
            case 33 -> 61;
            case 34 -> 60;
            case 35 -> 42;
            case 36 -> 34;
            case 37 -> 36;
            case 38 -> 10;
            case 39 -> 56;
            case 40 -> 0;
            case 41 -> 7;
            case 42 -> 20;
            case 43 -> 50;
            case 44 -> 35;
            case 45 -> 57;
            case 46 -> 37;
            case 47 -> 40;
            case 48 -> 48;
            case 49 -> 11;
            case 50 -> 14;
            case 51 -> 38;
            case 52 -> 52;
            case 53 -> 5;
            case 54 -> 17;
            case 55 -> 6;
            case 56 -> 58;
            case 57 -> 55;
            case 58 -> 45;
            case 59 -> 23;
            case 60 -> 39;
            case 61 -> 47;
            case 62 -> 59;
            default -> 8;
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
        Spammer.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "g\nj\u0015\"\"{\u0010hI86k\u0013#X<>m\u0016y\u00159:x\u0014#\u057d";
        objectArray[1] = "]y~8XVCqdw:JDl";
        objectArray[2] = Integer.TYPE;
        Spammer.g[2] = "java/lang/Integer";
        objectArray[3] = "'\u0000Z=*e;\u001aXa0q+\u0019\u0013p4y-\u001cI=1}8\u001e\u0013\u023a";
        objectArray[4] = Void.TYPE;
        Spammer.g[4] = "java/lang/Void";
        objectArray[5] = Boolean.TYPE;
        Spammer.g[5] = "java/lang/Boolean";
        objectArray[6] = "-{}fX\u00031a\u007f:B\u0017!b4+F\u001f'gnfK\u0006+'y'D\u0010+n4\u001cO\u000e6Ju&L\u001f%|h)^\u001f-g";
        objectArray[7] = "r^A&\u0017`nDCz\rt~G\bk\ngx\u0002Um\u0017||@Or\u0000;T\u007fCz\ftqE\\i\u0007yx";
        objectArray[8] = "iC\nT\t]uY\b\b\u0013IeZC\u0019\u0014Zc\u001f\u001e\u001f\u000f\\o_\nT(\\tX\u0003\u001d(MrE\u0004\u0014\u001c";
        objectArray[9] = "OS\f\u0011//SI\u000eM5;CJE\\2(E\u000f\u0018Z).IO\f\u0011\u000e?TU\u0002Q:";
        objectArray[10] = "\u0003#~\tz-\b,oF\u001b#\u0003'k\u001c";
        objectArray[11] = "M\u0003N\\7XF\f_\u0013J@U\u000bVZ";
        objectArray[12] = "zb[\u0005RvfxYYHbv{\u0012HLjp~H\u0005As|>IB\u000et|~XDW-ByROOtCyY\\hb{tPNRAtcY";
        objectArray[13] = "\u0016\u0015,s\u0014G\u001d\u001a=<yC\u001d\u0006\twK^\u0019\u001a9w";
        objectArray[14] = "F\u0018\u0006h62F\u0018\u00114:=\\S\u0011*:([\"Csj";
        objectArray[15] = "a=H\u001b=J}'JG'^m$\u0001V#Vk![\u001b.OgaIP.K{=J\u001b,Pc\"N[+\u0011o=H\u001b\nQm'N[;mk)JG*Qm*";
        objectArray[16] = "v16\u0007*)_\b*\u001d(uE\u001c:\u001ecdB\u000f<[>bY\t0\u001b*)~\u0018-\u0001$iJF";
        objectArray[17] = "&T#;{\u0014-[2t\u0011\u00179W9?";
        objectArray[18] = Double.TYPE;
        Spammer.g[18] = "java/lang/Double";
        objectArray[19] = "~(Mf\u001e8b2O:\u0004,r1\u0004+\u0003?ttY-\u00189x4Mf\"8|8O:?(e.C&\u000b";
        objectArray[20] = ",of\u0010\u0003/0udL\u0019; v/]\u001e(&3r[\u0005.*sf\u0010446pR[\u0005.*sf";
        objectArray[21] = "j8\u000b<\u001d]v\"\t`\u0007If!Bq\u0003A`$\u0018<\u0006Eu&B\u0596";
        objectArray[22] = "F\u0013{yB@Z\ty%XTJ\n24_GLOo2DA@\u000f{yrZF\ry6^fL\u0015h>^R";
        objectArray[23] = "d)\u0003N\u0018[x3\u0001\u0012\u0002Oh0J\u0003\u0006Gn5\u0010N\u000b^bu\u0002\u0005\u000bZ~)\u0001N\u0007Ao.\b\u0005Dcd?\u0011\f\u000f";
        objectArray[24] = "\u000b\u0010\u007fNWF\")cTU\u001a8=sW\u001e\u000b?.u\u0012C\r$(yRWF\u00039dHY\u00067g";
        objectArray[25] = "N%hw\u0000+P-r8H+J'j\u007fA0\n\u0007qx]+I!l";
        objectArray[26] = "OJ6\u0006Q]SP4ZKICS\u007fKOAEV%\u0006BXI\u00167MB\\UJ4\u0006NGDM=M\reO\\$DFkAL4OLZY";
        objectArray[27] = "/U\u0017:Fo3O\u0015f\\{#L^wXs%I\u0004:Uj)\t\u0013{Z|)@^W[t&N\u0017aF{4N\u001fz";
        objectArray[28] = "qH\u001cmC\u0014t\u0007,e\u0001\u0018";
        objectArray[29] = ":\fBS%\u00021\u0003S\u001cI\u0001?\u0001QSe";
        objectArray[30] = "Vb1X\b\u0001Hj+\u0017@\u0001R`3PI\u001a\u0012S5\\B\u001d_b3\\";
        objectArray[31] = "E!`K\u007f\"E!w\u0017s-_jw\ts8X\u001b'T\"";
        objectArray[32] = ":]Gpf\u0001:]P,j\u000e \u0016P2j\u001b'g\u0004j=";
        objectArray[33] = "y>\u000eyJ\u0019y>\u0019%F\u0016cu\u0019;F\u0003d\u0004Ld\u0013";
        objectArray[34] = "Aa\u0007\u000e(L]{\u0005R2XMxNC6PK}\u0014\u000e;IG='L5[O\u007f\u0013";
        objectArray[35] = "~\t8~cHw\u0007;7 Fh\u0012=<gE3!4=kwo\t39bB";
        objectArray[36] = "\u001aD\f5^L\u001aD\u001biRC\u0000\u000f\u001bwRV\u0007~N/\u0003";
        objectArray[37] = "4fR!\u000f\u001f(|P}\u0015\u000b8\u007f\u001bl\u0011\u0003>zA!\u001c\u001a2:gz\u000e\u0002>f}n\u001e\u0001\u001aD|";
        objectArray[38] = "\u0012-\u0019G)\"\u000e7\u001b\u001b36\u001e4P\n7>\u00181\nG:'\u0014q\r\u0010(#\u00182P \t2\u0011>\n\u0000490>\u0010\b<2\u000f";
        objectArray[39] = "%{\rd@HP[\u0006kQ\u0007-C\u0015lXNE";
        objectArray[40] = "}\u0019e\"\u001a*c\u0011\u007fmx6y\u0013v'|>d\u0010@&@";
        objectArray[41] = "{XOh\u000b!xV\u0017oL#t\u0017ihQ'";
        objectArray[42] = "\u0013kSX\u0002\u0001fNV\u00172\t$B\u0002";
        objectArray[43] = "UsJ\"w~IiH~mjYj\u0003oib_oY\"lfJm\u0003\u0233";
        objectArray[44] = "8\u000b ASg&\u0003:\u000e>}>\u00063C\t{=\u0004";
        objectArray[45] = "Jr\u001b7UMTz\u0001x\bLRv\f;UkTa\b7\u0016";
        objectArray[46] = "\u0015D\u0000\u0004bH\u000bL\u001aK\u001e\\\u0011A\u0019\b";
        objectArray[47] = "\nS\t\u0001,G\u0016I\u000b]6S\u0006J@L1@\u0000\u000f\u001b[7^\u0016\u000f:F3W\u0017";
        objectArray[48] = "qvs\u0014=,mlqH'8}o:Y#0{j`\u0014.)w*r_.-kvq\u0014,6siuT+wSkpO#<]kyW.7z";
        objectArray[49] = ",c(li&*x6,\u0002(;u9sk+A !$z$  6%9O";
        objectArray[50] = "i>#Z2{f${U\u0002.;6\u001dCh\u001c:&:_d(,Z)Xe\u007f-$4\u0001?xWavYp$4a'S`G";
        objectArray[51] = "C\u0004>0\u0005t\u0015\u000f0'<jA\f/-{z(\u0004i8ViB\u0016?.Z\u0014C\u0004>0\u0005t\u0015\u000f0'<";
        objectArray[52] = "$n\u000fA\u0007,~hU\u0000;1um\u00058\u0006{%mRX\u0007!v?i\u0003\u000b,jg\n\u0003Z&z\u0004";
        objectArray[53] = "']sc\\9 Rs~.\u03cc\u001d]b6\u0017\u007fzM4oP";
        objectArray[54] = "'9`\t\u007f\n<8i_\u0004\u001a(5]\\a\u0018Evd[h\u001c5y+^`u";
        objectArray[55] = "X!Qu\u0011SW;\tz!\u0000\u000b9jxE\u0012\u000bE\u000b{\u001f\u001e\u0005{P)\u001eRf";
        objectArray[56] = "\u0006obDVBFtr N\u001d\u000ea\f\u0019LM\u0004gm\u0019[LG\f";
        objectArray[57] = ".\u0014[rlclKYi\u00160\u001eIJuzunF\u0005pr\u001c!\t[w\u007fl.F^\u007f\u0016";
        objectArray[58] = "k:\u001e8?\u001eha\u0003{\u0001]w\u0013\u0019'l!r-\u0003\u007fz^i,\n)\u0001";
        objectArray[59] = "dv?\u0011W\u001ak9:\u0019>\u0007=e*\"_\u0016;\tn\u0002P\u00062yaMU\u000e[2(F\u000e\rkbi\u0018Rj";
        objectArray[60] = "FVTNM\u0015C\u001aP\u0017=\u0017P]\u0010BQoU\u001d\u0013E@\u0005GK\u0005I=T@\u001d[H\r\u0004\u0001C\u0007/";
        objectArray[61] = "o\u0006?5h\u007f5\u0000etTs)\u0001009S4\n7-;e)\u0005%-3~SS&\"8q#\\i'0\u0018l\u00137 =hc\\2(T$9\n p3~?PaL";
        objectArray[62] = "\u0016\u000e/XfP\u001e\u001crA\u0007G\u0012\u0010&\\nK+\u001e&Lj-N\u000ey\u0001`\u001d\u001eO']\u0007";
        objectArray[63] = "}y`Xe\u001df\u007f:\u001e\u0007\u001d\u007f80Nbf}-8\u001b?]g(gW\u0007";
        objectArray[64] = "SI$\u0004\u0013{HH-Rh`PB#v\t`\\B_D\u0013i\tRaQ\u0002h\r9";
        objectArray[65] = "4\r5f9&3\u00025{K\u0116\u000e_2d'w~P}a/\u001e5P*x(}5\u0001 hK";
        objectArray[66] = "Z+&t_n\f (cfbV: `\u000bPX#7ifb\n? y\fp\\),\u0004";
        objectArray[67] = "\u0017\u001fl\u000e\u0019J\r\u001a3B!\r\u000e4hI]q\u0013\u0013gVBOS\bw2";
        objectArray[68] = "2\t\rPE?=F\bX,4p\u001c\u0018@V.k\u0019c\u0005U~u\u001d\u0002\u0005B\u007f6v\\CB#d\u0006S\fG+\r";
        objectArray[69] = "~\u0010\u0007iq9*\tI;\u001b|\u0017KG?w9gD\b:\u007fP(\u000bV=r 'DS5\u001b";
        objectArray[70] = "GC\u0016J~\u000e@L\u0016W\f\u05ba}B\u0004\u0017|Q\u0013AW\u0017r";
        objectArray[71] = ".#+\u001f\u00113pk~F/\u001d\u000fS\u0019{No!~{\u001e\u0010't'";
        objectArray[72] = "eu[\u0011GZ\"%QY\"Fw;U,E]p/D`N\u001bb!T\n\\Mt-)";
        objectArray[73] = "\r]\bfeb\u0018\u0018\u0013i\t5\u001c]1mm;\u0017L.o`+\u001c[\r\u000bwaL^\u0014plg\u0016\u0018v";
        objectArray[74] = "\u0007k{\u001dO\u0018\u000fy&\u0004.\u001b\rvk\u0019i\u000bd)oO\u001e\u0002Ty.\u0011Be\u0007k{\u001dO\u0018\u000fy&\u0004.";
        objectArray[75] = "[B\u0017r:Z\\M\u0017oH\u0003a\u0010\u0010p$\u000b\u0011\u001f_u,b";
        objectArray[76] = "Uk\u0005\u0014{\u0000Nj\fB\u0000\u0012Gz\u0005T{\u007f\fbE\u0018gO\\#\u001bD\u0000";
        objectArray[77] = "\u001e\u0012\u0012I5/E\u0018TT\u0004.\u0016\u0005ILh\u001cDB\u0012\u0017\u0004,\u001cB\u0011Wxw\u001d\u0007H+";
        objectArray[78] = "Tj1yX\u0016D!{lc\u001bK<ijcK\u001f6rs\u0000KN<b\u0010";
        objectArray[79] = "0e\u0005svrjc_2Jjvn\u001fgJ(<2\n1*)faX\nq%k}\u0000iqtamc";
        objectArray[80] = "&!h/I<%zulwy0=i0\tn]yq:\u001bj-v>?\u0013\u0003&!h/I<%zulw";
        objectArray[81] = "3A\u0004*(0sZ\u0014N$c5\"S7zv\"CS {5I\u001d\u0000p:mwFRqv\u000e";
        objectArray[82] = "\u000f6>ZV\u007f\b9>G$\u01a45$6\tE7O!z\r\u001c";
        objectArray[83] = "p?_(_aw0_5-\u012bJ4_-\u0013?w J}";
        objectArray[84] = "\u0005>k\u00160E\u001d57\u0014VN\u000e 5J:|_aj\u0016n+\\#;A?[Sl>IV\u0010S;'N5\u0010\u000217-";
        objectArray[85] = ",C9#|\u0004#\f<+\u0015\u0010~Z83ut*Ef7~\u0015*Rgt\u0015";
        objectArray[86] = "\u00160\u00199I|\u0019\u007f\u001c1 wU&\r)[SH3\u0017U\u001fsG#\u001e%\u0010<B+wnY7\u0019(G>\u0018iEO";
        objectArray[87] = "^-\tV\u0015\u001a\u0005q\u0004E*\u000b\rk(LV\u0005\u0007q\u00144Q_Q~TRA\u0014\u001bko";
        objectArray[88] = "Q\u000e.\bF\u001c\nR#\u001by\u000b\u0003X\u000f\u0012\u0005\u0003\bR3j\u0003R\t\fy\u000f\u0003XRMHQI\u0005\u001dW+Q\u0018\u000f\r4";
        objectArray[89] = "SS/\ff?GF\u007f2\u024c\u0002OH(Vc<\u000fS82";
        objectArray[90] = "\u0019;\n3uK\u001e4\n.\u0007\u023a#:\u0018nw\u0014M9Kny";
        objectArray[91] = "%\u0011Mp@.#\nS0+\u0006\u000e<zSg\n\u0012kPs[>#\u0002VhE~";
        objectArray[92] = "H\\\u0005o\u0010m^O\u0006zv2MN\u0001g!e\u0013\u0019Y\u000b\u00137\u0017AToH=Q\\";
        objectArray[93] = "\u0017W]+`\u0018\u0010X]6\u0012\u0151-TA>tF\u0010\u0006\u0014{v";
        objectArray[94] = "x\tee\u001a^#\b <fDv\u000b3]Y]q\u00027-V\u0012t\n^";
        objectArray[95] = "%\u0019Z|$Wd\u001cH|\u001f\f'(_az\u001c\\ZFbs\u0004,U\tg{mg\u001c\u0002<x]7]\\`\u001f";
        objectArray[96] = "\u000fWT,|lOLDH~)8QB4nRNM\u0001xxb\u001e\f_$\u001f";
        objectArray[97] = "H\u0004>eV\u0006GK;m?\f\u001a\u00034`T\u001bwJ3hUFL\u0007i3\\vF\u00181c\u000fM\u000bBjj?I\b\u0015<`OFG\u00104\t";
        objectArray[98] = "rg?*\u0019\u0002g\"$%u\u0451\u000eg=9\u0018V6rx\"\u0017";
        objectArray[99] = "-\u0015{fHbs\u0015yz)&/C&bU18w*eU=$C<\u0019F:%\u0014=g[c\u007f\u0013G\"\u0019;0O$\"H1 ,";
        objectArray[100] = "];@\u000e\t\rZ4@\u0013{\u0253gmAYKRW=\u0000\u0007\u00175\\f_\u0010\u0018V\\7U\u0000{";
        objectArray[101] = "X;\\S\t\\\u0003gQ@6E\u0000JZXPM\u000b\u0001Z]DA_\u007fJ\b\u0006Of?\u0000WT\u001d\u0018d\\ZG\"";
        objectArray[102] = "CKbMD\u000bYN=\u0001|^\\@{\u001c\u00060YKx\u0003E]RF9\u0012|NRA;IGTW\u001ewq";
        objectArray[103] = "tA(yi\u0018q\r, \u0019\u0018fJzd\u0019Y;Ve{zYj\\u\u0018";
        objectArray[104] = "RjCBBNUeC_0\u0471h8D@\\\u001f\u00187\u000bETvS7\\\\S\u0015SfVL0";
        objectArray[105] = "UnlB+!Ral_Y\u0544os{\u001f8fW`)\u0012?\u0019";
        objectArray[106] = "\u0017&I!r{\u001d*\u001c:\tp\u001b*;>mrv4\u0005$5d\t/\u0004-c\u001f";
        objectArray[107] = "\tP\"\u0002s[\u000e_\"\u001f\u0001\u020d3\u0003`\bc\\MX<\u0005p";
        objectArray[108] = "w\u0002\u0017:t\u0003p\r\u0017'\u0006\u03e7M\u000b\u0000)t\u0002 \u0000\rhe;r\u0010\u0001:oK}_\u00042\u0006";
        objectArray[109] = "\u0002\n+\u0018\u007fpY\u000bnA\u0003a\u001c\u0010yDx\fZ\u0007.Q`2\u0001U/\u001d\u00037\u001cV G3g]\b| ";
        objectArray[110] = "68M\u0015\u0010?17M\bb\u04e9\fk\u000f\u001f\u00008r0S\u0012\u0013";
        objectArray[111] = "cYF3\u0015\u0006`\u001bT0o\u000fv]nc\u000b\tg@Sh*\t}H[c\u0015`b]W~TZ#XE~o";
        objectArray[112] = "d:m\f\u0007tn68\u0017|[B\f\u001f33GI\u000b\u000b?7LB\u0010\u0000r\u0007wc1oM\u0004,~r";
        objectArray[113] = "\u007f',1A\u0017%!vp}\u0019')-7;\u001d<\t+.\u0010\u000bCq .\u0004L$+&tEp";
        objectArray[114] = "\u0014To{\u0006`\u001fY.j?d\u0016W\u0010mPr\u0002\u0002}f]3\u0013;tf@\u007fIV\u007fk\u0001np";
        objectArray[115] = "*+',K\u00152 {.-\u001e!5ypA,pt&-\u001c{s6w{D\u000b|yrs-@|.ktN@-${\u0017";
        objectArray[116] = "\u0002Z\u0018VJ\u0011\u0005U\u0018K8\u03b28\fP]JJ[\f\u0001WZ)";
        objectArray[117] = "i\u00024\u0002h.2\br\u001fY$m\u0004k\f\u000eq=U3`?(2Ri\u000e'#nP";
        objectArray[118] = "\u0016\u001b\u001a\u0018\u0019W\u0011\u0014\u001a\u0005k\u0382,O\u001bE\u0013\u0004MO\fDP";
        objectArray[119] = "^oc<\u007f\fQ f4\u0016\u0017\u0006vq9w\u001a\u001a\u0010<3w\u0016Q+qi,\u001fa+tk&\u001bQ{55z|";
        objectArray[120] = ".f\u001e\b)Ir}F\u0005F\\#\u0016FG&].'PT%H";
        objectArray[121] = "i\u001d\u00136\u0001t(\u0018\u00016:/k/\n'W(|aO9T\"y\u0011@vQ*\u0010Z\t}\n) \nH#VN";
        objectArray[122] = "3\rv)!k4\u0002v4S:\tQ|{:mwQa$/S8\u00120,m-8\u000fo9S";
        objectArray[123] = "-:h\f\u00001*2+X}08,2U\u0011\u0002oal\f}22kjN\u0001i3.32";
        objectArray[124] = "&\u001a_\u0013~:aJU[\u001b&4TQ#}<Y\u001dTSc+8\u001dCR @`]\u001c\u001ap!`J\u001dY\u001b";
        Object[] objectArray2 = objectArray;
        objectArray[125] = "v}hJ\n*qrhWx\u0573L,z@\u0001.+v|\u001a@";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Spammer.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Spammer.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Spammer.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Spammer.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Spammer.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Spammer.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Spammer.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Spammer.o(clazz3, string2, clazz2)) != null) {
                    Spammer.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Spammer.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Spammer.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Spammer.D(742497321626177L, 0L);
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
        Method method = Spammer.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Spammer.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Spammer.C(l, l2);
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
                clazz3 = Spammer.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Spammer.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Spammer.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Spammer.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Spammer.D(742497321626177L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Spammer.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Spammer.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Spammer.D(742497321626177L, 0L);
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
            if (c == 'Y' || c == 'Q' || c == '\u00ed' || c == 'y') {
                field = Spammer.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Y' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Spammer.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Spammer.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Spammer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Spammer.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Spammer.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T and(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}


/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_3544;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$279;
import org.rusherhack.client.impl.Rusherhack$316;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Greeter
extends ToggleableModule {
    private final NumberSetting<Float> field360;
    private File field286;
    private final BooleanSetting invoke36;
    private final BooleanSetting field50;
    private final EnumSetting<Rusherhack$279> field577;
    private final WeakHashMap<String, EventPlayerConnection$Action> field603;
    private File string83;
    private final EnumSetting<Rusherhack$316> decode10;
    private final Timer field139;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    @Subscribe
    private void field557(EventPlayerConnection object) {
        Greeter module_DF8A46;
        Greeter module_DF8A462;
        block42: {
            boolean bl;
            block41: {
                String string;
                block39: {
                    block40: {
                        block37: {
                            block38: {
                                block35: {
                                    block36: {
                                        block33: {
                                            block34: {
                                                long l = a ^ 0x8EA4BE9DE34L;
                                                string = Spammer.i();
                                                module_DF8A462 = string2;
                                                EventPlayerConnection eventPlayerConnection = object;
                                                object = eventPlayerConnection.getAction();
                                                String string2 = eventPlayerConnection.getName();
                                                try {
                                                    bl = class_3544.method_57179(string2);
                                                    if (string != null) break block33;
                                                    if (bl) break block34;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw Greeter.a(class_1512);
                                                }
                                                return;
                                            }
                                            bl = ((Rusherhack$279)((Object)module_DF8A462.field577.getValue())).equals((Object)Rusherhack$279.FRIENDS);
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (string != null) break block35;
                                                    if (bl) {
                                                    }
                                                    break block36;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw Greeter.a(class_1513);
                                                }
                                                bl = RusherHackAPI.getRelationManager().isFriend(string2);
                                                if (string != null) break block35;
                                            }
                                            catch (class_151 class_1514) {
                                                throw Greeter.a(class_1514);
                                            }
                                            if (bl) break block36;
                                        }
                                        catch (class_151 class_1515) {
                                            throw Greeter.a(class_1515);
                                        }
                                        return;
                                    }
                                    bl = module_DF8A462.field603.containsKey(string2);
                                }
                                try {
                                    try {
                                        try {
                                            if (string != null) break block37;
                                            if (bl) {
                                            }
                                            break block38;
                                        }
                                        catch (class_151 class_1516) {
                                            throw Greeter.a(class_1516);
                                        }
                                        bl = module_DF8A462.field603.get(string2).equals(object);
                                        if (string != null) break block37;
                                    }
                                    catch (class_151 class_1517) {
                                        throw Greeter.a(class_1517);
                                    }
                                    if (!bl) break block38;
                                }
                                catch (class_151 class_1518) {
                                    throw Greeter.a(class_1518);
                                }
                                return;
                            }
                            bl = (Boolean)module_DF8A462.invoke36.getValue();
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (string != null) break block39;
                                        if (bl) {
                                        }
                                        break block40;
                                    }
                                    catch (class_151 class_1519) {
                                        throw Greeter.a(class_1519);
                                    }
                                    bl = ((Enum)object).equals((Object)EventPlayerConnection$Action.LEAVE);
                                    if (string != null) break block39;
                                }
                                catch (class_151 class_15110) {
                                    throw Greeter.a(class_15110);
                                }
                                if (!bl) break block40;
                            }
                            catch (class_151 class_15111) {
                                throw Greeter.a(class_15111);
                            }
                            Greeter module_DF8A463 = module_DF8A462;
                            module_DF8A46 = module_DF8A463;
                            module_DF8A463.field510(string2, (File)((Object)((String)((Object)module_DF8A463.string83))));
                        }
                        catch (class_151 class_15112) {
                            throw Greeter.a(class_15112);
                        }
                    }
                    bl = (Boolean)module_DF8A462.field50.getValue();
                }
                try {
                    try {
                        if (string != null) break block41;
                        if (bl) {
                        }
                        break block42;
                    }
                    catch (class_151 class_15113) {
                        throw Greeter.a(class_15113);
                    }
                    bl = ((Enum)object).equals((Object)EventPlayerConnection$Action.JOIN);
                }
                catch (class_151 class_15114) {
                    throw Greeter.a(class_15114);
                }
            }
            try {
                if (bl) {
                    Greeter module_DF8A464 = module_DF8A462;
                    module_DF8A464.field510(string2, (File)((Object)((String)((Object)module_DF8A464.field286))));
                }
            }
            catch (class_151 class_15115) {
                throw Greeter.a(class_15115);
            }
        }
        module_DF8A46 = module_DF8A462;
        module_DF8A46.field603.put(string2, (EventPlayerConnection$Action)((Object)object));
    }

    /*
     * Exception decompiling
     */
    private void field510(String var1_2, File var2_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[TRYBLOCK]], but top level block is 7[SWITCH]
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

    private String field145(String string, File object) {
        Object object2;
        block4: {
            long l = a ^ 0x68207FED5E12L;
            Greeter module_DF8A46 = object3;
            Object object3 = object;
            object = module_DF8A46;
            object3 = new FileInputStream(((File)object3).getAbsolutePath());
            object3 = new DataInputStream((InputStream)object3);
            object3 = new BufferedReader(new InputStreamReader((InputStream)object3));
            String string2 = Spammer.i();
            ArrayList<String> arrayList = new ArrayList<String>();
            object2 = object3;
            while (true) {
                String string3 = ((BufferedReader)object2).readLine();
                if (string3 == null) break;
                long unused0 = 0x313FD94C579C42D1L ^ l;
                string3 = string3.replaceAll("!p", string);
                try {
                    object2 = object3;
                    arrayList.add(string3);
                    if (string2 == null) {
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw Greeter.a(class_1512);
                }
            }
            ((BufferedReader)object3).close();
            ArrayList<String> arrayList2 = arrayList;
            ArrayList<String> arrayList3 = arrayList;
            object2 = arrayList3.get(new Random().nextInt(arrayList3.size()));
        }
        return (String)object2;
    }

    @Subscribe
    private void method18(EventLoadWorld object) {
        long l = a ^ 0x47FF7B5D92ECL;
        Greeter module_DF8A46 = object2;
        Object object2 = object;
        object = module_DF8A46;
        ((Greeter)object).field603.clear();
    }

    public Greeter() {
        super("Greeter", RusherhackImpl25.field83("\\u0006b;cufuj0t&f2bup=b;'%k4~0u&'?h<iuh''9b4q0'!o0'&b'q0u"), ModuleCategory.CHAT);
        Greeter module_DF8A46;
        Greeter module_DF8A462;
        long l;
        block10: {
            l = a ^ 0xBC72358F615L;
            module_DF8A462 = file;
            long unused0 = 0x2832D878DB2F4B35L ^ l;
            long unused1 = 0x213873A784802033L ^ l;
            Greeter module_DF8A463 = module_DF8A462;
            long unused2 = 0x460C14D6604F256AL ^ l;
            long unused3 = 0x37A4E46227CD21A8L ^ l;
            module_DF8A462.decode10 = new EnumSetting<Rusherhack$316>("ClientSide", RusherhackImpl25.field83("P=b!o0uus=buj0t&f2b&'&o:r9cue0'\"u<s!b;'9h6f9k,':uun;'%r7k<du`4j0'6o4s"), Rusherhack$316.CHAT);
            Greeter module_DF8A464 = module_DF8A462;
            long unused4 = 0x1689DD76583E8911L ^ l;
            module_DF8A463.field577 = new EnumSetting<Rusherhack$279>("Filter", Rusherhack$279.ALL);
            Greeter module_DF8A465 = module_DF8A462;
            long unused5 = 0x24F75B54EE3DDB27L ^ l;
            module_DF8A462.field50 = new BooleanSetting(RusherhackImpl25.field83("M:n;t"), (4 ^ 5) != 0);
            Greeter module_DF8A466 = module_DF8A462;
            long unused6 = 0x72EEF738A89E8BF9L ^ l;
            module_DF8A462.invoke36 = new BooleanSetting("Leaves", 3 >> 1);
            Greeter module_DF8A467 = module_DF8A462;
            long unused7 = 0x496C523183D00BCFL ^ l;
            module_DF8A462.field360 = new NumberSetting<Float>(RusherhackImpl25.field83("C0k4~"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).setVisibility(() -> {
                long l = a ^ 0x7F8933D4374BL;
                try {
                    if (this.decode10.getValue() != Rusherhack$316.OFF) {
                        return (3 & 5) != 0;
                    }
                }
                catch (class_151 class_1512) {
                    throw Greeter.a(class_1512);
                }
                return false;
            });
            Greeter module_DF8A468 = module_DF8A462;
            module_DF8A468.field603 = new WeakHashMap();
            Greeter module_DF8A469 = module_DF8A462;
            module_DF8A468.field139 = new Timer();
            String string = Spammer.i();
            try {
                BufferedWriter bufferedWriter;
                boolean bl;
                block8: {
                    block9: {
                        long unused8 = 0x55C0BFD05760DAD7L ^ l;
                        File file = RusherHackAPI.getConfigPath().resolve("greeter").toFile();
                        try {
                            file.mkdirs();
                            Greeter module_DF8A4610 = module_DF8A462;
                            long unused9 = 0x6293495AB236D679L ^ l;
                            module_DF8A462.field286 = new File(file, "Greeter");
                            bl = module_DF8A462.field286.exists();
                            if (string != null) break block8;
                            if (!bl) {
                            }
                            break block9;
                        }
                        catch (Throwable throwable) {
                            throw Greeter.a(throwable);
                        }
                        module_DF8A462.field286.createNewFile();
                        bufferedWriter = new BufferedWriter(new FileWriter(module_DF8A462.field286));
                        long unused10 = 0x402C5605CE97BF4EL ^ l;
                        bufferedWriter.write("Hello, !p\\r\\nWelcome, !p\\r\\nGreetings, !p");
                        bufferedWriter.close();
                    }
                    try {
                        module_DF8A46 = module_DF8A462;
                        long unused11 = 0x45F7DBF701FA88FL ^ l;
                        module_DF8A462.string83 = new File(file, "Send a message when players join or leave the server");
                        if (string != null) break block10;
                        bl = module_DF8A46.string83.exists();
                    }
                    catch (Throwable throwable) {
                        throw Greeter.a(throwable);
                    }
                }
                if (!bl) {
                    module_DF8A462.string83.createNewFile();
                    bufferedWriter = new BufferedWriter(new FileWriter(module_DF8A462.string83));
                    long unused12 = 0x66278458F468573AL ^ l;
                    bufferedWriter.write("Goodbye, !p\\r\\nBye, !p\\r\\nCya, !p");
                    bufferedWriter.close();
                }
            }
            catch (Throwable throwable) {
                long unused13 = 0x45A5F26B492E87F1L ^ l;
                Object[] objectArray = new Object[3 & 5];
                objectArray[3 >> 2] = throwable;
                module_DF8A462.getLogger().error(RusherhackImpl25.field83("<enc:39b5d60>"), objectArray);
            }
            module_DF8A46 = module_DF8A462;
        }
        Setting[] settingArray = new Setting[5];
        settingArray[3 >> 2] = module_DF8A462.decode10;
        settingArray[4 ^ 5] = module_DF8A462.field577;
        settingArray[2] = module_DF8A462.field50;
        settingArray[3] = module_DF8A462.invoke36;
        settingArray[4] = module_DF8A462.field360;
        module_DF8A46.registerSettings(settingArray);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3DDB;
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
                throw new RuntimeException("org/rusherhack/client/impl/Greeter", exception);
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
            Greeter.c[n2] = Greeter.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Greeter.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Greeter" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 1;
            case 1 -> 48;
            case 2 -> 15;
            case 3 -> 19;
            case 4 -> 40;
            case 5 -> 47;
            case 6 -> 54;
            case 7 -> 14;
            case 8 -> 62;
            case 9 -> 8;
            case 10 -> 37;
            case 11 -> 33;
            case 12 -> 41;
            case 13 -> 42;
            case 14 -> 5;
            case 15 -> 21;
            case 16 -> 55;
            case 17 -> 49;
            case 18 -> 36;
            case 19 -> 10;
            case 20 -> 12;
            case 21 -> 53;
            case 22 -> 50;
            case 23 -> 9;
            case 24 -> 11;
            case 25 -> 26;
            case 26 -> 51;
            case 27 -> 29;
            case 28 -> 25;
            case 29 -> 22;
            case 30 -> 18;
            case 31 -> 27;
            case 32 -> 44;
            case 33 -> 52;
            case 34 -> 43;
            case 35 -> 6;
            case 36 -> 7;
            case 37 -> 32;
            case 38 -> 13;
            case 39 -> 38;
            case 40 -> 58;
            case 41 -> 0;
            case 42 -> 57;
            case 43 -> 39;
            case 44 -> 2;
            case 45 -> 45;
            case 46 -> 35;
            case 47 -> 56;
            case 48 -> 4;
            case 49 -> 59;
            case 50 -> 28;
            case 51 -> 30;
            case 52 -> 3;
            case 53 -> 17;
            case 54 -> 23;
            case 55 -> 60;
            case 56 -> 20;
            case 57 -> 31;
            case 58 -> 63;
            case 59 -> 24;
            case 60 -> 61;
            case 61 -> 16;
            case 62 -> 34;
            default -> 46;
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
        Greeter.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u0017K\u000e<\u0017^\u000bQ\f`\rJ\u001bRGq\tB\u001dW\u001d<\fF\bUG\u04cd";
        objectArray[1] = "5\u0013^k\nb+\u001bD$sr>\u0019`kW\u007f\u0012\u0013X";
        objectArray[2] = Void.TYPE;
        Greeter.g[2] = "java/lang/Void";
        objectArray[3] = "\u00128\tk\n|\u00128\u001e7\u0006s\bs\u001e)\u0006f\u000f\u0002HwR%";
        objectArray[4] = "B\u001bO\"O\u0016B\u001bX~C\u0019XPX`C\f_!\n>\u0016";
        objectArray[5] = "'A\u001d\u0003\u0000(,N\fL}0?I\u0005\u0005";
        objectArray[6] = "(DK\rnb-\u000b{\u0005,n";
        objectArray[7] = "7&f\u0001Ly7&q]@v-mqC@c*\u001c!\u001e\u0011";
        objectArray[8] = "\u0007>u%[\t\u0007>byW\u0006\u001dubgW\u0013\u001a\u00046?\u0000";
        objectArray[9] = "2@DYVc.ZF\u0005Lw>Y\r\u0014Kd8\u001cP\u0012Pb4\\DYws)FJ\u0019C";
        objectArray[10] = "3\u000b\u0004g7c8\u0004\u0015(Vm3\u000f\u0011r";
        objectArray[11] = "\\S,\u000bTd@I.WNpPJeFIcV\u000f8@ReZO,\u000bhd^C.WutGU\"KA";
        objectArray[12] = "-\u00009\n]\u00131\u001a;VG\u0007!\u0019pGC\u000f'\u001c*\nF\u000b2\u001ep\u020d";
        objectArray[13] = "5wvFV;)mt\u001aL/9n?\u000bK<?+b\rP:3kvFa /hB\rP:3kv";
        objectArray[14] = ";c@\u0010g*'yBL}>7z\t]y61\u007fS\u0010|2$}\t\u046a";
        objectArray[15] = "\n\".KaU\n\"9\u0017mZ\u0010i9\tmO\u0017\u0018lV8";
        objectArray[16] = Integer.TYPE;
        Greeter.g[16] = "java/lang/Integer";
        objectArray[17] = "%\u0006\u00000\u0012_9\u001c\u0002l\bK)\u001fI}\u000fX/Z\u0012j\tF9Z3w\rO8";
        objectArray[18] = Double.TYPE;
        Greeter.g[18] = "java/lang/Double";
        objectArray[19] = Boolean.TYPE;
        Greeter.g[19] = "java/lang/Boolean";
        objectArray[20] = "\u0005QTg\u007f*\u000e^E(\u0005.\u001d_Ug3*\n";
        objectArray[21] = "\u0002\b\t2Hd\u001e\u0012\u000bnRp\u000e\u0011@\u007fVx\b\u0014\u001a2[a\u0004T\u001bhS}\u001eT-t[e8\u000e\u0007pI";
        objectArray[22] = "9{Q9\u001eA9{Fe\u0012N#0F{\u0012[$A\u0017\"E\u0019";
        objectArray[23] = "\u000e$8\u0011\">\u0012>:M8*\u0002=q\\<\"\u00048+\u00111;\bx9Z1?\u0014$:\u0011=$\u0005#3Z~\u0006\u000e2*S5";
        objectArray[24] = "\u0002W$?Hr\u001eM&cRf\u000eNmrUu\b\u000b-~Nn\u000bL pNn\u0002Km_Us\u0004C*r[s\u0004J-ECw\b";
        objectArray[25] = "C\\z\u001a]*HSkU5*F\\x";
        objectArray[26] = Float.TYPE;
        Greeter.g[26] = "java/lang/Float";
        objectArray[27] = "qOWS\u00041mUU\u000f\u001e%}V\u001e\u001e\u001a-{SDS\u00174w\u0013w\u0011\u0019&\u007fQC";
        objectArray[28] = ":[8\u0013\u0005\b&A:O\u001f\u001c6Bq^\u0018\u000f0\u0007,X\u0003\t<G8\u00135\u0012:E:\\\u0019.0]+T\u0019\u001a";
        objectArray[29] = "n>q?n m0)8)\"aqW?4&";
        objectArray[30] = "z3\u0014w\u0012yf)\u0016+\bmv*]:\u000f~po\u001f6\u0007k|/\u0014w)@z&\u0014<\u0012";
        objectArray[31] = "W4LC^\u0015~\rPY\\Id\u0019@Z\u0017Xc\nF\u001fJ^x\fJ_^\u0015_\u001dWEPUkC";
        objectArray[32] = "J3\u0003RLMO|7F\u0004BE \u0010W5VI&\u0010A";
        objectArray[33] = "i4\u001c\u007f`\u0010u.\u001e#z\u0004e-U2~\fc(\u000f\u007fs\u0015oh\u001d4s\u0011s4\u001e\u007f\u007f\nb3\u00174<(i\"\u000e=w&g2\u001e6}\u0017\u007f";
        objectArray[34] = "9=4\u0013{z%'6Oan5$}^f}3a?Rnh?!4\u0013@C9(";
        objectArray[35] = "\u0001w\u0015l\u0012<tW\u001ec\u0003s\u0015Y\u0015h\u0007)a";
        objectArray[36] = "\u00075\u0001@1_\u001b/\u0003\u001c+K\u000b,H\r/C\r)\u0012@*G\u0018+H\u0551";
        objectArray[37] = "\f&\u001aB0a\u0010<\u0018\u001e*u\u0000?S\u000f.}\u0006:\tB#d\nz/\u00191|\u0006&5\r!\u007f\"\u00044";
        objectArray[38] = "\u0002y&<u{\tv7s\u0019x\u0007t5<5";
        objectArray[39] = "\u0019\u000f\u0011IN&\u0005\u0015\u0013\u0015T2\u0015\u0016X\u0004P:\u0013\u0013\u0002I]#\u001fS\u0003\u000e\u0012$\u001f\u0013\u0012\bK}\u0015\u0012\u0018\u0013Y+\u0002S5\bR'\u0013\u0005\u0002&_'\u001f\u0012\u0018";
        objectArray[40] = "Z/\u00132\u0000yF5\u0011n\u001amV6Z\u007f\u001eeP3\u00002\u001baE1Z\u0160";
        objectArray[41] = "o#o\u0001 Wq+uNhWk!m\taL+\u0000v\u000fbGd,J\u0015~Ri+|\u0012";
        objectArray[42] = "<Ahy\u0000; [j%\u001a/0X!4\u001e'6]{y\u0013>:\u001dj!\u0017 '@!9\u0017:$\\}<\\\u000b%Va#\"\"2Jj%1!=]j4\u0006'<]+\u0016\u0011::\\a";
        objectArray[43] = "%ulc\u0011U9on?\u000bA)l%.\u000fI/i\u007fc\u0002P#)x4\u0010T/j%\u00041E&f\u007f$\fN\u0007fe,\u0004E8";
        objectArray[44] = "us\u0016}a2us\u0001!m=o8\u0001?m(hIQf8o";
        objectArray[45] = "t8,/G\u0018h\".s]\fx!ebY\u0004~$?/T\u001drd.wP\u0003o9eoP\u0019l%9j\u001b(m/%ue\u0001z3.sv\u0002u$.bA\u0004t$";
        objectArray[46] = "\u0000\u001d\u0007/lR\u001e\u0015\u001d`\u0003U\u0018\u001d\b\u0002+T\u001e";
        objectArray[47] = "S\u0017\u001c\u000e%$VX(\u001am+\\\u0004\u000f\u000bY(X\u0012\u000f\u001d";
        objectArray[48] = "\u001d\u001bk]5\u0013\u0003\u0013q\u0012I\u0007\u0019\u001erQ";
        objectArray[49] = "XR\u0013`\u0001DLW\u0005P\nM[2P4\\\u001cA\b\u000fkTB'\r\u000biYF\u001dRTa\u0007 ";
        objectArray[50] = "\u00009\u0019wh.\u0015sMj\u0003(\u0013es-gxCoIr8p\u001d\t\u001ft:,\u0014f\u000bhm\u007f\u007f";
        objectArray[51] = "]\u0010a2wzP\u0011alN.\u0002\u0007ys5K\r\r!d%$\u0019\u0011v7N";
        objectArray[52] = "0fg2]\u00120:tN\u01aer5l`1CCi\u007f*$$Nuz!w\u0015Ctz\u007fN\u001f\u001dt|}\u007fC\u000e>i\u001a";
        objectArray[53] = "KB*?Z%I\u0012j635\u0018WD=W'\u0018+%0\nf\u0013\u0011zo\u00028u";
        objectArray[54] = "U20v\u001fzUn#\n\u03ca\u001a[n {\u001c\"\u00199u2";
        objectArray[55] = "!jNO\u001fh;dXG\u007fq%AAQ\u0012\r~tY\u000eF<suYP\u007f";
        objectArray[56] = "k<fR\u001do}hkR%=ipSGJ=iv\u0017CYn<0'\u001d\u001bn4\f";
        objectArray[57] = "HN\u0013FJ8RSGC)~KG\u0002SE\u0006IY\u0005LKo@P\u001a])jD\u0005\u0014UF~XRG>";
        objectArray[58] = "V-Z5P^S,\u0002'iH\fxY:>\u001fU%\u0005VR\u001e\nv\u0004.W\u001fRd";
        objectArray[59] = "i\u0018e[I\u001biDv'Y{:BgFR\u0014f\u0011qL0\u0016h\u0002yE_J;\u0014s'";
        objectArray[60] = "<m\u0002>_c/,Sf'u\"vYjNy\u001bxYzJ\u001f)w\u0004jLp=kS9'";
        objectArray[61] = "\u0004R4Fm\u0000^X*Q\u000fB\u001bS/E\u000f\u0006\u000eH,O>Z\u001d\u00029(6ZQ\u0003/TnA\u001c\bS";
        objectArray[62] = "gBmlW\u0005xI}j9\u0019uYnEX\u0005u09nC\u001c\u007f\u0001e}\t\t\u0018";
        objectArray[63] = "6\u0004s\u00068+\"\u0001e6$25d0Res/^o\rm-I[k\u000f`)s\u00044\u0007>Ov\u00006\n:u)_>T\\";
        objectArray[64] = "\"7p\u007fL\u001d)0z0r+\u0004EJ\u000e\u0014[\"}(s\u001f\\(2";
        objectArray[65] = "*L F8>4\u0018tEQ\u0011\u0011<\u000b*-b;\u0011$G36o\u0012";
        objectArray[66] = "1]~\\po8S9K\u001fB\u0013x\u000fcSWIA&\u0019fc*H(^q";
        objectArray[67] = "\u001f.Tj\u0018/\u001frG\u0016\u0563O\u00103\u0013h\u0018t\u001dqBn";
        objectArray[68] = "%\u0012\u0014\rX;%N\u0007q\u048d[ \u0018\u0013\u000eFj|\u000bY\u001b!g`\u000eRH\u0010ja\u000e\fq\u0018<+F\u0015\r@'fMi";
        objectArray[69] = "}\rs$\u0013\u0011hG'9x\u0011oA\u0019+\u0015\fyOz0AC~=&%ABd\u0007yzI\u001c\u0002";
        objectArray[70] = "1%u:\u0019@'\u007ft2!C%iX,GB)zK\"]LHvv%[L-lx3S,";
        objectArray[71] = "3]\u000b;nI \u001cZc\u0016K#EIoQ[JMR;{^%YNl(53]\u000b;nI \u001cZc\u0016";
        objectArray[72] = "#=JrE1x7\u000ewz+\u0013t_o\u0005-\"(L%\u0010J";
        objectArray[73] = "\u000e@y\u0011)K\u0003AyO\u0010\u0017BZ{Vkz^]9G{\u0015JAn\u0014\u0010";
        objectArray[74] = "\t^\u001d0[D\u0010H\u001bf<Qs\t\u001f#C\u001aBU\fiV}H]\n&[L\u0014N@3<";
        objectArray[75] = "}ORc^\u0006!\\\u0018v9M+XLuRZ\u000fDL\u001c\u0002X<_O-^KvJ('VM9G\u0019{E\u0007, \u0013sCH!\u0011O`\t]F";
        objectArray[76] = "I\u0003tl\u0012vS\rbdriG\u001d}r\f~*]ul\rt\u001b\u0001f&\u0018\u0013I\u0003tl\u0012vS\rbdr";
        objectArray[77] = "Mo\u0012\u0007_wQj\u0013\u001f<|^s'\t@rTin\u001e\r~_f\u0003\u0000Y*\\\u000f";
        objectArray[78] = "o=r7s\u0013oaaK\u00eds3;c'7\u001d62qw";
        objectArray[79] = "6\u007food\u0013-fl/\u0001\u00032jz#_\u00042p~_`R=fv&p\u001d;b\u0013";
        objectArray[80] = "*l&\u001d]\u0006h;sT'Ew)\u0015\r\\_p4/\r[O\u001a.,\u0015\u001dWq72\u0000X>*l&\u001d]\u0006h;sT'";
        objectArray[81] = "K2OB+m\u00118QUI;J5SAIiIb\u0019P51R/\u0012,";
        objectArray[82] = "~HNe\b+~\u0014]\u0019\u0194K\"N_uL%'GM%";
        objectArray[83] = "J8\nGk;C6MP\u00045K!_Z\u007fX\r8\u000f\u0002bbRg\u0007\\\u00044Te[Uk H2\b>";
        objectArray[84] = "N9\u0005-.N\bk]0\u0010Y\u0012=\u0001\"G\u000eLjYN-O\u0001)Y,-P\u0015;";
        objectArray[85] = "\u000eN\u001982?\u000e\u0012\nD\u04d6_\u0001S^:2d\f\u0011\u000f<";
        objectArray[86] = "\b_'H@a\u0005\u001b.O:\u007f\u0018X7HVMH\u001bn\u0010\u000b\u001aNK-P]+\u0012XgE:v\u0013\u001d:DUb\u000fJi/";
        objectArray[87] = "ekk\b\u0000}5unI}!.us\u001f\u0014\"Ts\u007f\u000b\u000647h+D\u0001F";
        objectArray[88] = "\u007f8o)s^/&jh\u000e\b77\u007f<ueq./dh_.q':\u000e\t(s{3a\u001d4$(X";
        objectArray[89] = "/&g\u0014\u0006P\"3\"\u0015yT,%=\b\u0015f}baPA1z6'\u0010\u001e\u0000&%m\u0005y\u000b8 b\u0016\u001aC3:fo";
        objectArray[90] = "D\u0010ag>4QZ5zU ZRf\u0002?6I[ya$b\u0006\\\u000b";
        objectArray[91] = "r:/\u0018|*dn\"\u0018Dmpe?\u00118zgQ3\u00168v{e%j ope9\u0013#x`i^S#',v\"\u000b8j'\n";
        objectArray[92] = "3\u0006*\u00195g9\u0002%\u0006\nF\u001a2\u0007ge}6\u0002\u007f\u0007oy9\u001d";
        objectArray[93] = "y\u007f8Ezty#+9\u03b0\u0014{a<\u0002:%v`<\\";
        objectArray[94] = "\f\f~\r\u007fR\u0016\u0011*\b\u001c\u0016\u000b\u0005y\t\u001cU\u0001N%\t`\r\u001a\u0003.u";
        objectArray[95] = "Lv(\u0004/_Wo+DJ_E`)Y\rO,ek_!DUu$Y%!Lv(\u0004/_Wo+DJ";
        objectArray[96] = "\f\r4mK\u0006\u0006\u0012\"=u\u0017\u0010\n5wuA\u0005\n-jD\u001d\u0016@8\r\u0012\u0005\u000b\bmb\u0012F\b\u000eR4\u0012J[\f.l\t\u0007Pp";
        objectArray[97] = "1a\u0005:=uyj\u001f>Dsfd\u001cb(A1'B4~\u00160 \u001bf}n5!CtD,raC|'dy{G\u0005";
        objectArray[98] = "\u0015uH\r\u001f_\u001c{\u000f\u001apu)Ut\f\u0014\u0000\u0014~\u0017\u0005\u001aG\u0003";
        objectArray[99] = "9\u0017\"\u000e*B/M#\u0006\u0012A-[\u001e\u0012vG<F#\u0019WG&N+\u0012h.=\u0019{Ft@{F'C\u0012";
        objectArray[100] = "c(aG%>36d\u0006XB\u001c\u0014\u0018\u0007*|#'#W4yb";
        objectArray[101] = "\u0004q6D\"b\u001a%bGKb\u0001=2L0\u000fG$b\u0014-5\u0018{jJKc\u001ey6C$w\u0002.e(";
        objectArray[102] = "\u007fWg<\u0003hkRq\f\fkfKrm\u0001wCZj\fXh9\u000b}6\u000771U\u001b`\u00015m\\tt\u001db>7";
        objectArray[103] = "}\\\u001b$VBrE_g)\u0017y]E~E%(\u001c\u001a#\u0018r/N_fNCs]\u0015s)Ks\u0011\u0014eU\u0013h\\\u001f\u0019";
        objectArray[104] = ">e\fbfv>z\u0018pZzbp\u001aw\r/2!B\u001b3i= \u0001+<pyc";
        objectArray[105] = "`i\u001a Io|l\u001b8*dsu ,Of\u001e2\t?Ul/n\u001au@\u000b";
        objectArray[106] = "\u007f\u00136\u001c\u0019Vr\u00126B \f9\u0005&[M!.\u0017\u0001FD\nC\u0004)\u001eM\f,\u00105I\u001eg";
        objectArray[107] = "!^*F7k6@9GS,6E-KS:3\u001e0H27&[17j3|\u00157K2(1\u001eK";
        objectArray[108] = "O;Uw=;YoXw\u0005}MmHCbzAeEnlzAlB\u0005j|Ju\u001be`xEj$>j|_l\u0015by6J\u000bNhw}RhU<8z 2C54z\\jXx?\u0006";
        objectArray[109] = "\n#\u0000\u0005W&\u0007\"\u0000[nx[$0T\u0015pR%\u0005S6~J8y\u0005\u0001mI?HY\u0012'\\X";
        objectArray[110] = "fQ\u0010G \u001ef\r\u0003;\u023d~dO\u0014\u0000`OiN\u0014^";
        objectArray[111] = "qyh(uvo-<+\u001c_@\u0001[\t\u001cg<%i-qyhqj";
        objectArray[112] = "c0\u0016\u00041!cl\u0005x\u057eA\"5\u0017H,%60\u0001";
        objectArray[113] = "D\u0018\u0006)En\u0018\u000bL<\"?\u0016\f\u001c\u001dE3\u0012w\u0016;P$\r\u0014\ro\u001f#\u007f";
        objectArray[114] = "Va`\u007f_K\u0006\u007fe>\";'ZE\u000e\u0013\u0002\u001ebd5C\u001c\u001b#";
        objectArray[115] = "$oQR\u0017?5z\t\u0007v\u0177^/\\A\t9osO\u000b\u001c^e{ID\u0011o9h\u0003Qv";
        objectArray[116] = "382Z\u001513d!&\u0113Qg/%^\u000fo}2q[";
        objectArray[117] = "avod\u0010[bui2\u007f\\k\u000b-2\u001fZ>rk`GG";
        objectArray[118] = "\u0012Jmsc!T\u00151v\u0005.\u0014:(+h)\u0003ti%\u007f0\bE565%o\u00184sh$\u0000\f($;O";
        objectArray[119] = "|\u0001u)Oqc\ne/!|g\u0014a)!.dC+8]v\u007f\u000e D";
        objectArray[120] = "\u000e-\u0010UO/\u001a(\u0006e@/\u001c$\u0016e\u0012,A|\u0010\u0019J7\fwl";
        Object[] objectArray2 = objectArray;
        objectArray[121] = "PpBTH=Qd\\Pv=MiDs\u0010' sU@\r)Ch\u0001\u000f\n[JtJI\u00048Q \u0005Nv";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Greeter.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Greeter.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Greeter.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Greeter.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Greeter.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Greeter.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Greeter.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Greeter.o(clazz3, string2, clazz2)) != null) {
                    Greeter.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Greeter.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Greeter.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Greeter.D(770251470907591L, 0L);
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
        Method method = Greeter.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Greeter.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Greeter.C(l, l2);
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
                clazz3 = Greeter.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Greeter.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Greeter.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Greeter.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Greeter.D(770251470907591L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Greeter.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Greeter.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Greeter.D(770251470907591L, 0L);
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
            if (c == 'O' || c == '\u00c9' || c == 'k' || c == '\u00f9') {
                field = Greeter.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Greeter.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Greeter.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Greeter" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Greeter.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Greeter.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


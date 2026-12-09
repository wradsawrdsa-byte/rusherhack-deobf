/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$290;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Timestamps
extends ToggleableModule {
    private final ColorSetting field205;
    private final ColorSetting field479;
    private final BooleanSetting string19;
    private final EnumSetting<Rusherhack$290> invoke72;
    public static Timestamps A;
    private final BooleanSetting field331;
    private final StringSetting invoke124;
    private final BooleanSetting string106;
    private final BooleanSetting string160;
    private final BooleanSetting field282;
    private final BooleanSetting field510;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Subscribe(priority=-999)
    private void field401(EventAddChat object) {
        block4: {
            block5: {
                long l = a ^ 0x6AC659CA53D8L;
                String string = Spammer.i();
                Timestamps module_BA5656 = object2;
                Object object2 = object;
                object = module_BA5656;
                try {
                    try {
                        if (string != null) break block4;
                        long unused0 = 0x5F7CB828161D0C3DL ^ l;
                        if (!((EventAddChat)object2).getChatComponent().getString().startsWith("[rusherhack]")) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Timestamps.a(class_1512);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw Timestamps.a(class_1513);
                }
            }
            Object object3 = object2;
            ((EventAddChat)object3).setChatComponent(((Timestamps)object).string76().method_10852(((EventAddChat)object3).getChatComponent()));
        }
    }

    public class_5250 string76() {
        String string;
        String string2;
        class_5250 class_52502;
        class_2583 class_25832;
        block3: {
            block2: {
                long l = a ^ 0x5AF048B47CA6L;
                Timestamps module_BA5656 = class_52503;
                class_5250 class_52503 = class_2561.method_43473();
                class_5250 class_52504 = class_2561.method_43470(module_BA5656.field314().format(new Date())).method_10862(class_2583.field_24360.method_36139(module_BA5656.field205.getValueRGB()));
                class_25832 = class_2583.field_24360.method_36139(module_BA5656.field479.getValueRGB());
                try {
                    class_52503.method_10852(class_2561.method_43470(((Rusherhack$290)((Object)module_BA5656.invoke72.getValue())).string24).method_10862(class_25832));
                    class_52503.method_10852(class_52504);
                    class_52502 = class_52503;
                    string2 = ((Rusherhack$290)((Object)module_BA5656.invoke72.getValue())).field358;
                    if (!((Boolean)module_BA5656.string160.getValue()).booleanValue()) break block2;
                    string = " ";
                    break block3;
                }
                catch (class_151 class_1512) {
                    throw Timestamps.a(class_1512);
                }
            }
            string = "";
        }
        class_52502.method_10852(class_2561.method_43470(string2 + string).method_10862(class_25832));
        return class_52503;
    }

    public SimpleDateFormat field314() {
        block26: {
            boolean bl;
            Object object;
            long l;
            block25: {
                Timestamps module_BA5656;
                String string;
                block23: {
                    block24: {
                        block21: {
                            block22: {
                                String string2;
                                block20: {
                                    block19: {
                                        boolean bl2;
                                        block17: {
                                            block18: {
                                                l = a ^ 0x3C89E9C11DBCL;
                                                string = Spammer.i();
                                                module_BA5656 = object;
                                                try {
                                                    try {
                                                        bl2 = (Boolean)module_BA5656.field510.getValue();
                                                        if (string != null) break block17;
                                                        if (bl2) {
                                                        }
                                                        break block18;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw Timestamps.a(class_1512);
                                                    }
                                                    return new SimpleDateFormat((String)module_BA5656.invoke124.getValue());
                                                }
                                                catch (class_151 class_1513) {
                                                    throw Timestamps.a(class_1513);
                                                }
                                            }
                                            bl2 = (Boolean)module_BA5656.field331.getValue();
                                        }
                                        try {
                                            if (!bl2) break block19;
                                            long unused0 = 0x4E2560B819772FB7L ^ l;
                                            string2 = "H:mm";
                                            break block20;
                                        }
                                        catch (class_151 class_1514) {
                                            throw Timestamps.a(class_1514);
                                        }
                                    }
                                    long unused1 = 0x53F9E77F91E2DD53L ^ l;
                                    string2 = "h:mm";
                                }
                                object = string2;
                                try {
                                    bl = (Boolean)module_BA5656.string19.getValue();
                                    if (string != null) break block21;
                                    if (!bl) break block22;
                                }
                                catch (class_151 class_1515) {
                                    throw Timestamps.a(class_1515);
                                }
                                long unused2 = 0x1073B88C4CD74A45L ^ l;
                                object = (String)object + ":ss";
                            }
                            bl = (Boolean)module_BA5656.string106.getValue();
                        }
                        try {
                            if (string != null) break block23;
                            if (!bl) break block24;
                        }
                        catch (class_151 class_1516) {
                            throw Timestamps.a(class_1516);
                        }
                        long unused3 = 0x6BD9B14DFC8C9375L ^ l;
                        object = (String)object + ".SSS";
                    }
                    bl = (Boolean)module_BA5656.field282.getValue();
                }
                try {
                    try {
                        if (string != null) break block25;
                        if (bl) {
                        }
                        break block26;
                    }
                    catch (class_151 class_1517) {
                        throw Timestamps.a(class_1517);
                    }
                    bl = (Boolean)module_BA5656.field331.getValue();
                }
                catch (class_151 class_1518) {
                    throw Timestamps.a(class_1518);
                }
            }
            if (!bl) {
                long unused4 = 0xB03B9C01D0034A3L ^ l;
                object = (String)object + " a";
            }
        }
        return new SimpleDateFormat((String)object);
    }

    public Timestamps() {
        super("Timestamps", "Adds time stamps to chat messages", ModuleCategory.CHAT);
        long l = a ^ 0x194E5110A487L;
        long unused0 = 0x25A5CCC43FCF4514L ^ l;
        long unused1 = 0x3AC7A9ECD557C535L ^ l;
        Timestamps module_BA5656 = this;
        long unused2 = 0x6FA15F1021C5BE02L ^ l;
        this.field205 = new ColorSetting("Time Color", new Color(class_124.field_1080.method_532(), (3 & 4) != 0)).setAlphaAllowed((3 ^ 3) != 0);
        Timestamps module_BA56562 = this;
        long unused3 = 0x7F28E93D9F819776L ^ l;
        module_BA5656.field510 = new BooleanSetting("Advanced", 3 >> 2);
        Timestamps module_BA56563 = this;
        long unused4 = 0x2407A26D141E940BL ^ l;
        long unused5 = 0x442BD71E17D4391AL ^ l;
        this.invoke124 = new StringSetting("Format", "HH:mm:ss").setNameVisible((3 ^ 3) != 0);
        Timestamps module_BA56564 = this;
        long unused6 = 0x5DB62877D29436B2L ^ l;
        this.field331 = new BooleanSetting("24hr", (2 & 5) != 0).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0xAD37A83C1C4L;
                    String string = Spammer.i();
                    try {
                        try {
                            bl = (Boolean)this.field510.getValue();
                            if (string != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Timestamps.a(class_1512);
                        }
                        return (3 >> 1) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw Timestamps.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Timestamps module_BA56565 = this;
        long unused7 = 0x418F3D6F4877BD32L ^ l;
        this.string19 = new BooleanSetting("Seconds", 5 >> 2).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x98CFA7BAD4FL;
                    String string = Spammer.i();
                    try {
                        try {
                            bl = (Boolean)this.field510.getValue();
                            if (string != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Timestamps.a(class_1512);
                        }
                        return 3 >> 1;
                    }
                    catch (class_151 class_1513) {
                        throw Timestamps.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Timestamps module_BA56566 = this;
        long unused8 = 0x51D876F09471397EL ^ l;
        this.string106 = new BooleanSetting("Milliseconds", (3 & 4) != 0).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x7D712D20C0CL;
                    String string = Spammer.i();
                    try {
                        try {
                            bl = (Boolean)this.field510.getValue();
                            if (string != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Timestamps.a(class_1512);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw Timestamps.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Timestamps module_BA56567 = this;
        long unused9 = 0x3E05F24FB6624F22L ^ l;
        this.field282 = new BooleanSetting("AM/PM", (2 ^ 3) != 0).setVisibility(() -> {
            boolean bl;
            block10: {
                block11: {
                    long l = a ^ 0x3CC364711FA1L;
                    String string = Spammer.i();
                    try {
                        try {
                            try {
                                try {
                                    bl = (Boolean)this.field331.getValue();
                                    if (string != null) break block10;
                                    if (!bl) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw Timestamps.a(class_1512);
                                }
                                bl = (Boolean)this.field510.getValue();
                                if (string != null) break block10;
                            }
                            catch (class_151 class_1513) {
                                throw Timestamps.a(class_1513);
                            }
                            if (!bl) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1514) {
                            throw Timestamps.a(class_1514);
                        }
                        return (3 >> 1) != 0;
                    }
                    catch (class_151 class_1515) {
                        throw Timestamps.a(class_1515);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Timestamps module_BA56568 = this;
        long unused10 = 0x66CBB42FC29EC208L ^ l;
        module_BA56568.invoke72 = new EnumSetting<Rusherhack$290>("Punctuation", Rusherhack$290.ARROW);
        Timestamps module_BA56569 = this;
        long unused11 = 0x8403C4124B952BAL ^ l;
        this.field479 = new ColorSetting("Punctuation Color", new Color(class_124.field_1063.method_532(), (3 & 4) != 0)).setAlphaAllowed(3 >> 2);
        Timestamps module_BA565610 = this;
        long unused12 = 0x48AD95C47F723A02L ^ l;
        module_BA56569.string160 = new BooleanSetting("Space", (2 ^ 3) != 0);
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[5 >> 3] = this.invoke124;
        this.field510.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[9];
        settingArray2[3 & 4] = this.field205;
        settingArray2[5 >> 2] = this.field510;
        settingArray2[2] = this.field331;
        settingArray2[3] = this.string19;
        settingArray2[4] = this.string106;
        settingArray2[5] = this.field282;
        settingArray2[6] = this.invoke72;
        settingArray2[7] = this.field479;
        settingArray2[8] = this.string160;
        this.registerSettings(settingArray2);
        A = this;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x512A;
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
                throw new RuntimeException("org/rusherhack/client/impl/Timestamps", exception);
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
            Timestamps.c[n2] = Timestamps.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Timestamps.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Timestamps" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1A3B;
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
                throw new RuntimeException("org/rusherhack/client/impl/Timestamps", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Timestamps.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Timestamps.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Timestamps" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 9;
            case 1 -> 42;
            case 2 -> 28;
            case 3 -> 51;
            case 4 -> 34;
            case 5 -> 43;
            case 6 -> 55;
            case 7 -> 12;
            case 8 -> 22;
            case 9 -> 24;
            case 10 -> 53;
            case 11 -> 54;
            case 12 -> 33;
            case 13 -> 57;
            case 14 -> 56;
            case 15 -> 17;
            case 16 -> 49;
            case 17 -> 7;
            case 18 -> 60;
            case 19 -> 0;
            case 20 -> 38;
            case 21 -> 1;
            case 22 -> 10;
            case 23 -> 19;
            case 24 -> 59;
            case 25 -> 36;
            case 26 -> 23;
            case 27 -> 21;
            case 28 -> 35;
            case 29 -> 16;
            case 30 -> 37;
            case 31 -> 50;
            case 32 -> 27;
            case 33 -> 31;
            case 34 -> 30;
            case 35 -> 6;
            case 36 -> 18;
            case 37 -> 58;
            case 38 -> 46;
            case 39 -> 62;
            case 40 -> 20;
            case 41 -> 26;
            case 42 -> 32;
            case 43 -> 47;
            case 44 -> 41;
            case 45 -> 4;
            case 46 -> 40;
            case 47 -> 15;
            case 48 -> 44;
            case 49 -> 5;
            case 50 -> 63;
            case 51 -> 25;
            case 52 -> 29;
            case 53 -> 52;
            case 54 -> 61;
            case 55 -> 48;
            case 56 -> 14;
            case 57 -> 13;
            case 58 -> 11;
            case 59 -> 3;
            case 60 -> 8;
            case 61 -> 2;
            case 62 -> 45;
            default -> 39;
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
        Timestamps.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "V)Ur2)J3W.(=Z0\u001c?,5\\5Fr)1I7\u001c\u040f";
        objectArray[1] = "\u0014\u0001N-Kh\b\u001bLqQ|\u0018\u0018\u0007`Vo\u001e]ZfMi\u0012\u001dN-{r\u0014\u001fLbWN\u001e\u0007]jWz";
        objectArray[2] = "!Q[\u0002\u001c+=KY^\u0006?-H\u0012O\u0001,+\rOI\u001a*'M[\u0002=;:WUB\t";
        objectArray[3] = "4dq(co?k`g\u0002a4`d=";
        objectArray[4] = "bn(\u000bnk~t*Wt\u007fnwaFpwhr;\u000bus}pa\u020c";
        objectArray[5] = "\"%0y\u0011\u001b)*!6l\u0003:-(\u007f";
        objectArray[6] = "*C$~[s*C3\"W|0\b3<Wi7yae\u0007";
        objectArray[7] = "L\u0017\u001d q~G\u0018\fo\u001d}I\u001a\u000e 1";
        objectArray[8] = Boolean.TYPE;
        Timestamps.k[8] = "java/lang/Boolean";
        objectArray[9] = "3[o\u001a^6/AmFD\"?B&WC19\u0007}@E//\u0007[@^*2N]@E//";
        objectArray[10] = "S+#,\u0000eO1!p\u001aq_2ja\u001dbYw7g\u0006dU7#,!dN0*e!uH--l\u0015";
        objectArray[11] = "'<?eF\u001b;&=9\\\u000f+%v(X\u0007- ,eU\u001e!`>.U\u001a=<=eW\u0001%#9%P@)<?ed\u0002)7=9f\u000b.+*.Z\r-";
        objectArray[12] = ").DdlX).S8`W3eS&`B4\u0014\u0005x4\u0001";
        objectArray[13] = "\u0001\u001d\u001b\fO\u0002\u001d\u0007\u0019PU\u0016\r\u0004RAQ\u001e\u000b\u0001\b\f\\\u0007\u0007A\u0019TX\u0019\u001a\u001cRAQ\u001e\u000b\u0001\b\f^\u001f\u000f\u001bRgK\u0012\u0000\u001b=FY4\u0006\u000e\b";
        objectArray[14] = "3jrAW\f3je\u001d[\u0003)!e\u0003[\u0016.P4Z\fT";
        objectArray[15] = Void.TYPE;
        Timestamps.k[15] = "java/lang/Void";
        objectArray[16] = "Cqg5\u000f\u001cjH{/\r@p\\k,FQwOmi\u001bWlIa)\u000f\u001cKX|3\u0001\\\u007f\u0006";
        objectArray[17] = "\u0005H;oN^\u0019R93TJ\tQr\"SY\u000f\u0014/$H_\u0003T;oyE\u001fW\u000f$H_\u0003T;";
        objectArray[18] = "vIf vOjSd|l[zP/mhS|Uu eJp\u0015rkpNpUf GUuTs]aNmRoi";
        objectArray[19] = "dc8\u0017#|dc/K/s~(/U/fyY}\u000bz";
        objectArray[20] = "\u001bn3#\u000f\u0010\u0010a\"lh\u0012\u0005j\"'S";
        objectArray[21] = Integer.TYPE;
        Timestamps.k[21] = "java/lang/Integer";
        objectArray[22] = "k\tgk\u007feu\u0001}$7eo\u000bec>~/*~e=u`\u0006B\u007f!`m\u0001tx";
        objectArray[23] = "F{+C\u0014JZa)\u001f\u000e^Jbb\u000e\nVLg8C\u0007O@'*\b\u0007K\\{)C\u000bPM| \bHrFm9\u0001\u0003";
        objectArray[24] = "XK*y\u000fkqr6c\r7kf&`F&lu %\u001b ws,e\u000fkPb1\u007f\u0001+d<";
        objectArray[25] = "\u0015|p\u00118I\tfrM\"]\u0019e9\\&U\u001f`c\u0011+L\u0013 qZ+H\u000f|r\u0011'S\u001e{{Zdq\u0015jbS/\u007f\u001bzrX%N\u0003";
        objectArray[26] = "hV)T\u0002\u001atL+\b\u0018\u000edO`\u0019\u001c\u0006bJ:T\u0019\u0002wH`\u0501";
        objectArray[27] = ".\u0006Ey\u007fn!\u001fG6\u0002s)\u0017_}\u0015{0\u0002uw#w%\u0013";
        objectArray[28] = "\u0010i%\u0001e\n\u0010i2]i\u0005\n\"2Ci\u0010\rSc\u001a0P";
        objectArray[29] = "2A$<#',I>sI3,E";
        objectArray[30] = "X\u00143c#FIVxeS\u03b19\u0010qp+\\IY{eo";
        objectArray[31] = "\u0000Q&\u0016=\u0004RQ.h\u0322>\r@=\u000e/NCX0XW";
        objectArray[32] = "cj\u0001\u0005bD4tSC_\u00116|9C5#7l\u001e_9\u0017!\u0010\u0002\u0004/\u0011\"n\u0013X;\u001dZy\u0002@g\u0000c XC2x";
        objectArray[33] = "LbO\u0004\\a\u001ebGz\u03b7[\u001a,GF\b$\u0000+\f\u001b";
        objectArray[34] = "z4mRgs-*?\u0014Z .2P\u0000>2.N4\u000e!*86\u007f\u0011jwC";
        objectArray[35] = "\t\u007fx0wb\u0014#&f\u0014&\b;Pdl=\f\u000e}ds\"\b+\u0019>*$\u0002ydlh$\nGu8um\u0006xhd+;e";
        objectArray[36] = "\u001a\u007fjcemH\u007fb\u001d\u0135WV<{gw:\u0019ca";
        objectArray[37] = "\u0019\u0018s\u0016(m\u0004D-@K=\u0018\\LO//\u0018z]lK<K\u001aoH$1D\u001bh&";
        objectArray[38] = "COh Xm\r\u001c9=$r\u001f^B'Mu9El?Co\u001fDuG\u0015wILx-I0L\u0019\t.DwJZ0w\u001et\u001f\"";
        objectArray[39] = "T\u0019&>#%DH61_vYE2\"\b!\u0000\u0018nN3)HX*s#xXW";
        objectArray[40] = "(\u0000{p$'z\u0000s\u000e\u01ac\u001dyJ`>-\"d\u0016>h";
        objectArray[41] = "H |,d!\u001bsf(_pM`h&#\u001eIv}w0zRwt,_%Rwu4/lXb1O";
        objectArray[42] = "b]z4L61^5k67iHT?R+b4dh\f+a[ig\r,\u000f";
        objectArray[43] = "PWupiO\u0017Rub\u000f[\n[ \u007ffW3U ob1S\u0002=u1L\u0001@=}\u000f";
        objectArray[44] = "i*\\\u001auu5mYO\u0004z5(\u0007\u0013hHdo[K<\u001fc,\n\f\u007fo*&\u001fH\u0004/;5\u0001\fta#8Wt";
        objectArray[45] = "_2\u0004L2%\u0010m\u001e61%R]\u000eM+\"Og\u000eJ;H@h^\t8&Tf\u0010[J9\u001fh\u0015N'v@ro";
        objectArray[46] = "d5[Is\u0019v!\u000e\u0019\u001a^f?\u0000\\fIq\u000b\f[fEm?\u001a'z\u001e{9\u0019YkBo5aNzZ3(X\u0017 YfP";
        objectArray[47] = "f`Ch3\u001a4`K\u0016\u0529 *#Rl!Me|H";
        objectArray[48] = "\u0012r\t)O(@r\u0001Wl\u0012\u0012r\t)O(@r\u0001";
        objectArray[49] = "\"\u001894\u000ftp\u00181J\u0432NsR\"z\u0006qn\u000e|,";
        objectArray[50] = "\u0014\u00122l\u0007\u001eZ\n?:\u007f\u000bI\r3m\u00139\u001dIc4EnF\u0016=g@PO@!w\u007f^G\u00105r\u000f\u0010_\u001dc\n";
        objectArray[51] = "\u0006bnn(2]t{|SB&PB\u00043r\u0016se?hd\u0003a";
        objectArray[52] = "Xn%jxh\nn-\u0014\u0281R\u0007&.w)mTu4s\u0012";
        objectArray[53] = "w[KW\u0003v~\rWG<-x@E]P\u001f.\u0002\u001c\u0001\rH{\u0002\u001fGR'v\r\u001e@<*rRH\u0005\u0002#$NX:";
        objectArray[54] = "^8\u001ai^dNi\nf\"7Sd\u000euu`\n7Q\u0019NhBy\u0016$^9Rv";
        objectArray[55] = "7s_5]&esWK\u049b\u001c{0N1Oq4oT";
        objectArray[56] = "8\u0000dV\u0001kvS5K}`d\u0011NQ\u0014sB\n`I\u001aid\u000by1Lq2\u0003t[\u001067V\u0005";
        objectArray[57] = "\u000bT,d\u001fELQ,vyE_[`k>U6\u0001#\u007f\u001e\u0005KSa\u007f\u0016;\u000bT,d\u001fELQ,vy";
        objectArray[58] = "\u000b\u0013vvT\u0003^\u000f=roX1X>\u007f\u0017BA\u00114jS9";
        objectArray[59] = "C5\u0015.+S\u00115\u001dP\u022di\u000fv\u0004*9\u0004@)\u001e";
        objectArray[60] = "\u001c-\u0010\u0010|=\u0012#K\u0004\u00158Nal\bp.}|Q\u0000\u007f'N\u001d\u0014_l$\u001d`F\u001dl,#\"\u001a[d*],\u0014\u0000pC";
        objectArray[61] = ",\u001fEs)=~\u001fM\r\u02ff\u0007`\\Tw;j/\u0003N";
        objectArray[62] = "C\u0001np{!\u0011\u0001f\u000ex\u001bBBf?c{\u001b\u000f*a\u0011'O\u0001%|q~\u0002M{\u000e";
        objectArray[63] = "Ws\u001c\u0010`-\u0019k\u0011F\u00188\nl\u001d\u0011t\n^(MK\"]VnF\u0018i7\n)CM\u0018m\u0004q\u001b\u000eh#\u001c|Mv";
        objectArray[64] = "\u0002n,^f\u0012Pn$ \u0434(N-=ZtE\u0001r'";
        objectArray[65] = "5t\u0003\u001a3\u0003ge\u000b\u0014\u000fM\u000b2\u0010Iw\u001a{{\u001a\\3a0q\u0005\\t\u0011y{\u0010\u0018\u000f";
        objectArray[66] = "H.6O0^X\u007f&@L\u0006Ic&X 4\u0019$|?!\nT}<_r\t\u001b\"F";
        objectArray[67] = "\u0004\u001aM!QjM\u0010Xe*aC\u000bZ%QE^\u001e@Y\u0011bR\u001a[)XhG^ g\u0014cX\\]5VcPb";
        objectArray[68] = "$5=\u0003\u001a\u000ev55}\u057e4&w}\f\u0019J(y&\u0018";
        objectArray[69] = "RK\\E\u0007yC\t\u0017CwQi.!dwy\fN\u0018K\u0016hN\u0005\u001e";
        objectArray[70] = "S0\u0006\u000bmXZf\u001a\u001bR\bP:\f\n\u0005\\\rlV^R\u0004V9\u0005Yl\r\u0000%\u0015";
        objectArray[71] = "+Htuijw\u000fq \u0018owJ\u0014gba|YO `mbM?ijx&6";
        objectArray[72] = "M5/\r\u0002T\u0011r*Xs[\u00117t\u0004\u001fi@p(\\H>L(u\u0005\u000bN\u00020xSs";
        objectArray[73] = "'~\u000e\u0014G0xk\u0004\n>,\u0018>F\tF{hwL\u001c\u0002\u0000#}S\u001cEpjwFX>";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "F(\u0013\u0004_^WjX\u0002/\u017a',Q\u0017WDWe[\u0002\u0013";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Timestamps.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Timestamps.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Timestamps.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Timestamps.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Timestamps.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Timestamps.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Timestamps.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Timestamps.o(clazz3, string2, clazz2)) != null) {
                    Timestamps.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Timestamps.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Timestamps.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Timestamps.D(273070373584176L, 0L);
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
        Method method = Timestamps.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Timestamps.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Timestamps.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = Timestamps.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Timestamps.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Timestamps.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Timestamps.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Timestamps.D(273070373584176L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Timestamps.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Timestamps.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Timestamps.D(273070373584176L, 0L);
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
            if (c == 'U' || c == 'h' || c == '\u00c0' || c == 'I') {
                field = Timestamps.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Timestamps.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Timestamps.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Timestamps" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Timestamps.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Timestamps.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Timestamps.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
}


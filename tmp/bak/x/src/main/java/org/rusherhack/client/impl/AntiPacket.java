/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_9145;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.BooleanSetting$3;
import org.rusherhack.client.impl.BooleanSetting$5;
import org.rusherhack.client.impl.BooleanSetting$7;
import org.rusherhack.client.impl.BooleanSetting$9;
import org.rusherhack.client.impl.RusherhackImpl4;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.string16;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class AntiPacket
extends ToggleableModule {
    private final BooleanSetting invoke51;
    private final HashMap<class_9145<?>, BooleanSetting> invoke79;
    private final BooleanSetting field501;
    private final BooleanSetting field121;
    private final HashMap<class_9145<?>, BooleanSetting> string87;
    private final BooleanSetting field635;
    public static AntiPacket field59;
    private final BooleanSetting field167;
    private final StringSetting field539;
    private final StringSetting field78;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public AntiPacket() {
        super(RusherhackImpl38.U("^HkOOG|MzR"), "Allows you to cancel certain packets", ModuleCategory.MISC);
        block9: {
            JsonSerializable jsonSerializable;
            class_9145<?> class_91452;
            Map.Entry<class_9145<?>, Supplier<String>> entry;
            Iterator<Map.Entry<class_9145<?>, Supplier<String>>> iterator;
            Iterator<Map.Entry<class_9145<?>, Supplier<String>>> iterator2;
            int n;
            AntiPacket module_B31D24;
            long l;
            block8: {
                l = a ^ 0x29DEB89F9280L;
                module_B31D24 = jsonSerializable;
                int n2 = RusherhackImpl33.field192();
                AntiPacket module_B31D242 = module_B31D24;
                AntiPacket module_B31D243 = module_B31D24;
                long unused0 = 0x348A95195BA74208L ^ l;
                long unused1 = 0x732E9BEE2B5CCC4DL ^ l;
                AntiPacket module_B31D244 = module_B31D24;
                long unused2 = 0x3C35C3A2658EFDA0L ^ l;
                module_B31D243.invoke51 = new BooleanSetting(RusherhackImpl38.U("bzDjA"), 3 >> 2);
                AntiPacket module_B31D245 = module_B31D24;
                long unused3 = 0x233315D35ECA02F3L ^ l;
                module_B31D244.field635 = new BooleanSetting("Clientbound", (3 ^ 3) != 0);
                AntiPacket module_B31D246 = module_B31D24;
                long unused4 = 0x44B06E7B52006A7FL ^ l;
                module_B31D243.field501 = new BooleanSetting(RusherhackImpl38.U("uzTiCmDpSqB"), (3 & 4) != 0);
                AntiPacket module_B31D247 = module_B31D24;
                long unused5 = 0x4C6D27FB35A0793FL ^ l;
                module_B31D243.field167 = new BooleanSetting$9(module_B31D24, "Toggle All", (Boolean)((3 ^ 3) != 0));
                AntiPacket module_B31D248 = module_B31D24;
                long unused6 = 0x609FB38BCAAF66DAL ^ l;
                module_B31D243.field121 = new BooleanSetting$7(module_B31D24, RusherhackImpl38.U("KIxAsC?gsJ"), (Boolean)((2 & 5) != 0));
                AntiPacket module_B31D249 = module_B31D24;
                long unused7 = 0x7AA74452F84BB3DEL ^ l;
                module_B31D243.field78 = new StringSetting("Search", "");
                AntiPacket module_B31D2410 = module_B31D24;
                long unused8 = 0x68B36B26D2DD0407L ^ l;
                module_B31D243.field539 = new StringSetting(RusherhackImpl38.U("LC~T|N"), "");
                AntiPacket module_B31D2411 = module_B31D24;
                module_B31D243.string87 = new HashMap();
                AntiPacket module_B31D2412 = module_B31D24;
                module_B31D243.invoke79 = new HashMap();
                field59 = module_B31D243;
                module_B31D243.field78.setParent(module_B31D24.field635);
                module_B31D243.field167.setParent(module_B31D24.field635);
                module_B31D243.field539.setParent(module_B31D24.field501);
                module_B31D242.field121.setParent(module_B31D24.field501);
                module_B31D242.field78.setShouldSerialize((3 ^ 3) != 0);
                module_B31D24.field167.setShouldSerialize(3 >> 2);
                module_B31D24.field539.setShouldSerialize((3 & 4) != 0);
                module_B31D24.field121.setShouldSerialize(5 >> 3);
                AntiPacket module_B31D2413 = module_B31D24;
                module_B31D2413.field635.getSubSettings().add(2 & 5, module_B31D24.field167);
                AntiPacket module_B31D2414 = module_B31D24;
                module_B31D2413.field635.getSubSettings().add(5 >> 3, module_B31D2414.field78);
                module_B31D2414.field501.getSubSettings().add(3 ^ 3, module_B31D24.field121);
                module_B31D2413.field501.getSubSettings().add(3 & 4, module_B31D24.field539);
                Setting[] settingArray = new Setting[3 >> 1];
                settingArray[3 ^ 3] = module_B31D24.invoke51;
                AntiPacket.d("\u00ee", (Object)module_B31D242, (Object)settingArray, (long)-2023789410171575081L, (long)l);
                n = n2;
                iterator = iterator2 = RusherhackImpl4.field87.entrySet().iterator();
                while (true) {
                    if (!iterator.hasNext()) break;
                    entry = iterator2.next();
                    class_91452 = entry.getKey();
                    jsonSerializable = new BooleanSetting$5(module_B31D24, class_91452.comp_2231().method_12832(), (2 & 5) != 0, entry);
                    try {
                        JsonSerializable jsonSerializable2 = jsonSerializable;
                        ((BooleanSetting)jsonSerializable2).setVisibility(() -> module_B31D24.lambda$new$0((BooleanSetting)jsonSerializable2));
                        module_B31D24.string87.put(class_91452, (BooleanSetting)jsonSerializable);
                        Setting[] settingArray2 = new Setting[3 >> 1];
                        settingArray2[3 & 4] = jsonSerializable;
                        AntiPacket.d("\u00ee", (Object)module_B31D24.field635, (Object)settingArray2, (long)-2021330348604275864L, (long)l);
                        iterator = iterator2;
                        if (n == 0) {
                            continue;
                        }
                        break block8;
                    }
                    catch (class_151 class_1512) {
                        throw AntiPacket.a(class_1512);
                    }
                }
                iterator = RusherhackImpl4.invoke85.entrySet().iterator();
            }
            Iterator<Map.Entry<class_9145<?>, Supplier<String>>> iterator3 = iterator2 = iterator;
            while (true) {
                if (!iterator3.hasNext()) break;
                entry = iterator2.next();
                class_91452 = entry.getKey();
                jsonSerializable = new BooleanSetting$3(module_B31D24, class_91452.comp_2231().method_12832(), 5 >> 3, entry);
                try {
                    JsonSerializable jsonSerializable3 = jsonSerializable;
                    ((BooleanSetting)jsonSerializable3).setVisibility(() -> module_B31D24.lambda$new$1((BooleanSetting)jsonSerializable3));
                    module_B31D24.invoke79.put(class_91452, (BooleanSetting)jsonSerializable);
                    Setting[] settingArray = new Setting[4 ^ 5];
                    settingArray[5 >> 3] = jsonSerializable;
                    AntiPacket.d("\u00ee", (Object)module_B31D24.field501, (Object)settingArray, (long)-2021330348604275864L, (long)l);
                    if (n == 0) {
                        iterator3 = iterator2;
                        continue;
                    }
                    break block9;
                }
                catch (class_151 class_1513) {
                    throw AntiPacket.a(class_1513);
                }
            }
            string16.string151(() -> {
                long l = a ^ 0x7D5FB87D2E99L;
                this.field635.getSubSettings().sort(Comparator.comparing(Setting::getDisplayName));
                this.field501.getSubSettings().sort(Comparator.comparing(Setting::getDisplayName));
            });
            Setting[] settingArray = new Setting[2];
            settingArray[3 ^ 3] = module_B31D24.field635;
            settingArray[5 >> 2] = module_B31D24.field501;
            AntiPacket.d("\u00ee", (Object)module_B31D24, (Object)settingArray, (long)-2023789410171575081L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string2(EventPacket$Send eventPacket$Send) {
        boolean bl;
        long l;
        block14: {
            AntiPacket module_B31D24;
            int n;
            block13: {
                l = a ^ 0x74C87DF97B9L;
                n = RusherhackImpl33.field535();
                module_B31D24 = class_25962;
                try {
                    if (!((Boolean)module_B31D24.field501.getValue()).booleanValue()) {
                        return;
                    }
                }
                catch (class_151 class_1512) {
                    throw AntiPacket.a(class_1512);
                }
                class_2596<?> class_25962 = eventPacket$Send.getPacket();
                try {
                    bl = module_B31D24.invoke79.containsKey(class_25962.method_65080());
                    if (n == 0) break block13;
                    if (!bl) {
                        return;
                    }
                }
                catch (class_151 class_1513) {
                    throw AntiPacket.a(class_1513);
                }
                bl = (Boolean)module_B31D24.invoke79.get(class_25962.method_65080()).getValue();
            }
            try {
                try {
                    if (n == 0) break block14;
                    if (!bl) return;
                }
                catch (class_151 class_1514) {
                    throw AntiPacket.a(class_1514);
                }
                bl = (Boolean)module_B31D24.invoke51.getValue();
            }
            catch (class_151 class_1515) {
                throw AntiPacket.a(class_1515);
            }
        }
        try {
            if (bl) {
                long unused0 = 0x7962B1E951C65032L ^ l;
                ChatUtils.print("Cancelled " + String.valueOf(class_25962.method_65080().comp_2231()));
            }
        }
        catch (class_151 class_1516) {
            throw AntiPacket.a(class_1516);
        }
        eventPacket$Send.setCancelled(5 >> 2);
    }

    private /* synthetic */ boolean lambda$new$1(BooleanSetting jsonSerializable) {
        long l = a ^ 0x6E77D264D009L;
        AntiPacket module_B31D24 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = module_B31D24;
        return ((Setting)jsonSerializable2).getDisplayName().toLowerCase().contains(((String)((AntiPacket)jsonSerializable).field539.getValue()).toLowerCase());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke61(EventPacket$Receive eventPacket$Receive) {
        boolean bl;
        long l;
        block14: {
            AntiPacket module_B31D24;
            int n;
            block13: {
                l = a ^ 0x701AED1D0C7L;
                n = RusherhackImpl33.field192();
                module_B31D24 = class_25962;
                try {
                    if (!((Boolean)module_B31D24.field635.getValue()).booleanValue()) {
                        return;
                    }
                }
                catch (class_151 class_1512) {
                    throw AntiPacket.a(class_1512);
                }
                class_2596<?> class_25962 = eventPacket$Receive.getPacket();
                try {
                    bl = module_B31D24.string87.containsKey(class_25962.method_65080());
                    if (n != 0) break block13;
                    if (!bl) {
                        return;
                    }
                }
                catch (class_151 class_1513) {
                    throw AntiPacket.a(class_1513);
                }
                bl = (Boolean)module_B31D24.string87.get(class_25962.method_65080()).getValue();
            }
            try {
                try {
                    if (n != 0) break block14;
                    if (!bl) return;
                }
                catch (class_151 class_1514) {
                    throw AntiPacket.a(class_1514);
                }
                bl = (Boolean)module_B31D24.invoke51.getValue();
            }
            catch (class_151 class_1515) {
                throw AntiPacket.a(class_1515);
            }
        }
        try {
            if (bl) {
                long unused0 = 0x3A6B1655459C77B8L ^ l;
                ChatUtils.print("Cancelled " + String.valueOf(class_25962.method_65080().comp_2231()));
            }
        }
        catch (class_151 class_1516) {
            throw AntiPacket.a(class_1516);
        }
        eventPacket$Receive.setCancelled((2 ^ 3) != 0);
    }

    private /* synthetic */ boolean lambda$new$0(BooleanSetting jsonSerializable) {
        long l = a ^ 0x775CC34EEE33L;
        AntiPacket module_B31D24 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = module_B31D24;
        return ((Setting)jsonSerializable2).getDisplayName().toLowerCase().contains(((String)((AntiPacket)jsonSerializable).field78.getValue()).toLowerCase());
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x78F5;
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
                throw new RuntimeException("org/rusherhack/client/impl/AntiPacket", exception);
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
            AntiPacket.c[n2] = AntiPacket.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AntiPacket.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AntiPacket" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 54;
            case 1 -> 4;
            case 2 -> 59;
            case 3 -> 50;
            case 4 -> 0;
            case 5 -> 1;
            case 6 -> 56;
            case 7 -> 9;
            case 8 -> 17;
            case 9 -> 29;
            case 10 -> 24;
            case 11 -> 51;
            case 12 -> 22;
            case 13 -> 6;
            case 14 -> 40;
            case 15 -> 2;
            case 16 -> 41;
            case 17 -> 10;
            case 18 -> 57;
            case 19 -> 55;
            case 20 -> 15;
            case 21 -> 26;
            case 22 -> 16;
            case 23 -> 35;
            case 24 -> 18;
            case 25 -> 21;
            case 26 -> 19;
            case 27 -> 63;
            case 28 -> 62;
            case 29 -> 60;
            case 30 -> 43;
            case 31 -> 12;
            case 32 -> 38;
            case 33 -> 46;
            case 34 -> 52;
            case 35 -> 39;
            case 36 -> 30;
            case 37 -> 47;
            case 38 -> 42;
            case 39 -> 58;
            case 40 -> 8;
            case 41 -> 5;
            case 42 -> 28;
            case 43 -> 61;
            case 44 -> 3;
            case 45 -> 33;
            case 46 -> 49;
            case 47 -> 37;
            case 48 -> 13;
            case 49 -> 36;
            case 50 -> 20;
            case 51 -> 7;
            case 52 -> 48;
            case 53 -> 31;
            case 54 -> 32;
            case 55 -> 53;
            case 56 -> 27;
            case 57 -> 23;
            case 58 -> 14;
            case 59 -> 25;
            case 60 -> 45;
            case 61 -> 44;
            case 62 -> 34;
            default -> 11;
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
        AntiPacket.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "PjF~\r\u0012[eW1p\nHb^x";
        objectArray[1] = "*Wy1>=!Xh~_3*Sl$";
        objectArray[2] = "`Q\n/Ug|K\bsOslHCbH`j\r\u001edSffM\n/tw{W\u0004o@";
        objectArray[3] = "\fweVN`\u0010mg\nTt\u0000n,\u001bP|\u0006kvVUx\u0013i,\u000b";
        objectArray[4] = ")Kx+$z5Qzw>n%R1f9}#\u0017l`\"{/Wx+\u0014`)Uzd8\\#Mkl8h";
        objectArray[5] = "86f&54&>|iS !?]&k";
        objectArray[6] = "\r\u007foE'{\u0011em\u0019=o\u0001f&\b9g\u0007c|E<c\u0012a&\u0317";
        objectArray[7] = Integer.TYPE;
        AntiPacket.g[7] = "java/lang/Integer";
        objectArray[8] = ")\u0013&w\u0015]5\t$+\u000fI%\no:\u000bA#\u000f5w\u0006X/O$/\u0002F2\u0012o7\u0002\\1\u000e32Im0\u0004/-7I%\n$-";
        objectArray[9] = "77\u0000\u0001 \u000f77\u0017],\u0000-|\u0017C,\u0015*\rF\u001atP";
        objectArray[10] = "(ps>f!(pdbj.2;d|j;5J>!?}";
        objectArray[11] = "pDz2F\npDmnJ\u0005j\u000fmpJ\u0010m~<%\u001dS";
        objectArray[12] = ".\u007f\n2\u00078.\u007f\u001dn\u000b744\u001dp\u000b\"3EO)[";
        objectArray[13] = "\u000b;r.\u0014Y\u00004caxZ\u000e6a.T";
        objectArray[14] = Boolean.TYPE;
        AntiPacket.g[14] = "java/lang/Boolean";
        objectArray[15] = "3\u0015+icJ/\u000f)5y^?\fb$~M9I)1tQ(I8>aZr\":\"\u007fK\u001f\u0006\"$tS0\u0006.+t";
        objectArray[16] = Void.TYPE;
        AntiPacket.g[16] = "java/lang/Void";
        objectArray[17] = "JPy:\u0012!VJ{f\b5FI0w\f=@Lj:\u0001$L\fk`\t8V\f]|\u0001 pVwx\u0013";
        objectArray[18] = "S\u0010|P/SO\n~\f5G_\t5\u001d2TYLh\u001b)RU\f|P\u000eRN\u000bu\u0019\u000eCH\u0016r\u0010:";
        objectArray[19] = "E[uU|\u0002NTd\u001a\u0011\u0006NHPQ#\u001bJT`Q";
        objectArray[20] = "\u0014Fk5\u00165\nNqzt)\rS";
        objectArray[21] = "Rv#3&FL~9|K\\Ug4 iGWe";
        objectArray[22] = "AZCX\u00165_RY\u0017^5EXAPW.\u0005}@W[4BT[";
        objectArray[23] = "\u0001\u001e\u0013H?\u0018('\u000fR=D23\u001fQvU5 \u0019\u0014+S.&\u0015T?\u0018\t7\bN1X=i";
        objectArray[24] = "<baok? xc3q+0{(\"u#6~rox::>`$x>&bcot%7ej$7\u0007<ts-|\t2dc&v8*";
        objectArray[25] = "2)'aJ\u0003.3%=P\u0017>0n,T\u001f854aQ\u001b-7n\u047d";
        objectArray[26] = "FKK@V\u0004XCQ\u000f1\u0005IX\\U\u0017\u0003";
        objectArray[27] = "pE\fD\u0007UnM\u0016\u000bOUtG\u000eLFN4f\u0015JEE{J)PYPvM\u001fW";
        objectArray[28] = "\u0011kT,\u0012W\rqVp\bC\u001dr\u001da\fK\u001bwG,\u0001R\u00177Ug\u0001V\u000bkV,\rM\u001al_gNo\u0011}Fn\u0005";
        objectArray[29] = "3$/\u0018oP\u001a\u001d3\u0002m\f\u0000\t#\u0001&\u001d\u0007\u001a%D{\u001b\u001c\u001c)\u0004oP;\r4\u001ea\u0010\u000fS";
        objectArray[30] = "Br,\fI\u000f\\z6C*\u001bX7\u001f\u0003\u0013\bQ";
        objectArray[31] = "9\b\\+d\u001c'\u0000Fd\u0019\f'";
        objectArray[32] = "z\u0014\u0002+,Mf\u000e\u0000w6Yv\rKf2Qp\b\u0011+\u0176";
        objectArray[33] = "Iu-J\u001e\u0013Bz<\u0005b\nMz:I\\\u001a";
        objectArray[34] = "~bt0arbxvl{fr{=}|ut>rpzjpdzq})P~zsrsx\u007f}";
        objectArray[35] = "\u0017\bw\u0001e.\u000b\u0012u]\u007f:\u001b\u0011>L{2\u001d\u0014d\u0001~6\b\u0016>\u0386";
        objectArray[36] = "\u0014q76\u0010{\u0015\",ez0B7\u000bg\u001d6K'\u000bj\u0000*F/1u\u0017K\u001e:0zF!Hu<dzp\u0015,amJqF72\u0007";
        objectArray[37] = "*\u0015SO1+%N\u0002_[0+Qg_<6\"AgR!*/I]M6Kw\\\\Bg!!\u0013P\\['~BLU;(%\u0013\\?";
        objectArray[38] = "H-0#CaB)-*=\u0149r*jt\fvB+9o_";
        objectArray[39] = "w\u001eHQ!\u000b(G]V\u001d\u0006!KlQw4 [KM{\u00006'TMm\u000esHTA\u007fPMMYUz\u00127DJ\u0012po";
        objectArray[40] = "4\u0007vDuOk^cCIDcBWP-Vc>sT3GdL`\u0007;+";
        objectArray[41] = "nV4\u0010\u0003^cDeA8w@rB,WM<\u00152@Z_mD";
        objectArray[42] = "\u001an\"Se]\u001f=gS\u0015\u043cz68\u0001%\u000f\u0011\u007f4Wj";
        objectArray[43] = "^v.C _[%kCP\u0112>.4\u0011`\rUg8G/";
        objectArray[44] = "\u001b>a-Ml\u001a~~y13K<W!Z?K<\u000fvA`\u00181c'XmK@";
        objectArray[45] = "\u0017K\u007fa.oMN\u007fc\u0015<A\u0017cg|0x\u0019cwxV\u0017\u0001gw)<ANki\u0015";
        objectArray[46] = ",jpd\u0016O&nmmh\u00c1\u0016l,4XLkf()Q";
        objectArray[47] = "Nt\u00126u\u0005\u001fp\u00190K\u001bJw+e-\u000bJo\u0004a'`\u0016z\u0000qw\n@5\foK\nIr\u0007q1\u0003Z5\r\f";
        objectArray[48] = "\u0001i\u0018\u000e\u0007AUd\u001e\u0014}\u057fd?\u001c\u0010\u0006_\u001c2MS\u001c3\u000e7[\b\u0000I\u0007$\u001c\u0002}";
        objectArray[49] = "|\u0018\u001bIR=5\u0014M\u0006b;!\u0003\\\b9;;\u007fCD\u00195w\u0014\\\u0015\u001cfG";
        objectArray[50] = "=n\n[p\u00111n\u0013[\u000bA[~\f\u001beP7z\n\u000f\u000b\u0004\"f\u001bWg\u0000$ru";
        objectArray[51] = "vgJ\u0001$#yv\u0012\u0005\\#wj{P\"8r6\u0005\u000f-+*\u0006\u0001\u0001&&qt\u0012R.Jqh\u0002\u000b!0x{E\u0001\\";
        objectArray[52] = "\u000eQr0\b2Q\bg749Y\u0014V0^\rY\u0014q,R9Oh`,\u0005;L\u0001o=]?4";
        objectArray[53] = "RoT\u0012\u0004rXkI\u001bz\u0495hh\u000eEKeXi]^\u0018";
        objectArray[54] = "S\u0013\u000f\u0000\u001f|\t\u0016\u000f\u0002$;\u000bL\n\u0006c+b\u0019\u0006\u000bYy\bOI\u0007GES\u0013\u000f\u0000\u001f|\t\u0016\u000f\u0002$";
        objectArray[55] = "p3\u00017g\u001az7\u001c>\u0019\u04a5JcYhi\r*l\u00029y";
        objectArray[56] = "OI5}&SEM(tX\u0218uNo*iDEO<1:";
        objectArray[57] = ".\u001b:2.^g\u0017l}\u001eZx\u0000\u0007xsOy\u0016uk G\u0015\u0006jxr_g\u00159p\u001e";
        objectArray[58] = "]2j\u0017O\u0011Y4~y\u000e\u001ap,d\u0014\b6]0vy\u001b\u0004E%&\u0015\u001f\u0002QK";
        objectArray[59] = "\u000f78!*h\u00053%(T|5;)\u007fk\u007fQm2.8\u0015\u0005z6.>qSag}T";
        objectArray[60] = "x370h]1?a\u007fX]$2vi9P8\u0017gqXL..fj*_}&\n1)V>h`gfZ T";
        objectArray[61] = "n\u0015\u001d\u0005 \u0004'\u0019KJ\u0010\u0017(\u000e O}\u00159\u0018R\\.\u001dU\bMO|\u0005'\u001b\u001eG\u0010\u00158\bL_b\u0006k\u0000 ";
        objectArray[62] = "\u0002+Qocp\u0006-E\u0001 u\u000f/MF0\u001c\u0011?Zm4n\u0002lR\u00017e\u001a<\u001dm3c\u000eR";
        objectArray[63] = "rc.\u0014Z5qz\u007f\u0011+\u01d5N#l\u0019B50|c\n\u001a\u0005";
        objectArray[64] = "B\u00011\u0018FxI\u0014hE\u007fzN\u001fs \u0005qY\u0003eR\u0016\"Qo";
        objectArray[65] = "nT\u0019EJ\"?M\u0014\u0016;+=XE\u001cW\u0019n\u0019\u001dK\u0003No\u0014\u0018\u0001F60ZG\u001e;";
        objectArray[66] = "X\u0005t\u0002LcR\u0001i\u000b2\u03c5b\u0002s\u000f\u0002.\tK\u007fYM";
        objectArray[67] = "4\u0017bH{(5Dy\u001b\u0011cbQ[\u0018jyeLa\u0018mi\u000fO9E)vmI{F{\u00184\u0017bH{(5Dy\u001b\u0011";
        objectArray[68] = " \u000eH#\u0015`yF]dpd.XUd\fs9lYc\f\u007f%XO\u001f\u0013\u007f3V\np\u0013s!\b4u\u001eg$JN|\r .7";
        objectArray[69] = "p\u0015f\u001cQHk\u0003'G2\u0017y\u0000]HCxn\u0011dIX\n}Bl%";
        objectArray[70] = "{\u0007\rk\u0011\u000e$^\u0018l-\u0011,B*\u007fW\u0007'Br,\u0014\u0015<\u0002\u0016sM\u0000;>\u0018xT\r<D\u0011k\u0013\u0007A";
        objectArray[71] = "\u000eO|={v\u0004Ka4\u0005\u01194\u001f$buaT\u0010\u007f3e";
        objectArray[72] = "\u000bw8o!F\u0000ba2\u0018B\u0003b@:h^j(w7e\u001e\u0000~8;{\"";
        objectArray[73] = "`\u001fdW.Y\u007fNa\u0004\u001eSyOe]bU\u007f\"~Z \n<FuOyW\u0005";
        objectArray[74] = "tk\u0005\\A\u0018)k\r\u0018|C&e\u0007E\u0010qr#W\u0019F&\"`\u0016LAJ&f\u0002\"";
        objectArray[75] = ":U*\u0013\u001d80Q7\u001ac\u05cd\u0000RpDR/0S#_\u0001";
        objectArray[76] = "F:DUb?E#\u0015P\u0013\u04c2zz\u0006Xz?\u0004%\tK\"\u000f";
        objectArray[77] = "olg\u0005.&05r\u0002\u0012-8)T\u0019i:1<i>{'8Uq\u0001c,h9u\u0007wB";
        objectArray[78] = " \u0002xO/N,\u000eh@\u0015-G\u0017x_{M+\u0013~K\u0015\u0019>\u000fo\u0013y\u001d8\u001b\u0001";
        objectArray[79] = "\u000ecz\u001c:\u0002Q-%\u0003G\u0011V6?1}@\njGY5\u0018Ony\u00045\u0010\u000bS";
        objectArray[80] = "\u001e\u0017T.\bo\u0014\u0013I'v\u01bf$\u0010\u000eyGx\u0014\u0011]b\u0014";
        objectArray[81] = "\u0007vE5o'\u0003pQ[9,\bs]:40ncR*4,\u000e>\u000e58K_~T&n!\t1X8R";
        objectArray[82] = ";^@MKh1Z]D5\u03c0\u0001YG@\u0005%j\u0010K\u0016J";
        objectArray[83] = "8^\u000ebGub\u0018\nd-k)\u0002Ve-z*\u0012^$A~,\u00060sCj4\u001eJzP->c";
        objectArray[84] = "l\u0012\n'lY=\u001b@uRYf\u0013Js(Sg\u00192t(\fx\u001fHt(X8v_~j\u000f?\u001d\u000ew ]\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "\u0004FVC\f+\u000bW\u000eGt9\u000e]\u001b.\u0019&Q\u001aYEH/\u001bHgD\u001a;\u000eZ\u001dM\t|\u0004'";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AntiPacket.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                AntiPacket.f[n] = clazz = Class.forName(g[n]);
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
        Field field = AntiPacket.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AntiPacket.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AntiPacket.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiPacket.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiPacket.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiPacket.o(clazz3, string2, clazz2)) != null) {
                    AntiPacket.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiPacket.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiPacket.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiPacket.D(77326645103963L, 0L);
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
        Method method = AntiPacket.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AntiPacket.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AntiPacket.C(l, l2);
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
                clazz3 = AntiPacket.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiPacket.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiPacket.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiPacket.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiPacket.D(77326645103963L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiPacket.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiPacket.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiPacket.D(77326645103963L, 0L);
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
            if (c == '\u00c9' || c == '\u00cd' || c == 'Q' || c == 'H') {
                field = AntiPacket.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AntiPacket.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00b5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AntiPacket.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AntiPacket" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AntiPacket.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiPacket.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}


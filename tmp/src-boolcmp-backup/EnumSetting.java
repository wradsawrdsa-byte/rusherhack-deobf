/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting$1;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public class EnumSetting<T extends java.lang.Enum<?>>
extends Setting<T> {
    private static Setting[] G;
    private static final long b;
    private static final Object[] c;
    private static final String[] h;

    @Override
    public String getDisplayValue() {
        long l = b ^ 0x74647DB30B90L;
        return StringUtils.toTitleCase(((Enum)this.getValue()).name());
    }

    @Override
    public EnumSetting<T> onChange(Consumer<T> object) {
        EnumSetting enumSetting = object2;
        Object object2 = object;
        object = enumSetting;
        return (EnumSetting)super.onChange(object2);
    }

    @Override
    public EnumSetting<T> setDescription(String object) {
        EnumSetting enumSetting = object2;
        Object object2 = object;
        object = enumSetting;
        return (EnumSetting)super.setDescription((String)object2);
    }

    @Override
    public EnumSetting<T> setHidden(boolean bl) {
        boolean bl2 = bl;
        EnumSetting enumSetting = this;
        return (EnumSetting)super.setHidden(bl2);
    }

    public void decrement() {
        long l = b ^ 0x3A8B32550CD9L;
        Enum[] enumArray = enumArray2;
        Enum[] enumArray2 = (Enum[])((Enum)enumArray.getValue()).getClass().getEnumConstants();
        int n = ((Enum)enumArray.getValue()).ordinal() - (3 >> 1);
        try {
            if (n < 0) {
                enumArray.setValue(enumArray2[enumArray2.length - (2 ^ 3)]);
                return;
            }
        }
        catch (class_151 class_1512) {
            throw EnumSetting.a(class_1512);
        }
        enumArray.setValue(enumArray2[n]);
    }

    @Override
    public EnumSetting<T> onChange(Runnable object) {
        EnumSetting enumSetting = object2;
        Object object2 = object;
        object = enumSetting;
        return (EnumSetting)super.onChange((Runnable)object2);
    }

    public EnumSetting(String string, T object) {
        super(string, (EnumSetting)enumSetting2);
        EnumSetting enumSetting = enumSetting2;
        EnumSetting<T> enumSetting2 = object;
        object = enumSetting;
    }

    @Override
    public JsonElement serializeValue() {
        long l = b ^ 0x549446FA5825L;
        return new JsonPrimitive(((Enum)this.getValue()).name());
    }

    @Override
    public EnumSetting<T> setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        EnumSetting enumSetting = this;
        return (EnumSetting)super.setShouldSerialize(bl2);
    }

    public String[] getOptions(boolean bl) {
        String[] stringArray;
        block8: {
            int n;
            long l = b ^ 0x7EB817567538L;
            EnumSetting enumSetting = this;
            Enum[] enumArray = (Enum[])((Enum)enumSetting.getValue()).getClass().getEnumConstants();
            String[] stringArray2 = new String[enumArray.length];
            boolean bl2 = BooleanSetting.i();
            int n2 = n = 3 >> 2;
            while (true) {
                String string;
                block9: {
                    try {
                        try {
                            try {
                                if (n2 >= enumArray.length) break;
                                stringArray = stringArray2;
                                if (!bl2) break block8;
                            }
                            catch (class_151 class_1512) {
                                throw EnumSetting.a(class_1512);
                            }
                            int n3 = n;
                            if (bl) {
                            }
                            break block9;
                        }
                        catch (class_151 class_1513) {
                            throw EnumSetting.a(class_1513);
                        }
                        string = StringUtils.toTitleCase(enumArray[n].name());
                    }
                    catch (class_151 class_1514) {
                        throw EnumSetting.a(class_1514);
                    }
                }
                string = enumArray[n].name();
                stringArray[n3] = string;
                n2 = ++n;
            }
            stringArray = stringArray2;
        }
        return stringArray;
    }

    public EnumSetting(String string, String string2, T object) {
        super(string, string2, (EnumSetting)enumSetting2);
        EnumSetting enumSetting = enumSetting2;
        EnumSetting<T> enumSetting2 = object;
        object = enumSetting;
    }

    @Override
    public EnumSetting<T> setVisibility(BooleanSupplier object) {
        EnumSetting enumSetting = object2;
        Object object2 = object;
        object = enumSetting;
        return (EnumSetting)super.setVisibility((BooleanSupplier)object2);
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        EnumSetting enumSetting = iFeature;
        IFeature iFeature = iHideable;
        IHideable iHideable2 = iHideable = enumSetting;
        return new EnumSetting$1((EnumSetting)iHideable2, (AbstractCommand)iFeature, (EnumSetting)iHideable2);
    }

    public void increment() {
        long l = b ^ 0x3F89AC22AC63L;
        Enum[] enumArray = enumArray2;
        Enum[] enumArray2 = (Enum[])((Enum)enumArray.getValue()).getClass().getEnumConstants();
        int n = ((Enum)enumArray.getValue()).ordinal() + (3 & 5);
        try {
            if (n > enumArray2.length - (5 >> 2)) {
                enumArray.setValue(enumArray2[3 >> 2]);
                return;
            }
        }
        catch (class_151 class_1512) {
            throw EnumSetting.a(class_1512);
        }
        enumArray.setValue(enumArray2[n]);
    }

    @Override
    public T parseValue(String string, boolean bl) {
        int n;
        long l = b ^ 0x72DB81F7A6CCL;
        EnumSetting enumSetting = object2;
        Enum[] enumArray = (Enum[])((Enum)enumSetting.getValue()).getClass().getEnumConstants();
        int n2 = enumArray.length;
        boolean bl2 = BooleanSetting.i();
        int n3 = n = 2 & 5;
        while (n3 < n2) {
            block15: {
                Object object;
                block16: {
                    boolean bl3;
                    block13: {
                        Object object2 = enumArray[n];
                        String string2 = ((Enum)object2).name();
                        try {
                            block14: {
                                try {
                                    try {
                                        try {
                                            bl3 = string2.equalsIgnoreCase(string);
                                            if (!bl2) break block13;
                                            if (!bl3) {
                                            }
                                            break block14;
                                        }
                                        catch (class_151 class_1512) {
                                            throw EnumSetting.a(class_1512);
                                        }
                                        n3 = StringUtils.toTitleCase(string2).equalsIgnoreCase(string) ? 1 : 0;
                                        if (!bl2) continue;
                                    }
                                    catch (class_151 class_1513) {
                                        throw EnumSetting.a(class_1513);
                                    }
                                    if (n3 == 0) break block15;
                                }
                                catch (class_151 class_1514) {
                                    throw EnumSetting.a(class_1514);
                                }
                            }
                            object = object2;
                            if (!bl2) break block16;
                        }
                        catch (class_151 class_1515) {
                            throw EnumSetting.a(class_1515);
                        }
                        object2 = object;
                        bl3 = bl;
                    }
                    try {
                        if (bl3) {
                            enumSetting.setValue(object2);
                        }
                    }
                    catch (class_151 class_1516) {
                        throw EnumSetting.a(class_1516);
                    }
                    object = object2;
                }
                return (T)object;
            }
            n3 = ++n;
        }
        return null;
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        long l;
        block13: {
            Object object2;
            block11: {
                l = b ^ 0x77D5BAB0765AL;
                CallSite callSite = EnumSetting.b("\u00ca", (long)2387401076445899191L, (long)l);
                EnumSetting enumSetting = enumSetting2;
                EnumSetting enumSetting2 = object;
                object = enumSetting;
                try {
                    block12: {
                        try {
                            try {
                                try {
                                    object2 = EnumSetting.b("\u00ee", (Object)enumSetting2, (long)2390911101935032179L, (long)l);
                                    if (callSite != false) break block11;
                                    if (object2 == false) break block12;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)EnumSetting.b("\u00ca", (Object)class_1512, (long)2387793975581382764L, (long)l);
                                }
                                object2 = EnumSetting.b("\u00ee", (Object)EnumSetting.b("\u00ee", (Object)enumSetting2, (long)2390942639649872639L, (long)l), (long)2391082871843928865L, (long)l);
                                if (callSite != false) break block11;
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)EnumSetting.b("\u00ca", (Object)class_1513, (long)2387793975581382764L, (long)l);
                            }
                            if (object2 != false) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw (Throwable)EnumSetting.b("\u00ca", (Object)class_1514, (long)2387793975581382764L, (long)l);
                        }
                    }
                    object2 = false;
                }
                catch (class_151 class_1515) {
                    throw (Throwable)EnumSetting.b("\u00ca", (Object)class_1515, (long)2387793975581382764L, (long)l);
                }
            }
            return (boolean)object2;
        }
        try {
            if (EnumSetting.b("\u00ee", (Object)object, (Object)EnumSetting.b("\u00ee", (Object)enumSetting2, (long)2390455249466817985L, (long)l), (boolean)((3 >> 1)) != 0, (long)2387955260195943379L, (long)l) != null) {
                return (4 ^ 5) != 0;
            }
        }
        catch (class_151 class_1516) {
            throw (Throwable)EnumSetting.b("\u00ca", (Object)class_1516, (long)2387793975581382764L, (long)l);
        }
        return false;
    }

    public static void method13(Setting[] settingArray) {
        G = settingArray;
    }

    public static Setting[] field476() {
        return G;
    }

    static {
        b = RusherhackImpl47.a(-5712984464616262889L, 5235802568788802654L, MethodHandles.lookup().lookupClass()).a(139300797632349L);
        long l = b ^ 0x33CD224EC82CL;
        c = new Object[43];
        h = new String[43];
        EnumSetting.a();
        if (EnumSetting.field476() == null) {
            EnumSetting.b("\u00ca", (Object)new Setting[5], (long)-6964600347951303428L, (long)l);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 4;
            case 2 -> 25;
            case 3 -> 61;
            case 4 -> 42;
            case 5 -> 35;
            case 6 -> 50;
            case 7 -> 44;
            case 8 -> 9;
            case 9 -> 54;
            case 10 -> 60;
            case 11 -> 62;
            case 12 -> 1;
            case 13 -> 6;
            case 14 -> 22;
            case 15 -> 29;
            case 16 -> 11;
            case 17 -> 53;
            case 18 -> 57;
            case 19 -> 37;
            case 20 -> 7;
            case 21 -> 2;
            case 22 -> 10;
            case 23 -> 40;
            case 24 -> 52;
            case 25 -> 45;
            case 26 -> 38;
            case 27 -> 55;
            case 28 -> 8;
            case 29 -> 24;
            case 30 -> 20;
            case 31 -> 0;
            case 32 -> 58;
            case 33 -> 41;
            case 34 -> 14;
            case 35 -> 28;
            case 36 -> 5;
            case 37 -> 47;
            case 38 -> 51;
            case 39 -> 49;
            case 40 -> 31;
            case 41 -> 39;
            case 42 -> 33;
            case 43 -> 19;
            case 44 -> 12;
            case 45 -> 63;
            case 46 -> 23;
            case 47 -> 27;
            case 48 -> 48;
            case 49 -> 46;
            case 50 -> 26;
            case 51 -> 43;
            case 52 -> 3;
            case 53 -> 30;
            case 54 -> 13;
            case 55 -> 16;
            case 56 -> 56;
            case 57 -> 34;
            case 58 -> 21;
            case 59 -> 18;
            case 60 -> 36;
            case 61 -> 32;
            case 62 -> 59;
            default -> 15;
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
        EnumSetting.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "$\u0005\u0013;\u007f\u00078\u001f\u0011ge\u0013(\u001cZvb\u0000.Y\u0007py\u0006\"\u0019\u0013;^\u0017?\u0003\u001d{j";
        objectArray[1] = "Qbo\u0016\u001e#Zm~Y\u007f-Qfz\u0003";
        objectArray[2] = "Z}=?Y\tFg?cC\u001dVdtrD\u000eP!/eB\u0010F!\teY\u0015[h\u000feB\u0010F";
        objectArray[3] = "0U5o{x;Z$ \u0006`(]-i";
        objectArray[4] = "V6\"t[y]93;0{I:";
        objectArray[5] = Void.TYPE;
        EnumSetting.h[5] = "java/lang/Void";
        objectArray[6] = "ZdQ8`>Qk@w\r>QvT";
        objectArray[7] = "a<I(\u0014\\\u0014\u001cB'\u0005\u0013u\u0012I,\u0001I\u0001";
        objectArray[8] = Boolean.TYPE;
        EnumSetting.h[8] = "java/lang/Boolean";
        objectArray[9] = ".x\b1D/2b\nm^;\"aA|Y($$\u001czB.(d\b1t5.f\n~X\t$~\u001bvX=";
        objectArray[10] = "=4o\u001f@\u0005!.mCZ\u00111-&R]\u00027h{TF\u0004;(o\u001fw\u001e'+[TF\u0004;(o";
        objectArray[11] = "1\"m$(p1\"zx$\u007f+izf$j,\u0018(?t";
        objectArray[12] = ",6;V7,\u0005\u000f'L5p\u001f\u001b7O~a\u0018\b1\n#g\u0003\u000e=J7,$\u001f P9l\u0010A";
        objectArray[13] = "Hbz90Ka[f#2\u0017{Ov y\u0006|\\pe$\u0000gZ|%0K@Ka?>\u000bt\u0015";
        objectArray[14] = "\u0015\u001b\u000fx\u001cU\u001e\u0014\u001e7`L\u0011\u0014\u0018{^\\";
        objectArray[15] = "@\u0014DI<o^\u001c^\u0006toD\u0016FA}t\u00046]FaoG\u0010@";
        objectArray[16] = Integer.TYPE;
        EnumSetting.h[16] = "java/lang/Integer";
        objectArray[17] = "% 2[\u0015Y;((\u0014]Y!\"0STBa\u0003+UWI./\u0017OK\\#(!H";
        objectArray[18] = "\r \n8}x\u0001(\u000bs4p\u001d \t8Pd\u0001!\"z\u007fz\u000b!\u0013";
        objectArray[19] = "Q\u0015;*\\R]\u001d:a\u0015ZA\u00158*qN]\u0014\u0006vRP[\u000e?r^";
        objectArray[20] = "8's+\u001b\bx).2|\u0006a\\~+\u001a\u000ej\u0017w,M\\cvaz\u001a\f\u0007(./\u0015\u0006nh r\fa";
        objectArray[21] = "wF\u0000B\u0005\u001f7H][b\r%\n6K\u0005\u000b,\u001a6F\u0018\u0017!\u0012\fY\u000fvvI\u001d\u0016\u0004\r5\u0004\u001cRbIx\u001b\u0004L\u000b\tvF\u001d+";
        objectArray[22] = "\u001c-jov.\u0017<,h\u0016*\u001a0^/M9\r-q;\u0016\u007f\u0019.*+v4L\"/T";
        objectArray[23] = "F(\u001fX&&\u00161\u001b>g4\u0005\u0010\tZa4yw\t\u000e&b\u0006t\rLfYB)\u0000L{9\u0007.\u001a\u0005\u001c";
        objectArray[24] = "%X g[\u000euA$\u0001\u000e\u001cf`6e\u001c\u001c\u001a\u000761[Je\u00042s\u001bq";
        objectArray[25] = "eMJ\u0013GQ9\u0014\u0018\b?\u000e4S<\u0016B\u0004\u0012H\u0017\u000bC\b?S\np\u0002\u0000&\u0014O\u0001\u0002\n;Pq";
        objectArray[26] = "\u0007y\u0014\u0014t\u001eL,\u0018\u0011\u000b\u0013Dj\u001fMp?Rq\u0011Sf5Tl\u001b)1\u0010_*\tIzES/v\u00174\u000e\u0000q\rTy\u000fD\u0017";
        objectArray[27] = "}3\u000e5L\"==S,+\u041aB2\u0006?L\"zb\ba\u0016K";
        objectArray[28] = "~C\u000f/(MuRI(HGn`\ts.~oC\u0017u4GkOr*wV(D\ti:Wl\"";
        objectArray[29] = "80]j\u0007-3!\u001bmg)>-i*%=47x+\u0006#2-A/\nF?1F8\u000e82k\\)g";
        objectArray[30] = "\u0015\u0011`;_\u001dU\u001f=\"8\u011c*\u0010h1_\u001d\u0012@fo\u0005t\u0011Fm _\u0014TAwi8";
        objectArray[31] = "(\u007fqQq\u0012%%k@\u0018\r?DkBy\n+\u001f)\u0007hQ\"djJi\u0015D";
        objectArray[32] = "\u0014+=\u0000\u0012xV#e\u0002|%*\u007fb\fA\"Q</\r\u0005D";
        objectArray[33] = "\u00002\u0000\u001d\u0001(@<]\u0004f:R~3\u0015\u001d Uc\t\u0015\u001a0?i\u0002\u0019Y=]9U\u000e\u0019A\u00002\u0000\u001d\u0001(@<]\u0004f";
        objectArray[34] = "TT=2I\u007f\u000e\\e9x\u007f\no=/\u001cn&Z'>x9\u0003Qa,\u0018rV]dSBm\u000f\u000e#3\t8\u0003\u000b\\";
        objectArray[35] = "\u0016.`\u001f\tHT&8\u001dg\u02c8(z?\u0013Z\u0012S9r\u0012\u001et";
        objectArray[36] = "v\tnM4\u00066\u00073TS\b/rcM5\u0000$9jN9W5CyZk\u0010I\u00063I:\b F=\u0014#o";
        objectArray[37] = "\u0001JR\u0004\u0007f\u0007@\u001e\tezR_Oh_rY\u0007]\b\u0014'U\u0002\"";
        objectArray[38] = "Lzv\"_\u0001\ft+;8\u0013\u001e6W&C\u0003\t+c7Y\u000f\u0015J!%ZU\f*jpVPsu+&Q\u000f\u001a5%{Hh";
        objectArray[39] = "\u000bmnM_\u001cKc3T8\u000eY!CET\u0019Y;\u0003\u001a\u0007\u0005\t;xYJ\u0004M]<\u0014U\u001cS4|\u001a\b\u00054";
        objectArray[40] = "oPkx\u000eU/^6aiUPP>\u007f\r\u0003<\u0007dn\u0003<`XhuVP7\u0002y{i";
        objectArray[41] = ")\u0015\u0001T/\r/\u001fMYM\u0010i\t\u0010^$\u0013\u0013\u000fO^p\tz\u001eM\u0007!w";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "%p\rz\u001b(e~Pc|9s:\u001b~\"(~=\r\u0013F/x}\u001fs\rztx`-C1'&\u001bn\u000e0c@Zc\f-x:\\i@ \u001a";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EnumSetting.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                EnumSetting.c[n] = clazz = Class.forName(h[n]);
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
        Field field = EnumSetting.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EnumSetting.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = EnumSetting.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = EnumSetting.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EnumSetting.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EnumSetting.a(clazz3, string2, clazz2)) != null) {
                    EnumSetting.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EnumSetting.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EnumSetting.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EnumSetting.b(130402557879399L, 0L);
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
        Method method = EnumSetting.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EnumSetting.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = EnumSetting.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = EnumSetting.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EnumSetting.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EnumSetting.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        EnumSetting.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EnumSetting.b(130402557879399L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EnumSetting.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EnumSetting.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EnumSetting.b(130402557879399L, 0L);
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
            if (c == '\u00f3' || c == '\u00c6' || c == '\u00f2' || c == '\u00a4') {
                field = EnumSetting.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EnumSetting.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EnumSetting.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/EnumSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EnumSetting.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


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
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class StringSetting
extends Setting<String> {
    private final LinkedHashSet<String> invoke41;
    private boolean string2;
    private static final long b = RusherhackImpl47.a(3830140909450426223L, 415104552321719491L, MethodHandles.lookup().lookupClass()).a(239611837656134L);
    private static final Object[] h = new Object[43];
    private static final String[] i = new String[43];

    public LinkedHashSet<String> getOptions() {
        long l = b ^ 0x7B74CFB35E5EL;
        return this.invoke41;
    }

    @Override
    public JsonElement serializeValue() {
        long l = b ^ 0x49D6FE5E99FL;
        return new JsonPrimitive((String)this.getValue());
    }

    public StringSetting onChange(Runnable object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        return (StringSetting)super.onChange((Runnable)object2);
    }

    @Override
    public void setValue(String string) {
        block11: {
            StringSetting stringSetting;
            block12: {
                block13: {
                    String string2;
                    Object object;
                    int n;
                    boolean bl;
                    block9: {
                        block10: {
                            long l = b ^ 0x54537CC52768L;
                            bl = BooleanSetting.i();
                            stringSetting = this;
                            try {
                                try {
                                    n = stringSetting.invoke41.isEmpty();
                                    if (!bl) break block9;
                                    if (n != 0) break block10;
                                }
                                catch (class_151 class_1512) {
                                    throw StringSetting.a(class_1512);
                                }
                                n = 4 ^ 5;
                                break block9;
                            }
                            catch (class_151 class_1513) {
                                throw StringSetting.a(class_1513);
                            }
                        }
                        n = 0;
                    }
                    int n2 = n;
                    try {
                        if (!bl) break block11;
                        if (n2 != 0) {
                        }
                        break block12;
                    }
                    catch (class_151 class_1514) {
                        throw StringSetting.a(class_1514);
                    }
                    Iterator iterator = stringSetting.invoke41.iterator();
                    block6: while (true) {
                        if (!iterator.hasNext()) break block13;
                        object = iterator.next();
                        do {
                            string2 = (String)object;
                            if (!string2.equalsIgnoreCase(string)) continue block6;
                            object = stringSetting;
                        } while (!bl);
                        break;
                    }
                    super.setValue((String)string2);
                    return;
                }
                return;
            }
            super.setValue(string);
        }
    }

    public StringSetting setDescription(String object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        return (StringSetting)super.setDescription((String)object2);
    }

    public StringSetting(String string, String object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
    }

    public StringSetting setNameVisible(boolean bl) {
        long l = b ^ 0x240F1E7BB191L;
        boolean bl2 = bl;
        StringSetting stringSetting = this;
        stringSetting.string2 = bl2;
        return stringSetting;
    }

    public boolean isNameVisible() {
        long l = b ^ 0x40F2276C391L;
        return this.string2;
    }

    public StringSetting onChange(Consumer<String> object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        return (StringSetting)super.onChange(object2);
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        StringSetting stringSetting;
        Object object2;
        block15: {
            boolean bl;
            block13: {
                boolean bl2;
                block14: {
                    long l = b ^ 0x27DC93AFC7E0L;
                    bl2 = BooleanSetting.field331();
                    StringSetting stringSetting2 = object2;
                    object2 = object;
                    object = stringSetting2;
                    try {
                        try {
                            bl = object2.isJsonPrimitive();
                            if (bl2) break block13;
                            if (!bl) {
                            }
                            break block14;
                        }
                        catch (class_151 class_1512) {
                            throw StringSetting.a(class_1512);
                        }
                        return (3 & 4) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw StringSetting.a(class_1513);
                    }
                }
                try {
                    stringSetting = object2.getAsJsonPrimitive();
                    if (bl2) break block15;
                    bl = stringSetting.isString();
                }
                catch (class_151 class_1514) {
                    throw StringSetting.a(class_1514);
                }
            }
            try {
                if (!bl) {
                    return (3 ^ 3) != 0;
                }
            }
            catch (class_151 class_1515) {
                throw StringSetting.a(class_1515);
            }
            stringSetting = object2;
        }
        object2 = stringSetting.getAsString();
        try {
            if (object2 == null) {
                return (5 >> 3) != 0;
            }
        }
        catch (class_151 class_1516) {
            throw StringSetting.a(class_1516);
        }
        ((StringSetting)object).setValue((String)object2);
        return (3 & 5) != 0;
    }

    @Override
    public String parseValue(String string, boolean bl) {
        int n;
        StringSetting stringSetting;
        block17: {
            block18: {
                block19: {
                    boolean bl2;
                    String string2;
                    int n2;
                    boolean bl3;
                    block15: {
                        block16: {
                            long l = b ^ 0x792AA765AA2BL;
                            bl3 = BooleanSetting.i();
                            stringSetting = this;
                            try {
                                try {
                                    n2 = stringSetting.invoke41.isEmpty();
                                    if (!bl3) break block15;
                                    if (n2 != 0) break block16;
                                }
                                catch (class_151 class_1512) {
                                    throw StringSetting.a(class_1512);
                                }
                                n2 = 5 >> 2;
                                break block15;
                            }
                            catch (class_151 class_1513) {
                                throw StringSetting.a(class_1513);
                            }
                        }
                        n2 = 0;
                    }
                    int n3 = n2;
                    try {
                        n = n3;
                        if (!bl3) break block17;
                        if (n != 0) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1514) {
                        throw StringSetting.a(class_1514);
                    }
                    Iterator iterator = stringSetting.invoke41.iterator();
                    block10: while (true) {
                        if (!iterator.hasNext()) break block19;
                        string2 = (String)iterator.next();
                        bl2 = string2.equalsIgnoreCase(string);
                        do {
                            if (!bl2) continue block10;
                            bl2 = bl;
                        } while (!bl3);
                        break;
                    }
                    try {
                        if (bl2) {
                            super.setValue(string2);
                        }
                    }
                    catch (class_151 class_1515) {
                        throw StringSetting.a(class_1515);
                    }
                    return string2;
                }
                return null;
            }
            n = bl ? 1 : 0;
        }
        try {
            if (n != 0) {
                super.setValue(string);
            }
        }
        catch (class_151 class_1516) {
            throw StringSetting.a(class_1516);
        }
        return string;
    }

    public void addOptions(String ... stringArray) {
        long l = b ^ 0x4351D58E4D2DL;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.invoke41.addAll((Collection)((Object)StringSetting.b("c", (Object)stringArray3, (long)-6058199237971333760L, (long)l)));
    }

    public StringSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        StringSetting stringSetting = this;
        return (StringSetting)super.setHidden(bl2);
    }

    public StringSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        StringSetting stringSetting = this;
        return (StringSetting)super.setShouldSerialize(bl2);
    }

    public StringSetting(String string, String string2, String object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
    }

    @Override
    public String getDisplayValue() {
        long l = b ^ 0x246D54ACBA2AL;
        return (String)this.getValue();
    }

    public StringSetting(String string, String string2, String string3, String ... stringArray) {
        super(string, string2, string3);
        long l = b ^ 0x144335A4E69BL;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        String[] stringArray4 = stringArray;
        stringArray.invoke41 = new LinkedHashSet();
        stringArray.string2 = 3 >> 1;
        stringArray.invoke41.addAll((Collection)((Object)StringSetting.b("c", (Object)stringArray3, (long)25514128299230774L, (long)l)));
    }

    public StringSetting setVisibility(BooleanSupplier object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        return (StringSetting)super.setVisibility((BooleanSupplier)object2);
    }

    static {
        StringSetting.a();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 49;
            case 1 -> 60;
            case 2 -> 44;
            case 3 -> 41;
            case 4 -> 28;
            case 5 -> 23;
            case 6 -> 55;
            case 7 -> 7;
            case 8 -> 20;
            case 9 -> 24;
            case 10 -> 30;
            case 11 -> 9;
            case 12 -> 47;
            case 13 -> 59;
            case 14 -> 26;
            case 15 -> 50;
            case 16 -> 38;
            case 17 -> 6;
            case 18 -> 61;
            case 19 -> 17;
            case 20 -> 25;
            case 21 -> 58;
            case 22 -> 43;
            case 23 -> 29;
            case 24 -> 56;
            case 25 -> 39;
            case 26 -> 12;
            case 27 -> 40;
            case 28 -> 37;
            case 29 -> 3;
            case 30 -> 2;
            case 31 -> 1;
            case 32 -> 52;
            case 33 -> 22;
            case 34 -> 53;
            case 35 -> 0;
            case 36 -> 13;
            case 37 -> 10;
            case 38 -> 18;
            case 39 -> 34;
            case 40 -> 5;
            case 41 -> 45;
            case 42 -> 63;
            case 43 -> 32;
            case 44 -> 35;
            case 45 -> 48;
            case 46 -> 14;
            case 47 -> 31;
            case 48 -> 21;
            case 49 -> 54;
            case 50 -> 11;
            case 51 -> 51;
            case 52 -> 46;
            case 53 -> 42;
            case 54 -> 16;
            case 55 -> 36;
            case 56 -> 8;
            case 57 -> 62;
            case 58 -> 4;
            case 59 -> 19;
            case 60 -> 33;
            case 61 -> 15;
            case 62 -> 57;
            default -> 27;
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
        StringSetting.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "A5BAW\t]/@\u001dM\u001dM,\u000b\fJ\u000eKiV\nQ\bG)BAv\b\\.K\bv\u0019Z3L\u0001B";
        objectArray[1] = "\u0013f*eYT\u0018i;*%M\u0017i=f\u001b]";
        objectArray[2] = "9=X%})22Ij\u00001!5@#";
        objectArray[3] = Boolean.TYPE;
        StringSetting.i[3] = "java/lang/Boolean";
        objectArray[4] = "\u0006m[X(\u0007\u0018eA\u0017`\u0007\u0002oYPi\u001cBNBVj\u0017\rb~Lv\u0002\u0000eHK";
        objectArray[5] = "|rE\u000fo+bz_@\r7xxV\n\t?e{`\u000b5";
        objectArray[6] = "X\u000e_\u0012\u0013eF\u0006E]tdW\u001dH\u0007Rb";
        objectArray[7] = "zV\u0001\u0004k(qY\u0010K\n&zR\u0014\u0011";
        objectArray[8] = "yjZQ{ZepX\raNus\u0013\u001cf]s6N\u001a}[\u007fvZQK@ytX\u001eg|slI\u0016gH";
        objectArray[9] = "q\u0000\bx\u0010\u0016q\u0000\u001f$\u001c\u0019kK\u001f:\u001c\fl:McL";
        objectArray[10] = "-\u0014K\u000b1r1\u000eIW+f!\r\u0002F,u'H_@7s+\bK\u000b\u0010b6\u0012EK$";
        objectArray[11] = "\u0001[jkq\u0018\u001fSp$9\u0018\u0005Yhc0\u0003Eysd,\u0018\u0006_n";
        objectArray[12] = "_HXz\u0018DA@B5u^YEKxBXZG";
        objectArray[13] = "`:L}[U~2V29Iy/";
        objectArray[14] = "U\u000eu]\r, .~R\u001ccA uY\u001895";
        objectArray[15] = Void.TYPE;
        StringSetting.i[15] = "java/lang/Void";
        objectArray[16] = "X\r1\u0007wDT\u00050L>LH\r2\u0007ZXT\f\u0019EuF^\f(";
        objectArray[17] = "\u0010065R\"\u001c87~\u001b*\u0000055\u007f>\u001c1\u000bi\\ \u001a+2mP";
        objectArray[18] = "U&nhyW\u00142m\u0007nF\u0014\u0004q`hO\u0004\u0004|}tB\f>cj\u0015\u0011\f$t\u007f.A\u0018$`\u0007(R\u00170}{iF\u0014_";
        objectArray[19] = "1\u0006\u0012>)\u00128\u0005Q<G\u00056\u0016&.\u001c\u0016!\u000b\t:GPc\u0015\fe'\t9\u000b\u0015U";
        objectArray[20] = "QwM\u0004r$\u0010cNk\u00bcXVjI\u000efc\u0006~I\u001a";
        objectArray[21] = "\u0000\u0000H#\u001apG\u000fU~e(G\u000bPq\u0019.Af\u0016`\b,K\u0002\u0012~\u0007/;";
        objectArray[22] = "?My5#8qL|%\u001cimQK=x{m-(hwz=Sh.dy\u0000";
        objectArray[23] = "|\u0013g\u0015\u0005h=\u0007dz\u0012y=&u\u0001\u0002n \u0012d\u001b\u000erAP \u0005\n$!\tz\u001b\u0013\u0014|\u0013g\u0015\u0005h=\u0007dz";
        objectArray[24] = "\u0001S\u00143/\u0003X\t\n*\u001f\u000eB\u0016\u00024d\"T\r\f*r(R\u0010\u0006P%[D\b[0|\u0001Z\u0011kj{\u0018^\u0013P:o\u0018Jk";
        objectArray[25] = "HQtA58LO{BE:\u0019Ye$x`\u001fU$Z8&\fV\u0019";
        objectArray[26] = "\u000e-JF37\u0007.\tD].\u001f\u0003LJ;\u0017\u001e RL!.\u001a,7\u001794\u00019\fG-4\u0015A";
        objectArray[27] = "X:T)a]Q9\u0017+\u000fJ_*`9M^U0q8n@S*H<b%Y<\u0010#uYUg\u0017+\u000f";
        objectArray[28] = "|6rk`Fpmuc\u001a[l\u00077p{\\x\\qna_og!zaK\u0017";
        objectArray[29] = "S\u001b<3Gh\u0012\u000f?\\Py\u0012<\"'J~\u000f\u0006\" Z\u0014U\t\" [y\u0002\u001cx<+)\u0017\u001d,0Wh\u0003\u001eC";
        objectArray[30] = "(f\u0018\u0018\u001bfir\u001bw\fwiA\u000e\u0013\nw\u0015%_\b\u0014*u|\u0005\u0016\r\u001a|y\u000b\fK`v\"\u001b\rw";
        objectArray[31] = "#2I[&Cg.\\UD\u02c0\u001ezWR!\u0004%*CR5|";
        objectArray[32] = "\u001e\u0013%.4n\u001a\r*-DjK\u0010\u000e&4v\"Q,0!r\u0019\u0001805\n";
        objectArray[33] = "zN4\"!i;Z7M*s\fW\"+\"xG\b;-#d9J:.=\u0015zN4\"!i;Z7M";
        objectArray[34] = "!%\u0011;\u00103jr\u0001/a.~C[#\\,s)\u0007fZw\u0010r\f$\u00058j9[4\u0011I";
        objectArray[35] = "\n|rwM\bKhq\u0018Ht\t|l)XM^8a#!JNd<a\u0018\u001d\ni6\u0018";
        objectArray[36] = "\u000b8ad5\\J,b\u000b!IL:sU0DK,\u001e1a_Uq~h;ALA$o\"ENzt{\"Q6{&t:\u0010V\"|j# ";
        objectArray[37] = "\u001b\u0017r[$uZ\u0003q4\u0253\t\u001d\bo\u000f70Z\u0007rR";
        objectArray[38] = "K4P4Q+\f;Mi.{\u001c>{kJ\u0012@(BnTx\fc\tm.(\u0014)Ww\u0015x\u0000)C\u000f";
        objectArray[39] = "9<\u0002!<U} \u0017/^\u000b\u0004t\u001c(;\u0012?$\b(/j";
        objectArray[40] = "9\u0019jT96x\ri;2,O\u0000|]:'\u0004Y%\u0003/vu_dE%J9\u0019jT96x\ri;";
        objectArray[41] = "R6\rn\n\u0017\u00159\u00103uO\u0012\u001d\n-\t_ij\u000b.\u0010VR:\u001f.\u0004.";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "9U^\u001cw-xA]s`<xl@\u001fw<b,\u001b\u0017`4|\u0017K\u0003` \u0004\u0011X\ft=xPL\u000f\u001b";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = StringSetting.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                StringSetting.h[n] = clazz = Class.forName(i[n]);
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
        Field field = StringSetting.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = StringSetting.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = StringSetting.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = StringSetting.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringSetting.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringSetting.a(clazz3, string2, clazz2)) != null) {
                    StringSetting.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringSetting.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringSetting.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringSetting.b(520088075463380L, 0L);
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
        Method method = StringSetting.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = StringSetting.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = StringSetting.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = StringSetting.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringSetting.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringSetting.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringSetting.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringSetting.b(520088075463380L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringSetting.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringSetting.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringSetting.b(520088075463380L, 0L);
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
            if (c == '\u00c8' || c == '\u00e2' || c == 'L' || c == 'Z') {
                field = StringSetting.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = StringSetting.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = StringSetting.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/StringSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(StringSetting.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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


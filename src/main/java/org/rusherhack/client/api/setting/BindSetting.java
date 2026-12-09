/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 */
package org.rusherhack.client.api.setting;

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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class BindSetting
extends Setting<IKey> {
    private static final long a = RusherhackImpl47.a(-317824570539476563L, -5835167753107604370L, MethodHandles.lookup().lookupClass()).a(187614382404198L);
    private static final Object[] c = new Object[35];
    private static final String[] h = new String[35];

    public BindSetting onChange(Consumer<IKey> object) {
        BindSetting bindSetting = object2;
        Object object2 = object;
        object = bindSetting;
        return (BindSetting)super.onChange(object2);
    }

    public BindSetting onChange(Runnable object) {
        BindSetting bindSetting = object2;
        Object object2 = object;
        object = bindSetting;
        return (BindSetting)super.onChange((Runnable)object2);
    }

    public BindSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        BindSetting bindSetting = this;
        return (BindSetting)super.setShouldSerialize(bl2);
    }

    public BindSetting(String string, String string2, IKey setting) {
        BindSetting bindSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = bindSetting;
        setting(string, string2, setting2);
    }

    public BindSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        BindSetting bindSetting = this;
        return (BindSetting)super.setHidden(bl2);
    }

    public BindSetting setDescription(String object) {
        BindSetting bindSetting = object2;
        Object object2 = object;
        object = bindSetting;
        return (BindSetting)super.setDescription((String)object2);
    }

    public BindSetting(String string, IKey setting) {
        BindSetting bindSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = bindSetting;
        setting(string, setting2);
    }

    @Override
    public JsonElement serializeValue() {
        long l = a ^ 0x44EA9BEF1AC0L;
        return new JsonPrimitive(((IKey)this.getValue()).getLabel((3 & 5) != 0));
    }

    public BindSetting setVisibility(BooleanSupplier object) {
        BindSetting bindSetting = object2;
        Object object2 = object;
        object = bindSetting;
        return (BindSetting)super.setVisibility((BooleanSupplier)object2);
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        int n;
        block11: {
            block12: {
                boolean bl;
                block9: {
                    long l = a ^ 0x67AB67A534BFL;
                    String string = ColorSetting.invoke66();
                    BindSetting bindSetting = bindSetting2;
                    BindSetting bindSetting2 = object;
                    object = bindSetting;
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl = bindSetting2.isJsonPrimitive();
                                        if (string == null) break block9;
                                        if (bl) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw BindSetting.a(class_1512);
                                    }
                                    n = bindSetting2.getAsJsonPrimitive().isString();
                                    if (string == null) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw BindSetting.a(class_1513);
                                }
                                if (n != 0) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw BindSetting.a(class_1514);
                            }
                        }
                        bl = false;
                    }
                    catch (class_151 class_1515) {
                        throw BindSetting.a(class_1515);
                    }
                }
                return bl;
            }
            ((Setting)object).setValue(RusherHackAPI.getBindManager().parseKey(bindSetting2.getAsJsonPrimitive().getAsString()));
            n = 4 ^ 5;
        }
        return n != 0;
    }

    @Override
    public IKey parseValue(String object, boolean bl) {
        long l = a ^ 0x311484E38B1CL;
        BindSetting bindSetting = object2;
        Object object2 = object;
        object = bindSetting;
        object2 = RusherHackAPI.getBindManager().parseKey((String)object2);
        try {
            if (bl) {
                ((Setting)object).setValue(object2);
            }
        }
        catch (class_151 class_1512) {
            throw BindSetting.a(class_1512);
        }
        return object2;
    }

    @Override
    public String getDisplayValue() {
        long l = a ^ 0x641AA0A64975L;
        return ((IKey)this.getValue()).getDisplayLabel();
    }

    static {
        BindSetting.a();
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
            case 0 -> 59;
            case 1 -> 43;
            case 2 -> 35;
            case 3 -> 30;
            case 4 -> 50;
            case 5 -> 23;
            case 6 -> 15;
            case 7 -> 58;
            case 8 -> 7;
            case 9 -> 42;
            case 10 -> 54;
            case 11 -> 10;
            case 12 -> 3;
            case 13 -> 39;
            case 14 -> 8;
            case 15 -> 21;
            case 16 -> 29;
            case 17 -> 37;
            case 18 -> 48;
            case 19 -> 4;
            case 20 -> 38;
            case 21 -> 16;
            case 22 -> 49;
            case 23 -> 46;
            case 24 -> 25;
            case 25 -> 14;
            case 26 -> 28;
            case 27 -> 9;
            case 28 -> 18;
            case 29 -> 1;
            case 30 -> 52;
            case 31 -> 44;
            case 32 -> 0;
            case 33 -> 53;
            case 34 -> 60;
            case 35 -> 24;
            case 36 -> 41;
            case 37 -> 19;
            case 38 -> 11;
            case 39 -> 26;
            case 40 -> 2;
            case 41 -> 40;
            case 42 -> 32;
            case 43 -> 63;
            case 44 -> 47;
            case 45 -> 20;
            case 46 -> 34;
            case 47 -> 61;
            case 48 -> 36;
            case 49 -> 5;
            case 50 -> 12;
            case 51 -> 33;
            case 52 -> 45;
            case 53 -> 57;
            case 54 -> 17;
            case 55 -> 27;
            case 56 -> 62;
            case 57 -> 13;
            case 58 -> 51;
            case 59 -> 6;
            case 60 -> 55;
            case 61 -> 22;
            case 62 -> 31;
            default -> 56;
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
        BindSetting.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "\u0012\br~aH\u000e\u0012p\"{\\\u001e\u0011;3\u007fT\u0018\u0014a~rM\u0014Tf5gI\u0014\u0014r~QT\u0013\u001eF5gI\u0014\u0014r";
        objectArray[1] = "u:\u000b\u001f)W~5\u001aPTOm2\u0013\u0019";
        objectArray[2] = Boolean.TYPE;
        BindSetting.h[2] = "java/lang/Boolean";
        objectArray[3] = ".^Y~nA2D[\"tU\"G\u00103sF$\u0002\\9rPoG[)2}\nIG";
        objectArray[4] = "3\u0005u]w^/\u001fw\u0001mJ?\u001c<\u0010jY9Ya\u0016q_5\u0019u]VN(\u0003{\u001db";
        objectArray[5] = "EL!W\nrNC0\u0018k|EH4B";
        objectArray[6] = "\u0006\u0019yvNY\u001a\u0003{*TM\n\u00000;PE\f\u0005jv]\\\u0000EL-OD\f\u0019V9_G(;W";
        objectArray[7] = "Z/\\<&wF5^`<cV6\u0015q8kP3O<5r\\sY{:f\u001b\u0014y{:fx<Us3gG";
        objectArray[8] = "{oX\u0017\\\u0016guZKF\u0002wv\u0011ZB\nqsK\u0017O\u0013}3L\\Z\u0017}sX\u0017m\fxrMjK\u0017`tQ^";
        objectArray[9] = Void.TYPE;
        BindSetting.h[9] = "java/lang/Void";
        objectArray[10] = "%\u0001\f^\u001bT)\t\r\u0015R\\5\u0001\u000f^6H)\u0000$\u001c\u0019V#\u0000\u0015";
        objectArray[11] = "3@?>E\u001a?H>u\f\u0012#@<>h\u0006?A\u0002bK\u00189[;fG";
        objectArray[12] = "{\u0017\u0007\u001b\u00053{\u0017\u0010G\t<a\\\u0010Y\t)f-B\u0000Y";
        objectArray[13] = "\u001ec/L%9\u0000k5\u0003m9\u001aa-Dd\"ZA6Cx9\u0019g+";
        objectArray[14] = "`\\e0NJkSt\u007f2SdSr3\fC";
        objectArray[15] = "$8~C\u0018\u0012:0d\fP\u0012 :|KY\t`\u001bgMZ\u0002/7[WF\u0017\"0mP";
        objectArray[16] = "gYTO\u001e}iFH&Yey\\IxHh~J$\u001f\u001fh<HF^\u001d||'\u001d@BpqH^\u001f]2\u0003\u001d\u001aY\u001d0eGVM^\f";
        objectArray[17] = "JHVfp9OENjM'\u001bRuy+$3GYq\"%\f.\u0002s-$O\u0015T\"s'v";
        objectArray[18] = "iPK(W#=\b\u001c&1\u02dfT\u000f\u001e'\u000e\"6N\u001c3NM";
        objectArray[19] = "\u0017HH\\v)\u0019WT5.>8VQS&5s\u0007Z\f2'\u0016VYR4X\u0017HH\\v)\u0019WT5";
        objectArray[20] = "\bJ%:\u0017oZXq'l}^_F\"\b{^##0\u0016z\u000bG!:\u0000a3\u001drp\u0010?XSe*\u0006\u0006";
        objectArray[21] = "Ht#k\u007f\u0014\u001afwv\u0004\u0012\u001ea@s`\u0000\u001e\u001d%a~\u0001Ky'kh\u001as";
        objectArray[22] = "k\u001d\u0000]qH-@UW\nG/a\u0011Ql~.B\u000fWvG*Nj\u000flE(Q\u0005L3Zj#";
        objectArray[23] = "t\\\u0012\u00070n2\u0001G\rKo&\u001e1\u0017\t{,\u0004 \u0016*e*\u001e\u0019\u0012&\u0000t\u001fE\u00050ow\u0013\u0018\u0011K";
        objectArray[24] = "\b\f]Qh?\u000b\u0000\u0000E\u00131L*\u001cBr6XqY^p,E\u001e\u001a\u0001on7";
        objectArray[25] = "teMr{\u001a\"4\u0013qBY tVs\u0001L8\u000e\u0014 &\u001e&lU\"2^I4\u0013a~\u001d/n_u=!";
        objectArray[26] = "F;\u001bX\u0014lH$\u00071Pp^\u0005\n]GpDERWHaP*\u0011\bW#\"!\u0015AB\"S/\n]+";
        objectArray[27] = "I\n\u0017$]\u0007\u0013F\u0003ga\u000e\u001eH,q\u000b\f\u00174Q~\u0002\u001d\u0001[\u0012!\u001d_s\rV|^\u000e\u0011LTh\u001ea";
        objectArray[28] = "A+YS1\"O4E:u>Y\u000bHAo9D1HF\u007fSL6\u0016\u0002rj\u0019hT\u0002\u000e7[%@\u0005\u007f9D9)";
        objectArray[29] = "\\S,<c\u0010__q(\u0018\u0010\u000eRX.C\u0003\u0019Ow:\u0018F]J.:z\u0007_^nU";
        objectArray[30] = "\u001a\r\u001bm'\u0002\u0014\u0012\u0007\u0004c\u001e\u0002?\u0006\u007fs\t\u001f\u000b\u0017e\u007f\u0015~JU`'\u001c\u001c\u000bWtgs\u001a\r\u001bm'\u0002\u0014\u0012\u0007\u0004";
        objectArray[31] = "d\u00154d\u0018\u000fj\n(\r@\u0018K\u000b-kH\u0013\u0000\u0002{<K\u0005y\u000b9t[~d\u00154d\u0018\u000fj\n(\r";
        objectArray[32] = "C$8\u0007\u0002*M;$nF6[\u0001(\t@?K\u0001%\u0014\\2C;:\u0003=bA94\u001cR!\u001e&vnY%W3w\u001fW:KZ";
        objectArray[33] = "@6\u007fYM\u0004N)c0\u001bu\u00143q\b\u0000NU:\u007f_rE_67BI\u0004V8`0";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "ai':wY;%3yKP6+\u0014g0G?>)B\"U63X?u[d8:~wO$W";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BindSetting.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                BindSetting.c[n] = clazz = Class.forName(h[n]);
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
        Field field = BindSetting.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BindSetting.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = BindSetting.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = BindSetting.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BindSetting.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BindSetting.a(clazz3, string2, clazz2)) != null) {
                    BindSetting.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BindSetting.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BindSetting.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BindSetting.b(385849941895500L, 0L);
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
        Method method = BindSetting.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BindSetting.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = BindSetting.a(l, l2);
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
                clazz3 = BindSetting.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BindSetting.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BindSetting.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        BindSetting.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BindSetting.b(385849941895500L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BindSetting.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BindSetting.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BindSetting.b(385849941895500L, 0L);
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
            if (c == '\u00e0' || c == 'q' || c == '\u00e8' || c == 'D') {
                field = BindSetting.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BindSetting.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BindSetting.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/BindSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BindSetting.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}


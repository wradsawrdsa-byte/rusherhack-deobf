/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ResizeableWindowImpl2;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.PopupWindow$2;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ListItemContent$3
extends ListItemContent {
    private final Waypoint string131;
    public final /* synthetic */ ResizeableWindowImpl2 field454;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;

    @Override
    public String getAsString(ListView$Column object) {
        long l;
        block18: {
            block19: {
                ListView$Column listView$Column;
                Object object2;
                block16: {
                    block17: {
                        boolean bl;
                        block14: {
                            block15: {
                                l = c ^ 0x491A4DE3DC7FL;
                                bl = ResizeableWindowImpl3.invoke15();
                                ListItemContent$3 c_3AD13A = object3;
                                Object object3 = object;
                                object = c_3AD13A;
                                try {
                                    try {
                                        object2 = object3;
                                        listView$Column = ((ListItemContent$3)object).field454.field629;
                                        if (bl) break block14;
                                        if (object2 == listView$Column) {
                                        }
                                        break block15;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ListItemContent$3.b(class_1512);
                                    }
                                    return ((ListItemContent$3)object).string131.getName();
                                }
                                catch (class_151 class_1513) {
                                    throw ListItemContent$3.b(class_1513);
                                }
                            }
                            object2 = object3;
                            listView$Column = ((ListItemContent$3)object).field454.c;
                        }
                        try {
                            try {
                                if (bl) break block16;
                                if (object2 == listView$Column) {
                                }
                                break block17;
                            }
                            catch (class_151 class_1514) {
                                throw ListItemContent$3.b(class_1514);
                            }
                            return ((ListItemContent$3)object).string131.getServer();
                        }
                        catch (class_151 class_1515) {
                            throw ListItemContent$3.b(class_1515);
                        }
                    }
                    object2 = object3;
                    listView$Column = ((ListItemContent$3)object).field454.field268;
                }
                try {
                    try {
                        if (object2 != listView$Column) break block18;
                        if (!((ListItemContent$3)object).string131.isEnabled()) break block19;
                    }
                    catch (class_151 class_1516) {
                        throw ListItemContent$3.b(class_1516);
                    }
                    long unused0 = 0x7FDD7F670BB5CA2FL ^ l;
                    return RusherhackImpl38.U("cqG}JzB");
                }
                catch (class_151 class_1517) {
                    throw ListItemContent$3.b(class_1517);
                }
            }
            long unused1 = 0x47EB5343C7842765L ^ l;
            return "Disabled";
        }
        long unused2 = 0x16ABAD6D03E0A556L ^ l;
        return RusherhackImpl38.U("qSsJ");
    }

    @Override
    @Nullable
    public List<ContextAction> getContextMenu() {
        long l = c ^ 0x314F4E24F1A5L;
        ListItemContent$3 c_3AD13A = arrayList;
        long unused0 = 0x326B32357884F0E8L ^ l;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ContextAction("Edit", () -> {
            long l = c ^ 0xD169BDAA96FL;
            ListItemContent$3 c_3AD13A = this;
            RusherHackAPI.getWindowManager().popupWindow(new PopupWindow$2(c_3AD13A.field454, c_3AD13A.string131));
        }));
        long unused1 = 0x1CBF61959ADC6A16L ^ l;
        arrayList.add(new ContextAction(RusherhackImpl38.U("KIxAsC"), () -> {
            boolean bl;
            Waypoint waypoint;
            block4: {
                block5: {
                    long l = c ^ 0x28BB93FCDA97L;
                    boolean bl2 = ResizeableWindowImpl3.field359();
                    try {
                        try {
                            ListItemContent$3 c_3AD13A = this;
                            waypoint = c_3AD13A.string131;
                            bl = c_3AD13A.string131.isEnabled();
                            if (!bl2) break block4;
                            if (bl) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ListItemContent$3.b(class_1512);
                        }
                        bl = (3 & 5) != 0;
                        break block4;
                    }
                    catch (class_151 class_1513) {
                        throw ListItemContent$3.b(class_1513);
                    }
                }
                bl = false;
            }
            waypoint.setEnabled(bl);
            RusherhackImpl49.field381.invoke37().field382();
        }));
        long unused2 = 0x3387582C137FEECL ^ l;
        arrayList.add(new ContextAction("Delete", () -> {
            long l = c ^ 0x50E76F780E95L;
            RusherhackImpl49.field381.invoke37().removeWaypoint(this.string131);
        }));
        return arrayList;
    }

    public ListItemContent$3(ResizeableWindowImpl2 c_49536B, Window window, Waypoint object) {
        long l = c ^ 0x44F60616F407L;
        ListItemContent$3 c_3AD13A = object2;
        Object object2 = object;
        object = c_3AD13A;
        ((ListItemContent$3)object).field454 = c_49536B;
        ((ListItemContent$3)object).string131 = object2;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2A12;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$3", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            ListItemContent$3.e[n2] = ListItemContent$3.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListItemContent$3.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 29;
            case 2 -> 8;
            case 3 -> 34;
            case 4 -> 5;
            case 5 -> 16;
            case 6 -> 30;
            case 7 -> 56;
            case 8 -> 43;
            case 9 -> 14;
            case 10 -> 42;
            case 11 -> 40;
            case 12 -> 1;
            case 13 -> 25;
            case 14 -> 57;
            case 15 -> 51;
            case 16 -> 0;
            case 17 -> 4;
            case 18 -> 35;
            case 19 -> 41;
            case 20 -> 26;
            case 21 -> 10;
            case 22 -> 12;
            case 23 -> 54;
            case 24 -> 19;
            case 25 -> 60;
            case 26 -> 44;
            case 27 -> 31;
            case 28 -> 17;
            case 29 -> 24;
            case 30 -> 9;
            case 31 -> 39;
            case 32 -> 63;
            case 33 -> 50;
            case 34 -> 23;
            case 35 -> 20;
            case 36 -> 22;
            case 37 -> 7;
            case 38 -> 38;
            case 39 -> 28;
            case 40 -> 37;
            case 41 -> 45;
            case 42 -> 47;
            case 43 -> 36;
            case 44 -> 61;
            case 45 -> 53;
            case 46 -> 33;
            case 47 -> 49;
            case 48 -> 62;
            case 49 -> 21;
            case 50 -> 3;
            case 51 -> 6;
            case 52 -> 52;
            case 53 -> 13;
            case 54 -> 2;
            case 55 -> 46;
            case 56 -> 11;
            case 57 -> 15;
            case 58 -> 58;
            case 59 -> 59;
            case 60 -> 48;
            case 61 -> 18;
            case 62 -> 32;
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
        ListItemContent$3.k[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = j;
        j[0] = "\u007fI\u000f4*!cS\rh05sPFy4=uU\u001c419`WF\u04a7";
        objectArray[1] = "[S\u001c$\"CGI\u001ex8WWJUi<_QO\u000f$9[DMU\u0519";
        objectArray[2] = "OY;=R\u007fSC9aHkC@rpLcEE(=AzI\u0005/jS~EFrZwcNO3dmkNJ;vR";
        objectArray[3] = ">*]4I`\"0_hSt23\u0014yW|46N4Ze8v\\\u007fZa$*_4L|?<Um\u0015B86^uL";
        objectArray[4] = Void.TYPE;
        ListItemContent$3.k[4] = "java/lang/Void";
        objectArray[5] = "Mn$\u001bxlQt&GbxAwmVfpGr7\u001bkiK2\u0011@yqGn\u000bTircL\n";
        objectArray[6] = "^;\u0012M2IB!\u0010\u0011(]R\"[\u0000,UT'\u0001M!LXg\u0006\u001a3HT$[\u0014!EA&\u001c\r4\u0012f(\f\u0013/U_=";
        objectArray[7] = "\b-\u0003\u007fGS\u00147\u0001#]G\u00044J2YO\u00021\u0010\u007fTV\u000eq\u00118\u001bQ\u000e1\u0000>B\b\u00116\u0001&\u001bj\u000e,\u0010\u0007\\C\u0010{'>YS\n1";
        objectArray[8] = "ti\u000b\u001f\u00149\u007ff\u001aPi!la\u0013\u0019";
        objectArray[9] = "l,R\u0007Xvl,E[TyvgEETlq\u0016\u0017\u001c\u0004";
        objectArray[10] = "-\u0016'H791\f%\u0014--!\u000fn\u0005)%'\n4H,!2\bn\u03cf";
        objectArray[11] = "'N\u001b:vK;T\u0019fl_+WRwhW-R\b:eN!\u0012\t`mR;\u0012\u0013vn[+H\u000f:TR)E\u0019fI[;O\u001dsa";
        objectArray[12] = "`L&Q9r|V$\r#flUo\u001c'njP5Q\"j\u007fRo\u03ac";
        objectArray[13] = Boolean.TYPE;
        ListItemContent$3.k[13] = "java/lang/Boolean";
        objectArray[14] = "}\u0011Ta\u0019^a\u000bV=\u0003Jq\b\u001d,\u0007Bw\rGa\u0002Fb\u000f\u001d\u0578";
        objectArray[15] = "~1jBD6b+h\u001e^\"r(#\u000fZ*t-yB\u0469";
        objectArray[16] = "{\f]\u000eoxg\u0016_Rulw\u0015\u0014Cqdq\u0010N\u000e|}}POI3z}\u0010^Oj#b\u0017_W3A}\rNvthc";
        objectArray[17] = "vxKD\n=hpQ\u000bh!om";
        objectArray[18] = ":W@Wu+1XQ\u0018\u0014%:SUB";
        objectArray[19] = "\u000bj@$0tK%Z\u001c\u020bEM&\u0003a-?\f7\u0001l";
        objectArray[20] = "{sIyb~;<SA\u012fOkp\u0003qc*`rW0";
        objectArray[21] = "u\u001aX<2V'\u0019\u001c;U\u0004$\u0000~-/\u0015$\u0006%}/\u0014,\u0002A!7\u0012%|";
        objectArray[22] = ",\u000eL&& w\u0014\u0006 \u001e9*\u001c<)ol?\t]|}m|p\r#~98NZz%7F";
        objectArray[23] = "{\u0019ox\u0003xj\u001c)|l~\u007fC0`\u0001[{W/y\rbn&kx\u0011xu\u001b9{U\u007f\u0012\u001c&n\u0005bvXhs]\u0004";
        objectArray[24] = "Ue3\u0003\u000e\tSxw{Um\u000ea`\u0018P\u0011Jl`\u001c?SMsl\u0014C\u0017@sh{";
        objectArray[25] = "p`\u001f<\u0004\u0004&6\u001e3=$O7X<X\u0007+k@:Qyrp]&C\u001d.h[/=";
        objectArray[26] = "\u001a\\lk)\u0014\u001eL;jD\t%\u001c*d![A@2b(%\u0018[/~:ADC)wD";
        objectArray[27] = "&'_:g\\}!\u0004z\r\u03ca\u0016i\u0005ad\u001f(>\\:ja";
        objectArray[28] = "p$H\fzO\"'\f\u000b\u001d\u001d!>s\u0019x\u001fL\u007fO\u000fx\f(#W\tqr";
        objectArray[29] = "T8MXrjR%\t \u0472\u000eK\u007f\n\u0018!?\u000b0\u0010";
        objectArray[30] = "Ile^v8Jj$\n\u001b\u007f\u0017n'IDf\u0016z=N\u001b=\u001ama[th\u0019\u007f#1!v\u0000\u007f<Ue8\u001d'Z";
        objectArray[31] = "RwMt\u001c\tCr\u000bps\u03bc;r\u0004b\u001a\u0013_6J\u007fBu";
        objectArray[32] = "\u0005\tEJ\u0012\u000eEF_r\u001b?CE\u0006\u000f\u000fE\u0002T\u0004\u0002";
        objectArray[33] = "\u0006v/J\u001cdF95r\u0503U@:l\u000f\u0001/\u0001+n\u0002";
        objectArray[34] = "D.HQm\u0005B9_\u001e\u0015\u0016\u0012.j\u0000s\u0015\u0018-p\bs\u0010\u0010?Oa,\u0003@=X^/\u0005\u0001i5";
        objectArray[35] = "!xSB4\u000689\u001e\u0015O\u03a3HiVQ!\u0010%p\u0017\u001cv";
        objectArray[36] = "Z'z4<m\\:>L\u04ce\t\u00038;0j4Q;\u007f7";
        objectArray[37] = "D:\u0006!P'\u001f<]a:\u010btt\\zSdJ#\u0005!]\u001a";
        objectArray[38] = "k@m8Y\u001ar\u0001 o\"\u0181\u0002Q/nD\u0018~@*(@w";
        objectArray[39] = "dM\u0002\u0011}U6NF\u0016\u001a\u00135W2\u000bs\u0002<F\u0013m+\t8B\u0001S|PcL\u007fWk\u00181M\u001b\u0013%\u0005i+";
        Object[] objectArray2 = objectArray;
        objectArray[40] = ":\f\u0006$\roh\u000fB#j3}'\u001d1\u00006k\u0006{i\u000b2o\u0014E>Riaj";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListItemContent$3.i(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ListItemContent$3.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = ListItemContent$3.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListItemContent$3.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ListItemContent$3.i(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContent$3.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContent$3.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContent$3.e(clazz3, string2, clazz2)) != null) {
                    ListItemContent$3.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContent$3.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContent$3.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContent$3.j(1315008872531318L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListItemContent$3.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListItemContent$3.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ListItemContent$3.i(l, l2);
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
                clazz3 = ListItemContent$3.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContent$3.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContent$3.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContent$3.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContent$3.j(1315008872531318L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContent$3.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContent$3.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContent$3.j(1315008872531318L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f8' || c == 'O' || c == '\u00f1' || c == '\u00d1') {
                field = ListItemContent$3.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListItemContent$3.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListItemContent$3.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContent$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListItemContent$3.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


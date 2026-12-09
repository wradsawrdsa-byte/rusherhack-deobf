/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMaps
 */
package org.rusherhack.core.bind;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class BindManagerBase {
    private final Object2ObjectMap<IBindable, IKey> string125;
    private static int field409;
    private static final long c;
    private static final Object[] m;
    private static final String[] n;

    public void setBind(String string, IKey object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = c ^ 0x564816083FC2L;
                    BindManagerBase bindManagerBase = object3;
                    Object object3 = object;
                    object = bindManagerBase;
                    int n = BindManagerBase.field100();
                    ((BindManagerBase)object).string125.keySet().stream().filter(object2 -> {
                        long l = c ^ 0x199DD0C9335BL;
                        String string = string;
                        string = object2;
                        object2 = string;
                        return string.getBindReference().equalsIgnoreCase((String)object2);
                    }).findFirst().ifPresent(arg_0 -> ((BindManagerBase)object).lambda$setBind$1((IKey)object3, arg_0));
                    int n2 = n;
                    try {
                        try {
                            if (n2 == 0) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw BindManagerBase.b(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw BindManagerBase.b(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    private /* synthetic */ void lambda$setBind$1(IKey iKey, IBindable object) {
        long l = c ^ 0x5DC8ECBB5739L;
        BindManagerBase bindManagerBase = object2;
        Object object2 = object;
        object = bindManagerBase;
        ((BindManagerBase)object).string125.replace(object2, (Object)iKey);
    }

    public void setBind(IBindable iBindable, IKey object) {
        int n;
        block6: {
            Object object2;
            block7: {
                long l = c ^ 0x6EBD931FF3A0L;
                n = BindManagerBase.field100();
                BindManagerBase bindManagerBase = object3;
                Object object3 = object;
                object = bindManagerBase;
                try {
                    object2 = object3;
                    if (n != 0) break block6;
                    if (object2 == null) {
                    }
                    break block7;
                }
                catch (class_151 class_1512) {
                    throw BindManagerBase.b(class_1512);
                }
                object3 = NullKey.INSTANCE;
            }
            object2 = ((BindManagerBase)object).string125.replace((Object)iBindable, object3);
        }
        try {
            if (!Setting.string87()) {
                BindManagerBase.decrypt9(++n);
            }
        }
        catch (class_151 class_1513) {
            throw BindManagerBase.b(class_1513);
        }
    }

    public static String $(String string) {
        long l = c ^ 0x62399BCB0300L;
        String string2 = string;
        int n = 2 ^ 3;
        int n2 = string2.length();
        int n3 = n2 - (3 >> 1);
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ n << n;
        int unused0 = 4 << 3 ^ 3;
        int n5 = n3;
        int n6 = (2 ^ 5) << 4 ^ (2 << 2 ^ 3);
        try {
            while (true) {
                try {
                    if (n5 < 0) break;
                    int n7 = n3--;
                    cArray[n7] = (char)(string2.charAt(n7) ^ n6);
                    if (n3 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw BindManagerBase.b(class_1512);
                }
                int n8 = n3--;
                cArray[n8] = (char)(string2.charAt(n8) ^ n4);
                n5 = n3;
            }
        }
        catch (class_151 class_1513) {
            throw BindManagerBase.b(class_1513);
        }
        return new String(cArray);
    }

    public IKey getBind(IBindable object) {
        long l = c ^ 0xADD9E4C817BL;
        BindManagerBase bindManagerBase = object2;
        Object object2 = object;
        object = bindManagerBase;
        return (IKey)((BindManagerBase)object).string125.getOrDefault(object2, (Object)NullKey.INSTANCE);
    }

    public void unregister(IBindable object) {
        long l = c ^ 0x444159517CFL;
        BindManagerBase bindManagerBase = object2;
        Object object2 = object;
        object = bindManagerBase;
        ((BindManagerBase)object).string125.remove(object2);
    }

    public void register(IBindable iBindable, IKey object) {
        long l = c ^ 0x1387DD25B9C4L;
        BindManagerBase bindManagerBase = object2;
        Object object2 = object;
        object = bindManagerBase;
        ((BindManagerBase)object).string125.put((Object)iBindable, object2);
    }

    public Object2ObjectMap<IBindable, IKey> getBindRegistry() {
        long l = c ^ 0x30EB3B0E6DFAL;
        return Object2ObjectMaps.unmodifiable(this.string125);
    }

    public BindManagerBase() {
        BindManagerBase bindManagerBase = this;
        bindManagerBase.string125 = new Object2ObjectArrayMap();
    }

    public static void decrypt9(int n) {
        field409 = n;
    }

    public static int field198() {
        return field409;
    }

    public static int field100() {
        int n = BindManagerBase.field198();
        try {
            if (n == 0) {
                return 17;
            }
        }
        catch (class_151 class_1512) {
            throw BindManagerBase.b(class_1512);
        }
        return 0;
    }

    static {
        c = RusherhackImpl47.a(8682091614647839732L, 605601160961680273L, MethodHandles.lookup().lookupClass()).a(76755065833927L);
        long l = c ^ 0x68CDFF10D3A0L;
        m = new Object[41];
        n = new String[41];
        BindManagerBase.b();
        if (BindManagerBase.field198() == 0) {
            BindManagerBase.decrypt9(90);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (BindManagerBase.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 55;
            case 1 -> 62;
            case 2 -> 16;
            case 3 -> 6;
            case 4 -> 9;
            case 5 -> 29;
            case 6 -> 36;
            case 7 -> 30;
            case 8 -> 38;
            case 9 -> 34;
            case 10 -> 63;
            case 11 -> 18;
            case 12 -> 54;
            case 13 -> 32;
            case 14 -> 57;
            case 15 -> 33;
            case 16 -> 5;
            case 17 -> 1;
            case 18 -> 45;
            case 19 -> 28;
            case 20 -> 17;
            case 21 -> 35;
            case 22 -> 21;
            case 23 -> 27;
            case 24 -> 19;
            case 25 -> 23;
            case 26 -> 37;
            case 27 -> 56;
            case 28 -> 46;
            case 29 -> 39;
            case 30 -> 58;
            case 31 -> 31;
            case 32 -> 11;
            case 33 -> 43;
            case 34 -> 42;
            case 35 -> 52;
            case 36 -> 3;
            case 37 -> 61;
            case 38 -> 4;
            case 39 -> 41;
            case 40 -> 26;
            case 41 -> 12;
            case 42 -> 8;
            case 43 -> 51;
            case 44 -> 44;
            case 45 -> 49;
            case 46 -> 15;
            case 47 -> 25;
            case 48 -> 53;
            case 49 -> 20;
            case 50 -> 59;
            case 51 -> 47;
            case 52 -> 24;
            case 53 -> 40;
            case 54 -> 0;
            case 55 -> 7;
            case 56 -> 14;
            case 57 -> 48;
            case 58 -> 60;
            case 59 -> 50;
            case 60 -> 2;
            case 61 -> 22;
            case 62 -> 10;
            default -> 13;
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
        BindManagerBase.n[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] = "\u0013\u001dl4q!\u000f\u0007nhk5\u001f\u0004%yl&\u0019Aism0R-btg\u0019\u001d\u0001j}f&>\u000ex\u007f";
        objectArray[1] = "&\u0011Y,Se\"\fY=Nea\u0003\u0016*Iy;\f\u001bwRn%\u0000\u0014-N\"\u0000\u0007\u001d<^x}*\u00153Xo;(\u0016)";
        objectArray[2] = "mWG0G-fXV\u007f&#mSR%";
        objectArray[3] = "\\kT9b;@qVex/Pr\u001dt\u007f<V7@rd:ZwT9C+GmZyw";
        objectArray[4] = Boolean.TYPE;
        BindManagerBase.n[4] = "java/lang/Boolean";
        objectArray[5] = Integer.TYPE;
        BindManagerBase.n[5] = "java/lang/Integer";
        objectArray[6] = Void.TYPE;
        BindManagerBase.n[6] = "java/lang/Void";
        objectArray[7] = ")<\u0015\u001f\u000b\f5&\u0017C\u0011\u0018%%\\R\u0016\u000b#`\u0010X\u0017\u001dh%\u0017HW73\"\u001ez\u001c\u0000";
        objectArray[8] = "\u0005?\byF{\u0005?\u001f%Jt\u001ft\u001f;Ja\u0018\u0005Mb\u001a";
        objectArray[9] = "VE/t\u0006cRX/e\u001bc\u0011W`r\u001c\u007fKXm/\u0007hUTbu\u001b$pSkd\u000b~\r~ck\riK|`q\u001b";
        objectArray[10] = "\"i\u0000\u001c6\t)f\u0011SK\u0011:a\u0018\u001a";
        objectArray[11] = Character.TYPE;
        BindManagerBase.n[11] = "java/lang/Character";
        objectArray[12] = "e\u0018\u001c-\u0017t{\u0010\u0006bJu}\u001c\u000b!\u0017R{\u000b\u000f-T";
        objectArray[13] = "|/UW|@b'O\u0018\u001dEb'LX3Y";
        objectArray[14] = "5AD\u0013fZ1\\D\u0002{ZrS\u000b\u0015|F(\\\u0006HgQ6P\t\u0012{\u001d\u0013W\u0000\u0003kG\u000fP\u001e";
        objectArray[15] = "gN\u000ei\u0016nyF\u0014&^ncL\faWu#l\u0017fKn`J\n";
        objectArray[16] = "\u0012o[|q\u0006\fgA39\u0006\u0016mYt0\u001dV^_x;\u001a\u001boYx";
        objectArray[17] = "#\u0006e\u00055W?\u001cgY/C/\u001f,H(P)Z`B)Fb=@B)F-\u0016nN";
        objectArray[18] = "\u0013Vmx\u000beKYrtm\u051f)\u000bt'\u0001aTTmb\u0001\u001e";
        objectArray[19] = "\"8hB\u0003cr/h9\u04f6\u000fpw'S\u0004h8$&T";
        objectArray[20] = "=\u0017\u0018DF`|I\u0013C|bbG\u00131\u0000\t9N\nI\u00023pTW\u001d|6~\u0010SC\u0001e}\u0015\rx";
        objectArray[21] = "\u001cCK?c)\u0013DX4\u00077M^Y\u0010f#WD5oki\\\u0002R&n#W8";
        objectArray[22] = " _\"\u0007\u001d,h\f#\u0000x1t\u0016x\u0004\u0013&\u0019WqQBpgS\"\u0007\u0007K \u0003 WC5$Pv\u0012xrtR&V\u0006v'\u0004cm";
        objectArray[23] = "h6@bp%8\"\u001a9Ae%<Gh$\u001ei=T`%nf:GkA";
        objectArray[24] = "\n<g%J\u001aR3x),\u03ba0a~z@\u001eM>g?@a";
        objectArray[25] = "ay_FJd)*^A/`59:AS\u0003i8\u000bO\u001e89,Q\u0014/";
        objectArray[26] = "1p~\u0016;?ag~m\u0434Sanl\\'i(t1\bYo&up\fh,?\u007fam";
        objectArray[27] = "\u0005xW\u0011(eD&\\\u0016\u0012aC<OIiMU'AW\u007fGS:K--5K}\u001cDlk@z&\u0016y4V>[I`qVA";
        objectArray[28] = ">\r\\~\u0007O\u007fSWy=BlRB>]&:TNsC\u001csN\u0013'=";
        objectArray[29] = "}N\u00100*Ho^AdGX{Yj5![LHN9=ZpNMTx\u000eg\u0019\u001a=9Pl\u001e ";
        objectArray[30] = "j&c[z\u0015\"ub\\\u001f\n.k]\brNi,#\f!\u0018,\u0017d\\#Hhi`\u000fu\rS.0\r%I-*c[`r";
        objectArray[31] = "nG\bWCa)O\u0017\f%}6A\u000eQDn1M\u0003YH\u0000i\u0015WW@g!FVP%9a\u001a\u0003XBq2\u001b\u0004=";
        objectArray[32] = "|c\ri\u00147$l\u0012er\u01a8F>\u00146\u001e3;a\rs\u001eLzy\u0004q\u0013}9`\u000e`r";
        objectArray[33] = "3K\u0001\u001eX\u001dc\\\u0001e\u01d3qcU\u0013TDK*ON\u0000:";
        objectArray[34] = "9F\u0005 5au\u001e\u0002+O\u001eBtbS\t\u0014I/\u0003ste~\u0011O+sn";
        objectArray[35] = "\u0003\u001eg-\u0013KJ\u001b-&)M\\*-0RAT\u000eW4QF^\u000fh8\u0010AKrk!RSSC(8XB2";
        objectArray[36] = ":\n'O~mj\u001d'4v\u0001l\u0004,\f&e:\n=W\u001c<!\u000en\u000exj/\u001f54";
        objectArray[37] = "&g|a)3)`ojM-wx~m7C|wyyv q&knMsmbcd=|jqh\u0000";
        objectArray[38] = "a4x7\u001aC1#xL\u0130/1*j}\u0006\u0015x07)x";
        objectArray[39] = "f@VQvM.\u0013WV\u0013P2\u0014\u000fE~*f\u001cT\u0001(TbO\u0002D\u0013\u00132MR\u0000m\u0017a\u001b\u0017;";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "\fD\u001d\u001fi>D\u0017\u001c\u0018\f6X\td\u000f@4[\u001c^\u0011pY\f\u0018\u001fO7'\bKI\n\f`XI\u0019Nrd\u000b\u001f\\u54\tO\u0018\u000b1g_\n#";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BindManagerBase.e(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                BindManagerBase.m[n] = clazz = Class.forName(BindManagerBase.n[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = BindManagerBase.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BindManagerBase.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = BindManagerBase.e(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = BindManagerBase.n[n];
            int n2 = string.indexOf(8);
            Class clazz = BindManagerBase.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BindManagerBase.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BindManagerBase.c(clazz3, string2, clazz2)) != null) {
                    BindManagerBase.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BindManagerBase.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BindManagerBase.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BindManagerBase.f(141373539301964L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = BindManagerBase.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BindManagerBase.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = BindManagerBase.e(l, l2);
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
                String string2 = BindManagerBase.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = BindManagerBase.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BindManagerBase.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BindManagerBase.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        BindManagerBase.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BindManagerBase.f(141373539301964L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BindManagerBase.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BindManagerBase.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BindManagerBase.f(141373539301964L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'u' || c == '\u00ca' || c == '\u00f8' || c == 'O') {
                field = BindManagerBase.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'u' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BindManagerBase.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BindManagerBase.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/bind/BindManagerBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BindManagerBase.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}


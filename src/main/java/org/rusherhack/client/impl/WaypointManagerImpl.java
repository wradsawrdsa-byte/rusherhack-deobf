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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.system.waypoint.IWaypointManager;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.impl.ResizeableWindowImpl2;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.Rusherhack$133;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class WaypointManagerImpl
implements IWaypointManager {
    private final Rusherhack$133 F;
    private static String field340;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public void field382() {
        long l = a ^ 0x74323751A457L;
        RusherhackImpl49.field381.invoke69().saveConfig(this.F);
        ResizeableWindowImpl2.invoke134.invoke15();
    }

    @Override
    public void removeWaypoint(Waypoint object) {
        long l = a ^ 0x31254F0F1E16L;
        WaypointManagerImpl c_74E8E5 = object2;
        Object object2 = object;
        object = c_74E8E5;
        ((WaypointManagerImpl)object).F.field273().remove(object2);
        ResizeableWindowImpl2.invoke134.invoke15();
    }

    @Override
    public List<Waypoint> getWaypoints() {
        long l = a ^ 0x1927F5AD592DL;
        return this.F.field273();
    }

    @Override
    public List<Waypoint> getWaypointsForServer(String string) {
        long l = a ^ 0xD5917BC519L;
        WaypointManagerImpl c_74E8E5 = iterator;
        ArrayList<Waypoint> arrayList = new ArrayList<Waypoint>();
        String string2 = WaypointManagerImpl.string120();
        Iterator iterator = c_74E8E5.F.field273().iterator();
        while (true) {
            block4: {
                boolean bl;
                if (!iterator.hasNext()) break;
                Waypoint waypoint = (Waypoint)iterator.next();
                try {
                    bl = waypoint.getServer().equalsIgnoreCase(string);
                    if (string2 == null) {
                        if (!bl) continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw WaypointManagerImpl.a(class_1512);
                }
                bl = arrayList.add(waypoint);
            }
            if (string2 != null) break;
        }
        return arrayList;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public Waypoint getWaypointForCurrentServer(String var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public WaypointManagerImpl() {
        long l = a ^ 0x323EE5DB35E2L;
        String string = WaypointManagerImpl.string120();
        WaypointManagerImpl c_74E8E5 = this;
        c_74E8E5.F = new Rusherhack$133();
        WaypointManagerImpl c_74E8E52 = this;
        RusherhackImpl49.field381.invoke69().registerConfig(c_74E8E52.F, (ISerializable<?>)((Object)((Configuration)((Object)((ISerializable)c_74E8E52.F)))));
        String string2 = string;
        try {
            if (!Setting.string87()) {
                WaypointManagerImpl.field347("uS486b");
            }
        }
        catch (class_151 class_1512) {
            throw WaypointManagerImpl.a(class_1512);
        }
    }

    @Override
    public void addWaypoint(Waypoint object) {
        long l = a ^ 0x818D6CDD0E8L;
        WaypointManagerImpl c_74E8E5 = object2;
        Object object2 = object;
        object = c_74E8E5;
        ((WaypointManagerImpl)object).F.field339((Waypoint)object2);
        ResizeableWindowImpl2.invoke134.invoke15();
    }

    public static void field347(String string) {
        field340 = string;
    }

    public static String string120() {
        return field340;
    }

    static {
        a = RusherhackImpl47.a(-1893121121854504809L, 4367950216136675337L, MethodHandles.lookup().lookupClass()).a(62638675910239L);
        long l = a ^ 0x73423F235566L;
        b = new Object[41];
        c = new String[41];
        WaypointManagerImpl.a();
        if (WaypointManagerImpl.string120() != null) {
            WaypointManagerImpl.field347("qbzdZb");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 22;
            case 1 -> 25;
            case 2 -> 10;
            case 3 -> 14;
            case 4 -> 57;
            case 5 -> 16;
            case 6 -> 38;
            case 7 -> 53;
            case 8 -> 59;
            case 9 -> 9;
            case 10 -> 45;
            case 11 -> 47;
            case 12 -> 42;
            case 13 -> 62;
            case 14 -> 6;
            case 15 -> 41;
            case 16 -> 36;
            case 17 -> 37;
            case 18 -> 33;
            case 19 -> 54;
            case 20 -> 20;
            case 21 -> 63;
            case 22 -> 31;
            case 23 -> 51;
            case 24 -> 21;
            case 25 -> 29;
            case 26 -> 49;
            case 27 -> 4;
            case 28 -> 34;
            case 29 -> 5;
            case 30 -> 28;
            case 31 -> 12;
            case 32 -> 24;
            case 33 -> 55;
            case 34 -> 1;
            case 35 -> 13;
            case 36 -> 7;
            case 37 -> 39;
            case 38 -> 30;
            case 39 -> 0;
            case 40 -> 11;
            case 41 -> 46;
            case 42 -> 26;
            case 43 -> 27;
            case 44 -> 23;
            case 45 -> 15;
            case 46 -> 40;
            case 47 -> 60;
            case 48 -> 3;
            case 49 -> 32;
            case 50 -> 61;
            case 51 -> 48;
            case 52 -> 44;
            case 53 -> 52;
            case 54 -> 8;
            case 55 -> 56;
            case 56 -> 35;
            case 57 -> 50;
            case 58 -> 17;
            case 59 -> 58;
            case 60 -> 19;
            case 61 -> 43;
            case 62 -> 2;
            default -> 18;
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
        WaypointManagerImpl.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "!$vcv[=>t?lO-=?.hG+8ecmC>:?\u057a";
        objectArray[1] = "fA4{CpmN%4>h~I,}";
        objectArray[2] = Void.TYPE;
        WaypointManagerImpl.c[2] = "java/lang/Void";
        objectArray[3] = "- 1E/%1:3\u001951!9x\b2\"'|%\u000e)$+<1E\u000e56&?\u0005:";
        objectArray[4] = Boolean.TYPE;
        WaypointManagerImpl.c[4] = "java/lang/Boolean";
        objectArray[5] = "u8\u0017F)\ri\"\u0015\u001a3\u0019y!^\u000b7\u0011\u007f$\u0004F\u0404";
        objectArray[6] = "y\u0014\u0013 =,e\u000e\u0011|'8u\rZm#0s\b\u0000 &4f\nZ\u00f5";
        objectArray[7] = "\u00011\u0011\b>\f\u001d+\u0013T$\u0018\r(XE \u0010\u000b-\u0002\b%\u0014\u001e/X\u04fc";
        objectArray[8] = "\u0003\u000bWY\u000bW\u0003\u000b@\u0005\u0007X\u0019@@\u001b\u0007M\u001e1\u0012BW";
        objectArray[9] = "}J[\u007f\u0000\u0017aPY#\u001a\u0003qS\u00122\u001e\u000bwVH\u007f\u0013\u0012{\u0016_>\u001c\u0004{_\u0012\u0012\u001d\ftQ[$\u0000\u0003fQS?";
        objectArray[10] = "D8]T\b}X\"_\b\u0012iH!\u0014\u0019\u0015zNdI\u001f\baJ&S\u0000\u001f&b\u0019_\b\u0013iG#@\u001b\u0018dN";
        objectArray[11] = "\u00059iL\b\b\u0019#k\u0010\u0012\u001c\t  \u0001\u0016\u0014\u000f%zL\u0013\u0010\u001a' \u0571";
        objectArray[12] = ".<k\u001dyK2&iAc_\"%\"PgW$ x\u001djN(`\u007fJxJ$#\"DjG1!e]\u007f\u0010\u0016/uCdW/:";
        objectArray[13] = "\r\u001f\u0001g|}\u0011\u0005\u0003;fi\u0001\u0006H*ba\u0007\u0003\u0012gge\u0012\u0001H\u02c9";
        objectArray[14] = "Jv4zB%T~.5 9Sc";
        objectArray[15] = "}\u0002\u0017\u0004'Tv\r\u0006KFZ}\u0006\u0002\u0011";
        objectArray[16] = "SWt\u0002%\u000eM_nMB\u000f\\Dc\u0017d\t";
        objectArray[17] = "VDYO%\u0004J^[\u0013?\u0010Z]\u0010\u0002;\u0018\\XJO>\u001cIZ\u0010\u025e";
        objectArray[18] = "P?T\u0007\n[\u0018mL\u0007v\u012a`l^_G\u0004\u0019<[XJ;";
        objectArray[19] = "h\u0017Z6]+?\t\u0017?a-5\u0004p)\u001b<5\u0002+}P,e\u001bR*Z,<x";
        objectArray[20] = "fm/\u0002\u0005>91o\u0010i(3-r'\u000e542plW=en{\u000e\t!e:\u001fW\u0006o1otW\u0002.1S";
        objectArray[21] = "\u007fJ\u0004C/m.\u000e\u001c\\D\u007fz\u001beD )v\u0017\u001eK4j.w^Bx}*\u001c^F9}\u0016";
        objectArray[22] = "\n-V\u000b\u001dZ\\gVUc\u03ea0&F\u0006\b\r[&BG\b1";
        objectArray[23] = "Ex#\u0014~a\u0012r#M\u001du\u00054$MfY\u0013/*SpS\u00152 )$)\u0012t.Ps#\u0012-M\u0012r$\u0017u&\u0012ve\u0017I";
        objectArray[24] = "c\u0003&.\u0013EnTs(*Sd\u0015bTCQ6\u0005~/LEu]\u001e";
        objectArray[25] = "I2Cw>\b\u0013'\u00103A\u0234x1\u0010m/\u0001\u0003`Tu0j";
        objectArray[26] = "%4(A\u0010(w>c\u001d.\u02b7\u001ex&\u001c@\u007fs'z\\R\u0013";
        objectArray[27] = "/TwY X1Q'7\f`p\u001b|H)\n>\u0001\"N";
        objectArray[28] = "\u000eN4\u001d80YPy\u0014\u00046S]\u0003\u0006a4>\u0018t\u00019:GO~\u0001`Y";
        objectArray[29] = "\u00198A\u0003E=\u0007=\u0011m\u03be\u0005C7\u0014PD|\u0014=\u0014\t'<\u0019aKR^l\u001cfFm";
        objectArray[30] = "YFJ\u0005\u000e3\u0011\u0014R\u0005r\u050ei\u001cISM/\tT\u001bKM";
        objectArray[31] = ".vSj\u000fQ#b\u0006%5\u0405Dm\u0018 ET{`\fu\n";
        objectArray[32] = "}fgiL7cc7\u0007G\u000f#$`xIpw(ax.2bd#`Qfne#\u0007";
        objectArray[33] = "isR!~&87J>\u0015<|#I&i:zNY)-'9>T~x!\u0000";
        objectArray[34] = "Z\u0015rt\u0004\fD\u0010\"\u001a\u041b4\u0000\u001a''\u0005MW\u0010'~f";
        objectArray[35] = "\u001dSf\u0015=\u000b\u0010G3Z\u0007[\u001a^\u0007\b}J\u001aX\u001d=\u0007\rFLa\u0006~ZLL8e";
        objectArray[36] = "$\u007fLvFB)(\u0019p\u007fR'b2a\u000fNN\"\u001b0\u0014\u000e%\"\u001fq\u00142";
        objectArray[37] = ")EOI/[{O\u0004\u0015\u0011\u03a8\u0012\u000e\u000f\u0014|^)\\\u0005_ ";
        objectArray[38] = "\f\u0016ko]\u0017B\f5i6\u03020W4aDAY\u0000*,M}\t\u0004<!\t\u0004Y\u0001;,6";
        objectArray[39] = "e?\b\u0017O\u00004{\u0010\b$\u0001ag\u000e\u0007I{efV\u0019D\u0000jr\u0015A$@c>\u0002EO@g\u007f\u0002y";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "zWobH\u000f%\u000b/p$\u0018+\u0006>wX\u000f<\"8jJ\u0003)iab\u001b_\"\u000b?~\u001b\u000bFV`kX\t(\u00032eYb\u007f\n8=\u001b\u001b/\u000f?0$";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WaypointManagerImpl.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                WaypointManagerImpl.b[n] = clazz = Class.forName(c[n]);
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
        Field field = WaypointManagerImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WaypointManagerImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = WaypointManagerImpl.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = WaypointManagerImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WaypointManagerImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WaypointManagerImpl.a(clazz3, string2, clazz2)) != null) {
                    WaypointManagerImpl.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WaypointManagerImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WaypointManagerImpl.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WaypointManagerImpl.b(1075429505260260L, 0L);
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
        Method method = WaypointManagerImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WaypointManagerImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = WaypointManagerImpl.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = WaypointManagerImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WaypointManagerImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WaypointManagerImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        WaypointManagerImpl.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WaypointManagerImpl.b(1075429505260260L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WaypointManagerImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WaypointManagerImpl.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WaypointManagerImpl.b(1075429505260260L, 0L);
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
            if (c == '\u00c0' || c == '\u00a4' || c == 'L' || c == '\u00f8') {
                field = WaypointManagerImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WaypointManagerImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WaypointManagerImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/WaypointManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WaypointManagerImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


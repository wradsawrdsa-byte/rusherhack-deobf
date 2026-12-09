/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_3966;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventInteract
extends EventCancellable {
    private final class_1297 field633;
    private final class_1268 field164;
    private boolean U;
    private final class_3966 invoke25;
    private final EventInteract$Action field423;
    private static final long a = RusherhackImpl47.a(6212986909959482231L, 5304339976106697402L, MethodHandles.lookup().lookupClass()).a(158451574596453L);
    private static final Object[] b = new Object[23];
    private static final String[] e = new String[23];

    public class_3966 getHitResult() {
        long l = a ^ 0x61B0D3FAD538L;
        return this.invoke25;
    }

    public boolean isUsingSecondaryAction() {
        long l = a ^ 0x56FDD55417BL;
        return this.U;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x3F08DA4C6B3DL;
        return Stage.PRE;
    }

    public void setUsingSecondaryAction(boolean bl) {
        long l = a ^ 0x77B96844B3ABL;
        boolean bl2 = bl;
        EventInteract eventInteract = this;
        eventInteract.U = bl2;
    }

    public EventInteract$Action getAction() {
        long l = a ^ 0x29166E089A4DL;
        return this.field423;
    }

    public EventInteract(class_1297 class_12972, class_1268 class_12682, boolean bl, EventInteract$Action eventInteract$Action, class_3966 object) {
        long l = a ^ 0x1CFD1CF5ECBFL;
        EventInteract eventInteract = object2;
        Object object2 = object;
        object = eventInteract;
        Object object3 = object;
        Object object4 = object;
        ((EventInteract)object).field633 = class_12972;
        ((EventInteract)object4).field164 = class_12682;
        ((EventInteract)object4).U = bl;
        ((EventInteract)object3).field423 = eventInteract$Action;
        ((EventInteract)object3).invoke25 = object2;
        String string = EventMove.invoke6();
        try {
            if (Setting.string140()) {
                EventMove.x("yPBcZ");
            }
        }
        catch (class_151 class_1512) {
            throw EventInteract.a(class_1512);
        }
    }

    public class_1297 getTargetEntity() {
        long l = a ^ 0x7BC7CA5D0936L;
        return this.field633;
    }

    public class_1268 getHand() {
        long l = a ^ 0x59DF91C677CCL;
        return this.field164;
    }

    static {
        EventInteract.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 31;
            case 1 -> 38;
            case 2 -> 29;
            case 3 -> 3;
            case 4 -> 25;
            case 5 -> 16;
            case 6 -> 22;
            case 7 -> 50;
            case 8 -> 13;
            case 9 -> 7;
            case 10 -> 8;
            case 11 -> 32;
            case 12 -> 10;
            case 13 -> 46;
            case 14 -> 59;
            case 15 -> 6;
            case 16 -> 2;
            case 17 -> 36;
            case 18 -> 27;
            case 19 -> 56;
            case 20 -> 17;
            case 21 -> 61;
            case 22 -> 63;
            case 23 -> 42;
            case 24 -> 12;
            case 25 -> 30;
            case 26 -> 55;
            case 27 -> 37;
            case 28 -> 58;
            case 29 -> 14;
            case 30 -> 54;
            case 31 -> 34;
            case 32 -> 4;
            case 33 -> 40;
            case 34 -> 35;
            case 35 -> 5;
            case 36 -> 33;
            case 37 -> 24;
            case 38 -> 60;
            case 39 -> 21;
            case 40 -> 51;
            case 41 -> 47;
            case 42 -> 1;
            case 43 -> 57;
            case 44 -> 15;
            case 45 -> 20;
            case 46 -> 23;
            case 47 -> 39;
            case 48 -> 62;
            case 49 -> 19;
            case 50 -> 41;
            case 51 -> 28;
            case 52 -> 0;
            case 53 -> 18;
            case 54 -> 53;
            case 55 -> 49;
            case 56 -> 52;
            case 57 -> 43;
            case 58 -> 44;
            case 59 -> 26;
            case 60 -> 11;
            case 61 -> 9;
            case 62 -> 48;
            default -> 45;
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
        EventInteract.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "\u0013/e<FF\u000f5g`\\R\u001f6,qXZ\u00193v<UC\u0015sgdQ]\b.,bXR\u00058p<qE\u00193v[ZG\u0019/cq@";
        objectArray[1] = "\u000b\n8\u0001\u0006\u0005\u000b\n/]\n\n\u0011A/C\n\u001f\u00160}\u001dR[";
        objectArray[2] = "\u000fo*#ML\u000fo=\u007fAC\u0015$=aAV\u0012Um4\u0016\u0013";
        objectArray[3] = ">/|2G\u001e>/knK\u0011$dkpK\u0004#\u00159.\u001cO";
        objectArray[4] = Boolean.TYPE;
        EventInteract.e[4] = "java/lang/Boolean";
        objectArray[5] = "C\u0010c\u000bM\u0003_\naWW\u0017O\t*FS\u001fI\fp\u000b^\u0006ELaSZ\u0018X\u0011*US\u0017U\u0007v\u000bz\u0000I\fplQ\u0002I\u0010eFKRm\u0001pLP\u0018";
        objectArray[6] = "S_\u000by2\u0018OE\t%(\f_FB4/\u001fY\u0003\t!%\u0003H\u0003\u001f#!\nY\u0003?#!\nY";
        objectArray[7] = "_Cn\u000e4NCYlR.ZSZ'C)IU\u001fzE2OY_n\u000e\u0015^DE`N!";
        objectArray[8] = "\"I3AP'>S1\u001dJ3.Pz\fN;(U AC\"$\u00151\u0019G<9Hz\u001fN34^&Ag$(U \"M$(";
        objectArray[9] = "\u001c|\u001d\"\u000b\u007f\u0017s\fmvg\u0004t\u0005$";
        objectArray[10] = Void.TYPE;
        EventInteract.e[10] = "java/lang/Void";
        objectArray[11] = "gfwN\u001fagf`\u0012\u0013n}-`\f\u0013{z\\2UC";
        objectArray[12] = "qR{G\u007ffz]j\b\u001ehqVnR";
        objectArray[13] = ">\u0016~\u0011{>9Dz\u0014\u0007\u050f\u0003GgUv2;Lb\u0017`\u000e";
        objectArray[14] = "WmBa`\n\u00001\u0013\u0004\u03f7s\u00004\u0012t9\u0002B9V{";
        objectArray[15] = "\u001d\u0017OC.[JK\u001e&\u0539\"OOXB>F\u0006J\u001bX";
        objectArray[16] = "s\u0018\u007f?w;+\u00066>\u0007\u000e\u00152O\u007f`f3\u000f\"'~/2";
        objectArray[17] = "~*xX\u000e\u0002)v)=2{/1(LSC$4jZ";
        objectArray[18] = "'sQsdDt![n\u001e\u00a8\u0019pZt'C)#Vn$}";
        objectArray[19] = "\n4\u0007T{}]hV1\u017a\u0004X.\u0005Avg\b,\u0016X";
        objectArray[20] = "f\u0003\u0017\u0011?.1_Ft\u01c8W7\u0000\u0019Ng-k]\u0003\u001a";
        objectArray[21] = "Hz\u0016\u007f\u0015&\u001b(\u001cboovy\u001dxV!F*\u0011bU\u001fI%\u0017zSy\u0013$\ffo";
        Object[] objectArray2 = objectArray;
        objectArray[22] = ":@cgx m\u001c2\u0002pYa\u0019`p$96\u001ft=\u0019ilNx?y>jZ5\u0002";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventInteract.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventInteract.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventInteract.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventInteract.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventInteract.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventInteract.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventInteract.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventInteract.e(clazz3, string2, clazz2)) != null) {
                    EventInteract.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventInteract.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventInteract.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventInteract.j(858664391567885L, 0L);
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
        Method method = EventInteract.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventInteract.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventInteract.i(l, l2);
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
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventInteract.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventInteract.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventInteract.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventInteract.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventInteract.j(858664391567885L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventInteract.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventInteract.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventInteract.j(858664391567885L, 0L);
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
            if (c == '\u00b5' || c == '$' || c == 'c' || c == 'j') {
                field = EventInteract.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '$' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventInteract.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventInteract.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/player/EventInteract" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventInteract.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}


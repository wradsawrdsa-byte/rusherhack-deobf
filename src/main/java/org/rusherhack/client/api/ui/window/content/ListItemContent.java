/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public abstract class ListItemContent
extends WindowContent {
    public final ListView<?> listView;
    private long field436;
    private static final long a = RusherhackImpl47.a(-2709680003678072294L, -9087979170586656338L, MethodHandles.lookup().lookupClass()).a(155077328021088L);
    private static final long g;
    private static final Object[] h;
    private static final String[] i;

    public void onDoubleClick() {
    }

    public boolean isSelected() {
        long l = a ^ 0x2671FA0D6147L;
        try {
            if (this.listView.getSelectedItem() == this) {
                return (2 ^ 3) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw ListItemContent.a(class_1512);
        }
        return false;
    }

    @Override
    public double getWidth() {
        long l = a ^ 0x6D255280F1AAL;
        return this.listView.getWidth();
    }

    @Override
    public double getHeight() {
        long l = a ^ 0x3044BC8579B8L;
        return this.getFontRenderer().getFontHeight() + 2.0;
    }

    public ListView<?> getListView() {
        long l = a ^ 0x5F247F009453L;
        return this.listView;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ListItemContent listItemContent = this;
        return (3 ^ 3) != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        int[] nArray;
        block20: {
            ListItemContent listItemContent;
            int n3;
            block21: {
                long l = a ^ 0x7CC3B9E458DCL;
                nArray = WindowContent.invoke36();
                n3 = n;
                listItemContent = this;
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                n2 = listItemContent.isHovered(d, d2);
                                                if (nArray != null) return n2 != 0;
                                                if (n2 == 0) return 0 != 0;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ListItemContent.a(class_1512);
                                            }
                                            n2 = n3;
                                            if (nArray != null) break block20;
                                        }
                                        catch (class_151 class_1513) {
                                            throw ListItemContent.a(class_1513);
                                        }
                                        if (n2 != 0) break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ListItemContent.a(class_1514);
                                    }
                                    n2 = listItemContent.isSelected() ? 1 : 0;
                                    if (nArray != null) break block20;
                                }
                                catch (class_151 class_1515) {
                                    throw ListItemContent.a(class_1515);
                                }
                                if (n2 == 0) break block21;
                            }
                            catch (class_151 class_1516) {
                                throw ListItemContent.a(class_1516);
                            }
                            long l2 = System.currentTimeMillis() - listItemContent.field436 - g;
                            n2 = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
                            if (nArray != null) break block20;
                        }
                        catch (class_151 class_1517) {
                            throw ListItemContent.a(class_1517);
                        }
                        if (n2 >= 0) break block21;
                    }
                    catch (class_151 class_1518) {
                        throw ListItemContent.a(class_1518);
                    }
                    listItemContent.onDoubleClick();
                }
                catch (class_151 class_1519) {
                    throw ListItemContent.a(class_1519);
                }
            }
            listItemContent.listView.setSelectedItem(listItemContent);
            listItemContent.field436 = System.currentTimeMillis();
            n2 = n3;
        }
        try {
            try {
                if (nArray != null) return n2 != 0;
                if (n2 != 0) return 0 != 0;
                return (3 & 5) != 0;
            }
            catch (class_151 class_15110) {
                throw ListItemContent.a(class_15110);
            }
        }
        catch (class_151 class_15111) {
            throw ListItemContent.a(class_15111);
        }
    }

    @Override
    public void renderContent(double d, double d2, WindowView windowContent) {
        ListItemContent listItemContent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = listItemContent;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        return (3 >> 2) != 0;
    }

    public abstract String getAsString(ListView.Column var1);

    public ListItemContent(Window window, ListView<?> windowContent) {
        super(window);
        long l = a ^ 0x431B0B575EF6L;
        ListItemContent listItemContent = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = listItemContent;
        ((ListItemContent)windowContent3).field436 = 0L;
        ((ListItemContent)windowContent3).listView = windowContent2;
    }

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        ListItemContent listItemContent = this;
        return (3 ^ 3) != 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[26];
        i = new String[26];
        ListItemContent.b();
        long l = a ^ 0x61D9A85A11F4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 8986161116089182800L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 44;
            case 1 -> 36;
            case 2 -> 59;
            case 3 -> 37;
            case 4 -> 12;
            case 5 -> 45;
            case 6 -> 22;
            case 7 -> 7;
            case 8 -> 57;
            case 9 -> 8;
            case 10 -> 33;
            case 11 -> 3;
            case 12 -> 23;
            case 13 -> 34;
            case 14 -> 17;
            case 15 -> 2;
            case 16 -> 48;
            case 17 -> 41;
            case 18 -> 0;
            case 19 -> 63;
            case 20 -> 26;
            case 21 -> 32;
            case 22 -> 19;
            case 23 -> 53;
            case 24 -> 62;
            case 25 -> 56;
            case 26 -> 21;
            case 27 -> 54;
            case 28 -> 24;
            case 29 -> 9;
            case 30 -> 39;
            case 31 -> 29;
            case 32 -> 14;
            case 33 -> 42;
            case 34 -> 1;
            case 35 -> 6;
            case 36 -> 43;
            case 37 -> 18;
            case 38 -> 46;
            case 39 -> 20;
            case 40 -> 5;
            case 41 -> 52;
            case 42 -> 38;
            case 43 -> 25;
            case 44 -> 30;
            case 45 -> 60;
            case 46 -> 27;
            case 47 -> 15;
            case 48 -> 47;
            case 49 -> 40;
            case 50 -> 11;
            case 51 -> 16;
            case 52 -> 49;
            case 53 -> 58;
            case 54 -> 50;
            case 55 -> 51;
            case 56 -> 35;
            case 57 -> 31;
            case 58 -> 10;
            case 59 -> 55;
            case 60 -> 13;
            case 61 -> 61;
            case 62 -> 28;
            default -> 4;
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
        ListItemContent.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "M\u000e!#\u001f}Q\u0014#\u007f\u0005iA\u0017hn\u0001aG\u00122#\fxKR4h\u0003lG\u000ehk\u0002fVR\u000fK\u0002fV.#c\tmP\u00194";
        objectArray[1] = Double.TYPE;
        ListItemContent.i[1] = "java/lang/Double";
        objectArray[2] = "xF#\b6 d\\!T,4t_jE(<rZ0\b%%~\u001a1Oj\"~Z I3{t[*R!;c\u001a\u0013O*1xC\u0007I*!rZ0";
        objectArray[3] = ".\u000esY\f/2\u0014q\u0005\u0016;\"\u0017:\u0014\u00123$\u0012`Y\u001f*(Ra\u001eP-(\u0012p\u0018\tt\"\u0013z\u0003\u001b45RX\u001e\r.\b\bq\u001a=5/\bq\u0019\n";
        objectArray[4] = Long.TYPE;
        ListItemContent.i[4] = "java/lang/Long";
        objectArray[5] = "\\RmQ4\\@Ho\r.HPK$\u001c*@VN~Q'YZ\u000e\u007f\u0016h^ZNn\u00101\u0007EIo\bheZS~)/LD";
        objectArray[6] = "$\u0011\u0000\u000ff4$\u0011\u0017Sj;>Z\u0017Mj.9+E\u0014:";
        objectArray[7] = Void.TYPE;
        ListItemContent.i[7] = "java/lang/Void";
        objectArray[8] = "4\u000f8`OQ?\u0000)/2D-\u001a+l";
        objectArray[9] = Boolean.TYPE;
        ListItemContent.i[9] = "java/lang/Boolean";
        objectArray[10] = "\u0005f";
        objectArray[11] = "r\u0007fp\\en\u001dd,Fq~\u001e/=Byx\u001bupO`t[t7\u0000gt\u001be1Y>k\u001cd)\u0000Gt\u001be1YFt\u0010v";
        objectArray[12] = "\u0010\u0019Gk)\u0000\u001b\u0016V$H\u000e\u0010\u001dR~";
        objectArray[13] = "]S;>U\u001e\u0003\u0012fp6Y\u000bPZmRO\rPllw^\u000bI\u0001:L\u0018^N{g\u000e\\\\,<kLE\u001f\u0010cx\u0007Sf";
        objectArray[14] = "V\u0006<\u0014(U\u000bDx\u0016JK\r\u0007zr+B\u0013|=Sp\u0011\u000f@c\u0012-_";
        objectArray[15] = "SkIWw\u0018\u000e)\rU\u0015\u000bi-\u0017_\u007f\u0002VwK\u001e$bUuC\u0005u]\u000f)\u0002^\u0015";
        objectArray[16] = "E(F9o-\u0018j\u0002;\r0\u0019\u001e\u001b|g3\u0012\u0019\u0018`f4\u007fo\u0017{j.C0\u00040|W";
        objectArray[17] = "7\u00196r\bf1]0vw6w\u0019,v\u0011!V\u00023v2<n\u00077`wff\u001fiiN2:\u00138\u001b";
        objectArray[18] = "p\u007f4nyn?s)kGl\"\u007f\bn+\u007f/\u0003n7)n>j*j}|O";
        objectArray[19] = "~ \u0013\u0015i,z7\u0018\u0016T7<\r\u001f\u00069,*!xAl8*<\u0011\u00051l8MA@:;6$\u0005\u001dn)Gs\u001c\t)?-uC\u0016hV";
        objectArray[20] = "L\u000f\r|vjH\u0018\u0006\u007fK\u01f5u]\u0007(ql\u001c\u0019V)6\u0010";
        objectArray[21] = "\u0015BP|\\|H\u0000\u0014~>gTc\u0007 SmSU\u0006D\u0000b^E\u0003.\u0006=A\u0004j";
        objectArray[22] = "y\u0013_~4;$Q\u001b|V\u045cCR\t:i3z\u0006U68";
        objectArray[23] = "f,)\u0014\u0010:8mtZsi0/HG\u0017k6/~F2z06\u0013\u0010\t<e1iMKxgS";
        objectArray[24] = "\u0019\u0011DMUs\u0003Ft^Ih&\u001d\u0012Mdy\t\u0015\u0014M$-P\u0014\u0019@Mi\r@\u000b1";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "s'35u}w086Hh'6\u0016?.{\u0010'>4%}'0X)#76;?3t\u0007";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListItemContent.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                ListItemContent.h[n] = clazz = Class.forName(i[n]);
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
        Field field = ListItemContent.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListItemContent.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ListItemContent.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContent.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContent.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContent.c(clazz3, string2, clazz2)) != null) {
                    ListItemContent.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContent.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContent.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContent.f(889339991741453L, 0L);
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
        Method method = ListItemContent.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListItemContent.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ListItemContent.e(l, l2);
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
                clazz3 = ListItemContent.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContent.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContent.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContent.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContent.f(889339991741453L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContent.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContent.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContent.f(889339991741453L, 0L);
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
            if (c == 'n' || c == 'v' || c == '\u00d1' || c == '\u00cb') {
                field = ListItemContent.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListItemContent.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListItemContent.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/ListItemContent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContent.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}


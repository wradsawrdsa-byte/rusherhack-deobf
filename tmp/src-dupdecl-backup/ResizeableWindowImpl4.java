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
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ListItemContent$2;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowImpl4
extends ResizeableWindow {
    private final List<WindowContent> field118;
    private final TabbedView field622;
    private static final long c;
    private static final String[] e;
    private static final String[] p;
    private static final Map q;
    private static final long r;
    private static final Object[] s;
    private static final String[] t;

    public ResizeableWindowImpl4() {
        super(RusherhackImpl26.field571("eaS eeBt"), 200.0, 100.0, 200.0, 150.0);
        block9: {
            boolean bl;
            block11: {
                block10: {
                    ArrayList<Object> arrayList;
                    WindowContent windowContent;
                    Object object;
                    boolean bl2;
                    ArrayList<ContextAction> arrayList2;
                    ResizeableWindowImpl4 c_7431A0;
                    long l;
                    block8: {
                        l = c ^ 0x12F2FBF5E4B8L;
                        c_7431A0 = arrayList2;
                        boolean bl3 = ListItemContent$2.invoke116();
                        long unused0 = 0x420763F696084D81L ^ l;
                        ResizeableWindowImpl4 c_7431A02 = c_7431A0;
                        c_7431A0.field118 = new ArrayList<WindowContent>();
                        ResizeableWindowImpl4 c_7431A03 = c_7431A0;
                        ResizeableWindowImpl4 c_7431A04 = c_7431A0;
                        c_7431A02.field622 = new TabbedView((Window)c_7431A04, c_7431A04.field118);
                        arrayList2 = new ArrayList();
                        bl2 = bl3;
                        long unused1 = 0x73FCA26634FF1327L ^ l;
                        arrayList2.add(new ContextAction("Inner Text", () -> {
                            long l = c ^ 0x2F29922FFFD9L;
                            long unused0 = 0x4F02A440316C697FL ^ l;
                            System.out.println("Test");
                        }));
                        object = new ArrayList();
                        int n = 2 & 5;
                        int n2 = n;
                        while (true) {
                            if (n2 >= (int)r) break;
                            long unused2 = 0x3FF65B8192F3DFD5L ^ l;
                            windowContent = new TextComponent(c_7431A0, "Hello world! " + n);
                            try {
                                arrayList = object;
                                if (!bl2) {
                                    TextComponent textComponent = windowContent;
                                    textComponent.setContextMenu((List<ContextAction>)arrayList2);
                                    arrayList.add(textComponent);
                                    n2 = ++n;
                                    continue;
                                }
                                break block8;
                            }
                            catch (class_151 class_1512) {
                                throw ResizeableWindowImpl4.e(class_1512);
                            }
                        }
                        arrayList = new ArrayList<Object>();
                    }
                    long unused3 = 0x2E8F5F396B957A0DL ^ l;
                    ArrayList<Object> arrayList3 = arrayList;
                    arrayList3.add(new ContextAction(RusherhackImpl26.field571("<enc:6969e079>"), () -> {
                        long l = c ^ 0x191FD41A77B8L;
                        long unused0 = 0x69C6ABA232A692FDL ^ l;
                        System.out.println(RusherhackImpl26.field571("<enc:3d1b97e4>"));
                    }));
                    long unused4 = 0x40EFA319A6F0402L ^ l;
                    windowContent = new ScrollableView("Scrollable Text", c_7431A0, (List<? extends WindowContent>)object);
                    long unused5 = 0x546B57A7B8DBDEBBL ^ l;
                    ResizeableWindowImpl4 c_7431A05 = c_7431A0;
                    ResizeableWindowImpl4 c_7431A06 = c_7431A0;
                    long unused6 = 0x602A36F4503A7BE6L ^ l;
                    arrayList2 = new SimpleView(RusherhackImpl26.field571("<enc:4f63343b>"), c_7431A06, List.of(new TextComponent(c_7431A06, "this is a different tab")));
                    windowContent.setContextMenu((List<ContextAction>)arrayList3);
                    c_7431A0.field118.add(windowContent);
                    c_7431A0.field118.add((WindowContent)((Object)arrayList2));
                    arrayList2 = new ArrayList<ContextAction>();
                    long unused7 = 0x4620B8E529243F10L ^ l;
                    arrayList2.add(new ContextAction(RusherhackImpl26.field571("<enc:6b82196e>"), () -> {
                        long l = c ^ 0x1B9CD788B14L;
                        long unused0 = 0x29AA2FF0C1AEBA57L ^ l;
                        System.out.println("Test");
                    }));
                    long unused8 = 0x57FCF236CD77B214L ^ l;
                    object = new ParagraphComponent(c_7431A0, "this is an example of persistent content");
                    try {
                        try {
                            ((WindowContent)object).setContextMenu((List<ContextAction>)arrayList2);
                            c_7431A0.field118.add((WindowContent)object);
                            long unused9 = 0x539A2AAD40BF07BL ^ l;
                            c_7431A0.field118.add(new ParagraphComponent(c_7431A0, RusherhackImpl26.field571(".#g .;+w&;06>$g5\"w52)3\"%\"3g9(w*63#\"%g#/2g#&5")));
                            if (!Setting.string140()) break block9;
                            if (!bl2) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw ResizeableWindowImpl4.e(class_1513);
                        }
                        bl = false;
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw ResizeableWindowImpl4.e(class_1514);
                    }
                }
                bl = true;
            }
            ListItemContent$2.string83(bl);
        }
    }

    @Override
    public WindowView getRootView() {
        long l = c ^ 0x9B2D5FF223EL;
        return this.field622;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static String f(byte[] byArray) {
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

    private static String d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7854;
        if (p[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl4", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = e[n2].getBytes("ISO-8859-1");
            ResizeableWindowImpl4.p[n2] = ResizeableWindowImpl4.f(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowImpl4.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int K(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (t[n3] != null) {
            return n3;
        }
        Object object = s[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 57;
            case 2 -> 15;
            case 3 -> 3;
            case 4 -> 63;
            case 5 -> 37;
            case 6 -> 48;
            case 7 -> 11;
            case 8 -> 60;
            case 9 -> 25;
            case 10 -> 17;
            case 11 -> 29;
            case 12 -> 50;
            case 13 -> 56;
            case 14 -> 52;
            case 15 -> 47;
            case 16 -> 5;
            case 17 -> 35;
            case 18 -> 0;
            case 19 -> 1;
            case 20 -> 28;
            case 21 -> 30;
            case 22 -> 59;
            case 23 -> 34;
            case 24 -> 6;
            case 25 -> 8;
            case 26 -> 62;
            case 27 -> 7;
            case 28 -> 24;
            case 29 -> 55;
            case 30 -> 13;
            case 31 -> 21;
            case 32 -> 23;
            case 33 -> 40;
            case 34 -> 32;
            case 35 -> 51;
            case 36 -> 10;
            case 37 -> 45;
            case 38 -> 31;
            case 39 -> 16;
            case 40 -> 20;
            case 41 -> 41;
            case 42 -> 18;
            case 43 -> 58;
            case 44 -> 2;
            case 45 -> 19;
            case 46 -> 4;
            case 47 -> 53;
            case 48 -> 61;
            case 49 -> 43;
            case 50 -> 49;
            case 51 -> 9;
            case 52 -> 22;
            case 53 -> 26;
            case 54 -> 42;
            case 55 -> 44;
            case 56 -> 33;
            case 57 -> 12;
            case 58 -> 46;
            case 59 -> 27;
            case 60 -> 54;
            case 61 -> 38;
            case 62 -> 39;
            default -> 36;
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
        ResizeableWindowImpl4.t[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = s;
        s[0] = "i9\u0016sKVlv0`\fQw\u000b\u0014`\u0000^n";
        objectArray[1] = ";I+\u001b7b0F:TJz#A3\u001d";
        objectArray[2] = Void.TYPE;
        ResizeableWindowImpl4.t[2] = "java/lang/Void";
        objectArray[3] = "rgcPL{n}a\fVo~~*\u001dRgx{pPWcmy*\u00bf";
        objectArray[4] = "\u0012`NU}|\u0019o_\u001a\u0000i\u000bu]Y";
        objectArray[5] = "y\u0005HRI\ne\u001fJ\u000eS\u001eu\u001c\u0001\u001fT\rsYZ\bR\u0013eYy\u0019I\f\u007f\u0018A";
        objectArray[6] = "\r~yL|5\u0011d{\u0010f!\u0001g0\u0001b)\u0007bjLg-\u0012`0\u023c";
        objectArray[7] = "\u0011\u000bbBv\u0005\r\u0011`\u001el\u0011\u001d\u0012+\u000fh\u0019\u001b\u0017qBe\u0000\u0017Wp\u0005*\u0007\u0017\u0017a\u0003s^\b\u0010`\u001b*$\u001f\u001bg\t`&\u0017\u001cr";
        objectArray[8] = "J\u0005F\u0000;LV\u001fD\\!XF\u001c\u000fM&K@YRK=ML\u0019F\u0000\u001a\\Q\u0003H@.";
        objectArray[9] = Boolean.TYPE;
        ResizeableWindowImpl4.t[9] = "java/lang/Boolean";
        objectArray[10] = "\u0010&h\u000ey\u001b\u000e.rA\u001b\u0007\t3";
        objectArray[11] = "_\u001dbC%uT\u0012s\fD{_\u0019wV";
        objectArray[12] = "\u00121\u0013y\u0001x\u000e+\u0011%\u001bl\u001e(Z4\u001fd\u0018-\u0000y\u001a`\r/Z\u015f";
        objectArray[13] = "UdW[\u0002\u0017Ud@\u0007\u000e\u0018O/@\u0019\u000e\rH^\u0012@^";
        objectArray[14] = "t+\u0007^eJh1\u0005\u0002\u007f^x2N\u0013{V~7\u0014^vOrw\u0015\u00199Hr7\u0004\u001f`\u0011x6\u000e\u0004rQow7\u0019y[t.#\u001fyK~7\u0014";
        objectArray[15] = ")\u0018BC{(/F\u0014\u0003\u0006\u0515\u0014C\u001c\u000fo)l\u0010\u001f\u0002c\u0014";
        objectArray[16] = "\u001ae\u0007\u0002<\u0011Kq\u0002\rW\u050d&1S\u001d=U_c\u0018\u00170";
        objectArray[17] = "\u0000a!\t}T\u000fz9^\u001fXSm_\\fHC9#[p\u000b\u0005\u0001a\fbX\u0002y2\u000foT?";
        objectArray[18] = " ]u<X?lPy>`\u03e8\u0010\u001e\u007f|\tfhM|q\u0005[)P/~\u0001j~Qz}`";
        objectArray[19] = "i&\nle7%+\u0006n]\u04b3Ye\u0000,4n!6\u0003!8S";
        objectArray[20] = "\u00067-d2=\u0003?0\t(#\u000ba6m6YS7:q30\u0016>7tP`\u001a85ha7\u001bm6\t";
        objectArray[21] = "\u001aejO}\u0000@o&X\u0003B&f+O{\rO#\"B~n\u001fokG`\u0007ZffB\u0003";
        objectArray[22] = "f%)T\u0007Ii>1\u0003eK7EhG\u001cPa9oQ_\u0016Yz7@\u000fN<u,XX,";
        objectArray[23] = "0Si?tvxVf>\u0018\u04ea\n\b2~`\u007fcM;se\u001c3\u0001rv{uv\b\u007fs\u0018";
        objectArray[24] = ";>\u0018F\u000b\u0018{3\u0010\u000bz\u001d},}XJ\u001dm2\u0019]B\u0000";
        objectArray[25] = "G\u0017\u0007\u0005+{\u0016\u0003\u0002\n@\u0157{A\u0003\u001e*g\u001eN\u0018\u0006}";
        objectArray[26] = "5\r\f\u0004?Ad\u0019\t\u000bTR\tU\u0004\u0003hDl\u0018\u0013\b/?8\b\n]/Zu\u001f\u0001\u001aT";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "P:D,^\u001e]iE!a\u0000Tyb\"\u0007\u0007TuU\u0000\f\u001dD\u0005\u0016%\u001f\u0011[`\u0019>\u0007F9<Yz\u001e\u001a\bkX/\u001d{";
    }

    private static Class L(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableWindowImpl4.K(l, l2);
            object = s[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableWindowImpl4.s[n] = clazz = Class.forName(t[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field s(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field t(Class clazz, String string, Class clazz2) {
        Field field = ResizeableWindowImpl4.s(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableWindowImpl4.t(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field M(long l, long l2) {
        int n = ResizeableWindowImpl4.K(l, l2);
        Object object = s[n];
        if (object instanceof String) {
            String string = t[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowImpl4.L(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowImpl4.L(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowImpl4.s(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowImpl4.s[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowImpl4.t(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowImpl4.s[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowImpl4.L(786369197956682L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method s(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method t(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableWindowImpl4.s(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableWindowImpl4.t(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method N(long l, long l2) {
        int n = ResizeableWindowImpl4.K(l, l2);
        Object object = s[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = t[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableWindowImpl4.L(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowImpl4.L(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowImpl4.s(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowImpl4.s[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowImpl4.L(786369197956682L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowImpl4.t(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowImpl4.s[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowImpl4.L(786369197956682L, 0L);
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

    private static MethodHandle j(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'i' || c == 'V' || c == 'R' || c == 'O') {
                field = ResizeableWindowImpl4.M(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowImpl4.N(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object j(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableWindowImpl4.j(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl4.class, "j", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T j(Object... args) { return null; }
}


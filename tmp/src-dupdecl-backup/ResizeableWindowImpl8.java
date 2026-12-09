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
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ListItemContent$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowImpl8
extends ResizeableWindow {
    private final ListView<ListItemContent$2> string95;
    private final TabbedView string119;
    private final ListView$Column string55;
    public final List<ListItemContent$2> method49;
    private final ListView$Column string10;
    private static final long c;
    private static final String[] e;
    private static final String[] p;
    private static final Map q;
    private static final long r;
    private static final Object[] s;
    private static final String[] t;

    @Override
    public WindowView getRootView() {
        long l = c ^ 0x7D7388AB0F93L;
        return this.string119;
    }

    public ResizeableWindowImpl8() {
        super("ListTest", 300.0, 300.0, 300.0, 200.0);
        int n;
        ResizeableWindowImpl8 c_F0113D;
        long l = c ^ 0x5ACE8BB66138L;
        ResizeableWindowImpl8 c_F0113D2 = c_F0113D = this;
        long unused0 = 0x71EB6F962E7706A5L ^ l;
        ResizeableWindowImpl8 c_F0113D3 = c_F0113D;
        c_F0113D2.method49 = new ArrayList<ListItemContent$2>();
        ResizeableWindowImpl8 c_F0113D4 = c_F0113D;
        long unused1 = 0x4B808E361C231659L ^ l;
        ResizeableWindowImpl8 c_F0113D5 = c_F0113D;
        c_F0113D3.string95 = new ListView((String)((Object)ResizeableWindowImpl8.e("G", "ExampleList", (long)6902698606419407217L, (long)l)), (Window)c_F0113D5, ResizeableWindowImpl8.e("\u00b5", (Object)c_F0113D5, (long)6902269670767698793L, (long)l));
        long unused2 = 0xD86606765BD23CAL ^ l;
        c_F0113D2.string55 = ResizeableWindowImpl8.e("\u00b5", (Object)c_F0113D2, (long)6902179032016955155L, (long)l).addColumn(ResizeableWindowImpl8.e("G", "Name", (long)6901840108314864253L, (long)l));
        long unused3 = 0x20212F21A41FD0DL ^ l;
        c_F0113D2.string10 = ResizeableWindowImpl8.e("\u00b5", (Object)c_F0113D2, (long)6902179032016955155L, (long)l).addColumn(ResizeableWindowImpl8.e("G", "Year", (long)6902698606419407217L, (long)l), ResizeableWindowImpl8.e("G", c_360478 -> {
            long l = c ^ 0x6FEEA14D7B73L;
            return c_360478.field418;
        }, (long)6902628270852233025L, (long)l), 0.4);
        int n2 = n = 3 ^ 3;
        while (true) {
            if (n2 >= (int)r) break;
            ResizeableWindowImpl8 c_F0113D6 = c_F0113D;
            ListItemContent$2 c_3604782 = new ListItemContent$2(c_F0113D6, c_F0113D6, (ListView)((Object)ResizeableWindowImpl8.e("\u00b5", (Object)c_F0113D6, (long)6902179032016955155L, (long)l)));
            long unused4 = 0x2320509527A29AE7L ^ l;
            c_3604782.add((String)("Example " + n));
            ResizeableWindowImpl8.e("h", (Object)ResizeableWindowImpl8.e("\u00b5", (Object)c_F0113D, (long)6902269670767698793L, (long)l), (Object)c_3604782, (long)6902213631503638113L, (long)l);
            n2 = ++n;
        }
        ArrayList<WindowContent> arrayList = new ArrayList<WindowContent>();
        ResizeableWindowImpl8.e("h", arrayList, (Object)ResizeableWindowImpl8.e("\u00b5", (Object)c_F0113D, (long)6902179032016955155L, (long)l), (long)6902213631503638113L, (long)l);
        long unused5 = 0x75FE8FF157193A32L ^ l;
        ResizeableWindowImpl8.e("h", arrayList, (Object)new ParagraphComponent(c_F0113D, (String)((Object)ResizeableWindowImpl8.e("G", "This is some persistent content that is rendered below the listview", (long)6901840108314864253L, (long)l))), (long)6902213631503638113L, (long)l);
        ResizeableWindowImpl8 c_F0113D7 = c_F0113D;
        c_F0113D.string119 = new TabbedView((Window)c_F0113D, (List<WindowContent>)arrayList);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7872;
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
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl8", exception);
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
            ResizeableWindowImpl8.p[n2] = ResizeableWindowImpl8.f(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowImpl8.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl8" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 28;
            case 1 -> 39;
            case 2 -> 24;
            case 3 -> 30;
            case 4 -> 19;
            case 5 -> 18;
            case 6 -> 54;
            case 7 -> 51;
            case 8 -> 11;
            case 9 -> 27;
            case 10 -> 46;
            case 11 -> 6;
            case 12 -> 3;
            case 13 -> 17;
            case 14 -> 32;
            case 15 -> 48;
            case 16 -> 26;
            case 17 -> 59;
            case 18 -> 12;
            case 19 -> 37;
            case 20 -> 53;
            case 21 -> 41;
            case 22 -> 0;
            case 23 -> 60;
            case 24 -> 22;
            case 25 -> 23;
            case 26 -> 29;
            case 27 -> 52;
            case 28 -> 16;
            case 29 -> 20;
            case 30 -> 45;
            case 31 -> 38;
            case 32 -> 55;
            case 33 -> 49;
            case 34 -> 1;
            case 35 -> 9;
            case 36 -> 40;
            case 37 -> 14;
            case 38 -> 42;
            case 39 -> 7;
            case 40 -> 34;
            case 41 -> 5;
            case 42 -> 8;
            case 43 -> 44;
            case 44 -> 33;
            case 45 -> 10;
            case 46 -> 56;
            case 47 -> 35;
            case 48 -> 13;
            case 49 -> 4;
            case 50 -> 25;
            case 51 -> 21;
            case 52 -> 50;
            case 53 -> 36;
            case 54 -> 61;
            case 55 -> 31;
            case 56 -> 63;
            case 57 -> 58;
            case 58 -> 47;
            case 59 -> 57;
            case 60 -> 62;
            case 61 -> 43;
            case 62 -> 2;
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
        ResizeableWindowImpl8.t[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = s;
        s[0] = "\u0001A\u0003\r T\u001d[\u0001Q:@\rXJ@>H\u000b]\u0010\r;L\u001e_J\u012b";
        objectArray[1] = Integer.TYPE;
        ResizeableWindowImpl8.t[1] = "java/lang/Integer";
        objectArray[2] = "\u0010\u0011\u0014u!\u0012\f\u000b\u0016);\u0006\u001c\b]8?\u000e\u001a\r\u0007u:\n\u000f\u000f]\u027c";
        objectArray[3] = "-8\u001a&m31\"\u0018zw'!!Sks/'$\t&~6+d\ba11+$\u0019ghh4#\u0018\u007f1\n+9\t^v#5";
        objectArray[4] = "Ne0)BYEj!f?AVm(/";
        objectArray[5] = "I\u001d\u000fyp[U\u0007\r%jOE\u0004F4nGC\u0001\u001cyc^OA\u001d>,YO\u0001\f8u\u0000P\u0006\r ,bO\u001c\u001c\u0001kKQK+8n[K\u0001";
        objectArray[6] = "\u0010TG(K.\u000e\\]g)2\tA";
        objectArray[7] = "@wO/E.Kx^`$ @sZ:";
        objectArray[8] = Boolean.TYPE;
        ResizeableWindowImpl8.t[8] = "java/lang/Boolean";
        objectArray[9] = "D'Z;eOZ/@t\bUC6M(*NA4";
        objectArray[10] = Double.TYPE;
        ResizeableWindowImpl8.t[10] = "java/lang/Double";
        objectArray[11] = "\u000fdH4-p\u0013~Jh7d\u0003}\u0001y3l\u0005x[4>u\t8Zn6i\u00138@x5`\u0003b\\4\u000fi\u0001oJh\u0012`\u0013eN}:";
        objectArray[12] = "\u001dU\u0007H-\u001c\u0001O\u0005\u00147\b\u0011LN\u00050\u001b\u0017\t\u000e\t+\u0000\u0014N\u0003\u0007+\u0000\u001dIN\u0012&\u0019\u0017\t.\t+\u0000\u0014N\u0003\u0007+\u0000\u001dI";
        objectArray[13] = "\u0017-5B(p\t%/\r`p\u0013/7JikS\u0018,jhq;9-@rl\u0012\"";
        objectArray[14] = "]^L%1\u0011ADNy+\u0005QG\u0005h/\rWB_%\"\u0014[\u0002^bm\u0013[BOd4JDEN|m0SNIn'2[I\\";
        objectArray[15] = "X.5fg*Om2\u000f\u03f6\u0012\u0007h<pn.]k'5";
        objectArray[16] = "L\fS;5RH\u000b\r}K\u0437v\u000f^=._LS\fzu";
        objectArray[17] = ":\bG F\u0005fZ\u0000{!Vl\u000er\"EBe\u00049\u007fZ\\:XB:K\u0003`b\u0002;AFm\u001f_#@S\u0000";
        objectArray[18] = "Vc\u00175\u001dtRdIsc\u048blfN|\u0004z\u0002b\u0014p\u000e";
        objectArray[19] = "N{{#\u0006uJ!w)br\u001e)JyZ\"\u0002>0-\u0001q\u0018Ew\"\u0004tC\"7|\u0005#r";
        objectArray[20] = "IA$-^JFSt}0Yy\u000b3/\nO\u0002N\"pPuCJ+v\n\u000e\u0006[t,0";
        objectArray[21] = "3\\W\u0014Xm$\u001fP}\u0519Uo]_G\u000e.*L\u0000\u001d";
        objectArray[22] = "\u0003AfU={\u0007F8\u0013C\u046b9\u0011>L,lP\u001aeR{";
        objectArray[23] = "H\u0011!\u0007JL\u0014Cf\\-\u001f\u001e\u0017\u0014\u0005I\u000b\u0017\u001d_XV\u0015HA$\u001dGJ\u0012{a\u0018\\\u000eN\u0017c[O\u001brDo\rA\u0007\r\u0016bY\u0015vI\u0005?\u001b@\u000b\u0014\u001d>\u000e-";
        objectArray[24] = "\u001dS)P$FH\u001b.\u0010B\r\"\u0011oJx\u001bYT~\u0015\"!\u0018Pw\u0013xZ]A(IB";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "?\u000fg\u000bh3=Lt\u001eT4f\u0010n\u001a.>g\u001aW\u0015(_0\u0010sM43z\u001f{\u001aTa{\u0004nO8c8\u0017{s";
    }

    private static Class L(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableWindowImpl8.K(l, l2);
            object = s[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableWindowImpl8.s[n] = clazz = Class.forName(t[n]);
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
        Field field = ResizeableWindowImpl8.s(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableWindowImpl8.t(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field M(long l, long l2) {
        int n = ResizeableWindowImpl8.K(l, l2);
        Object object = s[n];
        if (object instanceof String) {
            String string = t[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowImpl8.L(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowImpl8.L(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowImpl8.s(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowImpl8.s[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowImpl8.t(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowImpl8.s[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowImpl8.L(507951720218711L, 0L);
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
        Method method = ResizeableWindowImpl8.s(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableWindowImpl8.t(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method N(long l, long l2) {
        int n = ResizeableWindowImpl8.K(l, l2);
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
                clazz3 = ResizeableWindowImpl8.L(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowImpl8.L(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowImpl8.s(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowImpl8.s[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowImpl8.L(507951720218711L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowImpl8.t(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowImpl8.s[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowImpl8.L(507951720218711L, 0L);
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
            if (c == '\u00b5' || c == '\u00f0' || c == '\u00f8' || c == '\u00cd') {
                field = ResizeableWindowImpl8.M(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowImpl8.N(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ResizeableWindowImpl8.j(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl8.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl8.class, "j", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T add(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T j(Object... args) { return null; }
}


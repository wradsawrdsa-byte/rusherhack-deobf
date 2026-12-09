/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public abstract class AbstractCommand
implements IFeature,
IHideable {
    private final List<AbstractCommand> field635;
    private final List<String> Y;
    private final AbstractCommand field394;
    private final String field267;
    private final String field249;
    private static String[] field293;
    private static final long e;
    private static final String f;
    private static final Object[] s;
    private static final String[] t;

    public AbstractCommand getParent() {
        long l = e ^ 0x336812CDBBD0L;
        return this.field394;
    }

    public List<AbstractCommand> getSubCommands() {
        long l = e ^ 0x33A776356ACL;
        return this.field635;
    }

    @Override
    public String getReferenceKey() {
        long l = e ^ 0x36BCE8775E8CL;
        return f + IFeature.super.getReferenceKey();
    }

    @Override
    public String getDescription() {
        long l = e ^ 0x66A28403045EL;
        return this.field267;
    }

    @Override
    public boolean isHidden() {
        return (2 & 5) != 0;
    }

    public void addAliases(String ... stringArray) {
        long l = e ^ 0x618CDE01B8BBL;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.Y.addAll((Collection)((Object)AbstractCommand.e("r", (Object)stringArray3, (long)7706869652000465865L, (long)l)));
    }

    @Override
    public String getDisplayName() {
        long l = e ^ 0x39FF73BC2920L;
        return StringUtils.toTitleCase(this.field249);
    }

    @Override
    public String getName() {
        long l = e ^ 0x457167A64F60L;
        return this.field249;
    }

    public AbstractCommand(AbstractCommand abstractCommand, String object, String string) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = e ^ 0x7FAF67C50L;
                    AbstractCommand abstractCommand2 = object2;
                    Object object2 = object;
                    object = abstractCommand2;
                    String[] stringArray = AbstractCommand.field174();
                    Object object3 = object;
                    object();
                    Object object4 = object;
                    ((AbstractCommand)object).Y = new ArrayList<String>();
                    Object object5 = object;
                    ((AbstractCommand)object4).field635 = new ArrayList<AbstractCommand>();
                    ((AbstractCommand)object3).field394 = abstractCommand;
                    ((AbstractCommand)object3).field249 = object2;
                    ((AbstractCommand)object).field267 = string;
                    String[] stringArray2 = new String[2 ^ 3];
                    stringArray2[2 & 5] = object2;
                    AbstractCommand.e("\u00a3", (Object)object, (Object)stringArray2, (long)-5900757936596880982L, (long)l);
                    String[] stringArray3 = stringArray;
                    try {
                        try {
                            if (stringArray3 == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw AbstractCommand.b(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw AbstractCommand.b(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public void registerSubCommand(AbstractCommand abstractCommand) {
        long l = e ^ 0x162FC39B7438L;
        AbstractCommand abstractCommand2 = abstractCommand3;
        AbstractCommand abstractCommand3 = abstractCommand;
        abstractCommand = abstractCommand2;
        abstractCommand.field635.add(abstractCommand3);
    }

    @Override
    public String[] getAliases() {
        long l = e ^ 0x6CF4BE286AC1L;
        return (String[])AbstractCommand.e("\u00a3", this.Y, (Object)new String[5 >> 3], (long)-5152098574053907588L, (long)l);
    }

    public AbstractCommand(String string, String object) {
        AbstractCommand abstractCommand = object2;
        Object object2 = object;
        object = abstractCommand;
    }

    public static void field240(String[] stringArray) {
        field293 = stringArray;
    }

    public static String[] field174() {
        return field293;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = RusherhackImpl47.a(7495566670075150454L, -7716620350465209286L, MethodHandles.lookup().lookupClass()).a(216301121983887L);
        long l = e ^ 0x41CDEDB04F2L;
        s = new Object[33];
        t = new String[33];
        AbstractCommand.b();
        if (AbstractCommand.field174() != null) {
            AbstractCommand.e("r", (Object)new String[3], (long)-2972409075487897698L, (long)l);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0089\u00c5\u009a\u0082#\u00b3^\u00de\u00a7P;;U\u00c4\u00d2\u0081\u00b2_\u0000n\u00c8\u00a3\u00c2\u0092".getBytes("ISO-8859-1"));
                f = AbstractCommand.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static int e(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 11;
            case 2 -> 3;
            case 3 -> 9;
            case 4 -> 51;
            case 5 -> 36;
            case 6 -> 19;
            case 7 -> 55;
            case 8 -> 46;
            case 9 -> 23;
            case 10 -> 25;
            case 11 -> 29;
            case 12 -> 1;
            case 13 -> 22;
            case 14 -> 7;
            case 15 -> 14;
            case 16 -> 21;
            case 17 -> 40;
            case 18 -> 58;
            case 19 -> 60;
            case 20 -> 53;
            case 21 -> 20;
            case 22 -> 37;
            case 23 -> 35;
            case 24 -> 0;
            case 25 -> 24;
            case 26 -> 16;
            case 27 -> 28;
            case 28 -> 38;
            case 29 -> 17;
            case 30 -> 6;
            case 31 -> 50;
            case 32 -> 62;
            case 33 -> 44;
            case 34 -> 39;
            case 35 -> 61;
            case 36 -> 41;
            case 37 -> 8;
            case 38 -> 30;
            case 39 -> 33;
            case 40 -> 12;
            case 41 -> 42;
            case 42 -> 52;
            case 43 -> 48;
            case 44 -> 31;
            case 45 -> 10;
            case 46 -> 4;
            case 47 -> 27;
            case 48 -> 13;
            case 49 -> 54;
            case 50 -> 2;
            case 51 -> 32;
            case 52 -> 26;
            case 53 -> 57;
            case 54 -> 47;
            case 55 -> 45;
            case 56 -> 43;
            case 57 -> 63;
            case 58 -> 15;
            case 59 -> 56;
            case 60 -> 49;
            case 61 -> 59;
            case 62 -> 18;
            default -> 34;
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
        AbstractCommand.t[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = s;
        s[0] = "\u0010 !)4s\f:#u.g\u001c9hd)t\u001a|5b2r\u0016<!)\u0015c\u000b&/i!";
        objectArray[1] = Boolean.TYPE;
        AbstractCommand.t[1] = "java/lang/Boolean";
        objectArray[2] = "3|y\t^X/f{UDL?e0DC_9 }HA@=`z\tmO/zlFOY\u001fasJMC8";
        objectArray[3] = "9N}6?fLnv9.)1ve>'`Y";
        objectArray[4] = Void.TYPE;
        AbstractCommand.t[4] = "java/lang/Void";
        objectArray[5] = "STfgr%&tmhcj[l~oj#3";
        objectArray[6] = "y\u0003\u0010\fW}y\u0003\u0007P[rcH\u0007N[gd9U\u0017\u000b";
        objectArray[7] = "k\u0006b\f\u000b\u0018\u001e&i\u0003\u001aWc>z\u0004\u0013\u001e\u000b";
        objectArray[8] = "&\u0004_%3L-\u000bNjNT>\fG#";
        objectArray[9] = "`Gp\u0006KC~OjI)_yR";
        objectArray[10] = "C\u001a;nR-H\u0015*!3#C\u001e.{";
        objectArray[11] = "LC~!2p9cu.#?Xm~%'e,";
        objectArray[12] = "1\u001e'A'&D>,N6i%0'E23Q";
        objectArray[13] = "}\u0018\u0016HZic\u0010\f\u00075ne\u0018\u0019Z";
        objectArray[14] = "_,;X\u001a2*\f0W\u000b}K\u0002;\\\u000f'?";
        objectArray[15] = "<%D\u0012\"E\"-^]O_:(W\u0010xY9*";
        objectArray[16] = "Xc(~9kDy*\"#\u007fTza3$lR?:$\"rD?\u001c$9wYv\u001a$\"rD";
        objectArray[17] = "$\f\u007f}2BxW=\u001f\u0502=}Q*c8[tV5b\u0003";
        objectArray[18] = "7:.\u0012\u001dF13wPs\u025a\u000een\u0005\u000e\u001fi=!\u0012\u0002v52{\u0000\u000bFv h\u000bs";
        objectArray[19] = "\\>+F)d\u0006(/\u0005Qs\u000e9DE3f\u00062&\u0007)\u007f\u001eU}F<fY3tA#gb";
        objectArray[20] = "\u007f3\\8N$y:\u0005z }*<+ A}==\u0019D\u001cj--\u000b#D%:!b\u007fK\u007f((R<Yl#P";
        objectArray[21] = "\"09R\u001dF$9`\u0010s\u01cb\u001boyE\u000e\u001f|76R\u0002v";
        objectArray[22] = "\u0011tU*2\u001a\u0017}\fh\\\u0214(*\b4:@\u0017|U&,";
        objectArray[23] = "No\u0006m\u0011xHf_/\u007f\u0019w2S~C0\thEz\u0000";
        objectArray[24] = "(\u0000/8_1.\tvz1\u0259\u0011^r&Wk.\b/4A";
        objectArray[25] = "LDEhMACXQhuG\u0006eKr\t.L[AuOB\u0017H\u0012wu\u0010\u0016N\u0016q\u000bJ\u0000JU\t";
        objectArray[26] = "\u0007{r3lD\nos'\u0015E\nC\"1qT&v8 \u0015\u0004\u000e}%'*RSo3M(Z\u000fy)r~\u0007\u001doC";
        objectArray[27] = "&\u001a>R\u0015[|\f:\u0011mLt\u001d\u0018\n\t%q\tmR\u0014Ye\f/\u001em\u001c$\u001c-U\u000b\u0015#\u0003,n";
        objectArray[28] = "H\u0010^%vn\u0014K\u001cG\u01a3\u0011\u0011M\u000b;|w\u0018J\u0014:G*C\u001a\b?wiQ\t\u0003G";
        objectArray[29] = "\u000f\u0006CJ\t2\t\u000f\u001a\bg\u03dc6\\\u001e\b\u001bl\u0006Z\u0017QY";
        objectArray[30] = "S9\r\u0007o`U0TE\u0001:jfVE8m\b>\t\u0018fPV?\rB<2\u000e`P\u001c\u0001";
        objectArray[31] = "V\tE)Y*P\u0000\u001ck7\u0592oT\u0010:\u000bb\u0011\u000e\u0006>H";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "I\u001f\u00040t7\u0013\t\u0000s\f5\u0010=\u0011ve8wE\u0011gps\u001b\u001e\u00024rIF\u000e\u0000p6%\u001d\u001dSr\f";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AbstractCommand.e(l, l2);
            object = s[n];
            try {
                if (!(object instanceof String)) break block2;
                AbstractCommand.s[n] = clazz = Class.forName(t[n]);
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
        Field field = AbstractCommand.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AbstractCommand.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = AbstractCommand.e(l, l2);
        Object object = s[n];
        if (object instanceof String) {
            String string = t[n];
            int n2 = string.indexOf(8);
            Class clazz = AbstractCommand.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AbstractCommand.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AbstractCommand.c(clazz3, string2, clazz2)) != null) {
                    AbstractCommand.s[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AbstractCommand.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AbstractCommand.s[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AbstractCommand.f(766840542642245L, 0L);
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
        Method method = AbstractCommand.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AbstractCommand.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = AbstractCommand.e(l, l2);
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
                clazz3 = AbstractCommand.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AbstractCommand.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AbstractCommand.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        AbstractCommand.s[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AbstractCommand.f(766840542642245L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AbstractCommand.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AbstractCommand.s[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AbstractCommand.f(766840542642245L, 0L);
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
            if (c == '\u00c0' || c == '\u00da' || c == 'H' || c == '\u00a5') {
                field = AbstractCommand.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AbstractCommand.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AbstractCommand.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/AbstractCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AbstractCommand.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}


/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.processing;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.argument.parser.impl.BooleanArg;
import org.rusherhack.core.command.argument.parser.impl.ColorArg;
import org.rusherhack.core.command.argument.parser.impl.DoubleArg;
import org.rusherhack.core.command.argument.parser.impl.EnumArg;
import org.rusherhack.core.command.argument.parser.impl.IntegerArg;
import org.rusherhack.core.command.argument.parser.impl.StringArg;
import org.rusherhack.core.command.argument.parser.impl.StringCapturerArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.command.processing.ICommandProcessor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessor
implements ICommandProcessor {
    private final Map<Predicate<Class<?>>, IArg<?>> field172;
    private static final long a = RusherhackImpl47.a(-6863243243380401513L, -4254252515051875717L, MethodHandles.lookup().lookupClass()).a(103109788539985L);
    private static final Object[] b = new Object[42];
    private static final String[] c = new String[42];

    public CommandProcessor() {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x141A149B2092L;
                    Setting[] settingArray = CommandProcessingSink.field628();
                    CommandProcessor commandProcessor = this;
                    CommandProcessor commandProcessor2 = this;
                    CommandProcessor commandProcessor3 = this;
                    CommandProcessor commandProcessor4 = this;
                    commandProcessor3.field172 = new HashMap();
                    commandProcessor3.addArgumentParser(Boolean.class, (IArg<?>)((Object)((Class)((Object)new BooleanArg()))));
                    commandProcessor3.addArgumentParser(Boolean.TYPE, (IArg<?>)((Object)((Class)((Object)new BooleanArg()))));
                    commandProcessor2.addArgumentParser(Double.class, (IArg<?>)((Object)((Class)((Object)new DoubleArg()))));
                    commandProcessor2.addArgumentParser(Double.TYPE, (IArg<?>)((Object)((Class)((Object)new DoubleArg()))));
                    commandProcessor2.addArgumentParser(Integer.class, (IArg<?>)((Object)((Class)((Object)new IntegerArg()))));
                    commandProcessor.addArgumentParser(Integer.TYPE, (IArg<?>)((Object)((Class)((Object)new IntegerArg()))));
                    commandProcessor.addArgumentParser(String.class, (IArg<?>)((Object)((Class)((Object)new StringArg()))));
                    commandProcessor.addArgumentParser(Class::isEnum, (IArg<?>)((Object)((Predicate)((Object)new EnumArg()))));
                    Setting[] settingArray2 = settingArray;
                    try {
                        try {
                            CommandProcessor commandProcessor5 = this;
                            commandProcessor5.addArgumentParser(Color.class, (IArg<?>)((Object)((Class)((Object)new ColorArg()))));
                            commandProcessor5.addArgumentParser(StringCapture.class, (IArg<?>)((Object)((Class)((Object)new StringCapturerArg()))));
                            if (settingArray2 == null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw CommandProcessor.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw CommandProcessor.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public void addArgumentParser(Predicate<Class<?>> predicate, IArg<?> object) {
        long l = a ^ 0xADB2FCDA6F5L;
        CommandProcessor commandProcessor = object2;
        Object object2 = object;
        object = commandProcessor;
        ((CommandProcessor)object).field172.put(predicate, (IArg<?>)object2);
    }

    @Override
    public void addArgumentParser(Class<?> clazz, IArg<?> object) {
        long l = a ^ 0x206017637149L;
        CommandProcessor commandProcessor = object2;
        Object object2 = object;
        object = commandProcessor;
        ((CommandProcessor)object).field172.put((Predicate<Class<?>>)((Predicate<Class>)clazz2 -> {
            Class clazz3 = clazz;
            clazz = clazz2;
            clazz2 = clazz3;
            return clazz.equals(clazz2);
        }), (IArg<?>)object2);
    }

    public CommandProcessingSink processCommand(CommandManager object, String object2) {
        long l = a ^ 0x3AF5165A73E5L;
        CommandProcessor commandProcessor = object3;
        Object object3 = object2;
        object2 = commandProcessor;
        object = new CommandProcessingSink((CommandManager)object, (CommandProcessor)object2);
        Object object4 = object3 = CommandProcessor.a("\u00d8", (Object)CommandProcessor.a("Q", (Object)object3, (boolean)((3 >> 1)) != 0, (long)1342601922036721495L, (long)l), (long)1342344795932011175L, (long)l);
        while (CommandProcessor.a("\u00d8", (Object)object4, (long)1346532315192936660L, (long)l) != false) {
            String string = (String)((Object)CommandProcessor.a("\u00d8", (Object)object3, (long)1342094161145574418L, (long)l));
            object4 = object3;
            object.accept(string);
        }
        return object;
    }

    @Override
    public IArg<?> getArgumentParser(Class<?> clazz) {
        block2: {
            Object object;
            long l = a ^ 0x2052BCEC2EE4L;
            CommandProcessor commandProcessor = iterator;
            Iterator<Map.Entry<Predicate<Class<?>>, IArg<?>>> iterator = commandProcessor.field172.entrySet().iterator();
            Setting[] settingArray = CommandProcessingSink.field628();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                Map.Entry entry = (Map.Entry)iterator.next();
                object = entry.getKey();
                do {
                    if (!((Predicate)object).test(clazz)) continue block0;
                    object = (IArg)entry.getValue();
                } while (settingArray != null);
                break;
            }
            return object;
        }
        return null;
    }

    static {
        CommandProcessor.a();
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
            case 0 -> 9;
            case 1 -> 37;
            case 2 -> 36;
            case 3 -> 0;
            case 4 -> 4;
            case 5 -> 39;
            case 6 -> 40;
            case 7 -> 27;
            case 8 -> 3;
            case 9 -> 42;
            case 10 -> 12;
            case 11 -> 45;
            case 12 -> 26;
            case 13 -> 33;
            case 14 -> 24;
            case 15 -> 15;
            case 16 -> 61;
            case 17 -> 34;
            case 18 -> 51;
            case 19 -> 7;
            case 20 -> 52;
            case 21 -> 41;
            case 22 -> 54;
            case 23 -> 2;
            case 24 -> 55;
            case 25 -> 13;
            case 26 -> 53;
            case 27 -> 5;
            case 28 -> 10;
            case 29 -> 50;
            case 30 -> 62;
            case 31 -> 38;
            case 32 -> 43;
            case 33 -> 11;
            case 34 -> 58;
            case 35 -> 63;
            case 36 -> 29;
            case 37 -> 6;
            case 38 -> 44;
            case 39 -> 28;
            case 40 -> 14;
            case 41 -> 25;
            case 42 -> 1;
            case 43 -> 23;
            case 44 -> 22;
            case 45 -> 49;
            case 46 -> 32;
            case 47 -> 19;
            case 48 -> 57;
            case 49 -> 30;
            case 50 -> 18;
            case 51 -> 59;
            case 52 -> 46;
            case 53 -> 56;
            case 54 -> 60;
            case 55 -> 31;
            case 56 -> 8;
            case 57 -> 48;
            case 58 -> 16;
            case 59 -> 20;
            case 60 -> 35;
            case 61 -> 47;
            case 62 -> 17;
            default -> 21;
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
        CommandProcessor.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\f2]jLO\u0012:G%/[\u0016";
        objectArray[1] = "N{qb-SEt`-L]N\u007fdw";
        objectArray[2] = "j\u001c=\t!Qv\u0006?U;Ef\u0005tD<V`@9H>Id\u0000>\t#Vj\r?T Mk\ttd<Ih\u000f4C\u0003Vj\r?T Kw";
        objectArray[3] = "|\u00186H$\u0011b\u0010,\u0007G\u0005f]\u0005G~\u0016o";
        objectArray[4] = " \u0003y)c#>\u000bcf\u001e3>";
        objectArray[5] = "!c\u000b[W\u0000?k\u0011\u00140\u0001.p\u001cN\u0016\u0007";
        objectArray[6] = Boolean.TYPE;
        CommandProcessor.c[6] = "java/lang/Boolean";
        objectArray[7] = "\\m]:ce@w_fyqPt\u0014w~bV1Y{|}Rq^:ab\\|_gby]x\u0014W~}^~TpAb\\|_gby]xi}\u007f{";
        objectArray[8] = "\u0011qy\u0012qB8He\bs\u001e\"\\u\u000b8\u000f%OsNe\t>I\u007f\u000eqB\u0019Xb\u0014\u007f\u0002-\u0006";
        objectArray[9] = "HE\u0001\u0015\u007f\u0006VM\u001bZ7\u0006LG\u0003\u001d>\u001d\ft\u0005\u00115\u001aAE\u0003\u0011";
        objectArray[10] = "sM!'K!xB0h69kE9!";
        objectArray[11] = Void.TYPE;
        CommandProcessor.c[11] = "java/lang/Void";
        objectArray[12] = "\u0006\u001cK~qm\u001a\u0006I\"ky\n\u0005\u00023lj\f@O?nu\b\u0000H~@w\u0004\u0003M>gM\u001d\u0007@#";
        objectArray[13] = "iYLKZtwQV\u00048hpL";
        objectArray[14] = "Q_UV\r]Q_B\n\u0001RK\u0014B\u0014\u0001GLe\u0010MQ";
        objectArray[15] = "Yb1a\n}Ex3=\u0010iU{x,\u0017zS>%*\f|_~1a+mBd?!\u001f";
        objectArray[16] = "\u001c\u0018\u000bm?A\u0017\u0017\u001a\"UB\u0003\u001b\u0011i";
        objectArray[17] = "\u0019n~?1}\u0012aop\\}\u0012|{";
        objectArray[18] = "K\u0019)*'i@\u00168e@kU\u001d8.{";
        objectArray[19] = "l&\u0018f\r\u0004g)\t)a\u0007i+\u000bfM";
        objectArray[20] = ")U-\u000e\u0007-5O/R\u001d9%LdC\u001a*#\t)O\u00185'I.\u000e\u0014*!R'E\u001b,hW+R\u0006=4\t\u0003a\u0007?";
        objectArray[21] = "39$X$u`\u007f/BT~d<\u0003W0ld@$\u0002/lx&>W7\u0011";
        objectArray[22] = "$SAxCNjO\u0016\u0005RPi1Q9QPdWKlI-l\rSx[KvXK\u0005S\u0011nLYcIDv1";
        objectArray[23] = "$\b\u0011\u001e#Vv\u001d\u001eAS\u0006\u001d\u000fH\u0013#\b \u0007K\u00131otY\u001a\u000e4R|Z\u001a\u001cS";
        objectArray[24] = "FS{k}o\u0016\u0010>2\u001bg\u0010\u0003nvg\u000eD\u00039|q3\u001fXbs\u001b1\u0003\r|ra2\u0011Ra\u000e";
        objectArray[25] = "\u001fKF\u0011\rd\fRE\t\u007f\u03c1v\u0005X\bG|\u001d]\u0019\u001b\u001b\u001a";
        objectArray[26] = "64m\u007f;!x(:\u0002?${,uY?>\u0007m<sh>elgi>B";
        objectArray[27] = "d\tI>Z@hRM7'D.\fH8\\G\u001d\u0011L(BQ2\u0017XU\u0018Wn\u0019IhC\f5\u0016#i_Cl\rH1\u001eP0k\u0012eCBjRDn\u001cQT";
        objectArray[28] = "\u0005M`KvMGP<RIGS_x40\u001dERuR*H]/";
        objectArray[29] = "|\u0000$f6j.\u0015+9F\u01e9E_ o;:&\u0011<8";
        objectArray[30] = "#\u001e\"6\n\u0002)Jnihd\u0018-\u0013T\u0002F,\u0013bn\u0018\br\u0012";
        objectArray[31] = "\u001b\u0015\u0016S\u0003tM\u001eI@=,VH\bDA*P%IOY2\u0015I\u000bR\u0005+*";
        objectArray[32] = "Y?I0`-\nyB*\u0010&\u000e:s;aI\u001azK+a/\u0000/SV";
        objectArray[33] = "I\f\u0006|O0Z\u0015\u0005d=\u01aa B\u0018e\u0005(K\u001aYvYN\u001f\u0006\u0005eA4\u001c\u0014Zx=";
        objectArray[34] = "G*\u0010oFEV(\u000f&/'}\u0014/_E\u0005I*^e_K\u0017+";
        objectArray[35] = "\u0019=p@\u001b\u000f[ ,Y$\u0003K$RRT\u001f\"cl@\u001c\u0005I;-S@c";
        objectArray[36] = "\u0010vQM\u0003&\u0011-K\u001b\u007f%W#Z\u001e\u0003#QN\u001b\u0015\u001b;\u0014\"Y\bG\"+";
        objectArray[37] = "_\u0004}Ik4\u000fG8\u0010\r\u052eb\u0001;OwhSY5GnU";
        objectArray[38] = "d\u0000f5\u0014s4\fr=y37\u001ajY\u0000s!\u001cg?\u001a&9a*!\u0006w<\nr`\u0015+Z";
        objectArray[39] = "V\r.p CS\u000br*\u0010ok.Z\u0013zM_\u0010+)`\u0003\u0001\u0011";
        objectArray[40] = "&2\u0002##\u0003t'\r|SSs0-9<Gz1\u0002?\u000bSe'\t9S\u0004~,\b.oTr8\u0000C>Vq<\u0000y._&ed|+_` \u001e\u007f9\u0000}\\";
        Object[] objectArray2 = objectArray;
        objectArray[41] = ";\u0004(\u0014c6i\u0011'K\u0013fn\u0006\u0007\u000e|rg\u0007(\bKfx\u0011#\u000e\u0013e|\u000f(H)\u007f2Q)t~cl\n*Nnj;SNKkj}\u00164Hy5`j";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandProcessor.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandProcessor.b[n] = clazz = Class.forName(c[n]);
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
        Field field = CommandProcessor.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandProcessor.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandProcessor.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandProcessor.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandProcessor.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandProcessor.a(clazz3, string2, clazz2)) != null) {
                    CommandProcessor.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandProcessor.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandProcessor.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandProcessor.b(73725136347260L, 0L);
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
        Method method = CommandProcessor.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandProcessor.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandProcessor.a(l, l2);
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
                clazz3 = CommandProcessor.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandProcessor.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandProcessor.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandProcessor.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandProcessor.b(73725136347260L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandProcessor.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandProcessor.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandProcessor.b(73725136347260L, 0L);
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
            if (c == '\u00c1' || c == '\u00c6' || c == '\u00e2' || c == '\u00e8') {
                field = CommandProcessor.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandProcessor.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandProcessor.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandProcessor.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}


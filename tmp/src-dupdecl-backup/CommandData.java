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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class CommandData
implements INamed {
    private final String[] string156;
    private final List<CommandData$MethodData> field298;
    private CommandData field394;
    private final List<CommandData> invoke20;
    private final AbstractCommand string157;
    private final String field243;
    private static final long a = RusherhackImpl47.a(-5705427408335788907L, -4936691029814348226L, MethodHandles.lookup().lookupClass()).a(95484114465443L);
    private static final Object[] b = new Object[35];
    private static final String[] c = new String[35];

    public List<CommandData> getSubCommands() {
        long l = a ^ 0x49AE149CFD20L;
        return this.invoke20;
    }

    @Override
    public String getName() {
        long l = a ^ 0x4CE9C6ADCC16L;
        return this.field243;
    }

    public CommandData(AbstractCommand iNamed) {
        super((AbstractCommand)commandData, ((AbstractCommand)iNamed2).getName().toLowerCase(), ((AbstractCommand)commandData).getAliases());
        CommandData commandData = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = commandData;
        INamed iNamed3 = iNamed2;
    }

    public List<CommandData$MethodData> getMethods() {
        long l = a ^ 0x8CFCD601391L;
        return this.field298;
    }

    public void addMethod(Method method, List<CommandData$ArgumentData> object) {
        long l = a ^ 0x7045263C590BL;
        CommandData commandData = object2;
        Object object2 = object;
        Object object3 = object = commandData;
        ((CommandData)object3).field298.add(new CommandData$MethodData(method, (List<CommandData$ArgumentData>)object2));
        ((CommandData)object3).field298.sort(Comparator.comparingInt(commandData$MethodData -> {
            long l = a ^ 0x38AAEF4BD578L;
            return commandData$MethodData.invoke83.size();
        }));
    }

    @Override
    public String[] getAliases() {
        long l = a ^ 0x656C1F23E9B7L;
        return this.string156;
    }

    public CommandData findSubCommand(String string) {
        block11: {
            CommandData commandData;
            long l = a ^ 0x60CBDF8B9325L;
            CommandData commandData2 = this;
            Iterator<CommandData> iterator = commandData2.invoke20.iterator();
            String[] stringArray = AbstractCommand.field174();
            block8: while (true) {
                if (!iterator.hasNext()) break block11;
                commandData = iterator.next();
                do {
                    int n;
                    block12: {
                        String[] stringArray2 = commandData.getAliases();
                        int n2 = stringArray2.length;
                        n = 3 >> 2;
                        while (true) {
                            int n3;
                            block13: {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (n >= n2) break;
                                                n = stringArray2[n3].equalsIgnoreCase(string) ? 1 : 0;
                                                if (stringArray != null) break block12;
                                            }
                                            catch (class_151 class_1512) {
                                                throw CommandData.a(class_1512);
                                            }
                                            if (stringArray != null) continue;
                                        }
                                        catch (class_151 class_1513) {
                                            throw CommandData.a(class_1513);
                                        }
                                        if (n == 0) break block13;
                                    }
                                    catch (class_151 class_1514) {
                                        throw CommandData.a(class_1514);
                                    }
                                    return this;
                                }
                                catch (class_151 class_1515) {
                                    throw CommandData.a(class_1515);
                                }
                            }
                            n = ++n3;
                        }
                        n = this.getName().equalsIgnoreCase(string) ? 1 : 0;
                    }
                    if (n == 0) continue block8;
                    commandData = this;
                } while (stringArray != null);
                break;
            }
            return commandData;
        }
        return null;
    }

    public void setParent(CommandData commandData) {
        long l = a ^ 0x969C8D207D1L;
        CommandData commandData2 = commandData3;
        CommandData commandData3 = commandData;
        commandData = commandData2;
        commandData.field394 = commandData3;
    }

    public AbstractCommand getCommand() {
        long l = a ^ 0x5BC025040935L;
        return this.string157;
    }

    public CommandData(AbstractCommand abstractCommand, String string, String ... stringArray) {
        long l = a ^ 0x695CE056C4BCL;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        String[] stringArray4 = stringArray;
        stringArray.field298 = new ArrayList<CommandData$MethodData>();
        stringArray.field394 = null;
        String[] stringArray5 = stringArray;
        stringArray.invoke20 = new ArrayList<CommandData>();
        stringArray.string157 = abstractCommand;
        stringArray.field243 = string;
        stringArray.string156 = stringArray3;
    }

    public CommandData getParent() {
        long l = a ^ 0x775E8BFD4F15L;
        return this.field394;
    }

    static {
        CommandData.a();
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
            case 0 -> 23;
            case 1 -> 56;
            case 2 -> 25;
            case 3 -> 19;
            case 4 -> 20;
            case 5 -> 31;
            case 6 -> 30;
            case 7 -> 5;
            case 8 -> 40;
            case 9 -> 27;
            case 10 -> 15;
            case 11 -> 14;
            case 12 -> 62;
            case 13 -> 16;
            case 14 -> 26;
            case 15 -> 1;
            case 16 -> 61;
            case 17 -> 0;
            case 18 -> 33;
            case 19 -> 45;
            case 20 -> 58;
            case 21 -> 2;
            case 22 -> 36;
            case 23 -> 21;
            case 24 -> 8;
            case 25 -> 28;
            case 26 -> 11;
            case 27 -> 46;
            case 28 -> 57;
            case 29 -> 48;
            case 30 -> 35;
            case 31 -> 39;
            case 32 -> 60;
            case 33 -> 59;
            case 34 -> 6;
            case 35 -> 63;
            case 36 -> 49;
            case 37 -> 3;
            case 38 -> 37;
            case 39 -> 44;
            case 40 -> 22;
            case 41 -> 29;
            case 42 -> 34;
            case 43 -> 13;
            case 44 -> 53;
            case 45 -> 41;
            case 46 -> 9;
            case 47 -> 54;
            case 48 -> 32;
            case 49 -> 17;
            case 50 -> 43;
            case 51 -> 50;
            case 52 -> 10;
            case 53 -> 12;
            case 54 -> 55;
            case 55 -> 47;
            case 56 -> 7;
            case 57 -> 24;
            case 58 -> 42;
            case 59 -> 18;
            case 60 -> 4;
            case 61 -> 52;
            case 62 -> 51;
            default -> 38;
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
        CommandData.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "n-\u0004\u001f>wr7\u0006C$cb4MR#pdq\u0000^!o`1\u0007\u001f\u000fml2\u0002_(F`+\u0002";
        objectArray[1] = "l]\u0019=,(gR\brQ0tU\u0001;";
        objectArray[2] = "g\u001cVcPty\u0014L,2h~\t";
        objectArray[3] = "b$4\u0001R8i+%N36b !\u0014";
        objectArray[4] = Boolean.TYPE;
        CommandData.c[4] = "java/lang/Boolean";
        objectArray[5] = "X\u0010H;=oF\u0018RtPu_\u0001_(rn]\u0003";
        objectArray[6] = "\u0004=0sE}\u001a5*<\r}\u0000?2{\u0004f@\b)[\u0005|()(q\u001fa\u00012";
        objectArray[7] = Void.TYPE;
        CommandData.c[7] = "java/lang/Void";
        objectArray[8] = "VxX)mRJbZuwFZa\u0011dpU\\$\\hrJXd[)\\HTg^i{cX~^#RBMbPc[FMk";
        objectArray[9] = Integer.TYPE;
        CommandData.c[9] = "java/lang/Integer";
        objectArray[10] = "\u0010WQy\u0016\u0010\fMS%\f\u0004\u001cN\u00184\u000b\u0017\u001a\u000bU8\t\b\u001eKRy%\u0007\fQD6\u0007\u0011<J[:\u0005\u000b\u001b";
        objectArray[11] = "PdNC\u0012v%DEL\u00039X\\VK\np0";
        objectArray[12] = "L\u0011*_6\u001eL\u0011=\u0003:\u0011VZ=\u001d:\u0004Q+oDj";
        objectArray[13] = "x\u0012\rj#df\u001a\u0017%Dew\u0001\u001a\u007fbc";
        objectArray[14] = "\u0002}Y\b\u001a%w]R\u0007\u000bj\nEA\u0000\u0002#b";
        objectArray[15] = "\u0019\u001d~iRJl=ufC\u0005\u0011%faJLy";
        objectArray[16] = "Yh~\f\u001as\u000efa2\u0519OY~iU\u000fwY\u007f2R";
        objectArray[17] = "#$\u0001;/6t*\u001e\u0005\u0176\ns0\u0001|sa 8\u000el";
        objectArray[18] = "\u0005[=2;\u001fVS2\"\u0003\u001dPQ@q3D\u0000R9qm\u000bY={\"s\u0019B\\%r9D<";
        objectArray[19] = "Y0l+}i\u000e>s\u0015\u03c7UY0l+}i\u000e>s";
        objectArray[20] = "OGkh\u0014o\u0016\u0003-gq\u03e9qF5s\b&\u001a\u0015=|\u0018";
        objectArray[21] = ")I@W!\u0015~G_i\u053c)\u007fTF\u0000?L#\u0001Z\u0010";
        objectArray[22] = "\u0001sQ\reS]&M\u001d\u001f\u018b>uN\u000exG\u0006uOU\u007f6";
        objectArray[23] = ">=t2!\u0016i3k\f,*g+fm G9\"e|E\u001a3 hi(D:#y\f";
        objectArray[24] = "!`1X*nrh>H\u0012~yt!!,~|g>[(z%7L";
        objectArray[25] = "\tD\u001c+\u001fJ\f\u001cI=r_I\u0002\u0018&\ts_\u0019\u00168\u001fyY\u0004\u001cBK\t]\u0016\u001c:NQ\b\u0000qy\u001bB]\u0001\u0010'K\b\u0000\u007f";
        objectArray[26] = "\t_\u00057yfQLH:\u0010oUB\u0004F*9\b\u000e\u0017?*gGWx";
        objectArray[27] = "wyEh\u0011B wZV\u001a\u0013bB\\7\u001c\u0005sp8?\u0011\u0014yz\u0000?\u0010O~\u000b";
        objectArray[28] = "ueM\u0000&\u0000&mB\u0010\u001e\n0nJ\u0010b\f6\u0003\u0001\u0014c\u001a%lY\u0007.\u0017L";
        objectArray[29] = "@.\u001b@Ji\u0017 \u0004~\u020fU\u0010g\u000b\u0017C-\u0015?^\u0001";
        objectArray[30] = "C4D}TK\u001b'\tp=D\u001b\"\u007faMXrbP|PZ\u0013<\u00006\r$";
        objectArray[31] = "\u0014CcdT\u007fCM|Z_.\u0001ww?]CD\ns3];AR&%0";
        objectArray[32] = " Ni\u0002g\u0003w@v<\u028a?pZiE;T#RfU";
        objectArray[33] = "S*tAALR8pE*F\u000f4lVPL\u000e>UYV-T?$@E_\f*hG*\u0016\u00131jTK\u0017\u00015n?";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "(>,38k{6##\u0000{v\"-J;{q&:+:iu\"Qw>\u007f(em3lm+X";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandData.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandData.b[n] = clazz = Class.forName(c[n]);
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
        Field field = CommandData.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandData.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandData.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandData.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandData.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandData.a(clazz3, string2, clazz2)) != null) {
                    CommandData.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandData.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandData.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandData.b(226325424281350L, 0L);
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
        Method method = CommandData.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandData.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandData.a(l, l2);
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
                clazz3 = CommandData.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandData.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandData.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandData.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandData.b(226325424281350L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandData.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandData.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandData.b(226325424281350L, 0L);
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
            if (c == '\u00e3' || c == '\u00fd' || c == '\u00ee' || c == '\u00ca') {
                field = CommandData.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandData.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cf' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandData.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/CommandData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandData.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}


package org.rusherhack.core.command.processing;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessor implements ICommandProcessor {
   private final Map<Predicate<Class<?>>, IArg<?>> Ʋ;
   private static final long a = C_D10D50.a(-6863243243380401513L, -4254252515051875717L, MethodHandles.lookup().lookupClass()).a(103109788539985L);
   private static final Object[] b = new Object[42];
   private static final String[] c = new String[42];

   public CommandProcessor() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/processing/CommandProcessor.a J
      // 003: ldc2_w 22102247415954
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4744955626250831026
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.ճ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: ldc java/lang/String
      // 013: aload 0
      // 014: dup_x1
      // 015: dup_x2
      // 016: ldc java/lang/Integer
      // 018: aload 0
      // 019: dup
      // 01a: dup_x2
      // 01b: ldc java/lang/Double
      // 01d: ldc java/lang/Boolean
      // 01f: aload 0
      // 020: dup_x1
      // 021: dup_x2
      // 022: aload 0
      // 023: invokespecial java/lang/Object.<init> ()V
      // 026: new java/util/HashMap
      // 029: aload 0
      // 02a: dup
      // 02b: pop2
      // 02c: dup
      // 02d: invokespecial java/util/HashMap.<init> ()V
      // 030: putfield org/rusherhack/core/command/processing/CommandProcessor.Ʋ Ljava/util/Map;
      // 033: new org/rusherhack/core/command/argument/parser/impl/BooleanArg
      // 036: dup
      // 037: invokespecial org/rusherhack/core/command/argument/parser/impl/BooleanArg.<init> ()V
      // 03a: ldc2_w 4745219358855779137
      // 03d: lload 1
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 043: checkcast java/lang/Class
      // 046: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 049: ldc2_w 4745034961400277411
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
      // 052: new org/rusherhack/core/command/argument/parser/impl/BooleanArg
      // 055: dup
      // 056: invokespecial org/rusherhack/core/command/argument/parser/impl/BooleanArg.<init> ()V
      // 059: ldc2_w 4745219358855779137
      // 05c: lload 1
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 062: checkcast java/lang/Class
      // 065: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 068: new org/rusherhack/core/command/argument/parser/impl/DoubleArg
      // 06b: dup
      // 06c: invokespecial org/rusherhack/core/command/argument/parser/impl/DoubleArg.<init> ()V
      // 06f: ldc2_w 4745219358855779137
      // 072: lload 1
      // 073: pop2
      // 074: pop2
      // 075: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 078: checkcast java/lang/Class
      // 07b: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 07e: ldc2_w 4744431674593414719
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: getstatic java/lang/Double.TYPE Ljava/lang/Class;
      // 087: new org/rusherhack/core/command/argument/parser/impl/DoubleArg
      // 08a: dup
      // 08b: invokespecial org/rusherhack/core/command/argument/parser/impl/DoubleArg.<init> ()V
      // 08e: ldc2_w 4745219358855779137
      // 091: lload 1
      // 092: pop2
      // 093: pop2
      // 094: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 097: checkcast java/lang/Class
      // 09a: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 09d: new org/rusherhack/core/command/argument/parser/impl/IntegerArg
      // 0a0: dup
      // 0a1: invokespecial org/rusherhack/core/command/argument/parser/impl/IntegerArg.<init> ()V
      // 0a4: ldc2_w 4745219358855779137
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 0ad: checkcast java/lang/Class
      // 0b0: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 0b3: ldc2_w 4744747433385123546
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 0bc: new org/rusherhack/core/command/argument/parser/impl/IntegerArg
      // 0bf: dup
      // 0c0: invokespecial org/rusherhack/core/command/argument/parser/impl/IntegerArg.<init> ()V
      // 0c3: ldc2_w 4745219358855779137
      // 0c6: lload 1
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 0cc: checkcast java/lang/Class
      // 0cf: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 0d2: new org/rusherhack/core/command/argument/parser/impl/StringArg
      // 0d5: dup
      // 0d6: invokespecial org/rusherhack/core/command/argument/parser/impl/StringArg.<init> ()V
      // 0d9: ldc2_w 4745219358855779137
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 0e2: checkcast java/lang/Class
      // 0e5: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 0e8: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, java/lang/Class.isEnum ()Z, (Ljava/lang/Class;)Z ]
      // 0ed: new org/rusherhack/core/command/argument/parser/impl/EnumArg
      // 0f0: dup
      // 0f1: invokespecial org/rusherhack/core/command/argument/parser/impl/EnumArg.<init> ()V
      // 0f4: ldc2_w 4745166378625265381
      // 0f7: lload 1
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 0fd: checkcast java/util/function/Predicate
      // 100: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/util/function/Predicate;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 103: astore 3
      // 104: ldc org/rusherhack/core/command/argument/StringCapture
      // 106: aload 0
      // 107: dup_x1
      // 108: ldc java/awt/Color
      // 10a: new org/rusherhack/core/command/argument/parser/impl/ColorArg
      // 10d: dup
      // 10e: invokespecial org/rusherhack/core/command/argument/parser/impl/ColorArg.<init> ()V
      // 111: ldc2_w 4745219358855779137
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 11a: checkcast java/lang/Class
      // 11d: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 120: new org/rusherhack/core/command/argument/parser/impl/StringCapturerArg
      // 123: dup
      // 124: invokespecial org/rusherhack/core/command/argument/parser/impl/StringCapturerArg.<init> ()V
      // 127: ldc2_w 4745219358855779137
      // 12a: lload 1
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast org/rusherhack/core/command/argument/parser/IArg
      // 130: checkcast java/lang/Class
      // 133: invokevirtual org/rusherhack/core/command/processing/CommandProcessor.addArgumentParser (Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V
      // 136: aload 3
      // 137: ifnull 171
      // 13a: ldc2_w 4744105841798759375
      // 13d: lload 1
      // 13e: pop2
      // 13f: pop2
      // 140: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 143: ifeq 167
      // 146: goto 156
      // 149: ldc2_w 4743972881359500843
      // 14c: lload 1
      // 14d: pop2
      // 14e: pop2
      // 14f: checkcast net/minecraft/class_151
      // 152: invokestatic org/rusherhack/core/command/processing/CommandProcessor.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 155: athrow
      // 156: bipush 0
      // 157: goto 168
      // 15a: ldc2_w 4743972881359500843
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast net/minecraft/class_151
      // 163: invokestatic org/rusherhack/core/command/processing/CommandProcessor.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 166: athrow
      // 167: bipush 1
      // 168: ldc2_w 4744661264317446228
      // 16b: lload 1
      // 16c: pop2
      // 16d: pop2
      // 16e: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 171: return
   }

   @Override
   public void addArgumentParser(Predicate<Class<?>> var1, IArg<?> var2) {
      long var3 = a ^ 11936516122357L;
      long var10001 = -4057646761157267478L;
      long var10003 = -4057002975970503151L;
      this.Ʋ.put(var1, var2);
   }

   @Override
   public void addArgumentParser(Class<?> var1, IArg<?> var2) {
      long var3 = a ^ 35597081342281L;
      long var10001 = 1156437192392456278L;
      Map var7 = this.Ʋ;
      Predicate var8 = var1x -> var1x.equals(var1);
      long var10003 = 1157016029876814253L;
      var7.put(var8, var2);
   }

   public CommandProcessingSink processCommand(CommandManager var1, String var2) {
      long var3 = a ^ 64824316425189L;
      CommandProcessingSink var8 = new CommandProcessingSink(var1, this);
      int var10003 = 3 >> 1;
      Iterator var7;
      Iterator var10 = var7 = a<"Ø">(a<"Q">(var2, (boolean)(3 >> 1), 1342601922036721495L, var3), 1342344795932011175L, var3);

      while (a<"Ø">(var10, 1346532315192936660L, var3)) {
         String var5 = (String)a<"Ø">(var7, 1342094161145574418L, var3);
         var10 = var7;
         a<"Ø">(var8, var5, 1342360222561354674L, var3);
      }

      return var8;
   }

   @Override
   public IArg<?> getArgumentParser(Class<?> var1) {
      long var2 = a ^ 35539729002212L;
      long var10000 = 5741891923012684484L;
      Setting[] var8 = CommandProcessingSink.ճ();
      long var10002 = 5738005171826681851L;
      var10002 = 5737730911434669054L;
      Set var10001 = this.Ʋ.entrySet();
      var10002 = 5741858831979164778L;
      Iterator var7 = var10001.iterator();
      Setting[] var4 = var8;

      label19:
      while (true) {
         long var12 = 5741740593417983445L;
         if (!var7.hasNext()) {
            return null;
         }

         long var13 = 5737877436654381331L;
         Entry var6;
         Entry var9 = var6 = (Entry)var7.next();
         long var14 = 5741574183852298691L;
         Object var10 = var9.getKey();

         do {
            Predicate var11 = (Predicate)var10;
            var10002 = 5742008114044253291L;
            if (!var11.test(var1)) {
               continue label19;
            }

            long var15 = 5738533760478367385L;
            var10 = (IArg)var6.getValue();
         } while (var4 != null);

         return (IArg<?>)var10;
      }
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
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
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "\f2]jLO\u0012:G%/[\u0016";
      b[1] = "N{qb-SEt`-L]N\u007fdw";
      b[2] = "j\u001c=\t!Qv\u0006?U;Ef\u0005tD<V`@9H>Id\u0000>\t#Vj\r?T Mk\ttd<Ih\u000f4C\u0003Vj\r?T Kw";
      b[3] = "|\u00186H$\u0011b\u0010,\u0007G\u0005f]\u0005G~\u0016o";
      b[4] = " \u0003y)c#>\u000bcf\u001e3>";
      b[5] = "!c\u000b[W\u0000?k\u0011\u00140\u0001.p\u001cN\u0016\u0007";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "\\m]:ce@w_fyqPt\u0014w~bV1Y{|}Rq^:ab\\|_gby]x\u0014W~}^~TpAb\\|_gby]xi}\u007f{";
      b[8] = "\u0011qy\u0012qB8He\bs\u001e\"\\u\u000b8\u000f%OsNe\t>I\u007f\u000eqB\u0019Xb\u0014\u007f\u0002-\u0006";
      b[9] = "HE\u0001\u0015\u007f\u0006VM\u001bZ7\u0006LG\u0003\u001d>\u001d\ft\u0005\u00115\u001aAE\u0003\u0011";
      b[10] = "sM!'K!xB0h69kE9!";
      b[11] = void.class;
      c[11] = "java/lang/Void";
      b[12] = "\u0006\u001cK~qm\u001a\u0006I\"ky\n\u0005\u00023lj\f@O?nu\b\u0000H~@w\u0004\u0003M>gM\u001d\u0007@#";
      b[13] = "iYLKZtwQV\u00048hpL";
      b[14] = "Q_UV\r]Q_B\n\u0001RK\u0014B\u0014\u0001GLe\u0010MQ";
      b[15] = "Yb1a\n}Ex3=\u0010iU{x,\u0017zS>%*\f|_~1a+mBd?!\u001f";
      b[16] = "\u001c\u0018\u000bm?A\u0017\u0017\u001a\"UB\u0003\u001b\u0011i";
      b[17] = "\u0019n~?1}\u0012aop\\}\u0012|{";
      b[18] = "K\u0019)*'i@\u00168e@kU\u001d8.{";
      b[19] = "l&\u0018f\r\u0004g)\t)a\u0007i+\u000bfM";
      b[20] = ")U-\u000e\u0007-5O/R\u001d9%LdC\u001a*#\t)O\u00185'I.\u000e\u0014*!R'E\u001b,hW+R\u0006=4\t\u0003a\u0007?";
      b[21] = "39$X$u`\u007f/BT~d<\u0003W0ld@$\u0002/lx&>W7\u0011";
      b[22] = "$SAxCNjO\u0016\u0005RPi1Q9QPdWKlI-l\rSx[KvXK\u0005S\u0011nLYcIDv1";
      b[23] = "$\b\u0011\u001e#Vv\u001d\u001eAS\u0006\u001d\u000fH\u0013#\b \u0007K\u00131otY\u001a\u000e4R|Z\u001a\u001cS";
      b[24] = "FS{k}o\u0016\u0010>2\u001bg\u0010\u0003nvg\u000eD\u00039|q3\u001fXbs\u001b1\u0003\r|ra2\u0011Ra\u000e";
      b[25] = "\u001fKF\u0011\rd\fRE\t\u007fρv\u0005X\bG|\u001d]\u0019\u001b\u001b\u001a";
      b[26] = "64m\u007f;!x(:\u0002?${,uY?>\u0007m<sh>elgi>B";
      b[27] = "d\tI>Z@hRM7'D.\fH8\\G\u001d\u0011L(BQ2\u0017XU\u0018Wn\u0019IhC\f5\u0016#i_Cl\rH1\u001eP0k\u0012eCBjRDn\u001cQT";
      b[28] = "\u0005M`KvMGP<RIGS_x40\u001dERuR*H]/";
      b[29] = "|\u0000$f6j.\u0015+9FǩE_ o;:&\u0011<8";
      b[30] = "#\u001e\"6\n\u0002)Jnihd\u0018-\u0013T\u0002F,\u0013bn\u0018\br\u0012";
      b[31] = "\u001b\u0015\u0016S\u0003tM\u001eI@=,VH\bDA*P%IOY2\u0015I\u000bR\u0005+*";
      b[32] = "Y?I0`-\nyB*\u0010&\u000e:s;aI\u001azK+a/\u0000/SV";
      b[33] = "I\f\u0006|O0Z\u0015\u0005d=ƪ B\u0018e\u0005(K\u001aYvYN\u001f\u0006\u0005eA4\u001c\u0014Zx=";
      b[34] = "G*\u0010oFEV(\u000f&/'}\u0014/_E\u0005I*^e_K\u0017+";
      b[35] = "\u0019=p@\u001b\u000f[ ,Y$\u0003K$RRT\u001f\"cl@\u001c\u0005I;-S@c";
      b[36] = "\u0010vQM\u0003&\u0011-K\u001b\u007f%W#Z\u001e\u0003#QN\u001b\u0015\u001b;\u0014\"Y\bG\"+";
      b[37] = "_\u0004}Ik4\u000fG8\u0010\rԮb\u0001;OwhSY5GnU";
      b[38] = "d\u0000f5\u0014s4\fr=y37\u001ajY\u0000s!\u001cg?\u001a&9a*!\u0006w<\nr`\u0015+Z";
      b[39] = "V\r.p CS\u000br*\u0010ok.Z\u0013zM_\u0010+)`\u0003\u0001\u0011";
      b[40] = "&2\u0002##\u0003t'\r|SSs0-9<Gz1\u0002?\u000bSe'\t9S\u0004~,\b.oTr8\u0000C>Vq<\u0000y._&ed|+_` \u001e\u007f9\u0000}\\";
      b[41] = ";\u0004(\u0014c6i\u0011'K\u0013fn\u0006\u0007\u000e|rg\u0007(\bKfx\u0011#\u000e\u0013e|\u000f(H)\u007f2Q)t~cl\n*Nnj;SNKkj}\u00164Hy5`j";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b(73725136347260L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(73725136347260L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     b[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(73725136347260L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 193 && var8 != 198 && var8 != 226 && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessor" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}

package org.rusherhack.client.api.utils.objects;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_11908;
import net.minecraft.class_151;
import net.minecraft.class_156;
import net.minecraft.class_3532;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.setting.Setting;

public final class TextField implements ITypeable {
   private int Rusherhack$97;
   private final int Ɍ;
   private Predicate<Character> BindManagerBaseImpl;
   private boolean enemyCommand;
   private int Ŕ;
   @Nullable
   private Consumer<String> Ŝ;
   private String Render$25;
   private static final Map d = new HashMap(13);

   public String getHighlighted() {
      TextField var4 = this;
      int var3 = Math.min(var4.Rusherhack$97, var4.Ŕ);
      int var5 = Math.max(var4.Rusherhack$97, var4.Ŕ);
      return String.substring(var3, var5);
   }

   public int getHighlightEndPos() {
      return Math.max(this.Rusherhack$97, this.Ŕ);
   }

   private void C_020D(class_11908 var1, int var2) {
      String var5 = PlayerInput.Օ();
      int var6 = var2;
      if (var5 == null) {
         if (class_11908.method_74240()) {
            deleteWords(var6);
            return;
         }

         deleteChars(var6);
      }
   }

   public void setCursorPosition(int var1) {
      Object var9 = var1;
      TextField var10 = this;
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      int var8 = class_3532.method_15340(var10001, (int)var10.Render$25, String.length());
      ((TextField)var9).Rusherhack$97 = var8;
   }

   private int N(int var1, int var2, boolean var3) {
      int var9 = var2;
      TextField var11 = this;
      PlayerInput.Օ();
      String var10001 = var11.Render$25;
      Object var7 = String.length();
      String var6 = var10001;
      int var10002 = 2 & 5;
      boolean var10004 = true;
      Object var10 = class_3532.method_15340(var9, var10002, (int)var7);
      var10001 = 3 ^ 3;
      boolean var10003 = true;
      Object var8 = var10001;

      label160:
      while (true) {
         Object var13 = Math.abs((int)var1);

         label158:
         while (var10001 < var13) {
            var10001 = (String)var1;
            if (var6 != null) {
               return (int)var1;
            }

            label165: {
               if (var6 == null) {
                  if (var1 > 0) {
                     var10001 = (String)var10;

                     label138: {
                        while (true) {
                           var13 = var7;
                           if (var10001 >= var7) {
                              break;
                           }

                           var10001 = var11.Render$25;
                           var13 = Character.isWhitespace(String.charAt((int)var10));
                           if (var6 != null) {
                              break label138;
                           }

                           if (var6 == null) {
                              if (var13 != 0) {
                                 break;
                              }

                              var10++;
                           }
                        }

                        var10001 = (String)var3;
                     }

                     while (true) {
                        if (var13 == 0) {
                           break label165;
                        }

                        var13 = var10;
                        if (var6 != null) {
                           continue label160;
                        }

                        if (var6 != null) {
                           continue label158;
                        }

                        if (var10 >= var7) {
                           break label165;
                        }

                        var13 = var11.Render$25;
                        var10003 = Character.isWhitespace(String.charAt((int)var10));
                        if (var6 != null) {
                           continue label160;
                        }

                        if (!var10003) {
                           break label165;
                        }

                        var10++;
                     }
                  }

                  var10001 = (String)var1;
               }

               if (var6 != null) {
                  continue label160;
               }

               if (var10001 < 0) {
                  var10001 = (String)var3;

                  label112: {
                     while (var10001 != 0) {
                        var10001 = (String)var10;
                        if (var6 != null) {
                           break label112;
                        }

                        if (var6 == null) {
                           if (var10 <= 0) {
                              break;
                           }

                           var10001 = var11.Render$25;
                           int var10005 = 3 >> 1;
                           Character.isWhitespace(String.charAt(var10 - (3 >> 1)));
                        }

                        if (var6 == null) {
                           if (var10001 == 0) {
                              break;
                           }

                           var10001 = (String)var3;
                           var10--;
                        }
                     }

                     var10001 = (String)var10;
                  }

                  while (var10001 > 0) {
                     var10001 = var11.Render$25;
                     int var17 = 3 & 5;
                     var13 = Character.isWhitespace(String.charAt(var10 - (3 & 5)));
                     if (var6 != null || var6 != null) {
                        continue label160;
                     }

                     if (var13) {
                        break;
                     }

                     var10--;
                  }
               }
            }

            var10001 = ++var8;
            continue label160;
         }

         return (int)var10;
      }
   }

   public void insertText(String var1) {
      TextField var15 = this;
      PlayerInput.Օ();
      Object var5 = Math.min(var15.Rusherhack$97, var15.Ŕ);
      int var8 = Math.max(var15.Rusherhack$97, var15.Ŕ);
      String var10003 = var15.Ɍ;
      int var7 = var15.Render$25 - String.length() - (var5 - var8);
      String var14;
      var10003 = var14 = C_04A8(var10003);
      int var6 = String.length();
      String var4 = var10003;
      if (var4 == null) {
         if (var7 < var6) {
            int var10004 = 3 >> 2;
            boolean var10006 = true;
            var14 = String.substring(var10004, var7);
            var6 = var7;
         }

         StringBuilder var10010 = new StringBuilder(var15.Render$25);
         StringBuilder var10011 = StringBuilder.replace((int)var5, var8, var14);
         String var13 = StringBuilder.toString();
         ((TextField)var10011).Render$25 = var13;
         setCursorPosition(var10010 + var6);
         setHighlightPos(var15.Rusherhack$97);
         t(((TextField)var5).Render$25);
      }

      if (!Setting.ResizeableWindowImpl3()) {
         PlayerInput.g("jeJlu");
      }
   }

   public void deleteWords(int var1) {
      String var4 = PlayerInput.Օ();
      int var5 = var1;
      TextField var6 = this;
      Object var7 = var6;
      if (var4 == null) {
         var7 = var6.Render$25;
         if (String.isEmpty()) {
            return;
         }
      }

      TextField var10001 = ((TextField)var7).Ŕ;
      if (var4 == null) {
         if (((TextField)var7).Ŕ != ((TextField)var7).Rusherhack$97) {
            insertText("");
            return;
         }

         var10001 = var6;
         int var10002 = getWordPosition(var5) - var6.Rusherhack$97;
      }

      deleteChars((int)var10001);
   }

   public void moveCursor(int var1) {
      int var2 = var1;
      moveCursorTo(ʍ(var2));
   }

   public void setCharacterFilter(Predicate<Character> var1) {
      Predicate var9 = var1;
      TextField var10 = this;
      Predicate var8 = var9;
      var10.BindManagerBaseImpl = var8;
   }

   public int getCursorPosition() {
      return this.Rusherhack$97;
   }

   private String C_04A8(@NotNull String var1) {
      TextField var6 = this;
      StringBuilder var5 = new StringBuilder();
      PlayerInput.Օ();
      int var10;
      int var7 = ((Object[])(var10 = (int)String.toCharArray())).length;
      String var4 = var1;
      TextField var11 = 3 & 4;
      boolean var10003 = true;
      this = var11;

      while (var11 < var7) {
         var11 = var6;
         char var8;
         boolean var10002 = GoalBlock(var8 = (char)((Object[])var10)[this]);
         if (var4 == null) {
            if (var10002) {
               StringBuilder.append(var8);
            }

            this++;
         }
      }

      return StringBuilder.toString();
   }

   @Override
   public boolean charTyped(char var1) {
      String var4 = PlayerInput.Օ();
      char var5 = var1;
      TextField var6 = this;
      if (GoalBlock(var5)) {
         int var10001 = 3 & 5;
         insertText(Character.toString(var5));
         boolean var10004 = true;
         return (boolean)var6;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   private int Ĉ(int var1, int var2) {
      int var3 = var2;
      int var10005 = 3 & 5;
      return N(var1, var3, true & true);
   }

   private int ʍ(int var1) {
      int var10 = var1;
      TextField var11 = this;
      int var8 = var10;
      int var9 = var11.Rusherhack$97;
      return class_156.method_27761(var11.Render$25, var9, var8);
   }

   public int getWordPosition(int var1) {
      TextField var2 = this;
      return Ĉ((int)var2, getCursorPosition());
   }

   private boolean GoalBlock(char var1) {
      String var4 = PlayerInput.Օ();
      char var5 = var1;
      TextField var6 = this;
      label25:
      if (var4 != null || var6.BindManagerBaseImpl != null) {
         boolean var10001 = Predicate.test(var5);
         if (var4 == null) {
            if (var10001) {
               break label25;
            }

            var10001 = false;
            boolean var10003 = true;
         }

         return var10001;
      }

      boolean var7 = true;
      return true;
   }

   public void moveCursorToEnd() {
      moveCursorTo(String.length());
   }

   public void setHighlightPos(int var1) {
      TextField var4 = this;
      String var10001 = var4.Render$25;
      int var10 = String.length();
      int var10003 = 3 & 4;
      boolean var10005 = true;
      int var9 = class_3532.method_15340(var1, var10003, var10);
      ((TextField)var10001).Ŕ = var9;
   }

   public void moveCursorToStart() {
      int var10001 = 3 & 4;
      boolean var10003 = true;
      moveCursorTo(var10001);
   }

   public void reset() {
      int var10001 = 5 >> 3;
      int var10003 = 3 ^ 3;
      String var7 = "";
      this.Render$25 = var7;
      boolean var10005 = true;
      int var8 = var10003;
      this.Rusherhack$97 = var8;
      boolean var10 = true;
      int var9 = var10001;
      this.Ŕ = var9;
   }

   public void deleteChars(int var1) {
      String var4 = PlayerInput.Օ();
      int var11 = var1;
      TextField var13 = this;
      Object var14 = var13;
      if (var4 == null) {
         var14 = var13.Render$25;
         if (String.isEmpty()) {
            return;
         }
      }

      TextField var15 = ((TextField)var14).Ŕ;
      int var16 = ((TextField)var14).Rusherhack$97;
      if (var4 == null) {
         if (((TextField)var14).Ŕ != ((TextField)var14).Rusherhack$97) {
            insertText("");
            return;
         }

         var15 = var13;
         var16 = var11 = ʍ(var11);
      }

      int var5 = Math.min((int)var15, var16);
      int var12 = Math.max(var11, var13.Rusherhack$97);
      if (var4 != null || var5 != var12) {
         StringBuilder var10003 = new StringBuilder(var13.Render$25);
         StringBuilder var10004 = StringBuilder.delete(var5, var12);
         String var10 = StringBuilder.toString();
         ((TextField)var10004).Render$25 = var10;
         moveCursorTo((int)var10003);
      }
   }

   public TextField() {
      this(null);
   }

   public TextField(Consumer<String> var1) {
      Consumer var2 = var1;
      TextField var3 = this;
      boolean var10004 = true;
      this(var2, 128);
   }

   public void moveCursorTo(int var1) {
      String var4 = PlayerInput.Օ();
      int var5 = var1;
      TextField var6 = this;
      TextField var10001 = var6;
      setCursorPosition(var5);
      if (var4 == null) {
         if (!var6.enemyCommand) {
            setHighlightPos(var6.Rusherhack$97);
         }

         var10001 = var6;
      }

      t(var10001.Render$25);
   }

   public String getDisplayText() {
      return this.Render$25;
   }

   private void t(String var1) {
      String var4 = PlayerInput.Օ();
      String var5 = var1;
      TextField var6 = this;
      if (var4 != null || var6.Ŝ != null) {
         Consumer.accept(var5);
      }
   }

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(259)], [const(260), const(264), const(265), const(266), const(267), null], [const(261)], [const(262)], [const(263)], [const(268)], [const(269)]] for selector of type Lnet/minecraft/class_11908;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 000: aload 0
      // 001: iload 2
      // 002: istore 0
      // 003: astore 2
      // 004: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.Օ ()Ljava/lang/String;
      // 007: new net/minecraft/class_11908
      // 00a: dup
      // 00b: iload 1
      // 00c: iload 0
      // 00d: iload 3
      // 00e: invokespecial net/minecraft/class_11908.<init> (III)V
      // 011: astore 0
      // 012: astore 6
      // 014: aload 2
      // 015: aload 0
      // 016: dup_x1
      // 017: invokestatic net/minecraft/class_11908.method_74239 ()Z
      // 01a: istore 11
      // 01c: checkcast org/rusherhack/client/api/utils/objects/TextField
      // 01f: iload 11
      // 021: putfield org/rusherhack/client/api/utils/objects/TextField.enemyCommand Z
      // 024: invokestatic net/minecraft/class_11908.method_74241 ()Z
      // 027: aload 6
      // 029: ifnonnull 059
      // 02c: ifeq 055
      // 02f: goto 039
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: bipush 2
      // 03a: bipush 3
      // 03b: ixor
      // 03c: bipush 3
      // 03d: bipush 4
      // 03e: iand
      // 03f: aload 2
      // 040: dup_x1
      // 041: invokestatic org/rusherhack/client/api/utils/objects/TextField.moveCursorToEnd ()V
      // 044: bipush 1
      // 045: dup
      // 046: pop2
      // 047: invokestatic org/rusherhack/client/api/utils/objects/TextField.setHighlightPos (I)V
      // 04a: bipush 1
      // 04b: dup
      // 04c: pop2
      // 04d: ireturn
      // 04e: checkcast net/minecraft/class_151
      // 051: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 054: athrow
      // 055: aload 0
      // 056: invokestatic net/minecraft/class_11908.method_74242 ()Z
      // 059: aload 6
      // 05b: ifnonnull 090
      // 05e: ifeq 08c
      // 061: goto 06b
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 06e: checkcast net/minecraft/class_310
      // 071: getfield net/minecraft/class_310.field_1774 Lnet/minecraft/class_309;
      // 074: aload 2
      // 075: invokestatic org/rusherhack/client/api/utils/objects/TextField.getHighlighted ()Ljava/lang/String;
      // 078: checkcast java/lang/String
      // 07b: invokestatic net/minecraft/class_309.method_1455 (Ljava/lang/String;)V
      // 07e: bipush 3
      // 07f: bipush 1
      // 080: ishr
      // 081: dup
      // 082: dup
      // 083: pop2
      // 084: ireturn
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: aload 0
      // 08d: invokestatic net/minecraft/class_11908.method_74243 ()Z
      // 090: aload 6
      // 092: ifnonnull 0c7
      // 095: ifeq 0c3
      // 098: goto 0a2
      // 09b: checkcast net/minecraft/class_151
      // 09e: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a1: athrow
      // 0a2: bipush 3
      // 0a3: bipush 1
      // 0a4: ishr
      // 0a5: aload 2
      // 0a6: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 0a9: checkcast net/minecraft/class_310
      // 0ac: getfield net/minecraft/class_310.field_1774 Lnet/minecraft/class_309;
      // 0af: invokestatic net/minecraft/class_309.method_1460 ()Ljava/lang/String;
      // 0b2: checkcast java/lang/String
      // 0b5: invokestatic org/rusherhack/client/api/utils/objects/TextField.insertText (Ljava/lang/String;)V
      // 0b8: bipush 1
      // 0b9: dup
      // 0ba: pop2
      // 0bb: ireturn
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: invokestatic net/minecraft/class_11908.method_74244 ()Z
      // 0c7: aload 6
      // 0c9: ifnonnull 104
      // 0cc: ifeq 103
      // 0cf: goto 0d9
      // 0d2: checkcast net/minecraft/class_151
      // 0d5: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d8: athrow
      // 0d9: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 0dc: checkcast net/minecraft/class_310
      // 0df: getfield net/minecraft/class_310.field_1774 Lnet/minecraft/class_309;
      // 0e2: aload 2
      // 0e3: invokestatic org/rusherhack/client/api/utils/objects/TextField.getHighlighted ()Ljava/lang/String;
      // 0e6: checkcast java/lang/String
      // 0e9: invokestatic net/minecraft/class_309.method_1455 (Ljava/lang/String;)V
      // 0ec: bipush 5
      // 0ed: bipush 2
      // 0ee: ishr
      // 0ef: aload 2
      // 0f0: ldc ""
      // 0f2: checkcast java/lang/String
      // 0f5: invokestatic org/rusherhack/client/api/utils/objects/TextField.insertText (Ljava/lang/String;)V
      // 0f8: bipush 1
      // 0f9: dup
      // 0fa: pop2
      // 0fb: ireturn
      // 0fc: checkcast net/minecraft/class_151
      // 0ff: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 102: athrow
      // 103: iload 1
      // 104: aload 6
      // 106: ifnonnull 257
      // 109: tableswitch 330 259 269 66 330 132 189 248 330 330 330 330 305 319
      // 144: checkcast net/minecraft/class_151
      // 147: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14a: athrow
      // 14b: aload 2
      // 14c: bipush 0
      // 14d: ifne 245
      // 150: dup
      // 151: aload 0
      // 152: dup_x1
      // 153: bipush -1
      // 154: aload 2
      // 155: bipush 3
      // 156: bipush 4
      // 157: iand
      // 158: bipush 1
      // 159: dup
      // 15a: pop2
      // 15b: istore 12
      // 15d: checkcast org/rusherhack/client/api/utils/objects/TextField
      // 160: iload 12
      // 162: putfield org/rusherhack/client/api/utils/objects/TextField.enemyCommand Z
      // 165: bipush 1
      // 166: dup
      // 167: pop2
      // 168: astore 13
      // 16a: checkcast net/minecraft/class_11908
      // 16d: aload 13
      // 16f: invokestatic org/rusherhack/client/api/utils/objects/TextField.C_020D (Lnet/minecraft/class_11908;I)V
      // 172: invokestatic net/minecraft/class_11908.method_74239 ()Z
      // 175: istore 14
      // 177: checkcast org/rusherhack/client/api/utils/objects/TextField
      // 17a: iload 14
      // 17c: putfield org/rusherhack/client/api/utils/objects/TextField.enemyCommand Z
      // 17f: bipush 3
      // 180: bipush 5
      // 181: iand
      // 182: dup
      // 183: dup
      // 184: pop2
      // 185: ireturn
      // 186: checkcast net/minecraft/class_151
      // 189: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18c: athrow
      // 18d: aload 2
      // 18e: dup
      // 18f: aload 0
      // 190: dup_x1
      // 191: aload 2
      // 192: bipush 5
      // 193: bipush 3
      // 194: ishr
      // 195: bipush 4
      // 196: bipush 5
      // 197: ixor
      // 198: dup_x2
      // 199: dup
      // 19a: pop2
      // 19b: istore 15
      // 19d: checkcast org/rusherhack/client/api/utils/objects/TextField
      // 1a0: iload 15
      // 1a2: putfield org/rusherhack/client/api/utils/objects/TextField.enemyCommand Z
      // 1a5: bipush 1
      // 1a6: dup
      // 1a7: pop2
      // 1a8: astore 16
      // 1aa: checkcast net/minecraft/class_11908
      // 1ad: aload 16
      // 1af: invokestatic org/rusherhack/client/api/utils/objects/TextField.C_020D (Lnet/minecraft/class_11908;I)V
      // 1b2: invokestatic net/minecraft/class_11908.method_74239 ()Z
      // 1b5: istore 17
      // 1b7: checkcast org/rusherhack/client/api/utils/objects/TextField
      // 1ba: iload 17
      // 1bc: putfield org/rusherhack/client/api/utils/objects/TextField.enemyCommand Z
      // 1bf: bipush 3
      // 1c0: bipush 5
      // 1c1: iand
      // 1c2: dup
      // 1c3: dup
      // 1c4: pop2
      // 1c5: ireturn
      // 1c6: aload 0
      // 1c7: invokestatic net/minecraft/class_11908.method_74240 ()Z
      // 1ca: aload 2
      // 1cb: swap
      // 1cc: aload 6
      // 1ce: ifnonnull 1f9
      // 1d1: ifeq 1f5
      // 1d4: goto 1de
      // 1d7: checkcast net/minecraft/class_151
      // 1da: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dd: athrow
      // 1de: aload 2
      // 1df: bipush 2
      // 1e0: bipush 3
      // 1e1: ixor
      // 1e2: dup
      // 1e3: dup
      // 1e4: pop2
      // 1e5: invokestatic org/rusherhack/client/api/utils/objects/TextField.getWordPosition (I)I
      // 1e8: invokestatic org/rusherhack/client/api/utils/objects/TextField.moveCursorTo (I)V
      // 1eb: goto 1fc
      // 1ee: checkcast net/minecraft/class_151
      // 1f1: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f4: athrow
      // 1f5: bipush 1
      // 1f6: dup
      // 1f7: dup
      // 1f8: pop2
      // 1f9: invokestatic org/rusherhack/client/api/utils/objects/TextField.moveCursor (I)V
      // 1fc: bipush 1
      // 1fd: dup
      // 1fe: dup
      // 1ff: pop2
      // 200: ireturn
      // 201: aload 0
      // 202: invokestatic net/minecraft/class_11908.method_74240 ()Z
      // 205: aload 2
      // 206: swap
      // 207: aload 6
      // 209: ifnonnull 232
      // 20c: ifeq 22e
      // 20f: goto 219
      // 212: checkcast net/minecraft/class_151
      // 215: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 218: athrow
      // 219: aload 2
      // 21a: bipush -1
      // 21b: bipush 1
      // 21c: dup
      // 21d: pop2
      // 21e: invokestatic org/rusherhack/client/api/utils/objects/TextField.getWordPosition (I)I
      // 221: invokestatic org/rusherhack/client/api/utils/objects/TextField.moveCursorTo (I)V
      // 224: goto 235
      // 227: checkcast net/minecraft/class_151
      // 22a: invokestatic org/rusherhack/client/api/utils/objects/TextField.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22d: athrow
      // 22e: bipush -1
      // 22f: bipush 1
      // 230: dup
      // 231: pop2
      // 232: invokestatic org/rusherhack/client/api/utils/objects/TextField.moveCursor (I)V
      // 235: bipush 1
      // 236: dup
      // 237: dup
      // 238: pop2
      // 239: ireturn
      // 23a: aload 2
      // 23b: invokestatic org/rusherhack/client/api/utils/objects/TextField.moveCursorToStart ()V
      // 23e: bipush 4
      // 23f: bipush 5
      // 240: ixor
      // 241: dup
      // 242: dup
      // 243: pop2
      // 244: ireturn
      // 245: goto 14c
      // 248: aload 2
      // 249: invokestatic org/rusherhack/client/api/utils/objects/TextField.moveCursorToEnd ()V
      // 24c: bipush 4
      // 24d: bipush 5
      // 24e: ixor
      // 24f: dup
      // 250: dup
      // 251: pop2
      // 252: ireturn
      // 253: bipush 0
      // 254: bipush 1
      // 255: dup
      // 256: pop2
      // 257: ireturn
   }

   public int getHighlightStartPos() {
      return Math.min(this.Rusherhack$97, this.Ŕ);
   }

   public void setConsumer(Consumer<String> var1) {
      Consumer var9 = var1;
      TextField var10 = this;
      Consumer var8 = var9;
      var10.Ŝ = var8;
   }

   public TextField(Consumer<String> var1, int var2) {
      int var13 = var2;
      TextField var14 = this;
      int var10002 = 5 >> 3;
      super();
      String var9 = "";
      var14.Render$25 = var9;
      boolean var10004 = true;
      int var10 = var10002;
      var14.Rusherhack$97 = var10;
      Predicate var11 = var0 -> {
         String var3 = PlayerInput.Օ();
         char var10001 = Character.charValue();
         int var10002x = 167;
         boolean var10004x = true;
         if (var3 == null) {
            if (var10001 != 167) {
               var10002x = Character.charValue();
               int var10005 = 1;
               if (var3 != null) {
                  return (boolean)var0;
               }

               if (var10002x >= 32) {
                  int var10003 = Character.charValue();
                  boolean var10006 = true;
                  if (var3 != null) {
                     return (boolean)var0;
                  }

                  if (var10003 != 127) {
                     var10005 = 3 & 5;
                     return true & true;
                  }
               }
            }

            var10001 = 0;
            boolean var5 = true;
         }

         return (var10001 != 0);
      };
      var14.BindManagerBaseImpl = var11;
      Consumer var12 = var1;
      var14.Ŝ = var12;
      var14.Ɍ = var13;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}

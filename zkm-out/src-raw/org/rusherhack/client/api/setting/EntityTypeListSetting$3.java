package org.rusherhack.client.api.setting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_124;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_2568.class_10613;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.utils.StringUtils;

public final class EntityTypeListSetting$3 extends AbstractCommand {
   private static final Map d = new HashMap(13);

   @CommandExecutor
   private class_2561 Ё() {
      EntityTypeListSetting$3 var3 = this;
      class_5250 var7 = class_2561.method_43470(StringUtils.$("Hq"));
      ArrayList var10001 = new ArrayList;
      var3.this$0./* $VF: Unable to resugar constructor */<init>(ListSetting.getList());
      ArrayList var4 = var10001;
      ArrayList.sort(Comparator.comparing(var3.this$0::getElementDisplayName));
      PlayerReference.$("C\u0019F\u0011C\u0019\u001bPF");
      int var10005 = 1;
      Object[] var10003 = new Object[2];
      var10005 = true;
      var10005 = 3 & 4;
      boolean var10007 = true;
      ((Object[])var10005)[var3.this$0] = (int)ListSetting.getDisplayString();
      int var10008 = 2 ^ 3;
      ((Object[])(2 ^ 3))[var4] = ArrayList.size();
      Object[] var13 = var10003;
      class_5250 var5 = class_2561.method_43470(String.format((String)var10003, var13));
      int var10004 = 2 & 5;
      boolean var10006 = true;
      int var6 = var10004;

      while (var4 < ArrayList.size()) {
         class_1299 var14 = (class_1299)ArrayList.get(var6);
         if (var6 != 0) {
            class_5250.method_10852(var7);
         }

         class_10613 var19 = new class_10613;
         var14./* $VF: Unable to resugar constructor */<init>(class_2561.method_43470(class_1299.method_5882()));
         class_10613 var8 = var19;
         class_2583.method_10949(var8);
         class_2583 var16 = class_2583.method_10977(class_124.field_1060);
         class_2561.method_43470(EntityTypeListSetting.getElementDisplayName(var14));
         class_5250 var15 = class_5250.method_27696(var16);
         var6++;
         class_5250.method_10852(var15);
      }

      return var5;
   }

   public EntityTypeListSetting$3(EntityTypeListSetting var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      EntityTypeListSetting$3 var6 = this;
      var6.this$0 = var1;
      var6./* $VF: Unable to resugar constructor */<init>(var2, var3, var5);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}

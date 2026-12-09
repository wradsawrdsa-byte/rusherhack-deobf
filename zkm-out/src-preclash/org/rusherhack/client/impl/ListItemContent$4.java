package org.rusherhack.client.impl;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.utils.objects.PlayerInput;

public final class ListItemContent$4 extends ListItemContent {
   public final File member_00D5;
   private static final Map f = new HashMap(13);

   public boolean member_0491() {
      Module_46A647();
      org.rusherhack.client.RusherhackImpl49.member_016A();
      return String.equalsIgnoreCase(FeatureManagerImpl.member_042F());
   }

   public ListItemContent$4(ResizeableWindowImpl6 var1, Window var2, File var3) {
      File var4 = var3;
      ListItemContent$4 var5 = this;
      this(var2, (var5.member_0172 = var1).member_047F);
      var5.member_00D5 = var4;
   }

   public String Module_46A647() {
      File.getName();
      String var10002 = PlayerInput.$("\u0013\u001fN\u001aS");
      String var7 = "";
      return String.replace(var10002, var7);
   }

   @Override
   public void onDoubleClick() {
      String var9 = Module_46A647();
      org.rusherhack.client.RusherhackImpl49.member_016A();
      int var8 = 3 & 5;
      FeatureManagerImpl.shutdownCommand(var9, (var8 != 0));
   }

   @Override
   public String getAsString(ListView$Column var1) {
      ListView$Column var2 = var1;
      ListItemContent$4 var3 = this;
      return var2 == var3.member_0172.C_0543 ? Module_46A647() : ItemReference.$("F\u0003D\u001a");
   }

   @Nullable
   @Override
   public List<ContextAction> getContextMenu() {
      ListItemContent$4 var4 = this;
      ArrayList var5 = new ArrayList();
      ResizeableWindowImpl3.FileOutput$2();
      List.add(new ContextAction(ItemReference.$("d\u0019I\u0012"), () -> {
         String var9 = Module_46A647();
         org.rusherhack.client.RusherhackImpl49.member_016A();
         int var8 = 3 & 5;
         FeatureManagerImpl.shutdownCommand(var9, (var8 != 0));
      }));
      ArrayList var3 = var5;
      if (var3 == false && !member_0491()) {
         List.add(new ContextAction(PlayerInput.$("1X\u0019X\u0001X"), () -> {
            File.delete();
            ResizeableWindowImpl6.C_0454();
         }));
      }

      return var5;
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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

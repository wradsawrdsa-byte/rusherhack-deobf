package org.rusherhack.client.api.render;

public interface IScissorable {
   @Deprecated
   default void endScissor() {
   }

   void scissorBox(double var1, double var3, double var5, double var7);

   @Deprecated
   default void beginScissor() {
   }

   void popScissorBox();
}

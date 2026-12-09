package com.github.weisj.jsvg.rh.parser.impl;

import com.github.weisj.jsvg.rh.SVGDocument;
import com.github.weisj.jsvg.rh.nodes.C_7D3DF3;
import org.jetbrains.annotations.NotNull;

public class DocumentConstructorAccessor {
   private static DocumentConstructorAccessor.DocumentConstructor documentConstructor;

   public static void setDocumentConstructor(@NotNull DocumentConstructorAccessor.DocumentConstructor constructor) {
      if (documentConstructor != null) {
         throw new IllegalStateException("Document constructor already set");
      } else {
         documentConstructor = constructor;
      }
   }

   static DocumentConstructorAccessor.DocumentConstructor constructor() {
      if (documentConstructor == null) {
         throw new IllegalStateException("Document constructor not set");
      } else {
         return documentConstructor;
      }
   }

   static {
      try {
         Class.forName(SVGDocument.class.getName());
      } catch (ClassNotFoundException var1) {
         throw new IllegalStateException(var1);
      }
   }

   public interface DocumentConstructor {
      @NotNull
      SVGDocument create(@NotNull C_7D3DF3 var1);
   }
}

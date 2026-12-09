package com.github.weisj.jsvg.rh.nodes.container;

import com.github.weisj.jsvg.rh.nodes.SVGNode;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public abstract class ContainerNode extends BaseContainerNode<SVGNode> {
   private final List<SVGNode> children = new ArrayList<>();

   @Override
   protected void doAdd(@NotNull SVGNode node) {
      this.children.add(node);
   }

   @Override
   public List<? extends SVGNode> children() {
      return this.children;
   }
}

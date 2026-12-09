package com.github.weisj.jsvg.rh.parser.impl;

import com.github.weisj.jsvg.rh.SVGDocument;
import com.github.weisj.jsvg.rh.nodes.C_694602;
import com.github.weisj.jsvg.rh.nodes.C_7D3DF3;
import com.github.weisj.jsvg.rh.nodes.SVGNode;
import com.github.weisj.jsvg.rh.nodes.Style;
import com.github.weisj.jsvg.rh.nodes.container.CommonRenderableContainerNode;
import com.github.weisj.jsvg.rh.parser.DomProcessor;
import com.github.weisj.jsvg.rh.parser.LoaderContext;
import com.github.weisj.jsvg.rh.parser.css.CssParser;
import com.github.weisj.jsvg.rh.parser.css.StyleSheet;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public final class SVGDocumentBuilder {
   @NotNull
   private final ParsedDocument parsedDocument;
   @NotNull
   private final List<C_694602> useElements = new ArrayList<>();
   @NotNull
   private final List<ParsedElement> styleElements = new ArrayList<>();
   @NotNull
   private final List<StyleSheet> styleSheets = new ArrayList<>();
   @NotNull
   private final Deque<ParsedElement> currentNodeStack = new ArrayDeque<>();
   @NotNull
   private final LoaderContext loaderContext;
   @NotNull
   private final NodeSupplier nodeSupplier;
   private ParsedElement rootNode;

   public SVGDocumentBuilder(@Nullable URI rootURI, @NotNull LoaderContext loaderContext, @NotNull NodeSupplier nodeSupplier) {
      LoadHelper loadHelper = new LoadHelper(new AttributeParser(loaderContext.paintParser()), loaderContext);
      this.loaderContext = loaderContext;
      this.nodeSupplier = nodeSupplier;
      this.parsedDocument = new ParsedDocument(rootURI, loaderContext, loadHelper);
   }

   @Internal
   @NotNull
   ParsedDocument parsedDocument() {
      return this.parsedDocument;
   }

   public void startDocument() {
      if (this.rootNode != null) {
         throw new IllegalStateException("Document already started");
      }
   }

   public void endDocument() {
      if (this.rootNode == null) {
         throw new IllegalStateException("Document is empty");
      }
   }

   public boolean startElement(@NotNull String tagName, @NotNull Map<String, String> attributes) {
      ParsedElement parentElement = !this.currentNodeStack.isEmpty() ? this.currentNodeStack.peek() : null;
      if (parentElement != null) {
         this.flushText(parentElement, true);
      }

      SVGNode newNode = this.nodeSupplier.create(tagName);
      if (newNode == null) {
         return false;
      } else {
         AttributeNode attributeNode = new AttributeNode(tagName, attributes, this.styleSheets);
         String id = attributes.get("id");
         ParsedElement parsedElement = new ParsedElement(id, this.parsedDocument, parentElement, attributeNode, newNode);
         attributeNode.setElement(parsedElement);
         if (id != null && !this.parsedDocument.hasElementWithId(id)) {
            this.parsedDocument.registerNamedElement(id, parsedElement);
         }

         if (parentElement != null) {
            parentElement.addChild(parsedElement);
         }

         if (this.rootNode == null) {
            this.rootNode = parsedElement;
         }

         if (parsedElement.node() instanceof Style) {
            this.styleElements.add(parsedElement);
         }

         if (parsedElement.node() instanceof C_694602) {
            this.useElements.add((C_694602)parsedElement.node());
         }

         this.currentNodeStack.push(parsedElement);
         return true;
      }
   }

   public void addTextContent(@NotNull char[] characterData, int startOffset, int endOffset) {
      if (this.currentNodeStack.isEmpty()) {
         throw new IllegalStateException("Adding text content without a current node");
      } else {
         ParsedElement currentElement = this.currentNodeStack.peek();
         if (currentElement.characterDataParser != null) {
            currentElement.characterDataParser.append(characterData, startOffset, endOffset);
         }
      }
   }

   public void endElement(@NotNull String tagName) {
      if (this.currentNodeStack.isEmpty()) {
         throw new IllegalStateException("No current node to end");
      } else {
         ParsedElement currentElement = this.currentNodeStack.pop();
         String currentNodeTagName = currentElement.attributeNode().tagName();
         if (!currentNodeTagName.equals(tagName)) {
            throw new IllegalStateException(String.format("Closing tag %s doesn't match current node %s)", tagName, currentNodeTagName));
         } else {
            this.flushText(currentElement, false);
         }
      }
   }

   private void flushText(@NotNull ParsedElement element, boolean segmentBreak) {
      if (element.characterDataParser != null && element.characterDataParser.canFlush(segmentBreak)) {
         element.textContent().currentContentList().add(new StringSegment(element.characterDataParser.flush(segmentBreak)));
      }
   }

   void preProcess() {
      if (this.rootNode == null) {
         throw new IllegalStateException("No root node");
      } else {
         DomProcessor preProcessor = this.loaderContext.preProcessor();
         if (preProcessor != null) {
            preProcessor.process(this.rootNode);
         }
      }
   }

   @NotNull
   public SVGDocument build() {
      this.preProcess();
      this.processStyleSheets();
      this.rootNode.build(0);
      this.validatePathCount();
      this.validateUseElementsDepth();
      return DocumentConstructorAccessor.constructor().create((C_7D3DF3)this.rootNode.node());
   }

   private void processStyleSheets() {
      if (!this.styleElements.isEmpty()) {
         CssParser cssParser = this.loaderContext.cssParser();

         for (ParsedElement styleElement : this.styleElements) {
            styleElement.build(0);
            Style styleNode = (Style)styleElement.node();
            styleNode.parseStyleSheet(cssParser);
            this.styleSheets.add(styleNode.styleSheet());
         }
      }
   }

   private void validatePathCount() {
      int pathCount = this.rootNode.outgoingPaths();
      int maxPathCount = this.parsedDocument.loaderContext().documentLimits().maxPathCount();
      if (pathCount > maxPathCount) {
         throw new IllegalStateException(
            String.format("Maximum count of rendered element instances exceeded %d > %d.%n", pathCount, maxPathCount)
               + "Note: You can configure this using LoaderContext#documentLimits()"
         );
      }
   }

   private void validateUseElementsDepth() {
      if (!this.useElements.isEmpty()) {
         Map<SVGNode, Integer> checkedNodes = new HashMap<>();
         int useNestingLimit = this.parsedDocument.loaderContext().documentLimits().maxUseNestingDepth();

         for (C_694602 useElement : this.useElements) {
            int depth = this.nestingDepthOf(useElement, checkedNodes);
            if (depth > useNestingLimit) {
               throw new IllegalStateException(
                  String.format("Maximum nesting depth for <use> exceeded %d > %d starting from node with id '%s'%n", depth, useNestingLimit, useElement.id())
                     + "Note: You can configure this using LoaderContext#documentLimits()"
               );
            }
         }
      }
   }

   private int nestingDepthOf(@NotNull SVGNode node, @NotNull Map<SVGNode, Integer> checkedNodes) {
      int cached = checkedNodes.getOrDefault(node, -1);
      if (cached >= 0) {
         return cached;
      } else {
         int depth = 0;
         if (node instanceof C_694602) {
            SVGNode referenced = ((C_694602)node).referencedNode();
            if (referenced != null) {
               depth = this.nestingDepthOf(referenced, checkedNodes) + 1;
            }
         } else if (node instanceof CommonRenderableContainerNode) {
            for (SVGNode child : ((CommonRenderableContainerNode)node).children()) {
               depth = Math.max(depth, this.nestingDepthOf(child, checkedNodes));
            }
         }

         checkedNodes.put(node, depth);
         return depth;
      }
   }
}

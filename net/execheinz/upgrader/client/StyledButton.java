/*    */ package net.execheinz.upgrader.client;
/*    */ 
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.gui.Font;
/*    */ import net.minecraft.client.gui.GuiGraphics;
/*    */ import net.minecraft.client.gui.components.Button;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.network.chat.FormattedText;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StyledButton
/*    */   extends Button
/*    */ {
/*    */   private static final int DISABLED_BORDER = -14012612;
/*    */   private static final int DISABLED_TOP = -14209992;
/*    */   private static final int DISABLED_BOTTOM = -14670802;
/*    */   private static final int DISABLED_TEXT = -10854030;
/*    */   private final int border;
/*    */   private final int top;
/*    */   private final int bottom;
/*    */   private final int textColor;
/*    */   private final int chevronColor;
/*    */   
/*    */   public StyledButton(int x, int y, int width, int height, Component message, int border, int top, int bottom, int textColor, int chevronColor, Button.OnPress onPress) {
/* 29 */     super(x, y, width, height, message, onPress, f_252438_);
/* 30 */     this.border = border;
/* 31 */     this.top = top;
/* 32 */     this.bottom = bottom;
/* 33 */     this.textColor = textColor;
/* 34 */     this.chevronColor = chevronColor;
/*    */   }
/*    */   
/*    */   public static StyledButton gold(int x, int y, int width, int height, Component message, Button.OnPress onPress) {
/* 38 */     return new StyledButton(x, y, width, height, message, -9546730, -2049979, -5209569, -14411261, -14411261, onPress);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static StyledButton chip(int x, int y, int width, int height, Component message, int textColor, Button.OnPress onPress) {
/* 44 */     return new StyledButton(x, y, width, height, message, -13024934, -14275526, -14802130, textColor, 0, onPress);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
/* 60 */     int x1 = m_252754_(), y1 = m_252907_(), x2 = x1 + this.f_93618_, y2 = y1 + this.f_93619_;
/* 61 */     boolean lit = (this.f_93623_ && m_274382_());
/*    */     
/* 63 */     int borderColor = this.f_93623_ ? (lit ? WheelRenderer.lerpColor(this.border, -1, 0.35F) : this.border) : -14012612;
/* 64 */     int topColor = this.f_93623_ ? (lit ? WheelRenderer.lerpColor(this.top, -1, 0.18F) : this.top) : -14209992;
/* 65 */     int bottomColor = this.f_93623_ ? (lit ? WheelRenderer.lerpColor(this.bottom, -1, 0.18F) : this.bottom) : -14670802;
/*    */     
/* 67 */     WheelRenderer.card(graphics, x1, y1, x2, y2, 4, borderColor, topColor, bottomColor);
/*    */     
/* 69 */     Font font = (Minecraft.m_91087_()).f_91062_;
/* 70 */     int labelColor = this.f_93623_ ? this.textColor : -10854030;
/* 71 */     int textWidth = font.m_92852_((FormattedText)m_6035_());
/* 72 */     int chevronSpace = (this.chevronColor != 0) ? 12 : 0;
/* 73 */     int textX = x1 + (this.f_93618_ - textWidth + chevronSpace) / 2;
/* 74 */     int textY = y1 + (this.f_93619_ - 8) / 2;
/*    */     
/* 76 */     if (this.chevronColor != 0) {
/* 77 */       drawChevron(graphics, textX - 11, textY + 1, this.f_93623_ ? this.chevronColor : -10854030);
/*    */     }
/* 79 */     graphics.m_280614_(font, m_6035_(), textX, textY, labelColor, false);
/*    */   }
/*    */ 
/*    */   
/*    */   private static void drawChevron(GuiGraphics graphics, int x, int y, int color) {
/* 84 */     for (int row = 0; row < 3; row++) {
/* 85 */       graphics.m_280509_(x + 3 - row, y + row, x + 4 - row, y + row + 1, color);
/* 86 */       graphics.m_280509_(x + 3 + row, y + row, x + 4 + row, y + row + 1, color);
/* 87 */       graphics.m_280509_(x + 3 - row, y + row + 3, x + 4 - row, y + row + 4, color);
/* 88 */       graphics.m_280509_(x + 3 + row, y + row + 3, x + 4 + row, y + row + 4, color);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\client\StyledButton.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.execheinz.upgrader.client;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.mojang.blaze3d.vertex.BufferBuilder;
/*     */ import com.mojang.blaze3d.vertex.DefaultVertexFormat;
/*     */ import com.mojang.blaze3d.vertex.Tesselator;
/*     */ import com.mojang.blaze3d.vertex.VertexFormat;
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.client.gui.GuiGraphics;
/*     */ import net.minecraft.client.renderer.GameRenderer;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class WheelRenderer
/*     */ {
/*     */   private static final int AA = 4;
/*     */   private static Sink capture;
/*     */   
/*     */   public static void arc(GuiGraphics graphics, float cx, float cy, float innerRadius, float outerRadius, float startDeg, float sweepDeg, int argb) {
/*  31 */     arc(graphics, cx, cy, innerRadius, outerRadius, startDeg, sweepDeg, argb, argb);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void arc(GuiGraphics graphics, float cx, float cy, float innerRadius, float outerRadius, float startDeg, float sweepDeg, int fromArgb, int toArgb) {
/*  37 */     if (sweepDeg <= 0.0F)
/*  38 */       return;  sweepDeg = Math.min(sweepDeg, 360.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  43 */     int segments = Math.max(2, Math.round(sweepDeg / 2.0F));
/*  44 */     Matrix4f matrix = graphics.m_280168_().m_85850_().m_252922_();
/*     */     
/*  46 */     BufferBuilder buffer = begin(graphics, VertexFormat.Mode.TRIANGLE_STRIP);
/*  47 */     for (int i = 0; i <= segments; i++) {
/*  48 */       float t = i / segments;
/*  49 */       int color = lerpColor(fromArgb, toArgb, t);
/*  50 */       double angle = Math.toRadians((startDeg + sweepDeg * t));
/*  51 */       float sin = (float)Math.sin(angle);
/*  52 */       float cos = (float)Math.cos(angle);
/*  53 */       vertex(buffer, matrix, cx + sin * outerRadius, cy - cos * outerRadius, color);
/*  54 */       vertex(buffer, matrix, cx + sin * innerRadius, cy - cos * innerRadius, color);
/*     */     } 
/*  56 */     end(buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void movingArc(GuiGraphics graphics, float cx, float cy, float innerRadius, float outerRadius, float startDeg, float sweepDeg, int argb) {
/*  69 */     if (sweepDeg <= 0.0F)
/*  70 */       return;  sweepDeg = Math.min(sweepDeg, 360.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     arc(graphics, cx, cy, innerRadius, outerRadius, startDeg, sweepDeg, argb);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void disc(GuiGraphics graphics, float cx, float cy, float radius, int argb) {
/*  80 */     arc(graphics, cx, cy, 0.0F, radius, 0.0F, 360.0F, argb);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void tickRing(GuiGraphics graphics, float cx, float cy, float innerRadius, float outerRadius, float rotationDeg, int count, int majorEvery, int minorArgb, int majorArgb) {
/*  87 */     Matrix4f matrix = graphics.m_280168_().m_85850_().m_252922_();
/*  88 */     BufferBuilder buffer = begin(graphics, VertexFormat.Mode.QUADS);
/*     */ 
/*     */     
/*  91 */     for (int i = 0; i < count; i++) {
/*  92 */       boolean major = (i % majorEvery == 0);
/*  93 */       int color = major ? majorArgb : minorArgb;
/*  94 */       float inner = major ? (innerRadius - 1.5F) : innerRadius;
/*  95 */       float outer = major ? (outerRadius + 1.0F) : outerRadius;
/*  96 */       float half = major ? 0.9F : 0.5F;
/*     */       
/*  98 */       double angle = Math.toRadians((rotationDeg + 360.0F * i / count));
/*  99 */       float sin = (float)Math.sin(angle);
/* 100 */       float cos = (float)Math.cos(angle);
/*     */       
/* 102 */       float px = cos * half;
/* 103 */       float py = sin * half;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 112 */       vertex(buffer, matrix, cx + sin * outer + px, cy - cos * outer + py, color);
/* 113 */       vertex(buffer, matrix, cx + sin * inner + px, cy - cos * inner + py, color);
/* 114 */       vertex(buffer, matrix, cx + sin * inner - px, cy - cos * inner - py, color);
/* 115 */       vertex(buffer, matrix, cx + sin * outer - px, cy - cos * outer - py, color);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 120 */     end(buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pointer(GuiGraphics graphics, float cx, float cy, float tipRadius, float baseRadius, float angleDeg, float halfWidth, int argb) {
/* 130 */     double angle = Math.toRadians(angleDeg);
/* 131 */     float sin = (float)Math.sin(angle);
/* 132 */     float cos = (float)Math.cos(angle);
/*     */     
/* 134 */     float ux = sin, uy = -cos;
/* 135 */     float tx = cos, ty = sin;
/*     */     
/* 137 */     float baseX = cx + ux * baseRadius;
/* 138 */     float baseY = cy + uy * baseRadius;
/* 139 */     triangle(graphics, cx + ux * tipRadius, cy + uy * tipRadius, baseX + tx * halfWidth, baseY + ty * halfWidth, baseX - tx * halfWidth, baseY - ty * halfWidth, argb);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void triangle(GuiGraphics graphics, float x1, float y1, float x2, float y2, float x3, float y3, int argb) {
/* 150 */     Matrix4f matrix = graphics.m_280168_().m_85850_().m_252922_();
/* 151 */     BufferBuilder buffer = begin(graphics, VertexFormat.Mode.QUADS);
/* 152 */     vertex(buffer, matrix, x1, y1, argb);
/* 153 */     vertex(buffer, matrix, x2, y2, argb);
/* 154 */     vertex(buffer, matrix, x3, y3, argb);
/* 155 */     vertex(buffer, matrix, x3, y3, argb);
/* 156 */     end(buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void hexGrid(GuiGraphics graphics, int x1, int y1, int x2, int y2, float size, int argb) {
/* 169 */     graphics.m_280588_(x1, y1, x2, y2);
/* 170 */     Matrix4f matrix = graphics.m_280168_().m_85850_().m_252922_();
/* 171 */     BufferBuilder buffer = begin(graphics, VertexFormat.Mode.QUADS);
/*     */     
/* 173 */     float stepX = size * 1.5F;
/* 174 */     float stepY = (float)(Math.sqrt(3.0D) * size);
/* 175 */     int cols = (int)Math.ceil(((x2 - x1) / stepX)) + 2;
/* 176 */     int rows = (int)Math.ceil(((y2 - y1) / stepY)) + 2;
/*     */     
/* 178 */     for (int col = -1; col < cols; col++) {
/* 179 */       for (int row = -1; row < rows; row++) {
/* 180 */         float cx = x1 + col * stepX;
/* 181 */         float cy = y1 + row * stepY + ((col % 2 == 0) ? 0.0F : (stepY * 0.5F));
/* 182 */         for (int edge = 0; edge < 6; edge++) {
/* 183 */           double a1 = Math.toRadians(60.0D * edge);
/* 184 */           double a2 = Math.toRadians(60.0D * (edge + 1));
/* 185 */           segment(buffer, matrix, cx + 
/* 186 */               (float)Math.cos(a1) * size, cy + (float)Math.sin(a1) * size, cx + 
/* 187 */               (float)Math.cos(a2) * size, cy + (float)Math.sin(a2) * size, 0.5F, argb);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 192 */     end(buffer);
/* 193 */     graphics.m_280618_();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void roundedRect(GuiGraphics graphics, int x1, int y1, int x2, int y2, int radius, int topArgb, int bottomArgb) {
/* 200 */     int height = y2 - y1;
/* 201 */     if (height <= 0 || x2 <= x1)
/* 202 */       return;  radius = Math.min(radius, Math.min(height / 2, (x2 - x1) / 2));
/*     */     
/* 204 */     for (int y = y1; y < y2; y++) {
/* 205 */       int fromEdge = Math.min(y - y1, y2 - 1 - y);
/* 206 */       int inset = (fromEdge >= radius) ? 0 : (radius - (int)Math.round(
/* 207 */           Math.sqrt((radius * radius - (radius - 1 - fromEdge) * (radius - 1 - fromEdge)))));
/* 208 */       int color = lerpColor(topArgb, bottomArgb, (y - y1) / Math.max(1, height - 1));
/* 209 */       target(graphics).run(x1 + inset, y, x2 - inset, color);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void roundedRect(GuiGraphics graphics, int x1, int y1, int x2, int y2, int radius, int argb) {
/* 214 */     roundedRect(graphics, x1, y1, x2, y2, radius, argb, argb);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void card(GuiGraphics graphics, int x1, int y1, int x2, int y2, int radius, int borderArgb, int topArgb, int bottomArgb) {
/* 220 */     roundedRect(graphics, x1, y1, x2, y2, radius, borderArgb);
/* 221 */     roundedRect(graphics, x1 + 1, y1 + 1, x2 - 1, y2 - 1, Math.max(1, radius - 1), topArgb, bottomArgb);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int chanceColor(float chance) {
/* 226 */     float t = Math.min(1.0F, (float)Math.sqrt(Math.max(0.0F, chance)));
/* 227 */     int r = (int)(232.0F + -156.0F * t);
/* 228 */     int g = (int)(59.0F + 158.0F * t);
/* 229 */     int b = (int)(59.0F + 41.0F * t);
/* 230 */     return 0xFF000000 | r << 16 | g << 8 | b;
/*     */   }
/*     */   
/*     */   public static int lerpColor(int from, int to, float t) {
/* 234 */     if (from == to) return from; 
/* 235 */     t = Math.max(0.0F, Math.min(1.0F, t));
/* 236 */     int a = lerpChannel(from >>> 24, to >>> 24, t);
/* 237 */     int r = lerpChannel(from >> 16 & 0xFF, to >> 16 & 0xFF, t);
/* 238 */     int g = lerpChannel(from >> 8 & 0xFF, to >> 8 & 0xFF, t);
/* 239 */     int b = lerpChannel(from & 0xFF, to & 0xFF, t);
/* 240 */     return a << 24 | r << 16 | g << 8 | b;
/*     */   }
/*     */   
/*     */   private static int lerpChannel(int from, int to, float t) {
/* 244 */     return (int)(from + (to - from) * t) & 0xFF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void cached(GuiGraphics graphics, String slot, Object key, int x, int y, int width, int height, Runnable painter) {
/* 280 */     painter.run();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void rows(Sink sink, int minX, int minY, int maxX, int maxY, Sampler sampler) {
/* 407 */     for (int y = minY; y < maxY; y++) {
/* 408 */       int runStart = -1;
/* 409 */       int runColor = 0;
/* 410 */       for (int x = minX; x <= maxX; x++) {
/* 411 */         int color = (x < maxX) ? sampler.at(x, y) : 0;
/*     */         
/* 413 */         if (color != 0 && runStart < 0) {
/* 414 */           runStart = x;
/* 415 */           runColor = color;
/* 416 */         } else if (runStart >= 0 && color != runColor) {
/* 417 */           sink.run(runStart, y, x, runColor);
/* 418 */           runStart = (color != 0) ? x : -1;
/* 419 */           runColor = color;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Sink target(GuiGraphics graphics) {
/* 433 */     return (capture != null) ? capture : ((x1, y, x2, argb) -> graphics.m_280509_(x1, y, x2, y + 1, argb));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void rect(GuiGraphics graphics, int x1, int y1, int x2, int y2, int argb) {
/* 441 */     if (capture == null) {
/* 442 */       graphics.m_280509_(x1, y1, x2, y2, argb);
/*     */       return;
/*     */     } 
/* 445 */     for (int y = y1; y < y2; ) { capture.run(x1, y, x2, argb); y++; }
/*     */   
/*     */   }
/*     */   
/*     */   private static Sampler hard(Mask mask, Shade shade) {
/* 450 */     return (x, y) -> mask.test(x + 0.5F, y + 0.5F) ? shade.at(x + 0.5F, y + 0.5F) : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Sampler soft(Mask mask, Shade shade) {
/* 462 */     return (x, y) -> {
/*     */         int hits = 0;
/*     */         for (int sy = 0; sy < 4; sy++) {
/*     */           float py = y + (sy + 0.5F) / 4.0F;
/*     */           for (int sx = 0; sx < 4; sx++) {
/*     */             if (mask.test(x + (sx + 0.5F) / 4.0F, py))
/*     */               hits++; 
/*     */           } 
/*     */         } 
/*     */         if (hits == 0)
/*     */           return 0; 
/*     */         int argb = shade.at(x + 0.5F, y + 0.5F);
/*     */         int alpha = (argb >>> 24) * hits / 16;
/*     */         return (alpha == 0) ? 0 : (alpha << 24 | argb & 0xFFFFFF);
/*     */       };
/*     */   }
/*     */   
/*     */   private static float bearing(float dx, float dy) {
/* 480 */     float deg = (float)Math.toDegrees(Math.atan2(dx, -dy));
/* 481 */     return (deg < 0.0F) ? (deg + 360.0F) : deg;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void arcFill(GuiGraphics graphics, float cx, float cy, float innerRadius, float outerRadius, float startDeg, float sweepDeg, int fromArgb, int toArgb, boolean smooth) {
/* 487 */     float inner2 = innerRadius * innerRadius;
/* 488 */     float outer2 = outerRadius * outerRadius;
/* 489 */     boolean full = (sweepDeg >= 360.0F);
/* 490 */     float sweep = sweepDeg;
/*     */     
/* 492 */     float wrapped = startDeg % 360.0F;
/* 493 */     float start = (wrapped < 0.0F) ? (wrapped + 360.0F) : wrapped;
/*     */     
/* 495 */     Mask mask = (px, py) -> {
/*     */         float dx = px - cx; float dy = py - cy; float d2 = dx * dx + dy * dy; if (d2 < inner2 || d2 > outer2)
/*     */           return false; 
/*     */         if (full)
/*     */           return true; 
/*     */         float delta = bearing(dx, dy) - start;
/*     */         if (delta < 0.0F)
/*     */           delta += 360.0F; 
/*     */         return (delta <= sweep);
/*     */       };
/* 505 */     Shade shade = (px, py) -> {
/*     */         if (fromArgb == toArgb)
/*     */           return fromArgb; 
/*     */         float delta = bearing(px - cx, py - cy) - start;
/*     */         if (delta < 0.0F)
/*     */           delta += 360.0F; 
/*     */         return lerpColor(fromArgb, toArgb, (sweep <= 0.0F) ? 0.0F : (delta / sweep));
/*     */       };
/* 513 */     (new float[4])[0] = cx - outerRadius; (new float[4])[1] = cy - outerRadius; (new float[4])[2] = cx + outerRadius; (new float[4])[3] = cy + outerRadius;
/* 514 */     float[] box = full ? new float[4] : sectorBounds(cx, cy, innerRadius, outerRadius, start, sweep);
/*     */     
/* 516 */     rows(target(graphics), 
/* 517 */         Math.round(box[0]) - 1, Math.round(box[1]) - 1, 
/* 518 */         Math.round(box[2]) + 1, Math.round(box[3]) + 1, 
/* 519 */         smooth ? soft(mask, shade) : hard(mask, shade));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static float[] sectorBounds(float cx, float cy, float innerRadius, float outerRadius, float startDeg, float sweepDeg) {
/* 528 */     float minX = Float.MAX_VALUE, minY = Float.MAX_VALUE;
/* 529 */     float maxX = -3.4028235E38F, maxY = -3.4028235E38F;
/*     */     
/* 531 */     for (int edge = 0; edge < 2; edge++) {
/* 532 */       double angle = Math.toRadians((startDeg + ((edge == 0) ? 0.0F : sweepDeg)));
/* 533 */       float sin = (float)Math.sin(angle);
/* 534 */       float cos = (float)Math.cos(angle);
/* 535 */       for (int ring = 0; ring < 2; ring++) {
/* 536 */         float radius = (ring == 0) ? innerRadius : outerRadius;
/* 537 */         float x = cx + sin * radius;
/* 538 */         float y = cy - cos * radius;
/* 539 */         minX = Math.min(minX, x);
/* 540 */         maxX = Math.max(maxX, x);
/* 541 */         minY = Math.min(minY, y);
/* 542 */         maxY = Math.max(maxY, y);
/*     */       } 
/*     */     } 
/*     */     
/* 546 */     for (int quarter = 0; quarter < 4; quarter++) {
/* 547 */       float deg = quarter * 90.0F;
/* 548 */       float delta = deg - startDeg;
/* 549 */       if (delta < 0.0F) delta += 360.0F; 
/* 550 */       if (delta <= sweepDeg) {
/*     */         
/* 552 */         double angle = Math.toRadians(deg);
/* 553 */         float x = cx + (float)Math.sin(angle) * outerRadius;
/* 554 */         float y = cy - (float)Math.cos(angle) * outerRadius;
/* 555 */         minX = Math.min(minX, x);
/* 556 */         maxX = Math.max(maxX, x);
/* 557 */         minY = Math.min(minY, y);
/* 558 */         maxY = Math.max(maxY, y);
/*     */       } 
/*     */     } 
/* 561 */     return new float[] { minX, minY, maxX, maxY };
/*     */   }
/*     */ 
/*     */   
/*     */   private static void quadRuns(Sink sink, float[] xs, float[] ys, int argb, boolean smooth) {
/* 566 */     float minX = Math.min(Math.min(xs[0], xs[1]), Math.min(xs[2], xs[3]));
/* 567 */     float maxX = Math.max(Math.max(xs[0], xs[1]), Math.max(xs[2], xs[3]));
/* 568 */     float minY = Math.min(Math.min(ys[0], ys[1]), Math.min(ys[2], ys[3]));
/* 569 */     float maxY = Math.max(Math.max(ys[0], ys[1]), Math.max(ys[2], ys[3]));
/*     */     
/* 571 */     Mask mask = (px, py) -> {
/*     */         boolean neg = false; boolean pos = false; for (int i = 0; i < 4; i++) {
/*     */           int j = i + 1 & 0x3;
/*     */           float cross = (xs[j] - xs[i]) * (py - ys[i]) - (ys[j] - ys[i]) * (px - xs[i]);
/*     */           if (cross < -1.0E-4F)
/*     */             neg = true; 
/*     */           if (cross > 1.0E-4F)
/*     */             pos = true; 
/*     */           if (neg && pos)
/*     */             return false; 
/*     */         } 
/*     */         return true;
/*     */       };
/* 584 */     Shade shade = (px, py) -> argb;
/*     */     
/* 586 */     rows(sink, (int)Math.floor(minX), (int)Math.floor(minY), 
/* 587 */         (int)Math.ceil(maxX) + 1, (int)Math.ceil(maxY) + 1, 
/* 588 */         smooth ? soft(mask, shade) : hard(mask, shade));
/*     */   }
/*     */   
/*     */   private static void quadFill(GuiGraphics graphics, float[] xs, float[] ys, int argb, boolean smooth) {
/* 592 */     quadRuns(target(graphics), xs, ys, argb, smooth);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void triangleFill(GuiGraphics graphics, float x1, float y1, float x2, float y2, float x3, float y3, int argb, boolean smooth) {
/* 598 */     quadFill(graphics, new float[] { x1, x2, x3, x3 }, new float[] { y1, y2, y3, y3 }, argb, smooth);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void segmentRuns(Sink sink, float x1, float y1, float x2, float y2, float halfWidth, int argb) {
/* 604 */     float dx = x2 - x1;
/* 605 */     float dy = y2 - y1;
/* 606 */     float length = (float)Math.sqrt((dx * dx + dy * dy));
/* 607 */     if (length < 1.0E-4F)
/* 608 */       return;  float nx = -dy / length * halfWidth;
/* 609 */     float ny = dx / length * halfWidth;
/* 610 */     quadRuns(sink, new float[] { x1 + nx, x2 + nx, x2 - nx, x1 - nx }, new float[] { y1 + ny, y2 + ny, y2 - ny, y1 - ny }, argb, false);
/*     */   }
/*     */   private static interface Sink {
/*     */     void run(int param1Int1, int param1Int2, int param1Int3, int param1Int4); }
/*     */   private static interface Sampler {
/*     */     int at(int param1Int1, int param1Int2); }
/*     */   
/*     */   private static interface Mask {
/*     */     boolean test(float param1Float1, float param1Float2); }
/*     */   
/*     */   private static interface Shade {
/*     */     int at(float param1Float1, float param1Float2); }
/*     */   
/*     */   private static final class HexRuns { private int x1;
/*     */     private int y1;
/*     */     private int x2;
/* 626 */     private int[] runs = new int[0]; private int y2; private int argb; private float size;
/*     */     
/*     */     boolean holds(int x1, int y1, int x2, int y2, float size, int argb) {
/* 629 */       return (this.runs.length > 0 && this.x1 == x1 && this.y1 == y1 && this.x2 == x2 && this.y2 == y2 && this.size == size && this.argb == argb);
/*     */     }
/*     */ 
/*     */     
/*     */     void draw(GuiGraphics graphics) {
/* 634 */       for (int i = 0; i < this.runs.length; i += 3) {
/* 635 */         WheelRenderer.target(graphics).run(this.runs[i], this.runs[i + 1], this.runs[i + 2], this.argb);
/*     */       }
/*     */     } }
/*     */ 
/*     */   
/* 640 */   private static final HexRuns[] HEX_CACHE = new HexRuns[] { new HexRuns(), new HexRuns() }; private static int hexSlot;
/*     */   private static final int OFFSET = 32768;
/*     */   
/*     */   private static HexRuns hexRuns(int x1, int y1, int x2, int y2, float size, int argb) {
/* 644 */     for (HexRuns cached : HEX_CACHE) {
/* 645 */       if (cached.holds(x1, y1, x2, y2, size, argb)) return cached;
/*     */     
/*     */     } 
/* 648 */     HexRuns target = HEX_CACHE[hexSlot];
/* 649 */     hexSlot = (hexSlot + 1) % HEX_CACHE.length;
/* 650 */     target.x1 = x1;
/* 651 */     target.y1 = y1;
/* 652 */     target.x2 = x2;
/* 653 */     target.y2 = y2;
/* 654 */     target.size = size;
/* 655 */     target.argb = argb;
/* 656 */     target.runs = merge(collectHex(x1, y1, x2, y2, size, argb));
/* 657 */     return target;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static long[] collectHex(int x1, int y1, int x2, int y2, float size, int argb) {
/* 665 */     long[][] packed = { new long[4096] };
/* 666 */     int[] count = { 0 };
/*     */     
/* 668 */     Sink sink = (runX1, y, runX2, colour) -> {
/*     */         int from = Math.max(runX1, x1); int to = Math.min(runX2, x2);
/*     */         if (from >= to || y < y1 || y >= y2)
/*     */           return; 
/*     */         if (count[0] == (packed[0]).length)
/*     */           packed[0] = Arrays.copyOf(packed[0], count[0] * 2); 
/*     */         count[0] = count[0] + 1;
/*     */         packed[0][count[0]] = (y + 32768) << 40L | (from + 32768) << 20L | (to + 32768);
/*     */       };
/* 677 */     float stepX = size * 1.5F;
/* 678 */     float stepY = (float)(Math.sqrt(3.0D) * size);
/* 679 */     int cols = (int)Math.ceil(((x2 - x1) / stepX)) + 2;
/* 680 */     int rows = (int)Math.ceil(((y2 - y1) / stepY)) + 2;
/*     */     
/* 682 */     for (int col = -1; col < cols; col++) {
/* 683 */       for (int row = -1; row < rows; row++) {
/* 684 */         float cx = x1 + col * stepX;
/* 685 */         float cy = y1 + row * stepY + ((col % 2 == 0) ? 0.0F : (stepY * 0.5F));
/* 686 */         for (int edge = 0; edge < 6; edge++) {
/* 687 */           double a1 = Math.toRadians(60.0D * edge);
/* 688 */           double a2 = Math.toRadians(60.0D * (edge + 1));
/* 689 */           segmentRuns(sink, cx + 
/* 690 */               (float)Math.cos(a1) * size, cy + (float)Math.sin(a1) * size, cx + 
/* 691 */               (float)Math.cos(a2) * size, cy + (float)Math.sin(a2) * size, 0.5F, argb);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 697 */     long[] all = Arrays.copyOf(packed[0], count[0]);
/* 698 */     Arrays.sort(all);
/* 699 */     return all;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int[] merge(long[] sorted) {
/* 707 */     int[] out = new int[sorted.length * 3];
/* 708 */     int count = 0;
/*     */     
/* 710 */     for (long entry : sorted) {
/* 711 */       int y = (int)(entry >>> 40L) - 32768;
/* 712 */       int from = (int)(entry >>> 20L & 0xFFFFFL) - 32768;
/* 713 */       int to = (int)(entry & 0xFFFFFL) - 32768;
/*     */       
/* 715 */       if (count > 0 && out[count - 2] == y && from <= out[count - 1]) {
/* 716 */         out[count - 1] = Math.max(out[count - 1], to);
/*     */       } else {
/*     */         
/* 719 */         out[count++] = from;
/* 720 */         out[count++] = y;
/* 721 */         out[count++] = to;
/*     */       } 
/* 723 */     }  return Arrays.copyOf(out, count);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static BufferBuilder begin(GuiGraphics graphics, VertexFormat.Mode mode) {
/* 769 */     graphics.m_280262_();
/* 770 */     RenderSystem.enableBlend();
/* 771 */     RenderSystem.defaultBlendFunc();
/* 772 */     RenderSystem.disableCull();
/* 773 */     RenderSystem.setShader(GameRenderer::m_172811_);
/* 774 */     BufferBuilder buffer = Tesselator.m_85913_().m_85915_();
/* 775 */     buffer.m_166779_(mode, DefaultVertexFormat.f_85815_);
/* 776 */     return buffer;
/*     */   }
/*     */   
/*     */   private static void end(BufferBuilder buffer) {
/* 780 */     Tesselator.m_85913_().m_85914_();
/* 781 */     RenderSystem.enableCull();
/* 782 */     RenderSystem.disableBlend();
/*     */   }
/*     */   
/*     */   private static void vertex(BufferBuilder buffer, Matrix4f matrix, float x, float y, int argb) {
/* 786 */     buffer.m_252986_(matrix, x, y, 0.0F)
/* 787 */       .m_6122_(argb >> 16 & 0xFF, argb >> 8 & 0xFF, argb & 0xFF, argb >>> 24)
/* 788 */       .m_5752_();
/*     */   }
/*     */ 
/*     */   
/*     */   private static void segment(BufferBuilder buffer, Matrix4f matrix, float x1, float y1, float x2, float y2, float halfWidth, int argb) {
/* 793 */     float dx = x2 - x1;
/* 794 */     float dy = y2 - y1;
/* 795 */     float length = (float)Math.sqrt((dx * dx + dy * dy));
/* 796 */     if (length < 1.0E-4F)
/* 797 */       return;  float nx = -dy / length * halfWidth;
/* 798 */     float ny = dx / length * halfWidth;
/*     */     
/* 800 */     vertex(buffer, matrix, x1 + nx, y1 + ny, argb);
/* 801 */     vertex(buffer, matrix, x2 + nx, y2 + ny, argb);
/* 802 */     vertex(buffer, matrix, x2 - nx, y2 - ny, argb);
/* 803 */     vertex(buffer, matrix, x1 - nx, y1 - ny, argb);
/*     */   }
/*     */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\client\WheelRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.execheinz.upgrader.client;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import java.util.function.DoubleSupplier;
/*     */ import net.execheinz.upgrader.UpgraderConfig;
/*     */ import net.execheinz.upgrader.menu.UpgraderMenu;
/*     */ import net.execheinz.upgrader.network.ClientboundUpgradeResultPacket;
/*     */ import net.execheinz.upgrader.network.ClientboundUpgraderSyncPacket;
/*     */ import net.execheinz.upgrader.network.ServerboundSetCountPacket;
/*     */ import net.execheinz.upgrader.network.ServerboundSetTargetPacket;
/*     */ import net.execheinz.upgrader.network.ServerboundStartUpgradePacket;
/*     */ import net.execheinz.upgrader.network.UpgraderNetwork;
/*     */ import net.execheinz.upgrader.value.UpgradeOdds;
/*     */ import net.minecraft.ChatFormatting;
/*     */ import net.minecraft.client.gui.GuiGraphics;
/*     */ import net.minecraft.client.gui.components.Button;
/*     */ import net.minecraft.client.gui.components.EditBox;
/*     */ import net.minecraft.client.gui.components.events.GuiEventListener;
/*     */ import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
/*     */ import net.minecraft.client.resources.sounds.SimpleSoundInstance;
/*     */ import net.minecraft.client.resources.sounds.SoundInstance;
/*     */ import net.minecraft.core.registries.BuiltInRegistries;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.network.chat.FormattedText;
/*     */ import net.minecraft.network.chat.MutableComponent;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundEvents;
/*     */ import net.minecraft.util.FormattedCharSequence;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.world.entity.player.Inventory;
/*     */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ItemLike;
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
/*     */ public class UpgraderScreen
/*     */   extends AbstractContainerScreen<UpgraderMenu>
/*     */ {
/*     */   static final int WIDTH = 288;
/*     */   static final int HEIGHT = 240;
/*     */   private static final int CARD_L_X1 = 8;
/*     */   private static final int CARD_R_X1 = 198;
/*     */   private static final int CARD_W = 82;
/*     */   private static final int CARD_Y1 = 22;
/*     */   private static final int CARD_Y2 = 116;
/*     */   static final int INPUT_X = 40;
/*     */   static final int INPUT_Y = 34;
/*     */   private static final int TARGET_X = 230;
/*     */   private static final int TARGET_Y = 34;
/*     */   private static final float WHEEL_CX = 144.0F;
/*     */   private static final float WHEEL_CY = 70.0F;
/*     */   private static final float RING_IN = 30.0F;
/*     */   private static final float RING_OUT = 41.0F;
/*     */   private static final float TICK_IN = 43.0F;
/*     */   private static final float TICK_OUT = 47.0F;
/*     */   private static final int HINT_Y = 56;
/*     */   private static final int ROW_Y = 122;
/*     */   private static final int ROW_H = 22;
/*     */   static final int INV_X = 63;
/*     */   static final int INV_Y = 160;
/*     */   static final int HOTBAR_Y = 218;
/*     */   private static final int PICKER_X1 = 8;
/*     */   private static final int PICKER_Y1 = 18;
/*  77 */   private int targetCount = 1; private static final int PICKER_X2 = 280; private static final int PICKER_Y2 = 232; private static final int GRID_X = 18; private static final int GRID_Y = 44; private static final int GRID_COLS = 14; private static final int GRID_ROWS = 9; private static final int CELL = 18; private static final int ROOT_BORDER = -13024934; private static final int ROOT_TOP = -15262940; private static final int ROOT_BOTTOM = -15789542; private static final int CARD_BORDER = -13749180; private static final int CARD_TOP = -14802128; private static final int CARD_BOTTOM = -15328732; private static final int HEX = 785097294; private static final int SLOT_BG = -16052974; private static final int SLOT_BORDER = -12761506; private static final int TEXT = -1643790; private static final int TEXT_DIM = -7892829; private static final int TRACK = -14538698; private static final int ZONE_FROM = -8090; private static final int ZONE_TO = -1144277;
/*     */   private static final int GOLD = -865972;
/*     */   private long inputValue;
/*     */   private long targetValue;
/*     */   private float chance;
/*     */   private int cooldownSeconds;
/*     */   private boolean spinning;
/*     */   private long spinStartMs;
/*     */   private long spinDurationMs;
/*     */   private float spinTotalAngle;
/*     */   private float spinChance;
/*     */   private boolean spinWin;
/*     */   private int spinTicks;
/*     */   private long resultFlashUntil;
/*     */   private boolean lastResultWin;
/*     */   private boolean spun;
/*     */   private boolean pickerOpen;
/*     */   private EditBox searchBox;
/*     */   private List<ItemStack> catalog;
/*  96 */   private List<ItemStack> filtered = List.of();
/*     */   
/*     */   private int scrollRow;
/*     */   private StyledButton upgradeButton;
/* 100 */   private final List<StyledButton> presets = new ArrayList<>(); private static final int AMOUNT_Y = 80;
/*     */   private static final int AMOUNT_H = 12;
/*     */   private static final int BAR_Y = 98;
/*     */   private static final int BAR_H = 5;
/*     */   private static final int PAD = 8;
/*     */   
/*     */   public UpgraderScreen(UpgraderMenu menu, Inventory inventory, Component title) {
/* 107 */     super((AbstractContainerMenu)menu, inventory, title);
/* 108 */     this.f_97726_ = 288;
/* 109 */     this.f_97727_ = 240;
/*     */     
/* 111 */     this.f_97730_ = 63;
/* 112 */     this.f_97731_ = 150;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_7856_() {
/* 117 */     super.m_7856_();
/* 118 */     this.presets.clear();
/*     */     
/* 120 */     this.upgradeButton = StyledButton.gold(this.f_97735_ + 8, this.f_97736_ + 122, 141, 22, 
/* 121 */         (Component)Component.m_237115_("gui.upgrader.upgrade"), b -> UpgraderNetwork.toServer(new ServerboundStartUpgradePacket()));
/*     */     
/* 123 */     m_142416_((GuiEventListener)this.upgradeButton);
/*     */     
/* 125 */     addPreset(0, "x2", -1643790, () -> targetValueFor(this.inputValue * 2.0D));
/* 126 */     addPreset(1, "x4", -1643790, () -> targetValueFor(this.inputValue * 4.0D));
/* 127 */     addPreset(2, "x8", -1643790, () -> targetValueFor(this.inputValue * 8.0D));
/* 128 */     addPreset(3, "30%", -1550516, () -> targetValueForChance(0.3D));
/* 129 */     addPreset(4, "50%", -865972, () -> targetValueForChance(0.5D));
/* 130 */     addPreset(5, "70%", -11740828, () -> targetValueForChance(0.7D));
/*     */     
/* 132 */     this
/* 133 */       .searchBox = new EditBox(this.f_96547_, this.f_97735_ + 14, this.f_97736_ + 24, 260, 14, (Component)Component.m_237115_("gui.upgrader.search"));
/* 134 */     this.searchBox.m_94199_(64);
/* 135 */     this.searchBox.m_257771_((Component)Component.m_237115_("gui.upgrader.search").m_130940_(ChatFormatting.DARK_GRAY));
/* 136 */     this.searchBox.m_94151_(text -> {
/*     */           this.scrollRow = 0;
/*     */           refilter();
/*     */         });
/*     */   }
/*     */   
/*     */   private void addPreset(int index, String label, int color, DoubleSupplier wantedValue) {
/* 143 */     StyledButton button = StyledButton.chip(this.f_97735_ + 155 + index * 21, this.f_97736_ + 122, 20, 22, 
/* 144 */         (Component)Component.m_237113_(label), color, b -> applyPreset(wantedValue.getAsDouble()));
/* 145 */     this.presets.add(button);
/* 146 */     m_142416_((GuiEventListener)button);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onSync(ClientboundUpgraderSyncPacket packet) {
/* 152 */     this.inputValue = packet.inputValue();
/* 153 */     this.targetValue = packet.targetValue();
/* 154 */     this.chance = packet.chance();
/*     */     
/* 156 */     this.targetCount = packet.targetCount();
/* 157 */     this.cooldownSeconds = packet.cooldownSeconds();
/*     */   }
/*     */   
/*     */   public void onResult(ClientboundUpgradeResultPacket packet) {
/* 161 */     this.spinning = true;
/* 162 */     this.spun = true;
/* 163 */     this.spinStartMs = System.currentTimeMillis();
/* 164 */     this.spinDurationMs = Math.max(1L, packet.durationTicks() * 50L);
/* 165 */     this.spinChance = packet.chance();
/* 166 */     this.spinWin = packet.success();
/* 167 */     this.spinTicks = 0;
/*     */     
/* 169 */     this.spinTotalAngle = 1800.0F + packet.landingAngle();
/* 170 */     this.resultFlashUntil = 0L;
/* 171 */     if (this.pickerOpen) closePicker();
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_181908_() {
/* 178 */     super.m_181908_();
/*     */ 
/*     */     
/* 181 */     if (this.searchBox != null) this.searchBox.m_94120_();
/*     */     
/* 183 */     if (this.spinning) {
/* 184 */       float progress = progress();
/* 185 */       if (progress >= 1.0F) {
/* 186 */         this.spinning = false;
/* 187 */         this.lastResultWin = this.spinWin;
/* 188 */         this.resultFlashUntil = System.currentTimeMillis() + 1600L;
/* 189 */         playUi(this.spinWin ? SoundEvents.f_12275_ : SoundEvents.f_11668_, this.spinWin ? 1.5F : 0.7F);
/*     */       } else {
/*     */         
/* 192 */         int interval = (progress < 0.55F) ? 2 : ((progress < 0.85F) ? 4 : 7);
/* 193 */         if (this.spinTicks % interval == 0) playUi((SoundEvent)SoundEvents.f_12215_.m_203334_(), 1.7F); 
/* 194 */         this.spinTicks++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void playUi(SoundEvent sound, float pitch) {
/* 200 */     if (this.f_96541_ != null) {
/* 201 */       this.f_96541_.m_91106_().m_120367_((SoundInstance)SimpleSoundInstance.m_119755_(sound, pitch, 0.35F));
/*     */     }
/*     */   }
/*     */   
/*     */   private float progress() {
/* 206 */     return Mth.m_14036_((float)(System.currentTimeMillis() - this.spinStartMs) / (float)this.spinDurationMs, 0.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   private float needleAngle() {
/* 211 */     if (!this.spun) return 0.0F; 
/* 212 */     float eased = 1.0F - (float)Math.pow((1.0F - progress()), 3.0D);
/* 213 */     return eased * this.spinTotalAngle % 360.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   private float displayedChance() {
/* 218 */     return (this.spinning || this.resultFlashUntil > System.currentTimeMillis()) ? this.spinChance : this.chance;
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
/*     */   public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
/* 231 */     boolean ready = (!this.spinning && !this.pickerOpen);
/* 232 */     if (this.upgradeButton != null) {
/* 233 */       this.upgradeButton
/* 234 */         .f_93623_ = (ready && this.cooldownSeconds <= 0 && !((UpgraderMenu)this.f_97732_).getInputStack().m_41619_() && ((UpgraderMenu)this.f_97732_).getTarget() != null);
/* 235 */       this.upgradeButton.m_93666_((this.cooldownSeconds > 0) ? 
/* 236 */           (Component)Component.m_237110_("gui.upgrader.cooldown", new Object[] { Integer.valueOf(this.cooldownSeconds)
/* 237 */             }) : (Component)Component.m_237115_("gui.upgrader.upgrade"));
/* 238 */       this.upgradeButton.f_93624_ = !this.pickerOpen;
/*     */     } 
/* 240 */     for (StyledButton preset : this.presets) {
/* 241 */       preset.f_93623_ = (ready && this.inputValue > 0L);
/* 242 */       preset.f_93624_ = !this.pickerOpen;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 251 */     m_280273_(graphics);
/* 252 */     super.m_88315_(graphics, mouseX, mouseY, partialTick);
/*     */ 
/*     */     
/* 255 */     if (this.pickerOpen) {
/* 256 */       renderPicker(graphics, mouseX, mouseY, partialTick);
/*     */     } else {
/* 258 */       renderTargetTooltip(graphics, mouseX, mouseY);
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
/*     */   protected void m_7286_(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
/* 270 */     int x = this.f_97735_, y = this.f_97736_;
/*     */ 
/*     */ 
/*     */     
/* 274 */     WheelRenderer.cached(graphics, "panel", "288x240", x, y, 288, 240, () -> {
/*     */           WheelRenderer.card(graphics, x, y, x + 288, y + 240, 6, -13024934, -15262940, -15789542);
/*     */           
/*     */           renderCard(graphics, x + 8, y + 22);
/*     */           
/*     */           renderCard(graphics, x + 198, y + 22);
/*     */           
/*     */           slot(graphics, x + 40, y + 34);
/*     */           
/*     */           slot(graphics, x + 230, y + 34);
/*     */           renderInventoryBg(graphics);
/*     */         });
/* 286 */     renderCardText(graphics);
/* 287 */     renderAmount(graphics);
/* 288 */     renderWheel(graphics);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int maxCount() {
/* 298 */     Item target = ((UpgraderMenu)this.f_97732_).getTarget();
/* 299 */     return (target == null) ? 1 : Math.max(1, (new ItemStack((ItemLike)target)).m_41741_());
/*     */   }
/*     */   
/*     */   private void renderAmount(GuiGraphics graphics) {
/* 303 */     if (((UpgraderMenu)this.f_97732_).getTarget() == null)
/* 304 */       return;  int x1 = this.f_97735_ + 198;
/* 305 */     int cx = x1 + 41;
/* 306 */     int max = maxCount();
/*     */     
/* 308 */     graphics.m_280653_(this.f_96547_, (Component)Component.m_237115_("gui.upgrader.amount"), cx, this.f_97736_ + 80 - 10, -7892829);
/*     */ 
/*     */ 
/*     */     
/* 312 */     WheelRenderer.card(graphics, x1 + 8, this.f_97736_ + 80, x1 + 8 + 12, this.f_97736_ + 80 + 12, 3, -12761506, -14802128, -15328732);
/*     */     
/* 314 */     graphics.m_280653_(this.f_96547_, (Component)Component.m_237113_("-"), x1 + 8 + 6, this.f_97736_ + 80 + 2, 
/* 315 */         (this.targetCount > 1) ? -1643790 : -7892829);
/*     */     
/* 317 */     WheelRenderer.card(graphics, x1 + 82 - 8 - 12, this.f_97736_ + 80, x1 + 82 - 8, this.f_97736_ + 80 + 12, 3, -12761506, -14802128, -15328732);
/*     */     
/* 319 */     graphics.m_280653_(this.f_96547_, (Component)Component.m_237113_("+"), x1 + 82 - 8 - 6, this.f_97736_ + 80 + 2, 
/* 320 */         (this.targetCount < max) ? -1643790 : -7892829);
/*     */     
/* 322 */     graphics.m_280653_(this.f_96547_, (Component)Component.m_237113_(Integer.toString(this.targetCount)), cx, this.f_97736_ + 80 + 2, -865972);
/*     */ 
/*     */ 
/*     */     
/* 326 */     int barX1 = x1 + 8;
/* 327 */     int barX2 = x1 + 82 - 8;
/* 328 */     WheelRenderer.roundedRect(graphics, barX1, this.f_97736_ + 98, barX2, this.f_97736_ + 98 + 5, 2, -14538698);
/* 329 */     if (max > 1) {
/* 330 */       int filled = barX1 + Math.round(((barX2 - barX1) * (this.targetCount - 1)) / (max - 1));
/* 331 */       WheelRenderer.roundedRect(graphics, barX1, this.f_97736_ + 98, Math.max(barX1 + 2, filled), this.f_97736_ + 98 + 5, 2, -8090, -1144277);
/*     */       
/* 333 */       WheelRenderer.roundedRect(graphics, filled - 2, this.f_97736_ + 98 - 2, filled + 2, this.f_97736_ + 98 + 5 + 2, 2, -865972);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean clickAmount(double mouseX, double mouseY) {
/* 340 */     if (((UpgraderMenu)this.f_97732_).getTarget() == null) return false; 
/* 341 */     int x1 = this.f_97735_ + 198;
/* 342 */     int max = maxCount();
/* 343 */     int mx = (int)mouseX, my = (int)mouseY;
/*     */     
/* 345 */     if (inBox(mx, my, x1 + 8, this.f_97736_ + 80, 12, 12)) {
/* 346 */       sendCount(this.targetCount - 1);
/* 347 */       return true;
/*     */     } 
/* 349 */     if (inBox(mx, my, x1 + 82 - 8 - 12, this.f_97736_ + 80, 12, 12)) {
/* 350 */       sendCount(this.targetCount + 1);
/* 351 */       return true;
/*     */     } 
/* 353 */     int barX1 = x1 + 8;
/* 354 */     int barX2 = x1 + 82 - 8;
/*     */     
/* 356 */     if (inBox(mx, my, barX1, this.f_97736_ + 98 - 4, barX2 - barX1, 13) && max > 1) {
/* 357 */       float t = Mth.m_14036_((mx - barX1) / (barX2 - barX1), 0.0F, 1.0F);
/* 358 */       sendCount(1 + Math.round(t * (max - 1)));
/* 359 */       return true;
/*     */     } 
/* 361 */     return false;
/*     */   }
/*     */   
/*     */   private void sendCount(int count) {
/* 365 */     int clamped = Mth.m_14045_(count, 1, maxCount());
/* 366 */     if (clamped == this.targetCount)
/* 367 */       return;  this.targetCount = clamped;
/* 368 */     UpgraderNetwork.toServer(new ServerboundSetCountPacket(clamped));
/* 369 */     playUi((SoundEvent)SoundEvents.f_12490_.m_203334_(), 1.2F);
/*     */   }
/*     */   
/*     */   private void renderCard(GuiGraphics graphics, int x1, int y1) {
/* 373 */     int x2 = x1 + 82, y2 = this.f_97736_ + 116;
/* 374 */     WheelRenderer.card(graphics, x1, y1, x2, y2, 5, -13749180, -14802128, -15328732);
/* 375 */     WheelRenderer.hexGrid(graphics, x1 + 2, y1 + 2, x2 - 2, y2 - 2, 9.0F, 785097294);
/*     */   }
/*     */   
/*     */   private void renderCardText(GuiGraphics graphics) {
/* 379 */     int x = this.f_97735_, y = this.f_97736_;
/* 380 */     int leftCx = x + 8 + 41;
/* 381 */     int rightCx = x + 198 + 41;
/*     */     
/* 383 */     if (((UpgraderMenu)this.f_97732_).getInputStack().m_41619_()) {
/* 384 */       int next = wrapped(graphics, (Component)Component.m_237115_("gui.upgrader.pick_input"), leftCx, y + 56, 72, -1643790);
/* 385 */       wrapped(graphics, (Component)Component.m_237115_("gui.upgrader.pick_input_hint"), leftCx, next + 3, 72, -7892829);
/*     */     } else {
/* 387 */       graphics.m_280653_(this.f_96547_, (Component)Component.m_237110_("gui.upgrader.value", new Object[] { format(this.inputValue) }), leftCx, y + 60, -7892829);
/*     */     } 
/*     */ 
/*     */     
/* 391 */     Item target = ((UpgraderMenu)this.f_97732_).getTarget();
/* 392 */     if (target == null) {
/* 393 */       int next = wrapped(graphics, (Component)Component.m_237115_("gui.upgrader.pick_target"), rightCx, y + 56, 72, -1643790);
/* 394 */       wrapped(graphics, (Component)Component.m_237115_("gui.upgrader.pick_target_hint"), rightCx, next + 3, 72, -7892829);
/*     */     } else {
/* 396 */       graphics.m_280480_(new ItemStack((ItemLike)target), x + 230 + 1, y + 34 + 1);
/* 397 */       graphics.m_280653_(this.f_96547_, (Component)Component.m_237110_("gui.upgrader.value", new Object[] { format(this.targetValue) }), rightCx, y + 60, -7892829);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void renderWheel(GuiGraphics graphics) {
/*     */     MutableComponent mutableComponent2;
/* 403 */     float cx = this.f_97735_ + 144.0F;
/* 404 */     float cy = this.f_97736_ + 70.0F;
/* 405 */     float shown = displayedChance();
/* 406 */     float needle = needleAngle();
/*     */ 
/*     */ 
/*     */     
/* 410 */     float sweep = Math.max(shown * 360.0F, 1.2F);
/* 411 */     int face = 100;
/* 412 */     WheelRenderer.cached(graphics, "wheel", Integer.valueOf(Math.round(sweep * 100.0F)), 
/* 413 */         Math.round(cx) - face / 2, Math.round(cy) - face / 2, face, face, () -> {
/*     */           WheelRenderer.disc(graphics, cx, cy, 49.0F, -15592163);
/*     */           
/*     */           WheelRenderer.tickRing(graphics, cx, cy, 43.0F, 47.0F, 0.0F, 60, 5, -13024934, -9734766);
/*     */           
/*     */           WheelRenderer.arc(graphics, cx, cy, 30.0F, 41.0F, 0.0F, 360.0F, -14538698);
/*     */           
/*     */           WheelRenderer.arc(graphics, cx, cy, 30.0F, 41.0F, 0.0F, sweep, -8090, -1144277);
/*     */           
/*     */           WheelRenderer.disc(graphics, cx, cy, 29.0F, -15592163);
/*     */         });
/*     */     
/* 425 */     WheelRenderer.movingArc(graphics, cx, cy, 28.0F, 42.0F, needle - 0.8F, 1.6F, -1);
/*     */     
/* 427 */     WheelRenderer.pointer(graphics, cx, cy, 43.0F, 49.0F, needle, 4.5F, -865972);
/*     */     
/* 429 */     MutableComponent mutableComponent1 = Component.m_237113_(String.format(Locale.ROOT, "%.2f%%", new Object[] { Float.valueOf(shown * 100.0F) }));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 438 */     graphics.m_280168_().m_85836_();
/* 439 */     graphics.m_280168_().m_252880_(cx, cy - 12.0F, 0.0F);
/* 440 */     graphics.m_280168_().m_85841_(1.4F, 1.4F, 1.0F);
/* 441 */     graphics.m_280653_(this.f_96547_, (Component)mutableComponent1, 0, 0, WheelRenderer.chanceColor(shown));
/* 442 */     graphics.m_280168_().m_85849_();
/*     */ 
/*     */     
/* 445 */     long now = System.currentTimeMillis();
/*     */     
/* 447 */     if (this.spinning) {
/* 448 */       mutableComponent2 = Component.m_237115_("gui.upgrader.spinning").m_130940_(ChatFormatting.YELLOW);
/* 449 */     } else if (this.resultFlashUntil > now) {
/*     */ 
/*     */       
/* 452 */       mutableComponent2 = this.lastResultWin ? Component.m_237115_("gui.upgrader.success").m_130940_(ChatFormatting.GREEN) : Component.m_237115_("gui.upgrader.failure").m_130940_(ChatFormatting.RED);
/*     */     } else {
/* 454 */       mutableComponent2 = Component.m_237115_("gui.upgrader.chance");
/*     */     } 
/* 456 */     graphics.m_280653_(this.f_96547_, (Component)mutableComponent2, (int)cx, (int)cy + 4, -7892829);
/*     */   }
/*     */   
/*     */   private void renderInventoryBg(GuiGraphics graphics) {
/* 460 */     for (int row = 0; row < 3; row++) {
/* 461 */       for (int i = 0; i < 9; i++) {
/* 462 */         slot(graphics, this.f_97735_ + 63 + i * 18, this.f_97736_ + 160 + row * 18);
/*     */       }
/*     */     } 
/* 465 */     for (int col = 0; col < 9; col++) {
/* 466 */       slot(graphics, this.f_97735_ + 63 + col * 18, this.f_97736_ + 218);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_280003_(GuiGraphics graphics, int mouseX, int mouseY) {
/* 483 */     graphics.m_280168_().m_85836_();
/* 484 */     graphics.m_280168_().m_252880_(144.0F, 6.0F, 0.0F);
/* 485 */     graphics.m_280168_().m_85841_(1.5F, 1.5F, 1.0F);
/* 486 */     graphics.m_280653_(this.f_96547_, this.f_96539_, 0, 0, -1643790);
/* 487 */     graphics.m_280168_().m_85849_();
/*     */ 
/*     */     
/* 490 */     graphics.m_280614_(this.f_96547_, this.f_169604_, this.f_97730_, this.f_97731_, -7892829, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_280072_(GuiGraphics graphics, int mouseX, int mouseY) {
/* 500 */     if (!this.pickerOpen) super.m_280072_(graphics, mouseX, mouseY);
/*     */   
/*     */   }
/*     */   
/*     */   private void renderTargetTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
/* 505 */     Item target = ((UpgraderMenu)this.f_97732_).getTarget();
/* 506 */     if (target != null && inBox(mouseX, mouseY, this.f_97735_ + 230, this.f_97736_ + 34, 18, 18))
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 511 */       graphics.m_280153_(this.f_96547_, new ItemStack((ItemLike)target), mouseX, mouseY);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderPicker(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
/* 522 */     graphics.m_280168_().m_85836_();
/* 523 */     graphics.m_280168_().m_252880_(0.0F, 0.0F, 300.0F);
/*     */ 
/*     */     
/* 526 */     WheelRenderer.card(graphics, this.f_97735_ + 8, this.f_97736_ + 18, this.f_97735_ + 280, this.f_97736_ + 232, 5, -13024934, -15592163, -15921130);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 531 */     this.searchBox.m_88315_(graphics, mouseX, mouseY, partialTick);
/*     */ 
/*     */     
/* 534 */     int first = this.scrollRow * 14;
/* 535 */     ItemStack hovered = null;
/*     */     
/* 537 */     for (int i = 0; i < 126; i++) {
/* 538 */       int index = first + i;
/* 539 */       if (index >= this.filtered.size())
/*     */         break; 
/* 541 */       int cx = this.f_97735_ + 18 + i % 14 * 18;
/* 542 */       int cy = this.f_97736_ + 44 + i / 14 * 18;
/* 543 */       boolean over = inBox(mouseX, mouseY, cx, cy, 18, 18);
/*     */       
/* 545 */       graphics.m_280509_(cx, cy, cx + 18, cy + 18, over ? -12827296 : -16052974);
/* 546 */       ItemStack stack = this.filtered.get(index);
/* 547 */       graphics.m_280480_(stack, cx + 1, cy + 1);
/* 548 */       if (over) hovered = stack;
/*     */     
/*     */     } 
/* 551 */     int pages = Math.max(1, maxScrollRow() + 1);
/* 552 */     graphics.m_280653_(this.f_96547_, 
/* 553 */         (Component)Component.m_237110_("gui.upgrader.picker_footer", new Object[] { Integer.valueOf(this.filtered.size()), Integer.valueOf(this.scrollRow + 1), Integer.valueOf(pages) }), this.f_97735_ + 144, this.f_97736_ + 232 - 14, -7892829);
/*     */ 
/*     */     
/* 556 */     if (hovered != null) {
/* 557 */       List<Component> lines = new ArrayList<>();
/* 558 */       lines.add(hovered.m_41786_());
/* 559 */       long value = Math.round(ClientCatalog.value(hovered.m_41720_()));
/* 560 */       lines.add(Component.m_237110_("gui.upgrader.value", new Object[] { format(value) }).m_130940_(ChatFormatting.GRAY));
/*     */       
/* 562 */       ItemStack input = ((UpgraderMenu)this.f_97732_).getInputStack();
/* 563 */       if (!input.m_41619_()) {
/* 564 */         double estimate = UpgradeOdds.chance(this.inputValue, ClientCatalog.value(hovered.m_41720_()));
/* 565 */         lines.add(Component.m_237110_("gui.upgrader.estimate", new Object[] {
/* 566 */                 String.format(Locale.ROOT, "%.2f%%", new Object[] { Double.valueOf(estimate * 100.0D) })
/* 567 */               }).m_130940_(ChatFormatting.DARK_GRAY));
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 572 */       graphics.m_280666_(this.f_96547_, lines, mouseX, mouseY);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 577 */     graphics.m_280168_().m_85849_();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void ensureCatalog() {
/* 586 */     List<Item> items = ClientCatalog.items();
/* 587 */     if (items.isEmpty())
/* 588 */       return;  if (this.catalog != null && this.catalog.size() == items.size())
/* 589 */       return;  this.catalog = new ArrayList<>(items.size());
/* 590 */     for (Item item : items) {
/* 591 */       this.catalog.add(new ItemStack((ItemLike)item));
/*     */     }
/*     */   }
/*     */   
/*     */   private void openPicker() {
/* 596 */     ensureCatalog();
/* 597 */     if (this.catalog == null)
/* 598 */       return;  this.pickerOpen = true;
/* 599 */     this.scrollRow = 0;
/* 600 */     this.searchBox.m_94144_("");
/* 601 */     this.searchBox.m_93692_(true);
/* 602 */     refilter();
/*     */   }
/*     */   
/*     */   private void closePicker() {
/* 606 */     this.pickerOpen = false;
/* 607 */     this.searchBox.m_93692_(false);
/*     */   }
/*     */   
/*     */   private void refilter() {
/* 611 */     String query = this.searchBox.m_94155_().trim().toLowerCase(Locale.ROOT);
/* 612 */     if (query.isEmpty()) {
/* 613 */       this.filtered = this.catalog;
/*     */       return;
/*     */     } 
/* 616 */     List<ItemStack> matches = new ArrayList<>();
/* 617 */     for (ItemStack stack : this.catalog) {
/* 618 */       String name = stack.m_41786_().getString().toLowerCase(Locale.ROOT);
/* 619 */       String id = String.valueOf(BuiltInRegistries.f_257033_.m_7981_(stack.m_41720_()));
/* 620 */       if (name.contains(query) || id.contains(query)) matches.add(stack); 
/*     */     } 
/* 622 */     this.filtered = matches;
/*     */   }
/*     */   
/*     */   private int maxScrollRow() {
/* 626 */     int rows = (this.filtered.size() + 14 - 1) / 14;
/* 627 */     return Math.max(0, rows - 9);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private double targetValueFor(double wanted) {
/* 633 */     return wanted;
/*     */   }
/*     */   
/*     */   private double targetValueForChance(double wantedChance) {
/* 637 */     return UpgraderConfig.houseEdge * this.inputValue / wantedChance;
/*     */   }
/*     */ 
/*     */   
/*     */   private void applyPreset(double wantedValue) {
/* 642 */     ensureCatalog();
/* 643 */     if (this.catalog == null || wantedValue <= 0.0D)
/*     */       return; 
/* 645 */     Item best = null;
/* 646 */     double bestDistance = Double.MAX_VALUE;
/* 647 */     for (ItemStack stack : this.catalog) {
/* 648 */       double value = ClientCatalog.value(stack.m_41720_());
/* 649 */       double distance = Math.abs(value - wantedValue);
/* 650 */       if (distance < bestDistance) {
/* 651 */         bestDistance = distance;
/* 652 */         best = stack.m_41720_();
/*     */       } 
/*     */     } 
/* 655 */     if (best != null) {
/* 656 */       UpgraderNetwork.toServer(ServerboundSetTargetPacket.of(best));
/* 657 */       playUi((SoundEvent)SoundEvents.f_12490_.m_203334_(), 1.0F);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean m_6375_(double mouseX, double mouseY, int button) {
/* 678 */     if (handleClick(mouseX, mouseY, button, () -> this.searchBox.m_6375_(mouseX, mouseY, button))) {
/* 679 */       return true;
/*     */     }
/* 681 */     return super.m_6375_(mouseX, mouseY, button);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean handleClick(double mouseX, double mouseY, int button, BooleanSupplier searchBoxClick) {
/* 688 */     if (this.pickerOpen) {
/* 689 */       if (searchBoxClick.getAsBoolean()) {
/* 690 */         this.searchBox.m_93692_(true);
/* 691 */         return true;
/*     */       } 
/* 693 */       this.searchBox.m_93692_(false);
/*     */       
/* 695 */       int first = this.scrollRow * 14;
/* 696 */       for (int i = 0; i < 126; i++) {
/* 697 */         int index = first + i;
/* 698 */         if (index >= this.filtered.size())
/* 699 */           break;  int cx = this.f_97735_ + 18 + i % 14 * 18;
/* 700 */         int cy = this.f_97736_ + 44 + i / 14 * 18;
/* 701 */         if (inBox((int)mouseX, (int)mouseY, cx, cy, 18, 18)) {
/* 702 */           UpgraderNetwork.toServer(ServerboundSetTargetPacket.of(((ItemStack)this.filtered.get(index)).m_41720_()));
/* 703 */           playUi((SoundEvent)SoundEvents.f_12490_.m_203334_(), 1.0F);
/* 704 */           closePicker();
/* 705 */           return true;
/*     */         } 
/*     */       } 
/* 708 */       if (!inBox((int)mouseX, (int)mouseY, this.f_97735_ + 8, this.f_97736_ + 18, 272, 214))
/*     */       {
/* 710 */         closePicker();
/*     */       }
/* 712 */       return true;
/*     */     } 
/*     */     
/* 715 */     if (!this.spinning && clickAmount(mouseX, mouseY)) {
/* 716 */       return true;
/*     */     }
/*     */     
/* 719 */     if (!this.spinning && inBox((int)mouseX, (int)mouseY, this.f_97735_ + 230, this.f_97736_ + 34, 18, 18)) {
/*     */ 
/*     */       
/* 722 */       if (button == 1) {
/* 723 */         UpgraderNetwork.toServer(ServerboundSetTargetPacket.clear());
/*     */       } else {
/* 725 */         openPicker();
/*     */       } 
/* 727 */       playUi((SoundEvent)SoundEvents.f_12490_.m_203334_(), 1.0F);
/* 728 */       return true;
/*     */     } 
/*     */     
/* 731 */     return false;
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
/*     */   public boolean m_6050_(double mouseX, double mouseY, double delta) {
/* 745 */     if (this.pickerOpen) {
/* 746 */       this.scrollRow = Mth.m_14045_(this.scrollRow - (int)Math.signum(delta), 0, maxScrollRow());
/* 747 */       return true;
/*     */     } 
/* 749 */     return super.m_6050_(mouseX, mouseY, delta);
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
/*     */   public boolean m_7933_(int keyCode, int scanCode, int modifiers) {
/* 776 */     if (handleKeyPress(keyCode, () -> this.searchBox.m_7933_(keyCode, scanCode, modifiers))) {
/* 777 */       return true;
/*     */     }
/* 779 */     return super.m_7933_(keyCode, scanCode, modifiers);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_5534_(char codePoint, int modifiers) {
/* 784 */     if (this.pickerOpen) {
/* 785 */       this.searchBox.m_5534_(codePoint, modifiers);
/* 786 */       return true;
/*     */     } 
/* 788 */     return super.m_5534_(codePoint, modifiers);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean handleKeyPress(int keyCode, BooleanSupplier searchBoxKey) {
/* 794 */     if (!this.pickerOpen) return false;
/*     */ 
/*     */     
/* 797 */     if (keyCode == 256) {
/* 798 */       closePicker();
/* 799 */       return true;
/*     */     } 
/* 801 */     searchBoxKey.getAsBoolean();
/*     */     
/* 803 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7043_() {
/* 808 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void slot(GuiGraphics graphics, int x, int y) {
/* 814 */     WheelRenderer.rect(graphics, x - 1, y - 1, x + 19, y + 19, -12761506);
/* 815 */     WheelRenderer.rect(graphics, x, y, x + 18, y + 18, -16052974);
/*     */   }
/*     */   
/*     */   private static boolean inBox(int mouseX, int mouseY, int x, int y, int width, int height) {
/* 819 */     return (mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height);
/*     */   }
/*     */ 
/*     */   
/*     */   private int wrapped(GuiGraphics graphics, Component text, int cx, int y, int width, int color) {
/* 824 */     for (FormattedCharSequence line : this.f_96547_.m_92923_((FormattedText)text, width)) {
/* 825 */       graphics.m_280649_(this.f_96547_, line, cx - this.f_96547_.m_92724_(line) / 2, y, color, false);
/*     */       
/* 827 */       Objects.requireNonNull(this.f_96547_); y += 9;
/*     */     } 
/* 829 */     return y;
/*     */   }
/*     */   
/*     */   private static String format(long value) {
/* 833 */     if (value >= 1000000L) return String.format(Locale.ROOT, "%.1fM", new Object[] { Double.valueOf(value / 1000000.0D) }); 
/* 834 */     if (value >= 10000L) return String.format(Locale.ROOT, "%.1fK", new Object[] { Double.valueOf(value / 1000.0D) }); 
/* 835 */     return Long.toString(value);
/*     */   }
/*     */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\client\UpgraderScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.execheinz.upgrader.menu;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.execheinz.upgrader.AttemptLimiter;
/*     */ import net.execheinz.upgrader.Ids;
/*     */ import net.execheinz.upgrader.UpgraderConfig;
/*     */ import net.execheinz.upgrader.UpgraderRegistry;
/*     */ import net.execheinz.upgrader.network.ClientboundCatalogPacket;
/*     */ import net.execheinz.upgrader.network.ClientboundUpgradeResultPacket;
/*     */ import net.execheinz.upgrader.network.ClientboundUpgraderSyncPacket;
/*     */ import net.execheinz.upgrader.network.UpgraderNetwork;
/*     */ import net.execheinz.upgrader.value.ItemValues;
/*     */ import net.execheinz.upgrader.value.UpgradeOdds;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvents;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.Container;
/*     */ import net.minecraft.world.SimpleContainer;
/*     */ import net.minecraft.world.entity.player.Inventory;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*     */ import net.minecraft.world.inventory.ClickType;
/*     */ import net.minecraft.world.inventory.Slot;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UpgraderMenu
/*     */   extends AbstractContainerMenu
/*     */ {
/*     */   public static final int INPUT_SLOT = 0;
/*     */   private static final int INV_START = 1;
/*     */   private static final int INV_END = 37;
/*     */   
/*  46 */   private final Container input = (Container)new SimpleContainer(1)
/*     */     {
/*     */       public void m_6596_() {
/*  49 */         super.m_6596_();
/*  50 */         UpgraderMenu.this.m_6199_((Container)this);
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private final Player player;
/*     */   
/*     */   @Nullable
/*     */   private Item target;
/*     */   private int spinTicksLeft;
/*     */   private boolean pendingWin;
/*     */   private boolean catalogSent;
/*  62 */   private int targetCount = 1;
/*     */ 
/*     */   
/*  65 */   private String lastSyncedTargetId = null;
/*  66 */   private long lastSyncedInputValue = -1L;
/*  67 */   private long lastSyncedTargetValue = -1L;
/*  68 */   private int lastSyncedCount = -1;
/*  69 */   private int lastSyncedCooldown = -1;
/*     */   
/*     */   public UpgraderMenu(int windowId, Inventory playerInventory) {
/*  72 */     super(UpgraderRegistry.menuType, windowId);
/*  73 */     this.player = playerInventory.f_35978_;
/*     */ 
/*     */     
/*  76 */     m_38897_(new Slot(this.input, 0, 40, 34)
/*     */         {
/*     */           public boolean m_5857_(ItemStack stack) {
/*  79 */             return (!UpgraderMenu.this.isSpinning() && !ItemValues.isBlacklisted(stack.m_41720_()));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean m_8010_(Player p) {
/*  84 */             return !UpgraderMenu.this.isSpinning();
/*     */           }
/*     */         });
/*     */     
/*  88 */     for (int row = 0; row < 3; row++) {
/*  89 */       for (int i = 0; i < 9; i++) {
/*  90 */         m_38897_(new Slot((Container)playerInventory, i + row * 9 + 9, 63 + i * 18, 160 + row * 18));
/*     */       }
/*     */     } 
/*  93 */     for (int col = 0; col < 9; col++) {
/*  94 */       m_38897_(new Slot((Container)playerInventory, col, 63 + col * 18, 218));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isSpinning() {
/* 101 */     return (this.spinTicksLeft > 0);
/*     */   }
/*     */   
/*     */   public ItemStack getInputStack() {
/* 105 */     return this.input.m_8020_(0);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Item getTarget() {
/* 110 */     return this.target;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTargetClient(@Nullable Item item) {
/* 115 */     this.target = item;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTarget(ServerPlayer serverPlayer, @Nullable Item item) {
/* 121 */     if (isSpinning())
/* 122 */       return;  if (item != null && ItemValues.isBlacklisted(item))
/* 123 */       return;  this.target = item;
/*     */     
/* 125 */     this.targetCount = 1;
/* 126 */     syncToClient(serverPlayer, true);
/*     */   }
/*     */   
/*     */   public void setCount(ServerPlayer serverPlayer, int count) {
/* 130 */     if (isSpinning())
/* 131 */       return;  this.targetCount = clampCount(count);
/* 132 */     syncToClient(serverPlayer, true);
/*     */   }
/*     */ 
/*     */   
/*     */   private int clampCount(int count) {
/* 137 */     int ceiling = UpgraderConfig.maxTargetCount;
/* 138 */     if (this.target != null) ceiling = Math.min(ceiling, (new ItemStack((ItemLike)this.target)).m_41741_()); 
/* 139 */     return Math.max(1, Math.min(ceiling, count));
/*     */   }
/*     */   
/*     */   public void startUpgrade(ServerPlayer serverPlayer) {
/* 143 */     if (isSpinning())
/*     */       return; 
/* 145 */     ItemStack stack = getInputStack();
/* 146 */     if (stack.m_41619_() || this.target == null)
/* 147 */       return;  if (ItemValues.isBlacklisted(stack.m_41720_())) {
/*     */       return;
/*     */     }
/* 150 */     if (AttemptLimiter.cooldownRemaining(serverPlayer) > 0) {
/* 151 */       syncToClient(serverPlayer, true);
/*     */       return;
/*     */     } 
/* 154 */     AttemptLimiter.record(serverPlayer);
/*     */     
/* 156 */     int count = clampCount(this.targetCount);
/* 157 */     double chance = UpgradeOdds.chance(serverPlayer.m_9236_(), stack, this.target, count);
/* 158 */     RandomSource random = serverPlayer.m_217043_();
/*     */     
/* 160 */     this.pendingWin = (random.m_188500_() < chance);
/* 161 */     this.spinTicksLeft = UpgraderConfig.spinTicks;
/*     */     
/* 163 */     UpgraderNetwork.toClient(serverPlayer, new ClientboundUpgradeResultPacket(this.pendingWin, 
/* 164 */           landingAngle(random, chance, this.pendingWin), this.spinTicksLeft, (float)chance));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static float landingAngle(RandomSource random, double chance, boolean win) {
/* 172 */     float zone = (float)(chance * 360.0D);
/* 173 */     float span = win ? zone : (360.0F - zone);
/* 174 */     float margin = Math.min(1.5F, span * 0.2F);
/* 175 */     float usable = Math.max(0.01F, span - margin * 2.0F);
/* 176 */     float offset = margin + random.m_188501_() * usable;
/* 177 */     return win ? offset : ((zone + offset) % 360.0F);
/*     */   }
/*     */   
/*     */   private void applyResult() {
/* 181 */     ItemStack stack = getInputStack();
/* 182 */     if (stack.m_41619_())
/*     */       return; 
/* 184 */     if (this.pendingWin && this.target != null) {
/* 185 */       this.input.m_6836_(0, new ItemStack((ItemLike)this.target, clampCount(this.targetCount)));
/*     */     } else {
/* 187 */       this.input.m_6836_(0, ItemStack.f_41583_);
/*     */     } 
/* 189 */     this.input.m_6596_();
/*     */     
/* 191 */     Player player = this.player; if (player instanceof ServerPlayer) { ServerPlayer serverPlayer = (ServerPlayer)player;
/* 192 */       serverPlayer.m_9236_().m_5594_(null, serverPlayer.m_20183_(), 
/* 193 */           this.pendingWin ? SoundEvents.f_12275_ : SoundEvents.f_11668_, SoundSource.PLAYERS, 0.7F, 
/* 194 */           this.pendingWin ? 1.4F : 0.8F); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void m_38946_() {
/* 202 */     Player player = this.player; if (player instanceof ServerPlayer) { ServerPlayer serverPlayer = (ServerPlayer)player;
/*     */ 
/*     */       
/* 205 */       if (!this.catalogSent) {
/* 206 */         this.catalogSent = true;
/* 207 */         sendCatalog(serverPlayer);
/*     */       } 
/* 209 */       if (this.spinTicksLeft > 0 && --this.spinTicksLeft == 0) {
/* 210 */         applyResult();
/*     */       }
/* 212 */       syncToClient(serverPlayer, false); }
/*     */     
/* 214 */     super.m_38946_();
/*     */   }
/*     */   
/*     */   private void sendCatalog(ServerPlayer serverPlayer) {
/* 218 */     List<Item> catalog = ItemValues.catalog(serverPlayer.m_9236_());
/* 219 */     List<String> ids = new ArrayList<>(catalog.size());
/* 220 */     List<Long> values = new ArrayList<>(catalog.size());
/* 221 */     for (Item item : catalog) {
/* 222 */       ids.add(Ids.of(item));
/* 223 */       values.add(Long.valueOf(Math.round(ItemValues.unitValue(serverPlayer.m_9236_(), item))));
/*     */     } 
/* 225 */     UpgraderNetwork.toClient(serverPlayer, new ClientboundCatalogPacket(ids, values));
/*     */   }
/*     */   
/*     */   private void syncToClient(ServerPlayer serverPlayer, boolean force) {
/* 229 */     String targetId = (this.target == null) ? "" : Ids.of(this.target);
/* 230 */     long inputValue = Math.round(ItemValues.stackValue(serverPlayer.m_9236_(), getInputStack()));
/* 231 */     long targetValue = (this.target == null) ? 0L : Math.round(ItemValues.unitValue(serverPlayer.m_9236_(), this.target));
/*     */     
/* 233 */     int count = clampCount(this.targetCount);
/*     */     
/* 235 */     int cooldown = AttemptLimiter.cooldownRemaining(serverPlayer);
/*     */     
/* 237 */     if (!force && targetId.equals(this.lastSyncedTargetId) && inputValue == this.lastSyncedInputValue && targetValue == this.lastSyncedTargetValue && count == this.lastSyncedCount && cooldown == this.lastSyncedCooldown) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 242 */     this.lastSyncedTargetId = targetId;
/* 243 */     this.lastSyncedInputValue = inputValue;
/* 244 */     this.lastSyncedTargetValue = targetValue;
/* 245 */     this.lastSyncedCount = count;
/* 246 */     this.lastSyncedCooldown = cooldown;
/*     */     
/* 248 */     float chance = (float)UpgradeOdds.chance(inputValue, targetValue * count);
/* 249 */     UpgraderNetwork.toClient(serverPlayer, new ClientboundUpgraderSyncPacket(targetId, count, inputValue, targetValue, chance, cooldown));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void m_150399_(int slotId, int button, ClickType clickType, Player p) {
/* 259 */     if (isSpinning())
/* 260 */       return;  super.m_150399_(slotId, button, clickType, p);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack m_7648_(Player p, int index) {
/* 265 */     if (isSpinning()) return ItemStack.f_41583_;
/*     */     
/* 267 */     Slot slot = (Slot)this.f_38839_.get(index);
/* 268 */     if (slot == null || !slot.m_6657_()) return ItemStack.f_41583_;
/*     */     
/* 270 */     ItemStack stack = slot.m_7993_();
/* 271 */     ItemStack original = stack.m_41777_();
/*     */     
/* 273 */     if (index == 0)
/* 274 */     { if (!m_38903_(stack, 1, 37, true)) return ItemStack.f_41583_;
/*     */        }
/* 276 */     else if (!m_38903_(stack, 0, 1, false)) { return ItemStack.f_41583_; }
/*     */ 
/*     */     
/* 279 */     if (stack.m_41619_()) {
/* 280 */       slot.m_5852_(ItemStack.f_41583_);
/*     */     } else {
/* 282 */       slot.m_6654_();
/*     */     } 
/* 284 */     return original;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void m_6877_(Player p) {
/* 290 */     if (this.spinTicksLeft > 0) {
/* 291 */       this.spinTicksLeft = 0;
/* 292 */       applyResult();
/*     */     } 
/* 294 */     super.m_6877_(p);
/* 295 */     m_150411_(p, this.input);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6875_(Player p) {
/* 300 */     return p.m_6084_();
/*     */   }
/*     */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\menu\UpgraderMenu.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
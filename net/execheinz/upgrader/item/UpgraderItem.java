/*    */ package net.execheinz.upgrader.item;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.execheinz.upgrader.UpgraderRegistry;
/*    */ import net.execheinz.upgrader.menu.UpgraderMenu;
/*    */ import net.minecraft.ChatFormatting;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.MenuProvider;
/*    */ import net.minecraft.world.SimpleMenuProvider;
/*    */ import net.minecraft.world.entity.player.Inventory;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.TooltipFlag;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ 
/*    */ public class UpgraderItem
/*    */   extends Item
/*    */ {
/*    */   public UpgraderItem(Item.Properties properties) {
/* 26 */     super(properties);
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
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level level, Player player, InteractionHand hand) {
/* 39 */     ItemStack held = player.m_21120_(hand);
/* 40 */     openFor(player);
/* 41 */     return InteractionResultHolder.m_19092_(held, level.m_5776_());
/*    */   }
/*    */ 
/*    */   
/*    */   private static void openFor(Player player) {
/* 46 */     if (player instanceof ServerPlayer) { ServerPlayer serverPlayer = (ServerPlayer)player;
/* 47 */       UpgraderRegistry.menuOpener.open(serverPlayer, (MenuProvider)new SimpleMenuProvider((windowId, inventory, p) -> new UpgraderMenu(windowId, inventory), 
/*    */             
/* 49 */             (Component)Component.m_237115_("menu.upgrader.title"))); }
/*    */   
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
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void m_7373_(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
/* 70 */     tooltip.add(Component.m_237115_("item.upgrader.upgrader.desc").m_130940_(ChatFormatting.GRAY));
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\item\UpgraderItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
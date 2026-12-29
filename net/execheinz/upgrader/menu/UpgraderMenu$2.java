/*    */ package net.execheinz.upgrader.menu;
/*    */ 
/*    */ import net.execheinz.upgrader.value.ItemValues;
/*    */ import net.minecraft.world.Container;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.inventory.Slot;
/*    */ import net.minecraft.world.item.ItemStack;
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
/*    */ class null
/*    */   extends Slot
/*    */ {
/*    */   null(Container container, int i, int j, int k) {
/* 76 */     super(container, i, j, k);
/*    */   }
/*    */   public boolean m_5857_(ItemStack stack) {
/* 79 */     return (!UpgraderMenu.this.isSpinning() && !ItemValues.isBlacklisted(stack.m_41720_()));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8010_(Player p) {
/* 84 */     return !UpgraderMenu.this.isSpinning();
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\menu\UpgraderMenu$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
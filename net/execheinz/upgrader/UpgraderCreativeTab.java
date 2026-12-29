/*    */ package net.execheinz.upgrader;
/*    */ 
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.item.CreativeModeTab;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class UpgraderCreativeTab
/*    */ {
/*    */   public static CreativeModeTab.Builder configure(CreativeModeTab.Builder builder) {
/* 16 */     return builder
/* 17 */       .m_257941_((Component)Component.m_237115_("itemGroup.upgrader.main"))
/*    */       
/* 19 */       .m_257737_(() -> UpgraderRegistry.upgraderItem.m_7968_())
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 24 */       .m_257501_((parameters, output) -> output.m_246326_((ItemLike)UpgraderRegistry.upgraderItem));
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\UpgraderCreativeTab.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
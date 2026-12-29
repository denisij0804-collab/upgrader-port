/*    */ package net.execheinz.upgrader;
/*    */ 
/*    */ import net.execheinz.upgrader.menu.UpgraderMenu;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.MenuProvider;
/*    */ import net.minecraft.world.inventory.MenuType;
/*    */ import net.minecraft.world.item.Item;
/*    */ 
/*    */ public final class UpgraderRegistry {
/*    */   public static Item upgraderItem;
/*    */   public static MenuType<UpgraderMenu> menuType;
/*    */   public static MenuOpener menuOpener = (player, provider) -> {
/*    */     
/*    */     };
/*    */   
/*    */   public static interface MenuOpener {
/*    */     void open(ServerPlayer param1ServerPlayer, MenuProvider param1MenuProvider);
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\UpgraderRegistry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
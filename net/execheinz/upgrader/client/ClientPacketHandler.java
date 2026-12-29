/*    */ package net.execheinz.upgrader.client;
/*    */ import net.execheinz.upgrader.Ids;
/*    */ import net.execheinz.upgrader.menu.UpgraderMenu;
/*    */ import net.execheinz.upgrader.network.ClientboundCatalogPacket;
/*    */ import net.execheinz.upgrader.network.ClientboundUpgradeResultPacket;
/*    */ import net.execheinz.upgrader.network.ClientboundUpgraderSyncPacket;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.gui.screens.Screen;
/*    */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*    */ import net.minecraft.world.item.Item;
/*    */ 
/*    */ public final class ClientPacketHandler {
/*    */   public static void handleCatalog(ClientboundCatalogPacket packet) {
/* 14 */     ClientCatalog.accept(packet);
/*    */   }
/*    */   
/*    */   public static void handleSync(ClientboundUpgraderSyncPacket packet) {
/* 18 */     Minecraft minecraft = Minecraft.m_91087_();
/* 19 */     if (minecraft.f_91074_ != null) { AbstractContainerMenu abstractContainerMenu = minecraft.f_91074_.f_36096_; if (abstractContainerMenu instanceof UpgraderMenu) { UpgraderMenu menu = (UpgraderMenu)abstractContainerMenu;
/* 20 */         menu.setTargetClient(resolve(packet.targetId())); }
/*    */        }
/* 22 */      Screen screen = currentScreen(); if (screen instanceof UpgraderScreen) { UpgraderScreen upgraderScreen = (UpgraderScreen)screen;
/* 23 */       upgraderScreen.onSync(packet); }
/*    */   
/*    */   }
/*    */   
/*    */   public static void handleResult(ClientboundUpgradeResultPacket packet) {
/* 28 */     Screen screen = currentScreen(); if (screen instanceof UpgraderScreen) { UpgraderScreen upgraderScreen = (UpgraderScreen)screen;
/* 29 */       upgraderScreen.onResult(packet); }
/*    */   
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Screen currentScreen() {
/* 38 */     return (Minecraft.m_91087_()).f_91080_;
/*    */   }
/*    */ 
/*    */   
/*    */   private static Item resolve(String id) {
/* 43 */     return Ids.item(id);
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\client\ClientPacketHandler.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
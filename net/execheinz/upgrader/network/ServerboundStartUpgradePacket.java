/*    */ package net.execheinz.upgrader.network;
/*    */ 
/*    */ import net.execheinz.upgrader.menu.UpgraderMenu;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*    */ 
/*    */ public final class ServerboundStartUpgradePacket extends Record {
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/execheinz/upgrader/network/ServerboundStartUpgradePacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ServerboundStartUpgradePacket;
/*    */   }
/*    */   
/*    */   public static ServerboundStartUpgradePacket decode(FriendlyByteBuf buf) {
/* 14 */     return new ServerboundStartUpgradePacket(); } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/execheinz/upgrader/network/ServerboundStartUpgradePacket;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ServerboundStartUpgradePacket;
/*    */   } public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/execheinz/upgrader/network/ServerboundStartUpgradePacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #8	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/execheinz/upgrader/network/ServerboundStartUpgradePacket;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   } public void handle(ServerPlayer player) {
/* 19 */     if (player == null)
/* 20 */       return;  AbstractContainerMenu abstractContainerMenu = player.f_36096_; if (abstractContainerMenu instanceof UpgraderMenu) { UpgraderMenu menu = (UpgraderMenu)abstractContainerMenu;
/* 21 */       menu.startUpgrade(player); }
/*    */   
/*    */   }
/*    */   
/*    */   public void encode(FriendlyByteBuf buf) {}
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\network\ServerboundStartUpgradePacket.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
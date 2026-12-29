/*    */ package net.execheinz.upgrader.network;
/*    */ 
/*    */ import net.execheinz.upgrader.menu.UpgraderMenu;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.item.Item;
/*    */ 
/*    */ public final class ServerboundSetTargetPacket extends Record {
/*    */   private final String itemId;
/*    */   
/* 11 */   public ServerboundSetTargetPacket(String itemId) { this.itemId = itemId; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/execheinz/upgrader/network/ServerboundSetTargetPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 11 */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ServerboundSetTargetPacket; } public String itemId() { return this.itemId; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/execheinz/upgrader/network/ServerboundSetTargetPacket;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ServerboundSetTargetPacket; }
/*    */   public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/execheinz/upgrader/network/ServerboundSetTargetPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/execheinz/upgrader/network/ServerboundSetTargetPacket;
/*    */     //   0	8	1	o	Ljava/lang/Object; } public static ServerboundSetTargetPacket of(Item item) {
/* 14 */     return new ServerboundSetTargetPacket(Ids.of(item));
/*    */   }
/*    */   
/*    */   public static ServerboundSetTargetPacket clear() {
/* 18 */     return new ServerboundSetTargetPacket("");
/*    */   }
/*    */   
/*    */   public void encode(FriendlyByteBuf buf) {
/* 22 */     buf.m_130072_(this.itemId, 256);
/*    */   }
/*    */   
/*    */   public static ServerboundSetTargetPacket decode(FriendlyByteBuf buf) {
/* 26 */     return new ServerboundSetTargetPacket(buf.m_130136_(256));
/*    */   }
/*    */   
/*    */   public void handle(ServerPlayer player) {
/*    */     UpgraderMenu menu;
/* 31 */     if (player != null) { AbstractContainerMenu abstractContainerMenu = player.f_36096_; if (abstractContainerMenu instanceof UpgraderMenu) { menu = (UpgraderMenu)abstractContainerMenu; } else { return; }  }
/*    */     else { return; }
/* 33 */      Item item = null;
/* 34 */     if (!this.itemId.isEmpty()) {
/* 35 */       item = Ids.item(this.itemId);
/*    */       
/* 37 */       if (item == null || ItemValues.isBlacklisted(item))
/*    */         return; 
/* 39 */     }  menu.setTarget(player, item);
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\network\ServerboundSetTargetPacket.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.execheinz.upgrader.network;
/*    */ 
/*    */ import net.execheinz.upgrader.menu.UpgraderMenu;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*    */ 
/*    */ public final class ServerboundSetCountPacket extends Record {
/*    */   private final int count;
/*    */   
/* 11 */   public ServerboundSetCountPacket(int count) { this.count = count; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/execheinz/upgrader/network/ServerboundSetCountPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 11 */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ServerboundSetCountPacket; } public int count() { return this.count; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/execheinz/upgrader/network/ServerboundSetCountPacket;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ServerboundSetCountPacket; }
/*    */   public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/execheinz/upgrader/network/ServerboundSetCountPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #11	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/execheinz/upgrader/network/ServerboundSetCountPacket;
/*    */     //   0	8	1	o	Ljava/lang/Object; } public void encode(FriendlyByteBuf buf) {
/* 14 */     buf.m_130130_(this.count);
/*    */   }
/*    */   
/*    */   public static ServerboundSetCountPacket decode(FriendlyByteBuf buf) {
/* 18 */     return new ServerboundSetCountPacket(buf.m_130242_());
/*    */   }
/*    */   
/*    */   public void handle(ServerPlayer player) {
/*    */     UpgraderMenu menu;
/* 23 */     if (player != null) { AbstractContainerMenu abstractContainerMenu = player.f_36096_; if (abstractContainerMenu instanceof UpgraderMenu) { menu = (UpgraderMenu)abstractContainerMenu; } else { return; }  } else { return; }
/* 24 */      menu.setCount(player, this.count);
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\network\ServerboundSetCountPacket.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
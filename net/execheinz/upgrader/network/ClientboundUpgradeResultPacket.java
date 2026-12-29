/*    */ package net.execheinz.upgrader.network;
/*    */ public final class ClientboundUpgradeResultPacket extends Record { private final boolean success; private final float landingAngle; private final int durationTicks; private final float chance;
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/execheinz/upgrader/network/ClientboundUpgradeResultPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ClientboundUpgradeResultPacket;
/*    */   }
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/execheinz/upgrader/network/ClientboundUpgradeResultPacket;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ClientboundUpgradeResultPacket;
/*    */   }
/*  9 */   public ClientboundUpgradeResultPacket(boolean success, float landingAngle, int durationTicks, float chance) { this.success = success; this.landingAngle = landingAngle; this.durationTicks = durationTicks; this.chance = chance; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/execheinz/upgrader/network/ClientboundUpgradeResultPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #9	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/execheinz/upgrader/network/ClientboundUpgradeResultPacket;
/*  9 */     //   0	8	1	o	Ljava/lang/Object; } public boolean success() { return this.success; } public float landingAngle() { return this.landingAngle; } public int durationTicks() { return this.durationTicks; } public float chance() { return this.chance; }
/*    */   
/*    */   public void encode(FriendlyByteBuf buf) {
/* 12 */     buf.writeBoolean(this.success);
/* 13 */     buf.writeFloat(this.landingAngle);
/* 14 */     buf.m_130130_(this.durationTicks);
/* 15 */     buf.writeFloat(this.chance);
/*    */   }
/*    */   
/*    */   public static ClientboundUpgradeResultPacket decode(FriendlyByteBuf buf) {
/* 19 */     return new ClientboundUpgradeResultPacket(buf.readBoolean(), buf.readFloat(), buf.m_130242_(), buf.readFloat());
/*    */   } }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\network\ClientboundUpgradeResultPacket.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
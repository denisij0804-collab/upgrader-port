/*    */ package net.execheinz.upgrader.network;
/*    */ public final class ClientboundUpgraderSyncPacket extends Record { private final String targetId; private final int targetCount; private final long inputValue; private final long targetValue; private final float chance; private final int cooldownSeconds;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/execheinz/upgrader/network/ClientboundUpgraderSyncPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #12	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ClientboundUpgraderSyncPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/execheinz/upgrader/network/ClientboundUpgraderSyncPacket;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #12	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ClientboundUpgraderSyncPacket;
/*    */   }
/*    */   
/* 12 */   public ClientboundUpgraderSyncPacket(String targetId, int targetCount, long inputValue, long targetValue, float chance, int cooldownSeconds) { this.targetId = targetId; this.targetCount = targetCount; this.inputValue = inputValue; this.targetValue = targetValue; this.chance = chance; this.cooldownSeconds = cooldownSeconds; } public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/execheinz/upgrader/network/ClientboundUpgraderSyncPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #12	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/execheinz/upgrader/network/ClientboundUpgraderSyncPacket;
/* 12 */     //   0	8	1	o	Ljava/lang/Object; } public String targetId() { return this.targetId; } public int targetCount() { return this.targetCount; } public long inputValue() { return this.inputValue; } public long targetValue() { return this.targetValue; } public float chance() { return this.chance; } public int cooldownSeconds() { return this.cooldownSeconds; }
/*    */ 
/*    */   
/*    */   public void encode(FriendlyByteBuf buf) {
/* 16 */     buf.m_130072_(this.targetId, 256);
/* 17 */     buf.m_130130_(this.targetCount);
/* 18 */     buf.m_130103_(this.inputValue);
/* 19 */     buf.m_130103_(this.targetValue);
/* 20 */     buf.writeFloat(this.chance);
/* 21 */     buf.m_130130_(this.cooldownSeconds);
/*    */   }
/*    */   
/*    */   public static ClientboundUpgraderSyncPacket decode(FriendlyByteBuf buf) {
/* 25 */     return new ClientboundUpgraderSyncPacket(buf.m_130136_(256), buf.m_130242_(), buf.m_130258_(), buf
/* 26 */         .m_130258_(), buf.readFloat(), buf.m_130242_());
/*    */   } }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\network\ClientboundUpgraderSyncPacket.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
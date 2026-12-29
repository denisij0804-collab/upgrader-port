/*    */ package net.execheinz.upgrader.network;
/*    */ public final class ClientboundCatalogPacket extends Record { private final List<String> itemIds;
/*    */   private final List<Long> values;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/execheinz/upgrader/network/ClientboundCatalogPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #17	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ClientboundCatalogPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/execheinz/upgrader/network/ClientboundCatalogPacket;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #17	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/execheinz/upgrader/network/ClientboundCatalogPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/execheinz/upgrader/network/ClientboundCatalogPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #17	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/execheinz/upgrader/network/ClientboundCatalogPacket;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/* 17 */   public ClientboundCatalogPacket(List<String> itemIds, List<Long> values) { this.itemIds = itemIds; this.values = values; } public List<String> itemIds() { return this.itemIds; } public List<Long> values() { return this.values; }
/*    */   
/*    */   public void encode(FriendlyByteBuf buf) {
/* 20 */     buf.m_130130_(this.itemIds.size());
/* 21 */     for (int i = 0; i < this.itemIds.size(); i++) {
/* 22 */       buf.m_130072_(this.itemIds.get(i), 256);
/* 23 */       buf.m_130103_(((Long)this.values.get(i)).longValue());
/*    */     } 
/*    */   }
/*    */   
/*    */   public static ClientboundCatalogPacket decode(FriendlyByteBuf buf) {
/* 28 */     int size = buf.m_130242_();
/* 29 */     List<String> ids = new ArrayList<>(size);
/* 30 */     List<Long> values = new ArrayList<>(size);
/* 31 */     for (int i = 0; i < size; i++) {
/* 32 */       ids.add(buf.m_130136_(256));
/* 33 */       values.add(Long.valueOf(buf.m_130258_()));
/*    */     } 
/* 35 */     return new ClientboundCatalogPacket(ids, values);
/*    */   } }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\network\ClientboundCatalogPacket.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
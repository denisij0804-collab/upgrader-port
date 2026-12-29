/*    */ package net.execheinz.upgrader.network;
/*    */ 
/*    */ import net.minecraft.server.level.ServerPlayer;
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
/*    */ public final class UpgraderNetwork
/*    */ {
/* 25 */   private static Sender sender = new Sender()
/*    */     {
/*    */       public void toClient(ServerPlayer player, Object message) {}
/*    */ 
/*    */ 
/*    */       
/*    */       public void toServer(Object message) {}
/*    */     };
/*    */ 
/*    */   
/*    */   public static void bind(Sender platform) {
/* 36 */     sender = platform;
/*    */   } public static interface Sender {
/*    */     void toClient(ServerPlayer param1ServerPlayer, Object param1Object); void toServer(Object param1Object); }
/*    */   public static void toClient(ServerPlayer player, Object message) {
/* 40 */     sender.toClient(player, message);
/*    */   }
/*    */   
/*    */   public static void toServer(Object message) {
/* 44 */     sender.toServer(message);
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\network\UpgraderNetwork.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
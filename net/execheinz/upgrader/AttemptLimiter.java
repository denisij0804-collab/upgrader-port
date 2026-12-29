/*    */ package net.execheinz.upgrader;
/*    */ 
/*    */ import java.util.ArrayDeque;
/*    */ import java.util.Deque;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.UUID;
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
/*    */ public final class AttemptLimiter
/*    */ {
/* 23 */   private static final Map<UUID, Deque<Long>> ATTEMPTS = new HashMap<>();
/*    */ 
/*    */   
/*    */   public static int cooldownRemaining(ServerPlayer player) {
/* 27 */     int limit = UpgraderConfig.attemptLimit;
/* 28 */     int window = UpgraderConfig.attemptWindowSeconds;
/* 29 */     if (limit <= 0 || window <= 0) return 0;
/*    */     
/* 31 */     Deque<Long> recent = ATTEMPTS.get(player.m_20148_());
/* 32 */     if (recent == null) return 0;
/*    */     
/* 34 */     long windowMs = window * 1000L;
/* 35 */     prune(recent, windowMs);
/*    */     
/* 37 */     if (recent.isEmpty()) {
/* 38 */       ATTEMPTS.remove(player.m_20148_());
/* 39 */       return 0;
/*    */     } 
/* 41 */     if (recent.size() < limit) return 0;
/*    */ 
/*    */     
/* 44 */     long freeAt = ((Long)recent.peekFirst()).longValue() + windowMs;
/* 45 */     return (int)Math.max(1L, (freeAt - System.currentTimeMillis() + 999L) / 1000L);
/*    */   }
/*    */ 
/*    */   
/*    */   public static void record(ServerPlayer player) {
/* 50 */     if (UpgraderConfig.attemptLimit <= 0 || UpgraderConfig.attemptWindowSeconds <= 0)
/*    */       return; 
/* 52 */     Deque<Long> recent = ATTEMPTS.computeIfAbsent(player.m_20148_(), id -> new ArrayDeque());
/* 53 */     prune(recent, UpgraderConfig.attemptWindowSeconds * 1000L);
/* 54 */     recent.addLast(Long.valueOf(System.currentTimeMillis()));
/*    */   }
/*    */ 
/*    */   
/*    */   public static void forget(UUID playerId) {
/* 59 */     ATTEMPTS.remove(playerId);
/*    */   }
/*    */   
/*    */   private static void prune(Deque<Long> recent, long windowMs) {
/* 63 */     long cutoff = System.currentTimeMillis() - windowMs;
/* 64 */     while (!recent.isEmpty() && ((Long)recent.peekFirst()).longValue() <= cutoff)
/* 65 */       recent.removeFirst(); 
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\AttemptLimiter.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
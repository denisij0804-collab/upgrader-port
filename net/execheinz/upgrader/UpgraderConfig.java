/*    */ package net.execheinz.upgrader;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import net.execheinz.upgrader.value.ItemValues;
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
/*    */ public final class UpgraderConfig
/*    */ {
/* 20 */   public static double houseEdge = 0.9D;
/*    */   
/* 22 */   public static double minChance = 0.001D;
/*    */   
/* 24 */   public static double maxChance = 0.9D;
/*    */   
/* 26 */   public static int spinTicks = 70;
/*    */   
/* 28 */   public static Map<String, Double> valueOverrides = Map.of();
/*    */   
/* 30 */   public static Set<String> blacklist = Set.of();
/*    */   
/* 32 */   public static int maxTargetCount = 64;
/*    */   
/* 34 */   public static int attemptLimit = 0;
/*    */   
/* 36 */   public static int attemptWindowSeconds = 0;
/*    */   
/* 38 */   public static double globalValueMultiplier = 1.0D;
/*    */   
/* 40 */   public static Map<String, Double> valueMultipliers = Map.of();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void apply(double houseEdge, double minChance, double maxChance, int spinTicks, Map<String, Double> valueOverrides, Set<String> blacklist, int maxTargetCount, int attemptLimit, int attemptWindowSeconds, double globalValueMultiplier, Map<String, Double> valueMultipliers) {
/* 46 */     UpgraderConfig.maxTargetCount = Math.max(1, maxTargetCount);
/* 47 */     UpgraderConfig.attemptLimit = Math.max(0, attemptLimit);
/* 48 */     UpgraderConfig.attemptWindowSeconds = Math.max(0, attemptWindowSeconds);
/* 49 */     UpgraderConfig.houseEdge = houseEdge;
/* 50 */     UpgraderConfig.minChance = minChance;
/*    */     
/* 52 */     UpgraderConfig.maxChance = Math.max(maxChance, minChance);
/* 53 */     UpgraderConfig.spinTicks = spinTicks;
/* 54 */     UpgraderConfig.valueOverrides = Map.copyOf(valueOverrides);
/* 55 */     UpgraderConfig.blacklist = Set.copyOf(blacklist);
/*    */     
/* 57 */     UpgraderConfig.globalValueMultiplier = (globalValueMultiplier > 0.0D) ? globalValueMultiplier : 1.0D;
/* 58 */     UpgraderConfig.valueMultipliers = Map.copyOf(valueMultipliers);
/*    */ 
/*    */     
/* 61 */     ItemValues.invalidate();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Map<String, Double> parsePairs(List<? extends String> entries) {
/* 70 */     Map<String, Double> parsed = new HashMap<>();
/* 71 */     for (String entry : entries) {
/* 72 */       int split = entry.indexOf('=');
/* 73 */       if (split <= 0)
/*    */         continue;  try {
/* 75 */         parsed.put(entry.substring(0, split).trim(), 
/* 76 */             Double.valueOf(Double.parseDouble(entry.substring(split + 1).trim())));
/* 77 */       } catch (NumberFormatException numberFormatException) {}
/*    */     } 
/*    */ 
/*    */     
/* 81 */     return parsed;
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\UpgraderConfig.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
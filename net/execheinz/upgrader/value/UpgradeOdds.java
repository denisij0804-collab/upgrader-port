/*    */ package net.execheinz.upgrader.value;
/*    */ 
/*    */ import net.execheinz.upgrader.UpgraderConfig;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ 
/*    */ public final class UpgradeOdds
/*    */ {
/*    */   public static double chance(Level level, ItemStack input, Item target, int targetCount) {
/* 12 */     if (input.m_41619_() || target == null || targetCount <= 0) return 0.0D; 
/* 13 */     double in = ItemValues.stackValue(level, input);
/*    */     
/* 15 */     double out = ItemValues.unitValue(level, target) * targetCount;
/* 16 */     return chance(in, out);
/*    */   }
/*    */   
/*    */   public static double chance(double inputValue, double targetValue) {
/* 20 */     if (inputValue <= 0.0D || targetValue <= 0.0D) return 0.0D; 
/* 21 */     double raw = UpgraderConfig.houseEdge * inputValue / targetValue;
/* 22 */     return Math.max(UpgraderConfig.minChance, Math.min(UpgraderConfig.maxChance, raw));
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\value\UpgradeOdds.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
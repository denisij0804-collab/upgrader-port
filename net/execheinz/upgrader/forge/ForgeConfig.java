/*    */ package net.execheinz.upgrader.forge;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import java.util.HashSet;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import net.execheinz.upgrader.UpgraderConfig;
/*    */ import net.minecraftforge.common.ForgeConfigSpec;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.event.config.ModConfigEvent;
/*    */ 
/*    */ 
/*    */ public final class ForgeConfig
/*    */ {
/* 15 */   private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
/*    */   
/* 17 */   private static final ForgeConfigSpec.DoubleValue HOUSE_EDGE = BUILDER
/* 18 */     .comment("Multiplier applied to the raw value ratio. 1.0 = fair odds, 0.9 = 10% house edge.")
/* 19 */     .defineInRange("houseEdge", 0.9D, 0.01D, 1.0D);
/*    */   
/* 21 */   private static final ForgeConfigSpec.DoubleValue MIN_CHANCE = BUILDER
/* 22 */     .comment("Lowest possible success chance (0.001 = 0.1%).")
/* 23 */     .defineInRange("minChance", 0.001D, 0.0D, 1.0D);
/*    */   
/* 25 */   private static final ForgeConfigSpec.DoubleValue MAX_CHANCE = BUILDER
/* 26 */     .comment("Highest possible success chance. Keeps 'downgrades' from being a free win.")
/* 27 */     .defineInRange("maxChance", 0.9D, 0.01D, 1.0D);
/*    */   
/* 29 */   private static final ForgeConfigSpec.IntValue SPIN_TICKS = BUILDER
/* 30 */     .comment("How long the wheel spins before the result is applied, in ticks (20 = 1 second).")
/* 31 */     .defineInRange("spinDurationTicks", 70, 20, 600);
/*    */   private static final ForgeConfigSpec.ConfigValue<List<? extends String>> VALUE_OVERRIDES;
/*    */   
/*    */   static {
/* 35 */     VALUE_OVERRIDES = BUILDER.comment("Hard-coded item values, format 'modid:item=value'. These win over the built-in table.").defineListAllowEmpty("valueOverrides", List.of(), o -> { if (o instanceof String) { String s = (String)o; if (s.contains("=")); }
/*    */            return false;
/* 37 */         }); } private static final ForgeConfigSpec.DoubleValue GLOBAL_VALUE_MULTIPLIER = BUILDER
/* 38 */     .comment("Multiplies every item's price, valueOverrides included. 1.0 leaves them alone, 2.0 doubles every number the mod shows or rolls against.")
/*    */     
/* 40 */     .defineInRange("globalValueMultiplier", 1.0D, 0.01D, 1000.0D);
/*    */   private static final ForgeConfigSpec.ConfigValue<List<? extends String>> VALUE_MULTIPLIERS;
/*    */   private static final ForgeConfigSpec.ConfigValue<List<? extends String>> BLACKLIST;
/*    */   
/*    */   static {
/* 45 */     VALUE_MULTIPLIERS = BUILDER.comment("Per-item multipliers on top of globalValueMultiplier, format 'modid:item=factor'. 2.0 makes that one item's price twice what the rest of the config would give it.").defineListAllowEmpty("valueMultipliers", List.of(), o -> {
/*    */           if (o instanceof String) {
/*    */             String s = (String)o; if (s.contains("="));
/*    */           }  return false;
/* 49 */         }); BLACKLIST = BUILDER.comment("Items that can never be used as an input or picked as a target.").defineListAllowEmpty("blacklist", List.of(), o -> o instanceof String);
/*    */   }
/* 51 */   private static final ForgeConfigSpec.IntValue MAX_TARGET_COUNT = BUILDER
/* 52 */     .comment("Most target items one upgrade may ask for. The item's own stack size still applies.")
/* 53 */     .defineInRange("maxTargetCount", 64, 1, 64);
/*    */   
/* 55 */   private static final ForgeConfigSpec.IntValue ATTEMPT_LIMIT = BUILDER
/* 56 */     .comment("Attempts a player gets per window. 0 removes the limit.")
/* 57 */     .defineInRange("attemptLimit", 0, 0, 10000);
/*    */   
/* 59 */   private static final ForgeConfigSpec.IntValue ATTEMPT_WINDOW = BUILDER
/* 60 */     .comment("Length of that window in seconds. 0 removes the limit.")
/* 61 */     .defineInRange("attemptWindowSeconds", 0, 0, 86400);
/*    */   
/* 63 */   public static final ForgeConfigSpec SPEC = BUILDER.build();
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void onLoad(ModConfigEvent event) {
/* 67 */     if (event.getConfig().getSpec() != SPEC) {
/*    */       return;
/*    */     }
/* 70 */     if (!SPEC.isLoaded())
/*    */       return; 
/* 72 */     Map<String, Double> overrides = UpgraderConfig.parsePairs((List)VALUE_OVERRIDES.get());
/* 73 */     Map<String, Double> multipliers = UpgraderConfig.parsePairs((List)VALUE_MULTIPLIERS.get());
/*    */     
/* 75 */     UpgraderConfig.apply(((Double)HOUSE_EDGE.get()).doubleValue(), ((Double)MIN_CHANCE.get()).doubleValue(), ((Double)MAX_CHANCE.get()).doubleValue(), ((Integer)SPIN_TICKS.get()).intValue(), overrides, new HashSet((Collection)BLACKLIST
/* 76 */           .get()), ((Integer)MAX_TARGET_COUNT
/* 77 */         .get()).intValue(), ((Integer)ATTEMPT_LIMIT.get()).intValue(), ((Integer)ATTEMPT_WINDOW.get()).intValue(), ((Double)GLOBAL_VALUE_MULTIPLIER
/* 78 */         .get()).doubleValue(), multipliers);
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\forge\ForgeConfig.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
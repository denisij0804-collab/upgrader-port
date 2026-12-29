/*     */ package net.execheinz.upgrader.value;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import net.execheinz.upgrader.Ids;
/*     */ import net.execheinz.upgrader.UpgraderConfig;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.registries.BuiltInRegistries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.item.BlockItem;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Items;
/*     */ import net.minecraft.world.item.Rarity;
/*     */ import net.minecraft.world.item.crafting.Ingredient;
/*     */ import net.minecraft.world.item.crafting.Recipe;
/*     */ import net.minecraft.world.item.crafting.SmithingRecipe;
/*     */ import net.minecraft.world.item.enchantment.Enchantments;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraft.world.level.storage.loot.BuiltInLootTables;
/*     */ import net.minecraft.world.level.storage.loot.LootDataType;
/*     */ import net.minecraft.world.level.storage.loot.LootTable;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ import org.slf4j.LoggerFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ItemValues
/*     */ {
/*  66 */   private static final Logger LOGGER = LoggerFactory.getLogger("upgrader");
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int MAX_PASSES = 16;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int MAX_FLOOR_ROUNDS = 24;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final int LOOT_SAMPLES = 128;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final double LOOT_CONFIDENCE = 2.0D;
/*     */ 
/*     */ 
/*     */   
/*  90 */   private static final Pattern LOOT_ID = Pattern.compile("\"([a-z0-9_.-]+:[a-z0-9_./-]+)\""); private static volatile Map<Item, Double> values;
/*     */   private static final class PricedRecipe extends Record { private final Item result; private final int count; private final List<List<Item>> ingredientGroups;
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #100	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #100	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;
/*     */     }
/*     */     
/* 100 */     private PricedRecipe(Item result, int count, List<List<Item>> ingredientGroups) { this.result = result; this.count = count; this.ingredientGroups = ingredientGroups; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #100	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;
/* 100 */       //   0	8	1	o	Ljava/lang/Object; } public Item result() { return this.result; } public int count() { return this.count; } public List<List<Item>> ingredientGroups() { return this.ingredientGroups; }
/*     */     
/*     */     double cost(Map<Item, Double> table) {
/* 103 */       double sum = 0.0D;
/* 104 */       for (List<Item> group : this.ingredientGroups) {
/* 105 */         double cheapest = Double.POSITIVE_INFINITY;
/* 106 */         for (Item item : group) {
/* 107 */           Double value = table.get(item);
/* 108 */           if (value != null && value.doubleValue() < cheapest) cheapest = value.doubleValue();
/*     */         
/*     */         } 
/* 111 */         if (Double.isInfinite(cheapest)) return Double.POSITIVE_INFINITY; 
/* 112 */         sum += cheapest;
/*     */       } 
/* 114 */       return (sum <= 0.0D) ? Double.POSITIVE_INFINITY : (sum / this.count);
/*     */     } }
/*     */   private static final class Drop extends Record { private final Item item; private final double perBreak;
/*     */     private final double error;
/*     */     
/* 119 */     private Drop(Item item, double perBreak, double error) { this.item = item; this.perBreak = perBreak; this.error = error; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/execheinz/upgrader/value/ItemValues$Drop;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #119	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 119 */       //   0	7	0	this	Lnet/execheinz/upgrader/value/ItemValues$Drop; } public Item item() { return this.item; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/execheinz/upgrader/value/ItemValues$Drop;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #119	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 119 */       //   0	7	0	this	Lnet/execheinz/upgrader/value/ItemValues$Drop; } public double perBreak() { return this.perBreak; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/execheinz/upgrader/value/ItemValues$Drop;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #119	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/execheinz/upgrader/value/ItemValues$Drop;
/* 119 */       //   0	8	1	o	Ljava/lang/Object; } public double error() { return this.error; }
/*     */      }
/*     */ 
/*     */   
/*     */   public static void invalidate() {
/* 124 */     values = null;
/*     */   }
/*     */   
/*     */   public static boolean isBlacklisted(Item item) {
/* 128 */     if (item == Items.f_41852_ || BaseValues.isBlacklisted(item)) return true;
/*     */     
/* 130 */     if (item instanceof net.minecraft.world.item.SpawnEggItem) return true;
/*     */ 
/*     */     
/* 133 */     String id = Ids.of(item);
/* 134 */     if (id.isEmpty()) return false; 
/* 135 */     if (id.startsWith("upgrader:")) return true; 
/* 136 */     return UpgraderConfig.blacklist.contains(id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double unitValue(Level level, Item item) {
/* 146 */     return rawValue(table(level), item) * UpgraderConfig.globalValueMultiplier * itemMultiplier(item);
/*     */   }
/*     */ 
/*     */   
/*     */   private static double rawValue(Map<Item, Double> table, Item item) {
/* 151 */     Double value = table.get(item);
/* 152 */     return (value != null) ? value.doubleValue() : rarityFallback(item);
/*     */   }
/*     */ 
/*     */   
/*     */   private static double itemMultiplier(Item item) {
/* 157 */     String id = Ids.of(item);
/* 158 */     if (id.isEmpty()) return 1.0D; 
/* 159 */     return ((Double)UpgraderConfig.valueMultipliers.getOrDefault(id, Double.valueOf(1.0D))).doubleValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double stackValue(Level level, ItemStack stack) {
/* 167 */     if (stack.m_41619_()) return 0.0D; 
/* 168 */     double value = unitValue(level, stack.m_41720_()) * stack.m_41613_();
/* 169 */     if (stack.m_41763_() && stack.m_41776_() > 0) {
/* 170 */       double remaining = 1.0D - stack.m_41773_() / stack.m_41776_();
/* 171 */       value *= Math.max(0.05D, remaining);
/*     */     } 
/* 173 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public static List<Item> catalog(Level level) {
/* 178 */     List<Item> items = new ArrayList<>();
/* 179 */     for (Item item : BuiltInRegistries.f_257033_) {
/* 180 */       if (!isBlacklisted(item)) items.add(item);
/*     */     
/*     */     } 
/*     */     
/* 184 */     items.sort((a, b) -> {
/*     */           int byValue = Double.compare(unitValue(level, a), unitValue(level, b));
/*     */           
/*     */           return (byValue != 0) ? byValue : Ids.of(a).compareTo(Ids.of(b));
/*     */         });
/* 189 */     return items;
/*     */   }
/*     */   
/*     */   private static Map<Item, Double> table(Level level) {
/* 193 */     Map<Item, Double> local = values;
/* 194 */     if (local == null) {
/* 195 */       synchronized (ItemValues.class) {
/* 196 */         local = values;
/* 197 */         if (local == null) {
/* 198 */           local = compute(level);
/* 199 */           values = local;
/*     */         } 
/*     */       } 
/*     */     }
/* 203 */     return local;
/*     */   }
/*     */   
/*     */   private static Map<Item, Double> compute(Level level) {
/* 207 */     long started = System.nanoTime();
/* 208 */     Map<Item, Double> table = new HashMap<>();
/*     */ 
/*     */ 
/*     */     
/* 212 */     Set<Item> overridden = new HashSet<>();
/* 213 */     int anchors = 0;
/*     */     
/* 215 */     for (Item item : BuiltInRegistries.f_257033_) {
/* 216 */       Double value = configOverride(item);
/* 217 */       if (value != null) {
/* 218 */         table.put(item, value);
/* 219 */         overridden.add(item); continue;
/* 220 */       }  if ((value = BaseValues.get(item)) != null) {
/* 221 */         table.put(item, value);
/* 222 */         anchors++;
/*     */       } 
/*     */     } 
/*     */     
/* 226 */     List<PricedRecipe> recipes = normalize(level);
/* 227 */     long recipesDone = System.nanoTime();
/* 228 */     ServerLevel server = (ServerLevel)level; Map<Item, List<Drop>> loot = (level instanceof ServerLevel) ? sampleLoot(server) : Map.of();
/* 229 */     long lootDone = System.nanoTime();
/*     */ 
/*     */ 
/*     */     
/* 233 */     Set<Item> fixed = new HashSet<>(overridden);
/* 234 */     relax(recipes, table, fixed);
/* 235 */     int raisedByLoot = 0;
/* 236 */     int raisedByConversion = 0;
/* 237 */     for (int round = 0; round < 24; round++) {
/* 238 */       int byLoot = lootFloors(loot, table, fixed);
/* 239 */       int byConversion = conversionFloors(recipes, table, fixed);
/* 240 */       raisedByLoot += byLoot;
/* 241 */       raisedByConversion += byConversion;
/* 242 */       if (byLoot + byConversion == 0)
/* 243 */         break;  relax(recipes, table, fixed);
/*     */     } 
/*     */     
/* 246 */     LOGGER.info("Priced {} items in {} ms ({} ms reading {} recipes, {} ms rolling loot for {} blocks): {} config overrides, {} anchors, {} loot floors, {} conversion floors", new Object[] {
/*     */           
/* 248 */           Integer.valueOf(table.size()), Long.valueOf((System.nanoTime() - started) / 1000000L), 
/* 249 */           Long.valueOf((recipesDone - started) / 1000000L), Integer.valueOf(recipes.size()), 
/* 250 */           Long.valueOf((lootDone - recipesDone) / 1000000L), Integer.valueOf(loot.size()), 
/* 251 */           Integer.valueOf(overridden.size()), Integer.valueOf(anchors), Integer.valueOf(raisedByLoot), Integer.valueOf(raisedByConversion) });
/* 252 */     if (LOGGER.isDebugEnabled()) {
/*     */       
/* 254 */       List<Map.Entry<Item, Double>> sorted = new ArrayList<>(table.entrySet());
/* 255 */       sorted.sort((Comparator)Map.Entry.comparingByValue());
/* 256 */       for (Map.Entry<Item, Double> entry : sorted) {
/* 257 */         LOGGER.debug("Price: {} = {}", Ids.of(entry.getKey()), Double.valueOf(round(((Double)entry.getValue()).doubleValue())));
/*     */       }
/*     */     } 
/* 260 */     return table;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void relax(List<PricedRecipe> recipes, Map<Item, Double> table, Set<Item> fixed) {
/* 265 */     for (int pass = 0; pass < 16; pass++) {
/* 266 */       boolean changed = false;
/* 267 */       for (PricedRecipe recipe : recipes) {
/* 268 */         if (fixed.contains(recipe.result()))
/*     */           continue; 
/* 270 */         double cost = recipe.cost(table);
/* 271 */         if (Double.isInfinite(cost))
/*     */           continue; 
/* 273 */         cost = Math.max(1.0D, cost);
/* 274 */         Double current = table.get(recipe.result());
/* 275 */         if (current == null || cost < current.doubleValue() - 1.0E-6D) {
/* 276 */           table.put(recipe.result(), Double.valueOf(cost));
/* 277 */           changed = true;
/*     */         } 
/*     */       } 
/* 280 */       if (!changed) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int lootFloors(Map<Item, List<Drop>> loot, Map<Item, Double> table, Set<Item> fixed) {
/* 291 */     int raised = 0;
/* 292 */     for (Map.Entry<Item, List<Drop>> entry : loot.entrySet()) {
/* 293 */       Item block = entry.getKey();
/* 294 */       if (isOverridden(block))
/*     */         continue; 
/* 296 */       double floor = 0.0D;
/* 297 */       for (Drop drop : entry.getValue()) {
/* 298 */         floor += (drop.perBreak() + 2.0D * drop.error()) * rawValue(table, drop.item());
/*     */       }
/*     */       
/* 301 */       double current = rawValue(table, block);
/* 302 */       if (floor > current + 1.0E-6D) {
/* 303 */         LOGGER.debug("Loot floor: {} {} -> {}", new Object[] { Ids.of(block), Double.valueOf(round(current)), Double.valueOf(round(floor)) });
/* 304 */         table.put(block, Double.valueOf(floor));
/* 305 */         fixed.add(block);
/* 306 */         raised++;
/*     */       } 
/*     */     } 
/* 309 */     return raised;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int conversionFloors(List<PricedRecipe> recipes, Map<Item, Double> table, Set<Item> fixed) {
/* 322 */     Map<Item, Double> floors = new HashMap<>();
/* 323 */     for (PricedRecipe recipe : recipes) {
/* 324 */       Double result = table.get(recipe.result());
/* 325 */       if (result == null)
/*     */         continue; 
/* 327 */       List<List<Item>> groups = recipe.ingredientGroups();
/* 328 */       double[] groupCost = new double[groups.size()];
/* 329 */       double total = 0.0D;
/* 330 */       for (int i = 0; i < groups.size(); i++) {
/* 331 */         double cheapest = Double.POSITIVE_INFINITY;
/* 332 */         for (Item item : groups.get(i)) cheapest = Math.min(cheapest, rawValue(table, item)); 
/* 333 */         groupCost[i] = cheapest;
/* 334 */         total += cheapest;
/*     */       } 
/*     */       
/* 337 */       double worth = result.doubleValue() * recipe.count();
/* 338 */       Set<Item> seen = new HashSet<>();
/* 339 */       for (List<Item> group : groups) {
/* 340 */         for (Item item : group) {
/* 341 */           if (table.containsKey(item) || !seen.add(item)) {
/*     */             continue;
/*     */           }
/*     */           
/* 345 */           int slots = 0;
/* 346 */           double rest = 0.0D;
/* 347 */           for (int j = 0; j < groups.size(); j++) {
/* 348 */             if (((List)groups.get(j)).contains(item)) { slots++; }
/* 349 */             else { rest += groupCost[j]; }
/*     */           
/* 351 */           }  double share = (worth - rest) / slots;
/* 352 */           if (share > rarityFallback(item) + 1.0E-6D) floors.merge(item, Double.valueOf(share), Math::max);
/*     */         
/*     */         } 
/*     */       } 
/*     */     } 
/* 357 */     for (Map.Entry<Item, Double> floor : floors.entrySet()) {
/* 358 */       LOGGER.debug("Conversion floor: {} {} -> {}", new Object[] { Ids.of(floor.getKey()), 
/* 359 */             Double.valueOf(round(rarityFallback(floor.getKey()))), Double.valueOf(round(((Double)floor.getValue()).doubleValue())) });
/* 360 */       table.put(floor.getKey(), floor.getValue());
/* 361 */       fixed.add(floor.getKey());
/*     */     } 
/* 363 */     return floors.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Map<Item, List<Drop>> sampleLoot(ServerLevel level) {
/* 372 */     Map<Item, List<Drop>> loot = new HashMap<>();
/* 373 */     ItemStack tool = fortunePickaxe(level);
/*     */     
/* 375 */     for (Item item : BuiltInRegistries.f_257033_) {
/* 376 */       if (item instanceof BlockItem) { BlockItem blockItem = (BlockItem)item; if (isBlacklisted(item))
/* 377 */           continue;  Block block = blockItem.m_40614_();
/* 378 */         BlockState state = block.m_49966_();
/*     */ 
/*     */         
/* 381 */         Map<Item, double[]> totals = (Map)new HashMap<>();
/* 382 */         Map<Item, Integer> roll = new HashMap<>();
/*     */         try {
/* 384 */           if (!dropsSomethingElse(level, block, item))
/* 385 */             continue;  for (int i = 0; i < 128; i++) {
/* 386 */             roll.clear();
/* 387 */             for (ItemStack drop : Block.m_49874_(state, level, BlockPos.f_121853_, null, null, tool)) {
/* 388 */               if (!drop.m_41619_()) roll.merge(drop.m_41720_(), Integer.valueOf(drop.m_41613_()), Integer::sum); 
/*     */             } 
/* 390 */             for (Map.Entry<Item, Integer> got : roll.entrySet()) {
/* 391 */               double[] stats = totals.computeIfAbsent(got.getKey(), key -> new double[2]);
/* 392 */               stats[0] = stats[0] + ((Integer)got.getValue()).intValue();
/* 393 */               stats[1] = stats[1] + ((Integer)got.getValue()).intValue() * ((Integer)got.getValue()).intValue();
/*     */             } 
/*     */           } 
/* 396 */         } catch (Exception e) {
/*     */           
/* 398 */           LOGGER.debug("Loot for {} could not be rolled: {}", Ids.of(item), e.toString());
/*     */           
/*     */           continue;
/*     */         } 
/* 402 */         List<Drop> drops = new ArrayList<>(totals.size());
/* 403 */         for (Map.Entry<Item, double[]> total : totals.entrySet()) {
/* 404 */           double mean = ((double[])total.getValue())[0] / 128.0D;
/* 405 */           double variance = Math.max(0.0D, ((double[])total.getValue())[1] / 128.0D - mean * mean);
/* 406 */           double error = Math.sqrt(variance / 128.0D);
/*     */ 
/*     */ 
/*     */           
/* 410 */           if (total.getKey() == item && mean >= 1.0D)
/* 411 */             continue;  drops.add(new Drop(total.getKey(), mean, error));
/*     */         } 
/* 413 */         if (!drops.isEmpty()) loot.put(item, drops);  }
/*     */     
/* 415 */     }  return loot;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean dropsSomethingElse(ServerLevel level, Block block, Item self) {
/* 424 */     String json = lootJson(level, block);
/* 425 */     if (json == null) return false; 
/* 426 */     Matcher ids = LOOT_ID.matcher(json);
/* 427 */     while (ids.find()) {
/* 428 */       Item named = Ids.item(ids.group(1));
/*     */       
/* 430 */       if (named != null && named != Items.f_41852_ && named != self) return true; 
/*     */     } 
/* 432 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static String lootJson(ServerLevel level, Block block) {
/* 453 */     ResourceLocation key = block.m_60589_();
/* 454 */     if (key.equals(BuiltInLootTables.f_78712_)) return null; 
/* 455 */     LootTable table = level.m_7654_().m_278653_().m_278676_(key);
/* 456 */     return LootDataType.f_278413_.m_278857_().toJson(table);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static ItemStack fortunePickaxe(ServerLevel level) {
/* 462 */     ItemStack tool = new ItemStack((ItemLike)Items.f_42395_);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 469 */     tool.m_41663_(Enchantments.f_44987_, 3);
/*     */     
/* 471 */     return tool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<PricedRecipe> normalize(Level level) {
/* 480 */     List<PricedRecipe> normalized = new ArrayList<>();
/*     */     
/* 482 */     List<Item> allItems = new ArrayList<>();
/* 483 */     for (Item item : BuiltInRegistries.f_257033_) allItems.add(item); 
/* 484 */     List<ItemStack> allStacks = null;
/*     */     
/* 486 */     for (Recipe<?> recipe : allRecipes(level)) {
/* 487 */       List<List<Item>> groups; if (recipe.m_5598_())
/*     */         continue; 
/* 489 */       if (recipe instanceof net.minecraft.world.item.crafting.SmithingTrimRecipe)
/*     */         continue; 
/* 491 */       ItemStack result = resultOf(recipe, level);
/* 492 */       if (result.m_41619_() || result.m_41613_() <= 0) {
/*     */         continue;
/*     */       }
/* 495 */       if (recipe instanceof SmithingRecipe) { SmithingRecipe smithing = (SmithingRecipe)recipe;
/* 496 */         if (allStacks == null) {
/* 497 */           allStacks = new ArrayList<>(allItems.size());
/* 498 */           for (Item item : allItems) allStacks.add(new ItemStack((ItemLike)item)); 
/*     */         } 
/* 500 */         groups = smithingOptions(smithing, allItems, allStacks); }
/*     */       else
/* 502 */       { groups = craftingOptions(recipe); }
/*     */       
/* 504 */       if (groups == null || groups.isEmpty()) {
/*     */         continue;
/*     */       }
/* 507 */       int count = result.m_41613_();
/* 508 */       List<List<Item>> kept = new ArrayList<>(groups.size());
/* 509 */       for (List<Item> group : groups) {
/* 510 */         if (group.size() == 1 && group.get(0) == result.m_41720_()) { count--; continue; }
/* 511 */          kept.add(group);
/*     */       } 
/* 513 */       if (count <= 0 || kept.isEmpty())
/*     */         continue; 
/* 515 */       normalized.add(new PricedRecipe(result.m_41720_(), count, kept));
/*     */     } 
/* 517 */     return normalized;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<Recipe<?>> allRecipes(Level level) {
/* 525 */     List<Recipe<?>> recipes = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 533 */     recipes.addAll(level.m_7465_().m_44051_());
/*     */     
/* 535 */     return recipes;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static List<List<Item>> craftingOptions(Recipe<?> recipe) {
/* 540 */     List<List<Item>> groups = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 551 */     for (Ingredient ingredient : recipe.m_7527_()) {
/* 552 */       if (ingredient.m_43947_())
/*     */         continue; 
/* 554 */       List<Item> group = new ArrayList<>();
/* 555 */       for (ItemStack stack : ingredient.m_43908_()) {
/* 556 */         if (!stack.m_41619_()) group.add(stack.m_41720_()); 
/*     */       } 
/* 558 */       if (group.isEmpty()) return null; 
/* 559 */       groups.add(group);
/*     */     } 
/*     */     
/* 562 */     return groups;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static List<List<Item>> smithingOptions(SmithingRecipe recipe, List<Item> allItems, List<ItemStack> allStacks) {
/* 577 */     List<Item> base = new ArrayList<>();
/* 578 */     List<Item> addition = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 585 */     for (int i = 0; i < allItems.size(); i++) {
/* 586 */       ItemStack stack = allStacks.get(i);
/* 587 */       if (recipe.m_266343_(stack)) base.add(allItems.get(i)); 
/* 588 */       if (recipe.m_266253_(stack)) addition.add(allItems.get(i));
/*     */     
/*     */     } 
/* 591 */     if (base.isEmpty() || addition.isEmpty()) return null; 
/* 592 */     return List.of(base, addition);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ItemStack resultOf(Recipe<?> recipe, Level level) {
/*     */     try {
/* 605 */       return recipe.m_8043_(level.m_9598_());
/*     */     }
/* 607 */     catch (Exception e) {
/*     */       
/* 609 */       return ItemStack.f_41583_;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isOverridden(Item item) {
/* 614 */     return (configOverride(item) != null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Double configOverride(Item item) {
/* 619 */     if (UpgraderConfig.valueOverrides.isEmpty()) return null; 
/* 620 */     return (Double)UpgraderConfig.valueOverrides.get(Ids.of(item));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static double rarityFallback(Item item) {
/* 629 */     switch (item.m_7968_().m_41791_()) { case UNCOMMON: case RARE: case EPIC:  }  return 
/*     */ 
/*     */ 
/*     */       
/* 633 */       3.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   private static double round(double value) {
/* 638 */     return Math.round(value * 10.0D) / 10.0D;
/*     */   }
/*     */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\value\ItemValues.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
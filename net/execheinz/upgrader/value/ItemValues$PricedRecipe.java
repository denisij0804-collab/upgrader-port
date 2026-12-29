/*     */ package net.execheinz.upgrader.value;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.world.item.Item;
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
/*     */ final class PricedRecipe
/*     */   extends Record
/*     */ {
/*     */   private final Item result;
/*     */   private final int count;
/*     */   private final List<List<Item>> ingredientGroups;
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #100	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;)I
/*     */     //   6: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #100	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #100	-> 0
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/execheinz/upgrader/value/ItemValues$PricedRecipe;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   private PricedRecipe(Item result, int count, List<List<Item>> ingredientGroups) {
/* 100 */     this.result = result; this.count = count; this.ingredientGroups = ingredientGroups; } public Item result() { return this.result; } public int count() { return this.count; } public List<List<Item>> ingredientGroups() { return this.ingredientGroups; }
/*     */   
/*     */   double cost(Map<Item, Double> table) {
/* 103 */     double sum = 0.0D;
/* 104 */     for (List<Item> group : this.ingredientGroups) {
/* 105 */       double cheapest = Double.POSITIVE_INFINITY;
/* 106 */       for (Item item : group) {
/* 107 */         Double value = table.get(item);
/* 108 */         if (value != null && value.doubleValue() < cheapest) cheapest = value.doubleValue();
/*     */       
/*     */       } 
/* 111 */       if (Double.isInfinite(cheapest)) return Double.POSITIVE_INFINITY; 
/* 112 */       sum += cheapest;
/*     */     } 
/* 114 */     return (sum <= 0.0D) ? Double.POSITIVE_INFINITY : (sum / this.count);
/*     */   }
/*     */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\value\ItemValues$PricedRecipe.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
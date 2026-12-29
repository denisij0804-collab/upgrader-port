/*    */ package net.execheinz.upgrader.client;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import net.execheinz.upgrader.Ids;
/*    */ import net.execheinz.upgrader.network.ClientboundCatalogPacket;
/*    */ import net.minecraft.world.item.Item;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ClientCatalog
/*    */ {
/* 21 */   private static List<Item> items = List.of();
/* 22 */   private static Map<Item, Double> values = Map.of();
/*    */   
/*    */   public static void accept(ClientboundCatalogPacket packet) {
/* 25 */     List<Item> newItems = new ArrayList<>(packet.itemIds().size());
/* 26 */     Map<Item, Double> newValues = new HashMap<>(packet.itemIds().size());
/*    */     
/* 28 */     for (int i = 0; i < packet.itemIds().size(); i++) {
/* 29 */       Item item = Ids.item(packet.itemIds().get(i));
/*    */       
/* 31 */       if (item != null) {
/* 32 */         newItems.add(item);
/* 33 */         newValues.put(item, Double.valueOf(((Long)packet.values().get(i)).longValue()));
/*    */       } 
/* 35 */     }  items = List.copyOf(newItems);
/* 36 */     values = Map.copyOf(newValues);
/*    */   }
/*    */ 
/*    */   
/*    */   public static List<Item> items() {
/* 41 */     return items;
/*    */   }
/*    */ 
/*    */   
/*    */   public static double value(Item item) {
/* 46 */     Double value = values.get(item);
/* 47 */     return (value == null) ? 0.0D : value.doubleValue();
/*    */   }
/*    */   
/*    */   public static boolean isReady() {
/* 51 */     return !items.isEmpty();
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\client\ClientCatalog.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.execheinz.upgrader;
/*    */ 
/*    */ import net.minecraft.core.registries.BuiltInRegistries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.item.Item;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ public final class Ids
/*    */ {
/*    */   public static String of(Item item) {
/* 24 */     ResourceLocation key = BuiltInRegistries.f_257033_.m_7981_(item);
/* 25 */     return (key == null) ? "" : key.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static Item item(String id) {
/* 31 */     if (id == null || id.isEmpty()) return null;
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     ResourceLocation key = ResourceLocation.m_135820_(id);
/* 37 */     return (key == null) ? null : (Item)BuiltInRegistries.f_257033_.m_7745_(key);
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\Ids.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
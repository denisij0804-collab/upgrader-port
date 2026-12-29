/*     */ package net.execheinz.upgrader.value;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.Items;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class BaseValues
/*     */ {
/*  17 */   private static final Map<Item, Double> VALUES = new HashMap<>();
/*  18 */   private static final Set<Item> BLACKLIST = new HashSet<>();
/*     */   
/*     */   private static void put(double value, Item... items) {
/*  21 */     for (Item item : items) VALUES.put(item, Double.valueOf(value));
/*     */   
/*     */   }
/*     */   
/*     */   static {
/*  26 */     put(1.0D, new Item[] { Items.f_42329_, Items.f_42594_, Items.f_151035_, Items.f_41830_, Items.f_41831_, Items.f_41832_, Items.f_42048_, Items.f_42102_, Items.f_41958_, Items.f_42064_, Items.f_42170_, Items.f_151048_, Items.f_151047_, Items.f_42051_, Items.f_42755_, Items.f_42452_, Items.f_42404_, Items.f_41910_ });
/*     */ 
/*     */     
/*  29 */     put(2.0D, new Item[] { Items.f_41905_, Items.f_151034_, Items.f_42484_, Items.f_41911_, Items.f_41982_, Items.f_41909_, Items.f_41999_, Items.f_42049_, Items.f_42050_, Items.f_42461_, Items.f_151016_ });
/*     */ 
/*     */ 
/*     */     
/*  33 */     put(4.0D, new Item[] { Items.f_41837_, Items.f_41838_, Items.f_41839_, Items.f_41840_, Items.f_41841_, Items.f_41842_, Items.f_220179_, Items.f_271090_, Items.f_41843_, Items.f_41844_ });
/*     */ 
/*     */ 
/*     */     
/*  37 */     put(3.0D, new Item[] { Items.f_42405_, Items.f_42620_, Items.f_42619_, Items.f_42732_, Items.f_42410_, Items.f_42521_ });
/*  38 */     put(6.0D, new Item[] { Items.f_42485_, Items.f_42579_, Items.f_42581_, Items.f_42658_, Items.f_42526_, Items.f_42527_ });
/*  39 */     put(30.0D, new Item[] { Items.f_42784_, Items.f_42529_ });
/*     */     
/*  41 */     put(4.0D, new Item[] { Items.f_42730_ });
/*     */ 
/*     */     
/*  44 */     put(4.0D, new Item[] { Items.f_42401_, Items.f_42402_, Items.f_42500_, Items.f_42583_, Items.f_42591_, Items.f_42532_ });
/*  45 */     put(12.0D, new Item[] { Items.f_42454_, Items.f_42518_, Items.f_42649_, Items.f_42695_, Items.f_42696_ });
/*  46 */     put(20.0D, new Item[] { Items.f_42403_, Items.f_42542_, Items.f_151056_ });
/*  47 */     put(50.0D, new Item[] { Items.f_42584_, Items.f_42585_, Items.f_42714_, Items.f_42715_ });
/*  48 */     put(120.0D, new Item[] { Items.f_42586_, Items.f_42648_, Items.f_42748_ });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  53 */     put(6.0D, new Item[] { Items.f_42413_ });
/*  54 */     put(8.0D, new Item[] { Items.f_42451_, Items.f_42525_ });
/*  55 */     put(10.0D, new Item[] { Items.f_42534_ });
/*  56 */     put(12.0D, new Item[] { Items.f_151052_, Items.f_151051_, Items.f_42692_, Items.f_151049_ });
/*  57 */     put(40.0D, new Item[] { Items.f_42416_, Items.f_151050_ });
/*  58 */     put(60.0D, new Item[] { Items.f_42417_, Items.f_151053_ });
/*  59 */     put(140.0D, new Item[] { Items.f_42616_ });
/*  60 */     put(400.0D, new Item[] { Items.f_42415_ });
/*  61 */     put(1200.0D, new Item[] { Items.f_42792_, Items.f_42419_ });
/*     */ 
/*     */     
/*  64 */     put(300.0D, new Item[] { Items.f_42716_, Items.f_220224_, Items.f_41902_ });
/*  65 */     put(600.0D, new Item[] { Items.f_42450_, Items.f_42656_ });
/*     */     
/*  67 */     put(800.0D, new Item[] { Items.f_265918_ });
/*  68 */     put(1500.0D, new Item[] { Items.f_42747_, Items.f_42713_ });
/*  69 */     put(2500.0D, new Item[] { Items.f_42437_ });
/*  70 */     put(2500.0D, new Item[] { Items.f_42741_ });
/*  71 */     put(4000.0D, new Item[] { Items.f_42686_ });
/*     */ 
/*     */     
/*  74 */     put(1400.0D, new Item[] { Items.f_42679_ });
/*  75 */     put(20000.0D, new Item[] { Items.f_42104_ });
/*     */ 
/*     */     
/*  78 */     BLACKLIST.add(Items.f_41829_);
/*  79 */     BLACKLIST.add(Items.f_42127_);
/*  80 */     BLACKLIST.add(Items.f_151033_);
/*  81 */     BLACKLIST.add(Items.f_42352_);
/*  82 */     BLACKLIST.add(Items.f_42263_);
/*  83 */     BLACKLIST.add(Items.f_42353_);
/*  84 */     BLACKLIST.add(Items.f_42116_);
/*  85 */     BLACKLIST.add(Items.f_42257_);
/*  86 */     BLACKLIST.add(Items.f_42256_);
/*  87 */     BLACKLIST.add(Items.f_42657_);
/*  88 */     BLACKLIST.add(Items.f_42751_);
/*  89 */     BLACKLIST.add(Items.f_42750_);
/*  90 */     BLACKLIST.add(Items.f_42007_);
/*  91 */     BLACKLIST.add(Items.f_150999_);
/*  92 */     BLACKLIST.add(Items.f_42101_);
/*  93 */     BLACKLIST.add(Items.f_220187_);
/*  94 */     BLACKLIST.add(Items.f_41926_);
/*  95 */     BLACKLIST.add(Items.f_41961_);
/*  96 */     BLACKLIST.add(Items.f_151032_);
/*  97 */     BLACKLIST.add(Items.f_42012_);
/*  98 */     BLACKLIST.add(Items.f_42013_);
/*  99 */     BLACKLIST.add(Items.f_151027_);
/* 100 */     BLACKLIST.add(Items.f_42014_);
/* 101 */     BLACKLIST.add(Items.f_42015_);
/* 102 */     BLACKLIST.add(Items.f_42016_);
/* 103 */     BLACKLIST.add(Items.f_42017_);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     BLACKLIST.add(Items.f_271327_);
/* 111 */     BLACKLIST.add(Items.f_276672_);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     BLACKLIST.add(Items.f_42589_);
/* 120 */     BLACKLIST.add(Items.f_42736_);
/* 121 */     BLACKLIST.add(Items.f_42739_);
/* 122 */     BLACKLIST.add(Items.f_42738_);
/* 123 */     BLACKLIST.add(Items.f_42690_);
/* 124 */     BLACKLIST.add(Items.f_42615_);
/* 125 */     BLACKLIST.add(Items.f_42718_);
/* 126 */     BLACKLIST.add(Items.f_42573_);
/*     */   }
/*     */   
/*     */   public static Double get(Item item) {
/* 130 */     return VALUES.get(item);
/*     */   }
/*     */   
/*     */   public static boolean isBlacklisted(Item item) {
/* 134 */     return BLACKLIST.contains(item);
/*     */   }
/*     */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\value\BaseValues.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
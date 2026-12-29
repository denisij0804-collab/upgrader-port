/*    */ package net.execheinz.upgrader.forge;
/*    */ import net.execheinz.upgrader.Upgrader;
/*    */ import net.execheinz.upgrader.UpgraderCreativeTab;
/*    */ import net.execheinz.upgrader.UpgraderRegistry;
/*    */ import net.execheinz.upgrader.item.UpgraderItem;
/*    */ import net.execheinz.upgrader.menu.UpgraderMenu;
/*    */ import net.minecraft.client.gui.screens.MenuScreens;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.world.entity.player.Inventory;
/*    */ import net.minecraft.world.inventory.MenuType;
/*    */ import net.minecraft.world.item.CreativeModeTab;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.common.MinecraftForge;
/*    */ import net.minecraftforge.common.extensions.IForgeMenuType;
/*    */ import net.minecraftforge.eventbus.api.IEventBus;
/*    */ import net.minecraftforge.fml.ModLoadingContext;
/*    */ import net.minecraftforge.fml.config.IConfigSpec;
/*    */ import net.minecraftforge.fml.config.ModConfig;
/*    */ import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
/*    */ import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
/*    */ import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
/*    */ import net.minecraftforge.fml.loading.FMLEnvironment;
/*    */ import net.minecraftforge.network.NetworkHooks;
/*    */ import net.minecraftforge.registries.DeferredRegister;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import net.minecraftforge.registries.RegistryObject;
/*    */ 
/*    */ @Mod("upgrader")
/*    */ public class UpgraderForge {
/* 32 */   private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "upgrader");
/*    */   
/* 34 */   private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, "upgrader");
/*    */   
/* 36 */   private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.f_279569_, "upgrader");
/*    */   
/* 38 */   private static final RegistryObject<CreativeModeTab> TAB = TABS.register("main", () -> UpgraderCreativeTab.configure(CreativeModeTab.builder()).m_257652_());
/*    */ 
/*    */   
/* 41 */   private static final RegistryObject<Item> UPGRADER = ITEMS
/* 42 */     .register("upgrader", () -> new UpgraderItem((new Item.Properties()).m_41487_(1)));
/*    */ 
/*    */   
/* 45 */   private static final RegistryObject<MenuType<UpgraderMenu>> MENU = MENUS.register("upgrader", () -> IForgeMenuType.create(()));
/*    */ 
/*    */ 
/*    */   
/*    */   public UpgraderForge() {
/* 50 */     IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
/*    */     
/* 52 */     ITEMS.register(modBus);
/* 53 */     MENUS.register(modBus);
/* 54 */     TABS.register(modBus);
/*    */     
/* 56 */     modBus.addListener(this::commonSetup);
/* 57 */     modBus.addListener(this::clientSetup);
/* 58 */     modBus.register(ForgeConfig.class);
/*    */     
/* 60 */     ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, (IConfigSpec)ForgeConfig.SPEC);
/* 61 */     MinecraftForge.EVENT_BUS.register(this);
/*    */   }
/*    */   
/*    */   private void commonSetup(FMLCommonSetupEvent event) {
/* 65 */     event.enqueueWork(() -> {
/*    */           UpgraderRegistry.upgraderItem = (Item)UPGRADER.get();
/*    */           UpgraderRegistry.menuType = (MenuType)MENU.get();
/*    */           UpgraderRegistry.menuOpener = NetworkHooks::openScreen;
/*    */           ForgeNetwork.register();
/*    */           Upgrader.init();
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void clientSetup(FMLClientSetupEvent event) {
/* 81 */     if (Dist.CLIENT != FMLEnvironment.dist)
/* 82 */       return;  event.enqueueWork(() -> MenuScreens.m_96206_(UpgraderRegistry.menuType, net.execheinz.upgrader.client.UpgraderScreen::new));
/*    */   }
/*    */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\forge\UpgraderForge.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
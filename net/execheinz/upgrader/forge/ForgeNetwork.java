/*     */ package net.execheinz.upgrader.forge;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ import net.execheinz.upgrader.client.ClientPacketHandler;
/*     */ import net.execheinz.upgrader.network.ClientboundCatalogPacket;
/*     */ import net.execheinz.upgrader.network.ClientboundUpgradeResultPacket;
/*     */ import net.execheinz.upgrader.network.ClientboundUpgraderSyncPacket;
/*     */ import net.execheinz.upgrader.network.ServerboundSetCountPacket;
/*     */ import net.execheinz.upgrader.network.ServerboundSetTargetPacket;
/*     */ import net.execheinz.upgrader.network.ServerboundStartUpgradePacket;
/*     */ import net.execheinz.upgrader.network.UpgraderNetwork;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.fml.DistExecutor;
/*     */ import net.minecraftforge.network.NetworkDirection;
/*     */ import net.minecraftforge.network.NetworkEvent;
/*     */ import net.minecraftforge.network.NetworkRegistry;
/*     */ import net.minecraftforge.network.PacketDistributor;
/*     */ import net.minecraftforge.network.simple.SimpleChannel;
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
/*     */ public final class ForgeNetwork
/*     */ {
/*     */   private static final int PROTOCOL = 1;
/*     */   public static final SimpleChannel CHANNEL;
/*     */   
/*     */   static {
/*  45 */     CHANNEL = NetworkRegistry.newSimpleChannel(new ResourceLocation("upgrader", "main"), () -> String.valueOf(1), v -> v.equals(String.valueOf(1)), v -> v.equals(String.valueOf(1)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void register() {
/*  53 */     int id = 0;
/*     */     
/*  55 */     CHANNEL.messageBuilder(ServerboundSetTargetPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
/*  56 */       .encoder(ServerboundSetTargetPacket::encode)
/*  57 */       .decoder(ServerboundSetTargetPacket::decode)
/*  58 */       .consumerMainThread(ForgeNetwork::onSetTarget)
/*  59 */       .add();
/*     */     
/*  61 */     CHANNEL.messageBuilder(ServerboundSetCountPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
/*  62 */       .encoder(ServerboundSetCountPacket::encode)
/*  63 */       .decoder(ServerboundSetCountPacket::decode)
/*  64 */       .consumerMainThread(ForgeNetwork::onSetCount)
/*  65 */       .add();
/*     */     
/*  67 */     CHANNEL.messageBuilder(ServerboundStartUpgradePacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
/*  68 */       .encoder(ServerboundStartUpgradePacket::encode)
/*  69 */       .decoder(ServerboundStartUpgradePacket::decode)
/*  70 */       .consumerMainThread(ForgeNetwork::onStartUpgrade)
/*  71 */       .add();
/*     */     
/*  73 */     CHANNEL.messageBuilder(ClientboundUpgraderSyncPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
/*  74 */       .encoder(ClientboundUpgraderSyncPacket::encode)
/*  75 */       .decoder(ClientboundUpgraderSyncPacket::decode)
/*  76 */       .consumerMainThread(ForgeNetwork::onSync)
/*  77 */       .add();
/*     */     
/*  79 */     CHANNEL.messageBuilder(ClientboundUpgradeResultPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
/*  80 */       .encoder(ClientboundUpgradeResultPacket::encode)
/*  81 */       .decoder(ClientboundUpgradeResultPacket::decode)
/*  82 */       .consumerMainThread(ForgeNetwork::onResult)
/*  83 */       .add();
/*     */     
/*  85 */     CHANNEL.messageBuilder(ClientboundCatalogPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
/*  86 */       .encoder(ClientboundCatalogPacket::encode)
/*  87 */       .decoder(ClientboundCatalogPacket::decode)
/*  88 */       .consumerMainThread(ForgeNetwork::onCatalog)
/*  89 */       .add();
/*     */     
/*  91 */     UpgraderNetwork.bind(new UpgraderNetwork.Sender()
/*     */         {
/*     */ 
/*     */           
/*     */           public void toClient(ServerPlayer player, Object message)
/*     */           {
/*  97 */             ForgeNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), message);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void toServer(Object message) {
/* 106 */             ForgeNetwork.CHANNEL.sendToServer(message);
/*     */           }
/*     */         });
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
/*     */   private static void onSetTarget(ServerboundSetTargetPacket packet, Supplier<NetworkEvent.Context> supplier) {
/* 148 */     NetworkEvent.Context ctx = supplier.get();
/* 149 */     ctx.enqueueWork(() -> packet.handle(ctx.getSender()));
/* 150 */     ctx.setPacketHandled(true);
/*     */   }
/*     */   
/*     */   private static void onSetCount(ServerboundSetCountPacket packet, Supplier<NetworkEvent.Context> supplier) {
/* 154 */     NetworkEvent.Context ctx = supplier.get();
/* 155 */     ctx.enqueueWork(() -> packet.handle(ctx.getSender()));
/* 156 */     ctx.setPacketHandled(true);
/*     */   }
/*     */   
/*     */   private static void onStartUpgrade(ServerboundStartUpgradePacket packet, Supplier<NetworkEvent.Context> supplier) {
/* 160 */     NetworkEvent.Context ctx = supplier.get();
/* 161 */     ctx.enqueueWork(() -> packet.handle(ctx.getSender()));
/* 162 */     ctx.setPacketHandled(true);
/*     */   }
/*     */   
/*     */   private static void onSync(ClientboundUpgraderSyncPacket packet, Supplier<NetworkEvent.Context> supplier) {
/* 166 */     NetworkEvent.Context ctx = supplier.get();
/* 167 */     ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, ()));
/*     */     
/* 169 */     ctx.setPacketHandled(true);
/*     */   }
/*     */   
/*     */   private static void onResult(ClientboundUpgradeResultPacket packet, Supplier<NetworkEvent.Context> supplier) {
/* 173 */     NetworkEvent.Context ctx = supplier.get();
/* 174 */     ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, ()));
/*     */     
/* 176 */     ctx.setPacketHandled(true);
/*     */   }
/*     */   
/*     */   private static void onCatalog(ClientboundCatalogPacket packet, Supplier<NetworkEvent.Context> supplier) {
/* 180 */     NetworkEvent.Context ctx = supplier.get();
/* 181 */     ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, ()));
/*     */     
/* 183 */     ctx.setPacketHandled(true);
/*     */   }
/*     */ }


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\forge\ForgeNetwork.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
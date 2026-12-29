package net.execheinz.upgrader.network;

import net.minecraft.server.level.ServerPlayer;

public interface Sender {
  void toClient(ServerPlayer paramServerPlayer, Object paramObject);
  
  void toServer(Object paramObject);
}


/* Location:              C:\Users\1\Download\\upgrader-forge-1.2.1+1.20.1 (1).jar!\net\exechein\\upgrader\network\UpgraderNetwork$Sender.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */
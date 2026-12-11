package io.github.protectaluna.autotip.listener;

import net.labymod.api.Laby;
import net.labymod.api.client.network.server.ServerData;
import net.labymod.api.event.Phase;
import net.labymod.api.event.Subscribe;
import net.labymod.api.event.client.lifecycle.GameTickEvent;
import io.github.protectaluna.autotip.AutoTipAddon;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class AutoTipTickListener {

  private final AutoTipAddon addon;
  private long nextTipAt;
  private String previousConnection;

  public AutoTipTickListener(AutoTipAddon addon) {
    this.addon = addon;
  }

  @SuppressWarnings("unused")
  @Subscribe
  public void onGameTick(GameTickEvent event) {
    if (event.phase() != Phase.PRE) {
      return;
    }

    if (!this.addon.configuration().enabled().get()) {
      return;
    }

    ServerData server = Laby.labyAPI().serverController().getCurrentServerData();
    if (server == null || server.address() == null) {
      this.previousConnection = null;
      this.nextTipAt = 0;
      return;
    }

    if (!Laby.labyAPI().minecraft().isIngame()) {
      return;
    }

    String connection = server.address().toString();
    String host = server.address().getHost();
    if (host == null || !this.isAllowedHost(host)) {
      this.previousConnection = connection;
      this.nextTipAt = 0;
      return;
    }

    if (!connection.equals(this.previousConnection)) {
      this.previousConnection = connection;
      this.sendTip();
      return;
    }

    if (System.currentTimeMillis() >= this.nextTipAt) {
      this.sendTip();
    }
  }

  private void sendTip() {
    Laby.labyAPI().minecraft().chatExecutor().chat("/tip all");
    int intervalMinutes = this.addon.configuration().intervalMinutes().get();
    this.nextTipAt = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(intervalMinutes);
  }

  private boolean isAllowedHost(String host) {
    String normalizedHost = host.toLowerCase(Locale.ROOT);
    for (String configuredDomain : this.addon.configuration().allowedDomains().get().split(",")) {
      String domain = configuredDomain.trim().toLowerCase(Locale.ROOT);
      if (!domain.isEmpty() && (normalizedHost.equals(domain)
          || normalizedHost.endsWith("." + domain))) {
        return true;
      }
    }
    return false;
  }

}

package io.github.protectaluna.autotip.listener;

import net.labymod.api.event.Subscribe;
import net.labymod.api.event.client.chat.ChatReceiveEvent;
import io.github.protectaluna.autotip.AutoTipAddon;

public class AutoTipChatListener {

  private final AutoTipAddon addon;

  private static final String ALREADY_TIPPED_MESSAGE =
      "You already tipped everyone that has boosters active, so there isn't anybody to be tipped right now!";

  public AutoTipChatListener(AutoTipAddon addon) {
    this.addon = addon;
  }

  @SuppressWarnings("unused")
  @Subscribe
  public void onChatReceive(ChatReceiveEvent event) {
    if (!this.addon.configuration().enabled().get()) {
      return;
    }

    if (event.chatMessage().getPlainText().trim().equalsIgnoreCase(ALREADY_TIPPED_MESSAGE)) {
      event.setCancelled(true);
    }
  }
}

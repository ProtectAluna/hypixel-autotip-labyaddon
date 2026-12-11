package io.github.protectaluna.autotip.listener;

import net.labymod.api.event.Subscribe;
import net.labymod.api.event.client.chat.ChatReceiveEvent;

public class AutoTipChatListener {

  private static final String ALREADY_TIPPED_MESSAGE =
      "You already tipped everyone that has boosters active, so there isn't anybody to be tipped right now!";

  @SuppressWarnings("unused")
  @Subscribe
  public void onChatReceive(ChatReceiveEvent event) {
    if (event.chatMessage().getPlainText().trim().equalsIgnoreCase(ALREADY_TIPPED_MESSAGE)) {
      event.setCancelled(true);
    }
  }
}

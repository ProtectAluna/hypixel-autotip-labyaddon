package io.github.protectaluna.autotip;

import net.labymod.api.addon.LabyAddon;
import net.labymod.api.models.addon.annotation.AddonMain;
import io.github.protectaluna.autotip.listener.AutoTipTickListener;
import io.github.protectaluna.autotip.listener.AutoTipChatListener;

@AddonMain
public class AutoTipAddon extends LabyAddon<AutoTipConfiguration> {

  @Override
  protected void enable() {
    this.registerSettingCategory();

    this.registerListener(new AutoTipTickListener(this));
    this.registerListener(new AutoTipChatListener(this));

    this.logger().info("Enabled the Addon");
  }

  @Override
  protected Class<AutoTipConfiguration> configurationClass() {
    return AutoTipConfiguration.class;
  }
}

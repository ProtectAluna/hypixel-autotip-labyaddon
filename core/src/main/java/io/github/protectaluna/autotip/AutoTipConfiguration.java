package io.github.protectaluna.autotip;

import net.labymod.api.addon.AddonConfig;
import net.labymod.api.client.gui.screen.widget.widgets.input.SwitchWidget.SwitchSetting;
import net.labymod.api.client.gui.screen.widget.widgets.input.SliderWidget.SliderSetting;
import net.labymod.api.client.gui.screen.widget.widgets.input.TextFieldWidget.TextFieldSetting;
import net.labymod.api.configuration.loader.annotation.ConfigName;
import net.labymod.api.configuration.loader.property.ConfigProperty;

@ConfigName("settings")
public class AutoTipConfiguration extends AddonConfig {

  @SwitchSetting
  private final ConfigProperty<Boolean> enabled = new ConfigProperty<>(true);

  @TextFieldSetting
  private final ConfigProperty<String> allowedDomains = new ConfigProperty<>("hypixel.net");

  @SliderSetting(min = 1, max = 20, steps = 1)
  private final ConfigProperty<Integer> intervalMinutes = new ConfigProperty<>(15);

  @Override
  public ConfigProperty<Boolean> enabled() {
    return this.enabled;
  }

  public ConfigProperty<Integer> intervalMinutes() {
    return this.intervalMinutes;
  }

  public ConfigProperty<String> allowedDomains() {
    return this.allowedDomains;
  }

}

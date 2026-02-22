package sawfowl.automessages.configure;

import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Comment;
import org.spongepowered.configurate.objectmapping.meta.Setting;

import sawfowl.localeapi.api.ConfigTypes;

@ConfigSerializable
public class Config {

	public Config(){}

	@Setting("Random")
	private boolean random = false;
	@Setting("UpdateInterval")
	private int updateInterval = 60;
	@Setting("LocaleGenConfigType")
	@Comment("-> Hocon | Json | Yaml")
	private ConfigTypes configType = ConfigTypes.HOCON;

	public int getUpdateInterval() {
		return updateInterval;
	}

	public boolean isRandom() {
		return random;
	}

	public ConfigTypes getConfigType() {
		return configType;
	}

}

package sawfowl.automessages;

import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.spongepowered.api.Server;
import org.spongepowered.api.Sponge;
import org.spongepowered.api.config.ConfigDir;
import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.api.event.Listener;
import org.spongepowered.api.event.lifecycle.RefreshGameEvent;
import org.spongepowered.api.event.lifecycle.StartedEngineEvent;
import org.spongepowered.api.scheduler.ScheduledTask;
import org.spongepowered.api.scheduler.Task;
import org.spongepowered.api.util.locale.Locales;
import org.spongepowered.plugin.PluginContainer;
import org.spongepowered.plugin.builtin.jvm.Plugin;

import com.google.inject.Inject;

import net.kyori.adventure.audience.Audience;

import sawfowl.automessages.configure.Config;
import sawfowl.automessages.configure.PluginLocale;
import sawfowl.localeapi.api.ConfigTypes;
import sawfowl.localeapi.api.LocalesList;
import sawfowl.localeapi.api.TextUtils;
import sawfowl.localeapi.api.config.ReferencedConfig;
import sawfowl.localeapi.api.serializetools.ItemStackSerializerType;
import sawfowl.localeapi.api.services.ConfigurationService;
import sawfowl.localeapi.api.services.LocaleService;

@Plugin("automessages")
public class AutoMessages {

	private PluginContainer pluginContainer;
	private static Logger logger;
	//private ConfigurationReference<CommentedConfigurationNode> mainConfigReference;
	//private ValueReference<Config, CommentedConfigurationNode> mainConfig;
	private ReferencedConfig<Config> config;
	//private Locales locales;
	private ScheduledTask scheduledTask;
	private static AutoMessages instance;
	private LocalesList<PluginLocale> locales;

	public static AutoMessages getInstance() {
		return instance;
	}

	public PluginContainer getPluginContainer() {
		return pluginContainer;
	}

	public Config getConfig() {
		return config.get();
	}

	@Inject
	public AutoMessages(PluginContainer pluginContainer, @ConfigDir(sharedRoot = false) Path configDir) {
		instance = this;
		logger = LogManager.getLogger("AutoMessages");
		this.pluginContainer = pluginContainer;
		config = ConfigurationService.getInstance().createReferencedConfig(pluginContainer, Config.class).setPath(configDir).setName("Config").setType(ConfigTypes.HOCON).setItemStackSerializerType(ItemStackSerializerType.JSON).build();
		locales = LocaleService.getInstance().createLocales(pluginContainer, PluginLocale.class);
		if(!locales.contains(Locales.DEFAULT)) locales.createReferencedTranslation(ConfigTypes.HOCON, Locales.DEFAULT, PluginLocale.class);
		if(!locales.contains(Locales.RU_RU)) locales.createReferencedTranslation(ConfigTypes.HOCON, Locales.RU_RU, PluginLocale.createRussianLocale());
	}

	@Listener
	public void onCompleteLoad(StartedEngineEvent<Server> event) {
		createTask();
	}

	@Listener
	public void onReload(RefreshGameEvent event) {
		config.load();
		Optional<ServerPlayer> optPlayer = event.cause().first(ServerPlayer.class);
		if(optPlayer.isPresent()) {
			ServerPlayer player = optPlayer.get();
			player.sendMessage(locales.getAsReferenced(player).getReload());
		} else {
			Optional<Audience> optAudience = event.cause().first(Audience.class);
			if(optAudience.isPresent()) {
				optAudience.get().sendMessage(locales.getSystemAsReferenced().getReload());
			} else logger.info(TextUtils.clearDecorations(locales.getSystemAsReferenced().getReload()));
		}
		createTask();
	}

	private void createTask() {
		if(scheduledTask != null) {
			scheduledTask.cancel();
			scheduledTask = null;
		}
		scheduledTask = Sponge.asyncScheduler().submit(
			Task.builder().interval(getConfig().getUpdateInterval(), TimeUnit.SECONDS).plugin(pluginContainer).execute(() -> {
				if(getConfig().isRandom()) {
					Sponge.server().onlinePlayers().forEach(player -> {
						if(!locales.getAsReferenced(player).isEmpty()) player.sendMessage(locales.getAsReferenced(player).random());
					});
					locales.forEach(locale -> locale.toReferenceTranslation(PluginLocale.class).get().updateRandom());
				} else Sponge.server().onlinePlayers().forEach(player -> {
					if(!locales.getAsReferenced(player).isEmpty()) player.sendMessage(locales.getAsReferenced(player).next());
				});
			}).build()
		);
	}

}

package sawfowl.automessages.configure;

import java.util.Locale;

import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.configurate.ConfigurateException;

import sawfowl.automessages.AutoMessages;
import sawfowl.localeapi.api.ConfigTypes;
import sawfowl.localeapi.api.LocaleService;
import sawfowl.localeapi.api.PluginLocale;

public class Locales {

	private final LocaleService localeService;
	private String[] localesTags;
	private String pluginid = "automessages";
	public Locales(LocaleService localeService) {
		this.localeService = localeService;
		localeService.localesExist(pluginid);
		localeService.createPluginLocale(pluginid, ConfigTypes.HOCON, org.spongepowered.api.util.locale.Locales.DEFAULT);
		localeService.createPluginLocale(pluginid, ConfigTypes.YAML, org.spongepowered.api.util.locale.Locales.RU_RU);
		localeService.setDefaultReference(AutoMessages.getInstance().getPluginContainer(), sawfowl.automessages.configure.PluginLocale.class);
		generateDefault();
		generateRu();
	}

	public LocaleService getLocaleService() {
		return localeService;
	}

	public String[] getLocalesTags() {
		if(localesTags != null) return localesTags;
		return localesTags = localeService.getLocalesList().stream().map(Locale::toLanguageTag).toList().stream().toArray(String[]::new);
	}

	public sawfowl.automessages.configure.PluginLocale getLocale(ServerPlayer player) {
		return getLocale(player.locale());
	}

	public sawfowl.automessages.configure.PluginLocale getLocale(Locale locale) {
		return getPluginLocale(locale).asReference(sawfowl.automessages.configure.PluginLocale.class);
	}

	public sawfowl.automessages.configure.PluginLocale getSystemLocale() {
		return getPluginLocale(localeService.getSystemOrDefaultLocale()).asReference(sawfowl.automessages.configure.PluginLocale.class);
	}

	public void updateRandom() {
		localeService.getPluginLocales(pluginid).values().stream().forEach(locale -> {
			locale.asReference(sawfowl.automessages.configure.PluginLocale.class).updateRandom();
		});
	}

	private void generateDefault() {
		if(getPluginLocale(org.spongepowered.api.util.locale.Locales.DEFAULT).getLocaleRootNode().empty()) try {
			getPluginLocale(org.spongepowered.api.util.locale.Locales.DEFAULT).setLocaleReference(sawfowl.automessages.configure.PluginLocale.class);
			getPluginLocale(org.spongepowered.api.util.locale.Locales.DEFAULT).saveLocaleNode();
		} catch (ConfigurateException e) {
			e.printStackTrace();
		}
	}

	private void generateRu() {
		if(getPluginLocale(org.spongepowered.api.util.locale.Locales.RU_RU).getLocaleRootNode().empty()) try {
			getPluginLocale(org.spongepowered.api.util.locale.Locales.RU_RU).setLocaleReference(sawfowl.automessages.configure.PluginLocale.createRussianLocale());
			getPluginLocale(org.spongepowered.api.util.locale.Locales.RU_RU).saveLocaleNode();
		} catch (ConfigurateException e) {
			e.printStackTrace();
		}
	}

	private PluginLocale getPluginLocale(Locale locale) {
		return localeService.getPluginLocales(pluginid).getOrDefault(locale, localeService.getPluginLocales(pluginid).get(org.spongepowered.api.util.locale.Locales.DEFAULT));
	}

}

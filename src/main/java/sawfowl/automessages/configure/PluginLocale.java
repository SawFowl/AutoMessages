package sawfowl.automessages.configure;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Setting;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import sawfowl.localeapi.api.LocaleReference;

@ConfigSerializable
public class PluginLocale implements LocaleReference {

	@Setting("Messages")
	private List<Component> messages = Arrays.asList(
		deserialize("&bDemo clickable message with a link to the developer's discord server")
			.clickEvent(ClickEvent.openUrl("https://discord.gg/7xnZGSYJH9")),
		deserialize("&3===========================\n&eA simple message with line breaks.\n&3==========================="),
		deserialize("&2Message with pop-up text display on hovering")
			.hoverEvent(HoverEvent.showText(deserialize("&e&lHello, world!"))),
		deserialize("&#0e93d2T&#299fd7h&#44abdce &#5eb7e1g&#79c3e6r&#94cfeba&#afdbf0d&#c9e7f5i&#e4f3fae&#ffffffn&#fae7e7t &#f5cfcfm&#f0b7b7e&#eb9f9fs&#e68787s&#e16f6fa&#dc5757g&#d73f3fe&#d22727."),
		deserialize("&#0e93d2&m=&#2190ca&m=&#338cc1&m=&#4689b9&m=&#5885b1&m=&#6b82a8&m=&#7d7ea0&m=&#907b98&m=&#a27790&m=&#b57487&m=&#c7707f&m=&#da6d77&m=&#ec696e&m=&#ff6666&m=&#ec696e&m=&#da6d77&m=&#c7707f&m=&#b57487&m=&#a27790&m=&#907b98&m=&#7d7ea0&m=&#6b82a8&m=&#5885b1&m=&#4689b9&m=&#338cc1&m=&#2190ca&m=&#0e93d2&m=\n&eMessage with a combination of the functionality of other options.\n&#0e93d2&m=&#2190ca&m=&#338cc1&m=&#4689b9&m=&#5885b1&m=&#6b82a8&m=&#7d7ea0&m=&#907b98&m=&#a27790&m=&#b57487&m=&#c7707f&m=&#da6d77&m=&#ec696e&m=&#ff6666&m=&#ec696e&m=&#da6d77&m=&#c7707f&m=&#b57487&m=&#a27790&m=&#907b98&m=&#7d7ea0&m=&#6b82a8&m=&#5885b1&m=&#4689b9&m=&#338cc1&m=&#2190ca&m=&#0e93d2&m=")
			.clickEvent(ClickEvent.openUrl("https://discord.gg/7xnZGSYJH9"))
			.hoverEvent(HoverEvent.showText(deserialize("&bClick to open the link")))
	);
	@Setting("ReloadMessage")
	private Component reload = deserialize("&aPlugin reloaded");
	private Component random;
	private int last = 0;

	public PluginLocale() {}

	public static PluginLocale createRussianLocale() {
		PluginLocale locale = new PluginLocale();
		locale.messages = Arrays.asList(
			locale.deserialize("&bДемонстрационное кликабельное сообщение с ссылкой на дискорд сервер разработчика")
				.clickEvent(ClickEvent.openUrl("https://discord.gg/7xnZGSYJH9")),
			locale.deserialize("&3===========================\n&eПростое сообщение с переносом строк.\n&3==========================="),
			locale.deserialize("&2Сообщение с отображением всплывающего текста при наведении")
				.hoverEvent(HoverEvent.showText(locale.deserialize("&e&lПривет мир!"))),
			locale.deserialize("&#fb0000С&#fb1a1aо&#fc3333о&#fc4d4dб&#fd6666щ&#fd8080е&#fd9999н&#feb3b3и&#feccccе &#ffe6e6с &#ffffffг&#e7f1f6р&#cee3edа&#b6d5e4д&#9dc7dbи&#85b9d3е&#6dabcaн&#549dc1т&#3c8fb8о&#2381afм&#0b73a6."),
			locale.deserialize("&#0e93d2&m=&#2190ca&m=&#338cc1&m=&#4689b9&m=&#5885b1&m=&#6b82a8&m=&#7d7ea0&m=&#907b98&m=&#a27790&m=&#b57487&m=&#c7707f&m=&#da6d77&m=&#ec696e&m=&#ff6666&m=&#ec696e&m=&#da6d77&m=&#c7707f&m=&#b57487&m=&#a27790&m=&#907b98&m=&#7d7ea0&m=&#6b82a8&m=&#5885b1&m=&#4689b9&m=&#338cc1&m=&#2190ca&m=&#0e93d2&m=\n&eСообщение с комбинацией функционала других вариантов.\n&#0e93d2&m=&#2190ca&m=&#338cc1&m=&#4689b9&m=&#5885b1&m=&#6b82a8&m=&#7d7ea0&m=&#907b98&m=&#a27790&m=&#b57487&m=&#c7707f&m=&#da6d77&m=&#ec696e&m=&#ff6666&m=&#ec696e&m=&#da6d77&m=&#c7707f&m=&#b57487&m=&#a27790&m=&#907b98&m=&#7d7ea0&m=&#6b82a8&m=&#5885b1&m=&#4689b9&m=&#338cc1&m=&#2190ca&m=&#0e93d2&m=")
				.clickEvent(ClickEvent.openUrl("https://discord.gg/7xnZGSYJH9"))
				.hoverEvent(HoverEvent.showText(locale.deserialize("&bКлик для открытия ссылки.")))
		);
		locale.reload = locale.deserialize("&aПлагин перезагружен");
		return locale;
	}

	public Component next() {
		if(last >= messages.size() - 1) {
			last = 0;
		} else last++;
		return messages.get(last);
	}

	public Component random() {
		if(random == null) updateRandom();
		return random;
	}

	public Component getReload() {
		return reload;
	}

	public boolean isEmpty() {
		return messages.isEmpty();
	}

	public void updateRandom() {
		if(isEmpty()) return;
		this.random = messages.get(ThreadLocalRandom.current().nextInt(messages.size()));
	}

}

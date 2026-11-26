package eu.pintergabor.earlytobed;

import eu.pintergabor.earlytobed.item.ModModelProvider;
import eu.pintergabor.earlytobed.item.ModRecipeGenerator;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import org.jspecify.annotations.NonNull;


@EventBusSubscriber(modid = Global.MODID, value = Dist.CLIENT)
public class ModDataGenerator {

	@SubscribeEvent
	public static void listen0(@NonNull GatherDataRegistryEntriesEvent event) {
		event
			// Create recipes.
			.add(ModRecipeGenerator.create());
	}

	@SubscribeEvent
	public static void listen1(GatherDataEvent.@NonNull Client event) {
		// Create models.
		event.createProvider(ModModelProvider::new);
	}
}

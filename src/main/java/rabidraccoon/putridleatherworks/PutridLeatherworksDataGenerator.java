package rabidraccoon.putridleatherworks;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import rabidraccoon.putridleatherworks.providers.PutridLeatherworksRecipeProvider;

public class PutridLeatherworksDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(PutridLeatherworksRecipeProvider::new);
	}
}

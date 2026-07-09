package dev.siepert.qol;

import net.minecraft.src.Block;
import net.minecraft.src.ItemStack;
import net.minecraftborge.loader.event.EventBusSubscriber;
import net.minecraftborge.loader.event.EventHandler;
import net.minecraftborge.loader.event.IModLifecycleListener;
import net.minecraftborge.loader.event.lifecycle.ModPreInitializationEvent;
import net.minecraftborge.loader.event.misc.FurnaceBurnTimeEvent;

@EventBusSubscriber(SiepertQoL.MODID)
public class SiepertQoL implements IModLifecycleListener {
	public static final String MODID = "siepert_qol";

	@Override
	public void modPreInit(ModPreInitializationEvent event) {
		System.out.println("Applying stat fixes...");
		StatFixer.enableStats(Block.leaves);
		StatFixer.enableStats(Block.fire);
		StatFixer.enableStats(Block.mobSpawner);
		StatFixer.enableStats(Block.trapdoor);

		StatFixer.disableStats(Block.pistonExtension);
		StatFixer.disableStats(Block.pistonMoving);
		StatFixer.disableStats(Block.lockedChest);

		System.out.println("Applying block hardness fixes...");
		Block.pistonBase
				.setHardness(Block.cobblestone.getHardness())
				.setResistance(Block.cobblestone.getExplosionResistance(null))
				.setHarvestLevel("pickaxe", 0)
				.setStepSound(Block.soundStoneFootstep);
		Block.pistonStickyBase
				.setHardness(Block.cobblestone.getHardness())
				.setResistance(Block.cobblestone.getExplosionResistance(null))
				.setHarvestLevel("pickaxe", 0)
				.setStepSound(Block.soundStoneFootstep);
		Block.pistonExtension
				.setHardness(Block.cobblestone.getHardness())
				.setResistance(Block.cobblestone.getExplosionResistance(null))
				.setHarvestLevel("pickaxe", 0)
				.setStepSound(Block.soundWoodFootstep);
	}

	@EventHandler
	public static void 	getItemBurnTime(FurnaceBurnTimeEvent event) {
		if (event.isCanceled()) return;
		ItemStack stack = event.getStack();

		int itemID = stack.itemID;
		switch (itemID) {
			case 12+4096:
			case 13+4096:
			case 14+4096:
			case 15+4096:
			case 34+4096:
				event.setBurnTime(200);
				break;
		}
	}
}

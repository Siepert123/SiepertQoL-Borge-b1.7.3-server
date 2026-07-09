package dev.siepert.qol;

import net.minecraft.src.Block;

import java.lang.reflect.Field;

public class StatFixer {
	private static final Field fieldEnableStats;

	public static void enableStats(Block block) {
		try {
			fieldEnableStats.setBoolean(block, true);
		} catch (Exception e) {
			System.err.println("Failed to enable stats for block #" + block.blockID + ": " + e);
		}
	}
	public static void disableStats(Block block) {
		try {
			fieldEnableStats.setBoolean(block, false);
		} catch (Exception e) {
			System.err.println("Failed to disable stats for block #" + block.blockID + ": " + e);
		}
	}

	static {
		try {
			fieldEnableStats = Block.class.getDeclaredField("br");
			fieldEnableStats.setAccessible(true);
		} catch (Exception e) {
			throw new RuntimeException("Field problems", e);
		}
	}
}

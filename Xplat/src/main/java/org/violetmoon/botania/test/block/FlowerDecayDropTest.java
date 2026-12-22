package org.violetmoon.botania.test.block;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;

import org.violetmoon.botania.common.block.BotaniaBlocks;
import org.violetmoon.botania.common.component.BotaniaDataComponents;

/**
 * Passively decaying flowers must keep their decay progress when broken, otherwise replanting resets the timer.
 */
public class FlowerDecayDropTest {
	private static final BlockPos FLOWER_POS = new BlockPos(16, 16, 16);
	private static final String TEMPLATE = "botania:block/flower_binding_arena";

	@GameTest(template = TEMPLATE)
	public void testDaybloomKeepsDecay(GameTestHelper helper) {
		testKeepsDecay(helper, BotaniaBlocks.DAYBLOOM);
	}

	@GameTest(template = TEMPLATE)
	public void testFloatingDaybloomKeepsDecay(GameTestHelper helper) {
		testKeepsDecay(helper, BotaniaBlocks.FLOATING_DAYBLOOM);
	}

	@GameTest(template = TEMPLATE)
	public void testNightshadeKeepsDecay(GameTestHelper helper) {
		testKeepsDecay(helper, BotaniaBlocks.NIGHTSHADE);
	}

	@GameTest(template = TEMPLATE)
	public void testFloatingNightshadeKeepsDecay(GameTestHelper helper) {
		testKeepsDecay(helper, BotaniaBlocks.FLOATING_NIGHTSHADE);
	}

	@GameTest(template = TEMPLATE)
	public void testHydroangeasKeepsDecay(GameTestHelper helper) {
		testKeepsDecay(helper, BotaniaBlocks.HYDROANGEAS);
	}

	private static void testKeepsDecay(GameTestHelper helper, Block flower) {
		helper.setBlock(FLOWER_POS.below(), Blocks.GRASS_BLOCK);
		helper.setBlock(FLOWER_POS, flower);
		helper.startSequence()
				.thenExecuteAfter(20, () -> {
					BlockPos pos = helper.absolutePos(FLOWER_POS);
					BlockEntity be = helper.getBlockEntity(FLOWER_POS);
					List<ItemStack> drops = Block.getDrops(helper.getBlockState(FLOWER_POS), helper.getLevel(), pos, be);
					helper.assertTrue(drops.size() == 1 && drops.getFirst().is(flower.asItem()),
							"Expected exactly one dropped flower, got " + drops);
					helper.assertTrue(drops.getFirst().getOrDefault(BotaniaDataComponents.DECAY_TICKS, 0) > 0,
							"Dropped flower lost its decay progress");
				})
				.thenSucceed();
	}
}

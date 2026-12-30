package com.serilum.dragondropselytra.util;

import com.serilum.collective.objects.ExtraMobDrop;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;

public class Util {
	public static List<ExtraMobDrop> getExtraMobDrops(EntityType<?> entityType) {
		List<ExtraMobDrop> extraMobDrops = new ArrayList<>();
		if (entityType.equals(EntityTypes.ENDER_DRAGON)) {
			extraMobDrops.add(new ExtraMobDrop(new ItemStack(Items.ELYTRA), 1.0));
		}

		return extraMobDrops;
	}
}

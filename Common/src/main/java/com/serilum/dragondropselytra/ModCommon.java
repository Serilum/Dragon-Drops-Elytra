package com.serilum.dragondropselytra;

import com.serilum.collective.compat.LootViewerCompatibility;
import com.serilum.dragondropselytra.util.Util;

public class ModCommon {

	public static void init() {
		load();
	}

	private static void load() {
		LootViewerCompatibility.registerExtraMobDrops(Util::getExtraMobDrops);
	}
}

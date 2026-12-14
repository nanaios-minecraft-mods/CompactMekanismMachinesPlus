package com.nanaios.CompactMekanismMachinesPlus.common.registries;

import com.nanaios.CompactMekanismMachinesPlus.common.CompactMekanismMachinesPlus;
import mekanism.common.registration.MekanismDeferredHolder;
import mekanism.common.registration.impl.DataComponentDeferredRegister;
import net.minecraft.core.component.DataComponentType;

public class CompactPlusDataComponents {
    private CompactPlusDataComponents() {}
    public static final DataComponentDeferredRegister DATA_COMPONENTS = new DataComponentDeferredRegister(CompactMekanismMachinesPlus.MODID);

    //The shape of a compact thermoelectric boiler, kept on the item it drops when broken
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<Integer>> DISPERSERS_Y = DATA_COMPONENTS.registerNonNegativeInt("dispersers_y");
    public static final MekanismDeferredHolder<DataComponentType<?>, DataComponentType<Integer>> SUPER_HEATING_ELEMENTS = DATA_COMPONENTS.registerNonNegativeInt("super_heating_elements");
}

package org.antarcticgardens.cna;

import com.zurrtum.create.content.processing.sequenced.SequencedAssemblyItem;
import net.minecraft.world.item.Item;
import org.antarcticgardens.cna.content.electricity.wire.ElectricWireItem;
import org.antarcticgardens.cna.registry.CNARegistry;
import org.antarcticgardens.cna.registry.Entry;

public class CNAItems {
    public static final Entry<Item> OVERCHARGED_GOLD = CNARegistry.item("overcharged_gold", Item::new, true);
    public static final Entry<Item> OVERCHARGED_IRON = CNARegistry.item("overcharged_iron", Item::new, true);
    public static final Entry<Item> OVERCHARGED_DIAMOND = CNARegistry.item("overcharged_diamond", Item::new, true);
    public static final Entry<Item> NUCLEAR_FUEL = CNARegistry.item("nuclear_fuel", Item::new, true);
    public static final Entry<Item> THORIUM = CNARegistry.item("thorium", Item::new, true);
    public static final Entry<Item> RADIOACTIVE_THORIUM = CNARegistry.item("radioactive_thorium", Item::new, true);
    public static final Entry<SequencedAssemblyItem> INCOMPLETE_FUEL = CNARegistry.item("incomplete_fuel", SequencedAssemblyItem::new, false);
    public static final Entry<SequencedAssemblyItem> INCOMPLETE_REACTOR_CASING = CNARegistry.item("incomplete_reactor_casing", SequencedAssemblyItem::new, false);
    public static final Entry<SequencedAssemblyItem> INCOMPLETE_WIRE = CNARegistry.item("incomplete_wire", SequencedAssemblyItem::new, false);
    public static final Entry<SequencedAssemblyItem> INCOMPLETE_ENCHANTED_GOLDEN_APPLE = CNARegistry.item("incomplete_enchanted_golden_apple", SequencedAssemblyItem::new, false);
    public static final Entry<Item> OVERCHARGED_IRON_SHEET = CNARegistry.item("overcharged_iron_sheet", Item::new, true);
    public static final Entry<Item> OVERCHARGED_GOLDEN_SHEET = CNARegistry.item("overcharged_golden_sheet", Item::new, true);
    public static final Entry<Item> BLANK_CIRCUIT = CNARegistry.item("blank_circuit", Item::new, true);
    public static final Entry<Item> COPPER_CIRCUIT = CNARegistry.item("copper_circuit", Item::new, true);
    public static final Entry<ElectricWireItem> COPPER_WIRE = CNARegistry.item("copper_wire", ElectricWireItem::newCopperWire, true);
    public static final Entry<ElectricWireItem> OVERCHARGED_IRON_WIRE = CNARegistry.item("overcharged_iron_wire", ElectricWireItem::newIronWire, true);
    public static final Entry<ElectricWireItem> OVERCHARGED_GOLDEN_WIRE = CNARegistry.item("overcharged_golden_wire", ElectricWireItem::newGoldenWire, true);
    public static final Entry<ElectricWireItem> OVERCHARGED_DIAMOND_WIRE = CNARegistry.item("overcharged_diamond_wire", ElectricWireItem::newDiamondWire, true);

    public static void load() {
    }
}

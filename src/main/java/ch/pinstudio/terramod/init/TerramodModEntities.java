/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;

import ch.pinstudio.terramod.entity.TerrawolftestEntity;
import ch.pinstudio.terramod.entity.PatrickEntity;
import ch.pinstudio.terramod.entity.CanardEntity;
import ch.pinstudio.terramod.TerramodMod;

@EventBusSubscriber
public class TerramodModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, TerramodMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<PatrickEntity>> PATRICK = register("patrick",
			EntityType.Builder.<PatrickEntity>of(PatrickEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<CanardEntity>> CANARD = register("canard",
			EntityType.Builder.<CanardEntity>of(CanardEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TerrawolftestEntity>> TERRAWOLFTEST = register("terrawolftest",
			EntityType.Builder.<TerrawolftestEntity>of(TerrawolftestEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		PatrickEntity.init(event);
		CanardEntity.init(event);
		TerrawolftestEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(PATRICK.get(), PatrickEntity.createAttributes().build());
		event.put(CANARD.get(), CanardEntity.createAttributes().build());
		event.put(TERRAWOLFTEST.get(), TerrawolftestEntity.createAttributes().build());
	}
}
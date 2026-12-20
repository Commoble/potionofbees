package commoble.potionofbees;

import java.util.Optional;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class WorldUtil
{
	public static final Identifier TINY_BEE_SCALE = PotionOfBeesMod.id("tiny_bee_scale");

	public static void spawnAngryBees(ServerLevel world, Vec3 vec)
	{
		AABB targetBox = new AABB(vec,vec).inflate(PotionOfBeesMod.BEE_SEARCH_RADIUS);

		Optional<LivingEntity> optionalTarget =
			world.getEntitiesOfClass(LivingEntity.class, targetBox, WorldUtil::isValidBeeTarget).stream()
				.reduce((entityA, entityB) -> entityB.distanceToSqr(vec) < entityA.distanceToSqr(vec) ? entityB : entityA);
		
		@Nullable LivingEntity target = optionalTarget.orElse(null);
		
		
		int bees = 3 + world.getRandom().nextInt(5) + world.getRandom().nextInt(5);
		
		int maxTime = 3000;
		int ticksToExist = maxTime/bees;

		for (int i=0; i<bees; i++)
		{
			spawnAngryBee(world, vec, target, ticksToExist);
		}
	}
	
	public static void spawnAngryBee(ServerLevel world, Vec3 vec, @Nullable LivingEntity target, int ticksToExist)
	{
		BlockPos spawnPos = new BlockPos((int)vec.x, (int)vec.y, (int)vec.z);
		Entity ent = EntityTypes.BEE.spawn(world, spawnPos, EntitySpawnReason.EVENT);
		if (ent instanceof Bee bee)
		{
			bee.setPos(vec.x, vec.y, vec.z);
			bee.addEffect(new MobEffectInstance(MobEffects.SPEED, ticksToExist, 1, false, false));
			bee.addEffect(new MobEffectInstance(PotionOfBeesMod.EVANESCENCE_EFFECT, ticksToExist, 0, false, false));
			@Nullable AttributeInstance scale = bee.getAttribute(Attributes.SCALE);
			if (scale != null)
			{
				scale.addPermanentModifier(new AttributeModifier(
					TINY_BEE_SCALE,
					-0.85F,
					Operation.ADD_MULTIPLIED_TOTAL));
			}
			if (target != null)
			{
				bee.setTarget(target);
				bee.targetSelector.addGoal(0, new AttackThingsThatAreNotBeesGoal(bee));
			}
		}
	}
	
	public static boolean isValidBeeTarget(LivingEntity ent)
	{
		return (ent.getType() != EntityTypes.BEE) && (!ent.isInvulnerable());
	}
}

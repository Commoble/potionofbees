package commoble.potionofbees.client;

import commoble.potionofbees.LingeringPotionOfBeesCloud;
import commoble.potionofbees.LingeringPotionOfBeesEntity;
import commoble.potionofbees.PotionOfBeesMod;
import commoble.potionofbees.SplashPotionOfBeesEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister.EntityRenderers;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(value=PotionOfBeesMod.MODID, dist=Dist.CLIENT)
public class ClientProxy
{
	public static final EntityRenderers ENTITY_RENDERERS = PotionOfBeesMod.defreg(DependentDeferredRegister::createEntityRenderers);
	public static final DeferredHolder<EntityRendererProvider<?>,EntityRendererProvider<SplashPotionOfBeesEntity>>
		SPLASH_POTION_OF_BEES_ENTITY_RENDERER = ENTITY_RENDERERS.registerRenderer(
			PotionOfBeesMod.SPLASH_POTION_OF_BEES_ENTITY,
			ThrownItemRenderer::new);
	public static final DeferredHolder<EntityRendererProvider<?>,EntityRendererProvider<LingeringPotionOfBeesEntity>>
		LINGERING_POTION_OF_BEES_ENTITY_RENDERER = ENTITY_RENDERERS.registerRenderer(
			PotionOfBeesMod.LINGERING_POTION_OF_BEES_ENTITY,
			ThrownItemRenderer::new);
	public static final DeferredHolder<EntityRendererProvider<?>,EntityRendererProvider<LingeringPotionOfBeesCloud>>
		LINGERING_POTION_OF_BEES_CLOUD_ENTITY_RENDERER = ENTITY_RENDERERS.registerRenderer(
			PotionOfBeesMod.LINGERING_POTION_OF_BEES_CLOUD_ENTITY,
			NoopRenderer::new);
	
	public ClientProxy()
	{
	}
}

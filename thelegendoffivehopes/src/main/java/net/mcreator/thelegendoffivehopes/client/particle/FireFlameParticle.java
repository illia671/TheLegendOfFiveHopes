package net.mcreator.thelegendoffivehopes.client.particle;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.multiplayer.ClientLevel;

@OnlyIn(Dist.CLIENT)
public class FireFlameParticle extends TextureSheetParticle {
	public static FireFlameParticleProvider provider(SpriteSet spriteSet) {
		return new FireFlameParticleProvider(spriteSet);
	}

	public static class FireFlameParticleProvider implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet spriteSet;

		public FireFlameParticleProvider(SpriteSet spriteSet) {
			this.spriteSet = spriteSet;
		}

		@Override
		public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
			return new FireFlameParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
		}
	}

	private final SpriteSet spriteSet;
	private final float startSize;
	private float angularVelocity;
	private float angularAcceleration;

	protected FireFlameParticle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
		super(world, x, y, z);
		this.spriteSet = spriteSet;
		// Початковий розмір
		this.setSize(0.7f, 0.7f);
		this.quadSize *= 0.8f;
		this.startSize = this.quadSize;
		// Швидша анімація за рахунок меншої тривалості
		this.lifetime = 24;
		// Фізика
		this.gravity = -0.3f;
		this.hasPhysics = true;
		// Частинки летять ближче
		this.xd = vx * 0.4;
		this.yd = vy * 0.4;
		this.zd = vz * 0.4;
		// Обертання
		this.angularVelocity = 0.5f;
		this.angularAcceleration = 0.5f;
		// Початкова текстура
		this.setSpriteFromAge(spriteSet);
	}

	@Override
	public ParticleRenderType getRenderType() {
		return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
	}

	@Override
	public int getLightColor(float partialTick) {
		return 0xF000F0;
	}

	@Override
	public void tick() {
		super.tick();
		this.oRoll = this.roll;
		this.roll += this.angularVelocity;
		this.angularVelocity += this.angularAcceleration;
		if (!this.removed) {
			float progress = (float) this.age / (float) this.lifetime;
			// Зменшення розміру
			this.quadSize = this.startSize * (1.0F - progress);
			// Плавне зникнення
			this.alpha = 1.0F - progress;
			// Безпечне оновлення анімації кадрів
			this.setSpriteFromAge(this.spriteSet);
		}
	}
}

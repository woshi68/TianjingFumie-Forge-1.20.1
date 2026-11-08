package com.Woshi68.TianjingFumie.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;

public class PollutionRoarBurstParticle extends TextureSheetParticle {
    private final SpriteSet sprites;
    private static final float BASE_QUAD = 2.4F;

    public PollutionRoarBurstParticle(ClientLevel level, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
        super(level, x,y,z);
        this.sprites = spriteSet;

        double speedScale = vx;
        if(speedScale > 0) {
            this.xd = (this.random.nextDouble() * 2D -1D) * speedScale;
            this.yd = this.random.nextDouble() * speedScale;
            this.zd = (this.random.nextDouble() * 2D -1D) * speedScale;
        }else{
            this.xd = 0;
            this.yd = 0;
            this.zd = 0;
        }

        this.lifetime = 18;
        this.quadSize = 2.4F;
        this.gravity = 0;
        this.setColor(0.15F,0.35F,0.2F);
        this.alpha = 0.9F;
        this.pickSprite(spriteSet);
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(sprites);
        float progress = (float)this.age/(float)this.lifetime;
        this.alpha = 0.9F * (1 - progress);
        this.quadSize = BASE_QUAD * (1 - progress * 0.6F);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;
        public Factory(SpriteSet sprites){
            this.spriteSet = sprites;
        }
        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double vx, double vy, double vz) {
            return new PollutionRoarBurstParticle(level,x,y,z,vx,vy,vz,spriteSet);
        }
    }
}
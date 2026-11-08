package com.Woshi68.TianjingFumie.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class PollutionParticle extends TextureSheetParticle {
    private final SpriteSet spriteSet;
    private static final float NORMAL_QUAD = 0.5F;

    public PollutionParticle(ClientLevel level, double x, double y, double z, double dx, double dy, double dz, SpriteSet sprites) {
        super(level, x, y, z);
        this.spriteSet = sprites;
        this.setSprite(sprites.get(this.random));
        this.quadSize = 0.9F;

        if(dx>0){
            this.xd = (random.nextDouble()*2-1)*dx;
            this.yd = (random.nextDouble()*2-1)*dy;
            this.zd = (random.nextDouble()*2-1)*dz;
        }else{
            this.xd = 0;
            this.yd = 0;
            this.zd = 0;
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(this.spriteSet);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public Factory(SpriteSet sprites) {
            this.spriteSet = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double dx, double dy, double dz) {
            return new PollutionParticle(level, x, y, z, dx, dy, dz, this.spriteSet);
        }
    }
}
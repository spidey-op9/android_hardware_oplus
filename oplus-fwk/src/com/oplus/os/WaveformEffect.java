package com.oplus.os;

/**
 * Minimal compatibility stub for the OPLUS waveform haptics API.
 *
 * The OPLUS camera (com.oplus.camera) instantiates
 * com.oplus.os.WaveformEffect$Builder unconditionally in VibrateManager's
 * constructor. OPLUS ROMs provide this class in their proprietary framework;
 * AOSP-derived ROMs do not, which makes the camera crash with a
 * NoClassDefFoundError before it can even draw.
 *
 * This stub only needs to resolve and be constructible. Actual vibration is
 * gated on the "linearmotor" system service (which AOSP does not expose), so
 * the camera never calls LinearmotorVibrator.vibrate() here.
 */
public class WaveformEffect {

    public static class Builder {
        private int mEffectType;
        private int mEffectStrength;
        private boolean mStrengthSettingEnabled;
        private boolean mAsynchronous;

        public Builder() {
        }

        public Builder setEffectType(int effectType) {
            mEffectType = effectType;
            return this;
        }

        public Builder setEffectStrength(int effectStrength) {
            mEffectStrength = effectStrength;
            return this;
        }

        public Builder setStrengthSettingEnabled(boolean enabled) {
            mStrengthSettingEnabled = enabled;
            return this;
        }

        public Builder setAsynchronous(boolean asynchronous) {
            mAsynchronous = asynchronous;
            return this;
        }

        public WaveformEffect build() {
            return new WaveformEffect(this);
        }
    }

    private WaveformEffect(Builder builder) {
    }
}

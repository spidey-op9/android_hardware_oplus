package com.oplus.os;

/**
 * Minimal compatibility stub for the OPLUS linear-motor vibrator.
 *
 * com.oplus.camera looks this up with
 * Context.getSystemService("linearmotor") and only calls vibrate() when the
 * lookup is non-null. AOSP does not register that service, so this class is
 * never actually invoked on this ROM; it only has to exist so the camera's
 * class references resolve.
 */
public class LinearmotorVibrator {

    public void vibrate(WaveformEffect effect) {
    }
}

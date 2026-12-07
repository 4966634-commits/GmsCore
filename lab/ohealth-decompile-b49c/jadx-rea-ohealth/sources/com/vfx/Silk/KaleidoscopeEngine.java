package com.vfx.Silk;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class KaleidoscopeEngine {
    private static final String TAG = "KaleidoscopeEngine";
    private static Map<Integer, a> mKaleidoscopeEngineControls = new ConcurrentHashMap();

    public interface a {
        void B0();

        void U6(int i, int i2);

        void Y5();

        void i6(float f, float f2);

        void i9();

        void m3();

        void x8();

        void z2(float f);
    }

    public static void onAutoDrawFinished(int i, int i2, int i3) {
        a aVar = mKaleidoscopeEngineControls.get(Integer.valueOf(i));
        if (aVar == null) {
            Log.d(TAG, "VFX-----------------find KaleidoscopeEngineControl with vfxID: " + i + ", when onAutoDrawFinished");
            return;
        }
        Log.d(TAG, "VFX-----------------onAutoDrawFinished--------------------, vfxID: " + i + ", start: " + Integer.toHexString(i2) + ", end: " + Integer.toHexString(i3));
        aVar.U6(i2, i3);
    }

    public static void onIntroFinished(int i) {
        a aVar = mKaleidoscopeEngineControls.get(Integer.valueOf(i));
        if (aVar != null) {
            Log.d(TAG, "VFX-----------------onIntroFinished--------------------, vfxID: " + i);
            aVar.i9();
            return;
        }
        Log.d(TAG, "VFX-----------------find KaleidoscopeEngineControl with vfxID: " + i + ", when onIntroFinished");
    }

    public static void onPlaybackFinished(int i) {
        a aVar = mKaleidoscopeEngineControls.get(Integer.valueOf(i));
        if (aVar != null) {
            Log.d(TAG, "VFX-----------------onPlaybackFinished--------------------, vfxID: " + i);
            aVar.m3();
            return;
        }
        Log.d(TAG, "VFX-----------------find KaleidoscopeEngineControl with vfxID: " + i + ", when onPlaybackFinished");
    }

    public static void onPlaybackParsed(int i, float f) {
        a aVar = mKaleidoscopeEngineControls.get(Integer.valueOf(i));
        if (aVar == null) {
            Log.d(TAG, "VFX-----------------find KaleidoscopeEngineControl with vfxID: " + i + ", when onPlaybackParsed");
            return;
        }
        Log.d(TAG, "VFX-----------------onPlaybackParsed--------------------, vfxID: " + i + ", ratio: " + f);
        aVar.z2(f);
    }

    public static void onPlaybackStarted(int i, float f, float f2, int i2) {
        a aVar = mKaleidoscopeEngineControls.get(Integer.valueOf(i));
        if (aVar == null) {
            Log.d(TAG, "VFX-----------------find KaleidoscopeEngineControl with vfxID: " + i + ", when onPlaybackStarted");
            return;
        }
        Log.d(TAG, "VFX-----------------onPlaybackStarted--------------------, vfxID: " + i + ", time: " + f + ", ratio: " + f2 + ", frames: " + i2);
        aVar.i6(f, f2);
    }

    public static void onSceneCreated(int i) {
        a aVar = mKaleidoscopeEngineControls.get(Integer.valueOf(i));
        if (aVar != null) {
            Log.d(TAG, "VFX-----------------onSceneCreated--------------------, vfxID: " + i);
            aVar.x8();
            return;
        }
        Log.d(TAG, "VFX-----------------find KaleidoscopeEngineControl with vfxID: " + i + ", when onSceneCreated");
    }

    public static void onSilkBegin(int i) {
        a aVar = mKaleidoscopeEngineControls.get(Integer.valueOf(i));
        if (aVar != null) {
            Log.d(TAG, "VFX-----------------onSilkBegin--------------------, vfxID: " + i);
            aVar.Y5();
            return;
        }
        Log.d(TAG, "VFX-----------------find KaleidoscopeEngineControl with vfxID: " + i + ", when onSilkBegin");
    }

    public static void onSilkCompleted(int i) {
        a aVar = mKaleidoscopeEngineControls.get(Integer.valueOf(i));
        if (aVar != null) {
            Log.d(TAG, "VFX-----------------onSilkCompleted--------------------, vfxID: " + i);
            aVar.B0();
            return;
        }
        Log.d(TAG, "VFX-----------------find KaleidoscopeEngineControl with vfxID: " + i + ", when onSilkCompleted");
    }

    public void KaleidoscopeEngine() {
    }

    public void addEngineControlListener(int i, a aVar) {
        if (aVar != null) {
            Log.d(TAG, "VFX-----------------addEngineControlListener--------------------vfxID: " + i);
            mKaleidoscopeEngineControls.put(Integer.valueOf(i), aVar);
            return;
        }
        Log.d(TAG, "VFX-----------------addEngineControlListener failed--------------------vfxID: " + i + " is null");
    }

    public void removeEngineControlListener(int i) {
        Log.d(TAG, "VFX-----------------removeEngineControlListener--------------------vfxID: " + i);
        mKaleidoscopeEngineControls.remove(Integer.valueOf(i));
    }
}

package com.heytap.reflect;

import android.util.Log;
import androidx.camera.video.AudioStats;
import java.lang.reflect.Field;

/* loaded from: classes8.dex */
public class RefDouble {
    private static final String TAG = "RefDouble";
    private Field mField;

    public RefDouble(Class cls, Field field) throws NoSuchFieldException, SecurityException {
        Field declaredField = cls.getDeclaredField(field.getName());
        this.mField = declaredField;
        declaredField.setAccessible(true);
    }

    public double get(Object obj) {
        try {
            return this.mField.getDouble(obj);
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
    }

    public double getWithException(Object obj) throws IllegalAccessException, IllegalArgumentException {
        return this.mField.getDouble(obj);
    }

    public void set(Object obj, double d) throws IllegalAccessException, IllegalArgumentException {
        try {
            this.mField.setDouble(obj, d);
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
    }
}

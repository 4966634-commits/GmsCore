package com.badlogic.gdx;

/* loaded from: classes9.dex */
public interface Input {

    public enum OnscreenKeyboardType {
        Default,
        NumberPad,
        PhonePad,
        Email,
        Password,
        URI
    }

    public enum Orientation {
        Landscape,
        Portrait
    }

    public enum Peripheral {
        HardwareKeyboard,
        OnscreenKeyboard,
        MultitouchScreen,
        Accelerometer,
        Compass,
        Vibrator,
        HapticFeedback,
        Gyroscope,
        RotationVector,
        Pressure
    }

    public enum VibrationType {
        LIGHT,
        MEDIUM,
        HEAVY
    }

    boolean a();

    void b(int i, int i2, boolean z);

    float c();

    float d();
}

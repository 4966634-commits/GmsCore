package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class tar implements oir {
    public static final tar a = new tar();

    public static tar a() {
        return a;
    }

    @Override // com.oplus.aiunit.vision.oir
    public final jir zzb(Class cls) {
        if (!com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (jir) com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.j(cls.asSubclass(com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.class)).B(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.oplus.aiunit.vision.oir
    public final boolean zzc(Class cls) {
        return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.class.isAssignableFrom(cls);
    }
}

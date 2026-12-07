package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzasb implements zzjkd {
    @Override // com.google.android.gms.internal.wear_companion.zzjkd
    public final /* bridge */ /* synthetic */ Object zza(int i) {
        zzaud zzaudVar = zzaud.WATCH_FACE_LAYER_UNSPECIFIED;
        zzaud zzaudVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : zzaud.WATCH_FACE_LAYER_COMPLICATIONS_OVERLAY : zzaud.WATCH_FACE_LAYER_COMPLICATIONS : zzaud.WATCH_FACE_LAYER_BASE : zzaud.WATCH_FACE_LAYER_UNSPECIFIED;
        return zzaudVar2 == null ? zzaud.UNRECOGNIZED : zzaudVar2;
    }
}

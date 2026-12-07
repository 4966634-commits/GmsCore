package com.google.android.gms.internal.wear_companion;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcir implements Serializer {
    private final zzjlg zza;
    private final zzjit zzb;

    public /* synthetic */ zzcir(zzjlg defaultValue, zzjit zzjitVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        zzjit extensionRegistryLite = zzjit.zza();
        Intrinsics.checkNotNullExpressionValue(extensionRegistryLite, "getEmptyRegistry(...)");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(extensionRegistryLite, "extensionRegistryLite");
        this.zza = defaultValue;
        this.zzb = extensionRegistryLite;
    }

    @Override // androidx.datastore.core.Serializer
    public final /* synthetic */ Object getDefaultValue() {
        return this.zza;
    }

    @Override // androidx.datastore.core.Serializer
    public final Object readFrom(InputStream inputStream, Continuation continuation) throws CorruptionException {
        try {
            Object objZza = this.zza.zzan().zza(inputStream, this.zzb);
            Intrinsics.checkNotNull(objZza, "null cannot be cast to non-null type T of com.google.android.libraries.wear.companion.common.datastore.module.ProtoSerializer");
            return (zzjlg) objZza;
        } catch (zzjkj e) {
            zzjlg zzjlgVar = this.zza;
            new StringBuilder(String.valueOf(zzjlgVar).length() + 34);
            Objects.toString(zzjlgVar);
            throw new CorruptionException("Cannot read proto, default Value: ".concat(String.valueOf(zzjlgVar)), e);
        }
    }

    @Override // androidx.datastore.core.Serializer
    public final /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, Continuation continuation) throws IOException {
        ((zzjlg) obj).zzai(outputStream);
        return Unit.INSTANCE;
    }
}

package com.google.android.gms.activeunlock;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/google/android/gms/activeunlock/SettingsTileState;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "shouldShowActiveUnlockTile", "", "summary", "", "(ZLjava/lang/String;)V", "getShouldShowActiveUnlockTile", "()Z", "getSummary", "()Ljava/lang/String;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "Companion", "java.com.google.android.gmscore.integ.client.activeunlock_activeunlock_oem"}, k = 1, mv = {1, 8, 0}, xi = 48)
@ShowOemVariant
/* loaded from: classes3.dex */
public final class SettingsTileState extends AbstractSafeParcelable {
    private final boolean zza;

    @Nullable
    private final String zzb;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<SettingsTileState> CREATOR = new zzc();

    public SettingsTileState(boolean z, @NonNull @Nullable String str) {
        this.zza = z;
        this.zzb = str;
    }

    /* renamed from: getShouldShowActiveUnlockTile, reason: from getter */
    public final boolean getZza() {
        return this.zza;
    }

    @NonNull
    @Nullable
    /* renamed from: getSummary, reason: from getter */
    public final String getZzb() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iA = xoh.a(dest);
        xoh.g(dest, 1, getZza());
        xoh.H(dest, 2, getZzb(), false);
        xoh.b(dest, iA);
    }
}

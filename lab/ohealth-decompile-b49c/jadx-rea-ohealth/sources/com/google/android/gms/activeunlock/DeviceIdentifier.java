package com.google.android.gms.activeunlock;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000eH\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/google/android/gms/activeunlock/DeviceIdentifier;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "bluetoothAddress", "", "(Ljava/lang/String;)V", "getBluetoothAddress", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "java.com.google.android.gmscore.integ.client.activeunlock_activeunlock_oem"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DeviceIdentifier extends AbstractSafeParcelable {

    /* renamed from: zza, reason: from toString */
    @NotNull
    private final String bluetoothAddress;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<DeviceIdentifier> CREATOR = new zza();

    public DeviceIdentifier(@NonNull String bluetoothAddress) {
        Intrinsics.checkNotNullParameter(bluetoothAddress, "bluetoothAddress");
        this.bluetoothAddress = bluetoothAddress;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getBluetoothAddress() {
        return this.bluetoothAddress;
    }

    @NotNull
    public final DeviceIdentifier copy(@NonNull String bluetoothAddress) {
        Intrinsics.checkNotNullParameter(bluetoothAddress, "bluetoothAddress");
        return new DeviceIdentifier(bluetoothAddress);
    }

    public boolean equals(@NonNull @Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeviceIdentifier) && Intrinsics.areEqual(this.bluetoothAddress, ((DeviceIdentifier) other).bluetoothAddress);
    }

    @NotNull
    public final String getBluetoothAddress() {
        return this.bluetoothAddress;
    }

    public int hashCode() {
        return this.bluetoothAddress.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceIdentifier(bluetoothAddress=" + this.bluetoothAddress + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iA = xoh.a(dest);
        xoh.H(dest, 1, getBluetoothAddress(), false);
        xoh.b(dest, iA);
    }
}

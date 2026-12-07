package com.google.android.libraries.wear.companion.bondloss;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u0005J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/google/android/libraries/wear/companion/bondloss/BondLossEvent;", "Landroid/os/Parcelable;", "bluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "previousBondState", "", "bondRecovered", "", "wasUserTriggered", "timestampMillis", "", "<init>", "(Landroid/bluetooth/BluetoothDevice;IZZJ)V", "getBluetoothDevice", "()Landroid/bluetooth/BluetoothDevice;", "getPreviousBondState", "()I", "getBondRecovered", "()Z", "getWasUserTriggered", "getTimestampMillis", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "java.com.google.android.libraries.wear.companion.bondloss_bondloss"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BondLossEvent implements Parcelable {
    public static final Parcelable.Creator<BondLossEvent> CREATOR = new zza();

    /* renamed from: zza, reason: from toString */
    private final BluetoothDevice bluetoothDevice;

    /* renamed from: zzb, reason: from toString */
    private final int previousBondState;

    /* renamed from: zzc, reason: from toString */
    private final boolean bondRecovered;

    /* renamed from: zzd, reason: from toString */
    private final boolean wasUserTriggered;

    /* renamed from: zze, reason: from toString */
    private final long timestampMillis;

    public BondLossEvent(BluetoothDevice bluetoothDevice, int i, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "bluetoothDevice");
        this.bluetoothDevice = bluetoothDevice;
        this.previousBondState = i;
        this.bondRecovered = z;
        this.wasUserTriggered = z2;
        this.timestampMillis = j;
    }

    public static /* synthetic */ BondLossEvent copy$default(BondLossEvent bondLossEvent, BluetoothDevice bluetoothDevice, int i, boolean z, boolean z2, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bluetoothDevice = bondLossEvent.bluetoothDevice;
        }
        if ((i2 & 2) != 0) {
            i = bondLossEvent.previousBondState;
        }
        if ((i2 & 4) != 0) {
            z = bondLossEvent.bondRecovered;
        }
        if ((i2 & 8) != 0) {
            z2 = bondLossEvent.wasUserTriggered;
        }
        if ((i2 & 16) != 0) {
            j = bondLossEvent.timestampMillis;
        }
        long j2 = j;
        return bondLossEvent.copy(bluetoothDevice, i, z, z2, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final BluetoothDevice getBluetoothDevice() {
        return this.bluetoothDevice;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPreviousBondState() {
        return this.previousBondState;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getBondRecovered() {
        return this.bondRecovered;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getWasUserTriggered() {
        return this.wasUserTriggered;
    }

    /* renamed from: component5, reason: from getter */
    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    public final BondLossEvent copy(BluetoothDevice bluetoothDevice, int previousBondState, boolean bondRecovered, boolean wasUserTriggered, long timestampMillis) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "bluetoothDevice");
        return new BondLossEvent(bluetoothDevice, previousBondState, bondRecovered, wasUserTriggered, timestampMillis);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BondLossEvent)) {
            return false;
        }
        BondLossEvent bondLossEvent = (BondLossEvent) other;
        return Intrinsics.areEqual(this.bluetoothDevice, bondLossEvent.bluetoothDevice) && this.previousBondState == bondLossEvent.previousBondState && this.bondRecovered == bondLossEvent.bondRecovered && this.wasUserTriggered == bondLossEvent.wasUserTriggered && this.timestampMillis == bondLossEvent.timestampMillis;
    }

    public final BluetoothDevice getBluetoothDevice() {
        return this.bluetoothDevice;
    }

    public final boolean getBondRecovered() {
        return this.bondRecovered;
    }

    public final int getPreviousBondState() {
        return this.previousBondState;
    }

    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    public final boolean getWasUserTriggered() {
        return this.wasUserTriggered;
    }

    public int hashCode() {
        return (((((((this.bluetoothDevice.hashCode() * 31) + Integer.hashCode(this.previousBondState)) * 31) + Boolean.hashCode(this.bondRecovered)) * 31) + Boolean.hashCode(this.wasUserTriggered)) * 31) + Long.hashCode(this.timestampMillis);
    }

    public String toString() {
        BluetoothDevice bluetoothDevice = this.bluetoothDevice;
        int length = String.valueOf(bluetoothDevice).length();
        int i = this.previousBondState;
        int length2 = String.valueOf(i).length();
        boolean z = this.bondRecovered;
        int length3 = String.valueOf(z).length();
        boolean z2 = this.wasUserTriggered;
        int length4 = String.valueOf(z2).length();
        long j = this.timestampMillis;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 16 + length3 + 19 + length4 + 18 + String.valueOf(j).length() + 1);
        sb.append("BondLossEvent(bluetoothDevice=");
        sb.append(bluetoothDevice);
        sb.append(", previousBondState=");
        sb.append(i);
        sb.append(", bondRecovered=");
        sb.append(z);
        sb.append(", wasUserTriggered=");
        sb.append(z2);
        sb.append(", timestampMillis=");
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.bluetoothDevice, flags);
        dest.writeInt(this.previousBondState);
        dest.writeInt(this.bondRecovered ? 1 : 0);
        dest.writeInt(this.wasUserTriggered ? 1 : 0);
        dest.writeLong(this.timestampMillis);
    }

    public /* synthetic */ BondLossEvent(BluetoothDevice bluetoothDevice, int i, boolean z, boolean z2, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bluetoothDevice, i, ((i2 & 4) == 0) & z, ((i2 & 8) == 0) & z2, (i2 & 16) != 0 ? System.currentTimeMillis() : j);
    }
}

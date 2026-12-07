package com.heytap.health.devicepair.manager.params;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.vision.d7b;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0019\u001a\u00020\u0003H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020#HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020#R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010¨\u0006-"}, d2 = {"Lcom/heytap/health/devicepair/manager/params/PairParams;", "Landroid/os/Parcelable;", "id", "", "model", "gmsAssociate", "", "isTransfer", "isSecond", "key", Node.I_TAG, "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getModel", "setModel", "getGmsAssociate", "()Z", "getKey", "setKey", "getR1", "setR1", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class PairParams implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PairParams> CREATOR = new a();

    @NotNull
    private String R1;
    private final boolean gmsAssociate;

    @NotNull
    private String id;
    private final boolean isSecond;
    private final boolean isTransfer;

    @NotNull
    private String key;

    @NotNull
    private String model;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<PairParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PairParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z3 = false;
            boolean z4 = true;
            if (parcel.readInt() != 0) {
                z = false;
                z3 = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = true;
                z4 = z;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            return new PairParams(string, string2, z3, z4, z2, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PairParams[] newArray(int i) {
            return new PairParams[i];
        }
    }

    public PairParams(@NotNull String id, @NotNull String model, boolean z, boolean z2, boolean z3, @NotNull String key, @NotNull String R1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(R1, "R1");
        this.id = id;
        this.model = model;
        this.gmsAssociate = z;
        this.isTransfer = z2;
        this.isSecond = z3;
        this.key = key;
        this.R1 = R1;
    }

    public static /* synthetic */ PairParams copy$default(PairParams pairParams, String str, String str2, boolean z, boolean z2, boolean z3, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pairParams.id;
        }
        if ((i & 2) != 0) {
            str2 = pairParams.model;
        }
        if ((i & 4) != 0) {
            z = pairParams.gmsAssociate;
        }
        if ((i & 8) != 0) {
            z2 = pairParams.isTransfer;
        }
        if ((i & 16) != 0) {
            z3 = pairParams.isSecond;
        }
        if ((i & 32) != 0) {
            str3 = pairParams.key;
        }
        if ((i & 64) != 0) {
            str4 = pairParams.R1;
        }
        String str5 = str3;
        String str6 = str4;
        boolean z4 = z3;
        boolean z5 = z;
        return pairParams.copy(str, str2, z5, z2, z4, str5, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getGmsAssociate() {
        return this.gmsAssociate;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsTransfer() {
        return this.isTransfer;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsSecond() {
        return this.isSecond;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getR1() {
        return this.R1;
    }

    @NotNull
    public final PairParams copy(@NotNull String id, @NotNull String model, boolean gmsAssociate, boolean isTransfer, boolean isSecond, @NotNull String key, @NotNull String R1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(R1, "R1");
        return new PairParams(id, model, gmsAssociate, isTransfer, isSecond, key, R1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairParams)) {
            return false;
        }
        PairParams pairParams = (PairParams) other;
        return Intrinsics.areEqual(this.id, pairParams.id) && Intrinsics.areEqual(this.model, pairParams.model) && this.gmsAssociate == pairParams.gmsAssociate && this.isTransfer == pairParams.isTransfer && this.isSecond == pairParams.isSecond && Intrinsics.areEqual(this.key, pairParams.key) && Intrinsics.areEqual(this.R1, pairParams.R1);
    }

    public final boolean getGmsAssociate() {
        return this.gmsAssociate;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final String getR1() {
        return this.R1;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.model.hashCode()) * 31) + Boolean.hashCode(this.gmsAssociate)) * 31) + Boolean.hashCode(this.isTransfer)) * 31) + Boolean.hashCode(this.isSecond)) * 31) + this.key.hashCode()) * 31) + this.R1.hashCode();
    }

    public final boolean isSecond() {
        return this.isSecond;
    }

    public final boolean isTransfer() {
        return this.isTransfer;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public final void setModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.model = str;
    }

    public final void setR1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.R1 = str;
    }

    @NotNull
    public String toString() {
        return "PairParams(id='" + d7b.a(this.id) + "', model='" + this.model + "', gmsAssociate=" + this.gmsAssociate + ", isTransfer=" + this.isTransfer + ", isSecond='" + this.isSecond + "', key='" + this.key + "', R1='" + this.R1 + "')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.model);
        dest.writeInt(this.gmsAssociate ? 1 : 0);
        dest.writeInt(this.isTransfer ? 1 : 0);
        dest.writeInt(this.isSecond ? 1 : 0);
        dest.writeString(this.key);
        dest.writeString(this.R1);
    }
}

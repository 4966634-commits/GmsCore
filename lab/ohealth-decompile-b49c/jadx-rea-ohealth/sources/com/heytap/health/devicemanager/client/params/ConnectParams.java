package com.heytap.health.devicemanager.client.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.tq5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/devicemanager/client/params/ConnectParams;", "Lcom/heytap/health/devicemanager/client/params/DMParams;", "Landroid/os/Parcelable;", "_id", "", "_reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ConnectParams extends DMParams implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ConnectParams> CREATOR = new a();

    @Nullable
    private final String _id;

    @NotNull
    private final String _reason;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<ConnectParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConnectParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ConnectParams(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ConnectParams[] newArray(int i) {
            return new ConnectParams[i];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectParams(@Nullable String str, @NotNull String _reason) {
        super(str == null ? "" : str, _reason, tq5.a.c.getValue(), null, null, 24, null);
        Intrinsics.checkNotNullParameter(_reason, "_reason");
        this._id = str;
        this._reason = _reason;
    }

    @Override // com.heytap.health.devicemanager.client.params.DMParams, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.heytap.health.devicemanager.client.params.DMParams, android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this._id);
        dest.writeString(this._reason);
    }
}

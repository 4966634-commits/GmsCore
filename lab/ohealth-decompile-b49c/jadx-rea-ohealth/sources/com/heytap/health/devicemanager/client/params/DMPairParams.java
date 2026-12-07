package com.heytap.health.devicemanager.client.params;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BM\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0011\u001a\u00020\bJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/devicemanager/client/params/DMPairParams;", "Lcom/heytap/health/devicemanager/client/params/DMParams;", "Landroid/os/Parcelable;", "_id", "", "model", "_reason", "_role", "", "deviceSecret", "_key", "_R1", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", "getDeviceSecret", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DMPairParams extends DMParams implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DMPairParams> CREATOR = new a();

    @NotNull
    private final String _R1;

    @Nullable
    private final String _id;

    @NotNull
    private final String _key;

    @NotNull
    private final String _reason;
    private final int _role;

    @NotNull
    private final String deviceSecret;

    @Nullable
    private final String model;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<DMPairParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DMPairParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DMPairParams(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DMPairParams[] newArray(int i) {
            return new DMPairParams[i];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DMPairParams(@Nullable String str, @Nullable String str2, @NotNull String _reason) {
        this(str, str2, _reason, 0, null, null, null, 120, null);
        Intrinsics.checkNotNullParameter(_reason, "_reason");
    }

    @Override // com.heytap.health.devicemanager.client.params.DMParams, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    public final String getDeviceSecret() {
        return this.deviceSecret;
    }

    @Nullable
    public final String getModel() {
        return this.model;
    }

    @Override // com.heytap.health.devicemanager.client.params.DMParams, android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this._id);
        dest.writeString(this.model);
        dest.writeString(this._reason);
        dest.writeInt(this._role);
        dest.writeString(this.deviceSecret);
        dest.writeString(this._key);
        dest.writeString(this._R1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DMPairParams(@Nullable String str, @Nullable String str2, @NotNull String _reason, int i) {
        this(str, str2, _reason, i, null, null, null, 112, null);
        Intrinsics.checkNotNullParameter(_reason, "_reason");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DMPairParams(@Nullable String str, @Nullable String str2, @NotNull String _reason, int i, @NotNull String deviceSecret) {
        this(str, str2, _reason, i, deviceSecret, null, null, 96, null);
        Intrinsics.checkNotNullParameter(_reason, "_reason");
        Intrinsics.checkNotNullParameter(deviceSecret, "deviceSecret");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DMPairParams(@Nullable String str, @Nullable String str2, @NotNull String _reason, int i, @NotNull String deviceSecret, @NotNull String _key) {
        this(str, str2, _reason, i, deviceSecret, _key, null, 64, null);
        Intrinsics.checkNotNullParameter(_reason, "_reason");
        Intrinsics.checkNotNullParameter(deviceSecret, "deviceSecret");
        Intrinsics.checkNotNullParameter(_key, "_key");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ DMPairParams(java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
        /*
            r8 = this;
            r0 = r16 & 8
            if (r0 == 0) goto L5
            r12 = 0
        L5:
            r4 = r12
            r12 = r16 & 16
            java.lang.String r0 = ""
            if (r12 == 0) goto Le
            r5 = r0
            goto Lf
        Le:
            r5 = r13
        Lf:
            r12 = r16 & 32
            if (r12 == 0) goto L15
            r6 = r0
            goto L16
        L15:
            r6 = r14
        L16:
            r12 = r16 & 64
            if (r12 == 0) goto L20
            r7 = r0
            r1 = r9
            r2 = r10
            r3 = r11
            r0 = r8
            goto L25
        L20:
            r7 = r15
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
        L25:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.devicemanager.client.params.DMPairParams.<init>(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DMPairParams(@Nullable String str, @Nullable String str2, @NotNull String _reason, int i, @NotNull String deviceSecret, @NotNull String _key, @NotNull String _R1) {
        super(str == null ? "" : str, _reason, i, _key, _R1);
        Intrinsics.checkNotNullParameter(_reason, "_reason");
        Intrinsics.checkNotNullParameter(deviceSecret, "deviceSecret");
        Intrinsics.checkNotNullParameter(_key, "_key");
        Intrinsics.checkNotNullParameter(_R1, "_R1");
        this._id = str;
        this.model = str2;
        this._reason = _reason;
        this._role = i;
        this.deviceSecret = deviceSecret;
        this._key = _key;
        this._R1 = _R1;
    }
}

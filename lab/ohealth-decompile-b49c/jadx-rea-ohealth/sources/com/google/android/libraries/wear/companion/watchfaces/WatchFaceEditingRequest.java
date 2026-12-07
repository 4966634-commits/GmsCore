package com.google.android.libraries.wear.companion.watchfaces;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/WatchFaceEditingRequest;", "", "favoriteId", "", "sessionTransferAction", "Lcom/google/android/libraries/wear/companion/watchfaces/TransferAction;", "sessionToken", "", "<init>", "(ILcom/google/android/libraries/wear/companion/watchfaces/TransferAction;Ljava/lang/String;)V", "getFavoriteId", "()I", "getSessionTransferAction", "()Lcom/google/android/libraries/wear/companion/watchfaces/TransferAction;", "getSessionToken", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "java.com.google.android.libraries.wear.companion.watchfaces_watchfaces"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class WatchFaceEditingRequest {

    /* renamed from: zza, reason: from toString */
    private final int favoriteId;

    /* renamed from: zzb, reason: from toString */
    private final TransferAction sessionTransferAction;

    /* renamed from: zzc, reason: from toString */
    private final String sessionToken;

    public WatchFaceEditingRequest(int i, TransferAction sessionTransferAction, String sessionToken) {
        Intrinsics.checkNotNullParameter(sessionTransferAction, "sessionTransferAction");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        this.favoriteId = i;
        this.sessionTransferAction = sessionTransferAction;
        this.sessionToken = sessionToken;
    }

    public static /* synthetic */ WatchFaceEditingRequest copy$default(WatchFaceEditingRequest watchFaceEditingRequest, int i, TransferAction transferAction, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = watchFaceEditingRequest.favoriteId;
        }
        if ((i2 & 2) != 0) {
            transferAction = watchFaceEditingRequest.sessionTransferAction;
        }
        if ((i2 & 4) != 0) {
            str = watchFaceEditingRequest.sessionToken;
        }
        return watchFaceEditingRequest.copy(i, transferAction, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getFavoriteId() {
        return this.favoriteId;
    }

    /* renamed from: component2, reason: from getter */
    public final TransferAction getSessionTransferAction() {
        return this.sessionTransferAction;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final WatchFaceEditingRequest copy(int favoriteId, TransferAction sessionTransferAction, String sessionToken) {
        Intrinsics.checkNotNullParameter(sessionTransferAction, "sessionTransferAction");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        return new WatchFaceEditingRequest(favoriteId, sessionTransferAction, sessionToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFaceEditingRequest)) {
            return false;
        }
        WatchFaceEditingRequest watchFaceEditingRequest = (WatchFaceEditingRequest) other;
        return this.favoriteId == watchFaceEditingRequest.favoriteId && this.sessionTransferAction == watchFaceEditingRequest.sessionTransferAction && Intrinsics.areEqual(this.sessionToken, watchFaceEditingRequest.sessionToken);
    }

    public final int getFavoriteId() {
        return this.favoriteId;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final TransferAction getSessionTransferAction() {
        return this.sessionTransferAction;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.favoriteId) * 31) + this.sessionTransferAction.hashCode()) * 31) + this.sessionToken.hashCode();
    }

    public String toString() {
        int i = this.favoriteId;
        int length = String.valueOf(i).length();
        TransferAction transferAction = this.sessionTransferAction;
        int length2 = String.valueOf(transferAction).length();
        String str = this.sessionToken;
        StringBuilder sb = new StringBuilder(length + 59 + length2 + 15 + String.valueOf(str).length() + 1);
        sb.append("WatchFaceEditingRequest(favoriteId=");
        sb.append(i);
        sb.append(", sessionTransferAction=");
        sb.append(transferAction);
        sb.append(", sessionToken=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}

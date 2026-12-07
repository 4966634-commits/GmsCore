package com.heytap.databaseengineservice.sync.responsebean.account;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/account/DeleteUserDataBySceneReq;", "", "sceneType", "", "<init>", "(I)V", "getSceneType", "()I", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class DeleteUserDataBySceneReq {
    private final int sceneType;

    public DeleteUserDataBySceneReq(int i) {
        this.sceneType = i;
    }

    public static /* synthetic */ DeleteUserDataBySceneReq copy$default(DeleteUserDataBySceneReq deleteUserDataBySceneReq, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = deleteUserDataBySceneReq.sceneType;
        }
        return deleteUserDataBySceneReq.copy(i);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSceneType() {
        return this.sceneType;
    }

    @NotNull
    public final DeleteUserDataBySceneReq copy(int sceneType) {
        return new DeleteUserDataBySceneReq(sceneType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeleteUserDataBySceneReq) && this.sceneType == ((DeleteUserDataBySceneReq) other).sceneType;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public int hashCode() {
        return Integer.hashCode(this.sceneType);
    }

    @NotNull
    public String toString() {
        return "DeleteUserDataBySceneReq(sceneType=" + this.sceneType + ")";
    }
}

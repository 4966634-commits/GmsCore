package com.heytap.health.connect.rawapi;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.adaptersdk.IResult;
import com.oplus.wearable.linkservice.sdk.IWearableCallback;
import com.oplus.wearable.linkservice.sdk.OnResultCallback;
import com.oplus.wearable.linkservice.sdk.common.IRemoveBoundCallback;
import com.oplus.wearable.linkservice.sdk.common.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/connect/rawapi/IResult;", "Lcom/oplus/wearable/linkservice/sdk/common/IRemoveBoundCallback;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/connect/rawapi/IResult;)Lcom/oplus/wearable/linkservice/sdk/common/IRemoveBoundCallback;", "Lcom/oplus/wearable/linkservice/sdk/OnResultCallback;", "d", "(Lcom/heytap/health/connect/rawapi/IResult;)Lcom/oplus/wearable/linkservice/sdk/OnResultCallback;", "Lcom/oplus/wearable/linkservice/sdk/IWearableCallback;", "b", "(Lcom/heytap/health/connect/rawapi/IResult;)Lcom/oplus/wearable/linkservice/sdk/IWearableCallback;", "Lcom/heytap/health/adaptersdk/IResult;", "c", "(Lcom/heytap/health/connect/rawapi/IResult;)Lcom/heytap/health/adaptersdk/IResult;", "lib_heytapconnect_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExtsKt {
    @Nullable
    public static final IRemoveBoundCallback a(@Nullable final IResult iResult) {
        if (iResult == null) {
            return null;
        }
        return new IRemoveBoundCallback.Stub() { // from class: com.heytap.health.connect.rawapi.ExtsKt$toIRemoveBoundCallback$1
            @Override // com.oplus.wearable.linkservice.sdk.common.IRemoveBoundCallback
            public void onDeviceRemovalFailed(String nodeId, int error) throws RemoteException {
                Bundle bundle = new Bundle();
                bundle.putString("nodeId", nodeId);
                iResult.onResult(false, "remove failed " + error, bundle);
            }

            @Override // com.oplus.wearable.linkservice.sdk.common.IRemoveBoundCallback
            public void onDeviceRemovalSucceeded(String nodeId) throws RemoteException {
                Bundle bundle = new Bundle();
                bundle.putString("nodeId", nodeId);
                iResult.onResult(true, "remove success", bundle);
            }
        };
    }

    @Nullable
    public static final IWearableCallback b(@Nullable final IResult iResult) {
        if (iResult == null) {
            return null;
        }
        return new IWearableCallback.Stub() { // from class: com.heytap.health.connect.rawapi.ExtsKt$toIWearableCallback$1
            @Override // com.oplus.wearable.linkservice.sdk.IWearableCallback
            public void onResult(Status status) throws RemoteException {
                iResult.onResult(Intrinsics.areEqual(status, Status.SUCCESS), status != null ? status.getMsg() : null, null);
            }
        };
    }

    @Nullable
    public static final com.heytap.health.adaptersdk.IResult c(@Nullable final IResult iResult) {
        if (iResult == null) {
            return null;
        }
        return new IResult.Stub() { // from class: com.heytap.health.connect.rawapi.ExtsKt$toOafIResult$1
            @Override // com.heytap.health.adaptersdk.IResult
            public void onResult(boolean success, int errorCode, String msg) throws RemoteException {
                iResult.onResult(success, msg, null);
            }
        };
    }

    @Nullable
    public static final OnResultCallback d(@Nullable final IResult iResult) {
        if (iResult == null) {
            return null;
        }
        return new OnResultCallback.Stub() { // from class: com.heytap.health.connect.rawapi.ExtsKt$toOnResultCallback$1
            @Override // com.oplus.wearable.linkservice.sdk.OnResultCallback
            public void onFailure(String message) throws RemoteException {
                iResult.onResult(false, message, null);
            }

            @Override // com.oplus.wearable.linkservice.sdk.OnResultCallback
            public void onSuccess(Bundle bundle) throws RemoteException {
                iResult.onResult(true, "success", bundle);
            }
        };
    }
}

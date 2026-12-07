package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public abstract class a<R extends p2h, A extends a.b> extends BasePendingResult<R> implements ea1<R> {

    @Nullable
    private final com.google.android.gms.common.api.a<?> api;
    private final a.c<A> clientKey;

    @Deprecated
    public a(@NonNull a.c<A> cVar, @NonNull com.google.android.gms.common.api.c cVar2) {
        super((com.google.android.gms.common.api.c) ise.m(cVar2, "GoogleApiClient must not be null"));
        this.clientKey = (a.c) ise.l(cVar);
        this.api = null;
    }

    private void setFailedResult(@NonNull RemoteException remoteException) {
        setFailedResult(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    public abstract void doExecute(@NonNull A a) throws RemoteException;

    @Nullable
    public final com.google.android.gms.common.api.a<?> getApi() {
        return this.api;
    }

    @NonNull
    public final a.c<A> getClientKey() {
        return this.clientKey;
    }

    public void onSetFailedResult(@NonNull R r) {
    }

    public final void run(@NonNull A a) throws DeadObjectException {
        try {
            doExecute(a);
        } catch (DeadObjectException e) {
            setFailedResult(e);
            throw e;
        } catch (RemoteException e2) {
            setFailedResult(e2);
        }
    }

    @Override // com.oplus.aiunit.vision.ea1
    public /* bridge */ /* synthetic */ void setResult(@NonNull Object obj) {
        super.setResult((a<R, A>) obj);
    }

    public a(@NonNull com.google.android.gms.common.api.a<?> aVar, @NonNull com.google.android.gms.common.api.c cVar) {
        super((com.google.android.gms.common.api.c) ise.m(cVar, "GoogleApiClient must not be null"));
        ise.m(aVar, "Api must not be null");
        this.clientKey = aVar.b();
        this.api = aVar;
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final void setFailedResult(@NonNull Status status) {
        ise.b(!status.isSuccess(), "Failed result must not be success");
        R rCreateFailedResult = createFailedResult(status);
        setResult((a<R, A>) rCreateFailedResult);
        onSetFailedResult(rCreateFailedResult);
    }

    @VisibleForTesting
    public a(@NonNull BasePendingResult.a<R> aVar) {
        super(aVar);
        this.clientKey = new a.c<>();
        this.api = null;
    }
}

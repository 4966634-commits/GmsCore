package androidx.health.platform.client.impl.ipc;

import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import com.google.common.util.concurrent.i;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes5.dex */
public interface ServiceOperation<R> {
    void execute(IBinder iBinder, i<R> iVar) throws RemoteException;
}

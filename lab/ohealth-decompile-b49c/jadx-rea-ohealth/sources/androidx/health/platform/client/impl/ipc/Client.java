package androidx.health.platform.client.impl.ipc;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.health.platform.client.impl.ipc.Client;
import androidx.health.platform.client.impl.ipc.internal.BaseQueueOperation;
import androidx.health.platform.client.impl.ipc.internal.ConnectionConfiguration;
import androidx.health.platform.client.impl.ipc.internal.ConnectionManager;
import androidx.health.platform.client.impl.ipc.internal.ExecutionTracker;
import androidx.health.platform.client.impl.ipc.internal.ListenerKey;
import androidx.health.platform.client.impl.ipc.internal.QueueOperation;
import com.google.common.util.concurrent.f;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import com.oplus.aiunit.vision.ba8;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.f98;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes5.dex */
public abstract class Client<S extends IInterface> {
    private static final int UNKNOWN_VERSION = -1;
    protected final ConnectionConfiguration mConnectionConfiguration;
    protected final ConnectionManager mConnectionManager;
    protected volatile int mCurrentVersion = -1;
    private final RemoteOperation<S, Integer> mRemoteVersionGetter;
    private final ServiceGetter<S> mServiceGetter;

    public interface ServiceGetter<S> {
        S getService(IBinder iBinder);
    }

    public Client(@NonNull ClientConfiguration clientConfiguration, @NonNull ConnectionManager connectionManager, @NonNull final ServiceGetter<S> serviceGetter, @NonNull final RemoteOperation<S, Integer> remoteOperation) {
        this.mConnectionConfiguration = new ConnectionConfiguration(clientConfiguration.getServicePackageName(), clientConfiguration.getApiClientName(), clientConfiguration.getBindAction(), new QueueOperation() { // from class: androidx.health.platform.client.impl.ipc.Client.1
            @Override // androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public void execute(IBinder iBinder) throws RemoteException {
                Client.this.mCurrentVersion = ((Integer) remoteOperation.execute((IInterface) serviceGetter.getService(iBinder))).intValue();
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public ConnectionConfiguration getConnectionConfiguration() {
                return Client.this.mConnectionConfiguration;
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public void setException(Throwable th) {
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public QueueOperation trackExecution(ExecutionTracker executionTracker) {
                return this;
            }
        });
        this.mConnectionManager = connectionManager;
        this.mServiceGetter = serviceGetter;
        this.mRemoteVersionGetter = remoteOperation;
    }

    public static /* synthetic */ Integer c(Client client, Integer num) {
        client.getClass();
        client.mCurrentVersion = num.intValue();
        return Integer.valueOf(client.mCurrentVersion);
    }

    public <R> QueueOperation createQueueOperation(final RemoteFutureOperation<S, R> remoteFutureOperation, final i<R> iVar) {
        return new BaseQueueOperation(this.mConnectionConfiguration) { // from class: androidx.health.platform.client.impl.ipc.Client.3
            @Override // androidx.health.platform.client.impl.ipc.internal.BaseQueueOperation, androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public void execute(@NonNull IBinder iBinder) throws RemoteException {
                remoteFutureOperation.execute(Client.this.getService(iBinder), iVar);
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.BaseQueueOperation, androidx.health.platform.client.impl.ipc.internal.QueueOperation
            public void setException(@NonNull Throwable th) {
                iVar.setException(th);
            }

            @Override // androidx.health.platform.client.impl.ipc.internal.BaseQueueOperation, androidx.health.platform.client.impl.ipc.internal.QueueOperation
            @NonNull
            public QueueOperation trackExecution(@NonNull ExecutionTracker executionTracker) {
                executionTracker.track(iVar);
                return this;
            }
        };
    }

    @NonNull
    public <R> dwa<R> execute(@NonNull final RemoteOperation<S, R> remoteOperation) {
        return execute(new RemoteFutureOperation() { // from class: com.oplus.aiunit.vision.b93
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, com.google.common.util.concurrent.i iVar) {
                iVar.set(remoteOperation.execute((IInterface) obj));
            }
        });
    }

    @NonNull
    public <R> dwa<R> executeWithVersionCheck(final int i, @NonNull final RemoteFutureOperation<S, R> remoteFutureOperation) {
        final i iVarA = i.a();
        f.a(getCurrentRemoteVersion(false), new ba8<Integer>() { // from class: androidx.health.platform.client.impl.ipc.Client.2
            @Override // com.oplus.aiunit.vision.ba8
            public void onFailure(@NonNull Throwable th) {
                iVarA.setException(th);
            }

            @Override // com.oplus.aiunit.vision.ba8
            public void onSuccess(Integer num) {
                if (num.intValue() >= i) {
                    Client client = Client.this;
                    client.mConnectionManager.scheduleForExecution(client.createQueueOperation(remoteFutureOperation, iVarA));
                } else {
                    Client client2 = Client.this;
                    client2.mConnectionManager.scheduleForExecution(new BaseQueueOperation(client2.mConnectionConfiguration));
                    iVarA.setException(Client.this.getApiVersionCheckFailureException(num.intValue(), i));
                }
            }
        }, h.a());
        return iVarA;
    }

    @NonNull
    public Exception getApiVersionCheckFailureException(int i, int i2) {
        return new ApiVersionException(i, i2);
    }

    public ConnectionConfiguration getConnectionConfiguration() {
        return this.mConnectionConfiguration;
    }

    public ConnectionManager getConnectionManager() {
        return this.mConnectionManager;
    }

    @NonNull
    public dwa<Integer> getCurrentRemoteVersion(boolean z) {
        return (this.mCurrentVersion == -1 || z) ? f.g(execute(this.mRemoteVersionGetter), new f98() { // from class: com.oplus.aiunit.vision.a93
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return Client.c(this.i, (Integer) obj);
            }
        }, h.a()) : f.d(Integer.valueOf(this.mCurrentVersion));
    }

    public S getService(@NonNull IBinder iBinder) {
        return this.mServiceGetter.getService(iBinder);
    }

    @NonNull
    public <R> dwa<R> registerListener(@NonNull ListenerKey listenerKey, @NonNull final RemoteOperation<S, R> remoteOperation) {
        return registerListener(listenerKey, new RemoteFutureOperation() { // from class: com.oplus.aiunit.vision.z83
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, com.google.common.util.concurrent.i iVar) {
                iVar.set(remoteOperation.execute((IInterface) obj));
            }
        });
    }

    @NonNull
    public <R> dwa<R> unregisterListener(@NonNull ListenerKey listenerKey, @NonNull final RemoteOperation<S, R> remoteOperation) {
        return unregisterListener(listenerKey, new RemoteFutureOperation() { // from class: com.oplus.aiunit.vision.c93
            @Override // androidx.health.platform.client.impl.ipc.RemoteFutureOperation
            public final void execute(Object obj, com.google.common.util.concurrent.i iVar) {
                iVar.set(remoteOperation.execute((IInterface) obj));
            }
        });
    }

    @NonNull
    public <R> dwa<R> execute(@NonNull RemoteFutureOperation<S, R> remoteFutureOperation) {
        i<R> iVarA = i.a();
        this.mConnectionManager.scheduleForExecution(createQueueOperation(remoteFutureOperation, iVarA));
        return iVarA;
    }

    @NonNull
    public <R> dwa<R> registerListener(@NonNull ListenerKey listenerKey, @NonNull RemoteFutureOperation<S, R> remoteFutureOperation) {
        i<R> iVarA = i.a();
        this.mConnectionManager.registerListener(listenerKey, createQueueOperation(remoteFutureOperation, iVarA));
        return iVarA;
    }

    @NonNull
    public <R> dwa<R> unregisterListener(@NonNull ListenerKey listenerKey, @NonNull RemoteFutureOperation<S, R> remoteFutureOperation) {
        i<R> iVarA = i.a();
        this.mConnectionManager.unregisterListener(listenerKey, createQueueOperation(remoteFutureOperation, iVarA));
        return iVarA;
    }
}

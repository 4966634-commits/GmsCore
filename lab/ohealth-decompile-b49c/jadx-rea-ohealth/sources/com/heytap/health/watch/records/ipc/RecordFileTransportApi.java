package com.heytap.health.watch.records.ipc;

import android.content.Context;
import android.os.RemoteException;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.watch.records.IRecordFileSync;
import com.heytap.health.watch.records.IRecordFileSyncListener;
import com.heytap.health.watch.records.ipc.RecordFileTransportApi;
import com.heytap.health.watch.records.manager.RecordFileSyncManager;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.vo9;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\tR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watch/records/ipc/RecordFileTransportApi;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/health/watch/records/IRecordFileSync;", "<init>", "()V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", "f", "()Lcom/heytap/health/watch/records/IRecordFileSync;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/records/IRecordFileSync$Stub;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "e", "()Lcom/heytap/health/watch/records/IRecordFileSync$Stub;", "mBinder", "j", "Companion", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RecordFileTransportApi implements vo9<IRecordFileSync> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBinder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ikg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecordFileTransportApi.g();
        }
    });

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ7\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0019\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00142\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00060\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001c\u001a\u00020\u00062\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00060\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\"\u0010\u0003J\u001f\u0010%\u001a\u00020\u00062\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010#H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010(¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/records/ipc/RecordFileTransportApi$Companion;", "", "<init>", "()V", "Lcom/heytap/health/watch/records/IRecordFileSyncListener;", "listener", "", "b", "(Lcom/heytap/health/watch/records/IRecordFileSyncListener;)V", "g", "", "fileName", "", "fileId", "timestamp", "", Constant.FILE_SIZE, "fileMd5", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;JJILjava/lang/String;)V", "", "fileIds", "Lkotlin/Function1;", "", "callback", "e", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "", "f", "(Lkotlin/jvm/functions/Function1;)V", "nodeId", "taskId", "d", "(Ljava/lang/String;Ljava/lang/String;J)V", "c", "Lkotlin/Function0;", "block", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "TAG", "Ljava/lang/String;", "API_PROVIDER_RECORD_TRANSPORT", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void b(@NotNull IRecordFileSyncListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            a4h.d("RecordFileTransportApi", "addSyncListener  " + listener);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RecordFileTransportApi$Companion$addSyncListener$1(listener, null), 3, null);
        }

        @JvmStatic
        public final void c() {
            a4h.d("RecordFileTransportApi", "cancelAllTask");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RecordFileTransportApi$Companion$cancelAllTask$1(null), 3, null);
        }

        @JvmStatic
        public final void d(@NotNull String nodeId, @Nullable String taskId, long fileId) {
            Intrinsics.checkNotNullParameter(nodeId, "nodeId");
            a4h.d("RecordFileTransportApi", "cancelTaskAndContinueNext taskId " + taskId + " fileId " + fileId);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RecordFileTransportApi$Companion$cancelTaskAndContinueNext$1(nodeId, taskId, fileId, null), 3, null);
        }

        @JvmStatic
        public final void e(@NotNull List<Long> fileIds, @NotNull Function1<? super boolean[], Unit> callback) {
            Intrinsics.checkNotNullParameter(fileIds, "fileIds");
            Intrinsics.checkNotNullParameter(callback, "callback");
            a4h.d("RecordFileTransportApi", "isPendingTask fileIds " + fileIds);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RecordFileTransportApi$Companion$isPendingTask$1(callback, fileIds, null), 3, null);
        }

        @JvmStatic
        public final void f(@NotNull Function1<? super Boolean, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RecordFileTransportApi$Companion$isTaskIdle$1(callback, null), 3, null);
        }

        @JvmStatic
        public final void g(@NotNull IRecordFileSyncListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            a4h.d("RecordFileTransportApi", "removeSyncListener " + listener);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RecordFileTransportApi$Companion$removeSyncListener$1(listener, null), 3, null);
        }

        @JvmStatic
        public final void h(@NotNull String fileName, long fileId, long timestamp, int fileSize, @NotNull String fileMd5) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(fileMd5, "fileMd5");
            a4h.d("RecordFileTransportApi", "requestRecordFileInfo fileName " + fileName + " fileId " + fileId);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RecordFileTransportApi$Companion$requestRecordFileInfo$1(fileName, fileId, timestamp, fileSize, fileMd5, null), 3, null);
        }

        public final void i(Function0<? extends Object> block) {
            try {
                block.invoke();
            } catch (RemoteException e) {
                a4h.b("RecordFileTransportApi", "tryRemoteException " + e.getMessage());
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.heytap.health.watch.records.ipc.RecordFileTransportApi$mBinder$2$1] */
    public static final RecordFileTransportApi$mBinder$2$1 g() {
        return new IRecordFileSync.Stub() { // from class: com.heytap.health.watch.records.ipc.RecordFileTransportApi$mBinder$2$1
            @Override // com.heytap.health.watch.records.IRecordFileSync
            public void addSyncListener(IRecordFileSyncListener listener) {
                if (listener != null) {
                    RecordFileSyncManager.i.p(listener);
                }
            }

            @Override // com.heytap.health.watch.records.IRecordFileSync
            public void cancelAllTask() {
                RecordFileSyncManager.i.r();
            }

            @Override // com.heytap.health.watch.records.IRecordFileSync
            public void cancelTaskAndContinueNext(String nodeId, String taskId, long fileId, boolean isNext) {
                RecordFileSyncManager.i.s(nodeId, taskId, fileId, isNext);
            }

            @Override // com.heytap.health.watch.records.IRecordFileSync
            public boolean[] isPendingInTask(long[] fileIds) {
                List<Boolean> listX;
                if (fileIds == null || (listX = RecordFileSyncManager.i.x(ArraysKt.toList(fileIds))) == null) {
                    return null;
                }
                return CollectionsKt.toBooleanArray(listX);
            }

            @Override // com.heytap.health.watch.records.IRecordFileSync
            public boolean isTaskIdle() {
                return RecordFileSyncManager.i.z();
            }

            @Override // com.heytap.health.watch.records.IRecordFileSync
            public void removeSyncListener(IRecordFileSyncListener listener) {
                if (listener != null) {
                    RecordFileSyncManager.i.I(listener);
                }
            }

            @Override // com.heytap.health.watch.records.IRecordFileSync
            public void requestRecordFileInfo(String fileName, long fileId, long timestamp, int fileSize, String fileMd5) {
                Intrinsics.checkNotNullParameter(fileMd5, "fileMd5");
                RecordFileSyncManager recordFileSyncManager = RecordFileSyncManager.i;
                RecordFileDbBean.Companion companion = RecordFileDbBean.INSTANCE;
                Intrinsics.checkNotNull(fileName);
                recordFileSyncManager.m(companion.b(fileName, fileId, fileSize, timestamp, fileMd5), false);
            }
        };
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a4h.d("RecordFileTransportApi", "onDestroy");
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a4h.d("RecordFileTransportApi", "onCreate");
    }

    public final IRecordFileSync.Stub e() {
        return (IRecordFileSync.Stub) this.mBinder.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public IRecordFileSync c() {
        return e();
    }
}

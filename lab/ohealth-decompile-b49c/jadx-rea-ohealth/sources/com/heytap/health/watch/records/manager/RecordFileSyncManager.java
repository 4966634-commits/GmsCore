package com.heytap.health.watch.records.manager;

import android.net.Uri;
import android.os.RemoteCallbackList;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.records.IRecordFileSyncListener;
import com.heytap.health.watch.records.bean.TaskStatus;
import com.heytap.health.watch.records.db.a;
import com.heytap.health.watch.records.manager.RecordFileSyncManager;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordResponse;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.a6c;
import com.oplus.aiunit.vision.cvg;
import com.oplus.aiunit.vision.emg;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.un4;
import com.oplus.aiunit.vision.xpl;
import com.oplus.aiunit.vision.yn7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0018¢\u0006\u0004\b#\u0010\"J3\u0010&\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010$\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010%\u001a\u00020\b¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u0003J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\u0003J%\u0010+\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u000bJ\u0017\u0010/\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b1\u00102J!\u00105\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u00182\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b7\u0010\"J\u001b\u00108\u001a\u0004\u0018\u0001032\b\u0010$\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u0010=J7\u0010A\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010?\u001a\u0002032\u0006\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010BJ/\u0010D\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00182\u0006\u0010C\u001a\u00020\u00062\u0006\u0010?\u001a\u0002032\u0006\u0010>\u001a\u00020\u0018H\u0002¢\u0006\u0004\bD\u0010ER&\u0010K\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020H0G0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR \u0010O\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR&\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u0002030G0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010JR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00130R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010S¨\u0006U"}, d2 = {"Lcom/heytap/health/watch/records/manager/RecordFileSyncManager;", "Lcom/oplus/aiunit/vision/un4$a;", "<init>", "()V", "", "D", "Lcom/oplus/aiunit/vision/gjg;", "newRequestRecord", "", "isAddPendingTask", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/gjg;Z)V", "", "", "fileId", "x", "(Ljava/util/List;)Ljava/util/List;", "z", "()Z", "Lcom/heytap/health/watch/records/IRecordFileSyncListener;", "listener", TtmlNode.TAG_P, "(Lcom/heytap/health/watch/records/IRecordFileSyncListener;)V", "I", "", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "c", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "nodeId", "B", "(Ljava/lang/String;)V", "M", "taskId", "isContinueNext", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Ljava/lang/String;JZ)V", "r", "t", "fileName", "u", "(Ljava/lang/String;Ljava/lang/String;J)V", "nextTaskRecord", "o", "y", "(J)Z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(JLcom/oplus/aiunit/vision/yn7;)V", "Landroid/net/Uri;", "receiveUri", "q", "(Ljava/lang/String;Landroid/net/Uri;)V", "J", "v", "(Ljava/lang/String;)Landroid/net/Uri;", "N", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/gjg;)V", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;J)V", "uniqueFlag", "fileUri", "isSuccess", "C", "(Ljava/lang/String;JLcom/oplus/aiunit/vision/yn7;Landroid/net/Uri;Z)V", "taskInfo", "w", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/gjg;Landroid/net/Uri;Ljava/lang/String;)V", "Ljava/util/LinkedList;", "Lkotlin/Pair;", "Lcom/heytap/health/watch/records/bean/TaskStatus;", "j", "Ljava/util/LinkedList;", "mPendingTask", "", "k", "Ljava/util/Map;", "mPendingTaskRecord", CmcdData.STREAM_TYPE_LIVE, "mTransmittingTask", "Landroid/os/RemoteCallbackList;", "Landroid/os/RemoteCallbackList;", "mOnStatusListeners", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordFileSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordFileSyncManager.kt\ncom/heytap/health/watch/records/manager/RecordFileSyncManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,323:1\n1563#2:324\n1634#2,3:325\n1869#2,2:329\n1#3:328\n*S KotlinDebug\n*F\n+ 1 RecordFileSyncManager.kt\ncom/heytap/health/watch/records/manager/RecordFileSyncManager\n*L\n82#1:324\n82#1:325,3\n250#1:329,2\n*E\n"})
/* loaded from: classes2.dex */
public final class RecordFileSyncManager implements un4.a {

    @NotNull
    public static final RecordFileSyncManager i = new RecordFileSyncManager();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final LinkedList<Pair<RecordFileDbBean, TaskStatus>> mPendingTask = new LinkedList<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Map<Long, RecordFileDbBean> mPendingTaskRecord = new LinkedHashMap();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final LinkedList<Pair<String, Uri>> mTransmittingTask = new LinkedList<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final RemoteCallbackList<IRecordFileSyncListener> mOnStatusListeners = new RemoteCallbackList<>();

    public static /* synthetic */ void F(RecordFileSyncManager recordFileSyncManager, String str, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        recordFileSyncManager.E(str, j);
    }

    public static final boolean G(long j, Pair pair) {
        return ((RecordFileDbBean) pair.getFirst()).getFileId() == j;
    }

    public static final boolean H(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean K(String str, Pair pair) {
        return Intrinsics.areEqual(pair.getFirst(), str);
    }

    public static final boolean L(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final Unit O(SoundRecord$RecordResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.getCode();
        return Unit.INSTANCE;
    }

    public static final Unit P(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        a4h.e("RecordFileSyncManager", "startNextTask e " + e);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void n(RecordFileSyncManager recordFileSyncManager, RecordFileDbBean recordFileDbBean, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        recordFileSyncManager.m(recordFileDbBean, z);
    }

    public final void A(long fileId, yn7 fileTaskInfo) {
        a4h.a("RecordFileSyncManager", "notifyListeners fileId " + fileId + " fileTaskInfo " + fileTaskInfo);
        cvg.a.i(mOnStatusListeners, fileId, fileTaskInfo);
    }

    public final void B(@NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        cvg.a.g(mOnStatusListeners, nodeId);
    }

    public final void C(String uniqueFlag, long fileId, yn7 fileTaskInfo, Uri fileUri, boolean isSuccess) {
        RecordFileDbBean recordFileDbBean = mPendingTaskRecord.get(Long.valueOf(fileId));
        if (recordFileDbBean == null) {
            a4h.e("RecordFileSyncManager", "addRecordToDb not found " + fileTaskInfo.b() + " in tasks.");
            return;
        }
        if (isSuccess) {
            RecordFileSyncManager recordFileSyncManager = i;
            String strB = fileTaskInfo.b();
            Intrinsics.checkNotNullExpressionValue(strB, "getFileName(...)");
            recordFileSyncManager.w(strB, recordFileDbBean, fileUri, uniqueFlag);
        }
        RecordFileSyncManager recordFileSyncManager2 = i;
        String strB2 = fileTaskInfo.b();
        Intrinsics.checkNotNullExpressionValue(strB2, "getFileName(...)");
        recordFileSyncManager2.E(strB2, recordFileDbBean.getFileId());
    }

    public final void D() {
        lo4.devicePrimary.fileApi.l("^RF://RECORD_FILE/data\\?fileId=\\d+$", this);
    }

    public final void E(String fileName, final long fileId) {
        a4h.d("RecordFileSyncManager", "removeRecordTask  fileId " + fileId);
        mPendingTaskRecord.remove(Long.valueOf(fileId));
        LinkedList<Pair<RecordFileDbBean, TaskStatus>> linkedList = mPendingTask;
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.ekg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RecordFileSyncManager.G(fileId, (Pair) obj));
            }
        };
        linkedList.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.fkg
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return RecordFileSyncManager.H(function1, obj);
            }
        });
    }

    public final void I(@NotNull IRecordFileSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        cvg.a.l(mOnStatusListeners, listener);
    }

    public final void J(final String taskId) {
        if (taskId != null) {
            LinkedList<Pair<String, Uri>> linkedList = mTransmittingTask;
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.gkg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(RecordFileSyncManager.K(taskId, (Pair) obj));
                }
            };
            linkedList.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.hkg
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return RecordFileSyncManager.L(function1, obj);
                }
            });
        }
    }

    public final void M(@NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        try {
            LinkedList<Pair<RecordFileDbBean, TaskStatus>> linkedList = mPendingTask;
            if (linkedList.isEmpty()) {
                a4h.d("RecordFileSyncManager", "requestNextTask is empty and not do next.");
            } else {
                N(nodeId, linkedList.removeFirst().getFirst());
            }
        } catch (Exception e) {
            a4h.e("RecordFileSyncManager", "requestNextTask e " + e);
        }
    }

    public final void N(String nodeId, RecordFileDbBean nextTaskRecord) {
        a4h.d("RecordFileSyncManager", "startNextTask task doing " + nextTaskRecord);
        try {
            a6c.a.f(nodeId, nextTaskRecord.getFileName(), nextTaskRecord.getFileId(), new Function1() { // from class: com.oplus.aiunit.vision.ckg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecordFileSyncManager.O((SoundRecord$RecordResponse) obj);
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.dkg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RecordFileSyncManager.P((Throwable) obj);
                }
            });
        } catch (Exception e) {
            a4h.e("RecordFileSyncManager", "requestNextTask e " + e);
        }
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void a(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        xpl xplVar = xpl.a;
        String strI = fileTaskInfo.i();
        Intrinsics.checkNotNullExpressionValue(strI, "getUri(...)");
        long jG = xplVar.g(strI);
        a4h.a("RecordFileSyncManager", "onProgressChanged taskId " + fileTaskInfo.h() + " fileName " + fileTaskInfo.b() + " fileId " + jG + " errorCode " + fileTaskInfo.a() + " progress " + fileTaskInfo.f());
        if (fileTaskInfo.f() != 100) {
            A(jG, fileTaskInfo);
        }
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void b(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        xpl xplVar = xpl.a;
        String strI = fileTaskInfo.i();
        Intrinsics.checkNotNullExpressionValue(strI, "getUri(...)");
        long jG = xplVar.g(strI);
        a4h.a("RecordFileSyncManager", "onTransferCompleted taskId " + fileTaskInfo.h() + " fileName " + fileTaskInfo.b() + " fileId " + jG + " errorCode " + fileTaskInfo.a() + " progress " + fileTaskInfo.f());
        fileTaskInfo.o(100);
        Uri uriV = v(fileTaskInfo.h());
        J(fileTaskInfo.h());
        if (fileTaskInfo.a() == 0) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RecordFileSyncManager$onTransferCompleted$1(uriV, jG, fileTaskInfo, macAddress, null), 3, null);
            return;
        }
        if (uriV != null) {
            i.C(macAddress, jG, fileTaskInfo, uriV, false);
        }
        A(jG, fileTaskInfo);
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void c(@NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
        xpl xplVar = xpl.a;
        String strI = fileTaskInfo.i();
        Intrinsics.checkNotNullExpressionValue(strI, "getUri(...)");
        long jG = xplVar.g(strI);
        a4h.a("RecordFileSyncManager", "onTransferRequested taskId " + fileTaskInfo.h() + " fileName " + fileTaskInfo.b() + " fileId " + jG + " errorCode " + fileTaskInfo.a());
        String strH = xplVar.h();
        if (strH == null) {
            a4h.e("RecordFileSyncManager", "onTransferRequested recordDirName is empty.");
            return;
        }
        emg emgVar = emg.a;
        String strB = fileTaskInfo.b();
        Intrinsics.checkNotNullExpressionValue(strB, "getFileName(...)");
        Uri uriB = emgVar.b(strB, strH);
        if (uriB == null) {
            a4h.e("RecordFileSyncManager", "onTransferRequested path is null.");
            return;
        }
        q(fileTaskInfo.h(), uriB);
        un4 un4Var = lo4.devicePrimary.fileApi;
        String strH2 = fileTaskInfo.h();
        Intrinsics.checkNotNullExpressionValue(strH2, "getTaskId(...)");
        String string = uriB.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        un4Var.receiveFile(strH2, string);
    }

    public final void m(@NotNull RecordFileDbBean newRequestRecord, boolean isAddPendingTask) {
        Intrinsics.checkNotNullParameter(newRequestRecord, "newRequestRecord");
        a4h.a("RecordFileSyncManager", "addPendingQueue newRequestRecord " + newRequestRecord);
        if (y(newRequestRecord.getFileId())) {
            a4h.e("RecordFileSyncManager", "addPendingQueue exist task and give up");
        } else {
            o(newRequestRecord, isAddPendingTask);
        }
    }

    public final void o(RecordFileDbBean nextTaskRecord, boolean isAddPendingTask) {
        if (isAddPendingTask) {
            mPendingTask.add(new Pair<>(nextTaskRecord, TaskStatus.PENDING));
        }
        mPendingTaskRecord.put(Long.valueOf(nextTaskRecord.getFileId()), nextTaskRecord);
    }

    public final void p(@NotNull IRecordFileSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        cvg.a.k(mOnStatusListeners, listener);
    }

    public final void q(String taskId, Uri receiveUri) {
        if (taskId != null) {
            mTransmittingTask.add(new Pair<>(taskId, receiveUri));
        }
    }

    public final void r() {
        Iterator<T> it = mTransmittingTask.iterator();
        while (it.hasNext()) {
            lo4.devicePrimary.fileApi.cancelFile((String) ((Pair) it.next()).getFirst());
        }
        t();
    }

    public final void s(@Nullable String nodeId, @Nullable String taskId, long fileId, boolean isContinueNext) {
        a4h.d("RecordFileSyncManager", "cancelTaskAndContinueNext taskId " + taskId + " fileId " + fileId);
        try {
            if (taskId == null) {
                F(this, null, fileId, 1, null);
                return;
            }
            lo4.devicePrimary.fileApi.cancelFile(taskId);
            a4h.d("RecordFileSyncManager", "cancelTaskAndContinueNext cancelFile taskId " + taskId);
            if (!isContinueNext || nodeId == null) {
                return;
            }
            i.M(nodeId);
        } catch (Exception e) {
            a4h.e("RecordFileSyncManager", "cancelTaskAndContinueNext e " + e);
        }
    }

    public final void t() {
        mPendingTask.clear();
        mPendingTaskRecord.clear();
    }

    public final void u(@NotNull String nodeId, @NotNull String fileName, long fileId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new RecordFileSyncManager$deleteRecord$1(nodeId, fileId, fileName, null), 3, null);
    }

    public final Uri v(String taskId) {
        Object next;
        Iterator<T> it = mTransmittingTask.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Pair) next).getFirst(), taskId)) {
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair != null) {
            return (Uri) pair.getSecond();
        }
        return null;
    }

    public final void w(String fileName, RecordFileDbBean taskInfo, Uri fileUri, String uniqueFlag) {
        if (TextUtils.isEmpty(taskInfo.getFileMd5())) {
            String strE = emg.a.e(fileUri);
            if (strE == null) {
                strE = "";
            }
            taskInfo.l(strE);
        }
        RecordFileDbBean recordFileDbBeanB = RecordFileDbBean.INSTANCE.b(fileName, taskInfo.getFileId(), taskInfo.getFileSize(), taskInfo.getModifyTime(), taskInfo.getFileMd5());
        recordFileDbBeanB.q(uniqueFlag);
        recordFileDbBeanB.r(fileUri.toString());
        String strF = emg.a.f(fileUri);
        recordFileDbBeanB.p(strF != null ? strF : "");
        a.a.a(recordFileDbBeanB);
    }

    @NotNull
    public final List<Boolean> x(@NotNull List<Long> fileId) {
        Intrinsics.checkNotNullParameter(fileId, "fileId");
        List<Long> list = fileId;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(i.y(((Number) it.next()).longValue())));
        }
        return arrayList;
    }

    public final boolean y(long fileId) {
        return mPendingTaskRecord.containsKey(Long.valueOf(fileId));
    }

    public final boolean z() {
        return mPendingTaskRecord.isEmpty();
    }
}

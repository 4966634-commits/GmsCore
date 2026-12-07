package com.heytap.health.watch.records.manager;

import android.util.ArraySet;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.records.db.a;
import com.heytap.health.watch.records.manager.BackgroundSyncHelper;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordInfo;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponse;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.a6c;
import com.oplus.aiunit.vision.jhm;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\nJ%\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\nJ\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watch/records/manager/BackgroundSyncHelper;", "", "<init>", "()V", "", "d", "g", "", "nodeId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)V", "Lcom/heytap/wearable/soundrecord/bean/SoundRecord$RecordInfo;", "info", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lcom/heytap/wearable/soundrecord/bean/SoundRecord$RecordInfo;)V", CmcdData.STREAM_TYPE_LIVE, "fileName", "", "fileId", "f", "(Ljava/lang/String;Ljava/lang/String;J)V", "e", "Lcom/heytap/wearable/soundrecord/bean/SoundRecord$RecordListResponse;", "response", "c", "(Lcom/heytap/wearable/soundrecord/bean/SoundRecord$RecordListResponse;Ljava/lang/String;)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackgroundSyncHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackgroundSyncHelper.kt\ncom/heytap/health/watch/records/manager/BackgroundSyncHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n774#2:122\n865#2,2:123\n1869#2,2:125\n*S KotlinDebug\n*F\n+ 1 BackgroundSyncHelper.kt\ncom/heytap/health/watch/records/manager/BackgroundSyncHelper\n*L\n79#1:122\n79#1:123,2\n84#1:125,2\n*E\n"})
/* loaded from: classes2.dex */
public final class BackgroundSyncHelper {

    @NotNull
    public static final BackgroundSyncHelper a = new BackgroundSyncHelper();

    public static final Unit j(String str, SoundRecord$RecordListResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getCode() == 0) {
            a.c(response, str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit k(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        a4h.e("BackgroundSyncHelper", "fetchNewestRecord sync failed " + e);
        return Unit.INSTANCE;
    }

    public final void c(SoundRecord$RecordListResponse response, String nodeId) {
        List<SoundRecord$RecordInfo> recordInfoListList = response.getRecordInfoListList();
        Intrinsics.checkNotNullExpressionValue(recordInfoListList, "getRecordInfoListList(...)");
        List listAsReversedMutable = CollectionsKt.asReversedMutable(recordInfoListList);
        ArrayList<SoundRecord$RecordInfo> arrayList = new ArrayList();
        for (Object obj : listAsReversedMutable) {
            if (a.a.c(nodeId, ((SoundRecord$RecordInfo) obj).getFileId()) == null) {
                arrayList.add(obj);
            }
        }
        for (SoundRecord$RecordInfo soundRecord$RecordInfo : arrayList) {
            RecordFileSyncManager recordFileSyncManager = RecordFileSyncManager.i;
            RecordFileDbBean.Companion companion = RecordFileDbBean.INSTANCE;
            String fileName = soundRecord$RecordInfo.getFileName();
            Intrinsics.checkNotNullExpressionValue(fileName, "getFileName(...)");
            long fileId = soundRecord$RecordInfo.getFileId();
            int fileSize = soundRecord$RecordInfo.getFileSize();
            long timeStamp = soundRecord$RecordInfo.getTimeStamp();
            String fileMd5 = soundRecord$RecordInfo.getFileMd5();
            Intrinsics.checkNotNullExpressionValue(fileMd5, "getFileMd5(...)");
            RecordFileSyncManager.n(recordFileSyncManager, companion.b(fileName, fileId, fileSize, timeStamp, fileMd5), false, 2, null);
        }
        RecordFileSyncManager recordFileSyncManager2 = RecordFileSyncManager.i;
        recordFileSyncManager2.M(nodeId);
        recordFileSyncManager2.B(nodeId);
    }

    public final void d() {
        if (jhm.a.b()) {
            a6c.a.c();
        } else {
            a4h.d("BackgroundSyncHelper", "checkAutoSync is not LinkageRom.");
        }
    }

    public final void e(@NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        a4h.d("BackgroundSyncHelper", "clearPendingTask ");
        RecordFileSyncManager.i.t();
    }

    public final void f(@NotNull String nodeId, @NotNull String fileName, long fileId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        a4h.d("BackgroundSyncHelper", "deleteRecord fileName " + fileName + " fileId " + fileId);
        RecordFileSyncManager.i.u(nodeId, fileName, fileId);
    }

    public final void g() {
        lo4.devicePrimary.nodeApi.b(new up4.b() { // from class: com.heytap.health.watch.records.manager.BackgroundSyncHelper$registerDeviceStatusChanged$1
            @Override // com.oplus.aiunit.vision.up4.b
            public void J(Node node, mvc nodeStatus) {
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
                if (jhm.a.b()) {
                    if (nodeStatus == mvc.a.e) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new BackgroundSyncHelper$registerDeviceStatusChanged$1$onNodeStatusChanged$1(null), 3, null);
                    } else if (nodeStatus == mvc.f.e) {
                        BackgroundSyncHelper backgroundSyncHelper = BackgroundSyncHelper.a;
                        String nodeId = node.getNodeId();
                        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
                        backgroundSyncHelper.e(nodeId);
                    }
                }
            }

            @Override // com.oplus.aiunit.vision.up4.b
            public void getInterestingStatus(ArraySet<mvc> interests) {
                Intrinsics.checkNotNullParameter(interests, "interests");
                interests.add(mvc.a.e);
                interests.add(mvc.f.e);
            }
        });
    }

    public final void h(@NotNull String nodeId, @NotNull SoundRecord$RecordInfo info) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(info, "info");
        a4h.d("BackgroundSyncHelper", "requestOneNewest recordInfo " + info);
        RecordFileDbBean recordFileDbBeanA = RecordFileDbBean.INSTANCE.a(info);
        RecordFileSyncManager recordFileSyncManager = RecordFileSyncManager.i;
        RecordFileSyncManager.n(recordFileSyncManager, recordFileDbBeanA, false, 2, null);
        recordFileSyncManager.M(nodeId);
    }

    public final void i(@NotNull final String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        a4h.d("BackgroundSyncHelper", "startSyncRecord");
        a6c.a.h(nodeId, 0, 30, new Function1() { // from class: com.oplus.aiunit.vision.vz0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackgroundSyncHelper.j(nodeId, (SoundRecord$RecordListResponse) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.wz0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackgroundSyncHelper.k((Throwable) obj);
            }
        });
    }

    public final void l(@NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
    }
}

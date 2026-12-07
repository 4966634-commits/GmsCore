package com.heytap.health.watch.records.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.health.watch.records.R$drawable;
import com.heytap.health.watch.records.R$string;
import com.heytap.health.watch.records.bean.BtnStatus;
import com.heytap.health.watch.records.bean.RecordFileTaskInfo;
import com.heytap.health.watch.records.bean.TaskStatus;
import com.heytap.health.watch.records.ipc.RecordFileTransportApi;
import com.heytap.health.watch.records.ui.WatchFileListFragment;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordInfo;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordListResponse;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordResponse;
import com.oplus.aiunit.vision.PageExceptionState;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.RecordFileInfoWrap;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.a6c;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e96;
import com.oplus.aiunit.vision.emg;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jhm;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mq5;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.rfl;
import com.oplus.aiunit.vision.rq5;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.xpl;
import com.oplus.wearable.linkservice.sdk.Node;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001U\u0018\u0000 Y2\u00020\u0001:\u0001ZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\b\b\u0002\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 JO\u0010(\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t2\u0006\u0010&\u001a\u00020\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b(\u0010)J'\u0010*\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J?\u0010,\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b,\u0010-JG\u00106\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\t2\u0006\u00100\u001a\u00020/2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u0006012\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u000601H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0003J+\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0?0>2\u0006\u0010<\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u000fH\u0014¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0014¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bE\u0010\bJ\u001f\u0010F\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bF\u0010\u0012J\u0019\u0010G\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u0018H\u0016¢\u0006\u0004\bJ\u0010\u001bJ\u000f\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0003J\u000f\u0010L\u001a\u00020\u0018H\u0014¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0018H\u0014¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u00020\tH\u0014¢\u0006\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006["}, d2 = {"Lcom/heytap/health/watch/records/ui/WatchFileListFragment;", "Lcom/heytap/health/watch/records/ui/BaseFileListFragment;", "<init>", "()V", "Lcom/heytap/health/watch/records/bean/RecordFileTaskInfo;", "taskInfo", "", "q3", "(Lcom/heytap/health/watch/records/bean/RecordFileTaskInfo;)V", "", "nodeId", "Lcom/oplus/aiunit/vision/hjg;", "wrap", "z2", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/hjg;)V", "", "position", "d3", "(ILcom/oplus/aiunit/vision/hjg;)V", "", "B2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "N2", "J2", "", "isSelfCancel", "b3", "(Z)V", "msgErrorCode", "fileErrorCode", "isShowDialog", "E2", "(Lcom/oplus/aiunit/vision/hjg;IIIZ)Ljava/lang/Integer;", "item", "Lcom/heytap/health/watch/records/bean/BtnStatus;", "btnStatus", "process", "btnStr", "exceptionStr", "taskId", "n3", "(ILcom/oplus/aiunit/vision/hjg;Lcom/heytap/health/watch/records/bean/BtnStatus;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "j3", "(ILcom/oplus/aiunit/vision/hjg;Ljava/lang/String;)V", "l3", "(ILcom/oplus/aiunit/vision/hjg;ILjava/lang/String;Ljava/lang/String;)V", "fileName", "", "fileId", "Lkotlin/Function1;", "Lcom/heytap/wearable/soundrecord/bean/SoundRecord$RecordResponse;", "responseCallback", "", "errorCallback", "U2", "(Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "titleRes", "c3", "(I)V", "initData", TtmlNode.START, "size", "Lcom/oplus/aiunit/vision/ocd;", "", "q1", "(II)Lcom/oplus/aiunit/vision/ocd;", "Lcom/oplus/aiunit/vision/r4e;", "M0", "()Lcom/oplus/aiunit/vision/r4e;", "n1", "t", "j1", "(Ljava/lang/String;)V", "isReload", "n", "onDestroyView", "b1", "()Z", "a1", "I0", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/up4$b;", "y", "Lcom/oplus/aiunit/vision/up4$b;", "connectListener", "com/heytap/health/watch/records/ui/WatchFileListFragment$c", "z", "Lcom/heytap/health/watch/records/ui/WatchFileListFragment$c;", "deviceAppChangeListener", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFileListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFileListFragment.kt\ncom/heytap/health/watch/records/ui/WatchFileListFragment\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,537:1\n351#2,9:538\n360#2,2:551\n1563#3:547\n1634#3,3:548\n1878#3,3:554\n774#3:557\n865#3,2:558\n1563#3:560\n1634#3,3:561\n1563#3:564\n1634#3,3:565\n1#4:553\n*S KotlinDebug\n*F\n+ 1 WatchFileListFragment.kt\ncom/heytap/health/watch/records/ui/WatchFileListFragment\n*L\n314#1:538,9\n314#1:551,2\n315#1:547\n315#1:548,3\n140#1:554,3\n101#1:557\n101#1:558,2\n126#1:560\n126#1:561,3\n137#1:564\n137#1:565,3\n*E\n"})
/* loaded from: classes2.dex */
public final class WatchFileListFragment extends BaseFileListFragment {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final up4.b connectListener = new b();

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final c deviceAppChangeListener = new c();

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/watch/records/ui/WatchFileListFragment$b", "Lcom/oplus/aiunit/vision/up4$b;", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements up4.b {
        public b() {
        }

        public static final boolean b(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            return applyInfo.k9();
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void J(Node node, mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            a4h.d("WatchFileListFragment", "onNodeStatusChanged nodeStatus " + nodeStatus);
            if (nodeStatus == mvc.a.e) {
                if (((Boolean) ur5.d(WatchFileListFragment.this.getCurrentNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.q0p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(WatchFileListFragment.b.b((uv5) obj));
                    }
                })).booleanValue()) {
                    WatchFileListFragment.this.J2();
                }
            } else if (nodeStatus == mvc.f.e) {
                WatchFileListFragment.this.J2();
            }
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            interests.add(mvc.a.e);
            interests.add(mvc.f.e);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/watch/records/ui/WatchFileListFragment$c", "Lcom/oplus/aiunit/vision/mq5;", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "appListBean", "", "appListChange", "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;)V", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "set", "m5", "(Ljava/util/HashSet;)V", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements mq5 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.mq5
        public void appListChange(AppListBean appListBean) {
            Intrinsics.checkNotNullParameter(appListBean, "appListBean");
            a4h.d(WatchFileListFragment.this.getTag(), "appListChange appListBean: " + appListBean);
            if (appListBean.getInstallAppSet().contains(32)) {
                return;
            }
            iin.e(WatchFileListFragment.this.getString(R$string.record_manager_dialog_title_watch_record_unintalled));
        }

        @Override // com.oplus.aiunit.vision.mq5
        public void m5(HashSet<Integer> set) {
            Intrinsics.checkNotNullParameter(set, "set");
            set.add(32);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Function1<boolean[], Unit> {
        public final /* synthetic */ CancellableContinuation<boolean[]> i;

        /* JADX WARN: Multi-variable type inference failed */
        public d(CancellableContinuation<? super boolean[]> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a(boolean[] zArr) {
            if (zArr != null) {
                this.i.resumeWith(Result.m4889constructorimpl(zArr));
                return;
            }
            CancellableContinuation<boolean[]> cancellableContinuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new Exception("result = null"))));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(boolean[] zArr) {
            a(zArr);
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Integer G2(WatchFileListFragment watchFileListFragment, RecordFileInfoWrap recordFileInfoWrap, int i, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            z = true;
        }
        return watchFileListFragment.E2(recordFileInfoWrap, i, i2, i3, z);
    }

    public static final boolean H2(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.k9();
    }

    public static final void K2(WatchFileListFragment watchFileListFragment, RecordFileInfoWrap recordFileInfoWrap, int i, DialogInterface dialogInterface, int i2) {
        List<RecordFileInfoWrap> listJ;
        String currentNodeId = watchFileListFragment.getCurrentNodeId();
        if (currentNodeId != null) {
            watchFileListFragment.z2(currentNodeId, recordFileInfoWrap);
        }
        RecordFileStatusAdapter adapter = watchFileListFragment.getAdapter();
        if (adapter != null && (listJ = adapter.J()) != null) {
            i = listJ.indexOf(recordFileInfoWrap);
        }
        watchFileListFragment.n3(i, recordFileInfoWrap, BtnStatus.NORMAL, 0, watchFileListFragment.getString(R$string.record_manager_item_downloading), "", recordFileInfoWrap.getTaskId());
    }

    public static final void L2(DialogInterface dialogInterface, int i) {
        a4h.a("WatchFileListFragment", "onItemDownloadClick continue");
        dialogInterface.dismiss();
    }

    public static final boolean M2(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.k9();
    }

    public static final void O2(final WatchFileListFragment watchFileListFragment, int i, int i2, final add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        a6c a6cVar = a6c.a;
        String currentNodeId = watchFileListFragment.getCurrentNodeId();
        Intrinsics.checkNotNull(currentNodeId);
        a6cVar.h(currentNodeId, i, i2, new Function1() { // from class: com.oplus.aiunit.vision.l0p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchFileListFragment.S2(this.i, emitter, (SoundRecord$RecordListResponse) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.m0p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchFileListFragment.P2(emitter, (Throwable) obj);
            }
        });
    }

    public static final Unit P2(add addVar, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        addVar.onError(throwable);
        return Unit.INSTANCE;
    }

    public static final Unit S2(final WatchFileListFragment watchFileListFragment, final add addVar, SoundRecord$RecordListResponse response) throws Throwable {
        Intrinsics.checkNotNullParameter(response, "response");
        List<SoundRecord$RecordInfo> recordInfoListList = response.getRecordInfoListList();
        Intrinsics.checkNotNullExpressionValue(recordInfoListList, "getRecordInfoListList(...)");
        ArrayList<SoundRecord$RecordInfo> arrayList = new ArrayList();
        for (Object obj : recordInfoListList) {
            SoundRecord$RecordInfo soundRecord$RecordInfo = (SoundRecord$RecordInfo) obj;
            com.heytap.health.watch.records.db.a aVar = com.heytap.health.watch.records.db.a.a;
            String currentNodeId = watchFileListFragment.getCurrentNodeId();
            Intrinsics.checkNotNull(currentNodeId);
            RecordFileDbBean recordFileDbBeanC = aVar.c(currentNodeId, soundRecord$RecordInfo.getFileId());
            boolean z = true;
            if (recordFileDbBeanC != null) {
                File file = new File(recordFileDbBeanC.getPath());
                a4h.a("WatchFileListFragment", " queryRecordFile file exist.");
                emg emgVar = emg.a;
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                xpl xplVar = xpl.a;
                String parent = file.getParent();
                Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
                Uri uriJ = emgVar.j(name, xplVar.j(parent));
                a4h.a("WatchFileListFragment", " queryRecordFile localUri " + recordFileDbBeanC.getUri() + " queryUri " + uriJ);
                if (uriJ != null && TextUtils.equals(recordFileDbBeanC.getUri(), uriJ.toString())) {
                    z = false;
                }
                if (z) {
                    String currentNodeId2 = watchFileListFragment.getCurrentNodeId();
                    Intrinsics.checkNotNull(currentNodeId2);
                    aVar.b(currentNodeId2, soundRecord$RecordInfo.getFileId());
                }
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (SoundRecord$RecordInfo soundRecord$RecordInfo2 : arrayList) {
            RecordFileDbBean.Companion companion = RecordFileDbBean.INSTANCE;
            String fileName = soundRecord$RecordInfo2.getFileName();
            Intrinsics.checkNotNullExpressionValue(fileName, "getFileName(...)");
            arrayList2.add(new RecordFileInfoWrap(companion.b(fileName, soundRecord$RecordInfo2.getFileId(), soundRecord$RecordInfo2.getFileSize(), soundRecord$RecordInfo2.getTimeStamp(), (16 & 16) != 0 ? "" : null), null, null, 0, null, false, null, null, 254, null));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Long.valueOf(((RecordFileInfoWrap) it.next()).getRecordFileInfo().getFileId()));
        }
        RecordFileTransportApi.INSTANCE.e(arrayList3, new Function1() { // from class: com.oplus.aiunit.vision.p0p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return WatchFileListFragment.T2(this.i, arrayList2, addVar, (boolean[]) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit T2(WatchFileListFragment watchFileListFragment, List list, add addVar, boolean[] zArr) {
        if (zArr != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RecordFileInfoWrap recordFileInfoWrap = (RecordFileInfoWrap) obj;
                if (zArr[i]) {
                    recordFileInfoWrap.m(TaskStatus.PENDING);
                    recordFileInfoWrap.i(BtnStatus.PROCESS);
                    recordFileInfoWrap.j(watchFileListFragment.getString(R$string.record_manager_item_wait_download));
                } else {
                    recordFileInfoWrap.m(TaskStatus.INIT);
                    recordFileInfoWrap.i(BtnStatus.NORMAL);
                    recordFileInfoWrap.j(watchFileListFragment.getString(R$string.record_manager_item_downloading));
                }
                i = i2;
            }
            addVar.onNext(list);
            addVar.onComplete();
        } else {
            a4h.e("WatchFileListFragment", " RecordFileTransportApi.isPendingTask status is empty.");
            addVar.onNext(list);
            addVar.onComplete();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Y2(Function1 function1, SoundRecord$RecordResponse recordListResponse) {
        Intrinsics.checkNotNullParameter(recordListResponse, "recordListResponse");
        a4h.a("WatchFileListFragment", "requestDownloadFile Response:" + recordListResponse);
        function1.invoke(recordListResponse);
        return Unit.INSTANCE;
    }

    public static final Unit a3(Function1 function1, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        a4h.e("WatchFileListFragment", "throwable " + throwable);
        function1.invoke(throwable);
        return Unit.INSTANCE;
    }

    public static final Unit g3(RecordFileDbBean recordFileDbBean, WatchFileListFragment watchFileListFragment, int i, RecordFileInfoWrap recordFileInfoWrap, SoundRecord$RecordResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getCode() == 0) {
            RecordFileTransportApi.INSTANCE.h(recordFileDbBean.getFileName(), recordFileDbBean.getFileId(), recordFileDbBean.getModifyTime(), recordFileDbBean.getFileSize(), recordFileDbBean.getFileMd5());
            m3(watchFileListFragment, i, recordFileInfoWrap, 0, watchFileListFragment.getString(R$string.record_manager_item_wait_download), null, 16, null);
        } else {
            G2(watchFileListFragment, recordFileInfoWrap, i, response.getCode(), 0, false, 16, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit h3(WatchFileListFragment watchFileListFragment, RecordFileInfoWrap recordFileInfoWrap, int i, Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        a4h.e("WatchFileListFragment", "requestDownloadFile " + e);
        G2(watchFileListFragment, recordFileInfoWrap, i, 0, 0, false, 16, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void m3(WatchFileListFragment watchFileListFragment, int i, RecordFileInfoWrap recordFileInfoWrap, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str = null;
        }
        if ((i3 & 16) != 0) {
            str2 = null;
        }
        watchFileListFragment.l3(i, recordFileInfoWrap, i2, str, str2);
    }

    public static /* synthetic */ void s3(WatchFileListFragment watchFileListFragment, int i, RecordFileInfoWrap recordFileInfoWrap, BtnStatus btnStatus, int i2, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            str = null;
        }
        if ((i3 & 64) != 0) {
            str3 = null;
        }
        watchFileListFragment.n3(i, recordFileInfoWrap, btnStatus, i2, str, str2, str3);
    }

    public final Object B2(Continuation<? super boolean[]> continuation) {
        ArrayList arrayList;
        List<RecordFileInfoWrap> listJ;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        RecordFileStatusAdapter adapter = getAdapter();
        if (adapter == null || (listJ = adapter.J()) == null) {
            arrayList = null;
        } else {
            List<RecordFileInfoWrap> list = listJ;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Boxing.boxLong(((RecordFileInfoWrap) it.next()).getRecordFileInfo().getFileId()));
            }
        }
        if (arrayList != null) {
            RecordFileTransportApi.INSTANCE.e(arrayList, new d(cancellableContinuationImpl));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Integer E2(RecordFileInfoWrap wrap, int position, int msgErrorCode, int fileErrorCode, boolean isShowDialog) {
        Integer numValueOf;
        String string;
        Integer numValueOf2;
        String string2;
        if (msgErrorCode == 4) {
            numValueOf = Integer.valueOf(R$string.record_manager_dialog_title_watch_no_power);
            string = getString(R$string.record_manager_transfer_error_tips);
        } else if (rfl.a.c()) {
            numValueOf = Integer.valueOf(R$string.record_manager_dialog_title_phone_no_space);
            string = null;
        } else if (rq5.a(getCurrentNodeId()).r3(32)) {
            if (((Boolean) ur5.d(getCurrentNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.e0p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(WatchFileListFragment.H2((uv5) obj));
                }
            })).booleanValue()) {
                int i = R$string.record_manager_long_battery_life_tips;
                numValueOf2 = Integer.valueOf(i);
                string2 = getString(i);
            } else if (!lo4.managerApi.isCurrentConnected()) {
                int i2 = jhm.a.b() ? R$string.record_manager_disconnected_tips : R$string.record_manager_disconnected_third_tips;
                numValueOf2 = Integer.valueOf(i2);
                string2 = getString(i2);
            } else if (fileErrorCode != 0) {
                string = getString(R$string.record_manager_transfer_error_tips);
                numValueOf = null;
            } else {
                numValueOf = null;
                string = null;
            }
            Integer num = numValueOf2;
            string = string2;
            numValueOf = num;
        } else {
            numValueOf = Integer.valueOf(R$string.record_manager_dialog_title_watch_record_unintalled);
            string = getString(R$string.record_manager_transfer_error_tips);
        }
        if (isShowDialog && numValueOf != null) {
            c3(numValueOf.intValue());
        }
        if (string != null) {
            j3(position, wrap, string);
        }
        return numValueOf;
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    @NotNull
    public String I0() {
        return "WatchFileListFragment";
    }

    public final void J2() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new WatchFileListFragment$onExceptionStatusChanged$1(this, null), 3, null);
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    @NotNull
    public PageExceptionState M0() {
        return new PageExceptionState(R$drawable.record_manager_no_watch_files, R$string.record_manager_exception_no_watch_files);
    }

    public final void N2() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new WatchFileListFragment$onResetStatusChanged$1(this, null), 3, null);
    }

    public final void U2(String fileName, long fileId, final Function1<? super SoundRecord$RecordResponse, Unit> responseCallback, final Function1<? super Throwable, Unit> errorCallback) {
        String currentNodeId = getCurrentNodeId();
        a4h.d("WatchFileListFragment", "requestDownloadFile currentNodeId " + (currentNodeId != null ? d7b.a(currentNodeId) : null));
        String currentNodeId2 = getCurrentNodeId();
        if (currentNodeId2 != null) {
            a6c.a.f(currentNodeId2, fileName, fileId, new Function1() { // from class: com.oplus.aiunit.vision.f0p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WatchFileListFragment.Y2(responseCallback, (SoundRecord$RecordResponse) obj);
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.g0p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WatchFileListFragment.a3(errorCallback, (Throwable) obj);
                }
            });
        }
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    public boolean a1() {
        return false;
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    public boolean b1() {
        return true;
    }

    public final void b3(boolean isSelfCancel) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.watch.records.ui.RecordFileManagerActivity");
        ((RecordFileManagerActivity) activity).Ya(isSelfCancel);
    }

    public final void c3(int titleRes) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.f(), null, new WatchFileListFragment$showExceptionDialog$1(this, titleRes, null), 2, null);
    }

    public final void d3(final int position, final RecordFileInfoWrap wrap) {
        if (rfl.a.c()) {
            iin.e(getString(R$string.record_manager_dialog_title_phone_no_space));
        } else {
            final RecordFileDbBean recordFileInfo = wrap.getRecordFileInfo();
            U2(recordFileInfo.getFileName(), recordFileInfo.getFileId(), new Function1() { // from class: com.oplus.aiunit.vision.n0p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WatchFileListFragment.g3(recordFileInfo, this, position, wrap, (SoundRecord$RecordResponse) obj);
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.o0p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WatchFileListFragment.h3(this.i, wrap, position, (Throwable) obj);
                }
            });
        }
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        lo4.devicePrimary.nodeApi.b(this.connectListener);
        lo4.businessApi.c(getCurrentNodeId(), this.deviceAppChangeListener);
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    public void j1(@Nullable String nodeId) {
        N2();
    }

    public final void j3(int position, RecordFileInfoWrap wrap, String exceptionStr) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.f(), null, new WatchFileListFragment$updateItemExStatus$1(this, position, wrap, exceptionStr, null), 2, null);
    }

    public final void l3(int position, RecordFileInfoWrap wrap, int process, String btnStr, String taskId) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.f(), null, new WatchFileListFragment$updateItemProcessStatus$1(this, position, wrap, process, btnStr, taskId, null), 2, null);
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment, com.heytap.health.watch.records.view.BaseAdapter.c
    public void n(boolean isReload) {
        if (lo4.managerApi.isCurrentConnected() && !((Boolean) ur5.d(getCurrentNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.k0p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WatchFileListFragment.M2((uv5) obj));
            }
        })).booleanValue()) {
            super.n(isReload);
            return;
        }
        a4h.a("WatchFileListFragment", "onLoadMore failed,status exception.");
        RecordFileStatusAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.R();
        }
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    public void n1(@Nullable RecordFileTaskInfo taskInfo) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new WatchFileListFragment$onRecordStatusChanged$1(taskInfo, this, null), 3, null);
    }

    public final void n3(int position, RecordFileInfoWrap item, BtnStatus btnStatus, int process, String btnStr, String exceptionStr, String taskId) {
        item.i(btnStatus);
        item.l(process);
        item.j(btnStr);
        item.h(true);
        item.n(taskId);
        item.k(exceptionStr);
        RecordFileStatusAdapter adapter = getAdapter();
        if (adapter != null) {
            a4h.a("WatchFileListFragment", "updateItemStatus index " + position);
            adapter.notifyItemChanged(position);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        lo4.devicePrimary.nodeApi.a(this.connectListener);
        lo4.businessApi.b(this.deviceAppChangeListener);
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    @NotNull
    public ocd<List<RecordFileInfoWrap>> q1(final int start, final int size) {
        ocd<List<RecordFileInfoWrap>> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.h0p
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                WatchFileListFragment.O2(this.a, start, size, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }

    public final void q3(RecordFileTaskInfo taskInfo) {
        RecordFileInfoWrap recordFileInfoWrap;
        List<RecordFileInfoWrap> listJ;
        List<RecordFileInfoWrap> listJ2;
        Object next;
        if (taskInfo.getFileName() == null) {
            a4h.e("WatchFileListFragment", "updateItemStatus fileTag is empty,and return.");
            return;
        }
        RecordFileStatusAdapter adapter = getAdapter();
        Integer numValueOf = null;
        if (adapter == null || (listJ2 = adapter.J()) == null) {
            recordFileInfoWrap = null;
        } else {
            Iterator<T> it = listJ2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (TextUtils.equals(((RecordFileInfoWrap) next).getRecordFileInfo().getFileName(), taskInfo.getFileName())) {
                        break;
                    }
                }
            }
            recordFileInfoWrap = (RecordFileInfoWrap) next;
        }
        RecordFileStatusAdapter adapter2 = getAdapter();
        if (adapter2 != null && (listJ = adapter2.J()) != null) {
            numValueOf = Integer.valueOf(listJ.indexOf(recordFileInfoWrap));
        }
        a4h.a("WatchFileListFragment", "updateItemStatus target " + recordFileInfoWrap + " index " + numValueOf);
        if (recordFileInfoWrap != null) {
            if (taskInfo.isComplete()) {
                r1(numValueOf);
                return;
            }
            if (!taskInfo.isNormalState()) {
                RecordFileInfoWrap recordFileInfoWrap2 = recordFileInfoWrap;
                if (numValueOf != null) {
                    G2(this, recordFileInfoWrap2, numValueOf.intValue(), 0, taskInfo.getErrorCode(), false, 16, null);
                    return;
                }
                return;
            }
            if (numValueOf != null) {
                RecordFileInfoWrap recordFileInfoWrap3 = recordFileInfoWrap;
                l3(numValueOf.intValue(), recordFileInfoWrap3, taskInfo.getProgress(), taskInfo.getProgress() + "%", taskInfo.getTaskId());
            }
        }
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment, com.heytap.health.watch.records.ui.RecordFileStatusAdapter.b
    public void t(final int position, @NotNull final RecordFileInfoWrap wrap) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        a4h.a("WatchFileListFragment", "onItemDownloadClick " + position + " info " + wrap);
        if (wrap.getBtnStatus() != BtnStatus.PROCESS) {
            b3(false);
            d3(position, wrap);
            return;
        }
        e96 e96Var = e96.a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String string = getString(R$string.record_manager_cancle_task);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.i0p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WatchFileListFragment.K2(this.i, wrap, position, dialogInterface, i);
            }
        };
        String string2 = getString(R$string.record_manager_continue_task);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        e96Var.b(contextRequireContext, string, onClickListener, string2, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.j0p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WatchFileListFragment.L2(dialogInterface, i);
            }
        });
    }

    public final void z2(String nodeId, RecordFileInfoWrap wrap) {
        b3(true);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new WatchFileListFragment$cancelTask$1(nodeId, wrap, null), 3, null);
    }
}

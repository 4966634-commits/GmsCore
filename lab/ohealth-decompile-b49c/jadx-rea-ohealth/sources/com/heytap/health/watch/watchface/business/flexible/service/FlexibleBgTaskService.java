package com.heytap.health.watch.watchface.business.flexible.service;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseService;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumInfoExtraData;
import com.heytap.health.watch.watchface.business.flexible.service.FlexibleBgTaskService;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.oplus.aiunit.vision.cc4;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.dp7;
import com.oplus.aiunit.vision.eb4;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.lp7;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.sz3;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.wva;
import com.oplus.aiunit.vision.xmp;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0002\u0010AB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u0015\u0010&\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010\u0015J\u001f\u0010.\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u0010\u0015J\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u00020\u0017H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u0010\u0011R\u0014\u00107\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00106R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0012088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010<R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00109R\u0018\u0010@\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010?¨\u0006B"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleBgTaskService;", "Lcom/heytap/health/base/base/BaseService;", "Lcom/oplus/aiunit/vision/xmp$c;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "resultCode", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/bean/WfStatusBean;", "wfStatusBean", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/bean/WfStatusBean;)V", "Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleProcessingTask;", "task", "c", "(Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleProcessingTask;)V", "n", "", "uniqueId", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleProcessingTask;", "", "k", "()Ljava/util/List;", "", "o", "onStatusCallback", "e", "(Ljava/lang/Object;Lcom/oplus/aiunit/vision/xmp$c;)V", "(Ljava/lang/Object;)V", "onDestroy", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Z", "deviceMac", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", TtmlNode.TAG_P, "Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleRecordParams;", "flexibleRecordParams", "f", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleRecordParams;)V", CmcdData.OBJECT_TYPE_MANIFEST, "extraInfo", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData;", "g", "(Ljava/lang/String;)Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData;", "j", "Landroid/os/IBinder;", "mBinder", "", "Ljava/util/Map;", "mProcessTasks", "Lcom/oplus/aiunit/vision/xmp;", "Lcom/oplus/aiunit/vision/xmp;", "mInstallManager", "mOnStatusListenerMap", "Ljava/lang/String;", "mCurrentTaskDeviceMac", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlexibleBgTaskService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexibleBgTaskService.kt\ncom/heytap/health/watch/watchface/business/flexible/service/FlexibleBgTaskService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n1869#2,2:220\n1869#2,2:222\n*S KotlinDebug\n*F\n+ 1 FlexibleBgTaskService.kt\ncom/heytap/health/watch/watchface/business/flexible/service/FlexibleBgTaskService\n*L\n123#1:220,2\n189#1:222,2\n*E\n"})
/* loaded from: classes2.dex */
public final class FlexibleBgTaskService extends BaseService implements xmp.c {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final IBinder mBinder = new b();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Task> mProcessTasks = new LinkedHashMap();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final xmp mInstallManager;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Map<Object, xmp.c> mOnStatusListenerMap;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String mCurrentTaskDeviceMac;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleBgTaskService$b;", "Landroid/os/Binder;", "<init>", "(Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleBgTaskService;)V", "Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleBgTaskService;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleBgTaskService;", NotificationCompat.CATEGORY_SERVICE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends Binder {
        public b() {
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlexibleBgTaskService getI() {
            return FlexibleBgTaskService.this;
        }
    }

    public FlexibleBgTaskService() {
        xmp xmpVarQ = xmp.Q();
        Intrinsics.checkNotNullExpressionValue(xmpVarQ, "get(...)");
        this.mInstallManager = xmpVarQ;
        this.mOnStatusListenerMap = new LinkedHashMap();
    }

    public static final void d(int i, WfStatusBean wfStatusBean) {
    }

    @Override // com.oplus.aiunit.vision.xmp.c
    public void a(int resultCode, @Nullable WfStatusBean wfStatusBean) {
        Task task;
        hnp.a("FlexibleProcessingTaskService", "[registerInstallListener] has wf installed. resultCode " + resultCode + " wfStatusBean " + wfStatusBean);
        if (wfStatusBean == null || wfStatusBean.getStatus() == 8) {
            hnp.g("FlexibleProcessingTaskService", "not exist wfStatusBean " + wfStatusBean);
            return;
        }
        j(resultCode, wfStatusBean);
        String uniqueId = wfStatusBean.getUniqueId();
        WfInstallExceptionType wfInstallExceptionType = WfInstallExceptionType.NORMAL;
        if ((!(resultCode == wfInstallExceptionType.getValue() && wfStatusBean.getStatus() == 7) && resultCode == wfInstallExceptionType.getValue()) || (task = this.mProcessTasks.get(uniqueId)) == null) {
            return;
        }
        n(task);
        if (resultCode == wfInstallExceptionType.getValue()) {
            p(task);
        }
    }

    public final void c(@NotNull Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        hnp.a("FlexibleProcessingTaskService", "[addProcessTask]  task " + task);
        if (!TextUtils.equals(task.getDeviceMac(), this.mCurrentTaskDeviceMac)) {
            this.mCurrentTaskDeviceMac = task.getDeviceMac();
            h(task.getDeviceMac());
        }
        this.mInstallManager.N(task.getCurrentFavorites(), task.getDownloadInfoBean(), new xmp.c() { // from class: com.oplus.aiunit.vision.vw7
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                FlexibleBgTaskService.d(i, wfStatusBean);
            }
        });
        this.mProcessTasks.put(task.getUniqueId(), task);
    }

    public final void e(@NotNull Object o2, @NotNull xmp.c onStatusCallback) {
        Intrinsics.checkNotNullParameter(o2, "o");
        Intrinsics.checkNotNullParameter(onStatusCallback, "onStatusCallback");
        this.mOnStatusListenerMap.put(o2, onStatusCallback);
    }

    public final void f(String deviceMac, Params flexibleRecordParams) {
        dc4 dc4VarS = eb4.a().s(deviceMac, flexibleRecordParams.getPackageName());
        if (dc4VarS != null) {
            String str = dc4VarS.d;
            lp7.j(str);
            sz3 sz3Var = sz3.a;
            Intrinsics.checkNotNull(str);
            lp7.j(sz3Var.f(str));
            String remark = dc4VarS.i;
            Intrinsics.checkNotNullExpressionValue(remark, "remark");
            List listC = wva.c(g(flexibleRecordParams.getConfigData()).getAlbumPhotoBean().getAllResource(), g(remark).getAlbumPhotoBean().getAllResource());
            Intrinsics.checkNotNull(listC);
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                lp7.j((String) it.next());
            }
        }
    }

    public final AlbumInfoExtraData g(String extraInfo) {
        Object objA = GsonUtil.a(extraInfo, AlbumInfoExtraData.class);
        Intrinsics.checkNotNullExpressionValue(objA, "fromJson(...)");
        return (AlbumInfoExtraData) objA;
    }

    public final void h(String deviceMac) {
        u51 u51VarK = onp.l().k(deviceMac);
        if (u51VarK == null) {
            hnp.g("FlexibleProcessingTaskService", "initWfInstallManager failed,dataManager = null");
            return;
        }
        this.mInstallManager.F0(tkp.a(deviceMac).d1());
        this.mInstallManager.D0(u51VarK.k());
        this.mInstallManager.E(this, this);
    }

    public final boolean i(@NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        return this.mInstallManager.a0(uniqueId);
    }

    public final void j(int resultCode, WfStatusBean wfStatusBean) {
        Iterator<T> it = this.mOnStatusListenerMap.values().iterator();
        while (it.hasNext()) {
            ((xmp.c) it.next()).a(resultCode, wfStatusBean);
        }
    }

    @NotNull
    public final List<Task> k() {
        return CollectionsKt.toList(this.mProcessTasks.values());
    }

    @Nullable
    public final Task l(@NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        return this.mProcessTasks.get(uniqueId);
    }

    public final void m(Task task) {
        dc4 dc4Var = new dc4();
        Params flexibleRecordParams = task.getFlexibleRecordParams();
        dc4Var.a = task.getDeviceMac();
        dc4Var.d = flexibleRecordParams.getPreviewPath();
        dc4Var.c = flexibleRecordParams.getResPath();
        dc4Var.h = flexibleRecordParams.getType();
        dc4Var.b = task.getUniqueId();
        dc4Var.k = flexibleRecordParams.getPackageName();
        dc4Var.i = flexibleRecordParams.getConfigData();
        dc4Var.g = eb4.a().k() - 1;
        hnp.a("FlexibleProcessingTaskService", "recordNewFlexibleWf " + dc4Var);
        eb4.a().r(dc4Var);
    }

    public final void n(@NotNull Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        hnp.a("FlexibleProcessingTaskService", "[removeProcessTask]  task " + task);
        this.mProcessTasks.remove(task.getUniqueId());
    }

    public final void o(@NotNull Object o2) {
        Intrinsics.checkNotNullParameter(o2, "o");
        this.mOnStatusListenerMap.remove(o2);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        return this.mBinder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        hnp.a("FlexibleProcessingTaskService", "[onCreate] ... ");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.mInstallManager.w0(this);
        this.mOnStatusListenerMap.clear();
    }

    public final void p(Task task) {
        hnp.a("FlexibleProcessingTaskService", "updateChanged " + task);
        f(task.getDeviceMac(), task.getFlexibleRecordParams());
        m(task);
        u51 u51VarK = onp.l().k(task.getDeviceMac());
        if (u51VarK != null) {
            String str = u51VarK.n().o() + "/";
            dp7 dp7Var = dp7.a;
            dp7Var.j(str + "/" + task.getFlexibleRecordParams().getPackageName());
            if (ml0.p()) {
                dp7Var.h(task.getFlexibleRecordParams().getResPath());
            }
            cc4.f(u51VarK, task.getUniqueId(), task.getFlexibleRecordParams().getPackageName());
        }
    }
}

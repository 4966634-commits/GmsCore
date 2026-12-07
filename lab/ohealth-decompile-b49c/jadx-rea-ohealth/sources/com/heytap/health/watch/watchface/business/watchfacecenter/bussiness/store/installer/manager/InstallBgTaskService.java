package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseService;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.InstallBgTaskService;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u51;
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
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0002\u0016;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170!¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004J\u0015\u0010,\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010.R \u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00104R \u00106\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00101R\u0018\u00109\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskService;", "Lcom/heytap/health/base/base/BaseService;", "Lcom/oplus/aiunit/vision/xmp$c;", "<init>", "()V", "", "deviceMac", "", "f", "(Ljava/lang/String;)V", "", "resultCode", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/bean/WfStatusBean;", "wfStatusBean", CmcdData.STREAMING_FORMAT_HLS, "(ILcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/bean/WfStatusBean;)V", "onCreate", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;", "task", "onStatusCallback", "c", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;Lcom/oplus/aiunit/vision/xmp$c;)V", "k", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;)V", "uniqueId", "j", "(Ljava/lang/String;)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/List;", "", "o", "e", "(Ljava/lang/Object;Lcom/oplus/aiunit/vision/xmp$c;)V", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Object;)V", "onDestroy", "", "g", "(Ljava/lang/String;)Z", "Landroid/os/IBinder;", "mBinder", "", "Ljava/util/Map;", "mProcessTasks", "Lcom/oplus/aiunit/vision/xmp;", "Lcom/oplus/aiunit/vision/xmp;", "mInstallManager", "mOnStatusListenerMap", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "mCurrentTaskDeviceMac", "n", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstallBgTaskService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstallBgTaskService.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1869#2,2:138\n*S KotlinDebug\n*F\n+ 1 InstallBgTaskService.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskService\n*L\n107#1:138,2\n*E\n"})
/* loaded from: classes2.dex */
public final class InstallBgTaskService extends BaseService implements xmp.c {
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

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskService$b;", "Landroid/os/Binder;", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskService;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskService;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskService;", NotificationCompat.CATEGORY_SERVICE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends Binder {
        public b() {
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InstallBgTaskService getI() {
            return InstallBgTaskService.this;
        }
    }

    public InstallBgTaskService() {
        xmp xmpVarQ = xmp.Q();
        Intrinsics.checkNotNullExpressionValue(xmpVarQ, "get(...)");
        this.mInstallManager = xmpVarQ;
        this.mOnStatusListenerMap = new LinkedHashMap();
    }

    public static final void d(xmp.c cVar, int i, WfStatusBean wfStatusBean) {
        if (cVar != null) {
            cVar.a(i, wfStatusBean);
        }
    }

    private final void f(String deviceMac) {
        u51 u51VarK = onp.l().k(deviceMac);
        if (u51VarK == null) {
            hnp.g("FlexibleBgTaskService", "initWfInstallManager failed,dataManager = null");
            return;
        }
        this.mInstallManager.F0(tkp.a(deviceMac).d1());
        this.mInstallManager.D0(u51VarK.k());
        this.mInstallManager.E(this, this);
    }

    private final void h(int resultCode, WfStatusBean wfStatusBean) {
        Iterator<T> it = this.mOnStatusListenerMap.values().iterator();
        while (it.hasNext()) {
            ((xmp.c) it.next()).a(resultCode, wfStatusBean);
        }
    }

    @Override // com.oplus.aiunit.vision.xmp.c
    public void a(int resultCode, @Nullable WfStatusBean wfStatusBean) {
        Task task;
        hnp.a("FlexibleBgTaskService", "[registerInstallListener] has wf installed. resultCode " + resultCode + " wfStatusBean " + wfStatusBean);
        if (wfStatusBean == null || wfStatusBean.getStatus() == 8) {
            hnp.g("FlexibleBgTaskService", "not exist wfStatusBean " + wfStatusBean);
            return;
        }
        h(resultCode, wfStatusBean);
        String uniqueId = wfStatusBean.getUniqueId();
        WfInstallExceptionType wfInstallExceptionType = WfInstallExceptionType.NORMAL;
        if ((!(resultCode == wfInstallExceptionType.getValue() && wfStatusBean.getStatus() == 7) && resultCode == wfInstallExceptionType.getValue()) || (task = this.mProcessTasks.get(uniqueId)) == null) {
            return;
        }
        k(task);
        if (resultCode == wfInstallExceptionType.getValue()) {
            task.getInstallTaskEventHandler().a(task);
        }
    }

    public final void c(@NotNull Task task, @Nullable final xmp.c onStatusCallback) {
        Intrinsics.checkNotNullParameter(task, "task");
        hnp.a("FlexibleBgTaskService", "[addProcessTask]  task " + task);
        if (!TextUtils.equals(task.getDeviceMac(), this.mCurrentTaskDeviceMac)) {
            this.mCurrentTaskDeviceMac = task.getDeviceMac();
            f(task.getDeviceMac());
        }
        this.mInstallManager.N(task.getCurrentFavorites(), task.getDownloadInfoBean(), new xmp.c() { // from class: com.oplus.aiunit.vision.gca
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                InstallBgTaskService.d(onStatusCallback, i, wfStatusBean);
            }
        });
        this.mProcessTasks.put(task.getUniqueId(), task);
    }

    public final void e(@NotNull Object o2, @NotNull xmp.c onStatusCallback) {
        Intrinsics.checkNotNullParameter(o2, "o");
        Intrinsics.checkNotNullParameter(onStatusCallback, "onStatusCallback");
        this.mOnStatusListenerMap.put(o2, onStatusCallback);
    }

    public final boolean g(@NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        return this.mInstallManager.a0(uniqueId);
    }

    @NotNull
    public final List<Task> i() {
        return CollectionsKt.toList(this.mProcessTasks.values());
    }

    @Nullable
    public final Task j(@NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        return this.mProcessTasks.get(uniqueId);
    }

    public final void k(@NotNull Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        hnp.a("FlexibleBgTaskService", "[removeProcessTask]  task " + task);
        this.mProcessTasks.remove(task.getUniqueId());
    }

    public final void l(@NotNull Object o2) {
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
        hnp.a("FlexibleBgTaskService", "[onCreate] ... ");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.mInstallManager.w0(this);
        this.mOnStatusListenerMap.clear();
    }
}

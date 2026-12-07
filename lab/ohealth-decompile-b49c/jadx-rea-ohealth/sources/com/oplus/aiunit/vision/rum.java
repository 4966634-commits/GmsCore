package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.Task;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallRecordParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/rum;", "Lcom/oplus/aiunit/vision/oca;", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallRecordParams;", "recordParams", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallRecordParams;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;", "task", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;)V", "e", "d", "c", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallRecordParams;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallRecordParams;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class rum extends oca {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TemplateInstallRecordParams recordParams;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ String i;
        public final /* synthetic */ boolean j;

        public b(String str, boolean z) {
            this.i = str;
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            enh.q(this.i, this.j);
            hnp.d("TemplateInstallEventHandler", "syncWristFreeScreenOn success wfUniqueId=" + this.i);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ String i;

        public c(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable err) {
            Intrinsics.checkNotNullParameter(err, "err");
            hnp.g("TemplateInstallEventHandler", "syncWristFreeScreenOn fail wfUniqueId=" + this.i + " err=" + err.getMessage());
        }
    }

    public rum(@NotNull TemplateInstallRecordParams recordParams) {
        Intrinsics.checkNotNullParameter(recordParams, "recordParams");
        this.recordParams = recordParams;
    }

    @Override // com.oplus.aiunit.vision.oca
    public void a(@NotNull Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        hnp.a("TemplateInstallEventHandler", "template updateChanged task=" + task);
        c(task);
        d(task);
        u51 u51VarK = onp.l().k(task.getDeviceMac());
        if (u51VarK != null) {
            cc4.f(u51VarK, task.getUniqueId(), this.recordParams.getPackageName());
        }
        e(task);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplateInstallRecordParams getRecordParams() {
        return this.recordParams;
    }

    public final void c(Task task) {
        dc4 dc4Var = new dc4();
        dc4Var.a = task.getDeviceMac();
        dc4Var.d = this.recordParams.getPreviewPath();
        dc4Var.c = this.recordParams.getResPath();
        dc4Var.h = this.recordParams.getType();
        dc4Var.b = BaseWatchFaceBean.generateWfUnique(this.recordParams.getPackageName());
        dc4Var.k = this.recordParams.getPackageName();
        dc4Var.i = this.recordParams.getConfigData();
        dc4Var.g = eb4.a().k() - 1;
        dc4Var.l = this.recordParams.isLinkageTemplate();
        eb4.a().r(dc4Var);
    }

    public final void d(Task task) {
        xum.e(task.getDeviceMac(), System.currentTimeMillis());
        xum.g(task.getDeviceMac(), this.recordParams.getPreviewPath());
        hnp.d("TemplateInstallEventHandler", "recordLastInstallStatus mac=" + d7b.a(task.getDeviceMac()) + ", previewPath=" + this.recordParams.getPreviewPath());
    }

    public final void e(Task task) {
        String deviceMac = task.getDeviceMac();
        if (deviceMac == null || StringsKt.isBlank(deviceMac)) {
            hnp.g("TemplateInstallEventHandler", "syncWristFreeScreenOn skip: empty mac");
            return;
        }
        if (!tkp.a(deviceMac).Y2()) {
            hnp.a("TemplateInstallEventHandler", "syncWristFreeScreenOn skip: device not support");
            return;
        }
        String uniqueId = task.getUniqueId();
        if (uniqueId == null || StringsKt.isBlank(uniqueId)) {
            hnp.g("TemplateInstallEventHandler", "syncWristFreeScreenOn skip: empty uniqueId");
            return;
        }
        boolean zJ = enh.j(uniqueId);
        hnp.d("TemplateInstallEventHandler", "syncWristFreeScreenOn send wfUniqueId=" + uniqueId + " isOn=" + zJ);
        iop.E(uniqueId, zJ).y(mqh.d()).b(new b(uniqueId, zJ), new c(uniqueId));
    }
}

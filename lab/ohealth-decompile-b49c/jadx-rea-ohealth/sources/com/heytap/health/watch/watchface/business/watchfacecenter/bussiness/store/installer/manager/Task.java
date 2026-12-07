package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.oca;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JH\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010/R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00100\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;", "Ljava/io/Serializable;", "", "uniqueId", "deviceMac", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/bean/WfDownloadInfoBean;", "downloadInfoBean", "Lcom/oplus/aiunit/vision/oca;", "installTaskEventHandler", "", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "currentFavorites", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/bean/WfDownloadInfoBean;Lcom/oplus/aiunit/vision/oca;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "()Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/bean/WfDownloadInfoBean;", "component4", "()Lcom/oplus/aiunit/vision/oca;", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/bean/WfDownloadInfoBean;Lcom/oplus/aiunit/vision/oca;Ljava/util/List;)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUniqueId", "setUniqueId", "(Ljava/lang/String;)V", "getDeviceMac", "setDeviceMac", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/bean/WfDownloadInfoBean;", "getDownloadInfoBean", "setDownloadInfoBean", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/bean/WfDownloadInfoBean;)V", "Lcom/oplus/aiunit/vision/oca;", "getInstallTaskEventHandler", "setInstallTaskEventHandler", "(Lcom/oplus/aiunit/vision/oca;)V", "Ljava/util/List;", "getCurrentFavorites", "setCurrentFavorites", "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.InstallProcessingTask, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class Task implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private List<? extends BaseWatchFaceBean> currentFavorites;

    @NotNull
    private String deviceMac;

    @NotNull
    private WfDownloadInfoBean downloadInfoBean;

    @NotNull
    private oca installTaskEventHandler;

    @NotNull
    private String uniqueId;

    public Task(@NotNull String uniqueId, @NotNull String deviceMac, @NotNull WfDownloadInfoBean downloadInfoBean, @NotNull oca installTaskEventHandler, @NotNull List<? extends BaseWatchFaceBean> currentFavorites) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(downloadInfoBean, "downloadInfoBean");
        Intrinsics.checkNotNullParameter(installTaskEventHandler, "installTaskEventHandler");
        Intrinsics.checkNotNullParameter(currentFavorites, "currentFavorites");
        this.uniqueId = uniqueId;
        this.deviceMac = deviceMac;
        this.downloadInfoBean = downloadInfoBean;
        this.installTaskEventHandler = installTaskEventHandler;
        this.currentFavorites = currentFavorites;
    }

    public static /* synthetic */ Task copy$default(Task task, String str, String str2, WfDownloadInfoBean wfDownloadInfoBean, oca ocaVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = task.uniqueId;
        }
        if ((i & 2) != 0) {
            str2 = task.deviceMac;
        }
        if ((i & 4) != 0) {
            wfDownloadInfoBean = task.downloadInfoBean;
        }
        if ((i & 8) != 0) {
            ocaVar = task.installTaskEventHandler;
        }
        if ((i & 16) != 0) {
            list = task.currentFavorites;
        }
        List list2 = list;
        WfDownloadInfoBean wfDownloadInfoBean2 = wfDownloadInfoBean;
        return task.copy(str, str2, wfDownloadInfoBean2, ocaVar, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final WfDownloadInfoBean getDownloadInfoBean() {
        return this.downloadInfoBean;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final oca getInstallTaskEventHandler() {
        return this.installTaskEventHandler;
    }

    @NotNull
    public final List<BaseWatchFaceBean> component5() {
        return this.currentFavorites;
    }

    @NotNull
    public final Task copy(@NotNull String uniqueId, @NotNull String deviceMac, @NotNull WfDownloadInfoBean downloadInfoBean, @NotNull oca installTaskEventHandler, @NotNull List<? extends BaseWatchFaceBean> currentFavorites) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(downloadInfoBean, "downloadInfoBean");
        Intrinsics.checkNotNullParameter(installTaskEventHandler, "installTaskEventHandler");
        Intrinsics.checkNotNullParameter(currentFavorites, "currentFavorites");
        return new Task(uniqueId, deviceMac, downloadInfoBean, installTaskEventHandler, currentFavorites);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Task)) {
            return false;
        }
        Task task = (Task) other;
        return Intrinsics.areEqual(this.uniqueId, task.uniqueId) && Intrinsics.areEqual(this.deviceMac, task.deviceMac) && Intrinsics.areEqual(this.downloadInfoBean, task.downloadInfoBean) && Intrinsics.areEqual(this.installTaskEventHandler, task.installTaskEventHandler) && Intrinsics.areEqual(this.currentFavorites, task.currentFavorites);
    }

    @NotNull
    public final List<BaseWatchFaceBean> getCurrentFavorites() {
        return this.currentFavorites;
    }

    @NotNull
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @NotNull
    public final WfDownloadInfoBean getDownloadInfoBean() {
        return this.downloadInfoBean;
    }

    @NotNull
    public final oca getInstallTaskEventHandler() {
        return this.installTaskEventHandler;
    }

    @NotNull
    public final String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        return (((((((this.uniqueId.hashCode() * 31) + this.deviceMac.hashCode()) * 31) + this.downloadInfoBean.hashCode()) * 31) + this.installTaskEventHandler.hashCode()) * 31) + this.currentFavorites.hashCode();
    }

    public final void setCurrentFavorites(@NotNull List<? extends BaseWatchFaceBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.currentFavorites = list;
    }

    public final void setDeviceMac(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceMac = str;
    }

    public final void setDownloadInfoBean(@NotNull WfDownloadInfoBean wfDownloadInfoBean) {
        Intrinsics.checkNotNullParameter(wfDownloadInfoBean, "<set-?>");
        this.downloadInfoBean = wfDownloadInfoBean;
    }

    public final void setInstallTaskEventHandler(@NotNull oca ocaVar) {
        Intrinsics.checkNotNullParameter(ocaVar, "<set-?>");
        this.installTaskEventHandler = ocaVar;
    }

    public final void setUniqueId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueId = str;
    }

    @NotNull
    public String toString() {
        return "Task(downloadInfoBean=" + this.downloadInfoBean + ", installTaskEventHandler=" + this.installTaskEventHandler + ", currentFavorites=" + this.currentFavorites + ")";
    }

    public /* synthetic */ Task(String str, String str2, WfDownloadInfoBean wfDownloadInfoBean, oca ocaVar, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, wfDownloadInfoBean, ocaVar, (i & 16) != 0 ? new ArrayList() : list);
    }
}

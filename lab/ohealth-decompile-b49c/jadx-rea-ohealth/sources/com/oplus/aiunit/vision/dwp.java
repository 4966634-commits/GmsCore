package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.nq5;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00110\u001cj\b\u0012\u0004\u0012\u00020\u0011`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/dwp;", "", "Lcom/oplus/aiunit/vision/mq5;", "deviceAppListChangeListener", "", IDeviceEvent.FLAG_MAC, "<init>", "(Lcom/oplus/aiunit/vision/mq5;Ljava/lang/String;)V", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "appListBean", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lcom/oplus/aiunit/vision/mq5;", "b", "()Lcom/oplus/aiunit/vision/mq5;", "Ljava/lang/String;", "getMac", "()Ljava/lang/String;", "c", "TAG", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "d", "Ljava/util/LinkedHashSet;", "appIds", "Ljava/util/LinkedList;", "Lcom/oplus/aiunit/vision/nq5;", "e", "Ljava/util/LinkedList;", "preStatusList", "f", "currStatusList", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWrapperDeviceAppListChangeListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WrapperDeviceAppListChangeListener.kt\ncom/heytap/health/devicemanager/client/listener/WrapperDeviceAppListChangeListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1869#2,2:89\n1869#2,2:91\n*S KotlinDebug\n*F\n+ 1 WrapperDeviceAppListChangeListener.kt\ncom/heytap/health/devicemanager/client/listener/WrapperDeviceAppListChangeListener\n*L\n33#1:89,2\n51#1:91,2\n*E\n"})
/* loaded from: classes10.dex */
public final class dwp {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final mq5 deviceAppListChangeListener;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String mac;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashSet<Integer> appIds;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<nq5> preStatusList;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<nq5> currStatusList;

    public dwp(@NotNull mq5 deviceAppListChangeListener, @NotNull String mac) {
        Intrinsics.checkNotNullParameter(deviceAppListChangeListener, "deviceAppListChangeListener");
        Intrinsics.checkNotNullParameter(mac, "mac");
        this.deviceAppListChangeListener = deviceAppListChangeListener;
        this.mac = mac;
        this.TAG = "WrapperDeviceAppListChangeListener";
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
        this.appIds = linkedHashSet;
        this.currStatusList = new LinkedList<>();
        deviceAppListChangeListener.m5(linkedHashSet);
        LinkedList<nq5> linkedList = new LinkedList<>();
        Iterator<T> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((Number) it.next()).intValue();
            linkedList.add(nq5.d.c);
        }
        this.preStatusList = linkedList;
    }

    public final void a(@NotNull AppListBean appListBean) {
        Intrinsics.checkNotNullParameter(appListBean, "appListBean");
        if (this.mac.length() > 0 && !Intrinsics.areEqual(appListBean.getMac(), this.mac)) {
            gp4.d(this.TAG, "appListChange mac not equals,filter any:" + this.deviceAppListChangeListener + Consistents.CONTACT_DOS + appListBean);
            return;
        }
        if (this.appIds.isEmpty()) {
            gp4.d(this.TAG, "observeAppIds is empty any:" + this.deviceAppListChangeListener + Consistents.CONTACT_DOS + appListBean);
            this.deviceAppListChangeListener.appListChange(appListBean);
            return;
        }
        LinkedList<nq5> linkedList = this.currStatusList;
        linkedList.clear();
        Iterator<T> it = this.appIds.iterator();
        while (it.hasNext()) {
            linkedList.add(appListBean.getInstallAppSet().contains(Integer.valueOf(((Number) it.next()).intValue())) ? nq5.b.c : nq5.c.c);
        }
        boolean zAreEqual = Intrinsics.areEqual(this.currStatusList, this.preStatusList);
        gp4.d(this.TAG, "observeAppIds:" + this.appIds + " preStatue:" + this.preStatusList + " currStatue:" + this.currStatusList + " equals:" + zAreEqual + " any:" + this.deviceAppListChangeListener + Consistents.CONTACT_DOS + appListBean);
        if (zAreEqual) {
            return;
        }
        LinkedList<nq5> linkedList2 = this.preStatusList;
        linkedList2.clear();
        linkedList2.addAll(this.currStatusList);
        this.deviceAppListChangeListener.appListChange(appListBean);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final mq5 getDeviceAppListChangeListener() {
        return this.deviceAppListChangeListener;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(dwp.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.listener.WrapperDeviceAppListChangeListener");
        return Intrinsics.areEqual(this.deviceAppListChangeListener, ((dwp) other).deviceAppListChangeListener);
    }

    public int hashCode() {
        return this.deviceAppListChangeListener.hashCode();
    }

    public /* synthetic */ dwp(mq5 mq5Var, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mq5Var, (i & 2) != 0 ? "" : str);
    }
}

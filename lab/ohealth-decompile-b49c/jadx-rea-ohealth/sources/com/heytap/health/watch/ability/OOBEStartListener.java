package com.heytap.health.watch.ability;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.i46;
import com.oplus.aiunit.vision.k46;
import com.oplus.aiunit.vision.lo4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0003H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016R3\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watch/ability/OOBEStartListener;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "Lcom/oplus/aiunit/vision/i46;", "", "<init>", "()V", "oobeStatusBean", "", "c", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;)V", "", IDeviceEvent.FLAG_MAC, "", "isReset", "isOobeFinish", "b", "(Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "deviceStatusCallback", "d", "(Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;Lcom/oplus/aiunit/vision/i46;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "k", "Lkotlin/jvm/functions/Function1;", "mOnOOBEStartListener", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class OOBEStartListener implements Observer<OobeStatusBean>, i46 {

    @NotNull
    public static final OOBEStartListener j;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public static Function1<? super String, Unit> mOnOOBEStartListener;
    public static final int l;
    public final /* synthetic */ k46 i = new k46();

    static {
        OOBEStartListener oOBEStartListener = new OOBEStartListener();
        j = oOBEStartListener;
        lo4.devicePrimary.nodeApi.c().observeForever(oOBEStartListener);
        l = 8;
    }

    private OOBEStartListener() {
    }

    @Override // com.oplus.aiunit.vision.i46
    public void a(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        hnp.a("OOBEStartListener", "onDisconnect mac " + d7b.a(mac));
    }

    @Override // com.oplus.aiunit.vision.i46
    public void b(@NotNull String mac, boolean isReset, boolean isOobeFinish) {
        Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(mac, "mac");
        hnp.a("OOBEStartListener", "onConnect mac " + d7b.a(mac) + " isReset " + isReset + " isOobeFinish " + isOobeFinish);
        if (!isReset || isOobeFinish || (function1 = mOnOOBEStartListener) == null) {
            return;
        }
        function1.invoke(mac);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull OobeStatusBean oobeStatusBean) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        d(oobeStatusBean, this);
    }

    public void d(@NotNull OobeStatusBean oobeStatusBean, @NotNull i46 deviceStatusCallback) {
        Intrinsics.checkNotNullParameter(oobeStatusBean, "oobeStatusBean");
        Intrinsics.checkNotNullParameter(deviceStatusCallback, "deviceStatusCallback");
        this.i.c(oobeStatusBean, deviceStatusCallback);
    }
}

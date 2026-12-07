package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.LottieAnimationView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\u0014R\u0017\u0010%\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\u0014¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/ju;", "Lcom/oplus/aiunit/vision/k61;", "", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "Lcom/oplus/aiunit/vision/w07;", "type", "", "K", "(Lcom/oplus/aiunit/vision/w07;)Z", "Lcom/oplus/aiunit/vision/frg;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/oplus/aiunit/vision/w07;)Lcom/oplus/aiunit/vision/frg;", "Landroid/graphics/Rect;", "P", "()Landroid/graphics/Rect;", "", UserInfo.SEX_OTHER, "()I", "r", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "j", "Landroid/view/View;", "itemView", "J", "(Landroid/view/View;)V", "data", "F0", "(Lkotlin/Unit;)V", "I", "getPadding_startend", "padding_startend", CmcdData.STREAMING_FORMAT_SS, "getPadding_top", "padding_top", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ju extends k61<Unit> {

    /* renamed from: r, reason: from kotlin metadata */
    public final int padding_startend;

    /* renamed from: s, reason: from kotlin metadata */
    public final int padding_top;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju(@NotNull DeviceTabAdapterController controller) {
        super("AddDeviceItem", controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.padding_startend = jf8.a().getResources().getDimensionPixelOffset(com.heytap.health.device_settings.impl.R$dimen.device_settings_start_end_padding);
        this.padding_top = oth.a(jf8.a(), 12.0f);
    }

    public static final void G0(ju juVar, View view) {
        vzd.a.H(juVar.o());
    }

    public static final void H0(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.v();
    }

    @Override // com.oplus.aiunit.vision.ow7
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public void I(@NotNull Unit data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void J(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.findViewById(com.heytap.health.device_settings.impl.R$id.tv_add_device_button).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ju.G0(this.i, view);
            }
        });
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) itemView.findViewById(com.heytap.health.device_settings.impl.R$id.iv_device_illustration);
        lottieAnimationView.post(new Runnable() { // from class: com.oplus.aiunit.vision.iu
            @Override // java.lang.Runnable
            public final void run() {
                ju.H0(lottieAnimationView);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ow7
    public boolean K(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (super.K(type)) {
            return true;
        }
        return q0();
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int O() {
        return com.heytap.health.device_settings.impl.R$layout.device_settings_tab_add_device_item_layout;
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public Rect P() {
        int i = this.padding_startend;
        int i2 = this.padding_top;
        return new Rect(i, i2, i, i2);
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public frg V(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Z(Unit.INSTANCE);
        return super.V(type);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void i() {
        super.i();
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void j() {
        super.j();
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int r() {
        return 1;
    }
}

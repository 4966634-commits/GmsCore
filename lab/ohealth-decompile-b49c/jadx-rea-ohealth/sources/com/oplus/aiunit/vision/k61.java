package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.device.tab.view.DeviceTabConstraintLayout;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.ow7;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001aH\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0004¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\"H\u0004¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0004¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0004¢\u0006\u0004\b(\u0010'J\u0019\u0010*\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010\u0015H\u0004¢\u0006\u0004\b*\u0010+J \u0010.\u001a\u00020-2\u000e\u0010,\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0096\u0002¢\u0006\u0004\b.\u0010/J%\u00104\u001a\u00020\t2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u00103\u001a\u000200¢\u0006\u0004\b4\u00105R\u0014\u00108\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/oplus/aiunit/vision/k61;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/ow7;", "Lcom/oplus/aiunit/vision/gs5;", "", "tag", "controller", "<init>", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/gs5;)V", "", "B0", "()V", "A0", "C0", "t0", "u0", "s0", IDeviceEvent.FLAG_MAC, "model", "v0", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "Landroid/os/Bundle;", "k0", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Landroid/os/Bundle;", "Lcom/oplus/aiunit/vision/d61;", "m0", "()Lcom/oplus/aiunit/vision/d61;", "n0", "()Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/oplus/aiunit/vision/xq5;", "o0", "()Lcom/oplus/aiunit/vision/xq5;", "", "j0", "()Ljava/util/List;", "", "r0", "()Z", "q0", "data", "h0", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Z", Vo2MaxRecord.MeasurementMethod.OTHER, "", "i0", "(Lcom/oplus/aiunit/vision/ow7;)I", "Landroid/view/View;", "itemView", "dividerStartView", "dividerEndView", "x0", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "o", "I", "dp14", TtmlNode.TAG_P, "dp16", "Landroid/graphics/Paint;", "q", "Lkotlin/Lazy;", "p0", "()Landroid/graphics/Paint;", "paint", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseDeviceTabItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDeviceTabItem.kt\ncom/heytap/health/device/tab/itemview/base/BaseDeviceTabItem\n+ 2 SparseIntArray.kt\nandroidx/core/util/SparseIntArrayKt\n*L\n1#1,208:1\n27#2:209\n27#2:210\n*S KotlinDebug\n*F\n+ 1 BaseDeviceTabItem.kt\ncom/heytap/health/device/tab/itemview/base/BaseDeviceTabItem\n*L\n142#1:209\n145#1:210\n*E\n"})
/* loaded from: classes10.dex */
public abstract class k61<T> extends ow7<T, gs5> {

    /* renamed from: o, reason: from kotlin metadata */
    public final int dp14;

    /* renamed from: p, reason: from kotlin metadata */
    public final int dp16;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy paint;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/k61$a", "Lcom/heytap/health/device/tab/view/DeviceTabConstraintLayout$a;", "Landroid/graphics/Canvas;", "canvas", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Canvas;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements DeviceTabConstraintLayout.a {
        public final /* synthetic */ View a;
        public final /* synthetic */ View b;
        public final /* synthetic */ View c;
        public final /* synthetic */ k61<T> d;

        public a(View view, View view2, View view3, k61<T> k61Var) {
            this.a = view;
            this.b = view2;
            this.c = view3;
            this.d = k61Var;
        }

        @Override // com.heytap.health.device.tab.view.DeviceTabConstraintLayout.a
        public void a(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            canvas.drawLine(this.a.getLeft(), ((DeviceTabConstraintLayout) this.b).getHeight(), this.c.getRight(), ((DeviceTabConstraintLayout) this.b).getHeight(), this.d.p0());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k61(@NotNull String tag, @NotNull final gs5 controller) {
        super(tag, controller);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.dp14 = oth.a(o(), 14.0f);
        this.dp16 = oth.a(o(), 16.0f);
        this.paint = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.g61
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return k61.w0(controller);
            }
        });
    }

    public static final boolean l0(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Paint p0() {
        return (Paint) this.paint.getValue();
    }

    public static final Paint w0(gs5 gs5Var) {
        Paint paint = new Paint();
        paint.setColor(zb2.a(gs5Var.getContext(), com.support.appcompat.R$attr.couiColorDivider));
        paint.setStrokeWidth(gs5Var.getContext().getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.coui_list_divider_height));
        return paint;
    }

    public static final boolean y0(k61 k61Var, ow7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ow7.FlexItemMetadata metadata = it.getMetadata();
        String group = metadata != null ? metadata.getGroup() : null;
        ow7.FlexItemMetadata metadata2 = k61Var.getMetadata();
        return Intrinsics.areEqual(group, metadata2 != null ? metadata2.getGroup() : null);
    }

    public static final boolean z0(k61 k61Var, ow7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ow7.FlexItemMetadata metadata = it.getMetadata();
        String group = metadata != null ? metadata.getGroup() : null;
        ow7.FlexItemMetadata metadata2 = k61Var.getMetadata();
        return Intrinsics.areEqual(group, metadata2 != null ? metadata2.getGroup() : null);
    }

    public void A0() {
    }

    public void B0() {
    }

    public void C0() {
    }

    public final boolean h0(@Nullable UserDeviceInfo data) {
        return p().e(data);
    }

    @Override // java.lang.Comparable
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull ow7<?, ?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        xx5 xx5Var = xx5.a;
        if (xx5Var.b().indexOfKey(r()) < 0) {
            return 1;
        }
        if (xx5Var.b().indexOfKey(other.r()) >= 0) {
            return xx5Var.b().get(r()) - xx5Var.b().get(other.r());
        }
        return -1;
    }

    @NotNull
    public final List<UserDeviceInfo> j0() {
        return p().n();
    }

    @NotNull
    public Bundle k0(@NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        if (((Boolean) ur5.e(deviceInfo.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.h61
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(k61.l0((DeviceModel) obj));
            }
        })).booleanValue()) {
            Bundle bundle = new Bundle();
            bundle.putString("settingsDeviceMac", deviceInfo.getMac());
            bundle.putString("settingsDeviceMacType", deviceInfo.getModel());
            bundle.putString("settingsDeviceMacVersion", deviceInfo.getFirmwareVersion());
            bundle.putInt("band_device_bt_status", deviceInfo.getConnectionState());
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("settingsDeviceMac", deviceInfo.getDeviceUniqueId());
        bundle2.putString("settingsDeviceBleMac", deviceInfo.getBleMac());
        bundle2.putString("settingsDeviceName", deviceInfo.getDeviceName());
        bundle2.putString("settingsDeviceMacType", deviceInfo.getModel());
        bundle2.putString("settingsDeviceMacVersion", deviceInfo.getFirmwareVersion());
        bundle2.putInt("band_device_bt_status", deviceInfo.getConnectionState());
        bundle2.putString("settingsDeviceOtaVersion", deviceInfo.getOtaVersion());
        bundle2.putString("settingsDeviceImei", deviceInfo.getImei());
        bundle2.putString("settingsDeviceSn", deviceInfo.getDeviceSn());
        return bundle2;
    }

    @Nullable
    public final d61<?> m0() {
        return p().g();
    }

    @Nullable
    public final UserDeviceInfo n0() {
        return p().d();
    }

    @Nullable
    public final xq5 o0() {
        return p().t();
    }

    public final boolean q0() {
        return p().r();
    }

    public final boolean r0() {
        return p().l();
    }

    public void s0() {
    }

    public void t0() {
    }

    public void u0() {
    }

    public void v0(@NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public final void x0(@NotNull View itemView, @NotNull View dividerStartView, @NotNull View dividerEndView) {
        int i;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(dividerStartView, "dividerStartView");
        Intrinsics.checkNotNullParameter(dividerEndView, "dividerEndView");
        boolean zM = M(r(), new Function1() { // from class: com.oplus.aiunit.vision.i61
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(k61.y0(this.i, (ow7) obj));
            }
        });
        boolean zN = N(r(), new Function1() { // from class: com.oplus.aiunit.vision.j61
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(k61.z0(this.i, (ow7) obj));
            }
        });
        boolean z = false;
        if (zM && zN) {
            i = com.heytap.health.device_settings.impl.R$drawable.device_settings_prominent_bg_allradius;
        } else {
            if (zM) {
                i = com.heytap.health.device_settings.impl.R$drawable.device_settings_prominent_bg_topradius;
            } else if (zN) {
                i = com.heytap.health.device_settings.impl.R$drawable.device_settings_prominent_bg_bottomradius;
            } else {
                i = com.heytap.health.device_settings.impl.R$drawable.device_settings_prominent_bg;
            }
            z = true;
        }
        Drawable drawable = AppCompatResources.getDrawable(o(), i);
        itemView.setBackground(drawable != null ? drawable.mutate() : null);
        if (itemView instanceof DeviceTabConstraintLayout) {
            if (z) {
                ((DeviceTabConstraintLayout) itemView).setOnDrawForegroundCallback(new a(dividerStartView, itemView, dividerEndView, this));
            } else {
                ((DeviceTabConstraintLayout) itemView).setOnDrawForegroundCallback(null);
            }
        }
    }
}

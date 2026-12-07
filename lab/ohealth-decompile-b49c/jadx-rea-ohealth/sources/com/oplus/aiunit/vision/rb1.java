package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0015¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010!\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010#\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010%\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0014\u0010'\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0014\u0010)\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u0014\u0010+\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001cR\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010?\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b<\u0010.\u001a\u0004\b=\u00100\"\u0004\b>\u00102R\"\u0010E\u001a\u00020\u000f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010\u0013¨\u0006F"}, d2 = {"Lcom/oplus/aiunit/vision/rb1;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/health/device/tab/itemview/wearable/a;", "", "tag", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Ljava/lang/String;Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "", UserInfo.SEX_OTHER, "()I", "Landroid/graphics/Rect;", "P", "()Landroid/graphics/Rect;", "Landroid/view/View;", "itemView", "", "J", "(Landroid/view/View;)V", "J0", "()V", "Lcom/oplus/aiunit/vision/w07;", "type", "", "K", "(Lcom/oplus/aiunit/vision/w07;)Z", "r", "I", "padding_startend", CmcdData.STREAMING_FORMAT_SS, "dp8", "t", "dp12", "u", "dp20", "v", "dp14", "w", "dp16", "x", "dp64", "y", "dp50", "Landroid/widget/TextView;", "z", "Landroid/widget/TextView;", "H0", "()Landroid/widget/TextView;", "M0", "(Landroid/widget/TextView;)V", "mTvValue", "Landroid/widget/ImageView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/widget/ImageView;", "F0", "()Landroid/widget/ImageView;", "K0", "(Landroid/widget/ImageView;)V", "mIvIcon", "B", "G0", "L0", "mTvRight", "C", "Landroid/view/View;", "I0", "()Landroid/view/View;", "N0", "mViewPoint", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseMenuItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseMenuItem.kt\ncom/heytap/health/device/tab/itemview/wearable/menu/BaseMenuItem\n+ 2 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt\n*L\n1#1,88:1\n47#2,2:89\n*S KotlinDebug\n*F\n+ 1 BaseMenuItem.kt\ncom/heytap/health/device/tab/itemview/wearable/menu/BaseMenuItem\n*L\n62#1:89,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class rb1<T> extends com.heytap.health.device.tab.itemview.wearable.a<T> {

    /* renamed from: A, reason: from kotlin metadata */
    public ImageView mIvIcon;

    /* renamed from: B, reason: from kotlin metadata */
    public TextView mTvRight;

    /* renamed from: C, reason: from kotlin metadata */
    public View mViewPoint;

    /* renamed from: r, reason: from kotlin metadata */
    public final int padding_startend;

    /* renamed from: s, reason: from kotlin metadata */
    public final int dp8;

    /* renamed from: t, reason: from kotlin metadata */
    public final int dp12;

    /* renamed from: u, reason: from kotlin metadata */
    public final int dp20;

    /* renamed from: v, reason: from kotlin metadata */
    public final int dp14;

    /* renamed from: w, reason: from kotlin metadata */
    public final int dp16;

    /* renamed from: x, reason: from kotlin metadata */
    public final int dp64;

    /* renamed from: y, reason: from kotlin metadata */
    public final int dp50;

    /* renamed from: z, reason: from kotlin metadata */
    public TextView mTvValue;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 BaseMenuItem.kt\ncom/heytap/health/device/tab/itemview/wearable/menu/BaseMenuItem\n*L\n1#1,71:1\n63#2,11:72\n*E\n"})
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            String string = StringsKt.trim((CharSequence) rb1.this.H0().getText().toString()).toString();
            rb1 rb1Var = rb1.this;
            u1o.e(rb1.this.o0(), 5, string, rb1Var.C(rb1Var.r()), -1);
            rb1.this.J0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb1(@NotNull String tag, @NotNull DeviceTabAdapterController controller) {
        super(tag, controller);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.padding_startend = jf8.a().getResources().getDimensionPixelOffset(com.heytap.health.device_settings.impl.R$dimen.device_settings_start_end_padding);
        this.dp8 = oth.a(o(), 8.0f);
        this.dp12 = oth.a(o(), 12.0f);
        this.dp20 = oth.a(o(), 20.0f);
        this.dp14 = oth.a(o(), 14.0f);
        this.dp16 = oth.a(o(), 16.0f);
        this.dp64 = oth.a(o(), 64.0f);
        this.dp50 = oth.a(o(), 52.0f);
    }

    @NotNull
    public final ImageView F0() {
        ImageView imageView = this.mIvIcon;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIvIcon");
        return null;
    }

    @NotNull
    public final TextView G0() {
        TextView textView = this.mTvRight;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTvRight");
        return null;
    }

    @NotNull
    public final TextView H0() {
        TextView textView = this.mTvValue;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTvValue");
        return null;
    }

    @NotNull
    public final View I0() {
        View view = this.mViewPoint;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewPoint");
        return null;
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void J(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(com.heytap.health.device_settings.impl.R$id.tv_prominent_vaule);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        M0((TextView) viewFindViewById);
        View viewFindViewById2 = itemView.findViewById(com.heytap.health.device_settings.impl.R$id.iv_prominent_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        K0((ImageView) viewFindViewById2);
        ml0.v(F0(), false);
        View viewFindViewById3 = itemView.findViewById(com.heytap.health.device_settings.impl.R$id.tv_device_more_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        L0((TextView) viewFindViewById3);
        View viewFindViewById4 = itemView.findViewById(com.heytap.health.device_settings.impl.R$id.iv_device_more_point);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        N0(viewFindViewById4);
        F0().setAlpha(1.0f);
        G0().setText("");
        blo.a(itemView, new a());
    }

    public abstract void J0();

    @Override // com.heytap.health.device.tab.itemview.wearable.a, com.oplus.aiunit.vision.ow7
    @CallSuper
    public boolean K(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return super.K(type) || !p().p(n0()).get(r());
    }

    public final void K0(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.mIvIcon = imageView;
    }

    public final void L0(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mTvRight = textView;
    }

    public final void M0(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mTvValue = textView;
    }

    public final void N0(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mViewPoint = view;
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int O() {
        return com.heytap.health.device_settings.impl.R$layout.device_settings_viewholder_prominent;
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public Rect P() {
        int i = this.padding_startend;
        return new Rect(i, 0, i, 0);
    }
}

package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.qkp;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u51;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 72\u00020\u0001:\u0001 B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/WatchFaceView2;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "setWatchFaceBackground", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Landroid/view/ViewGroup;", "getVideoContainer", "()Landroid/view/ViewGroup;", "c", "()V", "f", "setWatchFaceInfo", "Landroid/graphics/Bitmap;", "bitmap", "setWatchFaceImage", "(Landroid/graphics/Bitmap;)V", "d", "e", "b", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)I", "", "dp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)I", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "mIvWatchFaceBackground", "Lcom/heytap/health/base/view/RoundedImageView;", "j", "Lcom/heytap/health/base/view/RoundedImageView;", "mIvWatchFaceImage", "Landroid/widget/RelativeLayout;", "k", "Landroid/widget/RelativeLayout;", "mVideoContainerView", CmcdData.STREAM_TYPE_LIVE, "I", "mWatchFaceWidth", CmcdData.OBJECT_TYPE_MANIFEST, "mWatchFaceHeight", "", "n", "Z", "mIsScreenOvalShape", "o", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WatchFaceView2 extends FrameLayout {
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ImageView mIvWatchFaceBackground;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final RoundedImageView mIvWatchFaceImage;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final RelativeLayout mVideoContainerView;

    /* renamed from: l, reason: from kotlin metadata */
    public int mWatchFaceWidth;

    /* renamed from: m, reason: from kotlin metadata */
    public int mWatchFaceHeight;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean mIsScreenOvalShape;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/WatchFaceView2$b", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            float width = view.getWidth() / 2;
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), width);
            hnp.a("WatchFaceView2", "setRoundRect radius " + width);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WatchFaceView2(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setWatchFaceBackground(Proto.DeviceInfo deviceInfo) {
        u51 u51VarJ = onp.l().j(deviceInfo);
        String strB = (u51VarJ == null || u51VarJ.o() == null) ? "" : u51VarJ.o().b();
        int iB = b(deviceInfo);
        hnp.a("WatchFaceView2", "watchIdFilePath " + strB);
        if8.b(getContext(), strB, iB, this.mIvWatchFaceBackground);
    }

    public final int a(float dp) {
        return ((int) Math.ceil((dp * getContext().getResources().getDisplayMetrics().density) + 0.5f)) + 2;
    }

    public final int b(Proto.DeviceInfo deviceInfo) {
        String model = deviceInfo.getModel();
        Proto.ScreenType screenType = deviceInfo.getScreenType();
        qkp qkpVarB = tkp.b(model);
        Intrinsics.checkNotNull(screenType);
        return qkpVarB.b4(screenType);
    }

    public final void c() {
        this.mVideoContainerView.setVisibility(8);
    }

    public final void d() {
        ViewGroup.LayoutParams layoutParams = this.mIvWatchFaceImage.getLayoutParams();
        layoutParams.height = this.mWatchFaceHeight;
        layoutParams.width = this.mWatchFaceWidth;
        this.mIvWatchFaceImage.setLayoutParams(layoutParams);
        this.mIvWatchFaceImage.setImageResource(R$color.watch_face_base_black);
        if (this.mIsScreenOvalShape) {
            this.mIvWatchFaceImage.setCornerRadius(this.mWatchFaceWidth / 2);
        }
    }

    public final void e() {
        ViewGroup.LayoutParams layoutParams = this.mVideoContainerView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.height = this.mWatchFaceHeight;
        layoutParams.width = this.mWatchFaceWidth;
        this.mVideoContainerView.setLayoutParams(layoutParams);
        if (this.mIsScreenOvalShape) {
            this.mVideoContainerView.setOutlineProvider(new b());
            this.mVideoContainerView.setClipToOutline(true);
        }
    }

    public final void f() {
        this.mVideoContainerView.setVisibility(0);
    }

    @NotNull
    public final ViewGroup getVideoContainer() {
        return this.mVideoContainerView;
    }

    public final void setWatchFaceImage(@Nullable Bitmap bitmap) {
        this.mIvWatchFaceImage.setImageBitmap(bitmap);
    }

    public final void setWatchFaceInfo(@Nullable Proto.DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return;
        }
        this.mWatchFaceWidth = a(deviceInfo.getScreenWidth() / 3.0f);
        this.mWatchFaceHeight = a(deviceInfo.getScreenHeight() / 3.0f);
        boolean z = deviceInfo.getScreenType() == Proto.ScreenType.SCREEN_TYPE_OVAL;
        this.mIsScreenOvalShape = z;
        this.mIvWatchFaceImage.setOval(z);
        if (tkp.b(deviceInfo.getModel()).V1()) {
            this.mWatchFaceWidth = (int) (this.mWatchFaceWidth * 0.8497854f);
            this.mWatchFaceHeight = (int) (this.mWatchFaceHeight * 0.8497854f);
        }
        d();
        e();
        setWatchFaceBackground(deviceInfo);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WatchFaceView2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ WatchFaceView2(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WatchFaceView2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mWatchFaceWidth = 402;
        this.mWatchFaceHeight = 476;
        View.inflate(context, R$layout.watch_face_view_general_watch_face_2, this);
        View viewFindViewById = findViewById(R$id.video_view_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mVideoContainerView = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_watch_face_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mIvWatchFaceImage = (RoundedImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.iv_watch_face_background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mIvWatchFaceBackground = (ImageView) viewFindViewById3;
    }
}

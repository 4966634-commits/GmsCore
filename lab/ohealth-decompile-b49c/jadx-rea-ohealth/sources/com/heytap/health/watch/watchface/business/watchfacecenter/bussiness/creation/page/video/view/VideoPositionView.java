package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010\u0018J\u0017\u0010#\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010;\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00103R\u0016\u0010@\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?¨\u0006C"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoPositionView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoPositionView$a;", "listener", "", "setListener", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoPositionView$a;)V", "", "duration", "setDuration", "(J)V", "currentTime", "e", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "c", "()V", "b", "", "touchDownX", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)Z", "d", "(Landroid/view/MotionEvent;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoPositionView$a;", "mListener", "Landroid/graphics/Bitmap;", "j", "Landroid/graphics/Bitmap;", "mPosBitmap", "Landroid/graphics/Rect;", "k", "Landroid/graphics/Rect;", "mSrcRect", CmcdData.STREAM_TYPE_LIVE, "I", "mCurrentPosGap", CmcdData.OBJECT_TYPE_MANIFEST, "mViewWidth", "n", "mViewHeight", "o", "J", "mDuration", TtmlNode.TAG_P, "mCurrentPlayPos", "q", UserInfo.SEX_FEMALE, "mCurrentPlayPercent", "r", "mTouchDownX", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoPositionView extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public a mListener;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Bitmap mPosBitmap;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Rect mSrcRect;

    /* renamed from: l, reason: from kotlin metadata */
    public final int mCurrentPosGap;

    /* renamed from: m, reason: from kotlin metadata */
    public int mViewWidth;

    /* renamed from: n, reason: from kotlin metadata */
    public int mViewHeight;

    /* renamed from: o, reason: from kotlin metadata */
    public long mDuration;

    /* renamed from: p, reason: from kotlin metadata */
    public int mCurrentPlayPos;

    /* renamed from: q, reason: from kotlin metadata */
    public float mCurrentPlayPercent;

    /* renamed from: r, reason: from kotlin metadata */
    public float mTouchDownX;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoPositionView$a;", "", "", "time", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(long time);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoPositionView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean a(float touchDownX) {
        int i = this.mCurrentPlayPos;
        int i2 = this.mCurrentPosGap;
        return touchDownX >= ((float) (i - (i2 * 2))) && touchDownX <= ((float) (i + (i2 * 2)));
    }

    public final void b(Canvas canvas) {
        canvas.drawBitmap(this.mPosBitmap, this.mSrcRect, new Rect(this.mCurrentPlayPos - (this.mPosBitmap.getWidth() / 2), 0, this.mCurrentPlayPos + (this.mPosBitmap.getWidth() / 2), this.mSrcRect.height()), (Paint) null);
    }

    public final void c() {
        if (this.mViewWidth == 0 && this.mViewHeight == 0) {
            this.mViewWidth = getWidth();
            this.mViewHeight = getHeight();
            float f = this.mCurrentPlayPercent;
            int i = this.mViewWidth;
            this.mCurrentPlayPos = MathKt.roundToInt((f * (i - (r2 * 2))) + this.mCurrentPosGap);
        }
    }

    public final void d(MotionEvent event) {
        float x = event.getX();
        int i = this.mCurrentPosGap;
        if (x < i) {
            x = i;
        } else {
            int i2 = this.mViewWidth;
            if (x > i2 - i) {
                x = i2 - i;
            }
        }
        int iRoundToInt = MathKt.roundToInt(x);
        this.mCurrentPlayPos = iRoundToInt;
        float f = iRoundToInt / this.mViewWidth;
        this.mCurrentPlayPercent = f;
        a aVar = this.mListener;
        if (aVar != null) {
            aVar.a((long) (f * this.mDuration));
        }
        invalidate();
    }

    public final void e(long currentTime) {
        long j = this.mDuration;
        if (j == 0) {
            return;
        }
        float f = currentTime / j;
        this.mCurrentPlayPercent = f;
        this.mCurrentPlayPos = MathKt.roundToInt(f * this.mViewWidth);
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        c();
        b(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0 && !a(event.getX())) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            this.mTouchDownX = event.getX();
        } else if (action == 2 && Math.abs(event.getX() - this.mTouchDownX) > 1.0f) {
            d(event);
            getParent().getParent().getParent().getParent().requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    public final void setDuration(long duration) {
        this.mDuration = duration;
    }

    public final void setListener(@NotNull a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoPositionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VideoPositionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoPositionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.watch_face_video_edit_pos);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        this.mPosBitmap = bitmapDecodeResource;
        this.mSrcRect = new Rect(0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
        this.mCurrentPosGap = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_pos_with_window_gap);
    }
}

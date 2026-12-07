package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b(\b\u0007\u0018\u0000 n2\u00020\u0001:\u0002.&B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b&\u0010\u001eJ\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010\u001eJ\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b(\u0010\u001eJ\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010%J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020!2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b0\u00101R\u0014\u00103\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00102R\u0014\u00104\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00102R\u0014\u00106\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00102R\u0014\u00108\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00102R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u00102R\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00102R\u0016\u0010N\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00102R\u0016\u0010P\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00102R\u0016\u0010S\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u00102R\u0016\u0010W\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010RR\u0016\u0010Y\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00102R\u0016\u0010[\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010RR\u0016\u0010]\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u00102R\u0016\u0010`\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010RR\u0016\u0010d\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010RR\u0016\u0010f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u00102R\u0016\u0010i\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006o"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoTrimTouchView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoTrimTouchView$b;", "listener", "", "setTrimPositionChangeListener", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoTrimTouchView$b;)V", "", "duration", "currentPos", "leftTrim", "rightTrim", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JJJJ)V", "currentTime", "j", "(J)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "f", "()V", "b", "d", "c", CmcdData.STREAMING_FORMAT_HLS, "g", "(Landroid/view/MotionEvent;)V", "", "touchDownX", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)Z", "e", "(F)V", "I", "mAutoMoveGap", "mThumbnailViewPadding", "k", "mTrimPadding", CmcdData.STREAM_TYPE_LIVE, "mTrimFrame", "Landroid/graphics/NinePatch;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/graphics/NinePatch;", "mTrimDrawable", "Landroid/graphics/Bitmap;", "n", "Landroid/graphics/Bitmap;", "mPosBitmap", "Landroid/graphics/Rect;", "o", "Landroid/graphics/Rect;", "mSrcRect", TtmlNode.TAG_P, "mCurrentPosGap", "Landroid/graphics/Paint;", "q", "Landroid/graphics/Paint;", "mBorderBgPaint", "r", "mViewWidth", CmcdData.STREAMING_FORMAT_SS, "mViewHeight", "t", "mTrimMinGap", "u", UserInfo.SEX_FEMALE, "mTrimMinPercent", "v", "mLeftBorderPos", "w", "mInitLeftPosPercent", "x", "mRightBorderPos", "y", "mInitRightPosPercent", "z", "mCurrentPlayPos", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "J", "mShowTime", "B", "mCurrentPlayPercent", "C", "mTouchDownX", "D", "mCurrentTouchIndex", ExifInterface.LONGITUDE_EAST, "Z", "mShowPlayPos", "mInit", "G", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoTrimTouchView$b;", "mListener", "H", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoTrimTouchView extends View {
    public static final int I = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public long mShowTime;

    /* renamed from: B, reason: from kotlin metadata */
    public float mCurrentPlayPercent;

    /* renamed from: C, reason: from kotlin metadata */
    public float mTouchDownX;

    /* renamed from: D, reason: from kotlin metadata */
    public int mCurrentTouchIndex;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean mShowPlayPos;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean mInit;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public b mListener;

    /* renamed from: i, reason: from kotlin metadata */
    public final int mAutoMoveGap;

    /* renamed from: j, reason: from kotlin metadata */
    public final int mThumbnailViewPadding;

    /* renamed from: k, reason: from kotlin metadata */
    public final int mTrimPadding;

    /* renamed from: l, reason: from kotlin metadata */
    public final int mTrimFrame;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final NinePatch mTrimDrawable;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Bitmap mPosBitmap;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Rect mSrcRect;

    /* renamed from: p, reason: from kotlin metadata */
    public final int mCurrentPosGap;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Paint mBorderBgPaint;

    /* renamed from: r, reason: from kotlin metadata */
    public int mViewWidth;

    /* renamed from: s, reason: from kotlin metadata */
    public int mViewHeight;

    /* renamed from: t, reason: from kotlin metadata */
    public int mTrimMinGap;

    /* renamed from: u, reason: from kotlin metadata */
    public float mTrimMinPercent;

    /* renamed from: v, reason: from kotlin metadata */
    public int mLeftBorderPos;

    /* renamed from: w, reason: from kotlin metadata */
    public float mInitLeftPosPercent;

    /* renamed from: x, reason: from kotlin metadata */
    public int mRightBorderPos;

    /* renamed from: y, reason: from kotlin metadata */
    public float mInitRightPosPercent;

    /* renamed from: z, reason: from kotlin metadata */
    public int mCurrentPlayPos;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoTrimTouchView$b;", "", "", "timePadding", "startTime", "endTime", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJJ)V", "startTimePadding", "c", "(J)V", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(long timePadding, long startTime, long endTime);

        void b(long timePadding);

        void c(long startTimePadding);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTrimTouchView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setAntiAlias(true);
        paint.setAlpha(90);
        this.mBorderBgPaint = paint;
        this.mInitLeftPosPercent = -1.0f;
        this.mInitRightPosPercent = -1.0f;
        this.mShowPlayPos = true;
        this.mInit = true;
        this.mAutoMoveGap = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_auto_move_gap);
        this.mThumbnailViewPadding = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_thumbnail_view_padding);
        this.mTrimPadding = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_window_width);
        this.mTrimFrame = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_frame_view_height);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.watch_face_video_editor_trim);
        this.mTrimDrawable = new NinePatch(bitmapDecodeResource, bitmapDecodeResource.getNinePatchChunk());
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), R$drawable.watch_face_video_edit_pos);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource2, "decodeResource(...)");
        this.mPosBitmap = bitmapDecodeResource2;
        this.mSrcRect = new Rect(0, 0, bitmapDecodeResource2.getWidth(), bitmapDecodeResource2.getHeight());
        this.mCurrentPosGap = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_pos_with_window_gap);
    }

    public final boolean a(float touchDownX) {
        if (this.mShowPlayPos) {
            int i = this.mCurrentPlayPos;
            int i2 = this.mCurrentPosGap;
            if (touchDownX >= i - (i2 * 2) && touchDownX <= i + (i2 * 2)) {
                return true;
            }
        }
        if (touchDownX >= this.mLeftBorderPos && touchDownX <= r0 + this.mTrimPadding) {
            return true;
        }
        int i3 = this.mRightBorderPos;
        return touchDownX >= ((float) i3) && touchDownX <= ((float) (i3 + this.mTrimPadding));
    }

    public final void b(Canvas canvas) {
        canvas.drawRect(new Rect(0, (this.mPosBitmap.getHeight() - this.mViewHeight) / 2, this.mLeftBorderPos + this.mTrimPadding, (this.mPosBitmap.getHeight() + this.mViewHeight) / 2), this.mBorderBgPaint);
        canvas.drawRect(new Rect(this.mRightBorderPos, (this.mPosBitmap.getHeight() - this.mViewHeight) / 2, this.mViewWidth + (this.mThumbnailViewPadding * 2), (this.mPosBitmap.getHeight() + this.mViewHeight) / 2), this.mBorderBgPaint);
    }

    public final void c(Canvas canvas) {
        canvas.drawBitmap(this.mPosBitmap, this.mSrcRect, new Rect(this.mCurrentPlayPos - (this.mPosBitmap.getWidth() / 2), 0, this.mCurrentPlayPos + (this.mPosBitmap.getWidth() / 2), this.mSrcRect.height()), (Paint) null);
    }

    public final void d(Canvas canvas) {
        this.mTrimDrawable.draw(canvas, new Rect(this.mLeftBorderPos, (this.mPosBitmap.getHeight() - this.mTrimFrame) / 2, this.mRightBorderPos + this.mTrimPadding, (this.mPosBitmap.getHeight() + this.mTrimFrame) / 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float touchDownX) {
        boolean z;
        if (this.mShowPlayPos) {
            int i = this.mCurrentPlayPos;
            int i2 = this.mCurrentPosGap;
            if (touchDownX < i - (i2 * 2) || touchDownX > i + (i2 * 2)) {
                z = false;
            } else {
                this.mCurrentTouchIndex = 3;
                z = true;
            }
        }
        int i3 = this.mLeftBorderPos;
        if (touchDownX >= i3 && touchDownX <= this.mTrimPadding + i3) {
            if (!z || Math.abs(touchDownX - i3) <= Math.abs(touchDownX - this.mCurrentPlayPos)) {
                this.mCurrentTouchIndex = 1;
                this.mShowPlayPos = false;
            } else {
                this.mCurrentTouchIndex = 3;
            }
        }
        if (touchDownX < this.mRightBorderPos || touchDownX > r1 + this.mTrimPadding) {
            return;
        }
        if (!z) {
            this.mCurrentTouchIndex = 2;
            this.mShowPlayPos = false;
        } else if (Math.abs(touchDownX - this.mCurrentPlayPos) <= Math.abs(touchDownX - this.mRightBorderPos)) {
            this.mCurrentTouchIndex = 3;
        } else {
            this.mCurrentTouchIndex = 2;
            this.mShowPlayPos = false;
        }
    }

    public final void f() {
        if (this.mViewWidth == 0 && this.mViewHeight == 0) {
            this.mViewWidth = getWidth() - (this.mThumbnailViewPadding * 2);
            this.mViewHeight = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_thumbnail_height);
        }
        if (this.mInit) {
            this.mInit = false;
            float f = this.mInitLeftPosPercent;
            if (f == -1.0f || this.mInitRightPosPercent == -1.0f) {
                int i = this.mViewWidth;
                int i2 = this.mThumbnailViewPadding;
                int i3 = this.mTrimPadding;
                this.mRightBorderPos = (i + i2) - i3;
                this.mLeftBorderPos = i2;
                this.mCurrentPlayPos = i2 + i3 + this.mCurrentPosGap;
                return;
            }
            this.mLeftBorderPos = MathKt.roundToInt(f * this.mViewWidth) + this.mThumbnailViewPadding;
            int iRoundToInt = MathKt.roundToInt(this.mInitRightPosPercent * this.mViewWidth) + this.mThumbnailViewPadding;
            int i4 = this.mTrimPadding;
            this.mRightBorderPos = iRoundToInt - i4;
            float f2 = this.mCurrentPlayPercent;
            int i5 = this.mViewWidth - (i4 * 2);
            this.mCurrentPlayPos = MathKt.roundToInt((f2 * (i5 - (r3 * 2))) + this.mLeftBorderPos + i4 + this.mCurrentPosGap);
            this.mTrimMinGap = MathKt.roundToInt((this.mViewWidth - (this.mTrimPadding * 2)) * this.mTrimMinPercent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(MotionEvent event) {
        int i;
        b bVar;
        float x = event.getX();
        int i2 = this.mCurrentTouchIndex;
        if (i2 == 1) {
            int i3 = this.mThumbnailViewPadding;
            if (x <= i3) {
                x = i3;
            }
            int i4 = this.mRightBorderPos;
            int i5 = this.mTrimMinGap;
            if (x > i4 - i5) {
                x = i4 - i5;
            }
            int iRoundToInt = MathKt.roundToInt(x);
            this.mLeftBorderPos = iRoundToInt;
            int i6 = this.mThumbnailViewPadding;
            int i7 = this.mViewWidth;
            int i8 = this.mTrimPadding;
            float f = (iRoundToInt - i6) / (i7 - (i8 * 2));
            this.mCurrentPlayPercent = f;
            this.mCurrentPlayPos = iRoundToInt + i8 + this.mCurrentPosGap;
            long j = this.mShowTime;
            long j2 = (long) (f * j);
            long j3 = (((this.mRightBorderPos - i6) - i8) * j) / (i7 - (i8 * 2));
            b bVar2 = this.mListener;
            if (bVar2 != null) {
                bVar2.a(j2, j2, j3);
            }
            invalidate();
            return;
        }
        if (i2 == 2) {
            int i9 = this.mLeftBorderPos;
            int i10 = this.mTrimPadding;
            int i11 = this.mTrimMinGap;
            if (x < i9 + i10 + i11) {
                x = i9 + i10 + i11;
            }
            int i12 = this.mViewWidth;
            int i13 = this.mThumbnailViewPadding;
            if (x > (i12 + i13) - i10) {
                x = (i12 + i13) - i10;
            }
            int iRoundToInt2 = MathKt.roundToInt(x);
            this.mRightBorderPos = iRoundToInt2;
            int i14 = this.mThumbnailViewPadding;
            int i15 = this.mTrimPadding;
            int i16 = this.mViewWidth;
            float f2 = ((iRoundToInt2 - i14) - i15) / (i16 - (i15 * 2));
            this.mCurrentPlayPercent = f2;
            this.mCurrentPlayPos = iRoundToInt2 - this.mCurrentPosGap;
            long j4 = this.mShowTime;
            long j5 = (long) (f2 * j4);
            long j6 = (((this.mLeftBorderPos - i14) + i15) * j4) / (i16 - (i15 * 2));
            b bVar3 = this.mListener;
            if (bVar3 != null) {
                bVar3.a(j5, j6, j5);
            }
            invalidate();
            return;
        }
        if (i2 != 3) {
            return;
        }
        int i17 = this.mLeftBorderPos;
        int i18 = this.mTrimPadding;
        int i19 = this.mCurrentPosGap;
        if (x >= i17 + i18 + i19) {
            int i20 = this.mRightBorderPos;
            if (x > i20 - i19) {
                i = i20 - i19;
            }
            int iRoundToInt3 = MathKt.roundToInt(x);
            this.mCurrentPlayPos = iRoundToInt3;
            int i21 = iRoundToInt3 - this.mLeftBorderPos;
            int i22 = this.mTrimPadding;
            float f3 = (i21 - i22) / (this.mViewWidth - (i22 * 2));
            this.mCurrentPlayPercent = f3;
            long j7 = (long) (f3 * this.mShowTime);
            bVar = this.mListener;
            if (bVar != null) {
                bVar.a(j7, -1L, -1L);
            }
            this.mCurrentPlayPos = MathKt.roundToInt(x);
            invalidate();
        }
        i = i17 + i18 + i19;
        x = i;
        int iRoundToInt32 = MathKt.roundToInt(x);
        this.mCurrentPlayPos = iRoundToInt32;
        int i212 = iRoundToInt32 - this.mLeftBorderPos;
        int i222 = this.mTrimPadding;
        float f32 = (i212 - i222) / (this.mViewWidth - (i222 * 2));
        this.mCurrentPlayPercent = f32;
        long j72 = (long) (f32 * this.mShowTime);
        bVar = this.mListener;
        if (bVar != null) {
        }
        this.mCurrentPlayPos = MathKt.roundToInt(x);
        invalidate();
    }

    public final void h() {
        b bVar;
        int i = this.mCurrentTouchIndex;
        if (i == 1) {
            b bVar2 = this.mListener;
            if (bVar2 != null) {
                bVar2.c(((this.mLeftBorderPos - this.mThumbnailViewPadding) * this.mShowTime) / (this.mViewWidth - (this.mTrimPadding * 2)));
                return;
            }
            return;
        }
        if (i == 2 && (bVar = this.mListener) != null) {
            int i2 = this.mRightBorderPos - this.mLeftBorderPos;
            int i3 = this.mTrimPadding;
            bVar.b(((i2 - i3) * this.mShowTime) / (this.mViewWidth - (i3 * 2)));
        }
    }

    public final void i(long duration, long currentPos, long leftTrim, long rightTrim) {
        if (duration == 0) {
            hnp.b("VideoTrimTouchView", "[setInitPos]--> duration = 0");
            return;
        }
        this.mShowTime = duration;
        float f = duration;
        this.mCurrentPlayPercent = currentPos / f;
        this.mInitLeftPosPercent = leftTrim / f;
        this.mInitRightPosPercent = rightTrim / f;
        this.mTrimMinPercent = 1010 > duration ? 1.0f : 1010.0f / f;
        this.mInit = true;
        postInvalidate();
    }

    public final void j(long currentTime) {
        float f = currentTime / this.mShowTime;
        this.mCurrentPlayPercent = f;
        int i = this.mViewWidth;
        this.mCurrentPlayPos = MathKt.roundToInt((f * (i - (r0 * 2))) + this.mLeftBorderPos + this.mTrimPadding);
        if (this.mShowPlayPos) {
            postInvalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        f();
        b(canvas);
        d(canvas);
        if (this.mShowPlayPos) {
            c(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0 && !a(event.getX())) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            float x = event.getX();
            this.mTouchDownX = x;
            e(x);
            if (this.mCurrentTouchIndex > 0) {
                invalidate();
            }
        } else if (action == 1) {
            if (this.mCurrentTouchIndex > 0) {
                h();
                this.mShowPlayPos = true;
                invalidate();
                this.mCurrentTouchIndex = 0;
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (this.mCurrentTouchIndex > 0 && Math.abs(event.getX() - this.mTouchDownX) > 1.0f) {
            g(event);
        }
        return super.onTouchEvent(event);
    }

    public final void setTrimPositionChangeListener(@NotNull b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTrimTouchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setAntiAlias(true);
        paint.setAlpha(90);
        this.mBorderBgPaint = paint;
        this.mInitLeftPosPercent = -1.0f;
        this.mInitRightPosPercent = -1.0f;
        this.mShowPlayPos = true;
        this.mInit = true;
        this.mAutoMoveGap = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_auto_move_gap);
        this.mThumbnailViewPadding = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_thumbnail_view_padding);
        this.mTrimPadding = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_window_width);
        this.mTrimFrame = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_frame_view_height);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.watch_face_video_editor_trim);
        this.mTrimDrawable = new NinePatch(bitmapDecodeResource, bitmapDecodeResource.getNinePatchChunk());
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), R$drawable.watch_face_video_edit_pos);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource2, "decodeResource(...)");
        this.mPosBitmap = bitmapDecodeResource2;
        this.mSrcRect = new Rect(0, 0, bitmapDecodeResource2.getWidth(), bitmapDecodeResource2.getHeight());
        this.mCurrentPosGap = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_pos_with_window_gap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTrimTouchView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setAntiAlias(true);
        paint.setAlpha(90);
        this.mBorderBgPaint = paint;
        this.mInitLeftPosPercent = -1.0f;
        this.mInitRightPosPercent = -1.0f;
        this.mShowPlayPos = true;
        this.mInit = true;
        this.mAutoMoveGap = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_auto_move_gap);
        this.mThumbnailViewPadding = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_thumbnail_view_padding);
        this.mTrimPadding = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_window_width);
        this.mTrimFrame = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_frame_view_height);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.watch_face_video_editor_trim);
        this.mTrimDrawable = new NinePatch(bitmapDecodeResource, bitmapDecodeResource.getNinePatchChunk());
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), R$drawable.watch_face_video_edit_pos);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource2, "decodeResource(...)");
        this.mPosBitmap = bitmapDecodeResource2;
        this.mSrcRect = new Rect(0, 0, bitmapDecodeResource2.getWidth(), bitmapDecodeResource2.getHeight());
        this.mCurrentPosGap = getResources().getDimensionPixelSize(R$dimen.watch_face_video_edit_trim_pos_with_window_gap);
    }
}

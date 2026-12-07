package com.heytap.health.watchface.business.creation.category.template.trim;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.FramePreviewAdapter;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimControlBarView2;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimTouchView;
import com.oplus.aiunit.vision.VideoBean;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ijo;
import com.oplus.aiunit.vision.oth;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u00026;B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u000fJ/\u0010#\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\r¢\u0006\u0004\b)\u0010\u000fJ\u0015\u0010*\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\r¢\u0006\u0004\b,\u0010\u000fJ\r\u0010-\u001a\u00020\u0012¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0012¢\u0006\u0004\b/\u0010.J\r\u00100\u001a\u00020\u0012¢\u0006\u0004\b0\u0010.J\u0015\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020\u0012¢\u0006\u0004\b2\u0010+J'\u00106\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0012H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b8\u0010\u000fJ\u0017\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u00020\u0012H\u0016¢\u0006\u0004\b:\u0010+J\u0017\u0010;\u001a\u00020\r2\u0006\u00103\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u0010+R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0016\u0010\\\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010WR\u0016\u0010`\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010WR\u0016\u0010h\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010_¨\u0006i"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimControlBarView2;", "Landroid/widget/FrameLayout;", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimTouchView$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "C", "()V", "Lcom/oplus/aiunit/vision/ijo;", "playback", "", "positionMs", UserInfo.SEX_FEMALE, "(Lcom/oplus/aiunit/vision/ijo;J)V", "millis", "", "w", "(J)Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/ido;", "videoList", "G", "(Ljava/util/List;)V", "B", "durationMs", "maxTrimMs", "minTrimMs", "x", "(JJJLcom/oplus/aiunit/vision/ijo;)V", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimControlBarView2$b;", "listener", "setCancelDoneClickListener", "(Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimControlBarView2$b;)V", "y", ExifInterface.LONGITUDE_EAST, "(J)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getTrimInMs", "()J", "getTrimOutMs", "getRealTrimInMs", "currentTime", "z", "timePadding", "startTime", "endTime", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJJ)V", "d", "startTimePadding", "c", "b", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "mTitleIv", "Landroidx/recyclerview/widget/RecyclerView;", "j", "Landroidx/recyclerview/widget/RecyclerView;", "mFrameRv", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimTouchView;", "k", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimTouchView;", "mTrimTouchView", "Landroid/widget/TextView;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/TextView;", "mTrimTime", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/FramePreviewAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/FramePreviewAdapter;", "mAdapter", "n", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimControlBarView2$b;", "mListener", "o", "Lcom/oplus/aiunit/vision/ijo;", "mPlayback", TtmlNode.TAG_P, "J", "mTrimInTime", "q", "mTrimOutTime", "r", "mRealTrimInTime", "", CmcdData.STREAMING_FORMAT_SS, "Z", "mPlayTrim", "", "t", "D", "mPixelPerMicrosecond", "u", "mMaxTrimMs", "v", "suppressScrollTrim", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateTrimControlBarView2 extends FrameLayout implements TemplateTrimTouchView.b {
    public static final int x = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ImageView mTitleIv;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView mFrameRv;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final TemplateTrimTouchView mTrimTouchView;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final TextView mTrimTime;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public FramePreviewAdapter mAdapter;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public b mListener;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public ijo mPlayback;

    /* renamed from: p, reason: from kotlin metadata */
    public long mTrimInTime;

    /* renamed from: q, reason: from kotlin metadata */
    public long mTrimOutTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long mRealTrimInTime;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean mPlayTrim;

    /* renamed from: t, reason: from kotlin metadata */
    public double mPixelPerMicrosecond;

    /* renamed from: u, reason: from kotlin metadata */
    public long mMaxTrimMs;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean suppressScrollTrim;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateTrimControlBarView2$b;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "", "trimInMs", "trimOutMs", "b", "(JJ)V", "c", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a();

        void b(long trimInMs, long trimOutMs);

        default void c() {
        }

        default void d() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateTrimControlBarView2(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTrimInTime = -1L;
        this.mTrimOutTime = -1L;
        this.mPixelPerMicrosecond = 7.2E-5d;
        this.mMaxTrimMs = 5000L;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.watch_face_layout_template_video_edit_controller2, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.middleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTrimTime = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.frameRv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.mFrameRv = recyclerView;
        View viewFindViewById3 = viewInflate.findViewById(R$id.touchView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mTrimTouchView = (TemplateTrimTouchView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.titleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.mTitleIv = imageView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimControlBarView2.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                ijo ijoVar;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (newState == 1 && (ijoVar = TemplateTrimControlBarView2.this.mPlayback) != null) {
                    TemplateTrimControlBarView2 templateTrimControlBarView2 = TemplateTrimControlBarView2.this;
                    if (ijoVar.isPlaying()) {
                        ijoVar.pause();
                        b bVar = templateTrimControlBarView2.mListener;
                        if (bVar != null) {
                            bVar.d();
                        }
                        templateTrimControlBarView2.A();
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                if (TemplateTrimControlBarView2.this.suppressScrollTrim || dx == 0) {
                    return;
                }
                long jRoundToLong = MathKt.roundToLong((dx / TemplateTrimControlBarView2.this.mPixelPerMicrosecond) / 1000);
                hnp.d("ControlBarView", "onScrolled: " + dx + ", time: " + jRoundToLong);
                TemplateTrimControlBarView2 templateTrimControlBarView2 = TemplateTrimControlBarView2.this;
                templateTrimControlBarView2.mRealTrimInTime = templateTrimControlBarView2.mRealTrimInTime + jRoundToLong;
                TemplateTrimControlBarView2 templateTrimControlBarView22 = TemplateTrimControlBarView2.this;
                templateTrimControlBarView22.mTrimInTime = templateTrimControlBarView22.mTrimInTime + jRoundToLong;
                TemplateTrimControlBarView2.this.mTrimOutTime += jRoundToLong;
                ijo ijoVar = TemplateTrimControlBarView2.this.mPlayback;
                if (ijoVar != null) {
                    ijoVar.seekTo(TemplateTrimControlBarView2.this.mRealTrimInTime);
                }
                TemplateTrimControlBarView2 templateTrimControlBarView23 = TemplateTrimControlBarView2.this;
                templateTrimControlBarView23.z(templateTrimControlBarView23.mRealTrimInTime);
                hnp.d("ControlBarView", "onScroll realTime: " + TemplateTrimControlBarView2.this.mRealTrimInTime + ", inTime: " + TemplateTrimControlBarView2.this.mTrimInTime + ", outTime: " + TemplateTrimControlBarView2.this.mTrimOutTime);
            }
        });
        FramePreviewAdapter framePreviewAdapter = new FramePreviewAdapter();
        this.mAdapter = framePreviewAdapter;
        recyclerView.setAdapter(framePreviewAdapter);
        ((TextView) viewInflate.findViewById(R$id.cancelTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o2n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateTrimControlBarView2.j(this.i, view);
            }
        });
        ((TextView) viewInflate.findViewById(R$id.nextTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p2n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateTrimControlBarView2.k(this.i, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q2n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateTrimControlBarView2.l(this.i, view);
            }
        });
    }

    public static final void D(TemplateTrimControlBarView2 templateTrimControlBarView2) {
        templateTrimControlBarView2.suppressScrollTrim = false;
    }

    public static final void H(TemplateTrimControlBarView2 templateTrimControlBarView2) {
        templateTrimControlBarView2.suppressScrollTrim = false;
    }

    public static final void j(TemplateTrimControlBarView2 templateTrimControlBarView2, View view) {
        b bVar = templateTrimControlBarView2.mListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    public static final void k(TemplateTrimControlBarView2 templateTrimControlBarView2, View view) {
        b bVar = templateTrimControlBarView2.mListener;
        if (bVar != null) {
            bVar.b(templateTrimControlBarView2.mTrimInTime, templateTrimControlBarView2.mTrimOutTime);
        }
    }

    public static final void l(TemplateTrimControlBarView2 templateTrimControlBarView2, View view) {
        ijo ijoVar = templateTrimControlBarView2.mPlayback;
        if (ijoVar != null) {
            if (!ijoVar.isPlaying()) {
                templateTrimControlBarView2.F(ijoVar, ijoVar.getCurrentPositionMs());
                return;
            }
            ijoVar.pause();
            if (ijoVar.getCurrentPositionMs() > templateTrimControlBarView2.mTrimOutTime - 200) {
                templateTrimControlBarView2.mPlayTrim = true;
            }
            templateTrimControlBarView2.mTitleIv.setImageDrawable(ResourcesCompat.getDrawable(templateTrimControlBarView2.getResources(), R$drawable.watch_face_video_paused, null));
        }
    }

    public final void A() {
        ijo ijoVar = this.mPlayback;
        if (ijoVar != null) {
            hnp.d("ControlBarView", "onPlayStatusChange playing=" + ijoVar.isPlaying());
            if (ijoVar.isPlaying()) {
                this.mTitleIv.setImageDrawable(ResourcesCompat.getDrawable(getResources(), R$drawable.watch_face_video_playing, null));
            } else {
                this.mTitleIv.setImageDrawable(ResourcesCompat.getDrawable(getResources(), R$drawable.watch_face_video_paused, null));
            }
        }
    }

    public final void B() {
        ijo ijoVar = this.mPlayback;
        if (ijoVar != null) {
            ijoVar.pause();
        }
        this.mPlayTrim = false;
        this.mTrimInTime = 0L;
        this.mTrimOutTime = 0L;
        this.mRealTrimInTime = 0L;
        this.mPixelPerMicrosecond = 7.2E-5d;
        this.mTrimTime.setText(w(0L));
        this.mTrimTouchView.i();
        this.suppressScrollTrim = true;
        FramePreviewAdapter framePreviewAdapter = this.mAdapter;
        if (framePreviewAdapter != null) {
            framePreviewAdapter.u(CollectionsKt.emptyList());
        }
        C();
    }

    public final void C() {
        this.suppressScrollTrim = true;
        this.mFrameRv.stopScroll();
        this.mFrameRv.scrollToPosition(0);
        this.mFrameRv.post(new Runnable() { // from class: com.oplus.aiunit.vision.r2n
            @Override // java.lang.Runnable
            public final void run() {
                TemplateTrimControlBarView2.D(this.i);
            }
        });
    }

    public final void E(long positionMs) {
        ijo ijoVar = this.mPlayback;
        if (ijoVar == null) {
            return;
        }
        if (ijoVar.isPlaying()) {
            A();
        } else {
            F(ijoVar, positionMs);
        }
    }

    public final void F(ijo playback, long positionMs) {
        long j = this.mTrimOutTime;
        if (positionMs > j - 200) {
            this.mPlayTrim = true;
        }
        hnp.d("ControlBarView", "curTime: " + positionMs + ", trimOutTime: " + j + ", trimInTime: " + this.mTrimInTime + ", playTrim: " + this.mPlayTrim);
        if (!this.mPlayTrim) {
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.c();
            }
            playback.play();
            A();
            return;
        }
        this.mPlayTrim = false;
        z(this.mTrimInTime);
        boolean zA = playback.a(this.mTrimInTime);
        b bVar2 = this.mListener;
        if (bVar2 != null) {
            bVar2.c();
        }
        if (zA) {
            A();
        }
    }

    public final void G(@NotNull List<VideoBean> videoList) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        RecyclerView.LayoutManager layoutManager = this.mFrameRv.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iFindFirstVisibleItemPosition = linearLayoutManager != null ? linearLayoutManager.findFirstVisibleItemPosition() : -1;
        int left = 0;
        if (iFindFirstVisibleItemPosition != -1 && linearLayoutManager != null && (viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition)) != null) {
            left = viewFindViewByPosition.getLeft() - this.mFrameRv.getPaddingLeft();
        }
        this.suppressScrollTrim = true;
        FramePreviewAdapter framePreviewAdapter = this.mAdapter;
        if (framePreviewAdapter != null) {
            framePreviewAdapter.u(videoList);
        }
        if (linearLayoutManager != null && iFindFirstVisibleItemPosition != -1 && iFindFirstVisibleItemPosition >= 0) {
            linearLayoutManager.scrollToPositionWithOffset(iFindFirstVisibleItemPosition, left);
        }
        this.mFrameRv.post(new Runnable() { // from class: com.oplus.aiunit.vision.s2n
            @Override // java.lang.Runnable
            public final void run() {
                TemplateTrimControlBarView2.H(this.i);
            }
        });
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimTouchView.b
    public void a(long timePadding, long startTime, long endTime) {
        ijo ijoVar = this.mPlayback;
        if (ijoVar != null) {
            ijoVar.seekTo(this.mTrimInTime + timePadding);
            hnp.d("ControlBarView", "onSeek padding: " + timePadding + ", time: " + (this.mTrimInTime + timePadding));
            this.mPlayTrim = false;
            if (startTime < 0 || endTime <= 0) {
                return;
            }
            this.mTrimTime.setText(w(endTime - startTime));
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimTouchView.b
    public void b(long timePadding) {
        ijo ijoVar = this.mPlayback;
        if (ijoVar != null) {
            long j = this.mTrimInTime + timePadding;
            this.mTrimOutTime = j;
            ijoVar.seekTo(j);
            z(this.mTrimInTime);
            this.mPlayTrim = true;
            this.mTrimTime.setText(w(this.mTrimOutTime - this.mTrimInTime));
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimTouchView.b
    public void c(long startTimePadding) {
        ijo ijoVar = this.mPlayback;
        if (ijoVar != null) {
            long j = this.mRealTrimInTime + startTimePadding;
            this.mTrimInTime = j;
            ijoVar.seekTo(j);
            z(this.mTrimInTime);
            this.mPlayTrim = true;
            this.mTrimTime.setText(w(this.mTrimOutTime - this.mTrimInTime));
        }
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimTouchView.b
    public void d() {
    }

    /* renamed from: getRealTrimInMs, reason: from getter */
    public final long getMRealTrimInTime() {
        return this.mRealTrimInTime;
    }

    /* renamed from: getTrimInMs, reason: from getter */
    public final long getMTrimInTime() {
        return this.mTrimInTime;
    }

    /* renamed from: getTrimOutMs, reason: from getter */
    public final long getMTrimOutTime() {
        return this.mTrimOutTime;
    }

    public final void setCancelDoneClickListener(@NotNull b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    public final String w(long millis) {
        if (millis <= 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%1$02d:%2$02d", Arrays.copyOf(new Object[]{0, 0}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        long j = millis / 1000;
        long j2 = 3600;
        long j3 = j / j2;
        long j4 = 60;
        long j5 = (j % j2) / j4;
        long j6 = j % j4;
        if (j3 > 0) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%1$d:%2$02d:%3$02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j5), Long.valueOf(j6)}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format("%1$02d:%2$02d", Arrays.copyOf(new Object[]{Long.valueOf(j5), Long.valueOf(j6)}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    public final void x(long durationMs, long maxTrimMs, long minTrimMs, @Nullable ijo playback) {
        this.mPlayback = playback;
        this.mMaxTrimMs = RangesKt.coerceAtLeast(maxTrimMs, 1L);
        this.mTrimTouchView.setMinTrimMs(minTrimMs);
        this.mPlayTrim = false;
        this.mTrimInTime = 0L;
        long j = this.mMaxTrimMs;
        long j2 = durationMs <= j ? durationMs : j;
        this.mTrimOutTime = j2;
        this.mRealTrimInTime = 0L;
        this.mTrimTouchView.j(j2, 0L, 0L, j2);
        this.mTrimTouchView.setTrimPositionChangeListener(this);
        C();
        long jCoerceAtLeast = RangesKt.coerceAtLeast(this.mTrimOutTime - this.mTrimInTime, 1L);
        this.mPixelPerMicrosecond = (this.mFrameRv.getWidth() - oth.a(getContext(), 96.0f)) / (1000 * jCoerceAtLeast);
        this.mTrimTime.setText(w(jCoerceAtLeast));
        A();
    }

    public final void y() {
        if (this.mPlayback != null) {
            z(this.mTrimOutTime);
            this.mPlayTrim = true;
            A();
        }
    }

    public final void z(long currentTime) {
        this.mTrimTouchView.k(RangesKt.coerceIn(currentTime - this.mTrimInTime, 0L, RangesKt.coerceAtLeast(this.mTrimOutTime - this.mTrimInTime, 1L)));
        if (currentTime >= this.mTrimOutTime) {
            A();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateTrimControlBarView2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTrimInTime = -1L;
        this.mTrimOutTime = -1L;
        this.mPixelPerMicrosecond = 7.2E-5d;
        this.mMaxTrimMs = 5000L;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.watch_face_layout_template_video_edit_controller2, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.middleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTrimTime = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.frameRv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.mFrameRv = recyclerView;
        View viewFindViewById3 = viewInflate.findViewById(R$id.touchView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mTrimTouchView = (TemplateTrimTouchView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.titleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.mTitleIv = imageView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimControlBarView2.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                ijo ijoVar;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (newState == 1 && (ijoVar = TemplateTrimControlBarView2.this.mPlayback) != null) {
                    TemplateTrimControlBarView2 templateTrimControlBarView2 = TemplateTrimControlBarView2.this;
                    if (ijoVar.isPlaying()) {
                        ijoVar.pause();
                        b bVar = templateTrimControlBarView2.mListener;
                        if (bVar != null) {
                            bVar.d();
                        }
                        templateTrimControlBarView2.A();
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                if (TemplateTrimControlBarView2.this.suppressScrollTrim || dx == 0) {
                    return;
                }
                long jRoundToLong = MathKt.roundToLong((dx / TemplateTrimControlBarView2.this.mPixelPerMicrosecond) / 1000);
                hnp.d("ControlBarView", "onScrolled: " + dx + ", time: " + jRoundToLong);
                TemplateTrimControlBarView2 templateTrimControlBarView2 = TemplateTrimControlBarView2.this;
                templateTrimControlBarView2.mRealTrimInTime = templateTrimControlBarView2.mRealTrimInTime + jRoundToLong;
                TemplateTrimControlBarView2 templateTrimControlBarView22 = TemplateTrimControlBarView2.this;
                templateTrimControlBarView22.mTrimInTime = templateTrimControlBarView22.mTrimInTime + jRoundToLong;
                TemplateTrimControlBarView2.this.mTrimOutTime += jRoundToLong;
                ijo ijoVar = TemplateTrimControlBarView2.this.mPlayback;
                if (ijoVar != null) {
                    ijoVar.seekTo(TemplateTrimControlBarView2.this.mRealTrimInTime);
                }
                TemplateTrimControlBarView2 templateTrimControlBarView23 = TemplateTrimControlBarView2.this;
                templateTrimControlBarView23.z(templateTrimControlBarView23.mRealTrimInTime);
                hnp.d("ControlBarView", "onScroll realTime: " + TemplateTrimControlBarView2.this.mRealTrimInTime + ", inTime: " + TemplateTrimControlBarView2.this.mTrimInTime + ", outTime: " + TemplateTrimControlBarView2.this.mTrimOutTime);
            }
        });
        FramePreviewAdapter framePreviewAdapter = new FramePreviewAdapter();
        this.mAdapter = framePreviewAdapter;
        recyclerView.setAdapter(framePreviewAdapter);
        ((TextView) viewInflate.findViewById(R$id.cancelTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o2n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateTrimControlBarView2.j(this.i, view);
            }
        });
        ((TextView) viewInflate.findViewById(R$id.nextTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p2n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateTrimControlBarView2.k(this.i, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q2n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateTrimControlBarView2.l(this.i, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateTrimControlBarView2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTrimInTime = -1L;
        this.mTrimOutTime = -1L;
        this.mPixelPerMicrosecond = 7.2E-5d;
        this.mMaxTrimMs = 5000L;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.watch_face_layout_template_video_edit_controller2, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.middleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTrimTime = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.frameRv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.mFrameRv = recyclerView;
        View viewFindViewById3 = viewInflate.findViewById(R$id.touchView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mTrimTouchView = (TemplateTrimTouchView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.titleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.mTitleIv = imageView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.watchface.business.creation.category.template.trim.TemplateTrimControlBarView2.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                ijo ijoVar;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (newState == 1 && (ijoVar = TemplateTrimControlBarView2.this.mPlayback) != null) {
                    TemplateTrimControlBarView2 templateTrimControlBarView2 = TemplateTrimControlBarView2.this;
                    if (ijoVar.isPlaying()) {
                        ijoVar.pause();
                        b bVar = templateTrimControlBarView2.mListener;
                        if (bVar != null) {
                            bVar.d();
                        }
                        templateTrimControlBarView2.A();
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                if (TemplateTrimControlBarView2.this.suppressScrollTrim || dx == 0) {
                    return;
                }
                long jRoundToLong = MathKt.roundToLong((dx / TemplateTrimControlBarView2.this.mPixelPerMicrosecond) / 1000);
                hnp.d("ControlBarView", "onScrolled: " + dx + ", time: " + jRoundToLong);
                TemplateTrimControlBarView2 templateTrimControlBarView2 = TemplateTrimControlBarView2.this;
                templateTrimControlBarView2.mRealTrimInTime = templateTrimControlBarView2.mRealTrimInTime + jRoundToLong;
                TemplateTrimControlBarView2 templateTrimControlBarView22 = TemplateTrimControlBarView2.this;
                templateTrimControlBarView22.mTrimInTime = templateTrimControlBarView22.mTrimInTime + jRoundToLong;
                TemplateTrimControlBarView2.this.mTrimOutTime += jRoundToLong;
                ijo ijoVar = TemplateTrimControlBarView2.this.mPlayback;
                if (ijoVar != null) {
                    ijoVar.seekTo(TemplateTrimControlBarView2.this.mRealTrimInTime);
                }
                TemplateTrimControlBarView2 templateTrimControlBarView23 = TemplateTrimControlBarView2.this;
                templateTrimControlBarView23.z(templateTrimControlBarView23.mRealTrimInTime);
                hnp.d("ControlBarView", "onScroll realTime: " + TemplateTrimControlBarView2.this.mRealTrimInTime + ", inTime: " + TemplateTrimControlBarView2.this.mTrimInTime + ", outTime: " + TemplateTrimControlBarView2.this.mTrimOutTime);
            }
        });
        FramePreviewAdapter framePreviewAdapter = new FramePreviewAdapter();
        this.mAdapter = framePreviewAdapter;
        recyclerView.setAdapter(framePreviewAdapter);
        ((TextView) viewInflate.findViewById(R$id.cancelTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o2n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateTrimControlBarView2.j(this.i, view);
            }
        });
        ((TextView) viewInflate.findViewById(R$id.nextTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p2n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateTrimControlBarView2.k(this.i, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q2n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateTrimControlBarView2.l(this.i, view);
            }
        });
    }
}

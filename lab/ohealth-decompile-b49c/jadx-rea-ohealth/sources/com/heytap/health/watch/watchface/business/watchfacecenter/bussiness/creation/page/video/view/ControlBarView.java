package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.videosdk.IPaly;
import com.heytap.health.videosdk.PlayManager;
import com.heytap.health.videosdk.PlayerState;
import com.heytap.health.videosdk.Step;
import com.heytap.health.videosdk.config.OutConfig;
import com.heytap.health.videosdk.utils.FFMpegUtils;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.FramePreviewAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.ControlBarView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.VideoTrimTouchView;
import com.oplus.aiunit.vision.VideoBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u000215B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010\u001eJ-\u0010(\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00102\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J'\u00101\u001a\u00020\u00102\u0006\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020*2\u0006\u00100\u001a\u00020*H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00102\u0006\u00103\u001a\u00020*H\u0016¢\u0006\u0004\b4\u0010-J\u0017\u00105\u001a\u00020\u00102\u0006\u0010.\u001a\u00020*H\u0016¢\u0006\u0004\b5\u0010-J\u0017\u00107\u001a\u00020 2\u0006\u00106\u001a\u00020*H\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0016\u0010X\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010TR\u0016\u0010Y\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010TR\u0016\u0010Z\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010TR\u0016\u0010]\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\\R\u0016\u0010_\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010^¨\u0006`"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/ControlBarView;", "Landroid/widget/FrameLayout;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoTrimTouchView$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/oplus/aiunit/vision/ido;", "videoList", "", "x", "(Ljava/util/List;)V", "", "duration", "Lcom/heytap/health/videosdk/PlayManager;", "playManager", CmcdData.STREAMING_FORMAT_SS, "(DLcom/heytap/health/videosdk/PlayManager;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/ControlBarView$b;", "listener", "setCancelDoneClickListener", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/ControlBarView$b;)V", "u", "()V", "w", "", "srcPath", "Ljava/io/File;", "tempFile", "Lcom/heytap/health/videosdk/config/OutConfig;", "outConfig", "Lcom/heytap/health/videosdk/utils/FFMpegUtils$VideoCuttingInterface;", "callback", "t", "(Ljava/lang/String;Ljava/io/File;Lcom/heytap/health/videosdk/config/OutConfig;Lcom/heytap/health/videosdk/utils/FFMpegUtils$VideoCuttingInterface;)V", "", "currentTime", "v", "(J)V", "timePadding", "startTime", "endTime", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJJ)V", "startTimePadding", "c", "b", "millis", "r", "(J)Ljava/lang/String;", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "mTitleIv", "Landroidx/recyclerview/widget/RecyclerView;", "j", "Landroidx/recyclerview/widget/RecyclerView;", "mFrameRv", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoTrimTouchView;", "k", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/VideoTrimTouchView;", "mTrimTouchView", "Landroid/widget/TextView;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/TextView;", "mTrimTime", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/FramePreviewAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/FramePreviewAdapter;", "mAdapter", "n", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/ControlBarView$b;", "mListener", "o", "Lcom/heytap/health/videosdk/PlayManager;", "mPlayManager", TtmlNode.TAG_P, "J", "mTrimInTime", "q", "mTrimOutTime", "mInitTrimInTime", "mInitTrimOutTime", "mRealTrimInTime", "", "Z", "mPlayTrim", "D", "mPixelPerMicrosecond", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ControlBarView extends FrameLayout implements VideoTrimTouchView.b {
    public static final int x = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ImageView mTitleIv;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView mFrameRv;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final VideoTrimTouchView mTrimTouchView;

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
    public PlayManager mPlayManager;

    /* renamed from: p, reason: from kotlin metadata */
    public long mTrimInTime;

    /* renamed from: q, reason: from kotlin metadata */
    public long mTrimOutTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long mInitTrimInTime;

    /* renamed from: s, reason: from kotlin metadata */
    public long mInitTrimOutTime;

    /* renamed from: t, reason: from kotlin metadata */
    public long mRealTrimInTime;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean mPlayTrim;

    /* renamed from: v, reason: from kotlin metadata */
    public double mPixelPerMicrosecond;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/view/ControlBarView$b;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a();

        void b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlBarView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTrimInTime = -1L;
        this.mTrimOutTime = -1L;
        this.mInitTrimInTime = -1L;
        this.mInitTrimOutTime = -1L;
        this.mPixelPerMicrosecond = 7.2E-5d;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.watch_face_layout_video_edit_controller2, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.middleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTrimTime = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.frameRv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.mFrameRv = recyclerView;
        View viewFindViewById3 = viewInflate.findViewById(R$id.touchView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mTrimTouchView = (VideoTrimTouchView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.titleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.mTitleIv = imageView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.ControlBarView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                if (dx == 0) {
                    return;
                }
                long jRoundToLong = MathKt.roundToLong((dx / ControlBarView.this.mPixelPerMicrosecond) / 1000);
                f2b.o("ControlBarView", "onScrolled: " + dx + ", time: " + jRoundToLong);
                ControlBarView controlBarView = ControlBarView.this;
                controlBarView.mRealTrimInTime = controlBarView.mRealTrimInTime + jRoundToLong;
                ControlBarView controlBarView2 = ControlBarView.this;
                controlBarView2.mTrimInTime = controlBarView2.mTrimInTime + jRoundToLong;
                ControlBarView.this.mTrimOutTime += jRoundToLong;
                PlayManager playManager = ControlBarView.this.mPlayManager;
                if (playManager != null) {
                    ControlBarView controlBarView3 = ControlBarView.this;
                    IPaly.DefaultImpls.seekTo$default(playManager, controlBarView3.mRealTrimInTime, null, 2, null);
                    f2b.o("ControlBarView", "onScroll realTime: " + controlBarView3.mRealTrimInTime + ", inTime: " + controlBarView3.mTrimInTime + ", outTime: " + controlBarView3.mTrimOutTime + ", curTime: " + playManager.getCurrTimestamp());
                }
            }
        });
        FramePreviewAdapter framePreviewAdapter = new FramePreviewAdapter();
        this.mAdapter = framePreviewAdapter;
        recyclerView.setAdapter(framePreviewAdapter);
        ((TextView) viewInflate.findViewById(R$id.cancelTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.i74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControlBarView.g(this.i, view);
            }
        });
        ((TextView) viewInflate.findViewById(R$id.nextTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControlBarView.h(this.i, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControlBarView.i(this.i, view);
            }
        });
    }

    public static final void g(ControlBarView controlBarView, View view) {
        b bVar = controlBarView.mListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    public static final void h(ControlBarView controlBarView, View view) {
        b bVar = controlBarView.mListener;
        if (bVar != null) {
            bVar.b();
        }
    }

    public static final void i(ControlBarView controlBarView, View view) {
        PlayManager playManager = controlBarView.mPlayManager;
        if (playManager != null) {
            if (Intrinsics.areEqual(playManager.getPlayerState(), PlayerState.Playing.INSTANCE)) {
                playManager.pause();
                controlBarView.mTitleIv.setImageDrawable(controlBarView.getResources().getDrawable(R$drawable.watch_face_video_paused));
                return;
            }
            if (playManager.getCurrTimestamp() > controlBarView.mTrimOutTime - 200) {
                controlBarView.mPlayTrim = true;
            }
            f2b.o("ControlBarView", "curTime: " + playManager.getCurrTimestamp() + ", trimOutTime: " + controlBarView.mTrimOutTime + ", trimInTime: " + controlBarView.mTrimInTime + ", playTrim: " + controlBarView.mPlayTrim);
            if (controlBarView.mPlayTrim) {
                playManager.seekTo(controlBarView.mTrimInTime, Step.PlayStep.INSTANCE);
                controlBarView.mPlayTrim = false;
            } else {
                playManager.start();
            }
            controlBarView.mTitleIv.setImageDrawable(controlBarView.getResources().getDrawable(R$drawable.watch_face_video_playing));
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.VideoTrimTouchView.b
    public void a(long timePadding, long startTime, long endTime) {
        PlayManager playManager = this.mPlayManager;
        if (playManager != null) {
            IPaly.DefaultImpls.seekTo$default(playManager, this.mTrimInTime + timePadding, null, 2, null);
            f2b.n("onSeek padding: " + timePadding + ", time: " + (this.mTrimInTime + timePadding));
            this.mPlayTrim = false;
            if (startTime < 0 || endTime <= 0) {
                return;
            }
            this.mTrimTime.setText(r(endTime - startTime));
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.VideoTrimTouchView.b
    public void b(long timePadding) {
        PlayManager playManager = this.mPlayManager;
        if (playManager != null) {
            long j = this.mTrimInTime + timePadding;
            this.mTrimOutTime = j;
            IPaly.DefaultImpls.seekTo$default(playManager, j, null, 2, null);
            v(this.mTrimInTime);
            this.mPlayTrim = true;
            this.mTrimTime.setText(r(this.mTrimOutTime - this.mTrimInTime));
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.VideoTrimTouchView.b
    public void c(long startTimePadding) {
        PlayManager playManager = this.mPlayManager;
        if (playManager != null) {
            long j = this.mRealTrimInTime + startTimePadding;
            this.mTrimInTime = j;
            IPaly.DefaultImpls.seekTo$default(playManager, j, null, 2, null);
            v(this.mTrimInTime);
            this.mPlayTrim = true;
            this.mTrimTime.setText(r(this.mTrimOutTime - this.mTrimInTime));
        }
    }

    public final String r(long millis) {
        if (millis == 0) {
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

    public final void s(double duration, @Nullable PlayManager playManager) {
        this.mPlayManager = playManager;
        this.mTrimInTime = 0L;
        long j = (long) duration;
        long j2 = j <= 5000 ? j : 5000L;
        this.mTrimOutTime = j2;
        this.mInitTrimInTime = 0L;
        this.mInitTrimOutTime = j2;
        this.mRealTrimInTime = 0L;
        this.mTrimTouchView.i(j2, 0L, 0L, j2);
        this.mTrimTouchView.setTrimPositionChangeListener(this);
        long j3 = this.mTrimOutTime;
        this.mPixelPerMicrosecond = (this.mFrameRv.getWidth() - oth.a(getContext(), 96.0f)) / (1000 * j3);
        this.mTrimTime.setText(r(j3 - this.mTrimInTime));
        w();
    }

    public final void setCancelDoneClickListener(@NotNull b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    public final void t(@NotNull String srcPath, @NotNull File tempFile, @NotNull OutConfig outConfig, @NotNull FFMpegUtils.VideoCuttingInterface callback) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(tempFile, "tempFile");
        Intrinsics.checkNotNullParameter(outConfig, "outConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        f2b.o("ControlBarView", "onDone: " + this.mTrimInTime + " -- " + this.mTrimOutTime);
        FFMpegUtils fFMpegUtils = FFMpegUtils.INSTANCE;
        String absolutePath = tempFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        fFMpegUtils.cutting(srcPath, absolutePath, this.mTrimInTime, this.mTrimOutTime, outConfig, callback);
    }

    public final void u() {
        PlayManager playManager = this.mPlayManager;
        if (playManager != null) {
            this.mTrimTouchView.j(playManager.getCurrTimestamp() - this.mTrimInTime);
            this.mPlayTrim = true;
            w();
        }
    }

    public final void v(long currentTime) {
        PlayManager playManager;
        this.mTrimTouchView.j(currentTime - this.mTrimInTime);
        if (currentTime < this.mTrimOutTime || (playManager = this.mPlayManager) == null) {
            return;
        }
        playManager.pause();
        IPaly.DefaultImpls.seekTo$default(playManager, this.mTrimOutTime, null, 2, null);
        w();
    }

    public final void w() {
        PlayManager playManager = this.mPlayManager;
        if (playManager != null) {
            f2b.o("ControlBarView", "onPlayStatusChange " + playManager.getPlayerState());
            if (Intrinsics.areEqual(playManager.getPlayerState(), PlayerState.Playing.INSTANCE)) {
                this.mTitleIv.setImageDrawable(getResources().getDrawable(R$drawable.watch_face_video_playing));
            } else {
                this.mTitleIv.setImageDrawable(getResources().getDrawable(R$drawable.watch_face_video_paused));
            }
        }
    }

    public final void x(@NotNull List<VideoBean> videoList) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        FramePreviewAdapter framePreviewAdapter = this.mAdapter;
        if (framePreviewAdapter != null) {
            framePreviewAdapter.u(videoList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTrimInTime = -1L;
        this.mTrimOutTime = -1L;
        this.mInitTrimInTime = -1L;
        this.mInitTrimOutTime = -1L;
        this.mPixelPerMicrosecond = 7.2E-5d;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.watch_face_layout_video_edit_controller2, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.middleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTrimTime = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.frameRv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.mFrameRv = recyclerView;
        View viewFindViewById3 = viewInflate.findViewById(R$id.touchView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mTrimTouchView = (VideoTrimTouchView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.titleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.mTitleIv = imageView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.ControlBarView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                if (dx == 0) {
                    return;
                }
                long jRoundToLong = MathKt.roundToLong((dx / ControlBarView.this.mPixelPerMicrosecond) / 1000);
                f2b.o("ControlBarView", "onScrolled: " + dx + ", time: " + jRoundToLong);
                ControlBarView controlBarView = ControlBarView.this;
                controlBarView.mRealTrimInTime = controlBarView.mRealTrimInTime + jRoundToLong;
                ControlBarView controlBarView2 = ControlBarView.this;
                controlBarView2.mTrimInTime = controlBarView2.mTrimInTime + jRoundToLong;
                ControlBarView.this.mTrimOutTime += jRoundToLong;
                PlayManager playManager = ControlBarView.this.mPlayManager;
                if (playManager != null) {
                    ControlBarView controlBarView3 = ControlBarView.this;
                    IPaly.DefaultImpls.seekTo$default(playManager, controlBarView3.mRealTrimInTime, null, 2, null);
                    f2b.o("ControlBarView", "onScroll realTime: " + controlBarView3.mRealTrimInTime + ", inTime: " + controlBarView3.mTrimInTime + ", outTime: " + controlBarView3.mTrimOutTime + ", curTime: " + playManager.getCurrTimestamp());
                }
            }
        });
        FramePreviewAdapter framePreviewAdapter = new FramePreviewAdapter();
        this.mAdapter = framePreviewAdapter;
        recyclerView.setAdapter(framePreviewAdapter);
        ((TextView) viewInflate.findViewById(R$id.cancelTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.i74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControlBarView.g(this.i, view);
            }
        });
        ((TextView) viewInflate.findViewById(R$id.nextTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControlBarView.h(this.i, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControlBarView.i(this.i, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTrimInTime = -1L;
        this.mTrimOutTime = -1L;
        this.mInitTrimInTime = -1L;
        this.mInitTrimOutTime = -1L;
        this.mPixelPerMicrosecond = 7.2E-5d;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.watch_face_layout_video_edit_controller2, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.middleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mTrimTime = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.frameRv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.mFrameRv = recyclerView;
        View viewFindViewById3 = viewInflate.findViewById(R$id.touchView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mTrimTouchView = (VideoTrimTouchView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.titleTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.mTitleIv = imageView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.view.ControlBarView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                if (dx == 0) {
                    return;
                }
                long jRoundToLong = MathKt.roundToLong((dx / ControlBarView.this.mPixelPerMicrosecond) / 1000);
                f2b.o("ControlBarView", "onScrolled: " + dx + ", time: " + jRoundToLong);
                ControlBarView controlBarView = ControlBarView.this;
                controlBarView.mRealTrimInTime = controlBarView.mRealTrimInTime + jRoundToLong;
                ControlBarView controlBarView2 = ControlBarView.this;
                controlBarView2.mTrimInTime = controlBarView2.mTrimInTime + jRoundToLong;
                ControlBarView.this.mTrimOutTime += jRoundToLong;
                PlayManager playManager = ControlBarView.this.mPlayManager;
                if (playManager != null) {
                    ControlBarView controlBarView3 = ControlBarView.this;
                    IPaly.DefaultImpls.seekTo$default(playManager, controlBarView3.mRealTrimInTime, null, 2, null);
                    f2b.o("ControlBarView", "onScroll realTime: " + controlBarView3.mRealTrimInTime + ", inTime: " + controlBarView3.mTrimInTime + ", outTime: " + controlBarView3.mTrimOutTime + ", curTime: " + playManager.getCurrTimestamp());
                }
            }
        });
        FramePreviewAdapter framePreviewAdapter = new FramePreviewAdapter();
        this.mAdapter = framePreviewAdapter;
        recyclerView.setAdapter(framePreviewAdapter);
        ((TextView) viewInflate.findViewById(R$id.cancelTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.i74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControlBarView.g(this.i, view);
            }
        });
        ((TextView) viewInflate.findViewById(R$id.nextTv)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControlBarView.h(this.i, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControlBarView.i(this.i, view);
            }
        });
    }
}

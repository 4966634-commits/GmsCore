package com.heytap.sporthealth.blib.weiget.player;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.health.ui.R$string;
import com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView;
import com.heytap.sporthealth.blib.weiget.player.PlayerView;
import com.oplus.aiunit.vision.qxn;
import com.oplus.aiunit.vision.xt7;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\"J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010\u001a¨\u0006B"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/player/PlayerView;", "Lcom/heytap/sporthealth/blib/weiget/player/MediaPlayerTextureView;", "Lcom/heytap/sporthealth/blib/weiget/player/IVideoPlayer;", "Lcom/heytap/sporthealth/blib/weiget/player/MediaPlayerTextureView$IVideoState;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "ev", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/net/Uri;", "uri", "", "setUri", "(Landroid/net/Uri;)V", "Landroid/media/MediaPlayer;", "getMedalPlayer", "()Landroid/media/MediaPlayer;", "Lcom/heytap/sporthealth/blib/weiget/player/IVideoListener;", "listener", "setVideoListener", "(Lcom/heytap/sporthealth/blib/weiget/player/IVideoListener;)V", "", DBHealthReviewPlan.TITLE, "Lkotlin/Function0;", "onNavigationBack", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "F3", "()V", "K2", "W4", "Landroid/view/ViewGroup;", "parent", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/ViewGroup;)V", "", "progress", "setDownloadProgress", "(I)V", "Lcom/heytap/sporthealth/blib/weiget/player/JMediaController;", "f0", "Lcom/heytap/sporthealth/blib/weiget/player/JMediaController;", "mJMediaController", "Landroid/view/View;", "g0", "Landroid/view/View;", "mDownloadView", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "h0", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "mProgressBar", "Landroid/widget/TextView;", "i0", "Landroid/widget/TextView;", "mProgressBarTv", "j0", "Lcom/heytap/sporthealth/blib/weiget/player/IVideoListener;", "getListener", "()Lcom/heytap/sporthealth/blib/weiget/player/IVideoListener;", "setListener", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PlayerView extends MediaPlayerTextureView implements IVideoPlayer, MediaPlayerTextureView.IVideoState {

    /* renamed from: f0, reason: from kotlin metadata */
    @Nullable
    public JMediaController mJMediaController;

    /* renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public View mDownloadView;

    /* renamed from: h0, reason: from kotlin metadata */
    @Nullable
    public COUIHorizontalProgressBar mProgressBar;

    /* renamed from: i0, reason: from kotlin metadata */
    @Nullable
    public TextView mProgressBarTv;

    /* renamed from: j0, reason: from kotlin metadata */
    @Nullable
    public IVideoListener listener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PlayerView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void D(JMediaController jMediaController, String str, final Function0 function0) {
        View viewM = jMediaController.m(R$id.lib_ui_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewM, "findView(...)");
        Toolbar toolbar = (Toolbar) viewM;
        toolbar.setTitleTextColor(-1);
        if (str == null) {
            str = "";
        }
        toolbar.setTitle(str);
        qxn.b(toolbar, -1);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jpe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayerView.E(function0, view);
            }
        });
    }

    public static final void E(Function0 function0, View view) {
        function0.invoke();
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.IVideoState
    public void F3() {
        IVideoListener iVideoListener = this.listener;
        if (iVideoListener != null) {
            iVideoListener.onStart();
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.IVideoState
    public void K2() {
        IVideoListener iVideoListener = this.listener;
        if (iVideoListener != null) {
            iVideoListener.onPause();
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.IVideoState
    public void W4() {
        IVideoListener iVideoListener = this.listener;
        if (iVideoListener != null) {
            iVideoListener.onComplete();
        }
        this.mJMediaController = null;
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.IVideoPlayer
    public void a(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.mDownloadView == null) {
            View viewInflate = View.inflate(parent.getContext(), R$layout.lib_ui_course_video_download, parent);
            this.mDownloadView = viewInflate;
            Intrinsics.checkNotNull(viewInflate);
            this.mProgressBarTv = (TextView) viewInflate.findViewById(R$id.lib_ui_tv_download_progress_msg);
            View view = this.mDownloadView;
            Intrinsics.checkNotNull(view);
            COUIHorizontalProgressBar cOUIHorizontalProgressBar = (COUIHorizontalProgressBar) view.findViewById(R$id.lib_ui_course_video_download);
            this.mProgressBar = cOUIHorizontalProgressBar;
            Intrinsics.checkNotNull(cOUIHorizontalProgressBar);
            cOUIHorizontalProgressBar.setMax(100);
            COUIHorizontalProgressBar cOUIHorizontalProgressBar2 = this.mProgressBar;
            Intrinsics.checkNotNull(cOUIHorizontalProgressBar2);
            cOUIHorizontalProgressBar2.setIndeterminate(false);
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.IVideoPlayer
    public void b(@Nullable final String title, @NotNull final Function0<Unit> onNavigationBack) {
        Intrinsics.checkNotNullParameter(onNavigationBack, "onNavigationBack");
        if (this.mJMediaController == null) {
            final JMediaController jMediaController = new JMediaController(getContext());
            this.mJMediaController = jMediaController;
            jMediaController.post(new Runnable() { // from class: com.oplus.aiunit.vision.ipe
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.D(jMediaController, title, onNavigationBack);
                }
            });
            setMediaController(jMediaController);
        }
        JMediaController jMediaController2 = this.mJMediaController;
        if (jMediaController2 != null) {
            jMediaController2.show();
        }
    }

    @Nullable
    public final IVideoListener getListener() {
        return this.listener;
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.IVideoPlayer
    @Nullable
    public MediaPlayer getMedalPlayer() {
        return getMediaPlayer();
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent ev) {
        if (this.mJMediaController != null) {
            return super.onTouchEvent(ev);
        }
        return false;
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.IVideoPlayer
    public void setDownloadProgress(int progress) {
        COUIHorizontalProgressBar cOUIHorizontalProgressBar = this.mProgressBar;
        if (cOUIHorizontalProgressBar != null) {
            cOUIHorizontalProgressBar.setProgress(progress);
        }
        TextView textView = this.mProgressBarTv;
        if (textView != null) {
            textView.setText(xt7.g(R$string.fit_download_progress_tip, Integer.valueOf(progress)));
        }
    }

    public final void setListener(@Nullable IVideoListener iVideoListener) {
        this.listener = iVideoListener;
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.IVideoPlayer
    public void setUri(@NotNull Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        setVideoURI(uri);
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.IVideoPlayer
    public void setVideoListener(@NotNull IVideoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public /* synthetic */ PlayerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setVideoState(this);
    }
}

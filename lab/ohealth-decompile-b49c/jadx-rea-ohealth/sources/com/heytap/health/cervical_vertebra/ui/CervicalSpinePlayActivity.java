package com.heytap.health.cervical_vertebra.ui;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CervicalSpine;
import com.heytap.health.cervical_vertebra.ui.CervicalSpinePlayActivity;
import com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel;
import com.heytap.health.cervical_vertebra.widget.CervicalSpineMediaController;
import com.heytap.health.ui.R$id;
import com.heytap.sporthealth.blib.basic.BasicViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicActivity;
import com.heytap.sporthealth.blib.weiget.player.JMediaController;
import com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView;
import com.oplus.aiunit.vision.d43;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.qxn;
import com.platform.account.webview.constant.Constants;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001a\u0010\bJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\bJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\bJ\u000f\u0010\u001e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010 \u001a\u00020\tH\u0014¢\u0006\u0004\b \u0010\bJ\u000f\u0010!\u001a\u00020\fH\u0014¢\u0006\u0004\b!\u0010\u000eJ\u001d\u0010#\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\"H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0014¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010+J)\u00100\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b4\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\"\u0010a\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010\u0015R\"\u0010e\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010]\u001a\u0004\bc\u0010_\"\u0004\bd\u0010\u0015R\"\u0010i\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010]\u001a\u0004\bg\u0010_\"\u0004\bh\u0010\u0015¨\u0006j"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CervicalSpinePlayActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicActivity;", "Lcom/heytap/sporthealth/blib/basic/BasicViewModel;", "", "Lcom/heytap/sporthealth/blib/weiget/player/MediaPlayerTextureView$IVideoState;", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "Lcom/coui/appcompat/seekbar/COUISeekBar$l;", "<init>", "()V", "", "kb", "ib", "", "qb", "()I", "jb", "pb", "rb", "", "isWear", "ob", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "F3", "K2", "W4", "onPause", Constants.JS_ACTION_ON_RESUME, "onDestroy", "Ra", "Ljava/lang/Class;", "Oa", "()Ljava/lang/Class;", "Qa", "", "Xa", "()Ljava/lang/CharSequence;", "focusChange", "onAudioFocusChange", "(I)V", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "p0", "p1", "p2", "X6", "(Lcom/coui/appcompat/seekbar/COUISeekBar;IZ)V", "z9", "(Lcom/coui/appcompat/seekbar/COUISeekBar;)V", "y6", "Lcom/heytap/sporthealth/blib/weiget/player/MediaPlayerTextureView;", "o", "Lcom/heytap/sporthealth/blib/weiget/player/MediaPlayerTextureView;", "mVideoView", "Lcom/heytap/sporthealth/blib/weiget/player/JMediaController;", TtmlNode.TAG_P, "Lcom/heytap/sporthealth/blib/weiget/player/JMediaController;", "mMediaController", "Landroid/view/View;", "q", "Landroid/view/View;", "mRetryBtn", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "r", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "mProgressBar", "Landroid/widget/TextView;", CmcdData.STREAMING_FORMAT_SS, "Landroid/widget/TextView;", "mProgressBarTv", "Lcom/heytap/health/cervical_vertebra/bean/CervicalSpine;", "t", "Lcom/heytap/health/cervical_vertebra/bean/CervicalSpine;", "mCervicalSpine", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "u", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "mHandsetViewModel", "Landroid/media/AudioManager;", "v", "Landroid/media/AudioManager;", "mAudioManager", "Landroid/media/AudioFocusRequest;", "w", "Landroid/media/AudioFocusRequest;", "mAudioFocusRequest", "x", "Ljava/lang/Object;", "mFocusLock", "y", "Z", "getMPlaybackDelayed", "()Z", "setMPlaybackDelayed", "mPlaybackDelayed", "z", "getMPlaybackNowAuthorized", "setMPlaybackNowAuthorized", "mPlaybackNowAuthorized", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getMResumeOnFocusGain", "setMResumeOnFocusGain", "mResumeOnFocusGain", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CervicalSpinePlayActivity extends BasicActivity<BasicViewModel<Object>, Object> implements MediaPlayerTextureView.IVideoState, AudioManager.OnAudioFocusChangeListener, COUISeekBar.l {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean mResumeOnFocusGain;

    /* renamed from: o, reason: from kotlin metadata */
    public MediaPlayerTextureView mVideoView;

    /* renamed from: p, reason: from kotlin metadata */
    public JMediaController mMediaController;

    /* renamed from: q, reason: from kotlin metadata */
    public View mRetryBtn;

    /* renamed from: r, reason: from kotlin metadata */
    public COUIHorizontalProgressBar mProgressBar;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView mProgressBarTv;

    /* renamed from: t, reason: from kotlin metadata */
    public CervicalSpine mCervicalSpine;

    /* renamed from: u, reason: from kotlin metadata */
    public HandsetStateViewModel mHandsetViewModel;

    /* renamed from: v, reason: from kotlin metadata */
    public AudioManager mAudioManager;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public AudioFocusRequest mAudioFocusRequest;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Object mFocusLock = new Object();

    /* renamed from: y, reason: from kotlin metadata */
    public boolean mPlaybackDelayed;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean mPlaybackNowAuthorized;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.ui.CervicalSpinePlayActivity$onCreate$1, reason: invalid class name */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, CervicalSpinePlayActivity.class, "onHandsetWearChange", "onHandsetWearChange(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws IllegalStateException {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) throws IllegalStateException {
            ((CervicalSpinePlayActivity) this.receiver).ob(z);
        }
    }

    private final void kb() {
        Serializable serializableExtra = getIntent().getSerializableExtra("cervical_spine");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.heytap.health.cervical_vertebra.bean.CervicalSpine");
        this.mCervicalSpine = (CervicalSpine) serializableExtra;
    }

    public static final void lb(final CervicalSpinePlayActivity cervicalSpinePlayActivity) {
        JMediaController jMediaController = cervicalSpinePlayActivity.mMediaController;
        JMediaController jMediaController2 = null;
        if (jMediaController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            jMediaController = null;
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) jMediaController.m(R$id.lib_ui_toolbar);
        cOUIToolbar.setTitle(cervicalSpinePlayActivity.Xa());
        JMediaController jMediaController3 = cervicalSpinePlayActivity.mMediaController;
        if (jMediaController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            jMediaController3 = null;
        }
        jMediaController3.findViewById(R$id.lib_ui_video_top_mask).setVisibility(4);
        JMediaController jMediaController4 = cervicalSpinePlayActivity.mMediaController;
        if (jMediaController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
        } else {
            jMediaController2 = jMediaController4;
        }
        jMediaController2.n();
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.f33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CervicalSpinePlayActivity.mb(this.i, view);
            }
        });
    }

    public static final void mb(CervicalSpinePlayActivity cervicalSpinePlayActivity, View view) {
        cervicalSpinePlayActivity.rb();
    }

    public static final void nb(CervicalSpinePlayActivity cervicalSpinePlayActivity, View view) {
        cervicalSpinePlayActivity.findViewById(com.heytap.health.cervical_vertebra.R$id.download_views_group).setVisibility(0);
        cervicalSpinePlayActivity.findViewById(com.heytap.health.cervical_vertebra.R$id.download_error_views_group).setVisibility(8);
    }

    public static final void sb(CervicalSpinePlayActivity cervicalSpinePlayActivity, DialogInterface dialogInterface) throws IllegalStateException {
        MediaPlayerTextureView mediaPlayerTextureView = cervicalSpinePlayActivity.mVideoView;
        JMediaController jMediaController = null;
        if (mediaPlayerTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView = null;
        }
        mediaPlayerTextureView.pause();
        JMediaController jMediaController2 = cervicalSpinePlayActivity.mMediaController;
        if (jMediaController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
        } else {
            jMediaController = jMediaController2;
        }
        jMediaController.b();
    }

    public static final void tb(CervicalSpinePlayActivity cervicalSpinePlayActivity, DialogInterface dialogInterface, int i) throws IllegalStateException {
        MediaPlayerTextureView mediaPlayerTextureView = cervicalSpinePlayActivity.mVideoView;
        JMediaController jMediaController = null;
        if (mediaPlayerTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView = null;
        }
        mediaPlayerTextureView.start();
        JMediaController jMediaController2 = cervicalSpinePlayActivity.mMediaController;
        if (jMediaController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
        } else {
            jMediaController = jMediaController2;
        }
        jMediaController.c(0);
    }

    public static final void ub(CervicalSpinePlayActivity cervicalSpinePlayActivity, DialogInterface dialogInterface, int i) {
        cervicalSpinePlayActivity.finish();
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.IVideoState
    public void F3() {
        l33.INSTANCE.b("onMediaStart");
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.IVideoState
    public void K2() {
        l33.INSTANCE.b("onMediaPause");
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    @Nullable
    public Class<BasicViewModel<Object>> Oa() {
        return null;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Qa() {
        return R$layout.activity_cervical_spine_play;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Ra() {
        return R$layout.activity_cervical_spine_play;
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.IVideoState
    public void W4() {
        pb();
        l33.INSTANCE.b("onMediaCompletion");
        Intent intent = new Intent(this, (Class<?>) CalibrationResultActivity.class);
        intent.putExtra("pageFrom", 2);
        startActivity(intent);
        finish();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.l
    public void X6(@Nullable COUISeekBar p0, int p1, boolean p2) {
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    @NotNull
    public CharSequence Xa() {
        CervicalSpine cervicalSpine = this.mCervicalSpine;
        if (cervicalSpine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpine");
            cervicalSpine = null;
        }
        String string = getString(cervicalSpine.getTitle());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void ib() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        findViewById(com.heytap.health.cervical_vertebra.R$id.download_views_group).setVisibility(8);
        findViewById(com.heytap.health.cervical_vertebra.R$id.download_error_views_group).setVisibility(8);
        jb();
        MediaPlayerTextureView mediaPlayerTextureView = this.mVideoView;
        MediaPlayerTextureView mediaPlayerTextureView2 = null;
        if (mediaPlayerTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView = null;
        }
        String strE = d43.a.e();
        CervicalSpine cervicalSpine = this.mCervicalSpine;
        if (cervicalSpine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCervicalSpine");
            cervicalSpine = null;
        }
        mediaPlayerTextureView.setVideoPath(strE + cervicalSpine.getUrl());
        MediaPlayerTextureView mediaPlayerTextureView3 = this.mVideoView;
        if (mediaPlayerTextureView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
        } else {
            mediaPlayerTextureView2 = mediaPlayerTextureView3;
        }
        mediaPlayerTextureView2.start();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void initView() {
        View viewFindViewById = findViewById(com.heytap.health.cervical_vertebra.R$id.video_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        MediaPlayerTextureView mediaPlayerTextureView = (MediaPlayerTextureView) viewFindViewById;
        this.mVideoView = mediaPlayerTextureView;
        View view = null;
        if (mediaPlayerTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView = null;
        }
        mediaPlayerTextureView.setVideoState(this);
        CervicalSpineMediaController cervicalSpineMediaController = new CervicalSpineMediaController(this);
        this.mMediaController = cervicalSpineMediaController;
        cervicalSpineMediaController.post(new Runnable() { // from class: com.oplus.aiunit.vision.d33
            @Override // java.lang.Runnable
            public final void run() {
                CervicalSpinePlayActivity.lb(this.i);
            }
        });
        JMediaController jMediaController = this.mMediaController;
        if (jMediaController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            jMediaController = null;
        }
        jMediaController.setOnVideoProgressChangeListener(this);
        JMediaController jMediaController2 = this.mMediaController;
        if (jMediaController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            jMediaController2 = null;
        }
        jMediaController2.setWithLinkageWithWatch(false);
        MediaPlayerTextureView mediaPlayerTextureView2 = this.mVideoView;
        if (mediaPlayerTextureView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView2 = null;
        }
        JMediaController jMediaController3 = this.mMediaController;
        if (jMediaController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            jMediaController3 = null;
        }
        mediaPlayerTextureView2.setMediaController(jMediaController3);
        View viewFindViewById2 = findViewById(com.heytap.health.cervical_vertebra.R$id.video_download);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        COUIHorizontalProgressBar cOUIHorizontalProgressBar = (COUIHorizontalProgressBar) viewFindViewById2;
        this.mProgressBar = cOUIHorizontalProgressBar;
        if (cOUIHorizontalProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProgressBar");
            cOUIHorizontalProgressBar = null;
        }
        cOUIHorizontalProgressBar.setMax(100);
        View viewFindViewById3 = findViewById(com.heytap.health.cervical_vertebra.R$id.download_progress_msg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mProgressBarTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(com.heytap.health.cervical_vertebra.R$id.download_retry);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mRetryBtn = viewFindViewById4;
        if (viewFindViewById4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRetryBtn");
        } else {
            view = viewFindViewById4;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.e33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CervicalSpinePlayActivity.nb(this.i, view2);
            }
        });
        findViewById(com.heytap.health.cervical_vertebra.R$id.download_views_group).setVisibility(8);
        findViewById(com.heytap.health.cervical_vertebra.R$id.download_error_views_group).setVisibility(8);
    }

    public final void jb() {
        int iQb = qb();
        l33.INSTANCE.b(">= O focus result: " + iQb);
        synchronized (this.mFocusLock) {
            try {
                if (iQb == 0) {
                    this.mPlaybackNowAuthorized = false;
                } else if (iQb == 1) {
                    this.mPlaybackNowAuthorized = true;
                    MediaPlayerTextureView mediaPlayerTextureView = this.mVideoView;
                    if (mediaPlayerTextureView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
                        mediaPlayerTextureView = null;
                    }
                    mediaPlayerTextureView.start();
                } else if (iQb == 2) {
                    this.mPlaybackDelayed = true;
                    this.mPlaybackNowAuthorized = false;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void ob(boolean isWear) throws IllegalStateException {
        l33.Companion companion = l33.INSTANCE;
        companion.b("isWear: " + isWear);
        if (getLifecycle().getState() != Lifecycle.State.RESUMED) {
            companion.c("CervicalSpinePlayActivity not on resumed");
            return;
        }
        JMediaController jMediaController = null;
        if (!isWear) {
            MediaPlayerTextureView mediaPlayerTextureView = this.mVideoView;
            if (mediaPlayerTextureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
                mediaPlayerTextureView = null;
            }
            if (mediaPlayerTextureView.isPlaying()) {
                MediaPlayerTextureView mediaPlayerTextureView2 = this.mVideoView;
                if (mediaPlayerTextureView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
                    mediaPlayerTextureView2 = null;
                }
                mediaPlayerTextureView2.pause();
                JMediaController jMediaController2 = this.mMediaController;
                if (jMediaController2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
                } else {
                    jMediaController = jMediaController2;
                }
                jMediaController.b();
                return;
            }
            return;
        }
        MediaPlayerTextureView mediaPlayerTextureView3 = this.mVideoView;
        if (mediaPlayerTextureView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView3 = null;
        }
        if (mediaPlayerTextureView3.isPlaying()) {
            return;
        }
        int iQb = qb();
        companion.b("onHandsetWearChange requestFocus result=" + iQb);
        if (iQb == 1) {
            MediaPlayerTextureView mediaPlayerTextureView4 = this.mVideoView;
            if (mediaPlayerTextureView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
                mediaPlayerTextureView4 = null;
            }
            mediaPlayerTextureView4.start();
            JMediaController jMediaController3 = this.mMediaController;
            if (jMediaController3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            } else {
                jMediaController = jMediaController3;
            }
            jMediaController.c(0);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int focusChange) throws IllegalStateException {
        l33.INSTANCE.b("onAudioFocusChange: " + focusChange);
        JMediaController jMediaController = null;
        if (focusChange == -2) {
            synchronized (this.mFocusLock) {
                this.mResumeOnFocusGain = true;
                this.mPlaybackDelayed = false;
                Unit unit = Unit.INSTANCE;
            }
            MediaPlayerTextureView mediaPlayerTextureView = this.mVideoView;
            if (mediaPlayerTextureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
                mediaPlayerTextureView = null;
            }
            mediaPlayerTextureView.pause();
            JMediaController jMediaController2 = this.mMediaController;
            if (jMediaController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            } else {
                jMediaController = jMediaController2;
            }
            jMediaController.b();
            return;
        }
        if (focusChange == -1) {
            synchronized (this.mFocusLock) {
                this.mResumeOnFocusGain = false;
                this.mPlaybackDelayed = false;
                Unit unit2 = Unit.INSTANCE;
            }
            MediaPlayerTextureView mediaPlayerTextureView2 = this.mVideoView;
            if (mediaPlayerTextureView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
                mediaPlayerTextureView2 = null;
            }
            mediaPlayerTextureView2.pause();
            JMediaController jMediaController3 = this.mMediaController;
            if (jMediaController3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            } else {
                jMediaController = jMediaController3;
            }
            jMediaController.b();
            return;
        }
        if (focusChange != 1) {
            return;
        }
        if (this.mPlaybackDelayed || this.mResumeOnFocusGain) {
            synchronized (this.mFocusLock) {
                this.mPlaybackDelayed = false;
                this.mResumeOnFocusGain = false;
                Unit unit3 = Unit.INSTANCE;
            }
            MediaPlayerTextureView mediaPlayerTextureView3 = this.mVideoView;
            if (mediaPlayerTextureView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
                mediaPlayerTextureView3 = null;
            }
            mediaPlayerTextureView3.start();
            JMediaController jMediaController4 = this.mMediaController;
            if (jMediaController4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            } else {
                jMediaController = jMediaController4;
            }
            jMediaController.c(0);
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"AutoDispose"})
    public void onCreate(@Nullable Bundle savedInstanceState) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        getWindow().addFlags(128);
        qxn.e(getWindow());
        kb();
        super.onCreate(savedInstanceState);
        initView();
        Object systemService = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.mAudioManager = (AudioManager) systemService;
        HandsetStateViewModel handsetStateViewModel = (HandsetStateViewModel) ViewModelProviders.of(this).get(HandsetStateViewModel.class);
        this.mHandsetViewModel = handsetStateViewModel;
        if (handsetStateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHandsetViewModel");
            handsetStateViewModel = null;
        }
        handsetStateViewModel.x().observe(this, new a(new AnonymousClass1(this)));
        ib();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IllegalStateException {
        pb();
        MediaPlayerTextureView mediaPlayerTextureView = this.mVideoView;
        if (mediaPlayerTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView = null;
        }
        mediaPlayerTextureView.release();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IllegalStateException {
        super.onPause();
        MediaPlayerTextureView mediaPlayerTextureView = this.mVideoView;
        JMediaController jMediaController = null;
        if (mediaPlayerTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView = null;
        }
        if (mediaPlayerTextureView.isPlaying()) {
            MediaPlayerTextureView mediaPlayerTextureView2 = this.mVideoView;
            if (mediaPlayerTextureView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
                mediaPlayerTextureView2 = null;
            }
            mediaPlayerTextureView2.pause();
            JMediaController jMediaController2 = this.mMediaController;
            if (jMediaController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
            } else {
                jMediaController = jMediaController2;
            }
            jMediaController.b();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalStateException {
        super.onResume();
        int iQb = qb();
        l33.INSTANCE.b("onResume requestFocus result=" + iQb);
        MediaPlayerTextureView mediaPlayerTextureView = this.mVideoView;
        JMediaController jMediaController = null;
        if (mediaPlayerTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView = null;
        }
        if (mediaPlayerTextureView.isPlaying() || iQb != 1) {
            return;
        }
        MediaPlayerTextureView mediaPlayerTextureView2 = this.mVideoView;
        if (mediaPlayerTextureView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoView");
            mediaPlayerTextureView2 = null;
        }
        mediaPlayerTextureView2.start();
        JMediaController jMediaController2 = this.mMediaController;
        if (jMediaController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMediaController");
        } else {
            jMediaController = jMediaController2;
        }
        jMediaController.c(0);
    }

    public final void pb() {
        AudioFocusRequest audioFocusRequest = this.mAudioFocusRequest;
        if (audioFocusRequest != null) {
            AudioManager audioManager = this.mAudioManager;
            if (audioManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
                audioManager = null;
            }
            int iAbandonAudioFocusRequest = audioManager.abandonAudioFocusRequest(audioFocusRequest);
            l33.INSTANCE.b(">= O releaseAudioFocus: " + iAbandonAudioFocusRequest);
        }
    }

    public final int qb() {
        if (this.mAudioFocusRequest == null) {
            this.mAudioFocusRequest = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this).build();
        }
        AudioManager audioManager = this.mAudioManager;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
            audioManager = null;
        }
        AudioFocusRequest audioFocusRequest = this.mAudioFocusRequest;
        Intrinsics.checkNotNull(audioFocusRequest);
        return audioManager.requestAudioFocus(audioFocusRequest);
    }

    public final void rb() {
        COUIAlertDialogBuilder title = new HealthAlertDialogBuilder(this).setTitle(R$string.health_cervical_vertebra_play_confirm_quit);
        title.setPositiveButton(R$string.health_cervical_vertebra_play_quit_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.g33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws IllegalStateException {
                CervicalSpinePlayActivity.tb(this.i, dialogInterface, i);
            }
        }).setNegativeButton(getString(R$string.health_cervical_vertebra_play_quit), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.h33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CervicalSpinePlayActivity.ub(this.i, dialogInterface, i);
            }
        }).setCancelable(false);
        AlertDialog alertDialogCreate = title.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.oplus.aiunit.vision.i33
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) throws IllegalStateException {
                CervicalSpinePlayActivity.sb(this.a, dialogInterface);
            }
        });
        alertDialogCreate.show();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.l
    public void y6(@Nullable COUISeekBar p0) {
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.l
    public void z9(@Nullable COUISeekBar p0) {
    }
}

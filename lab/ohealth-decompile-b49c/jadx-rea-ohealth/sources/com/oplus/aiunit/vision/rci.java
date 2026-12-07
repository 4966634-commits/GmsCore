package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskStage;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager;
import com.heytap.health.watch.watchface.business.view.TaskCircleProgressView;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\b\u0004\n\u0002\b\u0006*\u0004\u009a\u0001\u009e\u0001\b\u0007\u0018\u0000 ¢\u00012\u00020\u0001:\u0002ZXB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b$\u0010 J\u0017\u0010%\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010(\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\nJ\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010\u000eJ\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\nJ\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\nJ\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\nJ\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b2\u0010&J\u0019\u00103\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\nJ\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\nJ\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\nJ\u000f\u00109\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010\nJ\u0017\u0010;\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u001aH\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\nJ\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\nJ\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\nJ\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\nJ\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\nJ\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u001aH\u0002¢\u0006\u0004\bB\u0010CJ'\u0010F\u001a\u00020\b2\u0006\u0010D\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\b¢\u0006\u0004\bH\u0010\nJ\r\u0010I\u001a\u00020\b¢\u0006\u0004\bI\u0010\nJ\r\u0010J\u001a\u00020\b¢\u0006\u0004\bJ\u0010\nJ\u000f\u0010K\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\b¢\u0006\u0004\bM\u0010\nJ\r\u0010N\u001a\u00020\u000b¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\b¢\u0006\u0004\bP\u0010\nJ7\u0010V\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\u00172\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u00172\u0006\u0010S\u001a\u00020\u00172\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\b0T¢\u0006\u0004\bV\u0010WR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010D\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u00105R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010HR\u0016\u0010j\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010HR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010HR\u0016\u0010v\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010HR\u0018\u0010y\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010fR\u001a\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010fR\u0018\u0010\u008b\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u00106R\u0018\u0010\u008d\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u00106R\u0018\u0010\u008f\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u00106R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0080\u0001R\u0018\u0010\u0096\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010HR\u001d\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\b0T8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001¨\u0006£\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/rci;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager;", "taskManager", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager;)V", "", "d0", "()V", "", StravaActivity.FORCE, "a0", "(Z)V", "", "requestedId", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;", "status", "Lcom/oplus/aiunit/vision/afi;", "u0", "(JLcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;)Lcom/oplus/aiunit/vision/afi;", "", "", "shareCode", "expireTimeMillis", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "q0", "(ILjava/lang/String;Ljava/lang/Long;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "snapshot", "previewPath", "w0", "(Lcom/oplus/aiunit/vision/afi;Ljava/lang/String;)V", "Q", "(Lcom/oplus/aiunit/vision/afi;)Z", "intentPreviewPath", "G", "H", "(Lcom/oplus/aiunit/vision/afi;)V", "j0", "A0", "M", "enabled", "h0", "n0", "N", "R", "widthPx", ExifInterface.LONGITUDE_EAST, "(I)V", "x0", "f0", "(Lcom/oplus/aiunit/vision/afi;)Ljava/lang/String;", "J", "I", "c0", "e0", "L", "stage", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;)V", "r0", "t0", "g0", "s0", "K", "P", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;)Z", "shareId", "source", UserInfo.SEX_FEMALE, "(JLjava/lang/String;Ljava/lang/String;)V", "Z", "Y", "v0", "p0", "()Lcom/oplus/aiunit/vision/afi;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, UserInfo.SEX_OTHER, "()Z", "i0", DBHealthReviewPlan.TITLE, "message", "button", "Lkotlin/Function0;", "onConfirm", "k0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/appcompat/app/AppCompatActivity;", "b", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager;", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "handler", "Lcom/oplus/aiunit/vision/yei;", "d", "Lcom/oplus/aiunit/vision/yei;", "statusRepository", "e", "f", "Ljava/lang/String;", "g", "bound", CmcdData.STREAMING_FORMAT_HLS, "resumed", "Lcom/oplus/aiunit/vision/hei;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/hei;", "posterController", "Lcom/oplus/aiunit/vision/rci$b;", "j", "Lcom/oplus/aiunit/vision/rci$b;", "posterImageKey", "k", "tickerScheduled", CmcdData.STREAM_TYPE_LIVE, "serverPollScheduled", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "failureDialogStage", "Landroidx/appcompat/app/AlertDialog;", "n", "Landroidx/appcompat/app/AlertDialog;", "shareDialog", "Lio/reactivex/rxjava3/disposables/a;", "o", "Lio/reactivex/rxjava3/disposables/a;", "blurDisposable", "Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "Landroid/graphics/Bitmap;", "blurredPreview", "q", "blurSourceKey", "r", "blurFailedKey", CmcdData.STREAMING_FORMAT_SS, "blurGeneration", "t", "watchScreenWidthPx", "u", "watchScreenHeightPx", "v", "Lcom/oplus/aiunit/vision/afi;", "serverSnapshot", "w", "statusDisposable", "x", "statusQueryInFlight", "y", "Lkotlin/jvm/functions/Function0;", "listener", "com/oplus/aiunit/vision/rci$g", "z", "Lcom/oplus/aiunit/vision/rci$g;", "ticker", "com/oplus/aiunit/vision/rci$f", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/rci$f;", "serverPoller", "B", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareDetailPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareDetailPresenter.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/detail/ShareDetailPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,801:1\n1#2:802\n*E\n"})
/* loaded from: classes2.dex */
public final class rci {
    public static final int C = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final f serverPoller;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AppCompatActivity activity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TemplateShareTaskManager taskManager;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final yei statusRepository;

    /* renamed from: e, reason: from kotlin metadata */
    public long shareId;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public String previewPath;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean bound;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean resumed;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public hei posterController;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public PosterImageKey posterImageKey;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean tickerScheduled;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean serverPollScheduled;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public ShareTaskStage failureDialogStage;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public AlertDialog shareDialog;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a blurDisposable;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Bitmap blurredPreview;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public String blurSourceKey;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public String blurFailedKey;

    /* renamed from: s, reason: from kotlin metadata */
    public int blurGeneration;

    /* renamed from: t, reason: from kotlin metadata */
    public int watchScreenWidthPx;

    /* renamed from: u, reason: from kotlin metadata */
    public int watchScreenHeightPx;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public ShareTaskSnapshot serverSnapshot;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a statusDisposable;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean statusQueryInFlight;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> listener;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final g ticker;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/rci$b;", "", "", "localPreview", "coverUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getLocalPreview", "b", "getCoverUrl", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.rci$b, reason: from toString */
    public static final /* data */ class PosterImageKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String localPreview;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String coverUrl;

        public PosterImageKey(@Nullable String str, @Nullable String str2) {
            this.localPreview = str;
            this.coverUrl = str2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PosterImageKey)) {
                return false;
            }
            PosterImageKey posterImageKey = (PosterImageKey) other;
            return Intrinsics.areEqual(this.localPreview, posterImageKey.localPreview) && Intrinsics.areEqual(this.coverUrl, posterImageKey.coverUrl);
        }

        public int hashCode() {
            String str = this.localPreview;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.coverUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PosterImageKey(localPreview=" + this.localPreview + ", coverUrl=" + this.coverUrl + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShareTaskStage.values().length];
            try {
                iArr[ShareTaskStage.PRESIGNED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShareTaskStage.UPLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShareTaskStage.CREATING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ShareTaskStage.REVIEWING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ShareTaskStage.SHARING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ShareTaskStage.UPLOAD_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ShareTaskStage.CREATE_FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ShareTaskStage.AUDIT_REJECTED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ShareTaskStage.PAUSED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ShareTaskStage.OFFLINE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ShareTaskStage.EXPIRED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ShareStatusResp status) {
            Intrinsics.checkNotNullParameter(status, "status");
            rci.this.statusQueryInFlight = false;
            if (rci.this.bound) {
                ShareTaskSnapshot shareTaskSnapshotT0 = rci.this.taskManager.t0(rci.this.shareId);
                if (shareTaskSnapshotT0 == null) {
                    rci rciVar = rci.this;
                    rciVar.serverSnapshot = rciVar.u0(rciVar.shareId, status);
                    rci rciVar2 = rci.this;
                    rciVar2.w0(rciVar2.serverSnapshot, rci.this.previewPath);
                    rci.this.g0();
                    return;
                }
                rci.this.serverSnapshot = null;
                if (shareTaskSnapshotT0.getShareId() != rci.this.shareId) {
                    rci.this.shareId = shareTaskSnapshotT0.getShareId();
                }
                rci rciVar3 = rci.this;
                rciVar3.w0(shareTaskSnapshotT0, rciVar3.previewPath);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            rci.this.statusQueryInFlight = false;
            if (rci.this.bound) {
                hnp.g("ShareDetailPresenter", "queryShareStatus failed shareId=" + rci.this.shareId + ": " + error.getMessage());
                ShareTaskSnapshot shareTaskSnapshot = rci.this.serverSnapshot;
                if (shareTaskSnapshot == null) {
                    rci rciVar = rci.this;
                    rciVar.w0(null, rciVar.previewPath);
                } else {
                    rci rciVar2 = rci.this;
                    rciVar2.w0(shareTaskSnapshot, rciVar2.previewPath);
                    rci.this.g0();
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/rci$f", "Ljava/lang/Runnable;", "", "run", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShareTaskSnapshot shareTaskSnapshotP0;
            rci.this.serverPollScheduled = false;
            if (rci.this.bound && rci.this.resumed && (shareTaskSnapshotP0 = rci.this.p0()) != null && rci.this.serverSnapshot != null && shareTaskSnapshotP0.getStage() == ShareTaskStage.REVIEWING) {
                rci.this.a0(true);
                rci.this.g0();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/rci$g", "Ljava/lang/Runnable;", "", "run", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShareTaskSnapshot shareTaskSnapshotP0;
            rci.this.tickerScheduled = false;
            if (rci.this.bound && rci.this.resumed && (shareTaskSnapshotP0 = rci.this.p0()) != null && rci.this.P(shareTaskSnapshotP0.getStage())) {
                rci.this.A0(shareTaskSnapshotP0);
                if (yci.c(yci.a, shareTaskSnapshotP0.getUploadStartedAt(), 0L, 2, null) < 75) {
                    rci.this.r0();
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T> implements a04 {
        public final /* synthetic */ int j;
        public final /* synthetic */ RoundedImageView k;

        public h(int i, RoundedImageView roundedImageView) {
            this.j = i;
            this.k = roundedImageView;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Bitmap bitmap) {
            if (!rci.this.bound || this.j != rci.this.blurGeneration) {
                bitmap.recycle();
                return;
            }
            rci.this.blurFailedKey = null;
            RoundedImageView roundedImageView = this.k;
            if (roundedImageView != null) {
                roundedImageView.setImageDrawable(null);
            }
            rci.this.c0();
            rci.this.blurredPreview = bitmap;
            RoundedImageView roundedImageView2 = this.k;
            if (roundedImageView2 != null) {
                roundedImageView2.setImageBitmap(bitmap);
            }
            RoundedImageView roundedImageView3 = this.k;
            if (roundedImageView3 != null) {
                roundedImageView3.setVisibility(0);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public final /* synthetic */ int i;
        public final /* synthetic */ rci j;
        public final /* synthetic */ String k;
        public final /* synthetic */ RoundedImageView l;

        public i(int i, rci rciVar, String str, RoundedImageView roundedImageView) {
            this.i = i;
            this.j = rciVar;
            this.k = str;
            this.l = roundedImageView;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.g("ShareDetailPresenter", "blur preview failed: " + error.getMessage());
            if (this.i == this.j.blurGeneration) {
                this.j.blurFailedKey = this.k;
                RoundedImageView roundedImageView = this.l;
                if (roundedImageView != null) {
                    roundedImageView.setVisibility(4);
                }
            }
        }
    }

    public rci(@NotNull AppCompatActivity activity, @NotNull TemplateShareTaskManager taskManager) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        this.activity = activity;
        this.taskManager = taskManager;
        this.handler = new Handler(Looper.getMainLooper());
        this.statusRepository = new yei();
        this.listener = new Function0() { // from class: com.oplus.aiunit.vision.mci
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return rci.T(this.i);
            }
        };
        this.ticker = new g();
        this.serverPoller = new f();
    }

    public static final void S(rci rciVar, View view, View view2, View view3) {
        if (!rciVar.bound || rciVar.activity.isFinishing() || rciVar.activity.isDestroyed()) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        if (!view.getGlobalVisibleRect(rect) || !view2.getGlobalVisibleRect(rect2) || rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.width = rect.width();
        layoutParams2.height = rect.height();
        layoutParams2.leftMargin = rect.left - rect2.left;
        layoutParams2.topMargin = rect.top - rect2.top;
        view3.setLayoutParams(layoutParams2);
        rciVar.watchScreenWidthPx = rect.width();
        rciVar.watchScreenHeightPx = rect.height();
        rciVar.E(rect.width());
        ShareTaskSnapshot shareTaskSnapshotP0 = rciVar.p0();
        if (shareTaskSnapshotP0 == null || rciVar.Q(shareTaskSnapshotP0) || view3.getVisibility() != 0) {
            return;
        }
        rciVar.x0(shareTaskSnapshotP0);
    }

    public static final Unit T(final rci rciVar) {
        if (rciVar.bound) {
            rciVar.activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nci
                @Override // java.lang.Runnable
                public final void run() {
                    rci.U(this.i);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final void U(rci rciVar) {
        rciVar.w0(rciVar.p0(), rciVar.previewPath);
    }

    public static final Unit X(rci rciVar) {
        rciVar.activity.finish();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void b0(rci rciVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        rciVar.a0(z);
    }

    public static /* synthetic */ void l0(rci rciVar, String str, String str2, String str3, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        rciVar.k0(str, str2, str3, function0);
    }

    public static final void m0(Function0 function0, DialogInterface dialogInterface, int i2) {
        Intrinsics.checkNotNull(dialogInterface);
        dialogInterface.dismiss();
        function0.invoke();
    }

    public static final void o0(rci rciVar, View view) {
        if (rciVar.bound && view.getVisibility() == 0) {
            rciVar.R();
        }
    }

    public static final void y0(String str, rci rciVar, int i2, int i3, Context context, ajb emitter) throws Throwable {
        Bitmap bitmapC;
        ShareImageModel shareImageModelP;
        Bitmap bitmapCreateScaledBitmap;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (emitter.isDisposed()) {
            return;
        }
        Bitmap bitmap = null;
        if (str != null) {
            bitmapC = pdi.b(pdi.a, str, 0, 2, null);
        } else {
            hei heiVar = rciVar.posterController;
            if (heiVar == null || (shareImageModelP = heiVar.getShareModel()) == null) {
                bitmapC = null;
            } else {
                qdi qdiVar = qdi.a;
                Intrinsics.checkNotNull(context);
                bitmapC = qdiVar.c(context, shareImageModelP);
            }
        }
        if (bitmapC == null) {
            emitter.onComplete();
            return;
        }
        if (bitmapC.getWidth() == i2 && bitmapC.getHeight() == i3) {
            bitmapCreateScaledBitmap = bitmapC;
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapC, i2, i3, true);
            Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
        }
        try {
            kdi kdiVar = kdi.a;
            Intrinsics.checkNotNull(context);
            Bitmap bitmapB = kdiVar.b(context, bitmapCreateScaledBitmap, 30.0f);
            if (emitter.isDisposed()) {
                if (!bitmapB.isRecycled()) {
                    bitmapB.recycle();
                }
                if (bitmapCreateScaledBitmap != bitmapC && bitmapCreateScaledBitmap != null && !bitmapCreateScaledBitmap.isRecycled()) {
                    bitmapCreateScaledBitmap.recycle();
                }
                if (bitmapC.isRecycled()) {
                    return;
                }
                bitmapC.recycle();
                return;
            }
            try {
                emitter.onSuccess(bitmapB);
                if (bitmapCreateScaledBitmap != bitmapC && bitmapCreateScaledBitmap != bitmapB && !bitmapCreateScaledBitmap.isRecycled()) {
                    bitmapCreateScaledBitmap.recycle();
                }
                if (bitmapC == bitmapB || bitmapC.isRecycled()) {
                    return;
                }
                bitmapC.recycle();
            } catch (Throwable th) {
                bitmap = bitmapB;
                th = th;
                if (bitmapCreateScaledBitmap != bitmapC && bitmapCreateScaledBitmap != bitmap && !bitmapCreateScaledBitmap.isRecycled()) {
                    bitmapCreateScaledBitmap.recycle();
                }
                if (bitmapC != bitmap && !bitmapC.isRecycled()) {
                    bitmapC.recycle();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final void z0(int i2, rci rciVar, String str, RoundedImageView roundedImageView) {
        if (i2 == rciVar.blurGeneration) {
            rciVar.blurFailedKey = str;
            if (roundedImageView != null) {
                roundedImageView.setVisibility(4);
            }
        }
    }

    public final void A0(ShareTaskSnapshot snapshot) {
        yci yciVar = yci.a;
        int iC = yci.c(yciVar, snapshot.getUploadStartedAt(), 0L, 2, null);
        TaskCircleProgressView taskCircleProgressView = (TaskCircleProgressView) this.activity.findViewById(com.heytap.health.watch.watchface.R$id.progress_share_prepare_ring);
        if (taskCircleProgressView != null) {
            taskCircleProgressView.setValue(iC);
        }
        TextView textView = (TextView) this.activity.findViewById(com.heytap.health.watch.watchface.R$id.tv_share_prepare_percent);
        if (textView != null) {
            textView.setText(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_prepare_percent, Integer.valueOf(iC)));
        }
        TextView textView2 = (TextView) this.activity.findViewById(com.heytap.health.watch.watchface.R$id.tv_share_prepare_hint);
        if (textView2 != null) {
            textView2.setText(yciVar.a(iC) ? com.heytap.health.watch.watchface.R$string.watch_face_share_prepare_hint_near_done : com.heytap.health.watch.watchface.R$string.watch_face_share_prepare_hint);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(int widthPx) {
        float f2;
        float screenRadius;
        float screenWidth;
        RoundedImageView roundedImageView;
        View viewFindViewById;
        if (widthPx <= 0) {
            return;
        }
        Proto.DeviceInfo deviceInfoC = rc8.a.c();
        ?? r1 = (deviceInfoC != null ? deviceInfoC.getScreenType() : null) == Proto.ScreenType.SCREEN_TYPE_OVAL ? 1 : 0;
        if (r1 != 0) {
            screenRadius = widthPx;
            screenWidth = 2.0f;
        } else {
            if (deviceInfoC == null || deviceInfoC.getScreenWidth() <= 0) {
                f2 = widthPx * 0.22f;
                roundedImageView = (RoundedImageView) this.activity.findViewById(com.heytap.health.watch.watchface.R$id.iv_share_watch_blur);
                if (roundedImageView != 0) {
                    roundedImageView.setOval(r1);
                    roundedImageView.setCornerRadius(f2);
                }
                viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.v_share_watch_dim);
                if (viewFindViewById == null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(r1);
                    gradientDrawable.setColor(855638016);
                    if (r1 == 0) {
                        gradientDrawable.setCornerRadius(f2);
                    }
                    viewFindViewById.setBackground(gradientDrawable);
                    return;
                }
                return;
            }
            screenRadius = widthPx * deviceInfoC.getScreenRadius();
            screenWidth = deviceInfoC.getScreenWidth();
        }
        f2 = screenRadius / screenWidth;
        roundedImageView = (RoundedImageView) this.activity.findViewById(com.heytap.health.watch.watchface.R$id.iv_share_watch_blur);
        if (roundedImageView != 0) {
        }
        viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.v_share_watch_dim);
        if (viewFindViewById == null) {
        }
    }

    public final void F(long shareId, @NotNull String source, @Nullable String previewPath) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (shareId <= 0 || this.bound) {
            return;
        }
        this.shareId = shareId;
        this.previewPath = previewPath;
        this.bound = true;
        hnp.a("ShareDetailPresenter", "bind shareId=" + shareId + " source=" + source + " hasPreview=" + (previewPath != null));
        AppCompatActivity appCompatActivity = this.activity;
        View viewFindViewById = appCompatActivity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.posterController = new hei(appCompatActivity, viewFindViewById, null);
        this.taskManager.d0(shareId);
        this.taskManager.v(this.listener);
        d0();
        this.taskManager.w0(shareId);
    }

    public final void G(ShareTaskSnapshot snapshot, String intentPreviewPath) {
        String str;
        String coverUrl;
        String string;
        String previewPath = snapshot.getPreviewPath();
        String str2 = null;
        if (previewPath != null && (strE = pdi.a.e(this.activity, previewPath)) != null) {
            str = strE;
        } else if (intentPreviewPath != null) {
            String strE = pdi.a.e(this.activity, intentPreviewPath);
            str = strE;
        } else {
            str = null;
        }
        if (str == null && (coverUrl = snapshot.getCoverUrl()) != null && (string = StringsKt.trim((CharSequence) coverUrl).toString()) != null && string.length() > 0) {
            str2 = string;
        }
        View viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.cv_share_detail_preview);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        ShareImageModel shareImageModelD = wdi.a.d(this.activity, str == null ? str2 : str, rc8.a.c(), snapshot.getShareCode(), snapshot.getExpireTimeMillis(), snapshot.getWfName(), snapshot.getTemplateId());
        ShareImageModel shareImageModelB = shareImageModelD.b((28671 & 1) != 0 ? shareImageModelD.template : null, (28671 & 2) != 0 ? shareImageModelD.previewUrl : null, (28671 & 4) != 0 ? shareImageModelD.previewPlaceholderRes : 0, (28671 & 8) != 0 ? shareImageModelD.shareCode : null, (28671 & 16) != 0 ? shareImageModelD.expireTimeMillis : null, (28671 & 32) != 0 ? shareImageModelD.deviceFrameType : null, (28671 & 64) != 0 ? shareImageModelD.deviceDisplayName : null, (28671 & 128) != 0 ? shareImageModelD.deviceInfo : null, (28671 & 256) != 0 ? shareImageModelD.renderState : null, (28671 & 512) != 0 ? shareImageModelD.wfType : 0, (28671 & 1024) != 0 ? shareImageModelD.wfName : null, (28671 & 2048) != 0 ? shareImageModelD.creatorName : null, (28671 & 4096) != 0 ? shareImageModelD.previewBitmapPath : str, (28671 & 8192) != 0 ? shareImageModelD.blurBitmapPath : null, (28671 & 16384) != 0 ? shareImageModelD.templateId : null);
        PosterImageKey posterImageKey = new PosterImageKey(str, str2);
        if (Intrinsics.areEqual(posterImageKey, this.posterImageKey)) {
            hei heiVar = this.posterController;
            if (heiVar != null) {
                heiVar.B(shareImageModelB);
            }
        } else {
            this.posterImageKey = posterImageKey;
            hei heiVar2 = this.posterController;
            if (heiVar2 != null) {
                heiVar2.l(shareImageModelB);
            }
            R();
        }
        H(snapshot);
    }

    public final void H(ShareTaskSnapshot snapshot) {
        View viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.share_image_preview_card);
        if (viewFindViewById == null) {
            return;
        }
        String shareCode = snapshot.getShareCode();
        boolean z = shareCode == null || StringsKt.isBlank(shareCode);
        View viewFindViewById2 = viewFindViewById.findViewById(com.heytap.health.watch.watchface.R$id.tv_share_code);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(z ? 8 : 0);
        }
    }

    public final void I() {
        this.blurGeneration++;
        io.reactivex.rxjava3.disposables.a aVar = this.blurDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.blurDisposable = null;
    }

    public final void J() {
        RoundedImageView roundedImageView = (RoundedImageView) this.activity.findViewById(com.heytap.health.watch.watchface.R$id.iv_share_watch_blur);
        if (roundedImageView != null) {
            roundedImageView.setImageDrawable(null);
            roundedImageView.setVisibility(4);
        }
        c0();
    }

    public final void K() {
        AlertDialog alertDialog = this.shareDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.shareDialog = null;
    }

    public final void L() {
        View viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.cv_share_detail_preview);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public final void M() {
        View viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.ll_share_prepare_content);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public final void N() {
        View viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.fl_share_watch_treatment);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        I();
    }

    public final boolean O() {
        ShareTaskSnapshot shareTaskSnapshotP0 = p0();
        if (this.taskManager.S(shareTaskSnapshotP0 != null ? shareTaskSnapshotP0.getShareId() : this.shareId)) {
            return true;
        }
        return shareTaskSnapshotP0 != null && shareTaskSnapshotP0.getBackDialogShown();
    }

    public final boolean P(ShareTaskStage stage) {
        return stage == ShareTaskStage.PRESIGNED || stage == ShareTaskStage.UPLOADING || stage == ShareTaskStage.CREATING || stage == ShareTaskStage.REVIEWING;
    }

    public final boolean Q(ShareTaskSnapshot snapshot) {
        return sci.a(snapshot != null ? snapshot.getStage() : null, snapshot != null ? snapshot.getShareCode() : null);
    }

    public final void R() {
        final View viewFindViewById;
        final View viewFindViewById2 = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.fl_share_watch_treatment);
        if (viewFindViewById2 == null) {
            return;
        }
        Object parent = viewFindViewById2.getParent();
        final View view = parent instanceof View ? (View) parent : null;
        if (view == null || (viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.iv_watch_face_content)) == null) {
            return;
        }
        viewFindViewById2.post(new Runnable() { // from class: com.oplus.aiunit.vision.lci
            @Override // java.lang.Runnable
            public final void run() {
                rci.S(this.i, viewFindViewById, view, viewFindViewById2);
            }
        });
    }

    public final void V() {
        ShareTaskSnapshot shareTaskSnapshotP0 = p0();
        long shareId = shareTaskSnapshotP0 != null ? shareTaskSnapshotP0.getShareId() : this.shareId;
        this.taskManager.V(shareId);
        if (shareTaskSnapshotP0 == null || this.serverSnapshot != null) {
            this.taskManager.X(shareId);
        }
    }

    public final void W(ShareTaskStage stage) {
        if (!this.resumed || this.failureDialogStage == stage) {
            return;
        }
        this.failureDialogStage = stage;
        int i2 = c.$EnumSwitchMapping$0[stage.ordinal()];
        int i3 = i2 != 6 ? i2 != 7 ? com.heytap.health.watch.watchface.R$string.watch_face_share_code_status_share_failed_desc : com.heytap.health.watch.watchface.R$string.watch_face_share_code_status_create_failed_desc : com.heytap.health.watch.watchface.R$string.watch_face_share_code_status_upload_failed_desc;
        String string = this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_code_status_share_failed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.activity.getString(i3);
        String string3 = this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_common_know);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        k0(string, string2, string3, new Function0() { // from class: com.oplus.aiunit.vision.kci
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return rci.X(this.i);
            }
        });
    }

    public final void Y() {
        if (this.bound) {
            this.resumed = false;
            t0();
            s0();
            this.taskManager.c0(this.shareId);
        }
    }

    public final void Z() {
        if (this.bound) {
            this.resumed = true;
            this.taskManager.d0(this.shareId);
            ShareTaskSnapshot shareTaskSnapshotP0 = p0();
            if (shareTaskSnapshotP0 != null) {
                w0(shareTaskSnapshotP0, this.previewPath);
                if (this.serverSnapshot != null && shareTaskSnapshotP0.getStage() == ShareTaskStage.REVIEWING) {
                    a0(true);
                    g0();
                }
            } else {
                w0(null, this.previewPath);
                b0(this, false, 1, null);
            }
            R();
        }
    }

    public final void a0(boolean force) {
        if (!this.bound || this.activity.isFinishing() || this.activity.isDestroyed() || this.statusQueryInFlight) {
            return;
        }
        if (force || this.serverSnapshot == null) {
            this.statusQueryInFlight = true;
            io.reactivex.rxjava3.disposables.a aVar = this.statusDisposable;
            if (aVar != null) {
                aVar.dispose();
            }
            this.statusDisposable = this.statusRepository.a(this.shareId).t(oc0.b()).b(new d(), new e());
        }
    }

    public final void c0() {
        Bitmap bitmap = this.blurredPreview;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.blurredPreview = null;
    }

    public final void d0() {
        ShareTaskSnapshot shareTaskSnapshotP0 = p0();
        if (shareTaskSnapshotP0 != null) {
            w0(shareTaskSnapshotP0, this.previewPath);
        } else {
            w0(null, this.previewPath);
            b0(this, false, 1, null);
        }
    }

    public final void e0() {
        I();
        J();
        this.blurSourceKey = null;
        this.blurFailedKey = null;
    }

    public final String f0(ShareTaskSnapshot snapshot) {
        String strE;
        ShareImageModel shareImageModelP;
        String previewUrl;
        hei heiVar = this.posterController;
        if (heiVar != null && (shareImageModelP = heiVar.getShareModel()) != null && (previewUrl = shareImageModelP.getPreviewUrl()) != null) {
            if (StringsKt.isBlank(previewUrl)) {
                previewUrl = null;
            }
            if (previewUrl != null) {
                return previewUrl;
            }
        }
        String previewPath = snapshot.getPreviewPath();
        if (previewPath != null && (strE = pdi.a.e(this.activity, previewPath)) != null) {
            return strE;
        }
        String str = this.previewPath;
        if (str != null) {
            return pdi.a.e(this.activity, str);
        }
        return null;
    }

    public final void g0() {
        if (this.serverPollScheduled || !this.resumed) {
            return;
        }
        ShareTaskSnapshot shareTaskSnapshot = this.serverSnapshot;
        if ((shareTaskSnapshot != null ? shareTaskSnapshot.getStage() : null) != ShareTaskStage.REVIEWING) {
            return;
        }
        this.serverPollScheduled = true;
        this.handler.postDelayed(this.serverPoller, 30000L);
    }

    public final void h0(boolean enabled) {
        ((COUIButton) this.activity.findViewById(com.heytap.health.watch.watchface.R$id.watch_face_share_btn)).setEnabled(enabled);
    }

    public final void i0() {
        hei heiVar = this.posterController;
        if (heiVar != null) {
            heiVar.A();
        }
    }

    public final void j0(ShareTaskSnapshot snapshot) {
        View viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.ll_share_prepare_content);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        A0(snapshot);
        if (!this.resumed || yci.c(yci.a, snapshot.getUploadStartedAt(), 0L, 2, null) >= 75) {
            return;
        }
        r0();
    }

    public final void k0(@NotNull String title, @Nullable String message, @NotNull String button, @NotNull final Function0<Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        if (this.activity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        K();
        HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(this.activity);
        if (message != null) {
            healthAlertDialogBuilder.setMessage(message);
        }
        this.shareDialog = healthAlertDialogBuilder.setTitle(title).setPositiveButton(button, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.qci
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                rci.m0(onConfirm, dialogInterface, i2);
            }
        }).setCancelable(false).show();
    }

    public final void n0() {
        final View viewFindViewById = this.activity.findViewById(com.heytap.health.watch.watchface.R$id.fl_share_watch_treatment);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
        R();
        viewFindViewById.postOnAnimation(new Runnable() { // from class: com.oplus.aiunit.vision.jci
            @Override // java.lang.Runnable
            public final void run() {
                rci.o0(this.i, viewFindViewById);
            }
        });
    }

    @Nullable
    public final ShareTaskSnapshot p0() {
        ShareTaskSnapshot shareTaskSnapshotT0 = this.taskManager.t0(this.shareId);
        if (shareTaskSnapshotT0 == null) {
            return this.serverSnapshot;
        }
        this.serverSnapshot = null;
        if (shareTaskSnapshotT0.getShareId() != this.shareId) {
            this.shareId = shareTaskSnapshotT0.getShareId();
        }
        return shareTaskSnapshotT0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ShareTaskStage q0(int status, String shareCode, Long expireTimeMillis) {
        ShareTaskStage shareTaskStage;
        if (status == 0) {
            shareTaskStage = zai.a(shareCode) ? ShareTaskStage.SHARING : ShareTaskStage.REVIEWING;
        } else if (status == 1) {
            shareTaskStage = ShareTaskStage.PAUSED;
        } else if (status == 2) {
            shareTaskStage = ShareTaskStage.OFFLINE;
        } else if (status == 3) {
            shareTaskStage = ShareTaskStage.REVIEWING;
        } else if (status == 4) {
            shareTaskStage = ShareTaskStage.AUDIT_REJECTED;
        } else if (status != 5) {
            shareTaskStage = ShareTaskStage.REVIEWING;
        }
        return ((shareTaskStage == ShareTaskStage.SHARING || shareTaskStage == ShareTaskStage.PAUSED) && zbi.b(expireTimeMillis)) ? ShareTaskStage.EXPIRED : shareTaskStage;
    }

    public final void r0() {
        if (this.tickerScheduled) {
            return;
        }
        this.tickerScheduled = true;
        this.handler.postDelayed(this.ticker, 1000L);
    }

    public final void s0() {
        this.serverPollScheduled = false;
        this.handler.removeCallbacks(this.serverPoller);
    }

    public final void t0() {
        this.tickerScheduled = false;
        this.handler.removeCallbacks(this.ticker);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ShareTaskSnapshot u0(long requestedId, ShareStatusResp status) {
        long jLongValue;
        Long createTimemillis = status.getCreateTimemillis();
        Long l = (createTimemillis == null || createTimemillis.longValue() <= 0) ? null : createTimemillis;
        Long updateTimemillis = status.getUpdateTimemillis();
        if (updateTimemillis == null) {
            jLongValue = l != null ? l.longValue() : System.currentTimeMillis();
        } else {
            Long l2 = updateTimemillis.longValue() > 0 ? updateTimemillis : null;
            if (l2 != null) {
                jLongValue = l2.longValue();
            }
        }
        return new ShareTaskSnapshot(requestedId, ybi.b(ybi.a, status.getWfType(), status.getShareStatus(), status.getCreateTimemillis(), status.getUpdateTimemillis(), 0L, 16, null) ? ShareTaskStage.UPLOAD_FAILED : q0(status.getShareStatus(), status.getShareCode(), status.getExpireTimemillis()), status.getShareCode(), status.getShareStatus(), null, status.getCoverUrl(), l, jLongValue, status.getExpireTimemillis(), false, null, false, status.getTemplateId(), status.getDialName(), null, 16384, null);
    }

    public final void v0() {
        if (this.bound) {
            this.bound = false;
            this.resumed = false;
            t0();
            s0();
            io.reactivex.rxjava3.disposables.a aVar = this.statusDisposable;
            if (aVar != null) {
                aVar.dispose();
            }
            this.statusDisposable = null;
            this.taskManager.r0(this.listener);
            this.taskManager.c0(this.shareId);
            hei heiVar = this.posterController;
            if (heiVar != null) {
                heiVar.x();
            }
            this.posterController = null;
            e0();
            K();
        }
    }

    public final void w0(ShareTaskSnapshot snapshot, String previewPath) {
        if (!this.bound || this.activity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        if (snapshot == null) {
            t0();
            M();
            h0(false);
            N();
            L();
            return;
        }
        if (snapshot.getStage() != ShareTaskStage.UPLOAD_FAILED && snapshot.getStage() != ShareTaskStage.CREATE_FAILED && snapshot.getStage() != ShareTaskStage.AUDIT_REJECTED) {
            this.failureDialogStage = null;
        }
        switch (c.$EnumSwitchMapping$0[snapshot.getStage().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                G(snapshot, previewPath);
                j0(snapshot);
                break;
            case 5:
                t0();
                M();
                G(snapshot, previewPath);
                break;
            case 6:
            case 7:
            case 8:
                t0();
                G(snapshot, previewPath);
                W(snapshot.getStage());
                break;
            case 9:
            case 10:
            case 11:
                t0();
                G(snapshot, previewPath);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        boolean zQ = Q(snapshot);
        h0(zQ);
        if (zQ) {
            N();
        } else {
            n0();
        }
    }

    public final void x0(ShareTaskSnapshot snapshot) {
        String strE;
        if (this.watchScreenWidthPx <= 0 || this.watchScreenHeightPx <= 0) {
            return;
        }
        final RoundedImageView roundedImageView = (RoundedImageView) this.activity.findViewById(com.heytap.health.watch.watchface.R$id.iv_share_watch_blur);
        final String strF0 = f0(snapshot);
        if (strF0 == null) {
            J();
            return;
        }
        if (Intrinsics.areEqual(strF0, this.blurFailedKey)) {
            if (roundedImageView != null) {
                roundedImageView.setVisibility(4);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(strF0, this.blurSourceKey)) {
            io.reactivex.rxjava3.disposables.a aVar = this.blurDisposable;
            if (aVar != null && !aVar.isDisposed()) {
                return;
            }
            Bitmap bitmap = this.blurredPreview;
            if (bitmap != null && !bitmap.isRecycled()) {
                if (roundedImageView != null) {
                    roundedImageView.setImageBitmap(bitmap);
                }
                if (roundedImageView != null) {
                    roundedImageView.setVisibility(0);
                    return;
                }
                return;
            }
        }
        I();
        this.blurSourceKey = strF0;
        final int i2 = this.blurGeneration + 1;
        this.blurGeneration = i2;
        final int i3 = this.watchScreenWidthPx;
        final int i4 = this.watchScreenHeightPx;
        if (roundedImageView != null) {
            roundedImageView.setVisibility(4);
        }
        final Context applicationContext = this.activity.getApplicationContext();
        String previewPath = snapshot.getPreviewPath();
        if (previewPath == null || (strE = pdi.a.e(this.activity, previewPath)) == null) {
            String str = this.previewPath;
            strE = str != null ? pdi.a.e(this.activity, str) : null;
        }
        final String str2 = strE;
        this.blurDisposable = yib.b(new jjb() { // from class: com.oplus.aiunit.vision.oci
            @Override // com.oplus.aiunit.vision.jjb
            public final void a(ajb ajbVar) throws Throwable {
                rci.y0(str2, this, i3, i4, applicationContext, ajbVar);
            }
        }).n(pz8.b("wf_share_detail_blur")).j(oc0.b()).l(new h(i2, roundedImageView), new i(i2, this, strF0, roundedImageView), new qr() { // from class: com.oplus.aiunit.vision.pci
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                rci.z0(i2, this, strF0, roundedImageView);
            }
        });
    }
}

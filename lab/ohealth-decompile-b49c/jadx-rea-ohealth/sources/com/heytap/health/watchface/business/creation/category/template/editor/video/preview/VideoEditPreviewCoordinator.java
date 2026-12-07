package com.heytap.health.watchface.business.creation.category.template.editor.video.preview;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditPreviewCoordinator;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingCache;
import com.heytap.health.watchface.business.creation.category.template.preview.session.TemplatePreviewProfile;
import com.heytap.health.watchface.business.creation.category.template.preview.session.a;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.VideoEditPreviewState;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.j1p;
import com.oplus.aiunit.vision.nsh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001FB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020#¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020#2\u0006\u0010(\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*J%\u0010-\u001a\u00020#2\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b-\u0010.J\u001d\u0010/\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b/\u00100Jc\u00109\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010!26\u00106\u001a2\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020#012\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u001a¢\u0006\u0004\b;\u0010\u001cJ\r\u0010<\u001a\u00020#¢\u0006\u0004\b<\u0010'J\r\u0010=\u001a\u00020#¢\u0006\u0004\b=\u0010'J\r\u0010>\u001a\u00020#¢\u0006\u0004\b>\u0010'J\r\u0010?\u001a\u00020#¢\u0006\u0004\b?\u0010'J\r\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020#2\u0006\u0010C\u001a\u00020\n¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010RR\u0016\u0010U\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010TR\u0014\u0010X\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006Z"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditPreviewCoordinator;", "", "Landroid/content/Context;", "appContext", "Landroidx/lifecycle/LifecycleCoroutineScope;", "scope", "Landroid/widget/FrameLayout;", "previewHost", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;", "callbacks", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleCoroutineScope;Landroid/widget/FrameLayout;Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;Lcom/oplus/aiunit/vision/p4h;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "", "hostWidthPx", "hostHeightPx", "Lcom/oplus/aiunit/vision/hpe;", "x", "(II)Lcom/oplus/aiunit/vision/hpe;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "n", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "z", "", "o", "()Z", "Lcom/oplus/aiunit/vision/pgo;", "state", "deviceWidth", "deviceHeight", "", "saveDirPath", "", "v", "(Lcom/oplus/aiunit/vision/pgo;IILjava/lang/String;)V", CmcdData.STREAMING_FORMAT_HLS, "()V", "revealed", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Z)V", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "r", "(IILcom/oplus/aiunit/vision/pgo;)V", "t", "(II)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "enabled", "dofButtonEnabled", "onResult", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "q", "(Lcom/oplus/aiunit/vision/pgo;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lcom/oplus/aiunit/vision/nsh;)V", TtmlNode.TAG_P, "w", "g", "y", "u", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;", Constants.EXTRA_PARAMS, "B", "(Lcom/oplus/aiunit/vision/p4h;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Landroidx/lifecycle/LifecycleCoroutineScope;", "c", "Landroid/widget/FrameLayout;", "d", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController$a;", "e", "Lcom/oplus/aiunit/vision/p4h;", "f", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", "Z", "composeSuspendedForReplace", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;", "controller", "j", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoEditPreviewCoordinator {
    public static final int k = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LifecycleCoroutineScope scope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout previewHost;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TemplateEditPreviewController.a callbacks;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public RingPreviewParams ringPreviewParams;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Proto.DeviceInfo deviceInfo;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public a session;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean composeSuspendedForReplace;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final TemplateEditPreviewController controller;

    public VideoEditPreviewCoordinator(@NotNull Context appContext, @NotNull LifecycleCoroutineScope scope, @NotNull FrameLayout previewHost, @NotNull TemplateEditPreviewController.a callbacks, @NotNull RingPreviewParams ringPreviewParams, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(previewHost, "previewHost");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(ringPreviewParams, "ringPreviewParams");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.appContext = appContext;
        this.scope = scope;
        this.previewHost = previewHost;
        this.callbacks = callbacks;
        this.ringPreviewParams = ringPreviewParams;
        this.deviceInfo = deviceInfo;
        this.controller = new TemplateEditPreviewController(appContext, new Function0() { // from class: com.oplus.aiunit.vision.jgo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditPreviewCoordinator.i(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.kgo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditPreviewCoordinator.j(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.lgo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditPreviewCoordinator.k(this.i);
            }
        }, scope, previewHost, callbacks, this.ringPreviewParams, new VideoEditPreviewCoordinator$controller$4(this, null), new Function0() { // from class: com.oplus.aiunit.vision.mgo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VideoEditPreviewCoordinator.l(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.ngo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditPreviewCoordinator.m(this.i);
            }
        });
    }

    public static final a i(VideoEditPreviewCoordinator videoEditPreviewCoordinator) {
        return videoEditPreviewCoordinator.n();
    }

    public static final TemplateLivephotoVideoMatting j(VideoEditPreviewCoordinator videoEditPreviewCoordinator) {
        return new TemplateLivephotoVideoMatting(videoEditPreviewCoordinator.appContext);
    }

    public static final TemplateVideoMattingCache k(VideoEditPreviewCoordinator videoEditPreviewCoordinator) {
        return TemplateVideoMattingCache.INSTANCE.f(videoEditPreviewCoordinator.appContext);
    }

    public static final boolean l(VideoEditPreviewCoordinator videoEditPreviewCoordinator) {
        return videoEditPreviewCoordinator.session != null;
    }

    public static final PlayerPresentationShapeSpec m(VideoEditPreviewCoordinator videoEditPreviewCoordinator) {
        int width = videoEditPreviewCoordinator.previewHost.getWidth();
        int height = videoEditPreviewCoordinator.previewHost.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        return videoEditPreviewCoordinator.x(width, height);
    }

    public final void A(boolean revealed) {
        this.controller.F1(revealed);
    }

    public final void B(@NotNull RingPreviewParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.ringPreviewParams = params;
        this.controller.G1(params);
    }

    public final void g() {
        hnp.d("VideoEditPreviewCoord", "clearAndSuspendForMediaReplace begin");
        this.controller.t0();
        this.composeSuspendedForReplace = true;
        hnp.d("VideoEditPreviewCoord", "clearAndSuspendForMediaReplace done suspended=true");
    }

    public final void h() {
        this.controller.u0();
    }

    @NotNull
    public final a n() {
        if (this.session == null) {
            a aVarA = a.INSTANCE.a(this.appContext, TemplatePreviewProfile.SLOT_EDIT, this.scope);
            int width = this.previewHost.getWidth();
            int height = this.previewHost.getHeight();
            if (width <= 0 || height <= 0) {
                hnp.a("VideoEditPreviewCoord", "ensureSession created; presentationShape deferred until layout");
            } else {
                aVarA.setPresentationShape(x(width, height));
                hnp.a("VideoEditPreviewCoord", "ensureSession created + presentationShape bound host=" + width + "x" + height);
            }
            aVarA.m0(this.controller.getPreviewOverlaysRevealed());
            this.session = aVarA;
        }
        a aVar = this.session;
        Intrinsics.checkNotNull(aVar);
        return aVar;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getComposeSuspendedForReplace() {
        return this.composeSuspendedForReplace;
    }

    public final boolean p() {
        a session = getSession();
        return session != null && session.C();
    }

    public final void q(@NotNull VideoEditPreviewState state, @Nullable String saveDirPath, @NotNull Function2<? super Boolean, ? super Boolean, Unit> onResult, @Nullable nsh fileStore) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.controller.W0(state.c(), saveDirPath, onResult, fileStore);
    }

    public final void r(int width, int height, @NotNull VideoEditPreviewState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        t(width, height);
        if (this.composeSuspendedForReplace) {
            return;
        }
        this.controller.Y0(width, height, state.c());
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final TemplateEditPreviewController getController() {
        return this.controller;
    }

    public final void t(int hostWidthPx, int hostHeightPx) {
        a aVar;
        if (hostWidthPx <= 0 || hostHeightPx <= 0 || (aVar = this.session) == null) {
            return;
        }
        PlayerPresentationShapeSpec playerPresentationShapeSpecX = x(hostWidthPx, hostHeightPx);
        aVar.setPresentationShape(playerPresentationShapeSpecX);
        hnp.a("VideoEditPreviewCoord", "rebindPresentationShape host=" + hostWidthPx + "x" + hostHeightPx + " corner=" + playerPresentationShapeSpecX.getCornerRadiusPx() + " shape=" + playerPresentationShapeSpecX.getShape());
    }

    public final void u() {
        this.composeSuspendedForReplace = false;
        this.controller.k1();
        a aVar = this.session;
        if (aVar != null) {
            aVar.release();
        }
        this.session = null;
    }

    public final void v(@NotNull VideoEditPreviewState state, int deviceWidth, int deviceHeight, @Nullable String saveDirPath) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.controller.m1(state.c(), deviceWidth, deviceHeight, saveDirPath);
    }

    public final void w() {
        this.controller.u1();
    }

    public final PlayerPresentationShapeSpec x(int hostWidthPx, int hostHeightPx) {
        return j1p.a.c(this.appContext, this.deviceInfo, this.ringPreviewParams.k(hostWidthPx, hostHeightPx).component1().floatValue());
    }

    public final void y() {
        if (!this.composeSuspendedForReplace) {
            n();
            return;
        }
        this.composeSuspendedForReplace = false;
        n();
        int width = this.previewHost.getWidth();
        int height = this.previewHost.getHeight();
        if (width > 0 && height > 0) {
            t(width, height);
        }
        hnp.d("VideoEditPreviewCoord", "resumeComposeAfterMediaReady suspended=false");
    }

    @Nullable
    /* renamed from: z, reason: from getter */
    public final a getSession() {
        return this.session;
    }
}

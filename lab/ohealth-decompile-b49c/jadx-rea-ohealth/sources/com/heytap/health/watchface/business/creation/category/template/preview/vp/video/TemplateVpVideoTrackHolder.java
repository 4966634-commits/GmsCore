package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.business.view.a;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportSnapshot;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l4n;
import com.oplus.aiunit.vision.xgo;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001:\u0001~BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010\u0015J\u000f\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010\u0015J\u000f\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010\u0015J\u0010\u0010%\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0013¢\u0006\u0004\b'\u0010\u0015J\r\u0010(\u001a\u00020\r¢\u0006\u0004\b(\u0010\u0012J\r\u0010)\u001a\u00020\r¢\u0006\u0004\b)\u0010\u0012J\u0015\u0010,\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0013¢\u0006\u0004\b.\u0010\u0015J\u0010\u0010/\u001a\u00020\rH\u0086@¢\u0006\u0004\b/\u0010&J\u0010\u00100\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b0\u0010&J\r\u00101\u001a\u00020\r¢\u0006\u0004\b1\u0010\u0012J\u0015\u00102\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b2\u0010-J\r\u00103\u001a\u00020\u0013¢\u0006\u0004\b3\u0010\u0015J\u0017\u00104\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b4\u00105J\u001d\u00107\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*2\u0006\u00106\u001a\u00020\r¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0013¢\u0006\u0004\b9\u0010\u0015J\r\u0010:\u001a\u00020\r¢\u0006\u0004\b:\u0010\u0012J\r\u0010;\u001a\u00020\u0013¢\u0006\u0004\b;\u0010\u0015J\r\u0010<\u001a\u00020\u0013¢\u0006\u0004\b<\u0010\u0015J\r\u0010=\u001a\u00020\u0013¢\u0006\u0004\b=\u0010\u0015J\r\u0010>\u001a\u00020\u0013¢\u0006\u0004\b>\u0010\u0015J\r\u0010?\u001a\u00020\r¢\u0006\u0004\b?\u0010\u0012J\u001b\u0010A\u001a\u00020\u00132\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0013¢\u0006\u0004\bC\u0010\u0015J\r\u0010D\u001a\u00020\u0013¢\u0006\u0004\bD\u0010\u0015J\u000f\u0010E\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\b¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\u0013¢\u0006\u0004\bJ\u0010\u0015J\r\u0010K\u001a\u00020\u0013¢\u0006\u0004\bK\u0010\u0015J\r\u0010L\u001a\u00020\u0013¢\u0006\u0004\bL\u0010\u0015J\u0015\u0010M\u001a\u00020\u00132\u0006\u0010+\u001a\u00020*¢\u0006\u0004\bM\u0010-J\r\u0010N\u001a\u00020\r¢\u0006\u0004\bN\u0010\u0012J\r\u0010O\u001a\u00020\r¢\u0006\u0004\bO\u0010\u0012J\u0017\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010P\u001a\u00020\r¢\u0006\u0004\bR\u0010SR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010XR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010 R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010NR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010o\u001a\u00020l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010u\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010NR\u0018\u0010v\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010rR\u0018\u0010x\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010wR\u0016\u0010y\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010NR*\u0010}\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\\\u001a\u0004\bz\u0010{\"\u0004\b|\u0010B¨\u0006\u007f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder;", "", "Lcom/oplus/aiunit/vision/l4n;", "chromeHost", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "previewSession", "Lkotlin/Function2;", "", "Landroid/graphics/Bitmap;", "chromePlaceholderProvider", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "", "isBoundVideoTrack", "<init>", "(Lcom/oplus/aiunit/vision/l4n;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;)V", "G", "()Z", "", "t", "()V", UserInfo.SEX_OTHER, "P", "X", ExifInterface.LONGITUDE_WEST, "Landroid/view/View;", "root", "Landroid/view/TextureView;", "C", "(Landroid/view/View;)Landroid/view/TextureView;", "view", "I", "(Landroid/view/View;)Z", "Y", "q", TtmlNode.TAG_P, "r", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, ExifInterface.LONGITUDE_EAST, UserInfo.SEX_FEMALE, "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "B", "(Lcom/oplus/aiunit/vision/azm;)V", "a0", "o", "K", "D", "e0", "M", "f0", "(Lcom/oplus/aiunit/vision/azm;)Z", "play", "y", "(Lcom/oplus/aiunit/vision/azm;Z)V", "x", "H", "v", "c", "n", "J", "R", "onReady", ExifInterface.GPS_DIRECTION_TRUE, "(Lkotlin/jvm/functions/Function0;)V", "S", "d0", "u", "()Landroid/graphics/Bitmap;", "bitmap", "c0", "(Landroid/graphics/Bitmap;)V", "Q", "w", "z", "N", "Z", "L", "isPreviewReady", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", CmcdData.STREAMING_FORMAT_SS, "(Z)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/l4n;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "Lkotlin/jvm/functions/Function2;", "d", "Lkotlinx/coroutines/CoroutineScope;", "e", "Lkotlin/jvm/functions/Function0;", "f", "videoSavePlaceholderGeneration", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController;", "g", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController;", "placeholderController", CmcdData.STREAMING_FORMAT_HLS, "packExportCoverActive", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "packExportCoverPath", "j", "Landroid/graphics/Bitmap;", "packExportCoverBitmap", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder$ColdStartBlackGate;", "k", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder$ColdStartBlackGate;", "coldStartGate", "Lkotlinx/coroutines/Job;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/Job;", "presentedAwaitJob", CmcdData.OBJECT_TYPE_MANIFEST, "hostPauseCoverPending", "hostResumeCoverJob", "Lcom/oplus/aiunit/vision/azm;", "coverHoldFrame", "coverHoldGlRevealed", "getOnColdStartPresented", "()Lkotlin/jvm/functions/Function0;", "b0", "onColdStartPresented", "ColdStartBlackGate", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVpVideoTrackHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpVideoTrackHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,930:1\n1#2:931\n256#3,2:932\n256#3,2:934\n256#3,2:936\n256#3,2:938\n256#3,2:940\n326#4:942\n*S KotlinDebug\n*F\n+ 1 TemplateVpVideoTrackHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder\n*L\n408#1:932,2\n571#1:934,2\n628#1:936,2\n669#1:938,2\n700#1:940,2\n888#1:942\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpVideoTrackHolder {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final l4n chromeHost;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.watchface.business.creation.category.template.preview.session.a previewSession;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function2<Integer, Integer, Bitmap> chromePlaceholderProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isBoundVideoTrack;

    /* renamed from: f, reason: from kotlin metadata */
    public int videoSavePlaceholderGeneration;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final TemplateVpPlaceholderController placeholderController;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean packExportCoverActive;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String packExportCoverPath;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Bitmap packExportCoverBitmap;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public ColdStartBlackGate coldStartGate;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Job presentedAwaitJob;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean hostPauseCoverPending;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Job hostResumeCoverJob;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TemplatePreviewFrame coverHoldFrame;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean coverHoldGlRevealed;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onColdStartPresented;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder$ColdStartBlackGate;", "", "<init>", "(Ljava/lang/String;I)V", "Idle", "BlackHolding", "CoverHolding", "Presented", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ColdStartBlackGate {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ColdStartBlackGate[] $VALUES;
        public static final ColdStartBlackGate Idle = new ColdStartBlackGate("Idle", 0);
        public static final ColdStartBlackGate BlackHolding = new ColdStartBlackGate("BlackHolding", 1);
        public static final ColdStartBlackGate CoverHolding = new ColdStartBlackGate("CoverHolding", 2);
        public static final ColdStartBlackGate Presented = new ColdStartBlackGate("Presented", 3);

        private static final /* synthetic */ ColdStartBlackGate[] $values() {
            return new ColdStartBlackGate[]{Idle, BlackHolding, CoverHolding, Presented};
        }

        static {
            ColdStartBlackGate[] coldStartBlackGateArr$values = $values();
            $VALUES = coldStartBlackGateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(coldStartBlackGateArr$values);
        }

        private ColdStartBlackGate(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ColdStartBlackGate> getEntries() {
            return $ENTRIES;
        }

        public static ColdStartBlackGate valueOf(String str) {
            return (ColdStartBlackGate) Enum.valueOf(ColdStartBlackGate.class, str);
        }

        public static ColdStartBlackGate[] values() {
            return (ColdStartBlackGate[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateVpVideoTrackHolder(@NotNull l4n chromeHost, @NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a previewSession, @NotNull Function2<? super Integer, ? super Integer, Bitmap> chromePlaceholderProvider, @NotNull CoroutineScope scope, @NotNull Function0<Boolean> isBoundVideoTrack) {
        Intrinsics.checkNotNullParameter(chromeHost, "chromeHost");
        Intrinsics.checkNotNullParameter(previewSession, "previewSession");
        Intrinsics.checkNotNullParameter(chromePlaceholderProvider, "chromePlaceholderProvider");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(isBoundVideoTrack, "isBoundVideoTrack");
        this.chromeHost = chromeHost;
        this.previewSession = previewSession;
        this.chromePlaceholderProvider = chromePlaceholderProvider;
        this.scope = scope;
        this.isBoundVideoTrack = isBoundVideoTrack;
        Context context = chromeHost.getPreviewHost().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.placeholderController = new TemplateVpPlaceholderController(context, chromeHost.getPreviewImage(), scope);
        this.coldStartGate = ColdStartBlackGate.Idle;
    }

    public static final void U(TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Function0 function0) {
        if (templateVpVideoTrackHolder.R()) {
            function0.invoke();
        }
    }

    public static final Unit V() {
        return Unit.INSTANCE;
    }

    public final void A() {
        if (this.packExportCoverActive) {
            hnp.a("TemplateEditActivity", "vp_preview blackGate enter skipped packExportCoverActive");
            return;
        }
        ColdStartBlackGate coldStartBlackGate = this.coldStartGate;
        ColdStartBlackGate coldStartBlackGate2 = ColdStartBlackGate.BlackHolding;
        if (coldStartBlackGate == coldStartBlackGate2) {
            O();
            return;
        }
        Job job = this.presentedAwaitJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.presentedAwaitJob = null;
        this.coldStartGate = coldStartBlackGate2;
        O();
        hnp.a("TemplateEditActivity", "vp_preview blackGate enter BlackHolding");
    }

    public final void B(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (this.packExportCoverActive) {
            hnp.a("TemplateEditActivity", "vp_preview coverGate enter skipped packExportCoverActive");
            return;
        }
        if (!this.placeholderController.D(frame)) {
            throw new IllegalStateException(("cover holding requires video slot page=" + frame.getPageId()).toString());
        }
        Job job = this.presentedAwaitJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.presentedAwaitJob = null;
        this.coldStartGate = ColdStartBlackGate.CoverHolding;
        this.coverHoldFrame = frame;
        this.coverHoldGlRevealed = false;
        int width = this.chromeHost.getPreviewHost().getWidth();
        int height = this.chromeHost.getPreviewHost().getHeight();
        if (width <= 0 || height <= 0) {
            hnp.b("TemplateEditActivity", "vp_preview coverGate enter host not sized page=" + frame.getPageId() + " host=" + width + "x" + height);
        } else {
            X();
            this.placeholderController.q(frame, width, height);
        }
        hnp.a("TemplateEditActivity", "vp_preview coverGate enter CoverHolding page=" + frame.getPageId() + " host=" + width + "x" + height + " placeholderVisible=" + this.placeholderController.s() + " awaitMutationCommit");
    }

    public final TextureView C(View root) {
        TextureView textureView = null;
        if (!I(root)) {
            return null;
        }
        if (root instanceof TextureView) {
            TextureView textureView2 = (TextureView) root;
            if (textureView2.isAvailable() && textureView2.getWidth() > 0 && textureView2.getHeight() > 0) {
                textureView = textureView2;
            }
        }
        if (root instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) root;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                TextureView textureViewC = C(childAt);
                if (textureViewC != null && (textureView == null || textureViewC.getWidth() * textureViewC.getHeight() > textureView.getWidth() * textureView.getHeight())) {
                    textureView = textureViewC;
                }
            }
        }
        return textureView;
    }

    public final boolean D() {
        return this.packExportCoverActive ? this.packExportCoverBitmap != null : this.placeholderController.s();
    }

    public final boolean E() {
        return this.coldStartGate == ColdStartBlackGate.BlackHolding;
    }

    public final boolean F() {
        return this.coldStartGate == ColdStartBlackGate.CoverHolding;
    }

    public final boolean G() {
        ColdStartBlackGate coldStartBlackGate = this.coldStartGate;
        return coldStartBlackGate == ColdStartBlackGate.BlackHolding || coldStartBlackGate == ColdStartBlackGate.CoverHolding;
    }

    public final boolean H() {
        return this.coldStartGate == ColdStartBlackGate.CoverHolding && !this.coverHoldGlRevealed;
    }

    public final boolean I(View view) {
        while (view != null) {
            if (Math.abs(view.getTranslationX()) > 1.0f || Math.abs(view.getTranslationY()) > 1.0f) {
                return false;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return true;
    }

    public final void J() {
        if (this.packExportCoverActive) {
            hnp.a("TemplateEditActivity", "vp_preview blackGate markPresented skipped packExportCoverActive");
            return;
        }
        this.presentedAwaitJob = null;
        ColdStartBlackGate coldStartBlackGate = this.coldStartGate;
        this.coldStartGate = ColdStartBlackGate.Presented;
        this.videoSavePlaceholderGeneration++;
        this.placeholderController.u();
        this.coverHoldFrame = null;
        this.coverHoldGlRevealed = false;
        P();
        d0();
        W();
        hnp.a("TemplateEditActivity", "vp_preview blackGate markPresented from=" + coldStartBlackGate + " placeholderCleared=true");
        Function0<Unit> function0 = this.onColdStartPresented;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Nullable
    public final Object K(@NotNull Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public final boolean L() {
        return this.isBoundVideoTrack.invoke().booleanValue() && this.previewSession.R();
    }

    public final void M() {
        this.hostPauseCoverPending = true;
        t();
    }

    public final void N(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (this.packExportCoverActive) {
            hnp.a("TemplateEditActivity", "vp_preview onVideoPreviewRenderComplete packCover awaitCompositeHold");
            q();
            return;
        }
        ColdStartBlackGate coldStartBlackGate = this.coldStartGate;
        if (coldStartBlackGate == ColdStartBlackGate.Presented) {
            P();
            d0();
            hnp.a("TemplateEditActivity", "vp_preview onVideoPreviewRenderComplete alreadyPresented chrome=transparent");
            return;
        }
        boolean zR = coldStartBlackGate == ColdStartBlackGate.CoverHolding ? this.placeholderController.r(frame, this.chromeHost.getPreviewHost().getWidth(), this.chromeHost.getPreviewHost().getHeight()) : true;
        if (G() && !zR) {
            hnp.a("TemplateEditActivity", "vp_preview onVideoPreviewRenderComplete stale page=" + frame.getPageId());
            return;
        }
        hnp.a("TemplateEditActivity", "vp_preview onVideoPreviewRenderComplete gate=" + this.coldStartGate + " awaitCompositeHold");
        p();
    }

    public final void O() {
        int iIntValue;
        if (this.packExportCoverActive) {
            hnp.a("TemplateEditActivity", "vp_preview chromeBlack skipped packExportCoverActive");
            return;
        }
        Integer numValueOf = Integer.valueOf(this.chromeHost.getPreviewImage().getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            Integer numValueOf2 = Integer.valueOf(this.chromeHost.getPreviewImage().getMinimumWidth());
            Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
            iIntValue = num != null ? num.intValue() : RangesKt.coerceAtLeast(this.chromeHost.getPreviewImage().getLayoutParams().width, 1);
        }
        a.C0424a c0424aK = this.chromeHost.getPreviewImage().k(RangesKt.coerceAtLeast(iIntValue, 1));
        int iCoerceAtLeast = RangesKt.coerceAtLeast(c0424aK.c, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(c0424aK.d, 1);
        this.chromeHost.getPreviewImage().setImageBitmap(this.chromePlaceholderProvider.invoke(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(iCoerceAtLeast2)));
        this.chromeHost.getPreviewImage().setVisibility(0);
        X();
        hnp.a("TemplateEditActivity", "vp_preview chromeBlackPlaceholder size=" + iCoerceAtLeast + "x" + iCoerceAtLeast2 + " hostVisible=" + (this.chromeHost.getPreviewHost().getVisibility() == 0));
    }

    public final void P() {
        this.placeholderController.n();
        hnp.a("TemplateEditActivity", "fact vp_preview chromeTransparentPlaceholder hostVisible=" + (this.chromeHost.getPreviewHost().getVisibility() == 0) + " (view≠pixels)");
    }

    public final void Q() {
        if (this.packExportCoverActive) {
            this.chromeHost.getPreviewImage().setVisibility(0);
            this.chromeHost.getPreviewHost().setVisibility(0);
            hnp.d("TemplateEditActivity", "packExport cover keep-under-resume hostVisible=true coverOnTop=true");
        }
    }

    public final boolean R() {
        a.C0424a c0424aB = this.chromeHost.b();
        if (!this.chromeHost.r(c0424aB) && !this.chromeHost.v(c0424aB)) {
            this.chromeHost.getPreviewImage().requestLayout();
            this.chromeHost.getPreviewHost().requestLayout();
            hnp.a("TemplateEditActivity", "vp_preview preparePreviewHost deferred hostSized=false host=" + this.chromeHost.getPreviewHost().getWidth() + "x" + this.chromeHost.getPreviewHost().getHeight() + " expected=" + c0424aB.c + "x" + c0424aB.d);
            return false;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(this.chromeHost.getPreviewHost().getWidth(), c0424aB.c), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(this.chromeHost.getPreviewHost().getHeight(), c0424aB.d), 1);
        if (iCoerceAtLeast > 0 && iCoerceAtLeast2 > 0) {
            this.previewSession.a0(iCoerceAtLeast, iCoerceAtLeast2);
            if (this.previewSession.G0()) {
                this.chromeHost.p(iCoerceAtLeast, iCoerceAtLeast2);
            }
        }
        boolean z = this.chromeHost.getPreviewHost().getWidth() > 0;
        hnp.a("TemplateEditActivity", "vp_preview preparePreviewHost hostSized=" + z + " host=" + this.chromeHost.getPreviewHost().getWidth() + "x" + this.chromeHost.getPreviewHost().getHeight() + " applied=" + iCoerceAtLeast + "x" + iCoerceAtLeast2 + " attached=" + this.previewSession.G0());
        return iCoerceAtLeast > 0 && iCoerceAtLeast2 > 0 && this.chromeHost.r(c0424aB);
    }

    public final void S() {
        T(new Function0() { // from class: com.oplus.aiunit.vision.t4n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateVpVideoTrackHolder.V();
            }
        });
    }

    public final void T(@NotNull final Function0<Unit> onReady) {
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        if (R()) {
            onReady.invoke();
        } else {
            this.chromeHost.getPreviewImage().post(new Runnable() { // from class: com.oplus.aiunit.vision.u4n
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateVpVideoTrackHolder.U(this.i, onReady);
                }
            });
        }
    }

    public final void W() {
        this.chromeHost.getPreviewHost().bringToFront();
    }

    public final void X() {
        this.chromeHost.getPreviewImage().bringToFront();
    }

    public final void Y() {
        Bitmap bitmap = this.packExportCoverBitmap;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.packExportCoverBitmap = null;
    }

    public final boolean Z() {
        return this.isBoundVideoTrack.invoke().booleanValue() && this.previewSession.g1();
    }

    public final void a0() {
        if (this.coldStartGate == ColdStartBlackGate.CoverHolding && !this.coverHoldGlRevealed) {
            this.coverHoldGlRevealed = true;
            this.chromeHost.getPreviewHost().setVisibility(0);
            TemplatePreviewFrame templatePreviewFrame = this.coverHoldFrame;
            hnp.a("TemplateEditActivity", "vp_preview coverGate reveal afterMutationCommit page=" + (templatePreviewFrame != null ? templatePreviewFrame.getPageId() : null) + " hostUnderPlaceholder=true");
        }
    }

    public final void b0(@Nullable Function0<Unit> function0) {
        this.onColdStartPresented = function0;
    }

    public final void c() {
        this.hostPauseCoverPending = false;
        t();
        Job job = this.presentedAwaitJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.presentedAwaitJob = null;
        this.placeholderController.p();
        this.coverHoldFrame = null;
        this.coverHoldGlRevealed = false;
        if (this.previewSession.O()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                this.previewSession.J();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            hnp.a("TemplateEditActivity", "vp_preview blackGate abortCompositeHold onTrackLeave");
        }
        if (this.previewSession.t()) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                this.previewSession.z();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            hnp.a("TemplateEditActivity", "vp_preview blackGate abortMutation onTrackLeave");
        }
    }

    public final void c0(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.placeholderController.p();
        Y();
        String str = this.packExportCoverPath;
        if (str != null) {
            File file = new File(str);
            if (file.exists() && !file.delete()) {
                hnp.g("TemplateEditActivity", "packExport freeze drop old cover failed path=" + str);
            }
        }
        this.packExportCoverPath = null;
        this.packExportCoverActive = true;
        this.packExportCoverBitmap = bitmap;
        this.chromeHost.getPreviewImage().setImageDrawable(null);
        this.chromeHost.getPreviewImage().setImageBitmap(bitmap);
        this.chromeHost.getPreviewImage().setVisibility(0);
        this.chromeHost.getPreviewHost().setVisibility(8);
        X();
        hnp.d("TemplateEditActivity", "packExport freeze shown hostGone=true size=" + bitmap.getWidth() + "x" + bitmap.getHeight());
    }

    public final void d0() {
        this.chromeHost.getPreviewHost().setVisibility(0);
    }

    public final void e0(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.placeholderController.C(frame, this.chromeHost.getPreviewHost().getWidth(), this.chromeHost.getPreviewHost().getHeight());
    }

    public final boolean f0(@Nullable TemplatePreviewFrame frame) {
        if (!this.hostPauseCoverPending) {
            return false;
        }
        this.hostPauseCoverPending = false;
        return (frame == null || this.packExportCoverActive || !this.placeholderController.D(frame) || this.previewSession.O() || E()) ? false : true;
    }

    public final void n() {
        if (this.packExportCoverActive) {
            hnp.a("TemplateEditActivity", "fact vp_preview chromeTransparent skipped packExportCoverActive (view≠pixels)");
            return;
        }
        ColdStartBlackGate coldStartBlackGate = this.coldStartGate;
        if (coldStartBlackGate == ColdStartBlackGate.Presented) {
            P();
            return;
        }
        hnp.a("TemplateEditActivity", "fact vp_preview chromeTransparent skipped gate=" + coldStartBlackGate + " (await presented)");
    }

    @Nullable
    public final Object o(@NotNull Continuation<? super Boolean> continuation) {
        if (this.coldStartGate != ColdStartBlackGate.CoverHolding) {
            return Boxing.boxBoolean(true);
        }
        TemplatePreviewFrame templatePreviewFrame = this.coverHoldFrame;
        return templatePreviewFrame == null ? Boxing.boxBoolean(false) : this.placeholderController.o(templatePreviewFrame, this.chromeHost.getPreviewHost().getWidth(), this.chromeHost.getPreviewHost().getHeight(), continuation);
    }

    public final void p() {
        Job job = this.presentedAwaitJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.presentedAwaitJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1(this, null), 3, null);
    }

    public final void q() {
        Job job = this.presentedAwaitJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.presentedAwaitJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1(this, null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0) == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0) == r1) goto L47;
     */
    /* JADX WARN: Path cross not found for [B:10:0x0027, B:20:0x0048], limit reached: 49 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00a4 -> B:43:0x00a7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(Continuation<? super Unit> continuation) {
        TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1 templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1;
        if (continuation instanceof TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1) {
            templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1 = (TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1) continuation;
            int i = templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.label = i - Integer.MIN_VALUE;
            } else {
                templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1 = new TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1(this, continuation);
            }
        }
        Object obj = templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.previewSession.u()) {
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$2 templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$2 = new TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$2(this, null);
                templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.label = 1;
            } else {
                MainCoroutineDispatcher immediate2 = Dispatchers.getMain().getImmediate();
                TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3 templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3 = new TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3(this, null);
                templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.label = 2;
                if (BuildersKt.withContext(immediate2, templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$3, templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i2 == 2) {
            ResultKt.throwOnFailure(obj);
            if (!JobKt.isActive(templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.get$context())) {
                return Unit.INSTANCE;
            }
            templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.label = 3;
            if (DelayKt.delay(16L, templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (this.previewSession.u()) {
            if (!JobKt.isActive(templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.get$context()) && !this.packExportCoverActive && G()) {
                templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.label = 3;
                if (DelayKt.delay(16L, templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1) != coroutine_suspended) {
                    if (this.previewSession.u()) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        MainCoroutineDispatcher immediate3 = Dispatchers.getMain().getImmediate();
        TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$4 templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$4 = new TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$4(this, null);
        templateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1.label = 4;
        return coroutine_suspended;
    }

    @Nullable
    public final TemplatePackExportSnapshot s(boolean isPreviewReady) {
        if (!this.isBoundVideoTrack.invoke().booleanValue() || !isPreviewReady) {
            return null;
        }
        xgo xgoVarM1 = this.previewSession.m1();
        Pair<Float, Float> pairL0 = xgoVarM1.l0();
        return new TemplatePackExportSnapshot(xgoVarM1.m(), xgoVarM1.getPresentationShapeSpec(), xgoVarM1.getPreviewLayoutWidthPx(), xgoVarM1.getPreviewLayoutHeightPx(), xgoVarM1.N(), xgoVarM1.C0(), xgoVarM1.G0(), xgoVarM1.x(), pairL0.component1().floatValue(), pairL0.component2().floatValue(), xgoVarM1.I0());
    }

    public final void t() {
        Job job = this.hostResumeCoverJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.hostResumeCoverJob = null;
    }

    @Nullable
    public final Bitmap u() {
        Bitmap bitmap;
        TextureView textureViewC = C(this.chromeHost.getPreviewHost());
        if (textureViewC == null || !textureViewC.isAvailable() || textureViewC.getWidth() <= 0 || textureViewC.getHeight() <= 0 || (bitmap = textureViewC.getBitmap()) == null) {
            return null;
        }
        if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            return bitmap;
        }
        bitmap.recycle();
        return null;
    }

    public final void v() {
        this.hostPauseCoverPending = false;
        t();
        Job job = this.presentedAwaitJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.presentedAwaitJob = null;
        this.placeholderController.p();
        this.coverHoldFrame = null;
        this.coverHoldGlRevealed = false;
        ColdStartBlackGate coldStartBlackGate = this.coldStartGate;
        ColdStartBlackGate coldStartBlackGate2 = ColdStartBlackGate.Idle;
        if (coldStartBlackGate != coldStartBlackGate2) {
            hnp.a("TemplateEditActivity", "vp_preview blackGate clear from=" + coldStartBlackGate);
        }
        this.coldStartGate = coldStartBlackGate2;
    }

    public final void w() {
        if (this.packExportCoverActive) {
            z();
        } else {
            this.chromeHost.getPreviewHost().setVisibility(0);
        }
    }

    public final void x() {
        this.hostPauseCoverPending = false;
        t();
        Job job = this.presentedAwaitJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.presentedAwaitJob = null;
        this.videoSavePlaceholderGeneration++;
        this.coverHoldFrame = null;
        this.coverHoldGlRevealed = false;
        this.coldStartGate = ColdStartBlackGate.Idle;
        this.placeholderController.p();
        if (this.packExportCoverActive || this.packExportCoverBitmap != null) {
            this.packExportCoverActive = false;
            String str = this.packExportCoverPath;
            this.packExportCoverPath = null;
            this.videoSavePlaceholderGeneration++;
            this.placeholderController.n();
            Y();
            if (str != null) {
                new File(str).delete();
            }
        }
    }

    public final void y(@NotNull TemplatePreviewFrame frame, boolean play) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        t();
        B(frame);
        hnp.a("TemplateEditActivity", "vp_preview coverGate hostResume page=" + frame.getPageId());
        this.hostResumeCoverJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplateVpVideoTrackHolder$coverUntilOverlayPresented$1(this, play, null), 3, null);
    }

    public final void z() {
        boolean z = this.packExportCoverActive;
        this.packExportCoverActive = false;
        String str = this.packExportCoverPath;
        this.packExportCoverPath = null;
        this.videoSavePlaceholderGeneration++;
        Job job = this.presentedAwaitJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.presentedAwaitJob = null;
        this.coldStartGate = ColdStartBlackGate.Presented;
        this.placeholderController.n();
        Y();
        this.chromeHost.getPreviewImage().setVisibility(0);
        this.chromeHost.getPreviewHost().setVisibility(0);
        W();
        if (str != null) {
            File file = new File(str);
            if (file.exists() && !file.delete()) {
                hnp.g("TemplateEditActivity", "packExport cover cleanup failed path=" + str);
            }
        }
        hnp.d("TemplateEditActivity", "fact packExport cover dismissed hadCover=" + z + " hostShown=true");
    }
}

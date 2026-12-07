package com.heytap.health.video.internal.editor;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import androidx.compose.foundation.BasicTooltipDefaults;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.SessionGpuReleasedException;
import com.heytap.health.video.api.VideoEditorPreview;
import com.heytap.health.video.internal.editor.DepthPreviewOrchestrator;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.VideoEditorSpec;
import com.oplus.aiunit.vision.gn1;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.jc4;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.xgo;
import com.oplus.aiunit.vision.zgo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001[B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bH\u0086@¢\u0006\u0004\b \u0010\u001bJ\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020!¢\u0006\u0004\b%\u0010&J!\u0010'\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b'\u0010\u0017J!\u0010(\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b(\u0010\u0017J!\u0010,\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J7\u00101\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\b\b\u0002\u00100\u001a\u00020*¢\u0006\u0004\b1\u00102J\u001f\u00106\u001a\u00020\b2\u0006\u00103\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u008e\u0001\u0010A\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000e2\b\u0010:\u001a\u0004\u0018\u0001042\u0006\u0010;\u001a\u00020\u000e2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u001c\u0010?\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0>\u0012\u0006\u0012\u0004\u0018\u00010\u00010=2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0004\bA\u0010BJ(\u0010C\u001a\u00020\b2\u0006\u0010:\u001a\u0002042\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\bC\u0010DJ(\u0010E\u001a\u00020\b2\u0006\u00103\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\bE\u0010FJ\u008c\u0001\u0010Q\u001a\u00020\u00102\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020!2\b\u0010J\u001a\u0004\u0018\u00010\u00132\b\u0010K\u001a\u0004\u0018\u00010\u00132\"\u0010M\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0>\u0012\u0006\u0012\u0004\u0018\u00010\u00010L2\u001c\u0010N\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0>\u0012\u0006\u0012\u0004\u0018\u00010\u00010=2\b\b\u0002\u0010O\u001a\u00020\u000e2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010GH\u0086@¢\u0006\u0004\bQ\u0010RJF\u0010T\u001a\u0004\u0018\u00010\u00102\u0006\u0010S\u001a\u00020G2\u0006\u0010I\u001a\u00020!2\"\u0010M\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0>\u0012\u0006\u0012\u0004\u0018\u00010\u00010LH\u0086@¢\u0006\u0004\bT\u0010UJ \u0010W\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020!H\u0086@¢\u0006\u0004\bW\u0010XJ\u0018\u0010Y\u001a\u00020\b2\u0006\u0010S\u001a\u00020GH\u0086@¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010_R\u0016\u0010b\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010a¨\u0006c"}, d2 = {"Lcom/heytap/health/video/internal/editor/DepthPreviewOrchestrator;", "", "Lcom/oplus/aiunit/vision/xgo;", "editor", "", "stageIdleTimeoutMs", "<init>", "(Lcom/oplus/aiunit/vision/xgo;J)V", "", CmcdData.STREAMING_FORMAT_SS, "()V", "Lcom/oplus/aiunit/vision/r98;", "spec", "Lkotlin/Function0;", "", "isCancelled", "Lcom/oplus/aiunit/vision/q98;", "e", "(Lcom/oplus/aiunit/vision/r98;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", DownloadService.KEY_FOREGROUND, "background", "v", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", TtmlNode.TAG_P, "()Z", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isVideoSlot", "timeoutMs", "k", "(ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/ic4;", "region", "c", "(Lcom/oplus/aiunit/vision/ic4;)V", "n", "()Lcom/oplus/aiunit/vision/ic4;", "q", "z", "bitmap", "", "alpha", "t", "(Landroid/graphics/Bitmap;F)V", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "maskOutsideVideoAlpha", "u", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;F)V", "enabled", "", "colorHex", "w", "(ZLjava/lang/String;)V", "dofOnly", "cutoutEnabled", "cutoutColorHex", "depthEnabled", "applySlotMasks", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "onRestoreWindow", "backgroundPlate", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "originalUri", "savedWindow", "foregroundSlotMask", "backgroundSlotMask", "Lkotlin/Function2;", "reapplyWindow", "recomposeAfter", "keepOutline", "outlineFusedUri", "x", "(Landroid/net/Uri;Lcom/oplus/aiunit/vision/ic4;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLandroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "portraitUri", "o", "(Landroid/net/Uri;Lcom/oplus/aiunit/vision/ic4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TypedValues.AttributesType.S_TARGET, "r", "(ZLcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/xgo;", "b", "J", "Lcom/oplus/aiunit/vision/p4h;", "lastRingPreviewParams", UserInfo.SEX_FEMALE, "lastMaskOutsideVideoAlpha", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthPreviewOrchestrator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthPreviewOrchestrator.kt\ncom/heytap/health/video/internal/editor/DepthPreviewOrchestrator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
/* loaded from: classes10.dex */
public final class DepthPreviewOrchestrator {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final xgo editor;

    /* renamed from: b, reason: from kotlin metadata */
    public final long stageIdleTimeoutMs;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public RingPreviewParams lastRingPreviewParams;

    /* renamed from: d, reason: from kotlin metadata */
    public float lastMaskOutsideVideoAlpha;

    public DepthPreviewOrchestrator(@NotNull xgo editor, long j) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.editor = editor;
        this.stageIdleTimeoutMs = j;
        this.lastMaskOutsideVideoAlpha = 0.25f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object f(DepthPreviewOrchestrator depthPreviewOrchestrator, FusedStageApplySpec fusedStageApplySpec, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.oplus.aiunit.vision.xm5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(DepthPreviewOrchestrator.g());
                }
            };
        }
        return depthPreviewOrchestrator.e(fusedStageApplySpec, function0, continuation);
    }

    public static final boolean g() {
        return false;
    }

    public static /* synthetic */ Object l(DepthPreviewOrchestrator depthPreviewOrchestrator, boolean z, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 2500;
        }
        return depthPreviewOrchestrator.k(z, j, continuation);
    }

    public final void c(@NotNull ic4 region) {
        Intrinsics.checkNotNullParameter(region, "region");
        if (Intrinsics.areEqual(region, ic4.b.b)) {
            this.editor.g0();
            return;
        }
        if (!(region instanceof ic4.User)) {
            throw new NoWhenBranchMatchedException();
        }
        TextureWindowState textureWindowStateA = jc4.a(region);
        if (ic4.INSTANCE.b(textureWindowStateA)) {
            this.editor.g0();
        } else {
            this.editor.R(textureWindowStateA, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        if (r5.F(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@NotNull String str, @NotNull Function0<Boolean> function0, @NotNull Continuation<? super Unit> continuation) {
        DepthPreviewOrchestrator$applyCutoutSyncOnly$1 depthPreviewOrchestrator$applyCutoutSyncOnly$1;
        if (continuation instanceof DepthPreviewOrchestrator$applyCutoutSyncOnly$1) {
            depthPreviewOrchestrator$applyCutoutSyncOnly$1 = (DepthPreviewOrchestrator$applyCutoutSyncOnly$1) continuation;
            int i = depthPreviewOrchestrator$applyCutoutSyncOnly$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthPreviewOrchestrator$applyCutoutSyncOnly$1.label = i - Integer.MIN_VALUE;
            } else {
                depthPreviewOrchestrator$applyCutoutSyncOnly$1 = new DepthPreviewOrchestrator$applyCutoutSyncOnly$1(this, continuation);
            }
        }
        Object obj = depthPreviewOrchestrator$applyCutoutSyncOnly$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthPreviewOrchestrator$applyCutoutSyncOnly$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            w(true, str);
            xgo xgoVar = this.editor;
            depthPreviewOrchestrator$applyCutoutSyncOnly$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            depthPreviewOrchestrator$applyCutoutSyncOnly$1.L$1 = function0;
            depthPreviewOrchestrator$applyCutoutSyncOnly$1.label = 1;
            if (xgoVar.F(depthPreviewOrchestrator$applyCutoutSyncOnly$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        function0 = (Function0) depthPreviewOrchestrator$applyCutoutSyncOnly$1.L$1;
        str = (String) depthPreviewOrchestrator$applyCutoutSyncOnly$1.L$0;
        ResultKt.throwOnFailure(obj);
        if (function0.invoke().booleanValue()) {
            return Unit.INSTANCE;
        }
        this.editor.p();
        xgo xgoVar2 = this.editor;
        depthPreviewOrchestrator$applyCutoutSyncOnly$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        depthPreviewOrchestrator$applyCutoutSyncOnly$1.L$1 = SpillingKt.nullOutSpilledVariable(function0);
        depthPreviewOrchestrator$applyCutoutSyncOnly$1.label = 2;
    }

    public final Object e(FusedStageApplySpec fusedStageApplySpec, Function0<Boolean> function0, Continuation<? super q98> continuation) {
        return function0.invoke().booleanValue() ? q98.a.C0553a.a : this.editor.e(fusedStageApplySpec, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0415  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, boolean z, boolean z2, @Nullable String str, boolean z3, @NotNull Function0<Unit> function0, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Function0<Boolean> function02, @Nullable Bitmap bitmap3, @NotNull Continuation<? super Unit> continuation) {
        DepthPreviewOrchestrator$applyStaticPreviewState$1 depthPreviewOrchestrator$applyStaticPreviewState$1;
        Bitmap bitmap4;
        Function0<Boolean> function03;
        Bitmap bitmap5;
        boolean z4;
        boolean z5;
        Bitmap bitmap6;
        int i;
        boolean z6;
        Bitmap bitmap7;
        Bitmap bitmap8;
        Bitmap bitmap9;
        boolean z7;
        Bitmap bitmap10;
        Bitmap bitmap11;
        Bitmap bitmap12;
        Function0<Unit> function04;
        Function1<? super Continuation<? super Unit>, ? extends Object> function12;
        boolean z8;
        Function0<Boolean> function05;
        String str2;
        Bitmap bitmap13;
        int i2;
        boolean z9;
        Function0<Boolean> function06;
        Function1<? super Continuation<? super Unit>, ? extends Object> function13;
        String str3;
        Bitmap bitmap14;
        Bitmap bitmap15;
        Integer numBoxInt;
        Bitmap bitmap16;
        Integer numBoxInt2;
        xgo xgoVar;
        Object obj;
        Function0<Boolean> function07;
        boolean z10;
        Function1<? super Continuation<? super Unit>, ? extends Object> function14;
        String str4;
        Bitmap bitmap17;
        Bitmap bitmap18;
        boolean z11;
        boolean z12;
        Bitmap bitmap19;
        xgo xgoVar2;
        String str5 = str;
        boolean z13 = z3;
        Function0<Unit> function08 = function0;
        Function1<? super Continuation<? super Unit>, ? extends Object> function15 = function1;
        Function0<Boolean> function09 = function02;
        if (continuation instanceof DepthPreviewOrchestrator$applyStaticPreviewState$1) {
            depthPreviewOrchestrator$applyStaticPreviewState$1 = (DepthPreviewOrchestrator$applyStaticPreviewState$1) continuation;
            int i3 = depthPreviewOrchestrator$applyStaticPreviewState$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                depthPreviewOrchestrator$applyStaticPreviewState$1.label = i3 - Integer.MIN_VALUE;
            } else {
                depthPreviewOrchestrator$applyStaticPreviewState$1 = new DepthPreviewOrchestrator$applyStaticPreviewState$1(this, continuation);
            }
        }
        Object obj2 = depthPreviewOrchestrator$applyStaticPreviewState$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (depthPreviewOrchestrator$applyStaticPreviewState$1.label) {
            case 0:
                ResultKt.throwOnFailure(obj2);
                if (z) {
                    i = z13 != this.editor.N() ? 1 : 0;
                    if (i != 0 && !z13) {
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = bitmap;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = bitmap2;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = str5;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function15;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function09;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = bitmap3;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z2;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z13;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.I$0 = i;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.label = 1;
                        if (i(false, function09, depthPreviewOrchestrator$applyStaticPreviewState$1) != coroutine_suspended) {
                            z5 = z;
                            z7 = z2;
                            bitmap10 = bitmap;
                            bitmap11 = bitmap3;
                            bitmap12 = bitmap2;
                            if (!function09.invoke().booleanValue()) {
                                return Unit.INSTANCE;
                            }
                            this.editor.p();
                            xgo xgoVar3 = this.editor;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = bitmap10;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = bitmap12;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = str5;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function15;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function09;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = bitmap11;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z5;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z7;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z13;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.I$0 = i;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.label = 2;
                            if (xgoVar3.F(depthPreviewOrchestrator$applyStaticPreviewState$1) != coroutine_suspended) {
                                z4 = z7;
                                bitmap6 = bitmap11;
                                function03 = function09;
                                bitmap5 = bitmap12;
                                bitmap4 = bitmap10;
                                if (!function03.invoke().booleanValue()) {
                                    return Unit.INSTANCE;
                                }
                                z(bitmap4, bitmap5);
                                function08.invoke();
                                bitmap14 = bitmap5;
                                zgo.G(this.editor, bitmap6, 0.0f, 2, null);
                                if (bitmap6 != null) {
                                }
                                if (bitmap6 != null) {
                                }
                                if (bitmap4 != null) {
                                }
                                if (bitmap4 != null) {
                                }
                                if (bitmap14 != null) {
                                }
                                if (bitmap14 != null) {
                                }
                                StringBuilder sb = new StringBuilder();
                                boolean z14 = z4;
                                sb.append("BorderPreview applyStaticPreviewState dofOnly=");
                                sb.append(z5);
                                sb.append(" depth=");
                                sb.append(z13);
                                sb.append(" plate=");
                                sb.append(numBoxInt);
                                sb.append("x");
                                sb.append(numBoxInt);
                                sb.append(" bg=");
                                sb.append(numBoxInt);
                                sb.append("x");
                                sb.append(numBoxInt);
                                sb.append(" fg=");
                                sb.append(numBoxInt);
                                sb.append("x");
                                sb.append(numBoxInt2);
                                tho.d("DepthPreviewOrchestrator", sb.toString());
                                this.editor.l(true);
                                this.editor.p();
                                xgoVar = this.editor;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap16);
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap14);
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = str5;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function15;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function03;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap15);
                                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z5;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z14;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z13;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.label = 6;
                                obj = coroutine_suspended;
                                if (xgoVar.F(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                                }
                            }
                        }
                    } else if (i == 0 || !z13) {
                        z(bitmap, bitmap2);
                        function08.invoke();
                    } else {
                        z(bitmap, bitmap2);
                        function08.invoke();
                        this.editor.p();
                        xgo xgoVar4 = this.editor;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = bitmap;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = bitmap2;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = str5;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function15;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function09;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = bitmap3;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z2;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z13;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.I$0 = i;
                        depthPreviewOrchestrator$applyStaticPreviewState$1.label = 3;
                        if (xgoVar4.F(depthPreviewOrchestrator$applyStaticPreviewState$1) != coroutine_suspended) {
                            z5 = z;
                            z6 = z2;
                            bitmap7 = bitmap;
                            bitmap8 = bitmap3;
                            bitmap9 = bitmap2;
                            if (!function09.invoke().booleanValue()) {
                                return Unit.INSTANCE;
                            }
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = bitmap7;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = bitmap9;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = str5;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function15;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function09;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = bitmap8;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z5;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z6;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z13;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.I$0 = i;
                            depthPreviewOrchestrator$applyStaticPreviewState$1.label = 4;
                            if (i(true, function09, depthPreviewOrchestrator$applyStaticPreviewState$1) != coroutine_suspended) {
                                Function1<? super Continuation<? super Unit>, ? extends Object> function16 = function15;
                                function04 = function08;
                                function12 = function16;
                                z8 = z13;
                                function05 = function09;
                                str2 = str5;
                                bitmap13 = bitmap8;
                                i2 = i;
                                if (!function05.invoke().booleanValue()) {
                                    return Unit.INSTANCE;
                                }
                                this.editor.p();
                                xgo xgoVar5 = this.editor;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = bitmap7;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = bitmap9;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = str2;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function04;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function12;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function05;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = bitmap13;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z5;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z6;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z8;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.I$0 = i2;
                                depthPreviewOrchestrator$applyStaticPreviewState$1.label = 5;
                                if (xgoVar5.F(depthPreviewOrchestrator$applyStaticPreviewState$1) != coroutine_suspended) {
                                    z9 = z8;
                                    z4 = z6;
                                    bitmap6 = bitmap13;
                                    function06 = function05;
                                    function13 = function12;
                                    function08 = function04;
                                    str3 = str2;
                                    bitmap5 = bitmap9;
                                    bitmap4 = bitmap7;
                                    if (!function06.invoke().booleanValue()) {
                                        return Unit.INSTANCE;
                                    }
                                    Function1<? super Continuation<? super Unit>, ? extends Object> function17 = function13;
                                    z13 = z9;
                                    function03 = function06;
                                    str5 = str3;
                                    function15 = function17;
                                    bitmap14 = bitmap5;
                                    zgo.G(this.editor, bitmap6, 0.0f, 2, null);
                                    Integer numBoxInt3 = bitmap6 != null ? Boxing.boxInt(bitmap6.getWidth()) : null;
                                    Integer numBoxInt4 = bitmap6 != null ? Boxing.boxInt(bitmap6.getHeight()) : null;
                                    Integer numBoxInt5 = bitmap4 != null ? Boxing.boxInt(bitmap4.getWidth()) : null;
                                    Integer numBoxInt6 = bitmap4 != null ? Boxing.boxInt(bitmap4.getHeight()) : null;
                                    if (bitmap14 != null) {
                                        bitmap15 = bitmap6;
                                        numBoxInt = Boxing.boxInt(bitmap14.getWidth());
                                    } else {
                                        bitmap15 = bitmap6;
                                        numBoxInt = null;
                                    }
                                    if (bitmap14 != null) {
                                        bitmap16 = bitmap4;
                                        numBoxInt2 = Boxing.boxInt(bitmap14.getHeight());
                                    } else {
                                        bitmap16 = bitmap4;
                                        numBoxInt2 = null;
                                    }
                                    StringBuilder sb2 = new StringBuilder();
                                    boolean z142 = z4;
                                    sb2.append("BorderPreview applyStaticPreviewState dofOnly=");
                                    sb2.append(z5);
                                    sb2.append(" depth=");
                                    sb2.append(z13);
                                    sb2.append(" plate=");
                                    sb2.append(numBoxInt3);
                                    sb2.append("x");
                                    sb2.append(numBoxInt4);
                                    sb2.append(" bg=");
                                    sb2.append(numBoxInt5);
                                    sb2.append("x");
                                    sb2.append(numBoxInt6);
                                    sb2.append(" fg=");
                                    sb2.append(numBoxInt);
                                    sb2.append("x");
                                    sb2.append(numBoxInt2);
                                    tho.d("DepthPreviewOrchestrator", sb2.toString());
                                    this.editor.l(true);
                                    this.editor.p();
                                    xgoVar = this.editor;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap16);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap14);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = str5;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function15;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function03;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap15);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z5;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z142;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z13;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.label = 6;
                                    obj = coroutine_suspended;
                                    if (xgoVar.F(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                                        return obj;
                                    }
                                    String str6 = str5;
                                    function07 = function03;
                                    z10 = z13;
                                    function14 = function15;
                                    str4 = str6;
                                    bitmap17 = bitmap14;
                                    bitmap18 = bitmap16;
                                    z11 = z142;
                                    z12 = z5;
                                    bitmap19 = bitmap15;
                                    if (!function07.invoke().booleanValue()) {
                                        return Unit.INSTANCE;
                                    }
                                    w(z11, str4);
                                    this.editor.p();
                                    xgo xgoVar6 = this.editor;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap18);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap17);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function14;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function07;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap19);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z12;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z11;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z10;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.label = 7;
                                    if (xgoVar6.F(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                                        return obj;
                                    }
                                    if (!function07.invoke().booleanValue()) {
                                        return Unit.INSTANCE;
                                    }
                                    if (!z12) {
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap18);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap17);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function14;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function07;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap19);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z12;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z11;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z10;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.label = 8;
                                        if (i(z10, function07, depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                                            return obj;
                                        }
                                        this.editor.p();
                                        xgoVar2 = this.editor;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap18);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap17);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function14;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function07;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap19);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z12;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z11;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z10;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.label = 9;
                                        if (xgoVar2.F(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                                            return obj;
                                        }
                                        if (function07.invoke().booleanValue()) {
                                            return Unit.INSTANCE;
                                        }
                                        function08.invoke();
                                        this.editor.p();
                                        xgo xgoVar7 = this.editor;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap18);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap17);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = SpillingKt.nullOutSpilledVariable(function08);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function14;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function07;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap19);
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z12;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z11;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z10;
                                        depthPreviewOrchestrator$applyStaticPreviewState$1.label = 10;
                                        if (xgoVar7.F(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                                            return obj;
                                        }
                                        if (function07.invoke().booleanValue()) {
                                            return Unit.INSTANCE;
                                        }
                                    }
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap18);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap17);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = SpillingKt.nullOutSpilledVariable(function08);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = SpillingKt.nullOutSpilledVariable(function14);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function07;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap19);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z12;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z11;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z10;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.label = 11;
                                    if (function14.invoke(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                                        return obj;
                                    }
                                    if (function07.invoke().booleanValue()) {
                                        return Unit.INSTANCE;
                                    }
                                    this.editor.p();
                                    xgo xgoVar8 = this.editor;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap18);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap17);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = SpillingKt.nullOutSpilledVariable(function08);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = SpillingKt.nullOutSpilledVariable(function14);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = SpillingKt.nullOutSpilledVariable(function07);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap19);
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z12;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z11;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z10;
                                    depthPreviewOrchestrator$applyStaticPreviewState$1.label = 12;
                                    if (xgoVar8.F(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                                        return obj;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                q(bitmap, bitmap2);
                function08.invoke();
                bitmap4 = bitmap;
                function03 = function09;
                bitmap5 = bitmap2;
                z4 = z2;
                z5 = z;
                bitmap6 = bitmap3;
                bitmap14 = bitmap5;
                zgo.G(this.editor, bitmap6, 0.0f, 2, null);
                if (bitmap6 != null) {
                }
                if (bitmap6 != null) {
                }
                if (bitmap4 != null) {
                }
                if (bitmap4 != null) {
                }
                if (bitmap14 != null) {
                }
                if (bitmap14 != null) {
                }
                StringBuilder sb22 = new StringBuilder();
                boolean z1422 = z4;
                sb22.append("BorderPreview applyStaticPreviewState dofOnly=");
                sb22.append(z5);
                sb22.append(" depth=");
                sb22.append(z13);
                sb22.append(" plate=");
                sb22.append(numBoxInt3);
                sb22.append("x");
                sb22.append(numBoxInt4);
                sb22.append(" bg=");
                sb22.append(numBoxInt5);
                sb22.append("x");
                sb22.append(numBoxInt6);
                sb22.append(" fg=");
                sb22.append(numBoxInt);
                sb22.append("x");
                sb22.append(numBoxInt2);
                tho.d("DepthPreviewOrchestrator", sb22.toString());
                this.editor.l(true);
                this.editor.p();
                xgoVar = this.editor;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap16);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap14);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = str5;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function15;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function03;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap15);
                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z5;
                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z1422;
                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z13;
                depthPreviewOrchestrator$applyStaticPreviewState$1.label = 6;
                obj = coroutine_suspended;
                if (xgoVar.F(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                }
            case 1:
                int i4 = depthPreviewOrchestrator$applyStaticPreviewState$1.I$0;
                boolean z15 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z7 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                z5 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                Bitmap bitmap20 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                Function0<Boolean> function010 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                Function1<? super Continuation<? super Unit>, ? extends Object> function18 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                Function0<Unit> function011 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                String str7 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                bitmap12 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                bitmap10 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                function15 = function18;
                function08 = function011;
                i = i4;
                bitmap11 = bitmap20;
                str5 = str7;
                function09 = function010;
                z13 = z15;
                if (!function09.invoke().booleanValue()) {
                }
                break;
            case 2:
                boolean z16 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z4 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                boolean z17 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                Bitmap bitmap21 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                Function0<Boolean> function012 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                Function1<? super Continuation<? super Unit>, ? extends Object> function19 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                function08 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                String str8 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                bitmap5 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                bitmap4 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                z13 = z16;
                function03 = function012;
                str5 = str8;
                function15 = function19;
                z5 = z17;
                bitmap6 = bitmap21;
                if (!function03.invoke().booleanValue()) {
                }
                break;
            case 3:
                int i5 = depthPreviewOrchestrator$applyStaticPreviewState$1.I$0;
                boolean z18 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z6 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                z5 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                Bitmap bitmap22 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                Function0<Boolean> function013 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                Function1<? super Continuation<? super Unit>, ? extends Object> function110 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                Function0<Unit> function014 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                String str9 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                bitmap9 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                bitmap7 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                function15 = function110;
                function08 = function014;
                i = i5;
                bitmap8 = bitmap22;
                str5 = str9;
                function09 = function013;
                z13 = z18;
                if (!function09.invoke().booleanValue()) {
                }
                break;
            case 4:
                i2 = depthPreviewOrchestrator$applyStaticPreviewState$1.I$0;
                z8 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z6 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                z5 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                bitmap13 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                function05 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                function12 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                function04 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                str2 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                bitmap9 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                bitmap7 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                if (!function05.invoke().booleanValue()) {
                }
                break;
            case 5:
                z9 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z4 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                boolean z19 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                Bitmap bitmap23 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                function06 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                function13 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                function08 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                str3 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                bitmap5 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                bitmap4 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                z5 = z19;
                bitmap6 = bitmap23;
                if (!function06.invoke().booleanValue()) {
                }
                break;
            case 6:
                z10 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z11 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                z12 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                bitmap19 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                function07 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                function14 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                function08 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                str4 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                Bitmap bitmap24 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                Bitmap bitmap25 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                bitmap18 = bitmap25;
                bitmap17 = bitmap24;
                obj = coroutine_suspended;
                if (!function07.invoke().booleanValue()) {
                }
                break;
            case 7:
                z10 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z11 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                z12 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                bitmap19 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                function07 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                function14 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                function08 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                str4 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                Bitmap bitmap26 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                Bitmap bitmap27 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                bitmap18 = bitmap27;
                bitmap17 = bitmap26;
                obj = coroutine_suspended;
                if (!function07.invoke().booleanValue()) {
                }
                break;
            case 8:
                z10 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z11 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                z12 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                bitmap19 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                function07 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                function14 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                function08 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                str4 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                Bitmap bitmap28 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                Bitmap bitmap29 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                bitmap18 = bitmap29;
                bitmap17 = bitmap28;
                obj = coroutine_suspended;
                this.editor.p();
                xgoVar2 = this.editor;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap18);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap17);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = function08;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = function14;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function07;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap19);
                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z12;
                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z11;
                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z10;
                depthPreviewOrchestrator$applyStaticPreviewState$1.label = 9;
                if (xgoVar2.F(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                }
                if (function07.invoke().booleanValue()) {
                }
                break;
            case 9:
                z10 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z11 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                z12 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                bitmap19 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                function07 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                function14 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                function08 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                str4 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                Bitmap bitmap30 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                Bitmap bitmap31 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                bitmap18 = bitmap31;
                bitmap17 = bitmap30;
                obj = coroutine_suspended;
                if (function07.invoke().booleanValue()) {
                }
                break;
            case 10:
                z10 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z11 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                z12 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                bitmap19 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                function07 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                function14 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                function08 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                str4 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                Bitmap bitmap32 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                Bitmap bitmap33 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                bitmap18 = bitmap33;
                bitmap17 = bitmap32;
                obj = coroutine_suspended;
                if (function07.invoke().booleanValue()) {
                }
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap18);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap17);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$3 = SpillingKt.nullOutSpilledVariable(function08);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$4 = SpillingKt.nullOutSpilledVariable(function14);
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$5 = function07;
                depthPreviewOrchestrator$applyStaticPreviewState$1.L$6 = SpillingKt.nullOutSpilledVariable(bitmap19);
                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0 = z12;
                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1 = z11;
                depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2 = z10;
                depthPreviewOrchestrator$applyStaticPreviewState$1.label = 11;
                if (function14.invoke(depthPreviewOrchestrator$applyStaticPreviewState$1) == obj) {
                }
                if (function07.invoke().booleanValue()) {
                }
                break;
            case 11:
                z10 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$2;
                z11 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$1;
                z12 = depthPreviewOrchestrator$applyStaticPreviewState$1.Z$0;
                bitmap19 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$6;
                function07 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$5;
                function14 = (Function1) depthPreviewOrchestrator$applyStaticPreviewState$1.L$4;
                function08 = (Function0) depthPreviewOrchestrator$applyStaticPreviewState$1.L$3;
                str4 = (String) depthPreviewOrchestrator$applyStaticPreviewState$1.L$2;
                Bitmap bitmap34 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$1;
                Bitmap bitmap35 = (Bitmap) depthPreviewOrchestrator$applyStaticPreviewState$1.L$0;
                ResultKt.throwOnFailure(obj2);
                bitmap18 = bitmap35;
                bitmap17 = bitmap34;
                obj = coroutine_suspended;
                if (function07.invoke().booleanValue()) {
                }
                break;
            case 12:
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Nullable
    public final Object i(boolean z, @NotNull Function0<Boolean> function0, @NotNull Continuation<? super Unit> continuation) {
        Object objE;
        return (!function0.invoke().booleanValue() && (objE = e(new FusedStageApplySpec(null, null, false, Boxing.boxBoolean(z), null, null, null, 119, null), function0, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objE : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@NotNull Continuation<? super Boolean> continuation) {
        DepthPreviewOrchestrator$awaitPreviewReady$1 depthPreviewOrchestrator$awaitPreviewReady$1;
        if (continuation instanceof DepthPreviewOrchestrator$awaitPreviewReady$1) {
            depthPreviewOrchestrator$awaitPreviewReady$1 = (DepthPreviewOrchestrator$awaitPreviewReady$1) continuation;
            int i = depthPreviewOrchestrator$awaitPreviewReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthPreviewOrchestrator$awaitPreviewReady$1.label = i - Integer.MIN_VALUE;
            } else {
                depthPreviewOrchestrator$awaitPreviewReady$1 = new DepthPreviewOrchestrator$awaitPreviewReady$1(this, continuation);
            }
        }
        Object obj = depthPreviewOrchestrator$awaitPreviewReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthPreviewOrchestrator$awaitPreviewReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.editor.V()) {
                return Boxing.boxBoolean(true);
            }
            xgo xgoVar = this.editor;
            depthPreviewOrchestrator$awaitPreviewReady$1.label = 1;
            if (xgoVar.a0(depthPreviewOrchestrator$awaitPreviewReady$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(this.editor.V());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(boolean z, long j, @NotNull Continuation<? super Boolean> continuation) {
        DepthPreviewOrchestrator$awaitReadyForCropApply$1 depthPreviewOrchestrator$awaitReadyForCropApply$1;
        if (continuation instanceof DepthPreviewOrchestrator$awaitReadyForCropApply$1) {
            depthPreviewOrchestrator$awaitReadyForCropApply$1 = (DepthPreviewOrchestrator$awaitReadyForCropApply$1) continuation;
            int i = depthPreviewOrchestrator$awaitReadyForCropApply$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthPreviewOrchestrator$awaitReadyForCropApply$1.label = i - Integer.MIN_VALUE;
            } else {
                depthPreviewOrchestrator$awaitReadyForCropApply$1 = new DepthPreviewOrchestrator$awaitReadyForCropApply$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = depthPreviewOrchestrator$awaitReadyForCropApply$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthPreviewOrchestrator$awaitReadyForCropApply$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 1L);
            DepthPreviewOrchestrator$awaitReadyForCropApply$2 depthPreviewOrchestrator$awaitReadyForCropApply$2 = new DepthPreviewOrchestrator$awaitReadyForCropApply$2(this, z, null);
            depthPreviewOrchestrator$awaitReadyForCropApply$1.Z$0 = z;
            depthPreviewOrchestrator$awaitReadyForCropApply$1.J$0 = j;
            depthPreviewOrchestrator$awaitReadyForCropApply$1.J$1 = jCoerceAtLeast;
            depthPreviewOrchestrator$awaitReadyForCropApply$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jCoerceAtLeast, depthPreviewOrchestrator$awaitReadyForCropApply$2, depthPreviewOrchestrator$awaitReadyForCropApply$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        Boolean bool = (Boolean) objWithTimeoutOrNull;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    @Nullable
    public final Object m(@NotNull Continuation<? super Unit> continuation) {
        Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.stageIdleTimeoutMs, new DepthPreviewOrchestrator$awaitStageIdle$2(this, null), continuation);
        return objWithTimeoutOrNull == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithTimeoutOrNull : Unit.INSTANCE;
    }

    @NotNull
    public final ic4 n() {
        return ic4.INSTANCE.a(this.editor.m());
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0174 A[PHI: r2 r4 r5 r9 r11 r12
  0x0174: PHI (r2v12 boolean) = (r2v11 boolean), (r2v17 boolean) binds: [B:41:0x0171, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x0174: PHI (r4v5 com.oplus.aiunit.vision.q98) = (r4v4 com.oplus.aiunit.vision.q98), (r4v13 com.oplus.aiunit.vision.q98) binds: [B:41:0x0171, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x0174: PHI (r5v5 android.net.Uri) = (r5v4 android.net.Uri), (r5v14 android.net.Uri) binds: [B:41:0x0171, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x0174: PHI (r9v3 kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.ic4, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
  (r9v2 kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.ic4, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r9v9 kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.ic4, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
 binds: [B:41:0x0171, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x0174: PHI (r11v5 com.oplus.aiunit.vision.ic4) = (r11v4 com.oplus.aiunit.vision.ic4), (r11v12 com.oplus.aiunit.vision.ic4) binds: [B:41:0x0171, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x0174: PHI (r12v4 android.net.Uri) = (r12v3 android.net.Uri), (r12v9 android.net.Uri) binds: [B:41:0x0171, B:21:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(@NotNull Uri uri, @NotNull ic4 ic4Var, @NotNull Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super q98> continuation) {
        DepthPreviewOrchestrator$enableVideoDepthAfterPortrait$1 depthPreviewOrchestrator$enableVideoDepthAfterPortrait$1;
        Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function22;
        boolean z;
        Uri uri2;
        ic4 ic4Var2;
        Uri uri3;
        q98 q98Var;
        Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function23;
        xgo xgoVar;
        xgo xgoVar2;
        boolean z2;
        q98 q98Var2;
        Uri uri4;
        Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function24;
        ic4 ic4Var3;
        Uri uri5;
        if (continuation instanceof DepthPreviewOrchestrator$enableVideoDepthAfterPortrait$1) {
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$1 = (DepthPreviewOrchestrator$enableVideoDepthAfterPortrait$1) continuation;
            int i = depthPreviewOrchestrator$enableVideoDepthAfterPortrait$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$1.label = i - Integer.MIN_VALUE;
            } else {
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$1 = new DepthPreviewOrchestrator$enableVideoDepthAfterPortrait$1(this, continuation);
            }
        }
        DepthPreviewOrchestrator$enableVideoDepthAfterPortrait$1 depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12 = depthPreviewOrchestrator$enableVideoDepthAfterPortrait$1;
        Object objF = depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            Uri uriW = this.editor.w();
            if (uriW == null) {
                return null;
            }
            this.editor.v();
            VideoEditorPreview.y0(this.editor, false, false, 3, null);
            boolean zU = this.editor.u();
            FusedStageApplySpec fusedStageApplySpec = new FusedStageApplySpec(uriW, uri, false, Boxing.boxBoolean(true), Boxing.boxBoolean(zU), zU ? this.editor.J0() : null, null, 68, null);
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0 = SpillingKt.nullOutSpilledVariable(uri);
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1 = ic4Var;
            function22 = function2;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2 = function22;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3 = SpillingKt.nullOutSpilledVariable(uriW);
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0 = zU;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.label = 1;
            objF = f(this, fusedStageApplySpec, null, depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12, 2, null);
            if (objF != coroutine_suspended) {
                z = zU;
                uri2 = uriW;
                ic4Var2 = ic4Var;
                uri3 = uri;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                z = depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0;
                q98Var = (q98) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4;
                uri2 = (Uri) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3;
                function23 = (Function2) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2;
                ic4Var2 = (ic4) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1;
                uri3 = (Uri) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0;
                ResultKt.throwOnFailure(objF);
                xgoVar = this.editor;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1 = ic4Var2;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2 = function23;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3 = SpillingKt.nullOutSpilledVariable(uri2);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4 = q98Var;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0 = z;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.label = 3;
                if (xgoVar.e0(depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12) != coroutine_suspended) {
                    xgoVar2 = this.editor;
                    depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
                    depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1 = ic4Var2;
                    depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2 = function23;
                    depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3 = SpillingKt.nullOutSpilledVariable(uri2);
                    depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4 = q98Var;
                    depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0 = z;
                    depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.label = 4;
                    if (xgoVar2.F(depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12) != coroutine_suspended) {
                    }
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q98 q98Var3 = (q98) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4;
                    ResultKt.throwOnFailure(objF);
                    return q98Var3;
                }
                z2 = depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0;
                q98Var2 = (q98) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4;
                uri4 = (Uri) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3;
                function24 = (Function2) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2;
                ic4Var3 = (ic4) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1;
                uri5 = (Uri) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0;
                ResultKt.throwOnFailure(objF);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0 = SpillingKt.nullOutSpilledVariable(uri5);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1 = SpillingKt.nullOutSpilledVariable(ic4Var3);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2 = SpillingKt.nullOutSpilledVariable(function24);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4 = q98Var2;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0 = z2;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.label = 5;
                return function24.invoke(ic4Var3, depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12) != coroutine_suspended ? coroutine_suspended : q98Var2;
            }
            z = depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0;
            q98Var = (q98) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4;
            uri2 = (Uri) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3;
            function23 = (Function2) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2;
            ic4 ic4Var4 = (ic4) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1;
            Uri uri6 = (Uri) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0;
            ResultKt.throwOnFailure(objF);
            uri3 = uri6;
            ic4Var2 = ic4Var4;
            xgoVar2 = this.editor;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1 = ic4Var2;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2 = function23;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3 = SpillingKt.nullOutSpilledVariable(uri2);
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4 = q98Var;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0 = z;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.label = 4;
            if (xgoVar2.F(depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12) != coroutine_suspended) {
                z2 = z;
                q98Var2 = q98Var;
                uri4 = uri2;
                function24 = function23;
                ic4Var3 = ic4Var2;
                uri5 = uri3;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0 = SpillingKt.nullOutSpilledVariable(uri5);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1 = SpillingKt.nullOutSpilledVariable(ic4Var3);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2 = SpillingKt.nullOutSpilledVariable(function24);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3 = SpillingKt.nullOutSpilledVariable(uri4);
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4 = q98Var2;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0 = z2;
                depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.label = 5;
                if (function24.invoke(ic4Var3, depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12) != coroutine_suspended) {
                }
            }
        }
        z = depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0;
        Uri uri7 = (Uri) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3;
        Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function25 = (Function2) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2;
        ic4Var2 = (ic4) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1;
        uri3 = (Uri) depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0;
        ResultKt.throwOnFailure(objF);
        function22 = function25;
        uri2 = uri7;
        q98Var = (q98) objF;
        if (!(q98Var instanceof q98.Success)) {
            return q98Var;
        }
        depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
        depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1 = ic4Var2;
        depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2 = function22;
        depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3 = SpillingKt.nullOutSpilledVariable(uri2);
        depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4 = q98Var;
        depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0 = z;
        depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.label = 2;
        if (m(depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12) != coroutine_suspended) {
            function23 = function22;
            xgoVar = this.editor;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$0 = SpillingKt.nullOutSpilledVariable(uri3);
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$1 = ic4Var2;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$2 = function23;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$3 = SpillingKt.nullOutSpilledVariable(uri2);
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.L$4 = q98Var;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.Z$0 = z;
            depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12.label = 3;
            if (xgoVar.e0(depthPreviewOrchestrator$enableVideoDepthAfterPortrait$12) != coroutine_suspended) {
            }
        }
    }

    public final boolean p() {
        return this.editor.V();
    }

    public final void q(@Nullable Bitmap background, @Nullable Bitmap foreground) {
        s();
        this.editor.L0(new VideoEditorSpec(null, null, 2, null));
        zgo.d0(this.editor, background, foreground, 0.0f, 0.0f, 12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(boolean z, @NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation) {
        DepthPreviewOrchestrator$reapplyCropRegion$1 depthPreviewOrchestrator$reapplyCropRegion$1;
        DepthPreviewOrchestrator depthPreviewOrchestrator;
        if (continuation instanceof DepthPreviewOrchestrator$reapplyCropRegion$1) {
            depthPreviewOrchestrator$reapplyCropRegion$1 = (DepthPreviewOrchestrator$reapplyCropRegion$1) continuation;
            int i = depthPreviewOrchestrator$reapplyCropRegion$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthPreviewOrchestrator$reapplyCropRegion$1.label = i - Integer.MIN_VALUE;
            } else {
                depthPreviewOrchestrator$reapplyCropRegion$1 = new DepthPreviewOrchestrator$reapplyCropRegion$1(this, continuation);
            }
        }
        DepthPreviewOrchestrator$reapplyCropRegion$1 depthPreviewOrchestrator$reapplyCropRegion$12 = depthPreviewOrchestrator$reapplyCropRegion$1;
        Object objL = depthPreviewOrchestrator$reapplyCropRegion$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthPreviewOrchestrator$reapplyCropRegion$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objL);
            depthPreviewOrchestrator$reapplyCropRegion$12.L$0 = ic4Var;
            depthPreviewOrchestrator$reapplyCropRegion$12.Z$0 = z;
            depthPreviewOrchestrator$reapplyCropRegion$12.label = 1;
            depthPreviewOrchestrator = this;
            objL = l(depthPreviewOrchestrator, z, 0L, depthPreviewOrchestrator$reapplyCropRegion$12, 2, null);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ic4Var = (ic4) depthPreviewOrchestrator$reapplyCropRegion$12.L$0;
            ResultKt.throwOnFailure(objL);
            depthPreviewOrchestrator = this;
        }
        if (!((Boolean) objL).booleanValue()) {
            return Unit.INSTANCE;
        }
        depthPreviewOrchestrator.c(ic4Var);
        return Unit.INSTANCE;
    }

    public final void s() {
        if (!this.editor.i()) {
            throw new SessionGpuReleasedException("Preview GPU session released; release editor and create a new one before compose");
        }
    }

    public final void t(@Nullable Bitmap bitmap, float alpha) {
        this.editor.K(bitmap, alpha);
    }

    public final void u(@Nullable Bitmap foreground, @Nullable Bitmap background, @Nullable RingPreviewParams ringPreviewParams, float maskOutsideVideoAlpha) {
        this.lastRingPreviewParams = ringPreviewParams;
        this.lastMaskOutsideVideoAlpha = maskOutsideVideoAlpha;
        xgo xgoVar = this.editor;
        gn1 gn1Var = gn1.a;
        xgoVar.E0(gn1Var.a(foreground), gn1Var.a(background), ringPreviewParams, maskOutsideVideoAlpha);
    }

    public final void v(Bitmap foreground, Bitmap background) {
        xgo xgoVar = this.editor;
        gn1 gn1Var = gn1.a;
        xgoVar.E0(gn1Var.a(foreground), gn1Var.a(background), this.lastRingPreviewParams, this.lastMaskOutsideVideoAlpha);
    }

    public final void w(boolean enabled, @Nullable String colorHex) {
        this.editor.i0(enabled);
        if (colorHex != null) {
            if (StringsKt.isBlank(colorHex)) {
                colorHex = null;
            }
            if (colorHex != null) {
                this.editor.H(colorHex);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x02d7, code lost:
    
        if (r13.invoke(r9, r3) != r7) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(@NotNull Uri uri, @NotNull ic4 ic4Var, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @NotNull Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, boolean z, @Nullable Uri uri2, @NotNull Continuation<? super q98> continuation) {
        DepthPreviewOrchestrator$turnOffVideoDepth$1 depthPreviewOrchestrator$turnOffVideoDepth$1;
        Bitmap bitmap3;
        Uri uri3;
        ic4 ic4Var2;
        Object obj;
        boolean z2;
        long j;
        Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function22;
        Function1<? super Continuation<? super Unit>, ? extends Object> function12;
        Uri uri4;
        Bitmap bitmap4;
        Uri uri5;
        Function1<? super Continuation<? super Unit>, ? extends Object> function13;
        Uri uri6;
        Uri uri7;
        boolean z3;
        ic4 ic4Var3;
        q98 q98Var;
        Uri uri8;
        Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function23;
        Bitmap bitmap5;
        Bitmap bitmap6;
        xgo xgoVar;
        long j2;
        boolean z4;
        q98 q98Var2;
        Uri uri9;
        Uri uri10;
        boolean z5 = z;
        if (continuation instanceof DepthPreviewOrchestrator$turnOffVideoDepth$1) {
            depthPreviewOrchestrator$turnOffVideoDepth$1 = (DepthPreviewOrchestrator$turnOffVideoDepth$1) continuation;
            int i = depthPreviewOrchestrator$turnOffVideoDepth$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthPreviewOrchestrator$turnOffVideoDepth$1.label = i - Integer.MIN_VALUE;
            } else {
                depthPreviewOrchestrator$turnOffVideoDepth$1 = new DepthPreviewOrchestrator$turnOffVideoDepth$1(this, continuation);
            }
        }
        DepthPreviewOrchestrator$turnOffVideoDepth$1 depthPreviewOrchestrator$turnOffVideoDepth$12 = depthPreviewOrchestrator$turnOffVideoDepth$1;
        Object obj2 = depthPreviewOrchestrator$turnOffVideoDepth$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthPreviewOrchestrator$turnOffVideoDepth$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.editor.l(true);
            bitmap3 = bitmap2;
            v(bitmap, bitmap3);
            Uri uriA0 = !z5 ? null : uri2 == null ? this.editor.A0() : uri2;
            tho.d("DepthPreviewOrchestrator", "intent turnOffVideoDepth keepOutline=" + z5 + " fused=" + uriA0 + " original=" + uri + " (≠pixels)");
            uri3 = uriA0;
            FusedStageApplySpec fusedStageApplySpec = new FusedStageApplySpec(uri, uri3, false, Boxing.boxBoolean(false), Boxing.boxBoolean(z5), z5 ? this.editor.J0() : null, null, 68, null);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$0 = SpillingKt.nullOutSpilledVariable(uri);
            ic4Var2 = ic4Var;
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$1 = ic4Var2;
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$2 = SpillingKt.nullOutSpilledVariable(bitmap);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$3 = SpillingKt.nullOutSpilledVariable(bitmap3);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$4 = function2;
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$5 = SpillingKt.nullOutSpilledVariable(function1);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$6 = SpillingKt.nullOutSpilledVariable(uri2);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$7 = SpillingKt.nullOutSpilledVariable(uri3);
            depthPreviewOrchestrator$turnOffVideoDepth$12.Z$0 = z5;
            depthPreviewOrchestrator$turnOffVideoDepth$12.J$0 = jElapsedRealtime;
            depthPreviewOrchestrator$turnOffVideoDepth$12.Z$1 = z5;
            depthPreviewOrchestrator$turnOffVideoDepth$12.label = 1;
            Object objF = f(this, fusedStageApplySpec, null, depthPreviewOrchestrator$turnOffVideoDepth$12, 2, null);
            if (objF != coroutine_suspended) {
                obj = objF;
                z2 = z5;
                j = jElapsedRealtime;
                function22 = function2;
                function12 = function1;
                uri4 = uri2;
                bitmap4 = bitmap;
                uri5 = uri;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            obj = obj2;
            boolean z6 = depthPreviewOrchestrator$turnOffVideoDepth$12.Z$1;
            j = depthPreviewOrchestrator$turnOffVideoDepth$12.J$0;
            boolean z7 = depthPreviewOrchestrator$turnOffVideoDepth$12.Z$0;
            Uri uri11 = (Uri) depthPreviewOrchestrator$turnOffVideoDepth$12.L$7;
            uri4 = (Uri) depthPreviewOrchestrator$turnOffVideoDepth$12.L$6;
            function12 = (Function1) depthPreviewOrchestrator$turnOffVideoDepth$12.L$5;
            Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function24 = (Function2) depthPreviewOrchestrator$turnOffVideoDepth$12.L$4;
            Bitmap bitmap7 = (Bitmap) depthPreviewOrchestrator$turnOffVideoDepth$12.L$3;
            bitmap4 = (Bitmap) depthPreviewOrchestrator$turnOffVideoDepth$12.L$2;
            ic4 ic4Var4 = (ic4) depthPreviewOrchestrator$turnOffVideoDepth$12.L$1;
            uri5 = (Uri) depthPreviewOrchestrator$turnOffVideoDepth$12.L$0;
            ResultKt.throwOnFailure(obj);
            uri3 = uri11;
            z5 = z7;
            z2 = z6;
            function22 = function24;
            bitmap3 = bitmap7;
            ic4Var2 = ic4Var4;
        } else {
            if (i2 == 2) {
                boolean z8 = depthPreviewOrchestrator$turnOffVideoDepth$12.Z$1;
                j = depthPreviewOrchestrator$turnOffVideoDepth$12.J$0;
                boolean z9 = depthPreviewOrchestrator$turnOffVideoDepth$12.Z$0;
                q98Var = (q98) depthPreviewOrchestrator$turnOffVideoDepth$12.L$8;
                Uri uri12 = (Uri) depthPreviewOrchestrator$turnOffVideoDepth$12.L$7;
                Uri uri13 = (Uri) depthPreviewOrchestrator$turnOffVideoDepth$12.L$6;
                Function1<? super Continuation<? super Unit>, ? extends Object> function14 = (Function1) depthPreviewOrchestrator$turnOffVideoDepth$12.L$5;
                Function2<? super ic4, ? super Continuation<? super Unit>, ? extends Object> function25 = (Function2) depthPreviewOrchestrator$turnOffVideoDepth$12.L$4;
                Bitmap bitmap8 = (Bitmap) depthPreviewOrchestrator$turnOffVideoDepth$12.L$3;
                Bitmap bitmap9 = (Bitmap) depthPreviewOrchestrator$turnOffVideoDepth$12.L$2;
                ic4 ic4Var5 = (ic4) depthPreviewOrchestrator$turnOffVideoDepth$12.L$1;
                Uri uri14 = (Uri) depthPreviewOrchestrator$turnOffVideoDepth$12.L$0;
                ResultKt.throwOnFailure(obj2);
                uri6 = uri13;
                ic4Var3 = ic4Var5;
                bitmap5 = bitmap9;
                bitmap6 = bitmap8;
                function23 = function25;
                function13 = function14;
                uri7 = uri14;
                uri8 = uri12;
                z3 = z9;
                z2 = z8;
                xgoVar = this.editor;
                Uri uri15 = uri8;
                depthPreviewOrchestrator$turnOffVideoDepth$12.L$0 = SpillingKt.nullOutSpilledVariable(uri7);
                depthPreviewOrchestrator$turnOffVideoDepth$12.L$1 = ic4Var3;
                depthPreviewOrchestrator$turnOffVideoDepth$12.L$2 = SpillingKt.nullOutSpilledVariable(bitmap5);
                depthPreviewOrchestrator$turnOffVideoDepth$12.L$3 = SpillingKt.nullOutSpilledVariable(bitmap6);
                depthPreviewOrchestrator$turnOffVideoDepth$12.L$4 = function23;
                depthPreviewOrchestrator$turnOffVideoDepth$12.L$5 = SpillingKt.nullOutSpilledVariable(function13);
                depthPreviewOrchestrator$turnOffVideoDepth$12.L$6 = SpillingKt.nullOutSpilledVariable(uri6);
                depthPreviewOrchestrator$turnOffVideoDepth$12.L$7 = SpillingKt.nullOutSpilledVariable(uri15);
                depthPreviewOrchestrator$turnOffVideoDepth$12.L$8 = q98Var;
                depthPreviewOrchestrator$turnOffVideoDepth$12.Z$0 = z3;
                depthPreviewOrchestrator$turnOffVideoDepth$12.J$0 = j;
                depthPreviewOrchestrator$turnOffVideoDepth$12.Z$1 = z2;
                depthPreviewOrchestrator$turnOffVideoDepth$12.label = 3;
                if (xgoVar.F(depthPreviewOrchestrator$turnOffVideoDepth$12) != coroutine_suspended) {
                    j2 = j;
                    z4 = z2;
                    q98Var2 = q98Var;
                    uri9 = uri7;
                    uri10 = uri15;
                    long j3 = j2;
                    depthPreviewOrchestrator$turnOffVideoDepth$12.L$0 = SpillingKt.nullOutSpilledVariable(uri9);
                    depthPreviewOrchestrator$turnOffVideoDepth$12.L$1 = SpillingKt.nullOutSpilledVariable(ic4Var3);
                    depthPreviewOrchestrator$turnOffVideoDepth$12.L$2 = SpillingKt.nullOutSpilledVariable(bitmap5);
                    depthPreviewOrchestrator$turnOffVideoDepth$12.L$3 = SpillingKt.nullOutSpilledVariable(bitmap6);
                    depthPreviewOrchestrator$turnOffVideoDepth$12.L$4 = SpillingKt.nullOutSpilledVariable(function23);
                    depthPreviewOrchestrator$turnOffVideoDepth$12.L$5 = SpillingKt.nullOutSpilledVariable(function13);
                    depthPreviewOrchestrator$turnOffVideoDepth$12.L$6 = SpillingKt.nullOutSpilledVariable(uri6);
                    depthPreviewOrchestrator$turnOffVideoDepth$12.L$7 = SpillingKt.nullOutSpilledVariable(uri10);
                    depthPreviewOrchestrator$turnOffVideoDepth$12.L$8 = q98Var2;
                    depthPreviewOrchestrator$turnOffVideoDepth$12.Z$0 = z3;
                    depthPreviewOrchestrator$turnOffVideoDepth$12.J$0 = j3;
                    depthPreviewOrchestrator$turnOffVideoDepth$12.Z$1 = z4;
                    depthPreviewOrchestrator$turnOffVideoDepth$12.label = 4;
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q98Var2 = (q98) depthPreviewOrchestrator$turnOffVideoDepth$12.L$8;
                ResultKt.throwOnFailure(obj2);
                this.editor.play();
                return q98Var2;
            }
            boolean z10 = depthPreviewOrchestrator$turnOffVideoDepth$12.Z$1;
            long j4 = depthPreviewOrchestrator$turnOffVideoDepth$12.J$0;
            boolean z11 = depthPreviewOrchestrator$turnOffVideoDepth$12.Z$0;
            q98 q98Var3 = (q98) depthPreviewOrchestrator$turnOffVideoDepth$12.L$8;
            uri10 = (Uri) depthPreviewOrchestrator$turnOffVideoDepth$12.L$7;
            uri6 = (Uri) depthPreviewOrchestrator$turnOffVideoDepth$12.L$6;
            function13 = (Function1) depthPreviewOrchestrator$turnOffVideoDepth$12.L$5;
            function23 = (Function2) depthPreviewOrchestrator$turnOffVideoDepth$12.L$4;
            bitmap6 = (Bitmap) depthPreviewOrchestrator$turnOffVideoDepth$12.L$3;
            bitmap5 = (Bitmap) depthPreviewOrchestrator$turnOffVideoDepth$12.L$2;
            ic4Var3 = (ic4) depthPreviewOrchestrator$turnOffVideoDepth$12.L$1;
            uri9 = (Uri) depthPreviewOrchestrator$turnOffVideoDepth$12.L$0;
            ResultKt.throwOnFailure(obj2);
            j2 = j4;
            z4 = z10;
            q98Var2 = q98Var3;
            z3 = z11;
            long j32 = j2;
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$0 = SpillingKt.nullOutSpilledVariable(uri9);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$1 = SpillingKt.nullOutSpilledVariable(ic4Var3);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$2 = SpillingKt.nullOutSpilledVariable(bitmap5);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$3 = SpillingKt.nullOutSpilledVariable(bitmap6);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$4 = SpillingKt.nullOutSpilledVariable(function23);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$5 = SpillingKt.nullOutSpilledVariable(function13);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$6 = SpillingKt.nullOutSpilledVariable(uri6);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$7 = SpillingKt.nullOutSpilledVariable(uri10);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$8 = q98Var2;
            depthPreviewOrchestrator$turnOffVideoDepth$12.Z$0 = z3;
            depthPreviewOrchestrator$turnOffVideoDepth$12.J$0 = j32;
            depthPreviewOrchestrator$turnOffVideoDepth$12.Z$1 = z4;
            depthPreviewOrchestrator$turnOffVideoDepth$12.label = 4;
        }
        q98 q98Var4 = (q98) obj;
        Uri uri16 = uri4;
        Function1<? super Continuation<? super Unit>, ? extends Object> function15 = function12;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
        Uri uri17 = uri5;
        StringBuilder sb = new StringBuilder();
        Bitmap bitmap10 = bitmap3;
        sb.append("WFL.DofTogglePerf T2 fusedApplied elapsed=");
        sb.append(jElapsedRealtime2);
        sb.append("ms");
        tho.d("DepthPreviewOrchestrator", sb.toString());
        if (!(q98Var4 instanceof q98.Success)) {
            return q98Var4;
        }
        xgo xgoVar2 = this.editor;
        depthPreviewOrchestrator$turnOffVideoDepth$12.L$0 = SpillingKt.nullOutSpilledVariable(uri17);
        depthPreviewOrchestrator$turnOffVideoDepth$12.L$1 = ic4Var2;
        depthPreviewOrchestrator$turnOffVideoDepth$12.L$2 = SpillingKt.nullOutSpilledVariable(bitmap4);
        depthPreviewOrchestrator$turnOffVideoDepth$12.L$3 = SpillingKt.nullOutSpilledVariable(bitmap10);
        depthPreviewOrchestrator$turnOffVideoDepth$12.L$4 = function22;
        depthPreviewOrchestrator$turnOffVideoDepth$12.L$5 = SpillingKt.nullOutSpilledVariable(function15);
        depthPreviewOrchestrator$turnOffVideoDepth$12.L$6 = SpillingKt.nullOutSpilledVariable(uri16);
        depthPreviewOrchestrator$turnOffVideoDepth$12.L$7 = SpillingKt.nullOutSpilledVariable(uri3);
        depthPreviewOrchestrator$turnOffVideoDepth$12.L$8 = q98Var4;
        depthPreviewOrchestrator$turnOffVideoDepth$12.Z$0 = z5;
        depthPreviewOrchestrator$turnOffVideoDepth$12.J$0 = j;
        depthPreviewOrchestrator$turnOffVideoDepth$12.Z$1 = z2;
        depthPreviewOrchestrator$turnOffVideoDepth$12.label = 2;
        if (xgoVar2.e0(depthPreviewOrchestrator$turnOffVideoDepth$12) != coroutine_suspended) {
            function13 = function15;
            uri6 = uri16;
            uri7 = uri17;
            z3 = z5;
            ic4Var3 = ic4Var2;
            q98Var = q98Var4;
            uri8 = uri3;
            function23 = function22;
            bitmap5 = bitmap4;
            bitmap6 = bitmap10;
            xgoVar = this.editor;
            Uri uri152 = uri8;
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$0 = SpillingKt.nullOutSpilledVariable(uri7);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$1 = ic4Var3;
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$2 = SpillingKt.nullOutSpilledVariable(bitmap5);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$3 = SpillingKt.nullOutSpilledVariable(bitmap6);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$4 = function23;
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$5 = SpillingKt.nullOutSpilledVariable(function13);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$6 = SpillingKt.nullOutSpilledVariable(uri6);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$7 = SpillingKt.nullOutSpilledVariable(uri152);
            depthPreviewOrchestrator$turnOffVideoDepth$12.L$8 = q98Var;
            depthPreviewOrchestrator$turnOffVideoDepth$12.Z$0 = z3;
            depthPreviewOrchestrator$turnOffVideoDepth$12.J$0 = j;
            depthPreviewOrchestrator$turnOffVideoDepth$12.Z$1 = z2;
            depthPreviewOrchestrator$turnOffVideoDepth$12.label = 3;
            if (xgoVar.F(depthPreviewOrchestrator$turnOffVideoDepth$12) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Nullable
    public final Object y(@NotNull Uri uri, @NotNull Continuation<? super Unit> continuation) {
        Uri uriW = this.editor.w();
        if (uriW == null) {
            return Unit.INSTANCE;
        }
        this.editor.v();
        boolean zU = this.editor.u();
        Object objF = f(this, new FusedStageApplySpec(uriW, uri, false, Boxing.boxBoolean(true), Boxing.boxBoolean(zU), zU ? this.editor.J0() : null, null, 68, null), null, continuation, 2, null);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }

    public final void z(@Nullable Bitmap background, @Nullable Bitmap foreground) {
        zgo.d0(this.editor, background, foreground, 0.0f, 0.0f, 12, null);
    }

    public /* synthetic */ DepthPreviewOrchestrator(xgo xgoVar, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xgoVar, (i & 2) != 0 ? BasicTooltipDefaults.TooltipDuration : j);
    }
}

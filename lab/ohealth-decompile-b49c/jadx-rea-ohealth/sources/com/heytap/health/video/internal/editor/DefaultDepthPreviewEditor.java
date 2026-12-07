package com.heytap.health.video.internal.editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.depth.DepthCompositePlayerView;
import com.heytap.health.video.model.VideoEditorMode;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.VideoEditorConfig;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.lxe;
import com.oplus.aiunit.vision.nwe;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.rio;
import com.oplus.aiunit.vision.tm5;
import com.oplus.aiunit.vision.xgo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010 \u001a\u00020\u00062\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001d2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\rJ \u0010*\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"H\u0096@¢\u0006\u0004\b*\u0010+J\u0018\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0096@¢\u0006\u0004\b/\u00100J5\u00108\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u0001012\b\u00103\u001a\u0004\u0018\u0001012\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010\rJ\u0018\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;H\u0096@¢\u0006\u0004\b=\u0010>J\u001f\u0010A\u001a\u00020\u00062\u0006\u0010?\u001a\u0002062\u0006\u0010@\u001a\u000206H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00062\u0006\u0010C\u001a\u000206H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020;H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010\bJ\u0017\u0010J\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\nH\u0016¢\u0006\u0004\bJ\u0010\rJ\u0010\u0010L\u001a\u00020KH\u0096@¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u0010\bJ\u000f\u0010O\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010PJ\u000f\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010PJ\u000f\u0010S\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010PJ\u000f\u0010T\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010PJ\u008a\u0001\u0010a\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010U\u001a\u00020\n2\u0006\u0010V\u001a\u00020\n2\b\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010Y\u001a\u00020\n2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d2\u001c\u0010^\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\\\u0012\u0006\u0012\u0004\u0018\u00010]0[2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\n0\u001d2\b\u0010`\u001a\u0004\u0018\u000101H\u0096@¢\u0006\u0004\ba\u0010bJ!\u0010e\u001a\u00020\u00062\b\u0010c\u001a\u0004\u0018\u0001012\u0006\u0010d\u001a\u000206H\u0016¢\u0006\u0004\be\u0010fJ \u0010j\u001a\u00020\n2\u0006\u0010g\u001a\u00020\n2\u0006\u0010i\u001a\u00020hH\u0096@¢\u0006\u0004\bj\u0010kJ \u0010m\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\n2\u0006\u0010l\u001a\u00020;H\u0096@¢\u0006\u0004\bm\u0010nJ\u0010\u0010o\u001a\u00020\u0006H\u0096@¢\u0006\u0004\bo\u0010MJ\u0010\u0010p\u001a\u00020\u0006H\u0096@¢\u0006\u0004\bp\u0010MJ\u000f\u0010q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bq\u0010\bJ\u0016\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00060rH\u0096@¢\u0006\u0004\bs\u0010MJ\u000f\u0010t\u001a\u00020\u0006H\u0016¢\u0006\u0004\bt\u0010\bJ\u000f\u0010u\u001a\u00020\nH\u0016¢\u0006\u0004\bu\u0010PJ\u0017\u0010w\u001a\u00020\u00062\u0006\u0010v\u001a\u00020\nH\u0016¢\u0006\u0004\bw\u0010\rJ\u000f\u0010x\u001a\u00020\u0006H\u0016¢\u0006\u0004\bx\u0010\bJ\u0010\u0010y\u001a\u00020\u0006H\u0096@¢\u0006\u0004\by\u0010MJ\u000f\u0010z\u001a\u00020\u0006H\u0016¢\u0006\u0004\bz\u0010\bJ\u0010\u0010{\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b{\u0010MJ\u000f\u0010|\u001a\u00020\u0006H\u0016¢\u0006\u0004\b|\u0010\bJ\u000f\u0010}\u001a\u00020\nH\u0016¢\u0006\u0004\b}\u0010PJ\u000f\u0010~\u001a\u00020\nH\u0016¢\u0006\u0004\b~\u0010PJ\u000f\u0010\u007f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u007f\u0010\bR\u0017\u0010\u0082\u0001\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0017\u0010\u0085\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0084\u0001R\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010\u0086\u0001R\u0017\u0010\u008a\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0089\u0001¨\u0006\u008b\u0001"}, d2 = {"Lcom/heytap/health/video/internal/editor/DefaultDepthPreviewEditor;", "Lcom/oplus/aiunit/vision/tm5;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", CmcdData.STREAMING_FORMAT_HLS, "()V", "g", "", "enabled", "d", "(Z)V", "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "b", "()Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "c", "Lcom/oplus/aiunit/vision/nwe;", "listener", ExifInterface.LONGITUDE_EAST, "(Lcom/oplus/aiunit/vision/nwe;)V", "Lcom/oplus/aiunit/vision/xgo;", "B", "()Lcom/oplus/aiunit/vision/xgo;", "Landroid/view/ViewGroup;", "parent", ExifInterface.LONGITUDE_WEST, "(Landroid/view/ViewGroup;)V", "Lkotlin/Function0;", "onReady", "onDestroyed", "k", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "widthPx", "heightPx", "j", "(II)V", "r", "contentWidthPx", "contentHeightPx", TtmlNode.TAG_P, "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/r98;", "spec", "Lcom/oplus/aiunit/vision/q98;", "e", "(Lcom/oplus/aiunit/vision/r98;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", DownloadService.KEY_FOREGROUND, "background", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "", "maskOutsideVideoAlpha", "N", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;F)V", "R", "Lcom/oplus/aiunit/vision/ic4;", "region", "I", "(Lcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dxNormalized", "dyNormalized", "D", "(FF)V", "factor", "Q", "(F)V", "x", "()Lcom/oplus/aiunit/vision/ic4;", "v", "releaseGpu", "U", "Lcom/oplus/aiunit/vision/lxe;", CmcdData.STREAM_TYPE_LIVE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "play", "f", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "C", ExifInterface.GPS_DIRECTION_TRUE, "dofOnly", "cutoutEnabled", "", "cutoutColorHex", "depthEnabled", "applySlotMasks", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onRestoreWindow", "isCancelled", "backgroundPlate", "P", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bitmap", "alpha", "y", "(Landroid/graphics/Bitmap;F)V", "isVideoSlot", "", "timeoutMs", "S", "(ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", TypedValues.AttributesType.S_TARGET, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(ZLcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "L", "w", "Lkotlin/Result;", "o", "z", "t", "deferStaticOverlays", CmcdData.STREAMING_FORMAT_SS, "M", "G", "q", "H", "J", UserInfo.SEX_OTHER, "u", "release", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/xgo;", "editor", "Lcom/heytap/health/video/internal/editor/DepthPreviewOrchestrator;", "Lcom/heytap/health/video/internal/editor/DepthPreviewOrchestrator;", "orchestrator", "Lcom/oplus/aiunit/vision/nwe;", "previewApplyListener", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultDepthPreviewEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultDepthPreviewEditor.kt\ncom/heytap/health/video/internal/editor/DefaultDepthPreviewEditor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
/* loaded from: classes10.dex */
public final class DefaultDepthPreviewEditor implements tm5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final xgo editor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DepthPreviewOrchestrator orchestrator;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public nwe previewApplyListener;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    public DefaultDepthPreviewEditor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        xgo xgoVarB = rio.a.b(context, new VideoEditorConfig(VideoEditorMode.DEPTH_SPLIT));
        this.editor = xgoVarB;
        this.orchestrator = new DepthPreviewOrchestrator(xgoVarB, 0L, 2, null);
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate());
    }

    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    public Object A(boolean z, @NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation) {
        Object objR = this.orchestrator.r(z, ic4Var, continuation);
        return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tm5
    @NotNull
    /* renamed from: B, reason: from getter */
    public xgo getEditor() {
        return this.editor;
    }

    @Override // com.oplus.aiunit.vision.tm5
    public boolean C() {
        return this.editor.H0();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void D(float dxNormalized, float dyNormalized) {
        this.editor.n(dxNormalized, dyNormalized);
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void E(@Nullable nwe listener) {
        this.previewApplyListener = listener;
    }

    @Override // com.oplus.aiunit.vision.tm5
    public boolean F() {
        return this.editor.N();
    }

    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    public Object G(@NotNull Continuation<? super Unit> continuation) {
        Object objN2 = b().N2(continuation);
        return objN2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN2 : Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    public Object H(@NotNull Continuation<? super Unit> continuation) {
        Object objZ1 = b().z1(continuation);
        return objZ1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZ1 : Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    public Object I(@NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation) {
        this.orchestrator.c(ic4Var);
        Object objF = this.editor.F(continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void J() {
        DepthCompositePlayerView depthCompositePlayerViewC = c();
        if (depthCompositePlayerViewC != null) {
            depthCompositePlayerViewC.S0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r6.F(r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object K(@NotNull Continuation<? super Unit> continuation) {
        DefaultDepthPreviewEditor$syncOverlayComposite$1 defaultDepthPreviewEditor$syncOverlayComposite$1;
        if (continuation instanceof DefaultDepthPreviewEditor$syncOverlayComposite$1) {
            defaultDepthPreviewEditor$syncOverlayComposite$1 = (DefaultDepthPreviewEditor$syncOverlayComposite$1) continuation;
            int i = defaultDepthPreviewEditor$syncOverlayComposite$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultDepthPreviewEditor$syncOverlayComposite$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultDepthPreviewEditor$syncOverlayComposite$1 = new DefaultDepthPreviewEditor$syncOverlayComposite$1(this, continuation);
            }
        }
        Object obj = defaultDepthPreviewEditor$syncOverlayComposite$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultDepthPreviewEditor$syncOverlayComposite$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DepthCompositePlayerView depthCompositePlayerViewC = c();
            if (depthCompositePlayerViewC != null && depthCompositePlayerViewC.C2()) {
                this.editor.m0();
                return Unit.INSTANCE;
            }
            xgo xgoVar = this.editor;
            defaultDepthPreviewEditor$syncOverlayComposite$1.label = 1;
            if (xgoVar.F(defaultDepthPreviewEditor$syncOverlayComposite$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            g();
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.editor.m0();
        xgo xgoVar2 = this.editor;
        defaultDepthPreviewEditor$syncOverlayComposite$1.label = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object L(@NotNull Continuation<? super Unit> continuation) {
        DefaultDepthPreviewEditor$syncSwappedVideoSlot$1 defaultDepthPreviewEditor$syncSwappedVideoSlot$1;
        if (continuation instanceof DefaultDepthPreviewEditor$syncSwappedVideoSlot$1) {
            defaultDepthPreviewEditor$syncSwappedVideoSlot$1 = (DefaultDepthPreviewEditor$syncSwappedVideoSlot$1) continuation;
            int i = defaultDepthPreviewEditor$syncSwappedVideoSlot$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultDepthPreviewEditor$syncSwappedVideoSlot$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultDepthPreviewEditor$syncSwappedVideoSlot$1 = new DefaultDepthPreviewEditor$syncSwappedVideoSlot$1(this, continuation);
            }
        }
        Object obj = defaultDepthPreviewEditor$syncSwappedVideoSlot$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultDepthPreviewEditor$syncSwappedVideoSlot$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DepthCompositePlayerView depthCompositePlayerViewC = c();
            if (depthCompositePlayerViewC != null && depthCompositePlayerViewC.C2()) {
                this.editor.T();
                return Unit.INSTANCE;
            }
            this.editor.T();
            xgo xgoVar = this.editor;
            defaultDepthPreviewEditor$syncSwappedVideoSlot$1.label = 1;
            if (xgoVar.F(defaultDepthPreviewEditor$syncSwappedVideoSlot$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        g();
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void M() {
        b().m3();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void N(@Nullable Bitmap foreground, @Nullable Bitmap background, @Nullable RingPreviewParams ringPreviewParams, float maskOutsideVideoAlpha) {
        this.orchestrator.u(foreground, background, ringPreviewParams, maskOutsideVideoAlpha);
    }

    @Override // com.oplus.aiunit.vision.tm5
    public boolean O() {
        DepthCompositePlayerView depthCompositePlayerViewC = c();
        return depthCompositePlayerViewC != null && depthCompositePlayerViewC.q2();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object P(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, boolean z, boolean z2, @Nullable String str, boolean z3, @NotNull Function0<Unit> function0, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Function0<Boolean> function02, @Nullable Bitmap bitmap3, @NotNull Continuation<? super Unit> continuation) {
        DefaultDepthPreviewEditor$applyStaticPreviewState$1 defaultDepthPreviewEditor$applyStaticPreviewState$1;
        Function0<Boolean> function03;
        if (continuation instanceof DefaultDepthPreviewEditor$applyStaticPreviewState$1) {
            defaultDepthPreviewEditor$applyStaticPreviewState$1 = (DefaultDepthPreviewEditor$applyStaticPreviewState$1) continuation;
            int i = defaultDepthPreviewEditor$applyStaticPreviewState$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultDepthPreviewEditor$applyStaticPreviewState$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultDepthPreviewEditor$applyStaticPreviewState$1 = new DefaultDepthPreviewEditor$applyStaticPreviewState$1(this, continuation);
            }
        }
        DefaultDepthPreviewEditor$applyStaticPreviewState$1 defaultDepthPreviewEditor$applyStaticPreviewState$12 = defaultDepthPreviewEditor$applyStaticPreviewState$1;
        Object obj = defaultDepthPreviewEditor$applyStaticPreviewState$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultDepthPreviewEditor$applyStaticPreviewState$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DepthPreviewOrchestrator depthPreviewOrchestrator = this.orchestrator;
            defaultDepthPreviewEditor$applyStaticPreviewState$12.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
            defaultDepthPreviewEditor$applyStaticPreviewState$12.L$1 = SpillingKt.nullOutSpilledVariable(bitmap2);
            defaultDepthPreviewEditor$applyStaticPreviewState$12.L$2 = SpillingKt.nullOutSpilledVariable(str);
            defaultDepthPreviewEditor$applyStaticPreviewState$12.L$3 = SpillingKt.nullOutSpilledVariable(function0);
            defaultDepthPreviewEditor$applyStaticPreviewState$12.L$4 = SpillingKt.nullOutSpilledVariable(function1);
            defaultDepthPreviewEditor$applyStaticPreviewState$12.L$5 = function02;
            defaultDepthPreviewEditor$applyStaticPreviewState$12.L$6 = SpillingKt.nullOutSpilledVariable(bitmap3);
            defaultDepthPreviewEditor$applyStaticPreviewState$12.Z$0 = z;
            defaultDepthPreviewEditor$applyStaticPreviewState$12.Z$1 = z2;
            defaultDepthPreviewEditor$applyStaticPreviewState$12.Z$2 = z3;
            defaultDepthPreviewEditor$applyStaticPreviewState$12.label = 1;
            if (depthPreviewOrchestrator.h(bitmap, bitmap2, z, z2, str, z3, function0, function1, function02, bitmap3, defaultDepthPreviewEditor$applyStaticPreviewState$12) == coroutine_suspended) {
                return coroutine_suspended;
            }
            function03 = function02;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function03 = (Function0) defaultDepthPreviewEditor$applyStaticPreviewState$12.L$5;
            ResultKt.throwOnFailure(obj);
        }
        Unit unit = Unit.INSTANCE;
        if (!function03.invoke().booleanValue()) {
            h();
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void Q(float factor) {
        this.editor.o(factor);
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void R(boolean enabled) {
        this.editor.l(enabled);
    }

    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    public Object S(boolean z, long j, @NotNull Continuation<? super Boolean> continuation) {
        return this.orchestrator.k(z, j, continuation);
    }

    @Override // com.oplus.aiunit.vision.tm5
    public boolean T() {
        return this.editor.A0() != null;
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void U(boolean releaseGpu) {
        DepthCompositePlayerView depthCompositePlayerViewC = c();
        if (depthCompositePlayerViewC != null && depthCompositePlayerViewC.C2()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                b().T0();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.editor.b();
        if (releaseGpu) {
            this.editor.O();
        }
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void W(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.editor.E(parent);
        this.editor.X();
    }

    public final DepthCompositePlayerView b() {
        DepthCompositePlayerView depthCompositePlayerViewC = c();
        if (depthCompositePlayerViewC != null) {
            return depthCompositePlayerViewC;
        }
        throw new IllegalStateException("DepthCompositePlayerView unavailable");
    }

    public final DepthCompositePlayerView c() {
        xgo xgoVar = this.editor;
        DefaultVideoEditor defaultVideoEditor = xgoVar instanceof DefaultVideoEditor ? (DefaultVideoEditor) xgoVar : null;
        if (defaultVideoEditor != null) {
            return defaultVideoEditor.getDepthPlayer();
        }
        return null;
    }

    public final void d(boolean enabled) {
        nwe nweVar = this.previewApplyListener;
        if (nweVar != null) {
            nweVar.a(enabled);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(@NotNull FusedStageApplySpec fusedStageApplySpec, @NotNull Continuation<? super q98> continuation) {
        DefaultDepthPreviewEditor$applyFusedStage$1 defaultDepthPreviewEditor$applyFusedStage$1;
        if (continuation instanceof DefaultDepthPreviewEditor$applyFusedStage$1) {
            defaultDepthPreviewEditor$applyFusedStage$1 = (DefaultDepthPreviewEditor$applyFusedStage$1) continuation;
            int i = defaultDepthPreviewEditor$applyFusedStage$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultDepthPreviewEditor$applyFusedStage$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultDepthPreviewEditor$applyFusedStage$1 = new DefaultDepthPreviewEditor$applyFusedStage$1(this, continuation);
            }
        }
        Object objE = defaultDepthPreviewEditor$applyFusedStage$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultDepthPreviewEditor$applyFusedStage$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            DepthCompositePlayerView depthCompositePlayerViewC = c();
            if (depthCompositePlayerViewC != null && depthCompositePlayerViewC.C2()) {
                throw new IllegalStateException("applyFusedStage forbidden during presentationMutation");
            }
            xgo xgoVar = this.editor;
            defaultDepthPreviewEditor$applyFusedStage$1.L$0 = fusedStageApplySpec;
            defaultDepthPreviewEditor$applyFusedStage$1.label = 1;
            objE = xgoVar.e(fusedStageApplySpec, defaultDepthPreviewEditor$applyFusedStage$1);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fusedStageApplySpec = (FusedStageApplySpec) defaultDepthPreviewEditor$applyFusedStage$1.L$0;
            ResultKt.throwOnFailure(objE);
        }
        q98 q98Var = (q98) objE;
        if (q98Var instanceof q98.Success) {
            h();
            if (fusedStageApplySpec.getDepthEffectEnabled() != null) {
                d(((q98.Success) q98Var).getDepthEffectEnabled());
            }
        }
        return objE;
    }

    @Override // com.oplus.aiunit.vision.tm5
    public boolean f() {
        return this.orchestrator.p();
    }

    public final void g() {
        nwe nweVar = this.previewApplyListener;
        if (nweVar != null) {
            nweVar.c();
        }
    }

    public final void h() {
        nwe nweVar = this.previewApplyListener;
        if (nweVar != null) {
            nweVar.b();
        }
    }

    @Override // com.oplus.aiunit.vision.tm5
    public boolean i() {
        return this.editor.i();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void j(int widthPx, int heightPx) {
        if (widthPx <= 0 || heightPx <= 0) {
            return;
        }
        this.editor.j(widthPx, heightPx);
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void k(@Nullable Function0<Unit> onReady, @Nullable Function0<Unit> onDestroyed) {
        this.editor.k(onReady, onDestroyed);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l(@NotNull Continuation<? super lxe> continuation) {
        DefaultDepthPreviewEditor$onPreviewResume$1 defaultDepthPreviewEditor$onPreviewResume$1;
        if (continuation instanceof DefaultDepthPreviewEditor$onPreviewResume$1) {
            defaultDepthPreviewEditor$onPreviewResume$1 = (DefaultDepthPreviewEditor$onPreviewResume$1) continuation;
            int i = defaultDepthPreviewEditor$onPreviewResume$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultDepthPreviewEditor$onPreviewResume$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultDepthPreviewEditor$onPreviewResume$1 = new DefaultDepthPreviewEditor$onPreviewResume$1(this, continuation);
            }
        }
        Object objJ = defaultDepthPreviewEditor$onPreviewResume$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultDepthPreviewEditor$onPreviewResume$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objJ);
            DepthPreviewOrchestrator depthPreviewOrchestrator = this.orchestrator;
            defaultDepthPreviewEditor$onPreviewResume$1.label = 1;
            objJ = depthPreviewOrchestrator.j(defaultDepthPreviewEditor$onPreviewResume$1);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        return ((Boolean) objJ).booleanValue() ? lxe.b.a : lxe.a.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(@NotNull Continuation<? super Result<Unit>> continuation) {
        DefaultDepthPreviewEditor$commitPresentationMutation$1 defaultDepthPreviewEditor$commitPresentationMutation$1;
        Object objW1;
        if (continuation instanceof DefaultDepthPreviewEditor$commitPresentationMutation$1) {
            defaultDepthPreviewEditor$commitPresentationMutation$1 = (DefaultDepthPreviewEditor$commitPresentationMutation$1) continuation;
            int i = defaultDepthPreviewEditor$commitPresentationMutation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultDepthPreviewEditor$commitPresentationMutation$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultDepthPreviewEditor$commitPresentationMutation$1 = new DefaultDepthPreviewEditor$commitPresentationMutation$1(this, continuation);
            }
        }
        Object obj = defaultDepthPreviewEditor$commitPresentationMutation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultDepthPreviewEditor$commitPresentationMutation$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DepthCompositePlayerView depthCompositePlayerViewB = b();
            defaultDepthPreviewEditor$commitPresentationMutation$1.label = 1;
            objW1 = depthCompositePlayerViewB.W1(defaultDepthPreviewEditor$commitPresentationMutation$1);
            if (objW1 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objW1 = ((Result) obj).getValue();
        }
        if (Result.m4896isSuccessimpl(objW1)) {
            g();
        }
        return objW1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.tm5
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(int i, int i2, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        DefaultDepthPreviewEditor$prepareEmptyStage$1 defaultDepthPreviewEditor$prepareEmptyStage$1;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (continuation instanceof DefaultDepthPreviewEditor$prepareEmptyStage$1) {
            defaultDepthPreviewEditor$prepareEmptyStage$1 = (DefaultDepthPreviewEditor$prepareEmptyStage$1) continuation;
            int i3 = defaultDepthPreviewEditor$prepareEmptyStage$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultDepthPreviewEditor$prepareEmptyStage$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultDepthPreviewEditor$prepareEmptyStage$1 = new DefaultDepthPreviewEditor$prepareEmptyStage$1(this, continuation);
            }
        }
        Object obj = defaultDepthPreviewEditor$prepareEmptyStage$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = defaultDepthPreviewEditor$prepareEmptyStage$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, config);
            bitmapCreateBitmap.eraseColor(0);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "apply(...)");
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, config);
            bitmapCreateBitmap2.eraseColor(0);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "apply(...)");
            try {
                this.orchestrator.q(bitmapCreateBitmap, bitmapCreateBitmap2);
                xgo xgoVar = this.editor;
                defaultDepthPreviewEditor$prepareEmptyStage$1.L$0 = bitmapCreateBitmap;
                defaultDepthPreviewEditor$prepareEmptyStage$1.L$1 = bitmapCreateBitmap2;
                defaultDepthPreviewEditor$prepareEmptyStage$1.I$0 = i;
                defaultDepthPreviewEditor$prepareEmptyStage$1.I$1 = i2;
                defaultDepthPreviewEditor$prepareEmptyStage$1.I$2 = iCoerceAtLeast;
                defaultDepthPreviewEditor$prepareEmptyStage$1.I$3 = iCoerceAtLeast2;
                defaultDepthPreviewEditor$prepareEmptyStage$1.label = 1;
                if (xgoVar.F(defaultDepthPreviewEditor$prepareEmptyStage$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bitmap = bitmapCreateBitmap2;
                bitmap2 = bitmapCreateBitmap;
            } catch (Throwable th) {
                th = th;
                bitmap = bitmapCreateBitmap2;
                bitmap2 = bitmapCreateBitmap;
                bitmap2.recycle();
                bitmap.recycle();
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = (Bitmap) defaultDepthPreviewEditor$prepareEmptyStage$1.L$1;
            bitmap2 = (Bitmap) defaultDepthPreviewEditor$prepareEmptyStage$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                bitmap2.recycle();
                bitmap.recycle();
                throw th;
            }
        }
        h();
        bitmap2.recycle();
        bitmap.recycle();
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void play() {
        this.editor.play();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void q() {
        b().U1();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void r(boolean enabled) {
        this.editor.r(enabled);
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void release() {
        DepthCompositePlayerView depthCompositePlayerViewC = c();
        if (depthCompositePlayerViewC != null && depthCompositePlayerViewC.q2()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                b().S0();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
        DepthCompositePlayerView depthCompositePlayerViewC2 = c();
        if (depthCompositePlayerViewC2 != null && depthCompositePlayerViewC2.C2()) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                b().T0();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
        }
        this.editor.release();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void s(boolean deferStaticOverlays) {
        b().H1(deferStaticOverlays);
    }

    @Override // com.oplus.aiunit.vision.tm5
    public boolean t() {
        DepthCompositePlayerView depthCompositePlayerViewC = c();
        return depthCompositePlayerViewC != null && depthCompositePlayerViewC.C2();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public boolean u() {
        DepthCompositePlayerView depthCompositePlayerViewC = c();
        return depthCompositePlayerViewC != null && depthCompositePlayerViewC.m2();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void v() {
        this.editor.b();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void w() {
        b().K1();
    }

    @Override // com.oplus.aiunit.vision.tm5
    @NotNull
    public ic4 x() {
        return this.orchestrator.n();
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void y(@Nullable Bitmap bitmap, float alpha) {
        this.orchestrator.t(bitmap, alpha);
    }

    @Override // com.oplus.aiunit.vision.tm5
    public void z() {
        b().T0();
    }
}

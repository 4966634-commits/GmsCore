package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\r\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH¦@¢\u0006\u0004\b\u001f\u0010 J9\u0010(\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b*\u0010\u0017J\u0018\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+H¦@¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\u00072\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020&H&¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020&H&¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020+H&¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H&¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0014H&¢\u0006\u0004\b;\u0010\u0017J\u000f\u0010<\u001a\u00020\u0007H&¢\u0006\u0004\b<\u00109J\u000f\u0010=\u001a\u00020\u0014H&¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0014H&¢\u0006\u0004\b?\u0010>J\u000f\u0010@\u001a\u00020\u0014H&¢\u0006\u0004\b@\u0010>J\u000f\u0010A\u001a\u00020\u0014H&¢\u0006\u0004\bA\u0010>J\u000f\u0010B\u001a\u00020\u0014H&¢\u0006\u0004\bB\u0010>J\u000f\u0010C\u001a\u00020\u0007H&¢\u0006\u0004\bC\u00109J\u008e\u0001\u0010O\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\u00142\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u001c\u0010L\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070K\u0012\u0006\u0012\u0004\u0018\u00010\u00010J2\u000e\b\u0002\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010!H¦@¢\u0006\u0004\bO\u0010PJ#\u0010S\u001a\u00020\u00072\b\u0010Q\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010R\u001a\u00020&H&¢\u0006\u0004\bS\u0010TJ\"\u0010X\u001a\u00020\u00142\u0006\u0010U\u001a\u00020\u00142\b\b\u0002\u0010W\u001a\u00020VH¦@¢\u0006\u0004\bX\u0010YJ \u0010[\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020+H¦@¢\u0006\u0004\b[\u0010\\J\u0010\u0010]\u001a\u00020\u0007H¦@¢\u0006\u0004\b]\u0010^J\u0010\u0010_\u001a\u00020\u0007H¦@¢\u0006\u0004\b_\u0010^J\u000f\u0010`\u001a\u00020\u0007H&¢\u0006\u0004\b`\u00109J\u0016\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00070aH¦@¢\u0006\u0004\bb\u0010^J\u000f\u0010c\u001a\u00020\u0007H&¢\u0006\u0004\bc\u00109J\u000f\u0010d\u001a\u00020\u0014H&¢\u0006\u0004\bd\u0010>J\u0019\u0010f\u001a\u00020\u00072\b\b\u0002\u0010e\u001a\u00020\u0014H&¢\u0006\u0004\bf\u0010\u0017J\u000f\u0010g\u001a\u00020\u0007H&¢\u0006\u0004\bg\u00109J\u0010\u0010h\u001a\u00020\u0007H¦@¢\u0006\u0004\bh\u0010^J\u000f\u0010i\u001a\u00020\u0007H&¢\u0006\u0004\bi\u00109J\u0010\u0010j\u001a\u00020\u0007H¦@¢\u0006\u0004\bj\u0010^J\u000f\u0010k\u001a\u00020\u0007H&¢\u0006\u0004\bk\u00109J\u000f\u0010l\u001a\u00020\u0014H&¢\u0006\u0004\bl\u0010>J\u000f\u0010m\u001a\u00020\u0014H&¢\u0006\u0004\bm\u0010>J\u0019\u0010p\u001a\u00020\u00072\b\u0010o\u001a\u0004\u0018\u00010nH&¢\u0006\u0004\bp\u0010q¨\u0006rÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/tm5;", "", "Lcom/oplus/aiunit/vision/xgo;", "B", "()Lcom/oplus/aiunit/vision/xgo;", "Landroid/view/ViewGroup;", "parent", "", ExifInterface.LONGITUDE_WEST, "(Landroid/view/ViewGroup;)V", "Lkotlin/Function0;", "onReady", "onDestroyed", "k", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "widthPx", "heightPx", "j", "(II)V", "", "enabled", "r", "(Z)V", "contentWidthPx", "contentHeightPx", TtmlNode.TAG_P, "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/r98;", "spec", "Lcom/oplus/aiunit/vision/q98;", "e", "(Lcom/oplus/aiunit/vision/r98;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", DownloadService.KEY_FOREGROUND, "background", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "", "maskOutsideVideoAlpha", "N", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;F)V", "R", "Lcom/oplus/aiunit/vision/ic4;", "region", "I", "(Lcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dxNormalized", "dyNormalized", "D", "(FF)V", "factor", "Q", "(F)V", "x", "()Lcom/oplus/aiunit/vision/ic4;", "v", "()V", "releaseGpu", "U", "play", "f", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "C", ExifInterface.GPS_DIRECTION_TRUE, "release", "dofOnly", "cutoutEnabled", "", "cutoutColorHex", "depthEnabled", "applySlotMasks", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "onRestoreWindow", "isCancelled", "backgroundPlate", "P", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bitmap", "alpha", "y", "(Landroid/graphics/Bitmap;F)V", "isVideoSlot", "", "timeoutMs", "S", "(ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", TypedValues.AttributesType.S_TARGET, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(ZLcom/oplus/aiunit/vision/ic4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "w", "Lkotlin/Result;", "o", "z", "t", "deferStaticOverlays", CmcdData.STREAMING_FORMAT_SS, "M", "G", "q", "H", "J", UserInfo.SEX_OTHER, "u", "Lcom/oplus/aiunit/vision/nwe;", "listener", ExifInterface.LONGITUDE_EAST, "(Lcom/oplus/aiunit/vision/nwe;)V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface tm5 {
    static /* synthetic */ void V(tm5 tm5Var, Bitmap bitmap, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBackgroundPlate");
        }
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        tm5Var.y(bitmap, f);
    }

    @Nullable
    Object A(boolean z, @NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    xgo B();

    boolean C();

    void D(float dxNormalized, float dyNormalized);

    void E(@Nullable nwe listener);

    boolean F();

    @Nullable
    Object G(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object H(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object I(@NotNull ic4 ic4Var, @NotNull Continuation<? super Unit> continuation);

    void J();

    @Nullable
    Object K(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object L(@NotNull Continuation<? super Unit> continuation);

    void M();

    void N(@Nullable Bitmap foreground, @Nullable Bitmap background, @Nullable RingPreviewParams ringPreviewParams, float maskOutsideVideoAlpha);

    boolean O();

    @Nullable
    Object P(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, boolean z, boolean z2, @Nullable String str, boolean z3, @NotNull Function0<Unit> function0, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Function0<Boolean> function02, @Nullable Bitmap bitmap3, @NotNull Continuation<? super Unit> continuation);

    void Q(float factor);

    void R(boolean enabled);

    @Nullable
    Object S(boolean z, long j, @NotNull Continuation<? super Boolean> continuation);

    boolean T();

    void U(boolean releaseGpu);

    void W(@NotNull ViewGroup parent);

    @Nullable
    Object e(@NotNull FusedStageApplySpec fusedStageApplySpec, @NotNull Continuation<? super q98> continuation);

    boolean f();

    boolean i();

    void j(int widthPx, int heightPx);

    void k(@Nullable Function0<Unit> onReady, @Nullable Function0<Unit> onDestroyed);

    @Nullable
    Object o(@NotNull Continuation<? super Result<Unit>> continuation);

    @Nullable
    Object p(int i, int i2, @NotNull Continuation<? super Unit> continuation);

    void play();

    void q();

    void r(boolean enabled);

    void release();

    void s(boolean deferStaticOverlays);

    boolean t();

    boolean u();

    void v();

    void w();

    @NotNull
    ic4 x();

    void y(@Nullable Bitmap bitmap, float alpha);

    void z();
}

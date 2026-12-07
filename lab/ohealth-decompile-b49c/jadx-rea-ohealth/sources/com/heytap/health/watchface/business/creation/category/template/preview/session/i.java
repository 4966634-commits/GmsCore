package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.business.view.a;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J6\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH&¢\u0006\u0004\b\u001d\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u0007H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H&¢\u0006\u0004\b$\u0010#J!\u0010'\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020!H&¢\u0006\u0004\b)\u0010#J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020!H&¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b-\u0010\u0019R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/i;", "", "Lcom/heytap/health/watch/watchface/business/view/a$a;", "b", "()Lcom/heytap/health/watch/watchface/business/view/a$a;", "metrics", "Lkotlin/Function0;", "", "isStillCurrent", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "shouldPlay", "C", "(Lcom/heytap/health/watch/watchface/business/view/a$a;Lkotlin/jvm/functions/Function0;Lcom/oplus/aiunit/vision/azm;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "q", "()V", ExifInterface.LONGITUDE_EAST, "(Lcom/oplus/aiunit/vision/azm;Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;", "scene", "shouldRun", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPreviewScene;ZLcom/oplus/aiunit/vision/azm;)V", "j", "(Lcom/oplus/aiunit/vision/azm;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "o", "g", "()Z", "", "y", "()I", "t", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "refreshPlan", "f", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "generation", "c", "(I)V", UserInfo.SEX_FEMALE, "Landroid/widget/FrameLayout;", "d", "()Landroid/widget/FrameLayout;", "previewHost", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface i {
    static /* synthetic */ void i(i iVar, TemplatePreviewFrame templatePreviewFrame, VpOverlayRefreshPlan vpOverlayRefreshPlan, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildOverlayLayers");
        }
        if ((i & 2) != 0) {
            vpOverlayRefreshPlan = VpOverlayRefreshPlan.INSTANCE.a();
        }
        iVar.f(templatePreviewFrame, vpOverlayRefreshPlan);
    }

    void A(@NotNull TemplatePreviewFrame frame);

    @Nullable
    Object C(@NotNull a.C0424a c0424a, @NotNull Function0<Boolean> function0, @NotNull TemplatePreviewFrame templatePreviewFrame, boolean z, @NotNull Continuation<? super Boolean> continuation);

    void E(@NotNull TemplatePreviewFrame frame, @NotNull Function0<Boolean> isStillCurrent);

    void F(@NotNull TemplatePreviewFrame frame);

    int a();

    @NotNull
    a.C0424a b();

    void c(int generation);

    @NotNull
    FrameLayout d();

    void f(@NotNull TemplatePreviewFrame frame, @NotNull VpOverlayRefreshPlan refreshPlan);

    boolean g();

    void j(@NotNull TemplatePreviewFrame frame);

    void l(@NotNull TemplateVpPreviewScene scene, boolean shouldRun, @Nullable TemplatePreviewFrame frame);

    @Nullable
    Object o(@NotNull Continuation<? super Unit> continuation);

    void q();

    int t();

    @Nullable
    Object u(@NotNull Continuation<? super Boolean> continuation);

    int y();

    void z();
}

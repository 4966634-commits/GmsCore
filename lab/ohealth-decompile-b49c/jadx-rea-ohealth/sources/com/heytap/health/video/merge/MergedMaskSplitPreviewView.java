package com.heytap.health.video.merge;

import android.content.Context;
import android.view.Surface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.video.merge.MergedMaskSplitPreviewView;
import com.heytap.health.video.merge.a;
import com.heytap.health.video.render.GlTexturePreviewView;
import com.oplus.aiunit.vision.OutlineMaskParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/video/merge/MergedMaskSplitPreviewView;", "Lcom/heytap/health/video/render/GlTexturePreviewView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Landroid/view/Surface;", "", "listener", "setOnSurfaceReadyListener", "(Lkotlin/jvm/functions/Function1;)V", "", "enabled", "setCutoutEnabled", "(Z)V", "setOutlineEnabled", "Lcom/oplus/aiunit/vision/dxd;", Constants.EXTRA_PARAMS, "setOutlineParams", "(Lcom/oplus/aiunit/vision/dxd;)V", "Lcom/heytap/health/video/merge/a;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/video/merge/a;", "glRenderer", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MergedMaskSplitPreviewView extends GlTexturePreviewView {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.video.merge.a glRenderer;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/video/merge/MergedMaskSplitPreviewView$a", "Lcom/heytap/health/video/merge/a$a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements a.InterfaceC0411a {
        public a() {
        }

        @Override // com.heytap.health.video.merge.a.InterfaceC0411a
        public void a() {
            MergedMaskSplitPreviewView.this.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MergedMaskSplitPreviewView(@NotNull Context context) {
        super(context, null, 2, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        com.heytap.health.video.merge.a aVar = new com.heytap.health.video.merge.a(new a());
        this.glRenderer = aVar;
        setRenderer(aVar);
    }

    public static final Unit u(MergedMaskSplitPreviewView mergedMaskSplitPreviewView, boolean z) {
        mergedMaskSplitPreviewView.glRenderer.h(z);
        return Unit.INSTANCE;
    }

    public static final Unit v(MergedMaskSplitPreviewView mergedMaskSplitPreviewView, boolean z) {
        mergedMaskSplitPreviewView.glRenderer.j(z);
        return Unit.INSTANCE;
    }

    public static final Unit w(MergedMaskSplitPreviewView mergedMaskSplitPreviewView, OutlineMaskParams outlineMaskParams) {
        mergedMaskSplitPreviewView.glRenderer.k(outlineMaskParams);
        return Unit.INSTANCE;
    }

    public final void setCutoutEnabled(final boolean enabled) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.j4c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergedMaskSplitPreviewView.u(this.i, enabled);
            }
        });
        a();
    }

    public final void setOnSurfaceReadyListener(@NotNull Function1<? super Surface, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.glRenderer.i(listener);
    }

    public final void setOutlineEnabled(final boolean enabled) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.l4c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergedMaskSplitPreviewView.v(this.i, enabled);
            }
        });
        a();
    }

    public final void setOutlineParams(@NotNull final OutlineMaskParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        j(new Function0() { // from class: com.oplus.aiunit.vision.k4c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MergedMaskSplitPreviewView.w(this.i, params);
            }
        });
        a();
    }
}

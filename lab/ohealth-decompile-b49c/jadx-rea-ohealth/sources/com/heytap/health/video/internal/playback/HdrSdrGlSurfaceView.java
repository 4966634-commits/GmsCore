package com.heytap.health.video.internal.playback;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Surface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.internal.playback.HdrSdrGlSurfaceView;
import com.heytap.health.video.render.GlTexturePreviewView;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.nh9;
import com.oplus.aiunit.vision.pp8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b#\u0010!J\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u001a¢\u0006\u0004\b%\u0010!J\u0015\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001a¢\u0006\u0004\b'\u0010!J\u0015\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u001a¢\u0006\u0004\b)\u0010!J\u0015\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u0016¢\u0006\u0004\b+\u0010\u0019J\u001d\u0010.\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0016¢\u0006\u0004\b1\u0010\u0019J\r\u00102\u001a\u00020\n¢\u0006\u0004\b2\u00103J\r\u00105\u001a\u000204¢\u0006\u0004\b5\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/heytap/health/video/internal/playback/HdrSdrGlSurfaceView;", "Lcom/heytap/health/video/render/GlTexturePreviewView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/oplus/aiunit/vision/hpe;", "spec", "", "setPresentationShape", "(Lcom/oplus/aiunit/vision/hpe;)V", "Lkotlin/Function1;", "Landroid/view/Surface;", "listener", "setOnSurfaceReadyListener", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/nh9;", TypedValues.AttributesType.S_TARGET, "setHostPresentation", "(Lcom/oplus/aiunit/vision/nh9;)V", "", "aspect", "setVideoAspect", "(F)V", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(II)V", "rotationDegrees", "setVideoRotation", "(I)V", "colorTransfer", "setColorTransfer", "colorStandard", "setColorStandard", "colorRange", "setColorRange", "bitDepth", "setBitDepth", "hdrPeakLuminance", "setHdrPeakLuminance", "dxNormalized", "dyNormalized", "H", "(FF)V", "scaleFactor", "L", "J", "()V", "Lcom/oplus/aiunit/vision/i9n;", UserInfo.SEX_FEMALE, "()Lcom/oplus/aiunit/vision/i9n;", "Lcom/oplus/aiunit/vision/pp8;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/pp8;", "renderer", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HdrSdrGlSurfaceView extends GlTexturePreviewView {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final pp8 renderer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HdrSdrGlSurfaceView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.oplus.aiunit.vision.i9n] */
    public static final Unit G(Ref.ObjectRef objectRef, HdrSdrGlSurfaceView hdrSdrGlSurfaceView) {
        objectRef.element = hdrSdrGlSurfaceView.renderer.o();
        return Unit.INSTANCE;
    }

    public static final Unit I(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, float f, float f2) {
        hdrSdrGlSurfaceView.renderer.w(f, f2);
        return Unit.INSTANCE;
    }

    public static final Unit K(HdrSdrGlSurfaceView hdrSdrGlSurfaceView) {
        hdrSdrGlSurfaceView.renderer.z();
        return Unit.INSTANCE;
    }

    public static final Unit M(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, float f) {
        hdrSdrGlSurfaceView.renderer.A(f);
        return Unit.INSTANCE;
    }

    public static final Unit N(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, int i) {
        hdrSdrGlSurfaceView.renderer.B(i);
        return Unit.INSTANCE;
    }

    public static final Unit O(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, int i) {
        hdrSdrGlSurfaceView.renderer.C(i);
        return Unit.INSTANCE;
    }

    public static final Unit P(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, int i) {
        hdrSdrGlSurfaceView.renderer.D(i);
        return Unit.INSTANCE;
    }

    public static final Unit Q(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, int i) {
        hdrSdrGlSurfaceView.renderer.E(i);
        return Unit.INSTANCE;
    }

    public static final Unit R(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, float f) {
        hdrSdrGlSurfaceView.renderer.F(f);
        return Unit.INSTANCE;
    }

    public static final Unit S(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, nh9 nh9Var) {
        hdrSdrGlSurfaceView.renderer.G(nh9Var);
        return Unit.INSTANCE;
    }

    public static final Unit T(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, PlayerPresentationShapeSpec playerPresentationShapeSpec) {
        hdrSdrGlSurfaceView.renderer.I(playerPresentationShapeSpec);
        return Unit.INSTANCE;
    }

    public static final Unit U(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, float f) {
        hdrSdrGlSurfaceView.renderer.J(f);
        return Unit.INSTANCE;
    }

    public static final Unit W(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, int i, int i2) {
        hdrSdrGlSurfaceView.renderer.K(i, i2);
        return Unit.INSTANCE;
    }

    public static final Unit X(HdrSdrGlSurfaceView hdrSdrGlSurfaceView, int i) {
        hdrSdrGlSurfaceView.renderer.L(i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.oplus.aiunit.vision.i9n] */
    @NotNull
    public final TextureWindowState F() throws InterruptedException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new TextureWindowState(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        GlTexturePreviewView.n(this, 0L, new Function0() { // from class: com.oplus.aiunit.vision.rp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.G(objectRef, this);
            }
        }, 1, null);
        return (TextureWindowState) objectRef.element;
    }

    public final void H(final float dxNormalized, final float dyNormalized) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.tp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.I(this.i, dxNormalized, dyNormalized);
            }
        });
        a();
    }

    public final void J() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.qp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.K(this.i);
            }
        });
        k();
    }

    public final void L(final float scaleFactor) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.sp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.M(this.i, scaleFactor);
            }
        });
        a();
    }

    public final void V(final int width, final int height) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.up8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.W(this.i, width, height);
            }
        });
    }

    public final void setBitDepth(final int bitDepth) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.bq8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.N(this.i, bitDepth);
            }
        });
        a();
    }

    public final void setColorRange(final int colorRange) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.zp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.O(this.i, colorRange);
            }
        });
        a();
    }

    public final void setColorStandard(final int colorStandard) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.dq8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.P(this.i, colorStandard);
            }
        });
        a();
    }

    public final void setColorTransfer(final int colorTransfer) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.yp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.Q(this.i, colorTransfer);
            }
        });
        a();
    }

    public final void setHdrPeakLuminance(final float hdrPeakLuminance) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.cq8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.R(this.i, hdrPeakLuminance);
            }
        });
        a();
    }

    public final void setHostPresentation(@Nullable final nh9 target) {
        j(new Function0(target) { // from class: com.oplus.aiunit.vision.wp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.S(this.i, null);
            }
        });
        a();
    }

    public final void setOnSurfaceReadyListener(@NotNull Function1<? super Surface, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.renderer.H(listener);
    }

    public final void setPresentationShape(@NotNull final PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        j(new Function0() { // from class: com.oplus.aiunit.vision.aq8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.T(this.i, spec);
            }
        });
        a();
    }

    public final void setVideoAspect(final float aspect) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.xp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.U(this.i, aspect);
            }
        });
        a();
    }

    public final void setVideoRotation(final int rotationDegrees) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.vp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HdrSdrGlSurfaceView.X(this.i, rotationDegrees);
            }
        });
        a();
    }

    public /* synthetic */ HdrSdrGlSurfaceView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HdrSdrGlSurfaceView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 3, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        pp8 pp8Var = new pp8(this, getEglThread());
        this.renderer = pp8Var;
        setRenderer(pp8Var);
    }
}

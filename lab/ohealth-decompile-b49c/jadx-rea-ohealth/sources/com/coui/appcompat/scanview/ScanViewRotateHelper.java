package com.coui.appcompat.scanview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.grid.COUIPercentUtils;
import com.coui.appcompat.scanview.TorchTipGroup;
import com.coui.responsiveui.config.UIConfig;
import com.coui.responsiveui.config.a;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.de2;
import com.oplus.aiunit.vision.gs2;
import com.oplus.aiunit.vision.sd2;
import com.support.scanview.R$dimen;
import com.support.scanview.R$id;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001gB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ!\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u001b\u0010!\u001a\u00020\u0015*\u00020\u001f2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\u00020\u000b*\u00020#2\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u000b*\u00020\u001f2\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\tJ\u000f\u0010*\u001a\u00020\u0007H\u0000¢\u0006\u0004\b*\u0010\tJ\u000f\u0010+\u001a\u00020\u0007H\u0000¢\u0006\u0004\b+\u0010\tJ\u000f\u0010,\u001a\u00020\u0007H\u0000¢\u0006\u0004\b,\u0010\tJ\u001f\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b0\u0010\u001aJ\u0017\u00102\u001a\u0002012\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b2\u00103J+\u00106\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b04H\u0000¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\rH\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010=R\"\u0010\f\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR#\u0010H\u001a\n D*\u0004\u0018\u00010C0C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010E\u001a\u0004\bF\u0010GR#\u0010I\u001a\n D*\u0004\u0018\u00010C0C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010E\u001a\u0004\b:\u0010GR#\u0010M\u001a\n D*\u0004\u0018\u00010J0J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010E\u001a\u0004\bK\u0010LR#\u0010Q\u001a\n D*\u0004\u0018\u00010N0N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010E\u001a\u0004\bO\u0010PR#\u0010U\u001a\n D*\u0004\u0018\u00010R0R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010E\u001a\u0004\bS\u0010TR\u001c\u0010X\u001a\n D*\u0004\u0018\u00010V0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010WR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010ZR\u001c\u0010^\u001a\n D*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010>R!\u0010c\u001a\b\u0012\u0004\u0012\u00020a0`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010E\u001a\u0004\b\\\u0010bR\u0016\u0010f\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010e¨\u0006h"}, d2 = {"Lcom/coui/appcompat/scanview/ScanViewRotateHelper;", "Landroidx/lifecycle/Observer;", "Lcom/coui/responsiveui/config/UIConfig;", "Lcom/coui/appcompat/scanview/COUIFullscreenScanView;", "root", "<init>", "(Lcom/coui/appcompat/scanview/COUIFullscreenScanView;)V", "", UserInfo.SEX_FEMALE, "()V", "G", "", "orientation", "", "hasAnimation", "H", "(IZ)V", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "B", "(Landroid/view/ViewGroup;I)V", "Landroid/util/Size;", CmcdData.OBJECT_TYPE_MANIFEST, "()Landroid/util/Size;", "totalWidth", "u", "(I)I", "o", "width", "v", "J", "Landroid/view/View;", "maxWidth", TtmlNode.TAG_P, "(Landroid/view/View;I)Landroid/util/Size;", "Landroid/content/Context;", "resId", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;I)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/view/View;I)I", "x", "C", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, ExifInterface.LONGITUDE_EAST, "gridCount", "k", "(II)I", CmcdData.STREAM_TYPE_LIVE, "", "j", "(I)F", "Lkotlin/Function1;", "getGridCount", "w", "(ILkotlin/jvm/functions/Function1;)I", "y", "()Z", "t", "z", "(Lcom/coui/responsiveui/config/UIConfig;)V", "Lcom/coui/appcompat/scanview/COUIFullscreenScanView;", "I", "q", "()I", "D", "(I)V", "Lcom/coui/appcompat/scanview/RotateLottieAnimationView;", "kotlin.jvm.PlatformType", "Lkotlin/Lazy;", "f", "()Lcom/coui/appcompat/scanview/RotateLottieAnimationView;", "albumIcon", "torchIcon", "Landroid/widget/TextView;", "g", "()Landroid/widget/TextView;", "description", "Landroid/widget/FrameLayout;", "n", "()Landroid/widget/FrameLayout;", "finderHolder", "Landroidx/constraintlayout/widget/ConstraintLayout;", CmcdData.STREAMING_FORMAT_SS, "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rotateContentContainer", "Lcom/coui/responsiveui/config/a;", "Lcom/coui/responsiveui/config/a;", "responsiveUIConfig", "Lcom/coui/appcompat/scanview/TorchTipGroup;", "Lcom/coui/appcompat/scanview/TorchTipGroup;", "torchTipGroup", "r", "Landroid/content/Context;", "context", "torchTipMargin", "Ljava/lang/ref/WeakReference;", "Lcom/oplus/aiunit/vision/gs2;", "()Ljava/lang/ref/WeakReference;", "orientationListener", "Lcom/coui/responsiveui/config/UIConfig$WindowType;", "Lcom/coui/responsiveui/config/UIConfig$WindowType;", "lastScreenType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-scanview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanViewRotateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanViewRotateHelper.kt\ncom/coui/appcompat/scanview/ScanViewRotateHelper\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,309:1\n321#2,4:310\n321#2,4:314\n321#2,4:318\n321#2,4:322\n321#2,4:326\n*S KotlinDebug\n*F\n+ 1 ScanViewRotateHelper.kt\ncom/coui/appcompat/scanview/ScanViewRotateHelper\n*L\n77#1:310,4\n89#1:314,4\n121#1:318,4\n129#1:322,4\n265#1:326,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ScanViewRotateHelper implements Observer<UIConfig> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final COUIFullscreenScanView root;

    /* renamed from: j, reason: from kotlin metadata */
    public int orientation;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy albumIcon;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy torchIcon;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy description;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy finderHolder;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy rotateContentContainer;

    /* renamed from: p, reason: from kotlin metadata */
    public final a responsiveUIConfig;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final TorchTipGroup torchTipGroup;

    /* renamed from: r, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: s, reason: from kotlin metadata */
    public final int torchTipMargin;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy orientationListener;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public UIConfig.WindowType lastScreenType;

    public ScanViewRotateHelper(@NotNull COUIFullscreenScanView root) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        this.albumIcon = LazyKt.lazy(new Function0<RotateLottieAnimationView>() { // from class: com.coui.appcompat.scanview.ScanViewRotateHelper$albumIcon$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final RotateLottieAnimationView invoke() {
                return (RotateLottieAnimationView) this.this$0.root.findViewById(R$id.coui_component_scan_view_album);
            }
        });
        this.torchIcon = LazyKt.lazy(new Function0<RotateLottieAnimationView>() { // from class: com.coui.appcompat.scanview.ScanViewRotateHelper$torchIcon$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final RotateLottieAnimationView invoke() {
                return (RotateLottieAnimationView) this.this$0.root.findViewById(R$id.coui_component_scan_view_torch);
            }
        });
        this.description = LazyKt.lazy(new Function0<TextView>() { // from class: com.coui.appcompat.scanview.ScanViewRotateHelper$description$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.root.findViewById(R$id.coui_component_scan_view_description);
            }
        });
        this.finderHolder = LazyKt.lazy(new Function0<FrameLayout>() { // from class: com.coui.appcompat.scanview.ScanViewRotateHelper$finderHolder$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FrameLayout invoke() {
                return (FrameLayout) this.this$0.root.findViewById(R$id.coui_component_scan_view_finder_holder);
            }
        });
        this.rotateContentContainer = LazyKt.lazy(new Function0<ConstraintLayout>() { // from class: com.coui.appcompat.scanview.ScanViewRotateHelper$rotateContentContainer$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ConstraintLayout invoke() {
                return (ConstraintLayout) this.this$0.root.findViewById(R$id.coui_component_scan_view_rotate_container);
            }
        });
        a aVarF = a.f(root.getContext());
        this.responsiveUIConfig = aVarF;
        this.torchTipGroup = root.getTorchTipGroup();
        Context context = root.getContext();
        this.context = context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.torchTipMargin = h(context, R$dimen.coui_component_scan_view_torch_tip_margin);
        this.orientationListener = LazyKt.lazy(new Function0<WeakReference<gs2>>() { // from class: com.coui.appcompat.scanview.ScanViewRotateHelper$orientationListener$2

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/coui/appcompat/scanview/ScanViewRotateHelper$orientationListener$2$a", "Lcom/oplus/aiunit/vision/gs2;", "", "orientation", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "coui-support-scanview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class a extends gs2 {
                public final /* synthetic */ ScanViewRotateHelper c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ScanViewRotateHelper scanViewRotateHelper, Context applicationContext) {
                    super(applicationContext);
                    this.c = scanViewRotateHelper;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                }

                @Override // com.oplus.aiunit.vision.gs2
                public void a(int orientation) {
                    if (this.c.getOrientation() == orientation) {
                        return;
                    }
                    sd2.a("ScanViewRotateHelper", "[onDirectionChanged] newOrientation=" + orientation + " oldOrientation=" + this.c.getOrientation() + " width=" + this.c.l(orientation));
                    ScanViewRotateHelper.I(this.c, orientation, false, 2, null);
                    this.c.D(orientation);
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WeakReference<gs2> invoke() {
                return new WeakReference<>(new a(this.this$0, this.this$0.context.getApplicationContext()));
            }
        });
        UIConfig.WindowType windowTypeK = aVarF.k();
        Intrinsics.checkNotNullExpressionValue(windowTypeK, "responsiveUIConfig.screenType");
        this.lastScreenType = windowTypeK;
    }

    public static /* synthetic */ void I(ScanViewRotateHelper scanViewRotateHelper, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        scanViewRotateHelper.H(i, z);
    }

    public final void A() {
        this.responsiveUIConfig.l().observeForever(this);
        gs2 gs2Var = r().get();
        if (gs2Var != null) {
            gs2Var.enable();
        }
    }

    public final void B(ViewGroup container, int orientation) {
        if (TorchTipGroup.INSTANCE.c(orientation)) {
            container.setRotation(-orientation);
            container.setTranslationX(0.0f);
            container.setTranslationY(0.0f);
            ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
            container.setLayoutParams(layoutParams2);
            return;
        }
        container.setRotation(-orientation);
        container.setTranslationX((this.root.getWidth() - this.root.getHeight()) / 2);
        container.setTranslationY((this.root.getHeight() - this.root.getWidth()) / 2);
        ViewGroup.LayoutParams layoutParams3 = container.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ((ViewGroup.MarginLayoutParams) layoutParams4).height = this.root.getWidth();
        ((ViewGroup.MarginLayoutParams) layoutParams4).width = this.root.getHeight();
        container.setLayoutParams(layoutParams4);
    }

    public final void C() {
        if (y()) {
            t().B();
            f().B();
            t().setOrientation(this.orientation);
            f().setOrientation(this.orientation);
            return;
        }
        t().A();
        t().C();
        f().A();
        f().C();
    }

    public final void D(int i) {
        this.orientation = i;
    }

    public final void E() {
        this.responsiveUIConfig.l().removeObserver(this);
        gs2 gs2Var = r().get();
        if (gs2Var != null) {
            gs2Var.disable();
        }
    }

    public final void F() {
        int iW = w(this.orientation, new ScanViewRotateHelper$updateDescriptionLp$descriptionMaxWidth$1(this));
        TextView description = g();
        Intrinsics.checkNotNullExpressionValue(description, "description");
        Size sizeP = p(description, iW);
        TextView description2 = g();
        Intrinsics.checkNotNullExpressionValue(description2, "description");
        ViewGroup.LayoutParams layoutParams = description2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = sizeP.getWidth() - ((y() ? i(this.root, R$dimen.coui_component_scan_view_icon_margin_horizontal) : 0) * 2);
        description2.setLayoutParams(layoutParams2);
    }

    public final void G() {
        int iW = w(this.orientation, new ScanViewRotateHelper$updateFinderViewLp$finderHolderWidth$1(this));
        FrameLayout finderHolder = n();
        Intrinsics.checkNotNullExpressionValue(finderHolder, "finderHolder");
        ViewGroup.LayoutParams layoutParams = finderHolder.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = iW;
        finderHolder.setLayoutParams(layoutParams2);
    }

    public final void H(final int orientation, boolean hasAnimation) {
        final ConstraintLayout constraintLayoutS = s();
        if (y()) {
            if (((int) constraintLayoutS.getRotation()) != 0) {
                Intrinsics.checkNotNullExpressionValue(constraintLayoutS, "this");
                B(constraintLayoutS, 0);
                return;
            }
            return;
        }
        if (!hasAnimation) {
            Intrinsics.checkNotNullExpressionValue(constraintLayoutS, "this");
            B(constraintLayoutS, orientation);
        } else {
            TorchTipGroup.Companion companion = TorchTipGroup.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(constraintLayoutS, "this");
            companion.a(constraintLayoutS, new Function0<Unit>() { // from class: com.coui.appcompat.scanview.ScanViewRotateHelper$updateRotateContainerOrientation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ScanViewRotateHelper scanViewRotateHelper = this.this$0;
                    ConstraintLayout constraintLayout = constraintLayoutS;
                    Intrinsics.checkNotNullExpressionValue(constraintLayout, "this");
                    scanViewRotateHelper.B(constraintLayout, orientation);
                    this.this$0.x();
                    TorchTipGroup.Companion companion2 = TorchTipGroup.INSTANCE;
                    ConstraintLayout constraintLayout2 = constraintLayoutS;
                    Intrinsics.checkNotNullExpressionValue(constraintLayout2, "this");
                    TorchTipGroup.Companion.e(companion2, constraintLayout2, null, 2, null);
                }
            });
        }
    }

    public final void J() {
        int i = this.orientation;
        TorchTipGroup torchTipGroup = this.torchTipGroup;
        Size sizeP = p(torchTipGroup.getBottomTorchTip(), w(i, new ScanViewRotateHelper$updateTorchTipGroupLp$1$torchTipMaxWidth$1(this)));
        LinearLayout linearLayoutH = torchTipGroup.getBottomTorchTip();
        ViewGroup.LayoutParams layoutParams = linearLayoutH.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = sizeP.getWidth();
        layoutParams2.bottomToTop = R$id.coui_component_scan_view_description;
        layoutParams2.startToStart = 0;
        layoutParams2.endToEnd = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = this.torchTipMargin;
        linearLayoutH.setLayoutParams(layoutParams2);
    }

    public final RotateLottieAnimationView f() {
        return (RotateLottieAnimationView) this.albumIcon.getValue();
    }

    public final TextView g() {
        return (TextView) this.description.getValue();
    }

    public final int h(Context context, int i) {
        return context.getResources().getDimensionPixelSize(i);
    }

    public final int i(View view, int i) {
        return view.getContext().getResources().getDimensionPixelSize(i);
    }

    public final float j(int orientation) {
        Point pointA = de2.a(this.context);
        int i = (y() || TorchTipGroup.INSTANCE.c(orientation)) ? pointA.x : pointA.y;
        return i;
    }

    public final int k(int gridCount, int orientation) {
        return MathKt.roundToInt(COUIPercentUtils.calculateWidth(j(orientation), gridCount, v(l(orientation)), 0, this.context));
    }

    public final int l(int orientation) {
        Size sizeM = m();
        if (!y() && !TorchTipGroup.INSTANCE.c(orientation)) {
            return sizeM.getHeight();
        }
        return sizeM.getWidth();
    }

    public final Size m() {
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        float f = de2.a(this.context).x;
        float f2 = displayMetrics.density;
        return new Size(MathKt.roundToInt(f / f2), MathKt.roundToInt(r2.y / f2));
    }

    public final FrameLayout n() {
        return (FrameLayout) this.finderHolder.getValue();
    }

    public final int o(int totalWidth) {
        if (totalWidth < 600) {
            return 5;
        }
        return totalWidth < 840 ? 6 : 8;
    }

    public final Size p(View view, int i) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return new Size(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    /* renamed from: q, reason: from getter */
    public final int getOrientation() {
        return this.orientation;
    }

    public final WeakReference<gs2> r() {
        return (WeakReference) this.orientationListener.getValue();
    }

    public final ConstraintLayout s() {
        return (ConstraintLayout) this.rotateContentContainer.getValue();
    }

    public final RotateLottieAnimationView t() {
        return (RotateLottieAnimationView) this.torchIcon.getValue();
    }

    public final int u(int totalWidth) {
        return totalWidth >= 600 ? 6 : 5;
    }

    public final int v(int width) {
        if (width < 600) {
            return 4;
        }
        return width < 840 ? 8 : 12;
    }

    public final int w(int orientation, @NotNull Function1<? super Integer, Integer> getGridCount) {
        Intrinsics.checkNotNullParameter(getGridCount, "getGridCount");
        return k(getGridCount.invoke(Integer.valueOf(l(orientation))).intValue(), orientation);
    }

    public final void x() {
        J();
        F();
        G();
        this.root.c();
    }

    public final boolean y() {
        return this.responsiveUIConfig.k() == UIConfig.WindowType.SMALL;
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull UIConfig t) {
        Intrinsics.checkNotNullParameter(t, "t");
        sd2.a("ScanViewRotateHelper", "[onChanged] lastScreenType=" + this.lastScreenType + " currentScreenType=" + this.responsiveUIConfig.k());
        if (this.lastScreenType == this.responsiveUIConfig.k()) {
            return;
        }
        UIConfig.WindowType windowTypeK = this.responsiveUIConfig.k();
        Intrinsics.checkNotNullExpressionValue(windowTypeK, "responsiveUIConfig.screenType");
        this.lastScreenType = windowTypeK;
        C();
        H(this.orientation, false);
        x();
    }
}

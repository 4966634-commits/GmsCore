package com.coui.appcompat.scanview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.ugd;
import com.support.scanview.R$dimen;
import com.support.scanview.R$id;
import com.support.scanview.R$layout;
import com.support.scanview.R$styleable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0080\u00012\u00020\u0001:\u0002\u0081\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\u000e*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0011¢\u0006\u0004\b&\u0010$J\u0015\u0010(\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u001e¢\u0006\u0004\b(\u0010!J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b)\u0010*J\u0017\u0010)\u001a\u00020\u000e2\b\b\u0001\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u001dJ\u0015\u0010+\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b+\u0010*J\u0017\u0010+\u001a\u00020\u000e2\b\b\u0001\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u001dJ\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b,\u0010*J\u0017\u0010,\u001a\u00020\u000e2\b\b\u0001\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b,\u0010\u001dJ\u0015\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000eH\u0000¢\u0006\u0004\b1\u0010\u0019R.\u00108\u001a\u0004\u0018\u00010-2\b\u00102\u001a\u0004\u0018\u00010-8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00100R*\u0010>\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010!R*\u0010B\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010:\u001a\u0004\b@\u0010<\"\u0004\bA\u0010!R*\u0010D\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010:\u001a\u0004\bD\u0010<\"\u0004\bE\u0010!R*\u0010G\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010:\u001a\u0004\bG\u0010<\"\u0004\bH\u0010!R\u001a\u0010N\u001a\u00020I8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010:R\u001b\u0010V\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010b\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010_R\u0014\u0010d\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010\\R\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010gR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010q\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001b\u0010u\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010S\u001a\u0004\bs\u0010tR\u0014\u0010%\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR.\u0010z\u001a\u0004\u0018\u00010y2\b\u00102\u001a\u0004\u0018\u00010y8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007f¨\u0006\u0082\u0001"}, d2 = {"Lcom/coui/appcompat/scanview/COUIFullscreenScanView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/widget/TextView;", "", DataCollection.CONTENT, "", "e", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "Landroid/view/View;", "view", "f", "(Landroid/widget/TextView;Ljava/lang/CharSequence;Landroid/view/View;)V", "resId", "d", "(Landroid/view/View;I)I", "onAttachedToWindow", "()V", "onDetachedFromWindow", "visibility", "onWindowVisibilityChanged", "(I)V", "", "isOn", "setTorchState", "(Z)V", "previewView", "setPreviewView", "(Landroid/view/View;)V", "finderView", "setFinderView", "shouldShow", "setShowFinderView", "setTitle", "(Ljava/lang/CharSequence;)V", "setDescription", "setTorchTip", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnExitClickListener", "(Landroid/view/View$OnClickListener;)V", "c", "value", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/View$OnClickListener;", "getOnClickAlbumListener", "()Landroid/view/View$OnClickListener;", "setOnClickAlbumListener", "onClickAlbumListener", "j", "Z", "getShowTorchTip", "()Z", "setShowTorchTip", "showTorchTip", "k", "getShouldShowFinderView", "setShouldShowFinderView", "shouldShowFinderView", CmcdData.STREAM_TYPE_LIVE, "isAlbumVisible", "setAlbumVisible", CmcdData.OBJECT_TYPE_MANIFEST, "isTorchVisible", "setTorchVisible", "Lcom/coui/appcompat/scanview/TorchTipGroup;", "n", "Lcom/coui/appcompat/scanview/TorchTipGroup;", "getTorchTipGroup$coui_support_scanview_release", "()Lcom/coui/appcompat/scanview/TorchTipGroup;", "torchTipGroup", "o", "isInitialized", "Lcom/coui/appcompat/scanview/ScanViewRotateHelper;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "getScanViewRotateHelper", "()Lcom/coui/appcompat/scanview/ScanViewRotateHelper;", "scanViewRotateHelper", "Lcom/coui/appcompat/scanview/RotateIconHelper;", "q", "Lcom/coui/appcompat/scanview/RotateIconHelper;", "rotateIconHelper", "r", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rotateContentContainer", CmcdData.STREAMING_FORMAT_SS, "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "t", "description", "u", "iconContainer", "Lcom/coui/appcompat/scanview/RotateLottieAnimationView;", "v", "Lcom/coui/appcompat/scanview/RotateLottieAnimationView;", "albumIcon", "w", "torchIcon", "Landroid/widget/FrameLayout;", "x", "Landroid/widget/FrameLayout;", "previewHolder", "y", "Landroid/view/View;", "cancelIcon", "z", "getFinderHolder", "()Landroid/widget/FrameLayout;", "finderHolder", "Lcom/coui/appcompat/scanview/FinderView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/coui/appcompat/scanview/FinderView;", "Lcom/oplus/aiunit/vision/ugd;", "onTorchStateChangeListener", "Lcom/oplus/aiunit/vision/ugd;", "getOnTorchStateChangeListener", "()Lcom/oplus/aiunit/vision/ugd;", "setOnTorchStateChangeListener", "(Lcom/oplus/aiunit/vision/ugd;)V", "B", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-scanview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIFullscreenScanView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIFullscreenScanView.kt\ncom/coui/appcompat/scanview/COUIFullscreenScanView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,412:1\n321#2,2:413\n252#2:415\n323#2,2:416\n254#2,2:418\n254#2,2:420\n321#2,4:422\n321#2,4:426\n321#2,4:430\n321#2,4:434\n321#2,4:438\n254#2,2:442\n254#2,2:444\n*S KotlinDebug\n*F\n+ 1 COUIFullscreenScanView.kt\ncom/coui/appcompat/scanview/COUIFullscreenScanView\n*L\n218#1:413,2\n219#1:415\n218#1:416,2\n94#1:418,2\n104#1:420,2\n360#1:422,4\n367#1:426,4\n370#1:430,4\n375#1:434,4\n378#1:438,4\n401#1:442,2\n403#1:444,2\n*E\n"})
/* loaded from: classes9.dex */
public final class COUIFullscreenScanView extends ConstraintLayout {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final FinderView finderView;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public View.OnClickListener onClickAlbumListener;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean showTorchTip;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean shouldShowFinderView;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isAlbumVisible;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isTorchVisible;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final TorchTipGroup torchTipGroup;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean isInitialized;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy scanViewRotateHelper;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final RotateIconHelper rotateIconHelper;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final ConstraintLayout rotateContentContainer;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final TextView title;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final TextView description;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final ConstraintLayout iconContainer;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final RotateLottieAnimationView albumIcon;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final RotateLottieAnimationView torchIcon;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout previewHolder;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final View cancelIcon;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy finderHolder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIFullscreenScanView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int d(View view, int i) {
        return view.getContext().getResources().getDimensionPixelSize(i);
    }

    private final FrameLayout getFinderHolder() {
        Object value = this.finderHolder.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-finderHolder>(...)");
        return (FrameLayout) value;
    }

    private final ScanViewRotateHelper getScanViewRotateHelper() {
        return (ScanViewRotateHelper) this.scanViewRotateHelper.getValue();
    }

    public final void c() {
        if (this.isInitialized) {
            ConstraintLayout constraintLayout = this.iconContainer;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ScanViewRotateHelper scanViewRotateHelper = getScanViewRotateHelper();
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = Integer.valueOf(((int) scanViewRotateHelper.j(scanViewRotateHelper.getOrientation())) - (d(this, R$dimen.coui_component_scan_view_icon_margin_horizontal) * 2)).intValue();
            constraintLayout.setLayoutParams(layoutParams2);
            if (this.isAlbumVisible && this.isTorchVisible) {
                RotateLottieAnimationView rotateLottieAnimationView = this.albumIcon;
                ViewGroup.LayoutParams layoutParams3 = rotateLottieAnimationView.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                layoutParams4.endToEnd = -1;
                rotateLottieAnimationView.setLayoutParams(layoutParams4);
                RotateLottieAnimationView rotateLottieAnimationView2 = this.torchIcon;
                ViewGroup.LayoutParams layoutParams5 = rotateLottieAnimationView2.getLayoutParams();
                if (layoutParams5 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                layoutParams6.startToStart = -1;
                rotateLottieAnimationView2.setLayoutParams(layoutParams6);
            }
            if (this.isAlbumVisible ^ this.isTorchVisible) {
                RotateLottieAnimationView rotateLottieAnimationView3 = this.albumIcon;
                ViewGroup.LayoutParams layoutParams7 = rotateLottieAnimationView3.getLayoutParams();
                if (layoutParams7 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
                layoutParams8.endToEnd = 0;
                rotateLottieAnimationView3.setLayoutParams(layoutParams8);
                RotateLottieAnimationView rotateLottieAnimationView4 = this.torchIcon;
                ViewGroup.LayoutParams layoutParams9 = rotateLottieAnimationView4.getLayoutParams();
                if (layoutParams9 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams9;
                layoutParams10.startToStart = 0;
                rotateLottieAnimationView4.setLayoutParams(layoutParams10);
            }
        }
    }

    public final void e(TextView textView, CharSequence charSequence) {
        f(textView, charSequence, textView);
    }

    public final void f(TextView textView, CharSequence charSequence, View view) {
        if (charSequence == null || charSequence.length() == 0) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
            textView.setText(charSequence);
        }
    }

    @Nullable
    public final View.OnClickListener getOnClickAlbumListener() {
        return this.onClickAlbumListener;
    }

    @Nullable
    public final ugd getOnTorchStateChangeListener() {
        return null;
    }

    public final boolean getShouldShowFinderView() {
        return this.shouldShowFinderView;
    }

    public final boolean getShowTorchTip() {
        return this.showTorchTip;
    }

    @NotNull
    /* renamed from: getTorchTipGroup$coui_support_scanview_release, reason: from getter */
    public final TorchTipGroup getTorchTipGroup() {
        return this.torchTipGroup;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getScanViewRotateHelper().A();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getScanViewRotateHelper().E();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            getScanViewRotateHelper().A();
        } else {
            getScanViewRotateHelper().E();
        }
    }

    public final void setAlbumVisible(boolean z) {
        this.isAlbumVisible = z;
        this.albumIcon.setVisibility(z ? 0 : 8);
        c();
    }

    public final void setDescription(@NotNull CharSequence content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.description.setText(content);
        getScanViewRotateHelper().x();
    }

    public final void setFinderView(@NotNull View finderView) {
        Intrinsics.checkNotNullParameter(finderView, "finderView");
        getFinderHolder().removeAllViews();
        FrameLayout finderHolder = getFinderHolder();
        finderView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        finderHolder.addView(finderView);
    }

    public final void setOnClickAlbumListener(@Nullable View.OnClickListener onClickListener) {
        this.onClickAlbumListener = onClickListener;
        if (onClickListener != null) {
            this.rotateIconHelper.d(this.albumIcon, onClickListener);
        }
    }

    public final void setOnExitClickListener(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.cancelIcon.setOnClickListener(onClickListener);
    }

    public final void setOnTorchStateChangeListener(@Nullable ugd ugdVar) {
        if (ugdVar != null) {
            this.rotateIconHelper.f(this.torchIcon, ugdVar);
            this.rotateIconHelper.h(this.torchTipGroup, this.torchIcon, ugdVar);
        }
    }

    public final void setPreviewView(@NotNull View previewView) {
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        this.previewHolder.removeAllViews();
        FrameLayout frameLayout = this.previewHolder;
        previewView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(previewView);
    }

    public final void setShouldShowFinderView(boolean z) {
        this.shouldShowFinderView = z;
        setShowFinderView(z);
    }

    public final void setShowFinderView(boolean shouldShow) {
        if (shouldShow) {
            setFinderView(this.finderView);
        } else {
            getFinderHolder().removeAllViews();
        }
    }

    public final void setShowTorchTip(boolean z) {
        this.showTorchTip = z;
        this.torchTipGroup.k(z);
        if (z) {
            return;
        }
        this.torchTipGroup.g();
    }

    public final void setTitle(@NotNull CharSequence content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.title.setText(content);
    }

    public final void setTorchState(boolean isOn) {
        this.rotateIconHelper.k(isOn);
        this.torchIcon.setProgress(isOn ? 1.0f : 0.0f);
    }

    public final void setTorchTip(@NotNull CharSequence content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.torchTipGroup.m(content);
        getScanViewRotateHelper().x();
    }

    public final void setTorchVisible(boolean z) {
        this.isTorchVisible = z;
        this.torchIcon.setVisibility(z ? 0 : 8);
        c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIFullscreenScanView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setTitle(@StringRes int resId) {
        this.title.setText(resId);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIFullscreenScanView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setDescription(@StringRes int resId) {
        this.description.setText(resId);
        getScanViewRotateHelper().x();
    }

    public final void setTorchTip(@StringRes int resId) {
        this.torchTipGroup.l(resId);
        getScanViewRotateHelper().x();
    }

    public /* synthetic */ COUIFullscreenScanView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIFullscreenScanView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        int iD;
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isAlbumVisible = true;
        this.isTorchVisible = true;
        TorchTipGroup torchTipGroup = new TorchTipGroup(context);
        this.torchTipGroup = torchTipGroup;
        this.scanViewRotateHelper = LazyKt.lazy(new Function0<ScanViewRotateHelper>() { // from class: com.coui.appcompat.scanview.COUIFullscreenScanView$scanViewRotateHelper$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ScanViewRotateHelper invoke() {
                return new ScanViewRotateHelper(this.this$0);
            }
        });
        this.rotateIconHelper = new RotateIconHelper();
        View viewInflate = View.inflate(context, R$layout.coui_component_scan_fullscreen_rotate_container, null);
        viewInflate.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        this.rotateContentContainer = constraintLayout;
        View viewFindViewById = constraintLayout.findViewById(R$id.coui_component_scan_view_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "rotateContentContainer.f…omponent_scan_view_title)");
        TextView textView = (TextView) viewFindViewById;
        this.title = textView;
        int i3 = R$id.coui_component_scan_view_description;
        View viewFindViewById2 = constraintLayout.findViewById(i3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "rotateContentContainer.f…nt_scan_view_description)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.description = textView2;
        int i4 = R$id.coui_component_scan_view_icon_container;
        View viewFindViewById3 = constraintLayout.findViewById(i4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "rotateContentContainer.f…scan_view_icon_container)");
        this.iconContainer = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = constraintLayout.findViewById(R$id.coui_component_scan_view_album);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "rotateContentContainer.f…omponent_scan_view_album)");
        this.albumIcon = (RotateLottieAnimationView) viewFindViewById4;
        View viewFindViewById5 = constraintLayout.findViewById(R$id.coui_component_scan_view_torch);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "rotateContentContainer\n …omponent_scan_view_torch)");
        this.torchIcon = (RotateLottieAnimationView) viewFindViewById5;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R$id.coui_component_scan_view_preview_holder);
        frameLayout.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        this.previewHolder = frameLayout;
        View viewFindViewById6 = constraintLayout.findViewById(R$id.coui_component_scan_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "rotateContentContainer.f…ui_component_scan_cancel)");
        this.cancelIcon = viewFindViewById6;
        this.finderHolder = LazyKt.lazy(new Function0<FrameLayout>() { // from class: com.coui.appcompat.scanview.COUIFullscreenScanView$finderHolder$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FrameLayout invoke() {
                return (FrameLayout) this.this$0.rotateContentContainer.findViewById(R$id.coui_component_scan_view_finder_holder);
            }
        });
        this.finderView = new FinderView(context);
        cc2.c(this, false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIFullscreenScanView, i, i2);
        setAlbumVisible(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIFullscreenScanView_isAlbumIconVisible, true));
        setTorchVisible(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIFullscreenScanView_isTorchIconVisible, true));
        setShouldShowFinderView(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIFullscreenScanView_showFinderView, false));
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUIFullscreenScanView_title);
        CharSequence string2 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIFullscreenScanView_description);
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIFullscreenScanView_torchTip);
        string3 = string3 == null ? "" : string3;
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.styleable.CO…torchTip) ?: EMPTY_STRING");
        setShowTorchTip(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIFullscreenScanView_showTorchTip, false));
        torchTipGroup.m(string3);
        textView.setText(string);
        e(textView2, string2);
        typedArrayObtainStyledAttributes.recycle();
        FrameLayout finderHolder = getFinderHolder();
        ViewGroup.LayoutParams layoutParams = finderHolder.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (textView2.getVisibility() == 0) {
                layoutParams2.bottomToTop = i3;
                iD = d(finderHolder, R$dimen.coui_component_full_screen_scan_view_finder_margin_bottom);
            } else {
                layoutParams2.bottomToTop = i4;
                iD = d(finderHolder, R$dimen.coui_component_full_screen_scan_view_finder_margin_bottom_without_description);
            }
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iD;
            finderHolder.setLayoutParams(layoutParams2);
            addView(frameLayout);
            torchTipGroup.c(constraintLayout);
            addView(constraintLayout);
            this.isInitialized = true;
            getScanViewRotateHelper().x();
            getScanViewRotateHelper().C();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}

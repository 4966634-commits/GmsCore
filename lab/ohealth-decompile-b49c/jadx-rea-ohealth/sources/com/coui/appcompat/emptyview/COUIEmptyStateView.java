package com.coui.appcompat.emptyview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Size;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.oplus.aiunit.vision.ih2;
import com.oplus.anim.EffectiveAnimationView;
import com.support.emptyview.R$dimen;
import com.support.emptyview.R$id;
import com.support.emptyview.R$layout;
import com.support.emptyview.R$styleable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u008c\u00012\u00020\u0001:\u00015B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c*\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010!\u001a\u00020\u001c*\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u00020\u001c*\u00020\u001f2\u0006\u0010#\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\u001c*\u00020\u001f2\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\"J\u001b\u0010*\u001a\u00020\u0006*\u00020(2\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0014¢\u0006\u0004\b.\u0010/J7\u00106\u001a\u00020\u001c2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006H\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u001cH\u0014¢\u0006\u0004\b8\u00109J\u001f\u0010=\u001a\u00020\u001c2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:H\u0014¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u001c2\b\b\u0001\u0010?\u001a\u00020\u0006¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u001c2\b\b\u0001\u0010?\u001a\u00020\u0006¢\u0006\u0004\bB\u0010AJ\u0017\u0010C\u001a\u00020\u001c2\b\b\u0001\u0010?\u001a\u00020\u0006¢\u0006\u0004\bC\u0010AJ\u0015\u0010D\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\bD\u0010AJ\r\u00105\u001a\u00020\u001c¢\u0006\u0004\b5\u00109J\u0015\u0010G\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HR*\u0010N\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010AR*\u0010\u001b\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bC\u0010RR*\u0010T\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010O\u001a\u0004\bS\u0010Q\"\u0004\b@\u0010RR*\u0010W\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010O\u001a\u0004\bU\u0010Q\"\u0004\bV\u0010RR*\u0010 \u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010J\u001a\u0004\bY\u0010L\"\u0004\bZ\u0010AR*\u0010#\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010O\u001a\u0004\b\\\u0010Q\"\u0004\b]\u0010RR*\u0010&\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010J\u001a\u0004\b_\u0010L\"\u0004\b`\u0010AR\"\u0010g\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010k\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010J\u001a\u0004\bi\u0010L\"\u0004\bj\u0010AR\"\u0010n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010J\u001a\u0004\bl\u0010L\"\u0004\bm\u0010AR\u0014\u0010p\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010JR\u0014\u0010q\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010JR\u0014\u0010s\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010JR\u0014\u0010u\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010JR\u0014\u0010w\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010JR\u001b\u0010|\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001c\u0010\u0080\u0001\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010y\u001a\u0004\b~\u0010\u007fR\u001e\u0010\u0083\u0001\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010y\u001a\u0005\b\u0082\u0001\u0010\u007fR\u001e\u0010\u0086\u0001\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010y\u001a\u0005\b\u0085\u0001\u0010\u007fR \u0010\u008b\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0088\u0001\u0010y\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008d\u0001"}, d2 = {"Lcom/coui/appcompat/emptyview/COUIEmptyStateView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "e", "(II)I", "sizeType", "Landroid/util/Size;", "c", "(I)Landroid/util/Size;", "", "g", "(I)F", "groupHeight", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "Landroid/widget/TextView;", "", "actionText", "", "j", "(Landroid/widget/TextView;Ljava/lang/String;)V", "Lcom/oplus/anim/EffectiveAnimationView;", "rawAnimRes", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/anim/EffectiveAnimationView;I)V", "animFileName", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/anim/EffectiveAnimationView;Ljava/lang/String;)V", "imageRes", "k", "Landroid/view/View;", "resId", "d", "(Landroid/view/View;I)I", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", CmcdData.STREAM_TYPE_LIVE, "t", "r", "b", "onLayout", "(ZIIII)V", "onAttachedToWindow", "()V", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", TtmlNode.RUBY_CONTAINER, "dispatchRestoreInstanceState", "(Landroid/util/SparseArray;)V", "res", "setTitleText", "(I)V", "setSubtitle", "setActionText", "setAnimRes", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnButtonClickListener", "(Landroid/view/View$OnClickListener;)V", "value", "I", "getEmptyViewSizeType", "()I", "setEmptyViewSizeType", "emptyViewSizeType", "Ljava/lang/String;", "getActionText", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "getTitleText", "titleText", "getSubtitleText", "setSubtitleText", "subtitleText", CmcdData.OBJECT_TYPE_MANIFEST, "getRawAnimRes", "setRawAnimRes", "n", "getAnimFileName", "setAnimFileName", "o", "getImageRes", "setImageRes", TtmlNode.TAG_P, "Z", "getAutoPlay", "()Z", "setAutoPlay", "(Z)V", "autoPlay", "q", "getAnimHeight", "setAnimHeight", "animHeight", "getAnimWidth", "setAnimWidth", "animWidth", CmcdData.STREAMING_FORMAT_SS, "defaultAnimHeight", "defaultAnimWidth", "u", "widthThresholdMedium", "v", "heightThresholdMedium", "w", "heightThresholdSmall", "x", "Lkotlin/Lazy;", "getEmptyStateGroup", "()Landroid/widget/LinearLayout;", "emptyStateGroup", "y", "getTitle", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "z", "getSubTitle", "subTitle", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getActionBt", "actionBt", "Lcom/coui/appcompat/emptyview/EmptyStateAnimView;", "B", "getAnimView", "()Lcom/coui/appcompat/emptyview/EmptyStateAnimView;", "animView", "C", "coui-support-emptyview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIEmptyStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIEmptyStateView.kt\ncom/coui/appcompat/emptyview/COUIEmptyStateView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,389:1\n254#2,2:390\n273#2:392\n254#2,2:393\n254#2,2:395\n*S KotlinDebug\n*F\n+ 1 COUIEmptyStateView.kt\ncom/coui/appcompat/emptyview/COUIEmptyStateView\n*L\n275#1:390,2\n298#1:392\n311#1:393,2\n318#1:395,2\n*E\n"})
/* loaded from: classes9.dex */
public final class COUIEmptyStateView extends LinearLayout {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Lazy actionBt;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy animView;

    /* renamed from: i, reason: from kotlin metadata */
    public int emptyViewSizeType;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public String actionText;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String titleText;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String subtitleText;

    /* renamed from: m, reason: from kotlin metadata */
    public int rawAnimRes;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String animFileName;

    /* renamed from: o, reason: from kotlin metadata */
    public int imageRes;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean autoPlay;

    /* renamed from: q, reason: from kotlin metadata */
    public int animHeight;

    /* renamed from: r, reason: from kotlin metadata */
    public int animWidth;

    /* renamed from: s, reason: from kotlin metadata */
    public final int defaultAnimHeight;

    /* renamed from: t, reason: from kotlin metadata */
    public final int defaultAnimWidth;

    /* renamed from: u, reason: from kotlin metadata */
    public final int widthThresholdMedium;

    /* renamed from: v, reason: from kotlin metadata */
    public final int heightThresholdMedium;

    /* renamed from: w, reason: from kotlin metadata */
    public final int heightThresholdSmall;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Lazy emptyStateGroup;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy title;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy subTitle;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/coui/appcompat/emptyview/COUIEmptyStateView$a", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "coui-support-emptyview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull AccessibilityNodeInfo info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.setClassName("android.widget.Button");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIEmptyStateView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ int f(COUIEmptyStateView cOUIEmptyStateView, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = cOUIEmptyStateView.getMeasuredWidth();
        }
        if ((i3 & 2) != 0) {
            i2 = cOUIEmptyStateView.getMeasuredHeight();
        }
        return cOUIEmptyStateView.e(i, i2);
    }

    private final TextView getActionBt() {
        Object value = this.actionBt.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-actionBt>(...)");
        return (TextView) value;
    }

    private final EmptyStateAnimView getAnimView() {
        Object value = this.animView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-animView>(...)");
        return (EmptyStateAnimView) value;
    }

    private final LinearLayout getEmptyStateGroup() {
        return (LinearLayout) this.emptyStateGroup.getValue();
    }

    private final TextView getSubTitle() {
        Object value = this.subTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-subTitle>(...)");
        return (TextView) value;
    }

    private final TextView getTitle() {
        Object value = this.title.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-title>(...)");
        return (TextView) value;
    }

    public final int a(int groupHeight) {
        return RangesKt.coerceAtLeast(MathKt.roundToInt((getMeasuredHeight() - groupHeight) * g(f(this, 0, 0, 3, null))), 0);
    }

    public final void b() {
        getAnimView().k();
    }

    public final Size c(int sizeType) {
        float f = sizeType != 1 ? sizeType != 2 ? 1.0f : 0.6f : 0.0f;
        return new Size((int) (this.animWidth * f), (int) (this.animHeight * f));
    }

    public final int d(View view, int i) {
        return view.getContext().getResources().getDimensionPixelSize(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@Nullable SparseArray<Parcelable> container) {
    }

    public final int e(int width, int height) {
        int i = this.emptyViewSizeType;
        if (i != 0) {
            return i;
        }
        if (height < this.heightThresholdSmall) {
            return 1;
        }
        return (width < this.widthThresholdMedium || height < this.heightThresholdMedium) ? 2 : 3;
    }

    public final float g(int sizeType) {
        return sizeType == 1 ? 0.5f : 0.45f;
    }

    @NotNull
    public final String getActionText() {
        return this.actionText;
    }

    @NotNull
    public final String getAnimFileName() {
        return this.animFileName;
    }

    public final int getAnimHeight() {
        return this.animHeight;
    }

    public final int getAnimWidth() {
        return this.animWidth;
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final int getEmptyViewSizeType() {
        return this.emptyViewSizeType;
    }

    public final int getImageRes() {
        return this.imageRes;
    }

    public final int getRawAnimRes() {
        return this.rawAnimRes;
    }

    @NotNull
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    @NotNull
    public final String getTitleText() {
        return this.titleText;
    }

    public final void h(EffectiveAnimationView effectiveAnimationView, int i) {
        if (i > 0) {
            effectiveAnimationView.setAnimation(i);
        }
    }

    public final void i(EffectiveAnimationView effectiveAnimationView, String str) {
        if (str.length() > 0) {
            effectiveAnimationView.setAnimation(str);
        }
    }

    public final void j(TextView textView, String str) {
        textView.setText(str);
        textView.setVisibility(str == null || str.length() == 0 ? 8 : 0);
    }

    public final void k(EffectiveAnimationView effectiveAnimationView, int i) {
        if (i != 0) {
            effectiveAnimationView.setImageResource(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.autoPlay || getAnimView().getVisibility() == 4) {
            return;
        }
        getAnimView().u();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        int paddingTop = getPaddingTop() + a(getEmptyStateGroup().getMeasuredHeight());
        int measuredHeight = getEmptyStateGroup().getMeasuredHeight() + paddingTop;
        int measuredWidth = (getMeasuredWidth() - getEmptyStateGroup().getMeasuredWidth()) / 2;
        getEmptyStateGroup().layout(measuredWidth, paddingTop, getEmptyStateGroup().getMeasuredWidth() + measuredWidth, measuredHeight);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        getAnimView().setAnimSize(c(e(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec))));
        measureChild(getEmptyStateGroup(), widthMeasureSpec, heightMeasureSpec);
        if (mode != 1073741824) {
            heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(getEmptyStateGroup().getMeasuredHeight(), mode);
        }
        setMeasuredDimension(widthMeasureSpec, heightMeasureSpec);
    }

    public final void setActionText(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        j(getActionBt(), value);
        this.actionText = value;
    }

    public final void setAnimFileName(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, this.animFileName)) {
            return;
        }
        i(getAnimView(), value);
        this.animFileName = value;
    }

    public final void setAnimHeight(int i) {
        this.animHeight = i;
    }

    public final void setAnimRes(int resId) {
        h(getAnimView(), resId);
    }

    public final void setAnimWidth(int i) {
        this.animWidth = i;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setEmptyViewSizeType(int i) {
        if (i != this.emptyViewSizeType) {
            getAnimView().requestLayout();
            this.emptyViewSizeType = i;
        }
    }

    public final void setImageRes(int i) {
        if (i != this.imageRes) {
            k(getAnimView(), i);
            this.imageRes = i;
        }
    }

    public final void setOnButtonClickListener(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        getActionBt().setOnClickListener(onClickListener);
    }

    public final void setRawAnimRes(int i) {
        if (i != this.rawAnimRes) {
            h(getAnimView(), i);
            this.rawAnimRes = i;
        }
    }

    public final void setSubtitle(@StringRes int res) {
        TextView subTitle = getSubTitle();
        subTitle.setText(res);
        CharSequence text = subTitle.getText();
        subTitle.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }

    public final void setSubtitleText(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        j(getSubTitle(), value);
        this.subtitleText = value;
    }

    public final void setTitleText(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        j(getTitle(), value);
        this.titleText = value;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIEmptyStateView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIEmptyStateView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setActionText(@StringRes int res) {
        getActionBt().setText(res);
    }

    public final void setTitleText(@StringRes int res) {
        TextView title = getTitle();
        title.setText(res);
        CharSequence text = title.getText();
        title.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }

    public /* synthetic */ COUIEmptyStateView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIEmptyStateView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        this.actionText = "";
        this.titleText = "";
        this.subtitleText = "";
        this.rawAnimRes = -1;
        this.animFileName = "";
        this.imageRes = -1;
        int iD = d(this, R$dimen.coui_component_empty_anim_view_height_normal);
        this.defaultAnimHeight = iD;
        int iD2 = d(this, R$dimen.coui_component_empty_anim_view_width_normal);
        this.defaultAnimWidth = iD2;
        this.widthThresholdMedium = d(this, R$dimen.coui_component_width_threshold_medium);
        this.heightThresholdMedium = d(this, R$dimen.coui_component_height_threshold_medium);
        this.heightThresholdSmall = d(this, R$dimen.coui_component_height_threshold_small);
        this.emptyStateGroup = LazyKt.lazy(new Function0<LinearLayout>() { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$emptyStateGroup$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LinearLayout invoke() {
                View viewInflate = View.inflate(context, R$layout.coui_component_empty_state, null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
                return (LinearLayout) viewInflate;
            }
        });
        this.title = LazyKt.lazy(new Function0<TextView>() { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$title$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.empty_view_title);
            }
        });
        this.subTitle = LazyKt.lazy(new Function0<TextView>() { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$subTitle$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.empty_view_subtitle);
            }
        });
        this.actionBt = LazyKt.lazy(new Function0<TextView>() { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$actionBt$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.empty_view_action);
            }
        });
        this.animView = LazyKt.lazy(new Function0<EmptyStateAnimView>() { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$animView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final EmptyStateAnimView invoke() {
                return (EmptyStateAnimView) this.this$0.findViewById(R$id.empty_view_anim);
            }
        });
        setOverScrollMode(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(getEmptyStateGroup(), new LinearLayout.LayoutParams(-1, -2));
        ih2.b(getActionBt());
        getActionBt().setAccessibilityDelegate(new a());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIEmptyStateView, i, i2);
        this.autoPlay = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEmptyStateView_anim_autoPlay, false);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUIEmptyStateView_actionText);
        if (string == null) {
            string = "";
        } else {
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.styleable.CO…tionText) ?: EMPTY_STRING");
        }
        setActionText(string);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIEmptyStateView_titleText);
        if (string2 == null) {
            string2 = "";
        } else {
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.styleable.CO…itleText) ?: EMPTY_STRING");
        }
        setTitleText(string2);
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIEmptyStateView_subtitleText);
        if (string3 == null) {
            string3 = "";
        } else {
            Intrinsics.checkNotNullExpressionValue(string3, "getString(R.styleable.CO…itleText) ?: EMPTY_STRING");
        }
        setSubtitleText(string3);
        setRawAnimRes(typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIEmptyStateView_anim_rawRes, -1));
        String string4 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIEmptyStateView_anim_fileName);
        if (string4 != null) {
            Intrinsics.checkNotNullExpressionValue(string4, "getString(R.styleable.CO…fileName) ?: EMPTY_STRING");
            str = string4;
        }
        setAnimFileName(str);
        setImageRes(typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIEmptyStateView_android_src, -1));
        this.animHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEmptyStateView_animHeight, iD);
        this.animWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEmptyStateView_animWidth, iD2);
        setEmptyViewSizeType(typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIEmptyStateView_emptyViewSizeType, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}

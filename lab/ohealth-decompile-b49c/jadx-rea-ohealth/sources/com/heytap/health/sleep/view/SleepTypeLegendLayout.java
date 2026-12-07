package com.heytap.health.sleep.view;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0007\u0018\u0000 62\u00020\u0001:\u0001&B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u001b2\u0006\u0010 \u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0014\u0010!J\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010)R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010)R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010)R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010)¨\u00067"}, d2 = {"Lcom/heytap/health/sleep/view/SleepTypeLegendLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "changed", CmcdData.STREAM_TYPE_LIVE, "t", "r", "b", "onLayout", "(ZIIII)V", "containerWidth", "d", "(I)I", "", "Landroid/widget/TextView;", "labels", "columns", "c", "(ILjava/util/List;I)Z", "group", "(Landroid/view/ViewGroup;)Landroid/widget/TextView;", "e", "(II)I", "", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "horizontalSpacing", "j", "verticalSpacing", "k", "dotSize", "dotMarginEnd", CmcdData.OBJECT_TYPE_MANIFEST, "measureRowHeight", "n", "cachedKey", "o", "cachedColumns", TtmlNode.TAG_P, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepTypeLegendLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepTypeLegendLayout.kt\ncom/heytap/health/sleep/view/SleepTypeLegendLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1#2:195\n1869#3,2:196\n*S KotlinDebug\n*F\n+ 1 SleepTypeLegendLayout.kt\ncom/heytap/health/sleep/view/SleepTypeLegendLayout\n*L\n118#1:196,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepTypeLegendLayout extends ViewGroup {
    public static final int q = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public final int horizontalSpacing;

    /* renamed from: j, reason: from kotlin metadata */
    public final int verticalSpacing;

    /* renamed from: k, reason: from kotlin metadata */
    public final int dotSize;

    /* renamed from: l, reason: from kotlin metadata */
    public final int dotMarginEnd;

    /* renamed from: m, reason: from kotlin metadata */
    public int measureRowHeight;

    /* renamed from: n, reason: from kotlin metadata */
    public int cachedKey;

    /* renamed from: o, reason: from kotlin metadata */
    public int cachedColumns;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SleepTypeLegendLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int a(float value) {
        return (int) TypedValue.applyDimension(1, value, getResources().getDisplayMetrics());
    }

    public final TextView b(ViewGroup group) {
        TextView textViewB;
        int childCount = group.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = group.getChildAt(i);
            if (childAt instanceof TextView) {
                return (TextView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (textViewB = b((ViewGroup) childAt)) != null) {
                return textViewB;
            }
        }
        return null;
    }

    public final boolean c(int containerWidth, List<? extends TextView> labels, int columns) {
        if (labels.isEmpty()) {
            return false;
        }
        int iE = (e(containerWidth, columns) - this.dotSize) - this.dotMarginEnd;
        if (iE <= 0) {
            return true;
        }
        for (TextView textView : labels) {
            CharSequence text = textView.getText();
            if (text != null && text.length() != 0) {
                TextPaint textPaint = new TextPaint(textView.getPaint());
                if (textView.getAutoSizeMaxTextSize() > 0) {
                    textPaint.setTextSize(textView.getAutoSizeMaxTextSize());
                }
                StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(text, 0, text.length(), textPaint, iE).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(textView.getIncludeFontPadding()).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setBreakStrategy(0).setMaxLines(2).setEllipsize(TextUtils.TruncateAt.END).build();
                Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
                if (staticLayoutBuild.getLineCount() > 2 || staticLayoutBuild.getEllipsisCount(staticLayoutBuild.getLineCount() - 1) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int d(int containerWidth) {
        TextView textViewB;
        if (containerWidth <= 0) {
            return 4;
        }
        ArrayList arrayList = new ArrayList(getChildCount());
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                i++;
                if ((childAt instanceof ViewGroup) && (textViewB = b((ViewGroup) childAt)) != null) {
                    arrayList.add(textViewB);
                }
            }
        }
        if (i == 0) {
            return 4;
        }
        int iHashCode = (containerWidth * 31) + i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i3 = iHashCode * 31;
            CharSequence text = ((TextView) it.next()).getText();
            iHashCode = i3 + (text != null ? text.hashCode() : 0);
        }
        if (iHashCode == this.cachedKey) {
            return this.cachedColumns;
        }
        this.cachedKey = iHashCode;
        int iCoerceIn = RangesKt.coerceIn(i, 1, 4);
        while (iCoerceIn > 2 && c(containerWidth, arrayList, iCoerceIn)) {
            iCoerceIn--;
        }
        this.cachedColumns = iCoerceIn;
        return iCoerceIn;
    }

    public final int e(int containerWidth, int columns) {
        return RangesKt.coerceAtLeast((containerWidth - (this.horizontalSpacing * (columns - 1))) / columns, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        int i = this.cachedColumns;
        int iE = e(RangesKt.coerceAtLeast((getWidth() - getPaddingLeft()) - getPaddingRight(), 0), i);
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                int i4 = i2 % i;
                int paddingTop = getPaddingTop();
                int i5 = this.measureRowHeight;
                int i6 = paddingTop + ((i2 / i) * (this.verticalSpacing + i5));
                int measuredHeight = (i5 - childAt.getMeasuredHeight()) / 2;
                int width = z ? ((getWidth() - getPaddingRight()) - (i4 * (this.horizontalSpacing + iE))) - iE : getPaddingLeft() + (i4 * (this.horizontalSpacing + iE));
                if (i != 2) {
                    width += (iE - childAt.getMeasuredWidth()) / 2;
                } else if (z) {
                    width = (width + iE) - childAt.getMeasuredWidth();
                }
                int i7 = i6 + measuredHeight;
                childAt.layout(width, i7, childAt.getMeasuredWidth() + width, childAt.getMeasuredHeight() + i7);
                i2++;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int iCoerceAtLeast = RangesKt.coerceAtLeast((size - getPaddingLeft()) - getPaddingRight(), 0);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(e(iCoerceAtLeast, d(iCoerceAtLeast)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int childCount = getChildCount();
        int iMax = 0;
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                i++;
            }
        }
        this.measureRowHeight = iMax;
        int iCeil = i == 0 ? 0 : (int) Math.ceil(i / r2);
        setMeasuredDimension(size, View.resolveSize((iCeil != 0 ? (iMax * iCeil) + ((iCeil - 1) * this.verticalSpacing) : 0) + getPaddingTop() + getPaddingBottom(), heightMeasureSpec));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SleepTypeLegendLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SleepTypeLegendLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SleepTypeLegendLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.horizontalSpacing = a(5.0f);
        this.verticalSpacing = a(4.0f);
        this.dotSize = a(6.0f);
        this.dotMarginEnd = a(5.0f);
        this.cachedKey = Integer.MIN_VALUE;
        this.cachedColumns = 4;
    }
}

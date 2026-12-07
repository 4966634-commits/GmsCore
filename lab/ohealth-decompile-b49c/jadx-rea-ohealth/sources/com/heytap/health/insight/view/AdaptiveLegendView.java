package com.heytap.health.insight.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.insight.view.AdaptiveLegendView;
import com.oplus.aiunit.vision.LegendPair;
import com.oplus.aiunit.vision.LegendWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\t*\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\t*\u00020&H\u0002¢\u0006\u0004\b)\u0010(J\u0013\u0010*\u001a\u00020\t*\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010+R\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010/R\u0014\u00102\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00104\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010/¨\u0006:"}, d2 = {"Lcom/heytap/health/insight/view/AdaptiveLegendView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getLineHeight", "()I", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "", "Lcom/oplus/aiunit/vision/ata;", "legendList", "setLegendPairList", "(Ljava/util/List;)V", "", "leftOffset", "Lcom/oplus/aiunit/vision/bta;", "legend", "c", "(Landroid/graphics/Canvas;FLcom/oplus/aiunit/vision/bta;)V", "rowNum", "g", "(I)I", "top", "f", "(F)F", "e", "(Ljava/util/List;)I", "d", "(Lcom/oplus/aiunit/vision/ata;)F", "", "j", "(Ljava/lang/String;)I", CmcdData.STREAMING_FORMAT_HLS, "b", "(F)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "legendPairList", "I", "lineSpacing", "k", "legendSpacing", CmcdData.STREAM_TYPE_LIVE, "textImageSpacing", "Landroid/graphics/Paint;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/graphics/Paint;", "textPaint", "n", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdaptiveLegendView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdaptiveLegendView.kt\ncom/heytap/health/insight/view/AdaptiveLegendView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
/* loaded from: classes10.dex */
public final class AdaptiveLegendView extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<LegendWrapper> legendPairList;

    /* renamed from: j, reason: from kotlin metadata */
    public final int lineSpacing;

    /* renamed from: k, reason: from kotlin metadata */
    public final int legendSpacing;

    /* renamed from: l, reason: from kotlin metadata */
    public final int textImageSpacing;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Paint textPaint;

    /* renamed from: n, reason: from kotlin metadata */
    public int rowNum;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptiveLegendView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.legendPairList = CollectionsKt.emptyList();
        this.lineSpacing = b(3.0f);
        this.legendSpacing = b(20.0f);
        this.textImageSpacing = b(4.0f);
        Paint paint = new Paint();
        this.textPaint = paint;
        paint.setTextSize(b(10.0f));
        paint.setColor(Color.parseColor("#99000000"));
    }

    private final int getLineHeight() {
        return h(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
    }

    public static final void i(AdaptiveLegendView adaptiveLegendView, List list) {
        adaptiveLegendView.rowNum = adaptiveLegendView.e(list);
        adaptiveLegendView.setLayoutParams(new LinearLayout.LayoutParams(adaptiveLegendView.getWidth(), adaptiveLegendView.g(adaptiveLegendView.rowNum)));
    }

    public final int b(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void c(Canvas canvas, float leftOffset, LegendWrapper legend) {
        float width = legend.getWidth() + leftOffset;
        float rowNum = legend.getRowNum() * (getLineHeight() + this.lineSpacing);
        Drawable drawable = legend.getLegend().getDrawable();
        if (drawable != null) {
            float lineHeight = ((getLineHeight() - drawable.getIntrinsicHeight()) / 2) + rowNum;
            drawable.setBounds(new Rect((int) width, (int) lineHeight, (int) (width + drawable.getIntrinsicWidth()), (int) (lineHeight + drawable.getIntrinsicHeight())));
            drawable.draw(canvas);
        }
        canvas.save();
        canvas.translate((drawable != null ? drawable.getIntrinsicWidth() : 0.0f) + this.textImageSpacing, 0.0f);
        canvas.drawText(legend.getLegend().getText(), leftOffset + legend.getWidth(), f(rowNum), this.textPaint);
        canvas.restore();
    }

    public final float d(LegendPair legend) {
        return (legend.getDrawable() != null ? r0.getIntrinsicWidth() : 0.0f) + this.textImageSpacing + j(legend.getText());
    }

    public final int e(List<LegendPair> legendList) {
        ArrayList arrayList = new ArrayList();
        int size = legendList.size();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            float fD = d(legendList.get(i3));
            if (i2 + fD >= getWidth()) {
                i++;
                i2 = 0;
            }
            arrayList.add(new LegendWrapper(legendList.get(i3), i, i2));
            i2 = i2 + ((int) fD) + this.legendSpacing;
        }
        this.legendPairList = arrayList;
        return i + 1;
    }

    public final float f(float top) {
        return (top + getLineHeight()) - this.textPaint.getFontMetrics().descent;
    }

    public final int g(int rowNum) {
        return (RangesKt.coerceAtLeast(rowNum - 1, 0) * this.lineSpacing) + (rowNum * h(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS));
    }

    public final int h(String str) {
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        return (int) (fontMetrics.bottom - fontMetrics.top);
    }

    public final int j(String str) {
        return (int) this.textPaint.measureText(str);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        float width;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.rowNum == 1) {
            Iterator<T> it = this.legendPairList.iterator();
            int iD = 0;
            while (it.hasNext()) {
                iD += (int) d(((LegendWrapper) it.next()).getLegend());
            }
            width = (getWidth() - (iD + ((this.legendPairList.size() - 1) * this.legendSpacing))) / 2;
        } else {
            width = 0.0f;
        }
        int size = this.legendPairList.size();
        for (int i = 0; i < size; i++) {
            c(canvas, width, this.legendPairList.get(i));
        }
    }

    public final void setLegendPairList(@NotNull final List<LegendPair> legendList) {
        Intrinsics.checkNotNullParameter(legendList, "legendList");
        post(new Runnable() { // from class: com.oplus.aiunit.vision.gu
            @Override // java.lang.Runnable
            public final void run() {
                AdaptiveLegendView.i(this.i, legendList);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptiveLegendView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.legendPairList = CollectionsKt.emptyList();
        this.lineSpacing = b(3.0f);
        this.legendSpacing = b(20.0f);
        this.textImageSpacing = b(4.0f);
        Paint paint = new Paint();
        this.textPaint = paint;
        paint.setTextSize(b(10.0f));
        paint.setColor(Color.parseColor("#99000000"));
    }
}

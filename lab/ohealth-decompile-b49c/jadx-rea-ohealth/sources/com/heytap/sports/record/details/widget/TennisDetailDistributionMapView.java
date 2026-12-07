package com.heytap.sports.record.details.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.platform.account.webview.constant.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/heytap/sports/record/details/widget/TennisDetailDistributionMapView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "dataArr", "", Constants.JsbConstants.METHOD_REFRESH, "", "c", "(Ljava/util/List;Z)V", "colors", "b", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "colorArr", "j", "Landroid/graphics/Paint;", "k", "Landroid/graphics/Paint;", "mPaint", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTennisDetailDistributionMapView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TennisDetailDistributionMapView.kt\ncom/heytap/sports/record/details/widget/TennisDetailDistributionMapView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1869#2,2:118\n*S KotlinDebug\n*F\n+ 1 TennisDetailDistributionMapView.kt\ncom/heytap/sports/record/details/widget/TennisDetailDistributionMapView\n*L\n69#1:118,2\n*E\n"})
/* loaded from: classes7.dex */
public final class TennisDetailDistributionMapView extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<Integer> colorArr;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<Integer> dataArr;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Paint mPaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TennisDetailDistributionMapView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArr = CollectionsKt.listOf((Object[]) new Integer[]{-14037656, -7940066, -14259211, -14758451, -15602});
        this.dataArr = CollectionsKt.listOf((Object[]) new Integer[]{34, 12, 8, 9, 10});
        this.mPaint = new Paint();
        a();
    }

    public final void a() {
        this.mPaint.setAntiAlias(true);
        this.mPaint.setPathEffect(new CornerPathEffect(8.0f));
    }

    public final void b(@NotNull List<Integer> colors, boolean refresh) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.colorArr = colors;
        if (refresh) {
            invalidate();
        }
    }

    public final void c(@NotNull List<Integer> dataArr, boolean refresh) {
        Intrinsics.checkNotNullParameter(dataArr, "dataArr");
        this.dataArr = dataArr;
        if (refresh) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        int i;
        Canvas canvas2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.colorArr.isEmpty()) {
            this.colorArr = CollectionsKt.listOf(2739560);
        }
        int i2 = 0;
        if (this.dataArr.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = this.dataArr.iterator();
            i = 0;
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue > 0) {
                    i += iIntValue;
                }
            }
        }
        canvas.save();
        canvas.clipRect(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom());
        if (i <= 0) {
            this.mPaint.setColor(this.colorArr.get(0).intValue());
            this.mPaint.setStyle(Paint.Style.STROKE);
            canvas.drawRect(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom(), this.mPaint);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.mPaint.setStyle(Paint.Style.FILL);
            float paddingStart = getPaddingStart();
            int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
            Iterator<T> it2 = this.dataArr.iterator();
            while (it2.hasNext()) {
                int i3 = i2 + 1;
                int iIntValue2 = ((Number) it2.next()).intValue();
                if (iIntValue2 > 0) {
                    float f = paddingStart + (width * (iIntValue2 / i));
                    canvas2.save();
                    canvas2.clipRect(paddingStart, getPaddingTop(), f, getHeight() - getPaddingBottom());
                    Paint paint = this.mPaint;
                    List<Integer> list = this.colorArr;
                    paint.setColor(list.get(i2 % list.size()).intValue());
                    canvas2.drawRect(getPaddingStart(), getPaddingTop(), getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom(), this.mPaint);
                    canvas2.restore();
                    i2 = i3;
                    paddingStart = f;
                } else {
                    i2 = i3;
                }
            }
        }
        canvas2.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TennisDetailDistributionMapView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArr = CollectionsKt.listOf((Object[]) new Integer[]{-14037656, -7940066, -14259211, -14758451, -15602});
        this.dataArr = CollectionsKt.listOf((Object[]) new Integer[]{34, 12, 8, 9, 10});
        this.mPaint = new Paint();
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TennisDetailDistributionMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArr = CollectionsKt.listOf((Object[]) new Integer[]{-14037656, -7940066, -14259211, -14758451, -15602});
        this.dataArr = CollectionsKt.listOf((Object[]) new Integer[]{34, 12, 8, 9, 10});
        this.mPaint = new Paint();
        a();
    }
}

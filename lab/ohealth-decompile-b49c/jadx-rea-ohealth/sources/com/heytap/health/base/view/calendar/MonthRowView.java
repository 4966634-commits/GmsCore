package com.heytap.health.base.view.calendar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ScrollView;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.calendar.a;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.km2;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001d\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001fR\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/heytap/health/base/view/calendar/MonthRowView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/km2;", "monthViewAdapter", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/km2;)V", "Ljava/time/LocalDate;", "date", "month", "", "b", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/km2;", "j", "Z", "isHeaderView", "setHeaderView", "(Z)V", "", "Lcom/heytap/health/base/view/calendar/a;", "k", "[Lcom/heytap/health/base/view/calendar/a;", "dayViews", "Landroid/graphics/Rect;", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/Rect;", "getBounds", "()Landroid/graphics/Rect;", "bounds", CmcdData.OBJECT_TYPE_MANIFEST, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMonthRowView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonthRowView.kt\ncom/heytap/health/base/view/calendar/MonthRowView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,111:1\n13537#2,3:112\n*S KotlinDebug\n*F\n+ 1 MonthRowView.kt\ncom/heytap/health/base/view/calendar/MonthRowView\n*L\n52#1:112,3\n*E\n"})
/* loaded from: classes8.dex */
public final class MonthRowView extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final km2 monthViewAdapter;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isHeaderView;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public a[] dayViews;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Rect bounds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonthRowView(@NotNull Context context, @NotNull km2 monthViewAdapter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(monthViewAdapter, "monthViewAdapter");
        this.monthViewAdapter = monthViewAdapter;
        a[] aVarArr = new a[7];
        for (int i = 0; i < 7; i++) {
            aVarArr[i] = this.monthViewAdapter.c(this);
        }
        this.dayViews = aVarArr;
        this.bounds = new Rect(0, 0, 0, 0);
    }

    public final boolean a() {
        for (ViewParent parent = getParent(); parent != null && (parent instanceof ViewGroup); parent = ((ViewGroup) parent).getParent()) {
            if ((parent instanceof RecyclerView) || (parent instanceof ScrollView)) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup instanceof RecyclerView) {
                    return ((RecyclerView) parent).getScrollState() != 0;
                }
                boolean z = viewGroup instanceof ScrollView;
                return false;
            }
        }
        return false;
    }

    public final void b(@NotNull LocalDate date, @NotNull LocalDate month) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(month, "month");
        for (a aVar : this.dayViews) {
            aVar.r(date);
            aVar.t(date.getMonthValue() == month.getMonthValue() ? 0 : 4);
            this.monthViewAdapter.d(aVar, date);
            date = date.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(date, "plusDays(...)");
        }
        invalidate();
    }

    @NotNull
    public final Rect getBounds() {
        return this.bounds;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int bottom = ((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom();
        int right = ((getRight() - getLeft()) - getPaddingStart()) - getPaddingEnd();
        a[] aVarArr = this.dayViews;
        int length = right / aVarArr.length;
        int length2 = aVarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length2) {
            a aVar = aVarArr[i];
            int i3 = i2 + 1;
            MonthRowView monthRowView = this;
            Canvas canvas2 = canvas;
            aVar.p(canvas2, monthRowView, (i2 * length) + 0.0f + this.getPaddingStart(), 0.0f + this.getPaddingTop(), (i3 * length) + 0.0f + this.getPaddingStart(), 0.0f + bottom + this.getPaddingTop());
            if (aVar.getVisibility() == 0) {
                aVar.c();
            }
            i++;
            canvas = canvas2;
            this = monthRowView;
            i2 = i3;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent event) {
        if (event == null) {
            return super.onTouchEvent(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            return true;
        }
        if (actionMasked != 1) {
            return super.onTouchEvent(event);
        }
        if (a()) {
            f2b.o("MonthRowView", "onTouchEvent is in scroll, do nothing");
            return false;
        }
        float x = event.getX();
        float y = event.getY();
        for (a aVar : this.dayViews) {
            if (aVar.getVisibility() == 0 && aVar.q(x, y)) {
                f2b.o("MonthRowView", "onTouchEvent onClickDate:" + aVar.getDate());
                a.c onClickDayListener = aVar.getOnClickDayListener();
                if (onClickDayListener != null) {
                    onClickDayListener.a(aVar.getDate());
                }
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setHeaderView(boolean z) {
        this.isHeaderView = z;
    }
}

package com.heytap.health.base.view.calendar;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.calendar.a;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.o96;
import com.oplus.aiunit.vision.z45;
import java.time.DayOfWeek;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u0000 62\u00020\u0001:\u0001\u001eB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0016\u0010-\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010,R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/heytap/health/base/view/calendar/FixedMonthView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/km2;", "monthViewAdapter", "", "fixedTotalHeight", "mondayFirst", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/km2;ZZ)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "Ljava/time/LocalDate;", "date", "e", "(Ljava/time/LocalDate;)V", "setSelectedDay", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "Lcom/heytap/health/base/view/calendar/a;", "getDayViews", "()[Lcom/heytap/health/base/view/calendar/a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)I", "weekDay", "c", "(I)I", "b", "d", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/km2;", "j", "Z", "k", CmcdData.STREAM_TYPE_LIVE, "Ljava/time/LocalDate;", "firstDateOfMonth", CmcdData.OBJECT_TYPE_MANIFEST, "I", "rowNum", "n", "selectedDate", "o", "[Lcom/heytap/health/base/view/calendar/a;", "dayViews", TtmlNode.TAG_P, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFixedMonthView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FixedMonthView.kt\ncom/heytap/health/base/view/calendar/FixedMonthView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n13537#2,3:207\n13472#2,2:211\n1#3:210\n*S KotlinDebug\n*F\n+ 1 FixedMonthView.kt\ncom/heytap/health/base/view/calendar/FixedMonthView\n*L\n92#1:207,3\n121#1:211,2\n*E\n"})
/* loaded from: classes8.dex */
public final class FixedMonthView extends View {
    public static final int q = o96.a(36.0f);
    public static final int r = o96.a(30.0f);
    public static final int s = o96.a(4.0f);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final km2 monthViewAdapter;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean fixedTotalHeight;

    /* renamed from: k, reason: from kotlin metadata */
    public final boolean mondayFirst;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public LocalDate firstDateOfMonth;

    /* renamed from: m, reason: from kotlin metadata */
    public int rowNum;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public LocalDate selectedDate;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public a[] dayViews;

    public /* synthetic */ FixedMonthView(Context context, km2 km2Var, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, km2Var, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2);
    }

    public final int a(LocalDate date) {
        LocalDate localDateO = z45.o(date);
        LocalDate localDateG = z45.g(date);
        return ((z45.d(localDateO, localDateG) + c(z45.A(localDateO))) + b(z45.A(localDateG))) / 7;
    }

    public final int b(int weekDay) {
        if (this.mondayFirst) {
            return 7 - weekDay;
        }
        if (weekDay > DayOfWeek.SATURDAY.getValue()) {
            return 6;
        }
        return 6 - weekDay;
    }

    public final int c(int weekDay) {
        if (this.mondayFirst) {
            return weekDay - 1;
        }
        if (weekDay > DayOfWeek.SATURDAY.getValue()) {
            return 0;
        }
        return weekDay;
    }

    public final boolean d() {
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

    public final void e(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDateO = z45.o(date);
        this.firstDateOfMonth = localDateO;
        int i = this.rowNum;
        this.rowNum = a(localDateO);
        LocalDate localDateK = this.mondayFirst ? z45.k(date) : z45.B(date);
        a[] aVarArr = this.dayViews;
        int length = aVarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            a aVar = aVarArr[i2];
            int i4 = i3 + 1;
            LocalDate localDatePlusDays = localDateK.plusDays(i3);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            aVar.r(localDatePlusDays);
            aVar.t(!z45.j(aVar.getDate(), date) ? 4 : 0);
            if (aVar.getVisibility() == 0) {
                this.monthViewAdapter.d(aVar, aVar.getDate());
            }
            i2++;
            i3 = i4;
        }
        if (!this.fixedTotalHeight && i != this.rowNum) {
            setLayoutParams(new LinearLayout.LayoutParams(-1, this.rowNum * (q + r)));
        }
        invalidate();
    }

    @NotNull
    public final a[] getDayViews() {
        return this.dayViews;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float height = getHeight() / this.rowNum;
        int i = q;
        int i2 = r;
        float f = (height / (i + i2)) * (i + i2);
        int width = getWidth();
        int i3 = s;
        int i4 = (width - (i3 * 2)) / 7;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            a[] aVarArr = this.dayViews;
            if (i5 >= aVarArr.length) {
                return;
            }
            if (i5 % 7 == 0 && aVarArr[i5].getVisibility() == 4) {
                int i7 = i5 + 7;
                if (this.dayViews[i5 + 6].getVisibility() == 4) {
                    i5 = i7;
                }
            }
            a aVar = this.dayViews[i5];
            int i8 = q;
            float f2 = ((i6 / 7) * f) + ((f - i8) / 2.0f);
            float f3 = ((i6 % 7) * i4) + i3;
            aVar.p(canvas, this, f3, f2, f3 + i4, f2 + i8);
            aVar.c();
            i5++;
            i6++;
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
        if (d()) {
            return false;
        }
        float x = event.getX();
        float y = event.getY();
        for (a aVar : this.dayViews) {
            if (aVar.getVisibility() == 0 && aVar.q(x, y)) {
                f2b.o("FixedMonthView", "onTouchEvent onClickDate:" + aVar.getDate());
                a.c onClickDayListener = aVar.getOnClickDayListener();
                if (onClickDayListener != null) {
                    onClickDayListener.a(aVar.getDate());
                }
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setSelectedDay(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate date2 = ((a) ArraysKt.first(this.dayViews)).getDate();
        LocalDate date3 = ((a) ArraysKt.last(this.dayViews)).getDate();
        f2b.o("FixedMonthView", "setSelectedDay:" + date + ", lastSelectDay:" + this.selectedDate + ", dayViewFirst:" + date2 + ", dayLast:" + date3);
        if (z45.i(date, date2, date3)) {
            LocalDate localDate = this.selectedDate;
            LocalDate localDate2 = null;
            if (localDate != null) {
                if (!z45.i(localDate, date2, date3)) {
                    localDate = null;
                }
                localDate2 = localDate;
            }
            this.selectedDate = localDate2;
            if (Intrinsics.areEqual(localDate2, date)) {
                f2b.o("FixedMonthView", "date equals with last, do nothing");
                return;
            }
            this.selectedDate = date;
            if (date != null) {
                for (a aVar : this.dayViews) {
                    aVar.s(Intrinsics.areEqual(aVar.getDate(), date));
                }
            }
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedMonthView(@NotNull Context context, @NotNull km2 monthViewAdapter, boolean z, boolean z2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(monthViewAdapter, "monthViewAdapter");
        this.monthViewAdapter = monthViewAdapter;
        this.fixedTotalHeight = z;
        this.mondayFirst = z2;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.firstDateOfMonth = localDateNow;
        this.rowNum = 5;
        a[] aVarArr = new a[42];
        for (int i = 0; i < 42; i++) {
            aVarArr[i] = this.monthViewAdapter.c(this);
        }
        this.dayViews = aVarArr;
        LocalDate localDateNow2 = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
        e(localDateNow2);
    }
}

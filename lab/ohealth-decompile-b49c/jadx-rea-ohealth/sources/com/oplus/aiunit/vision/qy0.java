package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.core.widget.NestedScrollView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.qy0;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ,2\u00020\u0001:\u0002%,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0003J\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\"\u0010\u000bJ\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010\u0003R(\u0010+\u001a\b\u0018\u00010$R\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/qy0;", "", "<init>", "()V", "", "n", CmcdData.OBJECT_TYPE_MANIFEST, "j", "", "position1", "f", "(I)V", "Landroidx/core/widget/NestedScrollView;", "scrollView", "Landroid/view/View$OnScrollChangeListener;", "defaultListener", "d", "(Landroidx/core/widget/NestedScrollView;Landroid/view/View$OnScrollChangeListener;)V", "e", "chartTimeUnit", "", "supportWarning", "o", "(IZ)V", TtmlNode.ANNOTATION_POSITION_BEFORE, "", "text", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ZLjava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "Ljava/time/LocalDate;", "date", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/time/LocalDate;)V", "g", "k", "Lcom/oplus/aiunit/vision/qy0$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/qy0$b;", "c", "()Lcom/oplus/aiunit/vision/qy0$b;", "setDayCardElementShow", "(Lcom/oplus/aiunit/vision/qy0$b;)V", "dayCardElementShow", "b", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class qy0 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<qy0> c = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.py0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return qy0.p();
        }
    });

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public b dayCardElementShow;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/qy0$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qy0;", "track$delegate", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/qy0;", "track", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.qy0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final qy0 a() {
            return (qy0) qy0.c.getValue();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R0\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/qy0$b;", "", "Landroidx/core/widget/NestedScrollView;", "scrollView", "Landroid/view/View$OnScrollChangeListener;", "defaultListener", "<init>", "(Lcom/oplus/aiunit/vision/qy0;Landroidx/core/widget/NestedScrollView;Landroid/view/View$OnScrollChangeListener;)V", "", "e", "()V", "c", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/core/widget/NestedScrollView;", "getScrollView", "()Landroidx/core/widget/NestedScrollView;", "b", "Landroid/view/View$OnScrollChangeListener;", "Ljava/util/HashMap;", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/pqc$a;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "viewTrackMap", "", "Ljava/util/Set;", "showViewSet", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBOTrackUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BOTrackUtil.kt\ncom/heytap/health/bloodoxygen/util/BOTrackUtil$DayCardElementShow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,233:1\n1878#2,3:234\n1869#2,2:237\n*S KotlinDebug\n*F\n+ 1 BOTrackUtil.kt\ncom/heytap/health/bloodoxygen/util/BOTrackUtil$DayCardElementShow\n*L\n84#1:234,3\n112#1:237,2\n*E\n"})
    public final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final NestedScrollView scrollView;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final View.OnScrollChangeListener defaultListener;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final HashMap<View, pqc.a> viewTrackMap;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Set<View> showViewSet;
        public final /* synthetic */ qy0 e;

        public b(@NotNull qy0 qy0Var, @Nullable NestedScrollView scrollView, View.OnScrollChangeListener onScrollChangeListener) {
            Intrinsics.checkNotNullParameter(scrollView, "scrollView");
            this.e = qy0Var;
            this.scrollView = scrollView;
            this.defaultListener = onScrollChangeListener;
            this.viewTrackMap = new HashMap<>();
            this.showViewSet = new LinkedHashSet();
            int i = 0;
            for (Object obj : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Integer.valueOf(com.heytap.health.bloodoxygen.R$id.view_blood_vp), "范围"), TuplesKt.to(Integer.valueOf(com.heytap.health.bloodoxygen.R$id.spo2_pop_about), "关于血氧"), TuplesKt.to(Integer.valueOf(com.heytap.health.bloodoxygen.R$id.spo2_warning_hint_pop), "为什么血氧值小于90%"), TuplesKt.to(Integer.valueOf(com.heytap.health.bloodoxygen.R$id.spo2_detail_view), "血氧详情"), TuplesKt.to(Integer.valueOf(com.heytap.health.bloodoxygen.R$id.spo2_warning_view), "血氧预警"), TuplesKt.to(Integer.valueOf(com.heytap.health.bloodoxygen.R$id.spo2_record_view), "单次测量记录")})) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                this.viewTrackMap.put(this.scrollView.findViewById(((Number) pair.getFirst()).intValue()), pqc.d().a("moduleid", 2).a("position1", 1).a("position2", Integer.valueOf(i2)).a("element", pair.getSecond()));
                i = i2;
            }
            this.scrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.ry0
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i3, int i4, int i5, int i6) {
                    qy0.b.b(this.a, view, i3, i4, i5, i6);
                }
            });
        }

        public static final void b(b bVar, View view, int i, int i2, int i3, int i4) {
            bVar.c();
            View.OnScrollChangeListener onScrollChangeListener = bVar.defaultListener;
            if (onScrollChangeListener != null) {
                onScrollChangeListener.onScrollChange(view, i, i2, i3, i4);
            }
        }

        public final void c() {
            Rect rect = new Rect();
            this.scrollView.getHitRect(rect);
            Set<View> setKeySet = this.viewTrackMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (View view : setKeySet) {
                if (!view.getLocalVisibleRect(rect)) {
                    this.showViewSet.remove(view);
                } else if (!this.showViewSet.contains(view)) {
                    pqc.a aVar = this.viewTrackMap.get(view);
                    if (aVar != null) {
                        aVar.b();
                    }
                    Set<View> set = this.showViewSet;
                    Intrinsics.checkNotNull(view);
                    set.add(view);
                }
            }
        }

        public final void d() {
            this.viewTrackMap.clear();
            this.showViewSet.clear();
        }

        public final void e() {
            this.showViewSet.clear();
        }
    }

    public static final qy0 p() {
        return new qy0();
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final b getDayCardElementShow() {
        return this.dayCardElementShow;
    }

    public final void d(@NotNull NestedScrollView scrollView, @Nullable View.OnScrollChangeListener defaultListener) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        if (this.dayCardElementShow == null) {
            this.dayCardElementShow = new b(this, scrollView, defaultListener);
        }
    }

    public final void e() {
        b bVar = this.dayCardElementShow;
        if (bVar != null) {
            Intrinsics.checkNotNull(bVar);
            bVar.d();
            this.dayCardElementShow = null;
        }
    }

    public final void f(int position1) {
        pqc.a aVarA = pqc.a();
        aVarA.a("moduleid", 2);
        aVarA.a("position1", Integer.valueOf(position1));
        aVarA.b();
    }

    public final void g(int position1) {
        pqc.a().a("moduleid", 4).a("position1", Integer.valueOf(position1)).b();
    }

    public final void h(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        if (ny0.INSTANCE.a().isEqual(date)) {
            pqc.d().a("moduleid", 3).a("position1", 3).a("position2", 1).b();
        } else {
            pqc.d().a("moduleid", 3).a("position1", 3).a("position2", 2).a("element", date.toString()).b();
        }
    }

    public final void i(boolean before, @NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        pqc.a().a("moduleid", 3).a("position1", Integer.valueOf(before ? 1 : 2)).a("element", text).b();
    }

    public final void j() {
        pqc.a().a("moduleid", 1).a("position1", 1).b();
    }

    public final void k() {
        pqc.a().a("moduleid", 5).a("position1", 1).b();
    }

    public final void l() {
        pqc.d().a("moduleid", 3).a("position1", 3).a("position2", -1).b();
    }

    public final void m() {
        pqc.d().a("moduleid", -1).b();
    }

    public final void n() {
        pqc.d().a("moduleid", -1).b();
    }

    public final void o(@IntRange(from = 0, to = 2) int chartTimeUnit, boolean supportWarning) {
        pqc.a aVarD = pqc.d();
        aVarD.a("moduleid", 2);
        int i = chartTimeUnit + 2;
        aVarD.a("position1", Integer.valueOf(i));
        aVarD.a("position2", 1);
        aVarD.a("element", "范围");
        aVarD.b();
        if (supportWarning) {
            pqc.a aVarD2 = pqc.d();
            aVarD2.a("moduleid", 2);
            aVarD2.a("position1", Integer.valueOf(i));
            aVarD2.a("position2", 2);
            aVarD2.a("element", "血氧预警");
            aVarD2.b();
        }
    }
}

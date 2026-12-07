package com.heytap.health.devicelog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.health.devicelog.ProblemPicker;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.w0h;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\f\u001a\u00020\u0007*\u00020\u00072\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R)\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00140\u00148\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dRR\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\"2\u001a\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00100\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/heytap/health/devicelog/ProblemPicker;", "Landroid/widget/LinearLayout;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/coui/appcompat/picker/COUINumberPicker;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "picker", CmcdData.STREAM_TYPE_LIVE, "(Lcom/coui/appcompat/picker/COUINumberPicker;Lkotlin/jvm/functions/Function1;)Lcom/coui/appcompat/picker/COUINumberPicker;", "", "type", "model", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;)V", "", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/Map;", "getCategoryMap", "()Ljava/util/Map;", "categoryMap", "j", "Ljava/util/List;", "getTypes", "()Ljava/util/List;", "types", "k", "getModels", "models", "Lkotlin/Function2;", "value", "Lkotlin/jvm/functions/Function2;", "getListener", "()Lkotlin/jvm/functions/Function2;", "setListener", "(Lkotlin/jvm/functions/Function2;)V", "listener", "", "I", "getTypeIndex", "()I", "setTypeIndex", "(I)V", "typeIndex", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ProblemPicker extends LinearLayout implements ViewDsl {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Map<String, List<String>> categoryMap;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<String> types;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<List<String>> models;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Function2<? super String, ? super String, Unit> listener;

    /* renamed from: m, reason: from kotlin metadata */
    public int typeIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProblemPicker(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, List<String>> mapMapOf = MapsKt.mapOf(TuplesKt.to("稳定性", CollectionsKt.listOf((Object[]) new String[]{"小核异常", "卡顿", "死机", "耗电", "系统升级", "其他"})), TuplesKt.to("连接", CollectionsKt.listOf((Object[]) new String[]{"蓝牙", "WIFI", "配对", "通话", "其他"})), TuplesKt.to("运动", CollectionsKt.listOf((Object[]) new String[]{"运动自识别", "AI运动教练", "轨迹", "海拔", "其他"})), TuplesKt.to("健康", CollectionsKt.listOf((Object[]) new String[]{"睡眠", "心率", "身心状态", "每日活动", "其他"})), TuplesKt.to("应用", CollectionsKt.listOf((Object[]) new String[]{"表盘", "通知", "闹钟", "天气", "eSIM", "应用", "其他"})), TuplesKt.to("底软", CollectionsKt.listOf((Object[]) new String[]{"NFC", "音频", "充电", "其他"})), TuplesKt.to("硬件", CollectionsKt.listOf((Object[]) new String[]{"屏幕", "外壳", "表带", "其他"})), TuplesKt.to("其他", CollectionsKt.listOf("其他")));
        this.categoryMap = mapMapOf;
        this.types = CollectionsKt.toList(mapMapOf.keySet());
        this.models = CollectionsKt.toList(mapMapOf.values());
        ViewDsl.o3(this, this, w0h.b(16.0f), 0, 2, null);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        addView(l(new COUINumberPicker(context), new Function1() { // from class: com.oplus.aiunit.vision.zye
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProblemPicker.j(objectRef, this, (COUINumberPicker) obj);
            }
        }));
        addView(l(new COUINumberPicker(context), new Function1() { // from class: com.oplus.aiunit.vision.aze
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProblemPicker.k(this.i, objectRef, (COUINumberPicker) obj);
            }
        }));
    }

    public static String a(Ref.ObjectRef objectRef, int i) {
        return (String) ((List) objectRef.element).get(i);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Object] */
    public static void d(ProblemPicker problemPicker, final Ref.ObjectRef objectRef, COUINumberPicker cOUINumberPicker, COUINumberPicker cOUINumberPicker2, int i, int i2) {
        problemPicker.typeIndex = i2;
        objectRef.element = problemPicker.models.get(i2);
        cOUINumberPicker.setMaxValue(((List) r3).size() - 1);
        cOUINumberPicker.setValue(0);
        cOUINumberPicker.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.hze
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i3) {
                return ProblemPicker.a(objectRef, i3);
            }
        });
        cOUINumberPicker.invalidate();
        Function2<? super String, ? super String, Unit> function2 = problemPicker.listener;
        if (function2 != null) {
            function2.invoke(problemPicker.types.get(i2), ((List) objectRef.element).get(0));
        }
    }

    public static Unit e(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static void f(ProblemPicker problemPicker, Ref.ObjectRef objectRef, COUINumberPicker cOUINumberPicker, int i, int i2) {
        Function2<? super String, ? super String, Unit> function2 = problemPicker.listener;
        if (function2 != null) {
            function2.invoke(problemPicker.types.get(problemPicker.typeIndex), ((List) objectRef.element).get(i2));
        }
    }

    public static Unit g(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static String h(ProblemPicker problemPicker, int i) {
        return problemPicker.types.get(i);
    }

    public static String i(Ref.ObjectRef objectRef, int i) {
        return (String) ((List) objectRef.element).get(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit j(Ref.ObjectRef objectRef, final ProblemPicker problemPicker, COUINumberPicker init) {
        Intrinsics.checkNotNullParameter(init, "$this$init");
        objectRef.element = init;
        init.setMaxValue(problemPicker.types.size() - 1);
        init.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.fze
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i) {
                return ProblemPicker.h(this.a, i);
            }
        });
        ViewDsl.I1(problemPicker, init, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.gze
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProblemPicker.g((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Object] */
    public static final Unit k(final ProblemPicker problemPicker, Ref.ObjectRef objectRef, final COUINumberPicker init) {
        Intrinsics.checkNotNullParameter(init, "$this$init");
        ViewDsl.I1(problemPicker, init, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.bze
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProblemPicker.e((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = problemPicker.models.get(0);
        COUINumberPicker cOUINumberPicker = (COUINumberPicker) objectRef.element;
        if (cOUINumberPicker != null) {
            cOUINumberPicker.setOnValueChangedListener(new COUINumberPicker.f() { // from class: com.oplus.aiunit.vision.cze
                @Override // com.coui.appcompat.picker.COUINumberPicker.f
                public final void a(COUINumberPicker cOUINumberPicker2, int i, int i2) {
                    ProblemPicker.d(this.a, objectRef2, init, cOUINumberPicker2, i, i2);
                }
            });
        }
        init.setMaxValue(((List) objectRef2.element).size() - 1);
        init.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.dze
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i) {
                return ProblemPicker.i(objectRef2, i);
            }
        });
        init.setOnValueChangedListener(new COUINumberPicker.f() { // from class: com.oplus.aiunit.vision.eze
            @Override // com.coui.appcompat.picker.COUINumberPicker.f
            public final void a(COUINumberPicker cOUINumberPicker2, int i, int i2) {
                ProblemPicker.f(this.a, objectRef2, cOUINumberPicker2, i, i2);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] iArr, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, orientation, iArr, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void bottomButton(@NotNull FrameLayout frameLayout, @NotNull LiveData<String> liveData, @Nullable LiveData<Boolean> liveData2, @Nullable LiveData<Boolean> liveData3, @NotNull Function0<Unit> function0) {
        super.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @NotNull
    public final Map<String, List<String>> getCategoryMap() {
        return this.categoryMap;
    }

    @Nullable
    public final Function2<String, String, Unit> getListener() {
        return this.listener;
    }

    @NotNull
    public final List<List<String>> getModels() {
        return this.models;
    }

    public final int getTypeIndex() {
        return this.typeIndex;
    }

    @NotNull
    public final List<String> getTypes() {
        return this.types;
    }

    @NotNull
    public final COUINumberPicker l(@NotNull COUINumberPicker cOUINumberPicker, @NotNull Function1<? super COUINumberPicker, Unit> picker) {
        Intrinsics.checkNotNullParameter(cOUINumberPicker, "<this>");
        Intrinsics.checkNotNullParameter(picker, "picker");
        cOUINumberPicker.setHasBackground(true);
        cOUINumberPicker.setUnitText("");
        picker.invoke(cOUINumberPicker);
        return cOUINumberPicker;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i, i2, f, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i, function1);
    }

    public final void m(@NotNull String type, @NotNull String model) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2) {
        super.pading(t, i, i2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceSummaryStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceTitleStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    public final void setListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.listener = function2;
        if (function2 != null) {
            function2.invoke(this.types.get(0), this.models.get(0).get(0));
        }
    }

    public final void setTypeIndex(int i) {
        this.typeIndex = i;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull Function1<? super COUINumberPicker, Unit> function1, @NotNull CharSequence charSequence, @NotNull Function1<Object, Unit> function12, @NotNull Function1<Object, Unit> function13) {
        return super.valuePickerCreater(function1, charSequence, function12, function13);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public View view(@NotNull ViewGroup viewGroup, int i, int i2, @NotNull Function0<? extends View> function0) {
        return super.view(viewGroup, i, i2, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}

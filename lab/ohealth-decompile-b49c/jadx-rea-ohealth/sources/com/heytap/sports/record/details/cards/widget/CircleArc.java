package com.heytap.sports.record.details.cards.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$font;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.sports.R$color;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0014\u0010'\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001eR\u0016\u0010/\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u001eR\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R4\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00070;0:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020D0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010>R\u0014\u0010H\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00102R$\u0010M\u001a\u0012\u0012\u0004\u0012\u00020J0Ij\b\u0012\u0004\u0012\u00020J`K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010PR\u0014\u0010U\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010PR\u0014\u0010W\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010PR\u0014\u0010Y\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010PR\u0014\u0010[\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010PR\u0014\u0010]\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010PR\u0014\u0010`\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010P¨\u0006b"}, d2 = {"Lcom/heytap/sports/record/details/cards/widget/CircleArc;", "Landroid/view/View;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "dp2", "j", "dp3", "k", "dp5", CmcdData.STREAM_TYPE_LIVE, "dp14", CmcdData.OBJECT_TYPE_MANIFEST, "textOffsetCicle", "Landroid/graphics/RectF;", "n", "Landroid/graphics/RectF;", "circleRec", "o", "textsize", TtmlNode.TAG_P, "bigRadius", "Landroid/graphics/Path;", "q", "Landroid/graphics/Path;", "dashPath", "r", "textPath", "Landroid/graphics/Rect;", CmcdData.STREAMING_FORMAT_SS, "Landroid/graphics/Rect;", "textArcRect", "", "Lkotlin/Pair;", "", "t", "Ljava/util/List;", "getDatas", "()Ljava/util/List;", "setDatas", "(Ljava/util/List;)V", "datas", "", "u", "dividingLineData", "v", "dataPath", "Ljava/util/ArrayList;", "Landroid/graphics/PointF;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "dataPoints", "Landroid/graphics/Paint;", "x", "Landroid/graphics/Paint;", "bg", "y", "dataShador", "z", "ocircle", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "cdatap", "B", "whiteDotP", "C", "cDash", "D", "sector", ExifInterface.LONGITUDE_EAST, "I", "textColor", "text", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCircleArc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircleArc.kt\ncom/heytap/sports/record/details/cards/widget/CircleArc\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,235:1\n470#2:236\n470#2:240\n470#2:241\n1878#3,3:237\n1869#3,2:242\n*S KotlinDebug\n*F\n+ 1 CircleArc.kt\ncom/heytap/sports/record/details/cards/widget/CircleArc\n*L\n78#1:236\n151#1:240\n152#1:241\n130#1:237,3\n184#1:242,2\n*E\n"})
/* loaded from: classes7.dex */
public final class CircleArc extends View implements ViewDsl {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Paint cdatap;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Paint whiteDotP;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Paint cDash;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Paint sector;

    /* renamed from: E, reason: from kotlin metadata */
    public final int textColor;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Paint text;

    /* renamed from: i, reason: from kotlin metadata */
    public final float dp2;

    /* renamed from: j, reason: from kotlin metadata */
    public final float dp3;

    /* renamed from: k, reason: from kotlin metadata */
    public final float dp5;

    /* renamed from: l, reason: from kotlin metadata */
    public final float dp14;

    /* renamed from: m, reason: from kotlin metadata */
    public final float textOffsetCicle;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public RectF circleRec;

    /* renamed from: o, reason: from kotlin metadata */
    public final float textsize;

    /* renamed from: p, reason: from kotlin metadata */
    public float bigRadius;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Path dashPath;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Path textPath;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Rect textArcRect;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public List<Pair<String, Integer>> datas;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public List<Double> dividingLineData;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Path dataPath;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<PointF> dataPoints;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Paint bg;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Paint dataShador;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Paint ocircle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircleArc(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void a() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.datas.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) next;
            if (i > 0) {
                this.dashPath.addCircle(0.0f, 0.0f, (this.bigRadius * i) / this.datas.size(), Path.Direction.CW);
            }
            double d = (i * 1.2566370614359172d) - 1.5707963267948966d;
            double dFloatValue = (((Number) pair.getSecond()).floatValue() * this.bigRadius) / this.datas.size();
            float fCos = (float) (Math.cos(d) * dFloatValue);
            float fSin = (float) (dFloatValue * Math.sin(d));
            this.dataPoints.add(new PointF(fCos, fSin));
            if (this.dataPath.isEmpty()) {
                this.dataPath.moveTo(fCos, fSin);
            } else {
                this.dataPath.lineTo(fCos, fSin);
            }
            arrayList.add(Float.valueOf(fSin));
            i = i2;
        }
        int color = Color.parseColor("#669CFF1F");
        int color2 = Color.parseColor("#1A9CFF1F");
        Paint paint = this.dataShador;
        Float fMinOrNull = CollectionsKt.minOrNull((Iterable<? extends Float>) arrayList);
        float fFloatValue = fMinOrNull != null ? fMinOrNull.floatValue() : 0.0f;
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) arrayList);
        paint.setShader(new LinearGradient(0.0f, fFloatValue, 0.0f, fMaxOrNull != null ? fMaxOrNull.floatValue() : 0.0f, new int[]{color, color2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        this.dataPath.close();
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
    public final List<Pair<String, Integer>> getDatas() {
        return this.datas;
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

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        float f;
        float fHeight;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        super.onDraw(canvas);
        if (this.datas.isEmpty()) {
            return;
        }
        canvas2.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        canvas2.drawCircle(0.0f, 0.0f, this.bigRadius + this.dp2, this.bg);
        canvas2.drawCircle(0.0f, 0.0f, this.bigRadius + this.dp2, this.ocircle);
        int size = this.datas.size();
        canvas2.drawPath(this.dashPath, this.cDash);
        canvas2.drawPath(this.dataPath, this.dataShador);
        canvas2.drawPath(this.dataPath, this.cdatap);
        Iterator<T> it = this.dividingLineData.iterator();
        while (it.hasNext()) {
            double dDoubleValue = (((Number) it.next()).doubleValue() / 180.0d) * 3.141592653589793d;
            canvas2.drawLine(0.0f, 0.0f, (float) (Math.cos(dDoubleValue) * this.bigRadius), (float) (Math.sin(dDoubleValue) * this.bigRadius), this.sector);
        }
        this.text.getTextBounds(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, 0, 1, this.textArcRect);
        int i = 0;
        while (i < size) {
            float f2 = this.dataPoints.get(i).x;
            float f3 = this.dataPoints.get(i).y;
            canvas2.drawCircle(f2, f3, this.dp5, this.cdatap);
            canvas2.drawPoint(f2, f3, this.whiteDotP);
            this.textPath.reset();
            String first = this.datas.get(i).getFirst();
            float fMeasureText = this.text.measureText(first);
            boolean z = 2 <= i && i < 4;
            if (z) {
                f = this.bigRadius + this.textOffsetCicle;
                fHeight = this.textArcRect.height();
            } else {
                f = this.bigRadius;
                fHeight = this.textOffsetCicle;
            }
            float f4 = f + fHeight;
            float f5 = ((fMeasureText / f4) * 180.0f) / 3.1415927f;
            float f6 = ((-90) + ((360.0f / size) * i)) - (f5 / 2);
            if (z) {
                f6 += f5;
                f5 *= -1;
            }
            this.textPath.addArc(this.circleRec.centerX() - f4, this.circleRec.centerY() - f4, this.circleRec.centerX() + f4, this.circleRec.centerY() + f4, f6, f5);
            canvas2.drawTextOnPath(first, this.textPath, 0.0f, 0.0f, this.text);
            i++;
            canvas2 = canvas;
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (size2 != 0) {
            size = RangesKt.coerceAtMost(size, size2);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.bigRadius = (getWidth() - (this.textsize * 4)) / 2;
        float f = this.bigRadius;
        this.circleRec = new RectF(-f, -f, f, f);
        a();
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

    public final void setDatas(@NotNull List<Pair<String, Integer>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.datas = list;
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircleArc(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }

    public /* synthetic */ CircleArc(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircleArc(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setForceDarkAllowed(false);
        float fC = w0h.c(2.0f);
        this.dp2 = fC;
        float fC2 = w0h.c(3.0f);
        this.dp3 = fC2;
        float fC3 = w0h.c(5.0f);
        this.dp5 = fC3;
        float fC4 = w0h.c(14.0f);
        this.dp14 = fC4;
        this.textOffsetCicle = w0h.c(12.0f);
        this.circleRec = new RectF();
        this.textsize = fC4;
        this.dashPath = new Path();
        this.textPath = new Path();
        this.textArcRect = new Rect();
        this.datas = CollectionsKt.emptyList();
        this.dividingLineData = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(18.0d), Double.valueOf(90.0d), Double.valueOf(162.0d), Double.valueOf(234.0d), Double.valueOf(306.0d)});
        this.dataPath = new Path();
        this.dataPoints = new ArrayList<>();
        Paint paint = new Paint(1);
        paint.setColor(context.getColor(R$color.sports_records_badminton_circle_bg));
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setStrokeWidth(fC);
        this.bg = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.dataShador = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(context.getColor(R$color.sports_records_badminton_circle_line));
        paint3.setStrokeWidth(fC3);
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        this.ocircle = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(Color.parseColor("#86D81E"));
        paint4.setStrokeWidth(fC2);
        paint4.setStyle(style2);
        this.cdatap = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(-1);
        paint5.setStrokeWidth(fC2 * 2.5f);
        paint5.setStyle(style);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        this.whiteDotP = paint5;
        Paint paint6 = new Paint(1);
        int i2 = R$color.sports_records_badminton_circle_dividing_line;
        paint6.setColor(context.getColor(i2));
        paint6.setStrokeWidth(w0h.c(1.0f));
        float f = 2;
        paint6.setPathEffect(new DashPathEffect(new float[]{fC * f, fC * f}, 0.0f));
        paint6.setStyle(style2);
        this.cDash = paint6;
        Paint paint7 = new Paint(1);
        paint7.setColor(context.getColor(i2));
        paint7.setStrokeWidth(w0h.c(1.0f));
        paint7.setStyle(style2);
        this.sector = paint7;
        int color = getContext().getColor(com.heytap.health.ui.R$color.black_55alpha);
        this.textColor = color;
        Paint paint8 = new Paint(1);
        paint8.setColor(color);
        paint8.setTextSize(fC4);
        paint8.setTypeface(ResourcesCompat.getFont(context, R$font.opposans_en_os_medium));
        this.text = paint8;
    }
}

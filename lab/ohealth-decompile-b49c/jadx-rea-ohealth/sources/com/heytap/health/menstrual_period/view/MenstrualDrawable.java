package com.heytap.health.menstrual_period.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.utils.UIExtensionKt;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$drawable;
import com.heytap.health.menstrual_period.view.MenstrualDrawable;
import com.oplus.aiunit.vision.w0h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u00015B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u001d\u0010/\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010,\u001a\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00100R\u0014\u00102\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0014\u00103\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100R\u0014\u00104\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00100¨\u00066"}, d2 = {"Lcom/heytap/health/menstrual_period/view/MenstrualDrawable;", "Landroid/graphics/drawable/Drawable;", "Lcom/heytap/health/menstrual_period/view/MenstrualDrawable$Type;", "type", "", "text", "<init>", "(Lcom/heytap/health/menstrual_period/view/MenstrualDrawable$Type;Ljava/lang/String;)V", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "getIntrinsicWidth", "getIntrinsicHeight", "b", "c", "f", "e", "(Landroid/graphics/Canvas;Ljava/lang/String;)V", "d", "", "g", "()F", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/menstrual_period/view/MenstrualDrawable$Type;", "getType", "()Lcom/heytap/health/menstrual_period/view/MenstrualDrawable$Type;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/graphics/drawable/Drawable;", "starDrawable", UserInfo.SEX_FEMALE, "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "centerX", "centerY", "Type", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MenstrualDrawable extends Drawable {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Type type;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String text;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy starDrawable;

    /* renamed from: e, reason: from kotlin metadata */
    public final float width;

    /* renamed from: f, reason: from kotlin metadata */
    public final float height;

    /* renamed from: g, reason: from kotlin metadata */
    public final float centerX;

    /* renamed from: h, reason: from kotlin metadata */
    public final float centerY;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Lcom/heytap/health/menstrual_period/view/MenstrualDrawable$Type;", "", "width", "", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "colorId", "", Vo2MaxRecord.MeasurementMethod.OTHER, "<init>", "(Ljava/lang/String;IFFILjava/lang/Integer;)V", "getWidth", "()F", "getHeight", "getColorId", "()I", "getOther", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "PERIOD_TODAY", "PREDICT_PERIOD_TODAY", "NORMAL_TODAY", "OVULATION_TODAY", "PERIOD_HIGHLIGHT_DAY", "PREDICT_PERIOD_HIGHLIGHT_DAY", "NORMAL_HIGHLIGHT_DAY", "OVULATION_HIGHLIGHT_DAY", "PREDICT_PERIOD_CIRCLE", "PERIOD_PAST_CIRCLE", "NORMAL_CIRCLE", "NORMAL_PAST_CIRCLE", "OVULATION_CIRCLE", "OVULATION_PAST_CIRCLE", "OVULATION_STAR", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type NORMAL_CIRCLE;
        public static final Type NORMAL_HIGHLIGHT_DAY;
        public static final Type NORMAL_PAST_CIRCLE;
        public static final Type NORMAL_TODAY;
        public static final Type OVULATION_CIRCLE;
        public static final Type OVULATION_HIGHLIGHT_DAY;
        public static final Type OVULATION_PAST_CIRCLE;
        public static final Type OVULATION_STAR;
        public static final Type OVULATION_TODAY;
        public static final Type PERIOD_HIGHLIGHT_DAY;
        public static final Type PERIOD_PAST_CIRCLE;
        public static final Type PERIOD_TODAY;
        public static final Type PREDICT_PERIOD_CIRCLE;
        public static final Type PREDICT_PERIOD_HIGHLIGHT_DAY;
        public static final Type PREDICT_PERIOD_TODAY;
        private final int colorId;
        private final float height;

        @Nullable
        private final Integer other;
        private final float width;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{PERIOD_TODAY, PREDICT_PERIOD_TODAY, NORMAL_TODAY, OVULATION_TODAY, PERIOD_HIGHLIGHT_DAY, PREDICT_PERIOD_HIGHLIGHT_DAY, NORMAL_HIGHLIGHT_DAY, OVULATION_HIGHLIGHT_DAY, PREDICT_PERIOD_CIRCLE, PERIOD_PAST_CIRCLE, NORMAL_CIRCLE, NORMAL_PAST_CIRCLE, OVULATION_CIRCLE, OVULATION_PAST_CIRCLE, OVULATION_STAR};
        }

        static {
            int i = R$color.menstrual_f4285B;
            int i2 = R$color.menstrual_ffc2d2;
            PERIOD_TODAY = new Type("PERIOD_TODAY", 0, 20.0f, 20.0f, i, Integer.valueOf(i2));
            PREDICT_PERIOD_TODAY = new Type("PREDICT_PERIOD_TODAY", 1, 20.0f, 20.0f, i, Integer.valueOf(i2));
            int i3 = R$color.menstrual_c5c5c5;
            NORMAL_TODAY = new Type("NORMAL_TODAY", 2, 20.0f, 20.0f, i3, Integer.valueOf(R$color.menstrual_F5F5F5));
            int i4 = R$color.menstrual_b3ccfc;
            OVULATION_TODAY = new Type("OVULATION_TODAY", 3, 20.0f, 20.0f, i4, Integer.valueOf(R$color.menstrual_93B5FA));
            int i5 = R$color.menstrual_f83465;
            PERIOD_HIGHLIGHT_DAY = new Type("PERIOD_HIGHLIGHT_DAY", 4, 32.0f, 32.0f, i5, Integer.valueOf(i5));
            int i6 = R$color.menstrual_ff769D;
            PREDICT_PERIOD_HIGHLIGHT_DAY = new Type("PREDICT_PERIOD_HIGHLIGHT_DAY", 5, 32.0f, 32.0f, i6, Integer.valueOf(i6));
            NORMAL_HIGHLIGHT_DAY = new Type("NORMAL_HIGHLIGHT_DAY", 6, 32.0f, 32.0f, R$color.menstrual_d9d9d9, Integer.valueOf(R$color.menstrual_888888));
            int i7 = R$color.menstrual_1d58ce;
            OVULATION_HIGHLIGHT_DAY = new Type("OVULATION_HIGHLIGHT_DAY", 7, 32.0f, 32.0f, i7, Integer.valueOf(i7));
            int i8 = 8;
            PREDICT_PERIOD_CIRCLE = new Type("PREDICT_PERIOD_CIRCLE", i8, 5.0f, 5.0f, R$color.menstrual_ffd7e0, null, 8, null);
            float f = 5.0f;
            PERIOD_PAST_CIRCLE = new Type("PERIOD_PAST_CIRCLE", 9, 5.0f, f, i, null, 8, null);
            NORMAL_CIRCLE = new Type("NORMAL_CIRCLE", 10, f, 5.0f, R$color.menstrual_ffffff, null, 8, null);
            NORMAL_PAST_CIRCLE = new Type("NORMAL_PAST_CIRCLE", 11, 5.0f, 5.0f, i3, null, 8, null);
            OVULATION_CIRCLE = new Type("OVULATION_CIRCLE", 12, 5.0f, 5.0f, i4, null, 8, null);
            OVULATION_PAST_CIRCLE = new Type("OVULATION_PAST_CIRCLE", 13, 5.0f, 5.0f, i7, null, i8, null);
            OVULATION_STAR = new Type("OVULATION_STAR", 14, 14.0f, 14.0f, R$drawable.ic_ovulation_day_chart, null, 8, null);
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
        }

        private Type(String str, int i, float f, float f2, int i2, Integer num) {
            this.width = f;
            this.height = f2;
            this.colorId = i2;
            this.other = num;
        }

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final int getColorId() {
            return this.colorId;
        }

        public final float getHeight() {
            return this.height;
        }

        @Nullable
        public final Integer getOther() {
            return this.other;
        }

        public final float getWidth() {
            return this.width;
        }

        public /* synthetic */ Type(String str, int i, float f, float f2, int i2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, f, f2, i2, (i3 & 8) != 0 ? null : num);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.PREDICT_PERIOD_TODAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.NORMAL_TODAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Type.OVULATION_TODAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Type.NORMAL_HIGHLIGHT_DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Type.OVULATION_HIGHLIGHT_DAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Type.PERIOD_HIGHLIGHT_DAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Type.PREDICT_PERIOD_HIGHLIGHT_DAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Type.OVULATION_STAR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MenstrualDrawable(@NotNull Type type, @NotNull String text) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        this.type = type;
        this.text = text;
        this.paint = new Paint(1);
        this.starDrawable = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wzb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenstrualDrawable.i();
            }
        });
        float fConvertDpToPixel = Utils.convertDpToPixel(type.getWidth());
        this.width = fConvertDpToPixel;
        float fConvertDpToPixel2 = Utils.convertDpToPixel(type.getHeight());
        this.height = fConvertDpToPixel2;
        float f = 2;
        this.centerX = fConvertDpToPixel / f;
        this.centerY = fConvertDpToPixel2 / f;
    }

    public static final Drawable i() {
        return w0h.g(Type.OVULATION_STAR.getColorId());
    }

    public final void b(Canvas canvas) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(w0h.e(this.type.getColorId()));
        canvas.drawCircle(this.centerX, this.centerY, g(), this.paint);
    }

    public final void c(Canvas canvas) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(-1);
        canvas.drawCircle(this.centerX, this.centerY, g(), this.paint);
        this.paint.setColor(w0h.e(this.type.getColorId()));
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(Utils.convertDpToPixel(2.0f));
        canvas.drawCircle(this.centerX, this.centerY, g(), this.paint);
        e(canvas, this.text);
    }

    public final void d(Canvas canvas) {
        Drawable drawableH = h();
        if (drawableH != null) {
            float fG = drawableH instanceof VectorDrawable ? g() : g() / 2;
            float f = this.centerX;
            float f2 = this.centerY;
            drawableH.setBounds((int) (f - fG), (int) (f2 - fG), (int) (f + fG), (int) (f2 + fG));
            drawableH.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        switch (a.$EnumSwitchMapping$0[this.type.ordinal()]) {
            case 1:
            case 2:
            case 3:
                f(canvas);
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                c(canvas);
                break;
            case 8:
                d(canvas);
                break;
            default:
                b(canvas);
                break;
        }
    }

    public final void e(Canvas canvas, String text) {
        this.paint.setStyle(Paint.Style.FILL);
        Paint paint = this.paint;
        Integer other = this.type.getOther();
        paint.setColor(other != null ? w0h.e(other.intValue()) : -1);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextSize(UIExtensionKt.getPx(14.0f));
        this.paint.setTextAlign(Paint.Align.CENTER);
        RectF rectF = new RectF(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
        float f = 2;
        canvas.drawText(text, rectF.centerX(), (rectF.centerY() - (fontMetrics.top / f)) - (fontMetrics.bottom / f), this.paint);
    }

    public final void f(Canvas canvas) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(w0h.e(this.type.getColorId()));
        canvas.drawCircle(this.centerX, this.centerY, g(), this.paint);
        e(canvas, this.text);
    }

    public final float g() {
        return RangesKt.coerceAtMost(this.width, this.height) / 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.height;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.width;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Drawable h() {
        return (Drawable) this.starDrawable.getValue();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public /* synthetic */ MenstrualDrawable(Type type, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i & 2) != 0 ? "" : str);
    }
}

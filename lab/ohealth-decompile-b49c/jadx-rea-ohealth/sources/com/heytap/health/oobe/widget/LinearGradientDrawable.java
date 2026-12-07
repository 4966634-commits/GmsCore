package com.heytap.health.oobe.widget;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\bR\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/heytap/health/oobe/widget/LinearGradientDrawable;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "Landroid/graphics/Rect;", "bounds", "", "onBoundsChange", "(Landroid/graphics/Rect;)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/LinearGradient;", "b", "Landroid/graphics/LinearGradient;", "gradient", "", "c", "[I", "getColors", "()[I", "setColors", "([I)V", "colors", "", "d", "[F", "getPositions", "()[F", "setPositions", "([F)V", "positions", "Lcom/heytap/health/oobe/widget/LinearGradientDrawable$Orientation;", "e", "Lcom/heytap/health/oobe/widget/LinearGradientDrawable$Orientation;", "getOrientation", "()Lcom/heytap/health/oobe/widget/LinearGradientDrawable$Orientation;", "setOrientation", "(Lcom/heytap/health/oobe/widget/LinearGradientDrawable$Orientation;)V", "orientation", "Landroid/graphics/Shader$TileMode;", "f", "Landroid/graphics/Shader$TileMode;", "getTileMode", "()Landroid/graphics/Shader$TileMode;", "setTileMode", "(Landroid/graphics/Shader$TileMode;)V", "tileMode", ExifInterface.TAG_ORIENTATION, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class LinearGradientDrawable extends Drawable {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public LinearGradient gradient;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Paint paint = new Paint(1);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public int[] colors = {Color.parseColor("#CCE2F2"), Color.parseColor("#F0F1F2")};

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public float[] positions = {0.0f, 0.25f};

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Orientation orientation = Orientation.TOP_BOTTOM;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Shader.TileMode tileMode = Shader.TileMode.CLAMP;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/oobe/widget/LinearGradientDrawable$Orientation;", "", "<init>", "(Ljava/lang/String;I)V", "TOP_BOTTOM", "BOTTOM_TOP", "LEFT_RIGHT", "RIGHT_LEFT", "TR_BL", "TL_BR", "BR_TL", "BL_TR", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Orientation {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Orientation[] $VALUES;
        public static final Orientation TOP_BOTTOM = new Orientation("TOP_BOTTOM", 0);
        public static final Orientation BOTTOM_TOP = new Orientation("BOTTOM_TOP", 1);
        public static final Orientation LEFT_RIGHT = new Orientation("LEFT_RIGHT", 2);
        public static final Orientation RIGHT_LEFT = new Orientation("RIGHT_LEFT", 3);
        public static final Orientation TR_BL = new Orientation("TR_BL", 4);
        public static final Orientation TL_BR = new Orientation("TL_BR", 5);
        public static final Orientation BR_TL = new Orientation("BR_TL", 6);
        public static final Orientation BL_TR = new Orientation("BL_TR", 7);

        private static final /* synthetic */ Orientation[] $values() {
            return new Orientation[]{TOP_BOTTOM, BOTTOM_TOP, LEFT_RIGHT, RIGHT_LEFT, TR_BL, TL_BR, BR_TL, BL_TR};
        }

        static {
            Orientation[] orientationArr$values = $values();
            $VALUES = orientationArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(orientationArr$values);
        }

        private Orientation(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Orientation> getEntries() {
            return $ENTRIES;
        }

        public static Orientation valueOf(String str) {
            return (Orientation) Enum.valueOf(Orientation.class, str);
        }

        public static Orientation[] values() {
            return (Orientation[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[Orientation.TOP_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Orientation.BOTTOM_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Orientation.LEFT_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Orientation.RIGHT_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Orientation.TR_BL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Orientation.TL_BR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Orientation.BR_TL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Orientation.BL_TR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void a(Rect bounds) {
        float[] fArr;
        switch (a.$EnumSwitchMapping$0[this.orientation.ordinal()]) {
            case 1:
                fArr = new float[]{0.0f, 0.0f, 0.0f, bounds.height()};
                break;
            case 2:
                fArr = new float[]{0.0f, bounds.height(), 0.0f, 0.0f};
                break;
            case 3:
                fArr = new float[]{0.0f, 0.0f, bounds.width(), 0.0f};
                break;
            case 4:
                fArr = new float[]{bounds.width(), 0.0f, 0.0f, 0.0f};
                break;
            case 5:
                fArr = new float[]{bounds.width(), 0.0f, 0.0f, bounds.height()};
                break;
            case 6:
                fArr = new float[]{0.0f, 0.0f, bounds.width(), bounds.height()};
                break;
            case 7:
                fArr = new float[]{bounds.width(), bounds.height(), 0.0f, 0.0f};
                break;
            case 8:
                fArr = new float[]{0.0f, bounds.height(), bounds.width(), 0.0f};
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LinearGradient linearGradient = new LinearGradient(fArr[0], fArr[1], fArr[2], fArr[3], this.colors, this.positions, this.tileMode);
        this.gradient = linearGradient;
        this.paint.setShader(linearGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawRect(getBounds(), this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@NotNull Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        a(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }
}

package com.coui.appcompat.button;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.ec2;
import com.support.nearx.R$styleable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u0011\n\u0002\b \b\u0016\u0018\u0000 L2\u00020\u0001:\u0001MB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u0019J\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0019J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\"J/\u0010)\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0017H\u0002¢\u0006\u0004\b-\u0010,R \u00101\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R*\u00108\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010\"\"\u0004\b6\u00107R*\u0010<\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u0010\"\"\u0004\b;\u00107R*\u0010@\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00104\u001a\u0004\b>\u0010\"\"\u0004\b?\u00107R*\u0010D\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00104\u001a\u0004\bB\u0010\"\"\u0004\bC\u00107R*\u0010H\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00104\u001a\u0004\bF\u0010\"\"\u0004\bG\u00107R\u0019\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0.8F¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/coui/appcompat/button/COUIIconButton;", "Lcom/coui/appcompat/button/COUIButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/drawable/Drawable;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", ResourcesUtil.ResourceType.DRAWABLE, "", "x", "(Landroid/graphics/drawable/Drawable;)F", "y", "D", ExifInterface.LONGITUDE_EAST, "B", "C", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getCompoundPaddingLeft", "()I", "getCompoundPaddingRight", "getCompoundPaddingTop", "getCompoundPaddingBottom", "icon", "positionX", "positionY", "w", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Canvas;FF)V", "getTextMaxWidth", "()F", "getTextMinLeft", "", "n0", "[Landroid/graphics/drawable/Drawable;", "_mShowing", "value", "o0", "I", "getIconPadding", "setIconPadding", "(I)V", "iconPadding", "p0", "getIconPaddingLeft", "setIconPaddingLeft", "iconPaddingLeft", "q0", "getIconPaddingRight", "setIconPaddingRight", "iconPaddingRight", "r0", "getIconPaddingTop", "setIconPaddingTop", "iconPaddingTop", "s0", "getIconPaddingBottom", "setIconPaddingBottom", "iconPaddingBottom", "getMShowing", "()[Landroid/graphics/drawable/Drawable;", "mShowing", "t0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIIconButton.kt\ncom/coui/appcompat/button/COUIIconButton\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,379:1\n13579#2,2:380\n*S KotlinDebug\n*F\n+ 1 COUIIconButton.kt\ncom/coui/appcompat/button/COUIIconButton\n*L\n120#1:380,2\n*E\n"})
/* loaded from: classes9.dex */
public class COUIIconButton extends COUIButton {
    public static final int u0 = ec2.a(8);

    /* renamed from: n0, reason: from kotlin metadata */
    @Nullable
    public Drawable[] _mShowing;

    /* renamed from: o0, reason: from kotlin metadata */
    public int iconPadding;

    /* renamed from: p0, reason: from kotlin metadata */
    public int iconPaddingLeft;

    /* renamed from: q0, reason: from kotlin metadata */
    public int iconPaddingRight;

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public int iconPaddingTop;

    /* renamed from: s0, reason: from kotlin metadata */
    public int iconPaddingBottom;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIIconButton(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final float getTextMaxWidth() {
        float lineWidth = getLayout().getLineWidth(0);
        int lineCount = getLayout().getLineCount();
        for (int i = 0; i < lineCount; i++) {
            lineWidth = Math.max(lineWidth, getLayout().getLineWidth(i));
        }
        return lineWidth;
    }

    private final float getTextMinLeft() {
        float lineLeft = getLayout().getLineLeft(0);
        int lineCount = getLayout().getLineCount();
        for (int i = 0; i < lineCount; i++) {
            lineLeft = Math.min(lineLeft, getLayout().getLineLeft(i));
        }
        return lineLeft;
    }

    public float A(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        int bottom = ((getBottom() - getTop()) - getCompoundPaddingBottom()) - getCompoundPaddingTop();
        int scrollY = getScrollY() + getCompoundPaddingTop();
        int gravity = getGravity() & 112;
        return scrollY + (gravity != 48 ? gravity != 80 ? (bottom - drawable.getBounds().height()) >> 1 : bottom - drawable.getBounds().height() : 0);
    }

    public float B(@NotNull Drawable drawable) {
        float textMinLeft;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Drawable drawable2 = getMShowing()[0];
        if (drawable2 != null) {
            textMinLeft = z(drawable2) + drawable2.getBounds().width() + getCompoundDrawablePadding() + this.iconPaddingLeft;
        } else {
            textMinLeft = getTextMinLeft() + getScrollX() + getPaddingLeft();
        }
        return textMinLeft + getTextMaxWidth() + getCompoundDrawablePadding() + this.iconPaddingRight;
    }

    public float C(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        int bottom = ((getBottom() - getTop()) - getCompoundPaddingBottom()) - getCompoundPaddingTop();
        int scrollY = getScrollY() + getCompoundPaddingTop();
        int gravity = getGravity() & 112;
        return scrollY + (gravity != 48 ? gravity != 80 ? (bottom - drawable.getBounds().height()) >> 1 : bottom - drawable.getBounds().height() : 0);
    }

    public float D(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        int right = ((getRight() - getLeft()) - getCompoundPaddingRight()) - getCompoundPaddingLeft();
        int scrollX = getScrollX() + getCompoundPaddingLeft();
        int gravity = getGravity() & 7;
        return scrollX + (gravity != 3 ? gravity != 5 ? (right - drawable.getBounds().width()) >> 1 : right - (((int) (drawable.getBounds().width() + getTextMaxWidth())) >> 1) : drawable.getBounds().width() >> 1);
    }

    public float E(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        int bottom = ((getBottom() - getTop()) - getCompoundPaddingBottom()) - getCompoundPaddingTop();
        int scrollY = getScrollY() + getPaddingTop();
        int gravity = getGravity() & 112;
        return (scrollY + (gravity != 48 ? gravity != 80 ? (bottom - getLayout().getHeight()) >> 1 : bottom - getLayout().getHeight() : 0)) - this.iconPaddingTop;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingBottom() {
        Drawable drawable = getMShowing()[3];
        return drawable != null ? getPaddingBottom() + getCompoundDrawablePadding() + drawable.getBounds().height() : getPaddingBottom();
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        Drawable drawable = getMShowing()[0];
        return drawable != null ? getPaddingLeft() + getCompoundDrawablePadding() + drawable.getBounds().width() : getPaddingLeft();
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Drawable drawable = getMShowing()[2];
        return drawable != null ? getPaddingRight() + getCompoundDrawablePadding() + drawable.getBounds().width() : getPaddingRight();
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingTop() {
        Drawable drawable = getMShowing()[1];
        return drawable != null ? getPaddingTop() + getCompoundDrawablePadding() + drawable.getBounds().height() : getPaddingTop();
    }

    public final int getIconPadding() {
        return this.iconPadding;
    }

    public final int getIconPaddingBottom() {
        return this.iconPaddingBottom;
    }

    public final int getIconPaddingLeft() {
        return this.iconPaddingLeft;
    }

    public final int getIconPaddingRight() {
        return this.iconPaddingRight;
    }

    public final int getIconPaddingTop() {
        return this.iconPaddingTop;
    }

    @NotNull
    public final Drawable[] getMShowing() {
        Drawable[] drawableArr = this._mShowing;
        Intrinsics.checkNotNull(drawableArr);
        return drawableArr;
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Drawable drawable = getMShowing()[0];
        if (drawable != null) {
            w(drawable, canvas, z(drawable), A(drawable));
        }
        Drawable drawable2 = getMShowing()[2];
        if (drawable2 != null) {
            w(drawable2, canvas, B(drawable2), C(drawable2));
        }
        Drawable drawable3 = getMShowing()[1];
        if (drawable3 != null) {
            w(drawable3, canvas, D(drawable3), E(drawable3));
        }
        Drawable drawable4 = getMShowing()[3];
        if (drawable4 != null) {
            w(drawable4, canvas, x(drawable4), y(drawable4));
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable left, @Nullable Drawable top, @Nullable Drawable right, @Nullable Drawable bottom) {
        if (this._mShowing == null) {
            this._mShowing = new Drawable[4];
        }
        for (Drawable drawable : getMShowing()) {
            if (drawable != null) {
                drawable.setCallback(null);
            }
        }
        Drawable[] mShowing = getMShowing();
        if (left != null) {
            left.setState(getDrawableState());
            left.setCallback(this);
            Unit unit = Unit.INSTANCE;
        } else {
            left = null;
        }
        mShowing[0] = left;
        Drawable[] mShowing2 = getMShowing();
        if (top != null) {
            top.setState(getDrawableState());
            top.setCallback(this);
            Unit unit2 = Unit.INSTANCE;
        } else {
            top = null;
        }
        mShowing2[1] = top;
        Drawable[] mShowing3 = getMShowing();
        if (right != null) {
            right.setState(getDrawableState());
            right.setCallback(this);
            Unit unit3 = Unit.INSTANCE;
        } else {
            right = null;
        }
        mShowing3[2] = right;
        Drawable[] mShowing4 = getMShowing();
        if (bottom != null) {
            bottom.setState(getDrawableState());
            bottom.setCallback(this);
            Unit unit4 = Unit.INSTANCE;
        } else {
            bottom = null;
        }
        mShowing4[3] = bottom;
        invalidate();
        requestLayout();
    }

    public final void setIconPadding(int i) {
        setIconPaddingLeft(i);
        setIconPaddingRight(i);
        setIconPaddingTop(i);
        setIconPaddingBottom(i);
        this.iconPadding = i;
    }

    public final void setIconPaddingBottom(int i) {
        this.iconPaddingBottom = i;
        postInvalidate();
    }

    public final void setIconPaddingLeft(int i) {
        this.iconPaddingLeft = i;
        postInvalidate();
    }

    public final void setIconPaddingRight(int i) {
        this.iconPaddingRight = i;
        postInvalidate();
    }

    public final void setIconPaddingTop(int i) {
        this.iconPaddingTop = i;
        postInvalidate();
    }

    public final void w(Drawable icon, Canvas canvas, float positionX, float positionY) {
        canvas.save();
        canvas.translate(positionX, positionY);
        icon.draw(canvas);
        canvas.restore();
    }

    public float x(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        int right = ((getRight() - getLeft()) - getCompoundPaddingRight()) - getCompoundPaddingLeft();
        int scrollX = getScrollX() + getCompoundPaddingLeft();
        int gravity = getGravity() & 7;
        return scrollX + (gravity != 3 ? gravity != 5 ? (right - drawable.getBounds().width()) >> 1 : right - (((int) (drawable.getBounds().width() + getTextMaxWidth())) >> 1) : drawable.getBounds().width() >> 1);
    }

    public float y(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        int bottom = ((getBottom() - getTop()) - getCompoundPaddingBottom()) - getCompoundPaddingTop();
        int scrollY = (((getScrollY() + getBottom()) - getTop()) - getPaddingBottom()) - getLayout().getHeight();
        int gravity = getGravity() & 112;
        return (scrollY - (gravity != 48 ? gravity != 80 ? (bottom - getLayout().getHeight()) >> 1 : 0 : bottom - getLayout().getHeight())) + this.iconPaddingBottom;
    }

    public float z(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        return TextUtils.isEmpty(getText()) ? (getWidth() / 2) - (drawable.getIntrinsicWidth() / 2) : ((getScrollX() + getPaddingLeft()) + getTextMinLeft()) - this.iconPaddingLeft;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIIconButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ COUIIconButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.buttonStyle : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIIconButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = u0;
        this.iconPadding = i2;
        this.iconPaddingLeft = i2;
        this.iconPaddingRight = i2;
        this.iconPaddingTop = i2;
        this.iconPaddingBottom = i2;
        setSingleLine(false);
        setEllipsize(null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIIconButton);
        int i3 = R$styleable.COUIIconButton_iconPadding;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i3);
        if (zHasValue) {
            setIconPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(i3, i2));
        }
        setIconPaddingLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIIconButton_iconPaddingLeft, zHasValue ? this.iconPadding : i2));
        setIconPaddingRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIIconButton_iconPaddingRight, zHasValue ? this.iconPadding : i2));
        setIconPaddingTop(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIIconButton_iconPaddingTop, zHasValue ? this.iconPadding : i2));
        setIconPaddingBottom(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIIconButton_iconPaddingBottom, zHasValue ? this.iconPadding : i2));
        typedArrayObtainStyledAttributes.recycle();
    }
}

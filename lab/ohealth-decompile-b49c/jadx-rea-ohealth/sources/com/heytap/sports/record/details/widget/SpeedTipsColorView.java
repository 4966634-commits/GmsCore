package com.heytap.sports.record.details.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010,R\u0016\u00107\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010,¨\u00068"}, d2 = {"Lcom/heytap/sports/record/details/widget/SpeedTipsColorView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Paint;", "paint", "Landroid/graphics/LinearGradient;", "j", "Landroid/graphics/LinearGradient;", "linearGradient", "Landroid/graphics/Path;", "k", "Landroid/graphics/Path;", "path", CmcdData.STREAM_TYPE_LIVE, "mLeftTextPath", CmcdData.OBJECT_TYPE_MANIFEST, "mRightTextPath", "", "n", "Ljava/lang/String;", "mLeftText", "o", "mRightText", "", TtmlNode.TAG_P, UserInfo.SEX_FEMALE, "mTextPadding", "q", "mTextSize", "", "r", "[I", "mColors", CmcdData.STREAMING_FORMAT_SS, "mLinePadding", "t", "mLineWidth", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SpeedTipsColorView extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public LinearGradient linearGradient;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Path path;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Path mLeftTextPath;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Path mRightTextPath;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String mLeftText;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public String mRightText;

    /* renamed from: p, reason: from kotlin metadata */
    public float mTextPadding;

    /* renamed from: q, reason: from kotlin metadata */
    public float mTextSize;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public int[] mColors;

    /* renamed from: s, reason: from kotlin metadata */
    public float mLinePadding;

    /* renamed from: t, reason: from kotlin metadata */
    public float mLineWidth;

    public SpeedTipsColorView(@Nullable Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.paint = new Paint();
        this.path = new Path();
        this.mLeftTextPath = new Path();
        this.mRightTextPath = new Path();
        this.mLeftText = TtmlNode.LEFT;
        this.mRightText = TtmlNode.RIGHT;
        this.mColors = new int[]{-7940066, -1294786};
        this.mTextSize = TypedValue.applyDimension(2, 12.0f, getResources().getDisplayMetrics());
        this.mTextPadding = TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
        this.mLineWidth = TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
        if (context != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.sports_SpeedTipsColorView)) != null) {
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.sports_SpeedTipsColorView_sports_leftText);
            if (string != null) {
                this.mLeftText = string;
            }
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.sports_SpeedTipsColorView_sports_rightText);
            if (string2 != null) {
                this.mRightText = string2;
            }
            this.mTextPadding = typedArrayObtainStyledAttributes.getDimension(R$styleable.sports_SpeedTipsColorView_sports_textPadding, this.mTextPadding);
            this.mTextSize = typedArrayObtainStyledAttributes.getDimension(R$styleable.sports_SpeedTipsColorView_sports_textSize, this.mTextSize);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.sports_SpeedTipsColorView_sports_colors, -1);
            if (resourceId != -1) {
                String[] stringArray = getResources().getStringArray(resourceId);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                int length = stringArray.length;
                int[] iArr = new int[length];
                for (int i = 0; i < length; i++) {
                    iArr[i] = Color.parseColor(stringArray[i]);
                }
                this.mColors = iArr;
            }
            this.mLineWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.sports_SpeedTipsColorView_sports_lineWidth, this.mLineWidth);
            this.mLinePadding = typedArrayObtainStyledAttributes.getDimension(R$styleable.sports_SpeedTipsColorView_sports_linePadding, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.paint.setShader(this.linearGradient);
        this.paint.setTextSize(this.mTextSize);
        float fMeasureText = this.paint.measureText(this.mLeftText);
        float fMeasureText2 = this.paint.measureText(this.mRightText);
        float paddingStart = getPaddingStart() + this.mLinePadding + this.mTextPadding;
        float width = (((getWidth() - getPaddingEnd()) - this.mLinePadding) - fMeasureText2) - this.mTextPadding;
        this.path.reset();
        float height = (this.mLineWidth / 2.0f) + (getHeight() / 2.0f);
        Path.Direction direction = Path.Direction.CCW;
        this.path.addRect(getPaddingStart(), (getHeight() / 2.0f) - (this.mLineWidth / 2.0f), getWidth() - getPaddingEnd(), height, direction);
        this.mLeftTextPath.reset();
        Path path = this.mLeftTextPath;
        float f = this.mTextPadding;
        path.addRect(paddingStart - f, 0.0f, fMeasureText + paddingStart + f, getHeight(), direction);
        this.mRightTextPath.reset();
        Path path2 = this.mRightTextPath;
        float f2 = this.mTextPadding;
        path2.addRect(width - f2, 0.0f, fMeasureText2 + width + f2, getHeight(), direction);
        Path path3 = this.path;
        Path path4 = this.mLeftTextPath;
        Path.Op op = Path.Op.DIFFERENCE;
        path3.op(path4, op);
        this.path.op(this.mRightTextPath, op);
        canvas.drawPath(this.path, this.paint);
        float fMeasureText3 = this.paint.measureText("H") / 2.0f;
        canvas.drawText(this.mLeftText, paddingStart, (getHeight() / 2.0f) + fMeasureText3, this.paint);
        canvas.drawText(this.mRightText, width, (getHeight() / 2.0f) + fMeasureText3, this.paint);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w > 0) {
            int length = this.mColors.length;
            float[] fArr = new float[length];
            for (int i = 0; i < length; i++) {
                fArr[i] = (i * 1.0f) / this.mColors.length;
            }
            this.linearGradient = new LinearGradient(getPaddingStart(), 0.0f, getWidth() - getPaddingEnd(), 0.0f, this.mColors, fArr, Shader.TileMode.CLAMP);
        }
    }
}

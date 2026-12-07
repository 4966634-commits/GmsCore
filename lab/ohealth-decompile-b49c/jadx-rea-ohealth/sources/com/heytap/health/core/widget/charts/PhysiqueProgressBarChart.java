package com.heytap.health.core.widget.charts;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.heytap.health.base.R$color;
import com.heytap.health.lib_chart.R$styleable;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class PhysiqueProgressBarChart extends View {
    public static final int DEFAULT_BACKGROUND_ALPHA = 50;
    public static final int DEFAULT_END_PROGRESS = 100;
    public static final int DEFAULT_PROGRESS_BAR_CORNER_RADIUS = 3;
    public static final int DEFAULT_PROGRESS_BAR_HEIGHT = 20;
    public static final int DEFAULT_PROGRESS_TEXT_SIZE = 30;
    public static final int DEFAULT_SPACE_WIDTH = 20;
    public static final int DEFAULT_START_PROGRESS = 0;
    public static final int DEFAULT_SUBSCRIPT_HEIGHT = 8;
    public static final int DEFAULT_SUBSCRIPT_WIDTH = 12;
    private int mChartWidth;
    private int mEndProgressTextColor;
    private int mMaxProgress;
    private float mProgress;
    private int mProgressBarPaddingLeft;
    private int mProgressBarPaddingRight;
    private List<ProgressSegment> mProgressSegmentList;
    private float mProgressTextSize;
    private int mProgrssBarHeight;
    private List<ProgressSegment> mSelectedProgressSegmentList;
    private int mSingleSegWidth;
    private int mSpaceColor;
    private int mSpaceWidth;
    private int mStartProgressTextColor;
    private int mSubscriptHeight;
    private int mSubscriptPaddingLeft;
    private int mSubscriptTextSize;
    private int mSubscriptTopPadding;
    private boolean mSubscriptVisibility;
    private int mSubscriptWidth;
    private String[] progressText;
    private String score;
    private boolean showProgressText;

    public static class ProgressSegment {
        public int endColor;
        public int startColor;
        public String text;

        public ProgressSegment(int i, int i2, String str) {
            this.startColor = i;
            this.endColor = i2;
            this.text = str;
        }
    }

    public PhysiqueProgressBarChart(Context context) {
        super(context);
        this.mSpaceWidth = 20;
        this.mSpaceColor = -1;
        this.mMaxProgress = 100;
        this.mProgress = 0.0f;
        this.score = null;
        this.mProgrssBarHeight = 20;
        this.mSubscriptTopPadding = 10;
        this.mSubscriptTextSize = 20;
        this.mProgressTextSize = 30.0f;
        this.progressText = new String[]{"1", "2", "3", "5"};
        this.showProgressText = false;
        this.mProgressSegmentList = new ArrayList();
        initView(context, null);
    }

    private void drawCanvas(Canvas canvas) throws NumberFormatException {
        List<ProgressSegment> list = this.mProgressSegmentList;
        if (list == null || list.size() == 0) {
            return;
        }
        drawProgressBackground(canvas);
        if (this.mProgress > 0.0f) {
            drawProgress(canvas);
        }
    }

    private void drawProgress(Canvas canvas) throws NumberFormatException {
        drawSubScript(((int) ((this.mProgress / this.mMaxProgress) * (this.mChartWidth - (this.mSpaceWidth * (this.mProgressSegmentList.size() - 1))))) % this.mSingleSegWidth, canvas);
    }

    private void drawProgressBackground(Canvas canvas) throws NumberFormatException {
        this.mChartWidth = (getWidth() - (this.mProgressBarPaddingLeft * 2)) - this.mProgressBarPaddingRight;
        int iA = oth.a(getContext(), 20.0f);
        this.mSingleSegWidth = (this.mChartWidth - ((this.mProgressSegmentList.size() - 1) * this.mSpaceWidth)) / this.mProgressSegmentList.size();
        int i = this.mProgressBarPaddingLeft + (this.mSubscriptPaddingLeft / 2);
        Paint paint = new Paint();
        int progressIndex = getProgressIndex();
        int i2 = 0;
        while (i2 < this.mProgressSegmentList.size()) {
            int i3 = i2 + 1;
            float f = (this.mSingleSegWidth * i3) + (this.mSpaceWidth * i2);
            if (i2 != progressIndex || l80.b(this.mSelectedProgressSegmentList)) {
                ProgressSegment progressSegment = this.mProgressSegmentList.get(i2);
                paint.setShader(new LinearGradient(i, iA, f, this.mProgrssBarHeight + iA, new int[]{progressSegment.startColor, progressSegment.endColor}, (float[]) null, Shader.TileMode.CLAMP));
            } else {
                ProgressSegment progressSegment2 = this.mSelectedProgressSegmentList.get(i2);
                paint.setShader(new LinearGradient(i, iA, f, this.mProgrssBarHeight + iA, new int[]{progressSegment2.startColor, progressSegment2.endColor}, (float[]) null, Shader.TileMode.CLAMP));
            }
            drawSegment(i2, paint, canvas);
            paint.reset();
            i2 = i3;
        }
    }

    private void drawSegment(int i, Paint paint, Canvas canvas) {
        float f;
        String[] strArr;
        int iA = oth.a(getContext(), 20.0f);
        int size = (this.mChartWidth - ((this.mProgressSegmentList.size() - 1) * this.mSpaceWidth)) / this.mProgressSegmentList.size();
        int i2 = this.mSpaceWidth;
        int i3 = this.mProgressBarPaddingLeft;
        int i4 = ((size + i2) * i) + i3;
        int i5 = ((i + 1) * size) + (i2 * i) + i3;
        if (i == 0) {
            Path path = new Path();
            float f2 = i4;
            float f3 = iA;
            int i6 = this.mProgrssBarHeight;
            path.addArc(new RectF(f2, (i6 * 0.7f) + f3, (i6 * 0.15f * 2.0f) + f2, i6 + iA), 90.0f, 90.0f);
            path.lineTo(this.mProgressBarPaddingLeft, (this.mProgrssBarHeight * 0.15f) + f3);
            int i7 = this.mProgrssBarHeight;
            path.addArc(new RectF(f2, f3, (i7 * 0.15f * 2.0f) + f2, (i7 * 0.15f * 2.0f) + f3), 180.0f, 90.0f);
            path.lineTo(this.mProgressBarPaddingLeft + size, f3);
            path.lineTo(this.mProgressBarPaddingLeft + size, this.mProgrssBarHeight + iA);
            path.lineTo((this.mProgrssBarHeight * 0.15f) + this.mProgressBarPaddingLeft, r3 + iA);
            canvas.drawPath(path, paint);
            f = 2.0f;
        } else if (i == this.mProgressSegmentList.size() - 1) {
            Path path2 = new Path();
            int i8 = this.mChartWidth;
            int i9 = this.mProgrssBarHeight;
            float f4 = iA;
            path2.addArc(new RectF((i8 - ((i9 * 0.15f) * 2.0f)) + this.mProgressBarPaddingLeft, f4, i8 + r14, (i9 * 0.15f * 2.0f) + f4), 270.0f, 90.0f);
            path2.lineTo(this.mChartWidth + this.mProgressBarPaddingLeft, (this.mProgrssBarHeight * 0.85f) + f4);
            int i10 = this.mChartWidth;
            int i11 = this.mProgrssBarHeight;
            f = 2.0f;
            path2.addArc(new RectF((i10 - ((i11 * 0.15f) * 2.0f)) + this.mProgressBarPaddingLeft, (i11 * 0.7f) + f4, i10 + r14, i11 + iA), 0.0f, 90.0f);
            float f5 = i4;
            path2.lineTo(f5, this.mProgrssBarHeight + iA);
            path2.lineTo(f5, f4);
            path2.lineTo((this.mChartWidth - (this.mProgrssBarHeight * 0.15f)) + this.mProgressBarPaddingLeft, f4);
            canvas.drawPath(path2, paint);
        } else {
            f = 2.0f;
            canvas.drawRect(i4, iA, i5, this.mProgrssBarHeight + iA, paint);
        }
        paint.setShader(null);
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint.setTextSize(oth.n(getContext(), 12.0f));
        String str = this.mProgressSegmentList.get(i).text;
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        float fHeight = this.mProgrssBarHeight + iA + rect.height() + oth.a(getContext(), 6.0f);
        paint.setTypeface(Typeface.defaultFromStyle(0));
        Context context = getContext();
        int i12 = R$color.lib_base_color_text_black_4D;
        paint.setColor(context.getColor(i12));
        canvas.drawText(str, i4 + (size / f), fHeight, paint);
        if (!this.showProgressText || (strArr = this.progressText) == null || i >= strArr.length) {
            return;
        }
        String str2 = strArr[i];
        paint.setTextAlign(align);
        paint.setTypeface(Typeface.defaultFromStyle(0));
        paint.getTextBounds(str2, 0, str2.length(), rect);
        float fHeight2 = iA + this.mProgrssBarHeight + rect.height() + oth.a(getContext(), 8.5f);
        paint.setColor(getContext().getColor(i12));
        canvas.drawText(str2, i4 + size, fHeight2, paint);
    }

    private void drawSubScript(float f, Canvas canvas) throws NumberFormatException {
        int iA = oth.a(getContext(), 7.0f);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        int progressIndex = getProgressIndex();
        paint.setAntiAlias(true);
        paint.setColor(getSubScriptColor(progressIndex));
        float f2 = ((progressIndex + 0.5f) * this.mSingleSegWidth) + (progressIndex * this.mSpaceWidth) + this.mProgressBarPaddingLeft;
        Path path = new Path();
        float f3 = iA;
        path.moveTo(f2 - (this.mSubscriptWidth >> 1), f3);
        path.lineTo(f2, this.mSubscriptHeight + iA);
        path.lineTo((this.mSubscriptWidth >> 1) + f2, f3);
        path.lineTo(f2 - (this.mSubscriptWidth >> 1), f3);
        canvas.drawPath(path, paint);
        if (TextUtils.isEmpty(this.score)) {
            return;
        }
        Rect rect = new Rect();
        paint.setTextSize(oth.n(getContext(), 14.0f));
        paint.setTypeface(Typeface.defaultFromStyle(1));
        paint.setColor(getContext().getColor(R.color.black));
        String str = this.score;
        paint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(this.score, (f2 - (rect.width() / 2.0f)) - oth.a(getContext(), 1.0f), rect.height(), paint);
    }

    private int getProgressIndex() throws NumberFormatException {
        int i = 0;
        while (true) {
            String[] strArr = this.progressText;
            if (i >= strArr.length) {
                return -1;
            }
            float f = Float.parseFloat(strArr[i]);
            if (i == 0 && this.mProgress < f) {
                return 0;
            }
            String[] strArr2 = this.progressText;
            if (i == strArr2.length - 1 && this.mProgress >= f) {
                return strArr2.length;
            }
            if (i < strArr2.length - 1) {
                float f2 = this.mProgress;
                if (f2 >= f) {
                    int i2 = i + 1;
                    if (f2 < Float.parseFloat(strArr2[i2])) {
                        return i2;
                    }
                } else {
                    continue;
                }
            }
            i++;
        }
    }

    private int getProgressSegmentPos() {
        float size = (this.mProgress / this.mMaxProgress) * (this.mChartWidth - (this.mSpaceWidth * (this.mProgressSegmentList.size() - 1)));
        int i = this.mSingleSegWidth;
        int i2 = (int) (size / i);
        int i3 = (int) (size % i);
        if (i2 == 0) {
            return 0;
        }
        return i3 == 0 ? i2 - 1 : i2;
    }

    private int getSubScriptColor(int i) {
        if (i >= 0 && i < this.mProgressSegmentList.size() && l80.b(this.mSelectedProgressSegmentList)) {
            return this.mProgressSegmentList.get(i).startColor;
        }
        if (i < 0 || i >= this.mSelectedProgressSegmentList.size()) {
            return -1;
        }
        return this.mSelectedProgressSegmentList.get(i).startColor;
    }

    private void initView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.lib_core_healthProgressChart);
        this.mSubscriptVisibility = typedArrayObtainStyledAttributes.getBoolean(R$styleable.lib_core_healthProgressChart_lib_core_subscriptVisibility, true);
        this.mSpaceWidth = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.lib_core_healthProgressChart_lib_core_spaceWidth, 20.0f);
        this.mSpaceColor = typedArrayObtainStyledAttributes.getColor(R$styleable.lib_core_healthProgressChart_lib_core_spaceColor, -1);
        this.mMaxProgress = typedArrayObtainStyledAttributes.getInt(R$styleable.lib_core_healthProgressChart_lib_core_maxProgress, 100);
        this.mProgress = typedArrayObtainStyledAttributes.getInt(R$styleable.lib_core_healthProgressChart_lib_core_progress, 0);
        this.mProgrssBarHeight = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.lib_core_healthProgressChart_lib_core_progrssBarHeight, 20.0f);
        this.mSubscriptTopPadding = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.lib_core_healthProgressChart_lib_core_subscriptTopPadding, 10.0f);
        this.mProgressBarPaddingLeft = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.lib_core_healthProgressChart_lib_core_progrssBarPaddingLeft, 0.0f);
        this.mProgressBarPaddingRight = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.lib_core_healthProgressChart_lib_core_progrssBarPaddingRight, 0.0f);
        this.mProgressTextSize = typedArrayObtainStyledAttributes.getDimension(R$styleable.lib_core_healthProgressChart_lib_core_progressTextSize, 30.0f);
        this.mStartProgressTextColor = typedArrayObtainStyledAttributes.getColor(R$styleable.lib_core_healthProgressChart_lib_core_startProgressTextColor, Color.parseColor("#4D000000"));
        this.mEndProgressTextColor = typedArrayObtainStyledAttributes.getColor(R$styleable.lib_core_healthProgressChart_lib_core_endProgressTextColor, Color.parseColor("#4D000000"));
        typedArrayObtainStyledAttributes.recycle();
        this.mProgrssBarHeight = oth.a(getContext(), 20.0f);
        this.mSubscriptHeight = oth.a(getContext(), 8.0f);
        this.mSubscriptWidth = oth.a(getContext(), 12.0f);
        int i = this.mSubscriptHeight * 2;
        this.mSubscriptPaddingLeft = i;
        this.mProgressBarPaddingLeft += i / 2;
        this.mSubscriptTextSize = oth.a(getContext(), 10.0f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws NumberFormatException {
        super.onDraw(canvas);
        drawCanvas(canvas);
    }

    public void setData(ProgressBarBean progressBarBean) {
        if (progressBarBean != null) {
            this.mProgressSegmentList = progressBarBean.progressSegmentList;
            String[] strArr = progressBarBean.progressText;
            if (strArr != null) {
                this.progressText = strArr;
            }
            requestLayout();
        }
    }

    public void setMaxProgress(int i) {
        this.mMaxProgress = i;
        requestLayout();
    }

    public void setProgress(float f) {
        this.mProgress = f;
        requestLayout();
    }

    public void setScore(float f) {
        this.score = String.valueOf(f);
    }

    public void setSelectedProgressSegmentList(List<ProgressSegment> list) {
        this.mSelectedProgressSegmentList = list;
    }

    public void setShowProgressText(boolean z) {
        this.showProgressText = z;
    }

    public static final class ProgressBarBean {
        public List<ProgressSegment> progressSegmentList;
        public String[] progressText;

        public ProgressBarBean(List<ProgressSegment> list, String[] strArr) {
            this.progressSegmentList = list;
            this.progressText = strArr;
        }

        public ProgressBarBean(List<ProgressSegment> list) {
            this.progressSegmentList = list;
        }
    }

    public PhysiqueProgressBarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSpaceWidth = 20;
        this.mSpaceColor = -1;
        this.mMaxProgress = 100;
        this.mProgress = 0.0f;
        this.score = null;
        this.mProgrssBarHeight = 20;
        this.mSubscriptTopPadding = 10;
        this.mSubscriptTextSize = 20;
        this.mProgressTextSize = 30.0f;
        this.progressText = new String[]{"1", "2", "3", "5"};
        this.showProgressText = false;
        this.mProgressSegmentList = new ArrayList();
        initView(context, attributeSet);
    }

    public PhysiqueProgressBarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSpaceWidth = 20;
        this.mSpaceColor = -1;
        this.mMaxProgress = 100;
        this.mProgress = 0.0f;
        this.score = null;
        this.mProgrssBarHeight = 20;
        this.mSubscriptTopPadding = 10;
        this.mSubscriptTextSize = 20;
        this.mProgressTextSize = 30.0f;
        this.progressText = new String[]{"1", "2", "3", "5"};
        this.showProgressText = false;
        this.mProgressSegmentList = new ArrayList();
        initView(context, attributeSet);
    }
}

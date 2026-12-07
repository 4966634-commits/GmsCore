package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;

/* loaded from: classes9.dex */
public class q6n extends ShapeDrawable {
    public Context a;
    public Paint b;
    public String c;
    public final int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public q6n(Context context) {
        super(new RectShape());
        this.c = "";
        this.d = NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE;
        this.a = context;
        this.g = context.getResources().getDimensionPixelOffset(com.support.seekbar.R$dimen.coui_seekbar_popup_text_size_small);
        this.e = context.getResources().getDimensionPixelOffset(com.support.seekbar.R$dimen.coui_seekbar_popup_text_height);
        this.f = context.getResources().getDimensionPixelOffset(com.support.seekbar.R$dimen.coui_seekbar_popup_text_margin_bottom);
        this.h = context.getResources().getDimensionPixelOffset(com.support.seekbar.R$dimen.coui_seekbar_popup_text_padding_end);
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(zb2.a(context, com.support.appcompat.R$attr.couiColorPrimaryNeutral));
        this.b.setAntiAlias(true);
        this.b.setStyle(Paint.Style.FILL);
        this.b.setTypeface(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
        if (a()) {
            this.b.setTextAlign(Paint.Align.LEFT);
        } else {
            this.b.setTextAlign(Paint.Align.RIGHT);
        }
        this.b.setStrokeWidth(0.0f);
        getPaint().setColor(0);
    }

    public boolean a() {
        return this.a.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        this.b.setTextSize(this.g);
        if (a()) {
            canvas.drawText(this.c, this.h, this.g, this.b);
        } else {
            canvas.drawText(this.c, 144 - this.h, this.g, this.b);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.e + this.f;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE;
    }
}

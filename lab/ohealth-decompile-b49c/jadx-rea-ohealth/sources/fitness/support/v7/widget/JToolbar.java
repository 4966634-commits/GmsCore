package fitness.support.v7.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.content.ContextCompat;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.ui.R$color;
import com.heytap.health.ui.R$dimen;
import com.heytap.sporthealth.blib.weiget.jlayout.MultiStateLayout;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.xt7;
import java.lang.reflect.Field;

@SuppressLint({TtmlNode.COMBINE_ALL})
/* loaded from: classes12.dex */
public class JToolbar extends COUIToolbar {
    public a i;
    public boolean j;
    public Drawable k;
    public ActionMenuView l;

    public static class a {
        public static final int q = Color.argb(16, 0, 0, 0);
        public static final int r = Color.argb(16, 255, 255, 255);
        public static final int s = MultiStateLayout.g(24.0f);
        public View a;
        public float b;
        public float c;
        public int d;
        public Paint e;
        public float f;
        public Point g;
        public Point h;
        public int i;
        public int j;
        public float k;
        public Path l = new Path();
        public float m = 0.0f;
        public int n = MultiStateLayout.g(100.0f);
        public float o;
        public int p;

        public a(View view) {
            this.p = 26;
            this.a = view;
            float fC = xt7.c(R$dimen.common_line_height);
            this.b = fC;
            this.c = fC;
            int color = ContextCompat.getColor(view.getContext(), R$color.common_line_devider);
            this.i = color;
            this.p = Color.alpha(color);
            Log.d("DividerHelper", this.i + " mOrignAlpha:" + this.p);
            this.j = r;
            this.d = s;
            this.e = new Paint();
            this.f = 0.0f;
            this.g = new Point();
            this.h = new Point();
        }

        public void a(Canvas canvas) {
            d();
            this.e.setStyle(Paint.Style.STROKE);
            this.e.setStrokeWidth(this.c);
            this.l.reset();
            this.e.setColor(this.i);
            this.e.setAlpha((int) (this.k * this.p));
            Path path = this.l;
            Point point = this.g;
            path.moveTo(point.x, point.y);
            Path path2 = this.l;
            Point point2 = this.h;
            path2.lineTo(point2.x, point2.y);
            canvas.drawPath(this.l, this.e);
        }

        public void b(int i) {
            int i2 = this.n;
            if (i > i2) {
                this.m = i2 / 2;
            } else if (i < i2 / 2) {
                this.m = i / 20.0f;
            } else {
                this.m = (i * 0.9f) - (i2 * 0.4f);
            }
            float f = this.m;
            this.o = f;
            c((Math.abs(f) / this.n) * 2.0f);
        }

        public void c(float f) {
            float fClamp = MathUtils.clamp(f, 0.0f, 1.0f);
            if (this.f != fClamp) {
                this.f = fClamp;
                if (fClamp < 0.1f) {
                    this.k = fClamp * 10.0f;
                } else {
                    this.k = 1.0f;
                }
                ViewCompat.postInvalidateOnAnimation(this.a);
            }
        }

        public final void d() {
            this.g.x = Math.round(this.d * (1.0f - this.f));
            this.a.getLocalVisibleRect(new Rect());
            this.g.y = (int) (r0.bottom - (this.c / 2.0f));
            this.h.x = Math.round(this.a.getMeasuredWidth() - (this.d * (1.0f - this.f)));
            this.h.y = this.g.y;
        }
    }

    public JToolbar(Context context) {
        this(context, null);
    }

    private ActionMenuView getActionMenuView() throws IllegalAccessException, NoSuchFieldException, SecurityException {
        Field declaredField = COUIToolbar.class.getDeclaredField("mMenuView");
        declaredField.setAccessible(true);
        return (ActionMenuView) declaredField.get(this);
    }

    public void b() {
        this.j = true;
        if (this.i == null) {
            this.i = new a(this);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        a aVar = this.i;
        if (aVar == null || !this.j) {
            return;
        }
        aVar.a(canvas);
    }

    public a getJDividerHelper() {
        if (this.i == null) {
            b();
        }
        return this.i;
    }

    @Override // com.coui.appcompat.toolbar.COUIToolbar, androidx.appcompat.widget.Toolbar
    public Menu getMenu() {
        ActionMenuView actionMenuView = this.l;
        return actionMenuView == null ? super.getMenu() : actionMenuView.getMenu();
    }

    @Override // com.coui.appcompat.toolbar.COUIToolbar, androidx.appcompat.widget.Toolbar
    @Nullable
    public Drawable getOverflowIcon() {
        Drawable drawable = this.k;
        if (drawable != null) {
            return drawable;
        }
        try {
            if (this.l == null) {
                this.l = getActionMenuView();
            }
            ActionMenuView actionMenuView = this.l;
            if (actionMenuView == null) {
                return super.getOverflowIcon();
            }
            Drawable overflowIcon = actionMenuView.getOverflowIcon();
            this.k = overflowIcon;
            return overflowIcon;
        } catch (Exception e) {
            iha.i(e);
            return super.getOverflowIcon();
        }
    }

    public JToolbar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.coui.appcompat.toolbar.COUIToolbar
    public TextView getTitleView() {
        return (TextView) super.getTitleView();
    }

    public JToolbar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

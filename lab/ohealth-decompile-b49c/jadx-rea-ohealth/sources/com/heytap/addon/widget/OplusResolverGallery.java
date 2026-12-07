package com.heytap.addon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ColorResolverGallery;
import android.widget.OplusResolverGallery;
import android.widget.RelativeLayout;
import android.widget.SpinnerAdapter;
import com.oplus.aiunit.vision.zbo;

/* loaded from: classes8.dex */
public class OplusResolverGallery extends RelativeLayout {
    public android.widget.OplusResolverGallery i;
    public ColorResolverGallery j;

    public interface b {

        public static class a implements ColorResolverGallery.OnColorGalleryScrollListener {
            public OplusResolverGallery a;

            public a(b bVar, OplusResolverGallery oplusResolverGallery) {
                this.a = oplusResolverGallery;
            }
        }

        /* renamed from: com.heytap.addon.widget.OplusResolverGallery$b$b, reason: collision with other inner class name */
        public static class C0306b implements OplusResolverGallery.OnGalleryScrollListener {
            public OplusResolverGallery a;

            public C0306b(b bVar, OplusResolverGallery oplusResolverGallery) {
                this.a = oplusResolverGallery;
            }
        }
    }

    public OplusResolverGallery(Context context) {
        super(context);
        this.i = null;
        this.j = null;
    }

    public int getInnerChildCount() {
        return zbo.a() ? this.i.getChildCount() : this.j.getChildCount();
    }

    public final int getInnerHeight() {
        return zbo.a() ? this.i.getHeight() : this.j.getHeight();
    }

    public final int getInnerLeft() {
        return zbo.a() ? this.i.getLeft() : this.j.getLeft();
    }

    public final int getInnerRight() {
        return zbo.a() ? this.i.getRight() : this.j.getRight();
    }

    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (zbo.a()) {
            this.i.setAdapter(spinnerAdapter);
        } else {
            this.j.setAdapter(spinnerAdapter);
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        if (zbo.a()) {
            this.i.setOnItemClickListener(onItemClickListener);
        } else {
            this.j.setOnItemClickListener(onItemClickListener);
        }
    }

    public void setOnScrollListener(b bVar) {
        if (zbo.a()) {
            this.i.setOnScrollListener(new b.C0306b(this));
        } else {
            this.j.setOnScrollListener(new b.a(this));
        }
    }

    public void setSelection(int i) {
        if (zbo.a()) {
            this.i.setSelection(i);
        } else {
            this.j.setSelection(i);
        }
    }

    public OplusResolverGallery(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = null;
        this.j = null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (zbo.a()) {
            android.widget.OplusResolverGallery oplusResolverGallery = new android.widget.OplusResolverGallery(context, (AttributeSet) null);
            this.i = oplusResolverGallery;
            oplusResolverGallery.setSpacing((int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics()));
            addView((View) this.i, (ViewGroup.LayoutParams) layoutParams);
            return;
        }
        ColorResolverGallery colorResolverGallery = new ColorResolverGallery(context, (AttributeSet) null);
        this.j = colorResolverGallery;
        colorResolverGallery.setSpacing((int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics()));
        addView((View) this.j, (ViewGroup.LayoutParams) layoutParams);
    }

    public OplusResolverGallery(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = null;
        this.j = null;
    }
}

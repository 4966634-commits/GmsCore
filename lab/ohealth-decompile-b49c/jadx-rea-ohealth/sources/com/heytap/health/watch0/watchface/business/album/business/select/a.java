package com.heytap.health.watch0.watchface.business.album.business.select;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;

/* loaded from: classes2.dex */
public class a extends PopupWindow implements View.OnClickListener {
    public ListView i;
    public d j;
    public final View k;
    public final View l;
    public int m;

    /* renamed from: com.heytap.health.watch0.watchface.business.album.business.select.a$a, reason: collision with other inner class name */
    public class ViewTreeObserverOnGlobalLayoutListenerC0430a implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ View i;

        public ViewTreeObserverOnGlobalLayoutListenerC0430a(View view) {
            this.i = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.i.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            int height = (int) (this.i.getHeight() * 0.625f);
            int height2 = a.this.i.getHeight();
            ViewGroup.LayoutParams layoutParams = a.this.i.getLayoutParams();
            if (height2 <= height) {
                height = height2;
            }
            layoutParams.height = height;
            a.this.i.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) a.this.l.getLayoutParams();
            layoutParams2.height = a.this.m;
            a.this.l.setLayoutParams(layoutParams2);
            a.this.g();
        }
    }

    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (a.this.j != null) {
                a.this.j.onItemClick(adapterView, view, i, j);
            }
        }
    }

    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.super.dismiss();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.i.setVisibility(0);
        }
    }

    public interface d {
        void onItemClick(AdapterView<?> adapterView, View view, int i, long j);
    }

    public a(Context context, BaseAdapter baseAdapter) {
        super(context);
        View viewInflate = View.inflate(context, R$layout.watch_face_op_pop_folder_select, null);
        viewInflate.findViewById(R$id.fl_pop_layout).setOnClickListener(this);
        this.k = viewInflate.findViewById(R$id.masker);
        View viewFindViewById = viewInflate.findViewById(R$id.margin);
        this.l = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        ListView listView = (ListView) viewInflate.findViewById(R$id.listView);
        this.i = listView;
        listView.setAdapter((ListAdapter) baseAdapter);
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(0);
        viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0430a(viewInflate));
        this.i.setOnItemClickListener(new b());
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        h();
    }

    public final void g() {
        this.k.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.i, "translationY", r3.getHeight(), 0.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.start();
    }

    public final void h() {
        this.k.setVisibility(8);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.i, "translationY", 0.0f, r0.getHeight());
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new c());
        objectAnimatorOfFloat.start();
    }

    public void i(int i) {
        this.m = i;
    }

    public void j(int i) {
        this.i.setSelection(i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    public void setOnItemClickListener(d dVar) {
        this.j = dVar;
    }
}

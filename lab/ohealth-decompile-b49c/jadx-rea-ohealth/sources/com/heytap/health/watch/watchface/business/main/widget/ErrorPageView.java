package com.heytap.health.watch.watchface.business.main.widget;

import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;

/* loaded from: classes2.dex */
public class ErrorPageView extends FrameLayout implements View.OnClickListener {
    public boolean i;
    public SparseArray<View> j;
    public a k;

    public interface a {
        void onRetryConnectServer(View view);
    }

    public ErrorPageView(@NonNull Context context) {
        super(context);
        this.i = true;
    }

    public final void a(View view, int i, int i2) {
        if (i == 0) {
            if (i2 == 0 || i2 == 1) {
                Drawable drawable = ((ImageView) view.findViewById(i2 == 0 ? R$id.iv_net_error_image : R$id.iv_server_error_image)).getDrawable();
                if (drawable instanceof AnimatedVectorDrawable) {
                    ((AnimatedVectorDrawable) drawable).start();
                }
            }
        }
    }

    public View b(int i) {
        SparseArray<View> sparseArray = this.j;
        if (sparseArray == null || sparseArray.indexOfKey(i) == -1) {
            return null;
        }
        return this.j.get(i);
    }

    public final void c() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.watch_face_error_page, (ViewGroup) this, true);
        View viewInflate2 = ((ViewStub) viewInflate.findViewById(R$id.vs_constraint_net_error)).inflate();
        View viewInflate3 = ((ViewStub) viewInflate.findViewById(R$id.vs_constraint_server_error)).inflate();
        View viewInflate4 = ((ViewStub) viewInflate.findViewById(R$id.vs_constraint_connect_error)).inflate();
        View viewInflate5 = ((ViewStub) viewInflate.findViewById(R$id.vs_constraint_reloading)).inflate();
        View viewInflate6 = ((ViewStub) viewInflate.findViewById(R$id.vs_constraint_on_stub_module)).inflate();
        View viewInflate7 = ((ViewStub) viewInflate.findViewById(R$id.vs_constraint_timeout)).inflate();
        int i = R$id.constraint_net_error;
        View viewFindViewById = viewInflate2.findViewById(i);
        int i2 = R$id.cb_retry;
        viewFindViewById.findViewById(i2).setOnClickListener(this);
        int i3 = R$id.constraint_server_error;
        viewInflate3.findViewById(i3).findViewById(i2).setOnClickListener(this);
        SparseArray<View> sparseArray = new SparseArray<>();
        this.j = sparseArray;
        sparseArray.append(0, viewInflate2.findViewById(i));
        this.j.append(1, viewInflate3.findViewById(i3));
        this.j.append(2, viewInflate4.findViewById(R$id.constraint_connect_error));
        this.j.append(3, viewInflate5.findViewById(R$id.constraint_reloading));
        this.j.append(4, viewInflate6.findViewById(R$id.constraint_on_stub_module));
        this.j.append(5, viewInflate7.findViewById(R$id.constraint_timeout));
        this.i = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.cb_retry) {
            setErrorPage(3);
            this.k.onRetryConnectServer(view);
        }
    }

    public void setErrorPage(int i) {
        if (this.i) {
            c();
        }
        int i2 = 0;
        while (i2 < this.j.size()) {
            int i3 = i == i2 ? 0 : 8;
            View view = this.j.get(i2);
            view.setVisibility(i3);
            a(view, i3, i);
            i2++;
        }
    }

    public void setOnRetryListener(a aVar) {
        this.k = aVar;
    }

    public ErrorPageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = true;
    }

    public ErrorPageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = true;
    }
}

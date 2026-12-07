package com.heytap.addon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.color.widget.ColorMenuView;
import com.oplus.aiunit.vision.wnd;
import com.oplus.aiunit.vision.zbo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class OplusMenuView extends RelativeLayout {
    public com.oplus.widget.OplusMenuView i;
    public ColorMenuView j;

    public OplusMenuView(Context context) {
        super(context);
    }

    public void setItem(List<wnd> list) {
        int i = 0;
        ArrayList arrayList = null;
        if (zbo.a()) {
            if (list != null) {
                arrayList = new ArrayList();
                while (i < list.size()) {
                    wnd wndVar = list.get(i);
                    if (wndVar != null) {
                        arrayList.add(wndVar.b());
                    }
                    i++;
                }
            }
            this.i.setItem(arrayList);
            return;
        }
        if (list != null) {
            arrayList = new ArrayList();
            while (i < list.size()) {
                wnd wndVar2 = list.get(i);
                if (wndVar2 != null) {
                    arrayList.add(wndVar2.a());
                }
                i++;
            }
        }
        this.j.setColorItem(arrayList);
    }

    public OplusMenuView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (zbo.a()) {
            com.oplus.widget.OplusMenuView oplusMenuView = new com.oplus.widget.OplusMenuView(context, (AttributeSet) null);
            this.i = oplusMenuView;
            addView((View) oplusMenuView, (ViewGroup.LayoutParams) layoutParams);
        } else {
            ColorMenuView colorMenuView = new ColorMenuView(context, (AttributeSet) null);
            this.j = colorMenuView;
            addView((View) colorMenuView, (ViewGroup.LayoutParams) layoutParams);
        }
    }

    public OplusMenuView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

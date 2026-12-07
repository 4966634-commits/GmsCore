package com.heytap.addon.widget;

import android.content.Context;
import android.view.View;
import com.color.widget.ColorGridView;
import com.color.widget.ColorItem;
import com.oplus.aiunit.vision.wnd;
import com.oplus.aiunit.vision.zbo;
import com.oplus.widget.OplusItem;

/* loaded from: classes8.dex */
public class OplusGridView extends View {
    public static int k;
    public com.oplus.widget.OplusGridView i;
    public ColorGridView j;

    static {
        if (zbo.a()) {
            k = 4;
        } else {
            k = 4;
        }
    }

    public OplusGridView(Context context) {
        super(context);
        if (zbo.a()) {
            this.i = new com.oplus.widget.OplusGridView(context);
        } else {
            this.j = new ColorGridView(context);
        }
    }

    public ColorGridView getColorGridView() {
        return this.j;
    }

    public com.oplus.widget.OplusGridView getOplusGridView() {
        return this.i;
    }

    public void setAppInfo(wnd[][] wndVarArr) {
        int length = wndVarArr.length;
        if (zbo.a()) {
            OplusItem[][] oplusItemArr = new OplusItem[length][];
            for (int i = 0; i < length; i++) {
                int i2 = 0;
                while (true) {
                    wnd[] wndVarArr2 = wndVarArr[i];
                    if (i2 < wndVarArr2.length) {
                        oplusItemArr[i][i2] = wndVarArr2[i2].b();
                        i2++;
                    }
                }
            }
            this.i.setAppInfo(oplusItemArr);
            return;
        }
        ColorItem[][] colorItemArr = new ColorItem[length][];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = 0;
            while (true) {
                wnd[] wndVarArr3 = wndVarArr[i3];
                if (i4 < wndVarArr3.length) {
                    colorItemArr[i3][i4] = wndVarArr3[i4].a();
                    i4++;
                }
            }
        }
        this.j.setAppInfo(colorItemArr);
    }
}

package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickView;

/* loaded from: classes2.dex */
public class vn8 {
    public static final vn8 b = new vn8();
    public COUIBottomSheetDialog a = null;

    public static vn8 d() {
        return b;
    }

    public void c() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.a;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
            this.a = null;
        }
    }

    public final /* synthetic */ void e(View view) {
        this.a.dismiss();
    }

    public final /* synthetic */ void f(HandPaintColorPickView.a aVar, HandPaintColorPickView handPaintColorPickView, View view) {
        aVar.a(handPaintColorPickView.getColor());
        this.a.dismiss();
    }

    public void g(Context context, int i, final HandPaintColorPickView.a aVar) {
        View viewInflate = View.inflate(context, com.heytap.health.watch.watchface.R$layout.watch_face_hand_paint_color_pick_container, null);
        final HandPaintColorPickView handPaintColorPickView = (HandPaintColorPickView) viewInflate.findViewById(com.heytap.health.watch.watchface.R$id.color_pick);
        COUIToolbar cOUIToolbar = (COUIToolbar) viewInflate.findViewById(com.heytap.health.watch.watchface.R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_paint_choose_color));
        cOUIToolbar.setIsTitleCenterStyle(true);
        handPaintColorPickView.setColor(i);
        COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(context, com.support.panel.R$style.DefaultBottomSheetDialog);
        this.a = cOUIBottomSheetDialog;
        cOUIBottomSheetDialog.setContentView(viewInflate);
        this.a.getBehavior().setDraggable(false);
        this.a.setBottomButtonBar(false, context.getString(com.heytap.health.watch.watchface.R$string.watch_face_cancel), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tn8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.e(view);
            }
        }, context.getString(com.heytap.health.watch.watchface.R$string.watch_face_paint_save), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.un8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.f(aVar, handPaintColorPickView, view);
            }
        }, null, null);
        int color = Color.parseColor("#191919");
        this.a.setPanelBackgroundTintColor(color);
        this.a.getDragableLinearLayout().getDivider().setVisibility(4);
        this.a.getDragableLinearLayout().getBtnBarLayout().setBackgroundColor(color);
        this.a.getDragableLinearLayout().getDragView().setVisibility(4);
        this.a.getWindow().setNavigationBarColor(color);
        this.a.show();
    }
}

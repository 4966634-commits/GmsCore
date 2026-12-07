package com.heytap.health.daily.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pt4;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class DailyMonthRowView extends LinearLayout {
    public static int m = 19;
    public static int n = 34;
    public pt4 i;
    public Context j;
    public ViewGroup k;
    public ArrayList<DailyView> l;

    public DailyMonthRowView(Context context, pt4 pt4Var, ViewGroup viewGroup) {
        super(context);
        this.l = new ArrayList<>();
        this.i = pt4Var;
        this.j = context;
        this.k = viewGroup;
        c();
        b();
    }

    public void b() {
        int measuredWidth = ((int) ((this.k.getMeasuredWidth() - oth.a(this.j, m * 2)) - (oth.a(this.j, n) * 7))) / 14;
        Iterator<DailyView> it = this.l.iterator();
        while (it.hasNext()) {
            DailyView next = it.next();
            next.setPadding(measuredWidth, 0, measuredWidth, 0);
            addView(next);
        }
    }

    public void c() {
        for (int i = 0; i < 7; i++) {
            this.l.add(this.i.a(this));
        }
    }

    public void d(LocalDate localDate, LocalDate localDate2) {
        Iterator<DailyView> it = this.l.iterator();
        while (it.hasNext()) {
            final DailyView next = it.next();
            next.s = localDate;
            if (localDate.getMonthValue() == localDate2.getMonthValue()) {
                next.setVisibility(0);
                next.e();
                next.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ev4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        next.a();
                    }
                });
            } else {
                next.setVisibility(4);
            }
            this.i.c(next, localDate);
            localDate = localDate.plusDays(1L);
        }
    }
}

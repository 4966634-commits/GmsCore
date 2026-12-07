package com.heytap.health.operation.medal.holder;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.medal.MedalUploadSaveManager;
import com.heytap.health.operation.medal.activity.MedalDetailsActivity;
import com.heytap.health.operations.bean.MedalListBean;
import com.oplus.aiunit.vision.cao;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iv9;
import com.oplus.aiunit.vision.xye;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class MedalViewItemHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    public ImageView i;
    public TextView j;
    public COUIHintRedDot k;
    public final Context l;
    public final ArrayList<Object> m;

    public MedalViewItemHolder(Context context, View view, ArrayList<Object> arrayList) {
        super(view);
        this.l = context;
        this.i = (ImageView) view.findViewById(R$id.item_icon);
        this.j = (TextView) view.findViewById(R$id.item_text);
        this.k = (COUIHintRedDot) view.findViewById(R$id.item_red_dot);
        this.m = arrayList;
        view.setOnClickListener(this);
    }

    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public final void I() {
        int adapterPosition = getAdapterPosition();
        f2b.o("lil---MVIH", "position----" + adapterPosition);
        if (adapterPosition != -1) {
            Intent intent = new Intent(this.l, (Class<?>) MedalDetailsActivity.class);
            MedalListBean medalListBean = (MedalListBean) this.m.get(adapterPosition - 1);
            intent.putExtra("singleMedal", medalListBean);
            intent.putExtra("biEventType", "1");
            this.l.startActivity(intent);
            if (cao.k(medalListBean)) {
                this.k.setVisibility(8);
                medalListBean.setAckStatus(1);
                MedalUploadSaveManager.e().u(medalListBean.getCode());
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!xye.f()) {
            I();
        } else {
            xye.g(new iv9() { // from class: com.oplus.aiunit.vision.zmb
                @Override // com.oplus.aiunit.vision.iv9
                public final void a() {
                    this.a.I();
                }
            });
            xye.i();
        }
    }
}

package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.wallet.bean.CardPackageListRspVo;
import com.heytap.health.wallet.ui.adapter.CardPackageAdapter;

/* loaded from: classes10.dex */
public class xw2 implements sw2 {
    public tw2 a;
    public CardPackageListRspVo b;
    public RecyclerView.Adapter<RecyclerView.ViewHolder> c;
    public boolean d = true;

    public xw2(tw2 tw2Var) {
        this.a = tw2Var;
    }

    @Override // com.oplus.aiunit.vision.sw2
    public void a() {
        y1b.b("CardPkgPI", "Enter  onViewDestroy ");
        this.a = null;
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.sw2
    public void b(CardPackageListRspVo cardPackageListRspVo) {
        this.b = cardPackageListRspVo;
        y1b.b("CardPkgPI", "notifyCardPkgNetData, cardPackageRspVoList: " + GsonUtil.e(this.b.getCardPackageRspVoList()));
        if (this.c != null) {
            y1b.b("CardPkgPI", "notifyCardPkgSEData, invoke onCardPackageChanged! ");
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.c;
            if (adapter instanceof CardPackageAdapter) {
                ((CardPackageAdapter) adapter).B(this.b.getCardPackageRspVoList());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.sw2
    public void c() {
        this.d = false;
    }

    @Override // com.oplus.aiunit.vision.sw2
    public void d() {
        y1b.b("CardPkgPI", "Enter  onViewResume ");
    }

    @Override // com.oplus.aiunit.vision.sw2
    public void e() {
    }

    @Override // com.oplus.aiunit.vision.sw2
    public void f(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        this.c = adapter;
    }
}

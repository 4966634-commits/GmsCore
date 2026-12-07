package com.heytap.sports.share.ui;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.sports.R$id;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.neh;
import com.oplus.aiunit.vision.oth;

/* loaded from: classes7.dex */
public class SportShareLongImageFragment extends SportShareMapFragment {
    public ImageView Z;

    public class a extends neh<Object> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.neh
        public void s0(Object obj) {
            if (obj != null) {
                Bitmap bitmap = (Bitmap) obj;
                f2b.c("SportShareLongImageFragment", "receive long image bitmap, size = " + bitmap.getByteCount());
                SportShareLongImageFragment.this.Z.setVisibility(0);
                SportShareLongImageFragment.this.Z.setImageBitmap(bitmap);
            }
            t0("VIEW_SHOT_MGS_CHART_LIST");
            dispose();
        }
    }

    @Override // com.heytap.sports.share.ui.SportShareMapFragment, com.heytap.sports.share.ui.SportShareBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        if (getActivity() == null) {
            return;
        }
        this.w.setVisibility(8);
        if (heh.b().c("VIEW_SHOT_MGS_CHART_LIST")) {
            heh.b().e("VIEW_SHOT_MGS_CHART_LIST", new a());
        }
        this.userLayout.setVisibility(8);
        this.q.setVisibility(8);
        this.B.setVisibility(8);
        g0(R$id.iv_sports_share_base_card_avatar_bg).setVisibility(8);
        getBottomTextView().setText("");
        getBottomTextView().setCompoundDrawables(null, null, null, null);
        getBottomTextView().setOnClickListener(null);
    }

    @Override // com.heytap.sports.share.ui.SportShareMapFragment, com.heytap.sports.share.ui.SportShareBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        super.initView(view);
        this.Z = (ImageView) g0(R$id.iv_sports_share_long_image_card_list_container);
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout) g0(R$id.card_container_sports_share_base)).getLayoutParams()).topMargin = oth.a(this.i, 0.0f);
        this.r.setVisibility(4);
        this.userLayout.setVisibility(8);
        this.q.setVisibility(8);
    }
}

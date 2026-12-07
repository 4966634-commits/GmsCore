package com.heytap.health.watch.watchface.business.mine.base;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.business.main.adapter.BaseAdapter;
import com.heytap.health.watch.watchface.utils.NoCrashLinearLayoutManager;
import com.oplus.aiunit.vision.aw4;
import com.oplus.aiunit.vision.f7l;
import com.oplus.aiunit.vision.ia1;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.rh1;

/* loaded from: classes2.dex */
public abstract class BaseInstallStatusActivity extends BaseInstallItemActivity<f7l, InstallStatusAdapter> implements aw4 {

    public class a extends RecyclerView.ItemDecoration {
        public final int a;
        public final int b;
        public final /* synthetic */ BaseAdapter c;

        public a(BaseAdapter baseAdapter) {
            this.c = baseAdapter;
            this.a = BaseInstallStatusActivity.this.getResources().getDimensionPixelSize(R$dimen.watch_face_margin_12);
            this.b = BaseInstallStatusActivity.this.getResources().getDimensionPixelSize(R$dimen.watch_face_dimen_24);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (childAdapterPosition == -1) {
                return;
            }
            if (childAdapterPosition == 0) {
                rect.top = this.a;
            }
            if (recyclerView.getChildLayoutPosition(view) == this.c.getJ() - 1) {
                rect.bottom = BaseInstallStatusActivity.this.Pa();
            } else {
                rect.bottom = this.b;
            }
        }
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity
    public void Fa(RecyclerView recyclerView, BaseAdapter baseAdapter) {
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new NoCrashLinearLayoutManager(this));
        recyclerView.setItemAnimator(null);
        recyclerView.addItemDecoration(new a(baseAdapter));
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity
    /* renamed from: Oa, reason: merged with bridge method [inline-methods] */
    public InstallStatusAdapter Ba() {
        return new InstallStatusAdapter(this, ((ia1) this.k).s(), Qa());
    }

    public int Pa() {
        return getResources().getDimensionPixelSize(R$dimen.watch_face_dimen_24);
    }

    public boolean Qa() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.aw4
    public String getDeviceMac() {
        return ((ia1) this.k).s() != null ? ((ia1) this.k).s().getDeviceMac() : lo4.managerApi.getCurrActiveMac();
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        onp.l().r(this);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ra(Bundle bundle) {
        super.ra(bundle);
        onp.l().o(this);
    }

    @Override // com.oplus.aiunit.vision.aw4
    public void v7(rh1 rh1Var) {
        ((ia1) this.k).v7(rh1Var);
    }
}

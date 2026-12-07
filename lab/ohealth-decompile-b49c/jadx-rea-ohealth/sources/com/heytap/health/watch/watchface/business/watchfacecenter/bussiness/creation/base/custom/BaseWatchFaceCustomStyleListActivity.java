package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.BaseWatchFaceCustomStyleListAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomStyleListBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomStyleListItem;
import com.oplus.aiunit.vision.dg1;
import com.oplus.aiunit.vision.gp9;

/* loaded from: classes2.dex */
public abstract class BaseWatchFaceCustomStyleListActivity<T extends WatchFaceCustomStyleListItem, E extends WatchFaceCustomStyleListBean<T>, V, P extends dg1<E, V>> extends com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.base.BaseWatchFaceCustomActivity<E, V, P> implements BaseWatchFaceCustomStyleListAdapter.a<T>, gp9 {
    public BaseWatchFaceCustomStyleListAdapter u;

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.base.BaseWatchFaceCustomActivity
    @NonNull
    /* renamed from: Ra, reason: merged with bridge method [inline-methods] */
    public View Pa(E e) {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.watch_face_custom_setting_layout, (ViewGroup) this.o, false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_title);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.rv_content);
        View viewFindViewById = viewInflate.findViewById(R$id.view_bottom_line);
        textView.setText(e.getTitle());
        viewFindViewById.setVisibility(e.isShowBottomLine() ? 0 : 8);
        BaseWatchFaceCustomStyleListAdapter baseWatchFaceCustomStyleListAdapter = new BaseWatchFaceCustomStyleListAdapter(this, e.getIndex(), e.getType(), e.getItemList());
        this.u = baseWatchFaceCustomStyleListAdapter;
        baseWatchFaceCustomStyleListAdapter.setOnItemClickListener(this);
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.u);
        return viewInflate;
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.base.BaseWatchFaceCustomActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}

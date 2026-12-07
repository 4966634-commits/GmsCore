package com.heytap.health.watch.watchface.business.mine.base;

import android.content.Context;
import com.heytap.health.watch.watchface.business.main.adapter.BaseAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.oplus.aiunit.vision.f7l;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseInstallItemAdapter<T> extends BaseAdapter<T> {
    public a z;

    public interface a {
        default void N1(int i, f7l f7lVar) {
            r4(i, f7lVar != null ? f7lVar.c() : null);
        }

        void i4(int i, int i2, f7l f7lVar);

        void r4(int i, WatchFaceHomeCard.Item item);
    }

    public BaseInstallItemAdapter(Context context, List<T> list) {
        super(context, list, true, false);
    }

    @Override // com.heytap.health.watch.watchface.business.main.adapter.BaseAdapter
    public int M(int i, T t) {
        return 1;
    }

    public void setOnItemClickListener(a aVar) {
        this.z = aVar;
    }
}

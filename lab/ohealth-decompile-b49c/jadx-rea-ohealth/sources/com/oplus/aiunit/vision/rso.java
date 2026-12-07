package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.List;

/* loaded from: classes2.dex */
public class rso {
    public b a;

    public static class a {
        public static final rso a = new rso();
    }

    public interface b {
        void a(WfStatusBean wfStatusBean);
    }

    public static rso a() {
        return a.a;
    }

    public void b(String str, String str2, int i) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.a(new WfStatusBean(str, str2, i));
        }
    }

    public void c(int i, List<Proto.WfEntity> list) {
        if (list == null || list.size() == 0) {
            hnp.g("WatchActionStatusListener", "[updateWfPackageStatus] wfEntityList=null,and return");
            return;
        }
        Proto.WfEntity wfEntity = list.get(0);
        String wfUnique = wfEntity.getWfUnique();
        String wfVersion = wfEntity.getWfVersion();
        hnp.a("WatchActionStatusListener", "[updateWfPackageStatus] eventType " + i + " unique " + wfUnique + " version " + wfVersion);
        if (i == 2) {
            b(wfUnique, wfVersion, 1);
        } else if (i == 1) {
            b(wfUnique, wfVersion, 2);
        } else if (i == 3) {
            b(wfUnique, wfVersion, 3);
        }
    }

    public void d(int i, List<Proto.WfEntity> list) {
        if (list == null || list.size() == 0) {
            hnp.g("WatchActionStatusListener", "[updateWfStyleAndCurrentStatus] wfEntityList=null,and return");
            return;
        }
        Proto.WfEntity wfEntity = list.get(0);
        String wfUnique = wfEntity.getWfUnique();
        String wfVersion = wfEntity.getWfVersion();
        hnp.a("WatchActionStatusListener", "[updateWfStyleAndCurrentStatus] eventType " + i + " unique " + wfUnique + " version " + wfVersion);
        if (i == 0) {
            b(wfUnique, wfVersion, 1);
        }
    }

    public void setStatusListener(b bVar) {
        this.a = bVar;
    }

    public rso() {
    }
}

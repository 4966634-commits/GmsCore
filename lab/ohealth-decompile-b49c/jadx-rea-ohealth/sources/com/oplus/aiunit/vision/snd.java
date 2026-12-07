package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.text.TextUtils;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class snd extends w71 {
    public Proto.DeviceInfo a;
    public List<BaseWatchFaceBean> b;
    public vfl c;
    public tzg d;

    public class a extends r6 {
        public final /* synthetic */ ComponentName c;
        public final /* synthetic */ int d;
        public final /* synthetic */ List e;
        public final /* synthetic */ vki f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Proto.WatchFaceMessage watchFaceMessage, ComponentName componentName, int i, List list, vki vkiVar) {
            super(watchFaceMessage);
            this.c = componentName;
            this.d = i;
            this.e = list;
            this.f = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() throws Throwable {
            WatchFaceBean watchFaceBeanA = rnp.j().g(snd.this.a).h().v().a(this.c.getPackageName(), this.c.getClassName(), this.d + 1, 0);
            if (watchFaceBeanA == null) {
                this.f.onError(new Throwable("addWatchFace target==null not installed"));
                return;
            }
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                ((BaseWatchFaceBean) it.next()).setCurrent(false);
            }
            watchFaceBeanA.setCurrent(true);
            this.e.add(watchFaceBeanA);
            this.f.onSuccess(Boolean.TRUE);
            g7l.a(-1, 4);
            fxe.c().f();
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
            this.f.onError(new Throwable("addWatchFace onSendFail()"));
        }
    }

    public class b extends r6 {
        public final /* synthetic */ List c;
        public final /* synthetic */ String d;
        public final /* synthetic */ eli e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Proto.WatchFaceMessage watchFaceMessage, List list, String str, eli eliVar) {
            super(watchFaceMessage);
            this.c = list;
            this.d = str;
            this.e = eliVar;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            ArrayList arrayList = new ArrayList();
            for (BaseWatchFaceBean baseWatchFaceBean : this.c) {
                int i = 0;
                while (true) {
                    if (i < snd.this.b.size()) {
                        if (TextUtils.equals(baseWatchFaceBean.getWfUnique(), ((BaseWatchFaceBean) snd.this.b.get(i)).getWfUnique())) {
                            BaseWatchFaceBean baseWatchFaceBean2 = (BaseWatchFaceBean) snd.this.b.remove(i);
                            baseWatchFaceBean2.setPositionIndex(baseWatchFaceBean.getPositionIndex());
                            baseWatchFaceBean2.setCurrentStyleIndex(baseWatchFaceBean.getCurrentStyleIndex());
                            arrayList.add(baseWatchFaceBean2);
                            break;
                        }
                        i++;
                    }
                }
            }
            snd.this.b.clear();
            snd.this.b.addAll(arrayList);
            Iterator it = snd.this.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BaseWatchFaceBean baseWatchFaceBean3 = (BaseWatchFaceBean) it.next();
                if (this.d.equalsIgnoreCase(baseWatchFaceBean3.getWfUnique())) {
                    baseWatchFaceBean3.setCurrent(true);
                    break;
                }
            }
            Collections.sort(snd.this.b);
            eli eliVar = this.e;
            if (eliVar != null) {
                eliVar.onSuccess(Boolean.TRUE);
            }
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
            eli eliVar = this.e;
            if (eliVar != null) {
                eliVar.onError(new Throwable("syncDateWithWatch onSendFail()"));
            }
        }
    }

    public class c extends r6 {
        public final /* synthetic */ vki c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.c = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            this.c.onSuccess(Boolean.TRUE);
            g7l.a(-1, 4);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
            this.c.onError(new Throwable("setCurrentSelectWatchFace onSendFail()"));
        }
    }

    public snd(Proto.DeviceInfo deviceInfo) {
        this.a = deviceInfo;
        this.b = rnp.j().f();
    }

    @Override // com.oplus.aiunit.vision.w71
    public void a(final BaseWatchFaceBean baseWatchFaceBean, eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.qnd
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.p(baseWatchFaceBean, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public void h(final String str, eli<Boolean> eliVar) {
        final List<BaseWatchFaceBean> listF = rnp.j().f();
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.ond
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.m(str, listF, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public final void i(List<? extends BaseWatchFaceBean> list, List<BaseWatchFaceBean> list2) {
        if (list != null) {
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= list2.size()) {
                    i2 = -1;
                    break;
                } else {
                    if (list2.get(i2).isCurrent()) {
                        hnp.a("BaseEventHelper", "[calPosition] --> originPosition=" + i2);
                        break;
                    }
                    i2++;
                }
            }
            if (i2 < 0) {
                hnp.a("BaseEventHelper", "[calPosition] --> not found , originPosition = 0");
            } else {
                i = i2;
            }
            if (list2.get(i).isSelected()) {
                hnp.a("BaseEventHelper", "[calPosition] --> originPosition selected, need to reset");
                int i3 = i + 1;
                while (true) {
                    if (i3 >= list2.size()) {
                        int i4 = i - 1;
                        while (true) {
                            if (i4 < 0) {
                                break;
                            }
                            BaseWatchFaceBean baseWatchFaceBean = list2.get(i4);
                            if (!baseWatchFaceBean.isSelected()) {
                                baseWatchFaceBean.setCurrent(true);
                                break;
                            }
                            i4--;
                        }
                    } else {
                        BaseWatchFaceBean baseWatchFaceBean2 = list2.get(i3);
                        if (!baseWatchFaceBean2.isSelected()) {
                            baseWatchFaceBean2.setCurrent(true);
                            break;
                        }
                        i3++;
                    }
                }
            }
            Iterator<BaseWatchFaceBean> it = list2.iterator();
            while (it.hasNext()) {
                BaseWatchFaceBean next = it.next();
                Iterator<? extends BaseWatchFaceBean> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (TextUtils.equals(next.getWfUnique(), it2.next().getWfUnique())) {
                        it.remove();
                    }
                }
            }
        }
    }

    public final String j(List<BaseWatchFaceBean> list) {
        String wfUnique = "";
        for (int i = 0; i < list.size(); i++) {
            BaseWatchFaceBean baseWatchFaceBean = list.get(i);
            if (baseWatchFaceBean.isCurrent()) {
                wfUnique = baseWatchFaceBean.getWfUnique();
                hnp.a("BaseEventHelper", "[calPresent] --> after reset , present=" + wfUnique);
            }
            baseWatchFaceBean.setPositionIndex(i);
        }
        return TextUtils.isEmpty(wfUnique) ? list.get(0).getWfUnique() : wfUnique;
    }

    public void k(final List<? extends BaseWatchFaceBean> list, final eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.pnd
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.n(list, eliVar, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    public final int l(String str, Proto.WatchFace watchFace) {
        if (watchFace.getPositionIndex() > -1 && !TextUtils.isEmpty(watchFace.getWatchFaceKey())) {
            return 1;
        }
        if (TextUtils.isEmpty(str) || watchFace.getPositionIndex() == -1) {
            return watchFace.getPositionIndex() == -1 ? 3 : 0;
        }
        return 2;
    }

    public final /* synthetic */ void m(String str, List list, vki vkiVar) throws Throwable {
        ComponentName componentNameB = bvo.b(str);
        if (componentNameB == null) {
            vkiVar.onError(new Throwable("addWatchFace componentName==null onSendFail()"));
            return;
        }
        Iterator it = list.iterator();
        int positionIndex = 0;
        while (it.hasNext()) {
            BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) it.next();
            if (baseWatchFaceBean.getPositionIndex() > positionIndex) {
                positionIndex = baseWatchFaceBean.getPositionIndex();
            }
        }
        Proto.WatchFacesActionEvent.Builder builderNewBuilder = Proto.WatchFacesActionEvent.newBuilder();
        Proto.WatchFace.Builder builderNewBuilder2 = Proto.WatchFace.newBuilder();
        builderNewBuilder2.setWatchFaceKey(str);
        builderNewBuilder2.setPositionIndex(positionIndex + 1);
        builderNewBuilder2.setStyleIndex(0);
        builderNewBuilder.setPresent(str);
        builderNewBuilder.setWatchFace(builderNewBuilder2.build());
        Proto.WatchFaceMessage watchFaceMessageC = qvo.c(4, Proto.MessageBody.newBuilder().setActionEvent(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageC, new a(watchFaceMessageC, componentNameB, positionIndex, list, vkiVar));
    }

    public final /* synthetic */ void n(List list, eli eliVar, vki vkiVar) throws Throwable {
        synchronized (snd.class) {
            try {
                ArrayList arrayList = new ArrayList();
                for (BaseWatchFaceBean baseWatchFaceBean : this.b) {
                    BaseWatchFaceBean baseWatchFaceBean2 = new BaseWatchFaceBean();
                    baseWatchFaceBean2.setCurrent(baseWatchFaceBean.isCurrent());
                    baseWatchFaceBean2.setWfUnique(baseWatchFaceBean.getWfUnique());
                    baseWatchFaceBean2.setPositionIndex(baseWatchFaceBean.getPositionIndex());
                    baseWatchFaceBean2.setCurrentStyleIndex(baseWatchFaceBean.getCurrentStyleIndex());
                    baseWatchFaceBean2.setSelected(baseWatchFaceBean.isSelected());
                    arrayList.add(baseWatchFaceBean2);
                }
                i(list, arrayList);
                String strJ = j(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (BaseWatchFaceBean baseWatchFaceBean3 : arrayList) {
                    arrayList2.add(Proto.WatchFace.newBuilder().setWatchFaceKey(baseWatchFaceBean3.getWfUnique()).setPositionIndex(baseWatchFaceBean3.getPositionIndex()).setStyleIndex(baseWatchFaceBean3.getCurrentStyleIndex()).build());
                }
                Proto.WatchFaceMessage watchFaceMessageC = qvo.c(3, Proto.MessageBody.newBuilder().setStatusSync(Proto.WatchFacesStatusSync.newBuilder().setPresent(strJ).addAllWatchFaces(arrayList2).build()).build());
                f6c.b().i(watchFaceMessageC, new b(watchFaceMessageC, arrayList, strJ, eliVar));
                vkiVar.onSuccess(Boolean.TRUE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void o(Proto.WatchFaceMessage watchFaceMessage, add addVar) throws Throwable {
        Proto.WatchFacesActionEvent actionEvent = watchFaceMessage.getBody().getActionEvent();
        String present = actionEvent.getPresent();
        Proto.WatchFace watchFace = actionEvent.getWatchFace();
        int iL = l(present, watchFace);
        hnp.a("BaseEventHelper", "From watch watchFaceBean present= " + actionEvent.getPresent() + " EventMode " + iL + " WatchFaceKey= " + watchFace.getWatchFaceKey() + " PositionIndex= " + watchFace.getPositionIndex() + " StyleIndex " + watchFace.getStyleIndex());
        if (iL == 1) {
            r(this.b, watchFace);
        } else if (iL == 2) {
            t(this.b, present);
        } else if (iL == 3) {
            s(watchFace, this.b);
        }
        Collections.sort(this.b);
        g7l.a(-1, 4);
        fxe.c().f();
    }

    public final /* synthetic */ void p(BaseWatchFaceBean baseWatchFaceBean, vki vkiVar) throws Throwable {
        Proto.WatchFacesActionEvent.Builder builderNewBuilder = Proto.WatchFacesActionEvent.newBuilder();
        builderNewBuilder.setPresent(baseWatchFaceBean.getWfUnique());
        Proto.WatchFaceMessage watchFaceMessageC = qvo.c(4, Proto.MessageBody.newBuilder().setActionEvent(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageC, new c(watchFaceMessageC, vkiVar));
    }

    public void q(final Proto.WatchFaceMessage watchFaceMessage) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.rnd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.o(watchFaceMessage, addVar);
            }
        }).D0(mqh.e()).h0(mqh.e()).c();
    }

    public final void r(List<BaseWatchFaceBean> list, Proto.WatchFace watchFace) {
        WatchFaceBean watchFaceBeanB = this.d.v().b(watchFace);
        if (watchFaceBeanB != null) {
            hnp.d("BaseEventHelper", "[onGetChangeStyleOrAddWf] --> " + watchFaceBeanB.toString());
            for (int i = 0; i < list.size(); i++) {
                BaseWatchFaceBean baseWatchFaceBean = list.get(i);
                baseWatchFaceBean.setCurrent(false);
                if (TextUtils.equals(watchFaceBeanB.getWfUnique(), baseWatchFaceBean.getWfUnique())) {
                    baseWatchFaceBean.setCurrent(true);
                    baseWatchFaceBean.setPositionIndex(watchFace.getPositionIndex());
                    baseWatchFaceBean.setCurrentStyleIndex(watchFace.getStyleIndex());
                    hnp.a("BaseEventHelper", "[setWatchFaceStyleOrAdd] --> is already in list, change style to " + watchFace.getStyleIndex());
                    return;
                }
            }
            hnp.a("BaseEventHelper", "[setWatchFaceStyleOrAdd] --> add " + watchFaceBeanB.getWfUnique());
            watchFaceBeanB.setCurrent(true);
            list.add(watchFaceBeanB);
        }
    }

    public final void s(Proto.WatchFace watchFace, List<BaseWatchFaceBean> list) {
        String watchFaceKey = watchFace.getWatchFaceKey();
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                i = -1;
                break;
            }
            BaseWatchFaceBean baseWatchFaceBean = list.get(i);
            if (watchFaceKey.equals(baseWatchFaceBean.getWfUnique())) {
                baseWatchFaceBean.setCurrent(false);
                list.remove(i);
                hnp.a("BaseEventHelper", "[deleteWatchFace] --> remove removeItemPos= " + i + " name=" + baseWatchFaceBean.getWfUnique());
                break;
            }
            i++;
        }
        if (i == -1) {
            return;
        }
        boolean z = true;
        for (int i2 = 0; i2 < list.size(); i2++) {
            z = z && list.get(i2).isSelected();
        }
        int size = list.size();
        hnp.a("BaseEventHelper", "[deleteWatchFace] size= " + size + " removeItemPos " + i);
        if (i >= size) {
            i--;
        }
        BaseWatchFaceBean baseWatchFaceBean2 = list.get(i);
        baseWatchFaceBean2.setCurrent(true);
        if (z) {
            baseWatchFaceBean2.setSelected(false);
        }
        ComponentName componentNameB = bvo.b(watchFaceKey);
        if (componentNameB != null) {
            String packageName = componentNameB.getPackageName();
            if (!TextUtils.equals("com.heytap.wearable.watchface", packageName)) {
                hnp.a("BaseEventHelper", "[deleteWatchFace]   packageName " + packageName);
                hnh.m(this.c.t()).z("sp_tag_version_time" + packageName, 0);
            }
        }
        hnp.a("BaseEventHelper", "[deleteWatchFace] watchFaceBean= " + baseWatchFaceBean2);
    }

    public final void t(List<BaseWatchFaceBean> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            BaseWatchFaceBean baseWatchFaceBean = list.get(i);
            baseWatchFaceBean.setCurrent(false);
            if (!TextUtils.isEmpty(str) && str.equals(baseWatchFaceBean.getWfUnique())) {
                hnp.a("BaseEventHelper", "[setWatchFaceCurrent] --> setCurrent " + baseWatchFaceBean.getWfUnique());
                baseWatchFaceBean.setCurrent(true);
            }
        }
    }

    public snd(Proto.DeviceInfo deviceInfo, List<BaseWatchFaceBean> list, vfl vflVar, tzg tzgVar) {
        this.a = deviceInfo;
        this.b = list;
        this.c = vflVar;
        this.d = tzgVar;
    }
}

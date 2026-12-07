package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.model;

import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.protocol.workout.WorkoutProto$CustomSports;
import com.heytap.health.protocol.workout.WorkoutProto$CustomSportsList;
import com.heytap.health.protocol.workout.WorkoutProto$SportType;
import com.heytap.health.protocol.workout.WorkoutProto$SportsDataItem;
import com.heytap.health.protocol.workout.WorkoutProto$SportsPageData;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter.CustomizeListAdapter;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeDataBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeNameBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.model.CustomizeListViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.ch4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.n1e;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.zg4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class CustomizeListViewModel extends BaseViewModel {
    public MutableLiveData<List<CustomizeNameBean>> j = new MutableLiveData<>();
    public String k;

    public static class CustomizeListViewModelFactory implements ViewModelProvider.Factory {
        public String a;

        public CustomizeListViewModelFactory(String str) {
            this.a = str;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new CustomizeListViewModel(this.a);
        }
    }

    public CustomizeListViewModel(String str) {
        this.k = str;
    }

    public static /* synthetic */ void o(Boolean bool) {
    }

    public LiveData<List<CustomizeNameBean>> A(final int i) {
        WorkoutProto$SportType workoutProto$SportTypeBuild = WorkoutProto$SportType.newBuilder().setType(0).build();
        f2b.c("CustomizeListViewModel", "getListData-->" + n1e.a(workoutProto$SportTypeBuild));
        jz0.n().A(new MessageEvent(4, 18, workoutProto$SportTypeBuild.toByteArray()), AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, new kjc() { // from class: com.oplus.aiunit.vision.jh4
            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a aVar) {
                this.a.E(i, aVar);
            }
        });
        return this.j;
    }

    public void B(int i, CustomizeListAdapter customizeListAdapter, final CustomizeNameBean customizeNameBean) {
        List<CustomizeNameBean> listT = customizeListAdapter.t();
        boolean zIsEmpty = listT.get(0).isEmpty();
        if (zIsEmpty) {
            listT.clear();
        }
        final boolean z = i == -1;
        if (z) {
            listT.add(0, customizeNameBean);
            if (zIsEmpty) {
                customizeListAdapter.notifyDataSetChanged();
            } else {
                customizeListAdapter.notifyItemInserted(0);
            }
        } else {
            listT.set(i, customizeNameBean);
            customizeListAdapter.notifyItemChanged(i);
        }
        n(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.nh4
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.F(z, customizeNameBean, addVar);
            }
        }).D0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.oh4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                CustomizeListViewModel.o((Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.ph4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f2b.g("CustomizeListViewModel", "insertedOrUpdateData--->error:" + ((Throwable) obj).getMessage());
            }
        }));
    }

    public final /* synthetic */ void C(kjc.a aVar, int i, add addVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        try {
            try {
                MessageEvent messageEventC = aVar.c();
                if (messageEventC != null) {
                    WorkoutProto$CustomSportsList from = WorkoutProto$CustomSportsList.parseFrom(messageEventC.getData());
                    f2b.c("CustomizeListViewModel", "getListData-->" + n1e.a(from));
                    List<WorkoutProto$CustomSports> dataList = from.getDataList();
                    if (dataList != null && dataList.size() > 0) {
                        for (WorkoutProto$CustomSports workoutProto$CustomSports : dataList) {
                            int sportCategory = workoutProto$CustomSports.getSportCategory();
                            CustomizeNameBean customizeNameBean = new CustomizeNameBean(workoutProto$CustomSports.getId());
                            customizeNameBean.setName(workoutProto$CustomSports.getName());
                            customizeNameBean.setStyle(sportCategory);
                            customizeNameBean.setDataType(i);
                            customizeNameBean.setMac(this.k);
                            x(workoutProto$CustomSports, customizeNameBean);
                            y(workoutProto$CustomSports.getNormalSlectedDataList(), customizeNameBean);
                            H(workoutProto$CustomSports, customizeNameBean);
                            arrayList.add(customizeNameBean);
                        }
                    }
                }
                zg4.f(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    int style = ((CustomizeNameBean) it.next()).getStyle();
                    boolean z = i == 2;
                    if ((z && !bfk.b(style)) || (!z && bfk.b(style))) {
                        it.remove();
                    }
                }
            } catch (Exception e) {
                f2b.g("CustomizeListViewModel", "getListData()  connect--->error:" + e.getMessage());
                zg4.f(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    int style2 = ((CustomizeNameBean) it2.next()).getStyle();
                    boolean z2 = i == 2;
                    if ((z2 && !bfk.b(style2)) || (!z2 && bfk.b(style2))) {
                        it2.remove();
                    }
                }
            }
            if (arrayList.size() == 0) {
                arrayList.add(z());
            }
            addVar.onNext(arrayList);
            addVar.onComplete();
        } catch (Throwable th) {
            zg4.f(arrayList);
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                int style3 = ((CustomizeNameBean) it3.next()).getStyle();
                boolean z3 = i == 2;
                if ((z3 && !bfk.b(style3)) || (!z3 && bfk.b(style3))) {
                    it3.remove();
                }
            }
            throw th;
        }
    }

    public final /* synthetic */ void D(List list) throws Throwable {
        f2b.c("CustomizeListViewModel", "getListData()  connect--->" + list.size());
        this.j.postValue(list);
    }

    public final /* synthetic */ void E(final int i, final kjc.a aVar) {
        n(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.kh4
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.C(aVar, i, addVar);
            }
        }).D0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.lh4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.D((List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.mh4
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f2b.g("CustomizeListViewModel", "getListData()  connect error--->" + ((Throwable) obj).getMessage());
            }
        }));
    }

    public final /* synthetic */ void F(boolean z, CustomizeNameBean customizeNameBean, add addVar) throws Throwable {
        f2b.c("CustomizeListViewModel", "insertedOrUpdateData-->isAdd:" + z);
        customizeNameBean.setMac(this.k);
        customizeNameBean.setDataType(2);
        if (z) {
            zg4.e(customizeNameBean);
        } else {
            zg4.i(customizeNameBean);
        }
        WorkoutProto$CustomSports pb = customizeNameBean.toPb();
        f2b.c("CustomizeListViewModel", "addOrUpdateCustomize()--->" + n1e.a(pb));
        lo4.devicePrimary.messageApi.b(new MessageEvent(4, 17, pb.toByteArray()));
        addVar.onNext(Boolean.TRUE);
        addVar.onComplete();
    }

    public void G(int i, CustomizeListAdapter customizeListAdapter) {
        List<CustomizeNameBean> listT = customizeListAdapter.t();
        listT.remove(i);
        if (listT.size() != 0) {
            customizeListAdapter.notifyItemRemoved(i);
        } else {
            listT.add(z());
            customizeListAdapter.notifyDataSetChanged();
        }
    }

    public final void H(WorkoutProto$CustomSports workoutProto$CustomSports, CustomizeNameBean customizeNameBean) {
        int style = customizeNameBean.getStyle();
        customizeNameBean.setMaxSelect(bfk.b(style) ? ch4.k(style) : workoutProto$CustomSports.getMaxSelect());
    }

    public final void w(List<WorkoutProto$SportsDataItem> list, List<CustomizeDataBean> list2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (WorkoutProto$SportsDataItem workoutProto$SportsDataItem : list) {
            if (workoutProto$SportsDataItem.getType() != -1) {
                list2.add(new CustomizeDataBean(workoutProto$SportsDataItem.getName(), workoutProto$SportsDataItem.getType(), z));
            }
        }
    }

    public final void x(WorkoutProto$CustomSports workoutProto$CustomSports, CustomizeNameBean customizeNameBean) {
        ArrayList arrayList = new ArrayList();
        for (WorkoutProto$SportsPageData workoutProto$SportsPageData : workoutProto$CustomSports.getSlectedDataList()) {
            CustomizeBean customizeBean = new CustomizeBean(workoutProto$SportsPageData.getPageNum());
            ArrayList arrayList2 = new ArrayList();
            w(workoutProto$SportsPageData.getDataItemList(), arrayList2, true);
            w(workoutProto$CustomSports.getSupportDataList(), arrayList2, false);
            customizeBean.setCustomizeDataBeans(arrayList2);
            arrayList.add(customizeBean);
        }
        customizeNameBean.setCustomizeBeans(arrayList);
    }

    public final void y(List<WorkoutProto$SportsPageData> list, CustomizeNameBean customizeNameBean) {
        if (list == null || list.isEmpty()) {
            return;
        }
        LinkedList linkedList = new LinkedList(list);
        for (CustomizeBean customizeBean : customizeNameBean.getCustomizeBeans()) {
            int index = customizeBean.getIndex();
            Iterator it = linkedList.iterator();
            while (true) {
                if (it.hasNext()) {
                    WorkoutProto$SportsPageData workoutProto$SportsPageData = (WorkoutProto$SportsPageData) it.next();
                    if (index == workoutProto$SportsPageData.getPageNum()) {
                        ArrayList arrayList = new ArrayList();
                        w(workoutProto$SportsPageData.getDataItemList(), arrayList, true);
                        customizeBean.setNormalSelectData(arrayList);
                        it.remove();
                        break;
                    }
                }
            }
        }
    }

    @NotNull
    public CustomizeNameBean z() {
        CustomizeNameBean customizeNameBean = new CustomizeNameBean("");
        customizeNameBean.setType(1);
        return customizeNameBean;
    }
}

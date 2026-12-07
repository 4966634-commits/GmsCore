package com.heytap.health.settings.watch.preferences.quickcenter;

import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.protocol.dm.DMProto$AppItem;
import com.heytap.health.protocol.dm.DMProto$CommonError;
import com.heytap.health.protocol.dm.DMProto$DeviceAppData;
import com.heytap.health.settings.watch.preferences.dragutils.DragItemBean;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lha;
import com.oplus.aiunit.vision.mz0;
import com.oplus.aiunit.vision.nk6;
import com.oplus.aiunit.vision.zfd;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class QuickCenterRepository {
    public MutableLiveData<nk6> a;
    public MutableLiveData<Integer> b;
    public String c;
    public zfd d = new a();

    public class a implements zfd {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00f1  */
        @Override // com.oplus.aiunit.vision.zfd
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(int i, int i2, byte[] bArr) throws Throwable {
            ArrayList arrayList;
            Throwable th;
            Exception e;
            nk6 nk6Var;
            if (i == 1) {
                if (i2 != 74) {
                    if (i2 == 75) {
                        try {
                            try {
                                DMProto$CommonError from = DMProto$CommonError.parseFrom(bArr);
                                f2b.c("QuickCenterRepository", "receive setQuickCenter:" + from.getErrorCode());
                                int errorCode = from.getErrorCode();
                                if (QuickCenterRepository.this.b != null) {
                                    QuickCenterRepository.this.b.postValue(Integer.valueOf(errorCode));
                                    return;
                                }
                                return;
                            } catch (Exception e2) {
                                f2b.g("QuickCenterRepository", "receive setQuickCenter exception:" + e2.getMessage());
                                if (QuickCenterRepository.this.b != null) {
                                    QuickCenterRepository.this.b.postValue(Integer.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE));
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th2) {
                            if (QuickCenterRepository.this.b != null) {
                                QuickCenterRepository.this.b.postValue(Integer.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE));
                            }
                            throw th2;
                        }
                    }
                    return;
                }
                try {
                    arrayList = new ArrayList();
                    try {
                        try {
                            DMProto$DeviceAppData from2 = DMProto$DeviceAppData.parseFrom(bArr);
                            int i3 = 0;
                            for (int i4 = 0; i4 < from2.getDataCount(); i4++) {
                                DragItemBean dragItemBean = new DragItemBean();
                                DMProto$AppItem data = from2.getData(i4);
                                dragItemBean.setId(data.getId());
                                dragItemBean.setName(lha.a.d(data.getName()));
                                dragItemBean.setState(data.getState());
                                if (data.getId() == 0) {
                                    dragItemBean.setCancelable(false);
                                    dragItemBean.setMoved(false);
                                    arrayList.add(0, dragItemBean);
                                } else {
                                    dragItemBean.setCancelable(data.getId() != 25);
                                    if (dragItemBean.getBooleanState()) {
                                        arrayList.add(i3, dragItemBean);
                                    } else {
                                        arrayList.add(arrayList.size(), dragItemBean);
                                        f2b.c("QuickCenterRepository", "receive quickCenter:" + dragItemBean);
                                    }
                                }
                                i3++;
                                f2b.c("QuickCenterRepository", "receive quickCenter:" + dragItemBean);
                            }
                            QuickCenterRepository.this.g(arrayList);
                        } catch (Exception e3) {
                            e = e3;
                            f2b.g("QuickCenterRepository", "parse ControlItem error:" + e.getMessage());
                            if (QuickCenterRepository.this.a != null) {
                                f2b.c("QuickCenterRepository", "receive getQuickCenter: postValue");
                                nk6Var = new nk6(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, arrayList);
                                QuickCenterRepository.this.a.postValue(nk6Var);
                            }
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (QuickCenterRepository.this.a != null) {
                            f2b.c("QuickCenterRepository", "receive getQuickCenter: postValue");
                            QuickCenterRepository.this.a.postValue(new nk6(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, arrayList));
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    arrayList = null;
                    e = e4;
                } catch (Throwable th4) {
                    arrayList = null;
                    th = th4;
                    if (QuickCenterRepository.this.a != null) {
                    }
                    throw th;
                }
                if (QuickCenterRepository.this.a != null) {
                    f2b.c("QuickCenterRepository", "receive getQuickCenter: postValue");
                    nk6Var = new nk6(100000, arrayList);
                    QuickCenterRepository.this.a.postValue(nk6Var);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.zfd
        public void b(int i, int i2, byte[] bArr) {
            if (i == 1) {
                if (i2 == 74) {
                    f2b.c("QuickCenterRepository", "receive getQuickCenter timeout");
                    if (QuickCenterRepository.this.a != null) {
                        QuickCenterRepository.this.a.postValue(new nk6(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_START_FAILED_VALUE, null));
                        return;
                    }
                    return;
                }
                if (i2 == 75) {
                    f2b.c("QuickCenterRepository", "receive setQuickCenter timeout");
                    if (QuickCenterRepository.this.b != null) {
                        QuickCenterRepository.this.b.postValue(Integer.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_START_FAILED_VALUE));
                    }
                }
            }
        }
    }

    public void c() {
        mz0.h().B(1, this.d);
    }

    public List<DragItemBean> d() {
        return (List) new Gson().fromJson(hnh.m("PreferenceSetttings").t("QuickCenter/" + this.c), new TypeToken<List<DragItemBean>>() { // from class: com.heytap.health.settings.watch.preferences.quickcenter.QuickCenterRepository.2
        }.getType());
    }

    public void e(String str) {
        this.c = str;
        mz0.h().l(1, this.d);
    }

    public void f(MutableLiveData<nk6> mutableLiveData) {
        f2b.c("QuickCenterRepository", "queryQuickCenterList");
        this.a = mutableLiveData;
        mz0.h().i();
    }

    public void g(List<DragItemBean> list) {
        String json = new Gson().toJson(list);
        hnh.m("PreferenceSetttings").B("QuickCenter/" + this.c, json);
    }

    public void h(List<DragItemBean> list, MutableLiveData<Integer> mutableLiveData) {
        if (list == null) {
            f2b.v("QuickCenterRepository", "updateQuickCenterList: list is null");
            return;
        }
        this.b = mutableLiveData;
        DMProto$DeviceAppData.Builder builderNewBuilder = DMProto$DeviceAppData.newBuilder();
        for (int i = 0; i < list.size(); i++) {
            DragItemBean dragItemBean = list.get(i);
            builderNewBuilder.addData(DMProto$AppItem.newBuilder().setId(dragItemBean.getId()).setName(dragItemBean.getName()).setState(dragItemBean.getState()).build());
        }
        mz0.h().A(builderNewBuilder.build());
    }
}

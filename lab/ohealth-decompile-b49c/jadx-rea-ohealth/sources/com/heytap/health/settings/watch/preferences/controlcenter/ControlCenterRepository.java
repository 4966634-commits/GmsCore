package com.heytap.health.settings.watch.preferences.controlcenter;

import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.protocol.dm.DMProto$CommonError;
import com.heytap.health.protocol.dm.DMProto$ControlCenterData;
import com.heytap.health.protocol.dm.DMProto$ControlItem;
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
public class ControlCenterRepository {
    public MutableLiveData<nk6> a;
    public MutableLiveData<Integer> b;
    public String c;
    public zfd d = new a();

    public class a implements zfd {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
        /* JADX WARN: Type inference failed for: r12v10 */
        /* JADX WARN: Type inference failed for: r12v13, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r12v16 */
        @Override // com.oplus.aiunit.vision.zfd
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(int i, int i2, byte[] bArr) throws Throwable {
            ?? r12;
            Throwable th;
            ArrayList arrayList;
            Exception e;
            nk6 nk6Var;
            if (i == 1) {
                if (i2 != 47) {
                    if (i2 == 48) {
                        try {
                            try {
                                DMProto$CommonError from = DMProto$CommonError.parseFrom(bArr);
                                f2b.c("ControlCenterRepository", "receive setControlCenter:" + from.getErrorCode());
                                int errorCode = from.getErrorCode();
                                if (ControlCenterRepository.this.b != null) {
                                    ControlCenterRepository.this.b.postValue(Integer.valueOf(errorCode));
                                    return;
                                }
                                return;
                            } catch (Exception e2) {
                                f2b.g("ControlCenterRepository", "receive setControlCenter exception:" + e2.getMessage());
                                if (ControlCenterRepository.this.b != null) {
                                    ControlCenterRepository.this.b.postValue(Integer.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE));
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th2) {
                            if (ControlCenterRepository.this.b != null) {
                                ControlCenterRepository.this.b.postValue(Integer.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE));
                            }
                            throw th2;
                        }
                    }
                    return;
                }
                try {
                    try {
                        arrayList = new ArrayList();
                        try {
                            DMProto$ControlCenterData from2 = DMProto$ControlCenterData.parseFrom(bArr);
                            int i3 = 0;
                            for (int i4 = 0; i4 < from2.getDataCount(); i4++) {
                                DMProto$ControlItem data = from2.getData(i4);
                                DragItemBean dragItemBean = new DragItemBean();
                                dragItemBean.setId(data.getId());
                                dragItemBean.setName(lha.a.e(data.getName()));
                                dragItemBean.setState(data.getState());
                                if (data.getId() == 5) {
                                    dragItemBean.setCancelable(false);
                                }
                                if (dragItemBean.getBooleanState()) {
                                    arrayList.add(i3, dragItemBean);
                                    i3++;
                                } else {
                                    arrayList.add(arrayList.size(), dragItemBean);
                                }
                                f2b.c("ControlCenterRepository", "receive ControlCenter:" + dragItemBean);
                            }
                            ControlCenterRepository.this.g(arrayList);
                        } catch (Exception e3) {
                            e = e3;
                            f2b.g("ControlCenterRepository", "parse ControlItem error:" + e.getMessage());
                            if (ControlCenterRepository.this.a != null) {
                                f2b.c("ControlCenterRepository", "receive getControlCenter: postValue");
                                nk6Var = new nk6(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, arrayList);
                                ControlCenterRepository.this.a.postValue(nk6Var);
                            }
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r12 = i2;
                        if (ControlCenterRepository.this.a != null) {
                            f2b.c("ControlCenterRepository", "receive getControlCenter: postValue");
                            ControlCenterRepository.this.a.postValue(new nk6(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, r12));
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    arrayList = null;
                    e = e4;
                } catch (Throwable th4) {
                    r12 = 0;
                    th = th4;
                    if (ControlCenterRepository.this.a != null) {
                    }
                    throw th;
                }
                if (ControlCenterRepository.this.a != null) {
                    f2b.c("ControlCenterRepository", "receive getControlCenter: postValue");
                    nk6Var = new nk6(100000, arrayList);
                    ControlCenterRepository.this.a.postValue(nk6Var);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.zfd
        public void b(int i, int i2, byte[] bArr) {
            if (i == 1) {
                if (i2 == 47) {
                    f2b.c("ControlCenterRepository", "receive getControlCenter timeout");
                    if (ControlCenterRepository.this.a != null) {
                        ControlCenterRepository.this.a.postValue(new nk6(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_START_FAILED_VALUE, null));
                        return;
                    }
                    return;
                }
                if (i2 == 48) {
                    f2b.c("ControlCenterRepository", "receive setControlCenter timeout");
                    if (ControlCenterRepository.this.b != null) {
                        ControlCenterRepository.this.b.postValue(Integer.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_START_FAILED_VALUE));
                    }
                }
            }
        }
    }

    public void c() {
        mz0.h().B(1, this.d);
    }

    public List<DragItemBean> d() {
        return (List) new Gson().fromJson(hnh.m("PreferenceSetttings").t("ControlCenter/" + this.c), new TypeToken<List<DragItemBean>>() { // from class: com.heytap.health.settings.watch.preferences.controlcenter.ControlCenterRepository.2
        }.getType());
    }

    public void e(String str) {
        this.c = str;
        mz0.h().l(1, this.d);
    }

    public void f(MutableLiveData<nk6> mutableLiveData) {
        f2b.c("ControlCenterRepository", "queryControlCenterData");
        this.a = mutableLiveData;
        mz0.h().f();
    }

    public void g(List<DragItemBean> list) {
        String json = new Gson().toJson(list);
        hnh.m("PreferenceSetttings").B("ControlCenter/" + this.c, json);
    }

    public void h(List<DragItemBean> list, MutableLiveData<Integer> mutableLiveData) {
        if (list == null) {
            f2b.v("ControlCenterRepository", "uppdateControlCenterData: list is null");
            return;
        }
        f2b.c("ControlCenterRepository", "uppdateControlCenterData");
        this.b = mutableLiveData;
        DMProto$ControlCenterData.Builder builderNewBuilder = DMProto$ControlCenterData.newBuilder();
        for (int i = 0; i < list.size(); i++) {
            DragItemBean dragItemBean = list.get(i);
            builderNewBuilder.addData(DMProto$ControlItem.newBuilder().setId(dragItemBean.getId()).setName(dragItemBean.getName()).setState(dragItemBean.getState()).build());
        }
        mz0.h().y(builderNewBuilder.build());
    }
}

package com.heytap.sporthealth.blib.basic;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.mi1;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qxn;
import io.reactivex.rxjava3.disposables.a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class BasicRecvLoadMoreViewModel<DA extends JViewBean> extends BasicViewModel<List<DA>> {
    public static String o;
    public String l;
    public int m;
    public Object n;

    public BasicRecvLoadMoreViewModel() {
        this.m = 1;
    }

    public void A(Throwable th) {
        qxn.f(th);
        if (this.m == 1) {
            this.i.postValue(NetResult.newNetResultError());
        } else {
            iha.a(" onNetError : up load error");
            this.i.postValue(NetResult.newNetResultLoadMoreFail());
        }
    }

    public void B(NetResult<List<DA>> netResult) {
        C(netResult, netResult.hasNextPage);
    }

    public final void C(NetResult<List<DA>> netResult, boolean z) {
        if (this.m == 1) {
            netResult.asLoadSucceed(z);
        } else if (z) {
            netResult.asLoadMoreSucceed();
        } else {
            netResult.asLoadMoreFinish();
        }
        this.i.postValue(netResult);
    }

    public final void D(List<DA> list) {
        E(list, true);
    }

    public final void E(List<DA> list, boolean z) {
        NetResult<DA> netResultNewNetResultSuccess = NetResult.newNetResultSuccess(list);
        if (this.m == 1) {
            netResultNewNetResultSuccess.asLoadSucceed(z);
        } else if (z) {
            netResultNewNetResultSuccess.asLoadMoreSucceed();
        } else {
            netResultNewNetResultSuccess.asLoadMoreFinish();
        }
        this.i.postValue(netResultNewNetResultSuccess);
    }

    public void F(final String str) {
        iha.a("search key ：" + str);
        o(ocd.d0(1).F(new mi1(this)).D0(oc0.b()).s(1L, TimeUnit.SECONDS).d(new a04() { // from class: com.oplus.aiunit.vision.pi1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.y(str, obj);
            }
        }));
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        o = "";
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicViewModel
    public a r(Object obj) {
        return ocd.d0(1).F(new mi1(this)).s(1L, TimeUnit.SECONDS).b(new a04() { // from class: com.oplus.aiunit.vision.ni1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj2) throws Throwable {
                this.i.x(obj2);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.oi1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj2) {
                this.i.A((Throwable) obj2);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicViewModel
    public final LiveData<NetResult<List<DA>>> s(Object obj) {
        if (this.n != obj) {
            this.m = 1;
        }
        this.n = obj;
        return super.s(obj);
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicViewModel
    public final void t(a aVar) {
        if (this.m == 1) {
            super.t(aVar);
        }
    }

    public final void w(List<DA> list) {
        this.m = 1;
        if (TextUtils.isEmpty(o)) {
            s(this.n);
        } else {
            F(o);
        }
    }

    public final /* synthetic */ void x(Object obj) throws Throwable {
        B(z());
    }

    public final /* synthetic */ void y(String str, Object obj) throws Throwable {
        this.l = str;
        B(z());
    }

    public NetResult<List<DA>> z() {
        return NetResult.newNetResultSuccess(new ArrayList());
    }

    public BasicRecvLoadMoreViewModel(Application application, Object obj) {
        super(application, obj);
        this.m = 1;
    }
}

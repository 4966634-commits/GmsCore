package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumHomeActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public class s00 extends m00 {
    public ufl m;
    public int n;
    public List<ImageItem> o;
    public boolean p;
    public Class q;

    public static /* synthetic */ void u(Map map, ImageItem imageItem) {
        kc4 kc4Var = (kc4) map.get(imageItem.mUriPath);
        if (kc4Var != null) {
            imageItem.mExtraParams = kc4Var.b();
        }
    }

    public final /* synthetic */ void A(Context context, List list) throws Throwable {
        Intent intent = new Intent(context, (Class<?>) this.q);
        intent.putExtra("bundle_return_album_type", 0);
        intent.putExtra("bundle_return_album_is_modify", this.p);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        context.startActivity(intent);
        ((Activity) context).finish();
    }

    public final void B() {
        this.o = a3a.g().j();
        j().f0(this.o);
    }

    @Override // com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        super.k(intent);
        this.n = oea.e(intent, "bundle_from_page", 0);
        this.p = oea.b(intent, "bundle_return_album_is_modify", false);
        Class<AlbumHomeActivity> cls = (Class) oea.g(intent, "bundle_des_class");
        if (cls == null) {
            cls = AlbumHomeActivity.class;
        }
        this.q = cls;
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        ufl uflVarN = onp.l().j(onp.l().h()).n();
        this.m = uflVarN;
        y(uflVarN.h());
        B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.m00
    public void t(final Map<Integer, kc4> map) {
        hnp.a("AlbumCutPresenter", "[sendAdjustedFiles] mHadAdjustedMap " + map);
        final Context contextI = i();
        if (contextI == 0) {
            return;
        }
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.p00
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.z(map, addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(sv0.b(ac0.j((LifecycleOwner) contextI, Lifecycle.Event.ON_DESTROY)))).d(new a04() { // from class: com.oplus.aiunit.vision.q00
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.A(contextI, (List) obj);
            }
        });
    }

    public final List<ImageItem> x(Map<Integer, kc4> map, List<ImageItem> list) throws Throwable {
        Set<Map.Entry<Integer, kc4>> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        boolean z = list == null;
        final HashMap map2 = new HashMap();
        Iterator<Map.Entry<Integer, kc4>> it = setEntrySet.iterator();
        while (it.hasNext()) {
            kc4 value = it.next().getValue();
            String strC = value.c();
            in1.I(value.a(), this.m.i(p6b.b(strC) + ".jpg"));
            if (z) {
                ImageItem imageItem = new ImageItem();
                imageItem.mUriPath = strC;
                imageItem.mExtraParams = value.b();
                arrayList.add(imageItem);
            }
            map2.put(strC, value);
        }
        if (list != null && !list.isEmpty()) {
            list.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.r00
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    s00.u(map2, (ImageItem) obj);
                }
            });
        }
        return z ? arrayList : list;
    }

    public final void y(String str) {
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public final /* synthetic */ void z(Map map, add addVar) throws Throwable {
        List<ImageItem> listX;
        if (this.n == 1) {
            listX = x(map, this.o);
        } else {
            listX = x(map, null);
            a3a.g().p(listX);
        }
        hnp.a("AlbumCutPresenter", "[sendAdjustedFiles] filePaths " + listX);
        addVar.onNext(listX);
    }
}

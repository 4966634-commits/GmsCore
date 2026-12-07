package com.heytap.health.settings.me.setting;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.setting.CacheActivity;
import com.heytap.health.settings.me.setting.CacheAdapter;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.cpb;
import com.oplus.aiunit.vision.dn7;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.lk2;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.wdd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class CacheActivity extends BaseActivity {
    public static final String l = "CacheActivity";
    public RecyclerView i;
    public CacheAdapter j;
    public List<Map<String, Object>> k = new ArrayList();

    public class a implements bed<Map<String, String>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Map<String, String> map) {
            CacheActivity.this.Ia(map.get("othersFileSize"));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ int i;

        public b(int i) {
            this.i = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            CacheActivity.this.Ja(this.i);
            dialogInterface.dismiss();
        }
    }

    public class c implements bed<Boolean> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Boolean bool) {
            if (bool.booleanValue()) {
                ((Map) CacheActivity.this.k.get(0)).clear();
                ((Map) CacheActivity.this.k.get(0)).put(Constant.FILE_SIZE, "0");
                ((Map) CacheActivity.this.k.get(0)).put("fileUnit", "B");
                ((Map) CacheActivity.this.k.get(0)).put("isLoadingShow", Boolean.FALSE);
                CacheActivity.this.j.notifyItemChanged(0);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            iin.e(((BaseActivity) CacheActivity.this).mContext.getString(R$string.settings_clean_cache_fail));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    private void Ca() {
        Fa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ja(int i) {
        if (i == 3) {
            this.k.get(0).clear();
            this.k.get(0).put(Constant.FILE_SIZE, "");
            this.k.get(0).put("fileUnit", "");
            this.k.get(0).put("isLoadingShow", Boolean.TRUE);
            this.j.notifyDataSetChanged();
        }
        za(i);
    }

    private void initView() {
        this.i = (RecyclerView) findViewById(R$id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.i.setLayoutManager(linearLayoutManager);
        CacheAdapter cacheAdapter = new CacheAdapter(this, this.k);
        this.j = cacheAdapter;
        this.i.setAdapter(cacheAdapter);
        this.j.setOnItemClickListener(new CacheAdapter.b() { // from class: com.oplus.aiunit.vision.hk2
            @Override // com.heytap.health.settings.me.setting.CacheAdapter.b
            public final void a(int i) {
                this.a.Da(i);
            }
        });
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_clear_cache);
        initToolbar(this.mToolbar, true);
    }

    public static /* synthetic */ void qa(add addVar) {
        String str = l;
        f2b.o(str, "delete operation files begin");
        cpb.b(new dn7.a().s(Environment.DIRECTORY_DOWNLOADS + "/SportHealth/Operation/ActInfo/").v());
        f2b.o(str, "delete operation files finish");
        addVar.onNext(Boolean.TRUE);
        addVar.onComplete();
    }

    public final void Aa() {
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.jk2
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                CacheActivity.qa(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this))).subscribe(new c());
    }

    public final Map<String, Object> Ba(String str) {
        String str2;
        String strReplaceAll;
        if (str.endsWith("K")) {
            strReplaceAll = str.replaceAll("K", "");
            str2 = "KB";
        } else if (str.endsWith("M")) {
            strReplaceAll = str.replaceAll("M", "");
            str2 = "MB";
        } else if (str.endsWith("G")) {
            strReplaceAll = str.replaceAll("G", "");
            str2 = "GB";
        } else {
            String strReplaceAll2 = str.replaceAll("B", "");
            str2 = "B";
            strReplaceAll = strReplaceAll2;
        }
        HashMap map = new HashMap();
        map.put(Constant.FILE_SIZE, strReplaceAll);
        map.put("fileUnit", str2);
        return map;
    }

    public final /* synthetic */ void Ea(add addVar) throws Throwable {
        addVar.onNext(wa());
        addVar.onComplete();
    }

    public final void Fa() {
        ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ik2
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.Ea(addVar);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this))).subscribe(new a());
    }

    /* renamed from: Ga, reason: merged with bridge method [inline-methods] */
    public void Da(int i) {
        f2b.c(l, "onClick item : " + i);
        if (i != 0) {
            return;
        }
        if (xa()) {
            iin.e(this.mContext.getString(R$string.settings_no_more_cache));
        } else {
            ya(3);
        }
    }

    public final void Ha(Map<String, Object> map) {
        this.k.clear();
        this.k.add(map);
        this.j.notifyDataSetChanged();
    }

    public final void Ia(String str) {
        Map<String, Object> mapBa = Ba(str);
        mapBa.put("isLoadingShow", Boolean.FALSE);
        Ha(mapBa);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_recycleview);
        initView();
        Ca();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    public final Map<String, String> wa() throws Throwable {
        String str = l;
        f2b.o(str, "calculate operation file size begin");
        long jA = cpb.a(new dn7.a().s(Environment.DIRECTORY_DOWNLOADS + "/SportHealth/Operation/ActInfo/").v());
        f2b.c(str, "operation file total size :" + jA);
        String strA = lk2.a(jA);
        HashMap map = new HashMap();
        map.put("othersFileSize", strA);
        return map;
    }

    public final boolean xa() {
        return "0".equals((String) this.k.get(0).get(Constant.FILE_SIZE));
    }

    public final void ya(int i) {
        new COUIAlertDialogBuilder(this).setTitle(this.mContext.getString(R$string.settings_is_the_cache_clear)).setNegativeButton(this.mContext.getString(R$string.settings_cancel), (DialogInterface.OnClickListener) null).setPositiveButton(this.mContext.getString(R$string.settings_clear), new b(i)).create().show();
    }

    public final void za(int i) {
        if (i != 3) {
            return;
        }
        Aa();
    }
}
